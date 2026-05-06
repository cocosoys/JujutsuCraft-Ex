package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueNeedleProcedure {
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
    //   412: bipush #10
    //   414: if_icmpge -> 747
    //   417: aload_1
    //   418: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   421: new net/minecraft/world/level/ClipContext
    //   424: dup
    //   425: aload_1
    //   426: fconst_1
    //   427: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   430: aload_1
    //   431: fconst_1
    //   432: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   435: aload_1
    //   436: fconst_1
    //   437: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   440: dload #13
    //   442: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   445: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   448: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   451: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   454: aload_1
    //   455: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   458: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   461: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   464: invokevirtual m_123341_ : ()I
    //   467: i2d
    //   468: dstore #7
    //   470: aload_1
    //   471: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   474: new net/minecraft/world/level/ClipContext
    //   477: dup
    //   478: aload_1
    //   479: fconst_1
    //   480: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   483: aload_1
    //   484: fconst_1
    //   485: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   488: aload_1
    //   489: fconst_1
    //   490: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   493: dload #13
    //   495: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   498: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   501: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   504: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   507: aload_1
    //   508: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   511: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   514: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   517: invokevirtual m_123342_ : ()I
    //   520: i2d
    //   521: dstore #9
    //   523: aload_1
    //   524: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   527: new net/minecraft/world/level/ClipContext
    //   530: dup
    //   531: aload_1
    //   532: fconst_1
    //   533: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   536: aload_1
    //   537: fconst_1
    //   538: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   541: aload_1
    //   542: fconst_1
    //   543: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   546: dload #13
    //   548: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   551: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   554: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   557: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   560: aload_1
    //   561: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   564: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   567: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   570: invokevirtual m_123343_ : ()I
    //   573: i2d
    //   574: dstore #11
    //   576: new net/minecraft/world/phys/Vec3
    //   579: dup
    //   580: dload #7
    //   582: dload #9
    //   584: dload #11
    //   586: invokespecial <init> : (DDD)V
    //   589: astore #18
    //   591: aload_0
    //   592: ldc net/minecraft/world/entity/Entity
    //   594: new net/minecraft/world/phys/AABB
    //   597: dup
    //   598: aload #18
    //   600: aload #18
    //   602: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   605: ldc2_w 6.0
    //   608: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   611: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   616: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   621: astore #19
    //   623: aload #19
    //   625: invokeinterface iterator : ()Ljava/util/Iterator;
    //   630: astore #20
    //   632: aload #20
    //   634: invokeinterface hasNext : ()Z
    //   639: ifeq -> 726
    //   642: aload #20
    //   644: invokeinterface next : ()Ljava/lang/Object;
    //   649: checkcast net/minecraft/world/entity/Entity
    //   652: astore #21
    //   654: aload_1
    //   655: aload #21
    //   657: if_acmpeq -> 723
    //   660: aload_0
    //   661: aload_1
    //   662: aload #21
    //   664: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   667: ifeq -> 723
    //   670: aload #21
    //   672: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   675: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   678: new net/minecraft/resources/ResourceLocation
    //   681: dup
    //   682: ldc_w 'forge:ranged_ammo'
    //   685: invokespecial <init> : (Ljava/lang/String;)V
    //   688: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   691: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   694: ifne -> 723
    //   697: iconst_1
    //   698: istore_2
    //   699: aload #21
    //   701: invokevirtual m_20185_ : ()D
    //   704: dstore #7
    //   706: aload #21
    //   708: invokevirtual m_20186_ : ()D
    //   711: dstore #9
    //   713: aload #21
    //   715: invokevirtual m_20189_ : ()D
    //   718: dstore #11
    //   720: goto -> 726
    //   723: goto -> 632
    //   726: iload_2
    //   727: ifeq -> 733
    //   730: goto -> 747
    //   733: dload #13
    //   735: ldc2_w 6.0
    //   738: dadd
    //   739: dstore #13
    //   741: iinc #17, 1
    //   744: goto -> 410
    //   747: invokestatic random : ()D
    //   750: ldc2_w 720.0
    //   753: dmul
    //   754: dstore #15
    //   756: invokestatic random : ()D
    //   759: ldc2_w 3.0
    //   762: dmul
    //   763: dstore_3
    //   764: dload #7
    //   766: dload #15
    //   768: invokestatic toRadians : (D)D
    //   771: invokestatic sin : (D)D
    //   774: dload_3
    //   775: dmul
    //   776: dadd
    //   777: dstore #7
    //   779: dload #11
    //   781: dload #15
    //   783: invokestatic toRadians : (D)D
    //   786: invokestatic cos : (D)D
    //   789: dload_3
    //   790: dmul
    //   791: dadd
    //   792: dstore #11
    //   794: iconst_0
    //   795: istore #17
    //   797: iload #17
    //   799: sipush #255
    //   802: if_icmpge -> 955
    //   805: dload #9
    //   807: ldc2_w -64.0
    //   810: dcmpg
    //   811: ifge -> 817
    //   814: goto -> 955
    //   817: aload_0
    //   818: dload #7
    //   820: dload #9
    //   822: dload #11
    //   824: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   827: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   832: invokevirtual m_60815_ : ()Z
    //   835: ifne -> 881
    //   838: aload_0
    //   839: dload #7
    //   841: dload #9
    //   843: dload #11
    //   845: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   848: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   853: new net/minecraft/resources/ResourceLocation
    //   856: dup
    //   857: ldc_w 'jujutsucraft:barrier'
    //   860: invokespecial <init> : (Ljava/lang/String;)V
    //   863: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   866: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   869: ifne -> 881
    //   872: dload #9
    //   874: dconst_1
    //   875: dsub
    //   876: dstore #9
    //   878: goto -> 949
    //   881: aload_0
    //   882: dload #7
    //   884: dload #9
    //   886: dconst_1
    //   887: dadd
    //   888: dload #11
    //   890: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   893: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   898: invokevirtual m_60815_ : ()Z
    //   901: ifne -> 943
    //   904: aload_0
    //   905: dload #7
    //   907: dload #9
    //   909: dconst_1
    //   910: dadd
    //   911: dload #11
    //   913: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   916: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   921: new net/minecraft/resources/ResourceLocation
    //   924: dup
    //   925: ldc_w 'jujutsucraft:barrier'
    //   928: invokespecial <init> : (Ljava/lang/String;)V
    //   931: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   934: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   937: ifne -> 943
    //   940: goto -> 955
    //   943: dload #9
    //   945: dconst_1
    //   946: dadd
    //   947: dstore #9
    //   949: iinc #17, 1
    //   952: goto -> 797
    //   955: bipush #20
    //   957: aload_1
    //   958: instanceof net/minecraft/world/entity/LivingEntity
    //   961: ifeq -> 995
    //   964: aload_1
    //   965: checkcast net/minecraft/world/entity/LivingEntity
    //   968: astore #17
    //   970: aload #17
    //   972: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   975: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   978: ifeq -> 995
    //   981: aload #17
    //   983: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   986: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   989: invokevirtual m_19564_ : ()I
    //   992: goto -> 996
    //   995: iconst_0
    //   996: iconst_2
    //   997: imul
    //   998: iadd
    //   999: i2d
    //   1000: dstore #5
    //   1002: aload_0
    //   1003: instanceof net/minecraft/server/level/ServerLevel
    //   1006: ifeq -> 1460
    //   1009: aload_0
    //   1010: checkcast net/minecraft/server/level/ServerLevel
    //   1013: astore #17
    //   1015: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.NEEDLE : Lnet/minecraftforge/registries/RegistryObject;
    //   1018: invokevirtual get : ()Ljava/lang/Object;
    //   1021: checkcast net/minecraft/world/entity/EntityType
    //   1024: aload #17
    //   1026: aconst_null
    //   1027: aconst_null
    //   1028: dload #7
    //   1030: dload #9
    //   1032: dload #11
    //   1034: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1037: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1040: iconst_0
    //   1041: iconst_0
    //   1042: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1045: astore #18
    //   1047: aload #18
    //   1049: ifnull -> 1460
    //   1052: aload #18
    //   1054: aload_0
    //   1055: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1060: invokeinterface m_188501_ : ()F
    //   1065: ldc_w 360.0
    //   1068: fmul
    //   1069: invokevirtual m_146922_ : (F)V
    //   1072: aload_1
    //   1073: aload #18
    //   1075: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1078: aload #18
    //   1080: astore #19
    //   1082: aload #19
    //   1084: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1087: invokevirtual m_5776_ : ()Z
    //   1090: ifne -> 1185
    //   1093: aload #19
    //   1095: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1098: ifnull -> 1185
    //   1101: aload #19
    //   1103: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1106: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1109: new net/minecraft/commands/CommandSourceStack
    //   1112: dup
    //   1113: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1116: aload #19
    //   1118: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1121: aload #19
    //   1123: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1126: aload #19
    //   1128: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1131: instanceof net/minecraft/server/level/ServerLevel
    //   1134: ifeq -> 1148
    //   1137: aload #19
    //   1139: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1142: checkcast net/minecraft/server/level/ServerLevel
    //   1145: goto -> 1149
    //   1148: aconst_null
    //   1149: iconst_4
    //   1150: aload #19
    //   1152: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1155: invokeinterface getString : ()Ljava/lang/String;
    //   1160: aload #19
    //   1162: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1165: aload #19
    //   1167: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1170: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1173: aload #19
    //   1175: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1178: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1181: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1184: pop
    //   1185: aload #18
    //   1187: astore #19
    //   1189: aload #19
    //   1191: dload #15
    //   1193: ldc2_w 90.0
    //   1196: dadd
    //   1197: d2f
    //   1198: invokevirtual m_146922_ : (F)V
    //   1201: aload #19
    //   1203: invokestatic random : ()D
    //   1206: ldc2_w 20.0
    //   1209: dmul
    //   1210: d2f
    //   1211: invokevirtual m_146926_ : (F)V
    //   1214: aload #19
    //   1216: aload #19
    //   1218: invokevirtual m_146908_ : ()F
    //   1221: invokevirtual m_5618_ : (F)V
    //   1224: aload #19
    //   1226: aload #19
    //   1228: invokevirtual m_146908_ : ()F
    //   1231: invokevirtual m_5616_ : (F)V
    //   1234: aload #19
    //   1236: aload #19
    //   1238: invokevirtual m_146908_ : ()F
    //   1241: putfield f_19859_ : F
    //   1244: aload #19
    //   1246: aload #19
    //   1248: invokevirtual m_146909_ : ()F
    //   1251: putfield f_19860_ : F
    //   1254: aload #19
    //   1256: instanceof net/minecraft/world/entity/LivingEntity
    //   1259: ifeq -> 1289
    //   1262: aload #19
    //   1264: checkcast net/minecraft/world/entity/LivingEntity
    //   1267: astore #20
    //   1269: aload #20
    //   1271: aload #20
    //   1273: invokevirtual m_146908_ : ()F
    //   1276: putfield f_20884_ : F
    //   1279: aload #20
    //   1281: aload #20
    //   1283: invokevirtual m_146908_ : ()F
    //   1286: putfield f_20886_ : F
    //   1289: aload #18
    //   1291: instanceof net/minecraft/world/entity/LivingEntity
    //   1294: ifeq -> 1331
    //   1297: aload #18
    //   1299: checkcast net/minecraft/world/entity/LivingEntity
    //   1302: astore #19
    //   1304: aload #19
    //   1306: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1309: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1312: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1315: ifeq -> 1331
    //   1318: aload #19
    //   1320: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1323: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1326: dload #5
    //   1328: invokevirtual m_22100_ : (D)V
    //   1331: aload #18
    //   1333: instanceof net/minecraft/world/entity/LivingEntity
    //   1336: ifeq -> 1354
    //   1339: aload #18
    //   1341: checkcast net/minecraft/world/entity/LivingEntity
    //   1344: astore #19
    //   1346: aload #19
    //   1348: dload #5
    //   1350: d2f
    //   1351: invokevirtual m_21153_ : (F)V
    //   1354: aload #18
    //   1356: instanceof net/minecraft/world/entity/LivingEntity
    //   1359: ifeq -> 1452
    //   1362: aload #18
    //   1364: checkcast net/minecraft/world/entity/LivingEntity
    //   1367: astore #19
    //   1369: aload #19
    //   1371: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1374: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1377: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1380: ifeq -> 1452
    //   1383: aload #19
    //   1385: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1388: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1391: aload #18
    //   1393: instanceof net/minecraft/world/entity/LivingEntity
    //   1396: ifeq -> 1434
    //   1399: aload #18
    //   1401: checkcast net/minecraft/world/entity/LivingEntity
    //   1404: astore #20
    //   1406: aload #20
    //   1408: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1411: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1414: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1417: ifeq -> 1434
    //   1420: aload #20
    //   1422: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1425: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1428: invokevirtual m_22115_ : ()D
    //   1431: goto -> 1435
    //   1434: dconst_0
    //   1435: aload_1
    //   1436: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1439: ldc 'cnt1'
    //   1441: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1444: ldc2_w 0.02
    //   1447: dmul
    //   1448: dadd
    //   1449: invokevirtual m_22100_ : (D)V
    //   1452: aload #17
    //   1454: aload #18
    //   1456: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1459: pop
    //   1460: aload_1
    //   1461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1464: ldc 'cnt1'
    //   1466: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1469: ldc2_w 10.0
    //   1472: dcmpl
    //   1473: ifle -> 1811
    //   1476: aload_1
    //   1477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1480: ldc_w 'cnt2'
    //   1483: aload_1
    //   1484: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1487: ldc_w 'cnt2'
    //   1490: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1493: dconst_1
    //   1494: dadd
    //   1495: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1498: aload_1
    //   1499: instanceof net/minecraft/world/entity/Mob
    //   1502: ifeq -> 1519
    //   1505: aload_1
    //   1506: checkcast net/minecraft/world/entity/Mob
    //   1509: astore #17
    //   1511: aload #17
    //   1513: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1516: goto -> 1520
    //   1519: aconst_null
    //   1520: instanceof net/minecraft/world/entity/LivingEntity
    //   1523: ifeq -> 1702
    //   1526: aload_1
    //   1527: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1530: ldc_w 'PRESS_Z'
    //   1533: iconst_0
    //   1534: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1537: aload_0
    //   1538: aload_1
    //   1539: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   1542: ldc2_w 6.0
    //   1545: dcmpl
    //   1546: ifle -> 1702
    //   1549: aload_1
    //   1550: instanceof net/minecraft/world/entity/Mob
    //   1553: ifeq -> 1570
    //   1556: aload_1
    //   1557: checkcast net/minecraft/world/entity/Mob
    //   1560: astore #18
    //   1562: aload #18
    //   1564: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1567: goto -> 1571
    //   1570: aconst_null
    //   1571: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1574: ldc_w 'skill'
    //   1577: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1580: dconst_0
    //   1581: dcmpl
    //   1582: ifeq -> 1691
    //   1585: aload_1
    //   1586: instanceof net/minecraft/world/entity/Mob
    //   1589: ifeq -> 1606
    //   1592: aload_1
    //   1593: checkcast net/minecraft/world/entity/Mob
    //   1596: astore #19
    //   1598: aload #19
    //   1600: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1603: goto -> 1607
    //   1606: aconst_null
    //   1607: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1610: ldc_w 'skill'
    //   1613: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1616: dconst_0
    //   1617: dcmpl
    //   1618: ifeq -> 1655
    //   1621: aload_1
    //   1622: instanceof net/minecraft/world/entity/Mob
    //   1625: ifeq -> 1642
    //   1628: aload_1
    //   1629: checkcast net/minecraft/world/entity/Mob
    //   1632: astore #20
    //   1634: aload #20
    //   1636: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1639: goto -> 1643
    //   1642: aconst_null
    //   1643: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1646: ldc_w 'attack'
    //   1649: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1652: ifne -> 1691
    //   1655: aload_1
    //   1656: instanceof net/minecraft/world/entity/Mob
    //   1659: ifeq -> 1676
    //   1662: aload_1
    //   1663: checkcast net/minecraft/world/entity/Mob
    //   1666: astore #21
    //   1668: aload #21
    //   1670: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1673: goto -> 1677
    //   1676: aconst_null
    //   1677: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1680: ldc_w 'Damage'
    //   1683: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1686: dconst_0
    //   1687: dcmpl
    //   1688: ifne -> 1702
    //   1691: aload_1
    //   1692: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1695: ldc_w 'PRESS_Z'
    //   1698: iconst_1
    //   1699: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1702: aload_1
    //   1703: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1706: ldc_w 'PRESS_Z'
    //   1709: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1712: ifeq -> 1772
    //   1715: aload_1
    //   1716: instanceof net/minecraft/world/entity/player/Player
    //   1719: ifeq -> 1783
    //   1722: aload_1
    //   1723: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1726: aconst_null
    //   1727: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1730: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1733: dup
    //   1734: invokespecial <init> : ()V
    //   1737: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1740: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1743: getfield PlayerCursePowerChange : D
    //   1746: dconst_1
    //   1747: dsub
    //   1748: dstore #17
    //   1750: aload_1
    //   1751: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1754: aconst_null
    //   1755: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1758: dload #17
    //   1760: aload_1
    //   1761: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1766: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1769: goto -> 1783
    //   1772: aload_1
    //   1773: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1776: ldc_w 'skill'
    //   1779: dconst_0
    //   1780: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1783: aload_1
    //   1784: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1787: ldc_w 'cnt2'
    //   1790: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1793: ldc2_w 60.0
    //   1796: dcmpl
    //   1797: ifle -> 1811
    //   1800: aload_1
    //   1801: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1804: ldc_w 'skill'
    //   1807: dconst_0
    //   1808: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1811: return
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
    //   #62	-> 417
    //   #63	-> 470
    //   #64	-> 523
    //   #66	-> 576
    //   #67	-> 591
    //   #68	-> 623
    //   #69	-> 654
    //   #70	-> 660
    //   #71	-> 697
    //   #72	-> 699
    //   #73	-> 706
    //   #74	-> 713
    //   #75	-> 720
    //   #78	-> 723
    //   #80	-> 726
    //   #81	-> 730
    //   #83	-> 733
    //   #61	-> 741
    //   #85	-> 747
    //   #86	-> 756
    //   #87	-> 764
    //   #88	-> 779
    //   #89	-> 794
    //   #90	-> 805
    //   #91	-> 814
    //   #92	-> 817
    //   #93	-> 872
    //   #95	-> 881
    //   #96	-> 940
    //   #98	-> 943
    //   #89	-> 949
    //   #102	-> 955
    //   #103	-> 1002
    //   #104	-> 1015
    //   #105	-> 1047
    //   #106	-> 1052
    //   #107	-> 1072
    //   #109	-> 1078
    //   #110	-> 1082
    //   #111	-> 1101
    //   #112	-> 1152
    //   #111	-> 1181
    //   #116	-> 1185
    //   #117	-> 1189
    //   #118	-> 1201
    //   #119	-> 1214
    //   #120	-> 1224
    //   #121	-> 1234
    //   #122	-> 1244
    //   #123	-> 1254
    //   #124	-> 1269
    //   #125	-> 1279
    //   #128	-> 1289
    //   #129	-> 1318
    //   #130	-> 1331
    //   #131	-> 1346
    //   #132	-> 1354
    //   #133	-> 1383
    //   #134	-> 1391
    //   #135	-> 1436
    //   #134	-> 1449
    //   #136	-> 1452
    //   #139	-> 1460
    //   #140	-> 1476
    //   #141	-> 1498
    //   #142	-> 1526
    //   #143	-> 1537
    //   #144	-> 1549
    //   #145	-> 1585
    //   #146	-> 1621
    //   #147	-> 1655
    //   #148	-> 1691
    //   #152	-> 1702
    //   #153	-> 1715
    //   #155	-> 1722
    //   #156	-> 1750
    //   #160	-> 1769
    //   #163	-> 1772
    //   #165	-> 1783
    //   #166	-> 1800
    //   #169	-> 1811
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
    //   654	69	21	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   591	135	18	_center	Lnet/minecraft/world/phys/Vec3;
    //   623	103	19	_entfound	Ljava/util/List;
    //   410	337	17	index0	I
    //   797	158	17	index1	I
    //   970	25	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1082	103	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   1269	20	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1189	100	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   1304	27	19	_livingEntity40	Lnet/minecraft/world/entity/LivingEntity;
    //   1346	8	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1406	28	20	_livingEntity44	Lnet/minecraft/world/entity/LivingEntity;
    //   1369	83	19	_livingEntity47	Lnet/minecraft/world/entity/LivingEntity;
    //   1047	413	18	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1015	445	17	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1511	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1562	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1598	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1634	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1668	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1750	19	17	_setval	D
    //   0	1812	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1812	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1805	2	SUCCESS	Z
    //   9	1803	3	NUM2	D
    //   12	1800	5	HP	D
    //   15	1797	7	x_pos	D
    //   18	1794	9	y_pos	D
    //   21	1791	11	z_pos	D
    //   24	1788	13	dis	D
    //   27	1785	15	NUM1	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   623	103	19	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueNeedleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */