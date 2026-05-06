/*     */ package net.mcreator.jujutsucraft.init;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.mcreator.jujutsucraft.network.KeyAMessage;
/*     */ import net.mcreator.jujutsucraft.network.KeyBackstepMessage;
/*     */ import net.mcreator.jujutsucraft.network.KeyChangeTechniqueMessage;
/*     */ import net.mcreator.jujutsucraft.network.KeyDMessage;
/*     */ import net.mcreator.jujutsucraft.network.KeyDomainAmplificationMessage;
/*     */ import net.mcreator.jujutsucraft.network.KeyForwardMessage;
/*     */ import net.mcreator.jujutsucraft.network.KeyResetTechniqueMessage;
/*     */ import net.mcreator.jujutsucraft.network.KeyReverseCursedTechniqueMessage;
/*     */ import net.mcreator.jujutsucraft.network.KeySimpleDomainMessage;
/*     */ import net.mcreator.jujutsucraft.network.KeySpaceMessage;
/*     */ import net.mcreator.jujutsucraft.network.KeyStartTechniqueMessage;
/*     */ import net.mcreator.jujutsucraft.network.KeySwitchCursedTechniqueMessage;
/*     */ import net.mcreator.jujutsucraft.network.KeyUseMainSkillMessage;
/*     */ import net.minecraft.client.KeyMapping;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
/*     */ import net.minecraftforge.event.TickEvent;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
/*     */ public class JujutsucraftModKeyMappings
/*     */ {
/*  35 */   public static final KeyMapping KEY_CHANGE_TECHNIQUE = new KeyMapping("key.jujutsucraft.key_change_technique", 82, "key.categories.jujutsu_craft")
/*     */     {
/*     */       private boolean isDownOld = false;
/*     */       
/*     */       public void m_7249_(boolean isDown) {
/*  40 */         super.m_7249_(isDown);
/*  41 */         if (this.isDownOld != isDown && isDown) {
/*  42 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyChangeTechniqueMessage(0, 0));
/*  43 */           KeyChangeTechniqueMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/*     */         } 
/*  45 */         this.isDownOld = isDown;
/*     */       }
/*     */     };
/*  48 */   public static final KeyMapping KEY_START_TECHNIQUE = new KeyMapping("key.jujutsucraft.key_start_technique", 90, "key.categories.jujutsu_craft")
/*     */     {
/*     */       private boolean isDownOld = false;
/*     */       
/*     */       public void m_7249_(boolean isDown) {
/*  53 */         super.m_7249_(isDown);
/*  54 */         if (this.isDownOld != isDown && isDown) {
/*  55 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyStartTechniqueMessage(0, 0));
/*  56 */           KeyStartTechniqueMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/*  57 */           JujutsucraftModKeyMappings.KEY_START_TECHNIQUE_LASTPRESS = System.currentTimeMillis();
/*  58 */         } else if (this.isDownOld != isDown && !isDown) {
/*  59 */           int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_START_TECHNIQUE_LASTPRESS);
/*  60 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyStartTechniqueMessage(1, dt));
/*  61 */           KeyStartTechniqueMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*     */         } 
/*  63 */         this.isDownOld = isDown;
/*     */       }
/*     */     };
/*  66 */   public static final KeyMapping KEY_SIMPLE_DOMAIN = new KeyMapping("key.jujutsucraft.key_simple_domain", 71, "key.categories.jujutsu_craft")
/*     */     {
/*     */       private boolean isDownOld = false;
/*     */       
/*     */       public void m_7249_(boolean isDown) {
/*  71 */         super.m_7249_(isDown);
/*  72 */         if (this.isDownOld != isDown && isDown) {
/*  73 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeySimpleDomainMessage(0, 0));
/*  74 */           KeySimpleDomainMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/*  75 */           JujutsucraftModKeyMappings.KEY_SIMPLE_DOMAIN_LASTPRESS = System.currentTimeMillis();
/*  76 */         } else if (this.isDownOld != isDown && !isDown) {
/*  77 */           int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_SIMPLE_DOMAIN_LASTPRESS);
/*  78 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeySimpleDomainMessage(1, dt));
/*  79 */           KeySimpleDomainMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*     */         } 
/*  81 */         this.isDownOld = isDown;
/*     */       }
/*     */     };
/*  84 */   public static final KeyMapping KEY_RESET_TECHNIQUE = new KeyMapping("key.jujutsucraft.key_reset_technique", 88, "key.categories.jujutsu_craft")
/*     */     {
/*     */       private boolean isDownOld = false;
/*     */       
/*     */       public void m_7249_(boolean isDown) {
/*  89 */         super.m_7249_(isDown);
/*  90 */         if (this.isDownOld != isDown && isDown) {
/*  91 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyResetTechniqueMessage(0, 0));
/*  92 */           KeyResetTechniqueMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/*     */         } 
/*  94 */         this.isDownOld = isDown;
/*     */       }
/*     */     };
/*  97 */   public static final KeyMapping KEY_REVERSE_CURSED_TECHNIQUE = new KeyMapping("key.jujutsucraft.key_reverse_cursed_technique", 77, "key.categories.jujutsu_craft")
/*     */     {
/*     */       private boolean isDownOld = false;
/*     */       
/*     */       public void m_7249_(boolean isDown) {
/* 102 */         super.m_7249_(isDown);
/* 103 */         if (this.isDownOld != isDown && isDown) {
/* 104 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyReverseCursedTechniqueMessage(0, 0));
/* 105 */           KeyReverseCursedTechniqueMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/* 106 */           JujutsucraftModKeyMappings.KEY_REVERSE_CURSED_TECHNIQUE_LASTPRESS = System.currentTimeMillis();
/* 107 */         } else if (this.isDownOld != isDown && !isDown) {
/* 108 */           int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_REVERSE_CURSED_TECHNIQUE_LASTPRESS);
/* 109 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyReverseCursedTechniqueMessage(1, dt));
/* 110 */           KeyReverseCursedTechniqueMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*     */         } 
/* 112 */         this.isDownOld = isDown;
/*     */       }
/*     */     };
/* 115 */   public static final KeyMapping KEY_BACKSTEP = new KeyMapping("key.jujutsucraft.key_backstep", 83, "key.categories.jujutsu_craft")
/*     */     {
/*     */       private boolean isDownOld = false;
/*     */       
/*     */       public void m_7249_(boolean isDown) {
/* 120 */         super.m_7249_(isDown);
/* 121 */         if (this.isDownOld != isDown && isDown) {
/* 122 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyBackstepMessage(0, 0));
/* 123 */           KeyBackstepMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/* 124 */           JujutsucraftModKeyMappings.KEY_BACKSTEP_LASTPRESS = System.currentTimeMillis();
/* 125 */         } else if (this.isDownOld != isDown && !isDown) {
/* 126 */           int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_BACKSTEP_LASTPRESS);
/* 127 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyBackstepMessage(1, dt));
/* 128 */           KeyBackstepMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*     */         } 
/* 130 */         this.isDownOld = isDown;
/*     */       }
/*     */     };
/* 133 */   public static final KeyMapping KEY_DOMAIN_AMPLIFICATION = new KeyMapping("key.jujutsucraft.key_domain_amplification", 78, "key.categories.jujutsu_craft")
/*     */     {
/*     */       private boolean isDownOld = false;
/*     */       
/*     */       public void m_7249_(boolean isDown) {
/* 138 */         super.m_7249_(isDown);
/* 139 */         if (this.isDownOld != isDown && isDown) {
/* 140 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyDomainAmplificationMessage(0, 0));
/* 141 */           KeyDomainAmplificationMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/*     */         } 
/* 143 */         this.isDownOld = isDown;
/*     */       }
/*     */     };
/* 146 */   public static final KeyMapping KEY_SPACE = new KeyMapping("key.jujutsucraft.key_space", 32, "key.categories.jujutsu_craft")
/*     */     {
/*     */       private boolean isDownOld = false;
/*     */       
/*     */       public void m_7249_(boolean isDown) {
/* 151 */         super.m_7249_(isDown);
/* 152 */         if (this.isDownOld != isDown && isDown) {
/* 153 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeySpaceMessage(0, 0));
/* 154 */           KeySpaceMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/* 155 */           JujutsucraftModKeyMappings.KEY_SPACE_LASTPRESS = System.currentTimeMillis();
/* 156 */         } else if (this.isDownOld != isDown && !isDown) {
/* 157 */           int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_SPACE_LASTPRESS);
/* 158 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeySpaceMessage(1, dt));
/* 159 */           KeySpaceMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*     */         } 
/* 161 */         this.isDownOld = isDown;
/*     */       }
/*     */     };
/* 164 */   public static final KeyMapping KEY_FORWARD = new KeyMapping("key.jujutsucraft.key_forward", 87, "key.categories.jujutsu_craft")
/*     */     {
/*     */       private boolean isDownOld = false;
/*     */       
/*     */       public void m_7249_(boolean isDown) {
/* 169 */         super.m_7249_(isDown);
/* 170 */         if (this.isDownOld != isDown && isDown) {
/* 171 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyForwardMessage(0, 0));
/* 172 */           KeyForwardMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/* 173 */           JujutsucraftModKeyMappings.KEY_FORWARD_LASTPRESS = System.currentTimeMillis();
/* 174 */         } else if (this.isDownOld != isDown && !isDown) {
/* 175 */           int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_FORWARD_LASTPRESS);
/* 176 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyForwardMessage(1, dt));
/* 177 */           KeyForwardMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*     */         } 
/* 179 */         this.isDownOld = isDown;
/*     */       }
/*     */     };
/* 182 */   public static final KeyMapping KEY_SWITCH_CURSED_TECHNIQUE = new KeyMapping("key.jujutsucraft.key_switch_cursed_technique", 67, "key.categories.jujutsu_craft")
/*     */     {
/*     */       private boolean isDownOld = false;
/*     */       
/*     */       public void m_7249_(boolean isDown) {
/* 187 */         super.m_7249_(isDown);
/* 188 */         if (this.isDownOld != isDown && isDown) {
/* 189 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeySwitchCursedTechniqueMessage(0, 0));
/* 190 */           KeySwitchCursedTechniqueMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/*     */         } 
/* 192 */         this.isDownOld = isDown;
/*     */       }
/*     */     };
/* 195 */   public static final KeyMapping KEY_USE_MAIN_SKILL = new KeyMapping("key.jujutsucraft.key_use_main_skill", 86, "key.categories.jujutsu_craft")
/*     */     {
/*     */       private boolean isDownOld = false;
/*     */       
/*     */       public void m_7249_(boolean isDown) {
/* 200 */         super.m_7249_(isDown);
/* 201 */         if (this.isDownOld != isDown && isDown) {
/* 202 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyUseMainSkillMessage(0, 0));
/* 203 */           KeyUseMainSkillMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/* 204 */           JujutsucraftModKeyMappings.KEY_USE_MAIN_SKILL_LASTPRESS = System.currentTimeMillis();
/* 205 */         } else if (this.isDownOld != isDown && !isDown) {
/* 206 */           int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_USE_MAIN_SKILL_LASTPRESS);
/* 207 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyUseMainSkillMessage(1, dt));
/* 208 */           KeyUseMainSkillMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*     */         } 
/* 210 */         this.isDownOld = isDown;
/*     */       }
/*     */     };
/* 213 */   public static final KeyMapping KEY_A = new KeyMapping("key.jujutsucraft.key_a", 65, "key.categories.jujutsu_craft")
/*     */     {
/*     */       private boolean isDownOld = false;
/*     */       
/*     */       public void m_7249_(boolean isDown) {
/* 218 */         super.m_7249_(isDown);
/* 219 */         if (this.isDownOld != isDown && isDown) {
/* 220 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyAMessage(0, 0));
/* 221 */           KeyAMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/* 222 */           JujutsucraftModKeyMappings.KEY_A_LASTPRESS = System.currentTimeMillis();
/* 223 */         } else if (this.isDownOld != isDown && !isDown) {
/* 224 */           int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_A_LASTPRESS);
/* 225 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyAMessage(1, dt));
/* 226 */           KeyAMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*     */         } 
/* 228 */         this.isDownOld = isDown;
/*     */       }
/*     */     };
/* 231 */   public static final KeyMapping KEY_D = new KeyMapping("key.jujutsucraft.key_d", 68, "key.categories.jujutsu_craft")
/*     */     {
/*     */       private boolean isDownOld = false;
/*     */       
/*     */       public void m_7249_(boolean isDown) {
/* 236 */         super.m_7249_(isDown);
/* 237 */         if (this.isDownOld != isDown && isDown) {
/* 238 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyDMessage(0, 0));
/* 239 */           KeyDMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/* 240 */           JujutsucraftModKeyMappings.KEY_D_LASTPRESS = System.currentTimeMillis();
/* 241 */         } else if (this.isDownOld != isDown && !isDown) {
/* 242 */           int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_D_LASTPRESS);
/* 243 */           JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyDMessage(1, dt));
/* 244 */           KeyDMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*     */         } 
/* 246 */         this.isDownOld = isDown;
/*     */       }
/*     */     };
/* 249 */   private static long KEY_START_TECHNIQUE_LASTPRESS = 0L;
/* 250 */   private static long KEY_SIMPLE_DOMAIN_LASTPRESS = 0L;
/* 251 */   private static long KEY_REVERSE_CURSED_TECHNIQUE_LASTPRESS = 0L;
/* 252 */   private static long KEY_BACKSTEP_LASTPRESS = 0L;
/* 253 */   private static long KEY_SPACE_LASTPRESS = 0L;
/* 254 */   private static long KEY_FORWARD_LASTPRESS = 0L;
/* 255 */   private static long KEY_USE_MAIN_SKILL_LASTPRESS = 0L;
/* 256 */   private static long KEY_A_LASTPRESS = 0L;
/* 257 */   private static long KEY_D_LASTPRESS = 0L;
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
/* 261 */     event.register(KEY_CHANGE_TECHNIQUE);
/* 262 */     event.register(KEY_START_TECHNIQUE);
/* 263 */     event.register(KEY_SIMPLE_DOMAIN);
/* 264 */     event.register(KEY_RESET_TECHNIQUE);
/* 265 */     event.register(KEY_REVERSE_CURSED_TECHNIQUE);
/* 266 */     event.register(KEY_BACKSTEP);
/* 267 */     event.register(KEY_DOMAIN_AMPLIFICATION);
/* 268 */     event.register(KEY_SPACE);
/* 269 */     event.register(KEY_FORWARD);
/* 270 */     event.register(KEY_SWITCH_CURSED_TECHNIQUE);
/* 271 */     event.register(KEY_USE_MAIN_SKILL);
/* 272 */     event.register(KEY_A);
/* 273 */     event.register(KEY_D);
/*     */   }
/*     */   
/*     */   @EventBusSubscriber({Dist.CLIENT})
/*     */   public static class KeyEventListener {
/*     */     @SubscribeEvent
/*     */     public static void onClientTick(TickEvent.ClientTickEvent event) {
/* 280 */       if ((Minecraft.m_91087_()).f_91080_ == null) {
/* 281 */         JujutsucraftModKeyMappings.KEY_CHANGE_TECHNIQUE.m_90859_();
/* 282 */         JujutsucraftModKeyMappings.KEY_START_TECHNIQUE.m_90859_();
/* 283 */         JujutsucraftModKeyMappings.KEY_SIMPLE_DOMAIN.m_90859_();
/* 284 */         JujutsucraftModKeyMappings.KEY_RESET_TECHNIQUE.m_90859_();
/* 285 */         JujutsucraftModKeyMappings.KEY_REVERSE_CURSED_TECHNIQUE.m_90859_();
/* 286 */         JujutsucraftModKeyMappings.KEY_BACKSTEP.m_90859_();
/* 287 */         JujutsucraftModKeyMappings.KEY_DOMAIN_AMPLIFICATION.m_90859_();
/* 288 */         JujutsucraftModKeyMappings.KEY_SPACE.m_90859_();
/* 289 */         JujutsucraftModKeyMappings.KEY_FORWARD.m_90859_();
/* 290 */         JujutsucraftModKeyMappings.KEY_SWITCH_CURSED_TECHNIQUE.m_90859_();
/* 291 */         JujutsucraftModKeyMappings.KEY_USE_MAIN_SKILL.m_90859_();
/* 292 */         JujutsucraftModKeyMappings.KEY_A.m_90859_();
/* 293 */         JujutsucraftModKeyMappings.KEY_D.m_90859_();
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModKeyMappings.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */