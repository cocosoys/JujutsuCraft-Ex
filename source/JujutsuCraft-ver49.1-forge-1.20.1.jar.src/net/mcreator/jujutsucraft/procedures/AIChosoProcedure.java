package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIChosoProcedure {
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
    //   33: aload #7
    //   35: instanceof net/mcreator/jujutsucraft/entity/ChosoEntity
    //   38: istore #8
    //   40: aload #7
    //   42: invokevirtual m_6084_ : ()Z
    //   45: ifeq -> 972
    //   48: aload #7
    //   50: invokevirtual m_20071_ : ()Z
    //   53: ifeq -> 133
    //   56: aload #7
    //   58: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   61: ldc 'COOLDOWN_TICKS'
    //   63: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   66: dstore #22
    //   68: aload #7
    //   70: instanceof net/minecraft/world/entity/LivingEntity
    //   73: ifeq -> 121
    //   76: aload #7
    //   78: checkcast net/minecraft/world/entity/LivingEntity
    //   81: astore #24
    //   83: aload #24
    //   85: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   88: invokevirtual m_5776_ : ()Z
    //   91: ifne -> 121
    //   94: aload #24
    //   96: new net/minecraft/world/effect/MobEffectInstance
    //   99: dup
    //   100: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   103: invokevirtual get : ()Ljava/lang/Object;
    //   106: checkcast net/minecraft/world/effect/MobEffect
    //   109: bipush #20
    //   111: iconst_0
    //   112: iconst_0
    //   113: iconst_0
    //   114: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   117: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   120: pop
    //   121: aload #7
    //   123: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   126: ldc 'COOLDOWN_TICKS'
    //   128: dload #22
    //   130: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   133: aload_0
    //   134: dload_1
    //   135: dload_3
    //   136: dload #5
    //   138: aload #7
    //   140: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   143: iload #8
    //   145: ifeq -> 161
    //   148: ldc2_w 11.0
    //   151: dstore #12
    //   153: ldc2_w 3.0
    //   156: dstore #14
    //   158: goto -> 171
    //   161: ldc2_w 8.0
    //   164: dstore #12
    //   166: ldc2_w 2.0
    //   169: dstore #14
    //   171: aload #7
    //   173: instanceof net/minecraft/world/entity/LivingEntity
    //   176: ifeq -> 197
    //   179: aload #7
    //   181: checkcast net/minecraft/world/entity/LivingEntity
    //   184: astore #24
    //   186: aload #24
    //   188: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   191: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   194: ifne -> 246
    //   197: aload #7
    //   199: instanceof net/minecraft/world/entity/LivingEntity
    //   202: ifeq -> 246
    //   205: aload #7
    //   207: checkcast net/minecraft/world/entity/LivingEntity
    //   210: astore #25
    //   212: aload #25
    //   214: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   217: invokevirtual m_5776_ : ()Z
    //   220: ifne -> 246
    //   223: aload #25
    //   225: new net/minecraft/world/effect/MobEffectInstance
    //   228: dup
    //   229: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   232: ldc 2147483647
    //   234: dload #12
    //   236: d2i
    //   237: iconst_0
    //   238: iconst_0
    //   239: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   242: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   245: pop
    //   246: aload #7
    //   248: instanceof net/minecraft/world/entity/LivingEntity
    //   251: ifeq -> 272
    //   254: aload #7
    //   256: checkcast net/minecraft/world/entity/LivingEntity
    //   259: astore #24
    //   261: aload #24
    //   263: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   266: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   269: ifne -> 321
    //   272: aload #7
    //   274: instanceof net/minecraft/world/entity/LivingEntity
    //   277: ifeq -> 321
    //   280: aload #7
    //   282: checkcast net/minecraft/world/entity/LivingEntity
    //   285: astore #25
    //   287: aload #25
    //   289: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   292: invokevirtual m_5776_ : ()Z
    //   295: ifne -> 321
    //   298: aload #25
    //   300: new net/minecraft/world/effect/MobEffectInstance
    //   303: dup
    //   304: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   307: ldc 2147483647
    //   309: dload #14
    //   311: d2i
    //   312: iconst_0
    //   313: iconst_0
    //   314: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   317: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   320: pop
    //   321: aload #7
    //   323: instanceof net/minecraft/world/entity/Mob
    //   326: ifeq -> 344
    //   329: aload #7
    //   331: checkcast net/minecraft/world/entity/Mob
    //   334: astore #24
    //   336: aload #24
    //   338: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   341: goto -> 345
    //   344: aconst_null
    //   345: instanceof net/minecraft/world/entity/LivingEntity
    //   348: ifeq -> 961
    //   351: aload #7
    //   353: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   356: ldc 'cnt_x'
    //   358: aload #7
    //   360: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   363: ldc 'cnt_x'
    //   365: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   368: dconst_1
    //   369: dadd
    //   370: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   373: aload #7
    //   375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   378: ldc 'cnt_x'
    //   380: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   383: ldc2_w 10.0
    //   386: dcmpl
    //   387: ifle -> 972
    //   390: aload #7
    //   392: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   395: ldc 'skill'
    //   397: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   400: dconst_0
    //   401: dcmpl
    //   402: ifne -> 972
    //   405: aload #7
    //   407: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   410: ldc 'cnt_x'
    //   412: dconst_0
    //   413: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   416: aload #7
    //   418: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   421: dconst_0
    //   422: dstore #18
    //   424: aload #7
    //   426: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   429: dstore #20
    //   431: aload_0
    //   432: dload_1
    //   433: dload_3
    //   434: dload #5
    //   436: aload #7
    //   438: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   441: istore #9
    //   443: iconst_0
    //   444: istore #25
    //   446: iload #25
    //   448: sipush #128
    //   451: if_icmpge -> 799
    //   454: ldc2_w 4
    //   457: invokestatic random : ()D
    //   460: ldc2_w 15.0
    //   463: dmul
    //   464: invokestatic round : (D)J
    //   467: ladd
    //   468: l2d
    //   469: dstore #10
    //   471: dload #18
    //   473: dconst_1
    //   474: dadd
    //   475: dstore #18
    //   477: dload #10
    //   479: ldc2_w 5.0
    //   482: dcmpl
    //   483: ifne -> 503
    //   486: ldc2_w 60.0
    //   489: dstore #16
    //   491: dload #20
    //   493: ldc2_w 8.0
    //   496: dcmpg
    //   497: ifge -> 799
    //   500: goto -> 793
    //   503: dload #10
    //   505: ldc2_w 6.0
    //   508: dcmpl
    //   509: ifne -> 545
    //   512: ldc2_w 10.0
    //   515: dstore #16
    //   517: iload #8
    //   519: ifne -> 525
    //   522: goto -> 793
    //   525: dload #20
    //   527: ldc2_w 5.0
    //   530: dcmpg
    //   531: ifge -> 537
    //   534: goto -> 793
    //   537: iload #9
    //   539: ifeq -> 799
    //   542: goto -> 793
    //   545: dload #10
    //   547: ldc2_w 7.0
    //   550: dcmpl
    //   551: ifne -> 571
    //   554: ldc2_w 100.0
    //   557: dstore #16
    //   559: dload #20
    //   561: ldc2_w 5.0
    //   564: dcmpg
    //   565: ifge -> 799
    //   568: goto -> 793
    //   571: dload #10
    //   573: ldc2_w 8.0
    //   576: dcmpl
    //   577: ifne -> 613
    //   580: ldc2_w 50.0
    //   583: dstore #16
    //   585: iload #8
    //   587: ifne -> 593
    //   590: goto -> 793
    //   593: dload #20
    //   595: ldc2_w 8.0
    //   598: dcmpl
    //   599: ifle -> 605
    //   602: goto -> 793
    //   605: iload #9
    //   607: ifne -> 799
    //   610: goto -> 793
    //   613: dload #10
    //   615: ldc2_w 16.0
    //   618: dcmpl
    //   619: ifne -> 711
    //   622: ldc2_w 200.0
    //   625: dstore #16
    //   627: iload #8
    //   629: ifne -> 635
    //   632: goto -> 793
    //   635: invokestatic random : ()D
    //   638: ldc2_w 0.25
    //   641: dcmpl
    //   642: ifle -> 648
    //   645: goto -> 793
    //   648: aload #7
    //   650: instanceof net/minecraft/world/entity/LivingEntity
    //   653: ifeq -> 671
    //   656: aload #7
    //   658: checkcast net/minecraft/world/entity/LivingEntity
    //   661: astore #26
    //   663: aload #26
    //   665: invokevirtual m_21223_ : ()F
    //   668: goto -> 673
    //   671: ldc -1.0
    //   673: f2d
    //   674: aload #7
    //   676: instanceof net/minecraft/world/entity/LivingEntity
    //   679: ifeq -> 697
    //   682: aload #7
    //   684: checkcast net/minecraft/world/entity/LivingEntity
    //   687: astore #27
    //   689: aload #27
    //   691: invokevirtual m_21233_ : ()F
    //   694: goto -> 699
    //   697: ldc -1.0
    //   699: f2d
    //   700: ldc2_w 0.5
    //   703: dmul
    //   704: dcmpl
    //   705: ifle -> 799
    //   708: goto -> 793
    //   711: dload #10
    //   713: ldc2_w 18.0
    //   716: dcmpl
    //   717: ifne -> 793
    //   720: ldc2_w 75.0
    //   723: dstore #16
    //   725: iload #8
    //   727: ifne -> 733
    //   730: goto -> 793
    //   733: aload #7
    //   735: instanceof net/minecraft/world/entity/LivingEntity
    //   738: ifeq -> 756
    //   741: aload #7
    //   743: checkcast net/minecraft/world/entity/LivingEntity
    //   746: astore #26
    //   748: aload #26
    //   750: invokevirtual m_21223_ : ()F
    //   753: goto -> 758
    //   756: ldc -1.0
    //   758: f2d
    //   759: aload #7
    //   761: instanceof net/minecraft/world/entity/LivingEntity
    //   764: ifeq -> 782
    //   767: aload #7
    //   769: checkcast net/minecraft/world/entity/LivingEntity
    //   772: astore #27
    //   774: aload #27
    //   776: invokevirtual m_21233_ : ()F
    //   779: goto -> 784
    //   782: ldc -1.0
    //   784: f2d
    //   785: ldc2_w 0.5
    //   788: dmul
    //   789: dcmpl
    //   790: ifle -> 799
    //   793: iinc #25, 1
    //   796: goto -> 446
    //   799: aload #7
    //   801: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   804: ifeq -> 952
    //   807: invokestatic random : ()D
    //   810: ldc2_w 0.5
    //   813: dcmpg
    //   814: ifge -> 952
    //   817: dload #18
    //   819: ldc2_w 50.0
    //   822: dcmpg
    //   823: ifge -> 952
    //   826: aload #7
    //   828: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   831: ldc 'skill'
    //   833: ldc2_w 1000.0
    //   836: dload #10
    //   838: dadd
    //   839: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   842: aload #7
    //   844: instanceof net/minecraft/world/entity/LivingEntity
    //   847: ifeq -> 896
    //   850: aload #7
    //   852: checkcast net/minecraft/world/entity/LivingEntity
    //   855: astore #25
    //   857: aload #25
    //   859: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   862: invokevirtual m_5776_ : ()Z
    //   865: ifne -> 896
    //   868: aload #25
    //   870: new net/minecraft/world/effect/MobEffectInstance
    //   873: dup
    //   874: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   877: invokevirtual get : ()Ljava/lang/Object;
    //   880: checkcast net/minecraft/world/effect/MobEffect
    //   883: dload #16
    //   885: d2i
    //   886: iconst_0
    //   887: iconst_0
    //   888: iconst_0
    //   889: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   892: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   895: pop
    //   896: aload #7
    //   898: instanceof net/minecraft/world/entity/LivingEntity
    //   901: ifeq -> 949
    //   904: aload #7
    //   906: checkcast net/minecraft/world/entity/LivingEntity
    //   909: astore #25
    //   911: aload #25
    //   913: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   916: invokevirtual m_5776_ : ()Z
    //   919: ifne -> 949
    //   922: aload #25
    //   924: new net/minecraft/world/effect/MobEffectInstance
    //   927: dup
    //   928: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   931: invokevirtual get : ()Ljava/lang/Object;
    //   934: checkcast net/minecraft/world/effect/MobEffect
    //   937: ldc 2147483647
    //   939: iconst_0
    //   940: iconst_0
    //   941: iconst_0
    //   942: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   945: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   948: pop
    //   949: goto -> 972
    //   952: aload_0
    //   953: aload #7
    //   955: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   958: goto -> 972
    //   961: aload #7
    //   963: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   966: ldc 'cnt_x'
    //   968: dconst_0
    //   969: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   972: return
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
    //   #23	-> 24
    //   #24	-> 27
    //   #25	-> 30
    //   #26	-> 33
    //   #27	-> 40
    //   #28	-> 48
    //   #29	-> 56
    //   #30	-> 68
    //   #31	-> 94
    //   #32	-> 121
    //   #34	-> 133
    //   #35	-> 143
    //   #36	-> 148
    //   #37	-> 153
    //   #39	-> 161
    //   #40	-> 166
    //   #42	-> 171
    //   #43	-> 197
    //   #44	-> 223
    //   #46	-> 246
    //   #47	-> 272
    //   #48	-> 298
    //   #50	-> 321
    //   #51	-> 351
    //   #52	-> 373
    //   #53	-> 405
    //   #54	-> 416
    //   #55	-> 421
    //   #56	-> 424
    //   #57	-> 431
    //   #58	-> 443
    //   #59	-> 454
    //   #60	-> 471
    //   #61	-> 477
    //   #62	-> 486
    //   #63	-> 491
    //   #64	-> 500
    //   #66	-> 503
    //   #67	-> 512
    //   #68	-> 517
    //   #69	-> 522
    //   #71	-> 525
    //   #72	-> 534
    //   #74	-> 537
    //   #75	-> 542
    //   #77	-> 545
    //   #78	-> 554
    //   #79	-> 559
    //   #80	-> 568
    //   #82	-> 571
    //   #83	-> 580
    //   #84	-> 585
    //   #85	-> 590
    //   #87	-> 593
    //   #88	-> 602
    //   #90	-> 605
    //   #91	-> 610
    //   #93	-> 613
    //   #94	-> 622
    //   #95	-> 627
    //   #96	-> 632
    //   #98	-> 635
    //   #99	-> 645
    //   #101	-> 648
    //   #102	-> 708
    //   #104	-> 711
    //   #105	-> 720
    //   #106	-> 725
    //   #107	-> 730
    //   #109	-> 733
    //   #58	-> 793
    //   #117	-> 799
    //   #118	-> 826
    //   #119	-> 842
    //   #120	-> 868
    //   #121	-> 896
    //   #122	-> 922
    //   #124	-> 952
    //   #128	-> 961
    //   #131	-> 972
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   83	38	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   186	11	24	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   212	34	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   261	11	24	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   287	34	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   336	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   663	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   689	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   748	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   774	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   446	353	25	index0	I
    //   857	39	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   911	38	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	973	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	973	1	x	D
    //   0	973	3	y	D
    //   0	973	5	z	D
    //   0	973	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	964	8	choso	Z
    //   12	961	9	blood_ball	Z
    //   15	958	10	rnd	D
    //   18	955	12	lv_st	D
    //   21	952	14	lv_df	D
    //   24	949	16	tick	D
    //   27	946	18	NUM1	D
    //   30	943	20	distance	D
    //   33	940	22	old_cool	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIChosoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */