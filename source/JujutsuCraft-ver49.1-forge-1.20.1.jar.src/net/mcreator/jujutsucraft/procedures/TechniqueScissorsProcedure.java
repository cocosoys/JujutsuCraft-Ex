package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueScissorsProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aconst_null
    //   6: astore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: dconst_0
    //   10: dstore #4
    //   12: dconst_0
    //   13: dstore #6
    //   15: dconst_0
    //   16: dstore #8
    //   18: dconst_0
    //   19: dstore #10
    //   21: dconst_0
    //   22: dstore #12
    //   24: dconst_0
    //   25: dstore #14
    //   27: dconst_0
    //   28: dstore #16
    //   30: dconst_0
    //   31: dstore #18
    //   33: dconst_0
    //   34: dstore #20
    //   36: dconst_0
    //   37: dstore #22
    //   39: dconst_0
    //   40: dstore #24
    //   42: dconst_0
    //   43: dstore #26
    //   45: aload_1
    //   46: instanceof net/minecraft/world/entity/LivingEntity
    //   49: ifeq -> 96
    //   52: aload_1
    //   53: checkcast net/minecraft/world/entity/LivingEntity
    //   56: astore #28
    //   58: aload #28
    //   60: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   63: invokevirtual m_5776_ : ()Z
    //   66: ifne -> 96
    //   69: aload #28
    //   71: new net/minecraft/world/effect/MobEffectInstance
    //   74: dup
    //   75: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   78: invokevirtual get : ()Ljava/lang/Object;
    //   81: checkcast net/minecraft/world/effect/MobEffect
    //   84: bipush #60
    //   86: iconst_0
    //   87: iconst_0
    //   88: iconst_0
    //   89: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   92: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   95: pop
    //   96: aload_1
    //   97: instanceof net/minecraft/world/entity/LivingEntity
    //   100: ifeq -> 142
    //   103: aload_1
    //   104: checkcast net/minecraft/world/entity/LivingEntity
    //   107: astore #28
    //   109: aload #28
    //   111: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   114: invokevirtual m_5776_ : ()Z
    //   117: ifne -> 142
    //   120: aload #28
    //   122: new net/minecraft/world/effect/MobEffectInstance
    //   125: dup
    //   126: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   129: bipush #10
    //   131: bipush #19
    //   133: iconst_0
    //   134: iconst_0
    //   135: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   138: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   141: pop
    //   142: aload_1
    //   143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   146: ldc 'cnt1'
    //   148: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   151: dconst_0
    //   152: dcmpl
    //   153: ifne -> 758
    //   156: aload_1
    //   157: instanceof net/minecraft/world/entity/Mob
    //   160: ifeq -> 177
    //   163: aload_1
    //   164: checkcast net/minecraft/world/entity/Mob
    //   167: astore #28
    //   169: aload #28
    //   171: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   174: goto -> 178
    //   177: aconst_null
    //   178: instanceof net/minecraft/world/entity/LivingEntity
    //   181: ifeq -> 306
    //   184: aload_1
    //   185: instanceof net/minecraft/world/entity/Mob
    //   188: ifeq -> 205
    //   191: aload_1
    //   192: checkcast net/minecraft/world/entity/Mob
    //   195: astore #29
    //   197: aload #29
    //   199: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   202: goto -> 206
    //   205: aconst_null
    //   206: invokevirtual m_20185_ : ()D
    //   209: dstore #8
    //   211: aload_1
    //   212: instanceof net/minecraft/world/entity/Mob
    //   215: ifeq -> 232
    //   218: aload_1
    //   219: checkcast net/minecraft/world/entity/Mob
    //   222: astore #30
    //   224: aload #30
    //   226: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   229: goto -> 233
    //   232: aconst_null
    //   233: invokevirtual m_20186_ : ()D
    //   236: aload_1
    //   237: instanceof net/minecraft/world/entity/Mob
    //   240: ifeq -> 257
    //   243: aload_1
    //   244: checkcast net/minecraft/world/entity/Mob
    //   247: astore #29
    //   249: aload #29
    //   251: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   254: goto -> 258
    //   257: aconst_null
    //   258: invokevirtual m_20206_ : ()F
    //   261: f2d
    //   262: ldc2_w 0.7
    //   265: dmul
    //   266: dadd
    //   267: dstore #22
    //   269: aload_1
    //   270: instanceof net/minecraft/world/entity/Mob
    //   273: ifeq -> 290
    //   276: aload_1
    //   277: checkcast net/minecraft/world/entity/Mob
    //   280: astore #29
    //   282: aload #29
    //   284: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   287: goto -> 291
    //   290: aconst_null
    //   291: invokevirtual m_20189_ : ()D
    //   294: dstore #10
    //   296: dload #8
    //   298: dload #22
    //   300: dload #10
    //   302: aload_1
    //   303: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   306: aload_1
    //   307: invokevirtual m_146908_ : ()F
    //   310: f2d
    //   311: dstore #12
    //   313: aload_1
    //   314: invokevirtual m_146909_ : ()F
    //   317: f2d
    //   318: dstore #24
    //   320: aload_1
    //   321: astore #28
    //   323: aload #28
    //   325: aload_1
    //   326: invokevirtual m_146908_ : ()F
    //   329: invokevirtual m_146922_ : (F)V
    //   332: aload #28
    //   334: fconst_0
    //   335: invokevirtual m_146926_ : (F)V
    //   338: aload #28
    //   340: aload #28
    //   342: invokevirtual m_146908_ : ()F
    //   345: invokevirtual m_5618_ : (F)V
    //   348: aload #28
    //   350: aload #28
    //   352: invokevirtual m_146908_ : ()F
    //   355: invokevirtual m_5616_ : (F)V
    //   358: aload #28
    //   360: aload #28
    //   362: invokevirtual m_146908_ : ()F
    //   365: putfield f_19859_ : F
    //   368: aload #28
    //   370: aload #28
    //   372: invokevirtual m_146909_ : ()F
    //   375: putfield f_19860_ : F
    //   378: aload #28
    //   380: instanceof net/minecraft/world/entity/LivingEntity
    //   383: ifeq -> 413
    //   386: aload #28
    //   388: checkcast net/minecraft/world/entity/LivingEntity
    //   391: astore #29
    //   393: aload #29
    //   395: aload #29
    //   397: invokevirtual m_146908_ : ()F
    //   400: putfield f_20884_ : F
    //   403: aload #29
    //   405: aload #29
    //   407: invokevirtual m_146908_ : ()F
    //   410: putfield f_20886_ : F
    //   413: aload_1
    //   414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   417: ldc 'yaw'
    //   419: aload_1
    //   420: invokevirtual m_146908_ : ()F
    //   423: ldc 90.0
    //   425: fadd
    //   426: f2d
    //   427: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   430: aload_1
    //   431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   434: ldc 'pitch'
    //   436: aload_1
    //   437: invokevirtual m_146909_ : ()F
    //   440: f2d
    //   441: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   444: aload_1
    //   445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   448: ldc 'x_pos'
    //   450: aload_1
    //   451: invokevirtual m_20185_ : ()D
    //   454: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   457: aload_1
    //   458: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   461: ldc 'y_pos'
    //   463: aload_1
    //   464: invokevirtual m_20186_ : ()D
    //   467: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   470: aload_1
    //   471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   474: ldc 'z_pos'
    //   476: aload_1
    //   477: invokevirtual m_20189_ : ()D
    //   480: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   483: aload_1
    //   484: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   487: ldc 'x_power'
    //   489: aload_1
    //   490: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   493: getfield f_82479_ : D
    //   496: ldc2_w 2.0
    //   499: dmul
    //   500: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   503: aload_1
    //   504: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   507: ldc 'y_power'
    //   509: aload_1
    //   510: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   513: getfield f_82480_ : D
    //   516: ldc2_w 2.0
    //   519: dmul
    //   520: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   523: aload_1
    //   524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   527: ldc 'z_power'
    //   529: aload_1
    //   530: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   533: getfield f_82481_ : D
    //   536: ldc2_w 2.0
    //   539: dmul
    //   540: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   543: aload_1
    //   544: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   547: ldc 'cnt6'
    //   549: ldc2_w 2.5
    //   552: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   555: aload_1
    //   556: astore #28
    //   558: aload #28
    //   560: dload #12
    //   562: d2f
    //   563: invokevirtual m_146922_ : (F)V
    //   566: aload #28
    //   568: dload #24
    //   570: d2f
    //   571: invokevirtual m_146926_ : (F)V
    //   574: aload #28
    //   576: aload #28
    //   578: invokevirtual m_146908_ : ()F
    //   581: invokevirtual m_5618_ : (F)V
    //   584: aload #28
    //   586: aload #28
    //   588: invokevirtual m_146908_ : ()F
    //   591: invokevirtual m_5616_ : (F)V
    //   594: aload #28
    //   596: aload #28
    //   598: invokevirtual m_146908_ : ()F
    //   601: putfield f_19859_ : F
    //   604: aload #28
    //   606: aload #28
    //   608: invokevirtual m_146909_ : ()F
    //   611: putfield f_19860_ : F
    //   614: aload #28
    //   616: instanceof net/minecraft/world/entity/LivingEntity
    //   619: ifeq -> 649
    //   622: aload #28
    //   624: checkcast net/minecraft/world/entity/LivingEntity
    //   627: astore #29
    //   629: aload #29
    //   631: aload #29
    //   633: invokevirtual m_146908_ : ()F
    //   636: putfield f_20884_ : F
    //   639: aload #29
    //   641: aload #29
    //   643: invokevirtual m_146908_ : ()F
    //   646: putfield f_20886_ : F
    //   649: aload_1
    //   650: instanceof net/minecraft/world/entity/LivingEntity
    //   653: ifeq -> 702
    //   656: aload_1
    //   657: checkcast net/minecraft/world/entity/LivingEntity
    //   660: astore #28
    //   662: aload #28
    //   664: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   667: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   670: invokevirtual get : ()Ljava/lang/Object;
    //   673: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   676: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   679: ifeq -> 702
    //   682: aload #28
    //   684: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   687: invokevirtual get : ()Ljava/lang/Object;
    //   690: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   693: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   696: ldc2_w -16.0
    //   699: invokevirtual m_22100_ : (D)V
    //   702: aload_1
    //   703: instanceof net/minecraft/world/entity/LivingEntity
    //   706: ifeq -> 753
    //   709: aload_1
    //   710: checkcast net/minecraft/world/entity/LivingEntity
    //   713: astore #28
    //   715: aload #28
    //   717: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   720: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   723: invokevirtual get : ()Ljava/lang/Object;
    //   726: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   729: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   732: ifeq -> 753
    //   735: aload #28
    //   737: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   740: invokevirtual get : ()Ljava/lang/Object;
    //   743: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   746: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   749: dconst_0
    //   750: invokevirtual m_22100_ : (D)V
    //   753: aload_0
    //   754: aload_1
    //   755: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   758: bipush #40
    //   760: aload_1
    //   761: instanceof net/minecraft/world/entity/LivingEntity
    //   764: ifeq -> 798
    //   767: aload_1
    //   768: checkcast net/minecraft/world/entity/LivingEntity
    //   771: astore #28
    //   773: aload #28
    //   775: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   778: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   781: ifeq -> 798
    //   784: aload #28
    //   786: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   789: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   792: invokevirtual m_19564_ : ()I
    //   795: goto -> 799
    //   798: iconst_0
    //   799: iconst_4
    //   800: imul
    //   801: iadd
    //   802: i2d
    //   803: dstore #4
    //   805: iconst_0
    //   806: istore #28
    //   808: iload #28
    //   810: iconst_3
    //   811: if_icmpge -> 2324
    //   814: aload_1
    //   815: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   818: ldc 'cnt1'
    //   820: aload_1
    //   821: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   824: ldc 'cnt1'
    //   826: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   829: dconst_1
    //   830: dadd
    //   831: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   834: aload_1
    //   835: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   838: ldc 'cnt1'
    //   840: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   843: dconst_1
    //   844: dmul
    //   845: dstore #14
    //   847: aload_1
    //   848: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   851: ldc 'yaw'
    //   853: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   856: ldc2_w 45.0
    //   859: dsub
    //   860: invokestatic toRadians : (D)D
    //   863: dstore #18
    //   865: iconst_0
    //   866: istore #29
    //   868: iload #29
    //   870: bipush #18
    //   872: if_icmpge -> 1194
    //   875: aload_1
    //   876: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   879: ldc 'x_pos'
    //   881: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   884: dload #18
    //   886: invokestatic cos : (D)D
    //   889: dload #14
    //   891: dmul
    //   892: dadd
    //   893: dstore #8
    //   895: aload_1
    //   896: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   899: ldc 'z_pos'
    //   901: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   904: dload #18
    //   906: invokestatic sin : (D)D
    //   909: dload #14
    //   911: dmul
    //   912: dadd
    //   913: dstore #10
    //   915: dload #18
    //   917: invokestatic random : ()D
    //   920: ldc2_w 10.0
    //   923: dmul
    //   924: invokestatic toRadians : (D)D
    //   927: dadd
    //   928: dstore #18
    //   930: iconst_0
    //   931: istore_3
    //   932: iload_3
    //   933: ifne -> 1001
    //   936: aload_1
    //   937: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   940: ldc 'y_pos'
    //   942: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   945: dstore #22
    //   947: iconst_0
    //   948: istore #30
    //   950: iload #30
    //   952: dload #14
    //   954: d2i
    //   955: if_icmpge -> 1001
    //   958: aload_0
    //   959: dload #8
    //   961: dload #22
    //   963: dload #10
    //   965: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   968: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   973: invokevirtual m_60815_ : ()Z
    //   976: ifeq -> 990
    //   979: dload #22
    //   981: ldc2_w 0.5
    //   984: dadd
    //   985: dstore #22
    //   987: goto -> 995
    //   990: iconst_1
    //   991: istore_3
    //   992: goto -> 1001
    //   995: iinc #30, 1
    //   998: goto -> 950
    //   1001: iload_3
    //   1002: ifne -> 1070
    //   1005: aload_1
    //   1006: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1009: ldc 'y_pos'
    //   1011: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1014: dstore #22
    //   1016: iconst_0
    //   1017: istore #30
    //   1019: iload #30
    //   1021: dload #14
    //   1023: d2i
    //   1024: if_icmpge -> 1070
    //   1027: aload_0
    //   1028: dload #8
    //   1030: dload #22
    //   1032: dload #10
    //   1034: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1037: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1042: invokevirtual m_60815_ : ()Z
    //   1045: ifeq -> 1059
    //   1048: dload #22
    //   1050: ldc2_w 0.5
    //   1053: dsub
    //   1054: dstore #22
    //   1056: goto -> 1064
    //   1059: iconst_1
    //   1060: istore_3
    //   1061: goto -> 1070
    //   1064: iinc #30, 1
    //   1067: goto -> 1019
    //   1070: iload_3
    //   1071: ifeq -> 1188
    //   1074: aload_0
    //   1075: instanceof net/minecraft/server/level/ServerLevel
    //   1078: ifeq -> 1149
    //   1081: aload_0
    //   1082: checkcast net/minecraft/server/level/ServerLevel
    //   1085: astore #30
    //   1087: aload #30
    //   1089: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1092: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1095: new net/minecraft/commands/CommandSourceStack
    //   1098: dup
    //   1099: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1102: new net/minecraft/world/phys/Vec3
    //   1105: dup
    //   1106: dload #8
    //   1108: dload #22
    //   1110: dload #10
    //   1112: invokespecial <init> : (DDD)V
    //   1115: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   1118: aload #30
    //   1120: iconst_4
    //   1121: ldc_w ''
    //   1124: ldc_w ''
    //   1127: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1130: aload #30
    //   1132: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1135: aconst_null
    //   1136: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1139: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   1142: ldc_w 'particle dust 0.749 0.984 1.000 1 ~ ~ ~ 0 0 0 1 1 force'
    //   1145: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1148: pop
    //   1149: aload_0
    //   1150: instanceof net/minecraft/server/level/ServerLevel
    //   1153: ifeq -> 1188
    //   1156: aload_0
    //   1157: checkcast net/minecraft/server/level/ServerLevel
    //   1160: astore #30
    //   1162: aload #30
    //   1164: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1167: dload #8
    //   1169: dload #22
    //   1171: dload #10
    //   1173: iconst_1
    //   1174: ldc2_w 0.05
    //   1177: ldc2_w 0.05
    //   1180: ldc2_w 0.05
    //   1183: dconst_0
    //   1184: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1187: pop
    //   1188: iinc #29, 1
    //   1191: goto -> 868
    //   1194: aload_1
    //   1195: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1198: ldc 'yaw'
    //   1200: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1203: invokestatic toRadians : (D)D
    //   1206: dstore #18
    //   1208: aload_1
    //   1209: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1212: ldc 'x_pos'
    //   1214: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1217: dload #18
    //   1219: invokestatic cos : (D)D
    //   1222: dload #14
    //   1224: dmul
    //   1225: dadd
    //   1226: dstore #8
    //   1228: aload_1
    //   1229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1232: ldc 'y_pos'
    //   1234: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1237: dstore #22
    //   1239: aload_1
    //   1240: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1243: ldc 'z_pos'
    //   1245: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1248: dload #18
    //   1250: invokestatic sin : (D)D
    //   1253: dload #14
    //   1255: dmul
    //   1256: dadd
    //   1257: dstore #10
    //   1259: aload_1
    //   1260: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1263: ldc_w 'Range'
    //   1266: dload #14
    //   1268: ldc2_w 2.0
    //   1271: dmul
    //   1272: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1275: aload_1
    //   1276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1279: ldc_w 'onlyLiving'
    //   1282: iconst_1
    //   1283: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1286: aconst_null
    //   1287: astore_2
    //   1288: new net/minecraft/world/phys/Vec3
    //   1291: dup
    //   1292: dload #8
    //   1294: dload #22
    //   1296: dload #10
    //   1298: invokespecial <init> : (DDD)V
    //   1301: astore #29
    //   1303: aload_0
    //   1304: ldc net/minecraft/world/entity/Entity
    //   1306: new net/minecraft/world/phys/AABB
    //   1309: dup
    //   1310: aload #29
    //   1312: aload #29
    //   1314: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1317: aload_1
    //   1318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1321: ldc_w 'Range'
    //   1324: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1327: ldc2_w 2.0
    //   1330: ddiv
    //   1331: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1334: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1339: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1344: astore #30
    //   1346: aload #30
    //   1348: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1353: astore #31
    //   1355: aload #31
    //   1357: invokeinterface hasNext : ()Z
    //   1362: ifeq -> 1593
    //   1365: aload #31
    //   1367: invokeinterface next : ()Ljava/lang/Object;
    //   1372: checkcast net/minecraft/world/entity/Entity
    //   1375: astore #32
    //   1377: aload_1
    //   1378: aload #32
    //   1380: if_acmpeq -> 1590
    //   1383: aload #32
    //   1385: instanceof net/minecraft/world/entity/LivingEntity
    //   1388: ifeq -> 1590
    //   1391: aload #32
    //   1393: invokevirtual m_6084_ : ()Z
    //   1396: ifeq -> 1590
    //   1399: aload #32
    //   1401: instanceof net/minecraft/world/entity/LivingEntity
    //   1404: ifeq -> 1431
    //   1407: aload #32
    //   1409: checkcast net/minecraft/world/entity/LivingEntity
    //   1412: astore #33
    //   1414: aload #33
    //   1416: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   1419: invokevirtual get : ()Ljava/lang/Object;
    //   1422: checkcast net/minecraft/world/effect/MobEffect
    //   1425: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1428: ifne -> 1590
    //   1431: aload #32
    //   1433: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1436: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1439: new net/minecraft/resources/ResourceLocation
    //   1442: dup
    //   1443: ldc_w 'forge:ranged_ammo'
    //   1446: invokespecial <init> : (Ljava/lang/String;)V
    //   1449: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1452: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1455: ifne -> 1590
    //   1458: aload #32
    //   1460: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1463: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1466: new net/minecraft/resources/ResourceLocation
    //   1469: dup
    //   1470: ldc_w 'forge:not_living'
    //   1473: invokespecial <init> : (Ljava/lang/String;)V
    //   1476: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1479: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1482: ifne -> 1590
    //   1485: aload_0
    //   1486: aload_1
    //   1487: aload #32
    //   1489: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1492: ifeq -> 1590
    //   1495: aload #32
    //   1497: instanceof net/minecraft/world/entity/LivingEntity
    //   1500: ifeq -> 1535
    //   1503: aload #32
    //   1505: checkcast net/minecraft/world/entity/LivingEntity
    //   1508: astore #34
    //   1510: aload #34
    //   1512: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1515: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1518: ifeq -> 1535
    //   1521: aload #34
    //   1523: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1526: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1529: invokevirtual m_19564_ : ()I
    //   1532: goto -> 1536
    //   1535: iconst_0
    //   1536: i2d
    //   1537: dload #26
    //   1539: dcmpl
    //   1540: iflt -> 1546
    //   1543: aload #32
    //   1545: astore_2
    //   1546: aload #32
    //   1548: instanceof net/minecraft/world/entity/LivingEntity
    //   1551: ifeq -> 1587
    //   1554: aload #32
    //   1556: checkcast net/minecraft/world/entity/LivingEntity
    //   1559: astore #34
    //   1561: aload #34
    //   1563: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1566: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1569: ifeq -> 1587
    //   1572: aload #34
    //   1574: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1577: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1580: invokevirtual m_19564_ : ()I
    //   1583: i2d
    //   1584: goto -> 1588
    //   1587: dconst_0
    //   1588: dstore #26
    //   1590: goto -> 1355
    //   1593: aload_2
    //   1594: instanceof net/minecraft/world/entity/LivingEntity
    //   1597: ifeq -> 2307
    //   1600: aload_2
    //   1601: instanceof net/minecraft/world/entity/LivingEntity
    //   1604: ifeq -> 1646
    //   1607: aload_2
    //   1608: checkcast net/minecraft/world/entity/LivingEntity
    //   1611: astore #29
    //   1613: aload #29
    //   1615: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1618: invokevirtual m_5776_ : ()Z
    //   1621: ifne -> 1646
    //   1624: aload #29
    //   1626: new net/minecraft/world/effect/MobEffectInstance
    //   1629: dup
    //   1630: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1633: bipush #50
    //   1635: bipush #19
    //   1637: iconst_0
    //   1638: iconst_0
    //   1639: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1642: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1645: pop
    //   1646: aload_2
    //   1647: instanceof net/minecraft/world/entity/LivingEntity
    //   1650: ifeq -> 1697
    //   1653: aload_2
    //   1654: checkcast net/minecraft/world/entity/LivingEntity
    //   1657: astore #29
    //   1659: aload #29
    //   1661: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1664: invokevirtual m_5776_ : ()Z
    //   1667: ifne -> 1697
    //   1670: aload #29
    //   1672: new net/minecraft/world/effect/MobEffectInstance
    //   1675: dup
    //   1676: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   1679: invokevirtual get : ()Ljava/lang/Object;
    //   1682: checkcast net/minecraft/world/effect/MobEffect
    //   1685: bipush #50
    //   1687: iconst_0
    //   1688: iconst_0
    //   1689: iconst_0
    //   1690: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1693: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1696: pop
    //   1697: aload_2
    //   1698: new net/minecraft/world/phys/Vec3
    //   1701: dup
    //   1702: dconst_0
    //   1703: dconst_0
    //   1704: dconst_0
    //   1705: invokespecial <init> : (DDD)V
    //   1708: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1711: aload_0
    //   1712: instanceof net/minecraft/world/level/Level
    //   1715: ifeq -> 1822
    //   1718: aload_0
    //   1719: checkcast net/minecraft/world/level/Level
    //   1722: astore #29
    //   1724: aload #29
    //   1726: invokevirtual m_5776_ : ()Z
    //   1729: ifne -> 1780
    //   1732: aload #29
    //   1734: aconst_null
    //   1735: dload #8
    //   1737: dload #22
    //   1739: dload #10
    //   1741: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1744: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1747: new net/minecraft/resources/ResourceLocation
    //   1750: dup
    //   1751: ldc_w 'jujutsucraft:tinnitus'
    //   1754: invokespecial <init> : (Ljava/lang/String;)V
    //   1757: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1762: checkcast net/minecraft/sounds/SoundEvent
    //   1765: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1768: ldc_w 0.25
    //   1771: ldc_w 1.5
    //   1774: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1777: goto -> 1822
    //   1780: aload #29
    //   1782: dload #8
    //   1784: dload #22
    //   1786: dload #10
    //   1788: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1791: new net/minecraft/resources/ResourceLocation
    //   1794: dup
    //   1795: ldc_w 'jujutsucraft:tinnitus'
    //   1798: invokespecial <init> : (Ljava/lang/String;)V
    //   1801: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1806: checkcast net/minecraft/sounds/SoundEvent
    //   1809: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1812: ldc_w 0.25
    //   1815: ldc_w 1.5
    //   1818: iconst_0
    //   1819: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1822: iconst_0
    //   1823: istore #29
    //   1825: iload #29
    //   1827: bipush #10
    //   1829: fconst_2
    //   1830: aload_2
    //   1831: invokevirtual m_20205_ : ()F
    //   1834: aload_2
    //   1835: invokevirtual m_20206_ : ()F
    //   1838: fadd
    //   1839: fmul
    //   1840: invokestatic round : (F)I
    //   1843: invokestatic min : (II)I
    //   1846: if_icmpge -> 2307
    //   1849: invokestatic random : ()D
    //   1852: ldc2_w 720.0
    //   1855: dmul
    //   1856: invokestatic toRadians : (D)D
    //   1859: dstore #18
    //   1861: dload #18
    //   1863: invokestatic sin : (D)D
    //   1866: aload_2
    //   1867: invokevirtual m_20205_ : ()F
    //   1870: fconst_1
    //   1871: fmul
    //   1872: f2d
    //   1873: ldc2_w 0.5
    //   1876: dadd
    //   1877: dmul
    //   1878: dstore #6
    //   1880: aload_2
    //   1881: invokevirtual m_20206_ : ()F
    //   1884: fconst_2
    //   1885: fadd
    //   1886: f2d
    //   1887: invokestatic random : ()D
    //   1890: dmul
    //   1891: dconst_1
    //   1892: dsub
    //   1893: dstore #20
    //   1895: dload #18
    //   1897: invokestatic cos : (D)D
    //   1900: aload_2
    //   1901: invokevirtual m_20205_ : ()F
    //   1904: fconst_1
    //   1905: fmul
    //   1906: f2d
    //   1907: ldc2_w 0.5
    //   1910: dadd
    //   1911: dmul
    //   1912: dstore #16
    //   1914: aload_2
    //   1915: invokevirtual m_20185_ : ()D
    //   1918: dload #6
    //   1920: dadd
    //   1921: dstore #8
    //   1923: aload_2
    //   1924: invokevirtual m_20186_ : ()D
    //   1927: dload #20
    //   1929: dadd
    //   1930: dstore #22
    //   1932: aload_2
    //   1933: invokevirtual m_20189_ : ()D
    //   1936: dload #16
    //   1938: dadd
    //   1939: dstore #10
    //   1941: aload_0
    //   1942: instanceof net/minecraft/server/level/ServerLevel
    //   1945: ifeq -> 2301
    //   1948: aload_0
    //   1949: checkcast net/minecraft/server/level/ServerLevel
    //   1952: astore #30
    //   1954: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_SCISSORS : Lnet/minecraftforge/registries/RegistryObject;
    //   1957: invokevirtual get : ()Ljava/lang/Object;
    //   1960: checkcast net/minecraft/world/entity/EntityType
    //   1963: aload #30
    //   1965: aconst_null
    //   1966: aconst_null
    //   1967: dload #8
    //   1969: dload #22
    //   1971: dload #10
    //   1973: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1976: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1979: iconst_0
    //   1980: iconst_0
    //   1981: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1984: astore #31
    //   1986: aload #31
    //   1988: ifnull -> 2301
    //   1991: aload #31
    //   1993: aload_0
    //   1994: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1999: invokeinterface m_188501_ : ()F
    //   2004: ldc_w 360.0
    //   2007: fmul
    //   2008: invokevirtual m_146922_ : (F)V
    //   2011: aload_1
    //   2012: aload #31
    //   2014: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2017: aload #31
    //   2019: astore #32
    //   2021: aload #32
    //   2023: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2026: invokevirtual m_5776_ : ()Z
    //   2029: ifne -> 2124
    //   2032: aload #32
    //   2034: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2037: ifnull -> 2124
    //   2040: aload #32
    //   2042: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2045: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2048: new net/minecraft/commands/CommandSourceStack
    //   2051: dup
    //   2052: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2055: aload #32
    //   2057: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2060: aload #32
    //   2062: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2065: aload #32
    //   2067: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2070: instanceof net/minecraft/server/level/ServerLevel
    //   2073: ifeq -> 2087
    //   2076: aload #32
    //   2078: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2081: checkcast net/minecraft/server/level/ServerLevel
    //   2084: goto -> 2088
    //   2087: aconst_null
    //   2088: iconst_4
    //   2089: aload #32
    //   2091: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2094: invokeinterface getString : ()Ljava/lang/String;
    //   2099: aload #32
    //   2101: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2104: aload #32
    //   2106: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2109: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2112: aload #32
    //   2114: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2117: ldc_w 'data merge entity @s {NoGravity:1b,NoAI:1b}'
    //   2120: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2123: pop
    //   2124: aload #31
    //   2126: instanceof net/minecraft/world/entity/LivingEntity
    //   2129: ifeq -> 2166
    //   2132: aload #31
    //   2134: checkcast net/minecraft/world/entity/LivingEntity
    //   2137: astore #32
    //   2139: aload #32
    //   2141: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2144: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2147: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2150: ifeq -> 2166
    //   2153: aload #32
    //   2155: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2158: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2161: dload #4
    //   2163: invokevirtual m_22100_ : (D)V
    //   2166: aload #31
    //   2168: instanceof net/minecraft/world/entity/LivingEntity
    //   2171: ifeq -> 2189
    //   2174: aload #31
    //   2176: checkcast net/minecraft/world/entity/LivingEntity
    //   2179: astore #32
    //   2181: aload #32
    //   2183: dload #4
    //   2185: d2f
    //   2186: invokevirtual m_21153_ : (F)V
    //   2189: aload #31
    //   2191: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   2194: new net/minecraft/world/phys/Vec3
    //   2197: dup
    //   2198: aload_2
    //   2199: invokevirtual m_20185_ : ()D
    //   2202: aload_2
    //   2203: invokevirtual m_20186_ : ()D
    //   2206: aload_2
    //   2207: invokevirtual m_20206_ : ()F
    //   2210: f2d
    //   2211: ldc2_w 0.5
    //   2214: dmul
    //   2215: dadd
    //   2216: aload_2
    //   2217: invokevirtual m_20206_ : ()F
    //   2220: f2d
    //   2221: invokestatic random : ()D
    //   2224: ldc2_w 0.5
    //   2227: dsub
    //   2228: dmul
    //   2229: dconst_1
    //   2230: dmul
    //   2231: dadd
    //   2232: aload_2
    //   2233: invokevirtual m_20189_ : ()D
    //   2236: invokespecial <init> : (DDD)V
    //   2239: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   2242: aload #31
    //   2244: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2247: ldc 'x_pos'
    //   2249: dload #6
    //   2251: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2254: aload #31
    //   2256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2259: ldc 'y_pos'
    //   2261: dload #20
    //   2263: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2266: aload #31
    //   2268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2271: ldc 'z_pos'
    //   2273: dload #16
    //   2275: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2278: aload #31
    //   2280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2283: ldc_w 'TARGET'
    //   2286: aload_2
    //   2287: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   2290: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2293: aload #30
    //   2295: aload #31
    //   2297: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2300: pop
    //   2301: iinc #29, 1
    //   2304: goto -> 1825
    //   2307: aload_1
    //   2308: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2311: ldc_w 'onlyLiving'
    //   2314: iconst_0
    //   2315: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2318: iinc #28, 1
    //   2321: goto -> 808
    //   2324: aload_1
    //   2325: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2328: ldc 'cnt1'
    //   2330: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2333: ldc2_w 22.0
    //   2336: dcmpl
    //   2337: ifle -> 2351
    //   2340: aload_1
    //   2341: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2344: ldc_w 'skill'
    //   2347: dconst_0
    //   2348: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2351: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #37	-> 0
    //   #38	-> 4
    //   #39	-> 5
    //   #40	-> 7
    //   #41	-> 9
    //   #42	-> 12
    //   #43	-> 15
    //   #44	-> 18
    //   #45	-> 21
    //   #46	-> 24
    //   #47	-> 27
    //   #48	-> 30
    //   #49	-> 33
    //   #50	-> 36
    //   #51	-> 39
    //   #52	-> 42
    //   #53	-> 45
    //   #54	-> 69
    //   #55	-> 96
    //   #56	-> 120
    //   #57	-> 142
    //   #58	-> 156
    //   #59	-> 184
    //   #60	-> 211
    //   #61	-> 269
    //   #62	-> 296
    //   #64	-> 306
    //   #65	-> 313
    //   #67	-> 320
    //   #68	-> 323
    //   #69	-> 332
    //   #70	-> 338
    //   #71	-> 348
    //   #72	-> 358
    //   #73	-> 368
    //   #74	-> 378
    //   #75	-> 393
    //   #76	-> 403
    //   #79	-> 413
    //   #80	-> 430
    //   #81	-> 444
    //   #82	-> 457
    //   #83	-> 470
    //   #84	-> 483
    //   #85	-> 503
    //   #86	-> 523
    //   #87	-> 543
    //   #89	-> 555
    //   #90	-> 558
    //   #91	-> 566
    //   #92	-> 574
    //   #93	-> 584
    //   #94	-> 594
    //   #95	-> 604
    //   #96	-> 614
    //   #97	-> 629
    //   #98	-> 639
    //   #101	-> 649
    //   #102	-> 682
    //   #103	-> 702
    //   #104	-> 735
    //   #105	-> 753
    //   #107	-> 758
    //   #108	-> 805
    //   #109	-> 814
    //   #110	-> 834
    //   #111	-> 847
    //   #112	-> 865
    //   #113	-> 875
    //   #114	-> 895
    //   #115	-> 915
    //   #116	-> 930
    //   #117	-> 932
    //   #118	-> 936
    //   #119	-> 947
    //   #120	-> 958
    //   #121	-> 979
    //   #123	-> 990
    //   #124	-> 992
    //   #119	-> 995
    //   #128	-> 1001
    //   #129	-> 1005
    //   #130	-> 1016
    //   #131	-> 1027
    //   #132	-> 1048
    //   #134	-> 1059
    //   #135	-> 1061
    //   #130	-> 1064
    //   #139	-> 1070
    //   #140	-> 1074
    //   #141	-> 1087
    //   #142	-> 1127
    //   #141	-> 1145
    //   #144	-> 1149
    //   #145	-> 1162
    //   #112	-> 1188
    //   #148	-> 1194
    //   #149	-> 1208
    //   #150	-> 1228
    //   #151	-> 1239
    //   #152	-> 1259
    //   #153	-> 1275
    //   #154	-> 1286
    //   #156	-> 1288
    //   #157	-> 1303
    //   #158	-> 1346
    //   #159	-> 1377
    //   #160	-> 1383
    //   #161	-> 1399
    //   #162	-> 1431
    //   #163	-> 1460
    //   #164	-> 1485
    //   #165	-> 1495
    //   #166	-> 1543
    //   #168	-> 1546
    //   #174	-> 1590
    //   #176	-> 1593
    //   #177	-> 1600
    //   #178	-> 1624
    //   #179	-> 1646
    //   #180	-> 1670
    //   #181	-> 1697
    //   #182	-> 1711
    //   #183	-> 1724
    //   #184	-> 1732
    //   #186	-> 1780
    //   #189	-> 1822
    //   #190	-> 1849
    //   #191	-> 1861
    //   #192	-> 1880
    //   #193	-> 1895
    //   #194	-> 1914
    //   #195	-> 1923
    //   #196	-> 1932
    //   #197	-> 1941
    //   #198	-> 1954
    //   #199	-> 1986
    //   #200	-> 1991
    //   #201	-> 2011
    //   #203	-> 2017
    //   #204	-> 2021
    //   #205	-> 2040
    //   #206	-> 2091
    //   #205	-> 2120
    //   #209	-> 2124
    //   #210	-> 2153
    //   #211	-> 2166
    //   #212	-> 2181
    //   #213	-> 2189
    //   #214	-> 2242
    //   #215	-> 2254
    //   #216	-> 2266
    //   #217	-> 2278
    //   #218	-> 2293
    //   #189	-> 2301
    //   #223	-> 2307
    //   #108	-> 2318
    //   #225	-> 2324
    //   #226	-> 2340
    //   #228	-> 2351
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   58	38	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   109	33	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   169	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   197	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   224	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   249	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   282	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   393	20	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   323	90	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   629	20	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   558	91	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   662	40	28	_livingEntity35	Lnet/minecraft/world/entity/LivingEntity;
    //   715	38	28	_livingEntity36	Lnet/minecraft/world/entity/LivingEntity;
    //   773	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   950	51	30	index2	I
    //   1019	51	30	index3	I
    //   1087	62	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1162	26	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   868	326	29	index1	I
    //   1414	17	33	_livEnt60	Lnet/minecraft/world/entity/LivingEntity;
    //   1510	25	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1561	26	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1377	213	32	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1303	290	29	_center	Lnet/minecraft/world/phys/Vec3;
    //   1346	247	30	_entfound	Ljava/util/List;
    //   1613	33	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1659	38	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1724	98	29	_level	Lnet/minecraft/world/level/Level;
    //   2021	103	32	_ent	Lnet/minecraft/world/entity/Entity;
    //   2139	27	32	_livingEntity83	Lnet/minecraft/world/entity/LivingEntity;
    //   2181	8	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1986	315	31	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1954	347	30	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1825	482	29	index4	I
    //   808	1516	28	index0	I
    //   0	2352	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2352	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2345	2	entity_a	Lnet/minecraft/world/entity/Entity;
    //   9	2343	3	success	Z
    //   12	2340	4	HP	D
    //   15	2337	6	x_fix	D
    //   18	2334	8	x_pos	D
    //   21	2331	10	z_pos	D
    //   24	2328	12	yaw	D
    //   27	2325	14	dis	D
    //   30	2322	16	z_fix	D
    //   33	2319	18	num1	D
    //   36	2316	20	y_fix	D
    //   39	2313	22	y_pos	D
    //   42	2310	24	pitch	D
    //   45	2307	26	MAX_ST	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1346	247	30	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueScissorsProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */