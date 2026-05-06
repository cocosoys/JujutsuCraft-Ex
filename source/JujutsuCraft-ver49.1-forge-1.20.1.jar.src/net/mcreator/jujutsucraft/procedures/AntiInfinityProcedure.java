package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class AntiInfinityProcedure {
  public static boolean execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 6
    //   4: iconst_0
    //   5: ireturn
    //   6: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   9: astore_1
    //   10: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   13: astore_2
    //   14: aload_0
    //   15: instanceof net/minecraft/world/entity/LivingEntity
    //   18: ifeq -> 44
    //   21: aload_0
    //   22: checkcast net/minecraft/world/entity/LivingEntity
    //   25: astore_3
    //   26: aload_3
    //   27: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   30: invokevirtual get : ()Ljava/lang/Object;
    //   33: checkcast net/minecraft/world/effect/MobEffect
    //   36: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   39: ifeq -> 44
    //   42: iconst_1
    //   43: ireturn
    //   44: aload_0
    //   45: instanceof net/minecraft/world/entity/LivingEntity
    //   48: ifeq -> 74
    //   51: aload_0
    //   52: checkcast net/minecraft/world/entity/LivingEntity
    //   55: astore_3
    //   56: aload_3
    //   57: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   60: invokevirtual get : ()Ljava/lang/Object;
    //   63: checkcast net/minecraft/world/effect/MobEffect
    //   66: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   69: ifeq -> 74
    //   72: iconst_1
    //   73: ireturn
    //   74: aload_0
    //   75: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   78: ldc 'effectConfirm'
    //   80: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   83: ldc2_w 3.0
    //   86: dcmpl
    //   87: ifeq -> 106
    //   90: aload_0
    //   91: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   94: ldc 'effectConfirm'
    //   96: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   99: ldc2_w 4.0
    //   102: dcmpl
    //   103: ifne -> 108
    //   106: iconst_1
    //   107: ireturn
    //   108: aload_0
    //   109: instanceof net/minecraft/world/entity/LivingEntity
    //   112: ifeq -> 127
    //   115: aload_0
    //   116: checkcast net/minecraft/world/entity/LivingEntity
    //   119: astore_3
    //   120: aload_3
    //   121: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   124: goto -> 130
    //   127: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   130: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   133: astore_1
    //   134: aload_0
    //   135: instanceof net/minecraft/world/entity/LivingEntity
    //   138: ifeq -> 156
    //   141: aload_0
    //   142: checkcast net/minecraft/world/entity/LivingEntity
    //   145: astore_3
    //   146: aload_3
    //   147: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   150: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   153: goto -> 159
    //   156: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   159: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   162: astore_2
    //   163: aload_1
    //   164: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   167: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   170: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   173: if_acmpeq -> 204
    //   176: aload_1
    //   177: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   180: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INVERTED_SPEAR_OF_HEAVEN : Lnet/minecraftforge/registries/RegistryObject;
    //   183: invokevirtual get : ()Ljava/lang/Object;
    //   186: if_acmpeq -> 202
    //   189: aload_1
    //   190: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   193: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BLACK_ROPE : Lnet/minecraftforge/registries/RegistryObject;
    //   196: invokevirtual get : ()Ljava/lang/Object;
    //   199: if_acmpne -> 204
    //   202: iconst_1
    //   203: ireturn
    //   204: aload_0
    //   205: instanceof net/minecraft/world/entity/player/Player
    //   208: ifeq -> 237
    //   211: aload_0
    //   212: instanceof net/minecraft/world/entity/player/Player
    //   215: ifeq -> 237
    //   218: aload_0
    //   219: checkcast net/minecraft/world/entity/player/Player
    //   222: astore_3
    //   223: aload_3
    //   224: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   227: aload_2
    //   228: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   231: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   234: ifne -> 367
    //   237: aload_2
    //   238: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   241: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   244: invokevirtual get : ()Ljava/lang/Object;
    //   247: if_acmpeq -> 263
    //   250: aload_2
    //   251: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   254: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   257: invokevirtual get : ()Ljava/lang/Object;
    //   260: if_acmpne -> 367
    //   263: aload_0
    //   264: instanceof net/minecraft/world/entity/player/Player
    //   267: ifeq -> 335
    //   270: aload_0
    //   271: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   274: aconst_null
    //   275: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   278: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   281: dup
    //   282: invokespecial <init> : ()V
    //   285: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   288: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   291: getfield PlayerCurseTechnique : D
    //   294: ldc2_w 16.0
    //   297: dcmpl
    //   298: ifeq -> 349
    //   301: aload_0
    //   302: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   305: aconst_null
    //   306: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   309: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   312: dup
    //   313: invokespecial <init> : ()V
    //   316: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   319: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   322: getfield PlayerCurseTechnique2 : D
    //   325: ldc2_w 16.0
    //   328: dcmpl
    //   329: ifne -> 367
    //   332: goto -> 349
    //   335: aload_0
    //   336: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   339: ifne -> 349
    //   342: aload_0
    //   343: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade010Entity
    //   346: ifeq -> 367
    //   349: aload_2
    //   350: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   353: ldc 'skill205'
    //   355: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   358: ldc2_w 100.0
    //   361: dcmpl
    //   362: iflt -> 367
    //   365: iconst_1
    //   366: ireturn
    //   367: iconst_0
    //   368: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 4
    //   #19	-> 6
    //   #20	-> 10
    //   #21	-> 14
    //   #22	-> 42
    //   #24	-> 44
    //   #25	-> 72
    //   #27	-> 74
    //   #28	-> 106
    //   #30	-> 108
    //   #31	-> 134
    //   #32	-> 163
    //   #33	-> 176
    //   #34	-> 202
    //   #37	-> 204
    //   #38	-> 237
    //   #39	-> 263
    //   #40	-> 275
    //   #41	-> 306
    //   #43	-> 349
    //   #44	-> 365
    //   #49	-> 367
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   26	18	3	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   56	18	3	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   120	7	3	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   146	10	3	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   223	14	3	_plrCldCheck11	Lnet/minecraft/world/entity/player/Player;
    //   0	369	0	entity	Lnet/minecraft/world/entity/Entity;
    //   10	359	1	item_mainHand	Lnet/minecraft/world/item/ItemStack;
    //   14	355	2	item_head	Lnet/minecraft/world/item/ItemStack;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AntiInfinityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */