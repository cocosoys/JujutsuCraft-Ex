/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.mcreator.jujutsucraft.entity.CoffinEntity;
/*    */ import net.minecraft.world.damagesource.DamageSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.event.entity.living.LivingAttackEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.EventPriority;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class WhenEntityTakesDamageNoSourceProcedure
/*    */ {
/*    */   @SubscribeEvent(priority = EventPriority.LOW)
/*    */   public static void onEntityAttacked(LivingAttackEvent event) {
/* 37 */     if (event != null && event.getEntity() != null) {
/* 38 */       execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getSource(), (Entity)event.getEntity());
/*    */     }
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, DamageSource damagesource, Entity entity) {
/* 43 */     execute(null, world, damagesource, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, DamageSource damagesource, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_2
/*    */     //   1: ifnull -> 8
/*    */     //   4: aload_3
/*    */     //   5: ifnonnull -> 9
/*    */     //   8: return
/*    */     //   9: aload_2
/*    */     //   10: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   13: new net/minecraft/resources/ResourceLocation
/*    */     //   16: dup
/*    */     //   17: ldc 'forge:animation'
/*    */     //   19: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   22: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   25: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   28: ifne -> 161
/*    */     //   31: aload_2
/*    */     //   32: getstatic net/minecraft/world/damagesource/DamageTypes.f_286979_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   35: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   38: ifne -> 120
/*    */     //   41: aload_3
/*    */     //   42: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   45: ifeq -> 120
/*    */     //   48: aload_3
/*    */     //   49: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   52: astore #4
/*    */     //   54: aload #4
/*    */     //   56: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   59: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   62: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   65: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   68: ifeq -> 120
/*    */     //   71: aload_3
/*    */     //   72: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   75: ifeq -> 101
/*    */     //   78: aload_3
/*    */     //   79: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   82: astore #5
/*    */     //   84: aload #5
/*    */     //   86: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   89: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   92: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   95: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   98: ifne -> 120
/*    */     //   101: aload_0
/*    */     //   102: ifnull -> 161
/*    */     //   105: aload_0
/*    */     //   106: invokevirtual isCancelable : ()Z
/*    */     //   109: ifeq -> 161
/*    */     //   112: aload_0
/*    */     //   113: iconst_1
/*    */     //   114: invokevirtual setCanceled : (Z)V
/*    */     //   117: goto -> 161
/*    */     //   120: aload_3
/*    */     //   121: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   124: invokevirtual m_46472_ : ()Lnet/minecraft/resources/ResourceKey;
/*    */     //   127: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   130: new net/minecraft/resources/ResourceLocation
/*    */     //   133: dup
/*    */     //   134: ldc 'jujutsucraft:cursed_spirit_manipulation_dimension'
/*    */     //   136: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   139: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   142: if_acmpne -> 161
/*    */     //   145: aload_0
/*    */     //   146: ifnull -> 161
/*    */     //   149: aload_0
/*    */     //   150: invokevirtual isCancelable : ()Z
/*    */     //   153: ifeq -> 161
/*    */     //   156: aload_0
/*    */     //   157: iconst_1
/*    */     //   158: invokevirtual setCanceled : (Z)V
/*    */     //   161: aload_2
/*    */     //   162: getstatic net/minecraft/world/damagesource/DamageTypes.f_268612_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   165: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   168: ifeq -> 385
/*    */     //   171: aload_3
/*    */     //   172: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   175: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   178: new net/minecraft/resources/ResourceLocation
/*    */     //   181: dup
/*    */     //   182: ldc 'forge:not_living'
/*    */     //   184: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   187: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   190: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   193: ifne -> 210
/*    */     //   196: aload_3
/*    */     //   197: instanceof net/mcreator/jujutsucraft/entity/Killer1Entity
/*    */     //   200: ifne -> 210
/*    */     //   203: aload_3
/*    */     //   204: instanceof net/mcreator/jujutsucraft/entity/GreatSerpentEntity
/*    */     //   207: ifeq -> 229
/*    */     //   210: aload_0
/*    */     //   211: ifnull -> 385
/*    */     //   214: aload_0
/*    */     //   215: invokevirtual isCancelable : ()Z
/*    */     //   218: ifeq -> 385
/*    */     //   221: aload_0
/*    */     //   222: iconst_1
/*    */     //   223: invokevirtual setCanceled : (Z)V
/*    */     //   226: goto -> 385
/*    */     //   229: aload_3
/*    */     //   230: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade15Entity
/*    */     //   233: ifne -> 298
/*    */     //   236: aload_3
/*    */     //   237: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade23Entity
/*    */     //   240: ifne -> 298
/*    */     //   243: aload_3
/*    */     //   244: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   247: ldc 'CursedSpirit'
/*    */     //   249: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   252: ifeq -> 317
/*    */     //   255: aload_3
/*    */     //   256: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   259: ifeq -> 293
/*    */     //   262: aload_3
/*    */     //   263: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   266: astore #4
/*    */     //   268: aload #4
/*    */     //   270: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   273: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   276: ifeq -> 293
/*    */     //   279: aload #4
/*    */     //   281: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   284: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   287: invokevirtual m_19564_ : ()I
/*    */     //   290: goto -> 294
/*    */     //   293: iconst_0
/*    */     //   294: iconst_3
/*    */     //   295: if_icmpgt -> 317
/*    */     //   298: aload_0
/*    */     //   299: ifnull -> 385
/*    */     //   302: aload_0
/*    */     //   303: invokevirtual isCancelable : ()Z
/*    */     //   306: ifeq -> 385
/*    */     //   309: aload_0
/*    */     //   310: iconst_1
/*    */     //   311: invokevirtual setCanceled : (Z)V
/*    */     //   314: goto -> 385
/*    */     //   317: aload_1
/*    */     //   318: ldc net/mcreator/jujutsucraft/entity/CoffinEntity
/*    */     //   320: new net/minecraft/world/phys/Vec3
/*    */     //   323: dup
/*    */     //   324: aload_3
/*    */     //   325: invokevirtual m_20185_ : ()D
/*    */     //   328: aload_3
/*    */     //   329: invokevirtual m_20186_ : ()D
/*    */     //   332: aload_3
/*    */     //   333: invokevirtual m_20189_ : ()D
/*    */     //   336: invokespecial <init> : (DDD)V
/*    */     //   339: ldc2_w 0.1
/*    */     //   342: ldc2_w 0.1
/*    */     //   345: ldc2_w 0.1
/*    */     //   348: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*    */     //   351: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   356: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   361: invokeinterface isEmpty : ()Z
/*    */     //   366: ifne -> 385
/*    */     //   369: aload_0
/*    */     //   370: ifnull -> 385
/*    */     //   373: aload_0
/*    */     //   374: invokevirtual isCancelable : ()Z
/*    */     //   377: ifeq -> 385
/*    */     //   380: aload_0
/*    */     //   381: iconst_1
/*    */     //   382: invokevirtual setCanceled : (Z)V
/*    */     //   385: aload_3
/*    */     //   386: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   389: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   392: new net/minecraft/resources/ResourceLocation
/*    */     //   395: dup
/*    */     //   396: ldc 'forge:not_living'
/*    */     //   398: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   401: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   404: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   407: ifeq -> 476
/*    */     //   410: aload_2
/*    */     //   411: getstatic net/minecraft/world/damagesource/DamageTypes.f_268444_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   414: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   417: ifne -> 460
/*    */     //   420: aload_2
/*    */     //   421: getstatic net/minecraft/world/damagesource/DamageTypes.f_268469_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   424: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   427: ifne -> 460
/*    */     //   430: aload_2
/*    */     //   431: getstatic net/minecraft/world/damagesource/DamageTypes.f_268585_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   434: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   437: ifne -> 460
/*    */     //   440: aload_2
/*    */     //   441: getstatic net/minecraft/world/damagesource/DamageTypes.f_268722_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   444: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   447: ifne -> 460
/*    */     //   450: aload_2
/*    */     //   451: getstatic net/minecraft/world/damagesource/DamageTypes.f_268493_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   454: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   457: ifeq -> 476
/*    */     //   460: aload_0
/*    */     //   461: ifnull -> 476
/*    */     //   464: aload_0
/*    */     //   465: invokevirtual isCancelable : ()Z
/*    */     //   468: ifeq -> 476
/*    */     //   471: aload_0
/*    */     //   472: iconst_1
/*    */     //   473: invokevirtual setCanceled : (Z)V
/*    */     //   476: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #47	-> 0
/*    */     //   #48	-> 8
/*    */     //   #49	-> 9
/*    */     //   #50	-> 31
/*    */     //   #51	-> 78
/*    */     //   #52	-> 101
/*    */     //   #53	-> 112
/*    */     //   #55	-> 120
/*    */     //   #56	-> 145
/*    */     //   #57	-> 156
/*    */     //   #61	-> 161
/*    */     //   #62	-> 171
/*    */     //   #63	-> 210
/*    */     //   #64	-> 221
/*    */     //   #66	-> 229
/*    */     //   #67	-> 244
/*    */     //   #68	-> 298
/*    */     //   #69	-> 309
/*    */     //   #71	-> 317
/*    */     //   #72	-> 369
/*    */     //   #73	-> 380
/*    */     //   #77	-> 385
/*    */     //   #78	-> 410
/*    */     //   #79	-> 460
/*    */     //   #80	-> 471
/*    */     //   #84	-> 476
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   84	17	5	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   54	66	4	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   268	25	4	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	477	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	477	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	477	2	damagesource	Lnet/minecraft/world/damagesource/DamageSource;
/*    */     //   0	477	3	entity	Lnet/minecraft/world/entity/Entity;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenEntityTakesDamageNoSourceProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */