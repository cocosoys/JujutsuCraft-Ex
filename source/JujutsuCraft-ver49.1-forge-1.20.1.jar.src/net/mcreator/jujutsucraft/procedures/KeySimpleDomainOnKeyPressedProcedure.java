/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.GameType;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class KeySimpleDomainOnKeyPressedProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload #7
/*    */     //   2: ifnonnull -> 6
/*    */     //   5: return
/*    */     //   6: iconst_0
/*    */     //   7: istore #8
/*    */     //   9: iconst_0
/*    */     //   10: istore #9
/*    */     //   12: iconst_0
/*    */     //   13: istore #10
/*    */     //   15: dconst_0
/*    */     //   16: dstore #11
/*    */     //   18: dconst_0
/*    */     //   19: dstore #13
/*    */     //   21: dconst_0
/*    */     //   22: dstore #15
/*    */     //   24: dconst_0
/*    */     //   25: dstore #17
/*    */     //   27: dconst_0
/*    */     //   28: dstore #19
/*    */     //   30: aload #7
/*    */     //   32: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   35: ifeq -> 102
/*    */     //   38: aload #7
/*    */     //   40: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   43: astore #22
/*    */     //   45: aload #22
/*    */     //   47: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   50: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   53: ifeq -> 102
/*    */     //   56: aload #7
/*    */     //   58: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   61: ifeq -> 96
/*    */     //   64: aload #7
/*    */     //   66: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   69: astore #21
/*    */     //   71: aload #21
/*    */     //   73: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   76: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   79: ifeq -> 96
/*    */     //   82: aload #21
/*    */     //   84: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   87: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   90: invokevirtual m_19564_ : ()I
/*    */     //   93: goto -> 97
/*    */     //   96: iconst_0
/*    */     //   97: iconst_2
/*    */     //   98: iadd
/*    */     //   99: goto -> 103
/*    */     //   102: iconst_1
/*    */     //   103: i2d
/*    */     //   104: dstore #15
/*    */     //   106: aload #7
/*    */     //   108: instanceof net/minecraft/world/entity/player/Player
/*    */     //   111: ifeq -> 239
/*    */     //   114: new net/mcreator/jujutsucraft/procedures/KeySimpleDomainOnKeyPressedProcedure$1
/*    */     //   117: dup
/*    */     //   118: invokespecial <init> : ()V
/*    */     //   121: aload #7
/*    */     //   123: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   126: istore #8
/*    */     //   128: ldc2_w 50.0
/*    */     //   131: dstore #13
/*    */     //   133: aload #7
/*    */     //   135: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   138: ifeq -> 236
/*    */     //   141: aload #7
/*    */     //   143: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   146: astore #21
/*    */     //   148: aload #21
/*    */     //   150: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIX_EYES : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   153: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   156: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   159: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   162: ifeq -> 236
/*    */     //   165: dload #13
/*    */     //   167: ldc2_w 0.5
/*    */     //   170: aload #7
/*    */     //   172: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   175: ifeq -> 222
/*    */     //   178: aload #7
/*    */     //   180: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   183: astore #22
/*    */     //   185: aload #22
/*    */     //   187: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIX_EYES : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   190: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   193: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   196: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   199: ifeq -> 222
/*    */     //   202: aload #22
/*    */     //   204: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIX_EYES : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   207: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   210: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   213: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   216: invokevirtual m_19564_ : ()I
/*    */     //   219: goto -> 223
/*    */     //   222: iconst_0
/*    */     //   223: iconst_1
/*    */     //   224: iadd
/*    */     //   225: i2d
/*    */     //   226: invokestatic pow : (DD)D
/*    */     //   229: dmul
/*    */     //   230: invokestatic round : (D)J
/*    */     //   233: l2d
/*    */     //   234: dstore #13
/*    */     //   236: goto -> 466
/*    */     //   239: aload #7
/*    */     //   241: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   244: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   247: new net/minecraft/resources/ResourceLocation
/*    */     //   250: dup
/*    */     //   251: ldc 'jujutsucraft:can_use_falling_blossom_emotion'
/*    */     //   253: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   256: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   259: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   262: ifeq -> 422
/*    */     //   265: aload #7
/*    */     //   267: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   270: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   273: new net/minecraft/resources/ResourceLocation
/*    */     //   276: dup
/*    */     //   277: ldc 'jujutsucraft:can_use_simple_domain'
/*    */     //   279: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   282: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   285: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   288: ifeq -> 419
/*    */     //   291: aload #7
/*    */     //   293: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   296: ifeq -> 415
/*    */     //   299: aload #7
/*    */     //   301: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   304: astore #23
/*    */     //   306: aload #23
/*    */     //   308: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   311: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   314: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   317: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   320: ifeq -> 415
/*    */     //   323: aload #7
/*    */     //   325: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   328: ifeq -> 411
/*    */     //   331: aload #7
/*    */     //   333: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   336: astore #22
/*    */     //   338: aload #22
/*    */     //   340: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   343: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   346: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   349: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   352: ifeq -> 411
/*    */     //   355: aload #7
/*    */     //   357: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   360: ifeq -> 407
/*    */     //   363: aload #7
/*    */     //   365: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   368: astore #21
/*    */     //   370: aload #21
/*    */     //   372: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   375: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   378: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   381: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   384: ifeq -> 407
/*    */     //   387: aload #21
/*    */     //   389: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   392: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   395: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   398: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   401: invokevirtual m_19564_ : ()I
/*    */     //   404: goto -> 408
/*    */     //   407: iconst_0
/*    */     //   408: ifgt -> 415
/*    */     //   411: iconst_1
/*    */     //   412: goto -> 420
/*    */     //   415: iconst_0
/*    */     //   416: goto -> 420
/*    */     //   419: iconst_1
/*    */     //   420: istore #10
/*    */     //   422: iload #10
/*    */     //   424: ifne -> 459
/*    */     //   427: aload #7
/*    */     //   429: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   432: ifeq -> 463
/*    */     //   435: aload #7
/*    */     //   437: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   440: astore #21
/*    */     //   442: aload #21
/*    */     //   444: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   447: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   450: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   453: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   456: ifeq -> 463
/*    */     //   459: iconst_1
/*    */     //   460: goto -> 464
/*    */     //   463: iconst_0
/*    */     //   464: istore #10
/*    */     //   466: aload #7
/*    */     //   468: instanceof net/minecraft/world/entity/player/Player
/*    */     //   471: ifeq -> 577
/*    */     //   474: aload #7
/*    */     //   476: invokevirtual m_6144_ : ()Z
/*    */     //   479: ifeq -> 900
/*    */     //   482: aload #7
/*    */     //   484: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   487: ifeq -> 900
/*    */     //   490: aload #7
/*    */     //   492: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   495: astore #21
/*    */     //   497: aload #21
/*    */     //   499: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   502: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   505: ifeq -> 900
/*    */     //   508: aload #21
/*    */     //   510: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   513: aload #21
/*    */     //   515: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   518: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   521: new net/minecraft/resources/ResourceLocation
/*    */     //   524: dup
/*    */     //   525: ldc 'jujutsucraft:mastery_falling_blossom_emotion'
/*    */     //   527: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   530: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   533: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   536: invokevirtual m_8193_ : ()Z
/*    */     //   539: ifeq -> 900
/*    */     //   542: aload #7
/*    */     //   544: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   547: aconst_null
/*    */     //   548: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   551: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   554: dup
/*    */     //   555: invokespecial <init> : ()V
/*    */     //   558: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   561: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   564: getfield PlayerCursePowerFormer : D
/*    */     //   567: ldc2_w 50.0
/*    */     //   570: dcmpl
/*    */     //   571: ifle -> 900
/*    */     //   574: goto -> 582
/*    */     //   577: iload #10
/*    */     //   579: ifeq -> 900
/*    */     //   582: aload #7
/*    */     //   584: instanceof net/minecraft/world/entity/player/Player
/*    */     //   587: ifeq -> 596
/*    */     //   590: iconst_1
/*    */     //   591: istore #9
/*    */     //   593: goto -> 642
/*    */     //   596: aload #7
/*    */     //   598: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   601: ifeq -> 628
/*    */     //   604: aload #7
/*    */     //   606: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   609: astore #22
/*    */     //   611: aload #22
/*    */     //   613: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   616: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   619: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   622: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   625: ifne -> 634
/*    */     //   628: iconst_1
/*    */     //   629: istore #9
/*    */     //   631: goto -> 642
/*    */     //   634: iconst_0
/*    */     //   635: istore #9
/*    */     //   637: aload #7
/*    */     //   639: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   642: iload #9
/*    */     //   644: ifeq -> 2286
/*    */     //   647: aload #7
/*    */     //   649: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   652: ifeq -> 702
/*    */     //   655: aload #7
/*    */     //   657: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   660: astore #22
/*    */     //   662: aload #22
/*    */     //   664: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   667: invokevirtual m_5776_ : ()Z
/*    */     //   670: ifne -> 702
/*    */     //   673: aload #22
/*    */     //   675: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   678: dup
/*    */     //   679: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   682: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   685: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   688: ldc 2147483647
/*    */     //   690: dload #15
/*    */     //   692: d2i
/*    */     //   693: iconst_1
/*    */     //   694: iconst_1
/*    */     //   695: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   698: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   701: pop
/*    */     //   702: aload #7
/*    */     //   704: instanceof net/minecraft/world/entity/player/Player
/*    */     //   707: ifeq -> 750
/*    */     //   710: aload #7
/*    */     //   712: checkcast net/minecraft/world/entity/player/Player
/*    */     //   715: astore #22
/*    */     //   717: aload #22
/*    */     //   719: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   722: invokevirtual m_5776_ : ()Z
/*    */     //   725: ifne -> 750
/*    */     //   728: aload #22
/*    */     //   730: ldc 'effect.jujutsucraft.falling_blossom_emotion'
/*    */     //   732: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   735: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   738: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   743: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   746: iconst_0
/*    */     //   747: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
/*    */     //   750: aload_0
/*    */     //   751: instanceof net/minecraft/world/level/Level
/*    */     //   754: ifeq -> 849
/*    */     //   757: aload_0
/*    */     //   758: checkcast net/minecraft/world/level/Level
/*    */     //   761: astore #22
/*    */     //   763: aload #22
/*    */     //   765: invokevirtual m_5776_ : ()Z
/*    */     //   768: ifne -> 813
/*    */     //   771: aload #22
/*    */     //   773: aconst_null
/*    */     //   774: dload_1
/*    */     //   775: dload_3
/*    */     //   776: dload #5
/*    */     //   778: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   781: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   784: new net/minecraft/resources/ResourceLocation
/*    */     //   787: dup
/*    */     //   788: ldc_w 'jujutsucraft:frame_set'
/*    */     //   791: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   794: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   799: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   802: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   805: fconst_1
/*    */     //   806: fconst_1
/*    */     //   807: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*    */     //   810: goto -> 849
/*    */     //   813: aload #22
/*    */     //   815: dload_1
/*    */     //   816: dload_3
/*    */     //   817: dload #5
/*    */     //   819: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   822: new net/minecraft/resources/ResourceLocation
/*    */     //   825: dup
/*    */     //   826: ldc_w 'jujutsucraft:frame_set'
/*    */     //   829: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   832: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   837: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   840: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   843: fconst_1
/*    */     //   844: fconst_1
/*    */     //   845: iconst_0
/*    */     //   846: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*    */     //   849: aload #7
/*    */     //   851: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   854: ifeq -> 897
/*    */     //   857: aload #7
/*    */     //   859: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   862: astore #22
/*    */     //   864: aload #22
/*    */     //   866: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   869: invokevirtual m_5776_ : ()Z
/*    */     //   872: ifne -> 897
/*    */     //   875: aload #22
/*    */     //   877: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   880: dup
/*    */     //   881: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   884: bipush #20
/*    */     //   886: bipush #30
/*    */     //   888: iconst_0
/*    */     //   889: iconst_0
/*    */     //   890: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   893: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   896: pop
/*    */     //   897: goto -> 2286
/*    */     //   900: aload #7
/*    */     //   902: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   905: ifeq -> 952
/*    */     //   908: aload #7
/*    */     //   910: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   913: astore #22
/*    */     //   915: aload #22
/*    */     //   917: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   920: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   923: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   926: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   929: ifeq -> 952
/*    */     //   932: aload #22
/*    */     //   934: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   937: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   940: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   943: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   946: invokevirtual m_19564_ : ()I
/*    */     //   949: goto -> 953
/*    */     //   952: iconst_0
/*    */     //   953: ifle -> 1182
/*    */     //   956: aload #7
/*    */     //   958: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   961: ifeq -> 986
/*    */     //   964: aload #7
/*    */     //   966: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   969: astore #25
/*    */     //   971: aload #25
/*    */     //   973: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   976: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   979: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   982: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   985: pop
/*    */     //   986: aload #7
/*    */     //   988: instanceof net/minecraft/world/entity/player/Player
/*    */     //   991: ifeq -> 1072
/*    */     //   994: aload #7
/*    */     //   996: checkcast net/minecraft/world/entity/player/Player
/*    */     //   999: astore #25
/*    */     //   1001: aload #25
/*    */     //   1003: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1006: invokevirtual m_5776_ : ()Z
/*    */     //   1009: ifne -> 1072
/*    */     //   1012: aload #25
/*    */     //   1014: ldc_w 'effect.simple_domain'
/*    */     //   1017: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   1020: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   1023: aload #7
/*    */     //   1025: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1028: ifeq -> 1059
/*    */     //   1031: aload #7
/*    */     //   1033: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1036: astore #26
/*    */     //   1038: aload #26
/*    */     //   1040: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1043: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1046: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1049: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1052: ifeq -> 1059
/*    */     //   1055: iconst_1
/*    */     //   1056: goto -> 1060
/*    */     //   1059: iconst_0
/*    */     //   1060: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Z)Ljava/lang/String;
/*    */     //   1065: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   1068: iconst_0
/*    */     //   1069: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
/*    */     //   1072: aload #7
/*    */     //   1074: astore #25
/*    */     //   1076: aload #25
/*    */     //   1078: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1081: invokevirtual m_5776_ : ()Z
/*    */     //   1084: ifne -> 1179
/*    */     //   1087: aload #25
/*    */     //   1089: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1092: ifnull -> 1179
/*    */     //   1095: aload #25
/*    */     //   1097: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1100: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1103: new net/minecraft/commands/CommandSourceStack
/*    */     //   1106: dup
/*    */     //   1107: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1110: aload #25
/*    */     //   1112: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1115: aload #25
/*    */     //   1117: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1120: aload #25
/*    */     //   1122: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1125: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1128: ifeq -> 1142
/*    */     //   1131: aload #25
/*    */     //   1133: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1136: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1139: goto -> 1143
/*    */     //   1142: aconst_null
/*    */     //   1143: iconst_4
/*    */     //   1144: aload #25
/*    */     //   1146: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1149: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1154: aload #25
/*    */     //   1156: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1159: aload #25
/*    */     //   1161: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1164: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1167: aload #25
/*    */     //   1169: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1172: ldc_w 'playsound ui.button.click master @s'
/*    */     //   1175: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1178: pop
/*    */     //   1179: goto -> 2286
/*    */     //   1182: aload #7
/*    */     //   1184: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1187: ifeq -> 1214
/*    */     //   1190: aload #7
/*    */     //   1192: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1195: astore #23
/*    */     //   1197: aload #23
/*    */     //   1199: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1202: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1205: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1208: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1211: ifne -> 2242
/*    */     //   1214: aload #7
/*    */     //   1216: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1219: ifeq -> 1246
/*    */     //   1222: aload #7
/*    */     //   1224: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1227: astore #24
/*    */     //   1229: aload #24
/*    */     //   1231: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1234: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1237: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1240: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1243: ifne -> 2242
/*    */     //   1246: invokestatic execute : ()Z
/*    */     //   1249: ifeq -> 2242
/*    */     //   1252: aload #7
/*    */     //   1254: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1257: ifeq -> 1652
/*    */     //   1260: aload #7
/*    */     //   1262: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   1265: ifeq -> 1498
/*    */     //   1268: aload #7
/*    */     //   1270: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   1273: astore #25
/*    */     //   1275: aload #25
/*    */     //   1277: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1280: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1283: ifeq -> 1498
/*    */     //   1286: aload #25
/*    */     //   1288: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   1291: aload #25
/*    */     //   1293: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   1296: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   1299: new net/minecraft/resources/ResourceLocation
/*    */     //   1302: dup
/*    */     //   1303: ldc_w 'jujutsucraft:mastery_simple_domain'
/*    */     //   1306: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1309: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   1312: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1315: invokevirtual m_8193_ : ()Z
/*    */     //   1318: ifeq -> 1498
/*    */     //   1321: aload #7
/*    */     //   1323: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   1326: aconst_null
/*    */     //   1327: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   1330: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1333: dup
/*    */     //   1334: invokespecial <init> : ()V
/*    */     //   1337: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   1340: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1343: getfield PlayerCursePowerFormer : D
/*    */     //   1346: ldc2_w 50.0
/*    */     //   1349: dcmpl
/*    */     //   1350: ifle -> 1451
/*    */     //   1353: aload #7
/*    */     //   1355: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   1358: aconst_null
/*    */     //   1359: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   1362: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1365: dup
/*    */     //   1366: invokespecial <init> : ()V
/*    */     //   1369: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   1372: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1375: getfield PlayerCursePower : D
/*    */     //   1378: dload #13
/*    */     //   1380: dcmpl
/*    */     //   1381: ifge -> 1389
/*    */     //   1384: iload #8
/*    */     //   1386: ifeq -> 1451
/*    */     //   1389: iload #8
/*    */     //   1391: ifne -> 1445
/*    */     //   1394: aload #7
/*    */     //   1396: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   1399: aconst_null
/*    */     //   1400: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   1403: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1406: dup
/*    */     //   1407: invokespecial <init> : ()V
/*    */     //   1410: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   1413: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1416: getfield PlayerCursePower : D
/*    */     //   1419: dload #13
/*    */     //   1421: dsub
/*    */     //   1422: dstore #26
/*    */     //   1424: aload #7
/*    */     //   1426: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   1429: aconst_null
/*    */     //   1430: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   1433: dload #26
/*    */     //   1435: aload #7
/*    */     //   1437: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*    */     //   1442: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*    */     //   1445: iconst_1
/*    */     //   1446: istore #9
/*    */     //   1448: goto -> 1542
/*    */     //   1451: aload #7
/*    */     //   1453: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1456: ifeq -> 1495
/*    */     //   1459: aload #7
/*    */     //   1461: checkcast net/minecraft/world/entity/player/Player
/*    */     //   1464: astore #26
/*    */     //   1466: aload #26
/*    */     //   1468: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1471: invokevirtual m_5776_ : ()Z
/*    */     //   1474: ifne -> 1495
/*    */     //   1477: aload #26
/*    */     //   1479: ldc_w 'jujutsu.message.dont_use'
/*    */     //   1482: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   1485: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   1488: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   1491: iconst_0
/*    */     //   1492: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
/*    */     //   1495: goto -> 1542
/*    */     //   1498: aload #7
/*    */     //   1500: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1503: ifeq -> 1542
/*    */     //   1506: aload #7
/*    */     //   1508: checkcast net/minecraft/world/entity/player/Player
/*    */     //   1511: astore #26
/*    */     //   1513: aload #26
/*    */     //   1515: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1518: invokevirtual m_5776_ : ()Z
/*    */     //   1521: ifne -> 1542
/*    */     //   1524: aload #26
/*    */     //   1526: ldc_w 'jujutsu.message.not_mastered'
/*    */     //   1529: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   1532: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   1535: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   1538: iconst_0
/*    */     //   1539: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
/*    */     //   1542: aload #7
/*    */     //   1544: astore #25
/*    */     //   1546: aload #25
/*    */     //   1548: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1551: invokevirtual m_5776_ : ()Z
/*    */     //   1554: ifne -> 1649
/*    */     //   1557: aload #25
/*    */     //   1559: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1562: ifnull -> 1649
/*    */     //   1565: aload #25
/*    */     //   1567: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1570: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1573: new net/minecraft/commands/CommandSourceStack
/*    */     //   1576: dup
/*    */     //   1577: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1580: aload #25
/*    */     //   1582: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1585: aload #25
/*    */     //   1587: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1590: aload #25
/*    */     //   1592: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1595: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1598: ifeq -> 1612
/*    */     //   1601: aload #25
/*    */     //   1603: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1606: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1609: goto -> 1613
/*    */     //   1612: aconst_null
/*    */     //   1613: iconst_4
/*    */     //   1614: aload #25
/*    */     //   1616: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1619: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1624: aload #25
/*    */     //   1626: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1629: aload #25
/*    */     //   1631: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1634: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1637: aload #25
/*    */     //   1639: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1642: ldc_w 'playsound ui.button.click master @s'
/*    */     //   1645: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1648: pop
/*    */     //   1649: goto -> 1677
/*    */     //   1652: aload #7
/*    */     //   1654: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   1657: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1660: new net/minecraft/resources/ResourceLocation
/*    */     //   1663: dup
/*    */     //   1664: ldc 'jujutsucraft:can_use_simple_domain'
/*    */     //   1666: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1669: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   1672: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   1675: istore #9
/*    */     //   1677: iload #9
/*    */     //   1679: ifeq -> 2286
/*    */     //   1682: aload #7
/*    */     //   1684: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1687: ifeq -> 1746
/*    */     //   1690: aload #7
/*    */     //   1692: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1695: astore #25
/*    */     //   1697: aload #25
/*    */     //   1699: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1702: invokevirtual m_5776_ : ()Z
/*    */     //   1705: ifne -> 1746
/*    */     //   1708: aload #25
/*    */     //   1710: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1713: dup
/*    */     //   1714: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1717: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1720: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1723: ldc2_w 100.0
/*    */     //   1726: dload #15
/*    */     //   1728: ldc2_w 20.0
/*    */     //   1731: dmul
/*    */     //   1732: dadd
/*    */     //   1733: d2i
/*    */     //   1734: dload #15
/*    */     //   1736: d2i
/*    */     //   1737: iconst_1
/*    */     //   1738: iconst_1
/*    */     //   1739: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1742: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1745: pop
/*    */     //   1746: aload #7
/*    */     //   1748: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1751: ifeq -> 1794
/*    */     //   1754: aload #7
/*    */     //   1756: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1759: astore #25
/*    */     //   1761: aload #25
/*    */     //   1763: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1766: invokevirtual m_5776_ : ()Z
/*    */     //   1769: ifne -> 1794
/*    */     //   1772: aload #25
/*    */     //   1774: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1777: dup
/*    */     //   1778: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1781: bipush #20
/*    */     //   1783: bipush #30
/*    */     //   1785: iconst_0
/*    */     //   1786: iconst_0
/*    */     //   1787: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1790: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1793: pop
/*    */     //   1794: aload #7
/*    */     //   1796: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1799: ifeq -> 1880
/*    */     //   1802: aload #7
/*    */     //   1804: checkcast net/minecraft/world/entity/player/Player
/*    */     //   1807: astore #25
/*    */     //   1809: aload #25
/*    */     //   1811: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1814: invokevirtual m_5776_ : ()Z
/*    */     //   1817: ifne -> 1880
/*    */     //   1820: aload #25
/*    */     //   1822: ldc_w 'effect.simple_domain'
/*    */     //   1825: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   1828: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   1831: aload #7
/*    */     //   1833: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1836: ifeq -> 1867
/*    */     //   1839: aload #7
/*    */     //   1841: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1844: astore #26
/*    */     //   1846: aload #26
/*    */     //   1848: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1851: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1854: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1857: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1860: ifeq -> 1867
/*    */     //   1863: iconst_1
/*    */     //   1864: goto -> 1868
/*    */     //   1867: iconst_0
/*    */     //   1868: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Z)Ljava/lang/String;
/*    */     //   1873: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   1876: iconst_0
/*    */     //   1877: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
/*    */     //   1880: aload #7
/*    */     //   1882: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1885: ifeq -> 1935
/*    */     //   1888: aload #7
/*    */     //   1890: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1893: astore #25
/*    */     //   1895: aload #25
/*    */     //   1897: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   1900: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1903: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1906: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   1909: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   1912: ifeq -> 1935
/*    */     //   1915: aload #25
/*    */     //   1917: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1920: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1923: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   1926: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   1929: ldc2_w -16.0
/*    */     //   1932: invokevirtual m_22100_ : (D)V
/*    */     //   1935: aload #7
/*    */     //   1937: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   1940: aconst_null
/*    */     //   1941: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   1944: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1947: dup
/*    */     //   1948: invokespecial <init> : ()V
/*    */     //   1951: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   1954: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1957: getfield PlayerCurseTechnique : D
/*    */     //   1960: dstore #17
/*    */     //   1962: aload #7
/*    */     //   1964: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   1967: aconst_null
/*    */     //   1968: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   1971: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1974: dup
/*    */     //   1975: invokespecial <init> : ()V
/*    */     //   1978: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   1981: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1984: getfield PlayerCurseTechnique2 : D
/*    */     //   1987: dstore #19
/*    */     //   1989: aload #7
/*    */     //   1991: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   1994: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1997: new net/minecraft/resources/ResourceLocation
/*    */     //   2000: dup
/*    */     //   2001: ldc_w 'jujutsucraft:can_use_hollow_wicker_basket'
/*    */     //   2004: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   2007: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   2010: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   2013: ifne -> 2124
/*    */     //   2016: aload #7
/*    */     //   2018: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2021: ifeq -> 2048
/*    */     //   2024: aload #7
/*    */     //   2026: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2029: astore #25
/*    */     //   2031: aload #25
/*    */     //   2033: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2036: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2039: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2042: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2045: ifne -> 2124
/*    */     //   2048: aload #7
/*    */     //   2050: instanceof net/minecraft/world/entity/player/Player
/*    */     //   2053: ifeq -> 2180
/*    */     //   2056: dload #17
/*    */     //   2058: dconst_1
/*    */     //   2059: dcmpl
/*    */     //   2060: ifeq -> 2124
/*    */     //   2063: dload #19
/*    */     //   2065: dconst_1
/*    */     //   2066: dcmpl
/*    */     //   2067: ifeq -> 2124
/*    */     //   2070: dload #17
/*    */     //   2072: ldc2_w 7.0
/*    */     //   2075: dcmpl
/*    */     //   2076: ifeq -> 2124
/*    */     //   2079: dload #19
/*    */     //   2081: ldc2_w 7.0
/*    */     //   2084: dcmpl
/*    */     //   2085: ifeq -> 2124
/*    */     //   2088: dload #17
/*    */     //   2090: ldc2_w 12.0
/*    */     //   2093: dcmpl
/*    */     //   2094: ifeq -> 2124
/*    */     //   2097: dload #19
/*    */     //   2099: ldc2_w 12.0
/*    */     //   2102: dcmpl
/*    */     //   2103: ifeq -> 2124
/*    */     //   2106: dload #17
/*    */     //   2108: ldc2_w 24.0
/*    */     //   2111: dcmpl
/*    */     //   2112: ifeq -> 2124
/*    */     //   2115: dload #19
/*    */     //   2117: ldc2_w 24.0
/*    */     //   2120: dcmpl
/*    */     //   2121: ifne -> 2180
/*    */     //   2124: aload #7
/*    */     //   2126: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2129: ifeq -> 2177
/*    */     //   2132: aload #7
/*    */     //   2134: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2137: astore #26
/*    */     //   2139: aload #26
/*    */     //   2141: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   2144: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2147: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2150: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   2153: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   2156: ifeq -> 2177
/*    */     //   2159: aload #26
/*    */     //   2161: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2164: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2167: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   2170: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   2173: dconst_1
/*    */     //   2174: invokevirtual m_22100_ : (D)V
/*    */     //   2177: goto -> 2233
/*    */     //   2180: aload #7
/*    */     //   2182: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2185: ifeq -> 2233
/*    */     //   2188: aload #7
/*    */     //   2190: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2193: astore #26
/*    */     //   2195: aload #26
/*    */     //   2197: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   2200: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2203: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2206: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   2209: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   2212: ifeq -> 2233
/*    */     //   2215: aload #26
/*    */     //   2217: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2220: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2223: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   2226: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   2229: dconst_0
/*    */     //   2230: invokevirtual m_22100_ : (D)V
/*    */     //   2233: aload_0
/*    */     //   2234: aload #7
/*    */     //   2236: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2239: goto -> 2286
/*    */     //   2242: aload #7
/*    */     //   2244: instanceof net/minecraft/world/entity/player/Player
/*    */     //   2247: ifeq -> 2286
/*    */     //   2250: aload #7
/*    */     //   2252: checkcast net/minecraft/world/entity/player/Player
/*    */     //   2255: astore #25
/*    */     //   2257: aload #25
/*    */     //   2259: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2262: invokevirtual m_5776_ : ()Z
/*    */     //   2265: ifne -> 2286
/*    */     //   2268: aload #25
/*    */     //   2270: ldc_w 'jujutsu.message.dont_use'
/*    */     //   2273: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   2276: invokevirtual getString : ()Ljava/lang/String;
/*    */     //   2279: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   2282: iconst_0
/*    */     //   2283: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
/*    */     //   2286: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #31	-> 0
/*    */     //   #32	-> 5
/*    */     //   #33	-> 6
/*    */     //   #34	-> 9
/*    */     //   #35	-> 12
/*    */     //   #36	-> 15
/*    */     //   #37	-> 18
/*    */     //   #38	-> 21
/*    */     //   #39	-> 24
/*    */     //   #40	-> 27
/*    */     //   #41	-> 30
/*    */     //   #42	-> 56
/*    */     //   #43	-> 102
/*    */     //   #44	-> 106
/*    */     //   #45	-> 114
/*    */     //   #55	-> 123
/*    */     //   #56	-> 128
/*    */     //   #57	-> 133
/*    */     //   #58	-> 165
/*    */     //   #61	-> 239
/*    */     //   #62	-> 265
/*    */     //   #64	-> 291
/*    */     //   #63	-> 299
/*    */     //   #64	-> 331
/*    */     //   #65	-> 355
/*    */     //   #66	-> 419
/*    */     //   #68	-> 422
/*    */     //   #70	-> 466
/*    */     //   #71	-> 476
/*    */     //   #72	-> 510
/*    */     //   #73	-> 548
/*    */     //   #75	-> 582
/*    */     //   #76	-> 590
/*    */     //   #78	-> 596
/*    */     //   #79	-> 628
/*    */     //   #81	-> 634
/*    */     //   #82	-> 637
/*    */     //   #85	-> 642
/*    */     //   #86	-> 647
/*    */     //   #87	-> 673
/*    */     //   #88	-> 702
/*    */     //   #89	-> 728
/*    */     //   #90	-> 750
/*    */     //   #91	-> 763
/*    */     //   #92	-> 771
/*    */     //   #94	-> 813
/*    */     //   #97	-> 849
/*    */     //   #98	-> 875
/*    */     //   #101	-> 900
/*    */     //   #102	-> 956
/*    */     //   #103	-> 971
/*    */     //   #104	-> 986
/*    */     //   #105	-> 1012
/*    */     //   #106	-> 1017
/*    */     //   #105	-> 1069
/*    */     //   #108	-> 1072
/*    */     //   #109	-> 1076
/*    */     //   #110	-> 1095
/*    */     //   #111	-> 1146
/*    */     //   #110	-> 1175
/*    */     //   #113	-> 1179
/*    */     //   #114	-> 1182
/*    */     //   #115	-> 1222
/*    */     //   #116	-> 1252
/*    */     //   #117	-> 1260
/*    */     //   #118	-> 1288
/*    */     //   #119	-> 1321
/*    */     //   #120	-> 1359
/*    */     //   #121	-> 1389
/*    */     //   #123	-> 1394
/*    */     //   #124	-> 1424
/*    */     //   #130	-> 1445
/*    */     //   #132	-> 1451
/*    */     //   #133	-> 1477
/*    */     //   #136	-> 1498
/*    */     //   #137	-> 1524
/*    */     //   #140	-> 1542
/*    */     //   #141	-> 1546
/*    */     //   #142	-> 1565
/*    */     //   #143	-> 1616
/*    */     //   #142	-> 1645
/*    */     //   #145	-> 1649
/*    */     //   #147	-> 1652
/*    */     //   #149	-> 1677
/*    */     //   #150	-> 1682
/*    */     //   #151	-> 1708
/*    */     //   #152	-> 1746
/*    */     //   #153	-> 1772
/*    */     //   #154	-> 1794
/*    */     //   #155	-> 1820
/*    */     //   #156	-> 1825
/*    */     //   #155	-> 1877
/*    */     //   #157	-> 1880
/*    */     //   #158	-> 1915
/*    */     //   #159	-> 1935
/*    */     //   #160	-> 1962
/*    */     //   #161	-> 1989
/*    */     //   #162	-> 2024
/*    */     //   #164	-> 2124
/*    */     //   #165	-> 2159
/*    */     //   #167	-> 2180
/*    */     //   #168	-> 2215
/*    */     //   #170	-> 2233
/*    */     //   #173	-> 2242
/*    */     //   #174	-> 2268
/*    */     //   #177	-> 2286
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   71	25	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   45	57	22	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   185	37	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   148	88	21	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   370	37	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   338	73	22	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   306	109	23	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   442	17	21	_livEnt11	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   497	80	21	_plr14	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   611	17	22	_livEnt16	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   634	8	22	_livEnt16	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   662	40	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   717	33	22	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   763	86	22	_level	Lnet/minecraft/world/level/Level;
/*    */     //   864	33	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   915	37	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   971	15	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1038	21	26	_livEnt25	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1001	71	25	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   1076	103	25	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   1197	17	23	_livEnt28	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1229	17	24	_livEnt29	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1424	21	26	_setval	D
/*    */     //   1466	29	26	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   1275	223	25	_plr31	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   1513	29	26	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   1546	103	25	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   1697	49	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1761	33	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1846	21	26	_livEnt41	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1809	71	25	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   1895	40	25	_livingEntity43	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2031	17	25	_livEnt45	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2139	38	26	_livingEntity47	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2195	38	26	_livingEntity48	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2257	29	25	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   0	2287	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	2287	1	x	D
/*    */     //   0	2287	3	y	D
/*    */     //   0	2287	5	z	D
/*    */     //   0	2287	7	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   9	2278	8	number	Z
/*    */     //   12	2275	9	on	Z
/*    */     //   15	2272	10	falling_blossom	Z
/*    */     //   18	2269	11	timer	D
/*    */     //   21	2266	13	cost	D
/*    */     //   24	2263	15	strength	D
/*    */     //   27	2260	17	num1	D
/*    */     //   30	2257	19	num2	D
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KeySimpleDomainOnKeyPressedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */