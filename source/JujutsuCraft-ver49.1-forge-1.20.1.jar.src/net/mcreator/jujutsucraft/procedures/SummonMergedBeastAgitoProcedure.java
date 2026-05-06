package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonMergedBeastAgitoProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: dconst_0
    //   19: dstore #16
    //   21: aload #7
    //   23: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   26: ldc 'cnt1'
    //   28: aload #7
    //   30: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   33: ldc 'cnt1'
    //   35: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   38: dconst_1
    //   39: dadd
    //   40: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   43: aload #7
    //   45: invokevirtual m_146908_ : ()F
    //   48: f2d
    //   49: dstore #16
    //   51: aload #7
    //   53: invokevirtual m_146909_ : ()F
    //   56: f2d
    //   57: dstore #8
    //   59: aload #7
    //   61: instanceof net/minecraft/world/entity/player/Player
    //   64: ifne -> 115
    //   67: aload #7
    //   69: instanceof net/minecraft/world/entity/LivingEntity
    //   72: ifeq -> 115
    //   75: aload #7
    //   77: checkcast net/minecraft/world/entity/LivingEntity
    //   80: astore #18
    //   82: aload #18
    //   84: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   87: invokevirtual m_5776_ : ()Z
    //   90: ifne -> 115
    //   93: aload #18
    //   95: new net/minecraft/world/effect/MobEffectInstance
    //   98: dup
    //   99: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   102: bipush #10
    //   104: bipush #9
    //   106: iconst_0
    //   107: iconst_0
    //   108: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   111: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   114: pop
    //   115: aload #7
    //   117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   120: ldc 'cnt1'
    //   122: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   125: dconst_1
    //   126: dcmpl
    //   127: ifne -> 428
    //   130: aload_0
    //   131: dload_1
    //   132: dload_3
    //   133: dload #5
    //   135: aload #7
    //   137: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   140: aload #7
    //   142: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   145: ldc 'x_pos'
    //   147: dload_1
    //   148: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   151: aload #7
    //   153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   156: ldc 'y_pos'
    //   158: dload_3
    //   159: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   162: aload #7
    //   164: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   167: ldc 'z_pos'
    //   169: dload #5
    //   171: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   174: aload #7
    //   176: astore #18
    //   178: aload #18
    //   180: dload #16
    //   182: d2f
    //   183: invokevirtual m_146922_ : (F)V
    //   186: aload #18
    //   188: fconst_0
    //   189: invokevirtual m_146926_ : (F)V
    //   192: aload #18
    //   194: aload #18
    //   196: invokevirtual m_146908_ : ()F
    //   199: invokevirtual m_5618_ : (F)V
    //   202: aload #18
    //   204: aload #18
    //   206: invokevirtual m_146908_ : ()F
    //   209: invokevirtual m_5616_ : (F)V
    //   212: aload #18
    //   214: aload #18
    //   216: invokevirtual m_146908_ : ()F
    //   219: putfield f_19859_ : F
    //   222: aload #18
    //   224: aload #18
    //   226: invokevirtual m_146909_ : ()F
    //   229: putfield f_19860_ : F
    //   232: aload #18
    //   234: instanceof net/minecraft/world/entity/LivingEntity
    //   237: ifeq -> 267
    //   240: aload #18
    //   242: checkcast net/minecraft/world/entity/LivingEntity
    //   245: astore #19
    //   247: aload #19
    //   249: aload #19
    //   251: invokevirtual m_146908_ : ()F
    //   254: putfield f_20884_ : F
    //   257: aload #19
    //   259: aload #19
    //   261: invokevirtual m_146908_ : ()F
    //   264: putfield f_20886_ : F
    //   267: aload #7
    //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   272: ldc 'x_power'
    //   274: aload #7
    //   276: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   279: getfield f_82479_ : D
    //   282: ldc2_w 0.5
    //   285: dmul
    //   286: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   289: aload #7
    //   291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   294: ldc 'y_power'
    //   296: aload #7
    //   298: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   301: getfield f_82480_ : D
    //   304: ldc2_w 0.5
    //   307: dmul
    //   308: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   311: aload #7
    //   313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   316: ldc 'z_power'
    //   318: aload #7
    //   320: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   323: getfield f_82481_ : D
    //   326: ldc2_w 0.5
    //   329: dmul
    //   330: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   333: aload #7
    //   335: astore #18
    //   337: aload #18
    //   339: dload #16
    //   341: d2f
    //   342: invokevirtual m_146922_ : (F)V
    //   345: aload #18
    //   347: dload #8
    //   349: d2f
    //   350: invokevirtual m_146926_ : (F)V
    //   353: aload #18
    //   355: aload #18
    //   357: invokevirtual m_146908_ : ()F
    //   360: invokevirtual m_5618_ : (F)V
    //   363: aload #18
    //   365: aload #18
    //   367: invokevirtual m_146908_ : ()F
    //   370: invokevirtual m_5616_ : (F)V
    //   373: aload #18
    //   375: aload #18
    //   377: invokevirtual m_146908_ : ()F
    //   380: putfield f_19859_ : F
    //   383: aload #18
    //   385: aload #18
    //   387: invokevirtual m_146909_ : ()F
    //   390: putfield f_19860_ : F
    //   393: aload #18
    //   395: instanceof net/minecraft/world/entity/LivingEntity
    //   398: ifeq -> 428
    //   401: aload #18
    //   403: checkcast net/minecraft/world/entity/LivingEntity
    //   406: astore #19
    //   408: aload #19
    //   410: aload #19
    //   412: invokevirtual m_146908_ : ()F
    //   415: putfield f_20884_ : F
    //   418: aload #19
    //   420: aload #19
    //   422: invokevirtual m_146908_ : ()F
    //   425: putfield f_20886_ : F
    //   428: aload #7
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'x_pos'
    //   435: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   438: dstore #10
    //   440: aload #7
    //   442: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   445: ldc 'y_pos'
    //   447: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   450: dstore #12
    //   452: aload #7
    //   454: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   457: ldc 'z_pos'
    //   459: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   462: dstore #14
    //   464: aload #7
    //   466: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   469: ldc 'cnt1'
    //   471: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   474: ldc2_w 10.0
    //   477: dcmpg
    //   478: ifge -> 754
    //   481: aload_0
    //   482: instanceof net/minecraft/server/level/ServerLevel
    //   485: ifeq -> 519
    //   488: aload_0
    //   489: checkcast net/minecraft/server/level/ServerLevel
    //   492: astore #18
    //   494: aload #18
    //   496: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   499: dload #10
    //   501: dload #12
    //   503: dload #14
    //   505: bipush #40
    //   507: ldc2_w 0.5
    //   510: dconst_0
    //   511: ldc2_w 0.5
    //   514: dconst_0
    //   515: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   518: pop
    //   519: aload_0
    //   520: aload #7
    //   522: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   525: ldc 'x_pos'
    //   527: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   530: aload #7
    //   532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   535: ldc 'x_power'
    //   537: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   540: dadd
    //   541: aload #7
    //   543: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   546: ldc 'y_pos'
    //   548: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   551: aload #7
    //   553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   556: ldc 'y_power'
    //   558: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   561: dadd
    //   562: aload #7
    //   564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   567: ldc 'z_pos'
    //   569: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   572: aload #7
    //   574: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   577: ldc 'z_power'
    //   579: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   582: dadd
    //   583: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   586: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   591: invokevirtual m_60815_ : ()Z
    //   594: ifne -> 690
    //   597: aload #7
    //   599: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   602: ldc 'x_pos'
    //   604: aload #7
    //   606: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   609: ldc 'x_pos'
    //   611: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   614: aload #7
    //   616: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   619: ldc 'x_power'
    //   621: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   624: dadd
    //   625: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   628: aload #7
    //   630: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   633: ldc 'y_pos'
    //   635: aload #7
    //   637: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   640: ldc 'y_pos'
    //   642: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   645: aload #7
    //   647: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   650: ldc 'y_power'
    //   652: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   655: dadd
    //   656: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   659: aload #7
    //   661: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   664: ldc 'z_pos'
    //   666: aload #7
    //   668: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   671: ldc 'z_pos'
    //   673: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   676: aload #7
    //   678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   681: ldc 'z_power'
    //   683: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   686: dadd
    //   687: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   690: aload #7
    //   692: instanceof net/minecraft/world/entity/LivingEntity
    //   695: ifeq -> 745
    //   698: aload #7
    //   700: checkcast net/minecraft/world/entity/LivingEntity
    //   703: astore #18
    //   705: aload #18
    //   707: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   710: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   713: invokevirtual get : ()Ljava/lang/Object;
    //   716: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   719: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   722: ifeq -> 745
    //   725: aload #18
    //   727: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   730: invokevirtual get : ()Ljava/lang/Object;
    //   733: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   736: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   739: ldc2_w 20.0
    //   742: invokevirtual m_22100_ : (D)V
    //   745: aload_0
    //   746: aload #7
    //   748: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   751: goto -> 1625
    //   754: aload #7
    //   756: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   759: ldc 'cnt1'
    //   761: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   764: ldc2_w 15.0
    //   767: dcmpg
    //   768: ifge -> 814
    //   771: aload_0
    //   772: instanceof net/minecraft/server/level/ServerLevel
    //   775: ifeq -> 811
    //   778: aload_0
    //   779: checkcast net/minecraft/server/level/ServerLevel
    //   782: astore #18
    //   784: aload #18
    //   786: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   789: dload #10
    //   791: dload #12
    //   793: dload #14
    //   795: bipush #40
    //   797: ldc2_w 0.5
    //   800: ldc2_w 0.5
    //   803: ldc2_w 0.5
    //   806: dconst_0
    //   807: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   810: pop
    //   811: goto -> 1625
    //   814: aload_0
    //   815: instanceof net/minecraft/server/level/ServerLevel
    //   818: ifeq -> 856
    //   821: aload_0
    //   822: checkcast net/minecraft/server/level/ServerLevel
    //   825: astore #18
    //   827: aload #18
    //   829: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   832: dload #10
    //   834: dload #12
    //   836: dload #14
    //   838: bipush #40
    //   840: ldc2_w 0.5
    //   843: ldc2_w 0.5
    //   846: ldc2_w 0.5
    //   849: ldc2_w 0.25
    //   852: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   855: pop
    //   856: aload #7
    //   858: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   861: ldc 'friend_num'
    //   863: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   866: dconst_0
    //   867: dcmpl
    //   868: ifne -> 884
    //   871: aload #7
    //   873: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   876: ldc 'friend_num'
    //   878: invokestatic random : ()D
    //   881: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   884: aload_0
    //   885: instanceof net/minecraft/server/level/ServerLevel
    //   888: ifeq -> 1531
    //   891: aload_0
    //   892: checkcast net/minecraft/server/level/ServerLevel
    //   895: astore #18
    //   897: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.MERGED_BEAST_AGITO : Lnet/minecraftforge/registries/RegistryObject;
    //   900: invokevirtual get : ()Ljava/lang/Object;
    //   903: checkcast net/minecraft/world/entity/EntityType
    //   906: aload #18
    //   908: aconst_null
    //   909: aconst_null
    //   910: dload #10
    //   912: dload #12
    //   914: dload #14
    //   916: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   919: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   922: iconst_0
    //   923: iconst_0
    //   924: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   927: astore #19
    //   929: aload #19
    //   931: ifnull -> 1531
    //   934: aload #19
    //   936: aload_0
    //   937: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   942: invokeinterface m_188501_ : ()F
    //   947: ldc 360.0
    //   949: fmul
    //   950: invokevirtual m_146922_ : (F)V
    //   953: aload #19
    //   955: astore #20
    //   957: aload #20
    //   959: aload #7
    //   961: invokevirtual m_146908_ : ()F
    //   964: invokevirtual m_146922_ : (F)V
    //   967: aload #20
    //   969: aload #7
    //   971: invokevirtual m_146909_ : ()F
    //   974: invokevirtual m_146926_ : (F)V
    //   977: aload #20
    //   979: aload #20
    //   981: invokevirtual m_146908_ : ()F
    //   984: invokevirtual m_5618_ : (F)V
    //   987: aload #20
    //   989: aload #20
    //   991: invokevirtual m_146908_ : ()F
    //   994: invokevirtual m_5616_ : (F)V
    //   997: aload #20
    //   999: aload #20
    //   1001: invokevirtual m_146908_ : ()F
    //   1004: putfield f_19859_ : F
    //   1007: aload #20
    //   1009: aload #20
    //   1011: invokevirtual m_146909_ : ()F
    //   1014: putfield f_19860_ : F
    //   1017: aload #20
    //   1019: instanceof net/minecraft/world/entity/LivingEntity
    //   1022: ifeq -> 1052
    //   1025: aload #20
    //   1027: checkcast net/minecraft/world/entity/LivingEntity
    //   1030: astore #21
    //   1032: aload #21
    //   1034: aload #21
    //   1036: invokevirtual m_146908_ : ()F
    //   1039: putfield f_20884_ : F
    //   1042: aload #21
    //   1044: aload #21
    //   1046: invokevirtual m_146908_ : ()F
    //   1049: putfield f_20886_ : F
    //   1052: aload #19
    //   1054: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1057: ldc 'OWNER_UUID'
    //   1059: aload #7
    //   1061: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1064: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1067: aload #19
    //   1069: instanceof net/minecraft/world/entity/LivingEntity
    //   1072: ifeq -> 1245
    //   1075: aload #19
    //   1077: checkcast net/minecraft/world/entity/LivingEntity
    //   1080: astore #20
    //   1082: aload #20
    //   1084: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1087: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1090: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1093: ifeq -> 1245
    //   1096: aload #20
    //   1098: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1101: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1104: aload #19
    //   1106: instanceof net/minecraft/world/entity/LivingEntity
    //   1109: ifeq -> 1147
    //   1112: aload #19
    //   1114: checkcast net/minecraft/world/entity/LivingEntity
    //   1117: astore #21
    //   1119: aload #21
    //   1121: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1124: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1127: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1130: ifeq -> 1147
    //   1133: aload #21
    //   1135: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1138: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1141: invokevirtual m_22115_ : ()D
    //   1144: goto -> 1148
    //   1147: dconst_0
    //   1148: aload #7
    //   1150: instanceof net/minecraft/world/entity/LivingEntity
    //   1153: ifeq -> 1191
    //   1156: aload #7
    //   1158: checkcast net/minecraft/world/entity/LivingEntity
    //   1161: astore #22
    //   1163: aload #22
    //   1165: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1168: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1171: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1174: ifeq -> 1191
    //   1177: aload #22
    //   1179: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1182: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1185: invokevirtual m_22115_ : ()D
    //   1188: goto -> 1192
    //   1191: dconst_0
    //   1192: aload #7
    //   1194: instanceof net/minecraft/world/entity/LivingEntity
    //   1197: ifeq -> 1232
    //   1200: aload #7
    //   1202: checkcast net/minecraft/world/entity/LivingEntity
    //   1205: astore #23
    //   1207: aload #23
    //   1209: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1212: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1215: ifeq -> 1232
    //   1218: aload #23
    //   1220: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1223: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1226: invokevirtual m_19564_ : ()I
    //   1229: goto -> 1233
    //   1232: iconst_0
    //   1233: iconst_3
    //   1234: imul
    //   1235: i2d
    //   1236: dadd
    //   1237: ldc2_w 0.375
    //   1240: dmul
    //   1241: dadd
    //   1242: invokevirtual m_22100_ : (D)V
    //   1245: aload #19
    //   1247: instanceof net/minecraft/world/entity/LivingEntity
    //   1250: ifeq -> 1337
    //   1253: aload #19
    //   1255: checkcast net/minecraft/world/entity/LivingEntity
    //   1258: astore #20
    //   1260: aload #20
    //   1262: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1265: invokevirtual m_5776_ : ()Z
    //   1268: ifne -> 1337
    //   1271: aload #20
    //   1273: new net/minecraft/world/effect/MobEffectInstance
    //   1276: dup
    //   1277: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1280: ldc_w 2147483647
    //   1283: aload #7
    //   1285: instanceof net/minecraft/world/entity/LivingEntity
    //   1288: ifeq -> 1323
    //   1291: aload #7
    //   1293: checkcast net/minecraft/world/entity/LivingEntity
    //   1296: astore #21
    //   1298: aload #21
    //   1300: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1303: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1306: ifeq -> 1323
    //   1309: aload #21
    //   1311: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1314: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1317: invokevirtual m_19564_ : ()I
    //   1320: goto -> 1324
    //   1323: iconst_0
    //   1324: iconst_3
    //   1325: invokestatic max : (II)I
    //   1328: iconst_0
    //   1329: iconst_0
    //   1330: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1333: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1336: pop
    //   1337: aload #19
    //   1339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1342: ldc 'friend_num'
    //   1344: aload #7
    //   1346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1349: ldc 'friend_num'
    //   1351: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1354: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1357: aload #19
    //   1359: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1362: ldc_w 'friend_num2'
    //   1365: aload #7
    //   1367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1370: ldc 'friend_num'
    //   1372: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1375: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1378: aload #19
    //   1380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1383: ldc_w 'friend_num_worker'
    //   1386: aload #7
    //   1388: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1391: ldc 'friend_num'
    //   1393: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1396: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1399: aload #19
    //   1401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1404: ldc_w 'Ambush'
    //   1407: iconst_1
    //   1408: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1411: aload #19
    //   1413: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1416: ldc_w 'Player'
    //   1419: aload #7
    //   1421: instanceof net/minecraft/world/entity/player/Player
    //   1424: ifne -> 1441
    //   1427: aload #7
    //   1429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1432: ldc_w 'Player'
    //   1435: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1438: ifeq -> 1445
    //   1441: iconst_1
    //   1442: goto -> 1446
    //   1445: iconst_0
    //   1446: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1449: aload #19
    //   1451: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1454: ldc_w 'JujutsuSorcerer'
    //   1457: aload #7
    //   1459: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1462: ldc_w 'JujutsuSorcerer'
    //   1465: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1468: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1471: aload #19
    //   1473: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1476: ldc_w 'CurseUser'
    //   1479: aload #7
    //   1481: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1484: ldc_w 'CurseUser'
    //   1487: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1490: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1493: aload #7
    //   1495: instanceof net/minecraft/world/entity/player/Player
    //   1498: ifeq -> 1523
    //   1501: aload #19
    //   1503: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1506: ldc_w 'BaseCursePower'
    //   1509: aload #7
    //   1511: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1514: ldc_w 'cnt10'
    //   1517: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1520: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1523: aload #18
    //   1525: aload #19
    //   1527: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1530: pop
    //   1531: aload #7
    //   1533: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1536: ldc_w 'TenShadowsTechnique4'
    //   1539: ldc2_w -1.0
    //   1542: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1545: aload #7
    //   1547: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1550: ldc_w 'TenShadowsTechnique13'
    //   1553: ldc2_w -1.0
    //   1556: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1559: aload #7
    //   1561: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   1564: ifeq -> 1579
    //   1567: aload #7
    //   1569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1572: ldc_w 'flag_agito'
    //   1575: iconst_0
    //   1576: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1579: iconst_1
    //   1580: istore #18
    //   1582: aload #7
    //   1584: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1587: aconst_null
    //   1588: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1591: iload #18
    //   1593: aload #7
    //   1595: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1600: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1603: aload_0
    //   1604: dload_1
    //   1605: dload_3
    //   1606: dload #5
    //   1608: aload #7
    //   1610: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1613: aload #7
    //   1615: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1618: ldc_w 'skill'
    //   1621: dconst_0
    //   1622: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1625: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #22	-> 0
    //   #23	-> 5
    //   #24	-> 6
    //   #25	-> 9
    //   #26	-> 12
    //   #27	-> 15
    //   #28	-> 18
    //   #29	-> 21
    //   #30	-> 43
    //   #31	-> 51
    //   #32	-> 59
    //   #33	-> 67
    //   #34	-> 93
    //   #36	-> 115
    //   #37	-> 130
    //   #38	-> 140
    //   #39	-> 151
    //   #40	-> 162
    //   #42	-> 174
    //   #43	-> 178
    //   #44	-> 186
    //   #45	-> 192
    //   #46	-> 202
    //   #47	-> 212
    //   #48	-> 222
    //   #49	-> 232
    //   #50	-> 247
    //   #51	-> 257
    //   #54	-> 267
    //   #55	-> 289
    //   #56	-> 311
    //   #58	-> 333
    //   #59	-> 337
    //   #60	-> 345
    //   #61	-> 353
    //   #62	-> 363
    //   #63	-> 373
    //   #64	-> 383
    //   #65	-> 393
    //   #66	-> 408
    //   #67	-> 418
    //   #71	-> 428
    //   #72	-> 440
    //   #73	-> 452
    //   #74	-> 464
    //   #75	-> 481
    //   #76	-> 494
    //   #77	-> 519
    //   #78	-> 564
    //   #77	-> 583
    //   #78	-> 591
    //   #79	-> 597
    //   #80	-> 628
    //   #81	-> 659
    //   #83	-> 690
    //   #84	-> 725
    //   #85	-> 745
    //   #86	-> 754
    //   #87	-> 771
    //   #88	-> 784
    //   #90	-> 814
    //   #91	-> 827
    //   #92	-> 856
    //   #93	-> 871
    //   #95	-> 884
    //   #96	-> 897
    //   #97	-> 929
    //   #98	-> 934
    //   #100	-> 953
    //   #101	-> 957
    //   #102	-> 967
    //   #103	-> 977
    //   #104	-> 987
    //   #105	-> 997
    //   #106	-> 1007
    //   #107	-> 1017
    //   #108	-> 1032
    //   #109	-> 1042
    //   #112	-> 1052
    //   #113	-> 1067
    //   #114	-> 1096
    //   #115	-> 1104
    //   #116	-> 1148
    //   #117	-> 1192
    //   #114	-> 1242
    //   #118	-> 1245
    //   #119	-> 1271
    //   #120	-> 1283
    //   #119	-> 1333
    //   #121	-> 1337
    //   #122	-> 1357
    //   #123	-> 1378
    //   #124	-> 1399
    //   #125	-> 1411
    //   #126	-> 1449
    //   #127	-> 1471
    //   #128	-> 1493
    //   #129	-> 1501
    //   #131	-> 1523
    //   #134	-> 1531
    //   #135	-> 1545
    //   #136	-> 1559
    //   #137	-> 1567
    //   #140	-> 1579
    //   #141	-> 1582
    //   #146	-> 1603
    //   #147	-> 1613
    //   #149	-> 1625
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   82	33	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   247	20	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   178	89	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   408	20	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   337	91	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   494	25	18	_level	Lnet/minecraft/server/level/ServerLevel;
    //   705	40	18	_livingEntity39	Lnet/minecraft/world/entity/LivingEntity;
    //   784	27	18	_level	Lnet/minecraft/server/level/ServerLevel;
    //   827	29	18	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1032	20	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   957	95	20	_ent	Lnet/minecraft/world/entity/Entity;
    //   1119	28	21	_livingEntity53	Lnet/minecraft/world/entity/LivingEntity;
    //   1163	28	22	_livingEntity54	Lnet/minecraft/world/entity/LivingEntity;
    //   1207	25	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1082	163	20	_livingEntity57	Lnet/minecraft/world/entity/LivingEntity;
    //   1298	25	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1260	77	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   929	602	19	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   897	634	18	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1582	21	18	_setval	Z
    //   0	1626	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1626	1	x	D
    //   0	1626	3	y	D
    //   0	1626	5	z	D
    //   0	1626	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1617	8	picth	D
    //   12	1614	10	x_pos	D
    //   15	1611	12	y_pos	D
    //   18	1608	14	z_pos	D
    //   21	1605	16	yaw	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonMergedBeastAgitoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */