package org.firstinspires.ftc.teamcode.opmodes.teleop;

import org.firstinspires.ftc.teamcode.MachineKingsRobot;
import org.firstinspires.ftc.teamcode.mechanisms.Prism;

import dev.nextftc.robot.opmode.NextTeleop;

@NextTeleop(name = "Blue TeleOp", group = "TeleOp")
public class BlueTele extends BaseTele {

    public BlueTele(MachineKingsRobot robot) {
        super(robot, Prism.Alliance.BLUE);
    }
}
