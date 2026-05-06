/*     */ package net.mcreator.jujutsucraft.init;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.item.ClothesAngelItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesDagonItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesKusakabeItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesUroItem;
/*     */ import net.mcreator.jujutsucraft.item.HanamiEyeItem;
/*     */ import net.mcreator.jujutsucraft.item.HeadJetItem;
/*     */ import net.mcreator.jujutsucraft.item.HeadPropellerItem;
/*     */ import net.mcreator.jujutsucraft.item.InsectArmorItem;
/*     */ import net.mcreator.jujutsucraft.item.ItadoriYujiPaperItem;
/*     */ import net.mcreator.jujutsucraft.item.MythicalBeastAmberItem;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraftforge.event.TickEvent;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ 
/*     */ 
/*     */ 
/*     */ @EventBusSubscriber
/*     */ public class ArmorAnimationFactory
/*     */ {
/*     */   @SubscribeEvent
/*     */   public static void animatedArmors(TickEvent.PlayerTickEvent event) {
/*  27 */     String animation = "";
/*  28 */     if (event.phase == TickEvent.Phase.END) {
/*  29 */       if (event.player.m_6844_(EquipmentSlot.HEAD).m_41720_() != ItemStack.f_41583_.m_41720_() && event.player.m_6844_(EquipmentSlot.HEAD).m_41720_() instanceof software.bernie.geckolib.animatable.GeoItem && 
/*  30 */         !event.player.m_6844_(EquipmentSlot.HEAD).m_41784_().m_128461_("geckoAnim").equals("")) {
/*  31 */         animation = event.player.m_6844_(EquipmentSlot.HEAD).m_41784_().m_128461_("geckoAnim");
/*  32 */         event.player.m_6844_(EquipmentSlot.HEAD).m_41784_().m_128359_("geckoAnim", "");
/*  33 */         Item item = event.player.m_6844_(EquipmentSlot.HEAD).m_41720_(); if (item instanceof ClothesAngelItem) { ClothesAngelItem animatable = (ClothesAngelItem)item; if (event.player.m_9236_().m_5776_())
/*  34 */             animatable.animationprocedure = animation;  }
/*  35 */          item = event.player.m_6844_(EquipmentSlot.HEAD).m_41720_(); if (item instanceof ClothesDagonItem) { ClothesDagonItem animatable = (ClothesDagonItem)item; if (event.player.m_9236_().m_5776_())
/*  36 */             animatable.animationprocedure = animation;  }
/*  37 */          item = event.player.m_6844_(EquipmentSlot.HEAD).m_41720_(); if (item instanceof ClothesKusakabeItem) { ClothesKusakabeItem animatable = (ClothesKusakabeItem)item; if (event.player.m_9236_().m_5776_())
/*  38 */             animatable.animationprocedure = animation;  }
/*  39 */          item = event.player.m_6844_(EquipmentSlot.HEAD).m_41720_(); if (item instanceof ClothesUroItem) { ClothesUroItem animatable = (ClothesUroItem)item; if (event.player.m_9236_().m_5776_())
/*  40 */             animatable.animationprocedure = animation;  }
/*  41 */          item = event.player.m_6844_(EquipmentSlot.HEAD).m_41720_(); if (item instanceof InsectArmorItem) { InsectArmorItem animatable = (InsectArmorItem)item; if (event.player.m_9236_().m_5776_())
/*  42 */             animatable.animationprocedure = animation;  }
/*  43 */          item = event.player.m_6844_(EquipmentSlot.HEAD).m_41720_(); if (item instanceof HeadJetItem) { HeadJetItem animatable = (HeadJetItem)item; if (event.player.m_9236_().m_5776_())
/*  44 */             animatable.animationprocedure = animation;  }
/*  45 */          item = event.player.m_6844_(EquipmentSlot.HEAD).m_41720_(); if (item instanceof HeadPropellerItem) { HeadPropellerItem animatable = (HeadPropellerItem)item; if (event.player.m_9236_().m_5776_())
/*  46 */             animatable.animationprocedure = animation;  }
/*  47 */          item = event.player.m_6844_(EquipmentSlot.HEAD).m_41720_(); if (item instanceof HanamiEyeItem) { HanamiEyeItem animatable = (HanamiEyeItem)item; if (event.player.m_9236_().m_5776_())
/*  48 */             animatable.animationprocedure = animation;  }
/*  49 */          item = event.player.m_6844_(EquipmentSlot.HEAD).m_41720_(); if (item instanceof MythicalBeastAmberItem) { MythicalBeastAmberItem animatable = (MythicalBeastAmberItem)item; if (event.player.m_9236_().m_5776_())
/*  50 */             animatable.animationprocedure = animation;  }
/*  51 */          item = event.player.m_6844_(EquipmentSlot.HEAD).m_41720_(); if (item instanceof ItadoriYujiPaperItem) { ItadoriYujiPaperItem animatable = (ItadoriYujiPaperItem)item; if (event.player.m_9236_().m_5776_())
/*  52 */             animatable.animationprocedure = animation;  }
/*     */       
/*     */       } 
/*  55 */       if (event.player.m_6844_(EquipmentSlot.CHEST).m_41720_() != ItemStack.f_41583_.m_41720_() && event.player.m_6844_(EquipmentSlot.CHEST).m_41720_() instanceof software.bernie.geckolib.animatable.GeoItem && 
/*  56 */         !event.player.m_6844_(EquipmentSlot.CHEST).m_41784_().m_128461_("geckoAnim").equals("")) {
/*  57 */         animation = event.player.m_6844_(EquipmentSlot.CHEST).m_41784_().m_128461_("geckoAnim");
/*  58 */         event.player.m_6844_(EquipmentSlot.CHEST).m_41784_().m_128359_("geckoAnim", "");
/*  59 */         Item item = event.player.m_6844_(EquipmentSlot.CHEST).m_41720_(); if (item instanceof ClothesAngelItem) { ClothesAngelItem animatable = (ClothesAngelItem)item; if (event.player.m_9236_().m_5776_())
/*  60 */             animatable.animationprocedure = animation;  }
/*  61 */          item = event.player.m_6844_(EquipmentSlot.CHEST).m_41720_(); if (item instanceof ClothesDagonItem) { ClothesDagonItem animatable = (ClothesDagonItem)item; if (event.player.m_9236_().m_5776_())
/*  62 */             animatable.animationprocedure = animation;  }
/*  63 */          item = event.player.m_6844_(EquipmentSlot.CHEST).m_41720_(); if (item instanceof ClothesKusakabeItem) { ClothesKusakabeItem animatable = (ClothesKusakabeItem)item; if (event.player.m_9236_().m_5776_())
/*  64 */             animatable.animationprocedure = animation;  }
/*  65 */          item = event.player.m_6844_(EquipmentSlot.CHEST).m_41720_(); if (item instanceof ClothesUroItem) { ClothesUroItem animatable = (ClothesUroItem)item; if (event.player.m_9236_().m_5776_())
/*  66 */             animatable.animationprocedure = animation;  }
/*  67 */          item = event.player.m_6844_(EquipmentSlot.CHEST).m_41720_(); if (item instanceof InsectArmorItem) { InsectArmorItem animatable = (InsectArmorItem)item; if (event.player.m_9236_().m_5776_())
/*  68 */             animatable.animationprocedure = animation;  }
/*  69 */          item = event.player.m_6844_(EquipmentSlot.CHEST).m_41720_(); if (item instanceof HeadJetItem) { HeadJetItem animatable = (HeadJetItem)item; if (event.player.m_9236_().m_5776_())
/*  70 */             animatable.animationprocedure = animation;  }
/*  71 */          item = event.player.m_6844_(EquipmentSlot.CHEST).m_41720_(); if (item instanceof HeadPropellerItem) { HeadPropellerItem animatable = (HeadPropellerItem)item; if (event.player.m_9236_().m_5776_())
/*  72 */             animatable.animationprocedure = animation;  }
/*  73 */          item = event.player.m_6844_(EquipmentSlot.CHEST).m_41720_(); if (item instanceof HanamiEyeItem) { HanamiEyeItem animatable = (HanamiEyeItem)item; if (event.player.m_9236_().m_5776_())
/*  74 */             animatable.animationprocedure = animation;  }
/*  75 */          item = event.player.m_6844_(EquipmentSlot.CHEST).m_41720_(); if (item instanceof MythicalBeastAmberItem) { MythicalBeastAmberItem animatable = (MythicalBeastAmberItem)item; if (event.player.m_9236_().m_5776_())
/*  76 */             animatable.animationprocedure = animation;  }
/*  77 */          item = event.player.m_6844_(EquipmentSlot.CHEST).m_41720_(); if (item instanceof ItadoriYujiPaperItem) { ItadoriYujiPaperItem animatable = (ItadoriYujiPaperItem)item; if (event.player.m_9236_().m_5776_())
/*  78 */             animatable.animationprocedure = animation;  }
/*     */       
/*     */       } 
/*  81 */       if (event.player.m_6844_(EquipmentSlot.LEGS).m_41720_() != ItemStack.f_41583_.m_41720_() && event.player.m_6844_(EquipmentSlot.LEGS).m_41720_() instanceof software.bernie.geckolib.animatable.GeoItem && 
/*  82 */         !event.player.m_6844_(EquipmentSlot.LEGS).m_41784_().m_128461_("geckoAnim").equals("")) {
/*  83 */         animation = event.player.m_6844_(EquipmentSlot.LEGS).m_41784_().m_128461_("geckoAnim");
/*  84 */         event.player.m_6844_(EquipmentSlot.LEGS).m_41784_().m_128359_("geckoAnim", "");
/*  85 */         Item item = event.player.m_6844_(EquipmentSlot.LEGS).m_41720_(); if (item instanceof ClothesAngelItem) { ClothesAngelItem animatable = (ClothesAngelItem)item; if (event.player.m_9236_().m_5776_())
/*  86 */             animatable.animationprocedure = animation;  }
/*  87 */          item = event.player.m_6844_(EquipmentSlot.LEGS).m_41720_(); if (item instanceof ClothesDagonItem) { ClothesDagonItem animatable = (ClothesDagonItem)item; if (event.player.m_9236_().m_5776_())
/*  88 */             animatable.animationprocedure = animation;  }
/*  89 */          item = event.player.m_6844_(EquipmentSlot.LEGS).m_41720_(); if (item instanceof ClothesKusakabeItem) { ClothesKusakabeItem animatable = (ClothesKusakabeItem)item; if (event.player.m_9236_().m_5776_())
/*  90 */             animatable.animationprocedure = animation;  }
/*  91 */          item = event.player.m_6844_(EquipmentSlot.LEGS).m_41720_(); if (item instanceof ClothesUroItem) { ClothesUroItem animatable = (ClothesUroItem)item; if (event.player.m_9236_().m_5776_())
/*  92 */             animatable.animationprocedure = animation;  }
/*  93 */          item = event.player.m_6844_(EquipmentSlot.LEGS).m_41720_(); if (item instanceof InsectArmorItem) { InsectArmorItem animatable = (InsectArmorItem)item; if (event.player.m_9236_().m_5776_())
/*  94 */             animatable.animationprocedure = animation;  }
/*  95 */          item = event.player.m_6844_(EquipmentSlot.LEGS).m_41720_(); if (item instanceof HeadJetItem) { HeadJetItem animatable = (HeadJetItem)item; if (event.player.m_9236_().m_5776_())
/*  96 */             animatable.animationprocedure = animation;  }
/*  97 */          item = event.player.m_6844_(EquipmentSlot.LEGS).m_41720_(); if (item instanceof HeadPropellerItem) { HeadPropellerItem animatable = (HeadPropellerItem)item; if (event.player.m_9236_().m_5776_())
/*  98 */             animatable.animationprocedure = animation;  }
/*  99 */          item = event.player.m_6844_(EquipmentSlot.LEGS).m_41720_(); if (item instanceof HanamiEyeItem) { HanamiEyeItem animatable = (HanamiEyeItem)item; if (event.player.m_9236_().m_5776_())
/* 100 */             animatable.animationprocedure = animation;  }
/* 101 */          item = event.player.m_6844_(EquipmentSlot.LEGS).m_41720_(); if (item instanceof MythicalBeastAmberItem) { MythicalBeastAmberItem animatable = (MythicalBeastAmberItem)item; if (event.player.m_9236_().m_5776_())
/* 102 */             animatable.animationprocedure = animation;  }
/* 103 */          item = event.player.m_6844_(EquipmentSlot.LEGS).m_41720_(); if (item instanceof ItadoriYujiPaperItem) { ItadoriYujiPaperItem animatable = (ItadoriYujiPaperItem)item; if (event.player.m_9236_().m_5776_())
/* 104 */             animatable.animationprocedure = animation;  }
/*     */       
/*     */       } 
/* 107 */       if (event.player.m_6844_(EquipmentSlot.FEET).m_41720_() != ItemStack.f_41583_.m_41720_() && event.player.m_6844_(EquipmentSlot.FEET).m_41720_() instanceof software.bernie.geckolib.animatable.GeoItem && 
/* 108 */         !event.player.m_6844_(EquipmentSlot.FEET).m_41784_().m_128461_("geckoAnim").equals("")) {
/* 109 */         animation = event.player.m_6844_(EquipmentSlot.FEET).m_41784_().m_128461_("geckoAnim");
/* 110 */         event.player.m_6844_(EquipmentSlot.FEET).m_41784_().m_128359_("geckoAnim", "");
/* 111 */         Item item = event.player.m_6844_(EquipmentSlot.FEET).m_41720_(); if (item instanceof ClothesAngelItem) { ClothesAngelItem animatable = (ClothesAngelItem)item; if (event.player.m_9236_().m_5776_())
/* 112 */             animatable.animationprocedure = animation;  }
/* 113 */          item = event.player.m_6844_(EquipmentSlot.FEET).m_41720_(); if (item instanceof ClothesDagonItem) { ClothesDagonItem animatable = (ClothesDagonItem)item; if (event.player.m_9236_().m_5776_())
/* 114 */             animatable.animationprocedure = animation;  }
/* 115 */          item = event.player.m_6844_(EquipmentSlot.FEET).m_41720_(); if (item instanceof ClothesKusakabeItem) { ClothesKusakabeItem animatable = (ClothesKusakabeItem)item; if (event.player.m_9236_().m_5776_())
/* 116 */             animatable.animationprocedure = animation;  }
/* 117 */          item = event.player.m_6844_(EquipmentSlot.FEET).m_41720_(); if (item instanceof ClothesUroItem) { ClothesUroItem animatable = (ClothesUroItem)item; if (event.player.m_9236_().m_5776_())
/* 118 */             animatable.animationprocedure = animation;  }
/* 119 */          item = event.player.m_6844_(EquipmentSlot.FEET).m_41720_(); if (item instanceof InsectArmorItem) { InsectArmorItem animatable = (InsectArmorItem)item; if (event.player.m_9236_().m_5776_())
/* 120 */             animatable.animationprocedure = animation;  }
/* 121 */          item = event.player.m_6844_(EquipmentSlot.FEET).m_41720_(); if (item instanceof HeadJetItem) { HeadJetItem animatable = (HeadJetItem)item; if (event.player.m_9236_().m_5776_())
/* 122 */             animatable.animationprocedure = animation;  }
/* 123 */          item = event.player.m_6844_(EquipmentSlot.FEET).m_41720_(); if (item instanceof HeadPropellerItem) { HeadPropellerItem animatable = (HeadPropellerItem)item; if (event.player.m_9236_().m_5776_())
/* 124 */             animatable.animationprocedure = animation;  }
/* 125 */          item = event.player.m_6844_(EquipmentSlot.FEET).m_41720_(); if (item instanceof HanamiEyeItem) { HanamiEyeItem animatable = (HanamiEyeItem)item; if (event.player.m_9236_().m_5776_())
/* 126 */             animatable.animationprocedure = animation;  }
/* 127 */          item = event.player.m_6844_(EquipmentSlot.FEET).m_41720_(); if (item instanceof MythicalBeastAmberItem) { MythicalBeastAmberItem animatable = (MythicalBeastAmberItem)item; if (event.player.m_9236_().m_5776_())
/* 128 */             animatable.animationprocedure = animation;  }
/* 129 */          item = event.player.m_6844_(EquipmentSlot.FEET).m_41720_(); if (item instanceof ItadoriYujiPaperItem) { ItadoriYujiPaperItem animatable = (ItadoriYujiPaperItem)item; if (event.player.m_9236_().m_5776_())
/* 130 */             animatable.animationprocedure = animation;  }
/*     */       
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\ArmorAnimationFactory.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */