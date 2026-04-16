package fr.nicknqck.uhc_youtube;

import fr.nicknqck.interfaces.ITeam;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public enum Youtube_Team implements ITeam {

    Youtube_team("§c", "Youtube", "ytb", false)
    ;

    private final List<Player> playerList;
    private final String color;
    private final String name;
    private final String mdj;
    private final boolean solo;

    Youtube_Team(String color, String name, String mdj, boolean solo) {
        this.playerList = new ArrayList<>();
        this.color = color;
        this.name = name;
        this.mdj = mdj;
        this.solo = solo;
    }


    @Override
    public List<Player> getList() {
        return this.playerList;
    }

    @Override
    public String getColor() {
        return this.color;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getMdj() {
        return this.mdj;
    }

    @Override
    public boolean isSolo() {
        return this.solo;
    }

    @Override
    public void addPlayer(Player player) {
        this.playerList.add(player);
    }
}
