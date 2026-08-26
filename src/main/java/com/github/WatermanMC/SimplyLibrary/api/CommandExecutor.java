package com.github.WatermanMC.SimplyLibrary.api;

/**
 * A command executor interface for creating the command logic in {@link SimplyCommandBuilder}
 *
 * @since 1.0-BETA
 * @author WatermanMC
 */
@FunctionalInterface
public interface CommandExecutor {
    /**
     * Used to execute the main command name (label) in {@link SimplyCommandBuilder}
     *
     * @param context The context for the command
     */
    void execute(CommandContext context);
}