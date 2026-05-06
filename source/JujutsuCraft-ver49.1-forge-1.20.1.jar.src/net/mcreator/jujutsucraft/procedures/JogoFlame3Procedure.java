package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class JogoFlame3Procedure {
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
    //   25: aconst_null
    //   26: astore #16
    //   28: aload_1
    //   29: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   32: ldc 'cnt1'
    //   34: aload_1
    //   35: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   38: ldc 'cnt1'
    //   40: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   43: dconst_1
    //   44: dadd
    //   45: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   48: aload_1
    //   49: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   52: ldc 'cnt2'
    //   54: aload_1
    //   55: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   58: ldc 'cnt2'
    //   60: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   63: dconst_1
    //   64: dadd
    //   65: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   68: aload_1
    //   69: instanceof net/minecraft/world/entity/Mob
    //   72: ifeq -> 89
    //   75: aload_1
    //   76: checkcast net/minecraft/world/entity/Mob
    //   79: astore #17
    //   81: aload #17
    //   83: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   86: goto -> 90
    //   89: aconst_null
    //   90: astore #16
    //   92: aload #16
    //   94: instanceof net/minecraft/world/entity/LivingEntity
    //   97: ifeq -> 130
    //   100: aload #16
    //   102: invokevirtual m_20185_ : ()D
    //   105: aload #16
    //   107: invokevirtual m_20186_ : ()D
    //   110: aload #16
    //   112: invokevirtual m_20206_ : ()F
    //   115: f2d
    //   116: ldc2_w 0.5
    //   119: dmul
    //   120: dadd
    //   121: aload #16
    //   123: invokevirtual m_20189_ : ()D
    //   126: aload_1
    //   127: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   130: aload_1
    //   131: invokevirtual m_146908_ : ()F
    //   134: ldc 90.0
    //   136: fadd
    //   137: f2d
    //   138: invokestatic toRadians : (D)D
    //   141: dstore #14
    //   143: aload_1
    //   144: invokevirtual m_146909_ : ()F
    //   147: f2d
    //   148: invokestatic toRadians : (D)D
    //   151: dstore_2
    //   152: aload_1
    //   153: invokevirtual m_20185_ : ()D
    //   156: dload #14
    //   158: invokestatic cos : (D)D
    //   161: dload #8
    //   163: invokestatic cos : (D)D
    //   166: dmul
    //   167: fconst_1
    //   168: aload_1
    //   169: invokevirtual m_20205_ : ()F
    //   172: fadd
    //   173: f2d
    //   174: dmul
    //   175: dadd
    //   176: dstore #6
    //   178: aload_1
    //   179: invokevirtual m_20186_ : ()D
    //   182: aload_1
    //   183: invokevirtual m_20206_ : ()F
    //   186: f2d
    //   187: ldc2_w 0.6
    //   190: dmul
    //   191: dadd
    //   192: dload #8
    //   194: invokestatic sin : (D)D
    //   197: ldc2_w -1.0
    //   200: dmul
    //   201: fconst_1
    //   202: aload_1
    //   203: invokevirtual m_20205_ : ()F
    //   206: fadd
    //   207: f2d
    //   208: dmul
    //   209: dadd
    //   210: dstore #10
    //   212: aload_1
    //   213: invokevirtual m_20189_ : ()D
    //   216: dload #14
    //   218: invokestatic sin : (D)D
    //   221: dload #8
    //   223: invokestatic cos : (D)D
    //   226: dmul
    //   227: fconst_1
    //   228: aload_1
    //   229: invokevirtual m_20205_ : ()F
    //   232: fadd
    //   233: f2d
    //   234: dmul
    //   235: dadd
    //   236: dstore #12
    //   238: aload_1
    //   239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   242: ldc 'cnt1'
    //   244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   247: dconst_1
    //   248: dcmpg
    //   249: ifgt -> 963
    //   252: aload_1
    //   253: instanceof net/minecraft/world/entity/LivingEntity
    //   256: ifeq -> 296
    //   259: aload_1
    //   260: checkcast net/minecraft/world/entity/LivingEntity
    //   263: astore #17
    //   265: aload #17
    //   267: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   270: invokevirtual m_5776_ : ()Z
    //   273: ifne -> 296
    //   276: aload #17
    //   278: new net/minecraft/world/effect/MobEffectInstance
    //   281: dup
    //   282: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   285: iconst_5
    //   286: iconst_4
    //   287: iconst_0
    //   288: iconst_0
    //   289: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   292: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   295: pop
    //   296: aload_1
    //   297: instanceof net/minecraft/world/entity/LivingEntity
    //   300: ifeq -> 355
    //   303: aload_1
    //   304: checkcast net/minecraft/world/entity/LivingEntity
    //   307: astore #17
    //   309: aload #17
    //   311: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   314: invokevirtual m_5776_ : ()Z
    //   317: ifne -> 355
    //   320: aload #17
    //   322: new net/minecraft/world/effect/MobEffectInstance
    //   325: dup
    //   326: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   329: invokevirtual get : ()Ljava/lang/Object;
    //   332: checkcast net/minecraft/world/effect/MobEffect
    //   335: aload_1
    //   336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   339: ldc 'COOLDOWN_TICKS'
    //   341: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   344: d2i
    //   345: iconst_0
    //   346: iconst_0
    //   347: iconst_0
    //   348: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   351: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   354: pop
    //   355: aload #16
    //   357: instanceof net/minecraft/world/entity/LivingEntity
    //   360: ifeq -> 525
    //   363: aload_1
    //   364: instanceof net/minecraft/world/entity/LivingEntity
    //   367: ifeq -> 409
    //   370: aload_1
    //   371: checkcast net/minecraft/world/entity/LivingEntity
    //   374: astore #17
    //   376: aload #17
    //   378: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   381: invokevirtual m_5776_ : ()Z
    //   384: ifne -> 409
    //   387: aload #17
    //   389: new net/minecraft/world/effect/MobEffectInstance
    //   392: dup
    //   393: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   396: bipush #10
    //   398: bipush #9
    //   400: iconst_0
    //   401: iconst_0
    //   402: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   405: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   408: pop
    //   409: aload_1
    //   410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   413: ldc 'PRESS_Z'
    //   415: iconst_0
    //   416: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   419: aload_0
    //   420: aload_1
    //   421: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   424: ldc2_w 8.0
    //   427: dcmpl
    //   428: ifle -> 499
    //   431: aload #16
    //   433: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   436: ldc 'skill'
    //   438: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   441: dconst_0
    //   442: dcmpl
    //   443: ifeq -> 489
    //   446: aload #16
    //   448: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   451: ldc 'skill'
    //   453: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   456: dconst_0
    //   457: dcmpl
    //   458: ifeq -> 474
    //   461: aload #16
    //   463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   466: ldc 'attack'
    //   468: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   471: ifne -> 489
    //   474: aload #16
    //   476: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   479: ldc 'Damage'
    //   481: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   484: dconst_0
    //   485: dcmpl
    //   486: ifne -> 499
    //   489: aload_1
    //   490: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   493: ldc 'PRESS_Z'
    //   495: iconst_1
    //   496: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   499: aload_1
    //   500: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   503: ldc 'cnt6'
    //   505: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   508: ldc2_w 5.0
    //   511: dcmpl
    //   512: iflt -> 525
    //   515: aload_1
    //   516: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   519: ldc 'PRESS_Z'
    //   521: iconst_0
    //   522: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   525: aload_1
    //   526: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   529: ldc 'PRESS_Z'
    //   531: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   534: ifeq -> 963
    //   537: aload_1
    //   538: instanceof net/minecraft/world/entity/LivingEntity
    //   541: ifeq -> 590
    //   544: aload_1
    //   545: checkcast net/minecraft/world/entity/LivingEntity
    //   548: astore #17
    //   550: aload #17
    //   552: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   555: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   558: invokevirtual get : ()Ljava/lang/Object;
    //   561: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   564: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   567: ifeq -> 590
    //   570: aload #17
    //   572: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   575: invokevirtual get : ()Ljava/lang/Object;
    //   578: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   581: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   584: ldc2_w -4.0
    //   587: invokevirtual m_22100_ : (D)V
    //   590: aload_0
    //   591: aload_1
    //   592: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   595: aload_1
    //   596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   599: ldc 'cnt1'
    //   601: dconst_0
    //   602: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   605: aload_1
    //   606: instanceof net/minecraft/world/entity/LivingEntity
    //   609: ifeq -> 664
    //   612: aload_1
    //   613: checkcast net/minecraft/world/entity/LivingEntity
    //   616: astore #17
    //   618: aload #17
    //   620: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   623: invokevirtual m_5776_ : ()Z
    //   626: ifne -> 664
    //   629: aload #17
    //   631: new net/minecraft/world/effect/MobEffectInstance
    //   634: dup
    //   635: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   638: invokevirtual get : ()Ljava/lang/Object;
    //   641: checkcast net/minecraft/world/effect/MobEffect
    //   644: aload_1
    //   645: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   648: ldc 'COOLDOWN_TICKS'
    //   650: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   653: d2i
    //   654: iconst_0
    //   655: iconst_0
    //   656: iconst_0
    //   657: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   660: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   663: pop
    //   664: aload_1
    //   665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   668: ldc 'cnt6'
    //   670: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   673: ldc2_w 5.0
    //   676: dcmpl
    //   677: iflt -> 729
    //   680: aload_0
    //   681: instanceof net/minecraft/server/level/ServerLevel
    //   684: ifeq -> 726
    //   687: aload_0
    //   688: checkcast net/minecraft/server/level/ServerLevel
    //   691: astore #17
    //   693: aload #17
    //   695: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   698: dload #6
    //   700: dload #10
    //   702: dload #12
    //   704: aload_1
    //   705: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   708: ldc 'cnt6'
    //   710: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   713: dconst_1
    //   714: dadd
    //   715: d2i
    //   716: dconst_0
    //   717: dconst_0
    //   718: dconst_0
    //   719: ldc2_w 0.05
    //   722: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   725: pop
    //   726: goto -> 773
    //   729: aload_0
    //   730: instanceof net/minecraft/server/level/ServerLevel
    //   733: ifeq -> 773
    //   736: aload_0
    //   737: checkcast net/minecraft/server/level/ServerLevel
    //   740: astore #17
    //   742: aload #17
    //   744: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   747: dload #6
    //   749: dload #10
    //   751: dload #12
    //   753: aload_1
    //   754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   757: ldc 'cnt6'
    //   759: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   762: dconst_1
    //   763: dadd
    //   764: d2i
    //   765: dconst_0
    //   766: dconst_0
    //   767: dconst_0
    //   768: dconst_0
    //   769: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   772: pop
    //   773: aload_0
    //   774: instanceof net/minecraft/server/level/ServerLevel
    //   777: ifeq -> 817
    //   780: aload_0
    //   781: checkcast net/minecraft/server/level/ServerLevel
    //   784: astore #17
    //   786: aload #17
    //   788: getstatic net/minecraft/core/particles/ParticleTypes.f_123810_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   791: dload #6
    //   793: dload #10
    //   795: dload #12
    //   797: aload_1
    //   798: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   801: ldc 'cnt6'
    //   803: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   806: dconst_1
    //   807: dadd
    //   808: d2i
    //   809: dconst_0
    //   810: dconst_0
    //   811: dconst_0
    //   812: dconst_0
    //   813: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   816: pop
    //   817: aload_1
    //   818: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   821: ldc 'cnt6'
    //   823: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   826: ldc2_w 5.0
    //   829: dcmpg
    //   830: ifge -> 963
    //   833: aload_1
    //   834: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   837: ldc 'cnt6'
    //   839: aload_1
    //   840: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   843: ldc 'cnt6'
    //   845: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   848: ldc2_w 0.1
    //   851: dadd
    //   852: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   855: aload_1
    //   856: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   859: ldc 'cnt6'
    //   861: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   864: ldc2_w 5.0
    //   867: dcmpl
    //   868: iflt -> 963
    //   871: aload_1
    //   872: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   875: ldc 'cnt6'
    //   877: ldc2_w 5.0
    //   880: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   883: aload_0
    //   884: instanceof net/minecraft/world/level/Level
    //   887: ifeq -> 921
    //   890: aload_0
    //   891: checkcast net/minecraft/world/level/Level
    //   894: astore #17
    //   896: aload #17
    //   898: invokevirtual m_5776_ : ()Z
    //   901: ifne -> 921
    //   904: aload #17
    //   906: aconst_null
    //   907: dload #6
    //   909: dload #10
    //   911: dload #12
    //   913: fconst_0
    //   914: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   917: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   920: pop
    //   921: aload_0
    //   922: instanceof net/minecraft/server/level/ServerLevel
    //   925: ifeq -> 963
    //   928: aload_0
    //   929: checkcast net/minecraft/server/level/ServerLevel
    //   932: astore #17
    //   934: aload #17
    //   936: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   939: dload #6
    //   941: dload #10
    //   943: dload #12
    //   945: bipush #20
    //   947: ldc2_w 0.5
    //   950: ldc2_w 0.5
    //   953: ldc2_w 0.5
    //   956: ldc2_w 0.1
    //   959: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   962: pop
    //   963: aload_1
    //   964: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   967: ldc 'cnt1'
    //   969: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   972: ldc2_w 2.0
    //   975: dcmpl
    //   976: ifne -> 1646
    //   979: aload_1
    //   980: instanceof net/minecraft/world/entity/LivingEntity
    //   983: ifeq -> 1001
    //   986: aload_1
    //   987: checkcast net/minecraft/world/entity/LivingEntity
    //   990: astore #17
    //   992: aload #17
    //   994: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   997: iconst_1
    //   998: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1001: bipush #40
    //   1003: aload_1
    //   1004: instanceof net/minecraft/world/entity/LivingEntity
    //   1007: ifeq -> 1041
    //   1010: aload_1
    //   1011: checkcast net/minecraft/world/entity/LivingEntity
    //   1014: astore #17
    //   1016: aload #17
    //   1018: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1021: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1024: ifeq -> 1041
    //   1027: aload #17
    //   1029: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1032: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1035: invokevirtual m_19564_ : ()I
    //   1038: goto -> 1042
    //   1041: iconst_0
    //   1042: bipush #8
    //   1044: imul
    //   1045: iadd
    //   1046: i2d
    //   1047: dstore #4
    //   1049: aload_0
    //   1050: instanceof net/minecraft/server/level/ServerLevel
    //   1053: ifeq -> 1499
    //   1056: aload_0
    //   1057: checkcast net/minecraft/server/level/ServerLevel
    //   1060: astore #17
    //   1062: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENERGY_BALL_WHITE : Lnet/minecraftforge/registries/RegistryObject;
    //   1065: invokevirtual get : ()Ljava/lang/Object;
    //   1068: checkcast net/minecraft/world/entity/EntityType
    //   1071: aload #17
    //   1073: aconst_null
    //   1074: aconst_null
    //   1075: dload #6
    //   1077: dload #10
    //   1079: dload #12
    //   1081: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1084: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1087: iconst_0
    //   1088: iconst_0
    //   1089: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1092: astore #18
    //   1094: aload #18
    //   1096: ifnull -> 1499
    //   1099: aload #18
    //   1101: aload_0
    //   1102: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1107: invokeinterface m_188501_ : ()F
    //   1112: ldc_w 360.0
    //   1115: fmul
    //   1116: invokevirtual m_146922_ : (F)V
    //   1119: aload_1
    //   1120: aload #18
    //   1122: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1125: aload #18
    //   1127: astore #19
    //   1129: aload #19
    //   1131: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1134: invokevirtual m_5776_ : ()Z
    //   1137: ifne -> 1232
    //   1140: aload #19
    //   1142: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1145: ifnull -> 1232
    //   1148: aload #19
    //   1150: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1153: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1156: new net/minecraft/commands/CommandSourceStack
    //   1159: dup
    //   1160: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1163: aload #19
    //   1165: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1168: aload #19
    //   1170: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1173: aload #19
    //   1175: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1178: instanceof net/minecraft/server/level/ServerLevel
    //   1181: ifeq -> 1195
    //   1184: aload #19
    //   1186: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1189: checkcast net/minecraft/server/level/ServerLevel
    //   1192: goto -> 1196
    //   1195: aconst_null
    //   1196: iconst_4
    //   1197: aload #19
    //   1199: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1202: invokeinterface getString : ()Ljava/lang/String;
    //   1207: aload #19
    //   1209: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1212: aload #19
    //   1214: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1217: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1220: aload #19
    //   1222: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1225: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1228: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1231: pop
    //   1232: aload #18
    //   1234: astore #19
    //   1236: aload #19
    //   1238: aload_1
    //   1239: invokevirtual m_146908_ : ()F
    //   1242: invokevirtual m_146922_ : (F)V
    //   1245: aload #19
    //   1247: aload_1
    //   1248: invokevirtual m_146909_ : ()F
    //   1251: invokevirtual m_146926_ : (F)V
    //   1254: aload #19
    //   1256: aload #19
    //   1258: invokevirtual m_146908_ : ()F
    //   1261: invokevirtual m_5618_ : (F)V
    //   1264: aload #19
    //   1266: aload #19
    //   1268: invokevirtual m_146908_ : ()F
    //   1271: invokevirtual m_5616_ : (F)V
    //   1274: aload #19
    //   1276: aload #19
    //   1278: invokevirtual m_146908_ : ()F
    //   1281: putfield f_19859_ : F
    //   1284: aload #19
    //   1286: aload #19
    //   1288: invokevirtual m_146909_ : ()F
    //   1291: putfield f_19860_ : F
    //   1294: aload #19
    //   1296: instanceof net/minecraft/world/entity/LivingEntity
    //   1299: ifeq -> 1329
    //   1302: aload #19
    //   1304: checkcast net/minecraft/world/entity/LivingEntity
    //   1307: astore #20
    //   1309: aload #20
    //   1311: aload #20
    //   1313: invokevirtual m_146908_ : ()F
    //   1316: putfield f_20884_ : F
    //   1319: aload #20
    //   1321: aload #20
    //   1323: invokevirtual m_146908_ : ()F
    //   1326: putfield f_20886_ : F
    //   1329: aload #18
    //   1331: instanceof net/minecraft/world/entity/LivingEntity
    //   1334: ifeq -> 1371
    //   1337: aload #18
    //   1339: checkcast net/minecraft/world/entity/LivingEntity
    //   1342: astore #19
    //   1344: aload #19
    //   1346: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1349: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1352: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1355: ifeq -> 1371
    //   1358: aload #19
    //   1360: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1363: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1366: dload #4
    //   1368: invokevirtual m_22100_ : (D)V
    //   1371: aload #18
    //   1373: instanceof net/minecraft/world/entity/LivingEntity
    //   1376: ifeq -> 1394
    //   1379: aload #18
    //   1381: checkcast net/minecraft/world/entity/LivingEntity
    //   1384: astore #19
    //   1386: aload #19
    //   1388: dload #4
    //   1390: d2f
    //   1391: invokevirtual m_21153_ : (F)V
    //   1394: aload #18
    //   1396: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1399: ldc_w 'flame'
    //   1402: iconst_1
    //   1403: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1406: aload #18
    //   1408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1411: ldc 'cnt6'
    //   1413: aload_1
    //   1414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1417: ldc 'cnt6'
    //   1419: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1422: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1425: aload #18
    //   1427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1430: ldc_w 'x_power'
    //   1433: aload_1
    //   1434: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1437: getfield f_82479_ : D
    //   1440: ldc2_w 4.0
    //   1443: dmul
    //   1444: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1447: aload #18
    //   1449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1452: ldc_w 'y_power'
    //   1455: aload_1
    //   1456: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1459: getfield f_82480_ : D
    //   1462: ldc2_w 4.0
    //   1465: dmul
    //   1466: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1469: aload #18
    //   1471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1474: ldc_w 'z_power'
    //   1477: aload_1
    //   1478: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1481: getfield f_82481_ : D
    //   1484: ldc2_w 4.0
    //   1487: dmul
    //   1488: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1491: aload #17
    //   1493: aload #18
    //   1495: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1498: pop
    //   1499: aload_0
    //   1500: instanceof net/minecraft/world/level/Level
    //   1503: ifeq -> 1606
    //   1506: aload_0
    //   1507: checkcast net/minecraft/world/level/Level
    //   1510: astore #17
    //   1512: aload #17
    //   1514: invokevirtual m_5776_ : ()Z
    //   1517: ifne -> 1566
    //   1520: aload #17
    //   1522: aconst_null
    //   1523: dload #6
    //   1525: dload #10
    //   1527: dload #12
    //   1529: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1532: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1535: new net/minecraft/resources/ResourceLocation
    //   1538: dup
    //   1539: ldc_w 'entity.wither.shoot'
    //   1542: invokespecial <init> : (Ljava/lang/String;)V
    //   1545: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1550: checkcast net/minecraft/sounds/SoundEvent
    //   1553: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1556: ldc_w 0.8
    //   1559: fconst_1
    //   1560: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1563: goto -> 1606
    //   1566: aload #17
    //   1568: dload #6
    //   1570: dload #10
    //   1572: dload #12
    //   1574: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1577: new net/minecraft/resources/ResourceLocation
    //   1580: dup
    //   1581: ldc_w 'entity.wither.shoot'
    //   1584: invokespecial <init> : (Ljava/lang/String;)V
    //   1587: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1592: checkcast net/minecraft/sounds/SoundEvent
    //   1595: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1598: ldc_w 0.8
    //   1601: fconst_1
    //   1602: iconst_0
    //   1603: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1606: aload_0
    //   1607: instanceof net/minecraft/server/level/ServerLevel
    //   1610: ifeq -> 1646
    //   1613: aload_0
    //   1614: checkcast net/minecraft/server/level/ServerLevel
    //   1617: astore #17
    //   1619: aload #17
    //   1621: getstatic net/minecraft/core/particles/ParticleTypes.f_123744_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1624: dload #6
    //   1626: dload #10
    //   1628: dload #12
    //   1630: bipush #25
    //   1632: ldc2_w 0.1
    //   1635: ldc2_w 0.1
    //   1638: ldc2_w 0.1
    //   1641: dconst_1
    //   1642: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1645: pop
    //   1646: aload_1
    //   1647: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1650: ldc 'cnt1'
    //   1652: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1655: ldc2_w 10.0
    //   1658: dcmpl
    //   1659: ifle -> 1672
    //   1662: aload_1
    //   1663: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1666: ldc 'skill'
    //   1668: dconst_0
    //   1669: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1672: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #29	-> 0
    //   #30	-> 4
    //   #31	-> 5
    //   #32	-> 7
    //   #33	-> 10
    //   #34	-> 13
    //   #35	-> 16
    //   #36	-> 19
    //   #37	-> 22
    //   #38	-> 25
    //   #39	-> 28
    //   #40	-> 48
    //   #41	-> 68
    //   #42	-> 92
    //   #43	-> 100
    //   #45	-> 130
    //   #46	-> 143
    //   #47	-> 152
    //   #48	-> 178
    //   #49	-> 212
    //   #50	-> 238
    //   #51	-> 252
    //   #52	-> 276
    //   #53	-> 296
    //   #54	-> 320
    //   #55	-> 355
    //   #56	-> 363
    //   #57	-> 387
    //   #58	-> 409
    //   #59	-> 419
    //   #60	-> 431
    //   #61	-> 489
    //   #64	-> 499
    //   #65	-> 515
    //   #68	-> 525
    //   #69	-> 537
    //   #70	-> 570
    //   #71	-> 590
    //   #72	-> 595
    //   #73	-> 605
    //   #74	-> 629
    //   #75	-> 664
    //   #76	-> 680
    //   #77	-> 693
    //   #79	-> 729
    //   #80	-> 742
    //   #82	-> 773
    //   #83	-> 786
    //   #84	-> 817
    //   #85	-> 833
    //   #86	-> 855
    //   #87	-> 871
    //   #88	-> 883
    //   #89	-> 904
    //   #90	-> 921
    //   #91	-> 934
    //   #96	-> 963
    //   #97	-> 979
    //   #98	-> 992
    //   #99	-> 1001
    //   #100	-> 1049
    //   #101	-> 1062
    //   #102	-> 1094
    //   #103	-> 1099
    //   #104	-> 1119
    //   #106	-> 1125
    //   #107	-> 1129
    //   #108	-> 1148
    //   #109	-> 1199
    //   #108	-> 1228
    //   #113	-> 1232
    //   #114	-> 1236
    //   #115	-> 1245
    //   #116	-> 1254
    //   #117	-> 1264
    //   #118	-> 1274
    //   #119	-> 1284
    //   #120	-> 1294
    //   #121	-> 1309
    //   #122	-> 1319
    //   #125	-> 1329
    //   #126	-> 1358
    //   #127	-> 1371
    //   #128	-> 1386
    //   #129	-> 1394
    //   #130	-> 1406
    //   #131	-> 1425
    //   #132	-> 1447
    //   #133	-> 1469
    //   #134	-> 1491
    //   #137	-> 1499
    //   #138	-> 1512
    //   #139	-> 1520
    //   #141	-> 1566
    //   #144	-> 1606
    //   #145	-> 1619
    //   #147	-> 1646
    //   #148	-> 1662
    //   #150	-> 1672
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   81	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   265	31	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   309	46	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   376	33	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   550	40	17	_livingEntity34	Lnet/minecraft/world/entity/LivingEntity;
    //   618	46	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   693	33	17	_level	Lnet/minecraft/server/level/ServerLevel;
    //   742	31	17	_level	Lnet/minecraft/server/level/ServerLevel;
    //   786	31	17	_level	Lnet/minecraft/server/level/ServerLevel;
    //   896	25	17	_level	Lnet/minecraft/world/level/Level;
    //   934	29	17	_level	Lnet/minecraft/server/level/ServerLevel;
    //   992	9	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1016	25	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1129	103	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   1309	20	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1236	93	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   1344	27	19	_livingEntity63	Lnet/minecraft/world/entity/LivingEntity;
    //   1386	8	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1094	405	18	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1062	437	17	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1512	94	17	_level	Lnet/minecraft/world/level/Level;
    //   1619	27	17	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	1673	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1673	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1666	2	picth	D
    //   10	1663	4	HP	D
    //   13	1660	6	x_pos	D
    //   16	1657	8	pitch	D
    //   19	1654	10	y_pos	D
    //   22	1651	12	z_pos	D
    //   25	1648	14	yaw	D
    //   28	1645	16	target	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\JogoFlame3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */