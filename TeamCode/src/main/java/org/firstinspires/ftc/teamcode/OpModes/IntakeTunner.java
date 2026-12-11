//package org.firstinspires.ftc.teamcode.OpModes;
//
//
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.hardware.DcMotorSimple;
//import com.qualcomm.robotcore.hardware.PIDFCoefficients;
//
//
//@TeleOp
//public class IntakeTunner extends OpMode {
//    public DcMotor intake;
//
//    public double highVelocity = 1110;
//    public double lowVelocity = 900;
//    public double intakePow = -.65;
//    public double intakePow2 = 0;
//    public double intakeTime = .26;
//    public  double n = 0;
//
//
//
//    double curTargetVelocity = 0;
//    boolean isCurTargetVelocityHigh = false;
//
//
//    private double F = 16.9;
//    private double P = 10.5;
//
//    double[] stepSizes = {100.0, 10.0, 1.0, 0.1,0.01, 0.0001};
//    int stepIndex = 1;
//
//
//    PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, .01, 0, F);
//
//
//    @Override
//    public void init() {
//        intake = hardwareMap.get(DcMotorEx.class, "intake");
//        intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//
//        intake.setDirection(DcMotor.Direction.REVERSE);
//
//        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//
//        intake.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
//        telemetry.addLine("Init complete");
//
//    }
//
//    @Override
//    public void loop() {
//        //get gamepad commands
//        //set target velocity
//
//        if (gamepad1.yWasPressed() || gamepad2.yWasPressed()) {
//            if (isCurTargetVelocityHigh) {
//                curTargetVelocity = lowVelocity;
//                isCurTargetVelocityHigh = false;
//            } else {
//                curTargetVelocity = highVelocity;
//                isCurTargetVelocityHigh = true;
//            }
//        }
//
//        if (gamepad1.bWasPressed()) {
//            stepIndex = (stepIndex + 1) % stepSizes.length;
//        }
//        if (gamepad1.aWasPressed() || gamepad2.aWasPressed()) {
//            curTargetVelocity = 0;
//            isCurTargetVelocityHigh = false;
//        }
//
//        if (gamepad1.dpadLeftWasPressed()) {
//            F -= stepSizes[stepIndex];
//            pidfChange();
//        }
//
//        if (gamepad1.dpadRightWasPressed()) {
//            F += stepSizes[stepIndex];
//            pidfChange();
//        }
//
//        if (gamepad1.dpadUpWasPressed()) {
//            P += stepSizes[stepIndex];
//            pidfChange();
//        }
//
//        if (gamepad1.dpadDownWasPressed()) {
//            P -= stepSizes[stepIndex];
//            pidfChange();
//        }
//        if (gamepad1.leftBumperWasPressed()) {
//            if (isCurTargetVelocityHigh) {
//                highVelocity -= stepSizes[stepIndex];
//            } else {
//                lowVelocity -= stepSizes[stepIndex];
//            }
//        }
//        if (gamepad1.rightBumperWasPressed()) {
//            if (isCurTargetVelocityHigh) {
//                highVelocity += stepSizes[stepIndex];
//            } else {
//                lowVelocity += stepSizes[stepIndex];
//            }
//        }
//
//        if (gamepad2.dpadUpWasPressed()) {intakePow += stepSizes[stepIndex];}
//        if (gamepad2.dpadDownWasPressed()) {intakePow -= stepSizes[stepIndex];}
//
//
//        if (gamepad2.dpadRightWasPressed()) {intakeTime += stepSizes[stepIndex];}
//        if (gamepad2.dpadLeftWasPressed()) {intakeTime -= stepSizes[stepIndex];}
//
//
//        intake.setPower(0);
//
//        if (gamepad2.xWasPressed()){
//            intakePow2 = intakePow;
//            resetRuntime();
//        }
//
//        if (gamepad2.x) {
//            if (getRuntime() > .15){
//                intakePow2 = 0;
//            }
//            if (getRuntime() > intakeTime + .175){
//                resetRuntime();
//                intakePow2 = intakePow;
//            }
//
//
//            intake.setPower(gamepad2.left_stick_y + intakePow2);
//
//        } else{intake.setPower(0);}
//            double curVelocity = flywheelMotor.getVelocity();
//            double error = curTargetVelocity - curVelocity;
//            flywheelMotor.setVelocity(curTargetVelocity);
//
//
//       /* if (gamepad2.x){
//            if ((error < 50) && (error > -50)){
//
//                intake.setPower(gamepad2.left_stick_y);
//
//            }
//            else {intake.setPower(0);}
//        }*/
//
//
//        //SO VELOCITY and RPM are different, the max velocity is apparently is 2,800.
//        //Set telemetry
//        telemetry.addLine("Controller Schemes tends to be Y=Up; A=Down; B=Right; X=Left  ");
//        telemetry.addData("Target Velocity", curTargetVelocity);
//        telemetry.addData("Current Velocity", "%.2f", curVelocity);
//        telemetry.addData("Error", "%.2f", error);
//        telemetry.addLine("Y to change from high velocity to low velocity & vice versa, A to turn off");
//        telemetry.addLine("-----------------");
//
//        telemetry.addData("HighVelocity", highVelocity);
//        telemetry.addData("LowVelocity", lowVelocity);
//        telemetry.addLine("Use Bumpers to decrease/increase high and low velocities");
//        telemetry.addLine("-----------------");
//
//        telemetry.addData("Tuning P", "%.4f (D-Pad U/D)", P);
//        telemetry.addData("Tuning F", "%.4f (D-Pad L/R)", F);
//        telemetry.addData("Step Size", "%.4f (B Button)", stepSizes[stepIndex]);
//        telemetry.addLine("-----------------");
//        telemetry.addLine("-----------------");
//        telemetry.addLine("Other Data");
//        telemetry.addData("flywheelMotor.getPIDFCoefficients",  flywheelMotor.getPIDFCoefficients(flywheelMotor.getMode()));
//
//        telemetry.addData("intakeTime Hold Gamepad2 X to shoot", intakeTime);
//
//
//
//        telemetry.update();
//
//    }
//    public void pidfChange(){
//        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, .01, 0, F);
//        intake.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
//
//    }
//}
