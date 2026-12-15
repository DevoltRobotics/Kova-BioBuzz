package org.firstinspires.ftc.teamcode.subsystems;

import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;

import org.firstinspires.ftc.teamcode.util.Alliance;

public class LLSubsystem extends SubsystemBase {

    public Limelight3A limelight;

    public LLResult result;

    public LLSubsystem(HardwareMap hMap, Alliance alliance) {
        limelight = hMap.get(Limelight3A.class, "limelight");
        limelight.setPollRateHz(60);
        limelight.start();

        if(alliance == Alliance.RED) {
            limelight.pipelineSwitch(0);
        } else {
            limelight.pipelineSwitch(1);
        }
    }

    @Override
    public void periodic() {
        result = limelight.getLatestResult();
        PanelsTelemetry.INSTANCE.getTelemetry().addData("Limelight/TargetArea", result.getTa());
    }

    public Double getTA() {
        if (result != null && result.isValid() && !result.getFiducialResults().isEmpty()) {
            return result.getTa();
        }
        return null;
    }

}




