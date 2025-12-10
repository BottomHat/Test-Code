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
         * Requirements: elevator subsystem
         */

        // variable types not needed in lambda
        // interrupted is a boolean

        return new FunctionalCommand(
            () -> {},
            () -> {elevator.elevatorPID(target_setpoint);},
            interrupted -> {/*stuff here */},  
            elevator::atSetpoint,
            elevator
        );
    }
}
