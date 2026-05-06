package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class IceSpearSkillProcedure {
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
    //   51: aload_1
    //   52: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   55: ldc 'cnt1'
    //   57: aload_1
    //   58: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   61: ldc 'cnt1'
    //   63: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   66: dconst_1
    //   67: dadd
    //   68: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   71: aload_1
    //   72: instanceof net/minecraft/world/entity/LivingEntity
    //   75: ifeq -> 116
    //   78: aload_1
    //   79: checkcast net/minecraft/world/entity/LivingEntity
    //   82: astore #31
    //   84: aload #31
    //   86: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   89: invokevirtual m_5776_ : ()Z
    //   92: ifne -> 116
    //   95: aload #31
    //   97: new net/minecraft/world/effect/MobEffectInstance
    //   100: dup
    //   101: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   104: bipush #10
    //   106: iconst_5
    //   107: iconst_0
    //   108: iconst_0
    //   109: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   112: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   115: pop
    //   116: aload_1
    //   117: instanceof net/minecraft/world/entity/LivingEntity
    //   120: ifeq -> 175
    //   123: aload_1
    //   124: checkcast net/minecraft/world/entity/LivingEntity
    //   127: astore #31
    //   129: aload #31
    //   131: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   134: invokevirtual m_5776_ : ()Z
    //   137: ifne -> 175
    //   140: aload #31
    //   142: new net/minecraft/world/effect/MobEffectInstance
    //   145: dup
    //   146: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   149: invokevirtual get : ()Ljava/lang/Object;
    //   152: checkcast net/minecraft/world/effect/MobEffect
    //   155: aload_1
    //   156: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   159: ldc 'COOLDOWN_TICKS'
    //   161: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   164: d2i
    //   165: iconst_0
    //   166: iconst_0
    //   167: iconst_0
    //   168: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   171: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   174: pop
    //   175: aload_1
    //   176: instanceof net/minecraft/world/entity/Mob
    //   179: ifeq -> 196
    //   182: aload_1
    //   183: checkcast net/minecraft/world/entity/Mob
    //   186: astore #31
    //   188: aload #31
    //   190: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   193: goto -> 197
    //   196: aconst_null
    //   197: instanceof net/minecraft/world/entity/LivingEntity
    //   200: ifeq -> 369
    //   203: aload_1
    //   204: instanceof net/minecraft/world/entity/LivingEntity
    //   207: ifeq -> 249
    //   210: aload_1
    //   211: checkcast net/minecraft/world/entity/LivingEntity
    //   214: astore #32
    //   216: aload #32
    //   218: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   221: invokevirtual m_5776_ : ()Z
    //   224: ifne -> 249
    //   227: aload #32
    //   229: new net/minecraft/world/effect/MobEffectInstance
    //   232: dup
    //   233: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   236: bipush #10
    //   238: bipush #9
    //   240: iconst_0
    //   241: iconst_0
    //   242: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   245: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   248: pop
    //   249: aload_1
    //   250: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   253: new net/minecraft/world/phys/Vec3
    //   256: dup
    //   257: aload_1
    //   258: instanceof net/minecraft/world/entity/Mob
    //   261: ifeq -> 278
    //   264: aload_1
    //   265: checkcast net/minecraft/world/entity/Mob
    //   268: astore #32
    //   270: aload #32
    //   272: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   275: goto -> 279
    //   278: aconst_null
    //   279: invokevirtual m_20185_ : ()D
    //   282: aload_1
    //   283: instanceof net/minecraft/world/entity/Mob
    //   286: ifeq -> 303
    //   289: aload_1
    //   290: checkcast net/minecraft/world/entity/Mob
    //   293: astore #33
    //   295: aload #33
    //   297: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   300: goto -> 304
    //   303: aconst_null
    //   304: invokevirtual m_20186_ : ()D
    //   307: aload_1
    //   308: instanceof net/minecraft/world/entity/Mob
    //   311: ifeq -> 328
    //   314: aload_1
    //   315: checkcast net/minecraft/world/entity/Mob
    //   318: astore #32
    //   320: aload #32
    //   322: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   325: goto -> 329
    //   328: aconst_null
    //   329: invokevirtual m_20206_ : ()F
    //   332: f2d
    //   333: ldc2_w 0.5
    //   336: dmul
    //   337: dadd
    //   338: aload_1
    //   339: instanceof net/minecraft/world/entity/Mob
    //   342: ifeq -> 359
    //   345: aload_1
    //   346: checkcast net/minecraft/world/entity/Mob
    //   349: astore #32
    //   351: aload #32
    //   353: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   356: goto -> 360
    //   359: aconst_null
    //   360: invokevirtual m_20189_ : ()D
    //   363: invokespecial <init> : (DDD)V
    //   366: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   369: aload_1
    //   370: invokevirtual m_146908_ : ()F
    //   373: ldc 90.0
    //   375: fadd
    //   376: f2d
    //   377: invokestatic toRadians : (D)D
    //   380: dstore #11
    //   382: aload_1
    //   383: invokevirtual m_146909_ : ()F
    //   386: f2d
    //   387: invokestatic toRadians : (D)D
    //   390: dstore #13
    //   392: aload_1
    //   393: invokevirtual m_20185_ : ()D
    //   396: dload #11
    //   398: invokestatic cos : (D)D
    //   401: dload #13
    //   403: invokestatic cos : (D)D
    //   406: dmul
    //   407: ldc2_w 1.5
    //   410: aload_1
    //   411: invokevirtual m_20205_ : ()F
    //   414: f2d
    //   415: dadd
    //   416: dmul
    //   417: dadd
    //   418: dstore #5
    //   420: aload_1
    //   421: invokevirtual m_20186_ : ()D
    //   424: aload_1
    //   425: invokevirtual m_20206_ : ()F
    //   428: f2d
    //   429: ldc2_w 0.6
    //   432: dmul
    //   433: dadd
    //   434: dload #13
    //   436: invokestatic sin : (D)D
    //   439: ldc2_w -1.0
    //   442: dmul
    //   443: ldc2_w 1.5
    //   446: aload_1
    //   447: invokevirtual m_20205_ : ()F
    //   450: f2d
    //   451: dadd
    //   452: dmul
    //   453: dadd
    //   454: dstore #7
    //   456: aload_1
    //   457: invokevirtual m_20189_ : ()D
    //   460: dload #11
    //   462: invokestatic sin : (D)D
    //   465: dload #13
    //   467: invokestatic cos : (D)D
    //   470: dmul
    //   471: ldc2_w 1.5
    //   474: aload_1
    //   475: invokevirtual m_20205_ : ()F
    //   478: f2d
    //   479: dadd
    //   480: dmul
    //   481: dadd
    //   482: dstore #9
    //   484: aload_1
    //   485: instanceof net/minecraft/world/entity/Mob
    //   488: ifeq -> 505
    //   491: aload_1
    //   492: checkcast net/minecraft/world/entity/Mob
    //   495: astore #31
    //   497: aload #31
    //   499: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   502: goto -> 506
    //   505: aconst_null
    //   506: instanceof net/minecraft/world/entity/LivingEntity
    //   509: ifeq -> 708
    //   512: aload_1
    //   513: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   516: ldc 'PRESS_Z'
    //   518: iconst_0
    //   519: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   522: aload_0
    //   523: aload_1
    //   524: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   527: ldc2_w 8.0
    //   530: dcmpl
    //   531: ifle -> 682
    //   534: aload_1
    //   535: instanceof net/minecraft/world/entity/Mob
    //   538: ifeq -> 555
    //   541: aload_1
    //   542: checkcast net/minecraft/world/entity/Mob
    //   545: astore #32
    //   547: aload #32
    //   549: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   552: goto -> 556
    //   555: aconst_null
    //   556: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   559: ldc 'skill'
    //   561: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   564: dconst_0
    //   565: dcmpl
    //   566: ifeq -> 672
    //   569: aload_1
    //   570: instanceof net/minecraft/world/entity/Mob
    //   573: ifeq -> 590
    //   576: aload_1
    //   577: checkcast net/minecraft/world/entity/Mob
    //   580: astore #33
    //   582: aload #33
    //   584: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   587: goto -> 591
    //   590: aconst_null
    //   591: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   594: ldc 'skill'
    //   596: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   599: dconst_0
    //   600: dcmpl
    //   601: ifeq -> 637
    //   604: aload_1
    //   605: instanceof net/minecraft/world/entity/Mob
    //   608: ifeq -> 625
    //   611: aload_1
    //   612: checkcast net/minecraft/world/entity/Mob
    //   615: astore #34
    //   617: aload #34
    //   619: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   622: goto -> 626
    //   625: aconst_null
    //   626: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   629: ldc 'attack'
    //   631: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   634: ifne -> 672
    //   637: aload_1
    //   638: instanceof net/minecraft/world/entity/Mob
    //   641: ifeq -> 658
    //   644: aload_1
    //   645: checkcast net/minecraft/world/entity/Mob
    //   648: astore #35
    //   650: aload #35
    //   652: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   655: goto -> 659
    //   658: aconst_null
    //   659: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   662: ldc 'Damage'
    //   664: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   667: dconst_0
    //   668: dcmpl
    //   669: ifne -> 682
    //   672: aload_1
    //   673: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   676: ldc 'PRESS_Z'
    //   678: iconst_1
    //   679: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   682: aload_1
    //   683: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   686: ldc 'cnt6'
    //   688: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   691: ldc2_w 5.0
    //   694: dcmpl
    //   695: iflt -> 708
    //   698: aload_1
    //   699: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   702: ldc 'PRESS_Z'
    //   704: iconst_0
    //   705: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   708: aload_1
    //   709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   712: ldc 'PRESS_Z'
    //   714: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   717: ifeq -> 744
    //   720: aload_1
    //   721: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   724: ldc 'cnt1'
    //   726: aload_1
    //   727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   730: ldc 'cnt1'
    //   732: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   735: ldc2_w 4.0
    //   738: invokestatic min : (DD)D
    //   741: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   744: aload_1
    //   745: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   748: ldc 'cnt6'
    //   750: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   753: ldc2_w 5.0
    //   756: dcmpl
    //   757: iflt -> 804
    //   760: aload_0
    //   761: instanceof net/minecraft/server/level/ServerLevel
    //   764: ifeq -> 801
    //   767: aload_0
    //   768: checkcast net/minecraft/server/level/ServerLevel
    //   771: astore #31
    //   773: aload #31
    //   775: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   778: dload #5
    //   780: dload #7
    //   782: dload #9
    //   784: iconst_2
    //   785: ldc2_w 0.1
    //   788: ldc2_w 0.1
    //   791: ldc2_w 0.1
    //   794: ldc2_w 0.25
    //   797: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   800: pop
    //   801: goto -> 1099
    //   804: aload_1
    //   805: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   808: ldc 'cnt6'
    //   810: aload_1
    //   811: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   814: ldc 'cnt6'
    //   816: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   819: ldc2_w 0.1
    //   822: dadd
    //   823: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   826: aload_1
    //   827: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   830: ldc 'cnt6'
    //   832: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   835: ldc2_w 5.0
    //   838: dcmpl
    //   839: iflt -> 1004
    //   842: aload_1
    //   843: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   846: ldc 'cnt6'
    //   848: ldc2_w 5.0
    //   851: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   854: aload_0
    //   855: instanceof net/minecraft/server/level/ServerLevel
    //   858: ifeq -> 896
    //   861: aload_0
    //   862: checkcast net/minecraft/server/level/ServerLevel
    //   865: astore #31
    //   867: aload #31
    //   869: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   872: dload #5
    //   874: dload #7
    //   876: dload #9
    //   878: bipush #10
    //   880: ldc2_w 0.1
    //   883: ldc2_w 0.1
    //   886: ldc2_w 0.1
    //   889: ldc2_w 0.5
    //   892: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   895: pop
    //   896: aload_0
    //   897: instanceof net/minecraft/world/level/Level
    //   900: ifeq -> 1001
    //   903: aload_0
    //   904: checkcast net/minecraft/world/level/Level
    //   907: astore #31
    //   909: aload #31
    //   911: invokevirtual m_5776_ : ()Z
    //   914: ifne -> 962
    //   917: aload #31
    //   919: aconst_null
    //   920: dload #5
    //   922: dload #7
    //   924: dload #9
    //   926: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   929: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   932: new net/minecraft/resources/ResourceLocation
    //   935: dup
    //   936: ldc 'jujutsucraft:ice_generate'
    //   938: invokespecial <init> : (Ljava/lang/String;)V
    //   941: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   946: checkcast net/minecraft/sounds/SoundEvent
    //   949: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   952: ldc 0.5
    //   954: ldc 1.1
    //   956: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   959: goto -> 1001
    //   962: aload #31
    //   964: dload #5
    //   966: dload #7
    //   968: dload #9
    //   970: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   973: new net/minecraft/resources/ResourceLocation
    //   976: dup
    //   977: ldc 'jujutsucraft:ice_generate'
    //   979: invokespecial <init> : (Ljava/lang/String;)V
    //   982: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   987: checkcast net/minecraft/sounds/SoundEvent
    //   990: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   993: ldc 0.5
    //   995: ldc 1.1
    //   997: iconst_0
    //   998: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1001: goto -> 1045
    //   1004: aload_0
    //   1005: instanceof net/minecraft/server/level/ServerLevel
    //   1008: ifeq -> 1045
    //   1011: aload_0
    //   1012: checkcast net/minecraft/server/level/ServerLevel
    //   1015: astore #31
    //   1017: aload #31
    //   1019: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1022: dload #5
    //   1024: dload #7
    //   1026: dload #9
    //   1028: iconst_2
    //   1029: ldc2_w 0.1
    //   1032: ldc2_w 0.1
    //   1035: ldc2_w 0.1
    //   1038: ldc2_w 0.1
    //   1041: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1044: pop
    //   1045: aload_1
    //   1046: instanceof net/minecraft/world/entity/player/Player
    //   1049: ifeq -> 1099
    //   1052: aload_1
    //   1053: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1056: aconst_null
    //   1057: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1060: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1063: dup
    //   1064: invokespecial <init> : ()V
    //   1067: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1070: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1073: getfield PlayerCursePowerChange : D
    //   1076: dconst_1
    //   1077: dsub
    //   1078: dstore #31
    //   1080: aload_1
    //   1081: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1084: aconst_null
    //   1085: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1088: dload #31
    //   1090: aload_1
    //   1091: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1096: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1099: aload_1
    //   1100: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1103: ldc_w 'x_pos'
    //   1106: dload #5
    //   1108: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1111: aload_1
    //   1112: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1115: ldc_w 'y_pos'
    //   1118: dload #7
    //   1120: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1123: aload_1
    //   1124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1127: ldc_w 'z_pos'
    //   1130: dload #9
    //   1132: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1135: aload_1
    //   1136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1139: ldc_w 'x_power'
    //   1142: aload_1
    //   1143: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1146: getfield f_82479_ : D
    //   1149: ldc2_w 3.0
    //   1152: dmul
    //   1153: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1156: aload_1
    //   1157: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1160: ldc_w 'y_power'
    //   1163: aload_1
    //   1164: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1167: getfield f_82480_ : D
    //   1170: ldc2_w 3.0
    //   1173: dmul
    //   1174: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1177: aload_1
    //   1178: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1181: ldc_w 'z_power'
    //   1184: aload_1
    //   1185: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1188: getfield f_82481_ : D
    //   1191: ldc2_w 3.0
    //   1194: dmul
    //   1195: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1198: aload_1
    //   1199: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1202: ldc 'cnt1'
    //   1204: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1207: dconst_1
    //   1208: dcmpl
    //   1209: ifne -> 1816
    //   1212: aload_1
    //   1213: instanceof net/minecraft/world/entity/LivingEntity
    //   1216: ifeq -> 1234
    //   1219: aload_1
    //   1220: checkcast net/minecraft/world/entity/LivingEntity
    //   1223: astore #31
    //   1225: aload #31
    //   1227: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1230: iconst_1
    //   1231: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1234: bipush #40
    //   1236: aload_1
    //   1237: instanceof net/minecraft/world/entity/LivingEntity
    //   1240: ifeq -> 1274
    //   1243: aload_1
    //   1244: checkcast net/minecraft/world/entity/LivingEntity
    //   1247: astore #31
    //   1249: aload #31
    //   1251: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1254: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1257: ifeq -> 1274
    //   1260: aload #31
    //   1262: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1265: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1268: invokevirtual m_19564_ : ()I
    //   1271: goto -> 1275
    //   1274: iconst_0
    //   1275: iconst_4
    //   1276: imul
    //   1277: iadd
    //   1278: i2d
    //   1279: dstore #27
    //   1281: aload_0
    //   1282: instanceof net/minecraft/server/level/ServerLevel
    //   1285: ifeq -> 1715
    //   1288: aload_0
    //   1289: checkcast net/minecraft/server/level/ServerLevel
    //   1292: astore #31
    //   1294: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ICE_SPEAR : Lnet/minecraftforge/registries/RegistryObject;
    //   1297: invokevirtual get : ()Ljava/lang/Object;
    //   1300: checkcast net/minecraft/world/entity/EntityType
    //   1303: aload #31
    //   1305: aconst_null
    //   1306: aconst_null
    //   1307: dload #5
    //   1309: dload #7
    //   1311: dload #9
    //   1313: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1316: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1319: iconst_0
    //   1320: iconst_0
    //   1321: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1324: astore #32
    //   1326: aload #32
    //   1328: ifnull -> 1715
    //   1331: aload #32
    //   1333: aload_0
    //   1334: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1339: invokeinterface m_188501_ : ()F
    //   1344: ldc_w 360.0
    //   1347: fmul
    //   1348: invokevirtual m_146922_ : (F)V
    //   1351: aload_1
    //   1352: aload #32
    //   1354: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1357: aload #32
    //   1359: astore #33
    //   1361: aload #33
    //   1363: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1366: invokevirtual m_5776_ : ()Z
    //   1369: ifne -> 1464
    //   1372: aload #33
    //   1374: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1377: ifnull -> 1464
    //   1380: aload #33
    //   1382: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1385: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1388: new net/minecraft/commands/CommandSourceStack
    //   1391: dup
    //   1392: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1395: aload #33
    //   1397: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1400: aload #33
    //   1402: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1405: aload #33
    //   1407: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1410: instanceof net/minecraft/server/level/ServerLevel
    //   1413: ifeq -> 1427
    //   1416: aload #33
    //   1418: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1421: checkcast net/minecraft/server/level/ServerLevel
    //   1424: goto -> 1428
    //   1427: aconst_null
    //   1428: iconst_4
    //   1429: aload #33
    //   1431: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1434: invokeinterface getString : ()Ljava/lang/String;
    //   1439: aload #33
    //   1441: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1444: aload #33
    //   1446: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1449: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1452: aload #33
    //   1454: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1457: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1460: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1463: pop
    //   1464: aload #32
    //   1466: astore #33
    //   1468: aload #33
    //   1470: aload_1
    //   1471: invokevirtual m_146908_ : ()F
    //   1474: invokevirtual m_146922_ : (F)V
    //   1477: aload #33
    //   1479: aload_1
    //   1480: invokevirtual m_146909_ : ()F
    //   1483: invokevirtual m_146926_ : (F)V
    //   1486: aload #33
    //   1488: aload #33
    //   1490: invokevirtual m_146908_ : ()F
    //   1493: invokevirtual m_5618_ : (F)V
    //   1496: aload #33
    //   1498: aload #33
    //   1500: invokevirtual m_146908_ : ()F
    //   1503: invokevirtual m_5616_ : (F)V
    //   1506: aload #33
    //   1508: aload #33
    //   1510: invokevirtual m_146908_ : ()F
    //   1513: putfield f_19859_ : F
    //   1516: aload #33
    //   1518: aload #33
    //   1520: invokevirtual m_146909_ : ()F
    //   1523: putfield f_19860_ : F
    //   1526: aload #33
    //   1528: instanceof net/minecraft/world/entity/LivingEntity
    //   1531: ifeq -> 1561
    //   1534: aload #33
    //   1536: checkcast net/minecraft/world/entity/LivingEntity
    //   1539: astore #34
    //   1541: aload #34
    //   1543: aload #34
    //   1545: invokevirtual m_146908_ : ()F
    //   1548: putfield f_20884_ : F
    //   1551: aload #34
    //   1553: aload #34
    //   1555: invokevirtual m_146908_ : ()F
    //   1558: putfield f_20886_ : F
    //   1561: aload #32
    //   1563: instanceof net/minecraft/world/entity/LivingEntity
    //   1566: ifeq -> 1603
    //   1569: aload #32
    //   1571: checkcast net/minecraft/world/entity/LivingEntity
    //   1574: astore #33
    //   1576: aload #33
    //   1578: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1581: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1584: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1587: ifeq -> 1603
    //   1590: aload #33
    //   1592: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1595: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1598: dload #27
    //   1600: invokevirtual m_22100_ : (D)V
    //   1603: aload #32
    //   1605: instanceof net/minecraft/world/entity/LivingEntity
    //   1608: ifeq -> 1626
    //   1611: aload #32
    //   1613: checkcast net/minecraft/world/entity/LivingEntity
    //   1616: astore #33
    //   1618: aload #33
    //   1620: dload #27
    //   1622: d2f
    //   1623: invokevirtual m_21153_ : (F)V
    //   1626: aload #32
    //   1628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1631: ldc_w 'move'
    //   1634: dconst_1
    //   1635: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1638: aload #32
    //   1640: instanceof net/mcreator/jujutsucraft/entity/IceSpearEntity
    //   1643: ifeq -> 1654
    //   1646: aload #32
    //   1648: ldc_w 'act1'
    //   1651: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   1654: aload #32
    //   1656: instanceof net/minecraft/world/entity/LivingEntity
    //   1659: ifeq -> 1707
    //   1662: aload #32
    //   1664: checkcast net/minecraft/world/entity/LivingEntity
    //   1667: astore #33
    //   1669: aload #33
    //   1671: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1674: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1677: invokevirtual get : ()Ljava/lang/Object;
    //   1680: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1683: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1686: ifeq -> 1707
    //   1689: aload #33
    //   1691: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1694: invokevirtual get : ()Ljava/lang/Object;
    //   1697: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1700: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1703: dconst_1
    //   1704: invokevirtual m_22100_ : (D)V
    //   1707: aload #31
    //   1709: aload #32
    //   1711: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1714: pop
    //   1715: aload_0
    //   1716: instanceof net/minecraft/world/level/Level
    //   1719: ifeq -> 1816
    //   1722: aload_0
    //   1723: checkcast net/minecraft/world/level/Level
    //   1726: astore #31
    //   1728: aload #31
    //   1730: invokevirtual m_5776_ : ()Z
    //   1733: ifne -> 1779
    //   1736: aload #31
    //   1738: aconst_null
    //   1739: dload #5
    //   1741: dload #7
    //   1743: dload #9
    //   1745: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1748: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1751: new net/minecraft/resources/ResourceLocation
    //   1754: dup
    //   1755: ldc 'jujutsucraft:ice_generate'
    //   1757: invokespecial <init> : (Ljava/lang/String;)V
    //   1760: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1765: checkcast net/minecraft/sounds/SoundEvent
    //   1768: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1771: fconst_1
    //   1772: fconst_1
    //   1773: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1776: goto -> 1816
    //   1779: aload #31
    //   1781: dload #5
    //   1783: dload #7
    //   1785: dload #9
    //   1787: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1790: new net/minecraft/resources/ResourceLocation
    //   1793: dup
    //   1794: ldc 'jujutsucraft:ice_generate'
    //   1796: invokespecial <init> : (Ljava/lang/String;)V
    //   1799: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1804: checkcast net/minecraft/sounds/SoundEvent
    //   1807: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1810: fconst_1
    //   1811: fconst_1
    //   1812: iconst_0
    //   1813: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1816: aload_1
    //   1817: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1820: ldc 'cnt1'
    //   1822: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1825: ldc2_w 5.0
    //   1828: dcmpl
    //   1829: ifle -> 1957
    //   1832: aload_1
    //   1833: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1836: ldc 'cnt1'
    //   1838: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1841: ldc2_w 6.0
    //   1844: dcmpl
    //   1845: ifne -> 1928
    //   1848: aload_1
    //   1849: instanceof net/minecraft/world/entity/LivingEntity
    //   1852: ifeq -> 1870
    //   1855: aload_1
    //   1856: checkcast net/minecraft/world/entity/LivingEntity
    //   1859: astore #31
    //   1861: aload #31
    //   1863: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1866: iconst_1
    //   1867: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1870: aload_1
    //   1871: instanceof net/minecraft/world/entity/LivingEntity
    //   1874: ifeq -> 1923
    //   1877: aload_1
    //   1878: checkcast net/minecraft/world/entity/LivingEntity
    //   1881: astore #31
    //   1883: aload #31
    //   1885: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1888: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1891: invokevirtual get : ()Ljava/lang/Object;
    //   1894: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1897: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1900: ifeq -> 1923
    //   1903: aload #31
    //   1905: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1908: invokevirtual get : ()Ljava/lang/Object;
    //   1911: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1914: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1917: ldc2_w -4.0
    //   1920: invokevirtual m_22100_ : (D)V
    //   1923: aload_0
    //   1924: aload_1
    //   1925: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1928: aload_1
    //   1929: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1932: ldc 'cnt1'
    //   1934: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1937: ldc2_w 12.0
    //   1940: dcmpl
    //   1941: ifle -> 2015
    //   1944: aload_1
    //   1945: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1948: ldc 'skill'
    //   1950: dconst_0
    //   1951: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1954: goto -> 2015
    //   1957: aload_1
    //   1958: instanceof net/minecraft/world/entity/LivingEntity
    //   1961: ifeq -> 2010
    //   1964: aload_1
    //   1965: checkcast net/minecraft/world/entity/LivingEntity
    //   1968: astore #31
    //   1970: aload #31
    //   1972: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1975: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1978: invokevirtual get : ()Ljava/lang/Object;
    //   1981: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1984: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1987: ifeq -> 2010
    //   1990: aload #31
    //   1992: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1995: invokevirtual get : ()Ljava/lang/Object;
    //   1998: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2001: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2004: ldc2_w -4.0
    //   2007: invokevirtual m_22100_ : (D)V
    //   2010: aload_0
    //   2011: aload_1
    //   2012: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2015: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #34	-> 0
    //   #35	-> 4
    //   #36	-> 5
    //   #37	-> 7
    //   #38	-> 9
    //   #39	-> 12
    //   #40	-> 15
    //   #41	-> 18
    //   #42	-> 21
    //   #43	-> 24
    //   #44	-> 27
    //   #45	-> 30
    //   #46	-> 33
    //   #47	-> 36
    //   #48	-> 39
    //   #49	-> 42
    //   #50	-> 45
    //   #51	-> 48
    //   #52	-> 51
    //   #53	-> 71
    //   #54	-> 95
    //   #55	-> 116
    //   #56	-> 140
    //   #57	-> 175
    //   #58	-> 203
    //   #59	-> 227
    //   #60	-> 249
    //   #61	-> 257
    //   #62	-> 282
    //   #63	-> 338
    //   #60	-> 366
    //   #65	-> 369
    //   #66	-> 382
    //   #67	-> 392
    //   #68	-> 420
    //   #69	-> 456
    //   #70	-> 484
    //   #71	-> 512
    //   #72	-> 522
    //   #73	-> 534
    //   #74	-> 569
    //   #75	-> 604
    //   #76	-> 637
    //   #77	-> 672
    //   #80	-> 682
    //   #81	-> 698
    //   #84	-> 708
    //   #85	-> 720
    //   #87	-> 744
    //   #88	-> 760
    //   #89	-> 773
    //   #91	-> 804
    //   #92	-> 826
    //   #93	-> 842
    //   #94	-> 854
    //   #95	-> 867
    //   #96	-> 896
    //   #97	-> 909
    //   #98	-> 917
    //   #100	-> 962
    //   #104	-> 1004
    //   #105	-> 1017
    //   #107	-> 1045
    //   #109	-> 1052
    //   #110	-> 1080
    //   #117	-> 1099
    //   #118	-> 1111
    //   #119	-> 1123
    //   #120	-> 1135
    //   #121	-> 1156
    //   #122	-> 1177
    //   #123	-> 1198
    //   #124	-> 1212
    //   #125	-> 1225
    //   #126	-> 1234
    //   #127	-> 1281
    //   #128	-> 1294
    //   #129	-> 1326
    //   #130	-> 1331
    //   #131	-> 1351
    //   #133	-> 1357
    //   #134	-> 1361
    //   #135	-> 1380
    //   #136	-> 1431
    //   #135	-> 1460
    //   #140	-> 1464
    //   #141	-> 1468
    //   #142	-> 1477
    //   #143	-> 1486
    //   #144	-> 1496
    //   #145	-> 1506
    //   #146	-> 1516
    //   #147	-> 1526
    //   #148	-> 1541
    //   #149	-> 1551
    //   #152	-> 1561
    //   #153	-> 1590
    //   #154	-> 1603
    //   #155	-> 1618
    //   #156	-> 1626
    //   #157	-> 1638
    //   #158	-> 1646
    //   #160	-> 1654
    //   #161	-> 1689
    //   #162	-> 1707
    //   #165	-> 1715
    //   #166	-> 1728
    //   #167	-> 1736
    //   #169	-> 1779
    //   #173	-> 1816
    //   #174	-> 1832
    //   #175	-> 1848
    //   #176	-> 1861
    //   #177	-> 1870
    //   #178	-> 1903
    //   #179	-> 1923
    //   #181	-> 1928
    //   #182	-> 1944
    //   #185	-> 1957
    //   #186	-> 1990
    //   #187	-> 2010
    //   #189	-> 2015
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   84	32	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   129	46	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   188	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   216	33	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   270	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   295	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   320	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   351	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   497	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   547	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   582	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   617	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   650	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   773	28	31	_level	Lnet/minecraft/server/level/ServerLevel;
    //   867	29	31	_level	Lnet/minecraft/server/level/ServerLevel;
    //   909	92	31	_level	Lnet/minecraft/world/level/Level;
    //   1017	28	31	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1080	19	31	_setval	D
    //   1225	9	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1249	25	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1361	103	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1541	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1468	93	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1576	27	33	_livingEntity73	Lnet/minecraft/world/entity/LivingEntity;
    //   1618	8	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1669	38	33	_livingEntity81	Lnet/minecraft/world/entity/LivingEntity;
    //   1326	389	32	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1294	421	31	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1728	88	31	_level	Lnet/minecraft/world/level/Level;
    //   1861	9	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1883	40	31	_livingEntity87	Lnet/minecraft/world/entity/LivingEntity;
    //   1970	40	31	_livingEntity90	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2016	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2016	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2009	2	logic_a	Z
    //   9	2007	3	logic_b	Z
    //   12	2004	4	strong	Z
    //   15	2001	5	x_pos	D
    //   18	1998	7	y_pos	D
    //   21	1995	9	z_pos	D
    //   24	1992	11	yaw	D
    //   27	1989	13	picth	D
    //   30	1986	15	num1	D
    //   33	1983	17	range	D
    //   36	1980	19	num2	D
    //   39	1977	21	num3	D
    //   42	1974	23	CNT6	D
    //   45	1971	25	range_2	D
    //   48	1968	27	HP	D
    //   51	1965	29	pitch	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\IceSpearSkillProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */