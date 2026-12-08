package org.firstinspires.ftc.teamcode.opmodes.auto.presets;

import org.firstinspires.ftc.teamcode.MachineKingsRobot;
import org.firstinspires.ftc.teamcode.opmodes.auto.BaseAuto;

import dev.nextftc.robot.opmode.NextAutonomous;

@NextAutonomous(name = "Blue Pit Start | Garden + PitFlower + Scoops", group = "Blue Pit Start")
public class BluePit_Garden_PitFlower extends BaseAuto {
    public BluePit_Garden_PitFlower(MachineKingsRobot robot) {
        super(robot, false, false, true, true, false);
    }
}
