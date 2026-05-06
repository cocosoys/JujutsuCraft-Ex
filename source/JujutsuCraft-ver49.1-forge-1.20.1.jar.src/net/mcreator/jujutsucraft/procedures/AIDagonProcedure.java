package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIDagonProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: dconst_0
    //   13: dstore #10
    //   15: dconst_0
    //   16: dstore #12
    //   18: dconst_0
    //   19: dstore #14
    //   21: dconst_0
    //   22: dstore #16
    //   24: dconst_0
    //   25: dstore #18
    //   27: dconst_0
    //   28: dstore #20
    //   30: dconst_0
    //   31: dstore #22
    //   33: aload #7
    //   35: invokevirtual m_6084_ : ()Z
    //   38: ifeq -> 1782
    //   41: aload #7
    //   43: instanceof net/mcreator/jujutsucraft/entity/DagonEntity
    //   46: ifeq -> 76
    //   49: aload #7
    //   51: checkcast net/mcreator/jujutsucraft/entity/DagonEntity
    //   54: astore #24
    //   56: aload #24
    //   58: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   61: getstatic net/mcreator/jujutsucraft/entity/DagonEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   64: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   67: checkcast java/lang/Integer
    //   70: invokevirtual intValue : ()I
    //   73: goto -> 77
    //   76: iconst_0
    //   77: iconst_1
    //   78: if_icmplt -> 195
    //   81: aload_0
    //   82: dload_1
    //   83: dload_3
    //   84: dload #5
    //   86: aload #7
    //   88: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   91: aload_0
    //   92: aload #7
    //   94: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   97: aload #7
    //   99: instanceof net/minecraft/world/entity/LivingEntity
    //   102: ifeq -> 121
    //   105: aload #7
    //   107: checkcast net/minecraft/world/entity/LivingEntity
    //   110: astore #25
    //   112: aload #25
    //   114: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   117: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   120: pop
    //   121: aload #7
    //   123: instanceof net/minecraft/world/entity/LivingEntity
    //   126: ifeq -> 147
    //   129: aload #7
    //   131: checkcast net/minecraft/world/entity/LivingEntity
    //   134: astore #25
    //   136: aload #25
    //   138: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   141: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   144: ifne -> 195
    //   147: aload #7
    //   149: instanceof net/minecraft/world/entity/LivingEntity
    //   152: ifeq -> 195
    //   155: aload #7
    //   157: checkcast net/minecraft/world/entity/LivingEntity
    //   160: astore #26
    //   162: aload #26
    //   164: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   167: invokevirtual m_5776_ : ()Z
    //   170: ifne -> 195
    //   173: aload #26
    //   175: new net/minecraft/world/effect/MobEffectInstance
    //   178: dup
    //   179: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   182: ldc 2147483647
    //   184: bipush #13
    //   186: iconst_0
    //   187: iconst_0
    //   188: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   191: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   194: pop
    //   195: aload #7
    //   197: instanceof net/minecraft/world/entity/LivingEntity
    //   200: ifeq -> 221
    //   203: aload #7
    //   205: checkcast net/minecraft/world/entity/LivingEntity
    //   208: astore #24
    //   210: aload #24
    //   212: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   215: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   218: ifne -> 268
    //   221: aload #7
    //   223: instanceof net/minecraft/world/entity/LivingEntity
    //   226: ifeq -> 268
    //   229: aload #7
    //   231: checkcast net/minecraft/world/entity/LivingEntity
    //   234: astore #25
    //   236: aload #25
    //   238: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   241: invokevirtual m_5776_ : ()Z
    //   244: ifne -> 268
    //   247: aload #25
    //   249: new net/minecraft/world/effect/MobEffectInstance
    //   252: dup
    //   253: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   256: ldc 2147483647
    //   258: iconst_2
    //   259: iconst_0
    //   260: iconst_0
    //   261: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   264: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   267: pop
    //   268: aload #7
    //   270: instanceof net/minecraft/world/entity/LivingEntity
    //   273: ifeq -> 294
    //   276: aload #7
    //   278: checkcast net/minecraft/world/entity/LivingEntity
    //   281: astore #24
    //   283: aload #24
    //   285: getstatic net/minecraft/world/effect/MobEffects.f_19593_ : Lnet/minecraft/world/effect/MobEffect;
    //   288: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   291: ifne -> 341
    //   294: aload #7
    //   296: instanceof net/minecraft/world/entity/LivingEntity
    //   299: ifeq -> 341
    //   302: aload #7
    //   304: checkcast net/minecraft/world/entity/LivingEntity
    //   307: astore #25
    //   309: aload #25
    //   311: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   314: invokevirtual m_5776_ : ()Z
    //   317: ifne -> 341
    //   320: aload #25
    //   322: new net/minecraft/world/effect/MobEffectInstance
    //   325: dup
    //   326: getstatic net/minecraft/world/effect/MobEffects.f_19593_ : Lnet/minecraft/world/effect/MobEffect;
    //   329: ldc 2147483647
    //   331: iconst_4
    //   332: iconst_0
    //   333: iconst_0
    //   334: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   337: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   340: pop
    //   341: aload #7
    //   343: instanceof net/minecraft/world/entity/LivingEntity
    //   346: ifeq -> 367
    //   349: aload #7
    //   351: checkcast net/minecraft/world/entity/LivingEntity
    //   354: astore #24
    //   356: aload #24
    //   358: getstatic net/minecraft/world/effect/MobEffects.f_19608_ : Lnet/minecraft/world/effect/MobEffect;
    //   361: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   364: ifne -> 414
    //   367: aload #7
    //   369: instanceof net/minecraft/world/entity/LivingEntity
    //   372: ifeq -> 414
    //   375: aload #7
    //   377: checkcast net/minecraft/world/entity/LivingEntity
    //   380: astore #25
    //   382: aload #25
    //   384: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   387: invokevirtual m_5776_ : ()Z
    //   390: ifne -> 414
    //   393: aload #25
    //   395: new net/minecraft/world/effect/MobEffectInstance
    //   398: dup
    //   399: getstatic net/minecraft/world/effect/MobEffects.f_19608_ : Lnet/minecraft/world/effect/MobEffect;
    //   402: ldc 2147483647
    //   404: iconst_0
    //   405: iconst_0
    //   406: iconst_0
    //   407: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   410: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   413: pop
    //   414: aload #7
    //   416: instanceof net/mcreator/jujutsucraft/entity/DagonEntity
    //   419: ifeq -> 449
    //   422: aload #7
    //   424: checkcast net/mcreator/jujutsucraft/entity/DagonEntity
    //   427: astore #24
    //   429: aload #24
    //   431: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   434: getstatic net/mcreator/jujutsucraft/entity/DagonEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   437: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   440: checkcast java/lang/Integer
    //   443: invokevirtual intValue : ()I
    //   446: goto -> 450
    //   449: iconst_0
    //   450: ifne -> 1021
    //   453: aload #7
    //   455: instanceof net/minecraft/world/entity/LivingEntity
    //   458: ifeq -> 476
    //   461: aload #7
    //   463: checkcast net/minecraft/world/entity/LivingEntity
    //   466: astore #25
    //   468: aload #25
    //   470: invokevirtual m_21223_ : ()F
    //   473: goto -> 478
    //   476: ldc -1.0
    //   478: f2d
    //   479: aload #7
    //   481: instanceof net/minecraft/world/entity/LivingEntity
    //   484: ifeq -> 502
    //   487: aload #7
    //   489: checkcast net/minecraft/world/entity/LivingEntity
    //   492: astore #26
    //   494: aload #26
    //   496: invokevirtual m_21233_ : ()F
    //   499: goto -> 504
    //   502: ldc -1.0
    //   504: f2d
    //   505: ldc2_w 0.75
    //   508: dmul
    //   509: dcmpg
    //   510: iflt -> 530
    //   513: aload #7
    //   515: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   518: ldc 'cnt_target'
    //   520: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   523: ldc2_w 600.0
    //   526: dcmpl
    //   527: ifle -> 1021
    //   530: aload #7
    //   532: instanceof net/mcreator/jujutsucraft/entity/DagonEntity
    //   535: ifeq -> 560
    //   538: aload #7
    //   540: checkcast net/mcreator/jujutsucraft/entity/DagonEntity
    //   543: astore #27
    //   545: aload #27
    //   547: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   550: getstatic net/mcreator/jujutsucraft/entity/DagonEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   553: iconst_1
    //   554: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   557: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   560: aload #7
    //   562: instanceof net/mcreator/jujutsucraft/entity/DagonEntity
    //   565: ifeq -> 582
    //   568: aload #7
    //   570: checkcast net/mcreator/jujutsucraft/entity/DagonEntity
    //   573: astore #27
    //   575: aload #27
    //   577: ldc 'dagon2'
    //   579: invokevirtual setTexture : (Ljava/lang/String;)V
    //   582: aload #7
    //   584: instanceof net/minecraft/world/entity/LivingEntity
    //   587: ifeq -> 625
    //   590: aload #7
    //   592: checkcast net/minecraft/world/entity/LivingEntity
    //   595: astore #27
    //   597: aload #27
    //   599: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   602: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   605: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   608: ifeq -> 625
    //   611: aload #27
    //   613: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   616: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   619: invokevirtual m_22115_ : ()D
    //   622: goto -> 626
    //   625: dconst_0
    //   626: ldc2_w 2.0
    //   629: dmul
    //   630: dstore #18
    //   632: aload #7
    //   634: instanceof net/minecraft/world/entity/LivingEntity
    //   637: ifeq -> 719
    //   640: aload #7
    //   642: checkcast net/minecraft/world/entity/LivingEntity
    //   645: astore #27
    //   647: aload #27
    //   649: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   652: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   655: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   658: ifeq -> 719
    //   661: aload #27
    //   663: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   666: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   669: aload #7
    //   671: instanceof net/minecraft/world/entity/LivingEntity
    //   674: ifeq -> 712
    //   677: aload #7
    //   679: checkcast net/minecraft/world/entity/LivingEntity
    //   682: astore #28
    //   684: aload #28
    //   686: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   689: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   692: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   695: ifeq -> 712
    //   698: aload #28
    //   700: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   703: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   706: invokevirtual m_22115_ : ()D
    //   709: goto -> 713
    //   712: dconst_0
    //   713: dload #18
    //   715: dadd
    //   716: invokevirtual m_22100_ : (D)V
    //   719: aload #7
    //   721: instanceof net/minecraft/world/entity/LivingEntity
    //   724: ifeq -> 764
    //   727: aload #7
    //   729: checkcast net/minecraft/world/entity/LivingEntity
    //   732: astore #27
    //   734: aload #27
    //   736: aload #7
    //   738: instanceof net/minecraft/world/entity/LivingEntity
    //   741: ifeq -> 759
    //   744: aload #7
    //   746: checkcast net/minecraft/world/entity/LivingEntity
    //   749: astore #28
    //   751: aload #28
    //   753: invokevirtual m_21233_ : ()F
    //   756: goto -> 761
    //   759: ldc -1.0
    //   761: invokevirtual m_21153_ : (F)V
    //   764: aload #7
    //   766: instanceof net/minecraft/world/entity/LivingEntity
    //   769: ifeq -> 788
    //   772: aload #7
    //   774: checkcast net/minecraft/world/entity/LivingEntity
    //   777: astore #27
    //   779: aload #27
    //   781: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   784: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   787: pop
    //   788: aload #7
    //   790: instanceof net/minecraft/world/entity/LivingEntity
    //   793: ifeq -> 818
    //   796: aload #7
    //   798: checkcast net/minecraft/world/entity/LivingEntity
    //   801: astore #27
    //   803: aload #27
    //   805: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   808: invokevirtual get : ()Ljava/lang/Object;
    //   811: checkcast net/minecraft/world/effect/MobEffect
    //   814: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   817: pop
    //   818: aload_0
    //   819: instanceof net/minecraft/world/level/Level
    //   822: ifeq -> 915
    //   825: aload_0
    //   826: checkcast net/minecraft/world/level/Level
    //   829: astore #27
    //   831: aload #27
    //   833: invokevirtual m_5776_ : ()Z
    //   836: ifne -> 880
    //   839: aload #27
    //   841: aconst_null
    //   842: dload_1
    //   843: dload_3
    //   844: dload #5
    //   846: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   849: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   852: new net/minecraft/resources/ResourceLocation
    //   855: dup
    //   856: ldc 'jujutsucraft:crush'
    //   858: invokespecial <init> : (Ljava/lang/String;)V
    //   861: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   866: checkcast net/minecraft/sounds/SoundEvent
    //   869: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   872: fconst_1
    //   873: fconst_1
    //   874: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   877: goto -> 915
    //   880: aload #27
    //   882: dload_1
    //   883: dload_3
    //   884: dload #5
    //   886: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   889: new net/minecraft/resources/ResourceLocation
    //   892: dup
    //   893: ldc 'jujutsucraft:crush'
    //   895: invokespecial <init> : (Ljava/lang/String;)V
    //   898: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   903: checkcast net/minecraft/sounds/SoundEvent
    //   906: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   909: fconst_1
    //   910: fconst_1
    //   911: iconst_0
    //   912: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   915: aload #7
    //   917: new net/minecraft/world/phys/Vec3
    //   920: dup
    //   921: dconst_0
    //   922: ldc2_w 2.0
    //   925: dconst_0
    //   926: invokespecial <init> : (DDD)V
    //   929: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   932: aload_0
    //   933: instanceof net/minecraft/server/level/ServerLevel
    //   936: ifeq -> 1021
    //   939: aload_0
    //   940: checkcast net/minecraft/server/level/ServerLevel
    //   943: astore #27
    //   945: aload #27
    //   947: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   950: aload #7
    //   952: invokevirtual m_20185_ : ()D
    //   955: aload #7
    //   957: invokevirtual m_20186_ : ()D
    //   960: aload #7
    //   962: invokevirtual m_20206_ : ()F
    //   965: f2d
    //   966: ldc2_w 0.5
    //   969: dmul
    //   970: dadd
    //   971: aload #7
    //   973: invokevirtual m_20189_ : ()D
    //   976: ldc2_w 15.0
    //   979: aload #7
    //   981: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   984: dmul
    //   985: d2i
    //   986: aload #7
    //   988: invokevirtual m_20205_ : ()F
    //   991: f2d
    //   992: ldc2_w 0.5
    //   995: dmul
    //   996: aload #7
    //   998: invokevirtual m_20206_ : ()F
    //   1001: f2d
    //   1002: ldc2_w 0.5
    //   1005: dmul
    //   1006: aload #7
    //   1008: invokevirtual m_20205_ : ()F
    //   1011: f2d
    //   1012: ldc2_w 0.5
    //   1015: dmul
    //   1016: dconst_1
    //   1017: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1020: pop
    //   1021: aload #7
    //   1023: instanceof net/minecraft/world/entity/Mob
    //   1026: ifeq -> 1044
    //   1029: aload #7
    //   1031: checkcast net/minecraft/world/entity/Mob
    //   1034: astore #24
    //   1036: aload #24
    //   1038: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1041: goto -> 1045
    //   1044: aconst_null
    //   1045: instanceof net/minecraft/world/entity/LivingEntity
    //   1048: ifeq -> 1770
    //   1051: aload #7
    //   1053: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1056: ldc_w 'cnt_x'
    //   1059: aload #7
    //   1061: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1064: ldc_w 'cnt_x'
    //   1067: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1070: dconst_1
    //   1071: dadd
    //   1072: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1075: aload #7
    //   1077: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1080: ldc_w 'cnt_x'
    //   1083: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1086: ldc2_w 10.0
    //   1089: dcmpl
    //   1090: ifle -> 1782
    //   1093: aload #7
    //   1095: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1098: ldc_w 'skill'
    //   1101: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1104: dconst_0
    //   1105: dcmpl
    //   1106: ifne -> 1782
    //   1109: aload #7
    //   1111: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1114: ldc_w 'cnt_x'
    //   1117: dconst_0
    //   1118: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1121: aload #7
    //   1123: instanceof net/mcreator/jujutsucraft/entity/DagonEntity
    //   1126: ifeq -> 1156
    //   1129: aload #7
    //   1131: checkcast net/mcreator/jujutsucraft/entity/DagonEntity
    //   1134: astore #25
    //   1136: aload #25
    //   1138: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1141: getstatic net/mcreator/jujutsucraft/entity/DagonEntity.DATA_form : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1144: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1147: checkcast java/lang/Integer
    //   1150: invokevirtual intValue : ()I
    //   1153: goto -> 1157
    //   1156: iconst_0
    //   1157: iconst_1
    //   1158: if_icmplt -> 1782
    //   1161: aload #7
    //   1163: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1166: ldc_w 'flag_domain'
    //   1169: aload #7
    //   1171: instanceof net/minecraft/world/entity/LivingEntity
    //   1174: ifeq -> 1192
    //   1177: aload #7
    //   1179: checkcast net/minecraft/world/entity/LivingEntity
    //   1182: astore #30
    //   1184: aload #30
    //   1186: invokevirtual m_21223_ : ()F
    //   1189: goto -> 1194
    //   1192: ldc -1.0
    //   1194: f2d
    //   1195: aload #7
    //   1197: instanceof net/minecraft/world/entity/LivingEntity
    //   1200: ifeq -> 1218
    //   1203: aload #7
    //   1205: checkcast net/minecraft/world/entity/LivingEntity
    //   1208: astore #29
    //   1210: aload #29
    //   1212: invokevirtual m_21233_ : ()F
    //   1215: goto -> 1220
    //   1218: ldc -1.0
    //   1220: f2d
    //   1221: ldc2_w 0.5
    //   1224: dmul
    //   1225: dcmpg
    //   1226: ifge -> 1347
    //   1229: aload #7
    //   1231: instanceof net/minecraft/world/entity/LivingEntity
    //   1234: ifeq -> 1269
    //   1237: aload #7
    //   1239: checkcast net/minecraft/world/entity/LivingEntity
    //   1242: astore #28
    //   1244: aload #28
    //   1246: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1249: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1252: ifeq -> 1269
    //   1255: aload #28
    //   1257: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1260: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1263: invokevirtual m_19564_ : ()I
    //   1266: goto -> 1270
    //   1269: iconst_0
    //   1270: bipush #10
    //   1272: isub
    //   1273: aload #7
    //   1275: instanceof net/minecraft/world/entity/Mob
    //   1278: ifeq -> 1296
    //   1281: aload #7
    //   1283: checkcast net/minecraft/world/entity/Mob
    //   1286: astore #27
    //   1288: aload #27
    //   1290: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1293: goto -> 1297
    //   1296: aconst_null
    //   1297: astore #31
    //   1299: aload #31
    //   1301: instanceof net/minecraft/world/entity/LivingEntity
    //   1304: ifeq -> 1339
    //   1307: aload #31
    //   1309: checkcast net/minecraft/world/entity/LivingEntity
    //   1312: astore #26
    //   1314: aload #26
    //   1316: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1319: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1322: ifeq -> 1339
    //   1325: aload #26
    //   1327: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1330: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1333: invokevirtual m_19564_ : ()I
    //   1336: goto -> 1340
    //   1339: iconst_0
    //   1340: if_icmpgt -> 1347
    //   1343: iconst_1
    //   1344: goto -> 1348
    //   1347: iconst_0
    //   1348: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1351: aload_0
    //   1352: dload_1
    //   1353: dload_3
    //   1354: dload #5
    //   1356: aload #7
    //   1358: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   1361: istore #9
    //   1363: aload #7
    //   1365: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1368: aload #7
    //   1370: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1373: ifeq -> 1400
    //   1376: invokestatic random : ()D
    //   1379: ldc2_w 0.3
    //   1382: dcmpl
    //   1383: ifgt -> 1405
    //   1386: aload #7
    //   1388: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1391: ldc_w 'UseCursedTechnique'
    //   1394: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1397: ifne -> 1405
    //   1400: iload #9
    //   1402: ifeq -> 1761
    //   1405: iload #9
    //   1407: ifeq -> 1435
    //   1410: ldc2_w 20.0
    //   1413: dstore #12
    //   1415: ldc2_w 20.0
    //   1418: dstore #10
    //   1420: aload #7
    //   1422: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1425: ldc_w 'flag_domain'
    //   1428: iconst_0
    //   1429: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1432: goto -> 1618
    //   1435: aload #7
    //   1437: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1440: dstore #14
    //   1442: iconst_0
    //   1443: istore #26
    //   1445: iload #26
    //   1447: sipush #256
    //   1450: if_icmpge -> 1618
    //   1453: invokestatic random : ()D
    //   1456: ldc2_w 20.0
    //   1459: dmul
    //   1460: invokestatic ceil : (D)D
    //   1463: invokestatic round : (D)J
    //   1466: l2d
    //   1467: dstore #10
    //   1469: dload #10
    //   1471: ldc2_w 5.0
    //   1474: dcmpl
    //   1475: ifne -> 1495
    //   1478: ldc2_w 50.0
    //   1481: dstore #12
    //   1483: dload #14
    //   1485: ldc2_w 16.0
    //   1488: dcmpl
    //   1489: ifle -> 1618
    //   1492: goto -> 1612
    //   1495: dload #10
    //   1497: ldc2_w 6.0
    //   1500: dcmpl
    //   1501: ifne -> 1521
    //   1504: ldc2_w 75.0
    //   1507: dstore #12
    //   1509: dload #14
    //   1511: ldc2_w 8.0
    //   1514: dcmpg
    //   1515: ifge -> 1618
    //   1518: goto -> 1612
    //   1521: dload #10
    //   1523: ldc2_w 7.0
    //   1526: dcmpl
    //   1527: ifne -> 1538
    //   1530: ldc2_w 75.0
    //   1533: dstore #12
    //   1535: goto -> 1618
    //   1538: dload #10
    //   1540: ldc2_w 9.0
    //   1543: dcmpl
    //   1544: ifne -> 1555
    //   1547: ldc2_w 125.0
    //   1550: dstore #12
    //   1552: goto -> 1618
    //   1555: dload #10
    //   1557: ldc2_w 10.0
    //   1560: dcmpl
    //   1561: ifne -> 1585
    //   1564: invokestatic random : ()D
    //   1567: ldc2_w 0.5
    //   1570: dcmpg
    //   1571: ifge -> 1577
    //   1574: goto -> 1612
    //   1577: ldc2_w 200.0
    //   1580: dstore #12
    //   1582: goto -> 1618
    //   1585: dload #10
    //   1587: ldc2_w 20.0
    //   1590: dcmpl
    //   1591: ifne -> 1612
    //   1594: ldc2_w 20.0
    //   1597: dstore #12
    //   1599: aload_0
    //   1600: dload_1
    //   1601: dload_3
    //   1602: dload #5
    //   1604: aload #7
    //   1606: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   1609: ifeq -> 1618
    //   1612: iinc #26, 1
    //   1615: goto -> 1445
    //   1618: aload #7
    //   1620: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1623: ldc_w 'skill'
    //   1626: ldc2_w 800.0
    //   1629: dload #10
    //   1631: dadd
    //   1632: invokestatic round : (D)J
    //   1635: l2d
    //   1636: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1639: aload #7
    //   1641: instanceof net/minecraft/world/entity/LivingEntity
    //   1644: ifeq -> 1693
    //   1647: aload #7
    //   1649: checkcast net/minecraft/world/entity/LivingEntity
    //   1652: astore #26
    //   1654: aload #26
    //   1656: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1659: invokevirtual m_5776_ : ()Z
    //   1662: ifne -> 1693
    //   1665: aload #26
    //   1667: new net/minecraft/world/effect/MobEffectInstance
    //   1670: dup
    //   1671: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1674: invokevirtual get : ()Ljava/lang/Object;
    //   1677: checkcast net/minecraft/world/effect/MobEffect
    //   1680: dload #12
    //   1682: d2i
    //   1683: iconst_0
    //   1684: iconst_0
    //   1685: iconst_0
    //   1686: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1689: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1692: pop
    //   1693: aload #7
    //   1695: instanceof net/minecraft/world/entity/LivingEntity
    //   1698: ifeq -> 1746
    //   1701: aload #7
    //   1703: checkcast net/minecraft/world/entity/LivingEntity
    //   1706: astore #26
    //   1708: aload #26
    //   1710: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1713: invokevirtual m_5776_ : ()Z
    //   1716: ifne -> 1746
    //   1719: aload #26
    //   1721: new net/minecraft/world/effect/MobEffectInstance
    //   1724: dup
    //   1725: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1728: invokevirtual get : ()Ljava/lang/Object;
    //   1731: checkcast net/minecraft/world/effect/MobEffect
    //   1734: ldc 2147483647
    //   1736: iconst_0
    //   1737: iconst_0
    //   1738: iconst_0
    //   1739: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1742: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1745: pop
    //   1746: aload #7
    //   1748: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1751: ldc_w 'UseCursedTechnique'
    //   1754: iconst_0
    //   1755: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1758: goto -> 1782
    //   1761: aload_0
    //   1762: aload #7
    //   1764: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1767: goto -> 1782
    //   1770: aload #7
    //   1772: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1775: ldc_w 'cnt_x'
    //   1778: dconst_0
    //   1779: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1782: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #25	-> 0
    //   #26	-> 5
    //   #27	-> 6
    //   #28	-> 9
    //   #29	-> 12
    //   #30	-> 15
    //   #31	-> 18
    //   #32	-> 21
    //   #33	-> 24
    //   #34	-> 27
    //   #35	-> 30
    //   #36	-> 33
    //   #37	-> 41
    //   #38	-> 81
    //   #39	-> 91
    //   #40	-> 97
    //   #41	-> 112
    //   #42	-> 121
    //   #43	-> 147
    //   #44	-> 173
    //   #47	-> 195
    //   #48	-> 221
    //   #49	-> 247
    //   #51	-> 268
    //   #52	-> 294
    //   #53	-> 320
    //   #55	-> 341
    //   #56	-> 367
    //   #57	-> 393
    //   #59	-> 414
    //   #60	-> 453
    //   #61	-> 530
    //   #62	-> 545
    //   #63	-> 560
    //   #64	-> 575
    //   #65	-> 582
    //   #66	-> 632
    //   #67	-> 661
    //   #68	-> 669
    //   #67	-> 716
    //   #69	-> 719
    //   #70	-> 734
    //   #71	-> 764
    //   #72	-> 779
    //   #73	-> 788
    //   #74	-> 803
    //   #75	-> 818
    //   #76	-> 831
    //   #77	-> 839
    //   #79	-> 880
    //   #82	-> 915
    //   #83	-> 932
    //   #84	-> 945
    //   #85	-> 998
    //   #84	-> 1017
    //   #88	-> 1021
    //   #89	-> 1051
    //   #90	-> 1075
    //   #91	-> 1109
    //   #92	-> 1121
    //   #93	-> 1161
    //   #94	-> 1169
    //   #95	-> 1229
    //   #96	-> 1273
    //   #97	-> 1325
    //   #98	-> 1339
    //   #93	-> 1348
    //   #99	-> 1351
    //   #100	-> 1363
    //   #101	-> 1368
    //   #102	-> 1405
    //   #103	-> 1410
    //   #104	-> 1415
    //   #105	-> 1420
    //   #107	-> 1435
    //   #108	-> 1442
    //   #109	-> 1453
    //   #110	-> 1469
    //   #111	-> 1478
    //   #112	-> 1483
    //   #113	-> 1492
    //   #115	-> 1495
    //   #116	-> 1504
    //   #117	-> 1509
    //   #118	-> 1518
    //   #120	-> 1521
    //   #121	-> 1530
    //   #122	-> 1538
    //   #123	-> 1547
    //   #124	-> 1555
    //   #125	-> 1564
    //   #126	-> 1574
    //   #128	-> 1577
    //   #129	-> 1585
    //   #130	-> 1594
    //   #131	-> 1599
    //   #108	-> 1612
    //   #140	-> 1618
    //   #141	-> 1639
    //   #142	-> 1665
    //   #143	-> 1693
    //   #144	-> 1719
    //   #145	-> 1746
    //   #147	-> 1761
    //   #152	-> 1770
    //   #155	-> 1782
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   56	20	24	_datEntI	Lnet/mcreator/jujutsucraft/entity/DagonEntity;
    //   112	9	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   136	11	25	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   162	33	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   210	11	24	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   236	32	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   283	11	24	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   309	32	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   356	11	24	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
    //   382	32	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   429	20	24	_datEntI	Lnet/mcreator/jujutsucraft/entity/DagonEntity;
    //   468	8	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   494	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   545	15	27	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/DagonEntity;
    //   575	7	27	animatable	Lnet/mcreator/jujutsucraft/entity/DagonEntity;
    //   597	28	27	_livingEntity17	Lnet/minecraft/world/entity/LivingEntity;
    //   684	28	28	_livingEntity18	Lnet/minecraft/world/entity/LivingEntity;
    //   647	72	27	_livingEntity19	Lnet/minecraft/world/entity/LivingEntity;
    //   751	8	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   734	30	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   779	9	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   803	15	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   831	84	27	_level	Lnet/minecraft/world/level/Level;
    //   945	76	27	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1036	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1136	20	25	_datEntI	Lnet/mcreator/jujutsucraft/entity/DagonEntity;
    //   1184	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1210	8	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1244	25	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1288	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1314	25	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1445	173	26	index0	I
    //   1654	39	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1708	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1783	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1783	1	x	D
    //   0	1783	3	y	D
    //   0	1783	5	z	D
    //   0	1783	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1774	8	infinity	Z
    //   12	1771	9	domain	Z
    //   15	1768	10	rnd	D
    //   18	1765	12	tick	D
    //   21	1762	14	distance	D
    //   24	1759	16	level	D
    //   27	1756	18	health	D
    //   30	1753	20	CNT6	D
    //   33	1750	22	dis	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIDagonProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */