package org.firstinspires.ftc.teamcode.command.shooter;

import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitUntilCommand;

import org.firstinspires.ftc.teamcode.command.transfer.ParabolasCloseCmd;
import org.firstinspires.ftc.teamcode.command.transfer.ParabolasOpenCmd;
import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.LLSubsystem;

public class AndreaLLShootParabolasCmd extends ParallelCommandGroup {

    public AndreaLLShootParabolasCmd(AndreaSubsystem andreaSubsystem, AlecSubsystem alecSubsystem, LLSubsystem llSubsystem) {
        super(
                new AndreaLLShootCmd(andreaSubsystem, llSubsystem),

                new SequentialCommandGroup(
                        new ParabolasCloseCmd(alecSubsystem),
                        new WaitUntilCommand(() -> Math.abs(andreaSubsystem.getNectarError()) < 500 && Math.abs(andreaSubsystem.getPollenError()) < 500),
                        new ParabolasOpenCmd(alecSubsystem)
                )
        );
    }

}
