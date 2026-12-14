package org.firstinspires.ftc.teamcode.command.shooter;

import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.util.InterpLUT;

import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.FernandaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.LLSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.PedroSubsystem;

public class FernandaAutoShootNectarCmd extends CommandBase {

    FernandaSubsystem subsystem;
    AlecSubsystem transferSubsystem;
    PedroSubsystem pedroSubsystem;
    LLSubsystem llSubsystem;

    static InterpLUT nectarLUT = new InterpLUT();
    static InterpLUT pollenLUT = new InterpLUT();
    static InterpLUT odoNectarLUT = new InterpLUT();
    static InterpLUT odoPollenLUT = new InterpLUT();

    static  {

        nectarLUT.add(0.67, 3250);
        nectarLUT.add(0.72, 3400);
        nectarLUT.add(0.75, 3200);
        nectarLUT.add(0.82, 3250);
        nectarLUT.add(0.9, 3250);

        nectarLUT.createLUT();

        pollenLUT.add(0.67, 3050);
        pollenLUT.add(0.72, 3050);
        pollenLUT.add(0.75, 3050);
        pollenLUT.add(0.82, 3130);
        pollenLUT.add(0.9, 3400);

        pollenLUT.createLUT();

/*-----------------------------------------------------*/


        odoNectarLUT.add(36, 3250);
        odoNectarLUT.add(40, 3250);
        odoNectarLUT.add(44, 3200);
        odoNectarLUT.add(46, 3300);
        odoNectarLUT.add(50, 3250);

        odoNectarLUT.createLUT();

        odoPollenLUT.add(36, 3400);
        odoPollenLUT.add(40, 3130);
        odoPollenLUT.add(44, 3050);
        odoPollenLUT.add(46, 3050);
        odoPollenLUT.add(50, 3050);


        odoPollenLUT.createLUT();

        //!!!!!!!!!!!!!!!AJUSTAR LA TABLAAAAAA!!!!!!!!!!


    }

    public FernandaAutoShootNectarCmd(FernandaSubsystem subsystem, AlecSubsystem transferSubsystem, PedroSubsystem pedroSubsystem, LLSubsystem llSubsystem) {
        this.subsystem = subsystem;
        this.transferSubsystem = transferSubsystem;
        this.pedroSubsystem = pedroSubsystem;
        this.llSubsystem = llSubsystem;

        addRequirements(subsystem);
    }

    @Override
    public void execute() {
        if (llSubsystem.getTA() != null) {
            subsystem.setNectarTargetVelocity(nectarLUT.get(llSubsystem.getTA()));
        } else {
            subsystem.setNectarTargetVelocity(odoNectarLUT.get(pedroSubsystem.getDistanceToGoal()));
        }
    }

    @Override
    public void end(boolean interrupted) {
        subsystem.santiagoAmaAMechrams();
        transferSubsystem.parabolasClose();
    }

}