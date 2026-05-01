package com.dungeoninfinita.world;

import net.minecraft.src.*;

public class TeleporterDungeon extends Teleporter {
    private WorldServer worldObjInstance;
    private Random random;

    public TeleporterDungeon(WorldServer par1WorldServer) {
        super(par1WorldServer);
        this.worldObjInstance = par1WorldServer;
        this.random = new Random();
    }

    @Override
    public boolean placeInExistingPortal(Entity entity, float rotationYaw) {
        // Não criar portal de obsidiana - apenas posicionar o jogador em coordenadas seguras
        int x = (int) entity.posX;
        int y = (int) entity.posY;
        int z = (int) entity.posZ;
        
        // Encontrar uma posição segura dentro da dungeon
        findSafePosition(entity, x, y, z);
        
        return true;
    }

    @Override
    public boolean makePortal(Entity entity) {
        // Não criar nenhum portal nesta dimensão
        return true;
    }

    @Override
    public void removeStalePortalLocations(long par1) {
        // Não fazer nada - não há portais para gerenciar
    }

    @Override
    public boolean func_85188_a() {
        return false;
    }

    /**
     * Encontra uma posição segura para o jogador na dungeon
     */
    private void findSafePosition(Entity entity, int x, int y, int z) {
        // Procurar um lugar seguro começando da posição atual
        for (int attempt = 0; attempt < 20; attempt++) {
            int checkX = x + random.nextInt(20) - 10;
            int checkZ = z + random.nextInt(20) - 10;
            
            // Encontrar o chão mais próximo
            int checkY = findGroundLevel(checkX, checkZ);
            
            if (checkY > 0 && isSafeLocation(checkX, checkY, checkZ)) {
                // Teleportar para a posição segura
                entity.setPosition((double) checkX + 0.5, (double) checkY, (double) checkZ + 0.5);
                return;
            }
        }
        
        // Se não encontrar posição segura, usar posição padrão no centro do spawn
        int spawnX = worldObjInstance.getSpawnPoint().x;
        int spawnZ = worldObjInstance.getSpawnPoint().z;
        int spawnY = findGroundLevel(spawnX, spawnZ);
        
        if (spawnY > 0) {
            entity.setPosition((double) spawnX + 0.5, (double) spawnY, (double) spawnZ + 0.5);
        } else {
            // Fallback: posição fixa segura
            entity.setPosition(0.5, 62.0, 0.5);
        }
    }

    /**
     * Encontra o nível do chão em uma determinada coordenada X/Z
     */
    private int findGroundLevel(int x, int z) {
        // Procurar do topo até o fundo
        for (int y = 120; y > 0; y--) {
            int blockID = worldObjInstance.getBlockId(x, y, z);
            if (blockID != 0) { // Se não for ar
                return y + 1; // Retornar o bloco acima do sólido
            }
        }
        return -1; // Não encontrou chão
    }

    /**
     * Verifica se uma localização é segura para o jogador
     */
    private boolean isSafeLocation(int x, int y, int z) {
        // Verificar se há espaço suficiente (2 blocos de altura)
        if (worldObjInstance.isBlockOpaqueCube(x, y, z)) {
            return false; // Bloco sólido na posição dos pés
        }
        
        if (worldObjInstance.isBlockOpaqueCube(x, y + 1, z)) {
            return false; // Bloco sólido na posição da cabeça
        }
        
        // Verificar se há chão abaixo
        if (!worldObjInstance.isBlockOpaqueCube(x, y - 1, z)) {
            return false; // Sem chão abaixo
        }
        
        return true;
    }
}
