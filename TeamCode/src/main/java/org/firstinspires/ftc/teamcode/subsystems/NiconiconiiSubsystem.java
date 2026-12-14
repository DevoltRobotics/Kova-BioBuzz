package org.firstinspires.ftc.teamcode.subsystems;
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;


//INTAKE
@Configurable
public class NiconiconiiSubsystem extends SubsystemBase {

    DcMotor intake;
    Servo flor;
    Servo luz;

    ElapsedTime ballTimer;

    //DistanceSensor laser;

    public static double florIn = 0;
    public static double florGetOut = 0.98;

    double howManyBalls;

   // double distanceLaser = laser.getDistance(DistanceUnit.CM);

    public NiconiconiiSubsystem(HardwareMap hMap) {
        intake = hMap.get(DcMotor.class, "intake");
        flor = hMap.get(Servo.class, "flor");
       // laser = hMap.get(DistanceSensor.class, "laser");
        luz = hMap.get(Servo.class, "luz");

        florGetOut();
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
        flor.setPosition(florIn);
    }

    public void florGetOut() {
        flor.setPosition(florGetOut);
    }

    public void intakeOut() {
        intake.setPower(-1);
    }

    public void intakeShoot() {
        intake.setPower(0.8);
    }

    public void intakeStop() {
        intake.setPower(0);
    }

//    public void ballDeteccted() {
//        if (!Double.isNaN(distanceLaser)) {
//            luz.setPosition(0.444);
//        }else {
//            luz.setPosition(0.722);
//        }
//    }

}
