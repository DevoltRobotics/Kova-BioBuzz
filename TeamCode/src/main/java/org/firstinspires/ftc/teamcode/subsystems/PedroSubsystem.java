package org.firstinspires.ftc.teamcode.subsystems;

import com.bylazar.field.PanelsField;
import com.bylazar.telemetry.PanelsTelemetry;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.pedro.Constants;

public class PedroSubsystem extends SubsystemBase {
    public final Follower follower;

    public PedroSubsystem(HardwareMap hardwareMap) {
        this.follower = Constants.create(hardwareMap);
    }

    @Override
    public void periodic() {
        follower.update();
        PanelsTelemetry.INSTANCE.getTelemetry().addData("Pose", follower.pose());
    }

    public Command fieldCentricCmd(Gamepad gamepad) {
        return new FieldCentricCmd(gamepad);
    }

    public Command followPathCmd(Path path) {
        return new FollowPathCmd(path);
    }

    public Command manualTimeCmd(double forward, double strafe, double turn, double timeSeconds) {
        return new ManualTimeCmd(forward, strafe, turn, timeSeconds);
    }

    private class FieldCentricCmd extends CommandBase {

        Gamepad gamepad;

        FieldCentricCmd(Gamepad gamepad) {
            this.gamepad = gamepad;
            addRequirements(PedroSubsystem.this);
        }

        @Override
        public void execute() {
            double turbo = 1;

            if(gamepad.right_trigger > 0.1) {
                turbo = 0.6;
            }

            DrivePowers powers = ManualDrive.fieldCentric(
                    -gamepad.left_stick_y * turbo,
                    -gamepad.left_stick_x * turbo,
                    -gamepad.right_stick_x * turbo,
                    follower.pose().heading()
            );
            follower.manual(powers);

            if(gamepad.dpad_right) {
                follower.setHeading(0);
                PanelsTelemetry.INSTANCE.getTelemetry().addData("FieldCentricCmd", "Resetting heading to 0");
            }
        }
    }

    private class FollowPathCmd extends CommandBase {
        Path path;

        FollowPathCmd(Path path) {
            this.path = path;
            addRequirements(PedroSubsystem.this);
        }

        @Override
        public void initialize() {
            follower.follow(path);
        }

        @Override
        public void execute() {}

        @Override
        public boolean isFinished() {
            return follower.isBusy();
        }
    }

    private class ManualTimeCmd extends CommandBase {
        ElapsedTime timer;

        double forward, strafe, turn, timeSeconds;

        ManualTimeCmd(double forward, double strafe, double turn, double timeSeconds) {
            this.forward = forward;
            this.strafe = strafe;
            this.turn = turn;
            this.timeSeconds = timeSeconds;

            addRequirements(PedroSubsystem.this);
        }

        @Override
        public void execute() {
            if(timer == null) {
                timer = new ElapsedTime();
            }
            follower.manual(forward, strafe, turn);
        }

        @Override
        public void end(boolean interrupted) {
            follower.manual(0, 0, 0);
            follower.stop();
        }

        @Override
        public boolean isFinished() {
            return timer != null && timer.seconds() >= timeSeconds;
        }
    }

}
