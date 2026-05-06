package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;

public class BulletBallCanUseRangedItemProcedure {
  public static void execute(Entity entity, ItemStack itemstack) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aload_0
    //   6: instanceof net/minecraft/world/entity/LivingEntity
    //   9: ifeq -> 33
    //   12: aload_0
    //   13: checkcast net/minecraft/world/entity/LivingEntity
    //   16: astore_2
    //   17: aload_2
    //   18: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   21: invokevirtual get : ()Ljava/lang/Object;
    //   24: checkcast net/minecraft/world/effect/MobEffect
    //   27: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   30: ifne -> 87
    //   33: aload_0
    //   34: instanceof net/minecraft/world/entity/LivingEntity
    //   37: ifeq -> 113
    //   40: aload_0
    //   41: checkcast net/minecraft/world/entity/LivingEntity
    //   44: astore_3
    //   45: aload_3
    //   46: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   49: invokevirtual get : ()Ljava/lang/Object;
    //   52: checkcast net/minecraft/world/effect/MobEffect
    //   55: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   58: ifeq -> 113
    //   61: aload_0
    //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   65: ldc 'Failed'
    //   67: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   70: ifne -> 87
    //   73: aload_0
    //   74: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   77: ldc 'Reserve'
    //   79: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   82: dconst_0
    //   83: dcmpl
    //   84: ifeq -> 113
    //   87: aload_0
    //   88: instanceof net/minecraft/world/entity/player/Player
    //   91: ifeq -> 113
    //   94: aload_0
    //   95: checkcast net/minecraft/world/entity/player/Player
    //   98: astore #4
    //   100: aload #4
    //   102: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   105: aload_1
    //   106: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   109: iconst_5
    //   110: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   113: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 4
    //   #14	-> 5
    //   #15	-> 40
    //   #16	-> 87
    //   #17	-> 100
    //   #19	-> 113
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   17	16	2	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   45	42	3	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   100	13	4	_player	Lnet/minecraft/world/entity/player/Player;
    //   0	114	0	entity	Lnet/minecraft/world/entity/Entity;
    //   0	114	1	itemstack	Lnet/minecraft/world/item/ItemStack;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletBallCanUseRangedItemProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */