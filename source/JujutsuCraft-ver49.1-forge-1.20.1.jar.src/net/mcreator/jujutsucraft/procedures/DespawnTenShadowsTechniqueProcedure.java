/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DespawnTenShadowsTechniqueProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 21 */     if (entity == null)
/*    */       return; 
/* 23 */     double NUM1 = 0.0D;
/* 24 */     double NUM_SUM = 0.0D;
/* 25 */     double NUM_SUM_TRUE = 0.0D;
/* 26 */     if (entity.getPersistentData().m_128459_("friend_num") != 0.0D) {
/* 27 */       if (entity.getPersistentData().m_128459_("skill") != 0.0D) {
/* 28 */         if (entity.getPersistentData().m_128459_("cnt4") == 0.0D) {
/* 29 */           entity.getPersistentData().m_128347_("cnt4", 1.0D);
/*    */         }
/* 31 */         if (entity instanceof net.mcreator.jujutsucraft.entity.RozetsuShikigamiVessel2Entity) {
/* 32 */           entity.getPersistentData().m_128347_("cnt4", entity.getPersistentData().m_128459_("cnt4") - 8.0D);
/*    */         }
/* 34 */         NUM_SUM = entity.getPersistentData().m_128459_("cnt4");
/*    */       } 
/* 36 */       NUM_SUM_TRUE = NUM_SUM;
/*    */       
/* 38 */       Vec3 _center = new Vec3(x, y, z);
/* 39 */       List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(128.0D), e -> true);
/* 40 */       for (Entity entityiterator : _entfound) {
/* 41 */         if (entity != entityiterator && 
/* 42 */           entityiterator.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("jujutsucraft:ten_shadows_technique"))) && !entityiterator.getPersistentData().m_128471_("domain_entity") && 
/* 43 */           entity.getPersistentData().m_128459_("friend_num") == entityiterator.getPersistentData().m_128459_("friend_num") && entityiterator.getPersistentData().m_128471_("Ambush")) {
/* 44 */           if (entity instanceof net.mcreator.jujutsucraft.entity.FushiguroMegumiEntity && entityiterator instanceof net.mcreator.jujutsucraft.entity.MaxElephantEntity) {
/* 45 */             NUM1 = 2.0D;
/* 46 */           } else if (entityiterator instanceof net.mcreator.jujutsucraft.entity.RabbitEscapeEntity) {
/* 47 */             NUM1 = 0.025D;
/*    */           } else {
/* 49 */             NUM1 = 1.0D;
/*    */           } 
/* 51 */           if (NUM_SUM + NUM1 > 2.0D && entity.getPersistentData().m_128459_("skill") != 0.0D) {
/* 52 */             entityiterator.getPersistentData().m_128379_("flag_despawn", true);
/*    */           } else {
/* 54 */             NUM_SUM_TRUE += NUM1;
/*    */           } 
/* 56 */           NUM_SUM += NUM1;
/*    */         } 
/*    */       } 
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 63 */     entity.getPersistentData().m_128347_("cnt4", 0.0D);
/* 64 */     if (!(entity instanceof net.minecraft.world.entity.player.Player))
/* 65 */       if (NUM_SUM_TRUE > 2.0D) {
/* 66 */         entity.getPersistentData().m_128347_("NUM_TenShadowsTechnique", 0.0D);
/*    */       } else {
/* 68 */         entity.getPersistentData().m_128347_("NUM_TenShadowsTechnique", NUM_SUM_TRUE);
/*    */       }  
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DespawnTenShadowsTechniqueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */