package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonToadProcedure {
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
    //   21: dconst_0
    //   22: dstore #18
    //   24: iconst_0
    //   25: istore #20
    //   27: iconst_0
    //   28: istore #21
    //   30: iconst_0
    //   31: istore #22
    //   33: aload #7
    //   35: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   38: ldc 'cnt1'
    //   40: aload #7
    //   42: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   45: ldc 'cnt1'
    //   47: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   50: dconst_1
    //   51: dadd
    //   52: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   55: aload #7
    //   57: invokevirtual m_146908_ : ()F
    //   60: f2d
    //   61: dstore #14
    //   63: aload #7
    //   65: invokevirtual m_146909_ : ()F
    //   68: f2d
    //   69: dstore #16
    //   71: aload #7
    //   73: instanceof net/minecraft/world/entity/player/Player
    //   76: ifne -> 127
    //   79: aload #7
    //   81: instanceof net/minecraft/world/entity/LivingEntity
    //   84: ifeq -> 127
    //   87: aload #7
    //   89: checkcast net/minecraft/world/entity/LivingEntity
    //   92: astore #23
    //   94: aload #23
    //   96: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   99: invokevirtual m_5776_ : ()Z
    //   102: ifne -> 127
    //   105: aload #23
    //   107: new net/minecraft/world/effect/MobEffectInstance
    //   110: dup
    //   111: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   114: bipush #10
    //   116: bipush #9
    //   118: iconst_0
    //   119: iconst_0
    //   120: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   123: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   126: pop
    //   127: aload #7
    //   129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   132: ldc 'cnt1'
    //   134: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   137: dconst_1
    //   138: dcmpl
    //   139: ifne -> 440
    //   142: aload_0
    //   143: dload_1
    //   144: dload_3
    //   145: dload #5
    //   147: aload #7
    //   149: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   152: aload #7
    //   154: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   157: ldc 'x_pos'
    //   159: dload_1
    //   160: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   163: aload #7
    //   165: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   168: ldc 'y_pos'
    //   170: dload_3
    //   171: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   174: aload #7
    //   176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   179: ldc 'z_pos'
    //   181: dload #5
    //   183: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   186: aload #7
    //   188: astore #23
    //   190: aload #23
    //   192: dload #14
    //   194: d2f
    //   195: invokevirtual m_146922_ : (F)V
    //   198: aload #23
    //   200: fconst_0
    //   201: invokevirtual m_146926_ : (F)V
    //   204: aload #23
    //   206: aload #23
    //   208: invokevirtual m_146908_ : ()F
    //   211: invokevirtual m_5618_ : (F)V
    //   214: aload #23
    //   216: aload #23
    //   218: invokevirtual m_146908_ : ()F
    //   221: invokevirtual m_5616_ : (F)V
    //   224: aload #23
    //   226: aload #23
    //   228: invokevirtual m_146908_ : ()F
    //   231: putfield f_19859_ : F
    //   234: aload #23
    //   236: aload #23
    //   238: invokevirtual m_146909_ : ()F
    //   241: putfield f_19860_ : F
    //   244: aload #23
    //   246: instanceof net/minecraft/world/entity/LivingEntity
    //   249: ifeq -> 279
    //   252: aload #23
    //   254: checkcast net/minecraft/world/entity/LivingEntity
    //   257: astore #24
    //   259: aload #24
    //   261: aload #24
    //   263: invokevirtual m_146908_ : ()F
    //   266: putfield f_20884_ : F
    //   269: aload #24
    //   271: aload #24
    //   273: invokevirtual m_146908_ : ()F
    //   276: putfield f_20886_ : F
    //   279: aload #7
    //   281: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   284: ldc 'x_power'
    //   286: aload #7
    //   288: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   291: getfield f_82479_ : D
    //   294: ldc2_w 0.5
    //   297: dmul
    //   298: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   301: aload #7
    //   303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   306: ldc 'y_power'
    //   308: aload #7
    //   310: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   313: getfield f_82480_ : D
    //   316: ldc2_w 0.5
    //   319: dmul
    //   320: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   323: aload #7
    //   325: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   328: ldc 'z_power'
    //   330: aload #7
    //   332: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   335: getfield f_82481_ : D
    //   338: ldc2_w 0.5
    //   341: dmul
    //   342: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   345: aload #7
    //   347: astore #23
    //   349: aload #23
    //   351: dload #14
    //   353: d2f
    //   354: invokevirtual m_146922_ : (F)V
    //   357: aload #23
    //   359: dload #16
    //   361: d2f
    //   362: invokevirtual m_146926_ : (F)V
    //   365: aload #23
    //   367: aload #23
    //   369: invokevirtual m_146908_ : ()F
    //   372: invokevirtual m_5618_ : (F)V
    //   375: aload #23
    //   377: aload #23
    //   379: invokevirtual m_146908_ : ()F
    //   382: invokevirtual m_5616_ : (F)V
    //   385: aload #23
    //   387: aload #23
    //   389: invokevirtual m_146908_ : ()F
    //   392: putfield f_19859_ : F
    //   395: aload #23
    //   397: aload #23
    //   399: invokevirtual m_146909_ : ()F
    //   402: putfield f_19860_ : F
    //   405: aload #23
    //   407: instanceof net/minecraft/world/entity/LivingEntity
    //   410: ifeq -> 440
    //   413: aload #23
    //   415: checkcast net/minecraft/world/entity/LivingEntity
    //   418: astore #24
    //   420: aload #24
    //   422: aload #24
    //   424: invokevirtual m_146908_ : ()F
    //   427: putfield f_20884_ : F
    //   430: aload #24
    //   432: aload #24
    //   434: invokevirtual m_146908_ : ()F
    //   437: putfield f_20886_ : F
    //   440: aload #7
    //   442: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   445: ldc 'x_pos'
    //   447: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   450: dstore #8
    //   452: aload #7
    //   454: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   457: ldc 'y_pos'
    //   459: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   462: dstore #10
    //   464: aload #7
    //   466: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   469: ldc 'z_pos'
    //   471: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   474: dstore #12
    //   476: aload #7
    //   478: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   481: ldc 'cnt1'
    //   483: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   486: ldc2_w 10.0
    //   489: dcmpg
    //   490: ifge -> 766
    //   493: aload_0
    //   494: instanceof net/minecraft/server/level/ServerLevel
    //   497: ifeq -> 531
    //   500: aload_0
    //   501: checkcast net/minecraft/server/level/ServerLevel
    //   504: astore #23
    //   506: aload #23
    //   508: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   511: dload #8
    //   513: dload #10
    //   515: dload #12
    //   517: bipush #60
    //   519: ldc2_w 0.5
    //   522: dconst_0
    //   523: ldc2_w 0.5
    //   526: dconst_0
    //   527: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   530: pop
    //   531: aload_0
    //   532: aload #7
    //   534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   537: ldc 'x_pos'
    //   539: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   542: aload #7
    //   544: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   547: ldc 'x_power'
    //   549: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   552: dadd
    //   553: aload #7
    //   555: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   558: ldc 'y_pos'
    //   560: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   563: aload #7
    //   565: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   568: ldc 'y_power'
    //   570: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   573: dadd
    //   574: aload #7
    //   576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   579: ldc 'z_pos'
    //   581: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   584: aload #7
    //   586: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   589: ldc 'z_power'
    //   591: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   594: dadd
    //   595: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   598: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   603: invokevirtual m_60815_ : ()Z
    //   606: ifne -> 702
    //   609: aload #7
    //   611: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   614: ldc 'x_pos'
    //   616: aload #7
    //   618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   621: ldc 'x_pos'
    //   623: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   626: aload #7
    //   628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   631: ldc 'x_power'
    //   633: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   636: dadd
    //   637: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   640: aload #7
    //   642: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   645: ldc 'y_pos'
    //   647: aload #7
    //   649: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   652: ldc 'y_pos'
    //   654: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   657: aload #7
    //   659: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   662: ldc 'y_power'
    //   664: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   667: dadd
    //   668: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   671: aload #7
    //   673: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   676: ldc 'z_pos'
    //   678: aload #7
    //   680: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   683: ldc 'z_pos'
    //   685: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   688: aload #7
    //   690: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   693: ldc 'z_power'
    //   695: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   698: dadd
    //   699: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   702: aload #7
    //   704: instanceof net/minecraft/world/entity/LivingEntity
    //   707: ifeq -> 757
    //   710: aload #7
    //   712: checkcast net/minecraft/world/entity/LivingEntity
    //   715: astore #23
    //   717: aload #23
    //   719: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   722: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   725: invokevirtual get : ()Ljava/lang/Object;
    //   728: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   731: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   734: ifeq -> 757
    //   737: aload #23
    //   739: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   742: invokevirtual get : ()Ljava/lang/Object;
    //   745: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   748: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   751: ldc2_w 20.0
    //   754: invokevirtual m_22100_ : (D)V
    //   757: aload_0
    //   758: aload #7
    //   760: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   763: goto -> 1736
    //   766: aload #7
    //   768: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   771: ldc 'cnt1'
    //   773: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   776: ldc2_w 15.0
    //   779: dcmpg
    //   780: ifge -> 826
    //   783: aload_0
    //   784: instanceof net/minecraft/server/level/ServerLevel
    //   787: ifeq -> 823
    //   790: aload_0
    //   791: checkcast net/minecraft/server/level/ServerLevel
    //   794: astore #23
    //   796: aload #23
    //   798: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   801: dload #8
    //   803: dload #10
    //   805: dload #12
    //   807: bipush #60
    //   809: ldc2_w 0.5
    //   812: ldc2_w 0.5
    //   815: ldc2_w 0.5
    //   818: dconst_0
    //   819: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   822: pop
    //   823: goto -> 1736
    //   826: aload #7
    //   828: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   831: ldc 'cnt1'
    //   833: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   836: ldc2_w 15.0
    //   839: dcmpl
    //   840: ifne -> 1707
    //   843: aload_0
    //   844: instanceof net/minecraft/server/level/ServerLevel
    //   847: ifeq -> 885
    //   850: aload_0
    //   851: checkcast net/minecraft/server/level/ServerLevel
    //   854: astore #23
    //   856: aload #23
    //   858: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   861: dload #8
    //   863: dload #10
    //   865: dload #12
    //   867: bipush #60
    //   869: ldc2_w 0.5
    //   872: ldc2_w 0.5
    //   875: ldc2_w 0.5
    //   878: ldc2_w 0.25
    //   881: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   884: pop
    //   885: aload #7
    //   887: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   890: ldc 'friend_num'
    //   892: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   895: dconst_0
    //   896: dcmpl
    //   897: ifne -> 913
    //   900: aload #7
    //   902: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   905: ldc 'friend_num'
    //   907: invokestatic random : ()D
    //   910: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   913: aload_0
    //   914: instanceof net/minecraft/server/level/ServerLevel
    //   917: ifeq -> 1656
    //   920: aload_0
    //   921: checkcast net/minecraft/server/level/ServerLevel
    //   924: astore #23
    //   926: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.TOAD : Lnet/minecraftforge/registries/RegistryObject;
    //   929: invokevirtual get : ()Ljava/lang/Object;
    //   932: checkcast net/minecraft/world/entity/EntityType
    //   935: aload #23
    //   937: aconst_null
    //   938: aconst_null
    //   939: dload #8
    //   941: dload #10
    //   943: dload #12
    //   945: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   948: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   951: iconst_0
    //   952: iconst_0
    //   953: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   956: astore #24
    //   958: aload #24
    //   960: ifnull -> 1656
    //   963: aload #24
    //   965: aload_0
    //   966: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   971: invokeinterface m_188501_ : ()F
    //   976: ldc 360.0
    //   978: fmul
    //   979: invokevirtual m_146922_ : (F)V
    //   982: aload #24
    //   984: astore #25
    //   986: aload #25
    //   988: aload #7
    //   990: invokevirtual m_146908_ : ()F
    //   993: invokevirtual m_146922_ : (F)V
    //   996: aload #25
    //   998: aload #7
    //   1000: invokevirtual m_146909_ : ()F
    //   1003: invokevirtual m_146926_ : (F)V
    //   1006: aload #25
    //   1008: aload #25
    //   1010: invokevirtual m_146908_ : ()F
    //   1013: invokevirtual m_5618_ : (F)V
    //   1016: aload #25
    //   1018: aload #25
    //   1020: invokevirtual m_146908_ : ()F
    //   1023: invokevirtual m_5616_ : (F)V
    //   1026: aload #25
    //   1028: aload #25
    //   1030: invokevirtual m_146908_ : ()F
    //   1033: putfield f_19859_ : F
    //   1036: aload #25
    //   1038: aload #25
    //   1040: invokevirtual m_146909_ : ()F
    //   1043: putfield f_19860_ : F
    //   1046: aload #25
    //   1048: instanceof net/minecraft/world/entity/LivingEntity
    //   1051: ifeq -> 1081
    //   1054: aload #25
    //   1056: checkcast net/minecraft/world/entity/LivingEntity
    //   1059: astore #26
    //   1061: aload #26
    //   1063: aload #26
    //   1065: invokevirtual m_146908_ : ()F
    //   1068: putfield f_20884_ : F
    //   1071: aload #26
    //   1073: aload #26
    //   1075: invokevirtual m_146908_ : ()F
    //   1078: putfield f_20886_ : F
    //   1081: aload #24
    //   1083: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1086: ldc 'OWNER_UUID'
    //   1088: aload #7
    //   1090: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1093: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1096: aload #24
    //   1098: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1101: ldc_w 'friend_num2'
    //   1104: aload #7
    //   1106: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1109: ldc 'friend_num'
    //   1111: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1114: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1117: aload #24
    //   1119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1122: ldc_w 'friend_num_worker'
    //   1125: aload #7
    //   1127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1130: ldc 'friend_num'
    //   1132: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1135: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1138: aload #7
    //   1140: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1143: ldc_w 'TenShadowsTechnique6'
    //   1146: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1149: dconst_1
    //   1150: dcmpl
    //   1151: ifeq -> 1215
    //   1154: aload #7
    //   1156: instanceof net/minecraft/server/level/ServerPlayer
    //   1159: ifeq -> 1602
    //   1162: aload #7
    //   1164: checkcast net/minecraft/server/level/ServerPlayer
    //   1167: astore #25
    //   1169: aload #25
    //   1171: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1174: instanceof net/minecraft/server/level/ServerLevel
    //   1177: ifeq -> 1602
    //   1180: aload #25
    //   1182: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1185: aload #25
    //   1187: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1190: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1193: new net/minecraft/resources/ResourceLocation
    //   1196: dup
    //   1197: ldc_w 'jujutsucraft:skill_toad'
    //   1200: invokespecial <init> : (Ljava/lang/String;)V
    //   1203: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1206: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1209: invokevirtual m_8193_ : ()Z
    //   1212: ifeq -> 1602
    //   1215: aload #24
    //   1217: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1220: ldc 'friend_num'
    //   1222: aload #7
    //   1224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1227: ldc 'friend_num'
    //   1229: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1232: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1235: aload #24
    //   1237: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1240: ldc_w 'Ambush'
    //   1243: iconst_1
    //   1244: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1247: aload #24
    //   1249: instanceof net/minecraft/world/entity/LivingEntity
    //   1252: ifeq -> 1425
    //   1255: aload #24
    //   1257: checkcast net/minecraft/world/entity/LivingEntity
    //   1260: astore #26
    //   1262: aload #26
    //   1264: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1267: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1270: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1273: ifeq -> 1425
    //   1276: aload #26
    //   1278: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1281: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1284: aload #24
    //   1286: instanceof net/minecraft/world/entity/LivingEntity
    //   1289: ifeq -> 1327
    //   1292: aload #24
    //   1294: checkcast net/minecraft/world/entity/LivingEntity
    //   1297: astore #27
    //   1299: aload #27
    //   1301: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1304: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1307: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1310: ifeq -> 1327
    //   1313: aload #27
    //   1315: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1318: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1321: invokevirtual m_22115_ : ()D
    //   1324: goto -> 1328
    //   1327: dconst_0
    //   1328: aload #7
    //   1330: instanceof net/minecraft/world/entity/LivingEntity
    //   1333: ifeq -> 1371
    //   1336: aload #7
    //   1338: checkcast net/minecraft/world/entity/LivingEntity
    //   1341: astore #28
    //   1343: aload #28
    //   1345: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1348: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1351: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1354: ifeq -> 1371
    //   1357: aload #28
    //   1359: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1362: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1365: invokevirtual m_22115_ : ()D
    //   1368: goto -> 1372
    //   1371: dconst_0
    //   1372: aload #7
    //   1374: instanceof net/minecraft/world/entity/LivingEntity
    //   1377: ifeq -> 1412
    //   1380: aload #7
    //   1382: checkcast net/minecraft/world/entity/LivingEntity
    //   1385: astore #29
    //   1387: aload #29
    //   1389: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1392: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1395: ifeq -> 1412
    //   1398: aload #29
    //   1400: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1403: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1406: invokevirtual m_19564_ : ()I
    //   1409: goto -> 1413
    //   1412: iconst_0
    //   1413: iconst_3
    //   1414: imul
    //   1415: i2d
    //   1416: dadd
    //   1417: ldc2_w 0.5
    //   1420: dmul
    //   1421: dadd
    //   1422: invokevirtual m_22100_ : (D)V
    //   1425: aload #24
    //   1427: instanceof net/minecraft/world/entity/LivingEntity
    //   1430: ifeq -> 1517
    //   1433: aload #24
    //   1435: checkcast net/minecraft/world/entity/LivingEntity
    //   1438: astore #26
    //   1440: aload #26
    //   1442: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1445: invokevirtual m_5776_ : ()Z
    //   1448: ifne -> 1517
    //   1451: aload #26
    //   1453: new net/minecraft/world/effect/MobEffectInstance
    //   1456: dup
    //   1457: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1460: ldc_w 2147483647
    //   1463: aload #7
    //   1465: instanceof net/minecraft/world/entity/LivingEntity
    //   1468: ifeq -> 1503
    //   1471: aload #7
    //   1473: checkcast net/minecraft/world/entity/LivingEntity
    //   1476: astore #27
    //   1478: aload #27
    //   1480: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1483: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1486: ifeq -> 1503
    //   1489: aload #27
    //   1491: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1494: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1497: invokevirtual m_19564_ : ()I
    //   1500: goto -> 1504
    //   1503: iconst_0
    //   1504: iconst_1
    //   1505: invokestatic max : (II)I
    //   1508: iconst_0
    //   1509: iconst_0
    //   1510: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1513: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1516: pop
    //   1517: aload #24
    //   1519: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1522: ldc_w 'Player'
    //   1525: aload #7
    //   1527: instanceof net/minecraft/world/entity/player/Player
    //   1530: ifne -> 1547
    //   1533: aload #7
    //   1535: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1538: ldc_w 'Player'
    //   1541: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1544: ifeq -> 1551
    //   1547: iconst_1
    //   1548: goto -> 1552
    //   1551: iconst_0
    //   1552: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1555: aload #24
    //   1557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1560: ldc_w 'JujutsuSorcerer'
    //   1563: aload #7
    //   1565: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1568: ldc_w 'JujutsuSorcerer'
    //   1571: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1574: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1577: aload #24
    //   1579: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1582: ldc_w 'CurseUser'
    //   1585: aload #7
    //   1587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1590: ldc_w 'CurseUser'
    //   1593: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1596: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1599: goto -> 1618
    //   1602: aload #24
    //   1604: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1607: ldc_w 'TARGET_UUID'
    //   1610: aload #7
    //   1612: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1615: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1618: aload #7
    //   1620: instanceof net/minecraft/world/entity/player/Player
    //   1623: ifeq -> 1648
    //   1626: aload #24
    //   1628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1631: ldc_w 'BaseCursePower'
    //   1634: aload #7
    //   1636: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1639: ldc_w 'cnt10'
    //   1642: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1645: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1648: aload #23
    //   1650: aload #24
    //   1652: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1655: pop
    //   1656: aload #7
    //   1658: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1661: ldc_w 'TenShadowsTechnique6'
    //   1664: ldc2_w -1.0
    //   1667: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1670: iconst_1
    //   1671: istore #23
    //   1673: aload #7
    //   1675: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1678: aconst_null
    //   1679: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1682: iload #23
    //   1684: aload #7
    //   1686: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1691: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1694: aload_0
    //   1695: dload_1
    //   1696: dload_3
    //   1697: dload #5
    //   1699: aload #7
    //   1701: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1704: goto -> 1736
    //   1707: aload #7
    //   1709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1712: ldc 'cnt1'
    //   1714: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1717: ldc2_w 25.0
    //   1720: dcmpl
    //   1721: ifle -> 1736
    //   1724: aload #7
    //   1726: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1729: ldc_w 'skill'
    //   1732: dconst_0
    //   1733: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1736: return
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
    //   #35	-> 55
    //   #36	-> 63
    //   #37	-> 71
    //   #38	-> 79
    //   #39	-> 105
    //   #41	-> 127
    //   #42	-> 142
    //   #43	-> 152
    //   #44	-> 163
    //   #45	-> 174
    //   #47	-> 186
    //   #48	-> 190
    //   #49	-> 198
    //   #50	-> 204
    //   #51	-> 214
    //   #52	-> 224
    //   #53	-> 234
    //   #54	-> 244
    //   #55	-> 259
    //   #56	-> 269
    //   #59	-> 279
    //   #60	-> 301
    //   #61	-> 323
    //   #63	-> 345
    //   #64	-> 349
    //   #65	-> 357
    //   #66	-> 365
    //   #67	-> 375
    //   #68	-> 385
    //   #69	-> 395
    //   #70	-> 405
    //   #71	-> 420
    //   #72	-> 430
    //   #76	-> 440
    //   #77	-> 452
    //   #78	-> 464
    //   #79	-> 476
    //   #80	-> 493
    //   #81	-> 506
    //   #82	-> 531
    //   #83	-> 576
    //   #82	-> 595
    //   #83	-> 603
    //   #84	-> 609
    //   #85	-> 640
    //   #86	-> 671
    //   #88	-> 702
    //   #89	-> 737
    //   #90	-> 757
    //   #91	-> 766
    //   #92	-> 783
    //   #93	-> 796
    //   #94	-> 826
    //   #95	-> 843
    //   #96	-> 856
    //   #97	-> 885
    //   #98	-> 900
    //   #100	-> 913
    //   #101	-> 926
    //   #102	-> 958
    //   #103	-> 963
    //   #105	-> 982
    //   #106	-> 986
    //   #107	-> 996
    //   #108	-> 1006
    //   #109	-> 1016
    //   #110	-> 1026
    //   #111	-> 1036
    //   #112	-> 1046
    //   #113	-> 1061
    //   #114	-> 1071
    //   #117	-> 1081
    //   #118	-> 1096
    //   #119	-> 1117
    //   #120	-> 1138
    //   #121	-> 1182
    //   #122	-> 1215
    //   #123	-> 1235
    //   #124	-> 1247
    //   #125	-> 1276
    //   #126	-> 1284
    //   #127	-> 1328
    //   #128	-> 1372
    //   #125	-> 1422
    //   #129	-> 1425
    //   #130	-> 1451
    //   #131	-> 1463
    //   #130	-> 1513
    //   #132	-> 1517
    //   #133	-> 1555
    //   #134	-> 1577
    //   #136	-> 1602
    //   #138	-> 1618
    //   #139	-> 1626
    //   #141	-> 1648
    //   #144	-> 1656
    //   #146	-> 1670
    //   #147	-> 1673
    //   #152	-> 1694
    //   #154	-> 1707
    //   #155	-> 1724
    //   #158	-> 1736
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   94	33	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   259	20	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   190	89	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   420	20	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   349	91	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   506	25	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   717	40	23	_livingEntity39	Lnet/minecraft/world/entity/LivingEntity;
    //   796	27	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   856	29	23	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1061	20	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   986	95	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   1169	46	25	_plr60	Lnet/minecraft/server/level/ServerPlayer;
    //   1299	28	27	_livingEntity67	Lnet/minecraft/world/entity/LivingEntity;
    //   1343	28	28	_livingEntity68	Lnet/minecraft/world/entity/LivingEntity;
    //   1387	25	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1262	163	26	_livingEntity71	Lnet/minecraft/world/entity/LivingEntity;
    //   1478	25	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1440	77	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   958	698	24	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   926	730	23	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1673	21	23	_setval	Z
    //   0	1737	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1737	1	x	D
    //   0	1737	3	y	D
    //   0	1737	5	z	D
    //   0	1737	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1728	8	x_pos	D
    //   12	1725	10	y_pos	D
    //   15	1722	12	z_pos	D
    //   18	1719	14	yaw	D
    //   21	1716	16	picth	D
    //   24	1713	18	NUM_SUM	D
    //   27	1710	20	logic_a	Z
    //   30	1707	21	logic_b	Z
    //   33	1704	22	player	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonToadProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */