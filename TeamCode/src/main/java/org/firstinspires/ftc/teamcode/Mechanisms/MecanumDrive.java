
package org.firstinspires.ftc.teamcode.Mechanisms;

import androidx.annotation.NonNull;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;
import com.qualcomm.robotcore.hardware.VoltageSensor;


public class MecanumDrive {

    public DcMotor frontLeftMotor, backLeftMotor,frontRightMotor,backRightMotor, intakeMotor ;
    public DcMotorEx outtakeMotor;
// Useful Resource for IMUs https://ftc-docs.firstinspires.org/en/latest/programming_resources/imu/imu.html
    public IMU imu;
    public DcMotorEx encoder;

    public Servo servo;

    public CRServo turretServo;
    private VoltageSensor voltScanner;
    ElapsedTime runtime = new ElapsedTime();

    private double F = 17.3;
    private double P = 10.5;

    public double highVelocity = 1450;
    public double lowVelocity = 900;
    public double intakePow = -.65;
    public double intakePow2 = 0;
    public double intakeTime = .26;
    public  double n = 0;




    PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, .01, 0, F);
    AprilTagWebcam webcam = new AprilTagWebcam();

    public void init(HardwareMap hwMap, Telemetry t){
        voltScanner = hwMap.get(VoltageSensor.class, "Control Hub");

        //Connected to Port 3
        frontLeftMotor = hwMap.get(DcMotor.class,"FLmotor");
        //Connected to Port 2
        frontRightMotor = hwMap.get(DcMotor.class,"FRmotor");
        //Connected to Port 1
        backLeftMotor = hwMap.get(DcMotor.class,"BLmotor"); // Deadwheel left
        //Connected to Port 0
        backRightMotor = hwMap.get(DcMotor.class,"BRmotor");

        outtakeMotor = hwMap.get(DcMotorEx.class,"outtake");

        intakeMotor = hwMap.get(DcMotor.class,"intake");

        servo = hwMap.get(Servo.class,"servo");

        turretServo = hwMap.get(CRServo.class,"turretServo");

        frontLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        backRightMotor.setDirection(DcMotor.Direction.REVERSE);
        frontRightMotor.setDirection(DcMotor.Direction.FORWARD);
        outtakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);


        frontLeftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRightMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRightMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        outtakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intakeMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        outtakeMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        webcam.init(hwMap, t);

        imu = hwMap.get(IMU.class,"Imu");

        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.BACKWARD,
                RevHubOrientationOnRobot.UsbFacingDirection.RIGHT);

        imu.initialize(new IMU.Parameters(RevOrientation ));




    }

    // Methods---------------------------------------------------

    public void sleep(double time) {
        runtime.reset();
        while (runtime.milliseconds() < time) {
            runtime.milliseconds();
        }
    }


    public void drive(double forward, double strafe, double rotate){

        double frontLeftPower = forward + strafe - rotate;
        double backLeftPower = forward - strafe + rotate;
        double frontRightPower = forward - strafe - rotate;
        double backRightPower = forward + strafe + rotate;

        double maxPower = 1;
        double maxSpeed = 1;

        maxPower = Math.max(maxPower, Math.abs(frontLeftPower));
        maxPower = Math.max(maxPower, Math.abs(backLeftPower));
        maxPower = Math.max(maxPower, Math.abs(frontRightPower));
        maxPower = Math.max(maxPower, Math.abs(backRightPower));

        frontLeftMotor.setPower(maxSpeed * (frontLeftPower/maxPower));
        backLeftMotor.setPower(maxSpeed * (backLeftPower/maxPower));
        frontRightMotor.setPower(maxSpeed * (frontRightPower/maxPower));
        backRightMotor.setPower(maxSpeed * (backRightPower/maxPower));

    }

    public void driveFieldRelative(double forward, double strafe, double rotate){

        double theta = Math.atan2(forward,strafe);
        double r = Math.hypot(forward,strafe);

        theta = AngleUnit.normalizeRadians(theta -
                imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS));

        double newForward = r * Math.sin(theta ); //
        double newStrafe = r * Math.cos(theta);

        this.drive(newForward,newStrafe,rotate);

    }

    public void driveOuttake(double power){
        outtakeMotor.setPower(power);
        }
    public void setOuttakeVelocity(double vol){
        outtakeMotor.setVelocity(vol);
    }
    public void driveIntake(double power){
            intakeMotor.setPower(power);
        }
    public void setPosServo(double position){
        servo.setPosition(position);
        }
    public void driveContServo(double power){
        turretServo.setPower(power);
    }
    public YawPitchRollAngles getYawPitchRollAngles(){
        return imu.getRobotYawPitchRollAngles();
    }
    /// Turing left is an increse in Heading | Double getHeading()
    public double getHeading(){
        return imu.getRobotYawPitchRollAngles().getYaw();
    }
    public void updateWebcam(){
        webcam.update();
    }
    public void displayWebcamDetectionTelemetry() {
        for (AprilTagDetection aprilTagDetection: webcam.getDetectedTags()){
            webcam.displayDetectionTelemetry(aprilTagDetection);
        }
    }
    /// Returns XYZ in a double array
    public double[] getAprilTagCords(int id){
        AprilTagSingleDetection CurrId = webcam.getTagBySpecific(id);
        if (CurrId == null)
            return null;
        return new double[]{CurrId.ftcPose.x, CurrId.ftcPose.y, CurrId.ftcPose.z};
    }
    public double[] getAprilTagCords(){
        AprilTagDetection CurrId = webcam.selectBestTarget();
        if (CurrId == null)
            return null;
        return new double[]{CurrId.ftcPose.x, CurrId.ftcPose.y, CurrId.ftcPose.z};
    }

    public AprilTagSingleDetection getBestIDFromView(){
        webcam.update();
        AprilTagSingleDetection detection = (AprilTagSingleDetection) webcam.selectBestTarget();
        return detection;

    }
    public double getServoPos(){ return servo.getPosition(); }
    public double getVoltage(){
        return voltScanner.getVoltage(); }


    @NonNull
    public String toString(){
        try {
            return String.format(
                    "=== MecanumDrive Status ===\n" +
                            "--- Drive Motors (Port | Pwr | Pos | Busy?) ---\n" +
                            "FL (Port %d): Pwr=%.2f | Pos=%d | Busy=%b \n" +
                            "BL (Port %d): Pwr=%.2f | Pos=%d | Busy=%b \n" +
                            "FR (Port %d): Pwr=%.2f | Pos=%d | Busy=%b \n" +
                            "BR (Port %d): Pwr=%.2f | Pos=%d | Busy=%b \n" +
                            "--- Other Motors and Servos ---\n" +
                            "Intake  (Port %d): Pwr=%.2f | Busy=%b \n" +
                            "Outtake (Port %d): Pwr=%.2f | Busy=%b            | Vol=%d \n" +
                            "Servo   (Port %d): Pos=%.2f |  \n" +
                            "TServo  (Port %d): Pwr=%.2f |  \n",
                    frontLeftMotor.getPortNumber(), frontLeftMotor.getPower(), frontLeftMotor.getCurrentPosition(), frontLeftMotor.isBusy(),
                    backLeftMotor.getPortNumber(), backLeftMotor.getPower(), backLeftMotor.getCurrentPosition(), backLeftMotor.isBusy(),
                    frontRightMotor.getPortNumber(), frontRightMotor.getPower(), frontRightMotor.getCurrentPosition(), frontRightMotor.isBusy(),
                    backRightMotor.getPortNumber(), backRightMotor.getPower(), backRightMotor.getCurrentPosition(), backRightMotor.isBusy(),
                    intakeMotor.getPortNumber(), intakeMotor.getPower(), intakeMotor.isBusy(),
                    outtakeMotor.getPortNumber(), outtakeMotor.getPower(), outtakeMotor.isBusy(),  outtakeMotor.getVelocity(),
                    servo.getPortNumber(), servo.getPosition(),
                    turretServo.getPortNumber(), turretServo.getPower()
            );
        } catch (Exception e) {
            return String.format("Error: %S", e );
        }
    }
}




