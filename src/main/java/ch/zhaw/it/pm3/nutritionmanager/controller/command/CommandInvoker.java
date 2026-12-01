package ch.zhaw.it.pm3.nutritionmanager.controller.command;

import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Invoker that executes commands.
 * Provides centralized command execution with validation, logging, and exception handling.
 */
public class CommandInvoker {
    
    private static final Logger logger = Logger.getLogger(CommandInvoker.class.getName());
    
    /**
     * Executes a command.
     * Validates the command, logs execution, and handles exceptions.
     *
     * @param command the command to execute, must not be null
     * @throws NullPointerException if command is null
     */
    public static void execute(Command command) {
        Objects.requireNonNull(command, "Command must not be null");
        
        String commandName = command.getClass().getSimpleName();
        logger.log(Level.FINE, "Executing command: {0}", commandName);
        
        try {
            command.execute();
            logger.log(Level.FINE, "Command executed successfully: {0}", commandName);
        } catch (RuntimeException e) {
            logger.log(Level.SEVERE, 
                    "Error executing command: " + commandName, e);
            throw e;
        }
    }
}

