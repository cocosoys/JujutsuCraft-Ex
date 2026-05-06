package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class GuardSetDamageProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aload_0
    //   6: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   9: ldc 'Damage'
    //   11: bipush #9
    //   13: aload_0
    //   14: instanceof net/minecraft/world/entity/LivingEntity
    //   17: ifeq -> 60
    //   20: aload_0
    //   21: checkcast net/minecraft/world/entity/LivingEntity
    //   24: astore_1
    //   25: aload_1
    //   26: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   29: invokevirtual get : ()Ljava/lang/Object;
    //   32: checkcast net/minecraft/world/effect/MobEffect
    //   35: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   38: ifeq -> 60
    //   41: aload_1
    //   42: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   45: invokevirtual get : ()Ljava/lang/Object;
    //   48: checkcast net/minecraft/world/effect/MobEffect
    //   51: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   54: invokevirtual m_19564_ : ()I
    //   57: goto -> 61
    //   60: iconst_0
    //   61: bipush #6
    //   63: imul
    //   64: iadd
    //   65: i2d
    //   66: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   69: aload_0
    //   70: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   73: ldc 'attack'
    //   75: iconst_0
    //   76: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   79: aload_0
    //   80: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   83: ldc 'swing'
    //   85: iconst_1
    //   86: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   89: aload_0
    //   90: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   93: aload_0
    //   94: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   97: ldc 'guard'
    //   99: iconst_1
    //   100: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   103: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #10	-> 0
    //   #11	-> 4
    //   #12	-> 5
    //   #13	-> 69
    //   #14	-> 79
    //   #15	-> 89
    //   #16	-> 93
    //   #17	-> 103
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   25	35	1	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   0	104	0	entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GuardSetDamageProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */