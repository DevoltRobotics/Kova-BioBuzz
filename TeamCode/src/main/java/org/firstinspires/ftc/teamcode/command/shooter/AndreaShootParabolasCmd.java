package org.firstinspires.ftc.teamcode.command.shooter;

import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.command.WaitUntilCommand;

import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.NiconiconiiSubsystem;

public class AndreaShootParabolasCmd extends ParallelCommandGroup {



    public AndreaShootParabolasCmd(AndreaSubsystem andreaSubsystem, AlecSubsystem alecSubsystem, NiconiconiiSubsystem niconiconiiSubsystem, double pollenTargetVelocity) {

        super(
                new AndreaShootCmd(andreaSubsystem, alecSubsystem, pollenTargetVelocity),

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
