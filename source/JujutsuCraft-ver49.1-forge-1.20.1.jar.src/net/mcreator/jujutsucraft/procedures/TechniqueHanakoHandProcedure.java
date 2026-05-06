package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueHanakoHandProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: dconst_0
    //   13: dstore #7
    //   15: dconst_0
    //   16: dstore #9
    //   18: dconst_0
    //   19: dstore #11
    //   21: dconst_0
    //   22: dstore #13
    //   24: dconst_0
    //   25: dstore #15
    //   27: aload_1
    //   28: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   31: ldc 'cnt1'
    //   33: aload_1
    //   34: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   37: ldc 'cnt1'
    //   39: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   42: dconst_1
    //   43: dadd
    //   44: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   47: aload_1
    //   48: instanceof net/minecraft/world/entity/LivingEntity
    //   51: ifeq -> 91
    //   54: aload_1
    //   55: checkcast net/minecraft/world/entity/LivingEntity
    //   58: astore #17
    //   60: aload #17
    //   62: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   65: invokevirtual m_5776_ : ()Z
    //   68: ifne -> 91
    //   71: aload #17
    //   73: new net/minecraft/world/effect/MobEffectInstance
    //   76: dup
    //   77: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   80: iconst_5
    //   81: iconst_4
    //   82: iconst_0
    //   83: iconst_0
    //   84: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   87: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   90: pop
    //   91: aload_1
    //   92: instanceof net/minecraft/world/entity/LivingEntity
    //   95: ifeq -> 150
    //   98: aload_1
    //   99: checkcast net/minecraft/world/entity/LivingEntity
    //   102: astore #17
    //   104: aload #17
    //   106: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   109: invokevirtual m_5776_ : ()Z
    //   112: ifne -> 150
    //   115: aload #17
    //   117: new net/minecraft/world/effect/MobEffectInstance
    //   120: dup
    //   121: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   124: invokevirtual get : ()Ljava/lang/Object;
    //   127: checkcast net/minecraft/world/effect/MobEffect
    //   130: aload_1
    //   131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   134: ldc 'COOLDOWN_TICKS'
    //   136: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   139: d2i
    //   140: iconst_0
    //   141: iconst_0
    //   142: iconst_0
    //   143: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   146: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   149: pop
    //   150: aload_1
    //   151: instanceof net/minecraft/world/entity/LivingEntity
    //   154: ifeq -> 203
    //   157: aload_1
    //   158: checkcast net/minecraft/world/entity/LivingEntity
    //   161: astore #17
    //   163: aload #17
    //   165: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   168: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   171: invokevirtual get : ()Ljava/lang/Object;
    //   174: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   177: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   180: ifeq -> 203
    //   183: aload #17
    //   185: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   188: invokevirtual get : ()Ljava/lang/Object;
    //   191: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   194: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   197: ldc2_w 207.0
    //   200: invokevirtual m_22100_ : (D)V
    //   203: aload_0
    //   204: aload_1
    //   205: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   208: aload_1
    //   209: instanceof net/minecraft/world/entity/Mob
    //   212: ifeq -> 229
    //   215: aload_1
    //   216: checkcast net/minecraft/world/entity/Mob
    //   219: astore #17
    //   221: aload #17
    //   223: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   226: goto -> 230
    //   229: aconst_null
    //   230: instanceof net/minecraft/world/entity/LivingEntity
    //   233: ifeq -> 402
    //   236: aload_1
    //   237: instanceof net/minecraft/world/entity/LivingEntity
    //   240: ifeq -> 282
    //   243: aload_1
    //   244: checkcast net/minecraft/world/entity/LivingEntity
    //   247: astore #18
    //   249: aload #18
    //   251: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   254: invokevirtual m_5776_ : ()Z
    //   257: ifne -> 282
    //   260: aload #18
    //   262: new net/minecraft/world/effect/MobEffectInstance
    //   265: dup
    //   266: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   269: bipush #10
    //   271: bipush #9
    //   273: iconst_0
    //   274: iconst_0
    //   275: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   278: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   281: pop
    //   282: aload_1
    //   283: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   286: new net/minecraft/world/phys/Vec3
    //   289: dup
    //   290: aload_1
    //   291: instanceof net/minecraft/world/entity/Mob
    //   294: ifeq -> 311
    //   297: aload_1
    //   298: checkcast net/minecraft/world/entity/Mob
    //   301: astore #18
    //   303: aload #18
    //   305: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   308: goto -> 312
    //   311: aconst_null
    //   312: invokevirtual m_20185_ : ()D
    //   315: aload_1
    //   316: instanceof net/minecraft/world/entity/Mob
    //   319: ifeq -> 336
    //   322: aload_1
    //   323: checkcast net/minecraft/world/entity/Mob
    //   326: astore #19
    //   328: aload #19
    //   330: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   333: goto -> 337
    //   336: aconst_null
    //   337: invokevirtual m_20186_ : ()D
    //   340: aload_1
    //   341: instanceof net/minecraft/world/entity/Mob
    //   344: ifeq -> 361
    //   347: aload_1
    //   348: checkcast net/minecraft/world/entity/Mob
    //   351: astore #18
    //   353: aload #18
    //   355: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   358: goto -> 362
    //   361: aconst_null
    //   362: invokevirtual m_20206_ : ()F
    //   365: f2d
    //   366: ldc2_w 0.5
    //   369: dmul
    //   370: dadd
    //   371: aload_1
    //   372: instanceof net/minecraft/world/entity/Mob
    //   375: ifeq -> 392
    //   378: aload_1
    //   379: checkcast net/minecraft/world/entity/Mob
    //   382: astore #18
    //   384: aload #18
    //   386: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   389: goto -> 393
    //   392: aconst_null
    //   393: invokevirtual m_20189_ : ()D
    //   396: invokespecial <init> : (DDD)V
    //   399: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   402: ldc2_w 6.0
    //   405: dstore #13
    //   407: iconst_0
    //   408: istore #17
    //   410: iload #17
    //   412: aload_1
    //   413: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   416: ldc 'cnt1'
    //   418: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   421: ldc2_w 2.0
    //   424: dmul
    //   425: invokestatic ceil : (D)D
    //   428: ldc2_w 50.0
    //   431: invokestatic min : (DD)D
    //   434: d2i
    //   435: if_icmpge -> 788
    //   438: aload_1
    //   439: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   442: new net/minecraft/world/level/ClipContext
    //   445: dup
    //   446: aload_1
    //   447: fconst_1
    //   448: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   451: aload_1
    //   452: fconst_1
    //   453: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   456: aload_1
    //   457: fconst_1
    //   458: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   461: dload #13
    //   463: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   466: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   469: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   472: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   475: aload_1
    //   476: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   479: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   482: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   485: invokevirtual m_123341_ : ()I
    //   488: i2d
    //   489: dstore #7
    //   491: aload_1
    //   492: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   495: new net/minecraft/world/level/ClipContext
    //   498: dup
    //   499: aload_1
    //   500: fconst_1
    //   501: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   504: aload_1
    //   505: fconst_1
    //   506: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   509: aload_1
    //   510: fconst_1
    //   511: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   514: dload #13
    //   516: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   519: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   522: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   525: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   528: aload_1
    //   529: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   532: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   535: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   538: invokevirtual m_123342_ : ()I
    //   541: i2d
    //   542: dstore #9
    //   544: aload_1
    //   545: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   548: new net/minecraft/world/level/ClipContext
    //   551: dup
    //   552: aload_1
    //   553: fconst_1
    //   554: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   557: aload_1
    //   558: fconst_1
    //   559: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   562: aload_1
    //   563: fconst_1
    //   564: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   567: dload #13
    //   569: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   572: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   575: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   578: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   581: aload_1
    //   582: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   585: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   588: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   591: invokevirtual m_123343_ : ()I
    //   594: i2d
    //   595: dstore #11
    //   597: dload #13
    //   599: ldc2_w 10.0
    //   602: drem
    //   603: ldc2_w 6.0
    //   606: dcmpl
    //   607: ifne -> 776
    //   610: new net/minecraft/world/phys/Vec3
    //   613: dup
    //   614: dload #7
    //   616: dload #9
    //   618: dload #11
    //   620: invokespecial <init> : (DDD)V
    //   623: astore #18
    //   625: aload_0
    //   626: ldc net/minecraft/world/entity/Entity
    //   628: new net/minecraft/world/phys/AABB
    //   631: dup
    //   632: aload #18
    //   634: aload #18
    //   636: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   639: dload #13
    //   641: ldc2_w 12.0
    //   644: invokestatic min : (DD)D
    //   647: ldc2_w 2.0
    //   650: ddiv
    //   651: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   654: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   659: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   664: astore #19
    //   666: aload #19
    //   668: invokeinterface iterator : ()Ljava/util/Iterator;
    //   673: astore #20
    //   675: aload #20
    //   677: invokeinterface hasNext : ()Z
    //   682: ifeq -> 769
    //   685: aload #20
    //   687: invokeinterface next : ()Ljava/lang/Object;
    //   692: checkcast net/minecraft/world/entity/Entity
    //   695: astore #21
    //   697: aload_1
    //   698: aload #21
    //   700: if_acmpeq -> 766
    //   703: aload_0
    //   704: aload_1
    //   705: aload #21
    //   707: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   710: ifeq -> 766
    //   713: aload #21
    //   715: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   718: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   721: new net/minecraft/resources/ResourceLocation
    //   724: dup
    //   725: ldc_w 'forge:ranged_ammo'
    //   728: invokespecial <init> : (Ljava/lang/String;)V
    //   731: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   734: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   737: ifne -> 766
    //   740: iconst_1
    //   741: istore_2
    //   742: aload #21
    //   744: invokevirtual m_20185_ : ()D
    //   747: dstore #7
    //   749: aload #21
    //   751: invokevirtual m_20186_ : ()D
    //   754: dstore #9
    //   756: aload #21
    //   758: invokevirtual m_20189_ : ()D
    //   761: dstore #11
    //   763: goto -> 769
    //   766: goto -> 675
    //   769: iload_2
    //   770: ifeq -> 776
    //   773: goto -> 788
    //   776: dload #13
    //   778: dconst_1
    //   779: dadd
    //   780: dstore #13
    //   782: iinc #17, 1
    //   785: goto -> 410
    //   788: invokestatic random : ()D
    //   791: ldc2_w 720.0
    //   794: dmul
    //   795: dstore #15
    //   797: invokestatic random : ()D
    //   800: ldc2_w 3.0
    //   803: dmul
    //   804: dstore_3
    //   805: dload #7
    //   807: dload #15
    //   809: invokestatic toRadians : (D)D
    //   812: invokestatic sin : (D)D
    //   815: dload_3
    //   816: dmul
    //   817: dadd
    //   818: dstore #7
    //   820: dload #11
    //   822: dload #15
    //   824: invokestatic toRadians : (D)D
    //   827: invokestatic cos : (D)D
    //   830: dload_3
    //   831: dmul
    //   832: dadd
    //   833: dstore #11
    //   835: iconst_0
    //   836: istore #17
    //   838: iload #17
    //   840: sipush #255
    //   843: if_icmpge -> 996
    //   846: dload #9
    //   848: ldc2_w -64.0
    //   851: dcmpg
    //   852: ifge -> 858
    //   855: goto -> 996
    //   858: aload_0
    //   859: dload #7
    //   861: dload #9
    //   863: dload #11
    //   865: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   868: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   873: invokevirtual m_60815_ : ()Z
    //   876: ifne -> 922
    //   879: aload_0
    //   880: dload #7
    //   882: dload #9
    //   884: dload #11
    //   886: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   889: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   894: new net/minecraft/resources/ResourceLocation
    //   897: dup
    //   898: ldc_w 'jujutsucraft:barrier'
    //   901: invokespecial <init> : (Ljava/lang/String;)V
    //   904: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   907: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   910: ifne -> 922
    //   913: dload #9
    //   915: dconst_1
    //   916: dsub
    //   917: dstore #9
    //   919: goto -> 990
    //   922: aload_0
    //   923: dload #7
    //   925: dload #9
    //   927: dconst_1
    //   928: dadd
    //   929: dload #11
    //   931: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   934: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   939: invokevirtual m_60815_ : ()Z
    //   942: ifne -> 984
    //   945: aload_0
    //   946: dload #7
    //   948: dload #9
    //   950: dconst_1
    //   951: dadd
    //   952: dload #11
    //   954: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   957: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   962: new net/minecraft/resources/ResourceLocation
    //   965: dup
    //   966: ldc_w 'jujutsucraft:barrier'
    //   969: invokespecial <init> : (Ljava/lang/String;)V
    //   972: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   975: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   978: ifne -> 984
    //   981: goto -> 996
    //   984: dload #9
    //   986: dconst_1
    //   987: dadd
    //   988: dstore #9
    //   990: iinc #17, 1
    //   993: goto -> 838
    //   996: bipush #20
    //   998: aload_1
    //   999: instanceof net/minecraft/world/entity/LivingEntity
    //   1002: ifeq -> 1036
    //   1005: aload_1
    //   1006: checkcast net/minecraft/world/entity/LivingEntity
    //   1009: astore #17
    //   1011: aload #17
    //   1013: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1016: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1019: ifeq -> 1036
    //   1022: aload #17
    //   1024: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1027: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1030: invokevirtual m_19564_ : ()I
    //   1033: goto -> 1037
    //   1036: iconst_0
    //   1037: iconst_2
    //   1038: imul
    //   1039: iadd
    //   1040: i2d
    //   1041: dstore #5
    //   1043: aload_0
    //   1044: instanceof net/minecraft/server/level/ServerLevel
    //   1047: ifeq -> 1515
    //   1050: aload_0
    //   1051: checkcast net/minecraft/server/level/ServerLevel
    //   1054: astore #17
    //   1056: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.HANAKO_HAND : Lnet/minecraftforge/registries/RegistryObject;
    //   1059: invokevirtual get : ()Ljava/lang/Object;
    //   1062: checkcast net/minecraft/world/entity/EntityType
    //   1065: aload #17
    //   1067: aconst_null
    //   1068: aconst_null
    //   1069: dload #7
    //   1071: dload #9
    //   1073: dload #11
    //   1075: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1078: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1081: iconst_0
    //   1082: iconst_0
    //   1083: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1086: astore #18
    //   1088: aload #18
    //   1090: ifnull -> 1515
    //   1093: aload #18
    //   1095: aload_0
    //   1096: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1101: invokeinterface m_188501_ : ()F
    //   1106: ldc_w 360.0
    //   1109: fmul
    //   1110: invokevirtual m_146922_ : (F)V
    //   1113: aload_1
    //   1114: aload #18
    //   1116: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1119: aload #18
    //   1121: astore #19
    //   1123: aload #19
    //   1125: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1128: invokevirtual m_5776_ : ()Z
    //   1131: ifne -> 1226
    //   1134: aload #19
    //   1136: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1139: ifnull -> 1226
    //   1142: aload #19
    //   1144: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1147: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1150: new net/minecraft/commands/CommandSourceStack
    //   1153: dup
    //   1154: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1157: aload #19
    //   1159: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1162: aload #19
    //   1164: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1167: aload #19
    //   1169: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1172: instanceof net/minecraft/server/level/ServerLevel
    //   1175: ifeq -> 1189
    //   1178: aload #19
    //   1180: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1183: checkcast net/minecraft/server/level/ServerLevel
    //   1186: goto -> 1190
    //   1189: aconst_null
    //   1190: iconst_4
    //   1191: aload #19
    //   1193: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1196: invokeinterface getString : ()Ljava/lang/String;
    //   1201: aload #19
    //   1203: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1206: aload #19
    //   1208: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1211: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1214: aload #19
    //   1216: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1219: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1222: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1225: pop
    //   1226: aload #18
    //   1228: astore #19
    //   1230: aload #19
    //   1232: dload #15
    //   1234: ldc2_w 90.0
    //   1237: dadd
    //   1238: d2f
    //   1239: invokevirtual m_146922_ : (F)V
    //   1242: aload #19
    //   1244: invokestatic random : ()D
    //   1247: ldc2_w 20.0
    //   1250: dmul
    //   1251: d2f
    //   1252: invokevirtual m_146926_ : (F)V
    //   1255: aload #19
    //   1257: aload #19
    //   1259: invokevirtual m_146908_ : ()F
    //   1262: invokevirtual m_5618_ : (F)V
    //   1265: aload #19
    //   1267: aload #19
    //   1269: invokevirtual m_146908_ : ()F
    //   1272: invokevirtual m_5616_ : (F)V
    //   1275: aload #19
    //   1277: aload #19
    //   1279: invokevirtual m_146908_ : ()F
    //   1282: putfield f_19859_ : F
    //   1285: aload #19
    //   1287: aload #19
    //   1289: invokevirtual m_146909_ : ()F
    //   1292: putfield f_19860_ : F
    //   1295: aload #19
    //   1297: instanceof net/minecraft/world/entity/LivingEntity
    //   1300: ifeq -> 1330
    //   1303: aload #19
    //   1305: checkcast net/minecraft/world/entity/LivingEntity
    //   1308: astore #20
    //   1310: aload #20
    //   1312: aload #20
    //   1314: invokevirtual m_146908_ : ()F
    //   1317: putfield f_20884_ : F
    //   1320: aload #20
    //   1322: aload #20
    //   1324: invokevirtual m_146908_ : ()F
    //   1327: putfield f_20886_ : F
    //   1330: aload #18
    //   1332: instanceof net/minecraft/world/entity/LivingEntity
    //   1335: ifeq -> 1372
    //   1338: aload #18
    //   1340: checkcast net/minecraft/world/entity/LivingEntity
    //   1343: astore #19
    //   1345: aload #19
    //   1347: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1350: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1353: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1356: ifeq -> 1372
    //   1359: aload #19
    //   1361: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1364: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1367: dload #5
    //   1369: invokevirtual m_22100_ : (D)V
    //   1372: aload #18
    //   1374: instanceof net/minecraft/world/entity/LivingEntity
    //   1377: ifeq -> 1395
    //   1380: aload #18
    //   1382: checkcast net/minecraft/world/entity/LivingEntity
    //   1385: astore #19
    //   1387: aload #19
    //   1389: dload #5
    //   1391: d2f
    //   1392: invokevirtual m_21153_ : (F)V
    //   1395: aload #18
    //   1397: instanceof net/minecraft/world/entity/LivingEntity
    //   1400: ifeq -> 1493
    //   1403: aload #18
    //   1405: checkcast net/minecraft/world/entity/LivingEntity
    //   1408: astore #19
    //   1410: aload #19
    //   1412: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1415: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1418: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1421: ifeq -> 1493
    //   1424: aload #19
    //   1426: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1429: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1432: aload #18
    //   1434: instanceof net/minecraft/world/entity/LivingEntity
    //   1437: ifeq -> 1475
    //   1440: aload #18
    //   1442: checkcast net/minecraft/world/entity/LivingEntity
    //   1445: astore #20
    //   1447: aload #20
    //   1449: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1452: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1455: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1458: ifeq -> 1475
    //   1461: aload #20
    //   1463: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1466: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1469: invokevirtual m_22115_ : ()D
    //   1472: goto -> 1476
    //   1475: dconst_0
    //   1476: aload_1
    //   1477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1480: ldc 'cnt1'
    //   1482: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1485: ldc2_w 0.02
    //   1488: dmul
    //   1489: dadd
    //   1490: invokevirtual m_22100_ : (D)V
    //   1493: aload #18
    //   1495: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1498: ldc_w 'cnt6'
    //   1501: ldc2_w 1.5
    //   1504: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1507: aload #17
    //   1509: aload #18
    //   1511: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1514: pop
    //   1515: aload_1
    //   1516: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1519: ldc 'cnt1'
    //   1521: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1524: ldc2_w 20.0
    //   1527: dcmpl
    //   1528: ifle -> 1742
    //   1531: aload_1
    //   1532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1535: ldc_w 'cnt2'
    //   1538: aload_1
    //   1539: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1542: ldc_w 'cnt2'
    //   1545: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1548: dconst_1
    //   1549: dadd
    //   1550: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1553: aload_1
    //   1554: instanceof net/minecraft/world/entity/Mob
    //   1557: ifeq -> 1574
    //   1560: aload_1
    //   1561: checkcast net/minecraft/world/entity/Mob
    //   1564: astore #17
    //   1566: aload #17
    //   1568: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1571: goto -> 1575
    //   1574: aconst_null
    //   1575: instanceof net/minecraft/world/entity/LivingEntity
    //   1578: ifeq -> 1633
    //   1581: aload_1
    //   1582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1585: ldc_w 'PRESS_Z'
    //   1588: iconst_1
    //   1589: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1592: aload_1
    //   1593: instanceof net/minecraft/world/entity/LivingEntity
    //   1596: ifeq -> 1633
    //   1599: aload_1
    //   1600: checkcast net/minecraft/world/entity/LivingEntity
    //   1603: astore #18
    //   1605: aload #18
    //   1607: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DAMAGE_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1610: invokevirtual get : ()Ljava/lang/Object;
    //   1613: checkcast net/minecraft/world/effect/MobEffect
    //   1616: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1619: ifeq -> 1633
    //   1622: aload_1
    //   1623: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1626: ldc_w 'PRESS_Z'
    //   1629: iconst_0
    //   1630: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1633: aload_1
    //   1634: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1637: ldc_w 'PRESS_Z'
    //   1640: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1643: ifeq -> 1703
    //   1646: aload_1
    //   1647: instanceof net/minecraft/world/entity/player/Player
    //   1650: ifeq -> 1714
    //   1653: aload_1
    //   1654: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1657: aconst_null
    //   1658: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1661: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1664: dup
    //   1665: invokespecial <init> : ()V
    //   1668: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1671: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1674: getfield PlayerCursePowerChange : D
    //   1677: dconst_1
    //   1678: dsub
    //   1679: dstore #17
    //   1681: aload_1
    //   1682: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1685: aconst_null
    //   1686: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1689: dload #17
    //   1691: aload_1
    //   1692: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1697: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1700: goto -> 1714
    //   1703: aload_1
    //   1704: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1707: ldc_w 'skill'
    //   1710: dconst_0
    //   1711: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1714: aload_1
    //   1715: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1718: ldc_w 'cnt2'
    //   1721: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1724: ldc2_w 20.0
    //   1727: dcmpl
    //   1728: ifle -> 1742
    //   1731: aload_1
    //   1732: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1735: ldc_w 'skill'
    //   1738: dconst_0
    //   1739: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1742: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #34	-> 0
    //   #35	-> 4
    //   #36	-> 5
    //   #37	-> 7
    //   #38	-> 9
    //   #39	-> 12
    //   #40	-> 15
    //   #41	-> 18
    //   #42	-> 21
    //   #43	-> 24
    //   #44	-> 27
    //   #45	-> 47
    //   #46	-> 71
    //   #47	-> 91
    //   #48	-> 115
    //   #49	-> 150
    //   #50	-> 183
    //   #51	-> 203
    //   #52	-> 208
    //   #53	-> 236
    //   #54	-> 260
    //   #55	-> 282
    //   #56	-> 290
    //   #57	-> 315
    //   #58	-> 371
    //   #55	-> 399
    //   #60	-> 402
    //   #61	-> 407
    //   #62	-> 438
    //   #63	-> 491
    //   #64	-> 544
    //   #65	-> 597
    //   #67	-> 610
    //   #68	-> 625
    //   #69	-> 666
    //   #70	-> 697
    //   #71	-> 703
    //   #72	-> 740
    //   #73	-> 742
    //   #74	-> 749
    //   #75	-> 756
    //   #76	-> 763
    //   #79	-> 766
    //   #81	-> 769
    //   #82	-> 773
    //   #85	-> 776
    //   #61	-> 782
    //   #87	-> 788
    //   #88	-> 797
    //   #89	-> 805
    //   #90	-> 820
    //   #91	-> 835
    //   #92	-> 846
    //   #93	-> 855
    //   #94	-> 858
    //   #95	-> 913
    //   #97	-> 922
    //   #98	-> 981
    //   #100	-> 984
    //   #91	-> 990
    //   #104	-> 996
    //   #105	-> 1043
    //   #106	-> 1056
    //   #107	-> 1088
    //   #108	-> 1093
    //   #109	-> 1113
    //   #111	-> 1119
    //   #112	-> 1123
    //   #113	-> 1142
    //   #114	-> 1193
    //   #113	-> 1222
    //   #118	-> 1226
    //   #119	-> 1230
    //   #120	-> 1242
    //   #121	-> 1255
    //   #122	-> 1265
    //   #123	-> 1275
    //   #124	-> 1285
    //   #125	-> 1295
    //   #126	-> 1310
    //   #127	-> 1320
    //   #130	-> 1330
    //   #131	-> 1359
    //   #132	-> 1372
    //   #133	-> 1387
    //   #134	-> 1395
    //   #135	-> 1424
    //   #136	-> 1432
    //   #137	-> 1477
    //   #136	-> 1490
    //   #138	-> 1493
    //   #139	-> 1507
    //   #142	-> 1515
    //   #143	-> 1531
    //   #144	-> 1553
    //   #145	-> 1581
    //   #146	-> 1592
    //   #147	-> 1622
    //   #150	-> 1633
    //   #151	-> 1646
    //   #153	-> 1653
    //   #154	-> 1681
    //   #158	-> 1700
    //   #161	-> 1703
    //   #163	-> 1714
    //   #164	-> 1731
    //   #167	-> 1742
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   60	31	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   104	46	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   163	40	17	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
    //   221	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   249	33	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   303	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   328	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   353	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   384	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   697	69	21	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   625	144	18	_center	Lnet/minecraft/world/phys/Vec3;
    //   666	103	19	_entfound	Ljava/util/List;
    //   410	378	17	index0	I
    //   838	158	17	index1	I
    //   1011	25	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1123	103	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   1310	20	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1230	100	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   1345	27	19	_livingEntity41	Lnet/minecraft/world/entity/LivingEntity;
    //   1387	8	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1447	28	20	_livingEntity45	Lnet/minecraft/world/entity/LivingEntity;
    //   1410	83	19	_livingEntity48	Lnet/minecraft/world/entity/LivingEntity;
    //   1088	427	18	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1056	459	17	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1566	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1605	28	18	_livEnt58	Lnet/minecraft/world/entity/LivingEntity;
    //   1681	19	17	_setval	D
    //   0	1743	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1743	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1736	2	SUCCESS	Z
    //   9	1734	3	NUM2	D
    //   12	1731	5	HP	D
    //   15	1728	7	x_pos	D
    //   18	1725	9	y_pos	D
    //   21	1722	11	z_pos	D
    //   24	1719	13	dis	D
    //   27	1716	15	NUM1	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   666	103	19	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueHanakoHandProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */