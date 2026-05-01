# Dungeon Infinita Mod - Minecraft 1.5.2

## Visão Geral
Mod de "Dungeon Infinita" para Minecraft Forge 1.5.2 que cria uma dimensão procedural composta inteiramente por salas e corredores infinitos.

## Estrutura do Projeto

### Classes Principais

#### 1. Dimensão Customizada e Teleporte
- **`DungeonInfinita.java`**: Classe principal do mod com anotações @Mod, @PreInit, @Init
- **`WorldProviderDungeon.java`**: WorldProvider customizado para a dimensão de dungeon (ID 42)
- **`ChunkProviderDungeon.java`**: Geração procedural usando algoritmo Random Walk
- **`TeleporterDungeon.java`**: Teleporter customizado que não gera portais de obsidiana
- **`DungeonTeleportHandler.java`**: Handler para teleportar jogador ao spawnar pela primeira vez

#### 2. Geração Procedural
- **`ChunkProviderDungeon.java`**: Implementa IChunkGenerator
  - Algoritmo Random Walk para criar corredores
  - Geração de salas de tamanhos variados
  - Mundo composto por pedra e tijolos sem céu

#### 3. Conteúdo (Items e Mobs)
- **`ItemDungeonSword.java`**: Espada com atributos de dano customizados
- **`ItemDungeonArmor.java`**: Armadura completa (capacete, peitoral, calças, botas)
- **`ItemBossDrop.java`**: Item dropado pelo boss
- **`EntityDungeonBoss.java`**: Boss com vida extra e drop específico
- **`BlockDungeonStone.java`**: Bloco customizado de pedra da dungeon

#### 4. Proxies
- **`CommonProxy.java`**: Proxy para servidor
- **`ClientProxy.java`**: Proxy para cliente com registro de texturas

## Configuração Técnica

### IDs Customizáveis
```java
public static int dungeonDimensionID = 42;
public static int blockDungeonStoneID = 2000;
public static int itemDungeonSwordID = 20000;
public static int itemDungeonArmorID = 20001;
public static int itemBossDropID = 20002;
```

### Sistema de Texturas (1.5.2)
As texturas devem estar em:
```
/mods/dungeoninfinita/textures/items/
  - dungeonSword.png
  - dungeonHelmet.png
  - dungeonChestplate.png
  - dungeonLeggings.png
  - dungeonBoots.png
  - bossDrop.png

/mods/dungeoninfinita/textures/entity/
  - dungeonBoss.png

/mods/dungeoninfinita/textures/armor/
  - dungeonLayer1.png
  - dungeonLayer2.png
```

## Características da Dimensão

### Geração de Terreno
- **Sem céu**: Teto sólido de pedra
- **Piso sólido**: Base de pedra com camada de bloco customizado
- **Corredores**: Gerados via Random Walk algorithm
- **Salas**: Espaços maiores gerados aleatoriamente
- **Paredes**: Tijolos e pedra nas bordas

### Comportamento do Boss
- **Vida**: 200 HP (muito superior a mobs normais)
- **Dano**: 15 pontos por ataque
- **Imunidades**: Queda, afogamento, dano de parede
- **Regeneração**: 1 HP a cada segundo
- **Drop**: 100% de chance de dropar item especial

### Teleporte Automático
Ao entrar no mundo pela primeira vez:
1. Jogador spawna no Overworld (dimensão 0)
2. Evento detecta primeiro spawn
3. Jogador é teleportado para Dungeon Infinita
4. Posicionamento em coordenadas seguras sem portal

## Compatibilidade
- **Versão Minecraft**: 1.5.2
- **Forge**: Versão correspondente ao MCP da época
- **MCP**: Mod Coder Pack para 1.5.2
- **Java**: 6 ou 7 (compatível com época)

## Instalação
1. Compile o mod usando o MCP ou IDE compatível
2. Coloque o .jar gerado na pasta `mods` do Minecraft
3. Adicione as texturas na estrutura de pastas correta
4. Execute Minecraft com Forge 1.5.2 instalado

## Notas de Desenvolvimento

### Particularidades da Versão 1.5.2
- Uso de `net.minecraft.src.*` para imports
- Texturas registradas via `ModLoader.addName()`
- Anotações FML: `@Mod`, `@PreInit`, `@Init`
- Sistema de IDs numéricos para blocos e itens
- `EntityPlayerMP.travelToDimension()` para teleporte
- Sem sistema de assets moderno (ResourceLocation)

### API da Época
- `IChunkGenerator` em vez de `ChunkProvider`
- `WorldProvider` com métodos específicos da versão
- `EntityRegistry.registerGlobalEntityID()` para entidades
- `GameRegistry.registerBlock()` e `registerItem()`

## Expansões Futuras
- Adicionar spawners de mobs nas salas
- Implementar baús com loot
- Criar mais tipos de bosses
- Adicionar estruturas especiais (salas do tesouro, armadilhas)
- Configuração via arquivo .cfg
