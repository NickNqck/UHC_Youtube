package fr.nicknqck.uhc_youtube;

import fr.nicknqck.Main;
import fr.nicknqck.utils.event.EventUtils;
import org.bukkit.plugin.java.JavaPlugin;

public final class UHC_Youtube extends JavaPlugin {

    @Override
    public void onEnable() {
        Main.getInstance().getGameConfig().getPlayableMdj().add(Youtube_MDJ.YOUTUBE_MDJ);
        EventUtils.registerEvents(new Youtube_Listener());
        try {
            Main.getInstance().getRoleManager().registerRole(NickNqck.class);
            Main.getInstance().getRoleManager().registerRole(Exemple.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
