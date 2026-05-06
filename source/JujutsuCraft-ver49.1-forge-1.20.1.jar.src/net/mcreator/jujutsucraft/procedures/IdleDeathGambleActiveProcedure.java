package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class IdleDeathGambleActiveProcedure {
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
    //   25: dconst_0
    //   26: dstore #16
    //   28: dconst_0
    //   29: dstore #18
    //   31: dconst_0
    //   32: dstore #20
    //   34: dconst_0
    //   35: dstore #22
    //   37: dconst_0
    //   38: dstore #24
    //   40: dconst_0
    //   41: dstore #26
    //   43: dconst_0
    //   44: dstore #28
    //   46: aload_0
    //   47: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   50: getfield DomainExpansionRadius : D
    //   53: ldc2_w 2.0
    //   56: dmul
    //   57: dstore #4
    //   59: aload_1
    //   60: instanceof net/minecraft/world/entity/LivingEntity
    //   63: ifeq -> 110
    //   66: aload_1
    //   67: checkcast net/minecraft/world/entity/LivingEntity
    //   70: astore #30
    //   72: aload #30
    //   74: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   77: invokevirtual get : ()Ljava/lang/Object;
    //   80: checkcast net/minecraft/world/effect/MobEffect
    //   83: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   86: ifeq -> 110
    //   89: aload #30
    //   91: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   94: invokevirtual get : ()Ljava/lang/Object;
    //   97: checkcast net/minecraft/world/effect/MobEffect
    //   100: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   103: invokevirtual m_19557_ : ()I
    //   106: i2d
    //   107: goto -> 111
    //   110: dconst_0
    //   111: dstore #8
    //   113: aload_1
    //   114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   117: ldc 'Failed'
    //   119: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   122: ifne -> 3012
    //   125: aload_1
    //   126: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   129: ldc 'Reserve'
    //   131: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   134: dconst_0
    //   135: dcmpl
    //   136: ifeq -> 189
    //   139: aload_1
    //   140: instanceof net/minecraft/world/entity/LivingEntity
    //   143: ifeq -> 189
    //   146: aload_1
    //   147: checkcast net/minecraft/world/entity/LivingEntity
    //   150: astore #30
    //   152: aload #30
    //   154: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   157: invokevirtual m_5776_ : ()Z
    //   160: ifne -> 189
    //   163: aload #30
    //   165: new net/minecraft/world/effect/MobEffectInstance
    //   168: dup
    //   169: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   172: invokevirtual get : ()Ljava/lang/Object;
    //   175: checkcast net/minecraft/world/effect/MobEffect
    //   178: iconst_2
    //   179: iconst_0
    //   180: iconst_0
    //   181: iconst_0
    //   182: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   185: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   188: pop
    //   189: aload_1
    //   190: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   193: ldc 'skill'
    //   195: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   198: dconst_0
    //   199: dcmpl
    //   200: ifne -> 1664
    //   203: aload_1
    //   204: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   207: ldc 'Reserve'
    //   209: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   212: dconst_0
    //   213: dcmpl
    //   214: ifle -> 1556
    //   217: aload_1
    //   218: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   221: ldc 'NameRanged'
    //   223: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   226: dconst_0
    //   227: dcmpl
    //   228: ifne -> 243
    //   231: aload_1
    //   232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   235: ldc 'NameRanged'
    //   237: invokestatic random : ()D
    //   240: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   243: aload_1
    //   244: invokevirtual m_146908_ : ()F
    //   247: f2d
    //   248: dstore #14
    //   250: aload_1
    //   251: invokevirtual m_146909_ : ()F
    //   254: f2d
    //   255: dstore #22
    //   257: aload_1
    //   258: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   261: ldc 'x_pos_doma'
    //   263: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   266: dstore #18
    //   268: aload_1
    //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   272: ldc 'y_pos_doma'
    //   274: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   277: dstore #10
    //   279: aload_1
    //   280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   283: ldc 'z_pos_doma'
    //   285: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   288: dstore_2
    //   289: dload #18
    //   291: dload #10
    //   293: dload_2
    //   294: aload_1
    //   295: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   298: dload #10
    //   300: ldc2_w 2.0
    //   303: dadd
    //   304: dstore #24
    //   306: aload_1
    //   307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   310: ldc 'Reserve'
    //   312: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   315: dstore #16
    //   317: dload #16
    //   319: ldc2_w 5.0
    //   322: dcmpg
    //   323: ifge -> 344
    //   326: invokestatic random : ()D
    //   329: dload #16
    //   331: ldc2_w 0.05
    //   334: dmul
    //   335: dcmpg
    //   336: ifge -> 344
    //   339: ldc2_w 13.0
    //   342: dstore #16
    //   344: iconst_0
    //   345: istore #30
    //   347: iload #30
    //   349: iconst_3
    //   350: if_icmpge -> 1306
    //   353: dload #20
    //   355: dconst_1
    //   356: dadd
    //   357: dstore #20
    //   359: dload #20
    //   361: dconst_1
    //   362: dcmpl
    //   363: ifne -> 372
    //   366: dconst_0
    //   367: dstore #28
    //   369: goto -> 403
    //   372: dload #20
    //   374: ldc2_w 2.0
    //   377: dcmpl
    //   378: ifne -> 389
    //   381: ldc2_w 90.0
    //   384: dstore #28
    //   386: goto -> 403
    //   389: dload #20
    //   391: ldc2_w 3.0
    //   394: dcmpl
    //   395: ifne -> 403
    //   398: ldc2_w -90.0
    //   401: dstore #28
    //   403: dload #18
    //   405: aload_1
    //   406: invokevirtual m_146908_ : ()F
    //   409: ldc 90.0
    //   411: fadd
    //   412: f2d
    //   413: invokestatic toRadians : (D)D
    //   416: invokestatic cos : (D)D
    //   419: dload #4
    //   421: ldc2_w 0.5
    //   424: dmul
    //   425: ldc2_w 8.0
    //   428: dsub
    //   429: dmul
    //   430: dadd
    //   431: aload_1
    //   432: invokevirtual m_146908_ : ()F
    //   435: ldc 90.0
    //   437: fadd
    //   438: f2d
    //   439: dload #28
    //   441: dadd
    //   442: invokestatic toRadians : (D)D
    //   445: invokestatic cos : (D)D
    //   448: ldc2_w 4.5
    //   451: dload #28
    //   453: invokestatic abs : (D)D
    //   456: invokestatic min : (DD)D
    //   459: dmul
    //   460: dadd
    //   461: dstore #6
    //   463: dload_2
    //   464: aload_1
    //   465: invokevirtual m_146908_ : ()F
    //   468: ldc 90.0
    //   470: fadd
    //   471: f2d
    //   472: invokestatic toRadians : (D)D
    //   475: invokestatic sin : (D)D
    //   478: dload #4
    //   480: ldc2_w 0.5
    //   483: dmul
    //   484: ldc2_w 8.0
    //   487: dsub
    //   488: dmul
    //   489: dadd
    //   490: aload_1
    //   491: invokevirtual m_146908_ : ()F
    //   494: ldc 90.0
    //   496: fadd
    //   497: f2d
    //   498: dload #28
    //   500: dadd
    //   501: invokestatic toRadians : (D)D
    //   504: invokestatic sin : (D)D
    //   507: ldc2_w 4.5
    //   510: dload #28
    //   512: invokestatic abs : (D)D
    //   515: invokestatic min : (DD)D
    //   518: dmul
    //   519: dadd
    //   520: dstore #12
    //   522: aload_0
    //   523: instanceof net/minecraft/world/level/Level
    //   526: ifeq -> 625
    //   529: aload_0
    //   530: checkcast net/minecraft/world/level/Level
    //   533: astore #31
    //   535: aload #31
    //   537: invokevirtual m_5776_ : ()Z
    //   540: ifne -> 587
    //   543: aload #31
    //   545: aconst_null
    //   546: dload #6
    //   548: dload #24
    //   550: dload #12
    //   552: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   555: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   558: new net/minecraft/resources/ResourceLocation
    //   561: dup
    //   562: ldc 'jujutsucraft:gacon'
    //   564: invokespecial <init> : (Ljava/lang/String;)V
    //   567: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   572: checkcast net/minecraft/sounds/SoundEvent
    //   575: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   578: ldc 5.0
    //   580: fconst_1
    //   581: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   584: goto -> 625
    //   587: aload #31
    //   589: dload #6
    //   591: dload #24
    //   593: dload #12
    //   595: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   598: new net/minecraft/resources/ResourceLocation
    //   601: dup
    //   602: ldc 'jujutsucraft:gacon'
    //   604: invokespecial <init> : (Ljava/lang/String;)V
    //   607: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   612: checkcast net/minecraft/sounds/SoundEvent
    //   615: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   618: ldc 5.0
    //   620: fconst_1
    //   621: iconst_0
    //   622: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   625: aload_0
    //   626: instanceof net/minecraft/server/level/ServerLevel
    //   629: ifeq -> 1300
    //   632: aload_0
    //   633: checkcast net/minecraft/server/level/ServerLevel
    //   636: astore #31
    //   638: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.SLOT : Lnet/minecraftforge/registries/RegistryObject;
    //   641: invokevirtual get : ()Ljava/lang/Object;
    //   644: checkcast net/minecraft/world/entity/EntityType
    //   647: aload #31
    //   649: aconst_null
    //   650: aconst_null
    //   651: dload #6
    //   653: dload #24
    //   655: dload #12
    //   657: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   660: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   663: iconst_0
    //   664: iconst_0
    //   665: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   668: astore #32
    //   670: aload #32
    //   672: ifnull -> 1300
    //   675: aload #32
    //   677: aload_0
    //   678: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   683: invokeinterface m_188501_ : ()F
    //   688: ldc 360.0
    //   690: fmul
    //   691: invokevirtual m_146922_ : (F)V
    //   694: aload #32
    //   696: astore #33
    //   698: aload #33
    //   700: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   703: invokevirtual m_5776_ : ()Z
    //   706: ifne -> 801
    //   709: aload #33
    //   711: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   714: ifnull -> 801
    //   717: aload #33
    //   719: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   722: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   725: new net/minecraft/commands/CommandSourceStack
    //   728: dup
    //   729: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   732: aload #33
    //   734: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   737: aload #33
    //   739: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   742: aload #33
    //   744: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   747: instanceof net/minecraft/server/level/ServerLevel
    //   750: ifeq -> 764
    //   753: aload #33
    //   755: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   758: checkcast net/minecraft/server/level/ServerLevel
    //   761: goto -> 765
    //   764: aconst_null
    //   765: iconst_4
    //   766: aload #33
    //   768: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   771: invokeinterface getString : ()Ljava/lang/String;
    //   776: aload #33
    //   778: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   781: aload #33
    //   783: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   786: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   789: aload #33
    //   791: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   794: ldc_w 'data merge entity @s {NoAI:1b,Invulnerable:1b}'
    //   797: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   800: pop
    //   801: aload #32
    //   803: astore #33
    //   805: aload #33
    //   807: aload_1
    //   808: invokevirtual m_146908_ : ()F
    //   811: ldc_w 180.0
    //   814: fadd
    //   815: invokevirtual m_146922_ : (F)V
    //   818: aload #33
    //   820: fconst_0
    //   821: invokevirtual m_146926_ : (F)V
    //   824: aload #33
    //   826: aload #33
    //   828: invokevirtual m_146908_ : ()F
    //   831: invokevirtual m_5618_ : (F)V
    //   834: aload #33
    //   836: aload #33
    //   838: invokevirtual m_146908_ : ()F
    //   841: invokevirtual m_5616_ : (F)V
    //   844: aload #33
    //   846: aload #33
    //   848: invokevirtual m_146908_ : ()F
    //   851: putfield f_19859_ : F
    //   854: aload #33
    //   856: aload #33
    //   858: invokevirtual m_146909_ : ()F
    //   861: putfield f_19860_ : F
    //   864: aload #33
    //   866: instanceof net/minecraft/world/entity/LivingEntity
    //   869: ifeq -> 899
    //   872: aload #33
    //   874: checkcast net/minecraft/world/entity/LivingEntity
    //   877: astore #34
    //   879: aload #34
    //   881: aload #34
    //   883: invokevirtual m_146908_ : ()F
    //   886: putfield f_20884_ : F
    //   889: aload #34
    //   891: aload #34
    //   893: invokevirtual m_146908_ : ()F
    //   896: putfield f_20886_ : F
    //   899: aload #32
    //   901: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   904: ldc_w 'NameRanged_ranged'
    //   907: aload_1
    //   908: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   911: ldc 'NameRanged'
    //   913: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   916: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   919: aload #32
    //   921: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   924: ldc_w 'OWNER_UUID'
    //   927: aload_1
    //   928: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   931: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   934: aload #32
    //   936: instanceof net/mcreator/jujutsucraft/entity/SlotEntity
    //   939: ifeq -> 970
    //   942: aload #32
    //   944: checkcast net/mcreator/jujutsucraft/entity/SlotEntity
    //   947: astore #33
    //   949: aload #33
    //   951: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   954: getstatic net/mcreator/jujutsucraft/entity/SlotEntity.DATA_SLOT_MODE : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   957: ldc2_w 4.0
    //   960: dload #20
    //   962: dsub
    //   963: d2i
    //   964: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   967: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   970: aload_1
    //   971: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   974: ldc2_w 4.0
    //   977: dload #20
    //   979: dsub
    //   980: invokestatic round : (D)J
    //   983: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   988: aload #32
    //   990: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   993: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   996: dconst_0
    //   997: dstore #26
    //   999: dload #16
    //   1001: ldc2_w 10.0
    //   1004: dcmpg
    //   1005: ifge -> 1163
    //   1008: dload #16
    //   1010: dconst_0
    //   1011: dcmpl
    //   1012: ifle -> 1087
    //   1015: dload #16
    //   1017: ldc2_w 5.0
    //   1020: dcmpg
    //   1021: ifge -> 1087
    //   1024: dload #16
    //   1026: dconst_1
    //   1027: dsub
    //   1028: ldc2_w 2.0
    //   1031: dmul
    //   1032: dstore #26
    //   1034: aload_1
    //   1035: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1038: ldc_w 'mode_hakari'
    //   1041: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1044: dconst_1
    //   1045: dcmpl
    //   1046: ifeq -> 1066
    //   1049: aload_1
    //   1050: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1053: ldc_w 'mode_hakari'
    //   1056: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1059: ldc2_w 2.0
    //   1062: dcmpl
    //   1063: ifne -> 1074
    //   1066: dload #26
    //   1068: ldc2_w 4.0
    //   1071: dadd
    //   1072: dstore #26
    //   1074: dload #26
    //   1076: ldc2_w 9.0
    //   1079: invokestatic min : (DD)D
    //   1082: dstore #26
    //   1084: goto -> 1101
    //   1087: dload #16
    //   1089: ldc2_w 5.0
    //   1092: dcmpl
    //   1093: iflt -> 1101
    //   1096: ldc2_w 10.0
    //   1099: dstore #26
    //   1101: dload #26
    //   1103: dconst_0
    //   1104: dcmpl
    //   1105: ifle -> 1212
    //   1108: aload #32
    //   1110: instanceof net/minecraft/world/entity/LivingEntity
    //   1113: ifeq -> 1160
    //   1116: aload #32
    //   1118: checkcast net/minecraft/world/entity/LivingEntity
    //   1121: astore #33
    //   1123: aload #33
    //   1125: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1128: invokevirtual m_5776_ : ()Z
    //   1131: ifne -> 1160
    //   1134: aload #33
    //   1136: new net/minecraft/world/effect/MobEffectInstance
    //   1139: dup
    //   1140: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   1143: ldc_w 2147483647
    //   1146: dload #26
    //   1148: dconst_1
    //   1149: dsub
    //   1150: d2i
    //   1151: iconst_0
    //   1152: iconst_0
    //   1153: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1156: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1159: pop
    //   1160: goto -> 1212
    //   1163: aload #32
    //   1165: instanceof net/minecraft/world/entity/LivingEntity
    //   1168: ifeq -> 1212
    //   1171: aload #32
    //   1173: checkcast net/minecraft/world/entity/LivingEntity
    //   1176: astore #33
    //   1178: aload #33
    //   1180: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1183: invokevirtual m_5776_ : ()Z
    //   1186: ifne -> 1212
    //   1189: aload #33
    //   1191: new net/minecraft/world/effect/MobEffectInstance
    //   1194: dup
    //   1195: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   1198: ldc_w 2147483647
    //   1201: bipush #10
    //   1203: iconst_0
    //   1204: iconst_0
    //   1205: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1208: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1211: pop
    //   1212: aload_1
    //   1213: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1216: ldc_w 'mode_hakari'
    //   1219: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1222: dconst_1
    //   1223: dcmpl
    //   1224: ifeq -> 1244
    //   1227: aload_1
    //   1228: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1231: ldc_w 'mode_hakari'
    //   1234: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1237: ldc2_w 10.0
    //   1240: dcmpl
    //   1241: iflt -> 1292
    //   1244: aload #32
    //   1246: instanceof net/minecraft/world/entity/LivingEntity
    //   1249: ifeq -> 1292
    //   1252: aload #32
    //   1254: checkcast net/minecraft/world/entity/LivingEntity
    //   1257: astore #33
    //   1259: aload #33
    //   1261: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1264: invokevirtual m_5776_ : ()Z
    //   1267: ifne -> 1292
    //   1270: aload #33
    //   1272: new net/minecraft/world/effect/MobEffectInstance
    //   1275: dup
    //   1276: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   1279: ldc_w 2147483647
    //   1282: iconst_4
    //   1283: iconst_0
    //   1284: iconst_0
    //   1285: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1288: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1291: pop
    //   1292: aload #31
    //   1294: aload #32
    //   1296: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1299: pop
    //   1300: iinc #30, 1
    //   1303: goto -> 347
    //   1306: aload_1
    //   1307: astore #30
    //   1309: aload #30
    //   1311: dload #14
    //   1313: d2f
    //   1314: invokevirtual m_146922_ : (F)V
    //   1317: aload #30
    //   1319: dload #22
    //   1321: d2f
    //   1322: invokevirtual m_146926_ : (F)V
    //   1325: aload #30
    //   1327: aload #30
    //   1329: invokevirtual m_146908_ : ()F
    //   1332: invokevirtual m_5618_ : (F)V
    //   1335: aload #30
    //   1337: aload #30
    //   1339: invokevirtual m_146908_ : ()F
    //   1342: invokevirtual m_5616_ : (F)V
    //   1345: aload #30
    //   1347: aload #30
    //   1349: invokevirtual m_146908_ : ()F
    //   1352: putfield f_19859_ : F
    //   1355: aload #30
    //   1357: aload #30
    //   1359: invokevirtual m_146909_ : ()F
    //   1362: putfield f_19860_ : F
    //   1365: aload #30
    //   1367: instanceof net/minecraft/world/entity/LivingEntity
    //   1370: ifeq -> 1400
    //   1373: aload #30
    //   1375: checkcast net/minecraft/world/entity/LivingEntity
    //   1378: astore #31
    //   1380: aload #31
    //   1382: aload #31
    //   1384: invokevirtual m_146908_ : ()F
    //   1387: putfield f_20884_ : F
    //   1390: aload #31
    //   1392: aload #31
    //   1394: invokevirtual m_146908_ : ()F
    //   1397: putfield f_20886_ : F
    //   1400: aload_1
    //   1401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1404: ldc 'Reserve'
    //   1406: aload_1
    //   1407: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1410: ldc 'Reserve'
    //   1412: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1415: ldc2_w -1.0
    //   1418: dmul
    //   1419: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1422: aload_1
    //   1423: instanceof net/minecraft/world/entity/LivingEntity
    //   1426: ifeq -> 1553
    //   1429: aload_1
    //   1430: checkcast net/minecraft/world/entity/LivingEntity
    //   1433: astore #30
    //   1435: aload #30
    //   1437: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1440: invokevirtual get : ()Ljava/lang/Object;
    //   1443: checkcast net/minecraft/world/effect/MobEffect
    //   1446: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1449: ifeq -> 1553
    //   1452: aload_1
    //   1453: instanceof net/minecraft/world/entity/LivingEntity
    //   1456: ifeq -> 1553
    //   1459: aload_1
    //   1460: checkcast net/minecraft/world/entity/LivingEntity
    //   1463: astore #31
    //   1465: aload #31
    //   1467: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1470: invokevirtual m_5776_ : ()Z
    //   1473: ifne -> 1553
    //   1476: aload #31
    //   1478: new net/minecraft/world/effect/MobEffectInstance
    //   1481: dup
    //   1482: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1485: invokevirtual get : ()Ljava/lang/Object;
    //   1488: checkcast net/minecraft/world/effect/MobEffect
    //   1491: bipush #100
    //   1493: aload_1
    //   1494: instanceof net/minecraft/world/entity/LivingEntity
    //   1497: ifeq -> 1543
    //   1500: aload_1
    //   1501: checkcast net/minecraft/world/entity/LivingEntity
    //   1504: astore #32
    //   1506: aload #32
    //   1508: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1511: invokevirtual get : ()Ljava/lang/Object;
    //   1514: checkcast net/minecraft/world/effect/MobEffect
    //   1517: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1520: ifeq -> 1543
    //   1523: aload #32
    //   1525: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1528: invokevirtual get : ()Ljava/lang/Object;
    //   1531: checkcast net/minecraft/world/effect/MobEffect
    //   1534: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1537: invokevirtual m_19564_ : ()I
    //   1540: goto -> 1544
    //   1543: iconst_0
    //   1544: iconst_0
    //   1545: iconst_0
    //   1546: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1549: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1552: pop
    //   1553: goto -> 1664
    //   1556: dconst_0
    //   1557: dstore #20
    //   1559: iconst_0
    //   1560: istore #30
    //   1562: iload #30
    //   1564: iconst_3
    //   1565: if_icmpge -> 1664
    //   1568: dload #20
    //   1570: dconst_1
    //   1571: dadd
    //   1572: dstore #20
    //   1574: aload_0
    //   1575: aload_1
    //   1576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1579: dload #20
    //   1581: invokestatic round : (D)J
    //   1584: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1589: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1592: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   1595: instanceof net/minecraft/world/entity/LivingEntity
    //   1598: ifne -> 1658
    //   1601: dconst_0
    //   1602: dstore #28
    //   1604: aload_1
    //   1605: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1608: ldc 'Reserve'
    //   1610: dconst_0
    //   1611: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1614: iconst_0
    //   1615: istore #31
    //   1617: iload #31
    //   1619: iconst_3
    //   1620: if_icmpge -> 1655
    //   1623: dload #28
    //   1625: dconst_1
    //   1626: dadd
    //   1627: dstore #28
    //   1629: aload_1
    //   1630: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1633: dload #20
    //   1635: invokestatic round : (D)J
    //   1638: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1643: ldc_w ''
    //   1646: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1649: iinc #31, 1
    //   1652: goto -> 1617
    //   1655: goto -> 1664
    //   1658: iinc #30, 1
    //   1661: goto -> 1562
    //   1664: aload_1
    //   1665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1668: ldc_w 'mode_hakari'
    //   1671: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1674: ldc2_w 2.0
    //   1677: dcmpl
    //   1678: ifne -> 2373
    //   1681: invokestatic random : ()D
    //   1684: ldc2_w 0.025
    //   1687: dcmpg
    //   1688: ifge -> 2157
    //   1691: invokestatic random : ()D
    //   1694: ldc2_w 360.0
    //   1697: dmul
    //   1698: invokestatic toRadians : (D)D
    //   1701: dstore #20
    //   1703: dload #4
    //   1705: ldc2_w 2.0
    //   1708: ddiv
    //   1709: ldc2_w 4.0
    //   1712: dsub
    //   1713: dstore #28
    //   1715: aload_1
    //   1716: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1719: ldc 'x_pos_doma'
    //   1721: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1724: dload #20
    //   1726: invokestatic sin : (D)D
    //   1729: dload #28
    //   1731: dmul
    //   1732: dadd
    //   1733: dstore #6
    //   1735: aload_1
    //   1736: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1739: ldc 'y_pos_doma'
    //   1741: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1744: ldc2_w 5.0
    //   1747: dadd
    //   1748: dstore #24
    //   1750: aload_1
    //   1751: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1754: ldc 'z_pos_doma'
    //   1756: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1759: dload #20
    //   1761: invokestatic cos : (D)D
    //   1764: dload #28
    //   1766: dmul
    //   1767: dadd
    //   1768: dstore #12
    //   1770: invokestatic random : ()D
    //   1773: ldc2_w 0.25
    //   1776: dcmpg
    //   1777: ifge -> 1870
    //   1780: aload_0
    //   1781: instanceof net/minecraft/server/level/ServerLevel
    //   1784: ifeq -> 1867
    //   1787: aload_0
    //   1788: checkcast net/minecraft/server/level/ServerLevel
    //   1791: astore #30
    //   1793: aload #30
    //   1795: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1798: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1801: new net/minecraft/commands/CommandSourceStack
    //   1804: dup
    //   1805: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1808: new net/minecraft/world/phys/Vec3
    //   1811: dup
    //   1812: dload #6
    //   1814: dload #24
    //   1816: dload #12
    //   1818: invokespecial <init> : (DDD)V
    //   1821: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   1824: aload #30
    //   1826: iconst_4
    //   1827: ldc_w ''
    //   1830: ldc_w ''
    //   1833: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1836: aload #30
    //   1838: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1841: aconst_null
    //   1842: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1845: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   1848: invokestatic random : ()D
    //   1851: ldc2_w 4.0
    //   1854: dmul
    //   1855: invokestatic round : (D)J
    //   1858: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1863: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1866: pop
    //   1867: goto -> 2157
    //   1870: invokestatic random : ()D
    //   1873: ldc2_w 0.25
    //   1876: dcmpg
    //   1877: ifge -> 1970
    //   1880: aload_0
    //   1881: instanceof net/minecraft/server/level/ServerLevel
    //   1884: ifeq -> 1967
    //   1887: aload_0
    //   1888: checkcast net/minecraft/server/level/ServerLevel
    //   1891: astore #30
    //   1893: aload #30
    //   1895: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1898: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1901: new net/minecraft/commands/CommandSourceStack
    //   1904: dup
    //   1905: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1908: new net/minecraft/world/phys/Vec3
    //   1911: dup
    //   1912: dload #6
    //   1914: dload #24
    //   1916: dload #12
    //   1918: invokespecial <init> : (DDD)V
    //   1921: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   1924: aload #30
    //   1926: iconst_4
    //   1927: ldc_w ''
    //   1930: ldc_w ''
    //   1933: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1936: aload #30
    //   1938: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1941: aconst_null
    //   1942: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1945: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   1948: invokestatic random : ()D
    //   1951: ldc2_w 4.0
    //   1954: dmul
    //   1955: invokestatic round : (D)J
    //   1958: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1963: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1966: pop
    //   1967: goto -> 2157
    //   1970: invokestatic random : ()D
    //   1973: ldc2_w 0.25
    //   1976: dcmpg
    //   1977: ifge -> 2070
    //   1980: aload_0
    //   1981: instanceof net/minecraft/server/level/ServerLevel
    //   1984: ifeq -> 2067
    //   1987: aload_0
    //   1988: checkcast net/minecraft/server/level/ServerLevel
    //   1991: astore #30
    //   1993: aload #30
    //   1995: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1998: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2001: new net/minecraft/commands/CommandSourceStack
    //   2004: dup
    //   2005: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2008: new net/minecraft/world/phys/Vec3
    //   2011: dup
    //   2012: dload #6
    //   2014: dload #24
    //   2016: dload #12
    //   2018: invokespecial <init> : (DDD)V
    //   2021: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   2024: aload #30
    //   2026: iconst_4
    //   2027: ldc_w ''
    //   2030: ldc_w ''
    //   2033: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2036: aload #30
    //   2038: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2041: aconst_null
    //   2042: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2045: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   2048: invokestatic random : ()D
    //   2051: ldc2_w 4.0
    //   2054: dmul
    //   2055: invokestatic round : (D)J
    //   2058: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   2063: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2066: pop
    //   2067: goto -> 2157
    //   2070: aload_0
    //   2071: instanceof net/minecraft/server/level/ServerLevel
    //   2074: ifeq -> 2157
    //   2077: aload_0
    //   2078: checkcast net/minecraft/server/level/ServerLevel
    //   2081: astore #30
    //   2083: aload #30
    //   2085: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2088: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2091: new net/minecraft/commands/CommandSourceStack
    //   2094: dup
    //   2095: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2098: new net/minecraft/world/phys/Vec3
    //   2101: dup
    //   2102: dload #6
    //   2104: dload #24
    //   2106: dload #12
    //   2108: invokespecial <init> : (DDD)V
    //   2111: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   2114: aload #30
    //   2116: iconst_4
    //   2117: ldc_w ''
    //   2120: ldc_w ''
    //   2123: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2126: aload #30
    //   2128: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2131: aconst_null
    //   2132: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2135: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   2138: invokestatic random : ()D
    //   2141: ldc2_w 4.0
    //   2144: dmul
    //   2145: invokestatic round : (D)J
    //   2148: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   2153: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2156: pop
    //   2157: aload_0
    //   2158: instanceof net/minecraft/server/level/ServerLevel
    //   2161: ifeq -> 2229
    //   2164: aload_0
    //   2165: checkcast net/minecraft/server/level/ServerLevel
    //   2168: astore #30
    //   2170: aload #30
    //   2172: getstatic net/minecraft/core/particles/ParticleTypes.f_123767_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2175: aload_1
    //   2176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2179: ldc 'x_pos_doma'
    //   2181: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2184: aload_1
    //   2185: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2188: ldc 'y_pos_doma'
    //   2190: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2193: aload_1
    //   2194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2197: ldc 'z_pos_doma'
    //   2199: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2202: bipush #10
    //   2204: dload #4
    //   2206: ldc2_w 0.25
    //   2209: dmul
    //   2210: dload #4
    //   2212: ldc2_w 0.25
    //   2215: dmul
    //   2216: dload #4
    //   2218: ldc2_w 0.25
    //   2221: dmul
    //   2222: ldc2_w 0.1
    //   2225: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2228: pop
    //   2229: aload_0
    //   2230: instanceof net/minecraft/server/level/ServerLevel
    //   2233: ifeq -> 2301
    //   2236: aload_0
    //   2237: checkcast net/minecraft/server/level/ServerLevel
    //   2240: astore #30
    //   2242: aload #30
    //   2244: getstatic net/minecraft/core/particles/ParticleTypes.f_175830_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2247: aload_1
    //   2248: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2251: ldc 'x_pos_doma'
    //   2253: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2256: aload_1
    //   2257: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2260: ldc 'y_pos_doma'
    //   2262: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2265: aload_1
    //   2266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2269: ldc 'z_pos_doma'
    //   2271: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2274: bipush #10
    //   2276: dload #4
    //   2278: ldc2_w 0.25
    //   2281: dmul
    //   2282: dload #4
    //   2284: ldc2_w 0.25
    //   2287: dmul
    //   2288: dload #4
    //   2290: ldc2_w 0.25
    //   2293: dmul
    //   2294: ldc2_w 0.1
    //   2297: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2300: pop
    //   2301: aload_0
    //   2302: instanceof net/minecraft/server/level/ServerLevel
    //   2305: ifeq -> 2373
    //   2308: aload_0
    //   2309: checkcast net/minecraft/server/level/ServerLevel
    //   2312: astore #30
    //   2314: aload #30
    //   2316: getstatic net/minecraft/core/particles/ParticleTypes.f_175827_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2319: aload_1
    //   2320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2323: ldc 'x_pos_doma'
    //   2325: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2328: aload_1
    //   2329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2332: ldc 'y_pos_doma'
    //   2334: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2337: aload_1
    //   2338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2341: ldc 'z_pos_doma'
    //   2343: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2346: bipush #10
    //   2348: dload #4
    //   2350: ldc2_w 0.25
    //   2353: dmul
    //   2354: dload #4
    //   2356: ldc2_w 0.25
    //   2359: dmul
    //   2360: dload #4
    //   2362: ldc2_w 0.25
    //   2365: dmul
    //   2366: ldc2_w 0.1
    //   2369: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2372: pop
    //   2373: aload_1
    //   2374: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2377: ldc_w 'StartDomainAttack'
    //   2380: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2383: ifeq -> 3012
    //   2386: aload_1
    //   2387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2390: ldc_w 'StartDomainAttack'
    //   2393: iconst_0
    //   2394: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2397: new net/minecraft/world/phys/Vec3
    //   2400: dup
    //   2401: aload_1
    //   2402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2405: ldc 'x_pos_doma'
    //   2407: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2410: aload_1
    //   2411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2414: ldc 'y_pos_doma'
    //   2416: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2419: aload_1
    //   2420: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2423: ldc 'z_pos_doma'
    //   2425: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2428: invokespecial <init> : (DDD)V
    //   2431: astore #30
    //   2433: aload_0
    //   2434: ldc net/minecraft/world/entity/Entity
    //   2436: new net/minecraft/world/phys/AABB
    //   2439: dup
    //   2440: aload #30
    //   2442: aload #30
    //   2444: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2447: dload #4
    //   2449: ldc2_w 2.0
    //   2452: ddiv
    //   2453: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2456: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2461: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2466: astore #31
    //   2468: aload #31
    //   2470: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2475: astore #32
    //   2477: aload #32
    //   2479: invokeinterface hasNext : ()Z
    //   2484: ifeq -> 3012
    //   2487: aload #32
    //   2489: invokeinterface next : ()Ljava/lang/Object;
    //   2494: checkcast net/minecraft/world/entity/Entity
    //   2497: astore #33
    //   2499: aload #33
    //   2501: astore #34
    //   2503: aload #34
    //   2505: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2508: invokevirtual m_5776_ : ()Z
    //   2511: ifne -> 2617
    //   2514: aload #34
    //   2516: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2519: ifnull -> 2617
    //   2522: aload #34
    //   2524: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2527: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2530: new net/minecraft/commands/CommandSourceStack
    //   2533: dup
    //   2534: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2537: aload #34
    //   2539: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2542: aload #34
    //   2544: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2547: aload #34
    //   2549: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2552: instanceof net/minecraft/server/level/ServerLevel
    //   2555: ifeq -> 2569
    //   2558: aload #34
    //   2560: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2563: checkcast net/minecraft/server/level/ServerLevel
    //   2566: goto -> 2570
    //   2569: aconst_null
    //   2570: iconst_4
    //   2571: aload #34
    //   2573: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2576: invokeinterface getString : ()Ljava/lang/String;
    //   2581: aload #34
    //   2583: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2586: aload #34
    //   2588: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2591: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2594: aload #34
    //   2596: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2599: ldc_w 'jujutsu.technique.hakari1'
    //   2602: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2605: invokevirtual getString : ()Ljava/lang/String;
    //   2608: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2613: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2616: pop
    //   2617: aload_1
    //   2618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2621: ldc_w 'mode_hakari'
    //   2624: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2627: dconst_0
    //   2628: dcmpl
    //   2629: ifne -> 2753
    //   2632: aload #33
    //   2634: astore #34
    //   2636: aload #34
    //   2638: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2641: invokevirtual m_5776_ : ()Z
    //   2644: ifne -> 2750
    //   2647: aload #34
    //   2649: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2652: ifnull -> 2750
    //   2655: aload #34
    //   2657: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2660: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2663: new net/minecraft/commands/CommandSourceStack
    //   2666: dup
    //   2667: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2670: aload #34
    //   2672: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2675: aload #34
    //   2677: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2680: aload #34
    //   2682: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2685: instanceof net/minecraft/server/level/ServerLevel
    //   2688: ifeq -> 2702
    //   2691: aload #34
    //   2693: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2696: checkcast net/minecraft/server/level/ServerLevel
    //   2699: goto -> 2703
    //   2702: aconst_null
    //   2703: iconst_4
    //   2704: aload #34
    //   2706: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2709: invokeinterface getString : ()Ljava/lang/String;
    //   2714: aload #34
    //   2716: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2719: aload #34
    //   2721: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2724: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2727: aload #34
    //   2729: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2732: ldc_w 'jujutsu.technique.hakari2'
    //   2735: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2738: invokevirtual getString : ()Ljava/lang/String;
    //   2741: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2746: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2749: pop
    //   2750: goto -> 3009
    //   2753: aload_1
    //   2754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2757: ldc_w 'mode_hakari'
    //   2760: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2763: ldc2_w 2.0
    //   2766: dcmpl
    //   2767: ifne -> 2891
    //   2770: aload #33
    //   2772: astore #34
    //   2774: aload #34
    //   2776: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2779: invokevirtual m_5776_ : ()Z
    //   2782: ifne -> 2888
    //   2785: aload #34
    //   2787: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2790: ifnull -> 2888
    //   2793: aload #34
    //   2795: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2798: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2801: new net/minecraft/commands/CommandSourceStack
    //   2804: dup
    //   2805: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2808: aload #34
    //   2810: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2813: aload #34
    //   2815: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2818: aload #34
    //   2820: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2823: instanceof net/minecraft/server/level/ServerLevel
    //   2826: ifeq -> 2840
    //   2829: aload #34
    //   2831: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2834: checkcast net/minecraft/server/level/ServerLevel
    //   2837: goto -> 2841
    //   2840: aconst_null
    //   2841: iconst_4
    //   2842: aload #34
    //   2844: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2847: invokeinterface getString : ()Ljava/lang/String;
    //   2852: aload #34
    //   2854: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2857: aload #34
    //   2859: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2862: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2865: aload #34
    //   2867: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2870: ldc_w 'jujutsu.technique.hakari3'
    //   2873: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2876: invokevirtual getString : ()Ljava/lang/String;
    //   2879: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2884: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2887: pop
    //   2888: goto -> 3009
    //   2891: aload #33
    //   2893: astore #34
    //   2895: aload #34
    //   2897: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2900: invokevirtual m_5776_ : ()Z
    //   2903: ifne -> 3009
    //   2906: aload #34
    //   2908: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2911: ifnull -> 3009
    //   2914: aload #34
    //   2916: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2919: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2922: new net/minecraft/commands/CommandSourceStack
    //   2925: dup
    //   2926: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2929: aload #34
    //   2931: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2934: aload #34
    //   2936: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2939: aload #34
    //   2941: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2944: instanceof net/minecraft/server/level/ServerLevel
    //   2947: ifeq -> 2961
    //   2950: aload #34
    //   2952: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2955: checkcast net/minecraft/server/level/ServerLevel
    //   2958: goto -> 2962
    //   2961: aconst_null
    //   2962: iconst_4
    //   2963: aload #34
    //   2965: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2968: invokeinterface getString : ()Ljava/lang/String;
    //   2973: aload #34
    //   2975: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2978: aload #34
    //   2980: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2983: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2986: aload #34
    //   2988: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2991: ldc_w 'jujutsu.technique.hakari4'
    //   2994: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2997: invokevirtual getString : ()Ljava/lang/String;
    //   3000: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   3005: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3008: pop
    //   3009: goto -> 2477
    //   3012: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #33	-> 0
    //   #34	-> 4
    //   #35	-> 5
    //   #36	-> 7
    //   #37	-> 10
    //   #38	-> 13
    //   #39	-> 16
    //   #40	-> 19
    //   #41	-> 22
    //   #42	-> 25
    //   #43	-> 28
    //   #44	-> 31
    //   #45	-> 34
    //   #46	-> 37
    //   #47	-> 40
    //   #48	-> 43
    //   #49	-> 46
    //   #50	-> 59
    //   #51	-> 113
    //   #52	-> 125
    //   #53	-> 139
    //   #54	-> 163
    //   #56	-> 189
    //   #57	-> 203
    //   #58	-> 217
    //   #59	-> 231
    //   #61	-> 243
    //   #62	-> 250
    //   #63	-> 257
    //   #64	-> 268
    //   #65	-> 279
    //   #66	-> 289
    //   #67	-> 298
    //   #68	-> 306
    //   #69	-> 317
    //   #70	-> 326
    //   #71	-> 339
    //   #74	-> 344
    //   #75	-> 353
    //   #76	-> 359
    //   #77	-> 366
    //   #78	-> 372
    //   #79	-> 381
    //   #80	-> 389
    //   #81	-> 398
    //   #83	-> 403
    //   #84	-> 463
    //   #85	-> 522
    //   #86	-> 535
    //   #87	-> 543
    //   #89	-> 587
    //   #92	-> 625
    //   #93	-> 638
    //   #94	-> 670
    //   #95	-> 675
    //   #97	-> 694
    //   #98	-> 698
    //   #99	-> 717
    //   #100	-> 742
    //   #99	-> 797
    //   #105	-> 801
    //   #106	-> 805
    //   #107	-> 818
    //   #108	-> 824
    //   #109	-> 834
    //   #110	-> 844
    //   #111	-> 854
    //   #112	-> 864
    //   #113	-> 879
    //   #114	-> 889
    //   #117	-> 899
    //   #118	-> 919
    //   #119	-> 934
    //   #120	-> 949
    //   #121	-> 970
    //   #122	-> 996
    //   #123	-> 999
    //   #124	-> 1008
    //   #125	-> 1024
    //   #126	-> 1034
    //   #127	-> 1066
    //   #129	-> 1074
    //   #130	-> 1087
    //   #131	-> 1096
    //   #133	-> 1101
    //   #134	-> 1108
    //   #135	-> 1134
    //   #138	-> 1163
    //   #139	-> 1189
    //   #141	-> 1212
    //   #142	-> 1244
    //   #143	-> 1270
    //   #145	-> 1292
    //   #74	-> 1300
    //   #150	-> 1306
    //   #151	-> 1309
    //   #152	-> 1317
    //   #153	-> 1325
    //   #154	-> 1335
    //   #155	-> 1345
    //   #156	-> 1355
    //   #157	-> 1365
    //   #158	-> 1380
    //   #159	-> 1390
    //   #162	-> 1400
    //   #163	-> 1422
    //   #164	-> 1452
    //   #165	-> 1476
    //   #166	-> 1493
    //   #165	-> 1549
    //   #170	-> 1556
    //   #171	-> 1559
    //   #172	-> 1568
    //   #173	-> 1574
    //   #174	-> 1601
    //   #175	-> 1604
    //   #176	-> 1614
    //   #177	-> 1623
    //   #178	-> 1629
    //   #176	-> 1649
    //   #180	-> 1655
    //   #171	-> 1658
    //   #185	-> 1664
    //   #186	-> 1681
    //   #187	-> 1691
    //   #188	-> 1703
    //   #189	-> 1715
    //   #190	-> 1735
    //   #191	-> 1750
    //   #192	-> 1770
    //   #193	-> 1780
    //   #194	-> 1793
    //   #195	-> 1833
    //   #196	-> 1848
    //   #194	-> 1863
    //   #198	-> 1870
    //   #199	-> 1880
    //   #200	-> 1893
    //   #201	-> 1933
    //   #202	-> 1948
    //   #200	-> 1963
    //   #204	-> 1970
    //   #205	-> 1980
    //   #206	-> 1993
    //   #207	-> 2033
    //   #208	-> 2048
    //   #206	-> 2063
    //   #211	-> 2070
    //   #212	-> 2083
    //   #213	-> 2123
    //   #214	-> 2138
    //   #212	-> 2153
    //   #218	-> 2157
    //   #219	-> 2170
    //   #221	-> 2229
    //   #222	-> 2242
    //   #224	-> 2301
    //   #225	-> 2314
    //   #228	-> 2373
    //   #229	-> 2386
    //   #231	-> 2397
    //   #232	-> 2433
    //   #233	-> 2468
    //   #235	-> 2499
    //   #236	-> 2503
    //   #237	-> 2522
    //   #238	-> 2573
    //   #237	-> 2613
    //   #241	-> 2617
    //   #243	-> 2632
    //   #244	-> 2636
    //   #245	-> 2655
    //   #246	-> 2672
    //   #247	-> 2706
    //   #248	-> 2735
    //   #246	-> 2746
    //   #250	-> 2750
    //   #251	-> 2753
    //   #253	-> 2770
    //   #254	-> 2774
    //   #255	-> 2793
    //   #256	-> 2810
    //   #257	-> 2844
    //   #258	-> 2873
    //   #256	-> 2884
    //   #260	-> 2888
    //   #263	-> 2891
    //   #264	-> 2895
    //   #265	-> 2914
    //   #266	-> 2931
    //   #267	-> 2965
    //   #268	-> 2994
    //   #266	-> 3005
    //   #272	-> 3009
    //   #276	-> 3012
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   72	38	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   152	37	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   535	90	31	_level	Lnet/minecraft/world/level/Level;
    //   698	103	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   879	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   805	94	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   949	21	33	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/SlotEntity;
    //   1123	37	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1178	34	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1259	33	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   670	630	32	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   638	662	31	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   347	959	30	index0	I
    //   1380	20	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1309	91	30	_ent	Lnet/minecraft/world/entity/Entity;
    //   1506	37	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1465	88	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1435	118	30	_livEnt49	Lnet/minecraft/world/entity/LivingEntity;
    //   1617	38	31	index2	I
    //   1562	102	30	index1	I
    //   1793	74	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1893	74	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1993	74	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2083	74	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2170	59	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2242	59	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2314	59	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2503	114	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   2636	114	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   2774	114	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   2895	114	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   2499	510	33	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   2433	579	30	_center	Lnet/minecraft/world/phys/Vec3;
    //   2468	544	31	_entfound	Ljava/util/List;
    //   0	3013	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3013	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	3006	2	z_center	D
    //   10	3003	4	range	D
    //   13	3000	6	x_pos	D
    //   16	2997	8	tick	D
    //   19	2994	10	y_center	D
    //   22	2991	12	z_pos	D
    //   25	2988	14	yaw	D
    //   28	2985	16	num_reserve	D
    //   31	2982	18	x_center	D
    //   34	2979	20	num1	D
    //   37	2976	22	pitch	D
    //   40	2973	24	y_pos	D
    //   43	2970	26	num3	D
    //   46	2967	28	num2	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   2468	544	31	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\IdleDeathGambleActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */