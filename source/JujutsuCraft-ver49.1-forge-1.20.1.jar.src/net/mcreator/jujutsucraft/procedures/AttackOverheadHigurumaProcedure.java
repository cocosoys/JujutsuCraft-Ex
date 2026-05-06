package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AttackOverheadHigurumaProcedure {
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
    //   42: dconst_0
    //   43: dstore #32
    //   45: iconst_0
    //   46: istore #34
    //   48: aload #7
    //   50: instanceof net/minecraft/world/entity/LivingEntity
    //   53: ifeq -> 110
    //   56: aload #7
    //   58: checkcast net/minecraft/world/entity/LivingEntity
    //   61: astore #35
    //   63: aload #35
    //   65: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   68: invokevirtual m_5776_ : ()Z
    //   71: ifne -> 110
    //   74: aload #35
    //   76: new net/minecraft/world/effect/MobEffectInstance
    //   79: dup
    //   80: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   83: invokevirtual get : ()Ljava/lang/Object;
    //   86: checkcast net/minecraft/world/effect/MobEffect
    //   89: aload #7
    //   91: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   94: ldc 'COOLDOWN_TICKS'
    //   96: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   99: d2i
    //   100: iconst_0
    //   101: iconst_0
    //   102: iconst_0
    //   103: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   106: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   109: pop
    //   110: aload #7
    //   112: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   115: ldc 'cnt2'
    //   117: aload #7
    //   119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   122: ldc 'cnt2'
    //   124: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   127: dconst_1
    //   128: dadd
    //   129: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   132: aload #7
    //   134: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   137: dstore #12
    //   139: dconst_1
    //   140: aload #7
    //   142: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   145: ldc 'cnt6'
    //   147: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   150: aload #7
    //   152: instanceof net/minecraft/world/entity/LivingEntity
    //   155: ifeq -> 188
    //   158: aload #7
    //   160: checkcast net/minecraft/world/entity/LivingEntity
    //   163: astore #35
    //   165: aload #35
    //   167: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   170: invokevirtual get : ()Ljava/lang/Object;
    //   173: checkcast net/minecraft/world/effect/MobEffect
    //   176: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   179: ifeq -> 188
    //   182: ldc2_w 0.3
    //   185: goto -> 191
    //   188: ldc2_w 0.2
    //   191: dmul
    //   192: dadd
    //   193: dstore #20
    //   195: aload #7
    //   197: invokevirtual m_20185_ : ()D
    //   200: dstore #14
    //   202: aload #7
    //   204: invokevirtual m_20186_ : ()D
    //   207: aload #7
    //   209: invokevirtual m_20206_ : ()F
    //   212: f2d
    //   213: ldc2_w 0.5
    //   216: dmul
    //   217: dadd
    //   218: dstore #28
    //   220: aload #7
    //   222: invokevirtual m_20189_ : ()D
    //   225: dstore #16
    //   227: aload #7
    //   229: fconst_0
    //   230: putfield f_19789_ : F
    //   233: aload #7
    //   235: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   238: ldc 'cnt1'
    //   240: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   243: dconst_0
    //   244: dcmpl
    //   245: ifne -> 2355
    //   248: aload #7
    //   250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   253: ldc 'cnt3'
    //   255: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   258: dconst_0
    //   259: dcmpl
    //   260: ifne -> 1120
    //   263: aload #7
    //   265: instanceof net/minecraft/world/entity/LivingEntity
    //   268: ifeq -> 309
    //   271: aload #7
    //   273: checkcast net/minecraft/world/entity/LivingEntity
    //   276: astore #35
    //   278: aload #35
    //   280: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   283: invokevirtual m_5776_ : ()Z
    //   286: ifne -> 309
    //   289: aload #35
    //   291: new net/minecraft/world/effect/MobEffectInstance
    //   294: dup
    //   295: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   298: iconst_5
    //   299: iconst_4
    //   300: iconst_0
    //   301: iconst_0
    //   302: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   305: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   308: pop
    //   309: aload #7
    //   311: instanceof net/minecraft/world/entity/Mob
    //   314: ifeq -> 332
    //   317: aload #7
    //   319: checkcast net/minecraft/world/entity/Mob
    //   322: astore #35
    //   324: aload #35
    //   326: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   329: goto -> 333
    //   332: aconst_null
    //   333: instanceof net/minecraft/world/entity/LivingEntity
    //   336: ifeq -> 475
    //   339: aload #7
    //   341: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   344: ldc 'PRESS_Z'
    //   346: iconst_0
    //   347: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   350: aload #7
    //   352: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   355: dstore #8
    //   357: dload #8
    //   359: dconst_1
    //   360: dcmpl
    //   361: ifle -> 421
    //   364: dload #8
    //   366: ldc2_w 4.0
    //   369: dcmpg
    //   370: ifge -> 421
    //   373: aload #7
    //   375: instanceof net/minecraft/world/entity/Mob
    //   378: ifeq -> 396
    //   381: aload #7
    //   383: checkcast net/minecraft/world/entity/Mob
    //   386: astore #36
    //   388: aload #36
    //   390: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   393: goto -> 397
    //   396: aconst_null
    //   397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   400: ldc 'skill'
    //   402: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   405: dconst_0
    //   406: dcmpl
    //   407: ifne -> 421
    //   410: aload #7
    //   412: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   415: ldc 'PRESS_Z'
    //   417: iconst_1
    //   418: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   421: aload #7
    //   423: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   426: ldc 'cnt6'
    //   428: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   431: ldc2_w 5.0
    //   434: dcmpl
    //   435: iflt -> 449
    //   438: aload #7
    //   440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   443: ldc 'PRESS_Z'
    //   445: iconst_0
    //   446: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   449: aload #7
    //   451: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   454: ldc 'cnt5'
    //   456: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   459: dconst_0
    //   460: dcmpl
    //   461: ifle -> 475
    //   464: aload #7
    //   466: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   469: ldc 'PRESS_Z'
    //   471: iconst_0
    //   472: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   475: aload #7
    //   477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   480: ldc 'cnt6'
    //   482: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   485: ldc2_w 5.0
    //   488: dcmpg
    //   489: ifge -> 593
    //   492: aload #7
    //   494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   497: ldc 'cnt6'
    //   499: aload #7
    //   501: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   504: ldc 'cnt6'
    //   506: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   509: ldc2_w 0.125
    //   512: dadd
    //   513: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   516: aload #7
    //   518: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   521: ldc 'cnt6'
    //   523: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   526: ldc2_w 5.0
    //   529: dcmpl
    //   530: iflt -> 593
    //   533: aload #7
    //   535: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   538: ldc 'cnt6'
    //   540: ldc2_w 5.0
    //   543: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   546: aload_0
    //   547: instanceof net/minecraft/world/level/Level
    //   550: ifeq -> 593
    //   553: aload_0
    //   554: checkcast net/minecraft/world/level/Level
    //   557: astore #35
    //   559: aload #35
    //   561: invokevirtual m_5776_ : ()Z
    //   564: ifne -> 593
    //   567: aload #35
    //   569: aconst_null
    //   570: dload_1
    //   571: dload_3
    //   572: aload #7
    //   574: invokevirtual m_20206_ : ()F
    //   577: f2d
    //   578: ldc2_w 0.5
    //   581: dmul
    //   582: dadd
    //   583: dload #5
    //   585: fconst_0
    //   586: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   589: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   592: pop
    //   593: aload #7
    //   595: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   598: ldc 'cnt6'
    //   600: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   603: ldc2_w 5.0
    //   606: dcmpl
    //   607: iflt -> 622
    //   610: aload_0
    //   611: aload #7
    //   613: ldc2_w 10.0
    //   616: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   619: goto -> 629
    //   622: aload_0
    //   623: aload #7
    //   625: dconst_0
    //   626: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   629: aload #7
    //   631: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   634: ldc 'PRESS_Z'
    //   636: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   639: ifne -> 1098
    //   642: aload #7
    //   644: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   647: ldc 'cnt2'
    //   649: dconst_0
    //   650: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   653: aload #7
    //   655: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   658: ldc 'cnt3'
    //   660: dconst_1
    //   661: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   664: aload #7
    //   666: instanceof net/minecraft/world/entity/Mob
    //   669: ifeq -> 687
    //   672: aload #7
    //   674: checkcast net/minecraft/world/entity/Mob
    //   677: astore #35
    //   679: aload #35
    //   681: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   684: goto -> 688
    //   687: aconst_null
    //   688: instanceof net/minecraft/world/entity/LivingEntity
    //   691: ifeq -> 780
    //   694: aload #7
    //   696: instanceof net/minecraft/world/entity/Mob
    //   699: ifeq -> 717
    //   702: aload #7
    //   704: checkcast net/minecraft/world/entity/Mob
    //   707: astore #36
    //   709: aload #36
    //   711: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   714: goto -> 718
    //   717: aconst_null
    //   718: invokevirtual m_20185_ : ()D
    //   721: aload #7
    //   723: instanceof net/minecraft/world/entity/Mob
    //   726: ifeq -> 744
    //   729: aload #7
    //   731: checkcast net/minecraft/world/entity/Mob
    //   734: astore #36
    //   736: aload #36
    //   738: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   741: goto -> 745
    //   744: aconst_null
    //   745: invokevirtual m_20186_ : ()D
    //   748: aload #7
    //   750: instanceof net/minecraft/world/entity/Mob
    //   753: ifeq -> 771
    //   756: aload #7
    //   758: checkcast net/minecraft/world/entity/Mob
    //   761: astore #36
    //   763: aload #36
    //   765: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   768: goto -> 772
    //   771: aconst_null
    //   772: invokevirtual m_20189_ : ()D
    //   775: aload #7
    //   777: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   780: aload #7
    //   782: invokevirtual m_146908_ : ()F
    //   785: f2d
    //   786: dstore #18
    //   788: aload #7
    //   790: invokevirtual m_146909_ : ()F
    //   793: f2d
    //   794: dstore #30
    //   796: aload #7
    //   798: astore #35
    //   800: aload #35
    //   802: dload #18
    //   804: d2f
    //   805: invokevirtual m_146922_ : (F)V
    //   808: aload #35
    //   810: dload #30
    //   812: ldc2_w 90.0
    //   815: invokestatic max : (DD)D
    //   818: d2f
    //   819: invokevirtual m_146926_ : (F)V
    //   822: aload #35
    //   824: aload #35
    //   826: invokevirtual m_146908_ : ()F
    //   829: invokevirtual m_5618_ : (F)V
    //   832: aload #35
    //   834: aload #35
    //   836: invokevirtual m_146908_ : ()F
    //   839: invokevirtual m_5616_ : (F)V
    //   842: aload #35
    //   844: aload #35
    //   846: invokevirtual m_146908_ : ()F
    //   849: putfield f_19859_ : F
    //   852: aload #35
    //   854: aload #35
    //   856: invokevirtual m_146909_ : ()F
    //   859: putfield f_19860_ : F
    //   862: aload #35
    //   864: instanceof net/minecraft/world/entity/LivingEntity
    //   867: ifeq -> 897
    //   870: aload #35
    //   872: checkcast net/minecraft/world/entity/LivingEntity
    //   875: astore #36
    //   877: aload #36
    //   879: aload #36
    //   881: invokevirtual m_146908_ : ()F
    //   884: putfield f_20884_ : F
    //   887: aload #36
    //   889: aload #36
    //   891: invokevirtual m_146908_ : ()F
    //   894: putfield f_20886_ : F
    //   897: aload #7
    //   899: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   902: ldc 'canFly'
    //   904: iconst_1
    //   905: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   908: aload #7
    //   910: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   913: ldc 'x_power'
    //   915: aload #7
    //   917: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   920: getfield f_82479_ : D
    //   923: ldc2_w 3.0
    //   926: dmul
    //   927: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   930: aload #7
    //   932: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   935: ldc 'y_power'
    //   937: aload #7
    //   939: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   942: getfield f_82480_ : D
    //   945: ldc2_w 3.0
    //   948: dmul
    //   949: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   952: aload #7
    //   954: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   957: ldc 'z_power'
    //   959: aload #7
    //   961: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   964: getfield f_82481_ : D
    //   967: ldc2_w 3.0
    //   970: dmul
    //   971: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   974: aload #7
    //   976: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   979: aload #7
    //   981: astore #35
    //   983: aload #35
    //   985: dload #18
    //   987: d2f
    //   988: invokevirtual m_146922_ : (F)V
    //   991: aload #35
    //   993: dload #30
    //   995: d2f
    //   996: invokevirtual m_146926_ : (F)V
    //   999: aload #35
    //   1001: aload #35
    //   1003: invokevirtual m_146908_ : ()F
    //   1006: invokevirtual m_5618_ : (F)V
    //   1009: aload #35
    //   1011: aload #35
    //   1013: invokevirtual m_146908_ : ()F
    //   1016: invokevirtual m_5616_ : (F)V
    //   1019: aload #35
    //   1021: aload #35
    //   1023: invokevirtual m_146908_ : ()F
    //   1026: putfield f_19859_ : F
    //   1029: aload #35
    //   1031: aload #35
    //   1033: invokevirtual m_146909_ : ()F
    //   1036: putfield f_19860_ : F
    //   1039: aload #35
    //   1041: instanceof net/minecraft/world/entity/LivingEntity
    //   1044: ifeq -> 1074
    //   1047: aload #35
    //   1049: checkcast net/minecraft/world/entity/LivingEntity
    //   1052: astore #36
    //   1054: aload #36
    //   1056: aload #36
    //   1058: invokevirtual m_146908_ : ()F
    //   1061: putfield f_20884_ : F
    //   1064: aload #36
    //   1066: aload #36
    //   1068: invokevirtual m_146908_ : ()F
    //   1071: putfield f_20886_ : F
    //   1074: aload #7
    //   1076: instanceof net/minecraft/world/entity/LivingEntity
    //   1079: ifeq -> 1098
    //   1082: aload #7
    //   1084: checkcast net/minecraft/world/entity/LivingEntity
    //   1087: astore #35
    //   1089: aload #35
    //   1091: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1094: iconst_1
    //   1095: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1098: aload #7
    //   1100: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1103: ldc_w 'Damage'
    //   1106: ldc2_w 4.0
    //   1109: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1112: aload #7
    //   1114: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1117: goto -> 2355
    //   1120: aload #7
    //   1122: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1125: ldc_w 'cnt4'
    //   1128: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1131: dconst_0
    //   1132: dcmpl
    //   1133: ifeq -> 1158
    //   1136: aload #7
    //   1138: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   1141: ifeq -> 1274
    //   1144: aload #7
    //   1146: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Ljava/lang/String;
    //   1149: ldc_w 'empty'
    //   1152: invokevirtual equals : (Ljava/lang/Object;)Z
    //   1155: ifeq -> 1274
    //   1158: aload #7
    //   1160: instanceof net/minecraft/world/entity/LivingEntity
    //   1163: ifeq -> 1213
    //   1166: aload #7
    //   1168: checkcast net/minecraft/world/entity/LivingEntity
    //   1171: astore #35
    //   1173: aload #35
    //   1175: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1178: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1181: invokevirtual get : ()Ljava/lang/Object;
    //   1184: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1187: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1190: ifeq -> 1213
    //   1193: aload #35
    //   1195: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1198: invokevirtual get : ()Ljava/lang/Object;
    //   1201: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1204: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1207: ldc2_w -8.0
    //   1210: invokevirtual m_22100_ : (D)V
    //   1213: aload #7
    //   1215: instanceof net/minecraft/world/entity/LivingEntity
    //   1218: ifeq -> 1268
    //   1221: aload #7
    //   1223: checkcast net/minecraft/world/entity/LivingEntity
    //   1226: astore #35
    //   1228: aload #35
    //   1230: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1233: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1236: invokevirtual get : ()Ljava/lang/Object;
    //   1239: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1242: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1245: ifeq -> 1268
    //   1248: aload #35
    //   1250: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1253: invokevirtual get : ()Ljava/lang/Object;
    //   1256: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1259: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1262: ldc2_w 2.0
    //   1265: invokevirtual m_22100_ : (D)V
    //   1268: aload_0
    //   1269: aload #7
    //   1271: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1274: aload #7
    //   1276: new net/minecraft/world/phys/Vec3
    //   1279: dup
    //   1280: aload #7
    //   1282: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1285: ldc 'x_power'
    //   1287: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1290: ldc2_w 2.0
    //   1293: dmul
    //   1294: aload #7
    //   1296: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1299: ldc 'y_power'
    //   1301: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1304: ldc2_w 2.0
    //   1307: dmul
    //   1308: aload #7
    //   1310: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1313: ldc 'z_power'
    //   1315: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1318: ldc2_w 2.0
    //   1321: dmul
    //   1322: invokespecial <init> : (DDD)V
    //   1325: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1328: aload #7
    //   1330: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1333: invokevirtual m_7096_ : ()D
    //   1336: dstore #26
    //   1338: aload #7
    //   1340: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1343: invokevirtual m_7098_ : ()D
    //   1346: dstore #22
    //   1348: aload #7
    //   1350: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1353: invokevirtual m_7094_ : ()D
    //   1356: dstore #24
    //   1358: dload #26
    //   1360: dload #26
    //   1362: dmul
    //   1363: dload #22
    //   1365: dload #22
    //   1367: dmul
    //   1368: dadd
    //   1369: dload #24
    //   1371: dload #24
    //   1373: dmul
    //   1374: dadd
    //   1375: invokestatic sqrt : (D)D
    //   1378: dstore #8
    //   1380: dload #8
    //   1382: dconst_0
    //   1383: dcmpl
    //   1384: ifeq -> 1408
    //   1387: dload #26
    //   1389: dload #8
    //   1391: ddiv
    //   1392: dstore #26
    //   1394: dload #22
    //   1396: dload #8
    //   1398: ddiv
    //   1399: dstore #22
    //   1401: dload #24
    //   1403: dload #8
    //   1405: ddiv
    //   1406: dstore #24
    //   1408: aload #7
    //   1410: invokevirtual m_20185_ : ()D
    //   1413: dstore #14
    //   1415: aload #7
    //   1417: invokevirtual m_20186_ : ()D
    //   1420: aload #7
    //   1422: invokevirtual m_20206_ : ()F
    //   1425: f2d
    //   1426: ldc2_w 0.5
    //   1429: dmul
    //   1430: dadd
    //   1431: dstore #28
    //   1433: aload #7
    //   1435: invokevirtual m_20189_ : ()D
    //   1438: dstore #16
    //   1440: aload #7
    //   1442: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1445: ldc_w 'x_knockback'
    //   1448: aload #7
    //   1450: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1453: invokevirtual m_7096_ : ()D
    //   1456: ldc2_w 1.1
    //   1459: dmul
    //   1460: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1463: aload #7
    //   1465: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1468: ldc_w 'y_knockback'
    //   1471: aload #7
    //   1473: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1476: invokevirtual m_7098_ : ()D
    //   1479: ldc2_w 1.1
    //   1482: dmul
    //   1483: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1486: aload #7
    //   1488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1491: ldc_w 'z_knockback'
    //   1494: aload #7
    //   1496: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1499: invokevirtual m_7094_ : ()D
    //   1502: ldc2_w 1.1
    //   1505: dmul
    //   1506: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1509: iconst_0
    //   1510: istore #34
    //   1512: iconst_0
    //   1513: istore #35
    //   1515: iload #35
    //   1517: dload #8
    //   1519: dconst_1
    //   1520: invokestatic max : (DD)D
    //   1523: d2i
    //   1524: if_icmpge -> 1842
    //   1527: aload #7
    //   1529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1532: ldc_w 'Damage'
    //   1535: ldc2_w 9.0
    //   1538: dload #20
    //   1540: dmul
    //   1541: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1544: aload #7
    //   1546: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1549: ldc_w 'Range'
    //   1552: ldc2_w 3.0
    //   1555: dload #12
    //   1557: dmul
    //   1558: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1561: aload #7
    //   1563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1566: ldc_w 'knockback'
    //   1569: ldc2_w 0.6
    //   1572: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1575: aload #7
    //   1577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1580: ldc_w 'effect'
    //   1583: ldc2_w 5.0
    //   1586: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1589: aload #7
    //   1591: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1594: ldc_w 'projectile_type'
    //   1597: dconst_1
    //   1598: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1601: aload #7
    //   1603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1606: ldc_w 'attack'
    //   1609: iconst_1
    //   1610: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1613: aload_0
    //   1614: dload #14
    //   1616: dload #28
    //   1618: dload #16
    //   1620: aload #7
    //   1622: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1625: new net/minecraft/world/phys/Vec3
    //   1628: dup
    //   1629: dload #14
    //   1631: dload #28
    //   1633: dload #16
    //   1635: invokespecial <init> : (DDD)V
    //   1638: astore #36
    //   1640: aload_0
    //   1641: ldc net/minecraft/world/entity/Entity
    //   1643: new net/minecraft/world/phys/AABB
    //   1646: dup
    //   1647: aload #36
    //   1649: aload #36
    //   1651: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1654: aload #7
    //   1656: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1659: ldc_w 'Range'
    //   1662: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1665: ldc2_w 2.0
    //   1668: ddiv
    //   1669: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1672: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1677: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1682: astore #37
    //   1684: aload #37
    //   1686: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1691: astore #38
    //   1693: aload #38
    //   1695: invokeinterface hasNext : ()Z
    //   1700: ifeq -> 1785
    //   1703: aload #38
    //   1705: invokeinterface next : ()Ljava/lang/Object;
    //   1710: checkcast net/minecraft/world/entity/Entity
    //   1713: astore #39
    //   1715: aload #7
    //   1717: aload #39
    //   1719: if_acmpeq -> 1782
    //   1722: aload #39
    //   1724: instanceof net/minecraft/world/entity/LivingEntity
    //   1727: ifeq -> 1782
    //   1730: aload #39
    //   1732: invokevirtual m_6084_ : ()Z
    //   1735: ifeq -> 1782
    //   1738: aload #39
    //   1740: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1743: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1746: new net/minecraft/resources/ResourceLocation
    //   1749: dup
    //   1750: ldc_w 'forge:ranged_ammo'
    //   1753: invokespecial <init> : (Ljava/lang/String;)V
    //   1756: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1759: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1762: ifne -> 1782
    //   1765: aload_0
    //   1766: aload #7
    //   1768: aload #39
    //   1770: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1773: ifeq -> 1782
    //   1776: iconst_1
    //   1777: istore #34
    //   1779: goto -> 1785
    //   1782: goto -> 1693
    //   1785: iload #34
    //   1787: ifeq -> 1815
    //   1790: aload #7
    //   1792: new net/minecraft/world/phys/Vec3
    //   1795: dup
    //   1796: dconst_0
    //   1797: aload #7
    //   1799: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1802: invokevirtual m_7098_ : ()D
    //   1805: dconst_0
    //   1806: invokespecial <init> : (DDD)V
    //   1809: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1812: goto -> 1842
    //   1815: dload #14
    //   1817: dload #26
    //   1819: dadd
    //   1820: dstore #14
    //   1822: dload #28
    //   1824: dload #22
    //   1826: dadd
    //   1827: dstore #28
    //   1829: dload #16
    //   1831: dload #24
    //   1833: dadd
    //   1834: dstore #16
    //   1836: iinc #35, 1
    //   1839: goto -> 1515
    //   1842: aload #7
    //   1844: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1847: ldc_w 'x_knockback'
    //   1850: dconst_0
    //   1851: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1854: aload #7
    //   1856: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1859: ldc_w 'y_knockback'
    //   1862: dconst_0
    //   1863: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1866: aload #7
    //   1868: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1871: ldc_w 'z_knockback'
    //   1874: dconst_0
    //   1875: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1878: aload #7
    //   1880: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1883: ldc_w 'attack'
    //   1886: iconst_1
    //   1887: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1890: aload #7
    //   1892: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1895: ldc_w 'cnt8'
    //   1898: aload #7
    //   1900: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1903: ldc_w 'cnt8'
    //   1906: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1909: aload #7
    //   1911: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1914: ldc_w 'Damage'
    //   1917: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1920: invokestatic max : (DD)D
    //   1923: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1926: aload #7
    //   1928: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1931: ldc 'cnt2'
    //   1933: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1936: ldc2_w 2.0
    //   1939: drem
    //   1940: dconst_1
    //   1941: dcmpl
    //   1942: ifne -> 1989
    //   1945: aload #7
    //   1947: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1950: ldc_w 'cnt4'
    //   1953: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1956: dconst_1
    //   1957: dcmpl
    //   1958: iflt -> 1989
    //   1961: aload #7
    //   1963: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1966: ldc_w 'cnt4'
    //   1969: aload #7
    //   1971: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1974: ldc_w 'cnt4'
    //   1977: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1980: dconst_1
    //   1981: dsub
    //   1982: dconst_1
    //   1983: invokestatic max : (DD)D
    //   1986: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1989: aload #7
    //   1991: invokevirtual m_20096_ : ()Z
    //   1994: ifeq -> 2327
    //   1997: aload #7
    //   1999: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2002: ldc 'cnt2'
    //   2004: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2007: ldc2_w 5.0
    //   2010: dcmpl
    //   2011: ifle -> 2327
    //   2014: aload #7
    //   2016: new net/minecraft/world/phys/Vec3
    //   2019: dup
    //   2020: dconst_0
    //   2021: dconst_0
    //   2022: dconst_0
    //   2023: invokespecial <init> : (DDD)V
    //   2026: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2029: aload #7
    //   2031: instanceof net/minecraft/world/entity/LivingEntity
    //   2034: ifeq -> 2053
    //   2037: aload #7
    //   2039: checkcast net/minecraft/world/entity/LivingEntity
    //   2042: astore #35
    //   2044: aload #35
    //   2046: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2049: iconst_1
    //   2050: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   2053: aload #7
    //   2055: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2058: ldc 'cnt1'
    //   2060: dconst_1
    //   2061: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2064: aload #7
    //   2066: invokevirtual m_146908_ : ()F
    //   2069: ldc_w 90.0
    //   2072: fadd
    //   2073: f2d
    //   2074: invokestatic toRadians : (D)D
    //   2077: dstore #18
    //   2079: dconst_0
    //   2080: invokestatic toRadians : (D)D
    //   2083: dstore #30
    //   2085: ldc2_w 6.0
    //   2088: dload #12
    //   2090: dmul
    //   2091: dstore #8
    //   2093: aload #7
    //   2095: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2098: ldc_w 'x_pos'
    //   2101: aload #7
    //   2103: invokevirtual m_20185_ : ()D
    //   2106: dload #18
    //   2108: invokestatic cos : (D)D
    //   2111: dload #30
    //   2113: invokestatic cos : (D)D
    //   2116: dmul
    //   2117: dload #8
    //   2119: dmul
    //   2120: dadd
    //   2121: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2124: aload #7
    //   2126: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2129: ldc_w 'y_pos'
    //   2132: aload #7
    //   2134: invokevirtual m_20186_ : ()D
    //   2137: dload #30
    //   2139: invokestatic sin : (D)D
    //   2142: ldc2_w -1.0
    //   2145: dmul
    //   2146: dload #8
    //   2148: dmul
    //   2149: dadd
    //   2150: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2153: aload #7
    //   2155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2158: ldc_w 'z_pos'
    //   2161: aload #7
    //   2163: invokevirtual m_20189_ : ()D
    //   2166: dload #18
    //   2168: invokestatic sin : (D)D
    //   2171: dload #30
    //   2173: invokestatic cos : (D)D
    //   2176: dmul
    //   2177: dload #8
    //   2179: dmul
    //   2180: dadd
    //   2181: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2184: aload #7
    //   2186: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2189: ldc_w 'cnt4'
    //   2192: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2195: dconst_0
    //   2196: dcmpl
    //   2197: ifeq -> 2208
    //   2200: aload #7
    //   2202: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   2205: ifeq -> 2355
    //   2208: aload #7
    //   2210: instanceof net/minecraft/world/entity/LivingEntity
    //   2213: ifeq -> 2263
    //   2216: aload #7
    //   2218: checkcast net/minecraft/world/entity/LivingEntity
    //   2221: astore #35
    //   2223: aload #35
    //   2225: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2228: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2231: invokevirtual get : ()Ljava/lang/Object;
    //   2234: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2237: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2240: ifeq -> 2263
    //   2243: aload #35
    //   2245: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2248: invokevirtual get : ()Ljava/lang/Object;
    //   2251: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2254: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2257: ldc2_w 4.0
    //   2260: invokevirtual m_22100_ : (D)V
    //   2263: aload #7
    //   2265: instanceof net/minecraft/world/entity/LivingEntity
    //   2268: ifeq -> 2318
    //   2271: aload #7
    //   2273: checkcast net/minecraft/world/entity/LivingEntity
    //   2276: astore #35
    //   2278: aload #35
    //   2280: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2283: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2286: invokevirtual get : ()Ljava/lang/Object;
    //   2289: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2292: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2295: ifeq -> 2318
    //   2298: aload #35
    //   2300: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2303: invokevirtual get : ()Ljava/lang/Object;
    //   2306: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2309: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2312: ldc2_w 4.0
    //   2315: invokevirtual m_22100_ : (D)V
    //   2318: aload_0
    //   2319: aload #7
    //   2321: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2324: goto -> 2355
    //   2327: aload #7
    //   2329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2332: ldc 'cnt2'
    //   2334: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2337: ldc2_w 80.0
    //   2340: dcmpl
    //   2341: ifle -> 2355
    //   2344: aload #7
    //   2346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2349: ldc 'skill'
    //   2351: dconst_0
    //   2352: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2355: aload #7
    //   2357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2360: ldc 'cnt1'
    //   2362: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2365: dconst_0
    //   2366: dcmpl
    //   2367: ifeq -> 3506
    //   2370: aload #7
    //   2372: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2375: ldc 'cnt1'
    //   2377: aload #7
    //   2379: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2382: ldc 'cnt1'
    //   2384: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2387: dconst_1
    //   2388: dadd
    //   2389: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2392: aload #7
    //   2394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2397: ldc_w 'cnt4'
    //   2400: aload #7
    //   2402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2405: ldc_w 'cnt4'
    //   2408: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2411: dconst_1
    //   2412: dadd
    //   2413: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2416: aload #7
    //   2418: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2421: ldc_w 'x_pos'
    //   2424: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2427: dstore #14
    //   2429: aload #7
    //   2431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2434: ldc_w 'y_pos'
    //   2437: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2440: dstore #28
    //   2442: aload #7
    //   2444: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2447: ldc_w 'z_pos'
    //   2450: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2453: dstore #16
    //   2455: aload #7
    //   2457: instanceof net/minecraft/world/entity/LivingEntity
    //   2460: ifeq -> 2502
    //   2463: aload #7
    //   2465: checkcast net/minecraft/world/entity/LivingEntity
    //   2468: astore #35
    //   2470: aload #35
    //   2472: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2475: invokevirtual m_5776_ : ()Z
    //   2478: ifne -> 2502
    //   2481: aload #35
    //   2483: new net/minecraft/world/effect/MobEffectInstance
    //   2486: dup
    //   2487: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   2490: iconst_2
    //   2491: bipush #9
    //   2493: iconst_0
    //   2494: iconst_0
    //   2495: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2498: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2501: pop
    //   2502: aload #7
    //   2504: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2507: ldc_w 'cnt8'
    //   2510: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2513: invokestatic sqrt : (D)D
    //   2516: dconst_1
    //   2517: invokestatic max : (DD)D
    //   2520: dload #12
    //   2522: dmul
    //   2523: dstore #10
    //   2525: aload #7
    //   2527: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2530: ldc_w 'y_knockback'
    //   2533: ldc2_w 0.5
    //   2536: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2539: aload #7
    //   2541: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2544: ldc 'cnt3'
    //   2546: ldc2_w 4.0
    //   2549: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2552: aload #7
    //   2554: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2557: ldc 'cnt3'
    //   2559: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2562: dconst_1
    //   2563: dcmpl
    //   2564: ifgt -> 2585
    //   2567: aload #7
    //   2569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2572: ldc_w 'cnt4'
    //   2575: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2578: ldc2_w 15.0
    //   2581: dcmpl
    //   2582: ifle -> 3459
    //   2585: aload #7
    //   2587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2590: ldc 'cnt1'
    //   2592: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2595: ldc2_w 20.0
    //   2598: dcmpg
    //   2599: ifgt -> 3428
    //   2602: aload #7
    //   2604: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2607: ldc 'cnt1'
    //   2609: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2612: ldc2_w 2.0
    //   2615: dcmpg
    //   2616: ifgt -> 2977
    //   2619: aload #7
    //   2621: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2624: ldc_w 'cnt4'
    //   2627: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2630: dconst_1
    //   2631: dcmpl
    //   2632: ifne -> 2759
    //   2635: aload #7
    //   2637: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2640: ldc 'cnt1'
    //   2642: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2645: ldc2_w 2.0
    //   2648: dcmpg
    //   2649: ifgt -> 2759
    //   2652: aload_0
    //   2653: instanceof net/minecraft/world/level/Level
    //   2656: ifeq -> 2759
    //   2659: aload_0
    //   2660: checkcast net/minecraft/world/level/Level
    //   2663: astore #35
    //   2665: aload #35
    //   2667: invokevirtual m_5776_ : ()Z
    //   2670: ifne -> 2719
    //   2673: aload #35
    //   2675: aconst_null
    //   2676: dload #14
    //   2678: dload #28
    //   2680: dload #16
    //   2682: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2685: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2688: new net/minecraft/resources/ResourceLocation
    //   2691: dup
    //   2692: ldc_w 'entity.zombie.break_wooden_door'
    //   2695: invokespecial <init> : (Ljava/lang/String;)V
    //   2698: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2703: checkcast net/minecraft/sounds/SoundEvent
    //   2706: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2709: dload #10
    //   2711: d2f
    //   2712: fconst_1
    //   2713: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2716: goto -> 2759
    //   2719: aload #35
    //   2721: dload #14
    //   2723: dload #28
    //   2725: dload #16
    //   2727: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2730: new net/minecraft/resources/ResourceLocation
    //   2733: dup
    //   2734: ldc_w 'entity.zombie.break_wooden_door'
    //   2737: invokespecial <init> : (Ljava/lang/String;)V
    //   2740: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2745: checkcast net/minecraft/sounds/SoundEvent
    //   2748: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2751: dload #10
    //   2753: d2f
    //   2754: fconst_1
    //   2755: iconst_0
    //   2756: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2759: aload_0
    //   2760: instanceof net/minecraft/world/level/Level
    //   2763: ifeq -> 2866
    //   2766: aload_0
    //   2767: checkcast net/minecraft/world/level/Level
    //   2770: astore #35
    //   2772: aload #35
    //   2774: invokevirtual m_5776_ : ()Z
    //   2777: ifne -> 2826
    //   2780: aload #35
    //   2782: aconst_null
    //   2783: dload #14
    //   2785: dload #28
    //   2787: dload #16
    //   2789: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2792: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2795: new net/minecraft/resources/ResourceLocation
    //   2798: dup
    //   2799: ldc_w 'entity.generic.explode'
    //   2802: invokespecial <init> : (Ljava/lang/String;)V
    //   2805: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2810: checkcast net/minecraft/sounds/SoundEvent
    //   2813: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2816: dload #10
    //   2818: d2f
    //   2819: fconst_1
    //   2820: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2823: goto -> 2866
    //   2826: aload #35
    //   2828: dload #14
    //   2830: dload #28
    //   2832: dload #16
    //   2834: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2837: new net/minecraft/resources/ResourceLocation
    //   2840: dup
    //   2841: ldc_w 'entity.generic.explode'
    //   2844: invokespecial <init> : (Ljava/lang/String;)V
    //   2847: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2852: checkcast net/minecraft/sounds/SoundEvent
    //   2855: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2858: dload #10
    //   2860: d2f
    //   2861: fconst_1
    //   2862: iconst_0
    //   2863: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2866: aload_0
    //   2867: instanceof net/minecraft/world/level/Level
    //   2870: ifeq -> 2977
    //   2873: aload_0
    //   2874: checkcast net/minecraft/world/level/Level
    //   2877: astore #35
    //   2879: aload #35
    //   2881: invokevirtual m_5776_ : ()Z
    //   2884: ifne -> 2935
    //   2887: aload #35
    //   2889: aconst_null
    //   2890: dload #14
    //   2892: dload #28
    //   2894: dload #16
    //   2896: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2899: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2902: new net/minecraft/resources/ResourceLocation
    //   2905: dup
    //   2906: ldc_w 'entity.generic.explode'
    //   2909: invokespecial <init> : (Ljava/lang/String;)V
    //   2912: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2917: checkcast net/minecraft/sounds/SoundEvent
    //   2920: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2923: dload #10
    //   2925: d2f
    //   2926: ldc_w 0.75
    //   2929: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2932: goto -> 2977
    //   2935: aload #35
    //   2937: dload #14
    //   2939: dload #28
    //   2941: dload #16
    //   2943: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2946: new net/minecraft/resources/ResourceLocation
    //   2949: dup
    //   2950: ldc_w 'entity.generic.explode'
    //   2953: invokespecial <init> : (Ljava/lang/String;)V
    //   2956: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2961: checkcast net/minecraft/sounds/SoundEvent
    //   2964: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2967: dload #10
    //   2969: d2f
    //   2970: ldc_w 0.75
    //   2973: iconst_0
    //   2974: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2977: aload #7
    //   2979: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2982: ldc 'cnt1'
    //   2984: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2987: ldc2_w 6.0
    //   2990: dload #10
    //   2992: dmul
    //   2993: dcmpg
    //   2994: ifgt -> 3355
    //   2997: aload #7
    //   2999: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3002: ldc 'cnt1'
    //   3004: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3007: ldc2_w 2.0
    //   3010: drem
    //   3011: dconst_0
    //   3012: dcmpl
    //   3013: ifne -> 3207
    //   3016: aload #7
    //   3018: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3021: ldc 'cnt6'
    //   3023: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3026: dstore #32
    //   3028: aload #7
    //   3030: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3033: ldc 'cnt6'
    //   3035: ldc2_w -1.0
    //   3038: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3041: aload #7
    //   3043: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3046: ldc_w 'Damage'
    //   3049: ldc2_w 15.0
    //   3052: dload #20
    //   3054: dmul
    //   3055: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3058: aload #7
    //   3060: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3063: ldc_w 'knockback'
    //   3066: ldc2_w 0.75
    //   3069: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3072: aload #7
    //   3074: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3077: ldc_w 'Range'
    //   3080: ldc2_w 10.0
    //   3083: dload #12
    //   3085: dmul
    //   3086: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3089: aload #7
    //   3091: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3094: ldc_w 'effect'
    //   3097: ldc2_w 5.0
    //   3100: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3103: aload #7
    //   3105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3108: ldc_w 'attack'
    //   3111: iconst_1
    //   3112: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3115: aload_0
    //   3116: dload #14
    //   3118: dload #28
    //   3120: dload #16
    //   3122: aload #7
    //   3124: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3127: aload #7
    //   3129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3132: ldc 'cnt6'
    //   3134: dload #32
    //   3136: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3139: aload #7
    //   3141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3144: ldc_w 'BlockDamage'
    //   3147: dconst_1
    //   3148: dload #10
    //   3150: dconst_1
    //   3151: dmul
    //   3152: dadd
    //   3153: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3156: aload #7
    //   3158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3161: ldc_w 'BlockRange'
    //   3164: dconst_1
    //   3165: dload #10
    //   3167: dmul
    //   3168: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3171: aload #7
    //   3173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3176: ldc_w 'knockback'
    //   3179: dconst_1
    //   3180: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3183: aload #7
    //   3185: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3188: ldc_w 'noParticle'
    //   3191: iconst_1
    //   3192: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3195: aload_0
    //   3196: dload #14
    //   3198: dload #28
    //   3200: dload #16
    //   3202: aload #7
    //   3204: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3207: iconst_0
    //   3208: istore #35
    //   3210: iload #35
    //   3212: ldc2_w 8.0
    //   3215: dload #12
    //   3217: dmul
    //   3218: d2i
    //   3219: if_icmpge -> 3286
    //   3222: aload_0
    //   3223: dconst_1
    //   3224: ldc2_w 90.0
    //   3227: dconst_0
    //   3228: ldc2_w 2.0
    //   3231: ldc2_w 4.0
    //   3234: dload #14
    //   3236: dload #14
    //   3238: dload #28
    //   3240: dload #28
    //   3242: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3245: dconst_0
    //   3246: ldc2_w 2.0
    //   3249: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3252: dadd
    //   3253: dconst_0
    //   3254: dload #16
    //   3256: dload #16
    //   3258: invokestatic random : ()D
    //   3261: ldc2_w 0.75
    //   3264: dcmpg
    //   3265: ifge -> 3274
    //   3268: ldc_w 'minecraft:crit'
    //   3271: goto -> 3277
    //   3274: ldc_w 'minecraft:cloud'
    //   3277: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   3280: iinc #35, 1
    //   3283: goto -> 3210
    //   3286: iconst_0
    //   3287: istore #35
    //   3289: iload #35
    //   3291: ldc2_w 8.0
    //   3294: dload #12
    //   3296: dmul
    //   3297: d2i
    //   3298: if_icmpge -> 3355
    //   3301: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3304: dconst_0
    //   3305: ldc2_w 5.0
    //   3308: dload #12
    //   3310: dmul
    //   3311: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3314: dstore #8
    //   3316: aload_0
    //   3317: dconst_1
    //   3318: ldc2_w 90.0
    //   3321: dload #8
    //   3323: dload #8
    //   3325: ldc2_w 8.0
    //   3328: dload #14
    //   3330: dload #14
    //   3332: dload #28
    //   3334: dload #28
    //   3336: dconst_1
    //   3337: dadd
    //   3338: dconst_0
    //   3339: dload #16
    //   3341: dload #16
    //   3343: ldc_w 'minecraft:crit'
    //   3346: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   3349: iinc #35, 1
    //   3352: goto -> 3289
    //   3355: aload #7
    //   3357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3360: ldc 'cnt1'
    //   3362: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3365: ldc2_w 5.0
    //   3368: dcmpl
    //   3369: ifne -> 3494
    //   3372: aload #7
    //   3374: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3377: ldc_w 'BlockRange'
    //   3380: dconst_1
    //   3381: dload #10
    //   3383: dmul
    //   3384: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3387: aload #7
    //   3389: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3392: ldc_w 'BlockDamage'
    //   3395: ldc2_w 0.33
    //   3398: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3401: aload #7
    //   3403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3406: ldc_w 'noParticle'
    //   3409: iconst_1
    //   3410: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3413: aload_0
    //   3414: dload #14
    //   3416: dload #28
    //   3418: dload #16
    //   3420: aload #7
    //   3422: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3425: goto -> 3494
    //   3428: aload #7
    //   3430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3433: ldc 'cnt1'
    //   3435: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3438: ldc2_w 25.0
    //   3441: dcmpl
    //   3442: ifle -> 3494
    //   3445: aload #7
    //   3447: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3450: ldc 'skill'
    //   3452: dconst_0
    //   3453: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3456: goto -> 3494
    //   3459: aload #7
    //   3461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3464: ldc 'cnt1'
    //   3466: dconst_0
    //   3467: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3470: aload #7
    //   3472: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3475: ldc 'cnt2'
    //   3477: ldc2_w 5.0
    //   3480: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3483: aload #7
    //   3485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3488: ldc 'cnt3'
    //   3490: dconst_1
    //   3491: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3494: aload #7
    //   3496: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3499: ldc_w 'y_knockback'
    //   3502: dconst_0
    //   3503: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3506: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #32	-> 0
    //   #33	-> 5
    //   #34	-> 6
    //   #35	-> 9
    //   #36	-> 12
    //   #37	-> 15
    //   #38	-> 18
    //   #39	-> 21
    //   #40	-> 24
    //   #41	-> 27
    //   #42	-> 30
    //   #43	-> 33
    //   #44	-> 36
    //   #45	-> 39
    //   #46	-> 42
    //   #47	-> 45
    //   #48	-> 48
    //   #49	-> 74
    //   #50	-> 110
    //   #51	-> 132
    //   #52	-> 139
    //   #53	-> 195
    //   #54	-> 202
    //   #55	-> 220
    //   #56	-> 227
    //   #57	-> 233
    //   #58	-> 248
    //   #59	-> 263
    //   #60	-> 289
    //   #61	-> 309
    //   #62	-> 339
    //   #63	-> 350
    //   #64	-> 357
    //   #65	-> 373
    //   #66	-> 410
    //   #69	-> 421
    //   #70	-> 438
    //   #72	-> 449
    //   #73	-> 464
    //   #76	-> 475
    //   #77	-> 492
    //   #78	-> 516
    //   #79	-> 533
    //   #80	-> 546
    //   #81	-> 567
    //   #84	-> 593
    //   #85	-> 610
    //   #87	-> 622
    //   #89	-> 629
    //   #90	-> 642
    //   #91	-> 653
    //   #92	-> 664
    //   #93	-> 694
    //   #94	-> 748
    //   #93	-> 777
    //   #96	-> 780
    //   #97	-> 788
    //   #99	-> 796
    //   #100	-> 800
    //   #101	-> 808
    //   #102	-> 822
    //   #103	-> 832
    //   #104	-> 842
    //   #105	-> 852
    //   #106	-> 862
    //   #107	-> 877
    //   #108	-> 887
    //   #111	-> 897
    //   #112	-> 908
    //   #113	-> 930
    //   #114	-> 952
    //   #115	-> 974
    //   #117	-> 979
    //   #118	-> 983
    //   #119	-> 991
    //   #120	-> 999
    //   #121	-> 1009
    //   #122	-> 1019
    //   #123	-> 1029
    //   #124	-> 1039
    //   #125	-> 1054
    //   #126	-> 1064
    //   #129	-> 1074
    //   #130	-> 1089
    //   #132	-> 1098
    //   #133	-> 1112
    //   #135	-> 1120
    //   #136	-> 1158
    //   #137	-> 1193
    //   #138	-> 1213
    //   #139	-> 1248
    //   #140	-> 1268
    //   #142	-> 1274
    //   #143	-> 1328
    //   #144	-> 1338
    //   #145	-> 1348
    //   #146	-> 1358
    //   #147	-> 1380
    //   #148	-> 1387
    //   #149	-> 1394
    //   #150	-> 1401
    //   #152	-> 1408
    //   #153	-> 1415
    //   #154	-> 1433
    //   #155	-> 1440
    //   #156	-> 1463
    //   #157	-> 1486
    //   #158	-> 1509
    //   #159	-> 1512
    //   #160	-> 1527
    //   #161	-> 1544
    //   #162	-> 1561
    //   #163	-> 1575
    //   #164	-> 1589
    //   #165	-> 1601
    //   #166	-> 1613
    //   #168	-> 1625
    //   #169	-> 1640
    //   #170	-> 1684
    //   #171	-> 1715
    //   #172	-> 1722
    //   #173	-> 1730
    //   #174	-> 1765
    //   #175	-> 1776
    //   #176	-> 1779
    //   #181	-> 1782
    //   #183	-> 1785
    //   #184	-> 1790
    //   #185	-> 1812
    //   #187	-> 1815
    //   #188	-> 1822
    //   #189	-> 1829
    //   #159	-> 1836
    //   #191	-> 1842
    //   #192	-> 1854
    //   #193	-> 1866
    //   #194	-> 1878
    //   #195	-> 1890
    //   #196	-> 1926
    //   #197	-> 1945
    //   #198	-> 1961
    //   #201	-> 1989
    //   #202	-> 2014
    //   #203	-> 2029
    //   #204	-> 2044
    //   #205	-> 2053
    //   #206	-> 2064
    //   #207	-> 2079
    //   #208	-> 2085
    //   #209	-> 2093
    //   #210	-> 2124
    //   #211	-> 2153
    //   #212	-> 2184
    //   #213	-> 2208
    //   #214	-> 2243
    //   #215	-> 2263
    //   #216	-> 2298
    //   #217	-> 2318
    //   #220	-> 2327
    //   #221	-> 2344
    //   #226	-> 2355
    //   #227	-> 2370
    //   #228	-> 2392
    //   #229	-> 2416
    //   #230	-> 2429
    //   #231	-> 2442
    //   #232	-> 2455
    //   #233	-> 2481
    //   #234	-> 2502
    //   #235	-> 2525
    //   #236	-> 2539
    //   #237	-> 2552
    //   #238	-> 2585
    //   #239	-> 2602
    //   #240	-> 2619
    //   #241	-> 2652
    //   #242	-> 2665
    //   #243	-> 2673
    //   #245	-> 2719
    //   #249	-> 2759
    //   #250	-> 2772
    //   #251	-> 2780
    //   #253	-> 2826
    //   #256	-> 2866
    //   #257	-> 2879
    //   #258	-> 2887
    //   #260	-> 2935
    //   #264	-> 2977
    //   #265	-> 2997
    //   #266	-> 3016
    //   #267	-> 3028
    //   #268	-> 3041
    //   #269	-> 3058
    //   #270	-> 3072
    //   #271	-> 3089
    //   #272	-> 3103
    //   #273	-> 3115
    //   #274	-> 3127
    //   #275	-> 3139
    //   #276	-> 3156
    //   #277	-> 3171
    //   #278	-> 3183
    //   #279	-> 3195
    //   #281	-> 3207
    //   #282	-> 3222
    //   #281	-> 3280
    //   #284	-> 3286
    //   #285	-> 3301
    //   #286	-> 3316
    //   #284	-> 3349
    //   #289	-> 3355
    //   #290	-> 3372
    //   #291	-> 3387
    //   #292	-> 3401
    //   #293	-> 3413
    //   #296	-> 3428
    //   #297	-> 3445
    //   #301	-> 3459
    //   #302	-> 3470
    //   #303	-> 3483
    //   #305	-> 3494
    //   #307	-> 3506
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   63	47	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   165	23	35	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   278	31	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   324	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   388	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   559	34	35	_level	Lnet/minecraft/world/level/Level;
    //   679	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   709	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   736	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   763	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   877	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   800	97	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   1054	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   983	91	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   1089	9	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1173	40	35	_livingEntity58	Lnet/minecraft/world/entity/LivingEntity;
    //   1228	40	35	_livingEntity59	Lnet/minecraft/world/entity/LivingEntity;
    //   1715	67	39	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1640	145	36	_center	Lnet/minecraft/world/phys/Vec3;
    //   1684	101	37	_entfound	Ljava/util/List;
    //   1515	327	35	index0	I
    //   2044	9	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2223	40	35	_livingEntity116	Lnet/minecraft/world/entity/LivingEntity;
    //   2278	40	35	_livingEntity117	Lnet/minecraft/world/entity/LivingEntity;
    //   2470	32	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2665	94	35	_level	Lnet/minecraft/world/level/Level;
    //   2772	94	35	_level	Lnet/minecraft/world/level/Level;
    //   2879	98	35	_level	Lnet/minecraft/world/level/Level;
    //   3210	76	35	index1	I
    //   3289	66	35	index2	I
    //   0	3507	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3507	1	x	D
    //   0	3507	3	y	D
    //   0	3507	5	z	D
    //   0	3507	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3498	8	distance	D
    //   12	3495	10	d	D
    //   15	3492	12	range	D
    //   18	3489	14	x_pos	D
    //   21	3486	16	z_pos	D
    //   24	3483	18	yaw	D
    //   27	3480	20	CNT6	D
    //   30	3477	22	y_power	D
    //   33	3474	24	z_power	D
    //   36	3471	26	x_power	D
    //   39	3468	28	y_pos	D
    //   42	3465	30	pitch	D
    //   45	3462	32	old_cnt6	D
    //   48	3459	34	logic_a	Z
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1684	101	37	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackOverheadHigurumaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */