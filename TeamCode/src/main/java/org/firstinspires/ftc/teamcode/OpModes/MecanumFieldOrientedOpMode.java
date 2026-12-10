package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Mechanisms.MecanumDrive;

import java.util.ArrayList;

@TeleOp(name = "Mecanum Field Oriented")
public class MecanumFieldOrientedOpMode extends OpMode {

    MecanumDrive drive = new MecanumDrive();

    double forward,strafe,rotate;
    ArrayList<String> errors =new ArrayList<>();


    public double intakePow = -.6;
    public double intakePow2 = 0;
    public double intakeTime = .26;
    //XYZ
    public double[] webcamCords = {};

    double curTargetVelocity = 0;
    boolean isCurTargetVelocityHigh = false;

    public double highVelocity = 1080;
    public double lowVelocity = 900;


    @Override
    public void init() {
        drive.init(hardwareMap, telemetry);
    }
    double turretTurnSpeed;


    @Override
    public void loop() {

        rotate = (gamepad1.right_bumper ? 0:1) + (gamepad1.left_bumper ? 0:-1);

        turretTurnSpeed = (gamepad2.dpad_up ? 0:1) + (gamepad2.dpad_down ? 0:-1);

        forward = (-gamepad1.left_stick_y);

        strafe = (gamepad1.right_stick_x);


        if (gamepad2.x) {
            if (getRuntime() < intakeTime) {
                intakePow2 = intakePow;
            } else {
                intakePow2 = 0;
            }
            if (getRuntime() > intakeTime * 2) {
                resetRuntime();
            }
        }

        if (gamepad1.yWasPressed() || gamepad2.yWasPressed()) {
            if (isCurTargetVelocityHigh) {
                curTargetVelocity = lowVelocity;
                isCurTargetVelocityHigh = false;
            } else {
                curTargetVelocity = highVelocity;
                isCurTargetVelocityHigh = true;
            }
        }

        if (gamepad1.aWasPressed() || gamepad2.aWasPressed()) {
            curTargetVelocity = 0;
            isCurTargetVelocityHigh = false;
        }

    telemetry.clearAll();

    try {
        drive.updateWebcam();
        drive.displayWebcamDetectionTelemetry();
        webcamCords = drive.getAprilTagCords(30);
        if (webcamCords != null) {
            //Early Aim Bot
            if (webcamCords[0] < -5)
                turretTurnSpeed = -1;
            else if (webcamCords[0] > 5)
                turretTurnSpeed = 1;
        }
    }catch (Exception e) {errors.add(e.toString());}

        drive.drive(strafe, forward,rotate);
        drive.driveOuttake(gamepad2.left_stick_y);
        drive.driveIntake(gamepad2.right_stick_y);
        drive.driveContServo(turretTurnSpeed);

        telemetry.addLine( errors.toString() );
        errors.clear();
        telemetry.addLine( drive.toString() );
        telemetry.update();



    }
}

