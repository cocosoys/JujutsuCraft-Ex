package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AILiquidMetalProcedure {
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
    //   15: dconst_0
    //   16: dstore #11
    //   18: dconst_0
    //   19: dstore #13
    //   21: dconst_0
    //   22: dstore #15
    //   24: dconst_0
    //   25: dstore #17
    //   27: dconst_0
    //   28: dstore #19
    //   30: dconst_0
    //   31: dstore #21
    //   33: dconst_0
    //   34: dstore #23
    //   36: dconst_0
    //   37: dstore #25
    //   39: dconst_0
    //   40: dstore #27
    //   42: dconst_0
    //   43: dstore #29
    //   45: dconst_0
    //   46: dstore #31
    //   48: dconst_0
    //   49: dstore #33
    //   51: dconst_0
    //   52: dstore #35
    //   54: dconst_0
    //   55: dstore #37
    //   57: aload #7
    //   59: invokevirtual m_6084_ : ()Z
    //   62: ifeq -> 1720
    //   65: aload #7
    //   67: instanceof net/minecraft/world/entity/LivingEntity
    //   70: ifeq -> 112
    //   73: aload #7
    //   75: checkcast net/minecraft/world/entity/LivingEntity
    //   78: astore #39
    //   80: aload #39
    //   82: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   85: invokevirtual m_5776_ : ()Z
    //   88: ifne -> 112
    //   91: aload #39
    //   93: new net/minecraft/world/effect/MobEffectInstance
    //   96: dup
    //   97: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   100: bipush #60
    //   102: iconst_3
    //   103: iconst_0
    //   104: iconst_0
    //   105: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   108: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   111: pop
    //   112: aload_0
    //   113: aload #7
    //   115: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   118: istore #10
    //   120: iload #10
    //   122: ifeq -> 1457
    //   125: aload_0
    //   126: aload #7
    //   128: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   131: ldc 'OWNER_UUID'
    //   133: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   136: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   139: astore #8
    //   141: aload #7
    //   143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   146: ldc 'NameRanged_ranged'
    //   148: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   151: dconst_0
    //   152: dcmpl
    //   153: ifeq -> 761
    //   156: aload #7
    //   158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   161: ldc 'NameRanged_ranged'
    //   163: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   166: aload #8
    //   168: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   171: ldc 'NameRanged'
    //   173: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   176: dcmpl
    //   177: ifne -> 761
    //   180: aload #8
    //   182: instanceof net/minecraft/world/entity/LivingEntity
    //   185: ifeq -> 220
    //   188: aload #8
    //   190: checkcast net/minecraft/world/entity/LivingEntity
    //   193: astore #39
    //   195: aload #39
    //   197: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   200: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   203: ifeq -> 220
    //   206: aload #39
    //   208: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   211: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   214: invokevirtual m_19564_ : ()I
    //   217: goto -> 221
    //   220: iconst_0
    //   221: aload #7
    //   223: instanceof net/minecraft/world/entity/LivingEntity
    //   226: ifeq -> 261
    //   229: aload #7
    //   231: checkcast net/minecraft/world/entity/LivingEntity
    //   234: astore #40
    //   236: aload #40
    //   238: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   241: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   244: ifeq -> 261
    //   247: aload #40
    //   249: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   252: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   255: invokevirtual m_19564_ : ()I
    //   258: goto -> 262
    //   261: iconst_0
    //   262: if_icmple -> 352
    //   265: aload #7
    //   267: instanceof net/minecraft/world/entity/LivingEntity
    //   270: ifeq -> 352
    //   273: aload #7
    //   275: checkcast net/minecraft/world/entity/LivingEntity
    //   278: astore #41
    //   280: aload #41
    //   282: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   285: invokevirtual m_5776_ : ()Z
    //   288: ifne -> 352
    //   291: aload #41
    //   293: new net/minecraft/world/effect/MobEffectInstance
    //   296: dup
    //   297: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   300: ldc 2147483647
    //   302: aload #8
    //   304: instanceof net/minecraft/world/entity/LivingEntity
    //   307: ifeq -> 342
    //   310: aload #8
    //   312: checkcast net/minecraft/world/entity/LivingEntity
    //   315: astore #42
    //   317: aload #42
    //   319: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   322: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   325: ifeq -> 342
    //   328: aload #42
    //   330: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   333: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   336: invokevirtual m_19564_ : ()I
    //   339: goto -> 343
    //   342: iconst_0
    //   343: iconst_0
    //   344: iconst_0
    //   345: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   348: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   351: pop
    //   352: aload #7
    //   354: instanceof net/minecraft/world/entity/LivingEntity
    //   357: ifeq -> 375
    //   360: aload #7
    //   362: checkcast net/minecraft/world/entity/LivingEntity
    //   365: astore #39
    //   367: aload #39
    //   369: invokevirtual m_21223_ : ()F
    //   372: goto -> 377
    //   375: ldc -1.0
    //   377: aload #7
    //   379: instanceof net/minecraft/world/entity/LivingEntity
    //   382: ifeq -> 400
    //   385: aload #7
    //   387: checkcast net/minecraft/world/entity/LivingEntity
    //   390: astore #40
    //   392: aload #40
    //   394: invokevirtual m_21233_ : ()F
    //   397: goto -> 402
    //   400: ldc -1.0
    //   402: fcmpg
    //   403: ifge -> 479
    //   406: aload #7
    //   408: instanceof net/minecraft/world/entity/LivingEntity
    //   411: ifeq -> 432
    //   414: aload #7
    //   416: checkcast net/minecraft/world/entity/LivingEntity
    //   419: astore #41
    //   421: aload #41
    //   423: getstatic net/minecraft/world/effect/MobEffects.f_19605_ : Lnet/minecraft/world/effect/MobEffect;
    //   426: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   429: ifne -> 479
    //   432: aload #7
    //   434: instanceof net/minecraft/world/entity/LivingEntity
    //   437: ifeq -> 479
    //   440: aload #7
    //   442: checkcast net/minecraft/world/entity/LivingEntity
    //   445: astore #42
    //   447: aload #42
    //   449: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   452: invokevirtual m_5776_ : ()Z
    //   455: ifne -> 479
    //   458: aload #42
    //   460: new net/minecraft/world/effect/MobEffectInstance
    //   463: dup
    //   464: getstatic net/minecraft/world/effect/MobEffects.f_19605_ : Lnet/minecraft/world/effect/MobEffect;
    //   467: bipush #51
    //   469: iconst_0
    //   470: iconst_0
    //   471: iconst_0
    //   472: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   475: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   478: pop
    //   479: aload #8
    //   481: instanceof net/minecraft/world/entity/LivingEntity
    //   484: ifeq -> 617
    //   487: aload #8
    //   489: checkcast net/minecraft/world/entity/LivingEntity
    //   492: astore #39
    //   494: aload #39
    //   496: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   499: invokevirtual get : ()Ljava/lang/Object;
    //   502: checkcast net/minecraft/world/effect/MobEffect
    //   505: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   508: ifeq -> 617
    //   511: aload #7
    //   513: astore #40
    //   515: aload #40
    //   517: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   520: invokevirtual m_5776_ : ()Z
    //   523: ifne -> 617
    //   526: aload #40
    //   528: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   531: ifnull -> 617
    //   534: aload #40
    //   536: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   539: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   542: new net/minecraft/commands/CommandSourceStack
    //   545: dup
    //   546: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   549: aload #40
    //   551: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   554: aload #40
    //   556: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   559: aload #40
    //   561: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   564: instanceof net/minecraft/server/level/ServerLevel
    //   567: ifeq -> 581
    //   570: aload #40
    //   572: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   575: checkcast net/minecraft/server/level/ServerLevel
    //   578: goto -> 582
    //   581: aconst_null
    //   582: iconst_4
    //   583: aload #40
    //   585: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   588: invokeinterface getString : ()Ljava/lang/String;
    //   593: aload #40
    //   595: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   598: aload #40
    //   600: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   603: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   606: aload #40
    //   608: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   611: ldc 'kill @s'
    //   613: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   616: pop
    //   617: aload #8
    //   619: instanceof net/minecraft/world/entity/player/Player
    //   622: ifeq -> 761
    //   625: aload #8
    //   627: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   630: aconst_null
    //   631: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   634: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   637: dup
    //   638: invokespecial <init> : ()V
    //   641: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   644: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   647: getfield PlayerCursePower : D
    //   650: dconst_1
    //   651: dcmpg
    //   652: ifge -> 761
    //   655: aload #7
    //   657: astore #39
    //   659: aload #39
    //   661: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   664: invokevirtual m_5776_ : ()Z
    //   667: ifne -> 761
    //   670: aload #39
    //   672: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   675: ifnull -> 761
    //   678: aload #39
    //   680: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   683: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   686: new net/minecraft/commands/CommandSourceStack
    //   689: dup
    //   690: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   693: aload #39
    //   695: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   698: aload #39
    //   700: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   703: aload #39
    //   705: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   708: instanceof net/minecraft/server/level/ServerLevel
    //   711: ifeq -> 725
    //   714: aload #39
    //   716: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   719: checkcast net/minecraft/server/level/ServerLevel
    //   722: goto -> 726
    //   725: aconst_null
    //   726: iconst_4
    //   727: aload #39
    //   729: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   732: invokeinterface getString : ()Ljava/lang/String;
    //   737: aload #39
    //   739: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   742: aload #39
    //   744: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   747: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   750: aload #39
    //   752: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   755: ldc 'kill @s'
    //   757: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   760: pop
    //   761: aload #7
    //   763: invokevirtual m_20185_ : ()D
    //   766: dstore #27
    //   768: aload #7
    //   770: invokevirtual m_20186_ : ()D
    //   773: aload #7
    //   775: invokevirtual m_20206_ : ()F
    //   778: fconst_0
    //   779: fmul
    //   780: f2d
    //   781: dadd
    //   782: dstore #29
    //   784: aload #7
    //   786: invokevirtual m_20189_ : ()D
    //   789: dstore #31
    //   791: aload #7
    //   793: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   796: ldc 'NameRanged_ranged'
    //   798: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   801: dconst_0
    //   802: dcmpl
    //   803: ifeq -> 1343
    //   806: aload_0
    //   807: aload #7
    //   809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   812: ldc 'OWNER_UUID'
    //   814: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   817: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   820: astore #8
    //   822: aload #7
    //   824: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   827: ldc 'NameRanged_ranged'
    //   829: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   832: aload #8
    //   834: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   837: ldc 'NameRanged'
    //   839: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   842: dcmpl
    //   843: ifne -> 1343
    //   846: iconst_1
    //   847: istore #9
    //   849: aload #8
    //   851: invokevirtual m_146908_ : ()F
    //   854: f2d
    //   855: dstore #25
    //   857: aload #8
    //   859: invokevirtual m_146909_ : ()F
    //   862: f2d
    //   863: dstore #19
    //   865: aload #7
    //   867: invokevirtual m_20185_ : ()D
    //   870: dstore #17
    //   872: aload #7
    //   874: invokevirtual m_20186_ : ()D
    //   877: dstore #11
    //   879: aload #7
    //   881: invokevirtual m_20189_ : ()D
    //   884: dstore #13
    //   886: aload #7
    //   888: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   891: ldc 'move'
    //   893: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   896: dconst_0
    //   897: dcmpl
    //   898: ifne -> 917
    //   901: ldc2_w 3.0
    //   904: dstore #33
    //   906: ldc2_w 60.0
    //   909: dstore #35
    //   911: dconst_0
    //   912: dstore #37
    //   914: goto -> 943
    //   917: aload #7
    //   919: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   922: ldc 'move'
    //   924: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   927: dconst_1
    //   928: dcmpl
    //   929: ifne -> 943
    //   932: ldc2_w 5.0
    //   935: dstore #33
    //   937: dconst_0
    //   938: dstore #35
    //   940: dconst_1
    //   941: dstore #37
    //   943: aload #7
    //   945: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   948: ldc 'move'
    //   950: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   953: dconst_1
    //   954: dcmpl
    //   955: ifeq -> 1343
    //   958: aload #8
    //   960: invokevirtual m_20185_ : ()D
    //   963: dload #25
    //   965: ldc2_w 90.0
    //   968: dadd
    //   969: dload #35
    //   971: dadd
    //   972: invokestatic toRadians : (D)D
    //   975: invokestatic cos : (D)D
    //   978: dload #33
    //   980: dmul
    //   981: dadd
    //   982: dstore #15
    //   984: aload #8
    //   986: invokevirtual m_20186_ : ()D
    //   989: aload #8
    //   991: invokevirtual m_20206_ : ()F
    //   994: f2d
    //   995: ldc2_w 0.25
    //   998: dmul
    //   999: dadd
    //   1000: dload #37
    //   1002: dadd
    //   1003: dstore #21
    //   1005: aload #8
    //   1007: invokevirtual m_20189_ : ()D
    //   1010: dload #25
    //   1012: ldc2_w 90.0
    //   1015: dadd
    //   1016: dload #35
    //   1018: dadd
    //   1019: invokestatic toRadians : (D)D
    //   1022: invokestatic sin : (D)D
    //   1025: dload #33
    //   1027: dmul
    //   1028: dadd
    //   1029: dstore #23
    //   1031: dload #15
    //   1033: dload #17
    //   1035: dsub
    //   1036: invokestatic abs : (D)D
    //   1039: ldc2_w 0.5
    //   1042: dcmpl
    //   1043: ifle -> 1068
    //   1046: dload #17
    //   1048: dload #17
    //   1050: dload #15
    //   1052: dcmpl
    //   1053: ifle -> 1062
    //   1056: ldc2_w -0.5
    //   1059: goto -> 1065
    //   1062: ldc2_w 0.5
    //   1065: dadd
    //   1066: dstore #15
    //   1068: dload #21
    //   1070: dload #11
    //   1072: dsub
    //   1073: invokestatic abs : (D)D
    //   1076: ldc2_w 0.5
    //   1079: dcmpl
    //   1080: ifle -> 1105
    //   1083: dload #11
    //   1085: dload #11
    //   1087: dload #21
    //   1089: dcmpl
    //   1090: ifle -> 1099
    //   1093: ldc2_w -0.5
    //   1096: goto -> 1102
    //   1099: ldc2_w 0.5
    //   1102: dadd
    //   1103: dstore #21
    //   1105: dload #23
    //   1107: dload #13
    //   1109: dsub
    //   1110: invokestatic abs : (D)D
    //   1113: ldc2_w 0.5
    //   1116: dcmpl
    //   1117: ifle -> 1142
    //   1120: dload #13
    //   1122: dload #13
    //   1124: dload #23
    //   1126: dcmpl
    //   1127: ifle -> 1136
    //   1130: ldc2_w -0.5
    //   1133: goto -> 1139
    //   1136: ldc2_w 0.5
    //   1139: dadd
    //   1140: dstore #23
    //   1142: aload #7
    //   1144: astore #39
    //   1146: aload #39
    //   1148: dload #15
    //   1150: dload #21
    //   1152: dload #23
    //   1154: invokevirtual m_6021_ : (DDD)V
    //   1157: aload #39
    //   1159: instanceof net/minecraft/server/level/ServerPlayer
    //   1162: ifeq -> 1196
    //   1165: aload #39
    //   1167: checkcast net/minecraft/server/level/ServerPlayer
    //   1170: astore #40
    //   1172: aload #40
    //   1174: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1177: dload #15
    //   1179: dload #21
    //   1181: dload #23
    //   1183: aload #39
    //   1185: invokevirtual m_146908_ : ()F
    //   1188: aload #39
    //   1190: invokevirtual m_146909_ : ()F
    //   1193: invokevirtual m_9774_ : (DDDFF)V
    //   1196: aload #7
    //   1198: new net/minecraft/world/phys/Vec3
    //   1201: dup
    //   1202: aload #8
    //   1204: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1207: invokevirtual m_7096_ : ()D
    //   1210: aload #8
    //   1212: invokevirtual m_20096_ : ()Z
    //   1215: ifeq -> 1222
    //   1218: dconst_0
    //   1219: goto -> 1230
    //   1222: aload #8
    //   1224: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1227: invokevirtual m_7098_ : ()D
    //   1230: aload #8
    //   1232: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1235: invokevirtual m_7094_ : ()D
    //   1238: invokespecial <init> : (DDD)V
    //   1241: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1244: aload #7
    //   1246: astore #39
    //   1248: aload #39
    //   1250: aload #8
    //   1252: invokevirtual m_146908_ : ()F
    //   1255: invokevirtual m_146922_ : (F)V
    //   1258: aload #39
    //   1260: aload #8
    //   1262: invokevirtual m_146909_ : ()F
    //   1265: invokevirtual m_146926_ : (F)V
    //   1268: aload #39
    //   1270: aload #39
    //   1272: invokevirtual m_146908_ : ()F
    //   1275: invokevirtual m_5618_ : (F)V
    //   1278: aload #39
    //   1280: aload #39
    //   1282: invokevirtual m_146908_ : ()F
    //   1285: invokevirtual m_5616_ : (F)V
    //   1288: aload #39
    //   1290: aload #39
    //   1292: invokevirtual m_146908_ : ()F
    //   1295: putfield f_19859_ : F
    //   1298: aload #39
    //   1300: aload #39
    //   1302: invokevirtual m_146909_ : ()F
    //   1305: putfield f_19860_ : F
    //   1308: aload #39
    //   1310: instanceof net/minecraft/world/entity/LivingEntity
    //   1313: ifeq -> 1343
    //   1316: aload #39
    //   1318: checkcast net/minecraft/world/entity/LivingEntity
    //   1321: astore #40
    //   1323: aload #40
    //   1325: aload #40
    //   1327: invokevirtual m_146908_ : ()F
    //   1330: putfield f_20884_ : F
    //   1333: aload #40
    //   1335: aload #40
    //   1337: invokevirtual m_146908_ : ()F
    //   1340: putfield f_20886_ : F
    //   1343: iload #9
    //   1345: ifne -> 1563
    //   1348: aload #7
    //   1350: astore #39
    //   1352: aload #39
    //   1354: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1357: invokevirtual m_5776_ : ()Z
    //   1360: ifne -> 1454
    //   1363: aload #39
    //   1365: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1368: ifnull -> 1454
    //   1371: aload #39
    //   1373: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1376: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1379: new net/minecraft/commands/CommandSourceStack
    //   1382: dup
    //   1383: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1386: aload #39
    //   1388: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1391: aload #39
    //   1393: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1396: aload #39
    //   1398: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1401: instanceof net/minecraft/server/level/ServerLevel
    //   1404: ifeq -> 1418
    //   1407: aload #39
    //   1409: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1412: checkcast net/minecraft/server/level/ServerLevel
    //   1415: goto -> 1419
    //   1418: aconst_null
    //   1419: iconst_4
    //   1420: aload #39
    //   1422: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1425: invokeinterface getString : ()Ljava/lang/String;
    //   1430: aload #39
    //   1432: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1435: aload #39
    //   1437: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1440: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1443: aload #39
    //   1445: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1448: ldc 'kill @s'
    //   1450: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1453: pop
    //   1454: goto -> 1563
    //   1457: aload #7
    //   1459: astore #39
    //   1461: aload #39
    //   1463: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1466: invokevirtual m_5776_ : ()Z
    //   1469: ifne -> 1563
    //   1472: aload #39
    //   1474: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1477: ifnull -> 1563
    //   1480: aload #39
    //   1482: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1485: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1488: new net/minecraft/commands/CommandSourceStack
    //   1491: dup
    //   1492: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1495: aload #39
    //   1497: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1500: aload #39
    //   1502: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1505: aload #39
    //   1507: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1510: instanceof net/minecraft/server/level/ServerLevel
    //   1513: ifeq -> 1527
    //   1516: aload #39
    //   1518: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1521: checkcast net/minecraft/server/level/ServerLevel
    //   1524: goto -> 1528
    //   1527: aconst_null
    //   1528: iconst_4
    //   1529: aload #39
    //   1531: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1534: invokeinterface getString : ()Ljava/lang/String;
    //   1539: aload #39
    //   1541: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1544: aload #39
    //   1546: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1549: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1552: aload #39
    //   1554: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1557: ldc 'kill @s'
    //   1559: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1562: pop
    //   1563: aload #7
    //   1565: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1568: ldc 'move'
    //   1570: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1573: dconst_1
    //   1574: dcmpl
    //   1575: ifne -> 1591
    //   1578: aload_0
    //   1579: dload_1
    //   1580: dload_3
    //   1581: dload #5
    //   1583: aload #7
    //   1585: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1588: goto -> 1820
    //   1591: iconst_1
    //   1592: istore #9
    //   1594: aload #8
    //   1596: instanceof net/minecraft/world/entity/LivingEntity
    //   1599: ifeq -> 1623
    //   1602: aload #8
    //   1604: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1607: ldc_w 'skill'
    //   1610: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1613: ldc2_w 3910.0
    //   1616: dcmpl
    //   1617: ifne -> 1623
    //   1620: iconst_0
    //   1621: istore #9
    //   1623: iload #9
    //   1625: ifeq -> 1712
    //   1628: aload_0
    //   1629: instanceof net/minecraft/server/level/ServerLevel
    //   1632: ifeq -> 1712
    //   1635: aload_0
    //   1636: checkcast net/minecraft/server/level/ServerLevel
    //   1639: astore #39
    //   1641: aload #39
    //   1643: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_LIQUID_METAL : Lnet/minecraftforge/registries/RegistryObject;
    //   1646: invokevirtual get : ()Ljava/lang/Object;
    //   1649: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1652: dload_1
    //   1653: dload_3
    //   1654: aload #7
    //   1656: invokevirtual m_20206_ : ()F
    //   1659: f2d
    //   1660: ldc2_w 0.5
    //   1663: dmul
    //   1664: dadd
    //   1665: dload #5
    //   1667: aload #7
    //   1669: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1672: ldc2_w 5.0
    //   1675: dmul
    //   1676: d2i
    //   1677: aload #7
    //   1679: invokevirtual m_20205_ : ()F
    //   1682: f2d
    //   1683: ldc2_w 0.5
    //   1686: dmul
    //   1687: aload #7
    //   1689: invokevirtual m_20206_ : ()F
    //   1692: f2d
    //   1693: ldc2_w 0.5
    //   1696: dmul
    //   1697: aload #7
    //   1699: invokevirtual m_20205_ : ()F
    //   1702: f2d
    //   1703: ldc2_w 0.5
    //   1706: dmul
    //   1707: dconst_0
    //   1708: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1711: pop
    //   1712: aload #7
    //   1714: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1717: goto -> 1820
    //   1720: aload_0
    //   1721: instanceof net/minecraft/server/level/ServerLevel
    //   1724: ifeq -> 1804
    //   1727: aload_0
    //   1728: checkcast net/minecraft/server/level/ServerLevel
    //   1731: astore #39
    //   1733: aload #39
    //   1735: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_LIQUID_METAL : Lnet/minecraftforge/registries/RegistryObject;
    //   1738: invokevirtual get : ()Ljava/lang/Object;
    //   1741: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1744: dload_1
    //   1745: dload_3
    //   1746: aload #7
    //   1748: invokevirtual m_20206_ : ()F
    //   1751: f2d
    //   1752: ldc2_w 0.5
    //   1755: dmul
    //   1756: dadd
    //   1757: dload #5
    //   1759: aload #7
    //   1761: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1764: ldc2_w 25.0
    //   1767: dmul
    //   1768: d2i
    //   1769: aload #7
    //   1771: invokevirtual m_20205_ : ()F
    //   1774: f2d
    //   1775: ldc2_w 0.5
    //   1778: dmul
    //   1779: aload #7
    //   1781: invokevirtual m_20206_ : ()F
    //   1784: f2d
    //   1785: ldc2_w 0.5
    //   1788: dmul
    //   1789: aload #7
    //   1791: invokevirtual m_20205_ : ()F
    //   1794: f2d
    //   1795: ldc2_w 0.5
    //   1798: dmul
    //   1799: dconst_1
    //   1800: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1803: pop
    //   1804: aload #7
    //   1806: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1809: invokevirtual m_5776_ : ()Z
    //   1812: ifne -> 1820
    //   1815: aload #7
    //   1817: invokevirtual m_146870_ : ()V
    //   1820: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #22	-> 0
    //   #23	-> 5
    //   #24	-> 6
    //   #25	-> 9
    //   #26	-> 12
    //   #27	-> 15
    //   #28	-> 18
    //   #29	-> 21
    //   #30	-> 24
    //   #31	-> 27
    //   #32	-> 30
    //   #33	-> 33
    //   #34	-> 36
    //   #35	-> 39
    //   #36	-> 42
    //   #37	-> 45
    //   #38	-> 48
    //   #39	-> 51
    //   #40	-> 54
    //   #41	-> 57
    //   #42	-> 65
    //   #43	-> 91
    //   #44	-> 112
    //   #45	-> 120
    //   #46	-> 125
    //   #47	-> 141
    //   #48	-> 156
    //   #49	-> 180
    //   #50	-> 206
    //   #51	-> 220
    //   #52	-> 265
    //   #53	-> 291
    //   #54	-> 302
    //   #53	-> 348
    //   #56	-> 352
    //   #57	-> 406
    //   #58	-> 432
    //   #59	-> 458
    //   #62	-> 479
    //   #64	-> 511
    //   #65	-> 515
    //   #66	-> 534
    //   #67	-> 585
    //   #66	-> 613
    //   #71	-> 617
    //   #72	-> 625
    //   #74	-> 655
    //   #75	-> 659
    //   #76	-> 678
    //   #77	-> 703
    //   #76	-> 757
    //   #84	-> 761
    //   #85	-> 768
    //   #86	-> 784
    //   #87	-> 791
    //   #88	-> 806
    //   #89	-> 822
    //   #90	-> 846
    //   #91	-> 849
    //   #92	-> 857
    //   #93	-> 865
    //   #94	-> 872
    //   #95	-> 879
    //   #96	-> 886
    //   #97	-> 901
    //   #98	-> 906
    //   #99	-> 911
    //   #100	-> 917
    //   #101	-> 932
    //   #102	-> 937
    //   #103	-> 940
    //   #105	-> 943
    //   #106	-> 958
    //   #107	-> 984
    //   #108	-> 1005
    //   #109	-> 1031
    //   #110	-> 1046
    //   #112	-> 1068
    //   #113	-> 1083
    //   #115	-> 1105
    //   #116	-> 1120
    //   #119	-> 1142
    //   #120	-> 1146
    //   #121	-> 1157
    //   #122	-> 1172
    //   #124	-> 1196
    //   #126	-> 1244
    //   #127	-> 1248
    //   #128	-> 1258
    //   #129	-> 1268
    //   #130	-> 1278
    //   #131	-> 1288
    //   #132	-> 1298
    //   #133	-> 1308
    //   #134	-> 1323
    //   #135	-> 1333
    //   #141	-> 1343
    //   #143	-> 1348
    //   #144	-> 1352
    //   #145	-> 1371
    //   #146	-> 1422
    //   #145	-> 1450
    //   #148	-> 1454
    //   #152	-> 1457
    //   #153	-> 1461
    //   #154	-> 1480
    //   #155	-> 1531
    //   #154	-> 1559
    //   #159	-> 1563
    //   #160	-> 1578
    //   #162	-> 1591
    //   #163	-> 1594
    //   #164	-> 1602
    //   #165	-> 1620
    //   #168	-> 1623
    //   #169	-> 1628
    //   #170	-> 1641
    //   #171	-> 1689
    //   #170	-> 1708
    //   #173	-> 1712
    //   #176	-> 1720
    //   #177	-> 1733
    //   #178	-> 1781
    //   #177	-> 1800
    //   #179	-> 1804
    //   #180	-> 1815
    //   #182	-> 1820
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   80	32	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   195	25	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   236	25	40	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   317	25	42	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   280	72	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   367	8	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   392	8	40	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   421	11	41	_livEnt13	Lnet/minecraft/world/entity/LivingEntity;
    //   447	32	42	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   515	102	40	_ent	Lnet/minecraft/world/entity/Entity;
    //   494	123	39	_livEnt15	Lnet/minecraft/world/entity/LivingEntity;
    //   659	102	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1172	24	40	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1146	50	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1323	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1248	95	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1352	102	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1461	102	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   1641	71	39	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1733	71	39	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	1821	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1821	1	x	D
    //   0	1821	3	y	D
    //   0	1821	5	z	D
    //   0	1821	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1812	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	1809	9	logic_a	Z
    //   15	1806	10	LogicOwner	Z
    //   18	1803	11	y_power	D
    //   21	1800	13	z_power	D
    //   24	1797	15	x_target	D
    //   27	1794	17	x_power	D
    //   30	1791	19	pitch	D
    //   33	1788	21	y_target	D
    //   36	1785	23	z_target	D
    //   39	1782	25	yaw	D
    //   42	1779	27	x_pos	D
    //   45	1776	29	y_pos	D
    //   48	1773	31	z_pos	D
    //   51	1770	33	dis	D
    //   54	1767	35	degree	D
    //   57	1764	37	height	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AILiquidMetalProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */