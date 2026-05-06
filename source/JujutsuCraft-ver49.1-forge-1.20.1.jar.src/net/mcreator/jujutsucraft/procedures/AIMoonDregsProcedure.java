package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIMoonDregsProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: aconst_null
    //   13: astore #10
    //   15: aconst_null
    //   16: astore #11
    //   18: dconst_0
    //   19: dstore #12
    //   21: dconst_0
    //   22: dstore #14
    //   24: dconst_0
    //   25: dstore #16
    //   27: dconst_0
    //   28: dstore #18
    //   30: dconst_0
    //   31: dstore #20
    //   33: dconst_0
    //   34: dstore #22
    //   36: dconst_0
    //   37: dstore #24
    //   39: dconst_0
    //   40: dstore #26
    //   42: dconst_0
    //   43: dstore #28
    //   45: dconst_0
    //   46: dstore #30
    //   48: dconst_0
    //   49: dstore #32
    //   51: dconst_0
    //   52: dstore #34
    //   54: dconst_0
    //   55: dstore #36
    //   57: dconst_0
    //   58: dstore #38
    //   60: dconst_0
    //   61: dstore #40
    //   63: aload #7
    //   65: invokevirtual m_6084_ : ()Z
    //   68: ifeq -> 2349
    //   71: aload_0
    //   72: dload_1
    //   73: dload_3
    //   74: dload #5
    //   76: aload #7
    //   78: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   81: aload #7
    //   83: fconst_0
    //   84: putfield f_19789_ : F
    //   87: aload #7
    //   89: instanceof net/minecraft/world/entity/LivingEntity
    //   92: ifeq -> 119
    //   95: aload #7
    //   97: checkcast net/minecraft/world/entity/LivingEntity
    //   100: astore #42
    //   102: aload #42
    //   104: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   107: invokevirtual get : ()Ljava/lang/Object;
    //   110: checkcast net/minecraft/world/effect/MobEffect
    //   113: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   116: ifne -> 172
    //   119: aload #7
    //   121: instanceof net/minecraft/world/entity/LivingEntity
    //   124: ifeq -> 172
    //   127: aload #7
    //   129: checkcast net/minecraft/world/entity/LivingEntity
    //   132: astore #43
    //   134: aload #43
    //   136: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   139: invokevirtual m_5776_ : ()Z
    //   142: ifne -> 172
    //   145: aload #43
    //   147: new net/minecraft/world/effect/MobEffectInstance
    //   150: dup
    //   151: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   154: invokevirtual get : ()Ljava/lang/Object;
    //   157: checkcast net/minecraft/world/effect/MobEffect
    //   160: bipush #60
    //   162: iconst_1
    //   163: iconst_0
    //   164: iconst_0
    //   165: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   168: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   171: pop
    //   172: aload #7
    //   174: invokevirtual m_20160_ : ()Z
    //   177: ifeq -> 512
    //   180: aload #7
    //   182: invokevirtual m_146895_ : ()Lnet/minecraft/world/entity/Entity;
    //   185: instanceof net/minecraft/world/entity/LivingEntity
    //   188: ifeq -> 512
    //   191: aload #7
    //   193: instanceof net/minecraft/world/entity/LivingEntity
    //   196: ifeq -> 237
    //   199: aload #7
    //   201: checkcast net/minecraft/world/entity/LivingEntity
    //   204: astore #42
    //   206: aload #42
    //   208: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   211: invokevirtual m_5776_ : ()Z
    //   214: ifne -> 237
    //   217: aload #42
    //   219: new net/minecraft/world/effect/MobEffectInstance
    //   222: dup
    //   223: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   226: iconst_2
    //   227: iconst_2
    //   228: iconst_0
    //   229: iconst_0
    //   230: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   233: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   236: pop
    //   237: aload #7
    //   239: instanceof net/minecraft/world/entity/LivingEntity
    //   242: ifeq -> 289
    //   245: aload #7
    //   247: checkcast net/minecraft/world/entity/LivingEntity
    //   250: astore #42
    //   252: aload #42
    //   254: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   257: invokevirtual m_5776_ : ()Z
    //   260: ifne -> 289
    //   263: aload #42
    //   265: new net/minecraft/world/effect/MobEffectInstance
    //   268: dup
    //   269: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   272: invokevirtual get : ()Ljava/lang/Object;
    //   275: checkcast net/minecraft/world/effect/MobEffect
    //   278: iconst_2
    //   279: iconst_0
    //   280: iconst_0
    //   281: iconst_0
    //   282: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   285: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   288: pop
    //   289: aload #7
    //   291: instanceof net/minecraft/world/entity/LivingEntity
    //   294: ifeq -> 341
    //   297: aload #7
    //   299: checkcast net/minecraft/world/entity/LivingEntity
    //   302: astore #42
    //   304: aload #42
    //   306: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   309: invokevirtual m_5776_ : ()Z
    //   312: ifne -> 341
    //   315: aload #42
    //   317: new net/minecraft/world/effect/MobEffectInstance
    //   320: dup
    //   321: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   324: invokevirtual get : ()Ljava/lang/Object;
    //   327: checkcast net/minecraft/world/effect/MobEffect
    //   330: iconst_2
    //   331: iconst_0
    //   332: iconst_0
    //   333: iconst_0
    //   334: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   337: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   340: pop
    //   341: aload #7
    //   343: invokevirtual m_146895_ : ()Lnet/minecraft/world/entity/Entity;
    //   346: astore #43
    //   348: aload #43
    //   350: instanceof net/minecraft/world/entity/LivingEntity
    //   353: ifeq -> 394
    //   356: aload #43
    //   358: checkcast net/minecraft/world/entity/LivingEntity
    //   361: astore #42
    //   363: aload #42
    //   365: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   368: invokevirtual m_5776_ : ()Z
    //   371: ifne -> 394
    //   374: aload #42
    //   376: new net/minecraft/world/effect/MobEffectInstance
    //   379: dup
    //   380: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   383: iconst_2
    //   384: iconst_4
    //   385: iconst_0
    //   386: iconst_0
    //   387: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   390: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   393: pop
    //   394: aload #7
    //   396: invokevirtual m_146895_ : ()Lnet/minecraft/world/entity/Entity;
    //   399: astore #43
    //   401: aload #43
    //   403: instanceof net/minecraft/world/entity/LivingEntity
    //   406: ifeq -> 453
    //   409: aload #43
    //   411: checkcast net/minecraft/world/entity/LivingEntity
    //   414: astore #42
    //   416: aload #42
    //   418: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   421: invokevirtual m_5776_ : ()Z
    //   424: ifne -> 453
    //   427: aload #42
    //   429: new net/minecraft/world/effect/MobEffectInstance
    //   432: dup
    //   433: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   436: invokevirtual get : ()Ljava/lang/Object;
    //   439: checkcast net/minecraft/world/effect/MobEffect
    //   442: iconst_2
    //   443: iconst_0
    //   444: iconst_0
    //   445: iconst_0
    //   446: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   449: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   452: pop
    //   453: aload #7
    //   455: invokevirtual m_146895_ : ()Lnet/minecraft/world/entity/Entity;
    //   458: astore #43
    //   460: aload #43
    //   462: instanceof net/minecraft/world/entity/LivingEntity
    //   465: ifeq -> 512
    //   468: aload #43
    //   470: checkcast net/minecraft/world/entity/LivingEntity
    //   473: astore #42
    //   475: aload #42
    //   477: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   480: invokevirtual m_5776_ : ()Z
    //   483: ifne -> 512
    //   486: aload #42
    //   488: new net/minecraft/world/effect/MobEffectInstance
    //   491: dup
    //   492: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   495: invokevirtual get : ()Ljava/lang/Object;
    //   498: checkcast net/minecraft/world/effect/MobEffect
    //   501: iconst_2
    //   502: iconst_0
    //   503: iconst_0
    //   504: iconst_0
    //   505: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   508: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   511: pop
    //   512: ldc2_w 2
    //   515: aload #7
    //   517: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   520: ldc 'Strength'
    //   522: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   525: ldc2_w 0.5
    //   528: dmul
    //   529: invokestatic round : (D)J
    //   532: ladd
    //   533: l2d
    //   534: dstore #24
    //   536: dload #24
    //   538: aload #7
    //   540: instanceof net/minecraft/world/entity/LivingEntity
    //   543: ifeq -> 581
    //   546: aload #7
    //   548: checkcast net/minecraft/world/entity/LivingEntity
    //   551: astore #42
    //   553: aload #42
    //   555: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   558: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   561: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   564: ifeq -> 581
    //   567: aload #42
    //   569: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   572: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   575: invokevirtual m_22115_ : ()D
    //   578: goto -> 582
    //   581: dconst_0
    //   582: ldc2_w 3.0
    //   585: dmul
    //   586: dadd
    //   587: ldc2_w 4.0
    //   590: ddiv
    //   591: ldc2_w 3.0
    //   594: invokestatic min : (DD)D
    //   597: invokestatic floor : (D)D
    //   600: invokestatic round : (D)J
    //   603: l2d
    //   604: dstore #14
    //   606: aload #7
    //   608: instanceof net/minecraft/world/entity/LivingEntity
    //   611: ifeq -> 632
    //   614: aload #7
    //   616: checkcast net/minecraft/world/entity/LivingEntity
    //   619: astore #42
    //   621: aload #42
    //   623: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   626: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   629: ifne -> 681
    //   632: aload #7
    //   634: instanceof net/minecraft/world/entity/LivingEntity
    //   637: ifeq -> 681
    //   640: aload #7
    //   642: checkcast net/minecraft/world/entity/LivingEntity
    //   645: astore #43
    //   647: aload #43
    //   649: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   652: invokevirtual m_5776_ : ()Z
    //   655: ifne -> 681
    //   658: aload #43
    //   660: new net/minecraft/world/effect/MobEffectInstance
    //   663: dup
    //   664: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   667: ldc 2147483647
    //   669: dload #24
    //   671: d2i
    //   672: iconst_0
    //   673: iconst_0
    //   674: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   677: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   680: pop
    //   681: aload #7
    //   683: instanceof net/minecraft/world/entity/LivingEntity
    //   686: ifeq -> 721
    //   689: aload #7
    //   691: checkcast net/minecraft/world/entity/LivingEntity
    //   694: astore #42
    //   696: aload #42
    //   698: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   701: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   704: ifeq -> 721
    //   707: aload #42
    //   709: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   712: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   715: invokevirtual m_19564_ : ()I
    //   718: goto -> 722
    //   721: iconst_0
    //   722: i2d
    //   723: dload #14
    //   725: dcmpg
    //   726: ifge -> 778
    //   729: aload #7
    //   731: instanceof net/minecraft/world/entity/LivingEntity
    //   734: ifeq -> 778
    //   737: aload #7
    //   739: checkcast net/minecraft/world/entity/LivingEntity
    //   742: astore #43
    //   744: aload #43
    //   746: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   749: invokevirtual m_5776_ : ()Z
    //   752: ifne -> 778
    //   755: aload #43
    //   757: new net/minecraft/world/effect/MobEffectInstance
    //   760: dup
    //   761: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   764: ldc 2147483647
    //   766: dload #14
    //   768: d2i
    //   769: iconst_0
    //   770: iconst_0
    //   771: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   774: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   777: pop
    //   778: aload #7
    //   780: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   783: ldc 'skill'
    //   785: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   788: ldc2_w 100.0
    //   791: dcmpl
    //   792: ifle -> 956
    //   795: aload #7
    //   797: instanceof net/minecraft/world/entity/Mob
    //   800: ifeq -> 818
    //   803: aload #7
    //   805: checkcast net/minecraft/world/entity/Mob
    //   808: astore #42
    //   810: aload #42
    //   812: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   815: goto -> 819
    //   818: aconst_null
    //   819: instanceof net/minecraft/world/entity/LivingEntity
    //   822: ifeq -> 956
    //   825: aload #7
    //   827: instanceof net/minecraft/world/entity/Mob
    //   830: ifeq -> 848
    //   833: aload #7
    //   835: checkcast net/minecraft/world/entity/Mob
    //   838: astore #43
    //   840: aload #43
    //   842: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   845: goto -> 849
    //   848: aconst_null
    //   849: invokevirtual m_20185_ : ()D
    //   852: dstore #36
    //   854: aload #7
    //   856: instanceof net/minecraft/world/entity/Mob
    //   859: ifeq -> 877
    //   862: aload #7
    //   864: checkcast net/minecraft/world/entity/Mob
    //   867: astore #44
    //   869: aload #44
    //   871: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   874: goto -> 878
    //   877: aconst_null
    //   878: invokevirtual m_20186_ : ()D
    //   881: aload #7
    //   883: instanceof net/minecraft/world/entity/Mob
    //   886: ifeq -> 904
    //   889: aload #7
    //   891: checkcast net/minecraft/world/entity/Mob
    //   894: astore #43
    //   896: aload #43
    //   898: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   901: goto -> 905
    //   904: aconst_null
    //   905: invokevirtual m_20206_ : ()F
    //   908: f2d
    //   909: ldc2_w 0.5
    //   912: dmul
    //   913: dadd
    //   914: dstore #38
    //   916: aload #7
    //   918: instanceof net/minecraft/world/entity/Mob
    //   921: ifeq -> 939
    //   924: aload #7
    //   926: checkcast net/minecraft/world/entity/Mob
    //   929: astore #43
    //   931: aload #43
    //   933: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   936: goto -> 940
    //   939: aconst_null
    //   940: invokevirtual m_20189_ : ()D
    //   943: dstore #40
    //   945: dload #36
    //   947: dload #38
    //   949: dload #40
    //   951: aload #7
    //   953: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   956: aload #7
    //   958: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   961: ldc 'skill'
    //   963: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   966: dconst_0
    //   967: dcmpl
    //   968: ifne -> 2343
    //   971: aload #7
    //   973: invokevirtual m_20160_ : ()Z
    //   976: ifne -> 2349
    //   979: aload #7
    //   981: instanceof net/minecraft/world/entity/Mob
    //   984: ifeq -> 1002
    //   987: aload #7
    //   989: checkcast net/minecraft/world/entity/Mob
    //   992: astore #42
    //   994: aload #42
    //   996: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   999: goto -> 1003
    //   1002: aconst_null
    //   1003: instanceof net/minecraft/world/entity/LivingEntity
    //   1006: ifeq -> 1088
    //   1009: aload #7
    //   1011: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1014: ldc 'cnt_x'
    //   1016: aload #7
    //   1018: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1021: ldc 'cnt_x'
    //   1023: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1026: dconst_1
    //   1027: dadd
    //   1028: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1031: aload #7
    //   1033: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1036: ldc 'cnt_x'
    //   1038: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1041: ldc2_w 10.0
    //   1044: dcmpl
    //   1045: ifle -> 1099
    //   1048: aload #7
    //   1050: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1053: ldc 'skill'
    //   1055: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1058: dconst_0
    //   1059: dcmpl
    //   1060: ifne -> 1099
    //   1063: aload #7
    //   1065: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1068: ldc 'cnt_x'
    //   1070: dconst_0
    //   1071: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1074: aload #7
    //   1076: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1079: aload_0
    //   1080: aload #7
    //   1082: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1085: goto -> 1099
    //   1088: aload #7
    //   1090: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1093: ldc 'cnt_x'
    //   1095: dconst_0
    //   1096: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1099: aload #7
    //   1101: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1104: ldc 'skill'
    //   1106: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1109: dconst_0
    //   1110: dcmpl
    //   1111: ifne -> 2349
    //   1114: aload #7
    //   1116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1119: ldc 'friend_num'
    //   1121: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1124: dconst_0
    //   1125: dcmpl
    //   1126: ifeq -> 2349
    //   1129: aload_0
    //   1130: aload #7
    //   1132: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   1135: ifeq -> 2349
    //   1138: aload_0
    //   1139: aload #7
    //   1141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1144: ldc 'OWNER_UUID'
    //   1146: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1149: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   1152: astore #10
    //   1154: aload #7
    //   1156: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1159: ldc 'friend_num'
    //   1161: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1164: aload #10
    //   1166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1169: ldc 'friend_num'
    //   1171: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1174: dcmpl
    //   1175: ifne -> 2349
    //   1178: iconst_1
    //   1179: istore #8
    //   1181: aload #10
    //   1183: invokevirtual m_146908_ : ()F
    //   1186: f2d
    //   1187: dstore #22
    //   1189: aload #10
    //   1191: invokevirtual m_146909_ : ()F
    //   1194: f2d
    //   1195: dstore #34
    //   1197: aload #10
    //   1199: invokevirtual m_20185_ : ()D
    //   1202: dload #22
    //   1204: aload #10
    //   1206: invokevirtual m_6144_ : ()Z
    //   1209: ifeq -> 1217
    //   1212: bipush #90
    //   1214: goto -> 1219
    //   1217: bipush #30
    //   1219: i2d
    //   1220: dadd
    //   1221: invokestatic toRadians : (D)D
    //   1224: invokestatic cos : (D)D
    //   1227: ldc2_w 3.0
    //   1230: dmul
    //   1231: aload #10
    //   1233: invokevirtual m_6144_ : ()Z
    //   1236: ifeq -> 1243
    //   1239: iconst_1
    //   1240: goto -> 1244
    //   1243: iconst_m1
    //   1244: i2d
    //   1245: dmul
    //   1246: dadd
    //   1247: dstore #12
    //   1249: aload #10
    //   1251: invokevirtual m_20186_ : ()D
    //   1254: aload #10
    //   1256: invokevirtual m_20206_ : ()F
    //   1259: f2d
    //   1260: ldc2_w 0.5
    //   1263: dmul
    //   1264: dadd
    //   1265: aload #10
    //   1267: invokevirtual m_6144_ : ()Z
    //   1270: ifeq -> 1289
    //   1273: dload #34
    //   1275: invokestatic sin : (D)D
    //   1278: ldc2_w -1.0
    //   1281: dmul
    //   1282: ldc2_w 0.5
    //   1285: dsub
    //   1286: goto -> 1292
    //   1289: ldc2_w 0.5
    //   1292: dadd
    //   1293: dstore #16
    //   1295: aload #10
    //   1297: invokevirtual m_20189_ : ()D
    //   1300: dload #22
    //   1302: aload #10
    //   1304: invokevirtual m_6144_ : ()Z
    //   1307: ifeq -> 1315
    //   1310: bipush #90
    //   1312: goto -> 1317
    //   1315: bipush #30
    //   1317: i2d
    //   1318: dadd
    //   1319: invokestatic toRadians : (D)D
    //   1322: invokestatic sin : (D)D
    //   1325: ldc2_w 3.0
    //   1328: dmul
    //   1329: aload #10
    //   1331: invokevirtual m_6144_ : ()Z
    //   1334: ifeq -> 1341
    //   1337: iconst_1
    //   1338: goto -> 1342
    //   1341: iconst_m1
    //   1342: i2d
    //   1343: dmul
    //   1344: dadd
    //   1345: dstore #18
    //   1347: aload #10
    //   1349: invokevirtual m_6144_ : ()Z
    //   1352: ifeq -> 2001
    //   1355: new net/minecraft/world/phys/Vec3
    //   1358: dup
    //   1359: dload_1
    //   1360: dload_3
    //   1361: aload #7
    //   1363: invokevirtual m_20206_ : ()F
    //   1366: fconst_2
    //   1367: fdiv
    //   1368: f2d
    //   1369: dadd
    //   1370: dload #5
    //   1372: invokespecial <init> : (DDD)V
    //   1375: astore #42
    //   1377: aload_0
    //   1378: ldc net/minecraft/world/entity/Entity
    //   1380: new net/minecraft/world/phys/AABB
    //   1383: dup
    //   1384: aload #42
    //   1386: aload #42
    //   1388: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1391: fconst_2
    //   1392: aload #7
    //   1394: invokevirtual m_20205_ : ()F
    //   1397: fadd
    //   1398: f2d
    //   1399: ldc2_w 2.0
    //   1402: ddiv
    //   1403: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1406: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1411: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1416: astore #43
    //   1418: aload #43
    //   1420: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1425: astore #44
    //   1427: aload #44
    //   1429: invokeinterface hasNext : ()Z
    //   1434: ifeq -> 2001
    //   1437: aload #44
    //   1439: invokeinterface next : ()Ljava/lang/Object;
    //   1444: checkcast net/minecraft/world/entity/Entity
    //   1447: astore #45
    //   1449: aload #7
    //   1451: aload #45
    //   1453: if_acmpeq -> 1998
    //   1456: dconst_0
    //   1457: dstore #20
    //   1459: dconst_0
    //   1460: dstore #32
    //   1462: dconst_0
    //   1463: dstore #28
    //   1465: dconst_0
    //   1466: dstore #30
    //   1468: iconst_0
    //   1469: istore #9
    //   1471: aload #45
    //   1473: instanceof net/minecraft/world/entity/projectile/Projectile
    //   1476: ifeq -> 1497
    //   1479: aload #45
    //   1481: checkcast net/minecraft/world/entity/projectile/Projectile
    //   1484: astore #46
    //   1486: aload #46
    //   1488: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1491: invokevirtual m_82553_ : ()D
    //   1494: goto -> 1498
    //   1497: dconst_0
    //   1498: dconst_0
    //   1499: dcmpl
    //   1500: ifle -> 1745
    //   1503: iconst_0
    //   1504: istore #9
    //   1506: aload #45
    //   1508: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1511: invokevirtual m_7096_ : ()D
    //   1514: ldc2_w 2.0
    //   1517: invokestatic pow : (DD)D
    //   1520: aload #45
    //   1522: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1525: invokevirtual m_7098_ : ()D
    //   1528: ldc2_w 2.0
    //   1531: invokestatic pow : (DD)D
    //   1534: dadd
    //   1535: aload #45
    //   1537: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1540: invokevirtual m_7094_ : ()D
    //   1543: ldc2_w 2.0
    //   1546: invokestatic pow : (DD)D
    //   1549: dadd
    //   1550: invokestatic sqrt : (D)D
    //   1553: dstore #20
    //   1555: dload #20
    //   1557: dconst_0
    //   1558: dcmpl
    //   1559: ifle -> 1745
    //   1562: aload #45
    //   1564: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1567: invokevirtual m_7096_ : ()D
    //   1570: dload #20
    //   1572: ddiv
    //   1573: dstore #32
    //   1575: aload #45
    //   1577: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1580: invokevirtual m_7098_ : ()D
    //   1583: dload #20
    //   1585: ddiv
    //   1586: dstore #28
    //   1588: aload #45
    //   1590: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1593: invokevirtual m_7094_ : ()D
    //   1596: dload #20
    //   1598: ddiv
    //   1599: dstore #30
    //   1601: aload #45
    //   1603: invokevirtual m_20185_ : ()D
    //   1606: aload #7
    //   1608: invokevirtual m_20185_ : ()D
    //   1611: dsub
    //   1612: ldc2_w 2.0
    //   1615: invokestatic pow : (DD)D
    //   1618: aload #45
    //   1620: invokevirtual m_20186_ : ()D
    //   1623: aload #7
    //   1625: invokevirtual m_20186_ : ()D
    //   1628: dsub
    //   1629: ldc2_w 2.0
    //   1632: invokestatic pow : (DD)D
    //   1635: dadd
    //   1636: aload #45
    //   1638: invokevirtual m_20189_ : ()D
    //   1641: aload #7
    //   1643: invokevirtual m_20189_ : ()D
    //   1646: dsub
    //   1647: ldc2_w 2.0
    //   1650: invokestatic pow : (DD)D
    //   1653: dadd
    //   1654: invokestatic sqrt : (D)D
    //   1657: dstore #26
    //   1659: dload #26
    //   1661: aload #45
    //   1663: invokevirtual m_20185_ : ()D
    //   1666: dload #32
    //   1668: ldc2_w 0.001
    //   1671: dmul
    //   1672: dadd
    //   1673: aload #7
    //   1675: invokevirtual m_20185_ : ()D
    //   1678: dsub
    //   1679: ldc2_w 2.0
    //   1682: invokestatic pow : (DD)D
    //   1685: aload #45
    //   1687: invokevirtual m_20186_ : ()D
    //   1690: dload #28
    //   1692: ldc2_w 0.001
    //   1695: dmul
    //   1696: dadd
    //   1697: aload #7
    //   1699: invokevirtual m_20186_ : ()D
    //   1702: dsub
    //   1703: ldc2_w 2.0
    //   1706: invokestatic pow : (DD)D
    //   1709: dadd
    //   1710: aload #45
    //   1712: invokevirtual m_20189_ : ()D
    //   1715: dload #30
    //   1717: ldc2_w 0.001
    //   1720: dmul
    //   1721: dadd
    //   1722: aload #7
    //   1724: invokevirtual m_20189_ : ()D
    //   1727: dsub
    //   1728: ldc2_w 2.0
    //   1731: invokestatic pow : (DD)D
    //   1734: dadd
    //   1735: invokestatic sqrt : (D)D
    //   1738: dcmpl
    //   1739: ifle -> 1745
    //   1742: iconst_1
    //   1743: istore #9
    //   1745: aload #45
    //   1747: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1750: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1753: new net/minecraft/resources/ResourceLocation
    //   1756: dup
    //   1757: ldc_w 'forge:ranged_ammo'
    //   1760: invokespecial <init> : (Ljava/lang/String;)V
    //   1763: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1766: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1769: ifeq -> 1917
    //   1772: iconst_1
    //   1773: istore #9
    //   1775: aload #7
    //   1777: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1780: ldc_w 'NameRanged_ranged'
    //   1783: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1786: dconst_0
    //   1787: dcmpl
    //   1788: ifeq -> 1846
    //   1791: aload #7
    //   1793: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1796: ldc_w 'NameRanged_ranged'
    //   1799: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1802: aload #45
    //   1804: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1807: ldc_w 'NameRanged'
    //   1810: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1813: dcmpl
    //   1814: ifeq -> 1843
    //   1817: aload #7
    //   1819: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1822: ldc_w 'NameRanged_ranged'
    //   1825: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1828: aload #45
    //   1830: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1833: ldc_w 'NameRanged_ranged'
    //   1836: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1839: dcmpl
    //   1840: ifne -> 1846
    //   1843: iconst_0
    //   1844: istore #9
    //   1846: aload #7
    //   1848: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1851: ldc_w 'NameRanged'
    //   1854: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1857: dconst_0
    //   1858: dcmpl
    //   1859: ifeq -> 1917
    //   1862: aload #7
    //   1864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1867: ldc_w 'NameRanged'
    //   1870: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1873: aload #45
    //   1875: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1878: ldc_w 'NameRanged_ranged'
    //   1881: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1884: dcmpl
    //   1885: ifeq -> 1914
    //   1888: aload #7
    //   1890: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1893: ldc_w 'NameRanged'
    //   1896: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1899: aload #45
    //   1901: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1904: ldc_w 'NameRanged'
    //   1907: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1910: dcmpl
    //   1911: ifne -> 1917
    //   1914: iconst_0
    //   1915: istore #9
    //   1917: iload #9
    //   1919: ifeq -> 1998
    //   1922: aload #7
    //   1924: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1927: ldc_w 'Stop'
    //   1930: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1933: ifne -> 1948
    //   1936: aload #45
    //   1938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1941: ldc_w 'Stop'
    //   1944: iconst_1
    //   1945: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1948: dload #20
    //   1950: dconst_0
    //   1951: dcmpl
    //   1952: ifle -> 1983
    //   1955: aload #45
    //   1957: new net/minecraft/world/phys/Vec3
    //   1960: dup
    //   1961: dload #32
    //   1963: ldc2_w 0.01
    //   1966: dmul
    //   1967: dconst_0
    //   1968: dload #30
    //   1970: ldc2_w 0.01
    //   1973: dmul
    //   1974: invokespecial <init> : (DDD)V
    //   1977: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1980: goto -> 1998
    //   1983: aload #45
    //   1985: new net/minecraft/world/phys/Vec3
    //   1988: dup
    //   1989: dconst_0
    //   1990: dconst_0
    //   1991: dconst_0
    //   1992: invokespecial <init> : (DDD)V
    //   1995: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1998: goto -> 1427
    //   2001: dload #12
    //   2003: aload #7
    //   2005: invokevirtual m_20185_ : ()D
    //   2008: dsub
    //   2009: invokestatic abs : (D)D
    //   2012: ldc2_w 0.5
    //   2015: dcmpl
    //   2016: ifle -> 2047
    //   2019: aload #7
    //   2021: invokevirtual m_20185_ : ()D
    //   2024: aload #7
    //   2026: invokevirtual m_20185_ : ()D
    //   2029: dload #12
    //   2031: dcmpl
    //   2032: ifle -> 2041
    //   2035: ldc2_w -0.5
    //   2038: goto -> 2044
    //   2041: ldc2_w 0.5
    //   2044: dadd
    //   2045: dstore #12
    //   2047: dload #16
    //   2049: aload #7
    //   2051: invokevirtual m_20186_ : ()D
    //   2054: dsub
    //   2055: invokestatic abs : (D)D
    //   2058: ldc2_w 0.5
    //   2061: dcmpl
    //   2062: ifle -> 2093
    //   2065: aload #7
    //   2067: invokevirtual m_20186_ : ()D
    //   2070: aload #7
    //   2072: invokevirtual m_20186_ : ()D
    //   2075: dload #16
    //   2077: dcmpl
    //   2078: ifle -> 2087
    //   2081: ldc2_w -0.5
    //   2084: goto -> 2090
    //   2087: ldc2_w 0.5
    //   2090: dadd
    //   2091: dstore #16
    //   2093: dload #18
    //   2095: aload #7
    //   2097: invokevirtual m_20189_ : ()D
    //   2100: dsub
    //   2101: invokestatic abs : (D)D
    //   2104: ldc2_w 0.5
    //   2107: dcmpl
    //   2108: ifle -> 2139
    //   2111: aload #7
    //   2113: invokevirtual m_20189_ : ()D
    //   2116: aload #7
    //   2118: invokevirtual m_20189_ : ()D
    //   2121: dload #18
    //   2123: dcmpl
    //   2124: ifle -> 2133
    //   2127: ldc2_w -0.5
    //   2130: goto -> 2136
    //   2133: ldc2_w 0.5
    //   2136: dadd
    //   2137: dstore #18
    //   2139: aload #7
    //   2141: astore #42
    //   2143: aload #42
    //   2145: dload #12
    //   2147: dload #16
    //   2149: dload #18
    //   2151: invokevirtual m_6021_ : (DDD)V
    //   2154: aload #42
    //   2156: instanceof net/minecraft/server/level/ServerPlayer
    //   2159: ifeq -> 2193
    //   2162: aload #42
    //   2164: checkcast net/minecraft/server/level/ServerPlayer
    //   2167: astore #43
    //   2169: aload #43
    //   2171: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2174: dload #12
    //   2176: dload #16
    //   2178: dload #18
    //   2180: aload #42
    //   2182: invokevirtual m_146908_ : ()F
    //   2185: aload #42
    //   2187: invokevirtual m_146909_ : ()F
    //   2190: invokevirtual m_9774_ : (DDDFF)V
    //   2193: aload #7
    //   2195: new net/minecraft/world/phys/Vec3
    //   2198: dup
    //   2199: aload #10
    //   2201: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2204: invokevirtual m_7096_ : ()D
    //   2207: aload #10
    //   2209: invokevirtual m_20096_ : ()Z
    //   2212: ifeq -> 2219
    //   2215: dconst_0
    //   2216: goto -> 2227
    //   2219: aload #10
    //   2221: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2224: invokevirtual m_7098_ : ()D
    //   2227: aload #10
    //   2229: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2232: invokevirtual m_7094_ : ()D
    //   2235: invokespecial <init> : (DDD)V
    //   2238: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2241: aload #7
    //   2243: astore #42
    //   2245: aload #42
    //   2247: aload #10
    //   2249: invokevirtual m_146908_ : ()F
    //   2252: invokevirtual m_146922_ : (F)V
    //   2255: aload #42
    //   2257: aload #10
    //   2259: invokevirtual m_146909_ : ()F
    //   2262: invokevirtual m_146926_ : (F)V
    //   2265: aload #42
    //   2267: aload #42
    //   2269: invokevirtual m_146908_ : ()F
    //   2272: invokevirtual m_5618_ : (F)V
    //   2275: aload #42
    //   2277: aload #42
    //   2279: invokevirtual m_146908_ : ()F
    //   2282: invokevirtual m_5616_ : (F)V
    //   2285: aload #42
    //   2287: aload #42
    //   2289: invokevirtual m_146908_ : ()F
    //   2292: putfield f_19859_ : F
    //   2295: aload #42
    //   2297: aload #42
    //   2299: invokevirtual m_146909_ : ()F
    //   2302: putfield f_19860_ : F
    //   2305: aload #42
    //   2307: instanceof net/minecraft/world/entity/LivingEntity
    //   2310: ifeq -> 2340
    //   2313: aload #42
    //   2315: checkcast net/minecraft/world/entity/LivingEntity
    //   2318: astore #43
    //   2320: aload #43
    //   2322: aload #43
    //   2324: invokevirtual m_146908_ : ()F
    //   2327: putfield f_20884_ : F
    //   2330: aload #43
    //   2332: aload #43
    //   2334: invokevirtual m_146908_ : ()F
    //   2337: putfield f_20886_ : F
    //   2340: goto -> 2349
    //   2343: aload_0
    //   2344: aload #7
    //   2346: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2349: aload_0
    //   2350: aload #7
    //   2352: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   2355: ifeq -> 2610
    //   2358: aload_0
    //   2359: aload #7
    //   2361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2364: ldc 'OWNER_UUID'
    //   2366: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   2369: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   2372: astore #11
    //   2374: aload #11
    //   2376: instanceof net/minecraft/world/entity/LivingEntity
    //   2379: ifeq -> 2500
    //   2382: aload #11
    //   2384: invokevirtual m_6084_ : ()Z
    //   2387: ifne -> 2732
    //   2390: aload #7
    //   2392: astore #42
    //   2394: aload #42
    //   2396: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2399: invokevirtual m_5776_ : ()Z
    //   2402: ifne -> 2497
    //   2405: aload #42
    //   2407: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2410: ifnull -> 2497
    //   2413: aload #42
    //   2415: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2418: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2421: new net/minecraft/commands/CommandSourceStack
    //   2424: dup
    //   2425: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2428: aload #42
    //   2430: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2433: aload #42
    //   2435: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2438: aload #42
    //   2440: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2443: instanceof net/minecraft/server/level/ServerLevel
    //   2446: ifeq -> 2460
    //   2449: aload #42
    //   2451: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2454: checkcast net/minecraft/server/level/ServerLevel
    //   2457: goto -> 2461
    //   2460: aconst_null
    //   2461: iconst_4
    //   2462: aload #42
    //   2464: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2467: invokeinterface getString : ()Ljava/lang/String;
    //   2472: aload #42
    //   2474: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2477: aload #42
    //   2479: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2482: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2485: aload #42
    //   2487: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2490: ldc_w 'kill @s'
    //   2493: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2496: pop
    //   2497: goto -> 2732
    //   2500: aload #7
    //   2502: astore #42
    //   2504: aload #42
    //   2506: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2509: invokevirtual m_5776_ : ()Z
    //   2512: ifne -> 2607
    //   2515: aload #42
    //   2517: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2520: ifnull -> 2607
    //   2523: aload #42
    //   2525: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2528: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2531: new net/minecraft/commands/CommandSourceStack
    //   2534: dup
    //   2535: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2538: aload #42
    //   2540: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2543: aload #42
    //   2545: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2548: aload #42
    //   2550: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2553: instanceof net/minecraft/server/level/ServerLevel
    //   2556: ifeq -> 2570
    //   2559: aload #42
    //   2561: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2564: checkcast net/minecraft/server/level/ServerLevel
    //   2567: goto -> 2571
    //   2570: aconst_null
    //   2571: iconst_4
    //   2572: aload #42
    //   2574: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2577: invokeinterface getString : ()Ljava/lang/String;
    //   2582: aload #42
    //   2584: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2587: aload #42
    //   2589: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2592: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2595: aload #42
    //   2597: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2600: ldc_w 'kill @s'
    //   2603: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2606: pop
    //   2607: goto -> 2732
    //   2610: aload #7
    //   2612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2615: ldc 'friend_num'
    //   2617: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2620: dconst_0
    //   2621: dcmpl
    //   2622: ifeq -> 2732
    //   2625: aload #7
    //   2627: astore #42
    //   2629: aload #42
    //   2631: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2634: invokevirtual m_5776_ : ()Z
    //   2637: ifne -> 2732
    //   2640: aload #42
    //   2642: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2645: ifnull -> 2732
    //   2648: aload #42
    //   2650: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2653: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2656: new net/minecraft/commands/CommandSourceStack
    //   2659: dup
    //   2660: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2663: aload #42
    //   2665: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2668: aload #42
    //   2670: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2673: aload #42
    //   2675: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2678: instanceof net/minecraft/server/level/ServerLevel
    //   2681: ifeq -> 2695
    //   2684: aload #42
    //   2686: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2689: checkcast net/minecraft/server/level/ServerLevel
    //   2692: goto -> 2696
    //   2695: aconst_null
    //   2696: iconst_4
    //   2697: aload #42
    //   2699: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2702: invokeinterface getString : ()Ljava/lang/String;
    //   2707: aload #42
    //   2709: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2712: aload #42
    //   2714: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2717: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2720: aload #42
    //   2722: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2725: ldc_w 'kill @s'
    //   2728: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2731: pop
    //   2732: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #27	-> 0
    //   #28	-> 5
    //   #29	-> 6
    //   #30	-> 9
    //   #31	-> 12
    //   #32	-> 15
    //   #33	-> 18
    //   #34	-> 21
    //   #35	-> 24
    //   #36	-> 27
    //   #37	-> 30
    //   #38	-> 33
    //   #39	-> 36
    //   #40	-> 39
    //   #41	-> 42
    //   #42	-> 45
    //   #43	-> 48
    //   #44	-> 51
    //   #45	-> 54
    //   #46	-> 57
    //   #47	-> 60
    //   #48	-> 63
    //   #49	-> 71
    //   #50	-> 81
    //   #51	-> 87
    //   #52	-> 119
    //   #53	-> 145
    //   #55	-> 172
    //   #56	-> 180
    //   #57	-> 191
    //   #58	-> 217
    //   #59	-> 237
    //   #60	-> 263
    //   #61	-> 289
    //   #62	-> 315
    //   #63	-> 341
    //   #64	-> 374
    //   #65	-> 394
    //   #66	-> 427
    //   #67	-> 453
    //   #68	-> 486
    //   #71	-> 512
    //   #73	-> 536
    //   #72	-> 597
    //   #74	-> 606
    //   #75	-> 632
    //   #76	-> 658
    //   #78	-> 681
    //   #79	-> 729
    //   #80	-> 755
    //   #82	-> 778
    //   #83	-> 795
    //   #84	-> 825
    //   #85	-> 854
    //   #86	-> 916
    //   #87	-> 945
    //   #90	-> 956
    //   #91	-> 971
    //   #92	-> 979
    //   #93	-> 1009
    //   #94	-> 1031
    //   #95	-> 1063
    //   #96	-> 1074
    //   #97	-> 1079
    //   #100	-> 1088
    //   #102	-> 1099
    //   #103	-> 1114
    //   #104	-> 1129
    //   #105	-> 1138
    //   #106	-> 1154
    //   #107	-> 1178
    //   #108	-> 1181
    //   #109	-> 1189
    //   #110	-> 1197
    //   #111	-> 1249
    //   #112	-> 1295
    //   #113	-> 1347
    //   #115	-> 1355
    //   #116	-> 1377
    //   #117	-> 1418
    //   #118	-> 1449
    //   #119	-> 1456
    //   #120	-> 1459
    //   #121	-> 1462
    //   #122	-> 1465
    //   #123	-> 1468
    //   #124	-> 1471
    //   #125	-> 1503
    //   #126	-> 1506
    //   #127	-> 1555
    //   #128	-> 1562
    //   #129	-> 1575
    //   #130	-> 1588
    //   #131	-> 1601
    //   #132	-> 1659
    //   #133	-> 1712
    //   #132	-> 1735
    //   #134	-> 1742
    //   #138	-> 1745
    //   #139	-> 1772
    //   #140	-> 1775
    //   #141	-> 1791
    //   #142	-> 1819
    //   #143	-> 1843
    //   #146	-> 1846
    //   #147	-> 1862
    //   #148	-> 1890
    //   #149	-> 1914
    //   #153	-> 1917
    //   #154	-> 1922
    //   #155	-> 1936
    //   #157	-> 1948
    //   #158	-> 1955
    //   #160	-> 1983
    //   #164	-> 1998
    //   #167	-> 2001
    //   #168	-> 2019
    //   #170	-> 2047
    //   #171	-> 2065
    //   #173	-> 2093
    //   #174	-> 2111
    //   #177	-> 2139
    //   #178	-> 2143
    //   #179	-> 2154
    //   #180	-> 2169
    //   #182	-> 2193
    //   #184	-> 2241
    //   #185	-> 2245
    //   #186	-> 2255
    //   #187	-> 2265
    //   #188	-> 2275
    //   #189	-> 2285
    //   #190	-> 2295
    //   #191	-> 2305
    //   #192	-> 2320
    //   #193	-> 2330
    //   #195	-> 2340
    //   #202	-> 2343
    //   #205	-> 2349
    //   #206	-> 2358
    //   #207	-> 2374
    //   #208	-> 2382
    //   #210	-> 2390
    //   #211	-> 2394
    //   #212	-> 2413
    //   #213	-> 2464
    //   #212	-> 2493
    //   #215	-> 2497
    //   #219	-> 2500
    //   #220	-> 2504
    //   #221	-> 2523
    //   #222	-> 2574
    //   #221	-> 2603
    //   #224	-> 2607
    //   #227	-> 2610
    //   #229	-> 2625
    //   #230	-> 2629
    //   #231	-> 2648
    //   #232	-> 2699
    //   #231	-> 2728
    //   #237	-> 2732
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   102	17	42	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   134	38	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   206	31	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   252	37	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   304	37	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   363	31	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   416	37	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   475	37	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   553	28	42	_livingEntity17	Lnet/minecraft/world/entity/LivingEntity;
    //   621	11	42	_livEnt18	Lnet/minecraft/world/entity/LivingEntity;
    //   647	34	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   696	25	42	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   744	34	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   810	8	42	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   840	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   869	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   896	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   931	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   994	8	42	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1486	11	46	_projEnt	Lnet/minecraft/world/entity/projectile/Projectile;
    //   1449	549	45	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1377	624	42	_center	Lnet/minecraft/world/phys/Vec3;
    //   1418	583	43	_entfound	Ljava/util/List;
    //   2169	24	43	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2143	50	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   2320	20	43	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2245	95	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   2394	103	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   2504	103	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   2629	103	42	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2733	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2733	1	x	D
    //   0	2733	3	y	D
    //   0	2733	5	z	D
    //   0	2733	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2724	8	logic_a	Z
    //   12	2721	9	logic_infinity	Z
    //   15	2718	10	entity_a	Lnet/minecraft/world/entity/Entity;
    //   18	2715	11	owner_uuid	Lnet/minecraft/world/entity/Entity;
    //   21	2712	12	x_target	D
    //   24	2709	14	NUM2	D
    //   27	2706	16	y_target	D
    //   30	2703	18	z_target	D
    //   33	2700	20	velocity	D
    //   36	2697	22	yaw	D
    //   39	2694	24	NUM1	D
    //   42	2691	26	dis	D
    //   45	2688	28	y_power	D
    //   48	2685	30	z_power	D
    //   51	2682	32	x_power	D
    //   54	2679	34	pitch	D
    //   57	2676	36	x_pos	D
    //   60	2673	38	y_pos	D
    //   63	2670	40	z_pos	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1418	583	43	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMoonDregsProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */