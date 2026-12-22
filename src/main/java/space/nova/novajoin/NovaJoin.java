package space.nova.novajoin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class NovaJoin extends JavaPlugin implements Listener {

    private static final TextColor JOIN_COLOR = TextColor.color(0xFF8C00);

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("NovaJoin enabled.");
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        event.joinMessage(Component.text("+", JOIN_COLOR)
                .append(Component.text(" " + event.getPlayer().getName()
                        + " присоединился к игре", NamedTextColor.GRAY)));
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        event.quitMessage(Component.text("−", NamedTextColor.RED)
                .append(Component.text(" " + event.getPlayer().getName()
                        + " покинул игру", NamedTextColor.GRAY)));
    }
}
