package org.firstinspires.ftc.teamcode.auto;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.ParallelDeadlineGroup;
import com.seattlesolvers.solverslib.command.ParallelRaceGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.command.intake.FlorGetOutCmd;
import org.firstinspires.ftc.teamcode.command.intake.FlorInCmd;
import org.firstinspires.ftc.teamcode.command.intake.IntakeInCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaChargeShootCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaConstantShootCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaShootParabolasCmd;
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

                new AndreaShootParabolasCmd(
                        shooterSubsystem, transferSubsystem, intakeSubsystem, 3100, 3250
                ).withTimeout(4000),

                //hola primer disparo se supone

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(moveToFlower1()).withTimeout(4000),
                        new FlorInCmd(intakeSubsystem)
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(firstGrabFlower()).withTimeout(2000),
                        new IntakeInCmd(intakeSubsystem)
                ),

                pedroSubsystem.followPathCmd(backALilFlower()),


                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(secondGrabFlower()).withTimeout(2000),
                        new IntakeInCmd(intakeSubsystem)
                ).withTimeout(1000),


                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(checkShoot()).withTimeout(5000),
                        new SequentialCommandGroup(
                                new WaitCommand(500),
                                new FlorGetOutCmd(intakeSubsystem))
                ),

                pedroSubsystem.followPathCmd(elseShoot()),

                new ParallelDeadlineGroup(
                        new AndreaShootParabolasCmd(
                                shooterSubsystem, transferSubsystem, intakeSubsystem, 3100, 3250).withTimeout(4000),
                        new FlorInCmd(intakeSubsystem)
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(goToFlower2()).withTimeout(2000),
                        new IntakeInCmd(intakeSubsystem)
                ),

                pedroSubsystem.followPathCmd(backALilFlower2()),

                new ParallelRaceGroup(
                        pedroSubsystem.followPathCmd(grabFlower()).withTimeout(2000),
                        new IntakeInCmd(intakeSubsystem),
                        new WaitCommand(2000)
                ),
                new ParallelDeadlineGroup(
                        new AndreaShootParabolasCmd(
                                shooterSubsystem, transferSubsystem, intakeSubsystem, 3100, 3250
                        ).withTimeout(4000),
                        new SequentialCommandGroup(
                                pedroSubsystem.followPathCmd(shootFlower()),
                                new FlorGetOutCmd(intakeSubsystem)
                        )

                ),

                pedroSubsystem.followPathCmd(park())
        );


        autoCommand.schedule();
    }


    //LO DE PEDRO
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 9, 270);//done
    private final Pose moveToFlower1 = poseFactory.of(16, 46.5, 180);//done
    private final Pose moveToFlower1Control1 = poseFactory.of(48.8226, 47.0839, 0);//done
    private final Pose firstGrabFlowerStart = poseFactory.of(20, 46.5, 180);//done
    private final Pose firstGrabFlower = poseFactory.of(18, 46.5, 180);//done
    private final Pose backALilFlowerStart = poseFactory.of(10, 46.5, 180);//done
    private final Pose backALilFlower = poseFactory.of(22, 46.5, 180);//done
    private final Pose secondGrabFlowerStart = poseFactory.of(22, 46.5, 180);//done
    private final Pose secondGrabFlower = poseFactory.of(18, 46.5, 180);//done
    private final Pose checkShootStart = poseFactory.of(18, 46.5, 180);//done
    private final Pose checkShoot = poseFactory.of(56, 9, 270);//done
    private final Pose elseShootStart = poseFactory.of(56, 9, 270);//done
    private final Pose elseShoot = poseFactory.of(57, 118, 90);//done
    private final Pose elseShootControl1 = poseFactory.of(0, 80.0717, 0);//done
    private final Pose goToFlower2Start = poseFactory.of(57, 118, 90);//done
    private final Pose goToFlower2 = poseFactory.of(52, 128, 90);//done
    private final Pose backALilFlower2Start = poseFactory.of(52, 128, 90);//done
    private final Pose backALilFlower2 = poseFactory.of(52, 123, 90);//done
    private final Pose grabFlowerStart = poseFactory.of(52, 123, 90);//done
    private final Pose grabFlower = poseFactory.of(52, 127, 90);
    private final Pose shootFlowerStart = poseFactory.of(52, 127, 90);
    private final Pose shootFlower = poseFactory.of(57, 118, 90);
    private final Pose parkStart = poseFactory.of(57, 118, 90);
    private final Pose park = poseFactory.of(18, 118, 90);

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

    public Path checkShoot() {
        return Paths.line(checkShootStart, checkShoot).linear(checkShootStart, checkShoot);
    }

    public Path elseShoot() {
        return Paths.curve(elseShootStart, elseShootControl1, elseShoot).linear(elseShootStart, elseShoot);
    }

    public Path goToFlower2() {
        return Paths.line(goToFlower2Start, goToFlower2).linear(goToFlower2Start, goToFlower2);
    }

    public Path backALilFlower2() {
        return Paths.line(backALilFlower2Start, backALilFlower2).linear(backALilFlower2Start, backALilFlower2);
    }

    public Path grabFlower() {
        return Paths.line(grabFlowerStart, grabFlower).linear(grabFlowerStart, grabFlower);
    }

    public Path shootFlower() {
        return Paths.line(shootFlowerStart, shootFlower).linear(shootFlowerStart, shootFlower);
    }

    public Path park() {
        return Paths.line(parkStart, park).linear(parkStart, park);
    }
}
