package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class GraveyardDomainActiveProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: aconst_null
    //   10: astore #4
    //   12: aconst_null
    //   13: astore #5
    //   15: dconst_0
    //   16: dstore #6
    //   18: dconst_0
    //   19: dstore #8
    //   21: dconst_0
    //   22: dstore #10
    //   24: dconst_0
    //   25: dstore #12
    //   27: dconst_0
    //   28: dstore #14
    //   30: dconst_0
    //   31: dstore #16
    //   33: dconst_0
    //   34: dstore #18
    //   36: dconst_0
    //   37: dstore #20
    //   39: dconst_0
    //   40: dstore #22
    //   42: aload_0
    //   43: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   46: getfield DomainExpansionRadius : D
    //   49: ldc2_w 2.0
    //   52: dmul
    //   53: dstore #10
    //   55: aload_1
    //   56: instanceof net/minecraft/world/entity/LivingEntity
    //   59: ifeq -> 106
    //   62: aload_1
    //   63: checkcast net/minecraft/world/entity/LivingEntity
    //   66: astore #24
    //   68: aload #24
    //   70: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   73: invokevirtual get : ()Ljava/lang/Object;
    //   76: checkcast net/minecraft/world/effect/MobEffect
    //   79: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   82: ifeq -> 106
    //   85: aload #24
    //   87: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   90: invokevirtual get : ()Ljava/lang/Object;
    //   93: checkcast net/minecraft/world/effect/MobEffect
    //   96: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   99: invokevirtual m_19557_ : ()I
    //   102: i2d
    //   103: goto -> 107
    //   106: dconst_0
    //   107: dstore #16
    //   109: aload_1
    //   110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   113: ldc 'skill'
    //   115: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   118: dstore #6
    //   120: aload_1
    //   121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   124: ldc 'COOLDOWN_TICKS'
    //   126: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   129: dstore #12
    //   131: aload_1
    //   132: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   135: ldc 'x_pos_doma'
    //   137: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   140: dstore #14
    //   142: aload_1
    //   143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   146: ldc 'y_pos_doma'
    //   148: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   151: dstore #20
    //   153: aload_1
    //   154: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   157: ldc 'z_pos_doma'
    //   159: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   162: dstore #18
    //   164: aload_0
    //   165: instanceof net/minecraft/server/level/ServerLevel
    //   168: ifeq -> 212
    //   171: aload_0
    //   172: checkcast net/minecraft/server/level/ServerLevel
    //   175: astore #24
    //   177: aload #24
    //   179: getstatic net/minecraft/core/particles/ParticleTypes.f_123783_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   182: dload #14
    //   184: dload #20
    //   186: dconst_0
    //   187: dadd
    //   188: dload #18
    //   190: bipush #20
    //   192: dload #10
    //   194: ldc2_w 0.175
    //   197: dmul
    //   198: dconst_1
    //   199: dload #10
    //   201: ldc2_w 0.175
    //   204: dmul
    //   205: ldc2_w 0.05
    //   208: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   211: pop
    //   212: aload_0
    //   213: instanceof net/minecraft/server/level/ServerLevel
    //   216: ifeq -> 261
    //   219: aload_0
    //   220: checkcast net/minecraft/server/level/ServerLevel
    //   223: astore #24
    //   225: aload #24
    //   227: getstatic net/minecraft/core/particles/ParticleTypes.f_123746_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   230: dload #14
    //   232: dload #20
    //   234: dconst_0
    //   235: dadd
    //   236: dload #18
    //   238: iconst_1
    //   239: dload #10
    //   241: ldc2_w 0.175
    //   244: dmul
    //   245: ldc2_w 0.1
    //   248: dload #10
    //   250: ldc2_w 0.175
    //   253: dmul
    //   254: ldc2_w 0.05
    //   257: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   260: pop
    //   261: aload_1
    //   262: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   265: ldc 'Failed'
    //   267: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   270: ifne -> 2334
    //   273: aload_1
    //   274: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   277: ldc 'skill'
    //   279: ldc2_w 2505.0
    //   282: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   285: aload_1
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: ldc 'COOLDOWN_TICKS'
    //   291: ldc2_w 50.0
    //   294: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   297: dload #16
    //   299: ldc2_w 100.0
    //   302: drem
    //   303: dconst_1
    //   304: dcmpl
    //   305: ifne -> 318
    //   308: aload_1
    //   309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   312: ldc 'StartDomainAttack'
    //   314: iconst_1
    //   315: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   318: aload_1
    //   319: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   322: ldc 'StartDomainAttack'
    //   324: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   327: ifeq -> 2334
    //   330: aload_1
    //   331: instanceof net/minecraft/world/entity/LivingEntity
    //   334: ifeq -> 360
    //   337: aload_1
    //   338: checkcast net/minecraft/world/entity/LivingEntity
    //   341: astore #24
    //   343: aload #24
    //   345: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   348: invokevirtual get : ()Ljava/lang/Object;
    //   351: checkcast net/minecraft/world/effect/MobEffect
    //   354: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   357: ifne -> 2334
    //   360: iconst_0
    //   361: istore_2
    //   362: aconst_null
    //   363: astore #4
    //   365: aload_1
    //   366: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   369: ldc 'NameRanged'
    //   371: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   374: dconst_0
    //   375: dcmpl
    //   376: ifeq -> 647
    //   379: new net/minecraft/world/phys/Vec3
    //   382: dup
    //   383: aload_1
    //   384: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   387: ldc 'x_pos_doma'
    //   389: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   392: aload_1
    //   393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   396: ldc 'y_pos_doma'
    //   398: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   401: aload_1
    //   402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   405: ldc 'z_pos_doma'
    //   407: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   410: invokespecial <init> : (DDD)V
    //   413: astore #25
    //   415: aload_0
    //   416: ldc net/minecraft/world/entity/Entity
    //   418: new net/minecraft/world/phys/AABB
    //   421: dup
    //   422: aload #25
    //   424: aload #25
    //   426: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   429: dload #10
    //   431: ldc2_w 2.0
    //   434: ddiv
    //   435: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   438: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   443: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   448: astore #26
    //   450: aload #26
    //   452: invokeinterface iterator : ()Ljava/util/Iterator;
    //   457: astore #27
    //   459: aload #27
    //   461: invokeinterface hasNext : ()Z
    //   466: ifeq -> 647
    //   469: aload #27
    //   471: invokeinterface next : ()Ljava/lang/Object;
    //   476: checkcast net/minecraft/world/entity/Entity
    //   479: astore #28
    //   481: aload #28
    //   483: instanceof net/mcreator/jujutsucraft/entity/CoffinEntity
    //   486: ifeq -> 644
    //   489: aload #28
    //   491: invokevirtual m_6084_ : ()Z
    //   494: ifeq -> 644
    //   497: aload_1
    //   498: aload #28
    //   500: if_acmpeq -> 644
    //   503: aload_1
    //   504: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   507: ldc 'NameRanged'
    //   509: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   512: aload #28
    //   514: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   517: ldc 'NameRanged_ranged'
    //   519: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   522: dcmpl
    //   523: ifne -> 644
    //   526: aload #28
    //   528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   531: ldc 'death_count1'
    //   533: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   536: dconst_0
    //   537: dcmpl
    //   538: ifne -> 644
    //   541: aload #28
    //   543: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   546: ldc 'death_count2'
    //   548: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   551: dconst_0
    //   552: dcmpl
    //   553: ifne -> 644
    //   556: iconst_1
    //   557: istore_2
    //   558: aload #28
    //   560: invokevirtual m_20185_ : ()D
    //   563: dstore #14
    //   565: aload #28
    //   567: invokevirtual m_20186_ : ()D
    //   570: dstore #20
    //   572: aload #28
    //   574: invokevirtual m_20189_ : ()D
    //   577: dstore #18
    //   579: aload #28
    //   581: astore #4
    //   583: aload_0
    //   584: aload #28
    //   586: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   589: ldc 'TARGET'
    //   591: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   594: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   597: astore #5
    //   599: aload #5
    //   601: instanceof net/minecraft/world/entity/LivingEntity
    //   604: ifeq -> 647
    //   607: aload #5
    //   609: instanceof net/minecraft/world/entity/LivingEntity
    //   612: ifeq -> 641
    //   615: aload #5
    //   617: checkcast net/minecraft/world/entity/LivingEntity
    //   620: astore #29
    //   622: aload #29
    //   624: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   627: invokevirtual get : ()Ljava/lang/Object;
    //   630: checkcast net/minecraft/world/effect/MobEffect
    //   633: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   636: ifeq -> 641
    //   639: iconst_1
    //   640: istore_3
    //   641: goto -> 647
    //   644: goto -> 459
    //   647: iload_2
    //   648: ifeq -> 1280
    //   651: aload_1
    //   652: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade05Entity
    //   655: ifeq -> 664
    //   658: aload_1
    //   659: ldc 'right_arm_up'
    //   661: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   664: aload #4
    //   666: instanceof net/minecraft/world/entity/LivingEntity
    //   669: ifeq -> 1224
    //   672: iload_3
    //   673: ifne -> 1224
    //   676: ldc2_w 75.0
    //   679: aload_1
    //   680: instanceof net/minecraft/world/entity/LivingEntity
    //   683: ifeq -> 717
    //   686: aload_1
    //   687: checkcast net/minecraft/world/entity/LivingEntity
    //   690: astore #25
    //   692: aload #25
    //   694: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   697: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   700: ifeq -> 717
    //   703: aload #25
    //   705: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   708: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   711: invokevirtual m_19564_ : ()I
    //   714: goto -> 718
    //   717: iconst_0
    //   718: i2d
    //   719: ldc2_w 7.5
    //   722: dmul
    //   723: dadd
    //   724: dstore #8
    //   726: aload_0
    //   727: instanceof net/minecraft/server/level/ServerLevel
    //   730: ifeq -> 922
    //   733: aload_0
    //   734: checkcast net/minecraft/server/level/ServerLevel
    //   737: astore #25
    //   739: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.GRAVESTONE_3 : Lnet/minecraftforge/registries/RegistryObject;
    //   742: invokevirtual get : ()Ljava/lang/Object;
    //   745: checkcast net/minecraft/world/entity/EntityType
    //   748: aload #25
    //   750: aconst_null
    //   751: aconst_null
    //   752: dload #14
    //   754: dload #20
    //   756: dload #18
    //   758: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   761: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   764: iconst_0
    //   765: iconst_0
    //   766: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   769: astore #26
    //   771: aload #26
    //   773: ifnull -> 922
    //   776: aload #26
    //   778: aload_0
    //   779: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   784: invokeinterface m_188501_ : ()F
    //   789: ldc_w 360.0
    //   792: fmul
    //   793: invokevirtual m_146922_ : (F)V
    //   796: aload_1
    //   797: aload #26
    //   799: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   802: aload #26
    //   804: instanceof net/minecraft/world/entity/LivingEntity
    //   807: ifeq -> 844
    //   810: aload #26
    //   812: checkcast net/minecraft/world/entity/LivingEntity
    //   815: astore #27
    //   817: aload #27
    //   819: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   822: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   825: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   828: ifeq -> 844
    //   831: aload #27
    //   833: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   836: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   839: dload #8
    //   841: invokevirtual m_22100_ : (D)V
    //   844: aload #26
    //   846: instanceof net/minecraft/world/entity/LivingEntity
    //   849: ifeq -> 867
    //   852: aload #26
    //   854: checkcast net/minecraft/world/entity/LivingEntity
    //   857: astore #27
    //   859: aload #27
    //   861: dload #8
    //   863: d2f
    //   864: invokevirtual m_21153_ : (F)V
    //   867: aload #26
    //   869: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   872: ldc_w 'cnt2'
    //   875: ldc2_w 20.0
    //   878: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   881: aload #26
    //   883: new net/minecraft/world/phys/Vec3
    //   886: dup
    //   887: dconst_0
    //   888: ldc2_w -1.0
    //   891: dconst_0
    //   892: invokespecial <init> : (DDD)V
    //   895: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   898: aload #4
    //   900: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   903: ldc_w 'CONNECT_UUID'
    //   906: aload #26
    //   908: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   911: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   914: aload #25
    //   916: aload #26
    //   918: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   921: pop
    //   922: iconst_0
    //   923: istore #25
    //   925: iload #25
    //   927: bipush #8
    //   929: if_icmpge -> 1224
    //   932: aload_0
    //   933: aload #4
    //   935: invokevirtual m_20185_ : ()D
    //   938: aload #4
    //   940: invokevirtual m_20186_ : ()D
    //   943: aload #4
    //   945: invokevirtual m_20189_ : ()D
    //   948: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   951: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   956: invokevirtual m_60815_ : ()Z
    //   959: ifne -> 1041
    //   962: aload #4
    //   964: astore #26
    //   966: aload #26
    //   968: aload #4
    //   970: invokevirtual m_20185_ : ()D
    //   973: aload #4
    //   975: invokevirtual m_20186_ : ()D
    //   978: dconst_1
    //   979: dsub
    //   980: aload #4
    //   982: invokevirtual m_20189_ : ()D
    //   985: invokevirtual m_6021_ : (DDD)V
    //   988: aload #26
    //   990: instanceof net/minecraft/server/level/ServerPlayer
    //   993: ifeq -> 1038
    //   996: aload #26
    //   998: checkcast net/minecraft/server/level/ServerPlayer
    //   1001: astore #27
    //   1003: aload #27
    //   1005: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1008: aload #4
    //   1010: invokevirtual m_20185_ : ()D
    //   1013: aload #4
    //   1015: invokevirtual m_20186_ : ()D
    //   1018: dconst_1
    //   1019: dsub
    //   1020: aload #4
    //   1022: invokevirtual m_20189_ : ()D
    //   1025: aload #26
    //   1027: invokevirtual m_146908_ : ()F
    //   1030: aload #26
    //   1032: invokevirtual m_146909_ : ()F
    //   1035: invokevirtual m_9774_ : (DDDFF)V
    //   1038: goto -> 1218
    //   1041: aload #4
    //   1043: astore #26
    //   1045: aload #26
    //   1047: aload #4
    //   1049: invokevirtual m_20185_ : ()D
    //   1052: aload #4
    //   1054: invokevirtual m_20186_ : ()D
    //   1057: aload #4
    //   1059: invokevirtual m_20206_ : ()F
    //   1062: f2d
    //   1063: dsub
    //   1064: aload #4
    //   1066: invokevirtual m_20189_ : ()D
    //   1069: invokevirtual m_6021_ : (DDD)V
    //   1072: aload #26
    //   1074: instanceof net/minecraft/server/level/ServerPlayer
    //   1077: ifeq -> 1127
    //   1080: aload #26
    //   1082: checkcast net/minecraft/server/level/ServerPlayer
    //   1085: astore #27
    //   1087: aload #27
    //   1089: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1092: aload #4
    //   1094: invokevirtual m_20185_ : ()D
    //   1097: aload #4
    //   1099: invokevirtual m_20186_ : ()D
    //   1102: aload #4
    //   1104: invokevirtual m_20206_ : ()F
    //   1107: f2d
    //   1108: dsub
    //   1109: aload #4
    //   1111: invokevirtual m_20189_ : ()D
    //   1114: aload #26
    //   1116: invokevirtual m_146908_ : ()F
    //   1119: aload #26
    //   1121: invokevirtual m_146909_ : ()F
    //   1124: invokevirtual m_9774_ : (DDDFF)V
    //   1127: aload #5
    //   1129: instanceof net/minecraft/world/entity/LivingEntity
    //   1132: ifeq -> 1224
    //   1135: aload #5
    //   1137: astore #26
    //   1139: aload #26
    //   1141: aload #4
    //   1143: invokevirtual m_20185_ : ()D
    //   1146: aload #4
    //   1148: invokevirtual m_20186_ : ()D
    //   1151: ldc2_w 0.25
    //   1154: dadd
    //   1155: aload #4
    //   1157: invokevirtual m_20189_ : ()D
    //   1160: invokevirtual m_6021_ : (DDD)V
    //   1163: aload #26
    //   1165: instanceof net/minecraft/server/level/ServerPlayer
    //   1168: ifeq -> 1215
    //   1171: aload #26
    //   1173: checkcast net/minecraft/server/level/ServerPlayer
    //   1176: astore #27
    //   1178: aload #27
    //   1180: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1183: aload #4
    //   1185: invokevirtual m_20185_ : ()D
    //   1188: aload #4
    //   1190: invokevirtual m_20186_ : ()D
    //   1193: ldc2_w 0.25
    //   1196: dadd
    //   1197: aload #4
    //   1199: invokevirtual m_20189_ : ()D
    //   1202: aload #26
    //   1204: invokevirtual m_146908_ : ()F
    //   1207: aload #26
    //   1209: invokevirtual m_146909_ : ()F
    //   1212: invokevirtual m_9774_ : (DDDFF)V
    //   1215: goto -> 1224
    //   1218: iinc #25, 1
    //   1221: goto -> 925
    //   1224: aload_1
    //   1225: instanceof net/minecraft/world/entity/player/Player
    //   1228: ifne -> 2324
    //   1231: aload_1
    //   1232: instanceof net/minecraft/world/entity/LivingEntity
    //   1235: ifeq -> 1277
    //   1238: aload_1
    //   1239: checkcast net/minecraft/world/entity/LivingEntity
    //   1242: astore #25
    //   1244: aload #25
    //   1246: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1249: invokevirtual m_5776_ : ()Z
    //   1252: ifne -> 1277
    //   1255: aload #25
    //   1257: new net/minecraft/world/effect/MobEffectInstance
    //   1260: dup
    //   1261: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1264: bipush #60
    //   1266: bipush #6
    //   1268: iconst_0
    //   1269: iconst_0
    //   1270: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1273: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1276: pop
    //   1277: goto -> 2324
    //   1280: aconst_null
    //   1281: astore #4
    //   1283: dconst_0
    //   1284: dstore #22
    //   1286: new net/minecraft/world/phys/Vec3
    //   1289: dup
    //   1290: aload_1
    //   1291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1294: ldc 'x_pos_doma'
    //   1296: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1299: aload_1
    //   1300: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1303: ldc 'y_pos_doma'
    //   1305: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1308: aload_1
    //   1309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1312: ldc 'z_pos_doma'
    //   1314: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1317: invokespecial <init> : (DDD)V
    //   1320: astore #25
    //   1322: aload_0
    //   1323: ldc net/minecraft/world/entity/Entity
    //   1325: new net/minecraft/world/phys/AABB
    //   1328: dup
    //   1329: aload #25
    //   1331: aload #25
    //   1333: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1336: dload #10
    //   1338: ldc2_w 2.0
    //   1341: ddiv
    //   1342: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1345: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1350: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1355: astore #26
    //   1357: aload #26
    //   1359: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1364: astore #27
    //   1366: aload #27
    //   1368: invokeinterface hasNext : ()Z
    //   1373: ifeq -> 1604
    //   1376: aload #27
    //   1378: invokeinterface next : ()Ljava/lang/Object;
    //   1383: checkcast net/minecraft/world/entity/Entity
    //   1386: astore #28
    //   1388: aload_1
    //   1389: aload #28
    //   1391: if_acmpeq -> 1601
    //   1394: aload #28
    //   1396: instanceof net/minecraft/world/entity/LivingEntity
    //   1399: ifeq -> 1601
    //   1402: aload #28
    //   1404: invokevirtual m_6084_ : ()Z
    //   1407: ifeq -> 1601
    //   1410: aload #28
    //   1412: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1415: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1418: new net/minecraft/resources/ResourceLocation
    //   1421: dup
    //   1422: ldc_w 'forge:ranged_ammo'
    //   1425: invokespecial <init> : (Ljava/lang/String;)V
    //   1428: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1431: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1434: ifne -> 1601
    //   1437: aload #28
    //   1439: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1442: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1445: new net/minecraft/resources/ResourceLocation
    //   1448: dup
    //   1449: ldc_w 'forge:not_living'
    //   1452: invokespecial <init> : (Ljava/lang/String;)V
    //   1455: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1458: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1461: ifne -> 1601
    //   1464: aload_0
    //   1465: aload_1
    //   1466: aload #28
    //   1468: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1471: ifeq -> 1601
    //   1474: aload_0
    //   1475: aload_1
    //   1476: aload #28
    //   1478: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1481: ifeq -> 1601
    //   1484: aload #28
    //   1486: instanceof net/minecraft/world/entity/LivingEntity
    //   1489: ifeq -> 1524
    //   1492: aload #28
    //   1494: checkcast net/minecraft/world/entity/LivingEntity
    //   1497: astore #29
    //   1499: aload #29
    //   1501: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1504: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1507: ifeq -> 1524
    //   1510: aload #29
    //   1512: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1515: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1518: invokevirtual m_19564_ : ()I
    //   1521: goto -> 1525
    //   1524: iconst_0
    //   1525: i2d
    //   1526: dload #22
    //   1528: dcmpl
    //   1529: iflt -> 1557
    //   1532: aload #28
    //   1534: astore #4
    //   1536: aload #28
    //   1538: invokevirtual m_20185_ : ()D
    //   1541: dstore #14
    //   1543: aload #28
    //   1545: invokevirtual m_20186_ : ()D
    //   1548: dstore #20
    //   1550: aload #28
    //   1552: invokevirtual m_20189_ : ()D
    //   1555: dstore #18
    //   1557: aload #28
    //   1559: instanceof net/minecraft/world/entity/LivingEntity
    //   1562: ifeq -> 1598
    //   1565: aload #28
    //   1567: checkcast net/minecraft/world/entity/LivingEntity
    //   1570: astore #29
    //   1572: aload #29
    //   1574: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1577: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1580: ifeq -> 1598
    //   1583: aload #29
    //   1585: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1588: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1591: invokevirtual m_19564_ : ()I
    //   1594: i2d
    //   1595: goto -> 1599
    //   1598: dconst_0
    //   1599: dstore #22
    //   1601: goto -> 1366
    //   1604: aload #4
    //   1606: instanceof net/minecraft/world/entity/LivingEntity
    //   1609: ifeq -> 2324
    //   1612: aload #4
    //   1614: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1617: ldc_w 'attack'
    //   1620: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1623: ifeq -> 1637
    //   1626: aload #4
    //   1628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1631: ldc 'skill'
    //   1633: dconst_0
    //   1634: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1637: aload #4
    //   1639: astore #25
    //   1641: aload #25
    //   1643: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1646: invokevirtual m_5776_ : ()Z
    //   1649: ifne -> 1744
    //   1652: aload #25
    //   1654: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1657: ifnull -> 1744
    //   1660: aload #25
    //   1662: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1665: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1668: new net/minecraft/commands/CommandSourceStack
    //   1671: dup
    //   1672: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1675: aload #25
    //   1677: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1680: aload #25
    //   1682: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1685: aload #25
    //   1687: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1690: instanceof net/minecraft/server/level/ServerLevel
    //   1693: ifeq -> 1707
    //   1696: aload #25
    //   1698: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1701: checkcast net/minecraft/server/level/ServerLevel
    //   1704: goto -> 1708
    //   1707: aconst_null
    //   1708: iconst_4
    //   1709: aload #25
    //   1711: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1714: invokeinterface getString : ()Ljava/lang/String;
    //   1719: aload #25
    //   1721: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1724: aload #25
    //   1726: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1729: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1732: aload #25
    //   1734: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1737: ldc_w 'title @s title {"text":"\uE110"}'
    //   1740: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1743: pop
    //   1744: bipush #40
    //   1746: aload_1
    //   1747: instanceof net/minecraft/world/entity/LivingEntity
    //   1750: ifeq -> 1784
    //   1753: aload_1
    //   1754: checkcast net/minecraft/world/entity/LivingEntity
    //   1757: astore #25
    //   1759: aload #25
    //   1761: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1764: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1767: ifeq -> 1784
    //   1770: aload #25
    //   1772: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1775: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1778: invokevirtual m_19564_ : ()I
    //   1781: goto -> 1785
    //   1784: iconst_0
    //   1785: iconst_4
    //   1786: imul
    //   1787: iadd
    //   1788: i2d
    //   1789: dstore #8
    //   1791: aload_0
    //   1792: instanceof net/minecraft/server/level/ServerLevel
    //   1795: ifeq -> 2050
    //   1798: aload_0
    //   1799: checkcast net/minecraft/server/level/ServerLevel
    //   1802: astore #25
    //   1804: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.COFFIN : Lnet/minecraftforge/registries/RegistryObject;
    //   1807: invokevirtual get : ()Ljava/lang/Object;
    //   1810: checkcast net/minecraft/world/entity/EntityType
    //   1813: aload #25
    //   1815: aconst_null
    //   1816: aconst_null
    //   1817: dload #14
    //   1819: dload #20
    //   1821: dload #18
    //   1823: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1826: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1829: iconst_0
    //   1830: iconst_0
    //   1831: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1834: astore #26
    //   1836: aload #26
    //   1838: ifnull -> 2050
    //   1841: aload #26
    //   1843: aload_0
    //   1844: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1849: invokeinterface m_188501_ : ()F
    //   1854: ldc_w 360.0
    //   1857: fmul
    //   1858: invokevirtual m_146922_ : (F)V
    //   1861: aload_1
    //   1862: aload #26
    //   1864: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1867: aload #26
    //   1869: astore #27
    //   1871: aload #27
    //   1873: aload #4
    //   1875: invokevirtual m_146908_ : ()F
    //   1878: invokevirtual m_146922_ : (F)V
    //   1881: aload #27
    //   1883: fconst_0
    //   1884: invokevirtual m_146926_ : (F)V
    //   1887: aload #27
    //   1889: aload #27
    //   1891: invokevirtual m_146908_ : ()F
    //   1894: invokevirtual m_5618_ : (F)V
    //   1897: aload #27
    //   1899: aload #27
    //   1901: invokevirtual m_146908_ : ()F
    //   1904: invokevirtual m_5616_ : (F)V
    //   1907: aload #27
    //   1909: aload #27
    //   1911: invokevirtual m_146908_ : ()F
    //   1914: putfield f_19859_ : F
    //   1917: aload #27
    //   1919: aload #27
    //   1921: invokevirtual m_146909_ : ()F
    //   1924: putfield f_19860_ : F
    //   1927: aload #27
    //   1929: instanceof net/minecraft/world/entity/LivingEntity
    //   1932: ifeq -> 1962
    //   1935: aload #27
    //   1937: checkcast net/minecraft/world/entity/LivingEntity
    //   1940: astore #28
    //   1942: aload #28
    //   1944: aload #28
    //   1946: invokevirtual m_146908_ : ()F
    //   1949: putfield f_20884_ : F
    //   1952: aload #28
    //   1954: aload #28
    //   1956: invokevirtual m_146908_ : ()F
    //   1959: putfield f_20886_ : F
    //   1962: aload #26
    //   1964: instanceof net/minecraft/world/entity/LivingEntity
    //   1967: ifeq -> 2004
    //   1970: aload #26
    //   1972: checkcast net/minecraft/world/entity/LivingEntity
    //   1975: astore #27
    //   1977: aload #27
    //   1979: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1982: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1985: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1988: ifeq -> 2004
    //   1991: aload #27
    //   1993: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1996: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1999: dload #8
    //   2001: invokevirtual m_22100_ : (D)V
    //   2004: aload #26
    //   2006: instanceof net/minecraft/world/entity/LivingEntity
    //   2009: ifeq -> 2027
    //   2012: aload #26
    //   2014: checkcast net/minecraft/world/entity/LivingEntity
    //   2017: astore #27
    //   2019: aload #27
    //   2021: dload #8
    //   2023: d2f
    //   2024: invokevirtual m_21153_ : (F)V
    //   2027: aload #26
    //   2029: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2032: ldc 'TARGET'
    //   2034: aload #4
    //   2036: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   2039: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2042: aload #25
    //   2044: aload #26
    //   2046: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2049: pop
    //   2050: iconst_0
    //   2051: istore #25
    //   2053: iload #25
    //   2055: iconst_2
    //   2056: if_icmpge -> 2271
    //   2059: aload_0
    //   2060: instanceof net/minecraft/world/level/Level
    //   2063: ifeq -> 2162
    //   2066: aload_0
    //   2067: checkcast net/minecraft/world/level/Level
    //   2070: astore #26
    //   2072: aload #26
    //   2074: invokevirtual m_5776_ : ()Z
    //   2077: ifne -> 2124
    //   2080: aload #26
    //   2082: aconst_null
    //   2083: dload #14
    //   2085: dload #20
    //   2087: dload #18
    //   2089: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2092: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2095: new net/minecraft/resources/ResourceLocation
    //   2098: dup
    //   2099: ldc_w 'block.wooden_door.close'
    //   2102: invokespecial <init> : (Ljava/lang/String;)V
    //   2105: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2110: checkcast net/minecraft/sounds/SoundEvent
    //   2113: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2116: fconst_2
    //   2117: fconst_1
    //   2118: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2121: goto -> 2162
    //   2124: aload #26
    //   2126: dload #14
    //   2128: dload #20
    //   2130: dload #18
    //   2132: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2135: new net/minecraft/resources/ResourceLocation
    //   2138: dup
    //   2139: ldc_w 'block.wooden_door.close'
    //   2142: invokespecial <init> : (Ljava/lang/String;)V
    //   2145: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2150: checkcast net/minecraft/sounds/SoundEvent
    //   2153: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2156: fconst_2
    //   2157: fconst_1
    //   2158: iconst_0
    //   2159: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2162: aload_0
    //   2163: instanceof net/minecraft/world/level/Level
    //   2166: ifeq -> 2265
    //   2169: aload_0
    //   2170: checkcast net/minecraft/world/level/Level
    //   2173: astore #26
    //   2175: aload #26
    //   2177: invokevirtual m_5776_ : ()Z
    //   2180: ifne -> 2227
    //   2183: aload #26
    //   2185: aconst_null
    //   2186: dload #14
    //   2188: dload #20
    //   2190: dload #18
    //   2192: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2195: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2198: new net/minecraft/resources/ResourceLocation
    //   2201: dup
    //   2202: ldc_w 'block.iron_door.close'
    //   2205: invokespecial <init> : (Ljava/lang/String;)V
    //   2208: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2213: checkcast net/minecraft/sounds/SoundEvent
    //   2216: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2219: fconst_1
    //   2220: fconst_1
    //   2221: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2224: goto -> 2265
    //   2227: aload #26
    //   2229: dload #14
    //   2231: dload #20
    //   2233: dload #18
    //   2235: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2238: new net/minecraft/resources/ResourceLocation
    //   2241: dup
    //   2242: ldc_w 'block.iron_door.close'
    //   2245: invokespecial <init> : (Ljava/lang/String;)V
    //   2248: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2253: checkcast net/minecraft/sounds/SoundEvent
    //   2256: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2259: fconst_1
    //   2260: fconst_1
    //   2261: iconst_0
    //   2262: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2265: iinc #25, 1
    //   2268: goto -> 2053
    //   2271: aload_1
    //   2272: instanceof net/minecraft/world/entity/player/Player
    //   2275: ifne -> 2324
    //   2278: aload_1
    //   2279: instanceof net/minecraft/world/entity/LivingEntity
    //   2282: ifeq -> 2324
    //   2285: aload_1
    //   2286: checkcast net/minecraft/world/entity/LivingEntity
    //   2289: astore #25
    //   2291: aload #25
    //   2293: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2296: invokevirtual m_5776_ : ()Z
    //   2299: ifne -> 2324
    //   2302: aload #25
    //   2304: new net/minecraft/world/effect/MobEffectInstance
    //   2307: dup
    //   2308: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   2311: bipush #40
    //   2313: bipush #6
    //   2315: iconst_0
    //   2316: iconst_0
    //   2317: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2320: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2323: pop
    //   2324: aload_1
    //   2325: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2328: ldc 'StartDomainAttack'
    //   2330: iconst_0
    //   2331: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2334: aload_1
    //   2335: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2338: ldc 'skill'
    //   2340: dload #6
    //   2342: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2345: aload_1
    //   2346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2349: ldc 'COOLDOWN_TICKS'
    //   2351: dload #12
    //   2353: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2356: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #37	-> 0
    //   #38	-> 4
    //   #39	-> 5
    //   #40	-> 7
    //   #41	-> 9
    //   #42	-> 12
    //   #43	-> 15
    //   #44	-> 18
    //   #45	-> 21
    //   #46	-> 24
    //   #47	-> 27
    //   #48	-> 30
    //   #49	-> 33
    //   #50	-> 36
    //   #51	-> 39
    //   #52	-> 42
    //   #53	-> 55
    //   #54	-> 109
    //   #55	-> 120
    //   #56	-> 131
    //   #57	-> 142
    //   #58	-> 153
    //   #59	-> 164
    //   #60	-> 177
    //   #61	-> 212
    //   #62	-> 225
    //   #63	-> 261
    //   #64	-> 273
    //   #65	-> 285
    //   #66	-> 297
    //   #67	-> 308
    //   #69	-> 318
    //   #70	-> 360
    //   #71	-> 362
    //   #72	-> 365
    //   #74	-> 379
    //   #75	-> 415
    //   #76	-> 450
    //   #77	-> 481
    //   #78	-> 497
    //   #79	-> 503
    //   #80	-> 543
    //   #81	-> 556
    //   #82	-> 558
    //   #83	-> 565
    //   #84	-> 572
    //   #85	-> 579
    //   #86	-> 583
    //   #87	-> 599
    //   #88	-> 607
    //   #89	-> 639
    //   #96	-> 644
    //   #99	-> 647
    //   #100	-> 651
    //   #101	-> 658
    //   #103	-> 664
    //   #104	-> 676
    //   #105	-> 726
    //   #106	-> 739
    //   #107	-> 771
    //   #108	-> 776
    //   #109	-> 796
    //   #110	-> 802
    //   #111	-> 831
    //   #112	-> 844
    //   #113	-> 859
    //   #114	-> 867
    //   #115	-> 881
    //   #116	-> 898
    //   #117	-> 914
    //   #120	-> 922
    //   #121	-> 932
    //   #123	-> 962
    //   #124	-> 966
    //   #125	-> 988
    //   #126	-> 1003
    //   #127	-> 1038
    //   #130	-> 1041
    //   #131	-> 1045
    //   #132	-> 1072
    //   #133	-> 1087
    //   #135	-> 1127
    //   #137	-> 1135
    //   #138	-> 1139
    //   #139	-> 1163
    //   #140	-> 1178
    //   #141	-> 1215
    //   #120	-> 1218
    //   #147	-> 1224
    //   #148	-> 1231
    //   #149	-> 1255
    //   #152	-> 1280
    //   #153	-> 1283
    //   #155	-> 1286
    //   #156	-> 1322
    //   #157	-> 1357
    //   #158	-> 1388
    //   #159	-> 1394
    //   #160	-> 1410
    //   #161	-> 1439
    //   #162	-> 1464
    //   #163	-> 1484
    //   #164	-> 1532
    //   #165	-> 1536
    //   #166	-> 1543
    //   #167	-> 1550
    //   #169	-> 1557
    //   #174	-> 1601
    //   #176	-> 1604
    //   #177	-> 1612
    //   #178	-> 1626
    //   #181	-> 1637
    //   #182	-> 1641
    //   #183	-> 1660
    //   #184	-> 1711
    //   #183	-> 1740
    //   #187	-> 1744
    //   #188	-> 1791
    //   #189	-> 1804
    //   #190	-> 1836
    //   #191	-> 1841
    //   #192	-> 1861
    //   #194	-> 1867
    //   #195	-> 1871
    //   #196	-> 1881
    //   #197	-> 1887
    //   #198	-> 1897
    //   #199	-> 1907
    //   #200	-> 1917
    //   #201	-> 1927
    //   #202	-> 1942
    //   #203	-> 1952
    //   #206	-> 1962
    //   #207	-> 1991
    //   #208	-> 2004
    //   #209	-> 2019
    //   #210	-> 2027
    //   #211	-> 2042
    //   #214	-> 2050
    //   #215	-> 2059
    //   #216	-> 2072
    //   #217	-> 2080
    //   #219	-> 2124
    //   #222	-> 2162
    //   #223	-> 2175
    //   #224	-> 2183
    //   #226	-> 2227
    //   #214	-> 2265
    //   #230	-> 2271
    //   #231	-> 2278
    //   #232	-> 2302
    //   #236	-> 2324
    //   #239	-> 2334
    //   #240	-> 2345
    //   #241	-> 2356
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   68	38	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   177	35	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   225	36	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   343	17	24	_livEnt13	Lnet/minecraft/world/entity/LivingEntity;
    //   622	19	29	_livEnt31	Lnet/minecraft/world/entity/LivingEntity;
    //   481	163	28	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   415	232	25	_center	Lnet/minecraft/world/phys/Vec3;
    //   450	197	26	_entfound	Ljava/util/List;
    //   692	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   817	27	27	_livingEntity38	Lnet/minecraft/world/entity/LivingEntity;
    //   859	8	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   771	151	26	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   739	183	25	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1003	35	27	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   966	72	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   1087	40	27	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1045	82	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   1178	37	27	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1139	76	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   925	299	25	index0	I
    //   1244	33	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1499	25	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1572	26	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1388	213	28	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1322	282	25	_center	Lnet/minecraft/world/phys/Vec3;
    //   1357	247	26	_entfound	Ljava/util/List;
    //   1641	103	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   1759	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1942	20	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1871	91	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   1977	27	27	_livingEntity93	Lnet/minecraft/world/entity/LivingEntity;
    //   2019	8	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1836	214	26	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1804	246	25	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2072	90	26	_level	Lnet/minecraft/world/level/Level;
    //   2175	90	26	_level	Lnet/minecraft/world/level/Level;
    //   2053	218	25	index1	I
    //   2291	33	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2357	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2357	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2350	2	GRAVESTONE	Z
    //   9	2348	3	failed	Z
    //   12	2345	4	entity_a	Lnet/minecraft/world/entity/Entity;
    //   15	2342	5	entity_b	Lnet/minecraft/world/entity/Entity;
    //   18	2339	6	old_skill	D
    //   21	2336	8	HP	D
    //   24	2333	10	range	D
    //   27	2330	12	old_cooldown	D
    //   30	2327	14	x_pos	D
    //   33	2324	16	tick	D
    //   36	2321	18	z_pos	D
    //   39	2318	20	y_pos	D
    //   42	2315	22	MAX_ST	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   450	197	26	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   1357	247	26	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GraveyardDomainActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */