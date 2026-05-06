package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonBroomProcedure {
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
    //   27: aload #7
    //   29: instanceof net/minecraft/world/entity/LivingEntity
    //   32: ifeq -> 50
    //   35: aload #7
    //   37: checkcast net/minecraft/world/entity/LivingEntity
    //   40: astore #22
    //   42: aload #22
    //   44: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   47: goto -> 53
    //   50: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   53: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   56: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BROOM : Lnet/minecraftforge/registries/RegistryObject;
    //   59: invokevirtual get : ()Ljava/lang/Object;
    //   62: if_acmpne -> 92
    //   65: aload #7
    //   67: instanceof net/minecraft/world/entity/LivingEntity
    //   70: ifeq -> 89
    //   73: aload #7
    //   75: checkcast net/minecraft/world/entity/LivingEntity
    //   78: astore #24
    //   80: aload #24
    //   82: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   85: iconst_1
    //   86: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   89: goto -> 154
    //   92: aload #7
    //   94: instanceof net/minecraft/world/entity/LivingEntity
    //   97: ifeq -> 115
    //   100: aload #7
    //   102: checkcast net/minecraft/world/entity/LivingEntity
    //   105: astore #23
    //   107: aload #23
    //   109: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   112: goto -> 118
    //   115: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   118: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   121: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BROOM : Lnet/minecraftforge/registries/RegistryObject;
    //   124: invokevirtual get : ()Ljava/lang/Object;
    //   127: if_acmpne -> 154
    //   130: aload #7
    //   132: instanceof net/minecraft/world/entity/LivingEntity
    //   135: ifeq -> 154
    //   138: aload #7
    //   140: checkcast net/minecraft/world/entity/LivingEntity
    //   143: astore #24
    //   145: aload #24
    //   147: getstatic net/minecraft/world/InteractionHand.OFF_HAND : Lnet/minecraft/world/InteractionHand;
    //   150: iconst_1
    //   151: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   154: aload #7
    //   156: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   159: ldc 'friend_num'
    //   161: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   164: dconst_0
    //   165: dcmpl
    //   166: ifne -> 182
    //   169: aload #7
    //   171: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   174: ldc 'friend_num'
    //   176: invokestatic random : ()D
    //   179: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   182: dload_1
    //   183: dstore #10
    //   185: dload_3
    //   186: ldc2_w 0.5
    //   189: dadd
    //   190: dstore #12
    //   192: dload #5
    //   194: dstore #14
    //   196: aload_0
    //   197: instanceof net/minecraft/server/level/ServerLevel
    //   200: ifeq -> 684
    //   203: aload_0
    //   204: checkcast net/minecraft/server/level/ServerLevel
    //   207: astore #22
    //   209: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_BROOM : Lnet/minecraftforge/registries/RegistryObject;
    //   212: invokevirtual get : ()Ljava/lang/Object;
    //   215: checkcast net/minecraft/world/entity/EntityType
    //   218: aload #22
    //   220: aconst_null
    //   221: aconst_null
    //   222: dload #10
    //   224: dload #12
    //   226: dload #14
    //   228: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   231: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   234: iconst_0
    //   235: iconst_0
    //   236: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   239: astore #23
    //   241: aload #23
    //   243: ifnull -> 684
    //   246: aload #23
    //   248: aload_0
    //   249: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   254: invokeinterface m_188501_ : ()F
    //   259: ldc 360.0
    //   261: fmul
    //   262: invokevirtual m_146922_ : (F)V
    //   265: aload #23
    //   267: instanceof net/minecraft/world/entity/LivingEntity
    //   270: ifeq -> 428
    //   273: aload #23
    //   275: checkcast net/minecraft/world/entity/LivingEntity
    //   278: astore #24
    //   280: aload #24
    //   282: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   285: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   288: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   291: ifeq -> 428
    //   294: aload #24
    //   296: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   299: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   302: aload #23
    //   304: instanceof net/minecraft/world/entity/LivingEntity
    //   307: ifeq -> 345
    //   310: aload #23
    //   312: checkcast net/minecraft/world/entity/LivingEntity
    //   315: astore #25
    //   317: aload #25
    //   319: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   322: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   325: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   328: ifeq -> 345
    //   331: aload #25
    //   333: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   336: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   339: invokevirtual m_22115_ : ()D
    //   342: goto -> 346
    //   345: dconst_0
    //   346: iconst_1
    //   347: aload #7
    //   349: instanceof net/minecraft/world/entity/LivingEntity
    //   352: ifeq -> 419
    //   355: aload #7
    //   357: checkcast net/minecraft/world/entity/LivingEntity
    //   360: astore #26
    //   362: aload #26
    //   364: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   367: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   370: ifeq -> 419
    //   373: aload #7
    //   375: instanceof net/minecraft/world/entity/LivingEntity
    //   378: ifeq -> 413
    //   381: aload #7
    //   383: checkcast net/minecraft/world/entity/LivingEntity
    //   386: astore #27
    //   388: aload #27
    //   390: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   393: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   396: ifeq -> 413
    //   399: aload #27
    //   401: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   404: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   407: invokevirtual m_19564_ : ()I
    //   410: goto -> 414
    //   413: iconst_0
    //   414: iconst_1
    //   415: iadd
    //   416: goto -> 420
    //   419: iconst_0
    //   420: imul
    //   421: iconst_3
    //   422: imul
    //   423: i2d
    //   424: dadd
    //   425: invokevirtual m_22100_ : (D)V
    //   428: aload #23
    //   430: astore #24
    //   432: aload #24
    //   434: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   437: invokevirtual m_5776_ : ()Z
    //   440: ifne -> 534
    //   443: aload #24
    //   445: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   448: ifnull -> 534
    //   451: aload #24
    //   453: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   456: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   459: new net/minecraft/commands/CommandSourceStack
    //   462: dup
    //   463: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   466: aload #24
    //   468: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   471: aload #24
    //   473: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   476: aload #24
    //   478: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   481: instanceof net/minecraft/server/level/ServerLevel
    //   484: ifeq -> 498
    //   487: aload #24
    //   489: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   492: checkcast net/minecraft/server/level/ServerLevel
    //   495: goto -> 499
    //   498: aconst_null
    //   499: iconst_4
    //   500: aload #24
    //   502: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   505: invokeinterface getString : ()Ljava/lang/String;
    //   510: aload #24
    //   512: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   515: aload #24
    //   517: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   520: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   523: aload #24
    //   525: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   528: ldc 'data merge entity @s {Invulnerable:1b}'
    //   530: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   533: pop
    //   534: aload #23
    //   536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   539: ldc 'OWNER_UUID'
    //   541: aload #7
    //   543: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   546: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   549: aload #23
    //   551: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   554: ldc 'friend_num'
    //   556: aload #7
    //   558: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   561: ldc 'friend_num'
    //   563: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   566: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   569: aload #23
    //   571: astore #24
    //   573: aload #24
    //   575: aload #7
    //   577: invokevirtual m_146908_ : ()F
    //   580: invokevirtual m_146922_ : (F)V
    //   583: aload #24
    //   585: aload #7
    //   587: invokevirtual m_146909_ : ()F
    //   590: invokevirtual m_146926_ : (F)V
    //   593: aload #24
    //   595: aload #24
    //   597: invokevirtual m_146908_ : ()F
    //   600: invokevirtual m_5618_ : (F)V
    //   603: aload #24
    //   605: aload #24
    //   607: invokevirtual m_146908_ : ()F
    //   610: invokevirtual m_5616_ : (F)V
    //   613: aload #24
    //   615: aload #24
    //   617: invokevirtual m_146908_ : ()F
    //   620: putfield f_19859_ : F
    //   623: aload #24
    //   625: aload #24
    //   627: invokevirtual m_146909_ : ()F
    //   630: putfield f_19860_ : F
    //   633: aload #24
    //   635: instanceof net/minecraft/world/entity/LivingEntity
    //   638: ifeq -> 668
    //   641: aload #24
    //   643: checkcast net/minecraft/world/entity/LivingEntity
    //   646: astore #25
    //   648: aload #25
    //   650: aload #25
    //   652: invokevirtual m_146908_ : ()F
    //   655: putfield f_20884_ : F
    //   658: aload #25
    //   660: aload #25
    //   662: invokevirtual m_146908_ : ()F
    //   665: putfield f_20886_ : F
    //   668: aload #7
    //   670: aload #23
    //   672: invokevirtual m_20329_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   675: pop
    //   676: aload #22
    //   678: aload #23
    //   680: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   683: pop
    //   684: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 5
    //   #23	-> 6
    //   #24	-> 9
    //   #25	-> 12
    //   #26	-> 15
    //   #27	-> 18
    //   #28	-> 21
    //   #29	-> 24
    //   #30	-> 27
    //   #31	-> 65
    //   #32	-> 80
    //   #33	-> 92
    //   #34	-> 130
    //   #35	-> 145
    //   #37	-> 154
    //   #38	-> 169
    //   #40	-> 182
    //   #41	-> 185
    //   #42	-> 192
    //   #43	-> 196
    //   #44	-> 209
    //   #45	-> 241
    //   #46	-> 246
    //   #47	-> 265
    //   #48	-> 294
    //   #49	-> 302
    //   #50	-> 347
    //   #51	-> 373
    //   #52	-> 419
    //   #49	-> 425
    //   #54	-> 428
    //   #55	-> 432
    //   #56	-> 451
    //   #57	-> 502
    //   #56	-> 530
    //   #60	-> 534
    //   #61	-> 549
    //   #63	-> 569
    //   #64	-> 573
    //   #65	-> 583
    //   #66	-> 593
    //   #67	-> 603
    //   #68	-> 613
    //   #69	-> 623
    //   #70	-> 633
    //   #71	-> 648
    //   #72	-> 658
    //   #75	-> 668
    //   #76	-> 676
    //   #79	-> 684
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   42	8	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   80	9	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   107	8	23	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   145	9	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   317	28	25	_livingEntity9	Lnet/minecraft/world/entity/LivingEntity;
    //   388	25	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   362	57	26	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   280	148	24	_livingEntity13	Lnet/minecraft/world/entity/LivingEntity;
    //   432	102	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   648	20	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   573	95	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   241	443	23	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   209	475	22	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	685	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	685	1	x	D
    //   0	685	3	y	D
    //   0	685	5	z	D
    //   0	685	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	676	8	size	D
    //   12	673	10	x_pos	D
    //   15	670	12	y_pos	D
    //   18	667	14	z_pos	D
    //   21	664	16	NUM1	D
    //   24	661	18	picth	D
    //   27	658	20	yaw	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonBroomProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */