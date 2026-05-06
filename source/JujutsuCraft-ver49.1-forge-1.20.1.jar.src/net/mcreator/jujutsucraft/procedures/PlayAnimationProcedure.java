package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class PlayAnimationProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aload_1
    //   6: instanceof net/minecraft/world/entity/player/Player
    //   9: ifne -> 19
    //   12: aload_1
    //   13: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   16: ifeq -> 290
    //   19: aload_1
    //   20: instanceof net/minecraft/world/entity/LivingEntity
    //   23: ifeq -> 69
    //   26: aload_1
    //   27: checkcast net/minecraft/world/entity/LivingEntity
    //   30: astore_2
    //   31: aload_2
    //   32: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   35: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   38: invokevirtual get : ()Ljava/lang/Object;
    //   41: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   44: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   47: ifeq -> 69
    //   50: aload_2
    //   51: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   54: invokevirtual get : ()Ljava/lang/Object;
    //   57: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   60: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   63: invokevirtual m_22115_ : ()D
    //   66: goto -> 70
    //   69: dconst_0
    //   70: dconst_0
    //   71: dcmpl
    //   72: ifne -> 187
    //   75: aload_1
    //   76: instanceof net/minecraft/world/entity/LivingEntity
    //   79: ifeq -> 131
    //   82: aload_1
    //   83: checkcast net/minecraft/world/entity/LivingEntity
    //   86: astore_3
    //   87: aload_3
    //   88: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   91: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   94: invokevirtual get : ()Ljava/lang/Object;
    //   97: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   100: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   103: ifeq -> 131
    //   106: aload_3
    //   107: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   110: invokevirtual get : ()Ljava/lang/Object;
    //   113: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   116: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   119: aload_1
    //   120: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   123: ldc 'skill'
    //   125: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   128: invokevirtual m_22100_ : (D)V
    //   131: aload_1
    //   132: instanceof net/minecraft/world/entity/LivingEntity
    //   135: ifeq -> 187
    //   138: aload_1
    //   139: checkcast net/minecraft/world/entity/LivingEntity
    //   142: astore_3
    //   143: aload_3
    //   144: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   147: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   150: invokevirtual get : ()Ljava/lang/Object;
    //   153: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   156: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   159: ifeq -> 187
    //   162: aload_3
    //   163: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   166: invokevirtual get : ()Ljava/lang/Object;
    //   169: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   172: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   175: aload_1
    //   176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   179: ldc 'cnt5'
    //   181: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   184: invokevirtual m_22100_ : (D)V
    //   187: aload_1
    //   188: instanceof net/minecraft/world/entity/LivingEntity
    //   191: ifeq -> 237
    //   194: aload_1
    //   195: checkcast net/minecraft/world/entity/LivingEntity
    //   198: astore_2
    //   199: aload_2
    //   200: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   203: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   206: invokevirtual get : ()Ljava/lang/Object;
    //   209: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   212: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   215: ifeq -> 237
    //   218: aload_2
    //   219: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   222: invokevirtual get : ()Ljava/lang/Object;
    //   225: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   228: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   231: invokevirtual m_22115_ : ()D
    //   234: goto -> 238
    //   237: dconst_0
    //   238: dconst_0
    //   239: dcmpl
    //   240: ifeq -> 290
    //   243: aload_1
    //   244: new net/minecraft/world/damagesource/DamageSource
    //   247: dup
    //   248: aload_0
    //   249: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
    //   254: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   257: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
    //   262: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   265: new net/minecraft/resources/ResourceLocation
    //   268: dup
    //   269: ldc 'jujutsucraft:start_animation'
    //   271: invokespecial <init> : (Ljava/lang/String;)V
    //   274: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   277: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
    //   282: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
    //   285: fconst_1
    //   286: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
    //   289: pop
    //   290: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 4
    //   #20	-> 5
    //   #21	-> 19
    //   #22	-> 50
    //   #23	-> 69
    //   #24	-> 75
    //   #25	-> 106
    //   #26	-> 131
    //   #27	-> 162
    //   #29	-> 187
    //   #30	-> 218
    //   #31	-> 237
    //   #32	-> 243
    //   #35	-> 290
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   31	38	2	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   87	44	3	_livingEntity4	Lnet/minecraft/world/entity/LivingEntity;
    //   143	44	3	_livingEntity6	Lnet/minecraft/world/entity/LivingEntity;
    //   199	38	2	_livingEntity7	Lnet/minecraft/world/entity/LivingEntity;
    //   0	291	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	291	1	entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PlayAnimationProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */