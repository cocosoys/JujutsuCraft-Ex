package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class DeathPaintingBloodEffectStartedappliedProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, double amplifier) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #10
    //   9: dload #8
    //   11: dstore #10
    //   13: dload #10
    //   15: dconst_0
    //   16: dcmpl
    //   17: ifle -> 201
    //   20: aload #7
    //   22: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   25: aconst_null
    //   26: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   29: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   32: dup
    //   33: invokespecial <init> : ()V
    //   36: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   39: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   42: getfield PlayerCurseTechnique : D
    //   45: ldc2_w 10.0
    //   48: dcmpl
    //   49: ifeq -> 110
    //   52: aload #7
    //   54: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   57: aconst_null
    //   58: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   61: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   64: dup
    //   65: invokespecial <init> : ()V
    //   68: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   71: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   74: getfield PlayerCurseTechnique2 : D
    //   77: ldc2_w 10.0
    //   80: dcmpl
    //   81: ifeq -> 110
    //   84: aload #7
    //   86: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   89: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   92: new net/minecraft/resources/ResourceLocation
    //   95: dup
    //   96: ldc 'jujutsucraft:death_painting'
    //   98: invokespecial <init> : (Ljava/lang/String;)V
    //   101: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   104: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   107: ifeq -> 201
    //   110: aload #7
    //   112: instanceof net/minecraft/world/entity/LivingEntity
    //   115: ifeq -> 201
    //   118: aload #7
    //   120: checkcast net/minecraft/world/entity/LivingEntity
    //   123: astore #12
    //   125: aload #12
    //   127: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   130: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   133: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   136: ifeq -> 201
    //   139: aload #12
    //   141: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   144: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   147: aload #7
    //   149: instanceof net/minecraft/world/entity/LivingEntity
    //   152: ifeq -> 190
    //   155: aload #7
    //   157: checkcast net/minecraft/world/entity/LivingEntity
    //   160: astore #13
    //   162: aload #13
    //   164: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   167: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   170: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   173: ifeq -> 190
    //   176: aload #13
    //   178: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   181: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   184: invokevirtual m_22115_ : ()D
    //   187: goto -> 191
    //   190: dconst_0
    //   191: dload #10
    //   193: ldc2_w 0.6
    //   196: dmul
    //   197: dadd
    //   198: invokevirtual m_22100_ : (D)V
    //   201: aload #7
    //   203: instanceof net/minecraft/world/entity/player/Player
    //   206: ifeq -> 243
    //   209: iconst_1
    //   210: istore #12
    //   212: aload #7
    //   214: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   217: aconst_null
    //   218: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   221: iload #12
    //   223: aload #7
    //   225: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   230: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   233: aload_0
    //   234: dload_1
    //   235: dload_3
    //   236: dload #5
    //   238: aload #7
    //   240: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   243: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 5
    //   #18	-> 6
    //   #19	-> 9
    //   #20	-> 13
    //   #21	-> 20
    //   #22	-> 58
    //   #23	-> 86
    //   #24	-> 110
    //   #25	-> 139
    //   #26	-> 147
    //   #25	-> 198
    //   #29	-> 201
    //   #31	-> 209
    //   #32	-> 212
    //   #37	-> 233
    //   #39	-> 243
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   162	28	13	_livingEntity1	Lnet/minecraft/world/entity/LivingEntity;
    //   125	76	12	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   212	21	12	_setval	Z
    //   0	244	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	244	1	x	D
    //   0	244	3	y	D
    //   0	244	5	z	D
    //   0	244	7	entity	Lnet/minecraft/world/entity/Entity;
    //   0	244	8	amplifier	D
    //   9	235	10	num_level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DeathPaintingBloodEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */