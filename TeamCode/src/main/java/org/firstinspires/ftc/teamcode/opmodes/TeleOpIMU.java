package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.drive.MecanumDrive;
import org.firstinspires.ftc.teamcode.drive.VelocityLimiter;
import org.firstinspires.ftc.teamcode.hardware.RobotoHardware;

@TeleOp
public class TeleOpIMU extends OpMode {
    RobotoHardware robot = new RobotoHardware();
    MecanumDrive mecanum = new MecanumDrive();
    VelocityLimiter limiter = new VelocityLimiter();

    double lY=0, lX=0, rX=0;
    int colectorGiro = 0;

    IMU imu;

    @Override
    public void init(){
        robot.init(hardwareMap);

        imu = hardwareMap.get(IMU.class, "imu");

        telemetry.addData("IMU", imu != null ? "Encontrado" : "Nulo");
        telemetry.update();

        imu.initialize(new IMU.Parameters(
                new RevHubOrientationOnRobot(
                        RevHubOrientationOnRobot.LogoFacingDirection.UP,
                        RevHubOrientationOnRobot.UsbFacingDirection.BACKWARD
                )
        ));
    }

    @Override
    public void start() {
        imu.resetYaw();
    }

    @Override
    public void loop(){
        lY = -gamepad1.left_stick_y;
        lX = gamepad1.left_stick_x;
        rX = gamepad1.right_stick_x;

        double heading = imu.getRobotYawPitchRollAngles()
                .getYaw(AngleUnit.RADIANS);

        double rotX = lX * Math.cos(-heading) - lY * Math.sin(-heading);
        double rotY = lX * Math.sin(-heading) + lY * Math.cos(-heading);

        double[] vel = mecanum.calculate(rotY, rotX, rX);

        vel = limiter.calculate(
                vel,
                gamepad1.rightBumperWasPressed(),
                gamepad1.leftBumperWasPressed()
        );

        if(gamepad1.b){
            robot.motorFL.setMotorSpeed(0);
            robot.motorFR.setMotorSpeed(0);
            robot.motorBL.setMotorSpeed(0);
            robot.motorBR.setMotorSpeed(0);
        }
        else {
            robot.motorFL.setMotorSpeed(vel[0]);
            robot.motorFR.setMotorSpeed(vel[1]);
            robot.motorBL.setMotorSpeed(vel[2]);
            robot.motorBR.setMotorSpeed(vel[3]);
        }

        if(gamepad1.dpad_up) colectorGiro = 1;
        else if(gamepad1.dpad_down) colectorGiro = -1;
        else if(gamepad1.dpad_right) colectorGiro = 0;

        robot.colector.setMotorSpeed(colectorGiro);

        telemetry.addData("Heading", heading);
        telemetry.addData("lX original", lX);
        telemetry.addData("lY original", lY);
        telemetry.addData("rotX", rotX);
        telemetry.addData("rotY", rotY);
        telemetry.update();

    }
}
