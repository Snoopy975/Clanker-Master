package org.firstinspires.ftc.teamcode.opmodes.auto.presets;

import org.firstinspires.ftc.teamcode.MachineKingsRobot;
import org.firstinspires.ftc.teamcode.opmodes.auto.BaseAuto;

import dev.nextftc.robot.opmode.NextAutonomous;

@NextAutonomous(name = "Red Pit Start | Garden + Scoops", group = "Red Pit Start")
public class RedPit_Garden extends BaseAuto {
    public RedPit_Garden(MachineKingsRobot robot) {
        super(robot, true, false, true, false, false);
    }
}
