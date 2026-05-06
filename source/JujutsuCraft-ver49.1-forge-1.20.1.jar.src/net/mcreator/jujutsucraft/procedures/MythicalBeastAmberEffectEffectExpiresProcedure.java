package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class MythicalBeastAmberEffectEffectExpiresProcedure {
  public static void execute(LevelAccessor world, Entity entity, double amplifier) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore #4
    //   8: dload_2
    //   9: dconst_1
    //   10: dadd
    //   11: dstore #4
    //   13: dload #4
    //   15: dconst_0
    //   16: dcmpl
    //   17: ifle -> 105
    //   20: aload_1
    //   21: instanceof net/minecraft/world/entity/LivingEntity
    //   24: ifeq -> 105
    //   27: aload_1
    //   28: checkcast net/minecraft/world/entity/LivingEntity
    //   31: astore #6
    //   33: aload #6
    //   35: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   38: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   41: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   44: ifeq -> 105
    //   47: aload #6
    //   49: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   52: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   55: aload_1
    //   56: instanceof net/minecraft/world/entity/LivingEntity
    //   59: ifeq -> 96
    //   62: aload_1
    //   63: checkcast net/minecraft/world/entity/LivingEntity
    //   66: astore #7
    //   68: aload #7
    //   70: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   73: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   76: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   79: ifeq -> 96
    //   82: aload #7
    //   84: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   87: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   90: invokevirtual m_22115_ : ()D
    //   93: goto -> 97
    //   96: dconst_0
    //   97: dload #4
    //   99: dconst_1
    //   100: dmul
    //   101: dsub
    //   102: invokevirtual m_22100_ : (D)V
    //   105: iconst_1
    //   106: aload_1
    //   107: aload_0
    //   108: <illegal opcode> run : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/level/LevelAccessor;)Ljava/lang/Runnable;
    //   113: invokestatic queueServerWork : (ILjava/lang/Runnable;)V
    //   116: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #19	-> 0
    //   #20	-> 4
    //   #21	-> 5
    //   #22	-> 8
    //   #23	-> 13
    //   #24	-> 20
    //   #25	-> 47
    //   #26	-> 55
    //   #25	-> 102
    //   #28	-> 105
    //   #49	-> 116
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   68	28	7	_livingEntity0	Lnet/minecraft/world/entity/LivingEntity;
    //   33	72	6	_livingEntity1	Lnet/minecraft/world/entity/LivingEntity;
    //   0	117	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	117	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	117	2	amplifier	D
    //   8	109	4	num_level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\MythicalBeastAmberEffectEffectExpiresProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */