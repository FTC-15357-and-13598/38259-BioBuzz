package org.firstinspires.ftc.teamcode.robomossystem;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.utility.Constants;

// Create class for intake and shooter subsystem
public class Shooter {
    // Private instance fo singleton pattern
    private static Shooter instance;

    //Private consturctor contaning installation code
    public Shooter(LinearOpMode opmode) {
        myOpMode = opmode;
    }

    public void init (){
        //Define and configure hardware
        Shooter = myOpMode.hardwareMap.get(DcMotorEx.class,Constants.Shooter.shooterMotor);
        Shooter.setDirection(Constants.Shooter.shooterDirection);
        Shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        sequencer = (DcMotor) myOpMode.hardwareMap.get(Constants.Shooter.seqMotor);
        sequencer.setDirection(Constants.Shooter.SeqDirec);
    }

    // Declare motor with encoder and servo

    private static DcMotorEx Shooter = null;
    private static DcMotor sequencer = null;

    // Define a constructor that allows the OpMode to pass a reference
    private LinearOpMode myOpMode;

    /** This void will be called by both Teleop and Auton to execute periodic items required when
     * other items are not being called by the teleop or auton. Variables declared between this
     * comment and the void are updated by the void for use by the teleop, auton or telemetry
     * class which sends items telemetry or the dashboard
    **/

    public boolean shootAtSpd;

    public void periodic(){

        shootAtSpd = (Shooter.getVelocity() >Constants.Shooter.shootLimit && Shooter.getVelocity() <Constants.Shooter.shootLimitHigh);
        myOpMode.telemetry.addData("shooter speed", Shooter.getVelocity());
    }

    public void runSequencer (){
        sequencer.setPower(Constants.Shooter.seqPwr);
        myOpMode.telemetry.addData("Sequencer Power",Constants.Shooter.seqPwr);
    }

    public void stopSequencer (){
        sequencer.setPower(0.0);
        myOpMode.telemetry.addData("Sequencer Power",0.0);
    }

    public void reverseSequencer (){
        sequencer.setPower(Constants.Shooter.seqReversePwr);
        myOpMode.telemetry.addData("Sequencer Power",Constants.Shooter.seqReversePwr);
    }

    public void runShooter(){
        Shooter.setPower(Constants.Shooter.shootPower);
        myOpMode.telemetry.addData("Shooter Power",Constants.Shooter.shootPower);
    }

    public void revShooter(){
        Shooter.setPower(Constants.Shooter.shooterBackUpPower);
        myOpMode.telemetry.addData("Shooter Power",Constants.Shooter.shooterBackUpPower);
    }

    public void stopShooter(){
        Shooter.setPower(0.0);
        myOpMode.telemetry.addData("Shooter Power",0.0);
    }

    public void stop_shooting(){
        stopShooter();
        stopSequencer();
    }

    //run shooter,run sequencer if at speed
    public void shoot(){
        runShooter();
        if (shootAtSpd) {
            runSequencer();
        }
        else {
            stopSequencer();
        }
    }
}
