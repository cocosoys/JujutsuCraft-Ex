/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.level.GameType;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class ThrowingItemOnEntityTickUpdateProcedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload_1
/*     */     //   1: ifnonnull -> 5
/*     */     //   4: return
/*     */     //   5: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   8: astore_2
/*     */     //   9: aconst_null
/*     */     //   10: astore_3
/*     */     //   11: dconst_0
/*     */     //   12: dstore #4
/*     */     //   14: dconst_0
/*     */     //   15: dstore #6
/*     */     //   17: dconst_0
/*     */     //   18: dstore #8
/*     */     //   20: dconst_0
/*     */     //   21: dstore #10
/*     */     //   23: dconst_0
/*     */     //   24: dstore #12
/*     */     //   26: dconst_0
/*     */     //   27: dstore #14
/*     */     //   29: dconst_0
/*     */     //   30: dstore #16
/*     */     //   32: dconst_0
/*     */     //   33: dstore #18
/*     */     //   35: dconst_0
/*     */     //   36: dstore #20
/*     */     //   38: dconst_0
/*     */     //   39: dstore #22
/*     */     //   41: dconst_0
/*     */     //   42: dstore #24
/*     */     //   44: dconst_0
/*     */     //   45: dstore #26
/*     */     //   47: dconst_0
/*     */     //   48: dstore #28
/*     */     //   50: dconst_0
/*     */     //   51: dstore #30
/*     */     //   53: dconst_0
/*     */     //   54: dstore #32
/*     */     //   56: dconst_0
/*     */     //   57: dstore #34
/*     */     //   59: dconst_0
/*     */     //   60: dstore #36
/*     */     //   62: dconst_0
/*     */     //   63: dstore #38
/*     */     //   65: dconst_0
/*     */     //   66: dstore #40
/*     */     //   68: iconst_0
/*     */     //   69: istore #42
/*     */     //   71: iconst_0
/*     */     //   72: istore #43
/*     */     //   74: aload_1
/*     */     //   75: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   78: ldc 'cnt_life'
/*     */     //   80: aload_1
/*     */     //   81: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   84: ldc 'cnt_life'
/*     */     //   86: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   89: dconst_1
/*     */     //   90: dadd
/*     */     //   91: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   94: aload_1
/*     */     //   95: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   98: ldc 'OWNER_UUID'
/*     */     //   100: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   103: invokevirtual isEmpty : ()Z
/*     */     //   106: ifne -> 143
/*     */     //   109: aload_0
/*     */     //   110: aload_1
/*     */     //   111: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   114: ldc 'OWNER_UUID'
/*     */     //   116: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   119: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*     */     //   122: astore_3
/*     */     //   123: aload_3
/*     */     //   124: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   127: ifne -> 143
/*     */     //   130: aload_1
/*     */     //   131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   134: ldc 'OWNER_UUID'
/*     */     //   136: ldc ''
/*     */     //   138: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   141: aconst_null
/*     */     //   142: astore_3
/*     */     //   143: dconst_1
/*     */     //   144: aload_1
/*     */     //   145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   148: ldc 'cnt6'
/*     */     //   150: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   153: ldc2_w 0.2
/*     */     //   156: dmul
/*     */     //   157: dadd
/*     */     //   158: dstore #20
/*     */     //   160: aload_1
/*     */     //   161: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   164: ifeq -> 198
/*     */     //   167: aload_1
/*     */     //   168: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   171: astore #44
/*     */     //   173: aload #44
/*     */     //   175: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   178: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   181: ifeq -> 198
/*     */     //   184: aload #44
/*     */     //   186: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   189: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   192: invokevirtual m_19564_ : ()I
/*     */     //   195: goto -> 199
/*     */     //   198: iconst_0
/*     */     //   199: bipush #50
/*     */     //   201: invokestatic min : (II)I
/*     */     //   204: i2d
/*     */     //   205: dload #20
/*     */     //   207: dmul
/*     */     //   208: dstore #4
/*     */     //   210: aload_1
/*     */     //   211: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   214: dstore #26
/*     */     //   216: aload_1
/*     */     //   217: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   220: dstore #30
/*     */     //   222: aload_1
/*     */     //   223: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   226: dstore #8
/*     */     //   228: dload #8
/*     */     //   230: dload #8
/*     */     //   232: dmul
/*     */     //   233: dload #26
/*     */     //   235: dload #30
/*     */     //   237: dmul
/*     */     //   238: invokestatic sqrt : (D)D
/*     */     //   241: dmul
/*     */     //   242: dstore #8
/*     */     //   244: aload_1
/*     */     //   245: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   248: ifeq -> 265
/*     */     //   251: aload_1
/*     */     //   252: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   255: astore #44
/*     */     //   257: aload #44
/*     */     //   259: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   262: goto -> 268
/*     */     //   265: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   268: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   271: astore_2
/*     */     //   272: aload_1
/*     */     //   273: invokevirtual m_146908_ : ()F
/*     */     //   276: ldc 90.0
/*     */     //   278: fadd
/*     */     //   279: f2d
/*     */     //   280: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   283: dconst_0
/*     */     //   284: ldc2_w 90.0
/*     */     //   287: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   290: aload_1
/*     */     //   291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   294: ldc 'cnt_life'
/*     */     //   296: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   299: ldc2_w 16.0
/*     */     //   302: drem
/*     */     //   303: dmul
/*     */     //   304: dadd
/*     */     //   305: invokestatic toRadians : (D)D
/*     */     //   308: dstore #14
/*     */     //   310: aload_1
/*     */     //   311: invokevirtual m_146909_ : ()F
/*     */     //   314: f2d
/*     */     //   315: invokestatic toRadians : (D)D
/*     */     //   318: dstore #32
/*     */     //   320: ldc2_w 2.5
/*     */     //   323: dload #8
/*     */     //   325: dmul
/*     */     //   326: dstore #18
/*     */     //   328: aload_1
/*     */     //   329: invokevirtual m_20185_ : ()D
/*     */     //   332: dload #14
/*     */     //   334: invokestatic cos : (D)D
/*     */     //   337: dload #32
/*     */     //   339: invokestatic cos : (D)D
/*     */     //   342: dmul
/*     */     //   343: dload #18
/*     */     //   345: dmul
/*     */     //   346: dadd
/*     */     //   347: dstore #10
/*     */     //   349: aload_1
/*     */     //   350: invokevirtual m_20186_ : ()D
/*     */     //   353: dload #32
/*     */     //   355: invokestatic sin : (D)D
/*     */     //   358: ldc2_w -1.0
/*     */     //   361: dmul
/*     */     //   362: dload #18
/*     */     //   364: dmul
/*     */     //   365: dadd
/*     */     //   366: dstore #34
/*     */     //   368: aload_1
/*     */     //   369: invokevirtual m_20189_ : ()D
/*     */     //   372: dload #14
/*     */     //   374: invokestatic sin : (D)D
/*     */     //   377: dload #32
/*     */     //   379: invokestatic cos : (D)D
/*     */     //   382: dmul
/*     */     //   383: dload #18
/*     */     //   385: dmul
/*     */     //   386: dadd
/*     */     //   387: dstore #12
/*     */     //   389: aload_0
/*     */     //   390: instanceof net/minecraft/world/level/Level
/*     */     //   393: ifeq -> 526
/*     */     //   396: aload_0
/*     */     //   397: checkcast net/minecraft/world/level/Level
/*     */     //   400: astore #44
/*     */     //   402: aload #44
/*     */     //   404: invokevirtual m_5776_ : ()Z
/*     */     //   407: ifne -> 471
/*     */     //   410: aload #44
/*     */     //   412: aconst_null
/*     */     //   413: dload #10
/*     */     //   415: dload #34
/*     */     //   417: dload #12
/*     */     //   419: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   422: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   425: new net/minecraft/resources/ResourceLocation
/*     */     //   428: dup
/*     */     //   429: ldc 'entity.player.attack.sweep'
/*     */     //   431: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   434: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   439: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   442: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   445: dload #8
/*     */     //   447: dconst_1
/*     */     //   448: dmul
/*     */     //   449: d2f
/*     */     //   450: dconst_1
/*     */     //   451: dload #26
/*     */     //   453: aload_2
/*     */     //   454: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   457: ldc 'Power'
/*     */     //   459: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   462: dadd
/*     */     //   463: ddiv
/*     */     //   464: d2f
/*     */     //   465: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   468: goto -> 526
/*     */     //   471: aload #44
/*     */     //   473: dload #10
/*     */     //   475: dload #34
/*     */     //   477: dload #12
/*     */     //   479: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   482: new net/minecraft/resources/ResourceLocation
/*     */     //   485: dup
/*     */     //   486: ldc 'entity.player.attack.sweep'
/*     */     //   488: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   491: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   496: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   499: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   502: dload #8
/*     */     //   504: dconst_1
/*     */     //   505: dmul
/*     */     //   506: d2f
/*     */     //   507: dconst_1
/*     */     //   508: dload #26
/*     */     //   510: aload_2
/*     */     //   511: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   514: ldc 'Power'
/*     */     //   516: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   519: dadd
/*     */     //   520: ddiv
/*     */     //   521: d2f
/*     */     //   522: iconst_0
/*     */     //   523: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   526: aload_0
/*     */     //   527: dload #8
/*     */     //   529: ldc2_w 0.1
/*     */     //   532: dmul
/*     */     //   533: dconst_1
/*     */     //   534: ldc2_w 5.0
/*     */     //   537: ldc2_w 8.0
/*     */     //   540: aload_1
/*     */     //   541: invokevirtual m_20185_ : ()D
/*     */     //   544: dload #10
/*     */     //   546: aload_1
/*     */     //   547: invokevirtual m_20186_ : ()D
/*     */     //   550: dload #34
/*     */     //   552: aload_1
/*     */     //   553: invokevirtual m_20189_ : ()D
/*     */     //   556: dload #12
/*     */     //   558: ldc 'minecraft:crit'
/*     */     //   560: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
/*     */     //   563: aload_1
/*     */     //   564: invokevirtual m_20185_ : ()D
/*     */     //   567: dstore #10
/*     */     //   569: aload_1
/*     */     //   570: invokevirtual m_20186_ : ()D
/*     */     //   573: dstore #34
/*     */     //   575: aload_1
/*     */     //   576: invokevirtual m_20189_ : ()D
/*     */     //   579: dstore #12
/*     */     //   581: aload_3
/*     */     //   582: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   585: ifeq -> 964
/*     */     //   588: aload_2
/*     */     //   589: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   592: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DRAGON_BONE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   595: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   598: if_acmpne -> 964
/*     */     //   601: aload_3
/*     */     //   602: invokevirtual m_20185_ : ()D
/*     */     //   605: aload_1
/*     */     //   606: invokevirtual m_20185_ : ()D
/*     */     //   609: dsub
/*     */     //   610: dstore #28
/*     */     //   612: aload_3
/*     */     //   613: invokevirtual m_20186_ : ()D
/*     */     //   616: aload_3
/*     */     //   617: invokevirtual m_20206_ : ()F
/*     */     //   620: f2d
/*     */     //   621: ldc2_w 0.75
/*     */     //   624: dmul
/*     */     //   625: dadd
/*     */     //   626: aload_1
/*     */     //   627: invokevirtual m_20186_ : ()D
/*     */     //   630: dsub
/*     */     //   631: dstore #22
/*     */     //   633: aload_3
/*     */     //   634: invokevirtual m_20189_ : ()D
/*     */     //   637: aload_1
/*     */     //   638: invokevirtual m_20189_ : ()D
/*     */     //   641: dsub
/*     */     //   642: dstore #24
/*     */     //   644: dload #28
/*     */     //   646: dload #28
/*     */     //   648: dmul
/*     */     //   649: dload #22
/*     */     //   651: dload #22
/*     */     //   653: dmul
/*     */     //   654: dadd
/*     */     //   655: dload #24
/*     */     //   657: dload #24
/*     */     //   659: dmul
/*     */     //   660: dadd
/*     */     //   661: invokestatic sqrt : (D)D
/*     */     //   664: dstore #18
/*     */     //   666: ldc2_w 3.0
/*     */     //   669: dstore #16
/*     */     //   671: dload #18
/*     */     //   673: dconst_0
/*     */     //   674: dcmpl
/*     */     //   675: ifeq -> 708
/*     */     //   678: dload #28
/*     */     //   680: dload #18
/*     */     //   682: ddiv
/*     */     //   683: dload #16
/*     */     //   685: dmul
/*     */     //   686: dstore #28
/*     */     //   688: dload #22
/*     */     //   690: dload #18
/*     */     //   692: ddiv
/*     */     //   693: dload #16
/*     */     //   695: dmul
/*     */     //   696: dstore #22
/*     */     //   698: dload #24
/*     */     //   700: dload #18
/*     */     //   702: ddiv
/*     */     //   703: dload #16
/*     */     //   705: dmul
/*     */     //   706: dstore #24
/*     */     //   708: dload #28
/*     */     //   710: aload_1
/*     */     //   711: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   714: ldc_w 'x_power'
/*     */     //   717: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   720: dsub
/*     */     //   721: invokestatic abs : (D)D
/*     */     //   724: dload #28
/*     */     //   726: aload_1
/*     */     //   727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   730: ldc_w 'x_power'
/*     */     //   733: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   736: dcmpl
/*     */     //   737: ifle -> 744
/*     */     //   740: iconst_1
/*     */     //   741: goto -> 745
/*     */     //   744: iconst_m1
/*     */     //   745: i2d
/*     */     //   746: dmul
/*     */     //   747: dstore #36
/*     */     //   749: dload #22
/*     */     //   751: aload_1
/*     */     //   752: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   755: ldc_w 'y_power'
/*     */     //   758: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   761: dsub
/*     */     //   762: invokestatic abs : (D)D
/*     */     //   765: dload #22
/*     */     //   767: aload_1
/*     */     //   768: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   771: ldc_w 'y_power'
/*     */     //   774: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   777: dcmpl
/*     */     //   778: ifle -> 785
/*     */     //   781: iconst_1
/*     */     //   782: goto -> 786
/*     */     //   785: iconst_m1
/*     */     //   786: i2d
/*     */     //   787: dmul
/*     */     //   788: dstore #38
/*     */     //   790: dload #24
/*     */     //   792: aload_1
/*     */     //   793: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   796: ldc_w 'z_power'
/*     */     //   799: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   802: dsub
/*     */     //   803: invokestatic abs : (D)D
/*     */     //   806: dload #24
/*     */     //   808: aload_1
/*     */     //   809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   812: ldc_w 'z_power'
/*     */     //   815: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   818: dcmpl
/*     */     //   819: ifle -> 826
/*     */     //   822: iconst_1
/*     */     //   823: goto -> 827
/*     */     //   826: iconst_m1
/*     */     //   827: i2d
/*     */     //   828: dmul
/*     */     //   829: dstore #40
/*     */     //   831: dload #36
/*     */     //   833: dload #36
/*     */     //   835: dmul
/*     */     //   836: dload #38
/*     */     //   838: dload #38
/*     */     //   840: dmul
/*     */     //   841: dadd
/*     */     //   842: dload #40
/*     */     //   844: dload #40
/*     */     //   846: dmul
/*     */     //   847: dadd
/*     */     //   848: invokestatic sqrt : (D)D
/*     */     //   851: dstore #18
/*     */     //   853: ldc2_w 0.2
/*     */     //   856: dstore #16
/*     */     //   858: dload #18
/*     */     //   860: dconst_0
/*     */     //   861: dcmpl
/*     */     //   862: ifeq -> 895
/*     */     //   865: dload #36
/*     */     //   867: dload #18
/*     */     //   869: ddiv
/*     */     //   870: dload #16
/*     */     //   872: dmul
/*     */     //   873: dstore #36
/*     */     //   875: dload #38
/*     */     //   877: dload #18
/*     */     //   879: ddiv
/*     */     //   880: dload #16
/*     */     //   882: dmul
/*     */     //   883: dstore #38
/*     */     //   885: dload #40
/*     */     //   887: dload #18
/*     */     //   889: ddiv
/*     */     //   890: dload #16
/*     */     //   892: dmul
/*     */     //   893: dstore #40
/*     */     //   895: aload_1
/*     */     //   896: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   899: ldc_w 'x_power'
/*     */     //   902: aload_1
/*     */     //   903: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   906: ldc_w 'x_power'
/*     */     //   909: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   912: dload #36
/*     */     //   914: dadd
/*     */     //   915: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   918: aload_1
/*     */     //   919: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   922: ldc_w 'y_power'
/*     */     //   925: aload_1
/*     */     //   926: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   929: ldc_w 'y_power'
/*     */     //   932: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   935: dload #38
/*     */     //   937: dadd
/*     */     //   938: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   941: aload_1
/*     */     //   942: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   945: ldc_w 'z_power'
/*     */     //   948: aload_1
/*     */     //   949: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   952: ldc_w 'z_power'
/*     */     //   955: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   958: dload #40
/*     */     //   960: dadd
/*     */     //   961: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   964: aload_1
/*     */     //   965: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   968: ldc_w 'x_power'
/*     */     //   971: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   974: dstore #28
/*     */     //   976: aload_1
/*     */     //   977: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   980: ldc_w 'y_power'
/*     */     //   983: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   986: dstore #22
/*     */     //   988: aload_1
/*     */     //   989: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   992: ldc_w 'z_power'
/*     */     //   995: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   998: dstore #24
/*     */     //   1000: aload_1
/*     */     //   1001: new net/minecraft/world/phys/Vec3
/*     */     //   1004: dup
/*     */     //   1005: dload #28
/*     */     //   1007: dload #22
/*     */     //   1009: dload #24
/*     */     //   1011: invokespecial <init> : (DDD)V
/*     */     //   1014: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   1017: dload #28
/*     */     //   1019: dload #28
/*     */     //   1021: dmul
/*     */     //   1022: dload #22
/*     */     //   1024: dload #22
/*     */     //   1026: dmul
/*     */     //   1027: dadd
/*     */     //   1028: dload #24
/*     */     //   1030: dload #24
/*     */     //   1032: dmul
/*     */     //   1033: dadd
/*     */     //   1034: invokestatic sqrt : (D)D
/*     */     //   1037: dstore #18
/*     */     //   1039: dload #18
/*     */     //   1041: dconst_0
/*     */     //   1042: dcmpl
/*     */     //   1043: ifeq -> 1067
/*     */     //   1046: dload #28
/*     */     //   1048: dload #18
/*     */     //   1050: ddiv
/*     */     //   1051: dstore #28
/*     */     //   1053: dload #22
/*     */     //   1055: dload #18
/*     */     //   1057: ddiv
/*     */     //   1058: dstore #22
/*     */     //   1060: dload #24
/*     */     //   1062: dload #18
/*     */     //   1064: ddiv
/*     */     //   1065: dstore #24
/*     */     //   1067: iconst_0
/*     */     //   1068: istore #44
/*     */     //   1070: iload #44
/*     */     //   1072: dload #18
/*     */     //   1074: dconst_1
/*     */     //   1075: invokestatic max : (DD)D
/*     */     //   1078: d2i
/*     */     //   1079: if_icmpge -> 1645
/*     */     //   1082: iload #42
/*     */     //   1084: ifne -> 1610
/*     */     //   1087: aload_1
/*     */     //   1088: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1091: ldc_w 'Damage'
/*     */     //   1094: ldc2_w 9.0
/*     */     //   1097: dload #20
/*     */     //   1099: dmul
/*     */     //   1100: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1103: aload_1
/*     */     //   1104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1107: ldc_w 'knockback'
/*     */     //   1110: ldc2_w 0.25
/*     */     //   1113: dconst_1
/*     */     //   1114: aload_1
/*     */     //   1115: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1118: ldc 'cnt6'
/*     */     //   1120: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1123: dconst_0
/*     */     //   1124: invokestatic max : (DD)D
/*     */     //   1127: ldc2_w 0.1
/*     */     //   1130: dmul
/*     */     //   1131: dadd
/*     */     //   1132: dmul
/*     */     //   1133: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1136: aload_1
/*     */     //   1137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1140: ldc_w 'Range'
/*     */     //   1143: ldc2_w 6.0
/*     */     //   1146: dload #8
/*     */     //   1148: dmul
/*     */     //   1149: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1152: aload_1
/*     */     //   1153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1156: ldc_w 'effect'
/*     */     //   1159: ldc2_w 5.0
/*     */     //   1162: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1165: aload_1
/*     */     //   1166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1169: ldc_w 'projectile_type'
/*     */     //   1172: dconst_1
/*     */     //   1173: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1176: aload_1
/*     */     //   1177: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1180: ldc_w 'attack'
/*     */     //   1183: iconst_1
/*     */     //   1184: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1187: aload_0
/*     */     //   1188: dload #10
/*     */     //   1190: dload #34
/*     */     //   1192: dload #12
/*     */     //   1194: aload_1
/*     */     //   1195: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   1198: aload_0
/*     */     //   1199: dload #10
/*     */     //   1201: dload #34
/*     */     //   1203: aload_1
/*     */     //   1204: invokevirtual m_20206_ : ()F
/*     */     //   1207: f2d
/*     */     //   1208: ldc2_w 0.25
/*     */     //   1211: dmul
/*     */     //   1212: dadd
/*     */     //   1213: dload #12
/*     */     //   1215: aload_1
/*     */     //   1216: invokevirtual m_20206_ : ()F
/*     */     //   1219: f2d
/*     */     //   1220: ldc2_w 0.5
/*     */     //   1223: dmul
/*     */     //   1224: aload_1
/*     */     //   1225: invokevirtual m_20205_ : ()F
/*     */     //   1228: fconst_2
/*     */     //   1229: fmul
/*     */     //   1230: f2d
/*     */     //   1231: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
/*     */     //   1234: ifeq -> 1378
/*     */     //   1237: aload_1
/*     */     //   1238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1241: ldc_w 'Damage'
/*     */     //   1244: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1247: invokestatic sqrt : (D)D
/*     */     //   1250: dstore #6
/*     */     //   1252: aload_1
/*     */     //   1253: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1256: ldc_w 'BlockDamage'
/*     */     //   1259: ldc2_w 0.1
/*     */     //   1262: dload #4
/*     */     //   1264: ldc2_w 16.0
/*     */     //   1267: ddiv
/*     */     //   1268: dadd
/*     */     //   1269: dload #6
/*     */     //   1271: ldc2_w 0.25
/*     */     //   1274: dmul
/*     */     //   1275: dconst_1
/*     */     //   1276: invokestatic max : (DD)D
/*     */     //   1279: dmul
/*     */     //   1280: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1283: aload_1
/*     */     //   1284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1287: ldc_w 'BlockRange'
/*     */     //   1290: ldc2_w 0.5
/*     */     //   1293: dload #8
/*     */     //   1295: dmul
/*     */     //   1296: dload #6
/*     */     //   1298: ldc2_w 0.25
/*     */     //   1301: dmul
/*     */     //   1302: dconst_1
/*     */     //   1303: invokestatic max : (DD)D
/*     */     //   1306: invokestatic max : (DD)D
/*     */     //   1309: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1312: aload_0
/*     */     //   1313: dload #10
/*     */     //   1315: dload #34
/*     */     //   1317: dload #12
/*     */     //   1319: aload_1
/*     */     //   1320: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   1323: aload_1
/*     */     //   1324: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1327: ldc_w 'noEffect'
/*     */     //   1330: iconst_1
/*     */     //   1331: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1334: aload_0
/*     */     //   1335: dload #10
/*     */     //   1337: dload #34
/*     */     //   1339: aload_1
/*     */     //   1340: invokevirtual m_20206_ : ()F
/*     */     //   1343: f2d
/*     */     //   1344: ldc2_w 0.25
/*     */     //   1347: dmul
/*     */     //   1348: dadd
/*     */     //   1349: dload #12
/*     */     //   1351: aload_1
/*     */     //   1352: invokevirtual m_20206_ : ()F
/*     */     //   1355: f2d
/*     */     //   1356: ldc2_w 0.5
/*     */     //   1359: dmul
/*     */     //   1360: aload_1
/*     */     //   1361: invokevirtual m_20205_ : ()F
/*     */     //   1364: f2d
/*     */     //   1365: ldc2_w 0.5
/*     */     //   1368: dmul
/*     */     //   1369: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
/*     */     //   1372: ifeq -> 1378
/*     */     //   1375: iconst_1
/*     */     //   1376: istore #42
/*     */     //   1378: aload_2
/*     */     //   1379: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1382: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DRAGON_BONE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1385: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1388: if_acmpne -> 1610
/*     */     //   1391: aload_1
/*     */     //   1392: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1395: ldc 'cnt_life'
/*     */     //   1397: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1400: ldc2_w 20.0
/*     */     //   1403: dcmpl
/*     */     //   1404: ifle -> 1610
/*     */     //   1407: iload #43
/*     */     //   1409: ifne -> 1610
/*     */     //   1412: aload_3
/*     */     //   1413: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1416: ifeq -> 1610
/*     */     //   1419: new net/minecraft/world/phys/Vec3
/*     */     //   1422: dup
/*     */     //   1423: dload #10
/*     */     //   1425: dload #34
/*     */     //   1427: dload #12
/*     */     //   1429: invokespecial <init> : (DDD)V
/*     */     //   1432: astore #45
/*     */     //   1434: aload_0
/*     */     //   1435: ldc net/minecraft/world/entity/Entity
/*     */     //   1437: new net/minecraft/world/phys/AABB
/*     */     //   1440: dup
/*     */     //   1441: aload #45
/*     */     //   1443: aload #45
/*     */     //   1445: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   1448: aload_1
/*     */     //   1449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1452: ldc_w 'Range'
/*     */     //   1455: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1458: ldc2_w 2.0
/*     */     //   1461: ddiv
/*     */     //   1462: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*     */     //   1465: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   1470: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   1475: astore #46
/*     */     //   1477: aload #46
/*     */     //   1479: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   1484: astore #47
/*     */     //   1486: aload #47
/*     */     //   1488: invokeinterface hasNext : ()Z
/*     */     //   1493: ifeq -> 1610
/*     */     //   1496: aload #47
/*     */     //   1498: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   1503: checkcast net/minecraft/world/entity/Entity
/*     */     //   1506: astore #48
/*     */     //   1508: aload_1
/*     */     //   1509: aload #48
/*     */     //   1511: if_acmpeq -> 1607
/*     */     //   1514: aload #48
/*     */     //   1516: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1519: ifeq -> 1607
/*     */     //   1522: aload #48
/*     */     //   1524: invokevirtual m_6084_ : ()Z
/*     */     //   1527: ifeq -> 1607
/*     */     //   1530: aload #48
/*     */     //   1532: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*     */     //   1535: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   1538: new net/minecraft/resources/ResourceLocation
/*     */     //   1541: dup
/*     */     //   1542: ldc_w 'forge:ranged_ammo'
/*     */     //   1545: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1548: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   1551: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   1554: ifne -> 1607
/*     */     //   1557: aload_1
/*     */     //   1558: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1561: ldc 'OWNER_UUID'
/*     */     //   1563: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1566: aload #48
/*     */     //   1568: invokevirtual m_20149_ : ()Ljava/lang/String;
/*     */     //   1571: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1574: ifeq -> 1607
/*     */     //   1577: iconst_1
/*     */     //   1578: istore #43
/*     */     //   1580: aload_1
/*     */     //   1581: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1584: ldc_w 'cnt_return'
/*     */     //   1587: aload_1
/*     */     //   1588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1591: ldc_w 'cnt_return'
/*     */     //   1594: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1597: dconst_1
/*     */     //   1598: invokestatic max : (DD)D
/*     */     //   1601: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1604: goto -> 1610
/*     */     //   1607: goto -> 1486
/*     */     //   1610: iload #42
/*     */     //   1612: ifeq -> 1618
/*     */     //   1615: goto -> 1645
/*     */     //   1618: dload #10
/*     */     //   1620: dload #28
/*     */     //   1622: dadd
/*     */     //   1623: dstore #10
/*     */     //   1625: dload #34
/*     */     //   1627: dload #22
/*     */     //   1629: dadd
/*     */     //   1630: dstore #34
/*     */     //   1632: dload #12
/*     */     //   1634: dload #24
/*     */     //   1636: dadd
/*     */     //   1637: dstore #12
/*     */     //   1639: iinc #44, 1
/*     */     //   1642: goto -> 1070
/*     */     //   1645: aload_1
/*     */     //   1646: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1649: ldc_w 'noEffect'
/*     */     //   1652: iconst_0
/*     */     //   1653: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1656: aload_2
/*     */     //   1657: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1660: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DRAGON_BONE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1663: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1666: if_acmpne -> 1703
/*     */     //   1669: aload_1
/*     */     //   1670: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1673: ifeq -> 1690
/*     */     //   1676: aload_1
/*     */     //   1677: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1680: astore #44
/*     */     //   1682: aload #44
/*     */     //   1684: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1687: goto -> 1693
/*     */     //   1690: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1693: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1696: ldc_w 'power_energy'
/*     */     //   1699: dconst_0
/*     */     //   1700: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1703: aload_2
/*     */     //   1704: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1707: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1710: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1713: if_acmpne -> 1756
/*     */     //   1716: aload_1
/*     */     //   1717: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1720: ldc 'cnt_life'
/*     */     //   1722: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1725: ldc2_w 6.0
/*     */     //   1728: dcmpl
/*     */     //   1729: ifle -> 1756
/*     */     //   1732: aload_1
/*     */     //   1733: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1736: ldc_w 'cnt_return'
/*     */     //   1739: aload_1
/*     */     //   1740: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1743: ldc_w 'cnt_return'
/*     */     //   1746: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1749: dconst_1
/*     */     //   1750: invokestatic max : (DD)D
/*     */     //   1753: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1756: aload_1
/*     */     //   1757: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1760: ldc_w 'cnt_return'
/*     */     //   1763: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1766: dconst_0
/*     */     //   1767: dcmpl
/*     */     //   1768: ifle -> 2336
/*     */     //   1771: aload_1
/*     */     //   1772: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1775: ldc_w 'cnt_return'
/*     */     //   1778: aload_1
/*     */     //   1779: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1782: ldc_w 'cnt_return'
/*     */     //   1785: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1788: dconst_1
/*     */     //   1789: dadd
/*     */     //   1790: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1793: aload_1
/*     */     //   1794: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1797: ldc_w 'cnt_return'
/*     */     //   1800: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1803: ldc2_w 2.0
/*     */     //   1806: dcmpl
/*     */     //   1807: ifle -> 2458
/*     */     //   1810: aload_3
/*     */     //   1811: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1814: ifeq -> 2458
/*     */     //   1817: aload_3
/*     */     //   1818: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1821: ifeq -> 1838
/*     */     //   1824: aload_3
/*     */     //   1825: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1828: astore #44
/*     */     //   1830: aload #44
/*     */     //   1832: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1835: goto -> 1841
/*     */     //   1838: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1841: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1844: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1847: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1850: if_acmpne -> 1920
/*     */     //   1853: aload_3
/*     */     //   1854: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1857: ifeq -> 1917
/*     */     //   1860: aload_3
/*     */     //   1861: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1864: astore #46
/*     */     //   1866: aload_2
/*     */     //   1867: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1870: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1873: astore #47
/*     */     //   1875: aload #47
/*     */     //   1877: aload_2
/*     */     //   1878: invokevirtual m_41613_ : ()I
/*     */     //   1881: invokevirtual m_41764_ : (I)V
/*     */     //   1884: aload #46
/*     */     //   1886: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*     */     //   1889: aload #47
/*     */     //   1891: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1894: aload #46
/*     */     //   1896: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1899: ifeq -> 1917
/*     */     //   1902: aload #46
/*     */     //   1904: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1907: astore #48
/*     */     //   1909: aload #48
/*     */     //   1911: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1914: invokevirtual m_6596_ : ()V
/*     */     //   1917: goto -> 2107
/*     */     //   1920: aload_3
/*     */     //   1921: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1924: ifeq -> 1941
/*     */     //   1927: aload_3
/*     */     //   1928: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1931: astore #45
/*     */     //   1933: aload #45
/*     */     //   1935: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1938: goto -> 1944
/*     */     //   1941: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1944: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1947: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1950: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1953: if_acmpne -> 2023
/*     */     //   1956: aload_3
/*     */     //   1957: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1960: ifeq -> 2020
/*     */     //   1963: aload_3
/*     */     //   1964: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1967: astore #46
/*     */     //   1969: aload_2
/*     */     //   1970: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1973: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1976: astore #47
/*     */     //   1978: aload #47
/*     */     //   1980: aload_2
/*     */     //   1981: invokevirtual m_41613_ : ()I
/*     */     //   1984: invokevirtual m_41764_ : (I)V
/*     */     //   1987: aload #46
/*     */     //   1989: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
/*     */     //   1992: aload #47
/*     */     //   1994: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1997: aload #46
/*     */     //   1999: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2002: ifeq -> 2020
/*     */     //   2005: aload #46
/*     */     //   2007: checkcast net/minecraft/world/entity/player/Player
/*     */     //   2010: astore #48
/*     */     //   2012: aload #48
/*     */     //   2014: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   2017: invokevirtual m_6596_ : ()V
/*     */     //   2020: goto -> 2107
/*     */     //   2023: aload_3
/*     */     //   2024: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2027: ifeq -> 2107
/*     */     //   2030: aload_3
/*     */     //   2031: checkcast net/minecraft/world/entity/player/Player
/*     */     //   2034: astore #46
/*     */     //   2036: aload_1
/*     */     //   2037: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2040: ifeq -> 2057
/*     */     //   2043: aload_1
/*     */     //   2044: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2047: astore #48
/*     */     //   2049: aload #48
/*     */     //   2051: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   2054: goto -> 2060
/*     */     //   2057: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   2060: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   2063: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   2066: astore #47
/*     */     //   2068: aload #47
/*     */     //   2070: aload_1
/*     */     //   2071: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2074: ifeq -> 2091
/*     */     //   2077: aload_1
/*     */     //   2078: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2081: astore #48
/*     */     //   2083: aload #48
/*     */     //   2085: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   2088: goto -> 2094
/*     */     //   2091: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   2094: invokevirtual m_41613_ : ()I
/*     */     //   2097: invokevirtual m_41764_ : (I)V
/*     */     //   2100: aload #46
/*     */     //   2102: aload #47
/*     */     //   2104: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   2107: aload_3
/*     */     //   2108: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2111: ifeq -> 2153
/*     */     //   2114: aload_3
/*     */     //   2115: checkcast net/minecraft/world/entity/player/Player
/*     */     //   2118: astore #44
/*     */     //   2120: aload #44
/*     */     //   2122: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
/*     */     //   2125: aload_2
/*     */     //   2126: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   2129: new net/mcreator/jujutsucraft/procedures/ThrowingItemOnEntityTickUpdateProcedure$1
/*     */     //   2132: dup
/*     */     //   2133: invokespecial <init> : ()V
/*     */     //   2136: aload_3
/*     */     //   2137: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   2140: ifeq -> 2148
/*     */     //   2143: bipush #10
/*     */     //   2145: goto -> 2150
/*     */     //   2148: bipush #10
/*     */     //   2150: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
/*     */     //   2153: aload_3
/*     */     //   2154: astore #44
/*     */     //   2156: aload #44
/*     */     //   2158: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2161: invokevirtual m_5776_ : ()Z
/*     */     //   2164: ifne -> 2259
/*     */     //   2167: aload #44
/*     */     //   2169: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2172: ifnull -> 2259
/*     */     //   2175: aload #44
/*     */     //   2177: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2180: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*     */     //   2183: new net/minecraft/commands/CommandSourceStack
/*     */     //   2186: dup
/*     */     //   2187: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*     */     //   2190: aload #44
/*     */     //   2192: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2195: aload #44
/*     */     //   2197: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*     */     //   2200: aload #44
/*     */     //   2202: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2205: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   2208: ifeq -> 2222
/*     */     //   2211: aload #44
/*     */     //   2213: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2216: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   2219: goto -> 2223
/*     */     //   2222: aconst_null
/*     */     //   2223: iconst_4
/*     */     //   2224: aload #44
/*     */     //   2226: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   2229: invokeinterface getString : ()Ljava/lang/String;
/*     */     //   2234: aload #44
/*     */     //   2236: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   2239: aload #44
/*     */     //   2241: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2244: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2247: aload #44
/*     */     //   2249: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   2252: ldc_w 'playsound minecraft:entity.item.pickup player @s'
/*     */     //   2255: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*     */     //   2258: pop
/*     */     //   2259: aload_1
/*     */     //   2260: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2263: ifeq -> 2319
/*     */     //   2266: aload_1
/*     */     //   2267: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2270: astore #44
/*     */     //   2272: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   2275: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   2278: astore #45
/*     */     //   2280: aload #45
/*     */     //   2282: iconst_1
/*     */     //   2283: invokevirtual m_41764_ : (I)V
/*     */     //   2286: aload #44
/*     */     //   2288: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*     */     //   2291: aload #45
/*     */     //   2293: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   2296: aload #44
/*     */     //   2298: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2301: ifeq -> 2319
/*     */     //   2304: aload #44
/*     */     //   2306: checkcast net/minecraft/world/entity/player/Player
/*     */     //   2309: astore #46
/*     */     //   2311: aload #46
/*     */     //   2313: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   2316: invokevirtual m_6596_ : ()V
/*     */     //   2319: aload_1
/*     */     //   2320: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2323: invokevirtual m_5776_ : ()Z
/*     */     //   2326: ifne -> 2458
/*     */     //   2329: aload_1
/*     */     //   2330: invokevirtual m_146870_ : ()V
/*     */     //   2333: goto -> 2458
/*     */     //   2336: aload_1
/*     */     //   2337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2340: ldc 'cnt_life'
/*     */     //   2342: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2345: ldc2_w 100.0
/*     */     //   2348: dcmpl
/*     */     //   2349: ifle -> 2458
/*     */     //   2352: aload_1
/*     */     //   2353: astore #44
/*     */     //   2355: aload #44
/*     */     //   2357: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2360: invokevirtual m_5776_ : ()Z
/*     */     //   2363: ifne -> 2458
/*     */     //   2366: aload #44
/*     */     //   2368: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2371: ifnull -> 2458
/*     */     //   2374: aload #44
/*     */     //   2376: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2379: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*     */     //   2382: new net/minecraft/commands/CommandSourceStack
/*     */     //   2385: dup
/*     */     //   2386: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*     */     //   2389: aload #44
/*     */     //   2391: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2394: aload #44
/*     */     //   2396: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*     */     //   2399: aload #44
/*     */     //   2401: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2404: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   2407: ifeq -> 2421
/*     */     //   2410: aload #44
/*     */     //   2412: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2415: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   2418: goto -> 2422
/*     */     //   2421: aconst_null
/*     */     //   2422: iconst_4
/*     */     //   2423: aload #44
/*     */     //   2425: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   2428: invokeinterface getString : ()Ljava/lang/String;
/*     */     //   2433: aload #44
/*     */     //   2435: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   2438: aload #44
/*     */     //   2440: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2443: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   2446: aload #44
/*     */     //   2448: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   2451: ldc_w 'kill @s'
/*     */     //   2454: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*     */     //   2457: pop
/*     */     //   2458: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #36	-> 0
/*     */     //   #37	-> 4
/*     */     //   #38	-> 5
/*     */     //   #39	-> 9
/*     */     //   #40	-> 11
/*     */     //   #41	-> 14
/*     */     //   #42	-> 17
/*     */     //   #43	-> 20
/*     */     //   #44	-> 23
/*     */     //   #45	-> 26
/*     */     //   #46	-> 29
/*     */     //   #47	-> 32
/*     */     //   #48	-> 35
/*     */     //   #49	-> 38
/*     */     //   #50	-> 41
/*     */     //   #51	-> 44
/*     */     //   #52	-> 47
/*     */     //   #53	-> 50
/*     */     //   #54	-> 53
/*     */     //   #55	-> 56
/*     */     //   #56	-> 59
/*     */     //   #57	-> 62
/*     */     //   #58	-> 65
/*     */     //   #59	-> 68
/*     */     //   #60	-> 71
/*     */     //   #61	-> 74
/*     */     //   #62	-> 94
/*     */     //   #63	-> 109
/*     */     //   #64	-> 123
/*     */     //   #65	-> 130
/*     */     //   #66	-> 141
/*     */     //   #69	-> 143
/*     */     //   #70	-> 160
/*     */     //   #71	-> 210
/*     */     //   #72	-> 216
/*     */     //   #73	-> 222
/*     */     //   #74	-> 228
/*     */     //   #75	-> 244
/*     */     //   #77	-> 272
/*     */     //   #78	-> 310
/*     */     //   #79	-> 320
/*     */     //   #80	-> 328
/*     */     //   #81	-> 349
/*     */     //   #82	-> 368
/*     */     //   #83	-> 389
/*     */     //   #84	-> 402
/*     */     //   #85	-> 410
/*     */     //   #86	-> 454
/*     */     //   #85	-> 465
/*     */     //   #88	-> 471
/*     */     //   #89	-> 511
/*     */     //   #88	-> 523
/*     */     //   #92	-> 526
/*     */     //   #94	-> 563
/*     */     //   #95	-> 569
/*     */     //   #96	-> 575
/*     */     //   #97	-> 581
/*     */     //   #98	-> 588
/*     */     //   #99	-> 601
/*     */     //   #100	-> 612
/*     */     //   #101	-> 633
/*     */     //   #102	-> 644
/*     */     //   #103	-> 666
/*     */     //   #104	-> 671
/*     */     //   #105	-> 678
/*     */     //   #106	-> 688
/*     */     //   #107	-> 698
/*     */     //   #109	-> 708
/*     */     //   #110	-> 749
/*     */     //   #111	-> 790
/*     */     //   #112	-> 831
/*     */     //   #113	-> 853
/*     */     //   #114	-> 858
/*     */     //   #115	-> 865
/*     */     //   #116	-> 875
/*     */     //   #117	-> 885
/*     */     //   #119	-> 895
/*     */     //   #120	-> 918
/*     */     //   #121	-> 941
/*     */     //   #124	-> 964
/*     */     //   #125	-> 976
/*     */     //   #126	-> 988
/*     */     //   #127	-> 1000
/*     */     //   #128	-> 1017
/*     */     //   #129	-> 1039
/*     */     //   #130	-> 1046
/*     */     //   #131	-> 1053
/*     */     //   #132	-> 1060
/*     */     //   #134	-> 1067
/*     */     //   #135	-> 1082
/*     */     //   #136	-> 1087
/*     */     //   #137	-> 1103
/*     */     //   #138	-> 1136
/*     */     //   #139	-> 1152
/*     */     //   #140	-> 1165
/*     */     //   #141	-> 1176
/*     */     //   #142	-> 1187
/*     */     //   #143	-> 1198
/*     */     //   #144	-> 1237
/*     */     //   #145	-> 1252
/*     */     //   #146	-> 1283
/*     */     //   #147	-> 1312
/*     */     //   #148	-> 1323
/*     */     //   #149	-> 1334
/*     */     //   #150	-> 1375
/*     */     //   #153	-> 1378
/*     */     //   #154	-> 1391
/*     */     //   #155	-> 1407
/*     */     //   #156	-> 1412
/*     */     //   #158	-> 1419
/*     */     //   #159	-> 1434
/*     */     //   #160	-> 1477
/*     */     //   #161	-> 1508
/*     */     //   #162	-> 1514
/*     */     //   #163	-> 1522
/*     */     //   #164	-> 1557
/*     */     //   #165	-> 1577
/*     */     //   #166	-> 1580
/*     */     //   #167	-> 1604
/*     */     //   #172	-> 1607
/*     */     //   #179	-> 1610
/*     */     //   #180	-> 1615
/*     */     //   #182	-> 1618
/*     */     //   #183	-> 1625
/*     */     //   #184	-> 1632
/*     */     //   #134	-> 1639
/*     */     //   #186	-> 1645
/*     */     //   #187	-> 1656
/*     */     //   #188	-> 1669
/*     */     //   #190	-> 1703
/*     */     //   #191	-> 1716
/*     */     //   #192	-> 1732
/*     */     //   #195	-> 1756
/*     */     //   #196	-> 1771
/*     */     //   #197	-> 1793
/*     */     //   #198	-> 1810
/*     */     //   #199	-> 1817
/*     */     //   #200	-> 1853
/*     */     //   #201	-> 1866
/*     */     //   #202	-> 1875
/*     */     //   #203	-> 1884
/*     */     //   #204	-> 1894
/*     */     //   #205	-> 1909
/*     */     //   #206	-> 1917
/*     */     //   #207	-> 1920
/*     */     //   #208	-> 1956
/*     */     //   #209	-> 1969
/*     */     //   #210	-> 1978
/*     */     //   #211	-> 1987
/*     */     //   #212	-> 1997
/*     */     //   #213	-> 2012
/*     */     //   #214	-> 2020
/*     */     //   #216	-> 2023
/*     */     //   #217	-> 2036
/*     */     //   #218	-> 2068
/*     */     //   #219	-> 2100
/*     */     //   #222	-> 2107
/*     */     //   #223	-> 2120
/*     */     //   #233	-> 2129
/*     */     //   #223	-> 2150
/*     */     //   #235	-> 2153
/*     */     //   #236	-> 2156
/*     */     //   #237	-> 2175
/*     */     //   #238	-> 2226
/*     */     //   #237	-> 2255
/*     */     //   #241	-> 2259
/*     */     //   #242	-> 2272
/*     */     //   #243	-> 2280
/*     */     //   #244	-> 2286
/*     */     //   #245	-> 2296
/*     */     //   #246	-> 2311
/*     */     //   #248	-> 2319
/*     */     //   #249	-> 2329
/*     */     //   #253	-> 2336
/*     */     //   #255	-> 2352
/*     */     //   #256	-> 2355
/*     */     //   #257	-> 2374
/*     */     //   #258	-> 2425
/*     */     //   #257	-> 2454
/*     */     //   #263	-> 2458
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   173	25	44	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   257	8	44	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   402	124	44	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1508	99	48	entityiterator	Lnet/minecraft/world/entity/Entity;
/*     */     //   1434	176	45	_center	Lnet/minecraft/world/phys/Vec3;
/*     */     //   1477	133	46	_entfound	Ljava/util/List;
/*     */     //   1070	575	44	index0	I
/*     */     //   1682	8	44	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1830	8	44	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1909	8	48	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1875	42	47	_setstack	Lnet/minecraft/world/item/ItemStack;
/*     */     //   1866	51	46	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1933	8	45	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2012	8	48	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1978	42	47	_setstack	Lnet/minecraft/world/item/ItemStack;
/*     */     //   1969	51	46	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2049	8	48	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2083	8	48	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2068	39	47	_setstack	Lnet/minecraft/world/item/ItemStack;
/*     */     //   2036	71	46	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   2120	33	44	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   2156	103	44	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   2311	8	46	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   2280	39	45	_setstack	Lnet/minecraft/world/item/ItemStack;
/*     */     //   2272	47	44	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2355	103	44	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   0	2459	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	2459	1	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   9	2450	2	item_a	Lnet/minecraft/world/item/ItemStack;
/*     */     //   11	2448	3	owner_entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   14	2445	4	strength	D
/*     */     //   17	2442	6	d	D
/*     */     //   20	2439	8	range	D
/*     */     //   23	2436	10	x_pos	D
/*     */     //   26	2433	12	z_pos	D
/*     */     //   29	2430	14	yaw	D
/*     */     //   32	2427	16	speed	D
/*     */     //   35	2424	18	dis	D
/*     */     //   38	2421	20	CNT6	D
/*     */     //   41	2418	22	y_power	D
/*     */     //   44	2415	24	z_power	D
/*     */     //   47	2412	26	weapon_size	D
/*     */     //   50	2409	28	x_power	D
/*     */     //   53	2406	30	attack_reach	D
/*     */     //   56	2403	32	pitch	D
/*     */     //   59	2400	34	y_pos	D
/*     */     //   62	2397	36	vx	D
/*     */     //   65	2394	38	vy	D
/*     */     //   68	2391	40	vz	D
/*     */     //   71	2388	42	logic_a	Z
/*     */     //   74	2385	43	logic_b	Z
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   1477	133	46	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ThrowingItemOnEntityTickUpdateProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */