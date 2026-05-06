package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AITamamonoMaeProcedure {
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
    //   27: dconst_0
    //   28: dstore #20
    //   30: dconst_0
    //   31: dstore #22
    //   33: aload #7
    //   35: invokevirtual m_6084_ : ()Z
    //   38: ifeq -> 1195
    //   41: aload_0
    //   42: dload_1
    //   43: dload_3
    //   44: dload #5
    //   46: aload #7
    //   48: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   51: aload #7
    //   53: instanceof net/minecraft/world/entity/LivingEntity
    //   56: ifeq -> 77
    //   59: aload #7
    //   61: checkcast net/minecraft/world/entity/LivingEntity
    //   64: astore #24
    //   66: aload #24
    //   68: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   71: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   74: ifne -> 125
    //   77: aload #7
    //   79: instanceof net/minecraft/world/entity/LivingEntity
    //   82: ifeq -> 125
    //   85: aload #7
    //   87: checkcast net/minecraft/world/entity/LivingEntity
    //   90: astore #25
    //   92: aload #25
    //   94: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   97: invokevirtual m_5776_ : ()Z
    //   100: ifne -> 125
    //   103: aload #25
    //   105: new net/minecraft/world/effect/MobEffectInstance
    //   108: dup
    //   109: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   112: ldc 2147483647
    //   114: bipush #13
    //   116: iconst_0
    //   117: iconst_0
    //   118: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   121: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   124: pop
    //   125: aload #7
    //   127: instanceof net/minecraft/world/entity/LivingEntity
    //   130: ifeq -> 151
    //   133: aload #7
    //   135: checkcast net/minecraft/world/entity/LivingEntity
    //   138: astore #24
    //   140: aload #24
    //   142: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   145: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   148: ifne -> 198
    //   151: aload #7
    //   153: instanceof net/minecraft/world/entity/LivingEntity
    //   156: ifeq -> 198
    //   159: aload #7
    //   161: checkcast net/minecraft/world/entity/LivingEntity
    //   164: astore #25
    //   166: aload #25
    //   168: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   171: invokevirtual m_5776_ : ()Z
    //   174: ifne -> 198
    //   177: aload #25
    //   179: new net/minecraft/world/effect/MobEffectInstance
    //   182: dup
    //   183: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   186: ldc 2147483647
    //   188: iconst_3
    //   189: iconst_0
    //   190: iconst_0
    //   191: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   194: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   197: pop
    //   198: aload #7
    //   200: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   203: ldc 'friend_num'
    //   205: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   208: dconst_0
    //   209: dcmpl
    //   210: ifeq -> 735
    //   213: aload #7
    //   215: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   218: invokevirtual m_46472_ : ()Lnet/minecraft/resources/ResourceKey;
    //   221: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
    //   224: new net/minecraft/resources/ResourceLocation
    //   227: dup
    //   228: ldc 'jujutsucraft:cursed_spirit_manipulation_dimension'
    //   230: invokespecial <init> : (Ljava/lang/String;)V
    //   233: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   236: if_acmpeq -> 735
    //   239: aload_0
    //   240: aload #7
    //   242: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   245: ifeq -> 735
    //   248: aload_0
    //   249: aload #7
    //   251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   254: ldc 'OWNER_UUID'
    //   256: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   259: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   262: astore #8
    //   264: aload #7
    //   266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   269: ldc 'friend_num'
    //   271: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   274: aload #8
    //   276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   279: ldc 'friend_num'
    //   281: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   284: dcmpl
    //   285: ifne -> 735
    //   288: aload #8
    //   290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   293: ldc 'skill'
    //   295: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   298: ldc2_w 1815.0
    //   301: dcmpl
    //   302: ifne -> 735
    //   305: aload #8
    //   307: invokevirtual m_146908_ : ()F
    //   310: ldc 45.0
    //   312: fadd
    //   313: f2d
    //   314: invokestatic toRadians : (D)D
    //   317: dstore #22
    //   319: dconst_0
    //   320: dstore #20
    //   322: ldc 5.0
    //   324: aload #8
    //   326: invokevirtual m_20205_ : ()F
    //   329: fadd
    //   330: f2d
    //   331: dstore #16
    //   333: aload #7
    //   335: astore #24
    //   337: aload #24
    //   339: aload #8
    //   341: invokevirtual m_20185_ : ()D
    //   344: dload #22
    //   346: invokestatic cos : (D)D
    //   349: dload #20
    //   351: invokestatic cos : (D)D
    //   354: dmul
    //   355: dload #16
    //   357: dmul
    //   358: dadd
    //   359: aload #8
    //   361: invokevirtual m_20186_ : ()D
    //   364: aload #8
    //   366: invokevirtual m_20206_ : ()F
    //   369: f2d
    //   370: ldc2_w 0.75
    //   373: dmul
    //   374: dadd
    //   375: dload #20
    //   377: invokestatic sin : (D)D
    //   380: ldc2_w -1.0
    //   383: dmul
    //   384: dload #16
    //   386: dmul
    //   387: dadd
    //   388: aload #8
    //   390: invokevirtual m_20189_ : ()D
    //   393: dload #22
    //   395: invokestatic sin : (D)D
    //   398: dload #20
    //   400: invokestatic cos : (D)D
    //   403: dmul
    //   404: dload #16
    //   406: dmul
    //   407: dadd
    //   408: invokevirtual m_6021_ : (DDD)V
    //   411: aload #24
    //   413: instanceof net/minecraft/server/level/ServerPlayer
    //   416: ifeq -> 513
    //   419: aload #24
    //   421: checkcast net/minecraft/server/level/ServerPlayer
    //   424: astore #25
    //   426: aload #25
    //   428: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   431: aload #8
    //   433: invokevirtual m_20185_ : ()D
    //   436: dload #22
    //   438: invokestatic cos : (D)D
    //   441: dload #20
    //   443: invokestatic cos : (D)D
    //   446: dmul
    //   447: dload #16
    //   449: dmul
    //   450: dadd
    //   451: aload #8
    //   453: invokevirtual m_20186_ : ()D
    //   456: aload #8
    //   458: invokevirtual m_20206_ : ()F
    //   461: f2d
    //   462: ldc2_w 0.75
    //   465: dmul
    //   466: dadd
    //   467: dload #20
    //   469: invokestatic sin : (D)D
    //   472: ldc2_w -1.0
    //   475: dmul
    //   476: dload #16
    //   478: dmul
    //   479: dadd
    //   480: aload #8
    //   482: invokevirtual m_20189_ : ()D
    //   485: dload #22
    //   487: invokestatic sin : (D)D
    //   490: dload #20
    //   492: invokestatic cos : (D)D
    //   495: dmul
    //   496: dload #16
    //   498: dmul
    //   499: dadd
    //   500: aload #24
    //   502: invokevirtual m_146908_ : ()F
    //   505: aload #24
    //   507: invokevirtual m_146909_ : ()F
    //   510: invokevirtual m_9774_ : (DDDFF)V
    //   513: aload #7
    //   515: new net/minecraft/world/phys/Vec3
    //   518: dup
    //   519: dconst_0
    //   520: dconst_0
    //   521: dconst_0
    //   522: invokespecial <init> : (DDD)V
    //   525: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   528: aload #7
    //   530: fconst_0
    //   531: putfield f_19789_ : F
    //   534: aload #7
    //   536: astore #24
    //   538: aload #24
    //   540: aload #8
    //   542: invokevirtual m_146908_ : ()F
    //   545: invokevirtual m_146922_ : (F)V
    //   548: aload #24
    //   550: fconst_0
    //   551: invokevirtual m_146926_ : (F)V
    //   554: aload #24
    //   556: aload #24
    //   558: invokevirtual m_146908_ : ()F
    //   561: invokevirtual m_5618_ : (F)V
    //   564: aload #24
    //   566: aload #24
    //   568: invokevirtual m_146908_ : ()F
    //   571: invokevirtual m_5616_ : (F)V
    //   574: aload #24
    //   576: aload #24
    //   578: invokevirtual m_146908_ : ()F
    //   581: putfield f_19859_ : F
    //   584: aload #24
    //   586: aload #24
    //   588: invokevirtual m_146909_ : ()F
    //   591: putfield f_19860_ : F
    //   594: aload #24
    //   596: instanceof net/minecraft/world/entity/LivingEntity
    //   599: ifeq -> 629
    //   602: aload #24
    //   604: checkcast net/minecraft/world/entity/LivingEntity
    //   607: astore #25
    //   609: aload #25
    //   611: aload #25
    //   613: invokevirtual m_146908_ : ()F
    //   616: putfield f_20884_ : F
    //   619: aload #25
    //   621: aload #25
    //   623: invokevirtual m_146908_ : ()F
    //   626: putfield f_20886_ : F
    //   629: aload #7
    //   631: instanceof net/minecraft/world/entity/LivingEntity
    //   634: ifeq -> 682
    //   637: aload #7
    //   639: checkcast net/minecraft/world/entity/LivingEntity
    //   642: astore #24
    //   644: aload #24
    //   646: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   649: invokevirtual m_5776_ : ()Z
    //   652: ifne -> 682
    //   655: aload #24
    //   657: new net/minecraft/world/effect/MobEffectInstance
    //   660: dup
    //   661: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   664: invokevirtual get : ()Ljava/lang/Object;
    //   667: checkcast net/minecraft/world/effect/MobEffect
    //   670: bipush #10
    //   672: iconst_0
    //   673: iconst_0
    //   674: iconst_0
    //   675: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   678: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   681: pop
    //   682: aload #7
    //   684: instanceof net/minecraft/world/entity/LivingEntity
    //   687: ifeq -> 735
    //   690: aload #7
    //   692: checkcast net/minecraft/world/entity/LivingEntity
    //   695: astore #24
    //   697: aload #24
    //   699: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   702: invokevirtual m_5776_ : ()Z
    //   705: ifne -> 735
    //   708: aload #24
    //   710: new net/minecraft/world/effect/MobEffectInstance
    //   713: dup
    //   714: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   717: invokevirtual get : ()Ljava/lang/Object;
    //   720: checkcast net/minecraft/world/effect/MobEffect
    //   723: bipush #10
    //   725: iconst_0
    //   726: iconst_0
    //   727: iconst_0
    //   728: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   731: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   734: pop
    //   735: aload #7
    //   737: instanceof net/minecraft/world/entity/Mob
    //   740: ifeq -> 758
    //   743: aload #7
    //   745: checkcast net/minecraft/world/entity/Mob
    //   748: astore #24
    //   750: aload #24
    //   752: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   755: goto -> 759
    //   758: aconst_null
    //   759: instanceof net/minecraft/world/entity/LivingEntity
    //   762: ifeq -> 1184
    //   765: aload #7
    //   767: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   770: ldc 'cnt_x'
    //   772: aload #7
    //   774: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   777: ldc 'cnt_x'
    //   779: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   782: dconst_1
    //   783: dadd
    //   784: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   787: aload #7
    //   789: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   792: ldc 'cnt_x'
    //   794: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   797: ldc2_w 10.0
    //   800: dcmpl
    //   801: ifle -> 1195
    //   804: aload #7
    //   806: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   809: ldc 'skill'
    //   811: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   814: dconst_0
    //   815: dcmpl
    //   816: ifne -> 1195
    //   819: aload #7
    //   821: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   824: ldc 'cnt_x'
    //   826: dconst_0
    //   827: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   830: aload #7
    //   832: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   835: aload #7
    //   837: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   840: dstore #16
    //   842: dload #16
    //   844: ldc2_w 6.0
    //   847: dcmpg
    //   848: ifge -> 871
    //   851: invokestatic random : ()D
    //   854: ldc2_w 3.0
    //   857: dmul
    //   858: invokestatic ceil : (D)D
    //   861: dstore #10
    //   863: ldc2_w 155.0
    //   866: dstore #18
    //   868: goto -> 917
    //   871: dload #16
    //   873: ldc2_w 16.0
    //   876: dcmpg
    //   877: ifge -> 900
    //   880: invokestatic random : ()D
    //   883: ldc2_w 3.0
    //   886: dmul
    //   887: invokestatic ceil : (D)D
    //   890: dstore #10
    //   892: ldc2_w 157.0
    //   895: dstore #18
    //   897: goto -> 917
    //   900: invokestatic random : ()D
    //   903: ldc2_w 3.0
    //   906: dmul
    //   907: invokestatic ceil : (D)D
    //   910: dstore #10
    //   912: ldc2_w 157.0
    //   915: dstore #18
    //   917: dload #18
    //   919: dconst_0
    //   920: dcmpl
    //   921: ifle -> 1175
    //   924: aload #7
    //   926: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   929: ifeq -> 1175
    //   932: dload #18
    //   934: ldc2_w 155.0
    //   937: dcmpl
    //   938: ifne -> 952
    //   941: dconst_0
    //   942: dstore #14
    //   944: ldc2_w 50.0
    //   947: dstore #12
    //   949: goto -> 989
    //   952: dload #18
    //   954: ldc2_w 156.0
    //   957: dcmpl
    //   958: ifne -> 972
    //   961: dconst_0
    //   962: dstore #14
    //   964: ldc2_w 75.0
    //   967: dstore #12
    //   969: goto -> 989
    //   972: dload #18
    //   974: ldc2_w 157.0
    //   977: dcmpl
    //   978: ifne -> 989
    //   981: dconst_0
    //   982: dstore #14
    //   984: ldc2_w 75.0
    //   987: dstore #12
    //   989: aload #7
    //   991: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   994: ldc 'skill'
    //   996: dload #18
    //   998: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1001: aload #7
    //   1003: instanceof net/minecraft/world/entity/LivingEntity
    //   1006: ifeq -> 1054
    //   1009: aload #7
    //   1011: checkcast net/minecraft/world/entity/LivingEntity
    //   1014: astore #25
    //   1016: aload #25
    //   1018: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1021: invokevirtual m_5776_ : ()Z
    //   1024: ifne -> 1054
    //   1027: aload #25
    //   1029: new net/minecraft/world/effect/MobEffectInstance
    //   1032: dup
    //   1033: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1036: invokevirtual get : ()Ljava/lang/Object;
    //   1039: checkcast net/minecraft/world/effect/MobEffect
    //   1042: ldc 2147483647
    //   1044: iconst_0
    //   1045: iconst_0
    //   1046: iconst_0
    //   1047: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1050: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1053: pop
    //   1054: dload #14
    //   1056: dconst_0
    //   1057: dcmpl
    //   1058: ifle -> 1118
    //   1061: aload #7
    //   1063: instanceof net/minecraft/world/entity/LivingEntity
    //   1066: ifeq -> 1115
    //   1069: aload #7
    //   1071: checkcast net/minecraft/world/entity/LivingEntity
    //   1074: astore #25
    //   1076: aload #25
    //   1078: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1081: invokevirtual m_5776_ : ()Z
    //   1084: ifne -> 1115
    //   1087: aload #25
    //   1089: new net/minecraft/world/effect/MobEffectInstance
    //   1092: dup
    //   1093: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1096: invokevirtual get : ()Ljava/lang/Object;
    //   1099: checkcast net/minecraft/world/effect/MobEffect
    //   1102: dload #12
    //   1104: d2i
    //   1105: iconst_0
    //   1106: iconst_0
    //   1107: iconst_0
    //   1108: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1111: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1114: pop
    //   1115: goto -> 1195
    //   1118: aload #7
    //   1120: instanceof net/minecraft/world/entity/LivingEntity
    //   1123: ifeq -> 1172
    //   1126: aload #7
    //   1128: checkcast net/minecraft/world/entity/LivingEntity
    //   1131: astore #25
    //   1133: aload #25
    //   1135: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1138: invokevirtual m_5776_ : ()Z
    //   1141: ifne -> 1172
    //   1144: aload #25
    //   1146: new net/minecraft/world/effect/MobEffectInstance
    //   1149: dup
    //   1150: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1153: invokevirtual get : ()Ljava/lang/Object;
    //   1156: checkcast net/minecraft/world/effect/MobEffect
    //   1159: dload #12
    //   1161: d2i
    //   1162: iconst_0
    //   1163: iconst_0
    //   1164: iconst_0
    //   1165: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1168: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1171: pop
    //   1172: goto -> 1195
    //   1175: aload_0
    //   1176: aload #7
    //   1178: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1181: goto -> 1195
    //   1184: aload #7
    //   1186: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1189: ldc 'cnt_x'
    //   1191: dconst_0
    //   1192: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1195: return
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
    //   #29	-> 30
    //   #30	-> 33
    //   #31	-> 41
    //   #32	-> 51
    //   #33	-> 77
    //   #34	-> 103
    //   #36	-> 125
    //   #37	-> 151
    //   #38	-> 177
    //   #40	-> 198
    //   #41	-> 213
    //   #42	-> 239
    //   #43	-> 248
    //   #44	-> 264
    //   #45	-> 288
    //   #46	-> 305
    //   #47	-> 319
    //   #48	-> 322
    //   #50	-> 333
    //   #51	-> 337
    //   #52	-> 390
    //   #51	-> 408
    //   #53	-> 411
    //   #54	-> 426
    //   #55	-> 482
    //   #54	-> 510
    //   #57	-> 513
    //   #58	-> 528
    //   #60	-> 534
    //   #61	-> 538
    //   #62	-> 548
    //   #63	-> 554
    //   #64	-> 564
    //   #65	-> 574
    //   #66	-> 584
    //   #67	-> 594
    //   #68	-> 609
    //   #69	-> 619
    //   #72	-> 629
    //   #73	-> 655
    //   #74	-> 682
    //   #75	-> 708
    //   #81	-> 735
    //   #82	-> 765
    //   #83	-> 787
    //   #84	-> 819
    //   #85	-> 830
    //   #86	-> 835
    //   #87	-> 842
    //   #88	-> 851
    //   #89	-> 863
    //   #90	-> 871
    //   #91	-> 880
    //   #92	-> 892
    //   #94	-> 900
    //   #95	-> 912
    //   #97	-> 917
    //   #98	-> 932
    //   #99	-> 941
    //   #100	-> 944
    //   #101	-> 952
    //   #102	-> 961
    //   #103	-> 964
    //   #104	-> 972
    //   #105	-> 981
    //   #106	-> 984
    //   #108	-> 989
    //   #109	-> 1001
    //   #110	-> 1027
    //   #111	-> 1054
    //   #112	-> 1061
    //   #113	-> 1087
    //   #115	-> 1118
    //   #116	-> 1144
    //   #119	-> 1175
    //   #123	-> 1184
    //   #126	-> 1195
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   66	11	24	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   92	33	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   140	11	24	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   166	32	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   426	87	25	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   337	176	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   609	20	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   538	91	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   644	38	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   697	38	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   750	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1016	38	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1076	39	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1133	39	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1196	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1196	1	x	D
    //   0	1196	3	y	D
    //   0	1196	5	z	D
    //   0	1196	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1187	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	1184	9	tamamo_no_mae	Z
    //   15	1181	10	rnd	D
    //   18	1178	12	tick	D
    //   21	1175	14	lv	D
    //   24	1172	16	distance	D
    //   27	1169	18	skill_num	D
    //   30	1166	20	pitch	D
    //   33	1163	22	yaw	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AITamamonoMaeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */