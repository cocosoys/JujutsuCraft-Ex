package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueFlowingRedScaleProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: aload #7
    //   14: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   17: ldc 'cnt1'
    //   19: aload #7
    //   21: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   24: ldc 'cnt1'
    //   26: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   29: dconst_1
    //   30: dadd
    //   31: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   34: aload #7
    //   36: instanceof net/minecraft/world/entity/LivingEntity
    //   39: ifeq -> 70
    //   42: aload #7
    //   44: checkcast net/minecraft/world/entity/LivingEntity
    //   47: astore #13
    //   49: aload #13
    //   51: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   54: invokevirtual get : ()Ljava/lang/Object;
    //   57: checkcast net/minecraft/world/effect/MobEffect
    //   60: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   63: ifeq -> 70
    //   66: iconst_m1
    //   67: goto -> 113
    //   70: aload #7
    //   72: instanceof net/minecraft/world/entity/LivingEntity
    //   75: ifeq -> 110
    //   78: aload #7
    //   80: checkcast net/minecraft/world/entity/LivingEntity
    //   83: astore #12
    //   85: aload #12
    //   87: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   90: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   93: ifeq -> 110
    //   96: aload #12
    //   98: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   101: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   104: invokevirtual m_19564_ : ()I
    //   107: goto -> 111
    //   110: iconst_0
    //   111: iconst_1
    //   112: iadd
    //   113: i2d
    //   114: dstore #10
    //   116: dload #10
    //   118: dconst_0
    //   119: dcmpl
    //   120: iflt -> 327
    //   123: aload #7
    //   125: instanceof net/minecraft/world/entity/LivingEntity
    //   128: ifeq -> 179
    //   131: aload #7
    //   133: checkcast net/minecraft/world/entity/LivingEntity
    //   136: astore #12
    //   138: aload #12
    //   140: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   143: invokevirtual m_5776_ : ()Z
    //   146: ifne -> 179
    //   149: aload #12
    //   151: new net/minecraft/world/effect/MobEffectInstance
    //   154: dup
    //   155: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   158: invokevirtual get : ()Ljava/lang/Object;
    //   161: checkcast net/minecraft/world/effect/MobEffect
    //   164: ldc 2147483647
    //   166: dload #10
    //   168: invokestatic round : (D)J
    //   171: l2i
    //   172: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   175: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   178: pop
    //   179: aload #7
    //   181: instanceof net/minecraft/world/entity/player/Player
    //   184: ifeq -> 227
    //   187: aload #7
    //   189: checkcast net/minecraft/world/entity/player/Player
    //   192: astore #12
    //   194: aload #12
    //   196: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   199: invokevirtual m_5776_ : ()Z
    //   202: ifne -> 227
    //   205: aload #12
    //   207: ldc 'jujutsu.technique.choso5'
    //   209: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   212: invokevirtual getString : ()Ljava/lang/String;
    //   215: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   220: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   223: iconst_0
    //   224: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   227: aload_0
    //   228: instanceof net/minecraft/world/level/Level
    //   231: ifeq -> 324
    //   234: aload_0
    //   235: checkcast net/minecraft/world/level/Level
    //   238: astore #12
    //   240: aload #12
    //   242: invokevirtual m_5776_ : ()Z
    //   245: ifne -> 289
    //   248: aload #12
    //   250: aconst_null
    //   251: dload_1
    //   252: dload_3
    //   253: dload #5
    //   255: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   258: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   261: new net/minecraft/resources/ResourceLocation
    //   264: dup
    //   265: ldc 'entity.blaze.ambient'
    //   267: invokespecial <init> : (Ljava/lang/String;)V
    //   270: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   275: checkcast net/minecraft/sounds/SoundEvent
    //   278: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   281: fconst_1
    //   282: fconst_1
    //   283: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   286: goto -> 324
    //   289: aload #12
    //   291: dload_1
    //   292: dload_3
    //   293: dload #5
    //   295: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   298: new net/minecraft/resources/ResourceLocation
    //   301: dup
    //   302: ldc 'entity.blaze.ambient'
    //   304: invokespecial <init> : (Ljava/lang/String;)V
    //   307: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   312: checkcast net/minecraft/sounds/SoundEvent
    //   315: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   318: fconst_1
    //   319: fconst_1
    //   320: iconst_0
    //   321: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   324: goto -> 405
    //   327: aload #7
    //   329: instanceof net/minecraft/world/entity/LivingEntity
    //   332: ifeq -> 357
    //   335: aload #7
    //   337: checkcast net/minecraft/world/entity/LivingEntity
    //   340: astore #12
    //   342: aload #12
    //   344: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   347: invokevirtual get : ()Ljava/lang/Object;
    //   350: checkcast net/minecraft/world/effect/MobEffect
    //   353: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   356: pop
    //   357: aload #7
    //   359: instanceof net/minecraft/world/entity/player/Player
    //   362: ifeq -> 405
    //   365: aload #7
    //   367: checkcast net/minecraft/world/entity/player/Player
    //   370: astore #12
    //   372: aload #12
    //   374: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   377: invokevirtual m_5776_ : ()Z
    //   380: ifne -> 405
    //   383: aload #12
    //   385: ldc 'jujutsu.technique.choso5'
    //   387: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   390: invokevirtual getString : ()Ljava/lang/String;
    //   393: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   398: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   401: iconst_0
    //   402: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   405: aload #7
    //   407: astore #12
    //   409: aload #12
    //   411: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   414: invokevirtual m_5776_ : ()Z
    //   417: ifne -> 511
    //   420: aload #12
    //   422: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   425: ifnull -> 511
    //   428: aload #12
    //   430: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   433: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   436: new net/minecraft/commands/CommandSourceStack
    //   439: dup
    //   440: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   443: aload #12
    //   445: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   448: aload #12
    //   450: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   453: aload #12
    //   455: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   458: instanceof net/minecraft/server/level/ServerLevel
    //   461: ifeq -> 475
    //   464: aload #12
    //   466: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   469: checkcast net/minecraft/server/level/ServerLevel
    //   472: goto -> 476
    //   475: aconst_null
    //   476: iconst_4
    //   477: aload #12
    //   479: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   482: invokeinterface getString : ()Ljava/lang/String;
    //   487: aload #12
    //   489: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   492: aload #12
    //   494: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   497: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   500: aload #12
    //   502: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   505: ldc 'playsound ui.button.click master @s'
    //   507: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   510: pop
    //   511: iconst_1
    //   512: istore #12
    //   514: aload #7
    //   516: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   519: aconst_null
    //   520: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   523: iload #12
    //   525: aload #7
    //   527: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   532: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   535: aload_0
    //   536: dload_1
    //   537: dload_3
    //   538: dload #5
    //   540: aload #7
    //   542: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   545: aload #7
    //   547: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   550: ldc_w 'skill'
    //   553: dconst_0
    //   554: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   557: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #25	-> 0
    //   #26	-> 5
    //   #27	-> 6
    //   #28	-> 9
    //   #29	-> 12
    //   #30	-> 34
    //   #31	-> 66
    //   #32	-> 70
    //   #33	-> 116
    //   #34	-> 123
    //   #35	-> 149
    //   #36	-> 179
    //   #37	-> 205
    //   #38	-> 227
    //   #39	-> 240
    //   #40	-> 248
    //   #42	-> 289
    //   #46	-> 327
    //   #47	-> 342
    //   #48	-> 357
    //   #49	-> 383
    //   #52	-> 405
    //   #53	-> 409
    //   #54	-> 428
    //   #55	-> 479
    //   #54	-> 507
    //   #59	-> 511
    //   #60	-> 514
    //   #65	-> 535
    //   #66	-> 545
    //   #67	-> 557
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   49	21	13	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   85	25	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   138	41	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   194	33	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   240	84	12	_level	Lnet/minecraft/world/level/Level;
    //   342	15	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   372	33	12	_player	Lnet/minecraft/world/entity/player/Player;
    //   409	102	12	_ent	Lnet/minecraft/world/entity/Entity;
    //   514	21	12	_setval	Z
    //   0	558	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	558	1	x	D
    //   0	558	3	y	D
    //   0	558	5	z	D
    //   0	558	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	549	8	timer	D
    //   12	546	10	strength	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueFlowingRedScaleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */