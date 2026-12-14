package org.firstinspires.ftc.teamcode.auto;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.ParallelDeadlineGroup;
import com.seattlesolvers.solverslib.command.ParallelRaceGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.command.intake.FlorGetOutCmd;
import org.firstinspires.ftc.teamcode.command.intake.FlorInCmd;
import org.firstinspires.ftc.teamcode.command.intake.IntakeInCmd;
import org.firstinspires.ftc.teamcode.command.shooter.AndreaShootParabolasCmd;
import org.firstinspires.ftc.teamcode.command.shooter.FernandaShootParabolasCmd;
import org.firstinspires.ftc.teamcode.command.transfer.ParabolasCloseCmd;
import org.firstinspires.ftc.teamcode.command.transfer.TransferInCmd;
import org.firstinspires.ftc.teamcode.util.Alliance;
import org.firstinspires.ftc.teamcode.util.OpModeCommand;

@Autonomous(name = "Auto Blue", preselectTeleOp = "KovaTeleOpBlue")
public class AutoBlueGood extends OpModeCommand {

    private Command autoCommand;

    public AutoBlueGood() {
        super(Alliance.RED);
    }


    @Override
    public void initialize() {


        //RESOLVER PROBLEMA
        autoCommand = new SequentialCommandGroup(

                pedroSubsystem.setPoseCmd(start),

                new ParallelDeadlineGroup(
                        new WaitCommand(4000),
                        new AndreaShootParabolasCmd(
                                pollenSubsystem, transferSubsystem, intakeSubsystem, 3150
                        )
                ),

                //hola primer disparo se supone

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(moveToFlower()).withTimeout(4500),
                        new ParabolasCloseCmd(transferSubsystem),
                        new FlorInCmd(intakeSubsystem)
                ),

                new ParallelRaceGroup(
                        new WaitCommand(2000),
                        pedroSubsystem.followPathCmd(grabFlower()).withTimeout(2000),
                        new TransferInCmd(transferSubsystem),
                        new IntakeInCmd(intakeSubsystem)
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(backALilFlower()).withTimeout(2000),
                        new TransferInCmd(transferSubsystem),
                        new IntakeInCmd(intakeSubsystem)
                ),

                new ParallelRaceGroup(
                        new WaitCommand(2000),
                        pedroSubsystem.followPathCmd(getFlower()).withTimeout(2000),
                        new TransferInCmd(transferSubsystem),
                        new IntakeInCmd(intakeSubsystem)
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(goBack()),
                        new FlorGetOutCmd(intakeSubsystem)
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(secondShoot()).withTimeout(6000),
                        new TransferInCmd(transferSubsystem),
                        new IntakeInCmd(intakeSubsystem)
                ),


                new ParallelDeadlineGroup(
                        new WaitCommand(4000),
                        new AndreaShootParabolasCmd(
                                pollenSubsystem, transferSubsystem, intakeSubsystem, 3150
                        )
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(moveToFlower2()).withTimeout(2000),
                        new FlorInCmd(intakeSubsystem)
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(grabFlower2()).withTimeout(2000),
                        new SequentialCommandGroup(
                                new ParabolasCloseCmd(transferSubsystem),
                                new ParallelCommandGroup(
                                        new TransferInCmd(transferSubsystem),
                                        new IntakeInCmd(intakeSubsystem)))
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(backALilFlower2()).withTimeout(2000),
                        new TransferInCmd(transferSubsystem),
                        new IntakeInCmd(intakeSubsystem)
                ),


                new ParallelRaceGroup(
                        pedroSubsystem.followPathCmd(grabFlower2()).withTimeout(2000),
                        new TransferInCmd(transferSubsystem),
                        new IntakeInCmd(intakeSubsystem),
                        new WaitCommand(2000)
                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(goBack2()).withTimeout(1500),
                        new SequentialCommandGroup(
                                new FlorGetOutCmd(intakeSubsystem),
                                new ParallelCommandGroup(
                                        new IntakeInCmd(intakeSubsystem),
                                        new TransferInCmd(transferSubsystem)))

                ),

                new ParallelDeadlineGroup(
                        pedroSubsystem.followPathCmd(getFlower2()).withTimeout(1500),
                        new ParallelCommandGroup(
                                new IntakeInCmd(intakeSubsystem),
                                new TransferInCmd(transferSubsystem))
                ),

                new ParallelDeadlineGroup(
                        new ParallelDeadlineGroup(
                                new WaitCommand(4000),
                                new AndreaShootParabolasCmd(
                                        pollenSubsystem, transferSubsystem, intakeSubsystem, 3150
                                )
                        ),

                        new SequentialCommandGroup(
                                pedroSubsystem.followPathCmd(flowerShoot()),
                                new WaitCommand(1000)
                        )

                ),

                pedroSubsystem.followPathCmd(park())
        );


