package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.teamcode.Mechanisms.MecanumDrive;

import java.util.ArrayList;

@TeleOp(name = "Mecanum Field Oriented")
public class MecanumFieldOrientedOpMode extends OpMode {

    MecanumDrive drive = new MecanumDrive();

    double forward,strafe,rotate;
    ArrayList<String> errors =new ArrayList<>();


    public double intakePow = -.6;
    public double intakePow2 = 0;
    public double intakeTime = .7;
    //XYZ
    public double[] webcamCords = {};

    double curTargetVelocity = 0;
    boolean isCurTargetVelocityHigh = false;

    public double highVelocity = 1120   ;


    @Override
    public void init() {
        drive.init(hardwareMap, telemetry);
    }
    double turretTurnSpeed;


    @Override
    public void loop() {
        telemetry.clearAll();

        rotate = (gamepad1.right_bumper ? 0:1) + (gamepad1.left_bumper ? 0:-1);
        turretTurnSpeed = (gamepad2.dpad_up ? 0:1) + (gamepad2.dpad_down ? 0:-1);
        forward = (-gamepad1.left_stick_y);
        strafe = (gamepad1.right_stick_x);


        if(gamepad1.xWasPressed()){
            intakePow = 1;
            resetRuntime();
        }

        if (gamepad2.x) {
            if (getRuntime() > .08) {
                intakePow = 0;
            }
            if (getRuntime() > intakeTime + .08) {
                resetRuntime();
                intakePow = 1;
            }
        }else {intakePow=0;}

        if (gamepad2.yWasPressed()) {
            if (isCurTargetVelocityHigh) {
                curTargetVelocity = 0;
                isCurTargetVelocityHigh = false;
            } else {
                curTargetVelocity = highVelocity;
                isCurTargetVelocityHigh = true;
            }
        }

    try {
        drive.updateWebcam();
        drive.displayWebcamDetectionTelemetry();
        webcamCords = drive.getAprilTagCords();
        if (webcamCords != null) {
            //Early Aim Bot
            if (webcamCords[0] < -2)
                turretTurnSpeed = -1;
            else if (webcamCords[0] > 2)
                turretTurnSpeed = 1;
        }
    }catch (Exception e) {errors.add(e.toString());}

        drive.drive(strafe, forward,rotate);
        drive.setOuttakeVelocity((gamepad2.left_stick_y*100) + curTargetVelocity);
        drive.driveIntake(gamepad2.right_stick_y + intakePow);
        drive.driveContServo(turretTurnSpeed);

        telemetry.addData("AprilTag Cords", webcamCords);
        telemetry.addLine( drive.toString() );
        telemetry.addLine( errors.toString() );
        telemetry.update();
        errors.clear();



    }
}

