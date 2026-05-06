package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueFistMeteorProcedure {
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
    //   30: dconst_1
    //   31: aload_1
    //   32: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   35: ldc 'cnt6'
    //   37: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   40: ldc2_w 0.2
    //   43: dmul
    //   44: dadd
    //   45: dstore #17
    //   47: aload_1
    //   48: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   51: ldc 'cnt2'
    //   53: aload_1
    //   54: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   57: ldc 'cnt2'
    //   59: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   62: dconst_1
    //   63: dadd
    //   64: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   67: aload_1
    //   68: fconst_0
    //   69: putfield f_19789_ : F
    //   72: aload_1
    //   73: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   76: ldc 'cnt1'
    //   78: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   81: dconst_0
    //   82: dcmpl
    //   83: ifne -> 762
    //   86: aload_1
    //   87: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   90: ldc 'cnt2'
    //   92: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   95: dconst_1
    //   96: dcmpg
    //   97: ifgt -> 650
    //   100: aload_1
    //   101: instanceof net/minecraft/world/entity/LivingEntity
    //   104: ifeq -> 144
    //   107: aload_1
    //   108: checkcast net/minecraft/world/entity/LivingEntity
    //   111: astore #19
    //   113: aload #19
    //   115: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   118: invokevirtual m_5776_ : ()Z
    //   121: ifne -> 144
    //   124: aload #19
    //   126: new net/minecraft/world/effect/MobEffectInstance
    //   129: dup
    //   130: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   133: iconst_5
    //   134: iconst_4
    //   135: iconst_0
    //   136: iconst_0
    //   137: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   140: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   143: pop
    //   144: aload_1
    //   145: instanceof net/minecraft/world/entity/LivingEntity
    //   148: ifeq -> 203
    //   151: aload_1
    //   152: checkcast net/minecraft/world/entity/LivingEntity
    //   155: astore #19
    //   157: aload #19
    //   159: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   162: invokevirtual m_5776_ : ()Z
    //   165: ifne -> 203
    //   168: aload #19
    //   170: new net/minecraft/world/effect/MobEffectInstance
    //   173: dup
    //   174: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   177: invokevirtual get : ()Ljava/lang/Object;
    //   180: checkcast net/minecraft/world/effect/MobEffect
    //   183: aload_1
    //   184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   187: ldc 'COOLDOWN_TICKS'
    //   189: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   192: d2i
    //   193: iconst_0
    //   194: iconst_0
    //   195: iconst_0
    //   196: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   199: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   202: pop
    //   203: aload_1
    //   204: instanceof net/minecraft/world/entity/Mob
    //   207: ifeq -> 224
    //   210: aload_1
    //   211: checkcast net/minecraft/world/entity/Mob
    //   214: astore #19
    //   216: aload #19
    //   218: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   221: goto -> 225
    //   224: aconst_null
    //   225: instanceof net/minecraft/world/entity/LivingEntity
    //   228: ifeq -> 426
    //   231: aload_1
    //   232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   235: ldc 'PRESS_Z'
    //   237: iconst_0
    //   238: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   241: aload_1
    //   242: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   245: ldc2_w 8.0
    //   248: dcmpl
    //   249: ifle -> 400
    //   252: aload_1
    //   253: instanceof net/minecraft/world/entity/Mob
    //   256: ifeq -> 273
    //   259: aload_1
    //   260: checkcast net/minecraft/world/entity/Mob
    //   263: astore #20
    //   265: aload #20
    //   267: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   270: goto -> 274
    //   273: aconst_null
    //   274: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   277: ldc 'skill'
    //   279: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   282: dconst_0
    //   283: dcmpl
    //   284: ifeq -> 390
    //   287: aload_1
    //   288: instanceof net/minecraft/world/entity/Mob
    //   291: ifeq -> 308
    //   294: aload_1
    //   295: checkcast net/minecraft/world/entity/Mob
    //   298: astore #21
    //   300: aload #21
    //   302: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   305: goto -> 309
    //   308: aconst_null
    //   309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   312: ldc 'skill'
    //   314: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   317: dconst_0
    //   318: dcmpl
    //   319: ifeq -> 355
    //   322: aload_1
    //   323: instanceof net/minecraft/world/entity/Mob
    //   326: ifeq -> 343
    //   329: aload_1
    //   330: checkcast net/minecraft/world/entity/Mob
    //   333: astore #22
    //   335: aload #22
    //   337: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   340: goto -> 344
    //   343: aconst_null
    //   344: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   347: ldc 'attack'
    //   349: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   352: ifne -> 390
    //   355: aload_1
    //   356: instanceof net/minecraft/world/entity/Mob
    //   359: ifeq -> 376
    //   362: aload_1
    //   363: checkcast net/minecraft/world/entity/Mob
    //   366: astore #23
    //   368: aload #23
    //   370: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   373: goto -> 377
    //   376: aconst_null
    //   377: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   380: ldc 'Damage'
    //   382: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   385: dconst_0
    //   386: dcmpl
    //   387: ifne -> 400
    //   390: aload_1
    //   391: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   394: ldc 'PRESS_Z'
    //   396: iconst_1
    //   397: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   400: aload_1
    //   401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   404: ldc 'cnt6'
    //   406: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   409: ldc2_w 5.0
    //   412: dcmpl
    //   413: iflt -> 426
    //   416: aload_1
    //   417: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   420: ldc 'PRESS_Z'
    //   422: iconst_0
    //   423: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   426: aload_1
    //   427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   430: ldc 'PRESS_Z'
    //   432: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   435: ifeq -> 617
    //   438: aload_1
    //   439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   442: ldc 'cnt2'
    //   444: aload_1
    //   445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   448: ldc 'cnt2'
    //   450: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   453: dconst_0
    //   454: invokestatic min : (DD)D
    //   457: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   460: aload_1
    //   461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   464: ldc 'cnt6'
    //   466: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   469: ldc2_w 5.0
    //   472: dcmpg
    //   473: ifge -> 617
    //   476: aload_1
    //   477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   480: ldc 'cnt6'
    //   482: aload_1
    //   483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   486: ldc 'cnt6'
    //   488: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   491: ldc2_w 0.1
    //   494: dadd
    //   495: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   498: aload_1
    //   499: instanceof net/minecraft/world/entity/player/Player
    //   502: ifeq -> 552
    //   505: aload_1
    //   506: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   509: aconst_null
    //   510: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   513: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   516: dup
    //   517: invokespecial <init> : ()V
    //   520: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   523: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   526: getfield PlayerCursePowerChange : D
    //   529: dconst_1
    //   530: dsub
    //   531: dstore #19
    //   533: aload_1
    //   534: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   537: aconst_null
    //   538: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   541: dload #19
    //   543: aload_1
    //   544: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   549: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   552: aload_1
    //   553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   556: ldc 'cnt6'
    //   558: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   561: ldc2_w 5.0
    //   564: dcmpl
    //   565: iflt -> 617
    //   568: aload_1
    //   569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   572: ldc 'cnt6'
    //   574: ldc2_w 5.0
    //   577: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   580: aload_0
    //   581: instanceof net/minecraft/world/level/Level
    //   584: ifeq -> 617
    //   587: aload_0
    //   588: checkcast net/minecraft/world/level/Level
    //   591: astore #19
    //   593: aload #19
    //   595: invokevirtual m_5776_ : ()Z
    //   598: ifne -> 617
    //   601: aload #19
    //   603: aconst_null
    //   604: dload_3
    //   605: dload #5
    //   607: dload #7
    //   609: fconst_0
    //   610: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   613: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   616: pop
    //   617: aload_1
    //   618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   621: ldc 'cnt6'
    //   623: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   626: ldc2_w 5.0
    //   629: dcmpl
    //   630: iflt -> 644
    //   633: aload_0
    //   634: aload_1
    //   635: ldc2_w 10.0
    //   638: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   641: goto -> 650
    //   644: aload_0
    //   645: aload_1
    //   646: dconst_0
    //   647: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   650: aload_1
    //   651: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   654: ldc 'cnt2'
    //   656: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   659: dconst_1
    //   660: dcmpl
    //   661: iflt -> 1791
    //   664: aload_1
    //   665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   668: ldc 'cnt3'
    //   670: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   673: dconst_0
    //   674: dcmpl
    //   675: ifne -> 719
    //   678: aload_1
    //   679: new net/minecraft/world/phys/Vec3
    //   682: dup
    //   683: aload_1
    //   684: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   687: invokevirtual m_7096_ : ()D
    //   690: ldc2_w 2.5
    //   693: aload_1
    //   694: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   697: invokevirtual m_7094_ : ()D
    //   700: invokespecial <init> : (DDD)V
    //   703: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   706: aload_1
    //   707: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   710: ldc 'cnt3'
    //   712: dconst_1
    //   713: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   716: goto -> 1791
    //   719: aload_1
    //   720: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   723: invokevirtual m_7098_ : ()D
    //   726: ldc2_w 0.1
    //   729: dcmpg
    //   730: iflt -> 749
    //   733: aload_1
    //   734: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   737: ldc 'cnt2'
    //   739: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   742: ldc2_w 30.0
    //   745: dcmpl
    //   746: ifle -> 1791
    //   749: aload_1
    //   750: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   753: ldc 'cnt1'
    //   755: dconst_1
    //   756: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   759: goto -> 1791
    //   762: aload_1
    //   763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   766: ldc 'cnt1'
    //   768: aload_1
    //   769: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   772: ldc 'cnt1'
    //   774: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   777: dconst_1
    //   778: dadd
    //   779: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   782: aload_1
    //   783: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   786: ldc 'cnt1'
    //   788: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   791: ldc2_w 20.0
    //   794: dcmpg
    //   795: ifge -> 1748
    //   798: aload_1
    //   799: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   802: ldc 'cnt1'
    //   804: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   807: ldc2_w 5.0
    //   810: dcmpl
    //   811: ifne -> 1703
    //   814: aload_1
    //   815: instanceof net/minecraft/world/entity/LivingEntity
    //   818: ifeq -> 836
    //   821: aload_1
    //   822: checkcast net/minecraft/world/entity/LivingEntity
    //   825: astore #19
    //   827: aload #19
    //   829: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   832: iconst_1
    //   833: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   836: aload_1
    //   837: instanceof net/minecraft/world/entity/LivingEntity
    //   840: ifeq -> 889
    //   843: aload_1
    //   844: checkcast net/minecraft/world/entity/LivingEntity
    //   847: astore #19
    //   849: aload #19
    //   851: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   854: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   857: invokevirtual get : ()Ljava/lang/Object;
    //   860: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   863: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   866: ifeq -> 889
    //   869: aload #19
    //   871: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   874: invokevirtual get : ()Ljava/lang/Object;
    //   877: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   880: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   883: ldc2_w 4.0
    //   886: invokevirtual m_22100_ : (D)V
    //   889: aload_1
    //   890: instanceof net/minecraft/world/entity/LivingEntity
    //   893: ifeq -> 940
    //   896: aload_1
    //   897: checkcast net/minecraft/world/entity/LivingEntity
    //   900: astore #19
    //   902: aload #19
    //   904: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   907: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   910: invokevirtual get : ()Ljava/lang/Object;
    //   913: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   916: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   919: ifeq -> 940
    //   922: aload #19
    //   924: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   927: invokevirtual get : ()Ljava/lang/Object;
    //   930: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   933: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   936: dconst_0
    //   937: invokevirtual m_22100_ : (D)V
    //   940: aload_0
    //   941: aload_1
    //   942: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   945: aload_1
    //   946: instanceof net/minecraft/world/entity/Mob
    //   949: ifeq -> 966
    //   952: aload_1
    //   953: checkcast net/minecraft/world/entity/Mob
    //   956: astore #19
    //   958: aload #19
    //   960: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   963: goto -> 967
    //   966: aconst_null
    //   967: instanceof net/minecraft/world/entity/LivingEntity
    //   970: ifeq -> 1093
    //   973: aload_1
    //   974: instanceof net/minecraft/world/entity/Mob
    //   977: ifeq -> 994
    //   980: aload_1
    //   981: checkcast net/minecraft/world/entity/Mob
    //   984: astore #20
    //   986: aload #20
    //   988: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   991: goto -> 995
    //   994: aconst_null
    //   995: invokevirtual m_20185_ : ()D
    //   998: dstore_3
    //   999: aload_1
    //   1000: instanceof net/minecraft/world/entity/Mob
    //   1003: ifeq -> 1020
    //   1006: aload_1
    //   1007: checkcast net/minecraft/world/entity/Mob
    //   1010: astore #21
    //   1012: aload #21
    //   1014: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1017: goto -> 1021
    //   1020: aconst_null
    //   1021: invokevirtual m_20186_ : ()D
    //   1024: aload_1
    //   1025: instanceof net/minecraft/world/entity/Mob
    //   1028: ifeq -> 1045
    //   1031: aload_1
    //   1032: checkcast net/minecraft/world/entity/Mob
    //   1035: astore #20
    //   1037: aload #20
    //   1039: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1042: goto -> 1046
    //   1045: aconst_null
    //   1046: invokevirtual m_20206_ : ()F
    //   1049: f2d
    //   1050: ldc2_w 0.5
    //   1053: dmul
    //   1054: dadd
    //   1055: dstore #5
    //   1057: aload_1
    //   1058: instanceof net/minecraft/world/entity/Mob
    //   1061: ifeq -> 1078
    //   1064: aload_1
    //   1065: checkcast net/minecraft/world/entity/Mob
    //   1068: astore #20
    //   1070: aload #20
    //   1072: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1075: goto -> 1079
    //   1078: aconst_null
    //   1079: invokevirtual m_20189_ : ()D
    //   1082: dstore #7
    //   1084: dload_3
    //   1085: dload #5
    //   1087: dload #7
    //   1089: aload_1
    //   1090: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1093: sipush #200
    //   1096: aload_1
    //   1097: instanceof net/minecraft/world/entity/LivingEntity
    //   1100: ifeq -> 1134
    //   1103: aload_1
    //   1104: checkcast net/minecraft/world/entity/LivingEntity
    //   1107: astore #19
    //   1109: aload #19
    //   1111: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1114: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1117: ifeq -> 1134
    //   1120: aload #19
    //   1122: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1125: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1128: invokevirtual m_19564_ : ()I
    //   1131: goto -> 1135
    //   1134: iconst_0
    //   1135: bipush #20
    //   1137: imul
    //   1138: iadd
    //   1139: i2d
    //   1140: dstore #9
    //   1142: aload_1
    //   1143: invokevirtual m_146908_ : ()F
    //   1146: ldc_w 90.0
    //   1149: fadd
    //   1150: f2d
    //   1151: invokestatic toRadians : (D)D
    //   1154: dstore #15
    //   1156: aload_1
    //   1157: invokevirtual m_146909_ : ()F
    //   1160: f2d
    //   1161: invokestatic toRadians : (D)D
    //   1164: dstore #13
    //   1166: ldc_w 7.0
    //   1169: aload_1
    //   1170: invokevirtual m_20205_ : ()F
    //   1173: fadd
    //   1174: f2d
    //   1175: dstore #11
    //   1177: aload_1
    //   1178: invokevirtual m_20185_ : ()D
    //   1181: dload #15
    //   1183: invokestatic cos : (D)D
    //   1186: dload #13
    //   1188: invokestatic cos : (D)D
    //   1191: dmul
    //   1192: dload #11
    //   1194: dmul
    //   1195: dadd
    //   1196: dstore_3
    //   1197: aload_1
    //   1198: invokevirtual m_20186_ : ()D
    //   1201: aload_1
    //   1202: invokevirtual m_20206_ : ()F
    //   1205: f2d
    //   1206: ldc2_w 0.75
    //   1209: dmul
    //   1210: dadd
    //   1211: dload #13
    //   1213: invokestatic sin : (D)D
    //   1216: ldc2_w -1.0
    //   1219: dmul
    //   1220: dload #11
    //   1222: dmul
    //   1223: dadd
    //   1224: dstore #5
    //   1226: aload_1
    //   1227: invokevirtual m_20189_ : ()D
    //   1230: dload #15
    //   1232: invokestatic sin : (D)D
    //   1235: dload #13
    //   1237: invokestatic cos : (D)D
    //   1240: dmul
    //   1241: dload #11
    //   1243: dmul
    //   1244: dadd
    //   1245: dstore #7
    //   1247: aload_0
    //   1248: instanceof net/minecraft/server/level/ServerLevel
    //   1251: ifeq -> 1703
    //   1254: aload_0
    //   1255: checkcast net/minecraft/server/level/ServerLevel
    //   1258: astore #19
    //   1260: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.FIST : Lnet/minecraftforge/registries/RegistryObject;
    //   1263: invokevirtual get : ()Ljava/lang/Object;
    //   1266: checkcast net/minecraft/world/entity/EntityType
    //   1269: aload #19
    //   1271: aconst_null
    //   1272: aconst_null
    //   1273: dload_3
    //   1274: dload #5
    //   1276: dload #7
    //   1278: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1281: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1284: iconst_0
    //   1285: iconst_0
    //   1286: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1289: astore #20
    //   1291: aload #20
    //   1293: ifnull -> 1703
    //   1296: aload #20
    //   1298: aload_0
    //   1299: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1304: invokeinterface m_188501_ : ()F
    //   1309: ldc_w 360.0
    //   1312: fmul
    //   1313: invokevirtual m_146922_ : (F)V
    //   1316: aload_1
    //   1317: aload #20
    //   1319: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1322: aload #20
    //   1324: astore #21
    //   1326: aload #21
    //   1328: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1331: invokevirtual m_5776_ : ()Z
    //   1334: ifne -> 1429
    //   1337: aload #21
    //   1339: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1342: ifnull -> 1429
    //   1345: aload #21
    //   1347: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1350: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1353: new net/minecraft/commands/CommandSourceStack
    //   1356: dup
    //   1357: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1360: aload #21
    //   1362: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1365: aload #21
    //   1367: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1370: aload #21
    //   1372: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1375: instanceof net/minecraft/server/level/ServerLevel
    //   1378: ifeq -> 1392
    //   1381: aload #21
    //   1383: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1386: checkcast net/minecraft/server/level/ServerLevel
    //   1389: goto -> 1393
    //   1392: aconst_null
    //   1393: iconst_4
    //   1394: aload #21
    //   1396: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1399: invokeinterface getString : ()Ljava/lang/String;
    //   1404: aload #21
    //   1406: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1409: aload #21
    //   1411: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1414: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1417: aload #21
    //   1419: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1422: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1425: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1428: pop
    //   1429: aload #20
    //   1431: astore #21
    //   1433: aload #21
    //   1435: aload_1
    //   1436: invokevirtual m_146908_ : ()F
    //   1439: invokevirtual m_146922_ : (F)V
    //   1442: aload #21
    //   1444: aload_1
    //   1445: invokevirtual m_146909_ : ()F
    //   1448: invokevirtual m_146926_ : (F)V
    //   1451: aload #21
    //   1453: aload #21
    //   1455: invokevirtual m_146908_ : ()F
    //   1458: invokevirtual m_5618_ : (F)V
    //   1461: aload #21
    //   1463: aload #21
    //   1465: invokevirtual m_146908_ : ()F
    //   1468: invokevirtual m_5616_ : (F)V
    //   1471: aload #21
    //   1473: aload #21
    //   1475: invokevirtual m_146908_ : ()F
    //   1478: putfield f_19859_ : F
    //   1481: aload #21
    //   1483: aload #21
    //   1485: invokevirtual m_146909_ : ()F
    //   1488: putfield f_19860_ : F
    //   1491: aload #21
    //   1493: instanceof net/minecraft/world/entity/LivingEntity
    //   1496: ifeq -> 1526
    //   1499: aload #21
    //   1501: checkcast net/minecraft/world/entity/LivingEntity
    //   1504: astore #22
    //   1506: aload #22
    //   1508: aload #22
    //   1510: invokevirtual m_146908_ : ()F
    //   1513: putfield f_20884_ : F
    //   1516: aload #22
    //   1518: aload #22
    //   1520: invokevirtual m_146908_ : ()F
    //   1523: putfield f_20886_ : F
    //   1526: aload #20
    //   1528: instanceof net/minecraft/world/entity/LivingEntity
    //   1531: ifeq -> 1568
    //   1534: aload #20
    //   1536: checkcast net/minecraft/world/entity/LivingEntity
    //   1539: astore #21
    //   1541: aload #21
    //   1543: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1546: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1549: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1552: ifeq -> 1568
    //   1555: aload #21
    //   1557: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1560: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1563: dload #9
    //   1565: invokevirtual m_22100_ : (D)V
    //   1568: aload #20
    //   1570: instanceof net/minecraft/world/entity/LivingEntity
    //   1573: ifeq -> 1591
    //   1576: aload #20
    //   1578: checkcast net/minecraft/world/entity/LivingEntity
    //   1581: astore #21
    //   1583: aload #21
    //   1585: dload #9
    //   1587: d2f
    //   1588: invokevirtual m_21153_ : (F)V
    //   1591: aload #20
    //   1593: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1596: ldc 'cnt6'
    //   1598: ldc2_w 20.0
    //   1601: aload_1
    //   1602: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1605: ldc 'cnt6'
    //   1607: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1610: dadd
    //   1611: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1614: aload #20
    //   1616: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1619: ldc_w 'speed'
    //   1622: dconst_0
    //   1623: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1626: aload #20
    //   1628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1631: ldc 'cnt1'
    //   1633: dconst_0
    //   1634: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1637: aload #20
    //   1639: instanceof net/minecraft/world/entity/LivingEntity
    //   1642: ifeq -> 1695
    //   1645: aload #20
    //   1647: checkcast net/minecraft/world/entity/LivingEntity
    //   1650: astore #21
    //   1652: aload #21
    //   1654: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1657: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1660: invokevirtual get : ()Ljava/lang/Object;
    //   1663: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1666: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1669: ifeq -> 1695
    //   1672: aload #21
    //   1674: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1677: invokevirtual get : ()Ljava/lang/Object;
    //   1680: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1683: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1686: ldc2_w 5.0
    //   1689: dload #17
    //   1691: dmul
    //   1692: invokevirtual m_22100_ : (D)V
    //   1695: aload #19
    //   1697: aload #20
    //   1699: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1702: pop
    //   1703: aload_1
    //   1704: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1707: ldc 'cnt1'
    //   1709: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1712: ldc2_w 25.0
    //   1715: dcmpg
    //   1716: ifge -> 1791
    //   1719: aload_1
    //   1720: new net/minecraft/world/phys/Vec3
    //   1723: dup
    //   1724: aload_1
    //   1725: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1728: invokevirtual m_7096_ : ()D
    //   1731: dconst_0
    //   1732: aload_1
    //   1733: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1736: invokevirtual m_7094_ : ()D
    //   1739: invokespecial <init> : (DDD)V
    //   1742: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1745: goto -> 1791
    //   1748: aload_1
    //   1749: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1752: ldc 'cnt1'
    //   1754: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1757: ldc2_w 60.0
    //   1760: dcmpl
    //   1761: ifle -> 1774
    //   1764: aload_1
    //   1765: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1768: ldc 'skill'
    //   1770: dconst_0
    //   1771: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1774: aload_1
    //   1775: invokevirtual m_20096_ : ()Z
    //   1778: ifeq -> 1791
    //   1781: aload_1
    //   1782: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1785: ldc 'skill'
    //   1787: dconst_0
    //   1788: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1791: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #27	-> 0
    //   #28	-> 4
    //   #29	-> 5
    //   #30	-> 7
    //   #31	-> 9
    //   #32	-> 12
    //   #33	-> 15
    //   #34	-> 18
    //   #35	-> 21
    //   #36	-> 24
    //   #37	-> 27
    //   #38	-> 30
    //   #39	-> 47
    //   #40	-> 67
    //   #41	-> 72
    //   #42	-> 86
    //   #43	-> 100
    //   #44	-> 124
    //   #45	-> 144
    //   #46	-> 168
    //   #47	-> 203
    //   #48	-> 231
    //   #49	-> 241
    //   #50	-> 252
    //   #51	-> 287
    //   #52	-> 322
    //   #53	-> 355
    //   #54	-> 390
    //   #57	-> 400
    //   #58	-> 416
    //   #61	-> 426
    //   #62	-> 438
    //   #63	-> 460
    //   #64	-> 476
    //   #65	-> 498
    //   #67	-> 505
    //   #68	-> 533
    //   #74	-> 552
    //   #75	-> 568
    //   #76	-> 580
    //   #77	-> 601
    //   #81	-> 617
    //   #82	-> 633
    //   #84	-> 644
    //   #87	-> 650
    //   #88	-> 664
    //   #89	-> 678
    //   #90	-> 706
    //   #92	-> 719
    //   #93	-> 749
    //   #98	-> 762
    //   #99	-> 782
    //   #100	-> 798
    //   #101	-> 814
    //   #102	-> 827
    //   #103	-> 836
    //   #104	-> 869
    //   #105	-> 889
    //   #106	-> 922
    //   #107	-> 940
    //   #108	-> 945
    //   #109	-> 973
    //   #110	-> 999
    //   #111	-> 1057
    //   #112	-> 1084
    //   #114	-> 1093
    //   #115	-> 1142
    //   #116	-> 1156
    //   #117	-> 1166
    //   #118	-> 1177
    //   #119	-> 1197
    //   #120	-> 1226
    //   #121	-> 1247
    //   #122	-> 1260
    //   #123	-> 1291
    //   #124	-> 1296
    //   #125	-> 1316
    //   #127	-> 1322
    //   #128	-> 1326
    //   #129	-> 1345
    //   #130	-> 1396
    //   #129	-> 1425
    //   #134	-> 1429
    //   #135	-> 1433
    //   #136	-> 1442
    //   #137	-> 1451
    //   #138	-> 1461
    //   #139	-> 1471
    //   #140	-> 1481
    //   #141	-> 1491
    //   #142	-> 1506
    //   #143	-> 1516
    //   #146	-> 1526
    //   #147	-> 1555
    //   #148	-> 1568
    //   #149	-> 1583
    //   #150	-> 1591
    //   #151	-> 1614
    //   #152	-> 1626
    //   #153	-> 1637
    //   #154	-> 1672
    //   #155	-> 1695
    //   #159	-> 1703
    //   #160	-> 1719
    //   #163	-> 1748
    //   #164	-> 1764
    //   #166	-> 1774
    //   #167	-> 1781
    //   #171	-> 1791
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   113	31	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   157	46	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   216	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   265	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   300	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   335	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   368	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   533	19	19	_setval	D
    //   593	24	19	_level	Lnet/minecraft/world/level/Level;
    //   827	9	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   849	40	19	_livingEntity48	Lnet/minecraft/world/entity/LivingEntity;
    //   902	38	19	_livingEntity49	Lnet/minecraft/world/entity/LivingEntity;
    //   958	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   986	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1012	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1037	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1070	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1109	25	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1326	103	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   1506	20	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1433	93	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   1541	27	21	_livingEntity76	Lnet/minecraft/world/entity/LivingEntity;
    //   1583	8	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1652	43	21	_livingEntity87	Lnet/minecraft/world/entity/LivingEntity;
    //   1291	412	20	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1260	443	19	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	1792	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1792	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1785	2	logic_a	Z
    //   9	1783	3	x_pos	D
    //   12	1780	5	y_pos	D
    //   15	1777	7	z_pos	D
    //   18	1774	9	HP	D
    //   21	1771	11	distance	D
    //   24	1768	13	pitch	D
    //   27	1765	15	yaw	D
    //   30	1762	17	CNT6	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueFistMeteorProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */