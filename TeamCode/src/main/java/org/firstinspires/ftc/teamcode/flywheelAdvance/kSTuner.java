package org.firstinspires.ftc.teamcode.flywheelAdvance;

import android.provider.Settings;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

@TeleOp
public class kSTuner extends OpMode {

    Flywheel flywheel = new Flywheel();

    double[] stepSizes = {0.000001, 0.00001, .001, 0.001,.01};
    double curStep = 0;
    int stepIndex = 3;

    public double kS = 0;
    @Override
    public void init() {

        flywheel.init(hardwareMap);
    }

    @Override
    public void loop() {

        if (gamepad1.dpadRightWasPressed()) {
            stepIndex = (stepIndex - 1) % stepSizes.length;
        }
        if (gamepad1.dpadLeftWasPressed()) {
            stepIndex = (stepIndex + 1) % stepSizes.length;
        }
        if (stepIndex < 0){
            stepIndex = stepSizes.length-1;
        }
        curStep = stepSizes[stepIndex];

        if (gamepad1.dpadUpWasPressed()) {kS += curStep;}
        if (gamepad1.dpadDownWasPressed()) {kS -= curStep;}


        flywheel.setMotorPower(kS);

        telemetry.addData("curStep (L/R Dpad)","%.6f", curStep );
        telemetry.addData("kS (U/D Dpad)", "%.6f", kS);
        telemetry.addData("RPM", flywheel.getRPM());
        telemetry.addData("Ticks Per Sec", flywheel.getTicksPerSec());
    }
}
