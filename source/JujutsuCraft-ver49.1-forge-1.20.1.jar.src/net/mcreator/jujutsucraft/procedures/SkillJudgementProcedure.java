package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillJudgementProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: aconst_null
    //   10: astore #9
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
    //   42: iconst_0
    //   43: istore #30
    //   45: iconst_0
    //   46: istore #31
    //   48: iconst_0
    //   49: istore #32
    //   51: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   54: astore #33
    //   56: aload #7
    //   58: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   61: ldc 'cnt3'
    //   63: aload #7
    //   65: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   68: ldc 'cnt3'
    //   70: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   73: dconst_1
    //   74: dadd
    //   75: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   78: aload #7
    //   80: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   83: ldc 'cnt3'
    //   85: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   88: ldc2_w 4.0
    //   91: dcmpl
    //   92: ifeq -> 129
    //   95: aload #7
    //   97: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   100: ldc 'cnt3'
    //   102: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   105: ldc2_w 9.0
    //   108: dcmpl
    //   109: ifeq -> 129
    //   112: aload #7
    //   114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   117: ldc 'cnt3'
    //   119: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   122: ldc2_w 14.0
    //   125: dcmpl
    //   126: ifne -> 243
    //   129: aload #7
    //   131: instanceof net/minecraft/world/entity/LivingEntity
    //   134: ifeq -> 184
    //   137: aload #7
    //   139: checkcast net/minecraft/world/entity/LivingEntity
    //   142: astore #34
    //   144: aload #34
    //   146: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   149: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   152: invokevirtual get : ()Ljava/lang/Object;
    //   155: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   158: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   161: ifeq -> 184
    //   164: aload #34
    //   166: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   169: invokevirtual get : ()Ljava/lang/Object;
    //   172: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   175: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   178: ldc2_w -49.0
    //   181: invokevirtual m_22100_ : (D)V
    //   184: aload #7
    //   186: instanceof net/minecraft/world/entity/LivingEntity
    //   189: ifeq -> 237
    //   192: aload #7
    //   194: checkcast net/minecraft/world/entity/LivingEntity
    //   197: astore #34
    //   199: aload #34
    //   201: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   204: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   207: invokevirtual get : ()Ljava/lang/Object;
    //   210: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   213: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   216: ifeq -> 237
    //   219: aload #34
    //   221: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   224: invokevirtual get : ()Ljava/lang/Object;
    //   227: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   230: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   233: dconst_0
    //   234: invokevirtual m_22100_ : (D)V
    //   237: aload_0
    //   238: aload #7
    //   240: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   243: aload #7
    //   245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   248: ldc 'cnt3'
    //   250: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   253: ldc2_w 5.0
    //   256: dcmpl
    //   257: ifeq -> 277
    //   260: aload #7
    //   262: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   265: ldc 'cnt3'
    //   267: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   270: ldc2_w 10.0
    //   273: dcmpl
    //   274: ifne -> 647
    //   277: aload_0
    //   278: dload_1
    //   279: dload_3
    //   280: dload #5
    //   282: aload #7
    //   284: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   287: iconst_0
    //   288: istore #34
    //   290: iload #34
    //   292: iconst_5
    //   293: if_icmpge -> 360
    //   296: aload #7
    //   298: instanceof net/minecraft/world/entity/LivingEntity
    //   301: ifeq -> 319
    //   304: aload #7
    //   306: checkcast net/minecraft/world/entity/LivingEntity
    //   309: astore #35
    //   311: aload #35
    //   313: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   316: goto -> 322
    //   319: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   322: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   325: astore #33
    //   327: aload #33
    //   329: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   332: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL : Lnet/minecraftforge/registries/RegistryObject;
    //   335: invokevirtual get : ()Ljava/lang/Object;
    //   338: if_acmpne -> 344
    //   341: goto -> 360
    //   344: aload_0
    //   345: dload_1
    //   346: dload_3
    //   347: dload #5
    //   349: aload #7
    //   351: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   354: iinc #34, 1
    //   357: goto -> 290
    //   360: aload #7
    //   362: instanceof net/minecraft/world/entity/LivingEntity
    //   365: ifeq -> 383
    //   368: aload #7
    //   370: checkcast net/minecraft/world/entity/LivingEntity
    //   373: astore #34
    //   375: aload #34
    //   377: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   380: goto -> 386
    //   383: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   386: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   389: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL : Lnet/minecraftforge/registries/RegistryObject;
    //   392: invokevirtual get : ()Ljava/lang/Object;
    //   395: if_acmpne -> 647
    //   398: aload #7
    //   400: instanceof net/minecraft/world/entity/player/Player
    //   403: ifeq -> 430
    //   406: aload #7
    //   408: instanceof net/minecraft/world/entity/LivingEntity
    //   411: ifeq -> 430
    //   414: aload #7
    //   416: checkcast net/minecraft/world/entity/LivingEntity
    //   419: astore #35
    //   421: aload #35
    //   423: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   426: iconst_1
    //   427: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   430: aload_0
    //   431: instanceof net/minecraft/world/level/Level
    //   434: ifeq -> 531
    //   437: aload_0
    //   438: checkcast net/minecraft/world/level/Level
    //   441: astore #35
    //   443: aload #35
    //   445: invokevirtual m_5776_ : ()Z
    //   448: ifne -> 494
    //   451: aload #35
    //   453: aconst_null
    //   454: dload_1
    //   455: dload_3
    //   456: dload #5
    //   458: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   461: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   464: new net/minecraft/resources/ResourceLocation
    //   467: dup
    //   468: ldc 'jujutsucraft:gavel'
    //   470: invokespecial <init> : (Ljava/lang/String;)V
    //   473: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   478: checkcast net/minecraft/sounds/SoundEvent
    //   481: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   484: ldc 1.5
    //   486: ldc 1.25
    //   488: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   491: goto -> 531
    //   494: aload #35
    //   496: dload_1
    //   497: dload_3
    //   498: dload #5
    //   500: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   503: new net/minecraft/resources/ResourceLocation
    //   506: dup
    //   507: ldc 'jujutsucraft:gavel'
    //   509: invokespecial <init> : (Ljava/lang/String;)V
    //   512: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   517: checkcast net/minecraft/sounds/SoundEvent
    //   520: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   523: ldc 1.5
    //   525: ldc 1.25
    //   527: iconst_0
    //   528: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   531: aload #7
    //   533: instanceof net/minecraft/world/entity/LivingEntity
    //   536: ifeq -> 586
    //   539: aload #7
    //   541: checkcast net/minecraft/world/entity/LivingEntity
    //   544: astore #35
    //   546: aload #35
    //   548: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   551: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   554: invokevirtual get : ()Ljava/lang/Object;
    //   557: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   560: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   563: ifeq -> 586
    //   566: aload #35
    //   568: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   571: invokevirtual get : ()Ljava/lang/Object;
    //   574: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   577: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   580: ldc2_w 4.0
    //   583: invokevirtual m_22100_ : (D)V
    //   586: aload #7
    //   588: instanceof net/minecraft/world/entity/LivingEntity
    //   591: ifeq -> 641
    //   594: aload #7
    //   596: checkcast net/minecraft/world/entity/LivingEntity
    //   599: astore #35
    //   601: aload #35
    //   603: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   606: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   609: invokevirtual get : ()Ljava/lang/Object;
    //   612: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   615: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   618: ifeq -> 641
    //   621: aload #35
    //   623: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   626: invokevirtual get : ()Ljava/lang/Object;
    //   629: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   632: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   635: ldc2_w 4.0
    //   638: invokevirtual m_22100_ : (D)V
    //   641: aload_0
    //   642: aload #7
    //   644: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   647: aload #7
    //   649: instanceof net/minecraft/world/entity/LivingEntity
    //   652: ifeq -> 699
    //   655: aload #7
    //   657: checkcast net/minecraft/world/entity/LivingEntity
    //   660: astore #34
    //   662: aload #34
    //   664: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   667: invokevirtual get : ()Ljava/lang/Object;
    //   670: checkcast net/minecraft/world/effect/MobEffect
    //   673: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   676: ifeq -> 699
    //   679: aload #34
    //   681: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   684: invokevirtual get : ()Ljava/lang/Object;
    //   687: checkcast net/minecraft/world/effect/MobEffect
    //   690: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   693: invokevirtual m_19557_ : ()I
    //   696: goto -> 700
    //   699: iconst_0
    //   700: sipush #200
    //   703: if_icmpge -> 814
    //   706: aload #7
    //   708: instanceof net/minecraft/world/entity/LivingEntity
    //   711: ifeq -> 814
    //   714: aload #7
    //   716: checkcast net/minecraft/world/entity/LivingEntity
    //   719: astore #35
    //   721: aload #35
    //   723: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   726: invokevirtual m_5776_ : ()Z
    //   729: ifne -> 814
    //   732: aload #35
    //   734: new net/minecraft/world/effect/MobEffectInstance
    //   737: dup
    //   738: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   741: invokevirtual get : ()Ljava/lang/Object;
    //   744: checkcast net/minecraft/world/effect/MobEffect
    //   747: aload #7
    //   749: instanceof net/minecraft/world/entity/LivingEntity
    //   752: ifeq -> 799
    //   755: aload #7
    //   757: checkcast net/minecraft/world/entity/LivingEntity
    //   760: astore #36
    //   762: aload #36
    //   764: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   767: invokevirtual get : ()Ljava/lang/Object;
    //   770: checkcast net/minecraft/world/effect/MobEffect
    //   773: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   776: ifeq -> 799
    //   779: aload #36
    //   781: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   784: invokevirtual get : ()Ljava/lang/Object;
    //   787: checkcast net/minecraft/world/effect/MobEffect
    //   790: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   793: invokevirtual m_19557_ : ()I
    //   796: goto -> 800
    //   799: iconst_0
    //   800: sipush #200
    //   803: iadd
    //   804: iconst_0
    //   805: iconst_0
    //   806: iconst_0
    //   807: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   810: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   813: pop
    //   814: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 5
    //   #25	-> 6
    //   #26	-> 9
    //   #27	-> 12
    //   #28	-> 15
    //   #29	-> 18
    //   #30	-> 21
    //   #31	-> 24
    //   #32	-> 27
    //   #33	-> 30
    //   #34	-> 33
    //   #35	-> 36
    //   #36	-> 39
    //   #37	-> 42
    //   #38	-> 45
    //   #39	-> 48
    //   #40	-> 51
    //   #41	-> 56
    //   #42	-> 78
    //   #43	-> 129
    //   #44	-> 164
    //   #45	-> 184
    //   #46	-> 219
    //   #47	-> 237
    //   #49	-> 243
    //   #50	-> 277
    //   #51	-> 287
    //   #52	-> 296
    //   #53	-> 327
    //   #54	-> 341
    //   #56	-> 344
    //   #51	-> 354
    //   #58	-> 360
    //   #59	-> 398
    //   #60	-> 406
    //   #61	-> 421
    //   #63	-> 430
    //   #64	-> 443
    //   #65	-> 451
    //   #67	-> 494
    //   #70	-> 531
    //   #71	-> 566
    //   #72	-> 586
    //   #73	-> 621
    //   #74	-> 641
    //   #77	-> 647
    //   #78	-> 706
    //   #79	-> 732
    //   #80	-> 747
    //   #79	-> 810
    //   #83	-> 814
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   144	40	34	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
    //   199	38	34	_livingEntity6	Lnet/minecraft/world/entity/LivingEntity;
    //   311	8	35	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   290	70	34	index0	I
    //   375	8	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   421	9	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   443	88	35	_level	Lnet/minecraft/world/level/Level;
    //   546	40	35	_livingEntity16	Lnet/minecraft/world/entity/LivingEntity;
    //   601	40	35	_livingEntity17	Lnet/minecraft/world/entity/LivingEntity;
    //   662	37	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   762	37	36	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   721	93	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	815	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	815	1	x	D
    //   0	815	3	y	D
    //   0	815	5	z	D
    //   0	815	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	806	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	803	9	entity_b	Lnet/minecraft/world/entity/Entity;
    //   15	800	10	x_pos	D
    //   18	797	12	y_pos	D
    //   21	794	14	z_pos	D
    //   24	791	16	yaw	D
    //   27	788	18	num1	D
    //   30	785	20	range	D
    //   33	782	22	pitch	D
    //   36	779	24	tick	D
    //   39	776	26	num2	D
    //   42	773	28	num3	D
    //   45	770	30	logic_a	Z
    //   48	767	31	logic_b	Z
    //   51	764	32	failed	Z
    //   56	759	33	item_mainHand	Lnet/minecraft/world/item/ItemStack;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillJudgementProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */