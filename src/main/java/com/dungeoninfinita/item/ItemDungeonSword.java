package com.dungeoninfinita.item;

import net.minecraft.src.*;

public class ItemDungeonSword extends ItemSword {
    
    // Dano customizado (pode ser ajustado)
    private float customDamage;
    
    public ItemDungeonSword(int par1, EnumToolMaterial par2EnumToolMaterial) {
        super(par1, par2EnumToolMaterial);
        
        // Ajustar dano base do material
        switch (par2EnumToolMaterial) {
            case WOOD:
                this.customDamage = 4.0F;
                break;
            case STONE:
                this.customDamage = 5.0F;
                break;
            case IRON:
                this.customDamage = 7.0F;
                break;
            case GOLD:
                this.customDamage = 4.5F;
                break;
            case DIAMOND:
                this.customDamage = 10.0F;
                break;
            default:
                this.customDamage = 6.0F;
                break;
        }
        
        // Definir nome e textura
        this.setItemName("dungeonSword");
        this.setIconIndex(0); // Índice do ícone na textura
        this.setMaxStackSize(1);
        this.setMaxDamage(par2EnumToolMaterial.getMaxUses());
        this.setEfficiencyOnProperMaterial(par2EnumToolMaterial.getEfficiencyOnProperMaterial());
        this.damageVsEntity = (int) this.customDamage;
    }
    
    @Override
    public int getDamageVsEntity(Entity entity) {
        // Retornar dano customizado contra entidades
        return (int) this.customDamage;
    }
    
    @Override
    public boolean hitEntity(ItemStack par1ItemStack, EntityLiving par2EntityLiving, EntityLiving par3EntityLiving) {
        // Efeito especial ao acertar entidade (opcional)
        par1ItemStack.damageItem(1, par3EntityLiving);
        return true;
    }
    
    @Override
    public boolean onBlockDestroyed(ItemStack par1ItemStack, World par2World, int par3, int par4, int par5, int par6, EntityLiving par7EntityLiving) {
        // Dano ao quebrar blocos
        if (Block.blocksList[par3] != null && Block.blocksList[par3].getBlockHardness(par2World, par4, par5, par6) != 0.0F) {
            par1ItemStack.damageItem(2, par7EntityLiving);
        }
        return true;
    }
    
    @Override
    public boolean isFull3D() {
        return true; // Espada é renderizada em 3D
    }
    
    @Override
    public EnumAction getItemUseAction(ItemStack par1ItemStack) {
        return EnumAction.block; // Pode bloquear
    }
    
    @Override
    public int getMaxItemUseDuration(ItemStack par1ItemStack) {
        return 72000; // Duração máxima do uso
    }
    
    @Override
    public ItemStack onFoodEaten(ItemStack par1ItemStack, World par2World, EntityLiving par3EntityLiving) {
        return par1ItemStack;
    }
    
    @Override
    public ItemStack onItemRightClick(ItemStack par1ItemStack, World par2World, EntityPlayer par3EntityPlayer) {
        // Bloqueio com a espada
        par3EntityPlayer.setItemInUse(par1ItemStack, this.getMaxItemUseDuration(par1ItemStack));
        return par1ItemStack;
    }
}
