/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import net.minecraft.world.level.block.Block;
/*    */ import net.minecraft.world.level.block.entity.BlockEntityType;
/*    */ import net.minecraftforge.registries.DeferredRegister;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ import net.minecraftforge.registries.RegistryObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JujutsucraftModBlockEntities
/*    */ {
/* 43 */   public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, "jujutsucraft");
/* 44 */   public static final RegistryObject<BlockEntityType<?>> JUJUTSU_BARRIER = register("jujutsu_barrier", JujutsucraftModBlocks.JUJUTSU_BARRIER, net.mcreator.jujutsucraft.block.entity.JujutsuBarrierBlockEntity::new);
/* 45 */   public static final RegistryObject<BlockEntityType<?>> COFFINOFTHE_IRONMOUNTAIN_1 = register("coffinofthe_ironmountain_1", JujutsucraftModBlocks.COFFINOFTHE_IRONMOUNTAIN_1, net.mcreator.jujutsucraft.block.entity.CoffinoftheIronmountain1BlockEntity::new);
/* 46 */   public static final RegistryObject<BlockEntityType<?>> COFFINOFTHE_IRONMOUNTAIN_2 = register("coffinofthe_ironmountain_2", JujutsucraftModBlocks.COFFINOFTHE_IRONMOUNTAIN_2, net.mcreator.jujutsucraft.block.entity.CoffinoftheIronmountain2BlockEntity::new);
/* 47 */   public static final RegistryObject<BlockEntityType<?>> BLOCK_GRAVEL = register("block_gravel", JujutsucraftModBlocks.BLOCK_GRAVEL, net.mcreator.jujutsucraft.block.entity.BlockGravelBlockEntity::new);
/* 48 */   public static final RegistryObject<BlockEntityType<?>> BLOCK_UNIVERSE = register("block_universe", JujutsucraftModBlocks.BLOCK_UNIVERSE, net.mcreator.jujutsucraft.block.entity.BlockUniverseBlockEntity::new);
/* 49 */   public static final RegistryObject<BlockEntityType<?>> IN_BARRIER = register("in_barrier", JujutsucraftModBlocks.IN_BARRIER, net.mcreator.jujutsucraft.block.entity.InBarrierBlockEntity::new);
/* 50 */   public static final RegistryObject<BlockEntityType<?>> BLOCK_RED = register("block_red", JujutsucraftModBlocks.BLOCK_RED, net.mcreator.jujutsucraft.block.entity.BlockRedBlockEntity::new);
/* 51 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_GRASS = register("domain_grass", JujutsucraftModBlocks.DOMAIN_GRASS, net.mcreator.jujutsucraft.block.entity.DomainGrassBlockEntity::new);
/* 52 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_SAND = register("domain_sand", JujutsucraftModBlocks.DOMAIN_SAND, net.mcreator.jujutsucraft.block.entity.DomainSandBlockEntity::new);
/* 53 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_WATER = register("domain_water", JujutsucraftModBlocks.DOMAIN_WATER, net.mcreator.jujutsucraft.block.entity.DomainWaterBlockEntity::new);
/* 54 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_BONE = register("domain_bone", JujutsucraftModBlocks.DOMAIN_BONE, net.mcreator.jujutsucraft.block.entity.DomainBoneBlockEntity::new);
/* 55 */   public static final RegistryObject<BlockEntityType<?>> SCHOOL_BELL = register("school_bell", JujutsucraftModBlocks.SCHOOL_BELL, net.mcreator.jujutsucraft.block.entity.SchoolBellBlockEntity::new);
/* 56 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_FLOWER = register("domain_flower", JujutsucraftModBlocks.DOMAIN_FLOWER, net.mcreator.jujutsucraft.block.entity.DomainFlowerBlockEntity::new);
/* 57 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_BLUE_SKY = register("domain_blue_sky", JujutsucraftModBlocks.DOMAIN_BLUE_SKY, net.mcreator.jujutsucraft.block.entity.DomainBlueSkyBlockEntity::new);
/* 58 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_CLOUD = register("domain_cloud", JujutsucraftModBlocks.DOMAIN_CLOUD, net.mcreator.jujutsucraft.block.entity.DomainCloudBlockEntity::new);
/* 59 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_STONE_BRICKS = register("domain_stone_bricks", JujutsucraftModBlocks.DOMAIN_STONE_BRICKS, net.mcreator.jujutsucraft.block.entity.DomainStoneBricksBlockEntity::new);
/* 60 */   public static final RegistryObject<BlockEntityType<?>> CURSED_BLOCK = register("cursed_block", JujutsucraftModBlocks.CURSED_BLOCK, net.mcreator.jujutsucraft.block.entity.CursedBlockBlockEntity::new);
/* 61 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_ICE = register("domain_ice", JujutsucraftModBlocks.DOMAIN_ICE, net.mcreator.jujutsucraft.block.entity.DomainIceBlockEntity::new);
/* 62 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_BLOOD = register("domain_blood", JujutsucraftModBlocks.DOMAIN_BLOOD, net.mcreator.jujutsucraft.block.entity.DomainBloodBlockEntity::new);
/* 63 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_PLANKS = register("domain_planks", JujutsucraftModBlocks.DOMAIN_PLANKS, net.mcreator.jujutsucraft.block.entity.DomainPlanksBlockEntity::new);
/* 64 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_PODZOL = register("domain_podzol", JujutsucraftModBlocks.DOMAIN_PODZOL, net.mcreator.jujutsucraft.block.entity.DomainPodzolBlockEntity::new);
/* 65 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_WHITE = register("domain_white", JujutsucraftModBlocks.DOMAIN_WHITE, net.mcreator.jujutsucraft.block.entity.DomainWhiteBlockEntity::new);
/* 66 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN = register("domain", JujutsucraftModBlocks.DOMAIN, net.mcreator.jujutsucraft.block.entity.DomainBlockEntity::new);
/* 67 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_DARK_STONE = register("domain_dark_stone", JujutsucraftModBlocks.DOMAIN_DARK_STONE, net.mcreator.jujutsucraft.block.entity.DomainDarkStoneBlockEntity::new);
/* 68 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_FENCE = register("domain_fence", JujutsucraftModBlocks.DOMAIN_FENCE, net.mcreator.jujutsucraft.block.entity.DomainFenceBlockEntity::new);
/* 69 */   public static final RegistryObject<BlockEntityType<?>> DOMAIN_HOLE = register("domain_hole", JujutsucraftModBlocks.DOMAIN_HOLE, net.mcreator.jujutsucraft.block.entity.DomainHoleBlockEntity::new);
/*    */ 
/*    */ 
/*    */   
/*    */   private static RegistryObject<BlockEntityType<?>> register(String registryname, RegistryObject<Block> block, BlockEntityType.BlockEntitySupplier<?> supplier) {
/* 74 */     return REGISTRY.register(registryname, () -> BlockEntityType.Builder.m_155273_(supplier, new Block[] { (Block)block.get() }).m_58966_(null));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModBlockEntities.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */