package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class DismantleProcedure {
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
    //   15: iconst_0
    //   16: istore #11
    //   18: dconst_0
    //   19: dstore #12
    //   21: dconst_0
    //   22: dstore #14
    //   24: dconst_0
    //   25: dstore #16
    //   27: dconst_0
    //   28: dstore #18
    //   30: dconst_0
    //   31: dstore #20
    //   33: dconst_0
    //   34: dstore #22
    //   36: dconst_0
    //   37: dstore #24
    //   39: dconst_0
    //   40: dstore #26
    //   42: dconst_0
    //   43: dstore #28
    //   45: dconst_0
    //   46: dstore #30
    //   48: dconst_0
    //   49: dstore #32
    //   51: aload #7
    //   53: instanceof net/minecraft/world/entity/Mob
    //   56: ifeq -> 74
    //   59: aload #7
    //   61: checkcast net/minecraft/world/entity/Mob
    //   64: astore #34
    //   66: aload #34
    //   68: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   71: goto -> 75
    //   74: aconst_null
    //   75: astore #8
    //   77: aload #7
    //   79: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   82: ldc 'cnt1'
    //   84: aload #7
    //   86: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   89: ldc 'cnt1'
    //   91: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   94: dconst_1
    //   95: dadd
    //   96: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   99: aload #7
    //   101: instanceof net/minecraft/world/entity/player/Player
    //   104: ifeq -> 170
    //   107: aload #7
    //   109: instanceof net/minecraft/server/level/ServerPlayer
    //   112: ifeq -> 227
    //   115: aload #7
    //   117: checkcast net/minecraft/server/level/ServerPlayer
    //   120: astore #34
    //   122: aload #34
    //   124: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   127: instanceof net/minecraft/server/level/ServerLevel
    //   130: ifeq -> 227
    //   133: aload #34
    //   135: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   138: aload #34
    //   140: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   143: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   146: new net/minecraft/resources/ResourceLocation
    //   149: dup
    //   150: ldc 'jujutsucraft:skill_dismantle_cut_the_world'
    //   152: invokespecial <init> : (Ljava/lang/String;)V
    //   155: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   158: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   161: invokevirtual m_8193_ : ()Z
    //   164: ifeq -> 227
    //   167: goto -> 221
    //   170: aload #7
    //   172: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   175: ifeq -> 213
    //   178: aload #7
    //   180: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   183: ifeq -> 213
    //   186: aload #7
    //   188: checkcast net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   191: astore #35
    //   193: aload #35
    //   195: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   198: getstatic net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity.DATA_world_cut : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   201: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   204: checkcast java/lang/Boolean
    //   207: invokevirtual booleanValue : ()Z
    //   210: ifne -> 221
    //   213: aload #7
    //   215: instanceof net/mcreator/jujutsucraft/entity/SukunaPerfectEntity
    //   218: ifeq -> 227
    //   221: iconst_1
    //   222: istore #10
    //   224: goto -> 230
    //   227: iconst_0
    //   228: istore #10
    //   230: aload #8
    //   232: instanceof net/minecraft/world/entity/LivingEntity
    //   235: ifeq -> 566
    //   238: iload #10
    //   240: ifeq -> 291
    //   243: aload #7
    //   245: instanceof net/minecraft/world/entity/LivingEntity
    //   248: ifeq -> 291
    //   251: aload #7
    //   253: checkcast net/minecraft/world/entity/LivingEntity
    //   256: astore #34
    //   258: aload #34
    //   260: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   263: invokevirtual m_5776_ : ()Z
    //   266: ifne -> 291
    //   269: aload #34
    //   271: new net/minecraft/world/effect/MobEffectInstance
    //   274: dup
    //   275: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   278: bipush #10
    //   280: bipush #9
    //   282: iconst_0
    //   283: iconst_0
    //   284: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   287: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   290: pop
    //   291: aload #7
    //   293: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   296: new net/minecraft/world/phys/Vec3
    //   299: dup
    //   300: aload #8
    //   302: invokevirtual m_20185_ : ()D
    //   305: aload #8
    //   307: invokevirtual m_20186_ : ()D
    //   310: aload #8
    //   312: invokevirtual m_20206_ : ()F
    //   315: f2d
    //   316: ldc2_w 0.5
    //   319: dmul
    //   320: dadd
    //   321: aload #8
    //   323: invokevirtual m_20189_ : ()D
    //   326: invokespecial <init> : (DDD)V
    //   329: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   332: aload #7
    //   334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   337: ldc 'PRESS_Z'
    //   339: iconst_0
    //   340: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   343: aload_0
    //   344: aload #7
    //   346: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   349: ldc2_w 6.0
    //   352: dcmpl
    //   353: ifle -> 425
    //   356: aload #8
    //   358: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   361: ldc 'skill'
    //   363: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   366: dconst_0
    //   367: dcmpl
    //   368: ifeq -> 414
    //   371: aload #8
    //   373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   376: ldc 'skill'
    //   378: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   381: dconst_0
    //   382: dcmpl
    //   383: ifeq -> 399
    //   386: aload #8
    //   388: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   391: ldc 'attack'
    //   393: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   396: ifne -> 414
    //   399: aload #8
    //   401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   404: ldc 'Damage'
    //   406: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   409: dconst_0
    //   410: dcmpl
    //   411: ifne -> 425
    //   414: aload #7
    //   416: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   419: ldc 'PRESS_Z'
    //   421: iconst_1
    //   422: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   425: iload #10
    //   427: ifeq -> 538
    //   430: aload #8
    //   432: instanceof net/minecraft/world/entity/LivingEntity
    //   435: ifeq -> 538
    //   438: aload #8
    //   440: checkcast net/minecraft/world/entity/LivingEntity
    //   443: astore #34
    //   445: aload #34
    //   447: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   450: invokevirtual get : ()Ljava/lang/Object;
    //   453: checkcast net/minecraft/world/effect/MobEffect
    //   456: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   459: ifeq -> 538
    //   462: aload #7
    //   464: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   467: ldc 'flag_dismantle'
    //   469: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   472: ifne -> 538
    //   475: aload #7
    //   477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   480: ldc 'flag_dismantle'
    //   482: iconst_1
    //   483: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   486: aload #7
    //   488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   491: ldc 'cnt6'
    //   493: ldc2_w 5.0
    //   496: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   499: aload #8
    //   501: instanceof net/minecraft/world/entity/LivingEntity
    //   504: ifeq -> 538
    //   507: aload #8
    //   509: invokevirtual m_20185_ : ()D
    //   512: aload #8
    //   514: invokevirtual m_20186_ : ()D
    //   517: aload #8
    //   519: invokevirtual m_20206_ : ()F
    //   522: f2d
    //   523: ldc2_w 0.5
    //   526: dmul
    //   527: dadd
    //   528: aload #8
    //   530: invokevirtual m_20189_ : ()D
    //   533: aload #7
    //   535: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   538: aload #7
    //   540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   543: ldc 'cnt6'
    //   545: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   548: ldc2_w 5.0
    //   551: dcmpl
    //   552: iflt -> 566
    //   555: aload #7
    //   557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   560: ldc 'PRESS_Z'
    //   562: iconst_0
    //   563: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   566: aload #7
    //   568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   571: ldc 'cnt7'
    //   573: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   576: dconst_0
    //   577: dcmpl
    //   578: ifne -> 695
    //   581: aload #7
    //   583: instanceof net/minecraft/world/entity/player/Player
    //   586: ifeq -> 600
    //   589: aload #7
    //   591: invokevirtual m_6144_ : ()Z
    //   594: ifeq -> 624
    //   597: goto -> 610
    //   600: invokestatic random : ()D
    //   603: ldc2_w 0.5
    //   606: dcmpg
    //   607: ifge -> 624
    //   610: aload #7
    //   612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   615: ldc 'cnt7'
    //   617: dconst_1
    //   618: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   621: goto -> 637
    //   624: aload #7
    //   626: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   629: ldc 'cnt7'
    //   631: ldc2_w 2.0
    //   634: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   637: aload #8
    //   639: instanceof net/minecraft/world/entity/LivingEntity
    //   642: ifeq -> 695
    //   645: iload #10
    //   647: ifeq -> 695
    //   650: aload #8
    //   652: instanceof net/minecraft/world/entity/LivingEntity
    //   655: ifeq -> 695
    //   658: aload #8
    //   660: checkcast net/minecraft/world/entity/LivingEntity
    //   663: astore #34
    //   665: aload #34
    //   667: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   670: invokevirtual get : ()Ljava/lang/Object;
    //   673: checkcast net/minecraft/world/effect/MobEffect
    //   676: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   679: ifeq -> 695
    //   682: aload #7
    //   684: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   687: ldc 'cnt7'
    //   689: ldc2_w 2.0
    //   692: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   695: aload #7
    //   697: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   700: ldc 'cnt7'
    //   702: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   705: dconst_1
    //   706: dcmpl
    //   707: ifne -> 840
    //   710: aload #7
    //   712: instanceof net/minecraft/world/entity/LivingEntity
    //   715: ifeq -> 757
    //   718: aload #7
    //   720: checkcast net/minecraft/world/entity/LivingEntity
    //   723: astore #34
    //   725: aload #34
    //   727: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   730: invokevirtual m_5776_ : ()Z
    //   733: ifne -> 757
    //   736: aload #34
    //   738: new net/minecraft/world/effect/MobEffectInstance
    //   741: dup
    //   742: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   745: iconst_5
    //   746: bipush #6
    //   748: iconst_0
    //   749: iconst_0
    //   750: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   753: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   756: pop
    //   757: aload #7
    //   759: instanceof net/minecraft/world/entity/LivingEntity
    //   762: ifeq -> 819
    //   765: aload #7
    //   767: checkcast net/minecraft/world/entity/LivingEntity
    //   770: astore #34
    //   772: aload #34
    //   774: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   777: invokevirtual m_5776_ : ()Z
    //   780: ifne -> 819
    //   783: aload #34
    //   785: new net/minecraft/world/effect/MobEffectInstance
    //   788: dup
    //   789: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   792: invokevirtual get : ()Ljava/lang/Object;
    //   795: checkcast net/minecraft/world/effect/MobEffect
    //   798: aload #7
    //   800: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   803: ldc 'COOLDOWN_TICKS'
    //   805: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   808: d2i
    //   809: iconst_0
    //   810: iconst_0
    //   811: iconst_0
    //   812: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   815: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   818: pop
    //   819: aload #7
    //   821: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   824: ldc 'cnt6'
    //   826: ldc2_w -1.0
    //   829: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   832: ldc2_w 0.5
    //   835: dstore #18
    //   837: goto -> 1463
    //   840: aload #7
    //   842: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   845: ldc 'cnt1'
    //   847: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   850: dconst_1
    //   851: dcmpg
    //   852: ifgt -> 1460
    //   855: aload #7
    //   857: invokevirtual m_146908_ : ()F
    //   860: ldc_w 90.0
    //   863: fadd
    //   864: f2d
    //   865: invokestatic toRadians : (D)D
    //   868: dstore #24
    //   870: aload #7
    //   872: invokevirtual m_146909_ : ()F
    //   875: f2d
    //   876: invokestatic toRadians : (D)D
    //   879: dstore #14
    //   881: fconst_1
    //   882: aload #7
    //   884: invokevirtual m_20205_ : ()F
    //   887: fadd
    //   888: f2d
    //   889: dstore #12
    //   891: aload #7
    //   893: invokevirtual m_20185_ : ()D
    //   896: dload #24
    //   898: invokestatic cos : (D)D
    //   901: dload #14
    //   903: invokestatic cos : (D)D
    //   906: dmul
    //   907: dload #12
    //   909: dmul
    //   910: dadd
    //   911: dstore #20
    //   913: aload #7
    //   915: invokevirtual m_20186_ : ()D
    //   918: aload #7
    //   920: invokevirtual m_20206_ : ()F
    //   923: f2d
    //   924: ldc2_w 0.75
    //   927: dmul
    //   928: dadd
    //   929: dload #14
    //   931: invokestatic sin : (D)D
    //   934: ldc2_w -1.0
    //   937: dmul
    //   938: dload #12
    //   940: dmul
    //   941: dadd
    //   942: dstore #30
    //   944: aload #7
    //   946: invokevirtual m_20189_ : ()D
    //   949: dload #24
    //   951: invokestatic sin : (D)D
    //   954: dload #14
    //   956: invokestatic cos : (D)D
    //   959: dmul
    //   960: dload #12
    //   962: dmul
    //   963: dadd
    //   964: dstore #22
    //   966: aload #7
    //   968: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   971: ldc 'PRESS_Z'
    //   973: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   976: ifeq -> 1460
    //   979: aload #7
    //   981: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   984: ldc 'cnt1'
    //   986: dconst_0
    //   987: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   990: aload #7
    //   992: instanceof net/minecraft/world/entity/LivingEntity
    //   995: ifeq -> 1036
    //   998: aload #7
    //   1000: checkcast net/minecraft/world/entity/LivingEntity
    //   1003: astore #34
    //   1005: aload #34
    //   1007: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1010: invokevirtual m_5776_ : ()Z
    //   1013: ifne -> 1036
    //   1016: aload #34
    //   1018: new net/minecraft/world/effect/MobEffectInstance
    //   1021: dup
    //   1022: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1025: iconst_5
    //   1026: iconst_4
    //   1027: iconst_0
    //   1028: iconst_0
    //   1029: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1032: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1035: pop
    //   1036: aload #7
    //   1038: instanceof net/minecraft/world/entity/LivingEntity
    //   1041: ifeq -> 1098
    //   1044: aload #7
    //   1046: checkcast net/minecraft/world/entity/LivingEntity
    //   1049: astore #34
    //   1051: aload #34
    //   1053: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1056: invokevirtual m_5776_ : ()Z
    //   1059: ifne -> 1098
    //   1062: aload #34
    //   1064: new net/minecraft/world/effect/MobEffectInstance
    //   1067: dup
    //   1068: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1071: invokevirtual get : ()Ljava/lang/Object;
    //   1074: checkcast net/minecraft/world/effect/MobEffect
    //   1077: aload #7
    //   1079: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1082: ldc 'COOLDOWN_TICKS'
    //   1084: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1087: d2i
    //   1088: iconst_0
    //   1089: iconst_0
    //   1090: iconst_0
    //   1091: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1094: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1097: pop
    //   1098: aload #7
    //   1100: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1103: ldc 'cnt6'
    //   1105: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1108: ldc2_w 3.0
    //   1111: dcmpg
    //   1112: ifge -> 1318
    //   1115: aload #7
    //   1117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1120: ldc_w 'cnt5'
    //   1123: aload #7
    //   1125: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1128: ldc_w 'cnt5'
    //   1131: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1134: dconst_1
    //   1135: dadd
    //   1136: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1139: aload #7
    //   1141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1144: ldc_w 'cnt5'
    //   1147: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1150: ldc2_w 20.0
    //   1153: dcmpl
    //   1154: ifle -> 1426
    //   1157: aload #7
    //   1159: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1162: ldc_w 'cnt5'
    //   1165: dconst_0
    //   1166: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1169: aload #7
    //   1171: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1174: ldc 'cnt6'
    //   1176: aload #7
    //   1178: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1181: ldc 'cnt6'
    //   1183: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1186: dconst_1
    //   1187: dadd
    //   1188: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1191: aload #7
    //   1193: instanceof net/minecraft/world/entity/player/Player
    //   1196: ifeq -> 1255
    //   1199: aload #7
    //   1201: checkcast net/minecraft/world/entity/player/Player
    //   1204: astore #34
    //   1206: aload #34
    //   1208: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1211: invokevirtual m_5776_ : ()Z
    //   1214: ifne -> 1255
    //   1217: aload #34
    //   1219: aload #7
    //   1221: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1224: ldc 'cnt6'
    //   1226: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1229: invokestatic round : (D)J
    //   1232: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   1237: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1240: invokevirtual getString : ()Ljava/lang/String;
    //   1243: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   1248: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1251: iconst_0
    //   1252: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   1255: aload #7
    //   1257: instanceof net/minecraft/world/entity/player/Player
    //   1260: ifeq -> 1426
    //   1263: aload #7
    //   1265: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1268: aconst_null
    //   1269: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1272: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1275: dup
    //   1276: invokespecial <init> : ()V
    //   1279: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1282: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1285: getfield PlayerCursePowerChange : D
    //   1288: ldc2_w 30.0
    //   1291: dsub
    //   1292: dstore #34
    //   1294: aload #7
    //   1296: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1299: aconst_null
    //   1300: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1303: dload #34
    //   1305: aload #7
    //   1307: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1312: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1315: goto -> 1426
    //   1318: aload #7
    //   1320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1323: ldc 'cnt6'
    //   1325: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1328: ldc2_w 5.0
    //   1331: dcmpg
    //   1332: ifge -> 1426
    //   1335: aload #7
    //   1337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1340: ldc 'cnt6'
    //   1342: ldc2_w 5.0
    //   1345: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1348: aload_0
    //   1349: instanceof net/minecraft/world/level/Level
    //   1352: ifeq -> 1386
    //   1355: aload_0
    //   1356: checkcast net/minecraft/world/level/Level
    //   1359: astore #34
    //   1361: aload #34
    //   1363: invokevirtual m_5776_ : ()Z
    //   1366: ifne -> 1386
    //   1369: aload #34
    //   1371: aconst_null
    //   1372: dload #20
    //   1374: dload #30
    //   1376: dload #22
    //   1378: fconst_0
    //   1379: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1382: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1385: pop
    //   1386: aload_0
    //   1387: instanceof net/minecraft/server/level/ServerLevel
    //   1390: ifeq -> 1426
    //   1393: aload_0
    //   1394: checkcast net/minecraft/server/level/ServerLevel
    //   1397: astore #34
    //   1399: aload #34
    //   1401: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1404: dload #20
    //   1406: dload #30
    //   1408: dload #22
    //   1410: bipush #20
    //   1412: ldc2_w 0.25
    //   1415: ldc2_w 0.25
    //   1418: ldc2_w 0.25
    //   1421: dconst_1
    //   1422: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1425: pop
    //   1426: aload #7
    //   1428: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1431: ldc 'cnt6'
    //   1433: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1436: ldc2_w 5.0
    //   1439: dcmpl
    //   1440: iflt -> 1453
    //   1443: aload_0
    //   1444: aload #7
    //   1446: dconst_1
    //   1447: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1450: goto -> 1460
    //   1453: aload_0
    //   1454: aload #7
    //   1456: dconst_0
    //   1457: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1460: dconst_1
    //   1461: dstore #18
    //   1463: aload #7
    //   1465: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1468: ldc 'cnt1'
    //   1470: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1473: dconst_0
    //   1474: dcmpl
    //   1475: ifne -> 1567
    //   1478: iload #10
    //   1480: ifeq -> 1567
    //   1483: aload #7
    //   1485: instanceof net/minecraft/world/entity/LivingEntity
    //   1488: ifeq -> 1561
    //   1491: aload #7
    //   1493: checkcast net/minecraft/world/entity/LivingEntity
    //   1496: astore #34
    //   1498: aload #34
    //   1500: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1503: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1506: invokevirtual get : ()Ljava/lang/Object;
    //   1509: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1512: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1515: ifeq -> 1561
    //   1518: aload #34
    //   1520: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1523: invokevirtual get : ()Ljava/lang/Object;
    //   1526: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1529: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1532: aload #7
    //   1534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1537: ldc 'cnt6'
    //   1539: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1542: ldc2_w 5.0
    //   1545: dcmpl
    //   1546: iflt -> 1555
    //   1549: sipush #207
    //   1552: goto -> 1557
    //   1555: bipush #120
    //   1557: i2d
    //   1558: invokevirtual m_22100_ : (D)V
    //   1561: aload_0
    //   1562: aload #7
    //   1564: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1567: dconst_1
    //   1568: aload #7
    //   1570: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1573: ldc 'cnt6'
    //   1575: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1578: ldc2_w 0.2
    //   1581: dmul
    //   1582: dadd
    //   1583: dstore #26
    //   1585: aload #7
    //   1587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1590: ldc 'cnt1'
    //   1592: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1595: dconst_1
    //   1596: dcmpl
    //   1597: ifne -> 1641
    //   1600: aload #7
    //   1602: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1605: ldc 'cnt7'
    //   1607: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1610: dconst_1
    //   1611: dcmpl
    //   1612: ifne -> 1641
    //   1615: aload #7
    //   1617: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1620: ldc 'cnt1'
    //   1622: aload #7
    //   1624: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1627: ldc 'cnt1'
    //   1629: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1632: ldc2_w 5.0
    //   1635: invokestatic max : (DD)D
    //   1638: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1641: aload #7
    //   1643: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1646: ldc 'cnt1'
    //   1648: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1651: ldc2_w 5.0
    //   1654: dcmpl
    //   1655: ifne -> 3403
    //   1658: invokestatic random : ()D
    //   1661: ldc2_w 0.5
    //   1664: dcmpg
    //   1665: ifge -> 1672
    //   1668: iconst_1
    //   1669: goto -> 1673
    //   1672: iconst_0
    //   1673: istore #9
    //   1675: aload #7
    //   1677: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1680: ldc 'cnt6'
    //   1682: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1685: ldc2_w 5.0
    //   1688: dcmpl
    //   1689: iflt -> 1700
    //   1692: iload #10
    //   1694: ifeq -> 1700
    //   1697: iconst_1
    //   1698: istore #11
    //   1700: aload #7
    //   1702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1705: ldc 'cnt6'
    //   1707: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1710: dconst_0
    //   1711: dcmpl
    //   1712: iflt -> 2270
    //   1715: aload_0
    //   1716: instanceof net/minecraft/world/level/Level
    //   1719: ifeq -> 1830
    //   1722: aload_0
    //   1723: checkcast net/minecraft/world/level/Level
    //   1726: astore #34
    //   1728: aload #34
    //   1730: invokevirtual m_5776_ : ()Z
    //   1733: ifne -> 1786
    //   1736: aload #34
    //   1738: aconst_null
    //   1739: dload_1
    //   1740: dload_3
    //   1741: dload #5
    //   1743: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1746: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1749: new net/minecraft/resources/ResourceLocation
    //   1752: dup
    //   1753: ldc_w 'jujutsucraft:sword_sweep'
    //   1756: invokespecial <init> : (Ljava/lang/String;)V
    //   1759: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1764: checkcast net/minecraft/sounds/SoundEvent
    //   1767: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1770: ldc2_w 0.5
    //   1773: dload #26
    //   1775: dmul
    //   1776: d2f
    //   1777: ldc_w 0.5
    //   1780: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1783: goto -> 1830
    //   1786: aload #34
    //   1788: dload_1
    //   1789: dload_3
    //   1790: dload #5
    //   1792: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1795: new net/minecraft/resources/ResourceLocation
    //   1798: dup
    //   1799: ldc_w 'jujutsucraft:sword_sweep'
    //   1802: invokespecial <init> : (Ljava/lang/String;)V
    //   1805: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1810: checkcast net/minecraft/sounds/SoundEvent
    //   1813: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1816: ldc2_w 0.5
    //   1819: dload #26
    //   1821: dmul
    //   1822: d2f
    //   1823: ldc_w 0.5
    //   1826: iconst_0
    //   1827: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1830: aload_0
    //   1831: instanceof net/minecraft/world/level/Level
    //   1834: ifeq -> 1945
    //   1837: aload_0
    //   1838: checkcast net/minecraft/world/level/Level
    //   1841: astore #34
    //   1843: aload #34
    //   1845: invokevirtual m_5776_ : ()Z
    //   1848: ifne -> 1901
    //   1851: aload #34
    //   1853: aconst_null
    //   1854: dload_1
    //   1855: dload_3
    //   1856: dload #5
    //   1858: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1861: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1864: new net/minecraft/resources/ResourceLocation
    //   1867: dup
    //   1868: ldc_w 'jujutsucraft:sword_sweep'
    //   1871: invokespecial <init> : (Ljava/lang/String;)V
    //   1874: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1879: checkcast net/minecraft/sounds/SoundEvent
    //   1882: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1885: ldc2_w 0.5
    //   1888: dload #26
    //   1890: dmul
    //   1891: d2f
    //   1892: ldc_w 0.75
    //   1895: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1898: goto -> 1945
    //   1901: aload #34
    //   1903: dload_1
    //   1904: dload_3
    //   1905: dload #5
    //   1907: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1910: new net/minecraft/resources/ResourceLocation
    //   1913: dup
    //   1914: ldc_w 'jujutsucraft:sword_sweep'
    //   1917: invokespecial <init> : (Ljava/lang/String;)V
    //   1920: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1925: checkcast net/minecraft/sounds/SoundEvent
    //   1928: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1931: ldc2_w 0.5
    //   1934: dload #26
    //   1936: dmul
    //   1937: d2f
    //   1938: ldc_w 0.75
    //   1941: iconst_0
    //   1942: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1945: aload_0
    //   1946: instanceof net/minecraft/world/level/Level
    //   1949: ifeq -> 2056
    //   1952: aload_0
    //   1953: checkcast net/minecraft/world/level/Level
    //   1956: astore #34
    //   1958: aload #34
    //   1960: invokevirtual m_5776_ : ()Z
    //   1963: ifne -> 2014
    //   1966: aload #34
    //   1968: aconst_null
    //   1969: dload_1
    //   1970: dload_3
    //   1971: dload #5
    //   1973: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1976: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1979: new net/minecraft/resources/ResourceLocation
    //   1982: dup
    //   1983: ldc_w 'jujutsucraft:sword_sweep'
    //   1986: invokespecial <init> : (Ljava/lang/String;)V
    //   1989: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1994: checkcast net/minecraft/sounds/SoundEvent
    //   1997: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2000: ldc2_w 0.5
    //   2003: dload #26
    //   2005: dmul
    //   2006: d2f
    //   2007: fconst_1
    //   2008: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2011: goto -> 2056
    //   2014: aload #34
    //   2016: dload_1
    //   2017: dload_3
    //   2018: dload #5
    //   2020: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2023: new net/minecraft/resources/ResourceLocation
    //   2026: dup
    //   2027: ldc_w 'jujutsucraft:sword_sweep'
    //   2030: invokespecial <init> : (Ljava/lang/String;)V
    //   2033: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2038: checkcast net/minecraft/sounds/SoundEvent
    //   2041: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2044: ldc2_w 0.5
    //   2047: dload #26
    //   2049: dmul
    //   2050: d2f
    //   2051: fconst_1
    //   2052: iconst_0
    //   2053: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2056: iload #10
    //   2058: ifne -> 2270
    //   2061: aload #7
    //   2063: instanceof net/minecraft/world/entity/LivingEntity
    //   2066: ifeq -> 2085
    //   2069: aload #7
    //   2071: checkcast net/minecraft/world/entity/LivingEntity
    //   2074: astore #34
    //   2076: aload #34
    //   2078: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2081: iconst_1
    //   2082: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   2085: iload #9
    //   2087: ifeq -> 2148
    //   2090: aload #7
    //   2092: instanceof net/minecraft/world/entity/LivingEntity
    //   2095: ifeq -> 2145
    //   2098: aload #7
    //   2100: checkcast net/minecraft/world/entity/LivingEntity
    //   2103: astore #34
    //   2105: aload #34
    //   2107: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2110: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2113: invokevirtual get : ()Ljava/lang/Object;
    //   2116: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2119: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2122: ifeq -> 2145
    //   2125: aload #34
    //   2127: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2130: invokevirtual get : ()Ljava/lang/Object;
    //   2133: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2136: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2139: ldc2_w 207.0
    //   2142: invokevirtual m_22100_ : (D)V
    //   2145: goto -> 2264
    //   2148: aload #7
    //   2150: instanceof net/minecraft/world/entity/LivingEntity
    //   2153: ifeq -> 2203
    //   2156: aload #7
    //   2158: checkcast net/minecraft/world/entity/LivingEntity
    //   2161: astore #34
    //   2163: aload #34
    //   2165: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2168: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2171: invokevirtual get : ()Ljava/lang/Object;
    //   2174: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2177: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2180: ifeq -> 2203
    //   2183: aload #34
    //   2185: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2188: invokevirtual get : ()Ljava/lang/Object;
    //   2191: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2194: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2197: ldc2_w -5.0
    //   2200: invokevirtual m_22100_ : (D)V
    //   2203: aload #7
    //   2205: instanceof net/minecraft/world/entity/LivingEntity
    //   2208: ifeq -> 2264
    //   2211: aload #7
    //   2213: checkcast net/minecraft/world/entity/LivingEntity
    //   2216: astore #34
    //   2218: aload #34
    //   2220: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2223: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2226: invokevirtual get : ()Ljava/lang/Object;
    //   2229: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2232: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2235: ifeq -> 2264
    //   2238: aload #34
    //   2240: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2243: invokevirtual get : ()Ljava/lang/Object;
    //   2246: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2249: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2252: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2255: iconst_0
    //   2256: iconst_1
    //   2257: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   2260: i2d
    //   2261: invokevirtual m_22100_ : (D)V
    //   2264: aload_0
    //   2265: aload #7
    //   2267: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2270: aload_0
    //   2271: instanceof net/minecraft/world/level/Level
    //   2274: ifeq -> 2369
    //   2277: aload_0
    //   2278: checkcast net/minecraft/world/level/Level
    //   2281: astore #34
    //   2283: aload #34
    //   2285: invokevirtual m_5776_ : ()Z
    //   2288: ifne -> 2333
    //   2291: aload #34
    //   2293: aconst_null
    //   2294: dload_1
    //   2295: dload_3
    //   2296: dload #5
    //   2298: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2301: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2304: new net/minecraft/resources/ResourceLocation
    //   2307: dup
    //   2308: ldc_w 'jujutsucraft:sword_sweep'
    //   2311: invokespecial <init> : (Ljava/lang/String;)V
    //   2314: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2319: checkcast net/minecraft/sounds/SoundEvent
    //   2322: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2325: fconst_2
    //   2326: fconst_2
    //   2327: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2330: goto -> 2369
    //   2333: aload #34
    //   2335: dload_1
    //   2336: dload_3
    //   2337: dload #5
    //   2339: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2342: new net/minecraft/resources/ResourceLocation
    //   2345: dup
    //   2346: ldc_w 'jujutsucraft:sword_sweep'
    //   2349: invokespecial <init> : (Ljava/lang/String;)V
    //   2352: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2357: checkcast net/minecraft/sounds/SoundEvent
    //   2360: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2363: fconst_2
    //   2364: fconst_2
    //   2365: iconst_0
    //   2366: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2369: aload #7
    //   2371: invokevirtual m_146908_ : ()F
    //   2374: ldc_w 90.0
    //   2377: fadd
    //   2378: f2d
    //   2379: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2382: ldc2_w -90.0
    //   2385: ldc2_w 90.0
    //   2388: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2391: dadd
    //   2392: invokestatic toRadians : (D)D
    //   2395: dstore #24
    //   2397: aload #7
    //   2399: invokevirtual m_146909_ : ()F
    //   2402: f2d
    //   2403: invokestatic toRadians : (D)D
    //   2406: dstore #32
    //   2408: ldc2_w 0.5
    //   2411: aload #7
    //   2413: invokevirtual m_20205_ : ()F
    //   2416: f2d
    //   2417: dmul
    //   2418: dstore #12
    //   2420: aload #7
    //   2422: invokevirtual m_20185_ : ()D
    //   2425: dload #24
    //   2427: invokestatic cos : (D)D
    //   2430: dload #32
    //   2432: invokestatic cos : (D)D
    //   2435: dmul
    //   2436: dload #12
    //   2438: dmul
    //   2439: dadd
    //   2440: dstore #20
    //   2442: aload #7
    //   2444: invokevirtual m_20186_ : ()D
    //   2447: aload #7
    //   2449: invokevirtual m_20206_ : ()F
    //   2452: f2d
    //   2453: ldc2_w 0.75
    //   2456: dmul
    //   2457: dadd
    //   2458: dload #32
    //   2460: invokestatic sin : (D)D
    //   2463: ldc2_w -1.0
    //   2466: dmul
    //   2467: dload #12
    //   2469: dmul
    //   2470: dadd
    //   2471: dstore #30
    //   2473: aload #7
    //   2475: invokevirtual m_20189_ : ()D
    //   2478: dload #24
    //   2480: invokestatic sin : (D)D
    //   2483: dload #32
    //   2485: invokestatic cos : (D)D
    //   2488: dmul
    //   2489: dload #12
    //   2491: dmul
    //   2492: dadd
    //   2493: dstore #22
    //   2495: bipush #30
    //   2497: aload #7
    //   2499: instanceof net/minecraft/world/entity/LivingEntity
    //   2502: ifeq -> 2537
    //   2505: aload #7
    //   2507: checkcast net/minecraft/world/entity/LivingEntity
    //   2510: astore #34
    //   2512: aload #34
    //   2514: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2517: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2520: ifeq -> 2537
    //   2523: aload #34
    //   2525: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2528: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2531: invokevirtual m_19564_ : ()I
    //   2534: goto -> 2538
    //   2537: iconst_0
    //   2538: bipush #7
    //   2540: imul
    //   2541: iadd
    //   2542: i2d
    //   2543: dload #26
    //   2545: dmul
    //   2546: dstore #16
    //   2548: ldc2_w 0.5
    //   2551: aload #7
    //   2553: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2556: dmul
    //   2557: dstore #28
    //   2559: aload_0
    //   2560: instanceof net/minecraft/server/level/ServerLevel
    //   2563: ifeq -> 3269
    //   2566: aload_0
    //   2567: checkcast net/minecraft/server/level/ServerLevel
    //   2570: astore #34
    //   2572: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.PROJECTILE_SLASH : Lnet/minecraftforge/registries/RegistryObject;
    //   2575: invokevirtual get : ()Ljava/lang/Object;
    //   2578: checkcast net/minecraft/world/entity/EntityType
    //   2581: aload #34
    //   2583: aconst_null
    //   2584: aconst_null
    //   2585: dload #20
    //   2587: dload #30
    //   2589: dload #22
    //   2591: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2594: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2597: iconst_0
    //   2598: iconst_0
    //   2599: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2602: astore #35
    //   2604: aload #35
    //   2606: ifnull -> 3269
    //   2609: aload #35
    //   2611: aload_0
    //   2612: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2617: invokeinterface m_188501_ : ()F
    //   2622: ldc_w 360.0
    //   2625: fmul
    //   2626: invokevirtual m_146922_ : (F)V
    //   2629: aload #7
    //   2631: aload #35
    //   2633: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2636: aload #35
    //   2638: astore #36
    //   2640: aload #36
    //   2642: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2645: invokevirtual m_5776_ : ()Z
    //   2648: ifne -> 2743
    //   2651: aload #36
    //   2653: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2656: ifnull -> 2743
    //   2659: aload #36
    //   2661: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2664: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2667: new net/minecraft/commands/CommandSourceStack
    //   2670: dup
    //   2671: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2674: aload #36
    //   2676: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2679: aload #36
    //   2681: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2684: aload #36
    //   2686: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2689: instanceof net/minecraft/server/level/ServerLevel
    //   2692: ifeq -> 2706
    //   2695: aload #36
    //   2697: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2700: checkcast net/minecraft/server/level/ServerLevel
    //   2703: goto -> 2707
    //   2706: aconst_null
    //   2707: iconst_4
    //   2708: aload #36
    //   2710: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2713: invokeinterface getString : ()Ljava/lang/String;
    //   2718: aload #36
    //   2720: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2723: aload #36
    //   2725: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2728: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2731: aload #36
    //   2733: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2736: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2739: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2742: pop
    //   2743: aload #35
    //   2745: astore #36
    //   2747: aload #36
    //   2749: aload #7
    //   2751: invokevirtual m_146908_ : ()F
    //   2754: invokevirtual m_146922_ : (F)V
    //   2757: aload #36
    //   2759: aload #7
    //   2761: invokevirtual m_146909_ : ()F
    //   2764: invokevirtual m_146926_ : (F)V
    //   2767: aload #36
    //   2769: aload #36
    //   2771: invokevirtual m_146908_ : ()F
    //   2774: invokevirtual m_5618_ : (F)V
    //   2777: aload #36
    //   2779: aload #36
    //   2781: invokevirtual m_146908_ : ()F
    //   2784: invokevirtual m_5616_ : (F)V
    //   2787: aload #36
    //   2789: aload #36
    //   2791: invokevirtual m_146908_ : ()F
    //   2794: putfield f_19859_ : F
    //   2797: aload #36
    //   2799: aload #36
    //   2801: invokevirtual m_146909_ : ()F
    //   2804: putfield f_19860_ : F
    //   2807: aload #36
    //   2809: instanceof net/minecraft/world/entity/LivingEntity
    //   2812: ifeq -> 2842
    //   2815: aload #36
    //   2817: checkcast net/minecraft/world/entity/LivingEntity
    //   2820: astore #37
    //   2822: aload #37
    //   2824: aload #37
    //   2826: invokevirtual m_146908_ : ()F
    //   2829: putfield f_20884_ : F
    //   2832: aload #37
    //   2834: aload #37
    //   2836: invokevirtual m_146908_ : ()F
    //   2839: putfield f_20886_ : F
    //   2842: aload #35
    //   2844: instanceof net/minecraft/world/entity/LivingEntity
    //   2847: ifeq -> 2884
    //   2850: aload #35
    //   2852: checkcast net/minecraft/world/entity/LivingEntity
    //   2855: astore #36
    //   2857: aload #36
    //   2859: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2862: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2865: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2868: ifeq -> 2884
    //   2871: aload #36
    //   2873: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2876: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2879: dload #16
    //   2881: invokevirtual m_22100_ : (D)V
    //   2884: aload #35
    //   2886: instanceof net/minecraft/world/entity/LivingEntity
    //   2889: ifeq -> 2907
    //   2892: aload #35
    //   2894: checkcast net/minecraft/world/entity/LivingEntity
    //   2897: astore #36
    //   2899: aload #36
    //   2901: dload #16
    //   2903: d2f
    //   2904: invokevirtual m_21153_ : (F)V
    //   2907: aload #35
    //   2909: instanceof net/minecraft/world/entity/LivingEntity
    //   2912: ifeq -> 2961
    //   2915: aload #35
    //   2917: checkcast net/minecraft/world/entity/LivingEntity
    //   2920: astore #36
    //   2922: aload #36
    //   2924: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2927: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2930: invokevirtual get : ()Ljava/lang/Object;
    //   2933: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2936: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2939: ifeq -> 2961
    //   2942: aload #36
    //   2944: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2947: invokevirtual get : ()Ljava/lang/Object;
    //   2950: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2953: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2956: dload #28
    //   2958: invokevirtual m_22100_ : (D)V
    //   2961: aload #35
    //   2963: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2966: ldc_w 'size'
    //   2969: dload #28
    //   2971: ldc2_w 5.0
    //   2974: dmul
    //   2975: dconst_1
    //   2976: ldc2_w 0.5
    //   2979: aload #7
    //   2981: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2984: ldc 'cnt6'
    //   2986: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2989: dmul
    //   2990: dadd
    //   2991: dmul
    //   2992: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2995: aload #35
    //   2997: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3000: ldc 'cnt6'
    //   3002: aload #7
    //   3004: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3007: ldc 'cnt6'
    //   3009: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3012: aload #7
    //   3014: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3017: ldc_w 'cnt8'
    //   3020: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3023: ldc2_w 0.025
    //   3026: dmul
    //   3027: dadd
    //   3028: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3031: aload #35
    //   3033: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3036: ldc_w 'x_power'
    //   3039: aload #7
    //   3041: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3044: getfield f_82479_ : D
    //   3047: ldc2_w 9.0
    //   3050: dmul
    //   3051: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3054: aload #35
    //   3056: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3059: ldc_w 'y_power'
    //   3062: aload #7
    //   3064: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3067: getfield f_82480_ : D
    //   3070: ldc2_w 9.0
    //   3073: dmul
    //   3074: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3077: aload #35
    //   3079: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3082: ldc_w 'z_power'
    //   3085: aload #7
    //   3087: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3090: getfield f_82481_ : D
    //   3093: ldc2_w 9.0
    //   3096: dmul
    //   3097: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3100: iload #11
    //   3102: ifeq -> 3135
    //   3105: aload #35
    //   3107: instanceof net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   3110: ifeq -> 3135
    //   3113: aload #35
    //   3115: checkcast net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   3118: astore #36
    //   3120: aload #36
    //   3122: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   3125: getstatic net/mcreator/jujutsucraft/entity/ProjectileSlashEntity.DATA_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   3128: iconst_1
    //   3129: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   3132: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   3135: aload #7
    //   3137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3140: ldc 'cnt6'
    //   3142: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3145: dconst_0
    //   3146: dcmpl
    //   3147: iflt -> 3193
    //   3150: iload #9
    //   3152: ifeq -> 3174
    //   3155: aload #35
    //   3157: instanceof net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   3160: ifeq -> 3261
    //   3163: aload #35
    //   3165: ldc_w 'vertical1'
    //   3168: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   3171: goto -> 3261
    //   3174: aload #35
    //   3176: instanceof net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   3179: ifeq -> 3261
    //   3182: aload #35
    //   3184: ldc_w 'idle1'
    //   3187: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   3190: goto -> 3261
    //   3193: iload #9
    //   3195: ifeq -> 3231
    //   3198: aload #35
    //   3200: instanceof net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   3203: ifeq -> 3261
    //   3206: aload #35
    //   3208: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3211: iconst_1
    //   3212: iconst_5
    //   3213: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   3216: i2f
    //   3217: invokestatic round : (F)I
    //   3220: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   3225: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   3228: goto -> 3261
    //   3231: aload #35
    //   3233: instanceof net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   3236: ifeq -> 3261
    //   3239: aload #35
    //   3241: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3244: iconst_1
    //   3245: iconst_5
    //   3246: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   3249: i2f
    //   3250: invokestatic round : (F)I
    //   3253: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   3258: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   3261: aload #34
    //   3263: aload #35
    //   3265: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   3268: pop
    //   3269: aload #7
    //   3271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3274: ldc 'cnt7'
    //   3276: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3279: dconst_1
    //   3280: dcmpl
    //   3281: ifne -> 3403
    //   3284: aload #8
    //   3286: instanceof net/minecraft/world/entity/LivingEntity
    //   3289: ifeq -> 3303
    //   3292: aload #7
    //   3294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3297: ldc 'PRESS_Z'
    //   3299: iconst_1
    //   3300: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3303: aload #7
    //   3305: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3308: ldc 'PRESS_Z'
    //   3310: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3313: ifeq -> 3334
    //   3316: aload #7
    //   3318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3321: ldc_w 'cnt8'
    //   3324: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3327: ldc2_w 16.0
    //   3330: dcmpg
    //   3331: iflt -> 3352
    //   3334: aload #7
    //   3336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3339: ldc_w 'cnt8'
    //   3342: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3345: ldc2_w 8.0
    //   3348: dcmpg
    //   3349: ifge -> 3392
    //   3352: aload #7
    //   3354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3357: ldc 'cnt1'
    //   3359: ldc2_w 3.0
    //   3362: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3365: aload #7
    //   3367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3370: ldc_w 'cnt8'
    //   3373: aload #7
    //   3375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3378: ldc_w 'cnt8'
    //   3381: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3384: dconst_1
    //   3385: dadd
    //   3386: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3389: goto -> 3403
    //   3392: aload #7
    //   3394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3397: ldc 'skill'
    //   3399: dconst_0
    //   3400: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3403: aload #7
    //   3405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3408: ldc 'cnt1'
    //   3410: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3413: ldc2_w 10.0
    //   3416: dcmpl
    //   3417: ifle -> 3431
    //   3420: aload #7
    //   3422: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3425: ldc 'skill'
    //   3427: dconst_0
    //   3428: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3431: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #40	-> 0
    //   #41	-> 5
    //   #42	-> 6
    //   #43	-> 9
    //   #44	-> 12
    //   #45	-> 15
    //   #46	-> 18
    //   #47	-> 21
    //   #48	-> 24
    //   #49	-> 27
    //   #50	-> 30
    //   #51	-> 33
    //   #52	-> 36
    //   #53	-> 39
    //   #54	-> 42
    //   #55	-> 45
    //   #56	-> 48
    //   #57	-> 51
    //   #58	-> 77
    //   #59	-> 99
    //   #60	-> 115
    //   #61	-> 135
    //   #62	-> 186
    //   #63	-> 221
    //   #65	-> 227
    //   #67	-> 230
    //   #68	-> 238
    //   #69	-> 243
    //   #70	-> 269
    //   #72	-> 291
    //   #73	-> 332
    //   #74	-> 343
    //   #75	-> 356
    //   #76	-> 401
    //   #77	-> 414
    //   #80	-> 425
    //   #81	-> 462
    //   #82	-> 475
    //   #83	-> 486
    //   #84	-> 499
    //   #85	-> 507
    //   #89	-> 538
    //   #90	-> 555
    //   #93	-> 566
    //   #94	-> 581
    //   #95	-> 610
    //   #97	-> 624
    //   #99	-> 637
    //   #100	-> 645
    //   #101	-> 682
    //   #105	-> 695
    //   #106	-> 710
    //   #107	-> 736
    //   #108	-> 757
    //   #109	-> 783
    //   #110	-> 819
    //   #111	-> 832
    //   #113	-> 840
    //   #114	-> 855
    //   #115	-> 870
    //   #116	-> 881
    //   #117	-> 891
    //   #118	-> 913
    //   #119	-> 944
    //   #120	-> 966
    //   #121	-> 979
    //   #122	-> 990
    //   #123	-> 1016
    //   #124	-> 1036
    //   #125	-> 1062
    //   #126	-> 1098
    //   #127	-> 1115
    //   #128	-> 1139
    //   #129	-> 1157
    //   #130	-> 1169
    //   #131	-> 1191
    //   #132	-> 1217
    //   #133	-> 1255
    //   #135	-> 1263
    //   #136	-> 1294
    //   #140	-> 1315
    //   #144	-> 1318
    //   #145	-> 1335
    //   #146	-> 1348
    //   #147	-> 1369
    //   #148	-> 1386
    //   #149	-> 1399
    //   #152	-> 1426
    //   #153	-> 1443
    //   #155	-> 1453
    //   #159	-> 1460
    //   #161	-> 1463
    //   #162	-> 1478
    //   #163	-> 1483
    //   #164	-> 1518
    //   #165	-> 1561
    //   #168	-> 1567
    //   #169	-> 1585
    //   #170	-> 1600
    //   #171	-> 1615
    //   #174	-> 1641
    //   #175	-> 1658
    //   #176	-> 1675
    //   #177	-> 1692
    //   #178	-> 1697
    //   #181	-> 1700
    //   #182	-> 1715
    //   #183	-> 1728
    //   #184	-> 1736
    //   #186	-> 1786
    //   #189	-> 1830
    //   #190	-> 1843
    //   #191	-> 1851
    //   #193	-> 1901
    //   #196	-> 1945
    //   #197	-> 1958
    //   #198	-> 1966
    //   #200	-> 2014
    //   #203	-> 2056
    //   #204	-> 2061
    //   #205	-> 2076
    //   #206	-> 2085
    //   #207	-> 2090
    //   #208	-> 2125
    //   #210	-> 2148
    //   #211	-> 2183
    //   #212	-> 2203
    //   #213	-> 2238
    //   #215	-> 2264
    //   #218	-> 2270
    //   #219	-> 2283
    //   #220	-> 2291
    //   #222	-> 2333
    //   #225	-> 2369
    //   #226	-> 2397
    //   #227	-> 2408
    //   #228	-> 2420
    //   #229	-> 2442
    //   #230	-> 2473
    //   #231	-> 2495
    //   #232	-> 2548
    //   #233	-> 2559
    //   #234	-> 2572
    //   #235	-> 2604
    //   #236	-> 2609
    //   #237	-> 2629
    //   #239	-> 2636
    //   #240	-> 2640
    //   #241	-> 2659
    //   #242	-> 2710
    //   #241	-> 2739
    //   #246	-> 2743
    //   #247	-> 2747
    //   #248	-> 2757
    //   #249	-> 2767
    //   #250	-> 2777
    //   #251	-> 2787
    //   #252	-> 2797
    //   #253	-> 2807
    //   #254	-> 2822
    //   #255	-> 2832
    //   #258	-> 2842
    //   #259	-> 2871
    //   #260	-> 2884
    //   #261	-> 2899
    //   #262	-> 2907
    //   #263	-> 2942
    //   #264	-> 2961
    //   #265	-> 2995
    //   #266	-> 3031
    //   #267	-> 3054
    //   #268	-> 3077
    //   #269	-> 3100
    //   #270	-> 3105
    //   #271	-> 3120
    //   #273	-> 3135
    //   #274	-> 3150
    //   #275	-> 3155
    //   #276	-> 3163
    //   #279	-> 3174
    //   #280	-> 3182
    //   #284	-> 3193
    //   #285	-> 3198
    //   #286	-> 3206
    //   #289	-> 3231
    //   #290	-> 3239
    //   #294	-> 3261
    //   #297	-> 3269
    //   #298	-> 3284
    //   #299	-> 3292
    //   #301	-> 3303
    //   #302	-> 3352
    //   #303	-> 3365
    //   #305	-> 3392
    //   #309	-> 3403
    //   #310	-> 3420
    //   #312	-> 3431
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   66	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   122	48	34	_plr4	Lnet/minecraft/server/level/ServerPlayer;
    //   193	20	35	_datEntL6	Lnet/mcreator/jujutsucraft/entity/SukunaFushiguroEntity;
    //   258	33	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   445	93	34	_livEnt21	Lnet/minecraft/world/entity/LivingEntity;
    //   665	30	34	_livEnt38	Lnet/minecraft/world/entity/LivingEntity;
    //   725	32	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   772	47	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1005	31	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1051	47	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1206	49	34	_player	Lnet/minecraft/world/entity/player/Player;
    //   1294	21	34	_setval	D
    //   1361	25	34	_level	Lnet/minecraft/world/level/Level;
    //   1399	27	34	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1498	63	34	_livingEntity76	Lnet/minecraft/world/entity/LivingEntity;
    //   1728	102	34	_level	Lnet/minecraft/world/level/Level;
    //   1843	102	34	_level	Lnet/minecraft/world/level/Level;
    //   1958	98	34	_level	Lnet/minecraft/world/level/Level;
    //   2076	9	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2105	40	34	_livingEntity89	Lnet/minecraft/world/entity/LivingEntity;
    //   2163	40	34	_livingEntity90	Lnet/minecraft/world/entity/LivingEntity;
    //   2218	46	34	_livingEntity92	Lnet/minecraft/world/entity/LivingEntity;
    //   2283	86	34	_level	Lnet/minecraft/world/level/Level;
    //   2512	25	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2640	103	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   2822	20	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2747	95	36	_ent	Lnet/minecraft/world/entity/Entity;
    //   2857	27	36	_livingEntity111	Lnet/minecraft/world/entity/LivingEntity;
    //   2899	8	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2922	39	36	_livingEntity115	Lnet/minecraft/world/entity/LivingEntity;
    //   3120	15	36	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/ProjectileSlashEntity;
    //   2604	665	35	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2572	697	34	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	3432	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3432	1	x	D
    //   0	3432	3	y	D
    //   0	3432	5	z	D
    //   0	3432	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3423	8	target_entity	Lnet/minecraft/world/entity/Entity;
    //   12	3420	9	vertical	Z
    //   15	3417	10	canUseWorld	Z
    //   18	3414	11	worldCutter	Z
    //   21	3411	12	distance	D
    //   24	3408	14	picth	D
    //   27	3405	16	HP	D
    //   30	3402	18	range	D
    //   33	3399	20	x_pos	D
    //   36	3396	22	z_pos	D
    //   39	3393	24	yaw	D
    //   42	3390	26	CNT6	D
    //   45	3387	28	size	D
    //   48	3384	30	y_pos	D
    //   51	3381	32	pitch	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DismantleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */