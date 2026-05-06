package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class StunEffectStartedappliedProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, double amplifier) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #10
    //   9: dconst_0
    //   10: dstore #12
    //   12: dload #8
    //   14: dstore #10
    //   16: dload #10
    //   18: dconst_0
    //   19: dcmpl
    //   20: ifle -> 139
    //   23: aload #7
    //   25: instanceof net/minecraft/world/entity/LivingEntity
    //   28: ifeq -> 53
    //   31: aload #7
    //   33: checkcast net/minecraft/world/entity/LivingEntity
    //   36: astore #14
    //   38: aload #14
    //   40: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   43: invokevirtual get : ()Ljava/lang/Object;
    //   46: checkcast net/minecraft/world/effect/MobEffect
    //   49: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   52: pop
    //   53: aload #7
    //   55: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   58: ldc 'skill'
    //   60: dconst_1
    //   61: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   64: aload #7
    //   66: instanceof net/minecraft/world/entity/LivingEntity
    //   69: ifeq -> 129
    //   72: aload #7
    //   74: checkcast net/minecraft/world/entity/LivingEntity
    //   77: astore #14
    //   79: aload #14
    //   81: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   84: invokevirtual get : ()Ljava/lang/Object;
    //   87: checkcast net/minecraft/world/effect/MobEffect
    //   90: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   93: ifeq -> 129
    //   96: aload #7
    //   98: instanceof net/minecraft/world/entity/LivingEntity
    //   101: ifeq -> 126
    //   104: aload #7
    //   106: checkcast net/minecraft/world/entity/LivingEntity
    //   109: astore #15
    //   111: aload #15
    //   113: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   116: invokevirtual get : ()Ljava/lang/Object;
    //   119: checkcast net/minecraft/world/effect/MobEffect
    //   122: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   125: pop
    //   126: goto -> 139
    //   129: aload_0
    //   130: dload_1
    //   131: dload_3
    //   132: dload #5
    //   134: aload #7
    //   136: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   139: aload #7
    //   141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   144: ldc 'skill'
    //   146: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   149: dstore #12
    //   151: dload #12
    //   153: dconst_0
    //   154: dcmpl
    //   155: ifeq -> 167
    //   158: dload #12
    //   160: ldc2_w -900.0
    //   163: dcmpg
    //   164: ifgt -> 281
    //   167: aload #7
    //   169: instanceof net/minecraft/world/entity/LivingEntity
    //   172: ifeq -> 222
    //   175: aload #7
    //   177: checkcast net/minecraft/world/entity/LivingEntity
    //   180: astore #14
    //   182: aload #14
    //   184: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   187: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   190: invokevirtual get : ()Ljava/lang/Object;
    //   193: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   196: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   199: ifeq -> 222
    //   202: aload #14
    //   204: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   207: invokevirtual get : ()Ljava/lang/Object;
    //   210: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   213: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   216: ldc2_w -2.0
    //   219: invokevirtual m_22100_ : (D)V
    //   222: aload #7
    //   224: instanceof net/minecraft/world/entity/LivingEntity
    //   227: ifeq -> 275
    //   230: aload #7
    //   232: checkcast net/minecraft/world/entity/LivingEntity
    //   235: astore #14
    //   237: aload #14
    //   239: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   242: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   245: invokevirtual get : ()Ljava/lang/Object;
    //   248: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   251: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   254: ifeq -> 275
    //   257: aload #14
    //   259: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   262: invokevirtual get : ()Ljava/lang/Object;
    //   265: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   268: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   271: dconst_0
    //   272: invokevirtual m_22100_ : (D)V
    //   275: aload_0
    //   276: aload #7
    //   278: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   281: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 5
    //   #14	-> 6
    //   #15	-> 9
    //   #16	-> 12
    //   #17	-> 16
    //   #18	-> 23
    //   #19	-> 38
    //   #20	-> 53
    //   #21	-> 64
    //   #22	-> 96
    //   #23	-> 111
    //   #25	-> 129
    //   #28	-> 139
    //   #29	-> 151
    //   #30	-> 167
    //   #31	-> 202
    //   #32	-> 222
    //   #33	-> 257
    //   #34	-> 275
    //   #36	-> 281
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   38	15	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   111	15	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   79	50	14	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   182	40	14	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
    //   237	38	14	_livingEntity6	Lnet/minecraft/world/entity/LivingEntity;
    //   0	282	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	282	1	x	D
    //   0	282	3	y	D
    //   0	282	5	z	D
    //   0	282	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	282	8	amplifier	D
    //   9	273	10	e_level	D
    //   12	270	12	skill	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\StunEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */