/*     */ package net.mcreator.jujutsucraft.init;
/*     */ 
/*     */ import java.util.function.Supplier;
/*     */ import net.mcreator.jujutsucraft.item.ArmorInstantSpiritBodyofDistortedKillingItem;
/*     */ import net.mcreator.jujutsucraft.item.BlackRopeItem;
/*     */ import net.mcreator.jujutsucraft.item.BlazingCourageItem;
/*     */ import net.mcreator.jujutsucraft.item.BlindfoldBandageItem;
/*     */ import net.mcreator.jujutsucraft.item.BroomItem;
/*     */ import net.mcreator.jujutsucraft.item.BulletBallItem;
/*     */ import net.mcreator.jujutsucraft.item.BulletFlameItem;
/*     */ import net.mcreator.jujutsucraft.item.ClawsItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesAngelItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesChosoItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesDagonItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesDecisiveBattleItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesFushiguroTojiItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesGetoItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesHakariKinjiItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesInoTakuma1Item;
/*     */ import net.mcreator.jujutsucraft.item.ClothesInoTakuma2Item;
/*     */ import net.mcreator.jujutsucraft.item.ClothesIshigoriItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesJogoItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesKashimoHajimeItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesKiraraItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesKusakabeItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesMiguelItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesNanamiItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesNishimiyaItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesReggieStarItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesSukunaFushiguroItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesTodoAoiItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesUraumeItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesUroItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesYorozuItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesZenin2Item;
/*     */ import net.mcreator.jujutsucraft.item.ClothesZeninItem;
/*     */ import net.mcreator.jujutsucraft.item.ClothesZeninNaobitoItem;
/*     */ import net.mcreator.jujutsucraft.item.ConfiscationItem;
/*     */ import net.mcreator.jujutsucraft.item.CopiedCursedTechniqueItem;
/*     */ import net.mcreator.jujutsucraft.item.CostumeTakabaItem;
/*     */ import net.mcreator.jujutsucraft.item.CursedSpiritArmouryItem;
/*     */ import net.mcreator.jujutsucraft.item.CursedSpiritBallItem;
/*     */ import net.mcreator.jujutsucraft.item.CursedTechniqueChangerItem;
/*     */ import net.mcreator.jujutsucraft.item.CursedTechniqueStarterItem;
/*     */ import net.mcreator.jujutsucraft.item.DaitenguFanItem;
/*     */ import net.mcreator.jujutsucraft.item.DeathPaintingItem;
/*     */ import net.mcreator.jujutsucraft.item.DebuggerJrItem;
/*     */ import net.mcreator.jujutsucraft.item.Demotion1Item;
/*     */ import net.mcreator.jujutsucraft.item.DragonBoneItem;
/*     */ import net.mcreator.jujutsucraft.item.ExecutionersSwordItem;
/*     */ import net.mcreator.jujutsucraft.item.EyeItem;
/*     */ import net.mcreator.jujutsucraft.item.FesterLifeBladeItem;
/*     */ import net.mcreator.jujutsucraft.item.GStaffItem;
/*     */ import net.mcreator.jujutsucraft.item.GarudaItemBallItem;
/*     */ import net.mcreator.jujutsucraft.item.GarudaItemItem;
/*     */ import net.mcreator.jujutsucraft.item.GavelBigItem;
/*     */ import net.mcreator.jujutsucraft.item.GavelItem;
/*     */ import net.mcreator.jujutsucraft.item.GavelLongItem;
/*     */ import net.mcreator.jujutsucraft.item.GlassesMakiItem;
/*     */ import net.mcreator.jujutsucraft.item.HairFushiguroMegumiItem;
/*     */ import net.mcreator.jujutsucraft.item.HammerItem;
/*     */ import net.mcreator.jujutsucraft.item.HanamiEyeItem;
/*     */ import net.mcreator.jujutsucraft.item.HanamiHandItem;
/*     */ import net.mcreator.jujutsucraft.item.HarisenItem;
/*     */ import net.mcreator.jujutsucraft.item.HeadJetItem;
/*     */ import net.mcreator.jujutsucraft.item.HeadPropellerItem;
/*     */ import net.mcreator.jujutsucraft.item.HitenItem;
/*     */ import net.mcreator.jujutsucraft.item.HumanStockCarItem;
/*     */ import net.mcreator.jujutsucraft.item.HumanStockItem;
/*     */ import net.mcreator.jujutsucraft.item.InsectArmorItem;
/*     */ import net.mcreator.jujutsucraft.item.InvertedSpearOfHeavenItem;
/*     */ import net.mcreator.jujutsucraft.item.ItadoriArmItem;
/*     */ import net.mcreator.jujutsucraft.item.ItadoriYujiPaperItem;
/*     */ import net.mcreator.jujutsucraft.item.ItemBulletItem;
/*     */ import net.mcreator.jujutsucraft.item.ItemDollItem;
/*     */ import net.mcreator.jujutsucraft.item.ItemInsectItem;
/*     */ import net.mcreator.jujutsucraft.item.ItemMasterDomainAmplificationItem;
/*     */ import net.mcreator.jujutsucraft.item.ItemMasterDomainExpansionItem;
/*     */ import net.mcreator.jujutsucraft.item.ItemMasterFallingBlossomEmotionItem;
/*     */ import net.mcreator.jujutsucraft.item.ItemMasterPhysicalGiftedItem;
/*     */ import net.mcreator.jujutsucraft.item.ItemMasterReverseCursedTechniqueItem;
/*     */ import net.mcreator.jujutsucraft.item.ItemMasterSimpleDomainItem;
/*     */ import net.mcreator.jujutsucraft.item.ItemMasterSixEyesItem;
/*     */ import net.mcreator.jujutsucraft.item.KitchenKnifeItem;
/*     */ import net.mcreator.jujutsucraft.item.KnifeItem;
/*     */ import net.mcreator.jujutsucraft.item.KurourushiBodyItem;
/*     */ import net.mcreator.jujutsucraft.item.LoudspeakerItem;
/*     */ import net.mcreator.jujutsucraft.item.MahitoHand1Item;
/*     */ import net.mcreator.jujutsucraft.item.MahitoHand2Item;
/*     */ import net.mcreator.jujutsucraft.item.MahoragaBodyItem;
/*     */ import net.mcreator.jujutsucraft.item.MahoragaWheelItem;
/*     */ import net.mcreator.jujutsucraft.item.MeiMeiAxeItem;
/*     */ import net.mcreator.jujutsucraft.item.MuscularBodyItem;
/*     */ import net.mcreator.jujutsucraft.item.MythicalBeastAmberItem;
/*     */ import net.mcreator.jujutsucraft.item.NaginataItem;
/*     */ import net.mcreator.jujutsucraft.item.NailItem;
/*     */ import net.mcreator.jujutsucraft.item.NaoyaCursedSpiritBodyItem;
/*     */ import net.mcreator.jujutsucraft.item.NyoiStaffItem;
/*     */ import net.mcreator.jujutsucraft.item.PendantTodoAoiItem;
/*     */ import net.mcreator.jujutsucraft.item.PistolItem;
/*     */ import net.mcreator.jujutsucraft.item.PlayfulCloudItem;
/*     */ import net.mcreator.jujutsucraft.item.ProfessionChangerItem;
/*     */ import net.mcreator.jujutsucraft.item.Recommendation1Item;
/*     */ import net.mcreator.jujutsucraft.item.Recommendation2Item;
/*     */ import net.mcreator.jujutsucraft.item.RikaBodyItem;
/*     */ import net.mcreator.jujutsucraft.item.ScissorsItem;
/*     */ import net.mcreator.jujutsucraft.item.SickleItem;
/*     */ import net.mcreator.jujutsucraft.item.SlaughterDemonItem;
/*     */ import net.mcreator.jujutsucraft.item.SplitSoulKatanaItem;
/*     */ import net.mcreator.jujutsucraft.item.SukunaBodyItem;
/*     */ import net.mcreator.jujutsucraft.item.SukunaFingerItem;
/*     */ import net.mcreator.jujutsucraft.item.SunglassesItem;
/*     */ import net.mcreator.jujutsucraft.item.SupremeMartialSolutionItem;
/*     */ import net.mcreator.jujutsucraft.item.SwordBlackItem;
/*     */ import net.mcreator.jujutsucraft.item.SwordKusakabeItem;
/*     */ import net.mcreator.jujutsucraft.item.SwordMiwaKasumiItem;
/*     */ import net.mcreator.jujutsucraft.item.SwordOfExterminationItem;
/*     */ import net.mcreator.jujutsucraft.item.SwordOgiItem;
/*     */ import net.mcreator.jujutsucraft.item.SwordOkkotsuYutaItem;
/*     */ import net.mcreator.jujutsucraft.item.SwordOptionItem;
/*     */ import net.mcreator.jujutsucraft.item.SwordShigemoItem;
/*     */ import net.mcreator.jujutsucraft.item.ToothItem;
/*     */ import net.mcreator.jujutsucraft.item.UniformGetoItem;
/*     */ import net.mcreator.jujutsucraft.item.UniformGojoItem;
/*     */ import net.mcreator.jujutsucraft.item.UniformHigurumaItem;
/*     */ import net.mcreator.jujutsucraft.item.UniformItadoriItem;
/*     */ import net.mcreator.jujutsucraft.item.UniformNormalItem;
/*     */ import net.mcreator.jujutsucraft.item.UniformOkkotsuItem;
/*     */ import net.mcreator.jujutsucraft.item.UniformQItem;
/*     */ import net.mcreator.jujutsucraft.item.WeaponNanamiItem;
/*     */ import net.mcreator.jujutsucraft.item.WingKingItem;
/*     */ import net.minecraft.world.item.ArmorItem;
/*     */ import net.minecraft.world.item.BlockItem;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ import net.minecraftforge.common.ForgeSpawnEggItem;
/*     */ import net.minecraftforge.registries.DeferredRegister;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ import net.minecraftforge.registries.RegistryObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JujutsucraftModItems
/*     */ {
/* 148 */   public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, "jujutsucraft");
/* 149 */   public static final RegistryObject<Item> CURSED_TECHNIQUE_CHANGER = REGISTRY.register("cursed_technique_changer", () -> new CursedTechniqueChangerItem());
/* 150 */   public static final RegistryObject<Item> JUJUTSU_BARRIER = block(JujutsucraftModBlocks.JUJUTSU_BARRIER);
/* 151 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_31_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_31_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_31, -1, -1, new Item.Properties()));
/* 152 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_32_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_32_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_32, -1, -1, new Item.Properties()));
/* 153 */   public static final RegistryObject<Item> UNIFORM_NORMAL_HELMET = REGISTRY.register("uniform_normal_helmet", () -> new UniformNormalItem.Helmet());
/* 154 */   public static final RegistryObject<Item> UNIFORM_NORMAL_CHESTPLATE = REGISTRY.register("uniform_normal_chestplate", () -> new UniformNormalItem.Chestplate());
/* 155 */   public static final RegistryObject<Item> UNIFORM_NORMAL_LEGGINGS = REGISTRY.register("uniform_normal_leggings", () -> new UniformNormalItem.Leggings());
/* 156 */   public static final RegistryObject<Item> UNIFORM_NORMAL_BOOTS = REGISTRY.register("uniform_normal_boots", () -> new UniformNormalItem.Boots());
/* 157 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_33_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_33_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_33, -1, -1, new Item.Properties()));
/* 158 */   public static final RegistryObject<Item> JOGO_HEAD_SPAWN_EGG = REGISTRY.register("jogo_head_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.JOGO_HEAD, -16737997, -16777216, new Item.Properties()));
/* 159 */   public static final RegistryObject<Item> SOCCER_PLAYER_SPAWN_EGG = REGISTRY.register("soccer_player_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.SOCCER_PLAYER, -16776961, -65536, new Item.Properties()));
/* 160 */   public static final RegistryObject<Item> JOGO_ASH_SPAWN_EGG = REGISTRY.register("jogo_ash_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.JOGO_ASH, -16737997, -16777216, new Item.Properties()));
/* 161 */   public static final RegistryObject<Item> COFFINOFTHE_IRONMOUNTAIN_1 = block(JujutsucraftModBlocks.COFFINOFTHE_IRONMOUNTAIN_1);
/* 162 */   public static final RegistryObject<Item> COFFINOFTHE_IRONMOUNTAIN_2 = block(JujutsucraftModBlocks.COFFINOFTHE_IRONMOUNTAIN_2);
/* 163 */   public static final RegistryObject<Item> BLOCK_GRAVEL = block(JujutsucraftModBlocks.BLOCK_GRAVEL);
/* 164 */   public static final RegistryObject<Item> DEBUGGER_JR = REGISTRY.register("debugger_jr", () -> new DebuggerJrItem());
/* 165 */   public static final RegistryObject<Item> SLAUGHTER_DEMON = REGISTRY.register("slaughter_demon", () -> new SlaughterDemonItem());
/* 166 */   public static final RegistryObject<Item> INVERTED_SPEAR_OF_HEAVEN = REGISTRY.register("inverted_spear_of_heaven", () -> new InvertedSpearOfHeavenItem());
/* 167 */   public static final RegistryObject<Item> STEVENSON_SCREEN_SPAWN_EGG = REGISTRY.register("stevenson_screen_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.STEVENSON_SCREEN, -1, -1, new Item.Properties()));
/* 168 */   public static final RegistryObject<Item> SWORD_OKKOTSU_YUTA = REGISTRY.register("sword_okkotsu_yuta", () -> new SwordOkkotsuYutaItem());
/* 169 */   public static final RegistryObject<Item> LOUDSPEAKER = REGISTRY.register("loudspeaker", () -> new LoudspeakerItem());
/* 170 */   public static final RegistryObject<Item> SWORD_BLACK = REGISTRY.register("sword_black", () -> new SwordBlackItem());
/* 171 */   public static final RegistryObject<Item> DIVINE_DOG_WHITE_SPAWN_EGG = REGISTRY.register("divine_dog_white_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.DIVINE_DOG_WHITE, -16777216, -16777216, new Item.Properties()));
/* 172 */   public static final RegistryObject<Item> DIVINE_DOG_BLACK_SPAWN_EGG = REGISTRY.register("divine_dog_black_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.DIVINE_DOG_BLACK, -16777216, -16777216, new Item.Properties()));
/* 173 */   public static final RegistryObject<Item> UNIFORM_OKKOTSU_CHESTPLATE = REGISTRY.register("uniform_okkotsu_chestplate", () -> new UniformOkkotsuItem.Chestplate());
/* 174 */   public static final RegistryObject<Item> HAIR_FUSHIGURO_MEGUMI_HELMET = REGISTRY.register("hair_fushiguro_megumi_helmet", () -> new HairFushiguroMegumiItem.Helmet());
/* 175 */   public static final RegistryObject<Item> GREAT_SERPENT_SPAWN_EGG = REGISTRY.register("great_serpent_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.GREAT_SERPENT, -16777216, -16777216, new Item.Properties()));
/* 176 */   public static final RegistryObject<Item> MAX_ELEPHANT_SPAWN_EGG = REGISTRY.register("max_elephant_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.MAX_ELEPHANT, -16777216, -16777216, new Item.Properties()));
/* 177 */   public static final RegistryObject<Item> MAHORAGA_DOG_SPAWN_EGG = REGISTRY.register("mahoraga_dog_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.MAHORAGA_DOG, -16777216, -16777216, new Item.Properties()));
/* 178 */   public static final RegistryObject<Item> MAHORAGA_FROG_SPAWN_EGG = REGISTRY.register("mahoraga_frog_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.MAHORAGA_FROG, -16777216, -16777216, new Item.Properties()));
/* 179 */   public static final RegistryObject<Item> SWORD_OF_EXTERMINATION = REGISTRY.register("sword_of_extermination", () -> new SwordOfExterminationItem());
/* 180 */   public static final RegistryObject<Item> RABBIT_ESCAPE_SPAWN_EGG = REGISTRY.register("rabbit_escape_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.RABBIT_ESCAPE, -16777216, -16777216, new Item.Properties()));
/* 181 */   public static final RegistryObject<Item> MAHORAGA_WHEEL_HELMET = REGISTRY.register("mahoraga_wheel_helmet", () -> new MahoragaWheelItem.Helmet());
/* 182 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_34_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_34_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_34, -1, -1, new Item.Properties()));
/* 183 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_35_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_35_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_35, -1, -1, new Item.Properties()));
/* 184 */   public static final RegistryObject<Item> CURSED_SPIRIT_ARMOURY_CHESTPLATE = REGISTRY.register("cursed_spirit_armoury_chestplate", () -> new CursedSpiritArmouryItem.Chestplate());
/* 185 */   public static final RegistryObject<Item> GLASSES_MAKI_HELMET = REGISTRY.register("glasses_maki_helmet", () -> new GlassesMakiItem.Helmet());
/* 186 */   public static final RegistryObject<Item> GLASSES_MAKI_CHESTPLATE = REGISTRY.register("glasses_maki_chestplate", () -> new GlassesMakiItem.Chestplate());
/* 187 */   public static final RegistryObject<Item> GLASSES_MAKI_LEGGINGS = REGISTRY.register("glasses_maki_leggings", () -> new GlassesMakiItem.Leggings());
/* 188 */   public static final RegistryObject<Item> NAGINATA = REGISTRY.register("naginata", () -> new NaginataItem());
/* 189 */   public static final RegistryObject<Item> UNIFORM_GOJO_HELMET = REGISTRY.register("uniform_gojo_helmet", () -> new UniformGojoItem.Helmet());
/* 190 */   public static final RegistryObject<Item> UNIFORM_GOJO_CHESTPLATE = REGISTRY.register("uniform_gojo_chestplate", () -> new UniformGojoItem.Chestplate());
/* 191 */   public static final RegistryObject<Item> UNIFORM_GOJO_LEGGINGS = REGISTRY.register("uniform_gojo_leggings", () -> new UniformGojoItem.Leggings());
/* 192 */   public static final RegistryObject<Item> UNIFORM_GOJO_BOOTS = REGISTRY.register("uniform_gojo_boots", () -> new UniformGojoItem.Boots());
/* 193 */   public static final RegistryObject<Item> BLINDFOLD_BANDAGE_HELMET = REGISTRY.register("blindfold_bandage_helmet", () -> new BlindfoldBandageItem.Helmet());
/* 194 */   public static final RegistryObject<Item> SUNGLASSES_HELMET = REGISTRY.register("sunglasses_helmet", () -> new SunglassesItem.Helmet());
/* 195 */   public static final RegistryObject<Item> BLOCK_UNIVERSE = block(JujutsucraftModBlocks.BLOCK_UNIVERSE);
/* 196 */   public static final RegistryObject<Item> IN_BARRIER = block(JujutsucraftModBlocks.IN_BARRIER);
/* 197 */   public static final RegistryObject<Item> BLOCK_RED = block(JujutsucraftModBlocks.BLOCK_RED);
/* 198 */   public static final RegistryObject<Item> ITEM_MASTER_PHYSICAL_GIFTED = REGISTRY.register("item_master_physical_gifted", () -> new ItemMasterPhysicalGiftedItem());
/* 199 */   public static final RegistryObject<Item> ITEM_MASTER_SIX_EYES = REGISTRY.register("item_master_six_eyes", () -> new ItemMasterSixEyesItem());
/* 200 */   public static final RegistryObject<Item> WEAPON_NANAMI = REGISTRY.register("weapon_nanami", () -> new WeaponNanamiItem());
/* 201 */   public static final RegistryObject<Item> NYOI_STAFF = REGISTRY.register("nyoi_staff", () -> new NyoiStaffItem());
/* 202 */   public static final RegistryObject<Item> DOMAIN_GRASS = block(JujutsucraftModBlocks.DOMAIN_GRASS);
/* 203 */   public static final RegistryObject<Item> DOMAIN_SAND = block(JujutsucraftModBlocks.DOMAIN_SAND);
/* 204 */   public static final RegistryObject<Item> DOMAIN_WATER = block(JujutsucraftModBlocks.DOMAIN_WATER);
/* 205 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_36_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_36_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_36, -1, -1, new Item.Properties()));
/* 206 */   public static final RegistryObject<Item> CLOTHES_FUSHIGURO_TOJI_CHESTPLATE = REGISTRY.register("clothes_fushiguro_toji_chestplate", () -> new ClothesFushiguroTojiItem.Chestplate());
/* 207 */   public static final RegistryObject<Item> CLOTHES_FUSHIGURO_TOJI_LEGGINGS = REGISTRY.register("clothes_fushiguro_toji_leggings", () -> new ClothesFushiguroTojiItem.Leggings());
/* 208 */   public static final RegistryObject<Item> CLOTHES_ZENIN_CHESTPLATE = REGISTRY.register("clothes_zenin_chestplate", () -> new ClothesZeninItem.Chestplate());
/* 209 */   public static final RegistryObject<Item> CLOTHES_ZENIN_LEGGINGS = REGISTRY.register("clothes_zenin_leggings", () -> new ClothesZeninItem.Leggings());
/* 210 */   public static final RegistryObject<Item> CLOTHES_ZENIN_BOOTS = REGISTRY.register("clothes_zenin_boots", () -> new ClothesZeninItem.Boots());
/* 211 */   public static final RegistryObject<Item> CLOTHES_KASHIMO_HAJIME_HELMET = REGISTRY.register("clothes_kashimo_hajime_helmet", () -> new ClothesKashimoHajimeItem.Helmet());
/* 212 */   public static final RegistryObject<Item> CLOTHES_KASHIMO_HAJIME_CHESTPLATE = REGISTRY.register("clothes_kashimo_hajime_chestplate", () -> new ClothesKashimoHajimeItem.Chestplate());
/* 213 */   public static final RegistryObject<Item> CLOTHES_KASHIMO_HAJIME_LEGGINGS = REGISTRY.register("clothes_kashimo_hajime_leggings", () -> new ClothesKashimoHajimeItem.Leggings());
/* 214 */   public static final RegistryObject<Item> CLOTHES_KASHIMO_HAJIME_BOOTS = REGISTRY.register("clothes_kashimo_hajime_boots", () -> new ClothesKashimoHajimeItem.Boots());
/* 215 */   public static final RegistryObject<Item> MEI_MEI_AXE = REGISTRY.register("mei_mei_axe", () -> new MeiMeiAxeItem());
/* 216 */   public static final RegistryObject<Item> SPLIT_SOUL_KATANA = REGISTRY.register("split_soul_katana", () -> new SplitSoulKatanaItem());
/* 217 */   public static final RegistryObject<Item> KECHIZU_SPAWN_EGG = REGISTRY.register("kechizu_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.KECHIZU, -10092544, -16777114, new Item.Properties()));
/* 218 */   public static final RegistryObject<Item> BLAZING_COURAGE = REGISTRY.register("blazing_courage", () -> new BlazingCourageItem());
/* 219 */   public static final RegistryObject<Item> SWORD_OGI = REGISTRY.register("sword_ogi", () -> new SwordOgiItem());
/* 220 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_37_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_37_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_37, -1, -1, new Item.Properties()));
/* 221 */   public static final RegistryObject<Item> RECOMMENDATION_1 = REGISTRY.register("recommendation_1", () -> new Recommendation1Item());
/* 222 */   public static final RegistryObject<Item> WING_KING_CHESTPLATE = REGISTRY.register("wing_king_chestplate", () -> new WingKingItem.Chestplate());
/* 223 */   public static final RegistryObject<Item> CROW_SPAWN_EGG = REGISTRY.register("crow_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CROW, -1, -1, new Item.Properties()));
/* 224 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_311_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_311_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_311, -1, -1, new Item.Properties()));
/* 225 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_38_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_38_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_38, -1, -1, new Item.Properties()));
/* 226 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_39_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_39_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_39, -1, -1, new Item.Properties()));
/* 227 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_310_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_310_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_310, -1, -1, new Item.Properties()));
/* 228 */   public static final RegistryObject<Item> SWORD_MIWA_KASUMI = REGISTRY.register("sword_miwa_kasumi", () -> new SwordMiwaKasumiItem());
/* 229 */   public static final RegistryObject<Item> MUSCULAR_BODY_CHESTPLATE = REGISTRY.register("muscular_body_chestplate", () -> new MuscularBodyItem.Chestplate());
/* 230 */   public static final RegistryObject<Item> CLOTHES_TODO_AOI_LEGGINGS = REGISTRY.register("clothes_todo_aoi_leggings", () -> new ClothesTodoAoiItem.Leggings());
/* 231 */   public static final RegistryObject<Item> PENDANT_TODO_AOI = REGISTRY.register("pendant_todo_aoi", () -> new PendantTodoAoiItem());
/* 232 */   public static final RegistryObject<Item> CLOTHES_ZENIN_2_CHESTPLATE = REGISTRY.register("clothes_zenin_2_chestplate", () -> new ClothesZenin2Item.Chestplate());
/* 233 */   public static final RegistryObject<Item> CLOTHES_ZENIN_2_LEGGINGS = REGISTRY.register("clothes_zenin_2_leggings", () -> new ClothesZenin2Item.Leggings());
/* 234 */   public static final RegistryObject<Item> CLOTHES_ISHIGORI_HELMET = REGISTRY.register("clothes_ishigori_helmet", () -> new ClothesIshigoriItem.Helmet());
/* 235 */   public static final RegistryObject<Item> CLOTHES_ISHIGORI_CHESTPLATE = REGISTRY.register("clothes_ishigori_chestplate", () -> new ClothesIshigoriItem.Chestplate());
/* 236 */   public static final RegistryObject<Item> CLOTHES_ISHIGORI_LEGGINGS = REGISTRY.register("clothes_ishigori_leggings", () -> new ClothesIshigoriItem.Leggings());
/* 237 */   public static final RegistryObject<Item> TOAD_2_SPAWN_EGG = REGISTRY.register("toad_2_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.TOAD_2, -16777216, -16777216, new Item.Properties()));
/* 238 */   public static final RegistryObject<Item> ITEM_MASTER_DOMAIN_EXPANSION = REGISTRY.register("item_master_domain_expansion", () -> new ItemMasterDomainExpansionItem());
/* 239 */   public static final RegistryObject<Item> RECOMMENDATION_2 = REGISTRY.register("recommendation_2", () -> new Recommendation2Item());
/* 240 */   public static final RegistryObject<Item> ITEM_MASTER_SIMPLE_DOMAIN = REGISTRY.register("item_master_simple_domain", () -> new ItemMasterSimpleDomainItem());
/* 241 */   public static final RegistryObject<Item> ITEM_MASTER_REVERSE_CURSED_TECHNIQUE = REGISTRY.register("item_master_reverse_cursed_technique", () -> new ItemMasterReverseCursedTechniqueItem());
/* 242 */   public static final RegistryObject<Item> MAHITO_HAND_2 = REGISTRY.register("mahito_hand_2", () -> new MahitoHand2Item());
/* 243 */   public static final RegistryObject<Item> HANAMI_HAND = REGISTRY.register("hanami_hand", () -> new HanamiHandItem());
/* 244 */   public static final RegistryObject<Item> ITEM_INSECT = REGISTRY.register("item_insect", () -> new ItemInsectItem());
/* 245 */   public static final RegistryObject<Item> DOMAIN_BONE = block(JujutsucraftModBlocks.DOMAIN_BONE);
/* 246 */   public static final RegistryObject<Item> SUKUNA_BODY_CHESTPLATE = REGISTRY.register("sukuna_body_chestplate", () -> new SukunaBodyItem.Chestplate());
/* 247 */   public static final RegistryObject<Item> SUPREME_MARTIAL_SOLUTION = REGISTRY.register("supreme_martial_solution", () -> new SupremeMartialSolutionItem());
/* 248 */   public static final RegistryObject<Item> HITEN = REGISTRY.register("hiten", () -> new HitenItem());
/* 249 */   public static final RegistryObject<Item> PIERCING_OX_SPAWN_EGG = REGISTRY.register("piercing_ox_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.PIERCING_OX, -16777216, -16777216, new Item.Properties()));
/* 250 */   public static final RegistryObject<Item> ROUND_DEER_SPAWN_EGG = REGISTRY.register("round_deer_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ROUND_DEER, -16777216, -16777216, new Item.Properties()));
/* 251 */   public static final RegistryObject<Item> COSTUME_TAKABA_HELMET = REGISTRY.register("costume_takaba_helmet", () -> new CostumeTakabaItem.Helmet());
/* 252 */   public static final RegistryObject<Item> COSTUME_TAKABA_CHESTPLATE = REGISTRY.register("costume_takaba_chestplate", () -> new CostumeTakabaItem.Chestplate());
/* 253 */   public static final RegistryObject<Item> COSTUME_TAKABA_LEGGINGS = REGISTRY.register("costume_takaba_leggings", () -> new CostumeTakabaItem.Leggings());
/* 254 */   public static final RegistryObject<Item> COSTUME_TAKABA_BOOTS = REGISTRY.register("costume_takaba_boots", () -> new CostumeTakabaItem.Boots());
/* 255 */   public static final RegistryObject<Item> HARISEN = REGISTRY.register("harisen", () -> new HarisenItem());
/* 256 */   public static final RegistryObject<Item> UNIFORM_GETO_LEGGINGS = REGISTRY.register("uniform_geto_leggings", () -> new UniformGetoItem.Leggings());
/* 257 */   public static final RegistryObject<Item> CLOTHES_GETO_HELMET = REGISTRY.register("clothes_geto_helmet", () -> new ClothesGetoItem.Helmet());
/* 258 */   public static final RegistryObject<Item> CLOTHES_GETO_CHESTPLATE = REGISTRY.register("clothes_geto_chestplate", () -> new ClothesGetoItem.Chestplate());
/* 259 */   public static final RegistryObject<Item> CLOTHES_GETO_LEGGINGS = REGISTRY.register("clothes_geto_leggings", () -> new ClothesGetoItem.Leggings());
/* 260 */   public static final RegistryObject<Item> CLOTHES_GETO_BOOTS = REGISTRY.register("clothes_geto_boots", () -> new ClothesGetoItem.Boots());
/* 261 */   public static final RegistryObject<Item> CURSED_SPIRIT_BALL = REGISTRY.register("cursed_spirit_ball", () -> new CursedSpiritBallItem());
/* 262 */   public static final RegistryObject<Item> CLOTHES_DECISIVE_BATTLE_HELMET = REGISTRY.register("clothes_decisive_battle_helmet", () -> new ClothesDecisiveBattleItem.Helmet());
/* 263 */   public static final RegistryObject<Item> CLOTHES_DECISIVE_BATTLE_CHESTPLATE = REGISTRY.register("clothes_decisive_battle_chestplate", () -> new ClothesDecisiveBattleItem.Chestplate());
/* 264 */   public static final RegistryObject<Item> CLOTHES_DECISIVE_BATTLE_LEGGINGS = REGISTRY.register("clothes_decisive_battle_leggings", () -> new ClothesDecisiveBattleItem.Leggings());
/* 265 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_312_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_312_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_312, -1, -1, new Item.Properties()));
/* 266 */   public static final RegistryObject<Item> KUROURUSHI_BODY_HELMET = REGISTRY.register("kurourushi_body_helmet", () -> new KurourushiBodyItem.Helmet());
/* 267 */   public static final RegistryObject<Item> KUROURUSHI_BODY_CHESTPLATE = REGISTRY.register("kurourushi_body_chestplate", () -> new KurourushiBodyItem.Chestplate());
/* 268 */   public static final RegistryObject<Item> KUROURUSHI_BODY_LEGGINGS = REGISTRY.register("kurourushi_body_leggings", () -> new KurourushiBodyItem.Leggings());
/* 269 */   public static final RegistryObject<Item> FESTER_LIFE_BLADE = REGISTRY.register("fester_life_blade", () -> new FesterLifeBladeItem());
/* 270 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_23_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_23_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_23, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 272 */   public static final RegistryObject<Item> NAOYA_CURSED_SPIRIT_BODY_CHESTPLATE = REGISTRY.register("naoya_cursed_spirit_body_chestplate", () -> new NaoyaCursedSpiritBodyItem.Chestplate());
/* 273 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_13_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_13_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_13, -6710887, -6710887, new Item.Properties()));
/*     */   
/* 275 */   public static final RegistryObject<Item> SCHOOL_BELL = block(JujutsucraftModBlocks.SCHOOL_BELL);
/* 276 */   public static final RegistryObject<Item> MAHORAGA_BODY_HELMET = REGISTRY.register("mahoraga_body_helmet", () -> new MahoragaBodyItem.Helmet());
/* 277 */   public static final RegistryObject<Item> MAHORAGA_BODY_CHESTPLATE = REGISTRY.register("mahoraga_body_chestplate", () -> new MahoragaBodyItem.Chestplate());
/* 278 */   public static final RegistryObject<Item> MAHORAGA_BODY_LEGGINGS = REGISTRY.register("mahoraga_body_leggings", () -> new MahoragaBodyItem.Leggings());
/* 279 */   public static final RegistryObject<Item> DOMAIN_FLOWER = block(JujutsucraftModBlocks.DOMAIN_FLOWER);
/* 280 */   public static final RegistryObject<Item> GARUDA_SPAWN_EGG = REGISTRY.register("garuda_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.GARUDA, -10066330, -3355444, new Item.Properties()));
/* 281 */   public static final RegistryObject<Item> GARUDA_ITEM = REGISTRY.register("garuda_item", () -> new GarudaItemItem());
/* 282 */   public static final RegistryObject<Item> GARUDA_BALL_SPAWN_EGG = REGISTRY.register("garuda_ball_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.GARUDA_BALL, -10066330, -3355444, new Item.Properties()));
/* 283 */   public static final RegistryObject<Item> GARUDA_ITEM_BALL = REGISTRY.register("garuda_item_ball", () -> new GarudaItemBallItem());
/* 284 */   public static final RegistryObject<Item> RIKA_BODY_HELMET = REGISTRY.register("rika_body_helmet", () -> new RikaBodyItem.Helmet());
/* 285 */   public static final RegistryObject<Item> RIKA_BODY_CHESTPLATE = REGISTRY.register("rika_body_chestplate", () -> new RikaBodyItem.Chestplate());
/* 286 */   public static final RegistryObject<Item> CURSED_TECHNIQUE_STARTER = REGISTRY.register("cursed_technique_starter", () -> new CursedTechniqueStarterItem());
/* 287 */   public static final RegistryObject<Item> HUMAN_STOCK = REGISTRY.register("human_stock", () -> new HumanStockItem());
/* 288 */   public static final RegistryObject<Item> HUMAN_CAR_SPAWN_EGG = REGISTRY.register("human_car_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.HUMAN_CAR, -1, -1, new Item.Properties()));
/* 289 */   public static final RegistryObject<Item> HUMAN_STOCK_CAR = REGISTRY.register("human_stock_car", () -> new HumanStockCarItem());
/* 290 */   public static final RegistryObject<Item> SUKUNA_FINGER = REGISTRY.register("sukuna_finger", () -> new SukunaFingerItem());
/* 291 */   public static final RegistryObject<Item> ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_HELMET = REGISTRY.register("armor_instant_spirit_bodyof_distorted_killing_helmet", () -> new ArmorInstantSpiritBodyofDistortedKillingItem.Helmet());
/* 292 */   public static final RegistryObject<Item> ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_CHESTPLATE = REGISTRY.register("armor_instant_spirit_bodyof_distorted_killing_chestplate", () -> new ArmorInstantSpiritBodyofDistortedKillingItem.Chestplate());
/*     */   
/* 294 */   public static final RegistryObject<Item> ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_LEGGINGS = REGISTRY.register("armor_instant_spirit_bodyof_distorted_killing_leggings", () -> new ArmorInstantSpiritBodyofDistortedKillingItem.Leggings());
/* 295 */   public static final RegistryObject<Item> DOMAIN_BLUE_SKY = block(JujutsucraftModBlocks.DOMAIN_BLUE_SKY);
/* 296 */   public static final RegistryObject<Item> BULLET_FLAME = REGISTRY.register("bullet_flame", () -> new BulletFlameItem());
/* 297 */   public static final RegistryObject<Item> DOMAIN_CLOUD = block(JujutsucraftModBlocks.DOMAIN_CLOUD);
/* 298 */   public static final RegistryObject<Item> DOMAIN_STONE_BRICKS = block(JujutsucraftModBlocks.DOMAIN_STONE_BRICKS);
/* 299 */   public static final RegistryObject<Item> CURSED_BLOCK = block(JujutsucraftModBlocks.CURSED_BLOCK);
/* 300 */   public static final RegistryObject<Item> DRAGON_BONE = REGISTRY.register("dragon_bone", () -> new DragonBoneItem());
/* 301 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_24_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_24_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_24, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 303 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_14_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_14_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_14, -6710887, -6710887, new Item.Properties()));
/*     */   
/* 305 */   public static final RegistryObject<Item> COCKROACHES_SPAWN_EGG = REGISTRY.register("cockroaches_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.COCKROACHES, -16777216, -16777216, new Item.Properties()));
/* 306 */   public static final RegistryObject<Item> KILLER_1_SPAWN_EGG = REGISTRY.register("killer_1_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.KILLER_1, -3355444, -3355444, new Item.Properties()));
/* 307 */   public static final RegistryObject<Item> JOGO_SPAWN_EGG = REGISTRY.register("jogo_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.JOGO, -16724992, -10079488, new Item.Properties()));
/* 308 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_15_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_15_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_15, -6710887, -6710887, new Item.Properties()));
/*     */   
/* 310 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_22_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_22_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_22, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 312 */   public static final RegistryObject<Item> TAKADA_SPAWN_EGG = REGISTRY.register("takada_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.TAKADA, -14805760, -47509, new Item.Properties()));
/* 313 */   public static final RegistryObject<Item> CLOTHES_URAUME_HELMET = REGISTRY.register("clothes_uraume_helmet", () -> new ClothesUraumeItem.Helmet());
/* 314 */   public static final RegistryObject<Item> CLOTHES_URAUME_CHESTPLATE = REGISTRY.register("clothes_uraume_chestplate", () -> new ClothesUraumeItem.Chestplate());
/* 315 */   public static final RegistryObject<Item> CLOTHES_URAUME_LEGGINGS = REGISTRY.register("clothes_uraume_leggings", () -> new ClothesUraumeItem.Leggings());
/* 316 */   public static final RegistryObject<Item> CLOTHES_URAUME_BOOTS = REGISTRY.register("clothes_uraume_boots", () -> new ClothesUraumeItem.Boots());
/* 317 */   public static final RegistryObject<Item> GAVEL = REGISTRY.register("gavel", () -> new GavelItem());
/* 318 */   public static final RegistryObject<Item> DOMAIN_ICE = block(JujutsucraftModBlocks.DOMAIN_ICE);
/* 319 */   public static final RegistryObject<Item> UNIFORM_ITADORI_CHESTPLATE = REGISTRY.register("uniform_itadori_chestplate", () -> new UniformItadoriItem.Chestplate());
/* 320 */   public static final RegistryObject<Item> UNIFORM_ITADORI_LEGGINGS = REGISTRY.register("uniform_itadori_leggings", () -> new UniformItadoriItem.Leggings());
/* 321 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_25_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_25_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_25, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 323 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_02_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_02_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_02, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 325 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_03_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_03_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_03, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 327 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_05_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_05_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_05, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 329 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_16_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_16_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_16, -6710887, -6710887, new Item.Properties()));
/*     */   
/* 331 */   public static final RegistryObject<Item> BATHYNOMUS_GIGANTEUS_SPAWN_EGG = REGISTRY.register("bathynomus_giganteus_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.BATHYNOMUS_GIGANTEUS, -3355444, -3355444, new Item.Properties()));
/* 332 */   public static final RegistryObject<Item> ITEM_MASTER_FALLING_BLOSSOM_EMOTION = REGISTRY.register("item_master_falling_blossom_emotion", () -> new ItemMasterFallingBlossomEmotionItem());
/* 333 */   public static final RegistryObject<Item> MERGED_BEAST_AGITO_SPAWN_EGG = REGISTRY.register("merged_beast_agito_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.MERGED_BEAST_AGITO, -16777216, -16777216, new Item.Properties()));
/* 334 */   public static final RegistryObject<Item> SICKLE = REGISTRY.register("sickle", () -> new SickleItem());
/* 335 */   public static final RegistryObject<Item> DOMAIN_BLOOD = block(JujutsucraftModBlocks.DOMAIN_BLOOD);
/* 336 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_313_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_313_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_313, -1, -1, new Item.Properties()));
/* 337 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_314_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_314_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_314, -1, -1, new Item.Properties()));
/* 338 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_315_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_315_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_315, -1, -1, new Item.Properties()));
/* 339 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_316_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_316_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_316, -1, -1, new Item.Properties()));
/* 340 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_317_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_317_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_317, -1, -1, new Item.Properties()));
/* 341 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_318_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_318_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_318, -1, -1, new Item.Properties()));
/* 342 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_26_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_26_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_26, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 344 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_27_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_27_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_27, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 346 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_28_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_28_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_28, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 348 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_29_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_29_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_29, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 350 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_21_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_21_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_21, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 352 */   public static final RegistryObject<Item> CLOTHES_NANAMI_HELMET = REGISTRY.register("clothes_nanami_helmet", () -> new ClothesNanamiItem.Helmet());
/* 353 */   public static final RegistryObject<Item> CLOTHES_NANAMI_CHESTPLATE = REGISTRY.register("clothes_nanami_chestplate", () -> new ClothesNanamiItem.Chestplate());
/* 354 */   public static final RegistryObject<Item> CLOTHES_NANAMI_LEGGINGS = REGISTRY.register("clothes_nanami_leggings", () -> new ClothesNanamiItem.Leggings());
/* 355 */   public static final RegistryObject<Item> CLOTHES_SUKUNA_FUSHIGURO_CHESTPLATE = REGISTRY.register("clothes_sukuna_fushiguro_chestplate", () -> new ClothesSukunaFushiguroItem.Chestplate());
/* 356 */   public static final RegistryObject<Item> CLOTHES_ZENIN_NAOBITO_CHESTPLATE = REGISTRY.register("clothes_zenin_naobito_chestplate", () -> new ClothesZeninNaobitoItem.Chestplate());
/* 357 */   public static final RegistryObject<Item> CLOTHES_CHOSO_HELMET = REGISTRY.register("clothes_choso_helmet", () -> new ClothesChosoItem.Helmet());
/* 358 */   public static final RegistryObject<Item> CLOTHES_CHOSO_CHESTPLATE = REGISTRY.register("clothes_choso_chestplate", () -> new ClothesChosoItem.Chestplate());
/* 359 */   public static final RegistryObject<Item> CLOTHES_JOGO_HELMET = REGISTRY.register("clothes_jogo_helmet", () -> new ClothesJogoItem.Helmet());
/* 360 */   public static final RegistryObject<Item> CLOTHES_JOGO_CHESTPLATE = REGISTRY.register("clothes_jogo_chestplate", () -> new ClothesJogoItem.Chestplate());
/* 361 */   public static final RegistryObject<Item> CLAWS = REGISTRY.register("claws", () -> new ClawsItem());
/* 362 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_17_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_17_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_17, -6710887, -6710887, new Item.Properties()));
/*     */   
/* 364 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_18_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_18_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_18, -6710887, -6710887, new Item.Properties()));
/*     */   
/* 366 */   public static final RegistryObject<Item> SCISSORS = REGISTRY.register("scissors", () -> new ScissorsItem());
/* 367 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_06_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_06_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_06, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 369 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_07_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_07_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_07, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 371 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_08_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_08_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_08, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 373 */   public static final RegistryObject<Item> COPIED_CURSED_TECHNIQUE = REGISTRY.register("copied_cursed_technique", () -> new CopiedCursedTechniqueItem());
/* 374 */   public static final RegistryObject<Item> RIKA_2_SPAWN_EGG = REGISTRY.register("rika_2_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.RIKA_2, -10066330, -10066330, new Item.Properties()));
/* 375 */   public static final RegistryObject<Item> RIKA_SPAWN_EGG = REGISTRY.register("rika_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.RIKA, -10066330, -10066330, new Item.Properties()));
/* 376 */   public static final RegistryObject<Item> ITEM_MASTER_DOMAIN_AMPLIFICATION = REGISTRY.register("item_master_domain_amplification", () -> new ItemMasterDomainAmplificationItem());
/* 377 */   public static final RegistryObject<Item> DOMAIN_PLANKS = block(JujutsucraftModBlocks.DOMAIN_PLANKS);
/* 378 */   public static final RegistryObject<Item> EXECUTIONERS_SWORD = REGISTRY.register("executioners_sword", () -> new ExecutionersSwordItem());
/* 379 */   public static final RegistryObject<Item> UNIFORM_HIGURUMA_CHESTPLATE = REGISTRY.register("uniform_higuruma_chestplate", () -> new UniformHigurumaItem.Chestplate());
/* 380 */   public static final RegistryObject<Item> UNIFORM_HIGURUMA_LEGGINGS = REGISTRY.register("uniform_higuruma_leggings", () -> new UniformHigurumaItem.Leggings());
/* 381 */   public static final RegistryObject<Item> TOAD_SPAWN_EGG = REGISTRY.register("toad_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.TOAD, -16777216, -16777216, new Item.Properties()));
/* 382 */   public static final RegistryObject<Item> TODO_AOI_SPAWN_EGG = REGISTRY.register("todo_aoi_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.TODO_AOI, -26317, -16777216, new Item.Properties()));
/* 383 */   public static final RegistryObject<Item> TRUCK_SPAWN_EGG = REGISTRY.register("truck_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.TRUCK, -1, -1, new Item.Properties()));
/* 384 */   public static final RegistryObject<ClothesAngelItem> CLOTHES_ANGEL_HELMET = REGISTRY.register("clothes_angel_helmet", () -> new ClothesAngelItem(ArmorItem.Type.HELMET, new Item.Properties()));
/* 385 */   public static final RegistryObject<ClothesAngelItem> CLOTHES_ANGEL_CHESTPLATE = REGISTRY.register("clothes_angel_chestplate", () -> new ClothesAngelItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
/* 386 */   public static final RegistryObject<ClothesDagonItem> CLOTHES_DAGON_HELMET = REGISTRY.register("clothes_dagon_helmet", () -> new ClothesDagonItem(ArmorItem.Type.HELMET, new Item.Properties()));
/* 387 */   public static final RegistryObject<ClothesDagonItem> CLOTHES_DAGON_CHESTPLATE = REGISTRY.register("clothes_dagon_chestplate", () -> new ClothesDagonItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
/* 388 */   public static final RegistryObject<Item> KNIFE = REGISTRY.register("knife", () -> new KnifeItem());
/* 389 */   public static final RegistryObject<Item> SWORD_SHIGEMO = REGISTRY.register("sword_shigemo", () -> new SwordShigemoItem());
/* 390 */   public static final RegistryObject<Item> HAMMER = REGISTRY.register("hammer", () -> new HammerItem());
/* 391 */   public static final RegistryObject<Item> DOMAIN_PODZOL = block(JujutsucraftModBlocks.DOMAIN_PODZOL);
/* 392 */   public static final RegistryObject<Item> COCKROACH_LARVA_SPAWN_EGG = REGISTRY.register("cockroach_larva_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.COCKROACH_LARVA, -3355444, -3355444, new Item.Properties()));
/* 393 */   public static final RegistryObject<ClothesKusakabeItem> CLOTHES_KUSAKABE_CHESTPLATE = REGISTRY.register("clothes_kusakabe_chestplate", () -> new ClothesKusakabeItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
/* 394 */   public static final RegistryObject<ClothesKusakabeItem> CLOTHES_KUSAKABE_LEGGINGS = REGISTRY.register("clothes_kusakabe_leggings", () -> new ClothesKusakabeItem(ArmorItem.Type.LEGGINGS, new Item.Properties()));
/* 395 */   public static final RegistryObject<Item> URO_TAKAKO_SPAWN_EGG = REGISTRY.register("uro_takako_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.URO_TAKAKO, -65281, -26113, new Item.Properties()));
/* 396 */   public static final RegistryObject<ClothesUroItem> CLOTHES_URO_HELMET = REGISTRY.register("clothes_uro_helmet", () -> new ClothesUroItem(ArmorItem.Type.HELMET, new Item.Properties()));
/* 397 */   public static final RegistryObject<ClothesUroItem> CLOTHES_URO_CHESTPLATE = REGISTRY.register("clothes_uro_chestplate", () -> new ClothesUroItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
/* 398 */   public static final RegistryObject<Item> CLOTHES_KIRARA_HELMET = REGISTRY.register("clothes_kirara_helmet", () -> new ClothesKiraraItem.Helmet());
/* 399 */   public static final RegistryObject<Item> CLOTHES_KIRARA_CHESTPLATE = REGISTRY.register("clothes_kirara_chestplate", () -> new ClothesKiraraItem.Chestplate());
/* 400 */   public static final RegistryObject<Item> CLOTHES_KIRARA_LEGGINGS = REGISTRY.register("clothes_kirara_leggings", () -> new ClothesKiraraItem.Leggings());
/* 401 */   public static final RegistryObject<Item> CLOTHES_HAKARI_KINJI_HELMET = REGISTRY.register("clothes_hakari_kinji_helmet", () -> new ClothesHakariKinjiItem.Helmet());
/* 402 */   public static final RegistryObject<Item> CLOTHES_HAKARI_KINJI_CHESTPLATE = REGISTRY.register("clothes_hakari_kinji_chestplate", () -> new ClothesHakariKinjiItem.Chestplate());
/* 403 */   public static final RegistryObject<Item> CLOTHES_HAKARI_KINJI_LEGGINGS = REGISTRY.register("clothes_hakari_kinji_leggings", () -> new ClothesHakariKinjiItem.Leggings());
/* 404 */   public static final RegistryObject<Item> CLOTHES_HAKARI_KINJI_BOOTS = REGISTRY.register("clothes_hakari_kinji_boots", () -> new ClothesHakariKinjiItem.Boots());
/* 405 */   public static final RegistryObject<Item> OGAMI_SPAWN_EGG = REGISTRY.register("ogami_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.OGAMI, -3355444, -6710887, new Item.Properties()));
/* 406 */   public static final RegistryObject<Item> DOMAIN_WHITE = block(JujutsucraftModBlocks.DOMAIN_WHITE);
/* 407 */   public static final RegistryObject<Item> BULLET_BALL = REGISTRY.register("bullet_ball", () -> new BulletBallItem());
/* 408 */   public static final RegistryObject<Item> CLOTHES_NISHIMIYA_HELMET = REGISTRY.register("clothes_nishimiya_helmet", () -> new ClothesNishimiyaItem.Helmet());
/* 409 */   public static final RegistryObject<Item> CLOTHES_MIGUEL_HELMET = REGISTRY.register("clothes_miguel_helmet", () -> new ClothesMiguelItem.Helmet());
/* 410 */   public static final RegistryObject<Item> CLOTHES_MIGUEL_CHESTPLATE = REGISTRY.register("clothes_miguel_chestplate", () -> new ClothesMiguelItem.Chestplate());
/* 411 */   public static final RegistryObject<Item> CLOTHES_MIGUEL_LEGGINGS = REGISTRY.register("clothes_miguel_leggings", () -> new ClothesMiguelItem.Leggings());
/* 412 */   public static final RegistryObject<Item> CLOTHES_MIGUEL_BOOTS = REGISTRY.register("clothes_miguel_boots", () -> new ClothesMiguelItem.Boots());
/* 413 */   public static final RegistryObject<Item> UNIFORM_Q_HELMET = REGISTRY.register("uniform_q_helmet", () -> new UniformQItem.Helmet());
/* 414 */   public static final RegistryObject<Item> UNIFORM_Q_CHESTPLATE = REGISTRY.register("uniform_q_chestplate", () -> new UniformQItem.Chestplate());
/* 415 */   public static final RegistryObject<Item> UNIFORM_Q_LEGGINGS = REGISTRY.register("uniform_q_leggings", () -> new UniformQItem.Leggings());
/* 416 */   public static final RegistryObject<Item> SWORD_KUSAKABE = REGISTRY.register("sword_kusakabe", () -> new SwordKusakabeItem());
/* 417 */   public static final RegistryObject<Item> MIGUEL_DANCER_SPAWN_EGG = REGISTRY.register("miguel_dancer_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.MIGUEL_DANCER, -1, -10092442, new Item.Properties()));
/* 418 */   public static final RegistryObject<Item> CLOTHES_YOROZU_CHESTPLATE = REGISTRY.register("clothes_yorozu_chestplate", () -> new ClothesYorozuItem.Chestplate());
/* 419 */   public static final RegistryObject<Item> ROZETSU_SPAWN_EGG = REGISTRY.register("rozetsu_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ROZETSU, -16751104, -10066330, new Item.Properties()));
/* 420 */   public static final RegistryObject<Item> ZENIN_CHOJURO_SPAWN_EGG = REGISTRY.register("zenin_chojuro_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ZENIN_CHOJURO, -16777216, -13210, new Item.Properties()));
/* 421 */   public static final RegistryObject<Item> G_STAFF = REGISTRY.register("g_staff", () -> new GStaffItem());
/* 422 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_319_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_319_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_319, -1, -1, new Item.Properties()));
/* 423 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_210_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_210_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_210, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 425 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_211_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_211_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_211, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 427 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_212_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_212_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_212, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 429 */   public static final RegistryObject<Item> MOON_DREGS_SPAWN_EGG = REGISTRY.register("moon_dregs_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.MOON_DREGS, -3342337, -52, new Item.Properties()));
/* 430 */   public static final RegistryObject<Item> SWORD_OPTION = REGISTRY.register("sword_option", () -> new SwordOptionItem());
/* 431 */   public static final RegistryObject<Item> PANDA_NORMAL_SPAWN_EGG = REGISTRY.register("panda_normal_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.PANDA_NORMAL, -1, -16777216, new Item.Properties()));
/* 432 */   public static final RegistryObject<Item> DOLL_1_SPAWN_EGG = REGISTRY.register("doll_1_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.DOLL_1, -6711040, -6711040, new Item.Properties()));
/* 433 */   public static final RegistryObject<Item> ITEM_DOLL = REGISTRY.register("item_doll", () -> new ItemDollItem());
/* 434 */   public static final RegistryObject<Item> ITADORI_ARM = REGISTRY.register("itadori_arm", () -> new ItadoriArmItem());
/* 435 */   public static final RegistryObject<Item> BROOM = REGISTRY.register("broom", () -> new BroomItem());
/* 436 */   public static final RegistryObject<Item> ENTITY_BROOM_SPAWN_EGG = REGISTRY.register("entity_broom_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ENTITY_BROOM, -13210, -13210, new Item.Properties()));
/* 437 */   public static final RegistryObject<Item> NAIL = REGISTRY.register("nail", () -> new NailItem());
/* 438 */   public static final RegistryObject<Item> SHIKIGAMI_HETEROCEPHALUS_GLABER_SPAWN_EGG = REGISTRY.register("shikigami_heterocephalus_glaber_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.SHIKIGAMI_HETEROCEPHALUS_GLABER, -13108, -52429, new Item.Properties()));
/*     */   
/* 440 */   public static final RegistryObject<Item> SHIKIGAMI_PTEROSAUR_SPAWN_EGG = REGISTRY.register("shikigami_pterosaur_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.SHIKIGAMI_PTEROSAUR, -10066330, -6710887, new Item.Properties()));
/* 441 */   public static final RegistryObject<Item> DHRUV_LAKDAWALLA_SPAWN_EGG = REGISTRY.register("dhruv_lakdawalla_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.DHRUV_LAKDAWALLA, -52, -39322, new Item.Properties()));
/* 442 */   public static final RegistryObject<Item> DOMAIN = block(JujutsucraftModBlocks.DOMAIN);
/* 443 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_110_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_110_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_110, -6710887, -6710887, new Item.Properties()));
/*     */   
/* 445 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_09_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_09_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_09, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 447 */   public static final RegistryObject<Item> CLOTHES_REGGIE_STAR_CHESTPLATE = REGISTRY.register("clothes_reggie_star_chestplate", () -> new ClothesReggieStarItem.Chestplate());
/* 448 */   public static final RegistryObject<InsectArmorItem> INSECT_ARMOR_HELMET = REGISTRY.register("insect_armor_helmet", () -> new InsectArmorItem(ArmorItem.Type.HELMET, new Item.Properties()));
/* 449 */   public static final RegistryObject<InsectArmorItem> INSECT_ARMOR_CHESTPLATE = REGISTRY.register("insect_armor_chestplate", () -> new InsectArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()));
/* 450 */   public static final RegistryObject<InsectArmorItem> INSECT_ARMOR_LEGGINGS = REGISTRY.register("insect_armor_leggings", () -> new InsectArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()));
/* 451 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_213_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_213_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_213, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 453 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_214_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_214_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_214, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 455 */   public static final RegistryObject<Item> CLOTHES_INO_TAKUMA_1_HELMET = REGISTRY.register("clothes_ino_takuma_1_helmet", () -> new ClothesInoTakuma1Item.Helmet());
/* 456 */   public static final RegistryObject<Item> CLOTHES_INO_TAKUMA_1_CHESTPLATE = REGISTRY.register("clothes_ino_takuma_1_chestplate", () -> new ClothesInoTakuma1Item.Chestplate());
/* 457 */   public static final RegistryObject<Item> CLOTHES_INO_TAKUMA_1_LEGGINGS = REGISTRY.register("clothes_ino_takuma_1_leggings", () -> new ClothesInoTakuma1Item.Leggings());
/* 458 */   public static final RegistryObject<Item> CLOTHES_INO_TAKUMA_1_BOOTS = REGISTRY.register("clothes_ino_takuma_1_boots", () -> new ClothesInoTakuma1Item.Boots());
/* 459 */   public static final RegistryObject<Item> CLOTHES_INO_TAKUMA_2_HELMET = REGISTRY.register("clothes_ino_takuma_2_helmet", () -> new ClothesInoTakuma2Item.Helmet());
/* 460 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_321_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_321_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_321, -1, -1, new Item.Properties()));
/* 461 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_322_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_322_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_322, -1, -1, new Item.Properties()));
/* 462 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_215_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_215_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_215, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 464 */   public static final RegistryObject<Item> PISTOL = REGISTRY.register("pistol", () -> new PistolItem());
/* 465 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_111_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_111_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_111, -6710887, -6710887, new Item.Properties()));
/*     */   
/* 467 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_216_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_216_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_216, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 469 */   public static final RegistryObject<Item> ROZETSU_SHIKIGAMI_VESSEL_SPAWN_EGG = REGISTRY.register("rozetsu_shikigami_vessel_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ROZETSU_SHIKIGAMI_VESSEL, -13108, -13108, new Item.Properties()));
/*     */   
/* 471 */   public static final RegistryObject<Item> ROZETSU_SHIKIGAMI_VESSEL_2_SPAWN_EGG = REGISTRY.register("rozetsu_shikigami_vessel_2_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ROZETSU_SHIKIGAMI_VESSEL_2, -13108, -13108, new Item.Properties()));
/*     */   
/* 473 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_04_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_04_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_04, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 475 */   public static final RegistryObject<HeadJetItem> HEAD_JET_HELMET = REGISTRY.register("head_jet_helmet", () -> new HeadJetItem(ArmorItem.Type.HELMET, new Item.Properties()));
/* 476 */   public static final RegistryObject<HeadPropellerItem> HEAD_PROPELLER_HELMET = REGISTRY.register("head_propeller_helmet", () -> new HeadPropellerItem(ArmorItem.Type.HELMET, new Item.Properties()));
/* 477 */   public static final RegistryObject<Item> ITADORI_YUJI_SPAWN_EGG = REGISTRY.register("itadori_yuji_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ITADORI_YUJI, -13159, -26266, new Item.Properties()));
/* 478 */   public static final RegistryObject<Item> ITADORI_YUJI_SHIBUYA_SPAWN_EGG = REGISTRY.register("itadori_yuji_shibuya_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ITADORI_YUJI_SHIBUYA, -13159, -26266, new Item.Properties()));
/* 479 */   public static final RegistryObject<Item> ITADORI_YUJI_SHINJUKU_SPAWN_EGG = REGISTRY.register("itadori_yuji_shinjuku_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ITADORI_YUJI_SHINJUKU, -13159, -26266, new Item.Properties()));
/* 480 */   public static final RegistryObject<Item> FUSHIGURO_MEGUMI_SPAWN_EGG = REGISTRY.register("fushiguro_megumi_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.FUSHIGURO_MEGUMI, -16777216, -13421773, new Item.Properties()));
/* 481 */   public static final RegistryObject<Item> FUSHIGURO_MEGUMI_SHIBUYA_SPAWN_EGG = REGISTRY.register("fushiguro_megumi_shibuya_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.FUSHIGURO_MEGUMI_SHIBUYA, -16777216, -13421773, new Item.Properties()));
/*     */   
/* 483 */   public static final RegistryObject<Item> NOBARA_KUGISAKI_SPAWN_EGG = REGISTRY.register("nobara_kugisaki_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.NOBARA_KUGISAKI, -16777063, -39373, new Item.Properties()));
/* 484 */   public static final RegistryObject<Item> INUMAKI_TOGE_SPAWN_EGG = REGISTRY.register("inumaki_toge_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.INUMAKI_TOGE, -1, -52, new Item.Properties()));
/* 485 */   public static final RegistryObject<Item> ZENIN_MAKI_SPAWN_EGG = REGISTRY.register("zenin_maki_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ZENIN_MAKI, -16751053, -16764160, new Item.Properties()));
/* 486 */   public static final RegistryObject<Item> ZENIN_MAKI_CULLING_GAME_SPAWN_EGG = REGISTRY.register("zenin_maki_culling_game_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ZENIN_MAKI_CULLING_GAME, -16751053, -16764160, new Item.Properties()));
/*     */   
/* 488 */   public static final RegistryObject<Item> OKKOTSU_YUTA_SPAWN_EGG = REGISTRY.register("okkotsu_yuta_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.OKKOTSU_YUTA, -1, -3342388, new Item.Properties()));
/* 489 */   public static final RegistryObject<Item> OKKOTSU_YUTA_CULLING_GAME_SPAWN_EGG = REGISTRY.register("okkotsu_yuta_culling_game_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.OKKOTSU_YUTA_CULLING_GAME, -1, -3342388, new Item.Properties()));
/*     */   
/* 491 */   public static final RegistryObject<Item> HOSHI_KIRARA_SPAWN_EGG = REGISTRY.register("hoshi_kirara_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.HOSHI_KIRARA, -16777216, -52225, new Item.Properties()));
/* 492 */   public static final RegistryObject<Item> HAKARI_KINJI_SPAWN_EGG = REGISTRY.register("hakari_kinji_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.HAKARI_KINJI, -3394561, -10092442, new Item.Properties()));
/* 493 */   public static final RegistryObject<Item> YAGA_MASAMICHI_SPAWN_EGG = REGISTRY.register("yaga_masamichi_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.YAGA_MASAMICHI, -6724096, -10092544, new Item.Properties()));
/* 494 */   public static final RegistryObject<Item> KUSAKABE_ATSUYA_SPAWN_EGG = REGISTRY.register("kusakabe_atsuya_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.KUSAKABE_ATSUYA, -26368, -26113, new Item.Properties()));
/* 495 */   public static final RegistryObject<Item> MIWA_KASUMI_SPAWN_EGG = REGISTRY.register("miwa_kasumi_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.MIWA_KASUMI, -6697729, -6697729, new Item.Properties()));
/* 496 */   public static final RegistryObject<Item> NISHIMIYA_MOMO_SPAWN_EGG = REGISTRY.register("nishimiya_momo_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.NISHIMIYA_MOMO, -103, -10066177, new Item.Properties()));
/* 497 */   public static final RegistryObject<Item> KAMO_NORITOSHI_SPAWN_EGG = REGISTRY.register("kamo_noritoshi_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.KAMO_NORITOSHI, -16777216, -3407872, new Item.Properties()));
/* 498 */   public static final RegistryObject<Item> MECHAMARU_SPAWN_EGG = REGISTRY.register("mechamaru_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.MECHAMARU, -6750208, -6750208, new Item.Properties()));
/* 499 */   public static final RegistryObject<Item> GETO_SUGURU_SPAWN_EGG = REGISTRY.register("geto_suguru_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.GETO_SUGURU, -16777216, -10066330, new Item.Properties()));
/* 500 */   public static final RegistryObject<Item> GETO_SUGURU_CURSE_USER_SPAWN_EGG = REGISTRY.register("geto_suguru_curse_user_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.GETO_SUGURU_CURSE_USER, -10027162, -154, new Item.Properties()));
/*     */   
/* 502 */   public static final RegistryObject<Item> KENJAKU_SPAWN_EGG = REGISTRY.register("kenjaku_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.KENJAKU, -10027162, -154, new Item.Properties()));
/* 503 */   public static final RegistryObject<Item> GOJO_SATORU_SCHOOL_DAYS_SPAWN_EGG = REGISTRY.register("gojo_satoru_school_days_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.GOJO_SATORU_SCHOOL_DAYS, -1, -6684673, new Item.Properties()));
/*     */   
/* 505 */   public static final RegistryObject<Item> GOJO_SATORU_SPAWN_EGG = REGISTRY.register("gojo_satoru_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.GOJO_SATORU, -1, -6684673, new Item.Properties()));
/* 506 */   public static final RegistryObject<Item> JUJUTSU_SORCERER_SPAWN_EGG = REGISTRY.register("jujutsu_sorcerer_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.JUJUTSU_SORCERER, -10079488, -10079488, new Item.Properties()));
/* 507 */   public static final RegistryObject<Item> MEI_MEI_SPAWN_EGG = REGISTRY.register("mei_mei_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.MEI_MEI, -3355393, -3355393, new Item.Properties()));
/* 508 */   public static final RegistryObject<Item> NANAMI_KENTO_SPAWN_EGG = REGISTRY.register("nanami_kento_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.NANAMI_KENTO, -1, -256, new Item.Properties()));
/* 509 */   public static final RegistryObject<Item> TSUKUMO_YUKI_SPAWN_EGG = REGISTRY.register("tsukumo_yuki_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.TSUKUMO_YUKI, -256, -65536, new Item.Properties()));
/* 510 */   public static final RegistryObject<Item> INO_TAKUMA_SPAWN_EGG = REGISTRY.register("ino_takuma_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.INO_TAKUMA, -16777216, -3394816, new Item.Properties()));
/* 511 */   public static final RegistryObject<Item> ZENIN_NAOBITO_SPAWN_EGG = REGISTRY.register("zenin_naobito_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ZENIN_NAOBITO, -16777216, -6710887, new Item.Properties()));
/* 512 */   public static final RegistryObject<Item> ZENIN_NAOYA_SPAWN_EGG = REGISTRY.register("zenin_naoya_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ZENIN_NAOYA, -16777216, -6711040, new Item.Properties()));
/* 513 */   public static final RegistryObject<Item> ZENIN_JINICHI_SPAWN_EGG = REGISTRY.register("zenin_jinichi_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ZENIN_JINICHI, -16777216, -10079488, new Item.Properties()));
/* 514 */   public static final RegistryObject<Item> ZENIN_OGI_SPAWN_EGG = REGISTRY.register("zenin_ogi_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ZENIN_OGI, -16777216, -65536, new Item.Properties()));
/* 515 */   public static final RegistryObject<Item> YOSHINO_JUNPEI_SPAWN_EGG = REGISTRY.register("yoshino_junpei_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.YOSHINO_JUNPEI, -6750055, -6684673, new Item.Properties()));
/* 516 */   public static final RegistryObject<Item> ZENIN_RANTA_SPAWN_EGG = REGISTRY.register("zenin_ranta_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ZENIN_RANTA, -16777216, -3355444, new Item.Properties()));
/* 517 */   public static final RegistryObject<Item> KUKURU_SPAWN_EGG = REGISTRY.register("kukuru_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.KUKURU, -10066330, -3355444, new Item.Properties()));
/* 518 */   public static final RegistryObject<Item> FUSHIGURO_TOJI_SPAWN_EGG = REGISTRY.register("fushiguro_toji_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.FUSHIGURO_TOJI, -16777216, -16777114, new Item.Properties()));
/* 519 */   public static final RegistryObject<Item> FUSHIGURO_TOJI_BUG_SPAWN_EGG = REGISTRY.register("fushiguro_toji_bug_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.FUSHIGURO_TOJI_BUG, -16777216, -65536, new Item.Properties()));
/* 520 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_01_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_01_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_01, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 522 */   public static final RegistryObject<Item> CURSE_USER_SPAWN_EGG = REGISTRY.register("curse_user_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSE_USER, -10053121, -10053121, new Item.Properties()));
/* 523 */   public static final RegistryObject<Item> CURSE_USER_1_SPAWN_EGG = REGISTRY.register("curse_user_1_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSE_USER_1, -3355444, -26317, new Item.Properties()));
/* 524 */   public static final RegistryObject<Item> Q_SPAWN_EGG = REGISTRY.register("q_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.Q, -3355444, -10066330, new Item.Properties()));
/* 525 */   public static final RegistryObject<Item> MIMIKO_SPAWN_EGG = REGISTRY.register("mimiko_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.MIMIKO, -16777114, -52429, new Item.Properties()));
/* 526 */   public static final RegistryObject<Item> NANAKO_SPAWN_EGG = REGISTRY.register("nanako_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.NANAKO, -16777114, -52429, new Item.Properties()));
/* 527 */   public static final RegistryObject<Item> NEGI_TOSHIHISA_SPAWN_EGG = REGISTRY.register("negi_toshihisa_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.NEGI_TOSHIHISA, -10066330, -3355444, new Item.Properties()));
/* 528 */   public static final RegistryObject<Item> LARUE_SPAWN_EGG = REGISTRY.register("larue_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.LARUE, -1, -52, new Item.Properties()));
/* 529 */   public static final RegistryObject<Item> MIGUEL_SPAWN_EGG = REGISTRY.register("miguel_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.MIGUEL, -1, -10092442, new Item.Properties()));
/* 530 */   public static final RegistryObject<Item> KUMIYA_JUZO_SPAWN_EGG = REGISTRY.register("kumiya_juzo_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.KUMIYA_JUZO, -6737152, -16777216, new Item.Properties()));
/* 531 */   public static final RegistryObject<Item> AWASAKA_JIRO_SPAWN_EGG = REGISTRY.register("awasaka_jiro_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.AWASAKA_JIRO, -1, -13159, new Item.Properties()));
/* 532 */   public static final RegistryObject<Item> HANAMI_SPAWN_EGG = REGISTRY.register("hanami_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.HANAMI, -1, -3381760, new Item.Properties()));
/* 533 */   public static final RegistryObject<Item> MAHITO_SPAWN_EGG = REGISTRY.register("mahito_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.MAHITO, -3355393, -16777114, new Item.Properties()));
/* 534 */   public static final RegistryObject<Item> URAUME_SPAWN_EGG = REGISTRY.register("uraume_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.URAUME, -6684673, -52480, new Item.Properties()));
/* 535 */   public static final RegistryObject<Item> SUKUNA_SPAWN_EGG = REGISTRY.register("sukuna_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.SUKUNA, -39373, -13434829, new Item.Properties()));
/* 536 */   public static final RegistryObject<Item> SUKUNA_FUSHIGURO_SPAWN_EGG = REGISTRY.register("sukuna_fushiguro_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.SUKUNA_FUSHIGURO, -39373, -13434829, new Item.Properties()));
/* 537 */   public static final RegistryObject<Item> SUKUNA_PERFECT_SPAWN_EGG = REGISTRY.register("sukuna_perfect_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.SUKUNA_PERFECT, -39373, -13434829, new Item.Properties()));
/* 538 */   public static final RegistryObject<Item> ESO_SPAWN_EGG = REGISTRY.register("eso_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ESO, -10092544, -16777114, new Item.Properties()));
/* 539 */   public static final RegistryObject<Item> CHOSO_SPAWN_EGG = REGISTRY.register("choso_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CHOSO, -10092544, -16777114, new Item.Properties()));
/* 540 */   public static final RegistryObject<Item> HABA_SPAWN_EGG = REGISTRY.register("haba_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.HABA, -3355444, -26113, new Item.Properties()));
/* 541 */   public static final RegistryObject<Item> HANYU_SPAWN_EGG = REGISTRY.register("hanyu_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.HANYU, -3355444, -26113, new Item.Properties()));
/* 542 */   public static final RegistryObject<Item> TAKABA_FUMIHIKO_SPAWN_EGG = REGISTRY.register("takaba_fumihiko_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.TAKABA_FUMIHIKO, -6710785, -103, new Item.Properties()));
/* 543 */   public static final RegistryObject<Item> HIGURUMA_HIROMI_SPAWN_EGG = REGISTRY.register("higuruma_hiromi_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.HIGURUMA_HIROMI, -16777216, -16777216, new Item.Properties()));
/* 544 */   public static final RegistryObject<Item> CHARLES_BERNARD_SPAWN_EGG = REGISTRY.register("charles_bernard_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CHARLES_BERNARD, -10040065, -6710785, new Item.Properties()));
/* 545 */   public static final RegistryObject<Item> ISHIGORI_RYU_SPAWN_EGG = REGISTRY.register("ishigori_ryu_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ISHIGORI_RYU, -16777216, -3355444, new Item.Properties()));
/* 546 */   public static final RegistryObject<Item> KASHIMO_HAJIME_SPAWN_EGG = REGISTRY.register("kashimo_hajime_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.KASHIMO_HAJIME, -10027009, -52225, new Item.Properties()));
/* 547 */   public static final RegistryObject<Item> KURUSU_HANA_SPAWN_EGG = REGISTRY.register("kurusu_hana_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.KURUSU_HANA, -52, -154, new Item.Properties()));
/* 548 */   public static final RegistryObject<Item> HAZENOKI_SPAWN_EGG = REGISTRY.register("hazenoki_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.HAZENOKI, -103, -13421824, new Item.Properties()));
/* 549 */   public static final RegistryObject<Item> REGGIE_STAR_SPAWN_EGG = REGISTRY.register("reggie_star_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.REGGIE_STAR, -103, -1, new Item.Properties()));
/* 550 */   public static final RegistryObject<Item> DAIDO_HAGANE_SPAWN_EGG = REGISTRY.register("daido_hagane_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.DAIDO_HAGANE, -10079488, -3355444, new Item.Properties()));
/* 551 */   public static final RegistryObject<Item> MIYO_ROKUJUSHI_SPAWN_EGG = REGISTRY.register("miyo_rokujushi_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.MIYO_ROKUJUSHI, -13108, -205, new Item.Properties()));
/* 552 */   public static final RegistryObject<Item> YOROZU_SPAWN_EGG = REGISTRY.register("yorozu_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.YOROZU, -3355444, -26113, new Item.Properties()));
/* 553 */   public static final RegistryObject<Item> ROZETSU_SHIKIGAMI_SPAWN_EGG = REGISTRY.register("rozetsu_shikigami_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ROZETSU_SHIKIGAMI, -26266, -26266, new Item.Properties()));
/* 554 */   public static final RegistryObject<Item> TRANSFIGURED_HUMAN_SPAWN_EGG = REGISTRY.register("transfigured_human_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.TRANSFIGURED_HUMAN, -6710887, -6710887, new Item.Properties()));
/* 555 */   public static final RegistryObject<Item> POLYMORPHIC_SOUL_ISOMER_SPAWN_EGG = REGISTRY.register("polymorphic_soul_isomer_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.POLYMORPHIC_SOUL_ISOMER, -6710887, -6710887, new Item.Properties()));
/*     */   
/* 557 */   public static final RegistryObject<HanamiEyeItem> HANAMI_EYE_HELMET = REGISTRY.register("hanami_eye_helmet", () -> new HanamiEyeItem(ArmorItem.Type.HELMET, new Item.Properties()));
/* 558 */   public static final RegistryObject<MythicalBeastAmberItem> MYTHICAL_BEAST_AMBER_HELMET = REGISTRY.register("mythical_beast_amber_helmet", () -> new MythicalBeastAmberItem(ArmorItem.Type.HELMET, (new Item.Properties()).m_41486_()));
/* 559 */   public static final RegistryObject<ItadoriYujiPaperItem> ITADORI_YUJI_PAPER_HELMET = REGISTRY.register("itadori_yuji_paper_helmet", () -> new ItadoriYujiPaperItem(ArmorItem.Type.HELMET, new Item.Properties()));
/* 560 */   public static final RegistryObject<Item> ZENIN_NAOYA_CURSED_SPIRIT_SPAWN_EGG = REGISTRY.register("zenin_naoya_cursed_spirit_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ZENIN_NAOYA_CURSED_SPIRIT, -10092442, -154, new Item.Properties()));
/*     */   
/* 562 */   public static final RegistryObject<Item> DAGON_SPAWN_EGG = REGISTRY.register("dagon_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.DAGON, -65536, -16777216, new Item.Properties()));
/* 563 */   public static final RegistryObject<Item> SHIGEMO_HARUTA_SPAWN_EGG = REGISTRY.register("shigemo_haruta_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.SHIGEMO_HARUTA, -16777216, -205, new Item.Properties()));
/* 564 */   public static final RegistryObject<Item> ORCASAN_SPAWN_EGG = REGISTRY.register("orcasan_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ORCASAN, -16777216, -3355444, new Item.Properties()));
/* 565 */   public static final RegistryObject<Item> PLAYFUL_CLOUD = REGISTRY.register("playful_cloud", () -> new PlayfulCloudItem());
/* 566 */   public static final RegistryObject<Item> BLACK_ROPE = REGISTRY.register("black_rope", () -> new BlackRopeItem());
/* 567 */   public static final RegistryObject<Item> MAHITO_HAND_1 = REGISTRY.register("mahito_hand_1", () -> new MahitoHand1Item());
/* 568 */   public static final RegistryObject<Item> DEATH_PAINTING = REGISTRY.register("death_painting", () -> new DeathPaintingItem());
/* 569 */   public static final RegistryObject<Item> DOMAIN_DARK_STONE = block(JujutsucraftModBlocks.DOMAIN_DARK_STONE);
/* 570 */   public static final RegistryObject<Item> DIVINE_DOG_TOTALITY_SPAWN_EGG = REGISTRY.register("divine_dog_totality_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.DIVINE_DOG_TOTALITY, -16777216, -16777216, new Item.Properties()));
/* 571 */   public static final RegistryObject<Item> NUE_SPAWN_EGG = REGISTRY.register("nue_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.NUE, -16777216, -16777216, new Item.Properties()));
/* 572 */   public static final RegistryObject<Item> TIGER_FUNERAL_SPAWN_EGG = REGISTRY.register("tiger_funeral_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.TIGER_FUNERAL, -16777216, -16777216, new Item.Properties()));
/* 573 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_010_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_010_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_010, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 575 */   public static final RegistryObject<Item> CAR_SPAWN_EGG = REGISTRY.register("car_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CAR, -1, -1, new Item.Properties()));
/* 576 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_323_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_323_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_323, -1, -1, new Item.Properties()));
/* 577 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_19_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_19_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_19, -6710887, -6710887, new Item.Properties()));
/*     */   
/* 579 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_12_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_12_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_12, -6710887, -6710887, new Item.Properties()));
/*     */   
/* 581 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_011_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_011_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_011, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 583 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_012_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_012_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_012, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 585 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_11_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_11_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_11, -6710887, -6710887, new Item.Properties()));
/*     */   
/* 587 */   public static final RegistryObject<Item> DOMAIN_FENCE = block(JujutsucraftModBlocks.DOMAIN_FENCE);
/* 588 */   public static final RegistryObject<Item> KITCHEN_KNIFE = REGISTRY.register("kitchen_knife", () -> new KitchenKnifeItem());
/* 589 */   public static final RegistryObject<Item> TOOTH = REGISTRY.register("tooth", () -> new ToothItem());
/* 590 */   public static final RegistryObject<Item> EYE = REGISTRY.register("eye", () -> new EyeItem());
/* 591 */   public static final RegistryObject<Item> SUDA_MANAMI_SPAWN_EGG = REGISTRY.register("suda_manami_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.SUDA_MANAMI, -10092493, -26215, new Item.Properties()));
/* 592 */   public static final RegistryObject<Item> BAYER_SPAWN_EGG = REGISTRY.register("bayer_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.BAYER, -3355444, -10066330, new Item.Properties()));
/* 593 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_320_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_320_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_320, -1, -1, new Item.Properties()));
/* 594 */   public static final RegistryObject<Item> ZENIN_NOBUAKI_SPAWN_EGG = REGISTRY.register("zenin_nobuaki_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ZENIN_NOBUAKI, -10066330, -6710887, new Item.Properties()));
/* 595 */   public static final RegistryObject<Item> ITEM_BULLET = REGISTRY.register("item_bullet", () -> new ItemBulletItem());
/* 596 */   public static final RegistryObject<Item> DOMAIN_HOLE = block(JujutsucraftModBlocks.DOMAIN_HOLE);
/* 597 */   public static final RegistryObject<Item> EIGHT_HANDLED_SWORD_DIVERGENT_SILA_DIVINE_GENERAL_MAHORAGA_SPAWN_EGG = REGISTRY.register("eight_handled_sword_divergent_sila_divine_general_mahoraga_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.EIGHT_HANDLED_SWORD_DIVERGENT_SILA_DIVINE_GENERAL_MAHORAGA, -16777216, -16777216, new Item.Properties()));
/*     */   
/* 599 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_217_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_217_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_217, -3355444, -3355444, new Item.Properties()));
/*     */   
/* 601 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_013_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_013_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_013, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 603 */   public static final RegistryObject<Item> ENTITY_TSUCHIGUMO_SPAWN_EGG = REGISTRY.register("entity_tsuchigumo_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.ENTITY_TSUCHIGUMO, -1, -1, new Item.Properties()));
/* 604 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_112_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_112_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_112, -6710887, -6710887, new Item.Properties()));
/*     */   
/* 606 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_014_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_014_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_014, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 608 */   public static final RegistryObject<Item> CURSED_SPIRIT_GRADE_015_SPAWN_EGG = REGISTRY.register("cursed_spirit_grade_015_spawn_egg", () -> new ForgeSpawnEggItem((Supplier)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_015, -10066330, -10066330, new Item.Properties()));
/*     */   
/* 610 */   public static final RegistryObject<Item> DAITENGU_FAN = REGISTRY.register("daitengu_fan", () -> new DaitenguFanItem());
/* 611 */   public static final RegistryObject<Item> PROFESSION_CHANGER = REGISTRY.register("profession_changer", () -> new ProfessionChangerItem());
/* 612 */   public static final RegistryObject<Item> DEMOTION_1 = REGISTRY.register("demotion_1", () -> new Demotion1Item());
/* 613 */   public static final RegistryObject<Item> GAVEL_LONG = REGISTRY.register("gavel_long", () -> new GavelLongItem());
/* 614 */   public static final RegistryObject<Item> GAVEL_BIG = REGISTRY.register("gavel_big", () -> new GavelBigItem());
/* 615 */   public static final RegistryObject<Item> CONFISCATION = REGISTRY.register("confiscation", () -> new ConfiscationItem());
/*     */ 
/*     */ 
/*     */   
/*     */   private static RegistryObject<Item> block(RegistryObject<Block> block) {
/* 620 */     return REGISTRY.register(block.getId().m_135815_(), () -> new BlockItem((Block)block.get(), new Item.Properties()));
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModItems.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */