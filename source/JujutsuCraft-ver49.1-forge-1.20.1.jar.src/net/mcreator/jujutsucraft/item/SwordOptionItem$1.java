/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.renderer.SwordOptionItemRenderer;
/*    */ import net.minecraft.client.model.HumanoidModel;
/*    */ import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.entity.HumanoidArm;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraftforge.client.extensions.common.IClientItemExtensions;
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
/*    */ class null
/*    */   implements IClientItemExtensions
/*    */ {
/* 52 */   private final BlockEntityWithoutLevelRenderer renderer = (BlockEntityWithoutLevelRenderer)new SwordOptionItemRenderer();
/*    */   private static final HumanoidModel.ArmPose SwordOptionPose;
/*    */   
/*    */   public BlockEntityWithoutLevelRenderer getCustomRenderer() {
/* 56 */     return this.renderer;
/*    */   }
/*    */   static {
/* 59 */     SwordOptionPose = HumanoidModel.ArmPose.create("SwordOption", false, (model, entity, arm) -> {
/*    */           if (arm == HumanoidArm.LEFT) {
/*    */             model.f_102812_.f_104203_ += -45.0F;
/*    */           } else {
/*    */             model.f_102811_.f_104203_ += -45.0F;
/*    */           } 
/*    */         });
/*    */   }
/*    */   
/*    */   public HumanoidModel.ArmPose getArmPose(LivingEntity entityLiving, InteractionHand hand, ItemStack itemStack) {
/* 69 */     if (!itemStack.m_41619_() && 
/* 70 */       entityLiving.m_7655_() == hand) {
/* 71 */       return SwordOptionPose;
/*    */     }
/*    */     
/* 74 */     return HumanoidModel.ArmPose.EMPTY;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\SwordOptionItem$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */