package org.firstinspires.ftc.teamcode.TestFiles;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Mechanisms.AprilTagWebcam;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;
import org.openftc.apriltag.AprilTagDetection;

@TeleOp
public class AprilTagWebcamTest extends OpMode {


    AprilTagWebcam webcam = new AprilTagWebcam();


    @Override
    public void init() {

        webcam.init(hardwareMap, telemetry);
    }


    @Override
    public void loop() {

        webcam.update();
        AprilTagSingleDetection Id20 = webcam.getTagBySpecific(20);
        webcam.displayDetectionTelemetry(Id20);

    }
}
