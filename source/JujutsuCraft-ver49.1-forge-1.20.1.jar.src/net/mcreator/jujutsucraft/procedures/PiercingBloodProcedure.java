/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.Comparator;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class PiercingBloodProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload #7
/*     */     //   2: ifnonnull -> 6
/*     */     //   5: return
/*     */     //   6: iconst_0
/*     */     //   7: istore #8
/*     */     //   9: iconst_0
/*     */     //   10: istore #9
/*     */     //   12: iconst_0
/*     */     //   13: istore #10
/*     */     //   15: iconst_0
/*     */     //   16: istore #11
/*     */     //   18: dconst_0
/*     */     //   19: dstore #12
/*     */     //   21: dconst_0
/*     */     //   22: dstore #14
/*     */     //   24: dconst_0
/*     */     //   25: dstore #16
/*     */     //   27: dconst_0
/*     */     //   28: dstore #18
/*     */     //   30: dconst_0
/*     */     //   31: dstore #20
/*     */     //   33: dconst_0
/*     */     //   34: dstore #22
/*     */     //   36: dconst_0
/*     */     //   37: dstore #24
/*     */     //   39: dconst_0
/*     */     //   40: dstore #26
/*     */     //   42: dconst_0
/*     */     //   43: dstore #28
/*     */     //   45: dconst_0
/*     */     //   46: dstore #30
/*     */     //   48: dconst_0
/*     */     //   49: dstore #32
/*     */     //   51: dconst_0
/*     */     //   52: dstore #34
/*     */     //   54: dconst_0
/*     */     //   55: dstore #36
/*     */     //   57: dconst_0
/*     */     //   58: dstore #38
/*     */     //   60: aload #7
/*     */     //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   65: ldc 'cnt1'
/*     */     //   67: aload #7
/*     */     //   69: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   72: ldc 'cnt1'
/*     */     //   74: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   77: dconst_1
/*     */     //   78: dadd
/*     */     //   79: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   82: aload #7
/*     */     //   84: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
/*     */     //   87: ifne -> 210
/*     */     //   90: aload #7
/*     */     //   92: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   95: aconst_null
/*     */     //   96: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   99: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   102: dup
/*     */     //   103: invokespecial <init> : ()V
/*     */     //   106: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   109: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   112: getfield SecondTechnique : Z
/*     */     //   115: ifne -> 150
/*     */     //   118: aload #7
/*     */     //   120: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   123: aconst_null
/*     */     //   124: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   127: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   130: dup
/*     */     //   131: invokespecial <init> : ()V
/*     */     //   134: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   137: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   140: getfield PlayerCurseTechnique : D
/*     */     //   143: ldc2_w 6.0
/*     */     //   146: dcmpl
/*     */     //   147: ifeq -> 210
/*     */     //   150: aload #7
/*     */     //   152: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   155: aconst_null
/*     */     //   156: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   159: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   162: dup
/*     */     //   163: invokespecial <init> : ()V
/*     */     //   166: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   169: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   172: getfield SecondTechnique : Z
/*     */     //   175: ifeq -> 214
/*     */     //   178: aload #7
/*     */     //   180: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   183: aconst_null
/*     */     //   184: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   187: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   190: dup
/*     */     //   191: invokespecial <init> : ()V
/*     */     //   194: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   197: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   200: getfield PlayerCurseTechnique2 : D
/*     */     //   203: ldc2_w 6.0
/*     */     //   206: dcmpl
/*     */     //   207: ifne -> 214
/*     */     //   210: iconst_1
/*     */     //   211: goto -> 215
/*     */     //   214: iconst_0
/*     */     //   215: istore #10
/*     */     //   217: dconst_1
/*     */     //   218: aload #7
/*     */     //   220: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   223: ldc 'cnt6'
/*     */     //   225: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   228: ldc2_w 0.1
/*     */     //   231: dmul
/*     */     //   232: dadd
/*     */     //   233: dstore #32
/*     */     //   235: aload #7
/*     */     //   237: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   240: dstore #38
/*     */     //   242: aload #7
/*     */     //   244: instanceof net/minecraft/world/entity/Mob
/*     */     //   247: ifeq -> 265
/*     */     //   250: aload #7
/*     */     //   252: checkcast net/minecraft/world/entity/Mob
/*     */     //   255: astore #40
/*     */     //   257: aload #40
/*     */     //   259: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   262: goto -> 266
/*     */     //   265: aconst_null
/*     */     //   266: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   269: ifeq -> 439
/*     */     //   272: aload #7
/*     */     //   274: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   277: ifeq -> 320
/*     */     //   280: aload #7
/*     */     //   282: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   285: astore #41
/*     */     //   287: aload #41
/*     */     //   289: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   292: invokevirtual m_5776_ : ()Z
/*     */     //   295: ifne -> 320
/*     */     //   298: aload #41
/*     */     //   300: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   303: dup
/*     */     //   304: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   307: bipush #20
/*     */     //   309: bipush #9
/*     */     //   311: iconst_0
/*     */     //   312: iconst_0
/*     */     //   313: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   316: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   319: pop
/*     */     //   320: aload #7
/*     */     //   322: instanceof net/minecraft/world/entity/Mob
/*     */     //   325: ifeq -> 343
/*     */     //   328: aload #7
/*     */     //   330: checkcast net/minecraft/world/entity/Mob
/*     */     //   333: astore #41
/*     */     //   335: aload #41
/*     */     //   337: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   340: goto -> 344
/*     */     //   343: aconst_null
/*     */     //   344: invokevirtual m_20185_ : ()D
/*     */     //   347: aload #7
/*     */     //   349: instanceof net/minecraft/world/entity/Mob
/*     */     //   352: ifeq -> 370
/*     */     //   355: aload #7
/*     */     //   357: checkcast net/minecraft/world/entity/Mob
/*     */     //   360: astore #42
/*     */     //   362: aload #42
/*     */     //   364: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   367: goto -> 371
/*     */     //   370: aconst_null
/*     */     //   371: invokevirtual m_20186_ : ()D
/*     */     //   374: aload #7
/*     */     //   376: instanceof net/minecraft/world/entity/Mob
/*     */     //   379: ifeq -> 397
/*     */     //   382: aload #7
/*     */     //   384: checkcast net/minecraft/world/entity/Mob
/*     */     //   387: astore #41
/*     */     //   389: aload #41
/*     */     //   391: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   394: goto -> 398
/*     */     //   397: aconst_null
/*     */     //   398: invokevirtual m_20206_ : ()F
/*     */     //   401: f2d
/*     */     //   402: ldc2_w 0.8
/*     */     //   405: dmul
/*     */     //   406: dadd
/*     */     //   407: aload #7
/*     */     //   409: instanceof net/minecraft/world/entity/Mob
/*     */     //   412: ifeq -> 430
/*     */     //   415: aload #7
/*     */     //   417: checkcast net/minecraft/world/entity/Mob
/*     */     //   420: astore #41
/*     */     //   422: aload #41
/*     */     //   424: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   427: goto -> 431
/*     */     //   430: aconst_null
/*     */     //   431: invokevirtual m_20189_ : ()D
/*     */     //   434: aload #7
/*     */     //   436: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   439: aload #7
/*     */     //   441: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   444: ldc 'cnt1'
/*     */     //   446: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   449: ldc2_w 20.0
/*     */     //   452: dcmpg
/*     */     //   453: ifgt -> 2144
/*     */     //   456: aload #7
/*     */     //   458: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   461: ifeq -> 518
/*     */     //   464: aload #7
/*     */     //   466: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   469: astore #40
/*     */     //   471: aload #40
/*     */     //   473: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   476: invokevirtual m_5776_ : ()Z
/*     */     //   479: ifne -> 518
/*     */     //   482: aload #40
/*     */     //   484: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   487: dup
/*     */     //   488: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   491: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   494: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   497: aload #7
/*     */     //   499: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   502: ldc 'COOLDOWN_TICKS'
/*     */     //   504: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   507: d2i
/*     */     //   508: iconst_0
/*     */     //   509: iconst_0
/*     */     //   510: iconst_0
/*     */     //   511: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   514: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   517: pop
/*     */     //   518: aload #7
/*     */     //   520: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   523: ifeq -> 565
/*     */     //   526: aload #7
/*     */     //   528: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   531: astore #40
/*     */     //   533: aload #40
/*     */     //   535: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   538: invokevirtual m_5776_ : ()Z
/*     */     //   541: ifne -> 565
/*     */     //   544: aload #40
/*     */     //   546: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   549: dup
/*     */     //   550: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   553: bipush #20
/*     */     //   555: iconst_4
/*     */     //   556: iconst_0
/*     */     //   557: iconst_0
/*     */     //   558: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   561: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   564: pop
/*     */     //   565: aload #7
/*     */     //   567: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   570: ifeq -> 620
/*     */     //   573: aload #7
/*     */     //   575: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   578: astore #40
/*     */     //   580: aload #40
/*     */     //   582: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   585: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   588: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   591: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   594: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   597: ifeq -> 620
/*     */     //   600: aload #40
/*     */     //   602: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   605: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   608: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   611: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   614: ldc2_w -4.0
/*     */     //   617: invokevirtual m_22100_ : (D)V
/*     */     //   620: aload_0
/*     */     //   621: aload #7
/*     */     //   623: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   626: aload #7
/*     */     //   628: invokevirtual m_146908_ : ()F
/*     */     //   631: ldc 90.0
/*     */     //   633: fadd
/*     */     //   634: f2d
/*     */     //   635: invokestatic toRadians : (D)D
/*     */     //   638: dstore #20
/*     */     //   640: aload #7
/*     */     //   642: invokevirtual m_146909_ : ()F
/*     */     //   645: f2d
/*     */     //   646: invokestatic toRadians : (D)D
/*     */     //   649: dstore #36
/*     */     //   651: aload #7
/*     */     //   653: invokevirtual m_20185_ : ()D
/*     */     //   656: dload #20
/*     */     //   658: invokestatic cos : (D)D
/*     */     //   661: dload #36
/*     */     //   663: invokestatic cos : (D)D
/*     */     //   666: dmul
/*     */     //   667: ldc2_w 0.6
/*     */     //   670: aload #7
/*     */     //   672: invokevirtual m_20205_ : ()F
/*     */     //   675: f2d
/*     */     //   676: dadd
/*     */     //   677: dmul
/*     */     //   678: dadd
/*     */     //   679: dstore #14
/*     */     //   681: aload #7
/*     */     //   683: invokevirtual m_20186_ : ()D
/*     */     //   686: aload #7
/*     */     //   688: invokevirtual m_20206_ : ()F
/*     */     //   691: f2d
/*     */     //   692: ldc2_w 0.75
/*     */     //   695: dmul
/*     */     //   696: dadd
/*     */     //   697: dload #36
/*     */     //   699: invokestatic sin : (D)D
/*     */     //   702: ldc2_w -1.0
/*     */     //   705: dmul
/*     */     //   706: ldc2_w 0.6
/*     */     //   709: aload #7
/*     */     //   711: invokevirtual m_20205_ : ()F
/*     */     //   714: f2d
/*     */     //   715: dadd
/*     */     //   716: dmul
/*     */     //   717: dadd
/*     */     //   718: dstore #16
/*     */     //   720: aload #7
/*     */     //   722: invokevirtual m_20189_ : ()D
/*     */     //   725: dload #20
/*     */     //   727: invokestatic sin : (D)D
/*     */     //   730: dload #36
/*     */     //   732: invokestatic cos : (D)D
/*     */     //   735: dmul
/*     */     //   736: ldc2_w 0.6
/*     */     //   739: aload #7
/*     */     //   741: invokevirtual m_20205_ : ()F
/*     */     //   744: f2d
/*     */     //   745: dadd
/*     */     //   746: dmul
/*     */     //   747: dadd
/*     */     //   748: dstore #18
/*     */     //   750: aload #7
/*     */     //   752: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   755: ldc 'x_pos'
/*     */     //   757: dload #14
/*     */     //   759: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   762: aload #7
/*     */     //   764: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   767: ldc 'y_pos'
/*     */     //   769: dload #16
/*     */     //   771: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   774: aload #7
/*     */     //   776: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   779: ldc 'z_pos'
/*     */     //   781: dload #18
/*     */     //   783: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   786: aload #7
/*     */     //   788: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   791: ldc 'cnt3'
/*     */     //   793: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   796: dconst_0
/*     */     //   797: dcmpl
/*     */     //   798: ifne -> 1444
/*     */     //   801: aload #7
/*     */     //   803: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   806: ifeq -> 825
/*     */     //   809: aload #7
/*     */     //   811: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   814: astore #40
/*     */     //   816: aload #40
/*     */     //   818: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*     */     //   821: iconst_1
/*     */     //   822: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
/*     */     //   825: aload #7
/*     */     //   827: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   830: ldc 'cnt3'
/*     */     //   832: dconst_1
/*     */     //   833: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   836: aload_0
/*     */     //   837: instanceof net/minecraft/world/level/Level
/*     */     //   840: ifeq -> 939
/*     */     //   843: aload_0
/*     */     //   844: checkcast net/minecraft/world/level/Level
/*     */     //   847: astore #40
/*     */     //   849: aload #40
/*     */     //   851: invokevirtual m_5776_ : ()Z
/*     */     //   854: ifne -> 901
/*     */     //   857: aload #40
/*     */     //   859: aconst_null
/*     */     //   860: dload #14
/*     */     //   862: dload #16
/*     */     //   864: dload #18
/*     */     //   866: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   869: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   872: new net/minecraft/resources/ResourceLocation
/*     */     //   875: dup
/*     */     //   876: ldc_w 'entity.firework_rocket.large_blast_far'
/*     */     //   879: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   882: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   887: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   890: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   893: fconst_1
/*     */     //   894: fconst_1
/*     */     //   895: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   898: goto -> 939
/*     */     //   901: aload #40
/*     */     //   903: dload #14
/*     */     //   905: dload #16
/*     */     //   907: dload #18
/*     */     //   909: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   912: new net/minecraft/resources/ResourceLocation
/*     */     //   915: dup
/*     */     //   916: ldc_w 'entity.firework_rocket.large_blast_far'
/*     */     //   919: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   922: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   927: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   930: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   933: fconst_1
/*     */     //   934: fconst_1
/*     */     //   935: iconst_0
/*     */     //   936: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   939: aload_0
/*     */     //   940: instanceof net/minecraft/world/level/Level
/*     */     //   943: ifeq -> 1046
/*     */     //   946: aload_0
/*     */     //   947: checkcast net/minecraft/world/level/Level
/*     */     //   950: astore #40
/*     */     //   952: aload #40
/*     */     //   954: invokevirtual m_5776_ : ()Z
/*     */     //   957: ifne -> 1006
/*     */     //   960: aload #40
/*     */     //   962: aconst_null
/*     */     //   963: dload #14
/*     */     //   965: dload #16
/*     */     //   967: dload #18
/*     */     //   969: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   972: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   975: new net/minecraft/resources/ResourceLocation
/*     */     //   978: dup
/*     */     //   979: ldc_w 'entity.firework_rocket.large_blast_far'
/*     */     //   982: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   985: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   990: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   993: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   996: fconst_1
/*     */     //   997: ldc_w 1.2
/*     */     //   1000: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   1003: goto -> 1046
/*     */     //   1006: aload #40
/*     */     //   1008: dload #14
/*     */     //   1010: dload #16
/*     */     //   1012: dload #18
/*     */     //   1014: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1017: new net/minecraft/resources/ResourceLocation
/*     */     //   1020: dup
/*     */     //   1021: ldc_w 'entity.firework_rocket.large_blast_far'
/*     */     //   1024: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1027: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1032: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1035: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1038: fconst_1
/*     */     //   1039: ldc_w 1.2
/*     */     //   1042: iconst_0
/*     */     //   1043: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   1046: aload_0
/*     */     //   1047: instanceof net/minecraft/world/level/Level
/*     */     //   1050: ifeq -> 1149
/*     */     //   1053: aload_0
/*     */     //   1054: checkcast net/minecraft/world/level/Level
/*     */     //   1057: astore #40
/*     */     //   1059: aload #40
/*     */     //   1061: invokevirtual m_5776_ : ()Z
/*     */     //   1064: ifne -> 1111
/*     */     //   1067: aload #40
/*     */     //   1069: aconst_null
/*     */     //   1070: dload #14
/*     */     //   1072: dload #16
/*     */     //   1074: dload #18
/*     */     //   1076: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   1079: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1082: new net/minecraft/resources/ResourceLocation
/*     */     //   1085: dup
/*     */     //   1086: ldc_w 'block.fire.extinguish'
/*     */     //   1089: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1092: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1097: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1100: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1103: fconst_1
/*     */     //   1104: fconst_1
/*     */     //   1105: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   1108: goto -> 1149
/*     */     //   1111: aload #40
/*     */     //   1113: dload #14
/*     */     //   1115: dload #16
/*     */     //   1117: dload #18
/*     */     //   1119: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1122: new net/minecraft/resources/ResourceLocation
/*     */     //   1125: dup
/*     */     //   1126: ldc_w 'block.fire.extinguish'
/*     */     //   1129: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1132: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1137: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1140: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1143: fconst_1
/*     */     //   1144: fconst_1
/*     */     //   1145: iconst_0
/*     */     //   1146: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   1149: aload #7
/*     */     //   1151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1154: ldc_w 'NameRanged'
/*     */     //   1157: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1160: dconst_0
/*     */     //   1161: dcmpl
/*     */     //   1162: ifeq -> 1444
/*     */     //   1165: new net/minecraft/world/phys/Vec3
/*     */     //   1168: dup
/*     */     //   1169: dload_1
/*     */     //   1170: dload_3
/*     */     //   1171: dload #5
/*     */     //   1173: invokespecial <init> : (DDD)V
/*     */     //   1176: astore #40
/*     */     //   1178: aload_0
/*     */     //   1179: ldc net/minecraft/world/entity/Entity
/*     */     //   1181: new net/minecraft/world/phys/AABB
/*     */     //   1184: dup
/*     */     //   1185: aload #40
/*     */     //   1187: aload #40
/*     */     //   1189: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   1192: ldc2_w 25.0
/*     */     //   1195: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*     */     //   1198: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   1203: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   1208: astore #41
/*     */     //   1210: aload #41
/*     */     //   1212: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   1217: astore #42
/*     */     //   1219: aload #42
/*     */     //   1221: invokeinterface hasNext : ()Z
/*     */     //   1226: ifeq -> 1444
/*     */     //   1229: aload #42
/*     */     //   1231: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   1236: checkcast net/minecraft/world/entity/Entity
/*     */     //   1239: astore #43
/*     */     //   1241: aload #7
/*     */     //   1243: aload #43
/*     */     //   1245: if_acmpeq -> 1441
/*     */     //   1248: aload #43
/*     */     //   1250: instanceof net/mcreator/jujutsucraft/entity/BloodBallEntity
/*     */     //   1253: ifeq -> 1441
/*     */     //   1256: aload #7
/*     */     //   1258: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1261: ldc_w 'NameRanged'
/*     */     //   1264: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1267: aload #43
/*     */     //   1269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1272: ldc_w 'NameRanged_ranged'
/*     */     //   1275: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1278: dcmpl
/*     */     //   1279: ifne -> 1441
/*     */     //   1282: aload #43
/*     */     //   1284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1287: ldc_w 'despawn'
/*     */     //   1290: iconst_1
/*     */     //   1291: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1294: aload #43
/*     */     //   1296: astore #44
/*     */     //   1298: aload #44
/*     */     //   1300: dload #14
/*     */     //   1302: dload #16
/*     */     //   1304: dload #18
/*     */     //   1306: invokevirtual m_6021_ : (DDD)V
/*     */     //   1309: aload #44
/*     */     //   1311: instanceof net/minecraft/server/level/ServerPlayer
/*     */     //   1314: ifeq -> 1348
/*     */     //   1317: aload #44
/*     */     //   1319: checkcast net/minecraft/server/level/ServerPlayer
/*     */     //   1322: astore #45
/*     */     //   1324: aload #45
/*     */     //   1326: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
/*     */     //   1329: dload #14
/*     */     //   1331: dload #16
/*     */     //   1333: dload #18
/*     */     //   1335: aload #44
/*     */     //   1337: invokevirtual m_146908_ : ()F
/*     */     //   1340: aload #44
/*     */     //   1342: invokevirtual m_146909_ : ()F
/*     */     //   1345: invokevirtual m_9774_ : (DDDFF)V
/*     */     //   1348: aload #7
/*     */     //   1350: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1353: ldc 'cnt1'
/*     */     //   1355: aload #7
/*     */     //   1357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1360: ldc 'cnt1'
/*     */     //   1362: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1365: ldc2_w 15.0
/*     */     //   1368: invokestatic max : (DD)D
/*     */     //   1371: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1374: aload #7
/*     */     //   1376: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1379: ldc 'cnt6'
/*     */     //   1381: aload #7
/*     */     //   1383: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1386: ldc 'cnt6'
/*     */     //   1388: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1391: ldc2_w 5.0
/*     */     //   1394: invokestatic max : (DD)D
/*     */     //   1397: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1400: aload_0
/*     */     //   1401: instanceof net/minecraft/world/level/Level
/*     */     //   1404: ifeq -> 1438
/*     */     //   1407: aload_0
/*     */     //   1408: checkcast net/minecraft/world/level/Level
/*     */     //   1411: astore #44
/*     */     //   1413: aload #44
/*     */     //   1415: invokevirtual m_5776_ : ()Z
/*     */     //   1418: ifne -> 1438
/*     */     //   1421: aload #44
/*     */     //   1423: aconst_null
/*     */     //   1424: dload #14
/*     */     //   1426: dload #16
/*     */     //   1428: dload #18
/*     */     //   1430: fconst_0
/*     */     //   1431: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   1434: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   1437: pop
/*     */     //   1438: goto -> 1444
/*     */     //   1441: goto -> 1219
/*     */     //   1444: aload #7
/*     */     //   1446: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1449: ldc 'cnt1'
/*     */     //   1451: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1454: ldc2_w 15.0
/*     */     //   1457: dcmpg
/*     */     //   1458: ifgt -> 1494
/*     */     //   1461: aload_0
/*     */     //   1462: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1465: ifeq -> 1494
/*     */     //   1468: aload_0
/*     */     //   1469: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1472: astore #40
/*     */     //   1474: aload #40
/*     */     //   1476: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   1479: dload #14
/*     */     //   1481: dload #16
/*     */     //   1483: dload #18
/*     */     //   1485: iconst_1
/*     */     //   1486: dconst_0
/*     */     //   1487: dconst_0
/*     */     //   1488: dconst_0
/*     */     //   1489: dconst_0
/*     */     //   1490: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   1493: pop
/*     */     //   1494: aload #7
/*     */     //   1496: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1499: ldc 'cnt6'
/*     */     //   1501: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1504: ldc2_w 5.0
/*     */     //   1507: dcmpl
/*     */     //   1508: iflt -> 1556
/*     */     //   1511: aload_0
/*     */     //   1512: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1515: ifeq -> 1553
/*     */     //   1518: aload_0
/*     */     //   1519: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1522: astore #40
/*     */     //   1524: aload #40
/*     */     //   1526: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   1529: dload #14
/*     */     //   1531: dload #16
/*     */     //   1533: dload #18
/*     */     //   1535: dconst_1
/*     */     //   1536: dload #32
/*     */     //   1538: dmul
/*     */     //   1539: d2i
/*     */     //   1540: dconst_0
/*     */     //   1541: dconst_0
/*     */     //   1542: dconst_0
/*     */     //   1543: ldc2_w 0.1
/*     */     //   1546: dload #32
/*     */     //   1548: dmul
/*     */     //   1549: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   1552: pop
/*     */     //   1553: goto -> 1598
/*     */     //   1556: aload_0
/*     */     //   1557: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1560: ifeq -> 1598
/*     */     //   1563: aload_0
/*     */     //   1564: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1567: astore #40
/*     */     //   1569: aload #40
/*     */     //   1571: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   1574: dload #14
/*     */     //   1576: dload #16
/*     */     //   1578: dload #18
/*     */     //   1580: dconst_1
/*     */     //   1581: dload #32
/*     */     //   1583: dmul
/*     */     //   1584: d2i
/*     */     //   1585: dconst_0
/*     */     //   1586: dconst_0
/*     */     //   1587: dconst_0
/*     */     //   1588: ldc2_w 0.1
/*     */     //   1591: dload #32
/*     */     //   1593: dmul
/*     */     //   1594: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   1597: pop
/*     */     //   1598: aload #7
/*     */     //   1600: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1603: ldc 'cnt1'
/*     */     //   1605: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1608: ldc2_w 19.0
/*     */     //   1611: dcmpl
/*     */     //   1612: iflt -> 2144
/*     */     //   1615: aload #7
/*     */     //   1617: instanceof net/minecraft/world/entity/Mob
/*     */     //   1620: ifeq -> 1638
/*     */     //   1623: aload #7
/*     */     //   1625: checkcast net/minecraft/world/entity/Mob
/*     */     //   1628: astore #40
/*     */     //   1630: aload #40
/*     */     //   1632: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1635: goto -> 1639
/*     */     //   1638: aconst_null
/*     */     //   1639: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1642: ifeq -> 1860
/*     */     //   1645: aload #7
/*     */     //   1647: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1650: ldc_w 'PRESS_Z'
/*     */     //   1653: iconst_0
/*     */     //   1654: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1657: aload #7
/*     */     //   1659: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   1662: ldc2_w 6.0
/*     */     //   1665: dcmpl
/*     */     //   1666: ifle -> 1831
/*     */     //   1669: aload #7
/*     */     //   1671: instanceof net/minecraft/world/entity/Mob
/*     */     //   1674: ifeq -> 1692
/*     */     //   1677: aload #7
/*     */     //   1679: checkcast net/minecraft/world/entity/Mob
/*     */     //   1682: astore #41
/*     */     //   1684: aload #41
/*     */     //   1686: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1689: goto -> 1693
/*     */     //   1692: aconst_null
/*     */     //   1693: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1696: ldc_w 'skill'
/*     */     //   1699: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1702: dconst_0
/*     */     //   1703: dcmpl
/*     */     //   1704: ifeq -> 1819
/*     */     //   1707: aload #7
/*     */     //   1709: instanceof net/minecraft/world/entity/Mob
/*     */     //   1712: ifeq -> 1730
/*     */     //   1715: aload #7
/*     */     //   1717: checkcast net/minecraft/world/entity/Mob
/*     */     //   1720: astore #42
/*     */     //   1722: aload #42
/*     */     //   1724: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1727: goto -> 1731
/*     */     //   1730: aconst_null
/*     */     //   1731: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1734: ldc_w 'skill'
/*     */     //   1737: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1740: dconst_0
/*     */     //   1741: dcmpl
/*     */     //   1742: ifeq -> 1781
/*     */     //   1745: aload #7
/*     */     //   1747: instanceof net/minecraft/world/entity/Mob
/*     */     //   1750: ifeq -> 1768
/*     */     //   1753: aload #7
/*     */     //   1755: checkcast net/minecraft/world/entity/Mob
/*     */     //   1758: astore #43
/*     */     //   1760: aload #43
/*     */     //   1762: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1765: goto -> 1769
/*     */     //   1768: aconst_null
/*     */     //   1769: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1772: ldc_w 'attack'
/*     */     //   1775: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   1778: ifne -> 1819
/*     */     //   1781: aload #7
/*     */     //   1783: instanceof net/minecraft/world/entity/Mob
/*     */     //   1786: ifeq -> 1804
/*     */     //   1789: aload #7
/*     */     //   1791: checkcast net/minecraft/world/entity/Mob
/*     */     //   1794: astore #44
/*     */     //   1796: aload #44
/*     */     //   1798: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1801: goto -> 1805
/*     */     //   1804: aconst_null
/*     */     //   1805: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1808: ldc_w 'Damage'
/*     */     //   1811: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1814: dconst_0
/*     */     //   1815: dcmpl
/*     */     //   1816: ifne -> 1831
/*     */     //   1819: aload #7
/*     */     //   1821: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1824: ldc_w 'PRESS_Z'
/*     */     //   1827: iconst_1
/*     */     //   1828: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1831: aload #7
/*     */     //   1833: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1836: ldc 'cnt6'
/*     */     //   1838: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1841: ldc2_w 5.0
/*     */     //   1844: dcmpl
/*     */     //   1845: iflt -> 1860
/*     */     //   1848: aload #7
/*     */     //   1850: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1853: ldc_w 'PRESS_Z'
/*     */     //   1856: iconst_0
/*     */     //   1857: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1860: aload #7
/*     */     //   1862: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1865: ldc_w 'PRESS_Z'
/*     */     //   1868: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   1871: ifeq -> 2144
/*     */     //   1874: aload #7
/*     */     //   1876: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1879: ldc 'cnt1'
/*     */     //   1881: aload #7
/*     */     //   1883: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1886: ldc 'cnt1'
/*     */     //   1888: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1891: ldc2_w 19.0
/*     */     //   1894: invokestatic min : (DD)D
/*     */     //   1897: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1900: aload #7
/*     */     //   1902: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1905: ldc 'cnt6'
/*     */     //   1907: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1910: ldc2_w 5.0
/*     */     //   1913: dcmpl
/*     */     //   1914: ifle -> 1971
/*     */     //   1917: aload #7
/*     */     //   1919: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1922: ldc 'cnt6'
/*     */     //   1924: ldc2_w 5.0
/*     */     //   1927: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1930: aload_0
/*     */     //   1931: instanceof net/minecraft/world/level/Level
/*     */     //   1934: ifeq -> 1968
/*     */     //   1937: aload_0
/*     */     //   1938: checkcast net/minecraft/world/level/Level
/*     */     //   1941: astore #40
/*     */     //   1943: aload #40
/*     */     //   1945: invokevirtual m_5776_ : ()Z
/*     */     //   1948: ifne -> 1968
/*     */     //   1951: aload #40
/*     */     //   1953: aconst_null
/*     */     //   1954: dload #14
/*     */     //   1956: dload #16
/*     */     //   1958: dload #18
/*     */     //   1960: fconst_0
/*     */     //   1961: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   1964: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   1967: pop
/*     */     //   1968: goto -> 2144
/*     */     //   1971: aload #7
/*     */     //   1973: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1976: ldc 'cnt6'
/*     */     //   1978: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1981: ldc2_w 5.0
/*     */     //   1984: dcmpl
/*     */     //   1985: ifne -> 2004
/*     */     //   1988: aload #7
/*     */     //   1990: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1993: ldc 'cnt6'
/*     */     //   1995: ldc2_w 5.0
/*     */     //   1998: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2001: goto -> 2144
/*     */     //   2004: aload #7
/*     */     //   2006: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2009: ldc 'cnt6'
/*     */     //   2011: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2014: ldc2_w 5.0
/*     */     //   2017: dcmpg
/*     */     //   2018: ifge -> 2144
/*     */     //   2021: aload #7
/*     */     //   2023: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2026: ldc 'cnt6'
/*     */     //   2028: aload #7
/*     */     //   2030: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2033: ldc 'cnt6'
/*     */     //   2035: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2038: ldc2_w 0.1
/*     */     //   2041: dadd
/*     */     //   2042: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2045: aload #7
/*     */     //   2047: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2050: ldc 'cnt6'
/*     */     //   2052: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2055: ldc2_w 5.0
/*     */     //   2058: dcmpl
/*     */     //   2059: ifne -> 2086
/*     */     //   2062: aload #7
/*     */     //   2064: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2067: ldc 'cnt6'
/*     */     //   2069: aload #7
/*     */     //   2071: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2074: ldc 'cnt6'
/*     */     //   2076: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2079: ldc2_w 0.01
/*     */     //   2082: dadd
/*     */     //   2083: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2086: aload #7
/*     */     //   2088: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2091: ifeq -> 2144
/*     */     //   2094: aload #7
/*     */     //   2096: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   2099: aconst_null
/*     */     //   2100: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   2103: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   2106: dup
/*     */     //   2107: invokespecial <init> : ()V
/*     */     //   2110: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   2113: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   2116: getfield PlayerCursePowerChange : D
/*     */     //   2119: dconst_1
/*     */     //   2120: dsub
/*     */     //   2121: dstore #40
/*     */     //   2123: aload #7
/*     */     //   2125: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   2128: aconst_null
/*     */     //   2129: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   2132: dload #40
/*     */     //   2134: aload #7
/*     */     //   2136: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   2141: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   2144: aload #7
/*     */     //   2146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2149: ldc 'cnt1'
/*     */     //   2151: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2154: ldc2_w 20.0
/*     */     //   2157: dcmpl
/*     */     //   2158: ifle -> 4249
/*     */     //   2161: aload #7
/*     */     //   2163: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2166: ldc_w 'cnt2'
/*     */     //   2169: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2172: dconst_0
/*     */     //   2173: dcmpl
/*     */     //   2174: ifne -> 2456
/*     */     //   2177: aload #7
/*     */     //   2179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2182: ldc_w 'cnt2'
/*     */     //   2185: dconst_1
/*     */     //   2186: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2189: aload #7
/*     */     //   2191: invokevirtual m_146908_ : ()F
/*     */     //   2194: ldc 90.0
/*     */     //   2196: fadd
/*     */     //   2197: f2d
/*     */     //   2198: invokestatic toRadians : (D)D
/*     */     //   2201: dstore #20
/*     */     //   2203: aload #7
/*     */     //   2205: invokevirtual m_146909_ : ()F
/*     */     //   2208: f2d
/*     */     //   2209: invokestatic toRadians : (D)D
/*     */     //   2212: dstore #36
/*     */     //   2214: aload #7
/*     */     //   2216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2219: ldc 'x_pos'
/*     */     //   2221: aload #7
/*     */     //   2223: invokevirtual m_20185_ : ()D
/*     */     //   2226: dload #20
/*     */     //   2228: invokestatic cos : (D)D
/*     */     //   2231: dload #36
/*     */     //   2233: invokestatic cos : (D)D
/*     */     //   2236: dmul
/*     */     //   2237: ldc2_w 0.6
/*     */     //   2240: aload #7
/*     */     //   2242: invokevirtual m_20205_ : ()F
/*     */     //   2245: f2d
/*     */     //   2246: dadd
/*     */     //   2247: dmul
/*     */     //   2248: dadd
/*     */     //   2249: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2252: aload #7
/*     */     //   2254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2257: ldc 'y_pos'
/*     */     //   2259: aload #7
/*     */     //   2261: invokevirtual m_20186_ : ()D
/*     */     //   2264: aload #7
/*     */     //   2266: invokevirtual m_20206_ : ()F
/*     */     //   2269: f2d
/*     */     //   2270: ldc2_w 0.75
/*     */     //   2273: dmul
/*     */     //   2274: dadd
/*     */     //   2275: dload #36
/*     */     //   2277: invokestatic sin : (D)D
/*     */     //   2280: ldc2_w -1.0
/*     */     //   2283: dmul
/*     */     //   2284: ldc2_w 0.6
/*     */     //   2287: aload #7
/*     */     //   2289: invokevirtual m_20205_ : ()F
/*     */     //   2292: f2d
/*     */     //   2293: dadd
/*     */     //   2294: dmul
/*     */     //   2295: dadd
/*     */     //   2296: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2299: aload #7
/*     */     //   2301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2304: ldc 'z_pos'
/*     */     //   2306: aload #7
/*     */     //   2308: invokevirtual m_20189_ : ()D
/*     */     //   2311: dload #20
/*     */     //   2313: invokestatic sin : (D)D
/*     */     //   2316: dload #36
/*     */     //   2318: invokestatic cos : (D)D
/*     */     //   2321: dmul
/*     */     //   2322: ldc2_w 0.6
/*     */     //   2325: aload #7
/*     */     //   2327: invokevirtual m_20205_ : ()F
/*     */     //   2330: f2d
/*     */     //   2331: dadd
/*     */     //   2332: dmul
/*     */     //   2333: dadd
/*     */     //   2334: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2337: aload #7
/*     */     //   2339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2342: ldc_w 'x_power'
/*     */     //   2345: aload #7
/*     */     //   2347: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2350: getfield f_82479_ : D
/*     */     //   2353: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2356: aload #7
/*     */     //   2358: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2361: ldc_w 'y_power'
/*     */     //   2364: aload #7
/*     */     //   2366: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2369: getfield f_82480_ : D
/*     */     //   2372: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2375: aload #7
/*     */     //   2377: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2380: ldc_w 'z_power'
/*     */     //   2383: aload #7
/*     */     //   2385: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   2388: getfield f_82481_ : D
/*     */     //   2391: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2394: aload #7
/*     */     //   2396: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2399: ldc 'cnt3'
/*     */     //   2401: aload #7
/*     */     //   2403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2406: ldc 'x_pos'
/*     */     //   2408: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2411: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2414: aload #7
/*     */     //   2416: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2419: ldc_w 'cnt4'
/*     */     //   2422: aload #7
/*     */     //   2424: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2427: ldc 'y_pos'
/*     */     //   2429: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2432: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2435: aload #7
/*     */     //   2437: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2440: ldc_w 'cnt5'
/*     */     //   2443: aload #7
/*     */     //   2445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2448: ldc 'z_pos'
/*     */     //   2450: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2453: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2456: aload #7
/*     */     //   2458: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2461: ldc_w 'cnt2'
/*     */     //   2464: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2467: ldc2_w 15.0
/*     */     //   2470: aload #7
/*     */     //   2472: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2475: ldc 'cnt6'
/*     */     //   2477: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2480: dadd
/*     */     //   2481: dcmpg
/*     */     //   2482: ifgt -> 2546
/*     */     //   2485: aload #7
/*     */     //   2487: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2490: ifeq -> 2540
/*     */     //   2493: aload #7
/*     */     //   2495: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2498: astore #40
/*     */     //   2500: aload #40
/*     */     //   2502: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   2505: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2508: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2511: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   2514: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   2517: ifeq -> 2540
/*     */     //   2520: aload #40
/*     */     //   2522: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2525: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2528: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   2531: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   2534: ldc2_w -4.0
/*     */     //   2537: invokevirtual m_22100_ : (D)V
/*     */     //   2540: aload_0
/*     */     //   2541: aload #7
/*     */     //   2543: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   2546: aload #7
/*     */     //   2548: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2551: ldc_w 'cnt2'
/*     */     //   2554: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2557: ldc2_w 5.0
/*     */     //   2560: aload #7
/*     */     //   2562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2565: ldc 'cnt6'
/*     */     //   2567: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2570: dadd
/*     */     //   2571: dcmpg
/*     */     //   2572: ifgt -> 3077
/*     */     //   2575: aload #7
/*     */     //   2577: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2580: ifeq -> 2623
/*     */     //   2583: aload #7
/*     */     //   2585: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2588: astore #40
/*     */     //   2590: aload #40
/*     */     //   2592: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2595: invokevirtual m_5776_ : ()Z
/*     */     //   2598: ifne -> 2623
/*     */     //   2601: aload #40
/*     */     //   2603: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   2606: dup
/*     */     //   2607: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2610: bipush #8
/*     */     //   2612: bipush #9
/*     */     //   2614: iconst_0
/*     */     //   2615: iconst_0
/*     */     //   2616: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   2619: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   2622: pop
/*     */     //   2623: aload #7
/*     */     //   2625: invokevirtual m_146908_ : ()F
/*     */     //   2628: ldc 90.0
/*     */     //   2630: fadd
/*     */     //   2631: f2d
/*     */     //   2632: invokestatic toRadians : (D)D
/*     */     //   2635: dstore #20
/*     */     //   2637: aload #7
/*     */     //   2639: invokevirtual m_146909_ : ()F
/*     */     //   2642: f2d
/*     */     //   2643: invokestatic toRadians : (D)D
/*     */     //   2646: dstore #36
/*     */     //   2648: aload #7
/*     */     //   2650: invokevirtual m_20185_ : ()D
/*     */     //   2653: dload #20
/*     */     //   2655: invokestatic cos : (D)D
/*     */     //   2658: dload #36
/*     */     //   2660: invokestatic cos : (D)D
/*     */     //   2663: dmul
/*     */     //   2664: ldc2_w 0.6
/*     */     //   2667: aload #7
/*     */     //   2669: invokevirtual m_20205_ : ()F
/*     */     //   2672: f2d
/*     */     //   2673: dadd
/*     */     //   2674: dmul
/*     */     //   2675: dadd
/*     */     //   2676: dstore #14
/*     */     //   2678: aload #7
/*     */     //   2680: invokevirtual m_20186_ : ()D
/*     */     //   2683: aload #7
/*     */     //   2685: invokevirtual m_20206_ : ()F
/*     */     //   2688: f2d
/*     */     //   2689: ldc2_w 0.75
/*     */     //   2692: dmul
/*     */     //   2693: dadd
/*     */     //   2694: dload #36
/*     */     //   2696: invokestatic sin : (D)D
/*     */     //   2699: ldc2_w -1.0
/*     */     //   2702: dmul
/*     */     //   2703: ldc2_w 0.6
/*     */     //   2706: aload #7
/*     */     //   2708: invokevirtual m_20205_ : ()F
/*     */     //   2711: f2d
/*     */     //   2712: dadd
/*     */     //   2713: dmul
/*     */     //   2714: dadd
/*     */     //   2715: dstore #16
/*     */     //   2717: aload #7
/*     */     //   2719: invokevirtual m_20189_ : ()D
/*     */     //   2722: dload #20
/*     */     //   2724: invokestatic sin : (D)D
/*     */     //   2727: dload #36
/*     */     //   2729: invokestatic cos : (D)D
/*     */     //   2732: dmul
/*     */     //   2733: ldc2_w 0.6
/*     */     //   2736: aload #7
/*     */     //   2738: invokevirtual m_20205_ : ()F
/*     */     //   2741: f2d
/*     */     //   2742: dadd
/*     */     //   2743: dmul
/*     */     //   2744: dadd
/*     */     //   2745: dstore #18
/*     */     //   2747: aload #7
/*     */     //   2749: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2752: ldc_w 'cnt2'
/*     */     //   2755: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2758: dconst_1
/*     */     //   2759: dcmpl
/*     */     //   2760: ifne -> 3077
/*     */     //   2763: aload_0
/*     */     //   2764: instanceof net/minecraft/world/level/Level
/*     */     //   2767: ifeq -> 2801
/*     */     //   2770: aload_0
/*     */     //   2771: checkcast net/minecraft/world/level/Level
/*     */     //   2774: astore #40
/*     */     //   2776: aload #40
/*     */     //   2778: invokevirtual m_5776_ : ()Z
/*     */     //   2781: ifne -> 2801
/*     */     //   2784: aload #40
/*     */     //   2786: aconst_null
/*     */     //   2787: dload #14
/*     */     //   2789: dload #16
/*     */     //   2791: dload #18
/*     */     //   2793: fconst_0
/*     */     //   2794: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   2797: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   2800: pop
/*     */     //   2801: aload_0
/*     */     //   2802: instanceof net/minecraft/world/level/Level
/*     */     //   2805: ifeq -> 2916
/*     */     //   2808: aload_0
/*     */     //   2809: checkcast net/minecraft/world/level/Level
/*     */     //   2812: astore #40
/*     */     //   2814: aload #40
/*     */     //   2816: invokevirtual m_5776_ : ()Z
/*     */     //   2819: ifne -> 2872
/*     */     //   2822: aload #40
/*     */     //   2824: aconst_null
/*     */     //   2825: dload #14
/*     */     //   2827: dload #16
/*     */     //   2829: dload #18
/*     */     //   2831: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   2834: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2837: new net/minecraft/resources/ResourceLocation
/*     */     //   2840: dup
/*     */     //   2841: ldc_w 'entity.firework_rocket.large_blast_far'
/*     */     //   2844: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2847: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2852: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2855: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2858: dconst_1
/*     */     //   2859: dload #32
/*     */     //   2861: dmul
/*     */     //   2862: d2f
/*     */     //   2863: ldc_w 1.2
/*     */     //   2866: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   2869: goto -> 2916
/*     */     //   2872: aload #40
/*     */     //   2874: dload #14
/*     */     //   2876: dload #16
/*     */     //   2878: dload #18
/*     */     //   2880: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2883: new net/minecraft/resources/ResourceLocation
/*     */     //   2886: dup
/*     */     //   2887: ldc_w 'entity.firework_rocket.large_blast_far'
/*     */     //   2890: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2893: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2898: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2901: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2904: dconst_1
/*     */     //   2905: dload #32
/*     */     //   2907: dmul
/*     */     //   2908: d2f
/*     */     //   2909: ldc_w 1.2
/*     */     //   2912: iconst_0
/*     */     //   2913: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   2916: aload_0
/*     */     //   2917: instanceof net/minecraft/world/level/Level
/*     */     //   2920: ifeq -> 3027
/*     */     //   2923: aload_0
/*     */     //   2924: checkcast net/minecraft/world/level/Level
/*     */     //   2927: astore #40
/*     */     //   2929: aload #40
/*     */     //   2931: invokevirtual m_5776_ : ()Z
/*     */     //   2934: ifne -> 2985
/*     */     //   2937: aload #40
/*     */     //   2939: aconst_null
/*     */     //   2940: dload #14
/*     */     //   2942: dload #16
/*     */     //   2944: dload #18
/*     */     //   2946: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   2949: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2952: new net/minecraft/resources/ResourceLocation
/*     */     //   2955: dup
/*     */     //   2956: ldc_w 'entity.firework_rocket.large_blast_far'
/*     */     //   2959: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2962: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2967: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2970: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2973: dconst_1
/*     */     //   2974: dload #32
/*     */     //   2976: dmul
/*     */     //   2977: d2f
/*     */     //   2978: fconst_1
/*     */     //   2979: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   2982: goto -> 3027
/*     */     //   2985: aload #40
/*     */     //   2987: dload #14
/*     */     //   2989: dload #16
/*     */     //   2991: dload #18
/*     */     //   2993: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2996: new net/minecraft/resources/ResourceLocation
/*     */     //   2999: dup
/*     */     //   3000: ldc_w 'entity.firework_rocket.large_blast_far'
/*     */     //   3003: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   3006: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   3011: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   3014: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   3017: dconst_1
/*     */     //   3018: dload #32
/*     */     //   3020: dmul
/*     */     //   3021: d2f
/*     */     //   3022: fconst_1
/*     */     //   3023: iconst_0
/*     */     //   3024: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   3027: aload_0
/*     */     //   3028: ldc2_w 36.0
/*     */     //   3031: dload #38
/*     */     //   3033: dmul
/*     */     //   3034: aload #7
/*     */     //   3036: invokevirtual m_146909_ : ()F
/*     */     //   3039: f2d
/*     */     //   3040: ldc2_w 0.1
/*     */     //   3043: dload #38
/*     */     //   3045: dmul
/*     */     //   3046: ldc2_w 1.5
/*     */     //   3049: dload #38
/*     */     //   3051: dmul
/*     */     //   3052: dconst_1
/*     */     //   3053: dload #14
/*     */     //   3055: dload #14
/*     */     //   3057: dload #16
/*     */     //   3059: dload #16
/*     */     //   3061: aload #7
/*     */     //   3063: invokevirtual m_146908_ : ()F
/*     */     //   3066: f2d
/*     */     //   3067: dload #18
/*     */     //   3069: dload #18
/*     */     //   3071: ldc_w 'minecraft:cloud'
/*     */     //   3074: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
/*     */     //   3077: aload #7
/*     */     //   3079: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3082: ldc_w 'cnt2'
/*     */     //   3085: aload #7
/*     */     //   3087: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3090: ldc_w 'cnt2'
/*     */     //   3093: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3096: dconst_1
/*     */     //   3097: dadd
/*     */     //   3098: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3101: aload #7
/*     */     //   3103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3106: ldc 'x_pos'
/*     */     //   3108: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3111: dstore #14
/*     */     //   3113: aload #7
/*     */     //   3115: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3118: ldc 'y_pos'
/*     */     //   3120: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3123: dstore #16
/*     */     //   3125: aload #7
/*     */     //   3127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3130: ldc 'z_pos'
/*     */     //   3132: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3135: dstore #18
/*     */     //   3137: aload #7
/*     */     //   3139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3142: ldc_w 'x_power'
/*     */     //   3145: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3148: ldc2_w 0.1
/*     */     //   3151: dmul
/*     */     //   3152: dstore #26
/*     */     //   3154: aload #7
/*     */     //   3156: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3159: ldc_w 'y_power'
/*     */     //   3162: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3165: ldc2_w 0.1
/*     */     //   3168: dmul
/*     */     //   3169: dstore #28
/*     */     //   3171: aload #7
/*     */     //   3173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3176: ldc_w 'z_power'
/*     */     //   3179: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3182: ldc2_w 0.1
/*     */     //   3185: dmul
/*     */     //   3186: dstore #30
/*     */     //   3188: iconst_0
/*     */     //   3189: istore #40
/*     */     //   3191: iload #40
/*     */     //   3193: bipush #50
/*     */     //   3195: if_icmpge -> 4036
/*     */     //   3198: dload #12
/*     */     //   3200: dconst_1
/*     */     //   3201: dadd
/*     */     //   3202: dstore #12
/*     */     //   3204: dload #12
/*     */     //   3206: dconst_0
/*     */     //   3207: dcmpl
/*     */     //   3208: ifle -> 3321
/*     */     //   3211: ldc2_w -10.0
/*     */     //   3214: dstore #12
/*     */     //   3216: aload #7
/*     */     //   3218: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3221: ldc_w 'Damage'
/*     */     //   3224: ldc2_w 20.0
/*     */     //   3227: dload #32
/*     */     //   3229: dmul
/*     */     //   3230: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3233: aload #7
/*     */     //   3235: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3238: ldc_w 'Range'
/*     */     //   3241: ldc2_w 2.0
/*     */     //   3244: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3247: aload #7
/*     */     //   3249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3252: ldc_w 'knockback'
/*     */     //   3255: dconst_1
/*     */     //   3256: aload #7
/*     */     //   3258: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3261: ldc 'cnt1'
/*     */     //   3263: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3266: ldc2_w 20.0
/*     */     //   3269: dsub
/*     */     //   3270: ldc2_w 0.05
/*     */     //   3273: dmul
/*     */     //   3274: dsub
/*     */     //   3275: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3278: aload #7
/*     */     //   3280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3283: ldc_w 'projectile_type'
/*     */     //   3286: dconst_1
/*     */     //   3287: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3290: iload #10
/*     */     //   3292: ifne -> 3309
/*     */     //   3295: aload #7
/*     */     //   3297: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3300: ldc_w 'effect'
/*     */     //   3303: ldc2_w 11.0
/*     */     //   3306: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3309: aload_0
/*     */     //   3310: dload #14
/*     */     //   3312: dload #16
/*     */     //   3314: dload #18
/*     */     //   3316: aload #7
/*     */     //   3318: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   3321: iconst_0
/*     */     //   3322: istore #8
/*     */     //   3324: iconst_0
/*     */     //   3325: istore #11
/*     */     //   3327: dload #12
/*     */     //   3329: ldc2_w -10.0
/*     */     //   3332: dcmpl
/*     */     //   3333: ifeq -> 3345
/*     */     //   3336: dload #12
/*     */     //   3338: ldc2_w -5.0
/*     */     //   3341: dcmpl
/*     */     //   3342: ifne -> 3557
/*     */     //   3345: aload_0
/*     */     //   3346: ldc net/minecraft/world/entity/LivingEntity
/*     */     //   3348: new net/minecraft/world/phys/Vec3
/*     */     //   3351: dup
/*     */     //   3352: dload #14
/*     */     //   3354: dload #16
/*     */     //   3356: dload #18
/*     */     //   3358: invokespecial <init> : (DDD)V
/*     */     //   3361: ldc2_w 0.5
/*     */     //   3364: ldc2_w 0.5
/*     */     //   3367: ldc2_w 0.5
/*     */     //   3370: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*     */     //   3373: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   3378: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   3383: invokeinterface isEmpty : ()Z
/*     */     //   3388: ifne -> 3557
/*     */     //   3391: aload #7
/*     */     //   3393: aload_0
/*     */     //   3394: ldc net/minecraft/world/entity/LivingEntity
/*     */     //   3396: new net/minecraft/world/phys/Vec3
/*     */     //   3399: dup
/*     */     //   3400: dload #14
/*     */     //   3402: dload #16
/*     */     //   3404: dload #18
/*     */     //   3406: invokespecial <init> : (DDD)V
/*     */     //   3409: ldc2_w 0.5
/*     */     //   3412: ldc2_w 0.5
/*     */     //   3415: ldc2_w 0.5
/*     */     //   3418: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*     */     //   3421: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   3426: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   3431: invokeinterface stream : ()Ljava/util/stream/Stream;
/*     */     //   3436: new net/mcreator/jujutsucraft/procedures/PiercingBloodProcedure$1
/*     */     //   3439: dup
/*     */     //   3440: invokespecial <init> : ()V
/*     */     //   3443: dload #14
/*     */     //   3445: dload #16
/*     */     //   3447: dload #18
/*     */     //   3449: invokevirtual compareDistOf : (DDD)Ljava/util/Comparator;
/*     */     //   3452: invokeinterface sorted : (Ljava/util/Comparator;)Ljava/util/stream/Stream;
/*     */     //   3457: invokeinterface findFirst : ()Ljava/util/Optional;
/*     */     //   3462: aconst_null
/*     */     //   3463: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   3466: checkcast net/minecraft/world/entity/Entity
/*     */     //   3469: if_acmpeq -> 3557
/*     */     //   3472: aload_0
/*     */     //   3473: ldc net/minecraft/world/entity/LivingEntity
/*     */     //   3475: new net/minecraft/world/phys/Vec3
/*     */     //   3478: dup
/*     */     //   3479: dload #14
/*     */     //   3481: dload #16
/*     */     //   3483: dload #18
/*     */     //   3485: invokespecial <init> : (DDD)V
/*     */     //   3488: ldc2_w 0.5
/*     */     //   3491: ldc2_w 0.5
/*     */     //   3494: ldc2_w 0.5
/*     */     //   3497: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*     */     //   3500: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   3505: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   3510: invokeinterface stream : ()Ljava/util/stream/Stream;
/*     */     //   3515: new net/mcreator/jujutsucraft/procedures/PiercingBloodProcedure$2
/*     */     //   3518: dup
/*     */     //   3519: invokespecial <init> : ()V
/*     */     //   3522: dload #14
/*     */     //   3524: dload #16
/*     */     //   3526: dload #18
/*     */     //   3528: invokevirtual compareDistOf : (DDD)Ljava/util/Comparator;
/*     */     //   3531: invokeinterface sorted : (Ljava/util/Comparator;)Ljava/util/stream/Stream;
/*     */     //   3536: invokeinterface findFirst : ()Ljava/util/Optional;
/*     */     //   3541: aconst_null
/*     */     //   3542: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   3545: checkcast net/minecraft/world/entity/Entity
/*     */     //   3548: invokevirtual m_6084_ : ()Z
/*     */     //   3551: ifeq -> 3557
/*     */     //   3554: iconst_1
/*     */     //   3555: istore #11
/*     */     //   3557: aload_0
/*     */     //   3558: dload #14
/*     */     //   3560: dload #26
/*     */     //   3562: dadd
/*     */     //   3563: dload #16
/*     */     //   3565: dload #18
/*     */     //   3567: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   3570: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
/*     */     //   3575: ifeq -> 3588
/*     */     //   3578: dload #14
/*     */     //   3580: dload #26
/*     */     //   3582: dadd
/*     */     //   3583: dstore #14
/*     */     //   3585: goto -> 3591
/*     */     //   3588: iconst_1
/*     */     //   3589: istore #8
/*     */     //   3591: aload_0
/*     */     //   3592: dload #14
/*     */     //   3594: dload #16
/*     */     //   3596: dload #28
/*     */     //   3598: dadd
/*     */     //   3599: dload #18
/*     */     //   3601: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   3604: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
/*     */     //   3609: ifeq -> 3622
/*     */     //   3612: dload #16
/*     */     //   3614: dload #28
/*     */     //   3616: dadd
/*     */     //   3617: dstore #16
/*     */     //   3619: goto -> 3625
/*     */     //   3622: iconst_1
/*     */     //   3623: istore #8
/*     */     //   3625: aload_0
/*     */     //   3626: dload #14
/*     */     //   3628: dload #16
/*     */     //   3630: dload #18
/*     */     //   3632: dload #30
/*     */     //   3634: dadd
/*     */     //   3635: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   3638: invokeinterface m_46859_ : (Lnet/minecraft/core/BlockPos;)Z
/*     */     //   3643: ifeq -> 3656
/*     */     //   3646: dload #18
/*     */     //   3648: dload #30
/*     */     //   3650: dadd
/*     */     //   3651: dstore #18
/*     */     //   3653: goto -> 3659
/*     */     //   3656: iconst_1
/*     */     //   3657: istore #8
/*     */     //   3659: iload #8
/*     */     //   3661: ifne -> 3669
/*     */     //   3664: iload #11
/*     */     //   3666: ifeq -> 4030
/*     */     //   3669: aload #7
/*     */     //   3671: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3674: ldc_w 'Damage'
/*     */     //   3677: ldc2_w 20.0
/*     */     //   3680: dload #32
/*     */     //   3682: dmul
/*     */     //   3683: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3686: aload #7
/*     */     //   3688: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3691: ldc_w 'Range'
/*     */     //   3694: ldc2_w 2.0
/*     */     //   3697: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3700: aload #7
/*     */     //   3702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3705: ldc_w 'knockback'
/*     */     //   3708: dconst_1
/*     */     //   3709: aload #7
/*     */     //   3711: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3714: ldc 'cnt1'
/*     */     //   3716: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3719: ldc2_w 20.0
/*     */     //   3722: dsub
/*     */     //   3723: ldc2_w 0.05
/*     */     //   3726: dmul
/*     */     //   3727: dsub
/*     */     //   3728: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3731: aload #7
/*     */     //   3733: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3736: ldc_w 'projectile_type'
/*     */     //   3739: dconst_1
/*     */     //   3740: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3743: iload #10
/*     */     //   3745: ifne -> 3762
/*     */     //   3748: aload #7
/*     */     //   3750: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3753: ldc_w 'effect'
/*     */     //   3756: ldc2_w 11.0
/*     */     //   3759: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3762: aload_0
/*     */     //   3763: dload #14
/*     */     //   3765: dload #16
/*     */     //   3767: dload #18
/*     */     //   3769: aload #7
/*     */     //   3771: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   3774: iload #8
/*     */     //   3776: ifeq -> 3822
/*     */     //   3779: aload #7
/*     */     //   3781: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3784: ldc_w 'BlockRange'
/*     */     //   3787: ldc2_w 2.0
/*     */     //   3790: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3793: aload #7
/*     */     //   3795: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3798: ldc_w 'BlockDamage'
/*     */     //   3801: ldc2_w 2.0
/*     */     //   3804: dload #32
/*     */     //   3806: dmul
/*     */     //   3807: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3810: aload_0
/*     */     //   3811: dload #14
/*     */     //   3813: dload #16
/*     */     //   3815: dload #18
/*     */     //   3817: aload #7
/*     */     //   3819: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   3822: aload_0
/*     */     //   3823: instanceof net/minecraft/world/level/Level
/*     */     //   3826: ifeq -> 3929
/*     */     //   3829: aload_0
/*     */     //   3830: checkcast net/minecraft/world/level/Level
/*     */     //   3833: astore #41
/*     */     //   3835: aload #41
/*     */     //   3837: invokevirtual m_5776_ : ()Z
/*     */     //   3840: ifne -> 3889
/*     */     //   3843: aload #41
/*     */     //   3845: aconst_null
/*     */     //   3846: dload #14
/*     */     //   3848: dload #16
/*     */     //   3850: dload #18
/*     */     //   3852: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   3855: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   3858: new net/minecraft/resources/ResourceLocation
/*     */     //   3861: dup
/*     */     //   3862: ldc_w 'block.end_gateway.spawn'
/*     */     //   3865: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   3868: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   3873: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   3876: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   3879: fconst_1
/*     */     //   3880: ldc_w 1.25
/*     */     //   3883: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   3886: goto -> 3929
/*     */     //   3889: aload #41
/*     */     //   3891: dload #14
/*     */     //   3893: dload #16
/*     */     //   3895: dload #18
/*     */     //   3897: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   3900: new net/minecraft/resources/ResourceLocation
/*     */     //   3903: dup
/*     */     //   3904: ldc_w 'block.end_gateway.spawn'
/*     */     //   3907: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   3910: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   3915: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   3918: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   3921: fconst_1
/*     */     //   3922: ldc_w 1.25
/*     */     //   3925: iconst_0
/*     */     //   3926: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   3929: iload #10
/*     */     //   3931: ifeq -> 3982
/*     */     //   3934: aload_0
/*     */     //   3935: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   3938: ifeq -> 3979
/*     */     //   3941: aload_0
/*     */     //   3942: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   3945: astore #41
/*     */     //   3947: aload #41
/*     */     //   3949: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_WATER : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3952: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3955: checkcast net/minecraft/core/particles/SimpleParticleType
/*     */     //   3958: dload #14
/*     */     //   3960: dload #16
/*     */     //   3962: dload #18
/*     */     //   3964: iconst_5
/*     */     //   3965: ldc2_w 0.1
/*     */     //   3968: ldc2_w 0.1
/*     */     //   3971: ldc2_w 0.1
/*     */     //   3974: dconst_1
/*     */     //   3975: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   3978: pop
/*     */     //   3979: goto -> 4036
/*     */     //   3982: aload_0
/*     */     //   3983: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   3986: ifeq -> 4027
/*     */     //   3989: aload_0
/*     */     //   3990: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   3993: astore #41
/*     */     //   3995: aload #41
/*     */     //   3997: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   4000: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   4003: checkcast net/minecraft/core/particles/SimpleParticleType
/*     */     //   4006: dload #14
/*     */     //   4008: dload #16
/*     */     //   4010: dload #18
/*     */     //   4012: iconst_5
/*     */     //   4013: ldc2_w 0.1
/*     */     //   4016: ldc2_w 0.1
/*     */     //   4019: ldc2_w 0.1
/*     */     //   4022: dconst_1
/*     */     //   4023: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   4026: pop
/*     */     //   4027: goto -> 4036
/*     */     //   4030: iinc #40, 1
/*     */     //   4033: goto -> 3191
/*     */     //   4036: aload #7
/*     */     //   4038: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4041: ldc 'x_pos'
/*     */     //   4043: dload #14
/*     */     //   4045: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4048: aload #7
/*     */     //   4050: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4053: ldc 'y_pos'
/*     */     //   4055: dload #16
/*     */     //   4057: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4060: aload #7
/*     */     //   4062: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4065: ldc 'z_pos'
/*     */     //   4067: dload #18
/*     */     //   4069: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4072: aload #7
/*     */     //   4074: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4077: ldc 'cnt3'
/*     */     //   4079: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4082: dstore #14
/*     */     //   4084: aload #7
/*     */     //   4086: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4089: ldc_w 'cnt4'
/*     */     //   4092: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4095: dstore #16
/*     */     //   4097: aload #7
/*     */     //   4099: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4102: ldc_w 'cnt5'
/*     */     //   4105: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4108: dstore #18
/*     */     //   4110: iconst_0
/*     */     //   4111: istore #40
/*     */     //   4113: iload #40
/*     */     //   4115: bipush #40
/*     */     //   4117: if_icmpge -> 4220
/*     */     //   4120: iload #10
/*     */     //   4122: ifeq -> 4171
/*     */     //   4125: aload_0
/*     */     //   4126: dconst_0
/*     */     //   4127: dconst_1
/*     */     //   4128: dconst_0
/*     */     //   4129: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   4132: ldc2_w 5.0
/*     */     //   4135: ldc2_w 10.0
/*     */     //   4138: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   4141: dload #14
/*     */     //   4143: dload #14
/*     */     //   4145: dload #26
/*     */     //   4147: dadd
/*     */     //   4148: dload #16
/*     */     //   4150: dload #16
/*     */     //   4152: dload #28
/*     */     //   4154: dadd
/*     */     //   4155: dload #18
/*     */     //   4157: dload #18
/*     */     //   4159: dload #30
/*     */     //   4161: dadd
/*     */     //   4162: ldc_w 'jujutsucraft:particle_blue'
/*     */     //   4165: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
/*     */     //   4168: goto -> 4214
/*     */     //   4171: aload_0
/*     */     //   4172: dconst_0
/*     */     //   4173: dconst_1
/*     */     //   4174: dconst_0
/*     */     //   4175: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   4178: ldc2_w 5.0
/*     */     //   4181: ldc2_w 10.0
/*     */     //   4184: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
/*     */     //   4187: dload #14
/*     */     //   4189: dload #14
/*     */     //   4191: dload #26
/*     */     //   4193: dadd
/*     */     //   4194: dload #16
/*     */     //   4196: dload #16
/*     */     //   4198: dload #28
/*     */     //   4200: dadd
/*     */     //   4201: dload #18
/*     */     //   4203: dload #18
/*     */     //   4205: dload #30
/*     */     //   4207: dadd
/*     */     //   4208: ldc_w 'jujutsucraft:particle_red'
/*     */     //   4211: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
/*     */     //   4214: iinc #40, 1
/*     */     //   4217: goto -> 4113
/*     */     //   4220: aload #7
/*     */     //   4222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4225: ldc 'cnt1'
/*     */     //   4227: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4230: ldc2_w 40.0
/*     */     //   4233: dcmpl
/*     */     //   4234: ifle -> 4249
/*     */     //   4237: aload #7
/*     */     //   4239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4242: ldc_w 'skill'
/*     */     //   4245: dconst_0
/*     */     //   4246: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4249: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #38	-> 0
/*     */     //   #39	-> 5
/*     */     //   #40	-> 6
/*     */     //   #41	-> 9
/*     */     //   #42	-> 12
/*     */     //   #43	-> 15
/*     */     //   #44	-> 18
/*     */     //   #45	-> 21
/*     */     //   #46	-> 24
/*     */     //   #47	-> 27
/*     */     //   #48	-> 30
/*     */     //   #49	-> 33
/*     */     //   #50	-> 36
/*     */     //   #51	-> 39
/*     */     //   #52	-> 42
/*     */     //   #53	-> 45
/*     */     //   #54	-> 48
/*     */     //   #55	-> 51
/*     */     //   #56	-> 54
/*     */     //   #57	-> 57
/*     */     //   #58	-> 60
/*     */     //   #59	-> 82
/*     */     //   #60	-> 96
/*     */     //   #61	-> 124
/*     */     //   #62	-> 156
/*     */     //   #63	-> 184
/*     */     //   #64	-> 217
/*     */     //   #65	-> 235
/*     */     //   #66	-> 242
/*     */     //   #67	-> 272
/*     */     //   #68	-> 298
/*     */     //   #69	-> 320
/*     */     //   #70	-> 347
/*     */     //   #71	-> 407
/*     */     //   #69	-> 436
/*     */     //   #73	-> 439
/*     */     //   #74	-> 456
/*     */     //   #75	-> 482
/*     */     //   #76	-> 518
/*     */     //   #77	-> 544
/*     */     //   #78	-> 565
/*     */     //   #79	-> 600
/*     */     //   #80	-> 620
/*     */     //   #81	-> 626
/*     */     //   #82	-> 640
/*     */     //   #83	-> 651
/*     */     //   #84	-> 681
/*     */     //   #85	-> 720
/*     */     //   #86	-> 750
/*     */     //   #87	-> 762
/*     */     //   #88	-> 774
/*     */     //   #89	-> 786
/*     */     //   #90	-> 801
/*     */     //   #91	-> 816
/*     */     //   #92	-> 825
/*     */     //   #93	-> 836
/*     */     //   #94	-> 849
/*     */     //   #95	-> 857
/*     */     //   #97	-> 901
/*     */     //   #100	-> 939
/*     */     //   #101	-> 952
/*     */     //   #102	-> 960
/*     */     //   #104	-> 1006
/*     */     //   #107	-> 1046
/*     */     //   #108	-> 1059
/*     */     //   #109	-> 1067
/*     */     //   #111	-> 1111
/*     */     //   #114	-> 1149
/*     */     //   #116	-> 1165
/*     */     //   #117	-> 1178
/*     */     //   #118	-> 1210
/*     */     //   #119	-> 1241
/*     */     //   #120	-> 1248
/*     */     //   #121	-> 1256
/*     */     //   #122	-> 1282
/*     */     //   #124	-> 1294
/*     */     //   #125	-> 1298
/*     */     //   #126	-> 1309
/*     */     //   #127	-> 1324
/*     */     //   #129	-> 1348
/*     */     //   #130	-> 1374
/*     */     //   #131	-> 1400
/*     */     //   #132	-> 1421
/*     */     //   #133	-> 1438
/*     */     //   #137	-> 1441
/*     */     //   #141	-> 1444
/*     */     //   #142	-> 1461
/*     */     //   #143	-> 1474
/*     */     //   #145	-> 1494
/*     */     //   #146	-> 1511
/*     */     //   #147	-> 1524
/*     */     //   #149	-> 1556
/*     */     //   #150	-> 1569
/*     */     //   #152	-> 1598
/*     */     //   #153	-> 1615
/*     */     //   #154	-> 1645
/*     */     //   #155	-> 1657
/*     */     //   #156	-> 1669
/*     */     //   #157	-> 1707
/*     */     //   #158	-> 1745
/*     */     //   #159	-> 1781
/*     */     //   #160	-> 1819
/*     */     //   #163	-> 1831
/*     */     //   #164	-> 1848
/*     */     //   #167	-> 1860
/*     */     //   #168	-> 1874
/*     */     //   #169	-> 1900
/*     */     //   #170	-> 1917
/*     */     //   #171	-> 1930
/*     */     //   #172	-> 1951
/*     */     //   #173	-> 1971
/*     */     //   #174	-> 1988
/*     */     //   #175	-> 2004
/*     */     //   #176	-> 2021
/*     */     //   #177	-> 2045
/*     */     //   #178	-> 2062
/*     */     //   #180	-> 2086
/*     */     //   #182	-> 2094
/*     */     //   #183	-> 2123
/*     */     //   #193	-> 2144
/*     */     //   #194	-> 2161
/*     */     //   #195	-> 2177
/*     */     //   #196	-> 2189
/*     */     //   #197	-> 2203
/*     */     //   #198	-> 2214
/*     */     //   #199	-> 2252
/*     */     //   #200	-> 2299
/*     */     //   #201	-> 2337
/*     */     //   #202	-> 2356
/*     */     //   #203	-> 2375
/*     */     //   #204	-> 2394
/*     */     //   #205	-> 2414
/*     */     //   #206	-> 2435
/*     */     //   #208	-> 2456
/*     */     //   #209	-> 2485
/*     */     //   #210	-> 2520
/*     */     //   #211	-> 2540
/*     */     //   #213	-> 2546
/*     */     //   #214	-> 2575
/*     */     //   #215	-> 2601
/*     */     //   #216	-> 2623
/*     */     //   #217	-> 2637
/*     */     //   #218	-> 2648
/*     */     //   #219	-> 2678
/*     */     //   #220	-> 2717
/*     */     //   #221	-> 2747
/*     */     //   #222	-> 2763
/*     */     //   #223	-> 2784
/*     */     //   #224	-> 2801
/*     */     //   #225	-> 2814
/*     */     //   #226	-> 2822
/*     */     //   #228	-> 2872
/*     */     //   #231	-> 2916
/*     */     //   #232	-> 2929
/*     */     //   #233	-> 2937
/*     */     //   #235	-> 2985
/*     */     //   #238	-> 3027
/*     */     //   #241	-> 3077
/*     */     //   #242	-> 3101
/*     */     //   #243	-> 3113
/*     */     //   #244	-> 3125
/*     */     //   #245	-> 3137
/*     */     //   #246	-> 3154
/*     */     //   #247	-> 3171
/*     */     //   #248	-> 3188
/*     */     //   #249	-> 3198
/*     */     //   #250	-> 3204
/*     */     //   #251	-> 3211
/*     */     //   #252	-> 3216
/*     */     //   #253	-> 3233
/*     */     //   #254	-> 3247
/*     */     //   #255	-> 3278
/*     */     //   #256	-> 3290
/*     */     //   #257	-> 3295
/*     */     //   #259	-> 3309
/*     */     //   #261	-> 3321
/*     */     //   #262	-> 3324
/*     */     //   #263	-> 3327
/*     */     //   #264	-> 3345
/*     */     //   #265	-> 3391
/*     */     //   #269	-> 3449
/*     */     //   #265	-> 3452
/*     */     //   #269	-> 3457
/*     */     //   #273	-> 3528
/*     */     //   #269	-> 3531
/*     */     //   #273	-> 3536
/*     */     //   #274	-> 3554
/*     */     //   #278	-> 3557
/*     */     //   #279	-> 3578
/*     */     //   #281	-> 3588
/*     */     //   #283	-> 3591
/*     */     //   #284	-> 3612
/*     */     //   #286	-> 3622
/*     */     //   #288	-> 3625
/*     */     //   #289	-> 3646
/*     */     //   #291	-> 3656
/*     */     //   #293	-> 3659
/*     */     //   #294	-> 3669
/*     */     //   #295	-> 3686
/*     */     //   #296	-> 3700
/*     */     //   #297	-> 3731
/*     */     //   #298	-> 3743
/*     */     //   #299	-> 3748
/*     */     //   #301	-> 3762
/*     */     //   #302	-> 3774
/*     */     //   #303	-> 3779
/*     */     //   #304	-> 3793
/*     */     //   #305	-> 3810
/*     */     //   #307	-> 3822
/*     */     //   #308	-> 3835
/*     */     //   #309	-> 3843
/*     */     //   #311	-> 3889
/*     */     //   #314	-> 3929
/*     */     //   #315	-> 3934
/*     */     //   #316	-> 3947
/*     */     //   #318	-> 3982
/*     */     //   #319	-> 3995
/*     */     //   #321	-> 4027
/*     */     //   #248	-> 4030
/*     */     //   #324	-> 4036
/*     */     //   #325	-> 4048
/*     */     //   #326	-> 4060
/*     */     //   #327	-> 4072
/*     */     //   #328	-> 4084
/*     */     //   #329	-> 4097
/*     */     //   #330	-> 4110
/*     */     //   #331	-> 4120
/*     */     //   #332	-> 4125
/*     */     //   #334	-> 4171
/*     */     //   #330	-> 4214
/*     */     //   #337	-> 4220
/*     */     //   #338	-> 4237
/*     */     //   #341	-> 4249
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   257	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   287	33	41	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   335	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   362	8	42	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   389	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   422	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   471	47	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   533	32	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   580	40	40	_livingEntity19	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   816	9	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   849	90	40	_level	Lnet/minecraft/world/level/Level;
/*     */     //   952	94	40	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1059	90	40	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1324	24	45	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
/*     */     //   1298	50	44	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   1413	25	44	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1241	200	43	entityiterator	Lnet/minecraft/world/entity/Entity;
/*     */     //   1178	266	40	_center	Lnet/minecraft/world/phys/Vec3;
/*     */     //   1210	234	41	_entfound	Ljava/util/List;
/*     */     //   1474	20	40	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1524	29	40	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1569	29	40	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1630	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1684	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1722	8	42	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1760	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1796	8	44	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1943	25	40	_level	Lnet/minecraft/world/level/Level;
/*     */     //   2123	21	40	_setval	D
/*     */     //   2500	40	40	_livingEntity115	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2590	33	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2776	25	40	_level	Lnet/minecraft/world/level/Level;
/*     */     //   2814	102	40	_level	Lnet/minecraft/world/level/Level;
/*     */     //   2929	98	40	_level	Lnet/minecraft/world/level/Level;
/*     */     //   3835	94	41	_level	Lnet/minecraft/world/level/Level;
/*     */     //   3947	32	41	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   3995	32	41	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   3191	845	40	index0	I
/*     */     //   4113	107	40	index1	I
/*     */     //   0	4250	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	4250	1	x	D
/*     */     //   0	4250	3	y	D
/*     */     //   0	4250	5	z	D
/*     */     //   0	4250	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   9	4241	8	logic_a	Z
/*     */     //   12	4238	9	logic_attack	Z
/*     */     //   15	4235	10	water	Z
/*     */     //   18	4232	11	logic_b	Z
/*     */     //   21	4229	12	dis	D
/*     */     //   24	4226	14	x_pos	D
/*     */     //   27	4223	16	y_pos	D
/*     */     //   30	4220	18	z_pos	D
/*     */     //   33	4217	20	yaw	D
/*     */     //   36	4214	22	picth	D
/*     */     //   39	4211	24	power	D
/*     */     //   42	4208	26	x_power	D
/*     */     //   45	4205	28	y_power	D
/*     */     //   48	4202	30	z_power	D
/*     */     //   51	4199	32	CNT6	D
/*     */     //   54	4196	34	distance	D
/*     */     //   57	4193	36	pitch	D
/*     */     //   60	4190	38	range	D
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   1210	234	41	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PiercingBloodProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */