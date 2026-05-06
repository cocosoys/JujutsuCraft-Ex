/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.BulletCannonProjectileEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class RikaBlastProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload #7
/*     */     //   2: ifnonnull -> 6
/*     */     //   5: return
/*     */     //   6: iconst_0
/*     */     //   7: istore #8
/*     */     //   9: iconst_0
/*     */     //   10: istore #9
/*     */     //   12: dconst_0
/*     */     //   13: dstore #10
/*     */     //   15: dconst_0
/*     */     //   16: dstore #12
/*     */     //   18: dconst_0
/*     */     //   19: dstore #14
/*     */     //   21: dconst_0
/*     */     //   22: dstore #16
/*     */     //   24: dconst_0
/*     */     //   25: dstore #18
/*     */     //   27: dconst_0
/*     */     //   28: dstore #20
/*     */     //   30: dconst_0
/*     */     //   31: dstore #22
/*     */     //   33: dconst_0
/*     */     //   34: dstore #24
/*     */     //   36: dconst_0
/*     */     //   37: dstore #26
/*     */     //   39: aload #7
/*     */     //   41: instanceof net/mcreator/jujutsucraft/entity/RikaEntity
/*     */     //   44: ifeq -> 54
/*     */     //   47: aload #7
/*     */     //   49: ldc 'pure_love'
/*     */     //   51: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
/*     */     //   54: aload #7
/*     */     //   56: instanceof net/mcreator/jujutsucraft/entity/Rika2Entity
/*     */     //   59: ifeq -> 69
/*     */     //   62: aload #7
/*     */     //   64: ldc 'pure_love'
/*     */     //   66: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
/*     */     //   69: aload #7
/*     */     //   71: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   74: ldc 'cnt1'
/*     */     //   76: aload #7
/*     */     //   78: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   81: ldc 'cnt1'
/*     */     //   83: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   86: dconst_1
/*     */     //   87: dadd
/*     */     //   88: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   91: aload #7
/*     */     //   93: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   96: ifeq -> 138
/*     */     //   99: aload #7
/*     */     //   101: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   104: astore #28
/*     */     //   106: aload #28
/*     */     //   108: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   111: invokevirtual m_5776_ : ()Z
/*     */     //   114: ifne -> 138
/*     */     //   117: aload #28
/*     */     //   119: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   122: dup
/*     */     //   123: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   126: bipush #10
/*     */     //   128: iconst_5
/*     */     //   129: iconst_0
/*     */     //   130: iconst_0
/*     */     //   131: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   134: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   137: pop
/*     */     //   138: aload #7
/*     */     //   140: invokevirtual m_146908_ : ()F
/*     */     //   143: ldc 90.0
/*     */     //   145: fadd
/*     */     //   146: f2d
/*     */     //   147: invokestatic toRadians : (D)D
/*     */     //   150: dstore #16
/*     */     //   152: aload #7
/*     */     //   154: invokevirtual m_146909_ : ()F
/*     */     //   157: f2d
/*     */     //   158: invokestatic toRadians : (D)D
/*     */     //   161: dstore #18
/*     */     //   163: aload #7
/*     */     //   165: invokevirtual m_20185_ : ()D
/*     */     //   168: dload #16
/*     */     //   170: invokestatic cos : (D)D
/*     */     //   173: dload #18
/*     */     //   175: invokestatic cos : (D)D
/*     */     //   178: dmul
/*     */     //   179: fconst_1
/*     */     //   180: aload #7
/*     */     //   182: invokevirtual m_20205_ : ()F
/*     */     //   185: fadd
/*     */     //   186: f2d
/*     */     //   187: dmul
/*     */     //   188: dadd
/*     */     //   189: dstore #10
/*     */     //   191: aload #7
/*     */     //   193: invokevirtual m_20186_ : ()D
/*     */     //   196: aload #7
/*     */     //   198: invokevirtual m_20206_ : ()F
/*     */     //   201: f2d
/*     */     //   202: ldc2_w 0.6
/*     */     //   205: dmul
/*     */     //   206: dadd
/*     */     //   207: dload #18
/*     */     //   209: invokestatic sin : (D)D
/*     */     //   212: ldc2_w -1.0
/*     */     //   215: dmul
/*     */     //   216: fconst_1
/*     */     //   217: aload #7
/*     */     //   219: invokevirtual m_20205_ : ()F
/*     */     //   222: fadd
/*     */     //   223: f2d
/*     */     //   224: dmul
/*     */     //   225: dadd
/*     */     //   226: dstore #12
/*     */     //   228: aload #7
/*     */     //   230: invokevirtual m_20189_ : ()D
/*     */     //   233: dload #16
/*     */     //   235: invokestatic sin : (D)D
/*     */     //   238: dload #18
/*     */     //   240: invokestatic cos : (D)D
/*     */     //   243: dmul
/*     */     //   244: fconst_1
/*     */     //   245: aload #7
/*     */     //   247: invokevirtual m_20205_ : ()F
/*     */     //   250: fadd
/*     */     //   251: f2d
/*     */     //   252: dmul
/*     */     //   253: dadd
/*     */     //   254: dstore #14
/*     */     //   256: dconst_1
/*     */     //   257: aload #7
/*     */     //   259: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   262: ldc 'cnt6'
/*     */     //   264: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   267: ldc2_w 0.1
/*     */     //   270: dmul
/*     */     //   271: dadd
/*     */     //   272: dstore #26
/*     */     //   274: aload #7
/*     */     //   276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   279: ldc 'cnt1'
/*     */     //   281: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   284: ldc2_w 10.0
/*     */     //   287: dcmpg
/*     */     //   288: ifge -> 1373
/*     */     //   291: aload #7
/*     */     //   293: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   296: ifeq -> 353
/*     */     //   299: aload #7
/*     */     //   301: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   304: astore #28
/*     */     //   306: aload #28
/*     */     //   308: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   311: invokevirtual m_5776_ : ()Z
/*     */     //   314: ifne -> 353
/*     */     //   317: aload #28
/*     */     //   319: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   322: dup
/*     */     //   323: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   326: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   329: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   332: aload #7
/*     */     //   334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   337: ldc 'COOLDOWN_TICKS'
/*     */     //   339: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   342: d2i
/*     */     //   343: iconst_0
/*     */     //   344: iconst_0
/*     */     //   345: iconst_0
/*     */     //   346: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   349: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   352: pop
/*     */     //   353: aload #7
/*     */     //   355: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   358: ldc 'cnt1'
/*     */     //   360: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   363: dconst_1
/*     */     //   364: dcmpl
/*     */     //   365: ifne -> 491
/*     */     //   368: aload #7
/*     */     //   370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   373: ldc 'cnt6'
/*     */     //   375: aload #7
/*     */     //   377: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   380: ldc 'cnt6'
/*     */     //   382: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   385: ldc2_w -2.5
/*     */     //   388: invokestatic min : (DD)D
/*     */     //   391: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   394: aload_0
/*     */     //   395: instanceof net/minecraft/world/level/Level
/*     */     //   398: ifeq -> 491
/*     */     //   401: aload_0
/*     */     //   402: checkcast net/minecraft/world/level/Level
/*     */     //   405: astore #28
/*     */     //   407: aload #28
/*     */     //   409: invokevirtual m_5776_ : ()Z
/*     */     //   412: ifne -> 456
/*     */     //   415: aload #28
/*     */     //   417: aconst_null
/*     */     //   418: dload_1
/*     */     //   419: dload_3
/*     */     //   420: dload #5
/*     */     //   422: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   425: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   428: new net/minecraft/resources/ResourceLocation
/*     */     //   431: dup
/*     */     //   432: ldc 'entity.wither.shoot'
/*     */     //   434: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   437: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   442: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   445: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   448: fconst_1
/*     */     //   449: fconst_1
/*     */     //   450: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   453: goto -> 491
/*     */     //   456: aload #28
/*     */     //   458: dload_1
/*     */     //   459: dload_3
/*     */     //   460: dload #5
/*     */     //   462: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   465: new net/minecraft/resources/ResourceLocation
/*     */     //   468: dup
/*     */     //   469: ldc 'entity.wither.shoot'
/*     */     //   471: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   474: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   479: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   482: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   485: fconst_1
/*     */     //   486: fconst_1
/*     */     //   487: iconst_0
/*     */     //   488: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   491: aload #7
/*     */     //   493: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   496: ldc 'cnt6'
/*     */     //   498: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   501: ldc2_w 2.5
/*     */     //   504: dcmpl
/*     */     //   505: iflt -> 556
/*     */     //   508: aload_0
/*     */     //   509: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   512: ifeq -> 553
/*     */     //   515: aload_0
/*     */     //   516: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   519: astore #28
/*     */     //   521: aload #28
/*     */     //   523: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   526: dload #10
/*     */     //   528: dload #12
/*     */     //   530: dload #14
/*     */     //   532: dconst_1
/*     */     //   533: dload #26
/*     */     //   535: dadd
/*     */     //   536: d2i
/*     */     //   537: ldc2_w 0.05
/*     */     //   540: ldc2_w 0.05
/*     */     //   543: ldc2_w 0.05
/*     */     //   546: ldc2_w 0.05
/*     */     //   549: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   552: pop
/*     */     //   553: goto -> 601
/*     */     //   556: aload_0
/*     */     //   557: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   560: ifeq -> 601
/*     */     //   563: aload_0
/*     */     //   564: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   567: astore #28
/*     */     //   569: aload #28
/*     */     //   571: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   574: dload #10
/*     */     //   576: dload #12
/*     */     //   578: dload #14
/*     */     //   580: dconst_1
/*     */     //   581: dload #26
/*     */     //   583: dmul
/*     */     //   584: d2i
/*     */     //   585: ldc2_w 0.05
/*     */     //   588: ldc2_w 0.05
/*     */     //   591: ldc2_w 0.05
/*     */     //   594: ldc2_w 0.05
/*     */     //   597: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   600: pop
/*     */     //   601: aload #7
/*     */     //   603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   606: ldc 'cnt1'
/*     */     //   608: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   611: ldc2_w 8.0
/*     */     //   614: dcmpl
/*     */     //   615: iflt -> 1124
/*     */     //   618: aload #7
/*     */     //   620: instanceof net/minecraft/world/entity/Mob
/*     */     //   623: ifeq -> 641
/*     */     //   626: aload #7
/*     */     //   628: checkcast net/minecraft/world/entity/Mob
/*     */     //   631: astore #28
/*     */     //   633: aload #28
/*     */     //   635: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   638: goto -> 642
/*     */     //   641: aconst_null
/*     */     //   642: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   645: ifeq -> 856
/*     */     //   648: aload #7
/*     */     //   650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   653: ldc 'PRESS_Z'
/*     */     //   655: iconst_0
/*     */     //   656: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   659: aload #7
/*     */     //   661: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   664: ldc2_w 8.0
/*     */     //   667: dcmpl
/*     */     //   668: ifle -> 828
/*     */     //   671: aload #7
/*     */     //   673: instanceof net/minecraft/world/entity/Mob
/*     */     //   676: ifeq -> 694
/*     */     //   679: aload #7
/*     */     //   681: checkcast net/minecraft/world/entity/Mob
/*     */     //   684: astore #29
/*     */     //   686: aload #29
/*     */     //   688: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   691: goto -> 695
/*     */     //   694: aconst_null
/*     */     //   695: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   698: ldc 'skill'
/*     */     //   700: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   703: dconst_0
/*     */     //   704: dcmpl
/*     */     //   705: ifeq -> 817
/*     */     //   708: aload #7
/*     */     //   710: instanceof net/minecraft/world/entity/Mob
/*     */     //   713: ifeq -> 731
/*     */     //   716: aload #7
/*     */     //   718: checkcast net/minecraft/world/entity/Mob
/*     */     //   721: astore #30
/*     */     //   723: aload #30
/*     */     //   725: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   728: goto -> 732
/*     */     //   731: aconst_null
/*     */     //   732: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   735: ldc 'skill'
/*     */     //   737: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   740: dconst_0
/*     */     //   741: dcmpl
/*     */     //   742: ifeq -> 780
/*     */     //   745: aload #7
/*     */     //   747: instanceof net/minecraft/world/entity/Mob
/*     */     //   750: ifeq -> 768
/*     */     //   753: aload #7
/*     */     //   755: checkcast net/minecraft/world/entity/Mob
/*     */     //   758: astore #31
/*     */     //   760: aload #31
/*     */     //   762: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   765: goto -> 769
/*     */     //   768: aconst_null
/*     */     //   769: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   772: ldc 'attack'
/*     */     //   774: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   777: ifne -> 817
/*     */     //   780: aload #7
/*     */     //   782: instanceof net/minecraft/world/entity/Mob
/*     */     //   785: ifeq -> 803
/*     */     //   788: aload #7
/*     */     //   790: checkcast net/minecraft/world/entity/Mob
/*     */     //   793: astore #32
/*     */     //   795: aload #32
/*     */     //   797: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   800: goto -> 804
/*     */     //   803: aconst_null
/*     */     //   804: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   807: ldc 'Damage'
/*     */     //   809: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   812: dconst_0
/*     */     //   813: dcmpl
/*     */     //   814: ifne -> 828
/*     */     //   817: aload #7
/*     */     //   819: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   822: ldc 'PRESS_Z'
/*     */     //   824: iconst_1
/*     */     //   825: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   828: aload #7
/*     */     //   830: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   833: ldc 'cnt6'
/*     */     //   835: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   838: ldc2_w 2.5
/*     */     //   841: dcmpl
/*     */     //   842: iflt -> 856
/*     */     //   845: aload #7
/*     */     //   847: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   850: ldc 'PRESS_Z'
/*     */     //   852: iconst_0
/*     */     //   853: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   856: aload #7
/*     */     //   858: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   861: ldc 'PRESS_Z'
/*     */     //   863: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   866: ifeq -> 1124
/*     */     //   869: aload #7
/*     */     //   871: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   874: ldc 'cnt1'
/*     */     //   876: aload #7
/*     */     //   878: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   881: ldc 'cnt1'
/*     */     //   883: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   886: ldc2_w 8.0
/*     */     //   889: invokestatic min : (DD)D
/*     */     //   892: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   895: aload #7
/*     */     //   897: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   900: ldc 'cnt6'
/*     */     //   902: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   905: ldc2_w 2.5
/*     */     //   908: dcmpl
/*     */     //   909: ifle -> 966
/*     */     //   912: aload_0
/*     */     //   913: instanceof net/minecraft/world/level/Level
/*     */     //   916: ifeq -> 950
/*     */     //   919: aload_0
/*     */     //   920: checkcast net/minecraft/world/level/Level
/*     */     //   923: astore #28
/*     */     //   925: aload #28
/*     */     //   927: invokevirtual m_5776_ : ()Z
/*     */     //   930: ifne -> 950
/*     */     //   933: aload #28
/*     */     //   935: aconst_null
/*     */     //   936: dload #10
/*     */     //   938: dload #12
/*     */     //   940: dload #14
/*     */     //   942: fconst_0
/*     */     //   943: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   946: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   949: pop
/*     */     //   950: aload #7
/*     */     //   952: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   955: ldc 'cnt6'
/*     */     //   957: ldc2_w 2.5
/*     */     //   960: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   963: goto -> 1124
/*     */     //   966: aload #7
/*     */     //   968: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   971: ldc 'cnt6'
/*     */     //   973: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   976: ldc2_w 2.5
/*     */     //   979: dcmpl
/*     */     //   980: ifne -> 999
/*     */     //   983: aload #7
/*     */     //   985: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   988: ldc 'cnt6'
/*     */     //   990: ldc2_w 2.5
/*     */     //   993: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   996: goto -> 1124
/*     */     //   999: aload #7
/*     */     //   1001: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1004: ldc 'cnt6'
/*     */     //   1006: aload #7
/*     */     //   1008: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1011: ldc 'cnt6'
/*     */     //   1013: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1016: ldc2_w 0.1
/*     */     //   1019: dadd
/*     */     //   1020: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1023: aload #7
/*     */     //   1025: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1028: ldc 'cnt6'
/*     */     //   1030: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1033: ldc2_w 2.5
/*     */     //   1036: dcmpl
/*     */     //   1037: ifne -> 1064
/*     */     //   1040: aload #7
/*     */     //   1042: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1045: ldc 'cnt6'
/*     */     //   1047: aload #7
/*     */     //   1049: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1052: ldc 'cnt6'
/*     */     //   1054: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1057: ldc2_w 0.01
/*     */     //   1060: dadd
/*     */     //   1061: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1064: aload #7
/*     */     //   1066: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1069: ifeq -> 1124
/*     */     //   1072: aload #7
/*     */     //   1074: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   1077: aconst_null
/*     */     //   1078: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   1081: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1084: dup
/*     */     //   1085: invokespecial <init> : ()V
/*     */     //   1088: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   1091: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1094: getfield PlayerCursePowerChange : D
/*     */     //   1097: ldc2_w 2.0
/*     */     //   1100: dsub
/*     */     //   1101: dstore #28
/*     */     //   1103: aload #7
/*     */     //   1105: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   1108: aconst_null
/*     */     //   1109: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   1112: dload #28
/*     */     //   1114: aload #7
/*     */     //   1116: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   1121: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   1124: aload #7
/*     */     //   1126: instanceof net/minecraft/world/entity/Mob
/*     */     //   1129: ifeq -> 1147
/*     */     //   1132: aload #7
/*     */     //   1134: checkcast net/minecraft/world/entity/Mob
/*     */     //   1137: astore #28
/*     */     //   1139: aload #28
/*     */     //   1141: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1144: goto -> 1148
/*     */     //   1147: aconst_null
/*     */     //   1148: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1151: ifeq -> 2020
/*     */     //   1154: aload #7
/*     */     //   1156: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1159: ldc 'cnt1'
/*     */     //   1161: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1164: ldc2_w 5.0
/*     */     //   1167: dcmpg
/*     */     //   1168: iflt -> 1205
/*     */     //   1171: aload #7
/*     */     //   1173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1176: ldc 'cnt1'
/*     */     //   1178: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1181: ldc2_w 5.0
/*     */     //   1184: dcmpl
/*     */     //   1185: iflt -> 2020
/*     */     //   1188: aload #7
/*     */     //   1190: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1193: ldc 'cnt6'
/*     */     //   1195: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1198: ldc2_w 4.0
/*     */     //   1201: dcmpg
/*     */     //   1202: ifge -> 2020
/*     */     //   1205: aload #7
/*     */     //   1207: instanceof net/minecraft/world/entity/Mob
/*     */     //   1210: ifeq -> 1228
/*     */     //   1213: aload #7
/*     */     //   1215: checkcast net/minecraft/world/entity/Mob
/*     */     //   1218: astore #29
/*     */     //   1220: aload #29
/*     */     //   1222: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1225: goto -> 1229
/*     */     //   1228: aconst_null
/*     */     //   1229: invokevirtual m_20185_ : ()D
/*     */     //   1232: aload #7
/*     */     //   1234: instanceof net/minecraft/world/entity/Mob
/*     */     //   1237: ifeq -> 1255
/*     */     //   1240: aload #7
/*     */     //   1242: checkcast net/minecraft/world/entity/Mob
/*     */     //   1245: astore #30
/*     */     //   1247: aload #30
/*     */     //   1249: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1252: goto -> 1256
/*     */     //   1255: aconst_null
/*     */     //   1256: invokevirtual m_20186_ : ()D
/*     */     //   1259: aload #7
/*     */     //   1261: instanceof net/minecraft/world/entity/Mob
/*     */     //   1264: ifeq -> 1282
/*     */     //   1267: aload #7
/*     */     //   1269: checkcast net/minecraft/world/entity/Mob
/*     */     //   1272: astore #29
/*     */     //   1274: aload #29
/*     */     //   1276: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1279: goto -> 1283
/*     */     //   1282: aconst_null
/*     */     //   1283: invokevirtual m_20206_ : ()F
/*     */     //   1286: f2d
/*     */     //   1287: ldc2_w 0.5
/*     */     //   1290: dmul
/*     */     //   1291: dadd
/*     */     //   1292: aload #7
/*     */     //   1294: instanceof net/minecraft/world/entity/Mob
/*     */     //   1297: ifeq -> 1315
/*     */     //   1300: aload #7
/*     */     //   1302: checkcast net/minecraft/world/entity/Mob
/*     */     //   1305: astore #29
/*     */     //   1307: aload #29
/*     */     //   1309: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1312: goto -> 1316
/*     */     //   1315: aconst_null
/*     */     //   1316: invokevirtual m_20189_ : ()D
/*     */     //   1319: aload #7
/*     */     //   1321: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   1324: aload #7
/*     */     //   1326: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1329: ldc_w 'cnt5'
/*     */     //   1332: dconst_1
/*     */     //   1333: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1336: aload #7
/*     */     //   1338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1341: ldc_w 'yaw'
/*     */     //   1344: aload #7
/*     */     //   1346: invokevirtual m_146908_ : ()F
/*     */     //   1349: f2d
/*     */     //   1350: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1353: aload #7
/*     */     //   1355: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1358: ldc_w 'pitch'
/*     */     //   1361: aload #7
/*     */     //   1363: invokevirtual m_146909_ : ()F
/*     */     //   1366: f2d
/*     */     //   1367: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1370: goto -> 2020
/*     */     //   1373: aload #7
/*     */     //   1375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1378: ldc 'cnt1'
/*     */     //   1380: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1383: ldc2_w 25.0
/*     */     //   1386: dload #26
/*     */     //   1388: dmul
/*     */     //   1389: dcmpg
/*     */     //   1390: ifge -> 1985
/*     */     //   1393: aload #7
/*     */     //   1395: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1398: ldc_w 'cnt5'
/*     */     //   1401: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1404: dconst_0
/*     */     //   1405: dcmpl
/*     */     //   1406: ifne -> 1460
/*     */     //   1409: aload #7
/*     */     //   1411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1414: ldc 'cnt1'
/*     */     //   1416: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1419: ldc2_w 10.0
/*     */     //   1422: dcmpl
/*     */     //   1423: ifne -> 1460
/*     */     //   1426: aload #7
/*     */     //   1428: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1431: ldc_w 'yaw'
/*     */     //   1434: aload #7
/*     */     //   1436: invokevirtual m_146908_ : ()F
/*     */     //   1439: f2d
/*     */     //   1440: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1443: aload #7
/*     */     //   1445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1448: ldc_w 'pitch'
/*     */     //   1451: aload #7
/*     */     //   1453: invokevirtual m_146909_ : ()F
/*     */     //   1456: f2d
/*     */     //   1457: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1460: aload #7
/*     */     //   1462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1465: ldc_w 'cnt3'
/*     */     //   1468: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1471: ldc2_w 5.0
/*     */     //   1474: dcmpg
/*     */     //   1475: ifge -> 1722
/*     */     //   1478: aload #7
/*     */     //   1480: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1483: ldc_w 'cnt3'
/*     */     //   1486: aload #7
/*     */     //   1488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1491: ldc_w 'cnt3'
/*     */     //   1494: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1497: dconst_1
/*     */     //   1498: dadd
/*     */     //   1499: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1502: aload #7
/*     */     //   1504: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1507: ldc 'cnt6'
/*     */     //   1509: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1512: dstore #24
/*     */     //   1514: aload_0
/*     */     //   1515: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1518: ifeq -> 1580
/*     */     //   1521: aload_0
/*     */     //   1522: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1525: astore #28
/*     */     //   1527: aload #28
/*     */     //   1529: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   1532: dload #10
/*     */     //   1534: dload #12
/*     */     //   1536: dload #14
/*     */     //   1538: dload #24
/*     */     //   1540: ldc2_w 5.0
/*     */     //   1543: dmul
/*     */     //   1544: d2i
/*     */     //   1545: ldc2_w 0.1
/*     */     //   1548: dload #24
/*     */     //   1550: ldc2_w 0.2
/*     */     //   1553: dmul
/*     */     //   1554: dadd
/*     */     //   1555: ldc2_w 0.1
/*     */     //   1558: dload #24
/*     */     //   1560: ldc2_w 0.2
/*     */     //   1563: dmul
/*     */     //   1564: dadd
/*     */     //   1565: ldc2_w 0.1
/*     */     //   1568: dload #24
/*     */     //   1570: ldc2_w 0.2
/*     */     //   1573: dmul
/*     */     //   1574: dadd
/*     */     //   1575: dconst_1
/*     */     //   1576: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   1579: pop
/*     */     //   1580: ldc2_w 0.8
/*     */     //   1583: dstore #18
/*     */     //   1585: iconst_0
/*     */     //   1586: istore #28
/*     */     //   1588: iload #28
/*     */     //   1590: dload #24
/*     */     //   1592: dconst_1
/*     */     //   1593: dadd
/*     */     //   1594: invokestatic round : (D)J
/*     */     //   1597: l2i
/*     */     //   1598: if_icmpge -> 1722
/*     */     //   1601: aload_0
/*     */     //   1602: instanceof net/minecraft/world/level/Level
/*     */     //   1605: ifeq -> 1708
/*     */     //   1608: aload_0
/*     */     //   1609: checkcast net/minecraft/world/level/Level
/*     */     //   1612: astore #29
/*     */     //   1614: aload #29
/*     */     //   1616: invokevirtual m_5776_ : ()Z
/*     */     //   1619: ifne -> 1668
/*     */     //   1622: aload #29
/*     */     //   1624: aconst_null
/*     */     //   1625: dload_1
/*     */     //   1626: dload_3
/*     */     //   1627: dload #5
/*     */     //   1629: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   1632: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1635: new net/minecraft/resources/ResourceLocation
/*     */     //   1638: dup
/*     */     //   1639: ldc_w 'entity.generic.explode'
/*     */     //   1642: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1645: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1650: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1653: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1656: ldc_w 1.2
/*     */     //   1659: dload #18
/*     */     //   1661: d2f
/*     */     //   1662: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   1665: goto -> 1708
/*     */     //   1668: aload #29
/*     */     //   1670: dload_1
/*     */     //   1671: dload_3
/*     */     //   1672: dload #5
/*     */     //   1674: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1677: new net/minecraft/resources/ResourceLocation
/*     */     //   1680: dup
/*     */     //   1681: ldc_w 'entity.generic.explode'
/*     */     //   1684: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1687: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1692: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1695: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1698: ldc_w 1.2
/*     */     //   1701: dload #18
/*     */     //   1703: d2f
/*     */     //   1704: iconst_0
/*     */     //   1705: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   1708: dload #18
/*     */     //   1710: ldc2_w 0.1
/*     */     //   1713: dsub
/*     */     //   1714: dstore #18
/*     */     //   1716: iinc #28, 1
/*     */     //   1719: goto -> 1588
/*     */     //   1722: aload #7
/*     */     //   1724: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1727: ldc 'Damage'
/*     */     //   1729: ldc2_w 2.0
/*     */     //   1732: dload #26
/*     */     //   1734: dmul
/*     */     //   1735: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1738: aload #7
/*     */     //   1740: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1743: aload #7
/*     */     //   1745: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1748: ldc 'Damage'
/*     */     //   1750: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1753: dstore #24
/*     */     //   1755: aload #7
/*     */     //   1757: invokevirtual m_146908_ : ()F
/*     */     //   1760: f2d
/*     */     //   1761: dstore #16
/*     */     //   1763: aload #7
/*     */     //   1765: invokevirtual m_146909_ : ()F
/*     */     //   1768: f2d
/*     */     //   1769: dstore #18
/*     */     //   1771: iconst_0
/*     */     //   1772: istore #28
/*     */     //   1774: iload #28
/*     */     //   1776: i2l
/*     */     //   1777: ldc2_w 4.0
/*     */     //   1780: dload #26
/*     */     //   1782: dmul
/*     */     //   1783: invokestatic round : (D)J
/*     */     //   1786: lcmp
/*     */     //   1787: ifge -> 1912
/*     */     //   1790: aload_0
/*     */     //   1791: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1794: ifeq -> 1906
/*     */     //   1797: aload_0
/*     */     //   1798: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1801: astore #29
/*     */     //   1803: new net/mcreator/jujutsucraft/procedures/RikaBlastProcedure$1
/*     */     //   1806: dup
/*     */     //   1807: invokespecial <init> : ()V
/*     */     //   1810: aload #29
/*     */     //   1812: aload #7
/*     */     //   1814: dload #24
/*     */     //   1816: d2f
/*     */     //   1817: iconst_0
/*     */     //   1818: iconst_1
/*     */     //   1819: invokevirtual getArrow : (Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;FIB)Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1822: astore #30
/*     */     //   1824: aload #30
/*     */     //   1826: dload #10
/*     */     //   1828: dload #12
/*     */     //   1830: dload #14
/*     */     //   1832: invokevirtual m_6034_ : (DDD)V
/*     */     //   1835: aload #30
/*     */     //   1837: aload #7
/*     */     //   1839: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1842: getfield f_82479_ : D
/*     */     //   1845: aload #7
/*     */     //   1847: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1850: getfield f_82480_ : D
/*     */     //   1853: aload #7
/*     */     //   1855: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1858: getfield f_82481_ : D
/*     */     //   1861: ldc2_w 3.0
/*     */     //   1864: dload #26
/*     */     //   1866: dmul
/*     */     //   1867: invokestatic random : ()D
/*     */     //   1870: ldc2_w 0.2
/*     */     //   1873: dmul
/*     */     //   1874: dadd
/*     */     //   1875: d2f
/*     */     //   1876: ldc2_w 4.0
/*     */     //   1879: aload #7
/*     */     //   1881: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1884: ldc 'cnt6'
/*     */     //   1886: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1889: ldc2_w 2.0
/*     */     //   1892: dmul
/*     */     //   1893: dadd
/*     */     //   1894: d2f
/*     */     //   1895: invokevirtual m_6686_ : (DDDFF)V
/*     */     //   1898: aload #29
/*     */     //   1900: aload #30
/*     */     //   1902: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1905: pop
/*     */     //   1906: iinc #28, 1
/*     */     //   1909: goto -> 1774
/*     */     //   1912: aload #7
/*     */     //   1914: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1917: ldc 'Damage'
/*     */     //   1919: ldc2_w 15.0
/*     */     //   1922: dconst_1
/*     */     //   1923: aload #7
/*     */     //   1925: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1928: ldc 'cnt6'
/*     */     //   1930: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1933: ldc2_w 0.1
/*     */     //   1936: dmul
/*     */     //   1937: dadd
/*     */     //   1938: dmul
/*     */     //   1939: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1942: aload #7
/*     */     //   1944: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1947: ldc_w 'Range'
/*     */     //   1950: ldc2_w 4.0
/*     */     //   1953: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1956: aload #7
/*     */     //   1958: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1961: ldc_w 'knockback'
/*     */     //   1964: ldc2_w 2.0
/*     */     //   1967: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1970: aload_0
/*     */     //   1971: dload #10
/*     */     //   1973: dload #12
/*     */     //   1975: dload #14
/*     */     //   1977: aload #7
/*     */     //   1979: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   1982: goto -> 2020
/*     */     //   1985: aload #7
/*     */     //   1987: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1990: ldc 'cnt1'
/*     */     //   1992: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1995: ldc2_w 25.0
/*     */     //   1998: dload #26
/*     */     //   2000: dmul
/*     */     //   2001: ldc2_w 10.0
/*     */     //   2004: dadd
/*     */     //   2005: dcmpl
/*     */     //   2006: ifle -> 2020
/*     */     //   2009: aload #7
/*     */     //   2011: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2014: ldc 'skill'
/*     */     //   2016: dconst_0
/*     */     //   2017: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2020: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #30	-> 0
/*     */     //   #31	-> 5
/*     */     //   #32	-> 6
/*     */     //   #33	-> 9
/*     */     //   #34	-> 12
/*     */     //   #35	-> 15
/*     */     //   #36	-> 18
/*     */     //   #37	-> 21
/*     */     //   #38	-> 24
/*     */     //   #39	-> 27
/*     */     //   #40	-> 30
/*     */     //   #41	-> 33
/*     */     //   #42	-> 36
/*     */     //   #43	-> 39
/*     */     //   #44	-> 47
/*     */     //   #46	-> 54
/*     */     //   #47	-> 62
/*     */     //   #49	-> 69
/*     */     //   #50	-> 91
/*     */     //   #51	-> 117
/*     */     //   #52	-> 138
/*     */     //   #53	-> 152
/*     */     //   #54	-> 163
/*     */     //   #55	-> 191
/*     */     //   #56	-> 228
/*     */     //   #57	-> 256
/*     */     //   #58	-> 274
/*     */     //   #59	-> 291
/*     */     //   #60	-> 317
/*     */     //   #61	-> 353
/*     */     //   #62	-> 368
/*     */     //   #63	-> 394
/*     */     //   #64	-> 407
/*     */     //   #65	-> 415
/*     */     //   #67	-> 456
/*     */     //   #71	-> 491
/*     */     //   #72	-> 508
/*     */     //   #73	-> 521
/*     */     //   #75	-> 556
/*     */     //   #76	-> 569
/*     */     //   #78	-> 601
/*     */     //   #79	-> 618
/*     */     //   #80	-> 648
/*     */     //   #81	-> 659
/*     */     //   #82	-> 671
/*     */     //   #83	-> 708
/*     */     //   #84	-> 745
/*     */     //   #85	-> 780
/*     */     //   #86	-> 817
/*     */     //   #89	-> 828
/*     */     //   #90	-> 845
/*     */     //   #93	-> 856
/*     */     //   #94	-> 869
/*     */     //   #95	-> 895
/*     */     //   #96	-> 912
/*     */     //   #97	-> 933
/*     */     //   #98	-> 950
/*     */     //   #99	-> 966
/*     */     //   #100	-> 983
/*     */     //   #102	-> 999
/*     */     //   #103	-> 1023
/*     */     //   #104	-> 1040
/*     */     //   #106	-> 1064
/*     */     //   #108	-> 1072
/*     */     //   #109	-> 1103
/*     */     //   #118	-> 1124
/*     */     //   #119	-> 1154
/*     */     //   #120	-> 1205
/*     */     //   #121	-> 1232
/*     */     //   #122	-> 1292
/*     */     //   #120	-> 1321
/*     */     //   #123	-> 1324
/*     */     //   #124	-> 1336
/*     */     //   #125	-> 1353
/*     */     //   #128	-> 1373
/*     */     //   #129	-> 1393
/*     */     //   #130	-> 1426
/*     */     //   #131	-> 1443
/*     */     //   #133	-> 1460
/*     */     //   #134	-> 1478
/*     */     //   #135	-> 1502
/*     */     //   #136	-> 1514
/*     */     //   #137	-> 1527
/*     */     //   #138	-> 1580
/*     */     //   #139	-> 1585
/*     */     //   #140	-> 1601
/*     */     //   #141	-> 1614
/*     */     //   #142	-> 1622
/*     */     //   #144	-> 1668
/*     */     //   #147	-> 1708
/*     */     //   #139	-> 1716
/*     */     //   #150	-> 1722
/*     */     //   #151	-> 1738
/*     */     //   #152	-> 1743
/*     */     //   #153	-> 1755
/*     */     //   #154	-> 1763
/*     */     //   #155	-> 1771
/*     */     //   #156	-> 1790
/*     */     //   #157	-> 1803
/*     */     //   #167	-> 1819
/*     */     //   #168	-> 1824
/*     */     //   #169	-> 1835
/*     */     //   #170	-> 1898
/*     */     //   #155	-> 1906
/*     */     //   #173	-> 1912
/*     */     //   #174	-> 1942
/*     */     //   #175	-> 1956
/*     */     //   #176	-> 1970
/*     */     //   #177	-> 1985
/*     */     //   #178	-> 2009
/*     */     //   #180	-> 2020
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   106	32	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   306	47	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   407	84	28	_level	Lnet/minecraft/world/level/Level;
/*     */     //   521	32	28	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   569	32	28	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   633	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   686	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   723	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   760	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   795	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   925	25	28	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1103	21	28	_setval	D
/*     */     //   1139	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1220	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1247	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1274	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1307	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1527	53	28	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1614	94	29	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1588	134	28	index0	I
/*     */     //   1824	82	30	_entityToSpawn	Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1803	103	29	projectileLevel	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1774	138	28	index1	I
/*     */     //   0	2021	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	2021	1	x	D
/*     */     //   0	2021	3	y	D
/*     */     //   0	2021	5	z	D
/*     */     //   0	2021	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   9	2012	8	logic_a	Z
/*     */     //   12	2009	9	pitch	Z
/*     */     //   15	2006	10	x_pos	D
/*     */     //   18	2003	12	y_pos	D
/*     */     //   21	2000	14	z_pos	D
/*     */     //   24	1997	16	yaw	D
/*     */     //   27	1994	18	picth	D
/*     */     //   30	1991	20	yaw2	D
/*     */     //   33	1988	22	pitch2	D
/*     */     //   36	1985	24	damage	D
/*     */     //   39	1982	26	CNT6	D
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\RikaBlastProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */