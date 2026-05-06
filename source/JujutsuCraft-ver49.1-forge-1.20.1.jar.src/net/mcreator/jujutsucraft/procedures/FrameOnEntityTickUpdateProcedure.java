package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class FrameOnEntityTickUpdateProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: aconst_null
    //   13: astore #12
    //   15: aload #7
    //   17: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   20: dstore #10
    //   22: aload #7
    //   24: invokevirtual m_20186_ : ()D
    //   27: aload #7
    //   29: invokevirtual m_20206_ : ()F
    //   32: f2d
    //   33: ldc2_w 0.5
    //   36: dmul
    //   37: dadd
    //   38: dstore #8
    //   40: aload #7
    //   42: invokevirtual m_6084_ : ()Z
    //   45: ifeq -> 910
    //   48: aload #7
    //   50: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   53: ldc 'cnt1'
    //   55: aload #7
    //   57: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   60: ldc 'cnt1'
    //   62: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   65: dconst_1
    //   66: dadd
    //   67: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   70: aload #7
    //   72: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   75: ldc 'NameRanged_ranged_keep'
    //   77: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   80: dconst_0
    //   81: dcmpl
    //   82: ifne -> 819
    //   85: aload #7
    //   87: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   90: ldc 'NameRanged_ranged'
    //   92: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   95: dconst_0
    //   96: dcmpl
    //   97: ifeq -> 819
    //   100: aload_0
    //   101: aload #7
    //   103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   106: ldc 'FREEZE_UUID'
    //   108: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   111: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   114: astore #12
    //   116: aload #12
    //   118: instanceof net/minecraft/world/entity/LivingEntity
    //   121: ifeq -> 819
    //   124: aload #12
    //   126: invokevirtual m_20147_ : ()Z
    //   129: ifne -> 819
    //   132: aload #12
    //   134: instanceof net/minecraft/world/entity/LivingEntity
    //   137: ifeq -> 180
    //   140: aload #12
    //   142: checkcast net/minecraft/world/entity/LivingEntity
    //   145: astore #13
    //   147: aload #13
    //   149: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   152: invokevirtual m_5776_ : ()Z
    //   155: ifne -> 180
    //   158: aload #13
    //   160: new net/minecraft/world/effect/MobEffectInstance
    //   163: dup
    //   164: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   167: bipush #10
    //   169: bipush #20
    //   171: iconst_0
    //   172: iconst_0
    //   173: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   176: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   179: pop
    //   180: aload #12
    //   182: instanceof net/minecraft/world/entity/LivingEntity
    //   185: ifeq -> 228
    //   188: aload #12
    //   190: checkcast net/minecraft/world/entity/LivingEntity
    //   193: astore #13
    //   195: aload #13
    //   197: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   200: invokevirtual m_5776_ : ()Z
    //   203: ifne -> 228
    //   206: aload #13
    //   208: new net/minecraft/world/effect/MobEffectInstance
    //   211: dup
    //   212: getstatic net/minecraft/world/effect/MobEffects.f_19599_ : Lnet/minecraft/world/effect/MobEffect;
    //   215: bipush #10
    //   217: bipush #20
    //   219: iconst_0
    //   220: iconst_0
    //   221: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   224: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   227: pop
    //   228: aload #12
    //   230: instanceof net/minecraft/world/entity/LivingEntity
    //   233: ifeq -> 281
    //   236: aload #12
    //   238: checkcast net/minecraft/world/entity/LivingEntity
    //   241: astore #13
    //   243: aload #13
    //   245: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   248: invokevirtual m_5776_ : ()Z
    //   251: ifne -> 281
    //   254: aload #13
    //   256: new net/minecraft/world/effect/MobEffectInstance
    //   259: dup
    //   260: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   263: invokevirtual get : ()Ljava/lang/Object;
    //   266: checkcast net/minecraft/world/effect/MobEffect
    //   269: bipush #10
    //   271: iconst_1
    //   272: iconst_0
    //   273: iconst_0
    //   274: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   277: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   280: pop
    //   281: aload #12
    //   283: instanceof net/minecraft/world/entity/LivingEntity
    //   286: ifeq -> 334
    //   289: aload #12
    //   291: checkcast net/minecraft/world/entity/LivingEntity
    //   294: astore #13
    //   296: aload #13
    //   298: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   301: invokevirtual m_5776_ : ()Z
    //   304: ifne -> 334
    //   307: aload #13
    //   309: new net/minecraft/world/effect/MobEffectInstance
    //   312: dup
    //   313: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   316: invokevirtual get : ()Ljava/lang/Object;
    //   319: checkcast net/minecraft/world/effect/MobEffect
    //   322: bipush #10
    //   324: iconst_1
    //   325: iconst_0
    //   326: iconst_0
    //   327: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   330: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   333: pop
    //   334: aload #12
    //   336: instanceof net/minecraft/world/entity/LivingEntity
    //   339: ifeq -> 386
    //   342: aload #12
    //   344: checkcast net/minecraft/world/entity/LivingEntity
    //   347: astore #13
    //   349: aload #13
    //   351: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   354: invokevirtual m_5776_ : ()Z
    //   357: ifne -> 386
    //   360: aload #13
    //   362: new net/minecraft/world/effect/MobEffectInstance
    //   365: dup
    //   366: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SCALE_CHANGE : Lnet/minecraftforge/registries/RegistryObject;
    //   369: invokevirtual get : ()Ljava/lang/Object;
    //   372: checkcast net/minecraft/world/effect/MobEffect
    //   375: iconst_3
    //   376: iconst_0
    //   377: iconst_0
    //   378: iconst_0
    //   379: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   382: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   385: pop
    //   386: aload #12
    //   388: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   391: ldc 'select'
    //   393: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   396: dconst_0
    //   397: dcmpl
    //   398: ifne -> 611
    //   401: aload #12
    //   403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   406: ldc 'skill'
    //   408: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   411: ldc2_w -1000.0
    //   414: dcmpl
    //   415: ifle -> 611
    //   418: aload #12
    //   420: instanceof net/minecraft/world/entity/LivingEntity
    //   423: ifeq -> 450
    //   426: aload #12
    //   428: checkcast net/minecraft/world/entity/LivingEntity
    //   431: astore #13
    //   433: aload #13
    //   435: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   438: invokevirtual get : ()Ljava/lang/Object;
    //   441: checkcast net/minecraft/world/effect/MobEffect
    //   444: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   447: ifne -> 515
    //   450: aload #12
    //   452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   455: ldc 'skill'
    //   457: ldc2_w -1000.0
    //   460: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   463: aload #12
    //   465: instanceof net/minecraft/world/entity/LivingEntity
    //   468: ifeq -> 515
    //   471: aload #12
    //   473: checkcast net/minecraft/world/entity/LivingEntity
    //   476: astore #14
    //   478: aload #14
    //   480: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   483: invokevirtual m_5776_ : ()Z
    //   486: ifne -> 515
    //   489: aload #14
    //   491: new net/minecraft/world/effect/MobEffectInstance
    //   494: dup
    //   495: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   498: invokevirtual get : ()Ljava/lang/Object;
    //   501: checkcast net/minecraft/world/effect/MobEffect
    //   504: iconst_1
    //   505: iconst_0
    //   506: iconst_0
    //   507: iconst_0
    //   508: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   511: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   514: pop
    //   515: aload #12
    //   517: instanceof net/minecraft/world/entity/LivingEntity
    //   520: ifeq -> 545
    //   523: aload #12
    //   525: checkcast net/minecraft/world/entity/LivingEntity
    //   528: astore #13
    //   530: aload #13
    //   532: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   535: invokevirtual get : ()Ljava/lang/Object;
    //   538: checkcast net/minecraft/world/effect/MobEffect
    //   541: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   544: pop
    //   545: aload #12
    //   547: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   550: ldc 'skill'
    //   552: ldc2_w -1000.0
    //   555: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   558: aload #12
    //   560: instanceof net/minecraft/world/entity/LivingEntity
    //   563: ifeq -> 611
    //   566: aload #12
    //   568: checkcast net/minecraft/world/entity/LivingEntity
    //   571: astore #13
    //   573: aload #13
    //   575: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   578: invokevirtual m_5776_ : ()Z
    //   581: ifne -> 611
    //   584: aload #13
    //   586: new net/minecraft/world/effect/MobEffectInstance
    //   589: dup
    //   590: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   593: invokevirtual get : ()Ljava/lang/Object;
    //   596: checkcast net/minecraft/world/effect/MobEffect
    //   599: bipush #20
    //   601: iconst_0
    //   602: iconst_0
    //   603: iconst_0
    //   604: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   607: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   610: pop
    //   611: aload #12
    //   613: astore #13
    //   615: aload #13
    //   617: aload #7
    //   619: invokevirtual m_20185_ : ()D
    //   622: aload #7
    //   624: invokevirtual m_20186_ : ()D
    //   627: aload #7
    //   629: invokevirtual m_20206_ : ()F
    //   632: f2d
    //   633: ldc2_w 0.25
    //   636: dmul
    //   637: dadd
    //   638: aload #7
    //   640: invokevirtual m_20189_ : ()D
    //   643: invokevirtual m_6021_ : (DDD)V
    //   646: aload #13
    //   648: instanceof net/minecraft/server/level/ServerPlayer
    //   651: ifeq -> 705
    //   654: aload #13
    //   656: checkcast net/minecraft/server/level/ServerPlayer
    //   659: astore #14
    //   661: aload #14
    //   663: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   666: aload #7
    //   668: invokevirtual m_20185_ : ()D
    //   671: aload #7
    //   673: invokevirtual m_20186_ : ()D
    //   676: aload #7
    //   678: invokevirtual m_20206_ : ()F
    //   681: f2d
    //   682: ldc2_w 0.25
    //   685: dmul
    //   686: dadd
    //   687: aload #7
    //   689: invokevirtual m_20189_ : ()D
    //   692: aload #13
    //   694: invokevirtual m_146908_ : ()F
    //   697: aload #13
    //   699: invokevirtual m_146909_ : ()F
    //   702: invokevirtual m_9774_ : (DDDFF)V
    //   705: aload #12
    //   707: astore #13
    //   709: aload #13
    //   711: aload #7
    //   713: invokevirtual m_146908_ : ()F
    //   716: invokevirtual m_146922_ : (F)V
    //   719: aload #13
    //   721: aload #7
    //   723: invokevirtual m_146909_ : ()F
    //   726: invokevirtual m_146926_ : (F)V
    //   729: aload #13
    //   731: aload #13
    //   733: invokevirtual m_146908_ : ()F
    //   736: invokevirtual m_5618_ : (F)V
    //   739: aload #13
    //   741: aload #13
    //   743: invokevirtual m_146908_ : ()F
    //   746: invokevirtual m_5616_ : (F)V
    //   749: aload #13
    //   751: aload #13
    //   753: invokevirtual m_146908_ : ()F
    //   756: putfield f_19859_ : F
    //   759: aload #13
    //   761: aload #13
    //   763: invokevirtual m_146909_ : ()F
    //   766: putfield f_19860_ : F
    //   769: aload #13
    //   771: instanceof net/minecraft/world/entity/LivingEntity
    //   774: ifeq -> 804
    //   777: aload #13
    //   779: checkcast net/minecraft/world/entity/LivingEntity
    //   782: astore #14
    //   784: aload #14
    //   786: aload #14
    //   788: invokevirtual m_146908_ : ()F
    //   791: putfield f_20884_ : F
    //   794: aload #14
    //   796: aload #14
    //   798: invokevirtual m_146908_ : ()F
    //   801: putfield f_20886_ : F
    //   804: aload #12
    //   806: new net/minecraft/world/phys/Vec3
    //   809: dup
    //   810: dconst_0
    //   811: dconst_0
    //   812: dconst_0
    //   813: invokespecial <init> : (DDD)V
    //   816: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   819: aload #7
    //   821: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   824: ldc 'cnt1'
    //   826: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   829: ldc2_w 20.0
    //   832: dcmpl
    //   833: iflt -> 1785
    //   836: aload #7
    //   838: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   841: ldc 'NameRanged_ranged_keep'
    //   843: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   846: dconst_0
    //   847: dcmpl
    //   848: ifeq -> 891
    //   851: aload #7
    //   853: new net/minecraft/world/damagesource/DamageSource
    //   856: dup
    //   857: aload_0
    //   858: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
    //   863: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   866: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
    //   871: getstatic net/minecraft/world/damagesource/DamageTypes.f_286979_ : Lnet/minecraft/resources/ResourceKey;
    //   874: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
    //   879: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
    //   882: ldc 99999.0
    //   884: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
    //   887: pop
    //   888: goto -> 1785
    //   891: aload #7
    //   893: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   896: invokevirtual m_5776_ : ()Z
    //   899: ifne -> 1785
    //   902: aload #7
    //   904: invokevirtual m_146870_ : ()V
    //   907: goto -> 1785
    //   910: aload #7
    //   912: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   915: ldc 'cnt_die'
    //   917: aload #7
    //   919: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   922: ldc 'cnt_die'
    //   924: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   927: dconst_1
    //   928: dadd
    //   929: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   932: aload #7
    //   934: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   937: ldc 'cnt_die'
    //   939: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   942: dconst_1
    //   943: dcmpg
    //   944: ifgt -> 1252
    //   947: aload_0
    //   948: sipush #2001
    //   951: dload_1
    //   952: dload_3
    //   953: aload #7
    //   955: invokevirtual m_20206_ : ()F
    //   958: fconst_0
    //   959: fmul
    //   960: f2d
    //   961: dadd
    //   962: dload #5
    //   964: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   967: getstatic net/minecraft/world/level/block/Blocks.f_50058_ : Lnet/minecraft/world/level/block/Block;
    //   970: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   973: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   976: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   981: aload_0
    //   982: sipush #2001
    //   985: dload_1
    //   986: dload_3
    //   987: aload #7
    //   989: invokevirtual m_20206_ : ()F
    //   992: f2d
    //   993: ldc2_w 0.5
    //   996: dmul
    //   997: dadd
    //   998: dload #5
    //   1000: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1003: getstatic net/minecraft/world/level/block/Blocks.f_50058_ : Lnet/minecraft/world/level/block/Block;
    //   1006: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   1009: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   1012: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   1017: aload_0
    //   1018: sipush #2001
    //   1021: dload_1
    //   1022: dload_3
    //   1023: aload #7
    //   1025: invokevirtual m_20206_ : ()F
    //   1028: fconst_1
    //   1029: fmul
    //   1030: f2d
    //   1031: dadd
    //   1032: dload #5
    //   1034: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1037: getstatic net/minecraft/world/level/block/Blocks.f_50058_ : Lnet/minecraft/world/level/block/Block;
    //   1040: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   1043: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   1046: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   1051: aload_0
    //   1052: instanceof net/minecraft/world/level/Level
    //   1055: ifeq -> 1160
    //   1058: aload_0
    //   1059: checkcast net/minecraft/world/level/Level
    //   1062: astore #13
    //   1064: aload #13
    //   1066: invokevirtual m_5776_ : ()Z
    //   1069: ifne -> 1119
    //   1072: aload #13
    //   1074: aconst_null
    //   1075: dload_1
    //   1076: dload #8
    //   1078: dload #5
    //   1080: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1083: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1086: new net/minecraft/resources/ResourceLocation
    //   1089: dup
    //   1090: ldc_w 'jujutsucraft:glass_crash'
    //   1093: invokespecial <init> : (Ljava/lang/String;)V
    //   1096: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1101: checkcast net/minecraft/sounds/SoundEvent
    //   1104: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1107: ldc_w 0.5
    //   1110: ldc_w 1.25
    //   1113: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1116: goto -> 1160
    //   1119: aload #13
    //   1121: dload_1
    //   1122: dload #8
    //   1124: dload #5
    //   1126: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1129: new net/minecraft/resources/ResourceLocation
    //   1132: dup
    //   1133: ldc_w 'jujutsucraft:glass_crash'
    //   1136: invokespecial <init> : (Ljava/lang/String;)V
    //   1139: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1144: checkcast net/minecraft/sounds/SoundEvent
    //   1147: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1150: ldc_w 0.5
    //   1153: ldc_w 1.25
    //   1156: iconst_0
    //   1157: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1160: aload_0
    //   1161: instanceof net/minecraft/server/level/ServerLevel
    //   1164: ifeq -> 1221
    //   1167: aload_0
    //   1168: checkcast net/minecraft/server/level/ServerLevel
    //   1171: astore #13
    //   1173: aload #13
    //   1175: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BROKEN_GLASS_SMALL : Lnet/minecraftforge/registries/RegistryObject;
    //   1178: invokevirtual get : ()Ljava/lang/Object;
    //   1181: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1184: dload_1
    //   1185: dload #8
    //   1187: dload #5
    //   1189: ldc2_w 20.0
    //   1192: dload #10
    //   1194: dmul
    //   1195: d2i
    //   1196: ldc2_w 0.2
    //   1199: dload #10
    //   1201: dmul
    //   1202: ldc2_w 0.2
    //   1205: dload #10
    //   1207: dmul
    //   1208: ldc2_w 0.2
    //   1211: dload #10
    //   1213: dmul
    //   1214: ldc2_w 0.25
    //   1217: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1220: pop
    //   1221: aload #7
    //   1223: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1226: ldc 'NameRanged_ranged_keep'
    //   1228: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1231: dconst_0
    //   1232: dcmpl
    //   1233: ifne -> 1252
    //   1236: aload #7
    //   1238: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1241: invokevirtual m_5776_ : ()Z
    //   1244: ifne -> 1252
    //   1247: aload #7
    //   1249: invokevirtual m_146870_ : ()V
    //   1252: aload #7
    //   1254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1257: ldc 'NameRanged_ranged_keep'
    //   1259: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1262: dconst_0
    //   1263: dcmpl
    //   1264: ifeq -> 1785
    //   1267: aload #7
    //   1269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1272: ldc 'cnt_die'
    //   1274: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1277: ldc2_w 2.0
    //   1280: dcmpg
    //   1281: ifgt -> 1426
    //   1284: aload_0
    //   1285: instanceof net/minecraft/world/level/Level
    //   1288: ifeq -> 1321
    //   1291: aload_0
    //   1292: checkcast net/minecraft/world/level/Level
    //   1295: astore #13
    //   1297: aload #13
    //   1299: invokevirtual m_5776_ : ()Z
    //   1302: ifne -> 1321
    //   1305: aload #13
    //   1307: aconst_null
    //   1308: dload_1
    //   1309: dload #8
    //   1311: dload #5
    //   1313: fconst_0
    //   1314: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1317: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1320: pop
    //   1321: aload_0
    //   1322: instanceof net/minecraft/world/level/Level
    //   1325: ifeq -> 1426
    //   1328: aload_0
    //   1329: checkcast net/minecraft/world/level/Level
    //   1332: astore #13
    //   1334: aload #13
    //   1336: invokevirtual m_5776_ : ()Z
    //   1339: ifne -> 1387
    //   1342: aload #13
    //   1344: aconst_null
    //   1345: dload_1
    //   1346: dload #8
    //   1348: dload #5
    //   1350: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1353: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1356: new net/minecraft/resources/ResourceLocation
    //   1359: dup
    //   1360: ldc_w 'entity.firework_rocket.blast'
    //   1363: invokespecial <init> : (Ljava/lang/String;)V
    //   1366: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1371: checkcast net/minecraft/sounds/SoundEvent
    //   1374: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1377: fconst_2
    //   1378: ldc_w 1.25
    //   1381: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1384: goto -> 1426
    //   1387: aload #13
    //   1389: dload_1
    //   1390: dload #8
    //   1392: dload #5
    //   1394: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1397: new net/minecraft/resources/ResourceLocation
    //   1400: dup
    //   1401: ldc_w 'entity.firework_rocket.blast'
    //   1404: invokespecial <init> : (Ljava/lang/String;)V
    //   1407: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1412: checkcast net/minecraft/sounds/SoundEvent
    //   1415: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1418: fconst_2
    //   1419: ldc_w 1.25
    //   1422: iconst_0
    //   1423: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1426: aload #7
    //   1428: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1431: ldc_w 'OWNER_UUID'
    //   1434: aload #7
    //   1436: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1439: ldc_w 'OWNER_UUID_keep'
    //   1442: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1445: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1448: aload #7
    //   1450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1453: ldc 'NameRanged_ranged'
    //   1455: aload #7
    //   1457: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1460: ldc 'NameRanged_ranged_keep'
    //   1462: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1465: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1468: aload #7
    //   1470: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1473: ldc_w 'friend_num'
    //   1476: aload #7
    //   1478: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1481: ldc_w 'friend_num_keep'
    //   1484: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1487: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1490: aload #7
    //   1492: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1495: ldc_w 'Damage'
    //   1498: ldc2_w 15.0
    //   1501: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1504: aload #7
    //   1506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1509: ldc_w 'Range'
    //   1512: ldc2_w 12.0
    //   1515: dload #10
    //   1517: dmul
    //   1518: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1521: aload #7
    //   1523: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1526: ldc_w 'knockback'
    //   1529: ldc2_w 1.5
    //   1532: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1535: aload_0
    //   1536: dload_1
    //   1537: dload #8
    //   1539: dload #5
    //   1541: aload #7
    //   1543: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1546: aload #7
    //   1548: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1551: ldc_w 'BlockRange'
    //   1554: ldc2_w 8.0
    //   1557: dload #10
    //   1559: dmul
    //   1560: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1563: aload #7
    //   1565: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1568: ldc_w 'BlockDamage'
    //   1571: ldc2_w 0.33
    //   1574: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1577: aload #7
    //   1579: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1582: ldc_w 'noParticle'
    //   1585: iconst_1
    //   1586: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1589: aload_0
    //   1590: dload_1
    //   1591: dload #8
    //   1593: dload #5
    //   1595: aload #7
    //   1597: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1600: aload #7
    //   1602: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1605: ldc_w 'Range'
    //   1608: ldc2_w 12.0
    //   1611: dload #10
    //   1613: dmul
    //   1614: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1617: aload #7
    //   1619: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1622: ldc_w 'knockback'
    //   1625: ldc2_w 1.5
    //   1628: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1631: aload_0
    //   1632: dload_1
    //   1633: dload #8
    //   1635: dload #5
    //   1637: aload #7
    //   1639: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1642: aload_0
    //   1643: instanceof net/minecraft/server/level/ServerLevel
    //   1646: ifeq -> 1697
    //   1649: aload_0
    //   1650: checkcast net/minecraft/server/level/ServerLevel
    //   1653: astore #13
    //   1655: aload #13
    //   1657: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1660: dload_1
    //   1661: dload #8
    //   1663: dload #5
    //   1665: ldc2_w 10.0
    //   1668: dload #10
    //   1670: dmul
    //   1671: d2i
    //   1672: ldc2_w 0.2
    //   1675: dload #10
    //   1677: dmul
    //   1678: ldc2_w 0.2
    //   1681: dload #10
    //   1683: dmul
    //   1684: ldc2_w 0.2
    //   1687: dload #10
    //   1689: dmul
    //   1690: ldc2_w 0.5
    //   1693: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1696: pop
    //   1697: aload_0
    //   1698: instanceof net/minecraft/server/level/ServerLevel
    //   1701: ifeq -> 1752
    //   1704: aload_0
    //   1705: checkcast net/minecraft/server/level/ServerLevel
    //   1708: astore #13
    //   1710: aload #13
    //   1712: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1715: dload_1
    //   1716: dload #8
    //   1718: dload #5
    //   1720: ldc2_w 10.0
    //   1723: dload #10
    //   1725: dmul
    //   1726: d2i
    //   1727: ldc2_w 1.5
    //   1730: dload #10
    //   1732: dmul
    //   1733: ldc2_w 1.5
    //   1736: dload #10
    //   1738: dmul
    //   1739: ldc2_w 1.5
    //   1742: dload #10
    //   1744: dmul
    //   1745: ldc2_w 0.5
    //   1748: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1751: pop
    //   1752: aload #7
    //   1754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1757: ldc 'cnt_die'
    //   1759: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1762: ldc2_w 5.0
    //   1765: dcmpl
    //   1766: iflt -> 1785
    //   1769: aload #7
    //   1771: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1774: invokevirtual m_5776_ : ()Z
    //   1777: ifne -> 1785
    //   1780: aload #7
    //   1782: invokevirtual m_146870_ : ()V
    //   1785: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 5
    //   #32	-> 6
    //   #33	-> 9
    //   #34	-> 12
    //   #35	-> 15
    //   #36	-> 22
    //   #37	-> 40
    //   #38	-> 48
    //   #39	-> 70
    //   #40	-> 85
    //   #41	-> 100
    //   #42	-> 116
    //   #43	-> 124
    //   #44	-> 132
    //   #45	-> 158
    //   #46	-> 180
    //   #47	-> 206
    //   #48	-> 228
    //   #49	-> 254
    //   #50	-> 281
    //   #51	-> 307
    //   #52	-> 334
    //   #53	-> 360
    //   #54	-> 386
    //   #55	-> 401
    //   #56	-> 418
    //   #57	-> 450
    //   #58	-> 463
    //   #59	-> 489
    //   #61	-> 515
    //   #62	-> 530
    //   #63	-> 545
    //   #64	-> 558
    //   #65	-> 584
    //   #69	-> 611
    //   #70	-> 615
    //   #71	-> 646
    //   #72	-> 661
    //   #75	-> 705
    //   #76	-> 709
    //   #77	-> 719
    //   #78	-> 729
    //   #79	-> 739
    //   #80	-> 749
    //   #81	-> 759
    //   #82	-> 769
    //   #83	-> 784
    //   #84	-> 794
    //   #87	-> 804
    //   #92	-> 819
    //   #93	-> 836
    //   #94	-> 851
    //   #96	-> 891
    //   #97	-> 902
    //   #101	-> 910
    //   #102	-> 932
    //   #103	-> 947
    //   #104	-> 981
    //   #105	-> 1017
    //   #106	-> 1051
    //   #107	-> 1064
    //   #108	-> 1072
    //   #110	-> 1119
    //   #113	-> 1160
    //   #114	-> 1173
    //   #115	-> 1221
    //   #116	-> 1236
    //   #117	-> 1247
    //   #120	-> 1252
    //   #121	-> 1267
    //   #122	-> 1284
    //   #123	-> 1305
    //   #124	-> 1321
    //   #125	-> 1334
    //   #126	-> 1342
    //   #128	-> 1387
    //   #132	-> 1426
    //   #133	-> 1448
    //   #134	-> 1468
    //   #135	-> 1490
    //   #136	-> 1504
    //   #137	-> 1521
    //   #138	-> 1535
    //   #139	-> 1546
    //   #140	-> 1563
    //   #141	-> 1577
    //   #142	-> 1589
    //   #143	-> 1600
    //   #144	-> 1617
    //   #145	-> 1631
    //   #146	-> 1642
    //   #147	-> 1655
    //   #148	-> 1697
    //   #149	-> 1710
    //   #150	-> 1752
    //   #151	-> 1769
    //   #152	-> 1780
    //   #156	-> 1785
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   147	33	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   195	33	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   243	38	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   296	38	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   349	37	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   433	17	13	_livEnt18	Lnet/minecraft/world/entity/LivingEntity;
    //   478	37	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   530	15	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   573	38	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   661	44	14	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   615	90	13	_ent	Lnet/minecraft/world/entity/Entity;
    //   784	20	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   709	95	13	_ent	Lnet/minecraft/world/entity/Entity;
    //   1064	96	13	_level	Lnet/minecraft/world/level/Level;
    //   1173	48	13	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1297	24	13	_level	Lnet/minecraft/world/level/Level;
    //   1334	92	13	_level	Lnet/minecraft/world/level/Level;
    //   1655	42	13	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1710	42	13	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	1786	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1786	1	x	D
    //   0	1786	3	y	D
    //   0	1786	5	z	D
    //   0	1786	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1777	8	y_pos	D
    //   12	1774	10	entity_size	D
    //   15	1771	12	entity_target	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\FrameOnEntityTickUpdateProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */