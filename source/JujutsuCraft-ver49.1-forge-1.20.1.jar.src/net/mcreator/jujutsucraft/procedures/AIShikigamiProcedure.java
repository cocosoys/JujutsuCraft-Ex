package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIShikigamiProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: dconst_0
    //   19: dstore #15
    //   21: dconst_0
    //   22: dstore #17
    //   24: iconst_0
    //   25: istore #19
    //   27: iconst_0
    //   28: istore #20
    //   30: aload #7
    //   32: invokevirtual m_6084_ : ()Z
    //   35: ifeq -> 777
    //   38: aload_0
    //   39: dload_1
    //   40: dload_3
    //   41: dload #5
    //   43: aload #7
    //   45: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   48: aload #7
    //   50: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiVesselEntity
    //   53: ifeq -> 67
    //   56: ldc2_w 3.0
    //   59: dstore #17
    //   61: dconst_1
    //   62: dstore #11
    //   64: goto -> 182
    //   67: aload #7
    //   69: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiVessel2Entity
    //   72: ifeq -> 88
    //   75: ldc2_w 6.0
    //   78: dstore #17
    //   80: ldc2_w 2.0
    //   83: dstore #11
    //   85: goto -> 182
    //   88: ldc2_w 2
    //   91: aload #7
    //   93: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   96: ldc 'Strength'
    //   98: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   101: ldc2_w 0.5
    //   104: dmul
    //   105: invokestatic round : (D)J
    //   108: ladd
    //   109: l2d
    //   110: dstore #17
    //   112: dload #17
    //   114: aload #7
    //   116: instanceof net/minecraft/world/entity/LivingEntity
    //   119: ifeq -> 157
    //   122: aload #7
    //   124: checkcast net/minecraft/world/entity/LivingEntity
    //   127: astore #21
    //   129: aload #21
    //   131: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   134: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   137: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   140: ifeq -> 157
    //   143: aload #21
    //   145: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   148: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   151: invokevirtual m_22115_ : ()D
    //   154: goto -> 158
    //   157: dconst_0
    //   158: ldc2_w 3.0
    //   161: dmul
    //   162: dadd
    //   163: ldc2_w 4.0
    //   166: ddiv
    //   167: ldc2_w 3.0
    //   170: invokestatic min : (DD)D
    //   173: invokestatic floor : (D)D
    //   176: invokestatic round : (D)J
    //   179: l2d
    //   180: dstore #11
    //   182: aload #7
    //   184: instanceof net/minecraft/world/entity/LivingEntity
    //   187: ifeq -> 208
    //   190: aload #7
    //   192: checkcast net/minecraft/world/entity/LivingEntity
    //   195: astore #21
    //   197: aload #21
    //   199: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   202: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   205: ifne -> 257
    //   208: aload #7
    //   210: instanceof net/minecraft/world/entity/LivingEntity
    //   213: ifeq -> 257
    //   216: aload #7
    //   218: checkcast net/minecraft/world/entity/LivingEntity
    //   221: astore #22
    //   223: aload #22
    //   225: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   228: invokevirtual m_5776_ : ()Z
    //   231: ifne -> 257
    //   234: aload #22
    //   236: new net/minecraft/world/effect/MobEffectInstance
    //   239: dup
    //   240: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   243: ldc 2147483647
    //   245: dload #17
    //   247: d2i
    //   248: iconst_0
    //   249: iconst_0
    //   250: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   253: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   256: pop
    //   257: aload #7
    //   259: instanceof net/minecraft/world/entity/LivingEntity
    //   262: ifeq -> 297
    //   265: aload #7
    //   267: checkcast net/minecraft/world/entity/LivingEntity
    //   270: astore #21
    //   272: aload #21
    //   274: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   277: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   280: ifeq -> 297
    //   283: aload #21
    //   285: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   288: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   291: invokevirtual m_19564_ : ()I
    //   294: goto -> 298
    //   297: iconst_0
    //   298: i2d
    //   299: dload #11
    //   301: dcmpg
    //   302: ifge -> 354
    //   305: aload #7
    //   307: instanceof net/minecraft/world/entity/LivingEntity
    //   310: ifeq -> 354
    //   313: aload #7
    //   315: checkcast net/minecraft/world/entity/LivingEntity
    //   318: astore #22
    //   320: aload #22
    //   322: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   325: invokevirtual m_5776_ : ()Z
    //   328: ifne -> 354
    //   331: aload #22
    //   333: new net/minecraft/world/effect/MobEffectInstance
    //   336: dup
    //   337: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   340: ldc 2147483647
    //   342: dload #11
    //   344: d2i
    //   345: iconst_0
    //   346: iconst_0
    //   347: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   350: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   353: pop
    //   354: aload #7
    //   356: instanceof net/minecraft/world/entity/Mob
    //   359: ifeq -> 377
    //   362: aload #7
    //   364: checkcast net/minecraft/world/entity/Mob
    //   367: astore #21
    //   369: aload #21
    //   371: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   374: goto -> 378
    //   377: aconst_null
    //   378: instanceof net/minecraft/world/entity/LivingEntity
    //   381: ifeq -> 676
    //   384: aload #7
    //   386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   389: ldc 'cnt_x'
    //   391: aload #7
    //   393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   396: ldc 'cnt_x'
    //   398: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   401: dconst_1
    //   402: dadd
    //   403: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   406: aload #7
    //   408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   411: ldc 'cnt_x2'
    //   413: dconst_0
    //   414: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   417: aload #7
    //   419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   422: ldc 'cnt_x'
    //   424: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   427: ldc2_w 10.0
    //   430: dcmpl
    //   431: ifle -> 777
    //   434: aload #7
    //   436: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   439: ldc 'skill'
    //   441: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   444: dconst_0
    //   445: dcmpl
    //   446: ifne -> 777
    //   449: aload #7
    //   451: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   454: ldc 'cnt_x'
    //   456: dconst_0
    //   457: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   460: aload #7
    //   462: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiVessel2Entity
    //   465: ifeq -> 667
    //   468: dconst_0
    //   469: dstore #13
    //   471: aload #7
    //   473: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   476: ifeq -> 505
    //   479: invokestatic random : ()D
    //   482: ldc2_w 0.75
    //   485: dcmpg
    //   486: ifge -> 495
    //   489: ldc2_w 8.0
    //   492: goto -> 498
    //   495: ldc2_w 7.0
    //   498: dstore #13
    //   500: ldc2_w 100.0
    //   503: dstore #15
    //   505: dload #13
    //   507: dconst_0
    //   508: dcmpl
    //   509: ifle -> 658
    //   512: aload #7
    //   514: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   517: aload #7
    //   519: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   522: ldc 'TenShadowsTechnique4'
    //   524: dconst_1
    //   525: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   528: aload #7
    //   530: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   533: ldc 'skill'
    //   535: ldc2_w 600
    //   538: dload #13
    //   540: invokestatic round : (D)J
    //   543: ladd
    //   544: l2d
    //   545: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   548: aload #7
    //   550: instanceof net/minecraft/world/entity/LivingEntity
    //   553: ifeq -> 602
    //   556: aload #7
    //   558: checkcast net/minecraft/world/entity/LivingEntity
    //   561: astore #22
    //   563: aload #22
    //   565: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   568: invokevirtual m_5776_ : ()Z
    //   571: ifne -> 602
    //   574: aload #22
    //   576: new net/minecraft/world/effect/MobEffectInstance
    //   579: dup
    //   580: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   583: invokevirtual get : ()Ljava/lang/Object;
    //   586: checkcast net/minecraft/world/effect/MobEffect
    //   589: dload #15
    //   591: d2i
    //   592: iconst_0
    //   593: iconst_0
    //   594: iconst_0
    //   595: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   598: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   601: pop
    //   602: aload #7
    //   604: instanceof net/minecraft/world/entity/LivingEntity
    //   607: ifeq -> 655
    //   610: aload #7
    //   612: checkcast net/minecraft/world/entity/LivingEntity
    //   615: astore #22
    //   617: aload #22
    //   619: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   622: invokevirtual m_5776_ : ()Z
    //   625: ifne -> 655
    //   628: aload #22
    //   630: new net/minecraft/world/effect/MobEffectInstance
    //   633: dup
    //   634: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   637: invokevirtual get : ()Ljava/lang/Object;
    //   640: checkcast net/minecraft/world/effect/MobEffect
    //   643: ldc 2147483647
    //   645: iconst_0
    //   646: iconst_0
    //   647: iconst_0
    //   648: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   651: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   654: pop
    //   655: goto -> 777
    //   658: aload_0
    //   659: aload #7
    //   661: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   664: goto -> 777
    //   667: aload_0
    //   668: aload #7
    //   670: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   673: goto -> 777
    //   676: aload #7
    //   678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   681: ldc 'cnt_x'
    //   683: dconst_0
    //   684: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   687: aload #7
    //   689: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   692: ldc 'cnt_x2'
    //   694: aload #7
    //   696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   699: ldc 'cnt_x2'
    //   701: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   704: dconst_1
    //   705: dadd
    //   706: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   709: aload #7
    //   711: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiVessel2Entity
    //   714: ifeq -> 777
    //   717: aload #7
    //   719: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   722: ldc 'cnt_x2'
    //   724: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   727: ldc2_w 120.0
    //   730: dcmpl
    //   731: ifle -> 777
    //   734: aload #7
    //   736: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   739: ldc 'cnt_x2'
    //   741: dconst_0
    //   742: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   745: aload #7
    //   747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   750: ldc 'skill'
    //   752: dconst_1
    //   753: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   756: aload_0
    //   757: dload_1
    //   758: dload_3
    //   759: dload #5
    //   761: aload #7
    //   763: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   766: aload #7
    //   768: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   771: ldc 'skill'
    //   773: dconst_0
    //   774: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   777: aload #7
    //   779: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   782: ldc 'Shikigami'
    //   784: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   787: ifeq -> 1298
    //   790: aload_0
    //   791: aload #7
    //   793: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   796: ldc 'OWNER_UUID'
    //   798: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   801: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   804: astore #8
    //   806: aload #8
    //   808: instanceof net/minecraft/world/entity/LivingEntity
    //   811: ifeq -> 1121
    //   814: aload #7
    //   816: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   819: ldc 'cnt_life'
    //   821: aload #7
    //   823: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   826: ldc 'cnt_life'
    //   828: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   831: dconst_1
    //   832: dadd
    //   833: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   836: aload #7
    //   838: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   841: ldc 'cnt_life'
    //   843: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   846: aload #7
    //   848: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiEntity
    //   851: ifeq -> 860
    //   854: sipush #400
    //   857: goto -> 863
    //   860: sipush #600
    //   863: i2d
    //   864: dcmpl
    //   865: ifle -> 1003
    //   868: aload #8
    //   870: invokevirtual m_6144_ : ()Z
    //   873: istore #20
    //   875: aload #8
    //   877: iconst_1
    //   878: invokevirtual m_20260_ : (Z)V
    //   881: aload_0
    //   882: aload #7
    //   884: aload #8
    //   886: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   889: aload #8
    //   891: iload #20
    //   893: invokevirtual m_20260_ : (Z)V
    //   896: aload #7
    //   898: astore #21
    //   900: aload #21
    //   902: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   905: invokevirtual m_5776_ : ()Z
    //   908: ifne -> 1003
    //   911: aload #21
    //   913: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   916: ifnull -> 1003
    //   919: aload #21
    //   921: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   924: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   927: new net/minecraft/commands/CommandSourceStack
    //   930: dup
    //   931: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   934: aload #21
    //   936: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   939: aload #21
    //   941: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   944: aload #21
    //   946: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   949: instanceof net/minecraft/server/level/ServerLevel
    //   952: ifeq -> 966
    //   955: aload #21
    //   957: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   960: checkcast net/minecraft/server/level/ServerLevel
    //   963: goto -> 967
    //   966: aconst_null
    //   967: iconst_4
    //   968: aload #21
    //   970: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   973: invokeinterface getString : ()Ljava/lang/String;
    //   978: aload #21
    //   980: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   983: aload #21
    //   985: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   988: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   991: aload #21
    //   993: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   996: ldc_w 'kill @s'
    //   999: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1002: pop
    //   1003: aload #8
    //   1005: invokevirtual m_6084_ : ()Z
    //   1008: ifne -> 1228
    //   1011: aload #7
    //   1013: astore #21
    //   1015: aload #21
    //   1017: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1020: invokevirtual m_5776_ : ()Z
    //   1023: ifne -> 1118
    //   1026: aload #21
    //   1028: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1031: ifnull -> 1118
    //   1034: aload #21
    //   1036: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1039: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1042: new net/minecraft/commands/CommandSourceStack
    //   1045: dup
    //   1046: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1049: aload #21
    //   1051: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1054: aload #21
    //   1056: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1059: aload #21
    //   1061: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1064: instanceof net/minecraft/server/level/ServerLevel
    //   1067: ifeq -> 1081
    //   1070: aload #21
    //   1072: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1075: checkcast net/minecraft/server/level/ServerLevel
    //   1078: goto -> 1082
    //   1081: aconst_null
    //   1082: iconst_4
    //   1083: aload #21
    //   1085: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1088: invokeinterface getString : ()Ljava/lang/String;
    //   1093: aload #21
    //   1095: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1098: aload #21
    //   1100: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1103: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1106: aload #21
    //   1108: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1111: ldc_w 'kill @s'
    //   1114: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1117: pop
    //   1118: goto -> 1228
    //   1121: aload #7
    //   1123: astore #21
    //   1125: aload #21
    //   1127: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1130: invokevirtual m_5776_ : ()Z
    //   1133: ifne -> 1228
    //   1136: aload #21
    //   1138: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1141: ifnull -> 1228
    //   1144: aload #21
    //   1146: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1149: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1152: new net/minecraft/commands/CommandSourceStack
    //   1155: dup
    //   1156: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1159: aload #21
    //   1161: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1164: aload #21
    //   1166: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1169: aload #21
    //   1171: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1174: instanceof net/minecraft/server/level/ServerLevel
    //   1177: ifeq -> 1191
    //   1180: aload #21
    //   1182: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1185: checkcast net/minecraft/server/level/ServerLevel
    //   1188: goto -> 1192
    //   1191: aconst_null
    //   1192: iconst_4
    //   1193: aload #21
    //   1195: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1198: invokeinterface getString : ()Ljava/lang/String;
    //   1203: aload #21
    //   1205: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1208: aload #21
    //   1210: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1213: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1216: aload #21
    //   1218: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1221: ldc_w 'kill @s'
    //   1224: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1227: pop
    //   1228: aload #7
    //   1230: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiEntity
    //   1233: ifeq -> 1250
    //   1236: aload #7
    //   1238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1241: ldc_w 'domain_entity'
    //   1244: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1247: ifeq -> 1298
    //   1250: aload #8
    //   1252: instanceof net/minecraft/world/entity/LivingEntity
    //   1255: ifeq -> 1298
    //   1258: aload #8
    //   1260: checkcast net/minecraft/world/entity/LivingEntity
    //   1263: astore #21
    //   1265: aload #21
    //   1267: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   1270: invokevirtual get : ()Ljava/lang/Object;
    //   1273: checkcast net/minecraft/world/effect/MobEffect
    //   1276: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1279: ifeq -> 1298
    //   1282: aload #7
    //   1284: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1287: invokevirtual m_5776_ : ()Z
    //   1290: ifne -> 1298
    //   1293: aload #7
    //   1295: invokevirtual m_146870_ : ()V
    //   1298: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 5
    //   #23	-> 6
    //   #24	-> 9
    //   #25	-> 12
    //   #26	-> 15
    //   #27	-> 18
    //   #28	-> 21
    //   #29	-> 24
    //   #30	-> 27
    //   #31	-> 30
    //   #32	-> 38
    //   #33	-> 48
    //   #34	-> 56
    //   #35	-> 61
    //   #36	-> 67
    //   #37	-> 75
    //   #38	-> 80
    //   #40	-> 88
    //   #42	-> 112
    //   #41	-> 173
    //   #44	-> 182
    //   #45	-> 208
    //   #46	-> 234
    //   #48	-> 257
    //   #49	-> 305
    //   #50	-> 331
    //   #52	-> 354
    //   #53	-> 384
    //   #54	-> 406
    //   #55	-> 417
    //   #56	-> 449
    //   #57	-> 460
    //   #58	-> 468
    //   #59	-> 471
    //   #60	-> 479
    //   #61	-> 500
    //   #63	-> 505
    //   #64	-> 512
    //   #65	-> 517
    //   #66	-> 528
    //   #67	-> 548
    //   #68	-> 574
    //   #69	-> 602
    //   #70	-> 628
    //   #72	-> 658
    //   #75	-> 667
    //   #79	-> 676
    //   #80	-> 687
    //   #81	-> 709
    //   #82	-> 717
    //   #83	-> 734
    //   #84	-> 745
    //   #85	-> 756
    //   #86	-> 766
    //   #91	-> 777
    //   #92	-> 790
    //   #93	-> 806
    //   #94	-> 814
    //   #95	-> 836
    //   #96	-> 868
    //   #97	-> 875
    //   #98	-> 881
    //   #99	-> 889
    //   #101	-> 896
    //   #102	-> 900
    //   #103	-> 919
    //   #104	-> 970
    //   #103	-> 999
    //   #108	-> 1003
    //   #110	-> 1011
    //   #111	-> 1015
    //   #112	-> 1034
    //   #113	-> 1085
    //   #112	-> 1114
    //   #115	-> 1118
    //   #119	-> 1121
    //   #120	-> 1125
    //   #121	-> 1144
    //   #122	-> 1195
    //   #121	-> 1224
    //   #126	-> 1228
    //   #127	-> 1250
    //   #128	-> 1282
    //   #129	-> 1293
    //   #133	-> 1298
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   129	28	21	_livingEntity4	Lnet/minecraft/world/entity/LivingEntity;
    //   197	11	21	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   223	34	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   272	25	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   320	34	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   369	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   563	39	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   617	38	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   900	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   1015	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   1125	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   1265	33	21	_livEnt47	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1299	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1299	1	x	D
    //   0	1299	3	y	D
    //   0	1299	5	z	D
    //   0	1299	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1290	8	owner_uuid	Lnet/minecraft/world/entity/Entity;
    //   12	1287	9	count_a	D
    //   15	1284	11	NUM2	D
    //   18	1281	13	rnd	D
    //   21	1278	15	tick	D
    //   24	1275	17	NUM1	D
    //   27	1272	19	failed	Z
    //   30	1269	20	old_sneak	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIShikigamiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */