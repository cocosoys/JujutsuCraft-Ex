package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class DagonFish1Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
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
    //   45: aload #7
    //   47: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   50: ldc 'cnt2'
    //   52: aload #7
    //   54: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   57: ldc 'cnt2'
    //   59: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   62: dconst_1
    //   63: dadd
    //   64: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   67: dconst_1
    //   68: aload #7
    //   70: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   73: ldc 'cnt6'
    //   75: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   78: ldc2_w 0.2
    //   81: dmul
    //   82: dadd
    //   83: dstore #29
    //   85: aload #7
    //   87: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   90: ldc 'cnt2'
    //   92: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   95: dconst_1
    //   96: dcmpg
    //   97: ifgt -> 638
    //   100: aload #7
    //   102: instanceof net/minecraft/world/entity/LivingEntity
    //   105: ifeq -> 162
    //   108: aload #7
    //   110: checkcast net/minecraft/world/entity/LivingEntity
    //   113: astore #31
    //   115: aload #31
    //   117: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   120: invokevirtual m_5776_ : ()Z
    //   123: ifne -> 162
    //   126: aload #31
    //   128: new net/minecraft/world/effect/MobEffectInstance
    //   131: dup
    //   132: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   135: invokevirtual get : ()Ljava/lang/Object;
    //   138: checkcast net/minecraft/world/effect/MobEffect
    //   141: aload #7
    //   143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   146: ldc 'COOLDOWN_TICKS'
    //   148: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   151: d2i
    //   152: iconst_0
    //   153: iconst_0
    //   154: iconst_0
    //   155: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   158: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   161: pop
    //   162: aload #7
    //   164: instanceof net/minecraft/world/entity/Mob
    //   167: ifeq -> 185
    //   170: aload #7
    //   172: checkcast net/minecraft/world/entity/Mob
    //   175: astore #31
    //   177: aload #31
    //   179: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   182: goto -> 186
    //   185: aconst_null
    //   186: instanceof net/minecraft/world/entity/LivingEntity
    //   189: ifeq -> 400
    //   192: aload #7
    //   194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   197: ldc 'PRESS_Z'
    //   199: iconst_0
    //   200: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   203: aload #7
    //   205: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   208: ldc2_w 8.0
    //   211: dcmpl
    //   212: ifle -> 372
    //   215: aload #7
    //   217: instanceof net/minecraft/world/entity/Mob
    //   220: ifeq -> 238
    //   223: aload #7
    //   225: checkcast net/minecraft/world/entity/Mob
    //   228: astore #32
    //   230: aload #32
    //   232: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   235: goto -> 239
    //   238: aconst_null
    //   239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   242: ldc 'skill'
    //   244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   247: dconst_0
    //   248: dcmpl
    //   249: ifeq -> 361
    //   252: aload #7
    //   254: instanceof net/minecraft/world/entity/Mob
    //   257: ifeq -> 275
    //   260: aload #7
    //   262: checkcast net/minecraft/world/entity/Mob
    //   265: astore #33
    //   267: aload #33
    //   269: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   272: goto -> 276
    //   275: aconst_null
    //   276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   279: ldc 'skill'
    //   281: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   284: dconst_0
    //   285: dcmpl
    //   286: ifeq -> 324
    //   289: aload #7
    //   291: instanceof net/minecraft/world/entity/Mob
    //   294: ifeq -> 312
    //   297: aload #7
    //   299: checkcast net/minecraft/world/entity/Mob
    //   302: astore #34
    //   304: aload #34
    //   306: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   309: goto -> 313
    //   312: aconst_null
    //   313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   316: ldc 'attack'
    //   318: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   321: ifne -> 361
    //   324: aload #7
    //   326: instanceof net/minecraft/world/entity/Mob
    //   329: ifeq -> 347
    //   332: aload #7
    //   334: checkcast net/minecraft/world/entity/Mob
    //   337: astore #35
    //   339: aload #35
    //   341: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   344: goto -> 348
    //   347: aconst_null
    //   348: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   351: ldc 'Damage'
    //   353: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   356: dconst_0
    //   357: dcmpl
    //   358: ifne -> 372
    //   361: aload #7
    //   363: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   366: ldc 'PRESS_Z'
    //   368: iconst_1
    //   369: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   372: aload #7
    //   374: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   377: ldc 'cnt6'
    //   379: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   382: ldc2_w 5.0
    //   385: dcmpl
    //   386: iflt -> 400
    //   389: aload #7
    //   391: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   394: ldc 'PRESS_Z'
    //   396: iconst_0
    //   397: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   400: aload #7
    //   402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   405: ldc 'PRESS_Z'
    //   407: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   410: ifeq -> 604
    //   413: aload #7
    //   415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   418: ldc 'cnt2'
    //   420: aload #7
    //   422: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   425: ldc 'cnt2'
    //   427: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   430: dconst_0
    //   431: invokestatic min : (DD)D
    //   434: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   437: aload #7
    //   439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   442: ldc 'cnt6'
    //   444: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   447: ldc2_w 5.0
    //   450: dcmpg
    //   451: ifge -> 604
    //   454: aload #7
    //   456: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   459: ldc 'cnt6'
    //   461: aload #7
    //   463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   466: ldc 'cnt6'
    //   468: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   471: ldc2_w 0.1
    //   474: dadd
    //   475: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   478: aload #7
    //   480: instanceof net/minecraft/world/entity/player/Player
    //   483: ifeq -> 536
    //   486: aload #7
    //   488: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   491: aconst_null
    //   492: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   495: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   498: dup
    //   499: invokespecial <init> : ()V
    //   502: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   505: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   508: getfield PlayerCursePowerChange : D
    //   511: dconst_1
    //   512: dsub
    //   513: dstore #31
    //   515: aload #7
    //   517: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   520: aconst_null
    //   521: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   524: dload #31
    //   526: aload #7
    //   528: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   533: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   536: aload #7
    //   538: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   541: ldc 'cnt6'
    //   543: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   546: ldc2_w 5.0
    //   549: dcmpl
    //   550: iflt -> 604
    //   553: aload #7
    //   555: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   558: ldc 'cnt6'
    //   560: ldc2_w 5.0
    //   563: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   566: aload_0
    //   567: instanceof net/minecraft/world/level/Level
    //   570: ifeq -> 604
    //   573: aload_0
    //   574: checkcast net/minecraft/world/level/Level
    //   577: astore #31
    //   579: aload #31
    //   581: invokevirtual m_5776_ : ()Z
    //   584: ifne -> 604
    //   587: aload #31
    //   589: aconst_null
    //   590: dload #11
    //   592: dload #13
    //   594: dload #15
    //   596: fconst_0
    //   597: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   600: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   603: pop
    //   604: aload #7
    //   606: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   609: ldc 'cnt6'
    //   611: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   614: ldc2_w 5.0
    //   617: dcmpl
    //   618: iflt -> 631
    //   621: aload_0
    //   622: aload #7
    //   624: dconst_1
    //   625: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   628: goto -> 638
    //   631: aload_0
    //   632: aload #7
    //   634: dconst_0
    //   635: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   638: aload #7
    //   640: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   643: ldc 'cnt2'
    //   645: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   648: dconst_1
    //   649: dcmpl
    //   650: iflt -> 2226
    //   653: aload #7
    //   655: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   658: ldc 'cnt1'
    //   660: aload #7
    //   662: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   665: ldc 'cnt1'
    //   667: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   670: dconst_1
    //   671: dadd
    //   672: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   675: aload #7
    //   677: instanceof net/minecraft/world/entity/LivingEntity
    //   680: ifeq -> 722
    //   683: aload #7
    //   685: checkcast net/minecraft/world/entity/LivingEntity
    //   688: astore #31
    //   690: aload #31
    //   692: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   695: invokevirtual m_5776_ : ()Z
    //   698: ifne -> 722
    //   701: aload #31
    //   703: new net/minecraft/world/effect/MobEffectInstance
    //   706: dup
    //   707: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   710: bipush #10
    //   712: iconst_4
    //   713: iconst_0
    //   714: iconst_0
    //   715: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   718: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   721: pop
    //   722: bipush #10
    //   724: aload #7
    //   726: instanceof net/minecraft/world/entity/LivingEntity
    //   729: ifeq -> 764
    //   732: aload #7
    //   734: checkcast net/minecraft/world/entity/LivingEntity
    //   737: astore #31
    //   739: aload #31
    //   741: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   744: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   747: ifeq -> 764
    //   750: aload #31
    //   752: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   755: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   758: invokevirtual m_19564_ : ()I
    //   761: goto -> 765
    //   764: iconst_0
    //   765: iconst_2
    //   766: imul
    //   767: iadd
    //   768: i2d
    //   769: dstore #27
    //   771: aload #7
    //   773: instanceof net/minecraft/world/entity/Mob
    //   776: ifeq -> 794
    //   779: aload #7
    //   781: checkcast net/minecraft/world/entity/Mob
    //   784: astore #31
    //   786: aload #31
    //   788: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   791: goto -> 795
    //   794: aconst_null
    //   795: instanceof net/minecraft/world/entity/LivingEntity
    //   798: istore #10
    //   800: aload #7
    //   802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   805: ldc 'cnt1'
    //   807: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   810: dconst_1
    //   811: dcmpl
    //   812: ifne -> 839
    //   815: aload #7
    //   817: instanceof net/minecraft/world/entity/LivingEntity
    //   820: ifeq -> 839
    //   823: aload #7
    //   825: checkcast net/minecraft/world/entity/LivingEntity
    //   828: astore #31
    //   830: aload #31
    //   832: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   835: iconst_1
    //   836: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   839: aload #7
    //   841: instanceof net/minecraft/world/entity/Mob
    //   844: ifeq -> 862
    //   847: aload #7
    //   849: checkcast net/minecraft/world/entity/Mob
    //   852: astore #31
    //   854: aload #31
    //   856: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   859: goto -> 863
    //   862: aconst_null
    //   863: instanceof net/minecraft/world/entity/LivingEntity
    //   866: ifeq -> 1000
    //   869: aload #7
    //   871: instanceof net/minecraft/world/entity/Mob
    //   874: ifeq -> 892
    //   877: aload #7
    //   879: checkcast net/minecraft/world/entity/Mob
    //   882: astore #32
    //   884: aload #32
    //   886: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   889: goto -> 893
    //   892: aconst_null
    //   893: invokevirtual m_20185_ : ()D
    //   896: dstore #11
    //   898: aload #7
    //   900: instanceof net/minecraft/world/entity/Mob
    //   903: ifeq -> 921
    //   906: aload #7
    //   908: checkcast net/minecraft/world/entity/Mob
    //   911: astore #33
    //   913: aload #33
    //   915: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   918: goto -> 922
    //   921: aconst_null
    //   922: invokevirtual m_20186_ : ()D
    //   925: aload #7
    //   927: instanceof net/minecraft/world/entity/Mob
    //   930: ifeq -> 948
    //   933: aload #7
    //   935: checkcast net/minecraft/world/entity/Mob
    //   938: astore #32
    //   940: aload #32
    //   942: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   945: goto -> 949
    //   948: aconst_null
    //   949: invokevirtual m_20206_ : ()F
    //   952: f2d
    //   953: ldc2_w 0.5
    //   956: dmul
    //   957: dadd
    //   958: dstore #13
    //   960: aload #7
    //   962: instanceof net/minecraft/world/entity/Mob
    //   965: ifeq -> 983
    //   968: aload #7
    //   970: checkcast net/minecraft/world/entity/Mob
    //   973: astore #32
    //   975: aload #32
    //   977: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   980: goto -> 984
    //   983: aconst_null
    //   984: invokevirtual m_20189_ : ()D
    //   987: dstore #15
    //   989: dload #11
    //   991: dload #13
    //   993: dload #15
    //   995: aload #7
    //   997: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1000: aload #7
    //   1002: invokevirtual m_146908_ : ()F
    //   1005: f2d
    //   1006: dstore #17
    //   1008: aload #7
    //   1010: invokevirtual m_146909_ : ()F
    //   1013: f2d
    //   1014: dstore #19
    //   1016: iload #10
    //   1018: ifeq -> 1201
    //   1021: aload #7
    //   1023: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1026: ldc 'PRESS_Z'
    //   1028: iconst_0
    //   1029: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1032: aload #7
    //   1034: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1037: ldc2_w 8.0
    //   1040: dcmpl
    //   1041: ifle -> 1201
    //   1044: aload #7
    //   1046: instanceof net/minecraft/world/entity/Mob
    //   1049: ifeq -> 1067
    //   1052: aload #7
    //   1054: checkcast net/minecraft/world/entity/Mob
    //   1057: astore #31
    //   1059: aload #31
    //   1061: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1064: goto -> 1068
    //   1067: aconst_null
    //   1068: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1071: ldc 'skill'
    //   1073: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1076: dconst_0
    //   1077: dcmpl
    //   1078: ifeq -> 1190
    //   1081: aload #7
    //   1083: instanceof net/minecraft/world/entity/Mob
    //   1086: ifeq -> 1104
    //   1089: aload #7
    //   1091: checkcast net/minecraft/world/entity/Mob
    //   1094: astore #32
    //   1096: aload #32
    //   1098: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1101: goto -> 1105
    //   1104: aconst_null
    //   1105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1108: ldc 'skill'
    //   1110: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1113: dconst_0
    //   1114: dcmpl
    //   1115: ifeq -> 1153
    //   1118: aload #7
    //   1120: instanceof net/minecraft/world/entity/Mob
    //   1123: ifeq -> 1141
    //   1126: aload #7
    //   1128: checkcast net/minecraft/world/entity/Mob
    //   1131: astore #33
    //   1133: aload #33
    //   1135: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1138: goto -> 1142
    //   1141: aconst_null
    //   1142: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1145: ldc 'attack'
    //   1147: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1150: ifne -> 1190
    //   1153: aload #7
    //   1155: instanceof net/minecraft/world/entity/Mob
    //   1158: ifeq -> 1176
    //   1161: aload #7
    //   1163: checkcast net/minecraft/world/entity/Mob
    //   1166: astore #34
    //   1168: aload #34
    //   1170: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1173: goto -> 1177
    //   1176: aconst_null
    //   1177: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1180: ldc 'Damage'
    //   1182: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1185: dconst_0
    //   1186: dcmpl
    //   1187: ifne -> 1201
    //   1190: aload #7
    //   1192: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1195: ldc 'PRESS_Z'
    //   1197: iconst_1
    //   1198: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1201: aload_0
    //   1202: instanceof net/minecraft/world/level/Level
    //   1205: ifeq -> 1300
    //   1208: aload_0
    //   1209: checkcast net/minecraft/world/level/Level
    //   1212: astore #31
    //   1214: aload #31
    //   1216: invokevirtual m_5776_ : ()Z
    //   1219: ifne -> 1264
    //   1222: aload #31
    //   1224: aconst_null
    //   1225: dload_1
    //   1226: dload_3
    //   1227: dload #5
    //   1229: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1232: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1235: new net/minecraft/resources/ResourceLocation
    //   1238: dup
    //   1239: ldc_w 'entity.fish.swim'
    //   1242: invokespecial <init> : (Ljava/lang/String;)V
    //   1245: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1250: checkcast net/minecraft/sounds/SoundEvent
    //   1253: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1256: fconst_1
    //   1257: fconst_1
    //   1258: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1261: goto -> 1300
    //   1264: aload #31
    //   1266: dload_1
    //   1267: dload_3
    //   1268: dload #5
    //   1270: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1273: new net/minecraft/resources/ResourceLocation
    //   1276: dup
    //   1277: ldc_w 'entity.fish.swim'
    //   1280: invokespecial <init> : (Ljava/lang/String;)V
    //   1283: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1288: checkcast net/minecraft/sounds/SoundEvent
    //   1291: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1294: fconst_1
    //   1295: fconst_1
    //   1296: iconst_0
    //   1297: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1300: iconst_0
    //   1301: istore #31
    //   1303: iload #31
    //   1305: iconst_4
    //   1306: if_icmpge -> 2087
    //   1309: aload #7
    //   1311: astore #32
    //   1313: aload #32
    //   1315: dload #17
    //   1317: ldc2_w 67.5
    //   1320: invokestatic random : ()D
    //   1323: ldc2_w 45.0
    //   1326: dmul
    //   1327: dadd
    //   1328: invokestatic random : ()D
    //   1331: ldc2_w 0.5
    //   1334: dcmpg
    //   1335: ifge -> 1342
    //   1338: iconst_m1
    //   1339: goto -> 1343
    //   1342: iconst_1
    //   1343: i2d
    //   1344: dmul
    //   1345: dadd
    //   1346: d2f
    //   1347: invokevirtual m_146922_ : (F)V
    //   1350: aload #32
    //   1352: dconst_0
    //   1353: invokestatic random : ()D
    //   1356: ldc2_w 67.5
    //   1359: dmul
    //   1360: dsub
    //   1361: d2f
    //   1362: invokevirtual m_146926_ : (F)V
    //   1365: aload #32
    //   1367: aload #32
    //   1369: invokevirtual m_146908_ : ()F
    //   1372: invokevirtual m_5618_ : (F)V
    //   1375: aload #32
    //   1377: aload #32
    //   1379: invokevirtual m_146908_ : ()F
    //   1382: invokevirtual m_5616_ : (F)V
    //   1385: aload #32
    //   1387: aload #32
    //   1389: invokevirtual m_146908_ : ()F
    //   1392: putfield f_19859_ : F
    //   1395: aload #32
    //   1397: aload #32
    //   1399: invokevirtual m_146909_ : ()F
    //   1402: putfield f_19860_ : F
    //   1405: aload #32
    //   1407: instanceof net/minecraft/world/entity/LivingEntity
    //   1410: ifeq -> 1440
    //   1413: aload #32
    //   1415: checkcast net/minecraft/world/entity/LivingEntity
    //   1418: astore #33
    //   1420: aload #33
    //   1422: aload #33
    //   1424: invokevirtual m_146908_ : ()F
    //   1427: putfield f_20884_ : F
    //   1430: aload #33
    //   1432: aload #33
    //   1434: invokevirtual m_146908_ : ()F
    //   1437: putfield f_20886_ : F
    //   1440: aload #7
    //   1442: invokevirtual m_20185_ : ()D
    //   1445: aload #7
    //   1447: invokevirtual m_146908_ : ()F
    //   1450: ldc_w 90.0
    //   1453: fadd
    //   1454: f2d
    //   1455: invokestatic toRadians : (D)D
    //   1458: invokestatic cos : (D)D
    //   1461: aload #7
    //   1463: invokevirtual m_146909_ : ()F
    //   1466: f2d
    //   1467: invokestatic toRadians : (D)D
    //   1470: invokestatic cos : (D)D
    //   1473: dmul
    //   1474: fconst_1
    //   1475: aload #7
    //   1477: invokevirtual m_20205_ : ()F
    //   1480: fadd
    //   1481: f2d
    //   1482: dmul
    //   1483: dadd
    //   1484: dstore #11
    //   1486: aload #7
    //   1488: invokevirtual m_20186_ : ()D
    //   1491: aload #7
    //   1493: invokevirtual m_20206_ : ()F
    //   1496: f2d
    //   1497: ldc2_w 0.5
    //   1500: dmul
    //   1501: dadd
    //   1502: aload #7
    //   1504: invokevirtual m_146909_ : ()F
    //   1507: f2d
    //   1508: invokestatic toRadians : (D)D
    //   1511: invokestatic sin : (D)D
    //   1514: ldc2_w -1.0
    //   1517: dmul
    //   1518: fconst_1
    //   1519: aload #7
    //   1521: invokevirtual m_20205_ : ()F
    //   1524: fadd
    //   1525: f2d
    //   1526: dmul
    //   1527: dadd
    //   1528: dstore #13
    //   1530: aload #7
    //   1532: invokevirtual m_20189_ : ()D
    //   1535: aload #7
    //   1537: invokevirtual m_146908_ : ()F
    //   1540: ldc_w 90.0
    //   1543: fadd
    //   1544: f2d
    //   1545: invokestatic toRadians : (D)D
    //   1548: invokestatic sin : (D)D
    //   1551: aload #7
    //   1553: invokevirtual m_146909_ : ()F
    //   1556: f2d
    //   1557: invokestatic toRadians : (D)D
    //   1560: invokestatic cos : (D)D
    //   1563: dmul
    //   1564: fconst_1
    //   1565: aload #7
    //   1567: invokevirtual m_20205_ : ()F
    //   1570: fadd
    //   1571: f2d
    //   1572: dmul
    //   1573: dadd
    //   1574: dstore #15
    //   1576: aload #7
    //   1578: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1581: ldc_w 'x_power'
    //   1584: aload #7
    //   1586: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1589: getfield f_82479_ : D
    //   1592: ldc2_w 3.0
    //   1595: dmul
    //   1596: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1599: aload #7
    //   1601: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1604: ldc_w 'y_power'
    //   1607: aload #7
    //   1609: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1612: getfield f_82480_ : D
    //   1615: ldc2_w 3.0
    //   1618: dmul
    //   1619: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1622: aload #7
    //   1624: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1627: ldc_w 'z_power'
    //   1630: aload #7
    //   1632: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1635: getfield f_82481_ : D
    //   1638: ldc2_w 3.0
    //   1641: dmul
    //   1642: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1645: aload_0
    //   1646: instanceof net/minecraft/server/level/ServerLevel
    //   1649: ifeq -> 2081
    //   1652: aload_0
    //   1653: checkcast net/minecraft/server/level/ServerLevel
    //   1656: astore #32
    //   1658: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.SEA_SERPENT_MINI : Lnet/minecraftforge/registries/RegistryObject;
    //   1661: invokevirtual get : ()Ljava/lang/Object;
    //   1664: checkcast net/minecraft/world/entity/EntityType
    //   1667: aload #32
    //   1669: aconst_null
    //   1670: aconst_null
    //   1671: dload #11
    //   1673: dload #13
    //   1675: dload #15
    //   1677: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1680: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1683: iconst_0
    //   1684: iconst_0
    //   1685: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1688: astore #33
    //   1690: aload #33
    //   1692: ifnull -> 2081
    //   1695: aload #33
    //   1697: aload_0
    //   1698: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1703: invokeinterface m_188501_ : ()F
    //   1708: ldc_w 360.0
    //   1711: fmul
    //   1712: invokevirtual m_146922_ : (F)V
    //   1715: aload #7
    //   1717: aload #33
    //   1719: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1722: aload #33
    //   1724: astore #34
    //   1726: aload #34
    //   1728: aload #7
    //   1730: invokevirtual m_146908_ : ()F
    //   1733: invokevirtual m_146922_ : (F)V
    //   1736: aload #34
    //   1738: aload #7
    //   1740: invokevirtual m_146909_ : ()F
    //   1743: invokevirtual m_146926_ : (F)V
    //   1746: aload #34
    //   1748: aload #34
    //   1750: invokevirtual m_146908_ : ()F
    //   1753: invokevirtual m_5618_ : (F)V
    //   1756: aload #34
    //   1758: aload #34
    //   1760: invokevirtual m_146908_ : ()F
    //   1763: invokevirtual m_5616_ : (F)V
    //   1766: aload #34
    //   1768: aload #34
    //   1770: invokevirtual m_146908_ : ()F
    //   1773: putfield f_19859_ : F
    //   1776: aload #34
    //   1778: aload #34
    //   1780: invokevirtual m_146909_ : ()F
    //   1783: putfield f_19860_ : F
    //   1786: aload #34
    //   1788: instanceof net/minecraft/world/entity/LivingEntity
    //   1791: ifeq -> 1821
    //   1794: aload #34
    //   1796: checkcast net/minecraft/world/entity/LivingEntity
    //   1799: astore #35
    //   1801: aload #35
    //   1803: aload #35
    //   1805: invokevirtual m_146908_ : ()F
    //   1808: putfield f_20884_ : F
    //   1811: aload #35
    //   1813: aload #35
    //   1815: invokevirtual m_146908_ : ()F
    //   1818: putfield f_20886_ : F
    //   1821: aload #33
    //   1823: instanceof net/minecraft/world/entity/LivingEntity
    //   1826: ifeq -> 1863
    //   1829: aload #33
    //   1831: checkcast net/minecraft/world/entity/LivingEntity
    //   1834: astore #34
    //   1836: aload #34
    //   1838: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1841: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1844: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1847: ifeq -> 1863
    //   1850: aload #34
    //   1852: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1855: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1858: dload #27
    //   1860: invokevirtual m_22100_ : (D)V
    //   1863: aload #33
    //   1865: instanceof net/minecraft/world/entity/LivingEntity
    //   1868: ifeq -> 1886
    //   1871: aload #33
    //   1873: checkcast net/minecraft/world/entity/LivingEntity
    //   1876: astore #34
    //   1878: aload #34
    //   1880: dload #27
    //   1882: d2f
    //   1883: invokevirtual m_21153_ : (F)V
    //   1886: aload #33
    //   1888: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1891: ldc_w 'movement'
    //   1894: dconst_1
    //   1895: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1898: aload #33
    //   1900: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1903: ldc_w 'x_power'
    //   1906: aload #7
    //   1908: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1911: ldc_w 'x_power'
    //   1914: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1917: dconst_1
    //   1918: dmul
    //   1919: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1922: aload #33
    //   1924: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1927: ldc_w 'y_power'
    //   1930: aload #7
    //   1932: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1935: ldc_w 'y_power'
    //   1938: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1941: dconst_1
    //   1942: dmul
    //   1943: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1946: aload #33
    //   1948: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1951: ldc_w 'z_power'
    //   1954: aload #7
    //   1956: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1959: ldc_w 'z_power'
    //   1962: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1965: dconst_1
    //   1966: dmul
    //   1967: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1970: aload #33
    //   1972: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1975: ldc 'cnt1'
    //   1977: invokestatic random : ()D
    //   1980: ldc2_w -30.0
    //   1983: dmul
    //   1984: invokestatic round : (D)J
    //   1987: l2d
    //   1988: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1991: aload #33
    //   1993: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1996: ldc 'cnt6'
    //   1998: aload #7
    //   2000: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2003: ldc_w 'cn1'
    //   2006: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2009: ldc2_w 0.05
    //   2012: dmul
    //   2013: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2016: aload #33
    //   2018: new net/minecraft/world/phys/Vec3
    //   2021: dup
    //   2022: aload #33
    //   2024: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2027: ldc_w 'x_power'
    //   2030: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2033: aload #33
    //   2035: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2038: ldc_w 'y_power'
    //   2041: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2044: aload #33
    //   2046: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2049: ldc_w 'z_power'
    //   2052: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2055: invokespecial <init> : (DDD)V
    //   2058: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2061: aload #33
    //   2063: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2066: ldc_w 'speed'
    //   2069: dconst_1
    //   2070: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2073: aload #32
    //   2075: aload #33
    //   2077: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2080: pop
    //   2081: iinc #31, 1
    //   2084: goto -> 1303
    //   2087: aload #7
    //   2089: astore #31
    //   2091: aload #31
    //   2093: dload #17
    //   2095: d2f
    //   2096: invokevirtual m_146922_ : (F)V
    //   2099: aload #31
    //   2101: dload #19
    //   2103: d2f
    //   2104: invokevirtual m_146926_ : (F)V
    //   2107: aload #31
    //   2109: aload #31
    //   2111: invokevirtual m_146908_ : ()F
    //   2114: invokevirtual m_5618_ : (F)V
    //   2117: aload #31
    //   2119: aload #31
    //   2121: invokevirtual m_146908_ : ()F
    //   2124: invokevirtual m_5616_ : (F)V
    //   2127: aload #31
    //   2129: aload #31
    //   2131: invokevirtual m_146908_ : ()F
    //   2134: putfield f_19859_ : F
    //   2137: aload #31
    //   2139: aload #31
    //   2141: invokevirtual m_146909_ : ()F
    //   2144: putfield f_19860_ : F
    //   2147: aload #31
    //   2149: instanceof net/minecraft/world/entity/LivingEntity
    //   2152: ifeq -> 2182
    //   2155: aload #31
    //   2157: checkcast net/minecraft/world/entity/LivingEntity
    //   2160: astore #32
    //   2162: aload #32
    //   2164: aload #32
    //   2166: invokevirtual m_146908_ : ()F
    //   2169: putfield f_20884_ : F
    //   2172: aload #32
    //   2174: aload #32
    //   2176: invokevirtual m_146908_ : ()F
    //   2179: putfield f_20886_ : F
    //   2182: aload #7
    //   2184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2187: ldc 'cnt1'
    //   2189: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2192: ldc2_w 6.0
    //   2195: dload #29
    //   2197: dmul
    //   2198: dcmpl
    //   2199: ifle -> 2213
    //   2202: aload #7
    //   2204: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2207: ldc 'skill'
    //   2209: dconst_0
    //   2210: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2213: aload #7
    //   2215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2218: ldc 'Damage'
    //   2220: ldc2_w 0.1
    //   2223: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2226: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 5
    //   #30	-> 6
    //   #31	-> 9
    //   #32	-> 12
    //   #33	-> 15
    //   #34	-> 18
    //   #35	-> 21
    //   #36	-> 24
    //   #37	-> 27
    //   #38	-> 30
    //   #39	-> 33
    //   #40	-> 36
    //   #41	-> 39
    //   #42	-> 42
    //   #43	-> 45
    //   #44	-> 67
    //   #45	-> 85
    //   #46	-> 100
    //   #47	-> 126
    //   #48	-> 162
    //   #49	-> 192
    //   #50	-> 203
    //   #51	-> 215
    //   #52	-> 252
    //   #53	-> 289
    //   #54	-> 324
    //   #55	-> 361
    //   #58	-> 372
    //   #59	-> 389
    //   #62	-> 400
    //   #63	-> 413
    //   #64	-> 437
    //   #65	-> 454
    //   #66	-> 478
    //   #68	-> 486
    //   #69	-> 515
    //   #75	-> 536
    //   #76	-> 553
    //   #77	-> 566
    //   #78	-> 587
    //   #82	-> 604
    //   #83	-> 621
    //   #85	-> 631
    //   #88	-> 638
    //   #89	-> 653
    //   #90	-> 675
    //   #91	-> 701
    //   #92	-> 722
    //   #93	-> 771
    //   #94	-> 800
    //   #95	-> 815
    //   #96	-> 830
    //   #98	-> 839
    //   #99	-> 869
    //   #100	-> 898
    //   #101	-> 960
    //   #102	-> 989
    //   #104	-> 1000
    //   #105	-> 1008
    //   #106	-> 1016
    //   #107	-> 1021
    //   #108	-> 1032
    //   #109	-> 1044
    //   #110	-> 1081
    //   #111	-> 1118
    //   #112	-> 1153
    //   #113	-> 1190
    //   #117	-> 1201
    //   #118	-> 1214
    //   #119	-> 1222
    //   #121	-> 1264
    //   #124	-> 1300
    //   #126	-> 1309
    //   #127	-> 1313
    //   #128	-> 1350
    //   #129	-> 1365
    //   #130	-> 1375
    //   #131	-> 1385
    //   #132	-> 1395
    //   #133	-> 1405
    //   #134	-> 1420
    //   #135	-> 1430
    //   #138	-> 1440
    //   #139	-> 1486
    //   #140	-> 1530
    //   #141	-> 1576
    //   #142	-> 1599
    //   #143	-> 1622
    //   #144	-> 1645
    //   #145	-> 1658
    //   #146	-> 1690
    //   #147	-> 1695
    //   #148	-> 1715
    //   #150	-> 1722
    //   #151	-> 1726
    //   #152	-> 1736
    //   #153	-> 1746
    //   #154	-> 1756
    //   #155	-> 1766
    //   #156	-> 1776
    //   #157	-> 1786
    //   #158	-> 1801
    //   #159	-> 1811
    //   #162	-> 1821
    //   #163	-> 1850
    //   #164	-> 1863
    //   #165	-> 1878
    //   #166	-> 1886
    //   #167	-> 1898
    //   #168	-> 1922
    //   #169	-> 1946
    //   #170	-> 1970
    //   #171	-> 1991
    //   #172	-> 2016
    //   #173	-> 2061
    //   #174	-> 2073
    //   #124	-> 2081
    //   #179	-> 2087
    //   #180	-> 2091
    //   #181	-> 2099
    //   #182	-> 2107
    //   #183	-> 2117
    //   #184	-> 2127
    //   #185	-> 2137
    //   #186	-> 2147
    //   #187	-> 2162
    //   #188	-> 2172
    //   #191	-> 2182
    //   #192	-> 2202
    //   #194	-> 2213
    //   #196	-> 2226
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   115	47	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   177	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   230	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   267	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   304	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   339	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   515	21	31	_setval	D
    //   579	25	31	_level	Lnet/minecraft/world/level/Level;
    //   690	32	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   739	25	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   786	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   830	9	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   854	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   884	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   913	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   940	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   975	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1059	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1096	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1133	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1168	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1214	86	31	_level	Lnet/minecraft/world/level/Level;
    //   1420	20	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1313	127	32	_ent	Lnet/minecraft/world/entity/Entity;
    //   1801	20	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1726	95	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   1836	27	34	_livingEntity88	Lnet/minecraft/world/entity/LivingEntity;
    //   1878	8	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1690	391	33	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1658	423	32	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1303	784	31	index0	I
    //   2162	20	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2091	91	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2227	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2227	1	x	D
    //   0	2227	3	y	D
    //   0	2227	5	z	D
    //   0	2227	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2218	8	logic_a	Z
    //   12	2215	9	pitch	Z
    //   15	2212	10	target	Z
    //   18	2209	11	x_pos	D
    //   21	2206	13	y_pos	D
    //   24	2203	15	z_pos	D
    //   27	2200	17	yaw	D
    //   30	2197	19	picth	D
    //   33	2194	21	yaw2	D
    //   36	2191	23	pitch2	D
    //   39	2188	25	damage	D
    //   42	2185	27	HP	D
    //   45	2182	29	CNT6	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DagonFish1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */