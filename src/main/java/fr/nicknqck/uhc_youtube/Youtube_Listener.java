package fr.nicknqck.uhc_youtube;

import fr.nicknqck.events.custom.GiveRoleDeclenchExternalPluginEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class Youtube_Listener implements Listener {

    @EventHandler
    private void onGiveRole(GiveRoleDeclenchExternalPluginEvent event) {
        if (event.getRoleType() instanceof Youtube_Types) {
            if (event.getRoleType().equals(Youtube_Types.NICKNQCK)) {
                event.setRoleBase(new NickNqck(event.getPlayerUUID()));
            } else if (event.getRoleType().equals(Youtube_Types.Exemple)) {
                event.setRoleBase(new Exemple(event.getPlayerUUID()));
            }
        }
    }

}