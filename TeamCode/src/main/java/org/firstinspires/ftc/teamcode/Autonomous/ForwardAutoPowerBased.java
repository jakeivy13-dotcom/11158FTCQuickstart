package org.firstinspires.ftc.teamcode.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.teamcode.Mechanisms.MecanumDrive;

@Autonomous(name="Auto_Program_Blue", group = "Auto")
public class ForwardAutoPowerBased extends AutoBaseFile {
    MecanumDrive drive = new MecanumDrive();

    public enum LAUNCH_POSITION {

        //If we are adding aimbot, cords can go in here too.

        BLUE_HIVE(10.5,17.3, 1200, 1);
        final double P, F, velocityNeeded, durationSeconds;

        LAUNCH_POSITION(double P, double F, double velocityNeeded, double durationSeconds) {
            this.P = P;
            this.F = F;
            this.velocityNeeded = velocityNeeded;
            this.durationSeconds = durationSeconds;
        }

    }
    public void runOpMode(){
        drive.init(hardwareMap, telemetry);

        drive.frontLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        drive.backLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        drive.backRightMotor.setDirection(DcMotor.Direction.REVERSE);
        drive.frontRightMotor.setDirection(DcMotor.Direction.FORWARD);
        waitForStart();


    }
    public void toggleIntake(){
        drive.intakeMotor.setPower(drive.intakeMotor.getPower() == 0 ? 1 : 0);
    }

    public void initDrive(){
        drive.init(hardwareMap, telemetry);
        drive.frontLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        drive.backLeftMotor.setDirection(DcMotor.Direction.FORWARD);
        drive.backRightMotor.setDirection(DcMotor.Direction.REVERSE);
        drive.frontRightMotor.setDirection(DcMotor.Direction.REVERSE);
    }
    public void stopWheelMotors() {
        drive.backLeftMotor.setPower(0);
        drive.backRightMotor.setPower(0);
        drive.frontLeftMotor.setPower(0);
        drive.frontRightMotor.setPower(0);
    }
        public void forward(int time){
        drive.backLeftMotor.setPower(0.5);
        drive.backRightMotor.setPower(0.5);
        drive.frontLeftMotor.setPower(0.5);
        drive.frontRightMotor.setPower(0.5);

        sleep(time);
        stopWheelMotors();
    }

    public void backward(int time){
        drive.backLeftMotor.setPower(-0.5);
        drive.backRightMotor.setPower(-0.5);
        drive.frontLeftMotor.setPower(-0.5);
        drive.frontRightMotor.setPower(-0.5);

        sleep(time);
        stopWheelMotors();
    }

    public void strafeLeft(int time){
        drive.backLeftMotor.setPower(0.5);
        drive.backRightMotor.setPower(-0.5);
        drive.frontLeftMotor.setPower(-0.5);
        drive.frontRightMotor.setPower(0.5);

        sleep(time);
        stopWheelMotors();

    }
    public void strafeRight(int time){
        drive.backLeftMotor.setPower(-0.5);
        drive.backRightMotor.setPower(0.5);
        drive.frontLeftMotor.setPower(0.5);
        drive.frontRightMotor.setPower(-0.5);

        sleep(time);
        stopWheelMotors();

    }
    private double normalizeAngle(double angle) {
        while (angle > 180) angle -= 360;
        while (angle <= -180) angle += 360;
        return angle;
    }
    private double getDegreeError(double target, double current) {
        return normalizeAngle(target - current);
    }
    ///On Start, the Robot is at _ Degrees. For targetDegrees parameter, Maximum [-180,180]°
    public void rotateLeft(double targetDegrees){
        double heading = drive.getHeading();

        while ( Math.abs(getDegreeError(targetDegrees,heading)) > 1.5) {
            heading = drive.getHeading();
            drive.backLeftMotor.setPower(-0.5);
            drive.backRightMotor.setPower(0.5);
            drive.frontLeftMotor.setPower(-0.5);
            drive.frontRightMotor.setPower(0.5);
        }   stopWheelMotors();
    }

    ///On Start, the Robot is at _ Degrees. For targetDegrees parameter, Maximum [-180,180]°
    public void rotateRight(double targetDegrees){
        double heading = drive.getHeading();

        while ( Math.abs(getDegreeError(targetDegrees,heading)) > 1.5) {
            heading = drive.getHeading();
            drive.backLeftMotor.setPower(0.5);
            drive.backRightMotor.setPower(-0.5);
            drive.frontLeftMotor.setPower(0.5);
            drive.frontRightMotor.setPower(-0.5);
        }   stopWheelMotors();
    }


    public void forwardForDistance (double inches){

        drive.frontLeftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        drive.frontRightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        drive.backLeftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        drive.backRightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        int wheelDiameter = 4; //inches
        double wheelCircumference = wheelDiameter * Math.PI;
        double rotation = inches/wheelCircumference; //number of wheel rotations you need to make
        double ticksPerRevolution = 560; //ticks per revolution on the motor your using
        int ticks = (int) (rotation * ticksPerRevolution);  //total number of motor ticks

        drive.frontLeftMotor.setPower(1);
        drive.frontRightMotor.setPower(1);
        drive.backLeftMotor.setPower(1);
        drive.backRightMotor.setPower(1);

        drive.frontLeftMotor.setTargetPosition(ticks);
        drive.frontRightMotor.setTargetPosition(ticks);
        drive.backLeftMotor.setTargetPosition(ticks);
        drive.backRightMotor.setTargetPosition(ticks);

        drive.frontLeftMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        drive.frontRightMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        drive.backLeftMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        drive.backRightMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        while(drive.frontLeftMotor.isBusy() || drive.frontRightMotor.isBusy() || drive.backLeftMotor.isBusy() || drive.backRightMotor.isBusy()){
            //empty while to stop motors from setting power = 0 below when motor is running
        }

        drive.frontLeftMotor.setPower(0);
        drive.frontRightMotor.setPower(0);
        drive.backLeftMotor.setPower(0);
        drive.backRightMotor.setPower(0);


    }


    public void launch(ForwardAutoPowerBased.LAUNCH_POSITION position){
        drive.outtakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(position.P, 0, 0, position.F);
        drive.outtakeMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        drive.outtakeMotor.setVelocity(position.velocityNeeded);

        drive.outtakeMotor.setVelocity(position.velocityNeeded);

        sleep(3000);
       /* for (int i = 0; i<=6; i++ ) {
            toggleIntake();
            sleep(100);
            toggleIntake();
            sleep(700);
        }*/
        for (int i = 0; i<=6; i++ ) {
            toggleIntake();
            sleep(70);
            toggleIntake();
            sleep(800);
        }


        drive.outtakeMotor.setVelocity(0);






        drive.outtakeMotor.setVelocity(0);

    }

}