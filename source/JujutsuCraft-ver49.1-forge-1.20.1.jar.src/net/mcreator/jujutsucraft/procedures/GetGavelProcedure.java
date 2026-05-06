/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.atomic.AtomicReference;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.item.ItemEntity;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.ItemLike;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.common.capabilities.ForgeCapabilities;
/*     */ import net.minecraftforge.items.IItemHandler;
/*     */ import net.minecraftforge.items.IItemHandlerModifiable;
/*     */ import net.minecraftforge.items.ItemHandlerHelper;
/*     */ 
/*     */ 
/*     */ public class GetGavelProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  30 */     if (entity == null)
/*     */       return; 
/*  32 */     double set = 0.0D;
/*  33 */     boolean successed = false;
/*  34 */     ItemStack item_gavel = ItemStack.f_41583_;
/*  35 */     ItemStack item_a = ItemStack.f_41583_;
/*  36 */     ItemStack old_item = ItemStack.f_41583_;
/*  37 */     ItemStack handItem = ItemStack.f_41583_;
/*  38 */     Entity entity_owner = null;
/*  39 */     item_gavel = (new ItemStack((ItemLike)JujutsucraftModItems.GAVEL.get())).m_41777_();
/*  40 */     set = 1.0D;
/*  41 */     if (!successed) {
/*  42 */       LivingEntity _livEnt = (LivingEntity)entity; handItem = ((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41777_();
/*  43 */       if (handItem.m_41720_() == JujutsucraftModItems.GAVEL.get() || handItem.m_41720_() == JujutsucraftModItems.GAVEL_LONG.get() || handItem.m_41720_() == JujutsucraftModItems.GAVEL_BIG.get() || handItem
/*  44 */         .m_41720_() == JujutsucraftModItems.EXECUTIONERS_SWORD.get()) {
/*  45 */         successed = true;
/*  46 */         set = 0.0D;
/*     */       } 
/*     */     } 
/*  49 */     if (!successed) {
/*     */       
/*  51 */       AtomicReference<IItemHandler> _iitemhandlerref = new AtomicReference<>();
/*  52 */       Objects.requireNonNull(_iitemhandlerref); entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(_iitemhandlerref::set);
/*  53 */       if (_iitemhandlerref.get() != null) {
/*  54 */         for (int _idx = 0; _idx < ((IItemHandler)_iitemhandlerref.get()).getSlots(); _idx++) {
/*  55 */           ItemStack itemstackiterator = ((IItemHandler)_iitemhandlerref.get()).getStackInSlot(_idx).m_41777_();
/*  56 */           itemstackiterator = ((IItemHandler)_iitemhandlerref.get()).getStackInSlot(_idx);
/*  57 */           if (itemstackiterator.m_41720_() == JujutsucraftModItems.GAVEL.get() || itemstackiterator.m_41720_() == JujutsucraftModItems.GAVEL_LONG.get() || itemstackiterator.m_41720_() == JujutsucraftModItems.GAVEL_BIG.get() || itemstackiterator
/*  58 */             .m_41720_() == JujutsucraftModItems.EXECUTIONERS_SWORD.get()) {
/*  59 */             successed = true;
/*  60 */             item_gavel = itemstackiterator.m_41777_().m_41777_();
/*     */             
/*  62 */             int _slotid = _idx;
/*  63 */             ItemStack _setstack = ItemStack.f_41583_.m_41777_();
/*  64 */             _setstack.m_41764_(1);
/*  65 */             entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
/*     */                   if (capability instanceof IItemHandlerModifiable) {
/*     */                     IItemHandlerModifiable _modHandlerEntSetSlot = (IItemHandlerModifiable)capability;
/*     */                     _modHandlerEntSetSlot.setStackInSlot(_slotid, _setstack);
/*     */                   } 
/*     */                 });
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*  76 */     if (!successed) {
/*     */       
/*  78 */       Vec3 _center = new Vec3(x, y, z);
/*  79 */       List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(128.0D), e -> true);
/*  80 */       for (Entity entityiterator : _entfound) {
/*  81 */         if (entity != entityiterator) {
/*  82 */           item_a = ItemStack.f_41583_.m_41777_();
/*  83 */           if (entityiterator instanceof ItemEntity) {
/*  84 */             ItemEntity _itemEnt = (ItemEntity)entityiterator; item_a = ((entityiterator instanceof ItemEntity) ? _itemEnt.m_32055_() : ItemStack.f_41583_).m_41777_().m_41777_();
/*     */           } 
/*  86 */           if (entityiterator instanceof net.mcreator.jujutsucraft.entity.ThrowingItemEntity) {
/*  87 */             entity_owner = GetEntityFromUUIDProcedure.execute(world, entityiterator.getPersistentData().m_128461_("OWNER_UUID"));
/*  88 */             if (!(entity_owner instanceof LivingEntity) || entity_owner == entity) {
/*  89 */               LivingEntity _livEnt = (LivingEntity)entityiterator; item_a = ((entityiterator instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41777_().m_41777_();
/*     */             } 
/*     */           } 
/*  92 */           if (item_a.m_41720_() == JujutsucraftModItems.GAVEL.get() || item_a.m_41720_() == JujutsucraftModItems.GAVEL_LONG.get() || item_a.m_41720_() == JujutsucraftModItems.GAVEL_BIG.get() || item_a
/*  93 */             .m_41720_() == JujutsucraftModItems.EXECUTIONERS_SWORD.get()) {
/*  94 */             if (entityiterator instanceof net.mcreator.jujutsucraft.entity.ThrowingItemEntity && 
/*  95 */               entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator;
/*  96 */               ItemStack _setstack = ItemStack.f_41583_.m_41777_();
/*  97 */               _setstack.m_41764_(1);
/*  98 */               _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/*  99 */               if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 100 */                 _player.m_150109_().m_6596_(); }
/*     */                }
/*     */             
/* 103 */             successed = true;
/* 104 */             item_gavel = item_a.m_41777_();
/* 105 */             if (!entityiterator.m_9236_().m_5776_()) {
/* 106 */               entityiterator.m_146870_();
/*     */             }
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 113 */     if (set != 0.0D) {
/*     */       
/* 115 */       Entity _ent = entity;
/* 116 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 117 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 118 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "playsound minecraft:entity.item.pickup player @s");
/*     */       }
/*     */       
/* 121 */       if (set == 1.0D)
/* 122 */       { LivingEntity _livEnt = (LivingEntity)entity; old_item = ((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41777_().m_41777_();
/* 123 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 124 */           ItemStack _setstack = item_gavel.m_41777_();
/* 125 */           _setstack.m_41764_(item_gavel.m_41613_());
/* 126 */           _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 127 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 128 */             _player.m_150109_().m_6596_(); }
/*     */            }
/* 130 */          if (old_item.m_41720_() != ItemStack.f_41583_.m_41720_() && 
/* 131 */           entity instanceof Player) { Player _player = (Player)entity;
/* 132 */           ItemStack _setstack = old_item.m_41777_();
/* 133 */           _setstack.m_41764_(old_item.m_41613_());
/* 134 */           ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*     */         
/*     */          }
/* 137 */       else if (set == 2.0D && 
/* 138 */         entity instanceof Player) { Player _player = (Player)entity;
/* 139 */         ItemStack _setstack = item_gavel.m_41777_();
/* 140 */         _setstack.m_41764_(1);
/* 141 */         ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*     */ 
/*     */ 
/*     */       
/* 145 */       boolean _setval = true;
/* 146 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */             capability.noChangeTechnique = _setval;
/*     */             
/*     */             capability.syncPlayerVariables(entity);
/*     */           });
/* 151 */       KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetGavelProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */