package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.FunctionalCommand;
import edu.wpi.first.wpilibj2.command.Subsystem;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Elevator.ElevatorSetpoint;

public class ElevatorCommand {
    Elevator elevator;

    public ElevatorCommand(Elevator elevator) {
        this.elevator = elevator;
    }

    public Command moveToSetpointCommand(ElevatorSetpoint target_setpoint) {
        /*
         * Init: do nothing
         * Run: run the pid to go to the setpoint
         * End: go back to manual mode
         * IsFinished: when the setpoint is reached
         * Requirements: elevator subsystem
         */

        /*
         * I'm not sure if setControl will cancel the pid in the manual control method
         *
         * Will have to find a way to also end the command when the manual method run is run
        */


        return new FunctionalCommand(
            () -> {elevator.elevatorPID(target_setpoint);},
            () -> {},
            interrupted -> {},  
            elevator::atSetpoint,
            elevator
        );
    }
}
