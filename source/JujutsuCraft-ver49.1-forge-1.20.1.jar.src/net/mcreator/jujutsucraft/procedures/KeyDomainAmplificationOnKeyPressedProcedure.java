package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class KeyDomainAmplificationOnKeyPressedProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_1
    //   7: dconst_0
    //   8: dstore_2
    //   9: aload_0
    //   10: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   13: ifeq -> 636
    //   16: aload_0
    //   17: instanceof net/minecraft/world/entity/LivingEntity
    //   20: ifeq -> 158
    //   23: aload_0
    //   24: checkcast net/minecraft/world/entity/LivingEntity
    //   27: astore #4
    //   29: aload #4
    //   31: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   34: invokevirtual get : ()Ljava/lang/Object;
    //   37: checkcast net/minecraft/world/effect/MobEffect
    //   40: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   43: ifeq -> 158
    //   46: aload_0
    //   47: instanceof net/minecraft/world/entity/LivingEntity
    //   50: ifeq -> 74
    //   53: aload_0
    //   54: checkcast net/minecraft/world/entity/LivingEntity
    //   57: astore #5
    //   59: aload #5
    //   61: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   64: invokevirtual get : ()Ljava/lang/Object;
    //   67: checkcast net/minecraft/world/effect/MobEffect
    //   70: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   73: pop
    //   74: aload_0
    //   75: instanceof net/minecraft/world/entity/player/Player
    //   78: ifeq -> 155
    //   81: aload_0
    //   82: checkcast net/minecraft/world/entity/player/Player
    //   85: astore #5
    //   87: aload #5
    //   89: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   92: invokevirtual m_5776_ : ()Z
    //   95: ifne -> 155
    //   98: aload #5
    //   100: ldc 'effect.domain_amplification'
    //   102: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   105: invokevirtual getString : ()Ljava/lang/String;
    //   108: aload_0
    //   109: instanceof net/minecraft/world/entity/LivingEntity
    //   112: ifeq -> 142
    //   115: aload_0
    //   116: checkcast net/minecraft/world/entity/LivingEntity
    //   119: astore #6
    //   121: aload #6
    //   123: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   126: invokevirtual get : ()Ljava/lang/Object;
    //   129: checkcast net/minecraft/world/effect/MobEffect
    //   132: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   135: ifeq -> 142
    //   138: iconst_1
    //   139: goto -> 143
    //   142: iconst_0
    //   143: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Z)Ljava/lang/String;
    //   148: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   151: iconst_0
    //   152: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   155: goto -> 531
    //   158: aload_0
    //   159: instanceof net/minecraft/world/entity/player/Player
    //   162: ifeq -> 253
    //   165: aload_0
    //   166: instanceof net/minecraft/server/level/ServerPlayer
    //   169: ifeq -> 223
    //   172: aload_0
    //   173: checkcast net/minecraft/server/level/ServerPlayer
    //   176: astore #5
    //   178: aload #5
    //   180: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   183: instanceof net/minecraft/server/level/ServerLevel
    //   186: ifeq -> 223
    //   189: aload #5
    //   191: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   194: aload #5
    //   196: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   199: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   202: new net/minecraft/resources/ResourceLocation
    //   205: dup
    //   206: ldc 'jujutsucraft:mastery_domain_amplification'
    //   208: invokespecial <init> : (Ljava/lang/String;)V
    //   211: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   214: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   217: invokevirtual m_8193_ : ()Z
    //   220: ifne -> 253
    //   223: aload_0
    //   224: instanceof net/minecraft/world/entity/LivingEntity
    //   227: ifeq -> 490
    //   230: aload_0
    //   231: checkcast net/minecraft/world/entity/LivingEntity
    //   234: astore #6
    //   236: aload #6
    //   238: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   241: invokevirtual get : ()Ljava/lang/Object;
    //   244: checkcast net/minecraft/world/effect/MobEffect
    //   247: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   250: ifeq -> 490
    //   253: aload_0
    //   254: instanceof net/minecraft/world/entity/LivingEntity
    //   257: ifeq -> 292
    //   260: aload_0
    //   261: checkcast net/minecraft/world/entity/LivingEntity
    //   264: astore #7
    //   266: aload #7
    //   268: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   271: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   274: ifeq -> 292
    //   277: aload #7
    //   279: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   282: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   285: invokevirtual m_19564_ : ()I
    //   288: i2d
    //   289: goto -> 293
    //   292: dconst_0
    //   293: dstore_2
    //   294: aload_0
    //   295: astore #7
    //   297: aload #7
    //   299: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   302: invokevirtual m_5776_ : ()Z
    //   305: ifne -> 406
    //   308: aload #7
    //   310: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   313: ifnull -> 406
    //   316: aload #7
    //   318: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   321: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   324: new net/minecraft/commands/CommandSourceStack
    //   327: dup
    //   328: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   331: aload #7
    //   333: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   336: aload #7
    //   338: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   341: aload #7
    //   343: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   346: instanceof net/minecraft/server/level/ServerLevel
    //   349: ifeq -> 363
    //   352: aload #7
    //   354: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   357: checkcast net/minecraft/server/level/ServerLevel
    //   360: goto -> 364
    //   363: aconst_null
    //   364: iconst_4
    //   365: aload #7
    //   367: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   370: invokeinterface getString : ()Ljava/lang/String;
    //   375: aload #7
    //   377: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   380: aload #7
    //   382: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   385: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   388: aload #7
    //   390: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   393: dload_2
    //   394: invokestatic round : (D)J
    //   397: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   402: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   405: pop
    //   406: aload_0
    //   407: instanceof net/minecraft/world/entity/player/Player
    //   410: ifeq -> 487
    //   413: aload_0
    //   414: checkcast net/minecraft/world/entity/player/Player
    //   417: astore #7
    //   419: aload #7
    //   421: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   424: invokevirtual m_5776_ : ()Z
    //   427: ifne -> 487
    //   430: aload #7
    //   432: ldc 'effect.domain_amplification'
    //   434: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   437: invokevirtual getString : ()Ljava/lang/String;
    //   440: aload_0
    //   441: instanceof net/minecraft/world/entity/LivingEntity
    //   444: ifeq -> 474
    //   447: aload_0
    //   448: checkcast net/minecraft/world/entity/LivingEntity
    //   451: astore #8
    //   453: aload #8
    //   455: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   458: invokevirtual get : ()Ljava/lang/Object;
    //   461: checkcast net/minecraft/world/effect/MobEffect
    //   464: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   467: ifeq -> 474
    //   470: iconst_1
    //   471: goto -> 475
    //   474: iconst_0
    //   475: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Z)Ljava/lang/String;
    //   480: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   483: iconst_0
    //   484: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   487: goto -> 531
    //   490: aload_0
    //   491: instanceof net/minecraft/world/entity/player/Player
    //   494: ifeq -> 531
    //   497: aload_0
    //   498: checkcast net/minecraft/world/entity/player/Player
    //   501: astore #7
    //   503: aload #7
    //   505: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   508: invokevirtual m_5776_ : ()Z
    //   511: ifne -> 531
    //   514: aload #7
    //   516: ldc 'jujutsu.message.not_mastered'
    //   518: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   521: invokevirtual getString : ()Ljava/lang/String;
    //   524: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   527: iconst_0
    //   528: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   531: aload_0
    //   532: astore #4
    //   534: aload #4
    //   536: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   539: invokevirtual m_5776_ : ()Z
    //   542: ifne -> 636
    //   545: aload #4
    //   547: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   550: ifnull -> 636
    //   553: aload #4
    //   555: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   558: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   561: new net/minecraft/commands/CommandSourceStack
    //   564: dup
    //   565: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   568: aload #4
    //   570: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   573: aload #4
    //   575: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   578: aload #4
    //   580: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   583: instanceof net/minecraft/server/level/ServerLevel
    //   586: ifeq -> 600
    //   589: aload #4
    //   591: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   594: checkcast net/minecraft/server/level/ServerLevel
    //   597: goto -> 601
    //   600: aconst_null
    //   601: iconst_4
    //   602: aload #4
    //   604: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   607: invokeinterface getString : ()Ljava/lang/String;
    //   612: aload #4
    //   614: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   617: aload #4
    //   619: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   622: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   625: aload #4
    //   627: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   630: ldc 'playsound ui.button.click master @s'
    //   632: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   635: pop
    //   636: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 4
    //   #20	-> 5
    //   #21	-> 7
    //   #22	-> 9
    //   #23	-> 16
    //   #24	-> 46
    //   #25	-> 59
    //   #26	-> 74
    //   #27	-> 98
    //   #28	-> 102
    //   #27	-> 152
    //   #30	-> 158
    //   #31	-> 172
    //   #32	-> 191
    //   #33	-> 230
    //   #35	-> 253
    //   #37	-> 294
    //   #38	-> 297
    //   #39	-> 316
    //   #40	-> 367
    //   #39	-> 402
    //   #43	-> 406
    //   #44	-> 430
    //   #45	-> 434
    //   #44	-> 484
    //   #48	-> 490
    //   #49	-> 514
    //   #53	-> 531
    //   #54	-> 534
    //   #55	-> 553
    //   #56	-> 604
    //   #55	-> 632
    //   #60	-> 636
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   59	15	5	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   121	21	6	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   87	68	5	_player	Lnet/minecraft/world/entity/player/Player;
    //   29	129	4	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   178	45	5	_plr6	Lnet/minecraft/server/level/ServerPlayer;
    //   236	17	6	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   266	26	7	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   297	109	7	_ent	Lnet/minecraft/world/entity/Entity;
    //   453	21	8	_livEnt11	Lnet/minecraft/world/entity/LivingEntity;
    //   419	68	7	_player	Lnet/minecraft/world/entity/player/Player;
    //   503	28	7	_player	Lnet/minecraft/world/entity/player/Player;
    //   534	102	4	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	637	0	entity	Lnet/minecraft/world/entity/Entity;
    //   7	630	1	Player	Z
    //   9	628	2	level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KeyDomainAmplificationOnKeyPressedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */