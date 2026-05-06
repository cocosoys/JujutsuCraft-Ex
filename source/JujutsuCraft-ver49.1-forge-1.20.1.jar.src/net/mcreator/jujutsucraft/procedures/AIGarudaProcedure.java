package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIGarudaProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: aconst_null
    //   16: astore #11
    //   18: dconst_0
    //   19: dstore #12
    //   21: dconst_0
    //   22: dstore #14
    //   24: dconst_0
    //   25: dstore #16
    //   27: dconst_0
    //   28: dstore #18
    //   30: dconst_0
    //   31: dstore #20
    //   33: dconst_0
    //   34: dstore #22
    //   36: dconst_0
    //   37: dstore #24
    //   39: dconst_0
    //   40: dstore #26
    //   42: aload #7
    //   44: invokevirtual m_6084_ : ()Z
    //   47: ifeq -> 2372
    //   50: aload #7
    //   52: instanceof net/mcreator/jujutsucraft/entity/GarudaBallEntity
    //   55: istore #10
    //   57: iload #10
    //   59: ifne -> 72
    //   62: aload_0
    //   63: dload_1
    //   64: dload_3
    //   65: dload #5
    //   67: aload #7
    //   69: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   72: aload #7
    //   74: instanceof net/minecraft/world/entity/LivingEntity
    //   77: ifeq -> 98
    //   80: aload #7
    //   82: checkcast net/minecraft/world/entity/LivingEntity
    //   85: astore #28
    //   87: aload #28
    //   89: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   92: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   95: ifne -> 155
    //   98: aload #7
    //   100: instanceof net/minecraft/world/entity/LivingEntity
    //   103: ifeq -> 155
    //   106: aload #7
    //   108: checkcast net/minecraft/world/entity/LivingEntity
    //   111: astore #29
    //   113: aload #29
    //   115: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   118: invokevirtual m_5776_ : ()Z
    //   121: ifne -> 155
    //   124: aload #29
    //   126: new net/minecraft/world/effect/MobEffectInstance
    //   129: dup
    //   130: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   133: ldc 2147483647
    //   135: aload #7
    //   137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   140: ldc 'Strength'
    //   142: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   145: d2i
    //   146: iconst_0
    //   147: iconst_0
    //   148: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   151: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   154: pop
    //   155: aload #7
    //   157: instanceof net/minecraft/world/entity/LivingEntity
    //   160: ifeq -> 181
    //   163: aload #7
    //   165: checkcast net/minecraft/world/entity/LivingEntity
    //   168: astore #28
    //   170: aload #28
    //   172: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   175: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   178: ifne -> 251
    //   181: aload #7
    //   183: instanceof net/minecraft/world/entity/LivingEntity
    //   186: ifeq -> 251
    //   189: aload #7
    //   191: checkcast net/minecraft/world/entity/LivingEntity
    //   194: astore #29
    //   196: aload #29
    //   198: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   201: invokevirtual m_5776_ : ()Z
    //   204: ifne -> 251
    //   207: aload #29
    //   209: new net/minecraft/world/effect/MobEffectInstance
    //   212: dup
    //   213: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   216: ldc 2147483647
    //   218: aload #7
    //   220: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   223: ldc 'Strength'
    //   225: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   228: ldc2_w 4.0
    //   231: ddiv
    //   232: ldc2_w 3.0
    //   235: invokestatic min : (DD)D
    //   238: invokestatic round : (D)J
    //   241: l2i
    //   242: iconst_0
    //   243: iconst_0
    //   244: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   247: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   250: pop
    //   251: aload #7
    //   253: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   256: ldc 'friend_num'
    //   258: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   261: dconst_0
    //   262: dcmpl
    //   263: ifeq -> 1559
    //   266: aload_0
    //   267: aload #7
    //   269: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   272: ifeq -> 1547
    //   275: aload_0
    //   276: aload #7
    //   278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   281: ldc 'OWNER_UUID'
    //   283: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   286: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   289: astore #11
    //   291: aload #11
    //   293: invokevirtual m_6084_ : ()Z
    //   296: ifeq -> 1528
    //   299: aload #7
    //   301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   304: ldc 'friend_num'
    //   306: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   309: aload #11
    //   311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   314: ldc 'friend_num'
    //   316: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   319: dcmpl
    //   320: ifne -> 1509
    //   323: iload #10
    //   325: ifne -> 1164
    //   328: aload #11
    //   330: invokevirtual m_20185_ : ()D
    //   333: aload #7
    //   335: invokevirtual m_20185_ : ()D
    //   338: dsub
    //   339: ldc2_w 2.0
    //   342: invokestatic pow : (DD)D
    //   345: aload #11
    //   347: invokevirtual m_20186_ : ()D
    //   350: aload #7
    //   352: invokevirtual m_20186_ : ()D
    //   355: dsub
    //   356: ldc2_w 2.0
    //   359: invokestatic pow : (DD)D
    //   362: dadd
    //   363: aload #11
    //   365: invokevirtual m_20189_ : ()D
    //   368: aload #7
    //   370: invokevirtual m_20189_ : ()D
    //   373: dsub
    //   374: ldc2_w 2.0
    //   377: invokestatic pow : (DD)D
    //   380: dadd
    //   381: invokestatic sqrt : (D)D
    //   384: dstore #14
    //   386: dload #14
    //   388: ldc2_w 8.0
    //   391: dcmpl
    //   392: ifle -> 1164
    //   395: aload #7
    //   397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   400: ldc 'canFly'
    //   402: iconst_1
    //   403: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   406: aload #11
    //   408: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   411: new net/minecraft/world/level/ClipContext
    //   414: dup
    //   415: aload #11
    //   417: fconst_1
    //   418: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   421: aload #11
    //   423: fconst_1
    //   424: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   427: aload #11
    //   429: fconst_1
    //   430: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   433: ldc2_w -2.0
    //   436: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   439: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   442: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   445: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   448: aload #11
    //   450: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   453: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   456: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   459: invokevirtual m_123341_ : ()I
    //   462: i2d
    //   463: aload #11
    //   465: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   468: new net/minecraft/world/level/ClipContext
    //   471: dup
    //   472: aload #11
    //   474: fconst_1
    //   475: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   478: aload #11
    //   480: fconst_1
    //   481: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   484: aload #11
    //   486: fconst_1
    //   487: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   490: ldc2_w -2.0
    //   493: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   496: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   499: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   502: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   505: aload #11
    //   507: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   510: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   513: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   516: invokevirtual m_123342_ : ()I
    //   519: i2d
    //   520: aload #11
    //   522: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   525: new net/minecraft/world/level/ClipContext
    //   528: dup
    //   529: aload #11
    //   531: fconst_1
    //   532: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   535: aload #11
    //   537: fconst_1
    //   538: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   541: aload #11
    //   543: fconst_1
    //   544: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   547: ldc2_w -2.0
    //   550: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   553: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   556: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   559: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   562: aload #11
    //   564: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   567: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   570: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   573: invokevirtual m_123343_ : ()I
    //   576: i2d
    //   577: aload #7
    //   579: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   582: aload #7
    //   584: new net/minecraft/world/phys/Vec3
    //   587: dup
    //   588: aload #7
    //   590: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   593: ldc 'x_power'
    //   595: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   598: ldc2_w 0.5
    //   601: dmul
    //   602: aload #7
    //   604: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   607: ldc 'y_power'
    //   609: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   612: ldc2_w 0.5
    //   615: dmul
    //   616: aload #7
    //   618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   621: ldc 'z_power'
    //   623: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   626: ldc2_w 0.5
    //   629: dmul
    //   630: invokespecial <init> : (DDD)V
    //   633: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   636: dload #14
    //   638: ldc2_w 16.0
    //   641: dcmpl
    //   642: ifle -> 1164
    //   645: aload #7
    //   647: astore #28
    //   649: aload #28
    //   651: aload #11
    //   653: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   656: new net/minecraft/world/level/ClipContext
    //   659: dup
    //   660: aload #11
    //   662: fconst_1
    //   663: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   666: aload #11
    //   668: fconst_1
    //   669: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   672: aload #11
    //   674: fconst_1
    //   675: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   678: ldc2_w -2.0
    //   681: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   684: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   687: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   690: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   693: aload #11
    //   695: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   698: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   701: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   704: invokevirtual m_123341_ : ()I
    //   707: i2d
    //   708: aload #11
    //   710: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   713: new net/minecraft/world/level/ClipContext
    //   716: dup
    //   717: aload #11
    //   719: fconst_1
    //   720: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   723: aload #11
    //   725: fconst_1
    //   726: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   729: aload #11
    //   731: fconst_1
    //   732: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   735: ldc2_w -2.0
    //   738: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   741: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   744: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   747: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   750: aload #11
    //   752: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   755: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   758: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   761: invokevirtual m_123342_ : ()I
    //   764: i2d
    //   765: aload #11
    //   767: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   770: new net/minecraft/world/level/ClipContext
    //   773: dup
    //   774: aload #11
    //   776: fconst_1
    //   777: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   780: aload #11
    //   782: fconst_1
    //   783: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   786: aload #11
    //   788: fconst_1
    //   789: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   792: ldc2_w -2.0
    //   795: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   798: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   801: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   804: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   807: aload #11
    //   809: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   812: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   815: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   818: invokevirtual m_123343_ : ()I
    //   821: i2d
    //   822: invokevirtual m_6021_ : (DDD)V
    //   825: aload #28
    //   827: instanceof net/minecraft/server/level/ServerPlayer
    //   830: ifeq -> 1029
    //   833: aload #28
    //   835: checkcast net/minecraft/server/level/ServerPlayer
    //   838: astore #29
    //   840: aload #29
    //   842: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   845: aload #11
    //   847: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   850: new net/minecraft/world/level/ClipContext
    //   853: dup
    //   854: aload #11
    //   856: fconst_1
    //   857: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   860: aload #11
    //   862: fconst_1
    //   863: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   866: aload #11
    //   868: fconst_1
    //   869: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   872: ldc2_w -2.0
    //   875: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   878: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   881: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   884: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   887: aload #11
    //   889: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   892: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   895: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   898: invokevirtual m_123341_ : ()I
    //   901: i2d
    //   902: aload #11
    //   904: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   907: new net/minecraft/world/level/ClipContext
    //   910: dup
    //   911: aload #11
    //   913: fconst_1
    //   914: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   917: aload #11
    //   919: fconst_1
    //   920: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   923: aload #11
    //   925: fconst_1
    //   926: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   929: ldc2_w -2.0
    //   932: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   935: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   938: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   941: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   944: aload #11
    //   946: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   949: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   952: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   955: invokevirtual m_123342_ : ()I
    //   958: i2d
    //   959: aload #11
    //   961: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   964: new net/minecraft/world/level/ClipContext
    //   967: dup
    //   968: aload #11
    //   970: fconst_1
    //   971: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   974: aload #11
    //   976: fconst_1
    //   977: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   980: aload #11
    //   982: fconst_1
    //   983: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   986: ldc2_w -2.0
    //   989: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   992: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   995: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   998: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1001: aload #11
    //   1003: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1006: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1009: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1012: invokevirtual m_123343_ : ()I
    //   1015: i2d
    //   1016: aload #28
    //   1018: invokevirtual m_146908_ : ()F
    //   1021: aload #28
    //   1023: invokevirtual m_146909_ : ()F
    //   1026: invokevirtual m_9774_ : (DDDFF)V
    //   1029: aload #7
    //   1031: new net/minecraft/world/phys/Vec3
    //   1034: dup
    //   1035: aload #11
    //   1037: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1040: invokevirtual m_7096_ : ()D
    //   1043: aload #11
    //   1045: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1048: invokevirtual m_7098_ : ()D
    //   1051: aload #11
    //   1053: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1056: invokevirtual m_7094_ : ()D
    //   1059: invokespecial <init> : (DDD)V
    //   1062: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1065: aload #7
    //   1067: astore #28
    //   1069: aload #28
    //   1071: aload #11
    //   1073: invokevirtual m_146908_ : ()F
    //   1076: invokevirtual m_146922_ : (F)V
    //   1079: aload #28
    //   1081: aload #11
    //   1083: invokevirtual m_146909_ : ()F
    //   1086: invokevirtual m_146926_ : (F)V
    //   1089: aload #28
    //   1091: aload #28
    //   1093: invokevirtual m_146908_ : ()F
    //   1096: invokevirtual m_5618_ : (F)V
    //   1099: aload #28
    //   1101: aload #28
    //   1103: invokevirtual m_146908_ : ()F
    //   1106: invokevirtual m_5616_ : (F)V
    //   1109: aload #28
    //   1111: aload #28
    //   1113: invokevirtual m_146908_ : ()F
    //   1116: putfield f_19859_ : F
    //   1119: aload #28
    //   1121: aload #28
    //   1123: invokevirtual m_146909_ : ()F
    //   1126: putfield f_19860_ : F
    //   1129: aload #28
    //   1131: instanceof net/minecraft/world/entity/LivingEntity
    //   1134: ifeq -> 1164
    //   1137: aload #28
    //   1139: checkcast net/minecraft/world/entity/LivingEntity
    //   1142: astore #29
    //   1144: aload #29
    //   1146: aload #29
    //   1148: invokevirtual m_146908_ : ()F
    //   1151: putfield f_20884_ : F
    //   1154: aload #29
    //   1156: aload #29
    //   1158: invokevirtual m_146908_ : ()F
    //   1161: putfield f_20886_ : F
    //   1164: aload #11
    //   1166: instanceof net/minecraft/world/entity/LivingEntity
    //   1169: ifeq -> 1196
    //   1172: aload #11
    //   1174: checkcast net/minecraft/world/entity/LivingEntity
    //   1177: astore #28
    //   1179: aload #28
    //   1181: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1184: invokevirtual get : ()Ljava/lang/Object;
    //   1187: checkcast net/minecraft/world/effect/MobEffect
    //   1190: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1193: ifne -> 1229
    //   1196: aload #7
    //   1198: instanceof net/minecraft/world/entity/LivingEntity
    //   1201: ifeq -> 1226
    //   1204: aload #7
    //   1206: checkcast net/minecraft/world/entity/LivingEntity
    //   1209: astore #29
    //   1211: aload #29
    //   1213: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1216: invokevirtual get : ()Ljava/lang/Object;
    //   1219: checkcast net/minecraft/world/effect/MobEffect
    //   1222: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1225: pop
    //   1226: goto -> 1506
    //   1229: aload #7
    //   1231: instanceof net/minecraft/world/entity/LivingEntity
    //   1234: ifeq -> 1370
    //   1237: aload #7
    //   1239: checkcast net/minecraft/world/entity/LivingEntity
    //   1242: astore #29
    //   1244: aload #29
    //   1246: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1249: invokevirtual get : ()Ljava/lang/Object;
    //   1252: checkcast net/minecraft/world/effect/MobEffect
    //   1255: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1258: ifeq -> 1370
    //   1261: aload #7
    //   1263: instanceof net/minecraft/world/entity/LivingEntity
    //   1266: ifeq -> 1313
    //   1269: aload #7
    //   1271: checkcast net/minecraft/world/entity/LivingEntity
    //   1274: astore #30
    //   1276: aload #30
    //   1278: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1281: invokevirtual get : ()Ljava/lang/Object;
    //   1284: checkcast net/minecraft/world/effect/MobEffect
    //   1287: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1290: ifeq -> 1313
    //   1293: aload #30
    //   1295: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1298: invokevirtual get : ()Ljava/lang/Object;
    //   1301: checkcast net/minecraft/world/effect/MobEffect
    //   1304: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1307: invokevirtual m_19564_ : ()I
    //   1310: goto -> 1314
    //   1313: iconst_0
    //   1314: aload #11
    //   1316: instanceof net/minecraft/world/entity/LivingEntity
    //   1319: ifeq -> 1366
    //   1322: aload #11
    //   1324: checkcast net/minecraft/world/entity/LivingEntity
    //   1327: astore #31
    //   1329: aload #31
    //   1331: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1334: invokevirtual get : ()Ljava/lang/Object;
    //   1337: checkcast net/minecraft/world/effect/MobEffect
    //   1340: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1343: ifeq -> 1366
    //   1346: aload #31
    //   1348: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1351: invokevirtual get : ()Ljava/lang/Object;
    //   1354: checkcast net/minecraft/world/effect/MobEffect
    //   1357: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1360: invokevirtual m_19564_ : ()I
    //   1363: goto -> 1367
    //   1366: iconst_0
    //   1367: if_icmpeq -> 1506
    //   1370: aload #7
    //   1372: instanceof net/minecraft/world/entity/LivingEntity
    //   1375: ifeq -> 1400
    //   1378: aload #7
    //   1380: checkcast net/minecraft/world/entity/LivingEntity
    //   1383: astore #32
    //   1385: aload #32
    //   1387: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1390: invokevirtual get : ()Ljava/lang/Object;
    //   1393: checkcast net/minecraft/world/effect/MobEffect
    //   1396: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1399: pop
    //   1400: aload #7
    //   1402: instanceof net/minecraft/world/entity/LivingEntity
    //   1405: ifeq -> 1506
    //   1408: aload #7
    //   1410: checkcast net/minecraft/world/entity/LivingEntity
    //   1413: astore #32
    //   1415: aload #32
    //   1417: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1420: invokevirtual m_5776_ : ()Z
    //   1423: ifne -> 1506
    //   1426: aload #32
    //   1428: new net/minecraft/world/effect/MobEffectInstance
    //   1431: dup
    //   1432: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1435: invokevirtual get : ()Ljava/lang/Object;
    //   1438: checkcast net/minecraft/world/effect/MobEffect
    //   1441: sipush #200
    //   1444: aload #11
    //   1446: instanceof net/minecraft/world/entity/LivingEntity
    //   1449: ifeq -> 1496
    //   1452: aload #11
    //   1454: checkcast net/minecraft/world/entity/LivingEntity
    //   1457: astore #33
    //   1459: aload #33
    //   1461: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1464: invokevirtual get : ()Ljava/lang/Object;
    //   1467: checkcast net/minecraft/world/effect/MobEffect
    //   1470: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1473: ifeq -> 1496
    //   1476: aload #33
    //   1478: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1481: invokevirtual get : ()Ljava/lang/Object;
    //   1484: checkcast net/minecraft/world/effect/MobEffect
    //   1487: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1490: invokevirtual m_19564_ : ()I
    //   1493: goto -> 1497
    //   1496: iconst_0
    //   1497: iconst_0
    //   1498: iconst_0
    //   1499: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1502: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1505: pop
    //   1506: goto -> 1559
    //   1509: aload #7
    //   1511: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1514: invokevirtual m_5776_ : ()Z
    //   1517: ifne -> 1559
    //   1520: aload #7
    //   1522: invokevirtual m_146870_ : ()V
    //   1525: goto -> 1559
    //   1528: aload #7
    //   1530: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1533: invokevirtual m_5776_ : ()Z
    //   1536: ifne -> 1559
    //   1539: aload #7
    //   1541: invokevirtual m_146870_ : ()V
    //   1544: goto -> 1559
    //   1547: aload #7
    //   1549: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1552: ldc_w 'despawn_flag'
    //   1555: dconst_1
    //   1556: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1559: aload #7
    //   1561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1564: ldc_w 'skill'
    //   1567: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1570: dconst_0
    //   1571: dcmpl
    //   1572: ifne -> 2302
    //   1575: aload #7
    //   1577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1580: ldc_w 'despawn_flag'
    //   1583: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1586: dconst_0
    //   1587: dcmpl
    //   1588: ifle -> 2129
    //   1591: aload #7
    //   1593: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1596: ldc 'friend_num'
    //   1598: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1601: dconst_0
    //   1602: dcmpl
    //   1603: ifeq -> 2129
    //   1606: aload #7
    //   1608: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1611: ldc_w 'cnt_target'
    //   1614: dconst_0
    //   1615: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1618: aload #7
    //   1620: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1623: ldc_w 'cnt_die'
    //   1626: aload #7
    //   1628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1631: ldc_w 'cnt_die'
    //   1634: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1637: dconst_1
    //   1638: dadd
    //   1639: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1642: aload #7
    //   1644: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1647: ldc_w 'cnt_die'
    //   1650: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1653: ldc2_w 5.0
    //   1656: dcmpl
    //   1657: ifle -> 2372
    //   1660: aload_0
    //   1661: aload #7
    //   1663: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1666: aload #7
    //   1668: instanceof net/mcreator/jujutsucraft/entity/GarudaBallEntity
    //   1671: ifeq -> 2110
    //   1674: aload #7
    //   1676: invokevirtual m_20185_ : ()D
    //   1679: dstore #18
    //   1681: aload #7
    //   1683: invokevirtual m_20186_ : ()D
    //   1686: dstore #16
    //   1688: aload #7
    //   1690: invokevirtual m_20189_ : ()D
    //   1693: dstore #20
    //   1695: aload #7
    //   1697: invokevirtual m_146908_ : ()F
    //   1700: f2d
    //   1701: dstore #22
    //   1703: dconst_0
    //   1704: dstore #12
    //   1706: aload_0
    //   1707: instanceof net/minecraft/server/level/ServerLevel
    //   1710: ifeq -> 2110
    //   1713: aload_0
    //   1714: checkcast net/minecraft/server/level/ServerLevel
    //   1717: astore #28
    //   1719: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.GARUDA : Lnet/minecraftforge/registries/RegistryObject;
    //   1722: invokevirtual get : ()Ljava/lang/Object;
    //   1725: checkcast net/minecraft/world/entity/EntityType
    //   1728: aload #28
    //   1730: aconst_null
    //   1731: aconst_null
    //   1732: dload #18
    //   1734: dload #16
    //   1736: dload #20
    //   1738: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1741: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1744: iconst_0
    //   1745: iconst_0
    //   1746: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1749: astore #29
    //   1751: aload #29
    //   1753: ifnull -> 2110
    //   1756: aload #29
    //   1758: aload_0
    //   1759: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1764: invokeinterface m_188501_ : ()F
    //   1769: ldc_w 360.0
    //   1772: fmul
    //   1773: invokevirtual m_146922_ : (F)V
    //   1776: aload #29
    //   1778: astore #30
    //   1780: aload #30
    //   1782: dload #22
    //   1784: d2f
    //   1785: invokevirtual m_146922_ : (F)V
    //   1788: aload #30
    //   1790: dload #12
    //   1792: d2f
    //   1793: invokevirtual m_146926_ : (F)V
    //   1796: aload #30
    //   1798: aload #30
    //   1800: invokevirtual m_146908_ : ()F
    //   1803: invokevirtual m_5618_ : (F)V
    //   1806: aload #30
    //   1808: aload #30
    //   1810: invokevirtual m_146908_ : ()F
    //   1813: invokevirtual m_5616_ : (F)V
    //   1816: aload #30
    //   1818: aload #30
    //   1820: invokevirtual m_146908_ : ()F
    //   1823: putfield f_19859_ : F
    //   1826: aload #30
    //   1828: aload #30
    //   1830: invokevirtual m_146909_ : ()F
    //   1833: putfield f_19860_ : F
    //   1836: aload #30
    //   1838: instanceof net/minecraft/world/entity/LivingEntity
    //   1841: ifeq -> 1871
    //   1844: aload #30
    //   1846: checkcast net/minecraft/world/entity/LivingEntity
    //   1849: astore #31
    //   1851: aload #31
    //   1853: aload #31
    //   1855: invokevirtual m_146908_ : ()F
    //   1858: putfield f_20884_ : F
    //   1861: aload #31
    //   1863: aload #31
    //   1865: invokevirtual m_146908_ : ()F
    //   1868: putfield f_20886_ : F
    //   1871: aload #11
    //   1873: instanceof net/minecraft/world/entity/LivingEntity
    //   1876: ifeq -> 1895
    //   1879: aload #11
    //   1881: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1884: ldc_w 'GARUDA_UUID'
    //   1887: aload #29
    //   1889: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1892: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1895: aload #29
    //   1897: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1900: ldc 'OWNER_UUID'
    //   1902: aload #7
    //   1904: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1907: ldc 'OWNER_UUID'
    //   1909: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1912: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1915: aload #29
    //   1917: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1920: ldc 'friend_num'
    //   1922: aload #7
    //   1924: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1927: ldc 'friend_num'
    //   1929: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1932: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1935: aload #29
    //   1937: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1940: ldc_w 'friend_num_worker'
    //   1943: aload #7
    //   1945: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1948: ldc 'friend_num'
    //   1950: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1953: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1956: aload #29
    //   1958: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1961: ldc 'Strength'
    //   1963: aload #7
    //   1965: instanceof net/minecraft/world/entity/LivingEntity
    //   1968: ifeq -> 2004
    //   1971: aload #7
    //   1973: checkcast net/minecraft/world/entity/LivingEntity
    //   1976: astore #30
    //   1978: aload #30
    //   1980: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1983: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1986: ifeq -> 2004
    //   1989: aload #30
    //   1991: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1994: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1997: invokevirtual m_19564_ : ()I
    //   2000: i2d
    //   2001: goto -> 2005
    //   2004: dconst_0
    //   2005: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2008: aload #29
    //   2010: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2013: ldc_w 'JujutsuSorcerer'
    //   2016: aload #7
    //   2018: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2021: ldc_w 'JujutsuSorcerer'
    //   2024: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2027: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2030: aload #29
    //   2032: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2035: ldc_w 'CurseUser'
    //   2038: aload #7
    //   2040: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2043: ldc_w 'CurseUser'
    //   2046: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2049: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2052: aload #29
    //   2054: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2057: ldc_w 'Player'
    //   2060: aload #7
    //   2062: instanceof net/minecraft/world/entity/player/Player
    //   2065: ifne -> 2082
    //   2068: aload #7
    //   2070: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2073: ldc_w 'Player'
    //   2076: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2079: ifeq -> 2086
    //   2082: iconst_1
    //   2083: goto -> 2087
    //   2086: iconst_0
    //   2087: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2090: aload #29
    //   2092: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2095: ldc_w 'Shikigami'
    //   2098: iconst_1
    //   2099: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2102: aload #28
    //   2104: aload #29
    //   2106: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2109: pop
    //   2110: aload #7
    //   2112: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2115: invokevirtual m_5776_ : ()Z
    //   2118: ifne -> 2372
    //   2121: aload #7
    //   2123: invokevirtual m_146870_ : ()V
    //   2126: goto -> 2372
    //   2129: iload #10
    //   2131: ifne -> 2372
    //   2134: aload #7
    //   2136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2139: ldc_w 'flag_attack'
    //   2142: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2145: istore #9
    //   2147: aload #7
    //   2149: instanceof net/minecraft/world/entity/Mob
    //   2152: ifeq -> 2170
    //   2155: aload #7
    //   2157: checkcast net/minecraft/world/entity/Mob
    //   2160: astore #28
    //   2162: aload #28
    //   2164: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2167: goto -> 2171
    //   2170: aconst_null
    //   2171: instanceof net/minecraft/world/entity/LivingEntity
    //   2174: ifne -> 2182
    //   2177: iload #9
    //   2179: ifeq -> 2287
    //   2182: aload #7
    //   2184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2187: ldc_w 'cnt_x'
    //   2190: aload #7
    //   2192: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2195: ldc_w 'cnt_x'
    //   2198: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2201: dconst_1
    //   2202: dadd
    //   2203: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2206: aload #7
    //   2208: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2211: ldc_w 'cnt_x'
    //   2214: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2217: ldc2_w 200.0
    //   2220: dcmpl
    //   2221: ifgt -> 2229
    //   2224: iload #9
    //   2226: ifeq -> 2372
    //   2229: aload #7
    //   2231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2234: ldc_w 'flag_attack'
    //   2237: iconst_0
    //   2238: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2241: aload #7
    //   2243: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2246: ldc_w 'cnt_x'
    //   2249: invokestatic random : ()D
    //   2252: ldc2_w -40.0
    //   2255: dmul
    //   2256: invokestatic round : (D)J
    //   2259: ldc2_w 20
    //   2262: lsub
    //   2263: l2d
    //   2264: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2267: aload #7
    //   2269: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2272: aload #7
    //   2274: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2277: ldc_w 'skill'
    //   2280: dconst_1
    //   2281: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2284: goto -> 2372
    //   2287: aload #7
    //   2289: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2292: ldc_w 'cnt_x'
    //   2295: dconst_0
    //   2296: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2299: goto -> 2372
    //   2302: aload #7
    //   2304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2307: ldc_w 'skill'
    //   2310: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2313: dconst_0
    //   2314: dcmpl
    //   2315: ifeq -> 2346
    //   2318: iload #10
    //   2320: ifeq -> 2336
    //   2323: aload_0
    //   2324: dload_1
    //   2325: dload_3
    //   2326: dload #5
    //   2328: aload #7
    //   2330: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2333: goto -> 2346
    //   2336: aload_0
    //   2337: dload_1
    //   2338: dload_3
    //   2339: dload #5
    //   2341: aload #7
    //   2343: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2346: aload #7
    //   2348: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2351: ldc_w 'skill'
    //   2354: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2357: dconst_0
    //   2358: dcmpl
    //   2359: ifne -> 2372
    //   2362: aload_0
    //   2363: dload_1
    //   2364: dload_3
    //   2365: dload #5
    //   2367: aload #7
    //   2369: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2372: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 5
    //   #25	-> 6
    //   #26	-> 9
    //   #27	-> 12
    //   #28	-> 15
    //   #29	-> 18
    //   #30	-> 21
    //   #31	-> 24
    //   #32	-> 27
    //   #33	-> 30
    //   #34	-> 33
    //   #35	-> 36
    //   #36	-> 39
    //   #37	-> 42
    //   #38	-> 50
    //   #39	-> 57
    //   #40	-> 62
    //   #42	-> 72
    //   #43	-> 98
    //   #44	-> 124
    //   #46	-> 155
    //   #47	-> 181
    //   #48	-> 207
    //   #50	-> 251
    //   #51	-> 266
    //   #52	-> 275
    //   #53	-> 291
    //   #54	-> 299
    //   #55	-> 323
    //   #56	-> 328
    //   #57	-> 386
    //   #58	-> 395
    //   #59	-> 406
    //   #60	-> 408
    //   #61	-> 456
    //   #62	-> 465
    //   #63	-> 513
    //   #64	-> 522
    //   #65	-> 570
    //   #59	-> 579
    //   #67	-> 582
    //   #68	-> 636
    //   #70	-> 645
    //   #71	-> 649
    //   #72	-> 653
    //   #73	-> 663
    //   #74	-> 701
    //   #75	-> 710
    //   #76	-> 720
    //   #77	-> 758
    //   #78	-> 767
    //   #79	-> 777
    //   #80	-> 815
    //   #71	-> 822
    //   #81	-> 825
    //   #82	-> 840
    //   #84	-> 847
    //   #85	-> 857
    //   #87	-> 895
    //   #88	-> 904
    //   #89	-> 914
    //   #91	-> 952
    //   #92	-> 961
    //   #93	-> 1009
    //   #94	-> 1018
    //   #83	-> 1026
    //   #96	-> 1029
    //   #98	-> 1065
    //   #99	-> 1069
    //   #100	-> 1079
    //   #101	-> 1089
    //   #102	-> 1099
    //   #103	-> 1109
    //   #104	-> 1119
    //   #105	-> 1129
    //   #106	-> 1144
    //   #107	-> 1154
    //   #113	-> 1164
    //   #114	-> 1196
    //   #115	-> 1211
    //   #117	-> 1229
    //   #118	-> 1261
    //   #119	-> 1293
    //   #120	-> 1313
    //   #121	-> 1370
    //   #122	-> 1385
    //   #123	-> 1400
    //   #124	-> 1426
    //   #125	-> 1444
    //   #124	-> 1502
    //   #130	-> 1509
    //   #131	-> 1520
    //   #134	-> 1528
    //   #135	-> 1539
    //   #138	-> 1547
    //   #141	-> 1559
    //   #142	-> 1575
    //   #143	-> 1606
    //   #144	-> 1618
    //   #145	-> 1642
    //   #146	-> 1660
    //   #147	-> 1666
    //   #148	-> 1674
    //   #149	-> 1681
    //   #150	-> 1688
    //   #151	-> 1695
    //   #152	-> 1703
    //   #153	-> 1706
    //   #154	-> 1719
    //   #155	-> 1751
    //   #156	-> 1756
    //   #158	-> 1776
    //   #159	-> 1780
    //   #160	-> 1788
    //   #161	-> 1796
    //   #162	-> 1806
    //   #163	-> 1816
    //   #164	-> 1826
    //   #165	-> 1836
    //   #166	-> 1851
    //   #167	-> 1861
    //   #170	-> 1871
    //   #171	-> 1879
    //   #173	-> 1895
    //   #174	-> 1915
    //   #175	-> 1935
    //   #176	-> 1956
    //   #177	-> 2008
    //   #178	-> 2030
    //   #179	-> 2052
    //   #180	-> 2090
    //   #181	-> 2102
    //   #185	-> 2110
    //   #186	-> 2121
    //   #189	-> 2129
    //   #190	-> 2134
    //   #191	-> 2147
    //   #192	-> 2182
    //   #193	-> 2206
    //   #194	-> 2229
    //   #195	-> 2241
    //   #196	-> 2267
    //   #197	-> 2272
    //   #200	-> 2287
    //   #205	-> 2302
    //   #206	-> 2318
    //   #207	-> 2323
    //   #209	-> 2336
    //   #212	-> 2346
    //   #213	-> 2362
    //   #217	-> 2372
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   87	11	28	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   113	42	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   170	11	28	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   196	55	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   840	189	29	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   649	380	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   1144	20	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1069	95	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   1179	17	28	_livEnt39	Lnet/minecraft/world/entity/LivingEntity;
    //   1211	15	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1276	37	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1329	37	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1244	126	29	_livEnt41	Lnet/minecraft/world/entity/LivingEntity;
    //   1385	15	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1459	37	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1415	91	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1229	277	28	_livEnt39	Lnet/minecraft/world/entity/LivingEntity;
    //   1851	20	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1780	91	30	_ent	Lnet/minecraft/world/entity/Entity;
    //   1978	26	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1751	359	29	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1719	391	28	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2162	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   0	2373	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2373	1	x	D
    //   0	2373	3	y	D
    //   0	2373	5	z	D
    //   0	2373	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2364	8	logic_a	Z
    //   12	2361	9	attack	Z
    //   15	2358	10	ball	Z
    //   18	2355	11	entity_a	Lnet/minecraft/world/entity/Entity;
    //   21	2352	12	rnd	D
    //   24	2349	14	dis	D
    //   27	2346	16	y_pos	D
    //   30	2343	18	x_pos	D
    //   33	2340	20	z_pos	D
    //   36	2337	22	yaw	D
    //   39	2334	24	pitch	D
    //   42	2331	26	HP	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIGarudaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */