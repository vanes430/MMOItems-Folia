package net.Indyuce.mmoitems.api.interaction.projectile;

import io.lumine.mythic.lib.api.item.NBTItem;
import io.lumine.mythic.lib.gson.JsonParser;
import io.lumine.mythic.lib.player.particle.ParticleInformation;
import net.Indyuce.mmoitems.MMOItems;
import org.bukkit.entity.AbstractArrow;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;

public class ArrowParticles implements Runnable {
    private ScheduledTask task;
    private final AbstractArrow arrow;
    private final ParticleInformation particleInfo;

    public ArrowParticles(AbstractArrow arrow, NBTItem item) {
        this.arrow = arrow;
        this.particleInfo = ParticleInformation.fromJson(JsonParser.parseString(item.getString("MMOITEMS_ARROW_PARTICLES")).getAsJsonObject());

        this.task = arrow.getScheduler().runAtFixedRate(MMOItems.plugin, scheduled -> run(), () -> {
        }, 1, 1);
    }

    @Override
    public void run() {
        if (arrow.isDead() || arrow.isOnGround()) {
            if (task != null) task.cancel();
            return;
        }

        particleInfo.display(arrow.getLocation().add(0, 0, 0));
    }
}
