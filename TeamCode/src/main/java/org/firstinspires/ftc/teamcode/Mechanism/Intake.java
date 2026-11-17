package org.firstinspires.ftc.teamcode.Mechanism;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;
import static dev.nextftc.units.Units.Inches;

import android.util.Config;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.commands.Commands;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.units.measuretypes.AngularVelocity;

public class Intake implements Mechanism {
    NextMotor motor = new NextMotor("intake");
    private IntakeState intakeState;
    public enum IntakeState {
        FORWARD,
        REVERSE,
        OFF
    }

    private double power;
    private final double forward = 1.0;
    private final double reverse = -1.0;
    private final double off = 0.0;

    private AngularVelocity speed;
    public Intake(){
        intakeState = IntakeState.OFF;
        power = off;

        motor.setDirection(NextMotor.Direction.REVERSE);
    }

    private void setState(IntakeState intakeState) {
        this.intakeState = intakeState;
    }

    public Command setSpeed(IntakeState s) {
        return instant(() -> this.setState(s));
    }

    public double getSpeed(){
        return motor.getThrottle();
    }

    public void cycle(){
        if (intakeState == IntakeState.FORWARD) intakeState = IntakeState.REVERSE;
        else if (intakeState == IntakeState.REVERSE)  intakeState = IntakeState.OFF;
        else intakeState = IntakeState.FORWARD;
    }


    @Override
    public void periodic() {
        switch (intakeState) {
            case FORWARD:
                motor.setThrottle(forward);
                break;
            case REVERSE:
                motor.setThrottle(reverse);
                break;
            case OFF:
                motor.setThrottle(off);
                break;
        }
    }
}
