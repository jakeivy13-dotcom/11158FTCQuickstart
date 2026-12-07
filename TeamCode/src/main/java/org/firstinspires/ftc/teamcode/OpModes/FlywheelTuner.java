/*
package org.firstinspires.ftc.teamcode.OpModes;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.controller.SimpleMotorFeedforward;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class FlywheelTuner extends SubsystemBase {
    // Replace with your actual motor controller and encoder setup (or CAN motor controller)
    private final PWMSparkMax motor = new PWMSparkMax(0);
    private final Encoder encoder = new Encoder(0, 1);

    private double kS = 0.0;
    private double kV = 0.0;
    private double kA = 0.0;
    private double kP = 0.0;
    private double kI = 0.0;
    private double kD = 0.0;

    private SimpleMotorFeedforward feedforward = new SimpleMotorFeedforward(kS, kV, kA);
    private final PIDController pid = new PIDController(kP, kI, kD);

    // Target velocity in encoder units per second (e.g., rad/s or RPM if scaled)
    private double setpoint = 0.0;

    public FlywheelTuner() {
        // Example: convert encoder ticks per second to radians per second
        encoder.setDistancePerPulse((2.0 * Math.PI) / 2048.0);

        SmartDashboard.putNumber("Flywheel/Setpoint", setpoint);
        SmartDashboard.putNumber("Flywheel/kS", kS);
        SmartDashboard.putNumber("Flywheel/kV", kV);
        SmartDashboard.putNumber("Flywheel/kA", kA);
        SmartDashboard.putNumber("Flywheel/kP", kP);
        SmartDashboard.putNumber("Flywheel/kI", kI);
        SmartDashboard.putNumber("Flywheel/kD", kD);
    }

    @Override
    public void periodic() {
        setpoint = SmartDashboard.getNumber("Flywheel/Setpoint", setpoint);

        double newKs = SmartDashboard.getNumber("Flywheel/kS", kS);
        double newKv = SmartDashboard.getNumber("Flywheel/kV", kV);
        double newKa = SmartDashboard.getNumber("Flywheel/kA", kA);
        if (newKs != kS || newKv != kV || newKa != kA) {
            kS = newKs;
            kV = newKv;
            kA = newKa;
            feedforward = new SimpleMotorFeedforward(kS, kV, kA);
        }

        double newKp = SmartDashboard.getNumber("Flywheel/kP", kP);
        double newKi = SmartDashboard.getNumber("Flywheel/kI", kI);
        double newKd = SmartDashboard.getNumber("Flywheel/kD", kD);
        if (newKp != kP || newKi != kI || newKd != kD) {
            kP = newKp;
            kI = newKi;
            kD = newKd;
            pid.setPID(kP, kI, kD);
        }

        double measurement = encoder.getRate();
        double ffVolts = feedforward.calculate(setpoint);
        double pidVolts = pid.calculate(measurement, setpoint);

        // Clamp to safe battery voltage range
        double outputVolts = Math.max(-12.0, Math.min(12.0, ffVolts + pidVolts));
        motor.setVoltage(outputVolts);

        SmartDashboard.putNumber("Flywheel/Velocity", measurement);
        SmartDashboard.putNumber("Flywheel/Error", setpoint - measurement);
        SmartDashboard.putNumber("Flywheel/Voltage", outputVolts);
    }
}
*/
