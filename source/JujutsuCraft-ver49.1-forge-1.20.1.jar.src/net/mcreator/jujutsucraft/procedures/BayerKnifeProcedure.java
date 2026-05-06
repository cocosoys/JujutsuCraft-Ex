/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.BulletKnifeEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class BayerKnifeProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload #7
/*     */     //   2: ifnonnull -> 6
/*     */     //   5: return
/*     */     //   6: dconst_0
/*     */     //   7: dstore #8
/*     */     //   9: dconst_0
/*     */     //   10: dstore #10
/*     */     //   12: dconst_0
/*     */     //   13: dstore #12
/*     */     //   15: dconst_0
/*     */     //   16: dstore #14
/*     */     //   18: dconst_0
/*     */     //   19: dstore #16
/*     */     //   21: dconst_0
/*     */     //   22: dstore #18
/*     */     //   24: dconst_0
/*     */     //   25: dstore #20
/*     */     //   27: dconst_0
/*     */     //   28: dstore #22
/*     */     //   30: aload #7
/*     */     //   32: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   35: ldc 'cnt1'
/*     */     //   37: aload #7
/*     */     //   39: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   42: ldc 'cnt1'
/*     */     //   44: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   47: dconst_1
/*     */     //   48: dadd
/*     */     //   49: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   52: dconst_1
/*     */     //   53: aload #7
/*     */     //   55: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   58: ldc 'cnt6'
/*     */     //   60: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   63: ldc2_w 0.1
/*     */     //   66: dmul
/*     */     //   67: dadd
/*     */     //   68: dstore #16
/*     */     //   70: aload #7
/*     */     //   72: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   75: ifeq -> 116
/*     */     //   78: aload #7
/*     */     //   80: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   83: astore #24
/*     */     //   85: aload #24
/*     */     //   87: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   90: invokevirtual m_5776_ : ()Z
/*     */     //   93: ifne -> 116
/*     */     //   96: aload #24
/*     */     //   98: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   101: dup
/*     */     //   102: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   105: iconst_5
/*     */     //   106: iconst_3
/*     */     //   107: iconst_0
/*     */     //   108: iconst_0
/*     */     //   109: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   112: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   115: pop
/*     */     //   116: aload #7
/*     */     //   118: instanceof net/minecraft/world/entity/Mob
/*     */     //   121: ifeq -> 139
/*     */     //   124: aload #7
/*     */     //   126: checkcast net/minecraft/world/entity/Mob
/*     */     //   129: astore #24
/*     */     //   131: aload #24
/*     */     //   133: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   136: goto -> 140
/*     */     //   139: aconst_null
/*     */     //   140: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   143: ifeq -> 265
/*     */     //   146: aload #7
/*     */     //   148: instanceof net/minecraft/world/entity/Mob
/*     */     //   151: ifeq -> 169
/*     */     //   154: aload #7
/*     */     //   156: checkcast net/minecraft/world/entity/Mob
/*     */     //   159: astore #25
/*     */     //   161: aload #25
/*     */     //   163: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   166: goto -> 170
/*     */     //   169: aconst_null
/*     */     //   170: invokevirtual m_20185_ : ()D
/*     */     //   173: aload #7
/*     */     //   175: instanceof net/minecraft/world/entity/Mob
/*     */     //   178: ifeq -> 196
/*     */     //   181: aload #7
/*     */     //   183: checkcast net/minecraft/world/entity/Mob
/*     */     //   186: astore #26
/*     */     //   188: aload #26
/*     */     //   190: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   193: goto -> 197
/*     */     //   196: aconst_null
/*     */     //   197: invokevirtual m_20186_ : ()D
/*     */     //   200: aload #7
/*     */     //   202: instanceof net/minecraft/world/entity/Mob
/*     */     //   205: ifeq -> 223
/*     */     //   208: aload #7
/*     */     //   210: checkcast net/minecraft/world/entity/Mob
/*     */     //   213: astore #25
/*     */     //   215: aload #25
/*     */     //   217: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   220: goto -> 224
/*     */     //   223: aconst_null
/*     */     //   224: invokevirtual m_20206_ : ()F
/*     */     //   227: f2d
/*     */     //   228: ldc2_w 0.5
/*     */     //   231: dmul
/*     */     //   232: dadd
/*     */     //   233: aload #7
/*     */     //   235: instanceof net/minecraft/world/entity/Mob
/*     */     //   238: ifeq -> 256
/*     */     //   241: aload #7
/*     */     //   243: checkcast net/minecraft/world/entity/Mob
/*     */     //   246: astore #25
/*     */     //   248: aload #25
/*     */     //   250: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   253: goto -> 257
/*     */     //   256: aconst_null
/*     */     //   257: invokevirtual m_20189_ : ()D
/*     */     //   260: aload #7
/*     */     //   262: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   265: aload #7
/*     */     //   267: invokevirtual m_146908_ : ()F
/*     */     //   270: ldc 90.0
/*     */     //   272: fadd
/*     */     //   273: f2d
/*     */     //   274: invokestatic toRadians : (D)D
/*     */     //   277: dstore #22
/*     */     //   279: aload #7
/*     */     //   281: invokevirtual m_146909_ : ()F
/*     */     //   284: f2d
/*     */     //   285: invokestatic toRadians : (D)D
/*     */     //   288: dstore #20
/*     */     //   290: ldc2_w 0.5
/*     */     //   293: aload #7
/*     */     //   295: invokevirtual m_20205_ : ()F
/*     */     //   298: f2d
/*     */     //   299: dadd
/*     */     //   300: dstore #18
/*     */     //   302: aload #7
/*     */     //   304: invokevirtual m_20185_ : ()D
/*     */     //   307: dload #22
/*     */     //   309: invokestatic cos : (D)D
/*     */     //   312: dload #20
/*     */     //   314: invokestatic cos : (D)D
/*     */     //   317: dmul
/*     */     //   318: dload #18
/*     */     //   320: dmul
/*     */     //   321: dadd
/*     */     //   322: dstore #8
/*     */     //   324: aload #7
/*     */     //   326: invokevirtual m_20186_ : ()D
/*     */     //   329: aload #7
/*     */     //   331: invokevirtual m_20206_ : ()F
/*     */     //   334: f2d
/*     */     //   335: ldc2_w 0.75
/*     */     //   338: dmul
/*     */     //   339: dadd
/*     */     //   340: dload #20
/*     */     //   342: invokestatic sin : (D)D
/*     */     //   345: ldc2_w -1.0
/*     */     //   348: dmul
/*     */     //   349: dload #18
/*     */     //   351: dmul
/*     */     //   352: dadd
/*     */     //   353: dstore #10
/*     */     //   355: aload #7
/*     */     //   357: invokevirtual m_20189_ : ()D
/*     */     //   360: dload #22
/*     */     //   362: invokestatic sin : (D)D
/*     */     //   365: dload #20
/*     */     //   367: invokestatic cos : (D)D
/*     */     //   370: dmul
/*     */     //   371: dload #18
/*     */     //   373: dmul
/*     */     //   374: dadd
/*     */     //   375: dstore #12
/*     */     //   377: aload #7
/*     */     //   379: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   382: ldc 'cnt1'
/*     */     //   384: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   387: ldc2_w 4.0
/*     */     //   390: dcmpg
/*     */     //   391: ifgt -> 922
/*     */     //   394: aload #7
/*     */     //   396: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   399: ifeq -> 456
/*     */     //   402: aload #7
/*     */     //   404: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   407: astore #24
/*     */     //   409: aload #24
/*     */     //   411: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   414: invokevirtual m_5776_ : ()Z
/*     */     //   417: ifne -> 456
/*     */     //   420: aload #24
/*     */     //   422: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   425: dup
/*     */     //   426: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   429: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   432: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   435: aload #7
/*     */     //   437: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   440: ldc 'COOLDOWN_TICKS'
/*     */     //   442: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   445: d2i
/*     */     //   446: iconst_0
/*     */     //   447: iconst_0
/*     */     //   448: iconst_0
/*     */     //   449: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   452: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   455: pop
/*     */     //   456: aload #7
/*     */     //   458: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   461: ldc 'cnt1'
/*     */     //   463: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   466: ldc2_w 3.0
/*     */     //   469: dcmpl
/*     */     //   470: ifle -> 1234
/*     */     //   473: aload #7
/*     */     //   475: instanceof net/minecraft/world/entity/Mob
/*     */     //   478: ifeq -> 496
/*     */     //   481: aload #7
/*     */     //   483: checkcast net/minecraft/world/entity/Mob
/*     */     //   486: astore #24
/*     */     //   488: aload #24
/*     */     //   490: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   493: goto -> 497
/*     */     //   496: aconst_null
/*     */     //   497: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   500: ifeq -> 712
/*     */     //   503: aload #7
/*     */     //   505: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   508: ldc 'PRESS_Z'
/*     */     //   510: iconst_0
/*     */     //   511: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   514: aload_0
/*     */     //   515: aload #7
/*     */     //   517: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
/*     */     //   520: ldc2_w 8.0
/*     */     //   523: dcmpl
/*     */     //   524: ifle -> 684
/*     */     //   527: aload #7
/*     */     //   529: instanceof net/minecraft/world/entity/Mob
/*     */     //   532: ifeq -> 550
/*     */     //   535: aload #7
/*     */     //   537: checkcast net/minecraft/world/entity/Mob
/*     */     //   540: astore #25
/*     */     //   542: aload #25
/*     */     //   544: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   547: goto -> 551
/*     */     //   550: aconst_null
/*     */     //   551: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   554: ldc 'skill'
/*     */     //   556: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   559: dconst_0
/*     */     //   560: dcmpl
/*     */     //   561: ifeq -> 673
/*     */     //   564: aload #7
/*     */     //   566: instanceof net/minecraft/world/entity/Mob
/*     */     //   569: ifeq -> 587
/*     */     //   572: aload #7
/*     */     //   574: checkcast net/minecraft/world/entity/Mob
/*     */     //   577: astore #26
/*     */     //   579: aload #26
/*     */     //   581: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   584: goto -> 588
/*     */     //   587: aconst_null
/*     */     //   588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   591: ldc 'skill'
/*     */     //   593: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   596: dconst_0
/*     */     //   597: dcmpl
/*     */     //   598: ifeq -> 636
/*     */     //   601: aload #7
/*     */     //   603: instanceof net/minecraft/world/entity/Mob
/*     */     //   606: ifeq -> 624
/*     */     //   609: aload #7
/*     */     //   611: checkcast net/minecraft/world/entity/Mob
/*     */     //   614: astore #27
/*     */     //   616: aload #27
/*     */     //   618: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   621: goto -> 625
/*     */     //   624: aconst_null
/*     */     //   625: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   628: ldc 'attack'
/*     */     //   630: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   633: ifne -> 673
/*     */     //   636: aload #7
/*     */     //   638: instanceof net/minecraft/world/entity/Mob
/*     */     //   641: ifeq -> 659
/*     */     //   644: aload #7
/*     */     //   646: checkcast net/minecraft/world/entity/Mob
/*     */     //   649: astore #28
/*     */     //   651: aload #28
/*     */     //   653: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   656: goto -> 660
/*     */     //   659: aconst_null
/*     */     //   660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   663: ldc 'Damage'
/*     */     //   665: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   668: dconst_0
/*     */     //   669: dcmpl
/*     */     //   670: ifne -> 684
/*     */     //   673: aload #7
/*     */     //   675: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   678: ldc 'PRESS_Z'
/*     */     //   680: iconst_1
/*     */     //   681: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   684: aload #7
/*     */     //   686: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   689: ldc 'cnt6'
/*     */     //   691: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   694: ldc2_w 5.0
/*     */     //   697: dcmpl
/*     */     //   698: iflt -> 712
/*     */     //   701: aload #7
/*     */     //   703: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   706: ldc 'PRESS_Z'
/*     */     //   708: iconst_0
/*     */     //   709: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   712: aload #7
/*     */     //   714: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   717: ldc 'PRESS_Z'
/*     */     //   719: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   722: ifeq -> 751
/*     */     //   725: aload #7
/*     */     //   727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   730: ldc 'cnt1'
/*     */     //   732: aload #7
/*     */     //   734: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   737: ldc 'cnt1'
/*     */     //   739: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   742: ldc2_w 3.0
/*     */     //   745: invokestatic min : (DD)D
/*     */     //   748: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   751: aload #7
/*     */     //   753: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   756: ldc 'cnt6'
/*     */     //   758: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   761: ldc2_w 5.0
/*     */     //   764: dcmpl
/*     */     //   765: ifle -> 831
/*     */     //   768: aload #7
/*     */     //   770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   773: ldc 'cnt6'
/*     */     //   775: ldc2_w 5.0
/*     */     //   778: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   781: aload_0
/*     */     //   782: instanceof net/minecraft/world/level/Level
/*     */     //   785: ifeq -> 828
/*     */     //   788: aload_0
/*     */     //   789: checkcast net/minecraft/world/level/Level
/*     */     //   792: astore #24
/*     */     //   794: aload #24
/*     */     //   796: invokevirtual m_5776_ : ()Z
/*     */     //   799: ifne -> 828
/*     */     //   802: aload #24
/*     */     //   804: aconst_null
/*     */     //   805: dload_1
/*     */     //   806: dload_3
/*     */     //   807: aload #7
/*     */     //   809: invokevirtual m_20206_ : ()F
/*     */     //   812: f2d
/*     */     //   813: ldc2_w 0.5
/*     */     //   816: dmul
/*     */     //   817: dadd
/*     */     //   818: dload #5
/*     */     //   820: fconst_0
/*     */     //   821: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   824: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   827: pop
/*     */     //   828: goto -> 872
/*     */     //   831: aload #7
/*     */     //   833: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   836: ldc 'cnt6'
/*     */     //   838: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   841: ldc2_w 5.0
/*     */     //   844: dcmpg
/*     */     //   845: ifge -> 872
/*     */     //   848: aload #7
/*     */     //   850: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   853: ldc 'cnt6'
/*     */     //   855: aload #7
/*     */     //   857: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   860: ldc 'cnt6'
/*     */     //   862: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   865: ldc2_w 0.2
/*     */     //   868: dadd
/*     */     //   869: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   872: aload #7
/*     */     //   874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   877: ldc 'PRESS_Z'
/*     */     //   879: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   882: ifeq -> 1234
/*     */     //   885: aload #7
/*     */     //   887: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   890: ldc 'cnt6'
/*     */     //   892: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   895: ldc2_w 5.0
/*     */     //   898: dcmpl
/*     */     //   899: iflt -> 912
/*     */     //   902: aload_0
/*     */     //   903: aload #7
/*     */     //   905: dconst_1
/*     */     //   906: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
/*     */     //   909: goto -> 1234
/*     */     //   912: aload_0
/*     */     //   913: aload #7
/*     */     //   915: dconst_0
/*     */     //   916: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
/*     */     //   919: goto -> 1234
/*     */     //   922: aload #7
/*     */     //   924: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   927: ifeq -> 946
/*     */     //   930: aload #7
/*     */     //   932: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   935: astore #24
/*     */     //   937: aload #24
/*     */     //   939: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*     */     //   942: iconst_1
/*     */     //   943: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
/*     */     //   946: aload_0
/*     */     //   947: instanceof net/minecraft/world/level/Level
/*     */     //   950: ifeq -> 1043
/*     */     //   953: aload_0
/*     */     //   954: checkcast net/minecraft/world/level/Level
/*     */     //   957: astore #24
/*     */     //   959: aload #24
/*     */     //   961: invokevirtual m_5776_ : ()Z
/*     */     //   964: ifne -> 1008
/*     */     //   967: aload #24
/*     */     //   969: aconst_null
/*     */     //   970: dload_1
/*     */     //   971: dload_3
/*     */     //   972: dload #5
/*     */     //   974: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   977: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   980: new net/minecraft/resources/ResourceLocation
/*     */     //   983: dup
/*     */     //   984: ldc 'entity.arrow.shoot'
/*     */     //   986: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   989: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   994: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   997: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1000: fconst_1
/*     */     //   1001: fconst_1
/*     */     //   1002: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   1005: goto -> 1043
/*     */     //   1008: aload #24
/*     */     //   1010: dload_1
/*     */     //   1011: dload_3
/*     */     //   1012: dload #5
/*     */     //   1014: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1017: new net/minecraft/resources/ResourceLocation
/*     */     //   1020: dup
/*     */     //   1021: ldc 'entity.arrow.shoot'
/*     */     //   1023: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1026: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1031: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1034: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1037: fconst_1
/*     */     //   1038: fconst_1
/*     */     //   1039: iconst_0
/*     */     //   1040: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   1043: aload #7
/*     */     //   1045: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1048: ldc 'Damage'
/*     */     //   1050: ldc2_w 2.4
/*     */     //   1053: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1056: aload #7
/*     */     //   1058: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1061: aload #7
/*     */     //   1063: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1066: ldc 'Damage'
/*     */     //   1068: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1071: dstore #14
/*     */     //   1073: aload #7
/*     */     //   1075: astore #24
/*     */     //   1077: aload #24
/*     */     //   1079: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1082: astore #25
/*     */     //   1084: aload #25
/*     */     //   1086: invokevirtual m_5776_ : ()Z
/*     */     //   1089: ifne -> 1180
/*     */     //   1092: new net/mcreator/jujutsucraft/procedures/BayerKnifeProcedure$1
/*     */     //   1095: dup
/*     */     //   1096: invokespecial <init> : ()V
/*     */     //   1099: aload #25
/*     */     //   1101: aload #7
/*     */     //   1103: dload #14
/*     */     //   1105: d2f
/*     */     //   1106: iconst_0
/*     */     //   1107: iconst_1
/*     */     //   1108: invokevirtual getArrow : (Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;FIB)Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1111: astore #26
/*     */     //   1113: aload #26
/*     */     //   1115: aload #24
/*     */     //   1117: invokevirtual m_20185_ : ()D
/*     */     //   1120: aload #24
/*     */     //   1122: invokevirtual m_20188_ : ()D
/*     */     //   1125: ldc2_w 0.1
/*     */     //   1128: dsub
/*     */     //   1129: aload #24
/*     */     //   1131: invokevirtual m_20189_ : ()D
/*     */     //   1134: invokevirtual m_6034_ : (DDD)V
/*     */     //   1137: aload #26
/*     */     //   1139: aload #24
/*     */     //   1141: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1144: getfield f_82479_ : D
/*     */     //   1147: aload #24
/*     */     //   1149: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1152: getfield f_82480_ : D
/*     */     //   1155: aload #24
/*     */     //   1157: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1160: getfield f_82481_ : D
/*     */     //   1163: ldc_w 5.0
/*     */     //   1166: ldc_w 5.0
/*     */     //   1169: invokevirtual m_6686_ : (DDDFF)V
/*     */     //   1172: aload #25
/*     */     //   1174: aload #26
/*     */     //   1176: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1179: pop
/*     */     //   1180: aload #7
/*     */     //   1182: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1185: ldc 'Damage'
/*     */     //   1187: dconst_0
/*     */     //   1188: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1191: aload #7
/*     */     //   1193: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1196: ldc 'cnt1'
/*     */     //   1198: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1201: ldc2_w 4.0
/*     */     //   1204: aload #7
/*     */     //   1206: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1209: ldc 'cnt6'
/*     */     //   1211: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1214: ldc2_w 2.0
/*     */     //   1217: dmul
/*     */     //   1218: dadd
/*     */     //   1219: dcmpl
/*     */     //   1220: iflt -> 1234
/*     */     //   1223: aload #7
/*     */     //   1225: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1228: ldc 'skill'
/*     */     //   1230: dconst_0
/*     */     //   1231: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1234: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #25	-> 0
/*     */     //   #26	-> 5
/*     */     //   #27	-> 6
/*     */     //   #28	-> 9
/*     */     //   #29	-> 12
/*     */     //   #30	-> 15
/*     */     //   #31	-> 18
/*     */     //   #32	-> 21
/*     */     //   #33	-> 24
/*     */     //   #34	-> 27
/*     */     //   #35	-> 30
/*     */     //   #36	-> 52
/*     */     //   #37	-> 70
/*     */     //   #38	-> 96
/*     */     //   #39	-> 116
/*     */     //   #40	-> 146
/*     */     //   #41	-> 173
/*     */     //   #42	-> 233
/*     */     //   #40	-> 262
/*     */     //   #44	-> 265
/*     */     //   #45	-> 279
/*     */     //   #46	-> 290
/*     */     //   #47	-> 302
/*     */     //   #48	-> 324
/*     */     //   #49	-> 355
/*     */     //   #50	-> 377
/*     */     //   #51	-> 394
/*     */     //   #52	-> 420
/*     */     //   #53	-> 456
/*     */     //   #54	-> 473
/*     */     //   #55	-> 503
/*     */     //   #56	-> 514
/*     */     //   #57	-> 527
/*     */     //   #58	-> 564
/*     */     //   #59	-> 601
/*     */     //   #60	-> 636
/*     */     //   #61	-> 673
/*     */     //   #64	-> 684
/*     */     //   #65	-> 701
/*     */     //   #68	-> 712
/*     */     //   #69	-> 725
/*     */     //   #71	-> 751
/*     */     //   #72	-> 768
/*     */     //   #73	-> 781
/*     */     //   #74	-> 802
/*     */     //   #75	-> 831
/*     */     //   #76	-> 848
/*     */     //   #78	-> 872
/*     */     //   #79	-> 885
/*     */     //   #80	-> 902
/*     */     //   #82	-> 912
/*     */     //   #88	-> 922
/*     */     //   #89	-> 937
/*     */     //   #90	-> 946
/*     */     //   #91	-> 959
/*     */     //   #92	-> 967
/*     */     //   #94	-> 1008
/*     */     //   #97	-> 1043
/*     */     //   #98	-> 1056
/*     */     //   #99	-> 1061
/*     */     //   #101	-> 1073
/*     */     //   #102	-> 1077
/*     */     //   #103	-> 1084
/*     */     //   #104	-> 1092
/*     */     //   #115	-> 1108
/*     */     //   #116	-> 1113
/*     */     //   #117	-> 1137
/*     */     //   #118	-> 1172
/*     */     //   #122	-> 1180
/*     */     //   #123	-> 1191
/*     */     //   #124	-> 1223
/*     */     //   #127	-> 1234
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   85	31	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   131	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   161	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   188	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   215	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   248	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   409	47	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   488	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   542	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   579	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   616	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   651	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   794	34	24	_level	Lnet/minecraft/world/level/Level;
/*     */     //   937	9	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   959	84	24	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1113	67	26	_entityToSpawn	Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1077	103	24	_shootFrom	Lnet/minecraft/world/entity/Entity;
/*     */     //   1084	96	25	projectileLevel	Lnet/minecraft/world/level/Level;
/*     */     //   0	1235	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	1235	1	x	D
/*     */     //   0	1235	3	y	D
/*     */     //   0	1235	5	z	D
/*     */     //   0	1235	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   9	1226	8	x_pos	D
/*     */     //   12	1223	10	y_pos	D
/*     */     //   15	1220	12	z_pos	D
/*     */     //   18	1217	14	damage	D
/*     */     //   21	1214	16	CNT6	D
/*     */     //   24	1211	18	distance	D
/*     */     //   27	1208	20	pitch	D
/*     */     //   30	1205	22	yaw	D
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BayerKnifeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */