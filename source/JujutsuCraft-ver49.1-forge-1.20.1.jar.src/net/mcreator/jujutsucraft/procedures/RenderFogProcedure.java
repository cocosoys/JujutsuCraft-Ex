/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import com.mojang.blaze3d.shaders.FogShape;
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.multiplayer.ClientLevel;
/*    */ import net.minecraft.client.renderer.FogRenderer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.client.event.ViewportEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber({Dist.CLIENT})
/*    */ public class RenderFogProcedure
/*    */ {
/* 24 */   public static ViewportEvent.RenderFog provider = null;
/*    */   
/*    */   public static void setDistance(float start, float end) {
/* 27 */     provider.setNearPlaneDistance(start);
/* 28 */     provider.setFarPlaneDistance(end);
/* 29 */     if (!provider.isCanceled()) {
/* 30 */       provider.setCanceled(true);
/*    */     }
/*    */   }
/*    */   
/*    */   public static void setShape(FogShape shape) {
/* 35 */     provider.setFogShape(shape);
/* 36 */     if (!provider.isCanceled()) {
/* 37 */       provider.setCanceled(true);
/*    */     }
/*    */   }
/*    */   
/*    */   @SubscribeEvent
/*    */   public static void renderFog(ViewportEvent.RenderFog event) {
/* 43 */     provider = event;
/* 44 */     if (provider.getMode() == FogRenderer.FogMode.FOG_TERRAIN) {
/* 45 */       ClientLevel level = (Minecraft.m_91087_()).f_91073_;
/* 46 */       Entity entity = provider.getCamera().m_90592_();
/* 47 */       if (level != null && entity != null) {
/* 48 */         Vec3 pos = entity.m_20318_((float)provider.getPartialTick());
/* 49 */         execute((Event)provider, entity);
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void execute(Entity entity) {
/* 55 */     execute(null, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: ifnonnull -> 5
/*    */     //   4: return
/*    */     //   5: dconst_0
/*    */     //   6: dstore_2
/*    */     //   7: dconst_0
/*    */     //   8: dstore #4
/*    */     //   10: aload_1
/*    */     //   11: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   14: ifeq -> 56
/*    */     //   17: aload_1
/*    */     //   18: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   21: astore #7
/*    */     //   23: aload #7
/*    */     //   25: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   28: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   31: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   34: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   37: ifeq -> 56
/*    */     //   40: aload_1
/*    */     //   41: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   44: ldc 'skill_domain'
/*    */     //   46: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   49: ldc2_w 10.0
/*    */     //   52: dadd
/*    */     //   53: goto -> 108
/*    */     //   56: aload_1
/*    */     //   57: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   60: ifeq -> 107
/*    */     //   63: aload_1
/*    */     //   64: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   67: astore #6
/*    */     //   69: aload #6
/*    */     //   71: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   74: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   77: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   80: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   83: ifeq -> 107
/*    */     //   86: aload #6
/*    */     //   88: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   91: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   94: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   97: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   100: invokevirtual m_19564_ : ()I
/*    */     //   103: i2d
/*    */     //   104: goto -> 108
/*    */     //   107: dconst_0
/*    */     //   108: dstore_2
/*    */     //   109: dload_2
/*    */     //   110: ldc2_w 10.0
/*    */     //   113: dcmpl
/*    */     //   114: ifle -> 241
/*    */     //   117: dload_2
/*    */     //   118: ldc2_w 10.0
/*    */     //   121: dsub
/*    */     //   122: dstore_2
/*    */     //   123: dload_2
/*    */     //   124: dconst_1
/*    */     //   125: dcmpl
/*    */     //   126: ifeq -> 137
/*    */     //   129: dload_2
/*    */     //   130: ldc2_w 18.0
/*    */     //   133: dcmpl
/*    */     //   134: ifne -> 145
/*    */     //   137: ldc2_w 64.0
/*    */     //   140: dstore #4
/*    */     //   142: goto -> 150
/*    */     //   145: ldc2_w 48.0
/*    */     //   148: dstore #4
/*    */     //   150: dload_2
/*    */     //   151: dconst_1
/*    */     //   152: dcmpl
/*    */     //   153: ifeq -> 228
/*    */     //   156: dload_2
/*    */     //   157: ldc2_w 18.0
/*    */     //   160: dcmpl
/*    */     //   161: ifeq -> 228
/*    */     //   164: dload_2
/*    */     //   165: ldc2_w 4.0
/*    */     //   168: dcmpl
/*    */     //   169: ifeq -> 228
/*    */     //   172: dload_2
/*    */     //   173: ldc2_w 26.0
/*    */     //   176: dcmpl
/*    */     //   177: ifeq -> 228
/*    */     //   180: dload_2
/*    */     //   181: ldc2_w 43.0
/*    */     //   184: dcmpl
/*    */     //   185: ifeq -> 228
/*    */     //   188: dload_2
/*    */     //   189: ldc2_w 6.0
/*    */     //   192: dcmpl
/*    */     //   193: ifeq -> 228
/*    */     //   196: dload_2
/*    */     //   197: ldc2_w 11.0
/*    */     //   200: dcmpl
/*    */     //   201: ifeq -> 228
/*    */     //   204: dload_2
/*    */     //   205: ldc2_w 23.0
/*    */     //   208: dcmpl
/*    */     //   209: ifeq -> 228
/*    */     //   212: dload_2
/*    */     //   213: ldc2_w 25.0
/*    */     //   216: dcmpl
/*    */     //   217: ifeq -> 228
/*    */     //   220: dload_2
/*    */     //   221: ldc2_w 24.0
/*    */     //   224: dcmpl
/*    */     //   225: ifne -> 241
/*    */     //   228: fconst_0
/*    */     //   229: dload #4
/*    */     //   231: d2f
/*    */     //   232: invokestatic setDistance : (FF)V
/*    */     //   235: getstatic com/mojang/blaze3d/shaders/FogShape.SPHERE : Lcom/mojang/blaze3d/shaders/FogShape;
/*    */     //   238: invokestatic setShape : (Lcom/mojang/blaze3d/shaders/FogShape;)V
/*    */     //   241: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #59	-> 0
/*    */     //   #60	-> 4
/*    */     //   #61	-> 5
/*    */     //   #62	-> 7
/*    */     //   #63	-> 10
/*    */     //   #64	-> 40
/*    */     //   #65	-> 56
/*    */     //   #66	-> 109
/*    */     //   #67	-> 117
/*    */     //   #68	-> 123
/*    */     //   #69	-> 137
/*    */     //   #71	-> 145
/*    */     //   #73	-> 150
/*    */     //   #74	-> 228
/*    */     //   #75	-> 235
/*    */     //   #78	-> 241
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   23	33	7	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   69	38	6	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	242	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	242	1	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   7	235	2	color	D
/*    */     //   10	232	4	distance	D
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\RenderFogProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */