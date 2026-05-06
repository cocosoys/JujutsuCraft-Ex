package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIProjectileSlashProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: aconst_null
    //   10: astore #4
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
    //   54: dconst_0
    //   55: dstore #33
    //   57: dconst_0
    //   58: dstore #35
    //   60: dconst_0
    //   61: dstore #37
    //   63: dconst_0
    //   64: dstore #39
    //   66: aload_1
    //   67: instanceof net/minecraft/world/entity/LivingEntity
    //   70: ifeq -> 119
    //   73: aload_1
    //   74: checkcast net/minecraft/world/entity/LivingEntity
    //   77: astore #41
    //   79: aload #41
    //   81: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   84: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   87: invokevirtual get : ()Ljava/lang/Object;
    //   90: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   93: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   96: ifeq -> 119
    //   99: aload #41
    //   101: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   104: invokevirtual get : ()Ljava/lang/Object;
    //   107: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   110: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   113: invokevirtual m_22115_ : ()D
    //   116: goto -> 120
    //   119: dconst_0
    //   120: aload_1
    //   121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   124: ldc 'size'
    //   126: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   129: dcmpg
    //   130: ifge -> 253
    //   133: aload_1
    //   134: instanceof net/minecraft/world/entity/LivingEntity
    //   137: ifeq -> 253
    //   140: aload_1
    //   141: checkcast net/minecraft/world/entity/LivingEntity
    //   144: astore #42
    //   146: aload #42
    //   148: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   151: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   154: invokevirtual get : ()Ljava/lang/Object;
    //   157: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   160: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   163: ifeq -> 253
    //   166: aload #42
    //   168: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   171: invokevirtual get : ()Ljava/lang/Object;
    //   174: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   177: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   180: aload_1
    //   181: instanceof net/minecraft/world/entity/LivingEntity
    //   184: ifeq -> 233
    //   187: aload_1
    //   188: checkcast net/minecraft/world/entity/LivingEntity
    //   191: astore #43
    //   193: aload #43
    //   195: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   198: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   201: invokevirtual get : ()Ljava/lang/Object;
    //   204: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   207: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   210: ifeq -> 233
    //   213: aload #43
    //   215: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   218: invokevirtual get : ()Ljava/lang/Object;
    //   221: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   224: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   227: invokevirtual m_22115_ : ()D
    //   230: goto -> 234
    //   233: dconst_0
    //   234: ldc2_w 0.5
    //   237: dadd
    //   238: aload_1
    //   239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   242: ldc 'size'
    //   244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   247: invokestatic min : (DD)D
    //   250: invokevirtual m_22100_ : (D)V
    //   253: aload_1
    //   254: invokevirtual m_20185_ : ()D
    //   257: dstore #15
    //   259: aload_1
    //   260: invokevirtual m_20186_ : ()D
    //   263: dstore #37
    //   265: aload_1
    //   266: invokevirtual m_20189_ : ()D
    //   269: dstore #17
    //   271: dconst_1
    //   272: aload_1
    //   273: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   276: ldc 'cnt6'
    //   278: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   281: ldc2_w 0.1
    //   284: dmul
    //   285: dadd
    //   286: dstore #25
    //   288: aload_1
    //   289: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   292: dstore #13
    //   294: dconst_1
    //   295: dload #13
    //   297: invokestatic sqrt : (D)D
    //   300: invokestatic max : (DD)D
    //   303: dstore #9
    //   305: aload_0
    //   306: aload_1
    //   307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   310: ldc 'OWNER_UUID'
    //   312: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   315: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   318: astore #4
    //   320: aload_1
    //   321: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Ljava/lang/String;
    //   324: ldc 'vertical'
    //   326: invokevirtual contains : (Ljava/lang/CharSequence;)Z
    //   329: istore_3
    //   330: aload_1
    //   331: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   334: ldc 'cnt1'
    //   336: aload_1
    //   337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   340: ldc 'cnt1'
    //   342: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   345: dconst_1
    //   346: dadd
    //   347: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   350: aload_1
    //   351: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   354: ldc 'Stop'
    //   356: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   359: ifeq -> 418
    //   362: aload_1
    //   363: instanceof net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   366: ifeq -> 395
    //   369: aload_1
    //   370: checkcast net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   373: astore #41
    //   375: aload #41
    //   377: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   380: getstatic net/mcreator/jujutsucraft/entity/ProjectileSlashEntity.DATA_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   383: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   386: checkcast java/lang/Integer
    //   389: invokevirtual intValue : ()I
    //   392: goto -> 396
    //   395: iconst_0
    //   396: iconst_1
    //   397: if_icmpeq -> 418
    //   400: aload_1
    //   401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   404: ldc 'Stop'
    //   406: iconst_0
    //   407: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   410: iconst_1
    //   411: istore_2
    //   412: dconst_0
    //   413: dstore #21
    //   415: goto -> 423
    //   418: ldc2_w 2.0
    //   421: dstore #21
    //   423: aload_1
    //   424: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   427: ldc 'x_power'
    //   429: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   432: dload #21
    //   434: dmul
    //   435: dstore #33
    //   437: aload_1
    //   438: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   441: ldc 'y_power'
    //   443: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   446: dload #21
    //   448: dmul
    //   449: dstore #27
    //   451: aload_1
    //   452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   455: ldc 'z_power'
    //   457: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   460: dload #21
    //   462: dmul
    //   463: dstore #29
    //   465: aload_1
    //   466: new net/minecraft/world/phys/Vec3
    //   469: dup
    //   470: dload #33
    //   472: dload #27
    //   474: dload #29
    //   476: invokespecial <init> : (DDD)V
    //   479: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   482: dload #33
    //   484: dload #33
    //   486: dmul
    //   487: dload #27
    //   489: dload #27
    //   491: dmul
    //   492: dadd
    //   493: dload #29
    //   495: dload #29
    //   497: dmul
    //   498: dadd
    //   499: invokestatic sqrt : (D)D
    //   502: dstore #5
    //   504: dload #5
    //   506: dconst_1
    //   507: dcmpl
    //   508: ifle -> 532
    //   511: dload #33
    //   513: dload #5
    //   515: ddiv
    //   516: dstore #33
    //   518: dload #27
    //   520: dload #5
    //   522: ddiv
    //   523: dstore #27
    //   525: dload #29
    //   527: dload #5
    //   529: ddiv
    //   530: dstore #29
    //   532: iconst_0
    //   533: istore #41
    //   535: iload #41
    //   537: dload #5
    //   539: dconst_1
    //   540: invokestatic max : (DD)D
    //   543: d2i
    //   544: if_icmpge -> 1831
    //   547: aload_1
    //   548: invokevirtual m_20185_ : ()D
    //   551: dstore #15
    //   553: aload_1
    //   554: invokevirtual m_20186_ : ()D
    //   557: dstore #37
    //   559: aload_1
    //   560: invokevirtual m_20189_ : ()D
    //   563: dstore #17
    //   565: dload #35
    //   567: dconst_1
    //   568: dadd
    //   569: dstore #35
    //   571: dload #35
    //   573: dconst_0
    //   574: dcmpl
    //   575: ifle -> 1044
    //   578: ldc2_w -1.5
    //   581: dload #13
    //   583: dmul
    //   584: dconst_1
    //   585: dadd
    //   586: dstore #35
    //   588: iload_3
    //   589: ifeq -> 621
    //   592: aload_1
    //   593: invokevirtual m_146908_ : ()F
    //   596: ldc 90.0
    //   598: fadd
    //   599: f2d
    //   600: invokestatic toRadians : (D)D
    //   603: dstore #23
    //   605: aload_1
    //   606: invokevirtual m_146909_ : ()F
    //   609: ldc 90.0
    //   611: fadd
    //   612: f2d
    //   613: invokestatic toRadians : (D)D
    //   616: dstore #39
    //   618: goto -> 639
    //   621: aload_1
    //   622: invokevirtual m_146908_ : ()F
    //   625: fconst_0
    //   626: fadd
    //   627: f2d
    //   628: invokestatic toRadians : (D)D
    //   631: dstore #23
    //   633: dconst_0
    //   634: invokestatic toRadians : (D)D
    //   637: dstore #39
    //   639: ldc2_w -3.0
    //   642: dload #13
    //   644: dmul
    //   645: dstore #5
    //   647: iconst_0
    //   648: istore #42
    //   650: iload #42
    //   652: iconst_5
    //   653: if_icmpge -> 1044
    //   656: dload #15
    //   658: dload #23
    //   660: invokestatic cos : (D)D
    //   663: dload #39
    //   665: invokestatic cos : (D)D
    //   668: dmul
    //   669: dload #5
    //   671: dmul
    //   672: dadd
    //   673: dstore #31
    //   675: dload #37
    //   677: dload #39
    //   679: invokestatic sin : (D)D
    //   682: ldc2_w -1.0
    //   685: dmul
    //   686: dload #5
    //   688: dmul
    //   689: dadd
    //   690: dstore #19
    //   692: dload #17
    //   694: dload #23
    //   696: invokestatic sin : (D)D
    //   699: dload #39
    //   701: invokestatic cos : (D)D
    //   704: dmul
    //   705: dload #5
    //   707: dmul
    //   708: dadd
    //   709: dstore #11
    //   711: aload_1
    //   712: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   715: ldc 'Damage'
    //   717: ldc2_w 15.0
    //   720: dload #25
    //   722: dmul
    //   723: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   726: aload_1
    //   727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   730: ldc 'Range'
    //   732: ldc2_w 3.0
    //   735: dload #13
    //   737: dmul
    //   738: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   741: aload_1
    //   742: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   745: ldc 'effect'
    //   747: ldc2_w 4.0
    //   750: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   753: aload_1
    //   754: instanceof net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   757: ifeq -> 786
    //   760: aload_1
    //   761: checkcast net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   764: astore #43
    //   766: aload #43
    //   768: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   771: getstatic net/mcreator/jujutsucraft/entity/ProjectileSlashEntity.DATA_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   774: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   777: checkcast java/lang/Integer
    //   780: invokevirtual intValue : ()I
    //   783: goto -> 787
    //   786: iconst_0
    //   787: iconst_1
    //   788: if_icmpne -> 828
    //   791: aload_1
    //   792: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   795: ldc 'ignore'
    //   797: iconst_1
    //   798: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   801: aload_1
    //   802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   805: ldc 'effectConfirm'
    //   807: ldc2_w 3.0
    //   810: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   813: aload_1
    //   814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   817: ldc 'knockback'
    //   819: ldc2_w 0.5
    //   822: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   825: goto -> 857
    //   828: aload_1
    //   829: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   832: ldc 'knockback'
    //   834: dconst_1
    //   835: dload #25
    //   837: dmul
    //   838: ldc2_w 0.95
    //   841: aload_1
    //   842: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   845: ldc 'cnt_life'
    //   847: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   850: invokestatic pow : (DD)D
    //   853: dmul
    //   854: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   857: aload_0
    //   858: dload #31
    //   860: dload #19
    //   862: dload #11
    //   864: aload_1
    //   865: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   868: iload_2
    //   869: ifne -> 1027
    //   872: new net/minecraft/world/phys/Vec3
    //   875: dup
    //   876: dload #31
    //   878: dload #19
    //   880: dload #11
    //   882: invokespecial <init> : (DDD)V
    //   885: astore #43
    //   887: aload_0
    //   888: ldc net/minecraft/world/entity/Entity
    //   890: new net/minecraft/world/phys/AABB
    //   893: dup
    //   894: aload #43
    //   896: aload #43
    //   898: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   901: aload_1
    //   902: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   905: ldc 'Range'
    //   907: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   910: ldc2_w 2.0
    //   913: ddiv
    //   914: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   917: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   922: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   927: astore #44
    //   929: aload #44
    //   931: invokeinterface iterator : ()Ljava/util/Iterator;
    //   936: astore #45
    //   938: aload #45
    //   940: invokeinterface hasNext : ()Z
    //   945: ifeq -> 1027
    //   948: aload #45
    //   950: invokeinterface next : ()Ljava/lang/Object;
    //   955: checkcast net/minecraft/world/entity/Entity
    //   958: astore #46
    //   960: aload_1
    //   961: aload #46
    //   963: if_acmpeq -> 1024
    //   966: aload #46
    //   968: instanceof net/minecraft/world/entity/LivingEntity
    //   971: ifeq -> 1024
    //   974: aload #46
    //   976: invokevirtual m_6084_ : ()Z
    //   979: ifeq -> 1024
    //   982: aload #46
    //   984: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   987: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   990: new net/minecraft/resources/ResourceLocation
    //   993: dup
    //   994: ldc_w 'forge:ranged_ammo'
    //   997: invokespecial <init> : (Ljava/lang/String;)V
    //   1000: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1003: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1006: ifne -> 1024
    //   1009: aload_0
    //   1010: aload_1
    //   1011: aload #46
    //   1013: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1016: ifeq -> 1024
    //   1019: iconst_1
    //   1020: istore_2
    //   1021: goto -> 1027
    //   1024: goto -> 938
    //   1027: dload #5
    //   1029: ldc2_w 1.5
    //   1032: dload #13
    //   1034: dmul
    //   1035: dadd
    //   1036: dstore #5
    //   1038: iinc #42, 1
    //   1041: goto -> 650
    //   1044: aload_1
    //   1045: astore #42
    //   1047: aload #42
    //   1049: aload_1
    //   1050: invokevirtual m_20185_ : ()D
    //   1053: dload #33
    //   1055: dconst_1
    //   1056: dmul
    //   1057: dadd
    //   1058: aload_1
    //   1059: invokevirtual m_20186_ : ()D
    //   1062: aload_1
    //   1063: invokevirtual m_20189_ : ()D
    //   1066: invokevirtual m_6021_ : (DDD)V
    //   1069: aload #42
    //   1071: instanceof net/minecraft/server/level/ServerPlayer
    //   1074: ifeq -> 1119
    //   1077: aload #42
    //   1079: checkcast net/minecraft/server/level/ServerPlayer
    //   1082: astore #43
    //   1084: aload #43
    //   1086: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1089: aload_1
    //   1090: invokevirtual m_20185_ : ()D
    //   1093: dload #33
    //   1095: dconst_1
    //   1096: dmul
    //   1097: dadd
    //   1098: aload_1
    //   1099: invokevirtual m_20186_ : ()D
    //   1102: aload_1
    //   1103: invokevirtual m_20189_ : ()D
    //   1106: aload #42
    //   1108: invokevirtual m_146908_ : ()F
    //   1111: aload #42
    //   1113: invokevirtual m_146909_ : ()F
    //   1116: invokevirtual m_9774_ : (DDDFF)V
    //   1119: aload_1
    //   1120: invokevirtual m_5830_ : ()Z
    //   1123: ifeq -> 1149
    //   1126: aload_0
    //   1127: aload_1
    //   1128: invokevirtual m_20185_ : ()D
    //   1131: aload_1
    //   1132: invokevirtual m_20186_ : ()D
    //   1135: aload_1
    //   1136: invokevirtual m_20189_ : ()D
    //   1139: aload_1
    //   1140: iload_3
    //   1141: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;Z)Z
    //   1144: ifeq -> 1149
    //   1147: iconst_1
    //   1148: istore_2
    //   1149: aload_1
    //   1150: astore #42
    //   1152: aload #42
    //   1154: aload_1
    //   1155: invokevirtual m_20185_ : ()D
    //   1158: aload_1
    //   1159: invokevirtual m_20186_ : ()D
    //   1162: dload #27
    //   1164: dconst_1
    //   1165: dmul
    //   1166: dadd
    //   1167: aload_1
    //   1168: invokevirtual m_20189_ : ()D
    //   1171: invokevirtual m_6021_ : (DDD)V
    //   1174: aload #42
    //   1176: instanceof net/minecraft/server/level/ServerPlayer
    //   1179: ifeq -> 1224
    //   1182: aload #42
    //   1184: checkcast net/minecraft/server/level/ServerPlayer
    //   1187: astore #43
    //   1189: aload #43
    //   1191: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1194: aload_1
    //   1195: invokevirtual m_20185_ : ()D
    //   1198: aload_1
    //   1199: invokevirtual m_20186_ : ()D
    //   1202: dload #27
    //   1204: dconst_1
    //   1205: dmul
    //   1206: dadd
    //   1207: aload_1
    //   1208: invokevirtual m_20189_ : ()D
    //   1211: aload #42
    //   1213: invokevirtual m_146908_ : ()F
    //   1216: aload #42
    //   1218: invokevirtual m_146909_ : ()F
    //   1221: invokevirtual m_9774_ : (DDDFF)V
    //   1224: aload_1
    //   1225: invokevirtual m_5830_ : ()Z
    //   1228: ifeq -> 1329
    //   1231: aload_0
    //   1232: aload_1
    //   1233: invokevirtual m_20185_ : ()D
    //   1236: aload_1
    //   1237: invokevirtual m_20186_ : ()D
    //   1240: aload_1
    //   1241: invokevirtual m_20189_ : ()D
    //   1244: aload_1
    //   1245: iload_3
    //   1246: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;Z)Z
    //   1249: ifeq -> 1329
    //   1252: aload_1
    //   1253: astore #42
    //   1255: aload #42
    //   1257: aload_1
    //   1258: invokevirtual m_20185_ : ()D
    //   1261: aload_1
    //   1262: invokevirtual m_20186_ : ()D
    //   1265: dload #27
    //   1267: dconst_1
    //   1268: dmul
    //   1269: dsub
    //   1270: aload_1
    //   1271: invokevirtual m_20189_ : ()D
    //   1274: invokevirtual m_6021_ : (DDD)V
    //   1277: aload #42
    //   1279: instanceof net/minecraft/server/level/ServerPlayer
    //   1282: ifeq -> 1327
    //   1285: aload #42
    //   1287: checkcast net/minecraft/server/level/ServerPlayer
    //   1290: astore #43
    //   1292: aload #43
    //   1294: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1297: aload_1
    //   1298: invokevirtual m_20185_ : ()D
    //   1301: aload_1
    //   1302: invokevirtual m_20186_ : ()D
    //   1305: dload #27
    //   1307: dconst_1
    //   1308: dmul
    //   1309: dsub
    //   1310: aload_1
    //   1311: invokevirtual m_20189_ : ()D
    //   1314: aload #42
    //   1316: invokevirtual m_146908_ : ()F
    //   1319: aload #42
    //   1321: invokevirtual m_146909_ : ()F
    //   1324: invokevirtual m_9774_ : (DDDFF)V
    //   1327: iconst_1
    //   1328: istore_2
    //   1329: aload_1
    //   1330: astore #42
    //   1332: aload #42
    //   1334: aload_1
    //   1335: invokevirtual m_20185_ : ()D
    //   1338: aload_1
    //   1339: invokevirtual m_20186_ : ()D
    //   1342: aload_1
    //   1343: invokevirtual m_20189_ : ()D
    //   1346: dload #29
    //   1348: dconst_1
    //   1349: dmul
    //   1350: dadd
    //   1351: invokevirtual m_6021_ : (DDD)V
    //   1354: aload #42
    //   1356: instanceof net/minecraft/server/level/ServerPlayer
    //   1359: ifeq -> 1404
    //   1362: aload #42
    //   1364: checkcast net/minecraft/server/level/ServerPlayer
    //   1367: astore #43
    //   1369: aload #43
    //   1371: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1374: aload_1
    //   1375: invokevirtual m_20185_ : ()D
    //   1378: aload_1
    //   1379: invokevirtual m_20186_ : ()D
    //   1382: aload_1
    //   1383: invokevirtual m_20189_ : ()D
    //   1386: dload #29
    //   1388: dconst_1
    //   1389: dmul
    //   1390: dadd
    //   1391: aload #42
    //   1393: invokevirtual m_146908_ : ()F
    //   1396: aload #42
    //   1398: invokevirtual m_146909_ : ()F
    //   1401: invokevirtual m_9774_ : (DDDFF)V
    //   1404: aload_1
    //   1405: invokevirtual m_5830_ : ()Z
    //   1408: ifeq -> 1434
    //   1411: aload_0
    //   1412: aload_1
    //   1413: invokevirtual m_20185_ : ()D
    //   1416: aload_1
    //   1417: invokevirtual m_20186_ : ()D
    //   1420: aload_1
    //   1421: invokevirtual m_20189_ : ()D
    //   1424: aload_1
    //   1425: iload_3
    //   1426: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;Z)Z
    //   1429: ifeq -> 1434
    //   1432: iconst_1
    //   1433: istore_2
    //   1434: iload_2
    //   1435: ifne -> 1459
    //   1438: aload_0
    //   1439: aload_1
    //   1440: invokevirtual m_20185_ : ()D
    //   1443: aload_1
    //   1444: invokevirtual m_20186_ : ()D
    //   1447: aload_1
    //   1448: invokevirtual m_20189_ : ()D
    //   1451: aload_1
    //   1452: iload_3
    //   1453: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;Z)Z
    //   1456: ifeq -> 1752
    //   1459: aload_1
    //   1460: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1463: ldc 'Damage'
    //   1465: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1468: invokestatic sqrt : (D)D
    //   1471: dstore #7
    //   1473: iload_3
    //   1474: ifeq -> 1506
    //   1477: aload_1
    //   1478: invokevirtual m_146908_ : ()F
    //   1481: ldc 90.0
    //   1483: fadd
    //   1484: f2d
    //   1485: invokestatic toRadians : (D)D
    //   1488: dstore #23
    //   1490: aload_1
    //   1491: invokevirtual m_146909_ : ()F
    //   1494: ldc 90.0
    //   1496: fadd
    //   1497: f2d
    //   1498: invokestatic toRadians : (D)D
    //   1501: dstore #39
    //   1503: goto -> 1524
    //   1506: aload_1
    //   1507: invokevirtual m_146908_ : ()F
    //   1510: fconst_0
    //   1511: fadd
    //   1512: f2d
    //   1513: invokestatic toRadians : (D)D
    //   1516: dstore #23
    //   1518: dconst_0
    //   1519: invokestatic toRadians : (D)D
    //   1522: dstore #39
    //   1524: ldc2_w 4.0
    //   1527: dload #9
    //   1529: dmul
    //   1530: dconst_1
    //   1531: invokestatic max : (DD)D
    //   1534: ldc2_w -2.0
    //   1537: dmul
    //   1538: invokestatic round : (D)J
    //   1541: l2d
    //   1542: dstore #5
    //   1544: iconst_0
    //   1545: istore #42
    //   1547: iload #42
    //   1549: ldc2_w 4.0
    //   1552: dload #9
    //   1554: dmul
    //   1555: dconst_1
    //   1556: invokestatic max : (DD)D
    //   1559: ldc2_w 4.0
    //   1562: dmul
    //   1563: dconst_1
    //   1564: dadd
    //   1565: invokestatic round : (D)J
    //   1568: l2i
    //   1569: if_icmpge -> 1752
    //   1572: dload #15
    //   1574: dload #23
    //   1576: invokestatic cos : (D)D
    //   1579: dload #39
    //   1581: invokestatic cos : (D)D
    //   1584: dmul
    //   1585: dload #5
    //   1587: dmul
    //   1588: dadd
    //   1589: dstore #31
    //   1591: dload #37
    //   1593: dload #39
    //   1595: invokestatic sin : (D)D
    //   1598: ldc2_w -1.0
    //   1601: dmul
    //   1602: dload #5
    //   1604: dmul
    //   1605: dadd
    //   1606: dstore #19
    //   1608: dload #17
    //   1610: dload #23
    //   1612: invokestatic sin : (D)D
    //   1615: dload #39
    //   1617: invokestatic cos : (D)D
    //   1620: dmul
    //   1621: dload #5
    //   1623: dmul
    //   1624: dadd
    //   1625: dstore #11
    //   1627: iconst_0
    //   1628: istore #43
    //   1630: iload #43
    //   1632: aload_1
    //   1633: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1636: ldc 'cnt6'
    //   1638: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1641: dconst_1
    //   1642: dadd
    //   1643: invokestatic round : (D)J
    //   1646: lconst_1
    //   1647: invokestatic max : (JJ)J
    //   1650: l2i
    //   1651: if_icmpge -> 1740
    //   1654: aload_1
    //   1655: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1658: ldc_w 'BlockRange'
    //   1661: dconst_1
    //   1662: dload #9
    //   1664: dmul
    //   1665: dconst_1
    //   1666: invokestatic max : (DD)D
    //   1669: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1672: aload_1
    //   1673: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1676: ldc_w 'BlockDamage'
    //   1679: dconst_1
    //   1680: dload #7
    //   1682: ldc2_w 0.5
    //   1685: dmul
    //   1686: dadd
    //   1687: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1690: aload_1
    //   1691: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1694: ldc_w 'noParticle'
    //   1697: iconst_1
    //   1698: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1701: aload_1
    //   1702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1705: ldc_w 'ExtinctionBlock'
    //   1708: iconst_1
    //   1709: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1712: aload_0
    //   1713: dload #31
    //   1715: dload #19
    //   1717: dload #11
    //   1719: aload_1
    //   1720: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1723: aload_1
    //   1724: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1727: ldc_w 'noEffect'
    //   1730: iconst_1
    //   1731: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1734: iinc #43, 1
    //   1737: goto -> 1630
    //   1740: dload #5
    //   1742: dconst_1
    //   1743: dadd
    //   1744: dstore #5
    //   1746: iinc #42, 1
    //   1749: goto -> 1547
    //   1752: aload_1
    //   1753: invokevirtual m_5830_ : ()Z
    //   1756: ifeq -> 1823
    //   1759: aload_0
    //   1760: aload_1
    //   1761: invokevirtual m_20185_ : ()D
    //   1764: aload_1
    //   1765: invokevirtual m_20186_ : ()D
    //   1768: aload_1
    //   1769: invokevirtual m_20189_ : ()D
    //   1772: aload_1
    //   1773: iload_3
    //   1774: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;Z)Z
    //   1777: ifeq -> 1823
    //   1780: iconst_1
    //   1781: istore_2
    //   1782: aload_1
    //   1783: instanceof net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   1786: ifeq -> 1815
    //   1789: aload_1
    //   1790: checkcast net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   1793: astore #42
    //   1795: aload #42
    //   1797: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1800: getstatic net/mcreator/jujutsucraft/entity/ProjectileSlashEntity.DATA_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1803: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1806: checkcast java/lang/Integer
    //   1809: invokevirtual intValue : ()I
    //   1812: goto -> 1816
    //   1815: iconst_0
    //   1816: iconst_1
    //   1817: if_icmpeq -> 1825
    //   1820: goto -> 1831
    //   1823: iconst_0
    //   1824: istore_2
    //   1825: iinc #41, 1
    //   1828: goto -> 535
    //   1831: aload_1
    //   1832: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1835: ldc_w 'noEffect'
    //   1838: iconst_0
    //   1839: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1842: iload_2
    //   1843: ifne -> 1860
    //   1846: aload_1
    //   1847: invokevirtual m_6084_ : ()Z
    //   1850: ifeq -> 1860
    //   1853: dload #21
    //   1855: dconst_0
    //   1856: dcmpl
    //   1857: ifne -> 2275
    //   1860: aload_1
    //   1861: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1864: ldc 'cnt1'
    //   1866: aload_1
    //   1867: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1870: ldc 'cnt1'
    //   1872: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1875: dconst_1
    //   1876: dsub
    //   1877: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1880: aload_1
    //   1881: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1884: ldc_w 'cnt2'
    //   1887: aload_1
    //   1888: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1891: ldc_w 'cnt2'
    //   1894: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1897: dconst_1
    //   1898: dadd
    //   1899: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1902: aload_0
    //   1903: instanceof net/minecraft/world/level/Level
    //   1906: ifeq -> 2033
    //   1909: aload_0
    //   1910: checkcast net/minecraft/world/level/Level
    //   1913: astore #41
    //   1915: aload #41
    //   1917: invokevirtual m_5776_ : ()Z
    //   1920: ifne -> 1981
    //   1923: aload #41
    //   1925: aconst_null
    //   1926: dload #15
    //   1928: dload #37
    //   1930: dload #17
    //   1932: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1935: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1938: new net/minecraft/resources/ResourceLocation
    //   1941: dup
    //   1942: ldc_w 'entity.generic.explode'
    //   1945: invokespecial <init> : (Ljava/lang/String;)V
    //   1948: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1953: checkcast net/minecraft/sounds/SoundEvent
    //   1956: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1959: dconst_1
    //   1960: dload #13
    //   1962: dmul
    //   1963: d2f
    //   1964: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1967: ldc2_w 0.8
    //   1970: dconst_1
    //   1971: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1974: d2f
    //   1975: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1978: goto -> 2033
    //   1981: aload #41
    //   1983: dload #15
    //   1985: dload #37
    //   1987: dload #17
    //   1989: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1992: new net/minecraft/resources/ResourceLocation
    //   1995: dup
    //   1996: ldc_w 'entity.generic.explode'
    //   1999: invokespecial <init> : (Ljava/lang/String;)V
    //   2002: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2007: checkcast net/minecraft/sounds/SoundEvent
    //   2010: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2013: dconst_1
    //   2014: dload #13
    //   2016: dmul
    //   2017: d2f
    //   2018: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2021: ldc2_w 0.8
    //   2024: dconst_1
    //   2025: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2028: d2f
    //   2029: iconst_0
    //   2030: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2033: aload_0
    //   2034: instanceof net/minecraft/world/level/Level
    //   2037: ifeq -> 2172
    //   2040: aload_0
    //   2041: checkcast net/minecraft/world/level/Level
    //   2044: astore #41
    //   2046: aload #41
    //   2048: invokevirtual m_5776_ : ()Z
    //   2051: ifne -> 2116
    //   2054: aload #41
    //   2056: aconst_null
    //   2057: dload #15
    //   2059: dload #37
    //   2061: dload #17
    //   2063: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2066: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2069: new net/minecraft/resources/ResourceLocation
    //   2072: dup
    //   2073: ldc_w 'jujutsucraft:crush'
    //   2076: invokespecial <init> : (Ljava/lang/String;)V
    //   2079: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2084: checkcast net/minecraft/sounds/SoundEvent
    //   2087: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2090: ldc2_w 0.5
    //   2093: dload #13
    //   2095: dmul
    //   2096: d2f
    //   2097: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2100: ldc2_w 0.9
    //   2103: ldc2_w 1.1
    //   2106: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2109: d2f
    //   2110: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2113: goto -> 2172
    //   2116: aload #41
    //   2118: dload #15
    //   2120: dload #37
    //   2122: dload #17
    //   2124: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2127: new net/minecraft/resources/ResourceLocation
    //   2130: dup
    //   2131: ldc_w 'jujutsucraft:crush'
    //   2134: invokespecial <init> : (Ljava/lang/String;)V
    //   2137: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2142: checkcast net/minecraft/sounds/SoundEvent
    //   2145: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2148: ldc2_w 0.5
    //   2151: dload #13
    //   2153: dmul
    //   2154: d2f
    //   2155: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2158: ldc2_w 0.9
    //   2161: ldc2_w 1.1
    //   2164: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2167: d2f
    //   2168: iconst_0
    //   2169: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2172: iconst_0
    //   2173: istore #41
    //   2175: iload #41
    //   2177: ldc2_w 8.0
    //   2180: dload #13
    //   2182: dmul
    //   2183: d2i
    //   2184: if_icmpge -> 2275
    //   2187: aload_0
    //   2188: dconst_1
    //   2189: iload_3
    //   2190: ifeq -> 2197
    //   2193: dconst_0
    //   2194: goto -> 2200
    //   2197: ldc2_w 180.0
    //   2200: aload_1
    //   2201: invokevirtual m_146909_ : ()F
    //   2204: f2d
    //   2205: iload_3
    //   2206: ifeq -> 2228
    //   2209: ldc2_w 180.0
    //   2212: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2215: ldc2_w -0.5
    //   2218: ldc2_w 0.5
    //   2221: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2224: dmul
    //   2225: goto -> 2229
    //   2228: dconst_0
    //   2229: dadd
    //   2230: ldc2_w 0.5
    //   2233: dload #13
    //   2235: dmul
    //   2236: ldc2_w 2.0
    //   2239: dload #13
    //   2241: dmul
    //   2242: dconst_0
    //   2243: ldc2_w 4.0
    //   2246: dload #15
    //   2248: dload #15
    //   2250: dload #37
    //   2252: dload #37
    //   2254: aload_1
    //   2255: invokevirtual m_146908_ : ()F
    //   2258: f2d
    //   2259: dload #17
    //   2261: dload #17
    //   2263: ldc_w 'minecraft:crit'
    //   2266: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDDDLjava/lang/String;)V
    //   2269: iinc #41, 1
    //   2272: goto -> 2175
    //   2275: aload_1
    //   2276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2279: ldc 'cnt1'
    //   2281: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2284: ldc2_w 10.0
    //   2287: aload_1
    //   2288: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2291: ldc 'cnt6'
    //   2293: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2296: dconst_0
    //   2297: invokestatic max : (DD)D
    //   2300: ldc2_w 5.0
    //   2303: invokestatic min : (DD)D
    //   2306: dadd
    //   2307: dcmpl
    //   2308: ifgt -> 2348
    //   2311: aload_1
    //   2312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2315: ldc_w 'cnt2'
    //   2318: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2321: aload_1
    //   2322: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2325: ldc 'cnt6'
    //   2327: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2330: ldc2_w 5.0
    //   2333: dadd
    //   2334: ldc2_w 15.0
    //   2337: invokestatic min : (DD)D
    //   2340: dconst_1
    //   2341: invokestatic max : (DD)D
    //   2344: dcmpl
    //   2345: ifle -> 2454
    //   2348: aload_1
    //   2349: astore #41
    //   2351: aload #41
    //   2353: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2356: invokevirtual m_5776_ : ()Z
    //   2359: ifne -> 2454
    //   2362: aload #41
    //   2364: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2367: ifnull -> 2454
    //   2370: aload #41
    //   2372: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2375: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2378: new net/minecraft/commands/CommandSourceStack
    //   2381: dup
    //   2382: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2385: aload #41
    //   2387: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2390: aload #41
    //   2392: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2395: aload #41
    //   2397: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2400: instanceof net/minecraft/server/level/ServerLevel
    //   2403: ifeq -> 2417
    //   2406: aload #41
    //   2408: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2411: checkcast net/minecraft/server/level/ServerLevel
    //   2414: goto -> 2418
    //   2417: aconst_null
    //   2418: iconst_4
    //   2419: aload #41
    //   2421: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2424: invokeinterface getString : ()Ljava/lang/String;
    //   2429: aload #41
    //   2431: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2434: aload #41
    //   2436: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2439: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2442: aload #41
    //   2444: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2447: ldc_w 'kill @s'
    //   2450: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2453: pop
    //   2454: aload_1
    //   2455: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2458: ldc 'cnt_life'
    //   2460: aload_1
    //   2461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2464: ldc 'cnt_life'
    //   2466: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2469: dconst_1
    //   2470: dadd
    //   2471: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2474: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 4
    //   #32	-> 5
    //   #33	-> 7
    //   #34	-> 9
    //   #35	-> 12
    //   #36	-> 15
    //   #37	-> 18
    //   #38	-> 21
    //   #39	-> 24
    //   #40	-> 27
    //   #41	-> 30
    //   #42	-> 33
    //   #43	-> 36
    //   #44	-> 39
    //   #45	-> 42
    //   #46	-> 45
    //   #47	-> 48
    //   #48	-> 51
    //   #49	-> 54
    //   #50	-> 57
    //   #51	-> 60
    //   #52	-> 63
    //   #53	-> 66
    //   #54	-> 121
    //   #55	-> 133
    //   #56	-> 166
    //   #57	-> 180
    //   #58	-> 239
    //   #56	-> 247
    //   #60	-> 253
    //   #61	-> 259
    //   #62	-> 265
    //   #63	-> 271
    //   #64	-> 288
    //   #65	-> 294
    //   #66	-> 305
    //   #67	-> 320
    //   #68	-> 330
    //   #69	-> 350
    //   #70	-> 400
    //   #71	-> 410
    //   #72	-> 412
    //   #74	-> 418
    //   #76	-> 423
    //   #77	-> 437
    //   #78	-> 451
    //   #79	-> 465
    //   #80	-> 482
    //   #81	-> 504
    //   #82	-> 511
    //   #83	-> 518
    //   #84	-> 525
    //   #86	-> 532
    //   #87	-> 547
    //   #88	-> 553
    //   #89	-> 559
    //   #90	-> 565
    //   #91	-> 571
    //   #92	-> 578
    //   #93	-> 588
    //   #94	-> 592
    //   #95	-> 605
    //   #97	-> 621
    //   #98	-> 633
    //   #100	-> 639
    //   #101	-> 647
    //   #102	-> 656
    //   #103	-> 675
    //   #104	-> 692
    //   #105	-> 711
    //   #106	-> 726
    //   #107	-> 741
    //   #108	-> 753
    //   #109	-> 791
    //   #110	-> 801
    //   #111	-> 813
    //   #113	-> 828
    //   #115	-> 857
    //   #116	-> 868
    //   #118	-> 872
    //   #119	-> 887
    //   #120	-> 929
    //   #121	-> 960
    //   #122	-> 966
    //   #123	-> 974
    //   #124	-> 1009
    //   #125	-> 1019
    //   #126	-> 1021
    //   #131	-> 1024
    //   #134	-> 1027
    //   #101	-> 1038
    //   #138	-> 1044
    //   #139	-> 1047
    //   #140	-> 1069
    //   #141	-> 1084
    //   #143	-> 1119
    //   #144	-> 1147
    //   #147	-> 1149
    //   #148	-> 1152
    //   #149	-> 1174
    //   #150	-> 1189
    //   #152	-> 1224
    //   #154	-> 1252
    //   #155	-> 1255
    //   #156	-> 1277
    //   #157	-> 1292
    //   #159	-> 1327
    //   #162	-> 1329
    //   #163	-> 1332
    //   #164	-> 1354
    //   #165	-> 1369
    //   #167	-> 1404
    //   #168	-> 1432
    //   #170	-> 1434
    //   #171	-> 1459
    //   #172	-> 1473
    //   #173	-> 1477
    //   #174	-> 1490
    //   #176	-> 1506
    //   #177	-> 1518
    //   #179	-> 1524
    //   #180	-> 1544
    //   #181	-> 1572
    //   #182	-> 1591
    //   #183	-> 1608
    //   #184	-> 1627
    //   #185	-> 1654
    //   #186	-> 1672
    //   #187	-> 1690
    //   #188	-> 1701
    //   #189	-> 1712
    //   #190	-> 1723
    //   #184	-> 1734
    //   #192	-> 1740
    //   #180	-> 1746
    //   #195	-> 1752
    //   #196	-> 1780
    //   #197	-> 1782
    //   #198	-> 1820
    //   #201	-> 1823
    //   #86	-> 1825
    //   #204	-> 1831
    //   #205	-> 1842
    //   #206	-> 1860
    //   #207	-> 1880
    //   #208	-> 1902
    //   #209	-> 1915
    //   #210	-> 1923
    //   #211	-> 1964
    //   #210	-> 1975
    //   #213	-> 1981
    //   #217	-> 2033
    //   #218	-> 2046
    //   #219	-> 2054
    //   #220	-> 2097
    //   #219	-> 2110
    //   #222	-> 2116
    //   #226	-> 2172
    //   #227	-> 2187
    //   #228	-> 2255
    //   #227	-> 2266
    //   #226	-> 2269
    //   #231	-> 2275
    //   #232	-> 2312
    //   #234	-> 2348
    //   #235	-> 2351
    //   #236	-> 2370
    //   #237	-> 2421
    //   #236	-> 2450
    //   #241	-> 2454
    //   #242	-> 2474
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   79	40	41	_livingEntity0	Lnet/minecraft/world/entity/LivingEntity;
    //   193	40	43	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   146	107	42	_livingEntity4	Lnet/minecraft/world/entity/LivingEntity;
    //   375	20	41	_datEntI	Lnet/mcreator/jujutsucraft/entity/ProjectileSlashEntity;
    //   766	20	43	_datEntI	Lnet/mcreator/jujutsucraft/entity/ProjectileSlashEntity;
    //   960	64	46	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   887	140	43	_center	Lnet/minecraft/world/phys/Vec3;
    //   929	98	44	_entfound	Ljava/util/List;
    //   650	394	42	index1	I
    //   1084	35	43	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1047	72	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   1189	35	43	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1152	72	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   1292	35	43	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1255	72	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   1369	35	43	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1332	72	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   1630	110	43	index3	I
    //   1547	205	42	index2	I
    //   1795	20	42	_datEntI	Lnet/mcreator/jujutsucraft/entity/ProjectileSlashEntity;
    //   535	1296	41	index0	I
    //   1915	118	41	_level	Lnet/minecraft/world/level/Level;
    //   2046	126	41	_level	Lnet/minecraft/world/level/Level;
    //   2175	100	41	index4	I
    //   2351	103	41	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2475	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2475	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2468	2	logic_a	Z
    //   9	2466	3	vertical	Z
    //   12	2463	4	entity_a	Lnet/minecraft/world/entity/Entity;
    //   15	2460	5	distance	D
    //   18	2457	7	d	D
    //   21	2454	9	range2	D
    //   24	2451	11	z_center	D
    //   27	2448	13	range	D
    //   30	2445	15	x_pos	D
    //   33	2442	17	z_pos	D
    //   36	2439	19	y_center	D
    //   39	2436	21	speed	D
    //   42	2433	23	yaw	D
    //   45	2430	25	CNT6	D
    //   48	2427	27	y_power	D
    //   51	2424	29	z_power	D
    //   54	2421	31	x_center	D
    //   57	2418	33	x_power	D
    //   60	2415	35	num1	D
    //   63	2412	37	y_pos	D
    //   66	2409	39	pitch	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   929	98	44	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIProjectileSlashProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */