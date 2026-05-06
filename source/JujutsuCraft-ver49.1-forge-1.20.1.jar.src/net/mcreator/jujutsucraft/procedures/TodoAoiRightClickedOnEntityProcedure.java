package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class TodoAoiRightClickedOnEntityProcedure {
  public static void execute(Entity sourceentity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aload_0
    //   6: instanceof net/minecraft/world/entity/LivingEntity
    //   9: ifeq -> 33
    //   12: aload_0
    //   13: checkcast net/minecraft/world/entity/LivingEntity
    //   16: astore_1
    //   17: aload_1
    //   18: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   21: invokevirtual get : ()Ljava/lang/Object;
    //   24: checkcast net/minecraft/world/effect/MobEffect
    //   27: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   30: ifne -> 193
    //   33: aload_0
    //   34: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   37: aconst_null
    //   38: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   41: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   44: dup
    //   45: invokespecial <init> : ()V
    //   48: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   51: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   54: getfield PlayerCurseTechnique : D
    //   57: ldc2_w 21.0
    //   60: dcmpl
    //   61: ifeq -> 95
    //   64: aload_0
    //   65: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   68: aconst_null
    //   69: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   72: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   75: dup
    //   76: invokespecial <init> : ()V
    //   79: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   82: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   85: getfield PlayerCurseTechnique2 : D
    //   88: ldc2_w 21.0
    //   91: dcmpl
    //   92: ifne -> 193
    //   95: aload_0
    //   96: instanceof net/minecraft/server/level/ServerPlayer
    //   99: ifeq -> 193
    //   102: aload_0
    //   103: checkcast net/minecraft/server/level/ServerPlayer
    //   106: astore_2
    //   107: aload_2
    //   108: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   111: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   114: new net/minecraft/resources/ResourceLocation
    //   117: dup
    //   118: ldc 'jujutsucraft:skill_deep_concentration'
    //   120: invokespecial <init> : (Ljava/lang/String;)V
    //   123: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   126: astore_3
    //   127: aload_2
    //   128: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   131: aload_3
    //   132: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   135: astore #4
    //   137: aload #4
    //   139: invokevirtual m_8193_ : ()Z
    //   142: ifne -> 193
    //   145: aload #4
    //   147: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   150: invokeinterface iterator : ()Ljava/util/Iterator;
    //   155: astore #5
    //   157: aload #5
    //   159: invokeinterface hasNext : ()Z
    //   164: ifeq -> 193
    //   167: aload #5
    //   169: invokeinterface next : ()Ljava/lang/Object;
    //   174: checkcast java/lang/String
    //   177: astore #6
    //   179: aload_2
    //   180: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   183: aload_3
    //   184: aload #6
    //   186: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   189: pop
    //   190: goto -> 157
    //   193: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #15	-> 0
    //   #16	-> 4
    //   #17	-> 5
    //   #18	-> 33
    //   #19	-> 69
    //   #20	-> 95
    //   #21	-> 107
    //   #22	-> 127
    //   #23	-> 137
    //   #24	-> 145
    //   #25	-> 179
    //   #30	-> 193
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   17	16	1	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   179	11	6	criteria	Ljava/lang/String;
    //   127	66	3	_adv	Lnet/minecraft/advancements/Advancement;
    //   137	56	4	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   107	86	2	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   0	194	0	sourceentity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TodoAoiRightClickedOnEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */