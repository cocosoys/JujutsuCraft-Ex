/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.world.entity.ai.attributes.RangedAttribute;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
/*    */ import net.minecraftforge.event.entity.player.PlayerEvent;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ import net.minecraftforge.registries.DeferredRegister;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ import net.minecraftforge.registries.RegistryObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
/*    */ public class JujutsucraftModAttributes
/*    */ {
/* 24 */   public static final DeferredRegister<Attribute> REGISTRY = DeferredRegister.create(ForgeRegistries.ATTRIBUTES, "jujutsucraft");
/* 25 */   public static final RegistryObject<Attribute> SIZE = REGISTRY.register("size", () -> (new RangedAttribute("attribute.jujutsucraft.size", 1.0D, 0.1D, 500.0D)).m_22084_(true));
/* 26 */   public static final RegistryObject<Attribute> PROFESSION = REGISTRY.register("profession", () -> (new RangedAttribute("attribute.jujutsucraft.profession", 0.0D, 0.0D, 0.0D)).m_22084_(true));
/* 27 */   public static final RegistryObject<Attribute> ANIMATION_1 = REGISTRY.register("animation_1", () -> (new RangedAttribute("attribute.jujutsucraft.animation_1", 0.0D, -1000.0D, 1000.0D)).m_22084_(true));
/* 28 */   public static final RegistryObject<Attribute> ANIMATION_2 = REGISTRY.register("animation_2", () -> (new RangedAttribute("attribute.jujutsucraft.animation_2", 0.0D, -1000.0D, 1000.0D)).m_22084_(true));
/*    */   
/*    */   @SubscribeEvent
/*    */   public static void addAttributes(EntityAttributeModificationEvent event) {
/* 32 */     event.getTypes().forEach(entity -> event.add(entity, (Attribute)SIZE.get()));
/* 33 */     event.add(EntityType.f_20532_, (Attribute)PROFESSION.get());
/* 34 */     event.getTypes().forEach(entity -> event.add(entity, (Attribute)ANIMATION_1.get()));
/* 35 */     event.getTypes().forEach(entity -> event.add(entity, (Attribute)ANIMATION_2.get()));
/*    */   }
/*    */   
/*    */   @EventBusSubscriber
/*    */   public static class PlayerAttributesSync {
/*    */     @SubscribeEvent
/*    */     public static void playerClone(PlayerEvent.Clone event) {
/* 42 */       Player oldPlayer = event.getOriginal();
/* 43 */       Player newPlayer = event.getEntity();
/* 44 */       newPlayer.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(oldPlayer.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22115_());
/* 45 */       newPlayer.m_21051_((Attribute)JujutsucraftModAttributes.PROFESSION.get()).m_22100_(oldPlayer.m_21051_((Attribute)JujutsucraftModAttributes.PROFESSION.get()).m_22115_());
/* 46 */       newPlayer.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(oldPlayer.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22115_());
/* 47 */       newPlayer.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(oldPlayer.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22115_());
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModAttributes.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */