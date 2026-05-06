package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AISlashProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aconst_null
    //   6: astore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: iconst_0
    //   10: istore #4
    //   12: iconst_0
    //   13: istore #5
    //   15: iconst_0
    //   16: istore #6
    //   18: iconst_0
    //   19: istore #7
    //   21: iconst_0
    //   22: istore #8
    //   24: iconst_0
    //   25: istore #9
    //   27: dconst_0
    //   28: dstore #10
    //   30: dconst_0
    //   31: dstore #12
    //   33: dconst_0
    //   34: dstore #14
    //   36: dconst_0
    //   37: dstore #16
    //   39: dconst_0
    //   40: dstore #18
    //   42: dconst_0
    //   43: dstore #20
    //   45: dconst_0
    //   46: dstore #22
    //   48: dconst_0
    //   49: dstore #24
    //   51: dconst_0
    //   52: dstore #26
    //   54: dconst_0
    //   55: dstore #28
    //   57: dconst_0
    //   58: dstore #30
    //   60: dconst_0
    //   61: dstore #32
    //   63: dconst_0
    //   64: dstore #34
    //   66: dconst_0
    //   67: dstore #36
    //   69: dconst_0
    //   70: dstore #38
    //   72: dconst_0
    //   73: dstore #40
    //   75: dconst_0
    //   76: dstore #42
    //   78: dconst_0
    //   79: dstore #44
    //   81: dconst_0
    //   82: dstore #46
    //   84: dconst_0
    //   85: dstore #48
    //   87: dconst_0
    //   88: dstore #50
    //   90: aload_1
    //   91: instanceof net/minecraft/world/entity/LivingEntity
    //   94: ifeq -> 143
    //   97: aload_1
    //   98: checkcast net/minecraft/world/entity/LivingEntity
    //   101: astore #52
    //   103: aload #52
    //   105: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   108: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   111: invokevirtual get : ()Ljava/lang/Object;
    //   114: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   117: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   120: ifeq -> 143
    //   123: aload #52
    //   125: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   128: invokevirtual get : ()Ljava/lang/Object;
    //   131: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   134: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   137: invokevirtual m_22115_ : ()D
    //   140: goto -> 144
    //   143: dconst_0
    //   144: aload_1
    //   145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   148: ldc 'size'
    //   150: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   153: dcmpg
    //   154: ifge -> 277
    //   157: aload_1
    //   158: instanceof net/minecraft/world/entity/LivingEntity
    //   161: ifeq -> 277
    //   164: aload_1
    //   165: checkcast net/minecraft/world/entity/LivingEntity
    //   168: astore #53
    //   170: aload #53
    //   172: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   175: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   178: invokevirtual get : ()Ljava/lang/Object;
    //   181: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   184: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   187: ifeq -> 277
    //   190: aload #53
    //   192: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   195: invokevirtual get : ()Ljava/lang/Object;
    //   198: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   201: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   204: aload_1
    //   205: instanceof net/minecraft/world/entity/LivingEntity
    //   208: ifeq -> 257
    //   211: aload_1
    //   212: checkcast net/minecraft/world/entity/LivingEntity
    //   215: astore #54
    //   217: aload #54
    //   219: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   222: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   225: invokevirtual get : ()Ljava/lang/Object;
    //   228: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   231: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   234: ifeq -> 257
    //   237: aload #54
    //   239: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   242: invokevirtual get : ()Ljava/lang/Object;
    //   245: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   248: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   251: invokevirtual m_22115_ : ()D
    //   254: goto -> 258
    //   257: dconst_0
    //   258: ldc2_w 0.5
    //   261: dadd
    //   262: aload_1
    //   263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   266: ldc 'size'
    //   268: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   271: invokestatic min : (DD)D
    //   274: invokevirtual m_22100_ : (D)V
    //   277: aload_1
    //   278: invokevirtual m_20185_ : ()D
    //   281: dstore #10
    //   283: aload_1
    //   284: invokevirtual m_20186_ : ()D
    //   287: dstore #12
    //   289: aload_1
    //   290: invokevirtual m_20189_ : ()D
    //   293: dstore #14
    //   295: dconst_1
    //   296: aload_1
    //   297: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   300: ldc 'cnt6'
    //   302: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   305: ldc2_w 0.1
    //   308: dmul
    //   309: dadd
    //   310: dstore #26
    //   312: aload_1
    //   313: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   316: dstore #40
    //   318: dconst_1
    //   319: dload #40
    //   321: invokestatic sqrt : (D)D
    //   324: invokestatic max : (DD)D
    //   327: dstore #36
    //   329: aload_0
    //   330: aload_1
    //   331: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   334: ldc 'OWNER_UUID'
    //   336: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   339: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   342: astore_2
    //   343: aload_1
    //   344: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Ljava/lang/String;
    //   347: ldc 'vertical'
    //   349: invokevirtual contains : (Ljava/lang/CharSequence;)Z
    //   352: istore #9
    //   354: aload_1
    //   355: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   358: ldc 'cnt1'
    //   360: aload_1
    //   361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   364: ldc 'cnt1'
    //   366: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   369: dconst_1
    //   370: dadd
    //   371: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   374: aload_1
    //   375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   378: ldc 'Stop'
    //   380: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   383: ifeq -> 405
    //   386: aload_1
    //   387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   390: ldc 'Stop'
    //   392: iconst_0
    //   393: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   396: iconst_1
    //   397: istore #8
    //   399: dconst_0
    //   400: dstore #24
    //   402: goto -> 410
    //   405: ldc2_w 2.0
    //   408: dstore #24
    //   410: iconst_0
    //   411: istore #52
    //   413: iload #52
    //   415: ldc2_w 6.0
    //   418: dload #40
    //   420: dmul
    //   421: d2i
    //   422: if_icmpge -> 551
    //   425: aload_0
    //   426: dconst_1
    //   427: aload_1
    //   428: invokevirtual m_146909_ : ()F
    //   431: f2d
    //   432: dconst_0
    //   433: dload #40
    //   435: dmul
    //   436: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   439: ldc2_w 0.5
    //   442: dconst_1
    //   443: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   446: dload #40
    //   448: dmul
    //   449: ldc2_w 4.0
    //   452: aload_1
    //   453: invokevirtual m_20185_ : ()D
    //   456: aload_1
    //   457: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   460: ldc 'x_power'
    //   462: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   465: dload #40
    //   467: dmul
    //   468: dadd
    //   469: aload_1
    //   470: invokevirtual m_20185_ : ()D
    //   473: aload_1
    //   474: invokevirtual m_20186_ : ()D
    //   477: aload_1
    //   478: invokevirtual m_20206_ : ()F
    //   481: f2d
    //   482: ldc2_w 0.5
    //   485: dmul
    //   486: dadd
    //   487: aload_1
    //   488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   491: ldc 'y_power'
    //   493: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   496: dload #40
    //   498: dmul
    //   499: dadd
    //   500: aload_1
    //   501: invokevirtual m_20186_ : ()D
    //   504: aload_1
    //   505: invokevirtual m_20206_ : ()F
    //   508: f2d
    //   509: ldc2_w 0.5
    //   512: dmul
    //   513: dadd
    //   514: aload_1
    //   515: invokevirtual m_146908_ : ()F
    //   518: f2d
    //   519: aload_1
    //   520: invokevirtual m_20189_ : ()D
    //   523: aload_1
    //   524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   527: ldc 'z_power'
    //   529: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   532: dload #40
    //   534: dmul
    //   535: dadd
    //   536: aload_1
    //   537: invokevirtual m_20189_ : ()D
    //   540: ldc 'crit'
    //   542: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   545: iinc #52, 1
    //   548: goto -> 413
    //   551: aload_1
    //   552: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   555: ldc 'x_power'
    //   557: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   560: dload #24
    //   562: dmul
    //   563: dstore #22
    //   565: aload_1
    //   566: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   569: ldc 'y_power'
    //   571: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   574: dload #24
    //   576: dmul
    //   577: dstore #20
    //   579: aload_1
    //   580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   583: ldc 'z_power'
    //   585: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   588: dload #24
    //   590: dmul
    //   591: dstore #18
    //   593: aload_1
    //   594: new net/minecraft/world/phys/Vec3
    //   597: dup
    //   598: dload #22
    //   600: dload #20
    //   602: dload #18
    //   604: invokespecial <init> : (DDD)V
    //   607: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   610: dload #22
    //   612: dload #22
    //   614: dmul
    //   615: dload #20
    //   617: dload #20
    //   619: dmul
    //   620: dadd
    //   621: dload #18
    //   623: dload #18
    //   625: dmul
    //   626: dadd
    //   627: invokestatic sqrt : (D)D
    //   630: dstore #32
    //   632: dload #32
    //   634: dconst_1
    //   635: dcmpl
    //   636: ifle -> 660
    //   639: dload #22
    //   641: dload #32
    //   643: ddiv
    //   644: dstore #22
    //   646: dload #20
    //   648: dload #32
    //   650: ddiv
    //   651: dstore #20
    //   653: dload #18
    //   655: dload #32
    //   657: ddiv
    //   658: dstore #18
    //   660: iconst_0
    //   661: istore #52
    //   663: iload #52
    //   665: dload #32
    //   667: dconst_1
    //   668: invokestatic max : (DD)D
    //   671: d2i
    //   672: if_icmpge -> 1842
    //   675: aload_1
    //   676: invokevirtual m_20185_ : ()D
    //   679: dstore #10
    //   681: aload_1
    //   682: invokevirtual m_20186_ : ()D
    //   685: dstore #12
    //   687: aload_1
    //   688: invokevirtual m_20189_ : ()D
    //   691: dstore #14
    //   693: dload #48
    //   695: dconst_1
    //   696: dadd
    //   697: dstore #48
    //   699: dload #48
    //   701: dconst_0
    //   702: dcmpl
    //   703: ifle -> 1081
    //   706: ldc2_w -1.5
    //   709: dload #40
    //   711: dmul
    //   712: dconst_1
    //   713: dadd
    //   714: dstore #48
    //   716: iload #9
    //   718: ifeq -> 750
    //   721: aload_1
    //   722: invokevirtual m_146908_ : ()F
    //   725: ldc 90.0
    //   727: fadd
    //   728: f2d
    //   729: invokestatic toRadians : (D)D
    //   732: dstore #44
    //   734: aload_1
    //   735: invokevirtual m_146909_ : ()F
    //   738: ldc 90.0
    //   740: fadd
    //   741: f2d
    //   742: invokestatic toRadians : (D)D
    //   745: dstore #50
    //   747: goto -> 768
    //   750: aload_1
    //   751: invokevirtual m_146908_ : ()F
    //   754: fconst_0
    //   755: fadd
    //   756: f2d
    //   757: invokestatic toRadians : (D)D
    //   760: dstore #44
    //   762: dconst_0
    //   763: invokestatic toRadians : (D)D
    //   766: dstore #50
    //   768: ldc2_w -1.5
    //   771: dload #40
    //   773: dmul
    //   774: dstore #32
    //   776: iconst_0
    //   777: istore #53
    //   779: iload #53
    //   781: iconst_3
    //   782: if_icmpge -> 1081
    //   785: dload #10
    //   787: dload #44
    //   789: invokestatic cos : (D)D
    //   792: dload #50
    //   794: invokestatic cos : (D)D
    //   797: dmul
    //   798: dload #32
    //   800: dmul
    //   801: dadd
    //   802: dstore #46
    //   804: dload #12
    //   806: dload #50
    //   808: invokestatic sin : (D)D
    //   811: ldc2_w -1.0
    //   814: dmul
    //   815: dload #32
    //   817: dmul
    //   818: dadd
    //   819: dstore #42
    //   821: dload #14
    //   823: dload #44
    //   825: invokestatic sin : (D)D
    //   828: dload #50
    //   830: invokestatic cos : (D)D
    //   833: dmul
    //   834: dload #32
    //   836: dmul
    //   837: dadd
    //   838: dstore #38
    //   840: aload_1
    //   841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   844: ldc 'Damage'
    //   846: ldc2_w 12.0
    //   849: dload #26
    //   851: dmul
    //   852: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   855: aload_1
    //   856: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   859: ldc 'Range'
    //   861: ldc2_w 4.0
    //   864: dload #40
    //   866: dmul
    //   867: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   870: aload_1
    //   871: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   874: ldc 'knockback'
    //   876: ldc2_w 0.5
    //   879: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   882: aload_1
    //   883: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   886: ldc 'effect'
    //   888: dconst_1
    //   889: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   892: aload_0
    //   893: dload #46
    //   895: dload #42
    //   897: dload #38
    //   899: aload_1
    //   900: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   903: iload #8
    //   905: ifne -> 1064
    //   908: new net/minecraft/world/phys/Vec3
    //   911: dup
    //   912: dload #46
    //   914: dload #42
    //   916: dload #38
    //   918: invokespecial <init> : (DDD)V
    //   921: astore #54
    //   923: aload_0
    //   924: ldc net/minecraft/world/entity/Entity
    //   926: new net/minecraft/world/phys/AABB
    //   929: dup
    //   930: aload #54
    //   932: aload #54
    //   934: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   937: aload_1
    //   938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   941: ldc 'Range'
    //   943: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   946: ldc2_w 2.0
    //   949: ddiv
    //   950: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   953: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   958: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   963: astore #55
    //   965: aload #55
    //   967: invokeinterface iterator : ()Ljava/util/Iterator;
    //   972: astore #56
    //   974: aload #56
    //   976: invokeinterface hasNext : ()Z
    //   981: ifeq -> 1064
    //   984: aload #56
    //   986: invokeinterface next : ()Ljava/lang/Object;
    //   991: checkcast net/minecraft/world/entity/Entity
    //   994: astore #57
    //   996: aload_1
    //   997: aload #57
    //   999: if_acmpeq -> 1061
    //   1002: aload #57
    //   1004: instanceof net/minecraft/world/entity/LivingEntity
    //   1007: ifeq -> 1061
    //   1010: aload #57
    //   1012: invokevirtual m_6084_ : ()Z
    //   1015: ifeq -> 1061
    //   1018: aload #57
    //   1020: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1023: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1026: new net/minecraft/resources/ResourceLocation
    //   1029: dup
    //   1030: ldc_w 'forge:ranged_ammo'
    //   1033: invokespecial <init> : (Ljava/lang/String;)V
    //   1036: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1039: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1042: ifne -> 1061
    //   1045: aload_0
    //   1046: aload_1
    //   1047: aload #57
    //   1049: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1052: ifeq -> 1061
    //   1055: iconst_1
    //   1056: istore #8
    //   1058: goto -> 1064
    //   1061: goto -> 974
    //   1064: dload #32
    //   1066: ldc2_w 1.5
    //   1069: dload #40
    //   1071: dmul
    //   1072: dadd
    //   1073: dstore #32
    //   1075: iinc #53, 1
    //   1078: goto -> 779
    //   1081: aload_1
    //   1082: astore #53
    //   1084: aload #53
    //   1086: aload_1
    //   1087: invokevirtual m_20185_ : ()D
    //   1090: dload #22
    //   1092: dconst_1
    //   1093: dmul
    //   1094: dadd
    //   1095: aload_1
    //   1096: invokevirtual m_20186_ : ()D
    //   1099: aload_1
    //   1100: invokevirtual m_20189_ : ()D
    //   1103: invokevirtual m_6021_ : (DDD)V
    //   1106: aload #53
    //   1108: instanceof net/minecraft/server/level/ServerPlayer
    //   1111: ifeq -> 1156
    //   1114: aload #53
    //   1116: checkcast net/minecraft/server/level/ServerPlayer
    //   1119: astore #54
    //   1121: aload #54
    //   1123: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1126: aload_1
    //   1127: invokevirtual m_20185_ : ()D
    //   1130: dload #22
    //   1132: dconst_1
    //   1133: dmul
    //   1134: dadd
    //   1135: aload_1
    //   1136: invokevirtual m_20186_ : ()D
    //   1139: aload_1
    //   1140: invokevirtual m_20189_ : ()D
    //   1143: aload #53
    //   1145: invokevirtual m_146908_ : ()F
    //   1148: aload #53
    //   1150: invokevirtual m_146909_ : ()F
    //   1153: invokevirtual m_9774_ : (DDDFF)V
    //   1156: aload_1
    //   1157: invokevirtual m_5830_ : ()Z
    //   1160: ifeq -> 1188
    //   1163: aload_0
    //   1164: aload_1
    //   1165: invokevirtual m_20185_ : ()D
    //   1168: aload_1
    //   1169: invokevirtual m_20186_ : ()D
    //   1172: aload_1
    //   1173: invokevirtual m_20189_ : ()D
    //   1176: aload_1
    //   1177: iload #9
    //   1179: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;Z)Z
    //   1182: ifeq -> 1188
    //   1185: iconst_1
    //   1186: istore #8
    //   1188: aload_1
    //   1189: astore #53
    //   1191: aload #53
    //   1193: aload_1
    //   1194: invokevirtual m_20185_ : ()D
    //   1197: aload_1
    //   1198: invokevirtual m_20186_ : ()D
    //   1201: dload #20
    //   1203: dconst_1
    //   1204: dmul
    //   1205: dadd
    //   1206: aload_1
    //   1207: invokevirtual m_20189_ : ()D
    //   1210: invokevirtual m_6021_ : (DDD)V
    //   1213: aload #53
    //   1215: instanceof net/minecraft/server/level/ServerPlayer
    //   1218: ifeq -> 1263
    //   1221: aload #53
    //   1223: checkcast net/minecraft/server/level/ServerPlayer
    //   1226: astore #54
    //   1228: aload #54
    //   1230: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1233: aload_1
    //   1234: invokevirtual m_20185_ : ()D
    //   1237: aload_1
    //   1238: invokevirtual m_20186_ : ()D
    //   1241: dload #20
    //   1243: dconst_1
    //   1244: dmul
    //   1245: dadd
    //   1246: aload_1
    //   1247: invokevirtual m_20189_ : ()D
    //   1250: aload #53
    //   1252: invokevirtual m_146908_ : ()F
    //   1255: aload #53
    //   1257: invokevirtual m_146909_ : ()F
    //   1260: invokevirtual m_9774_ : (DDDFF)V
    //   1263: aload_1
    //   1264: invokevirtual m_5830_ : ()Z
    //   1267: ifeq -> 1370
    //   1270: aload_0
    //   1271: aload_1
    //   1272: invokevirtual m_20185_ : ()D
    //   1275: aload_1
    //   1276: invokevirtual m_20186_ : ()D
    //   1279: aload_1
    //   1280: invokevirtual m_20189_ : ()D
    //   1283: aload_1
    //   1284: iload #9
    //   1286: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;Z)Z
    //   1289: ifeq -> 1370
    //   1292: aload_1
    //   1293: astore #53
    //   1295: aload #53
    //   1297: aload_1
    //   1298: invokevirtual m_20185_ : ()D
    //   1301: aload_1
    //   1302: invokevirtual m_20186_ : ()D
    //   1305: dload #20
    //   1307: dconst_1
    //   1308: dmul
    //   1309: dsub
    //   1310: aload_1
    //   1311: invokevirtual m_20189_ : ()D
    //   1314: invokevirtual m_6021_ : (DDD)V
    //   1317: aload #53
    //   1319: instanceof net/minecraft/server/level/ServerPlayer
    //   1322: ifeq -> 1367
    //   1325: aload #53
    //   1327: checkcast net/minecraft/server/level/ServerPlayer
    //   1330: astore #54
    //   1332: aload #54
    //   1334: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1337: aload_1
    //   1338: invokevirtual m_20185_ : ()D
    //   1341: aload_1
    //   1342: invokevirtual m_20186_ : ()D
    //   1345: dload #20
    //   1347: dconst_1
    //   1348: dmul
    //   1349: dsub
    //   1350: aload_1
    //   1351: invokevirtual m_20189_ : ()D
    //   1354: aload #53
    //   1356: invokevirtual m_146908_ : ()F
    //   1359: aload #53
    //   1361: invokevirtual m_146909_ : ()F
    //   1364: invokevirtual m_9774_ : (DDDFF)V
    //   1367: iconst_1
    //   1368: istore #8
    //   1370: aload_1
    //   1371: astore #53
    //   1373: aload #53
    //   1375: aload_1
    //   1376: invokevirtual m_20185_ : ()D
    //   1379: aload_1
    //   1380: invokevirtual m_20186_ : ()D
    //   1383: aload_1
    //   1384: invokevirtual m_20189_ : ()D
    //   1387: dload #18
    //   1389: dconst_1
    //   1390: dmul
    //   1391: dadd
    //   1392: invokevirtual m_6021_ : (DDD)V
    //   1395: aload #53
    //   1397: instanceof net/minecraft/server/level/ServerPlayer
    //   1400: ifeq -> 1445
    //   1403: aload #53
    //   1405: checkcast net/minecraft/server/level/ServerPlayer
    //   1408: astore #54
    //   1410: aload #54
    //   1412: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1415: aload_1
    //   1416: invokevirtual m_20185_ : ()D
    //   1419: aload_1
    //   1420: invokevirtual m_20186_ : ()D
    //   1423: aload_1
    //   1424: invokevirtual m_20189_ : ()D
    //   1427: dload #18
    //   1429: dconst_1
    //   1430: dmul
    //   1431: dadd
    //   1432: aload #53
    //   1434: invokevirtual m_146908_ : ()F
    //   1437: aload #53
    //   1439: invokevirtual m_146909_ : ()F
    //   1442: invokevirtual m_9774_ : (DDDFF)V
    //   1445: aload_1
    //   1446: invokevirtual m_5830_ : ()Z
    //   1449: ifeq -> 1477
    //   1452: aload_0
    //   1453: aload_1
    //   1454: invokevirtual m_20185_ : ()D
    //   1457: aload_1
    //   1458: invokevirtual m_20186_ : ()D
    //   1461: aload_1
    //   1462: invokevirtual m_20189_ : ()D
    //   1465: aload_1
    //   1466: iload #9
    //   1468: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;Z)Z
    //   1471: ifeq -> 1477
    //   1474: iconst_1
    //   1475: istore #8
    //   1477: iload #8
    //   1479: ifne -> 1504
    //   1482: aload_0
    //   1483: aload_1
    //   1484: invokevirtual m_20185_ : ()D
    //   1487: aload_1
    //   1488: invokevirtual m_20186_ : ()D
    //   1491: aload_1
    //   1492: invokevirtual m_20189_ : ()D
    //   1495: aload_1
    //   1496: iload #9
    //   1498: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;Z)Z
    //   1501: ifeq -> 1798
    //   1504: aload_1
    //   1505: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1508: ldc 'Damage'
    //   1510: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1513: invokestatic sqrt : (D)D
    //   1516: dstore #34
    //   1518: iload #9
    //   1520: ifeq -> 1552
    //   1523: aload_1
    //   1524: invokevirtual m_146908_ : ()F
    //   1527: ldc 90.0
    //   1529: fadd
    //   1530: f2d
    //   1531: invokestatic toRadians : (D)D
    //   1534: dstore #44
    //   1536: aload_1
    //   1537: invokevirtual m_146909_ : ()F
    //   1540: ldc 90.0
    //   1542: fadd
    //   1543: f2d
    //   1544: invokestatic toRadians : (D)D
    //   1547: dstore #50
    //   1549: goto -> 1570
    //   1552: aload_1
    //   1553: invokevirtual m_146908_ : ()F
    //   1556: fconst_0
    //   1557: fadd
    //   1558: f2d
    //   1559: invokestatic toRadians : (D)D
    //   1562: dstore #44
    //   1564: dconst_0
    //   1565: invokestatic toRadians : (D)D
    //   1568: dstore #50
    //   1570: ldc2_w 2.0
    //   1573: dload #36
    //   1575: dmul
    //   1576: dconst_1
    //   1577: invokestatic max : (DD)D
    //   1580: ldc2_w -1.0
    //   1583: dmul
    //   1584: invokestatic round : (D)J
    //   1587: l2d
    //   1588: dstore #32
    //   1590: iconst_0
    //   1591: istore #53
    //   1593: iload #53
    //   1595: ldc2_w 2.0
    //   1598: dload #36
    //   1600: dmul
    //   1601: dconst_1
    //   1602: invokestatic max : (DD)D
    //   1605: ldc2_w 2.0
    //   1608: dmul
    //   1609: dconst_1
    //   1610: dadd
    //   1611: invokestatic round : (D)J
    //   1614: l2i
    //   1615: if_icmpge -> 1798
    //   1618: dload #10
    //   1620: dload #44
    //   1622: invokestatic cos : (D)D
    //   1625: dload #50
    //   1627: invokestatic cos : (D)D
    //   1630: dmul
    //   1631: dload #32
    //   1633: dmul
    //   1634: dadd
    //   1635: dstore #46
    //   1637: dload #12
    //   1639: dload #50
    //   1641: invokestatic sin : (D)D
    //   1644: ldc2_w -1.0
    //   1647: dmul
    //   1648: dload #32
    //   1650: dmul
    //   1651: dadd
    //   1652: dstore #42
    //   1654: dload #14
    //   1656: dload #44
    //   1658: invokestatic sin : (D)D
    //   1661: dload #50
    //   1663: invokestatic cos : (D)D
    //   1666: dmul
    //   1667: dload #32
    //   1669: dmul
    //   1670: dadd
    //   1671: dstore #38
    //   1673: iconst_0
    //   1674: istore #54
    //   1676: iload #54
    //   1678: aload_1
    //   1679: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1682: ldc 'cnt6'
    //   1684: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1687: dconst_1
    //   1688: dadd
    //   1689: invokestatic round : (D)J
    //   1692: lconst_1
    //   1693: invokestatic max : (JJ)J
    //   1696: l2i
    //   1697: if_icmpge -> 1786
    //   1700: aload_1
    //   1701: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1704: ldc_w 'BlockRange'
    //   1707: dconst_1
    //   1708: dload #36
    //   1710: dmul
    //   1711: dconst_1
    //   1712: invokestatic max : (DD)D
    //   1715: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1718: aload_1
    //   1719: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1722: ldc_w 'BlockDamage'
    //   1725: dconst_1
    //   1726: dload #34
    //   1728: ldc2_w 0.5
    //   1731: dmul
    //   1732: dadd
    //   1733: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1736: aload_1
    //   1737: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1740: ldc_w 'noParticle'
    //   1743: iconst_1
    //   1744: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1747: aload_1
    //   1748: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1751: ldc_w 'ExtinctionBlock'
    //   1754: iconst_1
    //   1755: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1758: aload_0
    //   1759: dload #46
    //   1761: dload #42
    //   1763: dload #38
    //   1765: aload_1
    //   1766: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1769: aload_1
    //   1770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1773: ldc_w 'noEffect'
    //   1776: iconst_1
    //   1777: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1780: iinc #54, 1
    //   1783: goto -> 1676
    //   1786: dload #32
    //   1788: dconst_1
    //   1789: dadd
    //   1790: dstore #32
    //   1792: iinc #53, 1
    //   1795: goto -> 1593
    //   1798: aload_1
    //   1799: invokevirtual m_5830_ : ()Z
    //   1802: ifeq -> 1833
    //   1805: aload_0
    //   1806: aload_1
    //   1807: invokevirtual m_20185_ : ()D
    //   1810: aload_1
    //   1811: invokevirtual m_20186_ : ()D
    //   1814: aload_1
    //   1815: invokevirtual m_20189_ : ()D
    //   1818: aload_1
    //   1819: iload #9
    //   1821: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;Z)Z
    //   1824: ifeq -> 1833
    //   1827: iconst_1
    //   1828: istore #8
    //   1830: goto -> 1836
    //   1833: iconst_0
    //   1834: istore #8
    //   1836: iinc #52, 1
    //   1839: goto -> 663
    //   1842: aload_1
    //   1843: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1846: ldc_w 'noEffect'
    //   1849: iconst_0
    //   1850: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1853: iload #8
    //   1855: ifne -> 1872
    //   1858: aload_1
    //   1859: invokevirtual m_6084_ : ()Z
    //   1862: ifeq -> 1872
    //   1865: dload #24
    //   1867: dconst_0
    //   1868: dcmpl
    //   1869: ifne -> 2150
    //   1872: aload_1
    //   1873: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1876: ldc 'cnt1'
    //   1878: aload_1
    //   1879: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1882: ldc 'cnt1'
    //   1884: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1887: dconst_1
    //   1888: dsub
    //   1889: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1892: aload_1
    //   1893: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1896: ldc_w 'cnt2'
    //   1899: aload_1
    //   1900: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1903: ldc_w 'cnt2'
    //   1906: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1909: dconst_1
    //   1910: dadd
    //   1911: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1914: aload_0
    //   1915: instanceof net/minecraft/world/level/Level
    //   1918: ifeq -> 2045
    //   1921: aload_0
    //   1922: checkcast net/minecraft/world/level/Level
    //   1925: astore #52
    //   1927: aload #52
    //   1929: invokevirtual m_5776_ : ()Z
    //   1932: ifne -> 1993
    //   1935: aload #52
    //   1937: aconst_null
    //   1938: dload #10
    //   1940: dload #12
    //   1942: dload #14
    //   1944: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1947: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1950: new net/minecraft/resources/ResourceLocation
    //   1953: dup
    //   1954: ldc_w 'entity.generic.explode'
    //   1957: invokespecial <init> : (Ljava/lang/String;)V
    //   1960: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1965: checkcast net/minecraft/sounds/SoundEvent
    //   1968: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1971: dconst_1
    //   1972: dload #40
    //   1974: dmul
    //   1975: d2f
    //   1976: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1979: ldc2_w 0.8
    //   1982: dconst_1
    //   1983: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1986: d2f
    //   1987: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1990: goto -> 2045
    //   1993: aload #52
    //   1995: dload #10
    //   1997: dload #12
    //   1999: dload #14
    //   2001: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2004: new net/minecraft/resources/ResourceLocation
    //   2007: dup
    //   2008: ldc_w 'entity.generic.explode'
    //   2011: invokespecial <init> : (Ljava/lang/String;)V
    //   2014: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2019: checkcast net/minecraft/sounds/SoundEvent
    //   2022: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2025: dconst_1
    //   2026: dload #40
    //   2028: dmul
    //   2029: d2f
    //   2030: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2033: ldc2_w 0.8
    //   2036: dconst_1
    //   2037: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2040: d2f
    //   2041: iconst_0
    //   2042: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2045: iconst_0
    //   2046: istore #52
    //   2048: iload #52
    //   2050: ldc2_w 8.0
    //   2053: dload #40
    //   2055: dmul
    //   2056: d2i
    //   2057: if_icmpge -> 2150
    //   2060: aload_0
    //   2061: dconst_1
    //   2062: iload #9
    //   2064: ifeq -> 2071
    //   2067: dconst_0
    //   2068: goto -> 2074
    //   2071: ldc2_w 180.0
    //   2074: aload_1
    //   2075: invokevirtual m_146909_ : ()F
    //   2078: f2d
    //   2079: iload #9
    //   2081: ifeq -> 2103
    //   2084: ldc2_w 180.0
    //   2087: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2090: ldc2_w -0.5
    //   2093: ldc2_w 0.5
    //   2096: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2099: dmul
    //   2100: goto -> 2104
    //   2103: dconst_0
    //   2104: dadd
    //   2105: ldc2_w 0.5
    //   2108: dload #40
    //   2110: dmul
    //   2111: ldc2_w 2.0
    //   2114: dload #40
    //   2116: dmul
    //   2117: dconst_0
    //   2118: ldc2_w 4.0
    //   2121: dload #10
    //   2123: dload #10
    //   2125: dload #12
    //   2127: dload #12
    //   2129: aload_1
    //   2130: invokevirtual m_146908_ : ()F
    //   2133: f2d
    //   2134: dload #14
    //   2136: dload #14
    //   2138: ldc_w 'minecraft:crit'
    //   2141: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDDDLjava/lang/String;)V
    //   2144: iinc #52, 1
    //   2147: goto -> 2048
    //   2150: aload_1
    //   2151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2154: ldc 'cnt1'
    //   2156: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2159: ldc2_w 10.0
    //   2162: aload_1
    //   2163: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2166: ldc 'cnt6'
    //   2168: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2171: dconst_0
    //   2172: invokestatic max : (DD)D
    //   2175: ldc2_w 5.0
    //   2178: invokestatic min : (DD)D
    //   2181: dadd
    //   2182: dcmpl
    //   2183: ifgt -> 2223
    //   2186: aload_1
    //   2187: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2190: ldc_w 'cnt2'
    //   2193: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2196: aload_1
    //   2197: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2200: ldc 'cnt6'
    //   2202: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2205: ldc2_w 5.0
    //   2208: dadd
    //   2209: ldc2_w 15.0
    //   2212: invokestatic min : (DD)D
    //   2215: dconst_1
    //   2216: invokestatic max : (DD)D
    //   2219: dcmpl
    //   2220: ifle -> 2329
    //   2223: aload_1
    //   2224: astore #52
    //   2226: aload #52
    //   2228: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2231: invokevirtual m_5776_ : ()Z
    //   2234: ifne -> 2329
    //   2237: aload #52
    //   2239: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2242: ifnull -> 2329
    //   2245: aload #52
    //   2247: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2250: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2253: new net/minecraft/commands/CommandSourceStack
    //   2256: dup
    //   2257: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2260: aload #52
    //   2262: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2265: aload #52
    //   2267: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2270: aload #52
    //   2272: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2275: instanceof net/minecraft/server/level/ServerLevel
    //   2278: ifeq -> 2292
    //   2281: aload #52
    //   2283: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2286: checkcast net/minecraft/server/level/ServerLevel
    //   2289: goto -> 2293
    //   2292: aconst_null
    //   2293: iconst_4
    //   2294: aload #52
    //   2296: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2299: invokeinterface getString : ()Ljava/lang/String;
    //   2304: aload #52
    //   2306: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2309: aload #52
    //   2311: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2314: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2317: aload #52
    //   2319: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2322: ldc_w 'kill @s'
    //   2325: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2328: pop
    //   2329: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #29	-> 0
    //   #30	-> 4
    //   #31	-> 5
    //   #32	-> 7
    //   #33	-> 9
    //   #34	-> 12
    //   #35	-> 15
    //   #36	-> 18
    //   #37	-> 21
    //   #38	-> 24
    //   #39	-> 27
    //   #40	-> 30
    //   #41	-> 33
    //   #42	-> 36
    //   #43	-> 39
    //   #44	-> 42
    //   #45	-> 45
    //   #46	-> 48
    //   #47	-> 51
    //   #48	-> 54
    //   #49	-> 57
    //   #50	-> 60
    //   #51	-> 63
    //   #52	-> 66
    //   #53	-> 69
    //   #54	-> 72
    //   #55	-> 75
    //   #56	-> 78
    //   #57	-> 81
    //   #58	-> 84
    //   #59	-> 87
    //   #60	-> 90
    //   #61	-> 145
    //   #62	-> 157
    //   #63	-> 190
    //   #64	-> 204
    //   #65	-> 263
    //   #63	-> 271
    //   #67	-> 277
    //   #68	-> 283
    //   #69	-> 289
    //   #70	-> 295
    //   #71	-> 312
    //   #72	-> 318
    //   #73	-> 329
    //   #74	-> 343
    //   #75	-> 354
    //   #76	-> 374
    //   #77	-> 386
    //   #78	-> 396
    //   #79	-> 399
    //   #81	-> 405
    //   #83	-> 410
    //   #84	-> 425
    //   #85	-> 474
    //   #86	-> 520
    //   #84	-> 542
    //   #83	-> 545
    //   #88	-> 551
    //   #89	-> 565
    //   #90	-> 579
    //   #91	-> 593
    //   #92	-> 610
    //   #93	-> 632
    //   #94	-> 639
    //   #95	-> 646
    //   #96	-> 653
    //   #98	-> 660
    //   #99	-> 675
    //   #100	-> 681
    //   #101	-> 687
    //   #102	-> 693
    //   #103	-> 699
    //   #104	-> 706
    //   #105	-> 716
    //   #106	-> 721
    //   #107	-> 734
    //   #109	-> 750
    //   #110	-> 762
    //   #112	-> 768
    //   #113	-> 776
    //   #114	-> 785
    //   #115	-> 804
    //   #116	-> 821
    //   #117	-> 840
    //   #118	-> 855
    //   #119	-> 870
    //   #120	-> 882
    //   #121	-> 892
    //   #122	-> 903
    //   #124	-> 908
    //   #125	-> 923
    //   #126	-> 965
    //   #127	-> 996
    //   #128	-> 1002
    //   #129	-> 1010
    //   #130	-> 1045
    //   #131	-> 1055
    //   #132	-> 1058
    //   #137	-> 1061
    //   #140	-> 1064
    //   #113	-> 1075
    //   #144	-> 1081
    //   #145	-> 1084
    //   #146	-> 1106
    //   #147	-> 1121
    //   #149	-> 1156
    //   #150	-> 1185
    //   #153	-> 1188
    //   #154	-> 1191
    //   #155	-> 1213
    //   #156	-> 1228
    //   #158	-> 1263
    //   #160	-> 1292
    //   #161	-> 1295
    //   #162	-> 1317
    //   #163	-> 1332
    //   #165	-> 1367
    //   #168	-> 1370
    //   #169	-> 1373
    //   #170	-> 1395
    //   #171	-> 1410
    //   #173	-> 1445
    //   #174	-> 1474
    //   #176	-> 1477
    //   #177	-> 1504
    //   #178	-> 1518
    //   #179	-> 1523
    //   #180	-> 1536
    //   #182	-> 1552
    //   #183	-> 1564
    //   #185	-> 1570
    //   #186	-> 1590
    //   #187	-> 1618
    //   #188	-> 1637
    //   #189	-> 1654
    //   #190	-> 1673
    //   #191	-> 1700
    //   #192	-> 1718
    //   #193	-> 1736
    //   #194	-> 1747
    //   #195	-> 1758
    //   #196	-> 1769
    //   #190	-> 1780
    //   #198	-> 1786
    //   #186	-> 1792
    //   #201	-> 1798
    //   #202	-> 1827
    //   #204	-> 1833
    //   #98	-> 1836
    //   #207	-> 1842
    //   #208	-> 1853
    //   #209	-> 1872
    //   #210	-> 1892
    //   #211	-> 1914
    //   #212	-> 1927
    //   #213	-> 1935
    //   #214	-> 1976
    //   #213	-> 1987
    //   #216	-> 1993
    //   #220	-> 2045
    //   #221	-> 2060
    //   #222	-> 2130
    //   #221	-> 2141
    //   #220	-> 2144
    //   #225	-> 2150
    //   #226	-> 2187
    //   #228	-> 2223
    //   #229	-> 2226
    //   #230	-> 2245
    //   #231	-> 2296
    //   #230	-> 2325
    //   #235	-> 2329
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   103	40	52	_livingEntity0	Lnet/minecraft/world/entity/LivingEntity;
    //   217	40	54	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   170	107	53	_livingEntity4	Lnet/minecraft/world/entity/LivingEntity;
    //   413	138	52	index0	I
    //   996	65	57	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   923	141	54	_center	Lnet/minecraft/world/phys/Vec3;
    //   965	99	55	_entfound	Ljava/util/List;
    //   779	302	53	index2	I
    //   1121	35	54	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1084	72	53	_ent	Lnet/minecraft/world/entity/Entity;
    //   1228	35	54	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1191	72	53	_ent	Lnet/minecraft/world/entity/Entity;
    //   1332	35	54	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1295	72	53	_ent	Lnet/minecraft/world/entity/Entity;
    //   1410	35	54	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1373	72	53	_ent	Lnet/minecraft/world/entity/Entity;
    //   1676	110	54	index4	I
    //   1593	205	53	index3	I
    //   663	1179	52	index1	I
    //   1927	118	52	_level	Lnet/minecraft/world/level/Level;
    //   2048	102	52	index5	I
    //   2226	103	52	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2330	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2330	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2323	2	entity_a	Lnet/minecraft/world/entity/Entity;
    //   9	2321	3	logic_attack	Z
    //   12	2318	4	skull	Z
    //   15	2315	5	flame	Z
    //   18	2312	6	granite	Z
    //   21	2309	7	energy_wave	Z
    //   24	2306	8	logic_a	Z
    //   27	2303	9	vertical	Z
    //   30	2300	10	x_pos	D
    //   33	2297	12	y_pos	D
    //   36	2294	14	z_pos	D
    //   39	2291	16	dis	D
    //   42	2288	18	z_power	D
    //   45	2285	20	y_power	D
    //   48	2282	22	x_power	D
    //   51	2279	24	speed	D
    //   54	2276	26	CNT6	D
    //   57	2273	28	speed2	D
    //   60	2270	30	range_fix	D
    //   63	2267	32	distance	D
    //   66	2264	34	d	D
    //   69	2261	36	range2	D
    //   72	2258	38	z_center	D
    //   75	2255	40	range	D
    //   78	2252	42	y_center	D
    //   81	2249	44	yaw	D
    //   84	2246	46	x_center	D
    //   87	2243	48	num1	D
    //   90	2240	50	pitch	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   965	99	55	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AISlashProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */