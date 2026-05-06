/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ComedianEffectExpiresProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 16 */     if (entity == null)
/*    */       return; 
/* 18 */     double old_cool = 0.0D;
/* 19 */     JujutsucraftMod.queueServerWork(1, () -> {
/*    */           // Byte code:
/*    */           //   0: aload_0
/*    */           //   1: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   4: ifeq -> 28
/*    */           //   7: aload_0
/*    */           //   8: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   11: astore_1
/*    */           //   12: aload_1
/*    */           //   13: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
/*    */           //   16: invokevirtual get : ()Ljava/lang/Object;
/*    */           //   19: checkcast net/minecraft/world/effect/MobEffect
/*    */           //   22: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */           //   25: ifne -> 192
/*    */           //   28: aload_0
/*    */           //   29: instanceof net/minecraft/world/entity/player/Player
/*    */           //   32: ifeq -> 100
/*    */           //   35: aload_0
/*    */           //   36: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */           //   39: aconst_null
/*    */           //   40: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */           //   43: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */           //   46: dup
/*    */           //   47: invokespecial <init> : ()V
/*    */           //   50: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */           //   53: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */           //   56: getfield PlayerCurseTechnique : D
/*    */           //   59: ldc2_w 17.0
/*    */           //   62: dcmpl
/*    */           //   63: ifeq -> 107
/*    */           //   66: aload_0
/*    */           //   67: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */           //   70: aconst_null
/*    */           //   71: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */           //   74: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */           //   77: dup
/*    */           //   78: invokespecial <init> : ()V
/*    */           //   81: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */           //   84: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */           //   87: getfield PlayerCurseTechnique2 : D
/*    */           //   90: ldc2_w 17.0
/*    */           //   93: dcmpl
/*    */           //   94: ifne -> 192
/*    */           //   97: goto -> 107
/*    */           //   100: aload_0
/*    */           //   101: instanceof net/mcreator/jujutsucraft/entity/TakabaFumihikoEntity
/*    */           //   104: ifeq -> 192
/*    */           //   107: aload_0
/*    */           //   108: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */           //   111: ldc 'COOLDOWN_TICKS_OLD'
/*    */           //   113: aload_0
/*    */           //   114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */           //   117: ldc 'COOLDOWN_TICKS'
/*    */           //   119: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */           //   122: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */           //   125: aload_0
/*    */           //   126: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   129: ifeq -> 174
/*    */           //   132: aload_0
/*    */           //   133: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   136: astore_2
/*    */           //   137: aload_2
/*    */           //   138: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */           //   141: invokevirtual m_5776_ : ()Z
/*    */           //   144: ifne -> 174
/*    */           //   147: aload_2
/*    */           //   148: new net/minecraft/world/effect/MobEffectInstance
/*    */           //   151: dup
/*    */           //   152: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*    */           //   155: invokevirtual get : ()Ljava/lang/Object;
/*    */           //   158: checkcast net/minecraft/world/effect/MobEffect
/*    */           //   161: sipush #1800
/*    */           //   164: iconst_0
/*    */           //   165: iconst_0
/*    */           //   166: iconst_0
/*    */           //   167: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */           //   170: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */           //   173: pop
/*    */           //   174: aload_0
/*    */           //   175: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */           //   178: ldc 'COOLDOWN_TICKS'
/*    */           //   180: aload_0
/*    */           //   181: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */           //   184: ldc 'COOLDOWN_TICKS_OLD'
/*    */           //   186: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */           //   189: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */           //   192: return
/*    */           // Line number table:
/*    */           //   Java source line number -> byte code offset
/*    */           //   #20	-> 0
/*    */           //   #21	-> 28
/*    */           //   #22	-> 40
/*    */           //   #23	-> 71
/*    */           //   #25	-> 107
/*    */           //   #26	-> 125
/*    */           //   #27	-> 147
/*    */           //   #28	-> 174
/*    */           //   #31	-> 192
/*    */           // Local variable table:
/*    */           //   start	length	slot	name	descriptor
/*    */           //   12	16	1	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   137	37	2	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   0	193	0	entity	Lnet/minecraft/world/entity/Entity;
/*    */         });
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ComedianEffectExpiresProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */