package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit23Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: aconst_null
    //   10: astore #10
    //   12: aload #7
    //   14: invokevirtual m_6084_ : ()Z
    //   17: ifeq -> 1143
    //   20: aload #7
    //   22: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   25: invokevirtual m_46472_ : ()Lnet/minecraft/resources/ResourceKey;
    //   28: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
    //   31: new net/minecraft/resources/ResourceLocation
    //   34: dup
    //   35: ldc 'jujutsucraft:cursed_spirit_manipulation_dimension'
    //   37: invokespecial <init> : (Ljava/lang/String;)V
    //   40: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   43: if_acmpeq -> 1143
    //   46: aload_0
    //   47: dload_1
    //   48: dload_3
    //   49: dload #5
    //   51: aload #7
    //   53: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   56: aload #7
    //   58: instanceof net/minecraft/world/entity/LivingEntity
    //   61: ifeq -> 80
    //   64: aload #7
    //   66: checkcast net/minecraft/world/entity/LivingEntity
    //   69: astore #11
    //   71: aload #11
    //   73: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   76: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   79: pop
    //   80: aload #7
    //   82: instanceof net/mcreator/jujutsucraft/entity/BathynomusGiganteusEntity
    //   85: ifeq -> 604
    //   88: aload #7
    //   90: instanceof net/minecraft/world/entity/LivingEntity
    //   93: ifeq -> 114
    //   96: aload #7
    //   98: checkcast net/minecraft/world/entity/LivingEntity
    //   101: astore #11
    //   103: aload #11
    //   105: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   108: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   111: ifne -> 162
    //   114: aload #7
    //   116: instanceof net/minecraft/world/entity/LivingEntity
    //   119: ifeq -> 162
    //   122: aload #7
    //   124: checkcast net/minecraft/world/entity/LivingEntity
    //   127: astore #12
    //   129: aload #12
    //   131: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   134: invokevirtual m_5776_ : ()Z
    //   137: ifne -> 162
    //   140: aload #12
    //   142: new net/minecraft/world/effect/MobEffectInstance
    //   145: dup
    //   146: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   149: ldc 2147483647
    //   151: bipush #6
    //   153: iconst_0
    //   154: iconst_0
    //   155: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   158: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   161: pop
    //   162: aload #7
    //   164: instanceof net/minecraft/world/entity/LivingEntity
    //   167: ifeq -> 188
    //   170: aload #7
    //   172: checkcast net/minecraft/world/entity/LivingEntity
    //   175: astore #11
    //   177: aload #11
    //   179: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   182: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   185: ifne -> 235
    //   188: aload #7
    //   190: instanceof net/minecraft/world/entity/LivingEntity
    //   193: ifeq -> 235
    //   196: aload #7
    //   198: checkcast net/minecraft/world/entity/LivingEntity
    //   201: astore #12
    //   203: aload #12
    //   205: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   208: invokevirtual m_5776_ : ()Z
    //   211: ifne -> 235
    //   214: aload #12
    //   216: new net/minecraft/world/effect/MobEffectInstance
    //   219: dup
    //   220: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   223: ldc 2147483647
    //   225: iconst_2
    //   226: iconst_0
    //   227: iconst_0
    //   228: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   231: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   234: pop
    //   235: aload #7
    //   237: instanceof net/minecraft/world/entity/LivingEntity
    //   240: ifeq -> 261
    //   243: aload #7
    //   245: checkcast net/minecraft/world/entity/LivingEntity
    //   248: astore #11
    //   250: aload #11
    //   252: getstatic net/minecraft/world/effect/MobEffects.f_19593_ : Lnet/minecraft/world/effect/MobEffect;
    //   255: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   258: ifne -> 308
    //   261: aload #7
    //   263: instanceof net/minecraft/world/entity/LivingEntity
    //   266: ifeq -> 308
    //   269: aload #7
    //   271: checkcast net/minecraft/world/entity/LivingEntity
    //   274: astore #12
    //   276: aload #12
    //   278: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   281: invokevirtual m_5776_ : ()Z
    //   284: ifne -> 308
    //   287: aload #12
    //   289: new net/minecraft/world/effect/MobEffectInstance
    //   292: dup
    //   293: getstatic net/minecraft/world/effect/MobEffects.f_19593_ : Lnet/minecraft/world/effect/MobEffect;
    //   296: ldc 2147483647
    //   298: iconst_4
    //   299: iconst_0
    //   300: iconst_0
    //   301: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   304: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   307: pop
    //   308: aload #7
    //   310: instanceof net/minecraft/world/entity/LivingEntity
    //   313: ifeq -> 334
    //   316: aload #7
    //   318: checkcast net/minecraft/world/entity/LivingEntity
    //   321: astore #11
    //   323: aload #11
    //   325: getstatic net/minecraft/world/effect/MobEffects.f_19608_ : Lnet/minecraft/world/effect/MobEffect;
    //   328: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   331: ifne -> 381
    //   334: aload #7
    //   336: instanceof net/minecraft/world/entity/LivingEntity
    //   339: ifeq -> 381
    //   342: aload #7
    //   344: checkcast net/minecraft/world/entity/LivingEntity
    //   347: astore #12
    //   349: aload #12
    //   351: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   354: invokevirtual m_5776_ : ()Z
    //   357: ifne -> 381
    //   360: aload #12
    //   362: new net/minecraft/world/effect/MobEffectInstance
    //   365: dup
    //   366: getstatic net/minecraft/world/effect/MobEffects.f_19608_ : Lnet/minecraft/world/effect/MobEffect;
    //   369: ldc 2147483647
    //   371: iconst_0
    //   372: iconst_0
    //   373: iconst_0
    //   374: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   377: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   380: pop
    //   381: aload #7
    //   383: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   386: ldc 'friend_num'
    //   388: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   391: dconst_0
    //   392: dcmpl
    //   393: ifeq -> 539
    //   396: aload_0
    //   397: aload #7
    //   399: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   402: ifeq -> 523
    //   405: aload_0
    //   406: aload #7
    //   408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   411: ldc 'OWNER_UUID'
    //   413: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   416: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   419: astore #10
    //   421: aload #10
    //   423: invokevirtual m_6084_ : ()Z
    //   426: ifeq -> 504
    //   429: aload #10
    //   431: instanceof net/minecraft/world/entity/LivingEntity
    //   434: ifeq -> 461
    //   437: aload #10
    //   439: checkcast net/minecraft/world/entity/LivingEntity
    //   442: astore #11
    //   444: aload #11
    //   446: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   449: invokevirtual get : ()Ljava/lang/Object;
    //   452: checkcast net/minecraft/world/effect/MobEffect
    //   455: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   458: ifne -> 504
    //   461: aload #7
    //   463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   466: ldc 'friend_num'
    //   468: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   471: aload #10
    //   473: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   476: ldc 'friend_num'
    //   478: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   481: dcmpl
    //   482: ifeq -> 539
    //   485: aload #7
    //   487: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   490: invokevirtual m_5776_ : ()Z
    //   493: ifne -> 539
    //   496: aload #7
    //   498: invokevirtual m_146870_ : ()V
    //   501: goto -> 539
    //   504: aload #7
    //   506: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   509: invokevirtual m_5776_ : ()Z
    //   512: ifne -> 539
    //   515: aload #7
    //   517: invokevirtual m_146870_ : ()V
    //   520: goto -> 539
    //   523: aload #7
    //   525: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   528: invokevirtual m_5776_ : ()Z
    //   531: ifne -> 539
    //   534: aload #7
    //   536: invokevirtual m_146870_ : ()V
    //   539: aload #7
    //   541: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   544: ldc 'cnt_settarget'
    //   546: aload #7
    //   548: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   551: ldc 'cnt_settarget'
    //   553: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   556: dconst_1
    //   557: dadd
    //   558: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   561: aload #7
    //   563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   566: ldc 'cnt_settarget'
    //   568: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   571: ldc2_w 10.0
    //   574: dcmpl
    //   575: ifle -> 750
    //   578: aload #7
    //   580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   583: ldc 'cnt_settarget'
    //   585: ldc2_w -20.0
    //   588: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   591: aload_0
    //   592: dload_1
    //   593: dload_3
    //   594: dload #5
    //   596: aload #7
    //   598: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   601: goto -> 750
    //   604: aload #7
    //   606: instanceof net/minecraft/world/entity/LivingEntity
    //   609: ifeq -> 630
    //   612: aload #7
    //   614: checkcast net/minecraft/world/entity/LivingEntity
    //   617: astore #11
    //   619: aload #11
    //   621: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   624: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   627: ifne -> 677
    //   630: aload #7
    //   632: instanceof net/minecraft/world/entity/LivingEntity
    //   635: ifeq -> 677
    //   638: aload #7
    //   640: checkcast net/minecraft/world/entity/LivingEntity
    //   643: astore #12
    //   645: aload #12
    //   647: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   650: invokevirtual m_5776_ : ()Z
    //   653: ifne -> 677
    //   656: aload #12
    //   658: new net/minecraft/world/effect/MobEffectInstance
    //   661: dup
    //   662: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   665: ldc 2147483647
    //   667: iconst_5
    //   668: iconst_0
    //   669: iconst_0
    //   670: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   673: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   676: pop
    //   677: aload #7
    //   679: instanceof net/minecraft/world/entity/LivingEntity
    //   682: ifeq -> 703
    //   685: aload #7
    //   687: checkcast net/minecraft/world/entity/LivingEntity
    //   690: astore #11
    //   692: aload #11
    //   694: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   697: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   700: ifne -> 750
    //   703: aload #7
    //   705: instanceof net/minecraft/world/entity/LivingEntity
    //   708: ifeq -> 750
    //   711: aload #7
    //   713: checkcast net/minecraft/world/entity/LivingEntity
    //   716: astore #12
    //   718: aload #12
    //   720: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   723: invokevirtual m_5776_ : ()Z
    //   726: ifne -> 750
    //   729: aload #12
    //   731: new net/minecraft/world/effect/MobEffectInstance
    //   734: dup
    //   735: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   738: ldc 2147483647
    //   740: iconst_1
    //   741: iconst_0
    //   742: iconst_0
    //   743: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   746: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   749: pop
    //   750: aload #7
    //   752: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   755: ldc 'skill'
    //   757: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   760: dconst_1
    //   761: dcmpl
    //   762: ifne -> 778
    //   765: aload_0
    //   766: dload_1
    //   767: dload_3
    //   768: dload #5
    //   770: aload #7
    //   772: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   775: goto -> 1022
    //   778: aload #7
    //   780: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   783: ldc 'skill'
    //   785: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   788: ldc2_w 2.0
    //   791: dcmpl
    //   792: ifne -> 808
    //   795: aload_0
    //   796: dload_1
    //   797: dload_3
    //   798: dload #5
    //   800: aload #7
    //   802: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   805: goto -> 1022
    //   808: aload #7
    //   810: instanceof net/minecraft/world/entity/Mob
    //   813: ifeq -> 831
    //   816: aload #7
    //   818: checkcast net/minecraft/world/entity/Mob
    //   821: astore #11
    //   823: aload #11
    //   825: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   828: goto -> 832
    //   831: aconst_null
    //   832: instanceof net/minecraft/world/entity/LivingEntity
    //   835: ifeq -> 1011
    //   838: aload #7
    //   840: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   843: ldc 'cnt_x'
    //   845: aload #7
    //   847: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   850: ldc 'cnt_x'
    //   852: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   855: dconst_1
    //   856: dadd
    //   857: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   860: aload #7
    //   862: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   865: ldc 'cnt_x'
    //   867: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   870: ldc2_w 10.0
    //   873: dcmpl
    //   874: ifle -> 1022
    //   877: aload #7
    //   879: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   882: ldc 'skill'
    //   884: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   887: dconst_0
    //   888: dcmpl
    //   889: ifne -> 1022
    //   892: aload #7
    //   894: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   897: ldc 'cnt_x'
    //   899: ldc2_w -50.0
    //   902: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   905: aload #7
    //   907: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   910: invokestatic random : ()D
    //   913: ldc2_w 0.5
    //   916: dcmpg
    //   917: iflt -> 928
    //   920: aload #7
    //   922: instanceof net/mcreator/jujutsucraft/entity/BathynomusGiganteusEntity
    //   925: ifeq -> 942
    //   928: aload #7
    //   930: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   933: ldc 'skill'
    //   935: dconst_1
    //   936: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   939: goto -> 955
    //   942: aload #7
    //   944: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   947: ldc 'skill'
    //   949: ldc2_w 2.0
    //   952: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   955: aload #7
    //   957: instanceof net/minecraft/world/entity/LivingEntity
    //   960: ifeq -> 1008
    //   963: aload #7
    //   965: checkcast net/minecraft/world/entity/LivingEntity
    //   968: astore #12
    //   970: aload #12
    //   972: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   975: invokevirtual m_5776_ : ()Z
    //   978: ifne -> 1008
    //   981: aload #12
    //   983: new net/minecraft/world/effect/MobEffectInstance
    //   986: dup
    //   987: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   990: invokevirtual get : ()Ljava/lang/Object;
    //   993: checkcast net/minecraft/world/effect/MobEffect
    //   996: ldc 2147483647
    //   998: iconst_0
    //   999: iconst_0
    //   1000: iconst_0
    //   1001: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1004: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1007: pop
    //   1008: goto -> 1022
    //   1011: aload #7
    //   1013: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1016: ldc 'cnt_x'
    //   1018: dconst_0
    //   1019: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1022: aload #7
    //   1024: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1027: ldc 'skill'
    //   1029: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1032: dconst_0
    //   1033: dcmpl
    //   1034: ifne -> 1143
    //   1037: aload #7
    //   1039: astore #11
    //   1041: aload #11
    //   1043: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1046: invokevirtual m_5776_ : ()Z
    //   1049: ifne -> 1143
    //   1052: aload #11
    //   1054: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1057: ifnull -> 1143
    //   1060: aload #11
    //   1062: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1065: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1068: new net/minecraft/commands/CommandSourceStack
    //   1071: dup
    //   1072: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1075: aload #11
    //   1077: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1080: aload #11
    //   1082: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1085: aload #11
    //   1087: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1090: instanceof net/minecraft/server/level/ServerLevel
    //   1093: ifeq -> 1107
    //   1096: aload #11
    //   1098: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1101: checkcast net/minecraft/server/level/ServerLevel
    //   1104: goto -> 1108
    //   1107: aconst_null
    //   1108: iconst_4
    //   1109: aload #11
    //   1111: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1114: invokeinterface getString : ()Ljava/lang/String;
    //   1119: aload #11
    //   1121: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1124: aload #11
    //   1126: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1129: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1132: aload #11
    //   1134: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1137: ldc 'data merge entity @s {NoAI:0b}'
    //   1139: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1142: pop
    //   1143: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 5
    //   #23	-> 6
    //   #24	-> 9
    //   #25	-> 12
    //   #26	-> 20
    //   #27	-> 46
    //   #28	-> 56
    //   #29	-> 71
    //   #30	-> 80
    //   #31	-> 88
    //   #32	-> 114
    //   #33	-> 140
    //   #35	-> 162
    //   #36	-> 188
    //   #37	-> 214
    //   #39	-> 235
    //   #40	-> 261
    //   #41	-> 287
    //   #43	-> 308
    //   #44	-> 334
    //   #45	-> 360
    //   #47	-> 381
    //   #48	-> 396
    //   #49	-> 405
    //   #50	-> 421
    //   #51	-> 461
    //   #52	-> 485
    //   #53	-> 496
    //   #56	-> 504
    //   #57	-> 515
    //   #60	-> 523
    //   #61	-> 534
    //   #64	-> 539
    //   #65	-> 561
    //   #66	-> 578
    //   #67	-> 591
    //   #70	-> 604
    //   #71	-> 630
    //   #72	-> 656
    //   #74	-> 677
    //   #75	-> 703
    //   #76	-> 729
    //   #79	-> 750
    //   #80	-> 765
    //   #81	-> 778
    //   #82	-> 795
    //   #84	-> 808
    //   #85	-> 838
    //   #86	-> 860
    //   #87	-> 892
    //   #88	-> 905
    //   #89	-> 910
    //   #90	-> 928
    //   #92	-> 942
    //   #94	-> 955
    //   #95	-> 981
    //   #98	-> 1011
    //   #101	-> 1022
    //   #103	-> 1037
    //   #104	-> 1041
    //   #105	-> 1060
    //   #106	-> 1111
    //   #105	-> 1139
    //   #112	-> 1143
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   71	9	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   103	11	11	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   129	33	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   177	11	11	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   203	32	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   250	11	11	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   276	32	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   323	11	11	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   349	32	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   444	17	11	_livEnt18	Lnet/minecraft/world/entity/LivingEntity;
    //   619	11	11	_livEnt28	Lnet/minecraft/world/entity/LivingEntity;
    //   645	32	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   692	11	11	_livEnt30	Lnet/minecraft/world/entity/LivingEntity;
    //   718	32	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   823	8	11	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   970	38	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1041	102	11	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	1144	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1144	1	x	D
    //   0	1144	3	y	D
    //   0	1144	5	z	D
    //   0	1144	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1135	8	rnd	D
    //   12	1132	10	entity_a	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit23Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */