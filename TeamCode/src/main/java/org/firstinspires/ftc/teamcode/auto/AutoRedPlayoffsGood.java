package org.firstinspires.ftc.teamcode.auto;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.ParallelDeadlineGroup;
import com.seattlesolvers.solverslib.command.ParallelRaceGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.command.intake.FlorGetOutCmd;
import org.firstinspires.ftc.teamcode.command.intake.FlorInCmd;
import org.firstinspires.ftc.teamcode.command.intake.IntakeInCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaShootParabolasCmd;
import org.firstinspires.ftc.teamcode.command.transfer.ParabolasCloseCmd;
import org.firstinspires.ftc.teamcode.command.transfer.TransferInCmd;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.util.Alliance;
import org.firstinspires.ftc.teamcode.util.OpModeCommand;

@Autonomous(name = "Auto Red Playoffs", preselectTeleOp = "KovaTeleOpRed")
public class AutoRedPlayoffsGood extends OpModeCommand {

    private Command autoCommand;

    public AutoRedPlayoffsGood() {
        super(Alliance.RED);
    }


    @Override
    public void initialize() {


        //RESOLVER PROBLEMA
        autoCommand = new SequentialCommandGroup(
                pedroSubsystem.setPoseCmd(start),

                new ParallelDeadlineGroup(
                        new WaitCommand(4000),
                        new AndreaShootParabolasCmd(
                                pollenSubsystem, transferSubsystem, intakeSubsystem, 3150
                        )
                ),

                //hola primer disparo se supone

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(moveToFlower1()).withTimeout(4500),
                        new ParabolasCloseCmd(transferSubsystem),
                        new FlorInCmd(intakeSubsystem)
                ),

                new ParallelRaceGroup(
                        new WaitCommand(2000),
                        pedroSubsystem.followPathCmd(firstGrabFlower()).withTimeout(2000),
                        new TransferInCmd(transferSubsystem),
                        new IntakeInCmd(intakeSubsystem)

                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(backALilFlower()).withTimeout(2000),
                        new TransferInCmd(transferSubsystem),
                        new IntakeInCmd(intakeSubsystem)
                ),

                new ParallelRaceGroup(
                        new WaitCommand(2000),
                        pedroSubsystem.followPathCmd(secondGrabFlower()).withTimeout(2000),
                        new TransferInCmd(transferSubsystem),
                        new IntakeInCmd(intakeSubsystem)
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(goBack()),
                        new FlorGetOutCmd(intakeSubsystem)
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(elseShoot()).withTimeout(6000),
                        new TransferInCmd(transferSubsystem),
                        new IntakeInCmd(intakeSubsystem)
                )
        );


        autoCommand.schedule();
    }


    //LO DE PEDRO
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 9, 270);//done

    private final Pose moveToFlower1 = poseFactory.of(16.5, 46.5, 180);//done

    private final Pose moveToFlower1Control1 = poseFactory.of(48.8226, 47.0839, 0);//done

    private final Pose firstGrabFlowerStart = poseFactory.of(20, 46.5, 180);//done

    private final Pose firstGrabFlower = poseFactory.of(16.5, 46.5, 180);//done

    private final Pose backALilFlowerStart = poseFactory.of(16.5, 46.5, 180);//done

    private final Pose backALilFlower = poseFactory.of(22, 46.5, 180);//done

    private final Pose secondGrabFlowerStart = poseFactory.of(22, 46.5, 180);//done

    private final Pose secondGrabFlower = poseFactory.of(16.5, 46.5, 180);//done

    private final Pose goBackStart = poseFactory.of(16.5, 46.5, 180);

    private final Pose goBack = poseFactory.of(25, 46.5, 180);

    private final Pose elseShootStart = poseFactory.of(25, 46.5, 180);

    private final Pose elseShoot = poseFactory.of(15, 96, 90);

    private final Pose elseShootControl1 = poseFactory.of(16.5, 87.5, 0);

    public Path moveToFlower1() {
        return Paths.curve(start, moveToFlower1Control1, moveToFlower1).linear(start, moveToFlower1);
    }

    public Path firstGrabFlower() {
        return Paths.line(firstGrabFlowerStart, firstGrabFlower).linear(firstGrabFlowerStart, firstGrabFlower);
    }

    public Path backALilFlower() {
        return Paths.line(backALilFlowerStart, backALilFlower).linear(backALilFlowerStart, backALilFlower);
    }

    public Path secondGrabFlower() {
        return Paths.line(secondGrabFlowerStart, secondGrabFlower).linear(secondGrabFlowerStart, secondGrabFlower);
    }

    public Path goBack() {
        return Paths.line(goBackStart, goBack).linear(goBackStart, goBack);
    }

    public Path elseShoot() {
        return Paths.curve(elseShootStart, elseShootControl1, elseShoot).linear(elseShootStart, elseShoot);
    }


}
