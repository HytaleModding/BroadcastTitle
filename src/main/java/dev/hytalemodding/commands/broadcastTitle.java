package dev.hytalemodding.commands;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.util.EventTitleUtil;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class broadcastTitle extends CommandBase {

    public broadcastTitle() {
        super("broadcast", "Broadcasts a title to all players");
        this.setPermissionGroups("OP");
    }

    private final RequiredArg<String> title = this.withRequiredArg("title", "The title message to broadcast", ArgTypes.STRING);
    private final RequiredArg<String> subtitle = this.withRequiredArg("subtitle", "The subtitle message to broadcast", ArgTypes.STRING);

    @Override
    protected void executeSync(@Nonnull CommandContext commandContext) {
        String t = title.get(commandContext);
        String st = subtitle.get(commandContext);

        Universe.get().getPlayers().forEach(playerRef -> {
            assert playerRef.getWorldUuid() != null;
            World world = Universe.get().getWorld(playerRef.getWorldUuid());
            world.execute(() -> {
                EventTitleUtil.showEventTitleToPlayer(playerRef, Message.raw(t), Message.raw(st), true);
            });
        });
    }
}
