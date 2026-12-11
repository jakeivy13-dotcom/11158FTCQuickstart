package org.firstinspires.ftc.teamcode.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Mechanisms.MecanumDrive; // Fixed package/class name spacing

@Autonomous(name = "Auto Park", group = "Scrimmage")
public class AutoPark extends ForwardAutoPowerBased {

    MecanumDrive drive = new MecanumDrive();

    @Override
    public void runOpMode() {
        initDrive();
        waitForStart();

        forward(1000);
        strafeRight(2000);


    }
}
