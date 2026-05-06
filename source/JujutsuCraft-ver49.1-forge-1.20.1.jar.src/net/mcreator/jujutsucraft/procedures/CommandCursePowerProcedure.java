/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import com.mojang.brigadier.arguments.DoubleArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.commands.arguments.EntityArgument;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ 
/*    */ public class CommandCursePowerProcedure
/*    */ {
/*    */   public static void execute(CommandContext<CommandSourceStack> arguments) {
/*    */     try {
/* 16 */       for (Entity entityiterator : EntityArgument.m_91461_(arguments, "target")) {
/*    */ 
/*    */         
/* 19 */         double _setval = ((JujutsucraftModVariables.PlayerVariables)entityiterator.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCursePower + DoubleArgumentType.getDouble(arguments, "amount");
/* 20 */         entityiterator.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */               capability.PlayerCursePower = _setval;
/*    */               
/*    */               capability.syncPlayerVariables(entityiterator);
/*    */             });
/*    */       } 
/* 26 */     } catch (CommandSyntaxException e) {
/* 27 */       e.printStackTrace();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CommandCursePowerProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */