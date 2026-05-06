/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.multiplayer.ClientLevel;
/*    */ import net.minecraft.util.Mth;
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
/*    */ @EventBusSubscriber({Dist.CLIENT})
/*    */ public class ComputeFogColorProcedure
/*    */ {
/* 22 */   public static ViewportEvent.ComputeFogColor provider = null;
/*    */   
/*    */   public static void setColor(int color) {
/* 25 */     provider.setRed((color >> 16 & 0xFF) / 255.0F);
/* 26 */     provider.setGreen((color >> 8 & 0xFF) / 255.0F);
/* 27 */     provider.setBlue((color & 0xFF) / 255.0F);
/*    */   }
/*    */   
/*    */   public static void setColor(float level, int color) {
/* 31 */     if (level <= 0.0F)
/*    */       return; 
/* 33 */     if (level >= 1.0F) {
/* 34 */       provider.setRed((color >> 16 & 0xFF) / 255.0F);
/* 35 */       provider.setGreen((color >> 8 & 0xFF) / 255.0F);
/* 36 */       provider.setBlue((color & 0xFF) / 255.0F);
/*    */     } else {
/* 38 */       level = Mth.m_14036_(level, 0.0F, 1.0F);
/* 39 */       provider.setRed(Mth.m_14036_(Mth.m_14179_(level, Mth.m_14036_(provider.getRed(), 0.0F, 1.0F), (color >> 16 & 0xFF) / 255.0F), 0.0F, 1.0F));
/* 40 */       provider.setGreen(Mth.m_14036_(Mth.m_14179_(level, Mth.m_14036_(provider.getGreen(), 0.0F, 1.0F), (color >> 8 & 0xFF) / 255.0F), 0.0F, 1.0F));
/* 41 */       provider.setBlue(Mth.m_14036_(Mth.m_14179_(level, Mth.m_14036_(provider.getBlue(), 0.0F, 1.0F), (color & 0xFF) / 255.0F), 0.0F, 1.0F));
/*    */     } 
/*    */   }
/*    */   
/*    */   @SubscribeEvent
/*    */   public static void computeFogColor(ViewportEvent.ComputeFogColor event) {
/* 47 */     provider = event;
/* 48 */     ClientLevel level = (Minecraft.m_91087_()).f_91073_;
/* 49 */     Entity entity = provider.getCamera().m_90592_();
/* 50 */     if (level != null && entity != null) {
/* 51 */       Vec3 entPos = entity.m_20318_((float)provider.getPartialTick());
/* 52 */       execute((Event)provider, entity);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void execute(Entity entity) {
/* 57 */     execute(null, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: ifnonnull -> 5
/*    */     //   4: return
/*    */     //   5: dconst_0
/*    */     //   6: dstore_2
/*    */     //   7: aload_1
/*    */     //   8: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   11: ifeq -> 53
/*    */     //   14: aload_1
/*    */     //   15: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   18: astore #5
/*    */     //   20: aload #5
/*    */     //   22: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   25: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   28: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   31: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   34: ifeq -> 53
/*    */     //   37: aload_1
/*    */     //   38: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   41: ldc 'skill_domain'
/*    */     //   43: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   46: ldc2_w 10.0
/*    */     //   49: dadd
/*    */     //   50: goto -> 108
/*    */     //   53: aload_1
/*    */     //   54: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   57: ifeq -> 103
/*    */     //   60: aload_1
/*    */     //   61: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   64: astore #4
/*    */     //   66: aload #4
/*    */     //   68: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COLOR : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   71: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   74: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   77: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   80: ifeq -> 103
/*    */     //   83: aload #4
/*    */     //   85: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COLOR : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   88: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   91: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   94: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   97: invokevirtual m_19564_ : ()I
/*    */     //   100: goto -> 104
/*    */     //   103: iconst_0
/*    */     //   104: bipush #10
/*    */     //   106: iadd
/*    */     //   107: i2d
/*    */     //   108: dstore_2
/*    */     //   109: dload_2
/*    */     //   110: ldc2_w 10.0
/*    */     //   113: dcmpg
/*    */     //   114: ifgt -> 170
/*    */     //   117: aload_1
/*    */     //   118: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   121: ifeq -> 168
/*    */     //   124: aload_1
/*    */     //   125: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   128: astore #4
/*    */     //   130: aload #4
/*    */     //   132: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   135: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   138: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   141: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   144: ifeq -> 168
/*    */     //   147: aload #4
/*    */     //   149: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   152: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   155: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   158: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   161: invokevirtual m_19564_ : ()I
/*    */     //   164: i2d
/*    */     //   165: goto -> 169
/*    */     //   168: dconst_0
/*    */     //   169: dstore_2
/*    */     //   170: dload_2
/*    */     //   171: ldc2_w 10.0
/*    */     //   174: dcmpl
/*    */     //   175: ifle -> 291
/*    */     //   178: dload_2
/*    */     //   179: ldc2_w 10.0
/*    */     //   182: dsub
/*    */     //   183: dstore_2
/*    */     //   184: dload_2
/*    */     //   185: dconst_1
/*    */     //   186: dcmpl
/*    */     //   187: ifeq -> 198
/*    */     //   190: dload_2
/*    */     //   191: ldc2_w 18.0
/*    */     //   194: dcmpl
/*    */     //   195: ifne -> 206
/*    */     //   198: ldc -11534336
/*    */     //   200: invokestatic setColor : (I)V
/*    */     //   203: goto -> 291
/*    */     //   206: dload_2
/*    */     //   207: ldc2_w 4.0
/*    */     //   210: dcmpl
/*    */     //   211: ifeq -> 230
/*    */     //   214: dload_2
/*    */     //   215: ldc2_w 26.0
/*    */     //   218: dcmpl
/*    */     //   219: ifeq -> 230
/*    */     //   222: dload_2
/*    */     //   223: ldc2_w 43.0
/*    */     //   226: dcmpl
/*    */     //   227: ifne -> 238
/*    */     //   230: ldc -14155776
/*    */     //   232: invokestatic setColor : (I)V
/*    */     //   235: goto -> 291
/*    */     //   238: dload_2
/*    */     //   239: ldc2_w 6.0
/*    */     //   242: dcmpl
/*    */     //   243: ifeq -> 270
/*    */     //   246: dload_2
/*    */     //   247: ldc2_w 11.0
/*    */     //   250: dcmpl
/*    */     //   251: ifeq -> 270
/*    */     //   254: dload_2
/*    */     //   255: ldc2_w 23.0
/*    */     //   258: dcmpl
/*    */     //   259: ifeq -> 270
/*    */     //   262: dload_2
/*    */     //   263: ldc2_w 25.0
/*    */     //   266: dcmpl
/*    */     //   267: ifne -> 278
/*    */     //   270: ldc -16777216
/*    */     //   272: invokestatic setColor : (I)V
/*    */     //   275: goto -> 291
/*    */     //   278: dload_2
/*    */     //   279: ldc2_w 24.0
/*    */     //   282: dcmpl
/*    */     //   283: ifne -> 291
/*    */     //   286: ldc -3618561
/*    */     //   288: invokestatic setColor : (I)V
/*    */     //   291: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #61	-> 0
/*    */     //   #62	-> 4
/*    */     //   #63	-> 5
/*    */     //   #64	-> 7
/*    */     //   #65	-> 37
/*    */     //   #66	-> 53
/*    */     //   #67	-> 109
/*    */     //   #68	-> 117
/*    */     //   #70	-> 170
/*    */     //   #71	-> 178
/*    */     //   #72	-> 184
/*    */     //   #73	-> 198
/*    */     //   #74	-> 206
/*    */     //   #75	-> 230
/*    */     //   #76	-> 238
/*    */     //   #77	-> 270
/*    */     //   #78	-> 278
/*    */     //   #79	-> 286
/*    */     //   #82	-> 291
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   20	33	5	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   66	37	4	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   130	38	4	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	292	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	292	1	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   7	285	2	color	D
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ComputeFogColorProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */