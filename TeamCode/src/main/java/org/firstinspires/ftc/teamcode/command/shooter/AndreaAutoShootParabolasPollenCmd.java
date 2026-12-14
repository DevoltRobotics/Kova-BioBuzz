package org.firstinspires.ftc.teamcode.command.shooter;

import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.command.WaitUntilCommand;

import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.LLSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.NiconiconiiSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.PedroSubsystem;

public class AndreaAutoShootParabolasPollenCmd extends ParallelCommandGroup {


    public AndreaAutoShootParabolasPollenCmd(AndreaSubsystem andreaSubsystem, PedroSubsystem pedroSubsystem, AlecSubsystem alecSubsystem, NiconiconiiSubsystem niconiconiiSubsystem, LLSubsystem llSubsystem) {
        super(
                new AndreaAutoShootPollenCmd(andreaSubsystem, alecSubsystem, pedroSubsystem, llSubsystem),

                new SequentialCommandGroup(
                        new InstantCommand(() -> alecSubsystem.parabolasClose()),
                        new WaitCommand(1500),
                        new WaitUntilCommand(() -> Math.abs(andreaSubsystem.getPollenError()) < 60),
                        new InstantCommand(() -> alecSubsystem.parabolasOpen()),
                        new InstantCommand(() -> alecSubsystem.transferShoot()),
                        new InstantCommand(() -> niconiconiiSubsystem.intakeShoot())
                )
        );
    }

}
