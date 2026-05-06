/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.BulletBloodProjectileEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class Cockroach3Procedure {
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
/*     */     //   30: iconst_0
/*     */     //   31: istore #24
/*     */     //   33: aload #7
/*     */     //   35: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   38: ldc 'cnt1'
/*     */     //   40: aload #7
/*     */     //   42: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   45: ldc 'cnt1'
/*     */     //   47: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   50: dconst_1
/*     */     //   51: dadd
/*     */     //   52: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   55: aload #7
/*     */     //   57: instanceof net/minecraft/world/entity/Mob
/*     */     //   60: ifeq -> 78
/*     */     //   63: aload #7
/*     */     //   65: checkcast net/minecraft/world/entity/Mob
/*     */     //   68: astore #25
/*     */     //   70: aload #25
/*     */     //   72: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   75: goto -> 79
/*     */     //   78: aconst_null
/*     */     //   79: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   82: ifeq -> 204
/*     */     //   85: aload #7
/*     */     //   87: instanceof net/minecraft/world/entity/Mob
/*     */     //   90: ifeq -> 108
/*     */     //   93: aload #7
/*     */     //   95: checkcast net/minecraft/world/entity/Mob
/*     */     //   98: astore #26
/*     */     //   100: aload #26
/*     */     //   102: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   105: goto -> 109
/*     */     //   108: aconst_null
/*     */     //   109: invokevirtual m_20185_ : ()D
/*     */     //   112: aload #7
/*     */     //   114: instanceof net/minecraft/world/entity/Mob
/*     */     //   117: ifeq -> 135
/*     */     //   120: aload #7
/*     */     //   122: checkcast net/minecraft/world/entity/Mob
/*     */     //   125: astore #27
/*     */     //   127: aload #27
/*     */     //   129: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   132: goto -> 136
/*     */     //   135: aconst_null
/*     */     //   136: invokevirtual m_20186_ : ()D
/*     */     //   139: aload #7
/*     */     //   141: instanceof net/minecraft/world/entity/Mob
/*     */     //   144: ifeq -> 162
/*     */     //   147: aload #7
/*     */     //   149: checkcast net/minecraft/world/entity/Mob
/*     */     //   152: astore #26
/*     */     //   154: aload #26
/*     */     //   156: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   159: goto -> 163
/*     */     //   162: aconst_null
/*     */     //   163: invokevirtual m_20206_ : ()F
/*     */     //   166: f2d
/*     */     //   167: ldc2_w 0.5
/*     */     //   170: dmul
/*     */     //   171: dadd
/*     */     //   172: aload #7
/*     */     //   174: instanceof net/minecraft/world/entity/Mob
/*     */     //   177: ifeq -> 195
/*     */     //   180: aload #7
/*     */     //   182: checkcast net/minecraft/world/entity/Mob
/*     */     //   185: astore #26
/*     */     //   187: aload #26
/*     */     //   189: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   192: goto -> 196
/*     */     //   195: aconst_null
/*     */     //   196: invokevirtual m_20189_ : ()D
/*     */     //   199: aload #7
/*     */     //   201: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   204: aload #7
/*     */     //   206: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   209: ifeq -> 251
/*     */     //   212: aload #7
/*     */     //   214: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   217: astore #25
/*     */     //   219: aload #25
/*     */     //   221: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   224: invokevirtual m_5776_ : ()Z
/*     */     //   227: ifne -> 251
/*     */     //   230: aload #25
/*     */     //   232: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   235: dup
/*     */     //   236: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   239: bipush #10
/*     */     //   241: iconst_5
/*     */     //   242: iconst_0
/*     */     //   243: iconst_0
/*     */     //   244: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   247: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   250: pop
/*     */     //   251: aload #7
/*     */     //   253: invokevirtual m_146908_ : ()F
/*     */     //   256: ldc 90.0
/*     */     //   258: fadd
/*     */     //   259: f2d
/*     */     //   260: invokestatic toRadians : (D)D
/*     */     //   263: dstore #18
/*     */     //   265: aload #7
/*     */     //   267: invokevirtual m_146909_ : ()F
/*     */     //   270: f2d
/*     */     //   271: invokestatic toRadians : (D)D
/*     */     //   274: dstore #16
/*     */     //   276: aload #7
/*     */     //   278: invokevirtual m_20185_ : ()D
/*     */     //   281: dload #18
/*     */     //   283: invokestatic cos : (D)D
/*     */     //   286: dload #16
/*     */     //   288: invokestatic cos : (D)D
/*     */     //   291: dmul
/*     */     //   292: fconst_1
/*     */     //   293: aload #7
/*     */     //   295: invokevirtual m_20205_ : ()F
/*     */     //   298: fadd
/*     */     //   299: f2d
/*     */     //   300: dmul
/*     */     //   301: dadd
/*     */     //   302: dstore #8
/*     */     //   304: aload #7
/*     */     //   306: invokevirtual m_20186_ : ()D
/*     */     //   309: aload #7
/*     */     //   311: invokevirtual m_20206_ : ()F
/*     */     //   314: f2d
/*     */     //   315: ldc2_w 0.5
/*     */     //   318: dmul
/*     */     //   319: dadd
/*     */     //   320: dload #16
/*     */     //   322: invokestatic sin : (D)D
/*     */     //   325: ldc2_w -1.0
/*     */     //   328: dmul
/*     */     //   329: fconst_1
/*     */     //   330: aload #7
/*     */     //   332: invokevirtual m_20205_ : ()F
/*     */     //   335: fadd
/*     */     //   336: f2d
/*     */     //   337: dmul
/*     */     //   338: dadd
/*     */     //   339: dstore #10
/*     */     //   341: aload #7
/*     */     //   343: invokevirtual m_20189_ : ()D
/*     */     //   346: dload #18
/*     */     //   348: invokestatic sin : (D)D
/*     */     //   351: dload #16
/*     */     //   353: invokestatic cos : (D)D
/*     */     //   356: dmul
/*     */     //   357: fconst_1
/*     */     //   358: aload #7
/*     */     //   360: invokevirtual m_20205_ : ()F
/*     */     //   363: fadd
/*     */     //   364: f2d
/*     */     //   365: dmul
/*     */     //   366: dadd
/*     */     //   367: dstore #12
/*     */     //   369: dconst_1
/*     */     //   370: aload #7
/*     */     //   372: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   375: ldc 'cnt5'
/*     */     //   377: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   380: ldc2_w 0.1
/*     */     //   383: dmul
/*     */     //   384: dadd
/*     */     //   385: dstore #22
/*     */     //   387: aload #7
/*     */     //   389: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   392: ldc 'cnt1'
/*     */     //   394: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   397: ldc2_w 45.0
/*     */     //   400: dcmpg
/*     */     //   401: ifge -> 465
/*     */     //   404: aload #7
/*     */     //   406: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   409: ifeq -> 459
/*     */     //   412: aload #7
/*     */     //   414: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   417: astore #25
/*     */     //   419: aload #25
/*     */     //   421: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   424: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   427: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   430: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   433: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   436: ifeq -> 459
/*     */     //   439: aload #25
/*     */     //   441: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   444: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   447: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   450: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   453: ldc2_w -4.0
/*     */     //   456: invokevirtual m_22100_ : (D)V
/*     */     //   459: aload_0
/*     */     //   460: aload #7
/*     */     //   462: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   465: aload #7
/*     */     //   467: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   470: ldc 'cnt1'
/*     */     //   472: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   475: ldc2_w 15.0
/*     */     //   478: dcmpg
/*     */     //   479: ifge -> 1328
/*     */     //   482: aload #7
/*     */     //   484: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   487: ifeq -> 544
/*     */     //   490: aload #7
/*     */     //   492: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   495: astore #25
/*     */     //   497: aload #25
/*     */     //   499: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   502: invokevirtual m_5776_ : ()Z
/*     */     //   505: ifne -> 544
/*     */     //   508: aload #25
/*     */     //   510: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   513: dup
/*     */     //   514: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   517: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   520: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   523: aload #7
/*     */     //   525: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   528: ldc 'COOLDOWN_TICKS'
/*     */     //   530: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   533: d2i
/*     */     //   534: iconst_0
/*     */     //   535: iconst_0
/*     */     //   536: iconst_0
/*     */     //   537: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   540: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   543: pop
/*     */     //   544: aload_0
/*     */     //   545: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   548: ifeq -> 585
/*     */     //   551: aload_0
/*     */     //   552: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   555: astore #25
/*     */     //   557: aload #25
/*     */     //   559: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   562: dload #8
/*     */     //   564: dload #10
/*     */     //   566: dload #12
/*     */     //   568: iconst_1
/*     */     //   569: ldc2_w 0.1
/*     */     //   572: ldc2_w 0.1
/*     */     //   575: ldc2_w 0.1
/*     */     //   578: ldc2_w 0.05
/*     */     //   581: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   584: pop
/*     */     //   585: aload #7
/*     */     //   587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   590: ldc 'cnt1'
/*     */     //   592: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   595: ldc2_w 13.0
/*     */     //   598: dcmpl
/*     */     //   599: iflt -> 1108
/*     */     //   602: aload #7
/*     */     //   604: instanceof net/minecraft/world/entity/Mob
/*     */     //   607: ifeq -> 625
/*     */     //   610: aload #7
/*     */     //   612: checkcast net/minecraft/world/entity/Mob
/*     */     //   615: astore #25
/*     */     //   617: aload #25
/*     */     //   619: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   622: goto -> 626
/*     */     //   625: aconst_null
/*     */     //   626: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   629: ifeq -> 840
/*     */     //   632: aload #7
/*     */     //   634: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   637: ldc 'PRESS_Z'
/*     */     //   639: iconst_0
/*     */     //   640: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   643: aload #7
/*     */     //   645: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   648: ldc2_w 8.0
/*     */     //   651: dcmpl
/*     */     //   652: ifle -> 812
/*     */     //   655: aload #7
/*     */     //   657: instanceof net/minecraft/world/entity/Mob
/*     */     //   660: ifeq -> 678
/*     */     //   663: aload #7
/*     */     //   665: checkcast net/minecraft/world/entity/Mob
/*     */     //   668: astore #26
/*     */     //   670: aload #26
/*     */     //   672: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   675: goto -> 679
/*     */     //   678: aconst_null
/*     */     //   679: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   682: ldc 'skill'
/*     */     //   684: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   687: dconst_0
/*     */     //   688: dcmpl
/*     */     //   689: ifeq -> 801
/*     */     //   692: aload #7
/*     */     //   694: instanceof net/minecraft/world/entity/Mob
/*     */     //   697: ifeq -> 715
/*     */     //   700: aload #7
/*     */     //   702: checkcast net/minecraft/world/entity/Mob
/*     */     //   705: astore #27
/*     */     //   707: aload #27
/*     */     //   709: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   712: goto -> 716
/*     */     //   715: aconst_null
/*     */     //   716: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   719: ldc 'skill'
/*     */     //   721: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   724: dconst_0
/*     */     //   725: dcmpl
/*     */     //   726: ifeq -> 764
/*     */     //   729: aload #7
/*     */     //   731: instanceof net/minecraft/world/entity/Mob
/*     */     //   734: ifeq -> 752
/*     */     //   737: aload #7
/*     */     //   739: checkcast net/minecraft/world/entity/Mob
/*     */     //   742: astore #28
/*     */     //   744: aload #28
/*     */     //   746: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   749: goto -> 753
/*     */     //   752: aconst_null
/*     */     //   753: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   756: ldc 'attack'
/*     */     //   758: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   761: ifne -> 801
/*     */     //   764: aload #7
/*     */     //   766: instanceof net/minecraft/world/entity/Mob
/*     */     //   769: ifeq -> 787
/*     */     //   772: aload #7
/*     */     //   774: checkcast net/minecraft/world/entity/Mob
/*     */     //   777: astore #29
/*     */     //   779: aload #29
/*     */     //   781: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   784: goto -> 788
/*     */     //   787: aconst_null
/*     */     //   788: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   791: ldc 'Damage'
/*     */     //   793: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   796: dconst_0
/*     */     //   797: dcmpl
/*     */     //   798: ifne -> 812
/*     */     //   801: aload #7
/*     */     //   803: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   806: ldc 'PRESS_Z'
/*     */     //   808: iconst_1
/*     */     //   809: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   812: aload #7
/*     */     //   814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   817: ldc 'cnt5'
/*     */     //   819: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   822: ldc2_w 5.0
/*     */     //   825: dcmpl
/*     */     //   826: iflt -> 840
/*     */     //   829: aload #7
/*     */     //   831: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   834: ldc 'PRESS_Z'
/*     */     //   836: iconst_0
/*     */     //   837: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   840: aload #7
/*     */     //   842: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   845: ldc 'PRESS_Z'
/*     */     //   847: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   850: ifeq -> 1108
/*     */     //   853: aload #7
/*     */     //   855: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   858: ldc 'cnt1'
/*     */     //   860: aload #7
/*     */     //   862: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   865: ldc 'cnt1'
/*     */     //   867: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   870: ldc2_w 13.0
/*     */     //   873: invokestatic min : (DD)D
/*     */     //   876: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   879: aload #7
/*     */     //   881: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   884: ldc 'cnt5'
/*     */     //   886: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   889: ldc2_w 5.0
/*     */     //   892: dcmpl
/*     */     //   893: ifle -> 950
/*     */     //   896: aload_0
/*     */     //   897: instanceof net/minecraft/world/level/Level
/*     */     //   900: ifeq -> 934
/*     */     //   903: aload_0
/*     */     //   904: checkcast net/minecraft/world/level/Level
/*     */     //   907: astore #25
/*     */     //   909: aload #25
/*     */     //   911: invokevirtual m_5776_ : ()Z
/*     */     //   914: ifne -> 934
/*     */     //   917: aload #25
/*     */     //   919: aconst_null
/*     */     //   920: dload #8
/*     */     //   922: dload #10
/*     */     //   924: dload #12
/*     */     //   926: fconst_0
/*     */     //   927: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   930: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   933: pop
/*     */     //   934: aload #7
/*     */     //   936: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   939: ldc 'cnt5'
/*     */     //   941: ldc2_w 5.0
/*     */     //   944: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   947: goto -> 1108
/*     */     //   950: aload #7
/*     */     //   952: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   955: ldc 'cnt5'
/*     */     //   957: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   960: ldc2_w 5.0
/*     */     //   963: dcmpl
/*     */     //   964: ifne -> 983
/*     */     //   967: aload #7
/*     */     //   969: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   972: ldc 'cnt5'
/*     */     //   974: ldc2_w 5.0
/*     */     //   977: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   980: goto -> 1108
/*     */     //   983: aload #7
/*     */     //   985: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   988: ldc 'cnt5'
/*     */     //   990: aload #7
/*     */     //   992: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   995: ldc 'cnt5'
/*     */     //   997: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1000: ldc2_w 0.1
/*     */     //   1003: dadd
/*     */     //   1004: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1007: aload #7
/*     */     //   1009: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1012: ldc 'cnt5'
/*     */     //   1014: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1017: ldc2_w 5.0
/*     */     //   1020: dcmpl
/*     */     //   1021: ifne -> 1048
/*     */     //   1024: aload #7
/*     */     //   1026: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1029: ldc 'cnt5'
/*     */     //   1031: aload #7
/*     */     //   1033: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1036: ldc 'cnt5'
/*     */     //   1038: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1041: ldc2_w 0.01
/*     */     //   1044: dadd
/*     */     //   1045: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1048: aload #7
/*     */     //   1050: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1053: ifeq -> 1108
/*     */     //   1056: aload #7
/*     */     //   1058: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   1061: aconst_null
/*     */     //   1062: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   1065: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1068: dup
/*     */     //   1069: invokespecial <init> : ()V
/*     */     //   1072: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   1075: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1078: getfield PlayerCursePowerChange : D
/*     */     //   1081: ldc2_w 2.0
/*     */     //   1084: dsub
/*     */     //   1085: dstore #25
/*     */     //   1087: aload #7
/*     */     //   1089: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   1092: aconst_null
/*     */     //   1093: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   1096: dload #25
/*     */     //   1098: aload #7
/*     */     //   1100: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   1105: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   1108: aload #7
/*     */     //   1110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1113: ldc 'cnt5'
/*     */     //   1115: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1118: ldc2_w 5.0
/*     */     //   1121: dcmpl
/*     */     //   1122: iflt -> 1135
/*     */     //   1125: aload_0
/*     */     //   1126: aload #7
/*     */     //   1128: dconst_1
/*     */     //   1129: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
/*     */     //   1132: goto -> 1142
/*     */     //   1135: aload_0
/*     */     //   1136: aload #7
/*     */     //   1138: dconst_0
/*     */     //   1139: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
/*     */     //   1142: aload #7
/*     */     //   1144: instanceof net/minecraft/world/entity/Mob
/*     */     //   1147: ifeq -> 1165
/*     */     //   1150: aload #7
/*     */     //   1152: checkcast net/minecraft/world/entity/Mob
/*     */     //   1155: astore #25
/*     */     //   1157: aload #25
/*     */     //   1159: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1162: goto -> 1166
/*     */     //   1165: aconst_null
/*     */     //   1166: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1169: ifeq -> 1687
/*     */     //   1172: aload #7
/*     */     //   1174: instanceof net/minecraft/world/entity/Mob
/*     */     //   1177: ifeq -> 1195
/*     */     //   1180: aload #7
/*     */     //   1182: checkcast net/minecraft/world/entity/Mob
/*     */     //   1185: astore #26
/*     */     //   1187: aload #26
/*     */     //   1189: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1192: goto -> 1196
/*     */     //   1195: aconst_null
/*     */     //   1196: invokevirtual m_20185_ : ()D
/*     */     //   1199: aload #7
/*     */     //   1201: instanceof net/minecraft/world/entity/Mob
/*     */     //   1204: ifeq -> 1222
/*     */     //   1207: aload #7
/*     */     //   1209: checkcast net/minecraft/world/entity/Mob
/*     */     //   1212: astore #27
/*     */     //   1214: aload #27
/*     */     //   1216: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1219: goto -> 1223
/*     */     //   1222: aconst_null
/*     */     //   1223: invokevirtual m_20186_ : ()D
/*     */     //   1226: aload #7
/*     */     //   1228: instanceof net/minecraft/world/entity/Mob
/*     */     //   1231: ifeq -> 1249
/*     */     //   1234: aload #7
/*     */     //   1236: checkcast net/minecraft/world/entity/Mob
/*     */     //   1239: astore #26
/*     */     //   1241: aload #26
/*     */     //   1243: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1246: goto -> 1250
/*     */     //   1249: aconst_null
/*     */     //   1250: invokevirtual m_20206_ : ()F
/*     */     //   1253: f2d
/*     */     //   1254: ldc2_w 0.5
/*     */     //   1257: dmul
/*     */     //   1258: dadd
/*     */     //   1259: aload #7
/*     */     //   1261: instanceof net/minecraft/world/entity/Mob
/*     */     //   1264: ifeq -> 1282
/*     */     //   1267: aload #7
/*     */     //   1269: checkcast net/minecraft/world/entity/Mob
/*     */     //   1272: astore #26
/*     */     //   1274: aload #26
/*     */     //   1276: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1279: goto -> 1283
/*     */     //   1282: aconst_null
/*     */     //   1283: invokevirtual m_20189_ : ()D
/*     */     //   1286: aload #7
/*     */     //   1288: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   1291: aload #7
/*     */     //   1293: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1296: ldc_w 'yaw'
/*     */     //   1299: aload #7
/*     */     //   1301: invokevirtual m_146908_ : ()F
/*     */     //   1304: f2d
/*     */     //   1305: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1308: aload #7
/*     */     //   1310: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1313: ldc_w 'pitch'
/*     */     //   1316: aload #7
/*     */     //   1318: invokevirtual m_146909_ : ()F
/*     */     //   1321: f2d
/*     */     //   1322: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1325: goto -> 1687
/*     */     //   1328: aload #7
/*     */     //   1330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1333: ldc 'cnt1'
/*     */     //   1335: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1338: ldc2_w 15.0
/*     */     //   1341: ldc2_w 20.0
/*     */     //   1344: dload #22
/*     */     //   1346: dmul
/*     */     //   1347: dadd
/*     */     //   1348: dcmpg
/*     */     //   1349: ifge -> 1652
/*     */     //   1352: aload_0
/*     */     //   1353: instanceof net/minecraft/world/level/Level
/*     */     //   1356: ifeq -> 1451
/*     */     //   1359: aload_0
/*     */     //   1360: checkcast net/minecraft/world/level/Level
/*     */     //   1363: astore #25
/*     */     //   1365: aload #25
/*     */     //   1367: invokevirtual m_5776_ : ()Z
/*     */     //   1370: ifne -> 1415
/*     */     //   1373: aload #25
/*     */     //   1375: aconst_null
/*     */     //   1376: dload_1
/*     */     //   1377: dload_3
/*     */     //   1378: dload #5
/*     */     //   1380: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   1383: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1386: new net/minecraft/resources/ResourceLocation
/*     */     //   1389: dup
/*     */     //   1390: ldc_w 'entity.spider.step'
/*     */     //   1393: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1396: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1401: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1404: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1407: fconst_1
/*     */     //   1408: fconst_1
/*     */     //   1409: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   1412: goto -> 1451
/*     */     //   1415: aload #25
/*     */     //   1417: dload_1
/*     */     //   1418: dload_3
/*     */     //   1419: dload #5
/*     */     //   1421: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1424: new net/minecraft/resources/ResourceLocation
/*     */     //   1427: dup
/*     */     //   1428: ldc_w 'entity.spider.step'
/*     */     //   1431: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1434: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1439: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1442: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1445: fconst_1
/*     */     //   1446: fconst_1
/*     */     //   1447: iconst_0
/*     */     //   1448: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   1451: aload #7
/*     */     //   1453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1456: ldc 'Damage'
/*     */     //   1458: ldc2_w 1.5
/*     */     //   1461: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1464: aload #7
/*     */     //   1466: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1469: aload #7
/*     */     //   1471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1474: ldc 'Damage'
/*     */     //   1476: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1479: dstore #20
/*     */     //   1481: aload #7
/*     */     //   1483: astore #25
/*     */     //   1485: aload #25
/*     */     //   1487: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1490: astore #26
/*     */     //   1492: aload #26
/*     */     //   1494: invokevirtual m_5776_ : ()Z
/*     */     //   1497: ifne -> 1598
/*     */     //   1500: new net/mcreator/jujutsucraft/procedures/Cockroach3Procedure$1
/*     */     //   1503: dup
/*     */     //   1504: invokespecial <init> : ()V
/*     */     //   1507: aload #26
/*     */     //   1509: aload #7
/*     */     //   1511: dload #20
/*     */     //   1513: d2f
/*     */     //   1514: iconst_1
/*     */     //   1515: bipush #100
/*     */     //   1517: invokevirtual getArrow : (Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;FIB)Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1520: astore #27
/*     */     //   1522: aload #27
/*     */     //   1524: aload #25
/*     */     //   1526: invokevirtual m_20185_ : ()D
/*     */     //   1529: aload #25
/*     */     //   1531: invokevirtual m_20188_ : ()D
/*     */     //   1534: ldc2_w 0.1
/*     */     //   1537: dsub
/*     */     //   1538: aload #25
/*     */     //   1540: invokevirtual m_20189_ : ()D
/*     */     //   1543: invokevirtual m_6034_ : (DDD)V
/*     */     //   1546: aload #27
/*     */     //   1548: aload #25
/*     */     //   1550: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1553: getfield f_82479_ : D
/*     */     //   1556: aload #25
/*     */     //   1558: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1561: getfield f_82480_ : D
/*     */     //   1564: aload #25
/*     */     //   1566: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1569: getfield f_82481_ : D
/*     */     //   1572: ldc2_w 2.0
/*     */     //   1575: invokestatic random : ()D
/*     */     //   1578: ldc2_w 0.2
/*     */     //   1581: dmul
/*     */     //   1582: dadd
/*     */     //   1583: d2f
/*     */     //   1584: ldc_w 15.0
/*     */     //   1587: invokevirtual m_6686_ : (DDDFF)V
/*     */     //   1590: aload #26
/*     */     //   1592: aload #27
/*     */     //   1594: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1597: pop
/*     */     //   1598: aload #7
/*     */     //   1600: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1603: ldc 'Damage'
/*     */     //   1605: ldc2_w 15.0
/*     */     //   1608: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1611: aload #7
/*     */     //   1613: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1616: ldc_w 'Range'
/*     */     //   1619: ldc2_w 5.0
/*     */     //   1622: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1625: aload #7
/*     */     //   1627: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1630: ldc_w 'knockback'
/*     */     //   1633: dconst_1
/*     */     //   1634: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1637: aload_0
/*     */     //   1638: dload #8
/*     */     //   1640: dload #10
/*     */     //   1642: dload #12
/*     */     //   1644: aload #7
/*     */     //   1646: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   1649: goto -> 1687
/*     */     //   1652: aload #7
/*     */     //   1654: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1657: ldc 'cnt1'
/*     */     //   1659: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1662: ldc2_w 20.0
/*     */     //   1665: ldc2_w 20.0
/*     */     //   1668: dload #22
/*     */     //   1670: dmul
/*     */     //   1671: dadd
/*     */     //   1672: dcmpl
/*     */     //   1673: ifle -> 1687
/*     */     //   1676: aload #7
/*     */     //   1678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1681: ldc 'skill'
/*     */     //   1683: dconst_0
/*     */     //   1684: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1687: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #29	-> 0
/*     */     //   #30	-> 5
/*     */     //   #31	-> 6
/*     */     //   #32	-> 9
/*     */     //   #33	-> 12
/*     */     //   #34	-> 15
/*     */     //   #35	-> 18
/*     */     //   #36	-> 21
/*     */     //   #37	-> 24
/*     */     //   #38	-> 27
/*     */     //   #39	-> 30
/*     */     //   #40	-> 33
/*     */     //   #41	-> 55
/*     */     //   #42	-> 85
/*     */     //   #43	-> 112
/*     */     //   #44	-> 172
/*     */     //   #42	-> 201
/*     */     //   #46	-> 204
/*     */     //   #47	-> 230
/*     */     //   #48	-> 251
/*     */     //   #49	-> 265
/*     */     //   #50	-> 276
/*     */     //   #51	-> 304
/*     */     //   #52	-> 341
/*     */     //   #53	-> 369
/*     */     //   #54	-> 387
/*     */     //   #55	-> 404
/*     */     //   #56	-> 439
/*     */     //   #57	-> 459
/*     */     //   #59	-> 465
/*     */     //   #60	-> 482
/*     */     //   #61	-> 508
/*     */     //   #62	-> 544
/*     */     //   #63	-> 557
/*     */     //   #64	-> 585
/*     */     //   #65	-> 602
/*     */     //   #66	-> 632
/*     */     //   #67	-> 643
/*     */     //   #68	-> 655
/*     */     //   #69	-> 692
/*     */     //   #70	-> 729
/*     */     //   #71	-> 764
/*     */     //   #72	-> 801
/*     */     //   #75	-> 812
/*     */     //   #76	-> 829
/*     */     //   #79	-> 840
/*     */     //   #80	-> 853
/*     */     //   #81	-> 879
/*     */     //   #82	-> 896
/*     */     //   #83	-> 917
/*     */     //   #84	-> 934
/*     */     //   #85	-> 950
/*     */     //   #86	-> 967
/*     */     //   #88	-> 983
/*     */     //   #89	-> 1007
/*     */     //   #90	-> 1024
/*     */     //   #92	-> 1048
/*     */     //   #94	-> 1056
/*     */     //   #95	-> 1087
/*     */     //   #104	-> 1108
/*     */     //   #105	-> 1125
/*     */     //   #107	-> 1135
/*     */     //   #109	-> 1142
/*     */     //   #110	-> 1172
/*     */     //   #111	-> 1199
/*     */     //   #112	-> 1259
/*     */     //   #110	-> 1288
/*     */     //   #113	-> 1291
/*     */     //   #114	-> 1308
/*     */     //   #116	-> 1328
/*     */     //   #117	-> 1352
/*     */     //   #118	-> 1365
/*     */     //   #119	-> 1373
/*     */     //   #121	-> 1415
/*     */     //   #124	-> 1451
/*     */     //   #125	-> 1464
/*     */     //   #126	-> 1469
/*     */     //   #128	-> 1481
/*     */     //   #129	-> 1485
/*     */     //   #130	-> 1492
/*     */     //   #131	-> 1500
/*     */     //   #141	-> 1517
/*     */     //   #142	-> 1522
/*     */     //   #143	-> 1546
/*     */     //   #144	-> 1590
/*     */     //   #147	-> 1598
/*     */     //   #148	-> 1611
/*     */     //   #149	-> 1625
/*     */     //   #150	-> 1637
/*     */     //   #151	-> 1652
/*     */     //   #152	-> 1676
/*     */     //   #154	-> 1687
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   70	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   100	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   127	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   154	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   187	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   219	32	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   419	40	25	_livingEntity24	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   497	47	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   557	28	25	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   617	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   670	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   707	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   744	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   779	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   909	25	25	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1087	21	25	_setval	D
/*     */     //   1157	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1187	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1214	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1241	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1274	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1365	86	25	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1522	76	27	_entityToSpawn	Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1485	113	25	_shootFrom	Lnet/minecraft/world/entity/Entity;
/*     */     //   1492	106	26	projectileLevel	Lnet/minecraft/world/level/Level;
/*     */     //   0	1688	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	1688	1	x	D
/*     */     //   0	1688	3	y	D
/*     */     //   0	1688	5	z	D
/*     */     //   0	1688	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   9	1679	8	x_pos	D
/*     */     //   12	1676	10	y_pos	D
/*     */     //   15	1673	12	z_pos	D
/*     */     //   18	1670	14	HP	D
/*     */     //   21	1667	16	pitch	D
/*     */     //   24	1664	18	yaw	D
/*     */     //   27	1661	20	damage	D
/*     */     //   30	1658	22	CNT6	D
/*     */     //   33	1655	24	flame	Z
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Cockroach3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */