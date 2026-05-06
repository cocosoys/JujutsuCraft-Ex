package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AttackOverheadSuperProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: dconst_0
    //   11: dstore #6
    //   13: dconst_0
    //   14: dstore #8
    //   16: dconst_0
    //   17: dstore #10
    //   19: dconst_0
    //   20: dstore #12
    //   22: dconst_0
    //   23: dstore #14
    //   25: dconst_0
    //   26: dstore #16
    //   28: dconst_0
    //   29: dstore #18
    //   31: dconst_0
    //   32: dstore #20
    //   34: dconst_0
    //   35: dstore #22
    //   37: dconst_0
    //   38: dstore #24
    //   40: dconst_0
    //   41: dstore #26
    //   43: dconst_0
    //   44: dstore #28
    //   46: aconst_null
    //   47: astore #30
    //   49: iconst_0
    //   50: istore #31
    //   52: iconst_0
    //   53: istore #32
    //   55: aload_1
    //   56: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   59: ldc 'cnt2'
    //   61: aload_1
    //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   65: ldc 'cnt2'
    //   67: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   70: dconst_1
    //   71: dadd
    //   72: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   75: aload_1
    //   76: instanceof net/minecraft/world/entity/LivingEntity
    //   79: ifeq -> 113
    //   82: aload_1
    //   83: checkcast net/minecraft/world/entity/LivingEntity
    //   86: astore #33
    //   88: aload #33
    //   90: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   93: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   96: ifeq -> 113
    //   99: aload #33
    //   101: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   104: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   107: invokevirtual m_19564_ : ()I
    //   110: goto -> 114
    //   113: iconst_0
    //   114: bipush #50
    //   116: invokestatic min : (II)I
    //   119: i2d
    //   120: dstore_2
    //   121: aload_1
    //   122: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   125: dconst_1
    //   126: dload_2
    //   127: ldc2_w 0.025
    //   130: dmul
    //   131: dadd
    //   132: dmul
    //   133: dstore #6
    //   135: dconst_1
    //   136: aload_1
    //   137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   140: ldc 'cnt6'
    //   142: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   145: ldc2_w 0.1
    //   148: dmul
    //   149: dadd
    //   150: dstore #16
    //   152: aload_1
    //   153: invokevirtual m_20185_ : ()D
    //   156: dstore #8
    //   158: aload_1
    //   159: invokevirtual m_20186_ : ()D
    //   162: aload_1
    //   163: invokevirtual m_20206_ : ()F
    //   166: f2d
    //   167: ldc2_w 0.5
    //   170: dmul
    //   171: dadd
    //   172: dstore #24
    //   174: aload_1
    //   175: invokevirtual m_20189_ : ()D
    //   178: dstore #10
    //   180: aload_1
    //   181: instanceof net/minecraft/world/entity/Mob
    //   184: ifeq -> 201
    //   187: aload_1
    //   188: checkcast net/minecraft/world/entity/Mob
    //   191: astore #33
    //   193: aload #33
    //   195: invokevirtual m_21573_ : ()Lnet/minecraft/world/entity/ai/navigation/PathNavigation;
    //   198: invokevirtual m_26573_ : ()V
    //   201: aload_1
    //   202: instanceof net/minecraft/world/entity/LivingEntity
    //   205: ifeq -> 260
    //   208: aload_1
    //   209: checkcast net/minecraft/world/entity/LivingEntity
    //   212: astore #33
    //   214: aload #33
    //   216: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   219: invokevirtual m_5776_ : ()Z
    //   222: ifne -> 260
    //   225: aload #33
    //   227: new net/minecraft/world/effect/MobEffectInstance
    //   230: dup
    //   231: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   234: invokevirtual get : ()Ljava/lang/Object;
    //   237: checkcast net/minecraft/world/effect/MobEffect
    //   240: aload_1
    //   241: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   244: ldc 'COOLDOWN_TICKS'
    //   246: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   249: d2i
    //   250: iconst_0
    //   251: iconst_0
    //   252: iconst_0
    //   253: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   256: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   259: pop
    //   260: aload_1
    //   261: fconst_0
    //   262: putfield f_19789_ : F
    //   265: aload_1
    //   266: instanceof net/minecraft/world/entity/Mob
    //   269: ifeq -> 286
    //   272: aload_1
    //   273: checkcast net/minecraft/world/entity/Mob
    //   276: astore #33
    //   278: aload #33
    //   280: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   283: goto -> 287
    //   286: aconst_null
    //   287: astore #30
    //   289: aload_1
    //   290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   293: ldc 'cnt1'
    //   295: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   298: dconst_0
    //   299: dcmpl
    //   300: ifne -> 1162
    //   303: aload #30
    //   305: instanceof net/minecraft/world/entity/LivingEntity
    //   308: ifeq -> 341
    //   311: aload #30
    //   313: invokevirtual m_20185_ : ()D
    //   316: aload #30
    //   318: invokevirtual m_20186_ : ()D
    //   321: aload #30
    //   323: invokevirtual m_20206_ : ()F
    //   326: f2d
    //   327: ldc2_w 0.5
    //   330: dmul
    //   331: dadd
    //   332: aload #30
    //   334: invokevirtual m_20189_ : ()D
    //   337: aload_1
    //   338: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   341: aload_1
    //   342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   345: ldc 'cnt3'
    //   347: aload_1
    //   348: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   351: ldc 'cnt3'
    //   353: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   356: dconst_1
    //   357: dadd
    //   358: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   361: aload_1
    //   362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   365: ldc 'cnt3'
    //   367: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   370: dconst_1
    //   371: dcmpl
    //   372: ifne -> 530
    //   375: aload_1
    //   376: instanceof net/minecraft/world/entity/LivingEntity
    //   379: ifeq -> 421
    //   382: aload_1
    //   383: checkcast net/minecraft/world/entity/LivingEntity
    //   386: astore #33
    //   388: aload #33
    //   390: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   393: invokevirtual m_5776_ : ()Z
    //   396: ifne -> 421
    //   399: aload #33
    //   401: new net/minecraft/world/effect/MobEffectInstance
    //   404: dup
    //   405: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   408: bipush #10
    //   410: bipush #9
    //   412: iconst_0
    //   413: iconst_0
    //   414: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   417: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   420: pop
    //   421: aload_1
    //   422: instanceof net/minecraft/world/entity/LivingEntity
    //   425: ifeq -> 474
    //   428: aload_1
    //   429: checkcast net/minecraft/world/entity/LivingEntity
    //   432: astore #33
    //   434: aload #33
    //   436: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   439: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   442: invokevirtual get : ()Ljava/lang/Object;
    //   445: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   448: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   451: ifeq -> 474
    //   454: aload #33
    //   456: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   459: invokevirtual get : ()Ljava/lang/Object;
    //   462: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   465: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   468: ldc2_w -10.0
    //   471: invokevirtual m_22100_ : (D)V
    //   474: aload_1
    //   475: instanceof net/minecraft/world/entity/LivingEntity
    //   478: ifeq -> 525
    //   481: aload_1
    //   482: checkcast net/minecraft/world/entity/LivingEntity
    //   485: astore #33
    //   487: aload #33
    //   489: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   492: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   495: invokevirtual get : ()Ljava/lang/Object;
    //   498: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   501: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   504: ifeq -> 525
    //   507: aload #33
    //   509: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   512: invokevirtual get : ()Ljava/lang/Object;
    //   515: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   518: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   521: dconst_0
    //   522: invokevirtual m_22100_ : (D)V
    //   525: aload_0
    //   526: aload_1
    //   527: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   530: aload_1
    //   531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   534: ldc 'cnt3'
    //   536: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   539: ldc2_w 10.0
    //   542: dcmpl
    //   543: iflt -> 1162
    //   546: aload #30
    //   548: instanceof net/minecraft/world/entity/LivingEntity
    //   551: ifeq -> 587
    //   554: aload #30
    //   556: invokevirtual m_20185_ : ()D
    //   559: dstore #8
    //   561: aload #30
    //   563: invokevirtual m_20186_ : ()D
    //   566: aload #30
    //   568: invokevirtual m_20206_ : ()F
    //   571: fconst_0
    //   572: fmul
    //   573: f2d
    //   574: dadd
    //   575: dstore #24
    //   577: aload #30
    //   579: invokevirtual m_20189_ : ()D
    //   582: dstore #10
    //   584: goto -> 943
    //   587: ldc2_w 6.0
    //   590: dstore #14
    //   592: iconst_0
    //   593: istore #33
    //   595: iload #33
    //   597: bipush #6
    //   599: if_icmpge -> 943
    //   602: aload_1
    //   603: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   606: new net/minecraft/world/level/ClipContext
    //   609: dup
    //   610: aload_1
    //   611: fconst_1
    //   612: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   615: aload_1
    //   616: fconst_1
    //   617: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   620: aload_1
    //   621: fconst_1
    //   622: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   625: dload #14
    //   627: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   630: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   633: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   636: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   639: aload_1
    //   640: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   643: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   646: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   649: invokevirtual m_123341_ : ()I
    //   652: i2d
    //   653: dstore #8
    //   655: aload_1
    //   656: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   659: new net/minecraft/world/level/ClipContext
    //   662: dup
    //   663: aload_1
    //   664: fconst_1
    //   665: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   668: aload_1
    //   669: fconst_1
    //   670: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   673: aload_1
    //   674: fconst_1
    //   675: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   678: dload #14
    //   680: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   683: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   686: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   689: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   692: aload_1
    //   693: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   696: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   699: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   702: invokevirtual m_123342_ : ()I
    //   705: i2d
    //   706: dstore #24
    //   708: aload_1
    //   709: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   712: new net/minecraft/world/level/ClipContext
    //   715: dup
    //   716: aload_1
    //   717: fconst_1
    //   718: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   721: aload_1
    //   722: fconst_1
    //   723: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   726: aload_1
    //   727: fconst_1
    //   728: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   731: dload #14
    //   733: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   736: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   739: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   742: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   745: aload_1
    //   746: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   749: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   752: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   755: invokevirtual m_123343_ : ()I
    //   758: i2d
    //   759: dstore #10
    //   761: new net/minecraft/world/phys/Vec3
    //   764: dup
    //   765: dload #8
    //   767: dload #24
    //   769: dload #10
    //   771: invokespecial <init> : (DDD)V
    //   774: astore #34
    //   776: aload_0
    //   777: ldc net/minecraft/world/entity/Entity
    //   779: new net/minecraft/world/phys/AABB
    //   782: dup
    //   783: aload #34
    //   785: aload #34
    //   787: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   790: ldc2_w 6.0
    //   793: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   796: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   801: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   806: astore #35
    //   808: aload #35
    //   810: invokeinterface iterator : ()Ljava/util/Iterator;
    //   815: astore #36
    //   817: aload #36
    //   819: invokeinterface hasNext : ()Z
    //   824: ifeq -> 921
    //   827: aload #36
    //   829: invokeinterface next : ()Ljava/lang/Object;
    //   834: checkcast net/minecraft/world/entity/Entity
    //   837: astore #37
    //   839: aload_1
    //   840: aload #37
    //   842: if_acmpeq -> 918
    //   845: aload_0
    //   846: aload_1
    //   847: aload #37
    //   849: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   852: ifeq -> 918
    //   855: aload #37
    //   857: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   860: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   863: new net/minecraft/resources/ResourceLocation
    //   866: dup
    //   867: ldc_w 'forge:ranged_ammo'
    //   870: invokespecial <init> : (Ljava/lang/String;)V
    //   873: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   876: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   879: ifne -> 918
    //   882: iconst_1
    //   883: istore #31
    //   885: aload #37
    //   887: invokevirtual m_20185_ : ()D
    //   890: dstore #8
    //   892: aload #37
    //   894: invokevirtual m_20186_ : ()D
    //   897: aload #37
    //   899: invokevirtual m_20206_ : ()F
    //   902: fconst_0
    //   903: fmul
    //   904: f2d
    //   905: dadd
    //   906: dstore #24
    //   908: aload #37
    //   910: invokevirtual m_20189_ : ()D
    //   913: dstore #10
    //   915: goto -> 921
    //   918: goto -> 817
    //   921: iload #31
    //   923: ifeq -> 929
    //   926: goto -> 943
    //   929: dload #14
    //   931: ldc2_w 6.0
    //   934: dadd
    //   935: dstore #14
    //   937: iinc #33, 1
    //   940: goto -> 595
    //   943: dload #8
    //   945: aload_1
    //   946: invokevirtual m_20185_ : ()D
    //   949: dsub
    //   950: dstore #22
    //   952: dload #24
    //   954: aload_1
    //   955: invokevirtual m_20186_ : ()D
    //   958: aload_1
    //   959: invokevirtual m_20206_ : ()F
    //   962: fconst_0
    //   963: fmul
    //   964: f2d
    //   965: dadd
    //   966: dsub
    //   967: dstore #18
    //   969: dload #10
    //   971: aload_1
    //   972: invokevirtual m_20189_ : ()D
    //   975: dsub
    //   976: dstore #20
    //   978: dload #22
    //   980: dload #22
    //   982: dmul
    //   983: dload #18
    //   985: dload #18
    //   987: dmul
    //   988: dadd
    //   989: dload #20
    //   991: dload #20
    //   993: dmul
    //   994: dadd
    //   995: invokestatic sqrt : (D)D
    //   998: dstore #4
    //   1000: dload #4
    //   1002: dconst_1
    //   1003: dcmpl
    //   1004: ifle -> 1028
    //   1007: dload #22
    //   1009: dload #4
    //   1011: ddiv
    //   1012: dstore #22
    //   1014: dload #18
    //   1016: dload #4
    //   1018: ddiv
    //   1019: dstore #18
    //   1021: dload #20
    //   1023: dload #4
    //   1025: ddiv
    //   1026: dstore #20
    //   1028: aload_1
    //   1029: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1032: ldc_w 'x_power'
    //   1035: dload #22
    //   1037: dconst_1
    //   1038: dmul
    //   1039: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1042: aload_1
    //   1043: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1046: ldc_w 'z_power'
    //   1049: dload #20
    //   1051: dconst_1
    //   1052: dmul
    //   1053: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1056: aload_1
    //   1057: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1060: ldc_w 'cnt7'
    //   1063: dload #4
    //   1065: ldc2_w 2.0
    //   1068: ddiv
    //   1069: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1072: aload_1
    //   1073: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1076: ldc_w 'cnt9'
    //   1079: dload #24
    //   1081: aload_1
    //   1082: invokevirtual m_20186_ : ()D
    //   1085: aload_1
    //   1086: invokevirtual m_20206_ : ()F
    //   1089: fconst_0
    //   1090: fmul
    //   1091: f2d
    //   1092: dadd
    //   1093: dsub
    //   1094: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1097: aload_1
    //   1098: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1101: ldc_w 'cnt10'
    //   1104: dload #4
    //   1106: invokestatic sqrt : (D)D
    //   1109: ldc2_w 3.0
    //   1112: dmul
    //   1113: ldc2_w 3.0
    //   1116: invokestatic max : (DD)D
    //   1119: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1122: aload_1
    //   1123: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1126: ldc_w 'yaw'
    //   1129: aload_1
    //   1130: invokevirtual m_146908_ : ()F
    //   1133: f2d
    //   1134: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1137: aload_1
    //   1138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1141: ldc_w 'pitch'
    //   1144: aload_1
    //   1145: invokevirtual m_146909_ : ()F
    //   1148: f2d
    //   1149: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1152: aload_1
    //   1153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1156: ldc 'cnt1'
    //   1158: dconst_1
    //   1159: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1162: aload_1
    //   1163: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1166: ldc 'cnt1'
    //   1168: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1171: dconst_0
    //   1172: dcmpl
    //   1173: ifeq -> 3885
    //   1176: aload #30
    //   1178: instanceof net/minecraft/world/entity/LivingEntity
    //   1181: ifeq -> 1294
    //   1184: aload_1
    //   1185: astore #33
    //   1187: aload #33
    //   1189: aload_1
    //   1190: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1193: ldc_w 'yaw'
    //   1196: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1199: d2f
    //   1200: invokevirtual m_146922_ : (F)V
    //   1203: aload #33
    //   1205: aload_1
    //   1206: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1209: ldc_w 'pitch'
    //   1212: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1215: d2f
    //   1216: invokevirtual m_146926_ : (F)V
    //   1219: aload #33
    //   1221: aload #33
    //   1223: invokevirtual m_146908_ : ()F
    //   1226: invokevirtual m_5618_ : (F)V
    //   1229: aload #33
    //   1231: aload #33
    //   1233: invokevirtual m_146908_ : ()F
    //   1236: invokevirtual m_5616_ : (F)V
    //   1239: aload #33
    //   1241: aload #33
    //   1243: invokevirtual m_146908_ : ()F
    //   1246: putfield f_19859_ : F
    //   1249: aload #33
    //   1251: aload #33
    //   1253: invokevirtual m_146909_ : ()F
    //   1256: putfield f_19860_ : F
    //   1259: aload #33
    //   1261: instanceof net/minecraft/world/entity/LivingEntity
    //   1264: ifeq -> 1294
    //   1267: aload #33
    //   1269: checkcast net/minecraft/world/entity/LivingEntity
    //   1272: astore #34
    //   1274: aload #34
    //   1276: aload #34
    //   1278: invokevirtual m_146908_ : ()F
    //   1281: putfield f_20884_ : F
    //   1284: aload #34
    //   1286: aload #34
    //   1288: invokevirtual m_146908_ : ()F
    //   1291: putfield f_20886_ : F
    //   1294: aload_1
    //   1295: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1298: ldc 'cnt1'
    //   1300: aload_1
    //   1301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1304: ldc 'cnt1'
    //   1306: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1309: dconst_1
    //   1310: dadd
    //   1311: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1314: aload_1
    //   1315: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1318: ldc_w 'cnt5'
    //   1321: aload_1
    //   1322: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1325: ldc_w 'cnt5'
    //   1328: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1331: dconst_1
    //   1332: dadd
    //   1333: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1336: aload_1
    //   1337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1340: ldc_w 'y_power'
    //   1343: aload_1
    //   1344: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1347: ldc_w 'cnt9'
    //   1350: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1353: aload_1
    //   1354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1357: ldc_w 'cnt7'
    //   1360: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1363: ddiv
    //   1364: aload_1
    //   1365: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1368: ldc_w 'cnt10'
    //   1371: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1374: ldc2_w 4.0
    //   1377: dmul
    //   1378: aload_1
    //   1379: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1382: ldc_w 'cnt7'
    //   1385: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1388: ddiv
    //   1389: dadd
    //   1390: aload_1
    //   1391: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1394: ldc_w 'cnt10'
    //   1397: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1400: ldc2_w 8.0
    //   1403: dmul
    //   1404: aload_1
    //   1405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1408: ldc_w 'cnt7'
    //   1411: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1414: aload_1
    //   1415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1418: ldc_w 'cnt7'
    //   1421: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1424: dmul
    //   1425: ddiv
    //   1426: aload_1
    //   1427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1430: ldc_w 'cnt5'
    //   1433: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1436: dconst_0
    //   1437: dsub
    //   1438: dmul
    //   1439: dsub
    //   1440: ldc2_w 0.5
    //   1443: dmul
    //   1444: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1447: aload_1
    //   1448: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1451: ldc_w 'cnt4'
    //   1454: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1457: dconst_0
    //   1458: dcmpl
    //   1459: ifne -> 2470
    //   1462: aload_1
    //   1463: instanceof net/minecraft/world/entity/LivingEntity
    //   1466: ifeq -> 1515
    //   1469: aload_1
    //   1470: checkcast net/minecraft/world/entity/LivingEntity
    //   1473: astore #33
    //   1475: aload #33
    //   1477: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1480: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1483: invokevirtual get : ()Ljava/lang/Object;
    //   1486: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1489: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1492: ifeq -> 1515
    //   1495: aload #33
    //   1497: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1500: invokevirtual get : ()Ljava/lang/Object;
    //   1503: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1506: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1509: ldc2_w -8.0
    //   1512: invokevirtual m_22100_ : (D)V
    //   1515: aload_1
    //   1516: instanceof net/minecraft/world/entity/LivingEntity
    //   1519: ifeq -> 1568
    //   1522: aload_1
    //   1523: checkcast net/minecraft/world/entity/LivingEntity
    //   1526: astore #33
    //   1528: aload #33
    //   1530: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1533: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1536: invokevirtual get : ()Ljava/lang/Object;
    //   1539: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1542: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1545: ifeq -> 1568
    //   1548: aload #33
    //   1550: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1553: invokevirtual get : ()Ljava/lang/Object;
    //   1556: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1559: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1562: ldc2_w 2.0
    //   1565: invokevirtual m_22100_ : (D)V
    //   1568: aload_0
    //   1569: aload_1
    //   1570: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1573: aload_1
    //   1574: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1577: ldc_w 'x_power'
    //   1580: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1583: ldc2_w 2.0
    //   1586: dmul
    //   1587: dstore #22
    //   1589: aload_1
    //   1590: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1593: ldc_w 'y_power'
    //   1596: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1599: ldc2_w 2.0
    //   1602: dmul
    //   1603: dstore #18
    //   1605: aload_1
    //   1606: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1609: ldc_w 'z_power'
    //   1612: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1615: ldc2_w 2.0
    //   1618: dmul
    //   1619: dstore #20
    //   1621: aload_1
    //   1622: new net/minecraft/world/phys/Vec3
    //   1625: dup
    //   1626: dload #22
    //   1628: dload #18
    //   1630: dload #20
    //   1632: invokespecial <init> : (DDD)V
    //   1635: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1638: dload #22
    //   1640: dload #22
    //   1642: dmul
    //   1643: dload #18
    //   1645: dload #18
    //   1647: dmul
    //   1648: dadd
    //   1649: dload #20
    //   1651: dload #20
    //   1653: dmul
    //   1654: dadd
    //   1655: invokestatic sqrt : (D)D
    //   1658: dstore #14
    //   1660: dload #14
    //   1662: dconst_0
    //   1663: dcmpl
    //   1664: ifeq -> 1688
    //   1667: dload #22
    //   1669: dload #14
    //   1671: ddiv
    //   1672: dstore #22
    //   1674: dload #18
    //   1676: dload #14
    //   1678: ddiv
    //   1679: dstore #18
    //   1681: dload #20
    //   1683: dload #14
    //   1685: ddiv
    //   1686: dstore #20
    //   1688: aload_1
    //   1689: invokevirtual m_20185_ : ()D
    //   1692: dstore #8
    //   1694: aload_1
    //   1695: invokevirtual m_20186_ : ()D
    //   1698: aload_1
    //   1699: invokevirtual m_20206_ : ()F
    //   1702: f2d
    //   1703: ldc2_w 0.5
    //   1706: dmul
    //   1707: dadd
    //   1708: dstore #24
    //   1710: aload_1
    //   1711: invokevirtual m_20189_ : ()D
    //   1714: dstore #10
    //   1716: aload_1
    //   1717: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1720: ldc_w 'x_knockback'
    //   1723: aload_1
    //   1724: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1727: invokevirtual m_7096_ : ()D
    //   1730: ldc2_w 1.1
    //   1733: dmul
    //   1734: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1737: aload_1
    //   1738: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1741: ldc_w 'y_knockback'
    //   1744: aload_1
    //   1745: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1748: invokevirtual m_7098_ : ()D
    //   1751: ldc2_w 1.1
    //   1754: dmul
    //   1755: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1758: aload_1
    //   1759: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1762: ldc_w 'z_knockback'
    //   1765: aload_1
    //   1766: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1769: invokevirtual m_7094_ : ()D
    //   1772: ldc2_w 1.1
    //   1775: dmul
    //   1776: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1779: iconst_0
    //   1780: istore #33
    //   1782: iload #33
    //   1784: dload #14
    //   1786: dconst_1
    //   1787: invokestatic max : (DD)D
    //   1790: d2i
    //   1791: if_icmpge -> 2073
    //   1794: aload_1
    //   1795: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1798: ldc_w 'Damage'
    //   1801: ldc2_w 9.0
    //   1804: dload #16
    //   1806: dmul
    //   1807: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1810: aload_1
    //   1811: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1814: ldc_w 'Range'
    //   1817: ldc2_w 3.0
    //   1820: dload #6
    //   1822: dmul
    //   1823: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1826: aload_1
    //   1827: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1830: ldc_w 'knockback'
    //   1833: ldc2_w 0.6
    //   1836: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1839: aload_1
    //   1840: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1843: ldc_w 'attack'
    //   1846: iconst_1
    //   1847: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1850: aload_0
    //   1851: dload #8
    //   1853: dload #24
    //   1855: dload #10
    //   1857: aload_1
    //   1858: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1861: new net/minecraft/world/phys/Vec3
    //   1864: dup
    //   1865: dload #8
    //   1867: dload #24
    //   1869: dload #10
    //   1871: invokespecial <init> : (DDD)V
    //   1874: astore #34
    //   1876: aload_0
    //   1877: ldc net/minecraft/world/entity/Entity
    //   1879: new net/minecraft/world/phys/AABB
    //   1882: dup
    //   1883: aload #34
    //   1885: aload #34
    //   1887: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1890: aload_1
    //   1891: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1894: ldc_w 'Range'
    //   1897: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1900: ldc2_w 2.0
    //   1903: ddiv
    //   1904: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1907: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1912: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1917: astore #35
    //   1919: aload #35
    //   1921: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1926: astore #36
    //   1928: aload #36
    //   1930: invokeinterface hasNext : ()Z
    //   1935: ifeq -> 2018
    //   1938: aload #36
    //   1940: invokeinterface next : ()Ljava/lang/Object;
    //   1945: checkcast net/minecraft/world/entity/Entity
    //   1948: astore #37
    //   1950: aload_1
    //   1951: aload #37
    //   1953: if_acmpeq -> 2015
    //   1956: aload #37
    //   1958: instanceof net/minecraft/world/entity/LivingEntity
    //   1961: ifeq -> 2015
    //   1964: aload #37
    //   1966: invokevirtual m_6084_ : ()Z
    //   1969: ifeq -> 2015
    //   1972: aload #37
    //   1974: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1977: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1980: new net/minecraft/resources/ResourceLocation
    //   1983: dup
    //   1984: ldc_w 'forge:ranged_ammo'
    //   1987: invokespecial <init> : (Ljava/lang/String;)V
    //   1990: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1993: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1996: ifne -> 2015
    //   1999: aload_0
    //   2000: aload_1
    //   2001: aload #37
    //   2003: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   2006: ifeq -> 2015
    //   2009: iconst_1
    //   2010: istore #32
    //   2012: goto -> 2018
    //   2015: goto -> 1928
    //   2018: iload #32
    //   2020: ifeq -> 2046
    //   2023: aload_1
    //   2024: new net/minecraft/world/phys/Vec3
    //   2027: dup
    //   2028: dconst_0
    //   2029: aload_1
    //   2030: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2033: invokevirtual m_7098_ : ()D
    //   2036: dconst_0
    //   2037: invokespecial <init> : (DDD)V
    //   2040: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2043: goto -> 2073
    //   2046: dload #8
    //   2048: dload #22
    //   2050: dadd
    //   2051: dstore #8
    //   2053: dload #24
    //   2055: dload #18
    //   2057: dadd
    //   2058: dstore #24
    //   2060: dload #10
    //   2062: dload #20
    //   2064: dadd
    //   2065: dstore #10
    //   2067: iinc #33, 1
    //   2070: goto -> 1782
    //   2073: aload_1
    //   2074: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2077: ldc_w 'Damage'
    //   2080: ldc2_w 15.0
    //   2083: dload #16
    //   2085: dmul
    //   2086: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2089: aload_1
    //   2090: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2093: ldc_w 'attack'
    //   2096: iconst_1
    //   2097: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2100: aload_1
    //   2101: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2104: aload_1
    //   2105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2108: ldc_w 'x_knockback'
    //   2111: dconst_0
    //   2112: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2115: aload_1
    //   2116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2119: ldc_w 'y_knockback'
    //   2122: dconst_0
    //   2123: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2126: aload_1
    //   2127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2130: ldc_w 'z_knockback'
    //   2133: dconst_0
    //   2134: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2137: aload_1
    //   2138: invokevirtual m_20096_ : ()Z
    //   2141: ifeq -> 2443
    //   2144: aload_1
    //   2145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2148: ldc 'cnt1'
    //   2150: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2153: ldc2_w 5.0
    //   2156: dcmpl
    //   2157: ifle -> 2443
    //   2160: aload_1
    //   2161: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2164: ldc 'cnt1'
    //   2166: dconst_1
    //   2167: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2170: aload_1
    //   2171: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2174: ldc_w 'cnt4'
    //   2177: dconst_1
    //   2178: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2181: aload_1
    //   2182: invokevirtual m_146908_ : ()F
    //   2185: ldc_w 90.0
    //   2188: fadd
    //   2189: f2d
    //   2190: invokestatic toRadians : (D)D
    //   2193: dstore #12
    //   2195: dconst_0
    //   2196: invokestatic toRadians : (D)D
    //   2199: dstore #26
    //   2201: fconst_1
    //   2202: aload_1
    //   2203: invokevirtual m_20205_ : ()F
    //   2206: fmul
    //   2207: f2d
    //   2208: dstore #4
    //   2210: aload_1
    //   2211: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2214: ldc_w 'x_pos'
    //   2217: aload_1
    //   2218: invokevirtual m_20185_ : ()D
    //   2221: dload #12
    //   2223: invokestatic cos : (D)D
    //   2226: dload #26
    //   2228: invokestatic cos : (D)D
    //   2231: dmul
    //   2232: dload #4
    //   2234: dmul
    //   2235: dadd
    //   2236: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2239: aload_1
    //   2240: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2243: ldc_w 'y_pos'
    //   2246: aload_1
    //   2247: invokevirtual m_20186_ : ()D
    //   2250: dload #26
    //   2252: invokestatic sin : (D)D
    //   2255: ldc2_w -1.0
    //   2258: dmul
    //   2259: dload #4
    //   2261: dmul
    //   2262: dadd
    //   2263: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2266: aload_1
    //   2267: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2270: ldc_w 'z_pos'
    //   2273: aload_1
    //   2274: invokevirtual m_20189_ : ()D
    //   2277: dload #12
    //   2279: invokestatic sin : (D)D
    //   2282: dload #26
    //   2284: invokestatic cos : (D)D
    //   2287: dmul
    //   2288: dload #4
    //   2290: dmul
    //   2291: dadd
    //   2292: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2295: aload_1
    //   2296: new net/minecraft/world/phys/Vec3
    //   2299: dup
    //   2300: dconst_0
    //   2301: dconst_0
    //   2302: dconst_0
    //   2303: invokespecial <init> : (DDD)V
    //   2306: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2309: aload_1
    //   2310: instanceof net/minecraft/world/entity/LivingEntity
    //   2313: ifeq -> 2331
    //   2316: aload_1
    //   2317: checkcast net/minecraft/world/entity/LivingEntity
    //   2320: astore #33
    //   2322: aload #33
    //   2324: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2327: iconst_1
    //   2328: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   2331: aload_1
    //   2332: instanceof net/minecraft/world/entity/LivingEntity
    //   2335: ifeq -> 2384
    //   2338: aload_1
    //   2339: checkcast net/minecraft/world/entity/LivingEntity
    //   2342: astore #33
    //   2344: aload #33
    //   2346: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2349: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2352: invokevirtual get : ()Ljava/lang/Object;
    //   2355: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2358: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2361: ifeq -> 2384
    //   2364: aload #33
    //   2366: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2369: invokevirtual get : ()Ljava/lang/Object;
    //   2372: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2375: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2378: ldc2_w 4.0
    //   2381: invokevirtual m_22100_ : (D)V
    //   2384: aload_1
    //   2385: instanceof net/minecraft/world/entity/LivingEntity
    //   2388: ifeq -> 2435
    //   2391: aload_1
    //   2392: checkcast net/minecraft/world/entity/LivingEntity
    //   2395: astore #33
    //   2397: aload #33
    //   2399: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2402: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2405: invokevirtual get : ()Ljava/lang/Object;
    //   2408: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2411: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2414: ifeq -> 2435
    //   2417: aload #33
    //   2419: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2422: invokevirtual get : ()Ljava/lang/Object;
    //   2425: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2428: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2431: dconst_0
    //   2432: invokevirtual m_22100_ : (D)V
    //   2435: aload_0
    //   2436: aload_1
    //   2437: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2440: goto -> 2470
    //   2443: aload_1
    //   2444: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2447: ldc 'cnt1'
    //   2449: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2452: ldc2_w 80.0
    //   2455: dcmpl
    //   2456: ifle -> 2470
    //   2459: aload_1
    //   2460: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2463: ldc_w 'skill'
    //   2466: dconst_0
    //   2467: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2470: aload_1
    //   2471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2474: ldc_w 'cnt4'
    //   2477: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2480: dconst_0
    //   2481: dcmpl
    //   2482: ifle -> 3874
    //   2485: aload_1
    //   2486: instanceof net/minecraft/world/entity/player/Player
    //   2489: ifeq -> 2506
    //   2492: aload_1
    //   2493: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2496: ldc 'cnt1'
    //   2498: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2501: dconst_1
    //   2502: dcmpl
    //   2503: ifne -> 2615
    //   2506: aload_1
    //   2507: instanceof net/minecraft/world/entity/LivingEntity
    //   2510: ifeq -> 2559
    //   2513: aload_1
    //   2514: checkcast net/minecraft/world/entity/LivingEntity
    //   2517: astore #33
    //   2519: aload #33
    //   2521: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2524: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2527: invokevirtual get : ()Ljava/lang/Object;
    //   2530: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2533: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2536: ifeq -> 2559
    //   2539: aload #33
    //   2541: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2544: invokevirtual get : ()Ljava/lang/Object;
    //   2547: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2550: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2553: ldc2_w 4.0
    //   2556: invokevirtual m_22100_ : (D)V
    //   2559: aload_1
    //   2560: instanceof net/minecraft/world/entity/LivingEntity
    //   2563: ifeq -> 2610
    //   2566: aload_1
    //   2567: checkcast net/minecraft/world/entity/LivingEntity
    //   2570: astore #33
    //   2572: aload #33
    //   2574: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2577: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2580: invokevirtual get : ()Ljava/lang/Object;
    //   2583: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2586: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2589: ifeq -> 2610
    //   2592: aload #33
    //   2594: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2597: invokevirtual get : ()Ljava/lang/Object;
    //   2600: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2603: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2606: dconst_0
    //   2607: invokevirtual m_22100_ : (D)V
    //   2610: aload_0
    //   2611: aload_1
    //   2612: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2615: aload_1
    //   2616: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2619: ldc_w 'x_pos'
    //   2622: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2625: dstore #8
    //   2627: aload_1
    //   2628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2631: ldc_w 'y_pos'
    //   2634: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2637: dstore #24
    //   2639: aload_1
    //   2640: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2643: ldc_w 'z_pos'
    //   2646: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2649: dstore #10
    //   2651: aload_1
    //   2652: instanceof net/minecraft/world/entity/LivingEntity
    //   2655: ifeq -> 2696
    //   2658: aload_1
    //   2659: checkcast net/minecraft/world/entity/LivingEntity
    //   2662: astore #33
    //   2664: aload #33
    //   2666: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2669: invokevirtual m_5776_ : ()Z
    //   2672: ifne -> 2696
    //   2675: aload #33
    //   2677: new net/minecraft/world/effect/MobEffectInstance
    //   2680: dup
    //   2681: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   2684: iconst_2
    //   2685: bipush #9
    //   2687: iconst_0
    //   2688: iconst_0
    //   2689: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2692: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2695: pop
    //   2696: aload_1
    //   2697: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2700: ldc 'cnt1'
    //   2702: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2705: ldc2_w 15.0
    //   2708: dcmpg
    //   2709: ifge -> 3783
    //   2712: aload_1
    //   2713: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2716: ldc 'cnt1'
    //   2718: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2721: ldc2_w 3.0
    //   2724: dcmpg
    //   2725: ifgt -> 3410
    //   2728: aload_0
    //   2729: instanceof net/minecraft/world/level/Level
    //   2732: ifeq -> 2839
    //   2735: aload_0
    //   2736: checkcast net/minecraft/world/level/Level
    //   2739: astore #33
    //   2741: aload #33
    //   2743: invokevirtual m_5776_ : ()Z
    //   2746: ifne -> 2797
    //   2749: aload #33
    //   2751: aconst_null
    //   2752: dload #8
    //   2754: dload #24
    //   2756: dload #10
    //   2758: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2761: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2764: new net/minecraft/resources/ResourceLocation
    //   2767: dup
    //   2768: ldc_w 'entity.lightning_bolt.impact'
    //   2771: invokespecial <init> : (Ljava/lang/String;)V
    //   2774: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2779: checkcast net/minecraft/sounds/SoundEvent
    //   2782: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2785: dload #6
    //   2787: d2f
    //   2788: ldc_w 0.75
    //   2791: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2794: goto -> 2839
    //   2797: aload #33
    //   2799: dload #8
    //   2801: dload #24
    //   2803: dload #10
    //   2805: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2808: new net/minecraft/resources/ResourceLocation
    //   2811: dup
    //   2812: ldc_w 'entity.lightning_bolt.impact'
    //   2815: invokespecial <init> : (Ljava/lang/String;)V
    //   2818: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2823: checkcast net/minecraft/sounds/SoundEvent
    //   2826: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2829: dload #6
    //   2831: d2f
    //   2832: ldc_w 0.75
    //   2835: iconst_0
    //   2836: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2839: aload_0
    //   2840: instanceof net/minecraft/world/level/Level
    //   2843: ifeq -> 2950
    //   2846: aload_0
    //   2847: checkcast net/minecraft/world/level/Level
    //   2850: astore #33
    //   2852: aload #33
    //   2854: invokevirtual m_5776_ : ()Z
    //   2857: ifne -> 2908
    //   2860: aload #33
    //   2862: aconst_null
    //   2863: dload #8
    //   2865: dload #24
    //   2867: dload #10
    //   2869: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2872: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2875: new net/minecraft/resources/ResourceLocation
    //   2878: dup
    //   2879: ldc_w 'entity.lightning_bolt.impact'
    //   2882: invokespecial <init> : (Ljava/lang/String;)V
    //   2885: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2890: checkcast net/minecraft/sounds/SoundEvent
    //   2893: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2896: dload #6
    //   2898: d2f
    //   2899: ldc_w 1.25
    //   2902: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2905: goto -> 2950
    //   2908: aload #33
    //   2910: dload #8
    //   2912: dload #24
    //   2914: dload #10
    //   2916: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2919: new net/minecraft/resources/ResourceLocation
    //   2922: dup
    //   2923: ldc_w 'entity.lightning_bolt.impact'
    //   2926: invokespecial <init> : (Ljava/lang/String;)V
    //   2929: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2934: checkcast net/minecraft/sounds/SoundEvent
    //   2937: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2940: dload #6
    //   2942: d2f
    //   2943: ldc_w 1.25
    //   2946: iconst_0
    //   2947: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2950: aload_0
    //   2951: instanceof net/minecraft/world/level/Level
    //   2954: ifeq -> 3061
    //   2957: aload_0
    //   2958: checkcast net/minecraft/world/level/Level
    //   2961: astore #33
    //   2963: aload #33
    //   2965: invokevirtual m_5776_ : ()Z
    //   2968: ifne -> 3019
    //   2971: aload #33
    //   2973: aconst_null
    //   2974: dload #8
    //   2976: dload #24
    //   2978: dload #10
    //   2980: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2983: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2986: new net/minecraft/resources/ResourceLocation
    //   2989: dup
    //   2990: ldc_w 'entity.lightning_bolt.thunder'
    //   2993: invokespecial <init> : (Ljava/lang/String;)V
    //   2996: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3001: checkcast net/minecraft/sounds/SoundEvent
    //   3004: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3007: dload #6
    //   3009: d2f
    //   3010: ldc_w 0.75
    //   3013: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3016: goto -> 3061
    //   3019: aload #33
    //   3021: dload #8
    //   3023: dload #24
    //   3025: dload #10
    //   3027: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3030: new net/minecraft/resources/ResourceLocation
    //   3033: dup
    //   3034: ldc_w 'entity.lightning_bolt.thunder'
    //   3037: invokespecial <init> : (Ljava/lang/String;)V
    //   3040: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3045: checkcast net/minecraft/sounds/SoundEvent
    //   3048: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3051: dload #6
    //   3053: d2f
    //   3054: ldc_w 0.75
    //   3057: iconst_0
    //   3058: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3061: aload_0
    //   3062: instanceof net/minecraft/world/level/Level
    //   3065: ifeq -> 3172
    //   3068: aload_0
    //   3069: checkcast net/minecraft/world/level/Level
    //   3072: astore #33
    //   3074: aload #33
    //   3076: invokevirtual m_5776_ : ()Z
    //   3079: ifne -> 3130
    //   3082: aload #33
    //   3084: aconst_null
    //   3085: dload #8
    //   3087: dload #24
    //   3089: dload #10
    //   3091: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3094: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3097: new net/minecraft/resources/ResourceLocation
    //   3100: dup
    //   3101: ldc_w 'entity.lightning_bolt.thunder'
    //   3104: invokespecial <init> : (Ljava/lang/String;)V
    //   3107: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3112: checkcast net/minecraft/sounds/SoundEvent
    //   3115: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3118: dload #6
    //   3120: d2f
    //   3121: ldc_w 1.25
    //   3124: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3127: goto -> 3172
    //   3130: aload #33
    //   3132: dload #8
    //   3134: dload #24
    //   3136: dload #10
    //   3138: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3141: new net/minecraft/resources/ResourceLocation
    //   3144: dup
    //   3145: ldc_w 'entity.lightning_bolt.thunder'
    //   3148: invokespecial <init> : (Ljava/lang/String;)V
    //   3151: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3156: checkcast net/minecraft/sounds/SoundEvent
    //   3159: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3162: dload #6
    //   3164: d2f
    //   3165: ldc_w 1.25
    //   3168: iconst_0
    //   3169: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3172: aload_1
    //   3173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3176: ldc 'cnt1'
    //   3178: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3181: ldc2_w 2.0
    //   3184: dcmpg
    //   3185: ifgt -> 3410
    //   3188: aload_0
    //   3189: instanceof net/minecraft/world/level/Level
    //   3192: ifeq -> 3299
    //   3195: aload_0
    //   3196: checkcast net/minecraft/world/level/Level
    //   3199: astore #33
    //   3201: aload #33
    //   3203: invokevirtual m_5776_ : ()Z
    //   3206: ifne -> 3257
    //   3209: aload #33
    //   3211: aconst_null
    //   3212: dload #8
    //   3214: dload #24
    //   3216: dload #10
    //   3218: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3221: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3224: new net/minecraft/resources/ResourceLocation
    //   3227: dup
    //   3228: ldc_w 'entity.zombie.break_wooden_door'
    //   3231: invokespecial <init> : (Ljava/lang/String;)V
    //   3234: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3239: checkcast net/minecraft/sounds/SoundEvent
    //   3242: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3245: dload #6
    //   3247: d2f
    //   3248: ldc_w 0.5
    //   3251: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3254: goto -> 3299
    //   3257: aload #33
    //   3259: dload #8
    //   3261: dload #24
    //   3263: dload #10
    //   3265: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3268: new net/minecraft/resources/ResourceLocation
    //   3271: dup
    //   3272: ldc_w 'entity.zombie.break_wooden_door'
    //   3275: invokespecial <init> : (Ljava/lang/String;)V
    //   3278: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3283: checkcast net/minecraft/sounds/SoundEvent
    //   3286: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3289: dload #6
    //   3291: d2f
    //   3292: ldc_w 0.5
    //   3295: iconst_0
    //   3296: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3299: aload_0
    //   3300: instanceof net/minecraft/world/level/Level
    //   3303: ifeq -> 3410
    //   3306: aload_0
    //   3307: checkcast net/minecraft/world/level/Level
    //   3310: astore #33
    //   3312: aload #33
    //   3314: invokevirtual m_5776_ : ()Z
    //   3317: ifne -> 3368
    //   3320: aload #33
    //   3322: aconst_null
    //   3323: dload #8
    //   3325: dload #24
    //   3327: dload #10
    //   3329: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3332: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3335: new net/minecraft/resources/ResourceLocation
    //   3338: dup
    //   3339: ldc_w 'entity.zombie.break_wooden_door'
    //   3342: invokespecial <init> : (Ljava/lang/String;)V
    //   3345: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3350: checkcast net/minecraft/sounds/SoundEvent
    //   3353: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3356: dload #6
    //   3358: d2f
    //   3359: ldc_w 0.75
    //   3362: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3365: goto -> 3410
    //   3368: aload #33
    //   3370: dload #8
    //   3372: dload #24
    //   3374: dload #10
    //   3376: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3379: new net/minecraft/resources/ResourceLocation
    //   3382: dup
    //   3383: ldc_w 'entity.zombie.break_wooden_door'
    //   3386: invokespecial <init> : (Ljava/lang/String;)V
    //   3389: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3394: checkcast net/minecraft/sounds/SoundEvent
    //   3397: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3400: dload #6
    //   3402: d2f
    //   3403: ldc_w 0.75
    //   3406: iconst_0
    //   3407: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3410: aload_1
    //   3411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3414: ldc 'cnt1'
    //   3416: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3419: ldc2_w 5.0
    //   3422: dcmpg
    //   3423: ifge -> 3592
    //   3426: aload_1
    //   3427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3430: ldc_w 'y_knockback'
    //   3433: ldc2_w 0.5
    //   3436: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3439: aload_1
    //   3440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3443: ldc 'cnt6'
    //   3445: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3448: dstore #28
    //   3450: aload_1
    //   3451: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3454: ldc 'cnt6'
    //   3456: ldc2_w -1.0
    //   3459: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3462: aload_1
    //   3463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3466: ldc_w 'Damage'
    //   3469: ldc2_w 24.0
    //   3472: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3475: aload_1
    //   3476: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3479: ldc_w 'knockback'
    //   3482: dconst_1
    //   3483: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3486: aload_1
    //   3487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3490: ldc_w 'Range'
    //   3493: ldc2_w 8.0
    //   3496: dload #6
    //   3498: dmul
    //   3499: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3502: aload_1
    //   3503: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3506: ldc_w 'attack'
    //   3509: iconst_1
    //   3510: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3513: aload_0
    //   3514: dload #8
    //   3516: dload #24
    //   3518: dload #10
    //   3520: aload_1
    //   3521: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3524: aload_1
    //   3525: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3528: ldc 'cnt6'
    //   3530: dload #28
    //   3532: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3535: aload_1
    //   3536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3539: ldc_w 'BlockDamage'
    //   3542: ldc2_w 6.0
    //   3545: dload_2
    //   3546: ldc2_w 16.0
    //   3549: ddiv
    //   3550: dadd
    //   3551: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3554: aload_1
    //   3555: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3558: ldc_w 'BlockRange'
    //   3561: ldc2_w 4.0
    //   3564: dload #6
    //   3566: dmul
    //   3567: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3570: aload_1
    //   3571: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3574: ldc_w 'noParticle'
    //   3577: iconst_1
    //   3578: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3581: aload_0
    //   3582: dload #8
    //   3584: dload #24
    //   3586: dload #10
    //   3588: aload_1
    //   3589: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3592: iconst_0
    //   3593: istore #33
    //   3595: iload #33
    //   3597: ldc2_w 24.0
    //   3600: dload #6
    //   3602: dmul
    //   3603: d2i
    //   3604: if_icmpge -> 3672
    //   3607: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3610: dconst_0
    //   3611: ldc2_w 4.0
    //   3614: dload #6
    //   3616: dmul
    //   3617: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3620: dstore #4
    //   3622: aload_0
    //   3623: dconst_1
    //   3624: ldc2_w 90.0
    //   3627: dload #4
    //   3629: dload #4
    //   3631: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3634: dconst_1
    //   3635: ldc2_w 8.0
    //   3638: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3641: dload #8
    //   3643: dload #8
    //   3645: dconst_0
    //   3646: dadd
    //   3647: dload #24
    //   3649: dload #24
    //   3651: dconst_1
    //   3652: dadd
    //   3653: dconst_0
    //   3654: dload #10
    //   3656: dload #10
    //   3658: dconst_0
    //   3659: dadd
    //   3660: ldc_w 'minecraft:crit'
    //   3663: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   3666: iinc #33, 1
    //   3669: goto -> 3595
    //   3672: iconst_0
    //   3673: istore #33
    //   3675: iload #33
    //   3677: ldc2_w 8.0
    //   3680: dload #6
    //   3682: dmul
    //   3683: d2i
    //   3684: if_icmpge -> 3783
    //   3687: aload_0
    //   3688: dconst_1
    //   3689: ldc2_w 90.0
    //   3692: dconst_0
    //   3693: ldc2_w 2.0
    //   3696: ldc2_w 8.0
    //   3699: dload #8
    //   3701: dload #8
    //   3703: dconst_0
    //   3704: dadd
    //   3705: dload #24
    //   3707: dload #24
    //   3709: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3712: dconst_0
    //   3713: dconst_1
    //   3714: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3717: dadd
    //   3718: dconst_0
    //   3719: dload #10
    //   3721: dload #10
    //   3723: dconst_0
    //   3724: dadd
    //   3725: ldc_w 'minecraft:crit'
    //   3728: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   3731: aload_0
    //   3732: dconst_1
    //   3733: ldc2_w 90.0
    //   3736: dconst_0
    //   3737: ldc2_w 2.0
    //   3740: ldc2_w 4.0
    //   3743: dload #8
    //   3745: dload #8
    //   3747: dconst_0
    //   3748: dadd
    //   3749: dload #24
    //   3751: dload #24
    //   3753: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3756: dconst_0
    //   3757: ldc2_w 0.5
    //   3760: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3763: dadd
    //   3764: dconst_0
    //   3765: dload #10
    //   3767: dload #10
    //   3769: dconst_0
    //   3770: dadd
    //   3771: ldc_w 'minecraft:cloud'
    //   3774: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   3777: iinc #33, 1
    //   3780: goto -> 3675
    //   3783: aload_1
    //   3784: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3787: ldc 'cnt1'
    //   3789: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3792: ldc2_w 5.0
    //   3795: dcmpl
    //   3796: ifne -> 3847
    //   3799: aload_1
    //   3800: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3803: ldc_w 'BlockDamage'
    //   3806: ldc2_w 0.33
    //   3809: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3812: aload_1
    //   3813: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3816: ldc_w 'BlockRange'
    //   3819: dload_2
    //   3820: dconst_1
    //   3821: dmul
    //   3822: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3825: aload_1
    //   3826: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3829: ldc_w 'noParticle'
    //   3832: iconst_1
    //   3833: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3836: aload_0
    //   3837: dload #8
    //   3839: dload #24
    //   3841: dload #10
    //   3843: aload_1
    //   3844: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3847: aload_1
    //   3848: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3851: ldc 'cnt1'
    //   3853: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3856: ldc2_w 25.0
    //   3859: dcmpl
    //   3860: ifle -> 3874
    //   3863: aload_1
    //   3864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3867: ldc_w 'skill'
    //   3870: dconst_0
    //   3871: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3874: aload_1
    //   3875: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3878: ldc_w 'attack'
    //   3881: iconst_1
    //   3882: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3885: aload_1
    //   3886: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3889: ldc_w 'old_x'
    //   3892: aload_1
    //   3893: invokevirtual m_20185_ : ()D
    //   3896: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3899: aload_1
    //   3900: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3903: ldc_w 'old_y'
    //   3906: aload_1
    //   3907: invokevirtual m_20186_ : ()D
    //   3910: aload_1
    //   3911: invokevirtual m_20206_ : ()F
    //   3914: f2d
    //   3915: ldc2_w 0.5
    //   3918: dmul
    //   3919: dadd
    //   3920: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3923: aload_1
    //   3924: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3927: ldc_w 'old_z'
    //   3930: aload_1
    //   3931: invokevirtual m_20189_ : ()D
    //   3934: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3937: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #32	-> 0
    //   #33	-> 4
    //   #34	-> 5
    //   #35	-> 7
    //   #36	-> 10
    //   #37	-> 13
    //   #38	-> 16
    //   #39	-> 19
    //   #40	-> 22
    //   #41	-> 25
    //   #42	-> 28
    //   #43	-> 31
    //   #44	-> 34
    //   #45	-> 37
    //   #46	-> 40
    //   #47	-> 43
    //   #48	-> 46
    //   #49	-> 49
    //   #50	-> 52
    //   #51	-> 55
    //   #52	-> 75
    //   #53	-> 121
    //   #54	-> 135
    //   #55	-> 152
    //   #56	-> 158
    //   #57	-> 174
    //   #58	-> 180
    //   #59	-> 193
    //   #60	-> 201
    //   #61	-> 225
    //   #62	-> 260
    //   #63	-> 265
    //   #64	-> 289
    //   #65	-> 303
    //   #66	-> 311
    //   #68	-> 341
    //   #69	-> 361
    //   #70	-> 375
    //   #71	-> 399
    //   #72	-> 421
    //   #73	-> 454
    //   #74	-> 474
    //   #75	-> 507
    //   #76	-> 525
    //   #78	-> 530
    //   #79	-> 546
    //   #80	-> 554
    //   #81	-> 561
    //   #82	-> 577
    //   #84	-> 587
    //   #85	-> 592
    //   #86	-> 602
    //   #87	-> 655
    //   #88	-> 708
    //   #90	-> 761
    //   #91	-> 776
    //   #92	-> 808
    //   #93	-> 839
    //   #94	-> 845
    //   #95	-> 882
    //   #96	-> 885
    //   #97	-> 892
    //   #98	-> 908
    //   #99	-> 915
    //   #102	-> 918
    //   #104	-> 921
    //   #105	-> 926
    //   #107	-> 929
    //   #85	-> 937
    //   #110	-> 943
    //   #111	-> 952
    //   #112	-> 969
    //   #113	-> 978
    //   #114	-> 1000
    //   #115	-> 1007
    //   #116	-> 1014
    //   #117	-> 1021
    //   #119	-> 1028
    //   #120	-> 1042
    //   #121	-> 1056
    //   #122	-> 1072
    //   #123	-> 1097
    //   #124	-> 1122
    //   #125	-> 1137
    //   #126	-> 1152
    //   #129	-> 1162
    //   #130	-> 1176
    //   #132	-> 1184
    //   #133	-> 1187
    //   #134	-> 1203
    //   #135	-> 1219
    //   #136	-> 1229
    //   #137	-> 1239
    //   #138	-> 1249
    //   #139	-> 1259
    //   #140	-> 1274
    //   #141	-> 1284
    //   #145	-> 1294
    //   #146	-> 1314
    //   #147	-> 1336
    //   #148	-> 1344
    //   #149	-> 1391
    //   #147	-> 1444
    //   #150	-> 1447
    //   #151	-> 1462
    //   #152	-> 1495
    //   #153	-> 1515
    //   #154	-> 1548
    //   #155	-> 1568
    //   #156	-> 1573
    //   #157	-> 1589
    //   #158	-> 1605
    //   #159	-> 1621
    //   #160	-> 1638
    //   #161	-> 1660
    //   #162	-> 1667
    //   #163	-> 1674
    //   #164	-> 1681
    //   #166	-> 1688
    //   #167	-> 1694
    //   #168	-> 1710
    //   #169	-> 1716
    //   #170	-> 1737
    //   #171	-> 1758
    //   #172	-> 1779
    //   #173	-> 1794
    //   #174	-> 1810
    //   #175	-> 1826
    //   #176	-> 1839
    //   #177	-> 1850
    //   #179	-> 1861
    //   #180	-> 1876
    //   #181	-> 1919
    //   #182	-> 1950
    //   #183	-> 1956
    //   #184	-> 1964
    //   #185	-> 1999
    //   #186	-> 2009
    //   #187	-> 2012
    //   #192	-> 2015
    //   #194	-> 2018
    //   #195	-> 2023
    //   #196	-> 2043
    //   #198	-> 2046
    //   #199	-> 2053
    //   #200	-> 2060
    //   #172	-> 2067
    //   #202	-> 2073
    //   #203	-> 2089
    //   #204	-> 2100
    //   #205	-> 2104
    //   #206	-> 2115
    //   #207	-> 2126
    //   #208	-> 2137
    //   #209	-> 2160
    //   #210	-> 2170
    //   #211	-> 2181
    //   #212	-> 2195
    //   #213	-> 2201
    //   #214	-> 2210
    //   #215	-> 2239
    //   #216	-> 2266
    //   #217	-> 2295
    //   #218	-> 2309
    //   #219	-> 2322
    //   #220	-> 2331
    //   #221	-> 2364
    //   #222	-> 2384
    //   #223	-> 2417
    //   #224	-> 2435
    //   #226	-> 2443
    //   #227	-> 2459
    //   #231	-> 2470
    //   #232	-> 2485
    //   #233	-> 2506
    //   #234	-> 2539
    //   #235	-> 2559
    //   #236	-> 2592
    //   #237	-> 2610
    //   #239	-> 2615
    //   #240	-> 2627
    //   #241	-> 2639
    //   #242	-> 2651
    //   #243	-> 2675
    //   #244	-> 2696
    //   #245	-> 2712
    //   #246	-> 2728
    //   #247	-> 2741
    //   #248	-> 2749
    //   #250	-> 2797
    //   #253	-> 2839
    //   #254	-> 2852
    //   #255	-> 2860
    //   #257	-> 2908
    //   #260	-> 2950
    //   #261	-> 2963
    //   #262	-> 2971
    //   #264	-> 3019
    //   #267	-> 3061
    //   #268	-> 3074
    //   #269	-> 3082
    //   #271	-> 3130
    //   #274	-> 3172
    //   #275	-> 3188
    //   #276	-> 3201
    //   #277	-> 3209
    //   #279	-> 3257
    //   #282	-> 3299
    //   #283	-> 3312
    //   #284	-> 3320
    //   #286	-> 3368
    //   #291	-> 3410
    //   #292	-> 3426
    //   #293	-> 3439
    //   #294	-> 3450
    //   #295	-> 3462
    //   #296	-> 3475
    //   #297	-> 3486
    //   #298	-> 3502
    //   #299	-> 3513
    //   #300	-> 3524
    //   #301	-> 3535
    //   #302	-> 3554
    //   #303	-> 3570
    //   #304	-> 3581
    //   #306	-> 3592
    //   #307	-> 3607
    //   #308	-> 3622
    //   #306	-> 3666
    //   #310	-> 3672
    //   #311	-> 3687
    //   #312	-> 3731
    //   #310	-> 3777
    //   #315	-> 3783
    //   #316	-> 3799
    //   #317	-> 3812
    //   #318	-> 3825
    //   #319	-> 3836
    //   #321	-> 3847
    //   #322	-> 3863
    //   #325	-> 3874
    //   #327	-> 3885
    //   #328	-> 3899
    //   #329	-> 3923
    //   #330	-> 3937
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   88	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   193	8	33	_entity	Lnet/minecraft/world/entity/Mob;
    //   214	46	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   278	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   388	33	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   434	40	33	_livingEntity23	Lnet/minecraft/world/entity/LivingEntity;
    //   487	38	33	_livingEntity24	Lnet/minecraft/world/entity/LivingEntity;
    //   839	79	37	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   776	145	34	_center	Lnet/minecraft/world/phys/Vec3;
    //   808	113	35	_entfound	Ljava/util/List;
    //   595	348	33	index0	I
    //   1274	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1187	107	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1475	40	33	_livingEntity76	Lnet/minecraft/world/entity/LivingEntity;
    //   1528	40	33	_livingEntity77	Lnet/minecraft/world/entity/LivingEntity;
    //   1950	65	37	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1876	142	34	_center	Lnet/minecraft/world/phys/Vec3;
    //   1919	99	35	_entfound	Ljava/util/List;
    //   1782	291	33	index1	I
    //   2322	9	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2344	40	33	_livingEntity123	Lnet/minecraft/world/entity/LivingEntity;
    //   2397	38	33	_livingEntity124	Lnet/minecraft/world/entity/LivingEntity;
    //   2519	40	33	_livingEntity130	Lnet/minecraft/world/entity/LivingEntity;
    //   2572	38	33	_livingEntity131	Lnet/minecraft/world/entity/LivingEntity;
    //   2664	32	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2741	98	33	_level	Lnet/minecraft/world/level/Level;
    //   2852	98	33	_level	Lnet/minecraft/world/level/Level;
    //   2963	98	33	_level	Lnet/minecraft/world/level/Level;
    //   3074	98	33	_level	Lnet/minecraft/world/level/Level;
    //   3201	98	33	_level	Lnet/minecraft/world/level/Level;
    //   3312	98	33	_level	Lnet/minecraft/world/level/Level;
    //   3595	77	33	index2	I
    //   3675	108	33	index3	I
    //   0	3938	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3938	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	3931	2	strength	D
    //   10	3928	4	distance	D
    //   13	3925	6	range	D
    //   16	3922	8	x_pos	D
    //   19	3919	10	z_pos	D
    //   22	3916	12	yaw	D
    //   25	3913	14	dis	D
    //   28	3910	16	CNT6	D
    //   31	3907	18	y_power	D
    //   34	3904	20	z_power	D
    //   37	3901	22	x_power	D
    //   40	3898	24	y_pos	D
    //   43	3895	26	pitch	D
    //   46	3892	28	old_cnt6	D
    //   49	3889	30	target_entity	Lnet/minecraft/world/entity/Entity;
    //   52	3886	31	SUCCESS	Z
    //   55	3883	32	logic_a	Z
    // Local variable type table:
    //   start	length	slot	name	signature
    //   808	113	35	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   1919	99	35	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackOverheadSuperProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */