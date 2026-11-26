package org.firstinspires.ftc.teamcode.command.intake;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.NiconiconiiSubsystem;

public class IntakeShootCmd extends CommandBase {

    NiconiconiiSubsystem subsystem;

    public IntakeShootCmd(NiconiconiiSubsystem subsystem) {
        this.subsystem = subsystem;
        addRequirements(subsystem);
    }

    @Override
    public void execute() {
        subsystem.intakeShoot();
    }

    @Override
    public void end(boolean interrupted) {
        subsystem.intakeStop();
    }

}
