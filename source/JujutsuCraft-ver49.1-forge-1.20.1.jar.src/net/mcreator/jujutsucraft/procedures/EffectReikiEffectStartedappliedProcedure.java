package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class EffectReikiEffectStartedappliedProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   8: astore_1
    //   9: dconst_0
    //   10: dstore_2
    //   11: aload_0
    //   12: instanceof net/minecraft/world/entity/LivingEntity
    //   15: ifeq -> 95
    //   18: aload_0
    //   19: checkcast net/minecraft/world/entity/LivingEntity
    //   22: astore #4
    //   24: aload #4
    //   26: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   29: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   32: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   35: ifeq -> 95
    //   38: aload #4
    //   40: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   43: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   46: aload_0
    //   47: instanceof net/minecraft/world/entity/LivingEntity
    //   50: ifeq -> 87
    //   53: aload_0
    //   54: checkcast net/minecraft/world/entity/LivingEntity
    //   57: astore #5
    //   59: aload #5
    //   61: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   64: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   67: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   70: ifeq -> 87
    //   73: aload #5
    //   75: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22285_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   78: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   81: invokevirtual m_22115_ : ()D
    //   84: goto -> 88
    //   87: dconst_0
    //   88: ldc2_w 5.0
    //   91: dadd
    //   92: invokevirtual m_22100_ : (D)V
    //   95: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #10	-> 0
    //   #11	-> 4
    //   #12	-> 5
    //   #13	-> 9
    //   #14	-> 11
    //   #15	-> 38
    //   #16	-> 46
    //   #17	-> 95
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   59	28	5	_livingEntity0	Lnet/minecraft/world/entity/LivingEntity;
    //   24	71	4	_livingEntity1	Lnet/minecraft/world/entity/LivingEntity;
    //   0	96	0	entity	Lnet/minecraft/world/entity/Entity;
    //   9	87	1	item_a	Lnet/minecraft/world/item/ItemStack;
    //   11	85	2	num_level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectReikiEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */