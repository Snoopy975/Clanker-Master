package org.firstinspires.ftc.teamcode.opmodes.auto.presets;

import org.firstinspires.ftc.teamcode.MachineKingsRobot;
import org.firstinspires.ftc.teamcode.opmodes.auto.BaseAuto;

import dev.nextftc.robot.opmode.NextAutonomous;

@NextAutonomous(name = "Red Audience Start | Garden + Scoops", group = "Red Audience Start")
public class RedAud_Garden extends BaseAuto {
    public RedAud_Garden(MachineKingsRobot robot) {
        super(robot, true, true, true, false, false);
    }
}
