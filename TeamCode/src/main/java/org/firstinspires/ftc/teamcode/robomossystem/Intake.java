package org.firstinspires.ftc.teamcode.robomossystem;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.utility.Constants;

// Create class for intake and shooter subsystem
public class Intake {
    // Private instance fo singleton pattern
    private static Intake instance;

    //Private consturctor contaning installation code
    public Intake(LinearOpMode opmode) {
        myOpMode = opmode;
    }

    public void init (){
        //Define and configure hardware
        intakeMotor = myOpMode.hardwareMap.get(DcMotorEx.class,Constants.Intake.intakeMotor);
        intakeMotor.setDirection(Constants.Intake.intakeDir);
        leftServo = myOpMode.hardwareMap.servo.get(Constants.Intake.leftFlrServo);
        rightServo = myOpMode.hardwareMap.servo.get(Constants.Intake.rightFlrServo);
        rightServo.setDirection(Servo.Direction.REVERSE);
        flrArmUp();

    }

    // Declare motor with encoder and servo

    private static DcMotorEx intakeMotor = null;
    //declare arm servos
    private static Servo leftServo = null;
    private static Servo rightServo = null;

    // Define a constructor that allows the OpMode to pass a reference
    private LinearOpMode myOpMode;



    /** This void will be called by both Teleop and Auton to execute periodic items required when
     * other items are not being called by the teleop or auton. Variables declared between this
     * comment and the void are updated by the void for use by the teleop, auton or telemetry
     * class which sends items telemetry or the dashboard
    **/


    public void periodic(){

    }

    public void runIntake (){
        intakeMotor.setPower(Constants.Intake.intakePower);
        myOpMode.telemetry.addData("Intake Power",Constants.Intake.intakePower);
    }

    public void stopIntake (){
        intakeMotor.setPower(0.0);
        myOpMode.telemetry.addData("Intake Power",0.0);
    }
    public void intake_reverse(){
        intakeMotor.setPower(Constants.Intake.intRevPwr);
    }
    public void flrArmUp (){
        leftServo.setPosition(Constants.Intake.flrArmUP);
        rightServo.setPosition(Constants.Intake.flrArmUP);
    }

    public void  flrArmDn (){
        leftServo.setPosition(Constants.Intake.flrArmDn);
        rightServo.setPosition(Constants.Intake.flrArmDn);
    }
}

