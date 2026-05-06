package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit05Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: aload #7
    //   20: invokevirtual m_6084_ : ()Z
    //   23: ifeq -> 727
    //   26: aload_0
    //   27: dload_1
    //   28: dload_3
    //   29: dload #5
    //   31: aload #7
    //   33: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   36: aload #7
    //   38: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade012Entity
    //   41: ifeq -> 131
    //   44: aload_0
    //   45: instanceof net/minecraft/server/level/ServerLevel
    //   48: ifeq -> 131
    //   51: aload_0
    //   52: checkcast net/minecraft/server/level/ServerLevel
    //   55: astore #15
    //   57: aload #15
    //   59: getstatic net/minecraft/core/particles/ParticleTypes.f_123746_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   62: aload #7
    //   64: invokevirtual m_20185_ : ()D
    //   67: aload #7
    //   69: invokevirtual m_20186_ : ()D
    //   72: aload #7
    //   74: invokevirtual m_20206_ : ()F
    //   77: f2d
    //   78: ldc2_w 0.5
    //   81: dmul
    //   82: dadd
    //   83: aload #7
    //   85: invokevirtual m_20189_ : ()D
    //   88: aload #7
    //   90: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   93: d2i
    //   94: aload #7
    //   96: invokevirtual m_20205_ : ()F
    //   99: f2d
    //   100: ldc2_w 0.25
    //   103: dmul
    //   104: aload #7
    //   106: invokevirtual m_20206_ : ()F
    //   109: f2d
    //   110: ldc2_w 0.25
    //   113: dmul
    //   114: aload #7
    //   116: invokevirtual m_20205_ : ()F
    //   119: f2d
    //   120: ldc2_w 0.25
    //   123: dmul
    //   124: ldc2_w 0.1
    //   127: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   130: pop
    //   131: aload #7
    //   133: instanceof net/minecraft/world/entity/LivingEntity
    //   136: ifeq -> 157
    //   139: aload #7
    //   141: checkcast net/minecraft/world/entity/LivingEntity
    //   144: astore #15
    //   146: aload #15
    //   148: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   151: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   154: ifne -> 218
    //   157: aload #7
    //   159: instanceof net/minecraft/world/entity/LivingEntity
    //   162: ifeq -> 218
    //   165: aload #7
    //   167: checkcast net/minecraft/world/entity/LivingEntity
    //   170: astore #16
    //   172: aload #16
    //   174: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   177: invokevirtual m_5776_ : ()Z
    //   180: ifne -> 218
    //   183: aload #16
    //   185: new net/minecraft/world/effect/MobEffectInstance
    //   188: dup
    //   189: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   192: ldc 2147483647
    //   194: aload #7
    //   196: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade012Entity
    //   199: ifeq -> 207
    //   202: bipush #13
    //   204: goto -> 209
    //   207: bipush #12
    //   209: iconst_0
    //   210: iconst_0
    //   211: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   214: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   217: pop
    //   218: aload #7
    //   220: instanceof net/minecraft/world/entity/LivingEntity
    //   223: ifeq -> 244
    //   226: aload #7
    //   228: checkcast net/minecraft/world/entity/LivingEntity
    //   231: astore #15
    //   233: aload #15
    //   235: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   238: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   241: ifne -> 291
    //   244: aload #7
    //   246: instanceof net/minecraft/world/entity/LivingEntity
    //   249: ifeq -> 291
    //   252: aload #7
    //   254: checkcast net/minecraft/world/entity/LivingEntity
    //   257: astore #16
    //   259: aload #16
    //   261: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   264: invokevirtual m_5776_ : ()Z
    //   267: ifne -> 291
    //   270: aload #16
    //   272: new net/minecraft/world/effect/MobEffectInstance
    //   275: dup
    //   276: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   279: ldc 2147483647
    //   281: iconst_3
    //   282: iconst_0
    //   283: iconst_0
    //   284: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   287: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   290: pop
    //   291: aload #7
    //   293: instanceof net/minecraft/world/entity/Mob
    //   296: ifeq -> 314
    //   299: aload #7
    //   301: checkcast net/minecraft/world/entity/Mob
    //   304: astore #15
    //   306: aload #15
    //   308: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   311: goto -> 315
    //   314: aconst_null
    //   315: instanceof net/minecraft/world/entity/LivingEntity
    //   318: ifeq -> 716
    //   321: aload #7
    //   323: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   326: ldc 'cnt_x'
    //   328: aload #7
    //   330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   333: ldc 'cnt_x'
    //   335: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   338: dconst_1
    //   339: dadd
    //   340: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   343: aload #7
    //   345: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   348: ldc 'cnt_x'
    //   350: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   353: ldc2_w 10.0
    //   356: dcmpl
    //   357: ifle -> 727
    //   360: aload #7
    //   362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   365: ldc 'skill'
    //   367: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   370: dconst_0
    //   371: dcmpl
    //   372: ifne -> 727
    //   375: aload #7
    //   377: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   380: ldc 'cnt_x'
    //   382: dconst_0
    //   383: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   386: aload #7
    //   388: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   391: aload_0
    //   392: dload_1
    //   393: dload_3
    //   394: dload #5
    //   396: aload #7
    //   398: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   401: ifne -> 526
    //   404: aload #7
    //   406: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   409: ldc 'skill'
    //   411: ldc2_w 2520.0
    //   414: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   417: aload #7
    //   419: instanceof net/minecraft/world/entity/LivingEntity
    //   422: ifeq -> 470
    //   425: aload #7
    //   427: checkcast net/minecraft/world/entity/LivingEntity
    //   430: astore #17
    //   432: aload #17
    //   434: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   437: invokevirtual m_5776_ : ()Z
    //   440: ifne -> 470
    //   443: aload #17
    //   445: new net/minecraft/world/effect/MobEffectInstance
    //   448: dup
    //   449: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   452: invokevirtual get : ()Ljava/lang/Object;
    //   455: checkcast net/minecraft/world/effect/MobEffect
    //   458: bipush #20
    //   460: iconst_0
    //   461: iconst_0
    //   462: iconst_0
    //   463: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   466: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   469: pop
    //   470: aload #7
    //   472: instanceof net/minecraft/world/entity/LivingEntity
    //   475: ifeq -> 523
    //   478: aload #7
    //   480: checkcast net/minecraft/world/entity/LivingEntity
    //   483: astore #17
    //   485: aload #17
    //   487: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   490: invokevirtual m_5776_ : ()Z
    //   493: ifne -> 523
    //   496: aload #17
    //   498: new net/minecraft/world/effect/MobEffectInstance
    //   501: dup
    //   502: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   505: invokevirtual get : ()Ljava/lang/Object;
    //   508: checkcast net/minecraft/world/effect/MobEffect
    //   511: ldc 2147483647
    //   513: iconst_0
    //   514: iconst_0
    //   515: iconst_0
    //   516: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   519: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   522: pop
    //   523: goto -> 727
    //   526: aload #7
    //   528: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   531: ifeq -> 707
    //   534: aload #7
    //   536: instanceof net/minecraft/world/entity/LivingEntity
    //   539: ifeq -> 566
    //   542: aload #7
    //   544: checkcast net/minecraft/world/entity/LivingEntity
    //   547: astore #16
    //   549: aload #16
    //   551: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   554: invokevirtual get : ()Ljava/lang/Object;
    //   557: checkcast net/minecraft/world/effect/MobEffect
    //   560: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   563: ifne -> 707
    //   566: aload #7
    //   568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   571: ldc 'skill'
    //   573: aload #7
    //   575: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   578: ldc2_w 10.0
    //   581: dcmpg
    //   582: ifge -> 591
    //   585: sipush #2506
    //   588: goto -> 594
    //   591: sipush #2505
    //   594: i2d
    //   595: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   598: aload #7
    //   600: instanceof net/minecraft/world/entity/LivingEntity
    //   603: ifeq -> 651
    //   606: aload #7
    //   608: checkcast net/minecraft/world/entity/LivingEntity
    //   611: astore #17
    //   613: aload #17
    //   615: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   618: invokevirtual m_5776_ : ()Z
    //   621: ifne -> 651
    //   624: aload #17
    //   626: new net/minecraft/world/effect/MobEffectInstance
    //   629: dup
    //   630: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   633: invokevirtual get : ()Ljava/lang/Object;
    //   636: checkcast net/minecraft/world/effect/MobEffect
    //   639: bipush #50
    //   641: iconst_0
    //   642: iconst_0
    //   643: iconst_0
    //   644: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   647: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   650: pop
    //   651: aload #7
    //   653: instanceof net/minecraft/world/entity/LivingEntity
    //   656: ifeq -> 704
    //   659: aload #7
    //   661: checkcast net/minecraft/world/entity/LivingEntity
    //   664: astore #17
    //   666: aload #17
    //   668: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   671: invokevirtual m_5776_ : ()Z
    //   674: ifne -> 704
    //   677: aload #17
    //   679: new net/minecraft/world/effect/MobEffectInstance
    //   682: dup
    //   683: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   686: invokevirtual get : ()Ljava/lang/Object;
    //   689: checkcast net/minecraft/world/effect/MobEffect
    //   692: ldc 2147483647
    //   694: iconst_0
    //   695: iconst_0
    //   696: iconst_0
    //   697: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   700: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   703: pop
    //   704: goto -> 727
    //   707: aload_0
    //   708: aload #7
    //   710: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   713: goto -> 727
    //   716: aload #7
    //   718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   721: ldc 'cnt_x'
    //   723: dconst_0
    //   724: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   727: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 5
    //   #19	-> 6
    //   #20	-> 9
    //   #21	-> 12
    //   #22	-> 15
    //   #23	-> 18
    //   #24	-> 26
    //   #25	-> 36
    //   #26	-> 44
    //   #27	-> 57
    //   #28	-> 116
    //   #27	-> 127
    //   #30	-> 131
    //   #31	-> 157
    //   #32	-> 183
    //   #34	-> 218
    //   #35	-> 244
    //   #36	-> 270
    //   #38	-> 291
    //   #39	-> 321
    //   #40	-> 343
    //   #41	-> 375
    //   #42	-> 386
    //   #43	-> 391
    //   #44	-> 404
    //   #45	-> 417
    //   #46	-> 443
    //   #47	-> 470
    //   #48	-> 496
    //   #49	-> 526
    //   #50	-> 566
    //   #51	-> 598
    //   #52	-> 624
    //   #53	-> 651
    //   #54	-> 677
    //   #56	-> 707
    //   #60	-> 716
    //   #63	-> 727
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   57	74	15	_level	Lnet/minecraft/server/level/ServerLevel;
    //   146	11	15	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   172	46	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   233	11	15	_livEnt13	Lnet/minecraft/world/entity/LivingEntity;
    //   259	32	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   306	8	15	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   432	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   485	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   549	17	16	_livEnt25	Lnet/minecraft/world/entity/LivingEntity;
    //   613	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   666	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	728	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	728	1	x	D
    //   0	728	3	y	D
    //   0	728	5	z	D
    //   0	728	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	719	8	tamamo_no_mae	Z
    //   12	716	9	rnd	D
    //   15	713	11	tick	D
    //   18	710	13	lv	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit05Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */