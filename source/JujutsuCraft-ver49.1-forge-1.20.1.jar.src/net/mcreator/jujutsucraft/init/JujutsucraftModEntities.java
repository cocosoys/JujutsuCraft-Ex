/*      */ package net.mcreator.jujutsucraft.init;
/*      */ 
/*      */ import java.util.function.BiFunction;
/*      */ import net.mcreator.jujutsucraft.entity.AwasakaJiroEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BathynomusGiganteusEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BayerEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BlackHoleEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BloodBallEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BlueEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BodyRepelEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BulletBallProjectileEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BulletBloodProjectileEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BulletCannonProjectileEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BulletCursePowerProjectileEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BulletEyeEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BulletFlameProjectileEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BulletHumanProjectileEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BulletKitchenKnifeEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BulletKnifeEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BulletNailEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BulletPistolEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BulletSkeletonProjectileEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BulletSkullEntity;
/*      */ import net.mcreator.jujutsucraft.entity.BulletToothEntity;
/*      */ import net.mcreator.jujutsucraft.entity.CarEntity;
/*      */ import net.mcreator.jujutsucraft.entity.CharlesBernardEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ChosoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.CockroachLarvaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.CockroachesEntity;
/*      */ import net.mcreator.jujutsucraft.entity.CoffinEntity;
/*      */ import net.mcreator.jujutsucraft.entity.CrowEntity;
/*      */ import net.mcreator.jujutsucraft.entity.CurseUser1Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CurseUserEntity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade010Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade011Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade012Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade013Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade014Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade015Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade01Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade02Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade03Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade04Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade05Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade06Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade07Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade08Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade09Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade110Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade111Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade112Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade11Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade12Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade13Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade14Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade15Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade16Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade17Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade18Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade19Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade210Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade211Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade212Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade213Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade214Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade215Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade216Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade217Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade21Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade22Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade23Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade24Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade25Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade26Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade27Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade28Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade29Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade310Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade311Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade312Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade313Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade314Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade315Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade316Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade317Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade318Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade319Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade31Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade320Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade321Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade322Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade323Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade32Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade33Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade34Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade35Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade36Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade37Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade38Entity;
/*      */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade39Entity;
/*      */ import net.mcreator.jujutsucraft.entity.DagonEntity;
/*      */ import net.mcreator.jujutsucraft.entity.DaidoHaganeEntity;
/*      */ import net.mcreator.jujutsucraft.entity.DhruvLakdawallaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.DivineDogBlackEntity;
/*      */ import net.mcreator.jujutsucraft.entity.DivineDogTotalityEntity;
/*      */ import net.mcreator.jujutsucraft.entity.DivineDogWhiteEntity;
/*      */ import net.mcreator.jujutsucraft.entity.Doll1Entity;
/*      */ import net.mcreator.jujutsucraft.entity.DomainExpansionEntityEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EarthenInsectTranceEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EmberInsectEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EnergyBallWhiteEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityAttackSlashEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityAttackStrikeEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityAttackSweepEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityAwajiKnotEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityBlackFlashEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityBroomEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityChimeraShadowGardenEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityClockEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityCockroachEggsEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityCrackEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityCrystalEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityDomainInumakiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityDomainKugisakiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityDoorEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityDoorsEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityEyeRantaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityGuillotineEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityHandEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityHandsEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityHeartEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityHouseEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityImpactWaveEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityItemEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityJacobsLadderAngelEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityJacobsLadderCircleEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityJinichiDomain1Entity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityJinichiDomain2Entity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityJupiterEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityMahitoHand3Entity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityMalevolentShrine2Entity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityMalevolentShrineEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityProjectionSorceryEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityReceiptEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityRozetsuDomainEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntitySandStoneEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityScissorsEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntitySkullEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntitySlashEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityTempleMainEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityThreefoldAfflictionEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityTimeCellMoonPalaceEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityTornadoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityTreeEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityTreeHanamiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityTsuchigumoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityUnlimitedVoidEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityWater2Entity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityWaterEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityWitnessStandEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EntityWombProfusionEntity;
/*      */ import net.mcreator.jujutsucraft.entity.EsoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.FistEntity;
/*      */ import net.mcreator.jujutsucraft.entity.FlameArrowEntity;
/*      */ import net.mcreator.jujutsucraft.entity.FlameTigerEntity;
/*      */ import net.mcreator.jujutsucraft.entity.FootEntity;
/*      */ import net.mcreator.jujutsucraft.entity.FoxFireEntity;
/*      */ import net.mcreator.jujutsucraft.entity.FrameEntity;
/*      */ import net.mcreator.jujutsucraft.entity.FushiguroMegumiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.FushiguroMegumiShibuyaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.FushiguroTojiBugEntity;
/*      */ import net.mcreator.jujutsucraft.entity.FushiguroTojiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.GarudaBallEntity;
/*      */ import net.mcreator.jujutsucraft.entity.GarudaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.GetoSuguruCurseUserEntity;
/*      */ import net.mcreator.jujutsucraft.entity.GetoSuguruEntity;
/*      */ import net.mcreator.jujutsucraft.entity.GojoSatoruEntity;
/*      */ import net.mcreator.jujutsucraft.entity.GojoSatoruSchoolDaysEntity;
/*      */ import net.mcreator.jujutsucraft.entity.Gravestone1Entity;
/*      */ import net.mcreator.jujutsucraft.entity.Gravestone2Entity;
/*      */ import net.mcreator.jujutsucraft.entity.Gravestone3Entity;
/*      */ import net.mcreator.jujutsucraft.entity.Gravestone4Entity;
/*      */ import net.mcreator.jujutsucraft.entity.GreatSerpentEntity;
/*      */ import net.mcreator.jujutsucraft.entity.HabaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.HakariKinjiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.HanakoHandEntity;
/*      */ import net.mcreator.jujutsucraft.entity.HanamiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.HanyuEntity;
/*      */ import net.mcreator.jujutsucraft.entity.HazenokiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.HigurumaHiromiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.HoshiKiraraEntity;
/*      */ import net.mcreator.jujutsucraft.entity.HumanCarEntity;
/*      */ import net.mcreator.jujutsucraft.entity.IceSpear2Entity;
/*      */ import net.mcreator.jujutsucraft.entity.IceSpearEntity;
/*      */ import net.mcreator.jujutsucraft.entity.InoTakumaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.InumakiTogeEntity;
/*      */ import net.mcreator.jujutsucraft.entity.IshigoriRyuEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ItadoriYujiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ItadoriYujiShibuyaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ItadoriYujiShinjukuEntity;
/*      */ import net.mcreator.jujutsucraft.entity.JogoAshEntity;
/*      */ import net.mcreator.jujutsucraft.entity.JogoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.JogoHeadEntity;
/*      */ import net.mcreator.jujutsucraft.entity.JudgemanEntity;
/*      */ import net.mcreator.jujutsucraft.entity.JujutsuSorcererEntity;
/*      */ import net.mcreator.jujutsucraft.entity.KaichiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.KamoNoritoshiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.KashimoHajimeEntity;
/*      */ import net.mcreator.jujutsucraft.entity.KechizuEntity;
/*      */ import net.mcreator.jujutsucraft.entity.KenjakuEntity;
/*      */ import net.mcreator.jujutsucraft.entity.Killer1Entity;
/*      */ import net.mcreator.jujutsucraft.entity.KukuruEntity;
/*      */ import net.mcreator.jujutsucraft.entity.KumiyaJuzoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.KurusuHanaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.KusakabeAtsuyaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.LarueEntity;
/*      */ import net.mcreator.jujutsucraft.entity.LiquidMetalEntity;
/*      */ import net.mcreator.jujutsucraft.entity.MahitoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.MahoragaDogEntity;
/*      */ import net.mcreator.jujutsucraft.entity.MahoragaFrogEntity;
/*      */ import net.mcreator.jujutsucraft.entity.MaxElephantEntity;
/*      */ import net.mcreator.jujutsucraft.entity.MechamaruEntity;
/*      */ import net.mcreator.jujutsucraft.entity.MeiMeiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.MergedBeastAgitoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.MeteorEntity;
/*      */ import net.mcreator.jujutsucraft.entity.MiguelDancerEntity;
/*      */ import net.mcreator.jujutsucraft.entity.MiguelEntity;
/*      */ import net.mcreator.jujutsucraft.entity.MimikoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.MiwaKasumiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.MiyoRokujushiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.MoonDregsEntity;
/*      */ import net.mcreator.jujutsucraft.entity.NanakoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.NanamiKentoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.NeedleEntity;
/*      */ import net.mcreator.jujutsucraft.entity.NegiToshihisaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.NishimiyaMomoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.NobaraKugisakiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.NueEntity;
/*      */ import net.mcreator.jujutsucraft.entity.OgamiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.OkkotsuYutaCullingGameEntity;
/*      */ import net.mcreator.jujutsucraft.entity.OkkotsuYutaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.OrcasanEntity;
/*      */ import net.mcreator.jujutsucraft.entity.PalmTreeEntity;
/*      */ import net.mcreator.jujutsucraft.entity.PandaNormalEntity;
/*      */ import net.mcreator.jujutsucraft.entity.PiercingOxEntity;
/*      */ import net.mcreator.jujutsucraft.entity.PolymorphicSoulIsomerEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ProjectileSlashEntity;
/*      */ import net.mcreator.jujutsucraft.entity.PureLoveCannonEntity;
/*      */ import net.mcreator.jujutsucraft.entity.PurpleEntity;
/*      */ import net.mcreator.jujutsucraft.entity.QEntity;
/*      */ import net.mcreator.jujutsucraft.entity.RabbitEscapeEntity;
/*      */ import net.mcreator.jujutsucraft.entity.RedEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ReggieStarEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ResonanceEntity;
/*      */ import net.mcreator.jujutsucraft.entity.Rika2Entity;
/*      */ import net.mcreator.jujutsucraft.entity.RikaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.RockFragmentEntity;
/*      */ import net.mcreator.jujutsucraft.entity.RoundDeerEntity;
/*      */ import net.mcreator.jujutsucraft.entity.RozetsuEntity;
/*      */ import net.mcreator.jujutsucraft.entity.RozetsuShikigamiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.RozetsuShikigamiVessel2Entity;
/*      */ import net.mcreator.jujutsucraft.entity.RozetsuShikigamiVesselEntity;
/*      */ import net.mcreator.jujutsucraft.entity.RyuEntity;
/*      */ import net.mcreator.jujutsucraft.entity.SeaSerpentEntity;
/*      */ import net.mcreator.jujutsucraft.entity.SeaSerpentMiniEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ShigemoHarutaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ShikigamiHeterocephalusGlaberEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ShikigamiPterosaurEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ShikigamiRikaDhruvEntity;
/*      */ import net.mcreator.jujutsucraft.entity.SlicingExorcismEntity;
/*      */ import net.mcreator.jujutsucraft.entity.SlotEntity;
/*      */ import net.mcreator.jujutsucraft.entity.SoccerPlayerEntity;
/*      */ import net.mcreator.jujutsucraft.entity.StevensonScreenEntity;
/*      */ import net.mcreator.jujutsucraft.entity.SudaManamiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.SukunaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.SukunaFushiguroEntity;
/*      */ import net.mcreator.jujutsucraft.entity.SukunaPerfectEntity;
/*      */ import net.mcreator.jujutsucraft.entity.TakabaFumihikoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.TakadaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ThrowingItemEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ThunderImpactEntity;
/*      */ import net.mcreator.jujutsucraft.entity.TicketGateEntity;
/*      */ import net.mcreator.jujutsucraft.entity.TigerFuneralEntity;
/*      */ import net.mcreator.jujutsucraft.entity.Toad2Entity;
/*      */ import net.mcreator.jujutsucraft.entity.ToadEntity;
/*      */ import net.mcreator.jujutsucraft.entity.TodoAoiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.TransfiguredHumanEntity;
/*      */ import net.mcreator.jujutsucraft.entity.TruckEntity;
/*      */ import net.mcreator.jujutsucraft.entity.TrueSphereEntity;
/*      */ import net.mcreator.jujutsucraft.entity.TsukumoYukiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.UraumeEntity;
/*      */ import net.mcreator.jujutsucraft.entity.UroTakakoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.UzumakiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.WoodenBall1Entity;
/*      */ import net.mcreator.jujutsucraft.entity.WoodenSpear1Entity;
/*      */ import net.mcreator.jujutsucraft.entity.WoodenSpear2Entity;
/*      */ import net.mcreator.jujutsucraft.entity.YagaMasamichiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.YorozuEntity;
/*      */ import net.mcreator.jujutsucraft.entity.YoshinoJunpeiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ZeninChojuroEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ZeninJinichiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ZeninMakiCullingGameEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ZeninMakiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ZeninNaobitoEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ZeninNaoyaCursedSpiritEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ZeninNaoyaEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ZeninNobuakiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ZeninOgiEntity;
/*      */ import net.mcreator.jujutsucraft.entity.ZeninRantaEntity;
/*      */ import net.minecraft.world.entity.EntityType;
/*      */ import net.minecraft.world.entity.MobCategory;
/*      */ import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
/*      */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*      */ import net.minecraftforge.fml.common.Mod;
/*      */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*      */ import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
/*      */ import net.minecraftforge.registries.DeferredRegister;
/*      */ import net.minecraftforge.registries.ForgeRegistries;
/*      */ import net.minecraftforge.registries.RegistryObject;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
/*      */ public class JujutsucraftModEntities
/*      */ {
/*  330 */   public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "jujutsucraft");
/*  331 */   public static final RegistryObject<EntityType<FlameArrowEntity>> FLAME_ARROW = register("flame_arrow", EntityType.Builder.m_20704_(FlameArrowEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
/*  332 */       .setUpdateInterval(3).setCustomClientFactory(FlameArrowEntity::new).m_20719_().m_20699_(0.8F, 0.5F));
/*  333 */   public static final RegistryObject<EntityType<EntityMalevolentShrineEntity>> ENTITY_MALEVOLENT_SHRINE = register("entity_malevolent_shrine", 
/*  334 */       EntityType.Builder.m_20704_(EntityMalevolentShrineEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  335 */       .setCustomClientFactory(EntityMalevolentShrineEntity::new).m_20719_().m_20699_(8.0F, 6.0F));
/*  336 */   public static final RegistryObject<EntityType<EntitySkullEntity>> ENTITY_SKULL = register("entity_skull", EntityType.Builder.m_20704_(EntitySkullEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  337 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntitySkullEntity::new).m_20719_().m_20699_(1.2F, 1.0F));
/*  338 */   public static final RegistryObject<EntityType<CursedSpiritGrade31Entity>> CURSED_SPIRIT_GRADE_31 = register("cursed_spirit_grade_31", 
/*  339 */       EntityType.Builder.m_20704_(CursedSpiritGrade31Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade31Entity::new)
/*      */       
/*  341 */       .m_20699_(1.5F, 2.2F));
/*  342 */   public static final RegistryObject<EntityType<CursedSpiritGrade32Entity>> CURSED_SPIRIT_GRADE_32 = register("cursed_spirit_grade_32", 
/*  343 */       EntityType.Builder.m_20704_(CursedSpiritGrade32Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade32Entity::new)
/*      */       
/*  345 */       .m_20699_(0.8F, 2.6F));
/*  346 */   public static final RegistryObject<EntityType<CursedSpiritGrade33Entity>> CURSED_SPIRIT_GRADE_33 = register("cursed_spirit_grade_33", 
/*  347 */       EntityType.Builder.m_20704_(CursedSpiritGrade33Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade33Entity::new)
/*      */       
/*  349 */       .m_20699_(0.8F, 1.2F));
/*  350 */   public static final RegistryObject<EntityType<JogoHeadEntity>> JOGO_HEAD = register("jogo_head", 
/*  351 */       EntityType.Builder.m_20704_(JogoHeadEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(JogoHeadEntity::new).m_20719_().m_20699_(0.5F, 0.5F));
/*  352 */   public static final RegistryObject<EntityType<SoccerPlayerEntity>> SOCCER_PLAYER = register("soccer_player", 
/*  353 */       EntityType.Builder.m_20704_(SoccerPlayerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SoccerPlayerEntity::new)
/*      */       
/*  355 */       .m_20699_(0.6F, 1.8F));
/*  356 */   public static final RegistryObject<EntityType<JogoAshEntity>> JOGO_ASH = register("jogo_ash", 
/*  357 */       EntityType.Builder.m_20704_(JogoAshEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(JogoAshEntity::new)
/*      */       
/*  359 */       .m_20699_(0.6F, 1.8F));
/*  360 */   public static final RegistryObject<EntityType<Gravestone1Entity>> GRAVESTONE_1 = register("gravestone_1", EntityType.Builder.m_20704_(Gravestone1Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  361 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(Gravestone1Entity::new).m_20719_().m_20699_(0.5F, 1.2F));
/*  362 */   public static final RegistryObject<EntityType<Gravestone2Entity>> GRAVESTONE_2 = register("gravestone_2", EntityType.Builder.m_20704_(Gravestone2Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  363 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(Gravestone2Entity::new).m_20719_().m_20699_(0.5F, 1.5F));
/*  364 */   public static final RegistryObject<EntityType<EntityBlackFlashEntity>> ENTITY_BLACK_FLASH = register("entity_black_flash", EntityType.Builder.m_20704_(EntityBlackFlashEntity::new, MobCategory.MONSTER)
/*  365 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityBlackFlashEntity::new).m_20719_().m_20699_(0.1F, 0.1F));
/*  366 */   public static final RegistryObject<EntityType<StevensonScreenEntity>> STEVENSON_SCREEN = register("stevenson_screen", 
/*  367 */       EntityType.Builder.m_20704_(StevensonScreenEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(StevensonScreenEntity::new)
/*      */       
/*  369 */       .m_20699_(1.0F, 2.2F));
/*  370 */   public static final RegistryObject<EntityType<PureLoveCannonEntity>> PURE_LOVE_CANNON = register("pure_love_cannon", EntityType.Builder.m_20704_(PureLoveCannonEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  371 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(PureLoveCannonEntity::new).m_20719_().m_20699_(0.2F, 0.2F));
/*  372 */   public static final RegistryObject<EntityType<DivineDogWhiteEntity>> DIVINE_DOG_WHITE = register("divine_dog_white", 
/*  373 */       EntityType.Builder.m_20704_(DivineDogWhiteEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DivineDogWhiteEntity::new)
/*      */       
/*  375 */       .m_20699_(0.9F, 0.9F));
/*  376 */   public static final RegistryObject<EntityType<DivineDogBlackEntity>> DIVINE_DOG_BLACK = register("divine_dog_black", 
/*  377 */       EntityType.Builder.m_20704_(DivineDogBlackEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DivineDogBlackEntity::new)
/*      */       
/*  379 */       .m_20699_(0.9F, 0.9F));
/*  380 */   public static final RegistryObject<EntityType<GreatSerpentEntity>> GREAT_SERPENT = register("great_serpent", 
/*  381 */       EntityType.Builder.m_20704_(GreatSerpentEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(GreatSerpentEntity::new)
/*      */       
/*  383 */       .m_20699_(1.0F, 8.0F));
/*  384 */   public static final RegistryObject<EntityType<MaxElephantEntity>> MAX_ELEPHANT = register("max_elephant", 
/*  385 */       EntityType.Builder.m_20704_(MaxElephantEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MaxElephantEntity::new)
/*      */       
/*  387 */       .m_20699_(3.5F, 3.5F));
/*  388 */   public static final RegistryObject<EntityType<MahoragaDogEntity>> MAHORAGA_DOG = register("mahoraga_dog", EntityType.Builder.m_20704_(MahoragaDogEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  389 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MahoragaDogEntity::new).m_20719_().m_20699_(0.8F, 0.8F));
/*  390 */   public static final RegistryObject<EntityType<MahoragaFrogEntity>> MAHORAGA_FROG = register("mahoraga_frog", EntityType.Builder.m_20704_(MahoragaFrogEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  391 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MahoragaFrogEntity::new).m_20719_().m_20699_(0.8F, 0.8F));
/*  392 */   public static final RegistryObject<EntityType<RabbitEscapeEntity>> RABBIT_ESCAPE = register("rabbit_escape", 
/*  393 */       EntityType.Builder.m_20704_(RabbitEscapeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RabbitEscapeEntity::new)
/*      */       
/*  395 */       .m_20699_(0.5F, 0.8F));
/*  396 */   public static final RegistryObject<EntityType<CursedSpiritGrade34Entity>> CURSED_SPIRIT_GRADE_34 = register("cursed_spirit_grade_34", 
/*  397 */       EntityType.Builder.m_20704_(CursedSpiritGrade34Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade34Entity::new)
/*      */       
/*  399 */       .m_20699_(0.6F, 1.5F));
/*  400 */   public static final RegistryObject<EntityType<CursedSpiritGrade35Entity>> CURSED_SPIRIT_GRADE_35 = register("cursed_spirit_grade_35", 
/*  401 */       EntityType.Builder.m_20704_(CursedSpiritGrade35Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade35Entity::new)
/*      */       
/*  403 */       .m_20699_(3.0F, 5.0F));
/*  404 */   public static final RegistryObject<EntityType<RedEntity>> RED = register("red", 
/*  405 */       EntityType.Builder.m_20704_(RedEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RedEntity::new).m_20719_().m_20699_(0.2F, 0.2F));
/*  406 */   public static final RegistryObject<EntityType<BlueEntity>> BLUE = register("blue", 
/*  407 */       EntityType.Builder.m_20704_(BlueEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(BlueEntity::new).m_20719_().m_20699_(0.2F, 0.2F));
/*  408 */   public static final RegistryObject<EntityType<PurpleEntity>> PURPLE = register("purple", 
/*  409 */       EntityType.Builder.m_20704_(PurpleEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(PurpleEntity::new).m_20719_().m_20699_(0.2F, 0.2F));
/*  410 */   public static final RegistryObject<EntityType<PalmTreeEntity>> PALM_TREE = register("palm_tree", 
/*  411 */       EntityType.Builder.m_20704_(PalmTreeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(PalmTreeEntity::new)
/*      */       
/*  413 */       .m_20699_(0.6F, 8.0F));
/*  414 */   public static final RegistryObject<EntityType<CursedSpiritGrade36Entity>> CURSED_SPIRIT_GRADE_36 = register("cursed_spirit_grade_36", 
/*  415 */       EntityType.Builder.m_20704_(CursedSpiritGrade36Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade36Entity::new)
/*      */       
/*  417 */       .m_20699_(1.0F, 3.5F));
/*  418 */   public static final RegistryObject<EntityType<FrameEntity>> FRAME = register("frame", 
/*  419 */       EntityType.Builder.m_20704_(FrameEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(FrameEntity::new).m_20719_().m_20699_(1.0F, 2.0F));
/*  420 */   public static final RegistryObject<EntityType<KechizuEntity>> KECHIZU = register("kechizu", 
/*  421 */       EntityType.Builder.m_20704_(KechizuEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(KechizuEntity::new)
/*      */       
/*  423 */       .m_20699_(1.0F, 1.8F));
/*  424 */   public static final RegistryObject<EntityType<SlicingExorcismEntity>> SLICING_EXORCISM = register("slicing_exorcism", EntityType.Builder.m_20704_(SlicingExorcismEntity::new, MobCategory.MONSTER)
/*  425 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SlicingExorcismEntity::new).m_20719_().m_20699_(0.6F, 0.2F));
/*  426 */   public static final RegistryObject<EntityType<BloodBallEntity>> BLOOD_BALL = register("blood_ball", EntityType.Builder.m_20704_(BloodBallEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
/*  427 */       .setUpdateInterval(3).setCustomClientFactory(BloodBallEntity::new).m_20719_().m_20699_(0.2F, 0.2F));
/*  428 */   public static final RegistryObject<EntityType<FistEntity>> FIST = register("fist", 
/*  429 */       EntityType.Builder.m_20704_(FistEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(FistEntity::new)
/*      */       
/*  431 */       .m_20699_(2.0F, 2.0F));
/*  432 */   public static final RegistryObject<EntityType<CursedSpiritGrade37Entity>> CURSED_SPIRIT_GRADE_37 = register("cursed_spirit_grade_37", 
/*  433 */       EntityType.Builder.m_20704_(CursedSpiritGrade37Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade37Entity::new)
/*      */       
/*  435 */       .m_20699_(0.8F, 0.5F));
/*  436 */   public static final RegistryObject<EntityType<CrowEntity>> CROW = register("crow", 
/*  437 */       EntityType.Builder.m_20704_(CrowEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CrowEntity::new)
/*      */       
/*  439 */       .m_20699_(0.5F, 0.5F));
/*  440 */   public static final RegistryObject<EntityType<DomainExpansionEntityEntity>> DOMAIN_EXPANSION_ENTITY = register("domain_expansion_entity", EntityType.Builder.m_20704_(DomainExpansionEntityEntity::new, MobCategory.MONSTER)
/*  441 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(128).setUpdateInterval(3).setCustomClientFactory(DomainExpansionEntityEntity::new).m_20719_().m_20699_(1.0F, 1.0F));
/*  442 */   public static final RegistryObject<EntityType<CursedSpiritGrade311Entity>> CURSED_SPIRIT_GRADE_311 = register("cursed_spirit_grade_311", 
/*  443 */       EntityType.Builder.m_20704_(CursedSpiritGrade311Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  444 */       .setCustomClientFactory(CursedSpiritGrade311Entity::new)
/*      */       
/*  446 */       .m_20699_(1.5F, 1.2F));
/*  447 */   public static final RegistryObject<EntityType<CursedSpiritGrade38Entity>> CURSED_SPIRIT_GRADE_38 = register("cursed_spirit_grade_38", 
/*  448 */       EntityType.Builder.m_20704_(CursedSpiritGrade38Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade38Entity::new)
/*      */       
/*  450 */       .m_20699_(1.0F, 1.2F));
/*  451 */   public static final RegistryObject<EntityType<CursedSpiritGrade39Entity>> CURSED_SPIRIT_GRADE_39 = register("cursed_spirit_grade_39", EntityType.Builder.m_20704_(CursedSpiritGrade39Entity::new, MobCategory.MONSTER)
/*  452 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade39Entity::new).m_20719_().m_20699_(0.6F, 1.8F));
/*  453 */   public static final RegistryObject<EntityType<CursedSpiritGrade310Entity>> CURSED_SPIRIT_GRADE_310 = register("cursed_spirit_grade_310", 
/*  454 */       EntityType.Builder.m_20704_(CursedSpiritGrade310Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  455 */       .setCustomClientFactory(CursedSpiritGrade310Entity::new)
/*      */       
/*  457 */       .m_20699_(1.2F, 1.2F));
/*  458 */   public static final RegistryObject<EntityType<RockFragmentEntity>> ROCK_FRAGMENT = register("rock_fragment", 
/*  459 */       EntityType.Builder.m_20704_(RockFragmentEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RockFragmentEntity::new)
/*      */       
/*  461 */       .m_20699_(1.3F, 1.3F));
/*  462 */   public static final RegistryObject<EntityType<Toad2Entity>> TOAD_2 = register("toad_2", 
/*  463 */       EntityType.Builder.m_20704_(Toad2Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(Toad2Entity::new)
/*      */       
/*  465 */       .m_20699_(2.0F, 1.2F));
/*  466 */   public static final RegistryObject<EntityType<WoodenSpear1Entity>> WOODEN_SPEAR_1 = register("wooden_spear_1", 
/*  467 */       EntityType.Builder.m_20704_(WoodenSpear1Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(WoodenSpear1Entity::new)
/*      */       
/*  469 */       .m_20699_(2.0F, 2.0F));
/*  470 */   public static final RegistryObject<EntityType<EntityHandsEntity>> ENTITY_HANDS = register("entity_hands", EntityType.Builder.m_20704_(EntityHandsEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  471 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityHandsEntity::new).m_20719_().m_20699_(4.0F, 8.0F));
/*  472 */   public static final RegistryObject<EntityType<ThunderImpactEntity>> THUNDER_IMPACT = register("thunder_impact", EntityType.Builder.m_20704_(ThunderImpactEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  473 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ThunderImpactEntity::new).m_20719_().m_20699_(0.6F, 1.8F));
/*  474 */   public static final RegistryObject<EntityType<EntityWaterEntity>> ENTITY_WATER = register("entity_water", EntityType.Builder.m_20704_(EntityWaterEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  475 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityWaterEntity::new).m_20719_().m_20699_(0.9F, 0.9F));
/*  476 */   public static final RegistryObject<EntityType<PiercingOxEntity>> PIERCING_OX = register("piercing_ox", 
/*  477 */       EntityType.Builder.m_20704_(PiercingOxEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(PiercingOxEntity::new)
/*      */       
/*  479 */       .m_20699_(2.0F, 2.0F));
/*  480 */   public static final RegistryObject<EntityType<RoundDeerEntity>> ROUND_DEER = register("round_deer", 
/*  481 */       EntityType.Builder.m_20704_(RoundDeerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RoundDeerEntity::new)
/*      */       
/*  483 */       .m_20699_(1.8F, 3.0F));
/*  484 */   public static final RegistryObject<EntityType<UzumakiEntity>> UZUMAKI = register("uzumaki", 
/*  485 */       EntityType.Builder.m_20704_(UzumakiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(UzumakiEntity::new).m_20719_().m_20699_(3.0F, 3.0F));
/*  486 */   public static final RegistryObject<EntityType<CursedSpiritGrade312Entity>> CURSED_SPIRIT_GRADE_312 = register("cursed_spirit_grade_312", 
/*  487 */       EntityType.Builder.m_20704_(CursedSpiritGrade312Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  488 */       .setCustomClientFactory(CursedSpiritGrade312Entity::new)
/*      */       
/*  490 */       .m_20699_(1.9F, 3.6F));
/*  491 */   public static final RegistryObject<EntityType<CursedSpiritGrade23Entity>> CURSED_SPIRIT_GRADE_23 = register("cursed_spirit_grade_23", 
/*  492 */       EntityType.Builder.m_20704_(CursedSpiritGrade23Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade23Entity::new)
/*      */       
/*  494 */       .m_20699_(2.5F, 2.5F));
/*  495 */   public static final RegistryObject<EntityType<EntityTimeCellMoonPalaceEntity>> ENTITY_TIME_CELL_MOON_PALACE = register("entity_time_cell_moon_palace", 
/*  496 */       EntityType.Builder.m_20704_(EntityTimeCellMoonPalaceEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  497 */       .setCustomClientFactory(EntityTimeCellMoonPalaceEntity::new).m_20719_().m_20699_(8.0F, 5.0F));
/*  498 */   public static final RegistryObject<EntityType<CursedSpiritGrade13Entity>> CURSED_SPIRIT_GRADE_13 = register("cursed_spirit_grade_13", 
/*  499 */       EntityType.Builder.m_20704_(CursedSpiritGrade13Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade13Entity::new)
/*      */       
/*  501 */       .m_20699_(4.0F, 2.5F));
/*  502 */   public static final RegistryObject<EntityType<EntityWater2Entity>> ENTITY_WATER_2 = register("entity_water_2", EntityType.Builder.m_20704_(EntityWater2Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  503 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityWater2Entity::new).m_20719_().m_20699_(0.2F, 0.2F));
/*  504 */   public static final RegistryObject<EntityType<SeaSerpentMiniEntity>> SEA_SERPENT_MINI = register("sea_serpent_mini", 
/*  505 */       EntityType.Builder.m_20704_(SeaSerpentMiniEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SeaSerpentMiniEntity::new)
/*      */       
/*  507 */       .m_20699_(1.0F, 1.0F));
/*  508 */   public static final RegistryObject<EntityType<GarudaEntity>> GARUDA = register("garuda", 
/*  509 */       EntityType.Builder.m_20704_(GarudaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(GarudaEntity::new)
/*      */       
/*  511 */       .m_20699_(1.5F, 1.8F));
/*  512 */   public static final RegistryObject<EntityType<GarudaBallEntity>> GARUDA_BALL = register("garuda_ball", 
/*  513 */       EntityType.Builder.m_20704_(GarudaBallEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(GarudaBallEntity::new)
/*      */       
/*  515 */       .m_20699_(1.2F, 1.2F));
/*  516 */   public static final RegistryObject<EntityType<FootEntity>> FOOT = register("foot", 
/*  517 */       EntityType.Builder.m_20704_(FootEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(FootEntity::new)
/*      */       
/*  519 */       .m_20699_(2.0F, 2.0F));
/*  520 */   public static final RegistryObject<EntityType<EnergyBallWhiteEntity>> ENERGY_BALL_WHITE = register("energy_ball_white", EntityType.Builder.m_20704_(EnergyBallWhiteEntity::new, MobCategory.MONSTER)
/*  521 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EnergyBallWhiteEntity::new).m_20719_().m_20699_(0.6F, 0.6F));
/*  522 */   public static final RegistryObject<EntityType<EntityItemEntity>> ENTITY_ITEM = register("entity_item", EntityType.Builder.m_20704_(EntityItemEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
/*  523 */       .setUpdateInterval(3).setCustomClientFactory(EntityItemEntity::new).m_20719_().m_20699_(0.7F, 2.4F));
/*  524 */   public static final RegistryObject<EntityType<EntityMahitoHand3Entity>> ENTITY_MAHITO_HAND_3 = register("entity_mahito_hand_3", 
/*  525 */       EntityType.Builder.m_20704_(EntityMahitoHand3Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityMahitoHand3Entity::new)
/*      */       
/*  527 */       .m_20699_(3.0F, 2.0F));
/*  528 */   public static final RegistryObject<EntityType<BodyRepelEntity>> BODY_REPEL = register("body_repel", 
/*  529 */       EntityType.Builder.m_20704_(BodyRepelEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(BodyRepelEntity::new)
/*      */       
/*  531 */       .m_20699_(1.8F, 1.6F));
/*  532 */   public static final RegistryObject<EntityType<HumanCarEntity>> HUMAN_CAR = register("human_car", 
/*  533 */       EntityType.Builder.m_20704_(HumanCarEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(HumanCarEntity::new)
/*      */       
/*  535 */       .m_20699_(1.5F, 1.5F));
/*  536 */   public static final RegistryObject<EntityType<BulletFlameProjectileEntity>> BULLET_FLAME_PROJECTILE = register("bullet_flame_projectile", EntityType.Builder.m_20704_(BulletFlameProjectileEntity::new, MobCategory.MISC)
/*  537 */       .setCustomClientFactory(BulletFlameProjectileEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).m_20699_(0.5F, 0.5F));
/*  538 */   public static final RegistryObject<EntityType<BulletBloodProjectileEntity>> BULLET_BLOOD_PROJECTILE = register("bullet_blood_projectile", EntityType.Builder.m_20704_(BulletBloodProjectileEntity::new, MobCategory.MISC)
/*  539 */       .setCustomClientFactory(BulletBloodProjectileEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).m_20699_(0.5F, 0.5F));
/*  540 */   public static final RegistryObject<EntityType<BulletSkeletonProjectileEntity>> BULLET_SKELETON_PROJECTILE = register("bullet_skeleton_projectile", 
/*  541 */       EntityType.Builder.m_20704_(BulletSkeletonProjectileEntity::new, MobCategory.MISC).setCustomClientFactory(BulletSkeletonProjectileEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
/*  542 */       .setUpdateInterval(1).m_20699_(0.5F, 0.5F));
/*  543 */   public static final RegistryObject<EntityType<BulletCursePowerProjectileEntity>> BULLET_CURSE_POWER_PROJECTILE = register("bullet_curse_power_projectile", 
/*  544 */       EntityType.Builder.m_20704_(BulletCursePowerProjectileEntity::new, MobCategory.MISC).setCustomClientFactory(BulletCursePowerProjectileEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
/*  545 */       .setUpdateInterval(1).m_20699_(0.5F, 0.5F));
/*  546 */   public static final RegistryObject<EntityType<BulletCannonProjectileEntity>> BULLET_CANNON_PROJECTILE = register("bullet_cannon_projectile", EntityType.Builder.m_20704_(BulletCannonProjectileEntity::new, MobCategory.MISC)
/*  547 */       .setCustomClientFactory(BulletCannonProjectileEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).m_20699_(0.5F, 0.5F));
/*  548 */   public static final RegistryObject<EntityType<BulletHumanProjectileEntity>> BULLET_HUMAN_PROJECTILE = register("bullet_human_projectile", EntityType.Builder.m_20704_(BulletHumanProjectileEntity::new, MobCategory.MISC)
/*  549 */       .setCustomClientFactory(BulletHumanProjectileEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).m_20699_(0.5F, 0.5F));
/*  550 */   public static final RegistryObject<EntityType<EntityJupiterEntity>> ENTITY_JUPITER = register("entity_jupiter", EntityType.Builder.m_20704_(EntityJupiterEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  551 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityJupiterEntity::new).m_20719_().m_20699_(0.2F, 0.2F));
/*  552 */   public static final RegistryObject<EntityType<EntityClockEntity>> ENTITY_CLOCK = register("entity_clock", EntityType.Builder.m_20704_(EntityClockEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  553 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityClockEntity::new).m_20719_().m_20699_(16.0F, 0.2F));
/*  554 */   public static final RegistryObject<EntityType<EntitySandStoneEntity>> ENTITY_SAND_STONE = register("entity_sand_stone", EntityType.Builder.m_20704_(EntitySandStoneEntity::new, MobCategory.MONSTER)
/*  555 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntitySandStoneEntity::new).m_20719_().m_20699_(1.3F, 1.3F));
/*  556 */   public static final RegistryObject<EntityType<EntityWombProfusionEntity>> ENTITY_WOMB_PROFUSION = register("entity_womb_profusion", EntityType.Builder.m_20704_(EntityWombProfusionEntity::new, MobCategory.MONSTER)
/*  557 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityWombProfusionEntity::new).m_20719_().m_20699_(1.6F, 8.0F));
/*  558 */   public static final RegistryObject<EntityType<CursedSpiritGrade24Entity>> CURSED_SPIRIT_GRADE_24 = register("cursed_spirit_grade_24", 
/*  559 */       EntityType.Builder.m_20704_(CursedSpiritGrade24Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade24Entity::new)
/*      */       
/*  561 */       .m_20699_(0.8F, 2.2F));
/*  562 */   public static final RegistryObject<EntityType<CursedSpiritGrade14Entity>> CURSED_SPIRIT_GRADE_14 = register("cursed_spirit_grade_14", 
/*  563 */       EntityType.Builder.m_20704_(CursedSpiritGrade14Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade14Entity::new)
/*      */       
/*  565 */       .m_20699_(0.7F, 1.0F));
/*  566 */   public static final RegistryObject<EntityType<CockroachesEntity>> COCKROACHES = register("cockroaches", 
/*  567 */       EntityType.Builder.m_20704_(CockroachesEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CockroachesEntity::new)
/*      */       
/*  569 */       .m_20699_(0.6F, 0.6F));
/*  570 */   public static final RegistryObject<EntityType<Killer1Entity>> KILLER_1 = register("killer_1", 
/*  571 */       EntityType.Builder.m_20704_(Killer1Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(Killer1Entity::new)
/*      */       
/*  573 */       .m_20699_(0.6F, 1.8F));
/*  574 */   public static final RegistryObject<EntityType<EntityProjectionSorceryEntity>> ENTITY_PROJECTION_SORCERY = register("entity_projection_sorcery", 
/*  575 */       EntityType.Builder.m_20704_(EntityProjectionSorceryEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  576 */       .setCustomClientFactory(EntityProjectionSorceryEntity::new).m_20719_().m_20699_(0.6F, 1.8F));
/*  577 */   public static final RegistryObject<EntityType<SeaSerpentEntity>> SEA_SERPENT = register("sea_serpent", 
/*  578 */       EntityType.Builder.m_20704_(SeaSerpentEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SeaSerpentEntity::new)
/*      */       
/*  580 */       .m_20699_(1.0F, 1.5F));
/*  581 */   public static final RegistryObject<EntityType<EmberInsectEntity>> EMBER_INSECT = register("ember_insect", EntityType.Builder.m_20704_(EmberInsectEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  582 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EmberInsectEntity::new).m_20719_().m_20699_(0.5F, 0.6F));
/*  583 */   public static final RegistryObject<EntityType<JogoEntity>> JOGO = register("jogo", 
/*  584 */       EntityType.Builder.m_20704_(JogoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(JogoEntity::new).m_20719_().m_20699_(0.6F, 1.8F));
/*  585 */   public static final RegistryObject<EntityType<BulletSkullEntity>> BULLET_SKULL = register("bullet_skull", EntityType.Builder.m_20704_(BulletSkullEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  586 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(BulletSkullEntity::new).m_20719_().m_20699_(1.0F, 1.0F));
/*  587 */   public static final RegistryObject<EntityType<CursedSpiritGrade15Entity>> CURSED_SPIRIT_GRADE_15 = register("cursed_spirit_grade_15", 
/*  588 */       EntityType.Builder.m_20704_(CursedSpiritGrade15Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade15Entity::new)
/*      */       
/*  590 */       .m_20699_(1.6F, 4.0F));
/*  591 */   public static final RegistryObject<EntityType<CursedSpiritGrade22Entity>> CURSED_SPIRIT_GRADE_22 = register("cursed_spirit_grade_22", 
/*  592 */       EntityType.Builder.m_20704_(CursedSpiritGrade22Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade22Entity::new)
/*      */       
/*  594 */       .m_20699_(0.8F, 2.3F));
/*  595 */   public static final RegistryObject<EntityType<TakadaEntity>> TAKADA = register("takada", 
/*  596 */       EntityType.Builder.m_20704_(TakadaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(TakadaEntity::new)
/*      */       
/*  598 */       .m_20699_(0.6F, 1.8F));
/*  599 */   public static final RegistryObject<EntityType<IceSpearEntity>> ICE_SPEAR = register("ice_spear", 
/*  600 */       EntityType.Builder.m_20704_(IceSpearEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(IceSpearEntity::new)
/*      */       
/*  602 */       .m_20699_(0.625F, 0.625F));
/*  603 */   public static final RegistryObject<EntityType<IceSpear2Entity>> ICE_SPEAR_2 = register("ice_spear_2", 
/*  604 */       EntityType.Builder.m_20704_(IceSpear2Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(IceSpear2Entity::new)
/*      */       
/*  606 */       .m_20699_(2.5F, 2.5F));
/*  607 */   public static final RegistryObject<EntityType<WoodenSpear2Entity>> WOODEN_SPEAR_2 = register("wooden_spear_2", 
/*  608 */       EntityType.Builder.m_20704_(WoodenSpear2Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(WoodenSpear2Entity::new)
/*      */       
/*  610 */       .m_20699_(1.0F, 1.0F));
/*  611 */   public static final RegistryObject<EntityType<CursedSpiritGrade25Entity>> CURSED_SPIRIT_GRADE_25 = register("cursed_spirit_grade_25", 
/*  612 */       EntityType.Builder.m_20704_(CursedSpiritGrade25Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade25Entity::new)
/*      */       
/*  614 */       .m_20699_(0.8F, 3.5F));
/*  615 */   public static final RegistryObject<EntityType<CursedSpiritGrade02Entity>> CURSED_SPIRIT_GRADE_02 = register("cursed_spirit_grade_02", 
/*  616 */       EntityType.Builder.m_20704_(CursedSpiritGrade02Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade02Entity::new)
/*      */       
/*  618 */       .m_20699_(0.6F, 1.8F));
/*  619 */   public static final RegistryObject<EntityType<CursedSpiritGrade03Entity>> CURSED_SPIRIT_GRADE_03 = register("cursed_spirit_grade_03", EntityType.Builder.m_20704_(CursedSpiritGrade03Entity::new, MobCategory.MONSTER)
/*  620 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade03Entity::new).m_20719_().m_20699_(0.6F, 1.8F));
/*  621 */   public static final RegistryObject<EntityType<CursedSpiritGrade05Entity>> CURSED_SPIRIT_GRADE_05 = register("cursed_spirit_grade_05", 
/*  622 */       EntityType.Builder.m_20704_(CursedSpiritGrade05Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade05Entity::new)
/*      */       
/*  624 */       .m_20699_(1.2F, 2.6F));
/*  625 */   public static final RegistryObject<EntityType<CursedSpiritGrade16Entity>> CURSED_SPIRIT_GRADE_16 = register("cursed_spirit_grade_16", 
/*  626 */       EntityType.Builder.m_20704_(CursedSpiritGrade16Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade16Entity::new)
/*      */       
/*  628 */       .m_20699_(0.7F, 3.0F));
/*  629 */   public static final RegistryObject<EntityType<Gravestone3Entity>> GRAVESTONE_3 = register("gravestone_3", EntityType.Builder.m_20704_(Gravestone3Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  630 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(Gravestone3Entity::new).m_20719_().m_20699_(4.0F, 6.0F));
/*  631 */   public static final RegistryObject<EntityType<CoffinEntity>> COFFIN = register("coffin", 
/*  632 */       EntityType.Builder.m_20704_(CoffinEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CoffinEntity::new)
/*      */       
/*  634 */       .m_20699_(1.0F, 3.0F));
/*  635 */   public static final RegistryObject<EntityType<BathynomusGiganteusEntity>> BATHYNOMUS_GIGANTEUS = register("bathynomus_giganteus", 
/*  636 */       EntityType.Builder.m_20704_(BathynomusGiganteusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(BathynomusGiganteusEntity::new)
/*      */       
/*  638 */       .m_20699_(3.0F, 2.0F));
/*  639 */   public static final RegistryObject<EntityType<MergedBeastAgitoEntity>> MERGED_BEAST_AGITO = register("merged_beast_agito", 
/*  640 */       EntityType.Builder.m_20704_(MergedBeastAgitoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MergedBeastAgitoEntity::new)
/*      */       
/*  642 */       .m_20699_(1.0F, 3.2F));
/*  643 */   public static final RegistryObject<EntityType<EntityHeartEntity>> ENTITY_HEART = register("entity_heart", EntityType.Builder.m_20704_(EntityHeartEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  644 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityHeartEntity::new).m_20719_().m_20699_(1.0F, 1.5F));
/*  645 */   public static final RegistryObject<EntityType<EntityCockroachEggsEntity>> ENTITY_COCKROACH_EGGS = register("entity_cockroach_eggs", EntityType.Builder.m_20704_(EntityCockroachEggsEntity::new, MobCategory.MONSTER)
/*  646 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityCockroachEggsEntity::new).m_20719_().m_20699_(1.0F, 1.0F));
/*  647 */   public static final RegistryObject<EntityType<CursedSpiritGrade313Entity>> CURSED_SPIRIT_GRADE_313 = register("cursed_spirit_grade_313", 
/*  648 */       EntityType.Builder.m_20704_(CursedSpiritGrade313Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  649 */       .setCustomClientFactory(CursedSpiritGrade313Entity::new)
/*      */       
/*  651 */       .m_20699_(1.6F, 1.8F));
/*  652 */   public static final RegistryObject<EntityType<CursedSpiritGrade314Entity>> CURSED_SPIRIT_GRADE_314 = register("cursed_spirit_grade_314", 
/*  653 */       EntityType.Builder.m_20704_(CursedSpiritGrade314Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  654 */       .setCustomClientFactory(CursedSpiritGrade314Entity::new)
/*      */       
/*  656 */       .m_20699_(1.0F, 1.4F));
/*  657 */   public static final RegistryObject<EntityType<CursedSpiritGrade315Entity>> CURSED_SPIRIT_GRADE_315 = register("cursed_spirit_grade_315", 
/*  658 */       EntityType.Builder.m_20704_(CursedSpiritGrade315Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  659 */       .setCustomClientFactory(CursedSpiritGrade315Entity::new)
/*      */       
/*  661 */       .m_20699_(1.0F, 0.5F));
/*  662 */   public static final RegistryObject<EntityType<CursedSpiritGrade316Entity>> CURSED_SPIRIT_GRADE_316 = register("cursed_spirit_grade_316", 
/*  663 */       EntityType.Builder.m_20704_(CursedSpiritGrade316Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  664 */       .setCustomClientFactory(CursedSpiritGrade316Entity::new)
/*      */       
/*  666 */       .m_20699_(0.6F, 2.4F));
/*  667 */   public static final RegistryObject<EntityType<CursedSpiritGrade317Entity>> CURSED_SPIRIT_GRADE_317 = register("cursed_spirit_grade_317", 
/*  668 */       EntityType.Builder.m_20704_(CursedSpiritGrade317Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  669 */       .setCustomClientFactory(CursedSpiritGrade317Entity::new)
/*      */       
/*  671 */       .m_20699_(0.5F, 0.5F));
/*  672 */   public static final RegistryObject<EntityType<CursedSpiritGrade318Entity>> CURSED_SPIRIT_GRADE_318 = register("cursed_spirit_grade_318", 
/*  673 */       EntityType.Builder.m_20704_(CursedSpiritGrade318Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  674 */       .setCustomClientFactory(CursedSpiritGrade318Entity::new)
/*      */       
/*  676 */       .m_20699_(1.8F, 2.5F));
/*  677 */   public static final RegistryObject<EntityType<CursedSpiritGrade26Entity>> CURSED_SPIRIT_GRADE_26 = register("cursed_spirit_grade_26", 
/*  678 */       EntityType.Builder.m_20704_(CursedSpiritGrade26Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade26Entity::new)
/*      */       
/*  680 */       .m_20699_(2.0F, 4.0F));
/*  681 */   public static final RegistryObject<EntityType<CursedSpiritGrade27Entity>> CURSED_SPIRIT_GRADE_27 = register("cursed_spirit_grade_27", 
/*  682 */       EntityType.Builder.m_20704_(CursedSpiritGrade27Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade27Entity::new)
/*      */       
/*  684 */       .m_20699_(2.2F, 4.5F));
/*  685 */   public static final RegistryObject<EntityType<CursedSpiritGrade28Entity>> CURSED_SPIRIT_GRADE_28 = register("cursed_spirit_grade_28", 
/*  686 */       EntityType.Builder.m_20704_(CursedSpiritGrade28Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade28Entity::new)
/*      */       
/*  688 */       .m_20699_(3.6F, 3.6F));
/*  689 */   public static final RegistryObject<EntityType<CursedSpiritGrade29Entity>> CURSED_SPIRIT_GRADE_29 = register("cursed_spirit_grade_29", 
/*  690 */       EntityType.Builder.m_20704_(CursedSpiritGrade29Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade29Entity::new)
/*      */       
/*  692 */       .m_20699_(0.8F, 2.2F));
/*  693 */   public static final RegistryObject<EntityType<CursedSpiritGrade21Entity>> CURSED_SPIRIT_GRADE_21 = register("cursed_spirit_grade_21", 
/*  694 */       EntityType.Builder.m_20704_(CursedSpiritGrade21Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade21Entity::new)
/*      */       
/*  696 */       .m_20699_(2.4F, 2.4F));
/*  697 */   public static final RegistryObject<EntityType<EntityDoorEntity>> ENTITY_DOOR = register("entity_door", 
/*  698 */       EntityType.Builder.m_20704_(EntityDoorEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityDoorEntity::new)
/*      */       
/*  700 */       .m_20699_(2.0F, 4.0F));
/*  701 */   public static final RegistryObject<EntityType<FoxFireEntity>> FOX_FIRE = register("fox_fire", 
/*  702 */       EntityType.Builder.m_20704_(FoxFireEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(FoxFireEntity::new).m_20719_().m_20699_(1.0F, 1.0F));
/*  703 */   public static final RegistryObject<EntityType<FlameTigerEntity>> FLAME_TIGER = register("flame_tiger", 
/*  704 */       EntityType.Builder.m_20704_(FlameTigerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(FlameTigerEntity::new).m_20719_().m_20699_(3.0F, 3.0F));
/*  705 */   public static final RegistryObject<EntityType<BlackHoleEntity>> BLACK_HOLE = register("black_hole", EntityType.Builder.m_20704_(BlackHoleEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
/*  706 */       .setUpdateInterval(3).setCustomClientFactory(BlackHoleEntity::new).m_20719_().m_20699_(0.2F, 0.2F));
/*  707 */   public static final RegistryObject<EntityType<CursedSpiritGrade17Entity>> CURSED_SPIRIT_GRADE_17 = register("cursed_spirit_grade_17", 
/*  708 */       EntityType.Builder.m_20704_(CursedSpiritGrade17Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade17Entity::new)
/*      */       
/*  710 */       .m_20699_(3.4F, 4.1F));
/*  711 */   public static final RegistryObject<EntityType<CursedSpiritGrade18Entity>> CURSED_SPIRIT_GRADE_18 = register("cursed_spirit_grade_18", EntityType.Builder.m_20704_(CursedSpiritGrade18Entity::new, MobCategory.MONSTER)
/*  712 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade18Entity::new).m_20719_().m_20699_(4.8F, 4.8F));
/*  713 */   public static final RegistryObject<EntityType<EntityScissorsEntity>> ENTITY_SCISSORS = register("entity_scissors", EntityType.Builder.m_20704_(EntityScissorsEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  714 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityScissorsEntity::new).m_20719_().m_20699_(1.0F, 1.0F));
/*  715 */   public static final RegistryObject<EntityType<CursedSpiritGrade06Entity>> CURSED_SPIRIT_GRADE_06 = register("cursed_spirit_grade_06", EntityType.Builder.m_20704_(CursedSpiritGrade06Entity::new, MobCategory.MONSTER)
/*  716 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade06Entity::new).m_20719_().m_20699_(1.0F, 3.6F));
/*  717 */   public static final RegistryObject<EntityType<CursedSpiritGrade07Entity>> CURSED_SPIRIT_GRADE_07 = register("cursed_spirit_grade_07", EntityType.Builder.m_20704_(CursedSpiritGrade07Entity::new, MobCategory.MONSTER)
/*  718 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade07Entity::new).m_20719_().m_20699_(2.5F, 5.0F));
/*  719 */   public static final RegistryObject<EntityType<CursedSpiritGrade08Entity>> CURSED_SPIRIT_GRADE_08 = register("cursed_spirit_grade_08", 
/*  720 */       EntityType.Builder.m_20704_(CursedSpiritGrade08Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade08Entity::new)
/*      */       
/*  722 */       .m_20699_(1.0F, 3.6F));
/*  723 */   public static final RegistryObject<EntityType<EntityAwajiKnotEntity>> ENTITY_AWAJI_KNOT = register("entity_awaji_knot", EntityType.Builder.m_20704_(EntityAwajiKnotEntity::new, MobCategory.MONSTER)
/*  724 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityAwajiKnotEntity::new).m_20719_().m_20699_(2.0F, 2.0F));
/*  725 */   public static final RegistryObject<EntityType<Gravestone4Entity>> GRAVESTONE_4 = register("gravestone_4", EntityType.Builder.m_20704_(Gravestone4Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  726 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(Gravestone4Entity::new).m_20719_().m_20699_(0.6F, 1.8F));
/*  727 */   public static final RegistryObject<EntityType<EntityChimeraShadowGardenEntity>> ENTITY_CHIMERA_SHADOW_GARDEN = register("entity_chimera_shadow_garden", 
/*  728 */       EntityType.Builder.m_20704_(EntityChimeraShadowGardenEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  729 */       .setCustomClientFactory(EntityChimeraShadowGardenEntity::new).m_20719_().m_20699_(2.0F, 4.0F));
/*  730 */   public static final RegistryObject<EntityType<Rika2Entity>> RIKA_2 = register("rika_2", 
/*  731 */       EntityType.Builder.m_20704_(Rika2Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(Rika2Entity::new)
/*      */       
/*  733 */       .m_20699_(0.7F, 1.8F));
/*  734 */   public static final RegistryObject<EntityType<RikaEntity>> RIKA = register("rika", 
/*  735 */       EntityType.Builder.m_20704_(RikaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RikaEntity::new)
/*      */       
/*  737 */       .m_20699_(0.7F, 1.8F));
/*  738 */   public static final RegistryObject<EntityType<EntityWitnessStandEntity>> ENTITY_WITNESS_STAND = register("entity_witness_stand", EntityType.Builder.m_20704_(EntityWitnessStandEntity::new, MobCategory.MONSTER)
/*  739 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityWitnessStandEntity::new).m_20719_().m_20699_(1.0F, 1.0F));
/*  740 */   public static final RegistryObject<EntityType<WoodenBall1Entity>> WOODEN_BALL_1 = register("wooden_ball_1", 
/*  741 */       EntityType.Builder.m_20704_(WoodenBall1Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(WoodenBall1Entity::new)
/*      */       
/*  743 */       .m_20699_(0.5F, 0.5F));
/*  744 */   public static final RegistryObject<EntityType<JudgemanEntity>> JUDGEMAN = register("judgeman", 
/*  745 */       EntityType.Builder.m_20704_(JudgemanEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(JudgemanEntity::new).m_20719_().m_20699_(3.0F, 4.0F));
/*  746 */   public static final RegistryObject<EntityType<ToadEntity>> TOAD = register("toad", 
/*  747 */       EntityType.Builder.m_20704_(ToadEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ToadEntity::new)
/*      */       
/*  749 */       .m_20699_(1.5F, 2.5F));
/*  750 */   public static final RegistryObject<EntityType<TodoAoiEntity>> TODO_AOI = register("todo_aoi", 
/*  751 */       EntityType.Builder.m_20704_(TodoAoiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(TodoAoiEntity::new)
/*      */       
/*  753 */       .m_20699_(0.6F, 1.8F));
/*  754 */   public static final RegistryObject<EntityType<TruckEntity>> TRUCK = register("truck", 
/*  755 */       EntityType.Builder.m_20704_(TruckEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(TruckEntity::new)
/*      */       
/*  757 */       .m_20699_(2.3F, 2.7F));
/*  758 */   public static final RegistryObject<EntityType<EntityJacobsLadderCircleEntity>> ENTITY_JACOBS_LADDER_CIRCLE = register("entity_jacobs_ladder_circle", 
/*  759 */       EntityType.Builder.m_20704_(EntityJacobsLadderCircleEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  760 */       .setCustomClientFactory(EntityJacobsLadderCircleEntity::new).m_20719_().m_20699_(9.0F, 0.1F));
/*  761 */   public static final RegistryObject<EntityType<EntityJacobsLadderAngelEntity>> ENTITY_JACOBS_LADDER_ANGEL = register("entity_jacobs_ladder_angel", 
/*  762 */       EntityType.Builder.m_20704_(EntityJacobsLadderAngelEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  763 */       .setCustomClientFactory(EntityJacobsLadderAngelEntity::new).m_20719_().m_20699_(0.6F, 0.7F));
/*  764 */   public static final RegistryObject<EntityType<EntityTreeEntity>> ENTITY_TREE = register("entity_tree", EntityType.Builder.m_20704_(EntityTreeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
/*  765 */       .setUpdateInterval(3).setCustomClientFactory(EntityTreeEntity::new).m_20719_().m_20699_(1.0F, 3.2F));
/*  766 */   public static final RegistryObject<EntityType<EntityUnlimitedVoidEntity>> ENTITY_UNLIMITED_VOID = register("entity_unlimited_void", EntityType.Builder.m_20704_(EntityUnlimitedVoidEntity::new, MobCategory.MONSTER)
/*  767 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityUnlimitedVoidEntity::new).m_20719_().m_20699_(1.25F, 1.25F));
/*  768 */   public static final RegistryObject<EntityType<EarthenInsectTranceEntity>> EARTHEN_INSECT_TRANCE = register("earthen_insect_trance", 
/*  769 */       EntityType.Builder.m_20704_(EarthenInsectTranceEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EarthenInsectTranceEntity::new)
/*      */       
/*  771 */       .m_20699_(0.6F, 1.4F));
/*  772 */   public static final RegistryObject<EntityType<EntityTornadoEntity>> ENTITY_TORNADO = register("entity_tornado", EntityType.Builder.m_20704_(EntityTornadoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  773 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityTornadoEntity::new).m_20719_().m_20699_(1.2F, 1.2F));
/*  774 */   public static final RegistryObject<EntityType<CockroachLarvaEntity>> COCKROACH_LARVA = register("cockroach_larva", 
/*  775 */       EntityType.Builder.m_20704_(CockroachLarvaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CockroachLarvaEntity::new)
/*      */       
/*  777 */       .m_20699_(0.6F, 0.5F));
/*  778 */   public static final RegistryObject<EntityType<EntityTempleMainEntity>> ENTITY_TEMPLE_MAIN = register("entity_temple_main", EntityType.Builder.m_20704_(EntityTempleMainEntity::new, MobCategory.MONSTER)
/*  779 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityTempleMainEntity::new).m_20719_().m_20699_(5.0F, 5.0F));
/*  780 */   public static final RegistryObject<EntityType<UroTakakoEntity>> URO_TAKAKO = register("uro_takako", 
/*  781 */       EntityType.Builder.m_20704_(UroTakakoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(UroTakakoEntity::new)
/*      */       
/*  783 */       .m_20699_(0.6F, 1.8F));
/*  784 */   public static final RegistryObject<EntityType<OgamiEntity>> OGAMI = register("ogami", 
/*  785 */       EntityType.Builder.m_20704_(OgamiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(OgamiEntity::new)
/*      */       
/*  787 */       .m_20699_(0.8F, 1.4F));
/*  788 */   public static final RegistryObject<EntityType<TicketGateEntity>> TICKET_GATE = register("ticket_gate", EntityType.Builder.m_20704_(TicketGateEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
/*  789 */       .setUpdateInterval(3).setCustomClientFactory(TicketGateEntity::new).m_20719_().m_20699_(0.8F, 1.0F));
/*  790 */   public static final RegistryObject<EntityType<EntityDoorsEntity>> ENTITY_DOORS = register("entity_doors", EntityType.Builder.m_20704_(EntityDoorsEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  791 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityDoorsEntity::new).m_20719_().m_20699_(2.0F, 0.1F));
/*  792 */   public static final RegistryObject<EntityType<SlotEntity>> SLOT = register("slot", 
/*  793 */       EntityType.Builder.m_20704_(SlotEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SlotEntity::new).m_20719_().m_20699_(2.0F, 2.0F));
/*  794 */   public static final RegistryObject<EntityType<BulletBallProjectileEntity>> BULLET_BALL_PROJECTILE = register("bullet_ball_projectile", EntityType.Builder.m_20704_(BulletBallProjectileEntity::new, MobCategory.MISC)
/*  795 */       .setCustomClientFactory(BulletBallProjectileEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).m_20699_(0.5F, 0.5F));
/*  796 */   public static final RegistryObject<EntityType<MiguelDancerEntity>> MIGUEL_DANCER = register("miguel_dancer", 
/*  797 */       EntityType.Builder.m_20704_(MiguelDancerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MiguelDancerEntity::new)
/*      */       
/*  799 */       .m_20699_(0.6F, 1.8F));
/*  800 */   public static final RegistryObject<EntityType<RozetsuEntity>> ROZETSU = register("rozetsu", 
/*  801 */       EntityType.Builder.m_20704_(RozetsuEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RozetsuEntity::new)
/*      */       
/*  803 */       .m_20699_(0.6F, 1.8F));
/*  804 */   public static final RegistryObject<EntityType<ZeninChojuroEntity>> ZENIN_CHOJURO = register("zenin_chojuro", 
/*  805 */       EntityType.Builder.m_20704_(ZeninChojuroEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ZeninChojuroEntity::new)
/*      */       
/*  807 */       .m_20699_(0.6F, 1.8F));
/*  808 */   public static final RegistryObject<EntityType<EntityJinichiDomain1Entity>> ENTITY_JINICHI_DOMAIN_1 = register("entity_jinichi_domain_1", EntityType.Builder.m_20704_(EntityJinichiDomain1Entity::new, MobCategory.MONSTER)
/*  809 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityJinichiDomain1Entity::new).m_20719_().m_20699_(18.0F, 1.0F));
/*  810 */   public static final RegistryObject<EntityType<EntityJinichiDomain2Entity>> ENTITY_JINICHI_DOMAIN_2 = register("entity_jinichi_domain_2", EntityType.Builder.m_20704_(EntityJinichiDomain2Entity::new, MobCategory.MONSTER)
/*  811 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityJinichiDomain2Entity::new).m_20719_().m_20699_(2.0F, 4.0F));
/*  812 */   public static final RegistryObject<EntityType<CursedSpiritGrade319Entity>> CURSED_SPIRIT_GRADE_319 = register("cursed_spirit_grade_319", 
/*  813 */       EntityType.Builder.m_20704_(CursedSpiritGrade319Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  814 */       .setCustomClientFactory(CursedSpiritGrade319Entity::new)
/*      */       
/*  816 */       .m_20699_(0.6F, 1.0F));
/*  817 */   public static final RegistryObject<EntityType<CursedSpiritGrade210Entity>> CURSED_SPIRIT_GRADE_210 = register("cursed_spirit_grade_210", 
/*  818 */       EntityType.Builder.m_20704_(CursedSpiritGrade210Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  819 */       .setCustomClientFactory(CursedSpiritGrade210Entity::new)
/*      */       
/*  821 */       .m_20699_(1.2F, 1.2F));
/*  822 */   public static final RegistryObject<EntityType<CursedSpiritGrade211Entity>> CURSED_SPIRIT_GRADE_211 = register("cursed_spirit_grade_211", 
/*  823 */       EntityType.Builder.m_20704_(CursedSpiritGrade211Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  824 */       .setCustomClientFactory(CursedSpiritGrade211Entity::new)
/*      */       
/*  826 */       .m_20699_(0.7F, 2.4F));
/*  827 */   public static final RegistryObject<EntityType<CursedSpiritGrade212Entity>> CURSED_SPIRIT_GRADE_212 = register("cursed_spirit_grade_212", 
/*  828 */       EntityType.Builder.m_20704_(CursedSpiritGrade212Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  829 */       .setCustomClientFactory(CursedSpiritGrade212Entity::new)
/*      */       
/*  831 */       .m_20699_(1.0F, 2.7F));
/*  832 */   public static final RegistryObject<EntityType<MoonDregsEntity>> MOON_DREGS = register("moon_dregs", 
/*  833 */       EntityType.Builder.m_20704_(MoonDregsEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MoonDregsEntity::new)
/*      */       
/*  835 */       .m_20699_(1.0F, 1.6F));
/*  836 */   public static final RegistryObject<EntityType<EntityHandEntity>> ENTITY_HAND = register("entity_hand", EntityType.Builder.m_20704_(EntityHandEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
/*  837 */       .setUpdateInterval(3).setCustomClientFactory(EntityHandEntity::new).m_20719_().m_20699_(3.5F, 6.0F));
/*  838 */   public static final RegistryObject<EntityType<PandaNormalEntity>> PANDA_NORMAL = register("panda_normal", 
/*  839 */       EntityType.Builder.m_20704_(PandaNormalEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(PandaNormalEntity::new)
/*      */       
/*  841 */       .m_20699_(0.9F, 2.2F));
/*  842 */   public static final RegistryObject<EntityType<Doll1Entity>> DOLL_1 = register("doll_1", 
/*  843 */       EntityType.Builder.m_20704_(Doll1Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(Doll1Entity::new)
/*      */       
/*  845 */       .m_20699_(0.6F, 1.5F));
/*  846 */   public static final RegistryObject<EntityType<EntitySlashEntity>> ENTITY_SLASH = register("entity_slash", EntityType.Builder.m_20704_(EntitySlashEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  847 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntitySlashEntity::new).m_20719_().m_20699_(1.0F, 1.0F));
/*  848 */   public static final RegistryObject<EntityType<EntityBroomEntity>> ENTITY_BROOM = register("entity_broom", 
/*  849 */       EntityType.Builder.m_20704_(EntityBroomEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityBroomEntity::new)
/*      */       
/*  851 */       .m_20699_(1.0F, 1.0F));
/*  852 */   public static final RegistryObject<EntityType<BulletNailEntity>> BULLET_NAIL = register("bullet_nail", 
/*  853 */       EntityType.Builder.m_20704_(BulletNailEntity::new, MobCategory.MISC).setCustomClientFactory(BulletNailEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).m_20699_(0.5F, 0.5F));
/*  854 */   public static final RegistryObject<EntityType<ResonanceEntity>> RESONANCE = register("resonance", EntityType.Builder.m_20704_(ResonanceEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
/*  855 */       .setUpdateInterval(3).setCustomClientFactory(ResonanceEntity::new).m_20719_().m_20699_(0.8F, 0.8F));
/*  856 */   public static final RegistryObject<EntityType<ShikigamiHeterocephalusGlaberEntity>> SHIKIGAMI_HETEROCEPHALUS_GLABER = register("shikigami_heterocephalus_glaber", 
/*  857 */       EntityType.Builder.m_20704_(ShikigamiHeterocephalusGlaberEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  858 */       .setCustomClientFactory(ShikigamiHeterocephalusGlaberEntity::new)
/*      */       
/*  860 */       .m_20699_(1.7F, 1.2F));
/*  861 */   public static final RegistryObject<EntityType<ShikigamiPterosaurEntity>> SHIKIGAMI_PTEROSAUR = register("shikigami_pterosaur", 
/*  862 */       EntityType.Builder.m_20704_(ShikigamiPterosaurEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ShikigamiPterosaurEntity::new)
/*      */       
/*  864 */       .m_20699_(1.2F, 1.6F));
/*  865 */   public static final RegistryObject<EntityType<DhruvLakdawallaEntity>> DHRUV_LAKDAWALLA = register("dhruv_lakdawalla", 
/*  866 */       EntityType.Builder.m_20704_(DhruvLakdawallaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DhruvLakdawallaEntity::new)
/*      */       
/*  868 */       .m_20699_(0.6F, 1.7F));
/*  869 */   public static final RegistryObject<EntityType<ShikigamiRikaDhruvEntity>> SHIKIGAMI_RIKA_DHRUV = register("shikigami_rika_dhruv", 
/*  870 */       EntityType.Builder.m_20704_(ShikigamiRikaDhruvEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ShikigamiRikaDhruvEntity::new)
/*      */       
/*  872 */       .m_20699_(0.6F, 1.0F));
/*  873 */   public static final RegistryObject<EntityType<CursedSpiritGrade110Entity>> CURSED_SPIRIT_GRADE_110 = register("cursed_spirit_grade_110", 
/*  874 */       EntityType.Builder.m_20704_(CursedSpiritGrade110Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  875 */       .setCustomClientFactory(CursedSpiritGrade110Entity::new)
/*      */       
/*  877 */       .m_20699_(0.8F, 2.4F));
/*  878 */   public static final RegistryObject<EntityType<CursedSpiritGrade09Entity>> CURSED_SPIRIT_GRADE_09 = register("cursed_spirit_grade_09", 
/*  879 */       EntityType.Builder.m_20704_(CursedSpiritGrade09Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade09Entity::new)
/*      */       
/*  881 */       .m_20699_(3.0F, 4.0F));
/*  882 */   public static final RegistryObject<EntityType<TrueSphereEntity>> TRUE_SPHERE = register("true_sphere", EntityType.Builder.m_20704_(TrueSphereEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
/*  883 */       .setUpdateInterval(3).setCustomClientFactory(TrueSphereEntity::new).m_20719_().m_20699_(0.2F, 0.2F));
/*  884 */   public static final RegistryObject<EntityType<EntityThreefoldAfflictionEntity>> ENTITY_THREEFOLD_AFFLICTION = register("entity_threefold_affliction", 
/*  885 */       EntityType.Builder.m_20704_(EntityThreefoldAfflictionEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  886 */       .setCustomClientFactory(EntityThreefoldAfflictionEntity::new).m_20719_().m_20699_(0.8F, 5.5F));
/*  887 */   public static final RegistryObject<EntityType<LiquidMetalEntity>> LIQUID_METAL = register("liquid_metal", EntityType.Builder.m_20704_(LiquidMetalEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/*  888 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(LiquidMetalEntity::new).m_20719_().m_20699_(0.6F, 0.6F));
/*  889 */   public static final RegistryObject<EntityType<NeedleEntity>> NEEDLE = register("needle", 
/*  890 */       EntityType.Builder.m_20704_(NeedleEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(NeedleEntity::new)
/*      */       
/*  892 */       .m_20699_(0.2F, 5.0F));
/*  893 */   public static final RegistryObject<EntityType<CursedSpiritGrade213Entity>> CURSED_SPIRIT_GRADE_213 = register("cursed_spirit_grade_213", 
/*  894 */       EntityType.Builder.m_20704_(CursedSpiritGrade213Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  895 */       .setCustomClientFactory(CursedSpiritGrade213Entity::new)
/*      */       
/*  897 */       .m_20699_(2.3F, 3.6F));
/*  898 */   public static final RegistryObject<EntityType<CursedSpiritGrade214Entity>> CURSED_SPIRIT_GRADE_214 = register("cursed_spirit_grade_214", 
/*  899 */       EntityType.Builder.m_20704_(CursedSpiritGrade214Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  900 */       .setCustomClientFactory(CursedSpiritGrade214Entity::new)
/*      */       
/*  902 */       .m_20699_(1.5F, 1.5F));
/*  903 */   public static final RegistryObject<EntityType<KaichiEntity>> KAICHI = register("kaichi", 
/*  904 */       EntityType.Builder.m_20704_(KaichiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(128).setUpdateInterval(3).setCustomClientFactory(KaichiEntity::new)
/*      */       
/*  906 */       .m_20699_(0.5F, 0.5F));
/*  907 */   public static final RegistryObject<EntityType<RyuEntity>> RYU = register("ryu", 
/*  908 */       EntityType.Builder.m_20704_(RyuEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RyuEntity::new)
/*      */       
/*  910 */       .m_20699_(4.0F, 2.5F));
/*  911 */   public static final RegistryObject<EntityType<CursedSpiritGrade321Entity>> CURSED_SPIRIT_GRADE_321 = register("cursed_spirit_grade_321", 
/*  912 */       EntityType.Builder.m_20704_(CursedSpiritGrade321Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  913 */       .setCustomClientFactory(CursedSpiritGrade321Entity::new)
/*      */       
/*  915 */       .m_20699_(1.0F, 1.8F));
/*  916 */   public static final RegistryObject<EntityType<CursedSpiritGrade322Entity>> CURSED_SPIRIT_GRADE_322 = register("cursed_spirit_grade_322", 
/*  917 */       EntityType.Builder.m_20704_(CursedSpiritGrade322Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  918 */       .setCustomClientFactory(CursedSpiritGrade322Entity::new)
/*      */       
/*  920 */       .m_20699_(0.6F, 1.8F));
/*  921 */   public static final RegistryObject<EntityType<CursedSpiritGrade215Entity>> CURSED_SPIRIT_GRADE_215 = register("cursed_spirit_grade_215", 
/*  922 */       EntityType.Builder.m_20704_(CursedSpiritGrade215Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  923 */       .setCustomClientFactory(CursedSpiritGrade215Entity::new)
/*      */       
/*  925 */       .m_20699_(1.2F, 1.5F));
/*  926 */   public static final RegistryObject<EntityType<EntityMalevolentShrine2Entity>> ENTITY_MALEVOLENT_SHRINE_2 = register("entity_malevolent_shrine_2", 
/*  927 */       EntityType.Builder.m_20704_(EntityMalevolentShrine2Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  928 */       .setCustomClientFactory(EntityMalevolentShrine2Entity::new).m_20719_().m_20699_(4.0F, 10.0F));
/*  929 */   public static final RegistryObject<EntityType<EntityDomainKugisakiEntity>> ENTITY_DOMAIN_KUGISAKI = register("entity_domain_kugisaki", EntityType.Builder.m_20704_(EntityDomainKugisakiEntity::new, MobCategory.MONSTER)
/*  930 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityDomainKugisakiEntity::new).m_20719_().m_20699_(3.0F, 7.0F));
/*  931 */   public static final RegistryObject<EntityType<EntityDomainInumakiEntity>> ENTITY_DOMAIN_INUMAKI = register("entity_domain_inumaki", EntityType.Builder.m_20704_(EntityDomainInumakiEntity::new, MobCategory.MONSTER)
/*  932 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityDomainInumakiEntity::new).m_20719_().m_20699_(20.0F, 8.0F));
/*  933 */   public static final RegistryObject<EntityType<CursedSpiritGrade111Entity>> CURSED_SPIRIT_GRADE_111 = register("cursed_spirit_grade_111", 
/*  934 */       EntityType.Builder.m_20704_(CursedSpiritGrade111Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  935 */       .setCustomClientFactory(CursedSpiritGrade111Entity::new)
/*      */       
/*  937 */       .m_20699_(1.8F, 3.8F));
/*  938 */   public static final RegistryObject<EntityType<CursedSpiritGrade216Entity>> CURSED_SPIRIT_GRADE_216 = register("cursed_spirit_grade_216", 
/*  939 */       EntityType.Builder.m_20704_(CursedSpiritGrade216Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  940 */       .setCustomClientFactory(CursedSpiritGrade216Entity::new)
/*      */       
/*  942 */       .m_20699_(0.8F, 6.0F));
/*  943 */   public static final RegistryObject<EntityType<RozetsuShikigamiVesselEntity>> ROZETSU_SHIKIGAMI_VESSEL = register("rozetsu_shikigami_vessel", 
/*  944 */       EntityType.Builder.m_20704_(RozetsuShikigamiVesselEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  945 */       .setCustomClientFactory(RozetsuShikigamiVesselEntity::new)
/*      */       
/*  947 */       .m_20699_(0.6F, 1.8F));
/*  948 */   public static final RegistryObject<EntityType<RozetsuShikigamiVessel2Entity>> ROZETSU_SHIKIGAMI_VESSEL_2 = register("rozetsu_shikigami_vessel_2", 
/*  949 */       EntityType.Builder.m_20704_(RozetsuShikigamiVessel2Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  950 */       .setCustomClientFactory(RozetsuShikigamiVessel2Entity::new)
/*      */       
/*  952 */       .m_20699_(0.6F, 1.8F));
/*  953 */   public static final RegistryObject<EntityType<CursedSpiritGrade04Entity>> CURSED_SPIRIT_GRADE_04 = register("cursed_spirit_grade_04", 
/*  954 */       EntityType.Builder.m_20704_(CursedSpiritGrade04Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade04Entity::new)
/*      */       
/*  956 */       .m_20699_(0.7F, 1.9F));
/*  957 */   public static final RegistryObject<EntityType<ItadoriYujiEntity>> ITADORI_YUJI = register("itadori_yuji", 
/*  958 */       EntityType.Builder.m_20704_(ItadoriYujiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ItadoriYujiEntity::new)
/*      */       
/*  960 */       .m_20699_(0.6F, 1.8F));
/*  961 */   public static final RegistryObject<EntityType<ItadoriYujiShibuyaEntity>> ITADORI_YUJI_SHIBUYA = register("itadori_yuji_shibuya", 
/*  962 */       EntityType.Builder.m_20704_(ItadoriYujiShibuyaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ItadoriYujiShibuyaEntity::new)
/*      */       
/*  964 */       .m_20699_(0.6F, 1.8F));
/*  965 */   public static final RegistryObject<EntityType<ItadoriYujiShinjukuEntity>> ITADORI_YUJI_SHINJUKU = register("itadori_yuji_shinjuku", 
/*  966 */       EntityType.Builder.m_20704_(ItadoriYujiShinjukuEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ItadoriYujiShinjukuEntity::new)
/*      */       
/*  968 */       .m_20699_(0.6F, 1.8F));
/*  969 */   public static final RegistryObject<EntityType<FushiguroMegumiEntity>> FUSHIGURO_MEGUMI = register("fushiguro_megumi", 
/*  970 */       EntityType.Builder.m_20704_(FushiguroMegumiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(FushiguroMegumiEntity::new)
/*      */       
/*  972 */       .m_20699_(0.6F, 1.8F));
/*  973 */   public static final RegistryObject<EntityType<FushiguroMegumiShibuyaEntity>> FUSHIGURO_MEGUMI_SHIBUYA = register("fushiguro_megumi_shibuya", 
/*  974 */       EntityType.Builder.m_20704_(FushiguroMegumiShibuyaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  975 */       .setCustomClientFactory(FushiguroMegumiShibuyaEntity::new)
/*      */       
/*  977 */       .m_20699_(0.6F, 1.8F));
/*  978 */   public static final RegistryObject<EntityType<NobaraKugisakiEntity>> NOBARA_KUGISAKI = register("nobara_kugisaki", 
/*  979 */       EntityType.Builder.m_20704_(NobaraKugisakiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(NobaraKugisakiEntity::new)
/*      */       
/*  981 */       .m_20699_(0.6F, 1.8F));
/*  982 */   public static final RegistryObject<EntityType<InumakiTogeEntity>> INUMAKI_TOGE = register("inumaki_toge", 
/*  983 */       EntityType.Builder.m_20704_(InumakiTogeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(InumakiTogeEntity::new)
/*      */       
/*  985 */       .m_20699_(0.6F, 1.8F));
/*  986 */   public static final RegistryObject<EntityType<ZeninMakiEntity>> ZENIN_MAKI = register("zenin_maki", 
/*  987 */       EntityType.Builder.m_20704_(ZeninMakiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ZeninMakiEntity::new)
/*      */       
/*  989 */       .m_20699_(0.6F, 1.8F));
/*  990 */   public static final RegistryObject<EntityType<ZeninMakiCullingGameEntity>> ZENIN_MAKI_CULLING_GAME = register("zenin_maki_culling_game", 
/*  991 */       EntityType.Builder.m_20704_(ZeninMakiCullingGameEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/*  992 */       .setCustomClientFactory(ZeninMakiCullingGameEntity::new)
/*      */       
/*  994 */       .m_20699_(0.6F, 1.8F));
/*  995 */   public static final RegistryObject<EntityType<OkkotsuYutaEntity>> OKKOTSU_YUTA = register("okkotsu_yuta", 
/*  996 */       EntityType.Builder.m_20704_(OkkotsuYutaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(OkkotsuYutaEntity::new)
/*      */       
/*  998 */       .m_20699_(0.6F, 1.8F));
/*  999 */   public static final RegistryObject<EntityType<OkkotsuYutaCullingGameEntity>> OKKOTSU_YUTA_CULLING_GAME = register("okkotsu_yuta_culling_game", 
/* 1000 */       EntityType.Builder.m_20704_(OkkotsuYutaCullingGameEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/* 1001 */       .setCustomClientFactory(OkkotsuYutaCullingGameEntity::new)
/*      */       
/* 1003 */       .m_20699_(0.6F, 1.8F));
/* 1004 */   public static final RegistryObject<EntityType<HoshiKiraraEntity>> HOSHI_KIRARA = register("hoshi_kirara", 
/* 1005 */       EntityType.Builder.m_20704_(HoshiKiraraEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(HoshiKiraraEntity::new)
/*      */       
/* 1007 */       .m_20699_(0.6F, 1.8F));
/* 1008 */   public static final RegistryObject<EntityType<HakariKinjiEntity>> HAKARI_KINJI = register("hakari_kinji", 
/* 1009 */       EntityType.Builder.m_20704_(HakariKinjiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(HakariKinjiEntity::new)
/*      */       
/* 1011 */       .m_20699_(0.6F, 1.8F));
/* 1012 */   public static final RegistryObject<EntityType<YagaMasamichiEntity>> YAGA_MASAMICHI = register("yaga_masamichi", 
/* 1013 */       EntityType.Builder.m_20704_(YagaMasamichiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(YagaMasamichiEntity::new)
/*      */       
/* 1015 */       .m_20699_(0.6F, 1.8F));
/* 1016 */   public static final RegistryObject<EntityType<KusakabeAtsuyaEntity>> KUSAKABE_ATSUYA = register("kusakabe_atsuya", 
/* 1017 */       EntityType.Builder.m_20704_(KusakabeAtsuyaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(KusakabeAtsuyaEntity::new)
/*      */       
/* 1019 */       .m_20699_(0.6F, 1.8F));
/* 1020 */   public static final RegistryObject<EntityType<MiwaKasumiEntity>> MIWA_KASUMI = register("miwa_kasumi", 
/* 1021 */       EntityType.Builder.m_20704_(MiwaKasumiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MiwaKasumiEntity::new)
/*      */       
/* 1023 */       .m_20699_(0.6F, 1.8F));
/* 1024 */   public static final RegistryObject<EntityType<NishimiyaMomoEntity>> NISHIMIYA_MOMO = register("nishimiya_momo", 
/* 1025 */       EntityType.Builder.m_20704_(NishimiyaMomoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(NishimiyaMomoEntity::new)
/*      */       
/* 1027 */       .m_20699_(0.6F, 1.8F));
/* 1028 */   public static final RegistryObject<EntityType<KamoNoritoshiEntity>> KAMO_NORITOSHI = register("kamo_noritoshi", 
/* 1029 */       EntityType.Builder.m_20704_(KamoNoritoshiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(KamoNoritoshiEntity::new)
/*      */       
/* 1031 */       .m_20699_(0.6F, 1.8F));
/* 1032 */   public static final RegistryObject<EntityType<MechamaruEntity>> MECHAMARU = register("mechamaru", 
/* 1033 */       EntityType.Builder.m_20704_(MechamaruEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MechamaruEntity::new)
/*      */       
/* 1035 */       .m_20699_(0.6F, 1.8F));
/* 1036 */   public static final RegistryObject<EntityType<GetoSuguruEntity>> GETO_SUGURU = register("geto_suguru", 
/* 1037 */       EntityType.Builder.m_20704_(GetoSuguruEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(GetoSuguruEntity::new)
/*      */       
/* 1039 */       .m_20699_(0.6F, 1.8F));
/* 1040 */   public static final RegistryObject<EntityType<GetoSuguruCurseUserEntity>> GETO_SUGURU_CURSE_USER = register("geto_suguru_curse_user", 
/* 1041 */       EntityType.Builder.m_20704_(GetoSuguruCurseUserEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(GetoSuguruCurseUserEntity::new)
/*      */       
/* 1043 */       .m_20699_(0.6F, 1.8F));
/* 1044 */   public static final RegistryObject<EntityType<KenjakuEntity>> KENJAKU = register("kenjaku", 
/* 1045 */       EntityType.Builder.m_20704_(KenjakuEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(KenjakuEntity::new)
/*      */       
/* 1047 */       .m_20699_(0.6F, 1.8F));
/* 1048 */   public static final RegistryObject<EntityType<GojoSatoruSchoolDaysEntity>> GOJO_SATORU_SCHOOL_DAYS = register("gojo_satoru_school_days", 
/* 1049 */       EntityType.Builder.m_20704_(GojoSatoruSchoolDaysEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/* 1050 */       .setCustomClientFactory(GojoSatoruSchoolDaysEntity::new)
/*      */       
/* 1052 */       .m_20699_(0.6F, 1.8F));
/* 1053 */   public static final RegistryObject<EntityType<GojoSatoruEntity>> GOJO_SATORU = register("gojo_satoru", 
/* 1054 */       EntityType.Builder.m_20704_(GojoSatoruEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(GojoSatoruEntity::new)
/*      */       
/* 1056 */       .m_20699_(0.6F, 1.8F));
/* 1057 */   public static final RegistryObject<EntityType<JujutsuSorcererEntity>> JUJUTSU_SORCERER = register("jujutsu_sorcerer", 
/* 1058 */       EntityType.Builder.m_20704_(JujutsuSorcererEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(JujutsuSorcererEntity::new)
/*      */       
/* 1060 */       .m_20699_(0.6F, 1.8F));
/* 1061 */   public static final RegistryObject<EntityType<MeiMeiEntity>> MEI_MEI = register("mei_mei", 
/* 1062 */       EntityType.Builder.m_20704_(MeiMeiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MeiMeiEntity::new)
/*      */       
/* 1064 */       .m_20699_(0.6F, 1.8F));
/* 1065 */   public static final RegistryObject<EntityType<NanamiKentoEntity>> NANAMI_KENTO = register("nanami_kento", 
/* 1066 */       EntityType.Builder.m_20704_(NanamiKentoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(NanamiKentoEntity::new)
/*      */       
/* 1068 */       .m_20699_(0.6F, 1.8F));
/* 1069 */   public static final RegistryObject<EntityType<TsukumoYukiEntity>> TSUKUMO_YUKI = register("tsukumo_yuki", 
/* 1070 */       EntityType.Builder.m_20704_(TsukumoYukiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(TsukumoYukiEntity::new)
/*      */       
/* 1072 */       .m_20699_(0.6F, 1.8F));
/* 1073 */   public static final RegistryObject<EntityType<InoTakumaEntity>> INO_TAKUMA = register("ino_takuma", 
/* 1074 */       EntityType.Builder.m_20704_(InoTakumaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(InoTakumaEntity::new)
/*      */       
/* 1076 */       .m_20699_(0.6F, 1.8F));
/* 1077 */   public static final RegistryObject<EntityType<ZeninNaobitoEntity>> ZENIN_NAOBITO = register("zenin_naobito", 
/* 1078 */       EntityType.Builder.m_20704_(ZeninNaobitoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ZeninNaobitoEntity::new)
/*      */       
/* 1080 */       .m_20699_(0.6F, 1.8F));
/* 1081 */   public static final RegistryObject<EntityType<ZeninNaoyaEntity>> ZENIN_NAOYA = register("zenin_naoya", 
/* 1082 */       EntityType.Builder.m_20704_(ZeninNaoyaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ZeninNaoyaEntity::new)
/*      */       
/* 1084 */       .m_20699_(0.6F, 1.8F));
/* 1085 */   public static final RegistryObject<EntityType<ZeninJinichiEntity>> ZENIN_JINICHI = register("zenin_jinichi", 
/* 1086 */       EntityType.Builder.m_20704_(ZeninJinichiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ZeninJinichiEntity::new)
/*      */       
/* 1088 */       .m_20699_(0.6F, 1.8F));
/* 1089 */   public static final RegistryObject<EntityType<ZeninOgiEntity>> ZENIN_OGI = register("zenin_ogi", 
/* 1090 */       EntityType.Builder.m_20704_(ZeninOgiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ZeninOgiEntity::new)
/*      */       
/* 1092 */       .m_20699_(0.6F, 1.8F));
/* 1093 */   public static final RegistryObject<EntityType<YoshinoJunpeiEntity>> YOSHINO_JUNPEI = register("yoshino_junpei", 
/* 1094 */       EntityType.Builder.m_20704_(YoshinoJunpeiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(YoshinoJunpeiEntity::new)
/*      */       
/* 1096 */       .m_20699_(0.6F, 1.8F));
/* 1097 */   public static final RegistryObject<EntityType<ZeninRantaEntity>> ZENIN_RANTA = register("zenin_ranta", 
/* 1098 */       EntityType.Builder.m_20704_(ZeninRantaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ZeninRantaEntity::new)
/*      */       
/* 1100 */       .m_20699_(0.6F, 1.8F));
/* 1101 */   public static final RegistryObject<EntityType<KukuruEntity>> KUKURU = register("kukuru", 
/* 1102 */       EntityType.Builder.m_20704_(KukuruEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(KukuruEntity::new)
/*      */       
/* 1104 */       .m_20699_(0.6F, 1.8F));
/* 1105 */   public static final RegistryObject<EntityType<FushiguroTojiEntity>> FUSHIGURO_TOJI = register("fushiguro_toji", 
/* 1106 */       EntityType.Builder.m_20704_(FushiguroTojiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(FushiguroTojiEntity::new)
/*      */       
/* 1108 */       .m_20699_(0.6F, 1.8F));
/* 1109 */   public static final RegistryObject<EntityType<FushiguroTojiBugEntity>> FUSHIGURO_TOJI_BUG = register("fushiguro_toji_bug", 
/* 1110 */       EntityType.Builder.m_20704_(FushiguroTojiBugEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(FushiguroTojiBugEntity::new)
/*      */       
/* 1112 */       .m_20699_(0.6F, 1.8F));
/* 1113 */   public static final RegistryObject<EntityType<CursedSpiritGrade01Entity>> CURSED_SPIRIT_GRADE_01 = register("cursed_spirit_grade_01", 
/* 1114 */       EntityType.Builder.m_20704_(CursedSpiritGrade01Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade01Entity::new)
/*      */       
/* 1116 */       .m_20699_(0.6F, 1.8F));
/* 1117 */   public static final RegistryObject<EntityType<CurseUserEntity>> CURSE_USER = register("curse_user", 
/* 1118 */       EntityType.Builder.m_20704_(CurseUserEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CurseUserEntity::new)
/*      */       
/* 1120 */       .m_20699_(0.6F, 1.8F));
/* 1121 */   public static final RegistryObject<EntityType<CurseUser1Entity>> CURSE_USER_1 = register("curse_user_1", 
/* 1122 */       EntityType.Builder.m_20704_(CurseUser1Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CurseUser1Entity::new)
/*      */       
/* 1124 */       .m_20699_(0.6F, 1.8F));
/* 1125 */   public static final RegistryObject<EntityType<QEntity>> Q = register("q", 
/* 1126 */       EntityType.Builder.m_20704_(QEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(QEntity::new)
/*      */       
/* 1128 */       .m_20699_(0.6F, 1.8F));
/* 1129 */   public static final RegistryObject<EntityType<MimikoEntity>> MIMIKO = register("mimiko", 
/* 1130 */       EntityType.Builder.m_20704_(MimikoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MimikoEntity::new)
/*      */       
/* 1132 */       .m_20699_(0.6F, 1.8F));
/* 1133 */   public static final RegistryObject<EntityType<NanakoEntity>> NANAKO = register("nanako", 
/* 1134 */       EntityType.Builder.m_20704_(NanakoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(NanakoEntity::new)
/*      */       
/* 1136 */       .m_20699_(0.6F, 1.8F));
/* 1137 */   public static final RegistryObject<EntityType<NegiToshihisaEntity>> NEGI_TOSHIHISA = register("negi_toshihisa", 
/* 1138 */       EntityType.Builder.m_20704_(NegiToshihisaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(NegiToshihisaEntity::new)
/*      */       
/* 1140 */       .m_20699_(0.6F, 1.8F));
/* 1141 */   public static final RegistryObject<EntityType<LarueEntity>> LARUE = register("larue", 
/* 1142 */       EntityType.Builder.m_20704_(LarueEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(LarueEntity::new)
/*      */       
/* 1144 */       .m_20699_(0.6F, 1.8F));
/* 1145 */   public static final RegistryObject<EntityType<MiguelEntity>> MIGUEL = register("miguel", 
/* 1146 */       EntityType.Builder.m_20704_(MiguelEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MiguelEntity::new)
/*      */       
/* 1148 */       .m_20699_(0.6F, 1.8F));
/* 1149 */   public static final RegistryObject<EntityType<KumiyaJuzoEntity>> KUMIYA_JUZO = register("kumiya_juzo", 
/* 1150 */       EntityType.Builder.m_20704_(KumiyaJuzoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(KumiyaJuzoEntity::new)
/*      */       
/* 1152 */       .m_20699_(0.6F, 1.8F));
/* 1153 */   public static final RegistryObject<EntityType<AwasakaJiroEntity>> AWASAKA_JIRO = register("awasaka_jiro", 
/* 1154 */       EntityType.Builder.m_20704_(AwasakaJiroEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(AwasakaJiroEntity::new)
/*      */       
/* 1156 */       .m_20699_(0.6F, 1.8F));
/* 1157 */   public static final RegistryObject<EntityType<HanamiEntity>> HANAMI = register("hanami", 
/* 1158 */       EntityType.Builder.m_20704_(HanamiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(HanamiEntity::new)
/*      */       
/* 1160 */       .m_20699_(0.6F, 1.8F));
/* 1161 */   public static final RegistryObject<EntityType<MahitoEntity>> MAHITO = register("mahito", 
/* 1162 */       EntityType.Builder.m_20704_(MahitoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MahitoEntity::new)
/*      */       
/* 1164 */       .m_20699_(0.6F, 1.8F));
/* 1165 */   public static final RegistryObject<EntityType<UraumeEntity>> URAUME = register("uraume", 
/* 1166 */       EntityType.Builder.m_20704_(UraumeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(UraumeEntity::new)
/*      */       
/* 1168 */       .m_20699_(0.6F, 1.8F));
/* 1169 */   public static final RegistryObject<EntityType<SukunaEntity>> SUKUNA = register("sukuna", 
/* 1170 */       EntityType.Builder.m_20704_(SukunaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SukunaEntity::new).m_20719_().m_20699_(0.6F, 1.8F));
/* 1171 */   public static final RegistryObject<EntityType<SukunaFushiguroEntity>> SUKUNA_FUSHIGURO = register("sukuna_fushiguro", EntityType.Builder.m_20704_(SukunaFushiguroEntity::new, MobCategory.MONSTER)
/* 1172 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SukunaFushiguroEntity::new).m_20719_().m_20699_(0.6F, 1.8F));
/* 1173 */   public static final RegistryObject<EntityType<SukunaPerfectEntity>> SUKUNA_PERFECT = register("sukuna_perfect", EntityType.Builder.m_20704_(SukunaPerfectEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/* 1174 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SukunaPerfectEntity::new).m_20719_().m_20699_(0.6F, 1.8F));
/* 1175 */   public static final RegistryObject<EntityType<EsoEntity>> ESO = register("eso", 
/* 1176 */       EntityType.Builder.m_20704_(EsoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EsoEntity::new)
/*      */       
/* 1178 */       .m_20699_(0.6F, 1.8F));
/* 1179 */   public static final RegistryObject<EntityType<ChosoEntity>> CHOSO = register("choso", 
/* 1180 */       EntityType.Builder.m_20704_(ChosoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ChosoEntity::new)
/*      */       
/* 1182 */       .m_20699_(0.6F, 1.8F));
/* 1183 */   public static final RegistryObject<EntityType<HabaEntity>> HABA = register("haba", 
/* 1184 */       EntityType.Builder.m_20704_(HabaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(HabaEntity::new)
/*      */       
/* 1186 */       .m_20699_(0.6F, 1.8F));
/* 1187 */   public static final RegistryObject<EntityType<HanyuEntity>> HANYU = register("hanyu", 
/* 1188 */       EntityType.Builder.m_20704_(HanyuEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(HanyuEntity::new)
/*      */       
/* 1190 */       .m_20699_(0.6F, 1.8F));
/* 1191 */   public static final RegistryObject<EntityType<TakabaFumihikoEntity>> TAKABA_FUMIHIKO = register("takaba_fumihiko", 
/* 1192 */       EntityType.Builder.m_20704_(TakabaFumihikoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(TakabaFumihikoEntity::new)
/*      */       
/* 1194 */       .m_20699_(0.6F, 1.8F));
/* 1195 */   public static final RegistryObject<EntityType<HigurumaHiromiEntity>> HIGURUMA_HIROMI = register("higuruma_hiromi", 
/* 1196 */       EntityType.Builder.m_20704_(HigurumaHiromiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(HigurumaHiromiEntity::new)
/*      */       
/* 1198 */       .m_20699_(0.6F, 1.8F));
/* 1199 */   public static final RegistryObject<EntityType<CharlesBernardEntity>> CHARLES_BERNARD = register("charles_bernard", 
/* 1200 */       EntityType.Builder.m_20704_(CharlesBernardEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CharlesBernardEntity::new)
/*      */       
/* 1202 */       .m_20699_(0.6F, 1.8F));
/* 1203 */   public static final RegistryObject<EntityType<IshigoriRyuEntity>> ISHIGORI_RYU = register("ishigori_ryu", 
/* 1204 */       EntityType.Builder.m_20704_(IshigoriRyuEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(IshigoriRyuEntity::new)
/*      */       
/* 1206 */       .m_20699_(0.6F, 1.8F));
/* 1207 */   public static final RegistryObject<EntityType<KashimoHajimeEntity>> KASHIMO_HAJIME = register("kashimo_hajime", 
/* 1208 */       EntityType.Builder.m_20704_(KashimoHajimeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(KashimoHajimeEntity::new)
/*      */       
/* 1210 */       .m_20699_(0.6F, 1.8F));
/* 1211 */   public static final RegistryObject<EntityType<KurusuHanaEntity>> KURUSU_HANA = register("kurusu_hana", 
/* 1212 */       EntityType.Builder.m_20704_(KurusuHanaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(KurusuHanaEntity::new)
/*      */       
/* 1214 */       .m_20699_(0.6F, 1.8F));
/* 1215 */   public static final RegistryObject<EntityType<HazenokiEntity>> HAZENOKI = register("hazenoki", 
/* 1216 */       EntityType.Builder.m_20704_(HazenokiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(HazenokiEntity::new)
/*      */       
/* 1218 */       .m_20699_(0.6F, 1.8F));
/* 1219 */   public static final RegistryObject<EntityType<ReggieStarEntity>> REGGIE_STAR = register("reggie_star", 
/* 1220 */       EntityType.Builder.m_20704_(ReggieStarEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ReggieStarEntity::new)
/*      */       
/* 1222 */       .m_20699_(0.6F, 1.8F));
/* 1223 */   public static final RegistryObject<EntityType<DaidoHaganeEntity>> DAIDO_HAGANE = register("daido_hagane", 
/* 1224 */       EntityType.Builder.m_20704_(DaidoHaganeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DaidoHaganeEntity::new)
/*      */       
/* 1226 */       .m_20699_(0.6F, 1.8F));
/* 1227 */   public static final RegistryObject<EntityType<MiyoRokujushiEntity>> MIYO_ROKUJUSHI = register("miyo_rokujushi", 
/* 1228 */       EntityType.Builder.m_20704_(MiyoRokujushiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MiyoRokujushiEntity::new)
/*      */       
/* 1230 */       .m_20699_(0.6F, 1.8F));
/* 1231 */   public static final RegistryObject<EntityType<YorozuEntity>> YOROZU = register("yorozu", 
/* 1232 */       EntityType.Builder.m_20704_(YorozuEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(YorozuEntity::new)
/*      */       
/* 1234 */       .m_20699_(0.6F, 1.8F));
/* 1235 */   public static final RegistryObject<EntityType<RozetsuShikigamiEntity>> ROZETSU_SHIKIGAMI = register("rozetsu_shikigami", 
/* 1236 */       EntityType.Builder.m_20704_(RozetsuShikigamiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(RozetsuShikigamiEntity::new)
/*      */       
/* 1238 */       .m_20699_(0.6F, 1.8F));
/* 1239 */   public static final RegistryObject<EntityType<TransfiguredHumanEntity>> TRANSFIGURED_HUMAN = register("transfigured_human", 
/* 1240 */       EntityType.Builder.m_20704_(TransfiguredHumanEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(TransfiguredHumanEntity::new)
/*      */       
/* 1242 */       .m_20699_(0.6F, 1.8F));
/* 1243 */   public static final RegistryObject<EntityType<PolymorphicSoulIsomerEntity>> POLYMORPHIC_SOUL_ISOMER = register("polymorphic_soul_isomer", 
/* 1244 */       EntityType.Builder.m_20704_(PolymorphicSoulIsomerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/* 1245 */       .setCustomClientFactory(PolymorphicSoulIsomerEntity::new)
/*      */       
/* 1247 */       .m_20699_(0.6F, 1.8F));
/* 1248 */   public static final RegistryObject<EntityType<ZeninNaoyaCursedSpiritEntity>> ZENIN_NAOYA_CURSED_SPIRIT = register("zenin_naoya_cursed_spirit", 
/* 1249 */       EntityType.Builder.m_20704_(ZeninNaoyaCursedSpiritEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/* 1250 */       .setCustomClientFactory(ZeninNaoyaCursedSpiritEntity::new)
/*      */       
/* 1252 */       .m_20699_(2.5F, 3.0F));
/* 1253 */   public static final RegistryObject<EntityType<DagonEntity>> DAGON = register("dagon", 
/* 1254 */       EntityType.Builder.m_20704_(DagonEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DagonEntity::new)
/*      */       
/* 1256 */       .m_20699_(0.8F, 2.3F));
/* 1257 */   public static final RegistryObject<EntityType<ShigemoHarutaEntity>> SHIGEMO_HARUTA = register("shigemo_haruta", 
/* 1258 */       EntityType.Builder.m_20704_(ShigemoHarutaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ShigemoHarutaEntity::new)
/*      */       
/* 1260 */       .m_20699_(0.6F, 1.8F));
/* 1261 */   public static final RegistryObject<EntityType<EntityAttackSlashEntity>> ENTITY_ATTACK_SLASH = register("entity_attack_slash", EntityType.Builder.m_20704_(EntityAttackSlashEntity::new, MobCategory.MONSTER)
/* 1262 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityAttackSlashEntity::new).m_20719_().m_20699_(1.0F, 0.1F));
/* 1263 */   public static final RegistryObject<EntityType<EntityAttackSweepEntity>> ENTITY_ATTACK_SWEEP = register("entity_attack_sweep", EntityType.Builder.m_20704_(EntityAttackSweepEntity::new, MobCategory.MONSTER)
/* 1264 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityAttackSweepEntity::new).m_20719_().m_20699_(1.0F, 0.5F));
/* 1265 */   public static final RegistryObject<EntityType<OrcasanEntity>> ORCASAN = register("orcasan", 
/* 1266 */       EntityType.Builder.m_20704_(OrcasanEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(OrcasanEntity::new)
/*      */       
/* 1268 */       .m_20699_(0.6F, 1.8F));
/* 1269 */   public static final RegistryObject<EntityType<EntityTreeHanamiEntity>> ENTITY_TREE_HANAMI = register("entity_tree_hanami", EntityType.Builder.m_20704_(EntityTreeHanamiEntity::new, MobCategory.MONSTER)
/* 1270 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityTreeHanamiEntity::new).m_20719_().m_20699_(1.0F, 5.0F));
/* 1271 */   public static final RegistryObject<EntityType<EntityRozetsuDomainEntity>> ENTITY_ROZETSU_DOMAIN = register("entity_rozetsu_domain", EntityType.Builder.m_20704_(EntityRozetsuDomainEntity::new, MobCategory.MONSTER)
/* 1272 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityRozetsuDomainEntity::new).m_20719_().m_20699_(2.5F, 2.5F));
/* 1273 */   public static final RegistryObject<EntityType<DivineDogTotalityEntity>> DIVINE_DOG_TOTALITY = register("divine_dog_totality", 
/* 1274 */       EntityType.Builder.m_20704_(DivineDogTotalityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DivineDogTotalityEntity::new)
/*      */       
/* 1276 */       .m_20699_(1.2F, 1.2F));
/* 1277 */   public static final RegistryObject<EntityType<NueEntity>> NUE = register("nue", 
/* 1278 */       EntityType.Builder.m_20704_(NueEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(NueEntity::new)
/*      */       
/* 1280 */       .m_20699_(1.2F, 1.8F));
/* 1281 */   public static final RegistryObject<EntityType<TigerFuneralEntity>> TIGER_FUNERAL = register("tiger_funeral", 
/* 1282 */       EntityType.Builder.m_20704_(TigerFuneralEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(TigerFuneralEntity::new)
/*      */       
/* 1284 */       .m_20699_(1.0F, 1.4F));
/* 1285 */   public static final RegistryObject<EntityType<BulletPistolEntity>> BULLET_PISTOL = register("bullet_pistol", 
/* 1286 */       EntityType.Builder.m_20704_(BulletPistolEntity::new, MobCategory.MISC).setCustomClientFactory(BulletPistolEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).m_20699_(0.5F, 0.5F));
/* 1287 */   public static final RegistryObject<EntityType<EntityCrackEntity>> ENTITY_CRACK = register("entity_crack", EntityType.Builder.m_20704_(EntityCrackEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/* 1288 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityCrackEntity::new).m_20719_().m_20699_(1.0F, 1.0F));
/* 1289 */   public static final RegistryObject<EntityType<CursedSpiritGrade010Entity>> CURSED_SPIRIT_GRADE_010 = register("cursed_spirit_grade_010", EntityType.Builder.m_20704_(CursedSpiritGrade010Entity::new, MobCategory.MONSTER)
/* 1290 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade010Entity::new).m_20719_().m_20699_(5.0F, 5.0F));
/* 1291 */   public static final RegistryObject<EntityType<ProjectileSlashEntity>> PROJECTILE_SLASH = register("projectile_slash", EntityType.Builder.m_20704_(ProjectileSlashEntity::new, MobCategory.MONSTER)
/* 1292 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ProjectileSlashEntity::new).m_20719_().m_20699_(0.75F, 0.75F));
/* 1293 */   public static final RegistryObject<EntityType<CarEntity>> CAR = register("car", 
/* 1294 */       EntityType.Builder.m_20704_(CarEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CarEntity::new)
/*      */       
/* 1296 */       .m_20699_(2.3F, 1.7F));
/* 1297 */   public static final RegistryObject<EntityType<CursedSpiritGrade323Entity>> CURSED_SPIRIT_GRADE_323 = register("cursed_spirit_grade_323", 
/* 1298 */       EntityType.Builder.m_20704_(CursedSpiritGrade323Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/* 1299 */       .setCustomClientFactory(CursedSpiritGrade323Entity::new)
/*      */       
/* 1301 */       .m_20699_(0.9F, 0.6F));
/* 1302 */   public static final RegistryObject<EntityType<HanakoHandEntity>> HANAKO_HAND = register("hanako_hand", 
/* 1303 */       EntityType.Builder.m_20704_(HanakoHandEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(HanakoHandEntity::new)
/*      */       
/* 1305 */       .m_20699_(0.5F, 3.0F));
/* 1306 */   public static final RegistryObject<EntityType<CursedSpiritGrade19Entity>> CURSED_SPIRIT_GRADE_19 = register("cursed_spirit_grade_19", 
/* 1307 */       EntityType.Builder.m_20704_(CursedSpiritGrade19Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade19Entity::new)
/*      */       
/* 1309 */       .m_20699_(0.5F, 2.0F));
/* 1310 */   public static final RegistryObject<EntityType<CursedSpiritGrade12Entity>> CURSED_SPIRIT_GRADE_12 = register("cursed_spirit_grade_12", 
/* 1311 */       EntityType.Builder.m_20704_(CursedSpiritGrade12Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade12Entity::new)
/*      */       
/* 1313 */       .m_20699_(2.2F, 6.0F));
/* 1314 */   public static final RegistryObject<EntityType<CursedSpiritGrade011Entity>> CURSED_SPIRIT_GRADE_011 = register("cursed_spirit_grade_011", EntityType.Builder.m_20704_(CursedSpiritGrade011Entity::new, MobCategory.MONSTER)
/* 1315 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade011Entity::new).m_20719_().m_20699_(2.4F, 5.3F));
/* 1316 */   public static final RegistryObject<EntityType<CursedSpiritGrade012Entity>> CURSED_SPIRIT_GRADE_012 = register("cursed_spirit_grade_012", 
/* 1317 */       EntityType.Builder.m_20704_(CursedSpiritGrade012Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/* 1318 */       .setCustomClientFactory(CursedSpiritGrade012Entity::new)
/*      */       
/* 1320 */       .m_20699_(0.8F, 2.8F));
/* 1321 */   public static final RegistryObject<EntityType<CursedSpiritGrade11Entity>> CURSED_SPIRIT_GRADE_11 = register("cursed_spirit_grade_11", 
/* 1322 */       EntityType.Builder.m_20704_(CursedSpiritGrade11Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(CursedSpiritGrade11Entity::new)
/*      */       
/* 1324 */       .m_20699_(1.2F, 2.0F));
/* 1325 */   public static final RegistryObject<EntityType<EntityImpactWaveEntity>> ENTITY_IMPACT_WAVE = register("entity_impact_wave", EntityType.Builder.m_20704_(EntityImpactWaveEntity::new, MobCategory.MONSTER)
/* 1326 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityImpactWaveEntity::new).m_20719_().m_20699_(1.3F, 1.3F));
/* 1327 */   public static final RegistryObject<EntityType<BulletKitchenKnifeEntity>> BULLET_KITCHEN_KNIFE = register("bullet_kitchen_knife", EntityType.Builder.m_20704_(BulletKitchenKnifeEntity::new, MobCategory.MISC)
/* 1328 */       .setCustomClientFactory(BulletKitchenKnifeEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).m_20699_(0.5F, 0.5F));
/* 1329 */   public static final RegistryObject<EntityType<EntityReceiptEntity>> ENTITY_RECEIPT = register("entity_receipt", 
/* 1330 */       EntityType.Builder.m_20704_(EntityReceiptEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityReceiptEntity::new)
/*      */       
/* 1332 */       .m_20699_(0.5F, 0.5F));
/* 1333 */   public static final RegistryObject<EntityType<BulletToothEntity>> BULLET_TOOTH = register("bullet_tooth", 
/* 1334 */       EntityType.Builder.m_20704_(BulletToothEntity::new, MobCategory.MISC).setCustomClientFactory(BulletToothEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).m_20699_(0.5F, 0.5F));
/* 1335 */   public static final RegistryObject<EntityType<BulletEyeEntity>> BULLET_EYE = register("bullet_eye", 
/* 1336 */       EntityType.Builder.m_20704_(BulletEyeEntity::new, MobCategory.MISC).setCustomClientFactory(BulletEyeEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).m_20699_(0.5F, 0.5F));
/* 1337 */   public static final RegistryObject<EntityType<EntityHouseEntity>> ENTITY_HOUSE = register("entity_house", EntityType.Builder.m_20704_(EntityHouseEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/* 1338 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityHouseEntity::new).m_20719_().m_20699_(1.7F, 1.5F));
/* 1339 */   public static final RegistryObject<EntityType<SudaManamiEntity>> SUDA_MANAMI = register("suda_manami", 
/* 1340 */       EntityType.Builder.m_20704_(SudaManamiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(SudaManamiEntity::new)
/*      */       
/* 1342 */       .m_20699_(0.6F, 1.8F));
/* 1343 */   public static final RegistryObject<EntityType<BayerEntity>> BAYER = register("bayer", 
/* 1344 */       EntityType.Builder.m_20704_(BayerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(BayerEntity::new)
/*      */       
/* 1346 */       .m_20699_(0.6F, 1.8F));
/* 1347 */   public static final RegistryObject<EntityType<BulletKnifeEntity>> BULLET_KNIFE = register("bullet_knife", 
/* 1348 */       EntityType.Builder.m_20704_(BulletKnifeEntity::new, MobCategory.MISC).setCustomClientFactory(BulletKnifeEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).m_20699_(0.5F, 0.5F));
/* 1349 */   public static final RegistryObject<EntityType<CursedSpiritGrade320Entity>> CURSED_SPIRIT_GRADE_320 = register("cursed_spirit_grade_320", 
/* 1350 */       EntityType.Builder.m_20704_(CursedSpiritGrade320Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/* 1351 */       .setCustomClientFactory(CursedSpiritGrade320Entity::new)
/*      */       
/* 1353 */       .m_20699_(1.0F, 0.8F));
/* 1354 */   public static final RegistryObject<EntityType<ZeninNobuakiEntity>> ZENIN_NOBUAKI = register("zenin_nobuaki", 
/* 1355 */       EntityType.Builder.m_20704_(ZeninNobuakiEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ZeninNobuakiEntity::new)
/*      */       
/* 1357 */       .m_20699_(0.6F, 1.8F));
/* 1358 */   public static final RegistryObject<EntityType<EntityEyeRantaEntity>> ENTITY_EYE_RANTA = register("entity_eye_ranta", EntityType.Builder.m_20704_(EntityEyeRantaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/* 1359 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityEyeRantaEntity::new).m_20719_().m_20699_(1.5F, 1.5F));
/* 1360 */   public static final RegistryObject<EntityType<EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity>> EIGHT_HANDLED_SWORD_DIVERGENT_SILA_DIVINE_GENERAL_MAHORAGA = register("eight_handled_sword_divergent_sila_divine_general_mahoraga", 
/* 1361 */       EntityType.Builder.m_20704_(EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
/* 1362 */       .setUpdateInterval(3).setCustomClientFactory(EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity::new)
/*      */       
/* 1364 */       .m_20699_(0.8F, 2.0F));
/* 1365 */   public static final RegistryObject<EntityType<CursedSpiritGrade217Entity>> CURSED_SPIRIT_GRADE_217 = register("cursed_spirit_grade_217", 
/* 1366 */       EntityType.Builder.m_20704_(CursedSpiritGrade217Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/* 1367 */       .setCustomClientFactory(CursedSpiritGrade217Entity::new)
/*      */       
/* 1369 */       .m_20699_(1.0F, 3.8F));
/* 1370 */   public static final RegistryObject<EntityType<CursedSpiritGrade013Entity>> CURSED_SPIRIT_GRADE_013 = register("cursed_spirit_grade_013", 
/* 1371 */       EntityType.Builder.m_20704_(CursedSpiritGrade013Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/* 1372 */       .setCustomClientFactory(CursedSpiritGrade013Entity::new)
/*      */       
/* 1374 */       .m_20699_(3.5F, 3.0F));
/* 1375 */   public static final RegistryObject<EntityType<EntityTsuchigumoEntity>> ENTITY_TSUCHIGUMO = register("entity_tsuchigumo", 
/* 1376 */       EntityType.Builder.m_20704_(EntityTsuchigumoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityTsuchigumoEntity::new)
/*      */       
/* 1378 */       .m_20699_(1.6F, 1.0F));
/* 1379 */   public static final RegistryObject<EntityType<CursedSpiritGrade112Entity>> CURSED_SPIRIT_GRADE_112 = register("cursed_spirit_grade_112", 
/* 1380 */       EntityType.Builder.m_20704_(CursedSpiritGrade112Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/* 1381 */       .setCustomClientFactory(CursedSpiritGrade112Entity::new)
/*      */       
/* 1383 */       .m_20699_(1.5F, 2.8F));
/* 1384 */   public static final RegistryObject<EntityType<CursedSpiritGrade014Entity>> CURSED_SPIRIT_GRADE_014 = register("cursed_spirit_grade_014", 
/* 1385 */       EntityType.Builder.m_20704_(CursedSpiritGrade014Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/* 1386 */       .setCustomClientFactory(CursedSpiritGrade014Entity::new)
/*      */       
/* 1388 */       .m_20699_(2.7F, 6.2F));
/* 1389 */   public static final RegistryObject<EntityType<CursedSpiritGrade015Entity>> CURSED_SPIRIT_GRADE_015 = register("cursed_spirit_grade_015", 
/* 1390 */       EntityType.Builder.m_20704_(CursedSpiritGrade015Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)
/* 1391 */       .setCustomClientFactory(CursedSpiritGrade015Entity::new)
/*      */       
/* 1393 */       .m_20699_(0.8F, 3.5F));
/* 1394 */   public static final RegistryObject<EntityType<EntityCrystalEntity>> ENTITY_CRYSTAL = register("entity_crystal", EntityType.Builder.m_20704_(EntityCrystalEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/* 1395 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityCrystalEntity::new).m_20719_().m_20699_(0.625F, 0.625F));
/* 1396 */   public static final RegistryObject<EntityType<ThrowingItemEntity>> THROWING_ITEM = register("throwing_item", EntityType.Builder.m_20704_(ThrowingItemEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
/* 1397 */       .setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ThrowingItemEntity::new).m_20719_().m_20699_(1.0F, 1.0F));
/* 1398 */   public static final RegistryObject<EntityType<EntityAttackStrikeEntity>> ENTITY_ATTACK_STRIKE = register("entity_attack_strike", EntityType.Builder.m_20704_(EntityAttackStrikeEntity::new, MobCategory.MONSTER)
/* 1399 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityAttackStrikeEntity::new).m_20719_().m_20699_(0.5F, 0.5F));
/* 1400 */   public static final RegistryObject<EntityType<MeteorEntity>> METEOR = register("meteor", 
/* 1401 */       EntityType.Builder.m_20704_(MeteorEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MeteorEntity::new).m_20719_().m_20699_(20.0F, 15.0F));
/* 1402 */   public static final RegistryObject<EntityType<EntityGuillotineEntity>> ENTITY_GUILLOTINE = register("entity_guillotine", EntityType.Builder.m_20704_(EntityGuillotineEntity::new, MobCategory.MONSTER)
/* 1403 */       .setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(EntityGuillotineEntity::new).m_20719_().m_20699_(3.0F, 13.0F));
/*      */ 
/*      */ 
/*      */   
/*      */   private static <T extends net.minecraft.world.entity.Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
/* 1408 */     return REGISTRY.register(registryname, () -> entityTypeBuilder.m_20712_(registryname));
/*      */   }
/*      */   
/*      */   @SubscribeEvent
/*      */   public static void init(FMLCommonSetupEvent event) {
/* 1413 */     event.enqueueWork(() -> {
/*      */           FlameArrowEntity.init();
/*      */           EntityMalevolentShrineEntity.init();
/*      */           EntitySkullEntity.init();
/*      */           CursedSpiritGrade31Entity.init();
/*      */           CursedSpiritGrade32Entity.init();
/*      */           CursedSpiritGrade33Entity.init();
/*      */           JogoHeadEntity.init();
/*      */           SoccerPlayerEntity.init();
/*      */           JogoAshEntity.init();
/*      */           Gravestone1Entity.init();
/*      */           Gravestone2Entity.init();
/*      */           EntityBlackFlashEntity.init();
/*      */           StevensonScreenEntity.init();
/*      */           PureLoveCannonEntity.init();
/*      */           DivineDogWhiteEntity.init();
/*      */           DivineDogBlackEntity.init();
/*      */           GreatSerpentEntity.init();
/*      */           MaxElephantEntity.init();
/*      */           MahoragaDogEntity.init();
/*      */           MahoragaFrogEntity.init();
/*      */           RabbitEscapeEntity.init();
/*      */           CursedSpiritGrade34Entity.init();
/*      */           CursedSpiritGrade35Entity.init();
/*      */           RedEntity.init();
/*      */           BlueEntity.init();
/*      */           PurpleEntity.init();
/*      */           PalmTreeEntity.init();
/*      */           CursedSpiritGrade36Entity.init();
/*      */           FrameEntity.init();
/*      */           KechizuEntity.init();
/*      */           SlicingExorcismEntity.init();
/*      */           BloodBallEntity.init();
/*      */           FistEntity.init();
/*      */           CursedSpiritGrade37Entity.init();
/*      */           CrowEntity.init();
/*      */           DomainExpansionEntityEntity.init();
/*      */           CursedSpiritGrade311Entity.init();
/*      */           CursedSpiritGrade38Entity.init();
/*      */           CursedSpiritGrade39Entity.init();
/*      */           CursedSpiritGrade310Entity.init();
/*      */           RockFragmentEntity.init();
/*      */           Toad2Entity.init();
/*      */           WoodenSpear1Entity.init();
/*      */           EntityHandsEntity.init();
/*      */           ThunderImpactEntity.init();
/*      */           EntityWaterEntity.init();
/*      */           PiercingOxEntity.init();
/*      */           RoundDeerEntity.init();
/*      */           UzumakiEntity.init();
/*      */           CursedSpiritGrade312Entity.init();
/*      */           CursedSpiritGrade23Entity.init();
/*      */           EntityTimeCellMoonPalaceEntity.init();
/*      */           CursedSpiritGrade13Entity.init();
/*      */           EntityWater2Entity.init();
/*      */           SeaSerpentMiniEntity.init();
/*      */           GarudaEntity.init();
/*      */           GarudaBallEntity.init();
/*      */           FootEntity.init();
/*      */           EnergyBallWhiteEntity.init();
/*      */           EntityItemEntity.init();
/*      */           EntityMahitoHand3Entity.init();
/*      */           BodyRepelEntity.init();
/*      */           HumanCarEntity.init();
/*      */           EntityJupiterEntity.init();
/*      */           EntityClockEntity.init();
/*      */           EntitySandStoneEntity.init();
/*      */           EntityWombProfusionEntity.init();
/*      */           CursedSpiritGrade24Entity.init();
/*      */           CursedSpiritGrade14Entity.init();
/*      */           CockroachesEntity.init();
/*      */           Killer1Entity.init();
/*      */           EntityProjectionSorceryEntity.init();
/*      */           SeaSerpentEntity.init();
/*      */           EmberInsectEntity.init();
/*      */           JogoEntity.init();
/*      */           BulletSkullEntity.init();
/*      */           CursedSpiritGrade15Entity.init();
/*      */           CursedSpiritGrade22Entity.init();
/*      */           TakadaEntity.init();
/*      */           IceSpearEntity.init();
/*      */           IceSpear2Entity.init();
/*      */           WoodenSpear2Entity.init();
/*      */           CursedSpiritGrade25Entity.init();
/*      */           CursedSpiritGrade02Entity.init();
/*      */           CursedSpiritGrade03Entity.init();
/*      */           CursedSpiritGrade05Entity.init();
/*      */           CursedSpiritGrade16Entity.init();
/*      */           Gravestone3Entity.init();
/*      */           CoffinEntity.init();
/*      */           BathynomusGiganteusEntity.init();
/*      */           MergedBeastAgitoEntity.init();
/*      */           EntityHeartEntity.init();
/*      */           EntityCockroachEggsEntity.init();
/*      */           CursedSpiritGrade313Entity.init();
/*      */           CursedSpiritGrade314Entity.init();
/*      */           CursedSpiritGrade315Entity.init();
/*      */           CursedSpiritGrade316Entity.init();
/*      */           CursedSpiritGrade317Entity.init();
/*      */           CursedSpiritGrade318Entity.init();
/*      */           CursedSpiritGrade26Entity.init();
/*      */           CursedSpiritGrade27Entity.init();
/*      */           CursedSpiritGrade28Entity.init();
/*      */           CursedSpiritGrade29Entity.init();
/*      */           CursedSpiritGrade21Entity.init();
/*      */           EntityDoorEntity.init();
/*      */           FoxFireEntity.init();
/*      */           FlameTigerEntity.init();
/*      */           BlackHoleEntity.init();
/*      */           CursedSpiritGrade17Entity.init();
/*      */           CursedSpiritGrade18Entity.init();
/*      */           EntityScissorsEntity.init();
/*      */           CursedSpiritGrade06Entity.init();
/*      */           CursedSpiritGrade07Entity.init();
/*      */           CursedSpiritGrade08Entity.init();
/*      */           EntityAwajiKnotEntity.init();
/*      */           Gravestone4Entity.init();
/*      */           EntityChimeraShadowGardenEntity.init();
/*      */           Rika2Entity.init();
/*      */           RikaEntity.init();
/*      */           EntityWitnessStandEntity.init();
/*      */           WoodenBall1Entity.init();
/*      */           JudgemanEntity.init();
/*      */           ToadEntity.init();
/*      */           TodoAoiEntity.init();
/*      */           TruckEntity.init();
/*      */           EntityJacobsLadderCircleEntity.init();
/*      */           EntityJacobsLadderAngelEntity.init();
/*      */           EntityTreeEntity.init();
/*      */           EntityUnlimitedVoidEntity.init();
/*      */           EarthenInsectTranceEntity.init();
/*      */           EntityTornadoEntity.init();
/*      */           CockroachLarvaEntity.init();
/*      */           EntityTempleMainEntity.init();
/*      */           UroTakakoEntity.init();
/*      */           OgamiEntity.init();
/*      */           TicketGateEntity.init();
/*      */           EntityDoorsEntity.init();
/*      */           SlotEntity.init();
/*      */           MiguelDancerEntity.init();
/*      */           RozetsuEntity.init();
/*      */           ZeninChojuroEntity.init();
/*      */           EntityJinichiDomain1Entity.init();
/*      */           EntityJinichiDomain2Entity.init();
/*      */           CursedSpiritGrade319Entity.init();
/*      */           CursedSpiritGrade210Entity.init();
/*      */           CursedSpiritGrade211Entity.init();
/*      */           CursedSpiritGrade212Entity.init();
/*      */           MoonDregsEntity.init();
/*      */           EntityHandEntity.init();
/*      */           PandaNormalEntity.init();
/*      */           Doll1Entity.init();
/*      */           EntitySlashEntity.init();
/*      */           EntityBroomEntity.init();
/*      */           ResonanceEntity.init();
/*      */           ShikigamiHeterocephalusGlaberEntity.init();
/*      */           ShikigamiPterosaurEntity.init();
/*      */           DhruvLakdawallaEntity.init();
/*      */           ShikigamiRikaDhruvEntity.init();
/*      */           CursedSpiritGrade110Entity.init();
/*      */           CursedSpiritGrade09Entity.init();
/*      */           TrueSphereEntity.init();
/*      */           EntityThreefoldAfflictionEntity.init();
/*      */           LiquidMetalEntity.init();
/*      */           NeedleEntity.init();
/*      */           CursedSpiritGrade213Entity.init();
/*      */           CursedSpiritGrade214Entity.init();
/*      */           KaichiEntity.init();
/*      */           RyuEntity.init();
/*      */           CursedSpiritGrade321Entity.init();
/*      */           CursedSpiritGrade322Entity.init();
/*      */           CursedSpiritGrade215Entity.init();
/*      */           EntityMalevolentShrine2Entity.init();
/*      */           EntityDomainKugisakiEntity.init();
/*      */           EntityDomainInumakiEntity.init();
/*      */           CursedSpiritGrade111Entity.init();
/*      */           CursedSpiritGrade216Entity.init();
/*      */           RozetsuShikigamiVesselEntity.init();
/*      */           RozetsuShikigamiVessel2Entity.init();
/*      */           CursedSpiritGrade04Entity.init();
/*      */           ItadoriYujiEntity.init();
/*      */           ItadoriYujiShibuyaEntity.init();
/*      */           ItadoriYujiShinjukuEntity.init();
/*      */           FushiguroMegumiEntity.init();
/*      */           FushiguroMegumiShibuyaEntity.init();
/*      */           NobaraKugisakiEntity.init();
/*      */           InumakiTogeEntity.init();
/*      */           ZeninMakiEntity.init();
/*      */           ZeninMakiCullingGameEntity.init();
/*      */           OkkotsuYutaEntity.init();
/*      */           OkkotsuYutaCullingGameEntity.init();
/*      */           HoshiKiraraEntity.init();
/*      */           HakariKinjiEntity.init();
/*      */           YagaMasamichiEntity.init();
/*      */           KusakabeAtsuyaEntity.init();
/*      */           MiwaKasumiEntity.init();
/*      */           NishimiyaMomoEntity.init();
/*      */           KamoNoritoshiEntity.init();
/*      */           MechamaruEntity.init();
/*      */           GetoSuguruEntity.init();
/*      */           GetoSuguruCurseUserEntity.init();
/*      */           KenjakuEntity.init();
/*      */           GojoSatoruSchoolDaysEntity.init();
/*      */           GojoSatoruEntity.init();
/*      */           JujutsuSorcererEntity.init();
/*      */           MeiMeiEntity.init();
/*      */           NanamiKentoEntity.init();
/*      */           TsukumoYukiEntity.init();
/*      */           InoTakumaEntity.init();
/*      */           ZeninNaobitoEntity.init();
/*      */           ZeninNaoyaEntity.init();
/*      */           ZeninJinichiEntity.init();
/*      */           ZeninOgiEntity.init();
/*      */           YoshinoJunpeiEntity.init();
/*      */           ZeninRantaEntity.init();
/*      */           KukuruEntity.init();
/*      */           FushiguroTojiEntity.init();
/*      */           FushiguroTojiBugEntity.init();
/*      */           CursedSpiritGrade01Entity.init();
/*      */           CurseUserEntity.init();
/*      */           CurseUser1Entity.init();
/*      */           QEntity.init();
/*      */           MimikoEntity.init();
/*      */           NanakoEntity.init();
/*      */           NegiToshihisaEntity.init();
/*      */           LarueEntity.init();
/*      */           MiguelEntity.init();
/*      */           KumiyaJuzoEntity.init();
/*      */           AwasakaJiroEntity.init();
/*      */           HanamiEntity.init();
/*      */           MahitoEntity.init();
/*      */           UraumeEntity.init();
/*      */           SukunaEntity.init();
/*      */           SukunaFushiguroEntity.init();
/*      */           SukunaPerfectEntity.init();
/*      */           EsoEntity.init();
/*      */           ChosoEntity.init();
/*      */           HabaEntity.init();
/*      */           HanyuEntity.init();
/*      */           TakabaFumihikoEntity.init();
/*      */           HigurumaHiromiEntity.init();
/*      */           CharlesBernardEntity.init();
/*      */           IshigoriRyuEntity.init();
/*      */           KashimoHajimeEntity.init();
/*      */           KurusuHanaEntity.init();
/*      */           HazenokiEntity.init();
/*      */           ReggieStarEntity.init();
/*      */           DaidoHaganeEntity.init();
/*      */           MiyoRokujushiEntity.init();
/*      */           YorozuEntity.init();
/*      */           RozetsuShikigamiEntity.init();
/*      */           TransfiguredHumanEntity.init();
/*      */           PolymorphicSoulIsomerEntity.init();
/*      */           ZeninNaoyaCursedSpiritEntity.init();
/*      */           DagonEntity.init();
/*      */           ShigemoHarutaEntity.init();
/*      */           EntityAttackSlashEntity.init();
/*      */           EntityAttackSweepEntity.init();
/*      */           OrcasanEntity.init();
/*      */           EntityTreeHanamiEntity.init();
/*      */           EntityRozetsuDomainEntity.init();
/*      */           DivineDogTotalityEntity.init();
/*      */           NueEntity.init();
/*      */           TigerFuneralEntity.init();
/*      */           EntityCrackEntity.init();
/*      */           CursedSpiritGrade010Entity.init();
/*      */           ProjectileSlashEntity.init();
/*      */           CarEntity.init();
/*      */           CursedSpiritGrade323Entity.init();
/*      */           HanakoHandEntity.init();
/*      */           CursedSpiritGrade19Entity.init();
/*      */           CursedSpiritGrade12Entity.init();
/*      */           CursedSpiritGrade011Entity.init();
/*      */           CursedSpiritGrade012Entity.init();
/*      */           CursedSpiritGrade11Entity.init();
/*      */           EntityImpactWaveEntity.init();
/*      */           EntityReceiptEntity.init();
/*      */           EntityHouseEntity.init();
/*      */           SudaManamiEntity.init();
/*      */           BayerEntity.init();
/*      */           CursedSpiritGrade320Entity.init();
/*      */           ZeninNobuakiEntity.init();
/*      */           EntityEyeRantaEntity.init();
/*      */           EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.init();
/*      */           CursedSpiritGrade217Entity.init();
/*      */           CursedSpiritGrade013Entity.init();
/*      */           EntityTsuchigumoEntity.init();
/*      */           CursedSpiritGrade112Entity.init();
/*      */           CursedSpiritGrade014Entity.init();
/*      */           CursedSpiritGrade015Entity.init();
/*      */           EntityCrystalEntity.init();
/*      */           ThrowingItemEntity.init();
/*      */           EntityAttackStrikeEntity.init();
/*      */           MeteorEntity.init();
/*      */           EntityGuillotineEntity.init();
/*      */         });
/*      */   }
/*      */   
/*      */   @SubscribeEvent
/*      */   public static void registerAttributes(EntityAttributeCreationEvent event) {
/* 1713 */     event.put((EntityType)FLAME_ARROW.get(), FlameArrowEntity.createAttributes().m_22265_());
/* 1714 */     event.put((EntityType)ENTITY_MALEVOLENT_SHRINE.get(), EntityMalevolentShrineEntity.createAttributes().m_22265_());
/* 1715 */     event.put((EntityType)ENTITY_SKULL.get(), EntitySkullEntity.createAttributes().m_22265_());
/* 1716 */     event.put((EntityType)CURSED_SPIRIT_GRADE_31.get(), CursedSpiritGrade31Entity.createAttributes().m_22265_());
/* 1717 */     event.put((EntityType)CURSED_SPIRIT_GRADE_32.get(), CursedSpiritGrade32Entity.createAttributes().m_22265_());
/* 1718 */     event.put((EntityType)CURSED_SPIRIT_GRADE_33.get(), CursedSpiritGrade33Entity.createAttributes().m_22265_());
/* 1719 */     event.put((EntityType)JOGO_HEAD.get(), JogoHeadEntity.createAttributes().m_22265_());
/* 1720 */     event.put((EntityType)SOCCER_PLAYER.get(), SoccerPlayerEntity.createAttributes().m_22265_());
/* 1721 */     event.put((EntityType)JOGO_ASH.get(), JogoAshEntity.createAttributes().m_22265_());
/* 1722 */     event.put((EntityType)GRAVESTONE_1.get(), Gravestone1Entity.createAttributes().m_22265_());
/* 1723 */     event.put((EntityType)GRAVESTONE_2.get(), Gravestone2Entity.createAttributes().m_22265_());
/* 1724 */     event.put((EntityType)ENTITY_BLACK_FLASH.get(), EntityBlackFlashEntity.createAttributes().m_22265_());
/* 1725 */     event.put((EntityType)STEVENSON_SCREEN.get(), StevensonScreenEntity.createAttributes().m_22265_());
/* 1726 */     event.put((EntityType)PURE_LOVE_CANNON.get(), PureLoveCannonEntity.createAttributes().m_22265_());
/* 1727 */     event.put((EntityType)DIVINE_DOG_WHITE.get(), DivineDogWhiteEntity.createAttributes().m_22265_());
/* 1728 */     event.put((EntityType)DIVINE_DOG_BLACK.get(), DivineDogBlackEntity.createAttributes().m_22265_());
/* 1729 */     event.put((EntityType)GREAT_SERPENT.get(), GreatSerpentEntity.createAttributes().m_22265_());
/* 1730 */     event.put((EntityType)MAX_ELEPHANT.get(), MaxElephantEntity.createAttributes().m_22265_());
/* 1731 */     event.put((EntityType)MAHORAGA_DOG.get(), MahoragaDogEntity.createAttributes().m_22265_());
/* 1732 */     event.put((EntityType)MAHORAGA_FROG.get(), MahoragaFrogEntity.createAttributes().m_22265_());
/* 1733 */     event.put((EntityType)RABBIT_ESCAPE.get(), RabbitEscapeEntity.createAttributes().m_22265_());
/* 1734 */     event.put((EntityType)CURSED_SPIRIT_GRADE_34.get(), CursedSpiritGrade34Entity.createAttributes().m_22265_());
/* 1735 */     event.put((EntityType)CURSED_SPIRIT_GRADE_35.get(), CursedSpiritGrade35Entity.createAttributes().m_22265_());
/* 1736 */     event.put((EntityType)RED.get(), RedEntity.createAttributes().m_22265_());
/* 1737 */     event.put((EntityType)BLUE.get(), BlueEntity.createAttributes().m_22265_());
/* 1738 */     event.put((EntityType)PURPLE.get(), PurpleEntity.createAttributes().m_22265_());
/* 1739 */     event.put((EntityType)PALM_TREE.get(), PalmTreeEntity.createAttributes().m_22265_());
/* 1740 */     event.put((EntityType)CURSED_SPIRIT_GRADE_36.get(), CursedSpiritGrade36Entity.createAttributes().m_22265_());
/* 1741 */     event.put((EntityType)FRAME.get(), FrameEntity.createAttributes().m_22265_());
/* 1742 */     event.put((EntityType)KECHIZU.get(), KechizuEntity.createAttributes().m_22265_());
/* 1743 */     event.put((EntityType)SLICING_EXORCISM.get(), SlicingExorcismEntity.createAttributes().m_22265_());
/* 1744 */     event.put((EntityType)BLOOD_BALL.get(), BloodBallEntity.createAttributes().m_22265_());
/* 1745 */     event.put((EntityType)FIST.get(), FistEntity.createAttributes().m_22265_());
/* 1746 */     event.put((EntityType)CURSED_SPIRIT_GRADE_37.get(), CursedSpiritGrade37Entity.createAttributes().m_22265_());
/* 1747 */     event.put((EntityType)CROW.get(), CrowEntity.createAttributes().m_22265_());
/* 1748 */     event.put((EntityType)DOMAIN_EXPANSION_ENTITY.get(), DomainExpansionEntityEntity.createAttributes().m_22265_());
/* 1749 */     event.put((EntityType)CURSED_SPIRIT_GRADE_311.get(), CursedSpiritGrade311Entity.createAttributes().m_22265_());
/* 1750 */     event.put((EntityType)CURSED_SPIRIT_GRADE_38.get(), CursedSpiritGrade38Entity.createAttributes().m_22265_());
/* 1751 */     event.put((EntityType)CURSED_SPIRIT_GRADE_39.get(), CursedSpiritGrade39Entity.createAttributes().m_22265_());
/* 1752 */     event.put((EntityType)CURSED_SPIRIT_GRADE_310.get(), CursedSpiritGrade310Entity.createAttributes().m_22265_());
/* 1753 */     event.put((EntityType)ROCK_FRAGMENT.get(), RockFragmentEntity.createAttributes().m_22265_());
/* 1754 */     event.put((EntityType)TOAD_2.get(), Toad2Entity.createAttributes().m_22265_());
/* 1755 */     event.put((EntityType)WOODEN_SPEAR_1.get(), WoodenSpear1Entity.createAttributes().m_22265_());
/* 1756 */     event.put((EntityType)ENTITY_HANDS.get(), EntityHandsEntity.createAttributes().m_22265_());
/* 1757 */     event.put((EntityType)THUNDER_IMPACT.get(), ThunderImpactEntity.createAttributes().m_22265_());
/* 1758 */     event.put((EntityType)ENTITY_WATER.get(), EntityWaterEntity.createAttributes().m_22265_());
/* 1759 */     event.put((EntityType)PIERCING_OX.get(), PiercingOxEntity.createAttributes().m_22265_());
/* 1760 */     event.put((EntityType)ROUND_DEER.get(), RoundDeerEntity.createAttributes().m_22265_());
/* 1761 */     event.put((EntityType)UZUMAKI.get(), UzumakiEntity.createAttributes().m_22265_());
/* 1762 */     event.put((EntityType)CURSED_SPIRIT_GRADE_312.get(), CursedSpiritGrade312Entity.createAttributes().m_22265_());
/* 1763 */     event.put((EntityType)CURSED_SPIRIT_GRADE_23.get(), CursedSpiritGrade23Entity.createAttributes().m_22265_());
/* 1764 */     event.put((EntityType)ENTITY_TIME_CELL_MOON_PALACE.get(), EntityTimeCellMoonPalaceEntity.createAttributes().m_22265_());
/* 1765 */     event.put((EntityType)CURSED_SPIRIT_GRADE_13.get(), CursedSpiritGrade13Entity.createAttributes().m_22265_());
/* 1766 */     event.put((EntityType)ENTITY_WATER_2.get(), EntityWater2Entity.createAttributes().m_22265_());
/* 1767 */     event.put((EntityType)SEA_SERPENT_MINI.get(), SeaSerpentMiniEntity.createAttributes().m_22265_());
/* 1768 */     event.put((EntityType)GARUDA.get(), GarudaEntity.createAttributes().m_22265_());
/* 1769 */     event.put((EntityType)GARUDA_BALL.get(), GarudaBallEntity.createAttributes().m_22265_());
/* 1770 */     event.put((EntityType)FOOT.get(), FootEntity.createAttributes().m_22265_());
/* 1771 */     event.put((EntityType)ENERGY_BALL_WHITE.get(), EnergyBallWhiteEntity.createAttributes().m_22265_());
/* 1772 */     event.put((EntityType)ENTITY_ITEM.get(), EntityItemEntity.createAttributes().m_22265_());
/* 1773 */     event.put((EntityType)ENTITY_MAHITO_HAND_3.get(), EntityMahitoHand3Entity.createAttributes().m_22265_());
/* 1774 */     event.put((EntityType)BODY_REPEL.get(), BodyRepelEntity.createAttributes().m_22265_());
/* 1775 */     event.put((EntityType)HUMAN_CAR.get(), HumanCarEntity.createAttributes().m_22265_());
/* 1776 */     event.put((EntityType)ENTITY_JUPITER.get(), EntityJupiterEntity.createAttributes().m_22265_());
/* 1777 */     event.put((EntityType)ENTITY_CLOCK.get(), EntityClockEntity.createAttributes().m_22265_());
/* 1778 */     event.put((EntityType)ENTITY_SAND_STONE.get(), EntitySandStoneEntity.createAttributes().m_22265_());
/* 1779 */     event.put((EntityType)ENTITY_WOMB_PROFUSION.get(), EntityWombProfusionEntity.createAttributes().m_22265_());
/* 1780 */     event.put((EntityType)CURSED_SPIRIT_GRADE_24.get(), CursedSpiritGrade24Entity.createAttributes().m_22265_());
/* 1781 */     event.put((EntityType)CURSED_SPIRIT_GRADE_14.get(), CursedSpiritGrade14Entity.createAttributes().m_22265_());
/* 1782 */     event.put((EntityType)COCKROACHES.get(), CockroachesEntity.createAttributes().m_22265_());
/* 1783 */     event.put((EntityType)KILLER_1.get(), Killer1Entity.createAttributes().m_22265_());
/* 1784 */     event.put((EntityType)ENTITY_PROJECTION_SORCERY.get(), EntityProjectionSorceryEntity.createAttributes().m_22265_());
/* 1785 */     event.put((EntityType)SEA_SERPENT.get(), SeaSerpentEntity.createAttributes().m_22265_());
/* 1786 */     event.put((EntityType)EMBER_INSECT.get(), EmberInsectEntity.createAttributes().m_22265_());
/* 1787 */     event.put((EntityType)JOGO.get(), JogoEntity.createAttributes().m_22265_());
/* 1788 */     event.put((EntityType)BULLET_SKULL.get(), BulletSkullEntity.createAttributes().m_22265_());
/* 1789 */     event.put((EntityType)CURSED_SPIRIT_GRADE_15.get(), CursedSpiritGrade15Entity.createAttributes().m_22265_());
/* 1790 */     event.put((EntityType)CURSED_SPIRIT_GRADE_22.get(), CursedSpiritGrade22Entity.createAttributes().m_22265_());
/* 1791 */     event.put((EntityType)TAKADA.get(), TakadaEntity.createAttributes().m_22265_());
/* 1792 */     event.put((EntityType)ICE_SPEAR.get(), IceSpearEntity.createAttributes().m_22265_());
/* 1793 */     event.put((EntityType)ICE_SPEAR_2.get(), IceSpear2Entity.createAttributes().m_22265_());
/* 1794 */     event.put((EntityType)WOODEN_SPEAR_2.get(), WoodenSpear2Entity.createAttributes().m_22265_());
/* 1795 */     event.put((EntityType)CURSED_SPIRIT_GRADE_25.get(), CursedSpiritGrade25Entity.createAttributes().m_22265_());
/* 1796 */     event.put((EntityType)CURSED_SPIRIT_GRADE_02.get(), CursedSpiritGrade02Entity.createAttributes().m_22265_());
/* 1797 */     event.put((EntityType)CURSED_SPIRIT_GRADE_03.get(), CursedSpiritGrade03Entity.createAttributes().m_22265_());
/* 1798 */     event.put((EntityType)CURSED_SPIRIT_GRADE_05.get(), CursedSpiritGrade05Entity.createAttributes().m_22265_());
/* 1799 */     event.put((EntityType)CURSED_SPIRIT_GRADE_16.get(), CursedSpiritGrade16Entity.createAttributes().m_22265_());
/* 1800 */     event.put((EntityType)GRAVESTONE_3.get(), Gravestone3Entity.createAttributes().m_22265_());
/* 1801 */     event.put((EntityType)COFFIN.get(), CoffinEntity.createAttributes().m_22265_());
/* 1802 */     event.put((EntityType)BATHYNOMUS_GIGANTEUS.get(), BathynomusGiganteusEntity.createAttributes().m_22265_());
/* 1803 */     event.put((EntityType)MERGED_BEAST_AGITO.get(), MergedBeastAgitoEntity.createAttributes().m_22265_());
/* 1804 */     event.put((EntityType)ENTITY_HEART.get(), EntityHeartEntity.createAttributes().m_22265_());
/* 1805 */     event.put((EntityType)ENTITY_COCKROACH_EGGS.get(), EntityCockroachEggsEntity.createAttributes().m_22265_());
/* 1806 */     event.put((EntityType)CURSED_SPIRIT_GRADE_313.get(), CursedSpiritGrade313Entity.createAttributes().m_22265_());
/* 1807 */     event.put((EntityType)CURSED_SPIRIT_GRADE_314.get(), CursedSpiritGrade314Entity.createAttributes().m_22265_());
/* 1808 */     event.put((EntityType)CURSED_SPIRIT_GRADE_315.get(), CursedSpiritGrade315Entity.createAttributes().m_22265_());
/* 1809 */     event.put((EntityType)CURSED_SPIRIT_GRADE_316.get(), CursedSpiritGrade316Entity.createAttributes().m_22265_());
/* 1810 */     event.put((EntityType)CURSED_SPIRIT_GRADE_317.get(), CursedSpiritGrade317Entity.createAttributes().m_22265_());
/* 1811 */     event.put((EntityType)CURSED_SPIRIT_GRADE_318.get(), CursedSpiritGrade318Entity.createAttributes().m_22265_());
/* 1812 */     event.put((EntityType)CURSED_SPIRIT_GRADE_26.get(), CursedSpiritGrade26Entity.createAttributes().m_22265_());
/* 1813 */     event.put((EntityType)CURSED_SPIRIT_GRADE_27.get(), CursedSpiritGrade27Entity.createAttributes().m_22265_());
/* 1814 */     event.put((EntityType)CURSED_SPIRIT_GRADE_28.get(), CursedSpiritGrade28Entity.createAttributes().m_22265_());
/* 1815 */     event.put((EntityType)CURSED_SPIRIT_GRADE_29.get(), CursedSpiritGrade29Entity.createAttributes().m_22265_());
/* 1816 */     event.put((EntityType)CURSED_SPIRIT_GRADE_21.get(), CursedSpiritGrade21Entity.createAttributes().m_22265_());
/* 1817 */     event.put((EntityType)ENTITY_DOOR.get(), EntityDoorEntity.createAttributes().m_22265_());
/* 1818 */     event.put((EntityType)FOX_FIRE.get(), FoxFireEntity.createAttributes().m_22265_());
/* 1819 */     event.put((EntityType)FLAME_TIGER.get(), FlameTigerEntity.createAttributes().m_22265_());
/* 1820 */     event.put((EntityType)BLACK_HOLE.get(), BlackHoleEntity.createAttributes().m_22265_());
/* 1821 */     event.put((EntityType)CURSED_SPIRIT_GRADE_17.get(), CursedSpiritGrade17Entity.createAttributes().m_22265_());
/* 1822 */     event.put((EntityType)CURSED_SPIRIT_GRADE_18.get(), CursedSpiritGrade18Entity.createAttributes().m_22265_());
/* 1823 */     event.put((EntityType)ENTITY_SCISSORS.get(), EntityScissorsEntity.createAttributes().m_22265_());
/* 1824 */     event.put((EntityType)CURSED_SPIRIT_GRADE_06.get(), CursedSpiritGrade06Entity.createAttributes().m_22265_());
/* 1825 */     event.put((EntityType)CURSED_SPIRIT_GRADE_07.get(), CursedSpiritGrade07Entity.createAttributes().m_22265_());
/* 1826 */     event.put((EntityType)CURSED_SPIRIT_GRADE_08.get(), CursedSpiritGrade08Entity.createAttributes().m_22265_());
/* 1827 */     event.put((EntityType)ENTITY_AWAJI_KNOT.get(), EntityAwajiKnotEntity.createAttributes().m_22265_());
/* 1828 */     event.put((EntityType)GRAVESTONE_4.get(), Gravestone4Entity.createAttributes().m_22265_());
/* 1829 */     event.put((EntityType)ENTITY_CHIMERA_SHADOW_GARDEN.get(), EntityChimeraShadowGardenEntity.createAttributes().m_22265_());
/* 1830 */     event.put((EntityType)RIKA_2.get(), Rika2Entity.createAttributes().m_22265_());
/* 1831 */     event.put((EntityType)RIKA.get(), RikaEntity.createAttributes().m_22265_());
/* 1832 */     event.put((EntityType)ENTITY_WITNESS_STAND.get(), EntityWitnessStandEntity.createAttributes().m_22265_());
/* 1833 */     event.put((EntityType)WOODEN_BALL_1.get(), WoodenBall1Entity.createAttributes().m_22265_());
/* 1834 */     event.put((EntityType)JUDGEMAN.get(), JudgemanEntity.createAttributes().m_22265_());
/* 1835 */     event.put((EntityType)TOAD.get(), ToadEntity.createAttributes().m_22265_());
/* 1836 */     event.put((EntityType)TODO_AOI.get(), TodoAoiEntity.createAttributes().m_22265_());
/* 1837 */     event.put((EntityType)TRUCK.get(), TruckEntity.createAttributes().m_22265_());
/* 1838 */     event.put((EntityType)ENTITY_JACOBS_LADDER_CIRCLE.get(), EntityJacobsLadderCircleEntity.createAttributes().m_22265_());
/* 1839 */     event.put((EntityType)ENTITY_JACOBS_LADDER_ANGEL.get(), EntityJacobsLadderAngelEntity.createAttributes().m_22265_());
/* 1840 */     event.put((EntityType)ENTITY_TREE.get(), EntityTreeEntity.createAttributes().m_22265_());
/* 1841 */     event.put((EntityType)ENTITY_UNLIMITED_VOID.get(), EntityUnlimitedVoidEntity.createAttributes().m_22265_());
/* 1842 */     event.put((EntityType)EARTHEN_INSECT_TRANCE.get(), EarthenInsectTranceEntity.createAttributes().m_22265_());
/* 1843 */     event.put((EntityType)ENTITY_TORNADO.get(), EntityTornadoEntity.createAttributes().m_22265_());
/* 1844 */     event.put((EntityType)COCKROACH_LARVA.get(), CockroachLarvaEntity.createAttributes().m_22265_());
/* 1845 */     event.put((EntityType)ENTITY_TEMPLE_MAIN.get(), EntityTempleMainEntity.createAttributes().m_22265_());
/* 1846 */     event.put((EntityType)URO_TAKAKO.get(), UroTakakoEntity.createAttributes().m_22265_());
/* 1847 */     event.put((EntityType)OGAMI.get(), OgamiEntity.createAttributes().m_22265_());
/* 1848 */     event.put((EntityType)TICKET_GATE.get(), TicketGateEntity.createAttributes().m_22265_());
/* 1849 */     event.put((EntityType)ENTITY_DOORS.get(), EntityDoorsEntity.createAttributes().m_22265_());
/* 1850 */     event.put((EntityType)SLOT.get(), SlotEntity.createAttributes().m_22265_());
/* 1851 */     event.put((EntityType)MIGUEL_DANCER.get(), MiguelDancerEntity.createAttributes().m_22265_());
/* 1852 */     event.put((EntityType)ROZETSU.get(), RozetsuEntity.createAttributes().m_22265_());
/* 1853 */     event.put((EntityType)ZENIN_CHOJURO.get(), ZeninChojuroEntity.createAttributes().m_22265_());
/* 1854 */     event.put((EntityType)ENTITY_JINICHI_DOMAIN_1.get(), EntityJinichiDomain1Entity.createAttributes().m_22265_());
/* 1855 */     event.put((EntityType)ENTITY_JINICHI_DOMAIN_2.get(), EntityJinichiDomain2Entity.createAttributes().m_22265_());
/* 1856 */     event.put((EntityType)CURSED_SPIRIT_GRADE_319.get(), CursedSpiritGrade319Entity.createAttributes().m_22265_());
/* 1857 */     event.put((EntityType)CURSED_SPIRIT_GRADE_210.get(), CursedSpiritGrade210Entity.createAttributes().m_22265_());
/* 1858 */     event.put((EntityType)CURSED_SPIRIT_GRADE_211.get(), CursedSpiritGrade211Entity.createAttributes().m_22265_());
/* 1859 */     event.put((EntityType)CURSED_SPIRIT_GRADE_212.get(), CursedSpiritGrade212Entity.createAttributes().m_22265_());
/* 1860 */     event.put((EntityType)MOON_DREGS.get(), MoonDregsEntity.createAttributes().m_22265_());
/* 1861 */     event.put((EntityType)ENTITY_HAND.get(), EntityHandEntity.createAttributes().m_22265_());
/* 1862 */     event.put((EntityType)PANDA_NORMAL.get(), PandaNormalEntity.createAttributes().m_22265_());
/* 1863 */     event.put((EntityType)DOLL_1.get(), Doll1Entity.createAttributes().m_22265_());
/* 1864 */     event.put((EntityType)ENTITY_SLASH.get(), EntitySlashEntity.createAttributes().m_22265_());
/* 1865 */     event.put((EntityType)ENTITY_BROOM.get(), EntityBroomEntity.createAttributes().m_22265_());
/* 1866 */     event.put((EntityType)RESONANCE.get(), ResonanceEntity.createAttributes().m_22265_());
/* 1867 */     event.put((EntityType)SHIKIGAMI_HETEROCEPHALUS_GLABER.get(), ShikigamiHeterocephalusGlaberEntity.createAttributes().m_22265_());
/* 1868 */     event.put((EntityType)SHIKIGAMI_PTEROSAUR.get(), ShikigamiPterosaurEntity.createAttributes().m_22265_());
/* 1869 */     event.put((EntityType)DHRUV_LAKDAWALLA.get(), DhruvLakdawallaEntity.createAttributes().m_22265_());
/* 1870 */     event.put((EntityType)SHIKIGAMI_RIKA_DHRUV.get(), ShikigamiRikaDhruvEntity.createAttributes().m_22265_());
/* 1871 */     event.put((EntityType)CURSED_SPIRIT_GRADE_110.get(), CursedSpiritGrade110Entity.createAttributes().m_22265_());
/* 1872 */     event.put((EntityType)CURSED_SPIRIT_GRADE_09.get(), CursedSpiritGrade09Entity.createAttributes().m_22265_());
/* 1873 */     event.put((EntityType)TRUE_SPHERE.get(), TrueSphereEntity.createAttributes().m_22265_());
/* 1874 */     event.put((EntityType)ENTITY_THREEFOLD_AFFLICTION.get(), EntityThreefoldAfflictionEntity.createAttributes().m_22265_());
/* 1875 */     event.put((EntityType)LIQUID_METAL.get(), LiquidMetalEntity.createAttributes().m_22265_());
/* 1876 */     event.put((EntityType)NEEDLE.get(), NeedleEntity.createAttributes().m_22265_());
/* 1877 */     event.put((EntityType)CURSED_SPIRIT_GRADE_213.get(), CursedSpiritGrade213Entity.createAttributes().m_22265_());
/* 1878 */     event.put((EntityType)CURSED_SPIRIT_GRADE_214.get(), CursedSpiritGrade214Entity.createAttributes().m_22265_());
/* 1879 */     event.put((EntityType)KAICHI.get(), KaichiEntity.createAttributes().m_22265_());
/* 1880 */     event.put((EntityType)RYU.get(), RyuEntity.createAttributes().m_22265_());
/* 1881 */     event.put((EntityType)CURSED_SPIRIT_GRADE_321.get(), CursedSpiritGrade321Entity.createAttributes().m_22265_());
/* 1882 */     event.put((EntityType)CURSED_SPIRIT_GRADE_322.get(), CursedSpiritGrade322Entity.createAttributes().m_22265_());
/* 1883 */     event.put((EntityType)CURSED_SPIRIT_GRADE_215.get(), CursedSpiritGrade215Entity.createAttributes().m_22265_());
/* 1884 */     event.put((EntityType)ENTITY_MALEVOLENT_SHRINE_2.get(), EntityMalevolentShrine2Entity.createAttributes().m_22265_());
/* 1885 */     event.put((EntityType)ENTITY_DOMAIN_KUGISAKI.get(), EntityDomainKugisakiEntity.createAttributes().m_22265_());
/* 1886 */     event.put((EntityType)ENTITY_DOMAIN_INUMAKI.get(), EntityDomainInumakiEntity.createAttributes().m_22265_());
/* 1887 */     event.put((EntityType)CURSED_SPIRIT_GRADE_111.get(), CursedSpiritGrade111Entity.createAttributes().m_22265_());
/* 1888 */     event.put((EntityType)CURSED_SPIRIT_GRADE_216.get(), CursedSpiritGrade216Entity.createAttributes().m_22265_());
/* 1889 */     event.put((EntityType)ROZETSU_SHIKIGAMI_VESSEL.get(), RozetsuShikigamiVesselEntity.createAttributes().m_22265_());
/* 1890 */     event.put((EntityType)ROZETSU_SHIKIGAMI_VESSEL_2.get(), RozetsuShikigamiVessel2Entity.createAttributes().m_22265_());
/* 1891 */     event.put((EntityType)CURSED_SPIRIT_GRADE_04.get(), CursedSpiritGrade04Entity.createAttributes().m_22265_());
/* 1892 */     event.put((EntityType)ITADORI_YUJI.get(), ItadoriYujiEntity.createAttributes().m_22265_());
/* 1893 */     event.put((EntityType)ITADORI_YUJI_SHIBUYA.get(), ItadoriYujiShibuyaEntity.createAttributes().m_22265_());
/* 1894 */     event.put((EntityType)ITADORI_YUJI_SHINJUKU.get(), ItadoriYujiShinjukuEntity.createAttributes().m_22265_());
/* 1895 */     event.put((EntityType)FUSHIGURO_MEGUMI.get(), FushiguroMegumiEntity.createAttributes().m_22265_());
/* 1896 */     event.put((EntityType)FUSHIGURO_MEGUMI_SHIBUYA.get(), FushiguroMegumiShibuyaEntity.createAttributes().m_22265_());
/* 1897 */     event.put((EntityType)NOBARA_KUGISAKI.get(), NobaraKugisakiEntity.createAttributes().m_22265_());
/* 1898 */     event.put((EntityType)INUMAKI_TOGE.get(), InumakiTogeEntity.createAttributes().m_22265_());
/* 1899 */     event.put((EntityType)ZENIN_MAKI.get(), ZeninMakiEntity.createAttributes().m_22265_());
/* 1900 */     event.put((EntityType)ZENIN_MAKI_CULLING_GAME.get(), ZeninMakiCullingGameEntity.createAttributes().m_22265_());
/* 1901 */     event.put((EntityType)OKKOTSU_YUTA.get(), OkkotsuYutaEntity.createAttributes().m_22265_());
/* 1902 */     event.put((EntityType)OKKOTSU_YUTA_CULLING_GAME.get(), OkkotsuYutaCullingGameEntity.createAttributes().m_22265_());
/* 1903 */     event.put((EntityType)HOSHI_KIRARA.get(), HoshiKiraraEntity.createAttributes().m_22265_());
/* 1904 */     event.put((EntityType)HAKARI_KINJI.get(), HakariKinjiEntity.createAttributes().m_22265_());
/* 1905 */     event.put((EntityType)YAGA_MASAMICHI.get(), YagaMasamichiEntity.createAttributes().m_22265_());
/* 1906 */     event.put((EntityType)KUSAKABE_ATSUYA.get(), KusakabeAtsuyaEntity.createAttributes().m_22265_());
/* 1907 */     event.put((EntityType)MIWA_KASUMI.get(), MiwaKasumiEntity.createAttributes().m_22265_());
/* 1908 */     event.put((EntityType)NISHIMIYA_MOMO.get(), NishimiyaMomoEntity.createAttributes().m_22265_());
/* 1909 */     event.put((EntityType)KAMO_NORITOSHI.get(), KamoNoritoshiEntity.createAttributes().m_22265_());
/* 1910 */     event.put((EntityType)MECHAMARU.get(), MechamaruEntity.createAttributes().m_22265_());
/* 1911 */     event.put((EntityType)GETO_SUGURU.get(), GetoSuguruEntity.createAttributes().m_22265_());
/* 1912 */     event.put((EntityType)GETO_SUGURU_CURSE_USER.get(), GetoSuguruCurseUserEntity.createAttributes().m_22265_());
/* 1913 */     event.put((EntityType)KENJAKU.get(), KenjakuEntity.createAttributes().m_22265_());
/* 1914 */     event.put((EntityType)GOJO_SATORU_SCHOOL_DAYS.get(), GojoSatoruSchoolDaysEntity.createAttributes().m_22265_());
/* 1915 */     event.put((EntityType)GOJO_SATORU.get(), GojoSatoruEntity.createAttributes().m_22265_());
/* 1916 */     event.put((EntityType)JUJUTSU_SORCERER.get(), JujutsuSorcererEntity.createAttributes().m_22265_());
/* 1917 */     event.put((EntityType)MEI_MEI.get(), MeiMeiEntity.createAttributes().m_22265_());
/* 1918 */     event.put((EntityType)NANAMI_KENTO.get(), NanamiKentoEntity.createAttributes().m_22265_());
/* 1919 */     event.put((EntityType)TSUKUMO_YUKI.get(), TsukumoYukiEntity.createAttributes().m_22265_());
/* 1920 */     event.put((EntityType)INO_TAKUMA.get(), InoTakumaEntity.createAttributes().m_22265_());
/* 1921 */     event.put((EntityType)ZENIN_NAOBITO.get(), ZeninNaobitoEntity.createAttributes().m_22265_());
/* 1922 */     event.put((EntityType)ZENIN_NAOYA.get(), ZeninNaoyaEntity.createAttributes().m_22265_());
/* 1923 */     event.put((EntityType)ZENIN_JINICHI.get(), ZeninJinichiEntity.createAttributes().m_22265_());
/* 1924 */     event.put((EntityType)ZENIN_OGI.get(), ZeninOgiEntity.createAttributes().m_22265_());
/* 1925 */     event.put((EntityType)YOSHINO_JUNPEI.get(), YoshinoJunpeiEntity.createAttributes().m_22265_());
/* 1926 */     event.put((EntityType)ZENIN_RANTA.get(), ZeninRantaEntity.createAttributes().m_22265_());
/* 1927 */     event.put((EntityType)KUKURU.get(), KukuruEntity.createAttributes().m_22265_());
/* 1928 */     event.put((EntityType)FUSHIGURO_TOJI.get(), FushiguroTojiEntity.createAttributes().m_22265_());
/* 1929 */     event.put((EntityType)FUSHIGURO_TOJI_BUG.get(), FushiguroTojiBugEntity.createAttributes().m_22265_());
/* 1930 */     event.put((EntityType)CURSED_SPIRIT_GRADE_01.get(), CursedSpiritGrade01Entity.createAttributes().m_22265_());
/* 1931 */     event.put((EntityType)CURSE_USER.get(), CurseUserEntity.createAttributes().m_22265_());
/* 1932 */     event.put((EntityType)CURSE_USER_1.get(), CurseUser1Entity.createAttributes().m_22265_());
/* 1933 */     event.put((EntityType)Q.get(), QEntity.createAttributes().m_22265_());
/* 1934 */     event.put((EntityType)MIMIKO.get(), MimikoEntity.createAttributes().m_22265_());
/* 1935 */     event.put((EntityType)NANAKO.get(), NanakoEntity.createAttributes().m_22265_());
/* 1936 */     event.put((EntityType)NEGI_TOSHIHISA.get(), NegiToshihisaEntity.createAttributes().m_22265_());
/* 1937 */     event.put((EntityType)LARUE.get(), LarueEntity.createAttributes().m_22265_());
/* 1938 */     event.put((EntityType)MIGUEL.get(), MiguelEntity.createAttributes().m_22265_());
/* 1939 */     event.put((EntityType)KUMIYA_JUZO.get(), KumiyaJuzoEntity.createAttributes().m_22265_());
/* 1940 */     event.put((EntityType)AWASAKA_JIRO.get(), AwasakaJiroEntity.createAttributes().m_22265_());
/* 1941 */     event.put((EntityType)HANAMI.get(), HanamiEntity.createAttributes().m_22265_());
/* 1942 */     event.put((EntityType)MAHITO.get(), MahitoEntity.createAttributes().m_22265_());
/* 1943 */     event.put((EntityType)URAUME.get(), UraumeEntity.createAttributes().m_22265_());
/* 1944 */     event.put((EntityType)SUKUNA.get(), SukunaEntity.createAttributes().m_22265_());
/* 1945 */     event.put((EntityType)SUKUNA_FUSHIGURO.get(), SukunaFushiguroEntity.createAttributes().m_22265_());
/* 1946 */     event.put((EntityType)SUKUNA_PERFECT.get(), SukunaPerfectEntity.createAttributes().m_22265_());
/* 1947 */     event.put((EntityType)ESO.get(), EsoEntity.createAttributes().m_22265_());
/* 1948 */     event.put((EntityType)CHOSO.get(), ChosoEntity.createAttributes().m_22265_());
/* 1949 */     event.put((EntityType)HABA.get(), HabaEntity.createAttributes().m_22265_());
/* 1950 */     event.put((EntityType)HANYU.get(), HanyuEntity.createAttributes().m_22265_());
/* 1951 */     event.put((EntityType)TAKABA_FUMIHIKO.get(), TakabaFumihikoEntity.createAttributes().m_22265_());
/* 1952 */     event.put((EntityType)HIGURUMA_HIROMI.get(), HigurumaHiromiEntity.createAttributes().m_22265_());
/* 1953 */     event.put((EntityType)CHARLES_BERNARD.get(), CharlesBernardEntity.createAttributes().m_22265_());
/* 1954 */     event.put((EntityType)ISHIGORI_RYU.get(), IshigoriRyuEntity.createAttributes().m_22265_());
/* 1955 */     event.put((EntityType)KASHIMO_HAJIME.get(), KashimoHajimeEntity.createAttributes().m_22265_());
/* 1956 */     event.put((EntityType)KURUSU_HANA.get(), KurusuHanaEntity.createAttributes().m_22265_());
/* 1957 */     event.put((EntityType)HAZENOKI.get(), HazenokiEntity.createAttributes().m_22265_());
/* 1958 */     event.put((EntityType)REGGIE_STAR.get(), ReggieStarEntity.createAttributes().m_22265_());
/* 1959 */     event.put((EntityType)DAIDO_HAGANE.get(), DaidoHaganeEntity.createAttributes().m_22265_());
/* 1960 */     event.put((EntityType)MIYO_ROKUJUSHI.get(), MiyoRokujushiEntity.createAttributes().m_22265_());
/* 1961 */     event.put((EntityType)YOROZU.get(), YorozuEntity.createAttributes().m_22265_());
/* 1962 */     event.put((EntityType)ROZETSU_SHIKIGAMI.get(), RozetsuShikigamiEntity.createAttributes().m_22265_());
/* 1963 */     event.put((EntityType)TRANSFIGURED_HUMAN.get(), TransfiguredHumanEntity.createAttributes().m_22265_());
/* 1964 */     event.put((EntityType)POLYMORPHIC_SOUL_ISOMER.get(), PolymorphicSoulIsomerEntity.createAttributes().m_22265_());
/* 1965 */     event.put((EntityType)ZENIN_NAOYA_CURSED_SPIRIT.get(), ZeninNaoyaCursedSpiritEntity.createAttributes().m_22265_());
/* 1966 */     event.put((EntityType)DAGON.get(), DagonEntity.createAttributes().m_22265_());
/* 1967 */     event.put((EntityType)SHIGEMO_HARUTA.get(), ShigemoHarutaEntity.createAttributes().m_22265_());
/* 1968 */     event.put((EntityType)ENTITY_ATTACK_SLASH.get(), EntityAttackSlashEntity.createAttributes().m_22265_());
/* 1969 */     event.put((EntityType)ENTITY_ATTACK_SWEEP.get(), EntityAttackSweepEntity.createAttributes().m_22265_());
/* 1970 */     event.put((EntityType)ORCASAN.get(), OrcasanEntity.createAttributes().m_22265_());
/* 1971 */     event.put((EntityType)ENTITY_TREE_HANAMI.get(), EntityTreeHanamiEntity.createAttributes().m_22265_());
/* 1972 */     event.put((EntityType)ENTITY_ROZETSU_DOMAIN.get(), EntityRozetsuDomainEntity.createAttributes().m_22265_());
/* 1973 */     event.put((EntityType)DIVINE_DOG_TOTALITY.get(), DivineDogTotalityEntity.createAttributes().m_22265_());
/* 1974 */     event.put((EntityType)NUE.get(), NueEntity.createAttributes().m_22265_());
/* 1975 */     event.put((EntityType)TIGER_FUNERAL.get(), TigerFuneralEntity.createAttributes().m_22265_());
/* 1976 */     event.put((EntityType)ENTITY_CRACK.get(), EntityCrackEntity.createAttributes().m_22265_());
/* 1977 */     event.put((EntityType)CURSED_SPIRIT_GRADE_010.get(), CursedSpiritGrade010Entity.createAttributes().m_22265_());
/* 1978 */     event.put((EntityType)PROJECTILE_SLASH.get(), ProjectileSlashEntity.createAttributes().m_22265_());
/* 1979 */     event.put((EntityType)CAR.get(), CarEntity.createAttributes().m_22265_());
/* 1980 */     event.put((EntityType)CURSED_SPIRIT_GRADE_323.get(), CursedSpiritGrade323Entity.createAttributes().m_22265_());
/* 1981 */     event.put((EntityType)HANAKO_HAND.get(), HanakoHandEntity.createAttributes().m_22265_());
/* 1982 */     event.put((EntityType)CURSED_SPIRIT_GRADE_19.get(), CursedSpiritGrade19Entity.createAttributes().m_22265_());
/* 1983 */     event.put((EntityType)CURSED_SPIRIT_GRADE_12.get(), CursedSpiritGrade12Entity.createAttributes().m_22265_());
/* 1984 */     event.put((EntityType)CURSED_SPIRIT_GRADE_011.get(), CursedSpiritGrade011Entity.createAttributes().m_22265_());
/* 1985 */     event.put((EntityType)CURSED_SPIRIT_GRADE_012.get(), CursedSpiritGrade012Entity.createAttributes().m_22265_());
/* 1986 */     event.put((EntityType)CURSED_SPIRIT_GRADE_11.get(), CursedSpiritGrade11Entity.createAttributes().m_22265_());
/* 1987 */     event.put((EntityType)ENTITY_IMPACT_WAVE.get(), EntityImpactWaveEntity.createAttributes().m_22265_());
/* 1988 */     event.put((EntityType)ENTITY_RECEIPT.get(), EntityReceiptEntity.createAttributes().m_22265_());
/* 1989 */     event.put((EntityType)ENTITY_HOUSE.get(), EntityHouseEntity.createAttributes().m_22265_());
/* 1990 */     event.put((EntityType)SUDA_MANAMI.get(), SudaManamiEntity.createAttributes().m_22265_());
/* 1991 */     event.put((EntityType)BAYER.get(), BayerEntity.createAttributes().m_22265_());
/* 1992 */     event.put((EntityType)CURSED_SPIRIT_GRADE_320.get(), CursedSpiritGrade320Entity.createAttributes().m_22265_());
/* 1993 */     event.put((EntityType)ZENIN_NOBUAKI.get(), ZeninNobuakiEntity.createAttributes().m_22265_());
/* 1994 */     event.put((EntityType)ENTITY_EYE_RANTA.get(), EntityEyeRantaEntity.createAttributes().m_22265_());
/* 1995 */     event.put((EntityType)EIGHT_HANDLED_SWORD_DIVERGENT_SILA_DIVINE_GENERAL_MAHORAGA.get(), EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity.createAttributes().m_22265_());
/* 1996 */     event.put((EntityType)CURSED_SPIRIT_GRADE_217.get(), CursedSpiritGrade217Entity.createAttributes().m_22265_());
/* 1997 */     event.put((EntityType)CURSED_SPIRIT_GRADE_013.get(), CursedSpiritGrade013Entity.createAttributes().m_22265_());
/* 1998 */     event.put((EntityType)ENTITY_TSUCHIGUMO.get(), EntityTsuchigumoEntity.createAttributes().m_22265_());
/* 1999 */     event.put((EntityType)CURSED_SPIRIT_GRADE_112.get(), CursedSpiritGrade112Entity.createAttributes().m_22265_());
/* 2000 */     event.put((EntityType)CURSED_SPIRIT_GRADE_014.get(), CursedSpiritGrade014Entity.createAttributes().m_22265_());
/* 2001 */     event.put((EntityType)CURSED_SPIRIT_GRADE_015.get(), CursedSpiritGrade015Entity.createAttributes().m_22265_());
/* 2002 */     event.put((EntityType)ENTITY_CRYSTAL.get(), EntityCrystalEntity.createAttributes().m_22265_());
/* 2003 */     event.put((EntityType)THROWING_ITEM.get(), ThrowingItemEntity.createAttributes().m_22265_());
/* 2004 */     event.put((EntityType)ENTITY_ATTACK_STRIKE.get(), EntityAttackStrikeEntity.createAttributes().m_22265_());
/* 2005 */     event.put((EntityType)METEOR.get(), MeteorEntity.createAttributes().m_22265_());
/* 2006 */     event.put((EntityType)ENTITY_GUILLOTINE.get(), EntityGuillotineEntity.createAttributes().m_22265_());
/*      */   }
/*      */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModEntities.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */