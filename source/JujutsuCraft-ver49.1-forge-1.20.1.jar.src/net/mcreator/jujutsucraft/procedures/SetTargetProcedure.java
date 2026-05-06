package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SetTargetProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: aconst_null
    //   10: astore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: aload #7
    //   17: instanceof net/minecraft/world/entity/LivingEntity
    //   20: ifeq -> 1177
    //   23: aload #7
    //   25: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   28: ldc 'TARGET_UUID'
    //   30: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   33: invokevirtual isEmpty : ()Z
    //   36: ifeq -> 1177
    //   39: aload #7
    //   41: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   44: ldc 'cnt_target'
    //   46: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   49: ldc2_w 6.0
    //   52: dcmpg
    //   53: ifgt -> 1177
    //   56: iconst_0
    //   57: istore #10
    //   59: iload #10
    //   61: ifne -> 164
    //   64: aload_0
    //   65: aload #7
    //   67: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   70: ldc 'OWNER_UUID'
    //   72: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   75: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   78: astore #8
    //   80: aload #8
    //   82: instanceof net/minecraft/world/entity/LivingEntity
    //   85: ifeq -> 164
    //   88: aload #8
    //   90: instanceof net/minecraft/world/entity/Mob
    //   93: ifeq -> 111
    //   96: aload #8
    //   98: checkcast net/minecraft/world/entity/Mob
    //   101: astore #11
    //   103: aload #11
    //   105: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   108: goto -> 112
    //   111: aconst_null
    //   112: instanceof net/minecraft/world/entity/LivingEntity
    //   115: ifeq -> 164
    //   118: aload #8
    //   120: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   123: ldc 'cnt_target'
    //   125: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   128: ldc2_w 6.0
    //   131: dcmpl
    //   132: ifle -> 164
    //   135: iconst_1
    //   136: istore #10
    //   138: aload #8
    //   140: instanceof net/minecraft/world/entity/Mob
    //   143: ifeq -> 161
    //   146: aload #8
    //   148: checkcast net/minecraft/world/entity/Mob
    //   151: astore #12
    //   153: aload #12
    //   155: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   158: goto -> 162
    //   161: aconst_null
    //   162: astore #9
    //   164: aload #7
    //   166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   169: ldc 'friend_num'
    //   171: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   174: dconst_0
    //   175: dcmpl
    //   176: ifne -> 192
    //   179: aload #7
    //   181: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   184: ldc 'friend_num'
    //   186: invokestatic random : ()D
    //   189: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   192: aload #7
    //   194: instanceof net/minecraft/world/entity/LivingEntity
    //   197: ifeq -> 1139
    //   200: aload #7
    //   202: checkcast net/minecraft/world/entity/LivingEntity
    //   205: astore #11
    //   207: aload #11
    //   209: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   212: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22277_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   215: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   218: ifeq -> 1139
    //   221: aload #7
    //   223: instanceof net/minecraft/world/entity/LivingEntity
    //   226: ifeq -> 264
    //   229: aload #7
    //   231: checkcast net/minecraft/world/entity/LivingEntity
    //   234: astore #12
    //   236: aload #12
    //   238: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   241: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22277_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   244: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   247: ifeq -> 264
    //   250: aload #12
    //   252: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22277_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   255: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   258: invokevirtual m_22135_ : ()D
    //   261: goto -> 265
    //   264: dconst_0
    //   265: dconst_0
    //   266: dcmpl
    //   267: ifle -> 1139
    //   270: aload #9
    //   272: instanceof net/minecraft/world/entity/LivingEntity
    //   275: ifne -> 449
    //   278: new net/minecraft/world/phys/Vec3
    //   281: dup
    //   282: dload_1
    //   283: dload_3
    //   284: dload #5
    //   286: invokespecial <init> : (DDD)V
    //   289: astore #13
    //   291: aload_0
    //   292: ldc net/minecraft/world/entity/Entity
    //   294: new net/minecraft/world/phys/AABB
    //   297: dup
    //   298: aload #13
    //   300: aload #13
    //   302: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   305: ldc2_w 16.0
    //   308: aload #7
    //   310: instanceof net/minecraft/world/entity/LivingEntity
    //   313: ifeq -> 351
    //   316: aload #7
    //   318: checkcast net/minecraft/world/entity/LivingEntity
    //   321: astore #15
    //   323: aload #15
    //   325: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   328: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22277_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   331: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   334: ifeq -> 351
    //   337: aload #15
    //   339: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22277_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   342: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   345: invokevirtual m_22135_ : ()D
    //   348: goto -> 352
    //   351: dconst_0
    //   352: invokestatic min : (DD)D
    //   355: ldc2_w 2.0
    //   358: ddiv
    //   359: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   362: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   367: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   372: astore #14
    //   374: aload #14
    //   376: invokeinterface iterator : ()Ljava/util/Iterator;
    //   381: astore #15
    //   383: aload #15
    //   385: invokeinterface hasNext : ()Z
    //   390: ifeq -> 449
    //   393: aload #15
    //   395: invokeinterface next : ()Ljava/lang/Object;
    //   400: checkcast net/minecraft/world/entity/Entity
    //   403: astore #16
    //   405: aload #7
    //   407: aload #16
    //   409: if_acmpeq -> 446
    //   412: aload #16
    //   414: instanceof net/minecraft/world/entity/LivingEntity
    //   417: ifeq -> 446
    //   420: aload #16
    //   422: invokevirtual m_6084_ : ()Z
    //   425: ifeq -> 446
    //   428: aload_0
    //   429: aload #7
    //   431: aload #16
    //   433: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   436: ifeq -> 446
    //   439: aload #16
    //   441: astore #9
    //   443: goto -> 449
    //   446: goto -> 383
    //   449: aload #9
    //   451: instanceof net/minecraft/world/entity/LivingEntity
    //   454: ifne -> 1139
    //   457: new net/minecraft/world/phys/Vec3
    //   460: dup
    //   461: dload_1
    //   462: dload_3
    //   463: dload #5
    //   465: invokespecial <init> : (DDD)V
    //   468: astore #13
    //   470: aload_0
    //   471: ldc net/minecraft/world/entity/Entity
    //   473: new net/minecraft/world/phys/AABB
    //   476: dup
    //   477: aload #13
    //   479: aload #13
    //   481: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   484: ldc2_w 80.0
    //   487: aload #7
    //   489: instanceof net/minecraft/world/entity/LivingEntity
    //   492: ifeq -> 530
    //   495: aload #7
    //   497: checkcast net/minecraft/world/entity/LivingEntity
    //   500: astore #15
    //   502: aload #15
    //   504: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   507: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22277_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   510: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   513: ifeq -> 530
    //   516: aload #15
    //   518: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22277_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   521: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   524: invokevirtual m_22135_ : ()D
    //   527: goto -> 531
    //   530: dconst_0
    //   531: invokestatic min : (DD)D
    //   534: ldc2_w 2.0
    //   537: ddiv
    //   538: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   541: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   546: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   551: astore #14
    //   553: aload #14
    //   555: invokeinterface iterator : ()Ljava/util/Iterator;
    //   560: astore #15
    //   562: aload #15
    //   564: invokeinterface hasNext : ()Z
    //   569: ifeq -> 1139
    //   572: aload #15
    //   574: invokeinterface next : ()Ljava/lang/Object;
    //   579: checkcast net/minecraft/world/entity/Entity
    //   582: astore #16
    //   584: aload #7
    //   586: aload #16
    //   588: if_acmpeq -> 1136
    //   591: aload #16
    //   593: instanceof net/minecraft/world/entity/LivingEntity
    //   596: ifeq -> 1136
    //   599: aload #16
    //   601: invokevirtual m_6084_ : ()Z
    //   604: ifeq -> 1136
    //   607: aload_0
    //   608: aload #7
    //   610: aload #16
    //   612: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   615: ifeq -> 1136
    //   618: aload #16
    //   620: instanceof net/minecraft/world/entity/Mob
    //   623: ifeq -> 641
    //   626: aload #16
    //   628: checkcast net/minecraft/world/entity/Mob
    //   631: astore #17
    //   633: aload #17
    //   635: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   638: goto -> 642
    //   641: aconst_null
    //   642: instanceof net/minecraft/world/entity/LivingEntity
    //   645: ifeq -> 1108
    //   648: aload #16
    //   650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   653: ldc 'cnt_target'
    //   655: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   658: ldc2_w 6.0
    //   661: dcmpl
    //   662: ifle -> 1108
    //   665: aload #7
    //   667: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   670: ldc 'friend_num'
    //   672: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   675: dconst_0
    //   676: dcmpl
    //   677: ifeq -> 733
    //   680: aload #16
    //   682: instanceof net/minecraft/world/entity/Mob
    //   685: ifeq -> 703
    //   688: aload #16
    //   690: checkcast net/minecraft/world/entity/Mob
    //   693: astore #18
    //   695: aload #18
    //   697: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   700: goto -> 704
    //   703: aconst_null
    //   704: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   707: ldc 'friend_num'
    //   709: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   712: aload #7
    //   714: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   717: ldc 'friend_num'
    //   719: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   722: dcmpl
    //   723: ifne -> 733
    //   726: aload #16
    //   728: astore #9
    //   730: goto -> 1139
    //   733: aload #7
    //   735: instanceof net/minecraft/world/entity/LivingEntity
    //   738: ifeq -> 841
    //   741: aload #7
    //   743: checkcast net/minecraft/world/entity/LivingEntity
    //   746: astore #18
    //   748: aload #18
    //   750: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   753: invokevirtual m_6188_ : ()Lnet/minecraft/world/scores/Scoreboard;
    //   756: aload #18
    //   758: instanceof net/minecraft/world/entity/player/Player
    //   761: ifeq -> 782
    //   764: aload #18
    //   766: checkcast net/minecraft/world/entity/player/Player
    //   769: astore #19
    //   771: aload #19
    //   773: invokevirtual m_36316_ : ()Lcom/mojang/authlib/GameProfile;
    //   776: invokevirtual getName : ()Ljava/lang/String;
    //   779: goto -> 787
    //   782: aload #18
    //   784: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   787: invokevirtual m_83500_ : (Ljava/lang/String;)Lnet/minecraft/world/scores/PlayerTeam;
    //   790: ifnull -> 841
    //   793: aload #18
    //   795: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   798: invokevirtual m_6188_ : ()Lnet/minecraft/world/scores/Scoreboard;
    //   801: aload #18
    //   803: instanceof net/minecraft/world/entity/player/Player
    //   806: ifeq -> 827
    //   809: aload #18
    //   811: checkcast net/minecraft/world/entity/player/Player
    //   814: astore #20
    //   816: aload #20
    //   818: invokevirtual m_36316_ : ()Lcom/mojang/authlib/GameProfile;
    //   821: invokevirtual getName : ()Ljava/lang/String;
    //   824: goto -> 832
    //   827: aload #18
    //   829: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   832: invokevirtual m_83500_ : (Ljava/lang/String;)Lnet/minecraft/world/scores/PlayerTeam;
    //   835: invokevirtual m_5758_ : ()Ljava/lang/String;
    //   838: goto -> 843
    //   841: ldc ''
    //   843: invokevirtual isEmpty : ()Z
    //   846: ifne -> 1108
    //   849: aload #16
    //   851: instanceof net/minecraft/world/entity/Mob
    //   854: ifeq -> 872
    //   857: aload #16
    //   859: checkcast net/minecraft/world/entity/Mob
    //   862: astore #21
    //   864: aload #21
    //   866: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   869: goto -> 873
    //   872: aconst_null
    //   873: astore #28
    //   875: aload #28
    //   877: instanceof net/minecraft/world/entity/LivingEntity
    //   880: ifeq -> 983
    //   883: aload #28
    //   885: checkcast net/minecraft/world/entity/LivingEntity
    //   888: astore #22
    //   890: aload #22
    //   892: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   895: invokevirtual m_6188_ : ()Lnet/minecraft/world/scores/Scoreboard;
    //   898: aload #22
    //   900: instanceof net/minecraft/world/entity/player/Player
    //   903: ifeq -> 924
    //   906: aload #22
    //   908: checkcast net/minecraft/world/entity/player/Player
    //   911: astore #23
    //   913: aload #23
    //   915: invokevirtual m_36316_ : ()Lcom/mojang/authlib/GameProfile;
    //   918: invokevirtual getName : ()Ljava/lang/String;
    //   921: goto -> 929
    //   924: aload #22
    //   926: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   929: invokevirtual m_83500_ : (Ljava/lang/String;)Lnet/minecraft/world/scores/PlayerTeam;
    //   932: ifnull -> 983
    //   935: aload #22
    //   937: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   940: invokevirtual m_6188_ : ()Lnet/minecraft/world/scores/Scoreboard;
    //   943: aload #22
    //   945: instanceof net/minecraft/world/entity/player/Player
    //   948: ifeq -> 969
    //   951: aload #22
    //   953: checkcast net/minecraft/world/entity/player/Player
    //   956: astore #24
    //   958: aload #24
    //   960: invokevirtual m_36316_ : ()Lcom/mojang/authlib/GameProfile;
    //   963: invokevirtual getName : ()Ljava/lang/String;
    //   966: goto -> 974
    //   969: aload #22
    //   971: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   974: invokevirtual m_83500_ : (Ljava/lang/String;)Lnet/minecraft/world/scores/PlayerTeam;
    //   977: invokevirtual m_5758_ : ()Ljava/lang/String;
    //   980: goto -> 985
    //   983: ldc ''
    //   985: aload #7
    //   987: instanceof net/minecraft/world/entity/LivingEntity
    //   990: ifeq -> 1093
    //   993: aload #7
    //   995: checkcast net/minecraft/world/entity/LivingEntity
    //   998: astore #25
    //   1000: aload #25
    //   1002: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1005: invokevirtual m_6188_ : ()Lnet/minecraft/world/scores/Scoreboard;
    //   1008: aload #25
    //   1010: instanceof net/minecraft/world/entity/player/Player
    //   1013: ifeq -> 1034
    //   1016: aload #25
    //   1018: checkcast net/minecraft/world/entity/player/Player
    //   1021: astore #26
    //   1023: aload #26
    //   1025: invokevirtual m_36316_ : ()Lcom/mojang/authlib/GameProfile;
    //   1028: invokevirtual getName : ()Ljava/lang/String;
    //   1031: goto -> 1039
    //   1034: aload #25
    //   1036: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1039: invokevirtual m_83500_ : (Ljava/lang/String;)Lnet/minecraft/world/scores/PlayerTeam;
    //   1042: ifnull -> 1093
    //   1045: aload #25
    //   1047: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1050: invokevirtual m_6188_ : ()Lnet/minecraft/world/scores/Scoreboard;
    //   1053: aload #25
    //   1055: instanceof net/minecraft/world/entity/player/Player
    //   1058: ifeq -> 1079
    //   1061: aload #25
    //   1063: checkcast net/minecraft/world/entity/player/Player
    //   1066: astore #27
    //   1068: aload #27
    //   1070: invokevirtual m_36316_ : ()Lcom/mojang/authlib/GameProfile;
    //   1073: invokevirtual getName : ()Ljava/lang/String;
    //   1076: goto -> 1084
    //   1079: aload #25
    //   1081: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1084: invokevirtual m_83500_ : (Ljava/lang/String;)Lnet/minecraft/world/scores/PlayerTeam;
    //   1087: invokevirtual m_5758_ : ()Ljava/lang/String;
    //   1090: goto -> 1095
    //   1093: ldc ''
    //   1095: invokevirtual equals : (Ljava/lang/Object;)Z
    //   1098: ifeq -> 1108
    //   1101: aload #16
    //   1103: astore #9
    //   1105: goto -> 1139
    //   1108: aload #16
    //   1110: instanceof net/minecraft/world/entity/player/Player
    //   1113: ifeq -> 1136
    //   1116: aload #8
    //   1118: instanceof net/minecraft/world/entity/player/Player
    //   1121: ifeq -> 1129
    //   1124: iload #10
    //   1126: ifeq -> 1136
    //   1129: aload #16
    //   1131: astore #9
    //   1133: goto -> 1139
    //   1136: goto -> 562
    //   1139: aload #9
    //   1141: instanceof net/minecraft/world/entity/LivingEntity
    //   1144: ifeq -> 1165
    //   1147: aload #7
    //   1149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1152: ldc 'TARGET_UUID'
    //   1154: aload #9
    //   1156: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1159: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1162: goto -> 1177
    //   1165: aload #7
    //   1167: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1170: ldc 'TARGET_UUID'
    //   1172: ldc ''
    //   1174: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1177: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 5
    //   #18	-> 6
    //   #19	-> 9
    //   #20	-> 12
    //   #21	-> 15
    //   #22	-> 23
    //   #23	-> 56
    //   #24	-> 59
    //   #25	-> 64
    //   #26	-> 80
    //   #27	-> 135
    //   #28	-> 138
    //   #31	-> 164
    //   #32	-> 179
    //   #34	-> 192
    //   #35	-> 221
    //   #36	-> 270
    //   #38	-> 278
    //   #39	-> 291
    //   #41	-> 305
    //   #40	-> 352
    //   #39	-> 367
    //   #43	-> 374
    //   #44	-> 405
    //   #45	-> 412
    //   #46	-> 428
    //   #47	-> 439
    //   #48	-> 443
    //   #52	-> 446
    //   #55	-> 449
    //   #57	-> 457
    //   #58	-> 470
    //   #60	-> 484
    //   #59	-> 531
    //   #58	-> 546
    //   #62	-> 553
    //   #63	-> 584
    //   #64	-> 591
    //   #65	-> 607
    //   #66	-> 618
    //   #67	-> 665
    //   #68	-> 680
    //   #69	-> 726
    //   #70	-> 730
    //   #73	-> 733
    //   #74	-> 793
    //   #75	-> 841
    //   #76	-> 849
    //   #77	-> 892
    //   #78	-> 935
    //   #79	-> 983
    //   #81	-> 985
    //   #80	-> 993
    //   #81	-> 1002
    //   #82	-> 1045
    //   #83	-> 1093
    //   #80	-> 1095
    //   #84	-> 1101
    //   #85	-> 1105
    //   #89	-> 1108
    //   #90	-> 1116
    //   #91	-> 1129
    //   #92	-> 1133
    //   #98	-> 1136
    //   #103	-> 1139
    //   #104	-> 1147
    //   #106	-> 1165
    //   #110	-> 1177
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   103	8	11	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   153	8	12	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   236	28	12	_livingEntity13	Lnet/minecraft/world/entity/LivingEntity;
    //   323	28	15	_livingEntity15	Lnet/minecraft/world/entity/LivingEntity;
    //   405	41	16	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   291	158	13	_center	Lnet/minecraft/world/phys/Vec3;
    //   374	75	14	_entfound	Ljava/util/List;
    //   502	28	15	_livingEntity21	Lnet/minecraft/world/entity/LivingEntity;
    //   633	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   695	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   771	11	19	_pl	Lnet/minecraft/world/entity/player/Player;
    //   816	11	20	_pl	Lnet/minecraft/world/entity/player/Player;
    //   748	93	18	_teamEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   864	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   913	11	23	_pl	Lnet/minecraft/world/entity/player/Player;
    //   958	11	24	_pl	Lnet/minecraft/world/entity/player/Player;
    //   890	93	22	_teamEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1023	11	26	_pl	Lnet/minecraft/world/entity/player/Player;
    //   1068	11	27	_pl	Lnet/minecraft/world/entity/player/Player;
    //   1000	93	25	_teamEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   584	552	16	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   470	669	13	_center	Lnet/minecraft/world/phys/Vec3;
    //   553	586	14	_entfound	Ljava/util/List;
    //   207	932	11	_livingEntity12	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1178	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1178	1	x	D
    //   0	1178	3	y	D
    //   0	1178	5	z	D
    //   0	1178	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1169	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	1166	9	entity_target	Lnet/minecraft/world/entity/Entity;
    //   15	1163	10	logic_a	Z
    // Local variable type table:
    //   start	length	slot	name	signature
    //   374	75	14	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   553	586	14	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SetTargetProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */