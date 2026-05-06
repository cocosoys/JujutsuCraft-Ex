/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.block.BlockGravelBlock;
/*    */ import net.mcreator.jujutsucraft.block.BlockRedBlock;
/*    */ import net.mcreator.jujutsucraft.block.BlockUniverseBlock;
/*    */ import net.mcreator.jujutsucraft.block.CoffinoftheIronmountain1Block;
/*    */ import net.mcreator.jujutsucraft.block.CoffinoftheIronmountain2Block;
/*    */ import net.mcreator.jujutsucraft.block.CursedBlockBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainBloodBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainBlueSkyBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainBoneBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainCloudBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainDarkStoneBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainFenceBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainFlowerBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainGrassBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainHoleBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainIceBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainPlanksBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainPodzolBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainSandBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainStoneBricksBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainWaterBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainWhiteBlock;
/*    */ import net.mcreator.jujutsucraft.block.InBarrierBlock;
/*    */ import net.mcreator.jujutsucraft.block.JujutsuBarrierBlock;
/*    */ import net.mcreator.jujutsucraft.block.SchoolBellBlock;
/*    */ import net.minecraft.world.level.block.Block;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.client.event.RegisterColorHandlersEvent;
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
/*    */ public class JujutsucraftModBlocks
/*    */ {
/* 46 */   public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, "jujutsucraft");
/* 47 */   public static final RegistryObject<Block> JUJUTSU_BARRIER = REGISTRY.register("jujutsu_barrier", () -> new JujutsuBarrierBlock());
/* 48 */   public static final RegistryObject<Block> COFFINOFTHE_IRONMOUNTAIN_1 = REGISTRY.register("coffinofthe_ironmountain_1", () -> new CoffinoftheIronmountain1Block());
/* 49 */   public static final RegistryObject<Block> COFFINOFTHE_IRONMOUNTAIN_2 = REGISTRY.register("coffinofthe_ironmountain_2", () -> new CoffinoftheIronmountain2Block());
/* 50 */   public static final RegistryObject<Block> BLOCK_GRAVEL = REGISTRY.register("block_gravel", () -> new BlockGravelBlock());
/* 51 */   public static final RegistryObject<Block> BLOCK_UNIVERSE = REGISTRY.register("block_universe", () -> new BlockUniverseBlock());
/* 52 */   public static final RegistryObject<Block> IN_BARRIER = REGISTRY.register("in_barrier", () -> new InBarrierBlock());
/* 53 */   public static final RegistryObject<Block> BLOCK_RED = REGISTRY.register("block_red", () -> new BlockRedBlock());
/* 54 */   public static final RegistryObject<Block> DOMAIN_GRASS = REGISTRY.register("domain_grass", () -> new DomainGrassBlock());
/* 55 */   public static final RegistryObject<Block> DOMAIN_SAND = REGISTRY.register("domain_sand", () -> new DomainSandBlock());
/* 56 */   public static final RegistryObject<Block> DOMAIN_WATER = REGISTRY.register("domain_water", () -> new DomainWaterBlock());
/* 57 */   public static final RegistryObject<Block> DOMAIN_BONE = REGISTRY.register("domain_bone", () -> new DomainBoneBlock());
/* 58 */   public static final RegistryObject<Block> SCHOOL_BELL = REGISTRY.register("school_bell", () -> new SchoolBellBlock());
/* 59 */   public static final RegistryObject<Block> DOMAIN_FLOWER = REGISTRY.register("domain_flower", () -> new DomainFlowerBlock());
/* 60 */   public static final RegistryObject<Block> DOMAIN_BLUE_SKY = REGISTRY.register("domain_blue_sky", () -> new DomainBlueSkyBlock());
/* 61 */   public static final RegistryObject<Block> DOMAIN_CLOUD = REGISTRY.register("domain_cloud", () -> new DomainCloudBlock());
/* 62 */   public static final RegistryObject<Block> DOMAIN_STONE_BRICKS = REGISTRY.register("domain_stone_bricks", () -> new DomainStoneBricksBlock());
/* 63 */   public static final RegistryObject<Block> CURSED_BLOCK = REGISTRY.register("cursed_block", () -> new CursedBlockBlock());
/* 64 */   public static final RegistryObject<Block> DOMAIN_ICE = REGISTRY.register("domain_ice", () -> new DomainIceBlock());
/* 65 */   public static final RegistryObject<Block> DOMAIN_BLOOD = REGISTRY.register("domain_blood", () -> new DomainBloodBlock());
/* 66 */   public static final RegistryObject<Block> DOMAIN_PLANKS = REGISTRY.register("domain_planks", () -> new DomainPlanksBlock());
/* 67 */   public static final RegistryObject<Block> DOMAIN_PODZOL = REGISTRY.register("domain_podzol", () -> new DomainPodzolBlock());
/* 68 */   public static final RegistryObject<Block> DOMAIN_WHITE = REGISTRY.register("domain_white", () -> new DomainWhiteBlock());
/* 69 */   public static final RegistryObject<Block> DOMAIN = REGISTRY.register("domain", () -> new DomainBlock());
/* 70 */   public static final RegistryObject<Block> DOMAIN_DARK_STONE = REGISTRY.register("domain_dark_stone", () -> new DomainDarkStoneBlock());
/* 71 */   public static final RegistryObject<Block> DOMAIN_FENCE = REGISTRY.register("domain_fence", () -> new DomainFenceBlock());
/* 72 */   public static final RegistryObject<Block> DOMAIN_HOLE = REGISTRY.register("domain_hole", () -> new DomainHoleBlock());
/*    */ 
/*    */   
/*    */   @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
/*    */   public static class BlocksClientSideHandler
/*    */   {
/*    */     @SubscribeEvent
/*    */     public static void blockColorLoad(RegisterColorHandlersEvent.Block event) {
/* 80 */       DomainGrassBlock.blockColorLoad(event);
/* 81 */       DomainPodzolBlock.blockColorLoad(event);
/*    */     }
/*    */     
/*    */     @SubscribeEvent
/*    */     public static void itemColorLoad(RegisterColorHandlersEvent.Item event) {
/* 86 */       DomainGrassBlock.itemColorLoad(event);
/* 87 */       DomainPodzolBlock.itemColorLoad(event);
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModBlocks.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */