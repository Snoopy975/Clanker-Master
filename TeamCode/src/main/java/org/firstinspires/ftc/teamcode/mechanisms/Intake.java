package org.firstinspires.ftc.teamcode.mechanisms;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.data.Config;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;

public class Intake implements Mechanism {
    public final NextMotor motor = new NextMotor(RobotController.controlHub(), Config.intake);

    private double throttle = 0;

    public void setThrottle(double t) {
        throttle = t;
        motor.setThrottle(t);
    }

    public double getThrottle() {
        return throttle;
    }

    public void run() {
        setThrottle(1.0);
    }

    public void out() {
        setThrottle(-1.0);
    }

    public void stop() {
        setThrottle(0);
    }

    /** Immediate stop. */
    public void halt() {
        stop();
    }

    public Command runCommand() {
        return infinite(() -> setThrottle(1.0));
    }

    public Command outCommand() {
        return instant(() -> setThrottle(-1.0));
    }

    public Command stopCommand() {
        return instant(() -> setThrottle(0));
    }
}
