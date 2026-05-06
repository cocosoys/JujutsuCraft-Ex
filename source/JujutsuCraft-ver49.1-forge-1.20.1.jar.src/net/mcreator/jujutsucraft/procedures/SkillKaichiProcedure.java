package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillKaichiProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: iconst_0
    //   10: istore #4
    //   12: dconst_0
    //   13: dstore #5
    //   15: dconst_0
    //   16: dstore #7
    //   18: dconst_0
    //   19: dstore #9
    //   21: dconst_0
    //   22: dstore #11
    //   24: dconst_0
    //   25: dstore #13
    //   27: dconst_0
    //   28: dstore #15
    //   30: dconst_0
    //   31: dstore #17
    //   33: dconst_0
    //   34: dstore #19
    //   36: dconst_0
    //   37: dstore #21
    //   39: dconst_0
    //   40: dstore #23
    //   42: dconst_0
    //   43: dstore #25
    //   45: dconst_0
    //   46: dstore #27
    //   48: dconst_0
    //   49: dstore #29
    //   51: aload_1
    //   52: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   55: ldc 'cnt1'
    //   57: aload_1
    //   58: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   61: ldc 'cnt1'
    //   63: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   66: dconst_1
    //   67: dadd
    //   68: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   71: aload_1
    //   72: instanceof net/minecraft/world/entity/LivingEntity
    //   75: ifeq -> 116
    //   78: aload_1
    //   79: checkcast net/minecraft/world/entity/LivingEntity
    //   82: astore #31
    //   84: aload #31
    //   86: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   89: invokevirtual m_5776_ : ()Z
    //   92: ifne -> 116
    //   95: aload #31
    //   97: new net/minecraft/world/effect/MobEffectInstance
    //   100: dup
    //   101: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   104: bipush #10
    //   106: iconst_5
    //   107: iconst_0
    //   108: iconst_0
    //   109: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   112: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   115: pop
    //   116: aload_1
    //   117: instanceof net/minecraft/world/entity/LivingEntity
    //   120: ifeq -> 175
    //   123: aload_1
    //   124: checkcast net/minecraft/world/entity/LivingEntity
    //   127: astore #31
    //   129: aload #31
    //   131: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   134: invokevirtual m_5776_ : ()Z
    //   137: ifne -> 175
    //   140: aload #31
    //   142: new net/minecraft/world/effect/MobEffectInstance
    //   145: dup
    //   146: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   149: invokevirtual get : ()Ljava/lang/Object;
    //   152: checkcast net/minecraft/world/effect/MobEffect
    //   155: aload_1
    //   156: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   159: ldc 'COOLDOWN_TICKS'
    //   161: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   164: d2i
    //   165: iconst_0
    //   166: iconst_0
    //   167: iconst_0
    //   168: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   171: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   174: pop
    //   175: aload_1
    //   176: instanceof net/minecraft/world/entity/LivingEntity
    //   179: ifeq -> 228
    //   182: aload_1
    //   183: checkcast net/minecraft/world/entity/LivingEntity
    //   186: astore #31
    //   188: aload #31
    //   190: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   193: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   196: invokevirtual get : ()Ljava/lang/Object;
    //   199: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   202: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   205: ifeq -> 228
    //   208: aload #31
    //   210: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   213: invokevirtual get : ()Ljava/lang/Object;
    //   216: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   219: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   222: ldc2_w -4.0
    //   225: invokevirtual m_22100_ : (D)V
    //   228: aload_0
    //   229: aload_1
    //   230: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   233: aload_1
    //   234: instanceof net/minecraft/world/entity/Mob
    //   237: ifeq -> 254
    //   240: aload_1
    //   241: checkcast net/minecraft/world/entity/Mob
    //   244: astore #31
    //   246: aload #31
    //   248: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   251: goto -> 255
    //   254: aconst_null
    //   255: instanceof net/minecraft/world/entity/LivingEntity
    //   258: ifeq -> 427
    //   261: aload_1
    //   262: instanceof net/minecraft/world/entity/LivingEntity
    //   265: ifeq -> 307
    //   268: aload_1
    //   269: checkcast net/minecraft/world/entity/LivingEntity
    //   272: astore #32
    //   274: aload #32
    //   276: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   279: invokevirtual m_5776_ : ()Z
    //   282: ifne -> 307
    //   285: aload #32
    //   287: new net/minecraft/world/effect/MobEffectInstance
    //   290: dup
    //   291: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   294: bipush #10
    //   296: bipush #9
    //   298: iconst_0
    //   299: iconst_0
    //   300: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   303: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   306: pop
    //   307: aload_1
    //   308: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   311: new net/minecraft/world/phys/Vec3
    //   314: dup
    //   315: aload_1
    //   316: instanceof net/minecraft/world/entity/Mob
    //   319: ifeq -> 336
    //   322: aload_1
    //   323: checkcast net/minecraft/world/entity/Mob
    //   326: astore #32
    //   328: aload #32
    //   330: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   333: goto -> 337
    //   336: aconst_null
    //   337: invokevirtual m_20185_ : ()D
    //   340: aload_1
    //   341: instanceof net/minecraft/world/entity/Mob
    //   344: ifeq -> 361
    //   347: aload_1
    //   348: checkcast net/minecraft/world/entity/Mob
    //   351: astore #33
    //   353: aload #33
    //   355: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   358: goto -> 362
    //   361: aconst_null
    //   362: invokevirtual m_20186_ : ()D
    //   365: aload_1
    //   366: instanceof net/minecraft/world/entity/Mob
    //   369: ifeq -> 386
    //   372: aload_1
    //   373: checkcast net/minecraft/world/entity/Mob
    //   376: astore #32
    //   378: aload #32
    //   380: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   383: goto -> 387
    //   386: aconst_null
    //   387: invokevirtual m_20206_ : ()F
    //   390: f2d
    //   391: ldc2_w 0.5
    //   394: dmul
    //   395: dadd
    //   396: aload_1
    //   397: instanceof net/minecraft/world/entity/Mob
    //   400: ifeq -> 417
    //   403: aload_1
    //   404: checkcast net/minecraft/world/entity/Mob
    //   407: astore #32
    //   409: aload #32
    //   411: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   414: goto -> 418
    //   417: aconst_null
    //   418: invokevirtual m_20189_ : ()D
    //   421: invokespecial <init> : (DDD)V
    //   424: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   427: aload_1
    //   428: invokevirtual m_146908_ : ()F
    //   431: ldc 90.0
    //   433: fadd
    //   434: f2d
    //   435: invokestatic toRadians : (D)D
    //   438: dstore #11
    //   440: aload_1
    //   441: invokevirtual m_146909_ : ()F
    //   444: f2d
    //   445: invokestatic toRadians : (D)D
    //   448: dstore #13
    //   450: aload_1
    //   451: invokevirtual m_20185_ : ()D
    //   454: dload #11
    //   456: invokestatic cos : (D)D
    //   459: dload #13
    //   461: invokestatic cos : (D)D
    //   464: dmul
    //   465: ldc2_w 1.5
    //   468: aload_1
    //   469: invokevirtual m_20205_ : ()F
    //   472: f2d
    //   473: dadd
    //   474: dmul
    //   475: dadd
    //   476: dstore #5
    //   478: aload_1
    //   479: invokevirtual m_20186_ : ()D
    //   482: aload_1
    //   483: invokevirtual m_20206_ : ()F
    //   486: f2d
    //   487: ldc2_w 0.6
    //   490: dmul
    //   491: dadd
    //   492: dload #13
    //   494: invokestatic sin : (D)D
    //   497: ldc2_w -1.0
    //   500: dmul
    //   501: ldc2_w 1.5
    //   504: aload_1
    //   505: invokevirtual m_20205_ : ()F
    //   508: f2d
    //   509: dadd
    //   510: dmul
    //   511: dadd
    //   512: dstore #7
    //   514: aload_1
    //   515: invokevirtual m_20189_ : ()D
    //   518: dload #11
    //   520: invokestatic sin : (D)D
    //   523: dload #13
    //   525: invokestatic cos : (D)D
    //   528: dmul
    //   529: ldc2_w 1.5
    //   532: aload_1
    //   533: invokevirtual m_20205_ : ()F
    //   536: f2d
    //   537: dadd
    //   538: dmul
    //   539: dadd
    //   540: dstore #9
    //   542: aload_1
    //   543: instanceof net/minecraft/world/entity/Mob
    //   546: ifeq -> 563
    //   549: aload_1
    //   550: checkcast net/minecraft/world/entity/Mob
    //   553: astore #31
    //   555: aload #31
    //   557: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   560: goto -> 564
    //   563: aconst_null
    //   564: instanceof net/minecraft/world/entity/LivingEntity
    //   567: ifeq -> 766
    //   570: aload_1
    //   571: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   574: ldc 'PRESS_Z'
    //   576: iconst_0
    //   577: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   580: aload_0
    //   581: aload_1
    //   582: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   585: ldc2_w 8.0
    //   588: dcmpl
    //   589: ifle -> 740
    //   592: aload_1
    //   593: instanceof net/minecraft/world/entity/Mob
    //   596: ifeq -> 613
    //   599: aload_1
    //   600: checkcast net/minecraft/world/entity/Mob
    //   603: astore #32
    //   605: aload #32
    //   607: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   610: goto -> 614
    //   613: aconst_null
    //   614: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   617: ldc 'skill'
    //   619: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   622: dconst_0
    //   623: dcmpl
    //   624: ifeq -> 730
    //   627: aload_1
    //   628: instanceof net/minecraft/world/entity/Mob
    //   631: ifeq -> 648
    //   634: aload_1
    //   635: checkcast net/minecraft/world/entity/Mob
    //   638: astore #33
    //   640: aload #33
    //   642: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   645: goto -> 649
    //   648: aconst_null
    //   649: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   652: ldc 'skill'
    //   654: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   657: dconst_0
    //   658: dcmpl
    //   659: ifeq -> 695
    //   662: aload_1
    //   663: instanceof net/minecraft/world/entity/Mob
    //   666: ifeq -> 683
    //   669: aload_1
    //   670: checkcast net/minecraft/world/entity/Mob
    //   673: astore #34
    //   675: aload #34
    //   677: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   680: goto -> 684
    //   683: aconst_null
    //   684: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   687: ldc 'attack'
    //   689: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   692: ifne -> 730
    //   695: aload_1
    //   696: instanceof net/minecraft/world/entity/Mob
    //   699: ifeq -> 716
    //   702: aload_1
    //   703: checkcast net/minecraft/world/entity/Mob
    //   706: astore #35
    //   708: aload #35
    //   710: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   713: goto -> 717
    //   716: aconst_null
    //   717: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   720: ldc 'Damage'
    //   722: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   725: dconst_0
    //   726: dcmpl
    //   727: ifne -> 740
    //   730: aload_1
    //   731: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   734: ldc 'PRESS_Z'
    //   736: iconst_1
    //   737: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   740: aload_1
    //   741: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   744: ldc 'cnt6'
    //   746: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   749: ldc2_w 5.0
    //   752: dcmpl
    //   753: iflt -> 766
    //   756: aload_1
    //   757: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   760: ldc 'PRESS_Z'
    //   762: iconst_0
    //   763: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   766: aload_1
    //   767: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   770: ldc 'PRESS_Z'
    //   772: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   775: ifeq -> 802
    //   778: aload_1
    //   779: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   782: ldc 'cnt1'
    //   784: aload_1
    //   785: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   788: ldc 'cnt1'
    //   790: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   793: ldc2_w 9.0
    //   796: invokestatic min : (DD)D
    //   799: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   802: aload_1
    //   803: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   806: ldc 'cnt6'
    //   808: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   811: ldc2_w 5.0
    //   814: dcmpg
    //   815: ifge -> 840
    //   818: aload_1
    //   819: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   822: ldc 'cnt6'
    //   824: aload_1
    //   825: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   828: ldc 'cnt6'
    //   830: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   833: ldc2_w 0.1
    //   836: dadd
    //   837: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   840: aload_1
    //   841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   844: ldc 'x_pos'
    //   846: dload #5
    //   848: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   851: aload_1
    //   852: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   855: ldc 'y_pos'
    //   857: dload #7
    //   859: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   862: aload_1
    //   863: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   866: ldc 'z_pos'
    //   868: dload #9
    //   870: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   873: aload_1
    //   874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   877: ldc 'x_power'
    //   879: aload_1
    //   880: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   883: getfield f_82479_ : D
    //   886: ldc2_w 3.0
    //   889: dmul
    //   890: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   893: aload_1
    //   894: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   897: ldc 'y_power'
    //   899: aload_1
    //   900: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   903: getfield f_82480_ : D
    //   906: ldc2_w 3.0
    //   909: dmul
    //   910: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   913: aload_1
    //   914: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   917: ldc 'z_power'
    //   919: aload_1
    //   920: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   923: getfield f_82481_ : D
    //   926: ldc2_w 3.0
    //   929: dmul
    //   930: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   933: aload_1
    //   934: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   937: ldc 'cnt1'
    //   939: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   942: dconst_1
    //   943: dcmpl
    //   944: ifne -> 1476
    //   947: aload_1
    //   948: instanceof net/minecraft/world/entity/LivingEntity
    //   951: ifeq -> 969
    //   954: aload_1
    //   955: checkcast net/minecraft/world/entity/LivingEntity
    //   958: astore #31
    //   960: aload #31
    //   962: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   965: iconst_1
    //   966: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   969: bipush #40
    //   971: aload_1
    //   972: instanceof net/minecraft/world/entity/LivingEntity
    //   975: ifeq -> 1009
    //   978: aload_1
    //   979: checkcast net/minecraft/world/entity/LivingEntity
    //   982: astore #31
    //   984: aload #31
    //   986: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   989: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   992: ifeq -> 1009
    //   995: aload #31
    //   997: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1000: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1003: invokevirtual m_19564_ : ()I
    //   1006: goto -> 1010
    //   1009: iconst_0
    //   1010: iconst_4
    //   1011: imul
    //   1012: iadd
    //   1013: i2d
    //   1014: dstore #27
    //   1016: aload_0
    //   1017: instanceof net/minecraft/server/level/ServerLevel
    //   1020: ifeq -> 1369
    //   1023: aload_0
    //   1024: checkcast net/minecraft/server/level/ServerLevel
    //   1027: astore #31
    //   1029: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.KAICHI : Lnet/minecraftforge/registries/RegistryObject;
    //   1032: invokevirtual get : ()Ljava/lang/Object;
    //   1035: checkcast net/minecraft/world/entity/EntityType
    //   1038: aload #31
    //   1040: aconst_null
    //   1041: aconst_null
    //   1042: dload #5
    //   1044: dload #7
    //   1046: dload #9
    //   1048: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1051: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1054: iconst_0
    //   1055: iconst_0
    //   1056: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1059: astore #32
    //   1061: aload #32
    //   1063: ifnull -> 1369
    //   1066: aload #32
    //   1068: aload_0
    //   1069: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1074: invokeinterface m_188501_ : ()F
    //   1079: ldc_w 360.0
    //   1082: fmul
    //   1083: invokevirtual m_146922_ : (F)V
    //   1086: aload_1
    //   1087: aload #32
    //   1089: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1092: aload #32
    //   1094: astore #33
    //   1096: aload #33
    //   1098: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1101: invokevirtual m_5776_ : ()Z
    //   1104: ifne -> 1199
    //   1107: aload #33
    //   1109: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1112: ifnull -> 1199
    //   1115: aload #33
    //   1117: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1120: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1123: new net/minecraft/commands/CommandSourceStack
    //   1126: dup
    //   1127: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1130: aload #33
    //   1132: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1135: aload #33
    //   1137: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1140: aload #33
    //   1142: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1145: instanceof net/minecraft/server/level/ServerLevel
    //   1148: ifeq -> 1162
    //   1151: aload #33
    //   1153: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1156: checkcast net/minecraft/server/level/ServerLevel
    //   1159: goto -> 1163
    //   1162: aconst_null
    //   1163: iconst_4
    //   1164: aload #33
    //   1166: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1169: invokeinterface getString : ()Ljava/lang/String;
    //   1174: aload #33
    //   1176: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1179: aload #33
    //   1181: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1184: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1187: aload #33
    //   1189: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1192: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1195: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1198: pop
    //   1199: aload #32
    //   1201: astore #33
    //   1203: aload #33
    //   1205: aload_1
    //   1206: invokevirtual m_146908_ : ()F
    //   1209: invokevirtual m_146922_ : (F)V
    //   1212: aload #33
    //   1214: aload_1
    //   1215: invokevirtual m_146909_ : ()F
    //   1218: invokevirtual m_146926_ : (F)V
    //   1221: aload #33
    //   1223: aload #33
    //   1225: invokevirtual m_146908_ : ()F
    //   1228: invokevirtual m_5618_ : (F)V
    //   1231: aload #33
    //   1233: aload #33
    //   1235: invokevirtual m_146908_ : ()F
    //   1238: invokevirtual m_5616_ : (F)V
    //   1241: aload #33
    //   1243: aload #33
    //   1245: invokevirtual m_146908_ : ()F
    //   1248: putfield f_19859_ : F
    //   1251: aload #33
    //   1253: aload #33
    //   1255: invokevirtual m_146909_ : ()F
    //   1258: putfield f_19860_ : F
    //   1261: aload #33
    //   1263: instanceof net/minecraft/world/entity/LivingEntity
    //   1266: ifeq -> 1296
    //   1269: aload #33
    //   1271: checkcast net/minecraft/world/entity/LivingEntity
    //   1274: astore #34
    //   1276: aload #34
    //   1278: aload #34
    //   1280: invokevirtual m_146908_ : ()F
    //   1283: putfield f_20884_ : F
    //   1286: aload #34
    //   1288: aload #34
    //   1290: invokevirtual m_146908_ : ()F
    //   1293: putfield f_20886_ : F
    //   1296: aload #32
    //   1298: instanceof net/minecraft/world/entity/LivingEntity
    //   1301: ifeq -> 1338
    //   1304: aload #32
    //   1306: checkcast net/minecraft/world/entity/LivingEntity
    //   1309: astore #33
    //   1311: aload #33
    //   1313: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1316: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1319: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1322: ifeq -> 1338
    //   1325: aload #33
    //   1327: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1330: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1333: dload #27
    //   1335: invokevirtual m_22100_ : (D)V
    //   1338: aload #32
    //   1340: instanceof net/minecraft/world/entity/LivingEntity
    //   1343: ifeq -> 1361
    //   1346: aload #32
    //   1348: checkcast net/minecraft/world/entity/LivingEntity
    //   1351: astore #33
    //   1353: aload #33
    //   1355: dload #27
    //   1357: d2f
    //   1358: invokevirtual m_21153_ : (F)V
    //   1361: aload #31
    //   1363: aload #32
    //   1365: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1368: pop
    //   1369: aload_0
    //   1370: instanceof net/minecraft/world/level/Level
    //   1373: ifeq -> 1476
    //   1376: aload_0
    //   1377: checkcast net/minecraft/world/level/Level
    //   1380: astore #31
    //   1382: aload #31
    //   1384: invokevirtual m_5776_ : ()Z
    //   1387: ifne -> 1436
    //   1390: aload #31
    //   1392: aconst_null
    //   1393: dload #5
    //   1395: dload #7
    //   1397: dload #9
    //   1399: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1402: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1405: new net/minecraft/resources/ResourceLocation
    //   1408: dup
    //   1409: ldc_w 'entity.player.attack.sweep'
    //   1412: invokespecial <init> : (Ljava/lang/String;)V
    //   1415: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1420: checkcast net/minecraft/sounds/SoundEvent
    //   1423: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1426: fconst_1
    //   1427: ldc_w 1.2
    //   1430: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1433: goto -> 1476
    //   1436: aload #31
    //   1438: dload #5
    //   1440: dload #7
    //   1442: dload #9
    //   1444: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1447: new net/minecraft/resources/ResourceLocation
    //   1450: dup
    //   1451: ldc_w 'entity.player.attack.sweep'
    //   1454: invokespecial <init> : (Ljava/lang/String;)V
    //   1457: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1462: checkcast net/minecraft/sounds/SoundEvent
    //   1465: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1468: fconst_1
    //   1469: ldc_w 1.2
    //   1472: iconst_0
    //   1473: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1476: aload_1
    //   1477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1480: ldc 'cnt1'
    //   1482: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1485: ldc2_w 10.0
    //   1488: dcmpl
    //   1489: ifle -> 1524
    //   1492: aload_1
    //   1493: instanceof net/minecraft/world/entity/LivingEntity
    //   1496: ifeq -> 1514
    //   1499: aload_1
    //   1500: checkcast net/minecraft/world/entity/LivingEntity
    //   1503: astore #31
    //   1505: aload #31
    //   1507: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1510: iconst_1
    //   1511: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1514: aload_1
    //   1515: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1518: ldc 'skill'
    //   1520: dconst_0
    //   1521: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1524: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 4
    //   #32	-> 5
    //   #33	-> 7
    //   #34	-> 9
    //   #35	-> 12
    //   #36	-> 15
    //   #37	-> 18
    //   #38	-> 21
    //   #39	-> 24
    //   #40	-> 27
    //   #41	-> 30
    //   #42	-> 33
    //   #43	-> 36
    //   #44	-> 39
    //   #45	-> 42
    //   #46	-> 45
    //   #47	-> 48
    //   #48	-> 51
    //   #49	-> 71
    //   #50	-> 95
    //   #51	-> 116
    //   #52	-> 140
    //   #53	-> 175
    //   #54	-> 208
    //   #55	-> 228
    //   #56	-> 233
    //   #57	-> 261
    //   #58	-> 285
    //   #59	-> 307
    //   #60	-> 315
    //   #61	-> 340
    //   #62	-> 396
    //   #59	-> 424
    //   #64	-> 427
    //   #65	-> 440
    //   #66	-> 450
    //   #67	-> 478
    //   #68	-> 514
    //   #69	-> 542
    //   #70	-> 570
    //   #71	-> 580
    //   #72	-> 592
    //   #73	-> 627
    //   #74	-> 662
    //   #75	-> 695
    //   #76	-> 730
    //   #79	-> 740
    //   #80	-> 756
    //   #83	-> 766
    //   #84	-> 778
    //   #86	-> 802
    //   #87	-> 818
    //   #89	-> 840
    //   #90	-> 851
    //   #91	-> 862
    //   #92	-> 873
    //   #93	-> 893
    //   #94	-> 913
    //   #95	-> 933
    //   #96	-> 947
    //   #97	-> 960
    //   #98	-> 969
    //   #99	-> 1016
    //   #100	-> 1029
    //   #101	-> 1061
    //   #102	-> 1066
    //   #103	-> 1086
    //   #105	-> 1092
    //   #106	-> 1096
    //   #107	-> 1115
    //   #108	-> 1166
    //   #107	-> 1195
    //   #112	-> 1199
    //   #113	-> 1203
    //   #114	-> 1212
    //   #115	-> 1221
    //   #116	-> 1231
    //   #117	-> 1241
    //   #118	-> 1251
    //   #119	-> 1261
    //   #120	-> 1276
    //   #121	-> 1286
    //   #124	-> 1296
    //   #125	-> 1325
    //   #126	-> 1338
    //   #127	-> 1353
    //   #128	-> 1361
    //   #131	-> 1369
    //   #132	-> 1382
    //   #133	-> 1390
    //   #135	-> 1436
    //   #139	-> 1476
    //   #140	-> 1492
    //   #141	-> 1505
    //   #142	-> 1514
    //   #144	-> 1524
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   84	32	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   129	46	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   188	40	31	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
    //   246	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   274	33	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   328	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   353	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   378	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   409	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   555	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   605	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   640	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   675	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   708	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   960	9	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   984	25	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1096	103	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1276	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1203	93	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1311	27	33	_livingEntity67	Lnet/minecraft/world/entity/LivingEntity;
    //   1353	8	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1061	308	32	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1029	340	31	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1382	94	31	_level	Lnet/minecraft/world/level/Level;
    //   1505	9	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1525	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1525	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1518	2	logic_a	Z
    //   9	1516	3	logic_b	Z
    //   12	1513	4	strong	Z
    //   15	1510	5	x_pos	D
    //   18	1507	7	y_pos	D
    //   21	1504	9	z_pos	D
    //   24	1501	11	yaw	D
    //   27	1498	13	picth	D
    //   30	1495	15	num1	D
    //   33	1492	17	range	D
    //   36	1489	19	num2	D
    //   39	1486	21	num3	D
    //   42	1483	23	CNT6	D
    //   45	1480	25	range_2	D
    //   48	1477	27	HP	D
    //   51	1474	29	pitch	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillKaichiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */