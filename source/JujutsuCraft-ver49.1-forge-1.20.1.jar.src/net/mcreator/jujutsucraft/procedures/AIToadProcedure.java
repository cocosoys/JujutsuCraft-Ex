/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.Comparator;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.animal.Chicken;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class AIToadProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload #7
/*    */     //   2: ifnonnull -> 6
/*    */     //   5: return
/*    */     //   6: iconst_0
/*    */     //   7: istore #8
/*    */     //   9: dconst_0
/*    */     //   10: dstore #9
/*    */     //   12: dconst_0
/*    */     //   13: dstore #11
/*    */     //   15: dconst_0
/*    */     //   16: dstore #13
/*    */     //   18: dconst_0
/*    */     //   19: dstore #15
/*    */     //   21: dconst_0
/*    */     //   22: dstore #17
/*    */     //   24: dconst_0
/*    */     //   25: dstore #19
/*    */     //   27: dconst_0
/*    */     //   28: dstore #21
/*    */     //   30: aload #7
/*    */     //   32: invokevirtual m_6084_ : ()Z
/*    */     //   35: ifeq -> 1703
/*    */     //   38: aload_0
/*    */     //   39: dload_1
/*    */     //   40: dload_3
/*    */     //   41: dload #5
/*    */     //   43: aload #7
/*    */     //   45: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   48: aload_0
/*    */     //   49: aload #7
/*    */     //   51: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   54: aload #7
/*    */     //   56: instanceof net/mcreator/jujutsucraft/entity/ToadEntity
/*    */     //   59: ifeq -> 290
/*    */     //   62: aload #7
/*    */     //   64: invokevirtual m_20096_ : ()Z
/*    */     //   67: ifeq -> 243
/*    */     //   70: aload #7
/*    */     //   72: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   75: invokevirtual m_7096_ : ()D
/*    */     //   78: ldc2_w 2.0
/*    */     //   81: invokestatic pow : (DD)D
/*    */     //   84: aload #7
/*    */     //   86: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   89: invokevirtual m_7094_ : ()D
/*    */     //   92: ldc2_w 2.0
/*    */     //   95: invokestatic pow : (DD)D
/*    */     //   98: dadd
/*    */     //   99: invokestatic sqrt : (D)D
/*    */     //   102: dstore #13
/*    */     //   104: dload #13
/*    */     //   106: ldc2_w 0.1
/*    */     //   109: dcmpl
/*    */     //   110: ifle -> 290
/*    */     //   113: aload #7
/*    */     //   115: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   118: ifeq -> 153
/*    */     //   121: aload #7
/*    */     //   123: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   126: astore #23
/*    */     //   128: aload #23
/*    */     //   130: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   133: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   136: ifeq -> 153
/*    */     //   139: aload #23
/*    */     //   141: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   144: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   147: invokevirtual m_19564_ : ()I
/*    */     //   150: goto -> 154
/*    */     //   153: iconst_0
/*    */     //   154: bipush #9
/*    */     //   156: if_icmpge -> 290
/*    */     //   159: aload #7
/*    */     //   161: new net/minecraft/world/phys/Vec3
/*    */     //   164: dup
/*    */     //   165: aload #7
/*    */     //   167: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   170: getfield f_82479_ : D
/*    */     //   173: dconst_1
/*    */     //   174: dmul
/*    */     //   175: aload #7
/*    */     //   177: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   180: getfield f_82480_ : D
/*    */     //   183: ldc2_w 0.6
/*    */     //   186: dadd
/*    */     //   187: dconst_1
/*    */     //   188: invokestatic min : (DD)D
/*    */     //   191: aload #7
/*    */     //   193: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   196: getfield f_82481_ : D
/*    */     //   199: dconst_1
/*    */     //   200: dmul
/*    */     //   201: invokespecial <init> : (DDD)V
/*    */     //   204: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   207: aload #7
/*    */     //   209: instanceof net/mcreator/jujutsucraft/entity/ToadEntity
/*    */     //   212: ifeq -> 225
/*    */     //   215: aload #7
/*    */     //   217: checkcast net/mcreator/jujutsucraft/entity/ToadEntity
/*    */     //   220: ldc 'empty'
/*    */     //   222: invokevirtual setAnimation : (Ljava/lang/String;)V
/*    */     //   225: aload #7
/*    */     //   227: instanceof net/mcreator/jujutsucraft/entity/ToadEntity
/*    */     //   230: ifeq -> 290
/*    */     //   233: aload #7
/*    */     //   235: ldc 'walk'
/*    */     //   237: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
/*    */     //   240: goto -> 290
/*    */     //   243: aload #7
/*    */     //   245: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   248: ifeq -> 290
/*    */     //   251: aload #7
/*    */     //   253: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   256: astore #23
/*    */     //   258: aload #23
/*    */     //   260: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   263: invokevirtual m_5776_ : ()Z
/*    */     //   266: ifne -> 290
/*    */     //   269: aload #23
/*    */     //   271: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   274: dup
/*    */     //   275: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   278: iconst_2
/*    */     //   279: bipush #9
/*    */     //   281: iconst_0
/*    */     //   282: iconst_0
/*    */     //   283: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   286: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   289: pop
/*    */     //   290: aload #7
/*    */     //   292: instanceof net/mcreator/jujutsucraft/entity/Toad2Entity
/*    */     //   295: ifeq -> 905
/*    */     //   298: aload #7
/*    */     //   300: new net/minecraft/world/phys/Vec3
/*    */     //   303: dup
/*    */     //   304: dconst_0
/*    */     //   305: aload #7
/*    */     //   307: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   310: invokevirtual m_7098_ : ()D
/*    */     //   313: ldc2_w -0.25
/*    */     //   316: invokestatic min : (DD)D
/*    */     //   319: dconst_0
/*    */     //   320: invokespecial <init> : (DDD)V
/*    */     //   323: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   326: aload #7
/*    */     //   328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   331: ldc 'friend_num'
/*    */     //   333: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   336: dconst_0
/*    */     //   337: dcmpl
/*    */     //   338: ifne -> 354
/*    */     //   341: aload #7
/*    */     //   343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   346: ldc 'friend_num'
/*    */     //   348: invokestatic random : ()D
/*    */     //   351: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   354: new net/minecraft/world/phys/Vec3
/*    */     //   357: dup
/*    */     //   358: dload_1
/*    */     //   359: dload_3
/*    */     //   360: dload #5
/*    */     //   362: invokespecial <init> : (DDD)V
/*    */     //   365: astore #23
/*    */     //   367: aload_0
/*    */     //   368: ldc net/minecraft/world/entity/Entity
/*    */     //   370: new net/minecraft/world/phys/AABB
/*    */     //   373: dup
/*    */     //   374: aload #23
/*    */     //   376: aload #23
/*    */     //   378: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   381: ldc2_w 3.0
/*    */     //   384: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*    */     //   387: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   392: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   397: astore #24
/*    */     //   399: aload #24
/*    */     //   401: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   406: astore #25
/*    */     //   408: aload #25
/*    */     //   410: invokeinterface hasNext : ()Z
/*    */     //   415: ifeq -> 905
/*    */     //   418: aload #25
/*    */     //   420: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   425: checkcast net/minecraft/world/entity/Entity
/*    */     //   428: astore #26
/*    */     //   430: aload #7
/*    */     //   432: aload #26
/*    */     //   434: if_acmpeq -> 902
/*    */     //   437: aload_0
/*    */     //   438: aload #7
/*    */     //   440: aload #26
/*    */     //   442: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   445: ifeq -> 527
/*    */     //   448: ldc2_w -200.0
/*    */     //   451: invokestatic random : ()D
/*    */     //   454: ldc2_w 50.0
/*    */     //   457: dmul
/*    */     //   458: dsub
/*    */     //   459: dstore #11
/*    */     //   461: aload_0
/*    */     //   462: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   465: ifeq -> 527
/*    */     //   468: aload_0
/*    */     //   469: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   472: astore #27
/*    */     //   474: getstatic net/minecraft/world/entity/EntityType.f_20555_ : Lnet/minecraft/world/entity/EntityType;
/*    */     //   477: aload #27
/*    */     //   479: aload #7
/*    */     //   481: invokevirtual m_20185_ : ()D
/*    */     //   484: dload #11
/*    */     //   486: aload #7
/*    */     //   488: invokevirtual m_20189_ : ()D
/*    */     //   491: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   494: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
/*    */     //   497: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
/*    */     //   500: astore #28
/*    */     //   502: aload #28
/*    */     //   504: ifnull -> 527
/*    */     //   507: aload #28
/*    */     //   509: aload_0
/*    */     //   510: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
/*    */     //   515: invokeinterface m_188501_ : ()F
/*    */     //   520: ldc_w 360.0
/*    */     //   523: fmul
/*    */     //   524: invokevirtual m_146922_ : (F)V
/*    */     //   527: iconst_0
/*    */     //   528: istore #8
/*    */     //   530: aload_0
/*    */     //   531: ldc_w net/minecraft/world/entity/animal/Chicken
/*    */     //   534: new net/minecraft/world/phys/Vec3
/*    */     //   537: dup
/*    */     //   538: aload #7
/*    */     //   540: invokevirtual m_20185_ : ()D
/*    */     //   543: dload #11
/*    */     //   545: aload #7
/*    */     //   547: invokevirtual m_20189_ : ()D
/*    */     //   550: invokespecial <init> : (DDD)V
/*    */     //   553: dconst_1
/*    */     //   554: dconst_1
/*    */     //   555: dconst_1
/*    */     //   556: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*    */     //   559: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   564: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   569: invokeinterface isEmpty : ()Z
/*    */     //   574: ifne -> 761
/*    */     //   577: aload_0
/*    */     //   578: ldc_w net/minecraft/world/entity/animal/Chicken
/*    */     //   581: new net/minecraft/world/phys/Vec3
/*    */     //   584: dup
/*    */     //   585: aload #7
/*    */     //   587: invokevirtual m_20185_ : ()D
/*    */     //   590: dload #11
/*    */     //   592: aload #7
/*    */     //   594: invokevirtual m_20189_ : ()D
/*    */     //   597: invokespecial <init> : (DDD)V
/*    */     //   600: dconst_1
/*    */     //   601: dconst_1
/*    */     //   602: dconst_1
/*    */     //   603: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*    */     //   606: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   611: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   616: invokeinterface stream : ()Ljava/util/stream/Stream;
/*    */     //   621: new net/mcreator/jujutsucraft/procedures/AIToadProcedure$1
/*    */     //   624: dup
/*    */     //   625: invokespecial <init> : ()V
/*    */     //   628: aload #7
/*    */     //   630: invokevirtual m_20185_ : ()D
/*    */     //   633: dload #11
/*    */     //   635: aload #7
/*    */     //   637: invokevirtual m_20189_ : ()D
/*    */     //   640: invokevirtual compareDistOf : (DDD)Ljava/util/Comparator;
/*    */     //   643: invokeinterface sorted : (Ljava/util/Comparator;)Ljava/util/stream/Stream;
/*    */     //   648: invokeinterface findFirst : ()Ljava/util/Optional;
/*    */     //   653: aconst_null
/*    */     //   654: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   657: checkcast net/minecraft/world/entity/Entity
/*    */     //   660: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   663: invokevirtual m_5776_ : ()Z
/*    */     //   666: ifne -> 755
/*    */     //   669: aload_0
/*    */     //   670: ldc_w net/minecraft/world/entity/animal/Chicken
/*    */     //   673: new net/minecraft/world/phys/Vec3
/*    */     //   676: dup
/*    */     //   677: aload #7
/*    */     //   679: invokevirtual m_20185_ : ()D
/*    */     //   682: dload #11
/*    */     //   684: aload #7
/*    */     //   686: invokevirtual m_20189_ : ()D
/*    */     //   689: invokespecial <init> : (DDD)V
/*    */     //   692: dconst_1
/*    */     //   693: dconst_1
/*    */     //   694: dconst_1
/*    */     //   695: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*    */     //   698: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   703: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   708: invokeinterface stream : ()Ljava/util/stream/Stream;
/*    */     //   713: new net/mcreator/jujutsucraft/procedures/AIToadProcedure$2
/*    */     //   716: dup
/*    */     //   717: invokespecial <init> : ()V
/*    */     //   720: aload #7
/*    */     //   722: invokevirtual m_20185_ : ()D
/*    */     //   725: dload #11
/*    */     //   727: aload #7
/*    */     //   729: invokevirtual m_20189_ : ()D
/*    */     //   732: invokevirtual compareDistOf : (DDD)Ljava/util/Comparator;
/*    */     //   735: invokeinterface sorted : (Ljava/util/Comparator;)Ljava/util/stream/Stream;
/*    */     //   740: invokeinterface findFirst : ()Ljava/util/Optional;
/*    */     //   745: aconst_null
/*    */     //   746: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   749: checkcast net/minecraft/world/entity/Entity
/*    */     //   752: invokevirtual m_146870_ : ()V
/*    */     //   755: iconst_1
/*    */     //   756: istore #8
/*    */     //   758: goto -> 905
/*    */     //   761: iload #8
/*    */     //   763: ifeq -> 902
/*    */     //   766: aload #26
/*    */     //   768: astore #27
/*    */     //   770: aload #27
/*    */     //   772: dload_1
/*    */     //   773: dload_3
/*    */     //   774: dload #5
/*    */     //   776: invokevirtual m_6021_ : (DDD)V
/*    */     //   779: aload #27
/*    */     //   781: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   784: ifeq -> 816
/*    */     //   787: aload #27
/*    */     //   789: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   792: astore #28
/*    */     //   794: aload #28
/*    */     //   796: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
/*    */     //   799: dload_1
/*    */     //   800: dload_3
/*    */     //   801: dload #5
/*    */     //   803: aload #27
/*    */     //   805: invokevirtual m_146908_ : ()F
/*    */     //   808: aload #27
/*    */     //   810: invokevirtual m_146909_ : ()F
/*    */     //   813: invokevirtual m_9774_ : (DDDFF)V
/*    */     //   816: aload #26
/*    */     //   818: new net/minecraft/world/phys/Vec3
/*    */     //   821: dup
/*    */     //   822: aload #7
/*    */     //   824: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   827: invokevirtual m_7096_ : ()D
/*    */     //   830: aload #7
/*    */     //   832: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   835: invokevirtual m_7098_ : ()D
/*    */     //   838: aload #7
/*    */     //   840: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   843: invokevirtual m_7094_ : ()D
/*    */     //   846: invokespecial <init> : (DDD)V
/*    */     //   849: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   852: aload #26
/*    */     //   854: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   857: ifeq -> 899
/*    */     //   860: aload #26
/*    */     //   862: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   865: astore #27
/*    */     //   867: aload #27
/*    */     //   869: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   872: invokevirtual m_5776_ : ()Z
/*    */     //   875: ifne -> 899
/*    */     //   878: aload #27
/*    */     //   880: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   883: dup
/*    */     //   884: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   887: iconst_5
/*    */     //   888: bipush #20
/*    */     //   890: iconst_0
/*    */     //   891: iconst_0
/*    */     //   892: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   895: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   898: pop
/*    */     //   899: goto -> 905
/*    */     //   902: goto -> 408
/*    */     //   905: ldc2_w 2
/*    */     //   908: aload #7
/*    */     //   910: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   913: ldc_w 'Strength'
/*    */     //   916: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   919: ldc2_w 0.5
/*    */     //   922: dmul
/*    */     //   923: invokestatic round : (D)J
/*    */     //   926: ladd
/*    */     //   927: l2d
/*    */     //   928: dstore #15
/*    */     //   930: dload #15
/*    */     //   932: aload #7
/*    */     //   934: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   937: ifeq -> 975
/*    */     //   940: aload #7
/*    */     //   942: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   945: astore #23
/*    */     //   947: aload #23
/*    */     //   949: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   952: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   955: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   958: ifeq -> 975
/*    */     //   961: aload #23
/*    */     //   963: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
/*    */     //   966: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   969: invokevirtual m_22115_ : ()D
/*    */     //   972: goto -> 976
/*    */     //   975: dconst_0
/*    */     //   976: ldc2_w 3.0
/*    */     //   979: dmul
/*    */     //   980: dadd
/*    */     //   981: ldc2_w 4.0
/*    */     //   984: ddiv
/*    */     //   985: ldc2_w 3.0
/*    */     //   988: invokestatic min : (DD)D
/*    */     //   991: invokestatic floor : (D)D
/*    */     //   994: invokestatic round : (D)J
/*    */     //   997: l2d
/*    */     //   998: dstore #9
/*    */     //   1000: aload #7
/*    */     //   1002: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1005: ifeq -> 1026
/*    */     //   1008: aload #7
/*    */     //   1010: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1013: astore #23
/*    */     //   1015: aload #23
/*    */     //   1017: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1020: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1023: ifne -> 1076
/*    */     //   1026: aload #7
/*    */     //   1028: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1031: ifeq -> 1076
/*    */     //   1034: aload #7
/*    */     //   1036: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1039: astore #24
/*    */     //   1041: aload #24
/*    */     //   1043: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1046: invokevirtual m_5776_ : ()Z
/*    */     //   1049: ifne -> 1076
/*    */     //   1052: aload #24
/*    */     //   1054: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1057: dup
/*    */     //   1058: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1061: ldc_w 2147483647
/*    */     //   1064: dload #15
/*    */     //   1066: d2i
/*    */     //   1067: iconst_0
/*    */     //   1068: iconst_0
/*    */     //   1069: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1072: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1075: pop
/*    */     //   1076: aload #7
/*    */     //   1078: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1081: ifeq -> 1116
/*    */     //   1084: aload #7
/*    */     //   1086: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1089: astore #23
/*    */     //   1091: aload #23
/*    */     //   1093: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1096: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1099: ifeq -> 1116
/*    */     //   1102: aload #23
/*    */     //   1104: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1107: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   1110: invokevirtual m_19564_ : ()I
/*    */     //   1113: goto -> 1117
/*    */     //   1116: iconst_0
/*    */     //   1117: i2d
/*    */     //   1118: dload #9
/*    */     //   1120: dcmpg
/*    */     //   1121: ifge -> 1174
/*    */     //   1124: aload #7
/*    */     //   1126: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1129: ifeq -> 1174
/*    */     //   1132: aload #7
/*    */     //   1134: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1137: astore #24
/*    */     //   1139: aload #24
/*    */     //   1141: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1144: invokevirtual m_5776_ : ()Z
/*    */     //   1147: ifne -> 1174
/*    */     //   1150: aload #24
/*    */     //   1152: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1155: dup
/*    */     //   1156: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1159: ldc_w 2147483647
/*    */     //   1162: dload #9
/*    */     //   1164: d2i
/*    */     //   1165: iconst_0
/*    */     //   1166: iconst_0
/*    */     //   1167: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1170: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1173: pop
/*    */     //   1174: aload #7
/*    */     //   1176: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1179: ifeq -> 1200
/*    */     //   1182: aload #7
/*    */     //   1184: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1187: astore #23
/*    */     //   1189: aload #23
/*    */     //   1191: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1194: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1197: ifne -> 1248
/*    */     //   1200: aload #7
/*    */     //   1202: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1205: ifeq -> 1248
/*    */     //   1208: aload #7
/*    */     //   1210: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1213: astore #24
/*    */     //   1215: aload #24
/*    */     //   1217: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1220: invokevirtual m_5776_ : ()Z
/*    */     //   1223: ifne -> 1248
/*    */     //   1226: aload #24
/*    */     //   1228: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1231: dup
/*    */     //   1232: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1235: ldc_w 2147483647
/*    */     //   1238: iconst_4
/*    */     //   1239: iconst_0
/*    */     //   1240: iconst_0
/*    */     //   1241: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1244: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1247: pop
/*    */     //   1248: aload #7
/*    */     //   1250: invokevirtual m_20160_ : ()Z
/*    */     //   1253: ifeq -> 1344
/*    */     //   1256: new java/util/ArrayList
/*    */     //   1259: dup
/*    */     //   1260: aload #7
/*    */     //   1262: invokevirtual m_20197_ : ()Ljava/util/List;
/*    */     //   1265: invokespecial <init> : (Ljava/util/Collection;)V
/*    */     //   1268: invokevirtual iterator : ()Ljava/util/Iterator;
/*    */     //   1271: astore #23
/*    */     //   1273: aload #23
/*    */     //   1275: invokeinterface hasNext : ()Z
/*    */     //   1280: ifeq -> 1344
/*    */     //   1283: aload #23
/*    */     //   1285: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   1290: checkcast net/minecraft/world/entity/Entity
/*    */     //   1293: astore #24
/*    */     //   1295: aload #24
/*    */     //   1297: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1300: ifeq -> 1341
/*    */     //   1303: aload #24
/*    */     //   1305: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1308: astore #25
/*    */     //   1310: aload #25
/*    */     //   1312: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1315: invokevirtual m_5776_ : ()Z
/*    */     //   1318: ifne -> 1341
/*    */     //   1321: aload #25
/*    */     //   1323: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1326: dup
/*    */     //   1327: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1330: iconst_2
/*    */     //   1331: iconst_4
/*    */     //   1332: iconst_0
/*    */     //   1333: iconst_0
/*    */     //   1334: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1337: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1340: pop
/*    */     //   1341: goto -> 1273
/*    */     //   1344: aload #7
/*    */     //   1346: instanceof net/mcreator/jujutsucraft/entity/ToadEntity
/*    */     //   1349: ifeq -> 1478
/*    */     //   1352: aload #7
/*    */     //   1354: instanceof net/minecraft/world/entity/Mob
/*    */     //   1357: ifeq -> 1375
/*    */     //   1360: aload #7
/*    */     //   1362: checkcast net/minecraft/world/entity/Mob
/*    */     //   1365: astore #23
/*    */     //   1367: aload #23
/*    */     //   1369: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1372: goto -> 1376
/*    */     //   1375: aconst_null
/*    */     //   1376: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1379: ifeq -> 1466
/*    */     //   1382: aload #7
/*    */     //   1384: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1387: ldc_w 'cnt_x'
/*    */     //   1390: aload #7
/*    */     //   1392: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1395: ldc_w 'cnt_x'
/*    */     //   1398: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1401: dconst_1
/*    */     //   1402: dadd
/*    */     //   1403: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1406: aload #7
/*    */     //   1408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1411: ldc_w 'cnt_x'
/*    */     //   1414: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1417: ldc2_w 10.0
/*    */     //   1420: dcmpl
/*    */     //   1421: ifle -> 1478
/*    */     //   1424: aload #7
/*    */     //   1426: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1429: ldc_w 'skill'
/*    */     //   1432: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1435: dconst_0
/*    */     //   1436: dcmpl
/*    */     //   1437: ifne -> 1478
/*    */     //   1440: aload #7
/*    */     //   1442: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1445: ldc_w 'cnt_x'
/*    */     //   1448: dconst_0
/*    */     //   1449: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1452: aload #7
/*    */     //   1454: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1457: aload_0
/*    */     //   1458: aload #7
/*    */     //   1460: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1463: goto -> 1478
/*    */     //   1466: aload #7
/*    */     //   1468: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1471: ldc_w 'cnt_x'
/*    */     //   1474: dconst_0
/*    */     //   1475: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1478: aload #7
/*    */     //   1480: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1483: ldc_w 'skill'
/*    */     //   1486: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1489: dconst_0
/*    */     //   1490: dcmpl
/*    */     //   1491: ifle -> 1703
/*    */     //   1494: aload #7
/*    */     //   1496: instanceof net/minecraft/world/entity/Mob
/*    */     //   1499: ifeq -> 1517
/*    */     //   1502: aload #7
/*    */     //   1504: checkcast net/minecraft/world/entity/Mob
/*    */     //   1507: astore #23
/*    */     //   1509: aload #23
/*    */     //   1511: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1514: goto -> 1518
/*    */     //   1517: aconst_null
/*    */     //   1518: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1521: ifeq -> 1655
/*    */     //   1524: aload #7
/*    */     //   1526: instanceof net/minecraft/world/entity/Mob
/*    */     //   1529: ifeq -> 1547
/*    */     //   1532: aload #7
/*    */     //   1534: checkcast net/minecraft/world/entity/Mob
/*    */     //   1537: astore #24
/*    */     //   1539: aload #24
/*    */     //   1541: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1544: goto -> 1548
/*    */     //   1547: aconst_null
/*    */     //   1548: invokevirtual m_20185_ : ()D
/*    */     //   1551: dstore #17
/*    */     //   1553: aload #7
/*    */     //   1555: instanceof net/minecraft/world/entity/Mob
/*    */     //   1558: ifeq -> 1576
/*    */     //   1561: aload #7
/*    */     //   1563: checkcast net/minecraft/world/entity/Mob
/*    */     //   1566: astore #25
/*    */     //   1568: aload #25
/*    */     //   1570: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1573: goto -> 1577
/*    */     //   1576: aconst_null
/*    */     //   1577: invokevirtual m_20186_ : ()D
/*    */     //   1580: aload #7
/*    */     //   1582: instanceof net/minecraft/world/entity/Mob
/*    */     //   1585: ifeq -> 1603
/*    */     //   1588: aload #7
/*    */     //   1590: checkcast net/minecraft/world/entity/Mob
/*    */     //   1593: astore #24
/*    */     //   1595: aload #24
/*    */     //   1597: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1600: goto -> 1604
/*    */     //   1603: aconst_null
/*    */     //   1604: invokevirtual m_20206_ : ()F
/*    */     //   1607: f2d
/*    */     //   1608: ldc2_w 0.5
/*    */     //   1611: dmul
/*    */     //   1612: dadd
/*    */     //   1613: dstore #19
/*    */     //   1615: aload #7
/*    */     //   1617: instanceof net/minecraft/world/entity/Mob
/*    */     //   1620: ifeq -> 1638
/*    */     //   1623: aload #7
/*    */     //   1625: checkcast net/minecraft/world/entity/Mob
/*    */     //   1628: astore #24
/*    */     //   1630: aload #24
/*    */     //   1632: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1635: goto -> 1639
/*    */     //   1638: aconst_null
/*    */     //   1639: invokevirtual m_20189_ : ()D
/*    */     //   1642: dstore #21
/*    */     //   1644: dload #17
/*    */     //   1646: dload #19
/*    */     //   1648: dload #21
/*    */     //   1650: aload #7
/*    */     //   1652: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   1655: aload #7
/*    */     //   1657: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1660: ifeq -> 1703
/*    */     //   1663: aload #7
/*    */     //   1665: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1668: astore #23
/*    */     //   1670: aload #23
/*    */     //   1672: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1675: invokevirtual m_5776_ : ()Z
/*    */     //   1678: ifne -> 1703
/*    */     //   1681: aload #23
/*    */     //   1683: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1686: dup
/*    */     //   1687: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1690: bipush #6
/*    */     //   1692: bipush #9
/*    */     //   1694: iconst_0
/*    */     //   1695: iconst_0
/*    */     //   1696: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1699: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1702: pop
/*    */     //   1703: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #28	-> 0
/*    */     //   #29	-> 5
/*    */     //   #30	-> 6
/*    */     //   #31	-> 9
/*    */     //   #32	-> 12
/*    */     //   #33	-> 15
/*    */     //   #34	-> 18
/*    */     //   #35	-> 21
/*    */     //   #36	-> 24
/*    */     //   #37	-> 27
/*    */     //   #38	-> 30
/*    */     //   #39	-> 38
/*    */     //   #40	-> 48
/*    */     //   #41	-> 54
/*    */     //   #42	-> 62
/*    */     //   #43	-> 70
/*    */     //   #44	-> 104
/*    */     //   #45	-> 159
/*    */     //   #46	-> 207
/*    */     //   #47	-> 215
/*    */     //   #49	-> 225
/*    */     //   #50	-> 233
/*    */     //   #54	-> 243
/*    */     //   #55	-> 269
/*    */     //   #58	-> 290
/*    */     //   #59	-> 298
/*    */     //   #60	-> 326
/*    */     //   #61	-> 341
/*    */     //   #64	-> 354
/*    */     //   #65	-> 367
/*    */     //   #66	-> 399
/*    */     //   #67	-> 430
/*    */     //   #68	-> 437
/*    */     //   #69	-> 448
/*    */     //   #70	-> 461
/*    */     //   #71	-> 474
/*    */     //   #72	-> 502
/*    */     //   #73	-> 507
/*    */     //   #77	-> 527
/*    */     //   #78	-> 530
/*    */     //   #79	-> 577
/*    */     //   #83	-> 630
/*    */     //   #79	-> 643
/*    */     //   #83	-> 648
/*    */     //   #84	-> 669
/*    */     //   #88	-> 722
/*    */     //   #84	-> 735
/*    */     //   #88	-> 740
/*    */     //   #89	-> 755
/*    */     //   #90	-> 758
/*    */     //   #92	-> 761
/*    */     //   #94	-> 766
/*    */     //   #95	-> 770
/*    */     //   #96	-> 779
/*    */     //   #97	-> 794
/*    */     //   #99	-> 816
/*    */     //   #100	-> 852
/*    */     //   #101	-> 878
/*    */     //   #102	-> 899
/*    */     //   #105	-> 902
/*    */     //   #108	-> 905
/*    */     //   #110	-> 930
/*    */     //   #109	-> 991
/*    */     //   #111	-> 1000
/*    */     //   #112	-> 1026
/*    */     //   #113	-> 1052
/*    */     //   #115	-> 1076
/*    */     //   #116	-> 1124
/*    */     //   #117	-> 1150
/*    */     //   #119	-> 1174
/*    */     //   #120	-> 1200
/*    */     //   #121	-> 1226
/*    */     //   #123	-> 1248
/*    */     //   #124	-> 1256
/*    */     //   #125	-> 1295
/*    */     //   #126	-> 1321
/*    */     //   #127	-> 1341
/*    */     //   #129	-> 1344
/*    */     //   #130	-> 1352
/*    */     //   #131	-> 1382
/*    */     //   #132	-> 1406
/*    */     //   #133	-> 1440
/*    */     //   #134	-> 1452
/*    */     //   #135	-> 1457
/*    */     //   #138	-> 1466
/*    */     //   #141	-> 1478
/*    */     //   #142	-> 1494
/*    */     //   #143	-> 1524
/*    */     //   #144	-> 1553
/*    */     //   #145	-> 1615
/*    */     //   #146	-> 1644
/*    */     //   #148	-> 1655
/*    */     //   #149	-> 1681
/*    */     //   #152	-> 1703
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   128	25	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   258	32	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   502	25	28	entityToSpawn	Lnet/minecraft/world/entity/Entity;
/*    */     //   474	53	27	_level	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   794	22	28	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   770	46	27	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   867	32	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   430	472	26	entityiterator	Lnet/minecraft/world/entity/Entity;
/*    */     //   367	538	23	_center	Lnet/minecraft/world/phys/Vec3;
/*    */     //   399	506	24	_entfound	Ljava/util/List;
/*    */     //   947	28	23	_livingEntity37	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1015	11	23	_livEnt38	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1041	35	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1091	25	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1139	35	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1189	11	23	_livEnt42	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1215	33	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1310	31	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1295	46	24	entityiterator	Lnet/minecraft/world/entity/Entity;
/*    */     //   1367	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1509	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1539	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1568	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1595	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1630	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1670	33	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	1704	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	1704	1	x	D
/*    */     //   0	1704	3	y	D
/*    */     //   0	1704	5	z	D
/*    */     //   0	1704	7	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   9	1695	8	reChange	Z
/*    */     //   12	1692	9	NUM2	D
/*    */     //   15	1689	11	rnd	D
/*    */     //   18	1686	13	speed	D
/*    */     //   21	1683	15	NUM1	D
/*    */     //   24	1680	17	x_pos	D
/*    */     //   27	1677	19	y_pos	D
/*    */     //   30	1674	21	z_pos	D
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   399	506	24	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIToadProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */