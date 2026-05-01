package com.dungeoninfinita.entity;

import net.minecraft.src.*;
import com.dungeoninfinita.DungeonInfinita;

public class EntityDungeonBoss extends EntityMob {
    
    // Vida máxima do boss (muito maior que mobs normais)
    private static final float MAX_HEALTH = 200.0F;
    
    // Dano do ataque
    private static final int ATTACK_DAMAGE = 15;
    
    // Chance de drop do item especial
    private static final float DROP_CHANCE = 1.0F; // 100% de chance
    
    public EntityDungeonBoss(World par1World) {
        super(par1World);
        
        // Configurar textura do boss
        this.texture = "/dungeoninfinita/textures/entity/dungeonBoss.png";
        
        // Tamanho do boss (maior que o normal)
        this.yOffset = 2.5F;
        this.setSize(1.5F, 3.0F);
        
        // Definir vida máxima
        this.health = MAX_HEALTH;
        this.maxHealth = MAX_HEALTH;
        
        // Resistência a certos tipos de dano (opcional)
        this.isImmuneToFire = true;
    }
    
    @Override
    protected void entityInit() {
        super.entityInit();
        // Inicialização adicional se necessária
    }
    
    @Override
    protected String getLivingSound() {
        return "mob.zombie.say"; // Som de zumbi como exemplo
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.zombie.hurt";
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.zombie.death";
    }
    
    @Override
    public boolean attackEntityFrom(DamageSource par1DamageSource, int par2) {
        // Boss tem resistência a alguns tipos de dano
        if (par1DamageSource == DamageSource.fall || 
            par1DamageSource == DamageSource.drown ||
            par1DamageSource == DamageSource.inWall) {
            return false; // Imune a esses tipos de dano
        }
        
        return super.attackEntityFrom(par1DamageSource, par2);
    }
    
    @Override
    public boolean attackEntityAsMob(Entity par1Entity) {
        // Ataque customizado do boss
        int damage = ATTACK_DAMAGE;
        
        // Adicionar efeito de knockback
        par1Entity.addVelocity(
            -MathHelper.sin(this.rotationYaw * (float)Math.PI / 180.0F) * 0.5F,
            0.3F,
            MathHelper.cos(this.rotationYaw * (float)Math.PI / 180.0F) * 0.5F
        );
        
        return par1Entity.attackEntityFrom(DamageSource.causeMobDamage(this), damage);
    }
    
    @Override
    protected void dropFewItems(boolean par1, int par2) {
        // Drop garantido do item especial ao morrer
        if (this.rand.nextFloat() <= DROP_CHANCE) {
            this.dropItem(DungeonInfinita.itemBossDropID - 256, 1);
        }
        
        // Drops adicionais baseados no nível de saque (looting)
        int dropCount = this.rand.nextInt(3) + par2;
        if (dropCount > 0) {
            this.dropItem(Item.bone.shiftedIndex, dropCount);
        }
    }
    
    @Override
    protected Item getDropItem() {
        return Item.bone;
    }
    
    @Override
    protected boolean canDespawn() {
        return false; // Boss não desaparece
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        
        // Regeneração lenta do boss (opcional)
        if (this.health < this.maxHealth && this.ticksExisted % 20 == 0) {
            this.heal(1);
        }
    }
    
    @Override
    public boolean isAIEnabled() {
        return true;
    }
    
    @Override
    protected void updateAITasks() {
        super.updateAITasks();
        
        // IA customizada do boss pode ser adicionada aqui
        // Em 1.5.2, a IA era mais simples que nas versões modernas
    }
}
