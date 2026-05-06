package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class LogicCooldownMagicOnlyProcedure {
  public static boolean execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 6
    //   4: iconst_0
    //   5: ireturn
    //   6: aload_0
    //   7: instanceof net/minecraft/world/entity/LivingEntity
    //   10: ifeq -> 36
    //   13: aload_0
    //   14: checkcast net/minecraft/world/entity/LivingEntity
    //   17: astore #6
    //   19: aload #6
    //   21: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   24: invokevirtual get : ()Ljava/lang/Object;
    //   27: checkcast net/minecraft/world/effect/MobEffect
    //   30: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   33: ifne -> 204
    //   36: aload_0
    //   37: instanceof net/minecraft/world/entity/LivingEntity
    //   40: ifeq -> 66
    //   43: aload_0
    //   44: checkcast net/minecraft/world/entity/LivingEntity
    //   47: astore #5
    //   49: aload #5
    //   51: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   54: invokevirtual get : ()Ljava/lang/Object;
    //   57: checkcast net/minecraft/world/effect/MobEffect
    //   60: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   63: ifne -> 204
    //   66: aload_0
    //   67: instanceof net/minecraft/world/entity/LivingEntity
    //   70: ifeq -> 116
    //   73: aload_0
    //   74: checkcast net/minecraft/world/entity/LivingEntity
    //   77: astore #4
    //   79: aload #4
    //   81: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   84: invokevirtual get : ()Ljava/lang/Object;
    //   87: checkcast net/minecraft/world/effect/MobEffect
    //   90: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   93: ifeq -> 116
    //   96: aload #4
    //   98: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   101: invokevirtual get : ()Ljava/lang/Object;
    //   104: checkcast net/minecraft/world/effect/MobEffect
    //   107: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   110: invokevirtual m_19564_ : ()I
    //   113: goto -> 117
    //   116: iconst_0
    //   117: ifgt -> 204
    //   120: aload_0
    //   121: instanceof net/minecraft/world/entity/LivingEntity
    //   124: ifeq -> 148
    //   127: aload_0
    //   128: checkcast net/minecraft/world/entity/LivingEntity
    //   131: astore_3
    //   132: aload_3
    //   133: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
    //   136: invokevirtual get : ()Ljava/lang/Object;
    //   139: checkcast net/minecraft/world/effect/MobEffect
    //   142: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   145: ifne -> 204
    //   148: aload_0
    //   149: instanceof net/minecraft/world/entity/LivingEntity
    //   152: ifeq -> 176
    //   155: aload_0
    //   156: checkcast net/minecraft/world/entity/LivingEntity
    //   159: astore_2
    //   160: aload_2
    //   161: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   164: invokevirtual get : ()Ljava/lang/Object;
    //   167: checkcast net/minecraft/world/effect/MobEffect
    //   170: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   173: ifne -> 204
    //   176: aload_0
    //   177: instanceof net/minecraft/world/entity/LivingEntity
    //   180: ifeq -> 208
    //   183: aload_0
    //   184: checkcast net/minecraft/world/entity/LivingEntity
    //   187: astore_1
    //   188: aload_1
    //   189: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   192: invokevirtual get : ()Ljava/lang/Object;
    //   195: checkcast net/minecraft/world/effect/MobEffect
    //   198: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   201: ifeq -> 208
    //   204: iconst_1
    //   205: goto -> 209
    //   208: iconst_0
    //   209: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #10	-> 0
    //   #11	-> 4
    //   #15	-> 6
    //   #12	-> 13
    //   #13	-> 66
    //   #14	-> 127
    //   #15	-> 155
    //   #12	-> 209
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   19	17	6	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   49	17	5	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   79	37	4	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   132	16	3	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   160	16	2	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   188	16	1	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   0	210	0	entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicCooldownMagicOnlyProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */