package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class DeathPaintingBloodEffectExpiresProcedure {
  public static void execute(Entity entity, double amplifier) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_3
    //   7: dload_1
    //   8: dstore_3
    //   9: dload_3
    //   10: dconst_0
    //   11: dcmpl
    //   12: ifle -> 188
    //   15: aload_0
    //   16: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   19: aconst_null
    //   20: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   23: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   26: dup
    //   27: invokespecial <init> : ()V
    //   30: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   33: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   36: getfield PlayerCurseTechnique : D
    //   39: ldc2_w 10.0
    //   42: dcmpl
    //   43: ifeq -> 102
    //   46: aload_0
    //   47: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   50: aconst_null
    //   51: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   54: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   57: dup
    //   58: invokespecial <init> : ()V
    //   61: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   64: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   67: getfield PlayerCurseTechnique2 : D
    //   70: ldc2_w 10.0
    //   73: dcmpl
    //   74: ifeq -> 102
    //   77: aload_0
    //   78: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   81: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   84: new net/minecraft/resources/ResourceLocation
    //   87: dup
    //   88: ldc 'jujutsucraft:death_painting'
    //   90: invokespecial <init> : (Ljava/lang/String;)V
    //   93: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   96: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   99: ifeq -> 188
    //   102: aload_0
    //   103: instanceof net/minecraft/world/entity/LivingEntity
    //   106: ifeq -> 188
    //   109: aload_0
    //   110: checkcast net/minecraft/world/entity/LivingEntity
    //   113: astore #5
    //   115: aload #5
    //   117: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   120: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   123: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   126: ifeq -> 188
    //   129: aload #5
    //   131: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   134: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   137: aload_0
    //   138: instanceof net/minecraft/world/entity/LivingEntity
    //   141: ifeq -> 178
    //   144: aload_0
    //   145: checkcast net/minecraft/world/entity/LivingEntity
    //   148: astore #6
    //   150: aload #6
    //   152: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   155: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   158: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   161: ifeq -> 178
    //   164: aload #6
    //   166: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   169: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   172: invokevirtual m_22115_ : ()D
    //   175: goto -> 179
    //   178: dconst_0
    //   179: dload_3
    //   180: ldc2_w 0.6
    //   183: dmul
    //   184: dsub
    //   185: invokevirtual m_22100_ : (D)V
    //   188: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 4
    //   #16	-> 5
    //   #17	-> 7
    //   #18	-> 9
    //   #19	-> 15
    //   #20	-> 51
    //   #21	-> 78
    //   #22	-> 102
    //   #23	-> 129
    //   #24	-> 137
    //   #23	-> 185
    //   #27	-> 188
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   150	28	6	_livingEntity1	Lnet/minecraft/world/entity/LivingEntity;
    //   115	73	5	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   0	189	0	entity	Lnet/minecraft/world/entity/Entity;
    //   0	189	1	amplifier	D
    //   7	182	3	num_level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DeathPaintingBloodEffectExpiresProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */