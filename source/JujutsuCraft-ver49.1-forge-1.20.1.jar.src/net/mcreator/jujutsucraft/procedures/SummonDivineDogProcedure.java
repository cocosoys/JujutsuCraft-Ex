package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonDivineDogProcedure {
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
    //   60: instanceof net/minecraft/world/entity/player/Player
    //   63: ifne -> 114
    //   66: aload #7
    //   68: instanceof net/minecraft/world/entity/LivingEntity
    //   71: ifeq -> 114
    //   74: aload #7
    //   76: checkcast net/minecraft/world/entity/LivingEntity
    //   79: astore #25
    //   81: aload #25
    //   83: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   86: invokevirtual m_5776_ : ()Z
    //   89: ifne -> 114
    //   92: aload #25
    //   94: new net/minecraft/world/effect/MobEffectInstance
    //   97: dup
    //   98: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   101: bipush #10
    //   103: bipush #9
    //   105: iconst_0
    //   106: iconst_0
    //   107: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   110: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   113: pop
    //   114: aload #7
    //   116: invokevirtual m_146908_ : ()F
    //   119: f2d
    //   120: dstore #17
    //   122: aload #7
    //   124: invokevirtual m_146909_ : ()F
    //   127: f2d
    //   128: dstore #19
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
    //   766: goto -> 2288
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
    //   826: goto -> 2288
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
    //   899: aload #7
    //   901: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   904: ldc 'skill'
    //   906: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   909: ldc2_w 2.0
    //   912: drem
    //   913: dconst_1
    //   914: dcmpl
    //   915: ifne -> 1582
    //   918: aload_0
    //   919: instanceof net/minecraft/server/level/ServerLevel
    //   922: ifeq -> 1565
    //   925: aload_0
    //   926: checkcast net/minecraft/server/level/ServerLevel
    //   929: astore #25
    //   931: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.DIVINE_DOG_WHITE : Lnet/minecraftforge/registries/RegistryObject;
    //   934: invokevirtual get : ()Ljava/lang/Object;
    //   937: checkcast net/minecraft/world/entity/EntityType
    //   940: aload #25
    //   942: aconst_null
    //   943: aconst_null
    //   944: dload #11
    //   946: dload #13
    //   948: dload #15
    //   950: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   953: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   956: iconst_0
    //   957: iconst_0
    //   958: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   961: astore #26
    //   963: aload #26
    //   965: ifnull -> 1565
    //   968: aload #26
    //   970: aload_0
    //   971: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   976: invokeinterface m_188501_ : ()F
    //   981: ldc 360.0
    //   983: fmul
    //   984: invokevirtual m_146922_ : (F)V
    //   987: aload #26
    //   989: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   992: ldc 'OWNER_UUID'
    //   994: aload #7
    //   996: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   999: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1002: aload #26
    //   1004: instanceof net/minecraft/world/entity/LivingEntity
    //   1007: ifeq -> 1180
    //   1010: aload #26
    //   1012: checkcast net/minecraft/world/entity/LivingEntity
    //   1015: astore #27
    //   1017: aload #27
    //   1019: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1022: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1025: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1028: ifeq -> 1180
    //   1031: aload #27
    //   1033: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1036: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1039: aload #26
    //   1041: instanceof net/minecraft/world/entity/LivingEntity
    //   1044: ifeq -> 1082
    //   1047: aload #26
    //   1049: checkcast net/minecraft/world/entity/LivingEntity
    //   1052: astore #28
    //   1054: aload #28
    //   1056: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1059: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1062: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1065: ifeq -> 1082
    //   1068: aload #28
    //   1070: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1073: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1076: invokevirtual m_22115_ : ()D
    //   1079: goto -> 1083
    //   1082: dconst_0
    //   1083: aload #7
    //   1085: instanceof net/minecraft/world/entity/LivingEntity
    //   1088: ifeq -> 1126
    //   1091: aload #7
    //   1093: checkcast net/minecraft/world/entity/LivingEntity
    //   1096: astore #29
    //   1098: aload #29
    //   1100: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1103: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1106: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1109: ifeq -> 1126
    //   1112: aload #29
    //   1114: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1117: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1120: invokevirtual m_22115_ : ()D
    //   1123: goto -> 1127
    //   1126: dconst_0
    //   1127: aload #7
    //   1129: instanceof net/minecraft/world/entity/LivingEntity
    //   1132: ifeq -> 1167
    //   1135: aload #7
    //   1137: checkcast net/minecraft/world/entity/LivingEntity
    //   1140: astore #30
    //   1142: aload #30
    //   1144: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1147: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1150: ifeq -> 1167
    //   1153: aload #30
    //   1155: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1158: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1161: invokevirtual m_19564_ : ()I
    //   1164: goto -> 1168
    //   1167: iconst_0
    //   1168: iconst_3
    //   1169: imul
    //   1170: i2d
    //   1171: dadd
    //   1172: ldc2_w 0.5
    //   1175: dmul
    //   1176: dadd
    //   1177: invokevirtual m_22100_ : (D)V
    //   1180: aload #26
    //   1182: astore #27
    //   1184: aload #27
    //   1186: aload #7
    //   1188: invokevirtual m_146908_ : ()F
    //   1191: invokevirtual m_146922_ : (F)V
    //   1194: aload #27
    //   1196: aload #7
    //   1198: invokevirtual m_146909_ : ()F
    //   1201: invokevirtual m_146926_ : (F)V
    //   1204: aload #27
    //   1206: aload #27
    //   1208: invokevirtual m_146908_ : ()F
    //   1211: invokevirtual m_5618_ : (F)V
    //   1214: aload #27
    //   1216: aload #27
    //   1218: invokevirtual m_146908_ : ()F
    //   1221: invokevirtual m_5616_ : (F)V
    //   1224: aload #27
    //   1226: aload #27
    //   1228: invokevirtual m_146908_ : ()F
    //   1231: putfield f_19859_ : F
    //   1234: aload #27
    //   1236: aload #27
    //   1238: invokevirtual m_146909_ : ()F
    //   1241: putfield f_19860_ : F
    //   1244: aload #27
    //   1246: instanceof net/minecraft/world/entity/LivingEntity
    //   1249: ifeq -> 1279
    //   1252: aload #27
    //   1254: checkcast net/minecraft/world/entity/LivingEntity
    //   1257: astore #28
    //   1259: aload #28
    //   1261: aload #28
    //   1263: invokevirtual m_146908_ : ()F
    //   1266: putfield f_20884_ : F
    //   1269: aload #28
    //   1271: aload #28
    //   1273: invokevirtual m_146908_ : ()F
    //   1276: putfield f_20886_ : F
    //   1279: aload #26
    //   1281: instanceof net/minecraft/world/entity/LivingEntity
    //   1284: ifeq -> 1371
    //   1287: aload #26
    //   1289: checkcast net/minecraft/world/entity/LivingEntity
    //   1292: astore #27
    //   1294: aload #27
    //   1296: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1299: invokevirtual m_5776_ : ()Z
    //   1302: ifne -> 1371
    //   1305: aload #27
    //   1307: new net/minecraft/world/effect/MobEffectInstance
    //   1310: dup
    //   1311: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1314: ldc_w 2147483647
    //   1317: aload #7
    //   1319: instanceof net/minecraft/world/entity/LivingEntity
    //   1322: ifeq -> 1357
    //   1325: aload #7
    //   1327: checkcast net/minecraft/world/entity/LivingEntity
    //   1330: astore #28
    //   1332: aload #28
    //   1334: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1337: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1340: ifeq -> 1357
    //   1343: aload #28
    //   1345: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1348: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1351: invokevirtual m_19564_ : ()I
    //   1354: goto -> 1358
    //   1357: iconst_0
    //   1358: iconst_0
    //   1359: invokestatic max : (II)I
    //   1362: iconst_0
    //   1363: iconst_0
    //   1364: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1367: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1370: pop
    //   1371: aload #26
    //   1373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1376: ldc 'friend_num'
    //   1378: aload #7
    //   1380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1383: ldc 'friend_num'
    //   1385: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1388: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1391: aload #26
    //   1393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1396: ldc_w 'friend_num2'
    //   1399: aload #7
    //   1401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1404: ldc 'friend_num'
    //   1406: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1409: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1412: aload #26
    //   1414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1417: ldc_w 'friend_num_worker'
    //   1420: aload #7
    //   1422: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1425: ldc 'friend_num'
    //   1427: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1430: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1433: aload #26
    //   1435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1438: ldc_w 'Ambush'
    //   1441: iconst_1
    //   1442: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1445: aload #26
    //   1447: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1450: ldc_w 'Player'
    //   1453: aload #7
    //   1455: instanceof net/minecraft/world/entity/player/Player
    //   1458: ifne -> 1475
    //   1461: aload #7
    //   1463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1466: ldc_w 'Player'
    //   1469: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1472: ifeq -> 1479
    //   1475: iconst_1
    //   1476: goto -> 1480
    //   1479: iconst_0
    //   1480: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1483: aload #26
    //   1485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1488: ldc_w 'JujutsuSorcerer'
    //   1491: aload #7
    //   1493: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1496: ldc_w 'JujutsuSorcerer'
    //   1499: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1502: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1505: aload #26
    //   1507: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1510: ldc_w 'CurseUser'
    //   1513: aload #7
    //   1515: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1518: ldc_w 'CurseUser'
    //   1521: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1524: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1527: aload #7
    //   1529: instanceof net/minecraft/world/entity/player/Player
    //   1532: ifeq -> 1557
    //   1535: aload #26
    //   1537: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1540: ldc_w 'BaseCursePower'
    //   1543: aload #7
    //   1545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1548: ldc_w 'cnt10'
    //   1551: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1554: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1557: aload #25
    //   1559: aload #26
    //   1561: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1564: pop
    //   1565: aload #7
    //   1567: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1570: ldc_w 'TenShadowsTechnique1'
    //   1573: ldc2_w -1.0
    //   1576: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1579: goto -> 2243
    //   1582: aload_0
    //   1583: instanceof net/minecraft/server/level/ServerLevel
    //   1586: ifeq -> 2229
    //   1589: aload_0
    //   1590: checkcast net/minecraft/server/level/ServerLevel
    //   1593: astore #25
    //   1595: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.DIVINE_DOG_BLACK : Lnet/minecraftforge/registries/RegistryObject;
    //   1598: invokevirtual get : ()Ljava/lang/Object;
    //   1601: checkcast net/minecraft/world/entity/EntityType
    //   1604: aload #25
    //   1606: aconst_null
    //   1607: aconst_null
    //   1608: dload #11
    //   1610: dload #13
    //   1612: dload #15
    //   1614: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1617: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1620: iconst_0
    //   1621: iconst_0
    //   1622: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1625: astore #26
    //   1627: aload #26
    //   1629: ifnull -> 2229
    //   1632: aload #26
    //   1634: aload_0
    //   1635: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1640: invokeinterface m_188501_ : ()F
    //   1645: ldc 360.0
    //   1647: fmul
    //   1648: invokevirtual m_146922_ : (F)V
    //   1651: aload #26
    //   1653: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1656: ldc 'OWNER_UUID'
    //   1658: aload #7
    //   1660: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1663: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1666: aload #26
    //   1668: instanceof net/minecraft/world/entity/LivingEntity
    //   1671: ifeq -> 1844
    //   1674: aload #26
    //   1676: checkcast net/minecraft/world/entity/LivingEntity
    //   1679: astore #27
    //   1681: aload #27
    //   1683: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1686: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1689: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1692: ifeq -> 1844
    //   1695: aload #27
    //   1697: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1700: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1703: aload #26
    //   1705: instanceof net/minecraft/world/entity/LivingEntity
    //   1708: ifeq -> 1746
    //   1711: aload #26
    //   1713: checkcast net/minecraft/world/entity/LivingEntity
    //   1716: astore #28
    //   1718: aload #28
    //   1720: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1723: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1726: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1729: ifeq -> 1746
    //   1732: aload #28
    //   1734: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1737: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1740: invokevirtual m_22115_ : ()D
    //   1743: goto -> 1747
    //   1746: dconst_0
    //   1747: aload #7
    //   1749: instanceof net/minecraft/world/entity/LivingEntity
    //   1752: ifeq -> 1790
    //   1755: aload #7
    //   1757: checkcast net/minecraft/world/entity/LivingEntity
    //   1760: astore #29
    //   1762: aload #29
    //   1764: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1767: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1770: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1773: ifeq -> 1790
    //   1776: aload #29
    //   1778: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1781: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1784: invokevirtual m_22115_ : ()D
    //   1787: goto -> 1791
    //   1790: dconst_0
    //   1791: aload #7
    //   1793: instanceof net/minecraft/world/entity/LivingEntity
    //   1796: ifeq -> 1831
    //   1799: aload #7
    //   1801: checkcast net/minecraft/world/entity/LivingEntity
    //   1804: astore #30
    //   1806: aload #30
    //   1808: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1811: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1814: ifeq -> 1831
    //   1817: aload #30
    //   1819: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1822: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1825: invokevirtual m_19564_ : ()I
    //   1828: goto -> 1832
    //   1831: iconst_0
    //   1832: iconst_3
    //   1833: imul
    //   1834: i2d
    //   1835: dadd
    //   1836: ldc2_w 0.5
    //   1839: dmul
    //   1840: dadd
    //   1841: invokevirtual m_22100_ : (D)V
    //   1844: aload #26
    //   1846: astore #27
    //   1848: aload #27
    //   1850: aload #7
    //   1852: invokevirtual m_146908_ : ()F
    //   1855: invokevirtual m_146922_ : (F)V
    //   1858: aload #27
    //   1860: aload #7
    //   1862: invokevirtual m_146909_ : ()F
    //   1865: invokevirtual m_146926_ : (F)V
    //   1868: aload #27
    //   1870: aload #27
    //   1872: invokevirtual m_146908_ : ()F
    //   1875: invokevirtual m_5618_ : (F)V
    //   1878: aload #27
    //   1880: aload #27
    //   1882: invokevirtual m_146908_ : ()F
    //   1885: invokevirtual m_5616_ : (F)V
    //   1888: aload #27
    //   1890: aload #27
    //   1892: invokevirtual m_146908_ : ()F
    //   1895: putfield f_19859_ : F
    //   1898: aload #27
    //   1900: aload #27
    //   1902: invokevirtual m_146909_ : ()F
    //   1905: putfield f_19860_ : F
    //   1908: aload #27
    //   1910: instanceof net/minecraft/world/entity/LivingEntity
    //   1913: ifeq -> 1943
    //   1916: aload #27
    //   1918: checkcast net/minecraft/world/entity/LivingEntity
    //   1921: astore #28
    //   1923: aload #28
    //   1925: aload #28
    //   1927: invokevirtual m_146908_ : ()F
    //   1930: putfield f_20884_ : F
    //   1933: aload #28
    //   1935: aload #28
    //   1937: invokevirtual m_146908_ : ()F
    //   1940: putfield f_20886_ : F
    //   1943: aload #26
    //   1945: instanceof net/minecraft/world/entity/LivingEntity
    //   1948: ifeq -> 2035
    //   1951: aload #26
    //   1953: checkcast net/minecraft/world/entity/LivingEntity
    //   1956: astore #27
    //   1958: aload #27
    //   1960: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1963: invokevirtual m_5776_ : ()Z
    //   1966: ifne -> 2035
    //   1969: aload #27
    //   1971: new net/minecraft/world/effect/MobEffectInstance
    //   1974: dup
    //   1975: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1978: ldc_w 2147483647
    //   1981: aload #7
    //   1983: instanceof net/minecraft/world/entity/LivingEntity
    //   1986: ifeq -> 2021
    //   1989: aload #7
    //   1991: checkcast net/minecraft/world/entity/LivingEntity
    //   1994: astore #28
    //   1996: aload #28
    //   1998: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2001: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2004: ifeq -> 2021
    //   2007: aload #28
    //   2009: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2012: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2015: invokevirtual m_19564_ : ()I
    //   2018: goto -> 2022
    //   2021: iconst_0
    //   2022: iconst_0
    //   2023: invokestatic max : (II)I
    //   2026: iconst_0
    //   2027: iconst_0
    //   2028: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2031: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2034: pop
    //   2035: aload #26
    //   2037: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2040: ldc 'friend_num'
    //   2042: aload #7
    //   2044: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2047: ldc 'friend_num'
    //   2049: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2052: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2055: aload #26
    //   2057: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2060: ldc_w 'friend_num2'
    //   2063: aload #7
    //   2065: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2068: ldc 'friend_num'
    //   2070: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2073: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2076: aload #26
    //   2078: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2081: ldc_w 'friend_num_worker'
    //   2084: aload #7
    //   2086: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2089: ldc 'friend_num'
    //   2091: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2094: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2097: aload #26
    //   2099: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2102: ldc_w 'Ambush'
    //   2105: iconst_1
    //   2106: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2109: aload #26
    //   2111: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2114: ldc_w 'Player'
    //   2117: aload #7
    //   2119: instanceof net/minecraft/world/entity/player/Player
    //   2122: ifne -> 2139
    //   2125: aload #7
    //   2127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2130: ldc_w 'Player'
    //   2133: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2136: ifeq -> 2143
    //   2139: iconst_1
    //   2140: goto -> 2144
    //   2143: iconst_0
    //   2144: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2147: aload #26
    //   2149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2152: ldc_w 'JujutsuSorcerer'
    //   2155: aload #7
    //   2157: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2160: ldc_w 'JujutsuSorcerer'
    //   2163: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2166: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2169: aload #26
    //   2171: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2174: ldc_w 'CurseUser'
    //   2177: aload #7
    //   2179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2182: ldc_w 'CurseUser'
    //   2185: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2188: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2191: aload #7
    //   2193: instanceof net/minecraft/world/entity/player/Player
    //   2196: ifeq -> 2221
    //   2199: aload #26
    //   2201: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2204: ldc_w 'BaseCursePower'
    //   2207: aload #7
    //   2209: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2212: ldc_w 'cnt10'
    //   2215: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2218: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2221: aload #25
    //   2223: aload #26
    //   2225: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2228: pop
    //   2229: aload #7
    //   2231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2234: ldc_w 'TenShadowsTechnique2'
    //   2237: ldc2_w -1.0
    //   2240: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2243: iconst_1
    //   2244: istore #25
    //   2246: aload #7
    //   2248: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2251: aconst_null
    //   2252: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2255: iload #25
    //   2257: aload #7
    //   2259: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   2264: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   2267: aload_0
    //   2268: dload_1
    //   2269: dload_3
    //   2270: dload #5
    //   2272: aload #7
    //   2274: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2277: aload #7
    //   2279: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2282: ldc 'skill'
    //   2284: dconst_0
    //   2285: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2288: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 5
    //   #23	-> 6
    //   #24	-> 9
    //   #25	-> 12
    //   #26	-> 15
    //   #27	-> 18
    //   #28	-> 21
    //   #29	-> 24
    //   #30	-> 27
    //   #31	-> 30
    //   #32	-> 33
    //   #33	-> 36
    //   #34	-> 58
    //   #35	-> 66
    //   #36	-> 92
    //   #38	-> 114
    //   #39	-> 122
    //   #40	-> 130
    //   #41	-> 145
    //   #42	-> 155
    //   #43	-> 166
    //   #44	-> 177
    //   #46	-> 189
    //   #47	-> 193
    //   #48	-> 201
    //   #49	-> 207
    //   #50	-> 217
    //   #51	-> 227
    //   #52	-> 237
    //   #53	-> 247
    //   #54	-> 262
    //   #55	-> 272
    //   #58	-> 282
    //   #59	-> 304
    //   #60	-> 326
    //   #62	-> 348
    //   #63	-> 352
    //   #64	-> 360
    //   #65	-> 368
    //   #66	-> 378
    //   #67	-> 388
    //   #68	-> 398
    //   #69	-> 408
    //   #70	-> 423
    //   #71	-> 433
    //   #75	-> 443
    //   #76	-> 455
    //   #77	-> 467
    //   #78	-> 479
    //   #79	-> 496
    //   #80	-> 509
    //   #81	-> 534
    //   #82	-> 579
    //   #81	-> 598
    //   #82	-> 606
    //   #83	-> 612
    //   #84	-> 643
    //   #85	-> 674
    //   #87	-> 705
    //   #88	-> 740
    //   #89	-> 760
    //   #90	-> 769
    //   #91	-> 786
    //   #92	-> 799
    //   #94	-> 829
    //   #95	-> 842
    //   #96	-> 871
    //   #97	-> 886
    //   #99	-> 899
    //   #100	-> 918
    //   #101	-> 931
    //   #102	-> 963
    //   #103	-> 968
    //   #104	-> 987
    //   #105	-> 1002
    //   #106	-> 1031
    //   #107	-> 1039
    //   #108	-> 1083
    //   #109	-> 1127
    //   #106	-> 1177
    //   #111	-> 1180
    //   #112	-> 1184
    //   #113	-> 1194
    //   #114	-> 1204
    //   #115	-> 1214
    //   #116	-> 1224
    //   #117	-> 1234
    //   #118	-> 1244
    //   #119	-> 1259
    //   #120	-> 1269
    //   #123	-> 1279
    //   #124	-> 1305
    //   #125	-> 1317
    //   #124	-> 1367
    //   #126	-> 1371
    //   #127	-> 1391
    //   #128	-> 1412
    //   #129	-> 1433
    //   #130	-> 1445
    //   #131	-> 1483
    //   #132	-> 1505
    //   #133	-> 1527
    //   #134	-> 1535
    //   #136	-> 1557
    //   #139	-> 1565
    //   #141	-> 1582
    //   #142	-> 1595
    //   #143	-> 1627
    //   #144	-> 1632
    //   #145	-> 1651
    //   #146	-> 1666
    //   #147	-> 1695
    //   #148	-> 1703
    //   #149	-> 1747
    //   #150	-> 1791
    //   #147	-> 1841
    //   #152	-> 1844
    //   #153	-> 1848
    //   #154	-> 1858
    //   #155	-> 1868
    //   #156	-> 1878
    //   #157	-> 1888
    //   #158	-> 1898
    //   #159	-> 1908
    //   #160	-> 1923
    //   #161	-> 1933
    //   #164	-> 1943
    //   #165	-> 1969
    //   #166	-> 1981
    //   #165	-> 2031
    //   #167	-> 2035
    //   #168	-> 2055
    //   #169	-> 2076
    //   #170	-> 2097
    //   #171	-> 2109
    //   #172	-> 2147
    //   #173	-> 2169
    //   #174	-> 2191
    //   #175	-> 2199
    //   #177	-> 2221
    //   #180	-> 2229
    //   #183	-> 2243
    //   #184	-> 2246
    //   #189	-> 2267
    //   #190	-> 2277
    //   #192	-> 2288
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   81	33	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   262	20	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   193	89	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   423	20	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   352	91	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   509	25	25	_level	Lnet/minecraft/server/level/ServerLevel;
    //   720	40	25	_livingEntity39	Lnet/minecraft/world/entity/LivingEntity;
    //   799	27	25	_level	Lnet/minecraft/server/level/ServerLevel;
    //   842	29	25	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1054	28	28	_livingEntity50	Lnet/minecraft/world/entity/LivingEntity;
    //   1098	28	29	_livingEntity51	Lnet/minecraft/world/entity/LivingEntity;
    //   1142	25	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1017	163	27	_livingEntity54	Lnet/minecraft/world/entity/LivingEntity;
    //   1259	20	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1184	95	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   1332	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1294	77	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   963	602	26	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   931	634	25	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1718	28	28	_livingEntity93	Lnet/minecraft/world/entity/LivingEntity;
    //   1762	28	29	_livingEntity94	Lnet/minecraft/world/entity/LivingEntity;
    //   1806	25	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1681	163	27	_livingEntity97	Lnet/minecraft/world/entity/LivingEntity;
    //   1923	20	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1848	95	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   1996	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1958	77	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1627	602	26	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1595	634	25	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2246	21	25	_setval	Z
    //   0	2289	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2289	1	x	D
    //   0	2289	3	y	D
    //   0	2289	5	z	D
    //   0	2289	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2280	8	logic_a	Z
    //   12	2277	9	logic_b	Z
    //   15	2274	10	player	Z
    //   18	2271	11	x_pos	D
    //   21	2268	13	y_pos	D
    //   24	2265	15	z_pos	D
    //   27	2262	17	yaw	D
    //   30	2259	19	picth	D
    //   33	2256	21	NUM_SUM	D
    //   36	2253	23	HP	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonDivineDogProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */