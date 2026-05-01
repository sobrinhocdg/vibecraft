package com.dungeoninfinita;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.Init;
import cpw.mods.fml.common.Mod.PreInit;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.network.NetworkMod;
import cpw.mods.fml.common.registry.GameRegistry;

import com.dungeoninfinita.world.WorldProviderDungeon;
import com.dungeoninfinita.entity.EntityDungeonBoss;
import com.dungeoninfinita.item.ItemDungeonSword;
import com.dungeoninfinita.item.ItemDungeonArmor;

import net.minecraft.src.*;

@Mod(modid = "dungeoninfinita", name = "Dungeon Infinita", version = "1.0.0")
@NetworkMod(clientSideRequired = true, serverSideRequired = true)
public class DungeonInfinita {

    @SidedProxy(clientSide = "com.dungeoninfinita.ClientProxy", serverSide = "com.dungeoninfinita.CommonProxy")
    public static CommonProxy proxy;

    // ID da dimensão customizável via config
    public static int dungeonDimensionID = 42;

    // IDs dos blocos e itens (configuráveis)
    public static int blockDungeonStoneID = 2000;
    public static int itemDungeonSwordID = 20000;
    public static int itemDungeonArmorID = 20001;
    public static int itemBossDropID = 20002;

    // Referência ao boss para registro
    public static EntityDungeonBoss dungeonBoss;

    @PreInit
    public void preInit(FMLPreInitializationEvent event) {
        // Carregar configuração se necessário
        // Em 1.5.2, configs eram geralmente em .cfg na pasta minecraft/config
    }

    @Init
    public void init(FMLInitializationEvent event) {
        // Registrar WorldProvider para a dimensão de dungeon
        GameRegistry.registerWorldProvider(new WorldProviderDungeon(), dungeonDimensionID);

        // Registrar blocos customizados
        Block dungeonStone = new BlockDungeonStone(blockDungeonStoneID, 0).setHardness(3.0F).setResistance(10.0F);
        GameRegistry.registerBlock(dungeonStone, "dungeonStone");

        // Registrar itens customizados
        ItemDungeonSword dungeonSword = new ItemDungeonSword(itemDungeonSwordID - 256, EnumToolMaterial.IRON);
        GameRegistry.registerItem(dungeonSword, "dungeonSword");

        ItemDungeonArmor dungeonHelmet = new ItemDungeonArmor(itemDungeonArmorID - 256, 0, 0);
        GameRegistry.registerItem(dungeonHelmet, "dungeonHelmet");

        ItemDungeonArmor dungeonChestplate = new ItemDungeonArmor(itemDungeonArmorID + 1 - 256, 0, 1);
        GameRegistry.registerItem(dungeonChestplate, "dungeonChestplate");

        ItemDungeonArmor dungeonLeggings = new ItemDungeonArmor(itemDungeonArmorID + 2 - 256, 0, 2);
        GameRegistry.registerItem(dungeonLeggings, "dungeonLeggings");

        ItemDungeonArmor dungeonBoots = new ItemDungeonArmor(itemDungeonArmorID + 3 - 256, 0, 3);
        GameRegistry.registerItem(dungeonBoots, "dungeonBoots");

        // Registrar item de drop do boss
        Item bossDropItem = new ItemBossDrop(itemBossDropID - 256).setItemName("bossDrop");
        GameRegistry.registerItem(bossDropItem, "bossDrop");

        // Registrar entidade do boss
        EntityRegistry.registerGlobalEntityID(EntityDungeonBoss.class, "DungeonBoss", 
            EntityRegistry.findGlobalUniqueEntityId());
        EntityRegistry.registerSpawn(EntityDungeonBoss.class, dungeonDimensionID, 0, 1, EntityDungeonBoss.class);

        // Inicializar proxy para registrar texturas no cliente
        proxy.init();
    }
}
