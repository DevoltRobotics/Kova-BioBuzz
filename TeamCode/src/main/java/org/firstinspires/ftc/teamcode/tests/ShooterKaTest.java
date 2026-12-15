package org.firstinspires.ftc.teamcode.tests;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

@Configurable
@TeleOp(name = "Shooter kA Test", group = "Tests")
public class ShooterKaTest extends OpMode {

    public static double assumedKs = 0.03;

    private DcMotorEx shooterPollen;
    private DcMotorEx shooterNectar;
    private VoltageSensor batteryVoltage;

    private final ElapsedTime sampleTimer = new ElapsedTime();
    private double prevPollenRPM = 0;
    private double prevNectarRPM = 0;

    private double peakPollenAccel = 0;
    private double peakNectarAccel = 0;
    private double maxPollenRPM = 0;
    private double maxNectarRPM = 0;

    @Override
    public void init() {
        shooterPollen = hardwareMap.get(DcMotorEx.class, "shooter2");
        shooterNectar = hardwareMap.get(DcMotorEx.class, "shooter1");

        shooterPollen.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shooterNectar.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        shooterPollen.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooterNectar.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooterNectar.setDirection(DcMotorSimple.Direction.REVERSE);

        batteryVoltage = hardwareMap.voltageSensor.iterator().next();

        telemetry.addLine("Listo: Mantén A = Pollen 100% | Mantén B = Nectar 100% | Y = Reset");
    }

    @Override
    public void start() {
        sampleTimer.reset();
        prevPollenRPM = getRPM(shooterPollen);
        prevNectarRPM = getRPM(shooterNectar);
    }

    @Override
    public void loop() {
        if (gamepad1.y) {
            peakPollenAccel = 0;
            peakNectarAccel = 0;
            maxPollenRPM = 0;
            maxNectarRPM = 0;
        }

        double pollenPower = gamepad1.a ? 1.0 : 0.0;
        double nectarPower = gamepad1.b ? 1.0 : 0.0;

        shooterPollen.setPower(pollenPower);
        shooterNectar.setPower(nectarPower);

        double pollenRPM = getRPM(shooterPollen);
        double nectarRPM = getRPM(shooterNectar);

        if (pollenRPM > maxPollenRPM) maxPollenRPM = pollenRPM;
        if (nectarRPM > maxNectarRPM) maxNectarRPM = nectarRPM;

        // Ventana de 50 ms para evitar ruido de cuantización del encoder al derivar
        double dt = sampleTimer.seconds();
        if (dt >= 0.05) {
            if (pollenPower > 0) {
                double accel = (pollenRPM - prevPollenRPM) / dt;
                if (accel > peakPollenAccel) peakPollenAccel = accel;
            }
            if (nectarPower > 0) {
                double accel = (nectarRPM - prevNectarRPM) / dt;
                if (accel > peakNectarAccel) peakNectarAccel = accel;
            }
            prevPollenRPM = pollenRPM;
            prevNectarRPM = nectarRPM;
            sampleTimer.reset();
        }

        double voltage = batteryVoltage.getVoltage();
        double normFactor = (voltage > 0) ? (voltage / 12.0) : 1.0;

        double estPollenKa = (peakPollenAccel > 0) ? ((1.0 - assumedKs) * normFactor / peakPollenAccel) : 0;
        double estNectarKa = (peakNectarAccel > 0) ? ((1.0 - assumedKs) * normFactor / peakNectarAccel) : 0;
        double estPollenKv = (maxPollenRPM > 0) ? (normFactor / maxPollenRPM) : 0;
        double estNectarKv = (maxNectarRPM > 0) ? (normFactor / maxNectarRPM) : 0;

        telemetry.addLine("A = Pollen 100% | B = Nectar 100% | Y = Reset");
        telemetry.addData("Battery (V)", "%.2f", voltage);
        telemetry.addData("Pollen RPM / Max", "%.0f / %.0f", pollenRPM, maxPollenRPM);
        telemetry.addData("Pollen Peak Accel (RPM/s)", "%.0f", peakPollenAccel);
        telemetry.addData("Pollen Est kV / kA", "%.6f / %.6f", estPollenKv, estPollenKa);
        telemetry.addData("Nectar RPM / Max", "%.0f / %.0f", nectarRPM, maxNectarRPM);
        telemetry.addData("Nectar Peak Accel (RPM/s)", "%.0f", peakNectarAccel);
        telemetry.addData("Nectar Est kV / kA", "%.6f / %.6f", estNectarKv, estNectarKa);
        telemetry.update();

        PanelsTelemetry.INSTANCE.getTelemetry().addData("KaTest/PollenRPM", pollenRPM);
        PanelsTelemetry.INSTANCE.getTelemetry().addData("KaTest/PollenPeakAccel", peakPollenAccel);
        PanelsTelemetry.INSTANCE.getTelemetry().addData("KaTest/PollenEstKa", estPollenKa);
        PanelsTelemetry.INSTANCE.getTelemetry().addData("KaTest/NectarRPM", nectarRPM);
        PanelsTelemetry.INSTANCE.getTelemetry().addData("KaTest/NectarPeakAccel", peakNectarAccel);
        PanelsTelemetry.INSTANCE.getTelemetry().addData("KaTest/NectarEstKa", estNectarKa);
        PanelsTelemetry.INSTANCE.getTelemetry().update();
    }

    private double getRPM(DcMotorEx motor) {
        return (motor.getVelocity() / 28d) * 60.0;
    }
}
