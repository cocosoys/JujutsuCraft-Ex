package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class LogicStartPassiveProcedure {
  public static boolean execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 6
    //   4: iconst_0
    //   5: ireturn
    //   6: aload_0
    //   7: instanceof net/minecraft/world/entity/LivingEntity
    //   10: ifeq -> 53
    //   13: aload_0
    //   14: checkcast net/minecraft/world/entity/LivingEntity
    //   17: astore_1
    //   18: aload_1
    //   19: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   22: invokevirtual get : ()Ljava/lang/Object;
    //   25: checkcast net/minecraft/world/effect/MobEffect
    //   28: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   31: ifeq -> 53
    //   34: aload_1
    //   35: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   38: invokevirtual get : ()Ljava/lang/Object;
    //   41: checkcast net/minecraft/world/effect/MobEffect
    //   44: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   47: invokevirtual m_19564_ : ()I
    //   50: goto -> 54
    //   53: iconst_0
    //   54: ifgt -> 143
    //   57: aload_0
    //   58: instanceof net/minecraft/world/entity/LivingEntity
    //   61: ifeq -> 85
    //   64: aload_0
    //   65: checkcast net/minecraft/world/entity/LivingEntity
    //   68: astore_2
    //   69: aload_2
    //   70: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   73: invokevirtual get : ()Ljava/lang/Object;
    //   76: checkcast net/minecraft/world/effect/MobEffect
    //   79: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   82: ifne -> 143
    //   85: aload_0
    //   86: instanceof net/minecraft/world/entity/LivingEntity
    //   89: ifeq -> 113
    //   92: aload_0
    //   93: checkcast net/minecraft/world/entity/LivingEntity
    //   96: astore_3
    //   97: aload_3
    //   98: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
    //   101: invokevirtual get : ()Ljava/lang/Object;
    //   104: checkcast net/minecraft/world/effect/MobEffect
    //   107: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   110: ifne -> 143
    //   113: aload_0
    //   114: instanceof net/minecraft/world/entity/LivingEntity
    //   117: ifeq -> 145
    //   120: aload_0
    //   121: checkcast net/minecraft/world/entity/LivingEntity
    //   124: astore #4
    //   126: aload #4
    //   128: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   131: invokevirtual get : ()Ljava/lang/Object;
    //   134: checkcast net/minecraft/world/effect/MobEffect
    //   137: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   140: ifeq -> 145
    //   143: iconst_0
    //   144: ireturn
    //   145: iconst_1
    //   146: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #10	-> 0
    //   #11	-> 4
    //   #12	-> 6
    //   #13	-> 64
    //   #14	-> 92
    //   #15	-> 143
    //   #17	-> 145
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   18	35	1	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   69	16	2	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   97	16	3	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   126	17	4	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   0	147	0	entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicStartPassiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */