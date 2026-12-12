
/* Copyright (c) 2021 FIRST. All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without modification,
 * are permitted (subject to the limitations in the disclaimer below) provided that
 * the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice, this list
 * of conditions and the following disclaimer.
 *
 * Redistributions in binary form must reproduce the above copyright notice, this
 * list of conditions and the following disclaimer in the documentation and/or
 * other materials provided with the distribution.
 *
 * Neither the name of FIRST nor the names of its contributors may be used to endorse or
 * promote products derived from this software without specific prior written permission.
 *
 * NO EXPRESS OR IMPLIED LICENSES TO ANY PARTY'S PATENT RIGHTS ARE GRANTED BY THIS
 * LICENSE. THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS
 * "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package org.firstinspires.ftc.teamcode.opmode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.robomossystem.MoMoreBotsDrivetrain;
import org.firstinspires.ftc.teamcode.robomossystem.*;
import org.firstinspires.ftc.teamcode.utility.Constants;

import java.util.Objects;

@Autonomous(name="BioBuzz Auton", group="BioBuzz", preselectTeleOp = "BioBuzz Teleop")


public class BioBuzzAuton extends LinearOpMode {
    //get an instances of subsystem classes.
    private MoMoreBotsDrivetrain drivetrain = new MoMoreBotsDrivetrain(this);
    //get instance of shooter
    private Shooter shooter = new Shooter(this);
    //get instance of intake
    private Intake intake = new Intake(this);
    //get instance of vision
    private vision vision = new vision(this);
    //create wait timer
    private ElapsedTime waitTimer = new ElapsedTime();

    boolean dummy;

        int startingPosition =0; // will prompt for starting position between 1 and 3
        int step = 0; // current step auton

    String alliance = null;



    @Override
    public void runOpMode() {

        /* Initialize the hardware variables. Note that the strings used here must correspond
         * to the names assigned during the robot configuration step on the DS or RC devices.
         * These names are critical, label the front of the robot as FRONT. This will be
         * important later! Don't initialize motors or IMU, they are part of the drivetrain.
         */

        //ask operator which alliance they are on
        while (alliance == null){
            if (gamepad1.b) {alliance = "Red"; }
            if (gamepad1.x) {alliance = "Blue";}
            telemetry.addLine("Please select which Alliance");
            telemetry.addLine("Press X for blue");
            telemetry.addLine("Press B for red");
            telemetry.update();
        }

        //Ask Operator which starting position the Robot is in
        while (startingPosition==0){
            if (gamepad1.dpad_up){
                startingPosition=1;
                step = 1;
            }
            if (gamepad1.dpad_right) {
                startingPosition=2;
                step = 40;  // starting step for position 2
            }
            if (gamepad1.dpad_down){
                startingPosition=3;
                step = 80;
            }
            telemetry.addLine("Please Select Starting Position");
            telemetry.addLine("Press DPad Up for 1");
            telemetry.addLine("Press DPad Right for 2");
            telemetry.addLine("Press DPad Down for 3");
            telemetry.update();
        }

        telemetry.addData("selected Alliance", alliance);
        telemetry.addData("Starting Position", startingPosition);
        telemetry.update();

        //Initialize subsystems
        drivetrain.initialize();
        //initialize shooter
        shooter.init();
        //initialize intake
        intake.init();
        vision.init();

        waitForStart();

        // Set pose of Drivetrain based on Starting Position

            if (startingPosition == 1) {
                drivetrain.setPose(Constants.Drivetrain.B1);
            } else if (startingPosition ==2 ) {
                drivetrain.setPose(Constants.Drivetrain.B2);
            } else {
                drivetrain.setPose(Constants.Drivetrain.B3);
            }

        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            /* Call periodic for subsystems that have a periodic voids,
             do these first as some of the voids called by the commands and other sequences
             require data from the periodic functions.
             */
            dummy =drivetrain.periodic(); //This is called as a variable for scheduling reasons
            shooter.periodic();
            intake.periodic();

