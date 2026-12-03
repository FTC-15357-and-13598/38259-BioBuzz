package org.firstinspires.ftc.teamcode.robomossystem;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import java.util.List;
import org.firstinspires.ftc.teamcode.utility.Constants;

// Create class for intake and shooter subsystem
public class vision {

    //Private consturctor contaning installation code
    public vision(LinearOpMode opmode) {
        myOpMode = opmode;
    }

    // Define a constructor that allows the OpMode to pass a reference
    private LinearOpMode myOpMode;

    //create and get limelight
    private Limelight3A limelight;

    //Initialize AprilTag processor and vision portal
    public void init (){
        limelight = myOpMode.hardwareMap.get(Limelight3A .class, "limelight");
        limelight.start();

    }

    public void stoplimeLight(){
        limelight.stop();
    }

    public boolean hasCell (String alliance){
        LLResult result = limelight.getLatestResult();
        if (result.isValid()) {
            // Access fiducial results and search for specific tags
            List<LLResultTypes.FiducialResult> fiducialResults = result.getFiducialResults();
            for (LLResultTypes.FiducialResult fr : fiducialResults) {
                if (alliance =="Blue"){
                    if (fr.getFiducialId() == 38) {return true;}
                    if (fr.getFiducialId() == 39) {return true;}
                    if (fr.getFiducialId() == 40) {return true;}
                    if (fr.getFiducialId() == 41) {return true;}
                    } else {
                    if (fr.getFiducialId() == 30) {return true;}
                    if (fr.getFiducialId() == 31) {return true;}
                    if (fr.getFiducialId() == 32) {return true;}
                    if (fr.getFiducialId() == 33) {return true;}
                    }
                }
        }
        return false;
    }




}
