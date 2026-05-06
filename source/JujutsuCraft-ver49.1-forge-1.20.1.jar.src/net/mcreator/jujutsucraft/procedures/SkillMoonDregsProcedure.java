package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillMoonDregsProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: aconst_null
    //   8: astore_3
    //   9: dconst_0
    //   10: dstore #4
    //   12: dconst_0
    //   13: dstore #6
    //   15: dconst_0
    //   16: dstore #8
    //   18: dconst_0
    //   19: dstore #10
    //   21: dconst_0
    //   22: dstore #12
    //   24: dconst_0
    //   25: dstore #14
    //   27: dconst_0
    //   28: dstore #16
    //   30: dconst_0
    //   31: dstore #18
    //   33: dconst_0
    //   34: dstore #20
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
    //   57: instanceof net/minecraft/world/entity/LivingEntity
    //   60: ifeq -> 78
    //   63: aload_1
    //   64: checkcast net/minecraft/world/entity/LivingEntity
    //   67: astore #22
    //   69: aload #22
    //   71: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   74: iconst_1
    //   75: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   78: aload_0
    //   79: aload_1
    //   80: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   83: ldc 'SHIKIGAMI_MOON_DREGS_UUID'
    //   85: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   88: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   91: astore_3
    //   92: aload_3
    //   93: instanceof net/mcreator/jujutsucraft/entity/MoonDregsEntity
    //   96: ifeq -> 113
    //   99: aload_3
    //   100: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   103: invokevirtual m_5776_ : ()Z
    //   106: ifne -> 113
    //   109: aload_3
    //   110: invokevirtual m_146870_ : ()V
    //   113: aload_1
    //   114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   117: ldc 'friend_num'
    //   119: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   122: dconst_0
    //   123: dcmpl
    //   124: ifne -> 139
    //   127: aload_1
    //   128: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   131: ldc 'friend_num'
    //   133: invokestatic random : ()D
    //   136: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   139: aload_1
    //   140: invokevirtual m_146908_ : ()F
    //   143: f2d
    //   144: dstore #10
    //   146: aload_1
    //   147: invokevirtual m_146909_ : ()F
    //   150: f2d
    //   151: dstore #18
    //   153: aload_1
    //   154: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   157: new net/minecraft/world/level/ClipContext
    //   160: dup
    //   161: aload_1
    //   162: fconst_1
    //   163: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   166: aload_1
    //   167: fconst_1
    //   168: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   171: aload_1
    //   172: fconst_1
    //   173: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   176: ldc2_w 2.0
    //   179: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   182: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   185: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   188: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   191: aload_1
    //   192: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   195: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   198: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   201: invokevirtual m_123341_ : ()I
    //   204: i2d
    //   205: dstore #4
    //   207: aload_1
    //   208: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   211: new net/minecraft/world/level/ClipContext
    //   214: dup
    //   215: aload_1
    //   216: fconst_1
    //   217: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   220: aload_1
    //   221: fconst_1
    //   222: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   225: aload_1
    //   226: fconst_1
    //   227: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   230: ldc2_w 2.0
    //   233: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   236: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   239: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   242: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   245: aload_1
    //   246: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   249: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   252: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   255: invokevirtual m_123342_ : ()I
    //   258: i2d
    //   259: dstore #6
    //   261: aload_1
    //   262: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   265: new net/minecraft/world/level/ClipContext
    //   268: dup
    //   269: aload_1
    //   270: fconst_1
    //   271: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   274: aload_1
    //   275: fconst_1
    //   276: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   279: aload_1
    //   280: fconst_1
    //   281: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   284: ldc2_w 2.0
    //   287: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   290: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   293: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   296: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   299: aload_1
    //   300: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   303: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   306: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   309: invokevirtual m_123343_ : ()I
    //   312: i2d
    //   313: dstore #8
    //   315: aload_0
    //   316: instanceof net/minecraft/server/level/ServerLevel
    //   319: ifeq -> 966
    //   322: aload_0
    //   323: checkcast net/minecraft/server/level/ServerLevel
    //   326: astore #22
    //   328: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.MOON_DREGS : Lnet/minecraftforge/registries/RegistryObject;
    //   331: invokevirtual get : ()Ljava/lang/Object;
    //   334: checkcast net/minecraft/world/entity/EntityType
    //   337: aload #22
    //   339: aconst_null
    //   340: aconst_null
    //   341: dload #4
    //   343: dload #6
    //   345: dload #8
    //   347: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   350: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   353: iconst_0
    //   354: iconst_0
    //   355: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   358: astore #23
    //   360: aload #23
    //   362: ifnull -> 966
    //   365: aload #23
    //   367: aload_0
    //   368: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   373: invokeinterface m_188501_ : ()F
    //   378: ldc 360.0
    //   380: fmul
    //   381: invokevirtual m_146922_ : (F)V
    //   384: aload #23
    //   386: astore #24
    //   388: aload #24
    //   390: aload_1
    //   391: invokevirtual m_146908_ : ()F
    //   394: invokevirtual m_146922_ : (F)V
    //   397: aload #24
    //   399: aload_1
    //   400: invokevirtual m_146909_ : ()F
    //   403: invokevirtual m_146926_ : (F)V
    //   406: aload #24
    //   408: aload #24
    //   410: invokevirtual m_146908_ : ()F
    //   413: invokevirtual m_5618_ : (F)V
    //   416: aload #24
    //   418: aload #24
    //   420: invokevirtual m_146908_ : ()F
    //   423: invokevirtual m_5616_ : (F)V
    //   426: aload #24
    //   428: aload #24
    //   430: invokevirtual m_146908_ : ()F
    //   433: putfield f_19859_ : F
    //   436: aload #24
    //   438: aload #24
    //   440: invokevirtual m_146909_ : ()F
    //   443: putfield f_19860_ : F
    //   446: aload #24
    //   448: instanceof net/minecraft/world/entity/LivingEntity
    //   451: ifeq -> 481
    //   454: aload #24
    //   456: checkcast net/minecraft/world/entity/LivingEntity
    //   459: astore #25
    //   461: aload #25
    //   463: aload #25
    //   465: invokevirtual m_146908_ : ()F
    //   468: putfield f_20884_ : F
    //   471: aload #25
    //   473: aload #25
    //   475: invokevirtual m_146908_ : ()F
    //   478: putfield f_20886_ : F
    //   481: aload #23
    //   483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   486: ldc 'OWNER_UUID'
    //   488: aload_1
    //   489: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   492: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   495: aload_1
    //   496: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   499: ldc 'SHIKIGAMI_MOON_DREGS_UUID'
    //   501: aload #23
    //   503: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   506: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   509: aload #23
    //   511: instanceof net/minecraft/world/entity/LivingEntity
    //   514: ifeq -> 683
    //   517: aload #23
    //   519: checkcast net/minecraft/world/entity/LivingEntity
    //   522: astore #24
    //   524: aload #24
    //   526: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   529: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   532: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   535: ifeq -> 683
    //   538: aload #24
    //   540: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   543: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   546: aload #23
    //   548: instanceof net/minecraft/world/entity/LivingEntity
    //   551: ifeq -> 589
    //   554: aload #23
    //   556: checkcast net/minecraft/world/entity/LivingEntity
    //   559: astore #25
    //   561: aload #25
    //   563: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   566: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   569: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   572: ifeq -> 589
    //   575: aload #25
    //   577: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   580: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   583: invokevirtual m_22115_ : ()D
    //   586: goto -> 590
    //   589: dconst_0
    //   590: aload_1
    //   591: instanceof net/minecraft/world/entity/LivingEntity
    //   594: ifeq -> 631
    //   597: aload_1
    //   598: checkcast net/minecraft/world/entity/LivingEntity
    //   601: astore #26
    //   603: aload #26
    //   605: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   608: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   611: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   614: ifeq -> 631
    //   617: aload #26
    //   619: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   622: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   625: invokevirtual m_22115_ : ()D
    //   628: goto -> 632
    //   631: dconst_0
    //   632: aload_1
    //   633: instanceof net/minecraft/world/entity/LivingEntity
    //   636: ifeq -> 670
    //   639: aload_1
    //   640: checkcast net/minecraft/world/entity/LivingEntity
    //   643: astore #27
    //   645: aload #27
    //   647: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   650: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   653: ifeq -> 670
    //   656: aload #27
    //   658: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   661: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   664: invokevirtual m_19564_ : ()I
    //   667: goto -> 671
    //   670: iconst_0
    //   671: iconst_3
    //   672: imul
    //   673: i2d
    //   674: dadd
    //   675: ldc2_w 0.5
    //   678: dmul
    //   679: dadd
    //   680: invokevirtual m_22100_ : (D)V
    //   683: aload #23
    //   685: instanceof net/minecraft/world/entity/LivingEntity
    //   688: ifeq -> 773
    //   691: aload #23
    //   693: checkcast net/minecraft/world/entity/LivingEntity
    //   696: astore #24
    //   698: aload #24
    //   700: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   703: invokevirtual m_5776_ : ()Z
    //   706: ifne -> 773
    //   709: aload #24
    //   711: new net/minecraft/world/effect/MobEffectInstance
    //   714: dup
    //   715: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   718: ldc_w 2147483647
    //   721: aload_1
    //   722: instanceof net/minecraft/world/entity/LivingEntity
    //   725: ifeq -> 759
    //   728: aload_1
    //   729: checkcast net/minecraft/world/entity/LivingEntity
    //   732: astore #25
    //   734: aload #25
    //   736: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   739: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   742: ifeq -> 759
    //   745: aload #25
    //   747: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   750: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   753: invokevirtual m_19564_ : ()I
    //   756: goto -> 760
    //   759: iconst_0
    //   760: iconst_0
    //   761: invokestatic max : (II)I
    //   764: iconst_0
    //   765: iconst_0
    //   766: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   769: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   772: pop
    //   773: aload #23
    //   775: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   778: ldc 'friend_num'
    //   780: aload_1
    //   781: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   784: ldc 'friend_num'
    //   786: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   789: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   792: aload #23
    //   794: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   797: ldc_w 'friend_num_worker'
    //   800: aload_1
    //   801: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   804: ldc 'friend_num'
    //   806: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   809: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   812: aload #23
    //   814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   817: ldc_w 'Shikigami'
    //   820: iconst_1
    //   821: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   824: aload #23
    //   826: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   829: ldc_w 'Player'
    //   832: aload_1
    //   833: instanceof net/minecraft/world/entity/player/Player
    //   836: ifne -> 852
    //   839: aload_1
    //   840: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   843: ldc_w 'Player'
    //   846: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   849: ifeq -> 856
    //   852: iconst_1
    //   853: goto -> 857
    //   856: iconst_0
    //   857: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   860: aload #23
    //   862: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   865: ldc_w 'JujutsuSorcerer'
    //   868: aload_1
    //   869: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   872: ldc_w 'JujutsuSorcerer'
    //   875: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   878: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   881: aload #23
    //   883: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   886: ldc_w 'CurseUser'
    //   889: aload_1
    //   890: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   893: ldc_w 'CurseUser'
    //   896: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   899: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   902: aload #23
    //   904: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   907: ldc_w 'cnt_x'
    //   910: ldc2_w 100.0
    //   913: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   916: aload_1
    //   917: instanceof net/minecraft/world/entity/player/Player
    //   920: ifeq -> 958
    //   923: aload #23
    //   925: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   928: ldc_w 'BaseCursePower'
    //   931: aload_1
    //   932: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   935: aconst_null
    //   936: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   939: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   942: dup
    //   943: invokespecial <init> : ()V
    //   946: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   949: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   952: getfield PlayerSelectCurseTechniqueCost : D
    //   955: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   958: aload #22
    //   960: aload #23
    //   962: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   965: pop
    //   966: aload_1
    //   967: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   970: ldc_w 'skill'
    //   973: dconst_0
    //   974: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   977: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #22	-> 0
    //   #23	-> 4
    //   #24	-> 5
    //   #25	-> 7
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
    //   #36	-> 56
    //   #37	-> 69
    //   #38	-> 78
    //   #39	-> 92
    //   #40	-> 99
    //   #41	-> 109
    //   #43	-> 113
    //   #44	-> 127
    //   #46	-> 139
    //   #47	-> 146
    //   #48	-> 153
    //   #49	-> 207
    //   #50	-> 261
    //   #51	-> 315
    //   #52	-> 328
    //   #53	-> 360
    //   #54	-> 365
    //   #56	-> 384
    //   #57	-> 388
    //   #58	-> 397
    //   #59	-> 406
    //   #60	-> 416
    //   #61	-> 426
    //   #62	-> 436
    //   #63	-> 446
    //   #64	-> 461
    //   #65	-> 471
    //   #68	-> 481
    //   #69	-> 495
    //   #70	-> 509
    //   #71	-> 538
    //   #72	-> 546
    //   #73	-> 590
    //   #74	-> 632
    //   #72	-> 680
    //   #75	-> 683
    //   #76	-> 709
    //   #77	-> 721
    //   #76	-> 769
    //   #78	-> 773
    //   #79	-> 792
    //   #80	-> 812
    //   #81	-> 824
    //   #82	-> 860
    //   #83	-> 881
    //   #84	-> 902
    //   #85	-> 916
    //   #86	-> 923
    //   #87	-> 936
    //   #86	-> 955
    //   #89	-> 958
    //   #92	-> 966
    //   #93	-> 977
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   69	9	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   461	20	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   388	93	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   561	28	25	_livingEntity25	Lnet/minecraft/world/entity/LivingEntity;
    //   603	28	26	_livingEntity26	Lnet/minecraft/world/entity/LivingEntity;
    //   645	25	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   524	159	24	_livingEntity29	Lnet/minecraft/world/entity/LivingEntity;
    //   734	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   698	75	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   360	606	23	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   328	638	22	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	978	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	978	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	971	2	logic_a	Z
    //   9	969	3	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	966	4	x_pos	D
    //   15	963	6	y_pos	D
    //   18	960	8	z_pos	D
    //   21	957	10	yaw	D
    //   24	954	12	num1	D
    //   27	951	14	range	D
    //   30	948	16	num2	D
    //   33	945	18	pitch	D
    //   36	942	20	HP	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillMoonDregsProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */