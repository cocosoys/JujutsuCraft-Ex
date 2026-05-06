/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.text.SimpleDateFormat;
/*    */ import java.util.Calendar;
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.tags.ItemTags;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.Items;
/*    */ import net.minecraft.world.level.block.Blocks;
/*    */ import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class WhenItemPicksUpProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onPickup(EntityItemPickupEvent event) {
/* 29 */     execute((Event)event, (Entity)event.getEntity(), event.getItem().m_32055_());
/*    */   }
/*    */   
/*    */   public static void execute(Entity entity, ItemStack itemstack) {
/* 33 */     execute(null, entity, itemstack);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, Entity entity, ItemStack itemstack) {
/* 37 */     if (entity == null)
/*    */       return; 
/* 39 */     double mode = 0.0D;
/* 40 */     String dd = "";
/* 41 */     String MM = "";
/* 42 */     String pattern = "";
/* 43 */     String yyyy = "";
/* 44 */     String str1 = "";
/* 45 */     if (!entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo"))) && !entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:not_living")))) {
/* 46 */       if (itemstack.m_41720_() instanceof net.minecraft.world.item.SwordItem || itemstack.m_41720_() instanceof net.minecraft.world.item.TridentItem || itemstack.m_41720_() instanceof net.minecraft.world.item.BowItem || itemstack.m_204117_(ItemTags.create(new ResourceLocation("forge:sword"))) || itemstack
/* 47 */         .m_204117_(ItemTags.create(new ResourceLocation("forge:rifle"))) || itemstack.m_204117_(ItemTags.create(new ResourceLocation("forge:bow"))) || itemstack.m_41720_() == Blocks.f_50272_.m_5456_() || itemstack
/* 48 */         .m_41720_() == Blocks.f_50447_.m_5456_() || itemstack.m_41720_() == Blocks.f_50448_.m_5456_() || itemstack.m_41720_() == Items.f_42657_ || itemstack.m_41720_() == Items.f_42448_ || itemstack
/* 49 */         .m_41720_() == Blocks.f_50085_.m_5456_() || itemstack.m_41720_() == Blocks.f_50312_.m_5456_() || itemstack.m_41720_() == Blocks.f_50070_.m_5456_()) {
/* 50 */         str1 = "jujutsu.message.higuruma12";
/* 51 */         mode = 2.0D;
/* 52 */       } else if (itemstack.m_41720_() == Items.f_42403_ || itemstack.m_41720_() == Items.f_42613_ || itemstack.m_41720_() == Items.f_42729_ || itemstack.m_41720_() == Blocks.f_50724_.m_5456_() || itemstack
/* 53 */         .m_41720_() == Items.f_42555_ || itemstack.m_41720_() == Blocks.f_50077_.m_5456_() || itemstack.m_41720_() == Items.f_42693_ || itemstack.m_204117_(ItemTags.create(new ResourceLocation("minecraft:beds")))) {
/* 54 */         str1 = "jujutsu.message.higuruma12_2";
/* 55 */         mode = 1.0D;
/*    */       } 
/* 57 */       if (mode != 0.0D && (
/* 58 */         entity.getPersistentData().m_128461_("crime4").isEmpty() || Math.random() < 0.1D)) {
/* 59 */         pattern = Component.m_237115_("jujutsu.message.higuruma_date").getString();
/* 60 */         yyyy = (new SimpleDateFormat("yyyy")).format(Calendar.getInstance().getTime());
/* 61 */         MM = (new SimpleDateFormat("MM")).format(Calendar.getInstance().getTime());
/* 62 */         dd = (new SimpleDateFormat("dd")).format(Calendar.getInstance().getTime());
/* 63 */         entity.getPersistentData().m_128359_("crime4", 
/* 64 */             Component.m_237115_("jujutsu.message.higuruma10").getString().replace("[guilt]", 
/* 65 */               Component.m_237115_(str1).getString().replace("[item]", ((mode == 1.0D) ? "§4" : "") + ((mode == 1.0D) ? "§4" : "")))
/* 66 */             .replace("[date]", pattern.replace("yyyy", yyyy).replace("MM", GetMonthProcedure.execute(MM)).replace("dd", dd)));
/*    */       } 
/*    */       
/* 69 */       if (entity.getPersistentData().m_128461_("crime2").contains(itemstack.m_41611_().getString()))
/* 70 */         entity.getPersistentData().m_128359_("crime2", ""); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenItemPicksUpProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */