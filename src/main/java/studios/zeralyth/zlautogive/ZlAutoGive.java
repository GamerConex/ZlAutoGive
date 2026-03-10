package studios.zeralyth.zlautogive;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import studios.zeralyth.zlautogive.commands.AutoGiveCommand;
import studios.zeralyth.zlautogive.listeners.BlockBreakListener;
import studios.zeralyth.zlautogive.utils.ColorUtil;

import java.io.File;

public class ZlAutoGive extends JavaPlugin {

    private boolean enabledOnStartup;
    private FileConfiguration messages;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        saveResource("messages.yml", false);

        enabledOnStartup = getConfig().getBoolean("system-enabled");
        loadMessages();

        Bukkit.getPluginManager().registerEvents(
                new BlockBreakListener(this, enabledOnStartup),
                this
        );

        AutoGiveCommand command = new AutoGiveCommand(this);
        getCommand("zlautogive").setExecutor(command);
        getCommand("zlautogive").setTabCompleter(command);

        sendStartupMessage();
    }

    private void sendStartupMessage() {
        Bukkit.getConsoleSender().sendMessage(ColorUtil.color(
                "&x&0&0&7&f&f&f&lZlAutoGive\n" +
                "&7Thank you for using our plugin.\n" +
                "&7Developed by &bZeralyth Studios"
        ));
    }

    public boolean isEnabledOnStartup() {
        return enabledOnStartup;
    }

    public FileConfiguration getMessages() {
        return messages;
    }

    public void loadMessages() {
        messages = YamlConfiguration.loadConfiguration(
                new File(getDataFolder(), "messages.yml")
        );
    }
}

