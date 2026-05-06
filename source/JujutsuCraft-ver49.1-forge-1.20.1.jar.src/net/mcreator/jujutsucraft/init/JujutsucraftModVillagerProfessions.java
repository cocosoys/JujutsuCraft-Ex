/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import java.util.Collection;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.function.Supplier;
/*    */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*    */ import net.minecraft.core.Holder;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.world.entity.ai.village.poi.PoiType;
/*    */ import net.minecraft.world.entity.ai.village.poi.PoiTypes;
/*    */ import net.minecraft.world.entity.npc.VillagerProfession;
/*    */ import net.minecraft.world.level.block.Block;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ import net.minecraftforge.registries.DeferredRegister;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ import net.minecraftforge.registries.RegisterEvent;
/*    */ import net.minecraftforge.registries.RegistryObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
/*    */ public class JujutsucraftModVillagerProfessions
/*    */ {
/* 34 */   private static final Map<String, ProfessionPoiType> POI_TYPES = new HashMap<>();
/* 35 */   public static final DeferredRegister<VillagerProfession> PROFESSIONS = DeferredRegister.create(ForgeRegistries.VILLAGER_PROFESSIONS, "jujutsucraft");
/* 36 */   public static final RegistryObject<VillagerProfession> PROFESSION_JUJUTSU_SORCERER = registerProfession("profession_jujutsu_sorcerer", () -> (Block)JujutsucraftModBlocks.CURSED_BLOCK.get(), () -> (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:slow_motion_end")));
/*    */ 
/*    */   
/*    */   private static RegistryObject<VillagerProfession> registerProfession(String name, Supplier<Block> block, Supplier<SoundEvent> soundEvent) {
/* 40 */     POI_TYPES.put(name, new ProfessionPoiType(block, null));
/* 41 */     return PROFESSIONS.register(name, () -> {
/*    */           Predicate<Holder<PoiType>> poiPredicate = ();
/*    */           return new VillagerProfession("jujutsucraft:" + name, poiPredicate, poiPredicate, ImmutableSet.of(), ImmutableSet.of(), soundEvent.get());
/*    */         });
/*    */   }
/*    */   
/*    */   @SubscribeEvent
/*    */   public static void registerProfessionPointsOfInterest(RegisterEvent event) {
/* 49 */     event.register(ForgeRegistries.Keys.POI_TYPES, registerHelper -> {
/*    */           for (Map.Entry<String, ProfessionPoiType> entry : POI_TYPES.entrySet()) {
/*    */             Block block = ((ProfessionPoiType)entry.getValue()).block.get();
/*    */             String name = entry.getKey();
/*    */             Optional<Holder<PoiType>> existingCheck = PoiTypes.m_218075_(block.m_49966_());
/*    */             if (existingCheck.isPresent()) {
/*    */               JujutsucraftMod.LOGGER.error("Skipping villager profession " + name + " that uses POI block " + String.valueOf(block) + " that is already in use by " + String.valueOf(existingCheck));
/*    */               continue;
/*    */             } 
/*    */             PoiType poiType = new PoiType((Set)ImmutableSet.copyOf((Collection)block.m_49965_().m_61056_()), 1, 1);
/*    */             registerHelper.register(name, poiType);
/*    */             ((ProfessionPoiType)entry.getValue()).poiType = ForgeRegistries.POI_TYPES.getHolder(poiType).get();
/*    */           } 
/*    */         });
/*    */   }
/*    */   
/*    */   private static class ProfessionPoiType {
/*    */     final Supplier<Block> block;
/*    */     Holder<PoiType> poiType;
/*    */     
/*    */     ProfessionPoiType(Supplier<Block> block, Holder<PoiType> poiType) {
/* 70 */       this.block = block;
/* 71 */       this.poiType = poiType;
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModVillagerProfessions.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */