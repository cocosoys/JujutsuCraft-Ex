package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class EffectReikiEffectExpiresProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aload_0
    //   6: instanceof net/minecraft/world/entity/LivingEntity
    //   9: ifeq -> 83
    //   12: aload_0
    //   13: checkcast net/minecraft/world/entity/LivingEntity
    //   16: astore_1
    //   17: aload_1
    //   18: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   21: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   24: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   27: ifeq -> 83
    //   30: aload_1
    //   31: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   34: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   37: aload_0
    //   38: instanceof net/minecraft/world/entity/LivingEntity
    //   41: ifeq -> 75
    //   44: aload_0
    //   45: checkcast net/minecraft/world/entity/LivingEntity
    //   48: astore_2
    //   49: aload_2
    //   50: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   53: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   56: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   59: ifeq -> 75
    //   62: aload_2
    //   63: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   66: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   69: invokevirtual m_22115_ : ()D
    //   72: goto -> 76
    //   75: dconst_0
    //   76: ldc2_w 5.0
    //   79: dsub
    //   80: invokevirtual m_22100_ : (D)V
    //   83: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #9	-> 0
    //   #10	-> 4
    //   #11	-> 5
    //   #12	-> 30
    //   #13	-> 37
    //   #14	-> 83
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   49	26	2	_livingEntity0	Lnet/minecraft/world/entity/LivingEntity;
    //   17	66	1	_livingEntity1	Lnet/minecraft/world/entity/LivingEntity;
    //   0	84	0	entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectReikiEffectExpiresProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */