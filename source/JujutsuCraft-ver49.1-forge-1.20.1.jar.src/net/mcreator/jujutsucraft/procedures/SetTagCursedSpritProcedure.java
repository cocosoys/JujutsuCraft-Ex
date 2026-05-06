/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.world.level.LevelAccessor;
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
/*    */ public class SetTagCursedSpritProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 25 */     if (entity == null)
/*    */       return; 
/* 27 */     double NUM1 = 0.0D;
/* 28 */     double size = 0.0D;
/* 29 */     SetTagProcedure.execute(world, entity);
/* 30 */     entity.getPersistentData().m_128379_("CursedSpirit", true);
/* 31 */     if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade16Entity) {
/*    */       
/* 33 */       Entity _ent = entity;
/* 34 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 35 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 36 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {Silent:1b}");
/*    */       }
/*    */     } 
/*    */     
/* 40 */     if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade21Entity || entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade22Entity || entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade23Entity || entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade25Entity || entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade26Entity || entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade27Entity || entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade28Entity || entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade13Entity)
/*    */     {
/* 42 */       entity.m_274367_(entity.getStepHeight() * 2.0F);
/*    */     }
/* 44 */     if ((entity instanceof net.mcreator.jujutsucraft.entity.RikaEntity || entity instanceof net.mcreator.jujutsucraft.entity.Rika2Entity) && 
/* 45 */       entity instanceof LivingEntity) { LivingEntity _livingEntity15 = (LivingEntity)entity; if (_livingEntity15.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/* 46 */         _livingEntity15.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(2.5D);  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SetTagCursedSpritProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */