package org.firstinspires.ftc.teamcode.subsystems;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.SubsystemBase;

//TRANSFER
@Configurable
public class AlecSubsystem extends SubsystemBase {

    DcMotor transfer;
    Servo parabolas;

    public static double parabolasClose = 0.7;
    public static double parabolasOpen = 0.3;


    public AlecSubsystem(HardwareMap hMap) {
        transfer = hMap.get(DcMotor.class, "transfer");
        parabolas = hMap.get(Servo.class, "paraB");

        parabolas.setDirection(Servo.Direction.REVERSE);

        parabolasClose();
    }

    public void periodic() {
        PanelsTelemetry.INSTANCE.getTelemetry().addData("Transfer/ParabolasPosition", parabolas.getPosition());
    }

    public void transferIn() {
        transfer.setPower(-0.6);
        parabolasClose();
    }

    public void transferOut() {
        transfer.setPower(1);
        parabolasOpen();
    }

    public void transferShoot() {
        transfer.setPower(-1);
    }

    public void parabolasOpen() {
        parabolas.setPosition(parabolasOpen);
        PanelsTelemetry.INSTANCE.getFtcTelemetry().addLine("ABIERTO");
    }

    public void transShootOut() {
        transfer.setPower(-0.1);
    }


    public void parabolasClose() {
        parabolas.setPosition(parabolasClose);
        PanelsTelemetry.INSTANCE.getFtcTelemetry().addLine("CERRADO");
    }

    public void transferOff() {
        transfer.setPower(0);
    }

}
