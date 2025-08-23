package me.eXo8_.playertrail.command;

import me.eXo8_.playertrail.PlayerTrail;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class PlayerTrailCommand implements CommandExecutor, TabCompleter
{
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (!sender.isOp())
        {
            sender.sendMessage("§cУ тебя нет прав!");
            return true;
        }

        if (args.length > 0 && args[0].equalsIgnoreCase("reload"))
        {
            PlayerTrail.getConfiguration().reload();
            sender.sendMessage("§aReloaded!");
            return true;
        }

        return false;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (sender.isOp())
            if (args.length == 1)
                return List.of("reload");

        return List.of();
    }
}
