/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.BulletCursePowerProjectileEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class SkillEnergyWave2Procedure {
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
/*     */     //   39: dconst_0
/*     */     //   40: dstore #29
/*     */     //   42: dconst_0
/*     */     //   43: dstore #31
/*     */     //   45: dconst_0
/*     */     //   46: dstore #33
/*     */     //   48: dconst_0
/*     */     //   49: dstore #35
/*     */     //   51: aload #7
/*     */     //   53: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   56: ldc 'skill'
/*     */     //   58: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   61: ldc2_w 100.0
/*     */     //   64: dcmpl
/*     */     //   65: ifle -> 72
/*     */     //   68: iconst_1
/*     */     //   69: goto -> 73
/*     */     //   72: iconst_0
/*     */     //   73: istore #8
/*     */     //   75: aload #7
/*     */     //   77: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   80: ldc 'cnt1'
/*     */     //   82: aload #7
/*     */     //   84: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   87: ldc 'cnt1'
/*     */     //   89: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   92: dconst_1
/*     */     //   93: dadd
/*     */     //   94: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   97: aload #7
/*     */     //   99: instanceof net/minecraft/world/entity/Mob
/*     */     //   102: ifeq -> 120
/*     */     //   105: aload #7
/*     */     //   107: checkcast net/minecraft/world/entity/Mob
/*     */     //   110: astore #37
/*     */     //   112: aload #37
/*     */     //   114: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   117: goto -> 121
/*     */     //   120: aconst_null
/*     */     //   121: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   124: ifeq -> 305
/*     */     //   127: aload #7
/*     */     //   129: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   132: ifeq -> 174
/*     */     //   135: aload #7
/*     */     //   137: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   140: astore #38
/*     */     //   142: aload #38
/*     */     //   144: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   147: invokevirtual m_5776_ : ()Z
/*     */     //   150: ifne -> 174
/*     */     //   153: aload #38
/*     */     //   155: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   158: dup
/*     */     //   159: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   162: iconst_5
/*     */     //   163: bipush #9
/*     */     //   165: iconst_0
/*     */     //   166: iconst_0
/*     */     //   167: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   170: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   173: pop
/*     */     //   174: aload #7
/*     */     //   176: instanceof net/minecraft/world/entity/Mob
/*     */     //   179: ifeq -> 197
/*     */     //   182: aload #7
/*     */     //   184: checkcast net/minecraft/world/entity/Mob
/*     */     //   187: astore #38
/*     */     //   189: aload #38
/*     */     //   191: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   194: goto -> 198
/*     */     //   197: aconst_null
/*     */     //   198: invokevirtual m_20185_ : ()D
/*     */     //   201: dstore #9
/*     */     //   203: aload #7
/*     */     //   205: instanceof net/minecraft/world/entity/Mob
/*     */     //   208: ifeq -> 226
/*     */     //   211: aload #7
/*     */     //   213: checkcast net/minecraft/world/entity/Mob
/*     */     //   216: astore #39
/*     */     //   218: aload #39
/*     */     //   220: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   223: goto -> 227
/*     */     //   226: aconst_null
/*     */     //   227: invokevirtual m_20186_ : ()D
/*     */     //   230: aload #7
/*     */     //   232: instanceof net/minecraft/world/entity/Mob
/*     */     //   235: ifeq -> 253
/*     */     //   238: aload #7
/*     */     //   240: checkcast net/minecraft/world/entity/Mob
/*     */     //   243: astore #38
/*     */     //   245: aload #38
/*     */     //   247: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   250: goto -> 254
/*     */     //   253: aconst_null
/*     */     //   254: invokevirtual m_20206_ : ()F
/*     */     //   257: f2d
/*     */     //   258: ldc2_w 0.5
/*     */     //   261: dmul
/*     */     //   262: dadd
/*     */     //   263: dstore #11
/*     */     //   265: aload #7
/*     */     //   267: instanceof net/minecraft/world/entity/Mob
/*     */     //   270: ifeq -> 288
/*     */     //   273: aload #7
/*     */     //   275: checkcast net/minecraft/world/entity/Mob
/*     */     //   278: astore #38
/*     */     //   280: aload #38
/*     */     //   282: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   285: goto -> 289
/*     */     //   288: aconst_null
/*     */     //   289: invokevirtual m_20189_ : ()D
/*     */     //   292: dstore #13
/*     */     //   294: dload #9
/*     */     //   296: dload #11
/*     */     //   298: dload #13
/*     */     //   300: aload #7
/*     */     //   302: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   305: aload #7
/*     */     //   307: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   310: ifeq -> 351
/*     */     //   313: aload #7
/*     */     //   315: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   318: astore #37
/*     */     //   320: aload #37
/*     */     //   322: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   325: invokevirtual m_5776_ : ()Z
/*     */     //   328: ifne -> 351
/*     */     //   331: aload #37
/*     */     //   333: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   336: dup
/*     */     //   337: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   340: iconst_5
/*     */     //   341: iconst_5
/*     */     //   342: iconst_0
/*     */     //   343: iconst_0
/*     */     //   344: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   347: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   350: pop
/*     */     //   351: aload #7
/*     */     //   353: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   356: ifeq -> 413
/*     */     //   359: aload #7
/*     */     //   361: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   364: astore #37
/*     */     //   366: aload #37
/*     */     //   368: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   371: invokevirtual m_5776_ : ()Z
/*     */     //   374: ifne -> 413
/*     */     //   377: aload #37
/*     */     //   379: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   382: dup
/*     */     //   383: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   386: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   389: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   392: aload #7
/*     */     //   394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   397: ldc 'COOLDOWN_TICKS'
/*     */     //   399: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   402: d2i
/*     */     //   403: iconst_0
/*     */     //   404: iconst_0
/*     */     //   405: iconst_0
/*     */     //   406: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   409: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   412: pop
/*     */     //   413: aload #7
/*     */     //   415: invokevirtual m_146908_ : ()F
/*     */     //   418: ldc 90.0
/*     */     //   420: fadd
/*     */     //   421: f2d
/*     */     //   422: invokestatic toRadians : (D)D
/*     */     //   425: dstore #15
/*     */     //   427: aload #7
/*     */     //   429: invokevirtual m_146909_ : ()F
/*     */     //   432: f2d
/*     */     //   433: invokestatic toRadians : (D)D
/*     */     //   436: dstore #17
/*     */     //   438: aload #7
/*     */     //   440: invokevirtual m_20185_ : ()D
/*     */     //   443: dload #15
/*     */     //   445: invokestatic cos : (D)D
/*     */     //   448: dload #17
/*     */     //   450: invokestatic cos : (D)D
/*     */     //   453: dmul
/*     */     //   454: fconst_1
/*     */     //   455: aload #7
/*     */     //   457: invokevirtual m_20205_ : ()F
/*     */     //   460: fadd
/*     */     //   461: f2d
/*     */     //   462: dmul
/*     */     //   463: dadd
/*     */     //   464: dstore #9
/*     */     //   466: aload #7
/*     */     //   468: invokevirtual m_20186_ : ()D
/*     */     //   471: aload #7
/*     */     //   473: invokevirtual m_20206_ : ()F
/*     */     //   476: f2d
/*     */     //   477: ldc2_w 0.6
/*     */     //   480: dmul
/*     */     //   481: dadd
/*     */     //   482: dload #17
/*     */     //   484: invokestatic sin : (D)D
/*     */     //   487: ldc2_w -1.0
/*     */     //   490: dmul
/*     */     //   491: fconst_1
/*     */     //   492: aload #7
/*     */     //   494: invokevirtual m_20205_ : ()F
/*     */     //   497: fadd
/*     */     //   498: f2d
/*     */     //   499: dmul
/*     */     //   500: dadd
/*     */     //   501: dstore #11
/*     */     //   503: aload #7
/*     */     //   505: invokevirtual m_20189_ : ()D
/*     */     //   508: dload #15
/*     */     //   510: invokestatic sin : (D)D
/*     */     //   513: dload #17
/*     */     //   515: invokestatic cos : (D)D
/*     */     //   518: dmul
/*     */     //   519: fconst_1
/*     */     //   520: aload #7
/*     */     //   522: invokevirtual m_20205_ : ()F
/*     */     //   525: fadd
/*     */     //   526: f2d
/*     */     //   527: dmul
/*     */     //   528: dadd
/*     */     //   529: dstore #13
/*     */     //   531: dconst_1
/*     */     //   532: aload #7
/*     */     //   534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   537: ldc 'cnt6'
/*     */     //   539: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   542: ldc2_w 0.1
/*     */     //   545: dmul
/*     */     //   546: dadd
/*     */     //   547: dstore #33
/*     */     //   549: aload #7
/*     */     //   551: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   554: ldc 'cnt1'
/*     */     //   556: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   559: ldc2_w 15.0
/*     */     //   562: dcmpg
/*     */     //   563: ifge -> 1978
/*     */     //   566: aload #7
/*     */     //   568: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   571: ifeq -> 621
/*     */     //   574: aload #7
/*     */     //   576: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   579: astore #37
/*     */     //   581: aload #37
/*     */     //   583: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   586: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   589: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   592: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   595: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   598: ifeq -> 621
/*     */     //   601: aload #37
/*     */     //   603: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   606: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   609: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   612: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   615: ldc2_w -4.0
/*     */     //   618: invokevirtual m_22100_ : (D)V
/*     */     //   621: aload #7
/*     */     //   623: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   626: ifeq -> 674
/*     */     //   629: aload #7
/*     */     //   631: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   634: astore #37
/*     */     //   636: aload #37
/*     */     //   638: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   641: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   644: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   647: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   650: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   653: ifeq -> 674
/*     */     //   656: aload #37
/*     */     //   658: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   661: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   664: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   667: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   670: dconst_0
/*     */     //   671: invokevirtual m_22100_ : (D)V
/*     */     //   674: aload_0
/*     */     //   675: aload #7
/*     */     //   677: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   680: iload #8
/*     */     //   682: ifeq -> 730
/*     */     //   685: aload_0
/*     */     //   686: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   689: ifeq -> 727
/*     */     //   692: aload_0
/*     */     //   693: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   696: astore #37
/*     */     //   698: aload #37
/*     */     //   700: getstatic net/minecraft/core/particles/ParticleTypes.f_123745_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   703: dload #9
/*     */     //   705: dload #11
/*     */     //   707: dload #13
/*     */     //   709: bipush #10
/*     */     //   711: ldc2_w 0.1
/*     */     //   714: ldc2_w 0.1
/*     */     //   717: ldc2_w 0.1
/*     */     //   720: ldc2_w 0.05
/*     */     //   723: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   726: pop
/*     */     //   727: goto -> 778
/*     */     //   730: aload_0
/*     */     //   731: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   734: ifeq -> 778
/*     */     //   737: aload_0
/*     */     //   738: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   741: astore #37
/*     */     //   743: aload #37
/*     */     //   745: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_ORANGE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   748: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   751: checkcast net/minecraft/core/particles/SimpleParticleType
/*     */     //   754: dload #9
/*     */     //   756: dload #11
/*     */     //   758: dload #13
/*     */     //   760: bipush #10
/*     */     //   762: ldc2_w 0.1
/*     */     //   765: ldc2_w 0.1
/*     */     //   768: ldc2_w 0.1
/*     */     //   771: ldc2_w 0.05
/*     */     //   774: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   777: pop
/*     */     //   778: aload #7
/*     */     //   780: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   783: ldc 'cnt1'
/*     */     //   785: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   788: ldc2_w 13.0
/*     */     //   791: dcmpl
/*     */     //   792: iflt -> 1301
/*     */     //   795: aload #7
/*     */     //   797: instanceof net/minecraft/world/entity/Mob
/*     */     //   800: ifeq -> 818
/*     */     //   803: aload #7
/*     */     //   805: checkcast net/minecraft/world/entity/Mob
/*     */     //   808: astore #37
/*     */     //   810: aload #37
/*     */     //   812: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   815: goto -> 819
/*     */     //   818: aconst_null
/*     */     //   819: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   822: ifeq -> 1033
/*     */     //   825: aload #7
/*     */     //   827: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   830: ldc 'PRESS_Z'
/*     */     //   832: iconst_0
/*     */     //   833: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   836: aload #7
/*     */     //   838: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   841: ldc2_w 8.0
/*     */     //   844: dcmpl
/*     */     //   845: ifle -> 1005
/*     */     //   848: aload #7
/*     */     //   850: instanceof net/minecraft/world/entity/Mob
/*     */     //   853: ifeq -> 871
/*     */     //   856: aload #7
/*     */     //   858: checkcast net/minecraft/world/entity/Mob
/*     */     //   861: astore #38
/*     */     //   863: aload #38
/*     */     //   865: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   868: goto -> 872
/*     */     //   871: aconst_null
/*     */     //   872: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   875: ldc 'skill'
/*     */     //   877: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   880: dconst_0
/*     */     //   881: dcmpl
/*     */     //   882: ifeq -> 994
/*     */     //   885: aload #7
/*     */     //   887: instanceof net/minecraft/world/entity/Mob
/*     */     //   890: ifeq -> 908
/*     */     //   893: aload #7
/*     */     //   895: checkcast net/minecraft/world/entity/Mob
/*     */     //   898: astore #39
/*     */     //   900: aload #39
/*     */     //   902: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   905: goto -> 909
/*     */     //   908: aconst_null
/*     */     //   909: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   912: ldc 'skill'
/*     */     //   914: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   917: dconst_0
/*     */     //   918: dcmpl
/*     */     //   919: ifeq -> 957
/*     */     //   922: aload #7
/*     */     //   924: instanceof net/minecraft/world/entity/Mob
/*     */     //   927: ifeq -> 945
/*     */     //   930: aload #7
/*     */     //   932: checkcast net/minecraft/world/entity/Mob
/*     */     //   935: astore #40
/*     */     //   937: aload #40
/*     */     //   939: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   942: goto -> 946
/*     */     //   945: aconst_null
/*     */     //   946: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   949: ldc 'attack'
/*     */     //   951: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   954: ifne -> 994
/*     */     //   957: aload #7
/*     */     //   959: instanceof net/minecraft/world/entity/Mob
/*     */     //   962: ifeq -> 980
/*     */     //   965: aload #7
/*     */     //   967: checkcast net/minecraft/world/entity/Mob
/*     */     //   970: astore #41
/*     */     //   972: aload #41
/*     */     //   974: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   977: goto -> 981
/*     */     //   980: aconst_null
/*     */     //   981: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   984: ldc 'Damage'
/*     */     //   986: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   989: dconst_0
/*     */     //   990: dcmpl
/*     */     //   991: ifne -> 1005
/*     */     //   994: aload #7
/*     */     //   996: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   999: ldc 'PRESS_Z'
/*     */     //   1001: iconst_1
/*     */     //   1002: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1005: aload #7
/*     */     //   1007: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1010: ldc 'cnt6'
/*     */     //   1012: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1015: ldc2_w 5.0
/*     */     //   1018: dcmpl
/*     */     //   1019: iflt -> 1033
/*     */     //   1022: aload #7
/*     */     //   1024: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1027: ldc 'PRESS_Z'
/*     */     //   1029: iconst_0
/*     */     //   1030: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1033: aload #7
/*     */     //   1035: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1038: ldc 'PRESS_Z'
/*     */     //   1040: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   1043: ifeq -> 1301
/*     */     //   1046: aload #7
/*     */     //   1048: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1051: ldc 'cnt1'
/*     */     //   1053: aload #7
/*     */     //   1055: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1058: ldc 'cnt1'
/*     */     //   1060: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1063: ldc2_w 13.0
/*     */     //   1066: invokestatic min : (DD)D
/*     */     //   1069: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1072: aload #7
/*     */     //   1074: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1077: ldc 'cnt6'
/*     */     //   1079: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1082: ldc2_w 5.0
/*     */     //   1085: dcmpl
/*     */     //   1086: ifle -> 1143
/*     */     //   1089: aload_0
/*     */     //   1090: instanceof net/minecraft/world/level/Level
/*     */     //   1093: ifeq -> 1127
/*     */     //   1096: aload_0
/*     */     //   1097: checkcast net/minecraft/world/level/Level
/*     */     //   1100: astore #37
/*     */     //   1102: aload #37
/*     */     //   1104: invokevirtual m_5776_ : ()Z
/*     */     //   1107: ifne -> 1127
/*     */     //   1110: aload #37
/*     */     //   1112: aconst_null
/*     */     //   1113: dload #9
/*     */     //   1115: dload #11
/*     */     //   1117: dload #13
/*     */     //   1119: fconst_0
/*     */     //   1120: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   1123: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   1126: pop
/*     */     //   1127: aload #7
/*     */     //   1129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1132: ldc 'cnt6'
/*     */     //   1134: ldc2_w 5.0
/*     */     //   1137: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1140: goto -> 1301
/*     */     //   1143: aload #7
/*     */     //   1145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1148: ldc 'cnt6'
/*     */     //   1150: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1153: ldc2_w 5.0
/*     */     //   1156: dcmpl
/*     */     //   1157: ifne -> 1176
/*     */     //   1160: aload #7
/*     */     //   1162: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1165: ldc 'cnt6'
/*     */     //   1167: ldc2_w 5.0
/*     */     //   1170: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1173: goto -> 1301
/*     */     //   1176: aload #7
/*     */     //   1178: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1181: ldc 'cnt6'
/*     */     //   1183: aload #7
/*     */     //   1185: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1188: ldc 'cnt6'
/*     */     //   1190: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1193: ldc2_w 0.1
/*     */     //   1196: dadd
/*     */     //   1197: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1200: aload #7
/*     */     //   1202: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1205: ldc 'cnt6'
/*     */     //   1207: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1210: ldc2_w 5.0
/*     */     //   1213: dcmpl
/*     */     //   1214: ifne -> 1241
/*     */     //   1217: aload #7
/*     */     //   1219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1222: ldc 'cnt6'
/*     */     //   1224: aload #7
/*     */     //   1226: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1229: ldc 'cnt6'
/*     */     //   1231: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1234: ldc2_w 0.01
/*     */     //   1237: dadd
/*     */     //   1238: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1241: aload #7
/*     */     //   1243: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1246: ifeq -> 1301
/*     */     //   1249: aload #7
/*     */     //   1251: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   1254: aconst_null
/*     */     //   1255: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   1258: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1261: dup
/*     */     //   1262: invokespecial <init> : ()V
/*     */     //   1265: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   1268: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1271: getfield PlayerCursePowerChange : D
/*     */     //   1274: ldc2_w 2.0
/*     */     //   1277: dsub
/*     */     //   1278: dstore #37
/*     */     //   1280: aload #7
/*     */     //   1282: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   1285: aconst_null
/*     */     //   1286: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   1289: dload #37
/*     */     //   1291: aload #7
/*     */     //   1293: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   1298: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   1301: aload #7
/*     */     //   1303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1306: ldc 'cnt6'
/*     */     //   1308: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1311: ldc2_w 5.0
/*     */     //   1314: dcmpl
/*     */     //   1315: iflt -> 1366
/*     */     //   1318: aload_0
/*     */     //   1319: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1322: ifeq -> 1363
/*     */     //   1325: aload_0
/*     */     //   1326: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1329: astore #37
/*     */     //   1331: aload #37
/*     */     //   1333: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   1336: dload #9
/*     */     //   1338: dload #11
/*     */     //   1340: dload #13
/*     */     //   1342: dconst_1
/*     */     //   1343: dload #33
/*     */     //   1345: dadd
/*     */     //   1346: d2i
/*     */     //   1347: ldc2_w 0.05
/*     */     //   1350: ldc2_w 0.05
/*     */     //   1353: ldc2_w 0.05
/*     */     //   1356: ldc2_w 0.05
/*     */     //   1359: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   1362: pop
/*     */     //   1363: goto -> 1411
/*     */     //   1366: aload_0
/*     */     //   1367: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1370: ifeq -> 1411
/*     */     //   1373: aload_0
/*     */     //   1374: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1377: astore #37
/*     */     //   1379: aload #37
/*     */     //   1381: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   1384: dload #9
/*     */     //   1386: dload #11
/*     */     //   1388: dload #13
/*     */     //   1390: dconst_1
/*     */     //   1391: dload #33
/*     */     //   1393: dmul
/*     */     //   1394: d2i
/*     */     //   1395: ldc2_w 0.05
/*     */     //   1398: ldc2_w 0.05
/*     */     //   1401: ldc2_w 0.05
/*     */     //   1404: ldc2_w 0.05
/*     */     //   1407: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   1410: pop
/*     */     //   1411: aload #7
/*     */     //   1413: instanceof net/minecraft/world/entity/Mob
/*     */     //   1416: ifeq -> 1434
/*     */     //   1419: aload #7
/*     */     //   1421: checkcast net/minecraft/world/entity/Mob
/*     */     //   1424: astore #37
/*     */     //   1426: aload #37
/*     */     //   1428: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1431: goto -> 1435
/*     */     //   1434: aconst_null
/*     */     //   1435: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1438: ifeq -> 3052
/*     */     //   1441: aload #7
/*     */     //   1443: instanceof net/minecraft/world/entity/Mob
/*     */     //   1446: ifeq -> 1464
/*     */     //   1449: aload #7
/*     */     //   1451: checkcast net/minecraft/world/entity/Mob
/*     */     //   1454: astore #38
/*     */     //   1456: aload #38
/*     */     //   1458: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1461: goto -> 1465
/*     */     //   1464: aconst_null
/*     */     //   1465: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1468: new net/minecraft/world/level/ClipContext
/*     */     //   1471: dup
/*     */     //   1472: aload #7
/*     */     //   1474: instanceof net/minecraft/world/entity/Mob
/*     */     //   1477: ifeq -> 1495
/*     */     //   1480: aload #7
/*     */     //   1482: checkcast net/minecraft/world/entity/Mob
/*     */     //   1485: astore #38
/*     */     //   1487: aload #38
/*     */     //   1489: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1492: goto -> 1496
/*     */     //   1495: aconst_null
/*     */     //   1496: fconst_1
/*     */     //   1497: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1500: aload #7
/*     */     //   1502: instanceof net/minecraft/world/entity/Mob
/*     */     //   1505: ifeq -> 1523
/*     */     //   1508: aload #7
/*     */     //   1510: checkcast net/minecraft/world/entity/Mob
/*     */     //   1513: astore #38
/*     */     //   1515: aload #38
/*     */     //   1517: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1520: goto -> 1524
/*     */     //   1523: aconst_null
/*     */     //   1524: fconst_1
/*     */     //   1525: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1528: aload #7
/*     */     //   1530: instanceof net/minecraft/world/entity/Mob
/*     */     //   1533: ifeq -> 1551
/*     */     //   1536: aload #7
/*     */     //   1538: checkcast net/minecraft/world/entity/Mob
/*     */     //   1541: astore #38
/*     */     //   1543: aload #38
/*     */     //   1545: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1548: goto -> 1552
/*     */     //   1551: aconst_null
/*     */     //   1552: fconst_1
/*     */     //   1553: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1556: dconst_0
/*     */     //   1557: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1560: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1563: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   1566: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   1569: aload #7
/*     */     //   1571: instanceof net/minecraft/world/entity/Mob
/*     */     //   1574: ifeq -> 1592
/*     */     //   1577: aload #7
/*     */     //   1579: checkcast net/minecraft/world/entity/Mob
/*     */     //   1582: astore #38
/*     */     //   1584: aload #38
/*     */     //   1586: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1589: goto -> 1593
/*     */     //   1592: aconst_null
/*     */     //   1593: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1596: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   1599: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1602: invokevirtual m_123341_ : ()I
/*     */     //   1605: i2d
/*     */     //   1606: aload #7
/*     */     //   1608: instanceof net/minecraft/world/entity/Mob
/*     */     //   1611: ifeq -> 1629
/*     */     //   1614: aload #7
/*     */     //   1616: checkcast net/minecraft/world/entity/Mob
/*     */     //   1619: astore #38
/*     */     //   1621: aload #38
/*     */     //   1623: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1626: goto -> 1630
/*     */     //   1629: aconst_null
/*     */     //   1630: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1633: new net/minecraft/world/level/ClipContext
/*     */     //   1636: dup
/*     */     //   1637: aload #7
/*     */     //   1639: instanceof net/minecraft/world/entity/Mob
/*     */     //   1642: ifeq -> 1660
/*     */     //   1645: aload #7
/*     */     //   1647: checkcast net/minecraft/world/entity/Mob
/*     */     //   1650: astore #38
/*     */     //   1652: aload #38
/*     */     //   1654: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1657: goto -> 1661
/*     */     //   1660: aconst_null
/*     */     //   1661: fconst_1
/*     */     //   1662: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1665: aload #7
/*     */     //   1667: instanceof net/minecraft/world/entity/Mob
/*     */     //   1670: ifeq -> 1688
/*     */     //   1673: aload #7
/*     */     //   1675: checkcast net/minecraft/world/entity/Mob
/*     */     //   1678: astore #38
/*     */     //   1680: aload #38
/*     */     //   1682: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1685: goto -> 1689
/*     */     //   1688: aconst_null
/*     */     //   1689: fconst_1
/*     */     //   1690: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1693: aload #7
/*     */     //   1695: instanceof net/minecraft/world/entity/Mob
/*     */     //   1698: ifeq -> 1716
/*     */     //   1701: aload #7
/*     */     //   1703: checkcast net/minecraft/world/entity/Mob
/*     */     //   1706: astore #38
/*     */     //   1708: aload #38
/*     */     //   1710: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1713: goto -> 1717
/*     */     //   1716: aconst_null
/*     */     //   1717: fconst_1
/*     */     //   1718: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1721: dconst_0
/*     */     //   1722: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1725: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1728: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   1731: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   1734: aload #7
/*     */     //   1736: instanceof net/minecraft/world/entity/Mob
/*     */     //   1739: ifeq -> 1757
/*     */     //   1742: aload #7
/*     */     //   1744: checkcast net/minecraft/world/entity/Mob
/*     */     //   1747: astore #38
/*     */     //   1749: aload #38
/*     */     //   1751: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1754: goto -> 1758
/*     */     //   1757: aconst_null
/*     */     //   1758: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1761: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   1764: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1767: invokevirtual m_123342_ : ()I
/*     */     //   1770: i2d
/*     */     //   1771: aload #7
/*     */     //   1773: instanceof net/minecraft/world/entity/Mob
/*     */     //   1776: ifeq -> 1794
/*     */     //   1779: aload #7
/*     */     //   1781: checkcast net/minecraft/world/entity/Mob
/*     */     //   1784: astore #38
/*     */     //   1786: aload #38
/*     */     //   1788: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1791: goto -> 1795
/*     */     //   1794: aconst_null
/*     */     //   1795: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1798: new net/minecraft/world/level/ClipContext
/*     */     //   1801: dup
/*     */     //   1802: aload #7
/*     */     //   1804: instanceof net/minecraft/world/entity/Mob
/*     */     //   1807: ifeq -> 1825
/*     */     //   1810: aload #7
/*     */     //   1812: checkcast net/minecraft/world/entity/Mob
/*     */     //   1815: astore #38
/*     */     //   1817: aload #38
/*     */     //   1819: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1822: goto -> 1826
/*     */     //   1825: aconst_null
/*     */     //   1826: fconst_1
/*     */     //   1827: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1830: aload #7
/*     */     //   1832: instanceof net/minecraft/world/entity/Mob
/*     */     //   1835: ifeq -> 1853
/*     */     //   1838: aload #7
/*     */     //   1840: checkcast net/minecraft/world/entity/Mob
/*     */     //   1843: astore #38
/*     */     //   1845: aload #38
/*     */     //   1847: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1850: goto -> 1854
/*     */     //   1853: aconst_null
/*     */     //   1854: fconst_1
/*     */     //   1855: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1858: aload #7
/*     */     //   1860: instanceof net/minecraft/world/entity/Mob
/*     */     //   1863: ifeq -> 1881
/*     */     //   1866: aload #7
/*     */     //   1868: checkcast net/minecraft/world/entity/Mob
/*     */     //   1871: astore #38
/*     */     //   1873: aload #38
/*     */     //   1875: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1878: goto -> 1882
/*     */     //   1881: aconst_null
/*     */     //   1882: fconst_1
/*     */     //   1883: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1886: dconst_0
/*     */     //   1887: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1890: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1893: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   1896: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   1899: aload #7
/*     */     //   1901: instanceof net/minecraft/world/entity/Mob
/*     */     //   1904: ifeq -> 1922
/*     */     //   1907: aload #7
/*     */     //   1909: checkcast net/minecraft/world/entity/Mob
/*     */     //   1912: astore #38
/*     */     //   1914: aload #38
/*     */     //   1916: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1919: goto -> 1923
/*     */     //   1922: aconst_null
/*     */     //   1923: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1926: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   1929: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1932: invokevirtual m_123343_ : ()I
/*     */     //   1935: i2d
/*     */     //   1936: aload #7
/*     */     //   1938: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   1941: aload #7
/*     */     //   1943: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1946: ldc_w 'yaw'
/*     */     //   1949: aload #7
/*     */     //   1951: invokevirtual m_146908_ : ()F
/*     */     //   1954: f2d
/*     */     //   1955: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1958: aload #7
/*     */     //   1960: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1963: ldc_w 'pitch'
/*     */     //   1966: aload #7
/*     */     //   1968: invokevirtual m_146909_ : ()F
/*     */     //   1971: f2d
/*     */     //   1972: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1975: goto -> 3052
/*     */     //   1978: aload #7
/*     */     //   1980: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1983: ldc 'cnt1'
/*     */     //   1985: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1988: ldc2_w 20.0
/*     */     //   1991: dcmpg
/*     */     //   1992: ifge -> 3024
/*     */     //   1995: aload #7
/*     */     //   1997: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade18Entity
/*     */     //   2000: ifeq -> 2114
/*     */     //   2003: aload #7
/*     */     //   2005: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2008: ifeq -> 2058
/*     */     //   2011: aload #7
/*     */     //   2013: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2016: astore #37
/*     */     //   2018: aload #37
/*     */     //   2020: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   2023: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2026: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2029: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   2032: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   2035: ifeq -> 2058
/*     */     //   2038: aload #37
/*     */     //   2040: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2043: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2046: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   2049: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   2052: ldc2_w -4.0
/*     */     //   2055: invokevirtual m_22100_ : (D)V
/*     */     //   2058: aload #7
/*     */     //   2060: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2063: ifeq -> 2111
/*     */     //   2066: aload #7
/*     */     //   2068: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2071: astore #37
/*     */     //   2073: aload #37
/*     */     //   2075: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   2078: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2081: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2084: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   2087: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   2090: ifeq -> 2111
/*     */     //   2093: aload #37
/*     */     //   2095: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2098: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2101: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   2104: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   2107: dconst_0
/*     */     //   2108: invokevirtual m_22100_ : (D)V
/*     */     //   2111: goto -> 2222
/*     */     //   2114: aload #7
/*     */     //   2116: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2119: ifeq -> 2169
/*     */     //   2122: aload #7
/*     */     //   2124: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2127: astore #37
/*     */     //   2129: aload #37
/*     */     //   2131: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   2134: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2137: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2140: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   2143: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   2146: ifeq -> 2169
/*     */     //   2149: aload #37
/*     */     //   2151: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2154: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2157: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   2160: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   2163: ldc2_w 100.0
/*     */     //   2166: invokevirtual m_22100_ : (D)V
/*     */     //   2169: aload #7
/*     */     //   2171: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2174: ifeq -> 2222
/*     */     //   2177: aload #7
/*     */     //   2179: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2182: astore #37
/*     */     //   2184: aload #37
/*     */     //   2186: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   2189: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2192: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2195: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   2198: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   2201: ifeq -> 2222
/*     */     //   2204: aload #37
/*     */     //   2206: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2209: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2212: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   2215: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   2218: dconst_1
/*     */     //   2219: invokevirtual m_22100_ : (D)V
/*     */     //   2222: aload_0
/*     */     //   2223: aload #7
/*     */     //   2225: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   2228: aload #7
/*     */     //   2230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2233: ldc 'cnt1'
/*     */     //   2235: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2238: ldc2_w 20.0
/*     */     //   2241: dcmpg
/*     */     //   2242: ifge -> 2703
/*     */     //   2245: aload_0
/*     */     //   2246: instanceof net/minecraft/world/level/Level
/*     */     //   2249: ifeq -> 2356
/*     */     //   2252: aload_0
/*     */     //   2253: checkcast net/minecraft/world/level/Level
/*     */     //   2256: astore #37
/*     */     //   2258: aload #37
/*     */     //   2260: invokevirtual m_5776_ : ()Z
/*     */     //   2263: ifne -> 2314
/*     */     //   2266: aload #37
/*     */     //   2268: aconst_null
/*     */     //   2269: dload_1
/*     */     //   2270: dload_3
/*     */     //   2271: dload #5
/*     */     //   2273: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   2276: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2279: new net/minecraft/resources/ResourceLocation
/*     */     //   2282: dup
/*     */     //   2283: ldc_w 'block.end_gateway.spawn'
/*     */     //   2286: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2289: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2294: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2297: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2300: dconst_1
/*     */     //   2301: dload #33
/*     */     //   2303: dmul
/*     */     //   2304: d2f
/*     */     //   2305: ldc_w 0.75
/*     */     //   2308: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   2311: goto -> 2356
/*     */     //   2314: aload #37
/*     */     //   2316: dload_1
/*     */     //   2317: dload_3
/*     */     //   2318: dload #5
/*     */     //   2320: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2323: new net/minecraft/resources/ResourceLocation
/*     */     //   2326: dup
/*     */     //   2327: ldc_w 'block.end_gateway.spawn'
/*     */     //   2330: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2333: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2338: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2341: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2344: dconst_1
/*     */     //   2345: dload #33
/*     */     //   2347: dmul
/*     */     //   2348: d2f
/*     */     //   2349: ldc_w 0.75
/*     */     //   2352: iconst_0
/*     */     //   2353: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   2356: aload_0
/*     */     //   2357: instanceof net/minecraft/world/level/Level
/*     */     //   2360: ifeq -> 2463
/*     */     //   2363: aload_0
/*     */     //   2364: checkcast net/minecraft/world/level/Level
/*     */     //   2367: astore #37
/*     */     //   2369: aload #37
/*     */     //   2371: invokevirtual m_5776_ : ()Z
/*     */     //   2374: ifne -> 2423
/*     */     //   2377: aload #37
/*     */     //   2379: aconst_null
/*     */     //   2380: dload_1
/*     */     //   2381: dload_3
/*     */     //   2382: dload #5
/*     */     //   2384: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   2387: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2390: new net/minecraft/resources/ResourceLocation
/*     */     //   2393: dup
/*     */     //   2394: ldc_w 'block.end_gateway.spawn'
/*     */     //   2397: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2400: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2405: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2408: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2411: dconst_1
/*     */     //   2412: dload #33
/*     */     //   2414: dmul
/*     */     //   2415: d2f
/*     */     //   2416: fconst_1
/*     */     //   2417: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   2420: goto -> 2463
/*     */     //   2423: aload #37
/*     */     //   2425: dload_1
/*     */     //   2426: dload_3
/*     */     //   2427: dload #5
/*     */     //   2429: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2432: new net/minecraft/resources/ResourceLocation
/*     */     //   2435: dup
/*     */     //   2436: ldc_w 'block.end_gateway.spawn'
/*     */     //   2439: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2442: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2447: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2450: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2453: dconst_1
/*     */     //   2454: dload #33
/*     */     //   2456: dmul
/*     */     //   2457: d2f
/*     */     //   2458: fconst_1
/*     */     //   2459: iconst_0
/*     */     //   2460: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   2463: aload_0
/*     */     //   2464: instanceof net/minecraft/world/level/Level
/*     */     //   2467: ifeq -> 2574
/*     */     //   2470: aload_0
/*     */     //   2471: checkcast net/minecraft/world/level/Level
/*     */     //   2474: astore #37
/*     */     //   2476: aload #37
/*     */     //   2478: invokevirtual m_5776_ : ()Z
/*     */     //   2481: ifne -> 2532
/*     */     //   2484: aload #37
/*     */     //   2486: aconst_null
/*     */     //   2487: dload_1
/*     */     //   2488: dload_3
/*     */     //   2489: dload #5
/*     */     //   2491: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   2494: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2497: new net/minecraft/resources/ResourceLocation
/*     */     //   2500: dup
/*     */     //   2501: ldc_w 'block.end_gateway.spawn'
/*     */     //   2504: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2507: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2512: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2515: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2518: dconst_1
/*     */     //   2519: dload #33
/*     */     //   2521: dmul
/*     */     //   2522: d2f
/*     */     //   2523: ldc_w 1.25
/*     */     //   2526: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   2529: goto -> 2574
/*     */     //   2532: aload #37
/*     */     //   2534: dload_1
/*     */     //   2535: dload_3
/*     */     //   2536: dload #5
/*     */     //   2538: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2541: new net/minecraft/resources/ResourceLocation
/*     */     //   2544: dup
/*     */     //   2545: ldc_w 'block.end_gateway.spawn'
/*     */     //   2548: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2551: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2556: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2559: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2562: dconst_1
/*     */     //   2563: dload #33
/*     */     //   2565: dmul
/*     */     //   2566: d2f
/*     */     //   2567: ldc_w 1.25
/*     */     //   2570: iconst_0
/*     */     //   2571: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   2574: aload #7
/*     */     //   2576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2579: ldc 'cnt1'
/*     */     //   2581: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2584: ldc2_w 16.0
/*     */     //   2587: dcmpg
/*     */     //   2588: ifge -> 2703
/*     */     //   2591: iload #8
/*     */     //   2593: ifeq -> 2703
/*     */     //   2596: aload_0
/*     */     //   2597: instanceof net/minecraft/world/level/Level
/*     */     //   2600: ifeq -> 2703
/*     */     //   2603: aload_0
/*     */     //   2604: checkcast net/minecraft/world/level/Level
/*     */     //   2607: astore #37
/*     */     //   2609: aload #37
/*     */     //   2611: invokevirtual m_5776_ : ()Z
/*     */     //   2614: ifne -> 2663
/*     */     //   2617: aload #37
/*     */     //   2619: aconst_null
/*     */     //   2620: dload_1
/*     */     //   2621: dload_3
/*     */     //   2622: dload #5
/*     */     //   2624: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   2627: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2630: new net/minecraft/resources/ResourceLocation
/*     */     //   2633: dup
/*     */     //   2634: ldc_w 'jujutsucraft:flame_explode'
/*     */     //   2637: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2640: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2645: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2648: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2651: dconst_1
/*     */     //   2652: dload #33
/*     */     //   2654: dmul
/*     */     //   2655: d2f
/*     */     //   2656: fconst_1
/*     */     //   2657: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   2660: goto -> 2703
/*     */     //   2663: aload #37
/*     */     //   2665: dload_1
/*     */     //   2666: dload_3
/*     */     //   2667: dload #5
/*     */     //   2669: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2672: new net/minecraft/resources/ResourceLocation
/*     */     //   2675: dup
/*     */     //   2676: ldc_w 'jujutsucraft:flame_explode'
/*     */     //   2679: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2682: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2687: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2690: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2693: dconst_1
/*     */     //   2694: dload #33
/*     */     //   2696: dmul
/*     */     //   2697: d2f
/*     */     //   2698: fconst_1
/*     */     //   2699: iconst_0
/*     */     //   2700: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   2703: iload #8
/*     */     //   2705: ifeq -> 2753
/*     */     //   2708: aload_0
/*     */     //   2709: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   2712: ifeq -> 2750
/*     */     //   2715: aload_0
/*     */     //   2716: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   2719: astore #37
/*     */     //   2721: aload #37
/*     */     //   2723: getstatic net/minecraft/core/particles/ParticleTypes.f_123745_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   2726: dload #9
/*     */     //   2728: dload #11
/*     */     //   2730: dload #13
/*     */     //   2732: bipush #25
/*     */     //   2734: ldc2_w 0.1
/*     */     //   2737: ldc2_w 0.1
/*     */     //   2740: ldc2_w 0.1
/*     */     //   2743: ldc2_w 0.5
/*     */     //   2746: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   2749: pop
/*     */     //   2750: goto -> 2801
/*     */     //   2753: aload_0
/*     */     //   2754: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   2757: ifeq -> 2801
/*     */     //   2760: aload_0
/*     */     //   2761: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   2764: astore #37
/*     */     //   2766: aload #37
/*     */     //   2768: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_ORANGE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2771: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2774: checkcast net/minecraft/core/particles/SimpleParticleType
/*     */     //   2777: dload #9
/*     */     //   2779: dload #11
/*     */     //   2781: dload #13
/*     */     //   2783: bipush #10
/*     */     //   2785: ldc2_w 0.1
/*     */     //   2788: ldc2_w 0.1
/*     */     //   2791: ldc2_w 0.1
/*     */     //   2794: ldc2_w 0.5
/*     */     //   2797: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   2800: pop
/*     */     //   2801: aload #7
/*     */     //   2803: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2806: ldc 'Damage'
/*     */     //   2808: dconst_1
/*     */     //   2809: dload #33
/*     */     //   2811: dmul
/*     */     //   2812: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2815: aload #7
/*     */     //   2817: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*     */     //   2820: aload #7
/*     */     //   2822: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2825: ldc 'Damage'
/*     */     //   2827: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2830: dstore #19
/*     */     //   2832: iconst_0
/*     */     //   2833: istore #37
/*     */     //   2835: iload #37
/*     */     //   2837: iconst_4
/*     */     //   2838: if_icmpge -> 2964
/*     */     //   2841: aload #7
/*     */     //   2843: astore #38
/*     */     //   2845: aload #38
/*     */     //   2847: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2850: astore #39
/*     */     //   2852: aload #39
/*     */     //   2854: invokevirtual m_5776_ : ()Z
/*     */     //   2857: ifne -> 2958
/*     */     //   2860: new net/mcreator/jujutsucraft/procedures/SkillEnergyWave2Procedure$1
/*     */     //   2863: dup
/*     */     //   2864: invokespecial <init> : ()V
/*     */     //   2867: aload #39
/*     */     //   2869: aload #7
/*     */     //   2871: dload #19
/*     */     //   2873: d2f
/*     */     //   2874: iconst_1
/*     */     //   2875: bipush #100
/*     */     //   2877: invokevirtual getArrow : (Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;FIB)Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   2880: astore #40
/*     */     //   2882: aload #40
/*     */     //   2884: aload #38
/*     */     //   2886: invokevirtual m_20185_ : ()D
/*     */     //   2889: aload #38
/*     */     //   2891: invokevirtual m_20188_ : ()D
/*     */     //   2894: ldc2_w 0.1
/*     */     //   2897: dsub
/*     */     //   2898: aload #38
/*     */     //   2900: invokevirtual m_20189_ : ()D
/*     */     //   2903: invokevirtual m_6034_ : (DDD)V
/*     */     //   2906: aload #40
/*     */     //   2908: aload #38
/*     */     //   2910: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2913: getfield f_82479_ : D
/*     */     //   2916: aload #38
/*     */     //   2918: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2921: getfield f_82480_ : D
/*     */     //   2924: aload #38
/*     */     //   2926: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2929: getfield f_82481_ : D
/*     */     //   2932: ldc2_w 2.5
/*     */     //   2935: invokestatic random : ()D
/*     */     //   2938: ldc2_w 0.5
/*     */     //   2941: dmul
/*     */     //   2942: dadd
/*     */     //   2943: d2f
/*     */     //   2944: ldc_w 2.5
/*     */     //   2947: invokevirtual m_6686_ : (DDDFF)V
/*     */     //   2950: aload #39
/*     */     //   2952: aload #40
/*     */     //   2954: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   2957: pop
/*     */     //   2958: iinc #37, 1
/*     */     //   2961: goto -> 2835
/*     */     //   2964: aload #7
/*     */     //   2966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2969: ldc 'Damage'
/*     */     //   2971: ldc2_w 13.0
/*     */     //   2974: dload #33
/*     */     //   2976: dmul
/*     */     //   2977: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2980: aload #7
/*     */     //   2982: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2985: ldc_w 'Range'
/*     */     //   2988: ldc2_w 5.0
/*     */     //   2991: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2994: aload #7
/*     */     //   2996: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2999: ldc_w 'knockback'
/*     */     //   3002: dconst_1
/*     */     //   3003: dload #33
/*     */     //   3005: dmul
/*     */     //   3006: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3009: aload_0
/*     */     //   3010: dload #9
/*     */     //   3012: dload #11
/*     */     //   3014: dload #13
/*     */     //   3016: aload #7
/*     */     //   3018: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   3021: goto -> 3052
/*     */     //   3024: aload #7
/*     */     //   3026: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3029: ldc 'cnt1'
/*     */     //   3031: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3034: ldc2_w 30.0
/*     */     //   3037: dcmpl
/*     */     //   3038: ifle -> 3052
/*     */     //   3041: aload #7
/*     */     //   3043: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3046: ldc 'skill'
/*     */     //   3048: dconst_0
/*     */     //   3049: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3052: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #33	-> 0
/*     */     //   #34	-> 5
/*     */     //   #35	-> 6
/*     */     //   #36	-> 9
/*     */     //   #37	-> 12
/*     */     //   #38	-> 15
/*     */     //   #39	-> 18
/*     */     //   #40	-> 21
/*     */     //   #41	-> 24
/*     */     //   #42	-> 27
/*     */     //   #43	-> 30
/*     */     //   #44	-> 33
/*     */     //   #45	-> 36
/*     */     //   #46	-> 39
/*     */     //   #47	-> 42
/*     */     //   #48	-> 45
/*     */     //   #49	-> 48
/*     */     //   #50	-> 51
/*     */     //   #51	-> 75
/*     */     //   #52	-> 97
/*     */     //   #53	-> 127
/*     */     //   #54	-> 153
/*     */     //   #55	-> 174
/*     */     //   #56	-> 203
/*     */     //   #57	-> 265
/*     */     //   #58	-> 294
/*     */     //   #60	-> 305
/*     */     //   #61	-> 331
/*     */     //   #62	-> 351
/*     */     //   #63	-> 377
/*     */     //   #64	-> 413
/*     */     //   #65	-> 427
/*     */     //   #66	-> 438
/*     */     //   #67	-> 466
/*     */     //   #68	-> 503
/*     */     //   #69	-> 531
/*     */     //   #70	-> 549
/*     */     //   #71	-> 566
/*     */     //   #72	-> 601
/*     */     //   #73	-> 621
/*     */     //   #74	-> 656
/*     */     //   #75	-> 674
/*     */     //   #76	-> 680
/*     */     //   #77	-> 685
/*     */     //   #78	-> 698
/*     */     //   #80	-> 730
/*     */     //   #81	-> 743
/*     */     //   #83	-> 778
/*     */     //   #84	-> 795
/*     */     //   #85	-> 825
/*     */     //   #86	-> 836
/*     */     //   #87	-> 848
/*     */     //   #88	-> 885
/*     */     //   #89	-> 922
/*     */     //   #90	-> 957
/*     */     //   #91	-> 994
/*     */     //   #94	-> 1005
/*     */     //   #95	-> 1022
/*     */     //   #98	-> 1033
/*     */     //   #99	-> 1046
/*     */     //   #100	-> 1072
/*     */     //   #101	-> 1089
/*     */     //   #102	-> 1110
/*     */     //   #103	-> 1127
/*     */     //   #104	-> 1143
/*     */     //   #105	-> 1160
/*     */     //   #107	-> 1176
/*     */     //   #108	-> 1200
/*     */     //   #109	-> 1217
/*     */     //   #111	-> 1241
/*     */     //   #113	-> 1249
/*     */     //   #114	-> 1280
/*     */     //   #123	-> 1301
/*     */     //   #124	-> 1318
/*     */     //   #125	-> 1331
/*     */     //   #127	-> 1366
/*     */     //   #128	-> 1379
/*     */     //   #130	-> 1411
/*     */     //   #132	-> 1441
/*     */     //   #133	-> 1472
/*     */     //   #134	-> 1500
/*     */     //   #135	-> 1569
/*     */     //   #133	-> 1596
/*     */     //   #136	-> 1599
/*     */     //   #137	-> 1606
/*     */     //   #138	-> 1637
/*     */     //   #139	-> 1665
/*     */     //   #140	-> 1734
/*     */     //   #138	-> 1761
/*     */     //   #141	-> 1764
/*     */     //   #142	-> 1771
/*     */     //   #143	-> 1802
/*     */     //   #144	-> 1830
/*     */     //   #145	-> 1899
/*     */     //   #143	-> 1926
/*     */     //   #146	-> 1929
/*     */     //   #131	-> 1938
/*     */     //   #148	-> 1941
/*     */     //   #149	-> 1958
/*     */     //   #151	-> 1978
/*     */     //   #152	-> 1995
/*     */     //   #153	-> 2003
/*     */     //   #154	-> 2038
/*     */     //   #155	-> 2058
/*     */     //   #156	-> 2093
/*     */     //   #158	-> 2114
/*     */     //   #159	-> 2149
/*     */     //   #160	-> 2169
/*     */     //   #161	-> 2204
/*     */     //   #163	-> 2222
/*     */     //   #164	-> 2228
/*     */     //   #165	-> 2245
/*     */     //   #166	-> 2258
/*     */     //   #167	-> 2266
/*     */     //   #169	-> 2314
/*     */     //   #172	-> 2356
/*     */     //   #173	-> 2369
/*     */     //   #174	-> 2377
/*     */     //   #176	-> 2423
/*     */     //   #179	-> 2463
/*     */     //   #180	-> 2476
/*     */     //   #181	-> 2484
/*     */     //   #183	-> 2532
/*     */     //   #186	-> 2574
/*     */     //   #187	-> 2591
/*     */     //   #188	-> 2596
/*     */     //   #189	-> 2609
/*     */     //   #190	-> 2617
/*     */     //   #192	-> 2663
/*     */     //   #198	-> 2703
/*     */     //   #199	-> 2708
/*     */     //   #200	-> 2721
/*     */     //   #202	-> 2753
/*     */     //   #203	-> 2766
/*     */     //   #205	-> 2801
/*     */     //   #206	-> 2815
/*     */     //   #207	-> 2820
/*     */     //   #208	-> 2832
/*     */     //   #210	-> 2841
/*     */     //   #211	-> 2845
/*     */     //   #212	-> 2852
/*     */     //   #213	-> 2860
/*     */     //   #223	-> 2877
/*     */     //   #224	-> 2882
/*     */     //   #225	-> 2906
/*     */     //   #226	-> 2950
/*     */     //   #208	-> 2958
/*     */     //   #230	-> 2964
/*     */     //   #231	-> 2980
/*     */     //   #232	-> 2994
/*     */     //   #233	-> 3009
/*     */     //   #234	-> 3024
/*     */     //   #235	-> 3041
/*     */     //   #237	-> 3052
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   112	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   142	32	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   189	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   218	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   245	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   280	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   320	31	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   366	47	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   581	40	37	_livingEntity28	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   636	38	37	_livingEntity29	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   698	29	37	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   743	35	37	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   810	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   863	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   900	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   937	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   972	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1102	25	37	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1280	21	37	_setval	D
/*     */     //   1331	32	37	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1379	32	37	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1426	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1456	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1487	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1515	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1543	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1584	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1621	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1652	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1680	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1708	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1749	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1786	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1817	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1845	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1873	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1914	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   2018	40	37	_livingEntity78	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2073	38	37	_livingEntity79	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2129	40	37	_livingEntity80	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2184	38	37	_livingEntity81	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2258	98	37	_level	Lnet/minecraft/world/level/Level;
/*     */     //   2369	94	37	_level	Lnet/minecraft/world/level/Level;
/*     */     //   2476	98	37	_level	Lnet/minecraft/world/level/Level;
/*     */     //   2609	94	37	_level	Lnet/minecraft/world/level/Level;
/*     */     //   2721	29	37	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   2766	35	37	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   2882	76	40	_entityToSpawn	Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   2845	113	38	_shootFrom	Lnet/minecraft/world/entity/Entity;
/*     */     //   2852	106	39	projectileLevel	Lnet/minecraft/world/level/Level;
/*     */     //   2835	129	37	index0	I
/*     */     //   0	3053	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	3053	1	x	D
/*     */     //   0	3053	3	y	D
/*     */     //   0	3053	5	z	D
/*     */     //   0	3053	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   9	3044	8	flame	Z
/*     */     //   12	3041	9	x_pos	D
/*     */     //   15	3038	11	y_pos	D
/*     */     //   18	3035	13	z_pos	D
/*     */     //   21	3032	15	yaw	D
/*     */     //   24	3029	17	pitch	D
/*     */     //   27	3026	19	damage	D
/*     */     //   30	3023	21	x_power	D
/*     */     //   33	3020	23	y_power	D
/*     */     //   36	3017	25	z_power	D
/*     */     //   39	3014	27	num1	D
/*     */     //   42	3011	29	num2	D
/*     */     //   45	3008	31	dis	D
/*     */     //   48	3005	33	CNT6	D
/*     */     //   51	3002	35	picth	D
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillEnergyWave2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */