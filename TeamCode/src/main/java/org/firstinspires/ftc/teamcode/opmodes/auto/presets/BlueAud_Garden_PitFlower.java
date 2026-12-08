package org.firstinspires.ftc.teamcode.opmodes.auto.presets;

import org.firstinspires.ftc.teamcode.MachineKingsRobot;
import org.firstinspires.ftc.teamcode.opmodes.auto.BaseAuto;

import dev.nextftc.robot.opmode.NextAutonomous;

@NextAutonomous(name = "Blue Audience Start | Garden + PitFlower + Scoops", group = "Blue Audience Start")
public class BlueAud_Garden_PitFlower extends BaseAuto {
    public BlueAud_Garden_PitFlower(MachineKingsRobot robot) {
        super(robot, false, true, true, true, false);
    }
}
