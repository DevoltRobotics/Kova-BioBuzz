package org.firstinspires.ftc.teamcode.command.transfer;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;

public class TransferShootOutCmd extends CommandBase {

    AlecSubsystem subsystem;


    public TransferShootOutCmd(AlecSubsystem subsystem) {
        this.subsystem = subsystem;
        addRequirements(subsystem);
    }

    @Override
    public void execute() {
        subsystem.transShootOut();
    }

    @Override
    public void end(boolean interrupted) {
        subsystem.transferOff();
    }

}
