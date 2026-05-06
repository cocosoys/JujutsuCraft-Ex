package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class DeepConcentrationItadoriProcedure {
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
    //   33: dconst_0
    //   34: dstore #24
    //   36: dconst_0
    //   37: dstore #26
    //   39: dconst_0
    //   40: dstore #28
    //   42: dconst_0
    //   43: dstore #30
    //   45: dconst_0
    //   46: dstore #32
    //   48: aload #7
    //   50: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   53: ldc 'cnt1'
    //   55: aload #7
    //   57: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   60: ldc 'cnt1'
    //   62: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   65: dconst_1
    //   66: dadd
    //   67: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   70: aload #7
    //   72: invokevirtual m_20185_ : ()D
    //   75: dstore #12
    //   77: aload #7
    //   79: invokevirtual m_20186_ : ()D
    //   82: aload #7
    //   84: invokevirtual m_20206_ : ()F
    //   87: f2d
    //   88: ldc2_w 0.5
    //   91: dmul
    //   92: dadd
    //   93: dstore #14
    //   95: aload #7
    //   97: invokevirtual m_20189_ : ()D
    //   100: dstore #16
    //   102: aload #7
    //   104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   107: ldc 'cnt1'
    //   109: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   112: dconst_1
    //   113: dcmpl
    //   114: ifne -> 471
    //   117: aload #7
    //   119: astore #34
    //   121: aload #34
    //   123: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   126: invokevirtual m_5776_ : ()Z
    //   129: ifne -> 223
    //   132: aload #34
    //   134: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   137: ifnull -> 223
    //   140: aload #34
    //   142: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   145: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   148: new net/minecraft/commands/CommandSourceStack
    //   151: dup
    //   152: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   155: aload #34
    //   157: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   160: aload #34
    //   162: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   165: aload #34
    //   167: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   170: instanceof net/minecraft/server/level/ServerLevel
    //   173: ifeq -> 187
    //   176: aload #34
    //   178: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   181: checkcast net/minecraft/server/level/ServerLevel
    //   184: goto -> 188
    //   187: aconst_null
    //   188: iconst_4
    //   189: aload #34
    //   191: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   194: invokeinterface getString : ()Ljava/lang/String;
    //   199: aload #34
    //   201: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   204: aload #34
    //   206: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   209: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   212: aload #34
    //   214: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   217: ldc 'stopsound @s'
    //   219: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   222: pop
    //   223: aload #7
    //   225: astore #34
    //   227: aload #34
    //   229: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   232: invokevirtual m_5776_ : ()Z
    //   235: ifne -> 329
    //   238: aload #34
    //   240: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   243: ifnull -> 329
    //   246: aload #34
    //   248: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   251: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   254: new net/minecraft/commands/CommandSourceStack
    //   257: dup
    //   258: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   261: aload #34
    //   263: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   266: aload #34
    //   268: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   271: aload #34
    //   273: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   276: instanceof net/minecraft/server/level/ServerLevel
    //   279: ifeq -> 293
    //   282: aload #34
    //   284: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   287: checkcast net/minecraft/server/level/ServerLevel
    //   290: goto -> 294
    //   293: aconst_null
    //   294: iconst_4
    //   295: aload #34
    //   297: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   300: invokeinterface getString : ()Ljava/lang/String;
    //   305: aload #34
    //   307: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   310: aload #34
    //   312: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   315: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   318: aload #34
    //   320: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   323: ldc 'playsound jujutsucraft:slow_motion_end master @s ~ ~ ~ 1 1 1'
    //   325: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   328: pop
    //   329: aload #7
    //   331: instanceof net/minecraft/world/entity/LivingEntity
    //   334: ifeq -> 376
    //   337: aload #7
    //   339: checkcast net/minecraft/world/entity/LivingEntity
    //   342: astore #34
    //   344: aload #34
    //   346: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   349: invokevirtual m_5776_ : ()Z
    //   352: ifne -> 376
    //   355: aload #34
    //   357: new net/minecraft/world/effect/MobEffectInstance
    //   360: dup
    //   361: getstatic net/minecraft/world/effect/MobEffects.f_19610_ : Lnet/minecraft/world/effect/MobEffect;
    //   364: bipush #35
    //   366: iconst_0
    //   367: iconst_0
    //   368: iconst_0
    //   369: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   372: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   375: pop
    //   376: aload #7
    //   378: instanceof net/minecraft/world/entity/LivingEntity
    //   381: ifeq -> 423
    //   384: aload #7
    //   386: checkcast net/minecraft/world/entity/LivingEntity
    //   389: astore #34
    //   391: aload #34
    //   393: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   396: invokevirtual m_5776_ : ()Z
    //   399: ifne -> 423
    //   402: aload #34
    //   404: new net/minecraft/world/effect/MobEffectInstance
    //   407: dup
    //   408: getstatic net/minecraft/world/effect/MobEffects.f_19611_ : Lnet/minecraft/world/effect/MobEffect;
    //   411: bipush #35
    //   413: iconst_0
    //   414: iconst_0
    //   415: iconst_0
    //   416: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   419: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   422: pop
    //   423: aload #7
    //   425: instanceof net/minecraft/world/entity/LivingEntity
    //   428: ifeq -> 471
    //   431: aload #7
    //   433: checkcast net/minecraft/world/entity/LivingEntity
    //   436: astore #34
    //   438: aload #34
    //   440: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   443: invokevirtual m_5776_ : ()Z
    //   446: ifne -> 471
    //   449: aload #34
    //   451: new net/minecraft/world/effect/MobEffectInstance
    //   454: dup
    //   455: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   458: bipush #25
    //   460: bipush #9
    //   462: iconst_0
    //   463: iconst_0
    //   464: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   467: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   470: pop
    //   471: aload #7
    //   473: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   476: ldc 'cnt1'
    //   478: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   481: ldc2_w 25.0
    //   484: dcmpl
    //   485: ifle -> 692
    //   488: aload #7
    //   490: instanceof net/minecraft/world/entity/LivingEntity
    //   493: ifeq -> 518
    //   496: aload #7
    //   498: checkcast net/minecraft/world/entity/LivingEntity
    //   501: astore #34
    //   503: aload #34
    //   505: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   508: invokevirtual get : ()Ljava/lang/Object;
    //   511: checkcast net/minecraft/world/effect/MobEffect
    //   514: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   517: pop
    //   518: aload #7
    //   520: instanceof net/minecraft/world/entity/LivingEntity
    //   523: ifeq -> 548
    //   526: aload #7
    //   528: checkcast net/minecraft/world/entity/LivingEntity
    //   531: astore #34
    //   533: aload #34
    //   535: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   538: invokevirtual get : ()Ljava/lang/Object;
    //   541: checkcast net/minecraft/world/effect/MobEffect
    //   544: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   547: pop
    //   548: aload #7
    //   550: instanceof net/minecraft/world/entity/LivingEntity
    //   553: ifeq -> 647
    //   556: aload #7
    //   558: checkcast net/minecraft/world/entity/LivingEntity
    //   561: astore #34
    //   563: aload #34
    //   565: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   568: invokevirtual m_5776_ : ()Z
    //   571: ifne -> 647
    //   574: aload #34
    //   576: new net/minecraft/world/effect/MobEffectInstance
    //   579: dup
    //   580: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEEP_CONCENTRATION : Lnet/minecraftforge/registries/RegistryObject;
    //   583: invokevirtual get : ()Ljava/lang/Object;
    //   586: checkcast net/minecraft/world/effect/MobEffect
    //   589: sipush #1800
    //   592: aload #7
    //   594: instanceof net/minecraft/world/entity/LivingEntity
    //   597: ifeq -> 632
    //   600: aload #7
    //   602: checkcast net/minecraft/world/entity/LivingEntity
    //   605: astore #35
    //   607: aload #35
    //   609: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   612: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   615: ifeq -> 632
    //   618: aload #35
    //   620: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   623: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   626: invokevirtual m_19564_ : ()I
    //   629: goto -> 633
    //   632: iconst_0
    //   633: bipush #9
    //   635: invokestatic min : (II)I
    //   638: iconst_1
    //   639: iconst_1
    //   640: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   643: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   646: pop
    //   647: iconst_1
    //   648: istore #34
    //   650: aload #7
    //   652: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   655: aconst_null
    //   656: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   659: iload #34
    //   661: aload #7
    //   663: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   668: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   671: aload_0
    //   672: dload_1
    //   673: dload_3
    //   674: dload #5
    //   676: aload #7
    //   678: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   681: aload #7
    //   683: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   686: ldc 'skill'
    //   688: dconst_0
    //   689: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   692: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 5
    //   #19	-> 6
    //   #20	-> 9
    //   #21	-> 12
    //   #22	-> 15
    //   #23	-> 18
    //   #24	-> 21
    //   #25	-> 24
    //   #26	-> 27
    //   #27	-> 30
    //   #28	-> 33
    //   #29	-> 36
    //   #30	-> 39
    //   #31	-> 42
    //   #32	-> 45
    //   #33	-> 48
    //   #34	-> 70
    //   #35	-> 77
    //   #36	-> 95
    //   #37	-> 102
    //   #39	-> 117
    //   #40	-> 121
    //   #41	-> 140
    //   #42	-> 191
    //   #41	-> 219
    //   #46	-> 223
    //   #47	-> 227
    //   #48	-> 246
    //   #49	-> 297
    //   #48	-> 325
    //   #52	-> 329
    //   #53	-> 355
    //   #54	-> 376
    //   #55	-> 402
    //   #56	-> 423
    //   #57	-> 449
    //   #59	-> 471
    //   #60	-> 488
    //   #61	-> 503
    //   #62	-> 518
    //   #63	-> 533
    //   #64	-> 548
    //   #65	-> 574
    //   #66	-> 592
    //   #65	-> 643
    //   #68	-> 647
    //   #69	-> 650
    //   #74	-> 671
    //   #75	-> 681
    //   #77	-> 692
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   121	102	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   227	102	34	_ent	Lnet/minecraft/world/entity/Entity;
    //   344	32	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   391	32	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   438	33	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   503	15	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   533	15	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   607	25	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   563	84	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   650	21	34	_setval	Z
    //   0	693	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	693	1	x	D
    //   0	693	3	y	D
    //   0	693	5	z	D
    //   0	693	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	684	8	logic_a	Z
    //   12	681	9	logic_attack	Z
    //   15	678	10	dis	D
    //   18	675	12	x_pos	D
    //   21	672	14	y_pos	D
    //   24	669	16	z_pos	D
    //   27	666	18	yaw	D
    //   30	663	20	picth	D
    //   33	660	22	power	D
    //   36	657	24	repeat_num	D
    //   39	654	26	x_power	D
    //   42	651	28	y_power	D
    //   45	648	30	z_power	D
    //   48	645	32	max_power	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DeepConcentrationItadoriProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */