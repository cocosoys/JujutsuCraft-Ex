package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIRatProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: dconst_0
    //   13: dstore #10
    //   15: dconst_0
    //   16: dstore #12
    //   18: dconst_0
    //   19: dstore #14
    //   21: dconst_0
    //   22: dstore #16
    //   24: dconst_0
    //   25: dstore #18
    //   27: aload #7
    //   29: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   32: dstore #18
    //   34: ldc2_w 0.5
    //   37: dstore #12
    //   39: aload #7
    //   41: invokevirtual m_6084_ : ()Z
    //   44: ifeq -> 1278
    //   47: aload_0
    //   48: dload_1
    //   49: dload_3
    //   50: dload #5
    //   52: aload #7
    //   54: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   57: aload #7
    //   59: instanceof net/minecraft/world/entity/LivingEntity
    //   62: ifeq -> 111
    //   65: aload #7
    //   67: checkcast net/minecraft/world/entity/LivingEntity
    //   70: astore #20
    //   72: aload #20
    //   74: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   77: invokevirtual m_5776_ : ()Z
    //   80: ifne -> 111
    //   83: aload #20
    //   85: new net/minecraft/world/effect/MobEffectInstance
    //   88: dup
    //   89: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   92: invokevirtual get : ()Ljava/lang/Object;
    //   95: checkcast net/minecraft/world/effect/MobEffect
    //   98: bipush #20
    //   100: bipush #9
    //   102: iconst_0
    //   103: iconst_0
    //   104: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   107: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   110: pop
    //   111: aload #7
    //   113: instanceof net/minecraft/world/entity/LivingEntity
    //   116: ifeq -> 143
    //   119: aload #7
    //   121: checkcast net/minecraft/world/entity/LivingEntity
    //   124: astore #20
    //   126: aload #20
    //   128: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   131: invokevirtual get : ()Ljava/lang/Object;
    //   134: checkcast net/minecraft/world/effect/MobEffect
    //   137: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   140: ifne -> 167
    //   143: aload #7
    //   145: instanceof net/minecraft/world/entity/LivingEntity
    //   148: ifeq -> 167
    //   151: aload #7
    //   153: checkcast net/minecraft/world/entity/LivingEntity
    //   156: astore #21
    //   158: aload #21
    //   160: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   163: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   166: pop
    //   167: aload #7
    //   169: instanceof net/minecraft/world/entity/LivingEntity
    //   172: ifeq -> 193
    //   175: aload #7
    //   177: checkcast net/minecraft/world/entity/LivingEntity
    //   180: astore #20
    //   182: aload #20
    //   184: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   187: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   190: ifne -> 240
    //   193: aload #7
    //   195: instanceof net/minecraft/world/entity/LivingEntity
    //   198: ifeq -> 240
    //   201: aload #7
    //   203: checkcast net/minecraft/world/entity/LivingEntity
    //   206: astore #21
    //   208: aload #21
    //   210: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   213: invokevirtual m_5776_ : ()Z
    //   216: ifne -> 240
    //   219: aload #21
    //   221: new net/minecraft/world/effect/MobEffectInstance
    //   224: dup
    //   225: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   228: ldc 2147483647
    //   230: iconst_1
    //   231: iconst_0
    //   232: iconst_0
    //   233: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   236: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   239: pop
    //   240: aload #7
    //   242: instanceof net/minecraft/world/entity/LivingEntity
    //   245: ifeq -> 266
    //   248: aload #7
    //   250: checkcast net/minecraft/world/entity/LivingEntity
    //   253: astore #20
    //   255: aload #20
    //   257: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   260: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   263: ifne -> 313
    //   266: aload #7
    //   268: instanceof net/minecraft/world/entity/LivingEntity
    //   271: ifeq -> 313
    //   274: aload #7
    //   276: checkcast net/minecraft/world/entity/LivingEntity
    //   279: astore #21
    //   281: aload #21
    //   283: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   286: invokevirtual m_5776_ : ()Z
    //   289: ifne -> 313
    //   292: aload #21
    //   294: new net/minecraft/world/effect/MobEffectInstance
    //   297: dup
    //   298: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   301: ldc 2147483647
    //   303: iconst_0
    //   304: iconst_0
    //   305: iconst_0
    //   306: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   309: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   312: pop
    //   313: aload #7
    //   315: instanceof net/mcreator/jujutsucraft/entity/EntityTsuchigumoEntity
    //   318: ifne -> 1278
    //   321: aload_0
    //   322: aload #7
    //   324: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   327: ifeq -> 1278
    //   330: aload #7
    //   332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   335: ldc 'NameRanged_ranged'
    //   337: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   340: dconst_0
    //   341: dcmpl
    //   342: ifeq -> 1278
    //   345: aload_0
    //   346: aload #7
    //   348: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   351: ldc 'OWNER_UUID'
    //   353: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   356: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   359: astore #8
    //   361: aload #8
    //   363: instanceof net/minecraft/world/entity/LivingEntity
    //   366: ifeq -> 1278
    //   369: aload #7
    //   371: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   374: ldc 'skill'
    //   376: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   379: ldc2_w -900.0
    //   382: dcmpl
    //   383: ifle -> 552
    //   386: aload #7
    //   388: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   391: ldc 'skill'
    //   393: ldc2_w 2306.0
    //   396: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   399: aload #7
    //   401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   404: ldc 'Damage'
    //   406: ldc2_w 6.0
    //   409: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   412: aload #7
    //   414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   417: ldc 'Range'
    //   419: fconst_2
    //   420: aload #7
    //   422: invokevirtual m_20205_ : ()F
    //   425: fadd
    //   426: f2d
    //   427: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   430: aload #7
    //   432: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   435: ldc 'knockback'
    //   437: ldc2_w 0.1
    //   440: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   443: aload #7
    //   445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   448: ldc 'effect'
    //   450: dconst_1
    //   451: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   454: aload_0
    //   455: aload #7
    //   457: invokevirtual m_20185_ : ()D
    //   460: aload #7
    //   462: invokevirtual m_20186_ : ()D
    //   465: aload #7
    //   467: invokevirtual m_20206_ : ()F
    //   470: f2d
    //   471: ldc2_w 0.5
    //   474: dmul
    //   475: dadd
    //   476: aload #7
    //   478: invokevirtual m_20189_ : ()D
    //   481: aload #7
    //   483: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   486: aload #7
    //   488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   491: ldc 'skill'
    //   493: dconst_0
    //   494: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   497: aload #7
    //   499: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   502: ldc 'cnt_life'
    //   504: aload #7
    //   506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   509: ldc 'cnt_life'
    //   511: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   514: dconst_1
    //   515: dadd
    //   516: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   519: aload #7
    //   521: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   524: ldc 'cnt_life'
    //   526: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   529: ldc2_w 120.0
    //   532: dcmpl
    //   533: ifle -> 552
    //   536: aload #7
    //   538: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   541: invokevirtual m_5776_ : ()Z
    //   544: ifne -> 552
    //   547: aload #7
    //   549: invokevirtual m_146870_ : ()V
    //   552: aload #7
    //   554: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   557: ldc 'cnt_x'
    //   559: aload #7
    //   561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   564: ldc 'cnt_x'
    //   566: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   569: dconst_1
    //   570: dadd
    //   571: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   574: aload #7
    //   576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   579: ldc 'skill'
    //   581: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   584: ldc2_w -900.0
    //   587: dcmpl
    //   588: ifle -> 1278
    //   591: aload #7
    //   593: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   596: ldc 'cnt_x'
    //   598: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   601: ldc2_w 10.0
    //   604: dcmpl
    //   605: ifle -> 1278
    //   608: aload #7
    //   610: invokevirtual m_20096_ : ()Z
    //   613: ifeq -> 1278
    //   616: aload #7
    //   618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   621: ldc 'cnt_x'
    //   623: invokestatic random : ()D
    //   626: ldc2_w 5.0
    //   629: dmul
    //   630: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   633: aload #7
    //   635: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   638: ldc 'friend_num'
    //   640: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   643: dconst_0
    //   644: dcmpl
    //   645: ifeq -> 1278
    //   648: aload #7
    //   650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   653: ldc 'friend_num'
    //   655: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   658: aload #8
    //   660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   663: ldc 'friend_num'
    //   665: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   668: dcmpl
    //   669: ifne -> 1037
    //   672: iconst_1
    //   673: istore #9
    //   675: aload #8
    //   677: instanceof net/minecraft/world/entity/Mob
    //   680: ifeq -> 698
    //   683: aload #8
    //   685: checkcast net/minecraft/world/entity/Mob
    //   688: astore #20
    //   690: aload #20
    //   692: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   695: goto -> 699
    //   698: aconst_null
    //   699: instanceof net/minecraft/world/entity/LivingEntity
    //   702: ifeq -> 836
    //   705: aload #8
    //   707: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   710: ldc 'cnt_target'
    //   712: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   715: ldc2_w 6.0
    //   718: dcmpl
    //   719: ifle -> 836
    //   722: aload #7
    //   724: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   727: ldc 'x_pos'
    //   729: aload #8
    //   731: instanceof net/minecraft/world/entity/Mob
    //   734: ifeq -> 752
    //   737: aload #8
    //   739: checkcast net/minecraft/world/entity/Mob
    //   742: astore #21
    //   744: aload #21
    //   746: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   749: goto -> 753
    //   752: aconst_null
    //   753: invokevirtual m_20185_ : ()D
    //   756: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   759: aload #7
    //   761: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   764: ldc 'y_pos'
    //   766: aload #8
    //   768: instanceof net/minecraft/world/entity/Mob
    //   771: ifeq -> 789
    //   774: aload #8
    //   776: checkcast net/minecraft/world/entity/Mob
    //   779: astore #21
    //   781: aload #21
    //   783: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   786: goto -> 790
    //   789: aconst_null
    //   790: invokevirtual m_20186_ : ()D
    //   793: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   796: aload #7
    //   798: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   801: ldc 'z_pos'
    //   803: aload #8
    //   805: instanceof net/minecraft/world/entity/Mob
    //   808: ifeq -> 826
    //   811: aload #8
    //   813: checkcast net/minecraft/world/entity/Mob
    //   816: astore #21
    //   818: aload #21
    //   820: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   823: goto -> 827
    //   826: aconst_null
    //   827: invokevirtual m_20189_ : ()D
    //   830: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   833: goto -> 1037
    //   836: aload #7
    //   838: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   841: ldc 'x_pos'
    //   843: aload #8
    //   845: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   848: new net/minecraft/world/level/ClipContext
    //   851: dup
    //   852: aload #8
    //   854: fconst_1
    //   855: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   858: aload #8
    //   860: fconst_1
    //   861: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   864: aload #8
    //   866: fconst_1
    //   867: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   870: ldc2_w 32.0
    //   873: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   876: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   879: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   882: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   885: aload #8
    //   887: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   890: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   893: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   896: invokevirtual m_123341_ : ()I
    //   899: i2d
    //   900: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   903: aload #7
    //   905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   908: ldc 'y_pos'
    //   910: aload #8
    //   912: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   915: new net/minecraft/world/level/ClipContext
    //   918: dup
    //   919: aload #8
    //   921: fconst_1
    //   922: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   925: aload #8
    //   927: fconst_1
    //   928: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   931: aload #8
    //   933: fconst_1
    //   934: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   937: ldc2_w 32.0
    //   940: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   943: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   946: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   949: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   952: aload #8
    //   954: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   957: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   960: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   963: invokevirtual m_123342_ : ()I
    //   966: i2d
    //   967: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   970: aload #7
    //   972: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   975: ldc 'z_pos'
    //   977: aload #8
    //   979: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   982: new net/minecraft/world/level/ClipContext
    //   985: dup
    //   986: aload #8
    //   988: fconst_1
    //   989: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   992: aload #8
    //   994: fconst_1
    //   995: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   998: aload #8
    //   1000: fconst_1
    //   1001: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1004: ldc2_w 32.0
    //   1007: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1010: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1013: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1016: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1019: aload #8
    //   1021: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1024: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1027: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1030: invokevirtual m_123343_ : ()I
    //   1033: i2d
    //   1034: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1037: iload #9
    //   1039: ifeq -> 1278
    //   1042: aload #7
    //   1044: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1047: ldc 'x_pos'
    //   1049: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1052: aload #7
    //   1054: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1057: ldc 'y_pos'
    //   1059: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1062: aload #7
    //   1064: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1067: ldc 'z_pos'
    //   1069: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1072: aload #7
    //   1074: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1077: aload #7
    //   1079: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1082: ldc 'x_pos'
    //   1084: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1087: aload #7
    //   1089: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1092: ldc 'y_pos'
    //   1094: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1097: aload #7
    //   1099: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1102: ldc 'z_pos'
    //   1104: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1107: aload #7
    //   1109: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1112: aload #7
    //   1114: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1117: new net/minecraft/world/level/ClipContext
    //   1120: dup
    //   1121: aload #7
    //   1123: fconst_1
    //   1124: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1127: aload #7
    //   1129: fconst_1
    //   1130: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1133: aload #7
    //   1135: fconst_1
    //   1136: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1139: ldc2_w 4.0
    //   1142: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1145: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1148: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   1151: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1154: aload #7
    //   1156: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1159: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1162: invokevirtual m_6662_ : ()Lnet/minecraft/world/phys/HitResult$Type;
    //   1165: getstatic net/minecraft/world/phys/HitResult$Type.BLOCK : Lnet/minecraft/world/phys/HitResult$Type;
    //   1168: if_acmpne -> 1204
    //   1171: aload #7
    //   1173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1176: ldc_w 'y_power'
    //   1179: aload #7
    //   1181: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1184: ldc_w 'y_power'
    //   1187: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1190: ldc2_w 0.5
    //   1193: dconst_1
    //   1194: dload #12
    //   1196: ddiv
    //   1197: dmul
    //   1198: invokestatic max : (DD)D
    //   1201: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1204: aload #7
    //   1206: new net/minecraft/world/phys/Vec3
    //   1209: dup
    //   1210: aload #7
    //   1212: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1215: ldc_w 'x_power'
    //   1218: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1221: dload #12
    //   1223: dmul
    //   1224: aload #7
    //   1226: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1229: ldc_w 'y_power'
    //   1232: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1235: dload #12
    //   1237: dmul
    //   1238: aload #7
    //   1240: instanceof net/mcreator/jujutsucraft/entity/CockroachesEntity
    //   1243: ifeq -> 1252
    //   1246: ldc2_w 0.1
    //   1249: goto -> 1255
    //   1252: ldc2_w 0.25
    //   1255: invokestatic max : (DD)D
    //   1258: aload #7
    //   1260: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1263: ldc_w 'z_power'
    //   1266: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1269: dload #12
    //   1271: dmul
    //   1272: invokespecial <init> : (DDD)V
    //   1275: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1278: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #19	-> 0
    //   #20	-> 5
    //   #21	-> 6
    //   #22	-> 9
    //   #23	-> 12
    //   #24	-> 15
    //   #25	-> 18
    //   #26	-> 21
    //   #27	-> 24
    //   #28	-> 27
    //   #29	-> 34
    //   #30	-> 39
    //   #31	-> 47
    //   #32	-> 57
    //   #33	-> 83
    //   #34	-> 111
    //   #35	-> 143
    //   #36	-> 158
    //   #38	-> 167
    //   #39	-> 193
    //   #40	-> 219
    //   #42	-> 240
    //   #43	-> 266
    //   #44	-> 292
    //   #46	-> 313
    //   #47	-> 321
    //   #48	-> 345
    //   #49	-> 361
    //   #50	-> 369
    //   #51	-> 386
    //   #52	-> 399
    //   #53	-> 412
    //   #54	-> 430
    //   #55	-> 443
    //   #56	-> 454
    //   #57	-> 486
    //   #58	-> 497
    //   #59	-> 519
    //   #60	-> 536
    //   #61	-> 547
    //   #64	-> 552
    //   #65	-> 574
    //   #66	-> 591
    //   #67	-> 616
    //   #68	-> 633
    //   #69	-> 648
    //   #70	-> 672
    //   #71	-> 675
    //   #72	-> 722
    //   #73	-> 759
    //   #74	-> 796
    //   #76	-> 836
    //   #77	-> 855
    //   #78	-> 893
    //   #76	-> 900
    //   #79	-> 903
    //   #80	-> 922
    //   #81	-> 960
    //   #79	-> 967
    //   #82	-> 970
    //   #83	-> 989
    //   #84	-> 1027
    //   #82	-> 1034
    //   #87	-> 1037
    //   #88	-> 1042
    //   #89	-> 1077
    //   #90	-> 1112
    //   #91	-> 1162
    //   #92	-> 1171
    //   #94	-> 1204
    //   #95	-> 1260
    //   #94	-> 1275
    //   #104	-> 1278
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   72	39	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   126	17	20	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   158	9	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   182	11	20	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   208	32	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   255	11	20	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   281	32	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   690	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   744	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   781	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   818	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   0	1279	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1279	1	x	D
    //   0	1279	3	y	D
    //   0	1279	5	z	D
    //   0	1279	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1270	8	owner_uuid	Lnet/minecraft/world/entity/Entity;
    //   12	1267	9	logic_a	Z
    //   15	1264	10	rnd	D
    //   18	1261	12	speed	D
    //   21	1258	14	lv_df	D
    //   24	1255	16	lv_st	D
    //   27	1252	18	entity_size	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIRatProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */