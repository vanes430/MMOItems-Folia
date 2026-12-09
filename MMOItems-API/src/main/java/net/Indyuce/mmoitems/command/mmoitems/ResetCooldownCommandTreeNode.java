package net.Indyuce.mmoitems.command.mmoitems;

import io.lumine.mythic.lib.command.CommandTreeExplorer;
import io.lumine.mythic.lib.command.CommandTreeNode;
import io.lumine.mythic.lib.command.argument.Argument;
import io.lumine.mythic.lib.api.player.MMOPlayerData;
import net.Indyuce.mmoitems.MMOItems;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class ResetCooldownCommandTreeNode extends CommandTreeNode {
    private final Argument<Player> argPlayer;

    public ResetCooldownCommandTreeNode(CommandTreeNode parent) {
        super(parent, "resetcooldown");

        argPlayer = addArgument(Argument.PLAYER_OR_SENDER);
    }

    @Override
    public @NotNull CommandResult execute(CommandTreeExplorer explorer, CommandSender sender, String[] args) {
        final var player = explorer.parse(argPlayer);

        // Clear on the target's own entity thread: the cooldown map is per-player
        // state and must not be mutated from the global/console thread on Folia.
        player.getScheduler().run(MMOItems.plugin, task -> {
            MMOPlayerData.get(player).getCooldownMap().clearAllCooldowns();
            player.sendMessage(MMOItems.plugin.getPrefix() + "All your skill cooldowns have been reset.");
            if (sender != player)
                sender.sendMessage(MMOItems.plugin.getPrefix() + "Reset all skill cooldowns of " + player.getName() + ".");
        }, () -> {
        });

        return CommandResult.SUCCESS;
    }
}
