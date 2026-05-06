package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonMaxElephantProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: dconst_0
    //   13: dstore #10
    //   15: dconst_0
    //   16: dstore #12
    //   18: dconst_0
    //   19: dstore #14
    //   21: dconst_0
    //   22: dstore #16
    //   24: dconst_0
    //   25: dstore #18
    //   27: dconst_0
    //   28: dstore #20
    //   30: aload #7
    //   32: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   35: ldc 'cnt1'
    //   37: aload #7
    //   39: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   42: ldc 'cnt1'
    //   44: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   47: dconst_1
    //   48: dadd
    //   49: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   52: aload #7
    //   54: instanceof net/minecraft/world/entity/player/Player
    //   57: ifne -> 108
    //   60: aload #7
    //   62: instanceof net/minecraft/world/entity/LivingEntity
    //   65: ifeq -> 108
    //   68: aload #7
    //   70: checkcast net/minecraft/world/entity/LivingEntity
    //   73: astore #22
    //   75: aload #22
    //   77: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   80: invokevirtual m_5776_ : ()Z
    //   83: ifne -> 108
    //   86: aload #22
    //   88: new net/minecraft/world/effect/MobEffectInstance
    //   91: dup
    //   92: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   95: bipush #10
    //   97: bipush #9
    //   99: iconst_0
    //   100: iconst_0
    //   101: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   104: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   107: pop
    //   108: aload #7
    //   110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   113: ldc 'cnt1'
    //   115: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   118: dconst_1
    //   119: dcmpl
    //   120: ifne -> 460
    //   123: aload #7
    //   125: invokevirtual m_146908_ : ()F
    //   128: f2d
    //   129: dstore #16
    //   131: aload #7
    //   133: invokevirtual m_146909_ : ()F
    //   136: f2d
    //   137: dstore #18
    //   139: aload #7
    //   141: instanceof net/mcreator/jujutsucraft/entity/FushiguroMegumiEntity
    //   144: ifeq -> 160
    //   147: aload #7
    //   149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   152: ldc 'cnt4'
    //   154: ldc2_w 2.0
    //   157: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   160: aload_0
    //   161: dload_1
    //   162: dload_3
    //   163: dload #5
    //   165: aload #7
    //   167: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   170: aload #7
    //   172: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   175: ldc 'x_pos'
    //   177: dload_1
    //   178: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   181: aload #7
    //   183: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   186: ldc 'y_pos'
    //   188: dload_3
    //   189: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   192: aload #7
    //   194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   197: ldc 'z_pos'
    //   199: dload #5
    //   201: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   204: aload #7
    //   206: astore #22
    //   208: aload #22
    //   210: aload #7
    //   212: invokevirtual m_146908_ : ()F
    //   215: invokevirtual m_146922_ : (F)V
    //   218: aload #22
    //   220: fconst_0
    //   221: invokevirtual m_146926_ : (F)V
    //   224: aload #22
    //   226: aload #22
    //   228: invokevirtual m_146908_ : ()F
    //   231: invokevirtual m_5618_ : (F)V
    //   234: aload #22
    //   236: aload #22
    //   238: invokevirtual m_146908_ : ()F
    //   241: invokevirtual m_5616_ : (F)V
    //   244: aload #22
    //   246: aload #22
    //   248: invokevirtual m_146908_ : ()F
    //   251: putfield f_19859_ : F
    //   254: aload #22
    //   256: aload #22
    //   258: invokevirtual m_146909_ : ()F
    //   261: putfield f_19860_ : F
    //   264: aload #22
    //   266: instanceof net/minecraft/world/entity/LivingEntity
    //   269: ifeq -> 299
    //   272: aload #22
    //   274: checkcast net/minecraft/world/entity/LivingEntity
    //   277: astore #23
    //   279: aload #23
    //   281: aload #23
    //   283: invokevirtual m_146908_ : ()F
    //   286: putfield f_20884_ : F
    //   289: aload #23
    //   291: aload #23
    //   293: invokevirtual m_146908_ : ()F
    //   296: putfield f_20886_ : F
    //   299: aload #7
    //   301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   304: ldc 'x_power'
    //   306: aload #7
    //   308: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   311: getfield f_82479_ : D
    //   314: ldc2_w 0.5
    //   317: dmul
    //   318: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   321: aload #7
    //   323: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   326: ldc 'y_power'
    //   328: aload #7
    //   330: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   333: getfield f_82480_ : D
    //   336: ldc2_w 0.5
    //   339: dmul
    //   340: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   343: aload #7
    //   345: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   348: ldc 'z_power'
    //   350: aload #7
    //   352: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   355: getfield f_82481_ : D
    //   358: ldc2_w 0.5
    //   361: dmul
    //   362: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   365: aload #7
    //   367: astore #22
    //   369: aload #22
    //   371: dload #16
    //   373: d2f
    //   374: invokevirtual m_146922_ : (F)V
    //   377: aload #22
    //   379: dload #18
    //   381: d2f
    //   382: invokevirtual m_146926_ : (F)V
    //   385: aload #22
    //   387: aload #22
    //   389: invokevirtual m_146908_ : ()F
    //   392: invokevirtual m_5618_ : (F)V
    //   395: aload #22
    //   397: aload #22
    //   399: invokevirtual m_146908_ : ()F
    //   402: invokevirtual m_5616_ : (F)V
    //   405: aload #22
    //   407: aload #22
    //   409: invokevirtual m_146908_ : ()F
    //   412: putfield f_19859_ : F
    //   415: aload #22
    //   417: aload #22
    //   419: invokevirtual m_146909_ : ()F
    //   422: putfield f_19860_ : F
    //   425: aload #22
    //   427: instanceof net/minecraft/world/entity/LivingEntity
    //   430: ifeq -> 460
    //   433: aload #22
    //   435: checkcast net/minecraft/world/entity/LivingEntity
    //   438: astore #23
    //   440: aload #23
    //   442: aload #23
    //   444: invokevirtual m_146908_ : ()F
    //   447: putfield f_20884_ : F
    //   450: aload #23
    //   452: aload #23
    //   454: invokevirtual m_146908_ : ()F
    //   457: putfield f_20886_ : F
    //   460: aload #7
    //   462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   465: ldc 'x_pos'
    //   467: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   470: dstore #10
    //   472: aload #7
    //   474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   477: ldc 'y_pos'
    //   479: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   482: dstore #12
    //   484: aload #7
    //   486: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   489: ldc 'z_pos'
    //   491: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   494: dstore #14
    //   496: aload #7
    //   498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   501: ldc 'cnt1'
    //   503: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   506: ldc2_w 10.0
    //   509: dcmpg
    //   510: ifge -> 782
    //   513: aload_0
    //   514: instanceof net/minecraft/server/level/ServerLevel
    //   517: ifeq -> 547
    //   520: aload_0
    //   521: checkcast net/minecraft/server/level/ServerLevel
    //   524: astore #22
    //   526: aload #22
    //   528: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   531: dload #10
    //   533: dload #12
    //   535: dload #14
    //   537: bipush #50
    //   539: dconst_1
    //   540: dconst_0
    //   541: dconst_1
    //   542: dconst_0
    //   543: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   546: pop
    //   547: aload_0
    //   548: aload #7
    //   550: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   553: ldc 'x_pos'
    //   555: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   558: aload #7
    //   560: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   563: ldc 'x_power'
    //   565: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   568: dadd
    //   569: aload #7
    //   571: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   574: ldc 'y_pos'
    //   576: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   579: aload #7
    //   581: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   584: ldc 'y_power'
    //   586: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   589: dadd
    //   590: aload #7
    //   592: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   595: ldc 'z_pos'
    //   597: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   600: aload #7
    //   602: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   605: ldc 'z_power'
    //   607: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   610: dadd
    //   611: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   614: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   619: invokevirtual m_60815_ : ()Z
    //   622: ifne -> 718
    //   625: aload #7
    //   627: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   630: ldc 'x_pos'
    //   632: aload #7
    //   634: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   637: ldc 'x_pos'
    //   639: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   642: aload #7
    //   644: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   647: ldc 'x_power'
    //   649: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   652: dadd
    //   653: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   656: aload #7
    //   658: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   661: ldc 'y_pos'
    //   663: aload #7
    //   665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   668: ldc 'y_pos'
    //   670: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   673: aload #7
    //   675: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   678: ldc 'y_power'
    //   680: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   683: dadd
    //   684: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   687: aload #7
    //   689: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   692: ldc 'z_pos'
    //   694: aload #7
    //   696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   699: ldc 'z_pos'
    //   701: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   704: aload #7
    //   706: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   709: ldc 'z_power'
    //   711: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   714: dadd
    //   715: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   718: aload #7
    //   720: instanceof net/minecraft/world/entity/LivingEntity
    //   723: ifeq -> 773
    //   726: aload #7
    //   728: checkcast net/minecraft/world/entity/LivingEntity
    //   731: astore #22
    //   733: aload #22
    //   735: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   738: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   741: invokevirtual get : ()Ljava/lang/Object;
    //   744: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   747: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   750: ifeq -> 773
    //   753: aload #22
    //   755: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   758: invokevirtual get : ()Ljava/lang/Object;
    //   761: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   764: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   767: ldc2_w 20.0
    //   770: invokevirtual m_22100_ : (D)V
    //   773: aload_0
    //   774: aload #7
    //   776: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   779: goto -> 1741
    //   782: aload #7
    //   784: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   787: ldc 'cnt1'
    //   789: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   792: ldc2_w 15.0
    //   795: dcmpg
    //   796: ifge -> 836
    //   799: aload_0
    //   800: instanceof net/minecraft/server/level/ServerLevel
    //   803: ifeq -> 833
    //   806: aload_0
    //   807: checkcast net/minecraft/server/level/ServerLevel
    //   810: astore #22
    //   812: aload #22
    //   814: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   817: dload #10
    //   819: dload #12
    //   821: dload #14
    //   823: bipush #50
    //   825: dconst_1
    //   826: dconst_1
    //   827: dconst_1
    //   828: dconst_0
    //   829: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   832: pop
    //   833: goto -> 1741
    //   836: aload #7
    //   838: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   841: ldc 'cnt1'
    //   843: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   846: ldc2_w 15.0
    //   849: dcmpl
    //   850: ifne -> 1712
    //   853: aload_0
    //   854: instanceof net/minecraft/server/level/ServerLevel
    //   857: ifeq -> 889
    //   860: aload_0
    //   861: checkcast net/minecraft/server/level/ServerLevel
    //   864: astore #22
    //   866: aload #22
    //   868: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   871: dload #10
    //   873: dload #12
    //   875: dload #14
    //   877: bipush #100
    //   879: dconst_1
    //   880: dconst_1
    //   881: dconst_1
    //   882: ldc2_w 0.25
    //   885: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   888: pop
    //   889: aload #7
    //   891: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   894: ldc 'friend_num'
    //   896: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   899: dconst_0
    //   900: dcmpl
    //   901: ifne -> 917
    //   904: aload #7
    //   906: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   909: ldc 'friend_num'
    //   911: invokestatic random : ()D
    //   914: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   917: aload_0
    //   918: instanceof net/minecraft/server/level/ServerLevel
    //   921: ifeq -> 1661
    //   924: aload_0
    //   925: checkcast net/minecraft/server/level/ServerLevel
    //   928: astore #22
    //   930: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.MAX_ELEPHANT : Lnet/minecraftforge/registries/RegistryObject;
    //   933: invokevirtual get : ()Ljava/lang/Object;
    //   936: checkcast net/minecraft/world/entity/EntityType
    //   939: aload #22
    //   941: aconst_null
    //   942: aconst_null
    //   943: dload #10
    //   945: dload #12
    //   947: dload #14
    //   949: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   952: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   955: iconst_0
    //   956: iconst_0
    //   957: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   960: astore #23
    //   962: aload #23
    //   964: ifnull -> 1661
    //   967: aload #23
    //   969: aload_0
    //   970: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   975: invokeinterface m_188501_ : ()F
    //   980: ldc 360.0
    //   982: fmul
    //   983: invokevirtual m_146922_ : (F)V
    //   986: aload #23
    //   988: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   991: ldc_w 'OWNER_UUID'
    //   994: aload #7
    //   996: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   999: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1002: aload #23
    //   1004: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1007: ldc_w 'friend_num2'
    //   1010: aload #7
    //   1012: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1015: ldc 'friend_num'
    //   1017: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1020: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1023: aload #23
    //   1025: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1028: ldc_w 'friend_num_worker'
    //   1031: aload #7
    //   1033: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1036: ldc 'friend_num'
    //   1038: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1041: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1044: aload #7
    //   1046: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1049: ldc_w 'TenShadowsTechnique7'
    //   1052: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1055: dconst_1
    //   1056: dcmpl
    //   1057: ifeq -> 1121
    //   1060: aload #7
    //   1062: instanceof net/minecraft/server/level/ServerPlayer
    //   1065: ifeq -> 1508
    //   1068: aload #7
    //   1070: checkcast net/minecraft/server/level/ServerPlayer
    //   1073: astore #24
    //   1075: aload #24
    //   1077: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1080: instanceof net/minecraft/server/level/ServerLevel
    //   1083: ifeq -> 1508
    //   1086: aload #24
    //   1088: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1091: aload #24
    //   1093: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1096: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1099: new net/minecraft/resources/ResourceLocation
    //   1102: dup
    //   1103: ldc_w 'jujutsucraft:skill_max_elephant'
    //   1106: invokespecial <init> : (Ljava/lang/String;)V
    //   1109: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1112: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1115: invokevirtual m_8193_ : ()Z
    //   1118: ifeq -> 1508
    //   1121: aload #23
    //   1123: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1126: ldc 'friend_num'
    //   1128: aload #7
    //   1130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1133: ldc 'friend_num'
    //   1135: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1138: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1141: aload #23
    //   1143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1146: ldc_w 'Ambush'
    //   1149: iconst_1
    //   1150: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1153: aload #23
    //   1155: instanceof net/minecraft/world/entity/LivingEntity
    //   1158: ifeq -> 1331
    //   1161: aload #23
    //   1163: checkcast net/minecraft/world/entity/LivingEntity
    //   1166: astore #25
    //   1168: aload #25
    //   1170: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1173: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1176: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1179: ifeq -> 1331
    //   1182: aload #25
    //   1184: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1187: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1190: aload #23
    //   1192: instanceof net/minecraft/world/entity/LivingEntity
    //   1195: ifeq -> 1233
    //   1198: aload #23
    //   1200: checkcast net/minecraft/world/entity/LivingEntity
    //   1203: astore #26
    //   1205: aload #26
    //   1207: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1210: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1213: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1216: ifeq -> 1233
    //   1219: aload #26
    //   1221: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1224: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1227: invokevirtual m_22115_ : ()D
    //   1230: goto -> 1234
    //   1233: dconst_0
    //   1234: aload #7
    //   1236: instanceof net/minecraft/world/entity/LivingEntity
    //   1239: ifeq -> 1277
    //   1242: aload #7
    //   1244: checkcast net/minecraft/world/entity/LivingEntity
    //   1247: astore #27
    //   1249: aload #27
    //   1251: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1254: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1257: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1260: ifeq -> 1277
    //   1263: aload #27
    //   1265: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1268: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1271: invokevirtual m_22115_ : ()D
    //   1274: goto -> 1278
    //   1277: dconst_0
    //   1278: aload #7
    //   1280: instanceof net/minecraft/world/entity/LivingEntity
    //   1283: ifeq -> 1318
    //   1286: aload #7
    //   1288: checkcast net/minecraft/world/entity/LivingEntity
    //   1291: astore #28
    //   1293: aload #28
    //   1295: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1298: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1301: ifeq -> 1318
    //   1304: aload #28
    //   1306: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1309: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1312: invokevirtual m_19564_ : ()I
    //   1315: goto -> 1319
    //   1318: iconst_0
    //   1319: iconst_3
    //   1320: imul
    //   1321: i2d
    //   1322: dadd
    //   1323: ldc2_w 0.5
    //   1326: dmul
    //   1327: dadd
    //   1328: invokevirtual m_22100_ : (D)V
    //   1331: aload #23
    //   1333: instanceof net/minecraft/world/entity/LivingEntity
    //   1336: ifeq -> 1423
    //   1339: aload #23
    //   1341: checkcast net/minecraft/world/entity/LivingEntity
    //   1344: astore #25
    //   1346: aload #25
    //   1348: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1351: invokevirtual m_5776_ : ()Z
    //   1354: ifne -> 1423
    //   1357: aload #25
    //   1359: new net/minecraft/world/effect/MobEffectInstance
    //   1362: dup
    //   1363: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1366: ldc_w 2147483647
    //   1369: aload #7
    //   1371: instanceof net/minecraft/world/entity/LivingEntity
    //   1374: ifeq -> 1409
    //   1377: aload #7
    //   1379: checkcast net/minecraft/world/entity/LivingEntity
    //   1382: astore #26
    //   1384: aload #26
    //   1386: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1389: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1392: ifeq -> 1409
    //   1395: aload #26
    //   1397: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1400: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1403: invokevirtual m_19564_ : ()I
    //   1406: goto -> 1410
    //   1409: iconst_0
    //   1410: iconst_2
    //   1411: invokestatic max : (II)I
    //   1414: iconst_0
    //   1415: iconst_0
    //   1416: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1419: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1422: pop
    //   1423: aload #23
    //   1425: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1428: ldc_w 'Player'
    //   1431: aload #7
    //   1433: instanceof net/minecraft/world/entity/player/Player
    //   1436: ifne -> 1453
    //   1439: aload #7
    //   1441: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1444: ldc_w 'Player'
    //   1447: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1450: ifeq -> 1457
    //   1453: iconst_1
    //   1454: goto -> 1458
    //   1457: iconst_0
    //   1458: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1461: aload #23
    //   1463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1466: ldc_w 'JujutsuSorcerer'
    //   1469: aload #7
    //   1471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1474: ldc_w 'JujutsuSorcerer'
    //   1477: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1480: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1483: aload #23
    //   1485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1488: ldc_w 'CurseUser'
    //   1491: aload #7
    //   1493: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1496: ldc_w 'CurseUser'
    //   1499: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1502: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1505: goto -> 1524
    //   1508: aload #23
    //   1510: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1513: ldc_w 'TARGET_UUID'
    //   1516: aload #7
    //   1518: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1521: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1524: aload #7
    //   1526: instanceof net/minecraft/world/entity/player/Player
    //   1529: ifeq -> 1554
    //   1532: aload #23
    //   1534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1537: ldc_w 'BaseCursePower'
    //   1540: aload #7
    //   1542: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1545: ldc_w 'cnt10'
    //   1548: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1551: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1554: aload #23
    //   1556: astore #24
    //   1558: aload #24
    //   1560: aload #7
    //   1562: invokevirtual m_146908_ : ()F
    //   1565: invokevirtual m_146922_ : (F)V
    //   1568: aload #24
    //   1570: aload #7
    //   1572: invokevirtual m_146909_ : ()F
    //   1575: invokevirtual m_146926_ : (F)V
    //   1578: aload #24
    //   1580: aload #24
    //   1582: invokevirtual m_146908_ : ()F
    //   1585: invokevirtual m_5618_ : (F)V
    //   1588: aload #24
    //   1590: aload #24
    //   1592: invokevirtual m_146908_ : ()F
    //   1595: invokevirtual m_5616_ : (F)V
    //   1598: aload #24
    //   1600: aload #24
    //   1602: invokevirtual m_146908_ : ()F
    //   1605: putfield f_19859_ : F
    //   1608: aload #24
    //   1610: aload #24
    //   1612: invokevirtual m_146909_ : ()F
    //   1615: putfield f_19860_ : F
    //   1618: aload #24
    //   1620: instanceof net/minecraft/world/entity/LivingEntity
    //   1623: ifeq -> 1653
    //   1626: aload #24
    //   1628: checkcast net/minecraft/world/entity/LivingEntity
    //   1631: astore #25
    //   1633: aload #25
    //   1635: aload #25
    //   1637: invokevirtual m_146908_ : ()F
    //   1640: putfield f_20884_ : F
    //   1643: aload #25
    //   1645: aload #25
    //   1647: invokevirtual m_146908_ : ()F
    //   1650: putfield f_20886_ : F
    //   1653: aload #22
    //   1655: aload #23
    //   1657: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1660: pop
    //   1661: aload #7
    //   1663: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1666: ldc_w 'TenShadowsTechnique7'
    //   1669: ldc2_w -1.0
    //   1672: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1675: iconst_1
    //   1676: istore #22
    //   1678: aload #7
    //   1680: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1683: aconst_null
    //   1684: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1687: iload #22
    //   1689: aload #7
    //   1691: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1696: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1699: aload_0
    //   1700: dload_1
    //   1701: dload_3
    //   1702: dload #5
    //   1704: aload #7
    //   1706: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1709: goto -> 1741
    //   1712: aload #7
    //   1714: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1717: ldc 'cnt1'
    //   1719: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1722: ldc2_w 25.0
    //   1725: dcmpl
    //   1726: ifle -> 1741
    //   1729: aload #7
    //   1731: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1734: ldc_w 'skill'
    //   1737: dconst_0
    //   1738: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1741: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #24	-> 0
    //   #25	-> 5
    //   #26	-> 6
    //   #27	-> 9
    //   #28	-> 12
    //   #29	-> 15
    //   #30	-> 18
    //   #31	-> 21
    //   #32	-> 24
    //   #33	-> 27
    //   #34	-> 30
    //   #35	-> 52
    //   #36	-> 60
    //   #37	-> 86
    //   #39	-> 108
    //   #40	-> 123
    //   #41	-> 131
    //   #42	-> 139
    //   #43	-> 147
    //   #45	-> 160
    //   #46	-> 170
    //   #47	-> 181
    //   #48	-> 192
    //   #50	-> 204
    //   #51	-> 208
    //   #52	-> 218
    //   #53	-> 224
    //   #54	-> 234
    //   #55	-> 244
    //   #56	-> 254
    //   #57	-> 264
    //   #58	-> 279
    //   #59	-> 289
    //   #62	-> 299
    //   #63	-> 321
    //   #64	-> 343
    //   #66	-> 365
    //   #67	-> 369
    //   #68	-> 377
    //   #69	-> 385
    //   #70	-> 395
    //   #71	-> 405
    //   #72	-> 415
    //   #73	-> 425
    //   #74	-> 440
    //   #75	-> 450
    //   #79	-> 460
    //   #80	-> 472
    //   #81	-> 484
    //   #82	-> 496
    //   #83	-> 513
    //   #84	-> 526
    //   #85	-> 547
    //   #86	-> 592
    //   #85	-> 611
    //   #86	-> 619
    //   #87	-> 625
    //   #88	-> 656
    //   #89	-> 687
    //   #91	-> 718
    //   #92	-> 753
    //   #93	-> 773
    //   #94	-> 782
    //   #95	-> 799
    //   #96	-> 812
    //   #97	-> 836
    //   #98	-> 853
    //   #99	-> 866
    //   #100	-> 889
    //   #101	-> 904
    //   #103	-> 917
    //   #104	-> 930
    //   #105	-> 962
    //   #106	-> 967
    //   #107	-> 986
    //   #108	-> 1002
    //   #109	-> 1023
    //   #110	-> 1044
    //   #111	-> 1088
    //   #112	-> 1121
    //   #113	-> 1141
    //   #114	-> 1153
    //   #115	-> 1182
    //   #116	-> 1190
    //   #117	-> 1234
    //   #118	-> 1278
    //   #115	-> 1328
    //   #119	-> 1331
    //   #120	-> 1357
    //   #121	-> 1369
    //   #120	-> 1419
    //   #122	-> 1423
    //   #123	-> 1461
    //   #124	-> 1483
    //   #126	-> 1508
    //   #128	-> 1524
    //   #129	-> 1532
    //   #132	-> 1554
    //   #133	-> 1558
    //   #134	-> 1568
    //   #135	-> 1578
    //   #136	-> 1588
    //   #137	-> 1598
    //   #138	-> 1608
    //   #139	-> 1618
    //   #140	-> 1633
    //   #141	-> 1643
    //   #144	-> 1653
    //   #147	-> 1661
    //   #149	-> 1675
    //   #150	-> 1678
    //   #155	-> 1699
    //   #157	-> 1712
    //   #158	-> 1729
    //   #161	-> 1741
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   75	33	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   279	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   208	91	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   440	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   369	91	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   526	21	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   733	40	22	_livingEntity42	Lnet/minecraft/world/entity/LivingEntity;
    //   812	21	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   866	23	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1075	46	24	_plr59	Lnet/minecraft/server/level/ServerPlayer;
    //   1205	28	26	_livingEntity66	Lnet/minecraft/world/entity/LivingEntity;
    //   1249	28	27	_livingEntity67	Lnet/minecraft/world/entity/LivingEntity;
    //   1293	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1168	163	25	_livingEntity70	Lnet/minecraft/world/entity/LivingEntity;
    //   1384	25	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1346	77	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1633	20	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1558	95	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   962	699	23	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   930	731	22	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1678	21	22	_setval	Z
    //   0	1742	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1742	1	x	D
    //   0	1742	3	y	D
    //   0	1742	5	z	D
    //   0	1742	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1733	8	logic_a	Z
    //   12	1730	9	logic_b	Z
    //   15	1727	10	x_pos	D
    //   18	1724	12	y_pos	D
    //   21	1721	14	z_pos	D
    //   24	1718	16	yaw	D
    //   27	1715	18	picth	D
    //   30	1712	20	NUM_SUM	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonMaxElephantProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */