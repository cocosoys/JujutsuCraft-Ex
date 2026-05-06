package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIWitnessStandProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aconst_null
    //   6: astore_2
    //   7: aconst_null
    //   8: astore_3
    //   9: iconst_0
    //   10: istore #4
    //   12: dconst_0
    //   13: dstore #5
    //   15: dconst_0
    //   16: dstore #7
    //   18: dconst_0
    //   19: dstore #9
    //   21: aload_0
    //   22: aload_1
    //   23: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   26: ldc 'OWNER_UUID'
    //   28: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   31: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   34: astore_3
    //   35: aload_0
    //   36: aload_1
    //   37: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   40: ldc 'TARGET'
    //   42: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   45: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   48: astore_2
    //   49: iconst_1
    //   50: istore #4
    //   52: aload_1
    //   53: invokevirtual m_6084_ : ()Z
    //   56: ifeq -> 921
    //   59: aload_2
    //   60: instanceof net/minecraft/world/entity/LivingEntity
    //   63: ifeq -> 875
    //   66: iconst_0
    //   67: istore #4
    //   69: aload_3
    //   70: instanceof net/minecraft/world/entity/LivingEntity
    //   73: ifeq -> 875
    //   76: aload_3
    //   77: instanceof net/minecraft/world/entity/LivingEntity
    //   80: ifeq -> 875
    //   83: aload_3
    //   84: checkcast net/minecraft/world/entity/LivingEntity
    //   87: astore #11
    //   89: aload #11
    //   91: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   94: invokevirtual get : ()Ljava/lang/Object;
    //   97: checkcast net/minecraft/world/effect/MobEffect
    //   100: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   103: ifeq -> 875
    //   106: aload_3
    //   107: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   110: ldc 'Failed'
    //   112: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   115: ifne -> 875
    //   118: iconst_0
    //   119: istore #4
    //   121: aload_2
    //   122: instanceof net/minecraft/world/entity/player/Player
    //   125: ifne -> 348
    //   128: aload_2
    //   129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   132: ldc 'cnt_x'
    //   134: dconst_0
    //   135: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   138: aload_2
    //   139: instanceof net/minecraft/world/entity/LivingEntity
    //   142: ifeq -> 184
    //   145: aload_2
    //   146: checkcast net/minecraft/world/entity/LivingEntity
    //   149: astore #12
    //   151: aload #12
    //   153: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   156: invokevirtual m_5776_ : ()Z
    //   159: ifne -> 184
    //   162: aload #12
    //   164: new net/minecraft/world/effect/MobEffectInstance
    //   167: dup
    //   168: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   171: bipush #20
    //   173: bipush #9
    //   175: iconst_0
    //   176: iconst_0
    //   177: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   180: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   183: pop
    //   184: aload_2
    //   185: astore #12
    //   187: aload #12
    //   189: aload_1
    //   190: invokevirtual m_146908_ : ()F
    //   193: invokevirtual m_146922_ : (F)V
    //   196: aload #12
    //   198: aload_1
    //   199: invokevirtual m_146909_ : ()F
    //   202: invokevirtual m_146926_ : (F)V
    //   205: aload #12
    //   207: aload #12
    //   209: invokevirtual m_146908_ : ()F
    //   212: invokevirtual m_5618_ : (F)V
    //   215: aload #12
    //   217: aload #12
    //   219: invokevirtual m_146908_ : ()F
    //   222: invokevirtual m_5616_ : (F)V
    //   225: aload #12
    //   227: aload #12
    //   229: invokevirtual m_146908_ : ()F
    //   232: putfield f_19859_ : F
    //   235: aload #12
    //   237: aload #12
    //   239: invokevirtual m_146909_ : ()F
    //   242: putfield f_19860_ : F
    //   245: aload #12
    //   247: instanceof net/minecraft/world/entity/LivingEntity
    //   250: ifeq -> 280
    //   253: aload #12
    //   255: checkcast net/minecraft/world/entity/LivingEntity
    //   258: astore #13
    //   260: aload #13
    //   262: aload #13
    //   264: invokevirtual m_146908_ : ()F
    //   267: putfield f_20884_ : F
    //   270: aload #13
    //   272: aload #13
    //   274: invokevirtual m_146908_ : ()F
    //   277: putfield f_20886_ : F
    //   280: aload_2
    //   281: astore #12
    //   283: aload #12
    //   285: aload_1
    //   286: invokevirtual m_20185_ : ()D
    //   289: aload_1
    //   290: invokevirtual m_20186_ : ()D
    //   293: aload_1
    //   294: invokevirtual m_20189_ : ()D
    //   297: invokevirtual m_6021_ : (DDD)V
    //   300: aload #12
    //   302: instanceof net/minecraft/server/level/ServerPlayer
    //   305: ifeq -> 345
    //   308: aload #12
    //   310: checkcast net/minecraft/server/level/ServerPlayer
    //   313: astore #13
    //   315: aload #13
    //   317: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   320: aload_1
    //   321: invokevirtual m_20185_ : ()D
    //   324: aload_1
    //   325: invokevirtual m_20186_ : ()D
    //   328: aload_1
    //   329: invokevirtual m_20189_ : ()D
    //   332: aload #12
    //   334: invokevirtual m_146908_ : ()F
    //   337: aload #12
    //   339: invokevirtual m_146909_ : ()F
    //   342: invokevirtual m_9774_ : (DDDFF)V
    //   345: goto -> 500
    //   348: aload_1
    //   349: invokevirtual m_20185_ : ()D
    //   352: aload_2
    //   353: invokevirtual m_20185_ : ()D
    //   356: dsub
    //   357: dstore #5
    //   359: aload_1
    //   360: invokevirtual m_20186_ : ()D
    //   363: aload_2
    //   364: invokevirtual m_20186_ : ()D
    //   367: dsub
    //   368: dstore #7
    //   370: aload_1
    //   371: invokevirtual m_20189_ : ()D
    //   374: aload_2
    //   375: invokevirtual m_20189_ : ()D
    //   378: dsub
    //   379: dstore #9
    //   381: dload #5
    //   383: dload #5
    //   385: dmul
    //   386: dload #9
    //   388: dload #9
    //   390: dmul
    //   391: dadd
    //   392: aload_2
    //   393: invokevirtual m_20205_ : ()F
    //   396: fconst_0
    //   397: fadd
    //   398: aload_2
    //   399: invokevirtual m_20205_ : ()F
    //   402: fconst_0
    //   403: fadd
    //   404: fmul
    //   405: f2d
    //   406: dcmpl
    //   407: ifgt -> 435
    //   410: dload #7
    //   412: dload #7
    //   414: dmul
    //   415: aload_2
    //   416: invokevirtual m_20205_ : ()F
    //   419: ldc 8.0
    //   421: fmul
    //   422: aload_2
    //   423: invokevirtual m_20205_ : ()F
    //   426: fmul
    //   427: ldc 8.0
    //   429: fmul
    //   430: f2d
    //   431: dcmpl
    //   432: ifle -> 500
    //   435: aload_2
    //   436: astore #12
    //   438: aload #12
    //   440: aload_1
    //   441: invokevirtual m_20185_ : ()D
    //   444: aload_1
    //   445: invokevirtual m_20186_ : ()D
    //   448: aload_1
    //   449: invokevirtual m_20189_ : ()D
    //   452: invokevirtual m_6021_ : (DDD)V
    //   455: aload #12
    //   457: instanceof net/minecraft/server/level/ServerPlayer
    //   460: ifeq -> 500
    //   463: aload #12
    //   465: checkcast net/minecraft/server/level/ServerPlayer
    //   468: astore #13
    //   470: aload #13
    //   472: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   475: aload_1
    //   476: invokevirtual m_20185_ : ()D
    //   479: aload_1
    //   480: invokevirtual m_20186_ : ()D
    //   483: aload_1
    //   484: invokevirtual m_20189_ : ()D
    //   487: aload #12
    //   489: invokevirtual m_146908_ : ()F
    //   492: aload #12
    //   494: invokevirtual m_146909_ : ()F
    //   497: invokevirtual m_9774_ : (DDDFF)V
    //   500: aload_2
    //   501: instanceof net/minecraft/world/entity/LivingEntity
    //   504: ifeq -> 552
    //   507: aload_2
    //   508: checkcast net/minecraft/world/entity/LivingEntity
    //   511: astore #12
    //   513: aload #12
    //   515: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   518: invokevirtual m_5776_ : ()Z
    //   521: ifne -> 552
    //   524: aload #12
    //   526: new net/minecraft/world/effect/MobEffectInstance
    //   529: dup
    //   530: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   533: invokevirtual get : ()Ljava/lang/Object;
    //   536: checkcast net/minecraft/world/effect/MobEffect
    //   539: bipush #20
    //   541: bipush #9
    //   543: iconst_0
    //   544: iconst_0
    //   545: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   548: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   551: pop
    //   552: aload_2
    //   553: instanceof net/minecraft/world/entity/LivingEntity
    //   556: ifeq -> 603
    //   559: aload_2
    //   560: checkcast net/minecraft/world/entity/LivingEntity
    //   563: astore #12
    //   565: aload #12
    //   567: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   570: invokevirtual m_5776_ : ()Z
    //   573: ifne -> 603
    //   576: aload #12
    //   578: new net/minecraft/world/effect/MobEffectInstance
    //   581: dup
    //   582: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   585: invokevirtual get : ()Ljava/lang/Object;
    //   588: checkcast net/minecraft/world/effect/MobEffect
    //   591: bipush #20
    //   593: iconst_0
    //   594: iconst_0
    //   595: iconst_0
    //   596: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   599: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   602: pop
    //   603: aload_2
    //   604: instanceof net/minecraft/world/entity/LivingEntity
    //   607: ifeq -> 654
    //   610: aload_2
    //   611: checkcast net/minecraft/world/entity/LivingEntity
    //   614: astore #12
    //   616: aload #12
    //   618: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   621: invokevirtual m_5776_ : ()Z
    //   624: ifne -> 654
    //   627: aload #12
    //   629: new net/minecraft/world/effect/MobEffectInstance
    //   632: dup
    //   633: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   636: invokevirtual get : ()Ljava/lang/Object;
    //   639: checkcast net/minecraft/world/effect/MobEffect
    //   642: bipush #20
    //   644: iconst_0
    //   645: iconst_0
    //   646: iconst_0
    //   647: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   650: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   653: pop
    //   654: aload_2
    //   655: instanceof net/minecraft/world/entity/LivingEntity
    //   658: ifeq -> 705
    //   661: aload_2
    //   662: checkcast net/minecraft/world/entity/LivingEntity
    //   665: astore #12
    //   667: aload #12
    //   669: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   672: invokevirtual m_5776_ : ()Z
    //   675: ifne -> 705
    //   678: aload #12
    //   680: new net/minecraft/world/effect/MobEffectInstance
    //   683: dup
    //   684: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   687: invokevirtual get : ()Ljava/lang/Object;
    //   690: checkcast net/minecraft/world/effect/MobEffect
    //   693: bipush #20
    //   695: iconst_1
    //   696: iconst_0
    //   697: iconst_0
    //   698: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   701: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   704: pop
    //   705: aload_2
    //   706: instanceof net/minecraft/world/entity/LivingEntity
    //   709: ifeq -> 756
    //   712: aload_2
    //   713: checkcast net/minecraft/world/entity/LivingEntity
    //   716: astore #12
    //   718: aload #12
    //   720: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   723: invokevirtual m_5776_ : ()Z
    //   726: ifne -> 756
    //   729: aload #12
    //   731: new net/minecraft/world/effect/MobEffectInstance
    //   734: dup
    //   735: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   738: invokevirtual get : ()Ljava/lang/Object;
    //   741: checkcast net/minecraft/world/effect/MobEffect
    //   744: bipush #20
    //   746: iconst_1
    //   747: iconst_0
    //   748: iconst_0
    //   749: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   752: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   755: pop
    //   756: aload_2
    //   757: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   760: ldc 'skill'
    //   762: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   765: dconst_0
    //   766: dcmpl
    //   767: ifle -> 812
    //   770: aload_2
    //   771: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   774: ldc 'skill'
    //   776: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   779: ldc2_w 2719.0
    //   782: dcmpl
    //   783: ifeq -> 812
    //   786: aload_2
    //   787: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   790: ldc 'skill'
    //   792: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   795: ldc2_w 2721.0
    //   798: dcmpl
    //   799: ifeq -> 812
    //   802: aload_2
    //   803: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   806: ldc 'skill'
    //   808: dconst_0
    //   809: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   812: aload_1
    //   813: instanceof net/minecraft/world/entity/LivingEntity
    //   816: ifeq -> 875
    //   819: aload_1
    //   820: checkcast net/minecraft/world/entity/LivingEntity
    //   823: astore #12
    //   825: aload #12
    //   827: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   830: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   833: invokevirtual get : ()Ljava/lang/Object;
    //   836: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   839: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   842: ifeq -> 875
    //   845: aload #12
    //   847: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   850: invokevirtual get : ()Ljava/lang/Object;
    //   853: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   856: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   859: aload_2
    //   860: invokevirtual m_20205_ : ()F
    //   863: f2d
    //   864: ldc2_w 1.5
    //   867: dadd
    //   868: ldc2_w 0.5
    //   871: dmul
    //   872: invokevirtual m_22100_ : (D)V
    //   875: aload_3
    //   876: instanceof net/minecraft/world/entity/LivingEntity
    //   879: ifeq -> 918
    //   882: aload_3
    //   883: instanceof net/minecraft/world/entity/LivingEntity
    //   886: ifeq -> 912
    //   889: aload_3
    //   890: checkcast net/minecraft/world/entity/LivingEntity
    //   893: astore #11
    //   895: aload #11
    //   897: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   900: invokevirtual get : ()Ljava/lang/Object;
    //   903: checkcast net/minecraft/world/effect/MobEffect
    //   906: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   909: ifne -> 921
    //   912: iconst_1
    //   913: istore #4
    //   915: goto -> 921
    //   918: iconst_1
    //   919: istore #4
    //   921: iload #4
    //   923: ifeq -> 940
    //   926: aload_1
    //   927: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   930: invokevirtual m_5776_ : ()Z
    //   933: ifne -> 940
    //   936: aload_1
    //   937: invokevirtual m_146870_ : ()V
    //   940: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 4
    //   #18	-> 5
    //   #19	-> 7
    //   #20	-> 9
    //   #21	-> 12
    //   #22	-> 15
    //   #23	-> 18
    //   #24	-> 21
    //   #25	-> 35
    //   #26	-> 49
    //   #27	-> 52
    //   #28	-> 59
    //   #29	-> 66
    //   #30	-> 69
    //   #31	-> 76
    //   #32	-> 118
    //   #33	-> 121
    //   #34	-> 128
    //   #35	-> 138
    //   #36	-> 162
    //   #38	-> 184
    //   #39	-> 187
    //   #40	-> 196
    //   #41	-> 205
    //   #42	-> 215
    //   #43	-> 225
    //   #44	-> 235
    //   #45	-> 245
    //   #46	-> 260
    //   #47	-> 270
    //   #51	-> 280
    //   #52	-> 283
    //   #53	-> 300
    //   #54	-> 315
    //   #55	-> 345
    //   #57	-> 348
    //   #58	-> 359
    //   #59	-> 370
    //   #60	-> 381
    //   #62	-> 435
    //   #63	-> 438
    //   #64	-> 455
    //   #65	-> 470
    //   #69	-> 500
    //   #70	-> 524
    //   #71	-> 552
    //   #72	-> 576
    //   #73	-> 603
    //   #74	-> 627
    //   #75	-> 654
    //   #76	-> 678
    //   #77	-> 705
    //   #78	-> 729
    //   #79	-> 756
    //   #80	-> 802
    //   #82	-> 812
    //   #83	-> 845
    //   #87	-> 875
    //   #88	-> 882
    //   #89	-> 912
    //   #92	-> 918
    //   #95	-> 921
    //   #96	-> 926
    //   #97	-> 936
    //   #99	-> 940
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   151	33	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   260	20	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   187	93	12	_ent	Lnet/minecraft/world/entity/Entity;
    //   315	30	13	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   283	62	12	_ent	Lnet/minecraft/world/entity/Entity;
    //   470	30	13	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   438	62	12	_ent	Lnet/minecraft/world/entity/Entity;
    //   513	39	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   565	38	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   616	38	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   667	38	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   718	38	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   825	50	12	_livingEntity43	Lnet/minecraft/world/entity/LivingEntity;
    //   89	786	11	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   895	17	11	_livEnt45	Lnet/minecraft/world/entity/LivingEntity;
    //   0	941	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	941	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	934	2	entity_target	Lnet/minecraft/world/entity/Entity;
    //   9	932	3	entity_owner	Lnet/minecraft/world/entity/Entity;
    //   12	929	4	flag_kill	Z
    //   15	926	5	x_power	D
    //   18	923	7	y_power	D
    //   21	920	9	z_power	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIWitnessStandProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */