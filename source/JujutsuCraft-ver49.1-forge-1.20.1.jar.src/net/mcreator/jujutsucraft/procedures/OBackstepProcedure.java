package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class OBackstepProcedure {
  public static String execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 7
    //   4: ldc ''
    //   6: areturn
    //   7: dconst_0
    //   8: dstore_1
    //   9: ldc ''
    //   11: astore_3
    //   12: ldc2_w 5.0
    //   15: dstore_1
    //   16: aload_0
    //   17: instanceof net/minecraft/world/entity/LivingEntity
    //   20: ifeq -> 107
    //   23: aload_0
    //   24: checkcast net/minecraft/world/entity/LivingEntity
    //   27: astore #4
    //   29: aload #4
    //   31: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   34: invokevirtual get : ()Ljava/lang/Object;
    //   37: checkcast net/minecraft/world/effect/MobEffect
    //   40: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   43: ifeq -> 107
    //   46: iconst_5
    //   47: aload_0
    //   48: instanceof net/minecraft/world/entity/LivingEntity
    //   51: ifeq -> 97
    //   54: aload_0
    //   55: checkcast net/minecraft/world/entity/LivingEntity
    //   58: astore #5
    //   60: aload #5
    //   62: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   65: invokevirtual get : ()Ljava/lang/Object;
    //   68: checkcast net/minecraft/world/effect/MobEffect
    //   71: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   74: ifeq -> 97
    //   77: aload #5
    //   79: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   82: invokevirtual get : ()Ljava/lang/Object;
    //   85: checkcast net/minecraft/world/effect/MobEffect
    //   88: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   91: invokevirtual m_19564_ : ()I
    //   94: goto -> 98
    //   97: iconst_0
    //   98: iconst_1
    //   99: iadd
    //   100: isub
    //   101: i2f
    //   102: invokestatic round : (F)I
    //   105: i2d
    //   106: dstore_1
    //   107: ldc '§l§b'
    //   109: astore_3
    //   110: iconst_0
    //   111: istore #4
    //   113: iload #4
    //   115: dload_1
    //   116: d2i
    //   117: if_icmpge -> 133
    //   120: aload_3
    //   121: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   126: astore_3
    //   127: iinc #4, 1
    //   130: goto -> 113
    //   133: aload_3
    //   134: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #10	-> 0
    //   #11	-> 4
    //   #12	-> 7
    //   #13	-> 9
    //   #14	-> 12
    //   #15	-> 16
    //   #17	-> 46
    //   #16	-> 102
    //   #19	-> 107
    //   #20	-> 110
    //   #21	-> 120
    //   #20	-> 127
    //   #23	-> 133
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   60	37	5	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   29	78	4	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   113	20	4	index0	I
    //   0	135	0	entity	Lnet/minecraft/world/entity/Entity;
    //   9	126	1	PASSIVE_POWERFIX	D
    //   12	123	3	STR1	Ljava/lang/String;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OBackstepProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */