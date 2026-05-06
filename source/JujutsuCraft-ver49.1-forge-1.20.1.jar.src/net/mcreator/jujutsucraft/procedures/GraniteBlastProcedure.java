/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.BulletCannonProjectileEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class GraniteBlastProcedure {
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
/*     */     //   39: dconst_0
/*     */     //   40: dstore #28
/*     */     //   42: aload #7
/*     */     //   44: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   47: ldc 'cnt1'
/*     */     //   49: aload #7
/*     */     //   51: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   54: ldc 'cnt1'
/*     */     //   56: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   59: dconst_1
/*     */     //   60: dadd
/*     */     //   61: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   64: aload #7
/*     */     //   66: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   69: ifeq -> 111
/*     */     //   72: aload #7
/*     */     //   74: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   77: astore #30
/*     */     //   79: aload #30
/*     */     //   81: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   84: invokevirtual m_5776_ : ()Z
/*     */     //   87: ifne -> 111
/*     */     //   90: aload #30
/*     */     //   92: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   95: dup
/*     */     //   96: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   99: bipush #10
/*     */     //   101: iconst_5
/*     */     //   102: iconst_0
/*     */     //   103: iconst_0
/*     */     //   104: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   107: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   110: pop
/*     */     //   111: aload #7
/*     */     //   113: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   116: dstore #28
/*     */     //   118: aload #7
/*     */     //   120: invokevirtual m_146908_ : ()F
/*     */     //   123: ldc 90.0
/*     */     //   125: fadd
/*     */     //   126: f2d
/*     */     //   127: invokestatic toRadians : (D)D
/*     */     //   130: dstore #16
/*     */     //   132: aload #7
/*     */     //   134: invokevirtual m_146909_ : ()F
/*     */     //   137: f2d
/*     */     //   138: invokestatic toRadians : (D)D
/*     */     //   141: dstore #18
/*     */     //   143: aload #7
/*     */     //   145: invokevirtual m_20185_ : ()D
/*     */     //   148: dload #16
/*     */     //   150: invokestatic cos : (D)D
/*     */     //   153: dload #18
/*     */     //   155: invokestatic cos : (D)D
/*     */     //   158: dmul
/*     */     //   159: fconst_1
/*     */     //   160: aload #7
/*     */     //   162: invokevirtual m_20205_ : ()F
/*     */     //   165: fadd
/*     */     //   166: f2d
/*     */     //   167: dmul
/*     */     //   168: dadd
/*     */     //   169: dstore #10
/*     */     //   171: aload #7
/*     */     //   173: invokevirtual m_20186_ : ()D
/*     */     //   176: aload #7
/*     */     //   178: invokevirtual m_20206_ : ()F
/*     */     //   181: f2d
/*     */     //   182: ldc2_w 1.1
/*     */     //   185: dmul
/*     */     //   186: dadd
/*     */     //   187: dload #18
/*     */     //   189: invokestatic sin : (D)D
/*     */     //   192: ldc2_w -1.0
/*     */     //   195: dmul
/*     */     //   196: fconst_1
/*     */     //   197: aload #7
/*     */     //   199: invokevirtual m_20205_ : ()F
/*     */     //   202: fadd
/*     */     //   203: f2d
/*     */     //   204: dmul
/*     */     //   205: dadd
/*     */     //   206: dstore #12
/*     */     //   208: aload #7
/*     */     //   210: invokevirtual m_20189_ : ()D
/*     */     //   213: dload #16
/*     */     //   215: invokestatic sin : (D)D
/*     */     //   218: dload #18
/*     */     //   220: invokestatic cos : (D)D
/*     */     //   223: dmul
/*     */     //   224: fconst_1
/*     */     //   225: aload #7
/*     */     //   227: invokevirtual m_20205_ : ()F
/*     */     //   230: fadd
/*     */     //   231: f2d
/*     */     //   232: dmul
/*     */     //   233: dadd
/*     */     //   234: dstore #14
/*     */     //   236: dconst_1
/*     */     //   237: aload #7
/*     */     //   239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   242: ldc 'cnt6'
/*     */     //   244: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   247: ldc2_w 0.1
/*     */     //   250: dmul
/*     */     //   251: dadd
/*     */     //   252: dstore #26
/*     */     //   254: aload #7
/*     */     //   256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   259: ldc 'cnt1'
/*     */     //   261: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   264: ldc2_w 10.0
/*     */     //   267: dcmpg
/*     */     //   268: ifge -> 1272
/*     */     //   271: aload #7
/*     */     //   273: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   276: ifeq -> 333
/*     */     //   279: aload #7
/*     */     //   281: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   284: astore #30
/*     */     //   286: aload #30
/*     */     //   288: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   291: invokevirtual m_5776_ : ()Z
/*     */     //   294: ifne -> 333
/*     */     //   297: aload #30
/*     */     //   299: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   302: dup
/*     */     //   303: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   306: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   309: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   312: aload #7
/*     */     //   314: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   317: ldc 'COOLDOWN_TICKS'
/*     */     //   319: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   322: d2i
/*     */     //   323: iconst_0
/*     */     //   324: iconst_0
/*     */     //   325: iconst_0
/*     */     //   326: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   329: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   332: pop
/*     */     //   333: aload #7
/*     */     //   335: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   338: ldc 'cnt1'
/*     */     //   340: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   343: dconst_1
/*     */     //   344: dcmpl
/*     */     //   345: ifne -> 445
/*     */     //   348: aload_0
/*     */     //   349: instanceof net/minecraft/world/level/Level
/*     */     //   352: ifeq -> 445
/*     */     //   355: aload_0
/*     */     //   356: checkcast net/minecraft/world/level/Level
/*     */     //   359: astore #30
/*     */     //   361: aload #30
/*     */     //   363: invokevirtual m_5776_ : ()Z
/*     */     //   366: ifne -> 410
/*     */     //   369: aload #30
/*     */     //   371: aconst_null
/*     */     //   372: dload_1
/*     */     //   373: dload_3
/*     */     //   374: dload #5
/*     */     //   376: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   379: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   382: new net/minecraft/resources/ResourceLocation
/*     */     //   385: dup
/*     */     //   386: ldc 'entity.wither.shoot'
/*     */     //   388: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   391: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   396: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   399: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   402: fconst_1
/*     */     //   403: fconst_1
/*     */     //   404: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   407: goto -> 445
/*     */     //   410: aload #30
/*     */     //   412: dload_1
/*     */     //   413: dload_3
/*     */     //   414: dload #5
/*     */     //   416: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   419: new net/minecraft/resources/ResourceLocation
/*     */     //   422: dup
/*     */     //   423: ldc 'entity.wither.shoot'
/*     */     //   425: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   428: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   433: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   436: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   439: fconst_1
/*     */     //   440: fconst_1
/*     */     //   441: iconst_0
/*     */     //   442: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   445: aload #7
/*     */     //   447: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   450: ldc 'cnt6'
/*     */     //   452: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   455: ldc2_w 5.0
/*     */     //   458: dcmpl
/*     */     //   459: iflt -> 510
/*     */     //   462: aload_0
/*     */     //   463: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   466: ifeq -> 507
/*     */     //   469: aload_0
/*     */     //   470: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   473: astore #30
/*     */     //   475: aload #30
/*     */     //   477: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   480: dload #10
/*     */     //   482: dload #12
/*     */     //   484: dload #14
/*     */     //   486: dconst_1
/*     */     //   487: dload #26
/*     */     //   489: dadd
/*     */     //   490: d2i
/*     */     //   491: ldc2_w 0.05
/*     */     //   494: ldc2_w 0.05
/*     */     //   497: ldc2_w 0.05
/*     */     //   500: ldc2_w 0.05
/*     */     //   503: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   506: pop
/*     */     //   507: goto -> 555
/*     */     //   510: aload_0
/*     */     //   511: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   514: ifeq -> 555
/*     */     //   517: aload_0
/*     */     //   518: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   521: astore #30
/*     */     //   523: aload #30
/*     */     //   525: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   528: dload #10
/*     */     //   530: dload #12
/*     */     //   532: dload #14
/*     */     //   534: dconst_1
/*     */     //   535: dload #26
/*     */     //   537: dmul
/*     */     //   538: d2i
/*     */     //   539: ldc2_w 0.05
/*     */     //   542: ldc2_w 0.05
/*     */     //   545: ldc2_w 0.05
/*     */     //   548: ldc2_w 0.05
/*     */     //   551: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   554: pop
/*     */     //   555: aload #7
/*     */     //   557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   560: ldc 'cnt1'
/*     */     //   562: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   565: ldc2_w 8.0
/*     */     //   568: dcmpl
/*     */     //   569: iflt -> 1026
/*     */     //   572: aload #7
/*     */     //   574: instanceof net/minecraft/world/entity/Mob
/*     */     //   577: ifeq -> 595
/*     */     //   580: aload #7
/*     */     //   582: checkcast net/minecraft/world/entity/Mob
/*     */     //   585: astore #30
/*     */     //   587: aload #30
/*     */     //   589: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   592: goto -> 596
/*     */     //   595: aconst_null
/*     */     //   596: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   599: ifeq -> 810
/*     */     //   602: aload #7
/*     */     //   604: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   607: ldc 'PRESS_Z'
/*     */     //   609: iconst_0
/*     */     //   610: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   613: aload #7
/*     */     //   615: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   618: ldc2_w 8.0
/*     */     //   621: dcmpl
/*     */     //   622: ifle -> 782
/*     */     //   625: aload #7
/*     */     //   627: instanceof net/minecraft/world/entity/Mob
/*     */     //   630: ifeq -> 648
/*     */     //   633: aload #7
/*     */     //   635: checkcast net/minecraft/world/entity/Mob
/*     */     //   638: astore #31
/*     */     //   640: aload #31
/*     */     //   642: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   645: goto -> 649
/*     */     //   648: aconst_null
/*     */     //   649: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   652: ldc 'skill'
/*     */     //   654: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   657: dconst_0
/*     */     //   658: dcmpl
/*     */     //   659: ifeq -> 771
/*     */     //   662: aload #7
/*     */     //   664: instanceof net/minecraft/world/entity/Mob
/*     */     //   667: ifeq -> 685
/*     */     //   670: aload #7
/*     */     //   672: checkcast net/minecraft/world/entity/Mob
/*     */     //   675: astore #32
/*     */     //   677: aload #32
/*     */     //   679: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   682: goto -> 686
/*     */     //   685: aconst_null
/*     */     //   686: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   689: ldc 'skill'
/*     */     //   691: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   694: dconst_0
/*     */     //   695: dcmpl
/*     */     //   696: ifeq -> 734
/*     */     //   699: aload #7
/*     */     //   701: instanceof net/minecraft/world/entity/Mob
/*     */     //   704: ifeq -> 722
/*     */     //   707: aload #7
/*     */     //   709: checkcast net/minecraft/world/entity/Mob
/*     */     //   712: astore #33
/*     */     //   714: aload #33
/*     */     //   716: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   719: goto -> 723
/*     */     //   722: aconst_null
/*     */     //   723: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   726: ldc 'attack'
/*     */     //   728: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   731: ifne -> 771
/*     */     //   734: aload #7
/*     */     //   736: instanceof net/minecraft/world/entity/Mob
/*     */     //   739: ifeq -> 757
/*     */     //   742: aload #7
/*     */     //   744: checkcast net/minecraft/world/entity/Mob
/*     */     //   747: astore #34
/*     */     //   749: aload #34
/*     */     //   751: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   754: goto -> 758
/*     */     //   757: aconst_null
/*     */     //   758: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   761: ldc 'Damage'
/*     */     //   763: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   766: dconst_0
/*     */     //   767: dcmpl
/*     */     //   768: ifne -> 782
/*     */     //   771: aload #7
/*     */     //   773: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   776: ldc 'PRESS_Z'
/*     */     //   778: iconst_1
/*     */     //   779: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   782: aload #7
/*     */     //   784: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   787: ldc 'cnt6'
/*     */     //   789: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   792: ldc2_w 5.0
/*     */     //   795: dcmpl
/*     */     //   796: iflt -> 810
/*     */     //   799: aload #7
/*     */     //   801: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   804: ldc 'PRESS_Z'
/*     */     //   806: iconst_0
/*     */     //   807: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   810: aload #7
/*     */     //   812: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   815: ldc 'PRESS_Z'
/*     */     //   817: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   820: ifeq -> 1026
/*     */     //   823: aload #7
/*     */     //   825: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   828: ldc 'cnt1'
/*     */     //   830: aload #7
/*     */     //   832: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   835: ldc 'cnt1'
/*     */     //   837: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   840: ldc2_w 8.0
/*     */     //   843: invokestatic min : (DD)D
/*     */     //   846: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   849: aload #7
/*     */     //   851: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   854: ldc 'cnt6'
/*     */     //   856: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   859: ldc2_w 5.0
/*     */     //   862: dcmpl
/*     */     //   863: ifle -> 920
/*     */     //   866: aload_0
/*     */     //   867: instanceof net/minecraft/world/level/Level
/*     */     //   870: ifeq -> 904
/*     */     //   873: aload_0
/*     */     //   874: checkcast net/minecraft/world/level/Level
/*     */     //   877: astore #30
/*     */     //   879: aload #30
/*     */     //   881: invokevirtual m_5776_ : ()Z
/*     */     //   884: ifne -> 904
/*     */     //   887: aload #30
/*     */     //   889: aconst_null
/*     */     //   890: dload #10
/*     */     //   892: dload #12
/*     */     //   894: dload #14
/*     */     //   896: fconst_0
/*     */     //   897: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   900: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   903: pop
/*     */     //   904: aload #7
/*     */     //   906: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   909: ldc 'cnt6'
/*     */     //   911: ldc2_w 5.0
/*     */     //   914: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   917: goto -> 1026
/*     */     //   920: aload #7
/*     */     //   922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   925: ldc 'cnt6'
/*     */     //   927: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   930: ldc2_w 5.0
/*     */     //   933: dcmpl
/*     */     //   934: ifne -> 953
/*     */     //   937: aload #7
/*     */     //   939: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   942: ldc 'cnt6'
/*     */     //   944: ldc2_w 5.0
/*     */     //   947: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   950: goto -> 1026
/*     */     //   953: aload #7
/*     */     //   955: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   958: ldc 'cnt6'
/*     */     //   960: aload #7
/*     */     //   962: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   965: ldc 'cnt6'
/*     */     //   967: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   970: ldc2_w 0.1
/*     */     //   973: dadd
/*     */     //   974: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   977: aload #7
/*     */     //   979: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   982: ldc 'cnt6'
/*     */     //   984: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   987: ldc2_w 5.0
/*     */     //   990: dcmpl
/*     */     //   991: ifne -> 1018
/*     */     //   994: aload #7
/*     */     //   996: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   999: ldc 'cnt6'
/*     */     //   1001: aload #7
/*     */     //   1003: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1006: ldc 'cnt6'
/*     */     //   1008: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1011: ldc2_w 0.01
/*     */     //   1014: dadd
/*     */     //   1015: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1018: aload #7
/*     */     //   1020: ldc2_w -2.0
/*     */     //   1023: invokestatic execute : (Lnet/minecraft/world/entity/Entity;D)V
/*     */     //   1026: aload #7
/*     */     //   1028: instanceof net/minecraft/world/entity/Mob
/*     */     //   1031: ifeq -> 1049
/*     */     //   1034: aload #7
/*     */     //   1036: checkcast net/minecraft/world/entity/Mob
/*     */     //   1039: astore #30
/*     */     //   1041: aload #30
/*     */     //   1043: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1046: goto -> 1050
/*     */     //   1049: aconst_null
/*     */     //   1050: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1053: ifeq -> 2363
/*     */     //   1056: aload #7
/*     */     //   1058: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1061: ldc 'cnt1'
/*     */     //   1063: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1066: ldc2_w 5.0
/*     */     //   1069: dcmpg
/*     */     //   1070: iflt -> 1107
/*     */     //   1073: aload #7
/*     */     //   1075: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1078: ldc 'cnt1'
/*     */     //   1080: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1083: ldc2_w 5.0
/*     */     //   1086: dcmpl
/*     */     //   1087: iflt -> 2363
/*     */     //   1090: aload #7
/*     */     //   1092: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1095: ldc 'cnt6'
/*     */     //   1097: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1100: ldc2_w 4.0
/*     */     //   1103: dcmpg
/*     */     //   1104: ifge -> 2363
/*     */     //   1107: aload #7
/*     */     //   1109: instanceof net/minecraft/world/entity/Mob
/*     */     //   1112: ifeq -> 1130
/*     */     //   1115: aload #7
/*     */     //   1117: checkcast net/minecraft/world/entity/Mob
/*     */     //   1120: astore #31
/*     */     //   1122: aload #31
/*     */     //   1124: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1127: goto -> 1131
/*     */     //   1130: aconst_null
/*     */     //   1131: invokevirtual m_20185_ : ()D
/*     */     //   1134: aload #7
/*     */     //   1136: instanceof net/minecraft/world/entity/Mob
/*     */     //   1139: ifeq -> 1157
/*     */     //   1142: aload #7
/*     */     //   1144: checkcast net/minecraft/world/entity/Mob
/*     */     //   1147: astore #32
/*     */     //   1149: aload #32
/*     */     //   1151: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1154: goto -> 1158
/*     */     //   1157: aconst_null
/*     */     //   1158: invokevirtual m_20186_ : ()D
/*     */     //   1161: aload #7
/*     */     //   1163: instanceof net/minecraft/world/entity/Mob
/*     */     //   1166: ifeq -> 1184
/*     */     //   1169: aload #7
/*     */     //   1171: checkcast net/minecraft/world/entity/Mob
/*     */     //   1174: astore #31
/*     */     //   1176: aload #31
/*     */     //   1178: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1181: goto -> 1185
/*     */     //   1184: aconst_null
/*     */     //   1185: invokevirtual m_20206_ : ()F
/*     */     //   1188: f2d
/*     */     //   1189: ldc2_w 0.5
/*     */     //   1192: dmul
/*     */     //   1193: dadd
/*     */     //   1194: aload #7
/*     */     //   1196: instanceof net/minecraft/world/entity/Mob
/*     */     //   1199: ifeq -> 1217
/*     */     //   1202: aload #7
/*     */     //   1204: checkcast net/minecraft/world/entity/Mob
/*     */     //   1207: astore #31
/*     */     //   1209: aload #31
/*     */     //   1211: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1214: goto -> 1218
/*     */     //   1217: aconst_null
/*     */     //   1218: invokevirtual m_20189_ : ()D
/*     */     //   1221: aload #7
/*     */     //   1223: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   1226: aload #7
/*     */     //   1228: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1231: ldc 'cnt5'
/*     */     //   1233: dconst_1
/*     */     //   1234: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1237: aload #7
/*     */     //   1239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1242: ldc 'yaw'
/*     */     //   1244: aload #7
/*     */     //   1246: invokevirtual m_146908_ : ()F
/*     */     //   1249: f2d
/*     */     //   1250: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1253: aload #7
/*     */     //   1255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1258: ldc 'pitch'
/*     */     //   1260: aload #7
/*     */     //   1262: invokevirtual m_146909_ : ()F
/*     */     //   1265: f2d
/*     */     //   1266: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1269: goto -> 2363
/*     */     //   1272: aload #7
/*     */     //   1274: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1277: ldc 'cnt1'
/*     */     //   1279: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1282: ldc2_w 10.0
/*     */     //   1285: ldc2_w 15.0
/*     */     //   1288: dload #26
/*     */     //   1290: dmul
/*     */     //   1291: dadd
/*     */     //   1292: dcmpg
/*     */     //   1293: ifge -> 2328
/*     */     //   1296: aload #7
/*     */     //   1298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1301: ldc 'cnt5'
/*     */     //   1303: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1306: dconst_0
/*     */     //   1307: dcmpl
/*     */     //   1308: ifne -> 1360
/*     */     //   1311: aload #7
/*     */     //   1313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1316: ldc 'cnt1'
/*     */     //   1318: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1321: ldc2_w 10.0
/*     */     //   1324: dcmpl
/*     */     //   1325: ifne -> 1360
/*     */     //   1328: aload #7
/*     */     //   1330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1333: ldc 'yaw'
/*     */     //   1335: aload #7
/*     */     //   1337: invokevirtual m_146908_ : ()F
/*     */     //   1340: f2d
/*     */     //   1341: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1344: aload #7
/*     */     //   1346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1349: ldc 'pitch'
/*     */     //   1351: aload #7
/*     */     //   1353: invokevirtual m_146909_ : ()F
/*     */     //   1356: f2d
/*     */     //   1357: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1360: aload #7
/*     */     //   1362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1365: ldc_w 'cnt3'
/*     */     //   1368: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1371: ldc2_w 5.0
/*     */     //   1374: dcmpg
/*     */     //   1375: ifge -> 1622
/*     */     //   1378: aload #7
/*     */     //   1380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1383: ldc_w 'cnt3'
/*     */     //   1386: aload #7
/*     */     //   1388: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1391: ldc_w 'cnt3'
/*     */     //   1394: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1397: dconst_1
/*     */     //   1398: dadd
/*     */     //   1399: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1402: aload #7
/*     */     //   1404: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1407: ldc 'cnt6'
/*     */     //   1409: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1412: dstore #24
/*     */     //   1414: aload_0
/*     */     //   1415: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1418: ifeq -> 1480
/*     */     //   1421: aload_0
/*     */     //   1422: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1425: astore #30
/*     */     //   1427: aload #30
/*     */     //   1429: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   1432: dload #10
/*     */     //   1434: dload #12
/*     */     //   1436: dload #14
/*     */     //   1438: dload #24
/*     */     //   1440: ldc2_w 5.0
/*     */     //   1443: dmul
/*     */     //   1444: d2i
/*     */     //   1445: ldc2_w 0.1
/*     */     //   1448: dload #24
/*     */     //   1450: ldc2_w 0.2
/*     */     //   1453: dmul
/*     */     //   1454: dadd
/*     */     //   1455: ldc2_w 0.1
/*     */     //   1458: dload #24
/*     */     //   1460: ldc2_w 0.2
/*     */     //   1463: dmul
/*     */     //   1464: dadd
/*     */     //   1465: ldc2_w 0.1
/*     */     //   1468: dload #24
/*     */     //   1470: ldc2_w 0.2
/*     */     //   1473: dmul
/*     */     //   1474: dadd
/*     */     //   1475: dconst_1
/*     */     //   1476: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   1479: pop
/*     */     //   1480: ldc2_w 0.8
/*     */     //   1483: dstore #18
/*     */     //   1485: iconst_0
/*     */     //   1486: istore #30
/*     */     //   1488: iload #30
/*     */     //   1490: dload #24
/*     */     //   1492: dconst_1
/*     */     //   1493: dadd
/*     */     //   1494: invokestatic round : (D)J
/*     */     //   1497: l2i
/*     */     //   1498: if_icmpge -> 1622
/*     */     //   1501: aload_0
/*     */     //   1502: instanceof net/minecraft/world/level/Level
/*     */     //   1505: ifeq -> 1608
/*     */     //   1508: aload_0
/*     */     //   1509: checkcast net/minecraft/world/level/Level
/*     */     //   1512: astore #31
/*     */     //   1514: aload #31
/*     */     //   1516: invokevirtual m_5776_ : ()Z
/*     */     //   1519: ifne -> 1568
/*     */     //   1522: aload #31
/*     */     //   1524: aconst_null
/*     */     //   1525: dload_1
/*     */     //   1526: dload_3
/*     */     //   1527: dload #5
/*     */     //   1529: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   1532: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1535: new net/minecraft/resources/ResourceLocation
/*     */     //   1538: dup
/*     */     //   1539: ldc_w 'entity.generic.explode'
/*     */     //   1542: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1545: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1550: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1553: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1556: ldc_w 1.2
/*     */     //   1559: dload #18
/*     */     //   1561: d2f
/*     */     //   1562: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   1565: goto -> 1608
/*     */     //   1568: aload #31
/*     */     //   1570: dload_1
/*     */     //   1571: dload_3
/*     */     //   1572: dload #5
/*     */     //   1574: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1577: new net/minecraft/resources/ResourceLocation
/*     */     //   1580: dup
/*     */     //   1581: ldc_w 'entity.generic.explode'
/*     */     //   1584: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1587: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1592: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1595: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1598: ldc_w 1.2
/*     */     //   1601: dload #18
/*     */     //   1603: d2f
/*     */     //   1604: iconst_0
/*     */     //   1605: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   1608: dload #18
/*     */     //   1610: ldc2_w 0.1
/*     */     //   1613: dsub
/*     */     //   1614: dstore #18
/*     */     //   1616: iinc #30, 1
/*     */     //   1619: goto -> 1488
/*     */     //   1622: aload #7
/*     */     //   1624: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1627: ldc 'Damage'
/*     */     //   1629: ldc2_w 1.75
/*     */     //   1632: dload #26
/*     */     //   1634: dmul
/*     */     //   1635: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1638: aload #7
/*     */     //   1640: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1643: aload #7
/*     */     //   1645: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1648: ldc 'Damage'
/*     */     //   1650: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1653: dstore #24
/*     */     //   1655: aload #7
/*     */     //   1657: invokevirtual m_146908_ : ()F
/*     */     //   1660: f2d
/*     */     //   1661: dstore #16
/*     */     //   1663: aload #7
/*     */     //   1665: invokevirtual m_146909_ : ()F
/*     */     //   1668: f2d
/*     */     //   1669: dstore #18
/*     */     //   1671: iconst_0
/*     */     //   1672: istore #30
/*     */     //   1674: iload #30
/*     */     //   1676: i2l
/*     */     //   1677: ldc2_w 4.0
/*     */     //   1680: dload #26
/*     */     //   1682: dmul
/*     */     //   1683: invokestatic round : (D)J
/*     */     //   1686: lcmp
/*     */     //   1687: ifge -> 1975
/*     */     //   1690: aload #7
/*     */     //   1692: astore #31
/*     */     //   1694: aload #31
/*     */     //   1696: aload #7
/*     */     //   1698: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1701: ldc 'yaw'
/*     */     //   1703: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1706: invokestatic random : ()D
/*     */     //   1709: ldc2_w 0.5
/*     */     //   1712: dsub
/*     */     //   1713: ldc2_w 4.0
/*     */     //   1716: aload #7
/*     */     //   1718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1721: ldc 'cnt6'
/*     */     //   1723: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1726: dconst_1
/*     */     //   1727: dmul
/*     */     //   1728: dadd
/*     */     //   1729: dmul
/*     */     //   1730: dadd
/*     */     //   1731: d2f
/*     */     //   1732: invokevirtual m_146922_ : (F)V
/*     */     //   1735: aload #31
/*     */     //   1737: aload #7
/*     */     //   1739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1742: ldc 'pitch'
/*     */     //   1744: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1747: invokestatic random : ()D
/*     */     //   1750: ldc2_w 0.5
/*     */     //   1753: dsub
/*     */     //   1754: ldc2_w 4.0
/*     */     //   1757: aload #7
/*     */     //   1759: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1762: ldc 'cnt6'
/*     */     //   1764: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1767: dconst_1
/*     */     //   1768: dmul
/*     */     //   1769: dadd
/*     */     //   1770: dmul
/*     */     //   1771: dadd
/*     */     //   1772: d2f
/*     */     //   1773: invokevirtual m_146926_ : (F)V
/*     */     //   1776: aload #31
/*     */     //   1778: aload #31
/*     */     //   1780: invokevirtual m_146908_ : ()F
/*     */     //   1783: invokevirtual m_5618_ : (F)V
/*     */     //   1786: aload #31
/*     */     //   1788: aload #31
/*     */     //   1790: invokevirtual m_146908_ : ()F
/*     */     //   1793: invokevirtual m_5616_ : (F)V
/*     */     //   1796: aload #31
/*     */     //   1798: aload #31
/*     */     //   1800: invokevirtual m_146908_ : ()F
/*     */     //   1803: putfield f_19859_ : F
/*     */     //   1806: aload #31
/*     */     //   1808: aload #31
/*     */     //   1810: invokevirtual m_146909_ : ()F
/*     */     //   1813: putfield f_19860_ : F
/*     */     //   1816: aload #31
/*     */     //   1818: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1821: ifeq -> 1851
/*     */     //   1824: aload #31
/*     */     //   1826: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1829: astore #32
/*     */     //   1831: aload #32
/*     */     //   1833: aload #32
/*     */     //   1835: invokevirtual m_146908_ : ()F
/*     */     //   1838: putfield f_20884_ : F
/*     */     //   1841: aload #32
/*     */     //   1843: aload #32
/*     */     //   1845: invokevirtual m_146908_ : ()F
/*     */     //   1848: putfield f_20886_ : F
/*     */     //   1851: aload #7
/*     */     //   1853: astore #31
/*     */     //   1855: aload #31
/*     */     //   1857: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1860: astore #32
/*     */     //   1862: aload #32
/*     */     //   1864: invokevirtual m_5776_ : ()Z
/*     */     //   1867: ifne -> 1969
/*     */     //   1870: new net/mcreator/jujutsucraft/procedures/GraniteBlastProcedure$1
/*     */     //   1873: dup
/*     */     //   1874: invokespecial <init> : ()V
/*     */     //   1877: aload #32
/*     */     //   1879: aload #7
/*     */     //   1881: dload #24
/*     */     //   1883: d2f
/*     */     //   1884: iconst_0
/*     */     //   1885: bipush #100
/*     */     //   1887: invokevirtual getArrow : (Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;FIB)Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1890: astore #33
/*     */     //   1892: aload #33
/*     */     //   1894: aload #31
/*     */     //   1896: invokevirtual m_20185_ : ()D
/*     */     //   1899: aload #31
/*     */     //   1901: invokevirtual m_20188_ : ()D
/*     */     //   1904: ldc2_w 0.1
/*     */     //   1907: dsub
/*     */     //   1908: aload #31
/*     */     //   1910: invokevirtual m_20189_ : ()D
/*     */     //   1913: invokevirtual m_6034_ : (DDD)V
/*     */     //   1916: aload #33
/*     */     //   1918: aload #31
/*     */     //   1920: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1923: getfield f_82479_ : D
/*     */     //   1926: aload #31
/*     */     //   1928: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1931: getfield f_82480_ : D
/*     */     //   1934: aload #31
/*     */     //   1936: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1939: getfield f_82481_ : D
/*     */     //   1942: ldc2_w 3.0
/*     */     //   1945: dload #26
/*     */     //   1947: dmul
/*     */     //   1948: invokestatic random : ()D
/*     */     //   1951: ldc2_w 0.2
/*     */     //   1954: dmul
/*     */     //   1955: dadd
/*     */     //   1956: d2f
/*     */     //   1957: fconst_0
/*     */     //   1958: invokevirtual m_6686_ : (DDDFF)V
/*     */     //   1961: aload #32
/*     */     //   1963: aload #33
/*     */     //   1965: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1968: pop
/*     */     //   1969: iinc #30, 1
/*     */     //   1972: goto -> 1674
/*     */     //   1975: aload #7
/*     */     //   1977: astore #30
/*     */     //   1979: aload #30
/*     */     //   1981: dload #16
/*     */     //   1983: d2f
/*     */     //   1984: invokevirtual m_146922_ : (F)V
/*     */     //   1987: aload #30
/*     */     //   1989: dload #18
/*     */     //   1991: d2f
/*     */     //   1992: invokevirtual m_146926_ : (F)V
/*     */     //   1995: aload #30
/*     */     //   1997: aload #30
/*     */     //   1999: invokevirtual m_146908_ : ()F
/*     */     //   2002: invokevirtual m_5618_ : (F)V
/*     */     //   2005: aload #30
/*     */     //   2007: aload #30
/*     */     //   2009: invokevirtual m_146908_ : ()F
/*     */     //   2012: invokevirtual m_5616_ : (F)V
/*     */     //   2015: aload #30
/*     */     //   2017: aload #30
/*     */     //   2019: invokevirtual m_146908_ : ()F
/*     */     //   2022: putfield f_19859_ : F
/*     */     //   2025: aload #30
/*     */     //   2027: aload #30
/*     */     //   2029: invokevirtual m_146909_ : ()F
/*     */     //   2032: putfield f_19860_ : F
/*     */     //   2035: aload #30
/*     */     //   2037: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2040: ifeq -> 2070
/*     */     //   2043: aload #30
/*     */     //   2045: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2048: astore #31
/*     */     //   2050: aload #31
/*     */     //   2052: aload #31
/*     */     //   2054: invokevirtual m_146908_ : ()F
/*     */     //   2057: putfield f_20884_ : F
/*     */     //   2060: aload #31
/*     */     //   2062: aload #31
/*     */     //   2064: invokevirtual m_146908_ : ()F
/*     */     //   2067: putfield f_20886_ : F
/*     */     //   2070: aload #7
/*     */     //   2072: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2075: ldc 'Damage'
/*     */     //   2077: ldc2_w 18.0
/*     */     //   2080: dconst_1
/*     */     //   2081: aload #7
/*     */     //   2083: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2086: ldc 'cnt6'
/*     */     //   2088: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2091: ldc2_w 0.1
/*     */     //   2094: dmul
/*     */     //   2095: dadd
/*     */     //   2096: dmul
/*     */     //   2097: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2100: aload #7
/*     */     //   2102: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2105: ldc_w 'Range'
/*     */     //   2108: ldc2_w 4.0
/*     */     //   2111: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2114: aload #7
/*     */     //   2116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2119: ldc_w 'knockback'
/*     */     //   2122: ldc2_w 2.0
/*     */     //   2125: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2128: aload_0
/*     */     //   2129: dload #10
/*     */     //   2131: dload #12
/*     */     //   2133: dload #14
/*     */     //   2135: aload #7
/*     */     //   2137: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   2140: iconst_0
/*     */     //   2141: istore #30
/*     */     //   2143: iload #30
/*     */     //   2145: ldc2_w 18.0
/*     */     //   2148: dload #28
/*     */     //   2150: dmul
/*     */     //   2151: d2i
/*     */     //   2152: if_icmpge -> 2281
/*     */     //   2155: aload_0
/*     */     //   2156: dconst_1
/*     */     //   2157: ldc2_w 90.0
/*     */     //   2160: dconst_0
/*     */     //   2161: ldc2_w 2.0
/*     */     //   2164: ldc2_w 8.0
/*     */     //   2167: aload #7
/*     */     //   2169: invokevirtual m_20185_ : ()D
/*     */     //   2172: aload #7
/*     */     //   2174: invokevirtual m_20185_ : ()D
/*     */     //   2177: aload #7
/*     */     //   2179: invokevirtual m_20186_ : ()D
/*     */     //   2182: aload #7
/*     */     //   2184: invokevirtual m_20186_ : ()D
/*     */     //   2187: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   2190: dconst_0
/*     */     //   2191: ldc2_w 0.25
/*     */     //   2194: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   2197: dadd
/*     */     //   2198: dconst_0
/*     */     //   2199: aload #7
/*     */     //   2201: invokevirtual m_20189_ : ()D
/*     */     //   2204: aload #7
/*     */     //   2206: invokevirtual m_20189_ : ()D
/*     */     //   2209: ldc_w 'minecraft:crit'
/*     */     //   2212: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
/*     */     //   2215: aload_0
/*     */     //   2216: dconst_1
/*     */     //   2217: ldc2_w 90.0
/*     */     //   2220: dconst_0
/*     */     //   2221: ldc2_w 2.0
/*     */     //   2224: ldc2_w 4.0
/*     */     //   2227: aload #7
/*     */     //   2229: invokevirtual m_20185_ : ()D
/*     */     //   2232: aload #7
/*     */     //   2234: invokevirtual m_20185_ : ()D
/*     */     //   2237: aload #7
/*     */     //   2239: invokevirtual m_20186_ : ()D
/*     */     //   2242: aload #7
/*     */     //   2244: invokevirtual m_20186_ : ()D
/*     */     //   2247: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   2250: dconst_0
/*     */     //   2251: ldc2_w 0.25
/*     */     //   2254: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   2257: dadd
/*     */     //   2258: dconst_0
/*     */     //   2259: aload #7
/*     */     //   2261: invokevirtual m_20189_ : ()D
/*     */     //   2264: aload #7
/*     */     //   2266: invokevirtual m_20189_ : ()D
/*     */     //   2269: ldc_w 'minecraft:cloud'
/*     */     //   2272: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
/*     */     //   2275: iinc #30, 1
/*     */     //   2278: goto -> 2143
/*     */     //   2281: aload_0
/*     */     //   2282: ldc2_w 36.0
/*     */     //   2285: dload #28
/*     */     //   2287: dmul
/*     */     //   2288: aload #7
/*     */     //   2290: invokevirtual m_146909_ : ()F
/*     */     //   2293: f2d
/*     */     //   2294: dconst_0
/*     */     //   2295: ldc2_w 2.0
/*     */     //   2298: ldc2_w 8.0
/*     */     //   2301: dload #10
/*     */     //   2303: dload #10
/*     */     //   2305: dload #12
/*     */     //   2307: dload #12
/*     */     //   2309: aload #7
/*     */     //   2311: invokevirtual m_146908_ : ()F
/*     */     //   2314: f2d
/*     */     //   2315: dload #14
/*     */     //   2317: dload #14
/*     */     //   2319: ldc_w 'minecraft:crit'
/*     */     //   2322: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
/*     */     //   2325: goto -> 2363
/*     */     //   2328: aload #7
/*     */     //   2330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2333: ldc 'cnt1'
/*     */     //   2335: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2338: ldc2_w 20.0
/*     */     //   2341: ldc2_w 15.0
/*     */     //   2344: dload #26
/*     */     //   2346: dmul
/*     */     //   2347: dadd
/*     */     //   2348: dcmpl
/*     */     //   2349: ifle -> 2363
/*     */     //   2352: aload #7
/*     */     //   2354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2357: ldc 'skill'
/*     */     //   2359: dconst_0
/*     */     //   2360: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2363: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #28	-> 0
/*     */     //   #29	-> 5
/*     */     //   #30	-> 6
/*     */     //   #31	-> 9
/*     */     //   #32	-> 12
/*     */     //   #33	-> 15
/*     */     //   #34	-> 18
/*     */     //   #35	-> 21
/*     */     //   #36	-> 24
/*     */     //   #37	-> 27
/*     */     //   #38	-> 30
/*     */     //   #39	-> 33
/*     */     //   #40	-> 36
/*     */     //   #41	-> 39
/*     */     //   #42	-> 42
/*     */     //   #43	-> 64
/*     */     //   #44	-> 90
/*     */     //   #45	-> 111
/*     */     //   #46	-> 118
/*     */     //   #47	-> 132
/*     */     //   #48	-> 143
/*     */     //   #49	-> 171
/*     */     //   #50	-> 208
/*     */     //   #51	-> 236
/*     */     //   #52	-> 254
/*     */     //   #53	-> 271
/*     */     //   #54	-> 297
/*     */     //   #55	-> 333
/*     */     //   #56	-> 348
/*     */     //   #57	-> 361
/*     */     //   #58	-> 369
/*     */     //   #60	-> 410
/*     */     //   #64	-> 445
/*     */     //   #65	-> 462
/*     */     //   #66	-> 475
/*     */     //   #68	-> 510
/*     */     //   #69	-> 523
/*     */     //   #71	-> 555
/*     */     //   #72	-> 572
/*     */     //   #73	-> 602
/*     */     //   #74	-> 613
/*     */     //   #75	-> 625
/*     */     //   #76	-> 662
/*     */     //   #77	-> 699
/*     */     //   #78	-> 734
/*     */     //   #79	-> 771
/*     */     //   #82	-> 782
/*     */     //   #83	-> 799
/*     */     //   #86	-> 810
/*     */     //   #87	-> 823
/*     */     //   #88	-> 849
/*     */     //   #89	-> 866
/*     */     //   #90	-> 887
/*     */     //   #91	-> 904
/*     */     //   #92	-> 920
/*     */     //   #93	-> 937
/*     */     //   #95	-> 953
/*     */     //   #96	-> 977
/*     */     //   #97	-> 994
/*     */     //   #99	-> 1018
/*     */     //   #103	-> 1026
/*     */     //   #104	-> 1056
/*     */     //   #105	-> 1107
/*     */     //   #106	-> 1134
/*     */     //   #107	-> 1194
/*     */     //   #105	-> 1223
/*     */     //   #108	-> 1226
/*     */     //   #109	-> 1237
/*     */     //   #110	-> 1253
/*     */     //   #113	-> 1272
/*     */     //   #114	-> 1296
/*     */     //   #115	-> 1328
/*     */     //   #116	-> 1344
/*     */     //   #118	-> 1360
/*     */     //   #119	-> 1378
/*     */     //   #120	-> 1402
/*     */     //   #121	-> 1414
/*     */     //   #122	-> 1427
/*     */     //   #123	-> 1480
/*     */     //   #124	-> 1485
/*     */     //   #125	-> 1501
/*     */     //   #126	-> 1514
/*     */     //   #127	-> 1522
/*     */     //   #129	-> 1568
/*     */     //   #132	-> 1608
/*     */     //   #124	-> 1616
/*     */     //   #135	-> 1622
/*     */     //   #136	-> 1638
/*     */     //   #137	-> 1643
/*     */     //   #138	-> 1655
/*     */     //   #139	-> 1663
/*     */     //   #140	-> 1671
/*     */     //   #142	-> 1690
/*     */     //   #143	-> 1694
/*     */     //   #144	-> 1735
/*     */     //   #145	-> 1776
/*     */     //   #146	-> 1786
/*     */     //   #147	-> 1796
/*     */     //   #148	-> 1806
/*     */     //   #149	-> 1816
/*     */     //   #150	-> 1831
/*     */     //   #151	-> 1841
/*     */     //   #155	-> 1851
/*     */     //   #156	-> 1855
/*     */     //   #157	-> 1862
/*     */     //   #158	-> 1870
/*     */     //   #168	-> 1887
/*     */     //   #169	-> 1892
/*     */     //   #170	-> 1916
/*     */     //   #171	-> 1961
/*     */     //   #140	-> 1969
/*     */     //   #176	-> 1975
/*     */     //   #177	-> 1979
/*     */     //   #178	-> 1987
/*     */     //   #179	-> 1995
/*     */     //   #180	-> 2005
/*     */     //   #181	-> 2015
/*     */     //   #182	-> 2025
/*     */     //   #183	-> 2035
/*     */     //   #184	-> 2050
/*     */     //   #185	-> 2060
/*     */     //   #188	-> 2070
/*     */     //   #189	-> 2100
/*     */     //   #190	-> 2114
/*     */     //   #191	-> 2128
/*     */     //   #192	-> 2140
/*     */     //   #193	-> 2155
/*     */     //   #194	-> 2215
/*     */     //   #192	-> 2275
/*     */     //   #196	-> 2281
/*     */     //   #197	-> 2328
/*     */     //   #198	-> 2352
/*     */     //   #200	-> 2363
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   79	32	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   286	47	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   361	84	30	_level	Lnet/minecraft/world/level/Level;
/*     */     //   475	32	30	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   523	32	30	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   587	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   640	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   677	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   714	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   749	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   879	25	30	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1041	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1122	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1149	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1176	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1209	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1427	53	30	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1514	94	31	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1488	134	30	index0	I
/*     */     //   1831	20	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1694	157	31	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   1892	77	33	_entityToSpawn	Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1855	114	31	_shootFrom	Lnet/minecraft/world/entity/Entity;
/*     */     //   1862	107	32	projectileLevel	Lnet/minecraft/world/level/Level;
/*     */     //   1674	301	30	index1	I
/*     */     //   2050	20	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1979	91	30	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   2143	138	30	index2	I
/*     */     //   0	2364	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	2364	1	x	D
/*     */     //   0	2364	3	y	D
/*     */     //   0	2364	5	z	D
/*     */     //   0	2364	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   9	2355	8	logic_a	Z
/*     */     //   12	2352	9	pitch	Z
/*     */     //   15	2349	10	x_pos	D
/*     */     //   18	2346	12	y_pos	D
/*     */     //   21	2343	14	z_pos	D
/*     */     //   24	2340	16	yaw	D
/*     */     //   27	2337	18	picth	D
/*     */     //   30	2334	20	yaw2	D
/*     */     //   33	2331	22	pitch2	D
/*     */     //   36	2328	24	damage	D
/*     */     //   39	2325	26	CNT6	D
/*     */     //   42	2322	28	range	D
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GraniteBlastProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */