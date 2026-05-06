package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class HakariKinjiEntityIsHurtProcedure {
  public static void execute(Entity entity, Entity sourceentity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnull -> 8
    //   4: aload_1
    //   5: ifnonnull -> 9
    //   8: return
    //   9: aload_1
    //   10: instanceof net/minecraft/world/entity/LivingEntity
    //   13: ifeq -> 194
    //   16: aload_0
    //   17: instanceof net/minecraft/world/entity/LivingEntity
    //   20: ifeq -> 38
    //   23: aload_0
    //   24: checkcast net/minecraft/world/entity/LivingEntity
    //   27: astore_2
    //   28: aload_2
    //   29: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   32: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   35: goto -> 41
    //   38: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   41: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   44: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CLOTHES_HAKARI_KINJI_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
    //   47: invokevirtual get : ()Ljava/lang/Object;
    //   50: if_acmpne -> 194
    //   53: aload_0
    //   54: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   57: ldc 'cnt_target'
    //   59: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   62: ldc2_w 1200.0
    //   65: dcmpl
    //   66: ifgt -> 123
    //   69: aload_0
    //   70: instanceof net/minecraft/world/entity/LivingEntity
    //   73: ifeq -> 88
    //   76: aload_0
    //   77: checkcast net/minecraft/world/entity/LivingEntity
    //   80: astore_3
    //   81: aload_3
    //   82: invokevirtual m_21223_ : ()F
    //   85: goto -> 90
    //   88: ldc -1.0
    //   90: f2d
    //   91: aload_0
    //   92: instanceof net/minecraft/world/entity/LivingEntity
    //   95: ifeq -> 112
    //   98: aload_0
    //   99: checkcast net/minecraft/world/entity/LivingEntity
    //   102: astore #4
    //   104: aload #4
    //   106: invokevirtual m_21233_ : ()F
    //   109: goto -> 114
    //   112: ldc -1.0
    //   114: f2d
    //   115: ldc2_w 0.5
    //   118: dmul
    //   119: dcmpg
    //   120: ifgt -> 194
    //   123: aload_0
    //   124: astore #5
    //   126: aload #5
    //   128: instanceof net/minecraft/world/entity/player/Player
    //   131: ifeq -> 168
    //   134: aload #5
    //   136: checkcast net/minecraft/world/entity/player/Player
    //   139: astore #6
    //   141: aload #6
    //   143: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   146: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   149: iconst_2
    //   150: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   153: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   156: pop
    //   157: aload #6
    //   159: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   162: invokevirtual m_6596_ : ()V
    //   165: goto -> 194
    //   168: aload #5
    //   170: instanceof net/minecraft/world/entity/LivingEntity
    //   173: ifeq -> 194
    //   176: aload #5
    //   178: checkcast net/minecraft/world/entity/LivingEntity
    //   181: astore #7
    //   183: aload #7
    //   185: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   188: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   191: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   194: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #13	-> 0
    //   #14	-> 8
    //   #15	-> 9
    //   #16	-> 16
    //   #17	-> 53
    //   #19	-> 123
    //   #20	-> 126
    //   #21	-> 141
    //   #22	-> 157
    //   #23	-> 168
    //   #24	-> 183
    //   #30	-> 194
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   28	10	2	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   81	7	3	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   104	8	4	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   141	27	6	_player	Lnet/minecraft/world/entity/player/Player;
    //   183	11	7	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   126	68	5	_entity	Lnet/minecraft/world/entity/Entity;
    //   0	195	0	entity	Lnet/minecraft/world/entity/Entity;
    //   0	195	1	sourceentity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HakariKinjiEntityIsHurtProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */