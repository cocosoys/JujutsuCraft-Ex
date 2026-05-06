package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class KeyReverseCursedTechniqueOnKeyPressedProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_1
    //   7: iconst_0
    //   8: istore_3
    //   9: iconst_0
    //   10: istore #4
    //   12: aload_0
    //   13: instanceof net/minecraft/world/entity/player/Player
    //   16: istore #4
    //   18: iload #4
    //   20: ifeq -> 53
    //   23: aload_0
    //   24: instanceof net/minecraft/world/entity/LivingEntity
    //   27: ifeq -> 53
    //   30: aload_0
    //   31: checkcast net/minecraft/world/entity/LivingEntity
    //   34: astore #5
    //   36: aload #5
    //   38: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   41: invokevirtual get : ()Ljava/lang/Object;
    //   44: checkcast net/minecraft/world/effect/MobEffect
    //   47: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   50: ifne -> 1003
    //   53: aload_0
    //   54: instanceof net/minecraft/world/entity/LivingEntity
    //   57: ifeq -> 83
    //   60: aload_0
    //   61: checkcast net/minecraft/world/entity/LivingEntity
    //   64: astore #6
    //   66: aload #6
    //   68: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   71: invokevirtual get : ()Ljava/lang/Object;
    //   74: checkcast net/minecraft/world/effect/MobEffect
    //   77: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   80: ifne -> 961
    //   83: aload_0
    //   84: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   87: ldc 'skill'
    //   89: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   92: dconst_0
    //   93: dcmpl
    //   94: ifne -> 961
    //   97: aload_0
    //   98: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   101: ldc 'CursedSpirit'
    //   103: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   106: ifeq -> 114
    //   109: dconst_1
    //   110: dstore_1
    //   111: goto -> 490
    //   114: iload #4
    //   116: ifeq -> 351
    //   119: aload_0
    //   120: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   123: aconst_null
    //   124: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   127: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   130: dup
    //   131: invokespecial <init> : ()V
    //   134: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   137: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   140: getfield PlayerCursePowerFormer : D
    //   143: ldc2_w 150.0
    //   146: dcmpl
    //   147: ifle -> 344
    //   150: aload_0
    //   151: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   154: aconst_null
    //   155: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   158: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   161: dup
    //   162: invokespecial <init> : ()V
    //   165: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   168: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   171: getfield PlayerCursePower : D
    //   174: ldc2_w 10.0
    //   177: dcmpl
    //   178: iflt -> 344
    //   181: aload_0
    //   182: instanceof net/minecraft/server/level/ServerPlayer
    //   185: ifeq -> 239
    //   188: aload_0
    //   189: checkcast net/minecraft/server/level/ServerPlayer
    //   192: astore #7
    //   194: aload #7
    //   196: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   199: instanceof net/minecraft/server/level/ServerLevel
    //   202: ifeq -> 239
    //   205: aload #7
    //   207: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   210: aload #7
    //   212: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   215: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   218: new net/minecraft/resources/ResourceLocation
    //   221: dup
    //   222: ldc 'jujutsucraft:reverse_cursed_technique_2'
    //   224: invokespecial <init> : (Ljava/lang/String;)V
    //   227: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   230: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   233: invokevirtual m_8193_ : ()Z
    //   236: ifne -> 269
    //   239: aload_0
    //   240: instanceof net/minecraft/world/entity/LivingEntity
    //   243: ifeq -> 274
    //   246: aload_0
    //   247: checkcast net/minecraft/world/entity/LivingEntity
    //   250: astore #8
    //   252: aload #8
    //   254: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   257: invokevirtual get : ()Ljava/lang/Object;
    //   260: checkcast net/minecraft/world/effect/MobEffect
    //   263: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   266: ifeq -> 274
    //   269: dconst_1
    //   270: dstore_1
    //   271: goto -> 490
    //   274: aload_0
    //   275: instanceof net/minecraft/server/level/ServerPlayer
    //   278: ifeq -> 337
    //   281: aload_0
    //   282: checkcast net/minecraft/server/level/ServerPlayer
    //   285: astore #9
    //   287: aload #9
    //   289: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   292: instanceof net/minecraft/server/level/ServerLevel
    //   295: ifeq -> 337
    //   298: aload #9
    //   300: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   303: aload #9
    //   305: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   308: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   311: new net/minecraft/resources/ResourceLocation
    //   314: dup
    //   315: ldc 'jujutsucraft:reverse_cursed_technique_1'
    //   317: invokespecial <init> : (Ljava/lang/String;)V
    //   320: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   323: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   326: invokevirtual m_8193_ : ()Z
    //   329: ifeq -> 337
    //   332: dconst_0
    //   333: dstore_1
    //   334: goto -> 490
    //   337: ldc2_w -1.0
    //   340: dstore_1
    //   341: goto -> 490
    //   344: ldc2_w -1.0
    //   347: dstore_1
    //   348: goto -> 490
    //   351: aload_0
    //   352: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   355: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   358: new net/minecraft/resources/ResourceLocation
    //   361: dup
    //   362: ldc 'jujutsucraft:can_use_reverse_cursed_technique'
    //   364: invokespecial <init> : (Ljava/lang/String;)V
    //   367: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   370: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   373: ifne -> 433
    //   376: aload_0
    //   377: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   380: ifeq -> 409
    //   383: aload_0
    //   384: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   387: astore #7
    //   389: aload #7
    //   391: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   394: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_awaking : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   397: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   400: checkcast java/lang/Boolean
    //   403: invokevirtual booleanValue : ()Z
    //   406: ifne -> 433
    //   409: aload_0
    //   410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   413: ldc 'entity_can_use_rct'
    //   415: invokevirtual m_128441_ : (Ljava/lang/String;)Z
    //   418: ifeq -> 486
    //   421: aload_0
    //   422: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   425: ldc 'entity_can_use_rct'
    //   427: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   430: ifeq -> 486
    //   433: aload_0
    //   434: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   437: ldc 'skill'
    //   439: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   442: dconst_0
    //   443: dcmpl
    //   444: ifne -> 486
    //   447: aload_0
    //   448: instanceof net/minecraft/world/entity/LivingEntity
    //   451: ifeq -> 468
    //   454: aload_0
    //   455: checkcast net/minecraft/world/entity/LivingEntity
    //   458: astore #8
    //   460: aload #8
    //   462: invokevirtual m_21233_ : ()F
    //   465: goto -> 470
    //   468: ldc -1.0
    //   470: ldc 800.0
    //   472: fcmpl
    //   473: ifle -> 480
    //   476: iconst_1
    //   477: goto -> 481
    //   480: iconst_0
    //   481: i2d
    //   482: dstore_1
    //   483: goto -> 490
    //   486: ldc2_w -1.0
    //   489: dstore_1
    //   490: dload_1
    //   491: dconst_0
    //   492: dcmpl
    //   493: iflt -> 810
    //   496: aload_0
    //   497: instanceof net/minecraft/world/entity/LivingEntity
    //   500: ifeq -> 583
    //   503: aload_0
    //   504: checkcast net/minecraft/world/entity/LivingEntity
    //   507: astore #7
    //   509: aload #7
    //   511: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   514: invokevirtual get : ()Ljava/lang/Object;
    //   517: checkcast net/minecraft/world/effect/MobEffect
    //   520: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   523: ifeq -> 583
    //   526: dload_1
    //   527: dconst_1
    //   528: dadd
    //   529: aload_0
    //   530: instanceof net/minecraft/world/entity/LivingEntity
    //   533: ifeq -> 579
    //   536: aload_0
    //   537: checkcast net/minecraft/world/entity/LivingEntity
    //   540: astore #8
    //   542: aload #8
    //   544: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   547: invokevirtual get : ()Ljava/lang/Object;
    //   550: checkcast net/minecraft/world/effect/MobEffect
    //   553: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   556: ifeq -> 579
    //   559: aload #8
    //   561: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   564: invokevirtual get : ()Ljava/lang/Object;
    //   567: checkcast net/minecraft/world/effect/MobEffect
    //   570: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   573: invokevirtual m_19564_ : ()I
    //   576: goto -> 580
    //   579: iconst_0
    //   580: i2d
    //   581: dadd
    //   582: dstore_1
    //   583: aload_0
    //   584: instanceof net/minecraft/world/entity/LivingEntity
    //   587: ifeq -> 611
    //   590: aload_0
    //   591: checkcast net/minecraft/world/entity/LivingEntity
    //   594: astore #7
    //   596: aload #7
    //   598: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   601: invokevirtual get : ()Ljava/lang/Object;
    //   604: checkcast net/minecraft/world/effect/MobEffect
    //   607: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   610: pop
    //   611: aload_0
    //   612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   615: ldc 'PRESS_M'
    //   617: iconst_1
    //   618: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   621: aload_0
    //   622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   625: ldc 'CursedSpirit'
    //   627: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   630: ifeq -> 695
    //   633: aload_0
    //   634: instanceof net/minecraft/world/entity/LivingEntity
    //   637: ifeq -> 692
    //   640: aload_0
    //   641: checkcast net/minecraft/world/entity/LivingEntity
    //   644: astore #7
    //   646: aload #7
    //   648: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   651: invokevirtual m_5776_ : ()Z
    //   654: ifne -> 692
    //   657: aload #7
    //   659: new net/minecraft/world/effect/MobEffectInstance
    //   662: dup
    //   663: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.REVERSE_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   666: invokevirtual get : ()Ljava/lang/Object;
    //   669: checkcast net/minecraft/world/effect/MobEffect
    //   672: ldc 2147483647
    //   674: dload_1
    //   675: invokestatic round : (D)J
    //   678: ldc2_w -1
    //   681: lmul
    //   682: l2i
    //   683: iconst_1
    //   684: iconst_1
    //   685: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   688: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   691: pop
    //   692: goto -> 852
    //   695: aload_0
    //   696: astore #7
    //   698: aload #7
    //   700: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   703: invokevirtual m_5776_ : ()Z
    //   706: ifne -> 807
    //   709: aload #7
    //   711: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   714: ifnull -> 807
    //   717: aload #7
    //   719: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   722: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   725: new net/minecraft/commands/CommandSourceStack
    //   728: dup
    //   729: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   732: aload #7
    //   734: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   737: aload #7
    //   739: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   742: aload #7
    //   744: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   747: instanceof net/minecraft/server/level/ServerLevel
    //   750: ifeq -> 764
    //   753: aload #7
    //   755: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   758: checkcast net/minecraft/server/level/ServerLevel
    //   761: goto -> 765
    //   764: aconst_null
    //   765: iconst_4
    //   766: aload #7
    //   768: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   771: invokeinterface getString : ()Ljava/lang/String;
    //   776: aload #7
    //   778: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   781: aload #7
    //   783: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   786: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   789: aload #7
    //   791: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   794: dload_1
    //   795: invokestatic round : (D)J
    //   798: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   803: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   806: pop
    //   807: goto -> 852
    //   810: aload_0
    //   811: instanceof net/minecraft/world/entity/player/Player
    //   814: ifeq -> 852
    //   817: aload_0
    //   818: checkcast net/minecraft/world/entity/player/Player
    //   821: astore #7
    //   823: aload #7
    //   825: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   828: invokevirtual m_5776_ : ()Z
    //   831: ifne -> 852
    //   834: aload #7
    //   836: ldc_w 'jujutsu.message.not_mastered'
    //   839: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   842: invokevirtual getString : ()Ljava/lang/String;
    //   845: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   848: iconst_0
    //   849: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   852: aload_0
    //   853: astore #7
    //   855: aload #7
    //   857: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   860: invokevirtual m_5776_ : ()Z
    //   863: ifne -> 958
    //   866: aload #7
    //   868: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   871: ifnull -> 958
    //   874: aload #7
    //   876: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   879: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   882: new net/minecraft/commands/CommandSourceStack
    //   885: dup
    //   886: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   889: aload #7
    //   891: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   894: aload #7
    //   896: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   899: aload #7
    //   901: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   904: instanceof net/minecraft/server/level/ServerLevel
    //   907: ifeq -> 921
    //   910: aload #7
    //   912: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   915: checkcast net/minecraft/server/level/ServerLevel
    //   918: goto -> 922
    //   921: aconst_null
    //   922: iconst_4
    //   923: aload #7
    //   925: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   928: invokeinterface getString : ()Ljava/lang/String;
    //   933: aload #7
    //   935: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   938: aload #7
    //   940: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   943: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   946: aload #7
    //   948: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   951: ldc_w 'playsound ui.button.click master @s'
    //   954: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   957: pop
    //   958: goto -> 1003
    //   961: aload_0
    //   962: instanceof net/minecraft/world/entity/player/Player
    //   965: ifeq -> 1003
    //   968: aload_0
    //   969: checkcast net/minecraft/world/entity/player/Player
    //   972: astore #7
    //   974: aload #7
    //   976: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   979: invokevirtual m_5776_ : ()Z
    //   982: ifne -> 1003
    //   985: aload #7
    //   987: ldc_w 'jujutsu.message.dont_use'
    //   990: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   993: invokevirtual getString : ()Ljava/lang/String;
    //   996: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   999: iconst_0
    //   1000: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   1003: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #22	-> 0
    //   #23	-> 4
    //   #24	-> 5
    //   #25	-> 7
    //   #26	-> 9
    //   #27	-> 12
    //   #28	-> 18
    //   #29	-> 53
    //   #30	-> 97
    //   #31	-> 109
    //   #33	-> 114
    //   #34	-> 119
    //   #35	-> 155
    //   #36	-> 181
    //   #37	-> 207
    //   #38	-> 246
    //   #39	-> 269
    //   #40	-> 274
    //   #41	-> 300
    //   #42	-> 332
    //   #44	-> 337
    //   #47	-> 344
    //   #50	-> 351
    //   #51	-> 383
    //   #52	-> 410
    //   #53	-> 447
    //   #55	-> 486
    //   #59	-> 490
    //   #60	-> 496
    //   #61	-> 526
    //   #63	-> 583
    //   #64	-> 596
    //   #65	-> 611
    //   #66	-> 621
    //   #67	-> 633
    //   #68	-> 657
    //   #71	-> 695
    //   #72	-> 698
    //   #73	-> 717
    //   #74	-> 768
    //   #73	-> 803
    //   #76	-> 807
    //   #79	-> 810
    //   #80	-> 834
    //   #83	-> 852
    //   #84	-> 855
    //   #85	-> 874
    //   #86	-> 925
    //   #85	-> 954
    //   #88	-> 958
    //   #90	-> 961
    //   #91	-> 985
    //   #94	-> 1003
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   36	17	5	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   66	17	6	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   194	45	7	_plr5	Lnet/minecraft/server/level/ServerPlayer;
    //   252	17	8	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   287	50	9	_plr7	Lnet/minecraft/server/level/ServerPlayer;
    //   389	20	7	_datEntL9	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
    //   460	8	8	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   542	37	8	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   509	74	7	_livEnt14	Lnet/minecraft/world/entity/LivingEntity;
    //   596	15	7	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   646	46	7	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   698	109	7	_ent	Lnet/minecraft/world/entity/Entity;
    //   823	29	7	_player	Lnet/minecraft/world/entity/player/Player;
    //   855	103	7	_ent	Lnet/minecraft/world/entity/Entity;
    //   974	29	7	_player	Lnet/minecraft/world/entity/player/Player;
    //   0	1004	0	entity	Lnet/minecraft/world/entity/Entity;
    //   7	997	1	level	D
    //   9	995	3	strength	Z
    //   12	992	4	Player	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KeyReverseCursedTechniqueOnKeyPressedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */