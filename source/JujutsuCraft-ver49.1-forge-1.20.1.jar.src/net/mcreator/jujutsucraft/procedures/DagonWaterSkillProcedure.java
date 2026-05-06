/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.Comparator;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class DagonWaterSkillProcedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload_1
/*     */     //   1: ifnonnull -> 5
/*     */     //   4: return
/*     */     //   5: iconst_0
/*     */     //   6: istore_2
/*     */     //   7: iconst_0
/*     */     //   8: istore_3
/*     */     //   9: iconst_0
/*     */     //   10: istore #4
/*     */     //   12: iconst_0
/*     */     //   13: istore #5
/*     */     //   15: iconst_0
/*     */     //   16: istore #6
/*     */     //   18: dconst_0
/*     */     //   19: dstore #7
/*     */     //   21: dconst_0
/*     */     //   22: dstore #9
/*     */     //   24: dconst_0
/*     */     //   25: dstore #11
/*     */     //   27: dconst_0
/*     */     //   28: dstore #13
/*     */     //   30: dconst_0
/*     */     //   31: dstore #15
/*     */     //   33: dconst_0
/*     */     //   34: dstore #17
/*     */     //   36: dconst_0
/*     */     //   37: dstore #19
/*     */     //   39: dconst_0
/*     */     //   40: dstore #21
/*     */     //   42: dconst_0
/*     */     //   43: dstore #23
/*     */     //   45: dconst_0
/*     */     //   46: dstore #25
/*     */     //   48: dconst_0
/*     */     //   49: dstore #27
/*     */     //   51: dconst_0
/*     */     //   52: dstore #29
/*     */     //   54: dconst_0
/*     */     //   55: dstore #31
/*     */     //   57: dconst_0
/*     */     //   58: dstore #33
/*     */     //   60: dconst_0
/*     */     //   61: dstore #35
/*     */     //   63: dconst_0
/*     */     //   64: dstore #37
/*     */     //   66: dconst_0
/*     */     //   67: dstore #39
/*     */     //   69: dconst_0
/*     */     //   70: dstore #41
/*     */     //   72: dconst_0
/*     */     //   73: dstore #43
/*     */     //   75: aload_1
/*     */     //   76: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   79: ldc 'cnt1'
/*     */     //   81: aload_1
/*     */     //   82: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   85: ldc 'cnt1'
/*     */     //   87: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   90: dconst_1
/*     */     //   91: dadd
/*     */     //   92: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   95: aload_1
/*     */     //   96: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   99: dstore #7
/*     */     //   101: dconst_1
/*     */     //   102: aload_1
/*     */     //   103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   106: ldc 'cnt6'
/*     */     //   108: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   111: ldc2_w 0.1
/*     */     //   114: dmul
/*     */     //   115: dadd
/*     */     //   116: dstore #37
/*     */     //   118: aload_1
/*     */     //   119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   122: ldc 'skill'
/*     */     //   124: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   127: ldc2_w 1016.0
/*     */     //   130: dcmpl
/*     */     //   131: ifne -> 138
/*     */     //   134: iconst_1
/*     */     //   135: goto -> 139
/*     */     //   138: iconst_0
/*     */     //   139: istore #5
/*     */     //   141: aload_1
/*     */     //   142: instanceof net/mcreator/jujutsucraft/entity/MaxElephantEntity
/*     */     //   145: ifne -> 164
/*     */     //   148: aload_1
/*     */     //   149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   152: ldc 'skill'
/*     */     //   154: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   157: ldc2_w 805.0
/*     */     //   160: dcmpl
/*     */     //   161: ifeq -> 2065
/*     */     //   164: aload_1
/*     */     //   165: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   168: ifeq -> 223
/*     */     //   171: aload_1
/*     */     //   172: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   175: astore #45
/*     */     //   177: aload #45
/*     */     //   179: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   182: invokevirtual m_5776_ : ()Z
/*     */     //   185: ifne -> 223
/*     */     //   188: aload #45
/*     */     //   190: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   193: dup
/*     */     //   194: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   197: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   200: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   203: aload_1
/*     */     //   204: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   207: ldc 'COOLDOWN_TICKS'
/*     */     //   209: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   212: d2i
/*     */     //   213: iconst_0
/*     */     //   214: iconst_0
/*     */     //   215: iconst_0
/*     */     //   216: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   219: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   222: pop
/*     */     //   223: aload_1
/*     */     //   224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   227: ldc 'cnt1'
/*     */     //   229: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   232: ldc2_w 15.0
/*     */     //   235: dcmpg
/*     */     //   236: ifge -> 774
/*     */     //   239: aload_1
/*     */     //   240: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   243: ifeq -> 284
/*     */     //   246: aload_1
/*     */     //   247: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   250: astore #45
/*     */     //   252: aload #45
/*     */     //   254: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   257: invokevirtual m_5776_ : ()Z
/*     */     //   260: ifne -> 284
/*     */     //   263: aload #45
/*     */     //   265: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   268: dup
/*     */     //   269: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   272: bipush #10
/*     */     //   274: iconst_4
/*     */     //   275: iconst_0
/*     */     //   276: iconst_0
/*     */     //   277: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   280: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   283: pop
/*     */     //   284: iload #5
/*     */     //   286: ifeq -> 368
/*     */     //   289: aload_0
/*     */     //   290: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   293: ifeq -> 365
/*     */     //   296: aload_0
/*     */     //   297: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   300: astore #45
/*     */     //   302: aload #45
/*     */     //   304: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   307: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   310: checkcast net/minecraft/core/particles/SimpleParticleType
/*     */     //   313: aload_1
/*     */     //   314: invokevirtual m_20185_ : ()D
/*     */     //   317: aload_1
/*     */     //   318: invokevirtual m_20186_ : ()D
/*     */     //   321: aload_1
/*     */     //   322: invokevirtual m_20206_ : ()F
/*     */     //   325: f2d
/*     */     //   326: ldc2_w 0.5
/*     */     //   329: dmul
/*     */     //   330: dadd
/*     */     //   331: aload_1
/*     */     //   332: invokevirtual m_20189_ : ()D
/*     */     //   335: ldc2_w 2.0
/*     */     //   338: dload #7
/*     */     //   340: dmul
/*     */     //   341: d2i
/*     */     //   342: ldc2_w 0.1
/*     */     //   345: dload #7
/*     */     //   347: dmul
/*     */     //   348: ldc2_w 0.1
/*     */     //   351: dload #7
/*     */     //   353: dmul
/*     */     //   354: ldc2_w 0.1
/*     */     //   357: dload #7
/*     */     //   359: dmul
/*     */     //   360: dconst_0
/*     */     //   361: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   364: pop
/*     */     //   365: goto -> 526
/*     */     //   368: aload_1
/*     */     //   369: invokevirtual m_146908_ : ()F
/*     */     //   372: ldc 90.0
/*     */     //   374: fadd
/*     */     //   375: f2d
/*     */     //   376: invokestatic toRadians : (D)D
/*     */     //   379: dstore #15
/*     */     //   381: aload_1
/*     */     //   382: invokevirtual m_146909_ : ()F
/*     */     //   385: f2d
/*     */     //   386: invokestatic toRadians : (D)D
/*     */     //   389: dstore #7
/*     */     //   391: dload #7
/*     */     //   393: dstore #35
/*     */     //   395: aload_1
/*     */     //   396: invokevirtual m_20185_ : ()D
/*     */     //   399: dload #15
/*     */     //   401: invokestatic cos : (D)D
/*     */     //   404: dload #7
/*     */     //   406: invokestatic cos : (D)D
/*     */     //   409: dmul
/*     */     //   410: dload #35
/*     */     //   412: dmul
/*     */     //   413: dadd
/*     */     //   414: dstore #9
/*     */     //   416: aload_1
/*     */     //   417: invokevirtual m_20186_ : ()D
/*     */     //   420: aload_1
/*     */     //   421: invokevirtual m_20206_ : ()F
/*     */     //   424: f2d
/*     */     //   425: ldc2_w 0.75
/*     */     //   428: dmul
/*     */     //   429: dadd
/*     */     //   430: dload #7
/*     */     //   432: invokestatic sin : (D)D
/*     */     //   435: ldc2_w -1.0
/*     */     //   438: dmul
/*     */     //   439: dload #35
/*     */     //   441: dmul
/*     */     //   442: dadd
/*     */     //   443: dstore #11
/*     */     //   445: aload_1
/*     */     //   446: invokevirtual m_20189_ : ()D
/*     */     //   449: dload #15
/*     */     //   451: invokestatic sin : (D)D
/*     */     //   454: dload #7
/*     */     //   456: invokestatic cos : (D)D
/*     */     //   459: dmul
/*     */     //   460: dload #35
/*     */     //   462: dmul
/*     */     //   463: dadd
/*     */     //   464: dstore #13
/*     */     //   466: aload_0
/*     */     //   467: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   470: ifeq -> 526
/*     */     //   473: aload_0
/*     */     //   474: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   477: astore #45
/*     */     //   479: aload #45
/*     */     //   481: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_WATER : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   484: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   487: checkcast net/minecraft/core/particles/SimpleParticleType
/*     */     //   490: dload #9
/*     */     //   492: dload #11
/*     */     //   494: dload #13
/*     */     //   496: ldc2_w 4.0
/*     */     //   499: dload #7
/*     */     //   501: dmul
/*     */     //   502: d2i
/*     */     //   503: ldc2_w 0.1
/*     */     //   506: dload #7
/*     */     //   508: dmul
/*     */     //   509: ldc2_w 0.1
/*     */     //   512: dload #7
/*     */     //   514: dmul
/*     */     //   515: ldc2_w 0.1
/*     */     //   518: dload #7
/*     */     //   520: dmul
/*     */     //   521: dconst_0
/*     */     //   522: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   525: pop
/*     */     //   526: aload_1
/*     */     //   527: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   530: ldc 'PRESS_Z'
/*     */     //   532: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   535: ifne -> 556
/*     */     //   538: aload_1
/*     */     //   539: instanceof net/minecraft/world/entity/player/Player
/*     */     //   542: ifne -> 4961
/*     */     //   545: aload_1
/*     */     //   546: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   549: ldc2_w 24.0
/*     */     //   552: dcmpl
/*     */     //   553: ifle -> 4961
/*     */     //   556: aload_1
/*     */     //   557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   560: ldc 'cnt1'
/*     */     //   562: aload_1
/*     */     //   563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   566: ldc 'cnt1'
/*     */     //   568: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   571: ldc2_w 13.0
/*     */     //   574: invokestatic min : (DD)D
/*     */     //   577: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   580: aload_1
/*     */     //   581: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   584: ldc 'cnt6'
/*     */     //   586: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   589: ldc2_w 5.0
/*     */     //   592: dcmpg
/*     */     //   593: ifge -> 738
/*     */     //   596: aload_1
/*     */     //   597: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   600: ldc 'cnt6'
/*     */     //   602: aload_1
/*     */     //   603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   606: ldc 'cnt6'
/*     */     //   608: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   611: ldc2_w 0.1
/*     */     //   614: dadd
/*     */     //   615: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   618: aload_1
/*     */     //   619: instanceof net/minecraft/world/entity/player/Player
/*     */     //   622: ifeq -> 672
/*     */     //   625: aload_1
/*     */     //   626: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   629: aconst_null
/*     */     //   630: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   633: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   636: dup
/*     */     //   637: invokespecial <init> : ()V
/*     */     //   640: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   643: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   646: getfield PlayerCursePowerChange : D
/*     */     //   649: dconst_1
/*     */     //   650: dsub
/*     */     //   651: dstore #45
/*     */     //   653: aload_1
/*     */     //   654: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   657: aconst_null
/*     */     //   658: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   661: dload #45
/*     */     //   663: aload_1
/*     */     //   664: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   669: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   672: aload_1
/*     */     //   673: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   676: ldc 'cnt6'
/*     */     //   678: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   681: ldc2_w 5.0
/*     */     //   684: dcmpl
/*     */     //   685: iflt -> 738
/*     */     //   688: aload_1
/*     */     //   689: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   692: ldc 'cnt6'
/*     */     //   694: ldc2_w 5.0
/*     */     //   697: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   700: aload_0
/*     */     //   701: instanceof net/minecraft/world/level/Level
/*     */     //   704: ifeq -> 738
/*     */     //   707: aload_0
/*     */     //   708: checkcast net/minecraft/world/level/Level
/*     */     //   711: astore #45
/*     */     //   713: aload #45
/*     */     //   715: invokevirtual m_5776_ : ()Z
/*     */     //   718: ifne -> 738
/*     */     //   721: aload #45
/*     */     //   723: aconst_null
/*     */     //   724: dload #9
/*     */     //   726: dload #11
/*     */     //   728: dload #13
/*     */     //   730: fconst_0
/*     */     //   731: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   734: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   737: pop
/*     */     //   738: aload_1
/*     */     //   739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   742: ldc 'cnt6'
/*     */     //   744: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   747: ldc2_w 5.0
/*     */     //   750: dcmpl
/*     */     //   751: iflt -> 765
/*     */     //   754: aload_0
/*     */     //   755: aload_1
/*     */     //   756: ldc2_w 10.0
/*     */     //   759: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
/*     */     //   762: goto -> 4961
/*     */     //   765: aload_0
/*     */     //   766: aload_1
/*     */     //   767: dconst_0
/*     */     //   768: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
/*     */     //   771: goto -> 4961
/*     */     //   774: aload_1
/*     */     //   775: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   778: ldc 'cnt2'
/*     */     //   780: aload_1
/*     */     //   781: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   784: ldc 'cnt2'
/*     */     //   786: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   789: dconst_1
/*     */     //   790: dadd
/*     */     //   791: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   794: aload_1
/*     */     //   795: invokevirtual m_146908_ : ()F
/*     */     //   798: ldc 360.0
/*     */     //   800: frem
/*     */     //   801: f2d
/*     */     //   802: dstore #15
/*     */     //   804: aload_1
/*     */     //   805: invokevirtual m_146909_ : ()F
/*     */     //   808: f2d
/*     */     //   809: dstore #17
/*     */     //   811: aload_1
/*     */     //   812: astore #45
/*     */     //   814: aload #45
/*     */     //   816: dload #15
/*     */     //   818: invokestatic random : ()D
/*     */     //   821: ldc2_w 0.5
/*     */     //   824: dsub
/*     */     //   825: ldc2_w 90.0
/*     */     //   828: dmul
/*     */     //   829: dadd
/*     */     //   830: d2f
/*     */     //   831: invokevirtual m_146922_ : (F)V
/*     */     //   834: aload #45
/*     */     //   836: dload #17
/*     */     //   838: d2f
/*     */     //   839: invokevirtual m_146926_ : (F)V
/*     */     //   842: aload #45
/*     */     //   844: aload #45
/*     */     //   846: invokevirtual m_146908_ : ()F
/*     */     //   849: invokevirtual m_5618_ : (F)V
/*     */     //   852: aload #45
/*     */     //   854: aload #45
/*     */     //   856: invokevirtual m_146908_ : ()F
/*     */     //   859: invokevirtual m_5616_ : (F)V
/*     */     //   862: aload #45
/*     */     //   864: aload #45
/*     */     //   866: invokevirtual m_146908_ : ()F
/*     */     //   869: putfield f_19859_ : F
/*     */     //   872: aload #45
/*     */     //   874: aload #45
/*     */     //   876: invokevirtual m_146909_ : ()F
/*     */     //   879: putfield f_19860_ : F
/*     */     //   882: aload #45
/*     */     //   884: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   887: ifeq -> 917
/*     */     //   890: aload #45
/*     */     //   892: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   895: astore #46
/*     */     //   897: aload #46
/*     */     //   899: aload #46
/*     */     //   901: invokevirtual m_146908_ : ()F
/*     */     //   904: putfield f_20884_ : F
/*     */     //   907: aload #46
/*     */     //   909: aload #46
/*     */     //   911: invokevirtual m_146908_ : ()F
/*     */     //   914: putfield f_20886_ : F
/*     */     //   917: aload_1
/*     */     //   918: instanceof net/minecraft/world/entity/Mob
/*     */     //   921: ifeq -> 938
/*     */     //   924: aload_1
/*     */     //   925: checkcast net/minecraft/world/entity/Mob
/*     */     //   928: astore #45
/*     */     //   930: aload #45
/*     */     //   932: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   935: goto -> 939
/*     */     //   938: aconst_null
/*     */     //   939: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   942: ifeq -> 1067
/*     */     //   945: aload_1
/*     */     //   946: instanceof net/minecraft/world/entity/Mob
/*     */     //   949: ifeq -> 966
/*     */     //   952: aload_1
/*     */     //   953: checkcast net/minecraft/world/entity/Mob
/*     */     //   956: astore #46
/*     */     //   958: aload #46
/*     */     //   960: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   963: goto -> 967
/*     */     //   966: aconst_null
/*     */     //   967: invokevirtual m_20185_ : ()D
/*     */     //   970: dstore #9
/*     */     //   972: aload_1
/*     */     //   973: instanceof net/minecraft/world/entity/Mob
/*     */     //   976: ifeq -> 993
/*     */     //   979: aload_1
/*     */     //   980: checkcast net/minecraft/world/entity/Mob
/*     */     //   983: astore #47
/*     */     //   985: aload #47
/*     */     //   987: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   990: goto -> 994
/*     */     //   993: aconst_null
/*     */     //   994: invokevirtual m_20186_ : ()D
/*     */     //   997: aload_1
/*     */     //   998: instanceof net/minecraft/world/entity/Mob
/*     */     //   1001: ifeq -> 1018
/*     */     //   1004: aload_1
/*     */     //   1005: checkcast net/minecraft/world/entity/Mob
/*     */     //   1008: astore #46
/*     */     //   1010: aload #46
/*     */     //   1012: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1015: goto -> 1019
/*     */     //   1018: aconst_null
/*     */     //   1019: invokevirtual m_20206_ : ()F
/*     */     //   1022: f2d
/*     */     //   1023: ldc2_w 0.5
/*     */     //   1026: dmul
/*     */     //   1027: dadd
/*     */     //   1028: dstore #11
/*     */     //   1030: aload_1
/*     */     //   1031: instanceof net/minecraft/world/entity/Mob
/*     */     //   1034: ifeq -> 1051
/*     */     //   1037: aload_1
/*     */     //   1038: checkcast net/minecraft/world/entity/Mob
/*     */     //   1041: astore #46
/*     */     //   1043: aload #46
/*     */     //   1045: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1048: goto -> 1052
/*     */     //   1051: aconst_null
/*     */     //   1052: invokevirtual m_20189_ : ()D
/*     */     //   1055: dstore #13
/*     */     //   1057: dload #9
/*     */     //   1059: dload #11
/*     */     //   1061: dload #13
/*     */     //   1063: aload_1
/*     */     //   1064: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   1067: aload_1
/*     */     //   1068: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1071: ldc_w 'x_power'
/*     */     //   1074: aload_1
/*     */     //   1075: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1078: getfield f_82479_ : D
/*     */     //   1081: ldc2_w 3.0
/*     */     //   1084: dmul
/*     */     //   1085: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1088: aload_1
/*     */     //   1089: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1092: ldc_w 'y_power'
/*     */     //   1095: aload_1
/*     */     //   1096: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1099: getfield f_82480_ : D
/*     */     //   1102: ldc2_w 3.0
/*     */     //   1105: dmul
/*     */     //   1106: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1109: aload_1
/*     */     //   1110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1113: ldc_w 'z_power'
/*     */     //   1116: aload_1
/*     */     //   1117: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1120: getfield f_82481_ : D
/*     */     //   1123: ldc2_w 3.0
/*     */     //   1126: dmul
/*     */     //   1127: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1130: aload_1
/*     */     //   1131: astore #45
/*     */     //   1133: aload #45
/*     */     //   1135: dload #15
/*     */     //   1137: d2f
/*     */     //   1138: invokevirtual m_146922_ : (F)V
/*     */     //   1141: aload #45
/*     */     //   1143: dload #17
/*     */     //   1145: d2f
/*     */     //   1146: invokevirtual m_146926_ : (F)V
/*     */     //   1149: aload #45
/*     */     //   1151: aload #45
/*     */     //   1153: invokevirtual m_146908_ : ()F
/*     */     //   1156: invokevirtual m_5618_ : (F)V
/*     */     //   1159: aload #45
/*     */     //   1161: aload #45
/*     */     //   1163: invokevirtual m_146908_ : ()F
/*     */     //   1166: invokevirtual m_5616_ : (F)V
/*     */     //   1169: aload #45
/*     */     //   1171: aload #45
/*     */     //   1173: invokevirtual m_146908_ : ()F
/*     */     //   1176: putfield f_19859_ : F
/*     */     //   1179: aload #45
/*     */     //   1181: aload #45
/*     */     //   1183: invokevirtual m_146909_ : ()F
/*     */     //   1186: putfield f_19860_ : F
/*     */     //   1189: aload #45
/*     */     //   1191: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1194: ifeq -> 1224
/*     */     //   1197: aload #45
/*     */     //   1199: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1202: astore #46
/*     */     //   1204: aload #46
/*     */     //   1206: aload #46
/*     */     //   1208: invokevirtual m_146908_ : ()F
/*     */     //   1211: putfield f_20884_ : F
/*     */     //   1214: aload #46
/*     */     //   1216: aload #46
/*     */     //   1218: invokevirtual m_146908_ : ()F
/*     */     //   1221: putfield f_20886_ : F
/*     */     //   1224: aload_1
/*     */     //   1225: invokevirtual m_146908_ : ()F
/*     */     //   1228: ldc 90.0
/*     */     //   1230: fadd
/*     */     //   1231: f2d
/*     */     //   1232: invokestatic toRadians : (D)D
/*     */     //   1235: dstore #15
/*     */     //   1237: aload_1
/*     */     //   1238: invokevirtual m_146909_ : ()F
/*     */     //   1241: f2d
/*     */     //   1242: invokestatic toRadians : (D)D
/*     */     //   1245: dstore #7
/*     */     //   1247: fconst_2
/*     */     //   1248: aload_1
/*     */     //   1249: invokevirtual m_20205_ : ()F
/*     */     //   1252: fadd
/*     */     //   1253: f2d
/*     */     //   1254: dload #7
/*     */     //   1256: dmul
/*     */     //   1257: dstore #35
/*     */     //   1259: aload_1
/*     */     //   1260: invokevirtual m_20185_ : ()D
/*     */     //   1263: dload #15
/*     */     //   1265: invokestatic cos : (D)D
/*     */     //   1268: dload #7
/*     */     //   1270: invokestatic cos : (D)D
/*     */     //   1273: dmul
/*     */     //   1274: dload #35
/*     */     //   1276: dmul
/*     */     //   1277: dadd
/*     */     //   1278: dstore #9
/*     */     //   1280: aload_1
/*     */     //   1281: invokevirtual m_20186_ : ()D
/*     */     //   1284: aload_1
/*     */     //   1285: invokevirtual m_20206_ : ()F
/*     */     //   1288: f2d
/*     */     //   1289: ldc2_w 0.75
/*     */     //   1292: dmul
/*     */     //   1293: dadd
/*     */     //   1294: dload #7
/*     */     //   1296: invokestatic sin : (D)D
/*     */     //   1299: ldc2_w -1.0
/*     */     //   1302: dmul
/*     */     //   1303: dload #35
/*     */     //   1305: dmul
/*     */     //   1306: dadd
/*     */     //   1307: dstore #11
/*     */     //   1309: aload_1
/*     */     //   1310: invokevirtual m_20189_ : ()D
/*     */     //   1313: dload #15
/*     */     //   1315: invokestatic sin : (D)D
/*     */     //   1318: dload #7
/*     */     //   1320: invokestatic cos : (D)D
/*     */     //   1323: dmul
/*     */     //   1324: dload #35
/*     */     //   1326: dmul
/*     */     //   1327: dadd
/*     */     //   1328: dstore #13
/*     */     //   1330: aload_0
/*     */     //   1331: instanceof net/minecraft/world/level/Level
/*     */     //   1334: ifeq -> 1433
/*     */     //   1337: aload_0
/*     */     //   1338: checkcast net/minecraft/world/level/Level
/*     */     //   1341: astore #45
/*     */     //   1343: aload #45
/*     */     //   1345: invokevirtual m_5776_ : ()Z
/*     */     //   1348: ifne -> 1395
/*     */     //   1351: aload #45
/*     */     //   1353: aconst_null
/*     */     //   1354: dload #9
/*     */     //   1356: dload #11
/*     */     //   1358: dload #13
/*     */     //   1360: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   1363: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1366: new net/minecraft/resources/ResourceLocation
/*     */     //   1369: dup
/*     */     //   1370: ldc_w 'entity.player.splash'
/*     */     //   1373: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1376: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1381: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1384: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1387: fconst_1
/*     */     //   1388: fconst_1
/*     */     //   1389: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   1392: goto -> 1433
/*     */     //   1395: aload #45
/*     */     //   1397: dload #9
/*     */     //   1399: dload #11
/*     */     //   1401: dload #13
/*     */     //   1403: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1406: new net/minecraft/resources/ResourceLocation
/*     */     //   1409: dup
/*     */     //   1410: ldc_w 'entity.player.splash'
/*     */     //   1413: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1416: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1421: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1424: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1427: fconst_1
/*     */     //   1428: fconst_1
/*     */     //   1429: iconst_0
/*     */     //   1430: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   1433: aload_0
/*     */     //   1434: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1437: ifeq -> 1906
/*     */     //   1440: aload_0
/*     */     //   1441: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1444: astore #45
/*     */     //   1446: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_WATER : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1449: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1452: checkcast net/minecraft/world/entity/EntityType
/*     */     //   1455: aload #45
/*     */     //   1457: aconst_null
/*     */     //   1458: aconst_null
/*     */     //   1459: dload #9
/*     */     //   1461: dload #11
/*     */     //   1463: dload #13
/*     */     //   1465: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   1468: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
/*     */     //   1471: iconst_0
/*     */     //   1472: iconst_0
/*     */     //   1473: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
/*     */     //   1476: astore #46
/*     */     //   1478: aload #46
/*     */     //   1480: ifnull -> 1906
/*     */     //   1483: aload #46
/*     */     //   1485: aload_0
/*     */     //   1486: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   1491: invokeinterface m_188501_ : ()F
/*     */     //   1496: ldc 360.0
/*     */     //   1498: fmul
/*     */     //   1499: invokevirtual m_146922_ : (F)V
/*     */     //   1502: aload_1
/*     */     //   1503: aload #46
/*     */     //   1505: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1508: aload #46
/*     */     //   1510: astore #47
/*     */     //   1512: aload #47
/*     */     //   1514: aload_1
/*     */     //   1515: invokevirtual m_146908_ : ()F
/*     */     //   1518: invokevirtual m_146922_ : (F)V
/*     */     //   1521: aload #47
/*     */     //   1523: aload_1
/*     */     //   1524: invokevirtual m_146909_ : ()F
/*     */     //   1527: invokevirtual m_146926_ : (F)V
/*     */     //   1530: aload #47
/*     */     //   1532: aload #47
/*     */     //   1534: invokevirtual m_146908_ : ()F
/*     */     //   1537: invokevirtual m_5618_ : (F)V
/*     */     //   1540: aload #47
/*     */     //   1542: aload #47
/*     */     //   1544: invokevirtual m_146908_ : ()F
/*     */     //   1547: invokevirtual m_5616_ : (F)V
/*     */     //   1550: aload #47
/*     */     //   1552: aload #47
/*     */     //   1554: invokevirtual m_146908_ : ()F
/*     */     //   1557: putfield f_19859_ : F
/*     */     //   1560: aload #47
/*     */     //   1562: aload #47
/*     */     //   1564: invokevirtual m_146909_ : ()F
/*     */     //   1567: putfield f_19860_ : F
/*     */     //   1570: aload #47
/*     */     //   1572: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1575: ifeq -> 1605
/*     */     //   1578: aload #47
/*     */     //   1580: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1583: astore #48
/*     */     //   1585: aload #48
/*     */     //   1587: aload #48
/*     */     //   1589: invokevirtual m_146908_ : ()F
/*     */     //   1592: putfield f_20884_ : F
/*     */     //   1595: aload #48
/*     */     //   1597: aload #48
/*     */     //   1599: invokevirtual m_146908_ : ()F
/*     */     //   1602: putfield f_20886_ : F
/*     */     //   1605: aload #46
/*     */     //   1607: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1610: ldc_w 'x_power'
/*     */     //   1613: aload_1
/*     */     //   1614: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1617: ldc_w 'x_power'
/*     */     //   1620: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1623: ldc2_w 0.75
/*     */     //   1626: dmul
/*     */     //   1627: dload #37
/*     */     //   1629: dmul
/*     */     //   1630: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1633: aload #46
/*     */     //   1635: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1638: ldc_w 'y_power'
/*     */     //   1641: aload_1
/*     */     //   1642: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1645: ldc_w 'y_power'
/*     */     //   1648: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1651: ldc2_w 0.75
/*     */     //   1654: dmul
/*     */     //   1655: dload #37
/*     */     //   1657: dmul
/*     */     //   1658: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1661: aload #46
/*     */     //   1663: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1666: ldc_w 'z_power'
/*     */     //   1669: aload_1
/*     */     //   1670: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1673: ldc_w 'z_power'
/*     */     //   1676: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1679: ldc2_w 0.75
/*     */     //   1682: dmul
/*     */     //   1683: dload #37
/*     */     //   1685: dmul
/*     */     //   1686: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1689: aload #46
/*     */     //   1691: new net/minecraft/world/phys/Vec3
/*     */     //   1694: dup
/*     */     //   1695: aload_1
/*     */     //   1696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1699: ldc_w 'x_power'
/*     */     //   1702: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1705: ldc2_w 0.75
/*     */     //   1708: dmul
/*     */     //   1709: dload #37
/*     */     //   1711: dmul
/*     */     //   1712: aload_1
/*     */     //   1713: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1716: ldc_w 'y_power'
/*     */     //   1719: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1722: ldc2_w 0.75
/*     */     //   1725: dmul
/*     */     //   1726: dload #37
/*     */     //   1728: dmul
/*     */     //   1729: aload_1
/*     */     //   1730: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1733: ldc_w 'z_power'
/*     */     //   1736: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1739: ldc2_w 0.75
/*     */     //   1742: dmul
/*     */     //   1743: dload #37
/*     */     //   1745: dmul
/*     */     //   1746: invokespecial <init> : (DDD)V
/*     */     //   1749: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   1752: iload #5
/*     */     //   1754: ifeq -> 1898
/*     */     //   1757: aload #46
/*     */     //   1759: instanceof net/mcreator/jujutsucraft/entity/EntityWaterEntity
/*     */     //   1762: ifeq -> 1787
/*     */     //   1765: aload #46
/*     */     //   1767: checkcast net/mcreator/jujutsucraft/entity/EntityWaterEntity
/*     */     //   1770: astore #47
/*     */     //   1772: aload #47
/*     */     //   1774: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*     */     //   1777: getstatic net/mcreator/jujutsucraft/entity/EntityWaterEntity.DATA_type : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*     */     //   1780: iconst_1
/*     */     //   1781: invokestatic valueOf : (I)Ljava/lang/Integer;
/*     */     //   1784: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
/*     */     //   1787: aload #46
/*     */     //   1789: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1792: ldc_w 'death_painting'
/*     */     //   1795: aload_1
/*     */     //   1796: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1799: ifeq -> 1872
/*     */     //   1802: aload_1
/*     */     //   1803: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   1806: aconst_null
/*     */     //   1807: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   1810: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1813: dup
/*     */     //   1814: invokespecial <init> : ()V
/*     */     //   1817: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   1820: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1823: getfield PlayerCurseTechnique : D
/*     */     //   1826: ldc2_w 10.0
/*     */     //   1829: dcmpl
/*     */     //   1830: ifeq -> 1864
/*     */     //   1833: aload_1
/*     */     //   1834: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   1837: aconst_null
/*     */     //   1838: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   1841: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1844: dup
/*     */     //   1845: invokespecial <init> : ()V
/*     */     //   1848: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   1851: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1854: getfield PlayerCurseTechnique2 : D
/*     */     //   1857: ldc2_w 10.0
/*     */     //   1860: dcmpl
/*     */     //   1861: ifne -> 1868
/*     */     //   1864: iconst_1
/*     */     //   1865: goto -> 1895
/*     */     //   1868: iconst_0
/*     */     //   1869: goto -> 1895
/*     */     //   1872: aload_1
/*     */     //   1873: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*     */     //   1876: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   1879: new net/minecraft/resources/ResourceLocation
/*     */     //   1882: dup
/*     */     //   1883: ldc_w 'jujutsucraft:death_painting'
/*     */     //   1886: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1889: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   1892: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   1895: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1898: aload #45
/*     */     //   1900: aload #46
/*     */     //   1902: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1905: pop
/*     */     //   1906: iload #5
/*     */     //   1908: ifeq -> 1988
/*     */     //   1911: aload_1
/*     */     //   1912: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1915: ldc 'cnt2'
/*     */     //   1917: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1920: bipush #20
/*     */     //   1922: aload_1
/*     */     //   1923: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1926: ifeq -> 1960
/*     */     //   1929: aload_1
/*     */     //   1930: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1933: astore #45
/*     */     //   1935: aload #45
/*     */     //   1937: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   1940: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1943: ifeq -> 1960
/*     */     //   1946: aload #45
/*     */     //   1948: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   1951: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   1954: invokevirtual m_19564_ : ()I
/*     */     //   1957: goto -> 1961
/*     */     //   1960: iconst_0
/*     */     //   1961: iadd
/*     */     //   1962: bipush #35
/*     */     //   1964: invokestatic min : (II)I
/*     */     //   1967: i2d
/*     */     //   1968: dload #37
/*     */     //   1970: dmul
/*     */     //   1971: dcmpl
/*     */     //   1972: ifle -> 4961
/*     */     //   1975: aload_1
/*     */     //   1976: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1979: ldc 'skill'
/*     */     //   1981: dconst_0
/*     */     //   1982: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1985: goto -> 4961
/*     */     //   1988: aload_1
/*     */     //   1989: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1992: ldc 'cnt2'
/*     */     //   1994: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1997: bipush #10
/*     */     //   1999: aload_1
/*     */     //   2000: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2003: ifeq -> 2037
/*     */     //   2006: aload_1
/*     */     //   2007: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2010: astore #45
/*     */     //   2012: aload #45
/*     */     //   2014: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2017: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2020: ifeq -> 2037
/*     */     //   2023: aload #45
/*     */     //   2025: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2028: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   2031: invokevirtual m_19564_ : ()I
/*     */     //   2034: goto -> 2038
/*     */     //   2037: iconst_0
/*     */     //   2038: iadd
/*     */     //   2039: bipush #25
/*     */     //   2041: invokestatic min : (II)I
/*     */     //   2044: i2d
/*     */     //   2045: dload #37
/*     */     //   2047: dmul
/*     */     //   2048: dcmpl
/*     */     //   2049: ifle -> 4961
/*     */     //   2052: aload_1
/*     */     //   2053: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2056: ldc 'skill'
/*     */     //   2058: dconst_0
/*     */     //   2059: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2062: goto -> 4961
/*     */     //   2065: aload_1
/*     */     //   2066: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2069: ldc_w 'cnt4'
/*     */     //   2072: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2075: dconst_0
/*     */     //   2076: dcmpl
/*     */     //   2077: ifne -> 2189
/*     */     //   2080: aload_1
/*     */     //   2081: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2084: ifeq -> 2133
/*     */     //   2087: aload_1
/*     */     //   2088: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2091: astore #45
/*     */     //   2093: aload #45
/*     */     //   2095: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   2098: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2101: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2104: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   2107: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   2110: ifeq -> 2133
/*     */     //   2113: aload #45
/*     */     //   2115: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2118: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2121: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   2124: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   2127: ldc2_w -3.0
/*     */     //   2130: invokevirtual m_22100_ : (D)V
/*     */     //   2133: aload_1
/*     */     //   2134: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2137: ifeq -> 2184
/*     */     //   2140: aload_1
/*     */     //   2141: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2144: astore #45
/*     */     //   2146: aload #45
/*     */     //   2148: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   2151: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2154: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2157: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   2160: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   2163: ifeq -> 2184
/*     */     //   2166: aload #45
/*     */     //   2168: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2171: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2174: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   2177: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   2180: dconst_0
/*     */     //   2181: invokevirtual m_22100_ : (D)V
/*     */     //   2184: aload_0
/*     */     //   2185: aload_1
/*     */     //   2186: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   2189: aload_1
/*     */     //   2190: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2193: ifne -> 2311
/*     */     //   2196: aload_1
/*     */     //   2197: fconst_0
/*     */     //   2198: putfield f_19789_ : F
/*     */     //   2201: dload #27
/*     */     //   2203: ldc2_w -0.5
/*     */     //   2206: invokestatic max : (DD)D
/*     */     //   2209: ldc2_w 0.5
/*     */     //   2212: invokestatic min : (DD)D
/*     */     //   2215: dstore #27
/*     */     //   2217: aload_1
/*     */     //   2218: invokevirtual m_6144_ : ()Z
/*     */     //   2221: ifne -> 2284
/*     */     //   2224: aload_0
/*     */     //   2225: aload_1
/*     */     //   2226: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
/*     */     //   2229: dstore #33
/*     */     //   2231: dload #33
/*     */     //   2233: ldc2_w 10.0
/*     */     //   2236: dcmpg
/*     */     //   2237: ifge -> 2256
/*     */     //   2240: aload_1
/*     */     //   2241: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2244: invokevirtual m_7098_ : ()D
/*     */     //   2247: ldc2_w 0.1
/*     */     //   2250: dadd
/*     */     //   2251: dstore #27
/*     */     //   2253: goto -> 2284
/*     */     //   2256: dload #33
/*     */     //   2258: ldc2_w 12.0
/*     */     //   2261: dcmpl
/*     */     //   2262: ifle -> 2281
/*     */     //   2265: aload_1
/*     */     //   2266: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2269: invokevirtual m_7098_ : ()D
/*     */     //   2272: ldc2_w 0.1
/*     */     //   2275: dsub
/*     */     //   2276: dstore #27
/*     */     //   2278: goto -> 2284
/*     */     //   2281: dconst_0
/*     */     //   2282: dstore #27
/*     */     //   2284: aload_1
/*     */     //   2285: new net/minecraft/world/phys/Vec3
/*     */     //   2288: dup
/*     */     //   2289: aload_1
/*     */     //   2290: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2293: invokevirtual m_7096_ : ()D
/*     */     //   2296: dload #27
/*     */     //   2298: aload_1
/*     */     //   2299: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2302: invokevirtual m_7094_ : ()D
/*     */     //   2305: invokespecial <init> : (DDD)V
/*     */     //   2308: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   2311: aload_1
/*     */     //   2312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2315: ldc 'cnt1'
/*     */     //   2317: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2320: dconst_1
/*     */     //   2321: dcmpl
/*     */     //   2322: ifne -> 2347
/*     */     //   2325: aload_1
/*     */     //   2326: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2329: ifeq -> 2347
/*     */     //   2332: aload_1
/*     */     //   2333: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2336: astore #45
/*     */     //   2338: aload #45
/*     */     //   2340: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*     */     //   2343: iconst_1
/*     */     //   2344: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
/*     */     //   2347: aload_1
/*     */     //   2348: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2351: ifne -> 2376
/*     */     //   2354: aload_1
/*     */     //   2355: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2358: ldc_w 'cnt5'
/*     */     //   2361: aload_1
/*     */     //   2362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2365: ldc_w 'cnt5'
/*     */     //   2368: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2371: dconst_1
/*     */     //   2372: dadd
/*     */     //   2373: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2376: aload_1
/*     */     //   2377: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2380: ldc_w 'cnt5'
/*     */     //   2383: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2386: ldc2_w 100.0
/*     */     //   2389: dcmpg
/*     */     //   2390: ifge -> 2636
/*     */     //   2393: aload_1
/*     */     //   2394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2397: ldc 'PRESS_Z'
/*     */     //   2399: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   2402: ifne -> 2423
/*     */     //   2405: aload_1
/*     */     //   2406: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2409: ifne -> 2636
/*     */     //   2412: aload_1
/*     */     //   2413: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   2416: ldc2_w 24.0
/*     */     //   2419: dcmpl
/*     */     //   2420: ifle -> 2636
/*     */     //   2423: aload_1
/*     */     //   2424: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2427: ldc 'cnt1'
/*     */     //   2429: aload_1
/*     */     //   2430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2433: ldc 'cnt1'
/*     */     //   2435: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2438: ldc2_w 15.0
/*     */     //   2441: invokestatic min : (DD)D
/*     */     //   2444: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2447: aload_1
/*     */     //   2448: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2451: ldc 'cnt6'
/*     */     //   2453: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2456: ldc2_w 5.0
/*     */     //   2459: dcmpg
/*     */     //   2460: ifge -> 2605
/*     */     //   2463: aload_1
/*     */     //   2464: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2467: ldc 'cnt6'
/*     */     //   2469: aload_1
/*     */     //   2470: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2473: ldc 'cnt6'
/*     */     //   2475: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2478: ldc2_w 0.1
/*     */     //   2481: dadd
/*     */     //   2482: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2485: aload_1
/*     */     //   2486: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2489: ifeq -> 2539
/*     */     //   2492: aload_1
/*     */     //   2493: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   2496: aconst_null
/*     */     //   2497: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   2500: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   2503: dup
/*     */     //   2504: invokespecial <init> : ()V
/*     */     //   2507: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   2510: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   2513: getfield PlayerCursePowerChange : D
/*     */     //   2516: dconst_1
/*     */     //   2517: dsub
/*     */     //   2518: dstore #45
/*     */     //   2520: aload_1
/*     */     //   2521: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   2524: aconst_null
/*     */     //   2525: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   2528: dload #45
/*     */     //   2530: aload_1
/*     */     //   2531: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   2536: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   2539: aload_1
/*     */     //   2540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2543: ldc 'cnt6'
/*     */     //   2545: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2548: ldc2_w 5.0
/*     */     //   2551: dcmpl
/*     */     //   2552: iflt -> 2605
/*     */     //   2555: aload_1
/*     */     //   2556: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2559: ldc 'cnt6'
/*     */     //   2561: ldc2_w 5.0
/*     */     //   2564: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2567: aload_0
/*     */     //   2568: instanceof net/minecraft/world/level/Level
/*     */     //   2571: ifeq -> 2605
/*     */     //   2574: aload_0
/*     */     //   2575: checkcast net/minecraft/world/level/Level
/*     */     //   2578: astore #45
/*     */     //   2580: aload #45
/*     */     //   2582: invokevirtual m_5776_ : ()Z
/*     */     //   2585: ifne -> 2605
/*     */     //   2588: aload #45
/*     */     //   2590: aconst_null
/*     */     //   2591: dload #9
/*     */     //   2593: dload #11
/*     */     //   2595: dload #13
/*     */     //   2597: fconst_0
/*     */     //   2598: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   2601: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   2604: pop
/*     */     //   2605: aload_1
/*     */     //   2606: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2609: ldc 'cnt6'
/*     */     //   2611: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2614: ldc2_w 5.0
/*     */     //   2617: dcmpl
/*     */     //   2618: iflt -> 2630
/*     */     //   2621: aload_0
/*     */     //   2622: aload_1
/*     */     //   2623: dconst_1
/*     */     //   2624: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
/*     */     //   2627: goto -> 2636
/*     */     //   2630: aload_0
/*     */     //   2631: aload_1
/*     */     //   2632: dconst_0
/*     */     //   2633: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
/*     */     //   2636: aload_1
/*     */     //   2637: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2640: ifeq -> 2695
/*     */     //   2643: aload_1
/*     */     //   2644: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2647: astore #45
/*     */     //   2649: aload #45
/*     */     //   2651: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2654: invokevirtual m_5776_ : ()Z
/*     */     //   2657: ifne -> 2695
/*     */     //   2660: aload #45
/*     */     //   2662: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   2665: dup
/*     */     //   2666: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2669: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2672: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2675: aload_1
/*     */     //   2676: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2679: ldc 'COOLDOWN_TICKS'
/*     */     //   2681: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2684: d2i
/*     */     //   2685: iconst_0
/*     */     //   2686: iconst_0
/*     */     //   2687: iconst_0
/*     */     //   2688: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   2691: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   2694: pop
/*     */     //   2695: aload_1
/*     */     //   2696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2699: ldc 'cnt1'
/*     */     //   2701: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2704: ldc2_w 15.0
/*     */     //   2707: dcmpg
/*     */     //   2708: ifgt -> 3033
/*     */     //   2711: aload_1
/*     */     //   2712: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2715: ifeq -> 2756
/*     */     //   2718: aload_1
/*     */     //   2719: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2722: astore #45
/*     */     //   2724: aload #45
/*     */     //   2726: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2729: invokevirtual m_5776_ : ()Z
/*     */     //   2732: ifne -> 2756
/*     */     //   2735: aload #45
/*     */     //   2737: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   2740: dup
/*     */     //   2741: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2744: bipush #10
/*     */     //   2746: iconst_4
/*     */     //   2747: iconst_0
/*     */     //   2748: iconst_0
/*     */     //   2749: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   2752: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   2755: pop
/*     */     //   2756: iconst_0
/*     */     //   2757: istore #45
/*     */     //   2759: iload #45
/*     */     //   2761: ldc_w 8.0
/*     */     //   2764: aload_1
/*     */     //   2765: invokevirtual m_20206_ : ()F
/*     */     //   2768: fmul
/*     */     //   2769: f2i
/*     */     //   2770: if_icmpge -> 3030
/*     */     //   2773: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   2776: dconst_0
/*     */     //   2777: ldc2_w 360.0
/*     */     //   2780: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   2783: invokestatic toRadians : (D)D
/*     */     //   2786: dstore #15
/*     */     //   2788: dconst_0
/*     */     //   2789: invokestatic toRadians : (D)D
/*     */     //   2792: dstore #7
/*     */     //   2794: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   2797: ldc2_w 0.5
/*     */     //   2800: dconst_1
/*     */     //   2801: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   2804: dstore #35
/*     */     //   2806: aload_1
/*     */     //   2807: invokevirtual m_20185_ : ()D
/*     */     //   2810: dload #15
/*     */     //   2812: invokestatic cos : (D)D
/*     */     //   2815: dload #7
/*     */     //   2817: invokestatic cos : (D)D
/*     */     //   2820: dmul
/*     */     //   2821: dload #35
/*     */     //   2823: dmul
/*     */     //   2824: aload_1
/*     */     //   2825: invokevirtual m_20205_ : ()F
/*     */     //   2828: f2d
/*     */     //   2829: dmul
/*     */     //   2830: dadd
/*     */     //   2831: dstore #9
/*     */     //   2833: aload_1
/*     */     //   2834: invokevirtual m_20186_ : ()D
/*     */     //   2837: aload_1
/*     */     //   2838: invokevirtual m_20206_ : ()F
/*     */     //   2841: f2d
/*     */     //   2842: dadd
/*     */     //   2843: ldc2_w 1.5
/*     */     //   2846: dadd
/*     */     //   2847: dload #7
/*     */     //   2849: invokestatic sin : (D)D
/*     */     //   2852: ldc2_w -1.0
/*     */     //   2855: dmul
/*     */     //   2856: dload #35
/*     */     //   2858: dmul
/*     */     //   2859: aload_1
/*     */     //   2860: invokevirtual m_20205_ : ()F
/*     */     //   2863: f2d
/*     */     //   2864: dmul
/*     */     //   2865: dadd
/*     */     //   2866: dstore #11
/*     */     //   2868: aload_1
/*     */     //   2869: invokevirtual m_20189_ : ()D
/*     */     //   2872: dload #15
/*     */     //   2874: invokestatic sin : (D)D
/*     */     //   2877: dload #7
/*     */     //   2879: invokestatic cos : (D)D
/*     */     //   2882: dmul
/*     */     //   2883: dload #35
/*     */     //   2885: dmul
/*     */     //   2886: aload_1
/*     */     //   2887: invokevirtual m_20205_ : ()F
/*     */     //   2890: f2d
/*     */     //   2891: dmul
/*     */     //   2892: dadd
/*     */     //   2893: dstore #13
/*     */     //   2895: dload #11
/*     */     //   2897: dload #35
/*     */     //   2899: ldc2_w 0.5
/*     */     //   2902: dsub
/*     */     //   2903: ldc2_w 2.0
/*     */     //   2906: dmul
/*     */     //   2907: aload_1
/*     */     //   2908: invokevirtual m_20206_ : ()F
/*     */     //   2911: f2d
/*     */     //   2912: dmul
/*     */     //   2913: dadd
/*     */     //   2914: dstore #11
/*     */     //   2916: aload_0
/*     */     //   2917: aload_1
/*     */     //   2918: invokevirtual m_20205_ : ()F
/*     */     //   2921: f2d
/*     */     //   2922: ldc2_w 0.25
/*     */     //   2925: dmul
/*     */     //   2926: dconst_1
/*     */     //   2927: dconst_0
/*     */     //   2928: ldc2_w 2.0
/*     */     //   2931: dload #9
/*     */     //   2933: dload #9
/*     */     //   2935: dload #15
/*     */     //   2937: ldc2_w 90.0
/*     */     //   2940: invokestatic toRadians : (D)D
/*     */     //   2943: dadd
/*     */     //   2944: invokestatic cos : (D)D
/*     */     //   2947: dload #7
/*     */     //   2949: invokestatic cos : (D)D
/*     */     //   2952: dmul
/*     */     //   2953: dload #35
/*     */     //   2955: dmul
/*     */     //   2956: aload_1
/*     */     //   2957: invokevirtual m_20205_ : ()F
/*     */     //   2960: f2d
/*     */     //   2961: dmul
/*     */     //   2962: dadd
/*     */     //   2963: dload #11
/*     */     //   2965: dload #11
/*     */     //   2967: dload #7
/*     */     //   2969: invokestatic sin : (D)D
/*     */     //   2972: ldc2_w -1.0
/*     */     //   2975: dmul
/*     */     //   2976: dload #35
/*     */     //   2978: dmul
/*     */     //   2979: aload_1
/*     */     //   2980: invokevirtual m_20205_ : ()F
/*     */     //   2983: f2d
/*     */     //   2984: dmul
/*     */     //   2985: dadd
/*     */     //   2986: dload #13
/*     */     //   2988: dload #13
/*     */     //   2990: dload #15
/*     */     //   2992: ldc2_w 90.0
/*     */     //   2995: invokestatic toRadians : (D)D
/*     */     //   2998: dadd
/*     */     //   2999: invokestatic sin : (D)D
/*     */     //   3002: dload #7
/*     */     //   3004: invokestatic cos : (D)D
/*     */     //   3007: dmul
/*     */     //   3008: dload #35
/*     */     //   3010: dmul
/*     */     //   3011: aload_1
/*     */     //   3012: invokevirtual m_20205_ : ()F
/*     */     //   3015: f2d
/*     */     //   3016: dmul
/*     */     //   3017: dadd
/*     */     //   3018: ldc_w 'jujutsucraft:particle_water'
/*     */     //   3021: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
/*     */     //   3024: iinc #45, 1
/*     */     //   3027: goto -> 2759
/*     */     //   3030: goto -> 4961
/*     */     //   3033: aload_1
/*     */     //   3034: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3037: ldc_w 'cnt4'
/*     */     //   3040: aload_1
/*     */     //   3041: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3044: ldc_w 'cnt4'
/*     */     //   3047: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3050: dconst_1
/*     */     //   3051: dadd
/*     */     //   3052: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3055: aload_1
/*     */     //   3056: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3059: ldc_w 'cnt4'
/*     */     //   3062: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3065: dconst_1
/*     */     //   3066: dcmpl
/*     */     //   3067: ifne -> 3563
/*     */     //   3070: aload_1
/*     */     //   3071: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3074: ldc_w 'cnt5'
/*     */     //   3077: dconst_0
/*     */     //   3078: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3081: aload_1
/*     */     //   3082: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   3085: ifeq -> 3103
/*     */     //   3088: aload_1
/*     */     //   3089: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   3092: astore #45
/*     */     //   3094: aload #45
/*     */     //   3096: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*     */     //   3099: iconst_1
/*     */     //   3100: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
/*     */     //   3103: aload_1
/*     */     //   3104: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   3107: ifeq -> 3156
/*     */     //   3110: aload_1
/*     */     //   3111: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   3114: astore #45
/*     */     //   3116: aload #45
/*     */     //   3118: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   3121: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3124: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3127: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   3130: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   3133: ifeq -> 3156
/*     */     //   3136: aload #45
/*     */     //   3138: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3141: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3144: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   3147: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   3150: ldc2_w 4.0
/*     */     //   3153: invokevirtual m_22100_ : (D)V
/*     */     //   3156: aload_1
/*     */     //   3157: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   3160: ifeq -> 3207
/*     */     //   3163: aload_1
/*     */     //   3164: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   3167: astore #45
/*     */     //   3169: aload #45
/*     */     //   3171: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   3174: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3177: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3180: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   3183: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   3186: ifeq -> 3207
/*     */     //   3189: aload #45
/*     */     //   3191: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3194: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3197: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   3200: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   3203: dconst_0
/*     */     //   3204: invokevirtual m_22100_ : (D)V
/*     */     //   3207: aload_0
/*     */     //   3208: aload_1
/*     */     //   3209: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   3212: aload_1
/*     */     //   3213: instanceof net/minecraft/world/entity/player/Player
/*     */     //   3216: ifne -> 3313
/*     */     //   3219: aload_1
/*     */     //   3220: astore #45
/*     */     //   3222: aload #45
/*     */     //   3224: aload_1
/*     */     //   3225: invokevirtual m_146908_ : ()F
/*     */     //   3228: invokevirtual m_146922_ : (F)V
/*     */     //   3231: aload #45
/*     */     //   3233: ldc 90.0
/*     */     //   3235: invokevirtual m_146926_ : (F)V
/*     */     //   3238: aload #45
/*     */     //   3240: aload #45
/*     */     //   3242: invokevirtual m_146908_ : ()F
/*     */     //   3245: invokevirtual m_5618_ : (F)V
/*     */     //   3248: aload #45
/*     */     //   3250: aload #45
/*     */     //   3252: invokevirtual m_146908_ : ()F
/*     */     //   3255: invokevirtual m_5616_ : (F)V
/*     */     //   3258: aload #45
/*     */     //   3260: aload #45
/*     */     //   3262: invokevirtual m_146908_ : ()F
/*     */     //   3265: putfield f_19859_ : F
/*     */     //   3268: aload #45
/*     */     //   3270: aload #45
/*     */     //   3272: invokevirtual m_146909_ : ()F
/*     */     //   3275: putfield f_19860_ : F
/*     */     //   3278: aload #45
/*     */     //   3280: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   3283: ifeq -> 3313
/*     */     //   3286: aload #45
/*     */     //   3288: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   3291: astore #46
/*     */     //   3293: aload #46
/*     */     //   3295: aload #46
/*     */     //   3297: invokevirtual m_146908_ : ()F
/*     */     //   3300: putfield f_20884_ : F
/*     */     //   3303: aload #46
/*     */     //   3305: aload #46
/*     */     //   3307: invokevirtual m_146908_ : ()F
/*     */     //   3310: putfield f_20886_ : F
/*     */     //   3313: aload_1
/*     */     //   3314: invokevirtual m_146908_ : ()F
/*     */     //   3317: ldc 90.0
/*     */     //   3319: fadd
/*     */     //   3320: f2d
/*     */     //   3321: invokestatic toRadians : (D)D
/*     */     //   3324: dstore #15
/*     */     //   3326: aload_1
/*     */     //   3327: invokevirtual m_146909_ : ()F
/*     */     //   3330: f2d
/*     */     //   3331: invokestatic toRadians : (D)D
/*     */     //   3334: dstore #7
/*     */     //   3336: aload_1
/*     */     //   3337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3340: ldc_w 'x_pos'
/*     */     //   3343: aload_1
/*     */     //   3344: invokevirtual m_20185_ : ()D
/*     */     //   3347: dload #15
/*     */     //   3349: invokestatic cos : (D)D
/*     */     //   3352: dload #7
/*     */     //   3354: invokestatic cos : (D)D
/*     */     //   3357: dmul
/*     */     //   3358: ldc2_w 0.6
/*     */     //   3361: aload_1
/*     */     //   3362: invokevirtual m_20205_ : ()F
/*     */     //   3365: f2d
/*     */     //   3366: dadd
/*     */     //   3367: dmul
/*     */     //   3368: dadd
/*     */     //   3369: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3372: aload_1
/*     */     //   3373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3376: ldc_w 'y_pos'
/*     */     //   3379: aload_1
/*     */     //   3380: invokevirtual m_20186_ : ()D
/*     */     //   3383: aload_1
/*     */     //   3384: invokevirtual m_20206_ : ()F
/*     */     //   3387: f2d
/*     */     //   3388: ldc2_w 0.75
/*     */     //   3391: dmul
/*     */     //   3392: dadd
/*     */     //   3393: dload #7
/*     */     //   3395: invokestatic sin : (D)D
/*     */     //   3398: ldc2_w -1.0
/*     */     //   3401: dmul
/*     */     //   3402: ldc2_w 0.6
/*     */     //   3405: aload_1
/*     */     //   3406: invokevirtual m_20205_ : ()F
/*     */     //   3409: f2d
/*     */     //   3410: dadd
/*     */     //   3411: dmul
/*     */     //   3412: dadd
/*     */     //   3413: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3416: aload_1
/*     */     //   3417: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3420: ldc_w 'z_pos'
/*     */     //   3423: aload_1
/*     */     //   3424: invokevirtual m_20189_ : ()D
/*     */     //   3427: dload #15
/*     */     //   3429: invokestatic sin : (D)D
/*     */     //   3432: dload #7
/*     */     //   3434: invokestatic cos : (D)D
/*     */     //   3437: dmul
/*     */     //   3438: ldc2_w 0.6
/*     */     //   3441: aload_1
/*     */     //   3442: invokevirtual m_20205_ : ()F
/*     */     //   3445: f2d
/*     */     //   3446: dadd
/*     */     //   3447: dmul
/*     */     //   3448: dadd
/*     */     //   3449: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3452: aload_1
/*     */     //   3453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3456: ldc_w 'x_power'
/*     */     //   3459: aload_1
/*     */     //   3460: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   3463: getfield f_82479_ : D
/*     */     //   3466: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3469: aload_1
/*     */     //   3470: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3473: ldc_w 'y_power'
/*     */     //   3476: aload_1
/*     */     //   3477: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   3480: getfield f_82480_ : D
/*     */     //   3483: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3486: aload_1
/*     */     //   3487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3490: ldc_w 'z_power'
/*     */     //   3493: aload_1
/*     */     //   3494: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   3497: getfield f_82481_ : D
/*     */     //   3500: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3503: aload_1
/*     */     //   3504: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3507: ldc_w 'cnt7'
/*     */     //   3510: aload_1
/*     */     //   3511: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3514: ldc_w 'x_pos'
/*     */     //   3517: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3520: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3523: aload_1
/*     */     //   3524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3527: ldc_w 'cnt8'
/*     */     //   3530: aload_1
/*     */     //   3531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3534: ldc_w 'y_pos'
/*     */     //   3537: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3540: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3543: aload_1
/*     */     //   3544: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3547: ldc_w 'cnt9'
/*     */     //   3550: aload_1
/*     */     //   3551: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3554: ldc_w 'z_pos'
/*     */     //   3557: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3560: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3563: aload_1
/*     */     //   3564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3567: ldc_w 'x_pos'
/*     */     //   3570: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3573: dstore #9
/*     */     //   3575: aload_1
/*     */     //   3576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3579: ldc_w 'y_pos'
/*     */     //   3582: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3585: dstore #11
/*     */     //   3587: aload_1
/*     */     //   3588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3591: ldc_w 'z_pos'
/*     */     //   3594: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3597: dstore #13
/*     */     //   3599: aload_1
/*     */     //   3600: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3603: ldc_w 'x_power'
/*     */     //   3606: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3609: ldc2_w 0.1
/*     */     //   3612: dmul
/*     */     //   3613: dstore #41
/*     */     //   3615: aload_1
/*     */     //   3616: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3619: ldc_w 'y_power'
/*     */     //   3622: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3625: ldc2_w 0.1
/*     */     //   3628: dmul
/*     */     //   3629: dstore #29
/*     */     //   3631: aload_1
/*     */     //   3632: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3635: ldc_w 'z_power'
/*     */     //   3638: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3641: ldc2_w 0.1
/*     */     //   3644: dmul
/*     */     //   3645: dstore #39
/*     */     //   3647: dconst_0
/*     */     //   3648: dstore #7
/*     */     //   3650: iconst_0
/*     */     //   3651: istore #45
/*     */     //   3653: iload #45
/*     */     //   3655: bipush #35
/*     */     //   3657: if_icmpge -> 4772
/*     */     //   3660: dload #7
/*     */     //   3662: dconst_1
/*     */     //   3663: dadd
/*     */     //   3664: dstore #7
/*     */     //   3666: dload #7
/*     */     //   3668: dconst_0
/*     */     //   3669: dcmpl
/*     */     //   3670: ifle -> 3758
/*     */     //   3673: ldc2_w -10.0
/*     */     //   3676: dstore #7
/*     */     //   3678: aload_1
/*     */     //   3679: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3682: ldc_w 'Damage'
/*     */     //   3685: ldc2_w 12.0
/*     */     //   3688: dload #37
/*     */     //   3690: dmul
/*     */     //   3691: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3694: aload_1
/*     */     //   3695: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3698: ldc_w 'Range'
/*     */     //   3701: ldc2_w 2.0
/*     */     //   3704: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3707: aload_1
/*     */     //   3708: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3711: ldc_w 'knockback'
/*     */     //   3714: dconst_1
/*     */     //   3715: aload_1
/*     */     //   3716: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3719: ldc 'cnt1'
/*     */     //   3721: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3724: ldc2_w 20.0
/*     */     //   3727: dsub
/*     */     //   3728: ldc2_w 0.05
/*     */     //   3731: dmul
/*     */     //   3732: dsub
/*     */     //   3733: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3736: aload_1
/*     */     //   3737: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3740: ldc_w 'projectile_type'
/*     */     //   3743: dconst_1
/*     */     //   3744: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3747: aload_0
/*     */     //   3748: dload #9
/*     */     //   3750: dload #11
/*     */     //   3752: dload #13
/*     */     //   3754: aload_1
/*     */     //   3755: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   3758: iconst_0
/*     */     //   3759: istore_2
/*     */     //   3760: iconst_0
/*     */     //   3761: istore #6
/*     */     //   3763: dload #7
/*     */     //   3765: ldc2_w -10.0
/*     */     //   3768: dcmpl
/*     */     //   3769: ifeq -> 3781
/*     */     //   3772: dload #7
/*     */     //   3774: ldc2_w -5.0
/*     */     //   3777: dcmpl
/*     */     //   3778: ifne -> 3992
/*     */     //   3781: aload_0
/*     */     //   3782: ldc net/minecraft/world/entity/LivingEntity
/*     */     //   3784: new net/minecraft/world/phys/Vec3
/*     */     //   3787: dup
/*     */     //   3788: dload #9
/*     */     //   3790: dload #11
/*     */     //   3792: dload #13
/*     */     //   3794: invokespecial <init> : (DDD)V
/*     */     //   3797: ldc2_w 0.5
/*     */     //   3800: ldc2_w 0.5
/*     */     //   3803: ldc2_w 0.5
/*     */     //   3806: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*     */     //   3809: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   3814: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   3819: invokeinterface isEmpty : ()Z
/*     */     //   3824: ifne -> 3992
/*     */     //   3827: aload_1
/*     */     //   3828: aload_0
/*     */     //   3829: ldc net/minecraft/world/entity/LivingEntity
/*     */     //   3831: new net/minecraft/world/phys/Vec3
/*     */     //   3834: dup
/*     */     //   3835: dload #9
/*     */     //   3837: dload #11
/*     */     //   3839: dload #13
/*     */     //   3841: invokespecial <init> : (DDD)V
/*     */     //   3844: ldc2_w 0.5
/*     */     //   3847: ldc2_w 0.5
/*     */     //   3850: ldc2_w 0.5
/*     */     //   3853: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*     */     //   3856: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   3861: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   3866: invokeinterface stream : ()Ljava/util/stream/Stream;
/*     */     //   3871: new net/mcreator/jujutsucraft/procedures/DagonWaterSkillProcedure$1
/*     */     //   3874: dup
/*     */     //   3875: invokespecial <init> : ()V
/*     */     //   3878: dload #9
/*     */     //   3880: dload #11
/*     */     //   3882: dload #13
/*     */     //   3884: invokevirtual compareDistOf : (DDD)Ljava/util/Comparator;
/*     */     //   3887: invokeinterface sorted : (Ljava/util/Comparator;)Ljava/util/stream/Stream;
/*     */     //   3892: invokeinterface findFirst : ()Ljava/util/Optional;
/*     */     //   3897: aconst_null
/*     */     //   3898: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   3901: checkcast net/minecraft/world/entity/Entity
/*     */     //   3904: if_acmpeq -> 3992
/*     */     //   3907: aload_0
/*     */     //   3908: ldc net/minecraft/world/entity/LivingEntity
/*     */     //   3910: new net/minecraft/world/phys/Vec3
/*     */     //   3913: dup
/*     */     //   3914: dload #9
/*     */     //   3916: dload #11
/*     */     //   3918: dload #13
/*     */     //   3920: invokespecial <init> : (DDD)V
/*     */     //   3923: ldc2_w 0.5
/*     */     //   3926: ldc2_w 0.5
/*     */     //   3929: ldc2_w 0.5
/*     */     //   3932: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*     */     //   3935: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   3940: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   3945: invokeinterface stream : ()Ljava/util/stream/Stream;
/*     */     //   3950: new net/mcreator/jujutsucraft/procedures/DagonWaterSkillProcedure$2
/*     */     //   3953: dup
/*     */     //   3954: invokespecial <init> : ()V
/*     */     //   3957: dload #9
/*     */     //   3959: dload #11
/*     */     //   3961: dload #13
/*     */     //   3963: invokevirtual compareDistOf : (DDD)Ljava/util/Comparator;
/*     */     //   3966: invokeinterface sorted : (Ljava/util/Comparator;)Ljava/util/stream/Stream;
/*     */     //   3971: invokeinterface findFirst : ()Ljava/util/Optional;
/*     */     //   3976: aconst_null
/*     */     //   3977: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   3980: checkcast net/minecraft/world/entity/Entity
/*     */     //   3983: invokevirtual m_6084_ : ()Z
/*     */     //   3986: ifeq -> 3992
/*     */     //   3989: iconst_1
/*     */     //   3990: istore #6
/*     */     //   3992: aload_0
/*     */     //   3993: dload #9
/*     */     //   3995: dload #41
/*     */     //   3997: dadd
/*     */     //   3998: dload #11
/*     */     //   4000: dload #13
/*     */     //   4002: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   4005: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
/*     */     //   4010: ifeq -> 4023
/*     */     //   4013: dload #9
/*     */     //   4015: dload #41
/*     */     //   4017: dadd
/*     */     //   4018: dstore #9
/*     */     //   4020: goto -> 4025
/*     */     //   4023: iconst_1
/*     */     //   4024: istore_2
/*     */     //   4025: aload_0
/*     */     //   4026: dload #9
/*     */     //   4028: dload #11
/*     */     //   4030: dload #29
/*     */     //   4032: dadd
/*     */     //   4033: dload #13
/*     */     //   4035: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   4038: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
/*     */     //   4043: ifeq -> 4056
/*     */     //   4046: dload #11
/*     */     //   4048: dload #29
/*     */     //   4050: dadd
/*     */     //   4051: dstore #11
/*     */     //   4053: goto -> 4058
/*     */     //   4056: iconst_1
/*     */     //   4057: istore_2
/*     */     //   4058: aload_0
/*     */     //   4059: dload #9
/*     */     //   4061: dload #11
/*     */     //   4063: dload #13
/*     */     //   4065: dload #39
/*     */     //   4067: dadd
/*     */     //   4068: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   4071: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
/*     */     //   4076: ifeq -> 4089
/*     */     //   4079: dload #13
/*     */     //   4081: dload #39
/*     */     //   4083: dadd
/*     */     //   4084: dstore #13
/*     */     //   4086: goto -> 4091
/*     */     //   4089: iconst_1
/*     */     //   4090: istore_2
/*     */     //   4091: iload_2
/*     */     //   4092: ifne -> 4100
/*     */     //   4095: iload #6
/*     */     //   4097: ifeq -> 4766
/*     */     //   4100: aload_1
/*     */     //   4101: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4104: ldc_w 'cnt4'
/*     */     //   4107: aload_1
/*     */     //   4108: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4111: ldc_w 'cnt4'
/*     */     //   4114: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4117: dconst_1
/*     */     //   4118: dsub
/*     */     //   4119: dconst_1
/*     */     //   4120: invokestatic max : (DD)D
/*     */     //   4123: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4126: aload_1
/*     */     //   4127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4130: ldc_w 'cnt5'
/*     */     //   4133: aload_1
/*     */     //   4134: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4137: ldc_w 'cnt5'
/*     */     //   4140: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4143: dconst_1
/*     */     //   4144: dadd
/*     */     //   4145: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4148: aload_1
/*     */     //   4149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4152: ldc_w 'Damage'
/*     */     //   4155: ldc2_w 9.0
/*     */     //   4158: dload #37
/*     */     //   4160: dmul
/*     */     //   4161: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4164: aload_1
/*     */     //   4165: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4168: ldc_w 'Range'
/*     */     //   4171: ldc2_w 24.0
/*     */     //   4174: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4177: aload_1
/*     */     //   4178: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4181: ldc_w 'knockback'
/*     */     //   4184: dconst_1
/*     */     //   4185: aload_1
/*     */     //   4186: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4189: ldc 'cnt1'
/*     */     //   4191: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4194: ldc2_w 20.0
/*     */     //   4197: dsub
/*     */     //   4198: ldc2_w 0.05
/*     */     //   4201: dmul
/*     */     //   4202: dsub
/*     */     //   4203: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4206: aload_1
/*     */     //   4207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4210: ldc_w 'projectile_type'
/*     */     //   4213: dconst_1
/*     */     //   4214: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4217: aload_0
/*     */     //   4218: dload #9
/*     */     //   4220: dload #11
/*     */     //   4222: dload #13
/*     */     //   4224: aload_1
/*     */     //   4225: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   4228: iload_2
/*     */     //   4229: ifeq -> 4272
/*     */     //   4232: aload_1
/*     */     //   4233: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4236: ldc_w 'BlockRange'
/*     */     //   4239: ldc2_w 4.0
/*     */     //   4242: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4245: aload_1
/*     */     //   4246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4249: ldc_w 'BlockDamage'
/*     */     //   4252: ldc2_w 2.0
/*     */     //   4255: dload #37
/*     */     //   4257: dmul
/*     */     //   4258: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4261: aload_0
/*     */     //   4262: dload #9
/*     */     //   4264: dload #11
/*     */     //   4266: dload #13
/*     */     //   4268: aload_1
/*     */     //   4269: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   4272: aload_0
/*     */     //   4273: instanceof net/minecraft/world/level/Level
/*     */     //   4276: ifeq -> 4379
/*     */     //   4279: aload_0
/*     */     //   4280: checkcast net/minecraft/world/level/Level
/*     */     //   4283: astore #46
/*     */     //   4285: aload #46
/*     */     //   4287: invokevirtual m_5776_ : ()Z
/*     */     //   4290: ifne -> 4339
/*     */     //   4293: aload #46
/*     */     //   4295: aconst_null
/*     */     //   4296: dload #9
/*     */     //   4298: dload #11
/*     */     //   4300: dload #13
/*     */     //   4302: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   4305: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   4308: new net/minecraft/resources/ResourceLocation
/*     */     //   4311: dup
/*     */     //   4312: ldc_w 'entity.player.splash'
/*     */     //   4315: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   4318: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   4323: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   4326: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   4329: ldc_w 4.0
/*     */     //   4332: fconst_1
/*     */     //   4333: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   4336: goto -> 4379
/*     */     //   4339: aload #46
/*     */     //   4341: dload #9
/*     */     //   4343: dload #11
/*     */     //   4345: dload #13
/*     */     //   4347: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   4350: new net/minecraft/resources/ResourceLocation
/*     */     //   4353: dup
/*     */     //   4354: ldc_w 'entity.player.splash'
/*     */     //   4357: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   4360: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   4365: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   4368: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   4371: ldc_w 4.0
/*     */     //   4374: fconst_1
/*     */     //   4375: iconst_0
/*     */     //   4376: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   4379: iconst_0
/*     */     //   4380: istore #46
/*     */     //   4382: iload #46
/*     */     //   4384: bipush #36
/*     */     //   4386: if_icmpge -> 4453
/*     */     //   4389: aload_0
/*     */     //   4390: dconst_1
/*     */     //   4391: ldc2_w 90.0
/*     */     //   4394: dconst_0
/*     */     //   4395: ldc2_w 4.0
/*     */     //   4398: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   4401: dconst_0
/*     */     //   4402: ldc2_w 4.0
/*     */     //   4405: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   4408: dload #9
/*     */     //   4410: dload #9
/*     */     //   4412: dload #11
/*     */     //   4414: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   4417: dconst_0
/*     */     //   4418: ldc2_w 0.25
/*     */     //   4421: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   4424: dadd
/*     */     //   4425: dload #11
/*     */     //   4427: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   4430: dconst_0
/*     */     //   4431: dconst_1
/*     */     //   4432: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   4435: dadd
/*     */     //   4436: dconst_0
/*     */     //   4437: dload #13
/*     */     //   4439: dload #13
/*     */     //   4441: ldc_w 'jujutsucraft:particle_water_2'
/*     */     //   4444: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
/*     */     //   4447: iinc #46, 1
/*     */     //   4450: goto -> 4382
/*     */     //   4453: aload_0
/*     */     //   4454: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   4457: ifeq -> 4763
/*     */     //   4460: aload_0
/*     */     //   4461: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   4464: astore #46
/*     */     //   4466: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_WATER : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   4469: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   4472: checkcast net/minecraft/world/entity/EntityType
/*     */     //   4475: aload #46
/*     */     //   4477: aconst_null
/*     */     //   4478: aconst_null
/*     */     //   4479: dload #9
/*     */     //   4481: dload #11
/*     */     //   4483: dconst_1
/*     */     //   4484: dadd
/*     */     //   4485: dload #13
/*     */     //   4487: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   4490: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
/*     */     //   4493: iconst_0
/*     */     //   4494: iconst_0
/*     */     //   4495: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
/*     */     //   4498: astore #47
/*     */     //   4500: aload #47
/*     */     //   4502: ifnull -> 4763
/*     */     //   4505: aload #47
/*     */     //   4507: aload_0
/*     */     //   4508: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   4513: invokeinterface m_188501_ : ()F
/*     */     //   4518: ldc 360.0
/*     */     //   4520: fmul
/*     */     //   4521: invokevirtual m_146922_ : (F)V
/*     */     //   4524: aload_1
/*     */     //   4525: aload #47
/*     */     //   4527: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   4530: aload #47
/*     */     //   4532: astore #48
/*     */     //   4534: aload #48
/*     */     //   4536: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   4539: dconst_0
/*     */     //   4540: ldc2_w 360.0
/*     */     //   4543: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   4546: d2f
/*     */     //   4547: invokevirtual m_146922_ : (F)V
/*     */     //   4550: aload #48
/*     */     //   4552: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   4555: ldc2_w -22.5
/*     */     //   4558: dconst_0
/*     */     //   4559: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   4562: d2f
/*     */     //   4563: invokevirtual m_146926_ : (F)V
/*     */     //   4566: aload #48
/*     */     //   4568: aload #48
/*     */     //   4570: invokevirtual m_146908_ : ()F
/*     */     //   4573: invokevirtual m_5618_ : (F)V
/*     */     //   4576: aload #48
/*     */     //   4578: aload #48
/*     */     //   4580: invokevirtual m_146908_ : ()F
/*     */     //   4583: invokevirtual m_5616_ : (F)V
/*     */     //   4586: aload #48
/*     */     //   4588: aload #48
/*     */     //   4590: invokevirtual m_146908_ : ()F
/*     */     //   4593: putfield f_19859_ : F
/*     */     //   4596: aload #48
/*     */     //   4598: aload #48
/*     */     //   4600: invokevirtual m_146909_ : ()F
/*     */     //   4603: putfield f_19860_ : F
/*     */     //   4606: aload #48
/*     */     //   4608: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   4611: ifeq -> 4641
/*     */     //   4614: aload #48
/*     */     //   4616: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   4619: astore #49
/*     */     //   4621: aload #49
/*     */     //   4623: aload #49
/*     */     //   4625: invokevirtual m_146908_ : ()F
/*     */     //   4628: putfield f_20884_ : F
/*     */     //   4631: aload #49
/*     */     //   4633: aload #49
/*     */     //   4635: invokevirtual m_146908_ : ()F
/*     */     //   4638: putfield f_20886_ : F
/*     */     //   4641: aload #47
/*     */     //   4643: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4646: ldc_w 'x_power'
/*     */     //   4649: aload #47
/*     */     //   4651: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   4654: getfield f_82479_ : D
/*     */     //   4657: ldc2_w 6.0
/*     */     //   4660: dmul
/*     */     //   4661: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4664: aload #47
/*     */     //   4666: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4669: ldc_w 'y_power'
/*     */     //   4672: aload #47
/*     */     //   4674: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   4677: getfield f_82480_ : D
/*     */     //   4680: ldc2_w 6.0
/*     */     //   4683: dmul
/*     */     //   4684: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4687: aload #47
/*     */     //   4689: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4692: ldc_w 'z_power'
/*     */     //   4695: aload #47
/*     */     //   4697: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   4700: getfield f_82481_ : D
/*     */     //   4703: ldc2_w 6.0
/*     */     //   4706: dmul
/*     */     //   4707: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4710: aload #47
/*     */     //   4712: new net/minecraft/world/phys/Vec3
/*     */     //   4715: dup
/*     */     //   4716: aload #47
/*     */     //   4718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4721: ldc_w 'x_power'
/*     */     //   4724: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4727: aload #47
/*     */     //   4729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4732: ldc_w 'y_power'
/*     */     //   4735: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4738: aload #47
/*     */     //   4740: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4743: ldc_w 'z_power'
/*     */     //   4746: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4749: invokespecial <init> : (DDD)V
/*     */     //   4752: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   4755: aload #46
/*     */     //   4757: aload #47
/*     */     //   4759: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   4762: pop
/*     */     //   4763: goto -> 4772
/*     */     //   4766: iinc #45, 1
/*     */     //   4769: goto -> 3653
/*     */     //   4772: aload_1
/*     */     //   4773: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4776: ldc_w 'x_pos'
/*     */     //   4779: dload #9
/*     */     //   4781: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4784: aload_1
/*     */     //   4785: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4788: ldc_w 'y_pos'
/*     */     //   4791: dload #11
/*     */     //   4793: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4796: aload_1
/*     */     //   4797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4800: ldc_w 'z_pos'
/*     */     //   4803: dload #13
/*     */     //   4805: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4808: aload_1
/*     */     //   4809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4812: ldc_w 'cnt7'
/*     */     //   4815: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4818: dstore #9
/*     */     //   4820: aload_1
/*     */     //   4821: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4824: ldc_w 'cnt8'
/*     */     //   4827: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4830: dstore #11
/*     */     //   4832: aload_1
/*     */     //   4833: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4836: ldc_w 'cnt9'
/*     */     //   4839: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4842: dstore #13
/*     */     //   4844: iconst_0
/*     */     //   4845: istore #45
/*     */     //   4847: iload #45
/*     */     //   4849: bipush #20
/*     */     //   4851: if_icmpge -> 4907
/*     */     //   4854: aload_0
/*     */     //   4855: ldc2_w 0.5
/*     */     //   4858: dconst_1
/*     */     //   4859: ldc2_w 5.0
/*     */     //   4862: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   4865: ldc2_w 5.0
/*     */     //   4868: ldc2_w 10.0
/*     */     //   4871: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   4874: dload #9
/*     */     //   4876: dload #9
/*     */     //   4878: dload #41
/*     */     //   4880: dadd
/*     */     //   4881: dload #11
/*     */     //   4883: dload #11
/*     */     //   4885: dload #29
/*     */     //   4887: dadd
/*     */     //   4888: dload #13
/*     */     //   4890: dload #13
/*     */     //   4892: dload #39
/*     */     //   4894: dadd
/*     */     //   4895: ldc_w 'jujutsucraft:particle_water'
/*     */     //   4898: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
/*     */     //   4901: iinc #45, 1
/*     */     //   4904: goto -> 4847
/*     */     //   4907: aload_1
/*     */     //   4908: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4911: ldc_w 'cnt5'
/*     */     //   4914: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4917: ldc2_w 40.0
/*     */     //   4920: dcmpl
/*     */     //   4921: ifle -> 4934
/*     */     //   4924: aload_1
/*     */     //   4925: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4928: ldc 'skill'
/*     */     //   4930: dconst_0
/*     */     //   4931: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4934: aload_1
/*     */     //   4935: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4938: ldc_w 'cnt4'
/*     */     //   4941: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4944: ldc2_w 15.0
/*     */     //   4947: dcmpl
/*     */     //   4948: ifle -> 4961
/*     */     //   4951: aload_1
/*     */     //   4952: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4955: ldc 'skill'
/*     */     //   4957: dconst_0
/*     */     //   4958: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4961: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #39	-> 0
/*     */     //   #40	-> 4
/*     */     //   #41	-> 5
/*     */     //   #42	-> 7
/*     */     //   #43	-> 9
/*     */     //   #44	-> 12
/*     */     //   #45	-> 15
/*     */     //   #46	-> 18
/*     */     //   #47	-> 21
/*     */     //   #48	-> 24
/*     */     //   #49	-> 27
/*     */     //   #50	-> 30
/*     */     //   #51	-> 33
/*     */     //   #52	-> 36
/*     */     //   #53	-> 39
/*     */     //   #54	-> 42
/*     */     //   #55	-> 45
/*     */     //   #56	-> 48
/*     */     //   #57	-> 51
/*     */     //   #58	-> 54
/*     */     //   #59	-> 57
/*     */     //   #60	-> 60
/*     */     //   #61	-> 63
/*     */     //   #62	-> 66
/*     */     //   #63	-> 69
/*     */     //   #64	-> 72
/*     */     //   #65	-> 75
/*     */     //   #66	-> 95
/*     */     //   #67	-> 101
/*     */     //   #68	-> 118
/*     */     //   #69	-> 141
/*     */     //   #70	-> 164
/*     */     //   #71	-> 188
/*     */     //   #72	-> 223
/*     */     //   #73	-> 239
/*     */     //   #74	-> 263
/*     */     //   #75	-> 284
/*     */     //   #76	-> 289
/*     */     //   #77	-> 302
/*     */     //   #80	-> 368
/*     */     //   #81	-> 381
/*     */     //   #82	-> 391
/*     */     //   #83	-> 395
/*     */     //   #84	-> 416
/*     */     //   #85	-> 445
/*     */     //   #86	-> 466
/*     */     //   #87	-> 479
/*     */     //   #89	-> 526
/*     */     //   #90	-> 556
/*     */     //   #91	-> 580
/*     */     //   #92	-> 596
/*     */     //   #93	-> 618
/*     */     //   #95	-> 625
/*     */     //   #96	-> 653
/*     */     //   #102	-> 672
/*     */     //   #103	-> 688
/*     */     //   #104	-> 700
/*     */     //   #105	-> 721
/*     */     //   #108	-> 738
/*     */     //   #109	-> 754
/*     */     //   #111	-> 765
/*     */     //   #115	-> 774
/*     */     //   #116	-> 794
/*     */     //   #117	-> 804
/*     */     //   #119	-> 811
/*     */     //   #120	-> 814
/*     */     //   #121	-> 834
/*     */     //   #122	-> 842
/*     */     //   #123	-> 852
/*     */     //   #124	-> 862
/*     */     //   #125	-> 872
/*     */     //   #126	-> 882
/*     */     //   #127	-> 897
/*     */     //   #128	-> 907
/*     */     //   #131	-> 917
/*     */     //   #132	-> 945
/*     */     //   #133	-> 972
/*     */     //   #134	-> 1030
/*     */     //   #135	-> 1057
/*     */     //   #137	-> 1067
/*     */     //   #138	-> 1088
/*     */     //   #139	-> 1109
/*     */     //   #141	-> 1130
/*     */     //   #142	-> 1133
/*     */     //   #143	-> 1141
/*     */     //   #144	-> 1149
/*     */     //   #145	-> 1159
/*     */     //   #146	-> 1169
/*     */     //   #147	-> 1179
/*     */     //   #148	-> 1189
/*     */     //   #149	-> 1204
/*     */     //   #150	-> 1214
/*     */     //   #153	-> 1224
/*     */     //   #154	-> 1237
/*     */     //   #155	-> 1247
/*     */     //   #156	-> 1259
/*     */     //   #157	-> 1280
/*     */     //   #158	-> 1309
/*     */     //   #159	-> 1330
/*     */     //   #160	-> 1343
/*     */     //   #161	-> 1351
/*     */     //   #163	-> 1395
/*     */     //   #166	-> 1433
/*     */     //   #167	-> 1446
/*     */     //   #168	-> 1478
/*     */     //   #169	-> 1483
/*     */     //   #170	-> 1502
/*     */     //   #172	-> 1508
/*     */     //   #173	-> 1512
/*     */     //   #174	-> 1521
/*     */     //   #175	-> 1530
/*     */     //   #176	-> 1540
/*     */     //   #177	-> 1550
/*     */     //   #178	-> 1560
/*     */     //   #179	-> 1570
/*     */     //   #180	-> 1585
/*     */     //   #181	-> 1595
/*     */     //   #184	-> 1605
/*     */     //   #185	-> 1633
/*     */     //   #186	-> 1661
/*     */     //   #187	-> 1689
/*     */     //   #188	-> 1696
/*     */     //   #187	-> 1749
/*     */     //   #189	-> 1752
/*     */     //   #190	-> 1757
/*     */     //   #191	-> 1772
/*     */     //   #192	-> 1787
/*     */     //   #193	-> 1795
/*     */     //   #195	-> 1802
/*     */     //   #194	-> 1807
/*     */     //   #195	-> 1838
/*     */     //   #196	-> 1872
/*     */     //   #192	-> 1895
/*     */     //   #198	-> 1898
/*     */     //   #201	-> 1906
/*     */     //   #202	-> 1911
/*     */     //   #203	-> 1975
/*     */     //   #206	-> 1988
/*     */     //   #207	-> 2052
/*     */     //   #212	-> 2065
/*     */     //   #213	-> 2080
/*     */     //   #214	-> 2113
/*     */     //   #215	-> 2133
/*     */     //   #216	-> 2166
/*     */     //   #217	-> 2184
/*     */     //   #219	-> 2189
/*     */     //   #220	-> 2196
/*     */     //   #221	-> 2201
/*     */     //   #222	-> 2217
/*     */     //   #223	-> 2224
/*     */     //   #224	-> 2231
/*     */     //   #225	-> 2240
/*     */     //   #226	-> 2256
/*     */     //   #227	-> 2265
/*     */     //   #229	-> 2281
/*     */     //   #232	-> 2284
/*     */     //   #234	-> 2311
/*     */     //   #235	-> 2325
/*     */     //   #236	-> 2338
/*     */     //   #238	-> 2347
/*     */     //   #239	-> 2354
/*     */     //   #241	-> 2376
/*     */     //   #242	-> 2393
/*     */     //   #243	-> 2423
/*     */     //   #244	-> 2447
/*     */     //   #245	-> 2463
/*     */     //   #246	-> 2485
/*     */     //   #248	-> 2492
/*     */     //   #249	-> 2520
/*     */     //   #255	-> 2539
/*     */     //   #256	-> 2555
/*     */     //   #257	-> 2567
/*     */     //   #258	-> 2588
/*     */     //   #261	-> 2605
/*     */     //   #262	-> 2621
/*     */     //   #264	-> 2630
/*     */     //   #268	-> 2636
/*     */     //   #269	-> 2660
/*     */     //   #270	-> 2695
/*     */     //   #271	-> 2711
/*     */     //   #272	-> 2735
/*     */     //   #273	-> 2756
/*     */     //   #274	-> 2773
/*     */     //   #275	-> 2788
/*     */     //   #276	-> 2794
/*     */     //   #277	-> 2806
/*     */     //   #278	-> 2833
/*     */     //   #279	-> 2868
/*     */     //   #280	-> 2895
/*     */     //   #281	-> 2916
/*     */     //   #282	-> 2969
/*     */     //   #281	-> 3021
/*     */     //   #273	-> 3024
/*     */     //   #285	-> 3033
/*     */     //   #286	-> 3055
/*     */     //   #287	-> 3070
/*     */     //   #288	-> 3081
/*     */     //   #289	-> 3094
/*     */     //   #290	-> 3103
/*     */     //   #291	-> 3136
/*     */     //   #292	-> 3156
/*     */     //   #293	-> 3189
/*     */     //   #294	-> 3207
/*     */     //   #295	-> 3212
/*     */     //   #297	-> 3219
/*     */     //   #298	-> 3222
/*     */     //   #299	-> 3231
/*     */     //   #300	-> 3238
/*     */     //   #301	-> 3248
/*     */     //   #302	-> 3258
/*     */     //   #303	-> 3268
/*     */     //   #304	-> 3278
/*     */     //   #305	-> 3293
/*     */     //   #306	-> 3303
/*     */     //   #310	-> 3313
/*     */     //   #311	-> 3326
/*     */     //   #312	-> 3336
/*     */     //   #313	-> 3372
/*     */     //   #314	-> 3416
/*     */     //   #315	-> 3452
/*     */     //   #316	-> 3469
/*     */     //   #317	-> 3486
/*     */     //   #318	-> 3503
/*     */     //   #319	-> 3523
/*     */     //   #320	-> 3543
/*     */     //   #322	-> 3563
/*     */     //   #323	-> 3575
/*     */     //   #324	-> 3587
/*     */     //   #325	-> 3599
/*     */     //   #326	-> 3615
/*     */     //   #327	-> 3631
/*     */     //   #328	-> 3647
/*     */     //   #329	-> 3650
/*     */     //   #330	-> 3660
/*     */     //   #331	-> 3666
/*     */     //   #332	-> 3673
/*     */     //   #333	-> 3678
/*     */     //   #334	-> 3694
/*     */     //   #335	-> 3707
/*     */     //   #336	-> 3736
/*     */     //   #337	-> 3747
/*     */     //   #339	-> 3758
/*     */     //   #340	-> 3760
/*     */     //   #341	-> 3763
/*     */     //   #342	-> 3781
/*     */     //   #343	-> 3827
/*     */     //   #347	-> 3884
/*     */     //   #343	-> 3887
/*     */     //   #347	-> 3892
/*     */     //   #348	-> 3932
/*     */     //   #352	-> 3963
/*     */     //   #348	-> 3966
/*     */     //   #352	-> 3971
/*     */     //   #353	-> 3989
/*     */     //   #357	-> 3992
/*     */     //   #358	-> 4013
/*     */     //   #360	-> 4023
/*     */     //   #362	-> 4025
/*     */     //   #363	-> 4046
/*     */     //   #365	-> 4056
/*     */     //   #367	-> 4058
/*     */     //   #368	-> 4079
/*     */     //   #370	-> 4089
/*     */     //   #372	-> 4091
/*     */     //   #373	-> 4100
/*     */     //   #374	-> 4126
/*     */     //   #375	-> 4148
/*     */     //   #376	-> 4164
/*     */     //   #377	-> 4177
/*     */     //   #378	-> 4206
/*     */     //   #379	-> 4217
/*     */     //   #380	-> 4228
/*     */     //   #381	-> 4232
/*     */     //   #382	-> 4245
/*     */     //   #383	-> 4261
/*     */     //   #385	-> 4272
/*     */     //   #386	-> 4285
/*     */     //   #387	-> 4293
/*     */     //   #389	-> 4339
/*     */     //   #392	-> 4379
/*     */     //   #393	-> 4389
/*     */     //   #394	-> 4427
/*     */     //   #393	-> 4444
/*     */     //   #392	-> 4447
/*     */     //   #396	-> 4453
/*     */     //   #397	-> 4466
/*     */     //   #398	-> 4500
/*     */     //   #399	-> 4505
/*     */     //   #400	-> 4524
/*     */     //   #402	-> 4530
/*     */     //   #403	-> 4534
/*     */     //   #404	-> 4550
/*     */     //   #405	-> 4566
/*     */     //   #406	-> 4576
/*     */     //   #407	-> 4586
/*     */     //   #408	-> 4596
/*     */     //   #409	-> 4606
/*     */     //   #410	-> 4621
/*     */     //   #411	-> 4631
/*     */     //   #414	-> 4641
/*     */     //   #415	-> 4664
/*     */     //   #416	-> 4687
/*     */     //   #417	-> 4710
/*     */     //   #418	-> 4718
/*     */     //   #419	-> 4755
/*     */     //   #422	-> 4763
/*     */     //   #329	-> 4766
/*     */     //   #425	-> 4772
/*     */     //   #426	-> 4784
/*     */     //   #427	-> 4796
/*     */     //   #428	-> 4808
/*     */     //   #429	-> 4820
/*     */     //   #430	-> 4832
/*     */     //   #431	-> 4844
/*     */     //   #432	-> 4854
/*     */     //   #431	-> 4901
/*     */     //   #434	-> 4907
/*     */     //   #435	-> 4924
/*     */     //   #437	-> 4934
/*     */     //   #438	-> 4951
/*     */     //   #442	-> 4961
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   177	46	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   252	32	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   302	63	45	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   479	47	45	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   653	19	45	_setval	D
/*     */     //   713	25	45	_level	Lnet/minecraft/world/level/Level;
/*     */     //   897	20	46	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   814	103	45	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   930	8	45	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   958	8	46	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   985	8	47	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1010	8	46	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1043	8	46	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1204	20	46	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1133	91	45	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   1343	90	45	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1585	20	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1512	93	47	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   1772	15	47	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/EntityWaterEntity;
/*     */     //   1478	428	46	entityinstance	Lnet/minecraft/world/entity/Entity;
/*     */     //   1446	460	45	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1935	25	45	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2012	25	45	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2093	40	45	_livingEntity97	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2146	38	45	_livingEntity98	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2338	9	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2520	19	45	_setval	D
/*     */     //   2580	25	45	_level	Lnet/minecraft/world/level/Level;
/*     */     //   2649	46	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2724	32	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2759	271	45	index0	I
/*     */     //   3094	9	45	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   3116	40	45	_livingEntity149	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   3169	38	45	_livingEntity150	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   3293	20	46	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   3222	91	45	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   4285	94	46	_level	Lnet/minecraft/world/level/Level;
/*     */     //   4382	71	46	index2	I
/*     */     //   4621	20	49	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   4534	107	48	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   4500	263	47	entityinstance	Lnet/minecraft/world/entity/Entity;
/*     */     //   4466	297	46	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   3653	1119	45	index1	I
/*     */     //   4847	60	45	index3	I
/*     */     //   0	4962	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	4962	1	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   7	4955	2	logic_a	Z
/*     */     //   9	4953	3	pitch	Z
/*     */     //   12	4950	4	player	Z
/*     */     //   15	4947	5	blood	Z
/*     */     //   18	4944	6	logic_b	Z
/*     */     //   21	4941	7	dis	D
/*     */     //   24	4938	9	x_pos	D
/*     */     //   27	4935	11	y_pos	D
/*     */     //   30	4932	13	z_pos	D
/*     */     //   33	4929	15	yaw	D
/*     */     //   36	4926	17	picth	D
/*     */     //   39	4923	19	yaw2	D
/*     */     //   42	4920	21	pitch2	D
/*     */     //   45	4917	23	strength	D
/*     */     //   48	4914	25	HP	D
/*     */     //   51	4911	27	y_velocity	D
/*     */     //   54	4908	29	y_power	D
/*     */     //   57	4905	31	level	D
/*     */     //   60	4902	33	height	D
/*     */     //   63	4899	35	distance	D
/*     */     //   66	4896	37	CNT6	D
/*     */     //   69	4893	39	z_power	D
/*     */     //   72	4890	41	x_power	D
/*     */     //   75	4887	43	range	D
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DagonWaterSkillProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */