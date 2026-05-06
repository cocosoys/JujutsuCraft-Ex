/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import io.netty.buffer.Unpooled;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.mcreator.jujutsucraft.world.inventory.SelectTechniqueMenu;
/*     */ import net.minecraft.advancements.Advancement;
/*     */ import net.minecraft.advancements.AdvancementProgress;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.network.FriendlyByteBuf;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.MenuProvider;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.player.Inventory;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.inventory.AbstractContainerMenu;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.level.GameType;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.network.NetworkHooks;
/*     */ 
/*     */ 
/*     */ public class ChangeCursedTechniqueRightClickedInAirProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  32 */     if (entity == null)
/*     */       return; 
/*  34 */     if (ReturnConfigForceRandomCursedTechniqueProcedure.execute() && 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  43 */       !(new Object() { public boolean checkGamemode(Entity _ent) { if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent; return (_serverPlayer.f_8941_.m_9290_() == GameType.CREATIVE); }  if (_ent.m_9236_().m_5776_() && _ent instanceof Player) { Player _player = (Player)_ent; return (Minecraft.m_91087_().m_91403_().m_104949_(_player.m_36316_().getId()) != null && Minecraft.m_91087_().m_91403_().m_104949_(_player.m_36316_().getId()).m_105325_() == GameType.CREATIVE); }  return false; } }).checkGamemode(entity))
/*     */     
/*  45 */     { double d1 = 0.0D;
/*  46 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */             capability.PlayerCurseTechnique = _setval;
/*     */             
/*     */             capability.syncPlayerVariables(entity);
/*     */           });
/*     */       
/*  52 */       boolean bool = true;
/*  53 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */             capability.PlayerFlag_A = _setval;
/*     */             
/*     */             capability.syncPlayerVariables(entity);
/*     */           });
/*     */       
/*  59 */       bool = false;
/*  60 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */             capability.PlayerFlag_B = _setval;
/*     */             
/*     */             capability.syncPlayerVariables(entity);
/*     */           });
/*  65 */       if (entity instanceof Player) { Player _player = (Player)entity;
/*  66 */         _player.m_36335_().m_41524_((Item)JujutsucraftModItems.CURSED_TECHNIQUE_CHANGER.get(), 10); }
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
/*  77 */       if (!(new Object() { public boolean checkGamemode(Entity _ent) { if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent; return (_serverPlayer.f_8941_.m_9290_() == GameType.CREATIVE); }  if (_ent.m_9236_().m_5776_() && _ent instanceof Player) { Player _player = (Player)_ent; return (Minecraft.m_91087_().m_91403_().m_104949_(_player.m_36316_().getId()) != null && Minecraft.m_91087_().m_91403_().m_104949_(_player.m_36316_().getId()).m_105325_() == GameType.CREATIVE); }  return false; } }).checkGamemode(entity)) {
/*     */         
/*  79 */         Entity entity1 = entity;
/*  80 */         if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/*  81 */           entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1
/*  82 */                 .m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "clear @s jujutsucraft:cursed_technique_changer 1");
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/*  87 */       Entity _ent = entity;
/*  88 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  89 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/*  90 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "effect clear @s");
/*     */       }
/*     */       
/*  93 */       entity.getPersistentData().m_128347_("select", 0.0D);
/*  94 */       entity.getPersistentData().m_128347_("skill_domain", 0.0D);
/*     */       
/*  96 */       _ent = entity;
/*  97 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  98 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/*  99 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "advancement revoke @s only jujutsucraft:update");
/*     */       }
/*     */       
/* 102 */       if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 103 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:update"));
/* 104 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 105 */         if (!_ap.m_8193_()) {
/* 106 */           for (String criteria : _ap.m_8219_()) {
/* 107 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }
/*     */         } }
/*     */       
/* 111 */       String str = "";
/* 112 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */             capability.OVERLAY1 = _setval;
/*     */             
/*     */             capability.syncPlayerVariables(entity);
/*     */           });
/*     */       
/* 118 */       str = "";
/* 119 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */             capability.OVERLAY2 = _setval;
/*     */             
/*     */             capability.syncPlayerVariables(entity);
/*     */           });
/*     */       
/* 125 */       double _setval = 0.0D;
/* 126 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */             capability.PlayerProfession = _setval;
/*     */             
/*     */             capability.syncPlayerVariables(entity);
/*     */           });
/* 131 */       WhenRespawnProcedure.execute(world, x, y, z, entity);
/* 132 */       if (((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique != 0.0D && 
/* 133 */         entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 134 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:advancement_select_technique"));
/* 135 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 136 */         if (!_ap.m_8193_()) {
/* 137 */           for (String criteria : _ap.m_8219_()) {
/* 138 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }
/*     */         } }
/*     */       
/*     */        }
/* 143 */     else if (entity instanceof ServerPlayer) { ServerPlayer _ent = (ServerPlayer)entity;
/* 144 */       final BlockPos _bpos = BlockPos.m_274561_(x, y, z);
/* 145 */       NetworkHooks.openScreen(_ent, new MenuProvider()
/*     */           {
/*     */             public Component m_5446_() {
/* 148 */               return (Component)Component.m_237113_("SelectTechnique");
/*     */             }
/*     */ 
/*     */             
/*     */             public AbstractContainerMenu m_7208_(int id, Inventory inventory, Player player) {
/* 153 */               return (AbstractContainerMenu)new SelectTechniqueMenu(id, inventory, (new FriendlyByteBuf(Unpooled.buffer())).m_130064_(_bpos));
/*     */             }
/*     */           }_bpos); }
/*     */   
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ChangeCursedTechniqueRightClickedInAirProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */