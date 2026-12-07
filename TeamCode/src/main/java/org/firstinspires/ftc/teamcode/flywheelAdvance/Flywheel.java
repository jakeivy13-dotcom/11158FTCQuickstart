package org.firstinspires.ftc.teamcode.flywheelAdvance;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Flywheel {

    private DcMotorEx flywheelMotor;

    private double EncoderTPM = 28;
    private double kV, kS, kP;
    private double gearRatio = 1; //Prolly 1

    public void init(HardwareMap hwMap){

        flywheelMotor = hwMap.get(DcMotorEx.class, "outtake");
        flywheelMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        flywheelMotor.setDirection(DcMotor.Direction.REVERSE);
    }

    public void setMotorPower(double power){
        flywheelMotor.setPower(power);
    }

    public double getTicksPerSec(){
        return flywheelMotor.getVelocity();
    }

    public double getRPM(){
        return ( (getTicksPerSec()/EncoderTPM)*60)/gearRatio;

    }
}
