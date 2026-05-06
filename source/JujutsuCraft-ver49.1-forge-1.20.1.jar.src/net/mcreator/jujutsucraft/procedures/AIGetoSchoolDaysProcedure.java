package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIGetoSchoolDaysProcedure {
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
    //   39: aload #7
    //   41: invokevirtual m_6084_ : ()Z
    //   44: ifeq -> 2680
    //   47: aload_0
    //   48: dload_1
    //   49: dload_3
    //   50: dload #5
    //   52: aload #7
    //   54: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   57: aload #7
    //   59: instanceof net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   62: ifeq -> 100
    //   65: aload #7
    //   67: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   70: ldc 'flag_start'
    //   72: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   75: ifne -> 100
    //   78: aload #7
    //   80: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   83: ldc 'flag_start'
    //   85: iconst_1
    //   86: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   89: aload #7
    //   91: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   94: ldc 'HasWeapon1'
    //   96: iconst_1
    //   97: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   100: aload #7
    //   102: instanceof net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   105: ifne -> 116
    //   108: aload #7
    //   110: instanceof net/mcreator/jujutsucraft/entity/KenjakuEntity
    //   113: ifeq -> 129
    //   116: ldc2_w 20.0
    //   119: dstore #22
    //   121: ldc2_w 3.0
    //   124: dstore #24
    //   126: goto -> 139
    //   129: ldc2_w 13.0
    //   132: dstore #22
    //   134: ldc2_w 3.0
    //   137: dstore #24
    //   139: aload #7
    //   141: instanceof net/minecraft/world/entity/LivingEntity
    //   144: ifeq -> 165
    //   147: aload #7
    //   149: checkcast net/minecraft/world/entity/LivingEntity
    //   152: astore #26
    //   154: aload #26
    //   156: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   159: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   162: ifne -> 214
    //   165: aload #7
    //   167: instanceof net/minecraft/world/entity/LivingEntity
    //   170: ifeq -> 214
    //   173: aload #7
    //   175: checkcast net/minecraft/world/entity/LivingEntity
    //   178: astore #27
    //   180: aload #27
    //   182: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   185: invokevirtual m_5776_ : ()Z
    //   188: ifne -> 214
    //   191: aload #27
    //   193: new net/minecraft/world/effect/MobEffectInstance
    //   196: dup
    //   197: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   200: ldc 2147483647
    //   202: dload #22
    //   204: d2i
    //   205: iconst_0
    //   206: iconst_0
    //   207: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   210: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   213: pop
    //   214: aload #7
    //   216: instanceof net/minecraft/world/entity/LivingEntity
    //   219: ifeq -> 240
    //   222: aload #7
    //   224: checkcast net/minecraft/world/entity/LivingEntity
    //   227: astore #26
    //   229: aload #26
    //   231: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   234: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   237: ifne -> 289
    //   240: aload #7
    //   242: instanceof net/minecraft/world/entity/LivingEntity
    //   245: ifeq -> 289
    //   248: aload #7
    //   250: checkcast net/minecraft/world/entity/LivingEntity
    //   253: astore #27
    //   255: aload #27
    //   257: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   260: invokevirtual m_5776_ : ()Z
    //   263: ifne -> 289
    //   266: aload #27
    //   268: new net/minecraft/world/effect/MobEffectInstance
    //   271: dup
    //   272: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   275: ldc 2147483647
    //   277: dload #24
    //   279: d2i
    //   280: iconst_0
    //   281: iconst_0
    //   282: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   285: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   288: pop
    //   289: aload #7
    //   291: instanceof net/minecraft/world/entity/Mob
    //   294: ifeq -> 312
    //   297: aload #7
    //   299: checkcast net/minecraft/world/entity/Mob
    //   302: astore #26
    //   304: aload #26
    //   306: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   309: goto -> 313
    //   312: aconst_null
    //   313: astore #8
    //   315: aload #8
    //   317: instanceof net/minecraft/world/entity/LivingEntity
    //   320: ifeq -> 1896
    //   323: aload #7
    //   325: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   328: ldc 'cnt_target'
    //   330: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   333: ldc2_w 6.0
    //   336: dcmpl
    //   337: ifle -> 1896
    //   340: aload #7
    //   342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   345: ldc 'cnt_x'
    //   347: aload #7
    //   349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   352: ldc 'cnt_x'
    //   354: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   357: dconst_1
    //   358: dadd
    //   359: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   362: aload #7
    //   364: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   367: ldc 'cnt_x2'
    //   369: dconst_0
    //   370: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   373: aload #7
    //   375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   378: ldc 'skill'
    //   380: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   383: dconst_0
    //   384: dcmpl
    //   385: ifne -> 2569
    //   388: aload #8
    //   390: instanceof net/minecraft/world/entity/LivingEntity
    //   393: ifeq -> 428
    //   396: aload #8
    //   398: checkcast net/minecraft/world/entity/LivingEntity
    //   401: astore #27
    //   403: aload #27
    //   405: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   408: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   411: ifeq -> 428
    //   414: aload #27
    //   416: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   419: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   422: invokevirtual m_19564_ : ()I
    //   425: goto -> 429
    //   428: iconst_0
    //   429: i2d
    //   430: aload #7
    //   432: instanceof net/minecraft/world/entity/LivingEntity
    //   435: ifeq -> 470
    //   438: aload #7
    //   440: checkcast net/minecraft/world/entity/LivingEntity
    //   443: astore #26
    //   445: aload #26
    //   447: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   450: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   453: ifeq -> 470
    //   456: aload #26
    //   458: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   461: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   464: invokevirtual m_19564_ : ()I
    //   467: goto -> 471
    //   470: iconst_0
    //   471: i2d
    //   472: ldc2_w 0.5
    //   475: dmul
    //   476: dcmpl
    //   477: ifge -> 497
    //   480: aload #7
    //   482: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   485: ldc 'cnt_target'
    //   487: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   490: ldc2_w 600.0
    //   493: dcmpl
    //   494: ifle -> 501
    //   497: iconst_1
    //   498: goto -> 502
    //   501: iconst_0
    //   502: istore #10
    //   504: aload #7
    //   506: instanceof net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   509: ifne -> 520
    //   512: aload #7
    //   514: instanceof net/mcreator/jujutsucraft/entity/KenjakuEntity
    //   517: ifeq -> 675
    //   520: aload #7
    //   522: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   525: ifeq -> 675
    //   528: aload #7
    //   530: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   533: ldc 'use_uzumaki'
    //   535: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   538: ifne -> 630
    //   541: aload #7
    //   543: instanceof net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   546: ifeq -> 609
    //   549: aload #7
    //   551: instanceof net/minecraft/world/entity/LivingEntity
    //   554: ifeq -> 572
    //   557: aload #7
    //   559: checkcast net/minecraft/world/entity/LivingEntity
    //   562: astore #27
    //   564: aload #27
    //   566: invokevirtual m_21223_ : ()F
    //   569: goto -> 574
    //   572: ldc -1.0
    //   574: f2d
    //   575: aload #7
    //   577: instanceof net/minecraft/world/entity/LivingEntity
    //   580: ifeq -> 598
    //   583: aload #7
    //   585: checkcast net/minecraft/world/entity/LivingEntity
    //   588: astore #26
    //   590: aload #26
    //   592: invokevirtual m_21233_ : ()F
    //   595: goto -> 600
    //   598: ldc -1.0
    //   600: f2d
    //   601: ldc2_w 0.2
    //   604: dmul
    //   605: dcmpg
    //   606: ifle -> 626
    //   609: aload #8
    //   611: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   614: ldc 'skill'
    //   616: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   619: ldc2_w 515.0
    //   622: dcmpl
    //   623: ifne -> 630
    //   626: iconst_1
    //   627: goto -> 631
    //   630: iconst_0
    //   631: istore #11
    //   633: iload #11
    //   635: ifeq -> 675
    //   638: aload #7
    //   640: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   643: ldc 'cnt_x'
    //   645: aload #7
    //   647: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   650: ldc 'cnt_x'
    //   652: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   655: ldc2_w 20.0
    //   658: invokestatic max : (DD)D
    //   661: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   664: aload #7
    //   666: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   669: ldc 'uzumaki'
    //   671: iconst_1
    //   672: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   675: aload #7
    //   677: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   680: ldc 'cnt_x'
    //   682: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   685: ldc2_w 10.0
    //   688: dcmpl
    //   689: ifle -> 2569
    //   692: aload #7
    //   694: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   697: ldc 'cnt_x'
    //   699: dconst_0
    //   700: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   703: aload #7
    //   705: instanceof net/mcreator/jujutsucraft/entity/KenjakuEntity
    //   708: ifeq -> 723
    //   711: aload_0
    //   712: dload_1
    //   713: dload_3
    //   714: dload #5
    //   716: aload #7
    //   718: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   721: istore #9
    //   723: aload #7
    //   725: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   728: dconst_0
    //   729: dstore #16
    //   731: dconst_0
    //   732: dstore #12
    //   734: aload #7
    //   736: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   739: ldc 'friend_num'
    //   741: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   744: dconst_0
    //   745: dcmpl
    //   746: ifeq -> 1137
    //   749: aload #7
    //   751: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   754: ldc 'num_grade3'
    //   756: dconst_0
    //   757: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   760: aload #7
    //   762: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   765: ldc 'num_grade2'
    //   767: dconst_0
    //   768: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   771: aload #7
    //   773: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   776: ldc 'num_grade1'
    //   778: dconst_0
    //   779: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   782: aload #7
    //   784: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   787: ldc 'num_grade0'
    //   789: dconst_0
    //   790: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   793: new net/minecraft/world/phys/Vec3
    //   796: dup
    //   797: dload_1
    //   798: dload_3
    //   799: dload #5
    //   801: invokespecial <init> : (DDD)V
    //   804: astore #26
    //   806: aload_0
    //   807: ldc net/minecraft/world/entity/Entity
    //   809: new net/minecraft/world/phys/AABB
    //   812: dup
    //   813: aload #26
    //   815: aload #26
    //   817: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   820: ldc2_w 64.0
    //   823: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   826: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   831: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   836: astore #27
    //   838: aload #27
    //   840: invokeinterface iterator : ()Ljava/util/Iterator;
    //   845: astore #28
    //   847: aload #28
    //   849: invokeinterface hasNext : ()Z
    //   854: ifeq -> 1137
    //   857: aload #28
    //   859: invokeinterface next : ()Ljava/lang/Object;
    //   864: checkcast net/minecraft/world/entity/Entity
    //   867: astore #29
    //   869: aload #7
    //   871: aload #29
    //   873: if_acmpeq -> 1134
    //   876: aload #29
    //   878: instanceof net/mcreator/jujutsucraft/entity/RikaEntity
    //   881: ifne -> 847
    //   884: aload #29
    //   886: instanceof net/mcreator/jujutsucraft/entity/Rika2Entity
    //   889: ifeq -> 895
    //   892: goto -> 847
    //   895: aload #29
    //   897: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   900: ldc 'CursedSpirit'
    //   902: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   905: ifeq -> 1134
    //   908: aload #7
    //   910: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   913: ldc 'friend_num'
    //   915: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   918: aload #29
    //   920: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   923: ldc 'friend_num_worker'
    //   925: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   928: dcmpl
    //   929: ifne -> 1134
    //   932: aload #29
    //   934: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   937: ldc 'OWNER_UUID'
    //   939: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   942: aload #7
    //   944: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   947: invokevirtual equals : (Ljava/lang/Object;)Z
    //   950: ifeq -> 1134
    //   953: aload #29
    //   955: instanceof net/minecraft/world/entity/LivingEntity
    //   958: ifeq -> 994
    //   961: aload #29
    //   963: checkcast net/minecraft/world/entity/LivingEntity
    //   966: astore #30
    //   968: aload #30
    //   970: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   973: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   976: ifeq -> 994
    //   979: aload #30
    //   981: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   984: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   987: invokevirtual m_19564_ : ()I
    //   990: i2d
    //   991: goto -> 995
    //   994: dconst_0
    //   995: dstore #22
    //   997: dload #12
    //   999: dconst_1
    //   1000: dadd
    //   1001: dstore #12
    //   1003: dload #16
    //   1005: dload #22
    //   1007: dadd
    //   1008: dstore #16
    //   1010: dload #22
    //   1012: ldc2_w 10.0
    //   1015: dcmpl
    //   1016: iflt -> 1044
    //   1019: aload #7
    //   1021: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1024: ldc 'num_grade0'
    //   1026: aload #7
    //   1028: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1031: ldc 'num_grade0'
    //   1033: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1036: dconst_1
    //   1037: dadd
    //   1038: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1041: goto -> 1134
    //   1044: dload #22
    //   1046: ldc2_w 6.0
    //   1049: dcmpl
    //   1050: iflt -> 1078
    //   1053: aload #7
    //   1055: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1058: ldc 'num_grade1'
    //   1060: aload #7
    //   1062: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1065: ldc 'num_grade1'
    //   1067: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1070: dconst_1
    //   1071: dadd
    //   1072: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1075: goto -> 1134
    //   1078: dload #22
    //   1080: ldc2_w 3.0
    //   1083: dcmpl
    //   1084: iflt -> 1112
    //   1087: aload #7
    //   1089: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1092: ldc 'num_grade2'
    //   1094: aload #7
    //   1096: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1099: ldc 'num_grade2'
    //   1101: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1104: dconst_1
    //   1105: dadd
    //   1106: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1109: goto -> 1134
    //   1112: aload #7
    //   1114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1117: ldc 'num_grade3'
    //   1119: aload #7
    //   1121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1124: ldc 'num_grade3'
    //   1126: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1129: dconst_1
    //   1130: dadd
    //   1131: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1134: goto -> 847
    //   1137: aload #7
    //   1139: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1142: dstore #14
    //   1144: aload #7
    //   1146: instanceof net/mcreator/jujutsucraft/entity/KenjakuEntity
    //   1149: ifeq -> 1193
    //   1152: iload #9
    //   1154: ifne -> 1180
    //   1157: aload_0
    //   1158: dload_1
    //   1159: dload_3
    //   1160: dload #5
    //   1162: aload #7
    //   1164: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   1167: ifne -> 1193
    //   1170: invokestatic random : ()D
    //   1173: ldc2_w 0.1
    //   1176: dcmpg
    //   1177: ifge -> 1193
    //   1180: ldc2_w 20.0
    //   1183: dstore #18
    //   1185: ldc2_w 20.0
    //   1188: dstore #20
    //   1190: goto -> 1557
    //   1193: aload #7
    //   1195: instanceof net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   1198: ifeq -> 1263
    //   1201: aload #7
    //   1203: checkcast net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   1206: astore #26
    //   1208: aload #26
    //   1210: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1213: getstatic net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity.DATA_rika : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1216: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1219: checkcast java/lang/Boolean
    //   1222: invokevirtual booleanValue : ()Z
    //   1225: ifeq -> 1263
    //   1228: aload #7
    //   1230: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1233: ifeq -> 1263
    //   1236: aload_0
    //   1237: aload #7
    //   1239: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   1242: ifne -> 1263
    //   1245: iload #10
    //   1247: ifeq -> 1263
    //   1250: ldc2_w -1290.0
    //   1253: dstore #18
    //   1255: ldc2_w 75.0
    //   1258: dstore #20
    //   1260: goto -> 1557
    //   1263: aload #7
    //   1265: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1268: ldc 'use_uzumaki'
    //   1270: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1273: ifne -> 1499
    //   1276: iload #11
    //   1278: ifne -> 1308
    //   1281: aload #7
    //   1283: instanceof net/mcreator/jujutsucraft/entity/KenjakuEntity
    //   1286: ifeq -> 1453
    //   1289: invokestatic random : ()D
    //   1292: ldc2_w 0.1
    //   1295: dcmpg
    //   1296: ifge -> 1453
    //   1299: dload #14
    //   1301: ldc2_w 10.0
    //   1304: dcmpg
    //   1305: ifge -> 1453
    //   1308: aload #7
    //   1310: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1313: ifne -> 1321
    //   1316: iload #11
    //   1318: ifeq -> 1453
    //   1321: ldc2_w 15.0
    //   1324: dstore #18
    //   1326: ldc2_w 150.0
    //   1329: dstore #20
    //   1331: aload #7
    //   1333: instanceof net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   1336: ifeq -> 1499
    //   1339: aload #7
    //   1341: instanceof net/minecraft/world/entity/LivingEntity
    //   1344: ifeq -> 1362
    //   1347: aload #7
    //   1349: checkcast net/minecraft/world/entity/LivingEntity
    //   1352: astore #27
    //   1354: aload #27
    //   1356: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1359: goto -> 1365
    //   1362: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1365: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1368: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.PLAYFUL_CLOUD : Lnet/minecraftforge/registries/RegistryObject;
    //   1371: invokevirtual get : ()Ljava/lang/Object;
    //   1374: if_acmpne -> 1499
    //   1377: aload #7
    //   1379: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1382: ldc 'HasWeapon1'
    //   1384: iconst_1
    //   1385: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1388: aload #7
    //   1390: instanceof net/minecraft/world/entity/LivingEntity
    //   1393: ifeq -> 1450
    //   1396: aload #7
    //   1398: checkcast net/minecraft/world/entity/LivingEntity
    //   1401: astore #28
    //   1403: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1406: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1409: astore #29
    //   1411: aload #29
    //   1413: iconst_1
    //   1414: invokevirtual m_41764_ : (I)V
    //   1417: aload #28
    //   1419: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1422: aload #29
    //   1424: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1427: aload #28
    //   1429: instanceof net/minecraft/world/entity/player/Player
    //   1432: ifeq -> 1450
    //   1435: aload #28
    //   1437: checkcast net/minecraft/world/entity/player/Player
    //   1440: astore #30
    //   1442: aload #30
    //   1444: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1447: invokevirtual m_6596_ : ()V
    //   1450: goto -> 1499
    //   1453: dload #14
    //   1455: ldc2_w 6.0
    //   1458: dcmpl
    //   1459: ifle -> 1499
    //   1462: dload #12
    //   1464: ldc2_w 8.0
    //   1467: dcmpg
    //   1468: ifge -> 1499
    //   1471: aload #7
    //   1473: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1476: ifeq -> 1499
    //   1479: invokestatic random : ()D
    //   1482: ldc2_w 0.5
    //   1485: dcmpg
    //   1486: ifge -> 1499
    //   1489: ldc2_w 11.0
    //   1492: dstore #18
    //   1494: ldc2_w 5.0
    //   1497: dstore #20
    //   1499: aload #7
    //   1501: instanceof net/mcreator/jujutsucraft/entity/KenjakuEntity
    //   1504: ifeq -> 1557
    //   1507: aload #7
    //   1509: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   1512: ifeq -> 1557
    //   1515: iload #11
    //   1517: ifne -> 1557
    //   1520: aload_0
    //   1521: aload #7
    //   1523: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   1526: dstore #14
    //   1528: dload #14
    //   1530: ldc2_w 10.0
    //   1533: dcmpg
    //   1534: ifge -> 1557
    //   1537: invokestatic random : ()D
    //   1540: ldc2_w 0.1
    //   1543: dcmpg
    //   1544: ifge -> 1557
    //   1547: ldc2_w 2310.0
    //   1550: dstore #18
    //   1552: ldc2_w 150.0
    //   1555: dstore #20
    //   1557: dload #18
    //   1559: dconst_0
    //   1560: dcmpl
    //   1561: ifeq -> 1742
    //   1564: aload #7
    //   1566: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1569: ldc 'skill'
    //   1571: ldc2_w 1800.0
    //   1574: dload #18
    //   1576: dadd
    //   1577: invokestatic round : (D)J
    //   1580: l2d
    //   1581: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1584: aload #7
    //   1586: instanceof net/minecraft/world/entity/LivingEntity
    //   1589: ifeq -> 1632
    //   1592: aload #7
    //   1594: checkcast net/minecraft/world/entity/LivingEntity
    //   1597: astore #26
    //   1599: aload #26
    //   1601: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1604: invokevirtual m_5776_ : ()Z
    //   1607: ifne -> 1632
    //   1610: aload #26
    //   1612: new net/minecraft/world/effect/MobEffectInstance
    //   1615: dup
    //   1616: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1619: bipush #20
    //   1621: bipush #9
    //   1623: iconst_0
    //   1624: iconst_0
    //   1625: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1628: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1631: pop
    //   1632: aload #7
    //   1634: instanceof net/minecraft/world/entity/LivingEntity
    //   1637: ifeq -> 1685
    //   1640: aload #7
    //   1642: checkcast net/minecraft/world/entity/LivingEntity
    //   1645: astore #26
    //   1647: aload #26
    //   1649: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1652: invokevirtual m_5776_ : ()Z
    //   1655: ifne -> 1685
    //   1658: aload #26
    //   1660: new net/minecraft/world/effect/MobEffectInstance
    //   1663: dup
    //   1664: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1667: invokevirtual get : ()Ljava/lang/Object;
    //   1670: checkcast net/minecraft/world/effect/MobEffect
    //   1673: ldc 2147483647
    //   1675: iconst_0
    //   1676: iconst_0
    //   1677: iconst_0
    //   1678: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1681: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1684: pop
    //   1685: aload #7
    //   1687: instanceof net/minecraft/world/entity/LivingEntity
    //   1690: ifeq -> 1739
    //   1693: aload #7
    //   1695: checkcast net/minecraft/world/entity/LivingEntity
    //   1698: astore #26
    //   1700: aload #26
    //   1702: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1705: invokevirtual m_5776_ : ()Z
    //   1708: ifne -> 1739
    //   1711: aload #26
    //   1713: new net/minecraft/world/effect/MobEffectInstance
    //   1716: dup
    //   1717: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1720: invokevirtual get : ()Ljava/lang/Object;
    //   1723: checkcast net/minecraft/world/effect/MobEffect
    //   1726: dload #20
    //   1728: d2i
    //   1729: iconst_0
    //   1730: iconst_0
    //   1731: iconst_0
    //   1732: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1735: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1738: pop
    //   1739: goto -> 2569
    //   1742: aload_0
    //   1743: aload #7
    //   1745: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1748: aload #7
    //   1750: instanceof net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   1753: ifeq -> 2569
    //   1756: aload #7
    //   1758: instanceof net/minecraft/world/entity/LivingEntity
    //   1761: ifeq -> 1779
    //   1764: aload #7
    //   1766: checkcast net/minecraft/world/entity/LivingEntity
    //   1769: astore #26
    //   1771: aload #26
    //   1773: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1776: goto -> 1782
    //   1779: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1782: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1785: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1788: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1791: if_acmpne -> 2569
    //   1794: aload #7
    //   1796: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1799: ldc 'HasWeapon1'
    //   1801: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1804: ifeq -> 2569
    //   1807: aload #7
    //   1809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1812: ldc 'HasWeapon1'
    //   1814: iconst_0
    //   1815: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1818: aload #7
    //   1820: instanceof net/minecraft/world/entity/LivingEntity
    //   1823: ifeq -> 1893
    //   1826: aload #7
    //   1828: checkcast net/minecraft/world/entity/LivingEntity
    //   1831: astore #27
    //   1833: new net/minecraft/world/item/ItemStack
    //   1836: dup
    //   1837: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.PLAYFUL_CLOUD : Lnet/minecraftforge/registries/RegistryObject;
    //   1840: invokevirtual get : ()Ljava/lang/Object;
    //   1843: checkcast net/minecraft/world/level/ItemLike
    //   1846: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1849: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1852: astore #28
    //   1854: aload #28
    //   1856: iconst_1
    //   1857: invokevirtual m_41764_ : (I)V
    //   1860: aload #27
    //   1862: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1865: aload #28
    //   1867: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1870: aload #27
    //   1872: instanceof net/minecraft/world/entity/player/Player
    //   1875: ifeq -> 1893
    //   1878: aload #27
    //   1880: checkcast net/minecraft/world/entity/player/Player
    //   1883: astore #29
    //   1885: aload #29
    //   1887: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1890: invokevirtual m_6596_ : ()V
    //   1893: goto -> 2569
    //   1896: aload #7
    //   1898: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1901: ldc 'cnt_x'
    //   1903: dconst_0
    //   1904: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1907: aload #7
    //   1909: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1912: ldc 'cnt_x2'
    //   1914: aload #7
    //   1916: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1919: ldc 'cnt_x2'
    //   1921: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1924: dconst_1
    //   1925: dadd
    //   1926: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1929: aload #7
    //   1931: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1934: ldc 'cnt_x2'
    //   1936: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1939: ldc2_w 200.0
    //   1942: drem
    //   1943: ldc2_w 190.0
    //   1946: dcmpl
    //   1947: ifne -> 2018
    //   1950: aload #7
    //   1952: instanceof net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   1955: ifeq -> 2018
    //   1958: aload #7
    //   1960: checkcast net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   1963: astore #26
    //   1965: aload #26
    //   1967: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1970: getstatic net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity.DATA_rika : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1973: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1976: checkcast java/lang/Boolean
    //   1979: invokevirtual booleanValue : ()Z
    //   1982: ifeq -> 2018
    //   1985: aload_0
    //   1986: aload #7
    //   1988: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   1991: ifeq -> 2018
    //   1994: aload #7
    //   1996: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1999: ldc_w 'cnt1'
    //   2002: ldc2_w 20.0
    //   2005: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2008: aload_0
    //   2009: dload_1
    //   2010: dload_3
    //   2011: dload #5
    //   2013: aload #7
    //   2015: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2018: aload #7
    //   2020: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2023: ldc 'cnt_x2'
    //   2025: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2028: ldc2_w 100.0
    //   2031: drem
    //   2032: ldc2_w 80.0
    //   2035: dcmpl
    //   2036: ifne -> 2569
    //   2039: aload #7
    //   2041: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2044: ldc 'friend_num'
    //   2046: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2049: dconst_0
    //   2050: dcmpl
    //   2051: ifeq -> 2569
    //   2054: new net/minecraft/world/phys/Vec3
    //   2057: dup
    //   2058: dload_1
    //   2059: dload_3
    //   2060: dload #5
    //   2062: invokespecial <init> : (DDD)V
    //   2065: astore #26
    //   2067: aload_0
    //   2068: ldc net/minecraft/world/entity/Entity
    //   2070: new net/minecraft/world/phys/AABB
    //   2073: dup
    //   2074: aload #26
    //   2076: aload #26
    //   2078: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2081: ldc2_w 64.0
    //   2084: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2087: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2092: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2097: astore #27
    //   2099: aload #27
    //   2101: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2106: astore #28
    //   2108: aload #28
    //   2110: invokeinterface hasNext : ()Z
    //   2115: ifeq -> 2569
    //   2118: aload #28
    //   2120: invokeinterface next : ()Ljava/lang/Object;
    //   2125: checkcast net/minecraft/world/entity/Entity
    //   2128: astore #29
    //   2130: aload #7
    //   2132: aload #29
    //   2134: if_acmpeq -> 2566
    //   2137: aload #29
    //   2139: instanceof net/mcreator/jujutsucraft/entity/RikaEntity
    //   2142: ifne -> 2108
    //   2145: aload #29
    //   2147: instanceof net/mcreator/jujutsucraft/entity/Rika2Entity
    //   2150: ifeq -> 2156
    //   2153: goto -> 2108
    //   2156: aload #29
    //   2158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2161: ldc 'CursedSpirit'
    //   2163: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2166: ifeq -> 2566
    //   2169: aload #7
    //   2171: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2174: ldc 'friend_num'
    //   2176: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2179: aload #29
    //   2181: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2184: ldc 'friend_num_worker'
    //   2186: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2189: dcmpl
    //   2190: ifne -> 2566
    //   2193: aload #29
    //   2195: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2198: ldc 'OWNER_UUID'
    //   2200: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   2203: aload #7
    //   2205: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   2208: invokevirtual equals : (Ljava/lang/Object;)Z
    //   2211: ifeq -> 2566
    //   2214: aload #29
    //   2216: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade03Entity
    //   2219: ifeq -> 2237
    //   2222: aload #7
    //   2224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2227: ldc_w 'grade03'
    //   2230: dconst_0
    //   2231: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2234: goto -> 2349
    //   2237: aload #29
    //   2239: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade04Entity
    //   2242: ifeq -> 2260
    //   2245: aload #7
    //   2247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2250: ldc_w 'grade04'
    //   2253: dconst_0
    //   2254: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2257: goto -> 2349
    //   2260: aload #29
    //   2262: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade05Entity
    //   2265: ifeq -> 2283
    //   2268: aload #7
    //   2270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2273: ldc_w 'grade05'
    //   2276: dconst_0
    //   2277: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2280: goto -> 2349
    //   2283: aload #29
    //   2285: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade06Entity
    //   2288: ifeq -> 2306
    //   2291: aload #7
    //   2293: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2296: ldc_w 'grade06'
    //   2299: dconst_0
    //   2300: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2303: goto -> 2349
    //   2306: aload #29
    //   2308: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade07Entity
    //   2311: ifeq -> 2329
    //   2314: aload #7
    //   2316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2319: ldc_w 'grade07'
    //   2322: dconst_0
    //   2323: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2326: goto -> 2349
    //   2329: aload #29
    //   2331: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade08Entity
    //   2334: ifeq -> 2349
    //   2337: aload #7
    //   2339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2342: ldc_w 'grade08'
    //   2345: dconst_0
    //   2346: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2349: aload #29
    //   2351: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade11Entity
    //   2354: ifeq -> 2372
    //   2357: aload #7
    //   2359: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2362: ldc_w 'grade11'
    //   2365: dconst_0
    //   2366: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2369: goto -> 2461
    //   2372: aload #29
    //   2374: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade12Entity
    //   2377: ifeq -> 2395
    //   2380: aload #7
    //   2382: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2385: ldc_w 'grade12'
    //   2388: dconst_0
    //   2389: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2392: goto -> 2461
    //   2395: aload #29
    //   2397: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade13Entity
    //   2400: ifeq -> 2418
    //   2403: aload #7
    //   2405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2408: ldc_w 'grade13'
    //   2411: dconst_0
    //   2412: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2415: goto -> 2461
    //   2418: aload #29
    //   2420: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade14Entity
    //   2423: ifeq -> 2441
    //   2426: aload #7
    //   2428: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2431: ldc_w 'grade14'
    //   2434: dconst_0
    //   2435: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2438: goto -> 2461
    //   2441: aload #29
    //   2443: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade15Entity
    //   2446: ifeq -> 2461
    //   2449: aload #7
    //   2451: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2454: ldc_w 'grade15'
    //   2457: dconst_0
    //   2458: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2461: aload #29
    //   2463: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade16Entity
    //   2466: ifeq -> 2484
    //   2469: aload #7
    //   2471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2474: ldc_w 'grade16'
    //   2477: dconst_0
    //   2478: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2481: goto -> 2550
    //   2484: aload #29
    //   2486: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade16Entity
    //   2489: ifeq -> 2507
    //   2492: aload #7
    //   2494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2497: ldc_w 'grade17'
    //   2500: dconst_0
    //   2501: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2504: goto -> 2550
    //   2507: aload #29
    //   2509: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade18Entity
    //   2512: ifeq -> 2530
    //   2515: aload #7
    //   2517: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2520: ldc_w 'grade18'
    //   2523: dconst_0
    //   2524: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2527: goto -> 2550
    //   2530: aload #29
    //   2532: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade19Entity
    //   2535: ifeq -> 2550
    //   2538: aload #7
    //   2540: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2543: ldc_w 'grade19'
    //   2546: dconst_0
    //   2547: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2550: aload #29
    //   2552: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2555: invokevirtual m_5776_ : ()Z
    //   2558: ifne -> 2566
    //   2561: aload #29
    //   2563: invokevirtual m_146870_ : ()V
    //   2566: goto -> 2108
    //   2569: aload #7
    //   2571: instanceof net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   2574: ifeq -> 2680
    //   2577: aload #8
    //   2579: instanceof net/minecraft/world/entity/LivingEntity
    //   2582: ifeq -> 2680
    //   2585: aload #8
    //   2587: instanceof net/mcreator/jujutsucraft/entity/RikaEntity
    //   2590: ifeq -> 2613
    //   2593: aload_0
    //   2594: aload #8
    //   2596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2599: ldc 'OWNER_UUID'
    //   2601: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   2604: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   2607: instanceof net/minecraft/world/entity/LivingEntity
    //   2610: ifeq -> 2642
    //   2613: aload #8
    //   2615: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaEntity
    //   2618: ifeq -> 2680
    //   2621: aload_0
    //   2622: aload #8
    //   2624: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2627: ldc_w 'RIKA_UUID'
    //   2630: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   2633: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   2636: instanceof net/minecraft/world/entity/LivingEntity
    //   2639: ifne -> 2680
    //   2642: aload #8
    //   2644: invokevirtual m_6084_ : ()Z
    //   2647: ifne -> 2680
    //   2650: aload #7
    //   2652: instanceof net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   2655: ifeq -> 2680
    //   2658: aload #7
    //   2660: checkcast net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity
    //   2663: astore #26
    //   2665: aload #26
    //   2667: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2670: getstatic net/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity.DATA_rika : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2673: iconst_1
    //   2674: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   2677: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   2680: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #41	-> 0
    //   #42	-> 5
    //   #43	-> 6
    //   #44	-> 9
    //   #45	-> 12
    //   #46	-> 15
    //   #47	-> 18
    //   #48	-> 21
    //   #49	-> 24
    //   #50	-> 27
    //   #51	-> 30
    //   #52	-> 33
    //   #53	-> 36
    //   #54	-> 39
    //   #55	-> 47
    //   #56	-> 57
    //   #57	-> 65
    //   #58	-> 78
    //   #59	-> 89
    //   #62	-> 100
    //   #63	-> 116
    //   #64	-> 121
    //   #66	-> 129
    //   #67	-> 134
    //   #69	-> 139
    //   #70	-> 165
    //   #71	-> 191
    //   #73	-> 214
    //   #74	-> 240
    //   #75	-> 266
    //   #77	-> 289
    //   #78	-> 315
    //   #79	-> 340
    //   #80	-> 362
    //   #81	-> 373
    //   #82	-> 388
    //   #83	-> 414
    //   #84	-> 428
    //   #85	-> 482
    //   #86	-> 504
    //   #87	-> 520
    //   #89	-> 528
    //   #88	-> 530
    //   #89	-> 549
    //   #90	-> 611
    //   #91	-> 633
    //   #92	-> 638
    //   #93	-> 664
    //   #97	-> 675
    //   #98	-> 692
    //   #99	-> 703
    //   #100	-> 711
    //   #102	-> 723
    //   #103	-> 728
    //   #104	-> 731
    //   #105	-> 734
    //   #106	-> 749
    //   #107	-> 760
    //   #108	-> 771
    //   #109	-> 782
    //   #111	-> 793
    //   #112	-> 806
    //   #113	-> 838
    //   #114	-> 869
    //   #115	-> 876
    //   #116	-> 892
    //   #118	-> 895
    //   #119	-> 908
    //   #120	-> 932
    //   #121	-> 953
    //   #122	-> 997
    //   #123	-> 1003
    //   #124	-> 1010
    //   #125	-> 1019
    //   #126	-> 1044
    //   #127	-> 1053
    //   #128	-> 1078
    //   #129	-> 1087
    //   #131	-> 1112
    //   #137	-> 1134
    //   #140	-> 1137
    //   #141	-> 1144
    //   #142	-> 1180
    //   #143	-> 1185
    //   #144	-> 1193
    //   #145	-> 1230
    //   #147	-> 1250
    //   #148	-> 1255
    //   #150	-> 1263
    //   #151	-> 1276
    //   #152	-> 1321
    //   #153	-> 1326
    //   #154	-> 1331
    //   #155	-> 1339
    //   #156	-> 1377
    //   #157	-> 1388
    //   #158	-> 1403
    //   #159	-> 1411
    //   #160	-> 1417
    //   #161	-> 1427
    //   #162	-> 1442
    //   #163	-> 1450
    //   #166	-> 1453
    //   #167	-> 1489
    //   #168	-> 1494
    //   #171	-> 1499
    //   #172	-> 1507
    //   #173	-> 1515
    //   #174	-> 1520
    //   #175	-> 1528
    //   #176	-> 1537
    //   #177	-> 1547
    //   #178	-> 1552
    //   #185	-> 1557
    //   #186	-> 1564
    //   #187	-> 1584
    //   #188	-> 1610
    //   #189	-> 1632
    //   #190	-> 1658
    //   #191	-> 1685
    //   #192	-> 1711
    //   #194	-> 1742
    //   #195	-> 1748
    //   #196	-> 1756
    //   #197	-> 1794
    //   #198	-> 1807
    //   #199	-> 1818
    //   #200	-> 1833
    //   #201	-> 1854
    //   #202	-> 1860
    //   #203	-> 1870
    //   #204	-> 1885
    //   #205	-> 1893
    //   #213	-> 1896
    //   #214	-> 1907
    //   #215	-> 1929
    //   #216	-> 1950
    //   #217	-> 1985
    //   #218	-> 1994
    //   #219	-> 2008
    //   #223	-> 2018
    //   #224	-> 2039
    //   #226	-> 2054
    //   #227	-> 2067
    //   #228	-> 2099
    //   #229	-> 2130
    //   #230	-> 2137
    //   #231	-> 2153
    //   #233	-> 2156
    //   #234	-> 2169
    //   #235	-> 2193
    //   #236	-> 2214
    //   #237	-> 2222
    //   #238	-> 2237
    //   #239	-> 2245
    //   #240	-> 2260
    //   #241	-> 2268
    //   #242	-> 2283
    //   #243	-> 2291
    //   #244	-> 2306
    //   #245	-> 2314
    //   #246	-> 2329
    //   #247	-> 2337
    //   #249	-> 2349
    //   #250	-> 2357
    //   #251	-> 2372
    //   #252	-> 2380
    //   #253	-> 2395
    //   #254	-> 2403
    //   #255	-> 2418
    //   #256	-> 2426
    //   #257	-> 2441
    //   #258	-> 2449
    //   #260	-> 2461
    //   #261	-> 2469
    //   #262	-> 2484
    //   #263	-> 2492
    //   #264	-> 2507
    //   #265	-> 2515
    //   #266	-> 2530
    //   #267	-> 2538
    //   #269	-> 2550
    //   #270	-> 2561
    //   #275	-> 2566
    //   #280	-> 2569
    //   #281	-> 2577
    //   #282	-> 2585
    //   #283	-> 2624
    //   #284	-> 2642
    //   #285	-> 2650
    //   #286	-> 2665
    //   #292	-> 2680
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   154	11	26	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   180	34	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   229	11	26	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
    //   255	34	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   304	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   403	25	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   445	25	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   564	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   590	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   968	26	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   869	265	29	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   806	331	26	_center	Lnet/minecraft/world/phys/Vec3;
    //   838	299	27	_entfound	Ljava/util/List;
    //   1208	55	26	_datEntL58	Lnet/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity;
    //   1354	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1442	8	30	_player	Lnet/minecraft/world/entity/player/Player;
    //   1411	39	29	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1403	47	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1599	33	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1647	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1700	39	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1771	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1885	8	29	_player	Lnet/minecraft/world/entity/player/Player;
    //   1854	39	28	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1833	60	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1965	53	26	_datEntL83	Lnet/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity;
    //   2130	436	29	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   2067	502	26	_center	Lnet/minecraft/world/phys/Vec3;
    //   2099	470	27	_entfound	Ljava/util/List;
    //   2665	15	26	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/GetoSuguruCurseUserEntity;
    //   0	2681	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2681	1	x	D
    //   0	2681	3	y	D
    //   0	2681	5	z	D
    //   0	2681	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2672	8	target_entity	Lnet/minecraft/world/entity/Entity;
    //   12	2669	9	domain	Z
    //   15	2666	10	StrongEnemy	Z
    //   18	2663	11	uzumaki	Z
    //   21	2660	12	num_spirit	D
    //   24	2657	14	distance	D
    //   27	2654	16	count_spirit	D
    //   30	2651	18	rnd	D
    //   33	2648	20	tick	D
    //   36	2645	22	lv_st	D
    //   39	2642	24	lv_df	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   838	299	27	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   2099	470	27	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIGetoSchoolDaysProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */