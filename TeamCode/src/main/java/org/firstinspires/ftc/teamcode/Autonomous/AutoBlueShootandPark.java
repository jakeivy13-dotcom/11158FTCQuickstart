package org.firstinspires.ftc.teamcode.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Mechanisms.MecanumDrive; // Fixed package/class name spacing

@Autonomous(name = "Shoot and park", group = "Scrimmage")
public class AutoBlueShootandPark extends ForwardAutoPowerBased {


    @Override
    public void runOpMode() {
        drive.init(hardwareMap, telemetry);
        //launch preloaded pollen
        waitForStart();
        launch(LAUNCH_POSITION.BLUE_HIVE);

       //grab 4 pollen from hive
        forward(1000);
        strafeLeft(2000);
        forward(2000);
        rotateLeft(90);
        forward(500);
        sleep(2000);



        //launch  pollen from flower
        backward(500);
        rotateRight(10);
        forward(3000);
        rotateRight(10);
        drive.turretServo.setPower(1);
        //forward(1000);
        //rotateRight();
        //backward(1000);
        launch(LAUNCH_POSITION.BLUE_HIVE);









        }
    }

