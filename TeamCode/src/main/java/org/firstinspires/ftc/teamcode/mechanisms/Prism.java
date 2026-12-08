package org.firstinspires.ftc.teamcode.mechanisms;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.commands.Commands;
import com.qualcomm.robotcore.hardware.HardwareMap;

import java.util.function.BooleanSupplier;

import dev.nextftc.robot.Mechanism;
import org.firstinspires.ftc.teamcode.Prism.Color;
import org.firstinspires.ftc.teamcode.Prism.GoBildaPrismDriver;
import org.firstinspires.ftc.teamcode.Prism.GoBildaPrismDriver.LayerHeight;
import org.firstinspires.ftc.teamcode.Prism.PrismAnimations;

public class Prism implements Mechanism {

    public enum Alliance {
        RED(Color.RED),
        BLUE(Color.BLUE);

        public final Color color;
        Alliance(Color color) {
            this.color = color;
        }
    }

    private final GoBildaPrismDriver prism;
    private final BooleanSupplier isShooting;
    private final BooleanSupplier isUpToSpeed;

    private PrismAnimations.Snakes idleSnake;
    private PrismAnimations.Snakes shootingSnake;
    private PrismAnimations.Snakes readySnake;

    private Alliance alliance;
    private State currentState = null;
    private final int numLeds;

    public enum State {
        IDLE,
        SHOOTING,
        READY
    }

    public Prism(HardwareMap hardwareMap, String deviceName, int numLeds) {
        this(hardwareMap, deviceName, numLeds, Alliance.RED, () -> false, () -> false);
    }

    public Prism(HardwareMap hardwareMap, String deviceName, int numLeds, Alliance alliance) {
        this(hardwareMap, deviceName, numLeds, alliance, () -> false, () -> false);
    }

    public Prism(HardwareMap hardwareMap, String deviceName, int numLeds, BooleanSupplier isShooterReady) {
        this(hardwareMap, deviceName, numLeds, Alliance.RED, isShooterReady, isShooterReady);
    }

    public Prism(HardwareMap hardwareMap, String deviceName, int numLeds, Alliance alliance, BooleanSupplier isShooting, BooleanSupplier isUpToSpeed) {
        this.prism = hardwareMap.get(GoBildaPrismDriver.class, deviceName);
        this.numLeds = numLeds;
        this.isShooting = isShooting;
        this.isUpToSpeed = isUpToSpeed;
        this.alliance = alliance;

        rebuildAnimations();
        setState(State.IDLE);
    }

    public void setAlliance(Alliance alliance) {
        if (this.alliance != alliance) {
            this.alliance = alliance;
            rebuildAnimations();
            if (currentState != null) {
                setState(currentState);
            }
        }
    }

    public Alliance getAlliance() {
        return alliance;
    }

    private void rebuildAnimations() {
        Color mainColor = alliance.color;

        // 1. Regular Snake (Normal Speed: 0.3, Normal Brightness: 70%)
        idleSnake = new PrismAnimations.Snakes(mainColor);
        idleSnake.setSpeed(0.3f);
        idleSnake.setBrightness(70);
        idleSnake.setStartIndex(0);
        idleSnake.setStopIndex(numLeds - 1);

        // 2. Shooting Snake (Faster Speed: 0.8 when shooting)
        shootingSnake = new PrismAnimations.Snakes(mainColor);
        shootingSnake.setSpeed(0.8f);
        shootingSnake.setBrightness(70);
        shootingSnake.setStartIndex(0);
        shootingSnake.setStopIndex(numLeds - 1);

        // 3. Up-To-Speed Snake (Fast Speed: 0.8 + Subtle Brightness Shift: 82% so only your team notices)
        readySnake = new PrismAnimations.Snakes(mainColor);
        readySnake.setSpeed(0.8f);
        readySnake.setBrightness(82);
        readySnake.setStartIndex(0);
        readySnake.setStopIndex(numLeds - 1);
    }

    @Override
    public void periodic() {
        State targetState;
        if (isUpToSpeed.getAsBoolean()) {
            targetState = State.READY;
        } else if (isShooting.getAsBoolean()) {
            targetState = State.SHOOTING;
        } else {
            targetState = State.IDLE;
        }

        if (targetState != currentState) {
            setState(targetState);
        }
    }

    public void setState(State state) {
        this.currentState = state;
        switch (state) {
            case IDLE:
                prism.insertAndUpdateAnimation(LayerHeight.LAYER_0, idleSnake);
                break;
            case SHOOTING:
                prism.insertAndUpdateAnimation(LayerHeight.LAYER_0, shootingSnake);
                break;
            case READY:
                prism.insertAndUpdateAnimation(LayerHeight.LAYER_0, readySnake);
                break;
        }
    }

    public Command setIdleCommand() {
        return Commands.instant(() -> setState(State.IDLE));
    }

    public Command setShootingCommand() {
        return Commands.instant(() -> setState(State.SHOOTING));
    }

    public Command setReadyCommand() {
        return Commands.instant(() -> setState(State.READY));
    }
}
