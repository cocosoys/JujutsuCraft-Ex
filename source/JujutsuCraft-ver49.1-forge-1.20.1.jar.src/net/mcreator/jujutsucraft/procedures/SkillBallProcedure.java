/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.concurrent.atomic.AtomicReference;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.common.capabilities.ForgeCapabilities;
/*    */ import net.minecraftforge.items.IItemHandler;
/*    */ 
/*    */ 
/*    */ public class SkillBallProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 20 */     if (entity == null)
/*    */       return; 
/* 22 */     boolean SUCCESS = false;
/*    */     
/* 24 */     AtomicReference<IItemHandler> _iitemhandlerref = new AtomicReference<>();
/* 25 */     Objects.requireNonNull(_iitemhandlerref); entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(_iitemhandlerref::set);
/* 26 */     if (_iitemhandlerref.get() != null) {
/* 27 */       for (int _idx = 0; _idx < ((IItemHandler)_iitemhandlerref.get()).getSlots(); _idx++) {
/* 28 */         ItemStack itemstackiterator = ((IItemHandler)_iitemhandlerref.get()).getStackInSlot(_idx).m_41777_();
/* 29 */         if (itemstackiterator.m_41720_() == JujutsucraftModItems.BULLET_BALL.get()) {
/* 30 */           SUCCESS = true;
/* 31 */           ((IItemHandler)_iitemhandlerref.get()).getStackInSlot(_idx).m_41764_(1 + itemstackiterator.m_41613_());
/*    */           
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     }
/* 37 */     if (!SUCCESS) {
/*    */       
/* 39 */       Entity _ent = entity;
/* 40 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 41 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 42 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "give @s jujutsucraft:bullet_ball");
/*    */       }
/*    */     } 
/*    */ 
/*    */     
/* 47 */     boolean _setval = true;
/* 48 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */           capability.noChangeTechnique = _setval;
/*    */           
/*    */           capability.syncPlayerVariables(entity);
/*    */         });
/* 53 */     KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/* 54 */     entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillBallProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */