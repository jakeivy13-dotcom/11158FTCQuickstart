package org.firstinspires.ftc.teamcode.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Mechanisms.MecanumDrive; // Fixed package/class name spacing

@Autonomous(name = "Shoot and park", group = "Scrimmage")
public class AutoShootandPark extends ForwardAutoPowerBased {

    MecanumDrive drive = new MecanumDrive();

    @Override
    public void runOpMode() {
        //launch preloaded pollen
        initDrive();
        waitForStart();
        launch(LAUNCH_POSITION.BLUE_HIVE);

       //grab 4 pollen from hive
        forward(1000);
        strafeLeft(2000);
        forward(3000);
        strafeLeft(1000);

        //rotateLeft();
        //forward(500);
        //sleep(2000);


        //launch  pollen from flower
        //backward(500);
        //rotateRight();
        //forward(3000);
        //rotateRight();
        //drive.turretServo.setPower(1);
        //forward(1000);
        //rotateRight();
        //backward(1000);
        //launch(LAUNCH_POSITION.BLUE_HIVE);









        }
    }

