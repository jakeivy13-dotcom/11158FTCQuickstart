package org.firstinspires.ftc.teamcode.Mechanisms;

import android.util.Size;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

import java.util.ArrayList;
import java.util.List;

public class AprilTagWebcam {
    private AprilTagProcessor aprilTagProcessor;
    private VisionPortal visionPortal;
    private List<AprilTagDetection> detectedTags = new ArrayList<>();
    private Telemetry telemetry;
    final private double MAX_ROLL_DEG = 90.0;


    public void init(HardwareMap hwMap, Telemetry telemetry) {
        this.telemetry = telemetry;
        aprilTagProcessor = new AprilTagProcessor.Builder()
                .setDrawTagID(true)
                .setDrawTagOutline(true)
                .setDrawAxes(true)
                .setDrawCubeProjection(true)
                .setOutputUnits(DistanceUnit.INCH, AngleUnit.DEGREES)
                .setLensIntrinsics(633.701, 633.701, 326.895, 239.61)
                .build();

        VisionPortal.Builder builder = new VisionPortal.Builder();
        builder.setCamera(hwMap.get(WebcamName.class, "Webcam 1"));
        builder.setCameraResolution(new Size(640, 480));
        builder.addProcessor(aprilTagProcessor);

        visionPortal = builder
                .setStreamFormat(VisionPortal.StreamFormat.YUY2)
                .setCameraResolution(new Size(640, 480))
                .build();
    }

    public void update() {
        detectedTags = aprilTagProcessor.getDetections();
    }

    public List<AprilTagDetection> getDetectedTags() {
        return detectedTags;
    }

    public void displayDetectionTelemetry(AprilTagDetection detection) {
        if (detection == null) {
            return;
        }

        if (detection instanceof AprilTagSingleDetection) {
            AprilTagSingleDetection singleTag = (AprilTagSingleDetection) detection;

            if (singleTag.metadata != null) {
                telemetry.addLine(String.format("\n==== (ID %d) %s", singleTag.id, singleTag.metadata.name));
                telemetry.addLine(String.format("XYZ %6.1f %6.1f %6.1f (inch)", singleTag.ftcPose.x, singleTag.ftcPose.y, singleTag.ftcPose.z));
                telemetry.addLine(String.format("PRY %6.1f %6.1f %6.1f (deg)", singleTag.ftcPose.pitch, singleTag.ftcPose.roll, singleTag.ftcPose.yaw));
                telemetry.addLine(String.format("RBE %6.1f %6.1f %6.1f (inch, deg, deg)", singleTag.ftcPose.range, singleTag.ftcPose.bearing, singleTag.ftcPose.elevation));
            } else {
                telemetry.addLine(String.format("\n==== (ID %d) Unknown", singleTag.id));
                telemetry.addLine(String.format("Center %6.0f %6.0f (pixels)", singleTag.center.x, singleTag.center.y));
            }
        } else if (detection instanceof AprilTagClusterDetection) {
            AprilTagClusterDetection cluster = (AprilTagClusterDetection) detection;
            String name = (cluster.metadata != null) ? cluster.metadata.name : "Unknown Cluster";
            telemetry.addLine(String.format("\n==== (Cluster) %s", name));
            telemetry.addLine(String.format("XYZ %6.1f %6.1f %6.1f (inch)", cluster.ftcPose.x, cluster.ftcPose.y, cluster.ftcPose.z));
        }
    }



    public AprilTagSingleDetection getTagBySpecific(int id) {
        for (AprilTagDetection detection : detectedTags) {
            if (detection instanceof AprilTagSingleDetection) {
                AprilTagSingleDetection singleTag = (AprilTagSingleDetection) detection;
                if (singleTag.id == id) {
                    return singleTag;
                }
            }
        }
        return null;
    }
    public double[] getAprilTagCords(int id){
        AprilTagSingleDetection detection = getTagBySpecific(id);
        if (detection == null)
            return null;
        return new double[]{detection.ftcPose.x, detection.ftcPose.y, detection.ftcPose.z};
    }
    public double[] getAprilTagCords(){
        AprilTagDetection bestTag = selectBestTarget();
        if (bestTag == null)
            return null;
        if (bestTag instanceof AprilTagSingleDetection){
            AprilTagSingleDetection singleID = (AprilTagSingleDetection) bestTag;
            return new double[]{singleID.ftcPose.x, singleID.ftcPose.y, singleID.ftcPose.z};
        }
        AprilTagClusterDetection clusterID = (AprilTagClusterDetection) bestTag;
        return new double[] {clusterID.ftcPose.x, clusterID.ftcPose.y, clusterID.ftcPose.z};
    }
    public AprilTagDetection selectBestTarget() {
        AprilTagClusterDetection bestCluster = null;
        AprilTagSingleDetection bestSingle = null;

        for (AprilTagDetection detection : detectedTags) {
            if (detection.ftcPose == null) {
                continue;
            }
            if (Math.abs(detection.ftcPose.roll) > MAX_ROLL_DEG) { // Max roll is for rotated April Tags
                continue;
            }

            if (detection instanceof AprilTagClusterDetection) {
                AprilTagClusterDetection cluster = (AprilTagClusterDetection) detection;
                if (bestCluster == null || cluster.ftcPose.range < bestCluster.ftcPose.range) {
                    bestCluster = cluster;
                }
            } else if (detection instanceof AprilTagSingleDetection) {
                AprilTagSingleDetection single = (AprilTagSingleDetection) detection;
                if (bestSingle == null || single.ftcPose.range < bestSingle.ftcPose.range) {
                    bestSingle = single;
                }
            }
        }
        return bestCluster != null ? bestCluster : bestSingle;
    }
    public void stopVision() {
        if (visionPortal != null) {
            visionPortal.close();
        }
    }
}
