package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillSukunaCombo1Procedure {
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
    //   42: dconst_0
    //   43: dstore #30
    //   45: dconst_0
    //   46: dstore #32
    //   48: dconst_0
    //   49: dstore #34
    //   51: dconst_0
    //   52: dstore #36
    //   54: dconst_0
    //   55: dstore #38
    //   57: dconst_0
    //   58: dstore #40
    //   60: dconst_0
    //   61: dstore #42
    //   63: dconst_0
    //   64: dstore #44
    //   66: dconst_0
    //   67: dstore #46
    //   69: dconst_0
    //   70: dstore #48
    //   72: aload #7
    //   74: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   77: ldc 'cnt1'
    //   79: aload #7
    //   81: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   84: ldc 'cnt1'
    //   86: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   89: dconst_1
    //   90: dadd
    //   91: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   94: dconst_1
    //   95: aload #7
    //   97: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   100: ldc 'cnt6'
    //   102: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   105: ldc2_w 0.1
    //   108: dmul
    //   109: dadd
    //   110: dstore #20
    //   112: aload #7
    //   114: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   117: dstore #40
    //   119: aload #7
    //   121: instanceof net/minecraft/world/entity/Mob
    //   124: ifeq -> 142
    //   127: aload #7
    //   129: checkcast net/minecraft/world/entity/Mob
    //   132: astore #50
    //   134: aload #50
    //   136: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   139: goto -> 143
    //   142: aconst_null
    //   143: instanceof net/minecraft/world/entity/LivingEntity
    //   146: ifeq -> 268
    //   149: aload #7
    //   151: instanceof net/minecraft/world/entity/Mob
    //   154: ifeq -> 172
    //   157: aload #7
    //   159: checkcast net/minecraft/world/entity/Mob
    //   162: astore #51
    //   164: aload #51
    //   166: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   169: goto -> 173
    //   172: aconst_null
    //   173: invokevirtual m_20185_ : ()D
    //   176: aload #7
    //   178: instanceof net/minecraft/world/entity/Mob
    //   181: ifeq -> 199
    //   184: aload #7
    //   186: checkcast net/minecraft/world/entity/Mob
    //   189: astore #52
    //   191: aload #52
    //   193: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   196: goto -> 200
    //   199: aconst_null
    //   200: invokevirtual m_20186_ : ()D
    //   203: aload #7
    //   205: instanceof net/minecraft/world/entity/Mob
    //   208: ifeq -> 226
    //   211: aload #7
    //   213: checkcast net/minecraft/world/entity/Mob
    //   216: astore #51
    //   218: aload #51
    //   220: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   223: goto -> 227
    //   226: aconst_null
    //   227: invokevirtual m_20206_ : ()F
    //   230: f2d
    //   231: ldc2_w 0.5
    //   234: dmul
    //   235: dadd
    //   236: aload #7
    //   238: instanceof net/minecraft/world/entity/Mob
    //   241: ifeq -> 259
    //   244: aload #7
    //   246: checkcast net/minecraft/world/entity/Mob
    //   249: astore #51
    //   251: aload #51
    //   253: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   256: goto -> 260
    //   259: aconst_null
    //   260: invokevirtual m_20189_ : ()D
    //   263: aload #7
    //   265: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   268: aload #7
    //   270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   273: ldc 'cnt1'
    //   275: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   278: ldc2_w 12.0
    //   281: dcmpg
    //   282: ifgt -> 540
    //   285: aload #7
    //   287: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   290: ldc 'cnt1'
    //   292: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   295: dconst_1
    //   296: dcmpl
    //   297: ifne -> 414
    //   300: aload #7
    //   302: instanceof net/minecraft/world/entity/LivingEntity
    //   305: ifeq -> 355
    //   308: aload #7
    //   310: checkcast net/minecraft/world/entity/LivingEntity
    //   313: astore #50
    //   315: aload #50
    //   317: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   320: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   323: invokevirtual get : ()Ljava/lang/Object;
    //   326: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   329: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   332: ifeq -> 355
    //   335: aload #50
    //   337: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   340: invokevirtual get : ()Ljava/lang/Object;
    //   343: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   346: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   349: ldc2_w -7.0
    //   352: invokevirtual m_22100_ : (D)V
    //   355: aload #7
    //   357: instanceof net/minecraft/world/entity/LivingEntity
    //   360: ifeq -> 408
    //   363: aload #7
    //   365: checkcast net/minecraft/world/entity/LivingEntity
    //   368: astore #50
    //   370: aload #50
    //   372: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   375: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   378: invokevirtual get : ()Ljava/lang/Object;
    //   381: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   384: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   387: ifeq -> 408
    //   390: aload #50
    //   392: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   395: invokevirtual get : ()Ljava/lang/Object;
    //   398: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   401: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   404: dconst_1
    //   405: invokevirtual m_22100_ : (D)V
    //   408: aload_0
    //   409: aload #7
    //   411: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   414: aload #7
    //   416: instanceof net/minecraft/world/entity/LivingEntity
    //   419: ifeq -> 476
    //   422: aload #7
    //   424: checkcast net/minecraft/world/entity/LivingEntity
    //   427: astore #50
    //   429: aload #50
    //   431: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   434: invokevirtual m_5776_ : ()Z
    //   437: ifne -> 476
    //   440: aload #50
    //   442: new net/minecraft/world/effect/MobEffectInstance
    //   445: dup
    //   446: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   449: invokevirtual get : ()Ljava/lang/Object;
    //   452: checkcast net/minecraft/world/effect/MobEffect
    //   455: aload #7
    //   457: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   460: ldc 'COOLDOWN_TICKS'
    //   462: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   465: d2i
    //   466: iconst_0
    //   467: iconst_0
    //   468: iconst_0
    //   469: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   472: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   475: pop
    //   476: aload #7
    //   478: instanceof net/minecraft/world/entity/LivingEntity
    //   481: ifeq -> 522
    //   484: aload #7
    //   486: checkcast net/minecraft/world/entity/LivingEntity
    //   489: astore #50
    //   491: aload #50
    //   493: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   496: invokevirtual m_5776_ : ()Z
    //   499: ifne -> 522
    //   502: aload #50
    //   504: new net/minecraft/world/effect/MobEffectInstance
    //   507: dup
    //   508: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   511: iconst_4
    //   512: iconst_4
    //   513: iconst_0
    //   514: iconst_0
    //   515: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   518: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   521: pop
    //   522: aload #7
    //   524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   527: ldc 'Damage'
    //   529: ldc2_w 9.0
    //   532: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   535: aload #7
    //   537: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   540: aload #7
    //   542: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   545: ldc 'cnt1'
    //   547: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   550: ldc2_w 12.0
    //   553: dcmpl
    //   554: iflt -> 3389
    //   557: aload #7
    //   559: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   562: ldc 'cnt1'
    //   564: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   567: ldc2_w 15.0
    //   570: dcmpg
    //   571: ifgt -> 1840
    //   574: aload #7
    //   576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   579: ldc 'cnt1'
    //   581: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   584: ldc2_w 12.0
    //   587: dcmpl
    //   588: ifne -> 745
    //   591: aload_0
    //   592: instanceof net/minecraft/world/level/Level
    //   595: ifeq -> 647
    //   598: aload_0
    //   599: checkcast net/minecraft/world/level/Level
    //   602: astore #50
    //   604: aload #50
    //   606: invokevirtual m_5776_ : ()Z
    //   609: ifeq -> 647
    //   612: aload #50
    //   614: dload_1
    //   615: dload_3
    //   616: dload #5
    //   618: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   621: new net/minecraft/resources/ResourceLocation
    //   624: dup
    //   625: ldc 'entity.wither.shoot'
    //   627: invokespecial <init> : (Ljava/lang/String;)V
    //   630: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   635: checkcast net/minecraft/sounds/SoundEvent
    //   638: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   641: fconst_2
    //   642: fconst_1
    //   643: iconst_0
    //   644: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   647: aload #7
    //   649: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   652: ldc 'x_power'
    //   654: aload #7
    //   656: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   659: getfield f_82479_ : D
    //   662: ldc2_w 3.0
    //   665: dmul
    //   666: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   669: aload #7
    //   671: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   674: ldc 'y_power'
    //   676: aload #7
    //   678: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   681: getfield f_82480_ : D
    //   684: ldc2_w 3.0
    //   687: dmul
    //   688: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   691: aload #7
    //   693: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   696: ldc 'z_power'
    //   698: aload #7
    //   700: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   703: getfield f_82481_ : D
    //   706: ldc2_w 3.0
    //   709: dmul
    //   710: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   713: aload #7
    //   715: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   718: ldc 'yaw'
    //   720: aload #7
    //   722: invokevirtual m_146908_ : ()F
    //   725: f2d
    //   726: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   729: aload #7
    //   731: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   734: ldc 'pitch'
    //   736: aload #7
    //   738: invokevirtual m_146909_ : ()F
    //   741: f2d
    //   742: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   745: aload #7
    //   747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   750: ldc 'x_power'
    //   752: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   755: ldc2_w 2.0
    //   758: dmul
    //   759: dstore #24
    //   761: aload #7
    //   763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   766: ldc 'y_power'
    //   768: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   771: ldc2_w 2.0
    //   774: dmul
    //   775: dstore #26
    //   777: aload #7
    //   779: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   782: ldc 'z_power'
    //   784: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   787: ldc2_w 2.0
    //   790: dmul
    //   791: dstore #28
    //   793: aload #7
    //   795: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   798: ldc 'cnt1'
    //   800: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   803: ldc2_w 12.0
    //   806: dcmpl
    //   807: ifne -> 824
    //   810: aload #7
    //   812: dload #24
    //   814: dload #26
    //   816: dload #28
    //   818: invokestatic execute : (Lnet/minecraft/world/entity/Entity;DDD)V
    //   821: goto -> 842
    //   824: aload #7
    //   826: new net/minecraft/world/phys/Vec3
    //   829: dup
    //   830: dload #24
    //   832: dload #26
    //   834: dload #28
    //   836: invokespecial <init> : (DDD)V
    //   839: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   842: aload_0
    //   843: aload #7
    //   845: invokevirtual m_20185_ : ()D
    //   848: aload #7
    //   850: invokevirtual m_20186_ : ()D
    //   853: aload #7
    //   855: invokevirtual m_20189_ : ()D
    //   858: aload #7
    //   860: dload #24
    //   862: dload #26
    //   864: dload #28
    //   866: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;DDD)V
    //   869: dload #24
    //   871: dload #24
    //   873: dmul
    //   874: dload #26
    //   876: dload #26
    //   878: dmul
    //   879: dadd
    //   880: dload #28
    //   882: dload #28
    //   884: dmul
    //   885: dadd
    //   886: invokestatic sqrt : (D)D
    //   889: dstore #30
    //   891: dload #30
    //   893: dconst_0
    //   894: dcmpl
    //   895: ifeq -> 919
    //   898: dload #24
    //   900: dload #30
    //   902: ddiv
    //   903: dstore #24
    //   905: dload #26
    //   907: dload #30
    //   909: ddiv
    //   910: dstore #26
    //   912: dload #28
    //   914: dload #30
    //   916: ddiv
    //   917: dstore #28
    //   919: aload #7
    //   921: invokevirtual m_20185_ : ()D
    //   924: dstore #10
    //   926: aload #7
    //   928: invokevirtual m_20186_ : ()D
    //   931: dstore #12
    //   933: aload #7
    //   935: invokevirtual m_20189_ : ()D
    //   938: dstore #14
    //   940: aload #7
    //   942: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   945: ldc_w 'x_knockback'
    //   948: aload #7
    //   950: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   953: ldc 'x_power'
    //   955: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   958: dconst_1
    //   959: dmul
    //   960: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   963: aload #7
    //   965: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   968: ldc_w 'y_knockback'
    //   971: aload #7
    //   973: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   976: ldc 'y_power'
    //   978: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   981: dconst_1
    //   982: dmul
    //   983: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   986: aload #7
    //   988: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   991: ldc_w 'z_knockback'
    //   994: aload #7
    //   996: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   999: ldc 'z_power'
    //   1001: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1004: dconst_1
    //   1005: dmul
    //   1006: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1009: iconst_0
    //   1010: istore #50
    //   1012: iload #50
    //   1014: dload #30
    //   1016: dconst_1
    //   1017: invokestatic max : (DD)D
    //   1020: d2i
    //   1021: if_icmpge -> 1340
    //   1024: iload #8
    //   1026: ifne -> 1305
    //   1029: aload #7
    //   1031: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1034: ldc 'Damage'
    //   1036: ldc2_w 15.0
    //   1039: dload #20
    //   1041: dmul
    //   1042: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1045: aload #7
    //   1047: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1050: ldc_w 'Range'
    //   1053: ldc2_w 4.0
    //   1056: dload #40
    //   1058: dmul
    //   1059: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1062: aload #7
    //   1064: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1067: ldc_w 'knockback'
    //   1070: ldc2_w 0.1
    //   1073: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1076: aload #7
    //   1078: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1081: ldc_w 'effect'
    //   1084: ldc2_w 5.0
    //   1087: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1090: aload #7
    //   1092: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1095: ldc_w 'attack'
    //   1098: iconst_1
    //   1099: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1102: aload_0
    //   1103: dload #10
    //   1105: dload #12
    //   1107: aload #7
    //   1109: invokevirtual m_20206_ : ()F
    //   1112: f2d
    //   1113: ldc2_w 0.5
    //   1116: dmul
    //   1117: dadd
    //   1118: dload #14
    //   1120: aload #7
    //   1122: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1125: new net/minecraft/world/phys/Vec3
    //   1128: dup
    //   1129: dload #10
    //   1131: dload #12
    //   1133: aload #7
    //   1135: invokevirtual m_20206_ : ()F
    //   1138: f2d
    //   1139: ldc2_w 0.5
    //   1142: dmul
    //   1143: dadd
    //   1144: dload #14
    //   1146: invokespecial <init> : (DDD)V
    //   1149: astore #51
    //   1151: aload_0
    //   1152: ldc net/minecraft/world/entity/Entity
    //   1154: new net/minecraft/world/phys/AABB
    //   1157: dup
    //   1158: aload #51
    //   1160: aload #51
    //   1162: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1165: aload #7
    //   1167: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1170: ldc_w 'Range'
    //   1173: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1176: ldc2_w 2.0
    //   1179: ddiv
    //   1180: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1183: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1188: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1193: astore #52
    //   1195: aload #52
    //   1197: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1202: astore #53
    //   1204: aload #53
    //   1206: invokeinterface hasNext : ()Z
    //   1211: ifeq -> 1305
    //   1214: aload #53
    //   1216: invokeinterface next : ()Ljava/lang/Object;
    //   1221: checkcast net/minecraft/world/entity/Entity
    //   1224: astore #54
    //   1226: aload #7
    //   1228: aload #54
    //   1230: if_acmpeq -> 1302
    //   1233: aload #54
    //   1235: instanceof net/minecraft/world/entity/LivingEntity
    //   1238: ifeq -> 1302
    //   1241: aload #54
    //   1243: invokevirtual m_6084_ : ()Z
    //   1246: ifeq -> 1302
    //   1249: aload #54
    //   1251: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1254: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1257: new net/minecraft/resources/ResourceLocation
    //   1260: dup
    //   1261: ldc_w 'forge:ranged_ammo'
    //   1264: invokespecial <init> : (Ljava/lang/String;)V
    //   1267: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1270: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1273: ifne -> 1302
    //   1276: aload_0
    //   1277: aload #7
    //   1279: aload #54
    //   1281: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1284: ifeq -> 1302
    //   1287: iconst_1
    //   1288: istore #8
    //   1290: aload #7
    //   1292: aload #54
    //   1294: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)D
    //   1297: dstore #38
    //   1299: goto -> 1305
    //   1302: goto -> 1204
    //   1305: iload #8
    //   1307: ifeq -> 1313
    //   1310: goto -> 1340
    //   1313: dload #10
    //   1315: dload #24
    //   1317: dadd
    //   1318: dstore #10
    //   1320: dload #12
    //   1322: dload #26
    //   1324: dadd
    //   1325: dstore #12
    //   1327: dload #14
    //   1329: dload #28
    //   1331: dadd
    //   1332: dstore #14
    //   1334: iinc #50, 1
    //   1337: goto -> 1012
    //   1340: aload #7
    //   1342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1345: ldc_w 'x_knockback'
    //   1348: dconst_0
    //   1349: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1352: aload #7
    //   1354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1357: ldc_w 'y_knockback'
    //   1360: dconst_0
    //   1361: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1364: aload #7
    //   1366: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1369: ldc_w 'z_knockback'
    //   1372: dconst_0
    //   1373: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1376: aload #7
    //   1378: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1381: ldc_w 'attack'
    //   1384: iconst_1
    //   1385: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1388: iload #8
    //   1390: ifeq -> 1626
    //   1393: dload #38
    //   1395: invokestatic round : (D)J
    //   1398: lconst_1
    //   1399: lcmp
    //   1400: iflt -> 1623
    //   1403: aload #7
    //   1405: invokevirtual m_20185_ : ()D
    //   1408: dstore #10
    //   1410: aload #7
    //   1412: invokevirtual m_20186_ : ()D
    //   1415: dstore #12
    //   1417: aload #7
    //   1419: invokevirtual m_20189_ : ()D
    //   1422: dstore #14
    //   1424: iconst_0
    //   1425: istore #50
    //   1427: iload #50
    //   1429: dload #38
    //   1431: invokestatic round : (D)J
    //   1434: l2i
    //   1435: if_icmpge -> 1569
    //   1438: iconst_1
    //   1439: istore #8
    //   1441: aload_0
    //   1442: dload #10
    //   1444: dload #24
    //   1446: dadd
    //   1447: dload #12
    //   1449: dload #14
    //   1451: aload #7
    //   1453: invokevirtual m_20206_ : ()F
    //   1456: f2d
    //   1457: aload #7
    //   1459: invokevirtual m_20205_ : ()F
    //   1462: f2d
    //   1463: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   1466: ifne -> 1479
    //   1469: iconst_0
    //   1470: istore #8
    //   1472: dload #10
    //   1474: dload #24
    //   1476: dadd
    //   1477: dstore #10
    //   1479: aload_0
    //   1480: dload #10
    //   1482: dload #12
    //   1484: dload #26
    //   1486: dadd
    //   1487: dload #14
    //   1489: aload #7
    //   1491: invokevirtual m_20206_ : ()F
    //   1494: f2d
    //   1495: aload #7
    //   1497: invokevirtual m_20205_ : ()F
    //   1500: f2d
    //   1501: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   1504: ifne -> 1517
    //   1507: iconst_0
    //   1508: istore #8
    //   1510: dload #12
    //   1512: dload #26
    //   1514: dadd
    //   1515: dstore #12
    //   1517: aload_0
    //   1518: dload #10
    //   1520: dload #12
    //   1522: dload #14
    //   1524: dload #28
    //   1526: dadd
    //   1527: aload #7
    //   1529: invokevirtual m_20206_ : ()F
    //   1532: f2d
    //   1533: aload #7
    //   1535: invokevirtual m_20205_ : ()F
    //   1538: f2d
    //   1539: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   1542: ifne -> 1555
    //   1545: iconst_0
    //   1546: istore #8
    //   1548: dload #14
    //   1550: dload #28
    //   1552: dadd
    //   1553: dstore #14
    //   1555: iload #8
    //   1557: ifeq -> 1563
    //   1560: goto -> 1569
    //   1563: iinc #50, 1
    //   1566: goto -> 1427
    //   1569: aload #7
    //   1571: astore #50
    //   1573: aload #50
    //   1575: dload #10
    //   1577: dload #12
    //   1579: dload #14
    //   1581: invokevirtual m_6021_ : (DDD)V
    //   1584: aload #50
    //   1586: instanceof net/minecraft/server/level/ServerPlayer
    //   1589: ifeq -> 1623
    //   1592: aload #50
    //   1594: checkcast net/minecraft/server/level/ServerPlayer
    //   1597: astore #51
    //   1599: aload #51
    //   1601: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   1604: dload #10
    //   1606: dload #12
    //   1608: dload #14
    //   1610: aload #50
    //   1612: invokevirtual m_146908_ : ()F
    //   1615: aload #50
    //   1617: invokevirtual m_146909_ : ()F
    //   1620: invokevirtual m_9774_ : (DDDFF)V
    //   1623: iconst_1
    //   1624: istore #8
    //   1626: iload #8
    //   1628: ifne -> 1648
    //   1631: aload #7
    //   1633: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1636: ldc 'cnt1'
    //   1638: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1641: ldc2_w 15.0
    //   1644: dcmpl
    //   1645: iflt -> 1700
    //   1648: aload #7
    //   1650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1653: ldc 'cnt1'
    //   1655: ldc2_w 15.0
    //   1658: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1661: aload #7
    //   1663: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1666: ldc 'cnt6'
    //   1668: aload #7
    //   1670: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1673: ldc 'cnt6'
    //   1675: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1678: ldc2_w 1.25
    //   1681: dadd
    //   1682: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1685: aload #7
    //   1687: new net/minecraft/world/phys/Vec3
    //   1690: dup
    //   1691: dconst_0
    //   1692: dconst_0
    //   1693: dconst_0
    //   1694: invokespecial <init> : (DDD)V
    //   1697: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1700: aload_0
    //   1701: ldc2_w 36.0
    //   1704: dload #40
    //   1706: dmul
    //   1707: aload #7
    //   1709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1712: ldc 'pitch'
    //   1714: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1717: dconst_1
    //   1718: dload #40
    //   1720: dmul
    //   1721: ldc2_w 2.0
    //   1724: dload #40
    //   1726: dmul
    //   1727: ldc2_w 4.0
    //   1730: aload #7
    //   1732: invokevirtual m_20185_ : ()D
    //   1735: aload #7
    //   1737: invokevirtual m_20185_ : ()D
    //   1740: aload #7
    //   1742: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1745: ldc 'x_power'
    //   1747: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1750: dload #40
    //   1752: dmul
    //   1753: dsub
    //   1754: aload #7
    //   1756: invokevirtual m_20186_ : ()D
    //   1759: aload #7
    //   1761: invokevirtual m_20206_ : ()F
    //   1764: f2d
    //   1765: ldc2_w 0.5
    //   1768: dmul
    //   1769: dadd
    //   1770: aload #7
    //   1772: invokevirtual m_20186_ : ()D
    //   1775: aload #7
    //   1777: invokevirtual m_20206_ : ()F
    //   1780: f2d
    //   1781: ldc2_w 0.5
    //   1784: dmul
    //   1785: dadd
    //   1786: aload #7
    //   1788: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1791: ldc 'y_power'
    //   1793: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1796: dload #40
    //   1798: dmul
    //   1799: dsub
    //   1800: aload #7
    //   1802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1805: ldc 'yaw'
    //   1807: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1810: aload #7
    //   1812: invokevirtual m_20189_ : ()D
    //   1815: aload #7
    //   1817: invokevirtual m_20189_ : ()D
    //   1820: aload #7
    //   1822: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1825: ldc 'z_power'
    //   1827: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1830: dload #40
    //   1832: dmul
    //   1833: dsub
    //   1834: ldc_w 'minecraft:crit'
    //   1837: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1840: aload #7
    //   1842: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1845: ldc 'cnt1'
    //   1847: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1850: ldc2_w 15.0
    //   1853: dcmpl
    //   1854: iflt -> 3389
    //   1857: aload #7
    //   1859: instanceof net/minecraft/world/entity/LivingEntity
    //   1862: ifeq -> 1904
    //   1865: aload #7
    //   1867: checkcast net/minecraft/world/entity/LivingEntity
    //   1870: astore #50
    //   1872: aload #50
    //   1874: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1877: invokevirtual m_5776_ : ()Z
    //   1880: ifne -> 1904
    //   1883: aload #50
    //   1885: new net/minecraft/world/effect/MobEffectInstance
    //   1888: dup
    //   1889: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1892: iconst_2
    //   1893: bipush #9
    //   1895: iconst_0
    //   1896: iconst_0
    //   1897: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1900: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1903: pop
    //   1904: aload #7
    //   1906: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1909: ldc 'cnt1'
    //   1911: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1914: ldc2_w 15.0
    //   1917: dcmpl
    //   1918: ifne -> 3360
    //   1921: aload #7
    //   1923: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1926: ldc 'cnt1'
    //   1928: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1931: dstore #44
    //   1933: aload #7
    //   1935: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1938: ldc_w 'cnt2'
    //   1941: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1944: dstore #42
    //   1946: aload #7
    //   1948: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1951: ldc 'cnt1'
    //   1953: ldc2_w 9.0
    //   1956: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1959: aload #7
    //   1961: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1964: ldc_w 'cnt2'
    //   1967: dconst_0
    //   1968: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1971: aload #7
    //   1973: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1976: ldc_w 'x_knockback'
    //   1979: aload #7
    //   1981: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1984: ldc 'x_power'
    //   1986: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1989: dconst_1
    //   1990: dmul
    //   1991: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1994: aload #7
    //   1996: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1999: ldc_w 'y_knockback'
    //   2002: aload #7
    //   2004: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2007: ldc 'y_power'
    //   2009: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2012: dconst_1
    //   2013: dmul
    //   2014: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2017: aload #7
    //   2019: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2022: ldc_w 'z_knockback'
    //   2025: aload #7
    //   2027: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2030: ldc 'z_power'
    //   2032: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2035: dconst_1
    //   2036: dmul
    //   2037: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2040: aload #7
    //   2042: instanceof net/minecraft/world/entity/LivingEntity
    //   2045: ifeq -> 2093
    //   2048: aload #7
    //   2050: checkcast net/minecraft/world/entity/LivingEntity
    //   2053: astore #50
    //   2055: aload #50
    //   2057: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2060: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2063: invokevirtual get : ()Ljava/lang/Object;
    //   2066: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2069: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2072: ifeq -> 2093
    //   2075: aload #50
    //   2077: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2080: invokevirtual get : ()Ljava/lang/Object;
    //   2083: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2086: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2089: dconst_1
    //   2090: invokevirtual m_22100_ : (D)V
    //   2093: aload_0
    //   2094: dload_1
    //   2095: dload_3
    //   2096: dload #5
    //   2098: aload #7
    //   2100: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2103: aload #7
    //   2105: instanceof net/minecraft/world/entity/LivingEntity
    //   2108: ifeq -> 2156
    //   2111: aload #7
    //   2113: checkcast net/minecraft/world/entity/LivingEntity
    //   2116: astore #50
    //   2118: aload #50
    //   2120: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2123: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2126: invokevirtual get : ()Ljava/lang/Object;
    //   2129: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2132: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2135: ifeq -> 2156
    //   2138: aload #50
    //   2140: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2143: invokevirtual get : ()Ljava/lang/Object;
    //   2146: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2149: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2152: dconst_0
    //   2153: invokevirtual m_22100_ : (D)V
    //   2156: aload #7
    //   2158: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   2161: ifeq -> 3299
    //   2164: aload #7
    //   2166: invokevirtual m_146908_ : ()F
    //   2169: ldc_w 90.0
    //   2172: fadd
    //   2173: f2d
    //   2174: invokestatic toRadians : (D)D
    //   2177: dstore #16
    //   2179: aload #7
    //   2181: invokevirtual m_146909_ : ()F
    //   2184: f2d
    //   2185: invokestatic toRadians : (D)D
    //   2188: dstore #48
    //   2190: ldc2_w 0.5
    //   2193: aload #7
    //   2195: invokevirtual m_20205_ : ()F
    //   2198: f2d
    //   2199: dmul
    //   2200: dstore #38
    //   2202: aload #7
    //   2204: invokevirtual m_20185_ : ()D
    //   2207: dload #16
    //   2209: invokestatic cos : (D)D
    //   2212: dload #48
    //   2214: invokestatic cos : (D)D
    //   2217: dmul
    //   2218: dload #38
    //   2220: dmul
    //   2221: dadd
    //   2222: dstore #10
    //   2224: aload #7
    //   2226: invokevirtual m_20186_ : ()D
    //   2229: aload #7
    //   2231: invokevirtual m_20206_ : ()F
    //   2234: f2d
    //   2235: ldc2_w 0.75
    //   2238: dmul
    //   2239: dadd
    //   2240: dload #48
    //   2242: invokestatic sin : (D)D
    //   2245: ldc2_w -1.0
    //   2248: dmul
    //   2249: dload #38
    //   2251: dmul
    //   2252: dadd
    //   2253: dstore #12
    //   2255: aload #7
    //   2257: invokevirtual m_20189_ : ()D
    //   2260: dload #16
    //   2262: invokestatic sin : (D)D
    //   2265: dload #48
    //   2267: invokestatic cos : (D)D
    //   2270: dmul
    //   2271: dload #38
    //   2273: dmul
    //   2274: dadd
    //   2275: dstore #14
    //   2277: bipush #30
    //   2279: aload #7
    //   2281: instanceof net/minecraft/world/entity/LivingEntity
    //   2284: ifeq -> 2319
    //   2287: aload #7
    //   2289: checkcast net/minecraft/world/entity/LivingEntity
    //   2292: astore #50
    //   2294: aload #50
    //   2296: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2299: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2302: ifeq -> 2319
    //   2305: aload #50
    //   2307: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2310: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2313: invokevirtual m_19564_ : ()I
    //   2316: goto -> 2320
    //   2319: iconst_0
    //   2320: bipush #7
    //   2322: imul
    //   2323: iadd
    //   2324: i2d
    //   2325: dstore #32
    //   2327: ldc2_w 0.5
    //   2330: aload #7
    //   2332: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2335: dmul
    //   2336: dstore #46
    //   2338: aload_0
    //   2339: instanceof net/minecraft/server/level/ServerLevel
    //   2342: ifeq -> 2883
    //   2345: aload_0
    //   2346: checkcast net/minecraft/server/level/ServerLevel
    //   2349: astore #50
    //   2351: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.PROJECTILE_SLASH : Lnet/minecraftforge/registries/RegistryObject;
    //   2354: invokevirtual get : ()Ljava/lang/Object;
    //   2357: checkcast net/minecraft/world/entity/EntityType
    //   2360: aload #50
    //   2362: aconst_null
    //   2363: aconst_null
    //   2364: dload #10
    //   2366: dload #12
    //   2368: dload #14
    //   2370: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2373: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2376: iconst_0
    //   2377: iconst_0
    //   2378: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2381: astore #51
    //   2383: aload #51
    //   2385: ifnull -> 2883
    //   2388: aload #51
    //   2390: aload_0
    //   2391: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2396: invokeinterface m_188501_ : ()F
    //   2401: ldc_w 360.0
    //   2404: fmul
    //   2405: invokevirtual m_146922_ : (F)V
    //   2408: aload #7
    //   2410: aload #51
    //   2412: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2415: aload #51
    //   2417: astore #52
    //   2419: aload #52
    //   2421: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2424: invokevirtual m_5776_ : ()Z
    //   2427: ifne -> 2522
    //   2430: aload #52
    //   2432: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2435: ifnull -> 2522
    //   2438: aload #52
    //   2440: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2443: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2446: new net/minecraft/commands/CommandSourceStack
    //   2449: dup
    //   2450: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2453: aload #52
    //   2455: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2458: aload #52
    //   2460: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2463: aload #52
    //   2465: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2468: instanceof net/minecraft/server/level/ServerLevel
    //   2471: ifeq -> 2485
    //   2474: aload #52
    //   2476: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2479: checkcast net/minecraft/server/level/ServerLevel
    //   2482: goto -> 2486
    //   2485: aconst_null
    //   2486: iconst_4
    //   2487: aload #52
    //   2489: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2492: invokeinterface getString : ()Ljava/lang/String;
    //   2497: aload #52
    //   2499: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2502: aload #52
    //   2504: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2507: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2510: aload #52
    //   2512: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2515: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2518: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2521: pop
    //   2522: aload #51
    //   2524: astore #52
    //   2526: aload #52
    //   2528: aload #7
    //   2530: invokevirtual m_146908_ : ()F
    //   2533: invokevirtual m_146922_ : (F)V
    //   2536: aload #52
    //   2538: aload #7
    //   2540: invokevirtual m_146909_ : ()F
    //   2543: invokevirtual m_146926_ : (F)V
    //   2546: aload #52
    //   2548: aload #52
    //   2550: invokevirtual m_146908_ : ()F
    //   2553: invokevirtual m_5618_ : (F)V
    //   2556: aload #52
    //   2558: aload #52
    //   2560: invokevirtual m_146908_ : ()F
    //   2563: invokevirtual m_5616_ : (F)V
    //   2566: aload #52
    //   2568: aload #52
    //   2570: invokevirtual m_146908_ : ()F
    //   2573: putfield f_19859_ : F
    //   2576: aload #52
    //   2578: aload #52
    //   2580: invokevirtual m_146909_ : ()F
    //   2583: putfield f_19860_ : F
    //   2586: aload #52
    //   2588: instanceof net/minecraft/world/entity/LivingEntity
    //   2591: ifeq -> 2621
    //   2594: aload #52
    //   2596: checkcast net/minecraft/world/entity/LivingEntity
    //   2599: astore #53
    //   2601: aload #53
    //   2603: aload #53
    //   2605: invokevirtual m_146908_ : ()F
    //   2608: putfield f_20884_ : F
    //   2611: aload #53
    //   2613: aload #53
    //   2615: invokevirtual m_146908_ : ()F
    //   2618: putfield f_20886_ : F
    //   2621: aload #51
    //   2623: instanceof net/minecraft/world/entity/LivingEntity
    //   2626: ifeq -> 2663
    //   2629: aload #51
    //   2631: checkcast net/minecraft/world/entity/LivingEntity
    //   2634: astore #52
    //   2636: aload #52
    //   2638: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2641: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2644: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2647: ifeq -> 2663
    //   2650: aload #52
    //   2652: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2655: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2658: dload #32
    //   2660: invokevirtual m_22100_ : (D)V
    //   2663: aload #51
    //   2665: instanceof net/minecraft/world/entity/LivingEntity
    //   2668: ifeq -> 2686
    //   2671: aload #51
    //   2673: checkcast net/minecraft/world/entity/LivingEntity
    //   2676: astore #52
    //   2678: aload #52
    //   2680: dload #32
    //   2682: d2f
    //   2683: invokevirtual m_21153_ : (F)V
    //   2686: aload #51
    //   2688: instanceof net/minecraft/world/entity/LivingEntity
    //   2691: ifeq -> 2740
    //   2694: aload #51
    //   2696: checkcast net/minecraft/world/entity/LivingEntity
    //   2699: astore #52
    //   2701: aload #52
    //   2703: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2706: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2709: invokevirtual get : ()Ljava/lang/Object;
    //   2712: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2715: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2718: ifeq -> 2740
    //   2721: aload #52
    //   2723: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2726: invokevirtual get : ()Ljava/lang/Object;
    //   2729: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2732: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2735: dload #46
    //   2737: invokevirtual m_22100_ : (D)V
    //   2740: aload #51
    //   2742: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2745: ldc_w 'size'
    //   2748: dload #46
    //   2750: dconst_1
    //   2751: dmul
    //   2752: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2755: aload #51
    //   2757: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2760: ldc 'cnt6'
    //   2762: dconst_1
    //   2763: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2766: aload #51
    //   2768: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2771: ldc 'x_power'
    //   2773: aload #7
    //   2775: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2778: getfield f_82479_ : D
    //   2781: ldc2_w 9.0
    //   2784: dmul
    //   2785: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2788: aload #51
    //   2790: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2793: ldc 'y_power'
    //   2795: aload #7
    //   2797: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2800: getfield f_82480_ : D
    //   2803: ldc2_w 9.0
    //   2806: dmul
    //   2807: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2810: aload #51
    //   2812: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2815: ldc 'z_power'
    //   2817: aload #7
    //   2819: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2822: getfield f_82481_ : D
    //   2825: ldc2_w 9.0
    //   2828: dmul
    //   2829: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2832: aload #51
    //   2834: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2837: ldc_w 'skill'
    //   2840: ldc2_w 105.0
    //   2843: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2846: aload #51
    //   2848: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2851: ldc 'COOLDOWN_TICKS'
    //   2853: ldc2_w 50.0
    //   2856: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2859: aload #51
    //   2861: instanceof net/mcreator/jujutsucraft/entity/ProjectileSlashEntity
    //   2864: ifeq -> 2875
    //   2867: aload #51
    //   2869: ldc_w 'vertical1'
    //   2872: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   2875: aload #50
    //   2877: aload #51
    //   2879: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2882: pop
    //   2883: aload_0
    //   2884: instanceof net/minecraft/world/level/Level
    //   2887: ifeq -> 2982
    //   2890: aload_0
    //   2891: checkcast net/minecraft/world/level/Level
    //   2894: astore #50
    //   2896: aload #50
    //   2898: invokevirtual m_5776_ : ()Z
    //   2901: ifne -> 2946
    //   2904: aload #50
    //   2906: aconst_null
    //   2907: dload_1
    //   2908: dload_3
    //   2909: dload #5
    //   2911: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2914: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2917: new net/minecraft/resources/ResourceLocation
    //   2920: dup
    //   2921: ldc_w 'jujutsucraft:sword_sweep'
    //   2924: invokespecial <init> : (Ljava/lang/String;)V
    //   2927: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2932: checkcast net/minecraft/sounds/SoundEvent
    //   2935: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2938: fconst_2
    //   2939: fconst_2
    //   2940: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2943: goto -> 2982
    //   2946: aload #50
    //   2948: dload_1
    //   2949: dload_3
    //   2950: dload #5
    //   2952: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2955: new net/minecraft/resources/ResourceLocation
    //   2958: dup
    //   2959: ldc_w 'jujutsucraft:sword_sweep'
    //   2962: invokespecial <init> : (Ljava/lang/String;)V
    //   2965: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2970: checkcast net/minecraft/sounds/SoundEvent
    //   2973: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2976: fconst_2
    //   2977: fconst_2
    //   2978: iconst_0
    //   2979: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2982: aload_0
    //   2983: instanceof net/minecraft/world/level/Level
    //   2986: ifeq -> 3089
    //   2989: aload_0
    //   2990: checkcast net/minecraft/world/level/Level
    //   2993: astore #50
    //   2995: aload #50
    //   2997: invokevirtual m_5776_ : ()Z
    //   3000: ifne -> 3049
    //   3003: aload #50
    //   3005: aconst_null
    //   3006: dload_1
    //   3007: dload_3
    //   3008: dload #5
    //   3010: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3013: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3016: new net/minecraft/resources/ResourceLocation
    //   3019: dup
    //   3020: ldc_w 'jujutsucraft:sword_sweep'
    //   3023: invokespecial <init> : (Ljava/lang/String;)V
    //   3026: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3031: checkcast net/minecraft/sounds/SoundEvent
    //   3034: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3037: ldc_w 0.5
    //   3040: ldc_w 0.5
    //   3043: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3046: goto -> 3089
    //   3049: aload #50
    //   3051: dload_1
    //   3052: dload_3
    //   3053: dload #5
    //   3055: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3058: new net/minecraft/resources/ResourceLocation
    //   3061: dup
    //   3062: ldc_w 'jujutsucraft:sword_sweep'
    //   3065: invokespecial <init> : (Ljava/lang/String;)V
    //   3068: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3073: checkcast net/minecraft/sounds/SoundEvent
    //   3076: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3079: ldc_w 0.5
    //   3082: ldc_w 0.5
    //   3085: iconst_0
    //   3086: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3089: aload_0
    //   3090: instanceof net/minecraft/world/level/Level
    //   3093: ifeq -> 3196
    //   3096: aload_0
    //   3097: checkcast net/minecraft/world/level/Level
    //   3100: astore #50
    //   3102: aload #50
    //   3104: invokevirtual m_5776_ : ()Z
    //   3107: ifne -> 3156
    //   3110: aload #50
    //   3112: aconst_null
    //   3113: dload_1
    //   3114: dload_3
    //   3115: dload #5
    //   3117: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3120: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3123: new net/minecraft/resources/ResourceLocation
    //   3126: dup
    //   3127: ldc_w 'jujutsucraft:sword_sweep'
    //   3130: invokespecial <init> : (Ljava/lang/String;)V
    //   3133: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3138: checkcast net/minecraft/sounds/SoundEvent
    //   3141: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3144: ldc_w 0.5
    //   3147: ldc_w 0.75
    //   3150: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3153: goto -> 3196
    //   3156: aload #50
    //   3158: dload_1
    //   3159: dload_3
    //   3160: dload #5
    //   3162: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3165: new net/minecraft/resources/ResourceLocation
    //   3168: dup
    //   3169: ldc_w 'jujutsucraft:sword_sweep'
    //   3172: invokespecial <init> : (Ljava/lang/String;)V
    //   3175: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3180: checkcast net/minecraft/sounds/SoundEvent
    //   3183: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3186: ldc_w 0.5
    //   3189: ldc_w 0.75
    //   3192: iconst_0
    //   3193: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3196: aload_0
    //   3197: instanceof net/minecraft/world/level/Level
    //   3200: ifeq -> 3299
    //   3203: aload_0
    //   3204: checkcast net/minecraft/world/level/Level
    //   3207: astore #50
    //   3209: aload #50
    //   3211: invokevirtual m_5776_ : ()Z
    //   3214: ifne -> 3261
    //   3217: aload #50
    //   3219: aconst_null
    //   3220: dload_1
    //   3221: dload_3
    //   3222: dload #5
    //   3224: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3227: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3230: new net/minecraft/resources/ResourceLocation
    //   3233: dup
    //   3234: ldc_w 'jujutsucraft:sword_sweep'
    //   3237: invokespecial <init> : (Ljava/lang/String;)V
    //   3240: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3245: checkcast net/minecraft/sounds/SoundEvent
    //   3248: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3251: ldc_w 0.5
    //   3254: fconst_1
    //   3255: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3258: goto -> 3299
    //   3261: aload #50
    //   3263: dload_1
    //   3264: dload_3
    //   3265: dload #5
    //   3267: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3270: new net/minecraft/resources/ResourceLocation
    //   3273: dup
    //   3274: ldc_w 'jujutsucraft:sword_sweep'
    //   3277: invokespecial <init> : (Ljava/lang/String;)V
    //   3280: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3285: checkcast net/minecraft/sounds/SoundEvent
    //   3288: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3291: ldc_w 0.5
    //   3294: fconst_1
    //   3295: iconst_0
    //   3296: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3299: aload #7
    //   3301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3304: ldc 'cnt1'
    //   3306: dload #44
    //   3308: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3311: aload #7
    //   3313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3316: ldc_w 'cnt2'
    //   3319: dload #42
    //   3321: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3324: aload #7
    //   3326: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3329: ldc_w 'x_knockback'
    //   3332: dconst_0
    //   3333: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3336: aload #7
    //   3338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3341: ldc_w 'y_knockback'
    //   3344: dconst_0
    //   3345: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3348: aload #7
    //   3350: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3353: ldc_w 'z_knockback'
    //   3356: dconst_0
    //   3357: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3360: aload #7
    //   3362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3365: ldc 'cnt1'
    //   3367: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3370: ldc2_w 23.0
    //   3373: dcmpl
    //   3374: ifle -> 3389
    //   3377: aload #7
    //   3379: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3382: ldc_w 'skill'
    //   3385: dconst_0
    //   3386: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3389: aload #7
    //   3391: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3394: ldc_w 'attack'
    //   3397: iconst_1
    //   3398: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3401: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #35	-> 0
    //   #36	-> 5
    //   #37	-> 6
    //   #38	-> 9
    //   #39	-> 12
    //   #40	-> 15
    //   #41	-> 18
    //   #42	-> 21
    //   #43	-> 24
    //   #44	-> 27
    //   #45	-> 30
    //   #46	-> 33
    //   #47	-> 36
    //   #48	-> 39
    //   #49	-> 42
    //   #50	-> 45
    //   #51	-> 48
    //   #52	-> 51
    //   #53	-> 54
    //   #54	-> 57
    //   #55	-> 60
    //   #56	-> 63
    //   #57	-> 66
    //   #58	-> 69
    //   #59	-> 72
    //   #60	-> 94
    //   #61	-> 112
    //   #62	-> 119
    //   #63	-> 149
    //   #64	-> 176
    //   #65	-> 236
    //   #63	-> 265
    //   #67	-> 268
    //   #68	-> 285
    //   #69	-> 300
    //   #70	-> 335
    //   #71	-> 355
    //   #72	-> 390
    //   #73	-> 408
    //   #75	-> 414
    //   #76	-> 440
    //   #77	-> 476
    //   #78	-> 502
    //   #79	-> 522
    //   #80	-> 535
    //   #82	-> 540
    //   #83	-> 557
    //   #84	-> 574
    //   #85	-> 591
    //   #86	-> 604
    //   #87	-> 612
    //   #90	-> 647
    //   #91	-> 669
    //   #92	-> 691
    //   #93	-> 713
    //   #94	-> 729
    //   #96	-> 745
    //   #97	-> 761
    //   #98	-> 777
    //   #99	-> 793
    //   #100	-> 810
    //   #102	-> 824
    //   #104	-> 842
    //   #105	-> 869
    //   #106	-> 891
    //   #107	-> 898
    //   #108	-> 905
    //   #109	-> 912
    //   #111	-> 919
    //   #112	-> 926
    //   #113	-> 933
    //   #114	-> 940
    //   #115	-> 963
    //   #116	-> 986
    //   #117	-> 1009
    //   #118	-> 1024
    //   #119	-> 1029
    //   #120	-> 1045
    //   #121	-> 1062
    //   #122	-> 1076
    //   #123	-> 1090
    //   #124	-> 1102
    //   #126	-> 1125
    //   #127	-> 1151
    //   #128	-> 1195
    //   #129	-> 1226
    //   #130	-> 1233
    //   #131	-> 1241
    //   #132	-> 1276
    //   #133	-> 1287
    //   #134	-> 1290
    //   #135	-> 1299
    //   #140	-> 1302
    //   #143	-> 1305
    //   #144	-> 1310
    //   #146	-> 1313
    //   #147	-> 1320
    //   #148	-> 1327
    //   #117	-> 1334
    //   #150	-> 1340
    //   #151	-> 1352
    //   #152	-> 1364
    //   #153	-> 1376
    //   #154	-> 1388
    //   #155	-> 1393
    //   #156	-> 1403
    //   #157	-> 1410
    //   #158	-> 1417
    //   #159	-> 1424
    //   #160	-> 1438
    //   #161	-> 1441
    //   #162	-> 1469
    //   #163	-> 1472
    //   #165	-> 1479
    //   #166	-> 1507
    //   #167	-> 1510
    //   #169	-> 1517
    //   #170	-> 1545
    //   #171	-> 1548
    //   #173	-> 1555
    //   #174	-> 1560
    //   #159	-> 1563
    //   #178	-> 1569
    //   #179	-> 1573
    //   #180	-> 1584
    //   #181	-> 1599
    //   #184	-> 1623
    //   #186	-> 1626
    //   #187	-> 1648
    //   #188	-> 1661
    //   #189	-> 1685
    //   #191	-> 1700
    //   #192	-> 1756
    //   #193	-> 1817
    //   #191	-> 1837
    //   #195	-> 1840
    //   #196	-> 1857
    //   #197	-> 1883
    //   #198	-> 1904
    //   #199	-> 1921
    //   #200	-> 1933
    //   #201	-> 1946
    //   #202	-> 1959
    //   #203	-> 1971
    //   #204	-> 1994
    //   #205	-> 2017
    //   #207	-> 2040
    //   #208	-> 2075
    //   #209	-> 2093
    //   #210	-> 2103
    //   #211	-> 2138
    //   #212	-> 2156
    //   #213	-> 2164
    //   #214	-> 2179
    //   #215	-> 2190
    //   #216	-> 2202
    //   #217	-> 2224
    //   #218	-> 2255
    //   #219	-> 2277
    //   #220	-> 2327
    //   #221	-> 2338
    //   #222	-> 2351
    //   #223	-> 2383
    //   #224	-> 2388
    //   #225	-> 2408
    //   #227	-> 2415
    //   #228	-> 2419
    //   #229	-> 2438
    //   #230	-> 2463
    //   #229	-> 2518
    //   #234	-> 2522
    //   #235	-> 2526
    //   #236	-> 2536
    //   #237	-> 2546
    //   #238	-> 2556
    //   #239	-> 2566
    //   #240	-> 2576
    //   #241	-> 2586
    //   #242	-> 2601
    //   #243	-> 2611
    //   #246	-> 2621
    //   #247	-> 2650
    //   #248	-> 2663
    //   #249	-> 2678
    //   #250	-> 2686
    //   #251	-> 2721
    //   #252	-> 2740
    //   #253	-> 2755
    //   #254	-> 2766
    //   #255	-> 2788
    //   #256	-> 2810
    //   #257	-> 2832
    //   #258	-> 2846
    //   #259	-> 2859
    //   #260	-> 2867
    //   #262	-> 2875
    //   #265	-> 2883
    //   #266	-> 2896
    //   #267	-> 2904
    //   #269	-> 2946
    //   #272	-> 2982
    //   #273	-> 2995
    //   #274	-> 3003
    //   #276	-> 3049
    //   #279	-> 3089
    //   #280	-> 3102
    //   #281	-> 3110
    //   #283	-> 3156
    //   #286	-> 3196
    //   #287	-> 3209
    //   #288	-> 3217
    //   #290	-> 3261
    //   #295	-> 3299
    //   #296	-> 3311
    //   #297	-> 3324
    //   #298	-> 3336
    //   #299	-> 3348
    //   #301	-> 3360
    //   #302	-> 3377
    //   #306	-> 3389
    //   #307	-> 3401
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   134	8	50	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   164	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   191	8	52	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   218	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   251	8	51	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   315	40	50	_livingEntity15	Lnet/minecraft/world/entity/LivingEntity;
    //   370	38	50	_livingEntity16	Lnet/minecraft/world/entity/LivingEntity;
    //   429	47	50	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   491	31	50	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   604	43	50	_level	Lnet/minecraft/world/level/Level;
    //   1226	76	54	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1151	154	51	_center	Lnet/minecraft/world/phys/Vec3;
    //   1195	110	52	_entfound	Ljava/util/List;
    //   1012	328	50	index0	I
    //   1427	142	50	index1	I
    //   1599	24	51	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   1573	50	50	_ent	Lnet/minecraft/world/entity/Entity;
    //   1872	32	50	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2055	38	50	_livingEntity110	Lnet/minecraft/world/entity/LivingEntity;
    //   2118	38	50	_livingEntity111	Lnet/minecraft/world/entity/LivingEntity;
    //   2294	25	50	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2419	103	52	_ent	Lnet/minecraft/world/entity/Entity;
    //   2601	20	53	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2526	95	52	_ent	Lnet/minecraft/world/entity/Entity;
    //   2636	27	52	_livingEntity128	Lnet/minecraft/world/entity/LivingEntity;
    //   2678	8	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2701	39	52	_livingEntity132	Lnet/minecraft/world/entity/LivingEntity;
    //   2383	500	51	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2351	532	50	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2896	86	50	_level	Lnet/minecraft/world/level/Level;
    //   2995	94	50	_level	Lnet/minecraft/world/level/Level;
    //   3102	94	50	_level	Lnet/minecraft/world/level/Level;
    //   3209	90	50	_level	Lnet/minecraft/world/level/Level;
    //   0	3402	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3402	1	x	D
    //   0	3402	3	y	D
    //   0	3402	5	z	D
    //   0	3402	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3393	8	logic_a	Z
    //   12	3390	9	SUCCESS	Z
    //   15	3387	10	x_pos	D
    //   18	3384	12	y_pos	D
    //   21	3381	14	z_pos	D
    //   24	3378	16	yaw	D
    //   27	3375	18	picth	D
    //   30	3372	20	CNT6	D
    //   33	3369	22	tick	D
    //   36	3366	24	x_power	D
    //   39	3363	26	y_power	D
    //   42	3360	28	z_power	D
    //   45	3357	30	dis	D
    //   48	3354	32	HP	D
    //   51	3351	34	rnd	D
    //   54	3348	36	strength	D
    //   57	3345	38	distance	D
    //   60	3342	40	range	D
    //   63	3339	42	old_cnt2	D
    //   66	3336	44	old_cnt1	D
    //   69	3333	46	size	D
    //   72	3330	48	pitch	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1195	110	52	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillSukunaCombo1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */