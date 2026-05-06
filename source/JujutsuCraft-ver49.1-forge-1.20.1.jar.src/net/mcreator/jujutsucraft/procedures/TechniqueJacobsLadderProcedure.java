package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueJacobsLadderProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: dconst_0
    //   10: dstore #4
    //   12: dconst_0
    //   13: dstore #6
    //   15: dconst_0
    //   16: dstore #8
    //   18: dconst_0
    //   19: dstore #10
    //   21: dconst_0
    //   22: dstore #12
    //   24: dconst_0
    //   25: dstore #14
    //   27: dconst_0
    //   28: dstore #16
    //   30: dconst_0
    //   31: dstore #18
    //   33: dconst_0
    //   34: dstore #20
    //   36: dconst_0
    //   37: dstore #22
    //   39: aload_1
    //   40: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   43: ldc 'cnt1'
    //   45: aload_1
    //   46: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   49: ldc 'cnt1'
    //   51: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   54: dconst_1
    //   55: dadd
    //   56: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   59: aload_1
    //   60: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   63: ldc 'cnt2'
    //   65: aload_1
    //   66: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   69: ldc 'cnt2'
    //   71: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   74: dconst_1
    //   75: dadd
    //   76: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   79: aload_1
    //   80: instanceof net/minecraft/world/entity/Mob
    //   83: ifeq -> 100
    //   86: aload_1
    //   87: checkcast net/minecraft/world/entity/Mob
    //   90: astore #24
    //   92: aload #24
    //   94: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   97: goto -> 101
    //   100: aconst_null
    //   101: instanceof net/minecraft/world/entity/LivingEntity
    //   104: ifeq -> 375
    //   107: aload_1
    //   108: instanceof net/minecraft/world/entity/Mob
    //   111: ifeq -> 128
    //   114: aload_1
    //   115: checkcast net/minecraft/world/entity/Mob
    //   118: astore #25
    //   120: aload #25
    //   122: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   125: goto -> 129
    //   128: aconst_null
    //   129: invokevirtual m_20185_ : ()D
    //   132: aload_1
    //   133: instanceof net/minecraft/world/entity/Mob
    //   136: ifeq -> 153
    //   139: aload_1
    //   140: checkcast net/minecraft/world/entity/Mob
    //   143: astore #26
    //   145: aload #26
    //   147: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   150: goto -> 154
    //   153: aconst_null
    //   154: invokevirtual m_20186_ : ()D
    //   157: aload_1
    //   158: instanceof net/minecraft/world/entity/Mob
    //   161: ifeq -> 178
    //   164: aload_1
    //   165: checkcast net/minecraft/world/entity/Mob
    //   168: astore #25
    //   170: aload #25
    //   172: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   175: goto -> 179
    //   178: aconst_null
    //   179: invokevirtual m_20206_ : ()F
    //   182: f2d
    //   183: ldc2_w 0.5
    //   186: dmul
    //   187: dadd
    //   188: aload_1
    //   189: instanceof net/minecraft/world/entity/Mob
    //   192: ifeq -> 209
    //   195: aload_1
    //   196: checkcast net/minecraft/world/entity/Mob
    //   199: astore #25
    //   201: aload #25
    //   203: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   206: goto -> 210
    //   209: aconst_null
    //   210: invokevirtual m_20189_ : ()D
    //   213: aload_1
    //   214: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   217: aload_1
    //   218: instanceof net/mcreator/jujutsucraft/entity/KurusuHanaEntity
    //   221: ifeq -> 375
    //   224: aload_0
    //   225: aload_1
    //   226: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   229: dstore #20
    //   231: dload #20
    //   233: ldc2_w 16.0
    //   236: dconst_1
    //   237: aload_1
    //   238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   241: ldc 'cnt6'
    //   243: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   246: ldc2_w 0.1
    //   249: dmul
    //   250: dadd
    //   251: dmul
    //   252: dcmpg
    //   253: iflt -> 309
    //   256: aload_1
    //   257: invokevirtual m_20186_ : ()D
    //   260: aload_1
    //   261: instanceof net/minecraft/world/entity/Mob
    //   264: ifeq -> 281
    //   267: aload_1
    //   268: checkcast net/minecraft/world/entity/Mob
    //   271: astore #25
    //   273: aload #25
    //   275: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   278: goto -> 282
    //   281: aconst_null
    //   282: invokevirtual m_20186_ : ()D
    //   285: ldc2_w 16.0
    //   288: dconst_1
    //   289: aload_1
    //   290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   293: ldc 'cnt6'
    //   295: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   298: ldc2_w 0.1
    //   301: dmul
    //   302: dadd
    //   303: dmul
    //   304: dadd
    //   305: dcmpg
    //   306: ifgt -> 329
    //   309: aload_1
    //   310: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   313: invokevirtual m_7098_ : ()D
    //   316: ldc2_w 0.1
    //   319: dadd
    //   320: dconst_1
    //   321: invokestatic min : (DD)D
    //   324: dstore #18
    //   326: goto -> 348
    //   329: aload_1
    //   330: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   333: invokevirtual m_7098_ : ()D
    //   336: ldc2_w 0.1
    //   339: dsub
    //   340: ldc2_w -1.0
    //   343: invokestatic max : (DD)D
    //   346: dstore #18
    //   348: aload_1
    //   349: new net/minecraft/world/phys/Vec3
    //   352: dup
    //   353: aload_1
    //   354: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   357: invokevirtual m_7096_ : ()D
    //   360: dload #18
    //   362: aload_1
    //   363: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   366: invokevirtual m_7094_ : ()D
    //   369: invokespecial <init> : (DDD)V
    //   372: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   375: aload_1
    //   376: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   379: ldc 'cnt2'
    //   381: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   384: ldc2_w 5.0
    //   387: drem
    //   388: dconst_1
    //   389: dcmpl
    //   390: ifne -> 780
    //   393: ldc2_w 6.0
    //   396: dstore #22
    //   398: iconst_0
    //   399: istore #24
    //   401: iload #24
    //   403: bipush #12
    //   405: if_icmpge -> 744
    //   408: aload_1
    //   409: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   412: new net/minecraft/world/level/ClipContext
    //   415: dup
    //   416: aload_1
    //   417: fconst_1
    //   418: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   421: aload_1
    //   422: fconst_1
    //   423: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   426: aload_1
    //   427: fconst_1
    //   428: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   431: dload #22
    //   433: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   436: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   439: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   442: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   445: aload_1
    //   446: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   449: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   452: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   455: invokevirtual m_123341_ : ()I
    //   458: i2d
    //   459: dstore #4
    //   461: aload_1
    //   462: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   465: new net/minecraft/world/level/ClipContext
    //   468: dup
    //   469: aload_1
    //   470: fconst_1
    //   471: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   474: aload_1
    //   475: fconst_1
    //   476: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   479: aload_1
    //   480: fconst_1
    //   481: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   484: dload #22
    //   486: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   489: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   492: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   495: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   498: aload_1
    //   499: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   502: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   505: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   508: invokevirtual m_123342_ : ()I
    //   511: i2d
    //   512: dstore #6
    //   514: aload_1
    //   515: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   518: new net/minecraft/world/level/ClipContext
    //   521: dup
    //   522: aload_1
    //   523: fconst_1
    //   524: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   527: aload_1
    //   528: fconst_1
    //   529: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   532: aload_1
    //   533: fconst_1
    //   534: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   537: dload #22
    //   539: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   542: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   545: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   548: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   551: aload_1
    //   552: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   555: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   558: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   561: invokevirtual m_123343_ : ()I
    //   564: i2d
    //   565: dstore #8
    //   567: new net/minecraft/world/phys/Vec3
    //   570: dup
    //   571: dload #4
    //   573: dload #6
    //   575: dload #8
    //   577: invokespecial <init> : (DDD)V
    //   580: astore #25
    //   582: aload_0
    //   583: ldc net/minecraft/world/entity/Entity
    //   585: new net/minecraft/world/phys/AABB
    //   588: dup
    //   589: aload #25
    //   591: aload #25
    //   593: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   596: ldc2_w 6.0
    //   599: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   602: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   607: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   612: astore #26
    //   614: aload #26
    //   616: invokeinterface iterator : ()Ljava/util/Iterator;
    //   621: astore #27
    //   623: aload #27
    //   625: invokeinterface hasNext : ()Z
    //   630: ifeq -> 723
    //   633: aload #27
    //   635: invokeinterface next : ()Ljava/lang/Object;
    //   640: checkcast net/minecraft/world/entity/Entity
    //   643: astore #28
    //   645: aload_1
    //   646: aload #28
    //   648: if_acmpeq -> 720
    //   651: aload #28
    //   653: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   656: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   659: new net/minecraft/resources/ResourceLocation
    //   662: dup
    //   663: ldc 'forge:ranged_ammo'
    //   665: invokespecial <init> : (Ljava/lang/String;)V
    //   668: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   671: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   674: ifne -> 720
    //   677: aload_0
    //   678: aload_1
    //   679: aload #28
    //   681: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   684: ifeq -> 720
    //   687: iconst_1
    //   688: istore_3
    //   689: aload #28
    //   691: invokevirtual m_20185_ : ()D
    //   694: dstore #4
    //   696: aload #28
    //   698: invokevirtual m_20186_ : ()D
    //   701: aload #28
    //   703: invokevirtual m_20206_ : ()F
    //   706: f2d
    //   707: dadd
    //   708: dstore #6
    //   710: aload #28
    //   712: invokevirtual m_20189_ : ()D
    //   715: dstore #8
    //   717: goto -> 723
    //   720: goto -> 623
    //   723: iload_3
    //   724: ifeq -> 730
    //   727: goto -> 744
    //   730: dload #22
    //   732: ldc2_w 6.0
    //   735: dadd
    //   736: dstore #22
    //   738: iinc #24, 1
    //   741: goto -> 401
    //   744: aload_1
    //   745: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   748: ldc_w 'x_pos'
    //   751: dload #4
    //   753: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   756: aload_1
    //   757: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   760: ldc_w 'y_pos'
    //   763: dload #6
    //   765: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   768: aload_1
    //   769: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   772: ldc_w 'z_pos'
    //   775: dload #8
    //   777: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   780: aload_1
    //   781: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   784: ldc 'cnt1'
    //   786: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   789: dconst_1
    //   790: dcmpl
    //   791: ifne -> 1034
    //   794: aload_1
    //   795: instanceof net/minecraft/world/entity/LivingEntity
    //   798: ifeq -> 816
    //   801: aload_1
    //   802: checkcast net/minecraft/world/entity/LivingEntity
    //   805: astore #24
    //   807: aload #24
    //   809: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   812: iconst_1
    //   813: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   816: aload_1
    //   817: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   820: ldc_w 'x_pos'
    //   823: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   826: dstore #4
    //   828: aload_1
    //   829: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   832: ldc_w 'y_pos'
    //   835: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   838: ldc2_w 16.0
    //   841: dadd
    //   842: dstore #6
    //   844: aload_1
    //   845: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   848: ldc_w 'z_pos'
    //   851: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   854: dstore #8
    //   856: aload_0
    //   857: instanceof net/minecraft/server/level/ServerLevel
    //   860: ifeq -> 1034
    //   863: aload_0
    //   864: checkcast net/minecraft/server/level/ServerLevel
    //   867: astore #24
    //   869: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_JACOBS_LADDER_CIRCLE : Lnet/minecraftforge/registries/RegistryObject;
    //   872: invokevirtual get : ()Ljava/lang/Object;
    //   875: checkcast net/minecraft/world/entity/EntityType
    //   878: aload #24
    //   880: aconst_null
    //   881: aconst_null
    //   882: dload #4
    //   884: dload #6
    //   886: dload #8
    //   888: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   891: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   894: iconst_0
    //   895: iconst_0
    //   896: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   899: astore #25
    //   901: aload #25
    //   903: ifnull -> 1034
    //   906: aload #25
    //   908: aload_0
    //   909: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   914: invokeinterface m_188501_ : ()F
    //   919: ldc_w 360.0
    //   922: fmul
    //   923: invokevirtual m_146922_ : (F)V
    //   926: aload_1
    //   927: aload #25
    //   929: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   932: aload #25
    //   934: astore #26
    //   936: aload #26
    //   938: aload_1
    //   939: invokevirtual m_146908_ : ()F
    //   942: invokevirtual m_146922_ : (F)V
    //   945: aload #26
    //   947: fconst_0
    //   948: invokevirtual m_146926_ : (F)V
    //   951: aload #26
    //   953: aload #26
    //   955: invokevirtual m_146908_ : ()F
    //   958: invokevirtual m_5618_ : (F)V
    //   961: aload #26
    //   963: aload #26
    //   965: invokevirtual m_146908_ : ()F
    //   968: invokevirtual m_5616_ : (F)V
    //   971: aload #26
    //   973: aload #26
    //   975: invokevirtual m_146908_ : ()F
    //   978: putfield f_19859_ : F
    //   981: aload #26
    //   983: aload #26
    //   985: invokevirtual m_146909_ : ()F
    //   988: putfield f_19860_ : F
    //   991: aload #26
    //   993: instanceof net/minecraft/world/entity/LivingEntity
    //   996: ifeq -> 1026
    //   999: aload #26
    //   1001: checkcast net/minecraft/world/entity/LivingEntity
    //   1004: astore #27
    //   1006: aload #27
    //   1008: aload #27
    //   1010: invokevirtual m_146908_ : ()F
    //   1013: putfield f_20884_ : F
    //   1016: aload #27
    //   1018: aload #27
    //   1020: invokevirtual m_146908_ : ()F
    //   1023: putfield f_20886_ : F
    //   1026: aload #24
    //   1028: aload #25
    //   1030: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1033: pop
    //   1034: aload_1
    //   1035: invokevirtual m_146908_ : ()F
    //   1038: ldc_w 90.0
    //   1041: fadd
    //   1042: f2d
    //   1043: invokestatic toRadians : (D)D
    //   1046: dstore #12
    //   1048: aload_1
    //   1049: invokevirtual m_146909_ : ()F
    //   1052: f2d
    //   1053: invokestatic toRadians : (D)D
    //   1056: dstore #14
    //   1058: aload_1
    //   1059: invokevirtual m_20185_ : ()D
    //   1062: dload #12
    //   1064: invokestatic cos : (D)D
    //   1067: dload #14
    //   1069: invokestatic cos : (D)D
    //   1072: dmul
    //   1073: fconst_1
    //   1074: aload_1
    //   1075: invokevirtual m_20205_ : ()F
    //   1078: fadd
    //   1079: f2d
    //   1080: dmul
    //   1081: dadd
    //   1082: dstore #4
    //   1084: aload_1
    //   1085: invokevirtual m_20186_ : ()D
    //   1088: aload_1
    //   1089: invokevirtual m_20206_ : ()F
    //   1092: f2d
    //   1093: ldc2_w 0.75
    //   1096: dmul
    //   1097: dadd
    //   1098: dload #14
    //   1100: invokestatic sin : (D)D
    //   1103: ldc2_w -1.0
    //   1106: dmul
    //   1107: fconst_1
    //   1108: aload_1
    //   1109: invokevirtual m_20205_ : ()F
    //   1112: fadd
    //   1113: f2d
    //   1114: dmul
    //   1115: dadd
    //   1116: dstore #6
    //   1118: aload_1
    //   1119: invokevirtual m_20189_ : ()D
    //   1122: dload #12
    //   1124: invokestatic sin : (D)D
    //   1127: dload #14
    //   1129: invokestatic cos : (D)D
    //   1132: dmul
    //   1133: fconst_1
    //   1134: aload_1
    //   1135: invokevirtual m_20205_ : ()F
    //   1138: fadd
    //   1139: f2d
    //   1140: dmul
    //   1141: dadd
    //   1142: dstore #8
    //   1144: aload_1
    //   1145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1148: ldc 'cnt1'
    //   1150: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1153: ldc2_w 10.0
    //   1156: dcmpg
    //   1157: ifgt -> 1611
    //   1160: aload_1
    //   1161: instanceof net/minecraft/world/entity/Mob
    //   1164: ifeq -> 1181
    //   1167: aload_1
    //   1168: checkcast net/minecraft/world/entity/Mob
    //   1171: astore #24
    //   1173: aload #24
    //   1175: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1178: goto -> 1182
    //   1181: aconst_null
    //   1182: instanceof net/minecraft/world/entity/LivingEntity
    //   1185: ifeq -> 1335
    //   1188: aload_1
    //   1189: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1192: ldc_w 'PRESS_Z'
    //   1195: iconst_0
    //   1196: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1199: aload_1
    //   1200: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1203: dstore #22
    //   1205: dload #22
    //   1207: ldc2_w 16.0
    //   1210: dcmpl
    //   1211: ifle -> 1225
    //   1214: aload_1
    //   1215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1218: ldc_w 'PRESS_Z'
    //   1221: iconst_1
    //   1222: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1225: aload_1
    //   1226: instanceof net/minecraft/world/entity/Mob
    //   1229: ifeq -> 1246
    //   1232: aload_1
    //   1233: checkcast net/minecraft/world/entity/Mob
    //   1236: astore #25
    //   1238: aload #25
    //   1240: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1243: goto -> 1247
    //   1246: aconst_null
    //   1247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1250: ldc_w 'skill'
    //   1253: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1256: dconst_0
    //   1257: dcmpl
    //   1258: ifeq -> 1308
    //   1261: aload_1
    //   1262: instanceof net/minecraft/world/entity/Mob
    //   1265: ifeq -> 1282
    //   1268: aload_1
    //   1269: checkcast net/minecraft/world/entity/Mob
    //   1272: astore #26
    //   1274: aload #26
    //   1276: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1279: goto -> 1283
    //   1282: aconst_null
    //   1283: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1286: ldc_w 'Damage'
    //   1289: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1292: dconst_0
    //   1293: dcmpl
    //   1294: ifle -> 1308
    //   1297: aload_1
    //   1298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1301: ldc_w 'PRESS_Z'
    //   1304: iconst_0
    //   1305: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1308: aload_1
    //   1309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1312: ldc 'cnt6'
    //   1314: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1317: ldc2_w 5.0
    //   1320: dcmpl
    //   1321: iflt -> 1335
    //   1324: aload_1
    //   1325: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1328: ldc_w 'PRESS_Z'
    //   1331: iconst_0
    //   1332: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1335: aload_1
    //   1336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1339: ldc_w 'PRESS_Z'
    //   1342: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1345: ifeq -> 1372
    //   1348: aload_1
    //   1349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1352: ldc 'cnt1'
    //   1354: aload_1
    //   1355: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1358: ldc 'cnt1'
    //   1360: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1363: ldc2_w 9.0
    //   1366: invokestatic min : (DD)D
    //   1369: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1372: aload_1
    //   1373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1376: ldc 'cnt6'
    //   1378: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1381: ldc2_w 5.0
    //   1384: dcmpg
    //   1385: ifge -> 1488
    //   1388: aload_1
    //   1389: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1392: ldc 'cnt6'
    //   1394: aload_1
    //   1395: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1398: ldc 'cnt6'
    //   1400: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1403: ldc2_w 0.1
    //   1406: dadd
    //   1407: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1410: aload_1
    //   1411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1414: ldc 'cnt6'
    //   1416: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1419: ldc2_w 5.0
    //   1422: dcmpl
    //   1423: iflt -> 1488
    //   1426: aload_1
    //   1427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1430: ldc 'cnt6'
    //   1432: aload_1
    //   1433: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1436: ldc 'cnt6'
    //   1438: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1441: ldc2_w 5.0
    //   1444: invokestatic min : (DD)D
    //   1447: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1450: aload_0
    //   1451: instanceof net/minecraft/world/level/Level
    //   1454: ifeq -> 1488
    //   1457: aload_0
    //   1458: checkcast net/minecraft/world/level/Level
    //   1461: astore #24
    //   1463: aload #24
    //   1465: invokevirtual m_5776_ : ()Z
    //   1468: ifne -> 1488
    //   1471: aload #24
    //   1473: aconst_null
    //   1474: dload #4
    //   1476: dload #6
    //   1478: dload #8
    //   1480: fconst_0
    //   1481: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1484: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1487: pop
    //   1488: aload_1
    //   1489: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1492: ldc 'cnt6'
    //   1494: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1497: ldc2_w 5.0
    //   1500: dcmpl
    //   1501: iflt -> 1559
    //   1504: aload_0
    //   1505: instanceof net/minecraft/server/level/ServerLevel
    //   1508: ifeq -> 1556
    //   1511: aload_0
    //   1512: checkcast net/minecraft/server/level/ServerLevel
    //   1515: astore #24
    //   1517: aload #24
    //   1519: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1522: dload #4
    //   1524: dload #6
    //   1526: dload #8
    //   1528: aload_1
    //   1529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1532: ldc 'cnt6'
    //   1534: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1537: dconst_1
    //   1538: dadd
    //   1539: d2i
    //   1540: ldc2_w 0.25
    //   1543: ldc2_w 0.25
    //   1546: ldc2_w 0.25
    //   1549: ldc2_w 0.5
    //   1552: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1555: pop
    //   1556: goto -> 1611
    //   1559: aload_0
    //   1560: instanceof net/minecraft/server/level/ServerLevel
    //   1563: ifeq -> 1611
    //   1566: aload_0
    //   1567: checkcast net/minecraft/server/level/ServerLevel
    //   1570: astore #24
    //   1572: aload #24
    //   1574: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1577: dload #4
    //   1579: dload #6
    //   1581: dload #8
    //   1583: aload_1
    //   1584: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1587: ldc 'cnt6'
    //   1589: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1592: dconst_1
    //   1593: dadd
    //   1594: d2i
    //   1595: ldc2_w 0.25
    //   1598: ldc2_w 0.25
    //   1601: ldc2_w 0.25
    //   1604: ldc2_w 0.5
    //   1607: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1610: pop
    //   1611: aload_1
    //   1612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1615: ldc 'cnt1'
    //   1617: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1620: ldc2_w 15.0
    //   1623: dcmpl
    //   1624: ifle -> 1638
    //   1627: aload_1
    //   1628: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1631: ldc_w 'skill'
    //   1634: dconst_0
    //   1635: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1638: aload_1
    //   1639: instanceof net/minecraft/world/entity/LivingEntity
    //   1642: ifeq -> 1691
    //   1645: aload_1
    //   1646: checkcast net/minecraft/world/entity/LivingEntity
    //   1649: astore #24
    //   1651: aload #24
    //   1653: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1656: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1659: invokevirtual get : ()Ljava/lang/Object;
    //   1662: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1665: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1668: ifeq -> 1691
    //   1671: aload #24
    //   1673: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1676: invokevirtual get : ()Ljava/lang/Object;
    //   1679: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1682: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1685: ldc2_w -4.0
    //   1688: invokevirtual m_22100_ : (D)V
    //   1691: aload_0
    //   1692: aload_1
    //   1693: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1696: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 4
    //   #30	-> 5
    //   #31	-> 7
    //   #32	-> 9
    //   #33	-> 12
    //   #34	-> 15
    //   #35	-> 18
    //   #36	-> 21
    //   #37	-> 24
    //   #38	-> 27
    //   #39	-> 30
    //   #40	-> 33
    //   #41	-> 36
    //   #42	-> 39
    //   #43	-> 59
    //   #44	-> 79
    //   #45	-> 107
    //   #46	-> 132
    //   #47	-> 188
    //   #45	-> 214
    //   #48	-> 217
    //   #49	-> 224
    //   #50	-> 231
    //   #51	-> 257
    //   #52	-> 309
    //   #54	-> 329
    //   #56	-> 348
    //   #59	-> 375
    //   #60	-> 393
    //   #61	-> 398
    //   #62	-> 408
    //   #63	-> 461
    //   #64	-> 514
    //   #66	-> 567
    //   #67	-> 582
    //   #68	-> 614
    //   #69	-> 645
    //   #70	-> 651
    //   #71	-> 687
    //   #72	-> 689
    //   #73	-> 696
    //   #74	-> 710
    //   #75	-> 717
    //   #78	-> 720
    //   #80	-> 723
    //   #81	-> 727
    //   #83	-> 730
    //   #61	-> 738
    //   #85	-> 744
    //   #86	-> 756
    //   #87	-> 768
    //   #89	-> 780
    //   #90	-> 794
    //   #91	-> 807
    //   #92	-> 816
    //   #93	-> 828
    //   #94	-> 844
    //   #95	-> 856
    //   #96	-> 869
    //   #97	-> 901
    //   #98	-> 906
    //   #99	-> 926
    //   #101	-> 932
    //   #102	-> 936
    //   #103	-> 945
    //   #104	-> 951
    //   #105	-> 961
    //   #106	-> 971
    //   #107	-> 981
    //   #108	-> 991
    //   #109	-> 1006
    //   #110	-> 1016
    //   #113	-> 1026
    //   #117	-> 1034
    //   #118	-> 1048
    //   #119	-> 1058
    //   #120	-> 1084
    //   #121	-> 1118
    //   #122	-> 1144
    //   #123	-> 1160
    //   #124	-> 1188
    //   #125	-> 1199
    //   #126	-> 1205
    //   #127	-> 1214
    //   #129	-> 1225
    //   #130	-> 1261
    //   #131	-> 1297
    //   #133	-> 1308
    //   #134	-> 1324
    //   #137	-> 1335
    //   #138	-> 1348
    //   #140	-> 1372
    //   #141	-> 1388
    //   #142	-> 1410
    //   #143	-> 1426
    //   #144	-> 1450
    //   #145	-> 1471
    //   #148	-> 1488
    //   #149	-> 1504
    //   #150	-> 1517
    //   #152	-> 1559
    //   #153	-> 1572
    //   #156	-> 1611
    //   #157	-> 1627
    //   #159	-> 1638
    //   #160	-> 1671
    //   #161	-> 1691
    //   #162	-> 1696
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   92	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   120	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   145	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   170	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   201	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   273	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   645	75	28	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   582	141	25	_center	Lnet/minecraft/world/phys/Vec3;
    //   614	109	26	_entfound	Ljava/util/List;
    //   401	343	24	index0	I
    //   807	9	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1006	20	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   936	90	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   901	133	25	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   869	165	24	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1173	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1238	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1274	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1463	25	24	_level	Lnet/minecraft/world/level/Level;
    //   1517	39	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1572	39	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1651	40	24	_livingEntity87	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1697	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1697	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1690	2	rotate	Z
    //   9	1688	3	SUCCESS	Z
    //   12	1685	4	x_pos	D
    //   15	1682	6	y_pos	D
    //   18	1679	8	z_pos	D
    //   21	1676	10	HP	D
    //   24	1673	12	yaw	D
    //   27	1670	14	pitch	D
    //   30	1667	16	CNT6	D
    //   33	1664	18	y_velocity	D
    //   36	1661	20	height	D
    //   39	1658	22	dis	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   614	109	26	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueJacobsLadderProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */