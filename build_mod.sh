#!/bin/bash
# ============================================
# Script de Build para Dungeon Infinita 1.5.2
# ============================================
# Este script automatiza o processo de:
# 1. Recompilação do código MCP
# 2. Reofuscação (reobf) das classes
# 3. Empacotamento do mod em .zip
#
# REQUISITOS:
# - Estar na raiz da pasta MCP (mcp-9.0 ou similar para 1.5.2)
# - Ter o JDK 6 ou 7 instalado (Java 1.5.2 usa Java 6/7)
# - Ter as pastas src/, jars/, reobf/ presentes
# ============================================

echo "============================================"
echo "  BUILD SCRIPT - DUNGEON INFINITA 1.5.2"
echo "============================================"
echo ""

# Verifica se está na pasta correta
if [ ! -d "src" ] || [ ! -d "jars" ]; then
    echo "ERRO: Execute este script na raiz da pasta MCP!"
    echo "Deve conter as pastas 'src' e 'jars'."
    exit 1
fi

# Passo 1: Recompilação
echo "[1/3] Recompilando código MCP..."
echo "-------------------------------------------"
if [ -f "recompile.sh" ]; then
    ./recompile.sh
    if [ $? -ne 0 ]; then
        echo ""
        echo "❌ ERRO NA RECOMPILAÇÃO!"
        echo "Verifique os logs acima para erros de compilação."
        exit 1
    fi
else
    echo "❌ recompile.sh não encontrado!"
    exit 1
fi
echo "✅ Recompilação concluída com sucesso!"
echo ""

# Passo 2: Reofuscação
echo "[2/3] Reofuscando classes (MCP -> Notch Names)..."
echo "-------------------------------------------"
if [ -f "reobf.sh" ]; then
    ./reobf.sh
    if [ $? -ne 0 ]; then
        echo ""
        echo "❌ ERRO NA REOFUSCAÇÃO!"
        echo "Verifique os logs acima."
        exit 1
    fi
else
    echo "❌ reobf.sh não encontrado!"
    exit 1
fi
echo "✅ Reofuscação concluída!"
echo ""

# Passo 3: Empacotamento
echo "[3/3] Empacotando mod em .zip..."
echo "-------------------------------------------"

# Define nomes
MOD_NAME="DungeonInfinita-1.5.2-v1.0"
TEMP_DIR="/tmp/$MOD_NAME-build"
OUTPUT_ZIP="$MOD_NAME.zip"

# Limpa build anterior
rm -rf "$TEMP_DIR"
rm -f "$OUTPUT_ZIP"
mkdir -p "$TEMP_DIR"

# Copia classes reofuscadas
if [ -d "reobf/minecraft/com" ]; then
    cp -r reobf/minecraft/com "$TEMP_DIR/"
    echo "  ✓ Classes copiadas de reobf/minecraft/com/"
else
    echo "❌ Pasta reobf/minecraft/com não encontrada!"
    exit 1
fi

# Copia texturas e assets
if [ -d "src/minecraft/mods/dungeoninfinita" ]; then
    mkdir -p "$TEMP_DIR/mods"
    cp -r src/minecraft/mods/dungeoninfinita "$TEMP_DIR/mods/"
    echo "  ✓ Texturas copiadas de src/minecraft/mods/dungeoninfinita/"
else
    echo "⚠️  Pasta de texturas não encontrada, criando estrutura vazia..."
    mkdir -p "$TEMP_DIR/mods/dungeoninfinita/textures/items"
    mkdir -p "$TEMP_DIR/mods/dungeoninfinita/textures/blocks"
    mkdir -p "$TEMP_DIR/mods/dungeoninfinita/textures/models/armor"
    mkdir -p "$TEMP_DIR/mods/dungeoninfinita/textures/mobs"
fi

# Copia mcmod.info
if [ -f "mcmod.info" ]; then
    cp mcmod.info "$TEMP_DIR/"
    echo "  ✓ mcmod.info copiado"
else
    echo "❌ mcmod.info não encontrado na raiz do MCP!"
    exit 1
fi

# Cria o arquivo .zip
cd /tmp
zip -r "$OUTPUT_ZIP" "$MOD_NAME-build/" > /dev/null
mv "$OUTPUT_ZIP" -

# Volta ao diretório original
cd - > /dev/null

echo ""
echo "============================================"
echo "  ✅ BUILD CONCLUÍDO COM SUCESSO!"
echo "============================================"
echo ""
echo "Arquivo gerado: $OUTPUT_ZIP"
echo ""
echo "INSTALAÇÃO:"
echo "1. Mova $OUTPUT_ZIP para ~/.minecraft/mods/"
echo "2. Inicie o Minecraft 1.5.2 com Forge 7.8.1.738+"
echo "3. Crie um novo mundo e seja teleportado para a Dungeon!"
echo ""
echo "ESTRUTURA DO ZIP:"
echo "  com/                    <- Classes reofuscadas"
echo "  mods/dungeoninfinita/   <- Texturas e assets"
echo "  mcmod.info              <- Metadados do mod"
echo ""
