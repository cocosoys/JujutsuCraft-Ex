package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIUzumakiProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: dconst_0
    //   16: dstore #11
    //   18: dconst_0
    //   19: dstore #13
    //   21: dconst_0
    //   22: dstore #15
    //   24: dconst_0
    //   25: dstore #17
    //   27: dconst_0
    //   28: dstore #19
    //   30: dconst_0
    //   31: dstore #21
    //   33: dconst_0
    //   34: dstore #23
    //   36: dconst_0
    //   37: dstore #25
    //   39: aload_0
    //   40: instanceof net/minecraft/server/level/ServerLevel
    //   43: ifeq -> 90
    //   46: aload_0
    //   47: checkcast net/minecraft/server/level/ServerLevel
    //   50: astore #27
    //   52: aload #27
    //   54: getstatic net/minecraft/core/particles/ParticleTypes.f_123783_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   57: dload_1
    //   58: dload_3
    //   59: aload #7
    //   61: invokevirtual m_20206_ : ()F
    //   64: f2d
    //   65: ldc2_w 0.5
    //   68: dmul
    //   69: dadd
    //   70: dload #5
    //   72: bipush #80
    //   74: ldc2_w 8.0
    //   77: ldc2_w 8.0
    //   80: ldc2_w 8.0
    //   83: ldc2_w 0.5
    //   86: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   89: pop
    //   90: aload_0
    //   91: instanceof net/minecraft/server/level/ServerLevel
    //   94: ifeq -> 140
    //   97: aload_0
    //   98: checkcast net/minecraft/server/level/ServerLevel
    //   101: astore #27
    //   103: aload #27
    //   105: getstatic net/minecraft/core/particles/ParticleTypes.f_123746_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   108: dload_1
    //   109: dload_3
    //   110: aload #7
    //   112: invokevirtual m_20206_ : ()F
    //   115: f2d
    //   116: ldc2_w 0.5
    //   119: dmul
    //   120: dadd
    //   121: dload #5
    //   123: iconst_1
    //   124: ldc2_w 8.0
    //   127: ldc2_w 8.0
    //   130: ldc2_w 8.0
    //   133: ldc2_w 0.5
    //   136: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   139: pop
    //   140: aload #7
    //   142: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   145: dstore #25
    //   147: aload #7
    //   149: instanceof net/mcreator/jujutsucraft/entity/UzumakiEntity
    //   152: ifeq -> 182
    //   155: aload #7
    //   157: checkcast net/mcreator/jujutsucraft/entity/UzumakiEntity
    //   160: astore #27
    //   162: aload #27
    //   164: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   167: getstatic net/mcreator/jujutsucraft/entity/UzumakiEntity.DATA_move : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   170: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   173: checkcast java/lang/Boolean
    //   176: invokevirtual booleanValue : ()Z
    //   179: ifne -> 1341
    //   182: aload #7
    //   184: instanceof net/minecraft/world/entity/LivingEntity
    //   187: ifeq -> 237
    //   190: aload #7
    //   192: checkcast net/minecraft/world/entity/LivingEntity
    //   195: astore #28
    //   197: aload #28
    //   199: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   202: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   205: invokevirtual get : ()Ljava/lang/Object;
    //   208: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   211: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   214: ifeq -> 237
    //   217: aload #28
    //   219: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   222: invokevirtual get : ()Ljava/lang/Object;
    //   225: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   228: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   231: invokevirtual m_22115_ : ()D
    //   234: goto -> 238
    //   237: dconst_0
    //   238: ldc2_w 1.5
    //   241: dcmpg
    //   242: ifge -> 357
    //   245: aload #7
    //   247: instanceof net/minecraft/world/entity/LivingEntity
    //   250: ifeq -> 357
    //   253: aload #7
    //   255: checkcast net/minecraft/world/entity/LivingEntity
    //   258: astore #29
    //   260: aload #29
    //   262: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   265: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   268: invokevirtual get : ()Ljava/lang/Object;
    //   271: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   274: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   277: ifeq -> 357
    //   280: aload #29
    //   282: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   285: invokevirtual get : ()Ljava/lang/Object;
    //   288: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   291: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   294: aload #7
    //   296: instanceof net/minecraft/world/entity/LivingEntity
    //   299: ifeq -> 349
    //   302: aload #7
    //   304: checkcast net/minecraft/world/entity/LivingEntity
    //   307: astore #30
    //   309: aload #30
    //   311: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   314: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   317: invokevirtual get : ()Ljava/lang/Object;
    //   320: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   323: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   326: ifeq -> 349
    //   329: aload #30
    //   331: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   334: invokevirtual get : ()Ljava/lang/Object;
    //   337: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   340: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   343: invokevirtual m_22115_ : ()D
    //   346: goto -> 350
    //   349: dconst_0
    //   350: ldc2_w 0.1
    //   353: dadd
    //   354: invokevirtual m_22100_ : (D)V
    //   357: aload #7
    //   359: new net/minecraft/world/phys/Vec3
    //   362: dup
    //   363: dconst_0
    //   364: dconst_0
    //   365: dconst_0
    //   366: invokespecial <init> : (DDD)V
    //   369: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   372: aload #7
    //   374: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   377: ldc 'Stop'
    //   379: iconst_0
    //   380: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   383: aload #7
    //   385: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   388: ldc 'cnt1'
    //   390: dconst_0
    //   391: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   394: aload #7
    //   396: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   399: ldc 'cnt2'
    //   401: dconst_0
    //   402: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   405: iconst_0
    //   406: istore #10
    //   408: aload #7
    //   410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   413: ldc 'NameRanged_ranged'
    //   415: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   418: dconst_0
    //   419: dcmpl
    //   420: ifeq -> 764
    //   423: aload_0
    //   424: aload #7
    //   426: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   429: ifeq -> 764
    //   432: aload_0
    //   433: aload #7
    //   435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   438: ldc 'OWNER_UUID'
    //   440: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   443: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   446: astore #8
    //   448: aload #7
    //   450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   453: ldc 'NameRanged_ranged'
    //   455: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   458: aload #8
    //   460: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   463: ldc 'NameRanged'
    //   465: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   468: dcmpl
    //   469: ifne -> 764
    //   472: aload #8
    //   474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   477: ldc 'skill'
    //   479: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   482: dconst_0
    //   483: dcmpl
    //   484: ifle -> 764
    //   487: aload #8
    //   489: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   492: ldc 'cnt1'
    //   494: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   497: ldc2_w 80.0
    //   500: dcmpg
    //   501: ifge -> 764
    //   504: iconst_1
    //   505: istore #10
    //   507: aload #7
    //   509: astore #28
    //   511: aload #28
    //   513: aload #8
    //   515: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   518: ldc 'x_pos'
    //   520: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   523: aload #8
    //   525: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   528: ldc 'y_pos'
    //   530: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   533: aload #8
    //   535: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   538: ldc 'z_pos'
    //   540: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   543: invokevirtual m_6021_ : (DDD)V
    //   546: aload #28
    //   548: instanceof net/minecraft/server/level/ServerPlayer
    //   551: ifeq -> 609
    //   554: aload #28
    //   556: checkcast net/minecraft/server/level/ServerPlayer
    //   559: astore #29
    //   561: aload #29
    //   563: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   566: aload #8
    //   568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   571: ldc 'x_pos'
    //   573: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   576: aload #8
    //   578: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   581: ldc 'y_pos'
    //   583: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   586: aload #8
    //   588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   591: ldc 'z_pos'
    //   593: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   596: aload #28
    //   598: invokevirtual m_146908_ : ()F
    //   601: aload #28
    //   603: invokevirtual m_146909_ : ()F
    //   606: invokevirtual m_9774_ : (DDDFF)V
    //   609: aload #7
    //   611: astore #28
    //   613: aload #28
    //   615: aload #8
    //   617: invokevirtual m_146908_ : ()F
    //   620: invokevirtual m_146922_ : (F)V
    //   623: aload #28
    //   625: fconst_0
    //   626: invokevirtual m_146926_ : (F)V
    //   629: aload #28
    //   631: aload #28
    //   633: invokevirtual m_146908_ : ()F
    //   636: invokevirtual m_5618_ : (F)V
    //   639: aload #28
    //   641: aload #28
    //   643: invokevirtual m_146908_ : ()F
    //   646: invokevirtual m_5616_ : (F)V
    //   649: aload #28
    //   651: aload #28
    //   653: invokevirtual m_146908_ : ()F
    //   656: putfield f_19859_ : F
    //   659: aload #28
    //   661: aload #28
    //   663: invokevirtual m_146909_ : ()F
    //   666: putfield f_19860_ : F
    //   669: aload #28
    //   671: instanceof net/minecraft/world/entity/LivingEntity
    //   674: ifeq -> 704
    //   677: aload #28
    //   679: checkcast net/minecraft/world/entity/LivingEntity
    //   682: astore #29
    //   684: aload #29
    //   686: aload #29
    //   688: invokevirtual m_146908_ : ()F
    //   691: putfield f_20884_ : F
    //   694: aload #29
    //   696: aload #29
    //   698: invokevirtual m_146908_ : ()F
    //   701: putfield f_20886_ : F
    //   704: aload #7
    //   706: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   709: ldc 'x_power'
    //   711: aload #8
    //   713: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   716: ldc 'x_power'
    //   718: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   721: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   724: aload #7
    //   726: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   729: ldc 'y_power'
    //   731: aload #8
    //   733: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   736: ldc 'y_power'
    //   738: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   741: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   744: aload #7
    //   746: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   749: ldc 'z_power'
    //   751: aload #8
    //   753: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   756: ldc 'z_power'
    //   758: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   761: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   764: ldc2_w -200.0
    //   767: invokestatic random : ()D
    //   770: dsub
    //   771: dstore #17
    //   773: iload #10
    //   775: ifeq -> 786
    //   778: aload #7
    //   780: invokevirtual m_6084_ : ()Z
    //   783: ifne -> 858
    //   786: aload_0
    //   787: instanceof net/minecraft/server/level/ServerLevel
    //   790: ifeq -> 858
    //   793: aload_0
    //   794: checkcast net/minecraft/server/level/ServerLevel
    //   797: astore #28
    //   799: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.CROW : Lnet/minecraftforge/registries/RegistryObject;
    //   802: invokevirtual get : ()Ljava/lang/Object;
    //   805: checkcast net/minecraft/world/entity/EntityType
    //   808: aload #28
    //   810: aload #7
    //   812: invokevirtual m_20185_ : ()D
    //   815: dload #17
    //   817: aload #7
    //   819: invokevirtual m_20189_ : ()D
    //   822: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   825: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   828: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   831: astore #29
    //   833: aload #29
    //   835: ifnull -> 858
    //   838: aload #29
    //   840: aload_0
    //   841: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   846: invokeinterface m_188501_ : ()F
    //   851: ldc_w 360.0
    //   854: fmul
    //   855: invokevirtual m_146922_ : (F)V
    //   858: iconst_0
    //   859: istore #9
    //   861: new net/minecraft/world/phys/Vec3
    //   864: dup
    //   865: aload #7
    //   867: invokevirtual m_20185_ : ()D
    //   870: dload #17
    //   872: aload #7
    //   874: invokevirtual m_20189_ : ()D
    //   877: invokespecial <init> : (DDD)V
    //   880: astore #28
    //   882: aload_0
    //   883: ldc net/minecraft/world/entity/Entity
    //   885: new net/minecraft/world/phys/AABB
    //   888: dup
    //   889: aload #28
    //   891: aload #28
    //   893: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   896: ldc2_w 0.5
    //   899: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   902: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   907: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   912: astore #29
    //   914: aload #29
    //   916: invokeinterface iterator : ()Ljava/util/Iterator;
    //   921: astore #30
    //   923: aload #30
    //   925: invokeinterface hasNext : ()Z
    //   930: ifeq -> 1093
    //   933: aload #30
    //   935: invokeinterface next : ()Ljava/lang/Object;
    //   940: checkcast net/minecraft/world/entity/Entity
    //   943: astore #31
    //   945: aload #31
    //   947: instanceof net/mcreator/jujutsucraft/entity/CrowEntity
    //   950: ifeq -> 1090
    //   953: aload #31
    //   955: invokevirtual m_6084_ : ()Z
    //   958: ifeq -> 1090
    //   961: aload #31
    //   963: astore #32
    //   965: aload #32
    //   967: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   970: invokevirtual m_5776_ : ()Z
    //   973: ifne -> 1068
    //   976: aload #32
    //   978: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   981: ifnull -> 1068
    //   984: aload #32
    //   986: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   989: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   992: new net/minecraft/commands/CommandSourceStack
    //   995: dup
    //   996: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   999: aload #32
    //   1001: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1004: aload #32
    //   1006: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1009: aload #32
    //   1011: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1014: instanceof net/minecraft/server/level/ServerLevel
    //   1017: ifeq -> 1031
    //   1020: aload #32
    //   1022: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1025: checkcast net/minecraft/server/level/ServerLevel
    //   1028: goto -> 1032
    //   1031: aconst_null
    //   1032: iconst_4
    //   1033: aload #32
    //   1035: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1038: invokeinterface getString : ()Ljava/lang/String;
    //   1043: aload #32
    //   1045: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1048: aload #32
    //   1050: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1053: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1056: aload #32
    //   1058: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1061: ldc_w 'kill @s'
    //   1064: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1067: pop
    //   1068: aload #31
    //   1070: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1073: invokevirtual m_5776_ : ()Z
    //   1076: ifne -> 1084
    //   1079: aload #31
    //   1081: invokevirtual m_146870_ : ()V
    //   1084: iconst_1
    //   1085: istore #9
    //   1087: goto -> 1093
    //   1090: goto -> 923
    //   1093: iload #9
    //   1095: ifeq -> 3025
    //   1098: aload #7
    //   1100: instanceof net/mcreator/jujutsucraft/entity/UzumakiEntity
    //   1103: ifeq -> 1128
    //   1106: aload #7
    //   1108: checkcast net/mcreator/jujutsucraft/entity/UzumakiEntity
    //   1111: astore #28
    //   1113: aload #28
    //   1115: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1118: getstatic net/mcreator/jujutsucraft/entity/UzumakiEntity.DATA_move : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1121: iconst_1
    //   1122: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   1125: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   1128: aload_0
    //   1129: instanceof net/minecraft/world/level/Level
    //   1132: ifeq -> 1235
    //   1135: aload_0
    //   1136: checkcast net/minecraft/world/level/Level
    //   1139: astore #28
    //   1141: aload #28
    //   1143: invokevirtual m_5776_ : ()Z
    //   1146: ifne -> 1195
    //   1149: aload #28
    //   1151: aconst_null
    //   1152: dload_1
    //   1153: dload_3
    //   1154: dload #5
    //   1156: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1159: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1162: new net/minecraft/resources/ResourceLocation
    //   1165: dup
    //   1166: ldc_w 'ambient.cave'
    //   1169: invokespecial <init> : (Ljava/lang/String;)V
    //   1172: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1177: checkcast net/minecraft/sounds/SoundEvent
    //   1180: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1183: ldc_w 5.0
    //   1186: ldc_w 0.75
    //   1189: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1192: goto -> 1235
    //   1195: aload #28
    //   1197: dload_1
    //   1198: dload_3
    //   1199: dload #5
    //   1201: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1204: new net/minecraft/resources/ResourceLocation
    //   1207: dup
    //   1208: ldc_w 'ambient.cave'
    //   1211: invokespecial <init> : (Ljava/lang/String;)V
    //   1214: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1219: checkcast net/minecraft/sounds/SoundEvent
    //   1222: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1225: ldc_w 5.0
    //   1228: ldc_w 0.75
    //   1231: iconst_0
    //   1232: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1235: aload_0
    //   1236: instanceof net/minecraft/world/level/Level
    //   1239: ifeq -> 1338
    //   1242: aload_0
    //   1243: checkcast net/minecraft/world/level/Level
    //   1246: astore #28
    //   1248: aload #28
    //   1250: invokevirtual m_5776_ : ()Z
    //   1253: ifne -> 1300
    //   1256: aload #28
    //   1258: aconst_null
    //   1259: dload_1
    //   1260: dload_3
    //   1261: dload #5
    //   1263: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1266: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1269: new net/minecraft/resources/ResourceLocation
    //   1272: dup
    //   1273: ldc_w 'ambient.cave'
    //   1276: invokespecial <init> : (Ljava/lang/String;)V
    //   1279: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1284: checkcast net/minecraft/sounds/SoundEvent
    //   1287: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1290: ldc_w 5.0
    //   1293: fconst_1
    //   1294: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1297: goto -> 1338
    //   1300: aload #28
    //   1302: dload_1
    //   1303: dload_3
    //   1304: dload #5
    //   1306: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1309: new net/minecraft/resources/ResourceLocation
    //   1312: dup
    //   1313: ldc_w 'ambient.cave'
    //   1316: invokespecial <init> : (Ljava/lang/String;)V
    //   1319: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1324: checkcast net/minecraft/sounds/SoundEvent
    //   1327: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1330: ldc_w 5.0
    //   1333: fconst_1
    //   1334: iconst_0
    //   1335: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1338: goto -> 3025
    //   1341: aload #7
    //   1343: instanceof net/minecraft/world/entity/LivingEntity
    //   1346: ifeq -> 1396
    //   1349: aload #7
    //   1351: checkcast net/minecraft/world/entity/LivingEntity
    //   1354: astore #28
    //   1356: aload #28
    //   1358: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1361: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1364: invokevirtual get : ()Ljava/lang/Object;
    //   1367: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1370: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1373: ifeq -> 1396
    //   1376: aload #28
    //   1378: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1381: invokevirtual get : ()Ljava/lang/Object;
    //   1384: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1387: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1390: invokevirtual m_22115_ : ()D
    //   1393: goto -> 1397
    //   1396: dconst_0
    //   1397: ldc2_w 0.1
    //   1400: dcmpl
    //   1401: ifle -> 1522
    //   1404: aload #7
    //   1406: instanceof net/minecraft/world/entity/LivingEntity
    //   1409: ifeq -> 1522
    //   1412: aload #7
    //   1414: checkcast net/minecraft/world/entity/LivingEntity
    //   1417: astore #29
    //   1419: aload #29
    //   1421: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1424: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1427: invokevirtual get : ()Ljava/lang/Object;
    //   1430: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1433: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1436: ifeq -> 1522
    //   1439: aload #29
    //   1441: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1444: invokevirtual get : ()Ljava/lang/Object;
    //   1447: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1450: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1453: aload #7
    //   1455: instanceof net/minecraft/world/entity/LivingEntity
    //   1458: ifeq -> 1508
    //   1461: aload #7
    //   1463: checkcast net/minecraft/world/entity/LivingEntity
    //   1466: astore #30
    //   1468: aload #30
    //   1470: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1473: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1476: invokevirtual get : ()Ljava/lang/Object;
    //   1479: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1482: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1485: ifeq -> 1508
    //   1488: aload #30
    //   1490: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1493: invokevirtual get : ()Ljava/lang/Object;
    //   1496: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1499: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1502: invokevirtual m_22115_ : ()D
    //   1505: goto -> 1509
    //   1508: dconst_0
    //   1509: ldc2_w 0.1
    //   1512: dsub
    //   1513: ldc2_w 0.1
    //   1516: invokestatic max : (DD)D
    //   1519: invokevirtual m_22100_ : (D)V
    //   1522: aload #7
    //   1524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1527: ldc 'cnt1'
    //   1529: aload #7
    //   1531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1534: ldc 'cnt1'
    //   1536: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1539: dconst_1
    //   1540: dadd
    //   1541: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1544: aload #7
    //   1546: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1549: ldc 'cnt2'
    //   1551: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1554: dconst_0
    //   1555: dcmpl
    //   1556: ifne -> 2160
    //   1559: aload #7
    //   1561: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1564: invokevirtual m_7096_ : ()D
    //   1567: ldc2_w 2.0
    //   1570: invokestatic pow : (DD)D
    //   1573: aload #7
    //   1575: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1578: invokevirtual m_7098_ : ()D
    //   1581: ldc2_w 2.0
    //   1584: invokestatic pow : (DD)D
    //   1587: dadd
    //   1588: aload #7
    //   1590: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1593: invokevirtual m_7094_ : ()D
    //   1596: ldc2_w 2.0
    //   1599: invokestatic pow : (DD)D
    //   1602: dadd
    //   1603: invokestatic sqrt : (D)D
    //   1606: ldc2_w 0.5
    //   1609: dcmpg
    //   1610: ifge -> 1630
    //   1613: aload #7
    //   1615: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1618: ldc 'cnt1'
    //   1620: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1623: ldc2_w 12.0
    //   1626: dcmpl
    //   1627: ifgt -> 1655
    //   1630: aload #7
    //   1632: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1635: ldc 'cnt1'
    //   1637: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1640: ldc2_w 50.0
    //   1643: dcmpl
    //   1644: ifgt -> 1655
    //   1647: aload #7
    //   1649: invokevirtual m_6084_ : ()Z
    //   1652: ifne -> 1666
    //   1655: aload #7
    //   1657: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1660: ldc 'cnt2'
    //   1662: dconst_1
    //   1663: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1666: aload #7
    //   1668: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1671: ldc 'cnt2'
    //   1673: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1676: dconst_0
    //   1677: dcmpl
    //   1678: ifle -> 1726
    //   1681: aload #7
    //   1683: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1686: ldc 'x_pos'
    //   1688: dload_1
    //   1689: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1692: aload #7
    //   1694: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1697: ldc 'y_pos'
    //   1699: dload_3
    //   1700: aload #7
    //   1702: invokevirtual m_20206_ : ()F
    //   1705: f2d
    //   1706: ldc2_w 0.5
    //   1709: dmul
    //   1710: dadd
    //   1711: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1714: aload #7
    //   1716: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1719: ldc 'z_pos'
    //   1721: dload #5
    //   1723: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1726: aload #7
    //   1728: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1731: ldc 'cnt1'
    //   1733: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1736: ldc2_w 10.0
    //   1739: dcmpl
    //   1740: ifle -> 2058
    //   1743: aload #7
    //   1745: instanceof net/minecraft/world/entity/LivingEntity
    //   1748: ifeq -> 1790
    //   1751: aload #7
    //   1753: checkcast net/minecraft/world/entity/LivingEntity
    //   1756: astore #28
    //   1758: aload #28
    //   1760: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1763: invokevirtual m_5776_ : ()Z
    //   1766: ifne -> 1790
    //   1769: aload #28
    //   1771: new net/minecraft/world/effect/MobEffectInstance
    //   1774: dup
    //   1775: getstatic net/minecraft/world/effect/MobEffects.f_19609_ : Lnet/minecraft/world/effect/MobEffect;
    //   1778: bipush #60
    //   1780: iconst_1
    //   1781: iconst_0
    //   1782: iconst_0
    //   1783: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1786: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1789: pop
    //   1790: aload #7
    //   1792: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1795: ldc 'Stop'
    //   1797: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1800: ifne -> 1866
    //   1803: aload #7
    //   1805: new net/minecraft/world/phys/Vec3
    //   1808: dup
    //   1809: aload #7
    //   1811: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1814: ldc 'x_power'
    //   1816: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1819: ldc2_w 0.5
    //   1822: dmul
    //   1823: aload #7
    //   1825: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1828: ldc 'y_power'
    //   1830: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1833: ldc2_w 0.5
    //   1836: dmul
    //   1837: aload #7
    //   1839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1842: ldc 'z_power'
    //   1844: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1847: ldc2_w 0.5
    //   1850: dmul
    //   1851: invokespecial <init> : (DDD)V
    //   1854: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1857: aload_0
    //   1858: aload #7
    //   1860: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1863: goto -> 1892
    //   1866: aload #7
    //   1868: new net/minecraft/world/phys/Vec3
    //   1871: dup
    //   1872: dconst_0
    //   1873: dconst_0
    //   1874: dconst_0
    //   1875: invokespecial <init> : (DDD)V
    //   1878: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1881: aload #7
    //   1883: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1886: ldc 'Stop'
    //   1888: iconst_1
    //   1889: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1892: aload #7
    //   1894: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1897: ldc_w 'Damage'
    //   1900: ldc2_w 52.0
    //   1903: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1906: aload #7
    //   1908: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1911: ldc_w 'Range'
    //   1914: ldc2_w 12.0
    //   1917: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1920: aload #7
    //   1922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1925: ldc_w 'knockback'
    //   1928: ldc2_w 2.0
    //   1931: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1934: aload #7
    //   1936: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1939: ldc_w 'effectConfirm'
    //   1942: ldc2_w 2.0
    //   1945: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1948: aload_0
    //   1949: dload_1
    //   1950: dload_3
    //   1951: aload #7
    //   1953: invokevirtual m_20206_ : ()F
    //   1956: f2d
    //   1957: ldc2_w 0.5
    //   1960: dmul
    //   1961: dadd
    //   1962: dload #5
    //   1964: aload #7
    //   1966: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1969: aload_0
    //   1970: dload #25
    //   1972: ldc2_w 0.25
    //   1975: dmul
    //   1976: ldc2_w 15.0
    //   1979: dload #25
    //   1981: dmul
    //   1982: ldc2_w 10.0
    //   1985: dconst_1
    //   1986: dload_1
    //   1987: dload_1
    //   1988: aload #7
    //   1990: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1993: ldc 'x_power'
    //   1995: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1998: dadd
    //   1999: dload_3
    //   2000: aload #7
    //   2002: invokevirtual m_20206_ : ()F
    //   2005: f2d
    //   2006: ldc2_w 0.5
    //   2009: dmul
    //   2010: dadd
    //   2011: dload_3
    //   2012: aload #7
    //   2014: invokevirtual m_20206_ : ()F
    //   2017: f2d
    //   2018: ldc2_w 0.5
    //   2021: dmul
    //   2022: dadd
    //   2023: aload #7
    //   2025: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2028: ldc 'y_power'
    //   2030: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2033: dadd
    //   2034: dload #5
    //   2036: dload #5
    //   2038: aload #7
    //   2040: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2043: ldc 'z_power'
    //   2045: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2048: dadd
    //   2049: ldc_w 'minecraft:soul'
    //   2052: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   2055: goto -> 2992
    //   2058: aload #7
    //   2060: new net/minecraft/world/phys/Vec3
    //   2063: dup
    //   2064: dconst_0
    //   2065: dconst_0
    //   2066: dconst_0
    //   2067: invokespecial <init> : (DDD)V
    //   2070: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2073: aload_0
    //   2074: instanceof net/minecraft/server/level/ServerLevel
    //   2077: ifeq -> 2157
    //   2080: aload_0
    //   2081: checkcast net/minecraft/server/level/ServerLevel
    //   2084: astore #28
    //   2086: aload #28
    //   2088: getstatic net/minecraft/core/particles/ParticleTypes.f_123746_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2091: dload_1
    //   2092: dload_3
    //   2093: aload #7
    //   2095: invokevirtual m_20206_ : ()F
    //   2098: f2d
    //   2099: ldc2_w 0.5
    //   2102: dmul
    //   2103: dadd
    //   2104: dload #5
    //   2106: bipush #50
    //   2108: ldc2_w 1.5
    //   2111: aload #7
    //   2113: invokevirtual m_20205_ : ()F
    //   2116: f2d
    //   2117: dmul
    //   2118: ldc2_w 0.25
    //   2121: dmul
    //   2122: ldc2_w 1.5
    //   2125: aload #7
    //   2127: invokevirtual m_20206_ : ()F
    //   2130: f2d
    //   2131: dmul
    //   2132: ldc2_w 0.25
    //   2135: dmul
    //   2136: ldc2_w 1.5
    //   2139: aload #7
    //   2141: invokevirtual m_20205_ : ()F
    //   2144: f2d
    //   2145: dmul
    //   2146: ldc2_w 0.25
    //   2149: dmul
    //   2150: ldc2_w 0.25
    //   2153: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2156: pop
    //   2157: goto -> 2992
    //   2160: aload #7
    //   2162: new net/minecraft/world/phys/Vec3
    //   2165: dup
    //   2166: dconst_0
    //   2167: dconst_0
    //   2168: dconst_0
    //   2169: invokespecial <init> : (DDD)V
    //   2172: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2175: aload #7
    //   2177: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2180: ldc 'cnt2'
    //   2182: aload #7
    //   2184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2187: ldc 'cnt2'
    //   2189: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2192: dconst_1
    //   2193: dadd
    //   2194: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2197: aload #7
    //   2199: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2202: ldc 'x_pos'
    //   2204: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2207: dstore #11
    //   2209: aload #7
    //   2211: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2214: ldc 'y_pos'
    //   2216: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2219: aload #7
    //   2221: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2224: ldc 'cnt2'
    //   2226: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2229: ldc2_w 2.0
    //   2232: dsub
    //   2233: ldc2_w 2.0
    //   2236: dmul
    //   2237: dadd
    //   2238: dstore #13
    //   2240: aload #7
    //   2242: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2245: ldc 'z_pos'
    //   2247: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2250: dstore #15
    //   2252: aload_0
    //   2253: instanceof net/minecraft/server/level/ServerLevel
    //   2256: ifeq -> 2327
    //   2259: aload_0
    //   2260: checkcast net/minecraft/server/level/ServerLevel
    //   2263: astore #28
    //   2265: aload #28
    //   2267: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2270: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2273: new net/minecraft/commands/CommandSourceStack
    //   2276: dup
    //   2277: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2280: new net/minecraft/world/phys/Vec3
    //   2283: dup
    //   2284: dload #11
    //   2286: dload #13
    //   2288: dload #15
    //   2290: invokespecial <init> : (DDD)V
    //   2293: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   2296: aload #28
    //   2298: iconst_4
    //   2299: ldc_w ''
    //   2302: ldc_w ''
    //   2305: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2308: aload #28
    //   2310: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2313: aconst_null
    //   2314: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2317: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   2320: ldc_w 'particle minecraft:soul ~ ~ ~ 8 8 8 2 150 force'
    //   2323: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2326: pop
    //   2327: aload_0
    //   2328: instanceof net/minecraft/server/level/ServerLevel
    //   2331: ifeq -> 2402
    //   2334: aload_0
    //   2335: checkcast net/minecraft/server/level/ServerLevel
    //   2338: astore #28
    //   2340: aload #28
    //   2342: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2345: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2348: new net/minecraft/commands/CommandSourceStack
    //   2351: dup
    //   2352: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2355: new net/minecraft/world/phys/Vec3
    //   2358: dup
    //   2359: dload #11
    //   2361: dload #13
    //   2363: dload #15
    //   2365: invokespecial <init> : (DDD)V
    //   2368: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   2371: aload #28
    //   2373: iconst_4
    //   2374: ldc_w ''
    //   2377: ldc_w ''
    //   2380: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2383: aload #28
    //   2385: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2388: aconst_null
    //   2389: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2392: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   2395: ldc_w 'particle minecraft:explosion ~ ~ ~ 8 8 8 1 150 force'
    //   2398: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2401: pop
    //   2402: aload #7
    //   2404: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2407: ldc 'cnt2'
    //   2409: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2412: ldc2_w 15.0
    //   2415: dcmpg
    //   2416: ifge -> 2705
    //   2419: aload #7
    //   2421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2424: ldc_w 'Damage'
    //   2427: ldc2_w 52.0
    //   2430: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2433: aload #7
    //   2435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2438: ldc_w 'Range'
    //   2441: ldc2_w 32.0
    //   2444: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2447: aload #7
    //   2449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2452: ldc_w 'knockback'
    //   2455: ldc2_w 2.0
    //   2458: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2461: aload #7
    //   2463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2466: ldc_w 'effectConfirm'
    //   2469: ldc2_w 2.0
    //   2472: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2475: aload_0
    //   2476: dload #11
    //   2478: dload #13
    //   2480: dload #15
    //   2482: aload #7
    //   2484: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2487: aload_0
    //   2488: instanceof net/minecraft/world/level/Level
    //   2491: ifeq -> 2594
    //   2494: aload_0
    //   2495: checkcast net/minecraft/world/level/Level
    //   2498: astore #28
    //   2500: aload #28
    //   2502: invokevirtual m_5776_ : ()Z
    //   2505: ifne -> 2554
    //   2508: aload #28
    //   2510: aconst_null
    //   2511: dload #11
    //   2513: dload #13
    //   2515: dload #15
    //   2517: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2520: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2523: new net/minecraft/resources/ResourceLocation
    //   2526: dup
    //   2527: ldc_w 'block.end_gateway.spawn'
    //   2530: invokespecial <init> : (Ljava/lang/String;)V
    //   2533: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2538: checkcast net/minecraft/sounds/SoundEvent
    //   2541: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2544: ldc_w 5.0
    //   2547: fconst_1
    //   2548: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2551: goto -> 2594
    //   2554: aload #28
    //   2556: dload #11
    //   2558: dload #13
    //   2560: dload #15
    //   2562: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2565: new net/minecraft/resources/ResourceLocation
    //   2568: dup
    //   2569: ldc_w 'block.end_gateway.spawn'
    //   2572: invokespecial <init> : (Ljava/lang/String;)V
    //   2575: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2580: checkcast net/minecraft/sounds/SoundEvent
    //   2583: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2586: ldc_w 5.0
    //   2589: fconst_1
    //   2590: iconst_0
    //   2591: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2594: aload_0
    //   2595: instanceof net/minecraft/world/level/Level
    //   2598: ifeq -> 2705
    //   2601: aload_0
    //   2602: checkcast net/minecraft/world/level/Level
    //   2605: astore #28
    //   2607: aload #28
    //   2609: invokevirtual m_5776_ : ()Z
    //   2612: ifne -> 2663
    //   2615: aload #28
    //   2617: aconst_null
    //   2618: dload #11
    //   2620: dload #13
    //   2622: dload #15
    //   2624: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2627: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2630: new net/minecraft/resources/ResourceLocation
    //   2633: dup
    //   2634: ldc_w 'block.end_gateway.spawn'
    //   2637: invokespecial <init> : (Ljava/lang/String;)V
    //   2640: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2645: checkcast net/minecraft/sounds/SoundEvent
    //   2648: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2651: ldc_w 5.0
    //   2654: ldc_w 0.5
    //   2657: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2660: goto -> 2705
    //   2663: aload #28
    //   2665: dload #11
    //   2667: dload #13
    //   2669: dload #15
    //   2671: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2674: new net/minecraft/resources/ResourceLocation
    //   2677: dup
    //   2678: ldc_w 'block.end_gateway.spawn'
    //   2681: invokespecial <init> : (Ljava/lang/String;)V
    //   2684: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2689: checkcast net/minecraft/sounds/SoundEvent
    //   2692: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2695: ldc_w 5.0
    //   2698: ldc_w 0.5
    //   2701: iconst_0
    //   2702: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2705: aload #7
    //   2707: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2710: ldc 'cnt2'
    //   2712: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2715: ldc2_w 3.0
    //   2718: dcmpg
    //   2719: ifge -> 2992
    //   2722: aload #7
    //   2724: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2727: ldc_w 'BlockRange'
    //   2730: ldc2_w 24.0
    //   2733: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2736: aload #7
    //   2738: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2741: ldc_w 'BlockDamage'
    //   2744: ldc2_w 18.0
    //   2747: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2750: aload #7
    //   2752: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2755: ldc_w 'noParticle'
    //   2758: iconst_1
    //   2759: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2762: aload_0
    //   2763: dload #11
    //   2765: dload #13
    //   2767: dload #15
    //   2769: aload #7
    //   2771: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2774: aload_0
    //   2775: instanceof net/minecraft/world/level/Level
    //   2778: ifeq -> 2881
    //   2781: aload_0
    //   2782: checkcast net/minecraft/world/level/Level
    //   2785: astore #28
    //   2787: aload #28
    //   2789: invokevirtual m_5776_ : ()Z
    //   2792: ifne -> 2841
    //   2795: aload #28
    //   2797: aconst_null
    //   2798: dload #11
    //   2800: dload #13
    //   2802: dload #15
    //   2804: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2807: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2810: new net/minecraft/resources/ResourceLocation
    //   2813: dup
    //   2814: ldc_w 'block.end_gateway.spawn'
    //   2817: invokespecial <init> : (Ljava/lang/String;)V
    //   2820: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2825: checkcast net/minecraft/sounds/SoundEvent
    //   2828: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2831: ldc_w 5.0
    //   2834: fconst_1
    //   2835: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2838: goto -> 2881
    //   2841: aload #28
    //   2843: dload #11
    //   2845: dload #13
    //   2847: dload #15
    //   2849: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2852: new net/minecraft/resources/ResourceLocation
    //   2855: dup
    //   2856: ldc_w 'block.end_gateway.spawn'
    //   2859: invokespecial <init> : (Ljava/lang/String;)V
    //   2862: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2867: checkcast net/minecraft/sounds/SoundEvent
    //   2870: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2873: ldc_w 5.0
    //   2876: fconst_1
    //   2877: iconst_0
    //   2878: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2881: aload_0
    //   2882: instanceof net/minecraft/world/level/Level
    //   2885: ifeq -> 2992
    //   2888: aload_0
    //   2889: checkcast net/minecraft/world/level/Level
    //   2892: astore #28
    //   2894: aload #28
    //   2896: invokevirtual m_5776_ : ()Z
    //   2899: ifne -> 2950
    //   2902: aload #28
    //   2904: aconst_null
    //   2905: dload #11
    //   2907: dload #13
    //   2909: dload #15
    //   2911: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2914: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2917: new net/minecraft/resources/ResourceLocation
    //   2920: dup
    //   2921: ldc_w 'block.end_gateway.spawn'
    //   2924: invokespecial <init> : (Ljava/lang/String;)V
    //   2927: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2932: checkcast net/minecraft/sounds/SoundEvent
    //   2935: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2938: ldc_w 5.0
    //   2941: ldc_w 0.75
    //   2944: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2947: goto -> 2992
    //   2950: aload #28
    //   2952: dload #11
    //   2954: dload #13
    //   2956: dload #15
    //   2958: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2961: new net/minecraft/resources/ResourceLocation
    //   2964: dup
    //   2965: ldc_w 'block.end_gateway.spawn'
    //   2968: invokespecial <init> : (Ljava/lang/String;)V
    //   2971: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2976: checkcast net/minecraft/sounds/SoundEvent
    //   2979: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2982: ldc_w 5.0
    //   2985: ldc_w 0.75
    //   2988: iconst_0
    //   2989: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2992: aload #7
    //   2994: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2997: ldc 'cnt2'
    //   2999: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3002: ldc2_w 30.0
    //   3005: dcmpl
    //   3006: ifle -> 3025
    //   3009: aload #7
    //   3011: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3014: invokevirtual m_5776_ : ()Z
    //   3017: ifne -> 3025
    //   3020: aload #7
    //   3022: invokevirtual m_146870_ : ()V
    //   3025: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #34	-> 0
    //   #35	-> 5
    //   #36	-> 6
    //   #37	-> 9
    //   #38	-> 12
    //   #39	-> 15
    //   #40	-> 18
    //   #41	-> 21
    //   #42	-> 24
    //   #43	-> 27
    //   #44	-> 30
    //   #45	-> 33
    //   #46	-> 36
    //   #47	-> 39
    //   #48	-> 52
    //   #49	-> 90
    //   #50	-> 103
    //   #51	-> 140
    //   #52	-> 147
    //   #53	-> 182
    //   #54	-> 245
    //   #55	-> 280
    //   #56	-> 294
    //   #55	-> 354
    //   #59	-> 357
    //   #60	-> 372
    //   #61	-> 383
    //   #62	-> 394
    //   #63	-> 405
    //   #64	-> 408
    //   #65	-> 423
    //   #66	-> 432
    //   #67	-> 448
    //   #68	-> 472
    //   #69	-> 504
    //   #71	-> 507
    //   #72	-> 511
    //   #73	-> 546
    //   #74	-> 561
    //   #75	-> 603
    //   #74	-> 606
    //   #78	-> 609
    //   #79	-> 613
    //   #80	-> 623
    //   #81	-> 629
    //   #82	-> 639
    //   #83	-> 649
    //   #84	-> 659
    //   #85	-> 669
    //   #86	-> 684
    //   #87	-> 694
    //   #90	-> 704
    //   #91	-> 724
    //   #92	-> 744
    //   #97	-> 764
    //   #98	-> 773
    //   #99	-> 786
    //   #100	-> 799
    //   #101	-> 833
    //   #102	-> 838
    //   #106	-> 858
    //   #108	-> 861
    //   #109	-> 882
    //   #110	-> 914
    //   #111	-> 945
    //   #112	-> 953
    //   #114	-> 961
    //   #115	-> 965
    //   #116	-> 984
    //   #117	-> 1035
    //   #116	-> 1064
    //   #120	-> 1068
    //   #121	-> 1079
    //   #122	-> 1084
    //   #123	-> 1087
    //   #126	-> 1090
    //   #128	-> 1093
    //   #129	-> 1098
    //   #130	-> 1113
    //   #131	-> 1128
    //   #132	-> 1141
    //   #133	-> 1149
    //   #135	-> 1195
    //   #138	-> 1235
    //   #139	-> 1248
    //   #140	-> 1256
    //   #142	-> 1300
    //   #147	-> 1341
    //   #148	-> 1404
    //   #149	-> 1439
    //   #150	-> 1453
    //   #149	-> 1516
    //   #154	-> 1522
    //   #155	-> 1544
    //   #156	-> 1559
    //   #157	-> 1632
    //   #158	-> 1655
    //   #160	-> 1666
    //   #161	-> 1681
    //   #162	-> 1692
    //   #163	-> 1714
    //   #165	-> 1726
    //   #166	-> 1743
    //   #167	-> 1769
    //   #168	-> 1790
    //   #169	-> 1803
    //   #170	-> 1857
    //   #172	-> 1866
    //   #173	-> 1881
    //   #175	-> 1892
    //   #176	-> 1906
    //   #177	-> 1920
    //   #178	-> 1934
    //   #179	-> 1948
    //   #180	-> 1969
    //   #181	-> 2014
    //   #180	-> 2052
    //   #183	-> 2058
    //   #184	-> 2073
    //   #185	-> 2086
    //   #188	-> 2160
    //   #189	-> 2175
    //   #190	-> 2197
    //   #191	-> 2209
    //   #192	-> 2240
    //   #193	-> 2252
    //   #194	-> 2265
    //   #196	-> 2327
    //   #197	-> 2340
    //   #199	-> 2402
    //   #200	-> 2419
    //   #201	-> 2433
    //   #202	-> 2447
    //   #203	-> 2461
    //   #204	-> 2475
    //   #205	-> 2487
    //   #206	-> 2500
    //   #207	-> 2508
    //   #209	-> 2554
    //   #212	-> 2594
    //   #213	-> 2607
    //   #214	-> 2615
    //   #216	-> 2663
    //   #220	-> 2705
    //   #221	-> 2722
    //   #222	-> 2736
    //   #223	-> 2750
    //   #224	-> 2762
    //   #225	-> 2774
    //   #226	-> 2787
    //   #227	-> 2795
    //   #229	-> 2841
    //   #232	-> 2881
    //   #233	-> 2894
    //   #234	-> 2902
    //   #236	-> 2950
    //   #241	-> 2992
    //   #242	-> 3009
    //   #243	-> 3020
    //   #246	-> 3025
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   52	38	27	_level	Lnet/minecraft/server/level/ServerLevel;
    //   103	37	27	_level	Lnet/minecraft/server/level/ServerLevel;
    //   162	20	27	_datEntL4	Lnet/mcreator/jujutsucraft/entity/UzumakiEntity;
    //   197	40	28	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
    //   309	40	30	_livingEntity6	Lnet/minecraft/world/entity/LivingEntity;
    //   260	97	29	_livingEntity7	Lnet/minecraft/world/entity/LivingEntity;
    //   561	48	29	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   511	98	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   684	20	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   613	91	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   833	25	29	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   799	59	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   965	103	32	_ent	Lnet/minecraft/world/entity/Entity;
    //   945	145	31	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   882	211	28	_center	Lnet/minecraft/world/phys/Vec3;
    //   914	179	29	_entfound	Ljava/util/List;
    //   1113	15	28	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/UzumakiEntity;
    //   1141	94	28	_level	Lnet/minecraft/world/level/Level;
    //   1248	90	28	_level	Lnet/minecraft/world/level/Level;
    //   1356	40	28	_livingEntity45	Lnet/minecraft/world/entity/LivingEntity;
    //   1468	40	30	_livingEntity46	Lnet/minecraft/world/entity/LivingEntity;
    //   1419	103	29	_livingEntity47	Lnet/minecraft/world/entity/LivingEntity;
    //   1758	32	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2086	71	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2265	62	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2340	62	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2500	94	28	_level	Lnet/minecraft/world/level/Level;
    //   2607	98	28	_level	Lnet/minecraft/world/level/Level;
    //   2787	94	28	_level	Lnet/minecraft/world/level/Level;
    //   2894	98	28	_level	Lnet/minecraft/world/level/Level;
    //   1341	1684	27	_datEntL4	Lnet/mcreator/jujutsucraft/entity/UzumakiEntity;
    //   0	3026	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3026	1	x	D
    //   0	3026	3	y	D
    //   0	3026	5	z	D
    //   0	3026	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3017	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	3014	9	reChange	Z
    //   15	3011	10	logic_attack	Z
    //   18	3008	11	x_pos	D
    //   21	3005	13	y_pos	D
    //   24	3002	15	z_pos	D
    //   27	2999	17	NUM1	D
    //   30	2996	19	y_power	D
    //   33	2993	21	z_power	D
    //   36	2990	23	x_power	D
    //   39	2987	25	range	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   914	179	29	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIUzumakiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */