
package org.purpurmc.purpur.command;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class PhoenixCommand extends Command {

    public PhoenixCommand(String name) {
        super(name);
        this.description = "PhoenixEngine information";
        this.usageMessage = "/phoenix [info | version]";
        this.setPermission("phoenix.command.info");
    }

    @Override
    public List<String> tabComplete(
        CommandSender sender,
        String alias,
        String[] args
    ) {
        if (args.length == 1) {
            return Stream.of("info", "version")
                .filter(arg -> arg.startsWith(args[0].toLowerCase()))
                .collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

    @Override
    public boolean execute(
        CommandSender sender,
        String label,
        String[] args
    ) {
        if (!testPermission(sender)) return true;

        if (args.length == 0 ||
            args[0].equalsIgnoreCase("info") ||
            args[0].equalsIgnoreCase("version")) {

            sender.sendMessage(Component.text(
                "🔥 PhoenixEngine 26.4.1",
                NamedTextColor.GOLD
            ));
            sender.sendMessage(Component.text(
                "Motor de servidor Minecraft basado en Purpur",
                NamedTextColor.GRAY
            ));
            sender.sendMessage(Component.text(
                "Powered by PhoenixDev",
                NamedTextColor.RED
            ));

            return true;
        }

        sender.sendMessage(Component.text(
            "Uso: " + usageMessage,
            NamedTextColor.RED
        ));
        return true;
    }
}
