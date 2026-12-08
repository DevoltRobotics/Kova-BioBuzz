package org.firstinspires.ftc.teamcode.auto;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.command.intake.FlorGetOutCmd;
import org.firstinspires.ftc.teamcode.command.intake.FlorInCmd;
import org.firstinspires.ftc.teamcode.command.intake.IntakeInCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaShootParabolasCmd;
import org.firstinspires.ftc.teamcode.util.Alliance;
import org.firstinspires.ftc.teamcode.util.OpModeCommand;

@Autonomous(name = "Auto Blue", preselectTeleOp = "KovaTeleOpBlue")
public class AutoBlueGood extends OpModeCommand {

    //FIX PLEASE, NEED TO MAKE NEW AUTO

    private Command autoCommand;

    public AutoBlueGood() {
        super(Alliance.BLUE);
    }

    @Override
    public void initialize() {


        //RESOLVER PROBLEMA
        new InstantCommand(() -> pedroSubsystem.follower.setPose(start));

        new SequentialCommandGroup(

                new InstantCommand(() -> new FlorGetOutCmd(intakeSubsystem)),

                new AndreaShootParabolasCmd(
                         shooterSubsystem, transferSubsystem, intakeSubsystem, 3200, 3250
                 ).withTimeout(4000),

                new WaitCommand(1000),

                //hola primer disparo se supone

                new ParallelCommandGroup(
                        pedroSubsystem.followPathCmd(goToFlower1()),
                        new FlorInCmd(intakeSubsystem)
                ),
                new WaitCommand(500),

                new ParallelCommandGroup(
                        pedroSubsystem.followPathCmd(backALilFlower()),
                        new IntakeInCmd(intakeSubsystem)
                ),

                new ParallelCommandGroup(
                        pedroSubsystem.followPathCmd(grabFlower()),
                        new IntakeInCmd(intakeSubsystem)
                ));
        schedule();
    }


    //LO DE PEDRO
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 9, 90); //put
    private final Pose goToFlower1 = poseFactory.of(12, 46.5, 180); //put
    private final Pose goToFlower1Control1 = poseFactory.of(48.8226, 47.0839, 0); //put
    private final Pose backALilFlower = poseFactory.of(18, 46.5, 180); //put
    private final Pose grabFlower = poseFactory.of(12, 46.5, 180); //put
    private final Pose checkShootStart = poseFactory.of(12, 46.5, 180); //put
    private final Pose checkShoot = poseFactory.of(56, 9, 90); //
    private final Pose elseShootStart = poseFactory.of(56, 9, 90); //
    private final Pose elseShoot = poseFactory.of(57, 118, 270); //
    private final Pose elseShootControl1 = poseFactory.of(0, 80.0717, 0); //
    private final Pose goToFlower2Start = poseFactory.of(57, 118, 270); //
    private final Pose goToFlower2 = poseFactory.of(47, 130, 90); //
    private final Pose backALilFlower2Start = poseFactory.of(47, 130, 90); //
    private final Pose backALilFlower2 = poseFactory.of(47, 123, 90); //
    private final Pose grabFlower_2Start = poseFactory.of(47, 123, 90); //
    private final Pose grabFlower_2 = poseFactory.of(47, 130, 90); //
    private final Pose shootFlowerStart = poseFactory.of(47, 130, 90); //
    private final Pose shootFlower = poseFactory.of(57, 118, 270); //
    private final Pose parkStart = poseFactory.of(57, 118, 270); //
    private final Pose park = poseFactory.of(14, 118, 270); //put

    public Path goToFlower1() {
        return Paths.curve(start, goToFlower1Control1, goToFlower1).linear(start, goToFlower1);
    }

    public Path backALilFlower() {
        return Paths.line(goToFlower1, backALilFlower).reverseTangent();
    }

    public Path grabFlower() {
        return Paths.line(backALilFlower, grabFlower).tangent();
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

    public Path grabFlower_2() {
        return Paths.line(grabFlower_2Start, grabFlower_2).linear(grabFlower_2Start, grabFlower_2);
    }

    public Path shootFlower() {
        return Paths.line(shootFlowerStart, shootFlower).linear(shootFlowerStart, shootFlower);
    }

    public Path park() {
        return Paths.line(parkStart, park).linear(parkStart, park);
    }
}
