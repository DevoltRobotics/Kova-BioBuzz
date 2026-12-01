package org.firstinspires.ftc.teamcode.command.intake;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.NiconiconiiSubsystem;

public class FlorInCmd extends CommandBase {

    NiconiconiiSubsystem subsystem;

    public FlorInCmd(NiconiconiiSubsystem subsystem) {
        this.subsystem = subsystem;
        addRequirements(subsystem);
    }

    @Override
    public void execute() {
        subsystem.florIn();
    }

    @Override
    public boolean isFinished() {
        return true;
    }

}
