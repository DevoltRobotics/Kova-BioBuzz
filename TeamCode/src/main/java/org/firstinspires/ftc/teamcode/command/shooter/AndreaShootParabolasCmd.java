package org.firstinspires.ftc.teamcode.command.shooter;

import com.bylazar.telemetry.PanelsTelemetry;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitUntilCommand;

import org.firstinspires.ftc.teamcode.command.intake.IntakeShootCmd;
import org.firstinspires.ftc.teamcode.command.transfer.ParabolasCloseCmd;
import org.firstinspires.ftc.teamcode.command.transfer.ParabolasOpenCmd;
import org.firstinspires.ftc.teamcode.command.transfer.TransferInCmd;
import org.firstinspires.ftc.teamcode.command.transfer.TransferShootCmd;
import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.NiconiconiiSubsystem;

public class AndreaShootParabolasCmd extends ParallelCommandGroup {

    public AndreaShootParabolasCmd(AndreaSubsystem andreaSubsystem, AlecSubsystem alecSubsystem, NiconiconiiSubsystem niconiconiiSubsystem, double pollenTargetVelocity, double nectarTargetVelocity) {
        super(
                new AndreaShootCmd(andreaSubsystem, pollenTargetVelocity, nectarTargetVelocity),

                new SequentialCommandGroup(
                        new InstantCommand(() -> alecSubsystem.parabolasClose()),
                        new WaitUntilCommand(() -> Math.abs(andreaSubsystem.getNectarError()) < 60 && Math.abs(andreaSubsystem.getPollenError()) < 60),
                        new InstantCommand(() -> alecSubsystem.parabolasOpen()),
                        new InstantCommand(() -> alecSubsystem.transferShoot()),
                        new InstantCommand(() -> niconiconiiSubsystem.intakeShoot())

                        )
        );
    }

}
