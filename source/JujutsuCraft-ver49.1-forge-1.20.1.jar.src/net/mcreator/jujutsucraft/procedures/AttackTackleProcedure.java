package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AttackTackleProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: iconst_0
    //   16: istore #11
    //   18: iconst_0
    //   19: istore #12
    //   21: iconst_0
    //   22: istore #13
    //   24: iconst_0
    //   25: istore #14
    //   27: iconst_0
    //   28: istore #15
    //   30: iconst_0
    //   31: istore #16
    //   33: iconst_0
    //   34: istore #17
    //   36: iconst_0
    //   37: istore #18
    //   39: iconst_0
    //   40: istore #19
    //   42: dconst_0
    //   43: dstore #20
    //   45: dconst_0
    //   46: dstore #22
    //   48: dconst_0
    //   49: dstore #24
    //   51: dconst_0
    //   52: dstore #26
    //   54: dconst_0
    //   55: dstore #28
    //   57: dconst_0
    //   58: dstore #30
    //   60: dconst_0
    //   61: dstore #32
    //   63: dconst_0
    //   64: dstore #34
    //   66: dconst_0
    //   67: dstore #36
    //   69: dconst_0
    //   70: dstore #38
    //   72: dconst_0
    //   73: dstore #40
    //   75: dconst_0
    //   76: dstore #42
    //   78: dconst_0
    //   79: dstore #44
    //   81: dconst_0
    //   82: dstore #46
    //   84: dconst_0
    //   85: dstore #48
    //   87: dconst_0
    //   88: dstore #50
    //   90: dconst_0
    //   91: dstore #52
    //   93: dconst_0
    //   94: dstore #54
    //   96: dconst_0
    //   97: dstore #56
    //   99: aload #7
    //   101: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   104: ldc 'cnt8'
    //   106: aload #7
    //   108: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   111: ldc 'cnt8'
    //   113: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   116: dconst_1
    //   117: dadd
    //   118: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   121: aload #7
    //   123: instanceof net/minecraft/world/entity/Mob
    //   126: ifeq -> 144
    //   129: aload #7
    //   131: checkcast net/minecraft/world/entity/Mob
    //   134: astore #58
    //   136: aload #58
    //   138: invokevirtual m_21573_ : ()Lnet/minecraft/world/entity/ai/navigation/PathNavigation;
    //   141: invokevirtual m_26573_ : ()V
    //   144: aload #7
    //   146: fconst_0
    //   147: putfield f_19789_ : F
    //   150: aload #7
    //   152: instanceof net/minecraft/world/entity/LivingEntity
    //   155: ifeq -> 196
    //   158: aload #7
    //   160: checkcast net/minecraft/world/entity/LivingEntity
    //   163: astore #58
    //   165: aload #58
    //   167: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   170: invokevirtual m_5776_ : ()Z
    //   173: ifne -> 196
    //   176: aload #58
    //   178: new net/minecraft/world/effect/MobEffectInstance
    //   181: dup
    //   182: getstatic net/minecraft/world/effect/MobEffects.f_19598_ : Lnet/minecraft/world/effect/MobEffect;
    //   185: iconst_5
    //   186: iconst_2
    //   187: iconst_0
    //   188: iconst_0
    //   189: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   192: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   195: pop
    //   196: aload #7
    //   198: instanceof net/minecraft/world/entity/LivingEntity
    //   201: ifeq -> 248
    //   204: aload #7
    //   206: checkcast net/minecraft/world/entity/LivingEntity
    //   209: astore #58
    //   211: aload #58
    //   213: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   216: invokevirtual m_5776_ : ()Z
    //   219: ifne -> 248
    //   222: aload #58
    //   224: new net/minecraft/world/effect/MobEffectInstance
    //   227: dup
    //   228: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.HIGH_SPEED : Lnet/minecraftforge/registries/RegistryObject;
    //   231: invokevirtual get : ()Ljava/lang/Object;
    //   234: checkcast net/minecraft/world/effect/MobEffect
    //   237: iconst_5
    //   238: iconst_0
    //   239: iconst_0
    //   240: iconst_0
    //   241: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   244: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   247: pop
    //   248: aload #7
    //   250: instanceof net/minecraft/world/entity/Mob
    //   253: ifeq -> 271
    //   256: aload #7
    //   258: checkcast net/minecraft/world/entity/Mob
    //   261: astore #58
    //   263: aload #58
    //   265: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   268: goto -> 272
    //   271: aconst_null
    //   272: astore #8
    //   274: aload #8
    //   276: instanceof net/minecraft/world/entity/LivingEntity
    //   279: istore #10
    //   281: aload #7
    //   283: invokevirtual m_20206_ : ()F
    //   286: f2d
    //   287: dstore #54
    //   289: aload #7
    //   291: invokevirtual m_20205_ : ()F
    //   294: f2d
    //   295: dstore #56
    //   297: aload #7
    //   299: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   302: dstore #52
    //   304: aload #7
    //   306: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   309: ldc 'cnt7'
    //   311: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   314: dconst_0
    //   315: dcmpl
    //   316: ifne -> 439
    //   319: aload #7
    //   321: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   324: ldc 'Damage'
    //   326: ldc2_w 8.0
    //   329: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   332: aload #7
    //   334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   337: ldc 'Range'
    //   339: ldc2_w 5.0
    //   342: dload #52
    //   344: dmul
    //   345: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   348: aload #7
    //   350: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   353: ldc 'knockback'
    //   355: ldc2_w 0.2
    //   358: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   361: aload #7
    //   363: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   366: ldc 'effect'
    //   368: ldc2_w 5.0
    //   371: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   374: aload #7
    //   376: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   379: ldc 'projectile_type'
    //   381: dconst_1
    //   382: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   385: aload #7
    //   387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   390: ldc 'swing'
    //   392: iconst_1
    //   393: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   396: aload #7
    //   398: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   401: ldc 'attack'
    //   403: iconst_1
    //   404: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   407: aload_0
    //   408: aload #7
    //   410: invokevirtual m_20185_ : ()D
    //   413: aload #7
    //   415: invokevirtual m_20186_ : ()D
    //   418: aload #7
    //   420: invokevirtual m_20206_ : ()F
    //   423: f2d
    //   424: ldc2_w 0.5
    //   427: dmul
    //   428: dadd
    //   429: aload #7
    //   431: invokevirtual m_20189_ : ()D
    //   434: aload #7
    //   436: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   439: aload #7
    //   441: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   444: ldc 'cnt7'
    //   446: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   449: dconst_0
    //   450: dcmpl
    //   451: ifne -> 4596
    //   454: iconst_0
    //   455: istore #12
    //   457: new net/minecraft/world/phys/Vec3
    //   460: dup
    //   461: aload #7
    //   463: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   466: new net/minecraft/world/level/ClipContext
    //   469: dup
    //   470: aload #7
    //   472: fconst_1
    //   473: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   476: aload #7
    //   478: fconst_1
    //   479: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   482: aload #7
    //   484: fconst_1
    //   485: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   488: ldc2_w 3.0
    //   491: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   494: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   497: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   500: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   503: aload #7
    //   505: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   508: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   511: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   514: invokevirtual m_123341_ : ()I
    //   517: i2d
    //   518: aload #7
    //   520: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   523: new net/minecraft/world/level/ClipContext
    //   526: dup
    //   527: aload #7
    //   529: fconst_1
    //   530: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   533: aload #7
    //   535: fconst_1
    //   536: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   539: aload #7
    //   541: fconst_1
    //   542: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   545: ldc2_w 3.0
    //   548: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   551: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   554: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   557: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   560: aload #7
    //   562: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   565: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   568: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   571: invokevirtual m_123342_ : ()I
    //   574: i2d
    //   575: aload #7
    //   577: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   580: new net/minecraft/world/level/ClipContext
    //   583: dup
    //   584: aload #7
    //   586: fconst_1
    //   587: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   590: aload #7
    //   592: fconst_1
    //   593: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   596: aload #7
    //   598: fconst_1
    //   599: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   602: ldc2_w 3.0
    //   605: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   608: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   611: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   614: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   617: aload #7
    //   619: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   622: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   625: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   628: invokevirtual m_123343_ : ()I
    //   631: i2d
    //   632: invokespecial <init> : (DDD)V
    //   635: astore #58
    //   637: aload_0
    //   638: ldc net/minecraft/world/entity/Entity
    //   640: new net/minecraft/world/phys/AABB
    //   643: dup
    //   644: aload #58
    //   646: aload #58
    //   648: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   651: ldc2_w 3.0
    //   654: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   657: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   662: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   667: astore #59
    //   669: aload #59
    //   671: invokeinterface iterator : ()Ljava/util/Iterator;
    //   676: astore #60
    //   678: aload #60
    //   680: invokeinterface hasNext : ()Z
    //   685: ifeq -> 824
    //   688: aload #60
    //   690: invokeinterface next : ()Ljava/lang/Object;
    //   695: checkcast net/minecraft/world/entity/Entity
    //   698: astore #61
    //   700: aload #7
    //   702: aload #61
    //   704: if_acmpeq -> 821
    //   707: aload #61
    //   709: invokevirtual m_6084_ : ()Z
    //   712: ifeq -> 783
    //   715: aload #61
    //   717: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   720: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   723: new net/minecraft/resources/ResourceLocation
    //   726: dup
    //   727: ldc_w 'forge:ranged_ammo'
    //   730: invokespecial <init> : (Ljava/lang/String;)V
    //   733: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   736: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   739: ifeq -> 783
    //   742: aload #61
    //   744: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   747: ldc 'Damage'
    //   749: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   752: aload #7
    //   754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   757: ldc 'Damage'
    //   759: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   762: dcmpl
    //   763: ifle -> 783
    //   766: aload_0
    //   767: aload #7
    //   769: aload #61
    //   771: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   774: ifeq -> 783
    //   777: iconst_1
    //   778: istore #12
    //   780: goto -> 824
    //   783: aload #61
    //   785: instanceof net/minecraft/world/entity/projectile/Projectile
    //   788: ifeq -> 809
    //   791: aload #61
    //   793: checkcast net/minecraft/world/entity/projectile/Projectile
    //   796: astore #62
    //   798: aload #62
    //   800: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   803: invokevirtual m_82553_ : ()D
    //   806: goto -> 810
    //   809: dconst_0
    //   810: dconst_0
    //   811: dcmpl
    //   812: ifle -> 821
    //   815: iconst_1
    //   816: istore #12
    //   818: goto -> 824
    //   821: goto -> 678
    //   824: iload #12
    //   826: ifne -> 1033
    //   829: new net/minecraft/world/phys/Vec3
    //   832: dup
    //   833: dload_1
    //   834: dload_3
    //   835: dload #5
    //   837: invokespecial <init> : (DDD)V
    //   840: astore #58
    //   842: aload_0
    //   843: ldc net/minecraft/world/entity/Entity
    //   845: new net/minecraft/world/phys/AABB
    //   848: dup
    //   849: aload #58
    //   851: aload #58
    //   853: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   856: ldc2_w 16.0
    //   859: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   862: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   867: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   872: astore #59
    //   874: aload #59
    //   876: invokeinterface iterator : ()Ljava/util/Iterator;
    //   881: astore #60
    //   883: aload #60
    //   885: invokeinterface hasNext : ()Z
    //   890: ifeq -> 1033
    //   893: aload #60
    //   895: invokeinterface next : ()Ljava/lang/Object;
    //   900: checkcast net/minecraft/world/entity/Entity
    //   903: astore #61
    //   905: aload #7
    //   907: aload #61
    //   909: if_acmpeq -> 1030
    //   912: aload #61
    //   914: invokevirtual m_6084_ : ()Z
    //   917: ifeq -> 992
    //   920: aload #61
    //   922: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   925: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   928: new net/minecraft/resources/ResourceLocation
    //   931: dup
    //   932: ldc_w 'forge:ranged_ammo'
    //   935: invokespecial <init> : (Ljava/lang/String;)V
    //   938: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   941: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   944: ifeq -> 992
    //   947: aload #61
    //   949: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   952: ldc 'Damage'
    //   954: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   957: aload #7
    //   959: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   962: ldc 'Damage'
    //   964: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   967: ldc2_w 0.75
    //   970: dmul
    //   971: dcmpl
    //   972: ifle -> 992
    //   975: aload_0
    //   976: aload #7
    //   978: aload #61
    //   980: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   983: ifeq -> 992
    //   986: iconst_1
    //   987: istore #14
    //   989: goto -> 1033
    //   992: aload #61
    //   994: instanceof net/minecraft/world/entity/projectile/Projectile
    //   997: ifeq -> 1018
    //   1000: aload #61
    //   1002: checkcast net/minecraft/world/entity/projectile/Projectile
    //   1005: astore #62
    //   1007: aload #62
    //   1009: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1012: invokevirtual m_82553_ : ()D
    //   1015: goto -> 1019
    //   1018: dconst_0
    //   1019: dconst_0
    //   1020: dcmpl
    //   1021: ifle -> 1030
    //   1024: iconst_1
    //   1025: istore #14
    //   1027: goto -> 1033
    //   1030: goto -> 883
    //   1033: aload_0
    //   1034: aload #7
    //   1036: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   1039: ldc2_w 3.0
    //   1042: dcmpg
    //   1043: ifge -> 1067
    //   1046: iconst_1
    //   1047: istore #12
    //   1049: aload #7
    //   1051: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1054: ldc2_w 3.0
    //   1057: dcmpg
    //   1058: ifge -> 1067
    //   1061: iconst_1
    //   1062: istore #13
    //   1064: iconst_1
    //   1065: istore #9
    //   1067: aload #7
    //   1069: instanceof net/minecraft/world/entity/player/Player
    //   1072: ifeq -> 1089
    //   1075: aload #7
    //   1077: invokevirtual m_6144_ : ()Z
    //   1080: ifeq -> 1089
    //   1083: iconst_1
    //   1084: istore #13
    //   1086: iconst_1
    //   1087: istore #9
    //   1089: aload #7
    //   1091: instanceof net/minecraft/world/entity/LivingEntity
    //   1094: ifeq -> 1121
    //   1097: aload #7
    //   1099: checkcast net/minecraft/world/entity/LivingEntity
    //   1102: astore #58
    //   1104: aload #58
    //   1106: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1109: invokevirtual get : ()Ljava/lang/Object;
    //   1112: checkcast net/minecraft/world/effect/MobEffect
    //   1115: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1118: ifne -> 1153
    //   1121: aload #7
    //   1123: instanceof net/minecraft/world/entity/LivingEntity
    //   1126: ifeq -> 1205
    //   1129: aload #7
    //   1131: checkcast net/minecraft/world/entity/LivingEntity
    //   1134: astore #59
    //   1136: aload #59
    //   1138: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1141: invokevirtual get : ()Ljava/lang/Object;
    //   1144: checkcast net/minecraft/world/effect/MobEffect
    //   1147: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1150: ifeq -> 1205
    //   1153: aload #7
    //   1155: invokevirtual m_20069_ : ()Z
    //   1158: ifne -> 1202
    //   1161: aload_0
    //   1162: aload #7
    //   1164: invokevirtual m_20185_ : ()D
    //   1167: aload #7
    //   1169: invokevirtual m_20186_ : ()D
    //   1172: ldc2_w 0.1
    //   1175: dsub
    //   1176: aload #7
    //   1178: invokevirtual m_20189_ : ()D
    //   1181: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1184: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1189: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
    //   1192: getstatic net/minecraft/world/level/block/Blocks.f_49990_ : Lnet/minecraft/world/level/block/Block;
    //   1195: if_acmpne -> 1202
    //   1198: iconst_1
    //   1199: goto -> 1203
    //   1202: iconst_0
    //   1203: istore #16
    //   1205: aload_0
    //   1206: aload #7
    //   1208: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   1211: ifne -> 1219
    //   1214: iload #16
    //   1216: ifeq -> 4353
    //   1219: iload #10
    //   1221: ifeq -> 2507
    //   1224: aload #8
    //   1226: invokevirtual m_20185_ : ()D
    //   1229: dstore #20
    //   1231: aload #8
    //   1233: invokevirtual m_20186_ : ()D
    //   1236: aload #8
    //   1238: invokevirtual m_20206_ : ()F
    //   1241: f2d
    //   1242: ldc2_w 0.75
    //   1245: dmul
    //   1246: dadd
    //   1247: dstore #22
    //   1249: aload #8
    //   1251: invokevirtual m_20189_ : ()D
    //   1254: dstore #24
    //   1256: dload #20
    //   1258: dload #22
    //   1260: dload #24
    //   1262: aload #7
    //   1264: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1267: aload #7
    //   1269: invokevirtual m_146908_ : ()F
    //   1272: f2d
    //   1273: dstore #38
    //   1275: aload #7
    //   1277: invokevirtual m_146909_ : ()F
    //   1280: f2d
    //   1281: dstore #40
    //   1283: aload #7
    //   1285: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1288: dstore #46
    //   1290: aload #7
    //   1292: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   1295: ifne -> 1407
    //   1298: aload #7
    //   1300: instanceof net/mcreator/jujutsucraft/entity/FushiguroTojiBugEntity
    //   1303: ifne -> 1407
    //   1306: aload #7
    //   1308: instanceof net/minecraft/world/entity/LivingEntity
    //   1311: ifeq -> 1346
    //   1314: aload #7
    //   1316: checkcast net/minecraft/world/entity/LivingEntity
    //   1319: astore #58
    //   1321: aload #58
    //   1323: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1326: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1329: ifeq -> 1346
    //   1332: aload #58
    //   1334: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1337: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1340: invokevirtual m_19564_ : ()I
    //   1343: goto -> 1347
    //   1346: iconst_0
    //   1347: i2d
    //   1348: ldc2_w 0.5
    //   1351: dmul
    //   1352: aload #8
    //   1354: instanceof net/minecraft/world/entity/LivingEntity
    //   1357: ifeq -> 1392
    //   1360: aload #8
    //   1362: checkcast net/minecraft/world/entity/LivingEntity
    //   1365: astore #59
    //   1367: aload #59
    //   1369: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1372: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1375: ifeq -> 1392
    //   1378: aload #59
    //   1380: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1383: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1386: invokevirtual m_19564_ : ()I
    //   1389: goto -> 1393
    //   1392: iconst_0
    //   1393: i2d
    //   1394: dcmpl
    //   1395: ifge -> 1407
    //   1398: dload #52
    //   1400: ldc2_w 1.5
    //   1403: dcmpl
    //   1404: ifle -> 1413
    //   1407: iconst_1
    //   1408: istore #19
    //   1410: goto -> 1612
    //   1413: aload #7
    //   1415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1418: ldc 'cnt8'
    //   1420: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1423: ldc2_w 30.0
    //   1426: dcmpl
    //   1427: ifle -> 1433
    //   1430: iconst_1
    //   1431: istore #19
    //   1433: aload #8
    //   1435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1438: ldc_w 'skill'
    //   1441: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1444: dconst_0
    //   1445: dcmpl
    //   1446: ifne -> 1568
    //   1449: aload #8
    //   1451: instanceof net/minecraft/world/entity/LivingEntity
    //   1454: ifeq -> 1501
    //   1457: aload #8
    //   1459: checkcast net/minecraft/world/entity/LivingEntity
    //   1462: astore #60
    //   1464: aload #60
    //   1466: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1469: invokevirtual get : ()Ljava/lang/Object;
    //   1472: checkcast net/minecraft/world/effect/MobEffect
    //   1475: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1478: ifeq -> 1501
    //   1481: aload #60
    //   1483: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1486: invokevirtual get : ()Ljava/lang/Object;
    //   1489: checkcast net/minecraft/world/effect/MobEffect
    //   1492: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1495: invokevirtual m_19557_ : ()I
    //   1498: goto -> 1502
    //   1501: iconst_0
    //   1502: bipush #10
    //   1504: if_icmpgt -> 1565
    //   1507: aload #8
    //   1509: instanceof net/minecraft/world/entity/LivingEntity
    //   1512: ifeq -> 1559
    //   1515: aload #8
    //   1517: checkcast net/minecraft/world/entity/LivingEntity
    //   1520: astore #61
    //   1522: aload #61
    //   1524: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1527: invokevirtual get : ()Ljava/lang/Object;
    //   1530: checkcast net/minecraft/world/effect/MobEffect
    //   1533: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1536: ifeq -> 1559
    //   1539: aload #61
    //   1541: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1544: invokevirtual get : ()Ljava/lang/Object;
    //   1547: checkcast net/minecraft/world/effect/MobEffect
    //   1550: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1553: invokevirtual m_19557_ : ()I
    //   1556: goto -> 1560
    //   1559: iconst_0
    //   1560: bipush #10
    //   1562: if_icmple -> 1568
    //   1565: iconst_1
    //   1566: istore #19
    //   1568: aload #7
    //   1570: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   1573: ifne -> 1612
    //   1576: aload #8
    //   1578: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1581: ldc_w 'skill'
    //   1584: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1587: dconst_0
    //   1588: dcmpl
    //   1589: ifeq -> 1612
    //   1592: aload #7
    //   1594: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1597: ldc 'cnt8'
    //   1599: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1602: ldc2_w 30.0
    //   1605: dcmpg
    //   1606: ifge -> 1612
    //   1609: iconst_0
    //   1610: istore #19
    //   1612: iconst_0
    //   1613: istore #11
    //   1615: iload #19
    //   1617: ifeq -> 2006
    //   1620: iconst_0
    //   1621: istore #58
    //   1623: iload #58
    //   1625: bipush #32
    //   1627: if_icmpge -> 2006
    //   1630: aload #7
    //   1632: astore #59
    //   1634: aload #59
    //   1636: dload #38
    //   1638: invokestatic random : ()D
    //   1641: ldc2_w 0.5
    //   1644: dsub
    //   1645: ldc2_w 90.0
    //   1648: dmul
    //   1649: dload #46
    //   1651: ldc2_w 32.0
    //   1654: dcmpl
    //   1655: ifle -> 1681
    //   1658: ldc2_w 32.0
    //   1661: dload #46
    //   1663: ldc2_w 64.0
    //   1666: invokestatic min : (DD)D
    //   1669: ldc2_w 32.0
    //   1672: dsub
    //   1673: dsub
    //   1674: ldc2_w 32.0
    //   1677: ddiv
    //   1678: goto -> 1693
    //   1681: dload #46
    //   1683: ldc2_w 32.0
    //   1686: invokestatic min : (DD)D
    //   1689: ldc2_w 32.0
    //   1692: ddiv
    //   1693: dmul
    //   1694: dadd
    //   1695: d2f
    //   1696: invokevirtual m_146922_ : (F)V
    //   1699: aload #59
    //   1701: dload #40
    //   1703: d2f
    //   1704: invokevirtual m_146926_ : (F)V
    //   1707: aload #59
    //   1709: aload #59
    //   1711: invokevirtual m_146908_ : ()F
    //   1714: invokevirtual m_5618_ : (F)V
    //   1717: aload #59
    //   1719: aload #59
    //   1721: invokevirtual m_146908_ : ()F
    //   1724: invokevirtual m_5616_ : (F)V
    //   1727: aload #59
    //   1729: aload #59
    //   1731: invokevirtual m_146908_ : ()F
    //   1734: putfield f_19859_ : F
    //   1737: aload #59
    //   1739: aload #59
    //   1741: invokevirtual m_146909_ : ()F
    //   1744: putfield f_19860_ : F
    //   1747: aload #59
    //   1749: instanceof net/minecraft/world/entity/LivingEntity
    //   1752: ifeq -> 1782
    //   1755: aload #59
    //   1757: checkcast net/minecraft/world/entity/LivingEntity
    //   1760: astore #60
    //   1762: aload #60
    //   1764: aload #60
    //   1766: invokevirtual m_146908_ : ()F
    //   1769: putfield f_20884_ : F
    //   1772: aload #60
    //   1774: aload #60
    //   1776: invokevirtual m_146908_ : ()F
    //   1779: putfield f_20886_ : F
    //   1782: iconst_0
    //   1783: istore #59
    //   1785: iload #59
    //   1787: iconst_4
    //   1788: if_icmpge -> 1992
    //   1791: aload #7
    //   1793: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1796: new net/minecraft/world/level/ClipContext
    //   1799: dup
    //   1800: aload #7
    //   1802: fconst_1
    //   1803: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1806: aload #7
    //   1808: fconst_1
    //   1809: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1812: aload #7
    //   1814: fconst_1
    //   1815: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1818: ldc2_w 3.0
    //   1821: dload #52
    //   1823: dmul
    //   1824: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1827: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1830: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   1833: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1836: aload #7
    //   1838: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1841: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1844: invokevirtual m_6662_ : ()Lnet/minecraft/world/phys/HitResult$Type;
    //   1847: getstatic net/minecraft/world/phys/HitResult$Type.BLOCK : Lnet/minecraft/world/phys/HitResult$Type;
    //   1850: if_acmpne -> 1980
    //   1853: aload #7
    //   1855: invokevirtual m_146909_ : ()F
    //   1858: ldc_w 90.0
    //   1861: fcmpl
    //   1862: iflt -> 1868
    //   1865: goto -> 1992
    //   1868: aload #7
    //   1870: astore #60
    //   1872: aload #60
    //   1874: aload #7
    //   1876: invokevirtual m_146908_ : ()F
    //   1879: invokevirtual m_146922_ : (F)V
    //   1882: aload #60
    //   1884: aload #7
    //   1886: invokevirtual m_146909_ : ()F
    //   1889: ldc_w 10.0
    //   1892: fsub
    //   1893: ldc_w 90.0
    //   1896: invokestatic max : (FF)F
    //   1899: invokevirtual m_146926_ : (F)V
    //   1902: aload #60
    //   1904: aload #60
    //   1906: invokevirtual m_146908_ : ()F
    //   1909: invokevirtual m_5618_ : (F)V
    //   1912: aload #60
    //   1914: aload #60
    //   1916: invokevirtual m_146908_ : ()F
    //   1919: invokevirtual m_5616_ : (F)V
    //   1922: aload #60
    //   1924: aload #60
    //   1926: invokevirtual m_146908_ : ()F
    //   1929: putfield f_19859_ : F
    //   1932: aload #60
    //   1934: aload #60
    //   1936: invokevirtual m_146909_ : ()F
    //   1939: putfield f_19860_ : F
    //   1942: aload #60
    //   1944: instanceof net/minecraft/world/entity/LivingEntity
    //   1947: ifeq -> 1977
    //   1950: aload #60
    //   1952: checkcast net/minecraft/world/entity/LivingEntity
    //   1955: astore #61
    //   1957: aload #61
    //   1959: aload #61
    //   1961: invokevirtual m_146908_ : ()F
    //   1964: putfield f_20884_ : F
    //   1967: aload #61
    //   1969: aload #61
    //   1971: invokevirtual m_146908_ : ()F
    //   1974: putfield f_20886_ : F
    //   1977: goto -> 1986
    //   1980: iconst_1
    //   1981: istore #11
    //   1983: goto -> 1992
    //   1986: iinc #59, 1
    //   1989: goto -> 1785
    //   1992: iload #11
    //   1994: ifeq -> 2000
    //   1997: goto -> 2006
    //   2000: iinc #58, 1
    //   2003: goto -> 1623
    //   2006: iload #11
    //   2008: ifeq -> 2016
    //   2011: iload #18
    //   2013: ifeq -> 2507
    //   2016: iconst_0
    //   2017: istore #58
    //   2019: iload #58
    //   2021: bipush #32
    //   2023: if_icmpge -> 2507
    //   2026: dload #46
    //   2028: ldc2_w 8.0
    //   2031: dcmpg
    //   2032: ifge -> 2147
    //   2035: aload #7
    //   2037: astore #59
    //   2039: aload #59
    //   2041: dload #38
    //   2043: ldc2_w 180.0
    //   2046: dadd
    //   2047: invokestatic random : ()D
    //   2050: ldc2_w 0.5
    //   2053: dsub
    //   2054: ldc2_w 180.0
    //   2057: dmul
    //   2058: dadd
    //   2059: d2f
    //   2060: invokevirtual m_146922_ : (F)V
    //   2063: aload #59
    //   2065: fconst_0
    //   2066: invokevirtual m_146926_ : (F)V
    //   2069: aload #59
    //   2071: aload #59
    //   2073: invokevirtual m_146908_ : ()F
    //   2076: invokevirtual m_5618_ : (F)V
    //   2079: aload #59
    //   2081: aload #59
    //   2083: invokevirtual m_146908_ : ()F
    //   2086: invokevirtual m_5616_ : (F)V
    //   2089: aload #59
    //   2091: aload #59
    //   2093: invokevirtual m_146908_ : ()F
    //   2096: putfield f_19859_ : F
    //   2099: aload #59
    //   2101: aload #59
    //   2103: invokevirtual m_146909_ : ()F
    //   2106: putfield f_19860_ : F
    //   2109: aload #59
    //   2111: instanceof net/minecraft/world/entity/LivingEntity
    //   2114: ifeq -> 2144
    //   2117: aload #59
    //   2119: checkcast net/minecraft/world/entity/LivingEntity
    //   2122: astore #60
    //   2124: aload #60
    //   2126: aload #60
    //   2128: invokevirtual m_146908_ : ()F
    //   2131: putfield f_20884_ : F
    //   2134: aload #60
    //   2136: aload #60
    //   2138: invokevirtual m_146908_ : ()F
    //   2141: putfield f_20886_ : F
    //   2144: goto -> 2283
    //   2147: aload #7
    //   2149: astore #59
    //   2151: aload #59
    //   2153: dload #38
    //   2155: aload #7
    //   2157: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2160: ldc_w 'cnt_target'
    //   2163: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2166: ldc2_w 100.0
    //   2169: drem
    //   2170: ldc2_w 50.0
    //   2173: dcmpg
    //   2174: ifge -> 2182
    //   2177: bipush #90
    //   2179: goto -> 2184
    //   2182: bipush #-90
    //   2184: i2d
    //   2185: dadd
    //   2186: invokestatic random : ()D
    //   2189: ldc2_w 0.5
    //   2192: dsub
    //   2193: ldc2_w 90.0
    //   2196: dmul
    //   2197: dadd
    //   2198: d2f
    //   2199: invokevirtual m_146922_ : (F)V
    //   2202: aload #59
    //   2204: fconst_0
    //   2205: invokevirtual m_146926_ : (F)V
    //   2208: aload #59
    //   2210: aload #59
    //   2212: invokevirtual m_146908_ : ()F
    //   2215: invokevirtual m_5618_ : (F)V
    //   2218: aload #59
    //   2220: aload #59
    //   2222: invokevirtual m_146908_ : ()F
    //   2225: invokevirtual m_5616_ : (F)V
    //   2228: aload #59
    //   2230: aload #59
    //   2232: invokevirtual m_146908_ : ()F
    //   2235: putfield f_19859_ : F
    //   2238: aload #59
    //   2240: aload #59
    //   2242: invokevirtual m_146909_ : ()F
    //   2245: putfield f_19860_ : F
    //   2248: aload #59
    //   2250: instanceof net/minecraft/world/entity/LivingEntity
    //   2253: ifeq -> 2283
    //   2256: aload #59
    //   2258: checkcast net/minecraft/world/entity/LivingEntity
    //   2261: astore #60
    //   2263: aload #60
    //   2265: aload #60
    //   2267: invokevirtual m_146908_ : ()F
    //   2270: putfield f_20884_ : F
    //   2273: aload #60
    //   2275: aload #60
    //   2277: invokevirtual m_146908_ : ()F
    //   2280: putfield f_20886_ : F
    //   2283: iconst_0
    //   2284: istore #59
    //   2286: iload #59
    //   2288: iconst_4
    //   2289: if_icmpge -> 2493
    //   2292: aload #7
    //   2294: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2297: new net/minecraft/world/level/ClipContext
    //   2300: dup
    //   2301: aload #7
    //   2303: fconst_1
    //   2304: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2307: aload #7
    //   2309: fconst_1
    //   2310: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2313: aload #7
    //   2315: fconst_1
    //   2316: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2319: ldc2_w 3.0
    //   2322: dload #52
    //   2324: dmul
    //   2325: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2328: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2331: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2334: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2337: aload #7
    //   2339: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2342: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2345: invokevirtual m_6662_ : ()Lnet/minecraft/world/phys/HitResult$Type;
    //   2348: getstatic net/minecraft/world/phys/HitResult$Type.BLOCK : Lnet/minecraft/world/phys/HitResult$Type;
    //   2351: if_acmpne -> 2481
    //   2354: aload #7
    //   2356: invokevirtual m_146909_ : ()F
    //   2359: ldc_w 90.0
    //   2362: fcmpl
    //   2363: iflt -> 2369
    //   2366: goto -> 2493
    //   2369: aload #7
    //   2371: astore #60
    //   2373: aload #60
    //   2375: aload #7
    //   2377: invokevirtual m_146908_ : ()F
    //   2380: invokevirtual m_146922_ : (F)V
    //   2383: aload #60
    //   2385: aload #7
    //   2387: invokevirtual m_146909_ : ()F
    //   2390: ldc_w 10.0
    //   2393: fsub
    //   2394: ldc_w 90.0
    //   2397: invokestatic max : (FF)F
    //   2400: invokevirtual m_146926_ : (F)V
    //   2403: aload #60
    //   2405: aload #60
    //   2407: invokevirtual m_146908_ : ()F
    //   2410: invokevirtual m_5618_ : (F)V
    //   2413: aload #60
    //   2415: aload #60
    //   2417: invokevirtual m_146908_ : ()F
    //   2420: invokevirtual m_5616_ : (F)V
    //   2423: aload #60
    //   2425: aload #60
    //   2427: invokevirtual m_146908_ : ()F
    //   2430: putfield f_19859_ : F
    //   2433: aload #60
    //   2435: aload #60
    //   2437: invokevirtual m_146909_ : ()F
    //   2440: putfield f_19860_ : F
    //   2443: aload #60
    //   2445: instanceof net/minecraft/world/entity/LivingEntity
    //   2448: ifeq -> 2478
    //   2451: aload #60
    //   2453: checkcast net/minecraft/world/entity/LivingEntity
    //   2456: astore #61
    //   2458: aload #61
    //   2460: aload #61
    //   2462: invokevirtual m_146908_ : ()F
    //   2465: putfield f_20884_ : F
    //   2468: aload #61
    //   2470: aload #61
    //   2472: invokevirtual m_146908_ : ()F
    //   2475: putfield f_20886_ : F
    //   2478: goto -> 2487
    //   2481: iconst_1
    //   2482: istore #11
    //   2484: goto -> 2493
    //   2487: iinc #59, 1
    //   2490: goto -> 2286
    //   2493: iload #11
    //   2495: ifeq -> 2501
    //   2498: goto -> 2507
    //   2501: iinc #58, 1
    //   2504: goto -> 2019
    //   2507: aload #7
    //   2509: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2512: ldc_w 'x_power'
    //   2515: aload #7
    //   2517: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2520: getfield f_82479_ : D
    //   2523: ldc2_w 3.0
    //   2526: dmul
    //   2527: dload #52
    //   2529: dmul
    //   2530: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2533: aload #7
    //   2535: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2538: ldc_w 'y_power'
    //   2541: aload #7
    //   2543: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2546: getfield f_82480_ : D
    //   2549: ldc2_w 3.0
    //   2552: dmul
    //   2553: dload #52
    //   2555: dmul
    //   2556: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2559: aload #7
    //   2561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2564: ldc_w 'z_power'
    //   2567: aload #7
    //   2569: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2572: getfield f_82481_ : D
    //   2575: ldc2_w 3.0
    //   2578: dmul
    //   2579: dload #52
    //   2581: dmul
    //   2582: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2585: aload #7
    //   2587: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2590: aload #7
    //   2592: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2595: ldc_w 'x_power'
    //   2598: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2601: aload #7
    //   2603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2606: ldc_w 'x_power'
    //   2609: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2612: dmul
    //   2613: aload #7
    //   2615: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2618: ldc_w 'y_power'
    //   2621: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2624: aload #7
    //   2626: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2629: ldc_w 'y_power'
    //   2632: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2635: dmul
    //   2636: dadd
    //   2637: aload #7
    //   2639: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2642: ldc_w 'z_power'
    //   2645: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2648: aload #7
    //   2650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2653: ldc_w 'z_power'
    //   2656: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2659: dmul
    //   2660: dadd
    //   2661: invokestatic sqrt : (D)D
    //   2664: dstore #28
    //   2666: dload #28
    //   2668: ldc2_w 2.0
    //   2671: dmul
    //   2672: dstore #28
    //   2674: iload #10
    //   2676: ifeq -> 3971
    //   2679: aload #7
    //   2681: iconst_1
    //   2682: invokevirtual m_6858_ : (Z)V
    //   2685: aload #7
    //   2687: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2690: ldc_w 'x_power'
    //   2693: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2696: dload #28
    //   2698: dconst_1
    //   2699: dmul
    //   2700: ddiv
    //   2701: dstore #30
    //   2703: aload #7
    //   2705: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2708: ldc_w 'y_power'
    //   2711: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2714: dload #28
    //   2716: dconst_1
    //   2717: dmul
    //   2718: ddiv
    //   2719: dstore #32
    //   2721: aload #7
    //   2723: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2726: ldc_w 'z_power'
    //   2729: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2732: dload #28
    //   2734: dconst_1
    //   2735: dmul
    //   2736: ddiv
    //   2737: dstore #34
    //   2739: aload #7
    //   2741: invokevirtual m_20185_ : ()D
    //   2744: dstore #20
    //   2746: aload #7
    //   2748: invokevirtual m_20186_ : ()D
    //   2751: dstore #22
    //   2753: aload #7
    //   2755: invokevirtual m_20189_ : ()D
    //   2758: dstore #24
    //   2760: dconst_0
    //   2761: dstore #46
    //   2763: iconst_0
    //   2764: istore #58
    //   2766: iload #58
    //   2768: dload #28
    //   2770: dconst_1
    //   2771: invokestatic max : (DD)D
    //   2774: invokestatic round : (D)J
    //   2777: l2i
    //   2778: if_icmpge -> 2970
    //   2781: dload #46
    //   2783: dconst_1
    //   2784: dadd
    //   2785: dstore #46
    //   2787: iconst_1
    //   2788: istore #11
    //   2790: aload_0
    //   2791: dload #20
    //   2793: dload #30
    //   2795: dadd
    //   2796: dload #22
    //   2798: dload #32
    //   2800: dadd
    //   2801: dload #24
    //   2803: dload #34
    //   2805: dadd
    //   2806: dload #54
    //   2808: dload #56
    //   2810: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2813: ifne -> 2840
    //   2816: dload #20
    //   2818: dload #30
    //   2820: dadd
    //   2821: dstore #20
    //   2823: dload #22
    //   2825: dload #32
    //   2827: dadd
    //   2828: dstore #22
    //   2830: dload #24
    //   2832: dload #34
    //   2834: dadd
    //   2835: dstore #24
    //   2837: goto -> 2964
    //   2840: dconst_0
    //   2841: dstore #36
    //   2843: iconst_0
    //   2844: istore #11
    //   2846: iconst_0
    //   2847: istore #59
    //   2849: iload #59
    //   2851: dload #46
    //   2853: dconst_1
    //   2854: dmul
    //   2855: invokestatic round : (D)J
    //   2858: l2i
    //   2859: if_icmpge -> 2956
    //   2862: dload #36
    //   2864: dconst_1
    //   2865: dadd
    //   2866: dstore #36
    //   2868: aload_0
    //   2869: dload #20
    //   2871: dload #30
    //   2873: dadd
    //   2874: dload #22
    //   2876: dload #32
    //   2878: dadd
    //   2879: dload #36
    //   2881: dadd
    //   2882: dload #24
    //   2884: dload #34
    //   2886: dadd
    //   2887: dload #54
    //   2889: dload #56
    //   2891: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2894: ifne -> 2950
    //   2897: aload_0
    //   2898: dload #20
    //   2900: dload #22
    //   2902: dload #32
    //   2904: dadd
    //   2905: dload #36
    //   2907: dadd
    //   2908: dload #24
    //   2910: dload #54
    //   2912: dload #56
    //   2914: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2917: ifne -> 2950
    //   2920: iconst_1
    //   2921: istore #11
    //   2923: dload #20
    //   2925: dload #30
    //   2927: dadd
    //   2928: dstore #20
    //   2930: dload #22
    //   2932: dload #32
    //   2934: dadd
    //   2935: dload #36
    //   2937: dadd
    //   2938: dstore #22
    //   2940: dload #24
    //   2942: dload #34
    //   2944: dadd
    //   2945: dstore #24
    //   2947: goto -> 2956
    //   2950: iinc #59, 1
    //   2953: goto -> 2849
    //   2956: iload #11
    //   2958: ifne -> 2964
    //   2961: goto -> 2970
    //   2964: iinc #58, 1
    //   2967: goto -> 2766
    //   2970: iload #11
    //   2972: ifne -> 2987
    //   2975: dload #46
    //   2977: dload #28
    //   2979: ldc2_w 0.5
    //   2982: dmul
    //   2983: dcmpl
    //   2984: iflt -> 3004
    //   2987: iconst_0
    //   2988: istore #11
    //   2990: dload #20
    //   2992: dload #22
    //   2994: dload #24
    //   2996: aload #7
    //   2998: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   3001: goto -> 3007
    //   3004: iconst_1
    //   3005: istore #11
    //   3007: iload #11
    //   3009: ifeq -> 3142
    //   3012: aload #7
    //   3014: astore #58
    //   3016: aload #58
    //   3018: aload #7
    //   3020: invokevirtual m_146908_ : ()F
    //   3023: ldc_w 180.0
    //   3026: fadd
    //   3027: f2d
    //   3028: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3031: ldc2_w -90.0
    //   3034: ldc2_w 90.0
    //   3037: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3040: dadd
    //   3041: d2f
    //   3042: invokevirtual m_146922_ : (F)V
    //   3045: aload #58
    //   3047: ldc_w -1.0
    //   3050: aload #7
    //   3052: invokevirtual m_146909_ : ()F
    //   3055: fmul
    //   3056: f2d
    //   3057: ldc2_w 22.5
    //   3060: invokestatic max : (DD)D
    //   3063: d2f
    //   3064: invokevirtual m_146926_ : (F)V
    //   3067: aload #58
    //   3069: aload #58
    //   3071: invokevirtual m_146908_ : ()F
    //   3074: invokevirtual m_5618_ : (F)V
    //   3077: aload #58
    //   3079: aload #58
    //   3081: invokevirtual m_146908_ : ()F
    //   3084: invokevirtual m_5616_ : (F)V
    //   3087: aload #58
    //   3089: aload #58
    //   3091: invokevirtual m_146908_ : ()F
    //   3094: putfield f_19859_ : F
    //   3097: aload #58
    //   3099: aload #58
    //   3101: invokevirtual m_146909_ : ()F
    //   3104: putfield f_19860_ : F
    //   3107: aload #58
    //   3109: instanceof net/minecraft/world/entity/LivingEntity
    //   3112: ifeq -> 3142
    //   3115: aload #58
    //   3117: checkcast net/minecraft/world/entity/LivingEntity
    //   3120: astore #59
    //   3122: aload #59
    //   3124: aload #59
    //   3126: invokevirtual m_146908_ : ()F
    //   3129: putfield f_20884_ : F
    //   3132: aload #59
    //   3134: aload #59
    //   3136: invokevirtual m_146908_ : ()F
    //   3139: putfield f_20886_ : F
    //   3142: aload #7
    //   3144: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3147: ldc_w 'x_power'
    //   3150: aload #7
    //   3152: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3155: getfield f_82479_ : D
    //   3158: ldc2_w 3.0
    //   3161: dmul
    //   3162: dload #52
    //   3164: dmul
    //   3165: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3168: aload #7
    //   3170: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3173: ldc_w 'y_power'
    //   3176: aload #7
    //   3178: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3181: getfield f_82480_ : D
    //   3184: ldc2_w 3.0
    //   3187: dmul
    //   3188: dload #52
    //   3190: dmul
    //   3191: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3194: aload #7
    //   3196: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3199: ldc_w 'z_power'
    //   3202: aload #7
    //   3204: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3207: getfield f_82481_ : D
    //   3210: ldc2_w 3.0
    //   3213: dmul
    //   3214: dload #52
    //   3216: dmul
    //   3217: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3220: aload #7
    //   3222: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   3225: aload #7
    //   3227: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3230: ldc_w 'x_power'
    //   3233: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3236: aload #7
    //   3238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3241: ldc_w 'x_power'
    //   3244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3247: dmul
    //   3248: aload #7
    //   3250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3253: ldc_w 'y_power'
    //   3256: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3259: aload #7
    //   3261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3264: ldc_w 'y_power'
    //   3267: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3270: dmul
    //   3271: dadd
    //   3272: aload #7
    //   3274: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3277: ldc_w 'z_power'
    //   3280: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3283: aload #7
    //   3285: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3288: ldc_w 'z_power'
    //   3291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3294: dmul
    //   3295: dadd
    //   3296: invokestatic sqrt : (D)D
    //   3299: dstore #28
    //   3301: dload #28
    //   3303: ldc2_w 2.0
    //   3306: dmul
    //   3307: dstore #28
    //   3309: dload #28
    //   3311: dconst_0
    //   3312: dcmpl
    //   3313: ifle -> 3971
    //   3316: aload #7
    //   3318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3321: ldc_w 'x_power'
    //   3324: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3327: dload #28
    //   3329: dconst_1
    //   3330: dmul
    //   3331: ddiv
    //   3332: dstore #30
    //   3334: aload #7
    //   3336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3339: ldc_w 'y_power'
    //   3342: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3345: dload #28
    //   3347: dconst_1
    //   3348: dmul
    //   3349: ddiv
    //   3350: dstore #32
    //   3352: aload #7
    //   3354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3357: ldc_w 'z_power'
    //   3360: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3363: dload #28
    //   3365: dconst_1
    //   3366: dmul
    //   3367: ddiv
    //   3368: dstore #34
    //   3370: iconst_0
    //   3371: istore #58
    //   3373: iload #58
    //   3375: dload #28
    //   3377: dconst_1
    //   3378: dmul
    //   3379: dconst_1
    //   3380: invokestatic max : (DD)D
    //   3383: invokestatic round : (D)J
    //   3386: l2i
    //   3387: if_icmpge -> 3971
    //   3390: aload #7
    //   3392: invokevirtual m_20185_ : ()D
    //   3395: dstore #20
    //   3397: aload #7
    //   3399: invokevirtual m_20186_ : ()D
    //   3402: dstore #22
    //   3404: aload #7
    //   3406: invokevirtual m_20189_ : ()D
    //   3409: dstore #24
    //   3411: iconst_1
    //   3412: istore #11
    //   3414: dconst_0
    //   3415: dstore #36
    //   3417: aload_0
    //   3418: dload #20
    //   3420: dload #30
    //   3422: dadd
    //   3423: dload #22
    //   3425: dload #32
    //   3427: dadd
    //   3428: dload #24
    //   3430: dload #34
    //   3432: dadd
    //   3433: dload #54
    //   3435: dload #56
    //   3437: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   3440: ifeq -> 3536
    //   3443: iconst_0
    //   3444: istore #11
    //   3446: iconst_0
    //   3447: istore #59
    //   3449: iload #59
    //   3451: dload #28
    //   3453: dconst_1
    //   3454: dmul
    //   3455: dconst_1
    //   3456: invokestatic max : (DD)D
    //   3459: invokestatic round : (D)J
    //   3462: l2i
    //   3463: if_icmpge -> 3536
    //   3466: dload #36
    //   3468: dconst_1
    //   3469: dadd
    //   3470: dstore #36
    //   3472: aload_0
    //   3473: dload #20
    //   3475: dload #30
    //   3477: dadd
    //   3478: dload #22
    //   3480: dload #32
    //   3482: dadd
    //   3483: dload #36
    //   3485: dadd
    //   3486: dload #24
    //   3488: dload #34
    //   3490: dadd
    //   3491: dload #54
    //   3493: dload #56
    //   3495: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   3498: ifne -> 3530
    //   3501: aload_0
    //   3502: dload #20
    //   3504: dload #22
    //   3506: dload #32
    //   3508: dadd
    //   3509: dload #36
    //   3511: dadd
    //   3512: dload #24
    //   3514: dload #54
    //   3516: dload #56
    //   3518: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   3521: ifne -> 3530
    //   3524: iconst_1
    //   3525: istore #11
    //   3527: goto -> 3536
    //   3530: iinc #59, 1
    //   3533: goto -> 3449
    //   3536: iload #11
    //   3538: ifeq -> 3971
    //   3541: dload #22
    //   3543: dload #32
    //   3545: dadd
    //   3546: dload #36
    //   3548: dadd
    //   3549: dstore #22
    //   3551: aload #7
    //   3553: astore #59
    //   3555: aload #59
    //   3557: dload #20
    //   3559: dload #22
    //   3561: dload #24
    //   3563: invokevirtual m_6021_ : (DDD)V
    //   3566: aload #59
    //   3568: instanceof net/minecraft/server/level/ServerPlayer
    //   3571: ifeq -> 3605
    //   3574: aload #59
    //   3576: checkcast net/minecraft/server/level/ServerPlayer
    //   3579: astore #60
    //   3581: aload #60
    //   3583: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3586: dload #20
    //   3588: dload #22
    //   3590: dload #24
    //   3592: aload #59
    //   3594: invokevirtual m_146908_ : ()F
    //   3597: aload #59
    //   3599: invokevirtual m_146909_ : ()F
    //   3602: invokevirtual m_9774_ : (DDDFF)V
    //   3605: aload_0
    //   3606: aload #7
    //   3608: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   3611: ifeq -> 3678
    //   3614: dload #22
    //   3616: dload #32
    //   3618: dload #36
    //   3620: dadd
    //   3621: dsub
    //   3622: dstore #22
    //   3624: aload #7
    //   3626: astore #59
    //   3628: aload #59
    //   3630: dload #20
    //   3632: dload #22
    //   3634: dload #24
    //   3636: invokevirtual m_6021_ : (DDD)V
    //   3639: aload #59
    //   3641: instanceof net/minecraft/server/level/ServerPlayer
    //   3644: ifeq -> 3678
    //   3647: aload #59
    //   3649: checkcast net/minecraft/server/level/ServerPlayer
    //   3652: astore #60
    //   3654: aload #60
    //   3656: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3659: dload #20
    //   3661: dload #22
    //   3663: dload #24
    //   3665: aload #59
    //   3667: invokevirtual m_146908_ : ()F
    //   3670: aload #59
    //   3672: invokevirtual m_146909_ : ()F
    //   3675: invokevirtual m_9774_ : (DDDFF)V
    //   3678: dload #24
    //   3680: dload #34
    //   3682: dadd
    //   3683: dstore #24
    //   3685: aload #7
    //   3687: astore #59
    //   3689: aload #59
    //   3691: dload #20
    //   3693: dload #22
    //   3695: dload #24
    //   3697: invokevirtual m_6021_ : (DDD)V
    //   3700: aload #59
    //   3702: instanceof net/minecraft/server/level/ServerPlayer
    //   3705: ifeq -> 3739
    //   3708: aload #59
    //   3710: checkcast net/minecraft/server/level/ServerPlayer
    //   3713: astore #60
    //   3715: aload #60
    //   3717: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3720: dload #20
    //   3722: dload #22
    //   3724: dload #24
    //   3726: aload #59
    //   3728: invokevirtual m_146908_ : ()F
    //   3731: aload #59
    //   3733: invokevirtual m_146909_ : ()F
    //   3736: invokevirtual m_9774_ : (DDDFF)V
    //   3739: aload_0
    //   3740: aload #7
    //   3742: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   3745: ifeq -> 3809
    //   3748: dload #24
    //   3750: dload #34
    //   3752: dsub
    //   3753: dstore #24
    //   3755: aload #7
    //   3757: astore #59
    //   3759: aload #59
    //   3761: dload #20
    //   3763: dload #22
    //   3765: dload #24
    //   3767: invokevirtual m_6021_ : (DDD)V
    //   3770: aload #59
    //   3772: instanceof net/minecraft/server/level/ServerPlayer
    //   3775: ifeq -> 3809
    //   3778: aload #59
    //   3780: checkcast net/minecraft/server/level/ServerPlayer
    //   3783: astore #60
    //   3785: aload #60
    //   3787: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3790: dload #20
    //   3792: dload #22
    //   3794: dload #24
    //   3796: aload #59
    //   3798: invokevirtual m_146908_ : ()F
    //   3801: aload #59
    //   3803: invokevirtual m_146909_ : ()F
    //   3806: invokevirtual m_9774_ : (DDDFF)V
    //   3809: dload #20
    //   3811: dload #30
    //   3813: dadd
    //   3814: dstore #20
    //   3816: aload #7
    //   3818: astore #59
    //   3820: aload #59
    //   3822: dload #20
    //   3824: dload #22
    //   3826: dload #24
    //   3828: invokevirtual m_6021_ : (DDD)V
    //   3831: aload #59
    //   3833: instanceof net/minecraft/server/level/ServerPlayer
    //   3836: ifeq -> 3870
    //   3839: aload #59
    //   3841: checkcast net/minecraft/server/level/ServerPlayer
    //   3844: astore #60
    //   3846: aload #60
    //   3848: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3851: dload #20
    //   3853: dload #22
    //   3855: dload #24
    //   3857: aload #59
    //   3859: invokevirtual m_146908_ : ()F
    //   3862: aload #59
    //   3864: invokevirtual m_146909_ : ()F
    //   3867: invokevirtual m_9774_ : (DDDFF)V
    //   3870: aload_0
    //   3871: aload #7
    //   3873: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   3876: ifeq -> 3940
    //   3879: dload #20
    //   3881: dload #30
    //   3883: dsub
    //   3884: dstore #20
    //   3886: aload #7
    //   3888: astore #59
    //   3890: aload #59
    //   3892: dload #20
    //   3894: dload #22
    //   3896: dload #24
    //   3898: invokevirtual m_6021_ : (DDD)V
    //   3901: aload #59
    //   3903: instanceof net/minecraft/server/level/ServerPlayer
    //   3906: ifeq -> 3940
    //   3909: aload #59
    //   3911: checkcast net/minecraft/server/level/ServerPlayer
    //   3914: astore #60
    //   3916: aload #60
    //   3918: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3921: dload #20
    //   3923: dload #22
    //   3925: dload #24
    //   3927: aload #59
    //   3929: invokevirtual m_146908_ : ()F
    //   3932: aload #59
    //   3934: invokevirtual m_146909_ : ()F
    //   3937: invokevirtual m_9774_ : (DDDFF)V
    //   3940: aload_0
    //   3941: aload #7
    //   3943: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   3946: ldc2_w 3.0
    //   3949: dcmpg
    //   3950: ifge -> 3965
    //   3953: iconst_1
    //   3954: istore #12
    //   3956: iconst_1
    //   3957: istore #13
    //   3959: iconst_1
    //   3960: istore #9
    //   3962: goto -> 3971
    //   3965: iinc #58, 1
    //   3968: goto -> 3373
    //   3971: aload #7
    //   3973: invokevirtual m_20096_ : ()Z
    //   3976: ifeq -> 4009
    //   3979: aload #7
    //   3981: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3984: ldc_w 'y_power'
    //   3987: aload #7
    //   3989: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3992: ldc_w 'y_power'
    //   3995: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3998: dconst_0
    //   3999: invokestatic max : (DD)D
    //   4002: ldc2_w 0.05
    //   4005: dadd
    //   4006: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4009: iload #16
    //   4011: ifeq -> 4203
    //   4014: aload #7
    //   4016: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4019: ldc_w 'y_power'
    //   4022: aload #7
    //   4024: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4027: ldc_w 'y_power'
    //   4030: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4033: dconst_0
    //   4034: invokestatic max : (DD)D
    //   4037: ldc2_w 0.05
    //   4040: dadd
    //   4041: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4044: aload_0
    //   4045: instanceof net/minecraft/world/level/Level
    //   4048: ifeq -> 4143
    //   4051: aload_0
    //   4052: checkcast net/minecraft/world/level/Level
    //   4055: astore #58
    //   4057: aload #58
    //   4059: invokevirtual m_5776_ : ()Z
    //   4062: ifne -> 4107
    //   4065: aload #58
    //   4067: aconst_null
    //   4068: dload_1
    //   4069: dload_3
    //   4070: dload #5
    //   4072: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4075: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4078: new net/minecraft/resources/ResourceLocation
    //   4081: dup
    //   4082: ldc_w 'entity.player.splash.high_speed'
    //   4085: invokespecial <init> : (Ljava/lang/String;)V
    //   4088: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4093: checkcast net/minecraft/sounds/SoundEvent
    //   4096: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4099: fconst_1
    //   4100: fconst_2
    //   4101: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4104: goto -> 4143
    //   4107: aload #58
    //   4109: dload_1
    //   4110: dload_3
    //   4111: dload #5
    //   4113: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4116: new net/minecraft/resources/ResourceLocation
    //   4119: dup
    //   4120: ldc_w 'entity.player.splash.high_speed'
    //   4123: invokespecial <init> : (Ljava/lang/String;)V
    //   4126: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4131: checkcast net/minecraft/sounds/SoundEvent
    //   4134: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4137: fconst_1
    //   4138: fconst_2
    //   4139: iconst_0
    //   4140: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4143: aload_0
    //   4144: instanceof net/minecraft/server/level/ServerLevel
    //   4147: ifeq -> 4200
    //   4150: aload_0
    //   4151: checkcast net/minecraft/server/level/ServerLevel
    //   4154: astore #58
    //   4156: aload #58
    //   4158: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_WATER : Lnet/minecraftforge/registries/RegistryObject;
    //   4161: invokevirtual get : ()Ljava/lang/Object;
    //   4164: checkcast net/minecraft/core/particles/SimpleParticleType
    //   4167: dload_1
    //   4168: dload_3
    //   4169: dload #5
    //   4171: ldc2_w 2.0
    //   4174: dload #52
    //   4176: dmul
    //   4177: d2i
    //   4178: ldc2_w 0.1
    //   4181: dload #52
    //   4183: dmul
    //   4184: ldc2_w 0.1
    //   4187: ldc2_w 0.1
    //   4190: dload #52
    //   4192: dmul
    //   4193: ldc2_w 0.25
    //   4196: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   4199: pop
    //   4200: goto -> 4254
    //   4203: aload_0
    //   4204: instanceof net/minecraft/server/level/ServerLevel
    //   4207: ifeq -> 4254
    //   4210: aload_0
    //   4211: checkcast net/minecraft/server/level/ServerLevel
    //   4214: astore #58
    //   4216: aload #58
    //   4218: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   4221: dload_1
    //   4222: dload_3
    //   4223: dload #5
    //   4225: ldc2_w 2.0
    //   4228: dload #52
    //   4230: dmul
    //   4231: d2i
    //   4232: ldc2_w 0.1
    //   4235: dload #52
    //   4237: dmul
    //   4238: ldc2_w 0.1
    //   4241: ldc2_w 0.1
    //   4244: dload #52
    //   4246: dmul
    //   4247: ldc2_w 0.25
    //   4250: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   4253: pop
    //   4254: aload #7
    //   4256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4259: ldc_w 'x_power'
    //   4262: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4265: dstore #30
    //   4267: aload #7
    //   4269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4272: ldc_w 'y_power'
    //   4275: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4278: dstore #32
    //   4280: aload #7
    //   4282: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4285: ldc_w 'z_power'
    //   4288: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4291: dstore #34
    //   4293: aload_0
    //   4294: aload #7
    //   4296: invokevirtual m_20185_ : ()D
    //   4299: aload #7
    //   4301: invokevirtual m_20186_ : ()D
    //   4304: aload #7
    //   4306: invokevirtual m_20189_ : ()D
    //   4309: aload #7
    //   4311: dload #30
    //   4313: dload #32
    //   4315: dload #34
    //   4317: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DDD)V
    //   4320: aload #7
    //   4322: new net/minecraft/world/phys/Vec3
    //   4325: dup
    //   4326: dload #30
    //   4328: dload #32
    //   4330: ldc2_w 1.5
    //   4333: dload #52
    //   4335: dmul
    //   4336: invokestatic min : (DD)D
    //   4339: dload #34
    //   4341: invokespecial <init> : (DDD)V
    //   4344: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   4347: aload #7
    //   4349: fconst_0
    //   4350: putfield f_19789_ : F
    //   4353: aload #7
    //   4355: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4358: ldc 'cnt8'
    //   4360: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4363: ldc2_w 120.0
    //   4366: dcmpl
    //   4367: ifgt -> 4383
    //   4370: aload #7
    //   4372: instanceof net/minecraft/world/entity/player/Player
    //   4375: ifne -> 4398
    //   4378: iload #10
    //   4380: ifne -> 4398
    //   4383: aload #7
    //   4385: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4388: ldc_w 'skill'
    //   4391: dconst_0
    //   4392: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4395: goto -> 4885
    //   4398: iload #13
    //   4400: ifeq -> 4541
    //   4403: aload #7
    //   4405: ldc_w 'empty'
    //   4408: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   4411: aload #7
    //   4413: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4416: ldc_w 'cnt1'
    //   4419: ldc2_w 10.0
    //   4422: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4425: aload #7
    //   4427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4430: ldc_w 'cnt2'
    //   4433: dconst_0
    //   4434: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4437: aload #7
    //   4439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4442: ldc 'cnt8'
    //   4444: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4447: ldc2_w 60.0
    //   4450: dcmpg
    //   4451: ifgt -> 4505
    //   4454: aload #7
    //   4456: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4459: ldc 'cnt7'
    //   4461: aload #7
    //   4463: instanceof net/mcreator/jujutsucraft/entity/FushiguroTojiEntity
    //   4466: ifne -> 4477
    //   4469: aload #7
    //   4471: instanceof net/mcreator/jujutsucraft/entity/FushiguroTojiBugEntity
    //   4474: ifeq -> 4489
    //   4477: lconst_1
    //   4478: invokestatic random : ()D
    //   4481: invokestatic round : (D)J
    //   4484: ladd
    //   4485: l2d
    //   4486: goto -> 4499
    //   4489: ldc2_w 3.0
    //   4492: invokestatic random : ()D
    //   4495: dmul
    //   4496: invokestatic ceil : (D)D
    //   4499: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4502: goto -> 4518
    //   4505: aload #7
    //   4507: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4510: ldc 'cnt7'
    //   4512: ldc2_w 3.0
    //   4515: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4518: iload #9
    //   4520: ifeq -> 4885
    //   4523: aload #7
    //   4525: new net/minecraft/world/phys/Vec3
    //   4528: dup
    //   4529: dconst_0
    //   4530: dconst_0
    //   4531: dconst_0
    //   4532: invokespecial <init> : (DDD)V
    //   4535: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   4538: goto -> 4885
    //   4541: iload #12
    //   4543: ifeq -> 4885
    //   4546: aload #7
    //   4548: ldc_w 'empty'
    //   4551: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   4554: aload #7
    //   4556: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4559: ldc_w 'cnt1'
    //   4562: ldc2_w 10.0
    //   4565: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4568: aload #7
    //   4570: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4573: ldc_w 'cnt2'
    //   4576: dconst_0
    //   4577: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4580: aload #7
    //   4582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4585: ldc 'cnt7'
    //   4587: ldc2_w 2.0
    //   4590: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4593: goto -> 4885
    //   4596: aload #7
    //   4598: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4601: ldc_w 'skill'
    //   4604: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4607: dstore #26
    //   4609: aload #7
    //   4611: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4614: ldc 'cnt8'
    //   4616: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4619: dstore #48
    //   4621: aload #8
    //   4623: instanceof net/minecraft/world/entity/LivingEntity
    //   4626: ifeq -> 4672
    //   4629: aload #8
    //   4631: invokevirtual m_20185_ : ()D
    //   4634: dstore #20
    //   4636: aload #8
    //   4638: invokevirtual m_20186_ : ()D
    //   4641: aload #8
    //   4643: invokevirtual m_20206_ : ()F
    //   4646: f2d
    //   4647: ldc2_w 0.75
    //   4650: dmul
    //   4651: dadd
    //   4652: dstore #22
    //   4654: aload #8
    //   4656: invokevirtual m_20189_ : ()D
    //   4659: dstore #24
    //   4661: dload #20
    //   4663: dload #22
    //   4665: dload #24
    //   4667: aload #7
    //   4669: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   4672: aload #7
    //   4674: instanceof net/minecraft/world/entity/LivingEntity
    //   4677: ifeq -> 4725
    //   4680: aload #7
    //   4682: checkcast net/minecraft/world/entity/LivingEntity
    //   4685: astore #58
    //   4687: aload #58
    //   4689: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   4692: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   4695: invokevirtual get : ()Ljava/lang/Object;
    //   4698: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4701: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   4704: ifeq -> 4725
    //   4707: aload #58
    //   4709: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   4712: invokevirtual get : ()Ljava/lang/Object;
    //   4715: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   4718: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   4721: dconst_0
    //   4722: invokevirtual m_22100_ : (D)V
    //   4725: aload #7
    //   4727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4730: ldc 'cnt7'
    //   4732: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4735: dconst_1
    //   4736: dcmpl
    //   4737: ifne -> 4753
    //   4740: aload_0
    //   4741: dload_1
    //   4742: dload_3
    //   4743: dload #5
    //   4745: aload #7
    //   4747: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   4750: goto -> 4810
    //   4753: aload #7
    //   4755: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4758: ldc 'cnt7'
    //   4760: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4763: ldc2_w 2.0
    //   4766: dcmpl
    //   4767: ifne -> 4783
    //   4770: aload_0
    //   4771: dload_1
    //   4772: dload_3
    //   4773: dload #5
    //   4775: aload #7
    //   4777: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   4780: goto -> 4810
    //   4783: aload #7
    //   4785: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4788: ldc 'cnt7'
    //   4790: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4793: ldc2_w 3.0
    //   4796: dcmpl
    //   4797: ifne -> 4810
    //   4800: aload_0
    //   4801: dload_1
    //   4802: dload_3
    //   4803: dload #5
    //   4805: aload #7
    //   4807: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   4810: aload #7
    //   4812: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4815: ldc_w 'skill'
    //   4818: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4821: dconst_0
    //   4822: dcmpl
    //   4823: ifne -> 4885
    //   4826: aload #7
    //   4828: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   4831: aload #7
    //   4833: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4836: ldc_w 'skill'
    //   4839: dload #26
    //   4841: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4844: aload #7
    //   4846: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4849: ldc 'cnt8'
    //   4851: dload #48
    //   4853: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4856: aload #7
    //   4858: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4861: ldc 'cnt8'
    //   4863: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4866: ldc2_w 60.0
    //   4869: dcmpl
    //   4870: iflt -> 4885
    //   4873: aload #7
    //   4875: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4878: ldc_w 'skill'
    //   4881: dconst_0
    //   4882: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4885: aload #7
    //   4887: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4890: ldc 'attack'
    //   4892: iconst_1
    //   4893: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   4896: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #42	-> 0
    //   #43	-> 5
    //   #44	-> 6
    //   #45	-> 9
    //   #46	-> 12
    //   #47	-> 15
    //   #48	-> 18
    //   #49	-> 21
    //   #50	-> 24
    //   #51	-> 27
    //   #52	-> 30
    //   #53	-> 33
    //   #54	-> 36
    //   #55	-> 39
    //   #56	-> 42
    //   #57	-> 45
    //   #58	-> 48
    //   #59	-> 51
    //   #60	-> 54
    //   #61	-> 57
    //   #62	-> 60
    //   #63	-> 63
    //   #64	-> 66
    //   #65	-> 69
    //   #66	-> 72
    //   #67	-> 75
    //   #68	-> 78
    //   #69	-> 81
    //   #70	-> 84
    //   #71	-> 87
    //   #72	-> 90
    //   #73	-> 93
    //   #74	-> 96
    //   #75	-> 99
    //   #76	-> 121
    //   #77	-> 136
    //   #78	-> 144
    //   #79	-> 150
    //   #80	-> 176
    //   #81	-> 196
    //   #82	-> 222
    //   #83	-> 248
    //   #84	-> 274
    //   #85	-> 281
    //   #86	-> 289
    //   #87	-> 297
    //   #88	-> 304
    //   #89	-> 319
    //   #90	-> 332
    //   #91	-> 348
    //   #92	-> 361
    //   #93	-> 374
    //   #94	-> 385
    //   #95	-> 396
    //   #96	-> 407
    //   #98	-> 439
    //   #99	-> 454
    //   #101	-> 457
    //   #102	-> 463
    //   #103	-> 520
    //   #104	-> 577
    //   #105	-> 637
    //   #106	-> 669
    //   #107	-> 700
    //   #108	-> 707
    //   #109	-> 744
    //   #110	-> 766
    //   #111	-> 777
    //   #112	-> 780
    //   #115	-> 783
    //   #116	-> 815
    //   #117	-> 818
    //   #120	-> 821
    //   #122	-> 824
    //   #124	-> 829
    //   #125	-> 842
    //   #126	-> 874
    //   #127	-> 905
    //   #128	-> 912
    //   #129	-> 949
    //   #130	-> 975
    //   #131	-> 986
    //   #132	-> 989
    //   #135	-> 992
    //   #136	-> 1024
    //   #137	-> 1027
    //   #140	-> 1030
    //   #143	-> 1033
    //   #144	-> 1046
    //   #145	-> 1049
    //   #146	-> 1061
    //   #147	-> 1064
    //   #150	-> 1067
    //   #151	-> 1075
    //   #152	-> 1083
    //   #153	-> 1086
    //   #156	-> 1089
    //   #157	-> 1129
    //   #158	-> 1153
    //   #160	-> 1205
    //   #161	-> 1219
    //   #162	-> 1224
    //   #163	-> 1231
    //   #164	-> 1249
    //   #165	-> 1256
    //   #166	-> 1267
    //   #167	-> 1275
    //   #168	-> 1283
    //   #169	-> 1290
    //   #170	-> 1306
    //   #171	-> 1352
    //   #173	-> 1407
    //   #175	-> 1413
    //   #176	-> 1430
    //   #178	-> 1433
    //   #179	-> 1449
    //   #180	-> 1507
    //   #181	-> 1539
    //   #182	-> 1559
    //   #183	-> 1565
    //   #185	-> 1568
    //   #186	-> 1576
    //   #187	-> 1609
    //   #191	-> 1612
    //   #192	-> 1615
    //   #193	-> 1620
    //   #195	-> 1630
    //   #196	-> 1634
    //   #197	-> 1699
    //   #198	-> 1707
    //   #199	-> 1717
    //   #200	-> 1727
    //   #201	-> 1737
    //   #202	-> 1747
    //   #203	-> 1762
    //   #204	-> 1772
    //   #207	-> 1782
    //   #208	-> 1791
    //   #209	-> 1844
    //   #210	-> 1853
    //   #211	-> 1865
    //   #214	-> 1868
    //   #215	-> 1872
    //   #216	-> 1882
    //   #217	-> 1902
    //   #218	-> 1912
    //   #219	-> 1922
    //   #220	-> 1932
    //   #221	-> 1942
    //   #222	-> 1957
    //   #223	-> 1967
    //   #225	-> 1977
    //   #227	-> 1980
    //   #228	-> 1983
    //   #207	-> 1986
    //   #231	-> 1992
    //   #232	-> 1997
    //   #193	-> 2000
    //   #236	-> 2006
    //   #237	-> 2016
    //   #238	-> 2026
    //   #240	-> 2035
    //   #241	-> 2039
    //   #242	-> 2063
    //   #243	-> 2069
    //   #244	-> 2079
    //   #245	-> 2089
    //   #246	-> 2099
    //   #247	-> 2109
    //   #248	-> 2124
    //   #249	-> 2134
    //   #251	-> 2144
    //   #254	-> 2147
    //   #255	-> 2151
    //   #256	-> 2202
    //   #257	-> 2208
    //   #258	-> 2218
    //   #259	-> 2228
    //   #260	-> 2238
    //   #261	-> 2248
    //   #262	-> 2263
    //   #263	-> 2273
    //   #267	-> 2283
    //   #268	-> 2292
    //   #269	-> 2345
    //   #270	-> 2354
    //   #271	-> 2366
    //   #274	-> 2369
    //   #275	-> 2373
    //   #276	-> 2383
    //   #277	-> 2403
    //   #278	-> 2413
    //   #279	-> 2423
    //   #280	-> 2433
    //   #281	-> 2443
    //   #282	-> 2458
    //   #283	-> 2468
    //   #285	-> 2478
    //   #287	-> 2481
    //   #288	-> 2484
    //   #267	-> 2487
    //   #291	-> 2493
    //   #292	-> 2498
    //   #237	-> 2501
    //   #297	-> 2507
    //   #298	-> 2533
    //   #299	-> 2559
    //   #300	-> 2585
    //   #301	-> 2590
    //   #302	-> 2639
    //   #301	-> 2661
    //   #303	-> 2666
    //   #304	-> 2674
    //   #306	-> 2679
    //   #307	-> 2685
    //   #308	-> 2703
    //   #309	-> 2721
    //   #310	-> 2739
    //   #311	-> 2746
    //   #312	-> 2753
    //   #313	-> 2760
    //   #314	-> 2763
    //   #315	-> 2781
    //   #316	-> 2787
    //   #317	-> 2790
    //   #318	-> 2816
    //   #319	-> 2823
    //   #320	-> 2830
    //   #322	-> 2840
    //   #323	-> 2843
    //   #324	-> 2846
    //   #325	-> 2862
    //   #326	-> 2868
    //   #327	-> 2914
    //   #328	-> 2920
    //   #329	-> 2923
    //   #330	-> 2930
    //   #331	-> 2940
    //   #332	-> 2947
    //   #324	-> 2950
    //   #335	-> 2956
    //   #336	-> 2961
    //   #314	-> 2964
    //   #340	-> 2970
    //   #341	-> 2987
    //   #342	-> 2990
    //   #344	-> 3004
    //   #346	-> 3007
    //   #348	-> 3012
    //   #349	-> 3016
    //   #350	-> 3045
    //   #351	-> 3067
    //   #352	-> 3077
    //   #353	-> 3087
    //   #354	-> 3097
    //   #355	-> 3107
    //   #356	-> 3122
    //   #357	-> 3132
    //   #363	-> 3142
    //   #364	-> 3168
    //   #365	-> 3194
    //   #366	-> 3220
    //   #367	-> 3225
    //   #368	-> 3274
    //   #367	-> 3296
    //   #369	-> 3301
    //   #370	-> 3309
    //   #371	-> 3316
    //   #372	-> 3334
    //   #373	-> 3352
    //   #374	-> 3370
    //   #375	-> 3390
    //   #376	-> 3397
    //   #377	-> 3404
    //   #378	-> 3411
    //   #379	-> 3414
    //   #380	-> 3417
    //   #381	-> 3443
    //   #382	-> 3446
    //   #383	-> 3466
    //   #384	-> 3472
    //   #385	-> 3518
    //   #386	-> 3524
    //   #387	-> 3527
    //   #382	-> 3530
    //   #391	-> 3536
    //   #392	-> 3541
    //   #394	-> 3551
    //   #395	-> 3555
    //   #396	-> 3566
    //   #397	-> 3581
    //   #399	-> 3605
    //   #400	-> 3614
    //   #402	-> 3624
    //   #403	-> 3628
    //   #404	-> 3639
    //   #405	-> 3654
    //   #408	-> 3678
    //   #410	-> 3685
    //   #411	-> 3689
    //   #412	-> 3700
    //   #413	-> 3715
    //   #415	-> 3739
    //   #416	-> 3748
    //   #418	-> 3755
    //   #419	-> 3759
    //   #420	-> 3770
    //   #421	-> 3785
    //   #424	-> 3809
    //   #426	-> 3816
    //   #427	-> 3820
    //   #428	-> 3831
    //   #429	-> 3846
    //   #431	-> 3870
    //   #432	-> 3879
    //   #434	-> 3886
    //   #435	-> 3890
    //   #436	-> 3901
    //   #437	-> 3916
    //   #440	-> 3940
    //   #441	-> 3953
    //   #442	-> 3956
    //   #443	-> 3959
    //   #444	-> 3962
    //   #374	-> 3965
    //   #454	-> 3971
    //   #455	-> 3979
    //   #457	-> 4009
    //   #458	-> 4014
    //   #459	-> 4044
    //   #460	-> 4057
    //   #461	-> 4065
    //   #463	-> 4107
    //   #466	-> 4143
    //   #467	-> 4156
    //   #469	-> 4203
    //   #470	-> 4216
    //   #472	-> 4254
    //   #473	-> 4267
    //   #474	-> 4280
    //   #475	-> 4293
    //   #476	-> 4320
    //   #477	-> 4347
    //   #479	-> 4353
    //   #480	-> 4383
    //   #482	-> 4398
    //   #483	-> 4403
    //   #484	-> 4411
    //   #485	-> 4425
    //   #486	-> 4437
    //   #487	-> 4454
    //   #489	-> 4505
    //   #491	-> 4518
    //   #492	-> 4523
    //   #494	-> 4541
    //   #495	-> 4546
    //   #496	-> 4554
    //   #497	-> 4568
    //   #498	-> 4580
    //   #502	-> 4596
    //   #503	-> 4609
    //   #504	-> 4621
    //   #505	-> 4629
    //   #506	-> 4636
    //   #507	-> 4654
    //   #508	-> 4661
    //   #510	-> 4672
    //   #511	-> 4707
    //   #512	-> 4725
    //   #513	-> 4740
    //   #514	-> 4753
    //   #515	-> 4770
    //   #516	-> 4783
    //   #517	-> 4800
    //   #519	-> 4810
    //   #520	-> 4826
    //   #521	-> 4831
    //   #522	-> 4844
    //   #523	-> 4856
    //   #524	-> 4873
    //   #528	-> 4885
    //   #529	-> 4896
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   136	8	58	_entity	Lnet/minecraft/world/entity/Mob;
    //   165	31	58	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   211	37	58	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   263	8	58	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   798	11	62	_projEnt	Lnet/minecraft/world/entity/projectile/Projectile;
    //   700	121	61	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   637	187	58	_center	Lnet/minecraft/world/phys/Vec3;
    //   669	155	59	_entfound	Ljava/util/List;
    //   1007	11	62	_projEnt	Lnet/minecraft/world/entity/projectile/Projectile;
    //   905	125	61	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   842	191	58	_center	Lnet/minecraft/world/phys/Vec3;
    //   874	159	59	_entfound	Ljava/util/List;
    //   1104	17	58	_livEnt42	Lnet/minecraft/world/entity/LivingEntity;
    //   1136	17	59	_livEnt43	Lnet/minecraft/world/entity/LivingEntity;
    //   1321	25	58	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1367	25	59	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1464	37	60	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1522	37	61	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1762	20	60	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1634	148	59	_ent	Lnet/minecraft/world/entity/Entity;
    //   1957	20	61	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1872	105	60	_ent	Lnet/minecraft/world/entity/Entity;
    //   1785	207	59	index1	I
    //   1623	383	58	index0	I
    //   2124	20	60	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2039	105	59	_ent	Lnet/minecraft/world/entity/Entity;
    //   2263	20	60	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2151	132	59	_ent	Lnet/minecraft/world/entity/Entity;
    //   2458	20	61	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2373	105	60	_ent	Lnet/minecraft/world/entity/Entity;
    //   2286	207	59	index3	I
    //   2019	488	58	index2	I
    //   2849	107	59	index5	I
    //   2766	204	58	index4	I
    //   3122	20	59	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3016	126	58	_ent	Lnet/minecraft/world/entity/Entity;
    //   3449	87	59	index7	I
    //   3581	24	60	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   3555	50	59	_ent	Lnet/minecraft/world/entity/Entity;
    //   3654	24	60	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   3628	50	59	_ent	Lnet/minecraft/world/entity/Entity;
    //   3715	24	60	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   3689	50	59	_ent	Lnet/minecraft/world/entity/Entity;
    //   3785	24	60	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   3759	50	59	_ent	Lnet/minecraft/world/entity/Entity;
    //   3846	24	60	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   3820	50	59	_ent	Lnet/minecraft/world/entity/Entity;
    //   3916	24	60	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   3890	50	59	_ent	Lnet/minecraft/world/entity/Entity;
    //   3373	598	58	index6	I
    //   4057	86	58	_level	Lnet/minecraft/world/level/Level;
    //   4156	44	58	_level	Lnet/minecraft/server/level/ServerLevel;
    //   4216	38	58	_level	Lnet/minecraft/server/level/ServerLevel;
    //   4687	38	58	_livingEntity165	Lnet/minecraft/world/entity/LivingEntity;
    //   0	4897	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	4897	1	x	D
    //   0	4897	3	y	D
    //   0	4897	5	z	D
    //   0	4897	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	4888	8	target_entity	Lnet/minecraft/world/entity/Entity;
    //   12	4885	9	stop	Z
    //   15	4882	10	targeting	Z
    //   18	4879	11	logic_a	Z
    //   21	4876	12	danger	Z
    //   24	4873	13	rotate	Z
    //   27	4870	14	avoidance	Z
    //   30	4867	15	logic_b	Z
    //   33	4864	16	water	Z
    //   36	4861	17	stopHighSpeed	Z
    //   39	4858	18	move_avoid	Z
    //   42	4855	19	move_attack	Z
    //   45	4852	20	x_pos	D
    //   48	4849	22	y_pos	D
    //   51	4846	24	z_pos	D
    //   54	4843	26	old_skill	D
    //   57	4840	28	speed	D
    //   60	4837	30	vx	D
    //   63	4834	32	vy	D
    //   66	4831	34	vz	D
    //   69	4828	36	y_fix	D
    //   72	4825	38	yaw	D
    //   75	4822	40	pitch	D
    //   78	4819	42	old_mode	D
    //   81	4816	44	y_fix_height	D
    //   84	4813	46	num1	D
    //   87	4810	48	cnt8	D
    //   90	4807	50	distance	D
    //   93	4804	52	range	D
    //   96	4801	54	bbHeight	D
    //   99	4798	56	bbWidth	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   669	155	59	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   874	159	59	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackTackleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */