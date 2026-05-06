package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIRainbowDragonProcedure {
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
    //   21: aconst_null
    //   22: astore #17
    //   24: aload #7
    //   26: invokevirtual m_6084_ : ()Z
    //   29: ifeq -> 807
    //   32: aload_0
    //   33: dload_1
    //   34: dload_3
    //   35: dload #5
    //   37: aload #7
    //   39: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   42: ldc2_w 9.0
    //   45: dstore #11
    //   47: aload #7
    //   49: instanceof net/minecraft/world/entity/LivingEntity
    //   52: ifeq -> 73
    //   55: aload #7
    //   57: checkcast net/minecraft/world/entity/LivingEntity
    //   60: astore #18
    //   62: aload #18
    //   64: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   67: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   70: ifne -> 122
    //   73: aload #7
    //   75: instanceof net/minecraft/world/entity/LivingEntity
    //   78: ifeq -> 122
    //   81: aload #7
    //   83: checkcast net/minecraft/world/entity/LivingEntity
    //   86: astore #19
    //   88: aload #19
    //   90: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   93: invokevirtual m_5776_ : ()Z
    //   96: ifne -> 122
    //   99: aload #19
    //   101: new net/minecraft/world/effect/MobEffectInstance
    //   104: dup
    //   105: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   108: ldc 2147483647
    //   110: dload #11
    //   112: d2i
    //   113: iconst_0
    //   114: iconst_0
    //   115: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   118: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   121: pop
    //   122: aload #7
    //   124: instanceof net/minecraft/world/entity/LivingEntity
    //   127: ifeq -> 148
    //   130: aload #7
    //   132: checkcast net/minecraft/world/entity/LivingEntity
    //   135: astore #18
    //   137: aload #18
    //   139: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   142: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   145: ifne -> 195
    //   148: aload #7
    //   150: instanceof net/minecraft/world/entity/LivingEntity
    //   153: ifeq -> 195
    //   156: aload #7
    //   158: checkcast net/minecraft/world/entity/LivingEntity
    //   161: astore #19
    //   163: aload #19
    //   165: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   168: invokevirtual m_5776_ : ()Z
    //   171: ifne -> 195
    //   174: aload #19
    //   176: new net/minecraft/world/effect/MobEffectInstance
    //   179: dup
    //   180: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   183: ldc 2147483647
    //   185: iconst_2
    //   186: iconst_0
    //   187: iconst_0
    //   188: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   191: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   194: pop
    //   195: aload #7
    //   197: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   200: ldc 'skill'
    //   202: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   205: dconst_1
    //   206: dcmpl
    //   207: ifne -> 385
    //   210: aload_0
    //   211: dload_1
    //   212: dload_3
    //   213: dload #5
    //   215: aload #7
    //   217: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   220: aload #7
    //   222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   225: ldc 'cnt_x'
    //   227: ldc2_w -100.0
    //   230: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   233: aload #7
    //   235: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   238: ldc 'skill'
    //   240: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   243: dconst_0
    //   244: dcmpl
    //   245: ifne -> 301
    //   248: aload #7
    //   250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   253: ldc 'continue'
    //   255: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   258: dconst_0
    //   259: dcmpl
    //   260: ifle -> 296
    //   263: aload #7
    //   265: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   268: ldc 'continue'
    //   270: aload #7
    //   272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   275: ldc 'continue'
    //   277: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   280: dconst_1
    //   281: dsub
    //   282: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   285: aload #7
    //   287: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   290: ldc 'skill'
    //   292: dconst_1
    //   293: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   296: aload #7
    //   298: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   301: aload_0
    //   302: instanceof net/minecraft/server/level/ServerLevel
    //   305: ifeq -> 382
    //   308: aload_0
    //   309: checkcast net/minecraft/server/level/ServerLevel
    //   312: astore #18
    //   314: aload #18
    //   316: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   319: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   322: new net/minecraft/commands/CommandSourceStack
    //   325: dup
    //   326: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   329: new net/minecraft/world/phys/Vec3
    //   332: dup
    //   333: dload_1
    //   334: dload_3
    //   335: aload #7
    //   337: invokevirtual m_20206_ : ()F
    //   340: f2d
    //   341: ldc2_w 0.5
    //   344: dmul
    //   345: dadd
    //   346: dload #5
    //   348: invokespecial <init> : (DDD)V
    //   351: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   354: aload #18
    //   356: iconst_4
    //   357: ldc ''
    //   359: ldc ''
    //   361: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   364: aload #18
    //   366: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   369: aconst_null
    //   370: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   373: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   376: ldc 'particle firework ~ ~ ~ 1 1 1 0 10 force'
    //   378: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   381: pop
    //   382: goto -> 807
    //   385: aload #7
    //   387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   390: ldc 'skill'
    //   392: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   395: ldc2_w 2.0
    //   398: dcmpl
    //   399: ifne -> 415
    //   402: aload_0
    //   403: dload_1
    //   404: dload_3
    //   405: dload #5
    //   407: aload #7
    //   409: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   412: goto -> 807
    //   415: aload #7
    //   417: invokevirtual m_20160_ : ()Z
    //   420: ifne -> 802
    //   423: aload #7
    //   425: instanceof net/minecraft/world/entity/Mob
    //   428: ifeq -> 446
    //   431: aload #7
    //   433: checkcast net/minecraft/world/entity/Mob
    //   436: astore #18
    //   438: aload #18
    //   440: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   443: goto -> 447
    //   446: aconst_null
    //   447: instanceof net/minecraft/world/entity/LivingEntity
    //   450: ifeq -> 670
    //   453: aload #7
    //   455: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   458: ldc 'cnt_x'
    //   460: aload #7
    //   462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   465: ldc 'cnt_x'
    //   467: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   470: dconst_1
    //   471: dadd
    //   472: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   475: aload #7
    //   477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   480: ldc 'cnt_x'
    //   482: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   485: ldc2_w 10.0
    //   488: dcmpl
    //   489: ifle -> 681
    //   492: aload #7
    //   494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   497: ldc 'skill'
    //   499: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   502: dconst_0
    //   503: dcmpl
    //   504: ifne -> 681
    //   507: aload #7
    //   509: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   512: invokestatic random : ()D
    //   515: ldc2_w 0.5
    //   518: dcmpg
    //   519: iflt -> 535
    //   522: aload_0
    //   523: aload #7
    //   525: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   528: ldc2_w 10.0
    //   531: dcmpl
    //   532: ifle -> 588
    //   535: aload #7
    //   537: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   540: ldc 'cnt_x'
    //   542: ldc2_w -50.0
    //   545: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   548: aload #7
    //   550: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   553: ldc 'skill'
    //   555: dconst_1
    //   556: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   559: aload #7
    //   561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   564: ldc 'continue'
    //   566: invokestatic random : ()D
    //   569: ldc2_w 0.75
    //   572: dcmpg
    //   573: ifge -> 580
    //   576: iconst_1
    //   577: goto -> 581
    //   580: iconst_0
    //   581: i2d
    //   582: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   585: goto -> 614
    //   588: aload #7
    //   590: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   593: ldc 'cnt_x'
    //   595: ldc2_w -30.0
    //   598: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   601: aload #7
    //   603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   606: ldc 'skill'
    //   608: ldc2_w 2.0
    //   611: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   614: aload #7
    //   616: instanceof net/minecraft/world/entity/LivingEntity
    //   619: ifeq -> 667
    //   622: aload #7
    //   624: checkcast net/minecraft/world/entity/LivingEntity
    //   627: astore #19
    //   629: aload #19
    //   631: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   634: invokevirtual m_5776_ : ()Z
    //   637: ifne -> 667
    //   640: aload #19
    //   642: new net/minecraft/world/effect/MobEffectInstance
    //   645: dup
    //   646: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   649: invokevirtual get : ()Ljava/lang/Object;
    //   652: checkcast net/minecraft/world/effect/MobEffect
    //   655: ldc 2147483647
    //   657: iconst_0
    //   658: iconst_0
    //   659: iconst_0
    //   660: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   663: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   666: pop
    //   667: goto -> 681
    //   670: aload #7
    //   672: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   675: ldc 'cnt_x'
    //   677: dconst_0
    //   678: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   681: aload #7
    //   683: invokevirtual m_20096_ : ()Z
    //   686: ifne -> 802
    //   689: aload #7
    //   691: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   694: invokevirtual m_7098_ : ()D
    //   697: ldc2_w -0.26
    //   700: dcmpg
    //   701: ifge -> 747
    //   704: aload #7
    //   706: new net/minecraft/world/phys/Vec3
    //   709: dup
    //   710: aload #7
    //   712: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   715: invokevirtual m_7096_ : ()D
    //   718: aload #7
    //   720: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   723: invokevirtual m_7098_ : ()D
    //   726: ldc2_w 0.025
    //   729: dadd
    //   730: aload #7
    //   732: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   735: invokevirtual m_7094_ : ()D
    //   738: invokespecial <init> : (DDD)V
    //   741: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   744: goto -> 802
    //   747: aload #7
    //   749: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   752: invokevirtual m_7098_ : ()D
    //   755: ldc2_w -0.24
    //   758: dcmpl
    //   759: ifle -> 802
    //   762: aload #7
    //   764: new net/minecraft/world/phys/Vec3
    //   767: dup
    //   768: aload #7
    //   770: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   773: invokevirtual m_7096_ : ()D
    //   776: aload #7
    //   778: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   781: invokevirtual m_7098_ : ()D
    //   784: ldc2_w 0.025
    //   787: dsub
    //   788: aload #7
    //   790: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   793: invokevirtual m_7094_ : ()D
    //   796: invokespecial <init> : (DDD)V
    //   799: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   802: aload #7
    //   804: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   807: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 5
    //   #22	-> 6
    //   #23	-> 9
    //   #24	-> 12
    //   #25	-> 15
    //   #26	-> 18
    //   #27	-> 21
    //   #28	-> 24
    //   #29	-> 32
    //   #30	-> 42
    //   #31	-> 47
    //   #32	-> 73
    //   #33	-> 99
    //   #35	-> 122
    //   #36	-> 148
    //   #37	-> 174
    //   #39	-> 195
    //   #40	-> 210
    //   #41	-> 220
    //   #42	-> 233
    //   #43	-> 248
    //   #44	-> 263
    //   #45	-> 285
    //   #47	-> 296
    //   #49	-> 301
    //   #50	-> 314
    //   #51	-> 337
    //   #50	-> 378
    //   #53	-> 385
    //   #54	-> 402
    //   #56	-> 415
    //   #57	-> 423
    //   #58	-> 453
    //   #59	-> 475
    //   #60	-> 507
    //   #61	-> 512
    //   #62	-> 535
    //   #63	-> 548
    //   #64	-> 559
    //   #66	-> 588
    //   #67	-> 601
    //   #69	-> 614
    //   #70	-> 640
    //   #73	-> 670
    //   #75	-> 681
    //   #76	-> 689
    //   #77	-> 704
    //   #78	-> 747
    //   #79	-> 762
    //   #83	-> 802
    //   #86	-> 807
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   62	11	18	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   88	34	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   137	11	18	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   163	32	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   314	68	18	_level	Lnet/minecraft/server/level/ServerLevel;
    //   438	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   629	38	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	808	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	808	1	x	D
    //   0	808	3	y	D
    //   0	808	5	z	D
    //   0	808	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	799	8	domain	Z
    //   12	796	9	rnd	D
    //   15	793	11	level_strength	D
    //   18	790	13	form	D
    //   21	787	15	tick	D
    //   24	784	17	entity_a	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIRainbowDragonProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */