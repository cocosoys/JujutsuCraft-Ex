package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;

public class OgiZeninPassiveSkillProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: ldc ''
    //   7: astore_1
    //   8: dconst_0
    //   9: dstore_2
    //   10: dconst_0
    //   11: dstore #4
    //   13: dconst_0
    //   14: dstore #6
    //   16: dconst_0
    //   17: dstore #8
    //   19: aload_0
    //   20: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   23: ldc 'PASSIVE_POWERFIX'
    //   25: dconst_0
    //   26: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   29: aload_0
    //   30: instanceof net/minecraft/world/entity/player/Player
    //   33: ifeq -> 70
    //   36: aconst_null
    //   37: astore #10
    //   39: aload_0
    //   40: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   43: aconst_null
    //   44: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   47: aconst_null
    //   48: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   51: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   54: astore #10
    //   56: aload #10
    //   58: getfield PlayerCurseTechnique : D
    //   61: dstore #6
    //   63: aload #10
    //   65: getfield PlayerCurseTechnique2 : D
    //   68: dstore #8
    //   70: dload #6
    //   72: ldc2_w 9.0
    //   75: dcmpl
    //   76: ifeq -> 88
    //   79: dload #8
    //   81: ldc2_w 9.0
    //   84: dcmpl
    //   85: ifne -> 375
    //   88: aload_0
    //   89: instanceof net/minecraft/world/entity/player/Player
    //   92: ifeq -> 699
    //   95: aload_0
    //   96: instanceof net/minecraft/world/entity/LivingEntity
    //   99: ifeq -> 181
    //   102: aload_0
    //   103: checkcast net/minecraft/world/entity/LivingEntity
    //   106: astore #11
    //   108: aload #11
    //   110: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   113: invokevirtual get : ()Ljava/lang/Object;
    //   116: checkcast net/minecraft/world/effect/MobEffect
    //   119: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   122: ifeq -> 181
    //   125: aload_0
    //   126: instanceof net/minecraft/world/entity/LivingEntity
    //   129: ifeq -> 175
    //   132: aload_0
    //   133: checkcast net/minecraft/world/entity/LivingEntity
    //   136: astore #10
    //   138: aload #10
    //   140: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   143: invokevirtual get : ()Ljava/lang/Object;
    //   146: checkcast net/minecraft/world/effect/MobEffect
    //   149: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   152: ifeq -> 175
    //   155: aload #10
    //   157: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   160: invokevirtual get : ()Ljava/lang/Object;
    //   163: checkcast net/minecraft/world/effect/MobEffect
    //   166: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   169: invokevirtual m_19564_ : ()I
    //   172: goto -> 176
    //   175: iconst_0
    //   176: iconst_1
    //   177: iadd
    //   178: goto -> 182
    //   181: iconst_0
    //   182: i2d
    //   183: dstore_2
    //   184: dload_2
    //   185: dconst_0
    //   186: dcmpg
    //   187: ifgt -> 227
    //   190: ldc 'effect.star_rage'
    //   192: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   195: invokevirtual getString : ()Ljava/lang/String;
    //   198: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   203: astore #10
    //   205: aload_0
    //   206: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   209: aconst_null
    //   210: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   213: aload #10
    //   215: aload_0
    //   216: <illegal opcode> accept : (Ljava/lang/String;Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   221: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   224: goto -> 276
    //   227: dload_2
    //   228: ldc2_w 10.0
    //   231: dcmpl
    //   232: iflt -> 240
    //   235: ldc '§l§6'
    //   237: goto -> 242
    //   240: ldc '§e'
    //   242: ldc 'effect.star_rage'
    //   244: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   247: invokevirtual getString : ()Ljava/lang/String;
    //   250: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   255: astore #10
    //   257: aload_0
    //   258: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   261: aconst_null
    //   262: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   265: aload #10
    //   267: aload_0
    //   268: <illegal opcode> accept : (Ljava/lang/String;Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   273: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   276: dload_2
    //   277: ldc2_w 10.0
    //   280: dcmpl
    //   281: iflt -> 289
    //   284: ldc '§l§6'
    //   286: goto -> 291
    //   289: ldc '§e'
    //   291: astore_1
    //   292: dconst_0
    //   293: dstore #4
    //   295: iconst_0
    //   296: istore #10
    //   298: iload #10
    //   300: ldc2_w 10.0
    //   303: dload_2
    //   304: ldc2_w 25.0
    //   307: invokestatic min : (DD)D
    //   310: invokestatic max : (DD)D
    //   313: d2i
    //   314: if_icmpge -> 350
    //   317: dload #4
    //   319: dload_2
    //   320: dcmpl
    //   321: ifne -> 331
    //   324: aload_1
    //   325: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   330: astore_1
    //   331: dload #4
    //   333: dconst_1
    //   334: dadd
    //   335: dstore #4
    //   337: aload_1
    //   338: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   343: astore_1
    //   344: iinc #10, 1
    //   347: goto -> 298
    //   350: aload_1
    //   351: astore #10
    //   353: aload_0
    //   354: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   357: aconst_null
    //   358: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   361: aload #10
    //   363: aload_0
    //   364: <illegal opcode> accept : (Ljava/lang/String;Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   369: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   372: goto -> 699
    //   375: dload #6
    //   377: ldc2_w 26.0
    //   380: dcmpl
    //   381: ifeq -> 400
    //   384: dload #8
    //   386: ldc2_w 26.0
    //   389: dcmpl
    //   390: ifeq -> 400
    //   393: aload_0
    //   394: instanceof net/mcreator/jujutsucraft/entity/ZeninOgiEntity
    //   397: ifeq -> 699
    //   400: aload_0
    //   401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   404: ldc 'PASSIVE_POWERFIX'
    //   406: aload_0
    //   407: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   410: ifeq -> 478
    //   413: fconst_1
    //   414: aload_0
    //   415: instanceof net/minecraft/world/entity/LivingEntity
    //   418: ifeq -> 435
    //   421: aload_0
    //   422: checkcast net/minecraft/world/entity/LivingEntity
    //   425: astore #11
    //   427: aload #11
    //   429: invokevirtual m_21223_ : ()F
    //   432: goto -> 437
    //   435: ldc -1.0
    //   437: fconst_1
    //   438: invokestatic max : (FF)F
    //   441: aload_0
    //   442: instanceof net/minecraft/world/entity/LivingEntity
    //   445: ifeq -> 462
    //   448: aload_0
    //   449: checkcast net/minecraft/world/entity/LivingEntity
    //   452: astore #10
    //   454: aload #10
    //   456: invokevirtual m_21233_ : ()F
    //   459: goto -> 464
    //   462: ldc -1.0
    //   464: fconst_1
    //   465: invokestatic max : (FF)F
    //   468: fdiv
    //   469: fsub
    //   470: f2d
    //   471: ldc2_w 0.25
    //   474: dmul
    //   475: goto -> 479
    //   478: dconst_0
    //   479: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   482: aload_0
    //   483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   486: ldc 'PASSIVE_POWERFIX'
    //   488: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   491: ldc2_w 40.0
    //   494: dmul
    //   495: ldc2_w 10.0
    //   498: invokestatic min : (DD)D
    //   501: dconst_0
    //   502: invokestatic max : (DD)D
    //   505: invokestatic round : (D)J
    //   508: l2d
    //   509: dstore_2
    //   510: dload_2
    //   511: ldc2_w 10.0
    //   514: dcmpl
    //   515: iflt -> 540
    //   518: aload_0
    //   519: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   522: ldc 'PASSIVE_POWERFIX'
    //   524: aload_0
    //   525: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   528: ldc 'PASSIVE_POWERFIX'
    //   530: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   533: ldc2_w 2.0
    //   536: dmul
    //   537: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   540: aload_0
    //   541: instanceof net/minecraft/world/entity/player/Player
    //   544: ifeq -> 699
    //   547: dload_2
    //   548: dconst_0
    //   549: dcmpg
    //   550: ifgt -> 579
    //   553: ldc '§7POWER'
    //   555: astore #10
    //   557: aload_0
    //   558: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   561: aconst_null
    //   562: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   565: aload #10
    //   567: aload_0
    //   568: <illegal opcode> accept : (Ljava/lang/String;Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   573: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   576: goto -> 615
    //   579: dload_2
    //   580: ldc2_w 10.0
    //   583: dcmpl
    //   584: iflt -> 592
    //   587: ldc '§l§4POWER'
    //   589: goto -> 594
    //   592: ldc '§cPOWER'
    //   594: astore #10
    //   596: aload_0
    //   597: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   600: aconst_null
    //   601: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   604: aload #10
    //   606: aload_0
    //   607: <illegal opcode> accept : (Ljava/lang/String;Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   612: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   615: dload_2
    //   616: ldc2_w 10.0
    //   619: dcmpl
    //   620: iflt -> 628
    //   623: ldc '§l§4'
    //   625: goto -> 630
    //   628: ldc '§l§c'
    //   630: astore_1
    //   631: dconst_0
    //   632: dstore #4
    //   634: iconst_0
    //   635: istore #10
    //   637: iload #10
    //   639: bipush #10
    //   641: if_icmpge -> 677
    //   644: dload #4
    //   646: dload_2
    //   647: dcmpl
    //   648: ifne -> 658
    //   651: aload_1
    //   652: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   657: astore_1
    //   658: dload #4
    //   660: dconst_1
    //   661: dadd
    //   662: dstore #4
    //   664: aload_1
    //   665: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   670: astore_1
    //   671: iinc #10, 1
    //   674: goto -> 637
    //   677: aload_1
    //   678: astore #10
    //   680: aload_0
    //   681: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   684: aconst_null
    //   685: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   688: aload #10
    //   690: aload_0
    //   691: <illegal opcode> accept : (Ljava/lang/String;Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   696: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   699: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 4
    //   #16	-> 5
    //   #17	-> 8
    //   #18	-> 10
    //   #19	-> 13
    //   #20	-> 16
    //   #21	-> 19
    //   #22	-> 29
    //   #23	-> 36
    //   #24	-> 39
    //   #25	-> 56
    //   #26	-> 63
    //   #28	-> 70
    //   #29	-> 88
    //   #30	-> 95
    //   #31	-> 125
    //   #32	-> 181
    //   #33	-> 184
    //   #35	-> 190
    //   #36	-> 205
    //   #40	-> 224
    //   #43	-> 227
    //   #44	-> 257
    //   #50	-> 276
    //   #51	-> 292
    //   #52	-> 295
    //   #53	-> 317
    //   #54	-> 324
    //   #56	-> 331
    //   #57	-> 337
    //   #52	-> 344
    //   #60	-> 350
    //   #61	-> 353
    //   #65	-> 372
    //   #67	-> 375
    //   #69	-> 400
    //   #70	-> 406
    //   #71	-> 413
    //   #72	-> 478
    //   #69	-> 479
    //   #73	-> 482
    //   #74	-> 510
    //   #75	-> 518
    //   #77	-> 540
    //   #78	-> 547
    //   #80	-> 553
    //   #81	-> 557
    //   #85	-> 576
    //   #88	-> 579
    //   #89	-> 596
    //   #95	-> 615
    //   #96	-> 631
    //   #97	-> 634
    //   #98	-> 644
    //   #99	-> 651
    //   #101	-> 658
    //   #102	-> 664
    //   #97	-> 671
    //   #105	-> 677
    //   #106	-> 680
    //   #114	-> 699
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   39	31	10	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   138	37	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   108	73	11	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   205	19	10	_setval	Ljava/lang/String;
    //   257	19	10	_setval	Ljava/lang/String;
    //   298	52	10	index0	I
    //   353	19	10	_setval	Ljava/lang/String;
    //   427	8	11	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   454	8	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   557	19	10	_setval	Ljava/lang/String;
    //   596	19	10	_setval	Ljava/lang/String;
    //   637	40	10	index1	I
    //   680	19	10	_setval	Ljava/lang/String;
    //   0	700	0	entity	Lnet/minecraft/world/entity/Entity;
    //   8	692	1	STR1	Ljava/lang/String;
    //   10	690	2	PASSIVE_POWERFIX	D
    //   13	687	4	NUM1	D
    //   16	684	6	T1	D
    //   19	681	8	T2	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OgiZeninPassiveSkillProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */