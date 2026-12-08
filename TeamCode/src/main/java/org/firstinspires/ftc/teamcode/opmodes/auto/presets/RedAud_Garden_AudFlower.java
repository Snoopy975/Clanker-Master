package org.firstinspires.ftc.teamcode.opmodes.auto.presets;

import org.firstinspires.ftc.teamcode.MachineKingsRobot;
import org.firstinspires.ftc.teamcode.opmodes.auto.BaseAuto;

import dev.nextftc.robot.opmode.NextAutonomous;

@NextAutonomous(name = "Red Audience Start | Garden + AudFlower + Scoops", group = "Red Audience Start")
public class RedAud_Garden_AudFlower extends BaseAuto {
    public RedAud_Garden_AudFlower(MachineKingsRobot robot) {
        super(robot, true, true, true, false, true);
    }
}
