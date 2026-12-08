package org.firstinspires.ftc.teamcode.opmodes.auto.presets;

import org.firstinspires.ftc.teamcode.MachineKingsRobot;
import org.firstinspires.ftc.teamcode.opmodes.auto.BaseAuto;

import dev.nextftc.robot.opmode.NextAutonomous;

@NextAutonomous(name = "Red Pit Start | Garden + PitFlower + Scoops", group = "Red Pit Start")
public class RedPit_Garden_PitFlower extends BaseAuto {
    public RedPit_Garden_PitFlower(MachineKingsRobot robot) {
        super(robot, true, false, true, true, false);
    }
}
