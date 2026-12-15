package org.firstinspires.ftc.teamcode.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.Mechanisms.MecanumDrive; // Fixed package/class name spacing

@Autonomous(name = "Auto Park", group = "Scrimmage")
public class AutoPark extends ForwardAutoPowerBased {


    @Override
    public void runOpMode() {
        initDrive();
        waitForStart();
        //forward(900);
        strafeRight(1000);
    }
}