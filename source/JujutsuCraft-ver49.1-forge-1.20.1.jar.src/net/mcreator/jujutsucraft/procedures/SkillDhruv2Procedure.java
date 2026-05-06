package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillDhruv2Procedure {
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
    //   57: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   60: ldc 'cnt1'
    //   62: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   65: dconst_0
    //   66: dcmpl
    //   67: ifle -> 1147
    //   70: aload_1
    //   71: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   74: ldc 'cnt1'
    //   76: ldc2_w -6.0
    //   79: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   82: aload_1
    //   83: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   86: ldc 'cnt2'
    //   88: aload_1
    //   89: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   92: ldc 'cnt2'
    //   94: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   97: dconst_1
    //   98: dadd
    //   99: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   102: aload_1
    //   103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   106: ldc 'cnt2'
    //   108: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   111: dconst_1
    //   112: dcmpl
    //   113: ifne -> 149
    //   116: aload_1
    //   117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   120: ldc 'cnt3'
    //   122: aload_1
    //   123: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   126: aconst_null
    //   127: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   130: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   133: dup
    //   134: invokespecial <init> : ()V
    //   137: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   140: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   143: getfield PlayerSelectCurseTechniqueCost : D
    //   146: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   149: aload_1
    //   150: instanceof net/minecraft/world/entity/LivingEntity
    //   153: ifeq -> 171
    //   156: aload_1
    //   157: checkcast net/minecraft/world/entity/LivingEntity
    //   160: astore #22
    //   162: aload #22
    //   164: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   167: iconst_1
    //   168: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   171: aload_0
    //   172: aload_1
    //   173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   176: aload_1
    //   177: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   180: ldc 'cnt2'
    //   182: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   185: invokestatic round : (D)J
    //   188: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   193: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   196: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   199: astore_3
    //   200: aload_3
    //   201: instanceof net/mcreator/jujutsucraft/entity/ShikigamiPterosaurEntity
    //   204: ifeq -> 221
    //   207: aload_3
    //   208: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   211: invokevirtual m_5776_ : ()Z
    //   214: ifne -> 221
    //   217: aload_3
    //   218: invokevirtual m_146870_ : ()V
    //   221: aload_1
    //   222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   225: ldc 'friend_num'
    //   227: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   230: dconst_0
    //   231: dcmpl
    //   232: ifne -> 247
    //   235: aload_1
    //   236: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   239: ldc 'friend_num'
    //   241: invokestatic random : ()D
    //   244: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   247: aload_1
    //   248: invokevirtual m_146908_ : ()F
    //   251: f2d
    //   252: dstore #10
    //   254: aload_1
    //   255: invokevirtual m_146909_ : ()F
    //   258: f2d
    //   259: dstore #18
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
    //   284: ldc2_w 3.0
    //   287: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   290: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   293: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   296: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   299: aload_1
    //   300: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   303: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   306: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   309: invokevirtual m_123341_ : ()I
    //   312: i2d
    //   313: dstore #4
    //   315: aload_1
    //   316: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   319: new net/minecraft/world/level/ClipContext
    //   322: dup
    //   323: aload_1
    //   324: fconst_1
    //   325: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   328: aload_1
    //   329: fconst_1
    //   330: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   333: aload_1
    //   334: fconst_1
    //   335: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   338: ldc2_w 3.0
    //   341: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   344: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   347: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   350: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   353: aload_1
    //   354: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   357: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   360: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   363: invokevirtual m_123342_ : ()I
    //   366: i2d
    //   367: dstore #6
    //   369: aload_1
    //   370: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   373: new net/minecraft/world/level/ClipContext
    //   376: dup
    //   377: aload_1
    //   378: fconst_1
    //   379: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   382: aload_1
    //   383: fconst_1
    //   384: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   387: aload_1
    //   388: fconst_1
    //   389: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   392: ldc2_w 3.0
    //   395: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   398: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   401: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   404: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   407: aload_1
    //   408: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   411: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   414: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   417: invokevirtual m_123343_ : ()I
    //   420: i2d
    //   421: dstore #8
    //   423: aload_0
    //   424: instanceof net/minecraft/server/level/ServerLevel
    //   427: ifeq -> 1147
    //   430: aload_0
    //   431: checkcast net/minecraft/server/level/ServerLevel
    //   434: astore #22
    //   436: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.SHIKIGAMI_PTEROSAUR : Lnet/minecraftforge/registries/RegistryObject;
    //   439: invokevirtual get : ()Ljava/lang/Object;
    //   442: checkcast net/minecraft/world/entity/EntityType
    //   445: aload #22
    //   447: aconst_null
    //   448: aconst_null
    //   449: dload #4
    //   451: dload #6
    //   453: dload #8
    //   455: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   458: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   461: iconst_0
    //   462: iconst_0
    //   463: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   466: astore #23
    //   468: aload #23
    //   470: ifnull -> 1147
    //   473: aload #23
    //   475: aload_0
    //   476: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   481: invokeinterface m_188501_ : ()F
    //   486: ldc 360.0
    //   488: fmul
    //   489: invokevirtual m_146922_ : (F)V
    //   492: aload #23
    //   494: astore #24
    //   496: aload #24
    //   498: aload_1
    //   499: invokevirtual m_146908_ : ()F
    //   502: invokevirtual m_146922_ : (F)V
    //   505: aload #24
    //   507: aload_1
    //   508: invokevirtual m_146909_ : ()F
    //   511: invokevirtual m_146926_ : (F)V
    //   514: aload #24
    //   516: aload #24
    //   518: invokevirtual m_146908_ : ()F
    //   521: invokevirtual m_5618_ : (F)V
    //   524: aload #24
    //   526: aload #24
    //   528: invokevirtual m_146908_ : ()F
    //   531: invokevirtual m_5616_ : (F)V
    //   534: aload #24
    //   536: aload #24
    //   538: invokevirtual m_146908_ : ()F
    //   541: putfield f_19859_ : F
    //   544: aload #24
    //   546: aload #24
    //   548: invokevirtual m_146909_ : ()F
    //   551: putfield f_19860_ : F
    //   554: aload #24
    //   556: instanceof net/minecraft/world/entity/LivingEntity
    //   559: ifeq -> 589
    //   562: aload #24
    //   564: checkcast net/minecraft/world/entity/LivingEntity
    //   567: astore #25
    //   569: aload #25
    //   571: aload #25
    //   573: invokevirtual m_146908_ : ()F
    //   576: putfield f_20884_ : F
    //   579: aload #25
    //   581: aload #25
    //   583: invokevirtual m_146908_ : ()F
    //   586: putfield f_20886_ : F
    //   589: aload #23
    //   591: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   594: ldc_w 'OWNER_UUID'
    //   597: aload_1
    //   598: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   601: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   604: aload_1
    //   605: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   608: aload_1
    //   609: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   612: ldc 'cnt2'
    //   614: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   617: invokestatic round : (D)J
    //   620: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   625: aload #23
    //   627: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   630: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   633: aload #23
    //   635: instanceof net/minecraft/world/entity/LivingEntity
    //   638: ifeq -> 807
    //   641: aload #23
    //   643: checkcast net/minecraft/world/entity/LivingEntity
    //   646: astore #24
    //   648: aload #24
    //   650: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   653: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   656: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   659: ifeq -> 807
    //   662: aload #24
    //   664: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   667: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   670: aload #23
    //   672: instanceof net/minecraft/world/entity/LivingEntity
    //   675: ifeq -> 713
    //   678: aload #23
    //   680: checkcast net/minecraft/world/entity/LivingEntity
    //   683: astore #25
    //   685: aload #25
    //   687: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   690: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   693: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   696: ifeq -> 713
    //   699: aload #25
    //   701: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   704: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   707: invokevirtual m_22115_ : ()D
    //   710: goto -> 714
    //   713: dconst_0
    //   714: aload_1
    //   715: instanceof net/minecraft/world/entity/LivingEntity
    //   718: ifeq -> 755
    //   721: aload_1
    //   722: checkcast net/minecraft/world/entity/LivingEntity
    //   725: astore #26
    //   727: aload #26
    //   729: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   732: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   735: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   738: ifeq -> 755
    //   741: aload #26
    //   743: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   746: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   749: invokevirtual m_22115_ : ()D
    //   752: goto -> 756
    //   755: dconst_0
    //   756: aload_1
    //   757: instanceof net/minecraft/world/entity/LivingEntity
    //   760: ifeq -> 794
    //   763: aload_1
    //   764: checkcast net/minecraft/world/entity/LivingEntity
    //   767: astore #27
    //   769: aload #27
    //   771: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   774: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   777: ifeq -> 794
    //   780: aload #27
    //   782: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   785: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   788: invokevirtual m_19564_ : ()I
    //   791: goto -> 795
    //   794: iconst_0
    //   795: iconst_3
    //   796: imul
    //   797: i2d
    //   798: dadd
    //   799: ldc2_w 0.75
    //   802: dmul
    //   803: dadd
    //   804: invokevirtual m_22100_ : (D)V
    //   807: aload #23
    //   809: instanceof net/minecraft/world/entity/LivingEntity
    //   812: ifeq -> 897
    //   815: aload #23
    //   817: checkcast net/minecraft/world/entity/LivingEntity
    //   820: astore #24
    //   822: aload #24
    //   824: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   827: invokevirtual m_5776_ : ()Z
    //   830: ifne -> 897
    //   833: aload #24
    //   835: new net/minecraft/world/effect/MobEffectInstance
    //   838: dup
    //   839: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   842: ldc_w 2147483647
    //   845: aload_1
    //   846: instanceof net/minecraft/world/entity/LivingEntity
    //   849: ifeq -> 883
    //   852: aload_1
    //   853: checkcast net/minecraft/world/entity/LivingEntity
    //   856: astore #25
    //   858: aload #25
    //   860: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   863: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   866: ifeq -> 883
    //   869: aload #25
    //   871: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   874: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   877: invokevirtual m_19564_ : ()I
    //   880: goto -> 884
    //   883: iconst_0
    //   884: iconst_0
    //   885: invokestatic max : (II)I
    //   888: iconst_0
    //   889: iconst_0
    //   890: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   893: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   896: pop
    //   897: aload #23
    //   899: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   902: ldc 'friend_num'
    //   904: aload_1
    //   905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   908: ldc 'friend_num'
    //   910: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   913: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   916: aload #23
    //   918: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   921: ldc_w 'friend_num_worker'
    //   924: aload_1
    //   925: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   928: ldc 'friend_num'
    //   930: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   933: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   936: aload #23
    //   938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   941: ldc_w 'Shikigami'
    //   944: iconst_1
    //   945: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   948: aload #23
    //   950: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   953: ldc_w 'Player'
    //   956: aload_1
    //   957: instanceof net/minecraft/world/entity/player/Player
    //   960: ifne -> 976
    //   963: aload_1
    //   964: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   967: ldc_w 'Player'
    //   970: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   973: ifeq -> 980
    //   976: iconst_1
    //   977: goto -> 981
    //   980: iconst_0
    //   981: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   984: aload #23
    //   986: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   989: ldc_w 'JujutsuSorcerer'
    //   992: aload_1
    //   993: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   996: ldc_w 'JujutsuSorcerer'
    //   999: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1002: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1005: aload #23
    //   1007: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1010: ldc_w 'CurseUser'
    //   1013: aload_1
    //   1014: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1017: ldc_w 'CurseUser'
    //   1020: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1023: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1026: aload #23
    //   1028: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1031: ldc_w 'old_x'
    //   1034: aload_1
    //   1035: invokevirtual m_20185_ : ()D
    //   1038: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1041: aload #23
    //   1043: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1046: ldc_w 'old_y'
    //   1049: aload_1
    //   1050: invokevirtual m_20186_ : ()D
    //   1053: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1056: aload #23
    //   1058: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1061: ldc_w 'old_z'
    //   1064: aload_1
    //   1065: invokevirtual m_20189_ : ()D
    //   1068: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1071: aload #23
    //   1073: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1076: ldc_w 'mode'
    //   1079: dconst_1
    //   1080: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1083: aload #23
    //   1085: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1088: ldc_w 'skill'
    //   1091: dconst_1
    //   1092: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1095: aload #23
    //   1097: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1100: ldc 'cnt1'
    //   1102: ldc2_w 50.0
    //   1105: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1108: aload_1
    //   1109: instanceof net/minecraft/world/entity/player/Player
    //   1112: ifeq -> 1139
    //   1115: aload #23
    //   1117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1120: ldc_w 'BaseCursePower'
    //   1123: aload_1
    //   1124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1127: ldc 'cnt3'
    //   1129: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1132: ldc2_w 0.25
    //   1135: dmul
    //   1136: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1139: aload #22
    //   1141: aload #23
    //   1143: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1146: pop
    //   1147: aload_1
    //   1148: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1151: ldc 'cnt2'
    //   1153: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1156: ldc2_w 3.0
    //   1159: dcmpl
    //   1160: ifle -> 1174
    //   1163: aload_1
    //   1164: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1167: ldc_w 'skill'
    //   1170: dconst_0
    //   1171: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1174: return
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
    //   #37	-> 70
    //   #38	-> 82
    //   #39	-> 102
    //   #40	-> 116
    //   #42	-> 149
    //   #43	-> 162
    //   #44	-> 171
    //   #45	-> 200
    //   #46	-> 207
    //   #47	-> 217
    //   #49	-> 221
    //   #50	-> 235
    //   #52	-> 247
    //   #53	-> 254
    //   #54	-> 261
    //   #55	-> 315
    //   #56	-> 369
    //   #57	-> 423
    //   #58	-> 436
    //   #59	-> 468
    //   #60	-> 473
    //   #62	-> 492
    //   #63	-> 496
    //   #64	-> 505
    //   #65	-> 514
    //   #66	-> 524
    //   #67	-> 534
    //   #68	-> 544
    //   #69	-> 554
    //   #70	-> 569
    //   #71	-> 579
    //   #74	-> 589
    //   #75	-> 604
    //   #76	-> 633
    //   #77	-> 662
    //   #78	-> 670
    //   #79	-> 714
    //   #80	-> 756
    //   #77	-> 804
    //   #81	-> 807
    //   #82	-> 833
    //   #83	-> 845
    //   #82	-> 893
    //   #84	-> 897
    //   #85	-> 916
    //   #86	-> 936
    //   #87	-> 948
    //   #88	-> 984
    //   #89	-> 1005
    //   #90	-> 1026
    //   #91	-> 1041
    //   #92	-> 1056
    //   #93	-> 1071
    //   #94	-> 1083
    //   #95	-> 1095
    //   #96	-> 1108
    //   #97	-> 1115
    //   #99	-> 1139
    //   #103	-> 1147
    //   #104	-> 1163
    //   #106	-> 1174
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   162	9	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   569	20	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   496	93	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   685	28	25	_livingEntity33	Lnet/minecraft/world/entity/LivingEntity;
    //   727	28	26	_livingEntity34	Lnet/minecraft/world/entity/LivingEntity;
    //   769	25	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   648	159	24	_livingEntity37	Lnet/minecraft/world/entity/LivingEntity;
    //   858	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   822	75	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   468	679	23	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   436	711	22	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	1175	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1175	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1168	2	logic_a	Z
    //   9	1166	3	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	1163	4	x_pos	D
    //   15	1160	6	y_pos	D
    //   18	1157	8	z_pos	D
    //   21	1154	10	yaw	D
    //   24	1151	12	num1	D
    //   27	1148	14	range	D
    //   30	1145	16	num2	D
    //   33	1142	18	pitch	D
    //   36	1139	20	HP	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillDhruv2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */