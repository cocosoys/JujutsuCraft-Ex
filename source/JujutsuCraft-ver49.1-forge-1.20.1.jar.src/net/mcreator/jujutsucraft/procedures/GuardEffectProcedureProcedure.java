package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class GuardEffectProcedureProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity entityiterator) {
    // Byte code:
    //   0: aload #7
    //   2: ifnull -> 10
    //   5: aload #8
    //   7: ifnonnull -> 11
    //   10: return
    //   11: iconst_0
    //   12: istore #9
    //   14: iconst_0
    //   15: istore #10
    //   17: iconst_0
    //   18: istore #11
    //   20: dconst_0
    //   21: dstore #12
    //   23: dconst_0
    //   24: dstore #14
    //   26: aload #8
    //   28: instanceof net/minecraft/world/entity/LivingEntity
    //   31: ifeq -> 66
    //   34: aload #8
    //   36: checkcast net/minecraft/world/entity/LivingEntity
    //   39: astore #16
    //   41: aload #16
    //   43: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   46: invokevirtual get : ()Ljava/lang/Object;
    //   49: checkcast net/minecraft/world/effect/MobEffect
    //   52: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   55: ifeq -> 66
    //   58: aload_0
    //   59: aload #7
    //   61: aload #8
    //   63: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   66: aload #7
    //   68: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   71: ldc 'skill'
    //   73: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   76: dstore #12
    //   78: aload #8
    //   80: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   83: ldc 'skill'
    //   85: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   88: dstore #14
    //   90: aload #7
    //   92: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   95: ifeq -> 161
    //   98: dload #12
    //   100: dconst_0
    //   101: dcmpl
    //   102: ifeq -> 118
    //   105: aload #7
    //   107: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   110: ldc 'attack'
    //   112: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   115: ifne -> 157
    //   118: aload #7
    //   120: instanceof net/minecraft/world/entity/LivingEntity
    //   123: ifeq -> 150
    //   126: aload #7
    //   128: checkcast net/minecraft/world/entity/LivingEntity
    //   131: astore #16
    //   133: aload #16
    //   135: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   138: invokevirtual get : ()Ljava/lang/Object;
    //   141: checkcast net/minecraft/world/effect/MobEffect
    //   144: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   147: ifne -> 157
    //   150: dload #12
    //   152: dconst_0
    //   153: dcmpl
    //   154: ifne -> 161
    //   157: iconst_1
    //   158: goto -> 162
    //   161: iconst_0
    //   162: istore #10
    //   164: aload #8
    //   166: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   169: ifeq -> 228
    //   172: dload #14
    //   174: dconst_0
    //   175: dcmpl
    //   176: ifeq -> 192
    //   179: aload #8
    //   181: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   184: ldc 'attack'
    //   186: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   189: ifne -> 224
    //   192: aload #8
    //   194: instanceof net/minecraft/world/entity/LivingEntity
    //   197: ifeq -> 228
    //   200: aload #8
    //   202: checkcast net/minecraft/world/entity/LivingEntity
    //   205: astore #16
    //   207: aload #16
    //   209: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   212: invokevirtual get : ()Ljava/lang/Object;
    //   215: checkcast net/minecraft/world/effect/MobEffect
    //   218: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   221: ifeq -> 228
    //   224: iconst_1
    //   225: goto -> 229
    //   228: iconst_0
    //   229: istore #11
    //   231: iload #10
    //   233: ifne -> 362
    //   236: dload #12
    //   238: ldc2_w 105.0
    //   241: dcmpl
    //   242: ifeq -> 254
    //   245: dload #12
    //   247: ldc2_w 106.0
    //   250: dcmpl
    //   251: ifne -> 257
    //   254: iconst_1
    //   255: istore #10
    //   257: dload #12
    //   259: ldc2_w 806.0
    //   262: dcmpl
    //   263: iflt -> 278
    //   266: dload #12
    //   268: ldc2_w 809.0
    //   271: dcmpg
    //   272: ifgt -> 278
    //   275: iconst_1
    //   276: istore #10
    //   278: dload #12
    //   280: ldc2_w 1405.0
    //   283: dcmpl
    //   284: iflt -> 299
    //   287: dload #12
    //   289: ldc2_w 1410.0
    //   292: dcmpg
    //   293: ifgt -> 299
    //   296: iconst_1
    //   297: istore #10
    //   299: dload #12
    //   301: ldc2_w 2405.0
    //   304: dcmpl
    //   305: ifeq -> 317
    //   308: dload #12
    //   310: ldc2_w 2409.0
    //   313: dcmpl
    //   314: ifne -> 320
    //   317: iconst_1
    //   318: istore #10
    //   320: dload #12
    //   322: ldc2_w 3205.0
    //   325: dcmpl
    //   326: iflt -> 341
    //   329: dload #12
    //   331: ldc2_w 3220.0
    //   334: dcmpg
    //   335: ifge -> 341
    //   338: iconst_1
    //   339: istore #10
    //   341: dload #12
    //   343: ldc2_w 3908.0
    //   346: dcmpl
    //   347: ifeq -> 359
    //   350: dload #12
    //   352: ldc2_w 3909.0
    //   355: dcmpl
    //   356: ifne -> 362
    //   359: iconst_1
    //   360: istore #10
    //   362: iload #11
    //   364: ifeq -> 448
    //   367: dload #12
    //   369: dconst_0
    //   370: dcmpl
    //   371: ifeq -> 448
    //   374: aload #7
    //   376: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   379: ldc 'attack'
    //   381: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   384: ifne -> 448
    //   387: aload #8
    //   389: instanceof net/minecraft/world/entity/LivingEntity
    //   392: ifeq -> 439
    //   395: aload #8
    //   397: checkcast net/minecraft/world/entity/LivingEntity
    //   400: astore #16
    //   402: aload #16
    //   404: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   407: invokevirtual get : ()Ljava/lang/Object;
    //   410: checkcast net/minecraft/world/effect/MobEffect
    //   413: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   416: ifeq -> 439
    //   419: aload #16
    //   421: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   424: invokevirtual get : ()Ljava/lang/Object;
    //   427: checkcast net/minecraft/world/effect/MobEffect
    //   430: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   433: invokevirtual m_19564_ : ()I
    //   436: goto -> 440
    //   439: iconst_0
    //   440: bipush #10
    //   442: if_icmple -> 448
    //   445: iconst_0
    //   446: istore #11
    //   448: iload #11
    //   450: ifne -> 485
    //   453: aload #8
    //   455: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   458: ifeq -> 464
    //   461: iconst_1
    //   462: istore #11
    //   464: dload #14
    //   466: ldc2_w 105.0
    //   469: dcmpl
    //   470: ifeq -> 482
    //   473: dload #14
    //   475: ldc2_w 106.0
    //   478: dcmpl
    //   479: ifne -> 485
    //   482: iconst_1
    //   483: istore #11
    //   485: iload #10
    //   487: ifeq -> 770
    //   490: iload #11
    //   492: ifeq -> 770
    //   495: aload_0
    //   496: instanceof net/minecraft/server/level/ServerLevel
    //   499: ifeq -> 540
    //   502: aload_0
    //   503: checkcast net/minecraft/server/level/ServerLevel
    //   506: astore #16
    //   508: aload #16
    //   510: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_FIRE_SPARK : Lnet/minecraftforge/registries/RegistryObject;
    //   513: invokevirtual get : ()Ljava/lang/Object;
    //   516: checkcast net/minecraft/core/particles/SimpleParticleType
    //   519: dload_1
    //   520: dload_3
    //   521: dload #5
    //   523: iconst_1
    //   524: ldc2_w 0.5
    //   527: ldc2_w 0.5
    //   530: ldc2_w 0.5
    //   533: ldc2_w 0.25
    //   536: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   539: pop
    //   540: aload_0
    //   541: instanceof net/minecraft/world/level/Level
    //   544: ifeq -> 661
    //   547: aload_0
    //   548: checkcast net/minecraft/world/level/Level
    //   551: astore #16
    //   553: aload #16
    //   555: invokevirtual m_5776_ : ()Z
    //   558: ifne -> 614
    //   561: aload #16
    //   563: aconst_null
    //   564: aload #8
    //   566: invokevirtual m_20185_ : ()D
    //   569: aload #8
    //   571: invokevirtual m_20186_ : ()D
    //   574: aload #8
    //   576: invokevirtual m_20189_ : ()D
    //   579: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   582: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   585: new net/minecraft/resources/ResourceLocation
    //   588: dup
    //   589: ldc 'jujutsucraft:guard_sword'
    //   591: invokespecial <init> : (Ljava/lang/String;)V
    //   594: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   599: checkcast net/minecraft/sounds/SoundEvent
    //   602: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   605: ldc 0.5
    //   607: fconst_1
    //   608: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   611: goto -> 661
    //   614: aload #16
    //   616: aload #8
    //   618: invokevirtual m_20185_ : ()D
    //   621: aload #8
    //   623: invokevirtual m_20186_ : ()D
    //   626: aload #8
    //   628: invokevirtual m_20189_ : ()D
    //   631: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   634: new net/minecraft/resources/ResourceLocation
    //   637: dup
    //   638: ldc 'jujutsucraft:guard_sword'
    //   640: invokespecial <init> : (Ljava/lang/String;)V
    //   643: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   648: checkcast net/minecraft/sounds/SoundEvent
    //   651: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   654: ldc 0.5
    //   656: fconst_1
    //   657: iconst_0
    //   658: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   661: aload #8
    //   663: astore #16
    //   665: aload #16
    //   667: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   670: invokevirtual m_5776_ : ()Z
    //   673: ifne -> 767
    //   676: aload #16
    //   678: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   681: ifnull -> 767
    //   684: aload #16
    //   686: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   689: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   692: new net/minecraft/commands/CommandSourceStack
    //   695: dup
    //   696: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   699: aload #16
    //   701: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   704: aload #16
    //   706: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   709: aload #16
    //   711: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   714: instanceof net/minecraft/server/level/ServerLevel
    //   717: ifeq -> 731
    //   720: aload #16
    //   722: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   725: checkcast net/minecraft/server/level/ServerLevel
    //   728: goto -> 732
    //   731: aconst_null
    //   732: iconst_4
    //   733: aload #16
    //   735: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   738: invokeinterface getString : ()Ljava/lang/String;
    //   743: aload #16
    //   745: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   748: aload #16
    //   750: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   753: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   756: aload #16
    //   758: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   761: ldc 'playsound entity.player.attack.strong master @a ~ ~ ~ 0.5 1 0'
    //   763: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   766: pop
    //   767: goto -> 915
    //   770: aload_0
    //   771: instanceof net/minecraft/server/level/ServerLevel
    //   774: ifeq -> 809
    //   777: aload_0
    //   778: checkcast net/minecraft/server/level/ServerLevel
    //   781: astore #16
    //   783: aload #16
    //   785: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   788: dload_1
    //   789: dload_3
    //   790: dload #5
    //   792: iconst_1
    //   793: ldc2_w 0.5
    //   796: ldc2_w 0.5
    //   799: ldc2_w 0.5
    //   802: ldc2_w 0.25
    //   805: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   808: pop
    //   809: aload #8
    //   811: astore #16
    //   813: aload #16
    //   815: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   818: invokevirtual m_5776_ : ()Z
    //   821: ifne -> 915
    //   824: aload #16
    //   826: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   829: ifnull -> 915
    //   832: aload #16
    //   834: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   837: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   840: new net/minecraft/commands/CommandSourceStack
    //   843: dup
    //   844: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   847: aload #16
    //   849: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   852: aload #16
    //   854: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   857: aload #16
    //   859: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   862: instanceof net/minecraft/server/level/ServerLevel
    //   865: ifeq -> 879
    //   868: aload #16
    //   870: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   873: checkcast net/minecraft/server/level/ServerLevel
    //   876: goto -> 880
    //   879: aconst_null
    //   880: iconst_4
    //   881: aload #16
    //   883: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   886: invokeinterface getString : ()Ljava/lang/String;
    //   891: aload #16
    //   893: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   896: aload #16
    //   898: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   901: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   904: aload #16
    //   906: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   909: ldc 'playsound entity.player.attack.strong master @a ~ ~ ~ 1 1 0'
    //   911: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   914: pop
    //   915: iload #11
    //   917: ifeq -> 976
    //   920: aload #7
    //   922: aload #8
    //   924: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)D
    //   927: ldc2_w 5.0
    //   930: dcmpg
    //   931: ifge -> 976
    //   934: aload #8
    //   936: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   939: ldc 'attack'
    //   941: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   944: istore #9
    //   946: aload #8
    //   948: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   951: ldc 'attack'
    //   953: iconst_1
    //   954: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   957: aload #8
    //   959: aload #7
    //   961: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   964: aload #8
    //   966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   969: ldc 'attack'
    //   971: iload #9
    //   973: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   976: aload #8
    //   978: instanceof net/minecraft/world/entity/LivingEntity
    //   981: ifeq -> 1028
    //   984: aload #8
    //   986: checkcast net/minecraft/world/entity/LivingEntity
    //   989: astore #16
    //   991: aload #16
    //   993: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   996: invokevirtual get : ()Ljava/lang/Object;
    //   999: checkcast net/minecraft/world/effect/MobEffect
    //   1002: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1005: ifeq -> 1028
    //   1008: aload #16
    //   1010: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   1013: invokevirtual get : ()Ljava/lang/Object;
    //   1016: checkcast net/minecraft/world/effect/MobEffect
    //   1019: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1022: invokevirtual m_19564_ : ()I
    //   1025: goto -> 1029
    //   1028: iconst_0
    //   1029: ifle -> 1037
    //   1032: aload #8
    //   1034: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1037: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 10
    //   #25	-> 11
    //   #26	-> 14
    //   #27	-> 17
    //   #28	-> 20
    //   #29	-> 23
    //   #30	-> 26
    //   #31	-> 58
    //   #33	-> 66
    //   #34	-> 78
    //   #35	-> 90
    //   #37	-> 164
    //   #36	-> 166
    //   #37	-> 181
    //   #38	-> 231
    //   #39	-> 236
    //   #40	-> 254
    //   #42	-> 257
    //   #43	-> 275
    //   #45	-> 278
    //   #46	-> 296
    //   #48	-> 299
    //   #49	-> 317
    //   #51	-> 320
    //   #52	-> 338
    //   #54	-> 341
    //   #55	-> 359
    //   #58	-> 362
    //   #59	-> 367
    //   #60	-> 387
    //   #61	-> 445
    //   #65	-> 448
    //   #66	-> 453
    //   #67	-> 461
    //   #69	-> 464
    //   #70	-> 482
    //   #73	-> 485
    //   #74	-> 495
    //   #75	-> 508
    //   #76	-> 540
    //   #77	-> 553
    //   #78	-> 561
    //   #81	-> 614
    //   #85	-> 661
    //   #86	-> 665
    //   #87	-> 684
    //   #88	-> 735
    //   #87	-> 763
    //   #90	-> 767
    //   #92	-> 770
    //   #93	-> 783
    //   #95	-> 809
    //   #96	-> 813
    //   #97	-> 832
    //   #98	-> 883
    //   #97	-> 911
    //   #102	-> 915
    //   #103	-> 920
    //   #104	-> 934
    //   #105	-> 946
    //   #106	-> 957
    //   #107	-> 964
    //   #110	-> 976
    //   #111	-> 1032
    //   #113	-> 1037
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   41	25	16	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   133	17	16	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   207	17	16	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   402	37	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   508	32	16	_level	Lnet/minecraft/server/level/ServerLevel;
    //   553	108	16	_level	Lnet/minecraft/world/level/Level;
    //   665	102	16	_ent	Lnet/minecraft/world/entity/Entity;
    //   783	26	16	_level	Lnet/minecraft/server/level/ServerLevel;
    //   813	102	16	_ent	Lnet/minecraft/world/entity/Entity;
    //   991	37	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1038	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1038	1	x	D
    //   0	1038	3	y	D
    //   0	1038	5	z	D
    //   0	1038	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	1038	8	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   14	1024	9	logic_a	Z
    //   17	1021	10	logic_iron_attack	Z
    //   20	1018	11	logic_iron_guard	Z
    //   23	1015	12	num1	D
    //   26	1012	14	num2	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GuardEffectProcedureProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */