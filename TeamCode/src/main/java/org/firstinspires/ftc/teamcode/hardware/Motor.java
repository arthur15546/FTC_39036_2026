package org.firstinspires.ftc.teamcode.hardware;

import com.qualcomm.ftccommon.FtcAboutActivity;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Motor {
    private DcMotorEx motor;
    private boolean reversed = false;
    private double MaxTicksPerSecond;

    public void init(HardwareMap hardwareMap, String motorName, boolean reversed, double MaxTicksPerSecond) {
        motor = hardwareMap.get(DcMotorEx.class, motorName);
        motor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        motor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        this.reversed = reversed;
    }

    public void setMotorSpeed(double power) {
        if(this.reversed){
            motor.setVelocity(-(this.MaxTicksPerSecond * power));
        }
        else {
            motor.setVelocity(this.MaxTicksPerSecond * power);
        }
    }
}
