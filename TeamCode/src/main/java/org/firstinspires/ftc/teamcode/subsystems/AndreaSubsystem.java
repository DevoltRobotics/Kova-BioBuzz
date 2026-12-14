package org.firstinspires.ftc.teamcode.subsystems;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;
//POLLEN
@Configurable
public class AndreaSubsystem extends SubsystemBase {

    DcMotorEx shooterPollenMotor;

    private final LLSubsystem llSb;



/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */

    public static double pollenkV = 0.00025;

    public static PIDFCoefficients pollenCoefficients = new PIDFCoefficients(0.0012, 0, 0, 0);

    private PIDFController pollenPIDFController = new PIDFController(pollenCoefficients);

    private double pollenTargetVelocity;

/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */

    public AndreaSubsystem(HardwareMap hMap, LLSubsystem llSb) {
        shooterPollenMotor = hMap.get(DcMotorEx.class, "shooter2");

        shooterPollenMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);


        shooterPollenMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        this.llSb = llSb;
    }

    @Override
    public void periodic() {
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */

        pollenPIDFController.setCoefficients(pollenCoefficients);
        pollenPIDFController.setSetPoint(pollenTargetVelocity);

        double pollenOutput = pollenPIDFController.calculate(getPollenCurrentVelocity()) + (pollenkV * pollenTargetVelocity);

        double pollenReference = pollenkV * pollenTargetVelocity;

        if(pollenTargetVelocity == 0) {
            shooterPollenMotor.setPower(0);
        } else {
            shooterPollenMotor.setPower(pollenOutput);
        }


/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
                                                            /*TELEMETRY*\
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
        PanelsTelemetry.INSTANCE.getTelemetry().addData("Pollen/Error", getPollenError());

        PanelsTelemetry.INSTANCE.getTelemetry().addData("Pollen/TargetVelocity", pollenTargetVelocity);

        PanelsTelemetry.INSTANCE.getTelemetry().addData("Pollen/CurrentVelocity", getPollenCurrentVelocity());

        PanelsTelemetry.INSTANCE.getTelemetry().addData("shooterPollenPowerPID", shooterPollenMotor.getPower());

        PanelsTelemetry.INSTANCE.getTelemetry().addData("shooterPollenPower", pollenReference);
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
    }
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
    public void constantVelcocity() {
        pollenTargetVelocity = 1600;
    }

    public void setPollenTargetVelocity(double pollenTargetVelocity) {
        this.pollenTargetVelocity = pollenTargetVelocity;
    }

    public double getPollenCurrentVelocity() {
        return (shooterPollenMotor.getVelocity() / 28d) * 60;
    }

    public double getPollenError() {
        return pollenTargetVelocity - getPollenCurrentVelocity();
    }


    public void santiagoAmaAMechrams() {
        pollenTargetVelocity = 0;
    }
/*  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */

}