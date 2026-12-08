package org.firstinspires.ftc.teamcode.opmodes.teleop;

import org.firstinspires.ftc.teamcode.MachineKingsRobot;
import org.firstinspires.ftc.teamcode.mechanisms.Prism;

import dev.nextftc.robot.opmode.NextTeleop;

@NextTeleop(name = "Red TeleOp", group = "TeleOp")
public class RedTele extends BaseTele {

    public RedTele(MachineKingsRobot robot) {
        super(robot, Prism.Alliance.RED);
    }
}
