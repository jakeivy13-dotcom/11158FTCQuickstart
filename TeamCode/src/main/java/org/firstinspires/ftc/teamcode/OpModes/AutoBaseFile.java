package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Mechanisms.MecanumDrive;

public class AutoBaseFile extends LinearOpMode {
    MecanumDrive drive = new MecanumDrive();


    public ElapsedTime runTime = new ElapsedTime();
    public final double distance_For_360_Turn = 240; //
    public double distanceTurnNeeded;


    // Calculate TICKS_PER_INCH for encoders ....................................................................................
    static final double CM_REDUCTION_MULTIPLIER = 0.1724137931; // Test how accurate the encoders are with real world CM. DUM variable Don't use next time.

    static final double TICKS_PER_REVOLUTION = 2_786.2;
    static final double DRIVE_GEAR_RATIO = 1.0 ;
    /* Websites to solve DRIVE_GEAR_RATIO:
    Diego REMEMBER, The input gear is the gear ON the GoBILDA Motor

        Bevel Gears: https://www.omnicalculator.com/physics/gear-ratio
            For Bevel Gears, they have a 93-97 % Efficiency
        Chains: https://www.lily-bearing.com/resources/blog/sprocket-calculator?srsltid=AYCX9vLPmZmZKw7sLrAIT5S3-BUyjRXj6j6wmjoGdzR52dtoNWcANqek

     */

    static final double WHEEL_DIAMETER_CM = 9.6;

    static final double TICKS_PER_MM = (TICKS_PER_REVOLUTION * DRIVE_GEAR_RATIO) /
            (WHEEL_DIAMETER_CM * 3.1415); //Math.PI?


    static final double TICK_TOLERANCE = 15; // The error the motors are allowed

    // ..........................................................................................................................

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
        //drive initialize


        drive.frontLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        drive.frontRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        drive.backLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        drive.backRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        //set wheel motor settings..................................................................
        drive.frontLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        drive.frontRightMotor.setDirection(DcMotor.Direction.REVERSE);
        drive.backLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        drive.backRightMotor.setDirection(DcMotor.Direction.FORWARD);


