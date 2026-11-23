package org.firstinspires.ftc.teamcode.command.shooter;

import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.util.InterpLUT;

import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.LLSubsystem;

public class AndreaLLShootCmd extends CommandBase {

    AndreaSubsystem subsystem;
    LLSubsystem llSubsystem;
    AlecSubsystem transSubsystem;

    static InterpLUT nectarLUT = new InterpLUT();
    static InterpLUT pollenLUT = new InterpLUT();

    static  {
        nectarLUT.add(0, 1600);
        nectarLUT.add(0.25, 1450);
        nectarLUT.add(0.42, 1400);
        nectarLUT.add(0.72, 1250);
        nectarLUT.add(3.2, 1050);
        nectarLUT.add(6, 1100);

        nectarLUT.createLUT();


        pollenLUT.add(0, 1600);
        pollenLUT.add(0.25, 1450);
        pollenLUT.add(0.42, 1400);
        pollenLUT.add(0.72, 1250);
        pollenLUT.add(3.2, 1050);
        pollenLUT.add(6, 1100);

        pollenLUT.createLUT();
    }; //AHORITA AJUSTAR ESTA TABLAAA (tA imput, shooterVel output)

    public AndreaLLShootCmd(AndreaSubsystem subsystem, LLSubsystem llSubsystem, AlecSubsystem transSubsystem) {
        this.subsystem = subsystem;
        this.llSubsystem = llSubsystem;
        this.transSubsystem = transSubsystem;


        addRequirements(subsystem);
    }

    @Override
    public void execute() {
        if (llSubsystem.getTA() != null) {
            subsystem.setPollenTargetVelocity(pollenLUT.get(llSubsystem.getTA()));
            subsystem.setNectarTargetVelocity(nectarLUT.get(llSubsystem.getTA()));
            transSubsystem.transferShoot();
        }
    }

    @Override
    public void end(boolean interrupted) {
        subsystem.setPollenTargetVelocity(0);
        subsystem.setNectarTargetVelocity(0);
    }

}