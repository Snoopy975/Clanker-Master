package org.firstinspires.ftc.teamcode.opmodes.auto.presets;

import org.firstinspires.ftc.teamcode.MachineKingsRobot;
import org.firstinspires.ftc.teamcode.opmodes.auto.BaseAuto;

import dev.nextftc.robot.opmode.NextAutonomous;

@NextAutonomous(name = "Blue Audience Start | Garden + PitFlower + AudFlower + Scoops", group = "Blue Audience Start")
public class BlueAud_Garden_PitFlower_AudFlower extends BaseAuto {
    public BlueAud_Garden_PitFlower_AudFlower(MachineKingsRobot robot) {
        super(robot, false, true, true, true, true);
    }
}
