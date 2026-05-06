/*    */ package net.mcreator.jujutsucraft.command;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.mcreator.jujutsucraft.procedures.SummonVillagersProcedure;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.commands.Commands;
/*    */ import net.minecraft.core.Direction;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.common.util.FakePlayer;
/*    */ import net.minecraftforge.common.util.FakePlayerFactory;
/*    */ import net.minecraftforge.event.RegisterCommandsEvent;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class CommandVillagersCommand {
/*    */   @SubscribeEvent
/*    */   public static void registerCommand(RegisterCommandsEvent event) {
/* 23 */     event.getDispatcher().register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.m_82127_("villagers").requires(s -> s.m_6761_(2))).executes(arguments -> {
/*    */             FakePlayer fakePlayer;
/*    */             Level world = ((CommandSourceStack)arguments.getSource()).getUnsidedLevel();
/*    */             double x = ((CommandSourceStack)arguments.getSource()).m_81371_().m_7096_();
/*    */             double y = ((CommandSourceStack)arguments.getSource()).m_81371_().m_7098_();
/*    */             double z = ((CommandSourceStack)arguments.getSource()).m_81371_().m_7094_();
/*    */             Entity entity = ((CommandSourceStack)arguments.getSource()).m_81373_();
/*    */             if (entity == null && world instanceof ServerLevel) {
/*    */               ServerLevel _servLevel = (ServerLevel)world;
/*    */               fakePlayer = FakePlayerFactory.getMinecraft(_servLevel);
/*    */             } 
/*    */             Direction direction = Direction.DOWN;
/*    */             if (fakePlayer != null)
/*    */               direction = fakePlayer.m_6350_(); 
/*    */             SummonVillagersProcedure.execute((LevelAccessor)world, x, y, z);
/*    */             return 0;
/*    */           }));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\command\CommandVillagersCommand.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */