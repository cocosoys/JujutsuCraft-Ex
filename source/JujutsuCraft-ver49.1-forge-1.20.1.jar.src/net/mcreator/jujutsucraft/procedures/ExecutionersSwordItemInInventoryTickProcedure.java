package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class ExecutionersSwordItemInInventoryTickProcedure {
  public static void execute(LevelAccessor world, ItemStack itemstack) {
    // Byte code:
    //   0: ldc ''
    //   2: astore_2
    //   3: aconst_null
    //   4: astore_3
    //   5: aload_1
    //   6: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   9: ldc 'OWNER_UUID'
    //   11: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   14: astore_2
    //   15: aload_2
    //   16: invokevirtual isEmpty : ()Z
    //   19: ifne -> 146
    //   22: aload_0
    //   23: aload_2
    //   24: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   27: astore_3
    //   28: aload_3
    //   29: instanceof net/minecraft/world/entity/LivingEntity
    //   32: ifeq -> 135
    //   35: aload_3
    //   36: instanceof net/minecraft/world/entity/LivingEntity
    //   39: ifeq -> 120
    //   42: aload_3
    //   43: checkcast net/minecraft/world/entity/LivingEntity
    //   46: astore #4
    //   48: aload #4
    //   50: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   53: invokevirtual get : ()Ljava/lang/Object;
    //   56: checkcast net/minecraft/world/effect/MobEffect
    //   59: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   62: ifeq -> 120
    //   65: aload_3
    //   66: instanceof net/minecraft/world/entity/player/Player
    //   69: ifeq -> 93
    //   72: aload_3
    //   73: checkcast net/minecraft/world/entity/player/Player
    //   76: astore #5
    //   78: aload #5
    //   80: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   83: aload_1
    //   84: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   87: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   90: ifne -> 120
    //   93: aload_3
    //   94: instanceof net/minecraft/world/entity/player/Player
    //   97: ifeq -> 120
    //   100: aload_3
    //   101: checkcast net/minecraft/world/entity/player/Player
    //   104: astore #6
    //   106: aload #6
    //   108: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   111: aload_1
    //   112: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   115: bipush #10
    //   117: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   120: aload_3
    //   121: invokevirtual m_6084_ : ()Z
    //   124: ifne -> 146
    //   127: aload_1
    //   128: iconst_1
    //   129: invokevirtual m_41774_ : (I)V
    //   132: goto -> 146
    //   135: aload_1
    //   136: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   139: ldc 'OWNER_UUID'
    //   141: ldc ''
    //   143: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   146: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #13	-> 0
    //   #14	-> 3
    //   #15	-> 5
    //   #16	-> 15
    //   #17	-> 22
    //   #18	-> 28
    //   #19	-> 35
    //   #20	-> 65
    //   #21	-> 93
    //   #22	-> 106
    //   #25	-> 120
    //   #26	-> 127
    //   #29	-> 135
    //   #32	-> 146
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   78	15	5	_plrCldCheck6	Lnet/minecraft/world/entity/player/Player;
    //   106	14	6	_player	Lnet/minecraft/world/entity/player/Player;
    //   48	72	4	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   0	147	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	147	1	itemstack	Lnet/minecraft/world/item/ItemStack;
    //   3	144	2	STR1	Ljava/lang/String;
    //   5	142	3	ENTITY_A	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ExecutionersSwordItemInInventoryTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */