package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class StunEffectExpiresProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aload_1
    //   6: invokevirtual m_6084_ : ()Z
    //   9: ifeq -> 187
    //   12: aload_1
    //   13: instanceof net/minecraft/world/entity/LivingEntity
    //   16: ifeq -> 40
    //   19: aload_1
    //   20: checkcast net/minecraft/world/entity/LivingEntity
    //   23: astore_2
    //   24: aload_2
    //   25: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   28: invokevirtual get : ()Ljava/lang/Object;
    //   31: checkcast net/minecraft/world/effect/MobEffect
    //   34: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   37: ifne -> 187
    //   40: aload_1
    //   41: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   44: ldc 'skill'
    //   46: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   49: dconst_0
    //   50: dcmpl
    //   51: ifeq -> 70
    //   54: aload_1
    //   55: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   58: ldc 'skill'
    //   60: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   63: ldc2_w -1000.0
    //   66: dcmpl
    //   67: ifne -> 187
    //   70: aload_1
    //   71: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   74: ldc 'skill'
    //   76: dconst_0
    //   77: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   80: aload_1
    //   81: instanceof net/minecraft/world/entity/LivingEntity
    //   84: ifeq -> 130
    //   87: aload_1
    //   88: checkcast net/minecraft/world/entity/LivingEntity
    //   91: astore_3
    //   92: aload_3
    //   93: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   96: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   99: invokevirtual get : ()Ljava/lang/Object;
    //   102: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   105: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   108: ifeq -> 130
    //   111: aload_3
    //   112: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   115: invokevirtual get : ()Ljava/lang/Object;
    //   118: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   121: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   124: ldc2_w -49.0
    //   127: invokevirtual m_22100_ : (D)V
    //   130: aload_1
    //   131: instanceof net/minecraft/world/entity/LivingEntity
    //   134: ifeq -> 178
    //   137: aload_1
    //   138: checkcast net/minecraft/world/entity/LivingEntity
    //   141: astore_3
    //   142: aload_3
    //   143: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   146: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   149: invokevirtual get : ()Ljava/lang/Object;
    //   152: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   155: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   158: ifeq -> 178
    //   161: aload_3
    //   162: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   165: invokevirtual get : ()Ljava/lang/Object;
    //   168: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   171: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   174: dconst_1
    //   175: invokevirtual m_22100_ : (D)V
    //   178: aload_0
    //   179: aload_1
    //   180: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   183: aload_1
    //   184: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   187: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 4
    //   #14	-> 5
    //   #15	-> 12
    //   #16	-> 40
    //   #17	-> 70
    //   #18	-> 80
    //   #19	-> 111
    //   #20	-> 130
    //   #21	-> 161
    //   #22	-> 178
    //   #23	-> 183
    //   #27	-> 187
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   24	16	2	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   92	38	3	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
    //   142	36	3	_livingEntity6	Lnet/minecraft/world/entity/LivingEntity;
    //   0	188	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	188	1	entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\StunEffectExpiresProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */