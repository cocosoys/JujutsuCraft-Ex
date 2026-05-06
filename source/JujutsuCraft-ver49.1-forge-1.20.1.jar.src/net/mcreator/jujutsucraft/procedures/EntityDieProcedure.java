/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.damagesource.DamageSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.event.entity.living.LivingDeathEvent;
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
/*    */ @EventBusSubscriber
/*    */ public class EntityDieProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onEntityDeath(LivingDeathEvent event) {
/* 40 */     if (event != null && event.getEntity() != null) {
/* 41 */       execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getEntity().m_20185_(), event.getEntity().m_20186_(), event.getEntity().m_20189_(), event.getSource(), (Entity)event.getEntity());
/*    */     }
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity) {
/* 46 */     execute(null, world, x, y, z, damagesource, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload #8
/*    */     //   2: ifnull -> 10
/*    */     //   5: aload #9
/*    */     //   7: ifnonnull -> 11
/*    */     //   10: return
/*    */     //   11: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   14: astore #10
/*    */     //   16: ldc ''
/*    */     //   18: astore #11
/*    */     //   20: ldc ''
/*    */     //   22: astore #12
/*    */     //   24: dconst_0
/*    */     //   25: dstore #13
/*    */     //   27: dconst_0
/*    */     //   28: dstore #15
/*    */     //   30: dconst_0
/*    */     //   31: dstore #17
/*    */     //   33: dconst_0
/*    */     //   34: dstore #19
/*    */     //   36: dconst_0
/*    */     //   37: dstore #21
/*    */     //   39: aload_1
/*    */     //   40: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*    */     //   43: getfield BlastGame : Z
/*    */     //   46: ifeq -> 133
/*    */     //   49: aload #9
/*    */     //   51: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   54: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   57: new net/minecraft/resources/ResourceLocation
/*    */     //   60: dup
/*    */     //   61: ldc 'forge:ranged_ammo'
/*    */     //   63: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   66: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   69: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   72: ifne -> 133
/*    */     //   75: aload #8
/*    */     //   77: getstatic net/minecraft/world/damagesource/DamageTypes.f_286979_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   80: invokevirtual m_276093_ : (Lnet/minecraft/resources/ResourceKey;)Z
/*    */     //   83: ifne -> 133
/*    */     //   86: aload #9
/*    */     //   88: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   91: ifeq -> 114
/*    */     //   94: aload #9
/*    */     //   96: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   99: astore #23
/*    */     //   101: aload #23
/*    */     //   103: ldc2_w 0.5
/*    */     //   106: invokestatic random : ()D
/*    */     //   109: dadd
/*    */     //   110: d2f
/*    */     //   111: invokevirtual m_21153_ : (F)V
/*    */     //   114: aload_0
/*    */     //   115: ifnull -> 1861
/*    */     //   118: aload_0
/*    */     //   119: invokevirtual isCancelable : ()Z
/*    */     //   122: ifeq -> 1861
/*    */     //   125: aload_0
/*    */     //   126: iconst_1
/*    */     //   127: invokevirtual setCanceled : (Z)V
/*    */     //   130: goto -> 1861
/*    */     //   133: aload #9
/*    */     //   135: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   138: ifeq -> 210
/*    */     //   141: aload #9
/*    */     //   143: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   146: astore #23
/*    */     //   148: aload #23
/*    */     //   150: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   153: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   156: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   159: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   162: ifeq -> 210
/*    */     //   165: aload #9
/*    */     //   167: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   170: ldc 'skill_domain'
/*    */     //   172: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   175: dconst_0
/*    */     //   176: dcmpl
/*    */     //   177: ifle -> 210
/*    */     //   180: aload #9
/*    */     //   182: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   185: ifeq -> 210
/*    */     //   188: aload #9
/*    */     //   190: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   193: astore #24
/*    */     //   195: aload #24
/*    */     //   197: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   200: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   203: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   206: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   209: pop
/*    */     //   210: aload #9
/*    */     //   212: instanceof net/mcreator/jujutsucraft/entity/DomainExpansionEntityEntity
/*    */     //   215: ifeq -> 286
/*    */     //   218: aload #9
/*    */     //   220: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   223: ifeq -> 267
/*    */     //   226: aload #9
/*    */     //   228: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   231: astore #25
/*    */     //   233: aload #25
/*    */     //   235: aload #9
/*    */     //   237: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   240: ifeq -> 258
/*    */     //   243: aload #9
/*    */     //   245: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   248: astore #26
/*    */     //   250: aload #26
/*    */     //   252: invokevirtual m_21233_ : ()F
/*    */     //   255: goto -> 260
/*    */     //   258: ldc -1.0
/*    */     //   260: fconst_1
/*    */     //   261: invokestatic max : (FF)F
/*    */     //   264: invokevirtual m_21153_ : (F)V
/*    */     //   267: aload_0
/*    */     //   268: ifnull -> 1861
/*    */     //   271: aload_0
/*    */     //   272: invokevirtual isCancelable : ()Z
/*    */     //   275: ifeq -> 1861
/*    */     //   278: aload_0
/*    */     //   279: iconst_1
/*    */     //   280: invokevirtual setCanceled : (Z)V
/*    */     //   283: goto -> 1861
/*    */     //   286: aload #9
/*    */     //   288: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   291: ifeq -> 539
/*    */     //   294: aload #9
/*    */     //   296: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   299: astore #23
/*    */     //   301: aload #23
/*    */     //   303: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   306: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   309: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   312: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   315: ifeq -> 539
/*    */     //   318: aload #9
/*    */     //   320: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   323: ifeq -> 371
/*    */     //   326: aload #9
/*    */     //   328: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   331: astore #25
/*    */     //   333: aload #25
/*    */     //   335: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   338: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   341: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   344: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   347: ifeq -> 371
/*    */     //   350: aload #25
/*    */     //   352: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   355: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   358: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   361: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   364: invokevirtual m_19564_ : ()I
/*    */     //   367: i2d
/*    */     //   368: goto -> 372
/*    */     //   371: dconst_0
/*    */     //   372: dstore #13
/*    */     //   374: aload #9
/*    */     //   376: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   379: ifeq -> 427
/*    */     //   382: aload #9
/*    */     //   384: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   387: astore #25
/*    */     //   389: aload #25
/*    */     //   391: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   394: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   397: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   400: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   403: ifeq -> 427
/*    */     //   406: aload #25
/*    */     //   408: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   411: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   414: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   417: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   420: invokevirtual m_19557_ : ()I
/*    */     //   423: i2d
/*    */     //   424: goto -> 428
/*    */     //   427: dconst_0
/*    */     //   428: dstore #21
/*    */     //   430: aload #9
/*    */     //   432: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   435: ifeq -> 460
/*    */     //   438: aload #9
/*    */     //   440: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   443: astore #25
/*    */     //   445: aload #25
/*    */     //   447: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   450: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   453: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   456: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   459: pop
/*    */     //   460: aload #9
/*    */     //   462: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   465: ifeq -> 520
/*    */     //   468: aload #9
/*    */     //   470: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   473: astore #25
/*    */     //   475: aload #25
/*    */     //   477: aload #9
/*    */     //   479: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   482: ifeq -> 500
/*    */     //   485: aload #9
/*    */     //   487: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   490: astore #26
/*    */     //   492: aload #26
/*    */     //   494: invokevirtual m_21233_ : ()F
/*    */     //   497: goto -> 502
/*    */     //   500: ldc -1.0
/*    */     //   502: f2d
/*    */     //   503: ldc2_w 0.1
/*    */     //   506: dmul
/*    */     //   507: dload #13
/*    */     //   509: dconst_1
/*    */     //   510: dadd
/*    */     //   511: dmul
/*    */     //   512: dconst_1
/*    */     //   513: invokestatic max : (DD)D
/*    */     //   516: d2f
/*    */     //   517: invokevirtual m_21153_ : (F)V
/*    */     //   520: aload_0
/*    */     //   521: ifnull -> 1861
/*    */     //   524: aload_0
/*    */     //   525: invokevirtual isCancelable : ()Z
/*    */     //   528: ifeq -> 1861
/*    */     //   531: aload_0
/*    */     //   532: iconst_1
/*    */     //   533: invokevirtual setCanceled : (Z)V
/*    */     //   536: goto -> 1861
/*    */     //   539: aload #9
/*    */     //   541: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   544: ifeq -> 657
/*    */     //   547: aload #9
/*    */     //   549: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   552: astore #24
/*    */     //   554: aload #24
/*    */     //   556: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   559: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   562: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   565: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   568: ifeq -> 657
/*    */     //   571: aload #9
/*    */     //   573: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   576: ldc 'Life'
/*    */     //   578: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   581: dconst_0
/*    */     //   582: dcmpl
/*    */     //   583: ifle -> 657
/*    */     //   586: aload #9
/*    */     //   588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   591: ldc 'Life'
/*    */     //   593: aload #9
/*    */     //   595: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   598: ldc 'Life'
/*    */     //   600: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   603: dconst_1
/*    */     //   604: dsub
/*    */     //   605: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   608: aload #9
/*    */     //   610: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   613: ifeq -> 638
/*    */     //   616: aload #9
/*    */     //   618: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   621: astore #25
/*    */     //   623: aload #25
/*    */     //   625: dconst_1
/*    */     //   626: invokestatic random : ()D
/*    */     //   629: ldc2_w 0.1
/*    */     //   632: dmul
/*    */     //   633: dadd
/*    */     //   634: d2f
/*    */     //   635: invokevirtual m_21153_ : (F)V
/*    */     //   638: aload_0
/*    */     //   639: ifnull -> 1861
/*    */     //   642: aload_0
/*    */     //   643: invokevirtual isCancelable : ()Z
/*    */     //   646: ifeq -> 1861
/*    */     //   649: aload_0
/*    */     //   650: iconst_1
/*    */     //   651: invokevirtual setCanceled : (Z)V
/*    */     //   654: goto -> 1861
/*    */     //   657: aload #9
/*    */     //   659: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   662: ifeq -> 683
/*    */     //   665: aload #9
/*    */     //   667: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   670: astore #25
/*    */     //   672: aload #25
/*    */     //   674: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   677: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   680: goto -> 686
/*    */     //   683: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   686: astore #10
/*    */     //   688: aload #10
/*    */     //   690: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   693: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   696: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   699: if_acmpeq -> 716
/*    */     //   702: aload #10
/*    */     //   704: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   707: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   710: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   713: if_acmpne -> 777
/*    */     //   716: dconst_1
/*    */     //   717: dstore #13
/*    */     //   719: iconst_0
/*    */     //   720: istore #25
/*    */     //   722: iload #25
/*    */     //   724: sipush #800
/*    */     //   727: if_icmpge -> 777
/*    */     //   730: dload #13
/*    */     //   732: invokestatic round : (D)J
/*    */     //   735: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   740: astore #11
/*    */     //   742: aload #10
/*    */     //   744: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   747: aload #11
/*    */     //   749: invokevirtual m_128441_ : (Ljava/lang/String;)Z
/*    */     //   752: ifeq -> 777
/*    */     //   755: aload #10
/*    */     //   757: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   760: aload #11
/*    */     //   762: invokevirtual m_128473_ : (Ljava/lang/String;)V
/*    */     //   765: dload #13
/*    */     //   767: dconst_1
/*    */     //   768: dadd
/*    */     //   769: dstore #13
/*    */     //   771: iinc #25, 1
/*    */     //   774: goto -> 722
/*    */     //   777: aload #9
/*    */     //   779: instanceof net/minecraft/world/entity/player/Player
/*    */     //   782: ifeq -> 1839
/*    */     //   785: dconst_0
/*    */     //   786: dstore #15
/*    */     //   788: dconst_0
/*    */     //   789: dstore #17
/*    */     //   791: aload_1
/*    */     //   792: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
/*    */     //   797: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
/*    */     //   802: getstatic net/minecraft/world/level/GameRules.f_46133_ : Lnet/minecraft/world/level/GameRules$Key;
/*    */     //   805: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
/*    */     //   808: ifeq -> 848
/*    */     //   811: aload #9
/*    */     //   813: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   816: ldc_w 'friend_num'
/*    */     //   819: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   822: dstore #25
/*    */     //   824: aload #9
/*    */     //   826: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   829: aconst_null
/*    */     //   830: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   833: dload #25
/*    */     //   835: aload #9
/*    */     //   837: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*    */     //   842: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*    */     //   845: goto -> 955
/*    */     //   848: aload #9
/*    */     //   850: astore #25
/*    */     //   852: aload #25
/*    */     //   854: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   857: invokevirtual m_5776_ : ()Z
/*    */     //   860: ifne -> 955
/*    */     //   863: aload #25
/*    */     //   865: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   868: ifnull -> 955
/*    */     //   871: aload #25
/*    */     //   873: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   876: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   879: new net/minecraft/commands/CommandSourceStack
/*    */     //   882: dup
/*    */     //   883: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   886: aload #25
/*    */     //   888: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   891: aload #25
/*    */     //   893: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   896: aload #25
/*    */     //   898: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   901: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   904: ifeq -> 918
/*    */     //   907: aload #25
/*    */     //   909: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   912: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   915: goto -> 919
/*    */     //   918: aconst_null
/*    */     //   919: iconst_4
/*    */     //   920: aload #25
/*    */     //   922: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   925: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   930: aload #25
/*    */     //   932: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   935: aload #25
/*    */     //   937: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   940: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   943: aload #25
/*    */     //   945: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   948: ldc_w 'clear @s jujutsucraft:cursed_spirit_ball'
/*    */     //   951: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   954: pop
/*    */     //   955: aload #9
/*    */     //   957: astore #25
/*    */     //   959: aload #25
/*    */     //   961: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   964: invokevirtual m_5776_ : ()Z
/*    */     //   967: ifne -> 1084
/*    */     //   970: aload #25
/*    */     //   972: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   975: ifnull -> 1084
/*    */     //   978: aload #25
/*    */     //   980: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   983: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   986: new net/minecraft/commands/CommandSourceStack
/*    */     //   989: dup
/*    */     //   990: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   993: aload #25
/*    */     //   995: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   998: aload #25
/*    */     //   1000: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1003: aload #25
/*    */     //   1005: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1008: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1011: ifeq -> 1025
/*    */     //   1014: aload #25
/*    */     //   1016: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1019: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1022: goto -> 1026
/*    */     //   1025: aconst_null
/*    */     //   1026: iconst_4
/*    */     //   1027: aload #25
/*    */     //   1029: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1032: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1037: aload #25
/*    */     //   1039: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1042: aload #25
/*    */     //   1044: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1047: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1050: aload #25
/*    */     //   1052: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1055: dload #15
/*    */     //   1057: invokestatic round : (D)J
/*    */     //   1060: dload #17
/*    */     //   1062: invokestatic round : (D)J
/*    */     //   1065: dload #15
/*    */     //   1067: invokestatic round : (D)J
/*    */     //   1070: dload #17
/*    */     //   1072: invokestatic round : (D)J
/*    */     //   1075: <illegal opcode> makeConcatWithConstants : (JJJJ)Ljava/lang/String;
/*    */     //   1080: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1083: pop
/*    */     //   1084: aload #9
/*    */     //   1086: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1089: invokevirtual m_46472_ : ()Lnet/minecraft/resources/ResourceKey;
/*    */     //   1092: invokestatic valueOf : (Ljava/lang/Object;)Ljava/lang/String;
/*    */     //   1095: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1100: ldc_w 'ResourceKey[minecraft:dimension / '
/*    */     //   1103: ldc ''
/*    */     //   1105: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*    */     //   1108: ldc_w ']'
/*    */     //   1111: ldc ''
/*    */     //   1113: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*    */     //   1116: astore #12
/*    */     //   1118: aload_1
/*    */     //   1119: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1122: ifeq -> 1839
/*    */     //   1125: aload_1
/*    */     //   1126: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1129: astore #25
/*    */     //   1131: aload_1
/*    */     //   1132: astore #26
/*    */     //   1134: aload #25
/*    */     //   1136: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1139: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1142: new net/minecraft/resources/ResourceLocation
/*    */     //   1145: dup
/*    */     //   1146: ldc_w 'jujutsucraft:cursed_spirit_manipulation_dimension'
/*    */     //   1149: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1152: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   1155: invokevirtual m_129880_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/server/level/ServerLevel;
/*    */     //   1158: astore_1
/*    */     //   1159: aload_1
/*    */     //   1160: ifnull -> 1836
/*    */     //   1163: new net/minecraft/world/phys/Vec3
/*    */     //   1166: dup
/*    */     //   1167: dconst_0
/*    */     //   1168: ldc2_w 128.0
/*    */     //   1171: dconst_0
/*    */     //   1172: invokespecial <init> : (DDD)V
/*    */     //   1175: astore #27
/*    */     //   1177: aload_1
/*    */     //   1178: ldc net/minecraft/world/entity/Entity
/*    */     //   1180: new net/minecraft/world/phys/AABB
/*    */     //   1183: dup
/*    */     //   1184: aload #27
/*    */     //   1186: aload #27
/*    */     //   1188: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   1191: ldc2_w 128.0
/*    */     //   1194: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*    */     //   1197: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   1202: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   1207: astore #28
/*    */     //   1209: aload #28
/*    */     //   1211: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   1216: astore #29
/*    */     //   1218: aload #29
/*    */     //   1220: invokeinterface hasNext : ()Z
/*    */     //   1225: ifeq -> 1836
/*    */     //   1228: aload #29
/*    */     //   1230: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   1235: checkcast net/minecraft/world/entity/Entity
/*    */     //   1238: astore #30
/*    */     //   1240: aload #30
/*    */     //   1242: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1245: ifne -> 1833
/*    */     //   1248: aload #30
/*    */     //   1250: invokevirtual m_6084_ : ()Z
/*    */     //   1253: ifeq -> 1833
/*    */     //   1256: aload #9
/*    */     //   1258: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1261: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1266: aload #30
/*    */     //   1268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1271: ldc_w 'owner_name_data'
/*    */     //   1274: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1277: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   1280: ifeq -> 1833
/*    */     //   1283: aload #9
/*    */     //   1285: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1288: ldc_w 'friend_num'
/*    */     //   1291: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1294: aload #30
/*    */     //   1296: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1299: ldc_w 'friend_num_worker'
/*    */     //   1302: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1305: dcmpl
/*    */     //   1306: ifne -> 1710
/*    */     //   1309: aload #9
/*    */     //   1311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1314: ldc_w 'friend_num'
/*    */     //   1317: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1320: dconst_0
/*    */     //   1321: dcmpl
/*    */     //   1322: ifeq -> 1710
/*    */     //   1325: aload_1
/*    */     //   1326: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
/*    */     //   1331: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
/*    */     //   1336: getstatic net/minecraft/world/level/GameRules.f_46133_ : Lnet/minecraft/world/level/GameRules$Key;
/*    */     //   1339: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
/*    */     //   1342: ifne -> 1833
/*    */     //   1345: aload #9
/*    */     //   1347: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1350: invokevirtual m_46472_ : ()Lnet/minecraft/resources/ResourceKey;
/*    */     //   1353: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1356: new net/minecraft/resources/ResourceLocation
/*    */     //   1359: dup
/*    */     //   1360: ldc_w 'jujutsucraft:cursed_spirit_manipulation_dimension'
/*    */     //   1363: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1366: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   1369: if_acmpeq -> 1833
/*    */     //   1372: aload #30
/*    */     //   1374: new net/minecraft/world/phys/Vec3
/*    */     //   1377: dup
/*    */     //   1378: invokestatic random : ()D
/*    */     //   1381: ldc2_w 0.5
/*    */     //   1384: dsub
/*    */     //   1385: ldc2_w 2.0
/*    */     //   1388: dmul
/*    */     //   1389: invokestatic random : ()D
/*    */     //   1392: dconst_1
/*    */     //   1393: dmul
/*    */     //   1394: invokestatic random : ()D
/*    */     //   1397: ldc2_w 0.5
/*    */     //   1400: dsub
/*    */     //   1401: ldc2_w 2.0
/*    */     //   1404: dmul
/*    */     //   1405: invokespecial <init> : (DDD)V
/*    */     //   1408: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   1411: aload #30
/*    */     //   1413: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1416: ldc_w 'friend_num'
/*    */     //   1419: dconst_0
/*    */     //   1420: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1423: aload #30
/*    */     //   1425: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1428: ldc_w 'friend_num_worker'
/*    */     //   1431: dconst_0
/*    */     //   1432: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1435: aload #30
/*    */     //   1437: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1440: ldc_w 'OWNER_UUID'
/*    */     //   1443: ldc ''
/*    */     //   1445: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   1448: aload #30
/*    */     //   1450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1453: ldc_w 'JujutsuSorcerer'
/*    */     //   1456: iconst_0
/*    */     //   1457: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1460: aload #30
/*    */     //   1462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1465: ldc_w 'CurseUser'
/*    */     //   1468: iconst_0
/*    */     //   1469: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1472: aload #30
/*    */     //   1474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1477: ldc_w 'Player'
/*    */     //   1480: iconst_0
/*    */     //   1481: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1484: aload #30
/*    */     //   1486: astore #31
/*    */     //   1488: aload #31
/*    */     //   1490: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1493: invokevirtual m_5776_ : ()Z
/*    */     //   1496: ifne -> 1591
/*    */     //   1499: aload #31
/*    */     //   1501: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1504: ifnull -> 1591
/*    */     //   1507: aload #31
/*    */     //   1509: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1512: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1515: new net/minecraft/commands/CommandSourceStack
/*    */     //   1518: dup
/*    */     //   1519: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1522: aload #31
/*    */     //   1524: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1527: aload #31
/*    */     //   1529: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1532: aload #31
/*    */     //   1534: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1537: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1540: ifeq -> 1554
/*    */     //   1543: aload #31
/*    */     //   1545: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1548: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1551: goto -> 1555
/*    */     //   1554: aconst_null
/*    */     //   1555: iconst_4
/*    */     //   1556: aload #31
/*    */     //   1558: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1561: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1566: aload #31
/*    */     //   1568: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1571: aload #31
/*    */     //   1573: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1576: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1579: aload #31
/*    */     //   1581: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1584: ldc_w 'data merge entity @s {Invulnerable:0b,PersistenceRequired:0b,NoAI:0b}'
/*    */     //   1587: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1590: pop
/*    */     //   1591: aload #30
/*    */     //   1593: astore #31
/*    */     //   1595: aload #31
/*    */     //   1597: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1600: invokevirtual m_5776_ : ()Z
/*    */     //   1603: ifne -> 1707
/*    */     //   1606: aload #31
/*    */     //   1608: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1611: ifnull -> 1707
/*    */     //   1614: aload #31
/*    */     //   1616: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1619: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1622: new net/minecraft/commands/CommandSourceStack
/*    */     //   1625: dup
/*    */     //   1626: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1629: aload #31
/*    */     //   1631: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1634: aload #31
/*    */     //   1636: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1639: aload #31
/*    */     //   1641: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1644: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1647: ifeq -> 1661
/*    */     //   1650: aload #31
/*    */     //   1652: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1655: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1658: goto -> 1662
/*    */     //   1661: aconst_null
/*    */     //   1662: iconst_4
/*    */     //   1663: aload #31
/*    */     //   1665: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1668: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1673: aload #31
/*    */     //   1675: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1678: aload #31
/*    */     //   1680: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1683: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1686: aload #31
/*    */     //   1688: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1691: aload #12
/*    */     //   1693: dload_2
/*    */     //   1694: dload #4
/*    */     //   1696: dload #6
/*    */     //   1698: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;DDD)Ljava/lang/String;
/*    */     //   1703: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1706: pop
/*    */     //   1707: goto -> 1833
/*    */     //   1710: aload #30
/*    */     //   1712: astore #31
/*    */     //   1714: aload #31
/*    */     //   1716: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1719: invokevirtual m_5776_ : ()Z
/*    */     //   1722: ifne -> 1817
/*    */     //   1725: aload #31
/*    */     //   1727: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1730: ifnull -> 1817
/*    */     //   1733: aload #31
/*    */     //   1735: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1738: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1741: new net/minecraft/commands/CommandSourceStack
/*    */     //   1744: dup
/*    */     //   1745: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1748: aload #31
/*    */     //   1750: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1753: aload #31
/*    */     //   1755: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1758: aload #31
/*    */     //   1760: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1763: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1766: ifeq -> 1780
/*    */     //   1769: aload #31
/*    */     //   1771: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1774: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1777: goto -> 1781
/*    */     //   1780: aconst_null
/*    */     //   1781: iconst_4
/*    */     //   1782: aload #31
/*    */     //   1784: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1787: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1792: aload #31
/*    */     //   1794: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1797: aload #31
/*    */     //   1799: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1802: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1805: aload #31
/*    */     //   1807: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1810: ldc_w 'kill @s'
/*    */     //   1813: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1816: pop
/*    */     //   1817: aload #30
/*    */     //   1819: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1822: invokevirtual m_5776_ : ()Z
/*    */     //   1825: ifne -> 1833
/*    */     //   1828: aload #30
/*    */     //   1830: invokevirtual m_146870_ : ()V
/*    */     //   1833: goto -> 1218
/*    */     //   1836: aload #26
/*    */     //   1838: astore_1
/*    */     //   1839: aload_1
/*    */     //   1840: dload_2
/*    */     //   1841: dload #4
/*    */     //   1843: dload #6
/*    */     //   1845: aload #9
/*    */     //   1847: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   1850: aload_1
/*    */     //   1851: dload_2
/*    */     //   1852: dload #4
/*    */     //   1854: dload #6
/*    */     //   1856: aload #9
/*    */     //   1858: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   1861: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #50	-> 0
/*    */     //   #51	-> 10
/*    */     //   #52	-> 11
/*    */     //   #53	-> 16
/*    */     //   #54	-> 20
/*    */     //   #55	-> 24
/*    */     //   #56	-> 27
/*    */     //   #57	-> 30
/*    */     //   #58	-> 33
/*    */     //   #59	-> 36
/*    */     //   #60	-> 39
/*    */     //   #61	-> 86
/*    */     //   #62	-> 101
/*    */     //   #63	-> 114
/*    */     //   #64	-> 125
/*    */     //   #67	-> 133
/*    */     //   #68	-> 165
/*    */     //   #69	-> 180
/*    */     //   #70	-> 195
/*    */     //   #73	-> 210
/*    */     //   #74	-> 218
/*    */     //   #75	-> 233
/*    */     //   #76	-> 267
/*    */     //   #77	-> 278
/*    */     //   #79	-> 286
/*    */     //   #80	-> 318
/*    */     //   #81	-> 374
/*    */     //   #82	-> 430
/*    */     //   #83	-> 445
/*    */     //   #84	-> 460
/*    */     //   #85	-> 475
/*    */     //   #86	-> 520
/*    */     //   #87	-> 531
/*    */     //   #89	-> 539
/*    */     //   #90	-> 586
/*    */     //   #91	-> 608
/*    */     //   #92	-> 623
/*    */     //   #93	-> 638
/*    */     //   #94	-> 649
/*    */     //   #97	-> 657
/*    */     //   #98	-> 688
/*    */     //   #99	-> 716
/*    */     //   #100	-> 719
/*    */     //   #101	-> 730
/*    */     //   #102	-> 742
/*    */     //   #103	-> 755
/*    */     //   #107	-> 765
/*    */     //   #100	-> 771
/*    */     //   #110	-> 777
/*    */     //   #111	-> 785
/*    */     //   #112	-> 788
/*    */     //   #113	-> 791
/*    */     //   #115	-> 811
/*    */     //   #116	-> 824
/*    */     //   #120	-> 845
/*    */     //   #123	-> 848
/*    */     //   #124	-> 852
/*    */     //   #125	-> 871
/*    */     //   #126	-> 922
/*    */     //   #125	-> 951
/*    */     //   #131	-> 955
/*    */     //   #132	-> 959
/*    */     //   #133	-> 978
/*    */     //   #134	-> 995
/*    */     //   #135	-> 1044
/*    */     //   #136	-> 1057
/*    */     //   #133	-> 1080
/*    */     //   #139	-> 1084
/*    */     //   #140	-> 1118
/*    */     //   #141	-> 1131
/*    */     //   #142	-> 1134
/*    */     //   #143	-> 1159
/*    */     //   #145	-> 1163
/*    */     //   #146	-> 1177
/*    */     //   #147	-> 1209
/*    */     //   #148	-> 1240
/*    */     //   #149	-> 1256
/*    */     //   #150	-> 1283
/*    */     //   #151	-> 1325
/*    */     //   #152	-> 1345
/*    */     //   #153	-> 1372
/*    */     //   #154	-> 1411
/*    */     //   #155	-> 1423
/*    */     //   #156	-> 1435
/*    */     //   #157	-> 1448
/*    */     //   #158	-> 1460
/*    */     //   #159	-> 1472
/*    */     //   #161	-> 1484
/*    */     //   #162	-> 1488
/*    */     //   #163	-> 1507
/*    */     //   #164	-> 1524
/*    */     //   #165	-> 1532
/*    */     //   #164	-> 1587
/*    */     //   #170	-> 1591
/*    */     //   #171	-> 1595
/*    */     //   #172	-> 1614
/*    */     //   #173	-> 1631
/*    */     //   #174	-> 1665
/*    */     //   #172	-> 1703
/*    */     //   #177	-> 1707
/*    */     //   #182	-> 1710
/*    */     //   #183	-> 1714
/*    */     //   #184	-> 1733
/*    */     //   #185	-> 1758
/*    */     //   #184	-> 1813
/*    */     //   #188	-> 1817
/*    */     //   #189	-> 1828
/*    */     //   #193	-> 1833
/*    */     //   #196	-> 1836
/*    */     //   #199	-> 1839
/*    */     //   #200	-> 1850
/*    */     //   #203	-> 1861
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   101	13	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   195	15	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   148	62	23	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   250	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   233	34	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   333	38	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   389	38	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   445	15	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   492	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   475	45	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   301	238	23	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   623	15	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   554	103	24	_livEnt15	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   672	11	25	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   722	55	25	index0	I
/*    */     //   824	21	25	_setval	D
/*    */     //   852	103	25	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   959	125	25	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   1488	103	31	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   1595	112	31	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   1714	103	31	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   1240	593	30	entityiterator	Lnet/minecraft/world/entity/Entity;
/*    */     //   1177	659	27	_center	Lnet/minecraft/world/phys/Vec3;
/*    */     //   1209	627	28	_entfound	Ljava/util/List;
/*    */     //   1134	705	26	_worldorig	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   1131	708	25	_origLevel	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   0	1862	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	1862	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	1862	2	x	D
/*    */     //   0	1862	4	y	D
/*    */     //   0	1862	6	z	D
/*    */     //   0	1862	8	damagesource	Lnet/minecraft/world/damagesource/DamageSource;
/*    */     //   0	1862	9	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   16	1846	10	ITEM1	Lnet/minecraft/world/item/ItemStack;
/*    */     //   20	1842	11	STR1	Ljava/lang/String;
/*    */     //   24	1838	12	DimensionID	Ljava/lang/String;
/*    */     //   27	1835	13	NUM1	D
/*    */     //   30	1832	15	x_pos	D
/*    */     //   33	1829	17	z_pos	D
/*    */     //   36	1826	19	y_pos	D
/*    */     //   39	1823	21	NUM2	D
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   1209	627	28	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EntityDieProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */