package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIBlueRedProcedure {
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
    //   22: iconst_0
    //   23: istore #14
    //   25: iconst_0
    //   26: istore #15
    //   28: iconst_0
    //   29: istore #16
    //   31: aconst_null
    //   32: astore #17
    //   34: aload_0
    //   35: aload_1
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   39: ifeq -> 779
    //   42: aload_0
    //   43: aload_1
    //   44: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   47: ldc 'OWNER_UUID'
    //   49: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   52: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   55: astore #17
    //   57: iconst_0
    //   58: istore #14
    //   60: aload_1
    //   61: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   64: ldc 'NameRanged_ranged'
    //   66: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   69: dconst_0
    //   70: dcmpl
    //   71: ifeq -> 793
    //   74: aload_1
    //   75: instanceof net/mcreator/jujutsucraft/entity/RedEntity
    //   78: ifeq -> 107
    //   81: aload_1
    //   82: checkcast net/mcreator/jujutsucraft/entity/RedEntity
    //   85: astore #18
    //   87: aload #18
    //   89: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   92: getstatic net/mcreator/jujutsucraft/entity/RedEntity.DATA_flag_purple : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   95: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   98: checkcast java/lang/Boolean
    //   101: invokevirtual booleanValue : ()Z
    //   104: ifne -> 140
    //   107: aload_1
    //   108: instanceof net/mcreator/jujutsucraft/entity/BlueEntity
    //   111: ifeq -> 360
    //   114: aload_1
    //   115: checkcast net/mcreator/jujutsucraft/entity/BlueEntity
    //   118: astore #19
    //   120: aload #19
    //   122: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   125: getstatic net/mcreator/jujutsucraft/entity/BlueEntity.DATA_flag_purple : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   128: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   131: checkcast java/lang/Boolean
    //   134: invokevirtual booleanValue : ()Z
    //   137: ifeq -> 360
    //   140: aload_1
    //   141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   144: ldc 'NameRanged_ranged'
    //   146: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   149: aload #17
    //   151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   154: ldc 'NameRanged'
    //   156: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   159: dcmpl
    //   160: ifne -> 757
    //   163: iconst_1
    //   164: istore #14
    //   166: aload_1
    //   167: new net/minecraft/world/phys/Vec3
    //   170: dup
    //   171: aload #17
    //   173: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   176: invokevirtual m_7096_ : ()D
    //   179: aload #17
    //   181: invokevirtual m_20096_ : ()Z
    //   184: ifeq -> 191
    //   187: dconst_0
    //   188: goto -> 199
    //   191: aload #17
    //   193: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   196: invokevirtual m_7098_ : ()D
    //   199: aload #17
    //   201: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   204: invokevirtual m_7094_ : ()D
    //   207: invokespecial <init> : (DDD)V
    //   210: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   213: aload_1
    //   214: astore #20
    //   216: aload #20
    //   218: aload #17
    //   220: invokevirtual m_146908_ : ()F
    //   223: invokevirtual m_146922_ : (F)V
    //   226: aload #20
    //   228: aload #17
    //   230: invokevirtual m_146909_ : ()F
    //   233: invokevirtual m_146926_ : (F)V
    //   236: aload #20
    //   238: aload #20
    //   240: invokevirtual m_146908_ : ()F
    //   243: invokevirtual m_5618_ : (F)V
    //   246: aload #20
    //   248: aload #20
    //   250: invokevirtual m_146908_ : ()F
    //   253: invokevirtual m_5616_ : (F)V
    //   256: aload #20
    //   258: aload #20
    //   260: invokevirtual m_146908_ : ()F
    //   263: putfield f_19859_ : F
    //   266: aload #20
    //   268: aload #20
    //   270: invokevirtual m_146909_ : ()F
    //   273: putfield f_19860_ : F
    //   276: aload #20
    //   278: instanceof net/minecraft/world/entity/LivingEntity
    //   281: ifeq -> 311
    //   284: aload #20
    //   286: checkcast net/minecraft/world/entity/LivingEntity
    //   289: astore #21
    //   291: aload #21
    //   293: aload #21
    //   295: invokevirtual m_146908_ : ()F
    //   298: putfield f_20884_ : F
    //   301: aload #21
    //   303: aload #21
    //   305: invokevirtual m_146908_ : ()F
    //   308: putfield f_20886_ : F
    //   311: aload #17
    //   313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   316: ldc 'cnt1'
    //   318: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   321: ldc2_w 18.0
    //   324: dcmpl
    //   325: ifge -> 343
    //   328: aload #17
    //   330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   333: ldc 'skill'
    //   335: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   338: dconst_0
    //   339: dcmpl
    //   340: ifne -> 757
    //   343: aload_1
    //   344: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   347: invokevirtual m_5776_ : ()Z
    //   350: ifne -> 757
    //   353: aload_1
    //   354: invokevirtual m_146870_ : ()V
    //   357: goto -> 757
    //   360: aload_1
    //   361: instanceof net/mcreator/jujutsucraft/entity/RedEntity
    //   364: ifeq -> 400
    //   367: aload_1
    //   368: instanceof net/mcreator/jujutsucraft/entity/RedEntity
    //   371: ifeq -> 440
    //   374: aload_1
    //   375: checkcast net/mcreator/jujutsucraft/entity/RedEntity
    //   378: astore #20
    //   380: aload #20
    //   382: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   385: getstatic net/mcreator/jujutsucraft/entity/RedEntity.DATA_flag_start : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   388: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   391: checkcast java/lang/Boolean
    //   394: invokevirtual booleanValue : ()Z
    //   397: ifeq -> 440
    //   400: aload_1
    //   401: instanceof net/mcreator/jujutsucraft/entity/BlueEntity
    //   404: ifeq -> 754
    //   407: aload_1
    //   408: instanceof net/mcreator/jujutsucraft/entity/BlueEntity
    //   411: ifeq -> 440
    //   414: aload_1
    //   415: checkcast net/mcreator/jujutsucraft/entity/BlueEntity
    //   418: astore #21
    //   420: aload #21
    //   422: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   425: getstatic net/mcreator/jujutsucraft/entity/BlueEntity.DATA_flag_start : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   428: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   431: checkcast java/lang/Boolean
    //   434: invokevirtual booleanValue : ()Z
    //   437: ifne -> 754
    //   440: aload_1
    //   441: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   444: ldc 'NameRanged_ranged'
    //   446: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   449: aload #17
    //   451: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   454: ldc 'NameRanged'
    //   456: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   459: dcmpl
    //   460: ifne -> 757
    //   463: iconst_1
    //   464: istore #14
    //   466: aload_1
    //   467: instanceof net/mcreator/jujutsucraft/entity/RedEntity
    //   470: ifeq -> 659
    //   473: aload_1
    //   474: new net/minecraft/world/phys/Vec3
    //   477: dup
    //   478: aload #17
    //   480: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   483: invokevirtual m_7096_ : ()D
    //   486: aload #17
    //   488: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   491: invokevirtual m_7098_ : ()D
    //   494: aload #17
    //   496: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   499: invokevirtual m_7094_ : ()D
    //   502: invokespecial <init> : (DDD)V
    //   505: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   508: aload_1
    //   509: astore #22
    //   511: aload #22
    //   513: aload #17
    //   515: invokevirtual m_146908_ : ()F
    //   518: invokevirtual m_146922_ : (F)V
    //   521: aload #22
    //   523: aload #17
    //   525: invokevirtual m_146909_ : ()F
    //   528: invokevirtual m_146926_ : (F)V
    //   531: aload #22
    //   533: aload #22
    //   535: invokevirtual m_146908_ : ()F
    //   538: invokevirtual m_5618_ : (F)V
    //   541: aload #22
    //   543: aload #22
    //   545: invokevirtual m_146908_ : ()F
    //   548: invokevirtual m_5616_ : (F)V
    //   551: aload #22
    //   553: aload #22
    //   555: invokevirtual m_146908_ : ()F
    //   558: putfield f_19859_ : F
    //   561: aload #22
    //   563: aload #22
    //   565: invokevirtual m_146909_ : ()F
    //   568: putfield f_19860_ : F
    //   571: aload #22
    //   573: instanceof net/minecraft/world/entity/LivingEntity
    //   576: ifeq -> 606
    //   579: aload #22
    //   581: checkcast net/minecraft/world/entity/LivingEntity
    //   584: astore #23
    //   586: aload #23
    //   588: aload #23
    //   590: invokevirtual m_146908_ : ()F
    //   593: putfield f_20884_ : F
    //   596: aload #23
    //   598: aload #23
    //   600: invokevirtual m_146908_ : ()F
    //   603: putfield f_20886_ : F
    //   606: aload_1
    //   607: invokevirtual m_6084_ : ()Z
    //   610: ifeq -> 628
    //   613: aload #17
    //   615: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   618: ldc 'skill'
    //   620: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   623: dconst_0
    //   624: dcmpl
    //   625: ifne -> 694
    //   628: aload_1
    //   629: instanceof net/mcreator/jujutsucraft/entity/RedEntity
    //   632: ifeq -> 656
    //   635: aload_1
    //   636: checkcast net/mcreator/jujutsucraft/entity/RedEntity
    //   639: astore #22
    //   641: aload #22
    //   643: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   646: getstatic net/mcreator/jujutsucraft/entity/RedEntity.DATA_flag_start : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   649: iconst_1
    //   650: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   653: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   656: goto -> 694
    //   659: aload_1
    //   660: instanceof net/mcreator/jujutsucraft/entity/BlueEntity
    //   663: ifeq -> 694
    //   666: aload_1
    //   667: instanceof net/mcreator/jujutsucraft/entity/BlueEntity
    //   670: ifeq -> 694
    //   673: aload_1
    //   674: checkcast net/mcreator/jujutsucraft/entity/BlueEntity
    //   677: astore #22
    //   679: aload #22
    //   681: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   684: getstatic net/mcreator/jujutsucraft/entity/BlueEntity.DATA_flag_start : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   687: iconst_1
    //   688: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   691: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   694: aload_1
    //   695: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   698: ldc 'x_power'
    //   700: aload #17
    //   702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   705: ldc 'x_power'
    //   707: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   710: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   713: aload_1
    //   714: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   717: ldc 'y_power'
    //   719: aload #17
    //   721: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   724: ldc 'y_power'
    //   726: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   729: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   732: aload_1
    //   733: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   736: ldc 'z_power'
    //   738: aload #17
    //   740: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   743: ldc 'z_power'
    //   745: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   748: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   751: goto -> 757
    //   754: iconst_1
    //   755: istore #14
    //   757: iload #14
    //   759: ifne -> 793
    //   762: aload_1
    //   763: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   766: invokevirtual m_5776_ : ()Z
    //   769: ifne -> 793
    //   772: aload_1
    //   773: invokevirtual m_146870_ : ()V
    //   776: goto -> 793
    //   779: aload_1
    //   780: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   783: invokevirtual m_5776_ : ()Z
    //   786: ifne -> 793
    //   789: aload_1
    //   790: invokevirtual m_146870_ : ()V
    //   793: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #13	-> 0
    //   #14	-> 4
    //   #15	-> 5
    //   #16	-> 7
    //   #17	-> 10
    //   #18	-> 13
    //   #19	-> 16
    //   #20	-> 19
    //   #21	-> 22
    //   #22	-> 25
    //   #23	-> 28
    //   #24	-> 31
    //   #25	-> 34
    //   #26	-> 42
    //   #27	-> 57
    //   #28	-> 60
    //   #29	-> 74
    //   #30	-> 140
    //   #31	-> 163
    //   #32	-> 166
    //   #34	-> 213
    //   #35	-> 216
    //   #36	-> 226
    //   #37	-> 236
    //   #38	-> 246
    //   #39	-> 256
    //   #40	-> 266
    //   #41	-> 276
    //   #42	-> 291
    //   #43	-> 301
    //   #46	-> 311
    //   #47	-> 343
    //   #48	-> 353
    //   #52	-> 360
    //   #53	-> 414
    //   #54	-> 440
    //   #55	-> 463
    //   #56	-> 466
    //   #57	-> 473
    //   #59	-> 508
    //   #60	-> 511
    //   #61	-> 521
    //   #62	-> 531
    //   #63	-> 541
    //   #64	-> 551
    //   #65	-> 561
    //   #66	-> 571
    //   #67	-> 586
    //   #68	-> 596
    //   #71	-> 606
    //   #72	-> 628
    //   #73	-> 641
    //   #75	-> 659
    //   #76	-> 666
    //   #77	-> 679
    //   #79	-> 694
    //   #80	-> 713
    //   #81	-> 732
    //   #84	-> 754
    //   #87	-> 757
    //   #88	-> 762
    //   #89	-> 772
    //   #93	-> 779
    //   #94	-> 789
    //   #96	-> 793
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   87	20	18	_datEntL3	Lnet/mcreator/jujutsucraft/entity/RedEntity;
    //   120	20	19	_datEntL4	Lnet/mcreator/jujutsucraft/entity/BlueEntity;
    //   291	20	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   216	95	20	_ent	Lnet/minecraft/world/entity/Entity;
    //   380	20	20	_datEntL19	Lnet/mcreator/jujutsucraft/entity/RedEntity;
    //   420	20	21	_datEntL21	Lnet/mcreator/jujutsucraft/entity/BlueEntity;
    //   586	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   511	95	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   641	15	22	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/RedEntity;
    //   679	15	22	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/BlueEntity;
    //   0	794	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	794	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	787	2	x_pos	D
    //   10	784	4	y_pos	D
    //   13	781	6	z_pos	D
    //   16	778	8	yaw	D
    //   19	775	10	pitch	D
    //   22	772	12	num1	D
    //   25	769	14	logic_a	Z
    //   28	766	15	logic_despawn	Z
    //   31	763	16	logic_attack	Z
    //   34	760	17	entity_a	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIBlueRedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */