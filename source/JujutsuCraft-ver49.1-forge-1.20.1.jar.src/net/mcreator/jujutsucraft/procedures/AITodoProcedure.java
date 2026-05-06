package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AITodoProcedure {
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
    //   21: aload #7
    //   23: invokevirtual m_6084_ : ()Z
    //   26: ifeq -> 946
    //   29: aload_0
    //   30: dload_1
    //   31: dload_3
    //   32: dload #5
    //   34: aload #7
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   39: aload #7
    //   41: instanceof net/mcreator/jujutsucraft/entity/TodoAoiEntity
    //   44: ifeq -> 57
    //   47: aload_0
    //   48: dload_1
    //   49: dload_3
    //   50: dload #5
    //   52: aload #7
    //   54: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   57: ldc2_w 11.0
    //   60: dstore #10
    //   62: ldc2_w 3.0
    //   65: dstore #12
    //   67: aload #7
    //   69: instanceof net/minecraft/world/entity/LivingEntity
    //   72: ifeq -> 93
    //   75: aload #7
    //   77: checkcast net/minecraft/world/entity/LivingEntity
    //   80: astore #18
    //   82: aload #18
    //   84: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   87: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   90: ifne -> 142
    //   93: aload #7
    //   95: instanceof net/minecraft/world/entity/LivingEntity
    //   98: ifeq -> 142
    //   101: aload #7
    //   103: checkcast net/minecraft/world/entity/LivingEntity
    //   106: astore #19
    //   108: aload #19
    //   110: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   113: invokevirtual m_5776_ : ()Z
    //   116: ifne -> 142
    //   119: aload #19
    //   121: new net/minecraft/world/effect/MobEffectInstance
    //   124: dup
    //   125: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   128: ldc 2147483647
    //   130: dload #10
    //   132: d2i
    //   133: iconst_0
    //   134: iconst_0
    //   135: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   138: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   141: pop
    //   142: aload #7
    //   144: instanceof net/minecraft/world/entity/LivingEntity
    //   147: ifeq -> 168
    //   150: aload #7
    //   152: checkcast net/minecraft/world/entity/LivingEntity
    //   155: astore #18
    //   157: aload #18
    //   159: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   162: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   165: ifne -> 217
    //   168: aload #7
    //   170: instanceof net/minecraft/world/entity/LivingEntity
    //   173: ifeq -> 217
    //   176: aload #7
    //   178: checkcast net/minecraft/world/entity/LivingEntity
    //   181: astore #19
    //   183: aload #19
    //   185: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   188: invokevirtual m_5776_ : ()Z
    //   191: ifne -> 217
    //   194: aload #19
    //   196: new net/minecraft/world/effect/MobEffectInstance
    //   199: dup
    //   200: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   203: ldc 2147483647
    //   205: dload #12
    //   207: d2i
    //   208: iconst_0
    //   209: iconst_0
    //   210: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   213: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   216: pop
    //   217: aload #7
    //   219: instanceof net/minecraft/world/entity/Mob
    //   222: ifeq -> 240
    //   225: aload #7
    //   227: checkcast net/minecraft/world/entity/Mob
    //   230: astore #18
    //   232: aload #18
    //   234: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   237: goto -> 241
    //   240: aconst_null
    //   241: instanceof net/minecraft/world/entity/LivingEntity
    //   244: ifeq -> 935
    //   247: aload #7
    //   249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   252: ldc 'cnt_x'
    //   254: aload #7
    //   256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   259: ldc 'cnt_x'
    //   261: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   264: dconst_1
    //   265: dadd
    //   266: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   269: aload #7
    //   271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   274: ldc 'cnt_x'
    //   276: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   279: ldc2_w 10.0
    //   282: dcmpl
    //   283: ifle -> 946
    //   286: aload #7
    //   288: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   291: ldc 'skill'
    //   293: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   296: dconst_0
    //   297: dcmpl
    //   298: ifne -> 946
    //   301: aload #7
    //   303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   306: ldc 'cnt_x'
    //   308: dconst_0
    //   309: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   312: aload #7
    //   314: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   317: aload #7
    //   319: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   322: dstore #16
    //   324: aload #7
    //   326: instanceof net/mcreator/jujutsucraft/entity/TodoAoiEntity
    //   329: ifeq -> 537
    //   332: aload #7
    //   334: instanceof net/minecraft/world/entity/LivingEntity
    //   337: ifeq -> 364
    //   340: aload #7
    //   342: checkcast net/minecraft/world/entity/LivingEntity
    //   345: astore #19
    //   347: aload #19
    //   349: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   352: invokevirtual get : ()Ljava/lang/Object;
    //   355: checkcast net/minecraft/world/effect/MobEffect
    //   358: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   361: ifne -> 537
    //   364: invokestatic random : ()D
    //   367: ldc2_w 0.05
    //   370: dcmpg
    //   371: ifge -> 537
    //   374: aload #7
    //   376: instanceof net/minecraft/world/entity/LivingEntity
    //   379: ifeq -> 406
    //   382: aload #7
    //   384: checkcast net/minecraft/world/entity/LivingEntity
    //   387: astore #20
    //   389: aload #20
    //   391: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   394: invokevirtual get : ()Ljava/lang/Object;
    //   397: checkcast net/minecraft/world/effect/MobEffect
    //   400: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   403: ifne -> 537
    //   406: aload #7
    //   408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   411: ldc 'skill'
    //   413: ldc 2015.0
    //   415: invokestatic round : (F)I
    //   418: i2d
    //   419: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   422: ldc2_w 300.0
    //   425: dstore #14
    //   427: aload #7
    //   429: instanceof net/minecraft/world/entity/LivingEntity
    //   432: ifeq -> 480
    //   435: aload #7
    //   437: checkcast net/minecraft/world/entity/LivingEntity
    //   440: astore #23
    //   442: aload #23
    //   444: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   447: invokevirtual m_5776_ : ()Z
    //   450: ifne -> 480
    //   453: aload #23
    //   455: new net/minecraft/world/effect/MobEffectInstance
    //   458: dup
    //   459: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   462: invokevirtual get : ()Ljava/lang/Object;
    //   465: checkcast net/minecraft/world/effect/MobEffect
    //   468: ldc 2147483647
    //   470: iconst_0
    //   471: iconst_0
    //   472: iconst_0
    //   473: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   476: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   479: pop
    //   480: aload #7
    //   482: instanceof net/minecraft/world/entity/LivingEntity
    //   485: ifeq -> 534
    //   488: aload #7
    //   490: checkcast net/minecraft/world/entity/LivingEntity
    //   493: astore #23
    //   495: aload #23
    //   497: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   500: invokevirtual m_5776_ : ()Z
    //   503: ifne -> 534
    //   506: aload #23
    //   508: new net/minecraft/world/effect/MobEffectInstance
    //   511: dup
    //   512: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   515: invokevirtual get : ()Ljava/lang/Object;
    //   518: checkcast net/minecraft/world/effect/MobEffect
    //   521: dload #14
    //   523: d2i
    //   524: iconst_0
    //   525: iconst_0
    //   526: iconst_0
    //   527: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   530: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   533: pop
    //   534: goto -> 946
    //   537: aload #7
    //   539: instanceof net/mcreator/jujutsucraft/entity/TodoAoiEntity
    //   542: ifeq -> 736
    //   545: aload #7
    //   547: instanceof net/minecraft/world/entity/LivingEntity
    //   550: ifeq -> 577
    //   553: aload #7
    //   555: checkcast net/minecraft/world/entity/LivingEntity
    //   558: astore #21
    //   560: aload #21
    //   562: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   565: invokevirtual get : ()Ljava/lang/Object;
    //   568: checkcast net/minecraft/world/effect/MobEffect
    //   571: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   574: ifne -> 736
    //   577: invokestatic random : ()D
    //   580: ldc2_w 0.2
    //   583: dcmpg
    //   584: ifge -> 736
    //   587: dload #16
    //   589: ldc2_w 8.0
    //   592: dcmpl
    //   593: ifle -> 736
    //   596: dload #16
    //   598: ldc2_w 24.0
    //   601: dcmpg
    //   602: ifge -> 736
    //   605: aload #7
    //   607: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   610: ldc 'skill'
    //   612: ldc 2006.0
    //   614: invokestatic round : (F)I
    //   617: i2d
    //   618: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   621: ldc2_w 50.0
    //   624: dstore #14
    //   626: aload #7
    //   628: instanceof net/minecraft/world/entity/LivingEntity
    //   631: ifeq -> 679
    //   634: aload #7
    //   636: checkcast net/minecraft/world/entity/LivingEntity
    //   639: astore #23
    //   641: aload #23
    //   643: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   646: invokevirtual m_5776_ : ()Z
    //   649: ifne -> 679
    //   652: aload #23
    //   654: new net/minecraft/world/effect/MobEffectInstance
    //   657: dup
    //   658: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   661: invokevirtual get : ()Ljava/lang/Object;
    //   664: checkcast net/minecraft/world/effect/MobEffect
    //   667: ldc 2147483647
    //   669: iconst_0
    //   670: iconst_0
    //   671: iconst_0
    //   672: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   675: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   678: pop
    //   679: aload #7
    //   681: instanceof net/minecraft/world/entity/LivingEntity
    //   684: ifeq -> 733
    //   687: aload #7
    //   689: checkcast net/minecraft/world/entity/LivingEntity
    //   692: astore #23
    //   694: aload #23
    //   696: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   699: invokevirtual m_5776_ : ()Z
    //   702: ifne -> 733
    //   705: aload #23
    //   707: new net/minecraft/world/effect/MobEffectInstance
    //   710: dup
    //   711: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   714: invokevirtual get : ()Ljava/lang/Object;
    //   717: checkcast net/minecraft/world/effect/MobEffect
    //   720: dload #14
    //   722: d2i
    //   723: iconst_0
    //   724: iconst_0
    //   725: iconst_0
    //   726: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   729: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   732: pop
    //   733: goto -> 946
    //   736: aload #7
    //   738: instanceof net/mcreator/jujutsucraft/entity/TodoAoiEntity
    //   741: ifeq -> 926
    //   744: aload #7
    //   746: instanceof net/minecraft/world/entity/LivingEntity
    //   749: ifeq -> 776
    //   752: aload #7
    //   754: checkcast net/minecraft/world/entity/LivingEntity
    //   757: astore #22
    //   759: aload #22
    //   761: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   764: invokevirtual get : ()Ljava/lang/Object;
    //   767: checkcast net/minecraft/world/effect/MobEffect
    //   770: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   773: ifne -> 926
    //   776: invokestatic random : ()D
    //   779: ldc2_w 0.2
    //   782: dcmpg
    //   783: ifge -> 926
    //   786: dload #16
    //   788: ldc2_w 8.0
    //   791: dcmpg
    //   792: ifge -> 926
    //   795: aload #7
    //   797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   800: ldc 'skill'
    //   802: ldc 2007.0
    //   804: invokestatic round : (F)I
    //   807: i2d
    //   808: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   811: ldc2_w 50.0
    //   814: dstore #14
    //   816: aload #7
    //   818: instanceof net/minecraft/world/entity/LivingEntity
    //   821: ifeq -> 869
    //   824: aload #7
    //   826: checkcast net/minecraft/world/entity/LivingEntity
    //   829: astore #23
    //   831: aload #23
    //   833: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   836: invokevirtual m_5776_ : ()Z
    //   839: ifne -> 869
    //   842: aload #23
    //   844: new net/minecraft/world/effect/MobEffectInstance
    //   847: dup
    //   848: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   851: invokevirtual get : ()Ljava/lang/Object;
    //   854: checkcast net/minecraft/world/effect/MobEffect
    //   857: ldc 2147483647
    //   859: iconst_0
    //   860: iconst_0
    //   861: iconst_0
    //   862: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   865: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   868: pop
    //   869: aload #7
    //   871: instanceof net/minecraft/world/entity/LivingEntity
    //   874: ifeq -> 923
    //   877: aload #7
    //   879: checkcast net/minecraft/world/entity/LivingEntity
    //   882: astore #23
    //   884: aload #23
    //   886: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   889: invokevirtual m_5776_ : ()Z
    //   892: ifne -> 923
    //   895: aload #23
    //   897: new net/minecraft/world/effect/MobEffectInstance
    //   900: dup
    //   901: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   904: invokevirtual get : ()Ljava/lang/Object;
    //   907: checkcast net/minecraft/world/effect/MobEffect
    //   910: dload #14
    //   912: d2i
    //   913: iconst_0
    //   914: iconst_0
    //   915: iconst_0
    //   916: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   919: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   922: pop
    //   923: goto -> 946
    //   926: aload_0
    //   927: aload #7
    //   929: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   932: goto -> 946
    //   935: aload #7
    //   937: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   940: ldc 'cnt_x'
    //   942: dconst_0
    //   943: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   946: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #15	-> 0
    //   #16	-> 5
    //   #17	-> 6
    //   #18	-> 9
    //   #19	-> 12
    //   #20	-> 15
    //   #21	-> 18
    //   #22	-> 21
    //   #23	-> 29
    //   #24	-> 39
    //   #25	-> 47
    //   #27	-> 57
    //   #28	-> 62
    //   #29	-> 67
    //   #30	-> 93
    //   #31	-> 119
    //   #33	-> 142
    //   #34	-> 168
    //   #35	-> 194
    //   #37	-> 217
    //   #38	-> 247
    //   #39	-> 269
    //   #40	-> 301
    //   #41	-> 312
    //   #42	-> 317
    //   #43	-> 324
    //   #44	-> 382
    //   #45	-> 406
    //   #46	-> 422
    //   #47	-> 427
    //   #48	-> 453
    //   #49	-> 480
    //   #50	-> 506
    //   #51	-> 537
    //   #52	-> 605
    //   #53	-> 621
    //   #54	-> 626
    //   #55	-> 652
    //   #56	-> 679
    //   #57	-> 705
    //   #58	-> 736
    //   #59	-> 795
    //   #60	-> 811
    //   #61	-> 816
    //   #62	-> 842
    //   #63	-> 869
    //   #64	-> 895
    //   #66	-> 926
    //   #70	-> 935
    //   #73	-> 946
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   82	11	18	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   108	34	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   157	11	18	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   183	34	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   232	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   347	17	19	_livEnt14	Lnet/minecraft/world/entity/LivingEntity;
    //   389	17	20	_livEnt15	Lnet/minecraft/world/entity/LivingEntity;
    //   442	38	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   495	39	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   560	17	21	_livEnt20	Lnet/minecraft/world/entity/LivingEntity;
    //   641	38	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   694	39	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   759	17	22	_livEnt25	Lnet/minecraft/world/entity/LivingEntity;
    //   831	38	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   884	39	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	947	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	947	1	x	D
    //   0	947	3	y	D
    //   0	947	5	z	D
    //   0	947	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	938	8	rnd	D
    //   12	935	10	lv_st	D
    //   15	932	12	lv_df	D
    //   18	929	14	tick	D
    //   21	926	16	distance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AITodoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */