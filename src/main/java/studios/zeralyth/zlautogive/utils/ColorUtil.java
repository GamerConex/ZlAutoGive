package studios.zeralyth.zlautogive.utils;

import net.md_5.bungee.api.ChatColor;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ColorUtil {

    private static final Pattern HEX_PATTERN = Pattern.compile("&#([A-Fa-f0-9]{6})");

    public static String color(String message) {
        if (message == null) return "";

        Matcher matcher = HEX_PATTERN.matcher(message);
        while (matcher.find()) {
            message = message.replace(
                    matcher.group(),
                    ChatColor.of("#" + matcher.group(1)).toString()
            );
        }

        return ChatColor.translateAlternateColorCodes('&', message);
    }
}

