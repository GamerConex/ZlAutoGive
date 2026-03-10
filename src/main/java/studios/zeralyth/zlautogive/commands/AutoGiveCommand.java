package studios.zeralyth.zlautogive.commands;

import org.bukkit.command.*;
import org.bukkit.entity.Player;
import studios.zeralyth.zlautogive.ZlAutoGive;
import studios.zeralyth.zlautogive.utils.MessageUtil;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class AutoGiveCommand implements CommandExecutor, TabCompleter {

    private final ZlAutoGive plugin;

    public AutoGiveCommand(ZlAutoGive plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if (sender instanceof Player player) {
            if (!player.isOp() && !player.hasPermission("zlautogive.admin")) {
                MessageUtil.send(sender, "no-permission");
                return true;
            }
        }

        // Si no hay subcomando, mostrar help
        if (args.length == 0) {
            MessageUtil.send(sender, "help");
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "on" -> {
                plugin.getConfig().set("system-enabled", true);
                plugin.saveConfig();
                MessageUtil.send(sender, "enabled-pending-restart");
            }
            case "off" -> {
                plugin.getConfig().set("system-enabled", false);
                plugin.saveConfig();
                MessageUtil.send(sender, "disabled-pending-restart");
            }
            case "reload" -> {
                plugin.reloadConfig();
                plugin.loadMessages();
                MessageUtil.send(sender, "reloaded");
            }
            default -> MessageUtil.send(sender, "help");
        }

        return true;
    }

    // TAB autocomplete
    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String alias, String[] args) {
        if (args.length == 1) {
            return Arrays.asList("on", "off", "reload");
        }
        return Collections.emptyList();
    }
}

