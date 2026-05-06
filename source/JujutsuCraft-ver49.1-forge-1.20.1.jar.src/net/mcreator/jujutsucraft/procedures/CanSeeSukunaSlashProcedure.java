package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class CanSeeSukunaSlashProcedure {
  public static boolean execute(LevelAccessor world, Entity entity, Entity player) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 8
    //   4: aload_2
    //   5: ifnonnull -> 10
    //   8: iconst_0
    //   9: ireturn
    //   10: aload_0
    //   11: aload_1
    //   12: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   15: ldc 'OWNER_UUID'
    //   17: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   20: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   23: aload_2
    //   24: if_acmpne -> 29
    //   27: iconst_1
    //   28: ireturn
    //   29: aload_2
    //   30: instanceof net/minecraft/world/entity/LivingEntity
    //   33: ifeq -> 51
    //   36: aload_2
    //   37: checkcast net/minecraft/world/entity/LivingEntity
    //   40: astore_3
    //   41: aload_3
    //   42: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   45: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   48: goto -> 54
    //   51: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   54: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   57: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   60: invokevirtual get : ()Ljava/lang/Object;
    //   63: if_acmpeq -> 105
    //   66: aload_2
    //   67: instanceof net/minecraft/world/entity/LivingEntity
    //   70: ifeq -> 90
    //   73: aload_2
    //   74: checkcast net/minecraft/world/entity/LivingEntity
    //   77: astore #4
    //   79: aload #4
    //   81: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   84: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   87: goto -> 93
    //   90: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   93: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   96: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   99: invokevirtual get : ()Ljava/lang/Object;
    //   102: if_acmpne -> 211
    //   105: aload_2
    //   106: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   109: aconst_null
    //   110: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   113: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   116: dup
    //   117: invokespecial <init> : ()V
    //   120: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   123: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   126: getfield PlayerCurseTechnique : D
    //   129: ldc2_w 16.0
    //   132: dcmpl
    //   133: ifeq -> 167
    //   136: aload_2
    //   137: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   140: aconst_null
    //   141: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   144: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   147: dup
    //   148: invokespecial <init> : ()V
    //   151: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   154: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   157: getfield PlayerCurseTechnique2 : D
    //   160: ldc2_w 16.0
    //   163: dcmpl
    //   164: ifne -> 211
    //   167: aload_2
    //   168: instanceof net/minecraft/world/entity/LivingEntity
    //   171: ifeq -> 191
    //   174: aload_2
    //   175: checkcast net/minecraft/world/entity/LivingEntity
    //   178: astore #5
    //   180: aload #5
    //   182: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   185: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   188: goto -> 194
    //   191: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   194: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   197: ldc 'skill105'
    //   199: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   202: ldc2_w 100.0
    //   205: dcmpl
    //   206: iflt -> 211
    //   209: iconst_1
    //   210: ireturn
    //   211: aload_2
    //   212: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   215: aconst_null
    //   216: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   219: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   222: dup
    //   223: invokespecial <init> : ()V
    //   226: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   229: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   232: getfield PlayerCurseTechnique : D
    //   235: dconst_1
    //   236: dcmpl
    //   237: ifeq -> 269
    //   240: aload_2
    //   241: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   244: aconst_null
    //   245: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   248: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   251: dup
    //   252: invokespecial <init> : ()V
    //   255: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   258: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   261: getfield PlayerCurseTechnique2 : D
    //   264: dconst_1
    //   265: dcmpl
    //   266: ifne -> 271
    //   269: iconst_1
    //   270: ireturn
    //   271: aload_2
    //   272: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   275: aconst_null
    //   276: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   279: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   282: dup
    //   283: invokespecial <init> : ()V
    //   286: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   289: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   292: getfield PlayerCursePowerMAX : D
    //   295: dconst_0
    //   296: dcmpl
    //   297: ifne -> 302
    //   300: iconst_1
    //   301: ireturn
    //   302: iconst_0
    //   303: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 8
    //   #16	-> 10
    //   #17	-> 27
    //   #19	-> 29
    //   #20	-> 66
    //   #21	-> 105
    //   #22	-> 141
    //   #23	-> 167
    //   #24	-> 209
    //   #28	-> 211
    //   #29	-> 245
    //   #30	-> 269
    //   #32	-> 271
    //   #33	-> 300
    //   #35	-> 302
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   41	10	3	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   79	11	4	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   180	11	5	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   0	304	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	304	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	304	2	player	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CanSeeSukunaSlashProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */