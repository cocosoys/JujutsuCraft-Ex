package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AINueProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: aload #7
    //   20: invokevirtual m_6084_ : ()Z
    //   23: ifeq -> 1124
    //   26: aload_0
    //   27: dload_1
    //   28: dload_3
    //   29: dload #5
    //   31: aload #7
    //   33: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   36: aload_0
    //   37: aload #7
    //   39: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   42: aload #7
    //   44: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   47: ldc 'Giant'
    //   49: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   52: ifeq -> 60
    //   55: bipush #9
    //   57: goto -> 61
    //   60: iconst_5
    //   61: i2d
    //   62: aload #7
    //   64: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   67: ldc 'Strength'
    //   69: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   72: ldc2_w 0.5
    //   75: dmul
    //   76: dadd
    //   77: invokestatic round : (D)J
    //   80: l2d
    //   81: dstore #14
    //   83: dload #14
    //   85: aload #7
    //   87: instanceof net/minecraft/world/entity/LivingEntity
    //   90: ifeq -> 128
    //   93: aload #7
    //   95: checkcast net/minecraft/world/entity/LivingEntity
    //   98: astore #16
    //   100: aload #16
    //   102: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   105: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   108: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   111: ifeq -> 128
    //   114: aload #16
    //   116: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   119: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   122: invokevirtual m_22115_ : ()D
    //   125: goto -> 129
    //   128: dconst_0
    //   129: ldc2_w 3.0
    //   132: dmul
    //   133: dadd
    //   134: ldc2_w 4.0
    //   137: ddiv
    //   138: ldc2_w 3.0
    //   141: invokestatic min : (DD)D
    //   144: invokestatic floor : (D)D
    //   147: invokestatic round : (D)J
    //   150: l2d
    //   151: dstore #8
    //   153: aload #7
    //   155: instanceof net/minecraft/world/entity/LivingEntity
    //   158: ifeq -> 179
    //   161: aload #7
    //   163: checkcast net/minecraft/world/entity/LivingEntity
    //   166: astore #16
    //   168: aload #16
    //   170: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   173: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   176: ifne -> 228
    //   179: aload #7
    //   181: instanceof net/minecraft/world/entity/LivingEntity
    //   184: ifeq -> 228
    //   187: aload #7
    //   189: checkcast net/minecraft/world/entity/LivingEntity
    //   192: astore #17
    //   194: aload #17
    //   196: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   199: invokevirtual m_5776_ : ()Z
    //   202: ifne -> 228
    //   205: aload #17
    //   207: new net/minecraft/world/effect/MobEffectInstance
    //   210: dup
    //   211: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   214: ldc 2147483647
    //   216: dload #14
    //   218: d2i
    //   219: iconst_0
    //   220: iconst_0
    //   221: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   224: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   227: pop
    //   228: aload #7
    //   230: instanceof net/minecraft/world/entity/LivingEntity
    //   233: ifeq -> 268
    //   236: aload #7
    //   238: checkcast net/minecraft/world/entity/LivingEntity
    //   241: astore #16
    //   243: aload #16
    //   245: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   248: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   251: ifeq -> 268
    //   254: aload #16
    //   256: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   259: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   262: invokevirtual m_19564_ : ()I
    //   265: goto -> 269
    //   268: iconst_0
    //   269: i2d
    //   270: dload #8
    //   272: dcmpg
    //   273: ifge -> 325
    //   276: aload #7
    //   278: instanceof net/minecraft/world/entity/LivingEntity
    //   281: ifeq -> 325
    //   284: aload #7
    //   286: checkcast net/minecraft/world/entity/LivingEntity
    //   289: astore #17
    //   291: aload #17
    //   293: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   296: invokevirtual m_5776_ : ()Z
    //   299: ifne -> 325
    //   302: aload #17
    //   304: new net/minecraft/world/effect/MobEffectInstance
    //   307: dup
    //   308: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   311: ldc 2147483647
    //   313: dload #8
    //   315: d2i
    //   316: iconst_0
    //   317: iconst_0
    //   318: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   321: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   324: pop
    //   325: aload #7
    //   327: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   330: ldc 'skill'
    //   332: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   335: dconst_1
    //   336: dcmpl
    //   337: ifne -> 353
    //   340: aload_0
    //   341: dload_1
    //   342: dload_3
    //   343: dload #5
    //   345: aload #7
    //   347: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   350: goto -> 1124
    //   353: aload #7
    //   355: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   358: ldc 'skill'
    //   360: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   363: ldc2_w 2.0
    //   366: dcmpl
    //   367: ifne -> 379
    //   370: aload_0
    //   371: aload #7
    //   373: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   376: goto -> 1124
    //   379: aload #7
    //   381: instanceof net/minecraft/world/entity/Mob
    //   384: ifeq -> 402
    //   387: aload #7
    //   389: checkcast net/minecraft/world/entity/Mob
    //   392: astore #16
    //   394: aload #16
    //   396: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   399: goto -> 403
    //   402: aconst_null
    //   403: instanceof net/minecraft/world/entity/LivingEntity
    //   406: ifeq -> 723
    //   409: aload #7
    //   411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   414: ldc 'cnt_target'
    //   416: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   419: ldc2_w 6.0
    //   422: dcmpl
    //   423: ifle -> 723
    //   426: aload #7
    //   428: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   431: ldc 'cnt_x'
    //   433: aload #7
    //   435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   438: ldc 'cnt_x'
    //   440: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   443: dconst_1
    //   444: dadd
    //   445: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   448: aload #7
    //   450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   453: ldc 'cnt_x2'
    //   455: dconst_0
    //   456: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   459: aload #7
    //   461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   464: ldc 'cnt_x'
    //   466: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   469: ldc2_w 10.0
    //   472: dcmpl
    //   473: ifle -> 985
    //   476: aload #7
    //   478: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   481: ldc 'skill'
    //   483: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   486: dconst_0
    //   487: dcmpl
    //   488: ifne -> 985
    //   491: aload #7
    //   493: instanceof net/minecraft/world/entity/LivingEntity
    //   496: ifeq -> 523
    //   499: aload #7
    //   501: checkcast net/minecraft/world/entity/LivingEntity
    //   504: astore #17
    //   506: aload #17
    //   508: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   511: invokevirtual get : ()Ljava/lang/Object;
    //   514: checkcast net/minecraft/world/effect/MobEffect
    //   517: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   520: ifne -> 709
    //   523: aload #7
    //   525: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   528: ldc 'cnt_x'
    //   530: ldc2_w -60.0
    //   533: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   536: aload #7
    //   538: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   541: aload #7
    //   543: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   546: ldc 'Giant'
    //   548: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   551: ifeq -> 567
    //   554: ldc2_w 2.0
    //   557: dstore #10
    //   559: ldc2_w 150.0
    //   562: dstore #12
    //   564: goto -> 587
    //   567: dconst_1
    //   568: dstore #10
    //   570: ldc2_w 50
    //   573: invokestatic random : ()D
    //   576: ldc2_w 20.0
    //   579: dmul
    //   580: invokestatic round : (D)J
    //   583: ladd
    //   584: l2d
    //   585: dstore #12
    //   587: aload #7
    //   589: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   592: ldc 'skill'
    //   594: dload #10
    //   596: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   599: aload #7
    //   601: instanceof net/minecraft/world/entity/LivingEntity
    //   604: ifeq -> 653
    //   607: aload #7
    //   609: checkcast net/minecraft/world/entity/LivingEntity
    //   612: astore #18
    //   614: aload #18
    //   616: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   619: invokevirtual m_5776_ : ()Z
    //   622: ifne -> 653
    //   625: aload #18
    //   627: new net/minecraft/world/effect/MobEffectInstance
    //   630: dup
    //   631: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   634: invokevirtual get : ()Ljava/lang/Object;
    //   637: checkcast net/minecraft/world/effect/MobEffect
    //   640: dload #12
    //   642: d2i
    //   643: iconst_0
    //   644: iconst_0
    //   645: iconst_0
    //   646: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   649: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   652: pop
    //   653: aload #7
    //   655: instanceof net/minecraft/world/entity/LivingEntity
    //   658: ifeq -> 706
    //   661: aload #7
    //   663: checkcast net/minecraft/world/entity/LivingEntity
    //   666: astore #18
    //   668: aload #18
    //   670: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   673: invokevirtual m_5776_ : ()Z
    //   676: ifne -> 706
    //   679: aload #18
    //   681: new net/minecraft/world/effect/MobEffectInstance
    //   684: dup
    //   685: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   688: invokevirtual get : ()Ljava/lang/Object;
    //   691: checkcast net/minecraft/world/effect/MobEffect
    //   694: ldc 2147483647
    //   696: iconst_0
    //   697: iconst_0
    //   698: iconst_0
    //   699: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   702: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   705: pop
    //   706: goto -> 720
    //   709: aload #7
    //   711: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   714: ldc 'cnt_x'
    //   716: dconst_0
    //   717: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   720: goto -> 985
    //   723: aload #7
    //   725: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   728: ldc 'cnt_x'
    //   730: dconst_0
    //   731: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   734: aload #7
    //   736: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   739: ldc 'cnt_x2'
    //   741: aload #7
    //   743: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   746: ldc 'cnt_x2'
    //   748: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   751: dconst_1
    //   752: dadd
    //   753: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   756: aload #7
    //   758: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   761: ldc 'Giant'
    //   763: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   766: ifeq -> 985
    //   769: aload #7
    //   771: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   774: ldc 'cnt_x2'
    //   776: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   779: ldc2_w 10.0
    //   782: dcmpl
    //   783: ifle -> 985
    //   786: aload #7
    //   788: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   791: ldc 'skill'
    //   793: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   796: dconst_0
    //   797: dcmpl
    //   798: ifne -> 985
    //   801: aload #7
    //   803: instanceof net/minecraft/world/entity/LivingEntity
    //   806: ifeq -> 833
    //   809: aload #7
    //   811: checkcast net/minecraft/world/entity/LivingEntity
    //   814: astore #17
    //   816: aload #17
    //   818: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   821: invokevirtual get : ()Ljava/lang/Object;
    //   824: checkcast net/minecraft/world/effect/MobEffect
    //   827: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   830: ifne -> 974
    //   833: aload #7
    //   835: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   838: ldc 'cnt_x'
    //   840: ldc2_w -60.0
    //   843: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   846: aload #7
    //   848: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   851: aload #7
    //   853: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   856: ldc 'skill'
    //   858: ldc2_w 2.0
    //   861: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   864: aload #7
    //   866: instanceof net/minecraft/world/entity/LivingEntity
    //   869: ifeq -> 918
    //   872: aload #7
    //   874: checkcast net/minecraft/world/entity/LivingEntity
    //   877: astore #18
    //   879: aload #18
    //   881: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   884: invokevirtual m_5776_ : ()Z
    //   887: ifne -> 918
    //   890: aload #18
    //   892: new net/minecraft/world/effect/MobEffectInstance
    //   895: dup
    //   896: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   899: invokevirtual get : ()Ljava/lang/Object;
    //   902: checkcast net/minecraft/world/effect/MobEffect
    //   905: sipush #150
    //   908: iconst_0
    //   909: iconst_0
    //   910: iconst_0
    //   911: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   914: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   917: pop
    //   918: aload #7
    //   920: instanceof net/minecraft/world/entity/LivingEntity
    //   923: ifeq -> 971
    //   926: aload #7
    //   928: checkcast net/minecraft/world/entity/LivingEntity
    //   931: astore #18
    //   933: aload #18
    //   935: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   938: invokevirtual m_5776_ : ()Z
    //   941: ifne -> 971
    //   944: aload #18
    //   946: new net/minecraft/world/effect/MobEffectInstance
    //   949: dup
    //   950: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   953: invokevirtual get : ()Ljava/lang/Object;
    //   956: checkcast net/minecraft/world/effect/MobEffect
    //   959: ldc 2147483647
    //   961: iconst_0
    //   962: iconst_0
    //   963: iconst_0
    //   964: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   967: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   970: pop
    //   971: goto -> 985
    //   974: aload #7
    //   976: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   979: ldc 'cnt_x2'
    //   981: dconst_0
    //   982: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   985: aload_0
    //   986: aload #7
    //   988: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   991: ldc2_w 8.0
    //   994: dcmpl
    //   995: ifle -> 1056
    //   998: aload #7
    //   1000: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1003: invokevirtual m_7098_ : ()D
    //   1006: ldc2_w -0.5
    //   1009: dcmpl
    //   1010: ifle -> 1124
    //   1013: aload #7
    //   1015: new net/minecraft/world/phys/Vec3
    //   1018: dup
    //   1019: aload #7
    //   1021: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1024: invokevirtual m_7096_ : ()D
    //   1027: aload #7
    //   1029: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1032: invokevirtual m_7098_ : ()D
    //   1035: ldc2_w 0.05
    //   1038: dsub
    //   1039: aload #7
    //   1041: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1044: invokevirtual m_7094_ : ()D
    //   1047: invokespecial <init> : (DDD)V
    //   1050: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1053: goto -> 1124
    //   1056: aload_0
    //   1057: aload #7
    //   1059: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   1062: ldc2_w 4.0
    //   1065: dcmpg
    //   1066: ifge -> 1124
    //   1069: aload #7
    //   1071: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1074: invokevirtual m_7098_ : ()D
    //   1077: ldc2_w 0.25
    //   1080: dcmpg
    //   1081: ifge -> 1124
    //   1084: aload #7
    //   1086: new net/minecraft/world/phys/Vec3
    //   1089: dup
    //   1090: aload #7
    //   1092: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1095: invokevirtual m_7096_ : ()D
    //   1098: aload #7
    //   1100: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1103: invokevirtual m_7098_ : ()D
    //   1106: ldc2_w 0.025
    //   1109: dadd
    //   1110: aload #7
    //   1112: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1115: invokevirtual m_7094_ : ()D
    //   1118: invokespecial <init> : (DDD)V
    //   1121: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1124: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 5
    //   #18	-> 6
    //   #19	-> 9
    //   #20	-> 12
    //   #21	-> 15
    //   #22	-> 18
    //   #23	-> 26
    //   #24	-> 36
    //   #25	-> 42
    //   #27	-> 83
    //   #26	-> 144
    //   #28	-> 153
    //   #29	-> 179
    //   #30	-> 205
    //   #32	-> 228
    //   #33	-> 276
    //   #34	-> 302
    //   #36	-> 325
    //   #37	-> 340
    //   #38	-> 353
    //   #39	-> 370
    //   #41	-> 379
    //   #42	-> 426
    //   #43	-> 448
    //   #44	-> 459
    //   #45	-> 491
    //   #46	-> 523
    //   #47	-> 536
    //   #48	-> 541
    //   #49	-> 554
    //   #50	-> 559
    //   #52	-> 567
    //   #53	-> 570
    //   #55	-> 587
    //   #56	-> 599
    //   #57	-> 625
    //   #58	-> 653
    //   #59	-> 679
    //   #61	-> 709
    //   #65	-> 723
    //   #66	-> 734
    //   #67	-> 756
    //   #68	-> 769
    //   #69	-> 801
    //   #70	-> 833
    //   #71	-> 846
    //   #72	-> 851
    //   #73	-> 864
    //   #74	-> 890
    //   #75	-> 918
    //   #76	-> 944
    //   #78	-> 974
    //   #83	-> 985
    //   #84	-> 998
    //   #85	-> 1013
    //   #87	-> 1056
    //   #88	-> 1069
    //   #89	-> 1084
    //   #94	-> 1124
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   100	28	16	_livingEntity3	Lnet/minecraft/world/entity/LivingEntity;
    //   168	11	16	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   194	34	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   243	25	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   291	34	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   394	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   506	17	17	_livEnt18	Lnet/minecraft/world/entity/LivingEntity;
    //   614	39	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   668	38	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   709	11	17	_livEnt18	Lnet/minecraft/world/entity/LivingEntity;
    //   816	17	17	_livEnt31	Lnet/minecraft/world/entity/LivingEntity;
    //   879	39	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   933	38	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   974	11	17	_livEnt31	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1125	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1125	1	x	D
    //   0	1125	3	y	D
    //   0	1125	5	z	D
    //   0	1125	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1116	8	NUM2	D
    //   12	1113	10	rnd	D
    //   15	1110	12	tick	D
    //   18	1107	14	NUM1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AINueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */