package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class PlayerTickSecondTechniqueProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   15: astore #12
    //   17: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   20: astore #13
    //   22: iconst_0
    //   23: istore #14
    //   25: iconst_0
    //   26: istore #15
    //   28: iconst_0
    //   29: istore #16
    //   31: iconst_0
    //   32: istore #17
    //   34: aload #7
    //   36: instanceof net/minecraft/server/level/ServerPlayer
    //   39: ifeq -> 557
    //   42: aload #7
    //   44: checkcast net/minecraft/server/level/ServerPlayer
    //   47: astore #18
    //   49: aload #18
    //   51: getfield f_19797_ : I
    //   54: bipush #6
    //   56: irem
    //   57: ifne -> 557
    //   60: aload #7
    //   62: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   65: aconst_null
    //   66: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   69: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   72: dup
    //   73: invokespecial <init> : ()V
    //   76: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   79: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   82: astore #19
    //   84: aload #7
    //   86: instanceof net/minecraft/world/entity/LivingEntity
    //   89: ifeq -> 107
    //   92: aload #7
    //   94: checkcast net/minecraft/world/entity/LivingEntity
    //   97: astore #20
    //   99: aload #20
    //   101: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   104: goto -> 110
    //   107: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   110: astore #12
    //   112: aload #12
    //   114: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   117: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.LOUDSPEAKER : Lnet/minecraftforge/registries/RegistryObject;
    //   120: invokevirtual get : ()Ljava/lang/Object;
    //   123: if_acmpne -> 216
    //   126: aload #12
    //   128: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   131: ldc 'Used'
    //   133: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   136: ifne -> 216
    //   139: aload #7
    //   141: instanceof net/minecraft/world/entity/player/Player
    //   144: ifeq -> 170
    //   147: aload #7
    //   149: checkcast net/minecraft/world/entity/player/Player
    //   152: astore #20
    //   154: aload #20
    //   156: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   159: aload #12
    //   161: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   164: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   167: ifne -> 216
    //   170: aload #19
    //   172: getfield SecondTechnique : Z
    //   175: ifne -> 187
    //   178: aload #19
    //   180: iconst_1
    //   181: putfield SecondTechnique : Z
    //   184: iconst_1
    //   185: istore #17
    //   187: aload #19
    //   189: getfield PlayerCurseTechnique2 : D
    //   192: ldc2_w 3.0
    //   195: dcmpl
    //   196: ifeq -> 415
    //   199: aload #19
    //   201: ldc2_w 3.0
    //   204: putfield PlayerCurseTechnique2 : D
    //   207: iconst_1
    //   208: istore #14
    //   210: iconst_1
    //   211: istore #17
    //   213: goto -> 415
    //   216: aload #7
    //   218: instanceof net/minecraft/world/entity/LivingEntity
    //   221: ifeq -> 308
    //   224: aload #7
    //   226: checkcast net/minecraft/world/entity/LivingEntity
    //   229: astore #21
    //   231: aload #21
    //   233: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   236: invokevirtual get : ()Ljava/lang/Object;
    //   239: checkcast net/minecraft/world/effect/MobEffect
    //   242: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   245: ifeq -> 308
    //   248: aload #19
    //   250: getfield PlayerCurseTechnique2 : D
    //   253: dconst_1
    //   254: dcmpl
    //   255: ifeq -> 276
    //   258: aload #19
    //   260: dconst_1
    //   261: putfield PlayerCurseTechnique2 : D
    //   264: aload #19
    //   266: iconst_1
    //   267: putfield SecondTechnique : Z
    //   270: iconst_1
    //   271: istore #14
    //   273: iconst_1
    //   274: istore #17
    //   276: aload #19
    //   278: getfield PlayerCurseTechnique : D
    //   281: ldc2_w 21.0
    //   284: dcmpl
    //   285: ifne -> 415
    //   288: aload #19
    //   290: getfield SecondTechnique : Z
    //   293: ifne -> 415
    //   296: aload #19
    //   298: iconst_1
    //   299: putfield SecondTechnique : Z
    //   302: iconst_1
    //   303: istore #17
    //   305: goto -> 415
    //   308: aload #7
    //   310: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/item/ItemStack;
    //   313: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   316: astore #13
    //   318: aload #13
    //   320: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   323: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DEATH_PAINTING : Lnet/minecraftforge/registries/RegistryObject;
    //   326: invokevirtual get : ()Ljava/lang/Object;
    //   329: if_acmpne -> 368
    //   332: aload #13
    //   334: invokevirtual m_41613_ : ()I
    //   337: bipush #9
    //   339: if_icmplt -> 368
    //   342: aload #19
    //   344: getfield PlayerCurseTechnique2 : D
    //   347: ldc2_w 10.0
    //   350: dcmpl
    //   351: ifeq -> 415
    //   354: aload #19
    //   356: ldc2_w 10.0
    //   359: putfield PlayerCurseTechnique2 : D
    //   362: iconst_1
    //   363: istore #17
    //   365: goto -> 415
    //   368: aload #19
    //   370: getfield SecondTechnique : Z
    //   373: ifeq -> 385
    //   376: aload #19
    //   378: iconst_0
    //   379: putfield SecondTechnique : Z
    //   382: iconst_1
    //   383: istore #17
    //   385: aload #19
    //   387: getfield PlayerCurseTechnique2 : D
    //   390: aload #19
    //   392: getfield PlayerCurseTechnique : D
    //   395: dcmpl
    //   396: ifeq -> 415
    //   399: aload #19
    //   401: aload #19
    //   403: getfield PlayerCurseTechnique : D
    //   406: putfield PlayerCurseTechnique2 : D
    //   409: iconst_1
    //   410: istore #14
    //   412: iconst_1
    //   413: istore #17
    //   415: iload #14
    //   417: ifeq -> 545
    //   420: iconst_1
    //   421: istore #17
    //   423: aload #7
    //   425: astore #20
    //   427: aload #20
    //   429: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   432: invokevirtual m_5776_ : ()Z
    //   435: ifne -> 529
    //   438: aload #20
    //   440: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   443: ifnull -> 529
    //   446: aload #20
    //   448: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   451: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   454: new net/minecraft/commands/CommandSourceStack
    //   457: dup
    //   458: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   461: aload #20
    //   463: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   466: aload #20
    //   468: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   471: aload #20
    //   473: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   476: instanceof net/minecraft/server/level/ServerLevel
    //   479: ifeq -> 493
    //   482: aload #20
    //   484: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   487: checkcast net/minecraft/server/level/ServerLevel
    //   490: goto -> 494
    //   493: aconst_null
    //   494: iconst_4
    //   495: aload #20
    //   497: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   500: invokeinterface getString : ()Ljava/lang/String;
    //   505: aload #20
    //   507: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   510: aload #20
    //   512: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   515: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   518: aload #20
    //   520: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   523: ldc 'playsound ui.button.click master @s'
    //   525: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   528: pop
    //   529: aload #19
    //   531: iconst_1
    //   532: putfield noChangeTechnique : Z
    //   535: aload_0
    //   536: dload_1
    //   537: dload_3
    //   538: dload #5
    //   540: aload #7
    //   542: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   545: iload #17
    //   547: ifeq -> 557
    //   550: aload #19
    //   552: aload #7
    //   554: invokevirtual syncPlayerVariables : (Lnet/minecraft/world/entity/Entity;)V
    //   557: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #19	-> 0
    //   #20	-> 5
    //   #21	-> 6
    //   #22	-> 9
    //   #23	-> 12
    //   #24	-> 17
    //   #25	-> 22
    //   #26	-> 25
    //   #27	-> 28
    //   #28	-> 31
    //   #29	-> 34
    //   #30	-> 60
    //   #31	-> 84
    //   #32	-> 112
    //   #33	-> 170
    //   #34	-> 178
    //   #35	-> 184
    //   #37	-> 187
    //   #38	-> 199
    //   #39	-> 207
    //   #40	-> 210
    //   #42	-> 216
    //   #43	-> 248
    //   #44	-> 258
    //   #45	-> 264
    //   #46	-> 270
    //   #47	-> 273
    //   #49	-> 276
    //   #50	-> 288
    //   #51	-> 296
    //   #52	-> 302
    //   #56	-> 308
    //   #57	-> 318
    //   #58	-> 342
    //   #59	-> 354
    //   #60	-> 362
    //   #63	-> 368
    //   #64	-> 376
    //   #65	-> 382
    //   #67	-> 385
    //   #68	-> 399
    //   #69	-> 409
    //   #70	-> 412
    //   #74	-> 415
    //   #75	-> 420
    //   #77	-> 423
    //   #78	-> 427
    //   #79	-> 446
    //   #80	-> 497
    //   #79	-> 525
    //   #83	-> 529
    //   #84	-> 535
    //   #86	-> 545
    //   #87	-> 550
    //   #90	-> 557
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   99	8	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   154	16	20	_plrCldCheck2	Lnet/minecraft/world/entity/player/Player;
    //   231	77	21	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   427	102	20	_ent	Lnet/minecraft/world/entity/Entity;
    //   84	473	19	playerVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   49	508	18	serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   0	558	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	558	1	x	D
    //   0	558	3	y	D
    //   0	558	5	z	D
    //   0	558	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	549	8	old_select	D
    //   12	546	10	old_technique	D
    //   17	541	12	item_a	Lnet/minecraft/world/item/ItemStack;
    //   22	536	13	item_b	Lnet/minecraft/world/item/ItemStack;
    //   25	533	14	changeTechnique	Z
    //   28	530	15	switched	Z
    //   31	527	16	old_second	Z
    //   34	524	17	sync	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PlayerTickSecondTechniqueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */