package org.firstinspires.ftc.teamcode.command.shooter;

import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitUntilCommand;

import org.firstinspires.ftc.teamcode.command.transfer.ParabolasCloseCmd;
import org.firstinspires.ftc.teamcode.command.transfer.ParabolasOpenCmd;
import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.LLSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.NiconiconiiSubsystem;

public class AndreaLLShootParabolasCmd extends ParallelCommandGroup {



    public AndreaLLShootParabolasCmd(AndreaSubsystem andreaSubsystem, AlecSubsystem alecSubsystem, NiconiconiiSubsystem niconiconiiSubsystem, LLSubsystem llSubsystem) {
        super(
                new AndreaLLShootCmd(andreaSubsystem, llSubsystem),

                new SequentialCommandGroup(
                        new InstantCommand(() -> alecSubsystem.parabolasClose()),
                        new WaitUntilCommand(() -> Math.abs(andreaSubsystem.getNectarError()) < 60 && Math.abs(andreaSubsystem.getPollenError()) < 60),
                        new InstantCommand(() -> alecSubsystem.transShootOut()),
                        new InstantCommand(() -> alecSubsystem.parabolasOpen()),
                        new InstantCommand(() -> alecSubsystem.transferShoot()),
                        new InstantCommand(() -> niconiconiiSubsystem.intakeShoot())

                )
        );
    }

}
