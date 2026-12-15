package org.firstinspires.ftc.teamcode.subsystems;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.field.FieldManager;
import com.bylazar.field.PanelsField;
import com.bylazar.field.Style;
import com.bylazar.telemetry.PanelsTelemetry;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.util.Alliance;

@Configurable
public class PedroSubsystem extends SubsystemBase {

    public final Follower follower;

    public static PIDFCoefficients turnToGoalCoeffs = new PIDFCoefficients(0.5, 0, 0, 0);


    public static Pose lastPose;

    Pose hivepos;

    Alliance alliance;
    double targetAngle;
    double distance;

    FieldManager field = PanelsField.INSTANCE.getField();
    Style robotStyle = new Style("", "#3F31B5",0.75);
    Style goalStyle = new Style("", "#FFEE8C",0.75);
    Style pathStyle = new Style("", "#DB91EF",0.75);

    LLSubsystem llSubsystem;

    public PedroSubsystem(HardwareMap hardwareMap, LLSubsystem llSubsystem, Alliance alliance) {
        this.follower = Constants.create(hardwareMap);
        this.llSubsystem = llSubsystem;
        this.alliance = alliance;

        field.setOffsets(PanelsField.INSTANCE.getPresets().getPEDRO_PATHING());
    }

    @Override
    public void periodic() {
        follower.update();

        lastPose = follower.pose();

        Pose robotpos = follower.pose();

        if (alliance == Alliance.RED) {
            if (robotpos.y() < 70) {
                hivepos = new Pose(57.5, 56);
            } else {
                hivepos = new Pose(57.5, 82);
            }
        } else {
            if (robotpos.y() > 70) {
                hivepos = new Pose(84, 82);
            } else {
                hivepos = new Pose(84, 56);
            }
        }

        double dx = hivepos.x() - robotpos.x();
        double dy = hivepos.y() - robotpos.y();

        targetAngle = Math.atan2(dy, dx);
        distance = Math.hypot(dx, dy);

        field.setStyle(robotStyle);
        field.moveCursor(robotpos.x(), robotpos.y());
        field.circle(9);
        field.line(robotpos.x() + 9 * Math.cos(robotpos.heading()), robotpos.y() + 9 * Math.sin(robotpos.heading()));

        field.setStyle(goalStyle);

        field.line(robotpos.x() + 9 * Math.cos(targetAngle), robotpos.y() + 9 * Math.sin(targetAngle));

        field.moveCursor(hivepos.x(), hivepos.y());
        field.circle(4);

        if(follower.currentPath() != null) {
            Pose targetPose = follower.currentPath().endPose();

            field.setStyle(pathStyle);

            field.moveCursor(targetPose.x(), targetPose.y());
            field.line(targetPose.x() + 9 * Math.cos(targetPose.heading()), targetPose.y() + 9 * Math.sin(targetPose.heading()));

            field.moveCursor(targetPose.x(), targetPose.y());
            field.circle(9);
        }

        field.update();

        PanelsTelemetry.INSTANCE.getTelemetry().addData("Pedro/Pose", follower.pose());
        PanelsTelemetry.INSTANCE.getTelemetry().addData("Pedro/DistanceToGoal", distance);
        PanelsTelemetry.INSTANCE.getTelemetry().addData("Pedro/AngleToGoal", targetAngle);
        PanelsTelemetry.INSTANCE.getTelemetry().addData("Pedro/HivePosition", hivepos);
    }

    public double getDistanceToGoal() {
        return distance;
    }

    public Command fieldCentricCmd(Gamepad gamepad) {
        return new FieldCentricCmd(gamepad);
    }

    public Command followPathCmd(Path path) {
        return new FollowPathCmd(path);
    }

    public Command setPoseCmd(Pose pose) {
        return new SetPoseCmd(pose);
    }

    public Command manualTimeCmd(double forward, double strafe, double turn, double timeSeconds) {
        return new ManualTimeCmd(forward, strafe, turn, timeSeconds);
    }

    @Configurable
    private class FieldCentricCmd extends CommandBase {

        Gamepad gamepad;

        public PIDFController turnToGoalController = new PIDFController(turnToGoalCoeffs);

        FieldCentricCmd(Gamepad gamepad) {
            this.gamepad = gamepad;
            addRequirements(PedroSubsystem.this);
        }

        @Override
        public void execute() {
            double turbo = 1;

            if (gamepad.left_trigger > 0.3) {
                turbo = 0.4;
            }

            double allianceAngle;
            if (alliance == Alliance.RED) {
                allianceAngle = follower.pose().heading();
            } else {
                allianceAngle = AngleUnit.normalizeRadians(follower.pose().heading() + Math.toRadians(180));
            }

            if (gamepad.right_trigger > 0.3) {
                turnToGoalController.setCoefficients(turnToGoalCoeffs);
                turnToGoalController.setSetPoint(0);

                // Calculate shortest angular error
                double angleError = AngleUnit.normalizeRadians(
                        targetAngle - (AngleUnit.normalizeRadians(follower.pose().heading() + Math.toRadians(180)))
                );

                double turnPower = turnToGoalController.calculate(-angleError);
                if (Math.abs(angleError) < Math.toRadians(5)) {
                    turnPower = 0;
                }

                DrivePowers powers = ManualDrive.fieldCentric(
                        -gamepad.left_stick_y * turbo,
                        -gamepad.left_stick_x * turbo,
                        turnPower,
                        allianceAngle
                );

                follower.manual(powers);


                PanelsTelemetry.INSTANCE.getTelemetry().addData(
                        "Pedro/CurrentAngleDeg",
                        Math.toDegrees(follower.pose().heading())
                );

                PanelsTelemetry.INSTANCE.getTelemetry().addData(
                        "Pedro/TargetAngleDeg",
                        Math.toDegrees(targetAngle)
                );

                PanelsTelemetry.INSTANCE.getTelemetry().addData(
                        "Pedro/AngleErrorDeg",
                        Math.toDegrees(angleError)
                );

                PanelsTelemetry.INSTANCE.getTelemetry().addData(
                        "Pedro/TurnPower",
                        turnPower
                );
            } else {
                DrivePowers powers = ManualDrive.fieldCentric(
                        -gamepad.left_stick_y * turbo,
                        -gamepad.left_stick_x * turbo,
                        -gamepad.right_stick_x * turbo,
                        allianceAngle
                );
                follower.manual(powers);
            }

            if (gamepad.dpad_up) {
                if (alliance == Alliance.RED) {
                    follower.setPose(new Pose(12, 12, Math.toRadians(180)));
                } else {
                    follower.setPose(new Pose(132, 130, Math.toRadians(180)));
                }
                PanelsTelemetry.INSTANCE.getTelemetry().addData("Pedro/FieldCentricStatus", "Resetting heading to 0");
            }
        }
    }

    private class SetPoseCmd extends CommandBase {
        Pose pose;

        SetPoseCmd(Pose pose) {
            this.pose = pose;
            addRequirements(PedroSubsystem.this);
        }

        @Override
        public void initialize() {
            follower.setPose(pose);
        }

        @Override
        public void execute() {
        }

        @Override
        public boolean isFinished() {
            return true;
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
        public void execute() {
        }

        @Override
        public boolean isFinished() {
            return !follower.isBusy();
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
            if (timer == null) {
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
