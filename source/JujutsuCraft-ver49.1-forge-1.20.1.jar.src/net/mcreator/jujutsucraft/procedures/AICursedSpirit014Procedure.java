package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit014Procedure {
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
    //   18: dconst_0
    //   19: dstore #15
    //   21: dconst_0
    //   22: dstore #17
    //   24: aload #7
    //   26: invokevirtual m_6084_ : ()Z
    //   29: ifeq -> 743
    //   32: invokestatic random : ()D
    //   35: ldc2_w 0.1
    //   38: aload #7
    //   40: invokevirtual m_20206_ : ()F
    //   43: f2d
    //   44: dmul
    //   45: dcmpg
    //   46: ifge -> 118
    //   49: aload_0
    //   50: instanceof net/minecraft/server/level/ServerLevel
    //   53: ifeq -> 118
    //   56: aload_0
    //   57: checkcast net/minecraft/server/level/ServerLevel
    //   60: astore #19
    //   62: aload #19
    //   64: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BROKEN_GLASS_SMALL : Lnet/minecraftforge/registries/RegistryObject;
    //   67: invokevirtual get : ()Ljava/lang/Object;
    //   70: checkcast net/minecraft/core/particles/SimpleParticleType
    //   73: dload_1
    //   74: dload_3
    //   75: aload #7
    //   77: invokevirtual m_20206_ : ()F
    //   80: f2d
    //   81: ldc2_w 0.5
    //   84: dmul
    //   85: dadd
    //   86: dload #5
    //   88: iconst_1
    //   89: aload #7
    //   91: invokevirtual m_20205_ : ()F
    //   94: fconst_1
    //   95: fmul
    //   96: f2d
    //   97: aload #7
    //   99: invokevirtual m_20206_ : ()F
    //   102: fconst_1
    //   103: fmul
    //   104: f2d
    //   105: aload #7
    //   107: invokevirtual m_20205_ : ()F
    //   110: fconst_1
    //   111: fmul
    //   112: f2d
    //   113: dconst_0
    //   114: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   117: pop
    //   118: aload #7
    //   120: instanceof net/minecraft/world/entity/LivingEntity
    //   123: ifeq -> 172
    //   126: aload #7
    //   128: checkcast net/minecraft/world/entity/LivingEntity
    //   131: astore #19
    //   133: aload #19
    //   135: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   138: invokevirtual m_5776_ : ()Z
    //   141: ifne -> 172
    //   144: aload #19
    //   146: new net/minecraft/world/effect/MobEffectInstance
    //   149: dup
    //   150: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   153: invokevirtual get : ()Ljava/lang/Object;
    //   156: checkcast net/minecraft/world/effect/MobEffect
    //   159: bipush #20
    //   161: bipush #20
    //   163: iconst_0
    //   164: iconst_0
    //   165: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   168: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   171: pop
    //   172: aload_0
    //   173: dload_1
    //   174: dload_3
    //   175: dload #5
    //   177: aload #7
    //   179: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   182: aload #7
    //   184: instanceof net/minecraft/world/entity/LivingEntity
    //   187: ifeq -> 208
    //   190: aload #7
    //   192: checkcast net/minecraft/world/entity/LivingEntity
    //   195: astore #19
    //   197: aload #19
    //   199: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   202: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   205: ifne -> 256
    //   208: aload #7
    //   210: instanceof net/minecraft/world/entity/LivingEntity
    //   213: ifeq -> 256
    //   216: aload #7
    //   218: checkcast net/minecraft/world/entity/LivingEntity
    //   221: astore #20
    //   223: aload #20
    //   225: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   228: invokevirtual m_5776_ : ()Z
    //   231: ifne -> 256
    //   234: aload #20
    //   236: new net/minecraft/world/effect/MobEffectInstance
    //   239: dup
    //   240: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   243: ldc 2147483647
    //   245: bipush #12
    //   247: iconst_0
    //   248: iconst_0
    //   249: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   252: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   255: pop
    //   256: aload #7
    //   258: instanceof net/minecraft/world/entity/LivingEntity
    //   261: ifeq -> 282
    //   264: aload #7
    //   266: checkcast net/minecraft/world/entity/LivingEntity
    //   269: astore #19
    //   271: aload #19
    //   273: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   276: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   279: ifne -> 329
    //   282: aload #7
    //   284: instanceof net/minecraft/world/entity/LivingEntity
    //   287: ifeq -> 329
    //   290: aload #7
    //   292: checkcast net/minecraft/world/entity/LivingEntity
    //   295: astore #20
    //   297: aload #20
    //   299: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   302: invokevirtual m_5776_ : ()Z
    //   305: ifne -> 329
    //   308: aload #20
    //   310: new net/minecraft/world/effect/MobEffectInstance
    //   313: dup
    //   314: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   317: ldc 2147483647
    //   319: iconst_3
    //   320: iconst_0
    //   321: iconst_0
    //   322: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   325: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   328: pop
    //   329: aload #7
    //   331: instanceof net/minecraft/world/entity/Mob
    //   334: ifeq -> 352
    //   337: aload #7
    //   339: checkcast net/minecraft/world/entity/Mob
    //   342: astore #19
    //   344: aload #19
    //   346: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   349: goto -> 353
    //   352: aconst_null
    //   353: instanceof net/minecraft/world/entity/LivingEntity
    //   356: ifeq -> 732
    //   359: aload #7
    //   361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   364: ldc 'cnt_x'
    //   366: aload #7
    //   368: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   371: ldc 'cnt_x'
    //   373: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   376: dconst_1
    //   377: dadd
    //   378: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   381: aload #7
    //   383: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   386: ldc 'cnt_x'
    //   388: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   391: ldc2_w 10.0
    //   394: dcmpl
    //   395: ifle -> 743
    //   398: aload #7
    //   400: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   403: ldc 'skill'
    //   405: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   408: dconst_0
    //   409: dcmpl
    //   410: ifne -> 743
    //   413: aload #7
    //   415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   418: ldc 'cnt_x'
    //   420: dconst_0
    //   421: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   424: aload #7
    //   426: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   429: aload #7
    //   431: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   434: dstore #9
    //   436: aload #7
    //   438: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   441: istore #8
    //   443: iload #8
    //   445: ifeq -> 526
    //   448: dload #9
    //   450: ldc2_w 32.0
    //   453: dcmpg
    //   454: ifge -> 526
    //   457: invokestatic random : ()D
    //   460: ldc2_w 0.7
    //   463: dcmpg
    //   464: ifge -> 493
    //   467: aload_0
    //   468: aload #7
    //   470: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   473: ldc2_w 6.0
    //   476: dcmpg
    //   477: ifge -> 493
    //   480: ldc2_w 2305.0
    //   483: dstore #13
    //   485: ldc2_w 75.0
    //   488: dstore #17
    //   490: goto -> 526
    //   493: invokestatic random : ()D
    //   496: ldc2_w 0.5
    //   499: dcmpg
    //   500: ifge -> 516
    //   503: ldc2_w 152.0
    //   506: dstore #13
    //   508: ldc2_w 50.0
    //   511: dstore #17
    //   513: goto -> 526
    //   516: ldc2_w 151.0
    //   519: dstore #13
    //   521: ldc2_w 75.0
    //   524: dstore #17
    //   526: dload #13
    //   528: dconst_0
    //   529: dcmpl
    //   530: ifle -> 723
    //   533: aload #7
    //   535: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   538: ldc 'skill'
    //   540: dload #13
    //   542: invokestatic round : (D)J
    //   545: l2d
    //   546: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   549: aload #7
    //   551: instanceof net/minecraft/world/entity/LivingEntity
    //   554: ifeq -> 602
    //   557: aload #7
    //   559: checkcast net/minecraft/world/entity/LivingEntity
    //   562: astore #20
    //   564: aload #20
    //   566: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   569: invokevirtual m_5776_ : ()Z
    //   572: ifne -> 602
    //   575: aload #20
    //   577: new net/minecraft/world/effect/MobEffectInstance
    //   580: dup
    //   581: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   584: invokevirtual get : ()Ljava/lang/Object;
    //   587: checkcast net/minecraft/world/effect/MobEffect
    //   590: ldc 2147483647
    //   592: iconst_0
    //   593: iconst_0
    //   594: iconst_0
    //   595: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   598: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   601: pop
    //   602: dload #11
    //   604: dconst_0
    //   605: dcmpl
    //   606: ifle -> 666
    //   609: aload #7
    //   611: instanceof net/minecraft/world/entity/LivingEntity
    //   614: ifeq -> 663
    //   617: aload #7
    //   619: checkcast net/minecraft/world/entity/LivingEntity
    //   622: astore #20
    //   624: aload #20
    //   626: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   629: invokevirtual m_5776_ : ()Z
    //   632: ifne -> 663
    //   635: aload #20
    //   637: new net/minecraft/world/effect/MobEffectInstance
    //   640: dup
    //   641: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   644: invokevirtual get : ()Ljava/lang/Object;
    //   647: checkcast net/minecraft/world/effect/MobEffect
    //   650: dload #17
    //   652: d2i
    //   653: iconst_0
    //   654: iconst_0
    //   655: iconst_0
    //   656: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   659: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   662: pop
    //   663: goto -> 743
    //   666: aload #7
    //   668: instanceof net/minecraft/world/entity/LivingEntity
    //   671: ifeq -> 720
    //   674: aload #7
    //   676: checkcast net/minecraft/world/entity/LivingEntity
    //   679: astore #20
    //   681: aload #20
    //   683: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   686: invokevirtual m_5776_ : ()Z
    //   689: ifne -> 720
    //   692: aload #20
    //   694: new net/minecraft/world/effect/MobEffectInstance
    //   697: dup
    //   698: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   701: invokevirtual get : ()Ljava/lang/Object;
    //   704: checkcast net/minecraft/world/effect/MobEffect
    //   707: dload #17
    //   709: d2i
    //   710: iconst_0
    //   711: iconst_0
    //   712: iconst_0
    //   713: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   716: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   719: pop
    //   720: goto -> 743
    //   723: aload_0
    //   724: aload #7
    //   726: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   729: goto -> 743
    //   732: aload #7
    //   734: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   737: ldc 'cnt_x'
    //   739: dconst_0
    //   740: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   743: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 5
    //   #19	-> 6
    //   #20	-> 9
    //   #21	-> 12
    //   #22	-> 15
    //   #23	-> 18
    //   #24	-> 21
    //   #25	-> 24
    //   #26	-> 32
    //   #27	-> 49
    //   #28	-> 62
    //   #29	-> 107
    //   #28	-> 114
    //   #31	-> 118
    //   #32	-> 144
    //   #33	-> 172
    //   #34	-> 182
    //   #35	-> 208
    //   #36	-> 234
    //   #38	-> 256
    //   #39	-> 282
    //   #40	-> 308
    //   #42	-> 329
    //   #43	-> 359
    //   #44	-> 381
    //   #45	-> 413
    //   #46	-> 424
    //   #47	-> 429
    //   #48	-> 436
    //   #49	-> 443
    //   #50	-> 448
    //   #51	-> 457
    //   #52	-> 480
    //   #53	-> 485
    //   #54	-> 493
    //   #55	-> 503
    //   #56	-> 508
    //   #58	-> 516
    //   #59	-> 521
    //   #63	-> 526
    //   #64	-> 533
    //   #65	-> 549
    //   #66	-> 575
    //   #67	-> 602
    //   #68	-> 609
    //   #69	-> 635
    //   #71	-> 666
    //   #72	-> 692
    //   #75	-> 723
    //   #79	-> 732
    //   #82	-> 743
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   62	56	19	_level	Lnet/minecraft/server/level/ServerLevel;
    //   133	39	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   197	11	19	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   223	33	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   271	11	19	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   297	32	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   344	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   564	38	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   624	39	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   681	39	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	744	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	744	1	x	D
    //   0	744	3	y	D
    //   0	744	5	z	D
    //   0	744	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	735	8	logicStart	Z
    //   12	732	9	distance	D
    //   15	729	11	level	D
    //   18	726	13	rnd	D
    //   21	723	15	lv	D
    //   24	720	17	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit014Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */