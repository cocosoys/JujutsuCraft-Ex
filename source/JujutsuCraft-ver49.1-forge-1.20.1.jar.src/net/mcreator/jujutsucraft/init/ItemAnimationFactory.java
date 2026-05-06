/*     */ package net.mcreator.jujutsucraft.init;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.item.BlackRopeItem;
/*     */ import net.mcreator.jujutsucraft.item.DeathPaintingItem;
/*     */ import net.mcreator.jujutsucraft.item.ExecutionersSwordItem;
/*     */ import net.mcreator.jujutsucraft.item.GavelBigItem;
/*     */ import net.mcreator.jujutsucraft.item.GavelItem;
/*     */ import net.mcreator.jujutsucraft.item.GavelLongItem;
/*     */ import net.mcreator.jujutsucraft.item.MahitoHand1Item;
/*     */ import net.mcreator.jujutsucraft.item.PlayfulCloudItem;
/*     */ import net.mcreator.jujutsucraft.item.SwordOptionItem;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraftforge.event.TickEvent;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ 
/*     */ 
/*     */ 
/*     */ @EventBusSubscriber
/*     */ public class ItemAnimationFactory
/*     */ {
/*     */   @SubscribeEvent
/*     */   public static void animatedItems(TickEvent.PlayerTickEvent event) {
/*  25 */     String animation = "";
/*  26 */     ItemStack mainhandItem = event.player.m_21205_().m_41777_();
/*  27 */     ItemStack offhandItem = event.player.m_21206_().m_41777_();
/*  28 */     if (event.phase == TickEvent.Phase.START && (mainhandItem.m_41720_() instanceof software.bernie.geckolib.animatable.GeoItem || offhandItem.m_41720_() instanceof software.bernie.geckolib.animatable.GeoItem)) {
/*  29 */       Item item = mainhandItem.m_41720_(); if (item instanceof GavelItem) { GavelItem animatable = (GavelItem)item;
/*  30 */         animation = mainhandItem.m_41784_().m_128461_("geckoAnim");
/*  31 */         if (!animation.isEmpty()) {
/*  32 */           event.player.m_21205_().m_41784_().m_128359_("geckoAnim", "");
/*  33 */           if (event.player.m_9236_().m_5776_()) {
/*  34 */             ((GavelItem)event.player.m_21205_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/*  38 */       item = offhandItem.m_41720_(); if (item instanceof GavelItem) { GavelItem animatable = (GavelItem)item;
/*  39 */         animation = offhandItem.m_41784_().m_128461_("geckoAnim");
/*  40 */         if (!animation.isEmpty()) {
/*  41 */           event.player.m_21206_().m_41784_().m_128359_("geckoAnim", "");
/*  42 */           if (event.player.m_9236_().m_5776_()) {
/*  43 */             ((GavelItem)event.player.m_21206_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/*  47 */       item = mainhandItem.m_41720_(); if (item instanceof ExecutionersSwordItem) { ExecutionersSwordItem animatable = (ExecutionersSwordItem)item;
/*  48 */         animation = mainhandItem.m_41784_().m_128461_("geckoAnim");
/*  49 */         if (!animation.isEmpty()) {
/*  50 */           event.player.m_21205_().m_41784_().m_128359_("geckoAnim", "");
/*  51 */           if (event.player.m_9236_().m_5776_()) {
/*  52 */             ((ExecutionersSwordItem)event.player.m_21205_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/*  56 */       item = offhandItem.m_41720_(); if (item instanceof ExecutionersSwordItem) { ExecutionersSwordItem animatable = (ExecutionersSwordItem)item;
/*  57 */         animation = offhandItem.m_41784_().m_128461_("geckoAnim");
/*  58 */         if (!animation.isEmpty()) {
/*  59 */           event.player.m_21206_().m_41784_().m_128359_("geckoAnim", "");
/*  60 */           if (event.player.m_9236_().m_5776_()) {
/*  61 */             ((ExecutionersSwordItem)event.player.m_21206_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/*  65 */       item = mainhandItem.m_41720_(); if (item instanceof SwordOptionItem) { SwordOptionItem animatable = (SwordOptionItem)item;
/*  66 */         animation = mainhandItem.m_41784_().m_128461_("geckoAnim");
/*  67 */         if (!animation.isEmpty()) {
/*  68 */           event.player.m_21205_().m_41784_().m_128359_("geckoAnim", "");
/*  69 */           if (event.player.m_9236_().m_5776_()) {
/*  70 */             ((SwordOptionItem)event.player.m_21205_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/*  74 */       item = offhandItem.m_41720_(); if (item instanceof SwordOptionItem) { SwordOptionItem animatable = (SwordOptionItem)item;
/*  75 */         animation = offhandItem.m_41784_().m_128461_("geckoAnim");
/*  76 */         if (!animation.isEmpty()) {
/*  77 */           event.player.m_21206_().m_41784_().m_128359_("geckoAnim", "");
/*  78 */           if (event.player.m_9236_().m_5776_()) {
/*  79 */             ((SwordOptionItem)event.player.m_21206_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/*  83 */       item = mainhandItem.m_41720_(); if (item instanceof PlayfulCloudItem) { PlayfulCloudItem animatable = (PlayfulCloudItem)item;
/*  84 */         animation = mainhandItem.m_41784_().m_128461_("geckoAnim");
/*  85 */         if (!animation.isEmpty()) {
/*  86 */           event.player.m_21205_().m_41784_().m_128359_("geckoAnim", "");
/*  87 */           if (event.player.m_9236_().m_5776_()) {
/*  88 */             ((PlayfulCloudItem)event.player.m_21205_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/*  92 */       item = offhandItem.m_41720_(); if (item instanceof PlayfulCloudItem) { PlayfulCloudItem animatable = (PlayfulCloudItem)item;
/*  93 */         animation = offhandItem.m_41784_().m_128461_("geckoAnim");
/*  94 */         if (!animation.isEmpty()) {
/*  95 */           event.player.m_21206_().m_41784_().m_128359_("geckoAnim", "");
/*  96 */           if (event.player.m_9236_().m_5776_()) {
/*  97 */             ((PlayfulCloudItem)event.player.m_21206_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/* 101 */       item = mainhandItem.m_41720_(); if (item instanceof BlackRopeItem) { BlackRopeItem animatable = (BlackRopeItem)item;
/* 102 */         animation = mainhandItem.m_41784_().m_128461_("geckoAnim");
/* 103 */         if (!animation.isEmpty()) {
/* 104 */           event.player.m_21205_().m_41784_().m_128359_("geckoAnim", "");
/* 105 */           if (event.player.m_9236_().m_5776_()) {
/* 106 */             ((BlackRopeItem)event.player.m_21205_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/* 110 */       item = offhandItem.m_41720_(); if (item instanceof BlackRopeItem) { BlackRopeItem animatable = (BlackRopeItem)item;
/* 111 */         animation = offhandItem.m_41784_().m_128461_("geckoAnim");
/* 112 */         if (!animation.isEmpty()) {
/* 113 */           event.player.m_21206_().m_41784_().m_128359_("geckoAnim", "");
/* 114 */           if (event.player.m_9236_().m_5776_()) {
/* 115 */             ((BlackRopeItem)event.player.m_21206_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/* 119 */       item = mainhandItem.m_41720_(); if (item instanceof MahitoHand1Item) { MahitoHand1Item animatable = (MahitoHand1Item)item;
/* 120 */         animation = mainhandItem.m_41784_().m_128461_("geckoAnim");
/* 121 */         if (!animation.isEmpty()) {
/* 122 */           event.player.m_21205_().m_41784_().m_128359_("geckoAnim", "");
/* 123 */           if (event.player.m_9236_().m_5776_()) {
/* 124 */             ((MahitoHand1Item)event.player.m_21205_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/* 128 */       item = offhandItem.m_41720_(); if (item instanceof MahitoHand1Item) { MahitoHand1Item animatable = (MahitoHand1Item)item;
/* 129 */         animation = offhandItem.m_41784_().m_128461_("geckoAnim");
/* 130 */         if (!animation.isEmpty()) {
/* 131 */           event.player.m_21206_().m_41784_().m_128359_("geckoAnim", "");
/* 132 */           if (event.player.m_9236_().m_5776_()) {
/* 133 */             ((MahitoHand1Item)event.player.m_21206_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/* 137 */       item = mainhandItem.m_41720_(); if (item instanceof DeathPaintingItem) { DeathPaintingItem animatable = (DeathPaintingItem)item;
/* 138 */         animation = mainhandItem.m_41784_().m_128461_("geckoAnim");
/* 139 */         if (!animation.isEmpty()) {
/* 140 */           event.player.m_21205_().m_41784_().m_128359_("geckoAnim", "");
/* 141 */           if (event.player.m_9236_().m_5776_()) {
/* 142 */             ((DeathPaintingItem)event.player.m_21205_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/* 146 */       item = offhandItem.m_41720_(); if (item instanceof DeathPaintingItem) { DeathPaintingItem animatable = (DeathPaintingItem)item;
/* 147 */         animation = offhandItem.m_41784_().m_128461_("geckoAnim");
/* 148 */         if (!animation.isEmpty()) {
/* 149 */           event.player.m_21206_().m_41784_().m_128359_("geckoAnim", "");
/* 150 */           if (event.player.m_9236_().m_5776_()) {
/* 151 */             ((DeathPaintingItem)event.player.m_21206_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/* 155 */       item = mainhandItem.m_41720_(); if (item instanceof GavelLongItem) { GavelLongItem animatable = (GavelLongItem)item;
/* 156 */         animation = mainhandItem.m_41784_().m_128461_("geckoAnim");
/* 157 */         if (!animation.isEmpty()) {
/* 158 */           event.player.m_21205_().m_41784_().m_128359_("geckoAnim", "");
/* 159 */           if (event.player.m_9236_().m_5776_()) {
/* 160 */             ((GavelLongItem)event.player.m_21205_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/* 164 */       item = offhandItem.m_41720_(); if (item instanceof GavelLongItem) { GavelLongItem animatable = (GavelLongItem)item;
/* 165 */         animation = offhandItem.m_41784_().m_128461_("geckoAnim");
/* 166 */         if (!animation.isEmpty()) {
/* 167 */           event.player.m_21206_().m_41784_().m_128359_("geckoAnim", "");
/* 168 */           if (event.player.m_9236_().m_5776_()) {
/* 169 */             ((GavelLongItem)event.player.m_21206_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/* 173 */       item = mainhandItem.m_41720_(); if (item instanceof GavelBigItem) { GavelBigItem animatable = (GavelBigItem)item;
/* 174 */         animation = mainhandItem.m_41784_().m_128461_("geckoAnim");
/* 175 */         if (!animation.isEmpty()) {
/* 176 */           event.player.m_21205_().m_41784_().m_128359_("geckoAnim", "");
/* 177 */           if (event.player.m_9236_().m_5776_()) {
/* 178 */             ((GavelBigItem)event.player.m_21205_().m_41720_()).animationprocedure = animation;
/*     */           }
/*     */         }  }
/*     */       
/* 182 */       item = offhandItem.m_41720_(); if (item instanceof GavelBigItem) { GavelBigItem animatable = (GavelBigItem)item;
/* 183 */         animation = offhandItem.m_41784_().m_128461_("geckoAnim");
/* 184 */         if (!animation.isEmpty()) {
/* 185 */           event.player.m_21206_().m_41784_().m_128359_("geckoAnim", "");
/* 186 */           if (event.player.m_9236_().m_5776_())
/* 187 */             ((GavelBigItem)event.player.m_21206_().m_41720_()).animationprocedure = animation; 
/*     */         }  }
/*     */     
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\ItemAnimationFactory.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */