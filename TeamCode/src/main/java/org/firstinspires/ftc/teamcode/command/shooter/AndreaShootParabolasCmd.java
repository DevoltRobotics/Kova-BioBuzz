package org.firstinspires.ftc.teamcode.command.shooter;

import com.bylazar.telemetry.PanelsTelemetry;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitUntilCommand;

import org.firstinspires.ftc.teamcode.command.transfer.ParabolasCloseCmd;
import org.firstinspires.ftc.teamcode.command.transfer.ParabolasOpenCmd;
import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;

public class AndreaShootParabolasCmd extends ParallelCommandGroup {

    public AndreaShootParabolasCmd(AndreaSubsystem andreaSubsystem, AlecSubsystem alecSubsystem, double pollenTargetVelocity, double nectarTargetVelocity) {
        super(
                new AndreaShootCmd(andreaSubsystem, pollenTargetVelocity, nectarTargetVelocity),

                new SequentialCommandGroup(
                        new ParabolasCloseCmd(alecSubsystem),
                        new WaitUntilCommand(() -> Math.abs(andreaSubsystem.getNectarError()) < 100 && Math.abs(andreaSubsystem.getPollenError()) < 100),
                        new InstantCommand(()-> PanelsTelemetry.INSTANCE.getFtcTelemetry().addLine("yayayayayayayayayayayayayaYAYAYAYAYAYAYAYAY")),
                        new ParabolasOpenCmd(alecSubsystem)
                )
        );
    }

}
