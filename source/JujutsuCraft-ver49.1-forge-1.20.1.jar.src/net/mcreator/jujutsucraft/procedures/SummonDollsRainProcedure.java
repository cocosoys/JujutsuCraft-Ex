package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonDollsRainProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aconst_null
    //   6: astore_2
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: dconst_0
    //   13: dstore #7
    //   15: dconst_0
    //   16: dstore #9
    //   18: dconst_0
    //   19: dstore #11
    //   21: dconst_0
    //   22: dstore #13
    //   24: dconst_0
    //   25: dstore #15
    //   27: dconst_0
    //   28: dstore #17
    //   30: dconst_0
    //   31: dstore #19
    //   33: dconst_0
    //   34: dstore #21
    //   36: aload_1
    //   37: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   40: ldc 'cnt1'
    //   42: aload_1
    //   43: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   46: ldc 'cnt1'
    //   48: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   51: dconst_1
    //   52: dadd
    //   53: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   56: aload_1
    //   57: invokevirtual m_20185_ : ()D
    //   60: dstore #5
    //   62: aload_1
    //   63: invokevirtual m_20186_ : ()D
    //   66: aload_1
    //   67: invokevirtual m_20206_ : ()F
    //   70: f2d
    //   71: ldc2_w 0.5
    //   74: dmul
    //   75: dadd
    //   76: dstore #7
    //   78: aload_1
    //   79: invokevirtual m_20189_ : ()D
    //   82: dstore #9
    //   84: aload_1
    //   85: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   88: ldc 'cnt1'
    //   90: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   93: dconst_1
    //   94: dcmpg
    //   95: ifgt -> 760
    //   98: aload_1
    //   99: instanceof net/minecraft/world/entity/Mob
    //   102: ifeq -> 119
    //   105: aload_1
    //   106: checkcast net/minecraft/world/entity/Mob
    //   109: astore #23
    //   111: aload #23
    //   113: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   116: goto -> 120
    //   119: aconst_null
    //   120: instanceof net/minecraft/world/entity/LivingEntity
    //   123: ifeq -> 442
    //   126: aload_1
    //   127: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   130: new net/minecraft/world/phys/Vec3
    //   133: dup
    //   134: aload_1
    //   135: instanceof net/minecraft/world/entity/Mob
    //   138: ifeq -> 155
    //   141: aload_1
    //   142: checkcast net/minecraft/world/entity/Mob
    //   145: astore #24
    //   147: aload #24
    //   149: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   152: goto -> 156
    //   155: aconst_null
    //   156: invokevirtual m_20185_ : ()D
    //   159: aload_1
    //   160: instanceof net/minecraft/world/entity/Mob
    //   163: ifeq -> 180
    //   166: aload_1
    //   167: checkcast net/minecraft/world/entity/Mob
    //   170: astore #25
    //   172: aload #25
    //   174: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   177: goto -> 181
    //   180: aconst_null
    //   181: invokevirtual m_20186_ : ()D
    //   184: aload_1
    //   185: instanceof net/minecraft/world/entity/Mob
    //   188: ifeq -> 205
    //   191: aload_1
    //   192: checkcast net/minecraft/world/entity/Mob
    //   195: astore #24
    //   197: aload #24
    //   199: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   202: goto -> 206
    //   205: aconst_null
    //   206: invokevirtual m_20206_ : ()F
    //   209: f2d
    //   210: ldc2_w 0.5
    //   213: dmul
    //   214: dadd
    //   215: aload_1
    //   216: instanceof net/minecraft/world/entity/Mob
    //   219: ifeq -> 236
    //   222: aload_1
    //   223: checkcast net/minecraft/world/entity/Mob
    //   226: astore #24
    //   228: aload #24
    //   230: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   233: goto -> 237
    //   236: aconst_null
    //   237: invokevirtual m_20189_ : ()D
    //   240: invokespecial <init> : (DDD)V
    //   243: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   246: aload_1
    //   247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   250: ldc 'PRESS_Z'
    //   252: iconst_0
    //   253: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   256: aload_0
    //   257: aload_1
    //   258: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   261: ldc2_w 6.0
    //   264: dcmpl
    //   265: ifle -> 416
    //   268: aload_1
    //   269: instanceof net/minecraft/world/entity/Mob
    //   272: ifeq -> 289
    //   275: aload_1
    //   276: checkcast net/minecraft/world/entity/Mob
    //   279: astore #24
    //   281: aload #24
    //   283: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   286: goto -> 290
    //   289: aconst_null
    //   290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   293: ldc 'skill'
    //   295: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   298: dconst_0
    //   299: dcmpl
    //   300: ifeq -> 406
    //   303: aload_1
    //   304: instanceof net/minecraft/world/entity/Mob
    //   307: ifeq -> 324
    //   310: aload_1
    //   311: checkcast net/minecraft/world/entity/Mob
    //   314: astore #25
    //   316: aload #25
    //   318: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   321: goto -> 325
    //   324: aconst_null
    //   325: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   328: ldc 'skill'
    //   330: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   333: dconst_0
    //   334: dcmpl
    //   335: ifeq -> 371
    //   338: aload_1
    //   339: instanceof net/minecraft/world/entity/Mob
    //   342: ifeq -> 359
    //   345: aload_1
    //   346: checkcast net/minecraft/world/entity/Mob
    //   349: astore #26
    //   351: aload #26
    //   353: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   356: goto -> 360
    //   359: aconst_null
    //   360: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   363: ldc 'attack'
    //   365: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   368: ifne -> 406
    //   371: aload_1
    //   372: instanceof net/minecraft/world/entity/Mob
    //   375: ifeq -> 392
    //   378: aload_1
    //   379: checkcast net/minecraft/world/entity/Mob
    //   382: astore #27
    //   384: aload #27
    //   386: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   389: goto -> 393
    //   392: aconst_null
    //   393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   396: ldc 'Damage'
    //   398: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   401: dconst_0
    //   402: dcmpl
    //   403: ifne -> 416
    //   406: aload_1
    //   407: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   410: ldc 'PRESS_Z'
    //   412: iconst_1
    //   413: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   416: aload_1
    //   417: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   420: ldc 'cnt6'
    //   422: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   425: ldc2_w 5.0
    //   428: dcmpl
    //   429: iflt -> 442
    //   432: aload_1
    //   433: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   436: ldc 'PRESS_Z'
    //   438: iconst_0
    //   439: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   442: aload_1
    //   443: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   446: ldc 'PRESS_Z'
    //   448: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   451: ifeq -> 727
    //   454: aload_1
    //   455: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   458: ldc 'cnt1'
    //   460: dconst_0
    //   461: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   464: aload_1
    //   465: instanceof net/minecraft/world/entity/LivingEntity
    //   468: ifeq -> 508
    //   471: aload_1
    //   472: checkcast net/minecraft/world/entity/LivingEntity
    //   475: astore #23
    //   477: aload #23
    //   479: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   482: invokevirtual m_5776_ : ()Z
    //   485: ifne -> 508
    //   488: aload #23
    //   490: new net/minecraft/world/effect/MobEffectInstance
    //   493: dup
    //   494: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   497: iconst_5
    //   498: iconst_4
    //   499: iconst_0
    //   500: iconst_0
    //   501: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   504: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   507: pop
    //   508: aload_1
    //   509: instanceof net/minecraft/world/entity/LivingEntity
    //   512: ifeq -> 567
    //   515: aload_1
    //   516: checkcast net/minecraft/world/entity/LivingEntity
    //   519: astore #23
    //   521: aload #23
    //   523: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   526: invokevirtual m_5776_ : ()Z
    //   529: ifne -> 567
    //   532: aload #23
    //   534: new net/minecraft/world/effect/MobEffectInstance
    //   537: dup
    //   538: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   541: invokevirtual get : ()Ljava/lang/Object;
    //   544: checkcast net/minecraft/world/effect/MobEffect
    //   547: aload_1
    //   548: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   551: ldc 'COOLDOWN_TICKS'
    //   553: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   556: d2i
    //   557: iconst_0
    //   558: iconst_0
    //   559: iconst_0
    //   560: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   563: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   566: pop
    //   567: aload_1
    //   568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   571: ldc 'cnt6'
    //   573: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   576: ldc2_w 5.0
    //   579: dcmpg
    //   580: ifge -> 727
    //   583: aload_1
    //   584: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   587: ldc 'cnt6'
    //   589: aload_1
    //   590: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   593: ldc 'cnt6'
    //   595: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   598: ldc2_w 0.1
    //   601: dadd
    //   602: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   605: aload_1
    //   606: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   609: ldc 'cnt6'
    //   611: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   614: ldc2_w 5.0
    //   617: dcmpl
    //   618: ifle -> 671
    //   621: aload_1
    //   622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   625: ldc 'cnt6'
    //   627: ldc2_w 5.0
    //   630: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   633: aload_0
    //   634: instanceof net/minecraft/world/level/Level
    //   637: ifeq -> 671
    //   640: aload_0
    //   641: checkcast net/minecraft/world/level/Level
    //   644: astore #23
    //   646: aload #23
    //   648: invokevirtual m_5776_ : ()Z
    //   651: ifne -> 671
    //   654: aload #23
    //   656: aconst_null
    //   657: dload #5
    //   659: dload #7
    //   661: dload #9
    //   663: fconst_0
    //   664: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   667: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   670: pop
    //   671: aload_1
    //   672: instanceof net/minecraft/world/entity/player/Player
    //   675: ifeq -> 727
    //   678: aload_1
    //   679: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   682: aconst_null
    //   683: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   686: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   689: dup
    //   690: invokespecial <init> : ()V
    //   693: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   696: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   699: getfield PlayerCursePowerChange : D
    //   702: ldc2_w 2.0
    //   705: dsub
    //   706: dstore #23
    //   708: aload_1
    //   709: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   712: aconst_null
    //   713: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   716: dload #23
    //   718: aload_1
    //   719: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   724: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   727: aload_1
    //   728: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   731: ldc 'cnt6'
    //   733: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   736: ldc2_w 5.0
    //   739: dcmpl
    //   740: iflt -> 754
    //   743: aload_0
    //   744: aload_1
    //   745: ldc2_w 10.0
    //   748: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   751: goto -> 760
    //   754: aload_0
    //   755: aload_1
    //   756: dconst_0
    //   757: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   760: aload_1
    //   761: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   764: ldc 'cnt1'
    //   766: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   769: dconst_1
    //   770: dcmpl
    //   771: iflt -> 1892
    //   774: aload_1
    //   775: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   778: ldc 'cnt1'
    //   780: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   783: dconst_1
    //   784: dcmpl
    //   785: ifne -> 868
    //   788: aload_1
    //   789: instanceof net/minecraft/world/entity/LivingEntity
    //   792: ifeq -> 810
    //   795: aload_1
    //   796: checkcast net/minecraft/world/entity/LivingEntity
    //   799: astore #23
    //   801: aload #23
    //   803: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   806: iconst_1
    //   807: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   810: aload_1
    //   811: instanceof net/minecraft/world/entity/LivingEntity
    //   814: ifeq -> 863
    //   817: aload_1
    //   818: checkcast net/minecraft/world/entity/LivingEntity
    //   821: astore #23
    //   823: aload #23
    //   825: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   828: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   831: invokevirtual get : ()Ljava/lang/Object;
    //   834: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   837: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   840: ifeq -> 863
    //   843: aload #23
    //   845: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   848: invokevirtual get : ()Ljava/lang/Object;
    //   851: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   854: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   857: ldc2_w -7.0
    //   860: invokevirtual m_22100_ : (D)V
    //   863: aload_0
    //   864: aload_1
    //   865: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   868: aload_1
    //   869: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   872: ldc 'cnt1'
    //   874: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   877: ldc2_w 2.0
    //   880: drem
    //   881: dconst_1
    //   882: dcmpl
    //   883: ifne -> 1866
    //   886: aload_1
    //   887: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   890: ldc_w 'friend_num'
    //   893: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   896: dconst_0
    //   897: dcmpl
    //   898: ifne -> 914
    //   901: aload_1
    //   902: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   905: ldc_w 'friend_num'
    //   908: invokestatic random : ()D
    //   911: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   914: aload_1
    //   915: invokevirtual m_146908_ : ()F
    //   918: ldc_w 90.0
    //   921: fadd
    //   922: f2d
    //   923: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   926: ldc2_w -90.0
    //   929: ldc2_w 90.0
    //   932: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   935: dadd
    //   936: invokestatic toRadians : (D)D
    //   939: dstore #15
    //   941: dconst_0
    //   942: invokestatic toRadians : (D)D
    //   945: dstore #21
    //   947: ldc_w 5.0
    //   950: aload_1
    //   951: invokevirtual m_20205_ : ()F
    //   954: fadd
    //   955: f2d
    //   956: dstore #19
    //   958: aload_1
    //   959: invokevirtual m_20185_ : ()D
    //   962: dload #15
    //   964: invokestatic cos : (D)D
    //   967: dload #21
    //   969: invokestatic cos : (D)D
    //   972: dmul
    //   973: dload #19
    //   975: dmul
    //   976: dadd
    //   977: dstore #5
    //   979: aload_1
    //   980: invokevirtual m_20186_ : ()D
    //   983: aload_1
    //   984: invokevirtual m_20206_ : ()F
    //   987: fconst_0
    //   988: fmul
    //   989: f2d
    //   990: dadd
    //   991: dload #21
    //   993: invokestatic sin : (D)D
    //   996: ldc2_w -1.0
    //   999: dmul
    //   1000: dload #19
    //   1002: dmul
    //   1003: dadd
    //   1004: dstore #7
    //   1006: aload_1
    //   1007: invokevirtual m_20189_ : ()D
    //   1010: dload #15
    //   1012: invokestatic sin : (D)D
    //   1015: dload #21
    //   1017: invokestatic cos : (D)D
    //   1020: dmul
    //   1021: dload #19
    //   1023: dmul
    //   1024: dadd
    //   1025: dstore #9
    //   1027: aload_1
    //   1028: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1031: ldc_w 'NameRanged'
    //   1034: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1037: dconst_0
    //   1038: dcmpl
    //   1039: ifne -> 1055
    //   1042: aload_1
    //   1043: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1046: ldc_w 'NameRanged'
    //   1049: invokestatic random : ()D
    //   1052: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1055: aload_0
    //   1056: instanceof net/minecraft/server/level/ServerLevel
    //   1059: ifeq -> 1866
    //   1062: aload_0
    //   1063: checkcast net/minecraft/server/level/ServerLevel
    //   1066: astore #23
    //   1068: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.DOLL_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1071: invokevirtual get : ()Ljava/lang/Object;
    //   1074: checkcast net/minecraft/world/entity/EntityType
    //   1077: aload #23
    //   1079: aconst_null
    //   1080: aconst_null
    //   1081: dload #5
    //   1083: dload #7
    //   1085: dload #9
    //   1087: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1090: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1093: iconst_0
    //   1094: iconst_0
    //   1095: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1098: astore #24
    //   1100: aload #24
    //   1102: ifnull -> 1866
    //   1105: aload #24
    //   1107: aload_0
    //   1108: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1113: invokeinterface m_188501_ : ()F
    //   1118: ldc_w 360.0
    //   1121: fmul
    //   1122: invokevirtual m_146922_ : (F)V
    //   1125: aload #24
    //   1127: instanceof net/minecraft/world/entity/LivingEntity
    //   1130: ifeq -> 1284
    //   1133: aload #24
    //   1135: checkcast net/minecraft/world/entity/LivingEntity
    //   1138: astore #25
    //   1140: aload #25
    //   1142: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1145: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1148: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1151: ifeq -> 1284
    //   1154: aload #25
    //   1156: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1159: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1162: aload #24
    //   1164: instanceof net/minecraft/world/entity/LivingEntity
    //   1167: ifeq -> 1205
    //   1170: aload #24
    //   1172: checkcast net/minecraft/world/entity/LivingEntity
    //   1175: astore #26
    //   1177: aload #26
    //   1179: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1182: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1185: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1188: ifeq -> 1205
    //   1191: aload #26
    //   1193: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1196: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1199: invokevirtual m_22115_ : ()D
    //   1202: goto -> 1206
    //   1205: dconst_0
    //   1206: iconst_1
    //   1207: aload_1
    //   1208: instanceof net/minecraft/world/entity/LivingEntity
    //   1211: ifeq -> 1275
    //   1214: aload_1
    //   1215: checkcast net/minecraft/world/entity/LivingEntity
    //   1218: astore #27
    //   1220: aload #27
    //   1222: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1225: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1228: ifeq -> 1275
    //   1231: aload_1
    //   1232: instanceof net/minecraft/world/entity/LivingEntity
    //   1235: ifeq -> 1269
    //   1238: aload_1
    //   1239: checkcast net/minecraft/world/entity/LivingEntity
    //   1242: astore #28
    //   1244: aload #28
    //   1246: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1249: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1252: ifeq -> 1269
    //   1255: aload #28
    //   1257: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1260: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1263: invokevirtual m_19564_ : ()I
    //   1266: goto -> 1270
    //   1269: iconst_0
    //   1270: iconst_1
    //   1271: iadd
    //   1272: goto -> 1276
    //   1275: iconst_0
    //   1276: imul
    //   1277: iconst_3
    //   1278: imul
    //   1279: i2d
    //   1280: dadd
    //   1281: invokevirtual m_22100_ : (D)V
    //   1284: aload #24
    //   1286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1289: ldc_w 'LevelResistance'
    //   1292: aload_1
    //   1293: instanceof net/minecraft/world/entity/LivingEntity
    //   1296: ifeq -> 1331
    //   1299: aload_1
    //   1300: checkcast net/minecraft/world/entity/LivingEntity
    //   1303: astore #25
    //   1305: aload #25
    //   1307: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1310: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1313: ifeq -> 1331
    //   1316: aload #25
    //   1318: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1321: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1324: invokevirtual m_19564_ : ()I
    //   1327: i2d
    //   1328: goto -> 1332
    //   1331: dconst_0
    //   1332: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1335: aload #24
    //   1337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1340: ldc_w 'OWNER_UUID'
    //   1343: aload_1
    //   1344: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1347: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1350: aload #24
    //   1352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1355: ldc_w 'friend_num'
    //   1358: aload_1
    //   1359: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1362: ldc_w 'friend_num'
    //   1365: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1368: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1371: aload #24
    //   1373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1376: ldc_w 'friend_num_worker'
    //   1379: aload_1
    //   1380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1383: ldc_w 'friend_num'
    //   1386: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1389: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1392: aload #24
    //   1394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1397: ldc_w 'NameRanged_ranged'
    //   1400: aload_1
    //   1401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1404: ldc_w 'NameRanged'
    //   1407: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1410: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1413: aload #24
    //   1415: astore #25
    //   1417: aload #25
    //   1419: aload_1
    //   1420: invokevirtual m_146908_ : ()F
    //   1423: invokevirtual m_146922_ : (F)V
    //   1426: aload #25
    //   1428: fconst_0
    //   1429: invokevirtual m_146926_ : (F)V
    //   1432: aload #25
    //   1434: aload #25
    //   1436: invokevirtual m_146908_ : ()F
    //   1439: invokevirtual m_5618_ : (F)V
    //   1442: aload #25
    //   1444: aload #25
    //   1446: invokevirtual m_146908_ : ()F
    //   1449: invokevirtual m_5616_ : (F)V
    //   1452: aload #25
    //   1454: aload #25
    //   1456: invokevirtual m_146908_ : ()F
    //   1459: putfield f_19859_ : F
    //   1462: aload #25
    //   1464: aload #25
    //   1466: invokevirtual m_146909_ : ()F
    //   1469: putfield f_19860_ : F
    //   1472: aload #25
    //   1474: instanceof net/minecraft/world/entity/LivingEntity
    //   1477: ifeq -> 1507
    //   1480: aload #25
    //   1482: checkcast net/minecraft/world/entity/LivingEntity
    //   1485: astore #26
    //   1487: aload #26
    //   1489: aload #26
    //   1491: invokevirtual m_146908_ : ()F
    //   1494: putfield f_20884_ : F
    //   1497: aload #26
    //   1499: aload #26
    //   1501: invokevirtual m_146908_ : ()F
    //   1504: putfield f_20886_ : F
    //   1507: aload #24
    //   1509: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1512: ldc_w 'Player'
    //   1515: aload_1
    //   1516: instanceof net/minecraft/world/entity/player/Player
    //   1519: ifne -> 1535
    //   1522: aload_1
    //   1523: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1526: ldc_w 'Player'
    //   1529: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1532: ifeq -> 1539
    //   1535: iconst_1
    //   1536: goto -> 1540
    //   1539: iconst_0
    //   1540: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1543: aload #24
    //   1545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1548: ldc_w 'JujutsuSorcerer'
    //   1551: aload_1
    //   1552: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1555: ldc_w 'JujutsuSorcerer'
    //   1558: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1561: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1564: aload #24
    //   1566: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1569: ldc_w 'CurseUser'
    //   1572: aload_1
    //   1573: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1576: ldc_w 'CurseUser'
    //   1579: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1582: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1585: aload #24
    //   1587: instanceof net/mcreator/jujutsucraft/entity/Doll1Entity
    //   1590: ifeq -> 1615
    //   1593: aload #24
    //   1595: checkcast net/mcreator/jujutsucraft/entity/Doll1Entity
    //   1598: astore #25
    //   1600: aload #25
    //   1602: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1605: getstatic net/mcreator/jujutsucraft/entity/Doll1Entity.DATA_move : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1608: iconst_1
    //   1609: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1612: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   1615: aload #24
    //   1617: instanceof net/minecraft/world/entity/LivingEntity
    //   1620: ifeq -> 1668
    //   1623: aload #24
    //   1625: checkcast net/minecraft/world/entity/LivingEntity
    //   1628: astore #25
    //   1630: aload #25
    //   1632: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1635: invokevirtual m_5776_ : ()Z
    //   1638: ifne -> 1668
    //   1641: aload #25
    //   1643: new net/minecraft/world/effect/MobEffectInstance
    //   1646: dup
    //   1647: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.HIGH_SPEED : Lnet/minecraftforge/registries/RegistryObject;
    //   1650: invokevirtual get : ()Ljava/lang/Object;
    //   1653: checkcast net/minecraft/world/effect/MobEffect
    //   1656: bipush #100
    //   1658: iconst_0
    //   1659: iconst_0
    //   1660: iconst_0
    //   1661: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1664: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1667: pop
    //   1668: aload #24
    //   1670: instanceof net/minecraft/world/entity/LivingEntity
    //   1673: ifeq -> 1721
    //   1676: aload #24
    //   1678: checkcast net/minecraft/world/entity/LivingEntity
    //   1681: astore #25
    //   1683: aload #25
    //   1685: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1688: invokevirtual m_5776_ : ()Z
    //   1691: ifne -> 1721
    //   1694: aload #25
    //   1696: new net/minecraft/world/effect/MobEffectInstance
    //   1699: dup
    //   1700: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1703: invokevirtual get : ()Ljava/lang/Object;
    //   1706: checkcast net/minecraft/world/effect/MobEffect
    //   1709: bipush #50
    //   1711: iconst_0
    //   1712: iconst_0
    //   1713: iconst_0
    //   1714: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1717: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1720: pop
    //   1721: aload #24
    //   1723: instanceof net/minecraft/world/entity/LivingEntity
    //   1726: ifeq -> 1775
    //   1729: aload #24
    //   1731: checkcast net/minecraft/world/entity/LivingEntity
    //   1734: astore #25
    //   1736: aload #25
    //   1738: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1741: invokevirtual m_5776_ : ()Z
    //   1744: ifne -> 1775
    //   1747: aload #25
    //   1749: new net/minecraft/world/effect/MobEffectInstance
    //   1752: dup
    //   1753: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1756: invokevirtual get : ()Ljava/lang/Object;
    //   1759: checkcast net/minecraft/world/effect/MobEffect
    //   1762: ldc_w 2147483647
    //   1765: iconst_0
    //   1766: iconst_0
    //   1767: iconst_0
    //   1768: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1771: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1774: pop
    //   1775: aload_1
    //   1776: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1779: ldc 'cnt1'
    //   1781: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1784: ldc2_w 4.0
    //   1787: drem
    //   1788: dconst_1
    //   1789: dcmpl
    //   1790: ifne -> 1822
    //   1793: aload #24
    //   1795: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1798: ldc 'skill'
    //   1800: ldc2_w 1706.0
    //   1803: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1806: aload #24
    //   1808: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1811: ldc 'cnt1'
    //   1813: ldc2_w 5.0
    //   1816: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1819: goto -> 1835
    //   1822: aload #24
    //   1824: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1827: ldc 'skill'
    //   1829: ldc2_w 2004.0
    //   1832: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1835: aload #24
    //   1837: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1840: ldc 'cnt6'
    //   1842: ldc2_w -2.5
    //   1845: aload_1
    //   1846: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1849: ldc 'cnt6'
    //   1851: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1854: dadd
    //   1855: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1858: aload #23
    //   1860: aload #24
    //   1862: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1865: pop
    //   1866: aload_1
    //   1867: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1870: ldc 'cnt1'
    //   1872: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1875: ldc2_w 20.0
    //   1878: dcmpl
    //   1879: ifle -> 1892
    //   1882: aload_1
    //   1883: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1886: ldc 'skill'
    //   1888: dconst_0
    //   1889: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1892: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #29	-> 0
    //   #30	-> 4
    //   #31	-> 5
    //   #32	-> 7
    //   #33	-> 9
    //   #34	-> 12
    //   #35	-> 15
    //   #36	-> 18
    //   #37	-> 21
    //   #38	-> 24
    //   #39	-> 27
    //   #40	-> 30
    //   #41	-> 33
    //   #42	-> 36
    //   #43	-> 56
    //   #44	-> 62
    //   #45	-> 78
    //   #46	-> 84
    //   #47	-> 98
    //   #48	-> 126
    //   #49	-> 134
    //   #50	-> 159
    //   #51	-> 215
    //   #48	-> 243
    //   #52	-> 246
    //   #53	-> 256
    //   #54	-> 268
    //   #55	-> 303
    //   #56	-> 338
    //   #57	-> 371
    //   #58	-> 406
    //   #61	-> 416
    //   #62	-> 432
    //   #65	-> 442
    //   #66	-> 454
    //   #67	-> 464
    //   #68	-> 488
    //   #69	-> 508
    //   #70	-> 532
    //   #71	-> 567
    //   #72	-> 583
    //   #73	-> 605
    //   #74	-> 621
    //   #75	-> 633
    //   #76	-> 654
    //   #78	-> 671
    //   #80	-> 678
    //   #81	-> 708
    //   #89	-> 727
    //   #90	-> 743
    //   #92	-> 754
    //   #95	-> 760
    //   #96	-> 774
    //   #97	-> 788
    //   #98	-> 801
    //   #99	-> 810
    //   #100	-> 843
    //   #101	-> 863
    //   #103	-> 868
    //   #104	-> 886
    //   #105	-> 901
    //   #107	-> 914
    //   #108	-> 941
    //   #109	-> 947
    //   #110	-> 958
    //   #111	-> 979
    //   #112	-> 1006
    //   #113	-> 1027
    //   #114	-> 1042
    //   #116	-> 1055
    //   #117	-> 1068
    //   #118	-> 1100
    //   #119	-> 1105
    //   #120	-> 1125
    //   #121	-> 1154
    //   #122	-> 1162
    //   #123	-> 1207
    //   #124	-> 1231
    //   #125	-> 1275
    //   #121	-> 1281
    //   #126	-> 1284
    //   #127	-> 1335
    //   #128	-> 1350
    //   #129	-> 1371
    //   #130	-> 1392
    //   #132	-> 1413
    //   #133	-> 1417
    //   #134	-> 1426
    //   #135	-> 1432
    //   #136	-> 1442
    //   #137	-> 1452
    //   #138	-> 1462
    //   #139	-> 1472
    //   #140	-> 1487
    //   #141	-> 1497
    //   #144	-> 1507
    //   #145	-> 1543
    //   #146	-> 1564
    //   #147	-> 1585
    //   #148	-> 1600
    //   #149	-> 1615
    //   #150	-> 1641
    //   #151	-> 1668
    //   #152	-> 1694
    //   #153	-> 1721
    //   #154	-> 1747
    //   #155	-> 1775
    //   #156	-> 1793
    //   #157	-> 1806
    //   #159	-> 1822
    //   #161	-> 1835
    //   #162	-> 1858
    //   #166	-> 1866
    //   #167	-> 1882
    //   #170	-> 1892
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   111	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   147	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   172	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   197	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   228	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   281	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   316	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   351	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   384	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   477	31	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   521	46	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   646	25	23	_level	Lnet/minecraft/world/level/Level;
    //   708	19	23	_setval	D
    //   801	9	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   823	40	23	_livingEntity46	Lnet/minecraft/world/entity/LivingEntity;
    //   1177	28	26	_livingEntity60	Lnet/minecraft/world/entity/LivingEntity;
    //   1244	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1220	55	27	_livEnt61	Lnet/minecraft/world/entity/LivingEntity;
    //   1140	144	25	_livingEntity64	Lnet/minecraft/world/entity/LivingEntity;
    //   1305	26	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1487	20	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1417	90	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   1600	15	25	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/Doll1Entity;
    //   1630	38	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1683	38	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1736	39	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1100	766	24	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1068	798	23	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	1893	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1893	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1886	2	target_entity	Lnet/minecraft/world/entity/Entity;
    //   9	1884	3	size	D
    //   12	1881	5	x_pos	D
    //   15	1878	7	y_pos	D
    //   18	1875	9	z_pos	D
    //   21	1872	11	NUM1	D
    //   24	1869	13	picth	D
    //   27	1866	15	yaw	D
    //   30	1863	17	HP	D
    //   33	1860	19	distance	D
    //   36	1857	21	pitch	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonDollsRainProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */