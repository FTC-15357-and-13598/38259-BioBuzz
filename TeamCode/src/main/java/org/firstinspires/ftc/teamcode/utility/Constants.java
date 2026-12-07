package org.firstinspires.ftc.teamcode.utility;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.hardware.Servo;

public class Constants {
    // Create subclasses for the Drivetrain and each control item such as servos and motors.

    public static final class Drivetrain {
        // Hardware Configuration for Drivetrain Items
        // ------------------------------------------------------------

        // Drivetrain Motors, Define configured name and direction
        public static final String MOTOR_LF = "DT-LF";
        public static final DcMotorSimple.Direction LF_Direction =DcMotorSimple.Direction.FORWARD;
        public static final String MOTOR_LB = "DT-LR";
        public static final DcMotorSimple.Direction LB_Direction =DcMotorSimple.Direction.FORWARD ;
        public static final String MOTOR_RF = "DT-RF";
        public static final DcMotorSimple.Direction RF_Direction =DcMotorSimple.Direction.REVERSE;
        public static final String MOTOR_RB = "DT-RR";
        public static final DcMotorSimple.Direction RB_Direction =DcMotorSimple.Direction.REVERSE;

        //Define name of IMU on Control hub and Control lHub Orientation Logo facing direction need to be revered depending on
        //if robot starts facing the wall or not
        public static final String IMU = "imu";
        public static final RevHubOrientationOnRobot.LogoFacingDirection HUB_LOGO_WALL = RevHubOrientationOnRobot.LogoFacingDirection.LEFT;
        public static final RevHubOrientationOnRobot.LogoFacingDirection HUB_LOGO_AWAY = RevHubOrientationOnRobot.LogoFacingDirection.RIGHT;
        public static final RevHubOrientationOnRobot.UsbFacingDirection HUB_USB = RevHubOrientationOnRobot.UsbFacingDirection.UP;

        // Position Tuning constants
        // TODO Tune gains and accels for robot. Currnently moves in an odd rhomboid way.

        public static final double X_GAIN          = -0.09;    // Strength of axial position control
        public static final double X_ACCEL         = 1000;  //previously 50   // Acceleration limit.  Percent Power change per second.  1.0 = 0-100% power in 1 sec.
        public static final double X_TOLERANCE     = 1.5;     // Controller is is "inPosition" if position error is < +/- this amount
        public static final double X_DEADBAND      = 0.2;     // Error less than this causes zero output.  Must be smaller than DRIVE_TOLERANCE
        public static final double X_MAX_AUTO      = 0.9;     // "default" Maximum Axial power limit during autonomous

        public static final double Y_GAIN         = -0.09;    // Strength of lateral position control
        public static final double Y_ACCEL        = 1000;  //previously 50   // Acceleration limit.  Percent Power change per second.  1.0 = 0-100% power in 1 sec.
        public static final double Y_TOLERANCE    = 1.5;     // Controller is is "inPosition" if position error is < +/- this amount
        public static final double Y_DEADBAND     = 0.2;     // Error less than this causes zero output.  Must be smaller than DRIVE_TOLERANCE
        public static final double Y_MAX_AUTO     = 0.9;     // "default" Maximum Lateral power limit during autonomous

        public static final double HEADING_GAIN            = 0.015;    // Strength of Yaw position control
        public static final double HEADING_ACCEL           = 1000;  //previously 50   // Acceleration limit.  Percent Power change per second.  1.0 = 0-100% power in 1 sec.
        public static final double HEADING_TOLERANCE       = 3.0;     // Controller is is "inPosition" if position error is < +/- this amount
        public static final double HEADING_DEADBAND        = 0.5;    // Error less than this causes zero output.  Must be smaller than DRIVE_TOLERANCE
        public static final double HEADING_MAX_AUTO        = 0.9;     // "default" Maximum Yaw power limit during autonomous

        //Constants for OTOS
        public static final String Otos ="sensor_otos"; // Define Devicename for Otos

        //Todo define starting linear and angular scalers, offset on robot and starting pose
        public static final SparkFunOTOS.Pose2D offset = new SparkFunOTOS.Pose2D(0,0,180); // Offset for Otos mounting on robot
        public static final double linearScaler = 0.915;
        public static final double angularScaler = 1.0;

        public static final SparkFunOTOS.Pose2D R1 = new SparkFunOTOS.Pose2D(36,19,180.0); // Starting position red 1
        public static final SparkFunOTOS.Pose2D R2 = new SparkFunOTOS.Pose2D(36,29,180.0); // Starting position red 2
        public static final SparkFunOTOS.Pose2D R3 = new SparkFunOTOS.Pose2D(36,39,180.0); // Starting position red 3
        public static final SparkFunOTOS.Pose2D B1 = new SparkFunOTOS.Pose2D(136,56,-90.0); // Starting position blue 1
        public static final SparkFunOTOS.Pose2D B2 = new SparkFunOTOS.Pose2D(133,34,-110); // Starting position blue 2
        public static final SparkFunOTOS.Pose2D B3 = new SparkFunOTOS.Pose2D(8.5,63,90.0); // Starting position blue 3

        public static final double alignGain = 0.1; //gain for auto align
    }
    public static final class Shooter {
        // Drivetrain Motors, Define configured name and direction
        public static final String shooterMotor = "Shooter";
        public static final DcMotorSimple.Direction shooterDirection =DcMotorSimple.Direction.FORWARD;

        public static final String seqMotor = "Sequencer";
        public static final DcMotor.Direction SeqDirec = com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.FORWARD;

        public static final double shootPower         =0.485;
        public static final double shooterBackUpPower =-0.2;
        public static final int shootLimit = (int)(shootPower * 2380);
        public static final int shootLimitHigh = (int) (shootPower * 2485);
        public static final double seqPwr          =0.5;
        public static final double seqReversePwr       =-0.2;

        public static final String colorID = "sensor_color";

        public static final double triggerDistance = 5.75;

    }

    public static final class Intake {
        public static final String intakeMotor = "Intake";
        public static final DcMotorSimple.Direction intakeDir = DcMotorSimple.Direction.REVERSE;
        public static final double intakePower = 1.0;
        public static final double intRevPwr = -0.4;
        public static final String leftFlrServo = "intake_left_servo";
        public static final String rightFlrServo = "intake_right_servo";
        public static final double flrArmUP = .41;
        public static final double flrArmDn = .33; //Was 0.335
    }
    public static final class Telemetry {
        public static final boolean showTelemetry       =true;
        public static final boolean showDashBoard       =true;
    }







}