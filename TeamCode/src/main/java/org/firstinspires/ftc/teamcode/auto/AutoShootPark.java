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
import org.firstinspires.ftc.teamcode.util.Alliance;
import org.firstinspires.ftc.teamcode.util.OpModeCommand;

@Autonomous(name = "Auto Blue Park", preselectTeleOp = "KovaTeleOpBlue")
public class AutoShootPark extends OpModeCommand {

    private Command autoCommand;

    public AutoShootPark() {
        super(Alliance.RED);
    }


    @Override
    public void initialize() {


        //RESOLVER PROBLEMA
        autoCommand = new SequentialCommandGroup(

                pedroSubsystem.setPoseCmd(start),

                pedroSubsystem.followPathCmd(park())
                //hola primer disparo se supone


        );


        autoCommand.schedule();
    }


    //LO DE PEDRO


    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(9.5, 132.5, 90);
    private final Pose park = poseFactory.of(11.5, 94, 180);
    private final Pose parkControl1 = poseFactory.of(26, 88, 0);

    public Path park() {
        return Paths.curve(start, parkControl1, park).linear(start, park);
    }

}
