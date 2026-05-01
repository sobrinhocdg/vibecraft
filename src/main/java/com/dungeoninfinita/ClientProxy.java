package com.dungeoninfinita;

import cpw.mods.fml.client.registry.RenderingRegistry;
import net.minecraft.src.ModLoader;

public class ClientProxy extends CommonProxy {
    @Override
    public void init() {
        // Client-side initialization
        registerTextures();
    }

    @Override
    public void registerTextures() {
        // Em 1.5.2, as texturas são registradas via ModLoader
        // Os arquivos de textura devem estar em: /mods/dungeoninfinita/textures/items/
        
        // Registrar texturas dos itens
        ModLoader.addName("/dungeoninfinita/textures/items/dungeonSword.png");
        ModLoader.addName("/dungeoninfinita/textures/items/dungeonHelmet.png");
        ModLoader.addName("/dungeoninfinita/textures/items/dungeonChestplate.png");
        ModLoader.addName("/dungeoninfinita/textures/items/dungeonLeggings.png");
        ModLoader.addName("/dungeoninfinita/textures/items/dungeonBoots.png");
        ModLoader.addName("/dungeoninfinita/textures/items/bossDrop.png");
        
        // Registrar texturas do boss (armor layer)
        ModLoader.addName("/dungeoninfinita/textures/entity/dungeonBoss.png");
    }
}
