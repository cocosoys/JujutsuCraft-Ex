package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class CooldownTimeEffectStartedappliedProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_1
    //   7: iconst_0
    //   8: istore_3
    //   9: aload_0
    //   10: instanceof net/minecraft/world/entity/LivingEntity
    //   13: ifeq -> 60
    //   16: aload_0
    //   17: checkcast net/minecraft/world/entity/LivingEntity
    //   20: astore #4
    //   22: aload #4
    //   24: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   27: invokevirtual get : ()Ljava/lang/Object;
    //   30: checkcast net/minecraft/world/effect/MobEffect
    //   33: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   36: ifeq -> 60
    //   39: aload #4
    //   41: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   44: invokevirtual get : ()Ljava/lang/Object;
    //   47: checkcast net/minecraft/world/effect/MobEffect
    //   50: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   53: invokevirtual m_19557_ : ()I
    //   56: i2d
    //   57: goto -> 61
    //   60: dconst_0
    //   61: dstore_1
    //   62: aload_0
    //   63: instanceof net/minecraft/world/entity/player/Player
    //   66: ifeq -> 88
    //   69: aload_0
    //   70: checkcast net/minecraft/world/entity/player/Player
    //   73: astore #4
    //   75: aload #4
    //   77: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   80: getstatic net/minecraft/world/item/Items.f_42524_ : Lnet/minecraft/world/item/Item;
    //   83: dload_1
    //   84: d2i
    //   85: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   88: aload_0
    //   89: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   92: ldc 'COOLDOWN_TICKS'
    //   94: aload_0
    //   95: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   98: ldc 'COOLDOWN_TICKS'
    //   100: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   103: dload_1
    //   104: invokestatic round : (D)J
    //   107: l2d
    //   108: invokestatic max : (DD)D
    //   111: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   114: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 4
    //   #14	-> 5
    //   #15	-> 7
    //   #16	-> 9
    //   #17	-> 62
    //   #18	-> 75
    //   #19	-> 88
    //   #20	-> 114
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   22	38	4	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   75	13	4	_player	Lnet/minecraft/world/entity/player/Player;
    //   0	115	0	entity	Lnet/minecraft/world/entity/Entity;
    //   7	108	1	StartTimer	D
    //   9	106	3	number	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CooldownTimeEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */