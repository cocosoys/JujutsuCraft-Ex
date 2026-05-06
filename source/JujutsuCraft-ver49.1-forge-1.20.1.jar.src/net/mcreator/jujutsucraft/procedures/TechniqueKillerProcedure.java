package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueKillerProcedure {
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
    //   22: iconst_0
    //   23: istore #14
    //   25: iconst_0
    //   26: istore #15
    //   28: aload_1
    //   29: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   32: ldc 'cnt1'
    //   34: aload_1
    //   35: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   38: ldc 'cnt1'
    //   40: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   43: dconst_1
    //   44: dadd
    //   45: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   48: aload_1
    //   49: instanceof net/minecraft/world/entity/player/Player
    //   52: istore #14
    //   54: aload_1
    //   55: instanceof net/minecraft/world/entity/Mob
    //   58: ifeq -> 75
    //   61: aload_1
    //   62: checkcast net/minecraft/world/entity/Mob
    //   65: astore #16
    //   67: aload #16
    //   69: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   72: goto -> 76
    //   75: aconst_null
    //   76: instanceof net/minecraft/world/entity/LivingEntity
    //   79: ifeq -> 102
    //   82: aload_1
    //   83: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   86: ldc 'cnt_target'
    //   88: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   91: ldc2_w 6.0
    //   94: dcmpl
    //   95: ifle -> 102
    //   98: iconst_1
    //   99: goto -> 103
    //   102: iconst_0
    //   103: istore #15
    //   105: aload_1
    //   106: instanceof net/minecraft/world/entity/LivingEntity
    //   109: ifeq -> 151
    //   112: aload_1
    //   113: checkcast net/minecraft/world/entity/LivingEntity
    //   116: astore #16
    //   118: aload #16
    //   120: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   123: invokevirtual m_5776_ : ()Z
    //   126: ifne -> 151
    //   129: aload #16
    //   131: new net/minecraft/world/effect/MobEffectInstance
    //   134: dup
    //   135: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   138: bipush #40
    //   140: bipush #10
    //   142: iconst_0
    //   143: iconst_0
    //   144: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   147: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   150: pop
    //   151: aload_1
    //   152: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   155: ldc 'cnt1'
    //   157: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   160: dconst_1
    //   161: dcmpl
    //   162: ifne -> 762
    //   165: aload_1
    //   166: instanceof net/minecraft/world/entity/LivingEntity
    //   169: ifeq -> 187
    //   172: aload_1
    //   173: checkcast net/minecraft/world/entity/LivingEntity
    //   176: astore #16
    //   178: aload #16
    //   180: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   183: iconst_1
    //   184: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   187: aload_1
    //   188: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   191: ldc 'x_pos'
    //   193: aload_1
    //   194: invokevirtual m_20185_ : ()D
    //   197: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   200: aload_1
    //   201: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   204: ldc 'y_pos'
    //   206: aload_1
    //   207: invokevirtual m_20186_ : ()D
    //   210: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   213: aload_1
    //   214: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   217: ldc 'z_pos'
    //   219: aload_1
    //   220: invokevirtual m_20189_ : ()D
    //   223: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   226: bipush #80
    //   228: aload_1
    //   229: instanceof net/minecraft/world/entity/LivingEntity
    //   232: ifeq -> 266
    //   235: aload_1
    //   236: checkcast net/minecraft/world/entity/LivingEntity
    //   239: astore #16
    //   241: aload #16
    //   243: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   246: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   249: ifeq -> 266
    //   252: aload #16
    //   254: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   257: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   260: invokevirtual m_19564_ : ()I
    //   263: goto -> 267
    //   266: iconst_0
    //   267: bipush #10
    //   269: imul
    //   270: iadd
    //   271: i2d
    //   272: dstore #4
    //   274: iconst_0
    //   275: istore #16
    //   277: iload #16
    //   279: iconst_4
    //   280: if_icmpge -> 759
    //   283: dload #6
    //   285: dconst_1
    //   286: dadd
    //   287: dstore #6
    //   289: aload_1
    //   290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   293: ldc 'y_pos'
    //   295: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   298: dconst_0
    //   299: dsub
    //   300: dstore #10
    //   302: dload #6
    //   304: ldc2_w 2.0
    //   307: dcmpg
    //   308: ifgt -> 355
    //   311: aload_1
    //   312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   315: ldc 'x_pos'
    //   317: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   320: dload #6
    //   322: ldc2_w 2.0
    //   325: drem
    //   326: dconst_1
    //   327: dcmpl
    //   328: ifne -> 335
    //   331: iconst_2
    //   332: goto -> 337
    //   335: bipush #-2
    //   337: i2d
    //   338: dadd
    //   339: dstore #8
    //   341: aload_1
    //   342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   345: ldc 'z_pos'
    //   347: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   350: dstore #12
    //   352: goto -> 396
    //   355: aload_1
    //   356: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   359: ldc 'x_pos'
    //   361: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   364: dstore #8
    //   366: aload_1
    //   367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   370: ldc 'z_pos'
    //   372: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   375: dload #6
    //   377: ldc2_w 2.0
    //   380: drem
    //   381: dconst_1
    //   382: dcmpl
    //   383: ifne -> 390
    //   386: iconst_2
    //   387: goto -> 392
    //   390: bipush #-2
    //   392: i2d
    //   393: dadd
    //   394: dstore #12
    //   396: aload_0
    //   397: instanceof net/minecraft/server/level/ServerLevel
    //   400: ifeq -> 753
    //   403: aload_0
    //   404: checkcast net/minecraft/server/level/ServerLevel
    //   407: astore #17
    //   409: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_DOOR : Lnet/minecraftforge/registries/RegistryObject;
    //   412: invokevirtual get : ()Ljava/lang/Object;
    //   415: checkcast net/minecraft/world/entity/EntityType
    //   418: aload #17
    //   420: aconst_null
    //   421: aconst_null
    //   422: dload #8
    //   424: dload #10
    //   426: dload #12
    //   428: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   431: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   434: iconst_0
    //   435: iconst_0
    //   436: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   439: astore #18
    //   441: aload #18
    //   443: ifnull -> 753
    //   446: aload #18
    //   448: aload_0
    //   449: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   454: invokeinterface m_188501_ : ()F
    //   459: ldc 360.0
    //   461: fmul
    //   462: invokevirtual m_146922_ : (F)V
    //   465: aload_1
    //   466: aload #18
    //   468: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   471: aload #18
    //   473: astore #19
    //   475: aload #19
    //   477: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   480: invokevirtual m_5776_ : ()Z
    //   483: ifne -> 577
    //   486: aload #19
    //   488: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   491: ifnull -> 577
    //   494: aload #19
    //   496: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   499: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   502: new net/minecraft/commands/CommandSourceStack
    //   505: dup
    //   506: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   509: aload #19
    //   511: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   514: aload #19
    //   516: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   519: aload #19
    //   521: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   524: instanceof net/minecraft/server/level/ServerLevel
    //   527: ifeq -> 541
    //   530: aload #19
    //   532: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   535: checkcast net/minecraft/server/level/ServerLevel
    //   538: goto -> 542
    //   541: aconst_null
    //   542: iconst_4
    //   543: aload #19
    //   545: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   548: invokeinterface getString : ()Ljava/lang/String;
    //   553: aload #19
    //   555: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   558: aload #19
    //   560: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   563: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   566: aload #19
    //   568: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   571: ldc 'data merge entity @s {NoAI:1b}'
    //   573: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   576: pop
    //   577: aload #18
    //   579: astore #19
    //   581: aload #19
    //   583: fconst_0
    //   584: invokevirtual m_146922_ : (F)V
    //   587: aload #19
    //   589: fconst_0
    //   590: invokevirtual m_146926_ : (F)V
    //   593: aload #19
    //   595: aload #19
    //   597: invokevirtual m_146908_ : ()F
    //   600: invokevirtual m_5618_ : (F)V
    //   603: aload #19
    //   605: aload #19
    //   607: invokevirtual m_146908_ : ()F
    //   610: invokevirtual m_5616_ : (F)V
    //   613: aload #19
    //   615: aload #19
    //   617: invokevirtual m_146908_ : ()F
    //   620: putfield f_19859_ : F
    //   623: aload #19
    //   625: aload #19
    //   627: invokevirtual m_146909_ : ()F
    //   630: putfield f_19860_ : F
    //   633: aload #19
    //   635: instanceof net/minecraft/world/entity/LivingEntity
    //   638: ifeq -> 668
    //   641: aload #19
    //   643: checkcast net/minecraft/world/entity/LivingEntity
    //   646: astore #20
    //   648: aload #20
    //   650: aload #20
    //   652: invokevirtual m_146908_ : ()F
    //   655: putfield f_20884_ : F
    //   658: aload #20
    //   660: aload #20
    //   662: invokevirtual m_146908_ : ()F
    //   665: putfield f_20886_ : F
    //   668: aload #18
    //   670: instanceof net/minecraft/world/entity/LivingEntity
    //   673: ifeq -> 710
    //   676: aload #18
    //   678: checkcast net/minecraft/world/entity/LivingEntity
    //   681: astore #19
    //   683: aload #19
    //   685: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   688: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   691: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   694: ifeq -> 710
    //   697: aload #19
    //   699: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   702: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   705: dload #4
    //   707: invokevirtual m_22100_ : (D)V
    //   710: aload #18
    //   712: instanceof net/minecraft/world/entity/LivingEntity
    //   715: ifeq -> 733
    //   718: aload #18
    //   720: checkcast net/minecraft/world/entity/LivingEntity
    //   723: astore #19
    //   725: aload #19
    //   727: dload #4
    //   729: d2f
    //   730: invokevirtual m_21153_ : (F)V
    //   733: aload #18
    //   735: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   738: ldc_w 'Shikigami'
    //   741: iconst_1
    //   742: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   745: aload #17
    //   747: aload #18
    //   749: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   752: pop
    //   753: iinc #16, 1
    //   756: goto -> 277
    //   759: goto -> 1809
    //   762: aload_1
    //   763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   766: ldc 'cnt1'
    //   768: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   771: ldc2_w 10.0
    //   774: dcmpl
    //   775: ifle -> 1809
    //   778: aload_1
    //   779: instanceof net/minecraft/world/entity/LivingEntity
    //   782: ifeq -> 817
    //   785: aload_1
    //   786: checkcast net/minecraft/world/entity/LivingEntity
    //   789: astore #16
    //   791: aload #16
    //   793: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   796: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   799: ifeq -> 817
    //   802: aload #16
    //   804: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   807: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   810: invokevirtual m_19564_ : ()I
    //   813: i2d
    //   814: goto -> 818
    //   817: dconst_0
    //   818: dstore_2
    //   819: invokestatic random : ()D
    //   822: ldc2_w 4.0
    //   825: dmul
    //   826: invokestatic ceil : (D)D
    //   829: dstore #6
    //   831: aload_1
    //   832: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   835: ldc 'x_pos'
    //   837: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   840: dstore #8
    //   842: aload_1
    //   843: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   846: ldc 'y_pos'
    //   848: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   851: dstore #10
    //   853: aload_1
    //   854: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   857: ldc 'z_pos'
    //   859: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   862: dstore #12
    //   864: aload_0
    //   865: instanceof net/minecraft/server/level/ServerLevel
    //   868: ifeq -> 1647
    //   871: aload_0
    //   872: checkcast net/minecraft/server/level/ServerLevel
    //   875: astore #16
    //   877: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.KILLER_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   880: invokevirtual get : ()Ljava/lang/Object;
    //   883: checkcast net/minecraft/world/entity/EntityType
    //   886: aload #16
    //   888: aconst_null
    //   889: aconst_null
    //   890: dload #8
    //   892: dload #10
    //   894: dload #12
    //   896: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   899: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   902: iconst_0
    //   903: iconst_0
    //   904: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   907: astore #17
    //   909: aload #17
    //   911: ifnull -> 1647
    //   914: aload #17
    //   916: aload_0
    //   917: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   922: invokeinterface m_188501_ : ()F
    //   927: ldc 360.0
    //   929: fmul
    //   930: invokevirtual m_146922_ : (F)V
    //   933: aload #17
    //   935: astore #18
    //   937: aload #18
    //   939: aload_1
    //   940: invokevirtual m_146908_ : ()F
    //   943: invokevirtual m_146922_ : (F)V
    //   946: aload #18
    //   948: aload_1
    //   949: invokevirtual m_146909_ : ()F
    //   952: invokevirtual m_146926_ : (F)V
    //   955: aload #18
    //   957: aload #18
    //   959: invokevirtual m_146908_ : ()F
    //   962: invokevirtual m_5618_ : (F)V
    //   965: aload #18
    //   967: aload #18
    //   969: invokevirtual m_146908_ : ()F
    //   972: invokevirtual m_5616_ : (F)V
    //   975: aload #18
    //   977: aload #18
    //   979: invokevirtual m_146908_ : ()F
    //   982: putfield f_19859_ : F
    //   985: aload #18
    //   987: aload #18
    //   989: invokevirtual m_146909_ : ()F
    //   992: putfield f_19860_ : F
    //   995: aload #18
    //   997: instanceof net/minecraft/world/entity/LivingEntity
    //   1000: ifeq -> 1030
    //   1003: aload #18
    //   1005: checkcast net/minecraft/world/entity/LivingEntity
    //   1008: astore #19
    //   1010: aload #19
    //   1012: aload #19
    //   1014: invokevirtual m_146908_ : ()F
    //   1017: putfield f_20884_ : F
    //   1020: aload #19
    //   1022: aload #19
    //   1024: invokevirtual m_146908_ : ()F
    //   1027: putfield f_20886_ : F
    //   1030: aload #17
    //   1032: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1035: ldc_w 'OWNER_UUID'
    //   1038: aload_1
    //   1039: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1042: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1045: aload #17
    //   1047: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1050: ldc_w 'friend_num'
    //   1053: aload_1
    //   1054: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1057: ldc_w 'friend_num'
    //   1060: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1063: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1066: aload #17
    //   1068: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1071: ldc_w 'friend_num_worker'
    //   1074: aload_1
    //   1075: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1078: ldc_w 'friend_num'
    //   1081: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1084: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1087: aload #17
    //   1089: instanceof net/minecraft/world/entity/LivingEntity
    //   1092: ifeq -> 1173
    //   1095: aload #17
    //   1097: checkcast net/minecraft/world/entity/LivingEntity
    //   1100: astore #18
    //   1102: aload #18
    //   1104: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1107: invokevirtual m_5776_ : ()Z
    //   1110: ifne -> 1173
    //   1113: aload #18
    //   1115: new net/minecraft/world/effect/MobEffectInstance
    //   1118: dup
    //   1119: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1122: ldc_w 2147483647
    //   1125: aload_1
    //   1126: instanceof net/minecraft/world/entity/LivingEntity
    //   1129: ifeq -> 1163
    //   1132: aload_1
    //   1133: checkcast net/minecraft/world/entity/LivingEntity
    //   1136: astore #19
    //   1138: aload #19
    //   1140: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1143: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1146: ifeq -> 1163
    //   1149: aload #19
    //   1151: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1154: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1157: invokevirtual m_19564_ : ()I
    //   1160: goto -> 1164
    //   1163: iconst_0
    //   1164: iconst_0
    //   1165: iconst_0
    //   1166: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1169: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1172: pop
    //   1173: aload #17
    //   1175: instanceof net/minecraft/world/entity/LivingEntity
    //   1178: ifeq -> 1259
    //   1181: aload #17
    //   1183: checkcast net/minecraft/world/entity/LivingEntity
    //   1186: astore #18
    //   1188: aload #18
    //   1190: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1193: invokevirtual m_5776_ : ()Z
    //   1196: ifne -> 1259
    //   1199: aload #18
    //   1201: new net/minecraft/world/effect/MobEffectInstance
    //   1204: dup
    //   1205: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1208: ldc_w 2147483647
    //   1211: aload_1
    //   1212: instanceof net/minecraft/world/entity/LivingEntity
    //   1215: ifeq -> 1249
    //   1218: aload_1
    //   1219: checkcast net/minecraft/world/entity/LivingEntity
    //   1222: astore #19
    //   1224: aload #19
    //   1226: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1229: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1232: ifeq -> 1249
    //   1235: aload #19
    //   1237: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1240: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1243: invokevirtual m_19564_ : ()I
    //   1246: goto -> 1250
    //   1249: iconst_0
    //   1250: iconst_0
    //   1251: iconst_0
    //   1252: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1255: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1258: pop
    //   1259: aload #17
    //   1261: instanceof net/minecraft/world/entity/LivingEntity
    //   1264: ifeq -> 1349
    //   1267: aload #17
    //   1269: checkcast net/minecraft/world/entity/LivingEntity
    //   1272: astore #18
    //   1274: aload #18
    //   1276: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1279: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1282: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1285: ifeq -> 1349
    //   1288: aload #18
    //   1290: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1293: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1296: aload #17
    //   1298: instanceof net/minecraft/world/entity/LivingEntity
    //   1301: ifeq -> 1339
    //   1304: aload #17
    //   1306: checkcast net/minecraft/world/entity/LivingEntity
    //   1309: astore #19
    //   1311: aload #19
    //   1313: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1316: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1319: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1322: ifeq -> 1339
    //   1325: aload #19
    //   1327: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1330: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1333: invokevirtual m_22115_ : ()D
    //   1336: goto -> 1340
    //   1339: dconst_0
    //   1340: dload_2
    //   1341: ldc2_w 4.0
    //   1344: dmul
    //   1345: dadd
    //   1346: invokevirtual m_22100_ : (D)V
    //   1349: aload #17
    //   1351: instanceof net/minecraft/world/entity/LivingEntity
    //   1354: ifeq -> 1437
    //   1357: aload #17
    //   1359: checkcast net/minecraft/world/entity/LivingEntity
    //   1362: astore #18
    //   1364: aload #18
    //   1366: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1369: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22279_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1372: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1375: ifeq -> 1437
    //   1378: aload #18
    //   1380: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22279_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1383: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1386: aload #17
    //   1388: instanceof net/minecraft/world/entity/LivingEntity
    //   1391: ifeq -> 1429
    //   1394: aload #17
    //   1396: checkcast net/minecraft/world/entity/LivingEntity
    //   1399: astore #19
    //   1401: aload #19
    //   1403: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1406: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22279_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1409: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1412: ifeq -> 1429
    //   1415: aload #19
    //   1417: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22279_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1420: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1423: invokevirtual m_22115_ : ()D
    //   1426: goto -> 1430
    //   1429: dconst_0
    //   1430: ldc2_w 0.02
    //   1433: dadd
    //   1434: invokevirtual m_22100_ : (D)V
    //   1437: aload #17
    //   1439: instanceof net/minecraft/world/entity/LivingEntity
    //   1442: ifeq -> 1531
    //   1445: aload #17
    //   1447: checkcast net/minecraft/world/entity/LivingEntity
    //   1450: astore #18
    //   1452: aload #18
    //   1454: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1457: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1460: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1463: ifeq -> 1531
    //   1466: aload #18
    //   1468: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1471: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1474: aload #17
    //   1476: instanceof net/minecraft/world/entity/LivingEntity
    //   1479: ifeq -> 1517
    //   1482: aload #17
    //   1484: checkcast net/minecraft/world/entity/LivingEntity
    //   1487: astore #19
    //   1489: aload #19
    //   1491: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1494: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1497: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1500: ifeq -> 1517
    //   1503: aload #19
    //   1505: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1508: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1511: invokevirtual m_22115_ : ()D
    //   1514: goto -> 1518
    //   1517: dconst_0
    //   1518: dload_2
    //   1519: ldc2_w 3.0
    //   1522: dmul
    //   1523: ldc2_w 0.5
    //   1526: dmul
    //   1527: dadd
    //   1528: invokevirtual m_22100_ : (D)V
    //   1531: aload #17
    //   1533: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1536: ldc_w 'JujutsuSorcerer'
    //   1539: aload_1
    //   1540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1543: ldc_w 'JujutsuSorcerer'
    //   1546: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1549: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1552: aload #17
    //   1554: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1557: ldc_w 'CurseUser'
    //   1560: aload_1
    //   1561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1564: ldc_w 'CurseUser'
    //   1567: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1570: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1573: aload #17
    //   1575: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1578: ldc_w 'Player'
    //   1581: iload #14
    //   1583: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1586: aload #17
    //   1588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1591: ldc_w 'Shikigami'
    //   1594: iconst_1
    //   1595: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1598: iload #15
    //   1600: ifeq -> 1639
    //   1603: aload #17
    //   1605: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1608: ldc_w 'TARGET_UUID'
    //   1611: aload_1
    //   1612: instanceof net/minecraft/world/entity/Mob
    //   1615: ifeq -> 1632
    //   1618: aload_1
    //   1619: checkcast net/minecraft/world/entity/Mob
    //   1622: astore #18
    //   1624: aload #18
    //   1626: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1629: goto -> 1633
    //   1632: aconst_null
    //   1633: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1636: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1639: aload #16
    //   1641: aload #17
    //   1643: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1646: pop
    //   1647: aload_0
    //   1648: instanceof net/minecraft/server/level/ServerLevel
    //   1651: ifeq -> 1687
    //   1654: aload_0
    //   1655: checkcast net/minecraft/server/level/ServerLevel
    //   1658: astore #16
    //   1660: aload #16
    //   1662: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1665: dload #8
    //   1667: dload #10
    //   1669: dload #12
    //   1671: bipush #20
    //   1673: ldc2_w 0.5
    //   1676: ldc2_w 0.5
    //   1679: ldc2_w 0.5
    //   1682: dconst_0
    //   1683: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1686: pop
    //   1687: aload_0
    //   1688: instanceof net/minecraft/world/level/Level
    //   1691: ifeq -> 1798
    //   1694: aload_0
    //   1695: checkcast net/minecraft/world/level/Level
    //   1698: astore #16
    //   1700: aload #16
    //   1702: invokevirtual m_5776_ : ()Z
    //   1705: ifne -> 1756
    //   1708: aload #16
    //   1710: aconst_null
    //   1711: dload #8
    //   1713: dload #10
    //   1715: dload #12
    //   1717: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1720: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1723: new net/minecraft/resources/ResourceLocation
    //   1726: dup
    //   1727: ldc_w 'ambient.cave'
    //   1730: invokespecial <init> : (Ljava/lang/String;)V
    //   1733: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1738: checkcast net/minecraft/sounds/SoundEvent
    //   1741: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1744: ldc_w 0.1
    //   1747: ldc_w 0.5
    //   1750: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1753: goto -> 1798
    //   1756: aload #16
    //   1758: dload #8
    //   1760: dload #10
    //   1762: dload #12
    //   1764: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1767: new net/minecraft/resources/ResourceLocation
    //   1770: dup
    //   1771: ldc_w 'ambient.cave'
    //   1774: invokespecial <init> : (Ljava/lang/String;)V
    //   1777: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1782: checkcast net/minecraft/sounds/SoundEvent
    //   1785: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1788: ldc_w 0.1
    //   1791: ldc_w 0.5
    //   1794: iconst_0
    //   1795: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1798: aload_1
    //   1799: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1802: ldc_w 'skill'
    //   1805: dconst_0
    //   1806: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1809: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 4
    //   #30	-> 5
    //   #31	-> 7
    //   #32	-> 10
    //   #33	-> 13
    //   #34	-> 16
    //   #35	-> 19
    //   #36	-> 22
    //   #37	-> 25
    //   #38	-> 28
    //   #39	-> 48
    //   #40	-> 54
    //   #41	-> 105
    //   #42	-> 129
    //   #43	-> 151
    //   #44	-> 165
    //   #45	-> 178
    //   #46	-> 187
    //   #47	-> 200
    //   #48	-> 213
    //   #49	-> 226
    //   #50	-> 274
    //   #51	-> 283
    //   #52	-> 289
    //   #53	-> 302
    //   #54	-> 311
    //   #55	-> 341
    //   #57	-> 355
    //   #58	-> 366
    //   #60	-> 396
    //   #61	-> 409
    //   #62	-> 441
    //   #63	-> 446
    //   #64	-> 465
    //   #66	-> 471
    //   #67	-> 475
    //   #68	-> 494
    //   #69	-> 545
    //   #68	-> 573
    //   #73	-> 577
    //   #74	-> 581
    //   #75	-> 587
    //   #76	-> 593
    //   #77	-> 603
    //   #78	-> 613
    //   #79	-> 623
    //   #80	-> 633
    //   #81	-> 648
    //   #82	-> 658
    //   #85	-> 668
    //   #86	-> 697
    //   #87	-> 710
    //   #88	-> 725
    //   #89	-> 733
    //   #90	-> 745
    //   #50	-> 753
    //   #94	-> 762
    //   #95	-> 778
    //   #96	-> 819
    //   #97	-> 831
    //   #98	-> 842
    //   #99	-> 853
    //   #100	-> 864
    //   #101	-> 877
    //   #102	-> 909
    //   #103	-> 914
    //   #105	-> 933
    //   #106	-> 937
    //   #107	-> 946
    //   #108	-> 955
    //   #109	-> 965
    //   #110	-> 975
    //   #111	-> 985
    //   #112	-> 995
    //   #113	-> 1010
    //   #114	-> 1020
    //   #117	-> 1030
    //   #118	-> 1045
    //   #119	-> 1066
    //   #120	-> 1087
    //   #121	-> 1113
    //   #122	-> 1125
    //   #121	-> 1169
    //   #123	-> 1173
    //   #124	-> 1199
    //   #125	-> 1211
    //   #124	-> 1255
    //   #126	-> 1259
    //   #127	-> 1288
    //   #128	-> 1296
    //   #130	-> 1349
    //   #131	-> 1378
    //   #132	-> 1386
    //   #131	-> 1434
    //   #134	-> 1437
    //   #135	-> 1466
    //   #136	-> 1474
    //   #135	-> 1528
    //   #138	-> 1531
    //   #139	-> 1552
    //   #140	-> 1573
    //   #141	-> 1586
    //   #142	-> 1598
    //   #143	-> 1603
    //   #145	-> 1639
    //   #148	-> 1647
    //   #149	-> 1660
    //   #150	-> 1687
    //   #151	-> 1700
    //   #152	-> 1708
    //   #154	-> 1756
    //   #157	-> 1798
    //   #159	-> 1809
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   67	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   118	33	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   178	9	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   241	25	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   475	102	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   648	20	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   581	87	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   683	27	19	_livingEntity27	Lnet/minecraft/world/entity/LivingEntity;
    //   725	8	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   441	312	18	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   409	344	17	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   277	482	16	index0	I
    //   791	26	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1010	20	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   937	93	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   1138	25	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1102	71	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1224	25	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1188	71	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1311	28	19	_livingEntity58	Lnet/minecraft/world/entity/LivingEntity;
    //   1274	75	18	_livingEntity60	Lnet/minecraft/world/entity/LivingEntity;
    //   1401	28	19	_livingEntity62	Lnet/minecraft/world/entity/LivingEntity;
    //   1364	73	18	_livingEntity64	Lnet/minecraft/world/entity/LivingEntity;
    //   1489	28	19	_livingEntity66	Lnet/minecraft/world/entity/LivingEntity;
    //   1452	79	18	_livingEntity68	Lnet/minecraft/world/entity/LivingEntity;
    //   1624	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   909	738	17	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   877	770	16	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1660	27	16	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1700	98	16	_level	Lnet/minecraft/world/level/Level;
    //   0	1810	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1810	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1803	2	strength	D
    //   10	1800	4	HP	D
    //   13	1797	6	loop_num	D
    //   16	1794	8	x_pos	D
    //   19	1791	10	y_pos	D
    //   22	1788	12	z_pos	D
    //   25	1785	14	player	Z
    //   28	1782	15	target	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueKillerProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */