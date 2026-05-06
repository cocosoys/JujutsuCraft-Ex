package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIKumiyaJuzoProcedure {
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
    //   20: ifeq -> 583
    //   23: aload_0
    //   24: dload_1
    //   25: dload_3
    //   26: dload #5
    //   28: aload #7
    //   30: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   33: aload #7
    //   35: instanceof net/mcreator/jujutsucraft/entity/KumiyaJuzoEntity
    //   38: ifne -> 49
    //   41: aload #7
    //   43: instanceof net/mcreator/jujutsucraft/entity/AwasakaJiroEntity
    //   46: ifeq -> 62
    //   49: ldc2_w 8.0
    //   52: dstore #10
    //   54: ldc2_w 2.0
    //   57: dstore #12
    //   59: goto -> 108
    //   62: aload #7
    //   64: instanceof net/mcreator/jujutsucraft/entity/SudaManamiEntity
    //   67: ifeq -> 81
    //   70: ldc2_w 5.0
    //   73: dstore #10
    //   75: dconst_1
    //   76: dstore #12
    //   78: goto -> 108
    //   81: aload #7
    //   83: instanceof net/mcreator/jujutsucraft/entity/NegiToshihisaEntity
    //   86: ifeq -> 100
    //   89: ldc2_w 4.0
    //   92: dstore #10
    //   94: dconst_1
    //   95: dstore #12
    //   97: goto -> 108
    //   100: ldc2_w 2.0
    //   103: dstore #10
    //   105: dconst_1
    //   106: dstore #12
    //   108: aload #7
    //   110: instanceof net/minecraft/world/entity/LivingEntity
    //   113: ifeq -> 134
    //   116: aload #7
    //   118: checkcast net/minecraft/world/entity/LivingEntity
    //   121: astore #14
    //   123: aload #14
    //   125: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   128: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   131: ifne -> 183
    //   134: aload #7
    //   136: instanceof net/minecraft/world/entity/LivingEntity
    //   139: ifeq -> 183
    //   142: aload #7
    //   144: checkcast net/minecraft/world/entity/LivingEntity
    //   147: astore #15
    //   149: aload #15
    //   151: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   154: invokevirtual m_5776_ : ()Z
    //   157: ifne -> 183
    //   160: aload #15
    //   162: new net/minecraft/world/effect/MobEffectInstance
    //   165: dup
    //   166: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   169: ldc 2147483647
    //   171: dload #10
    //   173: d2i
    //   174: iconst_0
    //   175: iconst_0
    //   176: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   179: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   182: pop
    //   183: aload #7
    //   185: instanceof net/minecraft/world/entity/LivingEntity
    //   188: ifeq -> 209
    //   191: aload #7
    //   193: checkcast net/minecraft/world/entity/LivingEntity
    //   196: astore #14
    //   198: aload #14
    //   200: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   203: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   206: ifne -> 258
    //   209: aload #7
    //   211: instanceof net/minecraft/world/entity/LivingEntity
    //   214: ifeq -> 258
    //   217: aload #7
    //   219: checkcast net/minecraft/world/entity/LivingEntity
    //   222: astore #15
    //   224: aload #15
    //   226: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   229: invokevirtual m_5776_ : ()Z
    //   232: ifne -> 258
    //   235: aload #15
    //   237: new net/minecraft/world/effect/MobEffectInstance
    //   240: dup
    //   241: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   244: ldc 2147483647
    //   246: dload #12
    //   248: d2i
    //   249: iconst_0
    //   250: iconst_0
    //   251: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   254: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   257: pop
    //   258: aload #7
    //   260: instanceof net/minecraft/world/entity/Mob
    //   263: ifeq -> 281
    //   266: aload #7
    //   268: checkcast net/minecraft/world/entity/Mob
    //   271: astore #14
    //   273: aload #14
    //   275: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   278: goto -> 282
    //   281: aconst_null
    //   282: instanceof net/minecraft/world/entity/LivingEntity
    //   285: ifeq -> 572
    //   288: aload #7
    //   290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   293: ldc 'cnt_x'
    //   295: aload #7
    //   297: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   300: ldc 'cnt_x'
    //   302: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   305: dconst_1
    //   306: dadd
    //   307: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   310: aload #7
    //   312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   315: ldc 'cnt_x'
    //   317: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   320: ldc2_w 10.0
    //   323: dcmpl
    //   324: ifle -> 583
    //   327: aload #7
    //   329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   332: ldc 'skill'
    //   334: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   337: dconst_0
    //   338: dcmpl
    //   339: ifne -> 583
    //   342: aload #7
    //   344: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   347: ldc 'cnt_x'
    //   349: dconst_0
    //   350: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   353: aload #7
    //   355: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   358: aload_0
    //   359: aload #7
    //   361: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   364: aload #7
    //   366: instanceof net/mcreator/jujutsucraft/entity/AwasakaJiroEntity
    //   369: ifeq -> 583
    //   372: aload #7
    //   374: instanceof net/minecraft/world/entity/LivingEntity
    //   377: ifeq -> 395
    //   380: aload #7
    //   382: checkcast net/minecraft/world/entity/LivingEntity
    //   385: astore #15
    //   387: aload #15
    //   389: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   392: goto -> 398
    //   395: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   398: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   401: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   404: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   407: if_acmpne -> 583
    //   410: aload #7
    //   412: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   415: ldc 'flag1'
    //   417: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   420: ifne -> 583
    //   423: aload #7
    //   425: instanceof net/minecraft/world/entity/LivingEntity
    //   428: ifeq -> 446
    //   431: aload #7
    //   433: checkcast net/minecraft/world/entity/LivingEntity
    //   436: astore #16
    //   438: aload #16
    //   440: invokevirtual m_21223_ : ()F
    //   443: goto -> 448
    //   446: ldc -1.0
    //   448: f2d
    //   449: aload #7
    //   451: instanceof net/minecraft/world/entity/LivingEntity
    //   454: ifeq -> 472
    //   457: aload #7
    //   459: checkcast net/minecraft/world/entity/LivingEntity
    //   462: astore #17
    //   464: aload #17
    //   466: invokevirtual m_21233_ : ()F
    //   469: goto -> 474
    //   472: ldc -1.0
    //   474: f2d
    //   475: ldc2_w 0.75
    //   478: dmul
    //   479: dcmpg
    //   480: ifge -> 583
    //   483: aload #7
    //   485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   488: ldc 'flag1'
    //   490: iconst_1
    //   491: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   494: aload #7
    //   496: instanceof net/minecraft/world/entity/LivingEntity
    //   499: ifeq -> 569
    //   502: aload #7
    //   504: checkcast net/minecraft/world/entity/LivingEntity
    //   507: astore #18
    //   509: new net/minecraft/world/item/ItemStack
    //   512: dup
    //   513: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.KNIFE : Lnet/minecraftforge/registries/RegistryObject;
    //   516: invokevirtual get : ()Ljava/lang/Object;
    //   519: checkcast net/minecraft/world/level/ItemLike
    //   522: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   525: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   528: astore #19
    //   530: aload #19
    //   532: iconst_1
    //   533: invokevirtual m_41764_ : (I)V
    //   536: aload #18
    //   538: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   541: aload #19
    //   543: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   546: aload #18
    //   548: instanceof net/minecraft/world/entity/player/Player
    //   551: ifeq -> 569
    //   554: aload #18
    //   556: checkcast net/minecraft/world/entity/player/Player
    //   559: astore #20
    //   561: aload #20
    //   563: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   566: invokevirtual m_6596_ : ()V
    //   569: goto -> 583
    //   572: aload #7
    //   574: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   577: ldc 'cnt_x'
    //   579: dconst_0
    //   580: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   583: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 5
    //   #23	-> 6
    //   #24	-> 9
    //   #25	-> 12
    //   #26	-> 15
    //   #27	-> 23
    //   #28	-> 33
    //   #29	-> 49
    //   #30	-> 54
    //   #31	-> 62
    //   #32	-> 70
    //   #33	-> 75
    //   #34	-> 81
    //   #35	-> 89
    //   #36	-> 94
    //   #38	-> 100
    //   #39	-> 105
    //   #41	-> 108
    //   #42	-> 134
    //   #43	-> 160
    //   #45	-> 183
    //   #46	-> 209
    //   #47	-> 235
    //   #49	-> 258
    //   #50	-> 288
    //   #51	-> 310
    //   #52	-> 342
    //   #53	-> 353
    //   #54	-> 358
    //   #55	-> 364
    //   #56	-> 372
    //   #57	-> 410
    //   #58	-> 423
    //   #59	-> 483
    //   #60	-> 494
    //   #61	-> 509
    //   #62	-> 530
    //   #63	-> 536
    //   #64	-> 546
    //   #65	-> 561
    //   #66	-> 569
    //   #73	-> 572
    //   #76	-> 583
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   123	11	14	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   149	34	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   198	11	14	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   224	34	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   273	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   387	8	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   438	8	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   464	8	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   561	8	20	_player	Lnet/minecraft/world/entity/player/Player;
    //   530	39	19	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   509	60	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	584	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	584	1	x	D
    //   0	584	3	y	D
    //   0	584	5	z	D
    //   0	584	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	575	8	rnd	D
    //   12	572	10	level_st	D
    //   15	569	12	level_df	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIKumiyaJuzoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */