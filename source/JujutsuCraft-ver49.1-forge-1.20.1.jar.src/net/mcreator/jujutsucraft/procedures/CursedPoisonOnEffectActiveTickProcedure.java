package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class CursedPoisonOnEffectActiveTickProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: dconst_0
    //   13: dstore #7
    //   15: dconst_0
    //   16: dstore #9
    //   18: aload_1
    //   19: invokevirtual m_6084_ : ()Z
    //   22: ifeq -> 462
    //   25: aload_1
    //   26: instanceof net/minecraft/world/entity/LivingEntity
    //   29: ifeq -> 76
    //   32: aload_1
    //   33: checkcast net/minecraft/world/entity/LivingEntity
    //   36: astore #11
    //   38: aload #11
    //   40: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_POISON : Lnet/minecraftforge/registries/RegistryObject;
    //   43: invokevirtual get : ()Ljava/lang/Object;
    //   46: checkcast net/minecraft/world/effect/MobEffect
    //   49: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   52: ifeq -> 76
    //   55: aload #11
    //   57: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_POISON : Lnet/minecraftforge/registries/RegistryObject;
    //   60: invokevirtual get : ()Ljava/lang/Object;
    //   63: checkcast net/minecraft/world/effect/MobEffect
    //   66: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   69: invokevirtual m_19564_ : ()I
    //   72: i2d
    //   73: goto -> 77
    //   76: dconst_0
    //   77: dstore_3
    //   78: aload_1
    //   79: instanceof net/minecraft/world/entity/LivingEntity
    //   82: ifeq -> 129
    //   85: aload_1
    //   86: checkcast net/minecraft/world/entity/LivingEntity
    //   89: astore #11
    //   91: aload #11
    //   93: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_POISON : Lnet/minecraftforge/registries/RegistryObject;
    //   96: invokevirtual get : ()Ljava/lang/Object;
    //   99: checkcast net/minecraft/world/effect/MobEffect
    //   102: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   105: ifeq -> 129
    //   108: aload #11
    //   110: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_POISON : Lnet/minecraftforge/registries/RegistryObject;
    //   113: invokevirtual get : ()Ljava/lang/Object;
    //   116: checkcast net/minecraft/world/effect/MobEffect
    //   119: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   122: invokevirtual m_19557_ : ()I
    //   125: i2d
    //   126: goto -> 130
    //   129: dconst_0
    //   130: dstore #5
    //   132: dload #5
    //   134: ldc2_w 10.0
    //   137: drem
    //   138: dconst_0
    //   139: dcmpl
    //   140: ifne -> 462
    //   143: iconst_1
    //   144: istore_2
    //   145: aload_1
    //   146: instanceof net/minecraft/world/entity/player/Player
    //   149: ifeq -> 218
    //   152: aload_1
    //   153: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   156: aconst_null
    //   157: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   160: aconst_null
    //   161: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   164: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   167: astore #11
    //   169: aload #11
    //   171: getfield PlayerCurseTechnique : D
    //   174: dstore #7
    //   176: aload #11
    //   178: getfield PlayerCurseTechnique2 : D
    //   181: dstore #9
    //   183: dload #7
    //   185: ldc2_w 21.0
    //   188: dcmpl
    //   189: ifeq -> 201
    //   192: dload #9
    //   194: ldc2_w 21.0
    //   197: dcmpl
    //   198: ifne -> 203
    //   201: iconst_0
    //   202: istore_2
    //   203: aload #11
    //   205: getfield PlayerCursePowerFormer : D
    //   208: dconst_0
    //   209: dcmpl
    //   210: ifne -> 215
    //   213: iconst_0
    //   214: istore_2
    //   215: goto -> 241
    //   218: aload_1
    //   219: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiEntity
    //   222: ifne -> 239
    //   225: aload_1
    //   226: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShibuyaEntity
    //   229: ifne -> 239
    //   232: aload_1
    //   233: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShinjukuEntity
    //   236: ifeq -> 241
    //   239: iconst_0
    //   240: istore_2
    //   241: iload_2
    //   242: ifeq -> 272
    //   245: aload_1
    //   246: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   249: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   252: new net/minecraft/resources/ResourceLocation
    //   255: dup
    //   256: ldc 'forge:no_curse_power'
    //   258: invokespecial <init> : (Ljava/lang/String;)V
    //   261: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   264: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   267: ifeq -> 272
    //   270: iconst_0
    //   271: istore_2
    //   272: iload_2
    //   273: ifeq -> 434
    //   276: dload #5
    //   278: ldc2_w 200.0
    //   281: drem
    //   282: dconst_0
    //   283: dcmpl
    //   284: ifne -> 462
    //   287: aload_1
    //   288: instanceof net/minecraft/world/entity/LivingEntity
    //   291: ifeq -> 332
    //   294: aload_1
    //   295: checkcast net/minecraft/world/entity/LivingEntity
    //   298: astore #11
    //   300: aload #11
    //   302: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   305: invokevirtual m_5776_ : ()Z
    //   308: ifne -> 332
    //   311: aload #11
    //   313: new net/minecraft/world/effect/MobEffectInstance
    //   316: dup
    //   317: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   320: bipush #80
    //   322: iconst_0
    //   323: iconst_0
    //   324: iconst_0
    //   325: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   328: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   331: pop
    //   332: aload_1
    //   333: instanceof net/minecraft/world/entity/LivingEntity
    //   336: ifeq -> 377
    //   339: aload_1
    //   340: checkcast net/minecraft/world/entity/LivingEntity
    //   343: astore #11
    //   345: aload #11
    //   347: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   350: invokevirtual m_5776_ : ()Z
    //   353: ifne -> 377
    //   356: aload #11
    //   358: new net/minecraft/world/effect/MobEffectInstance
    //   361: dup
    //   362: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   365: bipush #20
    //   367: iconst_1
    //   368: iconst_0
    //   369: iconst_0
    //   370: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   373: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   376: pop
    //   377: aload_1
    //   378: new net/minecraft/world/damagesource/DamageSource
    //   381: dup
    //   382: aload_0
    //   383: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
    //   388: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   391: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
    //   396: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   399: new net/minecraft/resources/ResourceLocation
    //   402: dup
    //   403: ldc 'jujutsucraft:damage_combat'
    //   405: invokespecial <init> : (Ljava/lang/String;)V
    //   408: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   411: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
    //   416: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
    //   419: ldc2_w 9.0
    //   422: dconst_1
    //   423: dload_3
    //   424: dadd
    //   425: dmul
    //   426: d2f
    //   427: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
    //   430: pop
    //   431: goto -> 462
    //   434: aload_1
    //   435: instanceof net/minecraft/world/entity/LivingEntity
    //   438: ifeq -> 462
    //   441: aload_1
    //   442: checkcast net/minecraft/world/entity/LivingEntity
    //   445: astore #11
    //   447: aload #11
    //   449: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   452: invokevirtual get : ()Ljava/lang/Object;
    //   455: checkcast net/minecraft/world/effect/MobEffect
    //   458: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   461: pop
    //   462: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 4
    //   #25	-> 5
    //   #26	-> 7
    //   #27	-> 9
    //   #28	-> 12
    //   #29	-> 15
    //   #30	-> 18
    //   #31	-> 25
    //   #32	-> 78
    //   #33	-> 132
    //   #34	-> 143
    //   #35	-> 145
    //   #36	-> 152
    //   #37	-> 169
    //   #38	-> 176
    //   #39	-> 183
    //   #40	-> 201
    //   #42	-> 203
    //   #43	-> 213
    //   #45	-> 215
    //   #46	-> 218
    //   #47	-> 239
    //   #50	-> 241
    //   #51	-> 245
    //   #52	-> 270
    //   #55	-> 272
    //   #56	-> 276
    //   #57	-> 287
    //   #58	-> 311
    //   #59	-> 332
    //   #60	-> 356
    //   #61	-> 377
    //   #65	-> 434
    //   #66	-> 447
    //   #70	-> 462
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   38	38	11	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   91	38	11	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   169	46	11	cap	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   300	32	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   345	32	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   447	15	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	463	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	463	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	456	2	damage	Z
    //   9	454	3	level	D
    //   12	451	5	tick	D
    //   15	448	7	playerTechnique1	D
    //   18	445	9	playerTechnique2	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedPoisonOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */