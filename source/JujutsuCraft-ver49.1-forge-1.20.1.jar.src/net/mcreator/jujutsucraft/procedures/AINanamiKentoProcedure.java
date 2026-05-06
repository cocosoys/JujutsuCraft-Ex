package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AINanamiKentoProcedure {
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
    //   15: aload #7
    //   17: invokevirtual m_6084_ : ()Z
    //   20: ifeq -> 908
    //   23: aload_0
    //   24: dload_1
    //   25: dload_3
    //   26: dload #5
    //   28: aload #7
    //   30: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   33: aload #7
    //   35: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   38: ldc 'cnt_nanami'
    //   40: aload #7
    //   42: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   45: ldc 'cnt_nanami'
    //   47: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   50: dconst_1
    //   51: dadd
    //   52: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   55: aload #7
    //   57: instanceof net/minecraft/world/entity/LivingEntity
    //   60: ifeq -> 81
    //   63: aload #7
    //   65: checkcast net/minecraft/world/entity/LivingEntity
    //   68: astore #14
    //   70: aload #14
    //   72: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   75: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   78: ifne -> 129
    //   81: aload #7
    //   83: instanceof net/minecraft/world/entity/LivingEntity
    //   86: ifeq -> 129
    //   89: aload #7
    //   91: checkcast net/minecraft/world/entity/LivingEntity
    //   94: astore #15
    //   96: aload #15
    //   98: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   101: invokevirtual m_5776_ : ()Z
    //   104: ifne -> 129
    //   107: aload #15
    //   109: new net/minecraft/world/effect/MobEffectInstance
    //   112: dup
    //   113: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   116: ldc 2147483647
    //   118: bipush #10
    //   120: iconst_0
    //   121: iconst_0
    //   122: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   125: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   128: pop
    //   129: aload_0
    //   130: instanceof net/minecraft/world/level/Level
    //   133: ifeq -> 150
    //   136: aload_0
    //   137: checkcast net/minecraft/world/level/Level
    //   140: astore #14
    //   142: aload #14
    //   144: invokevirtual m_46461_ : ()Z
    //   147: ifne -> 244
    //   150: aload #7
    //   152: instanceof net/minecraft/world/entity/LivingEntity
    //   155: ifeq -> 190
    //   158: aload #7
    //   160: checkcast net/minecraft/world/entity/LivingEntity
    //   163: astore #15
    //   165: aload #15
    //   167: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   170: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   173: ifeq -> 190
    //   176: aload #15
    //   178: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   181: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   184: invokevirtual m_19564_ : ()I
    //   187: goto -> 191
    //   190: iconst_0
    //   191: bipush #11
    //   193: if_icmpgt -> 244
    //   196: aload #7
    //   198: instanceof net/minecraft/world/entity/LivingEntity
    //   201: ifeq -> 244
    //   204: aload #7
    //   206: checkcast net/minecraft/world/entity/LivingEntity
    //   209: astore #16
    //   211: aload #16
    //   213: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   216: invokevirtual m_5776_ : ()Z
    //   219: ifne -> 244
    //   222: aload #16
    //   224: new net/minecraft/world/effect/MobEffectInstance
    //   227: dup
    //   228: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   231: bipush #100
    //   233: bipush #11
    //   235: iconst_0
    //   236: iconst_0
    //   237: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   240: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   243: pop
    //   244: aload #7
    //   246: instanceof net/minecraft/world/entity/LivingEntity
    //   249: ifeq -> 270
    //   252: aload #7
    //   254: checkcast net/minecraft/world/entity/LivingEntity
    //   257: astore #14
    //   259: aload #14
    //   261: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   264: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   267: ifne -> 317
    //   270: aload #7
    //   272: instanceof net/minecraft/world/entity/LivingEntity
    //   275: ifeq -> 317
    //   278: aload #7
    //   280: checkcast net/minecraft/world/entity/LivingEntity
    //   283: astore #15
    //   285: aload #15
    //   287: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   290: invokevirtual m_5776_ : ()Z
    //   293: ifne -> 317
    //   296: aload #15
    //   298: new net/minecraft/world/effect/MobEffectInstance
    //   301: dup
    //   302: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   305: ldc 2147483647
    //   307: iconst_3
    //   308: iconst_0
    //   309: iconst_0
    //   310: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   313: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   316: pop
    //   317: aload #7
    //   319: instanceof net/minecraft/world/entity/Mob
    //   322: ifeq -> 340
    //   325: aload #7
    //   327: checkcast net/minecraft/world/entity/Mob
    //   330: astore #14
    //   332: aload #14
    //   334: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   337: goto -> 341
    //   340: aconst_null
    //   341: instanceof net/minecraft/world/entity/LivingEntity
    //   344: ifeq -> 897
    //   347: aload #7
    //   349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   352: ldc 'cnt_x'
    //   354: aload #7
    //   356: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   359: ldc 'cnt_x'
    //   361: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   364: dconst_1
    //   365: dadd
    //   366: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   369: aload #7
    //   371: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   374: ldc 'cnt_x'
    //   376: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   379: ldc2_w 10.0
    //   382: dcmpl
    //   383: ifle -> 908
    //   386: aload #7
    //   388: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   391: ldc 'skill'
    //   393: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   396: dconst_0
    //   397: dcmpl
    //   398: ifne -> 908
    //   401: aload #7
    //   403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   406: ldc 'cnt_x'
    //   408: dconst_0
    //   409: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   412: aload #7
    //   414: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   417: aload #7
    //   419: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   422: dstore #12
    //   424: aload #7
    //   426: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   429: ifeq -> 466
    //   432: aload #7
    //   434: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   437: ldc 'cnt_nanami'
    //   439: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   442: dconst_0
    //   443: dcmpl
    //   444: ifle -> 466
    //   447: aload #7
    //   449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   452: ldc 'cnt_nanami'
    //   454: ldc2_w -60.0
    //   457: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   460: aload_0
    //   461: aload #7
    //   463: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   466: aload #7
    //   468: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   471: ifeq -> 706
    //   474: invokestatic random : ()D
    //   477: ldc2_w 0.9
    //   480: dcmpl
    //   481: ifle -> 706
    //   484: dload #12
    //   486: ldc2_w 36.0
    //   489: dcmpg
    //   490: ifge -> 706
    //   493: aload #7
    //   495: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   498: ldc 'cnt_target'
    //   500: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   503: ldc2_w 600.0
    //   506: dcmpl
    //   507: ifle -> 706
    //   510: aload #7
    //   512: instanceof net/minecraft/world/entity/LivingEntity
    //   515: ifeq -> 533
    //   518: aload #7
    //   520: checkcast net/minecraft/world/entity/LivingEntity
    //   523: astore #15
    //   525: aload #15
    //   527: invokevirtual m_21223_ : ()F
    //   530: goto -> 535
    //   533: ldc -1.0
    //   535: f2d
    //   536: aload #7
    //   538: instanceof net/minecraft/world/entity/LivingEntity
    //   541: ifeq -> 559
    //   544: aload #7
    //   546: checkcast net/minecraft/world/entity/LivingEntity
    //   549: astore #16
    //   551: aload #16
    //   553: invokevirtual m_21233_ : ()F
    //   556: goto -> 561
    //   559: ldc -1.0
    //   561: f2d
    //   562: ldc2_w 0.5
    //   565: dmul
    //   566: dcmpg
    //   567: ifge -> 706
    //   570: ldc2_w 10.0
    //   573: dstore #8
    //   575: ldc2_w 200.0
    //   578: dstore #10
    //   580: aload #7
    //   582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   585: ldc 'skill'
    //   587: ldc2_w 1300.0
    //   590: dload #8
    //   592: dadd
    //   593: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   596: aload #7
    //   598: instanceof net/minecraft/world/entity/LivingEntity
    //   601: ifeq -> 650
    //   604: aload #7
    //   606: checkcast net/minecraft/world/entity/LivingEntity
    //   609: astore #18
    //   611: aload #18
    //   613: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   616: invokevirtual m_5776_ : ()Z
    //   619: ifne -> 650
    //   622: aload #18
    //   624: new net/minecraft/world/effect/MobEffectInstance
    //   627: dup
    //   628: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   631: invokevirtual get : ()Ljava/lang/Object;
    //   634: checkcast net/minecraft/world/effect/MobEffect
    //   637: dload #10
    //   639: d2i
    //   640: iconst_0
    //   641: iconst_0
    //   642: iconst_0
    //   643: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   646: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   649: pop
    //   650: aload #7
    //   652: instanceof net/minecraft/world/entity/LivingEntity
    //   655: ifeq -> 703
    //   658: aload #7
    //   660: checkcast net/minecraft/world/entity/LivingEntity
    //   663: astore #18
    //   665: aload #18
    //   667: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   670: invokevirtual m_5776_ : ()Z
    //   673: ifne -> 703
    //   676: aload #18
    //   678: new net/minecraft/world/effect/MobEffectInstance
    //   681: dup
    //   682: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   685: invokevirtual get : ()Ljava/lang/Object;
    //   688: checkcast net/minecraft/world/effect/MobEffect
    //   691: ldc 2147483647
    //   693: iconst_0
    //   694: iconst_0
    //   695: iconst_0
    //   696: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   699: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   702: pop
    //   703: goto -> 908
    //   706: aload #7
    //   708: instanceof net/minecraft/world/entity/LivingEntity
    //   711: ifeq -> 738
    //   714: aload #7
    //   716: checkcast net/minecraft/world/entity/LivingEntity
    //   719: astore #17
    //   721: aload #17
    //   723: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   726: invokevirtual get : ()Ljava/lang/Object;
    //   729: checkcast net/minecraft/world/effect/MobEffect
    //   732: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   735: ifne -> 888
    //   738: invokestatic random : ()D
    //   741: ldc2_w 0.2
    //   744: dcmpg
    //   745: ifge -> 888
    //   748: dload #12
    //   750: ldc2_w 8.0
    //   753: dcmpg
    //   754: ifge -> 888
    //   757: aload #7
    //   759: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   762: ldc 'skill'
    //   764: ldc 1307.0
    //   766: invokestatic round : (F)I
    //   769: i2d
    //   770: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   773: ldc2_w 50.0
    //   776: dstore #10
    //   778: aload #7
    //   780: instanceof net/minecraft/world/entity/LivingEntity
    //   783: ifeq -> 831
    //   786: aload #7
    //   788: checkcast net/minecraft/world/entity/LivingEntity
    //   791: astore #18
    //   793: aload #18
    //   795: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   798: invokevirtual m_5776_ : ()Z
    //   801: ifne -> 831
    //   804: aload #18
    //   806: new net/minecraft/world/effect/MobEffectInstance
    //   809: dup
    //   810: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   813: invokevirtual get : ()Ljava/lang/Object;
    //   816: checkcast net/minecraft/world/effect/MobEffect
    //   819: ldc 2147483647
    //   821: iconst_0
    //   822: iconst_0
    //   823: iconst_0
    //   824: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   827: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   830: pop
    //   831: aload #7
    //   833: instanceof net/minecraft/world/entity/LivingEntity
    //   836: ifeq -> 885
    //   839: aload #7
    //   841: checkcast net/minecraft/world/entity/LivingEntity
    //   844: astore #18
    //   846: aload #18
    //   848: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   851: invokevirtual m_5776_ : ()Z
    //   854: ifne -> 885
    //   857: aload #18
    //   859: new net/minecraft/world/effect/MobEffectInstance
    //   862: dup
    //   863: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   866: invokevirtual get : ()Ljava/lang/Object;
    //   869: checkcast net/minecraft/world/effect/MobEffect
    //   872: dload #10
    //   874: d2i
    //   875: iconst_0
    //   876: iconst_0
    //   877: iconst_0
    //   878: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   881: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   884: pop
    //   885: goto -> 908
    //   888: aload_0
    //   889: aload #7
    //   891: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   894: goto -> 908
    //   897: aload #7
    //   899: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   902: ldc 'cnt_x'
    //   904: dconst_0
    //   905: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   908: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #15	-> 0
    //   #16	-> 5
    //   #17	-> 6
    //   #18	-> 9
    //   #19	-> 12
    //   #20	-> 15
    //   #21	-> 23
    //   #22	-> 33
    //   #23	-> 55
    //   #24	-> 81
    //   #25	-> 107
    //   #27	-> 129
    //   #28	-> 150
    //   #29	-> 196
    //   #30	-> 222
    //   #33	-> 244
    //   #34	-> 270
    //   #35	-> 296
    //   #37	-> 317
    //   #38	-> 347
    //   #39	-> 369
    //   #40	-> 401
    //   #41	-> 412
    //   #42	-> 417
    //   #43	-> 424
    //   #44	-> 447
    //   #45	-> 460
    //   #47	-> 466
    //   #48	-> 510
    //   #49	-> 570
    //   #50	-> 575
    //   #51	-> 580
    //   #52	-> 596
    //   #53	-> 622
    //   #54	-> 650
    //   #55	-> 676
    //   #56	-> 706
    //   #57	-> 757
    //   #58	-> 773
    //   #59	-> 778
    //   #60	-> 804
    //   #61	-> 831
    //   #62	-> 857
    //   #64	-> 888
    //   #68	-> 897
    //   #71	-> 908
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   70	11	14	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   96	33	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   142	8	14	_lvl5	Lnet/minecraft/world/level/Level;
    //   165	25	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   211	33	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   259	11	14	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   285	32	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   332	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   525	8	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   551	8	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   611	39	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   665	38	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   721	17	17	_livEnt25	Lnet/minecraft/world/entity/LivingEntity;
    //   793	38	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   846	39	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	909	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	909	1	x	D
    //   0	909	3	y	D
    //   0	909	5	z	D
    //   0	909	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	900	8	rnd	D
    //   12	897	10	tick	D
    //   15	894	12	distance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AINanamiKentoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */