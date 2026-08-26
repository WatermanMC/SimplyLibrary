package com.github.WatermanMC.SimplyLibrary;

import com.github.WatermanMC.SimplyLibrary.api.CommandExecutor;
import com.github.WatermanMC.SimplyLibrary.api.SimplyCommandBuilder;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import java.util.*;

class SimplyCommandBuilderImpl extends Command implements SimplyCommandBuilder {
    private String namespace = "simplylibrary";
    private String permission;
    private String permissionMessage = "<red>You don't have permission to use this command!";
    private Component permissionMessageComponent = null;
    private String usageMessage = "<red>Invalid Usage!";
    private Component usageMessageComponent = null;
    private String onlyPlayersMessage = "<red>Only players can use this command!";
    private Component onlyPlayersMessageComponent = null;
    private boolean requireArgs = false;
    private boolean onlyPlayers = false;
    private CommandExecutor commandExecutor;
    private final SimplyLibrary lib = SimplyLibrary.getInstance();

    SimplyCommandBuilderImpl(@NotNull String name) {
        super(name);
        this.description = "A command made using SimplyLibrary";
    }

    public SimplyCommandBuilderImpl aliases(@NotNull String... aliases) {
        this.setAliases(Arrays.asList(aliases));
        return this;
    }

    @Override
    public SimplyCommandBuilderImpl namespace(@NotNull String namespace) {
        this.namespace = namespace.toLowerCase();
        return this;
    }

    @Override
    public SimplyCommandBuilderImpl description(@NotNull String description) {
        this.setDescription(description);
        return this;
    }

    @Override
    public SimplyCommandBuilderImpl permission(@NotNull String permission) {
        this.permission = permission;
        this.setPermission(permission);
        return this;
    }

    @Override
    public SimplyCommandBuilderImpl onlyPlayers(boolean onlyPlayers) {
        this.onlyPlayers = onlyPlayers;
        return this;
    }

    @Override
    public SimplyCommandBuilderImpl onlyPlayersMessage(@NotNull String message) {
        this.onlyPlayersMessage = message;
        return this;
    }

    @Override
    public SimplyCommandBuilderImpl onlyPlayersMessageC(@NotNull Component component) {
        this.onlyPlayersMessageComponent = component;
        return this;
    }

    @Override
    public SimplyCommandBuilderImpl permissionMessage(@NotNull String message) {
        this.permissionMessage = message;
        return this;
    }

    @Override
    public SimplyCommandBuilderImpl permissionMessageC(@NotNull Component component) {
        this.permissionMessageComponent = component;
        return this;
    }

    @Override
    public SimplyCommandBuilderImpl usageMessage(@NotNull String message) {
        this.usageMessage = message;
        return this;
    }

    @Override
    public SimplyCommandBuilderImpl usageMessageC(@NotNull Component component) {
        this.usageMessageComponent = component;
        return this;
    }

    @Override
    public SimplyCommandBuilderImpl requireArgs(boolean require) {
        this.requireArgs = require;
        return this;
    }

    @Override
    public SimplyCommandBuilder execute(CommandExecutor logic) {
        this.commandExecutor = logic;
        return this;
    }

    @Override
    public boolean execute(@NotNull CommandSender sender,
                           @NotNull String label,
                           @NotNull String[] args) {
        if (commandExecutor == null)
            throw new IllegalStateException("CommandExecutor has not been set!");

        var ctx = new CommandContextImpl(sender, label, args);

        if (onlyPlayers && !(sender instanceof Player)) {
            if (onlyPlayersMessageComponent != null) {
                this.onlyPlayersMessage = null;
                sender.sendMessage(onlyPlayersMessageComponent);
                return true;
            }

            if (onlyPlayersMessage != null)
                lib.getTextUtils().sendMessage(sender, onlyPlayersMessage);
            return true;
        }

        if (permission != null && !sender.hasPermission(permission)) {
            if (permissionMessageComponent != null) {
                this.permissionMessage = null;
                sender.sendMessage(permissionMessageComponent);
                return true;
            }

            if (permissionMessage != null)
                lib.getTextUtils().sendMessage(sender, permissionMessage);
            return true;
        }

        if (args.length == 0) {
            if (usageMessageComponent != null) {
                this.usageMessage = null;
                sender.sendMessage(usageMessageComponent);
                return true;
            }

            if (requireArgs && usageMessage != null)
                lib.getTextUtils().sendMessage(sender, usageMessage);
            else
                commandExecutor.execute(ctx);
            return true;
        }

        if (commandExecutor != null) {
            commandExecutor.execute(ctx);
            return true;
        }

        if (usageMessageComponent != null) {
            this.usageMessage = null;
            sender.sendMessage(usageMessageComponent);
            return true;
        }

        if (usageMessage != null)
            lib.getTextUtils().sendMessage(sender, usageMessage);
        return true;
    }

    @Override
    public void build() {
        if (!Bukkit.isPrimaryThread())
            throw new ConcurrentModificationException("Attempted to build a command using SimplyCommandBuilder asynchronously! " +
                    "This is NOT a bug on SimplyLibrary side! " +
                    "'.build()' must be called on the main thread!");

        try {
            var commandMap = Bukkit.getCommandMap();
            commandMap.register(this.namespace, this);
        } catch (Exception e) {
            SimplyLibrary.getLogger().severe("SimplyLibrary: Failed to make command: " + getName());
        }
    }
}