package fr.nicknqck.uhc_youtube;

import fr.nicknqck.GameState;
import fr.nicknqck.interfaces.ITeam;
import fr.nicknqck.roles.builder.RoleBase;
import lombok.NonNull;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

public abstract class TutoBase extends RoleBase {

    public TutoBase(UUID player) {
        super(player);
    }

    @Override
    public String[] Desc() {
        return new String[0];
    }

    @Override
    public ItemStack[] getItems() {
        return new ItemStack[0];
    }

    @Override
    public TextComponent getComponent() {
        return getDescription();
    }

    @Override
    public void RoleGiven(GameState gameState) {
        super.RoleGiven(gameState);
        onRoleGive(gameState);
    }

    @Override
    public @NonNull ITeam getOriginTeam() {
        return Youtube_Team.Youtube_team;
    }

    public abstract void onRoleGive(GameState gameState);
    public abstract TextComponent getDescription();
}