//steps for auton
            switch (step) {
                case 1: //first position 1
                    shooter.shoot();
                    waitTimer.reset();
                    if (shooter.pollenDropped) {
                        step = 2;
                    }
                    break;  //every one must have break
                case 2: //first pollen gone
                    shooter.shoot();
                    if (!shooter.shootAtSpd) {
                        step = 3;
                    }
                    break;  //every one must have break
                case 3: //waiting to shoot second ball
                    shooter.shoot();
                    if (shooter.pollenDropped) {
                        step = 4;
                    }
                    break;  //every one must have break

                case 4: //second pollen gone
                    shooter.shoot();
                    intake.runIntake();
                    if (!shooter.shootAtSpd) {
                        step = 5;
                    }
                    if (waitTimer.seconds()> 15.0){
                        step = 9;
                    }
                    break;  //every one must have break
                case 5: //waiting to shoot third ball
                    shooter.shoot();
                    if (shooter.pollenDropped) {
                        step = 6;
                    }
                    break;  //every one must have break
                case 6: //third pollen gone
                    shooter.shoot();
                    if (!shooter.shootAtSpd) {
                        step = 7;
                    }
                    if (waitTimer.seconds()> 15.0){
                        step = 9;
                    }
                    break;  //every one must have break

                case 7: //waiting to shoot fourth ball
                    shooter.shoot();
                    if (shooter.pollenDropped) {
                        step = 8;
                    }
                    break;  //every one must have break

                case 8: //fourth pollen gone
                    shooter.shoot();
                    if (!shooter.shootAtSpd) {
                        step = 9;
                    }
                    if (waitTimer.seconds()> 15.0){
                        step = 9;
                    }
                    break;  //every one must have break

                case 9: //go park
                    shooter.stopShooter();
                    intake.stopIntake();
                    drivetrain.gotoPosition(126,56,-90,0.3,.0);
                    drivetrain.gotoPosition(116,36,-90,0.3,.0);
                    drivetrain.gotoPosition(50,12,-90,0.3,.5);
                    step = 200;
                    break;  //every one must have break

                case 40: //first position 1
                    shooter.shoot();
                    if (shooter.pollenDropped) {
                    step = 41;
                    }
                break;  //every one must have break

                case 41: //first pollen gone
                    shooter.shoot();
                    if (!shooter.shootAtSpd) {
                        step = 42;
                    }
                    break;  //every one must have break

                case 42: //waiting to shoot second ball
                    shooter.shoot();
                    if (shooter.pollenDropped) {
                        step = 43;
                    }
                    break;  //every one must have break

                case 43: //second pollen gone
                    shooter.shoot();
                    intake.runIntake();
                    if (!shooter.shootAtSpd) {
                        step = 44;
                    }
                    break;  //every one must have break

                case 44: //waiting to shoot third ball
                    shooter.shoot();
                    if (shooter.pollenDropped) {
                        step = 45;
                    }
                    break;  //every one must have break

                case 45: //third pollen gone
                    shooter.shoot();
                    if (!shooter.shootAtSpd) {
                        step = 46;
                    }
                    break;  //every one must have break

                case 46: //waiting to shoot fourth ball
                    shooter.shoot();
                    if (shooter.pollenDropped) {
                        step = 47;
                    }
                    break;  //every one must have break

                case 47: //fourth pollen gone
                    shooter.shoot();
                    if (!shooter.shootAtSpd) {
                        step = 48;
                    }
                    break;  //every one must have break

                case 48: //go park
                    shooter.stopShooter();
                    intake.stopIntake();
                    drivetrain.gotoPosition(100,36,-90,0.3,.0);
                    drivetrain.gotoPosition(25,15,-90,0.3,.5);
                    step = 200;
                    break;  //every one must have break

                case 80:  //reset timer to wait for tip
                    waitTimer.reset();
                    step=81;
                    break;  //every one must have break

                case 81: //wait for timer to be 15 seconds
                    if (vision.hasCell(alliance)){
                        step =82;
                    }
                    if (waitTimer.seconds() > 20.0){
                        step=90;
                    }
                    break;  //every one must have break

                case 82: //first position 1
                    shooter.shoot();
                    if (shooter.pollenDropped) {
                        step = 83;
                    }
                    break;  //every one must have break

                case 83: //first pollen gone
                    shooter.shoot();
                    if (!shooter.shootAtSpd) {
                        step = 84;
                    }
                    break;  //every one must have break

                case 84: //waiting to shoot second ball
                    shooter.shoot();
                    if (shooter.pollenDropped) {
                        step = 85;
                    }
                    break;  //every one must have break

                case 85: //second pollen gone
                    shooter.shoot();
                    intake.runIntake();
                    if (!shooter.shootAtSpd) {
                        step = 86;
                    }
                    break;  //every one must have break

                case 86: //waiting to shoot third ball
                    shooter.shoot();
                    if (shooter.pollenDropped) {
                        step = 87;
                    }
                    break;  //every one must have break

                case 87: //third pollen gone
                    shooter.shoot();
                    if (!shooter.shootAtSpd) {
                        step = 88;
                    }
                    break;  //every one must have break

                case 88: //waiting to shoot fourth ball
                    shooter.shoot();
                    if (shooter.pollenDropped) {
                        step = 89;
                    }
                    break;  //every one must have break

                case 89: //fourth pollen gone
                    shooter.shoot();
                    if (!shooter.shootAtSpd) {
                        step = 90;
                    }
                    break;  //every one must have break

                case 90: //go park
                    shooter.stopShooter();
                    intake.stopIntake();
                    drivetrain.gotoPosition(20,63,90,0.3,.0);
                    drivetrain.gotoPosition(20,18,90,0.3,.5);
                    step = 200;
                    break;  //every one must have break

                case 200: //auton over
               //     break;  //every one must have break
            }




        telemetry.addData("step",step);
        telemetry.update();
        }
        vision.stoplimeLight();
    }
    //Put any super-system type voids here
    //TODO add timers in place of sleep

    private ElapsedTime holdingTimer = new ElapsedTime();

    void wait(double holdTime) {
        holdingTimer.reset();
        while (holdingTimer.time() < holdTime) {
        }
    }
}

