package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillRyuProcedure {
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
    //   54: aload #7
    //   56: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   59: ldc 'cnt1'
    //   61: aload #7
    //   63: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   66: ldc 'cnt1'
    //   68: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   71: dconst_1
    //   72: dadd
    //   73: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   76: aload #7
    //   78: instanceof net/minecraft/world/entity/LivingEntity
    //   81: ifeq -> 123
    //   84: aload #7
    //   86: checkcast net/minecraft/world/entity/LivingEntity
    //   89: astore #37
    //   91: aload #37
    //   93: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   96: invokevirtual m_5776_ : ()Z
    //   99: ifne -> 123
    //   102: aload #37
    //   104: new net/minecraft/world/effect/MobEffectInstance
    //   107: dup
    //   108: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   111: bipush #10
    //   113: iconst_5
    //   114: iconst_0
    //   115: iconst_0
    //   116: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   119: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   122: pop
    //   123: aload #7
    //   125: instanceof net/minecraft/world/entity/LivingEntity
    //   128: ifeq -> 185
    //   131: aload #7
    //   133: checkcast net/minecraft/world/entity/LivingEntity
    //   136: astore #37
    //   138: aload #37
    //   140: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   143: invokevirtual m_5776_ : ()Z
    //   146: ifne -> 185
    //   149: aload #37
    //   151: new net/minecraft/world/effect/MobEffectInstance
    //   154: dup
    //   155: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   158: invokevirtual get : ()Ljava/lang/Object;
    //   161: checkcast net/minecraft/world/effect/MobEffect
    //   164: aload #7
    //   166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   169: ldc 'COOLDOWN_TICKS'
    //   171: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   174: d2i
    //   175: iconst_0
    //   176: iconst_0
    //   177: iconst_0
    //   178: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   181: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   184: pop
    //   185: aload #7
    //   187: instanceof net/minecraft/world/entity/LivingEntity
    //   190: ifeq -> 240
    //   193: aload #7
    //   195: checkcast net/minecraft/world/entity/LivingEntity
    //   198: astore #37
    //   200: aload #37
    //   202: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   205: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   208: invokevirtual get : ()Ljava/lang/Object;
    //   211: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   214: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   217: ifeq -> 240
    //   220: aload #37
    //   222: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   225: invokevirtual get : ()Ljava/lang/Object;
    //   228: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   231: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   234: ldc2_w -4.0
    //   237: invokevirtual m_22100_ : (D)V
    //   240: aload_0
    //   241: aload #7
    //   243: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   246: aload #7
    //   248: instanceof net/minecraft/world/entity/Mob
    //   251: ifeq -> 269
    //   254: aload #7
    //   256: checkcast net/minecraft/world/entity/Mob
    //   259: astore #37
    //   261: aload #37
    //   263: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   266: goto -> 270
    //   269: aconst_null
    //   270: instanceof net/minecraft/world/entity/LivingEntity
    //   273: ifeq -> 453
    //   276: aload #7
    //   278: instanceof net/minecraft/world/entity/LivingEntity
    //   281: ifeq -> 324
    //   284: aload #7
    //   286: checkcast net/minecraft/world/entity/LivingEntity
    //   289: astore #38
    //   291: aload #38
    //   293: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   296: invokevirtual m_5776_ : ()Z
    //   299: ifne -> 324
    //   302: aload #38
    //   304: new net/minecraft/world/effect/MobEffectInstance
    //   307: dup
    //   308: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   311: bipush #10
    //   313: bipush #9
    //   315: iconst_0
    //   316: iconst_0
    //   317: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   320: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   323: pop
    //   324: aload #7
    //   326: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   329: new net/minecraft/world/phys/Vec3
    //   332: dup
    //   333: aload #7
    //   335: instanceof net/minecraft/world/entity/Mob
    //   338: ifeq -> 356
    //   341: aload #7
    //   343: checkcast net/minecraft/world/entity/Mob
    //   346: astore #38
    //   348: aload #38
    //   350: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   353: goto -> 357
    //   356: aconst_null
    //   357: invokevirtual m_20185_ : ()D
    //   360: aload #7
    //   362: instanceof net/minecraft/world/entity/Mob
    //   365: ifeq -> 383
    //   368: aload #7
    //   370: checkcast net/minecraft/world/entity/Mob
    //   373: astore #39
    //   375: aload #39
    //   377: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   380: goto -> 384
    //   383: aconst_null
    //   384: invokevirtual m_20186_ : ()D
    //   387: aload #7
    //   389: instanceof net/minecraft/world/entity/Mob
    //   392: ifeq -> 410
    //   395: aload #7
    //   397: checkcast net/minecraft/world/entity/Mob
    //   400: astore #38
    //   402: aload #38
    //   404: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   407: goto -> 411
    //   410: aconst_null
    //   411: invokevirtual m_20206_ : ()F
    //   414: f2d
    //   415: ldc2_w 0.5
    //   418: dmul
    //   419: dadd
    //   420: aload #7
    //   422: instanceof net/minecraft/world/entity/Mob
    //   425: ifeq -> 443
    //   428: aload #7
    //   430: checkcast net/minecraft/world/entity/Mob
    //   433: astore #38
    //   435: aload #38
    //   437: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   440: goto -> 444
    //   443: aconst_null
    //   444: invokevirtual m_20189_ : ()D
    //   447: invokespecial <init> : (DDD)V
    //   450: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   453: aload #7
    //   455: invokevirtual m_146908_ : ()F
    //   458: ldc 90.0
    //   460: fadd
    //   461: f2d
    //   462: invokestatic toRadians : (D)D
    //   465: dstore #17
    //   467: aload #7
    //   469: invokevirtual m_146909_ : ()F
    //   472: f2d
    //   473: invokestatic toRadians : (D)D
    //   476: dstore #19
    //   478: aload #7
    //   480: invokevirtual m_20185_ : ()D
    //   483: dload #17
    //   485: invokestatic cos : (D)D
    //   488: dload #19
    //   490: invokestatic cos : (D)D
    //   493: dmul
    //   494: ldc2_w 1.5
    //   497: aload #7
    //   499: invokevirtual m_20205_ : ()F
    //   502: f2d
    //   503: dadd
    //   504: dmul
    //   505: dadd
    //   506: dstore #11
    //   508: aload #7
    //   510: invokevirtual m_20186_ : ()D
    //   513: aload #7
    //   515: invokevirtual m_20206_ : ()F
    //   518: f2d
    //   519: ldc2_w 0.6
    //   522: dmul
    //   523: dadd
    //   524: dload #19
    //   526: invokestatic sin : (D)D
    //   529: ldc2_w -1.0
    //   532: dmul
    //   533: ldc2_w 1.5
    //   536: aload #7
    //   538: invokevirtual m_20205_ : ()F
    //   541: f2d
    //   542: dadd
    //   543: dmul
    //   544: dadd
    //   545: dstore #13
    //   547: aload #7
    //   549: invokevirtual m_20189_ : ()D
    //   552: dload #17
    //   554: invokestatic sin : (D)D
    //   557: dload #19
    //   559: invokestatic cos : (D)D
    //   562: dmul
    //   563: ldc2_w 1.5
    //   566: aload #7
    //   568: invokevirtual m_20205_ : ()F
    //   571: f2d
    //   572: dadd
    //   573: dmul
    //   574: dadd
    //   575: dstore #15
    //   577: aload_0
    //   578: instanceof net/minecraft/server/level/ServerLevel
    //   581: ifeq -> 608
    //   584: aload_0
    //   585: checkcast net/minecraft/server/level/ServerLevel
    //   588: astore #37
    //   590: aload #37
    //   592: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   595: dload_1
    //   596: dload_3
    //   597: dload #5
    //   599: iconst_2
    //   600: dconst_1
    //   601: dconst_0
    //   602: dconst_1
    //   603: dconst_0
    //   604: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   607: pop
    //   608: aload #7
    //   610: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   613: ldc 'cnt1'
    //   615: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   618: dconst_1
    //   619: dcmpl
    //   620: ifne -> 720
    //   623: aload_0
    //   624: instanceof net/minecraft/world/level/Level
    //   627: ifeq -> 720
    //   630: aload_0
    //   631: checkcast net/minecraft/world/level/Level
    //   634: astore #37
    //   636: aload #37
    //   638: invokevirtual m_5776_ : ()Z
    //   641: ifne -> 685
    //   644: aload #37
    //   646: aconst_null
    //   647: dload_1
    //   648: dload_3
    //   649: dload #5
    //   651: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   654: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   657: new net/minecraft/resources/ResourceLocation
    //   660: dup
    //   661: ldc 'entity.player.breath'
    //   663: invokespecial <init> : (Ljava/lang/String;)V
    //   666: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   671: checkcast net/minecraft/sounds/SoundEvent
    //   674: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   677: fconst_1
    //   678: fconst_1
    //   679: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   682: goto -> 720
    //   685: aload #37
    //   687: dload_1
    //   688: dload_3
    //   689: dload #5
    //   691: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   694: new net/minecraft/resources/ResourceLocation
    //   697: dup
    //   698: ldc 'entity.player.breath'
    //   700: invokespecial <init> : (Ljava/lang/String;)V
    //   703: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   708: checkcast net/minecraft/sounds/SoundEvent
    //   711: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   714: fconst_1
    //   715: fconst_1
    //   716: iconst_0
    //   717: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   720: aload #7
    //   722: instanceof net/minecraft/world/entity/Mob
    //   725: ifeq -> 743
    //   728: aload #7
    //   730: checkcast net/minecraft/world/entity/Mob
    //   733: astore #37
    //   735: aload #37
    //   737: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   740: goto -> 744
    //   743: aconst_null
    //   744: instanceof net/minecraft/world/entity/LivingEntity
    //   747: ifeq -> 960
    //   750: aload #7
    //   752: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   755: ldc 'PRESS_Z'
    //   757: iconst_0
    //   758: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   761: aload_0
    //   762: aload #7
    //   764: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   767: ldc2_w 8.0
    //   770: dcmpl
    //   771: ifle -> 931
    //   774: aload #7
    //   776: instanceof net/minecraft/world/entity/Mob
    //   779: ifeq -> 797
    //   782: aload #7
    //   784: checkcast net/minecraft/world/entity/Mob
    //   787: astore #38
    //   789: aload #38
    //   791: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   794: goto -> 798
    //   797: aconst_null
    //   798: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   801: ldc 'skill'
    //   803: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   806: dconst_0
    //   807: dcmpl
    //   808: ifeq -> 920
    //   811: aload #7
    //   813: instanceof net/minecraft/world/entity/Mob
    //   816: ifeq -> 834
    //   819: aload #7
    //   821: checkcast net/minecraft/world/entity/Mob
    //   824: astore #39
    //   826: aload #39
    //   828: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   831: goto -> 835
    //   834: aconst_null
    //   835: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   838: ldc 'skill'
    //   840: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   843: dconst_0
    //   844: dcmpl
    //   845: ifeq -> 883
    //   848: aload #7
    //   850: instanceof net/minecraft/world/entity/Mob
    //   853: ifeq -> 871
    //   856: aload #7
    //   858: checkcast net/minecraft/world/entity/Mob
    //   861: astore #40
    //   863: aload #40
    //   865: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   868: goto -> 872
    //   871: aconst_null
    //   872: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   875: ldc 'attack'
    //   877: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   880: ifne -> 920
    //   883: aload #7
    //   885: instanceof net/minecraft/world/entity/Mob
    //   888: ifeq -> 906
    //   891: aload #7
    //   893: checkcast net/minecraft/world/entity/Mob
    //   896: astore #41
    //   898: aload #41
    //   900: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   903: goto -> 907
    //   906: aconst_null
    //   907: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   910: ldc 'Damage'
    //   912: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   915: dconst_0
    //   916: dcmpl
    //   917: ifne -> 931
    //   920: aload #7
    //   922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   925: ldc 'PRESS_Z'
    //   927: iconst_1
    //   928: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   931: aload #7
    //   933: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   936: ldc_w 'cnt6'
    //   939: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   942: ldc2_w 5.0
    //   945: dcmpl
    //   946: iflt -> 960
    //   949: aload #7
    //   951: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   954: ldc 'PRESS_Z'
    //   956: iconst_0
    //   957: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   960: aload #7
    //   962: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   965: ldc 'PRESS_Z'
    //   967: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   970: ifeq -> 999
    //   973: aload #7
    //   975: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   978: ldc 'cnt1'
    //   980: aload #7
    //   982: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   985: ldc 'cnt1'
    //   987: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   990: ldc2_w 9.0
    //   993: invokestatic min : (DD)D
    //   996: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   999: aload #7
    //   1001: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1004: ldc_w 'cnt6'
    //   1007: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1010: ldc2_w 5.0
    //   1013: dcmpg
    //   1014: ifge -> 1043
    //   1017: aload #7
    //   1019: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1022: ldc_w 'cnt6'
    //   1025: aload #7
    //   1027: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1030: ldc_w 'cnt6'
    //   1033: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1036: ldc2_w 0.1
    //   1039: dadd
    //   1040: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1043: aload #7
    //   1045: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1048: ldc 'cnt1'
    //   1050: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1053: ldc2_w 20.0
    //   1056: dcmpl
    //   1057: ifle -> 1521
    //   1060: aload #7
    //   1062: instanceof net/minecraft/world/entity/LivingEntity
    //   1065: ifeq -> 1084
    //   1068: aload #7
    //   1070: checkcast net/minecraft/world/entity/LivingEntity
    //   1073: astore #37
    //   1075: aload #37
    //   1077: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1080: iconst_1
    //   1081: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1084: sipush #150
    //   1087: aload #7
    //   1089: instanceof net/minecraft/world/entity/LivingEntity
    //   1092: ifeq -> 1127
    //   1095: aload #7
    //   1097: checkcast net/minecraft/world/entity/LivingEntity
    //   1100: astore #37
    //   1102: aload #37
    //   1104: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1107: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1110: ifeq -> 1127
    //   1113: aload #37
    //   1115: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1118: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1121: invokevirtual m_19564_ : ()I
    //   1124: goto -> 1128
    //   1127: iconst_0
    //   1128: iconst_4
    //   1129: imul
    //   1130: iadd
    //   1131: i2d
    //   1132: dstore #33
    //   1134: aload_0
    //   1135: instanceof net/minecraft/server/level/ServerLevel
    //   1138: ifeq -> 1407
    //   1141: aload_0
    //   1142: checkcast net/minecraft/server/level/ServerLevel
    //   1145: astore #37
    //   1147: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.RYU : Lnet/minecraftforge/registries/RegistryObject;
    //   1150: invokevirtual get : ()Ljava/lang/Object;
    //   1153: checkcast net/minecraft/world/entity/EntityType
    //   1156: aload #37
    //   1158: aconst_null
    //   1159: aconst_null
    //   1160: dload #11
    //   1162: dload #13
    //   1164: dload #15
    //   1166: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1169: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1172: iconst_0
    //   1173: iconst_0
    //   1174: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1177: astore #38
    //   1179: aload #38
    //   1181: ifnull -> 1407
    //   1184: aload #38
    //   1186: aload_0
    //   1187: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1192: invokeinterface m_188501_ : ()F
    //   1197: ldc_w 360.0
    //   1200: fmul
    //   1201: invokevirtual m_146922_ : (F)V
    //   1204: aload #7
    //   1206: aload #38
    //   1208: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1211: aload #38
    //   1213: astore #39
    //   1215: aload #39
    //   1217: aload #7
    //   1219: invokevirtual m_146908_ : ()F
    //   1222: invokevirtual m_146922_ : (F)V
    //   1225: aload #39
    //   1227: aload #7
    //   1229: invokevirtual m_146909_ : ()F
    //   1232: invokevirtual m_146926_ : (F)V
    //   1235: aload #39
    //   1237: aload #39
    //   1239: invokevirtual m_146908_ : ()F
    //   1242: invokevirtual m_5618_ : (F)V
    //   1245: aload #39
    //   1247: aload #39
    //   1249: invokevirtual m_146908_ : ()F
    //   1252: invokevirtual m_5616_ : (F)V
    //   1255: aload #39
    //   1257: aload #39
    //   1259: invokevirtual m_146908_ : ()F
    //   1262: putfield f_19859_ : F
    //   1265: aload #39
    //   1267: aload #39
    //   1269: invokevirtual m_146909_ : ()F
    //   1272: putfield f_19860_ : F
    //   1275: aload #39
    //   1277: instanceof net/minecraft/world/entity/LivingEntity
    //   1280: ifeq -> 1310
    //   1283: aload #39
    //   1285: checkcast net/minecraft/world/entity/LivingEntity
    //   1288: astore #40
    //   1290: aload #40
    //   1292: aload #40
    //   1294: invokevirtual m_146908_ : ()F
    //   1297: putfield f_20884_ : F
    //   1300: aload #40
    //   1302: aload #40
    //   1304: invokevirtual m_146908_ : ()F
    //   1307: putfield f_20886_ : F
    //   1310: aload #38
    //   1312: instanceof net/minecraft/world/entity/LivingEntity
    //   1315: ifeq -> 1352
    //   1318: aload #38
    //   1320: checkcast net/minecraft/world/entity/LivingEntity
    //   1323: astore #39
    //   1325: aload #39
    //   1327: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1330: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1333: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1336: ifeq -> 1352
    //   1339: aload #39
    //   1341: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1344: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1347: dload #33
    //   1349: invokevirtual m_22100_ : (D)V
    //   1352: aload #38
    //   1354: instanceof net/minecraft/world/entity/LivingEntity
    //   1357: ifeq -> 1375
    //   1360: aload #38
    //   1362: checkcast net/minecraft/world/entity/LivingEntity
    //   1365: astore #39
    //   1367: aload #39
    //   1369: dload #33
    //   1371: d2f
    //   1372: invokevirtual m_21153_ : (F)V
    //   1375: aload #38
    //   1377: instanceof net/minecraft/world/entity/LivingEntity
    //   1380: ifeq -> 1399
    //   1383: aload #38
    //   1385: checkcast net/minecraft/world/entity/LivingEntity
    //   1388: astore #39
    //   1390: aload #39
    //   1392: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1395: iconst_1
    //   1396: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1399: aload #37
    //   1401: aload #38
    //   1403: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1406: pop
    //   1407: aload_0
    //   1408: instanceof net/minecraft/world/level/Level
    //   1411: ifeq -> 1510
    //   1414: aload_0
    //   1415: checkcast net/minecraft/world/level/Level
    //   1418: astore #37
    //   1420: aload #37
    //   1422: invokevirtual m_5776_ : ()Z
    //   1425: ifne -> 1472
    //   1428: aload #37
    //   1430: aconst_null
    //   1431: dload #11
    //   1433: dload #13
    //   1435: dload #15
    //   1437: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1440: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1443: new net/minecraft/resources/ResourceLocation
    //   1446: dup
    //   1447: ldc_w 'entity.wither.shoot'
    //   1450: invokespecial <init> : (Ljava/lang/String;)V
    //   1453: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1458: checkcast net/minecraft/sounds/SoundEvent
    //   1461: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1464: fconst_1
    //   1465: fconst_1
    //   1466: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1469: goto -> 1510
    //   1472: aload #37
    //   1474: dload #11
    //   1476: dload #13
    //   1478: dload #15
    //   1480: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1483: new net/minecraft/resources/ResourceLocation
    //   1486: dup
    //   1487: ldc_w 'entity.wither.shoot'
    //   1490: invokespecial <init> : (Ljava/lang/String;)V
    //   1493: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1498: checkcast net/minecraft/sounds/SoundEvent
    //   1501: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1504: fconst_1
    //   1505: fconst_1
    //   1506: iconst_0
    //   1507: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1510: aload #7
    //   1512: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1515: ldc 'skill'
    //   1517: dconst_0
    //   1518: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1521: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #29	-> 0
    //   #30	-> 5
    //   #31	-> 6
    //   #32	-> 9
    //   #33	-> 12
    //   #34	-> 15
    //   #35	-> 18
    //   #36	-> 21
    //   #37	-> 24
    //   #38	-> 27
    //   #39	-> 30
    //   #40	-> 33
    //   #41	-> 36
    //   #42	-> 39
    //   #43	-> 42
    //   #44	-> 45
    //   #45	-> 48
    //   #46	-> 51
    //   #47	-> 54
    //   #48	-> 76
    //   #49	-> 102
    //   #50	-> 123
    //   #51	-> 149
    //   #52	-> 185
    //   #53	-> 220
    //   #54	-> 240
    //   #55	-> 246
    //   #56	-> 276
    //   #57	-> 302
    //   #58	-> 324
    //   #59	-> 333
    //   #60	-> 360
    //   #61	-> 420
    //   #58	-> 450
    //   #63	-> 453
    //   #64	-> 467
    //   #65	-> 478
    //   #66	-> 508
    //   #67	-> 547
    //   #68	-> 577
    //   #69	-> 590
    //   #70	-> 608
    //   #71	-> 623
    //   #72	-> 636
    //   #73	-> 644
    //   #75	-> 685
    //   #79	-> 720
    //   #80	-> 750
    //   #81	-> 761
    //   #82	-> 774
    //   #83	-> 811
    //   #84	-> 848
    //   #85	-> 883
    //   #86	-> 920
    //   #89	-> 931
    //   #90	-> 949
    //   #93	-> 960
    //   #94	-> 973
    //   #96	-> 999
    //   #97	-> 1017
    //   #99	-> 1043
    //   #100	-> 1060
    //   #101	-> 1075
    //   #102	-> 1084
    //   #103	-> 1134
    //   #104	-> 1147
    //   #105	-> 1179
    //   #106	-> 1184
    //   #107	-> 1204
    //   #109	-> 1211
    //   #110	-> 1215
    //   #111	-> 1225
    //   #112	-> 1235
    //   #113	-> 1245
    //   #114	-> 1255
    //   #115	-> 1265
    //   #116	-> 1275
    //   #117	-> 1290
    //   #118	-> 1300
    //   #121	-> 1310
    //   #122	-> 1339
    //   #123	-> 1352
    //   #124	-> 1367
    //   #125	-> 1375
    //   #126	-> 1390
    //   #127	-> 1399
    //   #130	-> 1407
    //   #131	-> 1420
    //   #132	-> 1428
    //   #134	-> 1472
    //   #137	-> 1510
    //   #139	-> 1521
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   91	32	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   138	47	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   200	40	37	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
    //   261	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   291	33	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   348	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   375	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   402	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   435	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   590	18	37	_level	Lnet/minecraft/server/level/ServerLevel;
    //   636	84	37	_level	Lnet/minecraft/world/level/Level;
    //   735	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   789	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   826	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   863	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   898	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1075	9	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1102	25	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1290	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1215	95	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1325	27	39	_livingEntity59	Lnet/minecraft/world/entity/LivingEntity;
    //   1367	8	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1390	9	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1179	228	38	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1147	260	37	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1420	90	37	_level	Lnet/minecraft/world/level/Level;
    //   0	1522	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1522	1	x	D
    //   0	1522	3	y	D
    //   0	1522	5	z	D
    //   0	1522	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1513	8	logic_a	Z
    //   12	1510	9	logic_b	Z
    //   15	1507	10	strong	Z
    //   18	1504	11	x_pos	D
    //   21	1501	13	y_pos	D
    //   24	1498	15	z_pos	D
    //   27	1495	17	yaw	D
    //   30	1492	19	picth	D
    //   33	1489	21	num1	D
    //   36	1486	23	range	D
    //   39	1483	25	num2	D
    //   42	1480	27	num3	D
    //   45	1477	29	CNT6	D
    //   48	1474	31	range_2	D
    //   51	1471	33	HP	D
    //   54	1468	35	pitch	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillRyuProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */