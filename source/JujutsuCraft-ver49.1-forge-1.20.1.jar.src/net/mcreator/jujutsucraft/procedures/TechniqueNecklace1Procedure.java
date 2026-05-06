package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueNecklace1Procedure {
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
    //   36: aload #7
    //   38: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   41: ldc 'cnt1'
    //   43: aload #7
    //   45: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   48: ldc 'cnt1'
    //   50: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   53: dconst_1
    //   54: dadd
    //   55: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   58: aload #7
    //   60: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   63: ldc 'friend_num'
    //   65: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   68: dconst_0
    //   69: dcmpl
    //   70: ifne -> 86
    //   73: aload #7
    //   75: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   78: ldc 'friend_num'
    //   80: invokestatic random : ()D
    //   83: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   86: aload #7
    //   88: instanceof net/minecraft/world/entity/LivingEntity
    //   91: ifeq -> 110
    //   94: aload #7
    //   96: checkcast net/minecraft/world/entity/LivingEntity
    //   99: astore #26
    //   101: aload #26
    //   103: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   106: iconst_1
    //   107: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   110: aload #7
    //   112: instanceof net/minecraft/world/entity/LivingEntity
    //   115: ifeq -> 158
    //   118: aload #7
    //   120: checkcast net/minecraft/world/entity/LivingEntity
    //   123: astore #26
    //   125: aload #26
    //   127: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   130: invokevirtual m_5776_ : ()Z
    //   133: ifne -> 158
    //   136: aload #26
    //   138: new net/minecraft/world/effect/MobEffectInstance
    //   141: dup
    //   142: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   145: bipush #40
    //   147: bipush #10
    //   149: iconst_0
    //   150: iconst_0
    //   151: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   154: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   157: pop
    //   158: ldc2_w 8.0
    //   161: dstore #10
    //   163: new net/minecraft/world/phys/Vec3
    //   166: dup
    //   167: dload_1
    //   168: dload_3
    //   169: dload #5
    //   171: invokespecial <init> : (DDD)V
    //   174: astore #26
    //   176: aload_0
    //   177: ldc net/minecraft/world/entity/Entity
    //   179: new net/minecraft/world/phys/AABB
    //   182: dup
    //   183: aload #26
    //   185: aload #26
    //   187: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   190: ldc2_w 32.0
    //   193: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   196: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   201: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   206: astore #27
    //   208: aload #27
    //   210: invokeinterface iterator : ()Ljava/util/Iterator;
    //   215: astore #28
    //   217: aload #28
    //   219: invokeinterface hasNext : ()Z
    //   224: ifeq -> 529
    //   227: aload #28
    //   229: invokeinterface next : ()Ljava/lang/Object;
    //   234: checkcast net/minecraft/world/entity/Entity
    //   237: astore #29
    //   239: aload #29
    //   241: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade39Entity
    //   244: ifeq -> 526
    //   247: aload #7
    //   249: instanceof net/minecraft/world/entity/Mob
    //   252: ifeq -> 270
    //   255: aload #7
    //   257: checkcast net/minecraft/world/entity/Mob
    //   260: astore #30
    //   262: aload #30
    //   264: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   267: goto -> 271
    //   270: aconst_null
    //   271: instanceof net/minecraft/world/entity/LivingEntity
    //   274: ifeq -> 499
    //   277: aload #7
    //   279: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   282: ldc 'cnt_target'
    //   284: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   287: ldc2_w 6.0
    //   290: dcmpl
    //   291: ifle -> 499
    //   294: aload #7
    //   296: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   299: ldc 'friend_num'
    //   301: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   304: aload #29
    //   306: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   309: ldc 'friend_num'
    //   311: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   314: dcmpl
    //   315: ifeq -> 333
    //   318: aload #29
    //   320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   323: ldc 'friend_num'
    //   325: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   328: dconst_0
    //   329: dcmpl
    //   330: ifne -> 499
    //   333: aload #29
    //   335: instanceof net/minecraft/world/entity/Mob
    //   338: ifeq -> 396
    //   341: aload #29
    //   343: checkcast net/minecraft/world/entity/Mob
    //   346: astore #31
    //   348: aload #7
    //   350: instanceof net/minecraft/world/entity/Mob
    //   353: ifeq -> 371
    //   356: aload #7
    //   358: checkcast net/minecraft/world/entity/Mob
    //   361: astore #32
    //   363: aload #32
    //   365: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   368: goto -> 372
    //   371: aconst_null
    //   372: astore #34
    //   374: aload #34
    //   376: instanceof net/minecraft/world/entity/LivingEntity
    //   379: ifeq -> 396
    //   382: aload #34
    //   384: checkcast net/minecraft/world/entity/LivingEntity
    //   387: astore #33
    //   389: aload #31
    //   391: aload #33
    //   393: invokevirtual m_6710_ : (Lnet/minecraft/world/entity/LivingEntity;)V
    //   396: aload #29
    //   398: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   401: ldc 'TARGET_UUID'
    //   403: aload #7
    //   405: instanceof net/minecraft/world/entity/Mob
    //   408: ifeq -> 426
    //   411: aload #7
    //   413: checkcast net/minecraft/world/entity/Mob
    //   416: astore #31
    //   418: aload #31
    //   420: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   423: goto -> 427
    //   426: aconst_null
    //   427: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   430: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   433: aload #29
    //   435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   438: ldc 'cnt_target'
    //   440: aload #29
    //   442: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   445: ldc 'cnt_target'
    //   447: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   450: ldc2_w 10.0
    //   453: invokestatic max : (DD)D
    //   456: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   459: aload #29
    //   461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   464: ldc 'friend_num'
    //   466: aload #7
    //   468: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   471: ldc 'friend_num'
    //   473: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   476: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   479: aload #29
    //   481: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   484: ldc 'friend_num_worker'
    //   486: aload #7
    //   488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   491: ldc 'friend_num'
    //   493: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   496: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   499: aload #7
    //   501: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   504: aload #29
    //   506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   509: ldc 'OWNER_UUID'
    //   511: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   514: invokevirtual equals : (Ljava/lang/Object;)Z
    //   517: ifeq -> 526
    //   520: dload #10
    //   522: dconst_1
    //   523: dsub
    //   524: dstore #10
    //   526: goto -> 217
    //   529: aload #7
    //   531: invokevirtual m_146908_ : ()F
    //   534: f2d
    //   535: dstore #22
    //   537: aload #7
    //   539: invokevirtual m_146909_ : ()F
    //   542: f2d
    //   543: dstore #16
    //   545: aload #7
    //   547: instanceof net/minecraft/world/entity/LivingEntity
    //   550: ifeq -> 586
    //   553: aload #7
    //   555: checkcast net/minecraft/world/entity/LivingEntity
    //   558: astore #26
    //   560: aload #26
    //   562: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   565: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   568: ifeq -> 586
    //   571: aload #26
    //   573: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   576: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   579: invokevirtual m_19564_ : ()I
    //   582: i2d
    //   583: goto -> 587
    //   586: dconst_0
    //   587: dstore #12
    //   589: aload #7
    //   591: instanceof net/minecraft/world/entity/player/Player
    //   594: istore #8
    //   596: aload #7
    //   598: instanceof net/minecraft/world/entity/Mob
    //   601: ifeq -> 619
    //   604: aload #7
    //   606: checkcast net/minecraft/world/entity/Mob
    //   609: astore #26
    //   611: aload #26
    //   613: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   616: goto -> 620
    //   619: aconst_null
    //   620: instanceof net/minecraft/world/entity/LivingEntity
    //   623: istore #9
    //   625: dload #10
    //   627: dconst_0
    //   628: dcmpl
    //   629: ifle -> 1930
    //   632: iconst_0
    //   633: istore #26
    //   635: iload #26
    //   637: dload #10
    //   639: d2i
    //   640: if_icmpge -> 1930
    //   643: aload #7
    //   645: astore #27
    //   647: aload #27
    //   649: dload #22
    //   651: invokestatic random : ()D
    //   654: ldc2_w 0.5
    //   657: dsub
    //   658: ldc2_w 180.0
    //   661: dmul
    //   662: dadd
    //   663: d2f
    //   664: invokevirtual m_146922_ : (F)V
    //   667: aload #27
    //   669: dload #16
    //   671: dconst_0
    //   672: invokestatic min : (DD)D
    //   675: d2f
    //   676: invokevirtual m_146926_ : (F)V
    //   679: aload #27
    //   681: aload #27
    //   683: invokevirtual m_146908_ : ()F
    //   686: invokevirtual m_5618_ : (F)V
    //   689: aload #27
    //   691: aload #27
    //   693: invokevirtual m_146908_ : ()F
    //   696: invokevirtual m_5616_ : (F)V
    //   699: aload #27
    //   701: aload #27
    //   703: invokevirtual m_146908_ : ()F
    //   706: putfield f_19859_ : F
    //   709: aload #27
    //   711: aload #27
    //   713: invokevirtual m_146909_ : ()F
    //   716: putfield f_19860_ : F
    //   719: aload #27
    //   721: instanceof net/minecraft/world/entity/LivingEntity
    //   724: ifeq -> 754
    //   727: aload #27
    //   729: checkcast net/minecraft/world/entity/LivingEntity
    //   732: astore #28
    //   734: aload #28
    //   736: aload #28
    //   738: invokevirtual m_146908_ : ()F
    //   741: putfield f_20884_ : F
    //   744: aload #28
    //   746: aload #28
    //   748: invokevirtual m_146908_ : ()F
    //   751: putfield f_20886_ : F
    //   754: aload #7
    //   756: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   759: new net/minecraft/world/level/ClipContext
    //   762: dup
    //   763: aload #7
    //   765: fconst_1
    //   766: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   769: aload #7
    //   771: fconst_1
    //   772: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   775: aload #7
    //   777: fconst_1
    //   778: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   781: ldc2_w 4.0
    //   784: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   787: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   790: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   793: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   796: aload #7
    //   798: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   801: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   804: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   807: invokevirtual m_123341_ : ()I
    //   810: i2d
    //   811: dstore #14
    //   813: aload #7
    //   815: invokevirtual m_20186_ : ()D
    //   818: dstore #18
    //   820: aload #7
    //   822: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   825: new net/minecraft/world/level/ClipContext
    //   828: dup
    //   829: aload #7
    //   831: fconst_1
    //   832: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   835: aload #7
    //   837: fconst_1
    //   838: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   841: aload #7
    //   843: fconst_1
    //   844: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   847: ldc2_w 4.0
    //   850: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   853: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   856: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   859: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   862: aload #7
    //   864: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   867: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   870: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   873: invokevirtual m_123343_ : ()I
    //   876: i2d
    //   877: dstore #20
    //   879: aload_0
    //   880: dload #14
    //   882: dload #18
    //   884: dload #20
    //   886: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   889: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   894: invokevirtual m_60815_ : ()Z
    //   897: ifeq -> 956
    //   900: aload #7
    //   902: invokevirtual m_20186_ : ()D
    //   905: dstore #18
    //   907: iconst_0
    //   908: istore #27
    //   910: iload #27
    //   912: bipush #12
    //   914: if_icmpge -> 953
    //   917: dload #18
    //   919: dconst_1
    //   920: dadd
    //   921: dstore #18
    //   923: aload_0
    //   924: dload #14
    //   926: dload #18
    //   928: dload #20
    //   930: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   933: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   938: invokevirtual m_60815_ : ()Z
    //   941: ifne -> 947
    //   944: goto -> 953
    //   947: iinc #27, 1
    //   950: goto -> 910
    //   953: goto -> 1034
    //   956: aload_0
    //   957: dload #14
    //   959: dload #18
    //   961: dconst_1
    //   962: dsub
    //   963: dload #20
    //   965: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   968: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   973: invokevirtual m_60815_ : ()Z
    //   976: ifne -> 1034
    //   979: aload #7
    //   981: invokevirtual m_20186_ : ()D
    //   984: dstore #18
    //   986: iconst_0
    //   987: istore #27
    //   989: iload #27
    //   991: bipush #12
    //   993: if_icmpge -> 1034
    //   996: dload #18
    //   998: dconst_1
    //   999: dsub
    //   1000: dstore #18
    //   1002: aload_0
    //   1003: dload #14
    //   1005: dload #18
    //   1007: dconst_1
    //   1008: dsub
    //   1009: dload #20
    //   1011: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1014: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1019: invokevirtual m_60815_ : ()Z
    //   1022: ifeq -> 1028
    //   1025: goto -> 1034
    //   1028: iinc #27, 1
    //   1031: goto -> 989
    //   1034: aload_0
    //   1035: instanceof net/minecraft/server/level/ServerLevel
    //   1038: ifeq -> 1736
    //   1041: aload_0
    //   1042: checkcast net/minecraft/server/level/ServerLevel
    //   1045: astore #27
    //   1047: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.CURSED_SPIRIT_GRADE_39 : Lnet/minecraftforge/registries/RegistryObject;
    //   1050: invokevirtual get : ()Ljava/lang/Object;
    //   1053: checkcast net/minecraft/world/entity/EntityType
    //   1056: aload #27
    //   1058: aconst_null
    //   1059: aconst_null
    //   1060: dload #14
    //   1062: dload #18
    //   1064: dload #20
    //   1066: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1069: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1072: iconst_0
    //   1073: iconst_0
    //   1074: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1077: astore #28
    //   1079: aload #28
    //   1081: ifnull -> 1736
    //   1084: aload #28
    //   1086: aload_0
    //   1087: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1092: invokeinterface m_188501_ : ()F
    //   1097: ldc_w 360.0
    //   1100: fmul
    //   1101: invokevirtual m_146922_ : (F)V
    //   1104: aload #28
    //   1106: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1109: ldc 'OWNER_UUID'
    //   1111: aload #7
    //   1113: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1116: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1119: aload #28
    //   1121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1124: ldc 'friend_num'
    //   1126: aload #7
    //   1128: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1131: ldc 'friend_num'
    //   1133: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1136: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1139: aload #28
    //   1141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1144: ldc 'friend_num_worker'
    //   1146: aload #7
    //   1148: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1151: ldc 'friend_num'
    //   1153: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1156: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1159: aload #28
    //   1161: astore #29
    //   1163: aload #29
    //   1165: dload #22
    //   1167: d2f
    //   1168: invokevirtual m_146922_ : (F)V
    //   1171: aload #29
    //   1173: dload #16
    //   1175: d2f
    //   1176: invokevirtual m_146926_ : (F)V
    //   1179: aload #29
    //   1181: aload #29
    //   1183: invokevirtual m_146908_ : ()F
    //   1186: invokevirtual m_5618_ : (F)V
    //   1189: aload #29
    //   1191: aload #29
    //   1193: invokevirtual m_146908_ : ()F
    //   1196: invokevirtual m_5616_ : (F)V
    //   1199: aload #29
    //   1201: aload #29
    //   1203: invokevirtual m_146908_ : ()F
    //   1206: putfield f_19859_ : F
    //   1209: aload #29
    //   1211: aload #29
    //   1213: invokevirtual m_146909_ : ()F
    //   1216: putfield f_19860_ : F
    //   1219: aload #29
    //   1221: instanceof net/minecraft/world/entity/LivingEntity
    //   1224: ifeq -> 1254
    //   1227: aload #29
    //   1229: checkcast net/minecraft/world/entity/LivingEntity
    //   1232: astore #30
    //   1234: aload #30
    //   1236: aload #30
    //   1238: invokevirtual m_146908_ : ()F
    //   1241: putfield f_20884_ : F
    //   1244: aload #30
    //   1246: aload #30
    //   1248: invokevirtual m_146908_ : ()F
    //   1251: putfield f_20886_ : F
    //   1254: aload #28
    //   1256: instanceof net/minecraft/world/entity/LivingEntity
    //   1259: ifeq -> 1301
    //   1262: aload #28
    //   1264: checkcast net/minecraft/world/entity/LivingEntity
    //   1267: astore #29
    //   1269: aload #29
    //   1271: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1274: invokevirtual m_5776_ : ()Z
    //   1277: ifne -> 1301
    //   1280: aload #29
    //   1282: new net/minecraft/world/effect/MobEffectInstance
    //   1285: dup
    //   1286: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1289: iconst_1
    //   1290: bipush #9
    //   1292: iconst_0
    //   1293: iconst_0
    //   1294: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1297: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1300: pop
    //   1301: aload #28
    //   1303: instanceof net/minecraft/world/entity/LivingEntity
    //   1306: ifeq -> 1392
    //   1309: aload #28
    //   1311: checkcast net/minecraft/world/entity/LivingEntity
    //   1314: astore #29
    //   1316: aload #29
    //   1318: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1321: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1324: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1327: ifeq -> 1392
    //   1330: aload #29
    //   1332: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1335: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1338: aload #28
    //   1340: instanceof net/minecraft/world/entity/LivingEntity
    //   1343: ifeq -> 1381
    //   1346: aload #28
    //   1348: checkcast net/minecraft/world/entity/LivingEntity
    //   1351: astore #30
    //   1353: aload #30
    //   1355: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1358: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1361: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1364: ifeq -> 1381
    //   1367: aload #30
    //   1369: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1372: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1375: invokevirtual m_22115_ : ()D
    //   1378: goto -> 1382
    //   1381: dconst_0
    //   1382: dload #12
    //   1384: ldc2_w 4.0
    //   1387: dmul
    //   1388: dadd
    //   1389: invokevirtual m_22100_ : (D)V
    //   1392: aload #28
    //   1394: instanceof net/minecraft/world/entity/LivingEntity
    //   1397: ifeq -> 1480
    //   1400: aload #28
    //   1402: checkcast net/minecraft/world/entity/LivingEntity
    //   1405: astore #29
    //   1407: aload #29
    //   1409: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1412: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22279_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1415: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1418: ifeq -> 1480
    //   1421: aload #29
    //   1423: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22279_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1426: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1429: aload #28
    //   1431: instanceof net/minecraft/world/entity/LivingEntity
    //   1434: ifeq -> 1472
    //   1437: aload #28
    //   1439: checkcast net/minecraft/world/entity/LivingEntity
    //   1442: astore #30
    //   1444: aload #30
    //   1446: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1449: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22279_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1452: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1455: ifeq -> 1472
    //   1458: aload #30
    //   1460: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22279_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1463: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1466: invokevirtual m_22115_ : ()D
    //   1469: goto -> 1473
    //   1472: dconst_0
    //   1473: ldc2_w 0.02
    //   1476: dadd
    //   1477: invokevirtual m_22100_ : (D)V
    //   1480: aload #28
    //   1482: instanceof net/minecraft/world/entity/LivingEntity
    //   1485: ifeq -> 1575
    //   1488: aload #28
    //   1490: checkcast net/minecraft/world/entity/LivingEntity
    //   1493: astore #29
    //   1495: aload #29
    //   1497: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1500: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1503: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1506: ifeq -> 1575
    //   1509: aload #29
    //   1511: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1514: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1517: aload #28
    //   1519: instanceof net/minecraft/world/entity/LivingEntity
    //   1522: ifeq -> 1560
    //   1525: aload #28
    //   1527: checkcast net/minecraft/world/entity/LivingEntity
    //   1530: astore #30
    //   1532: aload #30
    //   1534: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1537: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1540: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1543: ifeq -> 1560
    //   1546: aload #30
    //   1548: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1551: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1554: invokevirtual m_22115_ : ()D
    //   1557: goto -> 1561
    //   1560: dconst_0
    //   1561: dload #12
    //   1563: ldc2_w 3.0
    //   1566: dmul
    //   1567: ldc2_w 0.5
    //   1570: dmul
    //   1571: dadd
    //   1572: invokevirtual m_22100_ : (D)V
    //   1575: aload #28
    //   1577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1580: ldc_w 'JujutsuSorcerer'
    //   1583: aload #7
    //   1585: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1588: ldc_w 'JujutsuSorcerer'
    //   1591: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1594: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1597: aload #28
    //   1599: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1602: ldc_w 'CursedSpirit'
    //   1605: aload #7
    //   1607: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1610: ldc_w 'CursedSpirit'
    //   1613: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1616: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1619: aload #28
    //   1621: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1624: ldc_w 'Player'
    //   1627: iload #8
    //   1629: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1632: aload #28
    //   1634: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1637: ldc_w 'Shikigami'
    //   1640: iconst_1
    //   1641: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1644: aload #7
    //   1646: instanceof net/minecraft/world/entity/Mob
    //   1649: ifeq -> 1667
    //   1652: aload #7
    //   1654: checkcast net/minecraft/world/entity/Mob
    //   1657: astore #29
    //   1659: aload #29
    //   1661: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1664: goto -> 1668
    //   1667: aconst_null
    //   1668: instanceof net/minecraft/world/entity/LivingEntity
    //   1671: ifeq -> 1728
    //   1674: aload #7
    //   1676: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1679: ldc 'cnt_target'
    //   1681: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1684: ldc2_w 6.0
    //   1687: dcmpl
    //   1688: ifle -> 1728
    //   1691: aload #28
    //   1693: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1696: ldc 'TARGET_UUID'
    //   1698: aload #7
    //   1700: instanceof net/minecraft/world/entity/Mob
    //   1703: ifeq -> 1721
    //   1706: aload #7
    //   1708: checkcast net/minecraft/world/entity/Mob
    //   1711: astore #30
    //   1713: aload #30
    //   1715: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1718: goto -> 1722
    //   1721: aconst_null
    //   1722: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1725: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1728: aload #27
    //   1730: aload #28
    //   1732: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1735: pop
    //   1736: aload_0
    //   1737: instanceof net/minecraft/server/level/ServerLevel
    //   1740: ifeq -> 1774
    //   1743: aload_0
    //   1744: checkcast net/minecraft/server/level/ServerLevel
    //   1747: astore #27
    //   1749: aload #27
    //   1751: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1754: dload #14
    //   1756: dload #18
    //   1758: dload #20
    //   1760: bipush #20
    //   1762: ldc2_w 0.5
    //   1765: dconst_0
    //   1766: ldc2_w 0.5
    //   1769: dconst_0
    //   1770: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1773: pop
    //   1774: aload_0
    //   1775: instanceof net/minecraft/server/level/ServerLevel
    //   1778: ifeq -> 1813
    //   1781: aload_0
    //   1782: checkcast net/minecraft/server/level/ServerLevel
    //   1785: astore #27
    //   1787: aload #27
    //   1789: getstatic net/minecraft/core/particles/ParticleTypes.f_123746_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1792: dload #14
    //   1794: dload #18
    //   1796: dload #20
    //   1798: iconst_5
    //   1799: ldc2_w 0.5
    //   1802: ldc2_w 0.5
    //   1805: ldc2_w 0.5
    //   1808: dconst_0
    //   1809: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1812: pop
    //   1813: aload_0
    //   1814: instanceof net/minecraft/world/level/Level
    //   1817: ifeq -> 1924
    //   1820: aload_0
    //   1821: checkcast net/minecraft/world/level/Level
    //   1824: astore #27
    //   1826: aload #27
    //   1828: invokevirtual m_5776_ : ()Z
    //   1831: ifne -> 1882
    //   1834: aload #27
    //   1836: aconst_null
    //   1837: dload #14
    //   1839: dload #18
    //   1841: dload #20
    //   1843: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1846: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1849: new net/minecraft/resources/ResourceLocation
    //   1852: dup
    //   1853: ldc_w 'ambient.cave'
    //   1856: invokespecial <init> : (Ljava/lang/String;)V
    //   1859: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1864: checkcast net/minecraft/sounds/SoundEvent
    //   1867: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1870: ldc_w 0.1
    //   1873: ldc_w 0.5
    //   1876: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1879: goto -> 1924
    //   1882: aload #27
    //   1884: dload #14
    //   1886: dload #18
    //   1888: dload #20
    //   1890: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1893: new net/minecraft/resources/ResourceLocation
    //   1896: dup
    //   1897: ldc_w 'ambient.cave'
    //   1900: invokespecial <init> : (Ljava/lang/String;)V
    //   1903: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1908: checkcast net/minecraft/sounds/SoundEvent
    //   1911: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1914: ldc_w 0.1
    //   1917: ldc_w 0.5
    //   1920: iconst_0
    //   1921: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1924: iinc #26, 1
    //   1927: goto -> 635
    //   1930: aload #7
    //   1932: astore #26
    //   1934: aload #26
    //   1936: dload #22
    //   1938: d2f
    //   1939: invokevirtual m_146922_ : (F)V
    //   1942: aload #26
    //   1944: dload #16
    //   1946: d2f
    //   1947: invokevirtual m_146926_ : (F)V
    //   1950: aload #26
    //   1952: aload #26
    //   1954: invokevirtual m_146908_ : ()F
    //   1957: invokevirtual m_5618_ : (F)V
    //   1960: aload #26
    //   1962: aload #26
    //   1964: invokevirtual m_146908_ : ()F
    //   1967: invokevirtual m_5616_ : (F)V
    //   1970: aload #26
    //   1972: aload #26
    //   1974: invokevirtual m_146908_ : ()F
    //   1977: putfield f_19859_ : F
    //   1980: aload #26
    //   1982: aload #26
    //   1984: invokevirtual m_146909_ : ()F
    //   1987: putfield f_19860_ : F
    //   1990: aload #26
    //   1992: instanceof net/minecraft/world/entity/LivingEntity
    //   1995: ifeq -> 2025
    //   1998: aload #26
    //   2000: checkcast net/minecraft/world/entity/LivingEntity
    //   2003: astore #27
    //   2005: aload #27
    //   2007: aload #27
    //   2009: invokevirtual m_146908_ : ()F
    //   2012: putfield f_20884_ : F
    //   2015: aload #27
    //   2017: aload #27
    //   2019: invokevirtual m_146908_ : ()F
    //   2022: putfield f_20886_ : F
    //   2025: aload #7
    //   2027: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2030: ldc_w 'skill'
    //   2033: dconst_0
    //   2034: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2037: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #32	-> 0
    //   #33	-> 5
    //   #34	-> 6
    //   #35	-> 9
    //   #36	-> 12
    //   #37	-> 15
    //   #38	-> 18
    //   #39	-> 21
    //   #40	-> 24
    //   #41	-> 27
    //   #42	-> 30
    //   #43	-> 33
    //   #44	-> 36
    //   #45	-> 58
    //   #46	-> 73
    //   #48	-> 86
    //   #49	-> 101
    //   #50	-> 110
    //   #51	-> 136
    //   #52	-> 158
    //   #54	-> 163
    //   #55	-> 176
    //   #56	-> 208
    //   #57	-> 239
    //   #58	-> 247
    //   #59	-> 296
    //   #60	-> 333
    //   #61	-> 389
    //   #62	-> 396
    //   #63	-> 433
    //   #64	-> 459
    //   #65	-> 479
    //   #67	-> 499
    //   #68	-> 520
    //   #71	-> 526
    //   #73	-> 529
    //   #74	-> 537
    //   #75	-> 545
    //   #76	-> 589
    //   #77	-> 596
    //   #78	-> 625
    //   #79	-> 632
    //   #81	-> 643
    //   #82	-> 647
    //   #83	-> 667
    //   #84	-> 679
    //   #85	-> 689
    //   #86	-> 699
    //   #87	-> 709
    //   #88	-> 719
    //   #89	-> 734
    //   #90	-> 744
    //   #93	-> 754
    //   #94	-> 813
    //   #95	-> 820
    //   #96	-> 879
    //   #97	-> 900
    //   #98	-> 907
    //   #99	-> 917
    //   #100	-> 923
    //   #101	-> 944
    //   #98	-> 947
    //   #104	-> 956
    //   #105	-> 979
    //   #106	-> 986
    //   #107	-> 996
    //   #108	-> 1002
    //   #109	-> 1025
    //   #106	-> 1028
    //   #113	-> 1034
    //   #114	-> 1047
    //   #115	-> 1079
    //   #116	-> 1084
    //   #117	-> 1104
    //   #118	-> 1119
    //   #119	-> 1139
    //   #121	-> 1159
    //   #122	-> 1163
    //   #123	-> 1171
    //   #124	-> 1179
    //   #125	-> 1189
    //   #126	-> 1199
    //   #127	-> 1209
    //   #128	-> 1219
    //   #129	-> 1234
    //   #130	-> 1244
    //   #133	-> 1254
    //   #134	-> 1280
    //   #135	-> 1301
    //   #136	-> 1330
    //   #137	-> 1338
    //   #136	-> 1389
    //   #139	-> 1392
    //   #140	-> 1421
    //   #141	-> 1429
    //   #140	-> 1477
    //   #143	-> 1480
    //   #144	-> 1509
    //   #145	-> 1517
    //   #144	-> 1572
    //   #147	-> 1575
    //   #148	-> 1597
    //   #149	-> 1619
    //   #150	-> 1632
    //   #151	-> 1644
    //   #152	-> 1691
    //   #154	-> 1728
    //   #157	-> 1736
    //   #158	-> 1749
    //   #159	-> 1774
    //   #160	-> 1787
    //   #161	-> 1813
    //   #162	-> 1826
    //   #163	-> 1834
    //   #165	-> 1882
    //   #79	-> 1924
    //   #171	-> 1930
    //   #172	-> 1934
    //   #173	-> 1942
    //   #174	-> 1950
    //   #175	-> 1960
    //   #176	-> 1970
    //   #177	-> 1980
    //   #178	-> 1990
    //   #179	-> 2005
    //   #180	-> 2015
    //   #183	-> 2025
    //   #184	-> 2037
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   101	9	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   125	33	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   262	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   363	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   348	48	31	_entity	Lnet/minecraft/world/entity/Mob;
    //   389	7	33	_ent	Lnet/minecraft/world/entity/LivingEntity;
    //   418	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   239	287	29	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   176	353	26	_center	Lnet/minecraft/world/phys/Vec3;
    //   208	321	27	_entfound	Ljava/util/List;
    //   560	26	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   611	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   734	20	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   647	107	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   910	43	27	index1	I
    //   989	45	27	index2	I
    //   1234	20	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1163	91	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   1269	32	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1353	28	30	_livingEntity57	Lnet/minecraft/world/entity/LivingEntity;
    //   1316	76	29	_livingEntity59	Lnet/minecraft/world/entity/LivingEntity;
    //   1444	28	30	_livingEntity61	Lnet/minecraft/world/entity/LivingEntity;
    //   1407	73	29	_livingEntity63	Lnet/minecraft/world/entity/LivingEntity;
    //   1532	28	30	_livingEntity65	Lnet/minecraft/world/entity/LivingEntity;
    //   1495	80	29	_livingEntity67	Lnet/minecraft/world/entity/LivingEntity;
    //   1659	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1713	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1079	657	28	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1047	689	27	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1749	25	27	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1787	26	27	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1826	98	27	_level	Lnet/minecraft/world/level/Level;
    //   635	1295	26	index0	I
    //   2005	20	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1934	91	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2038	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2038	1	x	D
    //   0	2038	3	y	D
    //   0	2038	5	z	D
    //   0	2038	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2029	8	player	Z
    //   12	2026	9	target	Z
    //   15	2023	10	amount	D
    //   18	2020	12	strength	D
    //   21	2017	14	x_pos	D
    //   24	2014	16	pitch	D
    //   27	2011	18	y_pos	D
    //   30	2008	20	z_pos	D
    //   33	2005	22	yaw	D
    //   36	2002	24	HP	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   208	321	27	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueNecklace1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */