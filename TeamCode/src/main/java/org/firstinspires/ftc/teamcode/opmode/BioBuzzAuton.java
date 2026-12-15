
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

        int startingPosition = 0; // will prompt for starting position between 1 and 3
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
                case 1: //start shooter
                    shooter.runShooter();
                    waitTimer.reset();
                    if (shooter.shootAtSpd) {
                        step = 2;
                    }
                    break;  //every one must have break

                case 2: //start shooting
                    shooter.shoot();
                    if (waitTimer.seconds() >2.0) {
                        step = 3;
                    }
                    break;  //every one must have break

                case 3: //start intake
                    shooter.shoot();
                    intake.runIntake();
                    if (waitTimer.seconds() >5.0) {
                        step = 4;
                    }
                    break;  //every one must have break

                case 4: //go park
                    shooter.stopShooter();
                    intake.stopIntake();
                    drivetrain.gotoPosition(126,56,-90,0.3,.0);
                    drivetrain.gotoPosition(116,36,-90,0.3,.0);
                    drivetrain.gotoPosition(50,12,-90,0.3,.5);
                    step = 200;
                    break;  //every one must have break

                case 40: //start shooter
                    shooter.runShooter();
                    if (shooter.shootAtSpd) {
                    step = 41;
                    }
                break;  //every one must have break

                case 41: //start shooting
                    shooter.shoot();
                    if (waitTimer.seconds() > 2.0) {
                        step = 42;
                    }
                    break;  //every one must have break

                case 42: //start intake
                    shooter.shoot();
                    intake.runIntake();
                    if (waitTimer.seconds() >5.0) {
                        step = 43;
                    }
                    break;  //every one must have break

                case 43:  //go park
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

                case 81: //wait for tip or time to park
                    if (vision.hasCell(alliance)){
                        step =82;
                        waitTimer.reset();
                    } else if (waitTimer.seconds() > 23.0){
                        step=85;
                    }
                    break;  //every one must have break

                case 82: //start shooter
                    shooter.runShooter();
                    if (shooter.shootAtSpd) {
                        step = 83;
                    }
                    break;  //every one must have break

                case 83: //start shooting
                    shooter.shoot();
                    intake.runIntake();
                    if (waitTimer.seconds() > 2.0) {
                        step = 84;
                    }
                    break;  //every one must have break

                case 84: //run intake
                    shooter.shoot();
                    intake.runIntake();
                    if (waitTimer.seconds()>7.0) {
                        step = 85;
                    }
                    break;  //every one must have break

                case 85: //go park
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

