/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.event.entity.living.LivingFallEvent;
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
/*    */ public class WhenEntityFallProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onEntityFall(LivingFallEvent event) {
/* 38 */     if (event != null && event.getEntity() != null) {
/* 39 */       execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), (Entity)event.getEntity(), event.getDistance());
/*    */     }
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, Entity entity, double distance) {
/* 44 */     execute(null, world, entity, distance);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, double distance) {
/*    */     // Byte code:
/*    */     //   0: aload_2
/*    */     //   1: ifnonnull -> 5
/*    */     //   4: return
/*    */     //   5: iconst_0
/*    */     //   6: istore #5
/*    */     //   8: dconst_0
/*    */     //   9: dstore #6
/*    */     //   11: dconst_0
/*    */     //   12: dstore #8
/*    */     //   14: dconst_0
/*    */     //   15: dstore #10
/*    */     //   17: dconst_0
/*    */     //   18: dstore #12
/*    */     //   20: dconst_0
/*    */     //   21: dstore #14
/*    */     //   23: dconst_0
/*    */     //   24: dstore #16
/*    */     //   26: dconst_0
/*    */     //   27: dstore #18
/*    */     //   29: dload_3
/*    */     //   30: dstore #6
/*    */     //   32: dload #6
/*    */     //   34: ldc2_w 8.0
/*    */     //   37: dsub
/*    */     //   38: dstore #6
/*    */     //   40: aload_2
/*    */     //   41: instanceof net/minecraft/world/entity/player/Player
/*    */     //   44: ifeq -> 95
/*    */     //   47: aload_2
/*    */     //   48: invokevirtual m_6144_ : ()Z
/*    */     //   51: ifeq -> 89
/*    */     //   54: aload_2
/*    */     //   55: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   58: aconst_null
/*    */     //   59: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   62: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   65: dup
/*    */     //   66: invokespecial <init> : ()V
/*    */     //   69: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   72: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   75: getfield PlayerCursePowerMAX : D
/*    */     //   78: ldc2_w 6000.0
/*    */     //   81: dcmpl
/*    */     //   82: iflt -> 89
/*    */     //   85: iconst_1
/*    */     //   86: goto -> 90
/*    */     //   89: iconst_0
/*    */     //   90: istore #5
/*    */     //   92: goto -> 116
/*    */     //   95: aload_2
/*    */     //   96: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaEntity
/*    */     //   99: ifne -> 109
/*    */     //   102: aload_2
/*    */     //   103: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaCullingGameEntity
/*    */     //   106: ifeq -> 113
/*    */     //   109: iconst_1
/*    */     //   110: goto -> 114
/*    */     //   113: iconst_0
/*    */     //   114: istore #5
/*    */     //   116: aload_2
/*    */     //   117: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   120: ifeq -> 172
/*    */     //   123: aload_2
/*    */     //   124: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   127: astore #20
/*    */     //   129: aload #20
/*    */     //   131: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   134: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   137: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   140: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   143: ifeq -> 172
/*    */     //   146: iload #5
/*    */     //   148: ifne -> 165
/*    */     //   151: aload_2
/*    */     //   152: instanceof net/minecraft/world/entity/player/Player
/*    */     //   155: ifeq -> 165
/*    */     //   158: aload_2
/*    */     //   159: invokevirtual m_6144_ : ()Z
/*    */     //   162: ifeq -> 169
/*    */     //   165: iconst_1
/*    */     //   166: goto -> 170
/*    */     //   169: iconst_0
/*    */     //   170: istore #5
/*    */     //   172: iload #5
/*    */     //   174: ifne -> 207
/*    */     //   177: aload_2
/*    */     //   178: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   181: ifeq -> 211
/*    */     //   184: aload_2
/*    */     //   185: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   188: astore #20
/*    */     //   190: aload #20
/*    */     //   192: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   195: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   198: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   201: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   204: ifeq -> 211
/*    */     //   207: iconst_1
/*    */     //   208: goto -> 212
/*    */     //   211: iconst_0
/*    */     //   212: istore #5
/*    */     //   214: dload #6
/*    */     //   216: dconst_0
/*    */     //   217: dcmpl
/*    */     //   218: ifle -> 1248
/*    */     //   221: aload_2
/*    */     //   222: invokevirtual m_20185_ : ()D
/*    */     //   225: dstore #14
/*    */     //   227: aload_2
/*    */     //   228: invokevirtual m_20186_ : ()D
/*    */     //   231: dstore #16
/*    */     //   233: aload_2
/*    */     //   234: invokevirtual m_20189_ : ()D
/*    */     //   237: dstore #18
/*    */     //   239: dload #6
/*    */     //   241: dconst_1
/*    */     //   242: dadd
/*    */     //   243: invokestatic sqrt : (D)D
/*    */     //   246: dstore #6
/*    */     //   248: aload_2
/*    */     //   249: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*    */     //   252: dstore #8
/*    */     //   254: dload #6
/*    */     //   256: ldc2_w 4.0
/*    */     //   259: dcmpl
/*    */     //   260: ifgt -> 270
/*    */     //   263: dload #8
/*    */     //   265: dconst_0
/*    */     //   266: dcmpl
/*    */     //   267: ifle -> 330
/*    */     //   270: aload_2
/*    */     //   271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   274: ldc 'BlockRange'
/*    */     //   276: dload #6
/*    */     //   278: ldc2_w 4.0
/*    */     //   281: invokestatic min : (DD)D
/*    */     //   284: aload_2
/*    */     //   285: invokevirtual m_20205_ : ()F
/*    */     //   288: f2d
/*    */     //   289: dadd
/*    */     //   290: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   293: aload_2
/*    */     //   294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   297: ldc 'BlockDamage'
/*    */     //   299: dload #8
/*    */     //   301: dconst_0
/*    */     //   302: dcmpl
/*    */     //   303: ifle -> 310
/*    */     //   306: dconst_1
/*    */     //   307: goto -> 313
/*    */     //   310: ldc2_w 0.25
/*    */     //   313: dload #6
/*    */     //   315: dmul
/*    */     //   316: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   319: aload_1
/*    */     //   320: dload #14
/*    */     //   322: dload #16
/*    */     //   324: dload #18
/*    */     //   326: aload_2
/*    */     //   327: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   330: aload_2
/*    */     //   331: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   334: ifeq -> 376
/*    */     //   337: aload_2
/*    */     //   338: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   341: astore #20
/*    */     //   343: aload #20
/*    */     //   345: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   348: invokevirtual m_5776_ : ()Z
/*    */     //   351: ifne -> 376
/*    */     //   354: aload #20
/*    */     //   356: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   359: dup
/*    */     //   360: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   363: bipush #15
/*    */     //   365: bipush #6
/*    */     //   367: iconst_0
/*    */     //   368: iconst_0
/*    */     //   369: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   372: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   375: pop
/*    */     //   376: aload_2
/*    */     //   377: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   380: ifeq -> 406
/*    */     //   383: aload_2
/*    */     //   384: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   387: astore #20
/*    */     //   389: aload #20
/*    */     //   391: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   394: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   397: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   400: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   403: ifne -> 464
/*    */     //   406: aload_2
/*    */     //   407: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   410: ifeq -> 459
/*    */     //   413: aload_2
/*    */     //   414: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   417: astore #21
/*    */     //   419: aload #21
/*    */     //   421: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*    */     //   424: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   427: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   430: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   433: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*    */     //   436: ifeq -> 459
/*    */     //   439: aload #21
/*    */     //   441: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   444: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   447: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*    */     //   450: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*    */     //   453: ldc2_w -10.0
/*    */     //   456: invokevirtual m_22100_ : (D)V
/*    */     //   459: aload_1
/*    */     //   460: aload_2
/*    */     //   461: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   464: iload #5
/*    */     //   466: ifeq -> 1248
/*    */     //   469: dload #6
/*    */     //   471: dload #6
/*    */     //   473: dmul
/*    */     //   474: ldc2_w 20.0
/*    */     //   477: dadd
/*    */     //   478: ldc2_w 100.0
/*    */     //   481: invokestatic min : (DD)D
/*    */     //   484: dstore #10
/*    */     //   486: ldc2_w 0.5
/*    */     //   489: dload #6
/*    */     //   491: ldc2_w 0.25
/*    */     //   494: dmul
/*    */     //   495: ldc2_w 1.5
/*    */     //   498: invokestatic min : (DD)D
/*    */     //   501: dadd
/*    */     //   502: dstore #12
/*    */     //   504: dload #8
/*    */     //   506: dconst_1
/*    */     //   507: dcmpl
/*    */     //   508: ifne -> 572
/*    */     //   511: aload_1
/*    */     //   512: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   515: ifeq -> 569
/*    */     //   518: aload_1
/*    */     //   519: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   522: astore #20
/*    */     //   524: aload #20
/*    */     //   526: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   529: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   532: checkcast net/minecraft/core/particles/SimpleParticleType
/*    */     //   535: dload #14
/*    */     //   537: dload #16
/*    */     //   539: dload #18
/*    */     //   541: dload #10
/*    */     //   543: d2i
/*    */     //   544: aload_2
/*    */     //   545: invokevirtual m_20205_ : ()F
/*    */     //   548: f2d
/*    */     //   549: ldc2_w 0.25
/*    */     //   552: dmul
/*    */     //   553: dconst_0
/*    */     //   554: aload_2
/*    */     //   555: invokevirtual m_20205_ : ()F
/*    */     //   558: f2d
/*    */     //   559: ldc2_w 0.25
/*    */     //   562: dmul
/*    */     //   563: dload #12
/*    */     //   565: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*    */     //   568: pop
/*    */     //   569: goto -> 840
/*    */     //   572: dload #8
/*    */     //   574: ldc2_w 2.0
/*    */     //   577: dcmpl
/*    */     //   578: ifne -> 642
/*    */     //   581: aload_1
/*    */     //   582: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   585: ifeq -> 639
/*    */     //   588: aload_1
/*    */     //   589: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   592: astore #20
/*    */     //   594: aload #20
/*    */     //   596: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_ORANGE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   599: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   602: checkcast net/minecraft/core/particles/SimpleParticleType
/*    */     //   605: dload #14
/*    */     //   607: dload #16
/*    */     //   609: dload #18
/*    */     //   611: dload #10
/*    */     //   613: d2i
/*    */     //   614: aload_2
/*    */     //   615: invokevirtual m_20205_ : ()F
/*    */     //   618: f2d
/*    */     //   619: ldc2_w 0.25
/*    */     //   622: dmul
/*    */     //   623: dconst_0
/*    */     //   624: aload_2
/*    */     //   625: invokevirtual m_20205_ : ()F
/*    */     //   628: f2d
/*    */     //   629: ldc2_w 0.25
/*    */     //   632: dmul
/*    */     //   633: dload #12
/*    */     //   635: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*    */     //   638: pop
/*    */     //   639: goto -> 840
/*    */     //   642: dload #8
/*    */     //   644: ldc2_w 3.0
/*    */     //   647: dcmpl
/*    */     //   648: ifne -> 712
/*    */     //   651: aload_1
/*    */     //   652: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   655: ifeq -> 709
/*    */     //   658: aload_1
/*    */     //   659: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   662: astore #20
/*    */     //   664: aload #20
/*    */     //   666: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_RED : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   669: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   672: checkcast net/minecraft/core/particles/SimpleParticleType
/*    */     //   675: dload #14
/*    */     //   677: dload #16
/*    */     //   679: dload #18
/*    */     //   681: dload #10
/*    */     //   683: d2i
/*    */     //   684: aload_2
/*    */     //   685: invokevirtual m_20205_ : ()F
/*    */     //   688: f2d
/*    */     //   689: ldc2_w 0.25
/*    */     //   692: dmul
/*    */     //   693: dconst_0
/*    */     //   694: aload_2
/*    */     //   695: invokevirtual m_20205_ : ()F
/*    */     //   698: f2d
/*    */     //   699: ldc2_w 0.25
/*    */     //   702: dmul
/*    */     //   703: dload #12
/*    */     //   705: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*    */     //   708: pop
/*    */     //   709: goto -> 840
/*    */     //   712: dload #8
/*    */     //   714: ldc2_w 4.0
/*    */     //   717: dcmpl
/*    */     //   718: ifne -> 782
/*    */     //   721: aload_1
/*    */     //   722: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   725: ifeq -> 779
/*    */     //   728: aload_1
/*    */     //   729: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   732: astore #20
/*    */     //   734: aload #20
/*    */     //   736: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_GREEN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   739: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   742: checkcast net/minecraft/core/particles/SimpleParticleType
/*    */     //   745: dload #14
/*    */     //   747: dload #16
/*    */     //   749: dload #18
/*    */     //   751: dload #10
/*    */     //   753: d2i
/*    */     //   754: aload_2
/*    */     //   755: invokevirtual m_20205_ : ()F
/*    */     //   758: f2d
/*    */     //   759: ldc2_w 0.25
/*    */     //   762: dmul
/*    */     //   763: dconst_0
/*    */     //   764: aload_2
/*    */     //   765: invokevirtual m_20205_ : ()F
/*    */     //   768: f2d
/*    */     //   769: ldc2_w 0.25
/*    */     //   772: dmul
/*    */     //   773: dload #12
/*    */     //   775: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*    */     //   778: pop
/*    */     //   779: goto -> 840
/*    */     //   782: aload_1
/*    */     //   783: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   786: ifeq -> 840
/*    */     //   789: aload_1
/*    */     //   790: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   793: astore #20
/*    */     //   795: aload #20
/*    */     //   797: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*    */     //   800: dload #14
/*    */     //   802: dload #16
/*    */     //   804: dload #18
/*    */     //   806: dload #10
/*    */     //   808: dconst_1
/*    */     //   809: dmul
/*    */     //   810: d2i
/*    */     //   811: aload_2
/*    */     //   812: invokevirtual m_20205_ : ()F
/*    */     //   815: f2d
/*    */     //   816: ldc2_w 0.25
/*    */     //   819: dmul
/*    */     //   820: dconst_0
/*    */     //   821: aload_2
/*    */     //   822: invokevirtual m_20205_ : ()F
/*    */     //   825: f2d
/*    */     //   826: ldc2_w 0.25
/*    */     //   829: dmul
/*    */     //   830: dload #12
/*    */     //   832: ldc2_w 2.0
/*    */     //   835: dmul
/*    */     //   836: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*    */     //   839: pop
/*    */     //   840: dload #8
/*    */     //   842: dconst_0
/*    */     //   843: dcmpl
/*    */     //   844: ifle -> 986
/*    */     //   847: aload_1
/*    */     //   848: instanceof net/minecraft/world/level/Level
/*    */     //   851: ifeq -> 986
/*    */     //   854: aload_1
/*    */     //   855: checkcast net/minecraft/world/level/Level
/*    */     //   858: astore #20
/*    */     //   860: aload #20
/*    */     //   862: invokevirtual m_5776_ : ()Z
/*    */     //   865: ifne -> 930
/*    */     //   868: aload #20
/*    */     //   870: aconst_null
/*    */     //   871: dload #14
/*    */     //   873: dload #16
/*    */     //   875: dload #18
/*    */     //   877: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   880: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   883: new net/minecraft/resources/ResourceLocation
/*    */     //   886: dup
/*    */     //   887: ldc_w 'jujutsucraft:electric_shock'
/*    */     //   890: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   893: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   898: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   901: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   904: dload #6
/*    */     //   906: ldc2_w 0.5
/*    */     //   909: dmul
/*    */     //   910: d2f
/*    */     //   911: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*    */     //   914: ldc2_w 0.9
/*    */     //   917: ldc2_w 1.1
/*    */     //   920: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*    */     //   923: d2f
/*    */     //   924: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*    */     //   927: goto -> 986
/*    */     //   930: aload #20
/*    */     //   932: dload #14
/*    */     //   934: dload #16
/*    */     //   936: dload #18
/*    */     //   938: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   941: new net/minecraft/resources/ResourceLocation
/*    */     //   944: dup
/*    */     //   945: ldc_w 'jujutsucraft:electric_shock'
/*    */     //   948: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   951: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   956: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   959: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   962: dload #6
/*    */     //   964: ldc2_w 0.5
/*    */     //   967: dmul
/*    */     //   968: d2f
/*    */     //   969: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*    */     //   972: ldc2_w 0.9
/*    */     //   975: ldc2_w 1.1
/*    */     //   978: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*    */     //   981: d2f
/*    */     //   982: iconst_0
/*    */     //   983: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*    */     //   986: aload_1
/*    */     //   987: instanceof net/minecraft/world/level/Level
/*    */     //   990: ifeq -> 1117
/*    */     //   993: aload_1
/*    */     //   994: checkcast net/minecraft/world/level/Level
/*    */     //   997: astore #20
/*    */     //   999: aload #20
/*    */     //   1001: invokevirtual m_5776_ : ()Z
/*    */     //   1004: ifne -> 1065
/*    */     //   1007: aload #20
/*    */     //   1009: aconst_null
/*    */     //   1010: dload #14
/*    */     //   1012: dload #16
/*    */     //   1014: dload #18
/*    */     //   1016: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   1019: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   1022: new net/minecraft/resources/ResourceLocation
/*    */     //   1025: dup
/*    */     //   1026: ldc_w 'entity.generic.explode'
/*    */     //   1029: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1032: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   1037: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   1040: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   1043: dload #6
/*    */     //   1045: d2f
/*    */     //   1046: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*    */     //   1049: ldc2_w 0.5
/*    */     //   1052: ldc2_w 0.6
/*    */     //   1055: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*    */     //   1058: d2f
/*    */     //   1059: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*    */     //   1062: goto -> 1117
/*    */     //   1065: aload #20
/*    */     //   1067: dload #14
/*    */     //   1069: dload #16
/*    */     //   1071: dload #18
/*    */     //   1073: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   1076: new net/minecraft/resources/ResourceLocation
/*    */     //   1079: dup
/*    */     //   1080: ldc_w 'entity.generic.explode'
/*    */     //   1083: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1086: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   1091: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   1094: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   1097: dload #6
/*    */     //   1099: d2f
/*    */     //   1100: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*    */     //   1103: ldc2_w 0.5
/*    */     //   1106: ldc2_w 0.6
/*    */     //   1109: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*    */     //   1112: d2f
/*    */     //   1113: iconst_0
/*    */     //   1114: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*    */     //   1117: aload_1
/*    */     //   1118: instanceof net/minecraft/world/level/Level
/*    */     //   1121: ifeq -> 1248
/*    */     //   1124: aload_1
/*    */     //   1125: checkcast net/minecraft/world/level/Level
/*    */     //   1128: astore #20
/*    */     //   1130: aload #20
/*    */     //   1132: invokevirtual m_5776_ : ()Z
/*    */     //   1135: ifne -> 1196
/*    */     //   1138: aload #20
/*    */     //   1140: aconst_null
/*    */     //   1141: dload #14
/*    */     //   1143: dload #16
/*    */     //   1145: dload #18
/*    */     //   1147: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   1150: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   1153: new net/minecraft/resources/ResourceLocation
/*    */     //   1156: dup
/*    */     //   1157: ldc_w 'entity.zombie.break_wooden_door'
/*    */     //   1160: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1163: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   1168: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   1171: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   1174: dload #6
/*    */     //   1176: d2f
/*    */     //   1177: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*    */     //   1180: ldc2_w 0.5
/*    */     //   1183: ldc2_w 0.6
/*    */     //   1186: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*    */     //   1189: d2f
/*    */     //   1190: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*    */     //   1193: goto -> 1248
/*    */     //   1196: aload #20
/*    */     //   1198: dload #14
/*    */     //   1200: dload #16
/*    */     //   1202: dload #18
/*    */     //   1204: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   1207: new net/minecraft/resources/ResourceLocation
/*    */     //   1210: dup
/*    */     //   1211: ldc_w 'entity.zombie.break_wooden_door'
/*    */     //   1214: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1217: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   1222: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   1225: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   1228: dload #6
/*    */     //   1230: d2f
/*    */     //   1231: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*    */     //   1234: ldc2_w 0.5
/*    */     //   1237: ldc2_w 0.6
/*    */     //   1240: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*    */     //   1243: d2f
/*    */     //   1244: iconst_0
/*    */     //   1245: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*    */     //   1248: iload #5
/*    */     //   1250: ifeq -> 1269
/*    */     //   1253: aload_0
/*    */     //   1254: ifnull -> 1269
/*    */     //   1257: aload_0
/*    */     //   1258: invokevirtual isCancelable : ()Z
/*    */     //   1261: ifeq -> 1269
/*    */     //   1264: aload_0
/*    */     //   1265: iconst_1
/*    */     //   1266: invokevirtual setCanceled : (Z)V
/*    */     //   1269: dload_3
/*    */     //   1270: aload_2
/*    */     //   1271: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1274: ifeq -> 1338
/*    */     //   1277: aload_2
/*    */     //   1278: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1281: astore #20
/*    */     //   1283: aload #20
/*    */     //   1285: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1288: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1291: ifeq -> 1338
/*    */     //   1294: aload_2
/*    */     //   1295: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1298: ifeq -> 1332
/*    */     //   1301: aload_2
/*    */     //   1302: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1305: astore #21
/*    */     //   1307: aload #21
/*    */     //   1309: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1312: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1315: ifeq -> 1332
/*    */     //   1318: aload #21
/*    */     //   1320: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1323: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   1326: invokevirtual m_19564_ : ()I
/*    */     //   1329: goto -> 1333
/*    */     //   1332: iconst_0
/*    */     //   1333: iconst_5
/*    */     //   1334: iadd
/*    */     //   1335: goto -> 1339
/*    */     //   1338: iconst_0
/*    */     //   1339: i2d
/*    */     //   1340: dcmpg
/*    */     //   1341: ifge -> 1360
/*    */     //   1344: aload_0
/*    */     //   1345: ifnull -> 1360
/*    */     //   1348: aload_0
/*    */     //   1349: invokevirtual isCancelable : ()Z
/*    */     //   1352: ifeq -> 1360
/*    */     //   1355: aload_0
/*    */     //   1356: iconst_1
/*    */     //   1357: invokevirtual setCanceled : (Z)V
/*    */     //   1360: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #48	-> 0
/*    */     //   #49	-> 4
/*    */     //   #50	-> 5
/*    */     //   #51	-> 8
/*    */     //   #52	-> 11
/*    */     //   #53	-> 14
/*    */     //   #54	-> 17
/*    */     //   #55	-> 20
/*    */     //   #56	-> 23
/*    */     //   #57	-> 26
/*    */     //   #58	-> 29
/*    */     //   #59	-> 32
/*    */     //   #60	-> 40
/*    */     //   #61	-> 47
/*    */     //   #63	-> 95
/*    */     //   #65	-> 116
/*    */     //   #66	-> 146
/*    */     //   #68	-> 172
/*    */     //   #69	-> 214
/*    */     //   #70	-> 221
/*    */     //   #71	-> 227
/*    */     //   #72	-> 233
/*    */     //   #73	-> 239
/*    */     //   #74	-> 248
/*    */     //   #75	-> 254
/*    */     //   #76	-> 270
/*    */     //   #77	-> 293
/*    */     //   #78	-> 319
/*    */     //   #80	-> 330
/*    */     //   #81	-> 354
/*    */     //   #82	-> 376
/*    */     //   #83	-> 406
/*    */     //   #84	-> 439
/*    */     //   #85	-> 459
/*    */     //   #87	-> 464
/*    */     //   #88	-> 469
/*    */     //   #89	-> 486
/*    */     //   #90	-> 504
/*    */     //   #91	-> 511
/*    */     //   #92	-> 524
/*    */     //   #94	-> 572
/*    */     //   #95	-> 581
/*    */     //   #96	-> 594
/*    */     //   #98	-> 642
/*    */     //   #99	-> 651
/*    */     //   #100	-> 664
/*    */     //   #102	-> 712
/*    */     //   #103	-> 721
/*    */     //   #104	-> 734
/*    */     //   #107	-> 782
/*    */     //   #108	-> 795
/*    */     //   #110	-> 840
/*    */     //   #111	-> 847
/*    */     //   #112	-> 860
/*    */     //   #113	-> 868
/*    */     //   #114	-> 911
/*    */     //   #113	-> 924
/*    */     //   #116	-> 930
/*    */     //   #117	-> 969
/*    */     //   #116	-> 983
/*    */     //   #121	-> 986
/*    */     //   #122	-> 999
/*    */     //   #123	-> 1007
/*    */     //   #124	-> 1046
/*    */     //   #123	-> 1059
/*    */     //   #126	-> 1065
/*    */     //   #127	-> 1100
/*    */     //   #126	-> 1114
/*    */     //   #130	-> 1117
/*    */     //   #131	-> 1130
/*    */     //   #132	-> 1138
/*    */     //   #133	-> 1177
/*    */     //   #132	-> 1190
/*    */     //   #135	-> 1196
/*    */     //   #136	-> 1231
/*    */     //   #135	-> 1245
/*    */     //   #141	-> 1248
/*    */     //   #142	-> 1253
/*    */     //   #143	-> 1264
/*    */     //   #146	-> 1269
/*    */     //   #147	-> 1294
/*    */     //   #148	-> 1338
/*    */     //   #149	-> 1344
/*    */     //   #150	-> 1355
/*    */     //   #153	-> 1360
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   129	43	20	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   190	17	20	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   343	33	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   389	17	20	_livEnt15	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   419	40	21	_livingEntity16	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   524	45	20	_level	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   594	45	20	_level	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   664	45	20	_level	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   734	45	20	_level	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   795	45	20	_level	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   860	126	20	_level	Lnet/minecraft/world/level/Level;
/*    */     //   999	118	20	_level	Lnet/minecraft/world/level/Level;
/*    */     //   1130	118	20	_level	Lnet/minecraft/world/level/Level;
/*    */     //   1307	25	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1283	55	20	_livEnt38	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	1361	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	1361	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	1361	2	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   0	1361	3	distance	D
/*    */     //   8	1353	5	logic_fall	Z
/*    */     //   11	1350	6	distance_power	D
/*    */     //   14	1347	8	curse_energy_color	D
/*    */     //   17	1344	10	particle_amount	D
/*    */     //   20	1341	12	particle_speed	D
/*    */     //   23	1338	14	x_pos	D
/*    */     //   26	1335	16	y_pos	D
/*    */     //   29	1332	18	z_pos	D
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenEntityFallProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */