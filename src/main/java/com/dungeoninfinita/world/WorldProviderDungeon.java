package com.dungeoninfinita.world;

import net.minecraft.src.*;

public class WorldProviderDungeon extends WorldProvider {
    
    @Override
    public void registerWorldChunkManager() {
        // Configurar o gerenciador de chunks para usar nosso ChunkProvider customizado
        this.worldChunkMgr = new WorldChunkManagerHell(BiomeGenBase.hell, 1.0F);
        this.terrainType = "dungeon";
    }

    @Override
    public IChunkGenerator getChunkGenerator() {
        // Retornar nosso ChunkProvider customizado que gera salas e corredores
        return new ChunkProviderDungeon(this.worldObj, this.worldObj.getSeed());
    }

    @Override
    public int getAverageGroundLevel() {
        return 60;
    }

    @Override
    public boolean isSurfaceWorld() {
        return false; // Não é um mundo de superfície (sem céu)
    }

    @Override
    public float calculateCelestialAngle(long par1, float par3) {
        return 0.5F; // Ângulo fixo para simular escuridão constante
    }

    @Override
    public boolean canCoordinateBeSpawn(int par1, int par2) {
        return true;
    }

    @Override
    public float getCloudHeight() {
        return -1.0F; // Sem nuvens
    }

    @Override
    public boolean shouldMapRenderSky() {
        return false; // Não renderizar céu no mapa
    }

    @Override
    public boolean doesXZShowFog(int par1, int par2) {
        return true; // Neblina para esconder as bordas da dungeon
    }

    @Override
    public String getDimensionName() {
        return "Dungeon Infinita";
    }

    @Override
    public String getSaveFolder() {
        return "DUNGEON";
    }

    @Override
    public boolean canRespawnHere() {
        return true; // Permitir respawn nesta dimensão
    }

    @Override
    public boolean isDaytime() {
        return false; // Sempre "noite" na dungeon
    }
}
