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
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DespawnRangedAmmoProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 23 */     if (entity == null)
/*    */       return; 
/* 25 */     boolean logic_a = false;
/*    */     
/* 27 */     Vec3 _center = new Vec3(x, y, z);
/* 28 */     List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(128.0D), e -> true);
/* 29 */     for (Entity entityiterator : _entfound) {
/* 30 */       if (entity != entityiterator && 
/* 31 */         entityiterator.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo"))) && ((
/* 32 */         entity.getPersistentData().m_128459_("NameRanged") != 0.0D && entity.getPersistentData().m_128459_("NameRanged") == entityiterator.getPersistentData().m_128459_("NameRanged_ranged")) || entityiterator
/* 33 */         .getPersistentData().m_128461_("OWNER_UUID").equals(entity.m_20149_()))) {
/* 34 */         logic_a = true;
/* 35 */         if (entityiterator instanceof net.mcreator.jujutsucraft.entity.PurpleEntity || entityiterator instanceof net.mcreator.jujutsucraft.entity.UzumakiEntity || entityiterator instanceof net.mcreator.jujutsucraft.entity.PureLoveCannonEntity || entityiterator instanceof net.mcreator.jujutsucraft.entity.MeteorEntity || entityiterator instanceof net.mcreator.jujutsucraft.entity.BlackHoleEntity)
/*    */         {
/* 37 */           logic_a = false;
/*    */         }
/* 39 */         if (!ForgeRegistries.ENTITY_TYPES.getKey(entityiterator.m_6095_()).toString().contains("jujutsucraft:")) {
/* 40 */           logic_a = false;
/*    */         }
/* 42 */         if (entityiterator.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:no_cursed_technique")))) {
/* 43 */           logic_a = false;
/*    */         }
/* 45 */         if (logic_a && 
/* 46 */           !entityiterator.m_9236_().m_5776_())
/* 47 */           entityiterator.m_146870_(); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DespawnRangedAmmoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */