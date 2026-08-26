package com.github.WatermanMC.SimplyLibrary.api;

import org.bukkit.command.CommandSender;

public interface CommandContext {
    /**
     * Gets the sender of the command
     *
     * @return {@link CommandSender}
     */
    CommandSender getSender();

    /**
     * Gets the command/alias name of command what the sender has executed
     *
     * @return {@link String}
     */
    String getLabel();

    /**
     * Gets the arguments of a command what the sender has executed
     *
     * @return Array of {@link String}
     */
    String[] getArgs();

    /**
     * Checks whether if the sender is a {@link org.bukkit.entity.Player}
     *
     * @return A boolean
     */
    boolean isPlayer();

    /**
     * Checks whether if the sender is a {@link org.bukkit.command.ConsoleCommandSender}
     * @return A boolean
     */
    boolean isConsole();
}