        drive.frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        drive.frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        drive.backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        drive.backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        //set other motor settings..................................................................
        drive.intakeMotor.setDirection(DcMotor.Direction.FORWARD);
        drive.outtakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);

        drive.intakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        drive.outtakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        drive.intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        drive.outtakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        drive.outtakeMotor.setTargetPosition(0);
        resetWheelMotorsEncoders();


    }
    //set a function to use encoders in the auto functions.............................................

    public void encoderDrive( double speed,
                              double frontLeftCM, double frontRightCM,
                              double backLeftCM, double backRightCM,
                              double timeOutSeconds ) {

        resetWheelMotorsEncoders();

        //
        drive.frontLeftMotor.setTargetPosition (  (int) (-drive.frontLeftMotor.getCurrentPosition() +  ( frontLeftCM * TICKS_PER_MM * CM_REDUCTION_MULTIPLIER)   ) );
        drive.frontRightMotor.setTargetPosition( -(int) (drive.frontRightMotor.getCurrentPosition() +  ( frontRightCM * TICKS_PER_MM * CM_REDUCTION_MULTIPLIER)  ) );
        drive.backLeftMotor.setTargetPosition  (  (int) (drive.backLeftMotor.getCurrentPosition()   +  ( backLeftCM *  TICKS_PER_MM * CM_REDUCTION_MULTIPLIER)   ) );
        drive.backRightMotor.setTargetPosition (  (int) (drive.backRightMotor.getCurrentPosition()  +  ( backRightCM * TICKS_PER_MM * CM_REDUCTION_MULTIPLIER)   ) );



        drive.frontRightMotor.setMode( DcMotor.RunMode.RUN_TO_POSITION );
        drive.frontLeftMotor.setMode ( DcMotor.RunMode.RUN_TO_POSITION );
        drive.backLeftMotor.setMode  ( DcMotor.RunMode.RUN_TO_POSITION );
        drive.backRightMotor.setMode ( DcMotor.RunMode.RUN_TO_POSITION );

        runTime.reset();
        setWheelMotorsPower(speed);

        // WAIT FOR ALL MOTORS TO FINISH THEIR MOVEMENT
        telemetry.setCaptionValueSeparator(": ");
        while ( runTime.seconds() <= timeOutSeconds &&
                ( drive.frontLeftMotor.isBusy() || drive.frontRightMotor.isBusy() ||
                  drive.backLeftMotor.isBusy()  || drive.backRightMotor.isBusy()  ) )
        {

            //Show motor data from the robot
            telemetry.addData("FL Busy", drive.frontLeftMotor.isBusy() +
                    "\n Ticks" +drive.frontLeftMotor.getCurrentPosition()+
                    " Target Ticks" +drive.frontLeftMotor.getTargetPosition() );

            telemetry.addData("FR Busy", drive.frontRightMotor.isBusy() +
                    "\n Ticks" +drive.frontRightMotor.getCurrentPosition()+
                    " Target Ticks" +drive.frontRightMotor.getTargetPosition() );

            telemetry.addData("BL Busy", drive.backLeftMotor.isBusy() +
                    "\n Ticks" +drive.backLeftMotor.getCurrentPosition()+
                    " Target Ticks" +drive.backLeftMotor.getTargetPosition() );

            telemetry.addData("BR Busy", drive.backRightMotor.isBusy() +
                    "\n Ticks" +drive.backRightMotor.getCurrentPosition()+
                    " Target Ticks" +drive.backRightMotor.getTargetPosition() );

            telemetry.addLine();
            telemetry.addData("Intake Busy", drive.intakeMotor.isBusy());
            telemetry.addData("Outtake Busy", drive.outtakeMotor.isBusy());

            telemetry.addLine();
            telemetry.addData("Timer", runTime);
            telemetry.addData("Timeout", timeOutSeconds);
            telemetry.update();

            if (runTime.seconds() < 0.2) {
                continue;  //Gives time to the motors to set target position
            }

            if (Math.abs(drive.frontLeftMotor.getTargetPosition() - drive.frontLeftMotor.getCurrentPosition()) < TICK_TOLERANCE) {
                drive.frontLeftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                drive.frontLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            }
            if (Math.abs(drive.frontRightMotor.getTargetPosition() - drive.frontRightMotor.getCurrentPosition()) < TICK_TOLERANCE) {
                drive.frontRightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                drive.frontRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            }
            if (Math.abs(drive.backLeftMotor.getTargetPosition() - drive.backLeftMotor.getCurrentPosition()) < TICK_TOLERANCE) {
                drive.backLeftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                drive.backLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            }
            if (Math.abs(drive.backRightMotor.getTargetPosition() - drive.backRightMotor.getCurrentPosition()) < TICK_TOLERANCE) {
                drive.backRightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                drive.backRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            }
        }
        setWheelMotorsPower(0);
        resetWheelMotorsEncoders();
    }

    

    //movement methods..............................................................................
    public void setWheelMotorsPower(double power){
        drive.backLeftMotor.setPower(power);
        drive.backRightMotor.setPower(power);
        drive.frontLeftMotor.setPower(power);
    }
    public void resetWheelMotorsEncoders(){
        drive.frontLeftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        drive.frontRightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        drive.backLeftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        drive.backRightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        drive.frontLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        drive.frontRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        drive.backLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        drive.backRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
    public void forward(double speed , double distanceCM, double timeOutSeconds){
        encoderDrive(speed,
                distanceCM, distanceCM,
                distanceCM, distanceCM,
                timeOutSeconds );
    }
    public void backward(double speed, double distanceCM, double timeOutSeconds){
        encoderDrive(speed,
                -distanceCM, -distanceCM,
                -distanceCM, -distanceCM,
                timeOutSeconds );
    }

    public void move_left(double speed, double distanceCM, double timeOutSeconds){
        encoderDrive(speed,
                -distanceCM, distanceCM,
                distanceCM, -distanceCM,
                timeOutSeconds );
    }

    public void move_right(double speed, double distanceCM, double timeOutSeconds){
        encoderDrive(speed,
                distanceCM, -distanceCM,
                -distanceCM, distanceCM,
                timeOutSeconds );
    }
    public void strafeLeft(double speed, long duration){
        drive.frontLeftMotor.setPower(-speed);
        drive.frontRightMotor.setPower(speed);
        drive.backLeftMotor.setPower(speed);
        drive.backRightMotor.setPower(-speed);

        sleep(duration/10);

        setWheelMotorsPower(0);
    }
    public void strafeRight(double speed, long duration){

        drive.frontLeftMotor.setPower(speed);
        drive.frontRightMotor.setPower(-speed);
        drive.backLeftMotor.setPower(-speed);
        drive.backRightMotor.setPower(speed);

        sleep(duration);

        setWheelMotorsPower(0);
    }
    public void rotateLeft(double speed, double turnDegree, double timeOutSeconds){
        turnDegree = turnDegree/360;
        distanceTurnNeeded = distance_For_360_Turn * turnDegree;
        encoderDrive(speed,
                -distanceTurnNeeded, distanceTurnNeeded,
                -distanceTurnNeeded, distanceTurnNeeded,
                timeOutSeconds );
    }
    public void rotateRight(double speed, double turnDegree, double timeOutSeconds){
        turnDegree = turnDegree/360;
        distanceTurnNeeded = distance_For_360_Turn * turnDegree;
        encoderDrive(speed,
                distanceTurnNeeded, -distanceTurnNeeded,
                distanceTurnNeeded, -distanceTurnNeeded,
                timeOutSeconds );
    }

    public void rotateRightQuarter(double speed, double turnDegree, double timeOutSeconds){
        turnDegree = turnDegree/360;
        distanceTurnNeeded = (170 * turnDegree);
        encoderDrive(speed,
                -distanceTurnNeeded, distanceTurnNeeded,
                -distanceTurnNeeded, distanceTurnNeeded,
                timeOutSeconds );
    }

    //Other methods....
    public void toggleIntake(){
        drive.intakeMotor.setPower(drive.intakeMotor.getPower() == 0 ? 1 : 0);
    }


    public void launch(LAUNCH_POSITION position){


        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(position.P, 0, 0, position.F);
        drive.outtakeMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        drive.outtakeMotor.setVelocity(position.velocityNeeded-400);

        sleep(3500);
        toggleIntake();

        runTime.reset();

        while (runTime.seconds() <= position.durationSeconds){

            telemetry.setCaptionValueSeparator(": ");
            telemetry.addData("Target Velocity", position.velocityNeeded );
            telemetry.addData("Current Velocity", drive.outtakeMotor.getVelocity());
            telemetry.addData("Error", position.velocityNeeded - drive.outtakeMotor.getVelocity());
            telemetry.addLine();

            telemetry.addData("Timer", runTime.milliseconds());
            telemetry.addData("Timeout", position.durationSeconds);



            telemetry.update();
        }

        toggleIntake();
        drive.outtakeMotor.setVelocity(0);

    }
}