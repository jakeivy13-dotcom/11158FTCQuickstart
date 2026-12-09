package org.firstinspires.ftc.teamcode.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.teamcode.Mechanisms.MecanumDrive;

@Autonomous(name="Auto_Program_Blue", group = "Auto")
public class ForwardAutoPowerBased extends AutoBaseFile {
    MecanumDrive drive = new MecanumDrive();

    public enum LAUNCH_POSITION {

        //If we are adding aimbot, cords can go in here too.

        BLUE_MID(10,18.4, 1000, 8),
        BLUE_PILLAR_FAR(10, 17.7, 1200, 6),
        BLUE_WALL_FAR(10, 15, 1500, 5), //untested values

        RED_MID(10, 14.3, 1000, 8),
        RED_PILLAR_FAR(11, 14.3, 1200, 6),
        RED_WALL_FAR(10, 15, 1500, 5); // untested values

        final double P, F, velocityNeeded, durationSeconds;

        LAUNCH_POSITION(double P, double F, double velocityNeeded, double durationSeconds) {
            this.P = P;
            this.F = F;
            this.velocityNeeded = velocityNeeded;
            this.durationSeconds = durationSeconds;
        }

    }
    public void runOpMode(){

        drive.backLeftMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        drive.frontLeftMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();


    }

    public void forward(int time){
        drive.backLeftMotor.setPower(0.5);
        drive.backRightMotor.setPower(0.5);
        drive.frontLeftMotor.setPower(0.5);
        drive.frontRightMotor.setPower(0.5);

        sleep(time);

        drive.backLeftMotor.setPower(0);
        drive.backRightMotor.setPower(0);
        drive.frontLeftMotor.setPower(0);
        drive.frontRightMotor.setPower(0);
    }

    public void backward(int time){
        drive.backLeftMotor.setPower(-0.5);
        drive.backRightMotor.setPower(-0.5);
        drive.frontLeftMotor.setPower(-0.5);
        drive.frontRightMotor.setPower(-0.5);

        sleep(time);

        drive.backLeftMotor.setPower(0);
        drive.backRightMotor.setPower(0);
        drive.frontLeftMotor.setPower(0);
        drive.frontRightMotor.setPower(0);
    }

    public void strafeLeft(int time){
        drive.backLeftMotor.setPower(0.5);
        drive.backRightMotor.setPower(-0.5);
        drive.frontLeftMotor.setPower(-0.5);
        drive.frontRightMotor.setPower(0.5);

        sleep(time);

        drive.backLeftMotor.setPower(0);
        drive.backRightMotor.setPower(0);
        drive.frontLeftMotor.setPower(0);
        drive.frontRightMotor.setPower(0);
    }
    public void strafeRight(int time){
        drive.backLeftMotor.setPower(-0.5);
        drive.backRightMotor.setPower(0.5);
        drive.frontLeftMotor.setPower(0.5);
        drive.frontRightMotor.setPower(-0.5);

        sleep(time);

        drive.backLeftMotor.setPower(0);
        drive.backRightMotor.setPower(0);
        drive.frontLeftMotor.setPower(0);
        drive.frontRightMotor.setPower(0);
    }

    public void rotateLeft(){
        drive.backLeftMotor.setPower(-0.5);
        drive.backRightMotor.setPower(0.5);
        drive.frontLeftMotor.setPower(-0.5);
        drive.frontRightMotor.setPower(0.5);

        sleep(1700);

        drive.backLeftMotor.setPower(0);
        drive.backRightMotor.setPower(0);
        drive.frontLeftMotor.setPower(0);
        drive.frontRightMotor.setPower(0);
    }

    public void rotateRight(){
        drive.backLeftMotor.setPower(0.5);
        drive.backRightMotor.setPower(-0.5);
        drive.frontLeftMotor.setPower(0.5);
        drive.frontRightMotor.setPower(-0.5);

        sleep(1700);

        drive.backLeftMotor.setPower(0);
        drive.backRightMotor.setPower(0);
        drive.frontLeftMotor.setPower(0);
        drive.frontRightMotor.setPower(0);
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


    public void launch(AutoBaseFile.LAUNCH_POSITION position){


        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(position.P, 0, 0, position.F);
        drive.outtakeMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        drive.outtakeMotor.setVelocity(position.velocityNeeded);

        sleep(5000);
        toggleIntake();
        sleep(4000);
        toggleIntake();
        drive.outtakeMotor.setVelocity(0);




        runTime.reset();

        while (runTime.seconds() <= position.durationSeconds){
            telemetry.addData("Target Velocity", 1500);
            telemetry.addData("Current Velocity", drive.outtakeMotor.getVelocity());
            telemetry.addData("Error", 1500 - drive.outtakeMotor.getVelocity());
            telemetry.addLine();

            telemetry.addData("Timer", runTime.milliseconds());
            telemetry.addData("Timeout", position.durationSeconds);



            telemetry.update();


        }


        toggleIntake();




        drive.outtakeMotor.setVelocity(0);

    }

}