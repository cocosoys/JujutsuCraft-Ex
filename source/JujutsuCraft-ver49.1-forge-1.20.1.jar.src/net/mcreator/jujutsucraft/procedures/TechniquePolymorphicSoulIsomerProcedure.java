package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniquePolymorphicSoulIsomerProcedure {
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
    //   27: dconst_0
    //   28: dstore #17
    //   30: aload_1
    //   31: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   34: ldc 'cnt1'
    //   36: aload_1
    //   37: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   40: ldc 'cnt1'
    //   42: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   45: dconst_1
    //   46: dadd
    //   47: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   50: aload_1
    //   51: invokevirtual m_146908_ : ()F
    //   54: f2d
    //   55: dstore #11
    //   57: aload_1
    //   58: invokevirtual m_146909_ : ()F
    //   61: f2d
    //   62: dstore #13
    //   64: aload_1
    //   65: astore #19
    //   67: aload #19
    //   69: dload #11
    //   71: invokestatic random : ()D
    //   74: ldc2_w 0.5
    //   77: dsub
    //   78: ldc2_w 120.0
    //   81: dmul
    //   82: dadd
    //   83: d2f
    //   84: invokevirtual m_146922_ : (F)V
    //   87: aload #19
    //   89: dload #13
    //   91: d2f
    //   92: invokevirtual m_146926_ : (F)V
    //   95: aload #19
    //   97: aload #19
    //   99: invokevirtual m_146908_ : ()F
    //   102: invokevirtual m_5618_ : (F)V
    //   105: aload #19
    //   107: aload #19
    //   109: invokevirtual m_146908_ : ()F
    //   112: invokevirtual m_5616_ : (F)V
    //   115: aload #19
    //   117: aload #19
    //   119: invokevirtual m_146908_ : ()F
    //   122: putfield f_19859_ : F
    //   125: aload #19
    //   127: aload #19
    //   129: invokevirtual m_146909_ : ()F
    //   132: putfield f_19860_ : F
    //   135: aload #19
    //   137: instanceof net/minecraft/world/entity/LivingEntity
    //   140: ifeq -> 170
    //   143: aload #19
    //   145: checkcast net/minecraft/world/entity/LivingEntity
    //   148: astore #20
    //   150: aload #20
    //   152: aload #20
    //   154: invokevirtual m_146908_ : ()F
    //   157: putfield f_20884_ : F
    //   160: aload #20
    //   162: aload #20
    //   164: invokevirtual m_146908_ : ()F
    //   167: putfield f_20886_ : F
    //   170: aload_1
    //   171: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   174: new net/minecraft/world/level/ClipContext
    //   177: dup
    //   178: aload_1
    //   179: fconst_1
    //   180: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   183: aload_1
    //   184: fconst_1
    //   185: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   188: aload_1
    //   189: fconst_1
    //   190: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   193: ldc2_w 3.0
    //   196: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   199: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   202: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   205: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   208: aload_1
    //   209: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   212: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   215: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   218: invokevirtual m_123341_ : ()I
    //   221: i2d
    //   222: dstore_3
    //   223: aload_1
    //   224: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   227: new net/minecraft/world/level/ClipContext
    //   230: dup
    //   231: aload_1
    //   232: fconst_1
    //   233: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   236: aload_1
    //   237: fconst_1
    //   238: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   241: aload_1
    //   242: fconst_1
    //   243: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   246: ldc2_w 3.0
    //   249: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   252: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   255: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   258: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   261: aload_1
    //   262: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   265: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   268: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   271: invokevirtual m_123342_ : ()I
    //   274: i2d
    //   275: dstore #5
    //   277: aload_1
    //   278: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   281: new net/minecraft/world/level/ClipContext
    //   284: dup
    //   285: aload_1
    //   286: fconst_1
    //   287: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   290: aload_1
    //   291: fconst_1
    //   292: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   295: aload_1
    //   296: fconst_1
    //   297: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   300: ldc2_w 3.0
    //   303: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   306: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   309: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   312: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   315: aload_1
    //   316: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   319: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   322: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   325: invokevirtual m_123343_ : ()I
    //   328: i2d
    //   329: dstore #7
    //   331: aload_1
    //   332: astore #19
    //   334: aload #19
    //   336: dload #11
    //   338: d2f
    //   339: invokevirtual m_146922_ : (F)V
    //   342: aload #19
    //   344: dload #13
    //   346: d2f
    //   347: invokevirtual m_146926_ : (F)V
    //   350: aload #19
    //   352: aload #19
    //   354: invokevirtual m_146908_ : ()F
    //   357: invokevirtual m_5618_ : (F)V
    //   360: aload #19
    //   362: aload #19
    //   364: invokevirtual m_146908_ : ()F
    //   367: invokevirtual m_5616_ : (F)V
    //   370: aload #19
    //   372: aload #19
    //   374: invokevirtual m_146908_ : ()F
    //   377: putfield f_19859_ : F
    //   380: aload #19
    //   382: aload #19
    //   384: invokevirtual m_146909_ : ()F
    //   387: putfield f_19860_ : F
    //   390: aload #19
    //   392: instanceof net/minecraft/world/entity/LivingEntity
    //   395: ifeq -> 425
    //   398: aload #19
    //   400: checkcast net/minecraft/world/entity/LivingEntity
    //   403: astore #20
    //   405: aload #20
    //   407: aload #20
    //   409: invokevirtual m_146908_ : ()F
    //   412: putfield f_20884_ : F
    //   415: aload #20
    //   417: aload #20
    //   419: invokevirtual m_146908_ : ()F
    //   422: putfield f_20886_ : F
    //   425: aload_1
    //   426: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   429: ldc 'friend_num'
    //   431: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   434: dconst_0
    //   435: dcmpl
    //   436: ifne -> 451
    //   439: aload_1
    //   440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   443: ldc 'friend_num'
    //   445: invokestatic random : ()D
    //   448: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   451: aload_0
    //   452: instanceof net/minecraft/server/level/ServerLevel
    //   455: ifeq -> 924
    //   458: aload_0
    //   459: checkcast net/minecraft/server/level/ServerLevel
    //   462: astore #19
    //   464: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.POLYMORPHIC_SOUL_ISOMER : Lnet/minecraftforge/registries/RegistryObject;
    //   467: invokevirtual get : ()Ljava/lang/Object;
    //   470: checkcast net/minecraft/world/entity/EntityType
    //   473: aload #19
    //   475: aconst_null
    //   476: aconst_null
    //   477: dload_3
    //   478: dload #5
    //   480: dload #7
    //   482: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   485: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   488: iconst_0
    //   489: iconst_0
    //   490: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   493: astore #20
    //   495: aload #20
    //   497: ifnull -> 924
    //   500: aload #20
    //   502: aload_0
    //   503: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   508: invokeinterface m_188501_ : ()F
    //   513: ldc 360.0
    //   515: fmul
    //   516: invokevirtual m_146922_ : (F)V
    //   519: aload #20
    //   521: astore #21
    //   523: aload #21
    //   525: aload_1
    //   526: invokevirtual m_146908_ : ()F
    //   529: invokevirtual m_146922_ : (F)V
    //   532: aload #21
    //   534: aload_1
    //   535: invokevirtual m_146909_ : ()F
    //   538: invokevirtual m_146926_ : (F)V
    //   541: aload #21
    //   543: aload #21
    //   545: invokevirtual m_146908_ : ()F
    //   548: invokevirtual m_5618_ : (F)V
    //   551: aload #21
    //   553: aload #21
    //   555: invokevirtual m_146908_ : ()F
    //   558: invokevirtual m_5616_ : (F)V
    //   561: aload #21
    //   563: aload #21
    //   565: invokevirtual m_146908_ : ()F
    //   568: putfield f_19859_ : F
    //   571: aload #21
    //   573: aload #21
    //   575: invokevirtual m_146909_ : ()F
    //   578: putfield f_19860_ : F
    //   581: aload #21
    //   583: instanceof net/minecraft/world/entity/LivingEntity
    //   586: ifeq -> 616
    //   589: aload #21
    //   591: checkcast net/minecraft/world/entity/LivingEntity
    //   594: astore #22
    //   596: aload #22
    //   598: aload #22
    //   600: invokevirtual m_146908_ : ()F
    //   603: putfield f_20884_ : F
    //   606: aload #22
    //   608: aload #22
    //   610: invokevirtual m_146908_ : ()F
    //   613: putfield f_20886_ : F
    //   616: aload #20
    //   618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   621: ldc 'OWNER_UUID'
    //   623: aload_1
    //   624: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   627: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   630: aload #20
    //   632: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   635: ldc 'friend_num'
    //   637: aload_1
    //   638: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   641: ldc 'friend_num'
    //   643: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   646: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   649: aload #20
    //   651: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   654: ldc 'friend_num_worker'
    //   656: aload_1
    //   657: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   660: ldc 'friend_num'
    //   662: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   665: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   668: aload #20
    //   670: instanceof net/minecraft/world/entity/LivingEntity
    //   673: ifeq -> 840
    //   676: aload #20
    //   678: checkcast net/minecraft/world/entity/LivingEntity
    //   681: astore #21
    //   683: aload #21
    //   685: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   688: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   691: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   694: ifeq -> 840
    //   697: aload #21
    //   699: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   702: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   705: aload #20
    //   707: instanceof net/minecraft/world/entity/LivingEntity
    //   710: ifeq -> 748
    //   713: aload #20
    //   715: checkcast net/minecraft/world/entity/LivingEntity
    //   718: astore #22
    //   720: aload #22
    //   722: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   725: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   728: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   731: ifeq -> 748
    //   734: aload #22
    //   736: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   739: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   742: invokevirtual m_22115_ : ()D
    //   745: goto -> 749
    //   748: dconst_0
    //   749: aload_1
    //   750: instanceof net/minecraft/world/entity/LivingEntity
    //   753: ifeq -> 790
    //   756: aload_1
    //   757: checkcast net/minecraft/world/entity/LivingEntity
    //   760: astore #23
    //   762: aload #23
    //   764: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   767: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   770: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   773: ifeq -> 790
    //   776: aload #23
    //   778: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   781: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   784: invokevirtual m_22115_ : ()D
    //   787: goto -> 791
    //   790: dconst_0
    //   791: aload_1
    //   792: instanceof net/minecraft/world/entity/LivingEntity
    //   795: ifeq -> 829
    //   798: aload_1
    //   799: checkcast net/minecraft/world/entity/LivingEntity
    //   802: astore #24
    //   804: aload #24
    //   806: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   809: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   812: ifeq -> 829
    //   815: aload #24
    //   817: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   820: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   823: invokevirtual m_19564_ : ()I
    //   826: goto -> 830
    //   829: iconst_0
    //   830: iconst_3
    //   831: imul
    //   832: i2d
    //   833: dadd
    //   834: dconst_1
    //   835: dmul
    //   836: dadd
    //   837: invokevirtual m_22100_ : (D)V
    //   840: aload #20
    //   842: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   845: ldc 'JujutsuSorcerer'
    //   847: aload_1
    //   848: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   851: ldc 'JujutsuSorcerer'
    //   853: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   856: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   859: aload #20
    //   861: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   864: ldc_w 'CurseUser'
    //   867: aload_1
    //   868: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   871: ldc_w 'CurseUser'
    //   874: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   877: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   880: aload #20
    //   882: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   885: ldc_w 'Player'
    //   888: aload_1
    //   889: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   892: ldc_w 'Player'
    //   895: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   898: ifne -> 908
    //   901: aload_1
    //   902: instanceof net/minecraft/world/entity/player/Player
    //   905: ifeq -> 912
    //   908: iconst_1
    //   909: goto -> 913
    //   912: iconst_0
    //   913: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   916: aload #19
    //   918: aload #20
    //   920: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   923: pop
    //   924: aload_1
    //   925: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   928: ldc 'cnt1'
    //   930: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   933: ldc2_w 2.0
    //   936: dcmpl
    //   937: ifle -> 1015
    //   940: aload_1
    //   941: instanceof net/minecraft/world/entity/LivingEntity
    //   944: ifeq -> 1004
    //   947: aload_1
    //   948: checkcast net/minecraft/world/entity/LivingEntity
    //   951: astore #19
    //   953: aload #19
    //   955: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   958: invokevirtual m_5776_ : ()Z
    //   961: ifne -> 1004
    //   964: aload #19
    //   966: new net/minecraft/world/effect/MobEffectInstance
    //   969: dup
    //   970: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   973: invokevirtual get : ()Ljava/lang/Object;
    //   976: checkcast net/minecraft/world/effect/MobEffect
    //   979: aload_1
    //   980: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   983: ldc_w 'COOLDOWN_TICKS'
    //   986: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   989: ldc2_w 2.0
    //   992: dmul
    //   993: d2i
    //   994: iconst_0
    //   995: iconst_0
    //   996: iconst_0
    //   997: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1000: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1003: pop
    //   1004: aload_1
    //   1005: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1008: ldc_w 'skill'
    //   1011: dconst_0
    //   1012: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1015: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 4
    //   #22	-> 5
    //   #23	-> 7
    //   #24	-> 9
    //   #25	-> 12
    //   #26	-> 15
    //   #27	-> 18
    //   #28	-> 21
    //   #29	-> 24
    //   #30	-> 27
    //   #31	-> 30
    //   #32	-> 50
    //   #33	-> 57
    //   #35	-> 64
    //   #36	-> 67
    //   #37	-> 87
    //   #38	-> 95
    //   #39	-> 105
    //   #40	-> 115
    //   #41	-> 125
    //   #42	-> 135
    //   #43	-> 150
    //   #44	-> 160
    //   #47	-> 170
    //   #48	-> 223
    //   #49	-> 277
    //   #51	-> 331
    //   #52	-> 334
    //   #53	-> 342
    //   #54	-> 350
    //   #55	-> 360
    //   #56	-> 370
    //   #57	-> 380
    //   #58	-> 390
    //   #59	-> 405
    //   #60	-> 415
    //   #63	-> 425
    //   #64	-> 439
    //   #66	-> 451
    //   #67	-> 464
    //   #68	-> 495
    //   #69	-> 500
    //   #71	-> 519
    //   #72	-> 523
    //   #73	-> 532
    //   #74	-> 541
    //   #75	-> 551
    //   #76	-> 561
    //   #77	-> 571
    //   #78	-> 581
    //   #79	-> 596
    //   #80	-> 606
    //   #83	-> 616
    //   #84	-> 630
    //   #85	-> 649
    //   #86	-> 668
    //   #87	-> 697
    //   #88	-> 705
    //   #89	-> 749
    //   #90	-> 791
    //   #88	-> 837
    //   #91	-> 840
    //   #92	-> 859
    //   #93	-> 880
    //   #94	-> 916
    //   #97	-> 924
    //   #98	-> 940
    //   #99	-> 964
    //   #100	-> 1004
    //   #102	-> 1015
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   150	20	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   67	103	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   405	20	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   334	91	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   596	20	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   523	93	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   720	28	22	_livingEntity25	Lnet/minecraft/world/entity/LivingEntity;
    //   762	28	23	_livingEntity26	Lnet/minecraft/world/entity/LivingEntity;
    //   804	25	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   683	157	21	_livingEntity29	Lnet/minecraft/world/entity/LivingEntity;
    //   495	429	20	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   464	460	19	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   953	51	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1016	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1016	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1009	2	logic_a	Z
    //   9	1007	3	x_pos	D
    //   12	1004	5	y_pos	D
    //   15	1001	7	z_pos	D
    //   18	998	9	HP	D
    //   21	995	11	yaw	D
    //   24	992	13	pitch	D
    //   27	989	15	size	D
    //   30	986	17	dis	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniquePolymorphicSoulIsomerProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */