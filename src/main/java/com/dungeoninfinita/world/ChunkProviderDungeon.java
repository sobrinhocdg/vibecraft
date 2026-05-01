package com.dungeoninfinita.world;

import cpw.mods.fml.common.IWorldGenerator;
import net.minecraft.src.*;

import java.util.Random;

public class ChunkProviderDungeon implements IChunkGenerator {
    private World worldObj;
    private Random rand;
    private long seed;
    
    // Configurações da geração procedural
    private static final int ROOM_MIN_SIZE = 5;
    private static final int ROOM_MAX_SIZE = 15;
    private static final int CORRIDOR_WIDTH = 3;
    private static final int MAX_ROOMS = 20;
    
    public ChunkProviderDungeon(World world, long seed) {
        this.worldObj = world;
        this.seed = seed;
        this.rand = new Random(seed);
    }

    @Override
    public void populate(IChunkProvider provider, int chunkX, int chunkZ) {
        // População de chunks (spawners, baús, etc.) pode ser adicionada aqui
        BlockSand.fallInstantly = true;
    }

    @Override
    public boolean generateStructuresInChunk(World world, Random random, int chunkX, int chunkZ) {
        return false;
    }

    @Override
    public byte[] loadBlockGeneratorData(byte[] blockIDArray, int chunkX, int chunkZ) {
        if (blockIDArray == null) {
            blockIDArray = new byte[32768];
        }
        
        // Preencher com ar primeiro
        for (int i = 0; i < blockIDArray.length; i++) {
            blockIDArray[i] = 0;
        }
        
        // Gerar salas e corredores usando Random Walk
        generateDungeonLayout(blockIDArray, chunkX, chunkZ);
        
        return blockIDArray;
    }

    private void generateDungeonLayout(byte[] blockIDArray, int chunkX, int chunkZ) {
        int chunkStartX = chunkX * 16;
        int chunkStartZ = chunkZ * 16;
        
        // Altura base do chão
        int floorY = 60;
        
        // Gerar piso e teto de pedra
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int globalX = chunkStartX + x;
                int globalZ = chunkStartZ + z;
                
                // Piso sólido
                setBlock(blockIDArray, x, floorY - 1, z, (byte) Block.stone.blockID);
                setBlock(blockIDArray, x, floorY, z, (byte) DungeonInfinita.blockDungeonStoneID);
                
                // Teto sólido (sem céu)
                setBlock(blockIDArray, x, floorY + 8, z, (byte) Block.stone.blockID);
                setBlock(blockIDArray, x, floorY + 9, z, (byte) DungeonInfinita.blockDungeonStoneID);
                
                // Paredes laterais (bordas do chunk)
                if (x == 0 || x == 15 || z == 0 || z == 15) {
                    for (int y = floorY + 1; y < floorY + 8; y++) {
                        setBlock(blockIDArray, x, y, z, (byte) DungeonInfinita.blockDungeonStoneID);
                    }
                } else {
                    // Interior é ar (corredores e salas serão gerados)
                    for (int y = floorY + 1; y < floorY + 8; y++) {
                        setBlock(blockIDArray, x, y, z, (byte) 0);
                    }
                }
            }
        }
        
        // Algoritmo Random Walk para gerar corredores dentro do chunk
        int startX = 8;
        int startZ = 8;
        int steps = 50 + rand.nextInt(50);
        
        int currentX = startX;
        int currentZ = startZ;
        
        for (int step = 0; step < steps; step++) {
            // Direção aleatória (Norte, Sul, Leste, Oeste)
            int direction = rand.nextInt(4);
            
            switch (direction) {
                case 0: currentZ--; break; // Norte
                case 1: currentZ++; break; // Sul
                case 2: currentX--; break; // Oeste
                case 3: currentX++; break; // Leste
            }
            
            // Manter dentro dos limites do chunk
            if (currentX >= 1 && currentX <= 14 && currentZ >= 1 && currentZ <= 14) {
                // Escavar corredor
                for (int y = floorY + 1; y < floorY + 8; y++) {
                    setBlock(blockIDArray, currentX, y, currentZ, (byte) 0);
                }
                
                // Criar paredes de tijolo ao redor do corredor
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dz = -1; dz <= 1; dz++) {
                        int nx = currentX + dx;
                        int nz = currentZ + dz;
                        if (nx >= 0 && nx <= 15 && nz >= 0 && nz <= 15) {
                            if (dx != 0 || dz != 0) {
                                // Parede apenas se não for parte do corredor principal
                                if (rand.nextFloat() > 0.3f) {
                                    setBlock(blockIDArray, nx, floorY, nz, (byte) Block.brick.blockID);
                                    setBlock(blockIDArray, nx, floorY + 8, nz, (byte) Block.brick.blockID);
                                }
                            }
                        }
                    }
                }
            } else {
                // Voltar para dentro dos limites
                currentX = Math.max(1, Math.min(14, currentX));
                currentZ = Math.max(1, Math.min(14, currentZ));
            }
        }
        
        // Gerar algumas salas maiores em posições aleatórias
        int numRooms = 1 + rand.nextInt(3);
        for (int r = 0; r < numRooms; r++) {
            int roomX = 2 + rand.nextInt(10);
            int roomZ = 2 + rand.nextInt(10);
            int roomSize = ROOM_MIN_SIZE + rand.nextInt(ROOM_MAX_SIZE - ROOM_MIN_SIZE);
            
            // Limitar tamanho ao chunk
            roomSize = Math.min(roomSize, Math.min(15 - roomX, 15 - roomZ));
            
            for (int rx = 0; rx < roomSize; rx++) {
                for (int rz = 0; rz < roomSize; rz++) {
                    int px = roomX + rx;
                    int pz = roomZ + rz;
                    if (px >= 0 && px <= 15 && pz >= 0 && pz <= 15) {
                        for (int y = floorY + 1; y < floorY + 8; y++) {
                            setBlock(blockIDArray, px, y, pz, (byte) 0);
                        }
                    }
                }
            }
        }
    }
    
    private void setBlock(byte[] blockIDArray, int x, int y, int z, byte blockID) {
        if (x >= 0 && x < 16 && y >= 0 && y < 128 && z >= 0 && z < 16) {
            int index = (y * 16 + z) * 16 + x;
            if (index >= 0 && index < blockIDArray.length) {
                blockIDArray[index] = blockID;
            }
        }
    }

    @Override
    public void replaceBlocksForBiome(int par1, int par2, byte[] par3ArrayOfByte, BiomeGenBase[] par4ArrayOfBiomeGenBase) {
        // Não necessário para dungeon
    }

    @Override
    public double getHeights(int par1, int par2, boolean par3, double[] par4ArrayOfDouble, double par5, double par6, boolean par7) {
        return 0.0;
    }

    @Override
    public void init() {
        // Inicialização adicional se necessária
    }

    @Override
    public byte[] pickBlockForGivenCoords(int par1, int par2, int par3) {
        return null;
    }
}
