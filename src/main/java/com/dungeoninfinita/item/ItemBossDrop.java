package com.dungeoninfinita.item;

import net.minecraft.src.*;

public class ItemBossDrop extends Item {
    
    public ItemBossDrop(int par1) {
        super(par1);
        this.setItemName("bossDrop");
        this.setIconIndex(0);
        this.setMaxStackSize(64);
        this.setCreativeTab(CreativeTabs.tabMisc);
    }
    
    @Override
    public String getItemNameIS(ItemStack itemstack) {
        return "item.bossDrop";
    }
}
