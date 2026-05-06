package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class UroCounterProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: iconst_0
    //   10: istore #4
    //   12: aconst_null
    //   13: astore #5
    //   15: dconst_0
    //   16: dstore #6
    //   18: dconst_0
    //   19: dstore #8
    //   21: dconst_0
    //   22: dstore #10
    //   24: dconst_0
    //   25: dstore #12
    //   27: dconst_0
    //   28: dstore #14
    //   30: dconst_0
    //   31: dstore #16
    //   33: dconst_0
    //   34: dstore #18
    //   36: dconst_0
    //   37: dstore #20
    //   39: dconst_0
    //   40: dstore #22
    //   42: dconst_0
    //   43: dstore #24
    //   45: dconst_0
    //   46: dstore #26
    //   48: dconst_0
    //   49: dstore #28
    //   51: dconst_0
    //   52: dstore #30
    //   54: dconst_0
    //   55: dstore #32
    //   57: aload_1
    //   58: instanceof net/minecraft/world/entity/LivingEntity
    //   61: ifeq -> 87
    //   64: aload_1
    //   65: checkcast net/minecraft/world/entity/LivingEntity
    //   68: astore #34
    //   70: aload #34
    //   72: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   75: invokevirtual get : ()Ljava/lang/Object;
    //   78: checkcast net/minecraft/world/effect/MobEffect
    //   81: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   84: ifne -> 1922
    //   87: aload_1
    //   88: instanceof net/minecraft/world/entity/Mob
    //   91: ifeq -> 108
    //   94: aload_1
    //   95: checkcast net/minecraft/world/entity/Mob
    //   98: astore #35
    //   100: aload #35
    //   102: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   105: goto -> 109
    //   108: aconst_null
    //   109: astore #5
    //   111: aload #5
    //   113: instanceof net/minecraft/world/entity/LivingEntity
    //   116: ifeq -> 149
    //   119: aload #5
    //   121: invokevirtual m_20185_ : ()D
    //   124: aload #5
    //   126: invokevirtual m_20186_ : ()D
    //   129: aload #5
    //   131: invokevirtual m_20206_ : ()F
    //   134: f2d
    //   135: ldc2_w 0.5
    //   138: dmul
    //   139: dadd
    //   140: aload #5
    //   142: invokevirtual m_20189_ : ()D
    //   145: aload_1
    //   146: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   149: aload_1
    //   150: invokevirtual m_146908_ : ()F
    //   153: f2d
    //   154: dstore #28
    //   156: aload_1
    //   157: invokevirtual m_146909_ : ()F
    //   160: f2d
    //   161: dstore #30
    //   163: ldc2_w 6.0
    //   166: dstore #26
    //   168: iconst_0
    //   169: istore #35
    //   171: iload #35
    //   173: bipush #8
    //   175: if_icmpge -> 520
    //   178: aload_1
    //   179: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   182: new net/minecraft/world/level/ClipContext
    //   185: dup
    //   186: aload_1
    //   187: fconst_1
    //   188: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   191: aload_1
    //   192: fconst_1
    //   193: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   196: aload_1
    //   197: fconst_1
    //   198: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   201: dload #26
    //   203: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   206: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   209: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   212: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   215: aload_1
    //   216: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   219: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   222: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   225: invokevirtual m_123341_ : ()I
    //   228: i2d
    //   229: dstore #12
    //   231: aload_1
    //   232: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   235: new net/minecraft/world/level/ClipContext
    //   238: dup
    //   239: aload_1
    //   240: fconst_1
    //   241: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   244: aload_1
    //   245: fconst_1
    //   246: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   249: aload_1
    //   250: fconst_1
    //   251: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   254: dload #26
    //   256: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   259: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   262: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   265: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   268: aload_1
    //   269: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   272: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   275: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   278: invokevirtual m_123342_ : ()I
    //   281: i2d
    //   282: dstore #14
    //   284: aload_1
    //   285: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   288: new net/minecraft/world/level/ClipContext
    //   291: dup
    //   292: aload_1
    //   293: fconst_1
    //   294: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   297: aload_1
    //   298: fconst_1
    //   299: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   302: aload_1
    //   303: fconst_1
    //   304: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   307: dload #26
    //   309: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   312: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   315: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   318: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   321: aload_1
    //   322: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   325: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   328: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   331: invokevirtual m_123343_ : ()I
    //   334: i2d
    //   335: dstore #16
    //   337: new net/minecraft/world/phys/Vec3
    //   340: dup
    //   341: dload #12
    //   343: dload #14
    //   345: dload #16
    //   347: invokespecial <init> : (DDD)V
    //   350: astore #36
    //   352: aload_0
    //   353: ldc net/minecraft/world/entity/Entity
    //   355: new net/minecraft/world/phys/AABB
    //   358: dup
    //   359: aload #36
    //   361: aload #36
    //   363: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   366: ldc2_w 6.0
    //   369: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   372: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   377: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   382: astore #37
    //   384: aload #37
    //   386: invokeinterface iterator : ()Ljava/util/Iterator;
    //   391: astore #38
    //   393: aload #38
    //   395: invokeinterface hasNext : ()Z
    //   400: ifeq -> 498
    //   403: aload #38
    //   405: invokeinterface next : ()Ljava/lang/Object;
    //   410: checkcast net/minecraft/world/entity/Entity
    //   413: astore #39
    //   415: aload_1
    //   416: aload #39
    //   418: if_acmpeq -> 495
    //   421: aload_0
    //   422: aload_1
    //   423: aload #39
    //   425: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   428: ifeq -> 495
    //   431: aload #39
    //   433: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   436: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   439: new net/minecraft/resources/ResourceLocation
    //   442: dup
    //   443: ldc 'forge:ranged_ammo'
    //   445: invokespecial <init> : (Ljava/lang/String;)V
    //   448: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   451: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   454: ifne -> 495
    //   457: iconst_1
    //   458: istore #4
    //   460: aload #39
    //   462: invokevirtual m_20185_ : ()D
    //   465: dstore #12
    //   467: aload #39
    //   469: invokevirtual m_20186_ : ()D
    //   472: aload #39
    //   474: invokevirtual m_20206_ : ()F
    //   477: f2d
    //   478: ldc2_w 0.5
    //   481: dmul
    //   482: dadd
    //   483: dstore #14
    //   485: aload #39
    //   487: invokevirtual m_20189_ : ()D
    //   490: dstore #16
    //   492: goto -> 498
    //   495: goto -> 393
    //   498: iload #4
    //   500: ifeq -> 506
    //   503: goto -> 520
    //   506: dload #26
    //   508: ldc2_w 6.0
    //   511: dadd
    //   512: dstore #26
    //   514: iinc #35, 1
    //   517: goto -> 171
    //   520: iconst_0
    //   521: istore_2
    //   522: ldc 12.0
    //   524: aload_1
    //   525: invokevirtual m_20205_ : ()F
    //   528: fconst_2
    //   529: fmul
    //   530: aload_1
    //   531: invokevirtual m_20206_ : ()F
    //   534: fconst_2
    //   535: fmul
    //   536: invokestatic max : (FF)F
    //   539: fconst_2
    //   540: fmul
    //   541: fadd
    //   542: f2d
    //   543: dstore #32
    //   545: new net/minecraft/world/phys/Vec3
    //   548: dup
    //   549: aload_1
    //   550: invokevirtual m_20185_ : ()D
    //   553: aload_1
    //   554: invokevirtual m_20186_ : ()D
    //   557: aload_1
    //   558: invokevirtual m_20206_ : ()F
    //   561: f2d
    //   562: ldc2_w 0.5
    //   565: dmul
    //   566: dadd
    //   567: aload_1
    //   568: invokevirtual m_20189_ : ()D
    //   571: invokespecial <init> : (DDD)V
    //   574: astore #35
    //   576: aload_0
    //   577: ldc net/minecraft/world/entity/Entity
    //   579: new net/minecraft/world/phys/AABB
    //   582: dup
    //   583: aload #35
    //   585: aload #35
    //   587: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   590: dload #32
    //   592: ldc2_w 2.0
    //   595: ddiv
    //   596: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   599: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   604: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   609: astore #36
    //   611: aload #36
    //   613: invokeinterface iterator : ()Ljava/util/Iterator;
    //   618: astore #37
    //   620: aload #37
    //   622: invokeinterface hasNext : ()Z
    //   627: ifeq -> 1345
    //   630: aload #37
    //   632: invokeinterface next : ()Ljava/lang/Object;
    //   637: checkcast net/minecraft/world/entity/Entity
    //   640: astore #38
    //   642: aload #38
    //   644: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   647: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   650: new net/minecraft/resources/ResourceLocation
    //   653: dup
    //   654: ldc 'forge:ranged_ammo'
    //   656: invokespecial <init> : (Ljava/lang/String;)V
    //   659: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   662: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   665: ifne -> 679
    //   668: aload #38
    //   670: instanceof net/minecraft/world/entity/projectile/Projectile
    //   673: ifne -> 679
    //   676: goto -> 620
    //   679: aload #38
    //   681: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   684: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   687: new net/minecraft/resources/ResourceLocation
    //   690: dup
    //   691: ldc 'forge:ranged_ammo_no_move'
    //   693: invokespecial <init> : (Ljava/lang/String;)V
    //   696: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   699: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   702: ifeq -> 708
    //   705: goto -> 620
    //   708: aload #38
    //   710: invokevirtual m_20205_ : ()F
    //   713: aload #38
    //   715: invokevirtual m_20205_ : ()F
    //   718: fmul
    //   719: aload #38
    //   721: invokevirtual m_20206_ : ()F
    //   724: fadd
    //   725: aload_1
    //   726: invokevirtual m_20205_ : ()F
    //   729: aload_1
    //   730: invokevirtual m_20205_ : ()F
    //   733: fmul
    //   734: aload_1
    //   735: invokevirtual m_20206_ : ()F
    //   738: fadd
    //   739: ldc 8.0
    //   741: fmul
    //   742: fcmpl
    //   743: ifle -> 749
    //   746: goto -> 620
    //   749: iconst_1
    //   750: istore_2
    //   751: aload #38
    //   753: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   756: ldc 'betrayal'
    //   758: iconst_1
    //   759: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   762: aload #38
    //   764: instanceof net/minecraft/world/entity/projectile/Projectile
    //   767: ifeq -> 801
    //   770: aload #38
    //   772: instanceof net/minecraft/world/entity/projectile/Projectile
    //   775: ifeq -> 801
    //   778: aload #38
    //   780: checkcast net/minecraft/world/entity/projectile/Projectile
    //   783: astore #39
    //   785: aload_1
    //   786: instanceof net/minecraft/world/entity/LivingEntity
    //   789: ifeq -> 801
    //   792: aload #39
    //   794: aload_1
    //   795: checkcast net/minecraft/world/entity/LivingEntity
    //   798: invokevirtual m_5602_ : (Lnet/minecraft/world/entity/Entity;)V
    //   801: aload_1
    //   802: instanceof net/minecraft/world/entity/player/Player
    //   805: ifeq -> 816
    //   808: aload_1
    //   809: invokevirtual m_6144_ : ()Z
    //   812: istore_3
    //   813: goto -> 958
    //   816: aload_1
    //   817: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   820: ldc_w 'cnt_uro'
    //   823: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   826: ldc2_w 15.0
    //   829: dcmpg
    //   830: ifge -> 837
    //   833: iconst_1
    //   834: goto -> 838
    //   837: iconst_0
    //   838: istore_3
    //   839: aload_1
    //   840: instanceof net/minecraft/world/entity/LivingEntity
    //   843: ifeq -> 889
    //   846: aload_1
    //   847: checkcast net/minecraft/world/entity/LivingEntity
    //   850: astore #39
    //   852: aload #39
    //   854: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   857: invokevirtual get : ()Ljava/lang/Object;
    //   860: checkcast net/minecraft/world/effect/MobEffect
    //   863: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   866: ifeq -> 889
    //   869: aload #39
    //   871: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   874: invokevirtual get : ()Ljava/lang/Object;
    //   877: checkcast net/minecraft/world/effect/MobEffect
    //   880: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   883: invokevirtual m_19557_ : ()I
    //   886: goto -> 890
    //   889: iconst_0
    //   890: aload_1
    //   891: instanceof net/minecraft/world/entity/LivingEntity
    //   894: ifeq -> 940
    //   897: aload_1
    //   898: checkcast net/minecraft/world/entity/LivingEntity
    //   901: astore #40
    //   903: aload #40
    //   905: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   908: invokevirtual get : ()Ljava/lang/Object;
    //   911: checkcast net/minecraft/world/effect/MobEffect
    //   914: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   917: ifeq -> 940
    //   920: aload #40
    //   922: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   925: invokevirtual get : ()Ljava/lang/Object;
    //   928: checkcast net/minecraft/world/effect/MobEffect
    //   931: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   934: invokevirtual m_19557_ : ()I
    //   937: goto -> 941
    //   940: iconst_0
    //   941: bipush #10
    //   943: if_icmple -> 951
    //   946: bipush #18
    //   948: goto -> 953
    //   951: bipush #8
    //   953: if_icmpge -> 958
    //   956: iconst_0
    //   957: istore_3
    //   958: ldc2_w 3.0
    //   961: dstore #10
    //   963: aload_1
    //   964: invokevirtual m_146908_ : ()F
    //   967: ldc_w 360.0
    //   970: frem
    //   971: f2d
    //   972: dstore #6
    //   974: aload #38
    //   976: invokevirtual m_146908_ : ()F
    //   979: ldc_w 360.0
    //   982: frem
    //   983: f2d
    //   984: dstore #8
    //   986: dload #6
    //   988: dload #8
    //   990: dsub
    //   991: invokestatic abs : (D)D
    //   994: dstore #18
    //   996: aload #38
    //   998: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1001: ldc_w 'OWNER_UUID'
    //   1004: aload_1
    //   1005: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1008: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1011: iload_3
    //   1012: ifne -> 1033
    //   1015: dload #18
    //   1017: ldc2_w 135.0
    //   1020: dcmpl
    //   1021: ifle -> 1235
    //   1024: dload #18
    //   1026: ldc2_w 315.0
    //   1029: dcmpg
    //   1030: ifge -> 1235
    //   1033: aload_1
    //   1034: invokevirtual m_20185_ : ()D
    //   1037: aload_1
    //   1038: invokevirtual m_20186_ : ()D
    //   1041: aload_1
    //   1042: invokevirtual m_20206_ : ()F
    //   1045: f2d
    //   1046: ldc2_w 0.9
    //   1049: dmul
    //   1050: dadd
    //   1051: aload_1
    //   1052: invokevirtual m_20189_ : ()D
    //   1055: aload #38
    //   1057: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1060: aload #38
    //   1062: astore #39
    //   1064: aload #39
    //   1066: aload #38
    //   1068: invokevirtual m_146908_ : ()F
    //   1071: aload_1
    //   1072: aload #38
    //   1074: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)D
    //   1077: ldc2_w 5.0
    //   1080: dcmpl
    //   1081: ifle -> 1089
    //   1084: bipush #45
    //   1086: goto -> 1091
    //   1089: bipush #90
    //   1091: i2f
    //   1092: fadd
    //   1093: invokevirtual m_146922_ : (F)V
    //   1096: aload #39
    //   1098: aload #38
    //   1100: invokevirtual m_146909_ : ()F
    //   1103: invokevirtual m_146926_ : (F)V
    //   1106: aload #39
    //   1108: aload #39
    //   1110: invokevirtual m_146908_ : ()F
    //   1113: invokevirtual m_5618_ : (F)V
    //   1116: aload #39
    //   1118: aload #39
    //   1120: invokevirtual m_146908_ : ()F
    //   1123: invokevirtual m_5616_ : (F)V
    //   1126: aload #39
    //   1128: aload #39
    //   1130: invokevirtual m_146908_ : ()F
    //   1133: putfield f_19859_ : F
    //   1136: aload #39
    //   1138: aload #39
    //   1140: invokevirtual m_146909_ : ()F
    //   1143: putfield f_19860_ : F
    //   1146: aload #39
    //   1148: instanceof net/minecraft/world/entity/LivingEntity
    //   1151: ifeq -> 1181
    //   1154: aload #39
    //   1156: checkcast net/minecraft/world/entity/LivingEntity
    //   1159: astore #40
    //   1161: aload #40
    //   1163: aload #40
    //   1165: invokevirtual m_146908_ : ()F
    //   1168: putfield f_20884_ : F
    //   1171: aload #40
    //   1173: aload #40
    //   1175: invokevirtual m_146908_ : ()F
    //   1178: putfield f_20886_ : F
    //   1181: aload_1
    //   1182: instanceof net/minecraft/world/entity/LivingEntity
    //   1185: ifeq -> 1232
    //   1188: aload_1
    //   1189: checkcast net/minecraft/world/entity/LivingEntity
    //   1192: astore #39
    //   1194: aload #39
    //   1196: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1199: invokevirtual m_5776_ : ()Z
    //   1202: ifne -> 1232
    //   1205: aload #39
    //   1207: new net/minecraft/world/effect/MobEffectInstance
    //   1210: dup
    //   1211: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   1214: invokevirtual get : ()Ljava/lang/Object;
    //   1217: checkcast net/minecraft/world/effect/MobEffect
    //   1220: bipush #20
    //   1222: iconst_0
    //   1223: iconst_0
    //   1224: iconst_0
    //   1225: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1228: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1231: pop
    //   1232: goto -> 1246
    //   1235: dload #12
    //   1237: dload #14
    //   1239: dload #16
    //   1241: aload #38
    //   1243: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1246: aload #38
    //   1248: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1251: getfield f_82479_ : D
    //   1254: dload #10
    //   1256: dmul
    //   1257: dstore #20
    //   1259: aload #38
    //   1261: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1264: getfield f_82480_ : D
    //   1267: dload #10
    //   1269: dmul
    //   1270: dstore #22
    //   1272: aload #38
    //   1274: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1277: getfield f_82481_ : D
    //   1280: dload #10
    //   1282: dmul
    //   1283: dstore #24
    //   1285: aload #38
    //   1287: new net/minecraft/world/phys/Vec3
    //   1290: dup
    //   1291: dload #20
    //   1293: dload #22
    //   1295: dload #24
    //   1297: invokespecial <init> : (DDD)V
    //   1300: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1303: aload #38
    //   1305: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1308: ldc_w 'x_power'
    //   1311: dload #20
    //   1313: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1316: aload #38
    //   1318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1321: ldc_w 'y_power'
    //   1324: dload #22
    //   1326: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1329: aload #38
    //   1331: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1334: ldc_w 'z_power'
    //   1337: dload #24
    //   1339: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1342: goto -> 620
    //   1345: aload_1
    //   1346: instanceof net/minecraft/world/entity/player/Player
    //   1349: ifeq -> 1410
    //   1352: aload_1
    //   1353: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1356: ldc_w 'cnt_uro'
    //   1359: aload_1
    //   1360: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1363: ldc_w 'cnt_uro'
    //   1366: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1369: dconst_1
    //   1370: dadd
    //   1371: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1374: aload_1
    //   1375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1378: ldc_w 'cnt_uro'
    //   1381: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1384: dconst_0
    //   1385: dcmpl
    //   1386: ifle -> 1405
    //   1389: aload_1
    //   1390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1393: ldc_w 'cnt_uro'
    //   1396: ldc2_w -5.0
    //   1399: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1402: goto -> 1671
    //   1405: iconst_0
    //   1406: istore_2
    //   1407: goto -> 1671
    //   1410: iload_2
    //   1411: ifeq -> 1606
    //   1414: aload_1
    //   1415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1418: ldc_w 'cnt_uro'
    //   1421: aload_1
    //   1422: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1425: ldc_w 'cnt_uro'
    //   1428: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1431: dconst_1
    //   1432: invokestatic max : (DD)D
    //   1435: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1438: aload_1
    //   1439: instanceof net/minecraft/world/entity/LivingEntity
    //   1442: ifeq -> 1486
    //   1445: aload_1
    //   1446: checkcast net/minecraft/world/entity/LivingEntity
    //   1449: astore #35
    //   1451: aload #35
    //   1453: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1456: invokevirtual m_5776_ : ()Z
    //   1459: ifne -> 1486
    //   1462: aload #35
    //   1464: new net/minecraft/world/effect/MobEffectInstance
    //   1467: dup
    //   1468: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1471: invokevirtual get : ()Ljava/lang/Object;
    //   1474: checkcast net/minecraft/world/effect/MobEffect
    //   1477: iconst_5
    //   1478: iconst_0
    //   1479: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   1482: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1485: pop
    //   1486: aload_1
    //   1487: instanceof net/minecraft/world/entity/LivingEntity
    //   1490: ifeq -> 1529
    //   1493: aload_1
    //   1494: checkcast net/minecraft/world/entity/LivingEntity
    //   1497: astore #35
    //   1499: aload #35
    //   1501: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1504: invokevirtual m_5776_ : ()Z
    //   1507: ifne -> 1529
    //   1510: aload #35
    //   1512: new net/minecraft/world/effect/MobEffectInstance
    //   1515: dup
    //   1516: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1519: iconst_5
    //   1520: bipush #9
    //   1522: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   1525: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1528: pop
    //   1529: aload_1
    //   1530: instanceof net/minecraft/world/entity/LivingEntity
    //   1533: ifeq -> 1578
    //   1536: aload_1
    //   1537: checkcast net/minecraft/world/entity/LivingEntity
    //   1540: astore #35
    //   1542: aload #35
    //   1544: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1547: invokevirtual m_5776_ : ()Z
    //   1550: ifne -> 1578
    //   1553: aload #35
    //   1555: new net/minecraft/world/effect/MobEffectInstance
    //   1558: dup
    //   1559: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   1562: invokevirtual get : ()Ljava/lang/Object;
    //   1565: checkcast net/minecraft/world/effect/MobEffect
    //   1568: iconst_5
    //   1569: bipush #9
    //   1571: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   1574: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1577: pop
    //   1578: aload_1
    //   1579: instanceof net/minecraft/world/entity/LivingEntity
    //   1582: ifeq -> 1606
    //   1585: aload_1
    //   1586: checkcast net/minecraft/world/entity/LivingEntity
    //   1589: astore #35
    //   1591: aload #35
    //   1593: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1596: invokevirtual get : ()Ljava/lang/Object;
    //   1599: checkcast net/minecraft/world/effect/MobEffect
    //   1602: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1605: pop
    //   1606: aload_1
    //   1607: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1610: ldc_w 'cnt_uro'
    //   1613: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1616: dconst_0
    //   1617: dcmpl
    //   1618: ifle -> 1671
    //   1621: aload_1
    //   1622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1625: ldc_w 'cnt_uro'
    //   1628: aload_1
    //   1629: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1632: ldc_w 'cnt_uro'
    //   1635: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1638: dconst_1
    //   1639: dadd
    //   1640: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1643: aload_1
    //   1644: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1647: ldc_w 'cnt_uro'
    //   1650: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1653: ldc2_w 100.0
    //   1656: dcmpl
    //   1657: ifle -> 1671
    //   1660: aload_1
    //   1661: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1664: ldc_w 'cnt_uro'
    //   1667: dconst_0
    //   1668: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1671: iload_2
    //   1672: ifeq -> 1828
    //   1675: aload_1
    //   1676: instanceof net/minecraft/world/entity/LivingEntity
    //   1679: ifeq -> 1719
    //   1682: aload_1
    //   1683: checkcast net/minecraft/world/entity/LivingEntity
    //   1686: astore #35
    //   1688: aload #35
    //   1690: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1693: invokevirtual m_5776_ : ()Z
    //   1696: ifne -> 1719
    //   1699: aload #35
    //   1701: new net/minecraft/world/effect/MobEffectInstance
    //   1704: dup
    //   1705: getstatic net/minecraft/world/effect/MobEffects.f_19591_ : Lnet/minecraft/world/effect/MobEffect;
    //   1708: bipush #10
    //   1710: bipush #9
    //   1712: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   1715: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1718: pop
    //   1719: aload_1
    //   1720: instanceof net/minecraft/world/entity/LivingEntity
    //   1723: ifeq -> 1772
    //   1726: aload_1
    //   1727: checkcast net/minecraft/world/entity/LivingEntity
    //   1730: astore #35
    //   1732: aload #35
    //   1734: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1737: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1740: invokevirtual get : ()Ljava/lang/Object;
    //   1743: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1746: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1749: ifeq -> 1772
    //   1752: aload #35
    //   1754: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1757: invokevirtual get : ()Ljava/lang/Object;
    //   1760: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1763: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1766: ldc2_w -8.0
    //   1769: invokevirtual m_22100_ : (D)V
    //   1772: aload_1
    //   1773: instanceof net/minecraft/world/entity/LivingEntity
    //   1776: ifeq -> 1823
    //   1779: aload_1
    //   1780: checkcast net/minecraft/world/entity/LivingEntity
    //   1783: astore #35
    //   1785: aload #35
    //   1787: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1790: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1793: invokevirtual get : ()Ljava/lang/Object;
    //   1796: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1799: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1802: ifeq -> 1823
    //   1805: aload #35
    //   1807: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1810: invokevirtual get : ()Ljava/lang/Object;
    //   1813: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1816: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1819: dconst_1
    //   1820: invokevirtual m_22100_ : (D)V
    //   1823: aload_0
    //   1824: aload_1
    //   1825: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1828: aload_1
    //   1829: astore #35
    //   1831: aload #35
    //   1833: dload #28
    //   1835: d2f
    //   1836: invokevirtual m_146922_ : (F)V
    //   1839: aload #35
    //   1841: dload #30
    //   1843: d2f
    //   1844: invokevirtual m_146926_ : (F)V
    //   1847: aload #35
    //   1849: aload #35
    //   1851: invokevirtual m_146908_ : ()F
    //   1854: invokevirtual m_5618_ : (F)V
    //   1857: aload #35
    //   1859: aload #35
    //   1861: invokevirtual m_146908_ : ()F
    //   1864: invokevirtual m_5616_ : (F)V
    //   1867: aload #35
    //   1869: aload #35
    //   1871: invokevirtual m_146908_ : ()F
    //   1874: putfield f_19859_ : F
    //   1877: aload #35
    //   1879: aload #35
    //   1881: invokevirtual m_146909_ : ()F
    //   1884: putfield f_19860_ : F
    //   1887: aload #35
    //   1889: instanceof net/minecraft/world/entity/LivingEntity
    //   1892: ifeq -> 1922
    //   1895: aload #35
    //   1897: checkcast net/minecraft/world/entity/LivingEntity
    //   1900: astore #36
    //   1902: aload #36
    //   1904: aload #36
    //   1906: invokevirtual m_146908_ : ()F
    //   1909: putfield f_20884_ : F
    //   1912: aload #36
    //   1914: aload #36
    //   1916: invokevirtual m_146908_ : ()F
    //   1919: putfield f_20886_ : F
    //   1922: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #25	-> 0
    //   #26	-> 4
    //   #27	-> 5
    //   #28	-> 7
    //   #29	-> 9
    //   #30	-> 12
    //   #31	-> 15
    //   #32	-> 18
    //   #33	-> 21
    //   #34	-> 24
    //   #35	-> 27
    //   #36	-> 30
    //   #37	-> 33
    //   #38	-> 36
    //   #39	-> 39
    //   #40	-> 42
    //   #41	-> 45
    //   #42	-> 48
    //   #43	-> 51
    //   #44	-> 54
    //   #45	-> 57
    //   #46	-> 87
    //   #47	-> 111
    //   #48	-> 119
    //   #50	-> 149
    //   #51	-> 156
    //   #52	-> 163
    //   #53	-> 168
    //   #54	-> 178
    //   #55	-> 231
    //   #56	-> 284
    //   #58	-> 337
    //   #59	-> 352
    //   #60	-> 384
    //   #61	-> 415
    //   #62	-> 421
    //   #63	-> 457
    //   #64	-> 460
    //   #65	-> 467
    //   #66	-> 485
    //   #67	-> 492
    //   #70	-> 495
    //   #72	-> 498
    //   #73	-> 503
    //   #75	-> 506
    //   #53	-> 514
    //   #77	-> 520
    //   #78	-> 522
    //   #80	-> 545
    //   #81	-> 576
    //   #82	-> 611
    //   #83	-> 642
    //   #84	-> 676
    //   #86	-> 679
    //   #87	-> 705
    //   #89	-> 708
    //   #90	-> 746
    //   #92	-> 749
    //   #93	-> 751
    //   #94	-> 762
    //   #95	-> 770
    //   #96	-> 778
    //   #97	-> 785
    //   #98	-> 792
    //   #102	-> 801
    //   #103	-> 808
    //   #105	-> 816
    //   #106	-> 839
    //   #107	-> 869
    //   #108	-> 889
    //   #109	-> 956
    //   #112	-> 958
    //   #113	-> 963
    //   #114	-> 974
    //   #115	-> 986
    //   #116	-> 996
    //   #117	-> 1011
    //   #118	-> 1033
    //   #120	-> 1060
    //   #121	-> 1064
    //   #122	-> 1096
    //   #123	-> 1106
    //   #124	-> 1116
    //   #125	-> 1126
    //   #126	-> 1136
    //   #127	-> 1146
    //   #128	-> 1161
    //   #129	-> 1171
    //   #132	-> 1181
    //   #133	-> 1205
    //   #135	-> 1235
    //   #137	-> 1246
    //   #138	-> 1259
    //   #139	-> 1272
    //   #140	-> 1285
    //   #141	-> 1303
    //   #142	-> 1316
    //   #143	-> 1329
    //   #144	-> 1342
    //   #146	-> 1345
    //   #147	-> 1352
    //   #148	-> 1374
    //   #149	-> 1389
    //   #151	-> 1405
    //   #154	-> 1410
    //   #155	-> 1414
    //   #156	-> 1438
    //   #157	-> 1462
    //   #158	-> 1486
    //   #159	-> 1510
    //   #160	-> 1529
    //   #161	-> 1553
    //   #162	-> 1578
    //   #163	-> 1591
    //   #165	-> 1606
    //   #166	-> 1621
    //   #167	-> 1643
    //   #168	-> 1660
    //   #172	-> 1671
    //   #173	-> 1675
    //   #174	-> 1699
    //   #175	-> 1719
    //   #176	-> 1752
    //   #177	-> 1772
    //   #178	-> 1805
    //   #179	-> 1823
    //   #182	-> 1828
    //   #183	-> 1831
    //   #184	-> 1839
    //   #185	-> 1847
    //   #186	-> 1857
    //   #187	-> 1867
    //   #188	-> 1877
    //   #189	-> 1887
    //   #190	-> 1902
    //   #191	-> 1912
    //   #195	-> 1922
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   70	17	34	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   100	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   415	80	39	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   352	146	36	_center	Lnet/minecraft/world/phys/Vec3;
    //   384	114	37	_entfound	Ljava/util/List;
    //   171	349	35	index0	I
    //   785	16	39	_projEnt	Lnet/minecraft/world/entity/projectile/Projectile;
    //   852	37	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   903	37	40	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1161	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1064	117	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1194	38	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   642	700	38	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   576	769	35	_center	Lnet/minecraft/world/phys/Vec3;
    //   611	734	36	_entfound	Ljava/util/List;
    //   1451	35	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1499	30	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1542	36	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1591	15	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1688	31	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1732	40	35	_livingEntity78	Lnet/minecraft/world/entity/LivingEntity;
    //   1785	38	35	_livingEntity79	Lnet/minecraft/world/entity/LivingEntity;
    //   1902	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1831	91	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	1923	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1923	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1916	2	logic_a	Z
    //   9	1914	3	logic_b	Z
    //   12	1911	4	SUCCESS	Z
    //   15	1908	5	target_entity	Lnet/minecraft/world/entity/Entity;
    //   18	1905	6	num1	D
    //   21	1902	8	num2	D
    //   24	1899	10	speed	D
    //   27	1896	12	x_pos	D
    //   30	1893	14	y_pos	D
    //   33	1890	16	z_pos	D
    //   36	1887	18	num3	D
    //   39	1884	20	x_power	D
    //   42	1881	22	y_power	D
    //   45	1878	24	z_power	D
    //   48	1875	26	dis	D
    //   51	1872	28	yaw	D
    //   54	1869	30	pitch	D
    //   57	1866	32	counter_radius	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   384	114	37	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   611	734	36	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\UroCounterProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */