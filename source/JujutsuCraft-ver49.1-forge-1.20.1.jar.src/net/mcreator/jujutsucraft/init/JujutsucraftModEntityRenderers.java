/*     */ package net.mcreator.jujutsucraft.init;
/*     */ 
/*     */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.client.event.EntityRenderersEvent;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
/*     */ public class JujutsucraftModEntityRenderers
/*     */ {
/*     */   @SubscribeEvent
/*     */   public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
/* 316 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.FLAME_ARROW.get(), net.mcreator.jujutsucraft.client.renderer.FlameArrowRenderer::new);
/* 317 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_MALEVOLENT_SHRINE.get(), net.mcreator.jujutsucraft.client.renderer.EntityMalevolentShrineRenderer::new);
/* 318 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_SKULL.get(), net.mcreator.jujutsucraft.client.renderer.EntitySkullRenderer::new);
/* 319 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_31.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade31Renderer::new);
/* 320 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_32.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade32Renderer::new);
/* 321 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_33.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade33Renderer::new);
/* 322 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.JOGO_HEAD.get(), net.mcreator.jujutsucraft.client.renderer.JogoHeadRenderer::new);
/* 323 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.SOCCER_PLAYER.get(), net.mcreator.jujutsucraft.client.renderer.SoccerPlayerRenderer::new);
/* 324 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.JOGO_ASH.get(), net.mcreator.jujutsucraft.client.renderer.JogoAshRenderer::new);
/* 325 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.GRAVESTONE_1.get(), net.mcreator.jujutsucraft.client.renderer.Gravestone1Renderer::new);
/* 326 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.GRAVESTONE_2.get(), net.mcreator.jujutsucraft.client.renderer.Gravestone2Renderer::new);
/* 327 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_BLACK_FLASH.get(), net.mcreator.jujutsucraft.client.renderer.EntityBlackFlashRenderer::new);
/* 328 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.STEVENSON_SCREEN.get(), net.mcreator.jujutsucraft.client.renderer.StevensonScreenRenderer::new);
/* 329 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.PURE_LOVE_CANNON.get(), net.mcreator.jujutsucraft.client.renderer.PureLoveCannonRenderer::new);
/* 330 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.DIVINE_DOG_WHITE.get(), net.mcreator.jujutsucraft.client.renderer.DivineDogWhiteRenderer::new);
/* 331 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.DIVINE_DOG_BLACK.get(), net.mcreator.jujutsucraft.client.renderer.DivineDogBlackRenderer::new);
/* 332 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.GREAT_SERPENT.get(), net.mcreator.jujutsucraft.client.renderer.GreatSerpentRenderer::new);
/* 333 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.MAX_ELEPHANT.get(), net.mcreator.jujutsucraft.client.renderer.MaxElephantRenderer::new);
/* 334 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.MAHORAGA_DOG.get(), net.mcreator.jujutsucraft.client.renderer.MahoragaDogRenderer::new);
/* 335 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.MAHORAGA_FROG.get(), net.mcreator.jujutsucraft.client.renderer.MahoragaFrogRenderer::new);
/* 336 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.RABBIT_ESCAPE.get(), net.mcreator.jujutsucraft.client.renderer.RabbitEscapeRenderer::new);
/* 337 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_34.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade34Renderer::new);
/* 338 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_35.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade35Renderer::new);
/* 339 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.RED.get(), net.mcreator.jujutsucraft.client.renderer.RedRenderer::new);
/* 340 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BLUE.get(), net.mcreator.jujutsucraft.client.renderer.BlueRenderer::new);
/* 341 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.PURPLE.get(), net.mcreator.jujutsucraft.client.renderer.PurpleRenderer::new);
/* 342 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.PALM_TREE.get(), net.mcreator.jujutsucraft.client.renderer.PalmTreeRenderer::new);
/* 343 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_36.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade36Renderer::new);
/* 344 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.FRAME.get(), net.mcreator.jujutsucraft.client.renderer.FrameRenderer::new);
/* 345 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.KECHIZU.get(), net.mcreator.jujutsucraft.client.renderer.KechizuRenderer::new);
/* 346 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.SLICING_EXORCISM.get(), net.mcreator.jujutsucraft.client.renderer.SlicingExorcismRenderer::new);
/* 347 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BLOOD_BALL.get(), net.mcreator.jujutsucraft.client.renderer.BloodBallRenderer::new);
/* 348 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.FIST.get(), net.mcreator.jujutsucraft.client.renderer.FistRenderer::new);
/* 349 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_37.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade37Renderer::new);
/* 350 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CROW.get(), net.mcreator.jujutsucraft.client.renderer.CrowRenderer::new);
/* 351 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.DOMAIN_EXPANSION_ENTITY.get(), net.mcreator.jujutsucraft.client.renderer.DomainExpansionEntityRenderer::new);
/* 352 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_311.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade311Renderer::new);
/* 353 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_38.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade38Renderer::new);
/* 354 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_39.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade39Renderer::new);
/* 355 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_310.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade310Renderer::new);
/* 356 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ROCK_FRAGMENT.get(), net.mcreator.jujutsucraft.client.renderer.RockFragmentRenderer::new);
/* 357 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.TOAD_2.get(), net.mcreator.jujutsucraft.client.renderer.Toad2Renderer::new);
/* 358 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.WOODEN_SPEAR_1.get(), net.mcreator.jujutsucraft.client.renderer.WoodenSpear1Renderer::new);
/* 359 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_HANDS.get(), net.mcreator.jujutsucraft.client.renderer.EntityHandsRenderer::new);
/* 360 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.THUNDER_IMPACT.get(), net.mcreator.jujutsucraft.client.renderer.ThunderImpactRenderer::new);
/* 361 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_WATER.get(), net.mcreator.jujutsucraft.client.renderer.EntityWaterRenderer::new);
/* 362 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.PIERCING_OX.get(), net.mcreator.jujutsucraft.client.renderer.PiercingOxRenderer::new);
/* 363 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ROUND_DEER.get(), net.mcreator.jujutsucraft.client.renderer.RoundDeerRenderer::new);
/* 364 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.UZUMAKI.get(), net.mcreator.jujutsucraft.client.renderer.UzumakiRenderer::new);
/* 365 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_312.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade312Renderer::new);
/* 366 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_23.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade23Renderer::new);
/* 367 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_TIME_CELL_MOON_PALACE.get(), net.mcreator.jujutsucraft.client.renderer.EntityTimeCellMoonPalaceRenderer::new);
/* 368 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_13.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade13Renderer::new);
/* 369 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_WATER_2.get(), net.mcreator.jujutsucraft.client.renderer.EntityWater2Renderer::new);
/* 370 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.SEA_SERPENT_MINI.get(), net.mcreator.jujutsucraft.client.renderer.SeaSerpentMiniRenderer::new);
/* 371 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.GARUDA.get(), net.mcreator.jujutsucraft.client.renderer.GarudaRenderer::new);
/* 372 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.GARUDA_BALL.get(), net.mcreator.jujutsucraft.client.renderer.GarudaBallRenderer::new);
/* 373 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.FOOT.get(), net.mcreator.jujutsucraft.client.renderer.FootRenderer::new);
/* 374 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENERGY_BALL_WHITE.get(), net.mcreator.jujutsucraft.client.renderer.EnergyBallWhiteRenderer::new);
/* 375 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_ITEM.get(), net.mcreator.jujutsucraft.client.renderer.EntityItemRenderer::new);
/* 376 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_MAHITO_HAND_3.get(), net.mcreator.jujutsucraft.client.renderer.EntityMahitoHand3Renderer::new);
/* 377 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BODY_REPEL.get(), net.mcreator.jujutsucraft.client.renderer.BodyRepelRenderer::new);
/* 378 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.HUMAN_CAR.get(), net.mcreator.jujutsucraft.client.renderer.HumanCarRenderer::new);
/* 379 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BULLET_FLAME_PROJECTILE.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
/* 380 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BULLET_BLOOD_PROJECTILE.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
/* 381 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BULLET_SKELETON_PROJECTILE.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
/* 382 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BULLET_CURSE_POWER_PROJECTILE.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
/* 383 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BULLET_CANNON_PROJECTILE.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
/* 384 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BULLET_HUMAN_PROJECTILE.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
/* 385 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_JUPITER.get(), net.mcreator.jujutsucraft.client.renderer.EntityJupiterRenderer::new);
/* 386 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_CLOCK.get(), net.mcreator.jujutsucraft.client.renderer.EntityClockRenderer::new);
/* 387 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_SAND_STONE.get(), net.mcreator.jujutsucraft.client.renderer.EntitySandStoneRenderer::new);
/* 388 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_WOMB_PROFUSION.get(), net.mcreator.jujutsucraft.client.renderer.EntityWombProfusionRenderer::new);
/* 389 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_24.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade24Renderer::new);
/* 390 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_14.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade14Renderer::new);
/* 391 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.COCKROACHES.get(), net.mcreator.jujutsucraft.client.renderer.CockroachesRenderer::new);
/* 392 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.KILLER_1.get(), net.mcreator.jujutsucraft.client.renderer.Killer1Renderer::new);
/* 393 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_PROJECTION_SORCERY.get(), net.mcreator.jujutsucraft.client.renderer.EntityProjectionSorceryRenderer::new);
/* 394 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.SEA_SERPENT.get(), net.mcreator.jujutsucraft.client.renderer.SeaSerpentRenderer::new);
/* 395 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.EMBER_INSECT.get(), net.mcreator.jujutsucraft.client.renderer.EmberInsectRenderer::new);
/* 396 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.JOGO.get(), net.mcreator.jujutsucraft.client.renderer.JogoRenderer::new);
/* 397 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BULLET_SKULL.get(), net.mcreator.jujutsucraft.client.renderer.BulletSkullRenderer::new);
/* 398 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_15.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade15Renderer::new);
/* 399 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_22.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade22Renderer::new);
/* 400 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.TAKADA.get(), net.mcreator.jujutsucraft.client.renderer.TakadaRenderer::new);
/* 401 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ICE_SPEAR.get(), net.mcreator.jujutsucraft.client.renderer.IceSpearRenderer::new);
/* 402 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ICE_SPEAR_2.get(), net.mcreator.jujutsucraft.client.renderer.IceSpear2Renderer::new);
/* 403 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.WOODEN_SPEAR_2.get(), net.mcreator.jujutsucraft.client.renderer.WoodenSpear2Renderer::new);
/* 404 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_25.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade25Renderer::new);
/* 405 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_02.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade02Renderer::new);
/* 406 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_03.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade03Renderer::new);
/* 407 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_05.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade05Renderer::new);
/* 408 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_16.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade16Renderer::new);
/* 409 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.GRAVESTONE_3.get(), net.mcreator.jujutsucraft.client.renderer.Gravestone3Renderer::new);
/* 410 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.COFFIN.get(), net.mcreator.jujutsucraft.client.renderer.CoffinRenderer::new);
/* 411 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BATHYNOMUS_GIGANTEUS.get(), net.mcreator.jujutsucraft.client.renderer.BathynomusGiganteusRenderer::new);
/* 412 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.MERGED_BEAST_AGITO.get(), net.mcreator.jujutsucraft.client.renderer.MergedBeastAgitoRenderer::new);
/* 413 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_HEART.get(), net.mcreator.jujutsucraft.client.renderer.EntityHeartRenderer::new);
/* 414 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_COCKROACH_EGGS.get(), net.mcreator.jujutsucraft.client.renderer.EntityCockroachEggsRenderer::new);
/* 415 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_313.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade313Renderer::new);
/* 416 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_314.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade314Renderer::new);
/* 417 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_315.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade315Renderer::new);
/* 418 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_316.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade316Renderer::new);
/* 419 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_317.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade317Renderer::new);
/* 420 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_318.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade318Renderer::new);
/* 421 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_26.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade26Renderer::new);
/* 422 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_27.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade27Renderer::new);
/* 423 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_28.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade28Renderer::new);
/* 424 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_29.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade29Renderer::new);
/* 425 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_21.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade21Renderer::new);
/* 426 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_DOOR.get(), net.mcreator.jujutsucraft.client.renderer.EntityDoorRenderer::new);
/* 427 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.FOX_FIRE.get(), net.mcreator.jujutsucraft.client.renderer.FoxFireRenderer::new);
/* 428 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.FLAME_TIGER.get(), net.mcreator.jujutsucraft.client.renderer.FlameTigerRenderer::new);
/* 429 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BLACK_HOLE.get(), net.mcreator.jujutsucraft.client.renderer.BlackHoleRenderer::new);
/* 430 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_17.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade17Renderer::new);
/* 431 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_18.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade18Renderer::new);
/* 432 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_SCISSORS.get(), net.mcreator.jujutsucraft.client.renderer.EntityScissorsRenderer::new);
/* 433 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_06.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade06Renderer::new);
/* 434 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_07.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade07Renderer::new);
/* 435 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_08.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade08Renderer::new);
/* 436 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_AWAJI_KNOT.get(), net.mcreator.jujutsucraft.client.renderer.EntityAwajiKnotRenderer::new);
/* 437 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.GRAVESTONE_4.get(), net.mcreator.jujutsucraft.client.renderer.Gravestone4Renderer::new);
/* 438 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_CHIMERA_SHADOW_GARDEN.get(), net.mcreator.jujutsucraft.client.renderer.EntityChimeraShadowGardenRenderer::new);
/* 439 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.RIKA_2.get(), net.mcreator.jujutsucraft.client.renderer.Rika2Renderer::new);
/* 440 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.RIKA.get(), net.mcreator.jujutsucraft.client.renderer.RikaRenderer::new);
/* 441 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_WITNESS_STAND.get(), net.mcreator.jujutsucraft.client.renderer.EntityWitnessStandRenderer::new);
/* 442 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.WOODEN_BALL_1.get(), net.mcreator.jujutsucraft.client.renderer.WoodenBall1Renderer::new);
/* 443 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.JUDGEMAN.get(), net.mcreator.jujutsucraft.client.renderer.JudgemanRenderer::new);
/* 444 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.TOAD.get(), net.mcreator.jujutsucraft.client.renderer.ToadRenderer::new);
/* 445 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.TODO_AOI.get(), net.mcreator.jujutsucraft.client.renderer.TodoAoiRenderer::new);
/* 446 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.TRUCK.get(), net.mcreator.jujutsucraft.client.renderer.TruckRenderer::new);
/* 447 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_JACOBS_LADDER_CIRCLE.get(), net.mcreator.jujutsucraft.client.renderer.EntityJacobsLadderCircleRenderer::new);
/* 448 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_JACOBS_LADDER_ANGEL.get(), net.mcreator.jujutsucraft.client.renderer.EntityJacobsLadderAngelRenderer::new);
/* 449 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_TREE.get(), net.mcreator.jujutsucraft.client.renderer.EntityTreeRenderer::new);
/* 450 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_UNLIMITED_VOID.get(), net.mcreator.jujutsucraft.client.renderer.EntityUnlimitedVoidRenderer::new);
/* 451 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.EARTHEN_INSECT_TRANCE.get(), net.mcreator.jujutsucraft.client.renderer.EarthenInsectTranceRenderer::new);
/* 452 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_TORNADO.get(), net.mcreator.jujutsucraft.client.renderer.EntityTornadoRenderer::new);
/* 453 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.COCKROACH_LARVA.get(), net.mcreator.jujutsucraft.client.renderer.CockroachLarvaRenderer::new);
/* 454 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_TEMPLE_MAIN.get(), net.mcreator.jujutsucraft.client.renderer.EntityTempleMainRenderer::new);
/* 455 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.URO_TAKAKO.get(), net.mcreator.jujutsucraft.client.renderer.UroTakakoRenderer::new);
/* 456 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.OGAMI.get(), net.mcreator.jujutsucraft.client.renderer.OgamiRenderer::new);
/* 457 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.TICKET_GATE.get(), net.mcreator.jujutsucraft.client.renderer.TicketGateRenderer::new);
/* 458 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_DOORS.get(), net.mcreator.jujutsucraft.client.renderer.EntityDoorsRenderer::new);
/* 459 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.SLOT.get(), net.mcreator.jujutsucraft.client.renderer.SlotRenderer::new);
/* 460 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BULLET_BALL_PROJECTILE.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
/* 461 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.MIGUEL_DANCER.get(), net.mcreator.jujutsucraft.client.renderer.MiguelDancerRenderer::new);
/* 462 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ROZETSU.get(), net.mcreator.jujutsucraft.client.renderer.RozetsuRenderer::new);
/* 463 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ZENIN_CHOJURO.get(), net.mcreator.jujutsucraft.client.renderer.ZeninChojuroRenderer::new);
/* 464 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_JINICHI_DOMAIN_1.get(), net.mcreator.jujutsucraft.client.renderer.EntityJinichiDomain1Renderer::new);
/* 465 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_JINICHI_DOMAIN_2.get(), net.mcreator.jujutsucraft.client.renderer.EntityJinichiDomain2Renderer::new);
/* 466 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_319.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade319Renderer::new);
/* 467 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_210.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade210Renderer::new);
/* 468 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_211.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade211Renderer::new);
/* 469 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_212.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade212Renderer::new);
/* 470 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.MOON_DREGS.get(), net.mcreator.jujutsucraft.client.renderer.MoonDregsRenderer::new);
/* 471 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_HAND.get(), net.mcreator.jujutsucraft.client.renderer.EntityHandRenderer::new);
/* 472 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.PANDA_NORMAL.get(), net.mcreator.jujutsucraft.client.renderer.PandaNormalRenderer::new);
/* 473 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.DOLL_1.get(), net.mcreator.jujutsucraft.client.renderer.Doll1Renderer::new);
/* 474 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_SLASH.get(), net.mcreator.jujutsucraft.client.renderer.EntitySlashRenderer::new);
/* 475 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_BROOM.get(), net.mcreator.jujutsucraft.client.renderer.EntityBroomRenderer::new);
/* 476 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BULLET_NAIL.get(), net.mcreator.jujutsucraft.client.renderer.BulletNailRenderer::new);
/* 477 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.RESONANCE.get(), net.mcreator.jujutsucraft.client.renderer.ResonanceRenderer::new);
/* 478 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.SHIKIGAMI_HETEROCEPHALUS_GLABER.get(), net.mcreator.jujutsucraft.client.renderer.ShikigamiHeterocephalusGlaberRenderer::new);
/* 479 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.SHIKIGAMI_PTEROSAUR.get(), net.mcreator.jujutsucraft.client.renderer.ShikigamiPterosaurRenderer::new);
/* 480 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.DHRUV_LAKDAWALLA.get(), net.mcreator.jujutsucraft.client.renderer.DhruvLakdawallaRenderer::new);
/* 481 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.SHIKIGAMI_RIKA_DHRUV.get(), net.mcreator.jujutsucraft.client.renderer.ShikigamiRikaDhruvRenderer::new);
/* 482 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_110.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade110Renderer::new);
/* 483 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_09.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade09Renderer::new);
/* 484 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.TRUE_SPHERE.get(), net.mcreator.jujutsucraft.client.renderer.TrueSphereRenderer::new);
/* 485 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_THREEFOLD_AFFLICTION.get(), net.mcreator.jujutsucraft.client.renderer.EntityThreefoldAfflictionRenderer::new);
/* 486 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.LIQUID_METAL.get(), net.mcreator.jujutsucraft.client.renderer.LiquidMetalRenderer::new);
/* 487 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.NEEDLE.get(), net.mcreator.jujutsucraft.client.renderer.NeedleRenderer::new);
/* 488 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_213.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade213Renderer::new);
/* 489 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_214.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade214Renderer::new);
/* 490 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.KAICHI.get(), net.mcreator.jujutsucraft.client.renderer.KaichiRenderer::new);
/* 491 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.RYU.get(), net.mcreator.jujutsucraft.client.renderer.RyuRenderer::new);
/* 492 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_321.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade321Renderer::new);
/* 493 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_322.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade322Renderer::new);
/* 494 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_215.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade215Renderer::new);
/* 495 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_MALEVOLENT_SHRINE_2.get(), net.mcreator.jujutsucraft.client.renderer.EntityMalevolentShrine2Renderer::new);
/* 496 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_DOMAIN_KUGISAKI.get(), net.mcreator.jujutsucraft.client.renderer.EntityDomainKugisakiRenderer::new);
/* 497 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_DOMAIN_INUMAKI.get(), net.mcreator.jujutsucraft.client.renderer.EntityDomainInumakiRenderer::new);
/* 498 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_111.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade111Renderer::new);
/* 499 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_216.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade216Renderer::new);
/* 500 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ROZETSU_SHIKIGAMI_VESSEL.get(), net.mcreator.jujutsucraft.client.renderer.RozetsuShikigamiVesselRenderer::new);
/* 501 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ROZETSU_SHIKIGAMI_VESSEL_2.get(), net.mcreator.jujutsucraft.client.renderer.RozetsuShikigamiVessel2Renderer::new);
/* 502 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_04.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade04Renderer::new);
/* 503 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ITADORI_YUJI.get(), net.mcreator.jujutsucraft.client.renderer.ItadoriYujiRenderer::new);
/* 504 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ITADORI_YUJI_SHIBUYA.get(), net.mcreator.jujutsucraft.client.renderer.ItadoriYujiShibuyaRenderer::new);
/* 505 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ITADORI_YUJI_SHINJUKU.get(), net.mcreator.jujutsucraft.client.renderer.ItadoriYujiShinjukuRenderer::new);
/* 506 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.FUSHIGURO_MEGUMI.get(), net.mcreator.jujutsucraft.client.renderer.FushiguroMegumiRenderer::new);
/* 507 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.FUSHIGURO_MEGUMI_SHIBUYA.get(), net.mcreator.jujutsucraft.client.renderer.FushiguroMegumiShibuyaRenderer::new);
/* 508 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.NOBARA_KUGISAKI.get(), net.mcreator.jujutsucraft.client.renderer.NobaraKugisakiRenderer::new);
/* 509 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.INUMAKI_TOGE.get(), net.mcreator.jujutsucraft.client.renderer.InumakiTogeRenderer::new);
/* 510 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ZENIN_MAKI.get(), net.mcreator.jujutsucraft.client.renderer.ZeninMakiRenderer::new);
/* 511 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ZENIN_MAKI_CULLING_GAME.get(), net.mcreator.jujutsucraft.client.renderer.ZeninMakiCullingGameRenderer::new);
/* 512 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.OKKOTSU_YUTA.get(), net.mcreator.jujutsucraft.client.renderer.OkkotsuYutaRenderer::new);
/* 513 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.OKKOTSU_YUTA_CULLING_GAME.get(), net.mcreator.jujutsucraft.client.renderer.OkkotsuYutaCullingGameRenderer::new);
/* 514 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.HOSHI_KIRARA.get(), net.mcreator.jujutsucraft.client.renderer.HoshiKiraraRenderer::new);
/* 515 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.HAKARI_KINJI.get(), net.mcreator.jujutsucraft.client.renderer.HakariKinjiRenderer::new);
/* 516 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.YAGA_MASAMICHI.get(), net.mcreator.jujutsucraft.client.renderer.YagaMasamichiRenderer::new);
/* 517 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.KUSAKABE_ATSUYA.get(), net.mcreator.jujutsucraft.client.renderer.KusakabeAtsuyaRenderer::new);
/* 518 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.MIWA_KASUMI.get(), net.mcreator.jujutsucraft.client.renderer.MiwaKasumiRenderer::new);
/* 519 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.NISHIMIYA_MOMO.get(), net.mcreator.jujutsucraft.client.renderer.NishimiyaMomoRenderer::new);
/* 520 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.KAMO_NORITOSHI.get(), net.mcreator.jujutsucraft.client.renderer.KamoNoritoshiRenderer::new);
/* 521 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.MECHAMARU.get(), net.mcreator.jujutsucraft.client.renderer.MechamaruRenderer::new);
/* 522 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.GETO_SUGURU.get(), net.mcreator.jujutsucraft.client.renderer.GetoSuguruRenderer::new);
/* 523 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.GETO_SUGURU_CURSE_USER.get(), net.mcreator.jujutsucraft.client.renderer.GetoSuguruCurseUserRenderer::new);
/* 524 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.KENJAKU.get(), net.mcreator.jujutsucraft.client.renderer.KenjakuRenderer::new);
/* 525 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.GOJO_SATORU_SCHOOL_DAYS.get(), net.mcreator.jujutsucraft.client.renderer.GojoSatoruSchoolDaysRenderer::new);
/* 526 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.GOJO_SATORU.get(), net.mcreator.jujutsucraft.client.renderer.GojoSatoruRenderer::new);
/* 527 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.JUJUTSU_SORCERER.get(), net.mcreator.jujutsucraft.client.renderer.JujutsuSorcererRenderer::new);
/* 528 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.MEI_MEI.get(), net.mcreator.jujutsucraft.client.renderer.MeiMeiRenderer::new);
/* 529 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.NANAMI_KENTO.get(), net.mcreator.jujutsucraft.client.renderer.NanamiKentoRenderer::new);
/* 530 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.TSUKUMO_YUKI.get(), net.mcreator.jujutsucraft.client.renderer.TsukumoYukiRenderer::new);
/* 531 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.INO_TAKUMA.get(), net.mcreator.jujutsucraft.client.renderer.InoTakumaRenderer::new);
/* 532 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ZENIN_NAOBITO.get(), net.mcreator.jujutsucraft.client.renderer.ZeninNaobitoRenderer::new);
/* 533 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ZENIN_NAOYA.get(), net.mcreator.jujutsucraft.client.renderer.ZeninNaoyaRenderer::new);
/* 534 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ZENIN_JINICHI.get(), net.mcreator.jujutsucraft.client.renderer.ZeninJinichiRenderer::new);
/* 535 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ZENIN_OGI.get(), net.mcreator.jujutsucraft.client.renderer.ZeninOgiRenderer::new);
/* 536 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.YOSHINO_JUNPEI.get(), net.mcreator.jujutsucraft.client.renderer.YoshinoJunpeiRenderer::new);
/* 537 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ZENIN_RANTA.get(), net.mcreator.jujutsucraft.client.renderer.ZeninRantaRenderer::new);
/* 538 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.KUKURU.get(), net.mcreator.jujutsucraft.client.renderer.KukuruRenderer::new);
/* 539 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.FUSHIGURO_TOJI.get(), net.mcreator.jujutsucraft.client.renderer.FushiguroTojiRenderer::new);
/* 540 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.FUSHIGURO_TOJI_BUG.get(), net.mcreator.jujutsucraft.client.renderer.FushiguroTojiBugRenderer::new);
/* 541 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_01.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade01Renderer::new);
/* 542 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSE_USER.get(), net.mcreator.jujutsucraft.client.renderer.CurseUserRenderer::new);
/* 543 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSE_USER_1.get(), net.mcreator.jujutsucraft.client.renderer.CurseUser1Renderer::new);
/* 544 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.Q.get(), net.mcreator.jujutsucraft.client.renderer.QRenderer::new);
/* 545 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.MIMIKO.get(), net.mcreator.jujutsucraft.client.renderer.MimikoRenderer::new);
/* 546 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.NANAKO.get(), net.mcreator.jujutsucraft.client.renderer.NanakoRenderer::new);
/* 547 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.NEGI_TOSHIHISA.get(), net.mcreator.jujutsucraft.client.renderer.NegiToshihisaRenderer::new);
/* 548 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.LARUE.get(), net.mcreator.jujutsucraft.client.renderer.LarueRenderer::new);
/* 549 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.MIGUEL.get(), net.mcreator.jujutsucraft.client.renderer.MiguelRenderer::new);
/* 550 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.KUMIYA_JUZO.get(), net.mcreator.jujutsucraft.client.renderer.KumiyaJuzoRenderer::new);
/* 551 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.AWASAKA_JIRO.get(), net.mcreator.jujutsucraft.client.renderer.AwasakaJiroRenderer::new);
/* 552 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.HANAMI.get(), net.mcreator.jujutsucraft.client.renderer.HanamiRenderer::new);
/* 553 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.MAHITO.get(), net.mcreator.jujutsucraft.client.renderer.MahitoRenderer::new);
/* 554 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.URAUME.get(), net.mcreator.jujutsucraft.client.renderer.UraumeRenderer::new);
/* 555 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.SUKUNA.get(), net.mcreator.jujutsucraft.client.renderer.SukunaRenderer::new);
/* 556 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.SUKUNA_FUSHIGURO.get(), net.mcreator.jujutsucraft.client.renderer.SukunaFushiguroRenderer::new);
/* 557 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.SUKUNA_PERFECT.get(), net.mcreator.jujutsucraft.client.renderer.SukunaPerfectRenderer::new);
/* 558 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ESO.get(), net.mcreator.jujutsucraft.client.renderer.EsoRenderer::new);
/* 559 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CHOSO.get(), net.mcreator.jujutsucraft.client.renderer.ChosoRenderer::new);
/* 560 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.HABA.get(), net.mcreator.jujutsucraft.client.renderer.HabaRenderer::new);
/* 561 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.HANYU.get(), net.mcreator.jujutsucraft.client.renderer.HanyuRenderer::new);
/* 562 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.TAKABA_FUMIHIKO.get(), net.mcreator.jujutsucraft.client.renderer.TakabaFumihikoRenderer::new);
/* 563 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.HIGURUMA_HIROMI.get(), net.mcreator.jujutsucraft.client.renderer.HigurumaHiromiRenderer::new);
/* 564 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CHARLES_BERNARD.get(), net.mcreator.jujutsucraft.client.renderer.CharlesBernardRenderer::new);
/* 565 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ISHIGORI_RYU.get(), net.mcreator.jujutsucraft.client.renderer.IshigoriRyuRenderer::new);
/* 566 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.KASHIMO_HAJIME.get(), net.mcreator.jujutsucraft.client.renderer.KashimoHajimeRenderer::new);
/* 567 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.KURUSU_HANA.get(), net.mcreator.jujutsucraft.client.renderer.KurusuHanaRenderer::new);
/* 568 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.HAZENOKI.get(), net.mcreator.jujutsucraft.client.renderer.HazenokiRenderer::new);
/* 569 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.REGGIE_STAR.get(), net.mcreator.jujutsucraft.client.renderer.ReggieStarRenderer::new);
/* 570 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.DAIDO_HAGANE.get(), net.mcreator.jujutsucraft.client.renderer.DaidoHaganeRenderer::new);
/* 571 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.MIYO_ROKUJUSHI.get(), net.mcreator.jujutsucraft.client.renderer.MiyoRokujushiRenderer::new);
/* 572 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.YOROZU.get(), net.mcreator.jujutsucraft.client.renderer.YorozuRenderer::new);
/* 573 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ROZETSU_SHIKIGAMI.get(), net.mcreator.jujutsucraft.client.renderer.RozetsuShikigamiRenderer::new);
/* 574 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.TRANSFIGURED_HUMAN.get(), net.mcreator.jujutsucraft.client.renderer.TransfiguredHumanRenderer::new);
/* 575 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.POLYMORPHIC_SOUL_ISOMER.get(), net.mcreator.jujutsucraft.client.renderer.PolymorphicSoulIsomerRenderer::new);
/* 576 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ZENIN_NAOYA_CURSED_SPIRIT.get(), net.mcreator.jujutsucraft.client.renderer.ZeninNaoyaCursedSpiritRenderer::new);
/* 577 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.DAGON.get(), net.mcreator.jujutsucraft.client.renderer.DagonRenderer::new);
/* 578 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.SHIGEMO_HARUTA.get(), net.mcreator.jujutsucraft.client.renderer.ShigemoHarutaRenderer::new);
/* 579 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_ATTACK_SLASH.get(), net.mcreator.jujutsucraft.client.renderer.EntityAttackSlashRenderer::new);
/* 580 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_ATTACK_SWEEP.get(), net.mcreator.jujutsucraft.client.renderer.EntityAttackSweepRenderer::new);
/* 581 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ORCASAN.get(), net.mcreator.jujutsucraft.client.renderer.OrcasanRenderer::new);
/* 582 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_TREE_HANAMI.get(), net.mcreator.jujutsucraft.client.renderer.EntityTreeHanamiRenderer::new);
/* 583 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_ROZETSU_DOMAIN.get(), net.mcreator.jujutsucraft.client.renderer.EntityRozetsuDomainRenderer::new);
/* 584 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.DIVINE_DOG_TOTALITY.get(), net.mcreator.jujutsucraft.client.renderer.DivineDogTotalityRenderer::new);
/* 585 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.NUE.get(), net.mcreator.jujutsucraft.client.renderer.NueRenderer::new);
/* 586 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.TIGER_FUNERAL.get(), net.mcreator.jujutsucraft.client.renderer.TigerFuneralRenderer::new);
/* 587 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BULLET_PISTOL.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
/* 588 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_CRACK.get(), net.mcreator.jujutsucraft.client.renderer.EntityCrackRenderer::new);
/* 589 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_010.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade010Renderer::new);
/* 590 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.PROJECTILE_SLASH.get(), net.mcreator.jujutsucraft.client.renderer.ProjectileSlashRenderer::new);
/* 591 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CAR.get(), net.mcreator.jujutsucraft.client.renderer.CarRenderer::new);
/* 592 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_323.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade323Renderer::new);
/* 593 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.HANAKO_HAND.get(), net.mcreator.jujutsucraft.client.renderer.HanakoHandRenderer::new);
/* 594 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_19.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade19Renderer::new);
/* 595 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_12.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade12Renderer::new);
/* 596 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_011.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade011Renderer::new);
/* 597 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_012.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade012Renderer::new);
/* 598 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_11.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade11Renderer::new);
/* 599 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_IMPACT_WAVE.get(), net.mcreator.jujutsucraft.client.renderer.EntityImpactWaveRenderer::new);
/* 600 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BULLET_KITCHEN_KNIFE.get(), net.mcreator.jujutsucraft.client.renderer.BulletKitchenKnifeRenderer::new);
/* 601 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_RECEIPT.get(), net.mcreator.jujutsucraft.client.renderer.EntityReceiptRenderer::new);
/* 602 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BULLET_TOOTH.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
/* 603 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BULLET_EYE.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
/* 604 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_HOUSE.get(), net.mcreator.jujutsucraft.client.renderer.EntityHouseRenderer::new);
/* 605 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.SUDA_MANAMI.get(), net.mcreator.jujutsucraft.client.renderer.SudaManamiRenderer::new);
/* 606 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BAYER.get(), net.mcreator.jujutsucraft.client.renderer.BayerRenderer::new);
/* 607 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.BULLET_KNIFE.get(), net.mcreator.jujutsucraft.client.renderer.BulletKnifeRenderer::new);
/* 608 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_320.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade320Renderer::new);
/* 609 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ZENIN_NOBUAKI.get(), net.mcreator.jujutsucraft.client.renderer.ZeninNobuakiRenderer::new);
/* 610 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_EYE_RANTA.get(), net.mcreator.jujutsucraft.client.renderer.EntityEyeRantaRenderer::new);
/* 611 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.EIGHT_HANDLED_SWORD_DIVERGENT_SILA_DIVINE_GENERAL_MAHORAGA.get(), net.mcreator.jujutsucraft.client.renderer.EightHandledSwordDivergentSilaDivineGeneralMahoragaRenderer::new);
/* 612 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_217.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade217Renderer::new);
/* 613 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_013.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade013Renderer::new);
/* 614 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_TSUCHIGUMO.get(), net.mcreator.jujutsucraft.client.renderer.EntityTsuchigumoRenderer::new);
/* 615 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_112.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade112Renderer::new);
/* 616 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_014.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade014Renderer::new);
/* 617 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_015.get(), net.mcreator.jujutsucraft.client.renderer.CursedSpiritGrade015Renderer::new);
/* 618 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_CRYSTAL.get(), net.mcreator.jujutsucraft.client.renderer.EntityCrystalRenderer::new);
/* 619 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.THROWING_ITEM.get(), net.mcreator.jujutsucraft.client.renderer.ThrowingItemRenderer::new);
/* 620 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_ATTACK_STRIKE.get(), net.mcreator.jujutsucraft.client.renderer.EntityAttackStrikeRenderer::new);
/* 621 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.METEOR.get(), net.mcreator.jujutsucraft.client.renderer.MeteorRenderer::new);
/* 622 */     event.registerEntityRenderer((EntityType)JujutsucraftModEntities.ENTITY_GUILLOTINE.get(), net.mcreator.jujutsucraft.client.renderer.EntityGuillotineRenderer::new);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModEntityRenderers.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */