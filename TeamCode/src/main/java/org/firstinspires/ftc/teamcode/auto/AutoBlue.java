package org.firstinspires.ftc.teamcode.auto;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.command.intake.FlorGetOutCmd;
import org.firstinspires.ftc.teamcode.command.intake.FlorInCmd;
import org.firstinspires.ftc.teamcode.command.intake.IntakeInCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaShootParabolasCmd;
import org.firstinspires.ftc.teamcode.util.Alliance;
import org.firstinspires.ftc.teamcode.util.OpModeCommand;

@Autonomous(name = "Auto Blue ra", preselectTeleOp = "Blue TeleOp")
public class AutoBlue extends OpModeCommand {

    private Command autoCommand;

    public AutoBlue() {
        super(Alliance.BLUE);
    }

    @Override
    public void initialize() {
        pedroSubsystem.follower.setPose(start);

        new SequentialCommandGroup(
                pedroSubsystem.followPathCmd(initShoot()),

                new WaitCommand(2000),

                new AndreaShootParabolasCmd(
                        shooterSubsystem, transferSubsystem, intakeSubsystem, 1000, 1000
                ).withTimeout(6000),

                new ParallelCommandGroup(
                    pedroSubsystem.followPathCmd(flowerGrab()),

                    new SequentialCommandGroup(
                            new WaitCommand(1000),
                            new FlorInCmd(intakeSubsystem)
                    )
                ),

                new IntakeInCmd(intakeSubsystem).withTimeout(3000),

                new FlorGetOutCmd(intakeSubsystem),

                //RECUERDA QUE NO SUBISTE EL CODIGO AL ROBOT

                //pedroSubsystem.followPathCmd(checkHive()),
                pedroSubsystem.followPathCmd(park())
        ).schedule();
    }

    // GENERADO POR PEDRO VISUALIZER

    private final PoseFactory poseFactory = PoseFactory.degrees().mirrorX(70.75);

    private final Pose start = poseFactory.of(56, 8, 90);
    private final Pose initShoot = poseFactory.of(56, 19.7859, 90);
    private final Pose flowerGrabStart = poseFactory.of(56, 19.7859, 90);
    private final Pose flowerGrab = poseFactory.of(45.9488, 39.3583, 180);
    private final Pose flowerGrabControl1 = poseFactory.of(55.3695, 40.2093, 0);
    private final Pose point3Start = poseFactory.of(45.9488, 39.3583, 180);
    private final Pose point3 = poseFactory.of(11.6628, 46.9009, 180);
    private final Pose parkStart = poseFactory.of(11.6628, 46.9009, 180);
    private final Pose park = poseFactory.of(11.3494, 94.9164, 180);
    private final Pose parkControl1 = poseFactory.of(22.0013, 60.9043, 0);

    public Path initShoot() {
        return Paths.line(start, initShoot).linear(start, initShoot);
    }

    public Path flowerGrab() {
        return Paths.curve(flowerGrabStart, flowerGrabControl1, flowerGrab).linear(flowerGrabStart, flowerGrab);
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path park() {
        return Paths.curve(parkStart, parkControl1, park).linear(parkStart, park);

    }

}

