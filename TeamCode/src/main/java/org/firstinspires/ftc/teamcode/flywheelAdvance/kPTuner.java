package org.firstinspires.ftc.teamcode.flywheelAdvance;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class kPTuner extends OpMode {

    Flywheel flywheel = new Flywheel();

    double[] stepSizes = {0.000001, 0.00001, .001, 0.001,.01};
    double curStep = 0;
    int stepIndex = 3;

    public double kV = 0;
    public double kS = 0; // Unknown for now
    public double kP = 0;
    public double goalRPM = 1500;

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

        if (gamepad1.dpadUpWasPressed()) {
            kP += curStep;}
        if (gamepad1.dpadDownWasPressed()) {
            kP -= curStep;}

        if (gamepad1.yWasPressed()) {goalRPM = goalRPM==1500 ? 800:1500; }

        double power = (kV*goalRPM)+kS;
        double error = goalRPM - flywheel.getRPM();
        double feedback = error*kP;

        flywheel.setMotorPower(power);

        telemetry.addData("curStep (L/R Dpad)","%.6f", curStep );
        telemetry.addData("kV (U/D Dpad)", "%.6f", kP);
        telemetry.addData("Error",  error);
        telemetry.addData("RPM", flywheel.getRPM());
        telemetry.addData("Ticks Per Sec", flywheel.getTicksPerSec());




    }
}