        autoCommand.schedule();
    }


    //LO DE PEDRO


        private final PoseFactory poseFactory = PoseFactory.degrees();

        private final Pose start = poseFactory.of(85, 133, 90);

        private final Pose moveToFlower = poseFactory.of(108, 94.9427, 0);

        private final Pose moveToFlowerControl1 = poseFactory.of(88.5407, 107.5529, 0);

        private final Pose grabFlowerStart = poseFactory.of(108, 94.9427, 0);

        private final Pose grabFlower = poseFactory.of(130.5, 94.6885, 0);

        private final Pose backALilFlowerStart = poseFactory.of(130.5, 94.6885, 0);

        private final Pose backALilFlower = poseFactory.of(124, 94.5, 0);

        private final Pose getFlowerStart = poseFactory.of(124, 94.5, 0);

        private final Pose getFlower = poseFactory.of(130.5, 94.5, 0);

        private final Pose goBackStart = poseFactory.of(130.5, 94.5, 0);

        private final Pose goBack = poseFactory.of(124, 94.5, 0);

        private final Pose secondShootStart = poseFactory.of(124, 94.5, 0);

        private final Pose secondShoot = poseFactory.of(80, 12, 270);

        private final Pose secondShootControl1 = poseFactory.of(120, 49.5, 0);

        private final Pose moveToFlower2Start = poseFactory.of(80, 12, 270);

        private final Pose moveToFlower2 = poseFactory.of(95, 20, 270);

        private final Pose grabFlower2Start = poseFactory.of(95, 20, 270);

        private final Pose grabFlower2 = poseFactory.of(95, 11, 270);

        private final Pose backALilFlower2Start = poseFactory.of(95, 11, 270);

        private final Pose backALilFlower2 = poseFactory.of(95, 19, 270);

        private final Pose getFlower2Start = poseFactory.of(95, 19, 270);

        private final Pose getFlower2 = poseFactory.of(95, 11, 270);

        private final Pose goBack2Start = poseFactory.of(95, 11, 270);

        private final Pose goBack2 = poseFactory.of(95, 24, 270);

        private final Pose goBack2Control1 = poseFactory.of(101, 17.4989, 0);

        private final Pose flowerShootStart = poseFactory.of(95, 24, 270);

        private final Pose flowerShoot = poseFactory.of(80, 9, 270);

        private final Pose parkStart = poseFactory.of(80, 9, 270);

        private final Pose park = poseFactory.of(131.5, 24, 270);

        private final Pose parkControl1 = poseFactory.of(83.5, 22, 0);



        public Path moveToFlower() {
            return Paths.curve(start, moveToFlowerControl1, moveToFlower).linear(start, moveToFlower);
        }

        public Path grabFlower() {
            return Paths.line(grabFlowerStart, grabFlower).linear(grabFlowerStart, grabFlower);
        }

        public Path backALilFlower() {
            return Paths.line(backALilFlowerStart, backALilFlower).linear(backALilFlowerStart, backALilFlower);
        }

        public Path getFlower() {
            return Paths.line(getFlowerStart, getFlower).linear(getFlowerStart, getFlower);
        }

        public Path goBack() {
            return Paths.line(goBackStart, goBack).linear(goBackStart, goBack);
        }

        public Path secondShoot() {
            return Paths.curve(secondShootStart, secondShootControl1, secondShoot).linear(secondShootStart, secondShoot);
        }

        public Path moveToFlower2() {
            return Paths.line(moveToFlower2Start, moveToFlower2).linear(moveToFlower2Start, moveToFlower2);
        }

        public Path grabFlower2() {
            return Paths.line(grabFlower2Start, grabFlower2).linear(grabFlower2Start, grabFlower2);
        }

        public Path backALilFlower2() {
            return Paths.line(backALilFlower2Start, backALilFlower2).linear(backALilFlower2Start, backALilFlower2);
        }

        public Path getFlower2() {
            return Paths.line(getFlower2Start, getFlower2).linear(getFlower2Start, getFlower2);
        }

        public Path goBack2() {
            return Paths.curve(goBack2Start, goBack2Control1, goBack2).linear(goBack2Start, goBack2);
        }

        public Path flowerShoot() {
            return Paths.line(flowerShootStart, flowerShoot).linear(flowerShootStart, flowerShoot);
        }

        public Path park() {
            return Paths.curve(parkStart, parkControl1, park).linear(parkStart, park);
        }
    }
