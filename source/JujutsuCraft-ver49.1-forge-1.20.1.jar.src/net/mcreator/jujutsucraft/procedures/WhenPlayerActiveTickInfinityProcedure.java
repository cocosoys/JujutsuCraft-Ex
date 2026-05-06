package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class WhenPlayerActiveTickInfinityProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_1
    //   7: dconst_0
    //   8: dstore_3
    //   9: aload_0
    //   10: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   13: ldc 'infinity'
    //   15: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   18: ifeq -> 447
    //   21: aload_0
    //   22: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   25: ifeq -> 447
    //   28: aload_0
    //   29: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   32: ifeq -> 447
    //   35: aload_0
    //   36: instanceof net/minecraft/world/entity/LivingEntity
    //   39: ifeq -> 65
    //   42: aload_0
    //   43: checkcast net/minecraft/world/entity/LivingEntity
    //   46: astore #5
    //   48: aload #5
    //   50: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   53: invokevirtual get : ()Ljava/lang/Object;
    //   56: checkcast net/minecraft/world/effect/MobEffect
    //   59: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   62: ifne -> 447
    //   65: aload_0
    //   66: instanceof net/minecraft/world/entity/LivingEntity
    //   69: ifeq -> 115
    //   72: aload_0
    //   73: checkcast net/minecraft/world/entity/LivingEntity
    //   76: astore #6
    //   78: aload #6
    //   80: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   83: invokevirtual get : ()Ljava/lang/Object;
    //   86: checkcast net/minecraft/world/effect/MobEffect
    //   89: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   92: ifeq -> 115
    //   95: aload #6
    //   97: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   100: invokevirtual get : ()Ljava/lang/Object;
    //   103: checkcast net/minecraft/world/effect/MobEffect
    //   106: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   109: invokevirtual m_19564_ : ()I
    //   112: goto -> 116
    //   115: iconst_0
    //   116: ifgt -> 447
    //   119: dconst_0
    //   120: dstore_1
    //   121: ldc2_w -1.0
    //   124: dstore_3
    //   125: aload_0
    //   126: instanceof net/minecraft/world/entity/LivingEntity
    //   129: ifeq -> 192
    //   132: aload_0
    //   133: checkcast net/minecraft/world/entity/LivingEntity
    //   136: astore #7
    //   138: aload #7
    //   140: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   143: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   146: ifeq -> 192
    //   149: aload_0
    //   150: instanceof net/minecraft/world/entity/LivingEntity
    //   153: ifeq -> 187
    //   156: aload_0
    //   157: checkcast net/minecraft/world/entity/LivingEntity
    //   160: astore #8
    //   162: aload #8
    //   164: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   167: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   170: ifeq -> 187
    //   173: aload #8
    //   175: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   178: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   181: invokevirtual m_19564_ : ()I
    //   184: goto -> 188
    //   187: iconst_0
    //   188: iconst_1
    //   189: iadd
    //   190: i2d
    //   191: dstore_1
    //   192: aload_0
    //   193: instanceof net/minecraft/world/entity/LivingEntity
    //   196: ifeq -> 277
    //   199: aload_0
    //   200: checkcast net/minecraft/world/entity/LivingEntity
    //   203: astore #7
    //   205: aload #7
    //   207: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   210: invokevirtual get : ()Ljava/lang/Object;
    //   213: checkcast net/minecraft/world/effect/MobEffect
    //   216: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   219: ifeq -> 277
    //   222: aload_0
    //   223: instanceof net/minecraft/world/entity/LivingEntity
    //   226: ifeq -> 272
    //   229: aload_0
    //   230: checkcast net/minecraft/world/entity/LivingEntity
    //   233: astore #8
    //   235: aload #8
    //   237: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   240: invokevirtual get : ()Ljava/lang/Object;
    //   243: checkcast net/minecraft/world/effect/MobEffect
    //   246: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   249: ifeq -> 272
    //   252: aload #8
    //   254: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   257: invokevirtual get : ()Ljava/lang/Object;
    //   260: checkcast net/minecraft/world/effect/MobEffect
    //   263: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   266: invokevirtual m_19564_ : ()I
    //   269: goto -> 273
    //   272: iconst_0
    //   273: iconst_0
    //   274: iadd
    //   275: i2d
    //   276: dstore_3
    //   277: aload_0
    //   278: instanceof net/minecraft/world/entity/LivingEntity
    //   281: ifeq -> 327
    //   284: aload_0
    //   285: checkcast net/minecraft/world/entity/LivingEntity
    //   288: astore #7
    //   290: aload #7
    //   292: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   295: invokevirtual get : ()Ljava/lang/Object;
    //   298: checkcast net/minecraft/world/effect/MobEffect
    //   301: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   304: ifeq -> 327
    //   307: aload #7
    //   309: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   312: invokevirtual get : ()Ljava/lang/Object;
    //   315: checkcast net/minecraft/world/effect/MobEffect
    //   318: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   321: invokevirtual m_19557_ : ()I
    //   324: goto -> 328
    //   327: iconst_0
    //   328: bipush #15
    //   330: if_icmpge -> 447
    //   333: dload_3
    //   334: dload_1
    //   335: dcmpg
    //   336: ifge -> 397
    //   339: aload_0
    //   340: instanceof net/minecraft/world/entity/LivingEntity
    //   343: ifeq -> 394
    //   346: aload_0
    //   347: checkcast net/minecraft/world/entity/LivingEntity
    //   350: astore #8
    //   352: aload #8
    //   354: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   357: invokevirtual m_5776_ : ()Z
    //   360: ifne -> 394
    //   363: aload #8
    //   365: new net/minecraft/world/effect/MobEffectInstance
    //   368: dup
    //   369: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   372: invokevirtual get : ()Ljava/lang/Object;
    //   375: checkcast net/minecraft/world/effect/MobEffect
    //   378: bipush #18
    //   380: dload_3
    //   381: dconst_1
    //   382: dadd
    //   383: invokestatic round : (D)J
    //   386: l2i
    //   387: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   390: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   393: pop
    //   394: goto -> 447
    //   397: aload_0
    //   398: instanceof net/minecraft/world/entity/LivingEntity
    //   401: ifeq -> 447
    //   404: aload_0
    //   405: checkcast net/minecraft/world/entity/LivingEntity
    //   408: astore #8
    //   410: aload #8
    //   412: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   415: invokevirtual m_5776_ : ()Z
    //   418: ifne -> 447
    //   421: aload #8
    //   423: new net/minecraft/world/effect/MobEffectInstance
    //   426: dup
    //   427: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   430: invokevirtual get : ()Ljava/lang/Object;
    //   433: checkcast net/minecraft/world/effect/MobEffect
    //   436: bipush #18
    //   438: dload_3
    //   439: d2i
    //   440: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   443: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   446: pop
    //   447: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 4
    //   #14	-> 5
    //   #15	-> 7
    //   #16	-> 9
    //   #17	-> 21
    //   #18	-> 65
    //   #19	-> 119
    //   #20	-> 121
    //   #21	-> 125
    //   #22	-> 149
    //   #24	-> 192
    //   #25	-> 222
    //   #27	-> 277
    //   #28	-> 333
    //   #29	-> 339
    //   #30	-> 363
    //   #32	-> 397
    //   #33	-> 421
    //   #38	-> 447
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   48	17	5	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   78	37	6	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   162	25	8	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   138	54	7	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   235	37	8	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   205	72	7	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   290	37	7	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   352	42	8	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   410	37	8	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	448	0	entity	Lnet/minecraft/world/entity/Entity;
    //   7	441	1	strength	D
    //   9	439	3	infinity_level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenPlayerActiveTickInfinityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */