package studios.zeralyth.zlautogive.utils;

import org.bukkit.command.CommandSender;
import studios.zeralyth.zlautogive.ZlAutoGive;

public class MessageUtil {

    public static void send(CommandSender sender, String path) {
        ZlAutoGive plugin = ZlAutoGive.getPlugin(ZlAutoGive.class);

        String prefix = plugin.getMessages().getString("prefix");
        String message = plugin.getMessages().getString(path);

        if (message == null) return;

        message = message.replace("%prefix%", prefix);

        sender.sendMessage(ColorUtil.color(message));
    }
}

