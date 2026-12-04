package org.firstinspires.ftc.teamcode.subsystems;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;


//INTAKE
public class NiconiconiiSubsystem extends SubsystemBase {

    DcMotor intake;
    Servo flor;

    ElapsedTime ballTimer;

    //DistanceSensor laser;

    double howManyBalls;

    //double distanceLaser = laser.getDistance(DistanceUnit.CM);

    public NiconiconiiSubsystem(HardwareMap hMap) {
        intake = hMap.get(DcMotor.class, "intake");
        flor = hMap.get(Servo.class, "flor");
        //laser = hMap.get(DistanceSensor.class, "laser");
    }

    public void intakeIn() {
        intake.setPower(1);
    }

    //public void ballCount() {
      //  if (!Double.isNaN(distanceLaser) && ballTimer.seconds() > 0.2) {
       //     howManyBalls++;
     //   }

    //}

    public double getBallCount() {
        return howManyBalls;
    }

    public void florIn() {
        flor.setPosition(1);
    }//HAY QUE AJUSTAR LAS POSICIONES DE LA FLOOOORRRR

    public void florGetOut() {
        flor.setPosition(0.35);
    }

    public void intakeOut() {
        intake.setPower(-1);
    }

    public void intakeShoot() {
        intake.setPower(0.4);
    }

    public void intakeStop() {
        intake.setPower(0);
    }

}
