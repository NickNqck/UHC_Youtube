package fr.nicknqck.uhc_youtube;

import fr.nicknqck.interfaces.IRoles;
import fr.nicknqck.interfaces.ITeam;
import fr.nicknqck.utils.itembuilder.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public enum Youtube_Types implements IRoles<Youtube_Types> {

    NICKNQCK(Youtube_Team.Youtube_team, "ytb", 0, new ItemBuilder(Material.GOLDEN_CARROT).setName("§cNickNqck").toItemStack(), "§bNickNqck"),
    Exemple(Youtube_Team.Youtube_team, "ytb", 1, new ItemBuilder(Material.INK_SACK).setDurability(7).setName("§cExemple").toItemStack(), "§bNickNqck")
    ;

    private final Youtube_Team team;
    private final String mdj;
    private final int nmb;
    private final ItemStack itemStack;
    private final String gdesign;

    Youtube_Types(Youtube_Team team, String mdj, int nmb, ItemStack itemStack, String gdesign) {
        this.team = team;
        this.mdj = mdj;
        this.nmb = nmb;
        this.itemStack = itemStack;
        this.gdesign = gdesign;
    }

    @Override
    public ITeam getTeam() {
        return this.team;
    }

    @Override
    public String getMdj() {
        return this.mdj;
    }

    @Override
    public int getNmb() {
        return this.nmb;
    }

    @Override
    public ItemStack getItem() {
        return this.itemStack;
    }

    @Override
    public String getGDesign() {
        return this.gdesign;
    }
}
