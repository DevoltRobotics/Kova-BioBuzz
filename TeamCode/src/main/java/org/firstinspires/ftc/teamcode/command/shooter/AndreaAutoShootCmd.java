package org.firstinspires.ftc.teamcode.command.shooter;

import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.util.InterpLUT;

import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.LLSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.PedroSubsystem;

public class AndreaAutoShootCmd extends CommandBase {

    AndreaSubsystem subsystem;
    PedroSubsystem pedroSubsystem;
    LLSubsystem llSubsystem;

    static InterpLUT nectarLUT = new InterpLUT();
    static InterpLUT pollenLUT = new InterpLUT();
    static InterpLUT odoNectarLUT = new InterpLUT();
    static InterpLUT odoPollenLUT = new InterpLUT();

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

        odoNectarLUT.add(0, 0);
        odoNectarLUT.add(1, 1);

        odoNectarLUT.createLUT();

        odoPollenLUT.add(0, 0);
        odoPollenLUT.add(1, 1);

        odoPollenLUT.createLUT();

        //!!!!!!!!!!!!!!!AJUSTAR LA TABLAAAAAA!!!!!!!!!!


    }

    public AndreaAutoShootCmd(AndreaSubsystem subsystem, PedroSubsystem pedroSubsystem, LLSubsystem llSubsystem) {
        this.subsystem = subsystem;
        this.pedroSubsystem = pedroSubsystem;
        this.llSubsystem = llSubsystem;

        addRequirements(subsystem);
    }

    @Override
    public void execute() {
        if (llSubsystem.getTA() != null) {
            subsystem.setPollenTargetVelocity(pollenLUT.get(llSubsystem.getTA()));
            subsystem.setNectarTargetVelocity(nectarLUT.get(llSubsystem.getTA()));
        } else {
            subsystem.setPollenTargetVelocity(odoPollenLUT.get(pedroSubsystem.getDistanceToGoal()));
            subsystem.setNectarTargetVelocity(odoNectarLUT.get(pedroSubsystem.getDistanceToGoal()));
        }
    }

    @Override
    public void end(boolean interrupted) {
        subsystem.constantVelcocity();
    }

}