/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import dev.kosmx.playerAnim.api.layered.IAnimation;
/*     */ import dev.kosmx.playerAnim.api.layered.KeyframeAnimationPlayer;
/*     */ import dev.kosmx.playerAnim.api.layered.ModifierLayer;
/*     */ import dev.kosmx.playerAnim.core.data.KeyframeAnimation;
/*     */ import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
/*     */ import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationFactory;
/*     */ import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.client.player.AbstractClientPlayer;
/*     */ import net.minecraft.network.FriendlyByteBuf;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.api.distmarker.OnlyIn;
/*     */ import net.minecraftforge.eventbus.api.Event;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
/*     */ import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
/*     */ import net.minecraftforge.network.NetworkEvent;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @EventBusSubscriber(modid = "jujutsucraft", bus = Mod.EventBusSubscriber.Bus.MOD)
/*     */ public class SetupAnimationsProcedure
/*     */ {
/*     */   @OnlyIn(Dist.CLIENT)
/*     */   @SubscribeEvent
/*     */   public static void onClientSetup(FMLClientSetupEvent event) {
/*  39 */     PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(new ResourceLocation("jujutsucraft", "player_animation"), 1000, SetupAnimationsProcedure::registerPlayerAnimations);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @OnlyIn(Dist.CLIENT)
/*     */   private static IAnimation registerPlayerAnimations(AbstractClientPlayer player) {
/*  48 */     return (IAnimation)new ModifierLayer();
/*     */   }
/*     */   
/*     */   public static class JujutsucraftModAnimationMessage {
/*     */     String animation;
/*     */     int target;
/*     */     boolean override;
/*     */     
/*     */     public JujutsucraftModAnimationMessage(String animation, int target, boolean override) {
/*  57 */       this.animation = animation;
/*  58 */       this.target = target;
/*  59 */       this.override = override;
/*     */     }
/*     */     
/*     */     public JujutsucraftModAnimationMessage(FriendlyByteBuf buffer) {
/*  63 */       this.animation = buffer.m_130277_();
/*  64 */       this.target = buffer.readInt();
/*  65 */       this.override = buffer.readBoolean();
/*     */     }
/*     */     
/*     */     public static void buffer(JujutsucraftModAnimationMessage message, FriendlyByteBuf buffer) {
/*  69 */       buffer.m_130070_(message.animation);
/*  70 */       buffer.writeInt(message.target);
/*  71 */       buffer.writeBoolean(message.override);
/*     */     }
/*     */     
/*     */     public static void handler(JujutsucraftModAnimationMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
/*  75 */       NetworkEvent.Context context = contextSupplier.get();
/*  76 */       context.enqueueWork(() -> {
/*     */             if (context.getDirection().getReceptionSide().isClient()) {
/*     */               handleClientSide(message);
/*     */             }
/*     */           });
/*  81 */       context.setPacketHandled(true);
/*     */     }
/*     */     
/*     */     @OnlyIn(Dist.CLIENT)
/*     */     private static void handleClientSide(JujutsucraftModAnimationMessage message) {
/*  86 */       Minecraft mc = Minecraft.m_91087_();
/*  87 */       if (mc.f_91074_ != null && mc.f_91073_ != null) {
/*  88 */         Player player = (Player)mc.f_91073_.m_6815_(message.target);
/*  89 */         if (player instanceof AbstractClientPlayer) {
/*  90 */           SetupAnimationsProcedure.setAnimationClientside(player, message.animation, message.override);
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void registerMessage(FMLCommonSetupEvent event) {
/*  98 */     JujutsucraftMod.addNetworkMessage(JujutsucraftModAnimationMessage.class, JujutsucraftModAnimationMessage::buffer, JujutsucraftModAnimationMessage::new, JujutsucraftModAnimationMessage::handler);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @OnlyIn(Dist.CLIENT)
/*     */   public static void setAnimationClientside(Player player, String anim, boolean override) {
/* 108 */     if (player instanceof AbstractClientPlayer) { AbstractClientPlayer player_ = (AbstractClientPlayer)player;
/*     */       
/* 110 */       ModifierLayer<IAnimation> animation = (ModifierLayer<IAnimation>)PlayerAnimationAccess.getPlayerAssociatedData(player_).get(new ResourceLocation("jujutsucraft", "player_animation"));
/*     */       
/* 112 */       if (animation == null) {
/*     */         return;
/*     */       }
/*     */       
/* 116 */       if (override || !animation.isActive()) {
/* 117 */         ResourceLocation animRL = new ResourceLocation("jujutsucraft", anim);
/* 118 */         KeyframeAnimation retrievedAnimation = PlayerAnimationRegistry.getAnimation(animRL);
/*     */         
/* 120 */         if (retrievedAnimation == null) {
/*     */           return;
/*     */         }
/*     */         
/* 124 */         animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(retrievedAnimation));
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   public static void execute() {
/* 130 */     execute(null);
/*     */   }
/*     */   
/*     */   private static void execute(@Nullable Event event) {}
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SetupAnimationsProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */