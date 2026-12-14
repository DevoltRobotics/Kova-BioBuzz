package org.firstinspires.ftc.teamcode.command.shooter;

import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitUntilCommand;

import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;

public class AndreaChargePollenShootCmd extends ParallelCommandGroup {

    public AndreaChargePollenShootCmd(AndreaSubsystem andreaSubsystem, AlecSubsystem alecSubsystem, double pollenTargetVelocity) {
        super(
                new AndreaShootCmd(andreaSubsystem, alecSubsystem, pollenTargetVelocity),

                new SequentialCommandGroup(
                        new InstantCommand(() -> alecSubsystem.parabolasClose()),
                        new WaitUntilCommand(() -> Math.abs(andreaSubsystem.getPollenError()) < 60)
                    //    new InstantCommand(() -> alecSubsystem.transShootOut()),
                    //    new InstantCommand(() -> alecSubsystem.parabolasOpen()),
                     //   new InstantCommand(() -> alecSubsystem.transferShoot()),
                      //  new InstantCommand(() -> niconiconiiSubsystem.intakeShoot())

                )
        );
    }

}
