/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import com.mojang.brigadier.arguments.StringArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AnswerJudgemanProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, CommandContext<CommandSourceStack> arguments, Entity entity) {
/* 24 */     if (entity == null)
/*    */       return; 
/* 26 */     double x_dis = 0.0D;
/* 27 */     double distance = 0.0D;
/* 28 */     double range = 0.0D;
/* 29 */     double z_dis = 0.0D;
/* 30 */     double y_dis = 0.0D;
/* 31 */     boolean answered = false;
/* 32 */     Entity to_entity = null;
/* 33 */     String str_answer = "";
/* 34 */     to_entity = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("JUDGE_ENTITY"));
/* 35 */     if (to_entity instanceof LivingEntity) {
/* 36 */       entity.getPersistentData().m_128359_("JUDGE_ENTITY", "");
/* 37 */       entity.getPersistentData().m_128473_("JUDGE_ENTITY");
/* 38 */       if (to_entity instanceof LivingEntity) { LivingEntity _livEnt5 = (LivingEntity)to_entity; if (!_livEnt5.m_21023_((MobEffect)JujutsucraftModMobEffects.DOMAIN_EXPANSION.get()))
/*    */           return;  }
/*    */       else { return; }
/* 41 */        if (to_entity.getPersistentData().m_128471_("Failed")) {
/*    */         return;
/*    */       }
/* 44 */       if (to_entity.getPersistentData().m_128459_("skill") == 2719.0D) {
/*    */         return;
/*    */       }
/* 47 */       answered = true;
/* 48 */       if (StringArgumentType.getString(arguments, "answer").equals("plea_silent")) {
/* 49 */         str_answer = Component.m_237115_("jujutsu.message.higuruma_answer1").getString();
/* 50 */       } else if (StringArgumentType.getString(arguments, "answer").equals("plea_confess")) {
/* 51 */         str_answer = Component.m_237115_("jujutsu.message.higuruma_answer2").getString();
/* 52 */         ResetCounterProcedure.execute(to_entity);
/* 53 */         if (to_entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)to_entity; if (!_entity.m_9236_().m_5776_())
/* 54 */             _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get(), 2147483647, 0, false, false));  }
/* 55 */          to_entity.getPersistentData().m_128347_("skill", 2719.0D);
/* 56 */         to_entity.getPersistentData().m_128347_("cnt3", 20.0D);
/* 57 */         if (to_entity.getPersistentData().m_128459_("x_power") <= 100.0D) {
/* 58 */           to_entity.getPersistentData().m_128347_("x_power", 100.0D);
/*    */         } else {
/* 60 */           to_entity.getPersistentData().m_128347_("x_power", Math.max(to_entity.getPersistentData().m_128459_("x_power") - 15.0D, 15.0D));
/*    */         } 
/* 62 */       } else if (StringArgumentType.getString(arguments, "answer").equals("plea_deny")) {
/* 63 */         str_answer = Component.m_237115_("jujutsu.message.higuruma_answer3").getString();
/* 64 */         if (to_entity.getPersistentData().m_128459_("x_power") <= 100.0D) {
/* 65 */           if (Math.random() < 0.2D) {
/* 66 */             to_entity.getPersistentData().m_128347_("x_power", 0.0D);
/*    */           } else {
/* 68 */             to_entity.getPersistentData().m_128347_("x_power", 100.0D);
/*    */           }
/*    */         
/* 71 */         } else if (Math.random() < 0.1D) {
/* 72 */           to_entity.getPersistentData().m_128347_("x_power", 0.0D);
/*    */         } else {
/* 74 */           to_entity.getPersistentData().m_128347_("x_power", to_entity.getPersistentData().m_128459_("x_power") + 30.0D);
/*    */         } 
/*    */       } else {
/*    */         
/* 78 */         answered = false;
/*    */       } 
/* 80 */       if (answered) {
/* 81 */         if (to_entity instanceof net.mcreator.jujutsucraft.entity.HigurumaHiromiEntity) {
/* 82 */           to_entity.getPersistentData().m_128347_("cnt_x3", 140.0D);
/*    */         }
/* 84 */         range = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius * 2.0D;
/*    */         
/* 86 */         Vec3 _center = new Vec3(to_entity.getPersistentData().m_128459_("x_pos_doma"), to_entity.getPersistentData().m_128459_("y_pos_doma"), to_entity.getPersistentData().m_128459_("z_pos_doma"));
/* 87 */         List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(range / 2.0D), e -> true);
/* 88 */         for (Entity entityiterator : _entfound) {
/* 89 */           if (!(entityiterator instanceof Player)) {
/*    */             continue;
/*    */           }
/* 92 */           x_dis = to_entity.getPersistentData().m_128459_("x_pos_doma") - entityiterator.m_20185_();
/* 93 */           y_dis = to_entity.getPersistentData().m_128459_("y_pos_doma") - entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D;
/* 94 */           z_dis = to_entity.getPersistentData().m_128459_("z_pos_doma") - entityiterator.m_20189_();
/* 95 */           distance = x_dis * x_dis + y_dis * y_dis + z_dis * z_dis;
/* 96 */           if (distance < range * 0.5D * range * 0.5D && 
/* 97 */             entityiterator instanceof Player) { Player _player = (Player)entityiterator; if (!_player.m_9236_().m_5776_())
/* 98 */               _player.m_5661_((Component)Component.m_237113_(entity.m_5446_().getString() + " -> §l\"" + entity.m_5446_().getString() + "\""), false);  }
/*    */         
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AnswerJudgemanProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */