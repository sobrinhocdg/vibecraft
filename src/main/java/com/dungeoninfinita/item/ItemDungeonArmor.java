package com.dungeoninfinita.item;

import net.minecraft.src.*;

public class ItemDungeonArmor extends ItemArmor {
    
    // Fatores de dano customizados para cada peça
    private static final int[] DAMAGE_REDUCTION_ARRAY = {3, 8, 6, 3}; // Capacete, Peitoral, Calças, Botas
    
    public ItemDungeonArmor(int par1, int par2, int par3) {
        super(par1, EnumArmorMaterial.CHAIN, par2, par3);
        
        // Definir nome baseado no tipo de armadura
        String[] names = {"helmet", "chestplate", "leggings", "boots"};
        this.setItemName("dungeon" + capitalize(names[par3]));
        
        // Definir índice do ícone na textura
        this.setIconIndex(par3);
        
        // Ajustar durabilidade
        int maxDamage = EnumArmorMaterial.CHAIN.getMaxDamage();
        switch (par3) {
            case 0: // Capacete
                this.setMaxDamage(maxDamage / 4);
                break;
            case 1: // Peitoral
                this.setMaxDamage(maxDamage);
                break;
            case 2: // Calças
                this.setMaxDamage(maxDamage * 3 / 4);
                break;
            case 3: // Botas
                this.setMaxDamage(maxDamage / 2);
                break;
        }
    }
    
    @Override
    public int getItemEnchantability() {
        return 15; // Encantabilidade similar à armadura de malha
    }
    
    @Override
    public String getArmorTextureFile(ItemStack itemstack, int layer) {
        // Retornar o caminho da textura da armadura
        // Em 1.5.2, as texturas de armadura ficam em /mods/dungeoninfinita/textures/armor/
        if (layer == 0) {
            return "/dungeoninfinita/textures/armor/dungeonLayer1.png";
        } else {
            return "/dungeoninfinita/textures/armor/dungeonLayer2.png";
        }
    }
    
    @Override
    public boolean isValidArmor(ItemStack stack, Entity entity, int slot) {
        return true;
    }
    
    private String capitalize(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }
}
