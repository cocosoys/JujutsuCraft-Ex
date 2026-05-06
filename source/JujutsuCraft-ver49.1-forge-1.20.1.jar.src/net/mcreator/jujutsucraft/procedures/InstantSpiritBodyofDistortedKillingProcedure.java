package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class InstantSpiritBodyofDistortedKillingProcedure {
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
    //   18: ldc ''
    //   20: astore #16
    //   22: aload #7
    //   24: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   27: ldc 'cnt1'
    //   29: aload #7
    //   31: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   34: ldc 'cnt1'
    //   36: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   39: dconst_1
    //   40: dadd
    //   41: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   44: aload #7
    //   46: invokevirtual m_20185_ : ()D
    //   49: dstore #8
    //   51: aload #7
    //   53: invokevirtual m_20186_ : ()D
    //   56: aload #7
    //   58: invokevirtual m_20206_ : ()F
    //   61: f2d
    //   62: ldc2_w 0.5
    //   65: dmul
    //   66: dadd
    //   67: dstore #10
    //   69: aload #7
    //   71: invokevirtual m_20189_ : ()D
    //   74: dstore #12
    //   76: aload_0
    //   77: instanceof net/minecraft/server/level/ServerLevel
    //   80: ifeq -> 115
    //   83: aload_0
    //   84: checkcast net/minecraft/server/level/ServerLevel
    //   87: astore #17
    //   89: aload #17
    //   91: getstatic net/minecraft/core/particles/ParticleTypes.f_123746_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   94: dload_1
    //   95: dload_3
    //   96: dload #5
    //   98: iconst_4
    //   99: ldc2_w 0.5
    //   102: ldc2_w 0.5
    //   105: ldc2_w 0.5
    //   108: ldc2_w 0.1
    //   111: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   114: pop
    //   115: aload #7
    //   117: instanceof net/minecraft/world/entity/LivingEntity
    //   120: ifeq -> 162
    //   123: aload #7
    //   125: checkcast net/minecraft/world/entity/LivingEntity
    //   128: astore #17
    //   130: aload #17
    //   132: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   135: invokevirtual m_5776_ : ()Z
    //   138: ifne -> 162
    //   141: aload #17
    //   143: new net/minecraft/world/effect/MobEffectInstance
    //   146: dup
    //   147: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   150: iconst_5
    //   151: bipush #20
    //   153: iconst_0
    //   154: iconst_0
    //   155: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   158: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   161: pop
    //   162: aload #7
    //   164: instanceof net/minecraft/world/entity/LivingEntity
    //   167: ifeq -> 256
    //   170: aload #7
    //   172: checkcast net/minecraft/world/entity/LivingEntity
    //   175: astore #17
    //   177: aload #17
    //   179: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   182: invokevirtual m_5776_ : ()Z
    //   185: ifne -> 256
    //   188: aload #17
    //   190: new net/minecraft/world/effect/MobEffectInstance
    //   193: dup
    //   194: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   197: invokevirtual get : ()Ljava/lang/Object;
    //   200: checkcast net/minecraft/world/effect/MobEffect
    //   203: sipush #3600
    //   206: aload #7
    //   208: instanceof net/minecraft/world/entity/LivingEntity
    //   211: ifeq -> 246
    //   214: aload #7
    //   216: checkcast net/minecraft/world/entity/LivingEntity
    //   219: astore #18
    //   221: aload #18
    //   223: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   226: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   229: ifeq -> 246
    //   232: aload #18
    //   234: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   237: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   240: invokevirtual m_19564_ : ()I
    //   243: goto -> 247
    //   246: iconst_0
    //   247: iconst_1
    //   248: iconst_1
    //   249: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   252: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   255: pop
    //   256: iconst_1
    //   257: istore #17
    //   259: aload #7
    //   261: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   264: aconst_null
    //   265: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   268: iload #17
    //   270: aload #7
    //   272: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   277: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   280: aload_0
    //   281: dload_1
    //   282: dload_3
    //   283: dload #5
    //   285: aload #7
    //   287: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   290: aload #7
    //   292: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   295: ldc 'skill'
    //   297: dconst_0
    //   298: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   301: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 5
    //   #18	-> 6
    //   #19	-> 9
    //   #20	-> 12
    //   #21	-> 15
    //   #22	-> 18
    //   #23	-> 22
    //   #24	-> 44
    //   #25	-> 51
    //   #26	-> 69
    //   #27	-> 76
    //   #28	-> 89
    //   #29	-> 115
    //   #30	-> 141
    //   #31	-> 162
    //   #32	-> 188
    //   #33	-> 206
    //   #32	-> 252
    //   #35	-> 256
    //   #36	-> 259
    //   #41	-> 280
    //   #42	-> 290
    //   #43	-> 301
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   89	26	17	_level	Lnet/minecraft/server/level/ServerLevel;
    //   130	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   221	25	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   177	79	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   259	21	17	_setval	Z
    //   0	302	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	302	1	x	D
    //   0	302	3	y	D
    //   0	302	5	z	D
    //   0	302	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	293	8	x_pos	D
    //   12	290	10	y_pos	D
    //   15	287	12	z_pos	D
    //   18	284	14	power	D
    //   22	280	16	STR1	Ljava/lang/String;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\InstantSpiritBodyofDistortedKillingProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */