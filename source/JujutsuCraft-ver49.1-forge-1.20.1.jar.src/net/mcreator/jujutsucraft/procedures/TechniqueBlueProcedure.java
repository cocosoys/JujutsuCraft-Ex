package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueBlueProcedure {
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
    //   27: iconst_0
    //   28: istore #22
    //   30: iconst_0
    //   31: istore #23
    //   33: aload #7
    //   35: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   38: ldc 'cnt1'
    //   40: aload #7
    //   42: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   45: ldc 'cnt1'
    //   47: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   50: dconst_1
    //   51: dadd
    //   52: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   55: aload #7
    //   57: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   60: ldc 'cnt1'
    //   62: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   65: dconst_1
    //   66: dcmpg
    //   67: ifgt -> 984
    //   70: aload #7
    //   72: instanceof net/minecraft/world/entity/Mob
    //   75: ifeq -> 93
    //   78: aload #7
    //   80: checkcast net/minecraft/world/entity/Mob
    //   83: astore #24
    //   85: aload #24
    //   87: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   90: goto -> 94
    //   93: aconst_null
    //   94: instanceof net/minecraft/world/entity/LivingEntity
    //   97: ifeq -> 352
    //   100: aload #7
    //   102: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   105: ldc 'PRESS_Z'
    //   107: iconst_0
    //   108: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   111: aload_0
    //   112: aload #7
    //   114: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   117: ldc2_w 8.0
    //   120: dcmpl
    //   121: ifle -> 281
    //   124: aload #7
    //   126: instanceof net/minecraft/world/entity/Mob
    //   129: ifeq -> 147
    //   132: aload #7
    //   134: checkcast net/minecraft/world/entity/Mob
    //   137: astore #25
    //   139: aload #25
    //   141: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   144: goto -> 148
    //   147: aconst_null
    //   148: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   151: ldc 'skill'
    //   153: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   156: dconst_0
    //   157: dcmpl
    //   158: ifeq -> 270
    //   161: aload #7
    //   163: instanceof net/minecraft/world/entity/Mob
    //   166: ifeq -> 184
    //   169: aload #7
    //   171: checkcast net/minecraft/world/entity/Mob
    //   174: astore #26
    //   176: aload #26
    //   178: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   181: goto -> 185
    //   184: aconst_null
    //   185: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   188: ldc 'skill'
    //   190: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   193: dconst_0
    //   194: dcmpl
    //   195: ifeq -> 233
    //   198: aload #7
    //   200: instanceof net/minecraft/world/entity/Mob
    //   203: ifeq -> 221
    //   206: aload #7
    //   208: checkcast net/minecraft/world/entity/Mob
    //   211: astore #27
    //   213: aload #27
    //   215: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   218: goto -> 222
    //   221: aconst_null
    //   222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   225: ldc 'attack'
    //   227: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   230: ifne -> 270
    //   233: aload #7
    //   235: instanceof net/minecraft/world/entity/Mob
    //   238: ifeq -> 256
    //   241: aload #7
    //   243: checkcast net/minecraft/world/entity/Mob
    //   246: astore #28
    //   248: aload #28
    //   250: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   253: goto -> 257
    //   256: aconst_null
    //   257: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   260: ldc 'Damage'
    //   262: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   265: dconst_0
    //   266: dcmpl
    //   267: ifne -> 281
    //   270: aload #7
    //   272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   275: ldc 'PRESS_Z'
    //   277: iconst_1
    //   278: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   281: aload #7
    //   283: instanceof net/minecraft/world/entity/LivingEntity
    //   286: ifeq -> 324
    //   289: aload #7
    //   291: checkcast net/minecraft/world/entity/LivingEntity
    //   294: astore #25
    //   296: aload #25
    //   298: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   301: invokevirtual get : ()Ljava/lang/Object;
    //   304: checkcast net/minecraft/world/effect/MobEffect
    //   307: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   310: ifeq -> 324
    //   313: aload #7
    //   315: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   318: ldc 'PRESS_Z'
    //   320: iconst_0
    //   321: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   324: aload #7
    //   326: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   329: ldc 'cnt6'
    //   331: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   334: ldc2_w 5.0
    //   337: dcmpl
    //   338: iflt -> 352
    //   341: aload #7
    //   343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   346: ldc 'PRESS_Z'
    //   348: iconst_0
    //   349: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   352: aload #7
    //   354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   357: ldc 'PRESS_Z'
    //   359: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   362: ifeq -> 984
    //   365: aload #7
    //   367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   370: ldc 'cnt1'
    //   372: dconst_0
    //   373: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   376: aload #7
    //   378: instanceof net/minecraft/world/entity/LivingEntity
    //   381: ifeq -> 438
    //   384: aload #7
    //   386: checkcast net/minecraft/world/entity/LivingEntity
    //   389: astore #24
    //   391: aload #24
    //   393: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   396: invokevirtual m_5776_ : ()Z
    //   399: ifne -> 438
    //   402: aload #24
    //   404: new net/minecraft/world/effect/MobEffectInstance
    //   407: dup
    //   408: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   411: invokevirtual get : ()Ljava/lang/Object;
    //   414: checkcast net/minecraft/world/effect/MobEffect
    //   417: aload #7
    //   419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   422: ldc 'COOLDOWN_TICKS'
    //   424: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   427: d2i
    //   428: iconst_0
    //   429: iconst_0
    //   430: iconst_0
    //   431: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   434: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   437: pop
    //   438: aload #7
    //   440: instanceof net/minecraft/world/entity/LivingEntity
    //   443: ifeq -> 484
    //   446: aload #7
    //   448: checkcast net/minecraft/world/entity/LivingEntity
    //   451: astore #24
    //   453: aload #24
    //   455: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   458: invokevirtual m_5776_ : ()Z
    //   461: ifne -> 484
    //   464: aload #24
    //   466: new net/minecraft/world/effect/MobEffectInstance
    //   469: dup
    //   470: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   473: iconst_5
    //   474: iconst_4
    //   475: iconst_0
    //   476: iconst_0
    //   477: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   480: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   483: pop
    //   484: aload #7
    //   486: invokevirtual m_20185_ : ()D
    //   489: aload #7
    //   491: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   494: getfield f_82479_ : D
    //   497: ldc2_w 3.0
    //   500: dmul
    //   501: dadd
    //   502: dstore #8
    //   504: aload #7
    //   506: invokevirtual m_20186_ : ()D
    //   509: aload #7
    //   511: invokevirtual m_20206_ : ()F
    //   514: f2d
    //   515: ldc2_w 0.75
    //   518: dmul
    //   519: dadd
    //   520: aload #7
    //   522: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   525: getfield f_82480_ : D
    //   528: ldc2_w 3.0
    //   531: dmul
    //   532: dadd
    //   533: dstore #10
    //   535: aload #7
    //   537: invokevirtual m_20189_ : ()D
    //   540: aload #7
    //   542: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   545: getfield f_82481_ : D
    //   548: ldc2_w 3.0
    //   551: dmul
    //   552: dadd
    //   553: dstore #12
    //   555: iconst_0
    //   556: istore #24
    //   558: iload #24
    //   560: iconst_2
    //   561: if_icmpge -> 710
    //   564: aload #7
    //   566: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   569: ldc 'cnt6'
    //   571: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   574: ldc2_w 5.0
    //   577: dcmpl
    //   578: iflt -> 644
    //   581: aload_0
    //   582: dconst_0
    //   583: dconst_1
    //   584: dconst_0
    //   585: ldc2_w 2.0
    //   588: dload #8
    //   590: invokestatic random : ()D
    //   593: ldc2_w 0.5
    //   596: dsub
    //   597: ldc2_w 2.0
    //   600: dmul
    //   601: dadd
    //   602: dload #8
    //   604: dload #10
    //   606: invokestatic random : ()D
    //   609: ldc2_w 0.5
    //   612: dsub
    //   613: ldc2_w 2.0
    //   616: dmul
    //   617: dadd
    //   618: dload #10
    //   620: dload #12
    //   622: invokestatic random : ()D
    //   625: ldc2_w 0.5
    //   628: dsub
    //   629: ldc2_w 2.0
    //   632: dmul
    //   633: dadd
    //   634: dload #12
    //   636: ldc 'minecraft:enchanted_hit'
    //   638: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   641: goto -> 704
    //   644: aload_0
    //   645: dconst_0
    //   646: dconst_1
    //   647: dconst_0
    //   648: ldc2_w 2.0
    //   651: dload #8
    //   653: invokestatic random : ()D
    //   656: ldc2_w 0.5
    //   659: dsub
    //   660: ldc2_w 2.0
    //   663: dmul
    //   664: dadd
    //   665: dload #8
    //   667: dload #10
    //   669: invokestatic random : ()D
    //   672: ldc2_w 0.5
    //   675: dsub
    //   676: ldc2_w 2.0
    //   679: dmul
    //   680: dadd
    //   681: dload #10
    //   683: dload #12
    //   685: invokestatic random : ()D
    //   688: ldc2_w 0.5
    //   691: dsub
    //   692: ldc2_w 2.0
    //   695: dmul
    //   696: dadd
    //   697: dload #12
    //   699: ldc 'minecraft:crit'
    //   701: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   704: iinc #24, 1
    //   707: goto -> 558
    //   710: aload #7
    //   712: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   715: ldc 'cnt6'
    //   717: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   720: ldc2_w 3.0
    //   723: dcmpg
    //   724: ifge -> 874
    //   727: aload #7
    //   729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   732: ldc 'cnt5'
    //   734: aload #7
    //   736: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   739: ldc 'cnt5'
    //   741: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   744: dconst_1
    //   745: dadd
    //   746: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   749: aload #7
    //   751: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   754: ldc 'cnt5'
    //   756: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   759: ldc2_w 20.0
    //   762: dcmpl
    //   763: ifle -> 984
    //   766: aload #7
    //   768: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   771: ldc 'cnt5'
    //   773: dconst_0
    //   774: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   777: aload #7
    //   779: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   782: ldc 'cnt6'
    //   784: aload #7
    //   786: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   789: ldc 'cnt6'
    //   791: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   794: dconst_1
    //   795: dadd
    //   796: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   799: aload #7
    //   801: instanceof net/minecraft/world/entity/player/Player
    //   804: ifeq -> 863
    //   807: aload #7
    //   809: checkcast net/minecraft/world/entity/player/Player
    //   812: astore #24
    //   814: aload #24
    //   816: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   819: invokevirtual m_5776_ : ()Z
    //   822: ifne -> 863
    //   825: aload #24
    //   827: aload #7
    //   829: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   832: ldc 'cnt6'
    //   834: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   837: invokestatic round : (D)J
    //   840: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   845: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   848: invokevirtual getString : ()Ljava/lang/String;
    //   851: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   856: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   859: iconst_0
    //   860: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   863: aload #7
    //   865: ldc2_w -50.0
    //   868: invokestatic execute : (Lnet/minecraft/world/entity/Entity;D)V
    //   871: goto -> 984
    //   874: aload #7
    //   876: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   879: ldc 'cnt6'
    //   881: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   884: ldc2_w 5.0
    //   887: dcmpg
    //   888: ifge -> 984
    //   891: aload #7
    //   893: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   896: ldc 'cnt6'
    //   898: ldc2_w 5.0
    //   901: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   904: aload_0
    //   905: instanceof net/minecraft/world/level/Level
    //   908: ifeq -> 942
    //   911: aload_0
    //   912: checkcast net/minecraft/world/level/Level
    //   915: astore #24
    //   917: aload #24
    //   919: invokevirtual m_5776_ : ()Z
    //   922: ifne -> 942
    //   925: aload #24
    //   927: aconst_null
    //   928: dload #8
    //   930: dload #10
    //   932: dload #12
    //   934: fconst_0
    //   935: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   938: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   941: pop
    //   942: aload_0
    //   943: instanceof net/minecraft/server/level/ServerLevel
    //   946: ifeq -> 984
    //   949: aload_0
    //   950: checkcast net/minecraft/server/level/ServerLevel
    //   953: astore #24
    //   955: aload #24
    //   957: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   960: dload #8
    //   962: dload #10
    //   964: dload #12
    //   966: bipush #20
    //   968: ldc2_w 0.25
    //   971: ldc2_w 0.25
    //   974: ldc2_w 0.25
    //   977: ldc2_w 1.5
    //   980: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   983: pop
    //   984: aload #7
    //   986: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   989: ldc 'cnt1'
    //   991: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   994: dconst_1
    //   995: dcmpl
    //   996: iflt -> 2214
    //   999: aload #7
    //   1001: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1004: ldc 'cnt1'
    //   1006: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1009: dconst_1
    //   1010: dcmpl
    //   1011: ifne -> 1651
    //   1014: aload #7
    //   1016: instanceof net/minecraft/world/entity/LivingEntity
    //   1019: ifeq -> 1038
    //   1022: aload #7
    //   1024: checkcast net/minecraft/world/entity/LivingEntity
    //   1027: astore #24
    //   1029: aload #24
    //   1031: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1034: iconst_1
    //   1035: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1038: aload #7
    //   1040: invokevirtual m_6144_ : ()Z
    //   1043: ifne -> 1064
    //   1046: aload #7
    //   1048: instanceof net/minecraft/world/entity/player/Player
    //   1051: ifne -> 1317
    //   1054: invokestatic random : ()D
    //   1057: ldc2_w 0.5
    //   1060: dcmpg
    //   1061: ifge -> 1317
    //   1064: aload #7
    //   1066: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1069: ldc 'cnt6'
    //   1071: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1074: dconst_0
    //   1075: dcmpl
    //   1076: ifle -> 1317
    //   1079: ldc2_w 8.0
    //   1082: dconst_1
    //   1083: aload #7
    //   1085: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1088: ldc 'cnt6'
    //   1090: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1093: ldc2_w 0.1
    //   1096: dmul
    //   1097: dadd
    //   1098: dmul
    //   1099: dstore #20
    //   1101: aload #7
    //   1103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1106: ldc_w 'x_pos'
    //   1109: aload #7
    //   1111: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1114: new net/minecraft/world/level/ClipContext
    //   1117: dup
    //   1118: aload #7
    //   1120: fconst_1
    //   1121: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1124: aload #7
    //   1126: fconst_1
    //   1127: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1130: aload #7
    //   1132: fconst_1
    //   1133: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1136: dload #20
    //   1138: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1141: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1144: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1147: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1150: aload #7
    //   1152: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1155: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1158: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1161: invokevirtual m_123341_ : ()I
    //   1164: i2d
    //   1165: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1168: aload #7
    //   1170: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1173: ldc_w 'y_pos'
    //   1176: aload #7
    //   1178: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1181: new net/minecraft/world/level/ClipContext
    //   1184: dup
    //   1185: aload #7
    //   1187: fconst_1
    //   1188: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1191: aload #7
    //   1193: fconst_1
    //   1194: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1197: aload #7
    //   1199: fconst_1
    //   1200: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1203: dload #20
    //   1205: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1208: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1211: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1214: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1217: aload #7
    //   1219: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1222: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1225: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1228: invokevirtual m_123342_ : ()I
    //   1231: i2d
    //   1232: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1235: aload #7
    //   1237: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1240: ldc_w 'z_pos'
    //   1243: aload #7
    //   1245: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1248: new net/minecraft/world/level/ClipContext
    //   1251: dup
    //   1252: aload #7
    //   1254: fconst_1
    //   1255: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1258: aload #7
    //   1260: fconst_1
    //   1261: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1264: aload #7
    //   1266: fconst_1
    //   1267: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1270: dload #20
    //   1272: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1275: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1278: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1281: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1284: aload #7
    //   1286: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1289: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1292: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1295: invokevirtual m_123343_ : ()I
    //   1298: i2d
    //   1299: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1302: aload #7
    //   1304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1307: ldc_w 'cnt2'
    //   1310: dconst_1
    //   1311: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1314: goto -> 1552
    //   1317: ldc2_w 16.0
    //   1320: dconst_1
    //   1321: aload #7
    //   1323: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1326: ldc 'cnt6'
    //   1328: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1331: ldc2_w 0.1
    //   1334: dmul
    //   1335: dadd
    //   1336: dmul
    //   1337: dstore #20
    //   1339: aload #7
    //   1341: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1344: ldc_w 'x_pos'
    //   1347: aload #7
    //   1349: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1352: new net/minecraft/world/level/ClipContext
    //   1355: dup
    //   1356: aload #7
    //   1358: fconst_1
    //   1359: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1362: aload #7
    //   1364: fconst_1
    //   1365: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1368: aload #7
    //   1370: fconst_1
    //   1371: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1374: dload #20
    //   1376: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1379: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1382: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   1385: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1388: aload #7
    //   1390: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1393: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1396: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1399: invokevirtual m_123341_ : ()I
    //   1402: i2d
    //   1403: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1406: aload #7
    //   1408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1411: ldc_w 'y_pos'
    //   1414: aload #7
    //   1416: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1419: new net/minecraft/world/level/ClipContext
    //   1422: dup
    //   1423: aload #7
    //   1425: fconst_1
    //   1426: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1429: aload #7
    //   1431: fconst_1
    //   1432: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1435: aload #7
    //   1437: fconst_1
    //   1438: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1441: dload #20
    //   1443: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1446: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1449: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   1452: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1455: aload #7
    //   1457: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1460: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1463: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1466: invokevirtual m_123342_ : ()I
    //   1469: i2d
    //   1470: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1473: aload #7
    //   1475: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1478: ldc_w 'z_pos'
    //   1481: aload #7
    //   1483: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1486: new net/minecraft/world/level/ClipContext
    //   1489: dup
    //   1490: aload #7
    //   1492: fconst_1
    //   1493: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1496: aload #7
    //   1498: fconst_1
    //   1499: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1502: aload #7
    //   1504: fconst_1
    //   1505: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1508: dload #20
    //   1510: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1513: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1516: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   1519: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1522: aload #7
    //   1524: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1527: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1530: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1533: invokevirtual m_123343_ : ()I
    //   1536: i2d
    //   1537: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1540: aload #7
    //   1542: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1545: ldc_w 'cnt2'
    //   1548: dconst_0
    //   1549: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1552: aload_0
    //   1553: instanceof net/minecraft/world/level/Level
    //   1556: ifeq -> 1651
    //   1559: aload_0
    //   1560: checkcast net/minecraft/world/level/Level
    //   1563: astore #24
    //   1565: aload #24
    //   1567: invokevirtual m_5776_ : ()Z
    //   1570: ifne -> 1615
    //   1573: aload #24
    //   1575: aconst_null
    //   1576: dload_1
    //   1577: dload_3
    //   1578: dload #5
    //   1580: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1583: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1586: new net/minecraft/resources/ResourceLocation
    //   1589: dup
    //   1590: ldc_w 'jujutsucraft:slow_motion_end'
    //   1593: invokespecial <init> : (Ljava/lang/String;)V
    //   1596: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1601: checkcast net/minecraft/sounds/SoundEvent
    //   1604: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1607: fconst_1
    //   1608: fconst_1
    //   1609: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1612: goto -> 1651
    //   1615: aload #24
    //   1617: dload_1
    //   1618: dload_3
    //   1619: dload #5
    //   1621: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1624: new net/minecraft/resources/ResourceLocation
    //   1627: dup
    //   1628: ldc_w 'jujutsucraft:slow_motion_end'
    //   1631: invokespecial <init> : (Ljava/lang/String;)V
    //   1634: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1639: checkcast net/minecraft/sounds/SoundEvent
    //   1642: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1645: fconst_1
    //   1646: fconst_1
    //   1647: iconst_0
    //   1648: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1651: aload #7
    //   1653: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1656: ldc_w 'x_pos'
    //   1659: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1662: dstore #8
    //   1664: aload #7
    //   1666: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1669: ldc_w 'y_pos'
    //   1672: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1675: dstore #10
    //   1677: aload #7
    //   1679: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1682: ldc_w 'z_pos'
    //   1685: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1688: dstore #12
    //   1690: aload #7
    //   1692: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1695: ldc 'cnt1'
    //   1697: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1700: ldc2_w 5.0
    //   1703: dcmpg
    //   1704: ifgt -> 1765
    //   1707: aload_0
    //   1708: instanceof net/minecraft/server/level/ServerLevel
    //   1711: ifeq -> 1762
    //   1714: aload_0
    //   1715: checkcast net/minecraft/server/level/ServerLevel
    //   1718: astore #24
    //   1720: aload #24
    //   1722: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1725: dload #8
    //   1727: dload #10
    //   1729: dload #12
    //   1731: aload #7
    //   1733: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1736: ldc 'cnt6'
    //   1738: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1741: ldc2_w 5.0
    //   1744: dmul
    //   1745: d2i
    //   1746: ldc2_w 0.25
    //   1749: ldc2_w 0.25
    //   1752: ldc2_w 0.25
    //   1755: ldc2_w 0.5
    //   1758: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1761: pop
    //   1762: goto -> 2214
    //   1765: bipush #40
    //   1767: aload #7
    //   1769: instanceof net/minecraft/world/entity/LivingEntity
    //   1772: ifeq -> 1807
    //   1775: aload #7
    //   1777: checkcast net/minecraft/world/entity/LivingEntity
    //   1780: astore #24
    //   1782: aload #24
    //   1784: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1787: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1790: ifeq -> 1807
    //   1793: aload #24
    //   1795: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1798: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1801: invokevirtual m_19564_ : ()I
    //   1804: goto -> 1808
    //   1807: iconst_0
    //   1808: bipush #8
    //   1810: imul
    //   1811: iadd
    //   1812: i2d
    //   1813: dconst_1
    //   1814: aload #7
    //   1816: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1819: ldc 'cnt6'
    //   1821: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1824: ldc2_w 0.1
    //   1827: dmul
    //   1828: dadd
    //   1829: dmul
    //   1830: dstore #14
    //   1832: aload_0
    //   1833: instanceof net/minecraft/server/level/ServerLevel
    //   1836: ifeq -> 2203
    //   1839: aload_0
    //   1840: checkcast net/minecraft/server/level/ServerLevel
    //   1843: astore #24
    //   1845: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1848: invokevirtual get : ()Ljava/lang/Object;
    //   1851: checkcast net/minecraft/world/entity/EntityType
    //   1854: aload #24
    //   1856: aconst_null
    //   1857: aconst_null
    //   1858: dload #8
    //   1860: dload #10
    //   1862: dload #12
    //   1864: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1867: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1870: iconst_0
    //   1871: iconst_0
    //   1872: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1875: astore #25
    //   1877: aload #25
    //   1879: ifnull -> 2203
    //   1882: aload #25
    //   1884: aload_0
    //   1885: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1890: invokeinterface m_188501_ : ()F
    //   1895: ldc_w 360.0
    //   1898: fmul
    //   1899: invokevirtual m_146922_ : (F)V
    //   1902: aload #7
    //   1904: aload #25
    //   1906: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1909: aload #25
    //   1911: astore #26
    //   1913: aload #26
    //   1915: aload #7
    //   1917: invokevirtual m_146908_ : ()F
    //   1920: invokevirtual m_146922_ : (F)V
    //   1923: aload #26
    //   1925: aload #7
    //   1927: invokevirtual m_146909_ : ()F
    //   1930: invokevirtual m_146926_ : (F)V
    //   1933: aload #26
    //   1935: aload #26
    //   1937: invokevirtual m_146908_ : ()F
    //   1940: invokevirtual m_5618_ : (F)V
    //   1943: aload #26
    //   1945: aload #26
    //   1947: invokevirtual m_146908_ : ()F
    //   1950: invokevirtual m_5616_ : (F)V
    //   1953: aload #26
    //   1955: aload #26
    //   1957: invokevirtual m_146908_ : ()F
    //   1960: putfield f_19859_ : F
    //   1963: aload #26
    //   1965: aload #26
    //   1967: invokevirtual m_146909_ : ()F
    //   1970: putfield f_19860_ : F
    //   1973: aload #26
    //   1975: instanceof net/minecraft/world/entity/LivingEntity
    //   1978: ifeq -> 2008
    //   1981: aload #26
    //   1983: checkcast net/minecraft/world/entity/LivingEntity
    //   1986: astore #27
    //   1988: aload #27
    //   1990: aload #27
    //   1992: invokevirtual m_146908_ : ()F
    //   1995: putfield f_20884_ : F
    //   1998: aload #27
    //   2000: aload #27
    //   2002: invokevirtual m_146908_ : ()F
    //   2005: putfield f_20886_ : F
    //   2008: aload #25
    //   2010: instanceof net/minecraft/world/entity/LivingEntity
    //   2013: ifeq -> 2050
    //   2016: aload #25
    //   2018: checkcast net/minecraft/world/entity/LivingEntity
    //   2021: astore #26
    //   2023: aload #26
    //   2025: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2028: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2031: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2034: ifeq -> 2050
    //   2037: aload #26
    //   2039: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2042: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2045: dload #14
    //   2047: invokevirtual m_22100_ : (D)V
    //   2050: aload #25
    //   2052: instanceof net/minecraft/world/entity/LivingEntity
    //   2055: ifeq -> 2073
    //   2058: aload #25
    //   2060: checkcast net/minecraft/world/entity/LivingEntity
    //   2063: astore #26
    //   2065: aload #26
    //   2067: dload #14
    //   2069: d2f
    //   2070: invokevirtual m_21153_ : (F)V
    //   2073: aload #25
    //   2075: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2078: ldc 'cnt6'
    //   2080: aload #7
    //   2082: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2085: ldc 'cnt6'
    //   2087: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2090: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2093: aload #25
    //   2095: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2098: ldc_w 'circle'
    //   2101: aload #7
    //   2103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2106: ldc_w 'cnt2'
    //   2109: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2112: dconst_0
    //   2113: dcmpl
    //   2114: ifeq -> 2121
    //   2117: iconst_1
    //   2118: goto -> 2122
    //   2121: iconst_0
    //   2122: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2125: aload #25
    //   2127: instanceof net/minecraft/world/entity/LivingEntity
    //   2130: ifeq -> 2195
    //   2133: aload #25
    //   2135: checkcast net/minecraft/world/entity/LivingEntity
    //   2138: astore #26
    //   2140: aload #26
    //   2142: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2145: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2148: invokevirtual get : ()Ljava/lang/Object;
    //   2151: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2154: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2157: ifeq -> 2195
    //   2160: aload #26
    //   2162: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2165: invokevirtual get : ()Ljava/lang/Object;
    //   2168: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2171: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2174: ldc2_w 5.0
    //   2177: aload #7
    //   2179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2182: ldc 'cnt6'
    //   2184: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2187: ldc2_w 0.5
    //   2190: dmul
    //   2191: dadd
    //   2192: invokevirtual m_22100_ : (D)V
    //   2195: aload #24
    //   2197: aload #25
    //   2199: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2202: pop
    //   2203: aload #7
    //   2205: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2208: ldc 'skill'
    //   2210: dconst_0
    //   2211: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2214: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 5
    //   #32	-> 6
    //   #33	-> 9
    //   #34	-> 12
    //   #35	-> 15
    //   #36	-> 18
    //   #37	-> 21
    //   #38	-> 24
    //   #39	-> 27
    //   #40	-> 30
    //   #41	-> 33
    //   #42	-> 55
    //   #43	-> 70
    //   #44	-> 100
    //   #45	-> 111
    //   #46	-> 124
    //   #47	-> 161
    //   #48	-> 198
    //   #49	-> 233
    //   #50	-> 270
    //   #53	-> 281
    //   #54	-> 313
    //   #56	-> 324
    //   #57	-> 341
    //   #60	-> 352
    //   #61	-> 365
    //   #62	-> 376
    //   #63	-> 402
    //   #64	-> 438
    //   #65	-> 464
    //   #66	-> 484
    //   #67	-> 504
    //   #68	-> 535
    //   #69	-> 555
    //   #70	-> 564
    //   #71	-> 581
    //   #73	-> 644
    //   #69	-> 704
    //   #76	-> 710
    //   #77	-> 727
    //   #78	-> 749
    //   #79	-> 766
    //   #80	-> 777
    //   #81	-> 799
    //   #82	-> 825
    //   #83	-> 863
    //   #86	-> 874
    //   #87	-> 891
    //   #88	-> 904
    //   #89	-> 925
    //   #90	-> 942
    //   #91	-> 955
    //   #96	-> 984
    //   #97	-> 999
    //   #98	-> 1014
    //   #99	-> 1029
    //   #100	-> 1038
    //   #101	-> 1079
    //   #102	-> 1101
    //   #103	-> 1111
    //   #102	-> 1165
    //   #104	-> 1168
    //   #105	-> 1178
    //   #104	-> 1232
    //   #106	-> 1235
    //   #107	-> 1245
    //   #106	-> 1299
    //   #108	-> 1302
    //   #110	-> 1317
    //   #111	-> 1339
    //   #112	-> 1349
    //   #111	-> 1403
    //   #113	-> 1406
    //   #114	-> 1416
    //   #113	-> 1470
    //   #115	-> 1473
    //   #116	-> 1483
    //   #115	-> 1537
    //   #117	-> 1540
    //   #119	-> 1552
    //   #120	-> 1565
    //   #121	-> 1573
    //   #123	-> 1615
    //   #127	-> 1651
    //   #128	-> 1664
    //   #129	-> 1677
    //   #130	-> 1690
    //   #131	-> 1707
    //   #132	-> 1720
    //   #134	-> 1765
    //   #135	-> 1832
    //   #136	-> 1845
    //   #137	-> 1877
    //   #138	-> 1882
    //   #139	-> 1902
    //   #141	-> 1909
    //   #142	-> 1913
    //   #143	-> 1923
    //   #144	-> 1933
    //   #145	-> 1943
    //   #146	-> 1953
    //   #147	-> 1963
    //   #148	-> 1973
    //   #149	-> 1988
    //   #150	-> 1998
    //   #153	-> 2008
    //   #154	-> 2037
    //   #155	-> 2050
    //   #156	-> 2065
    //   #157	-> 2073
    //   #158	-> 2093
    //   #159	-> 2125
    //   #160	-> 2160
    //   #161	-> 2195
    //   #164	-> 2203
    //   #167	-> 2214
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   85	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   139	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   176	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   213	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   248	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   296	28	25	_livEnt15	Lnet/minecraft/world/entity/LivingEntity;
    //   391	47	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   453	31	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   558	152	24	index0	I
    //   814	49	24	_player	Lnet/minecraft/world/entity/player/Player;
    //   917	25	24	_level	Lnet/minecraft/world/level/Level;
    //   955	29	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1029	9	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1565	86	24	_level	Lnet/minecraft/world/level/Level;
    //   1720	42	24	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1782	25	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1988	20	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1913	95	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   2023	27	26	_livingEntity83	Lnet/minecraft/world/entity/LivingEntity;
    //   2065	8	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2140	55	26	_livingEntity94	Lnet/minecraft/world/entity/LivingEntity;
    //   1877	326	25	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1845	358	24	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	2215	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2215	1	x	D
    //   0	2215	3	y	D
    //   0	2215	5	z	D
    //   0	2215	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2206	8	x_pos	D
    //   12	2203	10	y_pos	D
    //   15	2200	12	z_pos	D
    //   18	2197	14	HP	D
    //   21	2194	16	yaw	D
    //   24	2191	18	pitch	D
    //   27	2188	20	dis	D
    //   30	2185	22	logic_a	Z
    //   33	2182	23	picth	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueBlueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */