package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class ReturnEnergyColorProcedure {
  public static double execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 6
    //   4: dconst_0
    //   5: dreturn
    //   6: dconst_0
    //   7: dstore_1
    //   8: dconst_0
    //   9: dstore_3
    //   10: aload_0
    //   11: instanceof net/minecraft/world/entity/LivingEntity
    //   14: ifeq -> 40
    //   17: aload_0
    //   18: checkcast net/minecraft/world/entity/LivingEntity
    //   21: astore #5
    //   23: aload #5
    //   25: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   28: invokevirtual get : ()Ljava/lang/Object;
    //   31: checkcast net/minecraft/world/effect/MobEffect
    //   34: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   37: ifne -> 47
    //   40: aload_0
    //   41: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade01Entity
    //   44: ifeq -> 51
    //   47: ldc2_w 2.0
    //   50: dreturn
    //   51: aload_0
    //   52: instanceof net/minecraft/world/entity/LivingEntity
    //   55: ifeq -> 85
    //   58: aload_0
    //   59: checkcast net/minecraft/world/entity/LivingEntity
    //   62: astore #5
    //   64: aload #5
    //   66: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   69: invokevirtual get : ()Ljava/lang/Object;
    //   72: checkcast net/minecraft/world/effect/MobEffect
    //   75: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   78: ifeq -> 85
    //   81: ldc2_w 4.0
    //   84: dreturn
    //   85: aload_0
    //   86: instanceof net/minecraft/world/entity/player/Player
    //   89: ifeq -> 220
    //   92: aconst_null
    //   93: astore #5
    //   95: aload_0
    //   96: instanceof net/minecraft/world/entity/player/Player
    //   99: ifeq -> 119
    //   102: aload_0
    //   103: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   106: aconst_null
    //   107: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   110: aconst_null
    //   111: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   114: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   117: astore #5
    //   119: aload #5
    //   121: getfield PlayerCurseTechnique : D
    //   124: dstore_1
    //   125: aload #5
    //   127: getfield PlayerCurseTechnique2 : D
    //   130: dstore_3
    //   131: aload #5
    //   133: getfield PlayerCursePowerMAX : D
    //   136: ldc2_w 150.0
    //   139: dcmpg
    //   140: ifgt -> 145
    //   143: dconst_0
    //   144: dreturn
    //   145: dload_1
    //   146: ldc2_w 5.0
    //   149: dcmpl
    //   150: ifeq -> 161
    //   153: dload_3
    //   154: ldc2_w 5.0
    //   157: dcmpl
    //   158: ifne -> 165
    //   161: ldc2_w 3.0
    //   164: dreturn
    //   165: dload_1
    //   166: ldc2_w 4.0
    //   169: dcmpl
    //   170: ifeq -> 213
    //   173: dload_3
    //   174: ldc2_w 4.0
    //   177: dcmpl
    //   178: ifeq -> 213
    //   181: dload_1
    //   182: ldc2_w 15.0
    //   185: dcmpl
    //   186: ifeq -> 213
    //   189: dload_3
    //   190: ldc2_w 15.0
    //   193: dcmpl
    //   194: ifeq -> 213
    //   197: dload_1
    //   198: ldc2_w 43.0
    //   201: dcmpl
    //   202: ifeq -> 213
    //   205: dload_3
    //   206: ldc2_w 43.0
    //   209: dcmpl
    //   210: ifne -> 217
    //   213: ldc2_w 5.0
    //   216: dreturn
    //   217: goto -> 332
    //   220: aload_0
    //   221: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   224: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   227: new net/minecraft/resources/ResourceLocation
    //   230: dup
    //   231: ldc 'forge:no_curse_power'
    //   233: invokespecial <init> : (Ljava/lang/String;)V
    //   236: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   239: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   242: ifne -> 252
    //   245: aload_0
    //   246: instanceof net/mcreator/jujutsucraft/entity/ZeninMakiEntity
    //   249: ifeq -> 254
    //   252: dconst_0
    //   253: dreturn
    //   254: aload_0
    //   255: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaEntity
    //   258: ifne -> 282
    //   261: aload_0
    //   262: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaCullingGameEntity
    //   265: ifne -> 282
    //   268: aload_0
    //   269: instanceof net/mcreator/jujutsucraft/entity/RikaEntity
    //   272: ifne -> 282
    //   275: aload_0
    //   276: instanceof net/mcreator/jujutsucraft/entity/Rika2Entity
    //   279: ifeq -> 286
    //   282: ldc2_w 3.0
    //   285: dreturn
    //   286: aload_0
    //   287: instanceof net/mcreator/jujutsucraft/entity/RozetsuEntity
    //   290: ifne -> 328
    //   293: aload_0
    //   294: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiEntity
    //   297: ifne -> 328
    //   300: aload_0
    //   301: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiVessel2Entity
    //   304: ifne -> 328
    //   307: aload_0
    //   308: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiVesselEntity
    //   311: ifne -> 328
    //   314: aload_0
    //   315: instanceof net/mcreator/jujutsucraft/entity/JogoEntity
    //   318: ifne -> 328
    //   321: aload_0
    //   322: instanceof net/mcreator/jujutsucraft/entity/MahitoEntity
    //   325: ifeq -> 332
    //   328: ldc2_w 5.0
    //   331: dreturn
    //   332: dconst_1
    //   333: dreturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #27	-> 0
    //   #28	-> 4
    //   #29	-> 6
    //   #30	-> 8
    //   #31	-> 10
    //   #32	-> 47
    //   #34	-> 51
    //   #35	-> 81
    //   #37	-> 85
    //   #38	-> 92
    //   #39	-> 95
    //   #40	-> 102
    //   #42	-> 119
    //   #43	-> 125
    //   #44	-> 131
    //   #45	-> 143
    //   #47	-> 145
    //   #48	-> 161
    //   #50	-> 165
    //   #51	-> 213
    //   #53	-> 217
    //   #54	-> 220
    //   #55	-> 252
    //   #57	-> 254
    //   #58	-> 282
    //   #60	-> 286
    //   #62	-> 328
    //   #65	-> 332
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   23	17	5	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   64	21	5	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   95	122	5	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   0	334	0	entity	Lnet/minecraft/world/entity/Entity;
    //   8	326	1	T1	D
    //   10	324	3	T2	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ReturnEnergyColorProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */