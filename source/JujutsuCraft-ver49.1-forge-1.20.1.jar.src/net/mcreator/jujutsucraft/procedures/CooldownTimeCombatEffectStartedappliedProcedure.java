package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class CooldownTimeCombatEffectStartedappliedProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_1
    //   7: aload_0
    //   8: instanceof net/minecraft/world/entity/LivingEntity
    //   11: ifeq -> 55
    //   14: aload_0
    //   15: checkcast net/minecraft/world/entity/LivingEntity
    //   18: astore_3
    //   19: aload_3
    //   20: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   23: invokevirtual get : ()Ljava/lang/Object;
    //   26: checkcast net/minecraft/world/effect/MobEffect
    //   29: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   32: ifeq -> 55
    //   35: aload_3
    //   36: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   39: invokevirtual get : ()Ljava/lang/Object;
    //   42: checkcast net/minecraft/world/effect/MobEffect
    //   45: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   48: invokevirtual m_19557_ : ()I
    //   51: i2d
    //   52: goto -> 56
    //   55: dconst_0
    //   56: dstore_1
    //   57: aload_0
    //   58: instanceof net/minecraft/world/entity/player/Player
    //   61: ifeq -> 81
    //   64: aload_0
    //   65: checkcast net/minecraft/world/entity/player/Player
    //   68: astore_3
    //   69: aload_3
    //   70: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   73: getstatic net/minecraft/world/item/Items.f_42524_ : Lnet/minecraft/world/item/Item;
    //   76: dload_1
    //   77: d2i
    //   78: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   81: aload_0
    //   82: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   85: ldc 'COOLDOWN_TICKS'
    //   87: aload_0
    //   88: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   91: ldc 'COOLDOWN_TICKS'
    //   93: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   96: dload_1
    //   97: invokestatic round : (D)J
    //   100: l2d
    //   101: invokestatic max : (DD)D
    //   104: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   107: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 4
    //   #14	-> 5
    //   #15	-> 7
    //   #16	-> 57
    //   #17	-> 69
    //   #18	-> 81
    //   #19	-> 107
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   19	36	3	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   69	12	3	_player	Lnet/minecraft/world/entity/player/Player;
    //   0	108	0	entity	Lnet/minecraft/world/entity/Entity;
    //   7	101	1	StartTimer	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CooldownTimeCombatEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */