package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpiritsFlyingAttackProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: dconst_0
    //   19: dstore #16
    //   21: dconst_0
    //   22: dstore #18
    //   24: dconst_0
    //   25: dstore #20
    //   27: dconst_0
    //   28: dstore #22
    //   30: dconst_0
    //   31: dstore #24
    //   33: dconst_0
    //   34: dstore #26
    //   36: dconst_0
    //   37: dstore #28
    //   39: dconst_0
    //   40: dstore #30
    //   42: ldc ''
    //   44: astore #32
    //   46: aconst_null
    //   47: astore #33
    //   49: iconst_0
    //   50: istore #34
    //   52: iconst_0
    //   53: istore #35
    //   55: iconst_0
    //   56: istore #36
    //   58: aload_0
    //   59: aload #7
    //   61: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   64: ifeq -> 86
    //   67: iconst_1
    //   68: istore #35
    //   70: aload_0
    //   71: aload #7
    //   73: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   76: ldc 'OWNER_UUID'
    //   78: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   81: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   84: astore #33
    //   86: aload #7
    //   88: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   91: invokevirtual m_46472_ : ()Lnet/minecraft/resources/ResourceKey;
    //   94: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
    //   97: new net/minecraft/resources/ResourceLocation
    //   100: dup
    //   101: ldc 'jujutsucraft:cursed_spirit_manipulation_dimension'
    //   103: invokespecial <init> : (Ljava/lang/String;)V
    //   106: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   109: if_acmpeq -> 3704
    //   112: aload #7
    //   114: invokevirtual m_6084_ : ()Z
    //   117: ifeq -> 3704
    //   120: aload #7
    //   122: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   125: ldc 'cnt1'
    //   127: aload #7
    //   129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   132: ldc 'cnt1'
    //   134: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   137: dconst_1
    //   138: dadd
    //   139: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   142: aload #7
    //   144: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   147: ldc 'modement_mode'
    //   149: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   152: dconst_0
    //   153: dcmpl
    //   154: ifne -> 436
    //   157: aload #7
    //   159: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   162: ldc 'cnt1'
    //   164: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   167: ldc2_w 10.0
    //   170: dcmpl
    //   171: ifle -> 3704
    //   174: aload #7
    //   176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   179: ldc 'cnt1'
    //   181: dconst_0
    //   182: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   185: iload #35
    //   187: ifeq -> 3704
    //   190: aload #7
    //   192: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   195: ldc 'friend_num_worker'
    //   197: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   200: dconst_0
    //   201: dcmpl
    //   202: ifeq -> 3704
    //   205: aload #7
    //   207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   210: ldc 'friend_num_worker'
    //   212: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   215: aload #33
    //   217: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   220: ldc 'friend_num'
    //   222: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   225: dcmpl
    //   226: ifne -> 3704
    //   229: aload #7
    //   231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   234: ldc 'friend_num_worker'
    //   236: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   239: aload #33
    //   241: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   244: ldc 'friend_num_worker'
    //   246: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   249: dcmpl
    //   250: ifeq -> 3704
    //   253: aload #33
    //   255: instanceof net/minecraft/world/entity/player/Player
    //   258: ifeq -> 269
    //   261: aload #33
    //   263: invokevirtual m_6144_ : ()Z
    //   266: ifne -> 316
    //   269: aload #33
    //   271: instanceof net/minecraft/world/entity/Mob
    //   274: ifeq -> 292
    //   277: aload #33
    //   279: checkcast net/minecraft/world/entity/Mob
    //   282: astore #37
    //   284: aload #37
    //   286: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   289: goto -> 293
    //   292: aconst_null
    //   293: instanceof net/minecraft/world/entity/LivingEntity
    //   296: ifeq -> 3704
    //   299: aload #33
    //   301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   304: ldc 'cnt_target'
    //   306: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   309: ldc2_w 6.0
    //   312: dcmpl
    //   313: ifle -> 3704
    //   316: aload #7
    //   318: astore #38
    //   320: aload #38
    //   322: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   325: invokevirtual m_5776_ : ()Z
    //   328: ifne -> 422
    //   331: aload #38
    //   333: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   336: ifnull -> 422
    //   339: aload #38
    //   341: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   344: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   347: new net/minecraft/commands/CommandSourceStack
    //   350: dup
    //   351: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   354: aload #38
    //   356: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   359: aload #38
    //   361: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   364: aload #38
    //   366: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   369: instanceof net/minecraft/server/level/ServerLevel
    //   372: ifeq -> 386
    //   375: aload #38
    //   377: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   380: checkcast net/minecraft/server/level/ServerLevel
    //   383: goto -> 387
    //   386: aconst_null
    //   387: iconst_4
    //   388: aload #38
    //   390: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   393: invokeinterface getString : ()Ljava/lang/String;
    //   398: aload #38
    //   400: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   403: aload #38
    //   405: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   408: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   411: aload #38
    //   413: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   416: ldc 'data merge entity @s {NoAI:1b}'
    //   418: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   421: pop
    //   422: aload #7
    //   424: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   427: ldc 'modement_mode'
    //   429: dconst_1
    //   430: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   433: goto -> 3704
    //   436: aload #7
    //   438: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   441: ldc 'cnt_settarget'
    //   443: dconst_0
    //   444: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   447: aload #7
    //   449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   452: ldc 'cnt1'
    //   454: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   457: dconst_1
    //   458: dcmpl
    //   459: ifle -> 3704
    //   462: aload #7
    //   464: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   467: ldc 'cnt1'
    //   469: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   472: ldc2_w 2.0
    //   475: dcmpl
    //   476: ifle -> 1020
    //   479: aload #7
    //   481: invokevirtual m_146908_ : ()F
    //   484: ldc 360.0
    //   486: frem
    //   487: f2d
    //   488: dstore #20
    //   490: aload #7
    //   492: invokevirtual m_146909_ : ()F
    //   495: f2d
    //   496: dstore #22
    //   498: aload #7
    //   500: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   503: new net/minecraft/world/level/ClipContext
    //   506: dup
    //   507: aload #7
    //   509: fconst_1
    //   510: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   513: aload #7
    //   515: fconst_1
    //   516: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   519: aload #7
    //   521: fconst_1
    //   522: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   525: dconst_0
    //   526: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   529: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   532: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   535: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   538: aload #7
    //   540: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   543: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   546: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   549: invokevirtual m_123341_ : ()I
    //   552: i2d
    //   553: aload #7
    //   555: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   558: invokevirtual m_7096_ : ()D
    //   561: ldc2_w 10.0
    //   564: dmul
    //   565: dadd
    //   566: aload #7
    //   568: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   571: new net/minecraft/world/level/ClipContext
    //   574: dup
    //   575: aload #7
    //   577: fconst_1
    //   578: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   581: aload #7
    //   583: fconst_1
    //   584: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   587: aload #7
    //   589: fconst_1
    //   590: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   593: dconst_0
    //   594: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   597: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   600: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   603: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   606: aload #7
    //   608: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   611: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   614: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   617: invokevirtual m_123342_ : ()I
    //   620: i2d
    //   621: aload #7
    //   623: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   626: invokevirtual m_7098_ : ()D
    //   629: ldc2_w 10.0
    //   632: dmul
    //   633: dadd
    //   634: aload #7
    //   636: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   639: new net/minecraft/world/level/ClipContext
    //   642: dup
    //   643: aload #7
    //   645: fconst_1
    //   646: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   649: aload #7
    //   651: fconst_1
    //   652: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   655: aload #7
    //   657: fconst_1
    //   658: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   661: dconst_0
    //   662: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   665: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   668: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   671: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   674: aload #7
    //   676: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   679: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   682: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   685: invokevirtual m_123343_ : ()I
    //   688: i2d
    //   689: aload #7
    //   691: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   694: invokevirtual m_7094_ : ()D
    //   697: ldc2_w 10.0
    //   700: dmul
    //   701: dadd
    //   702: aload #7
    //   704: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   707: aload #7
    //   709: astore #37
    //   711: aload #37
    //   713: aload #7
    //   715: invokevirtual m_146908_ : ()F
    //   718: ldc 360.0
    //   720: frem
    //   721: invokevirtual m_146922_ : (F)V
    //   724: aload #37
    //   726: aload #7
    //   728: invokevirtual m_146909_ : ()F
    //   731: invokevirtual m_146926_ : (F)V
    //   734: aload #37
    //   736: aload #37
    //   738: invokevirtual m_146908_ : ()F
    //   741: invokevirtual m_5618_ : (F)V
    //   744: aload #37
    //   746: aload #37
    //   748: invokevirtual m_146908_ : ()F
    //   751: invokevirtual m_5616_ : (F)V
    //   754: aload #37
    //   756: aload #37
    //   758: invokevirtual m_146908_ : ()F
    //   761: putfield f_19859_ : F
    //   764: aload #37
    //   766: aload #37
    //   768: invokevirtual m_146909_ : ()F
    //   771: putfield f_19860_ : F
    //   774: aload #37
    //   776: instanceof net/minecraft/world/entity/LivingEntity
    //   779: ifeq -> 809
    //   782: aload #37
    //   784: checkcast net/minecraft/world/entity/LivingEntity
    //   787: astore #38
    //   789: aload #38
    //   791: aload #38
    //   793: invokevirtual m_146908_ : ()F
    //   796: putfield f_20884_ : F
    //   799: aload #38
    //   801: aload #38
    //   803: invokevirtual m_146908_ : ()F
    //   806: putfield f_20886_ : F
    //   809: aload #7
    //   811: invokevirtual m_146908_ : ()F
    //   814: f2d
    //   815: dload #20
    //   817: dsub
    //   818: dstore #24
    //   820: dload #20
    //   822: ldc2_w 360.0
    //   825: dload #24
    //   827: invokestatic abs : (D)D
    //   830: dsub
    //   831: dload #24
    //   833: invokestatic abs : (D)D
    //   836: invokestatic min : (DD)D
    //   839: dload #24
    //   841: ldc2_w 180.0
    //   844: dcmpl
    //   845: iflt -> 857
    //   848: dload #24
    //   850: ldc2_w 360.0
    //   853: dcmpg
    //   854: iflt -> 873
    //   857: dload #24
    //   859: ldc2_w -180.0
    //   862: dcmpl
    //   863: iflt -> 878
    //   866: dload #24
    //   868: dconst_0
    //   869: dcmpg
    //   870: ifge -> 878
    //   873: bipush #-5
    //   875: goto -> 879
    //   878: iconst_5
    //   879: i2d
    //   880: ddiv
    //   881: dadd
    //   882: dstore #20
    //   884: aload #7
    //   886: invokevirtual m_146909_ : ()F
    //   889: f2d
    //   890: dload #22
    //   892: dsub
    //   893: invokestatic abs : (D)D
    //   896: dstore #26
    //   898: dload #22
    //   900: dload #26
    //   902: dload #22
    //   904: aload #7
    //   906: invokevirtual m_146909_ : ()F
    //   909: f2d
    //   910: dcmpl
    //   911: ifle -> 919
    //   914: bipush #-5
    //   916: goto -> 920
    //   919: iconst_5
    //   920: i2d
    //   921: ddiv
    //   922: dadd
    //   923: dstore #22
    //   925: aload #7
    //   927: astore #37
    //   929: aload #37
    //   931: dload #20
    //   933: d2f
    //   934: invokevirtual m_146922_ : (F)V
    //   937: aload #37
    //   939: dload #22
    //   941: d2f
    //   942: invokevirtual m_146926_ : (F)V
    //   945: aload #37
    //   947: aload #37
    //   949: invokevirtual m_146908_ : ()F
    //   952: invokevirtual m_5618_ : (F)V
    //   955: aload #37
    //   957: aload #37
    //   959: invokevirtual m_146908_ : ()F
    //   962: invokevirtual m_5616_ : (F)V
    //   965: aload #37
    //   967: aload #37
    //   969: invokevirtual m_146908_ : ()F
    //   972: putfield f_19859_ : F
    //   975: aload #37
    //   977: aload #37
    //   979: invokevirtual m_146909_ : ()F
    //   982: putfield f_19860_ : F
    //   985: aload #37
    //   987: instanceof net/minecraft/world/entity/LivingEntity
    //   990: ifeq -> 1020
    //   993: aload #37
    //   995: checkcast net/minecraft/world/entity/LivingEntity
    //   998: astore #38
    //   1000: aload #38
    //   1002: aload #38
    //   1004: invokevirtual m_146908_ : ()F
    //   1007: putfield f_20884_ : F
    //   1010: aload #38
    //   1012: aload #38
    //   1014: invokevirtual m_146908_ : ()F
    //   1017: putfield f_20886_ : F
    //   1020: aload #7
    //   1022: instanceof net/minecraft/world/entity/Mob
    //   1025: ifeq -> 1043
    //   1028: aload #7
    //   1030: checkcast net/minecraft/world/entity/Mob
    //   1033: astore #37
    //   1035: aload #37
    //   1037: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1040: goto -> 1044
    //   1043: aconst_null
    //   1044: instanceof net/minecraft/world/entity/LivingEntity
    //   1047: ifeq -> 1571
    //   1050: aload #7
    //   1052: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1055: ldc 'cnt_target'
    //   1057: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1060: ldc2_w 6.0
    //   1063: dcmpl
    //   1064: ifle -> 1571
    //   1067: aload #7
    //   1069: instanceof net/minecraft/world/entity/Mob
    //   1072: ifeq -> 1090
    //   1075: aload #7
    //   1077: checkcast net/minecraft/world/entity/Mob
    //   1080: astore #38
    //   1082: aload #38
    //   1084: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1087: goto -> 1091
    //   1090: aconst_null
    //   1091: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1094: new net/minecraft/world/level/ClipContext
    //   1097: dup
    //   1098: aload #7
    //   1100: instanceof net/minecraft/world/entity/Mob
    //   1103: ifeq -> 1121
    //   1106: aload #7
    //   1108: checkcast net/minecraft/world/entity/Mob
    //   1111: astore #38
    //   1113: aload #38
    //   1115: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1118: goto -> 1122
    //   1121: aconst_null
    //   1122: fconst_1
    //   1123: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1126: aload #7
    //   1128: instanceof net/minecraft/world/entity/Mob
    //   1131: ifeq -> 1149
    //   1134: aload #7
    //   1136: checkcast net/minecraft/world/entity/Mob
    //   1139: astore #38
    //   1141: aload #38
    //   1143: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1146: goto -> 1150
    //   1149: aconst_null
    //   1150: fconst_1
    //   1151: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1154: aload #7
    //   1156: instanceof net/minecraft/world/entity/Mob
    //   1159: ifeq -> 1177
    //   1162: aload #7
    //   1164: checkcast net/minecraft/world/entity/Mob
    //   1167: astore #38
    //   1169: aload #38
    //   1171: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1174: goto -> 1178
    //   1177: aconst_null
    //   1178: fconst_1
    //   1179: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1182: dconst_0
    //   1183: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1186: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1189: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1192: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1195: aload #7
    //   1197: instanceof net/minecraft/world/entity/Mob
    //   1200: ifeq -> 1218
    //   1203: aload #7
    //   1205: checkcast net/minecraft/world/entity/Mob
    //   1208: astore #38
    //   1210: aload #38
    //   1212: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1215: goto -> 1219
    //   1218: aconst_null
    //   1219: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1222: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1225: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1228: invokevirtual m_123341_ : ()I
    //   1231: i2d
    //   1232: dstore #12
    //   1234: aload #7
    //   1236: instanceof net/minecraft/world/entity/Mob
    //   1239: ifeq -> 1257
    //   1242: aload #7
    //   1244: checkcast net/minecraft/world/entity/Mob
    //   1247: astore #38
    //   1249: aload #38
    //   1251: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1254: goto -> 1258
    //   1257: aconst_null
    //   1258: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1261: new net/minecraft/world/level/ClipContext
    //   1264: dup
    //   1265: aload #7
    //   1267: instanceof net/minecraft/world/entity/Mob
    //   1270: ifeq -> 1288
    //   1273: aload #7
    //   1275: checkcast net/minecraft/world/entity/Mob
    //   1278: astore #38
    //   1280: aload #38
    //   1282: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1285: goto -> 1289
    //   1288: aconst_null
    //   1289: fconst_1
    //   1290: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1293: aload #7
    //   1295: instanceof net/minecraft/world/entity/Mob
    //   1298: ifeq -> 1316
    //   1301: aload #7
    //   1303: checkcast net/minecraft/world/entity/Mob
    //   1306: astore #38
    //   1308: aload #38
    //   1310: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1313: goto -> 1317
    //   1316: aconst_null
    //   1317: fconst_1
    //   1318: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1321: aload #7
    //   1323: instanceof net/minecraft/world/entity/Mob
    //   1326: ifeq -> 1344
    //   1329: aload #7
    //   1331: checkcast net/minecraft/world/entity/Mob
    //   1334: astore #38
    //   1336: aload #38
    //   1338: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1341: goto -> 1345
    //   1344: aconst_null
    //   1345: fconst_1
    //   1346: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1349: dconst_0
    //   1350: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1353: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1356: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1359: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1362: aload #7
    //   1364: instanceof net/minecraft/world/entity/Mob
    //   1367: ifeq -> 1385
    //   1370: aload #7
    //   1372: checkcast net/minecraft/world/entity/Mob
    //   1375: astore #38
    //   1377: aload #38
    //   1379: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1382: goto -> 1386
    //   1385: aconst_null
    //   1386: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1389: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1392: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1395: invokevirtual m_123342_ : ()I
    //   1398: i2d
    //   1399: dstore #10
    //   1401: aload #7
    //   1403: instanceof net/minecraft/world/entity/Mob
    //   1406: ifeq -> 1424
    //   1409: aload #7
    //   1411: checkcast net/minecraft/world/entity/Mob
    //   1414: astore #38
    //   1416: aload #38
    //   1418: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1421: goto -> 1425
    //   1424: aconst_null
    //   1425: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1428: new net/minecraft/world/level/ClipContext
    //   1431: dup
    //   1432: aload #7
    //   1434: instanceof net/minecraft/world/entity/Mob
    //   1437: ifeq -> 1455
    //   1440: aload #7
    //   1442: checkcast net/minecraft/world/entity/Mob
    //   1445: astore #38
    //   1447: aload #38
    //   1449: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1452: goto -> 1456
    //   1455: aconst_null
    //   1456: fconst_1
    //   1457: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1460: aload #7
    //   1462: instanceof net/minecraft/world/entity/Mob
    //   1465: ifeq -> 1483
    //   1468: aload #7
    //   1470: checkcast net/minecraft/world/entity/Mob
    //   1473: astore #38
    //   1475: aload #38
    //   1477: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1480: goto -> 1484
    //   1483: aconst_null
    //   1484: fconst_1
    //   1485: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1488: aload #7
    //   1490: instanceof net/minecraft/world/entity/Mob
    //   1493: ifeq -> 1511
    //   1496: aload #7
    //   1498: checkcast net/minecraft/world/entity/Mob
    //   1501: astore #38
    //   1503: aload #38
    //   1505: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1508: goto -> 1512
    //   1511: aconst_null
    //   1512: fconst_1
    //   1513: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1516: dconst_0
    //   1517: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1520: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1523: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1526: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1529: aload #7
    //   1531: instanceof net/minecraft/world/entity/Mob
    //   1534: ifeq -> 1552
    //   1537: aload #7
    //   1539: checkcast net/minecraft/world/entity/Mob
    //   1542: astore #38
    //   1544: aload #38
    //   1546: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1549: goto -> 1553
    //   1552: aconst_null
    //   1553: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1556: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1559: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1562: invokevirtual m_123343_ : ()I
    //   1565: i2d
    //   1566: dstore #8
    //   1568: goto -> 2643
    //   1571: aload #7
    //   1573: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1576: ldc 'cnt_target'
    //   1578: dconst_0
    //   1579: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1582: aload #7
    //   1584: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1587: ldc 'friend_num_worker'
    //   1589: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1592: dconst_0
    //   1593: dcmpl
    //   1594: ifeq -> 2643
    //   1597: iconst_0
    //   1598: istore #34
    //   1600: new net/minecraft/world/phys/Vec3
    //   1603: dup
    //   1604: dload_1
    //   1605: dload_3
    //   1606: dload #5
    //   1608: invokespecial <init> : (DDD)V
    //   1611: astore #38
    //   1613: aload_0
    //   1614: ldc net/minecraft/world/entity/Entity
    //   1616: new net/minecraft/world/phys/AABB
    //   1619: dup
    //   1620: aload #38
    //   1622: aload #38
    //   1624: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1627: ldc2_w 6.0
    //   1630: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1633: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1638: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1643: astore #39
    //   1645: aload #39
    //   1647: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1652: astore #40
    //   1654: aload #40
    //   1656: invokeinterface hasNext : ()Z
    //   1661: ifeq -> 1874
    //   1664: aload #40
    //   1666: invokeinterface next : ()Ljava/lang/Object;
    //   1671: checkcast net/minecraft/world/entity/Entity
    //   1674: astore #41
    //   1676: aload #7
    //   1678: aload #41
    //   1680: if_acmpeq -> 1871
    //   1683: aload_0
    //   1684: aload #7
    //   1686: aload #41
    //   1688: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1691: ifeq -> 1871
    //   1694: iconst_1
    //   1695: istore #34
    //   1697: aload #41
    //   1699: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1702: new net/minecraft/world/level/ClipContext
    //   1705: dup
    //   1706: aload #41
    //   1708: fconst_1
    //   1709: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1712: aload #41
    //   1714: fconst_1
    //   1715: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1718: aload #41
    //   1720: fconst_1
    //   1721: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1724: dconst_0
    //   1725: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1728: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1731: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1734: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1737: aload #41
    //   1739: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1742: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1745: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1748: invokevirtual m_123341_ : ()I
    //   1751: i2d
    //   1752: dstore #12
    //   1754: aload #41
    //   1756: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1759: new net/minecraft/world/level/ClipContext
    //   1762: dup
    //   1763: aload #41
    //   1765: fconst_1
    //   1766: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1769: aload #41
    //   1771: fconst_1
    //   1772: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1775: aload #41
    //   1777: fconst_1
    //   1778: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1781: dconst_0
    //   1782: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1785: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1788: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1791: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1794: aload #41
    //   1796: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1799: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1802: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1805: invokevirtual m_123342_ : ()I
    //   1808: i2d
    //   1809: dstore #10
    //   1811: aload #41
    //   1813: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1816: new net/minecraft/world/level/ClipContext
    //   1819: dup
    //   1820: aload #41
    //   1822: fconst_1
    //   1823: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1826: aload #41
    //   1828: fconst_1
    //   1829: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1832: aload #41
    //   1834: fconst_1
    //   1835: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1838: dconst_0
    //   1839: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1842: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1845: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1848: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1851: aload #41
    //   1853: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1856: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1859: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1862: invokevirtual m_123343_ : ()I
    //   1865: i2d
    //   1866: dstore #8
    //   1868: goto -> 1874
    //   1871: goto -> 1654
    //   1874: iload #34
    //   1876: ifne -> 2643
    //   1879: iload #35
    //   1881: ifeq -> 2643
    //   1884: aload #7
    //   1886: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1889: ldc 'friend_num_worker'
    //   1891: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1894: aload #33
    //   1896: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1899: ldc 'friend_num'
    //   1901: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1904: dcmpl
    //   1905: ifne -> 2643
    //   1908: aload #7
    //   1910: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1913: ldc 'friend_num_worker'
    //   1915: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1918: aload #33
    //   1920: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1923: ldc 'friend_num_worker'
    //   1925: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1928: dcmpl
    //   1929: ifeq -> 2643
    //   1932: aload #33
    //   1934: instanceof net/minecraft/world/entity/Mob
    //   1937: ifeq -> 1955
    //   1940: aload #33
    //   1942: checkcast net/minecraft/world/entity/Mob
    //   1945: astore #38
    //   1947: aload #38
    //   1949: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1952: goto -> 1956
    //   1955: aconst_null
    //   1956: instanceof net/minecraft/world/entity/LivingEntity
    //   1959: ifeq -> 2466
    //   1962: aload #33
    //   1964: instanceof net/minecraft/world/entity/Mob
    //   1967: ifeq -> 1985
    //   1970: aload #33
    //   1972: checkcast net/minecraft/world/entity/Mob
    //   1975: astore #39
    //   1977: aload #39
    //   1979: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1982: goto -> 1986
    //   1985: aconst_null
    //   1986: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1989: new net/minecraft/world/level/ClipContext
    //   1992: dup
    //   1993: aload #33
    //   1995: instanceof net/minecraft/world/entity/Mob
    //   1998: ifeq -> 2016
    //   2001: aload #33
    //   2003: checkcast net/minecraft/world/entity/Mob
    //   2006: astore #39
    //   2008: aload #39
    //   2010: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2013: goto -> 2017
    //   2016: aconst_null
    //   2017: fconst_1
    //   2018: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2021: aload #33
    //   2023: instanceof net/minecraft/world/entity/Mob
    //   2026: ifeq -> 2044
    //   2029: aload #33
    //   2031: checkcast net/minecraft/world/entity/Mob
    //   2034: astore #39
    //   2036: aload #39
    //   2038: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2041: goto -> 2045
    //   2044: aconst_null
    //   2045: fconst_1
    //   2046: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2049: aload #33
    //   2051: instanceof net/minecraft/world/entity/Mob
    //   2054: ifeq -> 2072
    //   2057: aload #33
    //   2059: checkcast net/minecraft/world/entity/Mob
    //   2062: astore #39
    //   2064: aload #39
    //   2066: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2069: goto -> 2073
    //   2072: aconst_null
    //   2073: fconst_1
    //   2074: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2077: dconst_0
    //   2078: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2081: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2084: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2087: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2090: aload #33
    //   2092: instanceof net/minecraft/world/entity/Mob
    //   2095: ifeq -> 2113
    //   2098: aload #33
    //   2100: checkcast net/minecraft/world/entity/Mob
    //   2103: astore #39
    //   2105: aload #39
    //   2107: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2110: goto -> 2114
    //   2113: aconst_null
    //   2114: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2117: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2120: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2123: invokevirtual m_123341_ : ()I
    //   2126: i2d
    //   2127: dstore #12
    //   2129: aload #33
    //   2131: instanceof net/minecraft/world/entity/Mob
    //   2134: ifeq -> 2152
    //   2137: aload #33
    //   2139: checkcast net/minecraft/world/entity/Mob
    //   2142: astore #39
    //   2144: aload #39
    //   2146: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2149: goto -> 2153
    //   2152: aconst_null
    //   2153: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2156: new net/minecraft/world/level/ClipContext
    //   2159: dup
    //   2160: aload #33
    //   2162: instanceof net/minecraft/world/entity/Mob
    //   2165: ifeq -> 2183
    //   2168: aload #33
    //   2170: checkcast net/minecraft/world/entity/Mob
    //   2173: astore #39
    //   2175: aload #39
    //   2177: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2180: goto -> 2184
    //   2183: aconst_null
    //   2184: fconst_1
    //   2185: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2188: aload #33
    //   2190: instanceof net/minecraft/world/entity/Mob
    //   2193: ifeq -> 2211
    //   2196: aload #33
    //   2198: checkcast net/minecraft/world/entity/Mob
    //   2201: astore #39
    //   2203: aload #39
    //   2205: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2208: goto -> 2212
    //   2211: aconst_null
    //   2212: fconst_1
    //   2213: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2216: aload #33
    //   2218: instanceof net/minecraft/world/entity/Mob
    //   2221: ifeq -> 2239
    //   2224: aload #33
    //   2226: checkcast net/minecraft/world/entity/Mob
    //   2229: astore #39
    //   2231: aload #39
    //   2233: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2236: goto -> 2240
    //   2239: aconst_null
    //   2240: fconst_1
    //   2241: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2244: dconst_0
    //   2245: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2248: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2251: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2254: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2257: aload #33
    //   2259: instanceof net/minecraft/world/entity/Mob
    //   2262: ifeq -> 2280
    //   2265: aload #33
    //   2267: checkcast net/minecraft/world/entity/Mob
    //   2270: astore #39
    //   2272: aload #39
    //   2274: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2277: goto -> 2281
    //   2280: aconst_null
    //   2281: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2284: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2287: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2290: invokevirtual m_123342_ : ()I
    //   2293: i2d
    //   2294: dstore #10
    //   2296: aload #33
    //   2298: instanceof net/minecraft/world/entity/Mob
    //   2301: ifeq -> 2319
    //   2304: aload #33
    //   2306: checkcast net/minecraft/world/entity/Mob
    //   2309: astore #39
    //   2311: aload #39
    //   2313: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2316: goto -> 2320
    //   2319: aconst_null
    //   2320: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2323: new net/minecraft/world/level/ClipContext
    //   2326: dup
    //   2327: aload #33
    //   2329: instanceof net/minecraft/world/entity/Mob
    //   2332: ifeq -> 2350
    //   2335: aload #33
    //   2337: checkcast net/minecraft/world/entity/Mob
    //   2340: astore #39
    //   2342: aload #39
    //   2344: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2347: goto -> 2351
    //   2350: aconst_null
    //   2351: fconst_1
    //   2352: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2355: aload #33
    //   2357: instanceof net/minecraft/world/entity/Mob
    //   2360: ifeq -> 2378
    //   2363: aload #33
    //   2365: checkcast net/minecraft/world/entity/Mob
    //   2368: astore #39
    //   2370: aload #39
    //   2372: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2375: goto -> 2379
    //   2378: aconst_null
    //   2379: fconst_1
    //   2380: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2383: aload #33
    //   2385: instanceof net/minecraft/world/entity/Mob
    //   2388: ifeq -> 2406
    //   2391: aload #33
    //   2393: checkcast net/minecraft/world/entity/Mob
    //   2396: astore #39
    //   2398: aload #39
    //   2400: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2403: goto -> 2407
    //   2406: aconst_null
    //   2407: fconst_1
    //   2408: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2411: dconst_0
    //   2412: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2415: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2418: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2421: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2424: aload #33
    //   2426: instanceof net/minecraft/world/entity/Mob
    //   2429: ifeq -> 2447
    //   2432: aload #33
    //   2434: checkcast net/minecraft/world/entity/Mob
    //   2437: astore #39
    //   2439: aload #39
    //   2441: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2444: goto -> 2448
    //   2447: aconst_null
    //   2448: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2451: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2454: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2457: invokevirtual m_123343_ : ()I
    //   2460: i2d
    //   2461: dstore #8
    //   2463: goto -> 2643
    //   2466: aload #33
    //   2468: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2471: new net/minecraft/world/level/ClipContext
    //   2474: dup
    //   2475: aload #33
    //   2477: fconst_1
    //   2478: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2481: aload #33
    //   2483: fconst_1
    //   2484: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2487: aload #33
    //   2489: fconst_1
    //   2490: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2493: ldc2_w 64.0
    //   2496: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2499: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2502: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2505: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2508: aload #33
    //   2510: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2513: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2516: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2519: invokevirtual m_123341_ : ()I
    //   2522: i2d
    //   2523: dstore #12
    //   2525: aload #33
    //   2527: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2530: new net/minecraft/world/level/ClipContext
    //   2533: dup
    //   2534: aload #33
    //   2536: fconst_1
    //   2537: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2540: aload #33
    //   2542: fconst_1
    //   2543: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2546: aload #33
    //   2548: fconst_1
    //   2549: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2552: ldc2_w 64.0
    //   2555: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2558: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2561: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2564: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2567: aload #33
    //   2569: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2572: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2575: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2578: invokevirtual m_123342_ : ()I
    //   2581: i2d
    //   2582: dstore #10
    //   2584: aload #33
    //   2586: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2589: new net/minecraft/world/level/ClipContext
    //   2592: dup
    //   2593: aload #33
    //   2595: fconst_1
    //   2596: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2599: aload #33
    //   2601: fconst_1
    //   2602: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2605: aload #33
    //   2607: fconst_1
    //   2608: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   2611: ldc2_w 64.0
    //   2614: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   2617: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   2620: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   2623: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   2626: aload #33
    //   2628: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   2631: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   2634: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   2637: invokevirtual m_123343_ : ()I
    //   2640: i2d
    //   2641: dstore #8
    //   2643: aload #7
    //   2645: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2648: ldc_w 'free'
    //   2651: iconst_1
    //   2652: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2655: dload #12
    //   2657: dload #10
    //   2659: dload #8
    //   2661: aload #7
    //   2663: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   2666: aload #7
    //   2668: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2671: invokevirtual m_7096_ : ()D
    //   2674: aload #7
    //   2676: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2679: invokevirtual m_7096_ : ()D
    //   2682: aload #7
    //   2684: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2687: ldc_w 'x_power'
    //   2690: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2693: ldc2_w 0.4
    //   2696: dmul
    //   2697: dcmpl
    //   2698: ifle -> 2707
    //   2701: ldc2_w -0.075
    //   2704: goto -> 2710
    //   2707: ldc2_w 0.075
    //   2710: dadd
    //   2711: dstore #16
    //   2713: aload #7
    //   2715: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2718: invokevirtual m_7098_ : ()D
    //   2721: aload #7
    //   2723: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2726: invokevirtual m_7098_ : ()D
    //   2729: aload #7
    //   2731: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2734: ldc_w 'y_power'
    //   2737: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2740: ldc2_w 0.4
    //   2743: dmul
    //   2744: dcmpl
    //   2745: ifle -> 2754
    //   2748: ldc2_w -0.075
    //   2751: goto -> 2757
    //   2754: ldc2_w 0.075
    //   2757: dadd
    //   2758: dstore #14
    //   2760: aload #7
    //   2762: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2765: invokevirtual m_7094_ : ()D
    //   2768: aload #7
    //   2770: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2773: invokevirtual m_7094_ : ()D
    //   2776: aload #7
    //   2778: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2781: ldc_w 'z_power'
    //   2784: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2787: ldc2_w 0.4
    //   2790: dmul
    //   2791: dcmpl
    //   2792: ifle -> 2801
    //   2795: ldc2_w -0.075
    //   2798: goto -> 2804
    //   2801: ldc2_w 0.075
    //   2804: dadd
    //   2805: dstore #28
    //   2807: aload #7
    //   2809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2812: ldc_w 'Stop'
    //   2815: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2818: ifeq -> 2836
    //   2821: aload #7
    //   2823: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2826: ldc_w 'Stop'
    //   2829: iconst_0
    //   2830: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2833: goto -> 2944
    //   2836: aload #7
    //   2838: new net/minecraft/world/phys/Vec3
    //   2841: dup
    //   2842: dload #16
    //   2844: dload #14
    //   2846: dload #28
    //   2848: invokespecial <init> : (DDD)V
    //   2851: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2854: aload #7
    //   2856: astore #37
    //   2858: aload #37
    //   2860: aload #7
    //   2862: invokevirtual m_20185_ : ()D
    //   2865: dload #16
    //   2867: dadd
    //   2868: aload #7
    //   2870: invokevirtual m_20186_ : ()D
    //   2873: dload #14
    //   2875: dadd
    //   2876: aload #7
    //   2878: invokevirtual m_20189_ : ()D
    //   2881: dload #28
    //   2883: dadd
    //   2884: invokevirtual m_6021_ : (DDD)V
    //   2887: aload #37
    //   2889: instanceof net/minecraft/server/level/ServerPlayer
    //   2892: ifeq -> 2944
    //   2895: aload #37
    //   2897: checkcast net/minecraft/server/level/ServerPlayer
    //   2900: astore #38
    //   2902: aload #38
    //   2904: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2907: aload #7
    //   2909: invokevirtual m_20185_ : ()D
    //   2912: dload #16
    //   2914: dadd
    //   2915: aload #7
    //   2917: invokevirtual m_20186_ : ()D
    //   2920: dload #14
    //   2922: dadd
    //   2923: aload #7
    //   2925: invokevirtual m_20189_ : ()D
    //   2928: dload #28
    //   2930: dadd
    //   2931: aload #37
    //   2933: invokevirtual m_146908_ : ()F
    //   2936: aload #37
    //   2938: invokevirtual m_146909_ : ()F
    //   2941: invokevirtual m_9774_ : (DDDFF)V
    //   2944: aload #7
    //   2946: invokevirtual m_20185_ : ()D
    //   2949: dstore #12
    //   2951: aload #7
    //   2953: invokevirtual m_20186_ : ()D
    //   2956: aload #7
    //   2958: invokevirtual m_20206_ : ()F
    //   2961: f2d
    //   2962: ldc2_w 0.5
    //   2965: dmul
    //   2966: dadd
    //   2967: dstore #10
    //   2969: aload #7
    //   2971: invokevirtual m_20189_ : ()D
    //   2974: dstore #8
    //   2976: aload #7
    //   2978: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2981: ldc_w 'Damage'
    //   2984: ldc2_w 9.0
    //   2987: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2990: aload #7
    //   2992: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2995: ldc_w 'knockback'
    //   2998: invokestatic random : ()D
    //   3001: dconst_1
    //   3002: dmul
    //   3003: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3006: aload #7
    //   3008: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3011: ldc_w 'Range'
    //   3014: aload #7
    //   3016: invokevirtual m_20205_ : ()F
    //   3019: fconst_2
    //   3020: fmul
    //   3021: f2d
    //   3022: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3025: aload #7
    //   3027: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3030: ldc_w 'effect'
    //   3033: dconst_1
    //   3034: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3037: aload_0
    //   3038: dload #12
    //   3040: dload #10
    //   3042: dload #8
    //   3044: aload #7
    //   3046: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3049: aload #7
    //   3051: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3054: ldc 'cnt1'
    //   3056: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3059: ldc2_w 50.0
    //   3062: dcmpl
    //   3063: iflt -> 3704
    //   3066: iconst_0
    //   3067: istore #36
    //   3069: aload #7
    //   3071: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3074: ldc 'cnt1'
    //   3076: dconst_0
    //   3077: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3080: aload #7
    //   3082: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3085: ldc_w 'cnt2'
    //   3088: dconst_0
    //   3089: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3092: aload #7
    //   3094: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3097: ldc 'modement_mode'
    //   3099: dconst_0
    //   3100: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3103: aload #7
    //   3105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3108: ldc 'friend_num_worker'
    //   3110: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3113: dconst_0
    //   3114: dcmpl
    //   3115: ifeq -> 3683
    //   3118: iload #35
    //   3120: ifeq -> 3683
    //   3123: aload #33
    //   3125: instanceof net/minecraft/world/entity/player/Player
    //   3128: ifeq -> 3683
    //   3131: iconst_1
    //   3132: istore #36
    //   3134: dconst_0
    //   3135: dstore #12
    //   3137: ldc2_w 64.0
    //   3140: invokestatic random : ()D
    //   3143: dadd
    //   3144: dstore #10
    //   3146: dconst_0
    //   3147: dstore #8
    //   3149: aload #7
    //   3151: astore #37
    //   3153: aload #37
    //   3155: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3158: invokevirtual m_5776_ : ()Z
    //   3161: ifne -> 3278
    //   3164: aload #37
    //   3166: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3169: ifnull -> 3278
    //   3172: aload #37
    //   3174: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3177: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3180: new net/minecraft/commands/CommandSourceStack
    //   3183: dup
    //   3184: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3187: aload #37
    //   3189: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3192: aload #37
    //   3194: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3197: aload #37
    //   3199: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3202: instanceof net/minecraft/server/level/ServerLevel
    //   3205: ifeq -> 3219
    //   3208: aload #37
    //   3210: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3213: checkcast net/minecraft/server/level/ServerLevel
    //   3216: goto -> 3220
    //   3219: aconst_null
    //   3220: iconst_4
    //   3221: aload #37
    //   3223: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3226: invokeinterface getString : ()Ljava/lang/String;
    //   3231: aload #37
    //   3233: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3236: aload #37
    //   3238: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3241: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3244: aload #37
    //   3246: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3249: dload #12
    //   3251: invokestatic round : (D)J
    //   3254: dload #8
    //   3256: invokestatic round : (D)J
    //   3259: dload #12
    //   3261: invokestatic round : (D)J
    //   3264: dload #8
    //   3266: invokestatic round : (D)J
    //   3269: <illegal opcode> makeConcatWithConstants : (JJJJ)Ljava/lang/String;
    //   3274: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3277: pop
    //   3278: dconst_0
    //   3279: dstore #30
    //   3281: iconst_0
    //   3282: istore #37
    //   3284: iload #37
    //   3286: sipush #10000
    //   3289: if_icmpge -> 3417
    //   3292: dload #30
    //   3294: dconst_1
    //   3295: dadd
    //   3296: dstore #30
    //   3298: dload #30
    //   3300: invokestatic round : (D)J
    //   3303: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   3308: astore #32
    //   3310: aload #33
    //   3312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3315: aload #32
    //   3317: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   3322: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   3325: aload #7
    //   3327: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3330: invokeinterface getString : ()Ljava/lang/String;
    //   3335: invokevirtual equals : (Ljava/lang/Object;)Z
    //   3338: ifeq -> 3356
    //   3341: aload #33
    //   3343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3346: aload #32
    //   3348: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3351: dstore #10
    //   3353: goto -> 3417
    //   3356: aload #33
    //   3358: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3361: aload #32
    //   3363: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3366: dconst_0
    //   3367: dcmpl
    //   3368: ifne -> 3411
    //   3371: aload #33
    //   3373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3376: aload #32
    //   3378: dload #10
    //   3380: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3383: aload #33
    //   3385: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3388: aload #32
    //   3390: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   3395: aload #7
    //   3397: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3400: invokeinterface getString : ()Ljava/lang/String;
    //   3405: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   3408: goto -> 3417
    //   3411: iinc #37, 1
    //   3414: goto -> 3284
    //   3417: aload #7
    //   3419: astore #37
    //   3421: aload #37
    //   3423: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3426: invokevirtual m_5776_ : ()Z
    //   3429: ifne -> 3524
    //   3432: aload #37
    //   3434: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3437: ifnull -> 3524
    //   3440: aload #37
    //   3442: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3445: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3448: new net/minecraft/commands/CommandSourceStack
    //   3451: dup
    //   3452: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3455: aload #37
    //   3457: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3460: aload #37
    //   3462: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3465: aload #37
    //   3467: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3470: instanceof net/minecraft/server/level/ServerLevel
    //   3473: ifeq -> 3487
    //   3476: aload #37
    //   3478: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3481: checkcast net/minecraft/server/level/ServerLevel
    //   3484: goto -> 3488
    //   3487: aconst_null
    //   3488: iconst_4
    //   3489: aload #37
    //   3491: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3494: invokeinterface getString : ()Ljava/lang/String;
    //   3499: aload #37
    //   3501: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3504: aload #37
    //   3506: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3509: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3512: aload #37
    //   3514: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3517: ldc_w 'data merge entity @s {Invulnerable:1b,PersistenceRequired:1b,NoAI:1b}'
    //   3520: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3523: pop
    //   3524: aload #7
    //   3526: astore #37
    //   3528: aload #37
    //   3530: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3533: invokevirtual m_5776_ : ()Z
    //   3536: ifne -> 3639
    //   3539: aload #37
    //   3541: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3544: ifnull -> 3639
    //   3547: aload #37
    //   3549: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3552: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3555: new net/minecraft/commands/CommandSourceStack
    //   3558: dup
    //   3559: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3562: aload #37
    //   3564: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3567: aload #37
    //   3569: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3572: aload #37
    //   3574: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3577: instanceof net/minecraft/server/level/ServerLevel
    //   3580: ifeq -> 3594
    //   3583: aload #37
    //   3585: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3588: checkcast net/minecraft/server/level/ServerLevel
    //   3591: goto -> 3595
    //   3594: aconst_null
    //   3595: iconst_4
    //   3596: aload #37
    //   3598: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3601: invokeinterface getString : ()Ljava/lang/String;
    //   3606: aload #37
    //   3608: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3611: aload #37
    //   3613: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3616: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3619: aload #37
    //   3621: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3624: dload #12
    //   3626: dload #10
    //   3628: dload #8
    //   3630: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
    //   3635: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3638: pop
    //   3639: aload #33
    //   3641: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3644: aload #32
    //   3646: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   3651: aload #33
    //   3653: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3656: aload #32
    //   3658: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   3663: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3666: dconst_1
    //   3667: dadd
    //   3668: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3671: aload #33
    //   3673: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3676: ldc_w 'UpdateSkills'
    //   3679: iconst_1
    //   3680: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3683: iload #36
    //   3685: ifne -> 3704
    //   3688: aload #7
    //   3690: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3693: invokevirtual m_5776_ : ()Z
    //   3696: ifne -> 3704
    //   3699: aload #7
    //   3701: invokevirtual m_146870_ : ()V
    //   3704: return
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
    //   #38	-> 46
    //   #39	-> 49
    //   #40	-> 52
    //   #41	-> 55
    //   #42	-> 58
    //   #43	-> 67
    //   #44	-> 70
    //   #46	-> 86
    //   #47	-> 112
    //   #48	-> 120
    //   #49	-> 142
    //   #50	-> 157
    //   #51	-> 174
    //   #52	-> 185
    //   #53	-> 190
    //   #54	-> 205
    //   #55	-> 231
    //   #56	-> 253
    //   #57	-> 269
    //   #59	-> 316
    //   #60	-> 320
    //   #61	-> 339
    //   #62	-> 364
    //   #61	-> 418
    //   #65	-> 422
    //   #72	-> 436
    //   #73	-> 447
    //   #74	-> 462
    //   #75	-> 479
    //   #76	-> 490
    //   #77	-> 498
    //   #78	-> 500
    //   #79	-> 555
    //   #80	-> 568
    //   #81	-> 623
    //   #82	-> 636
    //   #83	-> 691
    //   #77	-> 704
    //   #86	-> 707
    //   #87	-> 711
    //   #88	-> 724
    //   #89	-> 734
    //   #90	-> 744
    //   #91	-> 754
    //   #92	-> 764
    //   #93	-> 774
    //   #94	-> 789
    //   #95	-> 799
    //   #98	-> 809
    //   #99	-> 820
    //   #100	-> 884
    //   #101	-> 898
    //   #103	-> 925
    //   #104	-> 929
    //   #105	-> 937
    //   #106	-> 945
    //   #107	-> 955
    //   #108	-> 965
    //   #109	-> 975
    //   #110	-> 985
    //   #111	-> 1000
    //   #112	-> 1010
    //   #116	-> 1020
    //   #117	-> 1067
    //   #118	-> 1098
    //   #119	-> 1126
    //   #120	-> 1195
    //   #118	-> 1222
    //   #121	-> 1225
    //   #122	-> 1234
    //   #123	-> 1265
    //   #124	-> 1293
    //   #125	-> 1362
    //   #123	-> 1389
    //   #126	-> 1392
    //   #127	-> 1401
    //   #128	-> 1432
    //   #129	-> 1460
    //   #130	-> 1529
    //   #128	-> 1556
    //   #131	-> 1559
    //   #133	-> 1571
    //   #134	-> 1582
    //   #135	-> 1597
    //   #137	-> 1600
    //   #138	-> 1613
    //   #139	-> 1645
    //   #140	-> 1676
    //   #141	-> 1683
    //   #142	-> 1694
    //   #143	-> 1697
    //   #144	-> 1745
    //   #145	-> 1754
    //   #146	-> 1802
    //   #147	-> 1811
    //   #148	-> 1859
    //   #149	-> 1868
    //   #152	-> 1871
    //   #154	-> 1874
    //   #155	-> 1879
    //   #156	-> 1884
    //   #157	-> 1910
    //   #158	-> 1932
    //   #159	-> 1962
    //   #160	-> 1993
    //   #161	-> 2021
    //   #162	-> 2049
    //   #163	-> 2090
    //   #160	-> 2117
    //   #164	-> 2120
    //   #165	-> 2129
    //   #166	-> 2160
    //   #167	-> 2188
    //   #168	-> 2216
    //   #169	-> 2257
    //   #166	-> 2284
    //   #170	-> 2287
    //   #171	-> 2296
    //   #172	-> 2327
    //   #173	-> 2355
    //   #174	-> 2383
    //   #175	-> 2424
    //   #172	-> 2451
    //   #176	-> 2454
    //   #178	-> 2466
    //   #179	-> 2478
    //   #178	-> 2513
    //   #180	-> 2516
    //   #181	-> 2525
    //   #182	-> 2537
    //   #181	-> 2572
    //   #183	-> 2575
    //   #184	-> 2584
    //   #185	-> 2596
    //   #184	-> 2631
    //   #186	-> 2634
    //   #193	-> 2643
    //   #194	-> 2655
    //   #195	-> 2666
    //   #196	-> 2713
    //   #197	-> 2760
    //   #198	-> 2807
    //   #199	-> 2821
    //   #201	-> 2836
    //   #203	-> 2854
    //   #204	-> 2858
    //   #205	-> 2887
    //   #206	-> 2902
    //   #209	-> 2944
    //   #210	-> 2951
    //   #211	-> 2969
    //   #212	-> 2976
    //   #213	-> 2990
    //   #214	-> 3006
    //   #215	-> 3025
    //   #216	-> 3037
    //   #217	-> 3049
    //   #218	-> 3066
    //   #219	-> 3069
    //   #220	-> 3080
    //   #221	-> 3092
    //   #222	-> 3103
    //   #223	-> 3118
    //   #224	-> 3123
    //   #225	-> 3131
    //   #226	-> 3134
    //   #227	-> 3137
    //   #228	-> 3146
    //   #230	-> 3149
    //   #231	-> 3153
    //   #232	-> 3172
    //   #233	-> 3189
    //   #234	-> 3233
    //   #235	-> 3251
    //   #236	-> 3261
    //   #232	-> 3274
    //   #239	-> 3278
    //   #240	-> 3281
    //   #241	-> 3292
    //   #242	-> 3298
    //   #243	-> 3310
    //   #244	-> 3341
    //   #245	-> 3353
    //   #246	-> 3356
    //   #247	-> 3371
    //   #248	-> 3383
    //   #249	-> 3408
    //   #240	-> 3411
    //   #253	-> 3417
    //   #254	-> 3421
    //   #255	-> 3440
    //   #256	-> 3465
    //   #255	-> 3520
    //   #261	-> 3524
    //   #262	-> 3528
    //   #263	-> 3547
    //   #264	-> 3564
    //   #265	-> 3608
    //   #263	-> 3635
    //   #269	-> 3639
    //   #270	-> 3671
    //   #274	-> 3683
    //   #275	-> 3688
    //   #276	-> 3699
    //   #283	-> 3704
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   284	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   320	102	38	_ent	Lnet/minecraft/world/entity/Entity;
    //   789	20	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   711	98	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   1000	20	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   929	91	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   1035	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1082	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1113	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1141	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1169	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1210	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1249	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1280	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1308	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1336	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1377	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1416	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1447	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1475	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1503	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1544	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1676	195	41	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1613	261	38	_center	Lnet/minecraft/world/phys/Vec3;
    //   1645	229	39	_entfound	Ljava/util/List;
    //   1947	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1977	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2008	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2036	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2064	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2105	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2144	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2175	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2203	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2231	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2272	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2311	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2342	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2370	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2398	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2439	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2902	42	38	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2858	86	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   3153	125	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   3284	133	37	index0	I
    //   3421	103	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   3528	111	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	3705	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3705	1	x	D
    //   0	3705	3	y	D
    //   0	3705	5	z	D
    //   0	3705	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3696	8	z_pos	D
    //   12	3693	10	y_pos	D
    //   15	3690	12	x_pos	D
    //   18	3687	14	y_power	D
    //   21	3684	16	x_power	D
    //   24	3681	18	dis	D
    //   27	3678	20	yaw	D
    //   30	3675	22	pitch	D
    //   33	3672	24	yaw_cal	D
    //   36	3669	26	pitch_cal	D
    //   39	3666	28	z_power	D
    //   42	3663	30	NUM1	D
    //   46	3659	32	STR1	Ljava/lang/String;
    //   49	3656	33	owner_entity	Lnet/minecraft/world/entity/Entity;
    //   52	3653	34	logic_a	Z
    //   55	3650	35	ownerExist	Z
    //   58	3647	36	teleported	Z
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1645	229	39	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpiritsFlyingAttackProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */