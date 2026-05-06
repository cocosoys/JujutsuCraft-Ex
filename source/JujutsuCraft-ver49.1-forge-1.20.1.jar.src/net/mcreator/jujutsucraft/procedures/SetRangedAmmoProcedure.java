package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class SetRangedAmmoProcedure {
  public static void execute(Entity entity, Entity entityiterator) {
    // Byte code:
    //   0: aload_0
    //   1: ifnull -> 8
    //   4: aload_1
    //   5: ifnonnull -> 9
    //   8: return
    //   9: dconst_0
    //   10: dstore_2
    //   11: aload_1
    //   12: instanceof net/minecraft/world/entity/LivingEntity
    //   15: ifeq -> 615
    //   18: aload_0
    //   19: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   22: ldc 'NameRanged'
    //   24: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   27: dconst_0
    //   28: dcmpl
    //   29: ifne -> 44
    //   32: aload_0
    //   33: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   36: ldc 'NameRanged'
    //   38: invokestatic random : ()D
    //   41: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   44: aload_0
    //   45: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   48: ldc 'friend_num'
    //   50: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   53: dconst_0
    //   54: dcmpl
    //   55: ifne -> 70
    //   58: aload_0
    //   59: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   62: ldc 'friend_num'
    //   64: invokestatic random : ()D
    //   67: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   70: aload_1
    //   71: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   74: ldc 'NameRanged_ranged'
    //   76: aload_0
    //   77: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   80: ldc 'NameRanged'
    //   82: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   85: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   88: aload_1
    //   89: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   92: ldc 'friend_num'
    //   94: aload_0
    //   95: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   98: ldc 'friend_num'
    //   100: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   103: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   106: aload_1
    //   107: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   110: ldc 'jjkChara'
    //   112: iconst_1
    //   113: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   116: aload_0
    //   117: instanceof net/minecraft/world/entity/player/Player
    //   120: ifne -> 135
    //   123: aload_0
    //   124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   127: ldc 'Player'
    //   129: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   132: ifeq -> 163
    //   135: aload_1
    //   136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   139: ldc 'Player'
    //   141: iconst_1
    //   142: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   145: aload_1
    //   146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   149: ldc 'PlayerName'
    //   151: aload_0
    //   152: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   155: invokeinterface getString : ()Ljava/lang/String;
    //   160: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   163: aload_1
    //   164: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   167: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   170: new net/minecraft/resources/ResourceLocation
    //   173: dup
    //   174: ldc 'forge:ranged_ammo'
    //   176: invokespecial <init> : (Ljava/lang/String;)V
    //   179: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   182: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   185: ifeq -> 224
    //   188: aload_1
    //   189: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   192: ldc 'skill'
    //   194: aload_0
    //   195: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   198: ldc 'skill'
    //   200: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   203: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   206: aload_1
    //   207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   210: ldc 'COOLDOWN_TICKS'
    //   212: aload_0
    //   213: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   216: ldc 'COOLDOWN_TICKS'
    //   218: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   221: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   224: aload_0
    //   225: instanceof net/minecraft/world/entity/LivingEntity
    //   228: ifeq -> 422
    //   231: aload_0
    //   232: checkcast net/minecraft/world/entity/LivingEntity
    //   235: astore #4
    //   237: aload #4
    //   239: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   242: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   245: ifeq -> 422
    //   248: aload_0
    //   249: instanceof net/minecraft/world/entity/LivingEntity
    //   252: ifeq -> 287
    //   255: aload_0
    //   256: checkcast net/minecraft/world/entity/LivingEntity
    //   259: astore #5
    //   261: aload #5
    //   263: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   266: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   269: ifeq -> 287
    //   272: aload #5
    //   274: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   277: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   280: invokevirtual m_19564_ : ()I
    //   283: i2d
    //   284: goto -> 288
    //   287: dconst_0
    //   288: dstore_2
    //   289: aload_0
    //   290: instanceof net/minecraft/world/entity/LivingEntity
    //   293: ifeq -> 376
    //   296: aload_0
    //   297: checkcast net/minecraft/world/entity/LivingEntity
    //   300: astore #5
    //   302: aload #5
    //   304: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   307: invokevirtual get : ()Ljava/lang/Object;
    //   310: checkcast net/minecraft/world/effect/MobEffect
    //   313: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   316: ifeq -> 376
    //   319: dload_2
    //   320: aload_0
    //   321: instanceof net/minecraft/world/entity/LivingEntity
    //   324: ifeq -> 370
    //   327: aload_0
    //   328: checkcast net/minecraft/world/entity/LivingEntity
    //   331: astore #6
    //   333: aload #6
    //   335: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   338: invokevirtual get : ()Ljava/lang/Object;
    //   341: checkcast net/minecraft/world/effect/MobEffect
    //   344: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   347: ifeq -> 370
    //   350: aload #6
    //   352: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   355: invokevirtual get : ()Ljava/lang/Object;
    //   358: checkcast net/minecraft/world/effect/MobEffect
    //   361: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   364: invokevirtual m_19564_ : ()I
    //   367: goto -> 371
    //   370: iconst_0
    //   371: i2d
    //   372: dadd
    //   373: dconst_1
    //   374: dadd
    //   375: dstore_2
    //   376: aload_1
    //   377: instanceof net/minecraft/world/entity/LivingEntity
    //   380: ifeq -> 422
    //   383: aload_1
    //   384: checkcast net/minecraft/world/entity/LivingEntity
    //   387: astore #5
    //   389: aload #5
    //   391: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   394: invokevirtual m_5776_ : ()Z
    //   397: ifne -> 422
    //   400: aload #5
    //   402: new net/minecraft/world/effect/MobEffectInstance
    //   405: dup
    //   406: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   409: ldc 2147483647
    //   411: dload_2
    //   412: d2i
    //   413: iconst_0
    //   414: iconst_0
    //   415: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   418: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   421: pop
    //   422: aload_0
    //   423: instanceof net/minecraft/world/entity/LivingEntity
    //   426: ifeq -> 602
    //   429: aload_0
    //   430: checkcast net/minecraft/world/entity/LivingEntity
    //   433: astore #4
    //   435: aload #4
    //   437: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   440: invokevirtual get : ()Ljava/lang/Object;
    //   443: checkcast net/minecraft/world/effect/MobEffect
    //   446: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   449: ifeq -> 602
    //   452: aload_1
    //   453: instanceof net/minecraft/world/entity/LivingEntity
    //   456: ifeq -> 602
    //   459: aload_1
    //   460: checkcast net/minecraft/world/entity/LivingEntity
    //   463: astore #5
    //   465: aload #5
    //   467: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   470: invokevirtual m_5776_ : ()Z
    //   473: ifne -> 602
    //   476: aload #5
    //   478: new net/minecraft/world/effect/MobEffectInstance
    //   481: dup
    //   482: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   485: invokevirtual get : ()Ljava/lang/Object;
    //   488: checkcast net/minecraft/world/effect/MobEffect
    //   491: aload_0
    //   492: instanceof net/minecraft/world/entity/LivingEntity
    //   495: ifeq -> 541
    //   498: aload_0
    //   499: checkcast net/minecraft/world/entity/LivingEntity
    //   502: astore #6
    //   504: aload #6
    //   506: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   509: invokevirtual get : ()Ljava/lang/Object;
    //   512: checkcast net/minecraft/world/effect/MobEffect
    //   515: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   518: ifeq -> 541
    //   521: aload #6
    //   523: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   526: invokevirtual get : ()Ljava/lang/Object;
    //   529: checkcast net/minecraft/world/effect/MobEffect
    //   532: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   535: invokevirtual m_19557_ : ()I
    //   538: goto -> 542
    //   541: iconst_0
    //   542: aload_0
    //   543: instanceof net/minecraft/world/entity/LivingEntity
    //   546: ifeq -> 592
    //   549: aload_0
    //   550: checkcast net/minecraft/world/entity/LivingEntity
    //   553: astore #7
    //   555: aload #7
    //   557: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   560: invokevirtual get : ()Ljava/lang/Object;
    //   563: checkcast net/minecraft/world/effect/MobEffect
    //   566: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   569: ifeq -> 592
    //   572: aload #7
    //   574: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   577: invokevirtual get : ()Ljava/lang/Object;
    //   580: checkcast net/minecraft/world/effect/MobEffect
    //   583: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   586: invokevirtual m_19564_ : ()I
    //   589: goto -> 593
    //   592: iconst_0
    //   593: iconst_0
    //   594: iconst_0
    //   595: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   598: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   601: pop
    //   602: aload_1
    //   603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   606: ldc 'OWNER_UUID'
    //   608: aload_0
    //   609: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   612: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   615: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 8
    //   #18	-> 9
    //   #19	-> 11
    //   #20	-> 18
    //   #21	-> 32
    //   #23	-> 44
    //   #24	-> 58
    //   #26	-> 70
    //   #27	-> 88
    //   #28	-> 106
    //   #29	-> 116
    //   #30	-> 135
    //   #31	-> 145
    //   #33	-> 163
    //   #34	-> 188
    //   #35	-> 206
    //   #37	-> 224
    //   #38	-> 248
    //   #39	-> 289
    //   #40	-> 319
    //   #42	-> 376
    //   #43	-> 400
    //   #45	-> 422
    //   #46	-> 452
    //   #47	-> 476
    //   #48	-> 491
    //   #49	-> 542
    //   #47	-> 598
    //   #51	-> 602
    //   #53	-> 615
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   261	26	5	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   333	37	6	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   302	74	5	_livEnt22	Lnet/minecraft/world/entity/LivingEntity;
    //   389	33	5	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   237	185	4	_livEnt20	Lnet/minecraft/world/entity/LivingEntity;
    //   504	37	6	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   555	37	7	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   465	137	5	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   435	167	4	_livEnt25	Lnet/minecraft/world/entity/LivingEntity;
    //   0	616	0	entity	Lnet/minecraft/world/entity/Entity;
    //   0	616	1	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   11	605	2	str_level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SetRangedAmmoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */