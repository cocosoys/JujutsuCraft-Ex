/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.BulletHumanProjectileEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class MahitoGunProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload #7
/*     */     //   2: ifnonnull -> 6
/*     */     //   5: return
/*     */     //   6: iconst_0
/*     */     //   7: istore #8
/*     */     //   9: dconst_0
/*     */     //   10: dstore #9
/*     */     //   12: dconst_0
/*     */     //   13: dstore #11
/*     */     //   15: dconst_0
/*     */     //   16: dstore #13
/*     */     //   18: dconst_0
/*     */     //   19: dstore #15
/*     */     //   21: dconst_0
/*     */     //   22: dstore #17
/*     */     //   24: dconst_0
/*     */     //   25: dstore #19
/*     */     //   27: dconst_0
/*     */     //   28: dstore #21
/*     */     //   30: dconst_0
/*     */     //   31: dstore #23
/*     */     //   33: dconst_0
/*     */     //   34: dstore #25
/*     */     //   36: dconst_0
/*     */     //   37: dstore #27
/*     */     //   39: aload #7
/*     */     //   41: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   44: ldc 'cnt1'
/*     */     //   46: aload #7
/*     */     //   48: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   51: ldc 'cnt1'
/*     */     //   53: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   56: dconst_1
/*     */     //   57: dadd
/*     */     //   58: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   61: dconst_1
/*     */     //   62: aload #7
/*     */     //   64: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   67: ldc 'cnt6'
/*     */     //   69: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   72: ldc2_w 0.1
/*     */     //   75: dmul
/*     */     //   76: dadd
/*     */     //   77: dstore #25
/*     */     //   79: aload #7
/*     */     //   81: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   84: ifeq -> 134
/*     */     //   87: aload #7
/*     */     //   89: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   92: astore #29
/*     */     //   94: aload #29
/*     */     //   96: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   99: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   102: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   105: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   108: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   111: ifeq -> 134
/*     */     //   114: aload #29
/*     */     //   116: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   119: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   122: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   125: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   128: ldc2_w 207.0
/*     */     //   131: invokevirtual m_22100_ : (D)V
/*     */     //   134: aload_0
/*     */     //   135: aload #7
/*     */     //   137: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   140: aload #7
/*     */     //   142: instanceof net/minecraft/world/entity/Mob
/*     */     //   145: ifeq -> 163
/*     */     //   148: aload #7
/*     */     //   150: checkcast net/minecraft/world/entity/Mob
/*     */     //   153: astore #29
/*     */     //   155: aload #29
/*     */     //   157: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   160: goto -> 164
/*     */     //   163: aconst_null
/*     */     //   164: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   167: ifeq -> 337
/*     */     //   170: aload #7
/*     */     //   172: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   175: ifeq -> 218
/*     */     //   178: aload #7
/*     */     //   180: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   183: astore #30
/*     */     //   185: aload #30
/*     */     //   187: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   190: invokevirtual m_5776_ : ()Z
/*     */     //   193: ifne -> 218
/*     */     //   196: aload #30
/*     */     //   198: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   201: dup
/*     */     //   202: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   205: bipush #10
/*     */     //   207: bipush #9
/*     */     //   209: iconst_0
/*     */     //   210: iconst_0
/*     */     //   211: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   214: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   217: pop
/*     */     //   218: aload #7
/*     */     //   220: instanceof net/minecraft/world/entity/Mob
/*     */     //   223: ifeq -> 241
/*     */     //   226: aload #7
/*     */     //   228: checkcast net/minecraft/world/entity/Mob
/*     */     //   231: astore #30
/*     */     //   233: aload #30
/*     */     //   235: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   238: goto -> 242
/*     */     //   241: aconst_null
/*     */     //   242: invokevirtual m_20185_ : ()D
/*     */     //   245: aload #7
/*     */     //   247: instanceof net/minecraft/world/entity/Mob
/*     */     //   250: ifeq -> 268
/*     */     //   253: aload #7
/*     */     //   255: checkcast net/minecraft/world/entity/Mob
/*     */     //   258: astore #31
/*     */     //   260: aload #31
/*     */     //   262: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   265: goto -> 269
/*     */     //   268: aconst_null
/*     */     //   269: invokevirtual m_20186_ : ()D
/*     */     //   272: aload #7
/*     */     //   274: instanceof net/minecraft/world/entity/Mob
/*     */     //   277: ifeq -> 295
/*     */     //   280: aload #7
/*     */     //   282: checkcast net/minecraft/world/entity/Mob
/*     */     //   285: astore #30
/*     */     //   287: aload #30
/*     */     //   289: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   292: goto -> 296
/*     */     //   295: aconst_null
/*     */     //   296: invokevirtual m_20206_ : ()F
/*     */     //   299: f2d
/*     */     //   300: ldc2_w 0.5
/*     */     //   303: dmul
/*     */     //   304: dadd
/*     */     //   305: aload #7
/*     */     //   307: instanceof net/minecraft/world/entity/Mob
/*     */     //   310: ifeq -> 328
/*     */     //   313: aload #7
/*     */     //   315: checkcast net/minecraft/world/entity/Mob
/*     */     //   318: astore #30
/*     */     //   320: aload #30
/*     */     //   322: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   325: goto -> 329
/*     */     //   328: aconst_null
/*     */     //   329: invokevirtual m_20189_ : ()D
/*     */     //   332: aload #7
/*     */     //   334: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   337: aload #7
/*     */     //   339: invokevirtual m_146908_ : ()F
/*     */     //   342: ldc 90.0
/*     */     //   344: fadd
/*     */     //   345: f2d
/*     */     //   346: invokestatic toRadians : (D)D
/*     */     //   349: dstore #23
/*     */     //   351: aload #7
/*     */     //   353: invokevirtual m_146909_ : ()F
/*     */     //   356: f2d
/*     */     //   357: invokestatic toRadians : (D)D
/*     */     //   360: dstore #17
/*     */     //   362: ldc2_w 0.5
/*     */     //   365: aload #7
/*     */     //   367: invokevirtual m_20205_ : ()F
/*     */     //   370: f2d
/*     */     //   371: dadd
/*     */     //   372: dstore #11
/*     */     //   374: aload #7
/*     */     //   376: invokevirtual m_20185_ : ()D
/*     */     //   379: dload #23
/*     */     //   381: invokestatic cos : (D)D
/*     */     //   384: dload #17
/*     */     //   386: invokestatic cos : (D)D
/*     */     //   389: dmul
/*     */     //   390: dload #11
/*     */     //   392: dmul
/*     */     //   393: dadd
/*     */     //   394: dstore #15
/*     */     //   396: aload #7
/*     */     //   398: invokevirtual m_20186_ : ()D
/*     */     //   401: aload #7
/*     */     //   403: invokevirtual m_20206_ : ()F
/*     */     //   406: f2d
/*     */     //   407: ldc2_w 0.75
/*     */     //   410: dmul
/*     */     //   411: dadd
/*     */     //   412: dload #17
/*     */     //   414: invokestatic sin : (D)D
/*     */     //   417: ldc2_w -1.0
/*     */     //   420: dmul
/*     */     //   421: dload #11
/*     */     //   423: dmul
/*     */     //   424: dadd
/*     */     //   425: dstore #19
/*     */     //   427: aload #7
/*     */     //   429: invokevirtual m_20189_ : ()D
/*     */     //   432: dload #23
/*     */     //   434: invokestatic sin : (D)D
/*     */     //   437: dload #17
/*     */     //   439: invokestatic cos : (D)D
/*     */     //   442: dmul
/*     */     //   443: dload #11
/*     */     //   445: dmul
/*     */     //   446: dadd
/*     */     //   447: dstore #21
/*     */     //   449: aload #7
/*     */     //   451: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   454: ldc 'cnt1'
/*     */     //   456: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   459: ldc2_w 10.0
/*     */     //   462: dcmpg
/*     */     //   463: ifgt -> 994
/*     */     //   466: aload #7
/*     */     //   468: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   471: ifeq -> 528
/*     */     //   474: aload #7
/*     */     //   476: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   479: astore #29
/*     */     //   481: aload #29
/*     */     //   483: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   486: invokevirtual m_5776_ : ()Z
/*     */     //   489: ifne -> 528
/*     */     //   492: aload #29
/*     */     //   494: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   497: dup
/*     */     //   498: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   501: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   504: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   507: aload #7
/*     */     //   509: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   512: ldc 'COOLDOWN_TICKS'
/*     */     //   514: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   517: d2i
/*     */     //   518: iconst_0
/*     */     //   519: iconst_0
/*     */     //   520: iconst_0
/*     */     //   521: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   524: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   527: pop
/*     */     //   528: aload #7
/*     */     //   530: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   533: ldc 'cnt1'
/*     */     //   535: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   538: ldc2_w 9.0
/*     */     //   541: dcmpl
/*     */     //   542: ifle -> 1572
/*     */     //   545: aload #7
/*     */     //   547: instanceof net/minecraft/world/entity/Mob
/*     */     //   550: ifeq -> 568
/*     */     //   553: aload #7
/*     */     //   555: checkcast net/minecraft/world/entity/Mob
/*     */     //   558: astore #29
/*     */     //   560: aload #29
/*     */     //   562: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   565: goto -> 569
/*     */     //   568: aconst_null
/*     */     //   569: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   572: ifeq -> 784
/*     */     //   575: aload #7
/*     */     //   577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   580: ldc 'PRESS_Z'
/*     */     //   582: iconst_0
/*     */     //   583: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   586: aload_0
/*     */     //   587: aload #7
/*     */     //   589: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
/*     */     //   592: ldc2_w 8.0
/*     */     //   595: dcmpl
/*     */     //   596: ifle -> 756
/*     */     //   599: aload #7
/*     */     //   601: instanceof net/minecraft/world/entity/Mob
/*     */     //   604: ifeq -> 622
/*     */     //   607: aload #7
/*     */     //   609: checkcast net/minecraft/world/entity/Mob
/*     */     //   612: astore #30
/*     */     //   614: aload #30
/*     */     //   616: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   619: goto -> 623
/*     */     //   622: aconst_null
/*     */     //   623: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   626: ldc 'skill'
/*     */     //   628: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   631: dconst_0
/*     */     //   632: dcmpl
/*     */     //   633: ifeq -> 745
/*     */     //   636: aload #7
/*     */     //   638: instanceof net/minecraft/world/entity/Mob
/*     */     //   641: ifeq -> 659
/*     */     //   644: aload #7
/*     */     //   646: checkcast net/minecraft/world/entity/Mob
/*     */     //   649: astore #31
/*     */     //   651: aload #31
/*     */     //   653: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   656: goto -> 660
/*     */     //   659: aconst_null
/*     */     //   660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   663: ldc 'skill'
/*     */     //   665: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   668: dconst_0
/*     */     //   669: dcmpl
/*     */     //   670: ifeq -> 708
/*     */     //   673: aload #7
/*     */     //   675: instanceof net/minecraft/world/entity/Mob
/*     */     //   678: ifeq -> 696
/*     */     //   681: aload #7
/*     */     //   683: checkcast net/minecraft/world/entity/Mob
/*     */     //   686: astore #32
/*     */     //   688: aload #32
/*     */     //   690: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   693: goto -> 697
/*     */     //   696: aconst_null
/*     */     //   697: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   700: ldc 'attack'
/*     */     //   702: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   705: ifne -> 745
/*     */     //   708: aload #7
/*     */     //   710: instanceof net/minecraft/world/entity/Mob
/*     */     //   713: ifeq -> 731
/*     */     //   716: aload #7
/*     */     //   718: checkcast net/minecraft/world/entity/Mob
/*     */     //   721: astore #33
/*     */     //   723: aload #33
/*     */     //   725: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   728: goto -> 732
/*     */     //   731: aconst_null
/*     */     //   732: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   735: ldc 'Damage'
/*     */     //   737: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   740: dconst_0
/*     */     //   741: dcmpl
/*     */     //   742: ifne -> 756
/*     */     //   745: aload #7
/*     */     //   747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   750: ldc 'PRESS_Z'
/*     */     //   752: iconst_1
/*     */     //   753: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   756: aload #7
/*     */     //   758: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   761: ldc 'cnt6'
/*     */     //   763: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   766: ldc2_w 5.0
/*     */     //   769: dcmpl
/*     */     //   770: iflt -> 784
/*     */     //   773: aload #7
/*     */     //   775: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   778: ldc 'PRESS_Z'
/*     */     //   780: iconst_0
/*     */     //   781: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   784: aload #7
/*     */     //   786: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   789: ldc 'PRESS_Z'
/*     */     //   791: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   794: ifeq -> 823
/*     */     //   797: aload #7
/*     */     //   799: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   802: ldc 'cnt1'
/*     */     //   804: aload #7
/*     */     //   806: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   809: ldc 'cnt1'
/*     */     //   811: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   814: ldc2_w 9.0
/*     */     //   817: invokestatic min : (DD)D
/*     */     //   820: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   823: aload #7
/*     */     //   825: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   828: ldc 'cnt6'
/*     */     //   830: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   833: ldc2_w 5.0
/*     */     //   836: dcmpl
/*     */     //   837: ifle -> 903
/*     */     //   840: aload #7
/*     */     //   842: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   845: ldc 'cnt6'
/*     */     //   847: ldc2_w 5.0
/*     */     //   850: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   853: aload_0
/*     */     //   854: instanceof net/minecraft/world/level/Level
/*     */     //   857: ifeq -> 900
/*     */     //   860: aload_0
/*     */     //   861: checkcast net/minecraft/world/level/Level
/*     */     //   864: astore #29
/*     */     //   866: aload #29
/*     */     //   868: invokevirtual m_5776_ : ()Z
/*     */     //   871: ifne -> 900
/*     */     //   874: aload #29
/*     */     //   876: aconst_null
/*     */     //   877: dload_1
/*     */     //   878: dload_3
/*     */     //   879: aload #7
/*     */     //   881: invokevirtual m_20206_ : ()F
/*     */     //   884: f2d
/*     */     //   885: ldc2_w 0.5
/*     */     //   888: dmul
/*     */     //   889: dadd
/*     */     //   890: dload #5
/*     */     //   892: fconst_0
/*     */     //   893: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   896: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   899: pop
/*     */     //   900: goto -> 944
/*     */     //   903: aload #7
/*     */     //   905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   908: ldc 'cnt6'
/*     */     //   910: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   913: ldc2_w 5.0
/*     */     //   916: dcmpg
/*     */     //   917: ifge -> 944
/*     */     //   920: aload #7
/*     */     //   922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   925: ldc 'cnt6'
/*     */     //   927: aload #7
/*     */     //   929: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   932: ldc 'cnt6'
/*     */     //   934: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   937: ldc2_w 0.125
/*     */     //   940: dadd
/*     */     //   941: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   944: aload #7
/*     */     //   946: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   949: ldc 'PRESS_Z'
/*     */     //   951: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   954: ifeq -> 1572
/*     */     //   957: aload #7
/*     */     //   959: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   962: ldc 'cnt6'
/*     */     //   964: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   967: ldc2_w 5.0
/*     */     //   970: dcmpl
/*     */     //   971: iflt -> 984
/*     */     //   974: aload_0
/*     */     //   975: aload #7
/*     */     //   977: dconst_1
/*     */     //   978: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
/*     */     //   981: goto -> 1572
/*     */     //   984: aload_0
/*     */     //   985: aload #7
/*     */     //   987: dconst_0
/*     */     //   988: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
/*     */     //   991: goto -> 1572
/*     */     //   994: aload #7
/*     */     //   996: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   999: ldc 'cnt1'
/*     */     //   1001: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1004: ldc2_w 3.0
/*     */     //   1007: drem
/*     */     //   1008: ldc2_w 2.0
/*     */     //   1011: dcmpl
/*     */     //   1012: ifne -> 1533
/*     */     //   1015: aload #7
/*     */     //   1017: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1020: ifeq -> 1039
/*     */     //   1023: aload #7
/*     */     //   1025: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1028: astore #29
/*     */     //   1030: aload #29
/*     */     //   1032: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*     */     //   1035: iconst_1
/*     */     //   1036: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
/*     */     //   1039: aload_0
/*     */     //   1040: instanceof net/minecraft/world/level/Level
/*     */     //   1043: ifeq -> 1077
/*     */     //   1046: aload_0
/*     */     //   1047: checkcast net/minecraft/world/level/Level
/*     */     //   1050: astore #29
/*     */     //   1052: aload #29
/*     */     //   1054: invokevirtual m_5776_ : ()Z
/*     */     //   1057: ifne -> 1077
/*     */     //   1060: aload #29
/*     */     //   1062: aconst_null
/*     */     //   1063: dload #15
/*     */     //   1065: dload #19
/*     */     //   1067: dload #21
/*     */     //   1069: fconst_0
/*     */     //   1070: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   1073: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   1076: pop
/*     */     //   1077: aload_0
/*     */     //   1078: instanceof net/minecraft/world/level/Level
/*     */     //   1081: ifeq -> 1190
/*     */     //   1084: aload_0
/*     */     //   1085: checkcast net/minecraft/world/level/Level
/*     */     //   1088: astore #29
/*     */     //   1090: aload #29
/*     */     //   1092: invokevirtual m_5776_ : ()Z
/*     */     //   1095: ifne -> 1147
/*     */     //   1098: aload #29
/*     */     //   1100: aconst_null
/*     */     //   1101: dload #15
/*     */     //   1103: dload #19
/*     */     //   1105: dload #21
/*     */     //   1107: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   1110: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1113: new net/minecraft/resources/ResourceLocation
/*     */     //   1116: dup
/*     */     //   1117: ldc 'entity.firework_rocket.large_blast_far'
/*     */     //   1119: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1122: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1127: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1130: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1133: ldc2_w 2.0
/*     */     //   1136: dload #25
/*     */     //   1138: dmul
/*     */     //   1139: d2f
/*     */     //   1140: fconst_2
/*     */     //   1141: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   1144: goto -> 1190
/*     */     //   1147: aload #29
/*     */     //   1149: dload #15
/*     */     //   1151: dload #19
/*     */     //   1153: dload #21
/*     */     //   1155: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1158: new net/minecraft/resources/ResourceLocation
/*     */     //   1161: dup
/*     */     //   1162: ldc 'entity.firework_rocket.large_blast_far'
/*     */     //   1164: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1167: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1172: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1175: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1178: ldc2_w 2.0
/*     */     //   1181: dload #25
/*     */     //   1183: dmul
/*     */     //   1184: d2f
/*     */     //   1185: fconst_2
/*     */     //   1186: iconst_0
/*     */     //   1187: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   1190: aload_0
/*     */     //   1191: instanceof net/minecraft/world/level/Level
/*     */     //   1194: ifeq -> 1301
/*     */     //   1197: aload_0
/*     */     //   1198: checkcast net/minecraft/world/level/Level
/*     */     //   1201: astore #29
/*     */     //   1203: aload #29
/*     */     //   1205: invokevirtual m_5776_ : ()Z
/*     */     //   1208: ifne -> 1259
/*     */     //   1211: aload #29
/*     */     //   1213: aconst_null
/*     */     //   1214: dload #15
/*     */     //   1216: dload #19
/*     */     //   1218: dload #21
/*     */     //   1220: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   1223: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1226: new net/minecraft/resources/ResourceLocation
/*     */     //   1229: dup
/*     */     //   1230: ldc_w 'entity.generic.explode'
/*     */     //   1233: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1236: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1241: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1244: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1247: dconst_1
/*     */     //   1248: dload #25
/*     */     //   1250: dmul
/*     */     //   1251: d2f
/*     */     //   1252: fconst_2
/*     */     //   1253: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   1256: goto -> 1301
/*     */     //   1259: aload #29
/*     */     //   1261: dload #15
/*     */     //   1263: dload #19
/*     */     //   1265: dload #21
/*     */     //   1267: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1270: new net/minecraft/resources/ResourceLocation
/*     */     //   1273: dup
/*     */     //   1274: ldc_w 'entity.generic.explode'
/*     */     //   1277: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1280: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1285: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1288: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1291: dconst_1
/*     */     //   1292: dload #25
/*     */     //   1294: dmul
/*     */     //   1295: d2f
/*     */     //   1296: fconst_2
/*     */     //   1297: iconst_0
/*     */     //   1298: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   1301: aload_0
/*     */     //   1302: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1305: ifeq -> 1346
/*     */     //   1308: aload_0
/*     */     //   1309: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1312: astore #29
/*     */     //   1314: aload #29
/*     */     //   1316: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_SHOCK_HIT : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1319: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1322: checkcast net/minecraft/core/particles/SimpleParticleType
/*     */     //   1325: dload #15
/*     */     //   1327: dload #19
/*     */     //   1329: dload #21
/*     */     //   1331: iconst_1
/*     */     //   1332: ldc2_w 0.1
/*     */     //   1335: ldc2_w 0.1
/*     */     //   1338: ldc2_w 0.1
/*     */     //   1341: dconst_0
/*     */     //   1342: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   1345: pop
/*     */     //   1346: aload_0
/*     */     //   1347: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1350: ifeq -> 1393
/*     */     //   1353: aload_0
/*     */     //   1354: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1357: astore #29
/*     */     //   1359: aload #29
/*     */     //   1361: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   1364: dload #15
/*     */     //   1366: dload #19
/*     */     //   1368: dload #21
/*     */     //   1370: ldc2_w 5.0
/*     */     //   1373: dload #25
/*     */     //   1375: dmul
/*     */     //   1376: d2i
/*     */     //   1377: ldc2_w 0.1
/*     */     //   1380: ldc2_w 0.1
/*     */     //   1383: ldc2_w 0.1
/*     */     //   1386: ldc2_w 0.4
/*     */     //   1389: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   1392: pop
/*     */     //   1393: aload #7
/*     */     //   1395: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1398: ldc 'Damage'
/*     */     //   1400: ldc2_w 2.0
/*     */     //   1403: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1406: aload #7
/*     */     //   1408: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1411: aload #7
/*     */     //   1413: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1416: ldc 'Damage'
/*     */     //   1418: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1421: dstore #9
/*     */     //   1423: aload #7
/*     */     //   1425: astore #29
/*     */     //   1427: aload #29
/*     */     //   1429: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1432: astore #30
/*     */     //   1434: aload #30
/*     */     //   1436: invokevirtual m_5776_ : ()Z
/*     */     //   1439: ifne -> 1533
/*     */     //   1442: new net/mcreator/jujutsucraft/procedures/MahitoGunProcedure$1
/*     */     //   1445: dup
/*     */     //   1446: invokespecial <init> : ()V
/*     */     //   1449: aload #30
/*     */     //   1451: aload #7
/*     */     //   1453: dload #9
/*     */     //   1455: d2f
/*     */     //   1456: iconst_0
/*     */     //   1457: bipush #100
/*     */     //   1459: invokevirtual getArrow : (Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;FIB)Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1462: astore #31
/*     */     //   1464: aload #31
/*     */     //   1466: aload #29
/*     */     //   1468: invokevirtual m_20185_ : ()D
/*     */     //   1471: aload #29
/*     */     //   1473: invokevirtual m_20188_ : ()D
/*     */     //   1476: ldc2_w 0.1
/*     */     //   1479: dsub
/*     */     //   1480: aload #29
/*     */     //   1482: invokevirtual m_20189_ : ()D
/*     */     //   1485: invokevirtual m_6034_ : (DDD)V
/*     */     //   1488: aload #31
/*     */     //   1490: aload #29
/*     */     //   1492: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1495: getfield f_82479_ : D
/*     */     //   1498: aload #29
/*     */     //   1500: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1503: getfield f_82480_ : D
/*     */     //   1506: aload #29
/*     */     //   1508: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1511: getfield f_82481_ : D
/*     */     //   1514: ldc2_w 5.0
/*     */     //   1517: dload #25
/*     */     //   1519: dmul
/*     */     //   1520: d2f
/*     */     //   1521: fconst_0
/*     */     //   1522: invokevirtual m_6686_ : (DDDFF)V
/*     */     //   1525: aload #30
/*     */     //   1527: aload #31
/*     */     //   1529: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1532: pop
/*     */     //   1533: aload #7
/*     */     //   1535: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1538: ldc 'Damage'
/*     */     //   1540: dconst_0
/*     */     //   1541: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1544: aload #7
/*     */     //   1546: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1549: ldc 'cnt1'
/*     */     //   1551: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1554: ldc2_w 20.0
/*     */     //   1557: dcmpl
/*     */     //   1558: ifle -> 1572
/*     */     //   1561: aload #7
/*     */     //   1563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1566: ldc 'skill'
/*     */     //   1568: dconst_0
/*     */     //   1569: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1572: return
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
/*     */     //   #44	-> 61
/*     */     //   #45	-> 79
/*     */     //   #46	-> 114
/*     */     //   #47	-> 134
/*     */     //   #48	-> 140
/*     */     //   #49	-> 170
/*     */     //   #50	-> 196
/*     */     //   #51	-> 218
/*     */     //   #52	-> 245
/*     */     //   #53	-> 305
/*     */     //   #51	-> 334
/*     */     //   #55	-> 337
/*     */     //   #56	-> 351
/*     */     //   #57	-> 362
/*     */     //   #58	-> 374
/*     */     //   #59	-> 396
/*     */     //   #60	-> 427
/*     */     //   #61	-> 449
/*     */     //   #62	-> 466
/*     */     //   #63	-> 492
/*     */     //   #64	-> 528
/*     */     //   #65	-> 545
/*     */     //   #66	-> 575
/*     */     //   #67	-> 586
/*     */     //   #68	-> 599
/*     */     //   #69	-> 636
/*     */     //   #70	-> 673
/*     */     //   #71	-> 708
/*     */     //   #72	-> 745
/*     */     //   #75	-> 756
/*     */     //   #76	-> 773
/*     */     //   #79	-> 784
/*     */     //   #80	-> 797
/*     */     //   #82	-> 823
/*     */     //   #83	-> 840
/*     */     //   #84	-> 853
/*     */     //   #85	-> 874
/*     */     //   #86	-> 903
/*     */     //   #87	-> 920
/*     */     //   #89	-> 944
/*     */     //   #90	-> 957
/*     */     //   #91	-> 974
/*     */     //   #93	-> 984
/*     */     //   #98	-> 994
/*     */     //   #99	-> 1015
/*     */     //   #100	-> 1030
/*     */     //   #101	-> 1039
/*     */     //   #102	-> 1060
/*     */     //   #103	-> 1077
/*     */     //   #104	-> 1090
/*     */     //   #105	-> 1098
/*     */     //   #107	-> 1147
/*     */     //   #110	-> 1190
/*     */     //   #111	-> 1203
/*     */     //   #112	-> 1211
/*     */     //   #114	-> 1259
/*     */     //   #117	-> 1301
/*     */     //   #118	-> 1314
/*     */     //   #119	-> 1346
/*     */     //   #120	-> 1359
/*     */     //   #121	-> 1393
/*     */     //   #122	-> 1406
/*     */     //   #123	-> 1411
/*     */     //   #125	-> 1423
/*     */     //   #126	-> 1427
/*     */     //   #127	-> 1434
/*     */     //   #128	-> 1442
/*     */     //   #139	-> 1459
/*     */     //   #140	-> 1464
/*     */     //   #141	-> 1488
/*     */     //   #142	-> 1525
/*     */     //   #146	-> 1533
/*     */     //   #147	-> 1544
/*     */     //   #148	-> 1561
/*     */     //   #151	-> 1572
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   94	40	29	_livingEntity3	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   155	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   185	33	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   233	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   260	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   287	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   320	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   481	47	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   560	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   614	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   651	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   688	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   723	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   866	34	29	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1030	9	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1052	25	29	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1090	100	29	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1203	98	29	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1314	32	29	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1359	34	29	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1464	69	31	_entityToSpawn	Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1427	106	29	_shootFrom	Lnet/minecraft/world/entity/Entity;
/*     */     //   1434	99	30	projectileLevel	Lnet/minecraft/world/level/Level;
/*     */     //   0	1573	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	1573	1	x	D
/*     */     //   0	1573	3	y	D
/*     */     //   0	1573	5	z	D
/*     */     //   0	1573	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   9	1564	8	attack	Z
/*     */     //   12	1561	9	damage	D
/*     */     //   15	1558	11	distance	D
/*     */     //   18	1555	13	picth	D
/*     */     //   21	1552	15	x_pos	D
/*     */     //   24	1549	17	pitch	D
/*     */     //   27	1546	19	y_pos	D
/*     */     //   30	1543	21	z_pos	D
/*     */     //   33	1540	23	yaw	D
/*     */     //   36	1537	25	CNT6	D
/*     */     //   39	1534	27	dis	D
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\MahitoGunProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */