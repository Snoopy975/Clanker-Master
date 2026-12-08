package org.firstinspires.ftc.teamcode.opmodes.auto.presets;

import org.firstinspires.ftc.teamcode.MachineKingsRobot;
import org.firstinspires.ftc.teamcode.opmodes.auto.BaseAuto;

import dev.nextftc.robot.opmode.NextAutonomous;

@NextAutonomous(name = "Red Audience Start | PitFlower + Scoops", group = "Red Audience Start")
public class RedAud_PitFlower extends BaseAuto {
    public RedAud_PitFlower(MachineKingsRobot robot) {
        super(robot, true, true, false, true, false);
    }
}
