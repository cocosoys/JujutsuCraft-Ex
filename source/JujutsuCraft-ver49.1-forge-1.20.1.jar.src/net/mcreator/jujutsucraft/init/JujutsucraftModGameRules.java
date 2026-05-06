/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import net.minecraft.world.level.GameRules;
/*    */ import net.minecraftforge.fml.common.Mod;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
/*    */ public class JujutsucraftModGameRules
/*    */ {
/* 13 */   public static final GameRules.Key<GameRules.BooleanValue> JUJUTSUPVP = GameRules.m_46189_("jujutsuPVP", GameRules.Category.PLAYER, GameRules.BooleanValue.m_46250_(true));
/* 14 */   public static final GameRules.Key<GameRules.IntegerValue> JUJUTSUUPGRADEDIFFICULTY = GameRules.m_46189_("jujutsuUpgradeDifficulty", GameRules.Category.PLAYER, GameRules.IntegerValue.m_46312_(2));
/* 15 */   public static final GameRules.Key<GameRules.BooleanValue> JUJUTSU_GAIN_FAME = GameRules.m_46189_("jujutsuGainFame", GameRules.Category.PLAYER, GameRules.BooleanValue.m_46250_(true));
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModGameRules.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */