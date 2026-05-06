package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class WoodenBallProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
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
    //   27: dconst_0
    //   28: dstore #20
    //   30: dconst_0
    //   31: dstore #22
    //   33: dconst_0
    //   34: dstore #24
    //   36: dconst_0
    //   37: dstore #26
    //   39: dconst_0
    //   40: dstore #28
    //   42: aload #7
    //   44: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   47: ldc 'cnt1'
    //   49: aload #7
    //   51: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   54: ldc 'cnt1'
    //   56: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   59: dconst_1
    //   60: dadd
    //   61: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   64: aload #7
    //   66: instanceof net/minecraft/world/entity/LivingEntity
    //   69: ifeq -> 88
    //   72: aload #7
    //   74: checkcast net/minecraft/world/entity/LivingEntity
    //   77: astore #30
    //   79: aload #30
    //   81: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   84: iconst_1
    //   85: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   88: new net/minecraft/world/phys/Vec3
    //   91: dup
    //   92: dload_1
    //   93: dload_3
    //   94: dload #5
    //   96: invokespecial <init> : (DDD)V
    //   99: astore #30
    //   101: aload_0
    //   102: ldc net/minecraft/world/entity/Entity
    //   104: new net/minecraft/world/phys/AABB
    //   107: dup
    //   108: aload #30
    //   110: aload #30
    //   112: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   115: ldc2_w 64.0
    //   118: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   121: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   126: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   131: astore #31
    //   133: aload #31
    //   135: invokeinterface iterator : ()Ljava/util/Iterator;
    //   140: astore #32
    //   142: aload #32
    //   144: invokeinterface hasNext : ()Z
    //   149: ifeq -> 326
    //   152: aload #32
    //   154: invokeinterface next : ()Ljava/lang/Object;
    //   159: checkcast net/minecraft/world/entity/Entity
    //   162: astore #33
    //   164: aload #33
    //   166: instanceof net/mcreator/jujutsucraft/entity/WoodenBall1Entity
    //   169: ifeq -> 323
    //   172: aload #33
    //   174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   177: ldc 'OWNER_UUID'
    //   179: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   182: aload #7
    //   184: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   187: invokevirtual equals : (Ljava/lang/Object;)Z
    //   190: ifeq -> 323
    //   193: aload #7
    //   195: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   198: ldc 'NameRanged'
    //   200: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   203: aload #33
    //   205: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   208: ldc 'NameRanged_ranged'
    //   210: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   213: dcmpl
    //   214: ifne -> 323
    //   217: aload #33
    //   219: astore #34
    //   221: aload #34
    //   223: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   226: invokevirtual m_5776_ : ()Z
    //   229: ifne -> 323
    //   232: aload #34
    //   234: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   237: ifnull -> 323
    //   240: aload #34
    //   242: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   245: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   248: new net/minecraft/commands/CommandSourceStack
    //   251: dup
    //   252: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   255: aload #34
    //   257: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   260: aload #34
    //   262: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   265: aload #34
    //   267: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   270: instanceof net/minecraft/server/level/ServerLevel
    //   273: ifeq -> 287
    //   276: aload #34
    //   278: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   281: checkcast net/minecraft/server/level/ServerLevel
    //   284: goto -> 288
    //   287: aconst_null
    //   288: iconst_4
    //   289: aload #34
    //   291: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   294: invokeinterface getString : ()Ljava/lang/String;
    //   299: aload #34
    //   301: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   304: aload #34
    //   306: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   309: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   312: aload #34
    //   314: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   317: ldc 'kill @s'
    //   319: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   322: pop
    //   323: goto -> 142
    //   326: aload #7
    //   328: invokevirtual m_146908_ : ()F
    //   331: f2d
    //   332: dstore #16
    //   334: aload #7
    //   336: invokevirtual m_146909_ : ()F
    //   339: f2d
    //   340: dstore #24
    //   342: aload #7
    //   344: astore #30
    //   346: aload #30
    //   348: aload #7
    //   350: invokevirtual m_146908_ : ()F
    //   353: ldc 135.0
    //   355: fadd
    //   356: invokevirtual m_146922_ : (F)V
    //   359: aload #30
    //   361: ldc -22.5
    //   363: invokevirtual m_146926_ : (F)V
    //   366: aload #30
    //   368: aload #30
    //   370: invokevirtual m_146908_ : ()F
    //   373: invokevirtual m_5618_ : (F)V
    //   376: aload #30
    //   378: aload #30
    //   380: invokevirtual m_146908_ : ()F
    //   383: invokevirtual m_5616_ : (F)V
    //   386: aload #30
    //   388: aload #30
    //   390: invokevirtual m_146908_ : ()F
    //   393: putfield f_19859_ : F
    //   396: aload #30
    //   398: aload #30
    //   400: invokevirtual m_146909_ : ()F
    //   403: putfield f_19860_ : F
    //   406: aload #30
    //   408: instanceof net/minecraft/world/entity/LivingEntity
    //   411: ifeq -> 441
    //   414: aload #30
    //   416: checkcast net/minecraft/world/entity/LivingEntity
    //   419: astore #31
    //   421: aload #31
    //   423: aload #31
    //   425: invokevirtual m_146908_ : ()F
    //   428: putfield f_20884_ : F
    //   431: aload #31
    //   433: aload #31
    //   435: invokevirtual m_146908_ : ()F
    //   438: putfield f_20886_ : F
    //   441: dconst_0
    //   442: dstore #18
    //   444: iconst_0
    //   445: istore #30
    //   447: iload #30
    //   449: iconst_3
    //   450: if_icmpge -> 1128
    //   453: aload #7
    //   455: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   458: new net/minecraft/world/level/ClipContext
    //   461: dup
    //   462: aload #7
    //   464: fconst_1
    //   465: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   468: aload #7
    //   470: fconst_1
    //   471: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   474: aload #7
    //   476: fconst_1
    //   477: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   480: ldc2_w 2.0
    //   483: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   486: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   489: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   492: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   495: aload #7
    //   497: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   500: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   503: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   506: invokevirtual m_123341_ : ()I
    //   509: i2d
    //   510: dstore #10
    //   512: aload #7
    //   514: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   517: new net/minecraft/world/level/ClipContext
    //   520: dup
    //   521: aload #7
    //   523: fconst_1
    //   524: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   527: aload #7
    //   529: fconst_1
    //   530: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   533: aload #7
    //   535: fconst_1
    //   536: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   539: ldc2_w 2.0
    //   542: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   545: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   548: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   551: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   554: aload #7
    //   556: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   559: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   562: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   565: invokevirtual m_123342_ : ()I
    //   568: i2d
    //   569: dstore #12
    //   571: aload #7
    //   573: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   576: new net/minecraft/world/level/ClipContext
    //   579: dup
    //   580: aload #7
    //   582: fconst_1
    //   583: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   586: aload #7
    //   588: fconst_1
    //   589: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   592: aload #7
    //   594: fconst_1
    //   595: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   598: ldc2_w 2.0
    //   601: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   604: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   607: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   610: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   613: aload #7
    //   615: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   618: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   621: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   624: invokevirtual m_123343_ : ()I
    //   627: i2d
    //   628: dstore #14
    //   630: aload_0
    //   631: instanceof net/minecraft/server/level/ServerLevel
    //   634: ifeq -> 1016
    //   637: aload_0
    //   638: checkcast net/minecraft/server/level/ServerLevel
    //   641: astore #31
    //   643: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.WOODEN_BALL_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   646: invokevirtual get : ()Ljava/lang/Object;
    //   649: checkcast net/minecraft/world/entity/EntityType
    //   652: aload #31
    //   654: aconst_null
    //   655: aconst_null
    //   656: dload #10
    //   658: dload #12
    //   660: dload #14
    //   662: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   665: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   668: iconst_0
    //   669: iconst_0
    //   670: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   673: astore #32
    //   675: aload #32
    //   677: ifnull -> 1016
    //   680: aload #32
    //   682: aload_0
    //   683: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   688: invokeinterface m_188501_ : ()F
    //   693: ldc_w 360.0
    //   696: fmul
    //   697: invokevirtual m_146922_ : (F)V
    //   700: aload #7
    //   702: aload #32
    //   704: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   707: aload #32
    //   709: astore #33
    //   711: aload #33
    //   713: aload #7
    //   715: invokevirtual m_146908_ : ()F
    //   718: invokevirtual m_146922_ : (F)V
    //   721: aload #33
    //   723: aload #7
    //   725: invokevirtual m_146909_ : ()F
    //   728: invokevirtual m_146926_ : (F)V
    //   731: aload #33
    //   733: aload #33
    //   735: invokevirtual m_146908_ : ()F
    //   738: invokevirtual m_5618_ : (F)V
    //   741: aload #33
    //   743: aload #33
    //   745: invokevirtual m_146908_ : ()F
    //   748: invokevirtual m_5616_ : (F)V
    //   751: aload #33
    //   753: aload #33
    //   755: invokevirtual m_146908_ : ()F
    //   758: putfield f_19859_ : F
    //   761: aload #33
    //   763: aload #33
    //   765: invokevirtual m_146909_ : ()F
    //   768: putfield f_19860_ : F
    //   771: aload #33
    //   773: instanceof net/minecraft/world/entity/LivingEntity
    //   776: ifeq -> 806
    //   779: aload #33
    //   781: checkcast net/minecraft/world/entity/LivingEntity
    //   784: astore #34
    //   786: aload #34
    //   788: aload #34
    //   790: invokevirtual m_146908_ : ()F
    //   793: putfield f_20884_ : F
    //   796: aload #34
    //   798: aload #34
    //   800: invokevirtual m_146908_ : ()F
    //   803: putfield f_20886_ : F
    //   806: aload #32
    //   808: instanceof net/minecraft/world/entity/LivingEntity
    //   811: ifeq -> 894
    //   814: aload #32
    //   816: checkcast net/minecraft/world/entity/LivingEntity
    //   819: astore #33
    //   821: aload #33
    //   823: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   826: invokevirtual m_5776_ : ()Z
    //   829: ifne -> 894
    //   832: aload #33
    //   834: new net/minecraft/world/effect/MobEffectInstance
    //   837: dup
    //   838: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   841: ldc_w 2147483647
    //   844: aload #7
    //   846: instanceof net/minecraft/world/entity/LivingEntity
    //   849: ifeq -> 884
    //   852: aload #7
    //   854: checkcast net/minecraft/world/entity/LivingEntity
    //   857: astore #34
    //   859: aload #34
    //   861: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   864: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   867: ifeq -> 884
    //   870: aload #34
    //   872: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   875: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   878: invokevirtual m_19564_ : ()I
    //   881: goto -> 885
    //   884: iconst_0
    //   885: iconst_0
    //   886: iconst_0
    //   887: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   890: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   893: pop
    //   894: dload #18
    //   896: dconst_0
    //   897: dcmpl
    //   898: ifne -> 930
    //   901: aload #32
    //   903: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   906: ldc_w 'position_yaw'
    //   909: ldc2_w 135.0
    //   912: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   915: aload #32
    //   917: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   920: ldc_w 'position_pitch'
    //   923: dconst_1
    //   924: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   927: goto -> 994
    //   930: dload #18
    //   932: dconst_1
    //   933: dcmpl
    //   934: ifne -> 968
    //   937: aload #32
    //   939: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   942: ldc_w 'position_yaw'
    //   945: ldc2_w 180.0
    //   948: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   951: aload #32
    //   953: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   956: ldc_w 'position_pitch'
    //   959: ldc2_w 3.0
    //   962: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   965: goto -> 994
    //   968: aload #32
    //   970: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   973: ldc_w 'position_yaw'
    //   976: ldc2_w -135.0
    //   979: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   982: aload #32
    //   984: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   987: ldc_w 'position_pitch'
    //   990: dconst_1
    //   991: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   994: aload #32
    //   996: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   999: ldc_w 'cnt_x'
    //   1002: ldc2_w 100.0
    //   1005: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1008: aload #31
    //   1010: aload #32
    //   1012: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1015: pop
    //   1016: aload #7
    //   1018: astore #31
    //   1020: aload #31
    //   1022: aload #7
    //   1024: invokevirtual m_146908_ : ()F
    //   1027: ldc_w 45.0
    //   1030: fadd
    //   1031: invokevirtual m_146922_ : (F)V
    //   1034: aload #31
    //   1036: ldc -22.5
    //   1038: invokevirtual m_146926_ : (F)V
    //   1041: aload #31
    //   1043: aload #31
    //   1045: invokevirtual m_146908_ : ()F
    //   1048: invokevirtual m_5618_ : (F)V
    //   1051: aload #31
    //   1053: aload #31
    //   1055: invokevirtual m_146908_ : ()F
    //   1058: invokevirtual m_5616_ : (F)V
    //   1061: aload #31
    //   1063: aload #31
    //   1065: invokevirtual m_146908_ : ()F
    //   1068: putfield f_19859_ : F
    //   1071: aload #31
    //   1073: aload #31
    //   1075: invokevirtual m_146909_ : ()F
    //   1078: putfield f_19860_ : F
    //   1081: aload #31
    //   1083: instanceof net/minecraft/world/entity/LivingEntity
    //   1086: ifeq -> 1116
    //   1089: aload #31
    //   1091: checkcast net/minecraft/world/entity/LivingEntity
    //   1094: astore #32
    //   1096: aload #32
    //   1098: aload #32
    //   1100: invokevirtual m_146908_ : ()F
    //   1103: putfield f_20884_ : F
    //   1106: aload #32
    //   1108: aload #32
    //   1110: invokevirtual m_146908_ : ()F
    //   1113: putfield f_20886_ : F
    //   1116: dload #18
    //   1118: dconst_1
    //   1119: dadd
    //   1120: dstore #18
    //   1122: iinc #30, 1
    //   1125: goto -> 447
    //   1128: aload #7
    //   1130: astore #30
    //   1132: aload #30
    //   1134: dload #16
    //   1136: d2f
    //   1137: invokevirtual m_146922_ : (F)V
    //   1140: aload #30
    //   1142: dload #24
    //   1144: d2f
    //   1145: invokevirtual m_146926_ : (F)V
    //   1148: aload #30
    //   1150: aload #30
    //   1152: invokevirtual m_146908_ : ()F
    //   1155: invokevirtual m_5618_ : (F)V
    //   1158: aload #30
    //   1160: aload #30
    //   1162: invokevirtual m_146908_ : ()F
    //   1165: invokevirtual m_5616_ : (F)V
    //   1168: aload #30
    //   1170: aload #30
    //   1172: invokevirtual m_146908_ : ()F
    //   1175: putfield f_19859_ : F
    //   1178: aload #30
    //   1180: aload #30
    //   1182: invokevirtual m_146909_ : ()F
    //   1185: putfield f_19860_ : F
    //   1188: aload #30
    //   1190: instanceof net/minecraft/world/entity/LivingEntity
    //   1193: ifeq -> 1223
    //   1196: aload #30
    //   1198: checkcast net/minecraft/world/entity/LivingEntity
    //   1201: astore #31
    //   1203: aload #31
    //   1205: aload #31
    //   1207: invokevirtual m_146908_ : ()F
    //   1210: putfield f_20884_ : F
    //   1213: aload #31
    //   1215: aload #31
    //   1217: invokevirtual m_146908_ : ()F
    //   1220: putfield f_20886_ : F
    //   1223: aload #7
    //   1225: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1228: ldc_w 'skill'
    //   1231: dconst_0
    //   1232: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1235: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #25	-> 0
    //   #26	-> 5
    //   #27	-> 6
    //   #28	-> 9
    //   #29	-> 12
    //   #30	-> 15
    //   #31	-> 18
    //   #32	-> 21
    //   #33	-> 24
    //   #34	-> 27
    //   #35	-> 30
    //   #36	-> 33
    //   #37	-> 36
    //   #38	-> 39
    //   #39	-> 42
    //   #40	-> 64
    //   #41	-> 79
    //   #43	-> 88
    //   #44	-> 101
    //   #45	-> 133
    //   #46	-> 164
    //   #47	-> 172
    //   #48	-> 193
    //   #50	-> 217
    //   #51	-> 221
    //   #52	-> 240
    //   #53	-> 291
    //   #52	-> 319
    //   #59	-> 323
    //   #61	-> 326
    //   #62	-> 334
    //   #64	-> 342
    //   #65	-> 346
    //   #66	-> 359
    //   #67	-> 366
    //   #68	-> 376
    //   #69	-> 386
    //   #70	-> 396
    //   #71	-> 406
    //   #72	-> 421
    //   #73	-> 431
    //   #76	-> 441
    //   #77	-> 444
    //   #78	-> 453
    //   #79	-> 512
    //   #80	-> 571
    //   #81	-> 630
    //   #82	-> 643
    //   #83	-> 675
    //   #84	-> 680
    //   #85	-> 700
    //   #87	-> 707
    //   #88	-> 711
    //   #89	-> 721
    //   #90	-> 731
    //   #91	-> 741
    //   #92	-> 751
    //   #93	-> 761
    //   #94	-> 771
    //   #95	-> 786
    //   #96	-> 796
    //   #99	-> 806
    //   #100	-> 832
    //   #101	-> 844
    //   #100	-> 890
    //   #102	-> 894
    //   #103	-> 901
    //   #104	-> 915
    //   #105	-> 930
    //   #106	-> 937
    //   #107	-> 951
    //   #109	-> 968
    //   #110	-> 982
    //   #112	-> 994
    //   #113	-> 1008
    //   #117	-> 1016
    //   #118	-> 1020
    //   #119	-> 1034
    //   #120	-> 1041
    //   #121	-> 1051
    //   #122	-> 1061
    //   #123	-> 1071
    //   #124	-> 1081
    //   #125	-> 1096
    //   #126	-> 1106
    //   #129	-> 1116
    //   #77	-> 1122
    //   #132	-> 1128
    //   #133	-> 1132
    //   #134	-> 1140
    //   #135	-> 1148
    //   #136	-> 1158
    //   #137	-> 1168
    //   #138	-> 1178
    //   #139	-> 1188
    //   #140	-> 1203
    //   #141	-> 1213
    //   #144	-> 1223
    //   #145	-> 1235
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   79	9	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   221	102	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   164	159	33	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   101	225	30	_center	Lnet/minecraft/world/phys/Vec3;
    //   133	193	31	_entfound	Ljava/util/List;
    //   421	20	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   346	95	30	_ent	Lnet/minecraft/world/entity/Entity;
    //   786	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   711	95	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   859	25	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   821	73	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   675	341	32	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   643	373	31	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1096	20	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1020	96	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   447	681	30	index0	I
    //   1203	20	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1132	91	30	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	1236	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1236	1	x	D
    //   0	1236	3	y	D
    //   0	1236	5	z	D
    //   0	1236	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1227	8	logic_a	Z
    //   12	1224	9	SUCCESS	Z
    //   15	1221	10	x_pos	D
    //   18	1218	12	y_pos	D
    //   21	1215	14	z_pos	D
    //   24	1212	16	yaw	D
    //   27	1209	18	num1	D
    //   30	1206	20	range	D
    //   33	1203	22	num2	D
    //   36	1200	24	pitch	D
    //   39	1197	26	HP	D
    //   42	1194	28	dis	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   133	193	31	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WoodenBallProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */