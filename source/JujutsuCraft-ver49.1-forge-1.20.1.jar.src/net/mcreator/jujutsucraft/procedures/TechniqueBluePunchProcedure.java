package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueBluePunchProcedure {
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
    //   22: dconst_0
    //   23: dstore #14
    //   25: dconst_0
    //   26: dstore #16
    //   28: dconst_0
    //   29: dstore #18
    //   31: dconst_0
    //   32: dstore #20
    //   34: dconst_0
    //   35: dstore #22
    //   37: dconst_0
    //   38: dstore #24
    //   40: dconst_0
    //   41: dstore #26
    //   43: dconst_0
    //   44: dstore #28
    //   46: dconst_0
    //   47: dstore #30
    //   49: dconst_0
    //   50: dstore #32
    //   52: dconst_0
    //   53: dstore #34
    //   55: dconst_0
    //   56: dstore #36
    //   58: dconst_0
    //   59: dstore #38
    //   61: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   64: astore #40
    //   66: iconst_0
    //   67: istore #41
    //   69: iconst_0
    //   70: istore #42
    //   72: aload_1
    //   73: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   76: ldc 'cnt1'
    //   78: aload_1
    //   79: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   82: ldc 'cnt1'
    //   84: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   87: dconst_1
    //   88: dadd
    //   89: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   92: aload_1
    //   93: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   96: ldc 'cnt9'
    //   98: aload_1
    //   99: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   102: ldc 'cnt9'
    //   104: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   107: dconst_1
    //   108: dadd
    //   109: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   112: dconst_1
    //   113: aload_1
    //   114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   117: ldc 'cnt6'
    //   119: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   122: ldc2_w 0.1
    //   125: dmul
    //   126: dadd
    //   127: dstore #18
    //   129: aload_1
    //   130: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   133: dstore #4
    //   135: aload_1
    //   136: instanceof net/minecraft/world/entity/LivingEntity
    //   139: ifeq -> 180
    //   142: aload_1
    //   143: checkcast net/minecraft/world/entity/LivingEntity
    //   146: astore #43
    //   148: aload #43
    //   150: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   153: invokevirtual m_5776_ : ()Z
    //   156: ifne -> 180
    //   159: aload #43
    //   161: new net/minecraft/world/effect/MobEffectInstance
    //   164: dup
    //   165: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   168: iconst_2
    //   169: bipush #9
    //   171: iconst_0
    //   172: iconst_0
    //   173: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   176: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   179: pop
    //   180: aload_1
    //   181: instanceof net/minecraft/world/entity/LivingEntity
    //   184: ifeq -> 239
    //   187: aload_1
    //   188: checkcast net/minecraft/world/entity/LivingEntity
    //   191: astore #43
    //   193: aload #43
    //   195: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   198: invokevirtual m_5776_ : ()Z
    //   201: ifne -> 239
    //   204: aload #43
    //   206: new net/minecraft/world/effect/MobEffectInstance
    //   209: dup
    //   210: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   213: invokevirtual get : ()Ljava/lang/Object;
    //   216: checkcast net/minecraft/world/effect/MobEffect
    //   219: aload_1
    //   220: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   223: ldc 'COOLDOWN_TICKS'
    //   225: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   228: d2i
    //   229: iconst_0
    //   230: iconst_0
    //   231: iconst_0
    //   232: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   235: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   238: pop
    //   239: aload_1
    //   240: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   243: ldc 'cnt9'
    //   245: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   248: ldc2_w 4.0
    //   251: drem
    //   252: dconst_1
    //   253: dcmpl
    //   254: ifne -> 366
    //   257: aload_1
    //   258: instanceof net/minecraft/world/entity/LivingEntity
    //   261: ifeq -> 310
    //   264: aload_1
    //   265: checkcast net/minecraft/world/entity/LivingEntity
    //   268: astore #43
    //   270: aload #43
    //   272: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   275: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   278: invokevirtual get : ()Ljava/lang/Object;
    //   281: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   284: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   287: ifeq -> 310
    //   290: aload #43
    //   292: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   295: invokevirtual get : ()Ljava/lang/Object;
    //   298: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   301: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   304: ldc2_w 207.0
    //   307: invokevirtual m_22100_ : (D)V
    //   310: aload_1
    //   311: instanceof net/minecraft/world/entity/LivingEntity
    //   314: ifeq -> 361
    //   317: aload_1
    //   318: checkcast net/minecraft/world/entity/LivingEntity
    //   321: astore #43
    //   323: aload #43
    //   325: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   328: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   331: invokevirtual get : ()Ljava/lang/Object;
    //   334: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   337: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   340: ifeq -> 361
    //   343: aload #43
    //   345: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   348: invokevirtual get : ()Ljava/lang/Object;
    //   351: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   354: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   357: dconst_0
    //   358: invokevirtual m_22100_ : (D)V
    //   361: aload_0
    //   362: aload_1
    //   363: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   366: aload_1
    //   367: instanceof net/minecraft/world/entity/Mob
    //   370: ifeq -> 387
    //   373: aload_1
    //   374: checkcast net/minecraft/world/entity/Mob
    //   377: astore #43
    //   379: aload #43
    //   381: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   384: goto -> 388
    //   387: aconst_null
    //   388: instanceof net/minecraft/world/entity/LivingEntity
    //   391: ifeq -> 504
    //   394: aload_1
    //   395: instanceof net/minecraft/world/entity/Mob
    //   398: ifeq -> 415
    //   401: aload_1
    //   402: checkcast net/minecraft/world/entity/Mob
    //   405: astore #44
    //   407: aload #44
    //   409: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   412: goto -> 416
    //   415: aconst_null
    //   416: invokevirtual m_20185_ : ()D
    //   419: aload_1
    //   420: instanceof net/minecraft/world/entity/Mob
    //   423: ifeq -> 440
    //   426: aload_1
    //   427: checkcast net/minecraft/world/entity/Mob
    //   430: astore #45
    //   432: aload #45
    //   434: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   437: goto -> 441
    //   440: aconst_null
    //   441: invokevirtual m_20186_ : ()D
    //   444: aload_1
    //   445: instanceof net/minecraft/world/entity/Mob
    //   448: ifeq -> 465
    //   451: aload_1
    //   452: checkcast net/minecraft/world/entity/Mob
    //   455: astore #44
    //   457: aload #44
    //   459: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   462: goto -> 466
    //   465: aconst_null
    //   466: invokevirtual m_20206_ : ()F
    //   469: f2d
    //   470: ldc2_w 0.5
    //   473: dmul
    //   474: dadd
    //   475: aload_1
    //   476: instanceof net/minecraft/world/entity/Mob
    //   479: ifeq -> 496
    //   482: aload_1
    //   483: checkcast net/minecraft/world/entity/Mob
    //   486: astore #44
    //   488: aload #44
    //   490: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   493: goto -> 497
    //   496: aconst_null
    //   497: invokevirtual m_20189_ : ()D
    //   500: aload_1
    //   501: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   504: aload_1
    //   505: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   508: ldc 'cnt1'
    //   510: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   513: dconst_1
    //   514: dcmpl
    //   515: ifne -> 631
    //   518: aload_0
    //   519: instanceof net/minecraft/world/level/Level
    //   522: ifeq -> 631
    //   525: aload_0
    //   526: checkcast net/minecraft/world/level/Level
    //   529: astore #43
    //   531: aload #43
    //   533: invokevirtual m_5776_ : ()Z
    //   536: ifne -> 588
    //   539: aload #43
    //   541: aconst_null
    //   542: dload #20
    //   544: dload #8
    //   546: dload_2
    //   547: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   550: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   553: new net/minecraft/resources/ResourceLocation
    //   556: dup
    //   557: ldc 'jujutsucraft:frame_set'
    //   559: invokespecial <init> : (Ljava/lang/String;)V
    //   562: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   567: checkcast net/minecraft/sounds/SoundEvent
    //   570: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   573: ldc2_w 2.0
    //   576: dload #4
    //   578: dmul
    //   579: d2f
    //   580: ldc 0.5
    //   582: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   585: goto -> 631
    //   588: aload #43
    //   590: dload #20
    //   592: dload #8
    //   594: dload_2
    //   595: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   598: new net/minecraft/resources/ResourceLocation
    //   601: dup
    //   602: ldc 'jujutsucraft:frame_set'
    //   604: invokespecial <init> : (Ljava/lang/String;)V
    //   607: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   612: checkcast net/minecraft/sounds/SoundEvent
    //   615: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   618: ldc2_w 2.0
    //   621: dload #4
    //   623: dmul
    //   624: d2f
    //   625: ldc 0.5
    //   627: iconst_0
    //   628: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   631: aload_1
    //   632: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   635: ldc 'cnt1'
    //   637: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   640: ldc2_w 2.0
    //   643: dcmpl
    //   644: ifle -> 2752
    //   647: aload_1
    //   648: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   651: ldc 'cnt1'
    //   653: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   656: ldc2_w 15.0
    //   659: dcmpg
    //   660: ifge -> 2350
    //   663: aload_1
    //   664: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   667: ldc 'Damage'
    //   669: ldc2_w 6.0
    //   672: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   675: aload_1
    //   676: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   679: fconst_1
    //   680: aload_1
    //   681: invokevirtual m_20205_ : ()F
    //   684: fadd
    //   685: f2d
    //   686: dstore #14
    //   688: aload_1
    //   689: invokevirtual m_146908_ : ()F
    //   692: ldc 90.0
    //   694: fadd
    //   695: f2d
    //   696: invokestatic toRadians : (D)D
    //   699: dstore #12
    //   701: aload_1
    //   702: invokevirtual m_146909_ : ()F
    //   705: f2d
    //   706: invokestatic toRadians : (D)D
    //   709: dstore #34
    //   711: aload_1
    //   712: invokevirtual m_20185_ : ()D
    //   715: dload #12
    //   717: invokestatic cos : (D)D
    //   720: dload #34
    //   722: invokestatic cos : (D)D
    //   725: dmul
    //   726: dload #14
    //   728: dmul
    //   729: dadd
    //   730: dstore #20
    //   732: aload_1
    //   733: invokevirtual m_20186_ : ()D
    //   736: aload_1
    //   737: invokevirtual m_20206_ : ()F
    //   740: f2d
    //   741: ldc2_w 0.75
    //   744: dmul
    //   745: dadd
    //   746: dload #34
    //   748: invokestatic sin : (D)D
    //   751: ldc2_w -1.0
    //   754: dmul
    //   755: dload #14
    //   757: dmul
    //   758: dadd
    //   759: dstore #8
    //   761: aload_1
    //   762: invokevirtual m_20189_ : ()D
    //   765: dload #12
    //   767: invokestatic sin : (D)D
    //   770: dload #34
    //   772: invokestatic cos : (D)D
    //   775: dmul
    //   776: dload #14
    //   778: dmul
    //   779: dadd
    //   780: dstore_2
    //   781: aload_1
    //   782: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   785: ldc 'x_pos'
    //   787: dload #20
    //   789: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   792: aload_1
    //   793: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   796: ldc 'y_pos'
    //   798: dload #8
    //   800: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   803: aload_1
    //   804: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   807: ldc 'z_pos'
    //   809: dload_2
    //   810: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   813: aload_1
    //   814: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   817: getfield f_82479_ : D
    //   820: ldc2_w 0.33
    //   823: dmul
    //   824: dstore #28
    //   826: aload_1
    //   827: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   830: getfield f_82480_ : D
    //   833: ldc2_w 0.33
    //   836: dmul
    //   837: dstore #22
    //   839: aload_1
    //   840: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   843: getfield f_82481_ : D
    //   846: ldc2_w 0.33
    //   849: dmul
    //   850: dstore #24
    //   852: dconst_0
    //   853: dstore #30
    //   855: iconst_0
    //   856: istore #43
    //   858: iload #43
    //   860: bipush #120
    //   862: if_icmpge -> 2157
    //   865: dload #14
    //   867: ldc2_w 0.25
    //   870: dload #4
    //   872: dmul
    //   873: dadd
    //   874: dstore #14
    //   876: dload #26
    //   878: invokestatic random : ()D
    //   881: ldc2_w 20.0
    //   884: dmul
    //   885: invokestatic toRadians : (D)D
    //   888: dadd
    //   889: dstore #26
    //   891: invokestatic random : ()D
    //   894: ldc2_w 0.5
    //   897: dcmpl
    //   898: ifle -> 1076
    //   901: invokestatic random : ()D
    //   904: ldc2_w 0.5
    //   907: dcmpg
    //   908: ifge -> 919
    //   911: dload #26
    //   913: ldc2_w -1.0
    //   916: dmul
    //   917: dstore #26
    //   919: dload #20
    //   921: dload #26
    //   923: invokestatic cos : (D)D
    //   926: dload #12
    //   928: ldc2_w 90.0
    //   931: invokestatic toRadians : (D)D
    //   934: dadd
    //   935: invokestatic cos : (D)D
    //   938: dmul
    //   939: dload #14
    //   941: ldc2_w 0.25
    //   944: dmul
    //   945: ldc2_w 4.0
    //   948: dload #4
    //   950: dmul
    //   951: invokestatic min : (DD)D
    //   954: dmul
    //   955: dadd
    //   956: dstore #6
    //   958: dload #8
    //   960: dload #26
    //   962: invokestatic sin : (D)D
    //   965: dload #14
    //   967: ldc2_w 0.25
    //   970: dmul
    //   971: ldc2_w 4.0
    //   974: dload #4
    //   976: dmul
    //   977: invokestatic min : (DD)D
    //   980: dmul
    //   981: dadd
    //   982: dstore #36
    //   984: dload_2
    //   985: dload #26
    //   987: invokestatic cos : (D)D
    //   990: dload #12
    //   992: ldc2_w 90.0
    //   995: invokestatic toRadians : (D)D
    //   998: dadd
    //   999: invokestatic sin : (D)D
    //   1002: dmul
    //   1003: dload #14
    //   1005: ldc2_w 0.25
    //   1008: dmul
    //   1009: ldc2_w 4.0
    //   1012: dload #4
    //   1014: dmul
    //   1015: invokestatic min : (DD)D
    //   1018: dmul
    //   1019: dadd
    //   1020: dstore #10
    //   1022: aload_0
    //   1023: dload #4
    //   1025: ldc2_w 0.1
    //   1028: dmul
    //   1029: dconst_1
    //   1030: dconst_0
    //   1031: dload #14
    //   1033: ldc2_w 0.25
    //   1036: dmul
    //   1037: dload #6
    //   1039: aload_1
    //   1040: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1043: ldc 'x_pos'
    //   1045: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1048: dload #36
    //   1050: aload_1
    //   1051: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1054: ldc 'y_pos'
    //   1056: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1059: dload #10
    //   1061: aload_1
    //   1062: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1065: ldc 'z_pos'
    //   1067: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1070: ldc_w 'minecraft:enchanted_hit'
    //   1073: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1076: dload #20
    //   1078: dload #28
    //   1080: dadd
    //   1081: dstore #20
    //   1083: dload #8
    //   1085: dload #22
    //   1087: dadd
    //   1088: dstore #8
    //   1090: dload_2
    //   1091: dload #24
    //   1093: dadd
    //   1094: dstore_2
    //   1095: dload #30
    //   1097: dconst_1
    //   1098: dadd
    //   1099: dstore #30
    //   1101: dload #30
    //   1103: ldc2_w 12.0
    //   1106: dcmpl
    //   1107: iflt -> 2151
    //   1110: dconst_0
    //   1111: dstore #30
    //   1113: aload_1
    //   1114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1117: ldc_w 'Range'
    //   1120: ldc2_w 10.0
    //   1123: dload #4
    //   1125: dmul
    //   1126: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1129: aload_1
    //   1130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1133: ldc_w 'knockback'
    //   1136: ldc2_w -3.0
    //   1139: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1142: new net/minecraft/world/phys/Vec3
    //   1145: dup
    //   1146: dload #20
    //   1148: dload #8
    //   1150: dload_2
    //   1151: invokespecial <init> : (DDD)V
    //   1154: astore #44
    //   1156: aload_0
    //   1157: ldc net/minecraft/world/entity/Entity
    //   1159: new net/minecraft/world/phys/AABB
    //   1162: dup
    //   1163: aload #44
    //   1165: aload #44
    //   1167: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1170: aload_1
    //   1171: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1174: ldc_w 'Range'
    //   1177: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1180: ldc2_w 2.0
    //   1183: ddiv
    //   1184: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1187: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1192: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1197: astore #45
    //   1199: aload #45
    //   1201: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1206: astore #46
    //   1208: aload #46
    //   1210: invokeinterface hasNext : ()Z
    //   1215: ifeq -> 2140
    //   1218: aload #46
    //   1220: invokeinterface next : ()Ljava/lang/Object;
    //   1225: checkcast net/minecraft/world/entity/Entity
    //   1228: astore #47
    //   1230: aload_1
    //   1231: aload #47
    //   1233: if_acmpeq -> 2137
    //   1236: iconst_1
    //   1237: istore #42
    //   1239: aload #47
    //   1241: instanceof net/minecraft/world/entity/player/Player
    //   1244: ifeq -> 1314
    //   1247: aload #47
    //   1249: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1252: aconst_null
    //   1253: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1256: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1259: dup
    //   1260: invokespecial <init> : ()V
    //   1263: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1266: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1269: getfield PlayerCurseTechnique : D
    //   1272: ldc2_w 16.0
    //   1275: dcmpl
    //   1276: ifeq -> 1322
    //   1279: aload #47
    //   1281: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1284: aconst_null
    //   1285: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1288: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1291: dup
    //   1292: invokespecial <init> : ()V
    //   1295: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1298: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1301: getfield PlayerCurseTechnique2 : D
    //   1304: ldc2_w 16.0
    //   1307: dcmpl
    //   1308: ifne -> 1436
    //   1311: goto -> 1322
    //   1314: aload #47
    //   1316: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   1319: ifeq -> 1436
    //   1322: aload #47
    //   1324: instanceof net/minecraft/world/entity/LivingEntity
    //   1327: ifeq -> 1348
    //   1330: aload #47
    //   1332: checkcast net/minecraft/world/entity/LivingEntity
    //   1335: astore #48
    //   1337: aload #48
    //   1339: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   1342: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   1345: goto -> 1351
    //   1348: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1351: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1354: astore #40
    //   1356: aload #47
    //   1358: instanceof net/minecraft/world/entity/player/Player
    //   1361: ifeq -> 1387
    //   1364: aload #47
    //   1366: checkcast net/minecraft/world/entity/player/Player
    //   1369: astore #48
    //   1371: aload #48
    //   1373: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   1376: aload #40
    //   1378: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1381: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   1384: ifne -> 1436
    //   1387: aload #40
    //   1389: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1392: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   1395: invokevirtual get : ()Ljava/lang/Object;
    //   1398: if_acmpeq -> 1415
    //   1401: aload #40
    //   1403: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1406: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   1409: invokevirtual get : ()Ljava/lang/Object;
    //   1412: if_acmpne -> 1436
    //   1415: aload #40
    //   1417: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1420: ldc_w 'skill206'
    //   1423: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1426: ldc2_w 100.0
    //   1429: dcmpl
    //   1430: iflt -> 1436
    //   1433: iconst_0
    //   1434: istore #42
    //   1436: aload_0
    //   1437: aload_1
    //   1438: aload #47
    //   1440: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1443: ifeq -> 1473
    //   1446: aload #47
    //   1448: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1451: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1454: new net/minecraft/resources/ResourceLocation
    //   1457: dup
    //   1458: ldc_w 'forge:ranged_ammo_no_move'
    //   1461: invokespecial <init> : (Ljava/lang/String;)V
    //   1464: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1467: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1470: ifeq -> 1481
    //   1473: aload #47
    //   1475: instanceof net/minecraft/world/entity/LivingEntity
    //   1478: ifne -> 2137
    //   1481: iload #42
    //   1483: ifeq -> 2137
    //   1486: aload #47
    //   1488: instanceof net/minecraft/world/entity/LivingEntity
    //   1491: ifeq -> 1534
    //   1494: aload #47
    //   1496: checkcast net/minecraft/world/entity/LivingEntity
    //   1499: astore #48
    //   1501: aload #48
    //   1503: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1506: invokevirtual m_5776_ : ()Z
    //   1509: ifne -> 1534
    //   1512: aload #48
    //   1514: new net/minecraft/world/effect/MobEffectInstance
    //   1517: dup
    //   1518: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1521: bipush #10
    //   1523: bipush #9
    //   1525: iconst_0
    //   1526: iconst_0
    //   1527: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1530: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1533: pop
    //   1534: aload #47
    //   1536: instanceof net/minecraft/world/entity/LivingEntity
    //   1539: ifeq -> 1588
    //   1542: aload #47
    //   1544: checkcast net/minecraft/world/entity/LivingEntity
    //   1547: astore #48
    //   1549: aload #48
    //   1551: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1554: invokevirtual m_5776_ : ()Z
    //   1557: ifne -> 1588
    //   1560: aload #48
    //   1562: new net/minecraft/world/effect/MobEffectInstance
    //   1565: dup
    //   1566: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   1569: invokevirtual get : ()Ljava/lang/Object;
    //   1572: checkcast net/minecraft/world/effect/MobEffect
    //   1575: bipush #10
    //   1577: bipush #9
    //   1579: iconst_0
    //   1580: iconst_0
    //   1581: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1584: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1587: pop
    //   1588: aload #47
    //   1590: instanceof net/minecraft/world/entity/LivingEntity
    //   1593: ifeq -> 1618
    //   1596: aload #47
    //   1598: checkcast net/minecraft/world/entity/LivingEntity
    //   1601: astore #48
    //   1603: aload #48
    //   1605: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1608: invokevirtual get : ()Ljava/lang/Object;
    //   1611: checkcast net/minecraft/world/effect/MobEffect
    //   1614: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1617: pop
    //   1618: aload #47
    //   1620: instanceof net/minecraft/world/entity/LivingEntity
    //   1623: ifeq -> 1648
    //   1626: aload #47
    //   1628: checkcast net/minecraft/world/entity/LivingEntity
    //   1631: astore #48
    //   1633: aload #48
    //   1635: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1638: invokevirtual get : ()Ljava/lang/Object;
    //   1641: checkcast net/minecraft/world/effect/MobEffect
    //   1644: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1647: pop
    //   1648: aload #47
    //   1650: instanceof net/minecraft/world/entity/player/Player
    //   1653: istore #41
    //   1655: aload #47
    //   1657: invokevirtual m_20185_ : ()D
    //   1660: aload_1
    //   1661: invokevirtual m_20185_ : ()D
    //   1664: dload #12
    //   1666: invokestatic cos : (D)D
    //   1669: dload #34
    //   1671: invokestatic cos : (D)D
    //   1674: dmul
    //   1675: fconst_2
    //   1676: aload_1
    //   1677: invokevirtual m_20205_ : ()F
    //   1680: fadd
    //   1681: f2d
    //   1682: dmul
    //   1683: dadd
    //   1684: dsub
    //   1685: dstore #16
    //   1687: aload #47
    //   1689: invokevirtual m_20186_ : ()D
    //   1692: aload #47
    //   1694: invokevirtual m_20206_ : ()F
    //   1697: f2d
    //   1698: ldc2_w 0.5
    //   1701: dmul
    //   1702: dadd
    //   1703: aload_1
    //   1704: invokevirtual m_20186_ : ()D
    //   1707: aload_1
    //   1708: invokevirtual m_20206_ : ()F
    //   1711: f2d
    //   1712: ldc2_w 0.5
    //   1715: dmul
    //   1716: dadd
    //   1717: dload #34
    //   1719: invokestatic sin : (D)D
    //   1722: ldc2_w -1.0
    //   1725: dmul
    //   1726: fconst_2
    //   1727: aload_1
    //   1728: invokevirtual m_20205_ : ()F
    //   1731: fadd
    //   1732: f2d
    //   1733: dmul
    //   1734: dadd
    //   1735: dsub
    //   1736: dstore #38
    //   1738: aload #47
    //   1740: invokevirtual m_20189_ : ()D
    //   1743: aload_1
    //   1744: invokevirtual m_20189_ : ()D
    //   1747: dload #12
    //   1749: invokestatic sin : (D)D
    //   1752: dload #34
    //   1754: invokestatic cos : (D)D
    //   1757: dmul
    //   1758: fconst_2
    //   1759: aload_1
    //   1760: invokevirtual m_20205_ : ()F
    //   1763: fadd
    //   1764: f2d
    //   1765: dmul
    //   1766: dadd
    //   1767: dsub
    //   1768: dstore #32
    //   1770: dload #16
    //   1772: dload #16
    //   1774: dmul
    //   1775: dload #38
    //   1777: dload #38
    //   1779: dmul
    //   1780: dadd
    //   1781: dload #32
    //   1783: dload #32
    //   1785: dmul
    //   1786: dadd
    //   1787: invokestatic sqrt : (D)D
    //   1790: dstore #14
    //   1792: aload_1
    //   1793: aload #47
    //   1795: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)D
    //   1798: ldc2_w 2.5
    //   1801: dcmpg
    //   1802: ifge -> 1817
    //   1805: dconst_0
    //   1806: dstore #16
    //   1808: dconst_0
    //   1809: dstore #38
    //   1811: dconst_0
    //   1812: dstore #32
    //   1814: goto -> 2120
    //   1817: dload #16
    //   1819: dload #14
    //   1821: ddiv
    //   1822: aload_1
    //   1823: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1826: ldc_w 'knockback'
    //   1829: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1832: dmul
    //   1833: dstore #16
    //   1835: dload #38
    //   1837: dload #14
    //   1839: ddiv
    //   1840: aload_1
    //   1841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1844: ldc_w 'knockback'
    //   1847: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1850: dmul
    //   1851: dstore #38
    //   1853: dload #32
    //   1855: dload #14
    //   1857: ddiv
    //   1858: aload_1
    //   1859: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1862: ldc_w 'knockback'
    //   1865: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1868: dmul
    //   1869: dstore #32
    //   1871: dload #16
    //   1873: ldc2_w 1.1
    //   1876: dmul
    //   1877: aload #47
    //   1879: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1882: invokevirtual m_7096_ : ()D
    //   1885: dcmpg
    //   1886: iflt -> 1907
    //   1889: dload #16
    //   1891: ldc2_w 0.9
    //   1894: dmul
    //   1895: aload #47
    //   1897: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1900: invokevirtual m_7096_ : ()D
    //   1903: dcmpl
    //   1904: ifle -> 1938
    //   1907: aload #47
    //   1909: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1912: invokevirtual m_7096_ : ()D
    //   1915: dload #16
    //   1917: iload #41
    //   1919: ifeq -> 1928
    //   1922: ldc2_w 0.15
    //   1925: goto -> 1931
    //   1928: ldc2_w 0.05
    //   1931: dmul
    //   1932: dadd
    //   1933: dstore #16
    //   1935: goto -> 1948
    //   1938: aload #47
    //   1940: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1943: invokevirtual m_7096_ : ()D
    //   1946: dstore #16
    //   1948: dload #38
    //   1950: ldc2_w 1.1
    //   1953: dmul
    //   1954: aload #47
    //   1956: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1959: invokevirtual m_7098_ : ()D
    //   1962: dcmpg
    //   1963: iflt -> 1984
    //   1966: dload #38
    //   1968: ldc2_w 0.9
    //   1971: dmul
    //   1972: aload #47
    //   1974: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1977: invokevirtual m_7098_ : ()D
    //   1980: dcmpl
    //   1981: ifle -> 2015
    //   1984: aload #47
    //   1986: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1989: invokevirtual m_7098_ : ()D
    //   1992: dload #38
    //   1994: iload #41
    //   1996: ifeq -> 2005
    //   1999: ldc2_w 0.15
    //   2002: goto -> 2008
    //   2005: ldc2_w 0.05
    //   2008: dmul
    //   2009: dadd
    //   2010: dstore #38
    //   2012: goto -> 2025
    //   2015: aload #47
    //   2017: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2020: invokevirtual m_7098_ : ()D
    //   2023: dstore #38
    //   2025: dload #32
    //   2027: ldc2_w 1.1
    //   2030: dmul
    //   2031: aload #47
    //   2033: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2036: invokevirtual m_7094_ : ()D
    //   2039: dcmpg
    //   2040: iflt -> 2061
    //   2043: dload #32
    //   2045: ldc2_w 0.9
    //   2048: dmul
    //   2049: aload #47
    //   2051: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2054: invokevirtual m_7094_ : ()D
    //   2057: dcmpl
    //   2058: ifle -> 2092
    //   2061: aload #47
    //   2063: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2066: invokevirtual m_7094_ : ()D
    //   2069: dload #32
    //   2071: iload #41
    //   2073: ifeq -> 2082
    //   2076: ldc2_w 0.15
    //   2079: goto -> 2085
    //   2082: ldc2_w 0.05
    //   2085: dmul
    //   2086: dadd
    //   2087: dstore #32
    //   2089: goto -> 2102
    //   2092: aload #47
    //   2094: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2097: invokevirtual m_7094_ : ()D
    //   2100: dstore #32
    //   2102: aload #47
    //   2104: invokevirtual m_20096_ : ()Z
    //   2107: ifeq -> 2120
    //   2110: dload #38
    //   2112: ldc2_w 0.5
    //   2115: invokestatic max : (DD)D
    //   2118: dstore #38
    //   2120: aload #47
    //   2122: dload #16
    //   2124: dload #38
    //   2126: ldc2_w 1.5
    //   2129: invokestatic min : (DD)D
    //   2132: dload #32
    //   2134: invokestatic execute : (Lnet/minecraft/world/entity/Entity;DDD)V
    //   2137: goto -> 1208
    //   2140: aload_1
    //   2141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2144: ldc_w 'knockback'
    //   2147: dconst_0
    //   2148: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2151: iinc #43, 1
    //   2154: goto -> 858
    //   2157: aload_1
    //   2158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2161: ldc_w 'effect'
    //   2164: dconst_1
    //   2165: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2168: aload_0
    //   2169: aload_1
    //   2170: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2173: aload_1
    //   2174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2177: ldc_w 'effect'
    //   2180: dconst_0
    //   2181: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2184: aload_1
    //   2185: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2188: ldc 'cnt1'
    //   2190: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2193: ldc2_w 13.0
    //   2196: dcmpl
    //   2197: iflt -> 2350
    //   2200: aload_1
    //   2201: instanceof net/minecraft/world/entity/Mob
    //   2204: ifeq -> 2221
    //   2207: aload_1
    //   2208: checkcast net/minecraft/world/entity/Mob
    //   2211: astore #43
    //   2213: aload #43
    //   2215: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2218: goto -> 2222
    //   2221: aconst_null
    //   2222: instanceof net/minecraft/world/entity/LivingEntity
    //   2225: ifeq -> 2261
    //   2228: aload_1
    //   2229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2232: ldc_w 'PRESS_Z'
    //   2235: iconst_1
    //   2236: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2239: aload_1
    //   2240: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2243: ldc2_w 6.0
    //   2246: dcmpg
    //   2247: ifge -> 2261
    //   2250: aload_1
    //   2251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2254: ldc_w 'PRESS_Z'
    //   2257: iconst_0
    //   2258: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2261: aload_1
    //   2262: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2265: ldc_w 'cnt5'
    //   2268: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2271: ldc2_w 5.0
    //   2274: dcmpl
    //   2275: iflt -> 2289
    //   2278: aload_1
    //   2279: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2282: ldc_w 'PRESS_Z'
    //   2285: iconst_0
    //   2286: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2289: aload_1
    //   2290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2293: ldc_w 'PRESS_Z'
    //   2296: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2299: ifeq -> 2350
    //   2302: aload_1
    //   2303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2306: ldc 'cnt1'
    //   2308: aload_1
    //   2309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2312: ldc 'cnt1'
    //   2314: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2317: ldc2_w 13.0
    //   2320: invokestatic min : (DD)D
    //   2323: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2326: aload_1
    //   2327: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2330: ldc_w 'cnt5'
    //   2333: aload_1
    //   2334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2337: ldc_w 'cnt5'
    //   2340: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2343: ldc2_w 0.1
    //   2346: dadd
    //   2347: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2350: aload_1
    //   2351: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2354: ldc 'cnt1'
    //   2356: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2359: ldc2_w 16.0
    //   2362: dcmpl
    //   2363: ifle -> 2752
    //   2366: aload_1
    //   2367: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2370: aload_1
    //   2371: instanceof net/minecraft/world/entity/player/Player
    //   2374: ifeq -> 2387
    //   2377: aload_1
    //   2378: invokevirtual m_6144_ : ()Z
    //   2381: ifeq -> 2715
    //   2384: goto -> 2397
    //   2387: invokestatic random : ()D
    //   2390: ldc2_w 0.5
    //   2393: dcmpg
    //   2394: ifge -> 2715
    //   2397: aload_1
    //   2398: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2401: ldc_w 'skill'
    //   2404: ldc2_w 1606.0
    //   2407: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2410: aload_1
    //   2411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2414: ldc_w 'cnt3'
    //   2417: dconst_1
    //   2418: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2421: aload_1
    //   2422: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2425: ldc 'cnt6'
    //   2427: ldc2_w 2.5
    //   2430: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2433: aload_1
    //   2434: invokevirtual m_146908_ : ()F
    //   2437: f2d
    //   2438: dstore #12
    //   2440: aload_1
    //   2441: invokevirtual m_146909_ : ()F
    //   2444: f2d
    //   2445: dstore #34
    //   2447: aload_1
    //   2448: astore #43
    //   2450: aload #43
    //   2452: dload #12
    //   2454: d2f
    //   2455: invokevirtual m_146922_ : (F)V
    //   2458: aload #43
    //   2460: ldc 90.0
    //   2462: invokevirtual m_146926_ : (F)V
    //   2465: aload #43
    //   2467: aload #43
    //   2469: invokevirtual m_146908_ : ()F
    //   2472: invokevirtual m_5618_ : (F)V
    //   2475: aload #43
    //   2477: aload #43
    //   2479: invokevirtual m_146908_ : ()F
    //   2482: invokevirtual m_5616_ : (F)V
    //   2485: aload #43
    //   2487: aload #43
    //   2489: invokevirtual m_146908_ : ()F
    //   2492: putfield f_19859_ : F
    //   2495: aload #43
    //   2497: aload #43
    //   2499: invokevirtual m_146909_ : ()F
    //   2502: putfield f_19860_ : F
    //   2505: aload #43
    //   2507: instanceof net/minecraft/world/entity/LivingEntity
    //   2510: ifeq -> 2540
    //   2513: aload #43
    //   2515: checkcast net/minecraft/world/entity/LivingEntity
    //   2518: astore #44
    //   2520: aload #44
    //   2522: aload #44
    //   2524: invokevirtual m_146908_ : ()F
    //   2527: putfield f_20884_ : F
    //   2530: aload #44
    //   2532: aload #44
    //   2534: invokevirtual m_146908_ : ()F
    //   2537: putfield f_20886_ : F
    //   2540: aload_1
    //   2541: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2544: ldc_w 'canFly'
    //   2547: iconst_1
    //   2548: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2551: aload_1
    //   2552: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2555: ldc_w 'x_power'
    //   2558: aload_1
    //   2559: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2562: getfield f_82479_ : D
    //   2565: ldc2_w 3.0
    //   2568: dmul
    //   2569: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2572: aload_1
    //   2573: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2576: ldc_w 'y_power'
    //   2579: aload_1
    //   2580: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2583: getfield f_82480_ : D
    //   2586: ldc2_w 3.0
    //   2589: dmul
    //   2590: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2593: aload_1
    //   2594: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2597: ldc_w 'z_power'
    //   2600: aload_1
    //   2601: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2604: getfield f_82481_ : D
    //   2607: ldc2_w 3.0
    //   2610: dmul
    //   2611: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2614: aload_1
    //   2615: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2618: aload_1
    //   2619: astore #43
    //   2621: aload #43
    //   2623: dload #12
    //   2625: d2f
    //   2626: invokevirtual m_146922_ : (F)V
    //   2629: aload #43
    //   2631: dload #34
    //   2633: d2f
    //   2634: invokevirtual m_146926_ : (F)V
    //   2637: aload #43
    //   2639: aload #43
    //   2641: invokevirtual m_146908_ : ()F
    //   2644: invokevirtual m_5618_ : (F)V
    //   2647: aload #43
    //   2649: aload #43
    //   2651: invokevirtual m_146908_ : ()F
    //   2654: invokevirtual m_5616_ : (F)V
    //   2657: aload #43
    //   2659: aload #43
    //   2661: invokevirtual m_146908_ : ()F
    //   2664: putfield f_19859_ : F
    //   2667: aload #43
    //   2669: aload #43
    //   2671: invokevirtual m_146909_ : ()F
    //   2674: putfield f_19860_ : F
    //   2677: aload #43
    //   2679: instanceof net/minecraft/world/entity/LivingEntity
    //   2682: ifeq -> 2712
    //   2685: aload #43
    //   2687: checkcast net/minecraft/world/entity/LivingEntity
    //   2690: astore #44
    //   2692: aload #44
    //   2694: aload #44
    //   2696: invokevirtual m_146908_ : ()F
    //   2699: putfield f_20884_ : F
    //   2702: aload #44
    //   2704: aload #44
    //   2706: invokevirtual m_146908_ : ()F
    //   2709: putfield f_20886_ : F
    //   2712: goto -> 2752
    //   2715: aload_1
    //   2716: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2719: ldc_w 'skill'
    //   2722: ldc2_w 101.0
    //   2725: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2728: aload_1
    //   2729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2732: ldc 'cnt1'
    //   2734: ldc2_w 8.0
    //   2737: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2740: aload_1
    //   2741: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2744: ldc 'cnt6'
    //   2746: ldc2_w 5.0
    //   2749: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2752: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #33	-> 0
    //   #34	-> 4
    //   #35	-> 5
    //   #36	-> 7
    //   #37	-> 10
    //   #38	-> 13
    //   #39	-> 16
    //   #40	-> 19
    //   #41	-> 22
    //   #42	-> 25
    //   #43	-> 28
    //   #44	-> 31
    //   #45	-> 34
    //   #46	-> 37
    //   #47	-> 40
    //   #48	-> 43
    //   #49	-> 46
    //   #50	-> 49
    //   #51	-> 52
    //   #52	-> 55
    //   #53	-> 58
    //   #54	-> 61
    //   #55	-> 66
    //   #56	-> 69
    //   #57	-> 72
    //   #58	-> 92
    //   #59	-> 112
    //   #60	-> 129
    //   #61	-> 135
    //   #62	-> 159
    //   #63	-> 180
    //   #64	-> 204
    //   #65	-> 239
    //   #66	-> 257
    //   #67	-> 290
    //   #68	-> 310
    //   #69	-> 343
    //   #70	-> 361
    //   #72	-> 366
    //   #73	-> 394
    //   #74	-> 419
    //   #75	-> 475
    //   #73	-> 501
    //   #77	-> 504
    //   #78	-> 518
    //   #79	-> 531
    //   #80	-> 539
    //   #82	-> 588
    //   #86	-> 631
    //   #87	-> 647
    //   #88	-> 663
    //   #89	-> 675
    //   #90	-> 679
    //   #91	-> 688
    //   #92	-> 701
    //   #93	-> 711
    //   #94	-> 732
    //   #95	-> 761
    //   #96	-> 781
    //   #97	-> 792
    //   #98	-> 803
    //   #99	-> 813
    //   #100	-> 826
    //   #101	-> 839
    //   #102	-> 852
    //   #103	-> 855
    //   #104	-> 865
    //   #105	-> 876
    //   #106	-> 891
    //   #107	-> 901
    //   #108	-> 911
    //   #110	-> 919
    //   #111	-> 958
    //   #112	-> 984
    //   #113	-> 1022
    //   #114	-> 1062
    //   #113	-> 1073
    //   #116	-> 1076
    //   #117	-> 1083
    //   #118	-> 1090
    //   #119	-> 1095
    //   #120	-> 1101
    //   #121	-> 1110
    //   #122	-> 1113
    //   #123	-> 1129
    //   #125	-> 1142
    //   #126	-> 1156
    //   #127	-> 1199
    //   #128	-> 1230
    //   #129	-> 1236
    //   #130	-> 1239
    //   #131	-> 1253
    //   #132	-> 1285
    //   #134	-> 1322
    //   #135	-> 1356
    //   #136	-> 1387
    //   #137	-> 1417
    //   #138	-> 1433
    //   #142	-> 1436
    //   #144	-> 1486
    //   #145	-> 1512
    //   #146	-> 1534
    //   #147	-> 1560
    //   #148	-> 1588
    //   #149	-> 1603
    //   #150	-> 1618
    //   #151	-> 1633
    //   #152	-> 1648
    //   #153	-> 1655
    //   #154	-> 1687
    //   #155	-> 1738
    //   #156	-> 1770
    //   #157	-> 1792
    //   #158	-> 1805
    //   #159	-> 1808
    //   #160	-> 1811
    //   #162	-> 1817
    //   #163	-> 1835
    //   #164	-> 1853
    //   #165	-> 1871
    //   #166	-> 1907
    //   #168	-> 1938
    //   #170	-> 1948
    //   #171	-> 1984
    //   #173	-> 2015
    //   #175	-> 2025
    //   #176	-> 2061
    //   #178	-> 2092
    //   #180	-> 2102
    //   #181	-> 2110
    //   #184	-> 2120
    //   #187	-> 2137
    //   #189	-> 2140
    //   #103	-> 2151
    //   #192	-> 2157
    //   #193	-> 2168
    //   #194	-> 2173
    //   #195	-> 2184
    //   #196	-> 2200
    //   #197	-> 2228
    //   #198	-> 2239
    //   #199	-> 2250
    //   #202	-> 2261
    //   #203	-> 2278
    //   #205	-> 2289
    //   #206	-> 2302
    //   #207	-> 2326
    //   #211	-> 2350
    //   #212	-> 2366
    //   #213	-> 2370
    //   #214	-> 2397
    //   #215	-> 2410
    //   #216	-> 2421
    //   #217	-> 2433
    //   #218	-> 2440
    //   #220	-> 2447
    //   #221	-> 2450
    //   #222	-> 2458
    //   #223	-> 2465
    //   #224	-> 2475
    //   #225	-> 2485
    //   #226	-> 2495
    //   #227	-> 2505
    //   #228	-> 2520
    //   #229	-> 2530
    //   #232	-> 2540
    //   #233	-> 2551
    //   #234	-> 2572
    //   #235	-> 2593
    //   #236	-> 2614
    //   #238	-> 2618
    //   #239	-> 2621
    //   #240	-> 2629
    //   #241	-> 2637
    //   #242	-> 2647
    //   #243	-> 2657
    //   #244	-> 2667
    //   #245	-> 2677
    //   #246	-> 2692
    //   #247	-> 2702
    //   #249	-> 2712
    //   #251	-> 2715
    //   #252	-> 2728
    //   #253	-> 2740
    //   #257	-> 2752
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   148	32	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   193	46	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   270	40	43	_livingEntity9	Lnet/minecraft/world/entity/LivingEntity;
    //   323	38	43	_livingEntity10	Lnet/minecraft/world/entity/LivingEntity;
    //   379	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   407	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   432	8	45	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   457	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   488	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   531	100	43	_level	Lnet/minecraft/world/level/Level;
    //   1337	11	48	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   1371	16	48	_plrCldCheck49	Lnet/minecraft/world/entity/player/Player;
    //   1501	33	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1549	39	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1603	15	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1633	15	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1230	907	47	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1156	984	44	_center	Lnet/minecraft/world/phys/Vec3;
    //   1199	941	45	_entfound	Ljava/util/List;
    //   858	1299	43	index0	I
    //   2213	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2520	20	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2450	90	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   2692	20	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2621	91	43	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2753	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2753	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2746	2	z_center	D
    //   10	2743	4	range	D
    //   13	2740	6	x_pos	D
    //   16	2737	8	y_center	D
    //   19	2734	10	z_pos	D
    //   22	2731	12	yaw	D
    //   25	2728	14	dis	D
    //   28	2725	16	x_knockback	D
    //   31	2722	18	CNT6	D
    //   34	2719	20	x_center	D
    //   37	2716	22	y_power	D
    //   40	2713	24	z_power	D
    //   43	2710	26	rad	D
    //   46	2707	28	x_power	D
    //   49	2704	30	num1	D
    //   52	2701	32	z_knockback	D
    //   55	2698	34	pitch	D
    //   58	2695	36	y_pos	D
    //   61	2692	38	y_knockback	D
    //   66	2687	40	old_health	Lnet/minecraft/world/item/ItemStack;
    //   69	2684	41	player	Z
    //   72	2681	42	logic_a	Z
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1199	941	45	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueBluePunchProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */