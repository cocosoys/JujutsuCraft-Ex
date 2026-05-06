package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SukunaEffectEffectStartedappliedProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aload #7
    //   8: instanceof net/minecraft/world/entity/player/Player
    //   11: ifeq -> 438
    //   14: aload #7
    //   16: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   19: ldc 'JujutsuSorcerer'
    //   21: iconst_0
    //   22: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   25: aload #7
    //   27: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   30: ldc 'CursedSpirit'
    //   32: iconst_0
    //   33: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   36: aload #7
    //   38: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   41: ldc 'CurseUser'
    //   43: iconst_1
    //   44: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   47: aload #7
    //   49: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   52: ldc 'FlagSukuna'
    //   54: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   57: ifne -> 352
    //   60: aload #7
    //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   65: ldc 'FlagSukuna'
    //   67: iconst_1
    //   68: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   71: aload_0
    //   72: instanceof net/minecraft/world/level/Level
    //   75: ifeq -> 168
    //   78: aload_0
    //   79: checkcast net/minecraft/world/level/Level
    //   82: astore #8
    //   84: aload #8
    //   86: invokevirtual m_5776_ : ()Z
    //   89: ifne -> 133
    //   92: aload #8
    //   94: aconst_null
    //   95: dload_1
    //   96: dload_3
    //   97: dload #5
    //   99: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   102: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   105: new net/minecraft/resources/ResourceLocation
    //   108: dup
    //   109: ldc 'jujutsucraft:devil_laugh'
    //   111: invokespecial <init> : (Ljava/lang/String;)V
    //   114: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   119: checkcast net/minecraft/sounds/SoundEvent
    //   122: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   125: fconst_1
    //   126: fconst_2
    //   127: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   130: goto -> 168
    //   133: aload #8
    //   135: dload_1
    //   136: dload_3
    //   137: dload #5
    //   139: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   142: new net/minecraft/resources/ResourceLocation
    //   145: dup
    //   146: ldc 'jujutsucraft:devil_laugh'
    //   148: invokespecial <init> : (Ljava/lang/String;)V
    //   151: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   156: checkcast net/minecraft/sounds/SoundEvent
    //   159: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   162: fconst_1
    //   163: fconst_2
    //   164: iconst_0
    //   165: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   168: aload #7
    //   170: instanceof net/minecraft/world/entity/LivingEntity
    //   173: ifeq -> 215
    //   176: aload #7
    //   178: checkcast net/minecraft/world/entity/LivingEntity
    //   181: astore #8
    //   183: aload #8
    //   185: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   188: invokevirtual m_5776_ : ()Z
    //   191: ifne -> 215
    //   194: aload #8
    //   196: new net/minecraft/world/effect/MobEffectInstance
    //   199: dup
    //   200: getstatic net/minecraft/world/effect/MobEffects.f_19610_ : Lnet/minecraft/world/effect/MobEffect;
    //   203: bipush #40
    //   205: iconst_0
    //   206: iconst_0
    //   207: iconst_0
    //   208: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   211: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   214: pop
    //   215: aload #7
    //   217: instanceof net/minecraft/world/entity/LivingEntity
    //   220: ifeq -> 241
    //   223: aload #7
    //   225: checkcast net/minecraft/world/entity/LivingEntity
    //   228: astore #8
    //   230: aload #8
    //   232: invokevirtual m_6336_ : ()Lnet/minecraft/world/entity/MobType;
    //   235: getstatic net/minecraft/world/entity/MobType.f_21641_ : Lnet/minecraft/world/entity/MobType;
    //   238: if_acmpeq -> 289
    //   241: aload #7
    //   243: instanceof net/minecraft/world/entity/LivingEntity
    //   246: ifeq -> 289
    //   249: aload #7
    //   251: checkcast net/minecraft/world/entity/LivingEntity
    //   254: astore #9
    //   256: aload #9
    //   258: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   261: invokevirtual m_5776_ : ()Z
    //   264: ifne -> 289
    //   267: aload #9
    //   269: new net/minecraft/world/effect/MobEffectInstance
    //   272: dup
    //   273: getstatic net/minecraft/world/effect/MobEffects.f_19605_ : Lnet/minecraft/world/effect/MobEffect;
    //   276: bipush #60
    //   278: bipush #60
    //   280: iconst_0
    //   281: iconst_0
    //   282: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   285: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   288: pop
    //   289: aload #7
    //   291: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   294: aconst_null
    //   295: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   298: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   301: dup
    //   302: invokespecial <init> : ()V
    //   305: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   308: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   311: getfield PlayerCursePowerChange : D
    //   314: ldc2_w 1000.0
    //   317: aload #7
    //   319: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   322: dconst_1
    //   323: dadd
    //   324: dmul
    //   325: dadd
    //   326: dstore #8
    //   328: aload #7
    //   330: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   333: aconst_null
    //   334: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   337: dload #8
    //   339: aload #7
    //   341: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   346: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   349: goto -> 404
    //   352: aload #7
    //   354: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   357: aconst_null
    //   358: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   361: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   364: dup
    //   365: invokespecial <init> : ()V
    //   368: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   371: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   374: getfield PlayerCursePowerChange : D
    //   377: ldc2_w 1000.0
    //   380: dadd
    //   381: dstore #8
    //   383: aload #7
    //   385: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   388: aconst_null
    //   389: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   392: dload #8
    //   394: aload #7
    //   396: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   401: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   404: aload #7
    //   406: instanceof net/minecraft/world/entity/LivingEntity
    //   409: ifeq -> 428
    //   412: aload #7
    //   414: checkcast net/minecraft/world/entity/LivingEntity
    //   417: astore #8
    //   419: aload #8
    //   421: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   424: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   427: pop
    //   428: aload_0
    //   429: dload_1
    //   430: dload_3
    //   431: dload #5
    //   433: aload #7
    //   435: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   438: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 5
    //   #23	-> 6
    //   #24	-> 14
    //   #25	-> 25
    //   #26	-> 36
    //   #27	-> 47
    //   #28	-> 60
    //   #29	-> 71
    //   #30	-> 84
    //   #31	-> 92
    //   #33	-> 133
    //   #36	-> 168
    //   #37	-> 194
    //   #38	-> 215
    //   #39	-> 241
    //   #40	-> 267
    //   #43	-> 289
    //   #44	-> 319
    //   #45	-> 328
    //   #49	-> 349
    //   #52	-> 352
    //   #53	-> 383
    //   #59	-> 404
    //   #60	-> 419
    //   #61	-> 428
    //   #63	-> 438
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   84	84	8	_level	Lnet/minecraft/world/level/Level;
    //   183	32	8	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   230	11	8	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   256	33	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   328	21	8	_setval	D
    //   383	21	8	_setval	D
    //   419	9	8	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	439	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	439	1	x	D
    //   0	439	3	y	D
    //   0	439	5	z	D
    //   0	439	7	entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SukunaEffectEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */