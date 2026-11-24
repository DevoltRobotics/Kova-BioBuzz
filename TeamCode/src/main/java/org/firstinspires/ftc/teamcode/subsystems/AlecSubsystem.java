package org.firstinspires.ftc.teamcode.subsystems;

import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.SubsystemBase;

//TRANSFER
public class AlecSubsystem extends SubsystemBase {

    DcMotor transfer;
    Servo parabolas;

    public ElapsedTime esperaALil = new ElapsedTime();
    ElapsedTime waitShoot = new ElapsedTime();


    public AlecSubsystem(HardwareMap hMap) {
        transfer = hMap.get(DcMotor.class, "transfer");
        parabolas = hMap.get(Servo.class, "paraB");

        parabolas.setDirection(Servo.Direction.REVERSE);
    }

    public void periodic() {
        PanelsTelemetry.INSTANCE.getTelemetry().addData("posicion para", parabolas.getPosition());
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
        waitShoot.reset();
        transfer.setPower(-0.4);
        parabolasOpen();
    }

    public void parabolasOpen() {
        parabolas.setPosition(1); //open
        PanelsTelemetry.INSTANCE.getFtcTelemetry().addLine("ABIERTO");
    }


    public void parabolasClose() {
        parabolas.setPosition(0.7); //open
        PanelsTelemetry.INSTANCE.getFtcTelemetry().addLine("CERRADO");

    }

    public void transferOff() {
        transfer.setPower(0);
    }

}
