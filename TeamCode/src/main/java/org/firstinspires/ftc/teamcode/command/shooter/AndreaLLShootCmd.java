package org.firstinspires.ftc.teamcode.command.shooter;

import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.util.InterpLUT;

import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.LLSubsystem;

public class AndreaLLShootCmd extends CommandBase {

    AndreaSubsystem subsystem;
    LLSubsystem llSubsystem;

    static InterpLUT nectarLUT = new InterpLUT();
    static InterpLUT pollenLUT = new InterpLUT();

    static  {
        nectarLUT.add(0.67, 3400);
        nectarLUT.add(0.72, 3300);
        nectarLUT.add(0.76, 3350);
        nectarLUT.add(0.8, 3300);
        nectarLUT.add(0.9, 3400);

        nectarLUT.createLUT();


        pollenLUT.add(0.67, 3200);
        pollenLUT.add(0.72, 3100);
        pollenLUT.add(0.76, 3150);
        pollenLUT.add(0.8, 3250);
        pollenLUT.add(0.9, 3450);

        pollenLUT.createLUT();
    }

    public AndreaLLShootCmd(AndreaSubsystem subsystem, LLSubsystem llSubsystem) {
        this.subsystem = subsystem;
        this.llSubsystem = llSubsystem;


        addRequirements(subsystem);
    }

    @Override
    public void execute() {
        if (llSubsystem.getTA() != null) {
            subsystem.setPollenTargetVelocity(pollenLUT.get(llSubsystem.getTA()));
            subsystem.setNectarTargetVelocity(nectarLUT.get(llSubsystem.getTA()));
        }
    }

    @Override
    public void end(boolean interrupted) {
        subsystem.constantVelcocity();
    }

}