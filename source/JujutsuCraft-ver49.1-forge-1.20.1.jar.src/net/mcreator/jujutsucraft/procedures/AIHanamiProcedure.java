package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIHanamiProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: iconst_0
    //   13: istore #12
    //   15: aload #7
    //   17: invokevirtual m_6084_ : ()Z
    //   20: ifeq -> 790
    //   23: aload_0
    //   24: dload_1
    //   25: dload_3
    //   26: dload #5
    //   28: aload #7
    //   30: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   33: aload #7
    //   35: instanceof net/minecraft/world/entity/LivingEntity
    //   38: ifeq -> 59
    //   41: aload #7
    //   43: checkcast net/minecraft/world/entity/LivingEntity
    //   46: astore #13
    //   48: aload #13
    //   50: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   53: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   56: ifne -> 107
    //   59: aload #7
    //   61: instanceof net/minecraft/world/entity/LivingEntity
    //   64: ifeq -> 107
    //   67: aload #7
    //   69: checkcast net/minecraft/world/entity/LivingEntity
    //   72: astore #14
    //   74: aload #14
    //   76: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   79: invokevirtual m_5776_ : ()Z
    //   82: ifne -> 107
    //   85: aload #14
    //   87: new net/minecraft/world/effect/MobEffectInstance
    //   90: dup
    //   91: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   94: ldc 2147483647
    //   96: bipush #14
    //   98: iconst_0
    //   99: iconst_0
    //   100: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   103: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   106: pop
    //   107: aload #7
    //   109: instanceof net/minecraft/world/entity/LivingEntity
    //   112: ifeq -> 133
    //   115: aload #7
    //   117: checkcast net/minecraft/world/entity/LivingEntity
    //   120: astore #13
    //   122: aload #13
    //   124: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   127: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   130: ifne -> 180
    //   133: aload #7
    //   135: instanceof net/minecraft/world/entity/LivingEntity
    //   138: ifeq -> 180
    //   141: aload #7
    //   143: checkcast net/minecraft/world/entity/LivingEntity
    //   146: astore #14
    //   148: aload #14
    //   150: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   153: invokevirtual m_5776_ : ()Z
    //   156: ifne -> 180
    //   159: aload #14
    //   161: new net/minecraft/world/effect/MobEffectInstance
    //   164: dup
    //   165: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   168: ldc 2147483647
    //   170: iconst_3
    //   171: iconst_0
    //   172: iconst_0
    //   173: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   176: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   179: pop
    //   180: aload #7
    //   182: instanceof net/minecraft/world/entity/Mob
    //   185: ifeq -> 203
    //   188: aload #7
    //   190: checkcast net/minecraft/world/entity/Mob
    //   193: astore #13
    //   195: aload #13
    //   197: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   200: goto -> 204
    //   203: aconst_null
    //   204: instanceof net/minecraft/world/entity/LivingEntity
    //   207: ifeq -> 779
    //   210: aload #7
    //   212: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   215: ldc 'cnt_x'
    //   217: aload #7
    //   219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   222: ldc 'cnt_x'
    //   224: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   227: dconst_1
    //   228: dadd
    //   229: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   232: aload #7
    //   234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   237: ldc 'cnt_x'
    //   239: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   242: ldc2_w 10.0
    //   245: dcmpl
    //   246: ifle -> 790
    //   249: aload #7
    //   251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   254: ldc 'skill'
    //   256: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   259: dconst_0
    //   260: dcmpl
    //   261: ifne -> 790
    //   264: aload_0
    //   265: dload_1
    //   266: dload_3
    //   267: dload #5
    //   269: aload #7
    //   271: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   274: istore #12
    //   276: aload #7
    //   278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   281: ldc 'cnt_x'
    //   283: dconst_0
    //   284: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   287: aload #7
    //   289: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   292: dconst_0
    //   293: dstore #8
    //   295: aload #7
    //   297: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   300: ifeq -> 313
    //   303: invokestatic random : ()D
    //   306: ldc2_w 0.5
    //   309: dcmpl
    //   310: ifgt -> 318
    //   313: iload #12
    //   315: ifeq -> 770
    //   318: iload #12
    //   320: ifeq -> 336
    //   323: ldc2_w 20.0
    //   326: dstore #10
    //   328: ldc2_w 20.0
    //   331: dstore #8
    //   333: goto -> 644
    //   336: iconst_0
    //   337: istore #14
    //   339: iload #14
    //   341: sipush #512
    //   344: if_icmpge -> 644
    //   347: ldc2_w 5
    //   350: invokestatic random : ()D
    //   353: ldc2_w 15.0
    //   356: dmul
    //   357: invokestatic round : (D)J
    //   360: ladd
    //   361: l2d
    //   362: dstore #8
    //   364: dload #8
    //   366: ldc2_w 5.0
    //   369: dcmpl
    //   370: ifne -> 381
    //   373: ldc2_w 60.0
    //   376: dstore #10
    //   378: goto -> 644
    //   381: dload #8
    //   383: ldc2_w 6.0
    //   386: dcmpl
    //   387: ifne -> 398
    //   390: ldc2_w 40.0
    //   393: dstore #10
    //   395: goto -> 644
    //   398: dload #8
    //   400: ldc2_w 10.0
    //   403: dcmpl
    //   404: ifne -> 445
    //   407: ldc2_w 250.0
    //   410: dstore #10
    //   412: aload #7
    //   414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   417: ldc 'cnt_target'
    //   419: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   422: ldc2_w 600.0
    //   425: dcmpg
    //   426: ifge -> 432
    //   429: goto -> 638
    //   432: invokestatic random : ()D
    //   435: ldc2_w 0.1
    //   438: dcmpl
    //   439: ifle -> 644
    //   442: goto -> 638
    //   445: dload #8
    //   447: ldc2_w 15.0
    //   450: dcmpl
    //   451: ifne -> 598
    //   454: dconst_0
    //   455: dstore #10
    //   457: invokestatic random : ()D
    //   460: fconst_1
    //   461: aload #7
    //   463: instanceof net/minecraft/world/entity/LivingEntity
    //   466: ifeq -> 484
    //   469: aload #7
    //   471: checkcast net/minecraft/world/entity/LivingEntity
    //   474: astore #15
    //   476: aload #15
    //   478: invokevirtual m_21223_ : ()F
    //   481: goto -> 486
    //   484: ldc -1.0
    //   486: fconst_1
    //   487: invokestatic max : (FF)F
    //   490: aload #7
    //   492: instanceof net/minecraft/world/entity/LivingEntity
    //   495: ifeq -> 513
    //   498: aload #7
    //   500: checkcast net/minecraft/world/entity/LivingEntity
    //   503: astore #16
    //   505: aload #16
    //   507: invokevirtual m_21233_ : ()F
    //   510: goto -> 515
    //   513: ldc -1.0
    //   515: fconst_1
    //   516: invokestatic max : (FF)F
    //   519: fdiv
    //   520: fsub
    //   521: f2d
    //   522: dcmpl
    //   523: ifle -> 529
    //   526: goto -> 638
    //   529: aload_0
    //   530: dload_1
    //   531: dload_3
    //   532: dconst_1
    //   533: dsub
    //   534: dload #5
    //   536: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   539: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   544: new net/minecraft/resources/ResourceLocation
    //   547: dup
    //   548: ldc 'minecraft:animals_spawnable_on'
    //   550: invokespecial <init> : (Ljava/lang/String;)V
    //   553: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   556: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   559: ifne -> 644
    //   562: aload_0
    //   563: dload_1
    //   564: dload_3
    //   565: dconst_1
    //   566: dsub
    //   567: dload #5
    //   569: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   572: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   577: new net/minecraft/resources/ResourceLocation
    //   580: dup
    //   581: ldc 'minecraft:replaceable_plants'
    //   583: invokespecial <init> : (Ljava/lang/String;)V
    //   586: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   589: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   592: ifne -> 644
    //   595: goto -> 638
    //   598: dload #8
    //   600: ldc2_w 20.0
    //   603: dcmpl
    //   604: ifne -> 638
    //   607: ldc2_w 20.0
    //   610: dstore #10
    //   612: invokestatic random : ()D
    //   615: ldc2_w 0.1
    //   618: dcmpl
    //   619: ifle -> 625
    //   622: goto -> 638
    //   625: aload_0
    //   626: dload_1
    //   627: dload_3
    //   628: dload #5
    //   630: aload #7
    //   632: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   635: ifeq -> 644
    //   638: iinc #14, 1
    //   641: goto -> 339
    //   644: aload #7
    //   646: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   649: ldc 'skill'
    //   651: ldc2_w 1400.0
    //   654: dload #8
    //   656: dadd
    //   657: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   660: aload #7
    //   662: instanceof net/minecraft/world/entity/LivingEntity
    //   665: ifeq -> 714
    //   668: aload #7
    //   670: checkcast net/minecraft/world/entity/LivingEntity
    //   673: astore #14
    //   675: aload #14
    //   677: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   680: invokevirtual m_5776_ : ()Z
    //   683: ifne -> 714
    //   686: aload #14
    //   688: new net/minecraft/world/effect/MobEffectInstance
    //   691: dup
    //   692: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   695: invokevirtual get : ()Ljava/lang/Object;
    //   698: checkcast net/minecraft/world/effect/MobEffect
    //   701: dload #10
    //   703: d2i
    //   704: iconst_0
    //   705: iconst_0
    //   706: iconst_0
    //   707: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   710: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   713: pop
    //   714: aload #7
    //   716: instanceof net/minecraft/world/entity/LivingEntity
    //   719: ifeq -> 767
    //   722: aload #7
    //   724: checkcast net/minecraft/world/entity/LivingEntity
    //   727: astore #14
    //   729: aload #14
    //   731: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   734: invokevirtual m_5776_ : ()Z
    //   737: ifne -> 767
    //   740: aload #14
    //   742: new net/minecraft/world/effect/MobEffectInstance
    //   745: dup
    //   746: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   749: invokevirtual get : ()Ljava/lang/Object;
    //   752: checkcast net/minecraft/world/effect/MobEffect
    //   755: ldc 2147483647
    //   757: iconst_0
    //   758: iconst_0
    //   759: iconst_0
    //   760: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   763: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   766: pop
    //   767: goto -> 790
    //   770: aload_0
    //   771: aload #7
    //   773: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   776: goto -> 790
    //   779: aload #7
    //   781: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   784: ldc 'cnt_x'
    //   786: dconst_0
    //   787: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   790: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 5
    //   #19	-> 6
    //   #20	-> 9
    //   #21	-> 12
    //   #22	-> 15
    //   #23	-> 23
    //   #24	-> 33
    //   #25	-> 59
    //   #26	-> 85
    //   #28	-> 107
    //   #29	-> 133
    //   #30	-> 159
    //   #32	-> 180
    //   #33	-> 210
    //   #34	-> 232
    //   #35	-> 264
    //   #36	-> 276
    //   #37	-> 287
    //   #38	-> 292
    //   #39	-> 295
    //   #40	-> 318
    //   #41	-> 323
    //   #42	-> 328
    //   #44	-> 336
    //   #45	-> 347
    //   #46	-> 364
    //   #47	-> 373
    //   #48	-> 381
    //   #49	-> 390
    //   #50	-> 398
    //   #51	-> 407
    //   #52	-> 412
    //   #53	-> 429
    //   #55	-> 432
    //   #56	-> 442
    //   #58	-> 445
    //   #59	-> 454
    //   #60	-> 457
    //   #61	-> 526
    //   #63	-> 529
    //   #64	-> 569
    //   #65	-> 595
    //   #67	-> 598
    //   #68	-> 607
    //   #69	-> 612
    //   #70	-> 622
    //   #72	-> 625
    //   #44	-> 638
    //   #81	-> 644
    //   #82	-> 660
    //   #83	-> 686
    //   #84	-> 714
    //   #85	-> 740
    //   #87	-> 770
    //   #91	-> 779
    //   #94	-> 790
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   48	11	13	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   74	33	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   122	11	13	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   148	32	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   195	8	13	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   476	8	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   505	8	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   339	305	14	index0	I
    //   675	39	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   729	38	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	791	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	791	1	x	D
    //   0	791	3	y	D
    //   0	791	5	z	D
    //   0	791	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	782	8	rnd	D
    //   12	779	10	tick	D
    //   15	776	12	domain	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIHanamiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */