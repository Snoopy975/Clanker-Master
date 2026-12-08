package org.firstinspires.ftc.teamcode.opmodes.teleop;

import org.firstinspires.ftc.teamcode.MachineKingsRobot;
import org.firstinspires.ftc.teamcode.mechanisms.Prism;

import dev.nextftc.robot.opmode.NextOpMode;

public abstract class BaseTele extends NextOpMode {

    protected final MachineKingsRobot robot;
    protected final Prism.Alliance alliance;
    protected Prism prism;

    protected BaseTele(MachineKingsRobot robot, Prism.Alliance alliance) {
        super(robot);
        this.robot = robot;
        this.alliance = alliance;
    }

    @Override
    public void start() {
        // Initialize Prism LED mechanism for selected alliance
        prism = new Prism(
                hardwareMap,
                "prism",
                54,
                alliance,
                () -> gamepad1.right_trigger > 0.1 || gamepad2.right_trigger > 0.1,
                () -> robot.flywheel.getThrottle() > 0.7 && robot.turret.isAimed(2.0)
        );

        if (alliance == Prism.Alliance.RED) {
            robot.turret.setTagIdRange(30, 37);
        } else {
            robot.turret.setTagIdRange(38, 45);
        }
    }

    @Override
    public void periodic() {
        // 1. Field-centric drive
        double heading = 0.0;
        robot.drive.driveFieldCentric(
                -gamepad1.left_stick_y,
                gamepad1.left_stick_x,
                gamepad1.right_stick_x,
                heading
        );

        // 2. Drive controls: heading reset & slow mode
        if (gamepad1.y) {
            robot.drive.resetFieldCentricHeading(heading);
        }
        robot.drive.setSlowMode(gamepad1.left_bumper);

        // 3. Intake controls (turned simple on/off)
        if (gamepad1.right_bumper) {
            robot.Intake.run();
        } else if (gamepad1.a) {
            robot.Intake.out();
        } else {
            robot.Intake.stop();
        }

        // 4. Flywheel / Shooter controls
        if (gamepad1.right_trigger > 0.1 || gamepad2.right_trigger > 0.1) {
            robot.flywheel.setThrottle(1.0);
        } else {
            robot.flywheel.stop();
        }

        // 5. Turret tracking & feedback telemetry
        telemetry.addData("Alliance", alliance);
        telemetry.addData("Turret State", robot.turret.getState());
        telemetry.addData("Turret Tag Visible", robot.turret.isTagVisible());
        if (robot.turret.isTagVisible()) {
            telemetry.addData("Target Tag ID", robot.turret.getTagId());
            telemetry.addData("Tag Distance (in)", "%.1f", robot.turret.getTagDistanceIn());
            telemetry.addData("Turret Aim Error (deg)", "%.2f", robot.turret.getLastTx());
            telemetry.addData("Turret Aimed", robot.turret.isAimed(2.0));
        }

        // 6. Intake telemetry
        telemetry.addData("Intake Power", "%.1f", robot.Intake.getThrottle());

        // 7. Update Prism LED animation state
        if (prism != null) {
            prism.periodic();
        }
    }
}
