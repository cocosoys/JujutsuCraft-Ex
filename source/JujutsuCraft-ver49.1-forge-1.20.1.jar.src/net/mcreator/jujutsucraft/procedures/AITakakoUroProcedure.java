package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AITakakoUroProcedure {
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
    //   18: aload #7
    //   20: invokevirtual m_6084_ : ()Z
    //   23: ifeq -> 775
    //   26: aload_0
    //   27: dload_1
    //   28: dload_3
    //   29: dload #5
    //   31: aload #7
    //   33: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   36: aload #7
    //   38: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   41: ifeq -> 50
    //   44: aload_0
    //   45: aload #7
    //   47: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   50: aload #7
    //   52: instanceof net/minecraft/world/entity/LivingEntity
    //   55: ifeq -> 76
    //   58: aload #7
    //   60: checkcast net/minecraft/world/entity/LivingEntity
    //   63: astore #16
    //   65: aload #16
    //   67: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   70: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   73: ifne -> 124
    //   76: aload #7
    //   78: instanceof net/minecraft/world/entity/LivingEntity
    //   81: ifeq -> 124
    //   84: aload #7
    //   86: checkcast net/minecraft/world/entity/LivingEntity
    //   89: astore #17
    //   91: aload #17
    //   93: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   96: invokevirtual m_5776_ : ()Z
    //   99: ifne -> 124
    //   102: aload #17
    //   104: new net/minecraft/world/effect/MobEffectInstance
    //   107: dup
    //   108: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   111: ldc 2147483647
    //   113: bipush #15
    //   115: iconst_0
    //   116: iconst_0
    //   117: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   120: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   123: pop
    //   124: aload #7
    //   126: instanceof net/minecraft/world/entity/LivingEntity
    //   129: ifeq -> 150
    //   132: aload #7
    //   134: checkcast net/minecraft/world/entity/LivingEntity
    //   137: astore #16
    //   139: aload #16
    //   141: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   144: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   147: ifne -> 197
    //   150: aload #7
    //   152: instanceof net/minecraft/world/entity/LivingEntity
    //   155: ifeq -> 197
    //   158: aload #7
    //   160: checkcast net/minecraft/world/entity/LivingEntity
    //   163: astore #17
    //   165: aload #17
    //   167: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   170: invokevirtual m_5776_ : ()Z
    //   173: ifne -> 197
    //   176: aload #17
    //   178: new net/minecraft/world/effect/MobEffectInstance
    //   181: dup
    //   182: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   185: ldc 2147483647
    //   187: iconst_3
    //   188: iconst_0
    //   189: iconst_0
    //   190: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   193: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   196: pop
    //   197: aload #7
    //   199: instanceof net/minecraft/world/entity/Mob
    //   202: ifeq -> 220
    //   205: aload #7
    //   207: checkcast net/minecraft/world/entity/Mob
    //   210: astore #16
    //   212: aload #16
    //   214: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   217: goto -> 221
    //   220: aconst_null
    //   221: instanceof net/minecraft/world/entity/LivingEntity
    //   224: ifeq -> 648
    //   227: aload #7
    //   229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   232: ldc 'cnt_target'
    //   234: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   237: ldc2_w 6.0
    //   240: dcmpl
    //   241: ifle -> 648
    //   244: aload #7
    //   246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   249: ldc 'cnt_x'
    //   251: aload #7
    //   253: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   256: ldc 'cnt_x'
    //   258: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   261: dconst_1
    //   262: dadd
    //   263: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   266: aload #7
    //   268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   271: ldc 'cnt_x'
    //   273: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   276: ldc2_w 10.0
    //   279: dcmpl
    //   280: ifle -> 775
    //   283: aload #7
    //   285: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   288: ldc 'skill'
    //   290: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   293: dconst_0
    //   294: dcmpl
    //   295: ifne -> 775
    //   298: aload #7
    //   300: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   303: ldc 'cnt_x'
    //   305: dconst_0
    //   306: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   309: aload #7
    //   311: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   314: aload #7
    //   316: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   319: dstore #10
    //   321: dconst_0
    //   322: dstore #8
    //   324: dconst_0
    //   325: dstore #12
    //   327: dconst_0
    //   328: dstore #14
    //   330: aload #7
    //   332: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   335: ifeq -> 393
    //   338: aload #7
    //   340: instanceof net/minecraft/world/entity/LivingEntity
    //   343: ifeq -> 370
    //   346: aload #7
    //   348: checkcast net/minecraft/world/entity/LivingEntity
    //   351: astore #17
    //   353: aload #17
    //   355: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   358: invokevirtual get : ()Ljava/lang/Object;
    //   361: checkcast net/minecraft/world/effect/MobEffect
    //   364: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   367: ifne -> 393
    //   370: invokestatic random : ()D
    //   373: ldc2_w 0.1
    //   376: dcmpg
    //   377: ifge -> 393
    //   380: dconst_0
    //   381: dstore #12
    //   383: ldc2_w 10.0
    //   386: dstore #8
    //   388: ldc2_w 100.0
    //   391: dstore #14
    //   393: aload_0
    //   394: dload_1
    //   395: dload_3
    //   396: dload #5
    //   398: aload #7
    //   400: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   403: ifne -> 429
    //   406: aload_0
    //   407: dload_1
    //   408: dload_3
    //   409: dload #5
    //   411: aload #7
    //   413: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   416: ifne -> 442
    //   419: invokestatic random : ()D
    //   422: ldc2_w 0.025
    //   425: dcmpg
    //   426: ifge -> 442
    //   429: dconst_0
    //   430: dstore #12
    //   432: ldc2_w 20.0
    //   435: dstore #8
    //   437: ldc2_w 20.0
    //   440: dstore #14
    //   442: dload #8
    //   444: dconst_0
    //   445: dcmpl
    //   446: ifle -> 639
    //   449: aload #7
    //   451: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   454: ldc 'skill'
    //   456: ldc2_w 3800.0
    //   459: dload #8
    //   461: dadd
    //   462: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   465: dload #12
    //   467: dconst_0
    //   468: dcmpl
    //   469: ifle -> 529
    //   472: aload #7
    //   474: instanceof net/minecraft/world/entity/LivingEntity
    //   477: ifeq -> 526
    //   480: aload #7
    //   482: checkcast net/minecraft/world/entity/LivingEntity
    //   485: astore #17
    //   487: aload #17
    //   489: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   492: invokevirtual m_5776_ : ()Z
    //   495: ifne -> 526
    //   498: aload #17
    //   500: new net/minecraft/world/effect/MobEffectInstance
    //   503: dup
    //   504: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   507: invokevirtual get : ()Ljava/lang/Object;
    //   510: checkcast net/minecraft/world/effect/MobEffect
    //   513: dload #14
    //   515: d2i
    //   516: iconst_0
    //   517: iconst_0
    //   518: iconst_0
    //   519: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   522: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   525: pop
    //   526: goto -> 583
    //   529: aload #7
    //   531: instanceof net/minecraft/world/entity/LivingEntity
    //   534: ifeq -> 583
    //   537: aload #7
    //   539: checkcast net/minecraft/world/entity/LivingEntity
    //   542: astore #17
    //   544: aload #17
    //   546: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   549: invokevirtual m_5776_ : ()Z
    //   552: ifne -> 583
    //   555: aload #17
    //   557: new net/minecraft/world/effect/MobEffectInstance
    //   560: dup
    //   561: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   564: invokevirtual get : ()Ljava/lang/Object;
    //   567: checkcast net/minecraft/world/effect/MobEffect
    //   570: dload #14
    //   572: d2i
    //   573: iconst_0
    //   574: iconst_0
    //   575: iconst_0
    //   576: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   579: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   582: pop
    //   583: aload #7
    //   585: instanceof net/minecraft/world/entity/LivingEntity
    //   588: ifeq -> 636
    //   591: aload #7
    //   593: checkcast net/minecraft/world/entity/LivingEntity
    //   596: astore #17
    //   598: aload #17
    //   600: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   603: invokevirtual m_5776_ : ()Z
    //   606: ifne -> 636
    //   609: aload #17
    //   611: new net/minecraft/world/effect/MobEffectInstance
    //   614: dup
    //   615: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   618: invokevirtual get : ()Ljava/lang/Object;
    //   621: checkcast net/minecraft/world/effect/MobEffect
    //   624: ldc 2147483647
    //   626: iconst_0
    //   627: iconst_0
    //   628: iconst_0
    //   629: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   632: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   635: pop
    //   636: goto -> 775
    //   639: aload_0
    //   640: aload #7
    //   642: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   645: goto -> 775
    //   648: aload #7
    //   650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   653: ldc 'cnt_x'
    //   655: dconst_0
    //   656: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   659: dconst_0
    //   660: dstore #8
    //   662: aload #7
    //   664: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   667: ifeq -> 775
    //   670: aload #7
    //   672: instanceof net/minecraft/world/entity/LivingEntity
    //   675: ifeq -> 716
    //   678: aload #7
    //   680: checkcast net/minecraft/world/entity/LivingEntity
    //   683: astore #17
    //   685: aload #17
    //   687: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   690: invokevirtual m_5776_ : ()Z
    //   693: ifne -> 716
    //   696: aload #17
    //   698: new net/minecraft/world/effect/MobEffectInstance
    //   701: dup
    //   702: getstatic net/minecraft/world/effect/MobEffects.f_19591_ : Lnet/minecraft/world/effect/MobEffect;
    //   705: iconst_5
    //   706: iconst_0
    //   707: iconst_0
    //   708: iconst_0
    //   709: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   712: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   715: pop
    //   716: aload_0
    //   717: aload #7
    //   719: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   722: ldc2_w 12.0
    //   725: dcmpg
    //   726: ifge -> 775
    //   729: aload #7
    //   731: instanceof net/minecraft/world/entity/LivingEntity
    //   734: ifeq -> 775
    //   737: aload #7
    //   739: checkcast net/minecraft/world/entity/LivingEntity
    //   742: astore #17
    //   744: aload #17
    //   746: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   749: invokevirtual m_5776_ : ()Z
    //   752: ifne -> 775
    //   755: aload #17
    //   757: new net/minecraft/world/effect/MobEffectInstance
    //   760: dup
    //   761: getstatic net/minecraft/world/effect/MobEffects.f_19620_ : Lnet/minecraft/world/effect/MobEffect;
    //   764: iconst_5
    //   765: iconst_0
    //   766: iconst_0
    //   767: iconst_0
    //   768: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   771: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   774: pop
    //   775: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 15
    //   #20	-> 18
    //   #21	-> 26
    //   #22	-> 36
    //   #23	-> 44
    //   #25	-> 50
    //   #26	-> 76
    //   #27	-> 102
    //   #29	-> 124
    //   #30	-> 150
    //   #31	-> 176
    //   #33	-> 197
    //   #34	-> 244
    //   #35	-> 266
    //   #36	-> 298
    //   #37	-> 309
    //   #38	-> 314
    //   #39	-> 321
    //   #40	-> 324
    //   #41	-> 327
    //   #42	-> 330
    //   #43	-> 370
    //   #44	-> 380
    //   #45	-> 383
    //   #46	-> 388
    //   #49	-> 393
    //   #50	-> 429
    //   #51	-> 432
    //   #52	-> 437
    //   #54	-> 442
    //   #55	-> 449
    //   #56	-> 465
    //   #57	-> 472
    //   #58	-> 498
    //   #60	-> 529
    //   #61	-> 555
    //   #63	-> 583
    //   #64	-> 609
    //   #66	-> 639
    //   #70	-> 648
    //   #71	-> 659
    //   #72	-> 662
    //   #73	-> 670
    //   #74	-> 696
    //   #75	-> 716
    //   #76	-> 729
    //   #77	-> 755
    //   #82	-> 775
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   65	11	16	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   91	33	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   139	11	16	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   165	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   212	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   353	17	17	_livEnt13	Lnet/minecraft/world/entity/LivingEntity;
    //   487	39	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   544	39	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   598	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   685	31	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   744	31	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	776	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	776	1	x	D
    //   0	776	3	y	D
    //   0	776	5	z	D
    //   0	776	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	767	8	rnd	D
    //   12	764	10	distance	D
    //   15	761	12	level	D
    //   18	758	14	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AITakakoUroProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */