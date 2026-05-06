package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class Effect11Procedure {
  public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 8
    //   4: aload_2
    //   5: ifnonnull -> 9
    //   8: return
    //   9: dconst_0
    //   10: dstore_3
    //   11: dconst_0
    //   12: dstore #5
    //   14: dconst_0
    //   15: dstore #7
    //   17: aconst_null
    //   18: astore #9
    //   20: aload_2
    //   21: astore #9
    //   23: aload #9
    //   25: invokevirtual m_20185_ : ()D
    //   28: dstore_3
    //   29: aload #9
    //   31: invokevirtual m_20186_ : ()D
    //   34: aload #9
    //   36: invokevirtual m_20206_ : ()F
    //   39: f2d
    //   40: ldc2_w 0.5
    //   43: dmul
    //   44: dadd
    //   45: dstore #5
    //   47: aload #9
    //   49: invokevirtual m_20189_ : ()D
    //   52: dstore #7
    //   54: aload #9
    //   56: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   59: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   62: new net/minecraft/resources/ResourceLocation
    //   65: dup
    //   66: ldc 'minecraft:skeletons'
    //   68: invokespecial <init> : (Ljava/lang/String;)V
    //   71: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   74: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   77: ifeq -> 116
    //   80: aload_1
    //   81: instanceof net/mcreator/jujutsucraft/entity/EntityWaterEntity
    //   84: ifne -> 437
    //   87: aload_0
    //   88: sipush #2001
    //   91: dload_3
    //   92: dload #5
    //   94: dload #7
    //   96: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   99: getstatic net/minecraft/world/level/block/Blocks.f_50453_ : Lnet/minecraft/world/level/block/Block;
    //   102: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
    //   105: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   108: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   113: goto -> 437
    //   116: aload #9
    //   118: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   121: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   124: new net/minecraft/resources/ResourceLocation
    //   127: dup
    //   128: ldc 'forge:not_living'
    //   130: invokespecial <init> : (Ljava/lang/String;)V
    //   133: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   136: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   139: ifne -> 437
    //   142: aload_1
    //   143: instanceof net/mcreator/jujutsucraft/entity/EntityWaterEntity
    //   146: ifne -> 155
    //   149: aload_0
    //   150: aload_1
    //   151: aload_2
    //   152: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   155: aload_1
    //   156: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   159: aconst_null
    //   160: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   163: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   166: dup
    //   167: invokespecial <init> : ()V
    //   170: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   173: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   176: getfield PlayerCurseTechnique : D
    //   179: ldc2_w 10.0
    //   182: dcmpl
    //   183: ifeq -> 266
    //   186: aload_1
    //   187: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   190: aconst_null
    //   191: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   194: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   197: dup
    //   198: invokespecial <init> : ()V
    //   201: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   204: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   207: getfield PlayerCurseTechnique2 : D
    //   210: ldc2_w 10.0
    //   213: dcmpl
    //   214: ifeq -> 266
    //   217: aload_1
    //   218: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   221: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   224: new net/minecraft/resources/ResourceLocation
    //   227: dup
    //   228: ldc 'jujutsucraft:death_painting'
    //   230: invokespecial <init> : (Ljava/lang/String;)V
    //   233: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   236: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   239: ifne -> 266
    //   242: aload_1
    //   243: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   246: ldc 'death_painting'
    //   248: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   251: ifne -> 266
    //   254: aload_1
    //   255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   258: ldc 'CursedSpirit'
    //   260: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   263: ifeq -> 437
    //   266: aload #9
    //   268: instanceof net/minecraft/world/entity/LivingEntity
    //   271: ifeq -> 318
    //   274: aload #9
    //   276: checkcast net/minecraft/world/entity/LivingEntity
    //   279: astore #10
    //   281: aload #10
    //   283: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   286: invokevirtual get : ()Ljava/lang/Object;
    //   289: checkcast net/minecraft/world/effect/MobEffect
    //   292: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   295: ifeq -> 318
    //   298: aload #10
    //   300: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   303: invokevirtual get : ()Ljava/lang/Object;
    //   306: checkcast net/minecraft/world/effect/MobEffect
    //   309: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   312: invokevirtual m_19557_ : ()I
    //   315: goto -> 319
    //   318: iconst_0
    //   319: sipush #1200
    //   322: if_icmpge -> 437
    //   325: aload #9
    //   327: instanceof net/minecraft/world/entity/LivingEntity
    //   330: ifeq -> 437
    //   333: aload #9
    //   335: checkcast net/minecraft/world/entity/LivingEntity
    //   338: astore #11
    //   340: aload #11
    //   342: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   345: invokevirtual m_5776_ : ()Z
    //   348: ifne -> 437
    //   351: aload #11
    //   353: new net/minecraft/world/effect/MobEffectInstance
    //   356: dup
    //   357: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   360: invokevirtual get : ()Ljava/lang/Object;
    //   363: checkcast net/minecraft/world/effect/MobEffect
    //   366: aload #9
    //   368: instanceof net/minecraft/world/entity/LivingEntity
    //   371: ifeq -> 418
    //   374: aload #9
    //   376: checkcast net/minecraft/world/entity/LivingEntity
    //   379: astore #12
    //   381: aload #12
    //   383: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   386: invokevirtual get : ()Ljava/lang/Object;
    //   389: checkcast net/minecraft/world/effect/MobEffect
    //   392: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   395: ifeq -> 418
    //   398: aload #12
    //   400: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   403: invokevirtual get : ()Ljava/lang/Object;
    //   406: checkcast net/minecraft/world/effect/MobEffect
    //   409: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   412: invokevirtual m_19557_ : ()I
    //   415: goto -> 419
    //   418: iconst_0
    //   419: sipush #400
    //   422: iadd
    //   423: sipush #1200
    //   426: invokestatic min : (II)I
    //   429: iconst_0
    //   430: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   433: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   436: pop
    //   437: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 8
    //   #22	-> 9
    //   #23	-> 11
    //   #24	-> 14
    //   #25	-> 17
    //   #26	-> 20
    //   #27	-> 23
    //   #28	-> 29
    //   #29	-> 47
    //   #30	-> 54
    //   #31	-> 80
    //   #32	-> 87
    //   #35	-> 116
    //   #36	-> 142
    //   #37	-> 149
    //   #39	-> 155
    //   #40	-> 191
    //   #41	-> 218
    //   #42	-> 255
    //   #43	-> 266
    //   #44	-> 325
    //   #45	-> 351
    //   #46	-> 366
    //   #45	-> 433
    //   #53	-> 437
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   281	37	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   381	37	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   340	97	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	438	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	438	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	438	2	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   11	427	3	x_pos	D
    //   14	424	5	y_pos	D
    //   17	421	7	z_pos	D
    //   20	418	9	entity_a	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect11Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */