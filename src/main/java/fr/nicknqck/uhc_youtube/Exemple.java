package fr.nicknqck.uhc_youtube;

import fr.nicknqck.GameState;
import fr.nicknqck.enums.EffectWhen;
import fr.nicknqck.interfaces.IRoles;
import fr.nicknqck.player.GamePlayer;
import fr.nicknqck.roles.builder.AutomaticDesc;
import fr.nicknqck.roles.builder.RoleBase;
import fr.nicknqck.utils.Loc;
import fr.nicknqck.utils.StringUtils;
import fr.nicknqck.utils.itembuilder.ItemBuilder;
import fr.nicknqck.utils.powers.Cooldown;
import fr.nicknqck.utils.powers.ItemPower;
import fr.nicknqck.utils.powers.Power;
import fr.nicknqck.utils.raytrace.RayTrace;
import lombok.NonNull;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Exemple extends TutoBase{

    public Exemple(UUID player) {
        super(player);
    }

    @Override
    public void onRoleGive(GameState gameState) {
        givePotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 60, 0, false, false), EffectWhen.PERMANENT);
        givePotionEffect(new PotionEffect(PotionEffectType.INCREASE_DAMAGE, 20*60*3, 0, false, false), EffectWhen.AT_KILL);
        addPower(new RegenerationPower(this));
        addPower(new CiblagePower(this), true);
    }

    @Override
    public TextComponent getDescription() {
        return AutomaticDesc.createFullAutomaticDesc(this);
    }

    @Override
    public String getName() {
        return "Exemple";
    }

    @Override
    public @NonNull IRoles<?> getRoles() {
        return Youtube_Types.Exemple;
    }
    private static final class RegenerationPower extends Power {

        public RegenerationPower(@NonNull RoleBase role) {
            super("§dPouvoir régénérant§r", null, role,
                    "§7Toute les§c 10 secondes§7, vous vous régénérez de§c 1❤§7.");
            new RegenerationRunnable(this).runTaskTimer(getPlugin(), 0, 20);
        }

        @Override
        public boolean onUse(@NonNull Player player, @NonNull Map<String, Object> map) {
            return true;
        }
        private static final class RegenerationRunnable extends BukkitRunnable {

            private final RegenerationPower power;
            private int timeLeft = 10;

            public RegenerationRunnable(RegenerationPower power) {
                this.power = power;
            }

            @Override
            public void run() {
                if (!GameState.inGame()) {
                    cancel();
                    return;
                }
                final GamePlayer gamePlayer = power.getRole().getGamePlayer();
                if (!gamePlayer.check()) return;
                gamePlayer.getActionBarManager().updateActionBar("exemple.regen", "§bTemps avant les soins:§c "+ StringUtils.secondsTowardsBeautiful(this.timeLeft));
                if (this.timeLeft <= 0) {
                    this.timeLeft = 10;
                    final Player player = Bukkit.getPlayer(gamePlayer.getUuid());
                    if (player != null) {
                        if (!this.power.checkUse(player, new HashMap<>()))return;
                        player.setHealth(Math.min(player.getHealth() + 2.0, player.getMaxHealth()));
                        player.sendMessage("§aVous avez bien été§d soigner§a.");
                    }
                    return;
                }
                this.timeLeft--;
            }
        }
    }
    private static final class CiblagePower extends ItemPower {

        private final LeftPower leftPower;
        private final RightPower rightPower;

        public CiblagePower(@NonNull RoleBase role) {
            super("§cCiblage§r", new Cooldown(1), new ItemBuilder(Material.NETHER_STAR).setName("§cCiblage"), role);
            this.leftPower = new LeftPower(role);
            this.rightPower = new RightPower(role);
            setSendCooldown(false);
            getShowCdRunnable().setCustomText(true);
        }

        @Override
        public boolean onUse(@NonNull Player player, @NonNull Map<String, Object> map) {
            if (getInteractType().equals(InteractType.INTERACT)) {
                final PlayerInteractEvent event = (PlayerInteractEvent) map.get("event");
                if (event.getAction().name().contains("LEFT")) {
                    return this.leftPower.checkUse(player, map);
                } else {
                    return this.rightPower.checkUse(player, map);
                }
            }
            return false;
        }

        @Override
        public void tryUpdateActionBar() {
            getShowCdRunnable().setCustomTexte("§cCiblage§7 (§cGauche§7): "+(this.leftPower.getCooldown().isInCooldown() ? "§b"+StringUtils.secondsTowardsBeautiful(this.leftPower.getCooldown().getCooldownRemaining()) : "§aUtilisable") + "§7 | §cCiblage§7 (§cDroit§7): "+(this.rightPower.getCooldown().isInCooldown() ? "§b"+StringUtils.secondsTowardsBeautiful(this.rightPower.getCooldown().getCooldownRemaining()) : "§aUtilisable"));
        }

        private static final class LeftPower extends Power {

            public LeftPower(@NonNull RoleBase role) {
                super("§cCiblage§7 (§fGauche§7)§r", new Cooldown(60*3), role);
                setShowInDesc(false);
                role.addPower(this);
            }

            @Override
            public boolean onUse(@NonNull Player player, @NonNull Map<String, Object> map) {
                final Player target = RayTrace.getTargetPlayer(player, 30, null);
                if (target != null) {
                    final Location location = Loc.getRandomLocationAroundLocation(target.getLocation(), 10);
                    player.teleport(location);
                    player.sendMessage("§7Vous avez été téléporter proche de§c "+target.getName());
                    target.sendMessage("§7Quelqu'un s'est téléporter proche de vous.");
                    return true;
                } else {
                    player.sendMessage("§cIl faut viser un joueur !");
                }
                return false;
            }
        }
        private static final class RightPower extends Power {

            public RightPower(@NonNull RoleBase role) {
                super("§cCiblage§7 (§fDroit§7)§r", new Cooldown(60*4), role);
                setShowInDesc(false);
                role.addPower(this);
            }

            @Override
            public boolean onUse(@NonNull Player player, @NonNull Map<String, Object> map) {
                final Player target = RayTrace.getTargetPlayer(player, 30, null);
                if (target != null) {
                    final Location location = Loc.getRandomLocationAroundLocation(player.getLocation(), 10);
                    target.teleport(location);
                    target.sendMessage("§7Vous avez été téléporter proche de§c "+target.getName());
                    player.sendMessage("§7Quelqu'un s'est téléporter proche de vous.");
                    return true;
                } else {
                    player.sendMessage("§cIl faut viser un joueur !");
                }
                return false;
            }
        }
    }
}