package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class SwordOkkotsuYutaToolInInventoryTickProcedure {
  public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aload_2
    //   6: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   9: ldc 'Used'
    //   11: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   14: ifeq -> 162
    //   17: aload_1
    //   18: instanceof net/minecraft/world/entity/LivingEntity
    //   21: ifeq -> 45
    //   24: aload_1
    //   25: checkcast net/minecraft/world/entity/LivingEntity
    //   28: astore_3
    //   29: aload_3
    //   30: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   33: invokevirtual get : ()Ljava/lang/Object;
    //   36: checkcast net/minecraft/world/effect/MobEffect
    //   39: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   42: ifne -> 162
    //   45: aload_1
    //   46: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   49: ldc 'skill'
    //   51: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   54: dconst_0
    //   55: dcmpl
    //   56: ifne -> 162
    //   59: aload_2
    //   60: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   63: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.COPIED_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   66: invokevirtual get : ()Ljava/lang/Object;
    //   69: if_acmpne -> 132
    //   72: aload_2
    //   73: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   76: ldc 'Used'
    //   78: iconst_0
    //   79: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   82: aload_1
    //   83: instanceof net/minecraft/world/entity/LivingEntity
    //   86: ifeq -> 124
    //   89: aload_1
    //   90: checkcast net/minecraft/world/entity/LivingEntity
    //   93: astore #4
    //   95: aload #4
    //   97: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   100: invokevirtual get : ()Ljava/lang/Object;
    //   103: checkcast net/minecraft/world/effect/MobEffect
    //   106: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   109: ifeq -> 124
    //   112: aload_1
    //   113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   116: ldc 'Failed'
    //   118: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   121: ifeq -> 162
    //   124: aload_2
    //   125: iconst_1
    //   126: invokevirtual m_41774_ : (I)V
    //   129: goto -> 162
    //   132: aload_2
    //   133: astore #4
    //   135: aload #4
    //   137: sipush #9999
    //   140: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   143: aconst_null
    //   144: invokevirtual m_220157_ : (ILnet/minecraft/util/RandomSource;Lnet/minecraft/server/level/ServerPlayer;)Z
    //   147: ifeq -> 162
    //   150: aload #4
    //   152: iconst_1
    //   153: invokevirtual m_41774_ : (I)V
    //   156: aload #4
    //   158: iconst_0
    //   159: invokevirtual m_41721_ : (I)V
    //   162: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 4
    //   #16	-> 5
    //   #17	-> 17
    //   #18	-> 59
    //   #19	-> 72
    //   #20	-> 82
    //   #21	-> 124
    //   #25	-> 132
    //   #26	-> 135
    //   #27	-> 150
    //   #28	-> 156
    //   #34	-> 162
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   29	16	3	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   95	29	4	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   135	27	4	_ist	Lnet/minecraft/world/item/ItemStack;
    //   0	163	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	163	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	163	2	itemstack	Lnet/minecraft/world/item/ItemStack;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SwordOkkotsuYutaToolInInventoryTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */