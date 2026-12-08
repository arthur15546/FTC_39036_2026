package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.hardware.RobotoHardware;

@Autonomous
public class AutonomusMode extends OpMode {
    RobotoHardware robot = new RobotoHardware();
    ElapsedTime timer = new ElapsedTime();

    @Override
    public void init(){
        robot.init(hardwareMap);
    }

    @Override
    public void start(){
        timer.reset();
    }

    @Override
    public void loop(){
        if (timer.seconds() < 0.5) {
            robot.motorFL.setMotorSpeed(1);
            robot.motorFR.setMotorSpeed(1);
            robot.motorBL.setMotorSpeed(1);
            robot.motorBR.setMotorSpeed(1);
        } else {
            robot.motorFL.setMotorSpeed(0);
            robot.motorFR.setMotorSpeed(0);
            robot.motorBL.setMotorSpeed(0);
            robot.motorBR.setMotorSpeed(0);
        }
    }
}
