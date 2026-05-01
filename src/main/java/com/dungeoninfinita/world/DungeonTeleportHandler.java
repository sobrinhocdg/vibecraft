package com.dungeoninfinita.world;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.src.*;
import cpw.mods.fml.common.FMLCommonHandler;

public class DungeonTeleportHandler {
    
    private static boolean hasSpawnedBefore = false;
    
    public DungeonTeleportHandler() {
        // Registrar o listener de eventos
        FMLCommonHandler.instance().bus().register(this);
    }
    
    /**
     * Detecta quando um jogador entra no mundo pela primeira vez
     * e o teleporta para a dimensão de Dungeon
     */
    @SubscribeEvent
    public void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.player instanceof EntityPlayerMP && !hasSpawnedBefore) {
            EntityPlayerMP player = (EntityPlayerMP) event.player;
            
            // Verificar se é o primeiro spawn no Overworld
            if (player.dimension == 0) {
                // Teleportar para a dimensão de dungeon
                teleportToDungeon(player);
                hasSpawnedBefore = true;
            }
        }
    }
    
    /**
     * Teleporta o jogador para a dimensão de Dungeon
     */
    public static void teleportToDungeon(EntityPlayerMP player) {
        int dungeonDimensionID = com.dungeoninfinita.DungeonInfinita.dungeonDimensionID;
        
        // Criar o teleporter customizado
        TeleporterDungeon teleporter = new TeleporterDungeon(
            FMLCommonHandler.instance().getMinecraftServerInstance().worldServerForDimension(dungeonDimensionID)
        );
        
        // Transferir o jogador para a dimensão de dungeon
        player.travelToDimension(dungeonDimensionID);
        
        // Após o teleporte, garantir que está em posição segura
        player.setPositionAndUpdate(player.posX, player.posY, player.posZ);
    }
    
    /**
     * Método alternativo usando EntityJoinWorldEvent
     */
    @SubscribeEvent
    public void onEntityJoinWorld(EntityJoinWorldEvent event) {
        if (event.entity instanceof EntityPlayerMP && !hasSpawnedBefore) {
            EntityPlayerMP player = (EntityPlayerMP) event.entity;
            
            // Se o jogador está entrando no Overworld pela primeira vez
            if (player.dimension == 0 && event.world.isRemote == false) {
                // Pequeno delay para garantir que o jogador foi totalmente carregado
                // Em 1.5.2, isso pode ser feito via tick handler ou diretamente
                teleportToDungeon(player);
                hasSpawnedBefore = true;
            }
        }
    }
}
