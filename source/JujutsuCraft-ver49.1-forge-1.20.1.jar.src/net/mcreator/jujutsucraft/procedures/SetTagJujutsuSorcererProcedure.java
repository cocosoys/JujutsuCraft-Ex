/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.Comparator;
/*     */ import net.mcreator.jujutsucraft.entity.GojoSatoruEntity;
/*     */ import net.mcreator.jujutsucraft.entity.SukunaFushiguroEntity;
/*     */ import net.mcreator.jujutsucraft.entity.SukunaPerfectEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.ItemLike;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Blocks;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SetTagJujutsuSorcererProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  27 */     if (entity == null)
/*     */       return; 
/*  29 */     SetTagProcedure.execute(world, entity);
/*  30 */     entity.getPersistentData().m_128379_("JujutsuSorcerer", true);
/*  31 */     if (entity instanceof net.mcreator.jujutsucraft.entity.TodoAoiEntity) {
/*  32 */       entity.getPersistentData().m_128347_("IQ", 530000.0D);
/*     */     }
/*  34 */     if (entity instanceof net.mcreator.jujutsucraft.entity.MeiMeiEntity) {
/*  35 */       SummonCrowProcedure.execute(world, x, y, z, entity);
/*     */     }
/*  37 */     if (entity instanceof GojoSatoruEntity) {
/*  38 */       if (!world.m_6443_(SukunaFushiguroEntity.class, AABB.m_165882_(new Vec3(x, y, z), 64.0D, 64.0D, 64.0D), e -> true).isEmpty() || 
/*  39 */         !world.m_6443_(SukunaPerfectEntity.class, AABB.m_165882_(new Vec3(x, y, z), 64.0D, 64.0D, 64.0D), e -> true).isEmpty())
/*     */       
/*  41 */       { Entity _ent = entity;
/*  42 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  43 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/*  44 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "item replace entity @s armor.head with air");
/*     */         }
/*     */ 
/*     */         
/*  48 */         Entity _entity = entity;
/*  49 */         if (_entity instanceof Player) { Player _player = (Player)_entity;
/*  50 */           (_player.m_150109_()).f_35975_.set(3, ItemStack.f_41583_);
/*  51 */           _player.m_150109_().m_6596_(); }
/*  52 */         else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/*  53 */           _living.m_8061_(EquipmentSlot.HEAD, ItemStack.f_41583_); }
/*     */ 
/*     */ 
/*     */         
/*  57 */         _entity = entity;
/*  58 */         if (_entity instanceof Player) { Player _player = (Player)_entity;
/*  59 */           (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)Blocks.f_50016_));
/*  60 */           _player.m_150109_().m_6596_(); }
/*  61 */         else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/*  62 */           _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)Blocks.f_50016_)); }
/*     */ 
/*     */ 
/*     */         
/*  66 */         _entity = entity;
/*  67 */         if (_entity instanceof Player) { Player _player = (Player)_entity;
/*  68 */           (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_FUSHIGURO_TOJI_CHESTPLATE.get()));
/*  69 */           _player.m_150109_().m_6596_(); }
/*  70 */         else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/*  71 */           _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_FUSHIGURO_TOJI_CHESTPLATE.get())); }
/*     */ 
/*     */ 
/*     */         
/*  75 */         _entity = entity;
/*  76 */         if (_entity instanceof Player) { Player _player = (Player)_entity;
/*  77 */           (_player.m_150109_()).f_35975_.set(1, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_FUSHIGURO_TOJI_LEGGINGS.get()));
/*  78 */           _player.m_150109_().m_6596_(); }
/*  79 */         else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/*  80 */           _living.m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_FUSHIGURO_TOJI_LEGGINGS.get())); }
/*     */ 
/*     */ 
/*     */         
/*  84 */         _entity = entity;
/*  85 */         if (_entity instanceof Player) { Player _player = (Player)_entity;
/*  86 */           (_player.m_150109_()).f_35975_.set(0, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_BOOTS.get()));
/*  87 */           _player.m_150109_().m_6596_(); }
/*  88 */         else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/*  89 */           _living.m_8061_(EquipmentSlot.FEET, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_BOOTS.get())); }
/*     */ 
/*     */         
/*  92 */         if (world.m_6443_(SukunaPerfectEntity.class, AABB.m_165882_(new Vec3(x, y, z), 48.0D, 48.0D, 48.0D), e -> true).isEmpty()) {
/*  93 */           if (!world.m_6443_(SukunaFushiguroEntity.class, AABB.m_165882_(new Vec3(x, y, z), 48.0D, 48.0D, 48.0D), e -> true).isEmpty())
/*     */           
/*     */           { 
/*     */ 
/*     */             
/*  98 */             Entity entity1 = world.m_6443_(SukunaFushiguroEntity.class, AABB.m_165882_(new Vec3(x, y, z), 48.0D, 48.0D, 48.0D), e -> true).stream().sorted((new Object() { Comparator<Entity> compareDistOf(double _x, double _y, double _z) { return Comparator.comparingDouble(_entcnd -> _entcnd.m_20275_(_x, _y, _z)); } }).compareDistOf(x, y, z)).findFirst().orElse(null); if (entity1 instanceof SukunaFushiguroEntity) { SukunaFushiguroEntity _datEntL17 = (SukunaFushiguroEntity)entity1; if (((Boolean)_datEntL17.m_20088_().m_135370_(SukunaFushiguroEntity.DATA_perfect_mode)).booleanValue())
/*     */               
/* 100 */               { if (entity instanceof GojoSatoruEntity) { GojoSatoruEntity _datEntSetL = (GojoSatoruEntity)entity;
/* 101 */                   _datEntSetL.m_20088_().m_135381_(GojoSatoruEntity.DATA_ghost, Boolean.valueOf(true)); }
/* 102 */                  if (entity instanceof GojoSatoruEntity) { GojoSatoruEntity animatable = (GojoSatoruEntity)entity;
/* 103 */                   animatable.setTexture("gojo_satoru_ghost"); }
/* 104 */                  entity.getPersistentData().m_128347_("cnt_learn_domain", 1.0D); return; }  }  }  return;
/*     */         }  }
/* 106 */       else { if (!world.m_6443_(SukunaFushiguroEntity.class, AABB.m_165882_(new Vec3(x, y, z), 256.0D, 256.0D, 256.0D), e -> true).isEmpty()) {
/* 107 */           entity.getPersistentData().m_128379_("GojoNoUseInfinity", true);
/*     */           
/* 109 */           Entity _entity = entity;
/* 110 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 111 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_DECISIVE_BATTLE_HELMET.get()));
/* 112 */             _player.m_150109_().m_6596_(); }
/* 113 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 114 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_DECISIVE_BATTLE_HELMET.get())); }
/*     */ 
/*     */ 
/*     */           
/* 118 */           _entity = entity;
/* 119 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 120 */             (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_DECISIVE_BATTLE_CHESTPLATE.get()));
/* 121 */             _player.m_150109_().m_6596_(); }
/* 122 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 123 */             _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_DECISIVE_BATTLE_CHESTPLATE.get())); }
/*     */ 
/*     */ 
/*     */           
/* 127 */           _entity = entity;
/* 128 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 129 */             (_player.m_150109_()).f_35975_.set(1, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_DECISIVE_BATTLE_LEGGINGS.get()));
/* 130 */             _player.m_150109_().m_6596_(); }
/* 131 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 132 */             _living.m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_DECISIVE_BATTLE_LEGGINGS.get())); }
/*     */ 
/*     */ 
/*     */           
/* 136 */           _entity = entity;
/* 137 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 138 */             (_player.m_150109_()).f_35975_.set(0, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_BOOTS.get()));
/* 139 */             _player.m_150109_().m_6596_(); }
/* 140 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 141 */             _living.m_8061_(EquipmentSlot.FEET, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_BOOTS.get())); }
/*     */ 
/*     */         
/*     */         }
/* 145 */         else if (Math.random() < 0.33D) {
/*     */           
/* 147 */           Entity _entity = entity;
/* 148 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 149 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_HELMET.get()));
/* 150 */             _player.m_150109_().m_6596_(); }
/* 151 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 152 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_HELMET.get())); }
/*     */ 
/*     */         
/* 155 */         } else if (Math.random() < 0.5D) {
/*     */           
/* 157 */           Entity _entity = entity;
/* 158 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 159 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.BLINDFOLD_BANDAGE_HELMET.get()));
/* 160 */             _player.m_150109_().m_6596_(); }
/* 161 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 162 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.BLINDFOLD_BANDAGE_HELMET.get())); }
/*     */ 
/*     */         
/*     */         } else {
/*     */           
/* 167 */           Entity _entity = entity;
/* 168 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 169 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.SUNGLASSES_HELMET.get()));
/* 170 */             _player.m_150109_().m_6596_(); }
/* 171 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 172 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.SUNGLASSES_HELMET.get())); }
/*     */         
/*     */         } 
/*     */         return; }
/*     */     
/*     */     } else {
/*     */       return;
/*     */     } 
/*     */     if (entity instanceof GojoSatoruEntity) {
/*     */       GojoSatoruEntity gojoSatoruEntity = (GojoSatoruEntity)entity;
/*     */       gojoSatoruEntity.m_20088_().m_135381_(GojoSatoruEntity.DATA_ghost, Boolean.valueOf(true));
/*     */     } 
/*     */     if (entity instanceof GojoSatoruEntity) {
/*     */       GojoSatoruEntity gojoSatoruEntity = (GojoSatoruEntity)entity;
/*     */       gojoSatoruEntity.setTexture("gojo_satoru_ghost");
/*     */     } 
/*     */     entity.getPersistentData().m_128347_("cnt_learn_domain", 1.0D);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SetTagJujutsuSorcererProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */