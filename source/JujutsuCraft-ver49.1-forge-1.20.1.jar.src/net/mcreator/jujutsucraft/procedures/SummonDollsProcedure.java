package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonDollsProcedure {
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
    //   30: aload #7
    //   32: instanceof net/minecraft/world/entity/LivingEntity
    //   35: ifeq -> 53
    //   38: aload #7
    //   40: checkcast net/minecraft/world/entity/LivingEntity
    //   43: astore #24
    //   45: aload #24
    //   47: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   50: goto -> 56
    //   53: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   56: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   59: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITEM_DOLL : Lnet/minecraftforge/registries/RegistryObject;
    //   62: invokevirtual get : ()Ljava/lang/Object;
    //   65: if_acmpne -> 95
    //   68: aload #7
    //   70: instanceof net/minecraft/world/entity/LivingEntity
    //   73: ifeq -> 92
    //   76: aload #7
    //   78: checkcast net/minecraft/world/entity/LivingEntity
    //   81: astore #26
    //   83: aload #26
    //   85: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   88: iconst_1
    //   89: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   92: goto -> 157
    //   95: aload #7
    //   97: instanceof net/minecraft/world/entity/LivingEntity
    //   100: ifeq -> 118
    //   103: aload #7
    //   105: checkcast net/minecraft/world/entity/LivingEntity
    //   108: astore #25
    //   110: aload #25
    //   112: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   115: goto -> 121
    //   118: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   121: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   124: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITEM_DOLL : Lnet/minecraftforge/registries/RegistryObject;
    //   127: invokevirtual get : ()Ljava/lang/Object;
    //   130: if_acmpne -> 157
    //   133: aload #7
    //   135: instanceof net/minecraft/world/entity/LivingEntity
    //   138: ifeq -> 157
    //   141: aload #7
    //   143: checkcast net/minecraft/world/entity/LivingEntity
    //   146: astore #26
    //   148: aload #26
    //   150: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   153: iconst_1
    //   154: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   157: aload #7
    //   159: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   162: ldc 'friend_num'
    //   164: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   167: dconst_0
    //   168: dcmpl
    //   169: ifne -> 185
    //   172: aload #7
    //   174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   177: ldc 'friend_num'
    //   179: invokestatic random : ()D
    //   182: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   185: dload_1
    //   186: dstore #10
    //   188: dload_3
    //   189: dstore #12
    //   191: dload #5
    //   193: dstore #14
    //   195: aload_0
    //   196: instanceof net/minecraft/server/level/ServerLevel
    //   199: ifeq -> 721
    //   202: aload_0
    //   203: checkcast net/minecraft/server/level/ServerLevel
    //   206: astore #24
    //   208: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.DOLL_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   211: invokevirtual get : ()Ljava/lang/Object;
    //   214: checkcast net/minecraft/world/entity/EntityType
    //   217: aload #24
    //   219: aconst_null
    //   220: aconst_null
    //   221: dload #10
    //   223: dload #12
    //   225: dload #14
    //   227: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   230: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   233: iconst_0
    //   234: iconst_0
    //   235: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   238: astore #25
    //   240: aload #25
    //   242: ifnull -> 721
    //   245: aload #25
    //   247: aload_0
    //   248: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   253: invokeinterface m_188501_ : ()F
    //   258: ldc 360.0
    //   260: fmul
    //   261: invokevirtual m_146922_ : (F)V
    //   264: aload #25
    //   266: instanceof net/minecraft/world/entity/LivingEntity
    //   269: ifeq -> 431
    //   272: aload #25
    //   274: checkcast net/minecraft/world/entity/LivingEntity
    //   277: astore #26
    //   279: aload #26
    //   281: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   284: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   287: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   290: ifeq -> 431
    //   293: aload #26
    //   295: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   298: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   301: aload #25
    //   303: instanceof net/minecraft/world/entity/LivingEntity
    //   306: ifeq -> 344
    //   309: aload #25
    //   311: checkcast net/minecraft/world/entity/LivingEntity
    //   314: astore #27
    //   316: aload #27
    //   318: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   321: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   324: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   327: ifeq -> 344
    //   330: aload #27
    //   332: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   335: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   338: invokevirtual m_22115_ : ()D
    //   341: goto -> 345
    //   344: dconst_0
    //   345: ldc2_w 0.5
    //   348: aload #7
    //   350: instanceof net/minecraft/world/entity/LivingEntity
    //   353: ifeq -> 420
    //   356: aload #7
    //   358: checkcast net/minecraft/world/entity/LivingEntity
    //   361: astore #28
    //   363: aload #28
    //   365: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   368: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   371: ifeq -> 420
    //   374: aload #7
    //   376: instanceof net/minecraft/world/entity/LivingEntity
    //   379: ifeq -> 414
    //   382: aload #7
    //   384: checkcast net/minecraft/world/entity/LivingEntity
    //   387: astore #29
    //   389: aload #29
    //   391: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   394: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   397: ifeq -> 414
    //   400: aload #29
    //   402: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   405: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   408: invokevirtual m_19564_ : ()I
    //   411: goto -> 415
    //   414: iconst_0
    //   415: iconst_1
    //   416: iadd
    //   417: goto -> 421
    //   420: iconst_0
    //   421: i2d
    //   422: dmul
    //   423: ldc2_w 3.0
    //   426: dmul
    //   427: dadd
    //   428: invokevirtual m_22100_ : (D)V
    //   431: aload #25
    //   433: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   436: ldc 'LevelResistance'
    //   438: aload #7
    //   440: instanceof net/minecraft/world/entity/LivingEntity
    //   443: ifeq -> 479
    //   446: aload #7
    //   448: checkcast net/minecraft/world/entity/LivingEntity
    //   451: astore #26
    //   453: aload #26
    //   455: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   458: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   461: ifeq -> 479
    //   464: aload #26
    //   466: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   469: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   472: invokevirtual m_19564_ : ()I
    //   475: i2d
    //   476: goto -> 480
    //   479: dconst_0
    //   480: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   483: aload #25
    //   485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   488: ldc 'OWNER_UUID'
    //   490: aload #7
    //   492: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   495: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   498: aload #25
    //   500: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   503: ldc 'friend_num'
    //   505: aload #7
    //   507: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   510: ldc 'friend_num'
    //   512: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   515: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   518: aload #25
    //   520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   523: ldc 'friend_num_worker'
    //   525: aload #7
    //   527: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   530: ldc 'friend_num'
    //   532: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   535: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   538: aload #25
    //   540: astore #26
    //   542: aload #26
    //   544: aload #7
    //   546: invokevirtual m_146908_ : ()F
    //   549: invokevirtual m_146922_ : (F)V
    //   552: aload #26
    //   554: aload #7
    //   556: invokevirtual m_146909_ : ()F
    //   559: invokevirtual m_146926_ : (F)V
    //   562: aload #26
    //   564: aload #26
    //   566: invokevirtual m_146908_ : ()F
    //   569: invokevirtual m_5618_ : (F)V
    //   572: aload #26
    //   574: aload #26
    //   576: invokevirtual m_146908_ : ()F
    //   579: invokevirtual m_5616_ : (F)V
    //   582: aload #26
    //   584: aload #26
    //   586: invokevirtual m_146908_ : ()F
    //   589: putfield f_19859_ : F
    //   592: aload #26
    //   594: aload #26
    //   596: invokevirtual m_146909_ : ()F
    //   599: putfield f_19860_ : F
    //   602: aload #26
    //   604: instanceof net/minecraft/world/entity/LivingEntity
    //   607: ifeq -> 637
    //   610: aload #26
    //   612: checkcast net/minecraft/world/entity/LivingEntity
    //   615: astore #27
    //   617: aload #27
    //   619: aload #27
    //   621: invokevirtual m_146908_ : ()F
    //   624: putfield f_20884_ : F
    //   627: aload #27
    //   629: aload #27
    //   631: invokevirtual m_146908_ : ()F
    //   634: putfield f_20886_ : F
    //   637: aload #25
    //   639: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   642: ldc 'Player'
    //   644: aload #7
    //   646: instanceof net/minecraft/world/entity/player/Player
    //   649: ifne -> 665
    //   652: aload #7
    //   654: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   657: ldc 'Player'
    //   659: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   662: ifeq -> 669
    //   665: iconst_1
    //   666: goto -> 670
    //   669: iconst_0
    //   670: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   673: aload #25
    //   675: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   678: ldc 'JujutsuSorcerer'
    //   680: aload #7
    //   682: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   685: ldc 'JujutsuSorcerer'
    //   687: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   690: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   693: aload #25
    //   695: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   698: ldc 'CurseUser'
    //   700: aload #7
    //   702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   705: ldc 'CurseUser'
    //   707: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   710: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   713: aload #24
    //   715: aload #25
    //   717: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   720: pop
    //   721: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 5
    //   #22	-> 6
    //   #23	-> 9
    //   #24	-> 12
    //   #25	-> 15
    //   #26	-> 18
    //   #27	-> 21
    //   #28	-> 24
    //   #29	-> 27
    //   #30	-> 30
    //   #31	-> 68
    //   #32	-> 83
    //   #33	-> 95
    //   #34	-> 133
    //   #35	-> 148
    //   #37	-> 157
    //   #38	-> 172
    //   #40	-> 185
    //   #41	-> 188
    //   #42	-> 191
    //   #43	-> 195
    //   #44	-> 208
    //   #45	-> 240
    //   #46	-> 245
    //   #47	-> 264
    //   #48	-> 293
    //   #49	-> 301
    //   #50	-> 348
    //   #51	-> 374
    //   #52	-> 420
    //   #49	-> 428
    //   #53	-> 431
    //   #54	-> 483
    //   #55	-> 498
    //   #56	-> 518
    //   #58	-> 538
    //   #59	-> 542
    //   #60	-> 552
    //   #61	-> 562
    //   #62	-> 572
    //   #63	-> 582
    //   #64	-> 592
    //   #65	-> 602
    //   #66	-> 617
    //   #67	-> 627
    //   #70	-> 637
    //   #71	-> 673
    //   #72	-> 693
    //   #73	-> 713
    //   #76	-> 721
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   45	8	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   83	9	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   110	8	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   148	9	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   316	28	27	_livingEntity9	Lnet/minecraft/world/entity/LivingEntity;
    //   389	25	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   363	57	28	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   279	152	26	_livingEntity13	Lnet/minecraft/world/entity/LivingEntity;
    //   453	26	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   617	20	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   542	95	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   240	481	25	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   208	513	24	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	722	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	722	1	x	D
    //   0	722	3	y	D
    //   0	722	5	z	D
    //   0	722	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	713	8	size	D
    //   12	710	10	x_pos	D
    //   15	707	12	y_pos	D
    //   18	704	14	z_pos	D
    //   21	701	16	NUM1	D
    //   24	698	18	picth	D
    //   27	695	20	yaw	D
    //   30	692	22	HP	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonDollsProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */