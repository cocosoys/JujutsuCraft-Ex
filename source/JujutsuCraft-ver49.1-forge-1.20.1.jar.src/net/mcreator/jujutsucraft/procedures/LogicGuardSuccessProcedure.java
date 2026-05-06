package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class LogicGuardSuccessProcedure {
  public static boolean execute(Entity entity, Entity sourceentity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnull -> 8
    //   4: aload_1
    //   5: ifnonnull -> 10
    //   8: iconst_0
    //   9: ireturn
    //   10: iconst_0
    //   11: istore_2
    //   12: dconst_0
    //   13: dstore_3
    //   14: aload_0
    //   15: instanceof net/minecraft/world/entity/LivingEntity
    //   18: ifeq -> 44
    //   21: aload_0
    //   22: checkcast net/minecraft/world/entity/LivingEntity
    //   25: astore #5
    //   27: aload #5
    //   29: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   32: invokevirtual get : ()Ljava/lang/Object;
    //   35: checkcast net/minecraft/world/effect/MobEffect
    //   38: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   41: ifne -> 56
    //   44: aload_0
    //   45: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   48: ldc 'guard'
    //   50: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   53: ifeq -> 60
    //   56: iconst_1
    //   57: goto -> 61
    //   60: iconst_0
    //   61: istore_2
    //   62: aload_0
    //   63: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   66: ldc 'skill'
    //   68: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   71: dstore_3
    //   72: aload_0
    //   73: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   76: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   79: new net/minecraft/resources/ResourceLocation
    //   82: dup
    //   83: ldc 'forge:ranged_ammo'
    //   85: invokespecial <init> : (Ljava/lang/String;)V
    //   88: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   91: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   94: ifne -> 128
    //   97: aload_0
    //   98: aload_1
    //   99: if_acmpeq -> 128
    //   102: dload_3
    //   103: dconst_0
    //   104: dcmpl
    //   105: ifne -> 112
    //   108: iload_2
    //   109: ifeq -> 128
    //   112: aload_0
    //   113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   116: ldc 'Damage'
    //   118: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   121: dconst_0
    //   122: dcmpl
    //   123: ifle -> 128
    //   126: iconst_1
    //   127: ireturn
    //   128: iconst_0
    //   129: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #13	-> 0
    //   #14	-> 8
    //   #15	-> 10
    //   #16	-> 12
    //   #17	-> 14
    //   #18	-> 62
    //   #19	-> 72
    //   #20	-> 102
    //   #21	-> 126
    //   #24	-> 128
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   27	17	5	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   0	130	0	entity	Lnet/minecraft/world/entity/Entity;
    //   0	130	1	sourceentity	Lnet/minecraft/world/entity/Entity;
    //   12	118	2	guard	Z
    //   14	116	3	skill	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicGuardSuccessProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */