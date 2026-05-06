package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIBodyRepelProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aconst_null
    //   6: astore_2
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: dconst_0
    //   13: dstore #7
    //   15: dconst_0
    //   16: dstore #9
    //   18: dconst_0
    //   19: dstore #11
    //   21: dconst_0
    //   22: dstore #13
    //   24: dconst_0
    //   25: dstore #15
    //   27: dconst_0
    //   28: dstore #17
    //   30: dconst_0
    //   31: dstore #19
    //   33: dconst_0
    //   34: dstore #21
    //   36: dconst_0
    //   37: dstore #23
    //   39: dconst_0
    //   40: dstore #25
    //   42: dconst_0
    //   43: dstore #27
    //   45: dconst_0
    //   46: dstore #29
    //   48: dconst_0
    //   49: dstore #31
    //   51: dconst_1
    //   52: aload_1
    //   53: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   56: ldc 'cnt6'
    //   58: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   61: ldc2_w 0.1
    //   64: dmul
    //   65: dadd
    //   66: dstore #9
    //   68: aload_1
    //   69: invokevirtual m_6084_ : ()Z
    //   72: ifeq -> 2686
    //   75: aload_1
    //   76: instanceof net/minecraft/world/entity/LivingEntity
    //   79: ifeq -> 128
    //   82: aload_1
    //   83: checkcast net/minecraft/world/entity/LivingEntity
    //   86: astore #33
    //   88: aload #33
    //   90: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   93: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   96: invokevirtual get : ()Ljava/lang/Object;
    //   99: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   102: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   105: ifeq -> 128
    //   108: aload #33
    //   110: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   113: invokevirtual get : ()Ljava/lang/Object;
    //   116: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   119: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   122: invokevirtual m_22115_ : ()D
    //   125: goto -> 129
    //   128: dconst_0
    //   129: aload_1
    //   130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   133: ldc 'size'
    //   135: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   138: dcmpg
    //   139: ifge -> 262
    //   142: aload_1
    //   143: instanceof net/minecraft/world/entity/LivingEntity
    //   146: ifeq -> 262
    //   149: aload_1
    //   150: checkcast net/minecraft/world/entity/LivingEntity
    //   153: astore #34
    //   155: aload #34
    //   157: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   160: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   163: invokevirtual get : ()Ljava/lang/Object;
    //   166: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   169: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   172: ifeq -> 262
    //   175: aload #34
    //   177: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   180: invokevirtual get : ()Ljava/lang/Object;
    //   183: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   186: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   189: aload_1
    //   190: instanceof net/minecraft/world/entity/LivingEntity
    //   193: ifeq -> 242
    //   196: aload_1
    //   197: checkcast net/minecraft/world/entity/LivingEntity
    //   200: astore #35
    //   202: aload #35
    //   204: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   207: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   210: invokevirtual get : ()Ljava/lang/Object;
    //   213: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   216: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   219: ifeq -> 242
    //   222: aload #35
    //   224: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   227: invokevirtual get : ()Ljava/lang/Object;
    //   230: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   233: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   236: invokevirtual m_22115_ : ()D
    //   239: goto -> 243
    //   242: dconst_0
    //   243: ldc2_w 0.2
    //   246: dadd
    //   247: aload_1
    //   248: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   251: ldc 'size'
    //   253: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   256: invokestatic min : (DD)D
    //   259: invokevirtual m_22100_ : (D)V
    //   262: aload_1
    //   263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   266: ldc 'move'
    //   268: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   271: dconst_1
    //   272: dcmpl
    //   273: ifne -> 554
    //   276: aload_1
    //   277: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   280: ldc 'cnt1'
    //   282: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   285: ldc2_w 35.0
    //   288: dload #9
    //   290: dmul
    //   291: dcmpg
    //   292: ifge -> 303
    //   295: aload_0
    //   296: aload_1
    //   297: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   300: goto -> 2952
    //   303: aload_1
    //   304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   307: ldc 'cnt1'
    //   309: aload_1
    //   310: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   313: ldc 'cnt1'
    //   315: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   318: dconst_1
    //   319: dadd
    //   320: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   323: aload_1
    //   324: astore #33
    //   326: aload #33
    //   328: aload_1
    //   329: invokevirtual m_146908_ : ()F
    //   332: invokevirtual m_146922_ : (F)V
    //   335: aload #33
    //   337: fconst_0
    //   338: invokevirtual m_146926_ : (F)V
    //   341: aload #33
    //   343: aload #33
    //   345: invokevirtual m_146908_ : ()F
    //   348: invokevirtual m_5618_ : (F)V
    //   351: aload #33
    //   353: aload #33
    //   355: invokevirtual m_146908_ : ()F
    //   358: invokevirtual m_5616_ : (F)V
    //   361: aload #33
    //   363: aload #33
    //   365: invokevirtual m_146908_ : ()F
    //   368: putfield f_19859_ : F
    //   371: aload #33
    //   373: aload #33
    //   375: invokevirtual m_146909_ : ()F
    //   378: putfield f_19860_ : F
    //   381: aload #33
    //   383: instanceof net/minecraft/world/entity/LivingEntity
    //   386: ifeq -> 416
    //   389: aload #33
    //   391: checkcast net/minecraft/world/entity/LivingEntity
    //   394: astore #34
    //   396: aload #34
    //   398: aload #34
    //   400: invokevirtual m_146908_ : ()F
    //   403: putfield f_20884_ : F
    //   406: aload #34
    //   408: aload #34
    //   410: invokevirtual m_146908_ : ()F
    //   413: putfield f_20886_ : F
    //   416: aload_1
    //   417: astore #33
    //   419: aload #33
    //   421: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   424: invokevirtual m_5776_ : ()Z
    //   427: ifne -> 521
    //   430: aload #33
    //   432: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   435: ifnull -> 521
    //   438: aload #33
    //   440: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   443: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   446: new net/minecraft/commands/CommandSourceStack
    //   449: dup
    //   450: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   453: aload #33
    //   455: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   458: aload #33
    //   460: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   463: aload #33
    //   465: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   468: instanceof net/minecraft/server/level/ServerLevel
    //   471: ifeq -> 485
    //   474: aload #33
    //   476: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   479: checkcast net/minecraft/server/level/ServerLevel
    //   482: goto -> 486
    //   485: aconst_null
    //   486: iconst_4
    //   487: aload #33
    //   489: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   492: invokeinterface getString : ()Ljava/lang/String;
    //   497: aload #33
    //   499: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   502: aload #33
    //   504: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   507: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   510: aload #33
    //   512: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   515: ldc 'data merge entity @s {NoAI:0b}'
    //   517: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   520: pop
    //   521: aload_1
    //   522: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   525: ldc 'cnt1'
    //   527: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   530: ldc2_w 140.0
    //   533: dcmpl
    //   534: iflt -> 2952
    //   537: aload_1
    //   538: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   541: invokevirtual m_5776_ : ()Z
    //   544: ifne -> 2952
    //   547: aload_1
    //   548: invokevirtual m_146870_ : ()V
    //   551: goto -> 2952
    //   554: aload_1
    //   555: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   558: ldc 'cnt1'
    //   560: aload_1
    //   561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   564: ldc 'cnt1'
    //   566: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   569: dconst_1
    //   570: dadd
    //   571: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   574: aload_1
    //   575: invokevirtual m_146908_ : ()F
    //   578: ldc 90.0
    //   580: fadd
    //   581: f2d
    //   582: invokestatic toRadians : (D)D
    //   585: dstore #31
    //   587: aload_1
    //   588: invokevirtual m_146909_ : ()F
    //   591: f2d
    //   592: invokestatic toRadians : (D)D
    //   595: dstore #29
    //   597: aload_1
    //   598: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   601: ldc 'cnt1'
    //   603: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   606: ldc2_w 40.0
    //   609: dcmpg
    //   610: ifgt -> 2548
    //   613: aload_1
    //   614: invokevirtual m_146908_ : ()F
    //   617: ldc 360.0
    //   619: frem
    //   620: f2d
    //   621: dstore #15
    //   623: aload_1
    //   624: invokevirtual m_146909_ : ()F
    //   627: f2d
    //   628: dstore #23
    //   630: aload_1
    //   631: invokevirtual m_20185_ : ()D
    //   634: aload_1
    //   635: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   638: invokevirtual m_7096_ : ()D
    //   641: ldc2_w 999.0
    //   644: dmul
    //   645: dadd
    //   646: aload_1
    //   647: invokevirtual m_20186_ : ()D
    //   650: aload_1
    //   651: invokevirtual m_20206_ : ()F
    //   654: f2d
    //   655: ldc2_w 0.9
    //   658: dmul
    //   659: dadd
    //   660: aload_1
    //   661: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   664: invokevirtual m_7098_ : ()D
    //   667: ldc2_w 999.0
    //   670: dmul
    //   671: dadd
    //   672: aload_1
    //   673: invokevirtual m_20189_ : ()D
    //   676: aload_1
    //   677: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   680: invokevirtual m_7094_ : ()D
    //   683: ldc2_w 999.0
    //   686: dmul
    //   687: dadd
    //   688: aload_1
    //   689: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   692: dload #15
    //   694: aload_1
    //   695: invokevirtual m_146908_ : ()F
    //   698: f2d
    //   699: dsub
    //   700: dstore #25
    //   702: dload #23
    //   704: aload_1
    //   705: invokevirtual m_146909_ : ()F
    //   708: f2d
    //   709: dsub
    //   710: dstore #21
    //   712: aload_1
    //   713: astore #33
    //   715: aload #33
    //   717: dload #15
    //   719: ldc2_w 8.0
    //   722: dload #25
    //   724: invokestatic abs : (D)D
    //   727: invokestatic min : (DD)D
    //   730: dload #25
    //   732: invokestatic abs : (D)D
    //   735: ldc2_w 180.0
    //   738: dcmpl
    //   739: ifle -> 749
    //   742: dload #25
    //   744: dconst_0
    //   745: dcmpg
    //   746: iflt -> 768
    //   749: dload #25
    //   751: invokestatic abs : (D)D
    //   754: ldc2_w 180.0
    //   757: dcmpg
    //   758: ifgt -> 772
    //   761: dload #25
    //   763: dconst_0
    //   764: dcmpl
    //   765: ifle -> 772
    //   768: iconst_m1
    //   769: goto -> 773
    //   772: iconst_1
    //   773: i2d
    //   774: dmul
    //   775: dadd
    //   776: d2f
    //   777: invokevirtual m_146922_ : (F)V
    //   780: aload #33
    //   782: dload #23
    //   784: ldc2_w 8.0
    //   787: dload #21
    //   789: invokestatic abs : (D)D
    //   792: invokestatic min : (DD)D
    //   795: dload #21
    //   797: dconst_0
    //   798: dcmpg
    //   799: ifge -> 806
    //   802: iconst_m1
    //   803: goto -> 807
    //   806: iconst_1
    //   807: i2d
    //   808: dmul
    //   809: dadd
    //   810: d2f
    //   811: invokevirtual m_146926_ : (F)V
    //   814: aload #33
    //   816: aload #33
    //   818: invokevirtual m_146908_ : ()F
    //   821: invokevirtual m_5618_ : (F)V
    //   824: aload #33
    //   826: aload #33
    //   828: invokevirtual m_146908_ : ()F
    //   831: invokevirtual m_5616_ : (F)V
    //   834: aload #33
    //   836: aload #33
    //   838: invokevirtual m_146908_ : ()F
    //   841: putfield f_19859_ : F
    //   844: aload #33
    //   846: aload #33
    //   848: invokevirtual m_146909_ : ()F
    //   851: putfield f_19860_ : F
    //   854: aload #33
    //   856: instanceof net/minecraft/world/entity/LivingEntity
    //   859: ifeq -> 889
    //   862: aload #33
    //   864: checkcast net/minecraft/world/entity/LivingEntity
    //   867: astore #34
    //   869: aload #34
    //   871: aload #34
    //   873: invokevirtual m_146908_ : ()F
    //   876: putfield f_20884_ : F
    //   879: aload #34
    //   881: aload #34
    //   883: invokevirtual m_146908_ : ()F
    //   886: putfield f_20886_ : F
    //   889: aload_0
    //   890: aload_1
    //   891: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   894: aload_1
    //   895: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   898: ldc_w 'x_power'
    //   901: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   904: dstore #17
    //   906: aload_1
    //   907: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   910: ldc_w 'y_power'
    //   913: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   916: dstore #11
    //   918: aload_1
    //   919: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   922: ldc_w 'z_power'
    //   925: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   928: dstore #13
    //   930: aload_1
    //   931: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   934: ldc 'cnt1'
    //   936: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   939: ldc2_w 12.0
    //   942: dcmpg
    //   943: ifgt -> 1902
    //   946: aload_1
    //   947: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   950: ldc_w 'NameRanged_ranged'
    //   953: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   956: dconst_0
    //   957: dcmpl
    //   958: ifeq -> 1311
    //   961: aload_0
    //   962: aload_1
    //   963: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   966: ifeq -> 1311
    //   969: aload_0
    //   970: aload_1
    //   971: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   974: ldc_w 'OWNER_UUID'
    //   977: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   980: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   983: astore_2
    //   984: aload_1
    //   985: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   988: ldc_w 'NameRanged_ranged'
    //   991: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   994: aload_2
    //   995: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   998: ldc_w 'NameRanged'
    //   1001: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1004: dcmpl
    //   1005: ifne -> 1311
    //   1008: aload_2
    //   1009: instanceof net/minecraft/world/entity/Mob
    //   1012: ifeq -> 1029
    //   1015: aload_2
    //   1016: checkcast net/minecraft/world/entity/Mob
    //   1019: astore #33
    //   1021: aload #33
    //   1023: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1026: goto -> 1030
    //   1029: aconst_null
    //   1030: instanceof net/minecraft/world/entity/LivingEntity
    //   1033: ifeq -> 1150
    //   1036: aload_2
    //   1037: instanceof net/minecraft/world/entity/Mob
    //   1040: ifeq -> 1057
    //   1043: aload_2
    //   1044: checkcast net/minecraft/world/entity/Mob
    //   1047: astore #34
    //   1049: aload #34
    //   1051: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1054: goto -> 1058
    //   1057: aconst_null
    //   1058: invokevirtual m_20185_ : ()D
    //   1061: dstore_3
    //   1062: aload_2
    //   1063: instanceof net/minecraft/world/entity/Mob
    //   1066: ifeq -> 1083
    //   1069: aload_2
    //   1070: checkcast net/minecraft/world/entity/Mob
    //   1073: astore #35
    //   1075: aload #35
    //   1077: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1080: goto -> 1084
    //   1083: aconst_null
    //   1084: invokevirtual m_20186_ : ()D
    //   1087: aload_2
    //   1088: instanceof net/minecraft/world/entity/Mob
    //   1091: ifeq -> 1108
    //   1094: aload_2
    //   1095: checkcast net/minecraft/world/entity/Mob
    //   1098: astore #34
    //   1100: aload #34
    //   1102: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1105: goto -> 1109
    //   1108: aconst_null
    //   1109: invokevirtual m_20206_ : ()F
    //   1112: f2d
    //   1113: ldc2_w 0.75
    //   1116: dmul
    //   1117: dadd
    //   1118: dstore #19
    //   1120: aload_2
    //   1121: instanceof net/minecraft/world/entity/Mob
    //   1124: ifeq -> 1141
    //   1127: aload_2
    //   1128: checkcast net/minecraft/world/entity/Mob
    //   1131: astore #34
    //   1133: aload #34
    //   1135: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1138: goto -> 1142
    //   1141: aconst_null
    //   1142: invokevirtual m_20189_ : ()D
    //   1145: dstore #5
    //   1147: goto -> 1311
    //   1150: aload_2
    //   1151: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1154: new net/minecraft/world/level/ClipContext
    //   1157: dup
    //   1158: aload_2
    //   1159: fconst_1
    //   1160: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1163: aload_2
    //   1164: fconst_1
    //   1165: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1168: aload_2
    //   1169: fconst_1
    //   1170: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1173: ldc2_w 64.0
    //   1176: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1179: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1182: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1185: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1188: aload_2
    //   1189: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1192: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1195: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1198: invokevirtual m_123341_ : ()I
    //   1201: i2d
    //   1202: dstore_3
    //   1203: aload_2
    //   1204: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1207: new net/minecraft/world/level/ClipContext
    //   1210: dup
    //   1211: aload_2
    //   1212: fconst_1
    //   1213: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1216: aload_2
    //   1217: fconst_1
    //   1218: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1221: aload_2
    //   1222: fconst_1
    //   1223: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1226: ldc2_w 64.0
    //   1229: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1232: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1235: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1238: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1241: aload_2
    //   1242: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1245: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1248: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1251: invokevirtual m_123342_ : ()I
    //   1254: i2d
    //   1255: dstore #19
    //   1257: aload_2
    //   1258: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1261: new net/minecraft/world/level/ClipContext
    //   1264: dup
    //   1265: aload_2
    //   1266: fconst_1
    //   1267: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1270: aload_2
    //   1271: fconst_1
    //   1272: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1275: aload_2
    //   1276: fconst_1
    //   1277: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1280: ldc2_w 64.0
    //   1283: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1286: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1289: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1292: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1295: aload_2
    //   1296: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1299: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1302: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1305: invokevirtual m_123343_ : ()I
    //   1308: i2d
    //   1309: dstore #5
    //   1311: ldc2_w 8.0
    //   1314: aload_1
    //   1315: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1318: dmul
    //   1319: dstore #27
    //   1321: new net/minecraft/world/phys/Vec3
    //   1324: dup
    //   1325: aload_1
    //   1326: invokevirtual m_20185_ : ()D
    //   1329: dload #31
    //   1331: invokestatic cos : (D)D
    //   1334: dload #29
    //   1336: invokestatic cos : (D)D
    //   1339: dmul
    //   1340: dload #27
    //   1342: dmul
    //   1343: dadd
    //   1344: aload_1
    //   1345: invokevirtual m_20186_ : ()D
    //   1348: aload_1
    //   1349: invokevirtual m_20206_ : ()F
    //   1352: f2d
    //   1353: ldc2_w 0.5
    //   1356: dmul
    //   1357: dadd
    //   1358: dload #29
    //   1360: invokestatic sin : (D)D
    //   1363: ldc2_w -1.0
    //   1366: dmul
    //   1367: dload #27
    //   1369: dmul
    //   1370: dadd
    //   1371: aload_1
    //   1372: invokevirtual m_20189_ : ()D
    //   1375: dload #31
    //   1377: invokestatic sin : (D)D
    //   1380: dload #29
    //   1382: invokestatic cos : (D)D
    //   1385: dmul
    //   1386: dload #27
    //   1388: dmul
    //   1389: dadd
    //   1390: invokespecial <init> : (DDD)V
    //   1393: astore #33
    //   1395: aload_0
    //   1396: ldc net/minecraft/world/entity/Entity
    //   1398: new net/minecraft/world/phys/AABB
    //   1401: dup
    //   1402: aload #33
    //   1404: aload #33
    //   1406: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1409: ldc2_w 2.0
    //   1412: dload #27
    //   1414: dmul
    //   1415: ldc2_w 2.0
    //   1418: ddiv
    //   1419: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1422: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1427: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1432: astore #34
    //   1434: aload #34
    //   1436: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1441: astore #35
    //   1443: aload #35
    //   1445: invokeinterface hasNext : ()Z
    //   1450: ifeq -> 1518
    //   1453: aload #35
    //   1455: invokeinterface next : ()Ljava/lang/Object;
    //   1460: checkcast net/minecraft/world/entity/Entity
    //   1463: astore #36
    //   1465: aload_1
    //   1466: aload #36
    //   1468: if_acmpeq -> 1515
    //   1471: aload_0
    //   1472: aload_1
    //   1473: aload #36
    //   1475: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1478: ifeq -> 1515
    //   1481: aload #36
    //   1483: invokevirtual m_20185_ : ()D
    //   1486: dstore_3
    //   1487: aload #36
    //   1489: invokevirtual m_20186_ : ()D
    //   1492: aload #36
    //   1494: invokevirtual m_20206_ : ()F
    //   1497: f2d
    //   1498: ldc2_w 0.5
    //   1501: dmul
    //   1502: dadd
    //   1503: dstore #19
    //   1505: aload #36
    //   1507: invokevirtual m_20189_ : ()D
    //   1510: dstore #5
    //   1512: goto -> 1518
    //   1515: goto -> 1443
    //   1518: aload_1
    //   1519: invokevirtual m_146908_ : ()F
    //   1522: ldc 360.0
    //   1524: frem
    //   1525: f2d
    //   1526: dstore #15
    //   1528: aload_1
    //   1529: invokevirtual m_146909_ : ()F
    //   1532: f2d
    //   1533: dstore #23
    //   1535: dload_3
    //   1536: dload #19
    //   1538: dload #5
    //   1540: aload_1
    //   1541: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1544: aload_1
    //   1545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1548: ldc_w 'x_power'
    //   1551: aload_1
    //   1552: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1555: getfield f_82479_ : D
    //   1558: ldc2_w 3.0
    //   1561: dmul
    //   1562: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1565: aload_1
    //   1566: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1569: ldc_w 'y_power'
    //   1572: aload_1
    //   1573: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1576: getfield f_82480_ : D
    //   1579: ldc2_w 3.0
    //   1582: dmul
    //   1583: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1586: aload_1
    //   1587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1590: ldc_w 'z_power'
    //   1593: aload_1
    //   1594: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1597: getfield f_82481_ : D
    //   1600: ldc2_w 3.0
    //   1603: dmul
    //   1604: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1607: aload_1
    //   1608: astore #33
    //   1610: aload #33
    //   1612: dload #15
    //   1614: d2f
    //   1615: invokevirtual m_146922_ : (F)V
    //   1618: aload #33
    //   1620: dload #23
    //   1622: d2f
    //   1623: invokevirtual m_146926_ : (F)V
    //   1626: aload #33
    //   1628: aload #33
    //   1630: invokevirtual m_146908_ : ()F
    //   1633: invokevirtual m_5618_ : (F)V
    //   1636: aload #33
    //   1638: aload #33
    //   1640: invokevirtual m_146908_ : ()F
    //   1643: invokevirtual m_5616_ : (F)V
    //   1646: aload #33
    //   1648: aload #33
    //   1650: invokevirtual m_146908_ : ()F
    //   1653: putfield f_19859_ : F
    //   1656: aload #33
    //   1658: aload #33
    //   1660: invokevirtual m_146909_ : ()F
    //   1663: putfield f_19860_ : F
    //   1666: aload #33
    //   1668: instanceof net/minecraft/world/entity/LivingEntity
    //   1671: ifeq -> 1701
    //   1674: aload #33
    //   1676: checkcast net/minecraft/world/entity/LivingEntity
    //   1679: astore #34
    //   1681: aload #34
    //   1683: aload #34
    //   1685: invokevirtual m_146908_ : ()F
    //   1688: putfield f_20884_ : F
    //   1691: aload #34
    //   1693: aload #34
    //   1695: invokevirtual m_146908_ : ()F
    //   1698: putfield f_20886_ : F
    //   1701: aload_1
    //   1702: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1705: invokevirtual m_7096_ : ()D
    //   1708: aload_1
    //   1709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1712: ldc_w 'x_power'
    //   1715: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1718: ldc2_w 0.8
    //   1721: dmul
    //   1722: dcmpl
    //   1723: ifle -> 1742
    //   1726: aload_1
    //   1727: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1730: invokevirtual m_7096_ : ()D
    //   1733: ldc2_w 0.175
    //   1736: dsub
    //   1737: dstore #17
    //   1739: goto -> 1755
    //   1742: aload_1
    //   1743: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1746: invokevirtual m_7096_ : ()D
    //   1749: ldc2_w 0.175
    //   1752: dadd
    //   1753: dstore #17
    //   1755: aload_1
    //   1756: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1759: invokevirtual m_7098_ : ()D
    //   1762: aload_1
    //   1763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1766: ldc_w 'y_power'
    //   1769: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1772: ldc2_w 0.8
    //   1775: dmul
    //   1776: dcmpl
    //   1777: ifle -> 1796
    //   1780: aload_1
    //   1781: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1784: invokevirtual m_7098_ : ()D
    //   1787: ldc2_w 0.175
    //   1790: dsub
    //   1791: dstore #11
    //   1793: goto -> 1809
    //   1796: aload_1
    //   1797: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1800: invokevirtual m_7098_ : ()D
    //   1803: ldc2_w 0.175
    //   1806: dadd
    //   1807: dstore #11
    //   1809: aload_1
    //   1810: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1813: invokevirtual m_7094_ : ()D
    //   1816: aload_1
    //   1817: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1820: ldc_w 'z_power'
    //   1823: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1826: ldc2_w 0.8
    //   1829: dmul
    //   1830: dcmpl
    //   1831: ifle -> 1850
    //   1834: aload_1
    //   1835: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1838: invokevirtual m_7094_ : ()D
    //   1841: ldc2_w 0.175
    //   1844: dsub
    //   1845: dstore #13
    //   1847: goto -> 1863
    //   1850: aload_1
    //   1851: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1854: invokevirtual m_7094_ : ()D
    //   1857: ldc2_w 0.175
    //   1860: dadd
    //   1861: dstore #13
    //   1863: aload_1
    //   1864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1867: ldc_w 'x_pos'
    //   1870: dload #17
    //   1872: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1875: aload_1
    //   1876: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1879: ldc_w 'y_pos'
    //   1882: dload #11
    //   1884: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1887: aload_1
    //   1888: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1891: ldc_w 'z_pos'
    //   1894: dload #13
    //   1896: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1899: goto -> 1944
    //   1902: aload_1
    //   1903: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1906: ldc_w 'x_pos'
    //   1909: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1912: dconst_1
    //   1913: dmul
    //   1914: dstore #17
    //   1916: aload_1
    //   1917: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1920: ldc_w 'y_pos'
    //   1923: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1926: dconst_1
    //   1927: dmul
    //   1928: dstore #11
    //   1930: aload_1
    //   1931: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1934: ldc_w 'z_pos'
    //   1937: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1940: dconst_1
    //   1941: dmul
    //   1942: dstore #13
    //   1944: dload #17
    //   1946: dload #17
    //   1948: dmul
    //   1949: dload #11
    //   1951: dload #11
    //   1953: dmul
    //   1954: dadd
    //   1955: dload #13
    //   1957: dload #13
    //   1959: dmul
    //   1960: dadd
    //   1961: invokestatic sqrt : (D)D
    //   1964: dstore #7
    //   1966: dload #7
    //   1968: dconst_0
    //   1969: dcmpl
    //   1970: ifle -> 2015
    //   1973: dload #7
    //   1975: ldc2_w 0.8
    //   1978: dcmpg
    //   1979: ifge -> 2015
    //   1982: dload #17
    //   1984: ldc2_w 0.8
    //   1987: dload #7
    //   1989: ddiv
    //   1990: dmul
    //   1991: dstore #17
    //   1993: dload #11
    //   1995: ldc2_w 0.8
    //   1998: dload #7
    //   2000: ddiv
    //   2001: dmul
    //   2002: dstore #11
    //   2004: dload #13
    //   2006: ldc2_w 0.8
    //   2009: dload #7
    //   2011: ddiv
    //   2012: dmul
    //   2013: dstore #13
    //   2015: aload_1
    //   2016: new net/minecraft/world/phys/Vec3
    //   2019: dup
    //   2020: dload #17
    //   2022: dload #11
    //   2024: dload #13
    //   2026: invokespecial <init> : (DDD)V
    //   2029: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2032: aload_1
    //   2033: invokevirtual m_20185_ : ()D
    //   2036: dstore_3
    //   2037: aload_1
    //   2038: invokevirtual m_20186_ : ()D
    //   2041: dstore #19
    //   2043: aload_1
    //   2044: invokevirtual m_20189_ : ()D
    //   2047: dstore #5
    //   2049: iconst_0
    //   2050: istore #33
    //   2052: iload #33
    //   2054: iconst_1
    //   2055: if_icmpge -> 2545
    //   2058: aload_1
    //   2059: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2062: ldc_w 'Damage'
    //   2065: ldc2_w 15.0
    //   2068: dload #9
    //   2070: dmul
    //   2071: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2074: aload_1
    //   2075: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2078: ldc_w 'knockback'
    //   2081: dconst_1
    //   2082: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2085: aload_1
    //   2086: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2089: ldc_w 'Range'
    //   2092: fconst_1
    //   2093: aload_1
    //   2094: invokevirtual m_20205_ : ()F
    //   2097: fadd
    //   2098: f2d
    //   2099: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2102: aload_1
    //   2103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2106: ldc_w 'effect'
    //   2109: dconst_1
    //   2110: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2113: aload_1
    //   2114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2117: ldc_w 'Stop'
    //   2120: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2123: ifne -> 2230
    //   2126: aload_1
    //   2127: invokevirtual m_146908_ : ()F
    //   2130: ldc 90.0
    //   2132: fadd
    //   2133: f2d
    //   2134: invokestatic toRadians : (D)D
    //   2137: dstore #31
    //   2139: aload_1
    //   2140: invokevirtual m_146909_ : ()F
    //   2143: f2d
    //   2144: invokestatic toRadians : (D)D
    //   2147: dstore #29
    //   2149: aload_1
    //   2150: invokevirtual m_20205_ : ()F
    //   2153: f2d
    //   2154: ldc2_w 0.5
    //   2157: dmul
    //   2158: dstore #27
    //   2160: aload_0
    //   2161: aload_1
    //   2162: invokevirtual m_20185_ : ()D
    //   2165: dload #31
    //   2167: invokestatic cos : (D)D
    //   2170: dload #29
    //   2172: invokestatic cos : (D)D
    //   2175: dmul
    //   2176: dload #27
    //   2178: dmul
    //   2179: dadd
    //   2180: aload_1
    //   2181: invokevirtual m_20186_ : ()D
    //   2184: aload_1
    //   2185: invokevirtual m_20206_ : ()F
    //   2188: f2d
    //   2189: ldc2_w 0.9
    //   2192: dmul
    //   2193: dadd
    //   2194: dload #29
    //   2196: invokestatic sin : (D)D
    //   2199: ldc2_w -1.0
    //   2202: dmul
    //   2203: dload #27
    //   2205: dmul
    //   2206: dadd
    //   2207: aload_1
    //   2208: invokevirtual m_20189_ : ()D
    //   2211: dload #31
    //   2213: invokestatic sin : (D)D
    //   2216: dload #29
    //   2218: invokestatic cos : (D)D
    //   2221: dmul
    //   2222: dload #27
    //   2224: dmul
    //   2225: dadd
    //   2226: aload_1
    //   2227: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2230: dload_3
    //   2231: dload #17
    //   2233: dadd
    //   2234: dstore_3
    //   2235: dload #19
    //   2237: dload #11
    //   2239: dadd
    //   2240: dstore #19
    //   2242: dload #5
    //   2244: dload #13
    //   2246: dadd
    //   2247: dstore #5
    //   2249: aload_0
    //   2250: dload_3
    //   2251: dload #19
    //   2253: aload_1
    //   2254: invokevirtual m_20206_ : ()F
    //   2257: f2d
    //   2258: ldc2_w 0.5
    //   2261: dmul
    //   2262: dadd
    //   2263: dload #5
    //   2265: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2268: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
    //   2273: ifeq -> 2290
    //   2276: aload_1
    //   2277: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2280: ldc_w 'Stop'
    //   2283: iconst_0
    //   2284: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2287: goto -> 2539
    //   2290: aload_1
    //   2291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2294: ldc 'cnt1'
    //   2296: aload_1
    //   2297: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2300: ldc 'cnt1'
    //   2302: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2305: ldc2_w 8.0
    //   2308: dadd
    //   2309: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2312: aload_1
    //   2313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2316: ldc_w 'Stop'
    //   2319: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2322: ifne -> 2539
    //   2325: aload_0
    //   2326: instanceof net/minecraft/world/level/Level
    //   2329: ifeq -> 2362
    //   2332: aload_0
    //   2333: checkcast net/minecraft/world/level/Level
    //   2336: astore #34
    //   2338: aload #34
    //   2340: invokevirtual m_5776_ : ()Z
    //   2343: ifne -> 2362
    //   2346: aload #34
    //   2348: aconst_null
    //   2349: dload_3
    //   2350: dload #19
    //   2352: dload #5
    //   2354: fconst_0
    //   2355: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   2358: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   2361: pop
    //   2362: aload_0
    //   2363: instanceof net/minecraft/server/level/ServerLevel
    //   2366: ifeq -> 2403
    //   2369: aload_0
    //   2370: checkcast net/minecraft/server/level/ServerLevel
    //   2373: astore #34
    //   2375: aload #34
    //   2377: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2380: dload_3
    //   2381: dload #19
    //   2383: dload #5
    //   2385: bipush #8
    //   2387: ldc2_w 0.5
    //   2390: ldc2_w 0.5
    //   2393: ldc2_w 0.5
    //   2396: ldc2_w 0.5
    //   2399: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2402: pop
    //   2403: aload_0
    //   2404: instanceof net/minecraft/server/level/ServerLevel
    //   2407: ifeq -> 2444
    //   2410: aload_0
    //   2411: checkcast net/minecraft/server/level/ServerLevel
    //   2414: astore #34
    //   2416: aload #34
    //   2418: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2421: dload_3
    //   2422: dload #19
    //   2424: dload #5
    //   2426: bipush #8
    //   2428: ldc2_w 0.5
    //   2431: ldc2_w 0.5
    //   2434: ldc2_w 0.5
    //   2437: ldc2_w 0.5
    //   2440: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2443: pop
    //   2444: aload_1
    //   2445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2448: ldc_w 'BlockRange'
    //   2451: ldc2_w 1.5
    //   2454: aload_1
    //   2455: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2458: dmul
    //   2459: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2462: aload_1
    //   2463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2466: ldc_w 'BlockDamage'
    //   2469: ldc2_w 4.0
    //   2472: dload #9
    //   2474: dmul
    //   2475: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2478: aload_0
    //   2479: dload_3
    //   2480: dload #19
    //   2482: aload_1
    //   2483: invokevirtual m_20206_ : ()F
    //   2486: f2d
    //   2487: ldc2_w 0.5
    //   2490: dmul
    //   2491: dadd
    //   2492: dload #5
    //   2494: aload_1
    //   2495: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2498: aload_0
    //   2499: dload_3
    //   2500: dload #19
    //   2502: aload_1
    //   2503: invokevirtual m_20206_ : ()F
    //   2506: f2d
    //   2507: ldc2_w 0.5
    //   2510: dmul
    //   2511: dadd
    //   2512: dload #5
    //   2514: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2517: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
    //   2522: ifne -> 2539
    //   2525: aload_1
    //   2526: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2529: ldc_w 'Stop'
    //   2532: iconst_1
    //   2533: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2536: goto -> 2545
    //   2539: iinc #33, 1
    //   2542: goto -> 2052
    //   2545: goto -> 2952
    //   2548: aload_1
    //   2549: astore #33
    //   2551: aload #33
    //   2553: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2556: invokevirtual m_5776_ : ()Z
    //   2559: ifne -> 2653
    //   2562: aload #33
    //   2564: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2567: ifnull -> 2653
    //   2570: aload #33
    //   2572: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2575: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2578: new net/minecraft/commands/CommandSourceStack
    //   2581: dup
    //   2582: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2585: aload #33
    //   2587: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2590: aload #33
    //   2592: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2595: aload #33
    //   2597: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2600: instanceof net/minecraft/server/level/ServerLevel
    //   2603: ifeq -> 2617
    //   2606: aload #33
    //   2608: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2611: checkcast net/minecraft/server/level/ServerLevel
    //   2614: goto -> 2618
    //   2617: aconst_null
    //   2618: iconst_4
    //   2619: aload #33
    //   2621: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2624: invokeinterface getString : ()Ljava/lang/String;
    //   2629: aload #33
    //   2631: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2634: aload #33
    //   2636: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2639: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2642: aload #33
    //   2644: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2647: ldc 'data merge entity @s {NoAI:0b}'
    //   2649: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2652: pop
    //   2653: aload_1
    //   2654: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2657: ldc 'cnt1'
    //   2659: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2662: ldc2_w 140.0
    //   2665: dcmpl
    //   2666: iflt -> 2952
    //   2669: aload_1
    //   2670: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2673: invokevirtual m_5776_ : ()Z
    //   2676: ifne -> 2952
    //   2679: aload_1
    //   2680: invokevirtual m_146870_ : ()V
    //   2683: goto -> 2952
    //   2686: aload_1
    //   2687: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2690: ldc_w 'cnt3'
    //   2693: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2696: dconst_0
    //   2697: dcmpl
    //   2698: ifne -> 2952
    //   2701: aload_1
    //   2702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2705: ldc_w 'cnt3'
    //   2708: dconst_1
    //   2709: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2712: aload_1
    //   2713: invokevirtual m_20185_ : ()D
    //   2716: dstore_3
    //   2717: aload_1
    //   2718: invokevirtual m_20186_ : ()D
    //   2721: aload_1
    //   2722: invokevirtual m_20206_ : ()F
    //   2725: f2d
    //   2726: ldc2_w 0.5
    //   2729: dmul
    //   2730: dadd
    //   2731: dstore #19
    //   2733: aload_1
    //   2734: invokevirtual m_20189_ : ()D
    //   2737: dstore #5
    //   2739: aload_0
    //   2740: instanceof net/minecraft/server/level/ServerLevel
    //   2743: ifeq -> 2819
    //   2746: aload_0
    //   2747: checkcast net/minecraft/server/level/ServerLevel
    //   2750: astore #33
    //   2752: aload #33
    //   2754: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED : Lnet/minecraftforge/registries/RegistryObject;
    //   2757: invokevirtual get : ()Ljava/lang/Object;
    //   2760: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2763: dload_3
    //   2764: dload #19
    //   2766: dload #5
    //   2768: ldc_w 4.0
    //   2771: aload_1
    //   2772: invokevirtual m_20206_ : ()F
    //   2775: fmul
    //   2776: aload_1
    //   2777: invokevirtual m_20205_ : ()F
    //   2780: fmul
    //   2781: aload_1
    //   2782: invokevirtual m_20205_ : ()F
    //   2785: fmul
    //   2786: f2i
    //   2787: ldc2_w 0.2
    //   2790: aload_1
    //   2791: invokevirtual m_20205_ : ()F
    //   2794: f2d
    //   2795: dmul
    //   2796: ldc2_w 0.2
    //   2799: aload_1
    //   2800: invokevirtual m_20206_ : ()F
    //   2803: f2d
    //   2804: dmul
    //   2805: ldc2_w 0.2
    //   2808: aload_1
    //   2809: invokevirtual m_20205_ : ()F
    //   2812: f2d
    //   2813: dmul
    //   2814: dconst_1
    //   2815: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2818: pop
    //   2819: aload_0
    //   2820: instanceof net/minecraft/world/level/Level
    //   2823: ifeq -> 2938
    //   2826: aload_0
    //   2827: checkcast net/minecraft/world/level/Level
    //   2830: astore #33
    //   2832: aload #33
    //   2834: invokevirtual m_5776_ : ()Z
    //   2837: ifne -> 2892
    //   2840: aload #33
    //   2842: aconst_null
    //   2843: dload_3
    //   2844: dload #19
    //   2846: dload #5
    //   2848: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2851: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2854: new net/minecraft/resources/ResourceLocation
    //   2857: dup
    //   2858: ldc_w 'jujutsucraft:crush'
    //   2861: invokespecial <init> : (Ljava/lang/String;)V
    //   2864: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2869: checkcast net/minecraft/sounds/SoundEvent
    //   2872: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2875: ldc_w 0.5
    //   2878: ldc2_w 0.5
    //   2881: invokestatic random : ()D
    //   2884: dadd
    //   2885: d2f
    //   2886: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2889: goto -> 2938
    //   2892: aload #33
    //   2894: dload_3
    //   2895: dload #19
    //   2897: dload #5
    //   2899: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2902: new net/minecraft/resources/ResourceLocation
    //   2905: dup
    //   2906: ldc_w 'jujutsucraft:crush'
    //   2909: invokespecial <init> : (Ljava/lang/String;)V
    //   2912: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2917: checkcast net/minecraft/sounds/SoundEvent
    //   2920: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2923: ldc_w 0.5
    //   2926: ldc2_w 0.5
    //   2929: invokestatic random : ()D
    //   2932: dadd
    //   2933: d2f
    //   2934: iconst_0
    //   2935: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2938: aload_1
    //   2939: new net/minecraft/world/phys/Vec3
    //   2942: dup
    //   2943: dconst_0
    //   2944: dconst_0
    //   2945: dconst_0
    //   2946: invokespecial <init> : (DDD)V
    //   2949: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2952: return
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
    //   #48	-> 68
    //   #49	-> 75
    //   #50	-> 130
    //   #51	-> 142
    //   #52	-> 175
    //   #53	-> 189
    //   #55	-> 248
    //   #52	-> 256
    //   #57	-> 262
    //   #58	-> 276
    //   #59	-> 295
    //   #61	-> 303
    //   #63	-> 323
    //   #64	-> 326
    //   #65	-> 335
    //   #66	-> 341
    //   #67	-> 351
    //   #68	-> 361
    //   #69	-> 371
    //   #70	-> 381
    //   #71	-> 396
    //   #72	-> 406
    //   #76	-> 416
    //   #77	-> 419
    //   #78	-> 438
    //   #79	-> 489
    //   #78	-> 517
    //   #82	-> 521
    //   #83	-> 537
    //   #84	-> 547
    //   #88	-> 554
    //   #89	-> 574
    //   #90	-> 587
    //   #91	-> 597
    //   #92	-> 613
    //   #93	-> 623
    //   #94	-> 630
    //   #95	-> 692
    //   #96	-> 702
    //   #98	-> 712
    //   #99	-> 715
    //   #100	-> 780
    //   #101	-> 814
    //   #102	-> 824
    //   #103	-> 834
    //   #104	-> 844
    //   #105	-> 854
    //   #106	-> 869
    //   #107	-> 879
    //   #110	-> 889
    //   #111	-> 894
    //   #112	-> 906
    //   #113	-> 918
    //   #114	-> 930
    //   #115	-> 946
    //   #116	-> 961
    //   #117	-> 969
    //   #118	-> 984
    //   #119	-> 1008
    //   #120	-> 1036
    //   #121	-> 1062
    //   #122	-> 1120
    //   #124	-> 1150
    //   #125	-> 1195
    //   #126	-> 1203
    //   #127	-> 1248
    //   #128	-> 1257
    //   #129	-> 1302
    //   #134	-> 1311
    //   #136	-> 1321
    //   #137	-> 1372
    //   #138	-> 1395
    //   #139	-> 1434
    //   #140	-> 1465
    //   #141	-> 1471
    //   #142	-> 1481
    //   #143	-> 1487
    //   #144	-> 1505
    //   #145	-> 1512
    //   #148	-> 1515
    //   #150	-> 1518
    //   #151	-> 1528
    //   #152	-> 1535
    //   #153	-> 1544
    //   #154	-> 1565
    //   #155	-> 1586
    //   #157	-> 1607
    //   #158	-> 1610
    //   #159	-> 1618
    //   #160	-> 1626
    //   #161	-> 1636
    //   #162	-> 1646
    //   #163	-> 1656
    //   #164	-> 1666
    //   #165	-> 1681
    //   #166	-> 1691
    //   #169	-> 1701
    //   #170	-> 1726
    //   #172	-> 1742
    //   #174	-> 1755
    //   #175	-> 1780
    //   #177	-> 1796
    //   #179	-> 1809
    //   #180	-> 1834
    //   #182	-> 1850
    //   #184	-> 1863
    //   #185	-> 1875
    //   #186	-> 1887
    //   #188	-> 1902
    //   #189	-> 1916
    //   #190	-> 1930
    //   #192	-> 1944
    //   #193	-> 1966
    //   #194	-> 1982
    //   #195	-> 1993
    //   #196	-> 2004
    //   #198	-> 2015
    //   #199	-> 2032
    //   #200	-> 2037
    //   #201	-> 2043
    //   #202	-> 2049
    //   #203	-> 2058
    //   #204	-> 2074
    //   #205	-> 2085
    //   #206	-> 2102
    //   #207	-> 2113
    //   #208	-> 2126
    //   #209	-> 2139
    //   #210	-> 2149
    //   #211	-> 2160
    //   #212	-> 2208
    //   #211	-> 2227
    //   #214	-> 2230
    //   #215	-> 2235
    //   #216	-> 2242
    //   #217	-> 2249
    //   #218	-> 2276
    //   #220	-> 2290
    //   #221	-> 2312
    //   #222	-> 2325
    //   #223	-> 2346
    //   #224	-> 2362
    //   #225	-> 2375
    //   #226	-> 2403
    //   #227	-> 2416
    //   #228	-> 2444
    //   #229	-> 2462
    //   #230	-> 2478
    //   #231	-> 2498
    //   #232	-> 2525
    //   #233	-> 2536
    //   #202	-> 2539
    //   #240	-> 2548
    //   #241	-> 2551
    //   #242	-> 2570
    //   #243	-> 2621
    //   #242	-> 2649
    //   #246	-> 2653
    //   #247	-> 2669
    //   #248	-> 2679
    //   #253	-> 2686
    //   #254	-> 2701
    //   #255	-> 2712
    //   #256	-> 2717
    //   #257	-> 2733
    //   #258	-> 2739
    //   #259	-> 2752
    //   #260	-> 2800
    //   #259	-> 2815
    //   #261	-> 2819
    //   #262	-> 2832
    //   #263	-> 2840
    //   #265	-> 2892
    //   #268	-> 2938
    //   #271	-> 2952
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   88	40	33	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   202	40	35	_livingEntity4	Lnet/minecraft/world/entity/LivingEntity;
    //   155	107	34	_livingEntity6	Lnet/minecraft/world/entity/LivingEntity;
    //   396	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   326	90	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   419	102	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   869	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   715	174	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1021	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1049	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1075	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1100	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1133	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1465	50	36	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1395	123	33	_center	Lnet/minecraft/world/phys/Vec3;
    //   1434	84	34	_entfound	Ljava/util/List;
    //   1681	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1610	91	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   2338	24	34	_level	Lnet/minecraft/world/level/Level;
    //   2375	28	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2416	28	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2052	493	33	index0	I
    //   2551	102	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   2752	67	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2832	106	33	_level	Lnet/minecraft/world/level/Level;
    //   0	2953	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2953	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2946	2	entity_a	Lnet/minecraft/world/entity/Entity;
    //   9	2944	3	x_pos	D
    //   12	2941	5	z_pos	D
    //   15	2938	7	dis	D
    //   18	2935	9	CNT6	D
    //   21	2932	11	y_power	D
    //   24	2929	13	z_power	D
    //   27	2926	15	num1	D
    //   30	2923	17	x_power	D
    //   33	2920	19	y_pos	D
    //   36	2917	21	num4	D
    //   39	2914	23	num3	D
    //   42	2911	25	num2	D
    //   45	2908	27	distance	D
    //   48	2905	29	pitch	D
    //   51	2902	31	yaw	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1434	84	34	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIBodyRepelProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */