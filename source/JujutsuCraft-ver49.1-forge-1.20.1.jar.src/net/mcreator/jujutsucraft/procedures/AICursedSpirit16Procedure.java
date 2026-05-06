package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit16Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: dconst_0
    //   19: dstore #15
    //   21: aload #7
    //   23: invokevirtual m_6084_ : ()Z
    //   26: ifeq -> 746
    //   29: aload #7
    //   31: instanceof net/minecraft/world/entity/LivingEntity
    //   34: ifeq -> 61
    //   37: aload #7
    //   39: checkcast net/minecraft/world/entity/LivingEntity
    //   42: astore #17
    //   44: aload #17
    //   46: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   49: invokevirtual get : ()Ljava/lang/Object;
    //   52: checkcast net/minecraft/world/effect/MobEffect
    //   55: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   58: ifne -> 115
    //   61: aload #7
    //   63: instanceof net/minecraft/world/entity/LivingEntity
    //   66: ifeq -> 115
    //   69: aload #7
    //   71: checkcast net/minecraft/world/entity/LivingEntity
    //   74: astore #18
    //   76: aload #18
    //   78: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   81: invokevirtual m_5776_ : ()Z
    //   84: ifne -> 115
    //   87: aload #18
    //   89: new net/minecraft/world/effect/MobEffectInstance
    //   92: dup
    //   93: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   96: invokevirtual get : ()Ljava/lang/Object;
    //   99: checkcast net/minecraft/world/effect/MobEffect
    //   102: ldc 2147483647
    //   104: bipush #9
    //   106: iconst_0
    //   107: iconst_0
    //   108: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   111: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   114: pop
    //   115: aload_0
    //   116: dload_1
    //   117: dload_3
    //   118: dload #5
    //   120: aload #7
    //   122: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   125: aload #7
    //   127: instanceof net/minecraft/world/entity/LivingEntity
    //   130: ifeq -> 149
    //   133: aload #7
    //   135: checkcast net/minecraft/world/entity/LivingEntity
    //   138: astore #17
    //   140: aload #17
    //   142: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   145: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   148: pop
    //   149: aload #7
    //   151: instanceof net/minecraft/world/entity/LivingEntity
    //   154: ifeq -> 175
    //   157: aload #7
    //   159: checkcast net/minecraft/world/entity/LivingEntity
    //   162: astore #17
    //   164: aload #17
    //   166: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   169: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   172: ifne -> 223
    //   175: aload #7
    //   177: instanceof net/minecraft/world/entity/LivingEntity
    //   180: ifeq -> 223
    //   183: aload #7
    //   185: checkcast net/minecraft/world/entity/LivingEntity
    //   188: astore #18
    //   190: aload #18
    //   192: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   195: invokevirtual m_5776_ : ()Z
    //   198: ifne -> 223
    //   201: aload #18
    //   203: new net/minecraft/world/effect/MobEffectInstance
    //   206: dup
    //   207: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   210: ldc 2147483647
    //   212: bipush #9
    //   214: iconst_0
    //   215: iconst_0
    //   216: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   219: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   222: pop
    //   223: aload #7
    //   225: instanceof net/minecraft/world/entity/LivingEntity
    //   228: ifeq -> 249
    //   231: aload #7
    //   233: checkcast net/minecraft/world/entity/LivingEntity
    //   236: astore #17
    //   238: aload #17
    //   240: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   243: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   246: ifne -> 296
    //   249: aload #7
    //   251: instanceof net/minecraft/world/entity/LivingEntity
    //   254: ifeq -> 296
    //   257: aload #7
    //   259: checkcast net/minecraft/world/entity/LivingEntity
    //   262: astore #18
    //   264: aload #18
    //   266: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   269: invokevirtual m_5776_ : ()Z
    //   272: ifne -> 296
    //   275: aload #18
    //   277: new net/minecraft/world/effect/MobEffectInstance
    //   280: dup
    //   281: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   284: ldc 2147483647
    //   286: iconst_2
    //   287: iconst_0
    //   288: iconst_0
    //   289: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   292: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   295: pop
    //   296: aload #7
    //   298: instanceof net/minecraft/world/entity/Mob
    //   301: ifeq -> 319
    //   304: aload #7
    //   306: checkcast net/minecraft/world/entity/Mob
    //   309: astore #17
    //   311: aload #17
    //   313: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   316: goto -> 320
    //   319: aconst_null
    //   320: instanceof net/minecraft/world/entity/LivingEntity
    //   323: ifeq -> 735
    //   326: aload #7
    //   328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   331: ldc 'cnt_target'
    //   333: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   336: ldc2_w 6.0
    //   339: dcmpl
    //   340: ifle -> 735
    //   343: aload #7
    //   345: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   348: ldc 'cnt_target'
    //   350: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   353: ldc2_w 5.0
    //   356: drem
    //   357: ldc2_w 4.0
    //   360: dcmpl
    //   361: ifne -> 656
    //   364: aload #7
    //   366: instanceof net/minecraft/world/entity/LivingEntity
    //   369: ifeq -> 396
    //   372: aload #7
    //   374: checkcast net/minecraft/world/entity/LivingEntity
    //   377: astore #18
    //   379: aload #18
    //   381: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   384: invokevirtual get : ()Ljava/lang/Object;
    //   387: checkcast net/minecraft/world/effect/MobEffect
    //   390: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   393: ifne -> 415
    //   396: aload #7
    //   398: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   401: ldc 'skill'
    //   403: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   406: dconst_0
    //   407: dcmpl
    //   408: ifne -> 415
    //   411: iconst_1
    //   412: goto -> 416
    //   415: iconst_0
    //   416: istore #8
    //   418: iload #8
    //   420: ifeq -> 579
    //   423: aload #7
    //   425: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   428: dstore #15
    //   430: dload #15
    //   432: ldc2_w 24.0
    //   435: dcmpl
    //   436: ifle -> 479
    //   439: invokestatic random : ()D
    //   442: ldc2_w 0.75
    //   445: dcmpg
    //   446: ifge -> 525
    //   449: aload #7
    //   451: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   454: ldc 'PRESS_W'
    //   456: iconst_1
    //   457: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   460: aload #7
    //   462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   465: ldc 'PRESS_S'
    //   467: iconst_0
    //   468: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   471: ldc2_w 1930.0
    //   474: dstore #13
    //   476: goto -> 525
    //   479: dload #15
    //   481: ldc2_w 5.0
    //   484: dcmpl
    //   485: ifle -> 525
    //   488: invokestatic random : ()D
    //   491: ldc2_w 0.25
    //   494: dcmpg
    //   495: ifge -> 525
    //   498: aload #7
    //   500: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   503: ldc 'PRESS_W'
    //   505: iconst_1
    //   506: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   509: aload #7
    //   511: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   514: ldc 'PRESS_S'
    //   516: iconst_0
    //   517: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   520: ldc2_w 1930.0
    //   523: dstore #13
    //   525: aload #7
    //   527: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   530: ldc 'cnt_backstep'
    //   532: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   535: ldc2_w 10.0
    //   538: dcmpl
    //   539: ifle -> 579
    //   542: invokestatic random : ()D
    //   545: ldc2_w 0.75
    //   548: dcmpg
    //   549: ifge -> 579
    //   552: aload #7
    //   554: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   557: ldc 'PRESS_W'
    //   559: iconst_0
    //   560: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   563: aload #7
    //   565: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   568: ldc 'PRESS_S'
    //   570: iconst_1
    //   571: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   574: ldc2_w 1930.0
    //   577: dstore #13
    //   579: dload #13
    //   581: dconst_0
    //   582: dcmpl
    //   583: ifeq -> 656
    //   586: aload #7
    //   588: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   591: aload #7
    //   593: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   596: ldc 'skill'
    //   598: dload #13
    //   600: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   603: aload #7
    //   605: instanceof net/minecraft/world/entity/LivingEntity
    //   608: ifeq -> 656
    //   611: aload #7
    //   613: checkcast net/minecraft/world/entity/LivingEntity
    //   616: astore #18
    //   618: aload #18
    //   620: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   623: invokevirtual m_5776_ : ()Z
    //   626: ifne -> 656
    //   629: aload #18
    //   631: new net/minecraft/world/effect/MobEffectInstance
    //   634: dup
    //   635: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   638: invokevirtual get : ()Ljava/lang/Object;
    //   641: checkcast net/minecraft/world/effect/MobEffect
    //   644: ldc 2147483647
    //   646: iconst_0
    //   647: iconst_0
    //   648: iconst_0
    //   649: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   652: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   655: pop
    //   656: aload #7
    //   658: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   661: ldc 'cnt_x'
    //   663: aload #7
    //   665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   668: ldc 'cnt_x'
    //   670: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   673: dconst_1
    //   674: dadd
    //   675: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   678: aload #7
    //   680: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   683: ldc 'cnt_x'
    //   685: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   688: ldc2_w 10.0
    //   691: dcmpl
    //   692: ifle -> 746
    //   695: aload #7
    //   697: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   700: ldc 'skill'
    //   702: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   705: dconst_0
    //   706: dcmpl
    //   707: ifne -> 746
    //   710: aload #7
    //   712: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   715: ldc 'cnt_x'
    //   717: dconst_0
    //   718: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   721: aload #7
    //   723: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   726: aload_0
    //   727: aload #7
    //   729: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   732: goto -> 746
    //   735: aload #7
    //   737: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   740: ldc 'cnt_x'
    //   742: dconst_0
    //   743: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   746: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 15
    //   #20	-> 18
    //   #21	-> 21
    //   #22	-> 29
    //   #23	-> 61
    //   #24	-> 87
    //   #26	-> 115
    //   #27	-> 125
    //   #28	-> 140
    //   #29	-> 149
    //   #30	-> 175
    //   #31	-> 201
    //   #33	-> 223
    //   #34	-> 249
    //   #35	-> 275
    //   #37	-> 296
    //   #38	-> 343
    //   #39	-> 364
    //   #40	-> 418
    //   #41	-> 423
    //   #42	-> 430
    //   #43	-> 439
    //   #44	-> 449
    //   #45	-> 460
    //   #46	-> 471
    //   #48	-> 479
    //   #49	-> 488
    //   #50	-> 498
    //   #51	-> 509
    //   #52	-> 520
    //   #55	-> 525
    //   #56	-> 542
    //   #57	-> 552
    //   #58	-> 563
    //   #59	-> 574
    //   #63	-> 579
    //   #64	-> 586
    //   #65	-> 591
    //   #66	-> 603
    //   #67	-> 629
    //   #70	-> 656
    //   #71	-> 678
    //   #72	-> 710
    //   #73	-> 721
    //   #74	-> 726
    //   #77	-> 735
    //   #80	-> 746
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   44	17	17	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   76	39	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   140	9	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   164	11	17	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   190	33	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   238	11	17	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   264	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   311	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   379	17	18	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   618	38	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	747	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	747	1	x	D
    //   0	747	3	y	D
    //   0	747	5	z	D
    //   0	747	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	738	8	logic_noSkill	Z
    //   12	735	9	rnd	D
    //   15	732	11	tick	D
    //   18	729	13	skill_num	D
    //   21	726	15	distance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit16Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */