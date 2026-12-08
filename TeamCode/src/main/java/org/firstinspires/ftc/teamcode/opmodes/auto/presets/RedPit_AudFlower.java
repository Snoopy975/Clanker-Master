package org.firstinspires.ftc.teamcode.opmodes.auto.presets;

import org.firstinspires.ftc.teamcode.MachineKingsRobot;
import org.firstinspires.ftc.teamcode.opmodes.auto.BaseAuto;

import dev.nextftc.robot.opmode.NextAutonomous;

@NextAutonomous(name = "Red Pit Start | AudFlower + Scoops", group = "Red Pit Start")
public class RedPit_AudFlower extends BaseAuto {
    public RedPit_AudFlower(MachineKingsRobot robot) {
        super(robot, true, false, false, false, true);
    }
}
