package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class HanakoSpawnCursedSpiritProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: dconst_0
    //   11: dstore #6
    //   13: dconst_0
    //   14: dstore #8
    //   16: dconst_0
    //   17: dstore #10
    //   19: dconst_0
    //   20: dstore #12
    //   22: dconst_0
    //   23: dstore #14
    //   25: dconst_0
    //   26: dstore #16
    //   28: dconst_0
    //   29: dstore #18
    //   31: iconst_0
    //   32: istore #20
    //   34: aload_1
    //   35: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   38: ldc 'friend_num'
    //   40: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   43: dconst_0
    //   44: dcmpl
    //   45: ifne -> 60
    //   48: aload_1
    //   49: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   52: ldc 'friend_num'
    //   54: invokestatic random : ()D
    //   57: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   60: aload_1
    //   61: invokevirtual m_146908_ : ()F
    //   64: f2d
    //   65: dstore #18
    //   67: aload_1
    //   68: invokevirtual m_146909_ : ()F
    //   71: f2d
    //   72: dstore #12
    //   74: aload_1
    //   75: instanceof net/minecraft/world/entity/LivingEntity
    //   78: ifeq -> 113
    //   81: aload_1
    //   82: checkcast net/minecraft/world/entity/LivingEntity
    //   85: astore #21
    //   87: aload #21
    //   89: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   92: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   95: ifeq -> 113
    //   98: aload #21
    //   100: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   103: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   106: invokevirtual m_19564_ : ()I
    //   109: i2d
    //   110: goto -> 114
    //   113: dconst_0
    //   114: dstore #4
    //   116: aload_1
    //   117: instanceof net/minecraft/world/entity/player/Player
    //   120: ifne -> 135
    //   123: aload_1
    //   124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   127: ldc 'Player'
    //   129: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   132: ifeq -> 139
    //   135: iconst_1
    //   136: goto -> 140
    //   139: iconst_0
    //   140: istore #20
    //   142: invokestatic random : ()D
    //   145: ldc2_w 0.2
    //   148: dcmpg
    //   149: ifge -> 158
    //   152: ldc2_w 2.0
    //   155: goto -> 161
    //   158: ldc2_w 3.0
    //   161: dstore #8
    //   163: dload #8
    //   165: ldc2_w 3.0
    //   168: dcmpl
    //   169: ifne -> 404
    //   172: iconst_0
    //   173: istore #21
    //   175: iload #21
    //   177: sipush #256
    //   180: if_icmpge -> 401
    //   183: invokestatic random : ()D
    //   186: ldc2_w 18.0
    //   189: dmul
    //   190: invokestatic ceil : (D)D
    //   193: dstore #6
    //   195: dload #6
    //   197: dconst_1
    //   198: dcmpl
    //   199: ifeq -> 238
    //   202: dload #6
    //   204: ldc2_w 2.0
    //   207: dcmpl
    //   208: ifeq -> 238
    //   211: dload #6
    //   213: ldc2_w 3.0
    //   216: dcmpl
    //   217: ifeq -> 238
    //   220: dload #6
    //   222: ldc2_w 5.0
    //   225: dcmpl
    //   226: ifeq -> 238
    //   229: dload #6
    //   231: ldc2_w 16.0
    //   234: dcmpl
    //   235: ifne -> 245
    //   238: ldc2_w 2.0
    //   241: dstore_2
    //   242: goto -> 401
    //   245: dload #6
    //   247: ldc2_w 4.0
    //   250: dcmpl
    //   251: ifne -> 261
    //   254: ldc2_w 4.0
    //   257: dstore_2
    //   258: goto -> 401
    //   261: dload #6
    //   263: ldc2_w 6.0
    //   266: dcmpl
    //   267: ifeq -> 297
    //   270: dload #6
    //   272: ldc2_w 14.0
    //   275: dcmpl
    //   276: ifeq -> 297
    //   279: dload #6
    //   281: ldc2_w 15.0
    //   284: dcmpl
    //   285: ifeq -> 297
    //   288: dload #6
    //   290: ldc2_w 17.0
    //   293: dcmpl
    //   294: ifne -> 304
    //   297: ldc2_w 4.0
    //   300: dstore_2
    //   301: goto -> 401
    //   304: dload #6
    //   306: ldc2_w 8.0
    //   309: dcmpl
    //   310: ifeq -> 331
    //   313: dload #6
    //   315: ldc2_w 10.0
    //   318: dcmpl
    //   319: ifeq -> 331
    //   322: dload #6
    //   324: ldc2_w 13.0
    //   327: dcmpl
    //   328: ifne -> 338
    //   331: ldc2_w 2.0
    //   334: dstore_2
    //   335: goto -> 401
    //   338: dload #6
    //   340: ldc2_w 11.0
    //   343: dcmpl
    //   344: ifeq -> 356
    //   347: dload #6
    //   349: ldc2_w 12.0
    //   352: dcmpl
    //   353: ifne -> 361
    //   356: dconst_1
    //   357: dstore_2
    //   358: goto -> 401
    //   361: dload #6
    //   363: ldc2_w 9.0
    //   366: dcmpl
    //   367: ifeq -> 388
    //   370: dload #6
    //   372: ldc2_w 13.0
    //   375: dcmpl
    //   376: ifeq -> 388
    //   379: dload #6
    //   381: ldc2_w 18.0
    //   384: dcmpl
    //   385: ifne -> 395
    //   388: ldc2_w 4.0
    //   391: dstore_2
    //   392: goto -> 401
    //   395: iinc #21, 1
    //   398: goto -> 175
    //   401: goto -> 490
    //   404: dload #8
    //   406: ldc2_w 2.0
    //   409: dcmpl
    //   410: ifne -> 490
    //   413: iconst_0
    //   414: istore #21
    //   416: iload #21
    //   418: sipush #256
    //   421: if_icmpge -> 490
    //   424: invokestatic random : ()D
    //   427: ldc2_w 9.0
    //   430: dmul
    //   431: invokestatic ceil : (D)D
    //   434: dstore #6
    //   436: dload #6
    //   438: dconst_1
    //   439: dcmpl
    //   440: ifeq -> 479
    //   443: dload #6
    //   445: ldc2_w 4.0
    //   448: dcmpl
    //   449: ifeq -> 479
    //   452: dload #6
    //   454: ldc2_w 5.0
    //   457: dcmpl
    //   458: ifeq -> 479
    //   461: dload #6
    //   463: ldc2_w 8.0
    //   466: dcmpl
    //   467: ifeq -> 479
    //   470: dload #6
    //   472: ldc2_w 9.0
    //   475: dcmpl
    //   476: ifne -> 484
    //   479: dconst_1
    //   480: dstore_2
    //   481: goto -> 490
    //   484: iinc #21, 1
    //   487: goto -> 416
    //   490: iconst_0
    //   491: istore #21
    //   493: iload #21
    //   495: dload_2
    //   496: invokestatic round : (D)J
    //   499: l2i
    //   500: if_icmpge -> 1384
    //   503: aload_1
    //   504: astore #22
    //   506: aload #22
    //   508: dload #18
    //   510: invokestatic random : ()D
    //   513: ldc2_w 0.5
    //   516: dsub
    //   517: ldc2_w 360.0
    //   520: dmul
    //   521: dadd
    //   522: d2f
    //   523: invokevirtual m_146922_ : (F)V
    //   526: aload #22
    //   528: dload #12
    //   530: dconst_0
    //   531: invokestatic min : (DD)D
    //   534: d2f
    //   535: invokevirtual m_146926_ : (F)V
    //   538: aload #22
    //   540: aload #22
    //   542: invokevirtual m_146908_ : ()F
    //   545: invokevirtual m_5618_ : (F)V
    //   548: aload #22
    //   550: aload #22
    //   552: invokevirtual m_146908_ : ()F
    //   555: invokevirtual m_5616_ : (F)V
    //   558: aload #22
    //   560: aload #22
    //   562: invokevirtual m_146908_ : ()F
    //   565: putfield f_19859_ : F
    //   568: aload #22
    //   570: aload #22
    //   572: invokevirtual m_146909_ : ()F
    //   575: putfield f_19860_ : F
    //   578: aload #22
    //   580: instanceof net/minecraft/world/entity/LivingEntity
    //   583: ifeq -> 613
    //   586: aload #22
    //   588: checkcast net/minecraft/world/entity/LivingEntity
    //   591: astore #23
    //   593: aload #23
    //   595: aload #23
    //   597: invokevirtual m_146908_ : ()F
    //   600: putfield f_20884_ : F
    //   603: aload #23
    //   605: aload #23
    //   607: invokevirtual m_146908_ : ()F
    //   610: putfield f_20886_ : F
    //   613: aload_1
    //   614: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   617: new net/minecraft/world/level/ClipContext
    //   620: dup
    //   621: aload_1
    //   622: fconst_1
    //   623: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   626: aload_1
    //   627: fconst_1
    //   628: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   631: aload_1
    //   632: fconst_1
    //   633: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   636: dconst_1
    //   637: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   640: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   643: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   646: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   649: aload_1
    //   650: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   653: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   656: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   659: invokevirtual m_123341_ : ()I
    //   662: i2d
    //   663: dstore #10
    //   665: aload_1
    //   666: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   669: new net/minecraft/world/level/ClipContext
    //   672: dup
    //   673: aload_1
    //   674: fconst_1
    //   675: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   678: aload_1
    //   679: fconst_1
    //   680: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   683: aload_1
    //   684: fconst_1
    //   685: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   688: dconst_0
    //   689: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   692: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   695: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   698: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   701: aload_1
    //   702: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   705: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   708: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   711: invokevirtual m_123342_ : ()I
    //   714: i2d
    //   715: dstore #14
    //   717: aload_1
    //   718: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   721: new net/minecraft/world/level/ClipContext
    //   724: dup
    //   725: aload_1
    //   726: fconst_1
    //   727: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   730: aload_1
    //   731: fconst_1
    //   732: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   735: aload_1
    //   736: fconst_1
    //   737: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   740: dconst_1
    //   741: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   744: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   747: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   750: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   753: aload_1
    //   754: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   757: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   760: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   763: invokevirtual m_123343_ : ()I
    //   766: i2d
    //   767: dstore #16
    //   769: aload_0
    //   770: instanceof net/minecraft/server/level/ServerLevel
    //   773: ifeq -> 854
    //   776: aload_0
    //   777: checkcast net/minecraft/server/level/ServerLevel
    //   780: astore #22
    //   782: aload #22
    //   784: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   787: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   790: new net/minecraft/commands/CommandSourceStack
    //   793: dup
    //   794: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   797: new net/minecraft/world/phys/Vec3
    //   800: dup
    //   801: dload #10
    //   803: dload #14
    //   805: dload #16
    //   807: invokespecial <init> : (DDD)V
    //   810: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   813: aload #22
    //   815: iconst_4
    //   816: ldc ''
    //   818: ldc ''
    //   820: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   823: aload #22
    //   825: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   828: aconst_null
    //   829: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   832: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   835: dload #8
    //   837: invokestatic round : (D)J
    //   840: dload #6
    //   842: invokestatic round : (D)J
    //   845: <illegal opcode> makeConcatWithConstants : (JJ)Ljava/lang/String;
    //   850: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   853: pop
    //   854: new net/minecraft/world/phys/Vec3
    //   857: dup
    //   858: dload #10
    //   860: dload #14
    //   862: dload #16
    //   864: invokespecial <init> : (DDD)V
    //   867: astore #22
    //   869: aload_0
    //   870: ldc net/minecraft/world/entity/Entity
    //   872: new net/minecraft/world/phys/AABB
    //   875: dup
    //   876: aload #22
    //   878: aload #22
    //   880: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   883: ldc2_w 0.5
    //   886: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   889: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   894: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   899: astore #23
    //   901: aload #23
    //   903: invokeinterface iterator : ()Ljava/util/Iterator;
    //   908: astore #24
    //   910: aload #24
    //   912: invokeinterface hasNext : ()Z
    //   917: ifeq -> 1338
    //   920: aload #24
    //   922: invokeinterface next : ()Ljava/lang/Object;
    //   927: checkcast net/minecraft/world/entity/Entity
    //   930: astore #25
    //   932: aload #25
    //   934: instanceof net/minecraft/world/entity/LivingEntity
    //   937: ifeq -> 1335
    //   940: aload #25
    //   942: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   945: ldc 'friend_num'
    //   947: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   950: dconst_0
    //   951: dcmpl
    //   952: ifne -> 1335
    //   955: aload #25
    //   957: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   960: ldc_w 'CursedSpirit'
    //   963: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   966: ifeq -> 1335
    //   969: aload #25
    //   971: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   974: ldc_w 'OWNER_UUID'
    //   977: aload_1
    //   978: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   981: ldc_w 'OWNER_UUID'
    //   984: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   987: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   990: aload #25
    //   992: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   995: ldc 'friend_num'
    //   997: aload_1
    //   998: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1001: ldc 'friend_num'
    //   1003: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1006: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1009: aload #25
    //   1011: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1014: ldc_w 'friend_num_worker'
    //   1017: aload_1
    //   1018: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1021: ldc 'friend_num'
    //   1023: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1026: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1029: aload #25
    //   1031: astore #26
    //   1033: aload #26
    //   1035: dload #18
    //   1037: d2f
    //   1038: invokevirtual m_146922_ : (F)V
    //   1041: aload #26
    //   1043: dload #12
    //   1045: d2f
    //   1046: invokevirtual m_146926_ : (F)V
    //   1049: aload #26
    //   1051: aload #26
    //   1053: invokevirtual m_146908_ : ()F
    //   1056: invokevirtual m_5618_ : (F)V
    //   1059: aload #26
    //   1061: aload #26
    //   1063: invokevirtual m_146908_ : ()F
    //   1066: invokevirtual m_5616_ : (F)V
    //   1069: aload #26
    //   1071: aload #26
    //   1073: invokevirtual m_146908_ : ()F
    //   1076: putfield f_19859_ : F
    //   1079: aload #26
    //   1081: aload #26
    //   1083: invokevirtual m_146909_ : ()F
    //   1086: putfield f_19860_ : F
    //   1089: aload #26
    //   1091: instanceof net/minecraft/world/entity/LivingEntity
    //   1094: ifeq -> 1124
    //   1097: aload #26
    //   1099: checkcast net/minecraft/world/entity/LivingEntity
    //   1102: astore #27
    //   1104: aload #27
    //   1106: aload #27
    //   1108: invokevirtual m_146908_ : ()F
    //   1111: putfield f_20884_ : F
    //   1114: aload #27
    //   1116: aload #27
    //   1118: invokevirtual m_146908_ : ()F
    //   1121: putfield f_20886_ : F
    //   1124: aload #25
    //   1126: instanceof net/minecraft/world/entity/LivingEntity
    //   1129: ifeq -> 1171
    //   1132: aload #25
    //   1134: checkcast net/minecraft/world/entity/LivingEntity
    //   1137: astore #26
    //   1139: aload #26
    //   1141: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1144: invokevirtual m_5776_ : ()Z
    //   1147: ifne -> 1171
    //   1150: aload #26
    //   1152: new net/minecraft/world/effect/MobEffectInstance
    //   1155: dup
    //   1156: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1159: iconst_1
    //   1160: bipush #9
    //   1162: iconst_0
    //   1163: iconst_0
    //   1164: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1167: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1170: pop
    //   1171: aload #25
    //   1173: instanceof net/minecraft/world/entity/LivingEntity
    //   1176: ifeq -> 1266
    //   1179: aload #25
    //   1181: checkcast net/minecraft/world/entity/LivingEntity
    //   1184: astore #26
    //   1186: aload #26
    //   1188: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1191: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1194: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1197: ifeq -> 1266
    //   1200: aload #26
    //   1202: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1205: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1208: aload #25
    //   1210: instanceof net/minecraft/world/entity/LivingEntity
    //   1213: ifeq -> 1251
    //   1216: aload #25
    //   1218: checkcast net/minecraft/world/entity/LivingEntity
    //   1221: astore #27
    //   1223: aload #27
    //   1225: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1228: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1231: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1234: ifeq -> 1251
    //   1237: aload #27
    //   1239: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1242: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1245: invokevirtual m_22115_ : ()D
    //   1248: goto -> 1252
    //   1251: dconst_0
    //   1252: dload #4
    //   1254: ldc2_w 3.0
    //   1257: dmul
    //   1258: ldc2_w 0.5
    //   1261: dmul
    //   1262: dadd
    //   1263: invokevirtual m_22100_ : (D)V
    //   1266: aload #25
    //   1268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1271: ldc_w 'JujutsuSorcerer'
    //   1274: aload_1
    //   1275: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1278: ldc_w 'JujutsuSorcerer'
    //   1281: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1284: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1287: aload #25
    //   1289: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1292: ldc_w 'CurseUser'
    //   1295: aload_1
    //   1296: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1299: ldc_w 'CurseUser'
    //   1302: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1305: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1308: aload #25
    //   1310: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1313: ldc 'Player'
    //   1315: iload #20
    //   1317: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1320: aload #25
    //   1322: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1325: ldc_w 'Shikigami'
    //   1328: iconst_1
    //   1329: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1332: goto -> 1338
    //   1335: goto -> 910
    //   1338: aload_0
    //   1339: instanceof net/minecraft/server/level/ServerLevel
    //   1342: ifeq -> 1378
    //   1345: aload_0
    //   1346: checkcast net/minecraft/server/level/ServerLevel
    //   1349: astore #22
    //   1351: aload #22
    //   1353: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1356: dload #10
    //   1358: dload #14
    //   1360: dload #16
    //   1362: bipush #25
    //   1364: ldc2_w 0.5
    //   1367: ldc2_w 0.5
    //   1370: ldc2_w 0.5
    //   1373: dconst_0
    //   1374: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1377: pop
    //   1378: iinc #21, 1
    //   1381: goto -> 493
    //   1384: aload_1
    //   1385: astore #21
    //   1387: aload #21
    //   1389: dload #18
    //   1391: d2f
    //   1392: invokevirtual m_146922_ : (F)V
    //   1395: aload #21
    //   1397: dload #12
    //   1399: d2f
    //   1400: invokevirtual m_146926_ : (F)V
    //   1403: aload #21
    //   1405: aload #21
    //   1407: invokevirtual m_146908_ : ()F
    //   1410: invokevirtual m_5618_ : (F)V
    //   1413: aload #21
    //   1415: aload #21
    //   1417: invokevirtual m_146908_ : ()F
    //   1420: invokevirtual m_5616_ : (F)V
    //   1423: aload #21
    //   1425: aload #21
    //   1427: invokevirtual m_146908_ : ()F
    //   1430: putfield f_19859_ : F
    //   1433: aload #21
    //   1435: aload #21
    //   1437: invokevirtual m_146909_ : ()F
    //   1440: putfield f_19860_ : F
    //   1443: aload #21
    //   1445: instanceof net/minecraft/world/entity/LivingEntity
    //   1448: ifeq -> 1478
    //   1451: aload #21
    //   1453: checkcast net/minecraft/world/entity/LivingEntity
    //   1456: astore #22
    //   1458: aload #22
    //   1460: aload #22
    //   1462: invokevirtual m_146908_ : ()F
    //   1465: putfield f_20884_ : F
    //   1468: aload #22
    //   1470: aload #22
    //   1472: invokevirtual m_146908_ : ()F
    //   1475: putfield f_20886_ : F
    //   1478: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #24	-> 0
    //   #25	-> 4
    //   #26	-> 5
    //   #27	-> 7
    //   #28	-> 10
    //   #29	-> 13
    //   #30	-> 16
    //   #31	-> 19
    //   #32	-> 22
    //   #33	-> 25
    //   #34	-> 28
    //   #35	-> 31
    //   #36	-> 34
    //   #37	-> 48
    //   #39	-> 60
    //   #40	-> 67
    //   #41	-> 74
    //   #42	-> 116
    //   #43	-> 142
    //   #44	-> 163
    //   #45	-> 172
    //   #46	-> 183
    //   #47	-> 195
    //   #48	-> 238
    //   #49	-> 245
    //   #50	-> 254
    //   #51	-> 261
    //   #52	-> 297
    //   #53	-> 304
    //   #54	-> 331
    //   #55	-> 338
    //   #56	-> 356
    //   #57	-> 361
    //   #58	-> 388
    //   #45	-> 395
    //   #64	-> 404
    //   #65	-> 413
    //   #66	-> 424
    //   #67	-> 436
    //   #68	-> 479
    //   #65	-> 484
    //   #75	-> 490
    //   #77	-> 503
    //   #78	-> 506
    //   #79	-> 526
    //   #80	-> 538
    //   #81	-> 548
    //   #82	-> 558
    //   #83	-> 568
    //   #84	-> 578
    //   #85	-> 593
    //   #86	-> 603
    //   #89	-> 613
    //   #90	-> 665
    //   #91	-> 717
    //   #92	-> 769
    //   #93	-> 782
    //   #94	-> 837
    //   #93	-> 850
    //   #96	-> 854
    //   #97	-> 869
    //   #98	-> 901
    //   #99	-> 932
    //   #100	-> 940
    //   #101	-> 969
    //   #102	-> 990
    //   #103	-> 1009
    //   #105	-> 1029
    //   #106	-> 1033
    //   #107	-> 1041
    //   #108	-> 1049
    //   #109	-> 1059
    //   #110	-> 1069
    //   #111	-> 1079
    //   #112	-> 1089
    //   #113	-> 1104
    //   #114	-> 1114
    //   #117	-> 1124
    //   #118	-> 1150
    //   #119	-> 1171
    //   #120	-> 1200
    //   #121	-> 1208
    //   #120	-> 1263
    //   #123	-> 1266
    //   #124	-> 1287
    //   #125	-> 1308
    //   #126	-> 1320
    //   #127	-> 1332
    //   #130	-> 1335
    //   #132	-> 1338
    //   #133	-> 1351
    //   #75	-> 1378
    //   #136	-> 1384
    //   #137	-> 1387
    //   #138	-> 1395
    //   #139	-> 1403
    //   #140	-> 1413
    //   #141	-> 1423
    //   #142	-> 1433
    //   #143	-> 1443
    //   #144	-> 1458
    //   #145	-> 1468
    //   #148	-> 1478
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   87	26	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   175	226	21	index0	I
    //   416	74	21	index1	I
    //   593	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   506	107	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   782	72	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1104	20	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1033	91	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   1139	32	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1223	28	27	_livingEntity23	Lnet/minecraft/world/entity/LivingEntity;
    //   1186	80	26	_livingEntity24	Lnet/minecraft/world/entity/LivingEntity;
    //   932	403	25	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   869	469	22	_center	Lnet/minecraft/world/phys/Vec3;
    //   901	437	23	_entfound	Ljava/util/List;
    //   1351	27	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   493	891	21	index2	I
    //   1458	20	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1387	91	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	1479	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1479	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1472	2	amount	D
    //   10	1469	4	strength	D
    //   13	1466	6	kind	D
    //   16	1463	8	grade	D
    //   19	1460	10	x_pos	D
    //   22	1457	12	pitch	D
    //   25	1454	14	y_pos	D
    //   28	1451	16	z_pos	D
    //   31	1448	18	yaw	D
    //   34	1445	20	player	Z
    // Local variable type table:
    //   start	length	slot	name	signature
    //   901	437	23	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HanakoSpawnCursedSpiritProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */