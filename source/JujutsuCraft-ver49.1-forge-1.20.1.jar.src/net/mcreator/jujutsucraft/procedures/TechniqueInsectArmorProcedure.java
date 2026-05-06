package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueInsectArmorProcedure {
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
    //   22: aload_0
    //   23: instanceof net/minecraft/server/level/ServerLevel
    //   26: ifeq -> 61
    //   29: aload_0
    //   30: checkcast net/minecraft/server/level/ServerLevel
    //   33: astore #17
    //   35: aload #17
    //   37: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   40: dload_1
    //   41: dload_3
    //   42: dload #5
    //   44: iconst_4
    //   45: ldc2_w 0.5
    //   48: ldc2_w 0.5
    //   51: ldc2_w 0.5
    //   54: ldc2_w 0.1
    //   57: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   60: pop
    //   61: aload #7
    //   63: instanceof net/minecraft/world/entity/LivingEntity
    //   66: ifeq -> 126
    //   69: aload #7
    //   71: checkcast net/minecraft/world/entity/LivingEntity
    //   74: astore #17
    //   76: aload #17
    //   78: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   81: invokevirtual get : ()Ljava/lang/Object;
    //   84: checkcast net/minecraft/world/effect/MobEffect
    //   87: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   90: ifeq -> 126
    //   93: aload #7
    //   95: instanceof net/minecraft/world/entity/LivingEntity
    //   98: ifeq -> 123
    //   101: aload #7
    //   103: checkcast net/minecraft/world/entity/LivingEntity
    //   106: astore #18
    //   108: aload #18
    //   110: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INSECT_ARMOR_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   113: invokevirtual get : ()Ljava/lang/Object;
    //   116: checkcast net/minecraft/world/effect/MobEffect
    //   119: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   122: pop
    //   123: goto -> 327
    //   126: aload #7
    //   128: instanceof net/minecraft/world/entity/LivingEntity
    //   131: ifeq -> 173
    //   134: aload #7
    //   136: checkcast net/minecraft/world/entity/LivingEntity
    //   139: astore #18
    //   141: aload #18
    //   143: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   146: invokevirtual m_5776_ : ()Z
    //   149: ifne -> 173
    //   152: aload #18
    //   154: new net/minecraft/world/effect/MobEffectInstance
    //   157: dup
    //   158: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   161: iconst_5
    //   162: bipush #20
    //   164: iconst_0
    //   165: iconst_0
    //   166: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   169: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   172: pop
    //   173: aload #7
    //   175: astore #18
    //   177: aload #18
    //   179: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   182: invokevirtual m_5776_ : ()Z
    //   185: ifne -> 327
    //   188: aload #18
    //   190: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   193: ifnull -> 327
    //   196: aload #18
    //   198: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   201: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   204: new net/minecraft/commands/CommandSourceStack
    //   207: dup
    //   208: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   211: aload #18
    //   213: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   216: aload #18
    //   218: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   221: aload #18
    //   223: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   226: instanceof net/minecraft/server/level/ServerLevel
    //   229: ifeq -> 243
    //   232: aload #18
    //   234: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   237: checkcast net/minecraft/server/level/ServerLevel
    //   240: goto -> 244
    //   243: aconst_null
    //   244: iconst_4
    //   245: aload #18
    //   247: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   250: invokeinterface getString : ()Ljava/lang/String;
    //   255: aload #18
    //   257: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   260: aload #18
    //   262: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   265: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   268: aload #18
    //   270: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   273: aload #7
    //   275: instanceof net/minecraft/world/entity/LivingEntity
    //   278: ifeq -> 314
    //   281: aload #7
    //   283: checkcast net/minecraft/world/entity/LivingEntity
    //   286: astore #19
    //   288: aload #19
    //   290: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   293: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   296: ifeq -> 314
    //   299: aload #19
    //   301: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   304: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   307: invokevirtual m_19564_ : ()I
    //   310: i2f
    //   311: goto -> 315
    //   314: fconst_0
    //   315: invokestatic round : (F)I
    //   318: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   323: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   326: pop
    //   327: iconst_1
    //   328: istore #17
    //   330: aload #7
    //   332: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   335: aconst_null
    //   336: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   339: iload #17
    //   341: aload #7
    //   343: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   348: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   351: aload_0
    //   352: dload_1
    //   353: dload_3
    //   354: dload #5
    //   356: aload #7
    //   358: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   361: aload #7
    //   363: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   366: ldc 'skill'
    //   368: dconst_0
    //   369: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   372: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 5
    //   #20	-> 6
    //   #21	-> 9
    //   #22	-> 12
    //   #23	-> 15
    //   #24	-> 18
    //   #25	-> 22
    //   #26	-> 35
    //   #27	-> 61
    //   #28	-> 93
    //   #29	-> 108
    //   #31	-> 126
    //   #32	-> 152
    //   #34	-> 173
    //   #35	-> 177
    //   #36	-> 196
    //   #37	-> 213
    //   #38	-> 262
    //   #40	-> 273
    //   #36	-> 323
    //   #45	-> 327
    //   #46	-> 330
    //   #51	-> 351
    //   #52	-> 361
    //   #53	-> 372
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   35	26	17	_level	Lnet/minecraft/server/level/ServerLevel;
    //   108	15	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   76	50	17	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   141	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   288	26	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   177	150	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   330	21	17	_setval	Z
    //   0	373	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	373	1	x	D
    //   0	373	3	y	D
    //   0	373	5	z	D
    //   0	373	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	364	8	x_pos	D
    //   12	361	10	y_pos	D
    //   15	358	12	z_pos	D
    //   18	355	14	power	D
    //   22	351	16	STR1	Ljava/lang/String;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueInsectArmorProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */