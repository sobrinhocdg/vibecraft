package com.dungeoninfinita.world;

import net.minecraft.src.*;

public class BlockDungeonStone extends Block {
    
    public BlockDungeonStone(int par1, int par2) {
        super(par1, par2, Material.rock);
        this.setHardness(3.0F);
        this.setResistance(10.0F);
        this.setStepSound(soundStoneFootstep);
        this.setBlockName("dungeonStone");
        this.setCreativeTab(CreativeTabs.tabBlock);
    }
    
    @Override
    public int idDropped(int par1, Random par2Random, int par3) {
        // Dropa o próprio bloco quando quebrado
        return this.blockID;
    }
    
    @Override
    public int quantityDropped(Random par1Random) {
        return 1;
    }
    
    @Override
    public boolean isOpaqueCube() {
        return true;
    }
    
    @Override
    public boolean renderAsNormalBlock() {
        return true;
    }
}
