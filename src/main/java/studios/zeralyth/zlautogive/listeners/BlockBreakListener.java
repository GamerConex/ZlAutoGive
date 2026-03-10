package studios.zeralyth.zlautogive.listeners;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;
import studios.zeralyth.zlautogive.ZlAutoGive;
import studios.zeralyth.zlautogive.utils.ColorUtil;

import java.util.Random;

public class BlockBreakListener implements Listener {

    private final ZlAutoGive plugin;
    private final boolean enabled;
    private final Random random = new Random();

    public BlockBreakListener(ZlAutoGive plugin, boolean enabled) {
        this.plugin = plugin;
        this.enabled = enabled;
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if (!enabled || event.isCancelled()) return;

        Block block = event.getBlock();
        ItemStack tool = event.getPlayer().getInventory().getItemInMainHand();

        // Determinar drops
        ItemStack[] drops;

        if (block.getType().name().endsWith("_LEAVES")) {
            // Bloques de hojas
            drops = block.getDrops(tool).toArray(new ItemStack[0]);

            // Probabilidad de manzana (0.5% por hoja vanilla)
            double chance = 0.005;
            if (Math.random() < chance) {
                int multiplier = getMultiplier(event);
                ItemStack apple = new ItemStack(Material.APPLE, 1 * multiplier);
                giveOrDrop(event, block, apple);
            }

        } else {
            // Otros bloques normales
            drops = block.getDrops(tool).toArray(new ItemStack[0]);
        }

        // Cancelar drops originales
        event.setDropItems(false);

        // Dar drops con multiplicador y manejar inventario lleno
        int multiplier = getMultiplier(event);
        for (ItemStack drop : drops) {
            ItemStack toGive = drop.clone();
            toGive.setAmount(drop.getAmount() * multiplier);
            giveOrDrop(event, block, toGive);
        }
    }

    // Obtener multiplicador según permisos
    private int getMultiplier(BlockBreakEvent event) {
        int multiplier = 1;
        if (plugin.getConfig().isConfigurationSection("multipliers")) {
            for (String key : plugin.getConfig().getConfigurationSection("multipliers").getKeys(false)) {
                if (event.getPlayer().hasPermission("zlautogive.multiplier." + key)) {
                    multiplier = Math.max(multiplier, plugin.getConfig().getInt("multipliers." + key));
                }
            }
        }
        return multiplier;
    }

    // Intentar dar al inventario, si está lleno tirar al suelo y enviar mensaje
    private void giveOrDrop(BlockBreakEvent event, Block block, ItemStack item) {
        var leftover = event.getPlayer().getInventory().addItem(item);

        leftover.values().forEach(i -> {
            block.getWorld().dropItemNaturally(block.getLocation(), i);

            String message = plugin.getMessages().getString("inventory-full");
            if (message != null) {
                message = message.replace("%prefix%", plugin.getMessages().getString("prefix"))
                                 .replace("%amount%", String.valueOf(i.getAmount()))
                                 .replace("%item%", i.getType().name());
                event.getPlayer().sendMessage(ColorUtil.color(message));
            }
        });
    }
}

