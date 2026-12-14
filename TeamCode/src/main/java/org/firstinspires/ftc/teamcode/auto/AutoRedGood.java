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
import org.firstinspires.ftc.teamcode.command.shooter.FernandaShootParabolasCmd;
import org.firstinspires.ftc.teamcode.command.transfer.ParabolasCloseCmd;
import org.firstinspires.ftc.teamcode.command.transfer.TransferInCmd;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.util.Alliance;
import org.firstinspires.ftc.teamcode.util.OpModeCommand;

@Autonomous(name = "Auto Red", preselectTeleOp = "KovaTeleOpRed")
public class AutoRedGood extends OpModeCommand {

    private Command autoCommand;

    public AutoRedGood() {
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
                ),


                new ParallelDeadlineGroup(
                        new WaitCommand(4000),
                        new AndreaShootParabolasCmd(
                                pollenSubsystem, transferSubsystem, intakeSubsystem, 3150
                        )
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(goToFlower2()).withTimeout(2000),
                        new FlorInCmd(intakeSubsystem)
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(grabPollenFlower()).withTimeout(2000),
                        new SequentialCommandGroup(
                                new ParabolasCloseCmd(transferSubsystem),
                                new ParallelCommandGroup(
                                        new TransferInCmd(transferSubsystem),
                                        new IntakeInCmd(intakeSubsystem)))
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(backALilFlower2()).withTimeout(2000),
                        new TransferInCmd(transferSubsystem),
                        new IntakeInCmd(intakeSubsystem)
                ),


                new ParallelRaceGroup(
                        pedroSubsystem.followPathCmd(grabFlower()).withTimeout(2000),
                        new TransferInCmd(transferSubsystem),
                        new IntakeInCmd(intakeSubsystem),
                        new WaitCommand(2000)
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(goBack2()).withTimeout(1500),
                        new SequentialCommandGroup(
                                new FlorGetOutCmd(intakeSubsystem),
                                new ParallelCommandGroup(
                                        new IntakeInCmd(intakeSubsystem),
                                        new TransferInCmd(transferSubsystem)))

                ),

                new ParallelDeadlineGroup(
                        new ParallelDeadlineGroup(
                                new WaitCommand(4000),
                                new AndreaShootParabolasCmd(
                                        pollenSubsystem, transferSubsystem, intakeSubsystem, 3150
                                )
                        ),
                        new SequentialCommandGroup(
                                pedroSubsystem.followPathCmd(shootFlower()),
                                new WaitCommand(1000)
                        )

                ),

                pedroSubsystem.followPathCmd(park())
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

    private final Pose elseShootStart = poseFactory.of(25, 9, 270);//done

    private final Pose elseShoot = poseFactory.of(64, 130, 90);//done

    private final Pose elseShootControl1 = poseFactory.of(16.4, 87.24, 0);//done

    private final Pose goToFlower2Start = poseFactory.of(64, 130, 90);

    private final Pose goToFlower2 = poseFactory.of(47, 117, 90);

    private final Pose grabPollenFlowerStart = poseFactory.of(47, 117, 90);

    private final Pose grabPollenFlower = poseFactory.of(52, 123, 90);

    private final Pose backALilFlower2Start = poseFactory.of(47, 123, 90);//done

    private final Pose backALilFlower2 = poseFactory.of(52, 123, 90);//done

    private final Pose grabFlowerStart = poseFactory.of(52, 123, 90);//done

    private final Pose grabFlower = poseFactory.of(52, 130, 90);

    private final Pose goBack2Start = poseFactory.of(52, 130, 90);

    private final Pose goBack2Control1 = poseFactory.of(42, 125, 0);

    private final Pose goBack2 = poseFactory.of(47, 120, 90);

    private final Pose shootFlowerStart = poseFactory.of(47, 120, 90);

    private final Pose shootFlower = poseFactory.of(61, 130, 90);

    private final Pose parkStart = poseFactory.of(61, 130, 90);

    private final Pose park = poseFactory.of(13.5, 93.5, 90);

    private final Pose parkControl1 = poseFactory.of(38, 87, 0);

    public Path moveToFlower1() {
        return Paths.curve(start, moveToFlower1Control1, moveToFlower1).linear(start, moveToFlower1);
    }

    public Path firstGrabFlower() {
        return Paths.line(firstGrabFlowerStart, firstGrabFlower).linear(firstGrabFlowerStart, firstGrabFlower)
                .with(Constants.foresightConfig.maxPathSpeed.at(0.5));
    }

    public Path backALilFlower() {
        return Paths.line(backALilFlowerStart, backALilFlower).linear(backALilFlowerStart, backALilFlower)
                .with(Constants.foresightConfig.maxPathSpeed.at(0.5));
    }

    public Path secondGrabFlower() {
        return Paths.line(secondGrabFlowerStart, secondGrabFlower).linear(secondGrabFlowerStart, secondGrabFlower)
                .with(Constants.foresightConfig.maxPathSpeed.at(0.5));
    }

    public Path goBack() {
        return Paths.line(goBackStart, goBack).linear(goBackStart, goBack);
    }

    public Path elseShoot() {
        return Paths.curve(elseShootStart, elseShootControl1, elseShoot).linear(elseShootStart, elseShoot);
    }

    public Path goToFlower2() {
        return Paths.line(goToFlower2Start, goToFlower2).linear(goToFlower2Start, goToFlower2);
    }

    public Path grabPollenFlower() {
        return Paths.line(grabPollenFlowerStart, grabPollenFlower).linear(grabPollenFlowerStart, grabPollenFlower);
    }

    public Path backALilFlower2() {
        return Paths.line(backALilFlower2Start, backALilFlower2).linear(backALilFlower2Start, backALilFlower2)
                .with(Constants.foresightConfig.maxPathSpeed.at(0.5));
    }

    public Path grabFlower() {
        return Paths.line(grabFlowerStart, grabFlower).linear(grabFlowerStart, grabFlower)
                .with(Constants.foresightConfig.maxPathSpeed.at(0.5));
    }

    public Path goBack2() {
        return Paths.curve(goBack2Start, goBack2Control1, goBack2).linear(goBack2Start, goBack2);
    }

    public Path shootFlower() {
        return Paths.line(shootFlowerStart, shootFlower).linear(shootFlowerStart, shootFlower);
    }

    public Path park() {
        return Paths.curve(parkStart, parkControl1, park).linear(parkStart, park);
    }

}
