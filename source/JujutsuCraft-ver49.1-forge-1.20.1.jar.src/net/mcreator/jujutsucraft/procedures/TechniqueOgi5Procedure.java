package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueOgi5Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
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
    //   39: dconst_0
    //   40: dstore #27
    //   42: dconst_0
    //   43: dstore #29
    //   45: dconst_0
    //   46: dstore #31
    //   48: dconst_0
    //   49: dstore #33
    //   51: dconst_0
    //   52: dstore #35
    //   54: dconst_0
    //   55: dstore #37
    //   57: dconst_0
    //   58: dstore #39
    //   60: dconst_0
    //   61: dstore #41
    //   63: dconst_0
    //   64: dstore #43
    //   66: dconst_0
    //   67: dstore #45
    //   69: dconst_0
    //   70: dstore #47
    //   72: dconst_0
    //   73: dstore #49
    //   75: dconst_0
    //   76: dstore #51
    //   78: dconst_0
    //   79: dstore #53
    //   81: aload #7
    //   83: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   86: ldc 'cnt1'
    //   88: aload #7
    //   90: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   93: ldc 'cnt1'
    //   95: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   98: dconst_1
    //   99: dadd
    //   100: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   103: aload #7
    //   105: instanceof net/minecraft/world/entity/LivingEntity
    //   108: ifeq -> 150
    //   111: aload #7
    //   113: checkcast net/minecraft/world/entity/LivingEntity
    //   116: astore #55
    //   118: aload #55
    //   120: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   123: invokevirtual m_5776_ : ()Z
    //   126: ifne -> 150
    //   129: aload #55
    //   131: new net/minecraft/world/effect/MobEffectInstance
    //   134: dup
    //   135: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   138: bipush #10
    //   140: iconst_4
    //   141: iconst_0
    //   142: iconst_0
    //   143: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   146: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   149: pop
    //   150: aload #7
    //   152: instanceof net/minecraft/world/entity/LivingEntity
    //   155: ifeq -> 212
    //   158: aload #7
    //   160: checkcast net/minecraft/world/entity/LivingEntity
    //   163: astore #55
    //   165: aload #55
    //   167: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   170: invokevirtual m_5776_ : ()Z
    //   173: ifne -> 212
    //   176: aload #55
    //   178: new net/minecraft/world/effect/MobEffectInstance
    //   181: dup
    //   182: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   185: invokevirtual get : ()Ljava/lang/Object;
    //   188: checkcast net/minecraft/world/effect/MobEffect
    //   191: aload #7
    //   193: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   196: ldc 'COOLDOWN_TICKS'
    //   198: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   201: d2i
    //   202: iconst_0
    //   203: iconst_0
    //   204: iconst_0
    //   205: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   208: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   211: pop
    //   212: dconst_1
    //   213: aload #7
    //   215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   218: ldc 'cnt6'
    //   220: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   223: ldc2_w 0.1
    //   226: dmul
    //   227: dadd
    //   228: dstore #51
    //   230: aload #7
    //   232: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   235: dconst_1
    //   236: aload #7
    //   238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   241: ldc 'cnt10'
    //   243: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   246: dadd
    //   247: dmul
    //   248: dstore #53
    //   250: aload #7
    //   252: invokevirtual m_146908_ : ()F
    //   255: ldc 90.0
    //   257: fadd
    //   258: f2d
    //   259: invokestatic toRadians : (D)D
    //   262: dstore #47
    //   264: aload #7
    //   266: invokevirtual m_146909_ : ()F
    //   269: f2d
    //   270: invokestatic toRadians : (D)D
    //   273: dstore #45
    //   275: aload #7
    //   277: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   280: ldc 'cnt1'
    //   282: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   285: ldc2_w 15.0
    //   288: dcmpg
    //   289: ifge -> 1318
    //   292: aload #7
    //   294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   297: ldc 'x_pos'
    //   299: aload #7
    //   301: invokevirtual m_20185_ : ()D
    //   304: dload #47
    //   306: invokestatic cos : (D)D
    //   309: dload #45
    //   311: invokestatic cos : (D)D
    //   314: dmul
    //   315: ldc -3.0
    //   317: aload #7
    //   319: invokevirtual m_20205_ : ()F
    //   322: fsub
    //   323: f2d
    //   324: dmul
    //   325: dadd
    //   326: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   329: aload #7
    //   331: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   334: ldc 'y_pos'
    //   336: aload #7
    //   338: invokevirtual m_20186_ : ()D
    //   341: dload #45
    //   343: invokestatic sin : (D)D
    //   346: ldc2_w -1.0
    //   349: dmul
    //   350: ldc -3.0
    //   352: aload #7
    //   354: invokevirtual m_20205_ : ()F
    //   357: fsub
    //   358: f2d
    //   359: dmul
    //   360: dadd
    //   361: aload #7
    //   363: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   366: ldc 'cnt1'
    //   368: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   371: ldc2_w 0.25
    //   374: dmul
    //   375: dadd
    //   376: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   379: aload #7
    //   381: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   384: ldc 'z_pos'
    //   386: aload #7
    //   388: invokevirtual m_20189_ : ()D
    //   391: dload #47
    //   393: invokestatic sin : (D)D
    //   396: dload #45
    //   398: invokestatic cos : (D)D
    //   401: dmul
    //   402: ldc -3.0
    //   404: aload #7
    //   406: invokevirtual m_20205_ : ()F
    //   409: fsub
    //   410: f2d
    //   411: dmul
    //   412: dadd
    //   413: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   416: aload #7
    //   418: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   421: ldc 'x_pos'
    //   423: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   426: dstore #15
    //   428: aload #7
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'y_pos'
    //   435: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   438: dstore #17
    //   440: aload #7
    //   442: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   445: ldc 'z_pos'
    //   447: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   450: dstore #19
    //   452: aload #7
    //   454: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   457: ldc 'cnt1'
    //   459: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   462: dconst_1
    //   463: dcmpl
    //   464: ifne -> 588
    //   467: aload_0
    //   468: instanceof net/minecraft/world/level/Level
    //   471: ifeq -> 564
    //   474: aload_0
    //   475: checkcast net/minecraft/world/level/Level
    //   478: astore #55
    //   480: aload #55
    //   482: invokevirtual m_5776_ : ()Z
    //   485: ifne -> 529
    //   488: aload #55
    //   490: aconst_null
    //   491: dload_1
    //   492: dload_3
    //   493: dload #5
    //   495: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   498: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   501: new net/minecraft/resources/ResourceLocation
    //   504: dup
    //   505: ldc 'entity.blaze.shoot'
    //   507: invokespecial <init> : (Ljava/lang/String;)V
    //   510: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   515: checkcast net/minecraft/sounds/SoundEvent
    //   518: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   521: fconst_1
    //   522: fconst_1
    //   523: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   526: goto -> 564
    //   529: aload #55
    //   531: dload_1
    //   532: dload_3
    //   533: dload #5
    //   535: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   538: new net/minecraft/resources/ResourceLocation
    //   541: dup
    //   542: ldc 'entity.blaze.shoot'
    //   544: invokespecial <init> : (Ljava/lang/String;)V
    //   547: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   552: checkcast net/minecraft/sounds/SoundEvent
    //   555: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   558: fconst_1
    //   559: fconst_1
    //   560: iconst_0
    //   561: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   564: aload #7
    //   566: instanceof net/minecraft/world/entity/LivingEntity
    //   569: ifeq -> 588
    //   572: aload #7
    //   574: checkcast net/minecraft/world/entity/LivingEntity
    //   577: astore #55
    //   579: aload #55
    //   581: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   584: iconst_1
    //   585: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   588: aload #7
    //   590: invokevirtual m_20185_ : ()D
    //   593: dstore #15
    //   595: aload #7
    //   597: invokevirtual m_20186_ : ()D
    //   600: aload #7
    //   602: invokevirtual m_20206_ : ()F
    //   605: f2d
    //   606: ldc2_w 0.5
    //   609: dmul
    //   610: dadd
    //   611: dstore #17
    //   613: aload #7
    //   615: invokevirtual m_20189_ : ()D
    //   618: dstore #19
    //   620: aload #7
    //   622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   625: ldc 'cnt1'
    //   627: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   630: ldc2_w 14.0
    //   633: dcmpl
    //   634: iflt -> 1262
    //   637: aload #7
    //   639: instanceof net/minecraft/world/entity/Mob
    //   642: ifeq -> 660
    //   645: aload #7
    //   647: checkcast net/minecraft/world/entity/Mob
    //   650: astore #55
    //   652: aload #55
    //   654: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   657: goto -> 661
    //   660: aconst_null
    //   661: instanceof net/minecraft/world/entity/LivingEntity
    //   664: ifeq -> 875
    //   667: aload #7
    //   669: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   672: ldc 'PRESS_Z'
    //   674: iconst_0
    //   675: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   678: aload #7
    //   680: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   683: ldc2_w 12.0
    //   686: dcmpl
    //   687: ifle -> 847
    //   690: aload #7
    //   692: instanceof net/minecraft/world/entity/Mob
    //   695: ifeq -> 713
    //   698: aload #7
    //   700: checkcast net/minecraft/world/entity/Mob
    //   703: astore #56
    //   705: aload #56
    //   707: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   710: goto -> 714
    //   713: aconst_null
    //   714: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   717: ldc 'skill'
    //   719: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   722: dconst_0
    //   723: dcmpl
    //   724: ifeq -> 836
    //   727: aload #7
    //   729: instanceof net/minecraft/world/entity/Mob
    //   732: ifeq -> 750
    //   735: aload #7
    //   737: checkcast net/minecraft/world/entity/Mob
    //   740: astore #57
    //   742: aload #57
    //   744: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   747: goto -> 751
    //   750: aconst_null
    //   751: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   754: ldc 'skill'
    //   756: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   759: dconst_0
    //   760: dcmpl
    //   761: ifeq -> 799
    //   764: aload #7
    //   766: instanceof net/minecraft/world/entity/Mob
    //   769: ifeq -> 787
    //   772: aload #7
    //   774: checkcast net/minecraft/world/entity/Mob
    //   777: astore #58
    //   779: aload #58
    //   781: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   784: goto -> 788
    //   787: aconst_null
    //   788: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   791: ldc 'attack'
    //   793: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   796: ifne -> 836
    //   799: aload #7
    //   801: instanceof net/minecraft/world/entity/Mob
    //   804: ifeq -> 822
    //   807: aload #7
    //   809: checkcast net/minecraft/world/entity/Mob
    //   812: astore #59
    //   814: aload #59
    //   816: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   819: goto -> 823
    //   822: aconst_null
    //   823: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   826: ldc 'Damage'
    //   828: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   831: dconst_0
    //   832: dcmpl
    //   833: ifne -> 847
    //   836: aload #7
    //   838: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   841: ldc 'PRESS_Z'
    //   843: iconst_1
    //   844: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   847: aload #7
    //   849: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   852: ldc 'cnt6'
    //   854: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   857: ldc2_w 5.0
    //   860: dcmpl
    //   861: iflt -> 875
    //   864: aload #7
    //   866: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   869: ldc 'PRESS_Z'
    //   871: iconst_0
    //   872: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   875: aload #7
    //   877: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   880: ldc 'PRESS_Z'
    //   882: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   885: ifeq -> 914
    //   888: aload #7
    //   890: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   893: ldc 'cnt1'
    //   895: aload #7
    //   897: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   900: ldc 'cnt1'
    //   902: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   905: ldc2_w 13.0
    //   908: invokestatic min : (DD)D
    //   911: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   914: aload #7
    //   916: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   919: ldc 'cnt6'
    //   921: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   924: ldc2_w 5.0
    //   927: dcmpg
    //   928: ifge -> 1018
    //   931: aload #7
    //   933: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   936: ldc 'cnt6'
    //   938: aload #7
    //   940: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   943: ldc 'cnt6'
    //   945: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   948: ldc2_w 0.1
    //   951: dadd
    //   952: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   955: aload #7
    //   957: instanceof net/minecraft/world/entity/player/Player
    //   960: ifeq -> 1145
    //   963: aload #7
    //   965: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   968: aconst_null
    //   969: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   972: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   975: dup
    //   976: invokespecial <init> : ()V
    //   979: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   982: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   985: getfield PlayerCursePowerChange : D
    //   988: ldc2_w 2.0
    //   991: dsub
    //   992: dstore #55
    //   994: aload #7
    //   996: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   999: aconst_null
    //   1000: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1003: dload #55
    //   1005: aload #7
    //   1007: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1012: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1015: goto -> 1145
    //   1018: aload #7
    //   1020: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1023: ldc 'cnt6'
    //   1025: ldc2_w 5.0
    //   1028: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1031: aload #7
    //   1033: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1036: ldc_w 'cnt7'
    //   1039: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1042: dconst_0
    //   1043: dcmpl
    //   1044: ifne -> 1145
    //   1047: aload #7
    //   1049: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1052: ldc_w 'cnt7'
    //   1055: dconst_1
    //   1056: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1059: aload_0
    //   1060: instanceof net/minecraft/world/level/Level
    //   1063: ifeq -> 1097
    //   1066: aload_0
    //   1067: checkcast net/minecraft/world/level/Level
    //   1070: astore #55
    //   1072: aload #55
    //   1074: invokevirtual m_5776_ : ()Z
    //   1077: ifne -> 1097
    //   1080: aload #55
    //   1082: aconst_null
    //   1083: dload #15
    //   1085: dload #17
    //   1087: dload #19
    //   1089: fconst_0
    //   1090: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1093: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1096: pop
    //   1097: aload_0
    //   1098: instanceof net/minecraft/server/level/ServerLevel
    //   1101: ifeq -> 1145
    //   1104: aload_0
    //   1105: checkcast net/minecraft/server/level/ServerLevel
    //   1108: astore #55
    //   1110: aload #55
    //   1112: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1115: invokevirtual get : ()Ljava/lang/Object;
    //   1118: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1121: dload #15
    //   1123: dload #17
    //   1125: dload #19
    //   1127: bipush #20
    //   1129: ldc2_w 0.5
    //   1132: ldc2_w 0.5
    //   1135: ldc2_w 0.5
    //   1138: ldc2_w 0.5
    //   1141: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1144: pop
    //   1145: aload #7
    //   1147: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1150: ldc 'cnt6'
    //   1152: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1155: ldc2_w 5.0
    //   1158: dcmpl
    //   1159: iflt -> 1262
    //   1162: aload_0
    //   1163: instanceof net/minecraft/server/level/ServerLevel
    //   1166: ifeq -> 1212
    //   1169: aload_0
    //   1170: checkcast net/minecraft/server/level/ServerLevel
    //   1173: astore #55
    //   1175: aload #55
    //   1177: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1180: invokevirtual get : ()Ljava/lang/Object;
    //   1183: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1186: dload #15
    //   1188: aload #7
    //   1190: invokevirtual m_20186_ : ()D
    //   1193: dload #19
    //   1195: iconst_5
    //   1196: ldc2_w 0.25
    //   1199: ldc2_w 0.1
    //   1202: ldc2_w 0.25
    //   1205: ldc2_w 0.5
    //   1208: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1211: pop
    //   1212: aload_0
    //   1213: instanceof net/minecraft/server/level/ServerLevel
    //   1216: ifeq -> 1262
    //   1219: aload_0
    //   1220: checkcast net/minecraft/server/level/ServerLevel
    //   1223: astore #55
    //   1225: aload #55
    //   1227: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1230: invokevirtual get : ()Ljava/lang/Object;
    //   1233: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1236: dload #15
    //   1238: aload #7
    //   1240: invokevirtual m_20186_ : ()D
    //   1243: dload #19
    //   1245: iconst_2
    //   1246: ldc2_w 0.25
    //   1249: ldc2_w 0.1
    //   1252: ldc2_w 0.25
    //   1255: ldc2_w 0.5
    //   1258: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1261: pop
    //   1262: aload_0
    //   1263: instanceof net/minecraft/server/level/ServerLevel
    //   1266: ifeq -> 1315
    //   1269: aload_0
    //   1270: checkcast net/minecraft/server/level/ServerLevel
    //   1273: astore #55
    //   1275: aload #55
    //   1277: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1280: invokevirtual get : ()Ljava/lang/Object;
    //   1283: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1286: dload #15
    //   1288: aload #7
    //   1290: invokevirtual m_20186_ : ()D
    //   1293: dload #19
    //   1295: iconst_5
    //   1296: ldc2_w 0.25
    //   1299: ldc2_w 0.25
    //   1302: ldc2_w 0.25
    //   1305: dload #51
    //   1307: ldc2_w 0.1
    //   1310: dmul
    //   1311: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1314: pop
    //   1315: goto -> 2856
    //   1318: aload #7
    //   1320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1323: ldc 'cnt1'
    //   1325: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1328: ldc2_w 15.0
    //   1331: dcmpl
    //   1332: ifne -> 1943
    //   1335: aload_0
    //   1336: instanceof net/minecraft/world/level/Level
    //   1339: ifeq -> 1434
    //   1342: aload_0
    //   1343: checkcast net/minecraft/world/level/Level
    //   1346: astore #55
    //   1348: aload #55
    //   1350: invokevirtual m_5776_ : ()Z
    //   1353: ifne -> 1398
    //   1356: aload #55
    //   1358: aconst_null
    //   1359: dload_1
    //   1360: dload_3
    //   1361: dload #5
    //   1363: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1366: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1369: new net/minecraft/resources/ResourceLocation
    //   1372: dup
    //   1373: ldc_w 'entity.ender_dragon.growl'
    //   1376: invokespecial <init> : (Ljava/lang/String;)V
    //   1379: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1384: checkcast net/minecraft/sounds/SoundEvent
    //   1387: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1390: fconst_1
    //   1391: fconst_1
    //   1392: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1395: goto -> 1434
    //   1398: aload #55
    //   1400: dload_1
    //   1401: dload_3
    //   1402: dload #5
    //   1404: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1407: new net/minecraft/resources/ResourceLocation
    //   1410: dup
    //   1411: ldc_w 'entity.ender_dragon.growl'
    //   1414: invokespecial <init> : (Ljava/lang/String;)V
    //   1417: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1422: checkcast net/minecraft/sounds/SoundEvent
    //   1425: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1428: fconst_1
    //   1429: fconst_1
    //   1430: iconst_0
    //   1431: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1434: aload_0
    //   1435: instanceof net/minecraft/world/level/Level
    //   1438: ifeq -> 1531
    //   1441: aload_0
    //   1442: checkcast net/minecraft/world/level/Level
    //   1445: astore #55
    //   1447: aload #55
    //   1449: invokevirtual m_5776_ : ()Z
    //   1452: ifne -> 1496
    //   1455: aload #55
    //   1457: aconst_null
    //   1458: dload_1
    //   1459: dload_3
    //   1460: dload #5
    //   1462: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1465: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1468: new net/minecraft/resources/ResourceLocation
    //   1471: dup
    //   1472: ldc 'entity.blaze.shoot'
    //   1474: invokespecial <init> : (Ljava/lang/String;)V
    //   1477: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1482: checkcast net/minecraft/sounds/SoundEvent
    //   1485: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1488: fconst_1
    //   1489: fconst_1
    //   1490: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1493: goto -> 1531
    //   1496: aload #55
    //   1498: dload_1
    //   1499: dload_3
    //   1500: dload #5
    //   1502: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1505: new net/minecraft/resources/ResourceLocation
    //   1508: dup
    //   1509: ldc 'entity.blaze.shoot'
    //   1511: invokespecial <init> : (Ljava/lang/String;)V
    //   1514: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1519: checkcast net/minecraft/sounds/SoundEvent
    //   1522: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1525: fconst_1
    //   1526: fconst_1
    //   1527: iconst_0
    //   1528: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1531: aload #7
    //   1533: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1536: ldc 'x_pos'
    //   1538: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1541: dstore #15
    //   1543: aload #7
    //   1545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1548: ldc 'y_pos'
    //   1550: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1553: dstore #17
    //   1555: aload #7
    //   1557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1560: ldc 'z_pos'
    //   1562: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1565: dstore #19
    //   1567: aload_0
    //   1568: instanceof net/minecraft/server/level/ServerLevel
    //   1571: ifeq -> 1858
    //   1574: aload_0
    //   1575: checkcast net/minecraft/server/level/ServerLevel
    //   1578: astore #55
    //   1580: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.FLAME_TIGER : Lnet/minecraftforge/registries/RegistryObject;
    //   1583: invokevirtual get : ()Ljava/lang/Object;
    //   1586: checkcast net/minecraft/world/entity/EntityType
    //   1589: aload #55
    //   1591: aconst_null
    //   1592: aconst_null
    //   1593: dload #15
    //   1595: dload #17
    //   1597: dload #19
    //   1599: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1602: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1605: iconst_0
    //   1606: iconst_0
    //   1607: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1610: astore #56
    //   1612: aload #56
    //   1614: ifnull -> 1858
    //   1617: aload #56
    //   1619: aload_0
    //   1620: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1625: invokeinterface m_188501_ : ()F
    //   1630: ldc_w 360.0
    //   1633: fmul
    //   1634: invokevirtual m_146922_ : (F)V
    //   1637: aload #7
    //   1639: aload #56
    //   1641: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1644: aload #56
    //   1646: astore #57
    //   1648: aload #57
    //   1650: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1653: invokevirtual m_5776_ : ()Z
    //   1656: ifne -> 1751
    //   1659: aload #57
    //   1661: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1664: ifnull -> 1751
    //   1667: aload #57
    //   1669: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1672: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1675: new net/minecraft/commands/CommandSourceStack
    //   1678: dup
    //   1679: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1682: aload #57
    //   1684: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1687: aload #57
    //   1689: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1692: aload #57
    //   1694: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1697: instanceof net/minecraft/server/level/ServerLevel
    //   1700: ifeq -> 1714
    //   1703: aload #57
    //   1705: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1708: checkcast net/minecraft/server/level/ServerLevel
    //   1711: goto -> 1715
    //   1714: aconst_null
    //   1715: iconst_4
    //   1716: aload #57
    //   1718: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1721: invokeinterface getString : ()Ljava/lang/String;
    //   1726: aload #57
    //   1728: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1731: aload #57
    //   1733: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1736: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1739: aload #57
    //   1741: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1744: ldc_w 'data merge entity @s {NoGravity:1b,Silent:1b,Invulnerable:1b}'
    //   1747: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1750: pop
    //   1751: aload #56
    //   1753: astore #57
    //   1755: aload #57
    //   1757: aload #7
    //   1759: invokevirtual m_146908_ : ()F
    //   1762: invokevirtual m_146922_ : (F)V
    //   1765: aload #57
    //   1767: aload #7
    //   1769: invokevirtual m_146909_ : ()F
    //   1772: invokevirtual m_146926_ : (F)V
    //   1775: aload #57
    //   1777: aload #57
    //   1779: invokevirtual m_146908_ : ()F
    //   1782: invokevirtual m_5618_ : (F)V
    //   1785: aload #57
    //   1787: aload #57
    //   1789: invokevirtual m_146908_ : ()F
    //   1792: invokevirtual m_5616_ : (F)V
    //   1795: aload #57
    //   1797: aload #57
    //   1799: invokevirtual m_146908_ : ()F
    //   1802: putfield f_19859_ : F
    //   1805: aload #57
    //   1807: aload #57
    //   1809: invokevirtual m_146909_ : ()F
    //   1812: putfield f_19860_ : F
    //   1815: aload #57
    //   1817: instanceof net/minecraft/world/entity/LivingEntity
    //   1820: ifeq -> 1850
    //   1823: aload #57
    //   1825: checkcast net/minecraft/world/entity/LivingEntity
    //   1828: astore #58
    //   1830: aload #58
    //   1832: aload #58
    //   1834: invokevirtual m_146908_ : ()F
    //   1837: putfield f_20884_ : F
    //   1840: aload #58
    //   1842: aload #58
    //   1844: invokevirtual m_146908_ : ()F
    //   1847: putfield f_20886_ : F
    //   1850: aload #55
    //   1852: aload #56
    //   1854: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1857: pop
    //   1858: aload #7
    //   1860: instanceof net/minecraft/world/entity/LivingEntity
    //   1863: ifeq -> 1882
    //   1866: aload #7
    //   1868: checkcast net/minecraft/world/entity/LivingEntity
    //   1871: astore #55
    //   1873: aload #55
    //   1875: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1878: iconst_1
    //   1879: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1882: aload #7
    //   1884: instanceof net/minecraft/world/entity/LivingEntity
    //   1887: ifeq -> 1937
    //   1890: aload #7
    //   1892: checkcast net/minecraft/world/entity/LivingEntity
    //   1895: astore #55
    //   1897: aload #55
    //   1899: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1902: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1905: invokevirtual get : ()Ljava/lang/Object;
    //   1908: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1911: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1914: ifeq -> 1937
    //   1917: aload #55
    //   1919: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1922: invokevirtual get : ()Ljava/lang/Object;
    //   1925: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1928: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1931: ldc2_w 4.0
    //   1934: invokevirtual m_22100_ : (D)V
    //   1937: aload_0
    //   1938: aload #7
    //   1940: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1943: aload #7
    //   1945: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1948: ldc 'cnt1'
    //   1950: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1953: ldc2_w 14.5
    //   1956: dsub
    //   1957: ldc2_w 0.6
    //   1960: dmul
    //   1961: ldc2_w 12.0
    //   1964: invokestatic min : (DD)D
    //   1967: dload #51
    //   1969: dmul
    //   1970: dload #53
    //   1972: dmul
    //   1973: dstore #11
    //   1975: iconst_0
    //   1976: istore #55
    //   1978: iload #55
    //   1980: bipush #72
    //   1982: if_icmpge -> 2081
    //   1985: dload #13
    //   1987: ldc2_w 10.0
    //   1990: invokestatic toRadians : (D)D
    //   1993: invokestatic random : ()D
    //   1996: dmul
    //   1997: dadd
    //   1998: dstore #13
    //   2000: dload_1
    //   2001: dload #13
    //   2003: invokestatic cos : (D)D
    //   2006: dload #11
    //   2008: dmul
    //   2009: dadd
    //   2010: dstore #15
    //   2012: dload_3
    //   2013: dstore #17
    //   2015: dload #5
    //   2017: dload #13
    //   2019: invokestatic sin : (D)D
    //   2022: dload #11
    //   2024: dmul
    //   2025: dadd
    //   2026: dstore #19
    //   2028: aload_0
    //   2029: instanceof net/minecraft/server/level/ServerLevel
    //   2032: ifeq -> 2075
    //   2035: aload_0
    //   2036: checkcast net/minecraft/server/level/ServerLevel
    //   2039: astore #56
    //   2041: aload #56
    //   2043: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2046: invokevirtual get : ()Ljava/lang/Object;
    //   2049: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2052: dload #15
    //   2054: dload #17
    //   2056: dload #19
    //   2058: iconst_1
    //   2059: ldc2_w 0.1
    //   2062: ldc2_w 0.1
    //   2065: ldc2_w 0.1
    //   2068: ldc2_w 0.05
    //   2071: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2074: pop
    //   2075: iinc #55, 1
    //   2078: goto -> 1978
    //   2081: aload #7
    //   2083: invokevirtual m_20185_ : ()D
    //   2086: dload #47
    //   2088: invokestatic cos : (D)D
    //   2091: dload #45
    //   2093: invokestatic cos : (D)D
    //   2096: dmul
    //   2097: dload #11
    //   2099: aload #7
    //   2101: invokevirtual m_20205_ : ()F
    //   2104: f2d
    //   2105: dadd
    //   2106: dmul
    //   2107: dadd
    //   2108: aload #7
    //   2110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2113: ldc 'x_pos'
    //   2115: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2118: dsub
    //   2119: dstore #43
    //   2121: aload #7
    //   2123: invokevirtual m_20186_ : ()D
    //   2126: aload #7
    //   2128: invokevirtual m_20206_ : ()F
    //   2131: f2d
    //   2132: ldc2_w 0.7
    //   2135: dmul
    //   2136: dadd
    //   2137: dload #45
    //   2139: invokestatic sin : (D)D
    //   2142: ldc2_w -1.0
    //   2145: dmul
    //   2146: dload #11
    //   2148: aload #7
    //   2150: invokevirtual m_20205_ : ()F
    //   2153: f2d
    //   2154: dadd
    //   2155: dmul
    //   2156: dadd
    //   2157: aload #7
    //   2159: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2162: ldc 'y_pos'
    //   2164: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2167: dsub
    //   2168: dstore #39
    //   2170: aload #7
    //   2172: invokevirtual m_20189_ : ()D
    //   2175: dload #47
    //   2177: invokestatic sin : (D)D
    //   2180: dload #45
    //   2182: invokestatic cos : (D)D
    //   2185: dmul
    //   2186: dload #11
    //   2188: aload #7
    //   2190: invokevirtual m_20205_ : ()F
    //   2193: f2d
    //   2194: dadd
    //   2195: dmul
    //   2196: dadd
    //   2197: aload #7
    //   2199: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2202: ldc 'z_pos'
    //   2204: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2207: dsub
    //   2208: dstore #41
    //   2210: dload #43
    //   2212: ldc2_w 2.0
    //   2215: invokestatic pow : (DD)D
    //   2218: dload #39
    //   2220: ldc2_w 2.0
    //   2223: invokestatic pow : (DD)D
    //   2226: dadd
    //   2227: dload #41
    //   2229: ldc2_w 2.0
    //   2232: invokestatic pow : (DD)D
    //   2235: dadd
    //   2236: invokestatic sqrt : (D)D
    //   2239: dstore #11
    //   2241: dload #11
    //   2243: dconst_1
    //   2244: dcmpl
    //   2245: ifle -> 2275
    //   2248: dload #43
    //   2250: dload #11
    //   2252: ddiv
    //   2253: dconst_1
    //   2254: dmul
    //   2255: dstore #43
    //   2257: dload #39
    //   2259: dload #11
    //   2261: ddiv
    //   2262: dconst_1
    //   2263: dmul
    //   2264: dstore #39
    //   2266: dload #41
    //   2268: dload #11
    //   2270: ddiv
    //   2271: dconst_1
    //   2272: dmul
    //   2273: dstore #41
    //   2275: aload #7
    //   2277: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2280: ldc 'x_pos'
    //   2282: aload #7
    //   2284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2287: ldc 'x_pos'
    //   2289: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2292: dload #43
    //   2294: dadd
    //   2295: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2298: aload #7
    //   2300: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2303: ldc 'y_pos'
    //   2305: aload #7
    //   2307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2310: ldc 'y_pos'
    //   2312: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2315: dload #39
    //   2317: dadd
    //   2318: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2321: aload #7
    //   2323: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2326: ldc 'z_pos'
    //   2328: aload #7
    //   2330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2333: ldc 'z_pos'
    //   2335: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2338: dload #41
    //   2340: dadd
    //   2341: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2344: aload #7
    //   2346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2349: ldc 'x_pos'
    //   2351: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2354: dstore #15
    //   2356: aload #7
    //   2358: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2361: ldc 'y_pos'
    //   2363: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2366: dstore #17
    //   2368: aload #7
    //   2370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2373: ldc 'z_pos'
    //   2375: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2378: dstore #19
    //   2380: aload_0
    //   2381: instanceof net/minecraft/server/level/ServerLevel
    //   2384: ifeq -> 2436
    //   2387: aload_0
    //   2388: checkcast net/minecraft/server/level/ServerLevel
    //   2391: astore #55
    //   2393: aload #55
    //   2395: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2398: invokevirtual get : ()Ljava/lang/Object;
    //   2401: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2404: dload #15
    //   2406: dload #17
    //   2408: dload #19
    //   2410: ldc2_w 15.0
    //   2413: dload #51
    //   2415: dmul
    //   2416: d2i
    //   2417: ldc2_w 1.2
    //   2420: ldc2_w 1.2
    //   2423: ldc2_w 1.2
    //   2426: ldc2_w 0.1
    //   2429: dload #51
    //   2431: dmul
    //   2432: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2435: pop
    //   2436: aload #7
    //   2438: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2441: ldc 'Damage'
    //   2443: ldc2_w 21.0
    //   2446: dload #51
    //   2448: dmul
    //   2449: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2452: aload #7
    //   2454: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2457: ldc_w 'Range'
    //   2460: ldc2_w 5.0
    //   2463: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2466: aload #7
    //   2468: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2471: ldc_w 'knockback'
    //   2474: dconst_1
    //   2475: dload #51
    //   2477: dmul
    //   2478: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2481: aload #7
    //   2483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2486: ldc_w 'effect'
    //   2489: ldc2_w 5.0
    //   2492: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2495: aload #7
    //   2497: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2500: ldc_w 'projectile_type'
    //   2503: ldc2_w 2.0
    //   2506: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2509: aload #7
    //   2511: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2514: ldc 'attack'
    //   2516: iconst_1
    //   2517: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2520: aload_0
    //   2521: dload #15
    //   2523: dload #17
    //   2525: dload #19
    //   2527: aload #7
    //   2529: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2532: aload_0
    //   2533: dload #15
    //   2535: dload #17
    //   2537: dload #19
    //   2539: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2542: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   2547: invokevirtual m_60815_ : ()Z
    //   2550: ifeq -> 2856
    //   2553: aload_0
    //   2554: instanceof net/minecraft/server/level/ServerLevel
    //   2557: ifeq -> 2609
    //   2560: aload_0
    //   2561: checkcast net/minecraft/server/level/ServerLevel
    //   2564: astore #55
    //   2566: aload #55
    //   2568: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2571: invokevirtual get : ()Ljava/lang/Object;
    //   2574: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2577: dload #15
    //   2579: dload #17
    //   2581: dload #19
    //   2583: ldc2_w 25.0
    //   2586: dload #51
    //   2588: dmul
    //   2589: d2i
    //   2590: ldc2_w 0.3
    //   2593: ldc2_w 0.3
    //   2596: ldc2_w 0.3
    //   2599: ldc2_w 0.5
    //   2602: dload #51
    //   2604: dmul
    //   2605: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2608: pop
    //   2609: aload_0
    //   2610: instanceof net/minecraft/server/level/ServerLevel
    //   2613: ifeq -> 2659
    //   2616: aload_0
    //   2617: checkcast net/minecraft/server/level/ServerLevel
    //   2620: astore #55
    //   2622: aload #55
    //   2624: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2627: dload #15
    //   2629: dload #17
    //   2631: dload #19
    //   2633: ldc2_w 5.0
    //   2636: dload #51
    //   2638: dmul
    //   2639: d2i
    //   2640: ldc2_w 0.3
    //   2643: ldc2_w 0.3
    //   2646: ldc2_w 0.3
    //   2649: ldc2_w 0.5
    //   2652: dload #51
    //   2654: dmul
    //   2655: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2658: pop
    //   2659: aload_0
    //   2660: instanceof net/minecraft/world/level/Level
    //   2663: ifeq -> 2766
    //   2666: aload_0
    //   2667: checkcast net/minecraft/world/level/Level
    //   2670: astore #55
    //   2672: aload #55
    //   2674: invokevirtual m_5776_ : ()Z
    //   2677: ifne -> 2726
    //   2680: aload #55
    //   2682: aconst_null
    //   2683: dload #15
    //   2685: dload #17
    //   2687: dload #19
    //   2689: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2692: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2695: new net/minecraft/resources/ResourceLocation
    //   2698: dup
    //   2699: ldc_w 'block.end_gateway.spawn'
    //   2702: invokespecial <init> : (Ljava/lang/String;)V
    //   2705: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2710: checkcast net/minecraft/sounds/SoundEvent
    //   2713: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2716: ldc_w 0.5
    //   2719: fconst_1
    //   2720: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2723: goto -> 2766
    //   2726: aload #55
    //   2728: dload #15
    //   2730: dload #17
    //   2732: dload #19
    //   2734: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2737: new net/minecraft/resources/ResourceLocation
    //   2740: dup
    //   2741: ldc_w 'block.end_gateway.spawn'
    //   2744: invokespecial <init> : (Ljava/lang/String;)V
    //   2747: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2752: checkcast net/minecraft/sounds/SoundEvent
    //   2755: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2758: ldc_w 0.5
    //   2761: fconst_1
    //   2762: iconst_0
    //   2763: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2766: aload #7
    //   2768: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2771: ldc_w 'BlockDamage'
    //   2774: ldc2_w 0.5
    //   2777: aload #7
    //   2779: instanceof net/minecraft/world/entity/LivingEntity
    //   2782: ifeq -> 2817
    //   2785: aload #7
    //   2787: checkcast net/minecraft/world/entity/LivingEntity
    //   2790: astore #55
    //   2792: aload #55
    //   2794: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2797: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2800: ifeq -> 2817
    //   2803: aload #55
    //   2805: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2808: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2811: invokevirtual m_19564_ : ()I
    //   2814: goto -> 2818
    //   2817: iconst_0
    //   2818: i2d
    //   2819: ldc2_w 0.5
    //   2822: dmul
    //   2823: dadd
    //   2824: dload #51
    //   2826: dmul
    //   2827: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2830: aload #7
    //   2832: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2835: ldc_w 'BlockRange'
    //   2838: ldc2_w 4.0
    //   2841: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2844: aload_0
    //   2845: dload #15
    //   2847: dload #17
    //   2849: dload #19
    //   2851: aload #7
    //   2853: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2856: aload #7
    //   2858: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2861: ldc 'cnt1'
    //   2863: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2866: ldc2_w 15.0
    //   2869: ldc2_w 20.0
    //   2872: dload #51
    //   2874: dmul
    //   2875: dadd
    //   2876: dcmpl
    //   2877: ifle -> 2891
    //   2880: aload #7
    //   2882: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2885: ldc 'skill'
    //   2887: dconst_0
    //   2888: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2891: aload #7
    //   2893: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2896: ldc 'attack'
    //   2898: iconst_1
    //   2899: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2902: return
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
    //   #45	-> 39
    //   #46	-> 42
    //   #47	-> 45
    //   #48	-> 48
    //   #49	-> 51
    //   #50	-> 54
    //   #51	-> 57
    //   #52	-> 60
    //   #53	-> 63
    //   #54	-> 66
    //   #55	-> 69
    //   #56	-> 72
    //   #57	-> 75
    //   #58	-> 78
    //   #59	-> 81
    //   #60	-> 103
    //   #61	-> 129
    //   #62	-> 150
    //   #63	-> 176
    //   #64	-> 212
    //   #65	-> 230
    //   #66	-> 250
    //   #67	-> 264
    //   #68	-> 275
    //   #69	-> 292
    //   #70	-> 329
    //   #71	-> 379
    //   #72	-> 416
    //   #73	-> 428
    //   #74	-> 440
    //   #75	-> 452
    //   #76	-> 467
    //   #77	-> 480
    //   #78	-> 488
    //   #80	-> 529
    //   #83	-> 564
    //   #84	-> 579
    //   #86	-> 588
    //   #87	-> 595
    //   #88	-> 613
    //   #89	-> 620
    //   #90	-> 637
    //   #91	-> 667
    //   #92	-> 678
    //   #93	-> 690
    //   #94	-> 727
    //   #95	-> 764
    //   #96	-> 799
    //   #97	-> 836
    //   #100	-> 847
    //   #101	-> 864
    //   #104	-> 875
    //   #105	-> 888
    //   #107	-> 914
    //   #108	-> 931
    //   #109	-> 955
    //   #111	-> 963
    //   #112	-> 994
    //   #116	-> 1015
    //   #119	-> 1018
    //   #120	-> 1031
    //   #121	-> 1047
    //   #122	-> 1059
    //   #123	-> 1080
    //   #124	-> 1097
    //   #125	-> 1110
    //   #128	-> 1145
    //   #129	-> 1162
    //   #130	-> 1175
    //   #131	-> 1212
    //   #132	-> 1225
    //   #135	-> 1262
    //   #136	-> 1275
    //   #138	-> 1318
    //   #139	-> 1335
    //   #140	-> 1348
    //   #141	-> 1356
    //   #143	-> 1398
    //   #146	-> 1434
    //   #147	-> 1447
    //   #148	-> 1455
    //   #150	-> 1496
    //   #153	-> 1531
    //   #154	-> 1543
    //   #155	-> 1555
    //   #156	-> 1567
    //   #157	-> 1580
    //   #158	-> 1612
    //   #159	-> 1617
    //   #160	-> 1637
    //   #162	-> 1644
    //   #163	-> 1648
    //   #164	-> 1667
    //   #165	-> 1718
    //   #164	-> 1747
    //   #169	-> 1751
    //   #170	-> 1755
    //   #171	-> 1765
    //   #172	-> 1775
    //   #173	-> 1785
    //   #174	-> 1795
    //   #175	-> 1805
    //   #176	-> 1815
    //   #177	-> 1830
    //   #178	-> 1840
    //   #181	-> 1850
    //   #184	-> 1858
    //   #185	-> 1873
    //   #186	-> 1882
    //   #187	-> 1917
    //   #188	-> 1937
    //   #190	-> 1943
    //   #191	-> 1975
    //   #192	-> 1985
    //   #193	-> 2000
    //   #194	-> 2012
    //   #195	-> 2015
    //   #196	-> 2028
    //   #197	-> 2041
    //   #191	-> 2075
    //   #199	-> 2081
    //   #200	-> 2121
    //   #201	-> 2170
    //   #202	-> 2210
    //   #203	-> 2241
    //   #204	-> 2248
    //   #205	-> 2257
    //   #206	-> 2266
    //   #208	-> 2275
    //   #209	-> 2298
    //   #210	-> 2321
    //   #211	-> 2344
    //   #212	-> 2356
    //   #213	-> 2368
    //   #214	-> 2380
    //   #215	-> 2393
    //   #216	-> 2436
    //   #217	-> 2452
    //   #218	-> 2466
    //   #219	-> 2481
    //   #220	-> 2495
    //   #221	-> 2509
    //   #222	-> 2520
    //   #223	-> 2532
    //   #224	-> 2553
    //   #225	-> 2566
    //   #226	-> 2609
    //   #227	-> 2622
    //   #228	-> 2659
    //   #229	-> 2672
    //   #230	-> 2680
    //   #232	-> 2726
    //   #235	-> 2766
    //   #236	-> 2830
    //   #237	-> 2844
    //   #240	-> 2856
    //   #241	-> 2880
    //   #243	-> 2891
    //   #244	-> 2902
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   118	32	55	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   165	47	55	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   480	84	55	_level	Lnet/minecraft/world/level/Level;
    //   579	9	55	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   652	8	55	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   705	8	56	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   742	8	57	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   779	8	58	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   814	8	59	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   994	21	55	_setval	D
    //   1072	25	55	_level	Lnet/minecraft/world/level/Level;
    //   1110	35	55	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1175	37	55	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1225	37	55	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1275	40	55	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1348	86	55	_level	Lnet/minecraft/world/level/Level;
    //   1447	84	55	_level	Lnet/minecraft/world/level/Level;
    //   1648	103	57	_ent	Lnet/minecraft/world/entity/Entity;
    //   1830	20	58	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1755	95	57	_ent	Lnet/minecraft/world/entity/Entity;
    //   1612	246	56	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1580	278	55	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1873	9	55	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1897	40	55	_livingEntity79	Lnet/minecraft/world/entity/LivingEntity;
    //   2041	34	56	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1978	103	55	index0	I
    //   2393	43	55	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2566	43	55	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2622	37	55	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2672	94	55	_level	Lnet/minecraft/world/level/Level;
    //   2792	25	55	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2903	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2903	1	x	D
    //   0	2903	3	y	D
    //   0	2903	5	z	D
    //   0	2903	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2894	8	power	Z
    //   12	2891	9	mode_speed	Z
    //   15	2888	10	type	Z
    //   18	2885	11	dis	D
    //   21	2882	13	rad	D
    //   24	2879	15	x_pos	D
    //   27	2876	17	y_pos	D
    //   30	2873	19	z_pos	D
    //   33	2870	21	x_pos2	D
    //   36	2867	23	y_pos2	D
    //   39	2864	25	z_pos2	D
    //   42	2861	27	rad_now	D
    //   45	2858	29	yaw_now	D
    //   48	2855	31	x_center	D
    //   51	2852	33	y_center	D
    //   54	2849	35	z_center	D
    //   57	2846	37	y_fix	D
    //   60	2843	39	y_power	D
    //   63	2840	41	z_pwoer	D
    //   66	2837	43	x_power	D
    //   69	2834	45	pitch	D
    //   72	2831	47	yaw	D
    //   75	2828	49	HP	D
    //   78	2825	51	CNT6	D
    //   81	2822	53	range	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueOgi5Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */