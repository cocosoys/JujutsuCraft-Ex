package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class GuardEffectStartedappliedProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: iconst_0
    //   10: istore #4
    //   12: dconst_0
    //   13: dstore #5
    //   15: dconst_0
    //   16: dstore #7
    //   18: dconst_0
    //   19: dstore #9
    //   21: dconst_0
    //   22: dstore #11
    //   24: dconst_0
    //   25: dstore #13
    //   27: dconst_0
    //   28: dstore #15
    //   30: dconst_0
    //   31: dstore #17
    //   33: dconst_0
    //   34: dstore #19
    //   36: dconst_0
    //   37: dstore #21
    //   39: dconst_0
    //   40: dstore #23
    //   42: dconst_0
    //   43: dstore #25
    //   45: dconst_0
    //   46: dstore #27
    //   48: dconst_0
    //   49: dstore #29
    //   51: dconst_0
    //   52: dstore #31
    //   54: aload_1
    //   55: invokevirtual m_6084_ : ()Z
    //   58: ifeq -> 910
    //   61: aload_1
    //   62: instanceof net/minecraft/world/entity/player/Player
    //   65: ifne -> 73
    //   68: aload_1
    //   69: iconst_1
    //   70: invokevirtual m_20260_ : (Z)V
    //   73: aload_1
    //   74: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   77: ifeq -> 892
    //   80: aload_1
    //   81: instanceof net/minecraft/world/entity/LivingEntity
    //   84: ifeq -> 110
    //   87: aload_1
    //   88: checkcast net/minecraft/world/entity/LivingEntity
    //   91: astore #33
    //   93: aload #33
    //   95: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   98: invokevirtual get : ()Ljava/lang/Object;
    //   101: checkcast net/minecraft/world/effect/MobEffect
    //   104: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   107: ifne -> 892
    //   110: aload_1
    //   111: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   114: aconst_null
    //   115: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   118: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   121: dup
    //   122: invokespecial <init> : ()V
    //   125: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   128: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   131: getfield PlayerCurseTechnique : D
    //   134: dstore #5
    //   136: aload_1
    //   137: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   140: aconst_null
    //   141: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   144: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   147: dup
    //   148: invokespecial <init> : ()V
    //   151: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   154: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   157: getfield PlayerCurseTechnique2 : D
    //   160: dstore #7
    //   162: aload_1
    //   163: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   166: ldc 'skill'
    //   168: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   171: dstore #31
    //   173: aload_1
    //   174: instanceof net/minecraft/world/entity/LivingEntity
    //   177: ifeq -> 379
    //   180: aload_1
    //   181: checkcast net/minecraft/world/entity/LivingEntity
    //   184: astore #34
    //   186: aload #34
    //   188: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   191: invokevirtual get : ()Ljava/lang/Object;
    //   194: checkcast net/minecraft/world/effect/MobEffect
    //   197: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   200: ifeq -> 379
    //   203: aload_1
    //   204: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   207: ldc 'skill'
    //   209: ldc2_w 105.0
    //   212: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   215: aload_1
    //   216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   219: ldc 'Damage'
    //   221: bipush #15
    //   223: aload_1
    //   224: instanceof net/minecraft/world/entity/LivingEntity
    //   227: ifeq -> 273
    //   230: aload_1
    //   231: checkcast net/minecraft/world/entity/LivingEntity
    //   234: astore #35
    //   236: aload #35
    //   238: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   241: invokevirtual get : ()Ljava/lang/Object;
    //   244: checkcast net/minecraft/world/effect/MobEffect
    //   247: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   250: ifeq -> 273
    //   253: aload #35
    //   255: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   258: invokevirtual get : ()Ljava/lang/Object;
    //   261: checkcast net/minecraft/world/effect/MobEffect
    //   264: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   267: invokevirtual m_19564_ : ()I
    //   270: goto -> 274
    //   273: iconst_0
    //   274: iconst_3
    //   275: imul
    //   276: iadd
    //   277: i2d
    //   278: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   281: aload_1
    //   282: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   285: ldc 'Range'
    //   287: aload_1
    //   288: invokevirtual m_20205_ : ()F
    //   291: ldc 32.0
    //   293: fadd
    //   294: f2d
    //   295: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   298: aload_1
    //   299: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   302: ldc 'effect'
    //   304: ldc2_w 2.0
    //   307: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   310: aload_1
    //   311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   314: ldc 'knockback'
    //   316: ldc2_w 0.25
    //   319: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   322: aload_1
    //   323: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   326: ldc 'projectile_type'
    //   328: dconst_1
    //   329: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   332: aload_1
    //   333: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   336: ldc 'onlyRanged'
    //   338: iconst_1
    //   339: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   342: aload_0
    //   343: aload_1
    //   344: invokevirtual m_20185_ : ()D
    //   347: aload_1
    //   348: invokevirtual m_20186_ : ()D
    //   351: aload_1
    //   352: invokevirtual m_20206_ : ()F
    //   355: f2d
    //   356: ldc2_w 0.5
    //   359: dmul
    //   360: dadd
    //   361: aload_1
    //   362: invokevirtual m_20189_ : ()D
    //   365: aload_1
    //   366: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   369: aload_1
    //   370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   373: ldc 'onlyRanged'
    //   375: iconst_0
    //   376: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   379: aload_1
    //   380: instanceof net/mcreator/jujutsucraft/entity/DagonEntity
    //   383: ifeq -> 851
    //   386: aload_1
    //   387: instanceof net/mcreator/jujutsucraft/entity/DagonEntity
    //   390: ifeq -> 419
    //   393: aload_1
    //   394: checkcast net/mcreator/jujutsucraft/entity/DagonEntity
    //   397: astore #34
    //   399: aload #34
    //   401: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   404: getstatic net/mcreator/jujutsucraft/entity/DagonEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   407: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   410: checkcast java/lang/Integer
    //   413: invokevirtual intValue : ()I
    //   416: goto -> 420
    //   419: iconst_0
    //   420: ifle -> 851
    //   423: aload_1
    //   424: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   427: ldc 'skill'
    //   429: ldc2_w 805.0
    //   432: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   435: aload_1
    //   436: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   439: ldc 'Damage'
    //   441: bipush #6
    //   443: aload_1
    //   444: instanceof net/minecraft/world/entity/LivingEntity
    //   447: ifeq -> 493
    //   450: aload_1
    //   451: checkcast net/minecraft/world/entity/LivingEntity
    //   454: astore #35
    //   456: aload #35
    //   458: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   461: invokevirtual get : ()Ljava/lang/Object;
    //   464: checkcast net/minecraft/world/effect/MobEffect
    //   467: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   470: ifeq -> 493
    //   473: aload #35
    //   475: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   478: invokevirtual get : ()Ljava/lang/Object;
    //   481: checkcast net/minecraft/world/effect/MobEffect
    //   484: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   487: invokevirtual m_19564_ : ()I
    //   490: goto -> 494
    //   493: iconst_0
    //   494: iconst_3
    //   495: imul
    //   496: iadd
    //   497: i2d
    //   498: ldc2_w 0.25
    //   501: dmul
    //   502: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   505: invokestatic random : ()D
    //   508: ldc2_w 360.0
    //   511: dmul
    //   512: invokestatic toRadians : (D)D
    //   515: dstore #5
    //   517: aload_1
    //   518: invokevirtual m_20205_ : ()F
    //   521: f2d
    //   522: ldc2_w 1.5
    //   525: dadd
    //   526: dstore #7
    //   528: iconst_0
    //   529: istore #35
    //   531: iload #35
    //   533: bipush #72
    //   535: if_icmpge -> 687
    //   538: invokestatic random : ()D
    //   541: ldc2_w 0.5
    //   544: dcmpg
    //   545: ifge -> 666
    //   548: aload_1
    //   549: invokevirtual m_20185_ : ()D
    //   552: dload #5
    //   554: invokestatic sin : (D)D
    //   557: dload #7
    //   559: dmul
    //   560: dadd
    //   561: dstore #11
    //   563: aload_1
    //   564: invokevirtual m_20186_ : ()D
    //   567: aload_1
    //   568: invokevirtual m_20206_ : ()F
    //   571: f2d
    //   572: ldc2_w 0.5
    //   575: dmul
    //   576: dadd
    //   577: dstore #13
    //   579: aload_1
    //   580: invokevirtual m_20189_ : ()D
    //   583: dload #5
    //   585: invokestatic cos : (D)D
    //   588: dload #7
    //   590: dmul
    //   591: dadd
    //   592: dstore #15
    //   594: aload_0
    //   595: instanceof net/minecraft/server/level/ServerLevel
    //   598: ifeq -> 666
    //   601: aload_0
    //   602: checkcast net/minecraft/server/level/ServerLevel
    //   605: astore #36
    //   607: aload #36
    //   609: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   612: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   615: new net/minecraft/commands/CommandSourceStack
    //   618: dup
    //   619: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   622: new net/minecraft/world/phys/Vec3
    //   625: dup
    //   626: dload #11
    //   628: dload #13
    //   630: dload #15
    //   632: invokespecial <init> : (DDD)V
    //   635: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   638: aload #36
    //   640: iconst_4
    //   641: ldc ''
    //   643: ldc ''
    //   645: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   648: aload #36
    //   650: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   653: aconst_null
    //   654: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   657: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   660: ldc 'particle jujutsucraft:particle_water_no_gravity ~ ~ ~ 0.1 0.1 0.1 0 1 force'
    //   662: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   665: pop
    //   666: dload #5
    //   668: invokestatic random : ()D
    //   671: ldc2_w 10.0
    //   674: dmul
    //   675: invokestatic toRadians : (D)D
    //   678: dadd
    //   679: dstore #5
    //   681: iinc #35, 1
    //   684: goto -> 531
    //   687: aload_1
    //   688: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   691: ldc 'Range'
    //   693: aload_1
    //   694: invokevirtual m_20205_ : ()F
    //   697: f2d
    //   698: ldc2_w 1.5
    //   701: dadd
    //   702: ldc2_w 2.0
    //   705: dmul
    //   706: ldc2_w 3.0
    //   709: dadd
    //   710: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   713: aload_1
    //   714: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   717: ldc 'knockback'
    //   719: ldc2_w 0.25
    //   722: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   725: aload_1
    //   726: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   729: ldc 'projectile_type'
    //   731: dconst_1
    //   732: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   735: aload_1
    //   736: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   739: ldc 'onlyRanged'
    //   741: iconst_1
    //   742: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   745: aload_0
    //   746: aload_1
    //   747: invokevirtual m_20185_ : ()D
    //   750: aload_1
    //   751: invokevirtual m_20186_ : ()D
    //   754: aload_1
    //   755: invokevirtual m_20206_ : ()F
    //   758: f2d
    //   759: ldc2_w 0.5
    //   762: dmul
    //   763: dadd
    //   764: aload_1
    //   765: invokevirtual m_20189_ : ()D
    //   768: aload_1
    //   769: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   772: aload_1
    //   773: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   776: ldc 'onlyRanged'
    //   778: iconst_0
    //   779: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   782: aload_1
    //   783: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   786: ldc 'knockback'
    //   788: ldc2_w 0.25
    //   791: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   794: aload_1
    //   795: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   798: ldc 'effect'
    //   800: dconst_1
    //   801: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   804: aload_0
    //   805: aload_1
    //   806: invokevirtual m_20185_ : ()D
    //   809: aload_1
    //   810: invokevirtual m_20186_ : ()D
    //   813: aload_1
    //   814: invokevirtual m_20206_ : ()F
    //   817: f2d
    //   818: ldc2_w 0.5
    //   821: dmul
    //   822: dadd
    //   823: aload_1
    //   824: invokevirtual m_20189_ : ()D
    //   827: aload_1
    //   828: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   831: aload_1
    //   832: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   835: ldc 'knockback'
    //   837: dconst_0
    //   838: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   841: aload_1
    //   842: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   845: ldc 'effect'
    //   847: dconst_0
    //   848: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   851: aload_1
    //   852: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   855: ldc 'skill'
    //   857: dload #31
    //   859: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   862: dload #5
    //   864: ldc2_w 38.0
    //   867: dcmpl
    //   868: ifeq -> 887
    //   871: dload #7
    //   873: ldc2_w 38.0
    //   876: dcmpl
    //   877: ifeq -> 887
    //   880: aload_1
    //   881: instanceof net/mcreator/jujutsucraft/entity/UroTakakoEntity
    //   884: ifeq -> 892
    //   887: aload_0
    //   888: aload_1
    //   889: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   892: aload_1
    //   893: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   896: ldc 'skill'
    //   898: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   901: dconst_0
    //   902: dcmpl
    //   903: ifne -> 910
    //   906: aload_1
    //   907: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   910: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 4
    //   #23	-> 5
    //   #24	-> 7
    //   #25	-> 9
    //   #26	-> 12
    //   #27	-> 15
    //   #28	-> 18
    //   #29	-> 21
    //   #30	-> 24
    //   #31	-> 27
    //   #32	-> 30
    //   #33	-> 33
    //   #34	-> 36
    //   #35	-> 39
    //   #36	-> 42
    //   #37	-> 45
    //   #38	-> 48
    //   #39	-> 51
    //   #40	-> 54
    //   #41	-> 61
    //   #42	-> 68
    //   #44	-> 73
    //   #45	-> 80
    //   #46	-> 110
    //   #47	-> 136
    //   #48	-> 162
    //   #49	-> 173
    //   #50	-> 203
    //   #51	-> 215
    //   #52	-> 221
    //   #51	-> 278
    //   #53	-> 281
    //   #54	-> 298
    //   #55	-> 310
    //   #56	-> 322
    //   #57	-> 332
    //   #58	-> 342
    //   #59	-> 369
    //   #61	-> 379
    //   #62	-> 423
    //   #63	-> 435
    //   #64	-> 441
    //   #63	-> 502
    //   #65	-> 505
    //   #66	-> 517
    //   #67	-> 528
    //   #68	-> 538
    //   #69	-> 548
    //   #70	-> 563
    //   #71	-> 579
    //   #72	-> 594
    //   #73	-> 607
    //   #74	-> 645
    //   #73	-> 662
    //   #77	-> 666
    //   #67	-> 681
    //   #79	-> 687
    //   #80	-> 713
    //   #81	-> 725
    //   #82	-> 735
    //   #83	-> 745
    //   #84	-> 772
    //   #85	-> 782
    //   #86	-> 794
    //   #87	-> 804
    //   #88	-> 831
    //   #89	-> 841
    //   #91	-> 851
    //   #92	-> 862
    //   #93	-> 887
    //   #97	-> 892
    //   #98	-> 906
    //   #101	-> 910
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   93	17	33	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   236	37	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   186	193	34	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   399	20	34	_datEntI	Lnet/mcreator/jujutsucraft/entity/DagonEntity;
    //   456	37	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   607	59	36	_level	Lnet/minecraft/server/level/ServerLevel;
    //   531	156	35	index0	I
    //   0	911	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	911	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	904	2	logic_a	Z
    //   9	902	3	logic_b	Z
    //   12	899	4	SUCCESS	Z
    //   15	896	5	num1	D
    //   18	893	7	num2	D
    //   21	890	9	speed	D
    //   24	887	11	x_pos	D
    //   27	884	13	y_pos	D
    //   30	881	15	z_pos	D
    //   33	878	17	num3	D
    //   36	875	19	x_power	D
    //   39	872	21	y_power	D
    //   42	869	23	z_power	D
    //   45	866	25	dis	D
    //   48	863	27	yaw	D
    //   51	860	29	pitch	D
    //   54	857	31	old_skill	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GuardEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */