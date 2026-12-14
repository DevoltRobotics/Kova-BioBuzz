package org.firstinspires.ftc.teamcode.command.shooter;

import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitUntilCommand;

import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.FernandaSubsystem;

public class FernandaChargeNectarShootCmd extends ParallelCommandGroup {

    public FernandaChargeNectarShootCmd(FernandaSubsystem fernandaSubsystem, AlecSubsystem alecSubsystem, double nectarTargetVelocity) {
        super(
                new FernandaShootCmd(fernandaSubsystem, alecSubsystem, nectarTargetVelocity),

                new SequentialCommandGroup(
                        new InstantCommand(() -> alecSubsystem.parabolasClose()),
                        new WaitUntilCommand(() -> Math.abs(fernandaSubsystem.getNectarError()) < 60)
                    //    new InstantCommand(() -> alecSubsystem.transShootOut()),
                    //    new InstantCommand(() -> alecSubsystem.parabolasOpen()),
                     //   new InstantCommand(() -> alecSubsystem.transferShoot()),
                      //  new InstantCommand(() -> niconiconiiSubsystem.intakeShoot())

                )
        );
    }

}
