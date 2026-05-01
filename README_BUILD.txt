# ============================================
# GUIA DE BUILD E EMPACOTAMENTO
# Dungeon Infinita 1.5.2
# ============================================

## VISÃO GERAL
Este documento descreve o processo completo para compilar, reofuscar e empacotar
o mod "Dungeon Infinita" para Minecraft 1.5.2 usando o MCP (Mod Coder Pack).

## PRÉ-REQUISITOS

1. **MCP Configurado**
   - MCP versão compatível com 1.5.2 (geralmente mcp-9.0)
   - Pasta MCP contendo: src/, jars/, reobf/, recompile.bat/sh, reobf.bat/sh
   
2. **Java Development Kit (JDK)**
   - JDK 6 ou JDK 7 (Minecraft 1.5.2 foi feito para Java 6/7)
   - Verifique: `java -version` no terminal

3. **Forge MDK**
   - Forge para 1.5.2 (versão 7.8.1.738 ou superior)
   - Já integrado ao seu ambiente MCP

4. **Ferramentas de Compactação**
   - Linux/Mac: comando `zip` instalado
   - Windows: PowerShell (já vem no Windows 7+)

## ESTRUTURA DE DIRETÓRIOS ESPERADA

```
mcp/
├── src/
│   └── minecraft/
│       ├── com/
│       │   └── dungeoninfinita/
│       │       ├── common/
│       │       │   ├── DungeonInfinitaMod.java
│       │       │   ├── ItemDungeonSword.java
│       │       │   ├── ItemDungeonArmor.java
│       │       │   └── EntityDungeonBoss.java
│       │       └── world/
│       │           ├── WorldProviderDungeon.java
│       │           ├── ChunkProviderDungeon.java
│       │           ├── TeleporterDungeon.java
│       │           └── DungeonTeleportHandler.java
│       └── mods/
│           └── dungeoninfinita/
│               └── textures/
│                   ├── items/
│                   │   ├── dungeon_sword.png
│                   │   ├── dungeon_armor_1.png
│                   │   ├── dungeon_armor_2.png
│                   │   └── boss_drop.png
│                   ├── blocks/
│                   │   └── dungeon_stone.png
│                   ├── models/armor/
│                   │   ├── dungeon_layer_1.png
│                   │   └── dungeon_layer_2.png
│                   └── mobs/
│                       └── boss.png
├── jars/
├── reobf/
├── recompile.bat / recompile.sh
├── reobf.bat / reobf.sh
├── mcmod.info
├── build_mod.bat / build_mod.sh
└── README_BUILD.txt (este arquivo)
```

## PASSO A PASSO DO BUILD

### Método Automático (Recomendado)

#### No Windows:
```cmd
cd C:\caminho\para\mcp
build_mod.bat
```

#### No Linux/Mac:
```bash
cd /caminho/para/mcp
chmod +x build_mod.sh
./build_mod.sh
```

O script fará automaticamente:
1. ✅ Recompilação do código (`recompile`)
2. ✅ Reofuscação das classes (`reobf`)
3. ✅ Cópia das classes reofuscadas
4. ✅ Cópia das texturas e assets
5. ✅ Inclusão do mcmod.info
6. ✅ Compactação em .zip

### Método Manual

Se preferir fazer manualmente ou se os scripts falharem:

#### Passo 1: Recompilar
```bash
# Windows
recompile.bat

# Linux/Mac
./recompile.sh
```

**O que acontece:** O MCP compila todo o código Java da pasta `src/minecraft` 
usando javac, gerando arquivos `.class` na pasta `bin/minecraft`.

**Verificação:** Procure por "Compilation finished successfully" nos logs.
Qualquer erro deve ser corrigido antes de prosseguir.

#### Passo 2: Reofuscar
```bash
# Windows
reobf.bat

# Linux/Mac
./reobf.sh
```

**O que acontece:** O script traduz os nomes amigáveis do MCP (ex: `Block.stone`, 
`WorldProvider`) para os nomes ofuscados originais do Minecraft (ex: `ab.c`, `yc`).

**Importante:** Apenas suas classes modificadas são reofuscadas. As classes do 
Minecraft permanecem inalteradas.

**Verificação:** Suas classes estarão em `reobf/minecraft/com/dungeoninfinita/`

#### Passo 3: Estruturar Pastas para Empacotamento

Crie uma pasta temporária:
```bash
mkdir DungeonInfinita-1.5.2-v1.0-build
```

Copie as classes reofuscadas:
```bash
cp -r reobf/minecraft/com DungeonInfinita-1.5.2-v1.0-build/
```

Copie as texturas:
```bash
mkdir -p DungeonInfinita-1.5.2-v1.0-build/mods
cp -r src/minecraft/mods/dungeoninfinita DungeonInfinita-1.5.2-v1.0-build/mods/
```

Copie o mcmod.info:
```bash
cp mcmod.info DungeonInfinita-1.5.2-v1.0-build/
```

#### Passo 4: Compactar

##### No Windows (PowerShell):
```powershell
Compress-Archive -Path "DungeonInfinita-1.5.2-v1.0-build\*" -DestinationPath "DungeonInfinita-1.5.2-v1.0.zip" -Force
```

##### No Linux/Mac:
```bash
zip -r DungeonInfinita-1.5.2-v1.0.zip DungeonInfinita-1.5.2-v1.0-build/
```

##### Alternativa Manual:
1. Selecione as pastas `com/`, `mods/` e o arquivo `mcmod.info`
2. Clique direito → Enviar para → Pasta compactada (Windows)
3. Ou use WinRAR/7-Zip para criar um .zip

## ESTRUTURA FINAL DO .ZIP

O arquivo `DungeonInfinita-1.5.2-v1.0.zip` deve conter:

```
DungeonInfinita-1.5.2-v1.0.zip
├── com/
│   └── dungeoninfinita/
│       ├── common/
│       │   ├── DungeonInfinitaMod.class
│       │   ├── ItemDungeonSword.class
│       │   ├── ItemDungeonArmor.class
│       │   └── EntityDungeonBoss.class
│       └── world/
│           ├── WorldProviderDungeon.class
│           ├── ChunkProviderDungeon.class
│           ├── TeleporterDungeon.class
│           └── DungeonTeleportHandler.class
├── mods/
│   └── dungeoninfinita/
│       └── textures/
│           ├── items/
│           ├── blocks/
│           ├── models/armor/
│           └── mobs/
└── mcmod.info
```

⚠️ **IMPORTANTE:** 
- As classes DEVEM estar em `com/dungeoninfinita/...` (não em `minecraft/com/...`)
- As texturas DEVEM estar em `mods/dungeoninfinita/textures/...`
- O `mcmod.info` deve estar na RAIZ do .zip

## INSTALAÇÃO E TESTE

1. **Instale o Forge 1.5.2**
   - Baixe o installer do Forge para 1.5.2 (versão 7.8.1.738+)
   - Execute e instale no cliente Minecraft

2. **Copie o Mod**
   ```bash
   # Windows
   copy DungeonInfinita-1.5.2-v1.0.zip %APPDATA%\.minecraft\mods\
   
   # Linux
   cp DungeonInfinita-1.5.2-v1.0.zip ~/.minecraft/mods/
   
   # Mac
   cp DungeonInfinita-1.5.2-v1.0.zip ~/Library/Application\ Support/minecraft/mods/
   ```

3. **Inicie o Jogo**
   - Abra o Minecraft Launcher
   - Selecione o perfil "Forge 1.5.2"
   - Inicie o jogo

4. **Verifique a Instalação**
   - No menu principal, clique em "Mods"
   - Deve aparecer "Dungeon Infinita v1.0.0" na lista

5. **Teste o Mod**
   - Crie um novo mundo
   - Ao spawnar no Overworld, você será teleportado automaticamente
   - Para a Dimensão da Dungeon (ID 42)
   - Explore as salas procedurais!

## SOLUÇÃO DE PROBLEMAS

### Erro: "ClassNotFoundException"
- **Causa:** Estrutura de pastas incorreta no .zip
- **Solução:** Verifique se as classes estão em `com/dungeoninfinita/` e não em `minecraft/com/`

### Erro: "Missing texture"
- **Causa:** Texturas em local errado ou nomes incorretos
- **Solução:** Texturas devem estar em `mods/dungeoninfinita/textures/` dentro do .zip

### Erro: "Mod loaded but not found in Mods menu"
- **Causa:** mcmod.info ausente ou mal formatado
- **Solução:** Verifique se o mcmod.info está na raiz do .zip e é JSON válido

### Erro de compilação: "cannot find symbol"
- **Causa:** Imports incorretos ou dependências faltando
- **Solução:** Na 1.5.2, use `net.minecraft.src.*` para imports padrão

### Jogo crasha ao entrar na dimensão
- **Causa:** DimensionProvider não registrado corretamente
- **Solução:** Verifique o registro no @Init do mod e o ID da dimensão

### Chunk corruption / World save corrupt
- **Causa:** TileEntities colocadas no provideChunk em vez de populate
- **Solução:** Nunca coloque baús, spawners ou entidades no provideChunk!

## DICAS DE DESENVOLVIMENTO

### Debugging
- Adicione `System.out.println()` para debug (aparece no console do MCP)
- Use `FMLLog.log()` para logs mais formais
- Ative verbose mode no Forge adicionando `-Dforge.logging.level=DEBUG` nas args da JVM

### Performance
- Evite loops infinitos no ChunkProvider
- Cache resultados de cálculos complexos
- Use seeds determinísticas para geração procedural

### Compatibilidade
- Teste em clientes limpos sem outros mods
- Verifique conflitos de ID de blocos e itens
- Use IDs acima de 2000 para evitar conflitos com mods populares

## DISTRIBUIÇÃO

Ao distribuir seu mod:

1. **Leia-me Inclua um README.txt** com:
   - Requisitos (Forge version)
   - Instruções de instalação
   - Changelog
   - Créditos

2. **Escolha uma Plataforma:**
   - Minecraft Forum (clássico para 1.5.2)
   - CurseForge (se aceitar versões antigas)
   - GitHub Releases
   - Planet Minecraft

3. **Versionamento:**
   - Use formato: `DungeonInfinita-MCVERSION-MODVERSION.zip`
   - Ex: `DungeonInfinita-1.5.2-v1.0.zip`

4. **Licenciamento:**
   - Escolha uma licença (MIT, GPL, LGPL, All Rights Reserved)
   - Inclua o texto da licença no pacote

## RECURSOS ADICIONAIS

- **Documentação Oficial do Forge (1.5.2):** https://files.minecraftforge.net/ (arquivos históricos)
- **MCP Mappings:** http://www.modcoderpack.com/
- **Tutorial Clássico:** http://www.minecraftforum.net/ (busque por 1.5.2 modding)
- **Exemplos de Código:** GitHub (busque por "minecraft 1.5.2 mod")

## CRÉDITOS

Desenvolvido por: [SeuNome]
Engine: Minecraft 1.5.2
Mod Loader: Forge 7.8.1.738+
Deobfuscation: MCP 9.0
Algoritmo: Random Walk customizado para geração procedural

---

**Boa sorte e happy modding!** 🎮⚔️🏰
