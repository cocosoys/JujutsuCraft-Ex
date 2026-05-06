package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIDollsProcedure {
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
    //   26: ifeq -> 767
    //   29: aload_0
    //   30: dload_1
    //   31: dload_3
    //   32: dload #5
    //   34: aload #7
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   39: aload #7
    //   41: instanceof net/minecraft/world/entity/LivingEntity
    //   44: ifeq -> 79
    //   47: aload #7
    //   49: checkcast net/minecraft/world/entity/LivingEntity
    //   52: astore #18
    //   54: aload #18
    //   56: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   59: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   62: ifeq -> 79
    //   65: aload #18
    //   67: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   70: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   73: invokevirtual m_19564_ : ()I
    //   76: goto -> 80
    //   79: iconst_0
    //   80: i2d
    //   81: aload #7
    //   83: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   86: ldc 'LevelResistance'
    //   88: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   91: dcmpg
    //   92: ifge -> 152
    //   95: aload #7
    //   97: instanceof net/minecraft/world/entity/LivingEntity
    //   100: ifeq -> 152
    //   103: aload #7
    //   105: checkcast net/minecraft/world/entity/LivingEntity
    //   108: astore #19
    //   110: aload #19
    //   112: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   115: invokevirtual m_5776_ : ()Z
    //   118: ifne -> 152
    //   121: aload #19
    //   123: new net/minecraft/world/effect/MobEffectInstance
    //   126: dup
    //   127: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   130: ldc 2147483647
    //   132: aload #7
    //   134: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   137: ldc 'LevelResistance'
    //   139: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   142: d2i
    //   143: iconst_0
    //   144: iconst_0
    //   145: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   148: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   151: pop
    //   152: aload #7
    //   154: instanceof net/minecraft/world/entity/Mob
    //   157: ifeq -> 175
    //   160: aload #7
    //   162: checkcast net/minecraft/world/entity/Mob
    //   165: astore #18
    //   167: aload #18
    //   169: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   172: goto -> 176
    //   175: aconst_null
    //   176: instanceof net/minecraft/world/entity/LivingEntity
    //   179: ifeq -> 540
    //   182: aload #7
    //   184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   187: ldc 'cnt_x'
    //   189: aload #7
    //   191: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   194: ldc 'cnt_x'
    //   196: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   199: dconst_1
    //   200: dadd
    //   201: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   204: aload #7
    //   206: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   209: ldc 'cnt_x'
    //   211: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   214: ldc2_w 10.0
    //   217: dcmpl
    //   218: ifle -> 551
    //   221: aload #7
    //   223: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   226: ldc 'skill'
    //   228: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   231: dconst_0
    //   232: dcmpl
    //   233: ifne -> 551
    //   236: aload #7
    //   238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   241: ldc 'cnt_x'
    //   243: ldc2_w -10.0
    //   246: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   249: aload #7
    //   251: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   254: aload #7
    //   256: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   259: dstore #12
    //   261: aload #7
    //   263: instanceof net/minecraft/world/entity/LivingEntity
    //   266: ifeq -> 293
    //   269: aload #7
    //   271: checkcast net/minecraft/world/entity/LivingEntity
    //   274: astore #19
    //   276: aload #19
    //   278: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   281: invokevirtual get : ()Ljava/lang/Object;
    //   284: checkcast net/minecraft/world/effect/MobEffect
    //   287: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   290: ifne -> 334
    //   293: dload #12
    //   295: ldc2_w 4.0
    //   298: dcmpl
    //   299: ifle -> 334
    //   302: dload #12
    //   304: ldc2_w 16.0
    //   307: dcmpg
    //   308: ifge -> 334
    //   311: invokestatic random : ()D
    //   314: ldc2_w 0.1
    //   317: dcmpg
    //   318: ifge -> 334
    //   321: ldc2_w 6.0
    //   324: dstore #8
    //   326: dconst_0
    //   327: dstore #14
    //   329: ldc2_w 50.0
    //   332: dstore #16
    //   334: dload #8
    //   336: dconst_0
    //   337: dcmpl
    //   338: ifle -> 531
    //   341: aload #7
    //   343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   346: ldc 'skill'
    //   348: ldc2_w 1700.0
    //   351: dload #8
    //   353: dadd
    //   354: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   357: dload #14
    //   359: dconst_0
    //   360: dcmpl
    //   361: ifle -> 421
    //   364: aload #7
    //   366: instanceof net/minecraft/world/entity/LivingEntity
    //   369: ifeq -> 418
    //   372: aload #7
    //   374: checkcast net/minecraft/world/entity/LivingEntity
    //   377: astore #19
    //   379: aload #19
    //   381: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   384: invokevirtual m_5776_ : ()Z
    //   387: ifne -> 418
    //   390: aload #19
    //   392: new net/minecraft/world/effect/MobEffectInstance
    //   395: dup
    //   396: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   399: invokevirtual get : ()Ljava/lang/Object;
    //   402: checkcast net/minecraft/world/effect/MobEffect
    //   405: dload #16
    //   407: d2i
    //   408: iconst_0
    //   409: iconst_0
    //   410: iconst_0
    //   411: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   414: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   417: pop
    //   418: goto -> 475
    //   421: aload #7
    //   423: instanceof net/minecraft/world/entity/LivingEntity
    //   426: ifeq -> 475
    //   429: aload #7
    //   431: checkcast net/minecraft/world/entity/LivingEntity
    //   434: astore #19
    //   436: aload #19
    //   438: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   441: invokevirtual m_5776_ : ()Z
    //   444: ifne -> 475
    //   447: aload #19
    //   449: new net/minecraft/world/effect/MobEffectInstance
    //   452: dup
    //   453: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   456: invokevirtual get : ()Ljava/lang/Object;
    //   459: checkcast net/minecraft/world/effect/MobEffect
    //   462: dload #16
    //   464: d2i
    //   465: iconst_0
    //   466: iconst_0
    //   467: iconst_0
    //   468: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   471: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   474: pop
    //   475: aload #7
    //   477: instanceof net/minecraft/world/entity/LivingEntity
    //   480: ifeq -> 528
    //   483: aload #7
    //   485: checkcast net/minecraft/world/entity/LivingEntity
    //   488: astore #19
    //   490: aload #19
    //   492: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   495: invokevirtual m_5776_ : ()Z
    //   498: ifne -> 528
    //   501: aload #19
    //   503: new net/minecraft/world/effect/MobEffectInstance
    //   506: dup
    //   507: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   510: invokevirtual get : ()Ljava/lang/Object;
    //   513: checkcast net/minecraft/world/effect/MobEffect
    //   516: ldc 2147483647
    //   518: iconst_0
    //   519: iconst_0
    //   520: iconst_0
    //   521: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   524: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   527: pop
    //   528: goto -> 551
    //   531: aload_0
    //   532: aload #7
    //   534: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   537: goto -> 551
    //   540: aload #7
    //   542: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   545: ldc 'cnt_x'
    //   547: dconst_0
    //   548: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   551: aload #7
    //   553: instanceof net/mcreator/jujutsucraft/entity/Doll1Entity
    //   556: ifeq -> 586
    //   559: aload #7
    //   561: checkcast net/mcreator/jujutsucraft/entity/Doll1Entity
    //   564: astore #18
    //   566: aload #18
    //   568: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   571: getstatic net/mcreator/jujutsucraft/entity/Doll1Entity.DATA_move : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   574: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   577: checkcast java/lang/Integer
    //   580: invokevirtual intValue : ()I
    //   583: goto -> 587
    //   586: iconst_0
    //   587: iconst_1
    //   588: if_icmpne -> 622
    //   591: aload #7
    //   593: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   596: ldc 'skill'
    //   598: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   601: dconst_0
    //   602: dcmpl
    //   603: ifne -> 622
    //   606: aload #7
    //   608: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   611: invokevirtual m_5776_ : ()Z
    //   614: ifne -> 622
    //   617: aload #7
    //   619: invokevirtual m_146870_ : ()V
    //   622: aload #7
    //   624: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   627: ldc 'cnt_life'
    //   629: aload #7
    //   631: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   634: ldc 'cnt_life'
    //   636: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   639: dconst_1
    //   640: dadd
    //   641: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   644: aload #7
    //   646: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   649: ldc 'cnt_life'
    //   651: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   654: ldc2_w 1200.0
    //   657: dcmpl
    //   658: ifle -> 767
    //   661: aload #7
    //   663: astore #18
    //   665: aload #18
    //   667: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   670: invokevirtual m_5776_ : ()Z
    //   673: ifne -> 767
    //   676: aload #18
    //   678: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   681: ifnull -> 767
    //   684: aload #18
    //   686: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   689: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   692: new net/minecraft/commands/CommandSourceStack
    //   695: dup
    //   696: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   699: aload #18
    //   701: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   704: aload #18
    //   706: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   709: aload #18
    //   711: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   714: instanceof net/minecraft/server/level/ServerLevel
    //   717: ifeq -> 731
    //   720: aload #18
    //   722: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   725: checkcast net/minecraft/server/level/ServerLevel
    //   728: goto -> 732
    //   731: aconst_null
    //   732: iconst_4
    //   733: aload #18
    //   735: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   738: invokeinterface getString : ()Ljava/lang/String;
    //   743: aload #18
    //   745: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   748: aload #18
    //   750: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   753: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   756: aload #18
    //   758: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   761: ldc 'kill @s'
    //   763: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   766: pop
    //   767: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 5
    //   #20	-> 6
    //   #21	-> 9
    //   #22	-> 12
    //   #23	-> 15
    //   #24	-> 18
    //   #25	-> 21
    //   #26	-> 29
    //   #27	-> 39
    //   #28	-> 95
    //   #29	-> 121
    //   #31	-> 152
    //   #32	-> 182
    //   #33	-> 204
    //   #34	-> 236
    //   #35	-> 249
    //   #36	-> 254
    //   #37	-> 261
    //   #38	-> 293
    //   #39	-> 311
    //   #40	-> 321
    //   #41	-> 326
    //   #42	-> 329
    //   #46	-> 334
    //   #47	-> 341
    //   #48	-> 357
    //   #49	-> 364
    //   #50	-> 390
    //   #52	-> 421
    //   #53	-> 447
    //   #55	-> 475
    //   #56	-> 501
    //   #58	-> 531
    //   #62	-> 540
    //   #64	-> 551
    //   #65	-> 591
    //   #66	-> 606
    //   #67	-> 617
    //   #70	-> 622
    //   #71	-> 644
    //   #73	-> 661
    //   #74	-> 665
    //   #75	-> 684
    //   #76	-> 735
    //   #75	-> 763
    //   #81	-> 767
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   54	25	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   110	42	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   167	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   276	17	19	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   379	39	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   436	39	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   490	38	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   566	20	18	_datEntI	Lnet/mcreator/jujutsucraft/entity/Doll1Entity;
    //   665	102	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	768	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	768	1	x	D
    //   0	768	3	y	D
    //   0	768	5	z	D
    //   0	768	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	759	8	rnd	D
    //   12	756	10	strength	D
    //   15	753	12	distance	D
    //   18	750	14	level	D
    //   21	747	16	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIDollsProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */