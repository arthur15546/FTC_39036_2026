package org.firstinspires.ftc.teamcode.hardware;

import com.qualcomm.robotcore.hardware.HardwareMap;

public class RobotoHardware {
    public Motor motorFL = new Motor();
    public Motor motorFR = new Motor();
    public Motor motorBL = new Motor();
    public Motor motorBR = new Motor();

    public Motor colector = new Motor();
    public Motor climb = new Motor();
    public Motor tiro = new Motor();

    public void init(HardwareMap hardwareMap) {
        motorFL.init(hardwareMap, "motorFL", false, 140);
        motorFR.init(hardwareMap, "motorFR", true, 140);
        motorBL.init(hardwareMap, "motorBL", false, 140);
        motorBR.init(hardwareMap, "motorBR", true, 140);
        colector.init(hardwareMap, "coletor", true, 2800);
        climb.init(hardwareMap, "climb", false, 2800);
        tiro.init(hardwareMap, "tiro", true, 2800);
    }

}
