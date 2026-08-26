package com.github.WatermanMC.SimplyLibrary;

import com.github.WatermanMC.SimplyLibrary.api.CommandContext;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

class CommandContextImpl implements CommandContext {
    private final CommandSender sender;
    private final String label;
    private final String[] args;
    private boolean isPlayer = false;
    private boolean isConsole = false;

    CommandContextImpl(@NotNull CommandSender sender,
                       @NotNull String label,
                       @NotNull String[] args) {
        this.sender = sender;
        this.label = label;
        this.args = args;

        if (sender instanceof Player) isPlayer = true;
        if (sender instanceof ConsoleCommandSender) isConsole = true;
    }

    @Override
    public CommandSender getSender() {
        return sender;
    }

    @Override
    public String getLabel() {
        return label;
    }

    @Override
    public String[] getArgs() {
        return args;
    }

    @Override
    public boolean isPlayer() {
        return isPlayer;
    }

    @Override
    public boolean isConsole() {
        return isConsole;
    }
}
