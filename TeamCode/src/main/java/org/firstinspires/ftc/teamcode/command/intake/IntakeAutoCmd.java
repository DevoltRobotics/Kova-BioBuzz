/*package org.firstinspires.ftc.teamcode.command.intake;

import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitUntilCommand;

import org.firstinspires.ftc.teamcode.subsystems.NiconiconiiSubsystem;

public class IntakeAutoCmd extends ParallelCommandGroup {



    public IntakeAutoCmd(NiconiconiiSubsystem niconiconiiSubsystem) {
        super(
                new IntakeInCmd(niconiconiiSubsystem),

                new SequentialCommandGroup(
                        new InstantCommand(() -> niconiconiiSubsystem.intakeIn()),
                        new WaitUntilCommand(() -> Math.abs(niconiconiiSubsystem.getBallCount()) > 3)),
                        new InstantCommand(() -> niconiconiiSubsystem.intakeStop()),
                        new InstantCommand(() -> )

                )
        );
    }

}*/
