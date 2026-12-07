package org.firstinspires.ftc.teamcode.OpModes;
import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.sun.tools.javac.util.Constants;
/*
import org.firstinspires.ftc.teamcode.Mechanisms.Flywheel;


@TeleOp(name = "Pedro + Flywheel TeleOp")
public class PedroFlywheelTeleOp extends OpMode {
    private Follower follower;
    private Flywheel flywheel;

    @Override
    public void init() {
        Constants.setConstants(FConstants.class, LConstants.class);
        follower = new Follower(hardwareMap, FConstants.class, LConstants.class);
        flywheel = new Flywheel(hardwareMap);
    }

    @Override
    public void start() {
        follower.startTeleopDrive();
    }

    @Override
    public void loop() {
        // 1. Always update Pedro Pathing every loop
        follower.set(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x,
                true
        );
        follower.update();

        // 2. Control Flywheel
        if (gamepad1.right_trigger > 0.1) {
            flywheel.updatePIDF(); // Keeps live-tuned Panels values updated
            flywheel.setTargetVelocity(Flywheel.targetVelocity);
        } else {
            flywheel.stop();
        }

        // 3. Telemetry to check velocity recovery
        telemetry.addData("Target Velocity", Flywheel.targetVelocity);
        telemetry.addData("Actual Velocity", flywheel.getCurrentVelocity());
        telemetry.update();
    }
}
*/