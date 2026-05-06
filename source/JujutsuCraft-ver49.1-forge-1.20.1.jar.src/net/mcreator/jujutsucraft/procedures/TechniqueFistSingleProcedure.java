package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueFistSingleProcedure {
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
    //   22: aload_1
    //   23: invokevirtual m_6144_ : ()Z
    //   26: ifeq -> 58
    //   29: aload_1
    //   30: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   33: ldc 'cnt2'
    //   35: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   38: dconst_0
    //   39: dcmpl
    //   40: ifne -> 58
    //   43: aload_1
    //   44: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   47: ldc 'skill'
    //   49: ldc2_w 2206.0
    //   52: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   55: goto -> 1658
    //   58: aload_1
    //   59: fconst_0
    //   60: putfield f_19789_ : F
    //   63: aload_1
    //   64: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   67: ldc 'cnt1'
    //   69: aload_1
    //   70: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   73: ldc 'cnt1'
    //   75: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   78: dconst_1
    //   79: dadd
    //   80: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   83: aload_1
    //   84: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   87: ldc 'cnt2'
    //   89: aload_1
    //   90: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   93: ldc 'cnt2'
    //   95: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   98: dconst_1
    //   99: dadd
    //   100: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   103: aload_1
    //   104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   107: ldc 'cnt1'
    //   109: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   112: dconst_1
    //   113: dcmpg
    //   114: ifgt -> 726
    //   117: aload_1
    //   118: instanceof net/minecraft/world/entity/LivingEntity
    //   121: ifeq -> 161
    //   124: aload_1
    //   125: checkcast net/minecraft/world/entity/LivingEntity
    //   128: astore #14
    //   130: aload #14
    //   132: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   135: invokevirtual m_5776_ : ()Z
    //   138: ifne -> 161
    //   141: aload #14
    //   143: new net/minecraft/world/effect/MobEffectInstance
    //   146: dup
    //   147: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   150: iconst_5
    //   151: iconst_4
    //   152: iconst_0
    //   153: iconst_0
    //   154: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   157: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   160: pop
    //   161: aload_1
    //   162: instanceof net/minecraft/world/entity/Mob
    //   165: ifeq -> 182
    //   168: aload_1
    //   169: checkcast net/minecraft/world/entity/Mob
    //   172: astore #14
    //   174: aload #14
    //   176: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   179: goto -> 183
    //   182: aconst_null
    //   183: instanceof net/minecraft/world/entity/LivingEntity
    //   186: ifeq -> 430
    //   189: aload_1
    //   190: instanceof net/minecraft/world/entity/LivingEntity
    //   193: ifeq -> 234
    //   196: aload_1
    //   197: checkcast net/minecraft/world/entity/LivingEntity
    //   200: astore #15
    //   202: aload #15
    //   204: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   207: invokevirtual m_5776_ : ()Z
    //   210: ifne -> 234
    //   213: aload #15
    //   215: new net/minecraft/world/effect/MobEffectInstance
    //   218: dup
    //   219: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   222: iconst_5
    //   223: bipush #9
    //   225: iconst_0
    //   226: iconst_0
    //   227: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   230: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   233: pop
    //   234: aload_1
    //   235: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   238: ldc 'PRESS_Z'
    //   240: iconst_0
    //   241: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   244: aload_0
    //   245: aload_1
    //   246: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   249: ldc2_w 8.0
    //   252: dcmpl
    //   253: ifle -> 404
    //   256: aload_1
    //   257: instanceof net/minecraft/world/entity/Mob
    //   260: ifeq -> 277
    //   263: aload_1
    //   264: checkcast net/minecraft/world/entity/Mob
    //   267: astore #15
    //   269: aload #15
    //   271: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   274: goto -> 278
    //   277: aconst_null
    //   278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   281: ldc 'skill'
    //   283: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   286: dconst_0
    //   287: dcmpl
    //   288: ifeq -> 394
    //   291: aload_1
    //   292: instanceof net/minecraft/world/entity/Mob
    //   295: ifeq -> 312
    //   298: aload_1
    //   299: checkcast net/minecraft/world/entity/Mob
    //   302: astore #16
    //   304: aload #16
    //   306: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   309: goto -> 313
    //   312: aconst_null
    //   313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   316: ldc 'skill'
    //   318: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   321: dconst_0
    //   322: dcmpl
    //   323: ifeq -> 359
    //   326: aload_1
    //   327: instanceof net/minecraft/world/entity/Mob
    //   330: ifeq -> 347
    //   333: aload_1
    //   334: checkcast net/minecraft/world/entity/Mob
    //   337: astore #17
    //   339: aload #17
    //   341: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   344: goto -> 348
    //   347: aconst_null
    //   348: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   351: ldc 'attack'
    //   353: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   356: ifne -> 394
    //   359: aload_1
    //   360: instanceof net/minecraft/world/entity/Mob
    //   363: ifeq -> 380
    //   366: aload_1
    //   367: checkcast net/minecraft/world/entity/Mob
    //   370: astore #18
    //   372: aload #18
    //   374: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   377: goto -> 381
    //   380: aconst_null
    //   381: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   384: ldc 'Damage'
    //   386: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   389: dconst_0
    //   390: dcmpl
    //   391: ifne -> 404
    //   394: aload_1
    //   395: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   398: ldc 'PRESS_Z'
    //   400: iconst_1
    //   401: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   404: aload_1
    //   405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   408: ldc 'cnt6'
    //   410: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   413: ldc2_w 5.0
    //   416: dcmpl
    //   417: iflt -> 430
    //   420: aload_1
    //   421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   424: ldc 'PRESS_Z'
    //   426: iconst_0
    //   427: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   430: aload_1
    //   431: invokevirtual m_20185_ : ()D
    //   434: dstore_2
    //   435: aload_1
    //   436: invokevirtual m_20186_ : ()D
    //   439: aload_1
    //   440: invokevirtual m_20206_ : ()F
    //   443: f2d
    //   444: ldc2_w 0.5
    //   447: dmul
    //   448: dadd
    //   449: dstore #4
    //   451: aload_1
    //   452: invokevirtual m_20189_ : ()D
    //   455: dstore #6
    //   457: aload_1
    //   458: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   461: ldc 'PRESS_Z'
    //   463: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   466: ifeq -> 726
    //   469: aload_1
    //   470: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   473: ldc 'cnt1'
    //   475: dconst_0
    //   476: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   479: aload_1
    //   480: instanceof net/minecraft/world/entity/LivingEntity
    //   483: ifeq -> 538
    //   486: aload_1
    //   487: checkcast net/minecraft/world/entity/LivingEntity
    //   490: astore #14
    //   492: aload #14
    //   494: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   497: invokevirtual m_5776_ : ()Z
    //   500: ifne -> 538
    //   503: aload #14
    //   505: new net/minecraft/world/effect/MobEffectInstance
    //   508: dup
    //   509: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   512: invokevirtual get : ()Ljava/lang/Object;
    //   515: checkcast net/minecraft/world/effect/MobEffect
    //   518: aload_1
    //   519: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   522: ldc 'COOLDOWN_TICKS'
    //   524: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   527: d2i
    //   528: iconst_0
    //   529: iconst_0
    //   530: iconst_0
    //   531: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   534: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   537: pop
    //   538: aload_1
    //   539: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   542: ldc 'cnt6'
    //   544: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   547: ldc2_w 5.0
    //   550: dcmpl
    //   551: iflt -> 563
    //   554: aload_0
    //   555: aload_1
    //   556: dconst_1
    //   557: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   560: goto -> 569
    //   563: aload_0
    //   564: aload_1
    //   565: dconst_0
    //   566: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   569: aload_1
    //   570: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   573: ldc 'cnt6'
    //   575: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   578: ldc2_w 5.0
    //   581: dcmpg
    //   582: ifge -> 726
    //   585: aload_1
    //   586: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   589: ldc 'cnt6'
    //   591: aload_1
    //   592: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   595: ldc 'cnt6'
    //   597: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   600: ldc2_w 0.1
    //   603: dadd
    //   604: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   607: aload_1
    //   608: instanceof net/minecraft/world/entity/player/Player
    //   611: ifeq -> 661
    //   614: aload_1
    //   615: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   618: aconst_null
    //   619: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   622: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   625: dup
    //   626: invokespecial <init> : ()V
    //   629: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   632: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   635: getfield PlayerCursePowerChange : D
    //   638: dconst_1
    //   639: dsub
    //   640: dstore #14
    //   642: aload_1
    //   643: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   646: aconst_null
    //   647: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   650: dload #14
    //   652: aload_1
    //   653: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   658: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   661: aload_1
    //   662: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   665: ldc 'cnt6'
    //   667: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   670: ldc2_w 5.0
    //   673: dcmpl
    //   674: iflt -> 726
    //   677: aload_1
    //   678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   681: ldc 'cnt6'
    //   683: ldc2_w 5.0
    //   686: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   689: aload_0
    //   690: instanceof net/minecraft/world/level/Level
    //   693: ifeq -> 726
    //   696: aload_0
    //   697: checkcast net/minecraft/world/level/Level
    //   700: astore #14
    //   702: aload #14
    //   704: invokevirtual m_5776_ : ()Z
    //   707: ifne -> 726
    //   710: aload #14
    //   712: aconst_null
    //   713: dload_2
    //   714: dload #4
    //   716: dload #6
    //   718: fconst_0
    //   719: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   722: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   725: pop
    //   726: aload_1
    //   727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   730: ldc 'cnt1'
    //   732: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   735: ldc2_w 2.0
    //   738: dcmpl
    //   739: ifne -> 1632
    //   742: aload_1
    //   743: instanceof net/minecraft/world/entity/LivingEntity
    //   746: ifeq -> 764
    //   749: aload_1
    //   750: checkcast net/minecraft/world/entity/LivingEntity
    //   753: astore #14
    //   755: aload #14
    //   757: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   760: iconst_1
    //   761: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   764: aload_1
    //   765: instanceof net/minecraft/world/entity/LivingEntity
    //   768: ifeq -> 817
    //   771: aload_1
    //   772: checkcast net/minecraft/world/entity/LivingEntity
    //   775: astore #14
    //   777: aload #14
    //   779: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   782: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   785: invokevirtual get : ()Ljava/lang/Object;
    //   788: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   791: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   794: ifeq -> 817
    //   797: aload #14
    //   799: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   802: invokevirtual get : ()Ljava/lang/Object;
    //   805: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   808: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   811: ldc2_w -7.0
    //   814: invokevirtual m_22100_ : (D)V
    //   817: aload_0
    //   818: aload_1
    //   819: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   822: aload_1
    //   823: instanceof net/minecraft/world/entity/Mob
    //   826: ifeq -> 843
    //   829: aload_1
    //   830: checkcast net/minecraft/world/entity/Mob
    //   833: astore #14
    //   835: aload #14
    //   837: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   840: goto -> 844
    //   843: aconst_null
    //   844: instanceof net/minecraft/world/entity/LivingEntity
    //   847: ifeq -> 970
    //   850: aload_1
    //   851: instanceof net/minecraft/world/entity/Mob
    //   854: ifeq -> 871
    //   857: aload_1
    //   858: checkcast net/minecraft/world/entity/Mob
    //   861: astore #15
    //   863: aload #15
    //   865: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   868: goto -> 872
    //   871: aconst_null
    //   872: invokevirtual m_20185_ : ()D
    //   875: dstore_2
    //   876: aload_1
    //   877: instanceof net/minecraft/world/entity/Mob
    //   880: ifeq -> 897
    //   883: aload_1
    //   884: checkcast net/minecraft/world/entity/Mob
    //   887: astore #16
    //   889: aload #16
    //   891: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   894: goto -> 898
    //   897: aconst_null
    //   898: invokevirtual m_20186_ : ()D
    //   901: aload_1
    //   902: instanceof net/minecraft/world/entity/Mob
    //   905: ifeq -> 922
    //   908: aload_1
    //   909: checkcast net/minecraft/world/entity/Mob
    //   912: astore #15
    //   914: aload #15
    //   916: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   919: goto -> 923
    //   922: aconst_null
    //   923: invokevirtual m_20206_ : ()F
    //   926: f2d
    //   927: ldc2_w 0.5
    //   930: dmul
    //   931: dadd
    //   932: dstore #4
    //   934: aload_1
    //   935: instanceof net/minecraft/world/entity/Mob
    //   938: ifeq -> 955
    //   941: aload_1
    //   942: checkcast net/minecraft/world/entity/Mob
    //   945: astore #15
    //   947: aload #15
    //   949: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   952: goto -> 956
    //   955: aconst_null
    //   956: invokevirtual m_20189_ : ()D
    //   959: dstore #6
    //   961: dload_2
    //   962: dload #4
    //   964: dload #6
    //   966: aload_1
    //   967: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   970: aload_1
    //   971: invokevirtual m_146908_ : ()F
    //   974: ldc_w 90.0
    //   977: fadd
    //   978: f2d
    //   979: invokestatic toRadians : (D)D
    //   982: dstore #12
    //   984: aload_1
    //   985: invokevirtual m_146909_ : ()F
    //   988: f2d
    //   989: invokestatic toRadians : (D)D
    //   992: dstore #10
    //   994: aload_1
    //   995: invokevirtual m_20185_ : ()D
    //   998: dload #12
    //   1000: invokestatic cos : (D)D
    //   1003: dload #10
    //   1005: invokestatic cos : (D)D
    //   1008: dmul
    //   1009: fconst_1
    //   1010: aload_1
    //   1011: invokevirtual m_20205_ : ()F
    //   1014: fadd
    //   1015: f2d
    //   1016: dmul
    //   1017: dadd
    //   1018: dstore_2
    //   1019: aload_1
    //   1020: invokevirtual m_20186_ : ()D
    //   1023: aload_1
    //   1024: invokevirtual m_20206_ : ()F
    //   1027: f2d
    //   1028: ldc2_w 0.75
    //   1031: dmul
    //   1032: dadd
    //   1033: dload #10
    //   1035: invokestatic sin : (D)D
    //   1038: ldc2_w -1.0
    //   1041: dmul
    //   1042: fconst_1
    //   1043: aload_1
    //   1044: invokevirtual m_20205_ : ()F
    //   1047: fadd
    //   1048: f2d
    //   1049: dmul
    //   1050: dadd
    //   1051: dstore #4
    //   1053: aload_1
    //   1054: invokevirtual m_20189_ : ()D
    //   1057: dload #12
    //   1059: invokestatic sin : (D)D
    //   1062: dload #10
    //   1064: invokestatic cos : (D)D
    //   1067: dmul
    //   1068: fconst_1
    //   1069: aload_1
    //   1070: invokevirtual m_20205_ : ()F
    //   1073: fadd
    //   1074: f2d
    //   1075: dmul
    //   1076: dadd
    //   1077: dstore #6
    //   1079: bipush #30
    //   1081: aload_1
    //   1082: instanceof net/minecraft/world/entity/LivingEntity
    //   1085: ifeq -> 1119
    //   1088: aload_1
    //   1089: checkcast net/minecraft/world/entity/LivingEntity
    //   1092: astore #14
    //   1094: aload #14
    //   1096: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1099: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1102: ifeq -> 1119
    //   1105: aload #14
    //   1107: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1110: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1113: invokevirtual m_19564_ : ()I
    //   1116: goto -> 1120
    //   1119: iconst_0
    //   1120: bipush #8
    //   1122: imul
    //   1123: iadd
    //   1124: i2d
    //   1125: dconst_1
    //   1126: aload_1
    //   1127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1130: ldc 'cnt6'
    //   1132: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1135: ldc2_w 0.1
    //   1138: dmul
    //   1139: dadd
    //   1140: dmul
    //   1141: dstore #8
    //   1143: aload_0
    //   1144: instanceof net/minecraft/server/level/ServerLevel
    //   1147: ifeq -> 1632
    //   1150: aload_0
    //   1151: checkcast net/minecraft/server/level/ServerLevel
    //   1154: astore #14
    //   1156: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.FIST : Lnet/minecraftforge/registries/RegistryObject;
    //   1159: invokevirtual get : ()Ljava/lang/Object;
    //   1162: checkcast net/minecraft/world/entity/EntityType
    //   1165: aload #14
    //   1167: aconst_null
    //   1168: aconst_null
    //   1169: dload_2
    //   1170: dload #4
    //   1172: dload #6
    //   1174: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1177: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1180: iconst_0
    //   1181: iconst_0
    //   1182: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1185: astore #15
    //   1187: aload #15
    //   1189: ifnull -> 1632
    //   1192: aload #15
    //   1194: aload_0
    //   1195: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1200: invokeinterface m_188501_ : ()F
    //   1205: ldc_w 360.0
    //   1208: fmul
    //   1209: invokevirtual m_146922_ : (F)V
    //   1212: aload_1
    //   1213: aload #15
    //   1215: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1218: aload #15
    //   1220: astore #16
    //   1222: aload #16
    //   1224: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1227: invokevirtual m_5776_ : ()Z
    //   1230: ifne -> 1325
    //   1233: aload #16
    //   1235: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1238: ifnull -> 1325
    //   1241: aload #16
    //   1243: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1246: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1249: new net/minecraft/commands/CommandSourceStack
    //   1252: dup
    //   1253: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1256: aload #16
    //   1258: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1261: aload #16
    //   1263: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1266: aload #16
    //   1268: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1271: instanceof net/minecraft/server/level/ServerLevel
    //   1274: ifeq -> 1288
    //   1277: aload #16
    //   1279: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1282: checkcast net/minecraft/server/level/ServerLevel
    //   1285: goto -> 1289
    //   1288: aconst_null
    //   1289: iconst_4
    //   1290: aload #16
    //   1292: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1295: invokeinterface getString : ()Ljava/lang/String;
    //   1300: aload #16
    //   1302: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1305: aload #16
    //   1307: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1310: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1313: aload #16
    //   1315: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1318: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1321: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1324: pop
    //   1325: aload #15
    //   1327: astore #16
    //   1329: aload #16
    //   1331: aload_1
    //   1332: invokevirtual m_146908_ : ()F
    //   1335: invokevirtual m_146922_ : (F)V
    //   1338: aload #16
    //   1340: aload_1
    //   1341: invokevirtual m_146909_ : ()F
    //   1344: invokevirtual m_146926_ : (F)V
    //   1347: aload #16
    //   1349: aload #16
    //   1351: invokevirtual m_146908_ : ()F
    //   1354: invokevirtual m_5618_ : (F)V
    //   1357: aload #16
    //   1359: aload #16
    //   1361: invokevirtual m_146908_ : ()F
    //   1364: invokevirtual m_5616_ : (F)V
    //   1367: aload #16
    //   1369: aload #16
    //   1371: invokevirtual m_146908_ : ()F
    //   1374: putfield f_19859_ : F
    //   1377: aload #16
    //   1379: aload #16
    //   1381: invokevirtual m_146909_ : ()F
    //   1384: putfield f_19860_ : F
    //   1387: aload #16
    //   1389: instanceof net/minecraft/world/entity/LivingEntity
    //   1392: ifeq -> 1422
    //   1395: aload #16
    //   1397: checkcast net/minecraft/world/entity/LivingEntity
    //   1400: astore #17
    //   1402: aload #17
    //   1404: aload #17
    //   1406: invokevirtual m_146908_ : ()F
    //   1409: putfield f_20884_ : F
    //   1412: aload #17
    //   1414: aload #17
    //   1416: invokevirtual m_146908_ : ()F
    //   1419: putfield f_20886_ : F
    //   1422: aload #15
    //   1424: instanceof net/minecraft/world/entity/LivingEntity
    //   1427: ifeq -> 1464
    //   1430: aload #15
    //   1432: checkcast net/minecraft/world/entity/LivingEntity
    //   1435: astore #16
    //   1437: aload #16
    //   1439: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1442: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1445: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1448: ifeq -> 1464
    //   1451: aload #16
    //   1453: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1456: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1459: dload #8
    //   1461: invokevirtual m_22100_ : (D)V
    //   1464: aload #15
    //   1466: instanceof net/minecraft/world/entity/LivingEntity
    //   1469: ifeq -> 1487
    //   1472: aload #15
    //   1474: checkcast net/minecraft/world/entity/LivingEntity
    //   1477: astore #16
    //   1479: aload #16
    //   1481: dload #8
    //   1483: d2f
    //   1484: invokevirtual m_21153_ : (F)V
    //   1487: aload #15
    //   1489: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1492: ldc 'cnt6'
    //   1494: aload_1
    //   1495: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1498: ldc 'cnt6'
    //   1500: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1503: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1506: aload #15
    //   1508: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1511: ldc_w 'move'
    //   1514: dconst_1
    //   1515: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1518: aload #15
    //   1520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1523: ldc_w 'speed'
    //   1526: ldc2_w 0.3
    //   1529: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1532: aload #15
    //   1534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1537: ldc 'cnt6'
    //   1539: aload_1
    //   1540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1543: ldc 'cnt6'
    //   1545: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1548: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1551: aload #15
    //   1553: instanceof net/minecraft/world/entity/LivingEntity
    //   1556: ifeq -> 1624
    //   1559: aload #15
    //   1561: checkcast net/minecraft/world/entity/LivingEntity
    //   1564: astore #16
    //   1566: aload #16
    //   1568: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1571: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1574: invokevirtual get : ()Ljava/lang/Object;
    //   1577: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1580: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1583: ifeq -> 1624
    //   1586: aload #16
    //   1588: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1591: invokevirtual get : ()Ljava/lang/Object;
    //   1594: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1597: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1600: ldc2_w 20.0
    //   1603: aload_1
    //   1604: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1607: ldc 'cnt6'
    //   1609: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1612: ldc2_w 4.0
    //   1615: dmul
    //   1616: dadd
    //   1617: ldc2_w 0.1
    //   1620: dmul
    //   1621: invokevirtual m_22100_ : (D)V
    //   1624: aload #14
    //   1626: aload #15
    //   1628: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1631: pop
    //   1632: aload_1
    //   1633: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1636: ldc 'cnt1'
    //   1638: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1641: ldc2_w 10.0
    //   1644: dcmpl
    //   1645: ifle -> 1658
    //   1648: aload_1
    //   1649: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1652: ldc 'skill'
    //   1654: dconst_0
    //   1655: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1658: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #26	-> 0
    //   #27	-> 4
    //   #28	-> 5
    //   #29	-> 7
    //   #30	-> 10
    //   #31	-> 13
    //   #32	-> 16
    //   #33	-> 19
    //   #34	-> 22
    //   #35	-> 43
    //   #37	-> 58
    //   #38	-> 63
    //   #39	-> 83
    //   #40	-> 103
    //   #41	-> 117
    //   #42	-> 141
    //   #43	-> 161
    //   #44	-> 189
    //   #45	-> 213
    //   #46	-> 234
    //   #47	-> 244
    //   #48	-> 256
    //   #49	-> 291
    //   #50	-> 326
    //   #51	-> 359
    //   #52	-> 394
    //   #55	-> 404
    //   #56	-> 420
    //   #59	-> 430
    //   #60	-> 435
    //   #61	-> 451
    //   #62	-> 457
    //   #63	-> 469
    //   #64	-> 479
    //   #65	-> 503
    //   #66	-> 538
    //   #67	-> 554
    //   #69	-> 563
    //   #71	-> 569
    //   #72	-> 585
    //   #73	-> 607
    //   #75	-> 614
    //   #76	-> 642
    //   #82	-> 661
    //   #83	-> 677
    //   #84	-> 689
    //   #85	-> 710
    //   #90	-> 726
    //   #91	-> 742
    //   #92	-> 755
    //   #93	-> 764
    //   #94	-> 797
    //   #95	-> 817
    //   #96	-> 822
    //   #97	-> 850
    //   #98	-> 876
    //   #99	-> 934
    //   #100	-> 961
    //   #102	-> 970
    //   #103	-> 984
    //   #104	-> 994
    //   #105	-> 1019
    //   #106	-> 1053
    //   #107	-> 1079
    //   #108	-> 1143
    //   #109	-> 1156
    //   #110	-> 1187
    //   #111	-> 1192
    //   #112	-> 1212
    //   #114	-> 1218
    //   #115	-> 1222
    //   #116	-> 1241
    //   #117	-> 1292
    //   #116	-> 1321
    //   #121	-> 1325
    //   #122	-> 1329
    //   #123	-> 1338
    //   #124	-> 1347
    //   #125	-> 1357
    //   #126	-> 1367
    //   #127	-> 1377
    //   #128	-> 1387
    //   #129	-> 1402
    //   #130	-> 1412
    //   #133	-> 1422
    //   #134	-> 1451
    //   #135	-> 1464
    //   #136	-> 1479
    //   #137	-> 1487
    //   #138	-> 1506
    //   #139	-> 1518
    //   #140	-> 1532
    //   #141	-> 1551
    //   #142	-> 1586
    //   #143	-> 1624
    //   #147	-> 1632
    //   #148	-> 1648
    //   #151	-> 1658
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   130	31	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   174	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   202	32	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   269	8	15	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   304	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   339	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   372	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   492	46	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   642	19	14	_setval	D
    //   702	24	14	_level	Lnet/minecraft/world/level/Level;
    //   755	9	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   777	40	14	_livingEntity43	Lnet/minecraft/world/entity/LivingEntity;
    //   835	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   863	8	15	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   889	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   914	8	15	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   947	8	15	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1094	25	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1222	103	16	_ent	Lnet/minecraft/world/entity/Entity;
    //   1402	20	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1329	93	16	_ent	Lnet/minecraft/world/entity/Entity;
    //   1437	27	16	_livingEntity73	Lnet/minecraft/world/entity/LivingEntity;
    //   1479	8	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1566	58	16	_livingEntity88	Lnet/minecraft/world/entity/LivingEntity;
    //   1187	445	15	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1156	476	14	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	1659	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1659	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1652	2	x_pos	D
    //   10	1649	4	y_pos	D
    //   13	1646	6	z_pos	D
    //   16	1643	8	HP	D
    //   19	1640	10	pitch	D
    //   22	1637	12	yaw	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueFistSingleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */