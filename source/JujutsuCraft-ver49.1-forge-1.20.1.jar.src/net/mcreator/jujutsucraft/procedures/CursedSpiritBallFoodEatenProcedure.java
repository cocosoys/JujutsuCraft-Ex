/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.resources.ResourceKey;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class CursedSpiritBallFoodEatenProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
/*     */     LevelAccessor levelAccessor;
/*  31 */     if (entity == null)
/*     */       return; 
/*  33 */     String STR1 = "";
/*  34 */     double NUM1 = 0.0D;
/*  35 */     double y_pos = 0.0D;
/*  36 */     double x_pos = 0.0D;
/*  37 */     double z_pos = 0.0D;
/*  38 */     boolean logic_a = false;
/*  39 */     itemstack.m_41774_(1);
/*  40 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  41 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19610_, 10, 0, false, false));  }
/*  42 */      if (itemstack.m_41784_().m_128461_("owner_name_data").equals(entity.m_5446_().getString()) && (((JujutsucraftModVariables.PlayerVariables)entity
/*  43 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 18.0D || ((JujutsucraftModVariables.PlayerVariables)entity
/*  44 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 18.0D))
/*  45 */     { x_pos = 0.0D;
/*  46 */       z_pos = 0.0D;
/*     */       
/*  48 */       Entity _ent = entity;
/*  49 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  50 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent
/*  51 */               .m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent
/*  52 */               .m_9236_().m_7654_(), _ent), "execute in jujutsucraft:cursed_spirit_manipulation_dimension run forceload add " + 
/*  53 */             Math.round(x_pos) + " " + Math.round(z_pos) + " " + Math.round(x_pos) + " " + Math.round(z_pos));
/*     */       }
/*     */       
/*  56 */       if (entity.getPersistentData().m_128459_("friend_num") == 0.0D) {
/*  57 */         entity.getPersistentData().m_128347_("friend_num", Math.random());
/*     */       }
/*  59 */       if (world instanceof ServerLevel) { ServerLevel _origLevel = (ServerLevel)world;
/*  60 */         LevelAccessor _worldorig = world;
/*  61 */         ServerLevel serverLevel1 = _origLevel.m_7654_().m_129880_(ResourceKey.m_135785_(Registries.f_256858_, new ResourceLocation("jujutsucraft:cursed_spirit_manipulation_dimension")));
/*  62 */         if (serverLevel1 != null) {
/*     */           
/*  64 */           Vec3 _center = new Vec3(x_pos, itemstack.m_41784_().m_128459_("y_data"), z_pos);
/*  65 */           List<Entity> _entfound = serverLevel1.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(0.5D), e -> true);
/*  66 */           for (Entity entityiterator : _entfound) {
/*  67 */             if (entity != entityiterator && 
/*  68 */               itemstack.m_41784_().m_128461_("name_data").equals(entityiterator.m_5446_().getString()) && entityiterator.m_6084_() && entity
/*  69 */               .getPersistentData().m_128459_("friend_num") != entityiterator.getPersistentData().m_128459_("friend_num_worker")) {
/*  70 */               NUM1 = 0.0D;
/*  71 */               for (int index0 = 0; index0 < 10000; index0++) {
/*  72 */                 NUM1++;
/*  73 */                 STR1 = "data_cursed_spirit_manipulation" + Math.round(NUM1);
/*  74 */                 if (entity.getPersistentData().m_128459_(STR1) == 0.0D || entity.getPersistentData().m_128461_(STR1 + "_name").equals(itemstack.m_41784_().m_128461_("name_data"))) {
/*  75 */                   entity.getPersistentData().m_128347_(STR1, itemstack.m_41784_().m_128459_("y_data"));
/*  76 */                   entity.getPersistentData().m_128359_(STR1 + "_name", itemstack.m_41784_().m_128461_("name_data"));
/*     */                   break;
/*     */                 } 
/*     */               } 
/*  80 */               entityiterator.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/*  81 */               entityiterator.getPersistentData().m_128347_("friend_num", entity.getPersistentData().m_128459_("friend_num"));
/*  82 */               entityiterator.getPersistentData().m_128347_("friend_num_worker", entity.getPersistentData().m_128459_("friend_num"));
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */           
/*  88 */           logic_a = false;
/*  89 */           entity.getPersistentData().m_128347_(STR1 + "_num", 0.0D);
/*     */           
/*  91 */           _center = new Vec3(x_pos, itemstack.m_41784_().m_128459_("y_data"), z_pos);
/*  92 */           _entfound = serverLevel1.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(0.5D), e -> true);
/*  93 */           for (Entity entityiterator : _entfound) {
/*  94 */             if (entity != entityiterator && 
/*  95 */               itemstack.m_41784_().m_128461_("name_data").equals(entityiterator.m_5446_().getString()) && entityiterator.m_6084_() && entity
/*  96 */               .getPersistentData().m_128459_("friend_num") == entityiterator.getPersistentData().m_128459_("friend_num_worker")) {
/*  97 */               entity.getPersistentData().m_128347_(STR1 + "_num", entity.getPersistentData().m_128459_(STR1 + "_num") + 1.0D);
/*     */             }
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 103 */         levelAccessor = _worldorig; }
/*     */ 
/*     */       
/* 106 */       boolean _setval = true;
/* 107 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */             capability.noChangeTechnique = _setval;
/*     */             
/*     */             capability.syncPlayerVariables(entity);
/*     */           });
/* 112 */       KeyChangeTechniqueOnKeyPressedProcedure.execute(levelAccessor, x, y, z, entity); }
/*     */     
/* 114 */     else if (((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCursePowerFormer > 0.0D && 
/* 115 */       entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_()) {
/* 116 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19614_, 299, 19));
/*     */       } }
/*     */     
/* 119 */     if (levelAccessor instanceof Level) { Level _level = (Level)levelAccessor;
/* 120 */       if (!_level.m_5776_()) {
/* 121 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.burp")), SoundSource.NEUTRAL, 1.0F, 0.5F);
/*     */       } else {
/* 123 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.burp")), SoundSource.NEUTRAL, 1.0F, 0.5F, false);
/*     */       }  }
/*     */     
/* 126 */     LivingEntity _livEnt = (LivingEntity)entity; if (itemstack.m_41720_() == ((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_())
/* 127 */     { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 128 */         _entity.m_21011_(InteractionHand.MAIN_HAND, true); }  }
/* 129 */     else { LivingEntity livingEntity = (LivingEntity)entity; if (itemstack.m_41720_() == ((entity instanceof LivingEntity) ? livingEntity.m_21206_() : ItemStack.f_41583_).m_41720_() && 
/* 130 */         entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 131 */         _entity.m_21011_(InteractionHand.OFF_HAND, true); }
/*     */        }
/* 133 */      if (entity instanceof Player) { Player _player = (Player)entity;
/* 134 */       _player.m_36335_().m_41524_(itemstack.m_41720_(), 1); }
/*     */   
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedSpiritBallFoodEatenProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */