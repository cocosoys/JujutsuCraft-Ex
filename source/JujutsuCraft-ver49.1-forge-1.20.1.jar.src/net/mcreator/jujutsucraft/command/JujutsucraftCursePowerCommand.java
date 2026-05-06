/*    */ package net.mcreator.jujutsucraft.command;
/*    */ 
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.DoubleArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.mcreator.jujutsucraft.procedures.CommandCursePowerProcedure;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.commands.Commands;
/*    */ import net.minecraft.commands.arguments.EntityArgument;
/*    */ import net.minecraft.core.Direction;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraftforge.common.util.FakePlayer;
/*    */ import net.minecraftforge.common.util.FakePlayerFactory;
/*    */ import net.minecraftforge.event.RegisterCommandsEvent;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class JujutsucraftCursePowerCommand {
/*    */   @SubscribeEvent
/*    */   public static void registerCommand(RegisterCommandsEvent event) {
/* 26 */     event.getDispatcher()
/* 27 */       .register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.m_82127_("jjc_cursepower").requires(s -> s.m_6761_(2))).then(Commands.m_82129_("amount", (ArgumentType)DoubleArgumentType.doubleArg()).then(Commands.m_82129_("target", (ArgumentType)EntityArgument.m_91470_()).executes(arguments -> {
/*    */                 FakePlayer fakePlayer;
/*    */                 Level world = ((CommandSourceStack)arguments.getSource()).getUnsidedLevel();
/*    */                 double x = ((CommandSourceStack)arguments.getSource()).m_81371_().m_7096_();
/*    */                 double y = ((CommandSourceStack)arguments.getSource()).m_81371_().m_7098_();
/*    */                 double z = ((CommandSourceStack)arguments.getSource()).m_81371_().m_7094_();
/*    */                 Entity entity = ((CommandSourceStack)arguments.getSource()).m_81373_();
/*    */                 if (entity == null && world instanceof ServerLevel) {
/*    */                   ServerLevel _servLevel = (ServerLevel)world;
/*    */                   fakePlayer = FakePlayerFactory.getMinecraft(_servLevel);
/*    */                 } 
/*    */                 Direction direction = Direction.DOWN;
/*    */                 if (fakePlayer != null)
/*    */                   direction = fakePlayer.m_6350_(); 
/*    */                 CommandCursePowerProcedure.execute(arguments);
/*    */                 return 0;
/*    */               }))));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\command\JujutsucraftCursePowerCommand.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */