package org.firstinspires.ftc.teamcode.util;

import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.Subsystem;

import org.firstinspires.ftc.teamcode.subsystems.AlecSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.AndreaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.FernandaSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.LLSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.NiconiconiiSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.PedroSubsystem;

import java.util.List;

public abstract class OpModeCommand extends OpMode {
    public NiconiconiiSubsystem intakeSubsystem;
    public AndreaSubsystem pollenSubsystem;
    public FernandaSubsystem nectarSubsystem;
    public AlecSubsystem transferSubsystem;
    public LLSubsystem llSubsystem;

    public PedroSubsystem pedroSubsystem;

    public final Alliance alliance;

    private List<Subsystem> subsystems;

    public OpModeCommand(Alliance alliance) {
        this.alliance = alliance;
    }

    //corre el scheduler
    public void run() {
    }

    //programa comandos al scheduler
    public void schedule(Command... commands) {
        CommandScheduler.getInstance().schedule(commands);
    }

    @Override
    public void init() {
        CommandScheduler.getInstance().reset();

        subsystems = List.of(
                llSubsystem = new LLSubsystem(hardwareMap, alliance),
                pedroSubsystem = new PedroSubsystem(hardwareMap,llSubsystem,alliance),
                intakeSubsystem = new NiconiconiiSubsystem(hardwareMap),
                pollenSubsystem = new AndreaSubsystem(hardwareMap,llSubsystem),
                nectarSubsystem = new FernandaSubsystem(hardwareMap, llSubsystem),
                transferSubsystem = new AlecSubsystem(hardwareMap)
        );

        for(Subsystem subsystem : subsystems) {
            CommandScheduler.getInstance().registerSubsystem(subsystem);
        }

        CommandScheduler.getInstance().setBulkReading(hardwareMap, LynxModule.BulkCachingMode.MANUAL);

        initialize();
    }

    @Override
    public final void loop() {
        CommandScheduler.getInstance().run();
        PanelsTelemetry.INSTANCE.getTelemetry().update();

        run();
    }

    public abstract void initialize();
}
