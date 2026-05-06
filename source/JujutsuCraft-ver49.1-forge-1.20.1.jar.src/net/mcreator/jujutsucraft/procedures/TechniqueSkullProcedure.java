package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueSkullProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: dconst_0
    //   19: dstore #16
    //   21: dconst_0
    //   22: dstore #18
    //   24: aload #7
    //   26: fconst_0
    //   27: putfield f_19789_ : F
    //   30: aload #7
    //   32: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   35: ldc 'cnt1'
    //   37: aload #7
    //   39: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   42: ldc 'cnt1'
    //   44: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   47: dconst_1
    //   48: dadd
    //   49: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   52: aload #7
    //   54: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   57: ldc 'cnt2'
    //   59: aload #7
    //   61: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   64: ldc 'cnt2'
    //   66: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   69: dconst_1
    //   70: dadd
    //   71: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   74: aload #7
    //   76: instanceof net/minecraft/world/entity/Mob
    //   79: ifeq -> 97
    //   82: aload #7
    //   84: checkcast net/minecraft/world/entity/Mob
    //   87: astore #20
    //   89: aload #20
    //   91: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   94: goto -> 98
    //   97: aconst_null
    //   98: instanceof net/minecraft/world/entity/LivingEntity
    //   101: ifeq -> 223
    //   104: aload #7
    //   106: instanceof net/minecraft/world/entity/Mob
    //   109: ifeq -> 127
    //   112: aload #7
    //   114: checkcast net/minecraft/world/entity/Mob
    //   117: astore #21
    //   119: aload #21
    //   121: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   124: goto -> 128
    //   127: aconst_null
    //   128: invokevirtual m_20185_ : ()D
    //   131: aload #7
    //   133: instanceof net/minecraft/world/entity/Mob
    //   136: ifeq -> 154
    //   139: aload #7
    //   141: checkcast net/minecraft/world/entity/Mob
    //   144: astore #22
    //   146: aload #22
    //   148: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   151: goto -> 155
    //   154: aconst_null
    //   155: invokevirtual m_20186_ : ()D
    //   158: aload #7
    //   160: instanceof net/minecraft/world/entity/Mob
    //   163: ifeq -> 181
    //   166: aload #7
    //   168: checkcast net/minecraft/world/entity/Mob
    //   171: astore #21
    //   173: aload #21
    //   175: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   178: goto -> 182
    //   181: aconst_null
    //   182: invokevirtual m_20206_ : ()F
    //   185: f2d
    //   186: ldc2_w 0.5
    //   189: dmul
    //   190: dadd
    //   191: aload #7
    //   193: instanceof net/minecraft/world/entity/Mob
    //   196: ifeq -> 214
    //   199: aload #7
    //   201: checkcast net/minecraft/world/entity/Mob
    //   204: astore #21
    //   206: aload #21
    //   208: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   211: goto -> 215
    //   214: aconst_null
    //   215: invokevirtual m_20189_ : ()D
    //   218: aload #7
    //   220: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   223: aload #7
    //   225: invokevirtual m_146908_ : ()F
    //   228: ldc 90.0
    //   230: fadd
    //   231: f2d
    //   232: invokestatic toRadians : (D)D
    //   235: dstore #18
    //   237: aload #7
    //   239: invokevirtual m_146909_ : ()F
    //   242: f2d
    //   243: invokestatic toRadians : (D)D
    //   246: dstore #16
    //   248: aload #7
    //   250: invokevirtual m_20185_ : ()D
    //   253: dload #18
    //   255: invokestatic cos : (D)D
    //   258: dload #16
    //   260: invokestatic cos : (D)D
    //   263: dmul
    //   264: fconst_1
    //   265: aload #7
    //   267: invokevirtual m_20205_ : ()F
    //   270: fadd
    //   271: f2d
    //   272: dmul
    //   273: dadd
    //   274: dstore #8
    //   276: aload #7
    //   278: invokevirtual m_20186_ : ()D
    //   281: aload #7
    //   283: invokevirtual m_20206_ : ()F
    //   286: f2d
    //   287: ldc2_w 0.75
    //   290: dmul
    //   291: dadd
    //   292: dload #16
    //   294: invokestatic sin : (D)D
    //   297: ldc2_w -1.0
    //   300: dmul
    //   301: fconst_1
    //   302: aload #7
    //   304: invokevirtual m_20205_ : ()F
    //   307: fadd
    //   308: f2d
    //   309: dmul
    //   310: dadd
    //   311: dstore #10
    //   313: aload #7
    //   315: invokevirtual m_20189_ : ()D
    //   318: dload #18
    //   320: invokestatic sin : (D)D
    //   323: dload #16
    //   325: invokestatic cos : (D)D
    //   328: dmul
    //   329: fconst_1
    //   330: aload #7
    //   332: invokevirtual m_20205_ : ()F
    //   335: fadd
    //   336: f2d
    //   337: dmul
    //   338: dadd
    //   339: dstore #12
    //   341: aload #7
    //   343: instanceof net/minecraft/world/entity/LivingEntity
    //   346: ifeq -> 396
    //   349: aload #7
    //   351: checkcast net/minecraft/world/entity/LivingEntity
    //   354: astore #20
    //   356: aload #20
    //   358: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   361: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   364: invokevirtual get : ()Ljava/lang/Object;
    //   367: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   370: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   373: ifeq -> 396
    //   376: aload #20
    //   378: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   381: invokevirtual get : ()Ljava/lang/Object;
    //   384: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   387: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   390: ldc2_w -4.0
    //   393: invokevirtual m_22100_ : (D)V
    //   396: aload_0
    //   397: aload #7
    //   399: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   402: aload #7
    //   404: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   407: ldc 'cnt2'
    //   409: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   412: dconst_1
    //   413: dcmpl
    //   414: ifne -> 561
    //   417: new net/minecraft/world/phys/Vec3
    //   420: dup
    //   421: dload_1
    //   422: dload_3
    //   423: dload #5
    //   425: invokespecial <init> : (DDD)V
    //   428: astore #20
    //   430: aload_0
    //   431: ldc net/minecraft/world/entity/Entity
    //   433: new net/minecraft/world/phys/AABB
    //   436: dup
    //   437: aload #20
    //   439: aload #20
    //   441: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   444: ldc2_w 8.0
    //   447: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   450: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   455: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   460: astore #21
    //   462: aload #21
    //   464: invokeinterface iterator : ()Ljava/util/Iterator;
    //   469: astore #22
    //   471: aload #22
    //   473: invokeinterface hasNext : ()Z
    //   478: ifeq -> 561
    //   481: aload #22
    //   483: invokeinterface next : ()Ljava/lang/Object;
    //   488: checkcast net/minecraft/world/entity/Entity
    //   491: astore #23
    //   493: aload #7
    //   495: aload #23
    //   497: if_acmpeq -> 558
    //   500: aload_0
    //   501: aload #7
    //   503: aload #23
    //   505: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   508: ifeq -> 558
    //   511: aload #23
    //   513: instanceof net/minecraft/world/entity/LivingEntity
    //   516: ifeq -> 558
    //   519: aload #23
    //   521: checkcast net/minecraft/world/entity/LivingEntity
    //   524: astore #24
    //   526: aload #24
    //   528: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   531: invokevirtual m_5776_ : ()Z
    //   534: ifne -> 558
    //   537: aload #24
    //   539: new net/minecraft/world/effect/MobEffectInstance
    //   542: dup
    //   543: getstatic net/minecraft/world/effect/MobEffects.f_19620_ : Lnet/minecraft/world/effect/MobEffect;
    //   546: bipush #20
    //   548: iconst_4
    //   549: iconst_0
    //   550: iconst_0
    //   551: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   554: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   557: pop
    //   558: goto -> 471
    //   561: aload #7
    //   563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   566: ldc 'cnt1'
    //   568: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   571: dconst_1
    //   572: dcmpg
    //   573: ifgt -> 1320
    //   576: aload #7
    //   578: instanceof net/minecraft/world/entity/LivingEntity
    //   581: ifeq -> 622
    //   584: aload #7
    //   586: checkcast net/minecraft/world/entity/LivingEntity
    //   589: astore #20
    //   591: aload #20
    //   593: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   596: invokevirtual m_5776_ : ()Z
    //   599: ifne -> 622
    //   602: aload #20
    //   604: new net/minecraft/world/effect/MobEffectInstance
    //   607: dup
    //   608: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   611: iconst_5
    //   612: iconst_4
    //   613: iconst_0
    //   614: iconst_0
    //   615: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   618: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   621: pop
    //   622: aload #7
    //   624: instanceof net/minecraft/world/entity/Mob
    //   627: ifeq -> 645
    //   630: aload #7
    //   632: checkcast net/minecraft/world/entity/Mob
    //   635: astore #20
    //   637: aload #20
    //   639: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   642: goto -> 646
    //   645: aconst_null
    //   646: instanceof net/minecraft/world/entity/LivingEntity
    //   649: ifeq -> 862
    //   652: aload #7
    //   654: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   657: ldc 'PRESS_Z'
    //   659: iconst_0
    //   660: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   663: aload_0
    //   664: aload #7
    //   666: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   669: ldc2_w 8.0
    //   672: dcmpl
    //   673: ifle -> 833
    //   676: aload #7
    //   678: instanceof net/minecraft/world/entity/Mob
    //   681: ifeq -> 699
    //   684: aload #7
    //   686: checkcast net/minecraft/world/entity/Mob
    //   689: astore #21
    //   691: aload #21
    //   693: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   696: goto -> 700
    //   699: aconst_null
    //   700: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   703: ldc 'skill'
    //   705: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   708: dconst_0
    //   709: dcmpl
    //   710: ifeq -> 822
    //   713: aload #7
    //   715: instanceof net/minecraft/world/entity/Mob
    //   718: ifeq -> 736
    //   721: aload #7
    //   723: checkcast net/minecraft/world/entity/Mob
    //   726: astore #22
    //   728: aload #22
    //   730: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   733: goto -> 737
    //   736: aconst_null
    //   737: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   740: ldc 'skill'
    //   742: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   745: dconst_0
    //   746: dcmpl
    //   747: ifeq -> 785
    //   750: aload #7
    //   752: instanceof net/minecraft/world/entity/Mob
    //   755: ifeq -> 773
    //   758: aload #7
    //   760: checkcast net/minecraft/world/entity/Mob
    //   763: astore #23
    //   765: aload #23
    //   767: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   770: goto -> 774
    //   773: aconst_null
    //   774: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   777: ldc 'attack'
    //   779: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   782: ifne -> 822
    //   785: aload #7
    //   787: instanceof net/minecraft/world/entity/Mob
    //   790: ifeq -> 808
    //   793: aload #7
    //   795: checkcast net/minecraft/world/entity/Mob
    //   798: astore #24
    //   800: aload #24
    //   802: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   805: goto -> 809
    //   808: aconst_null
    //   809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   812: ldc 'Damage'
    //   814: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   817: dconst_0
    //   818: dcmpl
    //   819: ifne -> 833
    //   822: aload #7
    //   824: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   827: ldc 'PRESS_Z'
    //   829: iconst_1
    //   830: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   833: aload #7
    //   835: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   838: ldc_w 'cnt6'
    //   841: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   844: ldc2_w 5.0
    //   847: dcmpl
    //   848: iflt -> 862
    //   851: aload #7
    //   853: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   856: ldc 'PRESS_Z'
    //   858: iconst_0
    //   859: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   862: aload #7
    //   864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   867: ldc 'PRESS_Z'
    //   869: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   872: ifeq -> 1320
    //   875: aload #7
    //   877: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   880: ldc 'cnt1'
    //   882: dconst_0
    //   883: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   886: aload #7
    //   888: instanceof net/minecraft/world/entity/LivingEntity
    //   891: ifeq -> 949
    //   894: aload #7
    //   896: checkcast net/minecraft/world/entity/LivingEntity
    //   899: astore #20
    //   901: aload #20
    //   903: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   906: invokevirtual m_5776_ : ()Z
    //   909: ifne -> 949
    //   912: aload #20
    //   914: new net/minecraft/world/effect/MobEffectInstance
    //   917: dup
    //   918: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   921: invokevirtual get : ()Ljava/lang/Object;
    //   924: checkcast net/minecraft/world/effect/MobEffect
    //   927: aload #7
    //   929: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   932: ldc_w 'COOLDOWN_TICKS'
    //   935: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   938: d2i
    //   939: iconst_0
    //   940: iconst_0
    //   941: iconst_0
    //   942: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   945: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   948: pop
    //   949: aload #7
    //   951: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   954: ldc_w 'cnt6'
    //   957: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   960: ldc2_w 5.0
    //   963: dcmpl
    //   964: iflt -> 1066
    //   967: aload_0
    //   968: instanceof net/minecraft/server/level/ServerLevel
    //   971: ifeq -> 1015
    //   974: aload_0
    //   975: checkcast net/minecraft/server/level/ServerLevel
    //   978: astore #20
    //   980: aload #20
    //   982: getstatic net/minecraft/core/particles/ParticleTypes.f_123746_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   985: dload #8
    //   987: dload #10
    //   989: dload #12
    //   991: aload #7
    //   993: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   996: ldc_w 'cnt6'
    //   999: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1002: dconst_1
    //   1003: dadd
    //   1004: d2i
    //   1005: dconst_0
    //   1006: dconst_0
    //   1007: dconst_0
    //   1008: ldc2_w 0.25
    //   1011: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1014: pop
    //   1015: aload_0
    //   1016: instanceof net/minecraft/server/level/ServerLevel
    //   1019: ifeq -> 1063
    //   1022: aload_0
    //   1023: checkcast net/minecraft/server/level/ServerLevel
    //   1026: astore #20
    //   1028: aload #20
    //   1030: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1033: dload #8
    //   1035: dload #10
    //   1037: dload #12
    //   1039: aload #7
    //   1041: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1044: ldc_w 'cnt6'
    //   1047: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1050: dconst_1
    //   1051: dadd
    //   1052: d2i
    //   1053: dconst_0
    //   1054: dconst_0
    //   1055: dconst_0
    //   1056: ldc2_w 0.25
    //   1059: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1062: pop
    //   1063: goto -> 1114
    //   1066: aload_0
    //   1067: instanceof net/minecraft/server/level/ServerLevel
    //   1070: ifeq -> 1114
    //   1073: aload_0
    //   1074: checkcast net/minecraft/server/level/ServerLevel
    //   1077: astore #20
    //   1079: aload #20
    //   1081: getstatic net/minecraft/core/particles/ParticleTypes.f_123746_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1084: dload #8
    //   1086: dload #10
    //   1088: dload #12
    //   1090: aload #7
    //   1092: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1095: ldc_w 'cnt6'
    //   1098: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1101: dconst_1
    //   1102: dadd
    //   1103: d2i
    //   1104: dconst_0
    //   1105: dconst_0
    //   1106: dconst_0
    //   1107: ldc2_w 0.25
    //   1110: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1113: pop
    //   1114: aload #7
    //   1116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1119: ldc_w 'cnt6'
    //   1122: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1125: ldc2_w 5.0
    //   1128: dcmpg
    //   1129: ifge -> 1320
    //   1132: aload #7
    //   1134: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1137: ldc_w 'cnt6'
    //   1140: aload #7
    //   1142: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1145: ldc_w 'cnt6'
    //   1148: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1151: ldc2_w 0.1
    //   1154: dadd
    //   1155: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1158: aload #7
    //   1160: instanceof net/minecraft/world/entity/player/Player
    //   1163: ifeq -> 1216
    //   1166: aload #7
    //   1168: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1171: aconst_null
    //   1172: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1175: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1178: dup
    //   1179: invokespecial <init> : ()V
    //   1182: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1185: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1188: getfield PlayerCursePowerChange : D
    //   1191: dconst_1
    //   1192: dsub
    //   1193: dstore #20
    //   1195: aload #7
    //   1197: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1200: aconst_null
    //   1201: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1204: dload #20
    //   1206: aload #7
    //   1208: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1213: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1216: aload #7
    //   1218: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1221: ldc_w 'cnt6'
    //   1224: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1227: ldc2_w 5.0
    //   1230: dcmpl
    //   1231: iflt -> 1320
    //   1234: aload #7
    //   1236: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1239: ldc_w 'cnt6'
    //   1242: ldc2_w 5.0
    //   1245: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1248: aload_0
    //   1249: instanceof net/minecraft/world/level/Level
    //   1252: ifeq -> 1286
    //   1255: aload_0
    //   1256: checkcast net/minecraft/world/level/Level
    //   1259: astore #20
    //   1261: aload #20
    //   1263: invokevirtual m_5776_ : ()Z
    //   1266: ifne -> 1286
    //   1269: aload #20
    //   1271: aconst_null
    //   1272: dload #8
    //   1274: dload #10
    //   1276: dload #12
    //   1278: fconst_0
    //   1279: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1282: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1285: pop
    //   1286: aload_0
    //   1287: instanceof net/minecraft/server/level/ServerLevel
    //   1290: ifeq -> 1320
    //   1293: aload_0
    //   1294: checkcast net/minecraft/server/level/ServerLevel
    //   1297: astore #20
    //   1299: aload #20
    //   1301: getstatic net/minecraft/core/particles/ParticleTypes.f_123746_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1304: dload #8
    //   1306: dload #10
    //   1308: dload #12
    //   1310: bipush #20
    //   1312: dconst_0
    //   1313: dconst_0
    //   1314: dconst_0
    //   1315: dconst_1
    //   1316: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1319: pop
    //   1320: aload #7
    //   1322: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1325: ldc 'cnt1'
    //   1327: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1330: ldc2_w 2.0
    //   1333: dcmpl
    //   1334: ifne -> 1925
    //   1337: aload #7
    //   1339: instanceof net/minecraft/world/entity/LivingEntity
    //   1342: ifeq -> 1361
    //   1345: aload #7
    //   1347: checkcast net/minecraft/world/entity/LivingEntity
    //   1350: astore #20
    //   1352: aload #20
    //   1354: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1357: iconst_1
    //   1358: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1361: bipush #40
    //   1363: aload #7
    //   1365: instanceof net/minecraft/world/entity/LivingEntity
    //   1368: ifeq -> 1403
    //   1371: aload #7
    //   1373: checkcast net/minecraft/world/entity/LivingEntity
    //   1376: astore #20
    //   1378: aload #20
    //   1380: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1383: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1386: ifeq -> 1403
    //   1389: aload #20
    //   1391: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1394: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1397: invokevirtual m_19564_ : ()I
    //   1400: goto -> 1404
    //   1403: iconst_0
    //   1404: bipush #8
    //   1406: imul
    //   1407: iadd
    //   1408: i2d
    //   1409: dstore #14
    //   1411: aload_0
    //   1412: instanceof net/minecraft/server/level/ServerLevel
    //   1415: ifeq -> 1822
    //   1418: aload_0
    //   1419: checkcast net/minecraft/server/level/ServerLevel
    //   1422: astore #20
    //   1424: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.BULLET_SKULL : Lnet/minecraftforge/registries/RegistryObject;
    //   1427: invokevirtual get : ()Ljava/lang/Object;
    //   1430: checkcast net/minecraft/world/entity/EntityType
    //   1433: aload #20
    //   1435: aconst_null
    //   1436: aconst_null
    //   1437: dload #8
    //   1439: dload #10
    //   1441: dload #12
    //   1443: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1446: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1449: iconst_0
    //   1450: iconst_0
    //   1451: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1454: astore #21
    //   1456: aload #21
    //   1458: ifnull -> 1822
    //   1461: aload #21
    //   1463: aload_0
    //   1464: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1469: invokeinterface m_188501_ : ()F
    //   1474: ldc_w 360.0
    //   1477: fmul
    //   1478: invokevirtual m_146922_ : (F)V
    //   1481: aload #7
    //   1483: aload #21
    //   1485: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1488: aload #21
    //   1490: astore #22
    //   1492: aload #22
    //   1494: aload #7
    //   1496: invokevirtual m_146908_ : ()F
    //   1499: invokevirtual m_146922_ : (F)V
    //   1502: aload #22
    //   1504: aload #7
    //   1506: invokevirtual m_146909_ : ()F
    //   1509: invokevirtual m_146926_ : (F)V
    //   1512: aload #22
    //   1514: aload #22
    //   1516: invokevirtual m_146908_ : ()F
    //   1519: invokevirtual m_5618_ : (F)V
    //   1522: aload #22
    //   1524: aload #22
    //   1526: invokevirtual m_146908_ : ()F
    //   1529: invokevirtual m_5616_ : (F)V
    //   1532: aload #22
    //   1534: aload #22
    //   1536: invokevirtual m_146908_ : ()F
    //   1539: putfield f_19859_ : F
    //   1542: aload #22
    //   1544: aload #22
    //   1546: invokevirtual m_146909_ : ()F
    //   1549: putfield f_19860_ : F
    //   1552: aload #22
    //   1554: instanceof net/minecraft/world/entity/LivingEntity
    //   1557: ifeq -> 1587
    //   1560: aload #22
    //   1562: checkcast net/minecraft/world/entity/LivingEntity
    //   1565: astore #23
    //   1567: aload #23
    //   1569: aload #23
    //   1571: invokevirtual m_146908_ : ()F
    //   1574: putfield f_20884_ : F
    //   1577: aload #23
    //   1579: aload #23
    //   1581: invokevirtual m_146908_ : ()F
    //   1584: putfield f_20886_ : F
    //   1587: aload #21
    //   1589: instanceof net/minecraft/world/entity/LivingEntity
    //   1592: ifeq -> 1629
    //   1595: aload #21
    //   1597: checkcast net/minecraft/world/entity/LivingEntity
    //   1600: astore #22
    //   1602: aload #22
    //   1604: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1607: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1610: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1613: ifeq -> 1629
    //   1616: aload #22
    //   1618: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1621: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1624: dload #14
    //   1626: invokevirtual m_22100_ : (D)V
    //   1629: aload #21
    //   1631: instanceof net/minecraft/world/entity/LivingEntity
    //   1634: ifeq -> 1652
    //   1637: aload #21
    //   1639: checkcast net/minecraft/world/entity/LivingEntity
    //   1642: astore #22
    //   1644: aload #22
    //   1646: dload #14
    //   1648: d2f
    //   1649: invokevirtual m_21153_ : (F)V
    //   1652: aload #21
    //   1654: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1657: ldc_w 'cnt6'
    //   1660: aload #7
    //   1662: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1665: ldc_w 'cnt6'
    //   1668: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1671: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1674: aload #21
    //   1676: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1679: ldc_w 'x_power'
    //   1682: aload #7
    //   1684: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1687: getfield f_82479_ : D
    //   1690: ldc2_w 2.0
    //   1693: dmul
    //   1694: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1697: aload #21
    //   1699: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1702: ldc_w 'y_power'
    //   1705: aload #7
    //   1707: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1710: getfield f_82480_ : D
    //   1713: ldc2_w 2.0
    //   1716: dmul
    //   1717: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1720: aload #21
    //   1722: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1725: ldc_w 'z_power'
    //   1728: aload #7
    //   1730: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1733: getfield f_82481_ : D
    //   1736: ldc2_w 2.0
    //   1739: dmul
    //   1740: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1743: aload #21
    //   1745: instanceof net/minecraft/world/entity/LivingEntity
    //   1748: ifeq -> 1814
    //   1751: aload #21
    //   1753: checkcast net/minecraft/world/entity/LivingEntity
    //   1756: astore #22
    //   1758: aload #22
    //   1760: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1763: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1766: invokevirtual get : ()Ljava/lang/Object;
    //   1769: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1772: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1775: ifeq -> 1814
    //   1778: aload #22
    //   1780: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1783: invokevirtual get : ()Ljava/lang/Object;
    //   1786: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1789: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1792: ldc2_w 2.0
    //   1795: aload #7
    //   1797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1800: ldc_w 'cnt6'
    //   1803: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1806: ldc2_w 0.2
    //   1809: dmul
    //   1810: dadd
    //   1811: invokevirtual m_22100_ : (D)V
    //   1814: aload #20
    //   1816: aload #21
    //   1818: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1821: pop
    //   1822: aload_0
    //   1823: instanceof net/minecraft/world/level/Level
    //   1826: ifeq -> 1925
    //   1829: aload_0
    //   1830: checkcast net/minecraft/world/level/Level
    //   1833: astore #20
    //   1835: aload #20
    //   1837: invokevirtual m_5776_ : ()Z
    //   1840: ifne -> 1887
    //   1843: aload #20
    //   1845: aconst_null
    //   1846: dload_1
    //   1847: dload_3
    //   1848: dload #5
    //   1850: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1853: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1856: new net/minecraft/resources/ResourceLocation
    //   1859: dup
    //   1860: ldc_w 'entity.wither.shoot'
    //   1863: invokespecial <init> : (Ljava/lang/String;)V
    //   1866: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1871: checkcast net/minecraft/sounds/SoundEvent
    //   1874: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1877: ldc_w 0.8
    //   1880: fconst_1
    //   1881: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1884: goto -> 1925
    //   1887: aload #20
    //   1889: dload_1
    //   1890: dload_3
    //   1891: dload #5
    //   1893: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1896: new net/minecraft/resources/ResourceLocation
    //   1899: dup
    //   1900: ldc_w 'entity.wither.shoot'
    //   1903: invokespecial <init> : (Ljava/lang/String;)V
    //   1906: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1911: checkcast net/minecraft/sounds/SoundEvent
    //   1914: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1917: ldc_w 0.8
    //   1920: fconst_1
    //   1921: iconst_0
    //   1922: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1925: aload #7
    //   1927: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1930: ldc 'cnt1'
    //   1932: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1935: ldc2_w 10.0
    //   1938: dcmpl
    //   1939: ifle -> 1953
    //   1942: aload #7
    //   1944: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1947: ldc 'skill'
    //   1949: dconst_0
    //   1950: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1953: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #33	-> 0
    //   #34	-> 5
    //   #35	-> 6
    //   #36	-> 9
    //   #37	-> 12
    //   #38	-> 15
    //   #39	-> 18
    //   #40	-> 21
    //   #41	-> 24
    //   #42	-> 30
    //   #43	-> 52
    //   #44	-> 74
    //   #45	-> 104
    //   #46	-> 131
    //   #47	-> 191
    //   #45	-> 220
    //   #49	-> 223
    //   #50	-> 237
    //   #51	-> 248
    //   #52	-> 276
    //   #53	-> 313
    //   #54	-> 341
    //   #55	-> 376
    //   #56	-> 396
    //   #57	-> 402
    //   #59	-> 417
    //   #60	-> 430
    //   #61	-> 462
    //   #62	-> 493
    //   #63	-> 500
    //   #64	-> 511
    //   #65	-> 537
    //   #68	-> 558
    //   #71	-> 561
    //   #72	-> 576
    //   #73	-> 602
    //   #74	-> 622
    //   #75	-> 652
    //   #76	-> 663
    //   #77	-> 676
    //   #78	-> 713
    //   #79	-> 750
    //   #80	-> 785
    //   #81	-> 822
    //   #84	-> 833
    //   #85	-> 851
    //   #88	-> 862
    //   #89	-> 875
    //   #90	-> 886
    //   #91	-> 912
    //   #92	-> 949
    //   #93	-> 967
    //   #94	-> 980
    //   #95	-> 1015
    //   #96	-> 1028
    //   #98	-> 1066
    //   #99	-> 1079
    //   #101	-> 1114
    //   #102	-> 1132
    //   #103	-> 1158
    //   #105	-> 1166
    //   #106	-> 1195
    //   #112	-> 1216
    //   #113	-> 1234
    //   #114	-> 1248
    //   #115	-> 1269
    //   #116	-> 1286
    //   #117	-> 1299
    //   #122	-> 1320
    //   #123	-> 1337
    //   #124	-> 1352
    //   #125	-> 1361
    //   #126	-> 1411
    //   #127	-> 1424
    //   #128	-> 1456
    //   #129	-> 1461
    //   #130	-> 1481
    //   #132	-> 1488
    //   #133	-> 1492
    //   #134	-> 1502
    //   #135	-> 1512
    //   #136	-> 1522
    //   #137	-> 1532
    //   #138	-> 1542
    //   #139	-> 1552
    //   #140	-> 1567
    //   #141	-> 1577
    //   #144	-> 1587
    //   #145	-> 1616
    //   #146	-> 1629
    //   #147	-> 1644
    //   #148	-> 1652
    //   #149	-> 1674
    //   #150	-> 1697
    //   #151	-> 1720
    //   #152	-> 1743
    //   #153	-> 1778
    //   #154	-> 1814
    //   #157	-> 1822
    //   #158	-> 1835
    //   #159	-> 1843
    //   #161	-> 1887
    //   #165	-> 1925
    //   #166	-> 1942
    //   #168	-> 1953
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   89	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   119	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   146	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   173	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   206	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   356	40	20	_livingEntity24	Lnet/minecraft/world/entity/LivingEntity;
    //   526	32	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   493	65	23	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   430	131	20	_center	Lnet/minecraft/world/phys/Vec3;
    //   462	99	21	_entfound	Ljava/util/List;
    //   591	31	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   637	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   691	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   728	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   765	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   800	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   901	48	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   980	35	20	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1028	35	20	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1079	35	20	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1195	21	20	_setval	D
    //   1261	25	20	_level	Lnet/minecraft/world/level/Level;
    //   1299	21	20	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1352	9	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1378	25	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1567	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1492	95	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   1602	27	22	_livingEntity73	Lnet/minecraft/world/entity/LivingEntity;
    //   1644	8	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1758	56	22	_livingEntity90	Lnet/minecraft/world/entity/LivingEntity;
    //   1456	366	21	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1424	398	20	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1835	90	20	_level	Lnet/minecraft/world/level/Level;
    //   0	1954	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1954	1	x	D
    //   0	1954	3	y	D
    //   0	1954	5	z	D
    //   0	1954	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1945	8	x_pos	D
    //   12	1942	10	y_pos	D
    //   15	1939	12	z_pos	D
    //   18	1936	14	HP	D
    //   21	1933	16	pitch	D
    //   24	1930	18	yaw	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   462	99	21	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueSkullProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */