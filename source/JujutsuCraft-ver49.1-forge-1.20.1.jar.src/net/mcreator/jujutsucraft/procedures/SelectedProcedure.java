/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.atomic.AtomicReference;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.advancements.Advancement;
/*     */ import net.minecraft.advancements.AdvancementProgress;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.Container;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.GameType;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.common.capabilities.ForgeCapabilities;
/*     */ import net.minecraftforge.items.IItemHandler;
/*     */ 
/*     */ public class SelectedProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  27 */     if (entity == null)
/*     */       return; 
/*  29 */     ItemStack item_a = ItemStack.f_41583_;
/*     */     
/*  31 */     boolean bool = true;
/*  32 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */           capability.PlayerFlag_A = _setval;
/*     */           
/*     */           capability.syncPlayerVariables(entity);
/*     */         });
/*     */     
/*  38 */     bool = false;
/*  39 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */           capability.PlayerFlag_B = _setval;
/*     */           
/*     */           capability.syncPlayerVariables(entity);
/*     */         });
/*  44 */     if (entity instanceof Player) { Player _player = (Player)entity;
/*  45 */       _player.m_36335_().m_41524_((Item)JujutsucraftModItems.CURSED_TECHNIQUE_CHANGER.get(), 10); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  55 */     if (!(new Object() { public boolean checkGamemode(Entity _ent) { if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent; return (_serverPlayer.f_8941_.m_9290_() == GameType.CREATIVE); }  if (_ent.m_9236_().m_5776_() && _ent instanceof Player) { Player _player = (Player)_ent; return (Minecraft.m_91087_().m_91403_().m_104949_(_player.m_36316_().getId()) != null && Minecraft.m_91087_().m_91403_().m_104949_(_player.m_36316_().getId()).m_105325_() == GameType.CREATIVE); }  return false; } }).checkGamemode(entity)) {
/*     */       
/*  57 */       Entity entity2 = entity;
/*  58 */       if (!entity2.m_9236_().m_5776_() && entity2.m_20194_() != null) {
/*  59 */         entity2.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity2.m_20182_(), entity2.m_20155_(), (entity2.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity2.m_9236_() : null, 4, entity2
/*  60 */               .m_7755_().getString(), entity2.m_5446_(), entity2.m_9236_().m_7654_(), entity2), "clear @s jujutsucraft:cursed_technique_changer 1");
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  65 */     Entity entity1 = entity;
/*  66 */     if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/*  67 */       entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1
/*  68 */             .m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "effect clear @s");
/*     */     }
/*     */ 
/*     */     
/*  72 */     double d = 0.0D;
/*  73 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */           capability.PlayerProfession = _setval;
/*     */           
/*     */           capability.syncPlayerVariables(entity);
/*     */         });
/*  78 */     entity.getPersistentData().m_128347_("select", 0.0D);
/*  79 */     entity.getPersistentData().m_128347_("skill_domain", 0.0D);
/*     */     
/*  81 */     Entity _ent = entity;
/*  82 */     if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  83 */       _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/*  84 */             .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "advancement revoke @s only jujutsucraft:update");
/*     */     }
/*     */     
/*  87 */     if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/*  88 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:update"));
/*  89 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  90 */       if (!_ap.m_8193_()) {
/*  91 */         for (String criteria : _ap.m_8219_()) {
/*  92 */           _player.m_8960_().m_135988_(_adv, criteria);
/*     */         }
/*     */       } }
/*     */     
/*  96 */     String _setval = "";
/*  97 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */           capability.OVERLAY1 = _setval;
/*     */           
/*     */           capability.syncPlayerVariables(entity);
/*     */         });
/*     */     
/* 103 */     _setval = "";
/* 104 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */           capability.OVERLAY2 = _setval;
/*     */           
/*     */           capability.syncPlayerVariables(entity);
/*     */         });
/* 109 */     if (entity instanceof Player) { Player _player = (Player)entity;
/* 110 */       _player.m_6915_(); }
/* 111 */      WhenRespawnProcedure.execute(world, x, y, z, entity);
/* 112 */     if (((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique != 0.0D && 
/* 113 */       entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 114 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:advancement_select_technique"));
/* 115 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 116 */       if (!_ap.m_8193_()) {
/* 117 */         for (String criteria : _ap.m_8219_()) {
/* 118 */           _player.m_8960_().m_135988_(_adv, criteria);
/*     */         }
/*     */       } }
/*     */ 
/*     */     
/* 123 */     AtomicReference<IItemHandler> _iitemhandlerref = new AtomicReference<>();
/* 124 */     Objects.requireNonNull(_iitemhandlerref); entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(_iitemhandlerref::set);
/* 125 */     if (_iitemhandlerref.get() != null)
/* 126 */       for (int _idx = 0; _idx < ((IItemHandler)_iitemhandlerref.get()).getSlots(); _idx++) {
/* 127 */         ItemStack itemstackiterator = ((IItemHandler)_iitemhandlerref.get()).getStackInSlot(_idx).m_41777_();
/* 128 */         item_a = ((IItemHandler)_iitemhandlerref.get()).getStackInSlot(_idx);
/* 129 */         if (item_a.m_41784_().m_128441_("DistributionItem") && 
/* 130 */           item_a.m_41784_().m_128471_("DistributionItem") && 
/* 131 */           entity instanceof Player) { Player _player = (Player)entity;
/* 132 */           ItemStack _stktoremove = item_a;
/* 133 */           _player.m_150109_().m_36022_(p -> (_stktoremove.m_41720_() == p.m_41720_()), item_a.m_41613_(), (Container)_player.f_36095_.m_39730_()); }
/*     */       
/*     */       }  
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SelectedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */