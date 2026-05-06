package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class EffectReikiOnEffectActiveTickProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   12: astore #4
    //   14: dconst_0
    //   15: dstore #5
    //   17: dconst_0
    //   18: dstore #7
    //   20: dconst_0
    //   21: dstore #9
    //   23: dconst_0
    //   24: dstore #11
    //   26: dconst_0
    //   27: dstore #13
    //   29: dconst_0
    //   30: dstore #15
    //   32: dconst_0
    //   33: dstore #17
    //   35: dconst_0
    //   36: dstore #19
    //   38: dconst_0
    //   39: dstore #21
    //   41: dconst_0
    //   42: dstore #23
    //   44: dconst_0
    //   45: dstore #25
    //   47: aload_1
    //   48: invokevirtual m_6084_ : ()Z
    //   51: ifeq -> 294
    //   54: aload_1
    //   55: instanceof net/minecraft/world/entity/LivingEntity
    //   58: ifeq -> 84
    //   61: aload_1
    //   62: checkcast net/minecraft/world/entity/LivingEntity
    //   65: astore #27
    //   67: aload #27
    //   69: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   72: invokevirtual get : ()Ljava/lang/Object;
    //   75: checkcast net/minecraft/world/effect/MobEffect
    //   78: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   81: ifne -> 114
    //   84: aload_1
    //   85: instanceof net/minecraft/world/entity/LivingEntity
    //   88: ifeq -> 145
    //   91: aload_1
    //   92: checkcast net/minecraft/world/entity/LivingEntity
    //   95: astore #28
    //   97: aload #28
    //   99: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   102: invokevirtual get : ()Ljava/lang/Object;
    //   105: checkcast net/minecraft/world/effect/MobEffect
    //   108: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   111: ifeq -> 145
    //   114: aload_1
    //   115: instanceof net/minecraft/world/entity/LivingEntity
    //   118: ifeq -> 142
    //   121: aload_1
    //   122: checkcast net/minecraft/world/entity/LivingEntity
    //   125: astore #29
    //   127: aload #29
    //   129: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.EFFECT_REIKI : Lnet/minecraftforge/registries/RegistryObject;
    //   132: invokevirtual get : ()Ljava/lang/Object;
    //   135: checkcast net/minecraft/world/effect/MobEffect
    //   138: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   141: pop
    //   142: goto -> 322
    //   145: aload_1
    //   146: instanceof net/minecraft/world/entity/LivingEntity
    //   149: ifeq -> 175
    //   152: aload_1
    //   153: checkcast net/minecraft/world/entity/LivingEntity
    //   156: astore #29
    //   158: aload #29
    //   160: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   163: invokevirtual get : ()Ljava/lang/Object;
    //   166: checkcast net/minecraft/world/effect/MobEffect
    //   169: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   172: ifne -> 219
    //   175: aload_1
    //   176: instanceof net/minecraft/world/entity/LivingEntity
    //   179: ifeq -> 219
    //   182: aload_1
    //   183: checkcast net/minecraft/world/entity/LivingEntity
    //   186: astore #30
    //   188: aload #30
    //   190: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   193: invokevirtual m_5776_ : ()Z
    //   196: ifne -> 219
    //   199: aload #30
    //   201: new net/minecraft/world/effect/MobEffectInstance
    //   204: dup
    //   205: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   208: iconst_2
    //   209: iconst_2
    //   210: iconst_0
    //   211: iconst_0
    //   212: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   215: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   218: pop
    //   219: aload_0
    //   220: instanceof net/minecraft/server/level/ServerLevel
    //   223: ifeq -> 291
    //   226: aload_0
    //   227: checkcast net/minecraft/server/level/ServerLevel
    //   230: astore #29
    //   232: aload #29
    //   234: getstatic net/minecraft/core/particles/ParticleTypes.f_123772_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   237: aload_1
    //   238: invokevirtual m_20185_ : ()D
    //   241: aload_1
    //   242: invokevirtual m_20186_ : ()D
    //   245: aload_1
    //   246: invokevirtual m_20189_ : ()D
    //   249: aload_1
    //   250: invokevirtual m_20206_ : ()F
    //   253: aload_1
    //   254: invokevirtual m_20205_ : ()F
    //   257: fadd
    //   258: f2i
    //   259: aload_1
    //   260: invokevirtual m_20205_ : ()F
    //   263: f2d
    //   264: ldc2_w 0.25
    //   267: dmul
    //   268: aload_1
    //   269: invokevirtual m_20206_ : ()F
    //   272: f2d
    //   273: ldc2_w 0.05
    //   276: dmul
    //   277: aload_1
    //   278: invokevirtual m_20205_ : ()F
    //   281: f2d
    //   282: ldc2_w 0.25
    //   285: dmul
    //   286: dconst_0
    //   287: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   290: pop
    //   291: goto -> 322
    //   294: aload_1
    //   295: instanceof net/minecraft/world/entity/LivingEntity
    //   298: ifeq -> 322
    //   301: aload_1
    //   302: checkcast net/minecraft/world/entity/LivingEntity
    //   305: astore #27
    //   307: aload #27
    //   309: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.EFFECT_REIKI : Lnet/minecraftforge/registries/RegistryObject;
    //   312: invokevirtual get : ()Ljava/lang/Object;
    //   315: checkcast net/minecraft/world/effect/MobEffect
    //   318: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   321: pop
    //   322: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 4
    //   #19	-> 5
    //   #20	-> 7
    //   #21	-> 9
    //   #22	-> 14
    //   #23	-> 17
    //   #24	-> 20
    //   #25	-> 23
    //   #26	-> 26
    //   #27	-> 29
    //   #28	-> 32
    //   #29	-> 35
    //   #30	-> 38
    //   #31	-> 41
    //   #32	-> 44
    //   #33	-> 47
    //   #34	-> 54
    //   #35	-> 114
    //   #36	-> 127
    //   #38	-> 145
    //   #39	-> 175
    //   #40	-> 199
    //   #42	-> 219
    //   #43	-> 232
    //   #44	-> 278
    //   #43	-> 287
    //   #47	-> 294
    //   #48	-> 307
    //   #50	-> 322
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   67	17	27	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   97	17	28	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   127	15	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   158	17	29	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   188	31	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   232	59	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   307	15	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	323	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	323	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	316	2	Player	Z
    //   9	314	3	kashimo	Z
    //   14	309	4	item_a	Lnet/minecraft/world/item/ItemStack;
    //   17	306	5	amount	D
    //   20	303	7	x_pos	D
    //   23	300	9	tick	D
    //   26	297	11	z_pos	D
    //   29	294	13	yaw	D
    //   32	291	15	yaw_fix	D
    //   35	288	17	loop_num	D
    //   38	285	19	width	D
    //   41	282	21	pitch	D
    //   44	279	23	y_pos	D
    //   47	276	25	height	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectReikiOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */