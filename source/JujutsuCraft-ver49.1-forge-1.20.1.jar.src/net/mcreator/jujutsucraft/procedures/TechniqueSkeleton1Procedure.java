/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.BulletSkeletonProjectileEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class TechniqueSkeleton1Procedure {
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
/*     */     //   41: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   44: ldc 'cnt1'
/*     */     //   46: aload #7
/*     */     //   48: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   51: ldc 'cnt1'
/*     */     //   53: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   56: dconst_1
/*     */     //   57: dadd
/*     */     //   58: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   61: aload #7
/*     */     //   63: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   66: ifeq -> 108
/*     */     //   69: aload #7
/*     */     //   71: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   74: astore #28
/*     */     //   76: aload #28
/*     */     //   78: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   81: invokevirtual m_5776_ : ()Z
/*     */     //   84: ifne -> 108
/*     */     //   87: aload #28
/*     */     //   89: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   92: dup
/*     */     //   93: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   96: bipush #10
/*     */     //   98: iconst_5
/*     */     //   99: iconst_0
/*     */     //   100: iconst_0
/*     */     //   101: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   104: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   107: pop
/*     */     //   108: aload #7
/*     */     //   110: instanceof net/minecraft/world/entity/Mob
/*     */     //   113: ifeq -> 131
/*     */     //   116: aload #7
/*     */     //   118: checkcast net/minecraft/world/entity/Mob
/*     */     //   121: astore #28
/*     */     //   123: aload #28
/*     */     //   125: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   128: goto -> 132
/*     */     //   131: aconst_null
/*     */     //   132: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   135: ifeq -> 346
/*     */     //   138: aload #7
/*     */     //   140: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   143: ldc 'PRESS_Z'
/*     */     //   145: iconst_0
/*     */     //   146: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   149: aload #7
/*     */     //   151: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   154: ldc2_w 6.0
/*     */     //   157: dcmpl
/*     */     //   158: ifle -> 318
/*     */     //   161: aload #7
/*     */     //   163: instanceof net/minecraft/world/entity/Mob
/*     */     //   166: ifeq -> 184
/*     */     //   169: aload #7
/*     */     //   171: checkcast net/minecraft/world/entity/Mob
/*     */     //   174: astore #29
/*     */     //   176: aload #29
/*     */     //   178: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   181: goto -> 185
/*     */     //   184: aconst_null
/*     */     //   185: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   188: ldc 'skill'
/*     */     //   190: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   193: dconst_0
/*     */     //   194: dcmpl
/*     */     //   195: ifeq -> 307
/*     */     //   198: aload #7
/*     */     //   200: instanceof net/minecraft/world/entity/Mob
/*     */     //   203: ifeq -> 221
/*     */     //   206: aload #7
/*     */     //   208: checkcast net/minecraft/world/entity/Mob
/*     */     //   211: astore #30
/*     */     //   213: aload #30
/*     */     //   215: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   218: goto -> 222
/*     */     //   221: aconst_null
/*     */     //   222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   225: ldc 'skill'
/*     */     //   227: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   230: dconst_0
/*     */     //   231: dcmpl
/*     */     //   232: ifeq -> 270
/*     */     //   235: aload #7
/*     */     //   237: instanceof net/minecraft/world/entity/Mob
/*     */     //   240: ifeq -> 258
/*     */     //   243: aload #7
/*     */     //   245: checkcast net/minecraft/world/entity/Mob
/*     */     //   248: astore #31
/*     */     //   250: aload #31
/*     */     //   252: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   255: goto -> 259
/*     */     //   258: aconst_null
/*     */     //   259: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   262: ldc 'attack'
/*     */     //   264: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   267: ifne -> 307
/*     */     //   270: aload #7
/*     */     //   272: instanceof net/minecraft/world/entity/Mob
/*     */     //   275: ifeq -> 293
/*     */     //   278: aload #7
/*     */     //   280: checkcast net/minecraft/world/entity/Mob
/*     */     //   283: astore #32
/*     */     //   285: aload #32
/*     */     //   287: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   290: goto -> 294
/*     */     //   293: aconst_null
/*     */     //   294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   297: ldc 'Damage'
/*     */     //   299: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   302: dconst_0
/*     */     //   303: dcmpl
/*     */     //   304: ifne -> 318
/*     */     //   307: aload #7
/*     */     //   309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   312: ldc 'PRESS_Z'
/*     */     //   314: iconst_1
/*     */     //   315: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   318: aload #7
/*     */     //   320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   323: ldc 'cnt3'
/*     */     //   325: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   328: ldc2_w 15.0
/*     */     //   331: dcmpl
/*     */     //   332: iflt -> 346
/*     */     //   335: aload #7
/*     */     //   337: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   340: ldc 'PRESS_Z'
/*     */     //   342: iconst_0
/*     */     //   343: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   346: aload #7
/*     */     //   348: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   351: ldc 'PRESS_Z'
/*     */     //   353: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   356: ifeq -> 544
/*     */     //   359: aload #7
/*     */     //   361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   364: ldc 'cnt3'
/*     */     //   366: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   369: ldc2_w 15.0
/*     */     //   372: dcmpg
/*     */     //   373: ifge -> 544
/*     */     //   376: aload #7
/*     */     //   378: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   381: ifeq -> 438
/*     */     //   384: aload #7
/*     */     //   386: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   389: astore #28
/*     */     //   391: aload #28
/*     */     //   393: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   396: invokevirtual m_5776_ : ()Z
/*     */     //   399: ifne -> 438
/*     */     //   402: aload #28
/*     */     //   404: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   407: dup
/*     */     //   408: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   411: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   414: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   417: aload #7
/*     */     //   419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   422: ldc 'COOLDOWN_TICKS'
/*     */     //   424: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   427: d2i
/*     */     //   428: iconst_0
/*     */     //   429: iconst_0
/*     */     //   430: iconst_0
/*     */     //   431: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   434: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   437: pop
/*     */     //   438: aload #7
/*     */     //   440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   443: ldc 'cnt2'
/*     */     //   445: aload #7
/*     */     //   447: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   450: ldc 'cnt2'
/*     */     //   452: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   455: ldc2_w 3.0
/*     */     //   458: invokestatic min : (DD)D
/*     */     //   461: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   464: aload #7
/*     */     //   466: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   469: ldc 'cnt3'
/*     */     //   471: aload #7
/*     */     //   473: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   476: ldc 'cnt3'
/*     */     //   478: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   481: dconst_1
/*     */     //   482: dadd
/*     */     //   483: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   486: aload #7
/*     */     //   488: instanceof net/minecraft/world/entity/player/Player
/*     */     //   491: ifeq -> 544
/*     */     //   494: aload #7
/*     */     //   496: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   499: aconst_null
/*     */     //   500: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   503: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   506: dup
/*     */     //   507: invokespecial <init> : ()V
/*     */     //   510: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   513: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   516: getfield PlayerCursePowerChange : D
/*     */     //   519: dconst_1
/*     */     //   520: dsub
/*     */     //   521: dstore #28
/*     */     //   523: aload #7
/*     */     //   525: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   528: aconst_null
/*     */     //   529: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   532: dload #28
/*     */     //   534: aload #7
/*     */     //   536: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   541: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   544: aload #7
/*     */     //   546: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   549: ldc 'cnt2'
/*     */     //   551: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   554: ldc2_w 3.0
/*     */     //   557: dcmpg
/*     */     //   558: ifgt -> 1355
/*     */     //   561: aload #7
/*     */     //   563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   566: ldc 'cnt2'
/*     */     //   568: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   571: dconst_1
/*     */     //   572: dcmpl
/*     */     //   573: ifne -> 637
/*     */     //   576: aload #7
/*     */     //   578: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   581: ifeq -> 631
/*     */     //   584: aload #7
/*     */     //   586: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   589: astore #28
/*     */     //   591: aload #28
/*     */     //   593: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   596: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   599: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   602: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   605: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   608: ifeq -> 631
/*     */     //   611: aload #28
/*     */     //   613: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   616: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   619: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   622: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   625: ldc2_w 4.0
/*     */     //   628: invokevirtual m_22100_ : (D)V
/*     */     //   631: aload_0
/*     */     //   632: aload #7
/*     */     //   634: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   637: aload #7
/*     */     //   639: instanceof net/minecraft/world/entity/Mob
/*     */     //   642: ifeq -> 660
/*     */     //   645: aload #7
/*     */     //   647: checkcast net/minecraft/world/entity/Mob
/*     */     //   650: astore #28
/*     */     //   652: aload #28
/*     */     //   654: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   657: goto -> 661
/*     */     //   660: aconst_null
/*     */     //   661: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   664: ifeq -> 798
/*     */     //   667: aload #7
/*     */     //   669: instanceof net/minecraft/world/entity/Mob
/*     */     //   672: ifeq -> 690
/*     */     //   675: aload #7
/*     */     //   677: checkcast net/minecraft/world/entity/Mob
/*     */     //   680: astore #29
/*     */     //   682: aload #29
/*     */     //   684: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   687: goto -> 691
/*     */     //   690: aconst_null
/*     */     //   691: invokevirtual m_20185_ : ()D
/*     */     //   694: dstore #10
/*     */     //   696: aload #7
/*     */     //   698: instanceof net/minecraft/world/entity/Mob
/*     */     //   701: ifeq -> 719
/*     */     //   704: aload #7
/*     */     //   706: checkcast net/minecraft/world/entity/Mob
/*     */     //   709: astore #30
/*     */     //   711: aload #30
/*     */     //   713: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   716: goto -> 720
/*     */     //   719: aconst_null
/*     */     //   720: invokevirtual m_20186_ : ()D
/*     */     //   723: aload #7
/*     */     //   725: instanceof net/minecraft/world/entity/Mob
/*     */     //   728: ifeq -> 746
/*     */     //   731: aload #7
/*     */     //   733: checkcast net/minecraft/world/entity/Mob
/*     */     //   736: astore #29
/*     */     //   738: aload #29
/*     */     //   740: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   743: goto -> 747
/*     */     //   746: aconst_null
/*     */     //   747: invokevirtual m_20206_ : ()F
/*     */     //   750: f2d
/*     */     //   751: ldc2_w 0.5
/*     */     //   754: dmul
/*     */     //   755: dadd
/*     */     //   756: dstore #12
/*     */     //   758: aload #7
/*     */     //   760: instanceof net/minecraft/world/entity/Mob
/*     */     //   763: ifeq -> 781
/*     */     //   766: aload #7
/*     */     //   768: checkcast net/minecraft/world/entity/Mob
/*     */     //   771: astore #29
/*     */     //   773: aload #29
/*     */     //   775: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   778: goto -> 782
/*     */     //   781: aconst_null
/*     */     //   782: invokevirtual m_20189_ : ()D
/*     */     //   785: dstore #14
/*     */     //   787: dload #10
/*     */     //   789: dload #12
/*     */     //   791: dload #14
/*     */     //   793: aload #7
/*     */     //   795: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   798: aload #7
/*     */     //   800: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   803: ldc 'cnt1'
/*     */     //   805: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   808: dconst_0
/*     */     //   809: dcmpl
/*     */     //   810: ifle -> 1383
/*     */     //   813: new net/minecraft/world/phys/Vec3
/*     */     //   816: dup
/*     */     //   817: dload_1
/*     */     //   818: dload_3
/*     */     //   819: dload #5
/*     */     //   821: invokespecial <init> : (DDD)V
/*     */     //   824: astore #28
/*     */     //   826: aload_0
/*     */     //   827: ldc net/minecraft/world/entity/Entity
/*     */     //   829: new net/minecraft/world/phys/AABB
/*     */     //   832: dup
/*     */     //   833: aload #28
/*     */     //   835: aload #28
/*     */     //   837: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   840: ldc2_w 8.0
/*     */     //   843: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*     */     //   846: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   851: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   856: astore #29
/*     */     //   858: aload #29
/*     */     //   860: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   865: astore #30
/*     */     //   867: aload #30
/*     */     //   869: invokeinterface hasNext : ()Z
/*     */     //   874: ifeq -> 957
/*     */     //   877: aload #30
/*     */     //   879: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   884: checkcast net/minecraft/world/entity/Entity
/*     */     //   887: astore #31
/*     */     //   889: aload #7
/*     */     //   891: aload #31
/*     */     //   893: if_acmpeq -> 954
/*     */     //   896: aload_0
/*     */     //   897: aload #7
/*     */     //   899: aload #31
/*     */     //   901: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   904: ifeq -> 954
/*     */     //   907: aload #31
/*     */     //   909: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   912: ifeq -> 954
/*     */     //   915: aload #31
/*     */     //   917: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   920: astore #32
/*     */     //   922: aload #32
/*     */     //   924: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   927: invokevirtual m_5776_ : ()Z
/*     */     //   930: ifne -> 954
/*     */     //   933: aload #32
/*     */     //   935: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   938: dup
/*     */     //   939: getstatic net/minecraft/world/effect/MobEffects.f_19620_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   942: bipush #20
/*     */     //   944: iconst_4
/*     */     //   945: iconst_0
/*     */     //   946: iconst_0
/*     */     //   947: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   950: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   953: pop
/*     */     //   954: goto -> 867
/*     */     //   957: aload #7
/*     */     //   959: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   962: ldc 'cnt1'
/*     */     //   964: ldc2_w -2.0
/*     */     //   967: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   970: aload #7
/*     */     //   972: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   975: ldc 'cnt2'
/*     */     //   977: aload #7
/*     */     //   979: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   982: ldc 'cnt2'
/*     */     //   984: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   987: dconst_1
/*     */     //   988: dadd
/*     */     //   989: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   992: aload #7
/*     */     //   994: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   997: ldc 'Damage'
/*     */     //   999: ldc2_w 10.0
/*     */     //   1002: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1005: aload #7
/*     */     //   1007: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1010: aload #7
/*     */     //   1012: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1015: ldc 'Damage'
/*     */     //   1017: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1020: dstore #24
/*     */     //   1022: aload #7
/*     */     //   1024: invokevirtual m_146908_ : ()F
/*     */     //   1027: f2d
/*     */     //   1028: dstore #16
/*     */     //   1030: aload #7
/*     */     //   1032: invokevirtual m_146909_ : ()F
/*     */     //   1035: f2d
/*     */     //   1036: dstore #18
/*     */     //   1038: invokestatic random : ()D
/*     */     //   1041: ldc2_w 360.0
/*     */     //   1044: dmul
/*     */     //   1045: ldc2_w 180.0
/*     */     //   1048: dsub
/*     */     //   1049: dstore #20
/*     */     //   1051: invokestatic random : ()D
/*     */     //   1054: ldc2_w -22.5
/*     */     //   1057: dmul
/*     */     //   1058: dstore #22
/*     */     //   1060: aload #7
/*     */     //   1062: astore #28
/*     */     //   1064: aload #28
/*     */     //   1066: dload #20
/*     */     //   1068: d2f
/*     */     //   1069: invokevirtual m_146922_ : (F)V
/*     */     //   1072: aload #28
/*     */     //   1074: dload #22
/*     */     //   1076: d2f
/*     */     //   1077: invokevirtual m_146926_ : (F)V
/*     */     //   1080: aload #28
/*     */     //   1082: aload #28
/*     */     //   1084: invokevirtual m_146908_ : ()F
/*     */     //   1087: invokevirtual m_5618_ : (F)V
/*     */     //   1090: aload #28
/*     */     //   1092: aload #28
/*     */     //   1094: invokevirtual m_146908_ : ()F
/*     */     //   1097: invokevirtual m_5616_ : (F)V
/*     */     //   1100: aload #28
/*     */     //   1102: aload #28
/*     */     //   1104: invokevirtual m_146908_ : ()F
/*     */     //   1107: putfield f_19859_ : F
/*     */     //   1110: aload #28
/*     */     //   1112: aload #28
/*     */     //   1114: invokevirtual m_146909_ : ()F
/*     */     //   1117: putfield f_19860_ : F
/*     */     //   1120: aload #28
/*     */     //   1122: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1125: ifeq -> 1155
/*     */     //   1128: aload #28
/*     */     //   1130: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1133: astore #29
/*     */     //   1135: aload #29
/*     */     //   1137: aload #29
/*     */     //   1139: invokevirtual m_146908_ : ()F
/*     */     //   1142: putfield f_20884_ : F
/*     */     //   1145: aload #29
/*     */     //   1147: aload #29
/*     */     //   1149: invokevirtual m_146908_ : ()F
/*     */     //   1152: putfield f_20886_ : F
/*     */     //   1155: aload #7
/*     */     //   1157: astore #28
/*     */     //   1159: aload #28
/*     */     //   1161: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1164: astore #29
/*     */     //   1166: aload #29
/*     */     //   1168: invokevirtual m_5776_ : ()Z
/*     */     //   1171: ifne -> 1257
/*     */     //   1174: new net/mcreator/jujutsucraft/procedures/TechniqueSkeleton1Procedure$1
/*     */     //   1177: dup
/*     */     //   1178: invokespecial <init> : ()V
/*     */     //   1181: aload #29
/*     */     //   1183: aload #7
/*     */     //   1185: dload #24
/*     */     //   1187: d2f
/*     */     //   1188: iconst_0
/*     */     //   1189: invokevirtual getArrow : (Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;FI)Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1192: astore #30
/*     */     //   1194: aload #30
/*     */     //   1196: aload #28
/*     */     //   1198: invokevirtual m_20185_ : ()D
/*     */     //   1201: aload #28
/*     */     //   1203: invokevirtual m_20188_ : ()D
/*     */     //   1206: ldc2_w 0.1
/*     */     //   1209: dsub
/*     */     //   1210: aload #28
/*     */     //   1212: invokevirtual m_20189_ : ()D
/*     */     //   1215: invokevirtual m_6034_ : (DDD)V
/*     */     //   1218: aload #30
/*     */     //   1220: aload #28
/*     */     //   1222: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1225: getfield f_82479_ : D
/*     */     //   1228: aload #28
/*     */     //   1230: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1233: getfield f_82480_ : D
/*     */     //   1236: aload #28
/*     */     //   1238: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1241: getfield f_82481_ : D
/*     */     //   1244: fconst_1
/*     */     //   1245: fconst_0
/*     */     //   1246: invokevirtual m_6686_ : (DDDFF)V
/*     */     //   1249: aload #29
/*     */     //   1251: aload #30
/*     */     //   1253: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1256: pop
/*     */     //   1257: aload #7
/*     */     //   1259: astore #28
/*     */     //   1261: aload #28
/*     */     //   1263: dload #16
/*     */     //   1265: d2f
/*     */     //   1266: invokevirtual m_146922_ : (F)V
/*     */     //   1269: aload #28
/*     */     //   1271: dload #18
/*     */     //   1273: d2f
/*     */     //   1274: invokevirtual m_146926_ : (F)V
/*     */     //   1277: aload #28
/*     */     //   1279: aload #28
/*     */     //   1281: invokevirtual m_146908_ : ()F
/*     */     //   1284: invokevirtual m_5618_ : (F)V
/*     */     //   1287: aload #28
/*     */     //   1289: aload #28
/*     */     //   1291: invokevirtual m_146908_ : ()F
/*     */     //   1294: invokevirtual m_5616_ : (F)V
/*     */     //   1297: aload #28
/*     */     //   1299: aload #28
/*     */     //   1301: invokevirtual m_146908_ : ()F
/*     */     //   1304: putfield f_19859_ : F
/*     */     //   1307: aload #28
/*     */     //   1309: aload #28
/*     */     //   1311: invokevirtual m_146909_ : ()F
/*     */     //   1314: putfield f_19860_ : F
/*     */     //   1317: aload #28
/*     */     //   1319: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1322: ifeq -> 1352
/*     */     //   1325: aload #28
/*     */     //   1327: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1330: astore #29
/*     */     //   1332: aload #29
/*     */     //   1334: aload #29
/*     */     //   1336: invokevirtual m_146908_ : ()F
/*     */     //   1339: putfield f_20884_ : F
/*     */     //   1342: aload #29
/*     */     //   1344: aload #29
/*     */     //   1346: invokevirtual m_146908_ : ()F
/*     */     //   1349: putfield f_20886_ : F
/*     */     //   1352: goto -> 1383
/*     */     //   1355: aload #7
/*     */     //   1357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1360: ldc 'cnt1'
/*     */     //   1362: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1365: ldc2_w 10.0
/*     */     //   1368: dcmpl
/*     */     //   1369: ifle -> 1383
/*     */     //   1372: aload #7
/*     */     //   1374: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1377: ldc 'skill'
/*     */     //   1379: dconst_0
/*     */     //   1380: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1383: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #26	-> 0
/*     */     //   #27	-> 5
/*     */     //   #28	-> 6
/*     */     //   #29	-> 9
/*     */     //   #30	-> 12
/*     */     //   #31	-> 15
/*     */     //   #32	-> 18
/*     */     //   #33	-> 21
/*     */     //   #34	-> 24
/*     */     //   #35	-> 27
/*     */     //   #36	-> 30
/*     */     //   #37	-> 33
/*     */     //   #38	-> 36
/*     */     //   #39	-> 39
/*     */     //   #40	-> 61
/*     */     //   #41	-> 87
/*     */     //   #42	-> 108
/*     */     //   #43	-> 138
/*     */     //   #44	-> 149
/*     */     //   #45	-> 161
/*     */     //   #46	-> 198
/*     */     //   #47	-> 235
/*     */     //   #48	-> 270
/*     */     //   #49	-> 307
/*     */     //   #52	-> 318
/*     */     //   #53	-> 335
/*     */     //   #56	-> 346
/*     */     //   #57	-> 359
/*     */     //   #58	-> 376
/*     */     //   #59	-> 402
/*     */     //   #60	-> 438
/*     */     //   #61	-> 464
/*     */     //   #62	-> 486
/*     */     //   #64	-> 494
/*     */     //   #65	-> 523
/*     */     //   #73	-> 544
/*     */     //   #74	-> 561
/*     */     //   #75	-> 576
/*     */     //   #76	-> 611
/*     */     //   #77	-> 631
/*     */     //   #79	-> 637
/*     */     //   #80	-> 667
/*     */     //   #81	-> 696
/*     */     //   #82	-> 758
/*     */     //   #83	-> 787
/*     */     //   #85	-> 798
/*     */     //   #87	-> 813
/*     */     //   #88	-> 826
/*     */     //   #89	-> 858
/*     */     //   #90	-> 889
/*     */     //   #91	-> 896
/*     */     //   #92	-> 907
/*     */     //   #93	-> 933
/*     */     //   #96	-> 954
/*     */     //   #98	-> 957
/*     */     //   #99	-> 970
/*     */     //   #100	-> 992
/*     */     //   #101	-> 1005
/*     */     //   #102	-> 1010
/*     */     //   #103	-> 1022
/*     */     //   #104	-> 1030
/*     */     //   #105	-> 1038
/*     */     //   #106	-> 1051
/*     */     //   #108	-> 1060
/*     */     //   #109	-> 1064
/*     */     //   #110	-> 1072
/*     */     //   #111	-> 1080
/*     */     //   #112	-> 1090
/*     */     //   #113	-> 1100
/*     */     //   #114	-> 1110
/*     */     //   #115	-> 1120
/*     */     //   #116	-> 1135
/*     */     //   #117	-> 1145
/*     */     //   #121	-> 1155
/*     */     //   #122	-> 1159
/*     */     //   #123	-> 1166
/*     */     //   #124	-> 1174
/*     */     //   #133	-> 1189
/*     */     //   #134	-> 1194
/*     */     //   #135	-> 1218
/*     */     //   #136	-> 1249
/*     */     //   #140	-> 1257
/*     */     //   #141	-> 1261
/*     */     //   #142	-> 1269
/*     */     //   #143	-> 1277
/*     */     //   #144	-> 1287
/*     */     //   #145	-> 1297
/*     */     //   #146	-> 1307
/*     */     //   #147	-> 1317
/*     */     //   #148	-> 1332
/*     */     //   #149	-> 1342
/*     */     //   #151	-> 1352
/*     */     //   #154	-> 1355
/*     */     //   #155	-> 1372
/*     */     //   #158	-> 1383
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   76	32	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   123	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   176	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   213	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   250	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   285	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   391	47	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   523	21	28	_setval	D
/*     */     //   591	40	28	_livingEntity28	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   652	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   682	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   711	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   738	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   773	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   922	32	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   889	65	31	entityiterator	Lnet/minecraft/world/entity/Entity;
/*     */     //   826	131	28	_center	Lnet/minecraft/world/phys/Vec3;
/*     */     //   858	99	29	_entfound	Ljava/util/List;
/*     */     //   1135	20	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1064	91	28	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   1194	63	30	_entityToSpawn	Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1159	98	28	_shootFrom	Lnet/minecraft/world/entity/Entity;
/*     */     //   1166	91	29	projectileLevel	Lnet/minecraft/world/level/Level;
/*     */     //   1332	20	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1261	91	28	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   0	1384	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	1384	1	x	D
/*     */     //   0	1384	3	y	D
/*     */     //   0	1384	5	z	D
/*     */     //   0	1384	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   9	1375	8	logic_a	Z
/*     */     //   12	1372	9	pitch	Z
/*     */     //   15	1369	10	x_pos	D
/*     */     //   18	1366	12	y_pos	D
/*     */     //   21	1363	14	z_pos	D
/*     */     //   24	1360	16	yaw	D
/*     */     //   27	1357	18	picth	D
/*     */     //   30	1354	20	yaw2	D
/*     */     //   33	1351	22	pitch2	D
/*     */     //   36	1348	24	damage	D
/*     */     //   39	1345	26	rnd	D
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   858	99	29	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueSkeleton1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */