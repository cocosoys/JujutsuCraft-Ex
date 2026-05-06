/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModBlocks;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.tags.BlockTags;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.Block;
/*    */ import net.minecraft.world.level.block.Blocks;
/*    */ import net.minecraft.world.level.block.entity.BlockEntity;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec2;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JujutsuBarrierUpdateTickProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z) {
/* 36 */     if (world.m_5776_())
/*    */       return; 
/* 38 */     BlockPos currentPos = BlockPos.m_274561_(x, y, z);
/* 39 */     BlockState currentState = world.m_8055_(currentPos);
/*    */     
/* 41 */     if (currentState.m_60734_() == JujutsucraftModBlocks.JUJUTSU_BARRIER.get() && Math.random() < 0.1D) {
/* 42 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 43 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BROKEN_GLASS.get(), x, y, z, 1, 0.25D, 0.25D, 0.25D, 0.25D); }
/*    */       
/* 45 */       if (world instanceof Level) { Level _level = (Level)world;
/* 46 */         _level.m_5594_(null, currentPos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.glass.break")), SoundSource.NEUTRAL, 1.0F, 1.5F); }
/*    */     
/*    */     } 
/*    */     
/* 50 */     BlockEntity be = world.m_7702_(currentPos);
/* 51 */     String oldBlock = (be != null) ? be.getPersistentData().m_128461_("old_block") : "";
/*    */     
/* 53 */     placeBlockSafe(world, currentPos, oldBlock);
/*    */     
/* 55 */     BlockState restoredState = world.m_8055_(currentPos);
/* 56 */     if (restoredState.m_204336_(BlockTags.create(new ResourceLocation("jujutsucraft:barrier")))) {
/* 57 */       world.m_7731_(currentPos, Blocks.f_50016_.m_49966_(), 3);
/*    */     
/*    */     }
/* 60 */     else if (restoredState.m_60815_()) {
/* 61 */       List<Entity> entFound = world.m_6443_(Entity.class, new AABB(x, y, z, x + 1.0D, y + 1.0D, z + 1.0D), e -> true);
/*    */       
/* 63 */       for (Entity ent : entFound) {
/* 64 */         if (ent instanceof net.mcreator.jujutsucraft.entity.DomainExpansionEntityEntity || ent.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:not_living")))) {
/*    */           continue;
/*    */         }
/*    */         
/* 68 */         double bbWidth = ent.m_20205_();
/* 69 */         double bbHeight = ent.m_20206_();
/* 70 */         double yFix = 0.0D;
/*    */         
/* 72 */         for (int i = 0; i < 255; i++) {
/* 73 */           if (InsideSolidCalculateProcedure.execute(world, ent.m_20185_(), ent.m_20186_() + yFix, ent.m_20189_(), bbHeight, bbWidth)) {
/* 74 */             yFix++;
/*    */           } else {
/* 76 */             ent.m_6021_(ent.m_20185_(), ent.m_20186_() + yFix, ent.m_20189_());
/* 77 */             if (ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)ent;
/* 78 */               _serverPlayer.f_8906_.m_9774_(ent.m_20185_(), ent.m_20186_() + yFix, ent.m_20189_(), ent.m_146908_(), ent.m_146909_()); }
/*    */             
/*    */             break;
/*    */           } 
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   private static void placeBlockSafe(LevelAccessor world, BlockPos pos, String blockName) {
/* 88 */     if (!world.m_5776_() && blockName != null && !blockName.isEmpty())
/* 89 */       if (blockName.contains("[")) {
/* 90 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 91 */           _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(pos
/* 92 */                   .m_123341_(), pos.m_123342_(), pos.m_123343_()), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "setblock " + pos
/* 93 */               .m_123341_() + " " + pos.m_123342_() + " " + pos.m_123343_() + " " + blockName + " replace"); }
/*    */       
/*    */       } else {
/*    */         
/* 97 */         ResourceLocation res = new ResourceLocation(blockName.contains(":") ? blockName : ("minecraft:" + blockName));
/* 98 */         world.m_7731_(pos, ((Block)ForgeRegistries.BLOCKS.getValue(res)).m_49966_(), 3);
/*    */       }  
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\JujutsuBarrierUpdateTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */