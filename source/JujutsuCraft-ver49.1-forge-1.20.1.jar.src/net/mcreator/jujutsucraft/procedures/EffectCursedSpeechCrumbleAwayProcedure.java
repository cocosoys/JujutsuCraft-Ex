package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class EffectCursedSpeechCrumbleAwayProcedure {
  public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 8
    //   4: aload_2
    //   5: ifnonnull -> 9
    //   8: return
    //   9: dconst_0
    //   10: dstore_3
    //   11: dconst_0
    //   12: dstore #5
    //   14: dconst_0
    //   15: dstore #7
    //   17: dconst_0
    //   18: dstore #9
    //   20: dconst_0
    //   21: dstore #11
    //   23: dconst_0
    //   24: dstore #13
    //   26: dconst_0
    //   27: dstore #15
    //   29: aload_1
    //   30: aload_2
    //   31: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   34: aload_2
    //   35: invokevirtual m_20185_ : ()D
    //   38: dstore_3
    //   39: aload_2
    //   40: invokevirtual m_20186_ : ()D
    //   43: aload_2
    //   44: invokevirtual m_20206_ : ()F
    //   47: f2d
    //   48: ldc2_w 0.5
    //   51: dmul
    //   52: dadd
    //   53: dstore #5
    //   55: aload_2
    //   56: invokevirtual m_20189_ : ()D
    //   59: dstore #7
    //   61: aload_2
    //   62: instanceof net/minecraft/world/entity/LivingEntity
    //   65: ifeq -> 99
    //   68: aload_2
    //   69: checkcast net/minecraft/world/entity/LivingEntity
    //   72: astore #17
    //   74: aload #17
    //   76: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   79: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   82: ifeq -> 99
    //   85: aload #17
    //   87: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   90: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   93: invokevirtual m_19564_ : ()I
    //   96: goto -> 100
    //   99: iconst_0
    //   100: iconst_1
    //   101: iadd
    //   102: bipush #30
    //   104: invokestatic min : (II)I
    //   107: i2d
    //   108: ldc2_w 0.1
    //   111: dmul
    //   112: dstore #15
    //   114: aload_2
    //   115: invokevirtual m_20206_ : ()F
    //   118: fconst_1
    //   119: fadd
    //   120: f2d
    //   121: dload #15
    //   123: dconst_1
    //   124: invokestatic min : (DD)D
    //   127: dmul
    //   128: invokestatic round : (D)J
    //   131: l2d
    //   132: dstore #13
    //   134: aload_2
    //   135: instanceof net/minecraft/world/entity/LivingEntity
    //   138: ifeq -> 180
    //   141: aload_2
    //   142: checkcast net/minecraft/world/entity/LivingEntity
    //   145: astore #17
    //   147: aload #17
    //   149: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   152: invokevirtual m_5776_ : ()Z
    //   155: ifne -> 180
    //   158: aload #17
    //   160: new net/minecraft/world/effect/MobEffectInstance
    //   163: dup
    //   164: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   167: bipush #20
    //   169: bipush #10
    //   171: iconst_0
    //   172: iconst_0
    //   173: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   176: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   179: pop
    //   180: aload_2
    //   181: new net/minecraft/world/phys/Vec3
    //   184: dup
    //   185: dconst_0
    //   186: ldc2_w -2.0
    //   189: dconst_0
    //   190: invokespecial <init> : (DDD)V
    //   193: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   196: aload_2
    //   197: bipush #10
    //   199: aload_1
    //   200: instanceof net/minecraft/world/entity/LivingEntity
    //   203: ifeq -> 237
    //   206: aload_1
    //   207: checkcast net/minecraft/world/entity/LivingEntity
    //   210: astore #17
    //   212: aload #17
    //   214: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   217: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   220: ifeq -> 237
    //   223: aload #17
    //   225: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   228: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   231: invokevirtual m_19564_ : ()I
    //   234: goto -> 238
    //   237: iconst_0
    //   238: iconst_2
    //   239: imul
    //   240: iadd
    //   241: i2f
    //   242: putfield f_19789_ : F
    //   245: iconst_0
    //   246: istore #17
    //   248: iload #17
    //   250: dload #13
    //   252: d2i
    //   253: if_icmpge -> 471
    //   256: dload #5
    //   258: ldc2_w 0.5
    //   261: aload_2
    //   262: invokevirtual m_20205_ : ()F
    //   265: fconst_1
    //   266: fmul
    //   267: f2d
    //   268: dadd
    //   269: dload #15
    //   271: dmul
    //   272: dsub
    //   273: dstore #5
    //   275: aload_1
    //   276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   279: ldc 'BlockRange'
    //   281: fconst_1
    //   282: aload_2
    //   283: invokevirtual m_20205_ : ()F
    //   286: fconst_2
    //   287: fmul
    //   288: fadd
    //   289: f2d
    //   290: dload #15
    //   292: dmul
    //   293: ldc 4.0
    //   295: aload_2
    //   296: invokevirtual m_20205_ : ()F
    //   299: fadd
    //   300: f2d
    //   301: invokestatic min : (DD)D
    //   304: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   307: aload_1
    //   308: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   311: ldc 'BlockDamage'
    //   313: ldc2_w 6.0
    //   316: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   319: iconst_0
    //   320: istore #18
    //   322: iload #18
    //   324: iconst_4
    //   325: if_icmpge -> 344
    //   328: aload_0
    //   329: dload_3
    //   330: dload #5
    //   332: dload #7
    //   334: aload_1
    //   335: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   338: iinc #18, 1
    //   341: goto -> 322
    //   344: aload_0
    //   345: instanceof net/minecraft/world/level/Level
    //   348: ifeq -> 449
    //   351: aload_0
    //   352: checkcast net/minecraft/world/level/Level
    //   355: astore #18
    //   357: aload #18
    //   359: invokevirtual m_5776_ : ()Z
    //   362: ifne -> 410
    //   365: aload #18
    //   367: aconst_null
    //   368: dload_3
    //   369: dload #5
    //   371: dload #7
    //   373: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   376: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   379: new net/minecraft/resources/ResourceLocation
    //   382: dup
    //   383: ldc 'block.end_gateway.spawn'
    //   385: invokespecial <init> : (Ljava/lang/String;)V
    //   388: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   393: checkcast net/minecraft/sounds/SoundEvent
    //   396: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   399: dload #15
    //   401: d2f
    //   402: ldc 0.5
    //   404: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   407: goto -> 449
    //   410: aload #18
    //   412: dload_3
    //   413: dload #5
    //   415: dload #7
    //   417: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   420: new net/minecraft/resources/ResourceLocation
    //   423: dup
    //   424: ldc 'block.end_gateway.spawn'
    //   426: invokespecial <init> : (Ljava/lang/String;)V
    //   429: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   434: checkcast net/minecraft/sounds/SoundEvent
    //   437: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   440: dload #15
    //   442: d2f
    //   443: ldc 0.5
    //   445: iconst_0
    //   446: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   449: dload #5
    //   451: aload_2
    //   452: invokevirtual m_20186_ : ()D
    //   455: dload #13
    //   457: dsub
    //   458: dcmpg
    //   459: ifge -> 465
    //   462: goto -> 471
    //   465: iinc #17, 1
    //   468: goto -> 248
    //   471: iconst_0
    //   472: istore #17
    //   474: iload #17
    //   476: ldc2_w 36.0
    //   479: dload #13
    //   481: dmul
    //   482: d2i
    //   483: if_icmpge -> 544
    //   486: aload_0
    //   487: dconst_1
    //   488: ldc2_w 90.0
    //   491: dconst_0
    //   492: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   495: dconst_0
    //   496: dload #13
    //   498: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   501: ldc2_w 4.0
    //   504: dload_3
    //   505: dload_3
    //   506: fconst_1
    //   507: aload_2
    //   508: invokevirtual m_20205_ : ()F
    //   511: fconst_2
    //   512: fmul
    //   513: fadd
    //   514: f2d
    //   515: dload #5
    //   517: dconst_1
    //   518: dsub
    //   519: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   522: dconst_0
    //   523: ldc2_w 360.0
    //   526: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   529: dload #7
    //   531: dload #7
    //   533: ldc 'minecraft:enchanted_hit'
    //   535: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   538: iinc #17, 1
    //   541: goto -> 474
    //   544: aload_2
    //   545: invokevirtual m_6084_ : ()Z
    //   548: ifne -> 763
    //   551: aload_2
    //   552: astore #17
    //   554: aload #17
    //   556: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   559: invokevirtual m_5776_ : ()Z
    //   562: ifne -> 657
    //   565: aload #17
    //   567: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   570: ifnull -> 657
    //   573: aload #17
    //   575: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   578: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   581: new net/minecraft/commands/CommandSourceStack
    //   584: dup
    //   585: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   588: aload #17
    //   590: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   593: aload #17
    //   595: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   598: aload #17
    //   600: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   603: instanceof net/minecraft/server/level/ServerLevel
    //   606: ifeq -> 620
    //   609: aload #17
    //   611: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   614: checkcast net/minecraft/server/level/ServerLevel
    //   617: goto -> 621
    //   620: aconst_null
    //   621: iconst_4
    //   622: aload #17
    //   624: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   627: invokeinterface getString : ()Ljava/lang/String;
    //   632: aload #17
    //   634: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   637: aload #17
    //   639: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   642: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   645: aload #17
    //   647: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   650: ldc_w 'scale delay set pehkui:height 1 @s'
    //   653: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   656: pop
    //   657: aload_2
    //   658: astore #17
    //   660: aload #17
    //   662: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   665: invokevirtual m_5776_ : ()Z
    //   668: ifne -> 763
    //   671: aload #17
    //   673: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   676: ifnull -> 763
    //   679: aload #17
    //   681: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   684: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   687: new net/minecraft/commands/CommandSourceStack
    //   690: dup
    //   691: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   694: aload #17
    //   696: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   699: aload #17
    //   701: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   704: aload #17
    //   706: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   709: instanceof net/minecraft/server/level/ServerLevel
    //   712: ifeq -> 726
    //   715: aload #17
    //   717: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   720: checkcast net/minecraft/server/level/ServerLevel
    //   723: goto -> 727
    //   726: aconst_null
    //   727: iconst_4
    //   728: aload #17
    //   730: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   733: invokeinterface getString : ()Ljava/lang/String;
    //   738: aload #17
    //   740: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   743: aload #17
    //   745: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   748: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   751: aload #17
    //   753: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   756: ldc_w 'scale set pehkui:height 0.01 @s'
    //   759: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   762: pop
    //   763: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 8
    //   #25	-> 9
    //   #26	-> 11
    //   #27	-> 14
    //   #28	-> 17
    //   #29	-> 20
    //   #30	-> 23
    //   #31	-> 26
    //   #32	-> 29
    //   #33	-> 34
    //   #34	-> 39
    //   #35	-> 55
    //   #36	-> 61
    //   #37	-> 114
    //   #38	-> 134
    //   #39	-> 158
    //   #40	-> 180
    //   #41	-> 196
    //   #42	-> 245
    //   #43	-> 256
    //   #44	-> 275
    //   #45	-> 307
    //   #46	-> 319
    //   #47	-> 328
    //   #46	-> 338
    //   #49	-> 344
    //   #50	-> 357
    //   #51	-> 365
    //   #53	-> 410
    //   #56	-> 449
    //   #57	-> 462
    //   #42	-> 465
    //   #60	-> 471
    //   #61	-> 486
    //   #60	-> 538
    //   #64	-> 544
    //   #66	-> 551
    //   #67	-> 554
    //   #68	-> 573
    //   #69	-> 624
    //   #68	-> 653
    //   #73	-> 657
    //   #74	-> 660
    //   #75	-> 679
    //   #76	-> 730
    //   #75	-> 759
    //   #80	-> 763
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   74	25	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   147	33	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   212	25	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   322	22	18	index1	I
    //   357	92	18	_level	Lnet/minecraft/world/level/Level;
    //   248	223	17	index0	I
    //   474	70	17	index2	I
    //   554	103	17	_ent	Lnet/minecraft/world/entity/Entity;
    //   660	103	17	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	764	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	764	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	764	2	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   11	753	3	x_pos	D
    //   14	750	5	y_pos	D
    //   17	747	7	z_pos	D
    //   20	744	9	theta	D
    //   23	741	11	distance	D
    //   26	738	13	range	D
    //   29	735	15	strength	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectCursedSpeechCrumbleAwayProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */