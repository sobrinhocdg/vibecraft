# ============================================
# CHECKLIST DE BUILD - DUNGEON INFINITA 1.5.2
# ============================================
# Use este checklist antes de distribuir seu mod!
# ============================================

## 📋 PRÉ-BUILD

### Ambiente MCP
- [ ] MCP configurado na versão correta para 1.5.2
- [ ] Pasta `src/minecraft/com/dungeoninfinita/` contém todas as classes Java
- [ ] Pasta `src/minecraft/mods/dungeoninfinita/textures/` existe com subpastas:
  - [ ] items/
  - [ ] blocks/
  - [ ] entity/ (ou mobs/)
  - [ ] armor/
- [ ] Arquivo `mcmod.info` na raiz do MCP
- [ ] Scripts `recompile.bat/sh` e `reobf.bat/sh` presentes

### Texturas (16x16 ou 32x32)
- [ ] dungeon_sword.png em textures/items/
- [ ] dungeon_helmet.png em textures/items/
- [ ] dungeon_chestplate.png em textures/items/
- [ ] dungeon_leggings.png em textures/items/
- [ ] dungeon_boots.png em textures/items/
- [ ] boss_drop.png em textures/items/
- [ ] dungeon_stone.png em textures/blocks/ (se aplicável)
- [ ] dungeon_boss.png em textures/entity/
- [ ] dungeon_layer_1.png em textures/armor/
- [ ] dungeon_layer_2.png em textures/armor/

### Código
- [ ] Todas as classes compilam sem erros no Eclipse/IDE
- [ ] IDs de blocos e itens estão acima de 2000 (evita conflitos)
- [ ] Dimension ID configurado (padrão: 42)
- [ ] Entity registrada com ID único
- [ ] Imports usando `net.minecraft.src.*` (padrão 1.5.2)

---

## 🔨 PROCESSO DE BUILD

### Passo 1: Recompilar
```bash
# Execute na raiz do MCP
./recompile.sh        # Linux/Mac
recompile.bat         # Windows
```
- [ ] Compilação completou sem erros (warnings são OK)
- [ ] Mensagem "Compilation finished successfully" apareceu
- [ ] Classes .class geradas em `bin/minecraft/`

### Passo 2: Reofuscar
```bash
# Execute na raiz do MCP
./reobf.sh            # Linux/Mac
reobf.bat             # Windows
```
- [ ] Reofuscação completou sem erros
- [ ] Classes reofuscadas em `reobf/minecraft/com/dungeoninfinita/`
- [ ] Nomes das classes permanecem iguais (só métodos ofuscados)

### Passo 3: Estruturar para Empacotamento
```bash
mkdir DungeonInfinita-1.5.2-v1.0-build
cp -r reobf/minecraft/com DungeonInfinita-1.5.2-v1.0-build/
mkdir -p DungeonInfinita-1.5.2-v1.0-build/mods
cp -r src/minecraft/mods/dungeoninfinita DungeonInfinita-1.5.2-v1.0-build/mods/
cp mcmod.info DungeonInfinita-1.5.2-v1.0-build/
```
- [ ] Pasta `com/dungeoninfinita/` copiada (NÃO `minecraft/com/`)
- [ ] Pasta `mods/dungeoninfinita/textures/` copiada
- [ ] `mcmod.info` na raiz da pasta de build

---

## 📦 EMPACOTAMENTO

### Criar ZIP
```bash
# Linux/Mac
zip -r DungeonInfinita-1.5.2-v1.0.zip DungeonInfinita-1.5.2-v1.0-build/

# Windows (PowerShell)
Compress-Archive -Path "DungeonInfinita-1.5.2-v1.0-build\*" -DestinationPath "DungeonInfinita-1.5.2-v1.0.zip" -Force
```
- [ ] Arquivo .zip criado com sucesso
- [ ] Tamanho do arquivo é razoável (< 5MB sem texturas HD)

### Verificar Estrutura do ZIP
```bash
unzip -l DungeonInfinita-1.5.2-v1.0.zip
```

**ESTRUTURA ESPERADA:**
```
Archive:  DungeonInfinita-1.5.2-v1.0.zip
  Length      Date    Time    Name
---------  ---------- -----   ----
        0  2024-01-01 00:00   com/
        0  2024-01-01 00:00   com/dungeoninfinita/
        0  2024-01-01 00:00   com/dungeoninfinita/common/
     XXXX  2024-01-01 00:00   com/dungeoninfinita/common/DungeonInfinitaMod.class
     XXXX  2024-01-01 00:00   com/dungeoninfinita/common/ItemDungeonSword.class
     XXXX  2024-01-01 00:00   com/dungeoninfinita/common/ItemDungeonArmor.class
     XXXX  2024-01-01 00:00   com/dungeoninfinita/common/EntityDungeonBoss.class
        0  2024-01-01 00:00   com/dungeoninfinita/world/
     XXXX  2024-01-01 00:00   com/dungeoninfinita/world/WorldProviderDungeon.class
     XXXX  2024-01-01 00:00   com/dungeoninfinita/world/ChunkProviderDungeon.class
     XXXX  2024-01-01 00:00   com/dungeoninfinita/world/TeleporterDungeon.class
     XXXX  2024-01-01 00:00   com/dungeoninfinita/world/DungeonTeleportHandler.class
        0  2024-01-01 00:00   mods/
        0  2024-01-01 00:00   mods/dungeoninfinita/
        0  2024-01-01 00:00   mods/dungeoninfinita/textures/
        0  2024-01-01 00:00   mods/dungeoninfinita/textures/items/
     XXXX  2024-01-01 00:00   mods/dungeoninfinita/textures/items/dungeon_sword.png
     XXXX  2024-01-01 00:00   mods/dungeoninfinita/textures/items/dungeon_helmet.png
     ... (outras texturas)
        0  2024-01-01 00:00   mods/dungeoninfinita/textures/entity/
     XXXX  2024-01-01 00:00   mods/dungeoninfinita/textures/entity/dungeon_boss.png
        0  2024-01-01 00:00   mods/dungeoninfinita/textures/armor/
     XXXX  2024-01-01 00:00   mods/dungeoninfinita/textures/armor/dungeon_layer_1.png
     XXXX  2024-01-01 00:00   mods/dungeoninfinita/textures/armor/dungeon_layer_2.png
      XXXX  2024-01-01 00:00   mcmod.info
```

- [ ] Classes estão em `com/dungeoninfinita/...` (NÃO em `minecraft/com/...`)
- [ ] Texturas estão em `mods/dungeoninfinita/textures/...`
- [ ] `mcmod.info` está na RAIZ do ZIP (não dentro de nenhuma pasta)
- [ ] Não há pastas vazias desnecessárias

---

## ✅ TESTES

### Instalação Local
- [ ] Forge 1.5.2 instalado no cliente Minecraft
- [ ] ZIP copiado para `.minecraft/mods/`
- [ ] Minecraft iniciado sem crashes
- [ ] Mod aparece na lista de Mods no menu principal
- [ ] Versão exibida: "Dungeon Infinita v1.0.0"

### Teste de Jogo
- [ ] Novo mundo criado
- [ ] Jogador spawnou no Overworld
- [ ] Teleporte automático funcionou (dimensão 42)
- [ ] Dimensão gera corretamente (salas e corredores)
- [ ] Sem chunk corruption ou erros de geração
- [ ] Boss spawna em salas específicas
- [ ] Boss dropa item corretamente
- [ ] Items customizados têm texturas visíveis
- [ ] Armadura tem modelo 3D correto

### Testes Avançados
- [ ] Múltiplos chunks carregam sem sobreposição
- [ ] Corredores conectam salas corretamente
- [ ] Salas de tesouro geram baús com loot
- [ ] Spawners funcionam nas salas designadas
- [ ] Armadilhas ativam corretamente
- [ ] Performance aceitável (sem lag excessivo)
- [ ] Compatível com outros mods populares (se testado)

---

## 🚨 ERROS COMUNS E SOLUÇÕES

### ClassNotFoundException: com.dungeoninfinita...
**Problema:** Estrutura de pastas incorreta no ZIP  
**Solução:** Verifique se as classes estão em `com/dungeoninfinita/` e não `minecraft/com/dungeoninfinita/`

### Missing Texture: dungeoninfinita:textures/items/...
**Problema:** Texturas em local errado ou caminho incorreto  
**Solução:** Texturas devem estar em `mods/dungeoninfinita/textures/items/` dentro do ZIP

### Mod não aparece na lista de Mods
**Problema:** mcmod.info ausente ou mal formatado  
**Solução:** 
- Verifique se `mcmod.info` está na RAIZ do ZIP
- Valide o JSON em https://jsonlint.com/
- Certifique-se de que o array `[ {...} ]` está correto

### Crash ao entrar na dimensão
**Problema:** WorldProvider não registrado ou ID conflitante  
**Solução:**
- Verifique registro em `@Init` do mod
- Mude o dimension ID no código (tente 43, 44, etc.)
- Conflito com outro mod? Verifique IDs

### Chunk Corruption / Save Corrupt
**Problema GRAVE:** TileEntities colocadas no lugar errado  
**Solução:**
- NUNCA coloque TileEntities (baús, spawners) no `provideChunk()`
- Sempre use o método `populate()` para TileEntities e Entities
- Separe geração de blocos da geração de conteúdo

### Textura da Armadura Não Aparece
**Problema:** Caminho da textura de armor incorreto  
**Solução:**
- Verifique se `dungeon_layer_1.png` e `dungeon_layer_2.png` existem
- Caminho deve ser: `mods/dungeoninfinita/textures/armor/`
- No código da ItemArmor: `textureFile = "/mods/dungeoninfinita/textures/armor/dungeon_layer_1.png"`

### Boss Não Spawna
**Problema:** Entity não registrada ou ID inválido  
**Solução:**
- Verifique `EntityRegistry.registerGlobalEntityID()` no @PreInit
- Use um ID único (ex: 150, 151, 152...)
- Spawn só ocorre no método `populate()`, não no `provideChunk()`

---

## 📤 DISTRIBUIÇÃO

### Antes de Publicar
- [ ] Todos os testes passaram
- [ ] README.txt incluído no pacote ou separado
- [ ] Changelog documentado
- [ ] Licença definida (MIT, GPL, LGPL, etc.)
- [ ] Créditos atribuídos corretamente
- [ ] Screenshots tirados (opcional mas recomendado)

### Pacote de Distribuição
Crie um arquivo adicional `DungeonInfinita-1.5.2-v1.0-RELEASE.zip` contendo:
```
DungeonInfinita-1.5.2-v1.0-RELEASE.zip
├── DungeonInfinita-1.5.2-v1.0.zip (o mod em si)
├── README.txt (instruções de instalação)
├── CHANGELOG.txt (mudanças nesta versão)
└── LICENSE.txt (licença do mod)
```

### Onde Publicar
- [ ] Minecraft Forum (tópico na seção 1.5.2 Mods)
- [ ] CurseForge (se aceitar versões legacy)
- [ ] Planet Minecraft
- [ ] GitHub Releases
- [ ] Discord servers de modding

### Informações do Post/Tópico
Inclua:
- ✨ Descrição do mod
- 📋 Requisitos (Forge 7.8.1.738+, Minecraft 1.5.2)
- 📥 Link de download
- 📖 Instruções de instalação
- 🎮 Features principais
- 🖼️ Screenshots
- 🐛 Known issues
- 🔗 Links úteis (GitHub, Issues, etc.)

---

## 🎯 CHECKLIST RÁPIDO (TL;DR)

Antes de clicar em "Publicar":

- [ ] Build completou sem erros
- [ ] ZIP tem estrutura correta (`com/`, `mods/`, `mcmod.info`)
- [ ] Testado em cliente limpo
- [ ] Teleporte funciona
- [ ] Dimensão gera sem crashes
- [ ] Texturas aparecem
- [ ] Boss funciona
- [ ] README incluso
- [ ] License definida

**Se tudo estiver marcado: PUBLICAR! 🚀**

---

## 📞 SUPORTE

Se encontrar problemas não listados aqui:

1. **Verifique os logs** em `.minecraft/logs/client-log.txt` ou `latest.log`
2. **Procure por "ERROR"** ou "Exception" nos logs
3. **Google é seu amigo**: pesquise a mensagem de erro exata
4. **Fóruns**: Minecraft Forum, Reddit r/feedthebeast, Discord de modding
5. **GitHub Issues**: se tiver repositório, abra uma issue detalhada

---

**Boa sorte com seu mod! Que a dungeon infinita tenha muitos jogadores explorando! ⚔️🏰**

*Última atualização: 2024*
*Versão do guia: 1.0*
