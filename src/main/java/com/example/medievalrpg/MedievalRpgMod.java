package com.example.medievalrpg;

import com.mojang.brigadier.Command;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod("medievalrpg")
public final class MedievalRpgMod {
    private final Map<UUID, RpgClass> chosenClasses = new HashMap<>();

    public MedievalRpgMod(FMLJavaModLoadingContext context) {
        RegisterCommandsEvent.BUS.addListener(this::onRegisterCommands);
        PlayerEvent.PlayerLoggedInEvent.BUS.addListener(this::onPlayerJoin);
    }

    private void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("class")
                .then(Commands.literal("warrior").executes(ctx -> pick(ctx.getSource().getPlayerOrException(), RpgClass.WARRIOR)))
                .then(Commands.literal("mage").executes(ctx -> pick(ctx.getSource().getPlayerOrException(), RpgClass.MAGE)))
                .then(Commands.literal("ranger").executes(ctx -> pick(ctx.getSource().getPlayerOrException(), RpgClass.RANGER)))
                .then(Commands.literal("info").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    RpgClass c = chosenClasses.get(player.getUUID());
                    player.sendSystemMessage(Component.literal(
                            "Your class: " + (c == null ? "none (use /class <warrior|mage|ranger>)" : c.id())));
                    return Command.SINGLE_SUCCESS;
                })));
    }

    private int pick(ServerPlayer player, RpgClass rpgClass) {
        if (chosenClasses.containsKey(player.getUUID())) {
            player.sendSystemMessage(Component.literal(
                    "You already chose a class this life: " + chosenClasses.get(player.getUUID()).id()
                            + ". It cannot be changed (ask an admin on death if needed)."));
            return 0;
        }
        chosenClasses.put(player.getUUID(), rpgClass);
        rpgClass.apply(player);
        player.sendSystemMessage(Component.literal("You are now a " + rpgClass.id()
                + "! Small perks only - bosses stay dangerous."));
        return Command.SINGLE_SUCCESS;
    }

    private void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            player.sendSystemMessage(Component.literal(
                    "Welcome to the Medieval RPG pack! Choose a class once with /class warrior | mage | ranger. Boss fights are meant to be hard."));
        }
    }
}
