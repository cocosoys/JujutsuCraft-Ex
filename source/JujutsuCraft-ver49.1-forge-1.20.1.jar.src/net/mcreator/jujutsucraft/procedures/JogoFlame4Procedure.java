package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class JogoFlame4Procedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: dconst_0
    //   11: dstore #6
    //   13: dconst_0
    //   14: dstore #8
    //   16: dconst_0
    //   17: dstore #10
    //   19: dconst_0
    //   20: dstore #12
    //   22: dconst_0
    //   23: dstore #14
    //   25: aload_1
    //   26: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   29: ldc 'skill'
    //   31: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   34: dstore_2
    //   35: aload_1
    //   36: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   39: ldc 'cnt4'
    //   41: aload_1
    //   42: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   45: ldc 'cnt4'
    //   47: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   50: dconst_1
    //   51: dadd
    //   52: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   55: aload_1
    //   56: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   59: ldc 'cnt5'
    //   61: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   64: dconst_0
    //   65: dcmpl
    //   66: ifne -> 74
    //   69: aload_0
    //   70: aload_1
    //   71: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   74: aload_1
    //   75: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   78: ldc 'skill'
    //   80: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   83: dconst_0
    //   84: dcmpl
    //   85: ifne -> 98
    //   88: aload_1
    //   89: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   92: ldc 'cnt5'
    //   94: dconst_1
    //   95: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   98: aload_1
    //   99: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   102: ldc 'cnt4'
    //   104: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   107: bipush #10
    //   109: aload_1
    //   110: instanceof net/minecraft/world/entity/LivingEntity
    //   113: ifeq -> 147
    //   116: aload_1
    //   117: checkcast net/minecraft/world/entity/LivingEntity
    //   120: astore #16
    //   122: aload #16
    //   124: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   127: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   130: ifeq -> 147
    //   133: aload #16
    //   135: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   138: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   141: invokevirtual m_19564_ : ()I
    //   144: goto -> 148
    //   147: iconst_0
    //   148: iadd
    //   149: bipush #20
    //   151: invokestatic min : (II)I
    //   154: i2d
    //   155: dcmpg
    //   156: ifgt -> 709
    //   159: aload_1
    //   160: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   163: ldc 'skill'
    //   165: dload_2
    //   166: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   169: aload_1
    //   170: invokevirtual m_146908_ : ()F
    //   173: f2d
    //   174: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   177: ldc2_w -90.0
    //   180: ldc2_w 90.0
    //   183: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   186: dadd
    //   187: invokestatic toRadians : (D)D
    //   190: dstore #14
    //   192: aload_1
    //   193: invokevirtual m_146909_ : ()F
    //   196: f2d
    //   197: invokestatic toRadians : (D)D
    //   200: dstore #8
    //   202: fconst_1
    //   203: aload_1
    //   204: invokevirtual m_20205_ : ()F
    //   207: fadd
    //   208: f2d
    //   209: dstore #4
    //   211: aload_1
    //   212: invokevirtual m_20185_ : ()D
    //   215: dload #14
    //   217: invokestatic cos : (D)D
    //   220: dload #8
    //   222: invokestatic cos : (D)D
    //   225: dmul
    //   226: dload #4
    //   228: dmul
    //   229: dadd
    //   230: dstore #6
    //   232: aload_1
    //   233: invokevirtual m_20186_ : ()D
    //   236: aload_1
    //   237: invokevirtual m_20206_ : ()F
    //   240: f2d
    //   241: ldc2_w 0.75
    //   244: dmul
    //   245: dadd
    //   246: dload #8
    //   248: invokestatic sin : (D)D
    //   251: ldc2_w -1.0
    //   254: dmul
    //   255: dload #4
    //   257: dmul
    //   258: dadd
    //   259: dstore #10
    //   261: aload_1
    //   262: invokevirtual m_20189_ : ()D
    //   265: dload #14
    //   267: invokestatic sin : (D)D
    //   270: dload #8
    //   272: invokestatic cos : (D)D
    //   275: dmul
    //   276: dload #4
    //   278: dmul
    //   279: dadd
    //   280: dstore #12
    //   282: aload_0
    //   283: instanceof net/minecraft/world/level/Level
    //   286: ifeq -> 387
    //   289: aload_0
    //   290: checkcast net/minecraft/world/level/Level
    //   293: astore #17
    //   295: aload #17
    //   297: invokevirtual m_5776_ : ()Z
    //   300: ifne -> 348
    //   303: aload #17
    //   305: aconst_null
    //   306: dload #6
    //   308: dload #10
    //   310: dload #12
    //   312: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   315: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   318: new net/minecraft/resources/ResourceLocation
    //   321: dup
    //   322: ldc 'entity.blaze.shoot'
    //   324: invokespecial <init> : (Ljava/lang/String;)V
    //   327: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   332: checkcast net/minecraft/sounds/SoundEvent
    //   335: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   338: ldc 0.5
    //   340: ldc 0.5
    //   342: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   345: goto -> 387
    //   348: aload #17
    //   350: dload #6
    //   352: dload #10
    //   354: dload #12
    //   356: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   359: new net/minecraft/resources/ResourceLocation
    //   362: dup
    //   363: ldc 'entity.blaze.shoot'
    //   365: invokespecial <init> : (Ljava/lang/String;)V
    //   368: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   373: checkcast net/minecraft/sounds/SoundEvent
    //   376: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   379: ldc 0.5
    //   381: ldc 0.5
    //   383: iconst_0
    //   384: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   387: aload_0
    //   388: instanceof net/minecraft/server/level/ServerLevel
    //   391: ifeq -> 706
    //   394: aload_0
    //   395: checkcast net/minecraft/server/level/ServerLevel
    //   398: astore #17
    //   400: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_WATER : Lnet/minecraftforge/registries/RegistryObject;
    //   403: invokevirtual get : ()Ljava/lang/Object;
    //   406: checkcast net/minecraft/world/entity/EntityType
    //   409: aload #17
    //   411: aconst_null
    //   412: aconst_null
    //   413: dload #6
    //   415: dload #10
    //   417: dload #12
    //   419: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   422: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   425: iconst_0
    //   426: iconst_0
    //   427: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   430: astore #18
    //   432: aload #18
    //   434: ifnull -> 706
    //   437: aload #18
    //   439: aload_0
    //   440: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   445: invokeinterface m_188501_ : ()F
    //   450: ldc 360.0
    //   452: fmul
    //   453: invokevirtual m_146922_ : (F)V
    //   456: aload_1
    //   457: aload #18
    //   459: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   462: aload #18
    //   464: astore #19
    //   466: aload #19
    //   468: aload_1
    //   469: invokevirtual m_146908_ : ()F
    //   472: invokevirtual m_146922_ : (F)V
    //   475: aload #19
    //   477: aload_1
    //   478: invokevirtual m_146909_ : ()F
    //   481: invokevirtual m_146926_ : (F)V
    //   484: aload #19
    //   486: aload #19
    //   488: invokevirtual m_146908_ : ()F
    //   491: invokevirtual m_5618_ : (F)V
    //   494: aload #19
    //   496: aload #19
    //   498: invokevirtual m_146908_ : ()F
    //   501: invokevirtual m_5616_ : (F)V
    //   504: aload #19
    //   506: aload #19
    //   508: invokevirtual m_146908_ : ()F
    //   511: putfield f_19859_ : F
    //   514: aload #19
    //   516: aload #19
    //   518: invokevirtual m_146909_ : ()F
    //   521: putfield f_19860_ : F
    //   524: aload #19
    //   526: instanceof net/minecraft/world/entity/LivingEntity
    //   529: ifeq -> 559
    //   532: aload #19
    //   534: checkcast net/minecraft/world/entity/LivingEntity
    //   537: astore #20
    //   539: aload #20
    //   541: aload #20
    //   543: invokevirtual m_146908_ : ()F
    //   546: putfield f_20884_ : F
    //   549: aload #20
    //   551: aload #20
    //   553: invokevirtual m_146908_ : ()F
    //   556: putfield f_20886_ : F
    //   559: aload #18
    //   561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   564: ldc 'x_power'
    //   566: aload_1
    //   567: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   570: getfield f_82479_ : D
    //   573: ldc2_w 1.25
    //   576: dmul
    //   577: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   580: aload #18
    //   582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   585: ldc 'y_power'
    //   587: aload_1
    //   588: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   591: getfield f_82480_ : D
    //   594: ldc2_w 1.25
    //   597: dmul
    //   598: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   601: aload #18
    //   603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   606: ldc_w 'z_power'
    //   609: aload_1
    //   610: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   613: getfield f_82481_ : D
    //   616: ldc2_w 1.25
    //   619: dmul
    //   620: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   623: aload #18
    //   625: new net/minecraft/world/phys/Vec3
    //   628: dup
    //   629: aload_1
    //   630: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   633: getfield f_82479_ : D
    //   636: ldc2_w 1.25
    //   639: dmul
    //   640: aload_1
    //   641: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   644: getfield f_82480_ : D
    //   647: ldc2_w 1.25
    //   650: dmul
    //   651: aload_1
    //   652: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   655: getfield f_82481_ : D
    //   658: ldc2_w 1.25
    //   661: dmul
    //   662: invokespecial <init> : (DDD)V
    //   665: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   668: aload #18
    //   670: instanceof net/mcreator/jujutsucraft/entity/EntityWaterEntity
    //   673: ifeq -> 698
    //   676: aload #18
    //   678: checkcast net/mcreator/jujutsucraft/entity/EntityWaterEntity
    //   681: astore #19
    //   683: aload #19
    //   685: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   688: getstatic net/mcreator/jujutsucraft/entity/EntityWaterEntity.DATA_type : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   691: iconst_2
    //   692: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   695: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   698: aload #17
    //   700: aload #18
    //   702: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   705: pop
    //   706: goto -> 733
    //   709: aload_1
    //   710: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   713: ldc 'cnt5'
    //   715: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   718: dconst_0
    //   719: dcmpl
    //   720: ifeq -> 733
    //   723: aload_1
    //   724: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   727: ldc 'skill'
    //   729: dconst_0
    //   730: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   733: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #24	-> 0
    //   #25	-> 4
    //   #26	-> 5
    //   #27	-> 7
    //   #28	-> 10
    //   #29	-> 13
    //   #30	-> 16
    //   #31	-> 19
    //   #32	-> 22
    //   #33	-> 25
    //   #34	-> 35
    //   #35	-> 55
    //   #36	-> 69
    //   #38	-> 74
    //   #39	-> 88
    //   #41	-> 98
    //   #42	-> 159
    //   #43	-> 169
    //   #44	-> 192
    //   #45	-> 202
    //   #46	-> 211
    //   #47	-> 232
    //   #48	-> 261
    //   #49	-> 282
    //   #50	-> 295
    //   #51	-> 303
    //   #53	-> 348
    //   #56	-> 387
    //   #57	-> 400
    //   #58	-> 432
    //   #59	-> 437
    //   #60	-> 456
    //   #62	-> 462
    //   #63	-> 466
    //   #64	-> 475
    //   #65	-> 484
    //   #66	-> 494
    //   #67	-> 504
    //   #68	-> 514
    //   #69	-> 524
    //   #70	-> 539
    //   #71	-> 549
    //   #74	-> 559
    //   #75	-> 580
    //   #76	-> 601
    //   #77	-> 623
    //   #78	-> 668
    //   #79	-> 683
    //   #80	-> 698
    //   #82	-> 706
    //   #84	-> 709
    //   #85	-> 723
    //   #88	-> 733
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   122	25	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   295	92	17	_level	Lnet/minecraft/world/level/Level;
    //   539	20	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   466	93	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   683	15	19	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/EntityWaterEntity;
    //   432	274	18	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   400	306	17	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	734	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	734	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	727	2	old_skill	D
    //   10	724	4	distance	D
    //   13	721	6	x_pos	D
    //   16	718	8	pitch	D
    //   19	715	10	y_pos	D
    //   22	712	12	z_pos	D
    //   25	709	14	yaw	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\JogoFlame4Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */