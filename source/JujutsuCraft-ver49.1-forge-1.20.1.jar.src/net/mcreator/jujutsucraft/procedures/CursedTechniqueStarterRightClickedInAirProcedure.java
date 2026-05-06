/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class CursedTechniqueStarterRightClickedInAirProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
/*  16 */     if (entity == null)
/*     */       return; 
/*  18 */     double old_select = 0.0D;
/*  19 */     double old_technique = 0.0D;
/*  20 */     boolean old_second = false;
/*  21 */     if (itemstack.m_41784_().m_128461_("TechniqueName").equals("")) {
/*  22 */       itemstack.m_41714_((Component)Component.m_237113_(((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerSelectCurseTechniqueName));
/*  23 */       itemstack.m_41784_().m_128359_("TechniqueName", ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerSelectCurseTechniqueName);
/*  24 */       itemstack.m_41784_().m_128347_("TechniqueNumber1", ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique);
/*  25 */       itemstack.m_41784_().m_128347_("TechniqueNumber2", ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerSelectCurseTechnique);
/*     */       
/*  27 */       Entity _ent = entity;
/*  28 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  29 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/*  30 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "playsound ui.button.click master @s");
/*     */       }
/*     */       
/*  33 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/*  34 */           _player.m_5661_((Component)Component.m_237113_(itemstack.m_41611_().getString()), true);  }
/*     */       
/*  36 */       boolean _setval = true;
/*  37 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */             capability.noChangeTechnique = _setval;
/*     */             
/*     */             capability.syncPlayerVariables(entity);
/*     */           });
/*  42 */       KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/*  43 */       if (entity instanceof Player) { Player _player = (Player)entity;
/*  44 */         _player.m_36335_().m_41524_(itemstack.m_41720_(), 5); }
/*     */     
/*  46 */     } else if (itemstack.m_41784_().m_128459_("TechniqueNumber1") == ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique || itemstack
/*  47 */       .m_41784_().m_128459_("TechniqueNumber1") == ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2) {
/*  48 */       if (entity.getPersistentData().m_128459_("skill") == 0.0D)
/*  49 */       { if (entity instanceof Player) { Player _player = (Player)entity;
/*  50 */           _player.m_36335_().m_41524_(itemstack.m_41720_(), 1); }
/*     */         
/*  52 */         Entity _ent = entity;
/*  53 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  54 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/*  55 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "playsound ui.button.click master @s");
/*     */         }
/*     */         
/*  58 */         old_second = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).SecondTechnique;
/*     */ 
/*     */         
/*  61 */         boolean bool2 = (itemstack.m_41784_().m_128459_("TechniqueNumber1") != ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique);
/*  62 */         entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */               capability.SecondTechnique = _setval;
/*     */               
/*     */               capability.syncPlayerVariables(entity);
/*     */             });
/*  67 */         old_technique = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique;
/*  68 */         old_select = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerSelectCurseTechnique;
/*     */         
/*  70 */         double d2 = itemstack.m_41784_().m_128459_("TechniqueNumber1");
/*  71 */         entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */               capability.PlayerCurseTechnique = _setval;
/*     */               
/*     */               capability.syncPlayerVariables(entity);
/*     */             });
/*     */         
/*  77 */         d2 = itemstack.m_41784_().m_128459_("TechniqueNumber2");
/*  78 */         entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */               capability.PlayerSelectCurseTechnique = _setval;
/*     */               
/*     */               capability.syncPlayerVariables(entity);
/*     */             });
/*  83 */         StartCursedTechniqueProcedure.execute(world, x, y, z, entity);
/*     */         
/*  85 */         boolean bool1 = old_second;
/*  86 */         entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */               capability.SecondTechnique = _setval;
/*     */               
/*     */               capability.syncPlayerVariables(entity);
/*     */             });
/*     */         
/*  92 */         double d1 = old_technique;
/*  93 */         entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */               capability.PlayerCurseTechnique = _setval;
/*     */               
/*     */               capability.syncPlayerVariables(entity);
/*     */             });
/*     */         
/*  99 */         d1 = old_select;
/* 100 */         entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */               capability.PlayerSelectCurseTechnique = _setval;
/*     */               
/*     */               capability.syncPlayerVariables(entity);
/*     */             });
/*     */         
/* 106 */         boolean _setval = true;
/* 107 */         entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */               capability.noChangeTechnique = _setval;
/*     */               
/*     */               capability.syncPlayerVariables(entity);
/*     */             });
/* 112 */         KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/* 113 */         entity.getPersistentData().m_128379_("PRESS_Z", true);
/* 114 */         if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 115 */             _player.m_5661_((Component)Component.m_237113_(itemstack.m_41611_().getString()), true);  }
/*     */          }
/* 117 */       else { entity.getPersistentData().m_128379_("PRESS_Z", false); }
/*     */     
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueStarterRightClickedInAirProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */