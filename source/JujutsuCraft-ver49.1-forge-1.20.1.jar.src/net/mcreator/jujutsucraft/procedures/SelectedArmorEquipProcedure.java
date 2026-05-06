/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraftforge.items.IItemHandler;
/*     */ import net.minecraftforge.items.IItemHandlerModifiable;
/*     */ import net.minecraftforge.items.ItemHandlerHelper;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SelectedArmorEquipProcedure
/*     */ {
/*     */   public static void execute(Entity entity, ItemStack armor_chest, ItemStack armor_feet, ItemStack armor_head, ItemStack armor_legs, ItemStack other_item1, ItemStack other_item2, ItemStack weapon_mainhand, ItemStack weapon_offhand) {
/*  17 */     if (entity == null)
/*     */       return; 
/*  19 */     ItemStack item5_old = ItemStack.f_41583_;
/*  20 */     ItemStack item6_old = ItemStack.f_41583_;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 129 */     if (entity instanceof Player) { Player _player = (Player)entity;
/* 130 */       ItemStack _setstack = ReturnSelectedItemProcedure.execute(weapon_mainhand).m_41777_();
/* 131 */       _setstack.m_41764_(Math.max(weapon_mainhand.m_41613_(), 1));
/* 132 */       ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*     */     
/* 134 */     if (entity instanceof Player) { Player _player = (Player)entity;
/* 135 */       ItemStack _setstack = ReturnSelectedItemProcedure.execute(weapon_offhand).m_41777_();
/* 136 */       _setstack.m_41764_(Math.max(weapon_offhand.m_41613_(), 1));
/* 137 */       ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*     */     
/* 139 */     if (entity instanceof Player) { Player _player = (Player)entity;
/* 140 */       ItemStack _setstack = ReturnSelectedItemProcedure.execute(armor_head).m_41777_();
/* 141 */       _setstack.m_41764_(Math.max(armor_head.m_41613_(), 1));
/* 142 */       ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*     */     
/* 144 */     if (entity instanceof Player) { Player _player = (Player)entity;
/* 145 */       ItemStack _setstack = ReturnSelectedItemProcedure.execute(armor_chest).m_41777_();
/* 146 */       _setstack.m_41764_(Math.max(armor_chest.m_41613_(), 1));
/* 147 */       ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*     */     
/* 149 */     if (entity instanceof Player) { Player _player = (Player)entity;
/* 150 */       ItemStack _setstack = ReturnSelectedItemProcedure.execute(armor_legs).m_41777_();
/* 151 */       _setstack.m_41764_(Math.max(armor_legs.m_41613_(), 1));
/* 152 */       ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*     */     
/* 154 */     if (entity instanceof Player) { Player _player = (Player)entity;
/* 155 */       ItemStack _setstack = ReturnSelectedItemProcedure.execute(armor_feet).m_41777_();
/* 156 */       _setstack.m_41764_(Math.max(armor_feet.m_41613_(), 1));
/* 157 */       ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*     */ 
/*     */     
/* 160 */     if (entity instanceof Player) { Player _player = (Player)entity;
/* 161 */       ItemStack _setstack = ReturnSelectedItemProcedure.execute(other_item1).m_41777_();
/* 162 */       _setstack.m_41764_(Math.max(other_item1.m_41613_(), 1));
/* 163 */       ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*     */     
/* 165 */     if (entity instanceof Player) { Player _player = (Player)entity;
/* 166 */       ItemStack _setstack = ReturnSelectedItemProcedure.execute(other_item2).m_41777_();
/* 167 */       _setstack.m_41764_(Math.max(other_item2.m_41613_(), 1));
/* 168 */       ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*     */   
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SelectedArmorEquipProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */