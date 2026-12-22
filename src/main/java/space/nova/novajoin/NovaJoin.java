package space.nova.novajoin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class NovaJoin extends JavaPlugin implements Listener {
    private static final int[] GRADIENT = {0xF2E4D5, 0xE7B5A7, 0xD97770, 0xC94B4B, 0x8F252B};

    private static Component gradient(String text) {
        int[] chars = text.codePoints().toArray();
        Component result = Component.empty();
        for (int i = 0; i < chars.length; i++) {
            double position = chars.length <= 1 ? 0 : (double) i / (chars.length - 1);
            double scaled = position * (GRADIENT.length - 1);
            int segment = Math.min(GRADIENT.length - 2, (int) scaled);
            double t = scaled - segment;
            int a = GRADIENT[segment], b = GRADIENT[segment + 1];
            int r = (int) (((a >> 16) & 255) * (1 - t) + ((b >> 16) & 255) * t);
            int g = (int) (((a >> 8) & 255) * (1 - t) + ((b >> 8) & 255) * t);
            int bl = (int) ((a & 255) * (1 - t) + (b & 255) * t);
            result = result.append(Component.text(new String(Character.toChars(chars[i])),
                    TextColor.color(r, g, bl)));
        }
        return result;
    }

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("NovaJoin enabled.");
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        event.joinMessage(gradient("+ " + event.getPlayer().getName() + " присоединился к игре"));
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        event.quitMessage(gradient("− " + event.getPlayer().getName() + " покинул игру"));
    }
}
