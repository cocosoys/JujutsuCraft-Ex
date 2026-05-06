package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillRantaEyeProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: ldc ''
    //   9: astore_3
    //   10: dconst_0
    //   11: dstore #4
    //   13: dconst_0
    //   14: dstore #6
    //   16: dconst_0
    //   17: dstore #8
    //   19: dconst_0
    //   20: dstore #10
    //   22: dconst_0
    //   23: dstore #12
    //   25: dconst_0
    //   26: dstore #14
    //   28: aload_1
    //   29: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   32: dstore #6
    //   34: aload_1
    //   35: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   38: ldc 'cnt1'
    //   40: aload_1
    //   41: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   44: ldc 'cnt1'
    //   46: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   49: dconst_1
    //   50: dadd
    //   51: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   54: aload_1
    //   55: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   58: ldc 'cnt2'
    //   60: aload_1
    //   61: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   64: ldc 'cnt2'
    //   66: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   69: dconst_1
    //   70: dadd
    //   71: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   74: aload_1
    //   75: instanceof net/minecraft/world/entity/LivingEntity
    //   78: ifeq -> 119
    //   81: aload_1
    //   82: checkcast net/minecraft/world/entity/LivingEntity
    //   85: astore #16
    //   87: aload #16
    //   89: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   92: invokevirtual m_5776_ : ()Z
    //   95: ifne -> 119
    //   98: aload #16
    //   100: new net/minecraft/world/effect/MobEffectInstance
    //   103: dup
    //   104: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   107: iconst_5
    //   108: bipush #9
    //   110: iconst_0
    //   111: iconst_0
    //   112: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   115: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   118: pop
    //   119: aload_1
    //   120: instanceof net/minecraft/world/entity/LivingEntity
    //   123: ifeq -> 178
    //   126: aload_1
    //   127: checkcast net/minecraft/world/entity/LivingEntity
    //   130: astore #16
    //   132: aload #16
    //   134: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   137: invokevirtual m_5776_ : ()Z
    //   140: ifne -> 178
    //   143: aload #16
    //   145: new net/minecraft/world/effect/MobEffectInstance
    //   148: dup
    //   149: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   152: invokevirtual get : ()Ljava/lang/Object;
    //   155: checkcast net/minecraft/world/effect/MobEffect
    //   158: aload_1
    //   159: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   162: ldc 'COOLDOWN_TICKS'
    //   164: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   167: d2i
    //   168: iconst_0
    //   169: iconst_0
    //   170: iconst_0
    //   171: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   174: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   177: pop
    //   178: aload_1
    //   179: instanceof net/minecraft/world/entity/Mob
    //   182: ifeq -> 199
    //   185: aload_1
    //   186: checkcast net/minecraft/world/entity/Mob
    //   189: astore #16
    //   191: aload #16
    //   193: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   196: goto -> 200
    //   199: aconst_null
    //   200: instanceof net/minecraft/world/entity/LivingEntity
    //   203: ifeq -> 470
    //   206: aload_1
    //   207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   210: ldc 'cnt2'
    //   212: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   215: ldc2_w 10.0
    //   218: drem
    //   219: dconst_1
    //   220: dcmpl
    //   221: ifne -> 362
    //   224: aload_1
    //   225: instanceof net/minecraft/world/entity/Mob
    //   228: ifeq -> 245
    //   231: aload_1
    //   232: checkcast net/minecraft/world/entity/Mob
    //   235: astore #17
    //   237: aload #17
    //   239: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   242: goto -> 246
    //   245: aconst_null
    //   246: invokevirtual m_20185_ : ()D
    //   249: aload_1
    //   250: instanceof net/minecraft/world/entity/Mob
    //   253: ifeq -> 270
    //   256: aload_1
    //   257: checkcast net/minecraft/world/entity/Mob
    //   260: astore #18
    //   262: aload #18
    //   264: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   267: goto -> 271
    //   270: aconst_null
    //   271: invokevirtual m_20186_ : ()D
    //   274: aload_1
    //   275: instanceof net/minecraft/world/entity/Mob
    //   278: ifeq -> 295
    //   281: aload_1
    //   282: checkcast net/minecraft/world/entity/Mob
    //   285: astore #17
    //   287: aload #17
    //   289: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   292: goto -> 296
    //   295: aconst_null
    //   296: invokevirtual m_20206_ : ()F
    //   299: f2d
    //   300: ldc2_w 0.5
    //   303: dmul
    //   304: dadd
    //   305: aload_1
    //   306: instanceof net/minecraft/world/entity/Mob
    //   309: ifeq -> 326
    //   312: aload_1
    //   313: checkcast net/minecraft/world/entity/Mob
    //   316: astore #17
    //   318: aload #17
    //   320: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   323: goto -> 327
    //   326: aconst_null
    //   327: invokevirtual m_20189_ : ()D
    //   330: aload_1
    //   331: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   334: aload_1
    //   335: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   338: ldc 'yaw'
    //   340: aload_1
    //   341: invokevirtual m_146908_ : ()F
    //   344: f2d
    //   345: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   348: aload_1
    //   349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   352: ldc 'pitch'
    //   354: aload_1
    //   355: invokevirtual m_146909_ : ()F
    //   358: f2d
    //   359: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   362: aload_1
    //   363: astore #17
    //   365: aload #17
    //   367: aload_1
    //   368: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   371: ldc 'yaw'
    //   373: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   376: d2f
    //   377: invokevirtual m_146922_ : (F)V
    //   380: aload #17
    //   382: aload_1
    //   383: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   386: ldc 'pitch'
    //   388: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   391: d2f
    //   392: invokevirtual m_146926_ : (F)V
    //   395: aload #17
    //   397: aload #17
    //   399: invokevirtual m_146908_ : ()F
    //   402: invokevirtual m_5618_ : (F)V
    //   405: aload #17
    //   407: aload #17
    //   409: invokevirtual m_146908_ : ()F
    //   412: invokevirtual m_5616_ : (F)V
    //   415: aload #17
    //   417: aload #17
    //   419: invokevirtual m_146908_ : ()F
    //   422: putfield f_19859_ : F
    //   425: aload #17
    //   427: aload #17
    //   429: invokevirtual m_146909_ : ()F
    //   432: putfield f_19860_ : F
    //   435: aload #17
    //   437: instanceof net/minecraft/world/entity/LivingEntity
    //   440: ifeq -> 470
    //   443: aload #17
    //   445: checkcast net/minecraft/world/entity/LivingEntity
    //   448: astore #18
    //   450: aload #18
    //   452: aload #18
    //   454: invokevirtual m_146908_ : ()F
    //   457: putfield f_20884_ : F
    //   460: aload #18
    //   462: aload #18
    //   464: invokevirtual m_146908_ : ()F
    //   467: putfield f_20886_ : F
    //   470: aload_1
    //   471: instanceof net/minecraft/world/entity/LivingEntity
    //   474: ifeq -> 523
    //   477: aload_1
    //   478: checkcast net/minecraft/world/entity/LivingEntity
    //   481: astore #16
    //   483: aload #16
    //   485: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   488: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   491: invokevirtual get : ()Ljava/lang/Object;
    //   494: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   497: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   500: ifeq -> 523
    //   503: aload #16
    //   505: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   508: invokevirtual get : ()Ljava/lang/Object;
    //   511: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   514: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   517: ldc2_w -4.0
    //   520: invokevirtual m_22100_ : (D)V
    //   523: aload_1
    //   524: instanceof net/minecraft/world/entity/LivingEntity
    //   527: ifeq -> 574
    //   530: aload_1
    //   531: checkcast net/minecraft/world/entity/LivingEntity
    //   534: astore #16
    //   536: aload #16
    //   538: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   541: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   544: invokevirtual get : ()Ljava/lang/Object;
    //   547: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   550: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   553: ifeq -> 574
    //   556: aload #16
    //   558: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   561: invokevirtual get : ()Ljava/lang/Object;
    //   564: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   567: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   570: dconst_0
    //   571: invokevirtual m_22100_ : (D)V
    //   574: aload_0
    //   575: aload_1
    //   576: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   579: aload_1
    //   580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   583: ldc 'cnt1'
    //   585: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   588: dconst_1
    //   589: dcmpl
    //   590: ifne -> 1674
    //   593: aload_1
    //   594: instanceof net/minecraft/world/entity/LivingEntity
    //   597: ifeq -> 615
    //   600: aload_1
    //   601: checkcast net/minecraft/world/entity/LivingEntity
    //   604: astore #16
    //   606: aload #16
    //   608: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   611: iconst_1
    //   612: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   615: ldc2_w 6.0
    //   618: dstore #14
    //   620: iconst_0
    //   621: istore #16
    //   623: iload #16
    //   625: bipush #8
    //   627: if_icmpge -> 966
    //   630: aload_1
    //   631: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   634: new net/minecraft/world/level/ClipContext
    //   637: dup
    //   638: aload_1
    //   639: fconst_1
    //   640: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   643: aload_1
    //   644: fconst_1
    //   645: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   648: aload_1
    //   649: fconst_1
    //   650: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   653: dload #14
    //   655: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   658: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   661: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   664: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   667: aload_1
    //   668: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   671: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   674: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   677: invokevirtual m_123341_ : ()I
    //   680: i2d
    //   681: dstore #4
    //   683: aload_1
    //   684: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   687: new net/minecraft/world/level/ClipContext
    //   690: dup
    //   691: aload_1
    //   692: fconst_1
    //   693: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   696: aload_1
    //   697: fconst_1
    //   698: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   701: aload_1
    //   702: fconst_1
    //   703: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   706: dload #14
    //   708: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   711: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   714: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   717: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   720: aload_1
    //   721: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   724: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   727: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   730: invokevirtual m_123342_ : ()I
    //   733: i2d
    //   734: dstore #12
    //   736: aload_1
    //   737: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   740: new net/minecraft/world/level/ClipContext
    //   743: dup
    //   744: aload_1
    //   745: fconst_1
    //   746: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   749: aload_1
    //   750: fconst_1
    //   751: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   754: aload_1
    //   755: fconst_1
    //   756: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   759: dload #14
    //   761: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   764: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   767: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   770: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   773: aload_1
    //   774: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   777: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   780: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   783: invokevirtual m_123343_ : ()I
    //   786: i2d
    //   787: dstore #8
    //   789: new net/minecraft/world/phys/Vec3
    //   792: dup
    //   793: dload #4
    //   795: dload #12
    //   797: dload #8
    //   799: invokespecial <init> : (DDD)V
    //   802: astore #17
    //   804: aload_0
    //   805: ldc net/minecraft/world/entity/Entity
    //   807: new net/minecraft/world/phys/AABB
    //   810: dup
    //   811: aload #17
    //   813: aload #17
    //   815: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   818: ldc2_w 6.0
    //   821: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   824: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   829: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   834: astore #18
    //   836: aload #18
    //   838: invokeinterface iterator : ()Ljava/util/Iterator;
    //   843: astore #19
    //   845: aload #19
    //   847: invokeinterface hasNext : ()Z
    //   852: ifeq -> 945
    //   855: aload #19
    //   857: invokeinterface next : ()Ljava/lang/Object;
    //   862: checkcast net/minecraft/world/entity/Entity
    //   865: astore #20
    //   867: aload_1
    //   868: aload #20
    //   870: if_acmpeq -> 942
    //   873: aload_0
    //   874: aload_1
    //   875: aload #20
    //   877: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   880: ifeq -> 942
    //   883: aload #20
    //   885: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   888: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   891: new net/minecraft/resources/ResourceLocation
    //   894: dup
    //   895: ldc_w 'forge:ranged_ammo'
    //   898: invokespecial <init> : (Ljava/lang/String;)V
    //   901: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   904: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   907: ifne -> 942
    //   910: iconst_1
    //   911: istore_2
    //   912: aload #20
    //   914: invokevirtual m_20185_ : ()D
    //   917: dstore #4
    //   919: aload #20
    //   921: invokevirtual m_20186_ : ()D
    //   924: dstore #12
    //   926: aload #20
    //   928: invokevirtual m_20189_ : ()D
    //   931: dstore #8
    //   933: aload #20
    //   935: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   938: astore_3
    //   939: goto -> 945
    //   942: goto -> 845
    //   945: iload_2
    //   946: ifeq -> 952
    //   949: goto -> 966
    //   952: dload #14
    //   954: ldc2_w 6.0
    //   957: dadd
    //   958: dstore #14
    //   960: iinc #16, 1
    //   963: goto -> 623
    //   966: aload_1
    //   967: instanceof net/minecraft/world/entity/LivingEntity
    //   970: ifeq -> 988
    //   973: aload_1
    //   974: checkcast net/minecraft/world/entity/LivingEntity
    //   977: astore #16
    //   979: aload #16
    //   981: invokevirtual m_21233_ : ()F
    //   984: f2d
    //   985: goto -> 991
    //   988: ldc2_w -1.0
    //   991: dstore #10
    //   993: aload_0
    //   994: instanceof net/minecraft/server/level/ServerLevel
    //   997: ifeq -> 1674
    //   1000: aload_0
    //   1001: checkcast net/minecraft/server/level/ServerLevel
    //   1004: astore #16
    //   1006: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_EYE_RANTA : Lnet/minecraftforge/registries/RegistryObject;
    //   1009: invokevirtual get : ()Ljava/lang/Object;
    //   1012: checkcast net/minecraft/world/entity/EntityType
    //   1015: aload #16
    //   1017: aconst_null
    //   1018: aconst_null
    //   1019: dload #4
    //   1021: dload #12
    //   1023: dload #8
    //   1025: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1028: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1031: iconst_0
    //   1032: iconst_0
    //   1033: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1036: astore #17
    //   1038: aload #17
    //   1040: ifnull -> 1674
    //   1043: aload #17
    //   1045: aload_0
    //   1046: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1051: invokeinterface m_188501_ : ()F
    //   1056: ldc_w 360.0
    //   1059: fmul
    //   1060: invokevirtual m_146922_ : (F)V
    //   1063: aload_1
    //   1064: aload #17
    //   1066: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1069: aload #17
    //   1071: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1074: ldc_w 'TARGET'
    //   1077: aload_3
    //   1078: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1081: aload #17
    //   1083: astore #18
    //   1085: aload #18
    //   1087: aload_1
    //   1088: invokevirtual m_146908_ : ()F
    //   1091: invokevirtual m_146922_ : (F)V
    //   1094: aload #18
    //   1096: fconst_0
    //   1097: invokevirtual m_146926_ : (F)V
    //   1100: aload #18
    //   1102: aload #18
    //   1104: invokevirtual m_146908_ : ()F
    //   1107: invokevirtual m_5618_ : (F)V
    //   1110: aload #18
    //   1112: aload #18
    //   1114: invokevirtual m_146908_ : ()F
    //   1117: invokevirtual m_5616_ : (F)V
    //   1120: aload #18
    //   1122: aload #18
    //   1124: invokevirtual m_146908_ : ()F
    //   1127: putfield f_19859_ : F
    //   1130: aload #18
    //   1132: aload #18
    //   1134: invokevirtual m_146909_ : ()F
    //   1137: putfield f_19860_ : F
    //   1140: aload #18
    //   1142: instanceof net/minecraft/world/entity/LivingEntity
    //   1145: ifeq -> 1175
    //   1148: aload #18
    //   1150: checkcast net/minecraft/world/entity/LivingEntity
    //   1153: astore #19
    //   1155: aload #19
    //   1157: aload #19
    //   1159: invokevirtual m_146908_ : ()F
    //   1162: putfield f_20884_ : F
    //   1165: aload #19
    //   1167: aload #19
    //   1169: invokevirtual m_146908_ : ()F
    //   1172: putfield f_20886_ : F
    //   1175: aload #17
    //   1177: instanceof net/minecraft/world/entity/LivingEntity
    //   1180: ifeq -> 1230
    //   1183: aload #17
    //   1185: checkcast net/minecraft/world/entity/LivingEntity
    //   1188: astore #18
    //   1190: aload #18
    //   1192: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1195: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1198: invokevirtual get : ()Ljava/lang/Object;
    //   1201: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1204: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1207: ifeq -> 1230
    //   1210: aload #18
    //   1212: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1215: invokevirtual get : ()Ljava/lang/Object;
    //   1218: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1221: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1224: ldc2_w 1.5
    //   1227: invokevirtual m_22100_ : (D)V
    //   1230: aload #17
    //   1232: instanceof net/minecraft/world/entity/LivingEntity
    //   1235: ifeq -> 1312
    //   1238: aload #17
    //   1240: checkcast net/minecraft/world/entity/LivingEntity
    //   1243: astore #18
    //   1245: aload #18
    //   1247: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1250: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22284_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1253: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1256: ifeq -> 1312
    //   1259: aload #18
    //   1261: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22284_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1264: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1267: aload_1
    //   1268: instanceof net/minecraft/world/entity/LivingEntity
    //   1271: ifeq -> 1308
    //   1274: aload_1
    //   1275: checkcast net/minecraft/world/entity/LivingEntity
    //   1278: astore #19
    //   1280: aload #19
    //   1282: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1285: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22284_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1288: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1291: ifeq -> 1308
    //   1294: aload #19
    //   1296: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22284_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1299: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1302: invokevirtual m_22135_ : ()D
    //   1305: goto -> 1309
    //   1308: dconst_0
    //   1309: invokevirtual m_22100_ : (D)V
    //   1312: aload #17
    //   1314: instanceof net/minecraft/world/entity/LivingEntity
    //   1317: ifeq -> 1394
    //   1320: aload #17
    //   1322: checkcast net/minecraft/world/entity/LivingEntity
    //   1325: astore #18
    //   1327: aload #18
    //   1329: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1332: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1335: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1338: ifeq -> 1394
    //   1341: aload #18
    //   1343: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1346: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1349: aload_1
    //   1350: instanceof net/minecraft/world/entity/LivingEntity
    //   1353: ifeq -> 1390
    //   1356: aload_1
    //   1357: checkcast net/minecraft/world/entity/LivingEntity
    //   1360: astore #19
    //   1362: aload #19
    //   1364: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1367: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1370: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1373: ifeq -> 1390
    //   1376: aload #19
    //   1378: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1381: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1384: invokevirtual m_22135_ : ()D
    //   1387: goto -> 1391
    //   1390: dconst_0
    //   1391: invokevirtual m_22100_ : (D)V
    //   1394: aload #17
    //   1396: instanceof net/minecraft/world/entity/LivingEntity
    //   1399: ifeq -> 1450
    //   1402: aload #17
    //   1404: checkcast net/minecraft/world/entity/LivingEntity
    //   1407: astore #18
    //   1409: aload #18
    //   1411: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1414: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1417: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1420: ifeq -> 1450
    //   1423: aload #18
    //   1425: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1428: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1431: dload #10
    //   1433: aload_1
    //   1434: instanceof net/minecraft/world/entity/player/Player
    //   1437: ifeq -> 1444
    //   1440: iconst_5
    //   1441: goto -> 1445
    //   1444: iconst_1
    //   1445: i2d
    //   1446: dmul
    //   1447: invokevirtual m_22100_ : (D)V
    //   1450: aload #17
    //   1452: instanceof net/minecraft/world/entity/LivingEntity
    //   1455: ifeq -> 1508
    //   1458: aload #17
    //   1460: checkcast net/minecraft/world/entity/LivingEntity
    //   1463: astore #18
    //   1465: aload #18
    //   1467: aload_1
    //   1468: instanceof net/minecraft/world/entity/LivingEntity
    //   1471: ifeq -> 1488
    //   1474: aload_1
    //   1475: checkcast net/minecraft/world/entity/LivingEntity
    //   1478: astore #19
    //   1480: aload #19
    //   1482: invokevirtual m_21223_ : ()F
    //   1485: goto -> 1491
    //   1488: ldc_w -1.0
    //   1491: aload_1
    //   1492: instanceof net/minecraft/world/entity/player/Player
    //   1495: ifeq -> 1502
    //   1498: iconst_5
    //   1499: goto -> 1503
    //   1502: iconst_1
    //   1503: i2f
    //   1504: fmul
    //   1505: invokevirtual m_21153_ : (F)V
    //   1508: aload_1
    //   1509: instanceof net/minecraft/world/entity/LivingEntity
    //   1512: ifeq -> 1618
    //   1515: aload_1
    //   1516: checkcast net/minecraft/world/entity/LivingEntity
    //   1519: astore #18
    //   1521: aload #18
    //   1523: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1526: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1529: ifeq -> 1618
    //   1532: aload #17
    //   1534: instanceof net/minecraft/world/entity/LivingEntity
    //   1537: ifeq -> 1618
    //   1540: aload #17
    //   1542: checkcast net/minecraft/world/entity/LivingEntity
    //   1545: astore #19
    //   1547: aload #19
    //   1549: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1552: invokevirtual m_5776_ : ()Z
    //   1555: ifne -> 1618
    //   1558: aload #19
    //   1560: new net/minecraft/world/effect/MobEffectInstance
    //   1563: dup
    //   1564: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1567: ldc_w 2147483647
    //   1570: aload_1
    //   1571: instanceof net/minecraft/world/entity/LivingEntity
    //   1574: ifeq -> 1608
    //   1577: aload_1
    //   1578: checkcast net/minecraft/world/entity/LivingEntity
    //   1581: astore #20
    //   1583: aload #20
    //   1585: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1588: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1591: ifeq -> 1608
    //   1594: aload #20
    //   1596: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1599: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1602: invokevirtual m_19564_ : ()I
    //   1605: goto -> 1609
    //   1608: iconst_0
    //   1609: iconst_0
    //   1610: iconst_0
    //   1611: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1614: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1617: pop
    //   1618: aload #17
    //   1620: instanceof net/minecraft/world/entity/LivingEntity
    //   1623: ifeq -> 1666
    //   1626: aload #17
    //   1628: checkcast net/minecraft/world/entity/LivingEntity
    //   1631: astore #18
    //   1633: aload #18
    //   1635: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1638: invokevirtual m_5776_ : ()Z
    //   1641: ifne -> 1666
    //   1644: aload #18
    //   1646: new net/minecraft/world/effect/MobEffectInstance
    //   1649: dup
    //   1650: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1653: bipush #10
    //   1655: bipush #9
    //   1657: iconst_0
    //   1658: iconst_0
    //   1659: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1662: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1665: pop
    //   1666: aload #16
    //   1668: aload #17
    //   1670: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1673: pop
    //   1674: aload_1
    //   1675: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1678: ldc_w 'cnt3'
    //   1681: aload_1
    //   1682: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1685: ldc_w 'cnt3'
    //   1688: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1691: dconst_1
    //   1692: dadd
    //   1693: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1696: aload_1
    //   1697: instanceof net/minecraft/world/entity/Mob
    //   1700: ifeq -> 1717
    //   1703: aload_1
    //   1704: checkcast net/minecraft/world/entity/Mob
    //   1707: astore #16
    //   1709: aload #16
    //   1711: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1714: goto -> 1718
    //   1717: aconst_null
    //   1718: instanceof net/minecraft/world/entity/LivingEntity
    //   1721: ifeq -> 1738
    //   1724: aload_1
    //   1725: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1728: ldc_w 'PRESS_Z'
    //   1731: iconst_1
    //   1732: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1735: goto -> 1756
    //   1738: aload_1
    //   1739: instanceof net/minecraft/world/entity/player/Player
    //   1742: ifne -> 1756
    //   1745: aload_1
    //   1746: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1749: ldc_w 'PRESS_Z'
    //   1752: iconst_0
    //   1753: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1756: aload_1
    //   1757: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1760: ldc 'cnt2'
    //   1762: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1765: ldc2_w 200.0
    //   1768: dcmpl
    //   1769: iflt -> 1783
    //   1772: aload_1
    //   1773: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1776: ldc_w 'PRESS_Z'
    //   1779: iconst_0
    //   1780: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1783: aload_1
    //   1784: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1787: ldc_w 'PRESS_Z'
    //   1790: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1793: ifeq -> 1822
    //   1796: aload_1
    //   1797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1800: ldc_w 'cnt3'
    //   1803: aload_1
    //   1804: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1807: ldc_w 'cnt3'
    //   1810: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1813: ldc2_w 20.0
    //   1816: invokestatic min : (DD)D
    //   1819: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1822: aload_0
    //   1823: aload_1
    //   1824: dconst_0
    //   1825: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1828: aload_1
    //   1829: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1832: ldc_w 'cnt3'
    //   1835: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1838: ldc2_w 20.0
    //   1841: dcmpl
    //   1842: ifle -> 1856
    //   1845: aload_1
    //   1846: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1849: ldc_w 'skill'
    //   1852: dconst_0
    //   1853: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1856: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 4
    //   #32	-> 5
    //   #33	-> 7
    //   #34	-> 10
    //   #35	-> 13
    //   #36	-> 16
    //   #37	-> 19
    //   #38	-> 22
    //   #39	-> 25
    //   #40	-> 28
    //   #41	-> 34
    //   #42	-> 54
    //   #43	-> 74
    //   #44	-> 98
    //   #45	-> 119
    //   #46	-> 143
    //   #47	-> 178
    //   #48	-> 206
    //   #49	-> 224
    //   #50	-> 249
    //   #51	-> 305
    //   #49	-> 331
    //   #52	-> 334
    //   #53	-> 348
    //   #56	-> 362
    //   #57	-> 365
    //   #58	-> 380
    //   #59	-> 395
    //   #60	-> 405
    //   #61	-> 415
    //   #62	-> 425
    //   #63	-> 435
    //   #64	-> 450
    //   #65	-> 460
    //   #69	-> 470
    //   #70	-> 503
    //   #71	-> 523
    //   #72	-> 556
    //   #73	-> 574
    //   #74	-> 579
    //   #75	-> 593
    //   #76	-> 606
    //   #77	-> 615
    //   #78	-> 620
    //   #79	-> 630
    //   #80	-> 683
    //   #81	-> 736
    //   #83	-> 789
    //   #84	-> 804
    //   #85	-> 836
    //   #86	-> 867
    //   #87	-> 873
    //   #88	-> 910
    //   #89	-> 912
    //   #90	-> 919
    //   #91	-> 926
    //   #92	-> 933
    //   #93	-> 939
    //   #96	-> 942
    //   #98	-> 945
    //   #99	-> 949
    //   #101	-> 952
    //   #78	-> 960
    //   #103	-> 966
    //   #104	-> 993
    //   #105	-> 1006
    //   #106	-> 1038
    //   #107	-> 1043
    //   #108	-> 1063
    //   #109	-> 1069
    //   #111	-> 1081
    //   #112	-> 1085
    //   #113	-> 1094
    //   #114	-> 1100
    //   #115	-> 1110
    //   #116	-> 1120
    //   #117	-> 1130
    //   #118	-> 1140
    //   #119	-> 1155
    //   #120	-> 1165
    //   #123	-> 1175
    //   #124	-> 1210
    //   #125	-> 1230
    //   #126	-> 1259
    //   #127	-> 1267
    //   #128	-> 1312
    //   #129	-> 1341
    //   #130	-> 1349
    //   #131	-> 1394
    //   #132	-> 1423
    //   #133	-> 1450
    //   #134	-> 1465
    //   #135	-> 1508
    //   #136	-> 1532
    //   #137	-> 1558
    //   #138	-> 1570
    //   #137	-> 1614
    //   #140	-> 1618
    //   #141	-> 1644
    //   #142	-> 1666
    //   #146	-> 1674
    //   #147	-> 1696
    //   #148	-> 1724
    //   #150	-> 1738
    //   #151	-> 1745
    //   #154	-> 1756
    //   #155	-> 1772
    //   #157	-> 1783
    //   #158	-> 1796
    //   #160	-> 1822
    //   #161	-> 1828
    //   #162	-> 1845
    //   #164	-> 1856
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   87	32	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   132	46	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   191	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   237	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   262	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   287	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   318	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   450	20	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   365	105	17	_ent	Lnet/minecraft/world/entity/Entity;
    //   483	40	16	_livingEntity25	Lnet/minecraft/world/entity/LivingEntity;
    //   536	38	16	_livingEntity26	Lnet/minecraft/world/entity/LivingEntity;
    //   606	9	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   867	75	20	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   804	141	17	_center	Lnet/minecraft/world/phys/Vec3;
    //   836	109	18	_entfound	Ljava/util/List;
    //   623	343	16	index0	I
    //   979	9	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1155	20	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1085	90	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   1190	40	18	_livingEntity47	Lnet/minecraft/world/entity/LivingEntity;
    //   1280	28	19	_livingEntity48	Lnet/minecraft/world/entity/LivingEntity;
    //   1245	67	18	_livingEntity50	Lnet/minecraft/world/entity/LivingEntity;
    //   1362	28	19	_livingEntity51	Lnet/minecraft/world/entity/LivingEntity;
    //   1327	67	18	_livingEntity53	Lnet/minecraft/world/entity/LivingEntity;
    //   1409	41	18	_livingEntity56	Lnet/minecraft/world/entity/LivingEntity;
    //   1480	8	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1465	43	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1583	25	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1547	71	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1521	97	18	_livEnt61	Lnet/minecraft/world/entity/LivingEntity;
    //   1633	33	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1038	636	17	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1006	668	16	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1709	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   0	1857	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1857	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1850	2	SUCCESS	Z
    //   10	1847	3	target_uuid	Ljava/lang/String;
    //   13	1844	4	x_center	D
    //   16	1841	6	size	D
    //   19	1838	8	z_center	D
    //   22	1835	10	HP	D
    //   25	1832	12	y_center	D
    //   28	1829	14	dis	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   836	109	18	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillRantaEyeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */