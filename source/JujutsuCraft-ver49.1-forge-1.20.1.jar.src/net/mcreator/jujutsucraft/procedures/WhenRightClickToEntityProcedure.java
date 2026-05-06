/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.event.entity.player.PlayerInteractEvent;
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
/*    */ @EventBusSubscriber
/*    */ public class WhenRightClickToEntityProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onRightClickEntity(PlayerInteractEvent.EntityInteract event) {
/* 42 */     if (event.getHand() != event.getEntity().m_7655_())
/*    */       return; 
/* 44 */     execute((Event)event, (LevelAccessor)event.getLevel(), event.getTarget(), (Entity)event.getEntity());
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
/* 48 */     execute(null, world, entity, sourceentity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, Entity sourceentity) {
/*    */     // Byte code:
/*    */     //   0: aload_2
/*    */     //   1: ifnull -> 8
/*    */     //   4: aload_3
/*    */     //   5: ifnonnull -> 9
/*    */     //   8: return
/*    */     //   9: dconst_0
/*    */     //   10: dstore #4
/*    */     //   12: dconst_0
/*    */     //   13: dstore #6
/*    */     //   15: iconst_0
/*    */     //   16: istore #8
/*    */     //   18: aconst_null
/*    */     //   19: astore #9
/*    */     //   21: aload_3
/*    */     //   22: instanceof net/minecraft/world/entity/player/Player
/*    */     //   25: ifeq -> 59
/*    */     //   28: aload_3
/*    */     //   29: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   32: aconst_null
/*    */     //   33: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   36: aconst_null
/*    */     //   37: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   40: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   43: astore #9
/*    */     //   45: aload #9
/*    */     //   47: getfield PlayerCurseTechnique : D
/*    */     //   50: dstore #4
/*    */     //   52: aload #9
/*    */     //   54: getfield PlayerCurseTechnique2 : D
/*    */     //   57: dstore #6
/*    */     //   59: aload_3
/*    */     //   60: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   63: ifeq -> 415
/*    */     //   66: aload_3
/*    */     //   67: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   70: astore #10
/*    */     //   72: aload #10
/*    */     //   74: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   77: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   80: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   83: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   86: ifeq -> 415
/*    */     //   89: aload_3
/*    */     //   90: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   93: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   96: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_FINGER : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   99: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   102: if_acmpne -> 415
/*    */     //   105: iconst_0
/*    */     //   106: istore #8
/*    */     //   108: aload_2
/*    */     //   109: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiEntity
/*    */     //   112: ifne -> 122
/*    */     //   115: aload_2
/*    */     //   116: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShibuyaEntity
/*    */     //   119: ifeq -> 216
/*    */     //   122: iconst_1
/*    */     //   123: istore #8
/*    */     //   125: aload_1
/*    */     //   126: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   129: ifeq -> 213
/*    */     //   132: aload_1
/*    */     //   133: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   136: astore #11
/*    */     //   138: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.SUKUNA : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   141: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   144: checkcast net/minecraft/world/entity/EntityType
/*    */     //   147: aload #11
/*    */     //   149: aload_2
/*    */     //   150: invokevirtual m_20185_ : ()D
/*    */     //   153: aload_2
/*    */     //   154: invokevirtual m_20186_ : ()D
/*    */     //   157: aload_2
/*    */     //   158: invokevirtual m_20189_ : ()D
/*    */     //   161: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   164: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
/*    */     //   167: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
/*    */     //   170: astore #12
/*    */     //   172: aload #12
/*    */     //   174: ifnull -> 213
/*    */     //   177: aload #12
/*    */     //   179: aload_2
/*    */     //   180: invokevirtual m_146908_ : ()F
/*    */     //   183: invokevirtual m_146922_ : (F)V
/*    */     //   186: aload #12
/*    */     //   188: aload_2
/*    */     //   189: invokevirtual m_146908_ : ()F
/*    */     //   192: invokevirtual m_5618_ : (F)V
/*    */     //   195: aload #12
/*    */     //   197: aload_2
/*    */     //   198: invokevirtual m_146908_ : ()F
/*    */     //   201: invokevirtual m_5616_ : (F)V
/*    */     //   204: aload #12
/*    */     //   206: aload_2
/*    */     //   207: invokevirtual m_146909_ : ()F
/*    */     //   210: invokevirtual m_146926_ : (F)V
/*    */     //   213: goto -> 321
/*    */     //   216: aload_2
/*    */     //   217: instanceof net/mcreator/jujutsucraft/entity/FushiguroMegumiEntity
/*    */     //   220: ifne -> 230
/*    */     //   223: aload_2
/*    */     //   224: instanceof net/mcreator/jujutsucraft/entity/FushiguroMegumiShibuyaEntity
/*    */     //   227: ifeq -> 321
/*    */     //   230: iconst_1
/*    */     //   231: istore #8
/*    */     //   233: aload_1
/*    */     //   234: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   237: ifeq -> 321
/*    */     //   240: aload_1
/*    */     //   241: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   244: astore #11
/*    */     //   246: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.SUKUNA_FUSHIGURO : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   249: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   252: checkcast net/minecraft/world/entity/EntityType
/*    */     //   255: aload #11
/*    */     //   257: aload_2
/*    */     //   258: invokevirtual m_20185_ : ()D
/*    */     //   261: aload_2
/*    */     //   262: invokevirtual m_20186_ : ()D
/*    */     //   265: aload_2
/*    */     //   266: invokevirtual m_20189_ : ()D
/*    */     //   269: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   272: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
/*    */     //   275: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
/*    */     //   278: astore #12
/*    */     //   280: aload #12
/*    */     //   282: ifnull -> 321
/*    */     //   285: aload #12
/*    */     //   287: aload_2
/*    */     //   288: invokevirtual m_146908_ : ()F
/*    */     //   291: invokevirtual m_146922_ : (F)V
/*    */     //   294: aload #12
/*    */     //   296: aload_2
/*    */     //   297: invokevirtual m_146908_ : ()F
/*    */     //   300: invokevirtual m_5618_ : (F)V
/*    */     //   303: aload #12
/*    */     //   305: aload_2
/*    */     //   306: invokevirtual m_146908_ : ()F
/*    */     //   309: invokevirtual m_5616_ : (F)V
/*    */     //   312: aload #12
/*    */     //   314: aload_2
/*    */     //   315: invokevirtual m_146909_ : ()F
/*    */     //   318: invokevirtual m_146926_ : (F)V
/*    */     //   321: iload #8
/*    */     //   323: ifeq -> 415
/*    */     //   326: aload_3
/*    */     //   327: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   330: ifeq -> 348
/*    */     //   333: aload_3
/*    */     //   334: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   337: astore #11
/*    */     //   339: aload #11
/*    */     //   341: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*    */     //   344: iconst_1
/*    */     //   345: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
/*    */     //   348: aload_3
/*    */     //   349: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   352: ifeq -> 376
/*    */     //   355: aload_3
/*    */     //   356: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   359: astore #11
/*    */     //   361: aload #11
/*    */     //   363: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   366: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   369: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   372: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   375: pop
/*    */     //   376: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   379: astore #11
/*    */     //   381: aload_3
/*    */     //   382: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   385: aconst_null
/*    */     //   386: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   389: aload #11
/*    */     //   391: aload_3
/*    */     //   392: <illegal opcode> accept : (Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*    */     //   397: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*    */     //   400: aload_2
/*    */     //   401: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   404: invokevirtual m_5776_ : ()Z
/*    */     //   407: ifne -> 414
/*    */     //   410: aload_2
/*    */     //   411: invokevirtual m_146870_ : ()V
/*    */     //   414: return
/*    */     //   415: aload_3
/*    */     //   416: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   419: ifeq -> 506
/*    */     //   422: aload_3
/*    */     //   423: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   426: astore #10
/*    */     //   428: aload #10
/*    */     //   430: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   433: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   436: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   439: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   442: ifeq -> 506
/*    */     //   445: aload_3
/*    */     //   446: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   449: ifeq -> 475
/*    */     //   452: aload_3
/*    */     //   453: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   456: astore #11
/*    */     //   458: aload #11
/*    */     //   460: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   463: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   466: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   469: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   472: ifne -> 505
/*    */     //   475: aload_3
/*    */     //   476: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   479: ifeq -> 506
/*    */     //   482: aload_3
/*    */     //   483: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   486: astore #12
/*    */     //   488: aload #12
/*    */     //   490: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   493: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   496: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   499: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   502: ifeq -> 506
/*    */     //   505: return
/*    */     //   506: aload_2
/*    */     //   507: instanceof net/mcreator/jujutsucraft/entity/DomainExpansionEntityEntity
/*    */     //   510: ifne -> 543
/*    */     //   513: aload_2
/*    */     //   514: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   517: ifeq -> 544
/*    */     //   520: aload_2
/*    */     //   521: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   524: astore #10
/*    */     //   526: aload #10
/*    */     //   528: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   531: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   534: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   537: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   540: ifeq -> 544
/*    */     //   543: return
/*    */     //   544: dload #4
/*    */     //   546: ldc2_w 19.0
/*    */     //   549: dcmpl
/*    */     //   550: ifeq -> 562
/*    */     //   553: dload #6
/*    */     //   555: ldc2_w 19.0
/*    */     //   558: dcmpl
/*    */     //   559: ifne -> 725
/*    */     //   562: aload_2
/*    */     //   563: instanceof net/mcreator/jujutsucraft/entity/FrameEntity
/*    */     //   566: ifne -> 725
/*    */     //   569: aload_2
/*    */     //   570: instanceof net/mcreator/jujutsucraft/entity/EntityProjectionSorceryEntity
/*    */     //   573: ifne -> 725
/*    */     //   576: aload_2
/*    */     //   577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   580: ldc_w 'select'
/*    */     //   583: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   586: dconst_0
/*    */     //   587: dcmpl
/*    */     //   588: ifne -> 725
/*    */     //   591: aload_2
/*    */     //   592: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   595: ifeq -> 621
/*    */     //   598: aload_2
/*    */     //   599: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   602: astore #10
/*    */     //   604: aload #10
/*    */     //   606: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PROJECTION_SORCERY : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   609: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   612: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   615: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   618: ifne -> 725
/*    */     //   621: aload #9
/*    */     //   623: getfield PlayerCursePower : D
/*    */     //   626: aload #9
/*    */     //   628: getfield PlayerCursePowerChange : D
/*    */     //   631: dadd
/*    */     //   632: ldc2_w 40.0
/*    */     //   635: dcmpl
/*    */     //   636: iflt -> 725
/*    */     //   639: aload #9
/*    */     //   641: dup
/*    */     //   642: getfield PlayerCursePowerChange : D
/*    */     //   645: ldc2_w 40.0
/*    */     //   648: dsub
/*    */     //   649: putfield PlayerCursePowerChange : D
/*    */     //   652: aload_2
/*    */     //   653: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   656: ifeq -> 703
/*    */     //   659: aload_2
/*    */     //   660: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   663: astore #11
/*    */     //   665: aload #11
/*    */     //   667: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   670: invokevirtual m_5776_ : ()Z
/*    */     //   673: ifne -> 703
/*    */     //   676: aload #11
/*    */     //   678: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   681: dup
/*    */     //   682: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PROJECTION_SORCERY : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   685: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   688: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   691: bipush #50
/*    */     //   693: iconst_0
/*    */     //   694: iconst_0
/*    */     //   695: iconst_0
/*    */     //   696: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   699: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   702: pop
/*    */     //   703: aload_3
/*    */     //   704: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   707: ifeq -> 725
/*    */     //   710: aload_3
/*    */     //   711: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   714: astore #11
/*    */     //   716: aload #11
/*    */     //   718: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*    */     //   721: iconst_1
/*    */     //   722: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
/*    */     //   725: dload #4
/*    */     //   727: ldc2_w 24.0
/*    */     //   730: dcmpl
/*    */     //   731: ifeq -> 743
/*    */     //   734: dload #6
/*    */     //   736: ldc2_w 24.0
/*    */     //   739: dcmpl
/*    */     //   740: ifne -> 1026
/*    */     //   743: aload_2
/*    */     //   744: invokevirtual m_146889_ : ()F
/*    */     //   747: ldc_w 100.0
/*    */     //   750: fmul
/*    */     //   751: ldc_w 5.0
/*    */     //   754: fcmpg
/*    */     //   755: ifge -> 1026
/*    */     //   758: aload #9
/*    */     //   760: getfield PlayerCursePower : D
/*    */     //   763: aload #9
/*    */     //   765: getfield PlayerCursePowerChange : D
/*    */     //   768: dadd
/*    */     //   769: ldc2_w 40.0
/*    */     //   772: dcmpl
/*    */     //   773: iflt -> 1026
/*    */     //   776: aload #9
/*    */     //   778: dup
/*    */     //   779: getfield PlayerCursePowerChange : D
/*    */     //   782: ldc2_w 40.0
/*    */     //   785: dsub
/*    */     //   786: putfield PlayerCursePowerChange : D
/*    */     //   789: aload_1
/*    */     //   790: instanceof net/minecraft/world/level/Level
/*    */     //   793: ifeq -> 908
/*    */     //   796: aload_1
/*    */     //   797: checkcast net/minecraft/world/level/Level
/*    */     //   800: astore #10
/*    */     //   802: aload #10
/*    */     //   804: invokevirtual m_5776_ : ()Z
/*    */     //   807: ifne -> 862
/*    */     //   810: aload #10
/*    */     //   812: aconst_null
/*    */     //   813: aload_2
/*    */     //   814: invokevirtual m_20185_ : ()D
/*    */     //   817: aload_2
/*    */     //   818: invokevirtual m_20186_ : ()D
/*    */     //   821: aload_2
/*    */     //   822: invokevirtual m_20189_ : ()D
/*    */     //   825: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   828: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   831: new net/minecraft/resources/ResourceLocation
/*    */     //   834: dup
/*    */     //   835: ldc_w 'jujutsucraft:ice_generate'
/*    */     //   838: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   841: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   846: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   849: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   852: ldc_w 0.5
/*    */     //   855: fconst_1
/*    */     //   856: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*    */     //   859: goto -> 908
/*    */     //   862: aload #10
/*    */     //   864: aload_2
/*    */     //   865: invokevirtual m_20185_ : ()D
/*    */     //   868: aload_2
/*    */     //   869: invokevirtual m_20186_ : ()D
/*    */     //   872: aload_2
/*    */     //   873: invokevirtual m_20189_ : ()D
/*    */     //   876: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   879: new net/minecraft/resources/ResourceLocation
/*    */     //   882: dup
/*    */     //   883: ldc_w 'jujutsucraft:ice_generate'
/*    */     //   886: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   889: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   894: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   897: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   900: ldc_w 0.5
/*    */     //   903: fconst_1
/*    */     //   904: iconst_0
/*    */     //   905: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*    */     //   908: aload_2
/*    */     //   909: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   912: ifeq -> 953
/*    */     //   915: aload_2
/*    */     //   916: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   919: astore #10
/*    */     //   921: aload #10
/*    */     //   923: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   926: invokevirtual m_5776_ : ()Z
/*    */     //   929: ifne -> 953
/*    */     //   932: aload #10
/*    */     //   934: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   937: dup
/*    */     //   938: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   941: bipush #20
/*    */     //   943: iconst_5
/*    */     //   944: iconst_0
/*    */     //   945: iconst_0
/*    */     //   946: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   949: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   952: pop
/*    */     //   953: aload_2
/*    */     //   954: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   957: ifeq -> 998
/*    */     //   960: aload_2
/*    */     //   961: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   964: astore #10
/*    */     //   966: aload #10
/*    */     //   968: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   971: invokevirtual m_5776_ : ()Z
/*    */     //   974: ifne -> 998
/*    */     //   977: aload #10
/*    */     //   979: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   982: dup
/*    */     //   983: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   986: bipush #80
/*    */     //   988: iconst_1
/*    */     //   989: iconst_0
/*    */     //   990: iconst_0
/*    */     //   991: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   994: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   997: pop
/*    */     //   998: aload_2
/*    */     //   999: bipush #100
/*    */     //   1001: invokevirtual m_146917_ : (I)V
/*    */     //   1004: aload_3
/*    */     //   1005: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1008: ifeq -> 1026
/*    */     //   1011: aload_3
/*    */     //   1012: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1015: astore #10
/*    */     //   1017: aload #10
/*    */     //   1019: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*    */     //   1022: iconst_1
/*    */     //   1023: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
/*    */     //   1026: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #52	-> 0
/*    */     //   #53	-> 8
/*    */     //   #54	-> 9
/*    */     //   #55	-> 12
/*    */     //   #56	-> 15
/*    */     //   #57	-> 18
/*    */     //   #58	-> 21
/*    */     //   #59	-> 28
/*    */     //   #60	-> 45
/*    */     //   #61	-> 52
/*    */     //   #63	-> 59
/*    */     //   #64	-> 105
/*    */     //   #65	-> 108
/*    */     //   #66	-> 122
/*    */     //   #67	-> 125
/*    */     //   #68	-> 138
/*    */     //   #69	-> 172
/*    */     //   #70	-> 177
/*    */     //   #71	-> 186
/*    */     //   #72	-> 195
/*    */     //   #73	-> 204
/*    */     //   #75	-> 213
/*    */     //   #76	-> 216
/*    */     //   #77	-> 230
/*    */     //   #78	-> 233
/*    */     //   #79	-> 246
/*    */     //   #80	-> 280
/*    */     //   #81	-> 285
/*    */     //   #82	-> 294
/*    */     //   #83	-> 303
/*    */     //   #84	-> 312
/*    */     //   #88	-> 321
/*    */     //   #89	-> 326
/*    */     //   #90	-> 339
/*    */     //   #91	-> 348
/*    */     //   #92	-> 361
/*    */     //   #94	-> 376
/*    */     //   #95	-> 381
/*    */     //   #100	-> 400
/*    */     //   #101	-> 410
/*    */     //   #102	-> 414
/*    */     //   #105	-> 415
/*    */     //   #106	-> 452
/*    */     //   #107	-> 482
/*    */     //   #108	-> 505
/*    */     //   #110	-> 506
/*    */     //   #111	-> 543
/*    */     //   #113	-> 544
/*    */     //   #114	-> 562
/*    */     //   #115	-> 576
/*    */     //   #116	-> 621
/*    */     //   #117	-> 639
/*    */     //   #118	-> 652
/*    */     //   #119	-> 676
/*    */     //   #120	-> 703
/*    */     //   #121	-> 716
/*    */     //   #126	-> 725
/*    */     //   #127	-> 743
/*    */     //   #128	-> 758
/*    */     //   #129	-> 776
/*    */     //   #130	-> 789
/*    */     //   #131	-> 802
/*    */     //   #132	-> 810
/*    */     //   #134	-> 862
/*    */     //   #137	-> 908
/*    */     //   #138	-> 932
/*    */     //   #139	-> 953
/*    */     //   #140	-> 977
/*    */     //   #141	-> 998
/*    */     //   #142	-> 1004
/*    */     //   #143	-> 1017
/*    */     //   #147	-> 1026
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   172	41	12	entityToSpawn	Lnet/minecraft/world/entity/Entity;
/*    */     //   138	75	11	_level	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   280	41	12	entityToSpawn	Lnet/minecraft/world/entity/Entity;
/*    */     //   246	75	11	_level	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   339	9	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   361	15	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   381	19	11	_setval	Lnet/minecraft/world/item/ItemStack;
/*    */     //   72	343	10	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   458	17	11	_livEnt24	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   488	17	12	_livEnt25	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   428	78	10	_livEnt23	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   526	17	10	_livEnt27	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   604	17	10	_livEnt31	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   665	38	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   716	9	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   802	106	10	_level	Lnet/minecraft/world/level/Level;
/*    */     //   921	32	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   966	32	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1017	9	10	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	1027	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	1027	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	1027	2	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   0	1027	3	sourceentity	Lnet/minecraft/world/entity/Entity;
/*    */     //   12	1015	4	T1	D
/*    */     //   15	1012	6	T2	D
/*    */     //   18	1009	8	right_clicked	Z
/*    */     //   21	1006	9	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenRightClickToEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */