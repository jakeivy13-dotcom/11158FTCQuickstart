/*

package org.firstinspires.ftc.teamcode.TestFiles;

import com.bylazar.battery.PanelsBattery;
import com.bylazar.panels.Panels;
import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.bylazar.panels.Panels;

import java.util.Random;


public class PanelsTest extends OpMode {

    public double x = 9;
    Random r = new Random();


    @Override
    public void init() {

    }

    @Override
    public void loop() {
        PanelsTelemetry.INSTANCE.getTelemetry();


        PanelsTelemetry.INSTANCE.getTelemetry().addData("Target Velocity", 8);
        PanelsTelemetry.INSTANCE.getTelemetry().addData("Current Velocity", x);

        x += r.nextDouble() - .5;

        telemetry.update();
        PanelsTelemetry.INSTANCE.getTelemetry().update(telemetry);

    }
}

*/
