package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueFoxFireProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: dconst_0
    //   13: dstore #10
    //   15: dconst_0
    //   16: dstore #12
    //   18: dconst_0
    //   19: dstore #14
    //   21: dconst_0
    //   22: dstore #16
    //   24: dconst_0
    //   25: dstore #18
    //   27: dconst_0
    //   28: dstore #20
    //   30: dconst_0
    //   31: dstore #22
    //   33: dconst_0
    //   34: dstore #24
    //   36: dconst_0
    //   37: dstore #26
    //   39: aload #7
    //   41: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   44: ldc 'cnt1'
    //   46: aload #7
    //   48: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   51: ldc 'cnt1'
    //   53: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   56: dconst_1
    //   57: dadd
    //   58: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   61: aload #7
    //   63: instanceof net/minecraft/world/entity/LivingEntity
    //   66: ifeq -> 109
    //   69: aload #7
    //   71: checkcast net/minecraft/world/entity/LivingEntity
    //   74: astore #28
    //   76: aload #28
    //   78: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   81: invokevirtual m_5776_ : ()Z
    //   84: ifne -> 109
    //   87: aload #28
    //   89: new net/minecraft/world/effect/MobEffectInstance
    //   92: dup
    //   93: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   96: bipush #10
    //   98: bipush #20
    //   100: iconst_0
    //   101: iconst_0
    //   102: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   105: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   108: pop
    //   109: bipush #10
    //   111: aload #7
    //   113: instanceof net/minecraft/world/entity/LivingEntity
    //   116: ifeq -> 151
    //   119: aload #7
    //   121: checkcast net/minecraft/world/entity/LivingEntity
    //   124: astore #28
    //   126: aload #28
    //   128: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   131: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   134: ifeq -> 151
    //   137: aload #28
    //   139: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   142: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   145: invokevirtual m_19564_ : ()I
    //   148: goto -> 152
    //   151: iconst_0
    //   152: iconst_2
    //   153: imul
    //   154: iadd
    //   155: i2d
    //   156: dstore #16
    //   158: aload #7
    //   160: instanceof net/minecraft/world/entity/Mob
    //   163: ifeq -> 181
    //   166: aload #7
    //   168: checkcast net/minecraft/world/entity/Mob
    //   171: astore #28
    //   173: aload #28
    //   175: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   178: goto -> 182
    //   181: aconst_null
    //   182: instanceof net/minecraft/world/entity/LivingEntity
    //   185: istore #9
    //   187: aload #7
    //   189: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   192: ldc 'cnt2'
    //   194: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   197: dconst_0
    //   198: dcmpl
    //   199: ifne -> 256
    //   202: aload #7
    //   204: instanceof net/minecraft/world/entity/player/Player
    //   207: ifeq -> 221
    //   210: aload #7
    //   212: invokevirtual m_6144_ : ()Z
    //   215: ifeq -> 243
    //   218: goto -> 229
    //   221: invokestatic random : ()D
    //   224: dconst_0
    //   225: dcmpg
    //   226: ifge -> 243
    //   229: aload #7
    //   231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   234: ldc 'cnt2'
    //   236: dconst_1
    //   237: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   240: goto -> 256
    //   243: aload #7
    //   245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   248: ldc 'cnt2'
    //   250: ldc2_w 2.0
    //   253: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   256: iload #9
    //   258: ifeq -> 441
    //   261: aload #7
    //   263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   266: ldc 'PRESS_Z'
    //   268: iconst_0
    //   269: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   272: aload #7
    //   274: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   277: ldc2_w 8.0
    //   280: dcmpl
    //   281: ifle -> 441
    //   284: aload #7
    //   286: instanceof net/minecraft/world/entity/Mob
    //   289: ifeq -> 307
    //   292: aload #7
    //   294: checkcast net/minecraft/world/entity/Mob
    //   297: astore #28
    //   299: aload #28
    //   301: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   304: goto -> 308
    //   307: aconst_null
    //   308: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   311: ldc 'skill'
    //   313: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   316: dconst_0
    //   317: dcmpl
    //   318: ifeq -> 430
    //   321: aload #7
    //   323: instanceof net/minecraft/world/entity/Mob
    //   326: ifeq -> 344
    //   329: aload #7
    //   331: checkcast net/minecraft/world/entity/Mob
    //   334: astore #29
    //   336: aload #29
    //   338: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   341: goto -> 345
    //   344: aconst_null
    //   345: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   348: ldc 'skill'
    //   350: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   353: dconst_0
    //   354: dcmpl
    //   355: ifeq -> 393
    //   358: aload #7
    //   360: instanceof net/minecraft/world/entity/Mob
    //   363: ifeq -> 381
    //   366: aload #7
    //   368: checkcast net/minecraft/world/entity/Mob
    //   371: astore #30
    //   373: aload #30
    //   375: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   378: goto -> 382
    //   381: aconst_null
    //   382: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   385: ldc 'attack'
    //   387: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   390: ifne -> 430
    //   393: aload #7
    //   395: instanceof net/minecraft/world/entity/Mob
    //   398: ifeq -> 416
    //   401: aload #7
    //   403: checkcast net/minecraft/world/entity/Mob
    //   406: astore #31
    //   408: aload #31
    //   410: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   413: goto -> 417
    //   416: aconst_null
    //   417: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   420: ldc 'Damage'
    //   422: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   425: dconst_0
    //   426: dcmpl
    //   427: ifne -> 441
    //   430: aload #7
    //   432: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   435: ldc 'PRESS_Z'
    //   437: iconst_1
    //   438: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   441: aload #7
    //   443: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   446: ldc 'cnt2'
    //   448: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   451: dconst_1
    //   452: dcmpl
    //   453: ifne -> 1214
    //   456: aload #7
    //   458: instanceof net/minecraft/world/entity/LivingEntity
    //   461: ifeq -> 518
    //   464: aload #7
    //   466: checkcast net/minecraft/world/entity/LivingEntity
    //   469: astore #28
    //   471: aload #28
    //   473: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   476: invokevirtual m_5776_ : ()Z
    //   479: ifne -> 518
    //   482: aload #28
    //   484: new net/minecraft/world/effect/MobEffectInstance
    //   487: dup
    //   488: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   491: invokevirtual get : ()Ljava/lang/Object;
    //   494: checkcast net/minecraft/world/effect/MobEffect
    //   497: aload #7
    //   499: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   502: ldc 'COOLDOWN_TICKS'
    //   504: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   507: d2i
    //   508: iconst_0
    //   509: iconst_0
    //   510: iconst_0
    //   511: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   514: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   517: pop
    //   518: aload #7
    //   520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   523: ldc 'cnt1'
    //   525: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   528: dconst_0
    //   529: dcmpl
    //   530: ifle -> 1592
    //   533: aload #7
    //   535: instanceof net/minecraft/world/entity/LivingEntity
    //   538: ifeq -> 557
    //   541: aload #7
    //   543: checkcast net/minecraft/world/entity/LivingEntity
    //   546: astore #28
    //   548: aload #28
    //   550: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   553: iconst_1
    //   554: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   557: aload #7
    //   559: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   562: ldc 'cnt1'
    //   564: ldc2_w -1.0
    //   567: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   570: aload #7
    //   572: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   575: ldc 'cnt3'
    //   577: aload #7
    //   579: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   582: ldc 'cnt3'
    //   584: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   587: dconst_1
    //   588: dadd
    //   589: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   592: aload #7
    //   594: invokevirtual m_146908_ : ()F
    //   597: ldc 90.0
    //   599: fadd
    //   600: f2d
    //   601: invokestatic toRadians : (D)D
    //   604: dstore #20
    //   606: aload #7
    //   608: invokevirtual m_146909_ : ()F
    //   611: f2d
    //   612: invokestatic toRadians : (D)D
    //   615: dstore #18
    //   617: aload #7
    //   619: invokevirtual m_20185_ : ()D
    //   622: dload #20
    //   624: invokestatic cos : (D)D
    //   627: dload #18
    //   629: invokestatic cos : (D)D
    //   632: dmul
    //   633: fconst_1
    //   634: aload #7
    //   636: invokevirtual m_20205_ : ()F
    //   639: fadd
    //   640: f2d
    //   641: dmul
    //   642: dadd
    //   643: dstore #10
    //   645: aload #7
    //   647: invokevirtual m_20186_ : ()D
    //   650: aload #7
    //   652: invokevirtual m_20206_ : ()F
    //   655: f2d
    //   656: ldc2_w 0.75
    //   659: dmul
    //   660: dadd
    //   661: dload #18
    //   663: invokestatic sin : (D)D
    //   666: ldc2_w -1.0
    //   669: dmul
    //   670: fconst_1
    //   671: aload #7
    //   673: invokevirtual m_20205_ : ()F
    //   676: fadd
    //   677: f2d
    //   678: dmul
    //   679: dadd
    //   680: invokestatic random : ()D
    //   683: ldc2_w 0.5
    //   686: dsub
    //   687: ldc2_w 0.1
    //   690: dmul
    //   691: dadd
    //   692: dstore #12
    //   694: aload #7
    //   696: invokevirtual m_20189_ : ()D
    //   699: dload #20
    //   701: invokestatic sin : (D)D
    //   704: dload #18
    //   706: invokestatic cos : (D)D
    //   709: dmul
    //   710: fconst_1
    //   711: aload #7
    //   713: invokevirtual m_20205_ : ()F
    //   716: fadd
    //   717: f2d
    //   718: dmul
    //   719: dadd
    //   720: dstore #14
    //   722: aload_0
    //   723: instanceof net/minecraft/server/level/ServerLevel
    //   726: ifeq -> 1023
    //   729: aload_0
    //   730: checkcast net/minecraft/server/level/ServerLevel
    //   733: astore #28
    //   735: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.FOX_FIRE : Lnet/minecraftforge/registries/RegistryObject;
    //   738: invokevirtual get : ()Ljava/lang/Object;
    //   741: checkcast net/minecraft/world/entity/EntityType
    //   744: aload #28
    //   746: aconst_null
    //   747: aconst_null
    //   748: dload #10
    //   750: dload #12
    //   752: dload #14
    //   754: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   757: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   760: iconst_0
    //   761: iconst_0
    //   762: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   765: astore #29
    //   767: aload #29
    //   769: ifnull -> 1023
    //   772: aload #29
    //   774: aload_0
    //   775: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   780: invokeinterface m_188501_ : ()F
    //   785: ldc 360.0
    //   787: fmul
    //   788: invokevirtual m_146922_ : (F)V
    //   791: aload #7
    //   793: aload #29
    //   795: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   798: aload #29
    //   800: astore #30
    //   802: aload #30
    //   804: aload #7
    //   806: invokevirtual m_146908_ : ()F
    //   809: invokevirtual m_146922_ : (F)V
    //   812: aload #30
    //   814: aload #7
    //   816: invokevirtual m_146909_ : ()F
    //   819: invokevirtual m_146926_ : (F)V
    //   822: aload #30
    //   824: aload #30
    //   826: invokevirtual m_146908_ : ()F
    //   829: invokevirtual m_5618_ : (F)V
    //   832: aload #30
    //   834: aload #30
    //   836: invokevirtual m_146908_ : ()F
    //   839: invokevirtual m_5616_ : (F)V
    //   842: aload #30
    //   844: aload #30
    //   846: invokevirtual m_146908_ : ()F
    //   849: putfield f_19859_ : F
    //   852: aload #30
    //   854: aload #30
    //   856: invokevirtual m_146909_ : ()F
    //   859: putfield f_19860_ : F
    //   862: aload #30
    //   864: instanceof net/minecraft/world/entity/LivingEntity
    //   867: ifeq -> 897
    //   870: aload #30
    //   872: checkcast net/minecraft/world/entity/LivingEntity
    //   875: astore #31
    //   877: aload #31
    //   879: aload #31
    //   881: invokevirtual m_146908_ : ()F
    //   884: putfield f_20884_ : F
    //   887: aload #31
    //   889: aload #31
    //   891: invokevirtual m_146908_ : ()F
    //   894: putfield f_20886_ : F
    //   897: aload #29
    //   899: instanceof net/minecraft/world/entity/LivingEntity
    //   902: ifeq -> 939
    //   905: aload #29
    //   907: checkcast net/minecraft/world/entity/LivingEntity
    //   910: astore #30
    //   912: aload #30
    //   914: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   917: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   920: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   923: ifeq -> 939
    //   926: aload #30
    //   928: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   931: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   934: dload #16
    //   936: invokevirtual m_22100_ : (D)V
    //   939: aload #29
    //   941: instanceof net/minecraft/world/entity/LivingEntity
    //   944: ifeq -> 962
    //   947: aload #29
    //   949: checkcast net/minecraft/world/entity/LivingEntity
    //   952: astore #30
    //   954: aload #30
    //   956: dload #16
    //   958: d2f
    //   959: invokevirtual m_21153_ : (F)V
    //   962: aload #29
    //   964: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   967: ldc_w 'move'
    //   970: dconst_1
    //   971: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   974: aload #29
    //   976: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   979: ldc 'cnt1'
    //   981: ldc2_w 14.0
    //   984: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   987: aload #29
    //   989: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   992: ldc_w 'cnt6'
    //   995: ldc2_w -0.5
    //   998: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1001: aload #29
    //   1003: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1006: ldc_w 'speed'
    //   1009: ldc2_w 0.5
    //   1012: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1015: aload #28
    //   1017: aload #29
    //   1019: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1022: pop
    //   1023: aload #7
    //   1025: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1028: ldc 'cnt3'
    //   1030: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1033: ldc2_w 6.0
    //   1036: dcmpl
    //   1037: ifle -> 1592
    //   1040: aload #7
    //   1042: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1045: ldc 'PRESS_Z'
    //   1047: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1050: ifeq -> 1200
    //   1053: aload #7
    //   1055: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1058: ldc 'cnt3'
    //   1060: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1063: ldc2_w 15.0
    //   1066: dcmpg
    //   1067: ifge -> 1200
    //   1070: aload #7
    //   1072: instanceof net/minecraft/world/entity/player/Player
    //   1075: ifeq -> 1592
    //   1078: aload #7
    //   1080: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1083: aconst_null
    //   1084: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1087: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1090: dup
    //   1091: invokespecial <init> : ()V
    //   1094: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1097: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1100: getfield PlayerCursePowerChange : D
    //   1103: ldc2_w 5.0
    //   1106: dsub
    //   1107: dstore #28
    //   1109: aload #7
    //   1111: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1114: aconst_null
    //   1115: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1118: dload #28
    //   1120: aload #7
    //   1122: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1127: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1130: aload #7
    //   1132: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1135: aconst_null
    //   1136: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1139: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1142: dup
    //   1143: invokespecial <init> : ()V
    //   1146: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1149: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1152: getfield PlayerCursePower : D
    //   1155: aload #7
    //   1157: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1160: aconst_null
    //   1161: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1164: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1167: dup
    //   1168: invokespecial <init> : ()V
    //   1171: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1174: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1177: getfield PlayerCursePowerChange : D
    //   1180: dadd
    //   1181: dconst_0
    //   1182: dcmpg
    //   1183: ifgt -> 1592
    //   1186: aload #7
    //   1188: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1191: ldc 'skill'
    //   1193: dconst_0
    //   1194: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1197: goto -> 1592
    //   1200: aload #7
    //   1202: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1205: ldc 'skill'
    //   1207: dconst_0
    //   1208: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1211: goto -> 1592
    //   1214: aload #7
    //   1216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1219: ldc 'cnt1'
    //   1221: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1224: ldc2_w 4.0
    //   1227: dcmpg
    //   1228: ifgt -> 1557
    //   1231: iconst_0
    //   1232: istore #28
    //   1234: iload #28
    //   1236: iconst_2
    //   1237: if_icmpge -> 1554
    //   1240: dload_1
    //   1241: invokestatic random : ()D
    //   1244: ldc2_w 0.5
    //   1247: dsub
    //   1248: ldc2_w 8.0
    //   1251: dmul
    //   1252: dadd
    //   1253: dstore #10
    //   1255: dload_3
    //   1256: invokestatic random : ()D
    //   1259: ldc2_w 4.0
    //   1262: dmul
    //   1263: dadd
    //   1264: ldc2_w 1.5
    //   1267: dadd
    //   1268: dstore #12
    //   1270: dload #5
    //   1272: invokestatic random : ()D
    //   1275: ldc2_w 0.5
    //   1278: dsub
    //   1279: ldc2_w 8.0
    //   1282: dmul
    //   1283: dadd
    //   1284: dstore #14
    //   1286: aload_0
    //   1287: instanceof net/minecraft/server/level/ServerLevel
    //   1290: ifeq -> 1548
    //   1293: aload_0
    //   1294: checkcast net/minecraft/server/level/ServerLevel
    //   1297: astore #29
    //   1299: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.FOX_FIRE : Lnet/minecraftforge/registries/RegistryObject;
    //   1302: invokevirtual get : ()Ljava/lang/Object;
    //   1305: checkcast net/minecraft/world/entity/EntityType
    //   1308: aload #29
    //   1310: aconst_null
    //   1311: aconst_null
    //   1312: dload #10
    //   1314: dload #12
    //   1316: dload #14
    //   1318: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1321: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1324: iconst_0
    //   1325: iconst_0
    //   1326: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1329: astore #30
    //   1331: aload #30
    //   1333: ifnull -> 1548
    //   1336: aload #30
    //   1338: aload_0
    //   1339: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1344: invokeinterface m_188501_ : ()F
    //   1349: ldc 360.0
    //   1351: fmul
    //   1352: invokevirtual m_146922_ : (F)V
    //   1355: aload #7
    //   1357: aload #30
    //   1359: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1362: aload #30
    //   1364: astore #31
    //   1366: aload #31
    //   1368: aload #7
    //   1370: invokevirtual m_146908_ : ()F
    //   1373: invokevirtual m_146922_ : (F)V
    //   1376: aload #31
    //   1378: aload #7
    //   1380: invokevirtual m_146909_ : ()F
    //   1383: invokevirtual m_146926_ : (F)V
    //   1386: aload #31
    //   1388: aload #31
    //   1390: invokevirtual m_146908_ : ()F
    //   1393: invokevirtual m_5618_ : (F)V
    //   1396: aload #31
    //   1398: aload #31
    //   1400: invokevirtual m_146908_ : ()F
    //   1403: invokevirtual m_5616_ : (F)V
    //   1406: aload #31
    //   1408: aload #31
    //   1410: invokevirtual m_146908_ : ()F
    //   1413: putfield f_19859_ : F
    //   1416: aload #31
    //   1418: aload #31
    //   1420: invokevirtual m_146909_ : ()F
    //   1423: putfield f_19860_ : F
    //   1426: aload #31
    //   1428: instanceof net/minecraft/world/entity/LivingEntity
    //   1431: ifeq -> 1461
    //   1434: aload #31
    //   1436: checkcast net/minecraft/world/entity/LivingEntity
    //   1439: astore #32
    //   1441: aload #32
    //   1443: aload #32
    //   1445: invokevirtual m_146908_ : ()F
    //   1448: putfield f_20884_ : F
    //   1451: aload #32
    //   1453: aload #32
    //   1455: invokevirtual m_146908_ : ()F
    //   1458: putfield f_20886_ : F
    //   1461: aload #30
    //   1463: instanceof net/minecraft/world/entity/LivingEntity
    //   1466: ifeq -> 1503
    //   1469: aload #30
    //   1471: checkcast net/minecraft/world/entity/LivingEntity
    //   1474: astore #31
    //   1476: aload #31
    //   1478: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1481: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1484: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1487: ifeq -> 1503
    //   1490: aload #31
    //   1492: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1495: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1498: dload #16
    //   1500: invokevirtual m_22100_ : (D)V
    //   1503: aload #30
    //   1505: instanceof net/minecraft/world/entity/LivingEntity
    //   1508: ifeq -> 1526
    //   1511: aload #30
    //   1513: checkcast net/minecraft/world/entity/LivingEntity
    //   1516: astore #31
    //   1518: aload #31
    //   1520: dload #16
    //   1522: d2f
    //   1523: invokevirtual m_21153_ : (F)V
    //   1526: aload #30
    //   1528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1531: ldc_w 'speed'
    //   1534: ldc2_w -0.25
    //   1537: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1540: aload #29
    //   1542: aload #30
    //   1544: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1547: pop
    //   1548: iinc #28, 1
    //   1551: goto -> 1234
    //   1554: goto -> 1592
    //   1557: aload #7
    //   1559: instanceof net/minecraft/world/entity/LivingEntity
    //   1562: ifeq -> 1581
    //   1565: aload #7
    //   1567: checkcast net/minecraft/world/entity/LivingEntity
    //   1570: astore #28
    //   1572: aload #28
    //   1574: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1577: iconst_1
    //   1578: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1581: aload #7
    //   1583: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1586: ldc 'skill'
    //   1588: dconst_0
    //   1589: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1592: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #22	-> 0
    //   #23	-> 5
    //   #24	-> 6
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
    //   #36	-> 61
    //   #37	-> 87
    //   #38	-> 109
    //   #39	-> 158
    //   #40	-> 187
    //   #41	-> 202
    //   #42	-> 229
    //   #44	-> 243
    //   #47	-> 256
    //   #48	-> 261
    //   #49	-> 272
    //   #50	-> 284
    //   #51	-> 321
    //   #52	-> 358
    //   #53	-> 393
    //   #54	-> 430
    //   #58	-> 441
    //   #59	-> 456
    //   #60	-> 482
    //   #61	-> 518
    //   #62	-> 533
    //   #63	-> 548
    //   #64	-> 557
    //   #65	-> 570
    //   #66	-> 592
    //   #67	-> 606
    //   #68	-> 617
    //   #69	-> 645
    //   #70	-> 694
    //   #71	-> 722
    //   #72	-> 735
    //   #73	-> 767
    //   #74	-> 772
    //   #75	-> 791
    //   #77	-> 798
    //   #78	-> 802
    //   #79	-> 812
    //   #80	-> 822
    //   #81	-> 832
    //   #82	-> 842
    //   #83	-> 852
    //   #84	-> 862
    //   #85	-> 877
    //   #86	-> 887
    //   #89	-> 897
    //   #90	-> 926
    //   #91	-> 939
    //   #92	-> 954
    //   #93	-> 962
    //   #94	-> 974
    //   #95	-> 987
    //   #96	-> 1001
    //   #97	-> 1015
    //   #100	-> 1023
    //   #101	-> 1040
    //   #102	-> 1070
    //   #104	-> 1078
    //   #105	-> 1109
    //   #110	-> 1130
    //   #111	-> 1161
    //   #112	-> 1186
    //   #116	-> 1200
    //   #121	-> 1214
    //   #122	-> 1231
    //   #123	-> 1240
    //   #124	-> 1255
    //   #125	-> 1270
    //   #126	-> 1286
    //   #127	-> 1299
    //   #128	-> 1331
    //   #129	-> 1336
    //   #130	-> 1355
    //   #132	-> 1362
    //   #133	-> 1366
    //   #134	-> 1376
    //   #135	-> 1386
    //   #136	-> 1396
    //   #137	-> 1406
    //   #138	-> 1416
    //   #139	-> 1426
    //   #140	-> 1441
    //   #141	-> 1451
    //   #144	-> 1461
    //   #145	-> 1490
    //   #146	-> 1503
    //   #147	-> 1518
    //   #148	-> 1526
    //   #149	-> 1540
    //   #122	-> 1548
    //   #154	-> 1557
    //   #155	-> 1572
    //   #156	-> 1581
    //   #159	-> 1592
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   76	33	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   126	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   173	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   299	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   336	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   373	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   408	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   471	47	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   548	9	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   877	20	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   802	95	30	_ent	Lnet/minecraft/world/entity/Entity;
    //   912	27	30	_livingEntity44	Lnet/minecraft/world/entity/LivingEntity;
    //   954	8	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   767	256	29	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   735	288	28	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1109	21	28	_setval	D
    //   1441	20	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1366	95	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   1476	27	31	_livingEntity69	Lnet/minecraft/world/entity/LivingEntity;
    //   1518	8	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1331	217	30	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1299	249	29	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1234	320	28	index0	I
    //   1572	9	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1593	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1593	1	x	D
    //   0	1593	3	y	D
    //   0	1593	5	z	D
    //   0	1593	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1584	8	logic_a	Z
    //   12	1581	9	target	Z
    //   15	1578	10	x_pos	D
    //   18	1575	12	y_pos	D
    //   21	1572	14	z_pos	D
    //   24	1569	16	HP	D
    //   27	1566	18	pitch	D
    //   30	1563	20	yaw	D
    //   33	1560	22	distance	D
    //   36	1557	24	rnd	D
    //   39	1554	26	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueFoxFireProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */