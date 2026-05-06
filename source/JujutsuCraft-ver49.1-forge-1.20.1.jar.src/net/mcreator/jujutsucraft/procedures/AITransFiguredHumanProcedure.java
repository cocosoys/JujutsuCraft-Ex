package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AITransFiguredHumanProcedure {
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
    //   18: dconst_0
    //   19: dstore #16
    //   21: aload #7
    //   23: invokevirtual m_6084_ : ()Z
    //   26: ifeq -> 623
    //   29: aload #7
    //   31: instanceof net/minecraft/world/entity/LivingEntity
    //   34: ifeq -> 83
    //   37: aload #7
    //   39: checkcast net/minecraft/world/entity/LivingEntity
    //   42: astore #18
    //   44: aload #18
    //   46: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   49: invokevirtual m_5776_ : ()Z
    //   52: ifne -> 83
    //   55: aload #18
    //   57: new net/minecraft/world/effect/MobEffectInstance
    //   60: dup
    //   61: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   64: invokevirtual get : ()Ljava/lang/Object;
    //   67: checkcast net/minecraft/world/effect/MobEffect
    //   70: bipush #20
    //   72: bipush #9
    //   74: iconst_0
    //   75: iconst_0
    //   76: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   79: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   82: pop
    //   83: aload_0
    //   84: dload_1
    //   85: dload_3
    //   86: dload #5
    //   88: aload #7
    //   90: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   93: aload #7
    //   95: instanceof net/minecraft/world/entity/LivingEntity
    //   98: ifeq -> 125
    //   101: aload #7
    //   103: checkcast net/minecraft/world/entity/LivingEntity
    //   106: astore #18
    //   108: aload #18
    //   110: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   113: invokevirtual get : ()Ljava/lang/Object;
    //   116: checkcast net/minecraft/world/effect/MobEffect
    //   119: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   122: ifne -> 149
    //   125: aload #7
    //   127: instanceof net/minecraft/world/entity/LivingEntity
    //   130: ifeq -> 149
    //   133: aload #7
    //   135: checkcast net/minecraft/world/entity/LivingEntity
    //   138: astore #19
    //   140: aload #19
    //   142: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   145: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   148: pop
    //   149: aload #7
    //   151: instanceof net/minecraft/world/entity/LivingEntity
    //   154: ifeq -> 189
    //   157: aload #7
    //   159: checkcast net/minecraft/world/entity/LivingEntity
    //   162: astore #18
    //   164: aload #18
    //   166: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   169: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   172: ifeq -> 189
    //   175: aload #18
    //   177: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   180: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   183: invokevirtual m_19564_ : ()I
    //   186: goto -> 190
    //   189: iconst_0
    //   190: iconst_3
    //   191: if_icmpge -> 241
    //   194: aload #7
    //   196: instanceof net/minecraft/world/entity/LivingEntity
    //   199: ifeq -> 241
    //   202: aload #7
    //   204: checkcast net/minecraft/world/entity/LivingEntity
    //   207: astore #19
    //   209: aload #19
    //   211: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   214: invokevirtual m_5776_ : ()Z
    //   217: ifne -> 241
    //   220: aload #19
    //   222: new net/minecraft/world/effect/MobEffectInstance
    //   225: dup
    //   226: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   229: ldc 2147483647
    //   231: iconst_3
    //   232: iconst_0
    //   233: iconst_0
    //   234: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   237: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   240: pop
    //   241: aload #7
    //   243: instanceof net/minecraft/world/entity/LivingEntity
    //   246: ifeq -> 267
    //   249: aload #7
    //   251: checkcast net/minecraft/world/entity/LivingEntity
    //   254: astore #18
    //   256: aload #18
    //   258: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   261: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   264: ifne -> 314
    //   267: aload #7
    //   269: instanceof net/minecraft/world/entity/LivingEntity
    //   272: ifeq -> 314
    //   275: aload #7
    //   277: checkcast net/minecraft/world/entity/LivingEntity
    //   280: astore #19
    //   282: aload #19
    //   284: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   287: invokevirtual m_5776_ : ()Z
    //   290: ifne -> 314
    //   293: aload #19
    //   295: new net/minecraft/world/effect/MobEffectInstance
    //   298: dup
    //   299: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   302: ldc 2147483647
    //   304: iconst_1
    //   305: iconst_0
    //   306: iconst_0
    //   307: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   310: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   313: pop
    //   314: aload #7
    //   316: instanceof net/minecraft/world/entity/Mob
    //   319: ifeq -> 337
    //   322: aload #7
    //   324: checkcast net/minecraft/world/entity/Mob
    //   327: astore #18
    //   329: aload #18
    //   331: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   334: goto -> 338
    //   337: aconst_null
    //   338: instanceof net/minecraft/world/entity/LivingEntity
    //   341: ifeq -> 598
    //   344: aload #7
    //   346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   349: ldc 'cnt_x'
    //   351: aload #7
    //   353: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   356: ldc 'cnt_x'
    //   358: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   361: dconst_1
    //   362: dadd
    //   363: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   366: aload #7
    //   368: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   371: ldc 'cnt_x2'
    //   373: aload #7
    //   375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   378: ldc 'cnt_x2'
    //   380: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   383: dconst_1
    //   384: dadd
    //   385: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   388: aload #7
    //   390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   393: ldc 'cnt_x'
    //   395: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   398: ldc2_w 10.0
    //   401: dcmpl
    //   402: ifle -> 437
    //   405: aload #7
    //   407: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   410: ldc 'skill'
    //   412: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   415: dconst_0
    //   416: dcmpl
    //   417: ifne -> 437
    //   420: aload #7
    //   422: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   425: ldc 'cnt_x'
    //   427: dconst_0
    //   428: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   431: aload_0
    //   432: aload #7
    //   434: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   437: aload #7
    //   439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   442: ldc 'explode'
    //   444: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   447: ifeq -> 1405
    //   450: aload #7
    //   452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   455: ldc 'cnt_x2'
    //   457: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   460: ldc2_w 40.0
    //   463: drem
    //   464: ldc2_w 20.0
    //   467: dcmpl
    //   468: ifne -> 1405
    //   471: aload #7
    //   473: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   476: ldc2_w 3.0
    //   479: aload #7
    //   481: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   484: dmul
    //   485: dcmpg
    //   486: ifge -> 1405
    //   489: aload #7
    //   491: astore #19
    //   493: aload #19
    //   495: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   498: invokevirtual m_5776_ : ()Z
    //   501: ifne -> 595
    //   504: aload #19
    //   506: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   509: ifnull -> 595
    //   512: aload #19
    //   514: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   517: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   520: new net/minecraft/commands/CommandSourceStack
    //   523: dup
    //   524: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   527: aload #19
    //   529: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   532: aload #19
    //   534: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   537: aload #19
    //   539: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   542: instanceof net/minecraft/server/level/ServerLevel
    //   545: ifeq -> 559
    //   548: aload #19
    //   550: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   553: checkcast net/minecraft/server/level/ServerLevel
    //   556: goto -> 560
    //   559: aconst_null
    //   560: iconst_4
    //   561: aload #19
    //   563: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   566: invokeinterface getString : ()Ljava/lang/String;
    //   571: aload #19
    //   573: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   576: aload #19
    //   578: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   581: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   584: aload #19
    //   586: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   589: ldc 'kill @s'
    //   591: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   594: pop
    //   595: goto -> 1405
    //   598: aload #7
    //   600: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   603: ldc 'cnt_x'
    //   605: dconst_0
    //   606: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   609: aload #7
    //   611: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   614: ldc 'cnt_x2'
    //   616: dconst_0
    //   617: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   620: goto -> 1405
    //   623: aload #7
    //   625: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   628: ldc 'explode'
    //   630: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   633: ifeq -> 1405
    //   636: aload #7
    //   638: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   641: ldc 'cnt_die'
    //   643: aload #7
    //   645: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   648: ldc 'cnt_die'
    //   650: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   653: dconst_1
    //   654: dadd
    //   655: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   658: aload #7
    //   660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   663: ldc 'cnt_die'
    //   665: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   668: ldc2_w 4.0
    //   671: dcmpg
    //   672: ifge -> 1389
    //   675: aload #7
    //   677: instanceof net/minecraft/world/entity/LivingEntity
    //   680: ifeq -> 722
    //   683: aload #7
    //   685: checkcast net/minecraft/world/entity/LivingEntity
    //   688: astore #18
    //   690: aload #18
    //   692: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   695: invokevirtual m_5776_ : ()Z
    //   698: ifne -> 722
    //   701: aload #18
    //   703: new net/minecraft/world/effect/MobEffectInstance
    //   706: dup
    //   707: getstatic net/minecraft/world/effect/MobEffects.f_19609_ : Lnet/minecraft/world/effect/MobEffect;
    //   710: bipush #60
    //   712: iconst_1
    //   713: iconst_0
    //   714: iconst_0
    //   715: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   718: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   721: pop
    //   722: aload #7
    //   724: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   727: dstore #12
    //   729: dload_3
    //   730: aload #7
    //   732: invokevirtual m_20206_ : ()F
    //   735: f2d
    //   736: ldc2_w 0.5
    //   739: dmul
    //   740: dadd
    //   741: dstore #10
    //   743: aload_0
    //   744: instanceof net/minecraft/world/level/Level
    //   747: ifeq -> 856
    //   750: aload_0
    //   751: checkcast net/minecraft/world/level/Level
    //   754: astore #18
    //   756: aload #18
    //   758: invokevirtual m_5776_ : ()Z
    //   761: ifne -> 813
    //   764: aload #18
    //   766: aconst_null
    //   767: dload_1
    //   768: dload #10
    //   770: dload #5
    //   772: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   775: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   778: new net/minecraft/resources/ResourceLocation
    //   781: dup
    //   782: ldc 'entity.firework_rocket.large_blast'
    //   784: invokespecial <init> : (Ljava/lang/String;)V
    //   787: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   792: checkcast net/minecraft/sounds/SoundEvent
    //   795: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   798: ldc2_w 1.5
    //   801: dload #12
    //   803: dmul
    //   804: d2f
    //   805: ldc 0.5
    //   807: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   810: goto -> 856
    //   813: aload #18
    //   815: dload_1
    //   816: dload #10
    //   818: dload #5
    //   820: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   823: new net/minecraft/resources/ResourceLocation
    //   826: dup
    //   827: ldc 'entity.firework_rocket.large_blast'
    //   829: invokespecial <init> : (Ljava/lang/String;)V
    //   832: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   837: checkcast net/minecraft/sounds/SoundEvent
    //   840: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   843: ldc2_w 1.5
    //   846: dload #12
    //   848: dmul
    //   849: d2f
    //   850: ldc 0.5
    //   852: iconst_0
    //   853: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   856: aload_0
    //   857: instanceof net/minecraft/world/level/Level
    //   860: ifeq -> 971
    //   863: aload_0
    //   864: checkcast net/minecraft/world/level/Level
    //   867: astore #18
    //   869: aload #18
    //   871: invokevirtual m_5776_ : ()Z
    //   874: ifne -> 927
    //   877: aload #18
    //   879: aconst_null
    //   880: dload_1
    //   881: dload #10
    //   883: dload #5
    //   885: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   888: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   891: new net/minecraft/resources/ResourceLocation
    //   894: dup
    //   895: ldc 'entity.firework_rocket.large_blast'
    //   897: invokespecial <init> : (Ljava/lang/String;)V
    //   900: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   905: checkcast net/minecraft/sounds/SoundEvent
    //   908: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   911: ldc2_w 1.5
    //   914: dload #12
    //   916: dmul
    //   917: d2f
    //   918: ldc_w 0.75
    //   921: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   924: goto -> 971
    //   927: aload #18
    //   929: dload_1
    //   930: dload #10
    //   932: dload #5
    //   934: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   937: new net/minecraft/resources/ResourceLocation
    //   940: dup
    //   941: ldc 'entity.firework_rocket.large_blast'
    //   943: invokespecial <init> : (Ljava/lang/String;)V
    //   946: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   951: checkcast net/minecraft/sounds/SoundEvent
    //   954: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   957: ldc2_w 1.5
    //   960: dload #12
    //   962: dmul
    //   963: d2f
    //   964: ldc_w 0.75
    //   967: iconst_0
    //   968: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   971: aload_0
    //   972: instanceof net/minecraft/world/level/Level
    //   975: ifeq -> 1082
    //   978: aload_0
    //   979: checkcast net/minecraft/world/level/Level
    //   982: astore #18
    //   984: aload #18
    //   986: invokevirtual m_5776_ : ()Z
    //   989: ifne -> 1040
    //   992: aload #18
    //   994: aconst_null
    //   995: dload_1
    //   996: dload #10
    //   998: dload #5
    //   1000: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1003: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1006: new net/minecraft/resources/ResourceLocation
    //   1009: dup
    //   1010: ldc 'entity.firework_rocket.large_blast'
    //   1012: invokespecial <init> : (Ljava/lang/String;)V
    //   1015: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1020: checkcast net/minecraft/sounds/SoundEvent
    //   1023: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1026: ldc2_w 1.5
    //   1029: dload #12
    //   1031: dmul
    //   1032: d2f
    //   1033: fconst_1
    //   1034: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1037: goto -> 1082
    //   1040: aload #18
    //   1042: dload_1
    //   1043: dload #10
    //   1045: dload #5
    //   1047: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1050: new net/minecraft/resources/ResourceLocation
    //   1053: dup
    //   1054: ldc 'entity.firework_rocket.large_blast'
    //   1056: invokespecial <init> : (Ljava/lang/String;)V
    //   1059: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1064: checkcast net/minecraft/sounds/SoundEvent
    //   1067: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1070: ldc2_w 1.5
    //   1073: dload #12
    //   1075: dmul
    //   1076: d2f
    //   1077: fconst_1
    //   1078: iconst_0
    //   1079: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1082: aload_0
    //   1083: sipush #2001
    //   1086: dload_1
    //   1087: dload #10
    //   1089: dload #5
    //   1091: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1094: getstatic net/minecraft/world/level/block/Blocks.f_50330_ : Lnet/minecraft/world/level/block/Block;
    //   1097: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   1100: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   1103: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   1108: aload_0
    //   1109: instanceof net/minecraft/server/level/ServerLevel
    //   1112: ifeq -> 1177
    //   1115: aload_0
    //   1116: checkcast net/minecraft/server/level/ServerLevel
    //   1119: astore #18
    //   1121: aload #18
    //   1123: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1126: dload_1
    //   1127: dload #10
    //   1129: dload #5
    //   1131: ldc2_w 2.0
    //   1134: dload #12
    //   1136: dmul
    //   1137: d2i
    //   1138: ldc2_w 0.5
    //   1141: aload #7
    //   1143: invokevirtual m_20205_ : ()F
    //   1146: f2d
    //   1147: dmul
    //   1148: ldc2_w 0.5
    //   1151: aload #7
    //   1153: invokevirtual m_20206_ : ()F
    //   1156: f2d
    //   1157: dmul
    //   1158: ldc2_w 0.5
    //   1161: dmul
    //   1162: ldc2_w 0.5
    //   1165: aload #7
    //   1167: invokevirtual m_20205_ : ()F
    //   1170: f2d
    //   1171: dmul
    //   1172: dconst_1
    //   1173: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1176: pop
    //   1177: aload_0
    //   1178: instanceof net/minecraft/server/level/ServerLevel
    //   1181: ifeq -> 1252
    //   1184: aload_0
    //   1185: checkcast net/minecraft/server/level/ServerLevel
    //   1188: astore #18
    //   1190: aload #18
    //   1192: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED : Lnet/minecraftforge/registries/RegistryObject;
    //   1195: invokevirtual get : ()Ljava/lang/Object;
    //   1198: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1201: dload_1
    //   1202: dload #10
    //   1204: dload #5
    //   1206: ldc2_w 40.0
    //   1209: dload #12
    //   1211: dmul
    //   1212: d2i
    //   1213: ldc2_w 0.25
    //   1216: aload #7
    //   1218: invokevirtual m_20205_ : ()F
    //   1221: f2d
    //   1222: dmul
    //   1223: ldc2_w 0.25
    //   1226: aload #7
    //   1228: invokevirtual m_20206_ : ()F
    //   1231: f2d
    //   1232: dmul
    //   1233: ldc2_w 0.5
    //   1236: dmul
    //   1237: ldc2_w 0.25
    //   1240: aload #7
    //   1242: invokevirtual m_20205_ : ()F
    //   1245: f2d
    //   1246: dmul
    //   1247: dconst_1
    //   1248: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1251: pop
    //   1252: aload #7
    //   1254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1257: ldc_w 'Damage'
    //   1260: ldc2_w 10.0
    //   1263: dload #12
    //   1265: dmul
    //   1266: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1269: aload #7
    //   1271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1274: ldc_w 'Range'
    //   1277: ldc2_w 8.0
    //   1280: dload #12
    //   1282: dmul
    //   1283: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1286: aload #7
    //   1288: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1291: ldc_w 'knockback'
    //   1294: ldc2_w 0.5
    //   1297: dload #12
    //   1299: dmul
    //   1300: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1303: aload #7
    //   1305: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1308: ldc_w 'effect'
    //   1311: ldc2_w 15.0
    //   1314: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1317: aload_0
    //   1318: dload_1
    //   1319: dload #10
    //   1321: dload #5
    //   1323: aload #7
    //   1325: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1328: aload #7
    //   1330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1333: ldc_w 'BlockRange'
    //   1336: aload #7
    //   1338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1341: ldc 'cnt_die'
    //   1343: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1346: ldc2_w 3.0
    //   1349: invokestatic min : (DD)D
    //   1352: dload #12
    //   1354: dmul
    //   1355: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1358: aload #7
    //   1360: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1363: ldc_w 'BlockDamage'
    //   1366: ldc2_w 0.1
    //   1369: dload #12
    //   1371: dmul
    //   1372: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1375: aload_0
    //   1376: dload_1
    //   1377: dload #10
    //   1379: dload #5
    //   1381: aload #7
    //   1383: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1386: goto -> 1405
    //   1389: aload #7
    //   1391: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1394: invokevirtual m_5776_ : ()Z
    //   1397: ifne -> 1405
    //   1400: aload #7
    //   1402: invokevirtual m_146870_ : ()V
    //   1405: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 5
    //   #30	-> 6
    //   #31	-> 9
    //   #32	-> 12
    //   #33	-> 15
    //   #34	-> 18
    //   #35	-> 21
    //   #36	-> 29
    //   #37	-> 55
    //   #38	-> 83
    //   #39	-> 93
    //   #40	-> 125
    //   #41	-> 140
    //   #43	-> 149
    //   #44	-> 194
    //   #45	-> 220
    //   #47	-> 241
    //   #48	-> 267
    //   #49	-> 293
    //   #51	-> 314
    //   #52	-> 344
    //   #53	-> 366
    //   #54	-> 388
    //   #55	-> 420
    //   #56	-> 431
    //   #58	-> 437
    //   #59	-> 450
    //   #60	-> 471
    //   #62	-> 489
    //   #63	-> 493
    //   #64	-> 512
    //   #65	-> 563
    //   #64	-> 591
    //   #67	-> 595
    //   #72	-> 598
    //   #73	-> 609
    //   #76	-> 623
    //   #77	-> 636
    //   #78	-> 658
    //   #79	-> 675
    //   #80	-> 701
    //   #81	-> 722
    //   #82	-> 729
    //   #83	-> 743
    //   #84	-> 756
    //   #85	-> 764
    //   #87	-> 813
    //   #90	-> 856
    //   #91	-> 869
    //   #92	-> 877
    //   #94	-> 927
    //   #97	-> 971
    //   #98	-> 984
    //   #99	-> 992
    //   #101	-> 1040
    //   #104	-> 1082
    //   #105	-> 1108
    //   #106	-> 1121
    //   #107	-> 1177
    //   #108	-> 1190
    //   #109	-> 1242
    //   #108	-> 1248
    //   #110	-> 1252
    //   #111	-> 1269
    //   #112	-> 1286
    //   #113	-> 1303
    //   #114	-> 1317
    //   #115	-> 1328
    //   #116	-> 1358
    //   #117	-> 1375
    //   #119	-> 1389
    //   #120	-> 1400
    //   #124	-> 1405
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   44	39	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   108	17	18	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   140	9	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   164	25	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   209	32	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   256	11	18	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   282	32	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   329	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   493	102	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   690	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   756	100	18	_level	Lnet/minecraft/world/level/Level;
    //   869	102	18	_level	Lnet/minecraft/world/level/Level;
    //   984	98	18	_level	Lnet/minecraft/world/level/Level;
    //   1121	56	18	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1190	62	18	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	1406	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1406	1	x	D
    //   0	1406	3	y	D
    //   0	1406	5	z	D
    //   0	1406	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1397	8	rnd	D
    //   12	1394	10	y_pos	D
    //   15	1391	12	size	D
    //   18	1388	14	distance	D
    //   21	1385	16	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AITransFiguredHumanProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */