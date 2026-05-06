/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import com.mojang.brigadier.arguments.DoubleArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.commands.arguments.EntityArgument;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class CommandHealProcedure
/*    */ {
/*    */   public static void execute(CommandContext<CommandSourceStack> arguments) {
/*    */     try {
/* 15 */       for (Entity entityiterator : EntityArgument.m_91461_(arguments, "target")) {
/* 16 */         if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator;
/* 17 */           LivingEntity _livEnt = (LivingEntity)entityiterator; _entity.m_21153_((float)(((entityiterator instanceof LivingEntity) ? _livEnt.m_21223_() : -1.0F) + DoubleArgumentType.getDouble(arguments, "amount"))); } 
/*    */       } 
/* 19 */     } catch (CommandSyntaxException e) {
/* 20 */       e.printStackTrace();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CommandHealProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */