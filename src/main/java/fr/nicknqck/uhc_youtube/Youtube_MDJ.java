package fr.nicknqck.uhc_youtube;

import fr.nicknqck.Main;
import fr.nicknqck.enums.TeamList;
import fr.nicknqck.interfaces.IMDJ;
import fr.nicknqck.invs.TeamRoleInventory;
import fr.nicknqck.items.GUIItems;
import fr.nicknqck.utils.fastinv.FastInv;
import fr.nicknqck.utils.itembuilder.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.function.Consumer;

public enum Youtube_MDJ implements IMDJ {

    YOUTUBE_MDJ(new ItemBuilder(Material.IRON_SWORD).setName("§cYoutube").toItemStack())
    ;

    private final ItemStack itemStack;

    Youtube_MDJ(ItemStack itemStack) {
        this.itemStack = itemStack;
    }

    @Override
    public ItemStack getItem() {
        return this.itemStack;
    }

    @Override
    public Consumer<Player> getConsumer() {
        return player -> {
            final FastInv fastInv = new FastInv(27, "§cSuper Youtube");
            fastInv.setItem(5, getItem(), event -> {
                new TeamRoleInventory("§cYoutube§7 ->§a Shinobis", TeamList.Shinobi, "ns") {
                    @Override
                    protected void onBackClick(Player player) {
                        player.openInventory(GUIItems.getSelectNSInventory());
                        Main.getInstance().getInventories().updateNSInventory(player);
                    }
                }.open(player);
            });
            fastInv.open(player);
        };
    }
}
