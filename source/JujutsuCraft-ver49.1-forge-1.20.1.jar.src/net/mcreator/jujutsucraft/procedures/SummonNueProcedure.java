package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonNueProcedure {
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
    //   30: dconst_0
    //   31: dstore #22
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
    //   57: instanceof net/minecraft/world/entity/player/Player
    //   60: ifne -> 111
    //   63: aload #7
    //   65: instanceof net/minecraft/world/entity/LivingEntity
    //   68: ifeq -> 111
    //   71: aload #7
    //   73: checkcast net/minecraft/world/entity/LivingEntity
    //   76: astore #24
    //   78: aload #24
    //   80: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   83: invokevirtual m_5776_ : ()Z
    //   86: ifne -> 111
    //   89: aload #24
    //   91: new net/minecraft/world/effect/MobEffectInstance
    //   94: dup
    //   95: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   98: bipush #10
    //   100: bipush #9
    //   102: iconst_0
    //   103: iconst_0
    //   104: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   107: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   110: pop
    //   111: aload #7
    //   113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   116: ldc 'cnt1'
    //   118: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   121: dconst_1
    //   122: dcmpl
    //   123: ifne -> 300
    //   126: aload_0
    //   127: dload_1
    //   128: dload_3
    //   129: dload #5
    //   131: aload #7
    //   133: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   136: aload #7
    //   138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   141: ldc 'x_pos'
    //   143: dload_1
    //   144: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   147: aload #7
    //   149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   152: ldc 'y_pos'
    //   154: dload_3
    //   155: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   158: aload #7
    //   160: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   163: ldc 'z_pos'
    //   165: dload #5
    //   167: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   170: aload #7
    //   172: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   175: ldc 'x_power'
    //   177: aload #7
    //   179: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   182: getfield f_82479_ : D
    //   185: ldc2_w 0.5
    //   188: dmul
    //   189: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   192: aload #7
    //   194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   197: ldc 'y_power'
    //   199: aload #7
    //   201: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   204: getfield f_82480_ : D
    //   207: ldc2_w 0.5
    //   210: dmul
    //   211: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   214: aload #7
    //   216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   219: ldc 'z_power'
    //   221: aload #7
    //   223: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   226: getfield f_82481_ : D
    //   229: ldc2_w 0.5
    //   232: dmul
    //   233: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   236: aload #7
    //   238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   241: ldc 'cnt6'
    //   243: aload #7
    //   245: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   248: aconst_null
    //   249: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   252: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   255: dup
    //   256: invokespecial <init> : ()V
    //   259: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   262: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   265: getfield PlayerSelectCurseTechniqueName : Ljava/lang/String;
    //   268: ldc 'entity.jujutsucraft.nue_totality'
    //   270: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   273: invokevirtual getString : ()Ljava/lang/String;
    //   276: invokevirtual equals : (Ljava/lang/Object;)Z
    //   279: ifne -> 290
    //   282: aload #7
    //   284: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   287: ifeq -> 295
    //   290: bipush #10
    //   292: goto -> 296
    //   295: iconst_0
    //   296: i2d
    //   297: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   300: aload #7
    //   302: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   305: ldc 'x_pos'
    //   307: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   310: dstore #10
    //   312: aload #7
    //   314: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   317: ldc 'y_pos'
    //   319: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   322: dstore #12
    //   324: aload #7
    //   326: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   329: ldc 'z_pos'
    //   331: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   334: dstore #14
    //   336: aload #7
    //   338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   341: ldc 'cnt1'
    //   343: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   346: ldc2_w 10.0
    //   349: dcmpg
    //   350: ifge -> 626
    //   353: aload_0
    //   354: instanceof net/minecraft/server/level/ServerLevel
    //   357: ifeq -> 391
    //   360: aload_0
    //   361: checkcast net/minecraft/server/level/ServerLevel
    //   364: astore #24
    //   366: aload #24
    //   368: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   371: dload #10
    //   373: dload #12
    //   375: dload #14
    //   377: bipush #40
    //   379: ldc2_w 0.5
    //   382: dconst_0
    //   383: ldc2_w 0.5
    //   386: dconst_0
    //   387: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   390: pop
    //   391: aload_0
    //   392: aload #7
    //   394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   397: ldc 'x_pos'
    //   399: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   402: aload #7
    //   404: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   407: ldc 'x_power'
    //   409: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   412: dadd
    //   413: aload #7
    //   415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   418: ldc 'y_pos'
    //   420: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   423: aload #7
    //   425: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   428: ldc 'y_power'
    //   430: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   433: dadd
    //   434: aload #7
    //   436: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   439: ldc 'z_pos'
    //   441: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   444: aload #7
    //   446: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   449: ldc 'z_power'
    //   451: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   454: dadd
    //   455: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   458: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   463: invokevirtual m_60815_ : ()Z
    //   466: ifne -> 562
    //   469: aload #7
    //   471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   474: ldc 'x_pos'
    //   476: aload #7
    //   478: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   481: ldc 'x_pos'
    //   483: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   486: aload #7
    //   488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   491: ldc 'x_power'
    //   493: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   496: dadd
    //   497: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   500: aload #7
    //   502: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   505: ldc 'y_pos'
    //   507: aload #7
    //   509: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   512: ldc 'y_pos'
    //   514: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   517: aload #7
    //   519: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   522: ldc 'y_power'
    //   524: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   527: dadd
    //   528: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   531: aload #7
    //   533: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   536: ldc 'z_pos'
    //   538: aload #7
    //   540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   543: ldc 'z_pos'
    //   545: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   548: aload #7
    //   550: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   553: ldc 'z_power'
    //   555: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   558: dadd
    //   559: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   562: aload #7
    //   564: instanceof net/minecraft/world/entity/LivingEntity
    //   567: ifeq -> 617
    //   570: aload #7
    //   572: checkcast net/minecraft/world/entity/LivingEntity
    //   575: astore #24
    //   577: aload #24
    //   579: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   582: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   585: invokevirtual get : ()Ljava/lang/Object;
    //   588: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   591: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   594: ifeq -> 617
    //   597: aload #24
    //   599: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   602: invokevirtual get : ()Ljava/lang/Object;
    //   605: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   608: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   611: ldc2_w 20.0
    //   614: invokevirtual m_22100_ : (D)V
    //   617: aload_0
    //   618: aload #7
    //   620: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   623: goto -> 2040
    //   626: aload #7
    //   628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   631: ldc 'cnt1'
    //   633: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   636: ldc2_w 15.0
    //   639: dcmpg
    //   640: ifge -> 686
    //   643: aload_0
    //   644: instanceof net/minecraft/server/level/ServerLevel
    //   647: ifeq -> 683
    //   650: aload_0
    //   651: checkcast net/minecraft/server/level/ServerLevel
    //   654: astore #24
    //   656: aload #24
    //   658: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   661: dload #10
    //   663: dload #12
    //   665: dload #14
    //   667: bipush #40
    //   669: ldc2_w 0.5
    //   672: ldc2_w 0.5
    //   675: ldc2_w 0.5
    //   678: dconst_0
    //   679: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   682: pop
    //   683: goto -> 2040
    //   686: aload #7
    //   688: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   691: ldc 'cnt1'
    //   693: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   696: ldc2_w 15.0
    //   699: dcmpl
    //   700: ifne -> 2011
    //   703: aload_0
    //   704: instanceof net/minecraft/server/level/ServerLevel
    //   707: ifeq -> 745
    //   710: aload_0
    //   711: checkcast net/minecraft/server/level/ServerLevel
    //   714: astore #24
    //   716: aload #24
    //   718: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   721: dload #10
    //   723: dload #12
    //   725: dload #14
    //   727: bipush #40
    //   729: ldc2_w 0.5
    //   732: ldc2_w 0.5
    //   735: ldc2_w 0.5
    //   738: ldc2_w 0.25
    //   741: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   744: pop
    //   745: aload #7
    //   747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   750: ldc 'friend_num'
    //   752: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   755: dconst_0
    //   756: dcmpl
    //   757: ifne -> 773
    //   760: aload #7
    //   762: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   765: ldc 'friend_num'
    //   767: invokestatic random : ()D
    //   770: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   773: aload_0
    //   774: instanceof net/minecraft/server/level/ServerLevel
    //   777: ifeq -> 1960
    //   780: aload_0
    //   781: checkcast net/minecraft/server/level/ServerLevel
    //   784: astore #24
    //   786: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.NUE : Lnet/minecraftforge/registries/RegistryObject;
    //   789: invokevirtual get : ()Ljava/lang/Object;
    //   792: checkcast net/minecraft/world/entity/EntityType
    //   795: aload #24
    //   797: aconst_null
    //   798: aconst_null
    //   799: dload #10
    //   801: dload #12
    //   803: dload #14
    //   805: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   808: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   811: iconst_0
    //   812: iconst_0
    //   813: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   816: astore #25
    //   818: aload #25
    //   820: ifnull -> 1960
    //   823: aload #25
    //   825: aload_0
    //   826: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   831: invokeinterface m_188501_ : ()F
    //   836: ldc_w 360.0
    //   839: fmul
    //   840: invokevirtual m_146922_ : (F)V
    //   843: aload #25
    //   845: astore #26
    //   847: aload #26
    //   849: aload #7
    //   851: invokevirtual m_146908_ : ()F
    //   854: invokevirtual m_146922_ : (F)V
    //   857: aload #26
    //   859: aload #7
    //   861: invokevirtual m_146909_ : ()F
    //   864: invokevirtual m_146926_ : (F)V
    //   867: aload #26
    //   869: aload #26
    //   871: invokevirtual m_146908_ : ()F
    //   874: invokevirtual m_5618_ : (F)V
    //   877: aload #26
    //   879: aload #26
    //   881: invokevirtual m_146908_ : ()F
    //   884: invokevirtual m_5616_ : (F)V
    //   887: aload #26
    //   889: aload #26
    //   891: invokevirtual m_146908_ : ()F
    //   894: putfield f_19859_ : F
    //   897: aload #26
    //   899: aload #26
    //   901: invokevirtual m_146909_ : ()F
    //   904: putfield f_19860_ : F
    //   907: aload #26
    //   909: instanceof net/minecraft/world/entity/LivingEntity
    //   912: ifeq -> 942
    //   915: aload #26
    //   917: checkcast net/minecraft/world/entity/LivingEntity
    //   920: astore #27
    //   922: aload #27
    //   924: aload #27
    //   926: invokevirtual m_146908_ : ()F
    //   929: putfield f_20884_ : F
    //   932: aload #27
    //   934: aload #27
    //   936: invokevirtual m_146908_ : ()F
    //   939: putfield f_20886_ : F
    //   942: aload #25
    //   944: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   947: ldc_w 'OWNER_UUID'
    //   950: aload #7
    //   952: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   955: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   958: aload #25
    //   960: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   963: ldc_w 'friend_num2'
    //   966: aload #7
    //   968: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   971: ldc 'friend_num'
    //   973: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   976: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   979: aload #25
    //   981: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   984: ldc_w 'friend_num_worker'
    //   987: aload #7
    //   989: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   992: ldc 'friend_num'
    //   994: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   997: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1000: aload #7
    //   1002: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1005: ldc_w 'TenShadowsTechnique4'
    //   1008: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1011: dconst_1
    //   1012: dcmpl
    //   1013: ifeq -> 1077
    //   1016: aload #7
    //   1018: instanceof net/minecraft/server/level/ServerPlayer
    //   1021: ifeq -> 1464
    //   1024: aload #7
    //   1026: checkcast net/minecraft/server/level/ServerPlayer
    //   1029: astore #26
    //   1031: aload #26
    //   1033: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1036: instanceof net/minecraft/server/level/ServerLevel
    //   1039: ifeq -> 1464
    //   1042: aload #26
    //   1044: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1047: aload #26
    //   1049: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1052: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1055: new net/minecraft/resources/ResourceLocation
    //   1058: dup
    //   1059: ldc_w 'jujutsucraft:skill_nue'
    //   1062: invokespecial <init> : (Ljava/lang/String;)V
    //   1065: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1068: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1071: invokevirtual m_8193_ : ()Z
    //   1074: ifeq -> 1464
    //   1077: aload #25
    //   1079: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1082: ldc 'friend_num'
    //   1084: aload #7
    //   1086: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1089: ldc 'friend_num'
    //   1091: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1094: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1097: aload #25
    //   1099: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1102: ldc_w 'Ambush'
    //   1105: iconst_1
    //   1106: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1109: aload #25
    //   1111: instanceof net/minecraft/world/entity/LivingEntity
    //   1114: ifeq -> 1287
    //   1117: aload #25
    //   1119: checkcast net/minecraft/world/entity/LivingEntity
    //   1122: astore #27
    //   1124: aload #27
    //   1126: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1129: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1132: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1135: ifeq -> 1287
    //   1138: aload #27
    //   1140: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1143: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1146: aload #25
    //   1148: instanceof net/minecraft/world/entity/LivingEntity
    //   1151: ifeq -> 1189
    //   1154: aload #25
    //   1156: checkcast net/minecraft/world/entity/LivingEntity
    //   1159: astore #28
    //   1161: aload #28
    //   1163: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1166: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1169: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1172: ifeq -> 1189
    //   1175: aload #28
    //   1177: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1180: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1183: invokevirtual m_22115_ : ()D
    //   1186: goto -> 1190
    //   1189: dconst_0
    //   1190: aload #7
    //   1192: instanceof net/minecraft/world/entity/LivingEntity
    //   1195: ifeq -> 1233
    //   1198: aload #7
    //   1200: checkcast net/minecraft/world/entity/LivingEntity
    //   1203: astore #29
    //   1205: aload #29
    //   1207: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1210: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1213: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1216: ifeq -> 1233
    //   1219: aload #29
    //   1221: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1224: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1227: invokevirtual m_22115_ : ()D
    //   1230: goto -> 1234
    //   1233: dconst_0
    //   1234: aload #7
    //   1236: instanceof net/minecraft/world/entity/LivingEntity
    //   1239: ifeq -> 1274
    //   1242: aload #7
    //   1244: checkcast net/minecraft/world/entity/LivingEntity
    //   1247: astore #30
    //   1249: aload #30
    //   1251: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1254: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1257: ifeq -> 1274
    //   1260: aload #30
    //   1262: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1265: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1268: invokevirtual m_19564_ : ()I
    //   1271: goto -> 1275
    //   1274: iconst_0
    //   1275: iconst_3
    //   1276: imul
    //   1277: i2d
    //   1278: dadd
    //   1279: ldc2_w 0.5
    //   1282: dmul
    //   1283: dadd
    //   1284: invokevirtual m_22100_ : (D)V
    //   1287: aload #25
    //   1289: instanceof net/minecraft/world/entity/LivingEntity
    //   1292: ifeq -> 1379
    //   1295: aload #25
    //   1297: checkcast net/minecraft/world/entity/LivingEntity
    //   1300: astore #27
    //   1302: aload #27
    //   1304: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1307: invokevirtual m_5776_ : ()Z
    //   1310: ifne -> 1379
    //   1313: aload #27
    //   1315: new net/minecraft/world/effect/MobEffectInstance
    //   1318: dup
    //   1319: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1322: ldc_w 2147483647
    //   1325: aload #7
    //   1327: instanceof net/minecraft/world/entity/LivingEntity
    //   1330: ifeq -> 1365
    //   1333: aload #7
    //   1335: checkcast net/minecraft/world/entity/LivingEntity
    //   1338: astore #28
    //   1340: aload #28
    //   1342: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1345: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1348: ifeq -> 1365
    //   1351: aload #28
    //   1353: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1356: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1359: invokevirtual m_19564_ : ()I
    //   1362: goto -> 1366
    //   1365: iconst_0
    //   1366: iconst_1
    //   1367: invokestatic max : (II)I
    //   1370: iconst_0
    //   1371: iconst_0
    //   1372: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1375: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1378: pop
    //   1379: aload #25
    //   1381: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1384: ldc_w 'Player'
    //   1387: aload #7
    //   1389: instanceof net/minecraft/world/entity/player/Player
    //   1392: ifne -> 1409
    //   1395: aload #7
    //   1397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1400: ldc_w 'Player'
    //   1403: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1406: ifeq -> 1413
    //   1409: iconst_1
    //   1410: goto -> 1414
    //   1413: iconst_0
    //   1414: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1417: aload #25
    //   1419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1422: ldc_w 'JujutsuSorcerer'
    //   1425: aload #7
    //   1427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1430: ldc_w 'JujutsuSorcerer'
    //   1433: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1436: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1439: aload #25
    //   1441: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1444: ldc_w 'CurseUser'
    //   1447: aload #7
    //   1449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1452: ldc_w 'CurseUser'
    //   1455: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1458: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1461: goto -> 1480
    //   1464: aload #25
    //   1466: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1469: ldc_w 'TARGET_UUID'
    //   1472: aload #7
    //   1474: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1477: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1480: aload #7
    //   1482: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1485: ldc 'cnt6'
    //   1487: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1490: ldc2_w 5.0
    //   1493: dcmpl
    //   1494: ifle -> 1891
    //   1497: aload #25
    //   1499: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1502: ldc_w 'Giant'
    //   1505: iconst_1
    //   1506: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1509: aload #25
    //   1511: instanceof net/minecraft/world/entity/LivingEntity
    //   1514: ifeq -> 1577
    //   1517: aload #25
    //   1519: checkcast net/minecraft/world/entity/LivingEntity
    //   1522: astore #26
    //   1524: aload #26
    //   1526: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1529: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1532: invokevirtual get : ()Ljava/lang/Object;
    //   1535: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1538: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1541: ifeq -> 1577
    //   1544: aload #26
    //   1546: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1549: invokevirtual get : ()Ljava/lang/Object;
    //   1552: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1555: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1558: dconst_1
    //   1559: aload #7
    //   1561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1564: ldc 'cnt6'
    //   1566: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1569: ldc2_w 0.25
    //   1572: dmul
    //   1573: dadd
    //   1574: invokevirtual m_22100_ : (D)V
    //   1577: aload #25
    //   1579: instanceof net/minecraft/world/entity/LivingEntity
    //   1582: ifeq -> 1665
    //   1585: aload #25
    //   1587: checkcast net/minecraft/world/entity/LivingEntity
    //   1590: astore #26
    //   1592: aload #26
    //   1594: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1597: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1600: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1603: ifeq -> 1665
    //   1606: aload #26
    //   1608: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1611: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1614: aload #25
    //   1616: instanceof net/minecraft/world/entity/LivingEntity
    //   1619: ifeq -> 1657
    //   1622: aload #25
    //   1624: checkcast net/minecraft/world/entity/LivingEntity
    //   1627: astore #27
    //   1629: aload #27
    //   1631: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1634: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1637: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1640: ifeq -> 1657
    //   1643: aload #27
    //   1645: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1648: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1651: invokevirtual m_22115_ : ()D
    //   1654: goto -> 1658
    //   1657: dconst_0
    //   1658: ldc2_w 2.5
    //   1661: dmul
    //   1662: invokevirtual m_22100_ : (D)V
    //   1665: aload #25
    //   1667: instanceof net/minecraft/world/entity/LivingEntity
    //   1670: ifeq -> 1755
    //   1673: aload #25
    //   1675: checkcast net/minecraft/world/entity/LivingEntity
    //   1678: astore #26
    //   1680: aload #26
    //   1682: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1685: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1688: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1691: ifeq -> 1755
    //   1694: aload #26
    //   1696: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1699: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1702: aload #25
    //   1704: instanceof net/minecraft/world/entity/LivingEntity
    //   1707: ifeq -> 1745
    //   1710: aload #25
    //   1712: checkcast net/minecraft/world/entity/LivingEntity
    //   1715: astore #27
    //   1717: aload #27
    //   1719: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1722: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1725: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1728: ifeq -> 1745
    //   1731: aload #27
    //   1733: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22278_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1736: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1739: invokevirtual m_22115_ : ()D
    //   1742: goto -> 1746
    //   1745: dconst_0
    //   1746: ldc2_w 8.0
    //   1749: invokestatic max : (DD)D
    //   1752: invokevirtual m_22100_ : (D)V
    //   1755: aload #25
    //   1757: instanceof net/minecraft/world/entity/LivingEntity
    //   1760: ifeq -> 1845
    //   1763: aload #25
    //   1765: checkcast net/minecraft/world/entity/LivingEntity
    //   1768: astore #26
    //   1770: aload #26
    //   1772: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1775: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22277_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1778: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1781: ifeq -> 1845
    //   1784: aload #26
    //   1786: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22277_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1789: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1792: aload #25
    //   1794: instanceof net/minecraft/world/entity/LivingEntity
    //   1797: ifeq -> 1835
    //   1800: aload #25
    //   1802: checkcast net/minecraft/world/entity/LivingEntity
    //   1805: astore #27
    //   1807: aload #27
    //   1809: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1812: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22277_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1815: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1818: ifeq -> 1835
    //   1821: aload #27
    //   1823: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22277_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1826: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1829: invokevirtual m_22115_ : ()D
    //   1832: goto -> 1836
    //   1835: dconst_0
    //   1836: ldc2_w 64.0
    //   1839: invokestatic max : (DD)D
    //   1842: invokevirtual m_22100_ : (D)V
    //   1845: aload #25
    //   1847: instanceof net/minecraft/world/entity/LivingEntity
    //   1850: ifeq -> 1891
    //   1853: aload #25
    //   1855: checkcast net/minecraft/world/entity/LivingEntity
    //   1858: astore #26
    //   1860: aload #26
    //   1862: aload #25
    //   1864: instanceof net/minecraft/world/entity/LivingEntity
    //   1867: ifeq -> 1885
    //   1870: aload #25
    //   1872: checkcast net/minecraft/world/entity/LivingEntity
    //   1875: astore #27
    //   1877: aload #27
    //   1879: invokevirtual m_21233_ : ()F
    //   1882: goto -> 1888
    //   1885: ldc_w -1.0
    //   1888: invokevirtual m_21153_ : (F)V
    //   1891: aload #7
    //   1893: instanceof net/minecraft/world/entity/player/Player
    //   1896: ifeq -> 1921
    //   1899: aload #25
    //   1901: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1904: ldc_w 'BaseCursePower'
    //   1907: aload #7
    //   1909: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1912: ldc_w 'cnt10'
    //   1915: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1918: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1921: aload #7
    //   1923: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiVessel2Entity
    //   1926: ifeq -> 1952
    //   1929: aload #25
    //   1931: instanceof net/mcreator/jujutsucraft/entity/NueEntity
    //   1934: ifeq -> 1952
    //   1937: aload #25
    //   1939: checkcast net/mcreator/jujutsucraft/entity/NueEntity
    //   1942: astore #26
    //   1944: aload #26
    //   1946: ldc_w 'nue_black'
    //   1949: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1952: aload #24
    //   1954: aload #25
    //   1956: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1959: pop
    //   1960: aload #7
    //   1962: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1965: ldc_w 'TenShadowsTechnique4'
    //   1968: ldc2_w -1.0
    //   1971: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1974: iconst_1
    //   1975: istore #24
    //   1977: aload #7
    //   1979: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1982: aconst_null
    //   1983: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1986: iload #24
    //   1988: aload #7
    //   1990: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1995: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1998: aload_0
    //   1999: dload_1
    //   2000: dload_3
    //   2001: dload #5
    //   2003: aload #7
    //   2005: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2008: goto -> 2040
    //   2011: aload #7
    //   2013: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2016: ldc 'cnt1'
    //   2018: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2021: ldc2_w 25.0
    //   2024: dcmpl
    //   2025: ifle -> 2040
    //   2028: aload #7
    //   2030: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2033: ldc_w 'skill'
    //   2036: dconst_0
    //   2037: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2040: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #27	-> 0
    //   #28	-> 5
    //   #29	-> 6
    //   #30	-> 9
    //   #31	-> 12
    //   #32	-> 15
    //   #33	-> 18
    //   #34	-> 21
    //   #35	-> 24
    //   #36	-> 27
    //   #37	-> 30
    //   #38	-> 33
    //   #39	-> 55
    //   #40	-> 63
    //   #41	-> 89
    //   #43	-> 111
    //   #44	-> 126
    //   #45	-> 136
    //   #46	-> 147
    //   #47	-> 158
    //   #48	-> 170
    //   #49	-> 192
    //   #50	-> 214
    //   #51	-> 236
    //   #52	-> 243
    //   #51	-> 249
    //   #52	-> 270
    //   #51	-> 297
    //   #54	-> 300
    //   #55	-> 312
    //   #56	-> 324
    //   #57	-> 336
    //   #58	-> 353
    //   #59	-> 366
    //   #60	-> 391
    //   #61	-> 436
    //   #60	-> 455
    //   #61	-> 463
    //   #62	-> 469
    //   #63	-> 500
    //   #64	-> 531
    //   #66	-> 562
    //   #67	-> 597
    //   #68	-> 617
    //   #69	-> 626
    //   #70	-> 643
    //   #71	-> 656
    //   #72	-> 686
    //   #73	-> 703
    //   #74	-> 716
    //   #75	-> 745
    //   #76	-> 760
    //   #78	-> 773
    //   #79	-> 786
    //   #80	-> 818
    //   #81	-> 823
    //   #83	-> 843
    //   #84	-> 847
    //   #85	-> 857
    //   #86	-> 867
    //   #87	-> 877
    //   #88	-> 887
    //   #89	-> 897
    //   #90	-> 907
    //   #91	-> 922
    //   #92	-> 932
    //   #95	-> 942
    //   #96	-> 958
    //   #97	-> 979
    //   #98	-> 1000
    //   #99	-> 1044
    //   #100	-> 1077
    //   #101	-> 1097
    //   #102	-> 1109
    //   #103	-> 1138
    //   #104	-> 1146
    //   #105	-> 1190
    //   #106	-> 1234
    //   #103	-> 1284
    //   #107	-> 1287
    //   #108	-> 1313
    //   #109	-> 1325
    //   #108	-> 1375
    //   #110	-> 1379
    //   #111	-> 1417
    //   #112	-> 1439
    //   #114	-> 1464
    //   #116	-> 1480
    //   #117	-> 1497
    //   #118	-> 1509
    //   #119	-> 1544
    //   #120	-> 1577
    //   #121	-> 1606
    //   #122	-> 1614
    //   #121	-> 1662
    //   #123	-> 1665
    //   #124	-> 1694
    //   #125	-> 1702
    //   #126	-> 1731
    //   #127	-> 1745
    //   #125	-> 1749
    //   #128	-> 1755
    //   #129	-> 1784
    //   #130	-> 1792
    //   #129	-> 1839
    //   #131	-> 1845
    //   #132	-> 1860
    //   #134	-> 1891
    //   #135	-> 1899
    //   #137	-> 1921
    //   #138	-> 1929
    //   #139	-> 1944
    //   #141	-> 1952
    //   #144	-> 1960
    //   #146	-> 1974
    //   #147	-> 1977
    //   #152	-> 1998
    //   #154	-> 2011
    //   #155	-> 2028
    //   #158	-> 2040
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   78	33	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   366	25	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   577	40	24	_livingEntity38	Lnet/minecraft/world/entity/LivingEntity;
    //   656	27	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   716	29	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   922	20	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   847	95	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   1031	46	26	_plr59	Lnet/minecraft/server/level/ServerPlayer;
    //   1161	28	28	_livingEntity66	Lnet/minecraft/world/entity/LivingEntity;
    //   1205	28	29	_livingEntity67	Lnet/minecraft/world/entity/LivingEntity;
    //   1249	25	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1124	163	27	_livingEntity70	Lnet/minecraft/world/entity/LivingEntity;
    //   1340	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1302	77	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1524	53	26	_livingEntity92	Lnet/minecraft/world/entity/LivingEntity;
    //   1629	28	27	_livingEntity94	Lnet/minecraft/world/entity/LivingEntity;
    //   1592	73	26	_livingEntity96	Lnet/minecraft/world/entity/LivingEntity;
    //   1717	28	27	_livingEntity98	Lnet/minecraft/world/entity/LivingEntity;
    //   1680	75	26	_livingEntity100	Lnet/minecraft/world/entity/LivingEntity;
    //   1807	28	27	_livingEntity102	Lnet/minecraft/world/entity/LivingEntity;
    //   1770	75	26	_livingEntity104	Lnet/minecraft/world/entity/LivingEntity;
    //   1877	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1860	31	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1944	8	26	animatable	Lnet/mcreator/jujutsucraft/entity/NueEntity;
    //   818	1142	25	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   786	1174	24	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1977	21	24	_setval	Z
    //   0	2041	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2041	1	x	D
    //   0	2041	3	y	D
    //   0	2041	5	z	D
    //   0	2041	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2032	8	logic_a	Z
    //   12	2029	9	logic_b	Z
    //   15	2026	10	x_pos	D
    //   18	2023	12	y_pos	D
    //   21	2020	14	z_pos	D
    //   24	2017	16	yaw	D
    //   27	2014	18	picth	D
    //   30	2011	20	NUM_SUM	D
    //   33	2008	22	HP	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonNueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */