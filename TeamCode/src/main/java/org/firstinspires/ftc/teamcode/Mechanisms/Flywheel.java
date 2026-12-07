package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class Flywheel {
    private final DcMotorEx flywheelMotor;

    // Tune these values live in Panels
    public static double kP = 10.0;
    public static double kI = 0.0;
    public static double kD = 0.0;
    public static double kF = 13.5;
    public static double targetVelocity = 1500.0; // Ticks per second

    public Flywheel(HardwareMap hardwareMap) {
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "flywheel");

        // Use FLOAT so the flywheel coasts instead of violently braking
        flywheelMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // Reverse if needed:
        // flywheelMotor.setDirection(DcMotorEx.Direction.REVERSE);

        updatePIDF();
    }

    public void updatePIDF() {
        flywheelMotor.setPIDFCoefficients(
                DcMotor.RunMode.RUN_USING_ENCODER,
                new PIDFCoefficients(kP, kI, kD, kF)
        );
    }

    public void setTargetVelocity(double ticksPerSecond) {
        flywheelMotor.setVelocity(ticksPerSecond);
    }

    public void stop() {
        flywheelMotor.setVelocity(0);
    }

    public double getCurrentVelocity() {
        return flywheelMotor.getVelocity();
    }
}
