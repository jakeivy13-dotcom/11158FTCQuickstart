package org.firstinspires.ftc.teamcode.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.Mechanisms.MecanumDrive; // Fixed package/class name spacing

@Autonomous(name = "Shoot and park", group = "Scrimmage")
public class AutoBlueShootandPark extends ForwardAutoPowerBased {


    @Override
    public void runOpMode() {
        drive.init(hardwareMap, telemetry);
        drive.servo.setPosition(0);

        drive.frontLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        drive.backLeftMotor.setDirection(DcMotor.Direction.FORWARD);
        drive.backRightMotor.setDirection(DcMotor.Direction.REVERSE);
        drive.frontRightMotor.setDirection(DcMotor.Direction.REVERSE);
        //launch preloaded pollen
        waitForStart();
        launch(LAUNCH_POSITION.BLUE_HIVE);

       //grab 4 pollen from hive
        forward(1000);
        strafeLeft(2000);
        forward(1500);
        //strafeLeft(1000);

        //rotateLeft(90);
        //forward(500);
        //sleep(2000);




        //launch  pollen from flower
       /* backward(500);
        rotateLeft(180);
        forward(500);
        rotateLeft(-150);
        forward(250);*/

        //drive.turretServo.setPower(1);
        //forward(1000);
        //rotateRight();
        //backward(1000);
        //launch(LAUNCH_POSITION.BLUE_HIVE);









        }
    }

