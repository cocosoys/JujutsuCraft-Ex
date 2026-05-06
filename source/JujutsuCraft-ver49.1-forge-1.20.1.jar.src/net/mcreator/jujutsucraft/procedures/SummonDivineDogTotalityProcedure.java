package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonDivineDogTotalityProcedure {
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
    //   36: aload #7
    //   38: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   41: ldc 'cnt1'
    //   43: aload #7
    //   45: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   48: ldc 'cnt1'
    //   50: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   53: dconst_1
    //   54: dadd
    //   55: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   58: aload #7
    //   60: invokevirtual m_146908_ : ()F
    //   63: f2d
    //   64: dstore #17
    //   66: aload #7
    //   68: invokevirtual m_146909_ : ()F
    //   71: f2d
    //   72: dstore #19
    //   74: aload #7
    //   76: instanceof net/minecraft/world/entity/player/Player
    //   79: ifne -> 130
    //   82: aload #7
    //   84: instanceof net/minecraft/world/entity/LivingEntity
    //   87: ifeq -> 130
    //   90: aload #7
    //   92: checkcast net/minecraft/world/entity/LivingEntity
    //   95: astore #25
    //   97: aload #25
    //   99: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   102: invokevirtual m_5776_ : ()Z
    //   105: ifne -> 130
    //   108: aload #25
    //   110: new net/minecraft/world/effect/MobEffectInstance
    //   113: dup
    //   114: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   117: bipush #10
    //   119: bipush #9
    //   121: iconst_0
    //   122: iconst_0
    //   123: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   126: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   129: pop
    //   130: aload #7
    //   132: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   135: ldc 'cnt1'
    //   137: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   140: dconst_1
    //   141: dcmpl
    //   142: ifne -> 443
    //   145: aload_0
    //   146: dload_1
    //   147: dload_3
    //   148: dload #5
    //   150: aload #7
    //   152: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   155: aload #7
    //   157: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   160: ldc 'x_pos'
    //   162: dload_1
    //   163: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   166: aload #7
    //   168: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   171: ldc 'y_pos'
    //   173: dload_3
    //   174: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   177: aload #7
    //   179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   182: ldc 'z_pos'
    //   184: dload #5
    //   186: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   189: aload #7
    //   191: astore #25
    //   193: aload #25
    //   195: dload #17
    //   197: d2f
    //   198: invokevirtual m_146922_ : (F)V
    //   201: aload #25
    //   203: fconst_0
    //   204: invokevirtual m_146926_ : (F)V
    //   207: aload #25
    //   209: aload #25
    //   211: invokevirtual m_146908_ : ()F
    //   214: invokevirtual m_5618_ : (F)V
    //   217: aload #25
    //   219: aload #25
    //   221: invokevirtual m_146908_ : ()F
    //   224: invokevirtual m_5616_ : (F)V
    //   227: aload #25
    //   229: aload #25
    //   231: invokevirtual m_146908_ : ()F
    //   234: putfield f_19859_ : F
    //   237: aload #25
    //   239: aload #25
    //   241: invokevirtual m_146909_ : ()F
    //   244: putfield f_19860_ : F
    //   247: aload #25
    //   249: instanceof net/minecraft/world/entity/LivingEntity
    //   252: ifeq -> 282
    //   255: aload #25
    //   257: checkcast net/minecraft/world/entity/LivingEntity
    //   260: astore #26
    //   262: aload #26
    //   264: aload #26
    //   266: invokevirtual m_146908_ : ()F
    //   269: putfield f_20884_ : F
    //   272: aload #26
    //   274: aload #26
    //   276: invokevirtual m_146908_ : ()F
    //   279: putfield f_20886_ : F
    //   282: aload #7
    //   284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   287: ldc 'x_power'
    //   289: aload #7
    //   291: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   294: getfield f_82479_ : D
    //   297: ldc2_w 0.5
    //   300: dmul
    //   301: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   304: aload #7
    //   306: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   309: ldc 'y_power'
    //   311: aload #7
    //   313: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   316: getfield f_82480_ : D
    //   319: ldc2_w 0.5
    //   322: dmul
    //   323: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   326: aload #7
    //   328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   331: ldc 'z_power'
    //   333: aload #7
    //   335: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   338: getfield f_82481_ : D
    //   341: ldc2_w 0.5
    //   344: dmul
    //   345: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   348: aload #7
    //   350: astore #25
    //   352: aload #25
    //   354: dload #17
    //   356: d2f
    //   357: invokevirtual m_146922_ : (F)V
    //   360: aload #25
    //   362: dload #19
    //   364: d2f
    //   365: invokevirtual m_146926_ : (F)V
    //   368: aload #25
    //   370: aload #25
    //   372: invokevirtual m_146908_ : ()F
    //   375: invokevirtual m_5618_ : (F)V
    //   378: aload #25
    //   380: aload #25
    //   382: invokevirtual m_146908_ : ()F
    //   385: invokevirtual m_5616_ : (F)V
    //   388: aload #25
    //   390: aload #25
    //   392: invokevirtual m_146908_ : ()F
    //   395: putfield f_19859_ : F
    //   398: aload #25
    //   400: aload #25
    //   402: invokevirtual m_146909_ : ()F
    //   405: putfield f_19860_ : F
    //   408: aload #25
    //   410: instanceof net/minecraft/world/entity/LivingEntity
    //   413: ifeq -> 443
    //   416: aload #25
    //   418: checkcast net/minecraft/world/entity/LivingEntity
    //   421: astore #26
    //   423: aload #26
    //   425: aload #26
    //   427: invokevirtual m_146908_ : ()F
    //   430: putfield f_20884_ : F
    //   433: aload #26
    //   435: aload #26
    //   437: invokevirtual m_146908_ : ()F
    //   440: putfield f_20886_ : F
    //   443: aload #7
    //   445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   448: ldc 'x_pos'
    //   450: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   453: dstore #11
    //   455: aload #7
    //   457: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   460: ldc 'y_pos'
    //   462: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   465: dstore #13
    //   467: aload #7
    //   469: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   472: ldc 'z_pos'
    //   474: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   477: dstore #15
    //   479: aload #7
    //   481: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   484: ldc 'cnt1'
    //   486: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   489: ldc2_w 10.0
    //   492: dcmpg
    //   493: ifge -> 769
    //   496: aload_0
    //   497: instanceof net/minecraft/server/level/ServerLevel
    //   500: ifeq -> 534
    //   503: aload_0
    //   504: checkcast net/minecraft/server/level/ServerLevel
    //   507: astore #25
    //   509: aload #25
    //   511: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   514: dload #11
    //   516: dload #13
    //   518: dload #15
    //   520: bipush #40
    //   522: ldc2_w 0.5
    //   525: dconst_0
    //   526: ldc2_w 0.5
    //   529: dconst_0
    //   530: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   533: pop
    //   534: aload_0
    //   535: aload #7
    //   537: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   540: ldc 'x_pos'
    //   542: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   545: aload #7
    //   547: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   550: ldc 'x_power'
    //   552: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   555: dadd
    //   556: aload #7
    //   558: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   561: ldc 'y_pos'
    //   563: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   566: aload #7
    //   568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   571: ldc 'y_power'
    //   573: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   576: dadd
    //   577: aload #7
    //   579: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   582: ldc 'z_pos'
    //   584: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   587: aload #7
    //   589: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   592: ldc 'z_power'
    //   594: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   597: dadd
    //   598: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   601: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   606: invokevirtual m_60815_ : ()Z
    //   609: ifne -> 705
    //   612: aload #7
    //   614: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   617: ldc 'x_pos'
    //   619: aload #7
    //   621: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   624: ldc 'x_pos'
    //   626: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   629: aload #7
    //   631: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   634: ldc 'x_power'
    //   636: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   639: dadd
    //   640: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   643: aload #7
    //   645: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   648: ldc 'y_pos'
    //   650: aload #7
    //   652: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   655: ldc 'y_pos'
    //   657: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   660: aload #7
    //   662: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   665: ldc 'y_power'
    //   667: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   670: dadd
    //   671: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   674: aload #7
    //   676: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   679: ldc 'z_pos'
    //   681: aload #7
    //   683: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   686: ldc 'z_pos'
    //   688: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   691: aload #7
    //   693: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   696: ldc 'z_power'
    //   698: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   701: dadd
    //   702: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   705: aload #7
    //   707: instanceof net/minecraft/world/entity/LivingEntity
    //   710: ifeq -> 760
    //   713: aload #7
    //   715: checkcast net/minecraft/world/entity/LivingEntity
    //   718: astore #25
    //   720: aload #25
    //   722: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   725: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   728: invokevirtual get : ()Ljava/lang/Object;
    //   731: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   734: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   737: ifeq -> 760
    //   740: aload #25
    //   742: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   745: invokevirtual get : ()Ljava/lang/Object;
    //   748: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   751: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   754: ldc2_w 20.0
    //   757: invokevirtual m_22100_ : (D)V
    //   760: aload_0
    //   761: aload #7
    //   763: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   766: goto -> 1693
    //   769: aload #7
    //   771: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   774: ldc 'cnt1'
    //   776: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   779: ldc2_w 15.0
    //   782: dcmpg
    //   783: ifge -> 829
    //   786: aload_0
    //   787: instanceof net/minecraft/server/level/ServerLevel
    //   790: ifeq -> 826
    //   793: aload_0
    //   794: checkcast net/minecraft/server/level/ServerLevel
    //   797: astore #25
    //   799: aload #25
    //   801: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   804: dload #11
    //   806: dload #13
    //   808: dload #15
    //   810: bipush #40
    //   812: ldc2_w 0.5
    //   815: ldc2_w 0.5
    //   818: ldc2_w 0.5
    //   821: dconst_0
    //   822: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   825: pop
    //   826: goto -> 1693
    //   829: aload_0
    //   830: instanceof net/minecraft/server/level/ServerLevel
    //   833: ifeq -> 871
    //   836: aload_0
    //   837: checkcast net/minecraft/server/level/ServerLevel
    //   840: astore #25
    //   842: aload #25
    //   844: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   847: dload #11
    //   849: dload #13
    //   851: dload #15
    //   853: bipush #40
    //   855: ldc2_w 0.5
    //   858: ldc2_w 0.5
    //   861: ldc2_w 0.5
    //   864: ldc2_w 0.25
    //   867: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   870: pop
    //   871: aload #7
    //   873: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   876: ldc 'friend_num'
    //   878: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   881: dconst_0
    //   882: dcmpl
    //   883: ifne -> 899
    //   886: aload #7
    //   888: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   891: ldc 'friend_num'
    //   893: invokestatic random : ()D
    //   896: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   899: aload_0
    //   900: instanceof net/minecraft/server/level/ServerLevel
    //   903: ifeq -> 1577
    //   906: aload_0
    //   907: checkcast net/minecraft/server/level/ServerLevel
    //   910: astore #25
    //   912: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.DIVINE_DOG_TOTALITY : Lnet/minecraftforge/registries/RegistryObject;
    //   915: invokevirtual get : ()Ljava/lang/Object;
    //   918: checkcast net/minecraft/world/entity/EntityType
    //   921: aload #25
    //   923: aconst_null
    //   924: aconst_null
    //   925: dload #11
    //   927: dload #13
    //   929: dload #15
    //   931: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   934: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   937: iconst_0
    //   938: iconst_0
    //   939: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   942: astore #26
    //   944: aload #26
    //   946: ifnull -> 1577
    //   949: aload #26
    //   951: aload_0
    //   952: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   957: invokeinterface m_188501_ : ()F
    //   962: ldc 360.0
    //   964: fmul
    //   965: invokevirtual m_146922_ : (F)V
    //   968: aload #26
    //   970: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   973: ldc 'OWNER_UUID'
    //   975: aload #7
    //   977: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   980: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   983: aload #26
    //   985: instanceof net/minecraft/world/entity/LivingEntity
    //   988: ifeq -> 1161
    //   991: aload #26
    //   993: checkcast net/minecraft/world/entity/LivingEntity
    //   996: astore #27
    //   998: aload #27
    //   1000: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1003: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1006: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1009: ifeq -> 1161
    //   1012: aload #27
    //   1014: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1017: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1020: aload #26
    //   1022: instanceof net/minecraft/world/entity/LivingEntity
    //   1025: ifeq -> 1063
    //   1028: aload #26
    //   1030: checkcast net/minecraft/world/entity/LivingEntity
    //   1033: astore #28
    //   1035: aload #28
    //   1037: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1040: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1043: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1046: ifeq -> 1063
    //   1049: aload #28
    //   1051: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1054: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1057: invokevirtual m_22115_ : ()D
    //   1060: goto -> 1064
    //   1063: dconst_0
    //   1064: aload #7
    //   1066: instanceof net/minecraft/world/entity/LivingEntity
    //   1069: ifeq -> 1107
    //   1072: aload #7
    //   1074: checkcast net/minecraft/world/entity/LivingEntity
    //   1077: astore #29
    //   1079: aload #29
    //   1081: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1084: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1087: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1090: ifeq -> 1107
    //   1093: aload #29
    //   1095: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1098: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1101: invokevirtual m_22115_ : ()D
    //   1104: goto -> 1108
    //   1107: dconst_0
    //   1108: aload #7
    //   1110: instanceof net/minecraft/world/entity/LivingEntity
    //   1113: ifeq -> 1148
    //   1116: aload #7
    //   1118: checkcast net/minecraft/world/entity/LivingEntity
    //   1121: astore #30
    //   1123: aload #30
    //   1125: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1128: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1131: ifeq -> 1148
    //   1134: aload #30
    //   1136: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1139: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1142: invokevirtual m_19564_ : ()I
    //   1145: goto -> 1149
    //   1148: iconst_0
    //   1149: iconst_3
    //   1150: imul
    //   1151: i2d
    //   1152: dadd
    //   1153: ldc2_w 0.5
    //   1156: dmul
    //   1157: dadd
    //   1158: invokevirtual m_22100_ : (D)V
    //   1161: aload #26
    //   1163: instanceof net/minecraft/world/entity/LivingEntity
    //   1166: ifeq -> 1253
    //   1169: aload #26
    //   1171: checkcast net/minecraft/world/entity/LivingEntity
    //   1174: astore #27
    //   1176: aload #27
    //   1178: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1181: invokevirtual m_5776_ : ()Z
    //   1184: ifne -> 1253
    //   1187: aload #27
    //   1189: new net/minecraft/world/effect/MobEffectInstance
    //   1192: dup
    //   1193: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1196: ldc_w 2147483647
    //   1199: aload #7
    //   1201: instanceof net/minecraft/world/entity/LivingEntity
    //   1204: ifeq -> 1239
    //   1207: aload #7
    //   1209: checkcast net/minecraft/world/entity/LivingEntity
    //   1212: astore #28
    //   1214: aload #28
    //   1216: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1219: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1222: ifeq -> 1239
    //   1225: aload #28
    //   1227: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1230: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1233: invokevirtual m_19564_ : ()I
    //   1236: goto -> 1240
    //   1239: iconst_0
    //   1240: iconst_2
    //   1241: invokestatic max : (II)I
    //   1244: iconst_0
    //   1245: iconst_0
    //   1246: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1249: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1252: pop
    //   1253: aload #26
    //   1255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1258: ldc 'friend_num'
    //   1260: aload #7
    //   1262: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1265: ldc 'friend_num'
    //   1267: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1270: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1273: aload #26
    //   1275: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1278: ldc_w 'friend_num2'
    //   1281: aload #7
    //   1283: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1286: ldc 'friend_num'
    //   1288: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1291: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1294: aload #26
    //   1296: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1299: ldc_w 'friend_num_worker'
    //   1302: aload #7
    //   1304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1307: ldc 'friend_num'
    //   1309: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1312: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1315: aload #26
    //   1317: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1320: ldc_w 'Ambush'
    //   1323: iconst_1
    //   1324: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1327: aload #26
    //   1329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1332: ldc_w 'Player'
    //   1335: aload #7
    //   1337: instanceof net/minecraft/world/entity/player/Player
    //   1340: ifne -> 1357
    //   1343: aload #7
    //   1345: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1348: ldc_w 'Player'
    //   1351: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1354: ifeq -> 1361
    //   1357: iconst_1
    //   1358: goto -> 1362
    //   1361: iconst_0
    //   1362: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1365: aload #26
    //   1367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1370: ldc_w 'JujutsuSorcerer'
    //   1373: aload #7
    //   1375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1378: ldc_w 'JujutsuSorcerer'
    //   1381: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1384: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1387: aload #26
    //   1389: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1392: ldc_w 'CurseUser'
    //   1395: aload #7
    //   1397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1400: ldc_w 'CurseUser'
    //   1403: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1406: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1409: aload #7
    //   1411: instanceof net/minecraft/world/entity/player/Player
    //   1414: ifeq -> 1439
    //   1417: aload #26
    //   1419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1422: ldc_w 'BaseCursePower'
    //   1425: aload #7
    //   1427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1430: ldc_w 'cnt10'
    //   1433: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1436: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1439: aload #26
    //   1441: astore #27
    //   1443: aload #27
    //   1445: aload #7
    //   1447: invokevirtual m_146908_ : ()F
    //   1450: invokevirtual m_146922_ : (F)V
    //   1453: aload #27
    //   1455: aload #7
    //   1457: invokevirtual m_146909_ : ()F
    //   1460: invokevirtual m_146926_ : (F)V
    //   1463: aload #27
    //   1465: aload #27
    //   1467: invokevirtual m_146908_ : ()F
    //   1470: invokevirtual m_5618_ : (F)V
    //   1473: aload #27
    //   1475: aload #27
    //   1477: invokevirtual m_146908_ : ()F
    //   1480: invokevirtual m_5616_ : (F)V
    //   1483: aload #27
    //   1485: aload #27
    //   1487: invokevirtual m_146908_ : ()F
    //   1490: putfield f_19859_ : F
    //   1493: aload #27
    //   1495: aload #27
    //   1497: invokevirtual m_146909_ : ()F
    //   1500: putfield f_19860_ : F
    //   1503: aload #27
    //   1505: instanceof net/minecraft/world/entity/LivingEntity
    //   1508: ifeq -> 1538
    //   1511: aload #27
    //   1513: checkcast net/minecraft/world/entity/LivingEntity
    //   1516: astore #28
    //   1518: aload #28
    //   1520: aload #28
    //   1522: invokevirtual m_146908_ : ()F
    //   1525: putfield f_20884_ : F
    //   1528: aload #28
    //   1530: aload #28
    //   1532: invokevirtual m_146908_ : ()F
    //   1535: putfield f_20886_ : F
    //   1538: aload #7
    //   1540: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiVessel2Entity
    //   1543: ifeq -> 1569
    //   1546: aload #26
    //   1548: instanceof net/mcreator/jujutsucraft/entity/DivineDogTotalityEntity
    //   1551: ifeq -> 1569
    //   1554: aload #26
    //   1556: checkcast net/mcreator/jujutsucraft/entity/DivineDogTotalityEntity
    //   1559: astore #27
    //   1561: aload #27
    //   1563: ldc_w 'divinedogtotality_black'
    //   1566: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1569: aload #25
    //   1571: aload #26
    //   1573: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1576: pop
    //   1577: aload #7
    //   1579: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1582: ldc_w 'TenShadowsTechnique1'
    //   1585: aload #7
    //   1587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1590: ldc_w 'TenShadowsTechnique1'
    //   1593: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1596: ldc2_w -1.0
    //   1599: invokestatic min : (DD)D
    //   1602: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1605: aload #7
    //   1607: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1610: ldc_w 'TenShadowsTechnique2'
    //   1613: aload #7
    //   1615: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1618: ldc_w 'TenShadowsTechnique2'
    //   1621: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1624: ldc2_w -1.0
    //   1627: invokestatic min : (DD)D
    //   1630: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1633: aload #7
    //   1635: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1638: ldc_w 'TenShadowsTechnique3'
    //   1641: ldc2_w -1.0
    //   1644: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1647: iconst_1
    //   1648: istore #25
    //   1650: aload #7
    //   1652: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1655: aconst_null
    //   1656: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1659: iload #25
    //   1661: aload #7
    //   1663: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1668: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1671: aload_0
    //   1672: dload_1
    //   1673: dload_3
    //   1674: dload #5
    //   1676: aload #7
    //   1678: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1681: aload #7
    //   1683: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1686: ldc_w 'skill'
    //   1689: dconst_0
    //   1690: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1693: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 5
    //   #25	-> 6
    //   #26	-> 9
    //   #27	-> 12
    //   #28	-> 15
    //   #29	-> 18
    //   #30	-> 21
    //   #31	-> 24
    //   #32	-> 27
    //   #33	-> 30
    //   #34	-> 33
    //   #35	-> 36
    //   #36	-> 58
    //   #37	-> 66
    //   #38	-> 74
    //   #39	-> 82
    //   #40	-> 108
    //   #42	-> 130
    //   #43	-> 145
    //   #44	-> 155
    //   #45	-> 166
    //   #46	-> 177
    //   #48	-> 189
    //   #49	-> 193
    //   #50	-> 201
    //   #51	-> 207
    //   #52	-> 217
    //   #53	-> 227
    //   #54	-> 237
    //   #55	-> 247
    //   #56	-> 262
    //   #57	-> 272
    //   #60	-> 282
    //   #61	-> 304
    //   #62	-> 326
    //   #64	-> 348
    //   #65	-> 352
    //   #66	-> 360
    //   #67	-> 368
    //   #68	-> 378
    //   #69	-> 388
    //   #70	-> 398
    //   #71	-> 408
    //   #72	-> 423
    //   #73	-> 433
    //   #77	-> 443
    //   #78	-> 455
    //   #79	-> 467
    //   #80	-> 479
    //   #81	-> 496
    //   #82	-> 509
    //   #83	-> 534
    //   #84	-> 579
    //   #83	-> 598
    //   #84	-> 606
    //   #85	-> 612
    //   #86	-> 643
    //   #87	-> 674
    //   #89	-> 705
    //   #90	-> 740
    //   #91	-> 760
    //   #92	-> 769
    //   #93	-> 786
    //   #94	-> 799
    //   #96	-> 829
    //   #97	-> 842
    //   #98	-> 871
    //   #99	-> 886
    //   #101	-> 899
    //   #102	-> 912
    //   #103	-> 944
    //   #104	-> 949
    //   #105	-> 968
    //   #106	-> 983
    //   #107	-> 1012
    //   #108	-> 1020
    //   #109	-> 1064
    //   #110	-> 1108
    //   #107	-> 1158
    //   #111	-> 1161
    //   #112	-> 1187
    //   #113	-> 1199
    //   #112	-> 1249
    //   #114	-> 1253
    //   #115	-> 1273
    //   #116	-> 1294
    //   #117	-> 1315
    //   #118	-> 1327
    //   #119	-> 1365
    //   #120	-> 1387
    //   #121	-> 1409
    //   #122	-> 1417
    //   #125	-> 1439
    //   #126	-> 1443
    //   #127	-> 1453
    //   #128	-> 1463
    //   #129	-> 1473
    //   #130	-> 1483
    //   #131	-> 1493
    //   #132	-> 1503
    //   #133	-> 1518
    //   #134	-> 1528
    //   #137	-> 1538
    //   #138	-> 1546
    //   #139	-> 1561
    //   #141	-> 1569
    //   #144	-> 1577
    //   #145	-> 1605
    //   #146	-> 1633
    //   #148	-> 1647
    //   #149	-> 1650
    //   #154	-> 1671
    //   #155	-> 1681
    //   #157	-> 1693
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   97	33	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   262	20	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   193	89	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   423	20	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   352	91	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   509	25	25	_level	Lnet/minecraft/server/level/ServerLevel;
    //   720	40	25	_livingEntity39	Lnet/minecraft/world/entity/LivingEntity;
    //   799	27	25	_level	Lnet/minecraft/server/level/ServerLevel;
    //   842	29	25	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1035	28	28	_livingEntity49	Lnet/minecraft/world/entity/LivingEntity;
    //   1079	28	29	_livingEntity50	Lnet/minecraft/world/entity/LivingEntity;
    //   1123	25	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   998	163	27	_livingEntity53	Lnet/minecraft/world/entity/LivingEntity;
    //   1214	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1176	77	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1518	20	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1443	95	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   1561	8	27	animatable	Lnet/mcreator/jujutsucraft/entity/DivineDogTotalityEntity;
    //   944	633	26	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   912	665	25	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1650	21	25	_setval	Z
    //   0	1694	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1694	1	x	D
    //   0	1694	3	y	D
    //   0	1694	5	z	D
    //   0	1694	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1685	8	logic_a	Z
    //   12	1682	9	logic_b	Z
    //   15	1679	10	player	Z
    //   18	1676	11	x_pos	D
    //   21	1673	13	y_pos	D
    //   24	1670	15	z_pos	D
    //   27	1667	17	yaw	D
    //   30	1664	19	picth	D
    //   33	1661	21	NUM_SUM	D
    //   36	1658	23	HP	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonDivineDogTotalityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */