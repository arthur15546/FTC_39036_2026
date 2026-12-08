package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.drive.MecanumDrive;
import org.firstinspires.ftc.teamcode.drive.VelocityLimiter;
import org.firstinspires.ftc.teamcode.hardware.RobotoHardware;

@TeleOp
public class TeleOpMode extends OpMode {
    RobotoHardware robot = new RobotoHardware();
    MecanumDrive mecanum = new MecanumDrive();
    VelocityLimiter limiter = new VelocityLimiter();

    double lY=0, lX=0, rX=0;
    double climbGiro = 0;
    double colectorGiro = 0;
    double tiroGiro = 0;

    @Override
    public void init(){
        robot.init(hardwareMap);

        //http://192.168.43.1:8080/dash
        telemetry = new MultipleTelemetry(
                telemetry,
                FtcDashboard.getInstance().getTelemetry()
        );
    }

    @Override
    public void loop(){
        lY = -gamepad1.left_stick_y;
        lX = gamepad1.left_stick_x;
        rX = gamepad1.right_stick_x;

        double[] vel = mecanum.calculate(lY, lX, rX);

        vel = limiter.calculate(
                vel,
                gamepad1.rightBumperWasPressed(),
                gamepad1.leftBumperWasPressed()
        );
        if(gamepad1.b) {
            vel[0] = 0;
            vel[1] = 0;
            vel[2] = 0;
            vel[3] = 0;
        }

        robot.motorFL.setMotorSpeed(vel[0]);
        robot.motorFR.setMotorSpeed(vel[1]);
        robot.motorBL.setMotorSpeed(vel[2]);
        robot.motorBR.setMotorSpeed(vel[3]);

        if(gamepad1.dpad_up) {
            colectorGiro = 0.7;
            climbGiro = 1;
        }
        else if(gamepad1.dpad_down){
            colectorGiro = -0.7;
            climbGiro = -1;
        }
        else if(gamepad1.dpad_right){
            colectorGiro = 0;
            climbGiro = 0;
        }
        else if(gamepad1.dpad_left){
            colectorGiro = -0.7;
            climbGiro = 0;
        }

        robot.colector.setMotorSpeed(colectorGiro);
        robot.climb.setMotorSpeed(climbGiro);

        if(gamepad1.y){
            tiroGiro = 0;
        }
        else if(gamepad1.a){
            tiroGiro = 1;
        }
        robot.tiro.setMotorSpeed(tiroGiro);

        if(gamepad2.x){
            colectorGiro = -gamepad2.left_stick_y;
        }
        if(gamepad2.y){
            climbGiro = -gamepad2.left_stick_y;
        }
        if(gamepad2.b){
            tiroGiro = -gamepad2.left_stick_y;
        }

        telemetry.addData("lY", "%.3f", lY);
        telemetry.addData("lX", "%.3f", lX);
        telemetry.addData("rX", "%.3f", rX);

        telemetry.addData("FL", "%.3f", vel[0]);
        telemetry.addData("FR", "%.3f", vel[1]);
        telemetry.addData("BL", "%.3f", vel[2]);
        telemetry.addData("BR", "%.3f", vel[3]);

        telemetry.addData("tiro", tiroGiro);
        telemetry.addData("colector", colectorGiro);
        telemetry.addData("climb", climbGiro);

        telemetry.update();
    }
}
