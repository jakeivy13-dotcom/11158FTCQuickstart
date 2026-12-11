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
        AprilTagSingleDetection Id = webcam.getTagBySpecific(30);
        webcam.displayDetectionTelemetry(Id);
        AprilTagSingleDetection Id1 = webcam.getTagBySpecific(31);
        webcam.displayDetectionTelemetry(Id1);
        AprilTagSingleDetection Id2 = webcam.getTagBySpecific(32);
        webcam.displayDetectionTelemetry(Id2);

    }
}
