/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.world.damagesource.DamageSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.event.entity.living.LivingAttackEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class WhenEntityTakesDamageProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onEntityAttacked(LivingAttackEvent event) {
/* 56 */     if (event != null && event.getEntity() != null) {
/* 57 */       execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getSource(), (Entity)event.getEntity(), event.getSource().m_7640_(), event.getSource().m_7639_(), event.getAmount());
/*    */     }
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, DamageSource damagesource, Entity entity, Entity immediatesourceentity, Entity sourceentity, double amount) {
/* 62 */     execute(null, world, damagesource, entity, immediatesourceentity, sourceentity, amount);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, DamageSource damagesource, Entity entity, Entity immediatesourceentity, Entity sourceentity, double amount) {
/*    */     // Byte code:
/*    */     //   0: aload_2
/*    */     //   1: ifnull -> 18
/*    */     //   4: aload_3
/*    */     //   5: ifnull -> 18
/*    */     //   8: aload #4
/*    */     //   10: ifnull -> 18
/*    */     //   13: aload #5
/*    */     //   15: ifnonnull -> 19
/*    */     //   18: return
/*    */     //   19: aconst_null
/*    */     //   20: astore #8
/*    */     //   22: dconst_0
/*    */     //   23: dstore #9
/*    */     //   25: dconst_0
/*    */     //   26: dstore #11
/*    */     //   28: dconst_0
/*    */     //   29: dstore #13
/*    */     //   31: dconst_0
/*    */     //   32: dstore #15
/*    */     //   34: dconst_0
/*    */     //   35: dstore #17
/*    */     //   37: iconst_0
/*    */     //   38: istore #19
/*    */     //   40: iconst_0
/*    */     //   41: istore #20
/*    */     //   43: iconst_0
/*    */     //   44: istore #21
/*    */     //   46: iconst_0
/*    */     //   47: istore #22
/*    */     //   49: iconst_0
/*    */     //   50: istore #23
/*    */     //   52: iconst_0
/*    */     //   53: istore #24
/*    */     //   55: iconst_0
/*    */     //   56: istore #25
/*    */     //   58: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   61: astore #26
/*    */     //   63: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   66: astore #27
/*    */     //   68: aload_2
/*    */     //   69: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   72: new net/minecraft/resources/ResourceLocation
/*    */     //   75: dup
/*    */     //   76: ldc 'forge:animation'
/*    */     //   78: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   81: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   84: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   87: ifeq -> 91
/*    */     //   90: return
/*    */     //   91: aconst_null
/*    */     //   92: astore #28
/*    */     //   94: aload_3
/*    */     //   95: instanceof net/minecraft/world/entity/player/Player
/*    */     //   98: ifeq -> 118
/*    */     //   101: aload_3
/*    */     //   102: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   105: aconst_null
/*    */     //   106: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   109: aconst_null
/*    */     //   110: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   113: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   116: astore #28
/*    */     //   118: aload #5
/*    */     //   120: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   123: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   126: new net/minecraft/resources/ResourceLocation
/*    */     //   129: dup
/*    */     //   130: ldc 'forge:ranged_ammo'
/*    */     //   132: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   135: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   138: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   141: ifeq -> 430
/*    */     //   144: aload #5
/*    */     //   146: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   149: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   152: new net/minecraft/resources/ResourceLocation
/*    */     //   155: dup
/*    */     //   156: ldc 'forge:ranged_ammo_no_move'
/*    */     //   158: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   161: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   164: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   167: ifne -> 430
/*    */     //   170: aload_3
/*    */     //   171: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   174: ifeq -> 430
/*    */     //   177: aload_3
/*    */     //   178: instanceof net/minecraft/world/entity/player/Player
/*    */     //   181: ifeq -> 198
/*    */     //   184: aload #28
/*    */     //   186: getfield PlayerCurseTechnique : D
/*    */     //   189: dstore #15
/*    */     //   191: aload #28
/*    */     //   193: getfield PlayerCurseTechnique2 : D
/*    */     //   196: dstore #11
/*    */     //   198: dload #15
/*    */     //   200: ldc2_w 38.0
/*    */     //   203: dcmpl
/*    */     //   204: ifeq -> 223
/*    */     //   207: dload #11
/*    */     //   209: ldc2_w 38.0
/*    */     //   212: dcmpl
/*    */     //   213: ifeq -> 223
/*    */     //   216: aload_3
/*    */     //   217: instanceof net/mcreator/jujutsucraft/entity/UroTakakoEntity
/*    */     //   220: ifeq -> 313
/*    */     //   223: aload_3
/*    */     //   224: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   227: ifeq -> 253
/*    */     //   230: aload_3
/*    */     //   231: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   234: astore #29
/*    */     //   236: aload #29
/*    */     //   238: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   241: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   244: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   247: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   250: ifne -> 313
/*    */     //   253: aload #5
/*    */     //   255: invokevirtual m_20205_ : ()F
/*    */     //   258: aload #5
/*    */     //   260: invokevirtual m_20206_ : ()F
/*    */     //   263: fadd
/*    */     //   264: aload_3
/*    */     //   265: invokevirtual m_20205_ : ()F
/*    */     //   268: aload_3
/*    */     //   269: invokevirtual m_20206_ : ()F
/*    */     //   272: fadd
/*    */     //   273: ldc 4.0
/*    */     //   275: fmul
/*    */     //   276: fcmpg
/*    */     //   277: ifgt -> 313
/*    */     //   280: aload_3
/*    */     //   281: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   284: ifeq -> 313
/*    */     //   287: aload_3
/*    */     //   288: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   291: astore #30
/*    */     //   293: aload #30
/*    */     //   295: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   298: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   301: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   304: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   307: ifeq -> 313
/*    */     //   310: iconst_1
/*    */     //   311: istore #19
/*    */     //   313: aload_3
/*    */     //   314: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   317: ifeq -> 343
/*    */     //   320: aload_3
/*    */     //   321: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   324: astore #29
/*    */     //   326: aload #29
/*    */     //   328: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   331: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   334: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   337: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   340: ifne -> 430
/*    */     //   343: aload_3
/*    */     //   344: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   347: ifeq -> 430
/*    */     //   350: aload_3
/*    */     //   351: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   354: astore #30
/*    */     //   356: aload #30
/*    */     //   358: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   361: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   364: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   367: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   370: ifeq -> 430
/*    */     //   373: aload_3
/*    */     //   374: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   377: ifeq -> 423
/*    */     //   380: aload_3
/*    */     //   381: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   384: astore #31
/*    */     //   386: aload #31
/*    */     //   388: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   391: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   394: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   397: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   400: ifeq -> 423
/*    */     //   403: aload #31
/*    */     //   405: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   408: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   411: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   414: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   417: invokevirtual m_19564_ : ()I
/*    */     //   420: goto -> 424
/*    */     //   423: iconst_0
/*    */     //   424: ifle -> 430
/*    */     //   427: iconst_1
/*    */     //   428: istore #19
/*    */     //   430: iload #19
/*    */     //   432: ifeq -> 452
/*    */     //   435: aload_0
/*    */     //   436: ifnull -> 451
/*    */     //   439: aload_0
/*    */     //   440: invokevirtual isCancelable : ()Z
/*    */     //   443: ifeq -> 451
/*    */     //   446: aload_0
/*    */     //   447: iconst_1
/*    */     //   448: invokevirtual setCanceled : (Z)V
/*    */     //   451: return
/*    */     //   452: aload_2
/*    */     //   453: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   456: new net/minecraft/resources/ResourceLocation
/*    */     //   459: dup
/*    */     //   460: ldc 'forge:curse'
/*    */     //   462: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   465: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   468: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   471: ifne -> 1391
/*    */     //   474: aload_2
/*    */     //   475: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   478: new net/minecraft/resources/ResourceLocation
/*    */     //   481: dup
/*    */     //   482: ldc 'jujutsucraft:damage_combat'
/*    */     //   484: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   487: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   490: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   493: ifne -> 1391
/*    */     //   496: dload #6
/*    */     //   498: dstore #17
/*    */     //   500: iconst_0
/*    */     //   501: istore #19
/*    */     //   503: aload #5
/*    */     //   505: instanceof net/minecraft/world/entity/Mob
/*    */     //   508: ifeq -> 526
/*    */     //   511: aload #5
/*    */     //   513: checkcast net/minecraft/world/entity/Mob
/*    */     //   516: astore #29
/*    */     //   518: aload #29
/*    */     //   520: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   523: goto -> 527
/*    */     //   526: aconst_null
/*    */     //   527: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   530: ifeq -> 585
/*    */     //   533: aload #5
/*    */     //   535: instanceof net/minecraft/world/entity/Mob
/*    */     //   538: ifeq -> 556
/*    */     //   541: aload #5
/*    */     //   543: checkcast net/minecraft/world/entity/Mob
/*    */     //   546: astore #30
/*    */     //   548: aload #30
/*    */     //   550: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   553: goto -> 557
/*    */     //   556: aconst_null
/*    */     //   557: aload_3
/*    */     //   558: instanceof net/minecraft/world/entity/Mob
/*    */     //   561: ifeq -> 578
/*    */     //   564: aload_3
/*    */     //   565: checkcast net/minecraft/world/entity/Mob
/*    */     //   568: astore #31
/*    */     //   570: aload #31
/*    */     //   572: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   575: goto -> 579
/*    */     //   578: aconst_null
/*    */     //   579: if_acmpne -> 585
/*    */     //   582: iconst_1
/*    */     //   583: istore #19
/*    */     //   585: iload #19
/*    */     //   587: ifne -> 744
/*    */     //   590: aload_3
/*    */     //   591: instanceof net/minecraft/world/entity/TamableAnimal
/*    */     //   594: ifeq -> 614
/*    */     //   597: aload_3
/*    */     //   598: checkcast net/minecraft/world/entity/TamableAnimal
/*    */     //   601: astore #29
/*    */     //   603: aload #29
/*    */     //   605: invokevirtual m_21824_ : ()Z
/*    */     //   608: ifeq -> 614
/*    */     //   611: goto -> 637
/*    */     //   614: aload #5
/*    */     //   616: instanceof net/minecraft/world/entity/TamableAnimal
/*    */     //   619: ifeq -> 744
/*    */     //   622: aload #5
/*    */     //   624: checkcast net/minecraft/world/entity/TamableAnimal
/*    */     //   627: astore #30
/*    */     //   629: aload #30
/*    */     //   631: invokevirtual m_21824_ : ()Z
/*    */     //   634: ifeq -> 744
/*    */     //   637: aload_3
/*    */     //   638: instanceof net/minecraft/world/entity/TamableAnimal
/*    */     //   641: ifeq -> 658
/*    */     //   644: aload_3
/*    */     //   645: checkcast net/minecraft/world/entity/TamableAnimal
/*    */     //   648: astore #31
/*    */     //   650: aload #31
/*    */     //   652: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   655: goto -> 659
/*    */     //   658: aconst_null
/*    */     //   659: aload #5
/*    */     //   661: if_acmpeq -> 741
/*    */     //   664: aload #5
/*    */     //   666: instanceof net/minecraft/world/entity/TamableAnimal
/*    */     //   669: ifeq -> 687
/*    */     //   672: aload #5
/*    */     //   674: checkcast net/minecraft/world/entity/TamableAnimal
/*    */     //   677: astore #32
/*    */     //   679: aload #32
/*    */     //   681: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   684: goto -> 688
/*    */     //   687: aconst_null
/*    */     //   688: aload_3
/*    */     //   689: if_acmpeq -> 741
/*    */     //   692: aload_3
/*    */     //   693: instanceof net/minecraft/world/entity/TamableAnimal
/*    */     //   696: ifeq -> 713
/*    */     //   699: aload_3
/*    */     //   700: checkcast net/minecraft/world/entity/TamableAnimal
/*    */     //   703: astore #33
/*    */     //   705: aload #33
/*    */     //   707: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   710: goto -> 714
/*    */     //   713: aconst_null
/*    */     //   714: aload #5
/*    */     //   716: instanceof net/minecraft/world/entity/TamableAnimal
/*    */     //   719: ifeq -> 737
/*    */     //   722: aload #5
/*    */     //   724: checkcast net/minecraft/world/entity/TamableAnimal
/*    */     //   727: astore #34
/*    */     //   729: aload #34
/*    */     //   731: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   734: goto -> 738
/*    */     //   737: aconst_null
/*    */     //   738: if_acmpne -> 744
/*    */     //   741: iconst_1
/*    */     //   742: istore #19
/*    */     //   744: aload_1
/*    */     //   745: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
/*    */     //   750: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
/*    */     //   755: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModGameRules.JUJUTSUPVP : Lnet/minecraft/world/level/GameRules$Key;
/*    */     //   758: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
/*    */     //   761: ifne -> 874
/*    */     //   764: aload #5
/*    */     //   766: instanceof net/minecraft/world/entity/player/Player
/*    */     //   769: ifne -> 786
/*    */     //   772: aload #5
/*    */     //   774: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   777: ldc_w 'Player'
/*    */     //   780: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   783: ifeq -> 874
/*    */     //   786: aload_3
/*    */     //   787: instanceof net/minecraft/world/entity/player/Player
/*    */     //   790: ifne -> 806
/*    */     //   793: aload_3
/*    */     //   794: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   797: ldc_w 'Player'
/*    */     //   800: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   803: ifeq -> 874
/*    */     //   806: iconst_1
/*    */     //   807: istore #19
/*    */     //   809: aload_3
/*    */     //   810: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   813: ifeq -> 839
/*    */     //   816: aload_3
/*    */     //   817: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   820: astore #29
/*    */     //   822: aload #29
/*    */     //   824: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   827: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   830: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   833: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   836: ifne -> 871
/*    */     //   839: aload #5
/*    */     //   841: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   844: ifeq -> 874
/*    */     //   847: aload #5
/*    */     //   849: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   852: astore #30
/*    */     //   854: aload #30
/*    */     //   856: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   859: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   862: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   865: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   868: ifeq -> 874
/*    */     //   871: iconst_0
/*    */     //   872: istore #19
/*    */     //   874: aload_3
/*    */     //   875: instanceof net/minecraft/world/entity/Mob
/*    */     //   878: ifeq -> 895
/*    */     //   881: aload_3
/*    */     //   882: checkcast net/minecraft/world/entity/Mob
/*    */     //   885: astore #29
/*    */     //   887: aload #29
/*    */     //   889: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   892: goto -> 896
/*    */     //   895: aconst_null
/*    */     //   896: aload #5
/*    */     //   898: if_acmpne -> 918
/*    */     //   901: aload_3
/*    */     //   902: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   905: ldc_w 'cnt_target'
/*    */     //   908: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   911: ldc2_w 6.0
/*    */     //   914: dcmpl
/*    */     //   915: ifgt -> 964
/*    */     //   918: aload #5
/*    */     //   920: instanceof net/minecraft/world/entity/Mob
/*    */     //   923: ifeq -> 941
/*    */     //   926: aload #5
/*    */     //   928: checkcast net/minecraft/world/entity/Mob
/*    */     //   931: astore #30
/*    */     //   933: aload #30
/*    */     //   935: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   938: goto -> 942
/*    */     //   941: aconst_null
/*    */     //   942: aload_3
/*    */     //   943: if_acmpne -> 967
/*    */     //   946: aload #5
/*    */     //   948: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   951: ldc_w 'cnt_target'
/*    */     //   954: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   957: ldc2_w 6.0
/*    */     //   960: dcmpl
/*    */     //   961: ifle -> 967
/*    */     //   964: iconst_0
/*    */     //   965: istore #19
/*    */     //   967: iload #19
/*    */     //   969: ifne -> 1315
/*    */     //   972: aload #5
/*    */     //   974: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   977: ldc_w 'friend_num'
/*    */     //   980: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   983: dconst_0
/*    */     //   984: dcmpl
/*    */     //   985: ifeq -> 1016
/*    */     //   988: aload #5
/*    */     //   990: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   993: ldc_w 'friend_num'
/*    */     //   996: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   999: aload_3
/*    */     //   1000: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1003: ldc_w 'friend_num'
/*    */     //   1006: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1009: dcmpl
/*    */     //   1010: ifne -> 1016
/*    */     //   1013: iconst_1
/*    */     //   1014: istore #19
/*    */     //   1016: aload_2
/*    */     //   1017: getstatic net/minecraft/world/damagesource/DamageTypes.f_268566_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1020: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   1023: ifne -> 1036
/*    */     //   1026: aload_2
/*    */     //   1027: getstatic net/minecraft/world/damagesource/DamageTypes.f_268464_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1030: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   1033: ifeq -> 1177
/*    */     //   1036: aload #5
/*    */     //   1038: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1041: ifeq -> 1100
/*    */     //   1044: aload #5
/*    */     //   1046: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1049: astore #29
/*    */     //   1051: aload #29
/*    */     //   1053: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1056: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1059: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1062: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1065: ifeq -> 1100
/*    */     //   1068: aload #5
/*    */     //   1070: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1073: ifeq -> 1100
/*    */     //   1076: aload #5
/*    */     //   1078: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1081: astore #30
/*    */     //   1083: aload #30
/*    */     //   1085: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1088: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1091: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1094: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1097: ifne -> 1174
/*    */     //   1100: aload #5
/*    */     //   1102: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1105: ifeq -> 1152
/*    */     //   1108: aload #5
/*    */     //   1110: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1113: astore #31
/*    */     //   1115: aload #31
/*    */     //   1117: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1120: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1123: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1126: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1129: ifeq -> 1152
/*    */     //   1132: aload #31
/*    */     //   1134: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1137: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1140: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1143: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   1146: invokevirtual m_19564_ : ()I
/*    */     //   1149: goto -> 1153
/*    */     //   1152: iconst_0
/*    */     //   1153: ifgt -> 1174
/*    */     //   1156: aload #5
/*    */     //   1158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1161: ldc_w 'skill'
/*    */     //   1164: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1167: ldc2_w -999.0
/*    */     //   1170: dcmpg
/*    */     //   1171: ifgt -> 1177
/*    */     //   1174: iconst_1
/*    */     //   1175: istore #19
/*    */     //   1177: aload_3
/*    */     //   1178: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1181: ifeq -> 1207
/*    */     //   1184: aload_3
/*    */     //   1185: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1188: astore #29
/*    */     //   1190: aload #29
/*    */     //   1192: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1195: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1198: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1201: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1204: ifne -> 1294
/*    */     //   1207: aload_3
/*    */     //   1208: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1211: ifeq -> 1294
/*    */     //   1214: aload_3
/*    */     //   1215: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1218: astore #30
/*    */     //   1220: aload #30
/*    */     //   1222: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1225: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1228: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1231: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1234: ifeq -> 1294
/*    */     //   1237: aload_3
/*    */     //   1238: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1241: ifeq -> 1287
/*    */     //   1244: aload_3
/*    */     //   1245: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1248: astore #31
/*    */     //   1250: aload #31
/*    */     //   1252: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1255: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1258: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1261: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1264: ifeq -> 1287
/*    */     //   1267: aload #31
/*    */     //   1269: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1272: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1275: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1278: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   1281: invokevirtual m_19564_ : ()I
/*    */     //   1284: goto -> 1288
/*    */     //   1287: iconst_0
/*    */     //   1288: ifle -> 1294
/*    */     //   1291: iconst_1
/*    */     //   1292: istore #19
/*    */     //   1294: aload #4
/*    */     //   1296: instanceof net/mcreator/jujutsucraft/entity/BulletBallProjectileEntity
/*    */     //   1299: ifeq -> 1305
/*    */     //   1302: iconst_1
/*    */     //   1303: istore #19
/*    */     //   1305: aload_3
/*    */     //   1306: instanceof net/mcreator/jujutsucraft/entity/DomainExpansionEntityEntity
/*    */     //   1309: ifeq -> 1315
/*    */     //   1312: iconst_1
/*    */     //   1313: istore #19
/*    */     //   1315: iload #19
/*    */     //   1317: ifeq -> 1339
/*    */     //   1320: aload_0
/*    */     //   1321: ifnull -> 1391
/*    */     //   1324: aload_0
/*    */     //   1325: invokevirtual isCancelable : ()Z
/*    */     //   1328: ifeq -> 1391
/*    */     //   1331: aload_0
/*    */     //   1332: iconst_1
/*    */     //   1333: invokevirtual setCanceled : (Z)V
/*    */     //   1336: goto -> 1391
/*    */     //   1339: aload #4
/*    */     //   1341: instanceof net/minecraft/world/entity/projectile/Projectile
/*    */     //   1344: ifne -> 1391
/*    */     //   1347: aload #5
/*    */     //   1349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1352: ldc_w 'attack'
/*    */     //   1355: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   1358: istore #21
/*    */     //   1360: aload #5
/*    */     //   1362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1365: ldc_w 'attack'
/*    */     //   1368: iconst_1
/*    */     //   1369: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1372: aload #5
/*    */     //   1374: aload_3
/*    */     //   1375: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1378: aload #5
/*    */     //   1380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1383: ldc_w 'attack'
/*    */     //   1386: iload #21
/*    */     //   1388: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1391: invokestatic get : ()Lnet/minecraftforge/fml/ModList;
/*    */     //   1394: ldc_w 'minepiece'
/*    */     //   1397: invokevirtual isLoaded : (Ljava/lang/String;)Z
/*    */     //   1400: ifeq -> 1428
/*    */     //   1403: aload_2
/*    */     //   1404: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1407: new net/minecraft/resources/ResourceLocation
/*    */     //   1410: dup
/*    */     //   1411: ldc 'forge:curse'
/*    */     //   1413: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1416: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   1419: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   1422: ifeq -> 1428
/*    */     //   1425: iconst_1
/*    */     //   1426: istore #19
/*    */     //   1428: iload #19
/*    */     //   1430: ifeq -> 1434
/*    */     //   1433: return
/*    */     //   1434: aload_2
/*    */     //   1435: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1438: new net/minecraft/resources/ResourceLocation
/*    */     //   1441: dup
/*    */     //   1442: ldc 'forge:animation'
/*    */     //   1444: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1447: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   1450: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   1453: ifne -> 1478
/*    */     //   1456: aload_2
/*    */     //   1457: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1460: new net/minecraft/resources/ResourceLocation
/*    */     //   1463: dup
/*    */     //   1464: ldc 'jujutsucraft:damage_combat'
/*    */     //   1466: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1469: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   1472: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   1475: ifeq -> 1479
/*    */     //   1478: return
/*    */     //   1479: aconst_null
/*    */     //   1480: astore #29
/*    */     //   1482: aload #5
/*    */     //   1484: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1487: ifeq -> 1508
/*    */     //   1490: aload #5
/*    */     //   1492: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   1495: aconst_null
/*    */     //   1496: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   1499: aconst_null
/*    */     //   1500: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   1503: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   1506: astore #29
/*    */     //   1508: dload #6
/*    */     //   1510: dstore #17
/*    */     //   1512: aload #5
/*    */     //   1514: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1517: ifeq -> 1535
/*    */     //   1520: aload #5
/*    */     //   1522: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1525: astore #30
/*    */     //   1527: aload #30
/*    */     //   1529: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   1532: goto -> 1538
/*    */     //   1535: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   1538: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   1541: astore #26
/*    */     //   1543: aload #5
/*    */     //   1545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1548: ldc_w 'OWNER_UUID'
/*    */     //   1551: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1554: invokevirtual isEmpty : ()Z
/*    */     //   1557: ifne -> 1619
/*    */     //   1560: aload #5
/*    */     //   1562: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   1565: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1568: new net/minecraft/resources/ResourceLocation
/*    */     //   1571: dup
/*    */     //   1572: ldc 'forge:ranged_ammo'
/*    */     //   1574: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1577: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   1580: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   1583: ifne -> 1602
/*    */     //   1586: aload #5
/*    */     //   1588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1591: ldc_w 'NameRanged_ranged'
/*    */     //   1594: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1597: dconst_0
/*    */     //   1598: dcmpl
/*    */     //   1599: ifeq -> 1619
/*    */     //   1602: aload_1
/*    */     //   1603: aload #5
/*    */     //   1605: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1608: ldc_w 'OWNER_UUID'
/*    */     //   1611: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1614: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*    */     //   1617: astore #8
/*    */     //   1619: aload #8
/*    */     //   1621: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1624: ifne -> 1631
/*    */     //   1627: aload #5
/*    */     //   1629: astore #8
/*    */     //   1631: aload_1
/*    */     //   1632: aload_3
/*    */     //   1633: aload #8
/*    */     //   1635: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1638: aload_3
/*    */     //   1639: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1642: aload #5
/*    */     //   1644: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1647: ifeq -> 1665
/*    */     //   1650: aload #5
/*    */     //   1652: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1655: astore #30
/*    */     //   1657: aload #30
/*    */     //   1659: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   1662: goto -> 1668
/*    */     //   1665: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   1668: invokestatic execute : (Lnet/minecraft/world/item/ItemStack;)V
/*    */     //   1671: aload_2
/*    */     //   1672: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1675: new net/minecraft/resources/ResourceLocation
/*    */     //   1678: dup
/*    */     //   1679: ldc 'forge:curse'
/*    */     //   1681: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1684: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   1687: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   1690: ifne -> 1716
/*    */     //   1693: aload_2
/*    */     //   1694: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1697: new net/minecraft/resources/ResourceLocation
/*    */     //   1700: dup
/*    */     //   1701: ldc_w 'forge:combat'
/*    */     //   1704: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1707: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   1710: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   1713: ifeq -> 1730
/*    */     //   1716: aload #5
/*    */     //   1718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1721: ldc_w 'attack'
/*    */     //   1724: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   1727: ifeq -> 2432
/*    */     //   1730: aload #4
/*    */     //   1732: instanceof net/minecraft/world/entity/projectile/Projectile
/*    */     //   1735: ifne -> 2479
/*    */     //   1738: aload_3
/*    */     //   1739: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1742: ifeq -> 1768
/*    */     //   1745: aload_3
/*    */     //   1746: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1749: astore #30
/*    */     //   1751: aload #30
/*    */     //   1753: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DAMAGE_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1756: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1759: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1762: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1765: ifne -> 1781
/*    */     //   1768: aload #5
/*    */     //   1770: aload_3
/*    */     //   1771: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1774: aload_1
/*    */     //   1775: aload_3
/*    */     //   1776: aload #5
/*    */     //   1778: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1781: aload #26
/*    */     //   1783: new net/minecraft/resources/ResourceLocation
/*    */     //   1786: dup
/*    */     //   1787: ldc_w 'forge:cursed_tool'
/*    */     //   1790: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1793: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   1796: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   1799: ifeq -> 1839
/*    */     //   1802: aload #26
/*    */     //   1804: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   1807: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.EXECUTIONERS_SWORD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1810: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1813: if_acmpne -> 1822
/*    */     //   1816: dconst_1
/*    */     //   1817: dstore #17
/*    */     //   1819: iconst_1
/*    */     //   1820: istore #20
/*    */     //   1822: aload #26
/*    */     //   1824: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   1827: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.FESTER_LIFE_BLADE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1830: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1833: if_acmpne -> 1839
/*    */     //   1836: iconst_1
/*    */     //   1837: istore #20
/*    */     //   1839: aload #5
/*    */     //   1841: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1844: ifeq -> 1865
/*    */     //   1847: aload #5
/*    */     //   1849: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1852: astore #30
/*    */     //   1854: aload #30
/*    */     //   1856: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   1859: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   1862: goto -> 1868
/*    */     //   1865: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   1868: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   1871: astore #27
/*    */     //   1873: dconst_0
/*    */     //   1874: dstore #15
/*    */     //   1876: aload #5
/*    */     //   1878: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1881: ifeq -> 1915
/*    */     //   1884: aload #5
/*    */     //   1886: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1889: ifeq -> 1915
/*    */     //   1892: aload #5
/*    */     //   1894: checkcast net/minecraft/world/entity/player/Player
/*    */     //   1897: astore #30
/*    */     //   1899: aload #30
/*    */     //   1901: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
/*    */     //   1904: aload #27
/*    */     //   1906: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   1909: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
/*    */     //   1912: ifne -> 2066
/*    */     //   1915: aload #27
/*    */     //   1917: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   1920: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1923: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1926: if_acmpeq -> 1943
/*    */     //   1929: aload #27
/*    */     //   1931: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   1934: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1937: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1940: if_acmpne -> 2066
/*    */     //   1943: aload #5
/*    */     //   1945: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1948: ifeq -> 1978
/*    */     //   1951: aload #29
/*    */     //   1953: getfield PlayerCurseTechnique : D
/*    */     //   1956: ldc2_w 16.0
/*    */     //   1959: dcmpl
/*    */     //   1960: ifeq -> 1994
/*    */     //   1963: aload #29
/*    */     //   1965: getfield PlayerCurseTechnique2 : D
/*    */     //   1968: ldc2_w 16.0
/*    */     //   1971: dcmpl
/*    */     //   1972: ifne -> 2066
/*    */     //   1975: goto -> 1994
/*    */     //   1978: aload #5
/*    */     //   1980: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
/*    */     //   1983: ifne -> 1994
/*    */     //   1986: aload #5
/*    */     //   1988: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade010Entity
/*    */     //   1991: ifeq -> 2066
/*    */     //   1994: aload #27
/*    */     //   1996: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1999: ldc_w 'toLiving'
/*    */     //   2002: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2005: ldc2_w 100.0
/*    */     //   2008: dcmpl
/*    */     //   2009: iflt -> 2066
/*    */     //   2012: aload #27
/*    */     //   2014: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2017: ldc_w 'toLiving'
/*    */     //   2020: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2023: ldc2_w 100.0
/*    */     //   2026: ddiv
/*    */     //   2027: invokestatic floor : (D)D
/*    */     //   2030: ldc2_w 2.5
/*    */     //   2033: dmul
/*    */     //   2034: invokestatic round : (D)J
/*    */     //   2037: l2d
/*    */     //   2038: dstore #15
/*    */     //   2040: aload_3
/*    */     //   2041: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2044: ldc_w 'CursedSpirit'
/*    */     //   2047: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   2050: ifeq -> 2062
/*    */     //   2053: dload #15
/*    */     //   2055: ldc2_w -1.0
/*    */     //   2058: dmul
/*    */     //   2059: goto -> 2064
/*    */     //   2062: dload #15
/*    */     //   2064: dstore #15
/*    */     //   2066: aload #26
/*    */     //   2068: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   2071: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   2074: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   2077: if_acmpne -> 2087
/*    */     //   2080: dload #15
/*    */     //   2082: dconst_0
/*    */     //   2083: dcmpl
/*    */     //   2084: ifeq -> 2266
/*    */     //   2087: aload #26
/*    */     //   2089: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2092: ldc_w 'CursePower'
/*    */     //   2095: invokevirtual m_128441_ : (Ljava/lang/String;)Z
/*    */     //   2098: ifne -> 2108
/*    */     //   2101: dload #15
/*    */     //   2103: dconst_0
/*    */     //   2104: dcmpl
/*    */     //   2105: ifeq -> 2266
/*    */     //   2108: aload #26
/*    */     //   2110: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   2113: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   2116: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   2119: if_acmpeq -> 2195
/*    */     //   2122: dload #15
/*    */     //   2124: dconst_0
/*    */     //   2125: dcmpl
/*    */     //   2126: ifle -> 2152
/*    */     //   2129: dload #15
/*    */     //   2131: aload #26
/*    */     //   2133: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2136: ldc_w 'CursePower'
/*    */     //   2139: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2142: dconst_0
/*    */     //   2143: invokestatic max : (DD)D
/*    */     //   2146: dadd
/*    */     //   2147: dstore #15
/*    */     //   2149: goto -> 2195
/*    */     //   2152: dload #15
/*    */     //   2154: dconst_0
/*    */     //   2155: dcmpg
/*    */     //   2156: ifge -> 2182
/*    */     //   2159: dload #15
/*    */     //   2161: aload #26
/*    */     //   2163: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2166: ldc_w 'CursePower'
/*    */     //   2169: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2172: dconst_0
/*    */     //   2173: invokestatic min : (DD)D
/*    */     //   2176: dadd
/*    */     //   2177: dstore #15
/*    */     //   2179: goto -> 2195
/*    */     //   2182: aload #26
/*    */     //   2184: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2187: ldc_w 'CursePower'
/*    */     //   2190: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2193: dstore #15
/*    */     //   2195: dload #15
/*    */     //   2197: dconst_0
/*    */     //   2198: dcmpl
/*    */     //   2199: ifle -> 2224
/*    */     //   2202: dload #17
/*    */     //   2204: dconst_1
/*    */     //   2205: dload #15
/*    */     //   2207: ldc2_w 0.02
/*    */     //   2210: dmul
/*    */     //   2211: dadd
/*    */     //   2212: dmul
/*    */     //   2213: dstore #17
/*    */     //   2215: iconst_1
/*    */     //   2216: istore #20
/*    */     //   2218: iconst_1
/*    */     //   2219: istore #24
/*    */     //   2221: goto -> 2266
/*    */     //   2224: dload #15
/*    */     //   2226: dconst_0
/*    */     //   2227: dcmpg
/*    */     //   2228: ifge -> 2266
/*    */     //   2231: aload_3
/*    */     //   2232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2235: ldc_w 'CursedSpirit'
/*    */     //   2238: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   2241: ifeq -> 2266
/*    */     //   2244: dload #17
/*    */     //   2246: dconst_1
/*    */     //   2247: dload #15
/*    */     //   2249: invokestatic abs : (D)D
/*    */     //   2252: ldc2_w 0.2
/*    */     //   2255: dmul
/*    */     //   2256: dadd
/*    */     //   2257: dmul
/*    */     //   2258: dstore #17
/*    */     //   2260: iconst_1
/*    */     //   2261: istore #20
/*    */     //   2263: iconst_1
/*    */     //   2264: istore #24
/*    */     //   2266: aload #5
/*    */     //   2268: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2271: ifeq -> 2318
/*    */     //   2274: aload #5
/*    */     //   2276: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2279: astore #30
/*    */     //   2281: aload #30
/*    */     //   2283: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SPECIAL : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2286: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2289: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2292: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2295: ifeq -> 2318
/*    */     //   2298: aload #30
/*    */     //   2300: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SPECIAL : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2303: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2306: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2309: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   2312: invokevirtual m_19564_ : ()I
/*    */     //   2315: goto -> 2319
/*    */     //   2318: iconst_0
/*    */     //   2319: iconst_1
/*    */     //   2320: if_icmplt -> 2395
/*    */     //   2323: aload_3
/*    */     //   2324: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2327: ifeq -> 2395
/*    */     //   2330: aload_3
/*    */     //   2331: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2334: astore #31
/*    */     //   2336: aload #31
/*    */     //   2338: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SPECIAL : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2341: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2344: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2347: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2350: ifeq -> 2395
/*    */     //   2353: aload_3
/*    */     //   2354: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2357: ifeq -> 2381
/*    */     //   2360: aload_3
/*    */     //   2361: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2364: astore #32
/*    */     //   2366: aload #32
/*    */     //   2368: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SPECIAL : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2371: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2374: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2377: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2380: pop
/*    */     //   2381: dload #17
/*    */     //   2383: ldc2_w 1.5
/*    */     //   2386: dmul
/*    */     //   2387: dstore #17
/*    */     //   2389: iconst_1
/*    */     //   2390: istore #23
/*    */     //   2392: iconst_1
/*    */     //   2393: istore #20
/*    */     //   2395: aload_3
/*    */     //   2396: invokevirtual m_146889_ : ()F
/*    */     //   2399: ldc_w 100.0
/*    */     //   2402: fmul
/*    */     //   2403: ldc_w 5.0
/*    */     //   2406: fcmpl
/*    */     //   2407: iflt -> 2479
/*    */     //   2410: aload_3
/*    */     //   2411: iconst_0
/*    */     //   2412: invokevirtual m_146917_ : (I)V
/*    */     //   2415: dload #17
/*    */     //   2417: ldc2_w 1.5
/*    */     //   2420: dmul
/*    */     //   2421: dstore #17
/*    */     //   2423: iconst_1
/*    */     //   2424: istore #25
/*    */     //   2426: iconst_1
/*    */     //   2427: istore #20
/*    */     //   2429: goto -> 2479
/*    */     //   2432: aload #26
/*    */     //   2434: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   2437: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   2440: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   2443: if_acmpeq -> 2479
/*    */     //   2446: aload #26
/*    */     //   2448: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2451: ldc_w 'CursePower'
/*    */     //   2454: invokevirtual m_128441_ : (Ljava/lang/String;)Z
/*    */     //   2457: ifeq -> 2479
/*    */     //   2460: aload #26
/*    */     //   2462: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2465: ldc_w 'CursePower'
/*    */     //   2468: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2471: dconst_0
/*    */     //   2472: dcmpl
/*    */     //   2473: ifeq -> 2479
/*    */     //   2476: iconst_1
/*    */     //   2477: istore #24
/*    */     //   2479: aload_2
/*    */     //   2480: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   2483: new net/minecraft/resources/ResourceLocation
/*    */     //   2486: dup
/*    */     //   2487: ldc_w 'forge:combat'
/*    */     //   2490: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   2493: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   2496: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   2499: ifne -> 2538
/*    */     //   2502: aload_3
/*    */     //   2503: aload #5
/*    */     //   2505: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   2508: ifeq -> 2538
/*    */     //   2511: dload #17
/*    */     //   2513: aload_3
/*    */     //   2514: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2517: ldc_w 'Damage'
/*    */     //   2520: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2523: dsub
/*    */     //   2524: ldc2_w 0.01
/*    */     //   2527: invokestatic max : (DD)D
/*    */     //   2530: dstore #17
/*    */     //   2532: iconst_1
/*    */     //   2533: istore #20
/*    */     //   2535: iconst_1
/*    */     //   2536: istore #22
/*    */     //   2538: aload #8
/*    */     //   2540: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2543: ifeq -> 2838
/*    */     //   2546: aload #8
/*    */     //   2548: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2551: astore #30
/*    */     //   2553: aload #30
/*    */     //   2555: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2558: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2561: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2564: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2567: ifeq -> 2838
/*    */     //   2570: aload_3
/*    */     //   2571: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2574: ifeq -> 2838
/*    */     //   2577: aload_3
/*    */     //   2578: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2581: astore #31
/*    */     //   2583: aload #31
/*    */     //   2585: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2588: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2591: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2594: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2597: ifeq -> 2838
/*    */     //   2600: aload_3
/*    */     //   2601: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2604: ifeq -> 2650
/*    */     //   2607: aload_3
/*    */     //   2608: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2611: astore #32
/*    */     //   2613: aload #32
/*    */     //   2615: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2618: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2621: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2624: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2627: ifeq -> 2650
/*    */     //   2630: aload #32
/*    */     //   2632: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2635: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2638: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2641: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   2644: invokevirtual m_19564_ : ()I
/*    */     //   2647: goto -> 2651
/*    */     //   2650: iconst_0
/*    */     //   2651: ifle -> 2838
/*    */     //   2654: ldc2_w 15.0
/*    */     //   2657: dconst_1
/*    */     //   2658: aload_3
/*    */     //   2659: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2662: ifeq -> 2696
/*    */     //   2665: aload_3
/*    */     //   2666: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2669: astore #33
/*    */     //   2671: aload #33
/*    */     //   2673: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   2676: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2679: ifeq -> 2696
/*    */     //   2682: aload #33
/*    */     //   2684: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   2687: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   2690: invokevirtual m_19564_ : ()I
/*    */     //   2693: goto -> 2697
/*    */     //   2696: iconst_0
/*    */     //   2697: i2d
/*    */     //   2698: ldc2_w 0.33
/*    */     //   2701: dmul
/*    */     //   2702: dadd
/*    */     //   2703: dmul
/*    */     //   2704: dstore #15
/*    */     //   2706: aload #5
/*    */     //   2708: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   2711: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   2714: new net/minecraft/resources/ResourceLocation
/*    */     //   2717: dup
/*    */     //   2718: ldc 'forge:ranged_ammo'
/*    */     //   2720: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   2723: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   2726: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   2729: ifeq -> 2735
/*    */     //   2732: goto -> 2749
/*    */     //   2735: aload #5
/*    */     //   2737: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2740: ldc_w 'DomainAttack'
/*    */     //   2743: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   2746: ifeq -> 2760
/*    */     //   2749: dload #17
/*    */     //   2751: dload #15
/*    */     //   2753: dsub
/*    */     //   2754: dconst_0
/*    */     //   2755: invokestatic max : (DD)D
/*    */     //   2758: dstore #17
/*    */     //   2760: aload #5
/*    */     //   2762: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   2765: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   2768: new net/minecraft/resources/ResourceLocation
/*    */     //   2771: dup
/*    */     //   2772: ldc 'forge:ranged_ammo'
/*    */     //   2774: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   2777: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   2780: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   2783: ifeq -> 2838
/*    */     //   2786: aload #5
/*    */     //   2788: new net/minecraft/world/damagesource/DamageSource
/*    */     //   2791: dup
/*    */     //   2792: aload_1
/*    */     //   2793: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
/*    */     //   2798: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   2801: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
/*    */     //   2806: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   2809: new net/minecraft/resources/ResourceLocation
/*    */     //   2812: dup
/*    */     //   2813: ldc_w 'jujutsucraft:damage_curse'
/*    */     //   2816: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   2819: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   2822: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
/*    */     //   2827: aload_3
/*    */     //   2828: invokespecial <init> : (Lnet/minecraft/core/Holder;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2831: dload #15
/*    */     //   2833: d2f
/*    */     //   2834: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
/*    */     //   2837: pop
/*    */     //   2838: aload_3
/*    */     //   2839: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2842: ldc_w 'CursedSpirit'
/*    */     //   2845: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   2848: ifeq -> 2922
/*    */     //   2851: iload #24
/*    */     //   2853: ifne -> 2922
/*    */     //   2856: aload #5
/*    */     //   2858: instanceof net/minecraft/world/entity/player/Player
/*    */     //   2861: ifeq -> 2887
/*    */     //   2864: aload #29
/*    */     //   2866: getfield PlayerCursePowerFormer : D
/*    */     //   2869: ldc2_w 100.0
/*    */     //   2872: dcmpg
/*    */     //   2873: ifge -> 2922
/*    */     //   2876: aload #5
/*    */     //   2878: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   2881: ifne -> 2922
/*    */     //   2884: goto -> 2914
/*    */     //   2887: aload #5
/*    */     //   2889: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   2892: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   2895: new net/minecraft/resources/ResourceLocation
/*    */     //   2898: dup
/*    */     //   2899: ldc_w 'forge:no_curse_power'
/*    */     //   2902: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   2905: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   2908: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   2911: ifeq -> 2922
/*    */     //   2914: ldc2_w 0.01
/*    */     //   2917: dstore #17
/*    */     //   2919: iconst_1
/*    */     //   2920: istore #20
/*    */     //   2922: aload_3
/*    */     //   2923: instanceof net/minecraft/world/entity/player/Player
/*    */     //   2926: ifeq -> 2956
/*    */     //   2929: aload #28
/*    */     //   2931: getfield PlayerCurseTechnique : D
/*    */     //   2934: ldc2_w 15.0
/*    */     //   2937: dcmpl
/*    */     //   2938: ifeq -> 2963
/*    */     //   2941: aload #28
/*    */     //   2943: getfield PlayerCurseTechnique2 : D
/*    */     //   2946: ldc2_w 15.0
/*    */     //   2949: dcmpl
/*    */     //   2950: ifne -> 3147
/*    */     //   2953: goto -> 2963
/*    */     //   2956: aload_3
/*    */     //   2957: instanceof net/mcreator/jujutsucraft/entity/MahitoEntity
/*    */     //   2960: ifeq -> 3147
/*    */     //   2963: aload_3
/*    */     //   2964: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2967: ifeq -> 2993
/*    */     //   2970: aload_3
/*    */     //   2971: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2974: astore #30
/*    */     //   2976: aload #30
/*    */     //   2978: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2981: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2984: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2987: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2990: ifne -> 3147
/*    */     //   2993: aload_3
/*    */     //   2994: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2997: ifeq -> 3023
/*    */     //   3000: aload_3
/*    */     //   3001: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3004: astore #31
/*    */     //   3006: aload #31
/*    */     //   3008: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3011: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3014: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3017: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3020: ifne -> 3147
/*    */     //   3023: aload #8
/*    */     //   3025: instanceof net/minecraft/world/entity/player/Player
/*    */     //   3028: ifeq -> 3095
/*    */     //   3031: aload #8
/*    */     //   3033: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   3036: ifeq -> 3122
/*    */     //   3039: aload #8
/*    */     //   3041: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   3044: astore #32
/*    */     //   3046: aload #32
/*    */     //   3048: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   3051: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   3054: ifeq -> 3122
/*    */     //   3057: aload #32
/*    */     //   3059: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   3062: aload #32
/*    */     //   3064: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   3067: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   3070: new net/minecraft/resources/ResourceLocation
/*    */     //   3073: dup
/*    */     //   3074: ldc_w 'jujutsucraft:observation_of_the_soul'
/*    */     //   3077: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   3080: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   3083: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   3086: invokevirtual m_8193_ : ()Z
/*    */     //   3089: ifne -> 3147
/*    */     //   3092: goto -> 3122
/*    */     //   3095: aload #8
/*    */     //   3097: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   3100: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   3103: new net/minecraft/resources/ResourceLocation
/*    */     //   3106: dup
/*    */     //   3107: ldc_w 'forge:soul_perception'
/*    */     //   3110: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   3113: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   3116: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   3119: ifne -> 3147
/*    */     //   3122: aload #5
/*    */     //   3124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3127: ldc_w 'ignore'
/*    */     //   3130: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   3133: ifne -> 3147
/*    */     //   3136: dload #17
/*    */     //   3138: ldc2_w 0.5
/*    */     //   3141: dmul
/*    */     //   3142: dstore #17
/*    */     //   3144: iconst_1
/*    */     //   3145: istore #20
/*    */     //   3147: aload #5
/*    */     //   3149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3152: ldc_w 'ignore'
/*    */     //   3155: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   3158: ifeq -> 3164
/*    */     //   3161: iconst_1
/*    */     //   3162: istore #20
/*    */     //   3164: aload_2
/*    */     //   3165: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   3168: new net/minecraft/resources/ResourceLocation
/*    */     //   3171: dup
/*    */     //   3172: ldc_w 'forge:combat'
/*    */     //   3175: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   3178: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   3181: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   3184: ifne -> 3228
/*    */     //   3187: aload_3
/*    */     //   3188: instanceof net/minecraft/world/entity/player/Player
/*    */     //   3191: ifeq -> 3228
/*    */     //   3194: aload #8
/*    */     //   3196: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3199: ldc_w 'jjkChara'
/*    */     //   3202: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   3205: ifne -> 3216
/*    */     //   3208: aload #8
/*    */     //   3210: instanceof net/minecraft/world/entity/player/Player
/*    */     //   3213: ifeq -> 3228
/*    */     //   3216: dload #17
/*    */     //   3218: aload_1
/*    */     //   3219: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;)D
/*    */     //   3222: dmul
/*    */     //   3223: dstore #17
/*    */     //   3225: iconst_1
/*    */     //   3226: istore #20
/*    */     //   3228: aload #5
/*    */     //   3230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3233: ldc_w 'ignore'
/*    */     //   3236: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   3239: ifeq -> 3292
/*    */     //   3242: aload_3
/*    */     //   3243: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3246: ifeq -> 3292
/*    */     //   3249: aload_3
/*    */     //   3250: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3253: astore #30
/*    */     //   3255: aload #30
/*    */     //   3257: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   3260: invokevirtual m_5776_ : ()Z
/*    */     //   3263: ifne -> 3292
/*    */     //   3266: aload #30
/*    */     //   3268: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   3271: dup
/*    */     //   3272: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.IGNORE_GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3275: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3278: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3281: iconst_1
/*    */     //   3282: iconst_0
/*    */     //   3283: iconst_0
/*    */     //   3284: iconst_0
/*    */     //   3285: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   3288: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   3291: pop
/*    */     //   3292: aload_3
/*    */     //   3293: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3296: ifeq -> 3314
/*    */     //   3299: aload_3
/*    */     //   3300: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3303: astore #30
/*    */     //   3305: aload #30
/*    */     //   3307: invokevirtual m_21223_ : ()F
/*    */     //   3310: f2d
/*    */     //   3311: goto -> 3317
/*    */     //   3314: ldc2_w -1.0
/*    */     //   3317: dstore #9
/*    */     //   3319: dload #17
/*    */     //   3321: dconst_0
/*    */     //   3322: dcmpl
/*    */     //   3323: ifle -> 3525
/*    */     //   3326: aload #4
/*    */     //   3328: instanceof net/minecraft/world/entity/projectile/Projectile
/*    */     //   3331: ifeq -> 3338
/*    */     //   3334: aload #4
/*    */     //   3336: astore #8
/*    */     //   3338: invokestatic get : ()Lnet/minecraftforge/fml/ModList;
/*    */     //   3341: ldc_w 'minepiece'
/*    */     //   3344: invokevirtual isLoaded : (Ljava/lang/String;)Z
/*    */     //   3347: ifeq -> 3474
/*    */     //   3350: aload_3
/*    */     //   3351: aload_2
/*    */     //   3352: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   3355: new net/minecraft/resources/ResourceLocation
/*    */     //   3358: dup
/*    */     //   3359: ldc_w 'forge:combat'
/*    */     //   3362: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   3365: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   3368: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   3371: ifeq -> 3420
/*    */     //   3374: new net/minecraft/world/damagesource/DamageSource
/*    */     //   3377: dup
/*    */     //   3378: aload_1
/*    */     //   3379: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
/*    */     //   3384: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   3387: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
/*    */     //   3392: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   3395: new net/minecraft/resources/ResourceLocation
/*    */     //   3398: dup
/*    */     //   3399: ldc 'jujutsucraft:damage_combat'
/*    */     //   3401: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   3404: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   3407: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
/*    */     //   3412: aload #8
/*    */     //   3414: invokespecial <init> : (Lnet/minecraft/core/Holder;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   3417: goto -> 3464
/*    */     //   3420: new net/minecraft/world/damagesource/DamageSource
/*    */     //   3423: dup
/*    */     //   3424: aload_1
/*    */     //   3425: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
/*    */     //   3430: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   3433: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
/*    */     //   3438: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   3441: new net/minecraft/resources/ResourceLocation
/*    */     //   3444: dup
/*    */     //   3445: ldc_w 'jujutsucraft:damage_curse'
/*    */     //   3448: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   3451: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   3454: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
/*    */     //   3459: aload #8
/*    */     //   3461: invokespecial <init> : (Lnet/minecraft/core/Holder;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   3464: dload #17
/*    */     //   3466: d2f
/*    */     //   3467: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
/*    */     //   3470: pop
/*    */     //   3471: goto -> 3525
/*    */     //   3474: aload_3
/*    */     //   3475: new net/minecraft/world/damagesource/DamageSource
/*    */     //   3478: dup
/*    */     //   3479: aload_1
/*    */     //   3480: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
/*    */     //   3485: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   3488: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
/*    */     //   3493: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   3496: new net/minecraft/resources/ResourceLocation
/*    */     //   3499: dup
/*    */     //   3500: ldc 'jujutsucraft:damage_combat'
/*    */     //   3502: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   3505: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   3508: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
/*    */     //   3513: aload #8
/*    */     //   3515: invokespecial <init> : (Lnet/minecraft/core/Holder;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   3518: dload #17
/*    */     //   3520: d2f
/*    */     //   3521: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
/*    */     //   3524: pop
/*    */     //   3525: aload_3
/*    */     //   3526: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3529: ldc_w 'COOLDOWN_TICKS'
/*    */     //   3532: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   3535: dstore #13
/*    */     //   3537: aload_3
/*    */     //   3538: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3541: ifeq -> 3558
/*    */     //   3544: aload_3
/*    */     //   3545: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3548: astore #30
/*    */     //   3550: aload #30
/*    */     //   3552: invokevirtual m_21223_ : ()F
/*    */     //   3555: goto -> 3561
/*    */     //   3558: ldc_w -1.0
/*    */     //   3561: f2d
/*    */     //   3562: dload #9
/*    */     //   3564: dcmpl
/*    */     //   3565: ifeq -> 5026
/*    */     //   3568: dload #9
/*    */     //   3570: aload_3
/*    */     //   3571: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3574: ifeq -> 3591
/*    */     //   3577: aload_3
/*    */     //   3578: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3581: astore #32
/*    */     //   3583: aload #32
/*    */     //   3585: invokevirtual m_21223_ : ()F
/*    */     //   3588: goto -> 3594
/*    */     //   3591: ldc_w -1.0
/*    */     //   3594: f2d
/*    */     //   3595: dsub
/*    */     //   3596: aload_3
/*    */     //   3597: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3600: ifeq -> 3618
/*    */     //   3603: aload_3
/*    */     //   3604: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3607: astore #31
/*    */     //   3609: aload #31
/*    */     //   3611: invokevirtual m_21233_ : ()F
/*    */     //   3614: f2d
/*    */     //   3615: goto -> 3621
/*    */     //   3618: ldc2_w -1.0
/*    */     //   3621: ldc2_w 0.1
/*    */     //   3624: invokestatic max : (DD)D
/*    */     //   3627: ddiv
/*    */     //   3628: aload_3
/*    */     //   3629: instanceof net/minecraft/world/entity/player/Player
/*    */     //   3632: ifeq -> 3641
/*    */     //   3635: ldc2_w 0.5
/*    */     //   3638: goto -> 3642
/*    */     //   3641: dconst_1
/*    */     //   3642: dmul
/*    */     //   3643: dstore #15
/*    */     //   3645: aload #5
/*    */     //   3647: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3650: ifeq -> 3697
/*    */     //   3653: aload #5
/*    */     //   3655: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3658: astore #31
/*    */     //   3660: aload #31
/*    */     //   3662: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ATTACKING : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3665: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3668: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3671: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3674: ifeq -> 3697
/*    */     //   3677: aload #31
/*    */     //   3679: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ATTACKING : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3682: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3685: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3688: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   3691: invokevirtual m_19564_ : ()I
/*    */     //   3694: goto -> 3698
/*    */     //   3697: iconst_0
/*    */     //   3698: iconst_1
/*    */     //   3699: if_icmplt -> 3710
/*    */     //   3702: dload #15
/*    */     //   3704: ldc2_w 0.2
/*    */     //   3707: dadd
/*    */     //   3708: dstore #15
/*    */     //   3710: aload_3
/*    */     //   3711: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3714: ifeq -> 3740
/*    */     //   3717: aload_3
/*    */     //   3718: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3721: astore #31
/*    */     //   3723: aload #31
/*    */     //   3725: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3728: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3731: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3734: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3737: ifne -> 3745
/*    */     //   3740: iload #22
/*    */     //   3742: ifeq -> 3869
/*    */     //   3745: dload #15
/*    */     //   3747: ldc2_w 0.5
/*    */     //   3750: dmul
/*    */     //   3751: dstore #15
/*    */     //   3753: aload_3
/*    */     //   3754: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3757: ifeq -> 3803
/*    */     //   3760: aload_3
/*    */     //   3761: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3764: astore #32
/*    */     //   3766: aload #32
/*    */     //   3768: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3771: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3774: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3777: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3780: ifeq -> 3803
/*    */     //   3783: aload #32
/*    */     //   3785: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3788: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3791: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3794: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   3797: invokevirtual m_19564_ : ()I
/*    */     //   3800: goto -> 3804
/*    */     //   3803: iconst_0
/*    */     //   3804: ifgt -> 3861
/*    */     //   3807: aload_3
/*    */     //   3808: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3811: ifeq -> 3857
/*    */     //   3814: aload_3
/*    */     //   3815: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3818: astore #33
/*    */     //   3820: aload #33
/*    */     //   3822: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ATTACKING : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3825: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3828: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3831: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3834: ifeq -> 3857
/*    */     //   3837: aload #33
/*    */     //   3839: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ATTACKING : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3842: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3845: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3848: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   3851: invokevirtual m_19564_ : ()I
/*    */     //   3854: goto -> 3858
/*    */     //   3857: iconst_0
/*    */     //   3858: ifle -> 3869
/*    */     //   3861: dload #15
/*    */     //   3863: ldc2_w 0.5
/*    */     //   3866: dmul
/*    */     //   3867: dstore #15
/*    */     //   3869: aload_3
/*    */     //   3870: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   3873: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   3876: new net/minecraft/resources/ResourceLocation
/*    */     //   3879: dup
/*    */     //   3880: ldc_w 'forge:not_living'
/*    */     //   3883: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   3886: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   3889: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   3892: ifne -> 4572
/*    */     //   3895: aload_3
/*    */     //   3896: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   3899: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   3902: new net/minecraft/resources/ResourceLocation
/*    */     //   3905: dup
/*    */     //   3906: ldc 'forge:ranged_ammo'
/*    */     //   3908: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   3911: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   3914: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   3917: ifne -> 4572
/*    */     //   3920: aload_3
/*    */     //   3921: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3924: ifeq -> 3950
/*    */     //   3927: aload_3
/*    */     //   3928: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3931: astore #31
/*    */     //   3933: aload #31
/*    */     //   3935: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3938: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3941: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3944: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3947: ifne -> 4572
/*    */     //   3950: aload_3
/*    */     //   3951: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3954: ifeq -> 3980
/*    */     //   3957: aload_3
/*    */     //   3958: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3961: astore #32
/*    */     //   3963: aload #32
/*    */     //   3965: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.EFFECT_KIRIN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3968: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3971: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3974: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3977: ifne -> 4572
/*    */     //   3980: aload_3
/*    */     //   3981: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3984: ifeq -> 4030
/*    */     //   3987: aload_3
/*    */     //   3988: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3991: astore #33
/*    */     //   3993: aload #33
/*    */     //   3995: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ATTACKING : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3998: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   4001: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   4004: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   4007: ifeq -> 4030
/*    */     //   4010: aload #33
/*    */     //   4012: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ATTACKING : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   4015: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   4018: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   4021: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   4024: invokevirtual m_19564_ : ()I
/*    */     //   4027: goto -> 4031
/*    */     //   4030: iconst_0
/*    */     //   4031: bipush #9
/*    */     //   4033: if_icmpge -> 4572
/*    */     //   4036: aload_2
/*    */     //   4037: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   4040: new net/minecraft/resources/ResourceLocation
/*    */     //   4043: dup
/*    */     //   4044: ldc 'forge:curse'
/*    */     //   4046: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   4049: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   4052: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   4055: ifne -> 4081
/*    */     //   4058: aload_2
/*    */     //   4059: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   4062: new net/minecraft/resources/ResourceLocation
/*    */     //   4065: dup
/*    */     //   4066: ldc_w 'forge:combat'
/*    */     //   4069: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   4072: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   4075: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   4078: ifeq -> 4198
/*    */     //   4081: aload #5
/*    */     //   4083: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   4086: ldc_w 'attack'
/*    */     //   4089: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   4092: ifeq -> 4148
/*    */     //   4095: aload_3
/*    */     //   4096: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   4099: ifeq -> 4145
/*    */     //   4102: aload_3
/*    */     //   4103: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   4106: astore #34
/*    */     //   4108: aload #34
/*    */     //   4110: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   4113: invokevirtual m_5776_ : ()Z
/*    */     //   4116: ifne -> 4145
/*    */     //   4119: aload #34
/*    */     //   4121: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   4124: dup
/*    */     //   4125: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   4128: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   4131: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   4134: iconst_4
/*    */     //   4135: iconst_0
/*    */     //   4136: iconst_0
/*    */     //   4137: iconst_0
/*    */     //   4138: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   4141: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   4144: pop
/*    */     //   4145: goto -> 4198
/*    */     //   4148: aload_3
/*    */     //   4149: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   4152: ifeq -> 4198
/*    */     //   4155: aload_3
/*    */     //   4156: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   4159: astore #34
/*    */     //   4161: aload #34
/*    */     //   4163: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   4166: invokevirtual m_5776_ : ()Z
/*    */     //   4169: ifne -> 4198
/*    */     //   4172: aload #34
/*    */     //   4174: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   4177: dup
/*    */     //   4178: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   4181: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   4184: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   4187: iconst_4
/*    */     //   4188: iconst_0
/*    */     //   4189: iconst_0
/*    */     //   4190: iconst_0
/*    */     //   4191: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   4194: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   4197: pop
/*    */     //   4198: dload #15
/*    */     //   4200: ldc2_w 0.05
/*    */     //   4203: dcmpl
/*    */     //   4204: iflt -> 4572
/*    */     //   4207: aload_3
/*    */     //   4208: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   4211: ifeq -> 4258
/*    */     //   4214: aload_3
/*    */     //   4215: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   4218: astore #34
/*    */     //   4220: aload #34
/*    */     //   4222: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   4225: invokevirtual m_5776_ : ()Z
/*    */     //   4228: ifne -> 4258
/*    */     //   4231: aload #34
/*    */     //   4233: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   4236: dup
/*    */     //   4237: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   4240: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   4243: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   4246: bipush #10
/*    */     //   4248: iconst_0
/*    */     //   4249: iconst_0
/*    */     //   4250: iconst_0
/*    */     //   4251: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   4254: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   4257: pop
/*    */     //   4258: dload #15
/*    */     //   4260: ldc2_w 0.1
/*    */     //   4263: dcmpl
/*    */     //   4264: iflt -> 4572
/*    */     //   4267: aload_3
/*    */     //   4268: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   4271: ifeq -> 4335
/*    */     //   4274: aload_3
/*    */     //   4275: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   4278: astore #34
/*    */     //   4280: aload #34
/*    */     //   4282: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   4285: invokevirtual m_5776_ : ()Z
/*    */     //   4288: ifne -> 4335
/*    */     //   4291: aload #34
/*    */     //   4293: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   4296: dup
/*    */     //   4297: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   4300: dload #15
/*    */     //   4302: ldc2_w 75.0
/*    */     //   4305: dmul
/*    */     //   4306: ldc2_w 60.0
/*    */     //   4309: invokestatic min : (DD)D
/*    */     //   4312: invokestatic round : (D)J
/*    */     //   4315: l2i
/*    */     //   4316: dload #15
/*    */     //   4318: ldc2_w 5.0
/*    */     //   4321: dmul
/*    */     //   4322: invokestatic round : (D)J
/*    */     //   4325: l2i
/*    */     //   4326: iconst_0
/*    */     //   4327: iconst_0
/*    */     //   4328: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   4331: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   4334: pop
/*    */     //   4335: aload_3
/*    */     //   4336: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   4339: ifeq -> 4400
/*    */     //   4342: aload_3
/*    */     //   4343: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   4346: astore #34
/*    */     //   4348: aload #34
/*    */     //   4350: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   4353: invokevirtual m_5776_ : ()Z
/*    */     //   4356: ifne -> 4400
/*    */     //   4359: aload #34
/*    */     //   4361: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   4364: dup
/*    */     //   4365: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   4368: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   4371: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   4374: dload #15
/*    */     //   4376: ldc2_w 75.0
/*    */     //   4379: dmul
/*    */     //   4380: ldc2_w 60.0
/*    */     //   4383: invokestatic min : (DD)D
/*    */     //   4386: invokestatic round : (D)J
/*    */     //   4389: l2i
/*    */     //   4390: iconst_0
/*    */     //   4391: iconst_0
/*    */     //   4392: iconst_0
/*    */     //   4393: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   4396: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   4399: pop
/*    */     //   4400: dload #15
/*    */     //   4402: ldc2_w 0.2
/*    */     //   4405: dcmpl
/*    */     //   4406: iflt -> 4572
/*    */     //   4409: aload_3
/*    */     //   4410: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   4413: ifeq -> 4474
/*    */     //   4416: aload_3
/*    */     //   4417: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   4420: astore #34
/*    */     //   4422: aload #34
/*    */     //   4424: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   4427: invokevirtual m_5776_ : ()Z
/*    */     //   4430: ifne -> 4474
/*    */     //   4433: aload #34
/*    */     //   4435: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   4438: dup
/*    */     //   4439: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   4442: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   4445: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   4448: dload #15
/*    */     //   4450: ldc2_w 75.0
/*    */     //   4453: dmul
/*    */     //   4454: ldc2_w 60.0
/*    */     //   4457: invokestatic min : (DD)D
/*    */     //   4460: invokestatic round : (D)J
/*    */     //   4463: l2i
/*    */     //   4464: iconst_1
/*    */     //   4465: iconst_0
/*    */     //   4466: iconst_0
/*    */     //   4467: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   4470: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   4473: pop
/*    */     //   4474: aload_3
/*    */     //   4475: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   4478: ifeq -> 4525
/*    */     //   4481: aload_3
/*    */     //   4482: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   4485: astore #34
/*    */     //   4487: aload #34
/*    */     //   4489: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   4492: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   4495: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   4498: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   4501: ifeq -> 4525
/*    */     //   4504: aload #34
/*    */     //   4506: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   4509: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   4512: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   4515: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   4518: invokevirtual m_19557_ : ()I
/*    */     //   4521: i2d
/*    */     //   4522: goto -> 4526
/*    */     //   4525: dconst_0
/*    */     //   4526: dstore #17
/*    */     //   4528: dload #17
/*    */     //   4530: dconst_0
/*    */     //   4531: dcmpl
/*    */     //   4532: ifle -> 4572
/*    */     //   4535: dload #17
/*    */     //   4537: ldc2_w 600.0
/*    */     //   4540: dcmpg
/*    */     //   4541: ifgt -> 4572
/*    */     //   4544: aload_3
/*    */     //   4545: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   4548: ifeq -> 4572
/*    */     //   4551: aload_3
/*    */     //   4552: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   4555: astore #34
/*    */     //   4557: aload #34
/*    */     //   4559: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   4562: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   4565: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   4568: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   4571: pop
/*    */     //   4572: iload #23
/*    */     //   4574: ifeq -> 4836
/*    */     //   4577: iconst_0
/*    */     //   4578: istore #23
/*    */     //   4580: aload_1
/*    */     //   4581: instanceof net/minecraft/world/level/Level
/*    */     //   4584: ifeq -> 4715
/*    */     //   4587: aload_1
/*    */     //   4588: checkcast net/minecraft/world/level/Level
/*    */     //   4591: astore #31
/*    */     //   4593: aload #31
/*    */     //   4595: invokevirtual m_5776_ : ()Z
/*    */     //   4598: ifne -> 4661
/*    */     //   4601: aload #31
/*    */     //   4603: aconst_null
/*    */     //   4604: aload_3
/*    */     //   4605: invokevirtual m_20185_ : ()D
/*    */     //   4608: aload_3
/*    */     //   4609: invokevirtual m_20186_ : ()D
/*    */     //   4612: aload_3
/*    */     //   4613: invokevirtual m_20206_ : ()F
/*    */     //   4616: f2d
/*    */     //   4617: ldc2_w 0.5
/*    */     //   4620: dmul
/*    */     //   4621: dadd
/*    */     //   4622: aload_3
/*    */     //   4623: invokevirtual m_20189_ : ()D
/*    */     //   4626: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   4629: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   4632: new net/minecraft/resources/ResourceLocation
/*    */     //   4635: dup
/*    */     //   4636: ldc_w 'jujutsucraft:crush'
/*    */     //   4639: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   4642: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   4647: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   4650: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   4653: fconst_1
/*    */     //   4654: fconst_1
/*    */     //   4655: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*    */     //   4658: goto -> 4715
/*    */     //   4661: aload #31
/*    */     //   4663: aload_3
/*    */     //   4664: invokevirtual m_20185_ : ()D
/*    */     //   4667: aload_3
/*    */     //   4668: invokevirtual m_20186_ : ()D
/*    */     //   4671: aload_3
/*    */     //   4672: invokevirtual m_20206_ : ()F
/*    */     //   4675: f2d
/*    */     //   4676: ldc2_w 0.5
/*    */     //   4679: dmul
/*    */     //   4680: dadd
/*    */     //   4681: aload_3
/*    */     //   4682: invokevirtual m_20189_ : ()D
/*    */     //   4685: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   4688: new net/minecraft/resources/ResourceLocation
/*    */     //   4691: dup
/*    */     //   4692: ldc_w 'jujutsucraft:crush'
/*    */     //   4695: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   4698: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   4703: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   4706: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   4709: fconst_1
/*    */     //   4710: fconst_1
/*    */     //   4711: iconst_0
/*    */     //   4712: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*    */     //   4715: aload_1
/*    */     //   4716: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   4719: ifeq -> 4778
/*    */     //   4722: aload_1
/*    */     //   4723: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   4726: astore #31
/*    */     //   4728: aload #31
/*    */     //   4730: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_NANAMI_2 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   4733: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   4736: checkcast net/minecraft/core/particles/SimpleParticleType
/*    */     //   4739: aload_3
/*    */     //   4740: invokevirtual m_20185_ : ()D
/*    */     //   4743: aload_3
/*    */     //   4744: invokevirtual m_20186_ : ()D
/*    */     //   4747: aload_3
/*    */     //   4748: invokevirtual m_20206_ : ()F
/*    */     //   4751: f2d
/*    */     //   4752: ldc2_w 0.5
/*    */     //   4755: dmul
/*    */     //   4756: dadd
/*    */     //   4757: aload_3
/*    */     //   4758: invokevirtual m_20189_ : ()D
/*    */     //   4761: iconst_1
/*    */     //   4762: ldc2_w 0.5
/*    */     //   4765: ldc2_w 0.5
/*    */     //   4768: ldc2_w 0.5
/*    */     //   4771: ldc2_w 0.25
/*    */     //   4774: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*    */     //   4777: pop
/*    */     //   4778: aload_1
/*    */     //   4779: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   4782: ifeq -> 4836
/*    */     //   4785: aload_1
/*    */     //   4786: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   4789: astore #31
/*    */     //   4791: aload #31
/*    */     //   4793: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*    */     //   4796: aload_3
/*    */     //   4797: invokevirtual m_20185_ : ()D
/*    */     //   4800: aload_3
/*    */     //   4801: invokevirtual m_20186_ : ()D
/*    */     //   4804: aload_3
/*    */     //   4805: invokevirtual m_20206_ : ()F
/*    */     //   4808: f2d
/*    */     //   4809: ldc2_w 0.5
/*    */     //   4812: dmul
/*    */     //   4813: dadd
/*    */     //   4814: aload_3
/*    */     //   4815: invokevirtual m_20189_ : ()D
/*    */     //   4818: bipush #25
/*    */     //   4820: ldc2_w 0.25
/*    */     //   4823: ldc2_w 0.25
/*    */     //   4826: ldc2_w 0.25
/*    */     //   4829: ldc2_w 0.5
/*    */     //   4832: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*    */     //   4835: pop
/*    */     //   4836: iload #25
/*    */     //   4838: ifeq -> 5026
/*    */     //   4841: iconst_0
/*    */     //   4842: istore #25
/*    */     //   4844: aload_1
/*    */     //   4845: instanceof net/minecraft/world/level/Level
/*    */     //   4848: ifeq -> 4983
/*    */     //   4851: aload_1
/*    */     //   4852: checkcast net/minecraft/world/level/Level
/*    */     //   4855: astore #31
/*    */     //   4857: aload #31
/*    */     //   4859: invokevirtual m_5776_ : ()Z
/*    */     //   4862: ifne -> 4927
/*    */     //   4865: aload #31
/*    */     //   4867: aconst_null
/*    */     //   4868: aload_3
/*    */     //   4869: invokevirtual m_20185_ : ()D
/*    */     //   4872: aload_3
/*    */     //   4873: invokevirtual m_20186_ : ()D
/*    */     //   4876: aload_3
/*    */     //   4877: invokevirtual m_20206_ : ()F
/*    */     //   4880: f2d
/*    */     //   4881: ldc2_w 0.5
/*    */     //   4884: dmul
/*    */     //   4885: dadd
/*    */     //   4886: aload_3
/*    */     //   4887: invokevirtual m_20189_ : ()D
/*    */     //   4890: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   4893: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   4896: new net/minecraft/resources/ResourceLocation
/*    */     //   4899: dup
/*    */     //   4900: ldc_w 'jujutsucraft:glass_crash'
/*    */     //   4903: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   4906: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   4911: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   4914: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   4917: fconst_1
/*    */     //   4918: ldc_w 1.2
/*    */     //   4921: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*    */     //   4924: goto -> 4983
/*    */     //   4927: aload #31
/*    */     //   4929: aload_3
/*    */     //   4930: invokevirtual m_20185_ : ()D
/*    */     //   4933: aload_3
/*    */     //   4934: invokevirtual m_20186_ : ()D
/*    */     //   4937: aload_3
/*    */     //   4938: invokevirtual m_20206_ : ()F
/*    */     //   4941: f2d
/*    */     //   4942: ldc2_w 0.5
/*    */     //   4945: dmul
/*    */     //   4946: dadd
/*    */     //   4947: aload_3
/*    */     //   4948: invokevirtual m_20189_ : ()D
/*    */     //   4951: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   4954: new net/minecraft/resources/ResourceLocation
/*    */     //   4957: dup
/*    */     //   4958: ldc_w 'jujutsucraft:glass_crash'
/*    */     //   4961: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   4964: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   4969: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   4972: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   4975: fconst_1
/*    */     //   4976: ldc_w 1.2
/*    */     //   4979: iconst_0
/*    */     //   4980: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*    */     //   4983: aload_1
/*    */     //   4984: sipush #2001
/*    */     //   4987: aload_3
/*    */     //   4988: invokevirtual m_20185_ : ()D
/*    */     //   4991: aload_3
/*    */     //   4992: invokevirtual m_20186_ : ()D
/*    */     //   4995: aload_3
/*    */     //   4996: invokevirtual m_20206_ : ()F
/*    */     //   4999: f2d
/*    */     //   5000: ldc2_w 0.5
/*    */     //   5003: dmul
/*    */     //   5004: dadd
/*    */     //   5005: aload_3
/*    */     //   5006: invokevirtual m_20189_ : ()D
/*    */     //   5009: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   5012: getstatic net/minecraft/world/level/block/Blocks.f_50126_ : Lnet/minecraft/world/level/block/Block;
/*    */     //   5015: invokevirtual m_49966_ : ()Lnet/minecraft/world/level/block/state/BlockState;
/*    */     //   5018: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
/*    */     //   5021: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
/*    */     //   5026: aload_3
/*    */     //   5027: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   5030: ifeq -> 5047
/*    */     //   5033: aload_3
/*    */     //   5034: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   5037: astore #30
/*    */     //   5039: aload #30
/*    */     //   5041: invokevirtual m_21223_ : ()F
/*    */     //   5044: goto -> 5050
/*    */     //   5047: ldc_w -1.0
/*    */     //   5050: f2d
/*    */     //   5051: dload #9
/*    */     //   5053: dcmpl
/*    */     //   5054: ifne -> 5087
/*    */     //   5057: aload_3
/*    */     //   5058: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   5061: ifeq -> 5087
/*    */     //   5064: aload_3
/*    */     //   5065: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   5068: astore #31
/*    */     //   5070: aload #31
/*    */     //   5072: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DAMAGE_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   5075: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   5078: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   5081: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   5084: ifne -> 5409
/*    */     //   5087: aload_3
/*    */     //   5088: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   5091: ifeq -> 5147
/*    */     //   5094: aload_3
/*    */     //   5095: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   5098: astore #32
/*    */     //   5100: aload #32
/*    */     //   5102: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   5105: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   5108: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   5111: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   5114: ifeq -> 5147
/*    */     //   5117: aload_3
/*    */     //   5118: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   5121: ifeq -> 5409
/*    */     //   5124: aload_3
/*    */     //   5125: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   5128: astore #33
/*    */     //   5130: aload #33
/*    */     //   5132: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   5135: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   5138: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   5141: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   5144: ifeq -> 5409
/*    */     //   5147: aload_3
/*    */     //   5148: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   5151: ifeq -> 5197
/*    */     //   5154: aload_3
/*    */     //   5155: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   5158: astore #34
/*    */     //   5160: aload #34
/*    */     //   5162: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   5165: invokevirtual m_5776_ : ()Z
/*    */     //   5168: ifne -> 5197
/*    */     //   5171: aload #34
/*    */     //   5173: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   5176: dup
/*    */     //   5177: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DAMAGE_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   5180: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   5183: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   5186: iconst_3
/*    */     //   5187: iconst_0
/*    */     //   5188: iconst_0
/*    */     //   5189: iconst_0
/*    */     //   5190: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   5193: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   5196: pop
/*    */     //   5197: aload_3
/*    */     //   5198: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   5201: ifeq -> 5248
/*    */     //   5204: aload_3
/*    */     //   5205: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   5208: astore #34
/*    */     //   5210: aload #34
/*    */     //   5212: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   5215: invokevirtual m_5776_ : ()Z
/*    */     //   5218: ifne -> 5248
/*    */     //   5221: aload #34
/*    */     //   5223: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   5226: dup
/*    */     //   5227: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   5230: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   5233: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   5236: bipush #10
/*    */     //   5238: iconst_0
/*    */     //   5239: iconst_0
/*    */     //   5240: iconst_0
/*    */     //   5241: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   5244: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   5247: pop
/*    */     //   5248: aload_2
/*    */     //   5249: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   5252: new net/minecraft/resources/ResourceLocation
/*    */     //   5255: dup
/*    */     //   5256: ldc_w 'forge:combat'
/*    */     //   5259: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   5262: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   5265: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   5268: ifne -> 5409
/*    */     //   5271: iload #22
/*    */     //   5273: ifeq -> 5333
/*    */     //   5276: aload_1
/*    */     //   5277: aload_3
/*    */     //   5278: invokevirtual m_20185_ : ()D
/*    */     //   5281: aload_3
/*    */     //   5282: invokevirtual m_20205_ : ()F
/*    */     //   5285: f2d
/*    */     //   5286: invokestatic random : ()D
/*    */     //   5289: ldc2_w 0.5
/*    */     //   5292: dsub
/*    */     //   5293: dmul
/*    */     //   5294: dadd
/*    */     //   5295: aload_3
/*    */     //   5296: invokevirtual m_20186_ : ()D
/*    */     //   5299: aload_3
/*    */     //   5300: invokevirtual m_20206_ : ()F
/*    */     //   5303: f2d
/*    */     //   5304: invokestatic random : ()D
/*    */     //   5307: dmul
/*    */     //   5308: dadd
/*    */     //   5309: aload_3
/*    */     //   5310: invokevirtual m_20189_ : ()D
/*    */     //   5313: aload_3
/*    */     //   5314: invokevirtual m_20205_ : ()F
/*    */     //   5317: f2d
/*    */     //   5318: invokestatic random : ()D
/*    */     //   5321: ldc2_w 0.5
/*    */     //   5324: dsub
/*    */     //   5325: dmul
/*    */     //   5326: dadd
/*    */     //   5327: aload #5
/*    */     //   5329: aload_3
/*    */     //   5330: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   5333: aload #4
/*    */     //   5335: instanceof net/minecraft/world/entity/projectile/Projectile
/*    */     //   5338: ifne -> 5409
/*    */     //   5341: aload_2
/*    */     //   5342: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   5345: new net/minecraft/resources/ResourceLocation
/*    */     //   5348: dup
/*    */     //   5349: ldc 'forge:curse'
/*    */     //   5351: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   5354: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   5357: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   5360: ifne -> 5386
/*    */     //   5363: aload_2
/*    */     //   5364: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   5367: new net/minecraft/resources/ResourceLocation
/*    */     //   5370: dup
/*    */     //   5371: ldc_w 'forge:combat'
/*    */     //   5374: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   5377: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   5380: invokevirtual m_269533_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   5383: ifeq -> 5400
/*    */     //   5386: aload #5
/*    */     //   5388: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   5391: ldc_w 'attack'
/*    */     //   5394: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   5397: ifeq -> 5409
/*    */     //   5400: aload_1
/*    */     //   5401: aload #5
/*    */     //   5403: aload_3
/*    */     //   5404: dload #6
/*    */     //   5406: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;D)V
/*    */     //   5409: aload #4
/*    */     //   5411: instanceof net/minecraft/world/entity/projectile/Projectile
/*    */     //   5414: ifeq -> 5433
/*    */     //   5417: aload #4
/*    */     //   5419: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   5422: invokevirtual m_5776_ : ()Z
/*    */     //   5425: ifne -> 5433
/*    */     //   5428: aload #4
/*    */     //   5430: invokevirtual m_146870_ : ()V
/*    */     //   5433: aload_3
/*    */     //   5434: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   5437: ldc_w 'COOLDOWN_TICKS'
/*    */     //   5440: dload #13
/*    */     //   5442: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   5445: aload_0
/*    */     //   5446: ifnull -> 5461
/*    */     //   5449: aload_0
/*    */     //   5450: invokevirtual isCancelable : ()Z
/*    */     //   5453: ifeq -> 5461
/*    */     //   5456: aload_0
/*    */     //   5457: iconst_1
/*    */     //   5458: invokevirtual setCanceled : (Z)V
/*    */     //   5461: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #66	-> 0
/*    */     //   #67	-> 18
/*    */     //   #68	-> 19
/*    */     //   #69	-> 22
/*    */     //   #70	-> 25
/*    */     //   #71	-> 28
/*    */     //   #72	-> 31
/*    */     //   #73	-> 34
/*    */     //   #74	-> 37
/*    */     //   #75	-> 40
/*    */     //   #76	-> 43
/*    */     //   #77	-> 46
/*    */     //   #78	-> 49
/*    */     //   #79	-> 52
/*    */     //   #80	-> 55
/*    */     //   #81	-> 58
/*    */     //   #82	-> 63
/*    */     //   #83	-> 68
/*    */     //   #84	-> 90
/*    */     //   #86	-> 91
/*    */     //   #87	-> 94
/*    */     //   #88	-> 101
/*    */     //   #90	-> 118
/*    */     //   #91	-> 170
/*    */     //   #92	-> 177
/*    */     //   #93	-> 184
/*    */     //   #94	-> 191
/*    */     //   #96	-> 198
/*    */     //   #97	-> 223
/*    */     //   #98	-> 253
/*    */     //   #99	-> 280
/*    */     //   #100	-> 310
/*    */     //   #105	-> 313
/*    */     //   #106	-> 343
/*    */     //   #107	-> 373
/*    */     //   #108	-> 427
/*    */     //   #113	-> 430
/*    */     //   #114	-> 435
/*    */     //   #115	-> 446
/*    */     //   #117	-> 451
/*    */     //   #119	-> 452
/*    */     //   #120	-> 496
/*    */     //   #121	-> 500
/*    */     //   #122	-> 503
/*    */     //   #123	-> 533
/*    */     //   #124	-> 582
/*    */     //   #127	-> 585
/*    */     //   #128	-> 590
/*    */     //   #129	-> 637
/*    */     //   #130	-> 692
/*    */     //   #131	-> 741
/*    */     //   #135	-> 744
/*    */     //   #136	-> 764
/*    */     //   #137	-> 806
/*    */     //   #138	-> 809
/*    */     //   #139	-> 847
/*    */     //   #140	-> 871
/*    */     //   #144	-> 874
/*    */     //   #145	-> 918
/*    */     //   #146	-> 964
/*    */     //   #148	-> 967
/*    */     //   #149	-> 972
/*    */     //   #150	-> 988
/*    */     //   #151	-> 1013
/*    */     //   #154	-> 1016
/*    */     //   #155	-> 1036
/*    */     //   #156	-> 1088
/*    */     //   #157	-> 1100
/*    */     //   #158	-> 1158
/*    */     //   #159	-> 1174
/*    */     //   #162	-> 1177
/*    */     //   #163	-> 1207
/*    */     //   #164	-> 1237
/*    */     //   #165	-> 1291
/*    */     //   #168	-> 1294
/*    */     //   #169	-> 1302
/*    */     //   #171	-> 1305
/*    */     //   #172	-> 1312
/*    */     //   #175	-> 1315
/*    */     //   #176	-> 1320
/*    */     //   #177	-> 1331
/*    */     //   #180	-> 1339
/*    */     //   #181	-> 1347
/*    */     //   #182	-> 1360
/*    */     //   #183	-> 1372
/*    */     //   #184	-> 1378
/*    */     //   #188	-> 1391
/*    */     //   #189	-> 1425
/*    */     //   #191	-> 1428
/*    */     //   #192	-> 1433
/*    */     //   #194	-> 1434
/*    */     //   #195	-> 1478
/*    */     //   #197	-> 1479
/*    */     //   #198	-> 1482
/*    */     //   #199	-> 1490
/*    */     //   #201	-> 1508
/*    */     //   #202	-> 1512
/*    */     //   #203	-> 1543
/*    */     //   #204	-> 1560
/*    */     //   #205	-> 1602
/*    */     //   #208	-> 1619
/*    */     //   #209	-> 1627
/*    */     //   #211	-> 1631
/*    */     //   #212	-> 1638
/*    */     //   #213	-> 1642
/*    */     //   #214	-> 1671
/*    */     //   #215	-> 1718
/*    */     //   #217	-> 1730
/*    */     //   #218	-> 1738
/*    */     //   #219	-> 1768
/*    */     //   #220	-> 1774
/*    */     //   #222	-> 1781
/*    */     //   #223	-> 1802
/*    */     //   #224	-> 1816
/*    */     //   #225	-> 1819
/*    */     //   #227	-> 1822
/*    */     //   #228	-> 1836
/*    */     //   #231	-> 1839
/*    */     //   #232	-> 1873
/*    */     //   #233	-> 1876
/*    */     //   #234	-> 1915
/*    */     //   #235	-> 1943
/*    */     //   #238	-> 1994
/*    */     //   #239	-> 2012
/*    */     //   #240	-> 2040
/*    */     //   #245	-> 2066
/*    */     //   #246	-> 2087
/*    */     //   #247	-> 2108
/*    */     //   #248	-> 2122
/*    */     //   #249	-> 2129
/*    */     //   #250	-> 2152
/*    */     //   #251	-> 2159
/*    */     //   #253	-> 2182
/*    */     //   #256	-> 2195
/*    */     //   #257	-> 2202
/*    */     //   #258	-> 2215
/*    */     //   #259	-> 2218
/*    */     //   #260	-> 2224
/*    */     //   #261	-> 2231
/*    */     //   #262	-> 2244
/*    */     //   #263	-> 2260
/*    */     //   #264	-> 2263
/*    */     //   #269	-> 2266
/*    */     //   #270	-> 2330
/*    */     //   #271	-> 2353
/*    */     //   #272	-> 2366
/*    */     //   #273	-> 2381
/*    */     //   #274	-> 2389
/*    */     //   #275	-> 2392
/*    */     //   #277	-> 2395
/*    */     //   #278	-> 2410
/*    */     //   #279	-> 2415
/*    */     //   #280	-> 2423
/*    */     //   #281	-> 2426
/*    */     //   #285	-> 2432
/*    */     //   #286	-> 2446
/*    */     //   #287	-> 2460
/*    */     //   #288	-> 2476
/*    */     //   #293	-> 2479
/*    */     //   #294	-> 2502
/*    */     //   #295	-> 2511
/*    */     //   #296	-> 2532
/*    */     //   #297	-> 2535
/*    */     //   #300	-> 2538
/*    */     //   #301	-> 2570
/*    */     //   #302	-> 2600
/*    */     //   #303	-> 2654
/*    */     //   #304	-> 2706
/*    */     //   #305	-> 2749
/*    */     //   #307	-> 2760
/*    */     //   #308	-> 2786
/*    */     //   #313	-> 2838
/*    */     //   #314	-> 2856
/*    */     //   #315	-> 2878
/*    */     //   #316	-> 2889
/*    */     //   #317	-> 2914
/*    */     //   #318	-> 2919
/*    */     //   #321	-> 2922
/*    */     //   #322	-> 2963
/*    */     //   #323	-> 3000
/*    */     //   #324	-> 3023
/*    */     //   #325	-> 3039
/*    */     //   #326	-> 3059
/*    */     //   #327	-> 3097
/*    */     //   #328	-> 3136
/*    */     //   #329	-> 3144
/*    */     //   #333	-> 3147
/*    */     //   #334	-> 3161
/*    */     //   #336	-> 3164
/*    */     //   #337	-> 3187
/*    */     //   #338	-> 3194
/*    */     //   #339	-> 3216
/*    */     //   #340	-> 3225
/*    */     //   #345	-> 3228
/*    */     //   #346	-> 3242
/*    */     //   #347	-> 3266
/*    */     //   #349	-> 3292
/*    */     //   #350	-> 3319
/*    */     //   #351	-> 3326
/*    */     //   #352	-> 3334
/*    */     //   #354	-> 3338
/*    */     //   #355	-> 3350
/*    */     //   #356	-> 3351
/*    */     //   #357	-> 3374
/*    */     //   #358	-> 3420
/*    */     //   #355	-> 3467
/*    */     //   #361	-> 3474
/*    */     //   #365	-> 3525
/*    */     //   #367	-> 3537
/*    */     //   #368	-> 3568
/*    */     //   #369	-> 3645
/*    */     //   #370	-> 3702
/*    */     //   #372	-> 3710
/*    */     //   #373	-> 3745
/*    */     //   #374	-> 3753
/*    */     //   #375	-> 3807
/*    */     //   #376	-> 3861
/*    */     //   #379	-> 3869
/*    */     //   #380	-> 3920
/*    */     //   #381	-> 3957
/*    */     //   #382	-> 3980
/*    */     //   #383	-> 4036
/*    */     //   #384	-> 4081
/*    */     //   #385	-> 4095
/*    */     //   #386	-> 4119
/*    */     //   #388	-> 4148
/*    */     //   #389	-> 4172
/*    */     //   #392	-> 4198
/*    */     //   #393	-> 4207
/*    */     //   #394	-> 4231
/*    */     //   #395	-> 4258
/*    */     //   #396	-> 4267
/*    */     //   #397	-> 4291
/*    */     //   #398	-> 4335
/*    */     //   #399	-> 4359
/*    */     //   #400	-> 4400
/*    */     //   #401	-> 4409
/*    */     //   #402	-> 4433
/*    */     //   #403	-> 4474
/*    */     //   #404	-> 4504
/*    */     //   #405	-> 4525
/*    */     //   #406	-> 4528
/*    */     //   #407	-> 4544
/*    */     //   #408	-> 4557
/*    */     //   #415	-> 4572
/*    */     //   #416	-> 4577
/*    */     //   #417	-> 4580
/*    */     //   #418	-> 4593
/*    */     //   #419	-> 4601
/*    */     //   #422	-> 4661
/*    */     //   #426	-> 4715
/*    */     //   #427	-> 4728
/*    */     //   #428	-> 4778
/*    */     //   #429	-> 4791
/*    */     //   #431	-> 4836
/*    */     //   #432	-> 4841
/*    */     //   #433	-> 4844
/*    */     //   #434	-> 4857
/*    */     //   #435	-> 4865
/*    */     //   #438	-> 4927
/*    */     //   #442	-> 4983
/*    */     //   #445	-> 5026
/*    */     //   #446	-> 5094
/*    */     //   #447	-> 5124
/*    */     //   #448	-> 5147
/*    */     //   #449	-> 5171
/*    */     //   #450	-> 5197
/*    */     //   #451	-> 5221
/*    */     //   #452	-> 5248
/*    */     //   #453	-> 5271
/*    */     //   #454	-> 5276
/*    */     //   #457	-> 5333
/*    */     //   #458	-> 5341
/*    */     //   #459	-> 5388
/*    */     //   #461	-> 5400
/*    */     //   #467	-> 5409
/*    */     //   #468	-> 5417
/*    */     //   #469	-> 5428
/*    */     //   #471	-> 5433
/*    */     //   #472	-> 5445
/*    */     //   #473	-> 5456
/*    */     //   #476	-> 5461
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   236	17	29	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   293	20	30	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   326	17	29	_livEnt11	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   386	37	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   356	74	30	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   518	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   548	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   570	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   603	11	29	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
/*    */     //   629	8	30	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
/*    */     //   650	8	31	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
/*    */     //   679	8	32	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
/*    */     //   705	8	33	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
/*    */     //   729	8	34	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
/*    */     //   822	17	29	_livEnt35	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   854	17	30	_livEnt36	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   887	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   933	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1051	49	29	_livEnt48	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1083	17	30	_livEnt49	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1115	37	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1190	17	29	_livEnt52	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1250	37	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1220	74	30	_livEnt53	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1527	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1657	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1751	17	30	_livEnt77	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1854	11	30	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1899	16	30	_plrCldCheck83	Lnet/minecraft/world/entity/player/Player;
/*    */     //   2281	37	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2366	15	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2336	59	31	_livEnt102	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2613	37	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2671	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2583	255	31	_livEnt113	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2553	285	30	_livEnt112	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2976	17	30	_livEnt126	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3006	17	31	_livEnt127	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3046	49	32	_plr129	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   3255	37	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3305	9	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3550	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3583	8	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3609	9	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3660	37	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3723	17	31	_livEnt154	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3766	37	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3820	37	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3933	17	31	_livEnt159	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3963	17	32	_livEnt160	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3993	37	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   4108	37	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   4161	37	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   4220	38	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   4280	55	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   4348	52	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   4422	52	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   4487	38	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   4557	15	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   4593	122	31	_level	Lnet/minecraft/world/level/Level;
/*    */     //   4728	50	31	_level	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   4791	45	31	_level	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   4857	126	31	_level	Lnet/minecraft/world/level/Level;
/*    */     //   5039	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   5070	17	31	_livEnt199	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   5100	47	32	_livEnt200	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   5130	17	33	_livEnt201	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   5160	37	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   5210	38	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	5462	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	5462	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	5462	2	damagesource	Lnet/minecraft/world/damagesource/DamageSource;
/*    */     //   0	5462	3	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   0	5462	4	immediatesourceentity	Lnet/minecraft/world/entity/Entity;
/*    */     //   0	5462	5	sourceentity	Lnet/minecraft/world/entity/Entity;
/*    */     //   0	5462	6	amount	D
/*    */     //   22	5440	8	entity_a	Lnet/minecraft/world/entity/Entity;
/*    */     //   25	5437	9	old_health	D
/*    */     //   28	5434	11	NUM2	D
/*    */     //   31	5431	13	old_cooldown	D
/*    */     //   34	5428	15	NUM1	D
/*    */     //   37	5425	17	Damage_amount	D
/*    */     //   40	5422	19	cancel	Z
/*    */     //   43	5419	20	changeDamage	Z
/*    */     //   46	5416	21	logic_a	Z
/*    */     //   49	5413	22	guard	Z
/*    */     //   52	5410	23	critical_nanami	Z
/*    */     //   55	5407	24	use_curse	Z
/*    */     //   58	5404	25	critical_ice	Z
/*    */     //   63	5399	26	mainHandItem	Lnet/minecraft/world/item/ItemStack;
/*    */     //   68	5394	27	item_head	Lnet/minecraft/world/item/ItemStack;
/*    */     //   94	5368	28	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
/*    */     //   1482	3980	29	pVarsSource	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenEntityTakesDamageProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */