/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.Comparator;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.item.ItemEntity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class SixEyesOnEffectActiveTickProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload #7
/*     */     //   2: ifnonnull -> 6
/*     */     //   5: return
/*     */     //   6: ldc ''
/*     */     //   8: astore #8
/*     */     //   10: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   13: astore #9
/*     */     //   15: iconst_0
/*     */     //   16: istore #10
/*     */     //   18: iconst_0
/*     */     //   19: istore #11
/*     */     //   21: dconst_0
/*     */     //   22: dstore #12
/*     */     //   24: dconst_0
/*     */     //   25: dstore #14
/*     */     //   27: dconst_0
/*     */     //   28: dstore #16
/*     */     //   30: dconst_0
/*     */     //   31: dstore #18
/*     */     //   33: dconst_0
/*     */     //   34: dstore #20
/*     */     //   36: dconst_0
/*     */     //   37: dstore #22
/*     */     //   39: dconst_0
/*     */     //   40: dstore #24
/*     */     //   42: dconst_0
/*     */     //   43: dstore #26
/*     */     //   45: dconst_0
/*     */     //   46: dstore #28
/*     */     //   48: dconst_0
/*     */     //   49: dstore #30
/*     */     //   51: dconst_0
/*     */     //   52: dstore #32
/*     */     //   54: dconst_0
/*     */     //   55: dstore #34
/*     */     //   57: aload #7
/*     */     //   59: invokevirtual m_6084_ : ()Z
/*     */     //   62: ifeq -> 2958
/*     */     //   65: aload #7
/*     */     //   67: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   70: ifeq -> 113
/*     */     //   73: aload #7
/*     */     //   75: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   78: astore #36
/*     */     //   80: aload #36
/*     */     //   82: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   85: invokevirtual m_5776_ : ()Z
/*     */     //   88: ifne -> 113
/*     */     //   91: aload #36
/*     */     //   93: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   96: dup
/*     */     //   97: getstatic net/minecraft/world/effect/MobEffects.f_19611_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   100: sipush #219
/*     */     //   103: iconst_0
/*     */     //   104: iconst_0
/*     */     //   105: iconst_0
/*     */     //   106: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   109: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   112: pop
/*     */     //   113: aload #7
/*     */     //   115: instanceof net/minecraft/world/entity/player/Player
/*     */     //   118: ifeq -> 2958
/*     */     //   121: aload #7
/*     */     //   123: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   126: ifeq -> 147
/*     */     //   129: aload #7
/*     */     //   131: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   134: astore #36
/*     */     //   136: aload #36
/*     */     //   138: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   141: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   144: goto -> 150
/*     */     //   147: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   150: new net/minecraft/resources/ResourceLocation
/*     */     //   153: dup
/*     */     //   154: ldc 'forge:blindfold'
/*     */     //   156: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   159: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   162: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   165: ifne -> 2881
/*     */     //   168: invokestatic random : ()D
/*     */     //   171: ldc2_w 0.25
/*     */     //   174: dcmpg
/*     */     //   175: ifge -> 1353
/*     */     //   178: new net/minecraft/world/phys/Vec3
/*     */     //   181: dup
/*     */     //   182: dload_1
/*     */     //   183: dload_3
/*     */     //   184: dload #5
/*     */     //   186: invokespecial <init> : (DDD)V
/*     */     //   189: astore #37
/*     */     //   191: aload_0
/*     */     //   192: ldc net/minecraft/world/entity/Entity
/*     */     //   194: new net/minecraft/world/phys/AABB
/*     */     //   197: dup
/*     */     //   198: aload #37
/*     */     //   200: aload #37
/*     */     //   202: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   205: ldc2_w 16.0
/*     */     //   208: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*     */     //   211: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   216: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   221: astore #38
/*     */     //   223: aload #38
/*     */     //   225: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   230: astore #39
/*     */     //   232: aload #39
/*     */     //   234: invokeinterface hasNext : ()Z
/*     */     //   239: ifeq -> 1350
/*     */     //   242: aload #39
/*     */     //   244: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   249: checkcast net/minecraft/world/entity/Entity
/*     */     //   252: astore #40
/*     */     //   254: aload #7
/*     */     //   256: aload #40
/*     */     //   258: if_acmpeq -> 1347
/*     */     //   261: dconst_0
/*     */     //   262: dstore #22
/*     */     //   264: dconst_1
/*     */     //   265: dstore #28
/*     */     //   267: aload #40
/*     */     //   269: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   272: ifeq -> 339
/*     */     //   275: aload #40
/*     */     //   277: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   280: astore #42
/*     */     //   282: aload #42
/*     */     //   284: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   287: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   290: ifeq -> 339
/*     */     //   293: aload #40
/*     */     //   295: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   298: ifeq -> 333
/*     */     //   301: aload #40
/*     */     //   303: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   306: astore #41
/*     */     //   308: aload #41
/*     */     //   310: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   313: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   316: ifeq -> 333
/*     */     //   319: aload #41
/*     */     //   321: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   324: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   327: invokevirtual m_19564_ : ()I
/*     */     //   330: goto -> 334
/*     */     //   333: iconst_0
/*     */     //   334: iconst_1
/*     */     //   335: iadd
/*     */     //   336: goto -> 340
/*     */     //   339: iconst_0
/*     */     //   340: i2d
/*     */     //   341: dstore #20
/*     */     //   343: aload #40
/*     */     //   345: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   348: aconst_null
/*     */     //   349: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   352: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   355: dup
/*     */     //   356: invokespecial <init> : ()V
/*     */     //   359: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   362: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   365: getfield PlayerCurseTechnique : D
/*     */     //   368: dstore #30
/*     */     //   370: aload #40
/*     */     //   372: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   375: aconst_null
/*     */     //   376: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   379: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   382: dup
/*     */     //   383: invokespecial <init> : ()V
/*     */     //   386: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   389: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   392: getfield PlayerCurseTechnique2 : D
/*     */     //   395: dstore #32
/*     */     //   397: aload #40
/*     */     //   399: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   402: ifeq -> 442
/*     */     //   405: aload #40
/*     */     //   407: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   410: astore #41
/*     */     //   412: aload #41
/*     */     //   414: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   417: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   420: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   423: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   426: ifeq -> 442
/*     */     //   429: ldc2_w 2.0
/*     */     //   432: dstore #22
/*     */     //   434: ldc2_w 4.0
/*     */     //   437: dstore #28
/*     */     //   439: goto -> 855
/*     */     //   442: aload #40
/*     */     //   444: instanceof net/minecraft/world/entity/player/Player
/*     */     //   447: ifeq -> 483
/*     */     //   450: aload #40
/*     */     //   452: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   455: aconst_null
/*     */     //   456: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   459: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   462: dup
/*     */     //   463: invokespecial <init> : ()V
/*     */     //   466: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   469: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   472: getfield PlayerCursePower : D
/*     */     //   475: dconst_0
/*     */     //   476: dcmpl
/*     */     //   477: ifne -> 509
/*     */     //   480: goto -> 561
/*     */     //   483: aload #40
/*     */     //   485: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*     */     //   488: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   491: new net/minecraft/resources/ResourceLocation
/*     */     //   494: dup
/*     */     //   495: ldc 'forge:no_curse_power'
/*     */     //   497: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   500: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   503: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   506: ifne -> 561
/*     */     //   509: aload #40
/*     */     //   511: instanceof net/minecraft/world/entity/item/ItemEntity
/*     */     //   514: ifeq -> 572
/*     */     //   517: aload #40
/*     */     //   519: instanceof net/minecraft/world/entity/item/ItemEntity
/*     */     //   522: ifeq -> 540
/*     */     //   525: aload #40
/*     */     //   527: checkcast net/minecraft/world/entity/item/ItemEntity
/*     */     //   530: astore #42
/*     */     //   532: aload #42
/*     */     //   534: invokevirtual m_32055_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   537: goto -> 543
/*     */     //   540: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   543: new net/minecraft/resources/ResourceLocation
/*     */     //   546: dup
/*     */     //   547: ldc 'forge:cursed_tool'
/*     */     //   549: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   552: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   555: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   558: ifne -> 572
/*     */     //   561: ldc2_w -1.0
/*     */     //   564: dstore #22
/*     */     //   566: dconst_0
/*     */     //   567: dstore #28
/*     */     //   569: goto -> 855
/*     */     //   572: aload #40
/*     */     //   574: instanceof net/minecraft/world/entity/player/Player
/*     */     //   577: ifeq -> 601
/*     */     //   580: dload #30
/*     */     //   582: ldc2_w 5.0
/*     */     //   585: dcmpl
/*     */     //   586: ifeq -> 633
/*     */     //   589: dload #32
/*     */     //   591: ldc2_w 5.0
/*     */     //   594: dcmpl
/*     */     //   595: ifne -> 644
/*     */     //   598: goto -> 633
/*     */     //   601: aload #40
/*     */     //   603: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaEntity
/*     */     //   606: ifne -> 633
/*     */     //   609: aload #40
/*     */     //   611: instanceof net/mcreator/jujutsucraft/entity/RikaEntity
/*     */     //   614: ifne -> 633
/*     */     //   617: aload #40
/*     */     //   619: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaCullingGameEntity
/*     */     //   622: ifne -> 633
/*     */     //   625: aload #40
/*     */     //   627: instanceof net/mcreator/jujutsucraft/entity/Rika2Entity
/*     */     //   630: ifeq -> 644
/*     */     //   633: dconst_1
/*     */     //   634: dstore #22
/*     */     //   636: ldc2_w 2.0
/*     */     //   639: dstore #28
/*     */     //   641: goto -> 855
/*     */     //   644: aload #40
/*     */     //   646: instanceof net/minecraft/world/entity/player/Player
/*     */     //   649: ifeq -> 673
/*     */     //   652: dload #30
/*     */     //   654: ldc2_w 7.0
/*     */     //   657: dcmpl
/*     */     //   658: ifeq -> 697
/*     */     //   661: dload #32
/*     */     //   663: ldc2_w 7.0
/*     */     //   666: dcmpl
/*     */     //   667: ifne -> 705
/*     */     //   670: goto -> 697
/*     */     //   673: aload #40
/*     */     //   675: instanceof net/mcreator/jujutsucraft/entity/KashimoHajimeEntity
/*     */     //   678: ifne -> 697
/*     */     //   681: aload #40
/*     */     //   683: instanceof net/mcreator/jujutsucraft/entity/NueEntity
/*     */     //   686: ifne -> 697
/*     */     //   689: aload #40
/*     */     //   691: instanceof net/mcreator/jujutsucraft/entity/MergedBeastAgitoEntity
/*     */     //   694: ifeq -> 705
/*     */     //   697: ldc2_w 3.0
/*     */     //   700: dstore #22
/*     */     //   702: goto -> 855
/*     */     //   705: aload #40
/*     */     //   707: instanceof net/minecraft/world/entity/player/Player
/*     */     //   710: ifeq -> 770
/*     */     //   713: dload #30
/*     */     //   715: ldc2_w 4.0
/*     */     //   718: dcmpl
/*     */     //   719: ifeq -> 818
/*     */     //   722: dload #32
/*     */     //   724: ldc2_w 4.0
/*     */     //   727: dcmpl
/*     */     //   728: ifeq -> 818
/*     */     //   731: dload #30
/*     */     //   733: ldc2_w 15.0
/*     */     //   736: dcmpl
/*     */     //   737: ifeq -> 818
/*     */     //   740: dload #32
/*     */     //   742: ldc2_w 15.0
/*     */     //   745: dcmpl
/*     */     //   746: ifeq -> 818
/*     */     //   749: dload #30
/*     */     //   751: ldc2_w 43.0
/*     */     //   754: dcmpl
/*     */     //   755: ifeq -> 818
/*     */     //   758: dload #32
/*     */     //   760: ldc2_w 43.0
/*     */     //   763: dcmpl
/*     */     //   764: ifne -> 826
/*     */     //   767: goto -> 818
/*     */     //   770: aload #40
/*     */     //   772: instanceof net/mcreator/jujutsucraft/entity/RozetsuEntity
/*     */     //   775: ifne -> 818
/*     */     //   778: aload #40
/*     */     //   780: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiEntity
/*     */     //   783: ifne -> 818
/*     */     //   786: aload #40
/*     */     //   788: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiVessel2Entity
/*     */     //   791: ifne -> 818
/*     */     //   794: aload #40
/*     */     //   796: instanceof net/mcreator/jujutsucraft/entity/RozetsuShikigamiVesselEntity
/*     */     //   799: ifne -> 818
/*     */     //   802: aload #40
/*     */     //   804: instanceof net/mcreator/jujutsucraft/entity/JogoEntity
/*     */     //   807: ifne -> 818
/*     */     //   810: aload #40
/*     */     //   812: instanceof net/mcreator/jujutsucraft/entity/MahitoEntity
/*     */     //   815: ifeq -> 826
/*     */     //   818: ldc2_w 5.0
/*     */     //   821: dstore #22
/*     */     //   823: goto -> 855
/*     */     //   826: aload #40
/*     */     //   828: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade01Entity
/*     */     //   831: ifeq -> 842
/*     */     //   834: ldc2_w 2.0
/*     */     //   837: dstore #22
/*     */     //   839: goto -> 855
/*     */     //   842: aload #40
/*     */     //   844: instanceof net/mcreator/jujutsucraft/entity/RoundDeerEntity
/*     */     //   847: ifeq -> 855
/*     */     //   850: ldc2_w 4.0
/*     */     //   853: dstore #22
/*     */     //   855: dload #28
/*     */     //   857: dconst_0
/*     */     //   858: dcmpl
/*     */     //   859: ifle -> 1347
/*     */     //   862: dload #20
/*     */     //   864: ldc2_w 16.0
/*     */     //   867: ddiv
/*     */     //   868: invokestatic round : (D)J
/*     */     //   871: lconst_1
/*     */     //   872: invokestatic max : (JJ)J
/*     */     //   875: l2d
/*     */     //   876: dload #28
/*     */     //   878: dmul
/*     */     //   879: dstore #24
/*     */     //   881: aload #40
/*     */     //   883: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   886: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   889: astore #9
/*     */     //   891: iconst_0
/*     */     //   892: istore #41
/*     */     //   894: iload #41
/*     */     //   896: dload #24
/*     */     //   898: dconst_1
/*     */     //   899: invokestatic max : (DD)D
/*     */     //   902: d2i
/*     */     //   903: if_icmpge -> 1347
/*     */     //   906: aload #40
/*     */     //   908: invokevirtual m_20185_ : ()D
/*     */     //   911: aload #40
/*     */     //   913: invokevirtual m_20205_ : ()F
/*     */     //   916: f2d
/*     */     //   917: invokestatic random : ()D
/*     */     //   920: ldc2_w 0.5
/*     */     //   923: dsub
/*     */     //   924: dmul
/*     */     //   925: dadd
/*     */     //   926: dstore #12
/*     */     //   928: aload #40
/*     */     //   930: invokevirtual m_20186_ : ()D
/*     */     //   933: aload #40
/*     */     //   935: invokevirtual m_20206_ : ()F
/*     */     //   938: f2d
/*     */     //   939: invokestatic random : ()D
/*     */     //   942: dmul
/*     */     //   943: dadd
/*     */     //   944: dstore #14
/*     */     //   946: aload #40
/*     */     //   948: invokevirtual m_20189_ : ()D
/*     */     //   951: aload #40
/*     */     //   953: invokevirtual m_20205_ : ()F
/*     */     //   956: f2d
/*     */     //   957: invokestatic random : ()D
/*     */     //   960: ldc2_w 0.5
/*     */     //   963: dsub
/*     */     //   964: dmul
/*     */     //   965: dadd
/*     */     //   966: dstore #16
/*     */     //   968: dload #20
/*     */     //   970: ldc2_w 64.0
/*     */     //   973: ddiv
/*     */     //   974: dload #28
/*     */     //   976: dmul
/*     */     //   977: invokestatic random : ()D
/*     */     //   980: dmul
/*     */     //   981: dstore #26
/*     */     //   983: dload #22
/*     */     //   985: dconst_1
/*     */     //   986: dcmpl
/*     */     //   987: ifne -> 998
/*     */     //   990: ldc_w 'jujutsucraft:particle_curse_power_red'
/*     */     //   993: astore #8
/*     */     //   995: goto -> 1109
/*     */     //   998: dload #22
/*     */     //   1000: ldc2_w 2.0
/*     */     //   1003: dcmpl
/*     */     //   1004: ifne -> 1015
/*     */     //   1007: ldc_w 'jujutsucraft:particle_curse_power_orange'
/*     */     //   1010: astore #8
/*     */     //   1012: goto -> 1109
/*     */     //   1015: dload #22
/*     */     //   1017: ldc2_w 3.0
/*     */     //   1020: dcmpl
/*     */     //   1021: ifne -> 1070
/*     */     //   1024: ldc_w 'jujutsucraft:particle_thunder_blue'
/*     */     //   1027: astore #8
/*     */     //   1029: aload #40
/*     */     //   1031: instanceof net/mcreator/jujutsucraft/entity/MergedBeastAgitoEntity
/*     */     //   1034: ifeq -> 1109
/*     */     //   1037: invokestatic random : ()D
/*     */     //   1040: ldc2_w 0.2
/*     */     //   1043: dcmpg
/*     */     //   1044: ifge -> 1052
/*     */     //   1047: ldc_w 'jujutsucraft:particle_curse_power_blue'
/*     */     //   1050: astore #8
/*     */     //   1052: invokestatic random : ()D
/*     */     //   1055: ldc2_w 0.2
/*     */     //   1058: dcmpg
/*     */     //   1059: ifge -> 1109
/*     */     //   1062: ldc_w 'minecraft:happy_villager'
/*     */     //   1065: astore #8
/*     */     //   1067: goto -> 1109
/*     */     //   1070: dload #22
/*     */     //   1072: ldc2_w 4.0
/*     */     //   1075: dcmpl
/*     */     //   1076: ifne -> 1087
/*     */     //   1079: ldc_w 'minecraft:happy_villager'
/*     */     //   1082: astore #8
/*     */     //   1084: goto -> 1109
/*     */     //   1087: dload #22
/*     */     //   1089: ldc2_w 5.0
/*     */     //   1092: dcmpl
/*     */     //   1093: ifne -> 1104
/*     */     //   1096: ldc_w 'jujutsucraft:particle_curse_power_purple'
/*     */     //   1099: astore #8
/*     */     //   1101: goto -> 1109
/*     */     //   1104: ldc_w 'jujutsucraft:particle_curse_power_blue'
/*     */     //   1107: astore #8
/*     */     //   1109: aload #9
/*     */     //   1111: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1114: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_FINGER : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1117: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1120: if_acmpne -> 1138
/*     */     //   1123: invokestatic random : ()D
/*     */     //   1126: ldc2_w 0.1
/*     */     //   1129: dcmpg
/*     */     //   1130: ifge -> 1138
/*     */     //   1133: ldc_w 'jujutsucraft:particle_curse_power_orange'
/*     */     //   1136: astore #8
/*     */     //   1138: aload #40
/*     */     //   1140: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*     */     //   1143: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   1146: new net/minecraft/resources/ResourceLocation
/*     */     //   1149: dup
/*     */     //   1150: ldc_w 'jujutsucraft:death_painting'
/*     */     //   1153: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1156: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   1159: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   1162: ifeq -> 1180
/*     */     //   1165: invokestatic random : ()D
/*     */     //   1168: ldc2_w 0.1
/*     */     //   1171: dcmpg
/*     */     //   1172: ifge -> 1180
/*     */     //   1175: ldc_w 'jujutsucraft:particle_blood_red'
/*     */     //   1178: astore #8
/*     */     //   1180: aload #40
/*     */     //   1182: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*     */     //   1185: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   1188: new net/minecraft/resources/ResourceLocation
/*     */     //   1191: dup
/*     */     //   1192: ldc_w 'jujutsucraft:ten_shadows_technique'
/*     */     //   1195: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1198: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   1201: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   1204: ifeq -> 1222
/*     */     //   1207: invokestatic random : ()D
/*     */     //   1210: ldc2_w 0.1
/*     */     //   1213: dcmpg
/*     */     //   1214: ifge -> 1222
/*     */     //   1217: ldc_w 'minecraft:squid_ink'
/*     */     //   1220: astore #8
/*     */     //   1222: aload #7
/*     */     //   1224: astore #42
/*     */     //   1226: aload #42
/*     */     //   1228: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1231: invokevirtual m_5776_ : ()Z
/*     */     //   1234: ifne -> 1341
/*     */     //   1237: aload #42
/*     */     //   1239: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   1242: ifnull -> 1341
/*     */     //   1245: aload #42
/*     */     //   1247: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   1250: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*     */     //   1253: new net/minecraft/commands/CommandSourceStack
/*     */     //   1256: dup
/*     */     //   1257: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*     */     //   1260: aload #42
/*     */     //   1262: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1265: aload #42
/*     */     //   1267: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*     */     //   1270: aload #42
/*     */     //   1272: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1275: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1278: ifeq -> 1292
/*     */     //   1281: aload #42
/*     */     //   1283: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1286: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1289: goto -> 1293
/*     */     //   1292: aconst_null
/*     */     //   1293: iconst_4
/*     */     //   1294: aload #42
/*     */     //   1296: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   1299: invokeinterface getString : ()Ljava/lang/String;
/*     */     //   1304: aload #42
/*     */     //   1306: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   1309: aload #42
/*     */     //   1311: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1314: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   1317: aload #42
/*     */     //   1319: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1322: aload #8
/*     */     //   1324: dload #12
/*     */     //   1326: dload #14
/*     */     //   1328: dload #16
/*     */     //   1330: dload #26
/*     */     //   1332: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;DDDD)Ljava/lang/String;
/*     */     //   1337: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*     */     //   1340: pop
/*     */     //   1341: iinc #41, 1
/*     */     //   1344: goto -> 894
/*     */     //   1347: goto -> 232
/*     */     //   1350: goto -> 2958
/*     */     //   1353: iconst_0
/*     */     //   1354: istore #37
/*     */     //   1356: iload #37
/*     */     //   1358: bipush #8
/*     */     //   1360: if_icmpge -> 2489
/*     */     //   1363: dload #18
/*     */     //   1365: ldc2_w 2.0
/*     */     //   1368: dadd
/*     */     //   1369: dstore #18
/*     */     //   1371: aload #7
/*     */     //   1373: invokevirtual m_20185_ : ()D
/*     */     //   1376: aload #7
/*     */     //   1378: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1381: getfield f_82479_ : D
/*     */     //   1384: dload #18
/*     */     //   1386: dmul
/*     */     //   1387: dadd
/*     */     //   1388: dstore #12
/*     */     //   1390: aload #7
/*     */     //   1392: invokevirtual m_20186_ : ()D
/*     */     //   1395: aload #7
/*     */     //   1397: invokevirtual m_20206_ : ()F
/*     */     //   1400: f2d
/*     */     //   1401: ldc2_w 0.9
/*     */     //   1404: dmul
/*     */     //   1405: dadd
/*     */     //   1406: aload #7
/*     */     //   1408: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1411: getfield f_82480_ : D
/*     */     //   1414: dload #18
/*     */     //   1416: dmul
/*     */     //   1417: dadd
/*     */     //   1418: dstore #14
/*     */     //   1420: aload #7
/*     */     //   1422: invokevirtual m_20189_ : ()D
/*     */     //   1425: aload #7
/*     */     //   1427: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1430: getfield f_82481_ : D
/*     */     //   1433: dload #18
/*     */     //   1435: dmul
/*     */     //   1436: dadd
/*     */     //   1437: dstore #16
/*     */     //   1439: iconst_0
/*     */     //   1440: istore #10
/*     */     //   1442: new net/minecraft/world/phys/Vec3
/*     */     //   1445: dup
/*     */     //   1446: dload #12
/*     */     //   1448: dload #14
/*     */     //   1450: dload #16
/*     */     //   1452: invokespecial <init> : (DDD)V
/*     */     //   1455: astore #38
/*     */     //   1457: aload_0
/*     */     //   1458: ldc net/minecraft/world/entity/Entity
/*     */     //   1460: new net/minecraft/world/phys/AABB
/*     */     //   1463: dup
/*     */     //   1464: aload #38
/*     */     //   1466: aload #38
/*     */     //   1468: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   1471: ldc2_w 2.0
/*     */     //   1474: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*     */     //   1477: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   1482: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   1487: astore #39
/*     */     //   1489: aload #39
/*     */     //   1491: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   1496: astore #40
/*     */     //   1498: aload #40
/*     */     //   1500: invokeinterface hasNext : ()Z
/*     */     //   1505: ifeq -> 2475
/*     */     //   1508: aload #40
/*     */     //   1510: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   1515: checkcast net/minecraft/world/entity/Entity
/*     */     //   1518: astore #41
/*     */     //   1520: aload #41
/*     */     //   1522: aload #7
/*     */     //   1524: if_acmpeq -> 2472
/*     */     //   1527: aload #41
/*     */     //   1529: aload_0
/*     */     //   1530: ldc net/minecraft/world/entity/LivingEntity
/*     */     //   1532: new net/minecraft/world/phys/Vec3
/*     */     //   1535: dup
/*     */     //   1536: dload #12
/*     */     //   1538: dload #14
/*     */     //   1540: dload #16
/*     */     //   1542: invokespecial <init> : (DDD)V
/*     */     //   1545: ldc2_w 4.0
/*     */     //   1548: ldc2_w 4.0
/*     */     //   1551: ldc2_w 4.0
/*     */     //   1554: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*     */     //   1557: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   1562: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   1567: invokeinterface stream : ()Ljava/util/stream/Stream;
/*     */     //   1572: new net/mcreator/jujutsucraft/procedures/SixEyesOnEffectActiveTickProcedure$1
/*     */     //   1575: dup
/*     */     //   1576: invokespecial <init> : ()V
/*     */     //   1579: dload #12
/*     */     //   1581: dload #14
/*     */     //   1583: dload #16
/*     */     //   1585: invokevirtual compareDistOf : (DDD)Ljava/util/Comparator;
/*     */     //   1588: invokeinterface sorted : (Ljava/util/Comparator;)Ljava/util/stream/Stream;
/*     */     //   1593: invokeinterface findFirst : ()Ljava/util/Optional;
/*     */     //   1598: aconst_null
/*     */     //   1599: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   1602: checkcast net/minecraft/world/entity/Entity
/*     */     //   1605: if_acmpeq -> 1689
/*     */     //   1608: aload #41
/*     */     //   1610: aload_0
/*     */     //   1611: ldc net/minecraft/world/entity/item/ItemEntity
/*     */     //   1613: new net/minecraft/world/phys/Vec3
/*     */     //   1616: dup
/*     */     //   1617: dload #12
/*     */     //   1619: dload #14
/*     */     //   1621: dload #16
/*     */     //   1623: invokespecial <init> : (DDD)V
/*     */     //   1626: ldc2_w 4.0
/*     */     //   1629: ldc2_w 4.0
/*     */     //   1632: ldc2_w 4.0
/*     */     //   1635: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*     */     //   1638: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   1643: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   1648: invokeinterface stream : ()Ljava/util/stream/Stream;
/*     */     //   1653: new net/mcreator/jujutsucraft/procedures/SixEyesOnEffectActiveTickProcedure$2
/*     */     //   1656: dup
/*     */     //   1657: invokespecial <init> : ()V
/*     */     //   1660: dload #12
/*     */     //   1662: dload #14
/*     */     //   1664: dload #16
/*     */     //   1666: invokevirtual compareDistOf : (DDD)Ljava/util/Comparator;
/*     */     //   1669: invokeinterface sorted : (Ljava/util/Comparator;)Ljava/util/stream/Stream;
/*     */     //   1674: invokeinterface findFirst : ()Ljava/util/Optional;
/*     */     //   1679: aconst_null
/*     */     //   1680: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   1683: checkcast net/minecraft/world/entity/Entity
/*     */     //   1686: if_acmpne -> 2472
/*     */     //   1689: iconst_1
/*     */     //   1690: istore #10
/*     */     //   1692: aload #7
/*     */     //   1694: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1697: ldc_w 'flag_sixEyes'
/*     */     //   1700: iconst_1
/*     */     //   1701: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1704: aload #7
/*     */     //   1706: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1709: ldc_w 'DataNameOld'
/*     */     //   1712: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1715: aload #41
/*     */     //   1717: invokevirtual m_20149_ : ()Ljava/lang/String;
/*     */     //   1720: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1723: ifne -> 1754
/*     */     //   1726: aload #7
/*     */     //   1728: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1731: ldc_w 'DataNameOld'
/*     */     //   1734: aload #41
/*     */     //   1736: invokevirtual m_20149_ : ()Ljava/lang/String;
/*     */     //   1739: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   1742: aload #7
/*     */     //   1744: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1747: ldc_w 'cnt_sixEyes'
/*     */     //   1750: dconst_0
/*     */     //   1751: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1754: aload #7
/*     */     //   1756: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1759: ldc_w 'DataSixEyes1'
/*     */     //   1762: aload #41
/*     */     //   1764: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   1767: invokeinterface getString : ()Ljava/lang/String;
/*     */     //   1772: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   1775: aload #7
/*     */     //   1777: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1780: ldc_w 'DataSixEyes2'
/*     */     //   1783: aload #41
/*     */     //   1785: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1788: ifeq -> 1857
/*     */     //   1791: aload #41
/*     */     //   1793: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1796: ifeq -> 1814
/*     */     //   1799: aload #41
/*     */     //   1801: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1804: astore #43
/*     */     //   1806: aload #43
/*     */     //   1808: invokevirtual m_21223_ : ()F
/*     */     //   1811: goto -> 1817
/*     */     //   1814: ldc_w -1.0
/*     */     //   1817: invokestatic round : (F)I
/*     */     //   1820: aload #41
/*     */     //   1822: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1825: ifeq -> 1843
/*     */     //   1828: aload #41
/*     */     //   1830: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1833: astore #42
/*     */     //   1835: aload #42
/*     */     //   1837: invokevirtual m_21233_ : ()F
/*     */     //   1840: goto -> 1846
/*     */     //   1843: ldc_w -1.0
/*     */     //   1846: invokestatic round : (F)I
/*     */     //   1849: <illegal opcode> makeConcatWithConstants : (II)Ljava/lang/String;
/*     */     //   1854: goto -> 1859
/*     */     //   1857: ldc ''
/*     */     //   1859: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   1862: aload #7
/*     */     //   1864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1867: ldc_w 'DataSixEyes4'
/*     */     //   1870: aload #41
/*     */     //   1872: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1875: ifeq -> 1893
/*     */     //   1878: aload #41
/*     */     //   1880: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1883: astore #43
/*     */     //   1885: aload #43
/*     */     //   1887: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1890: goto -> 1896
/*     */     //   1893: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1896: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1899: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1902: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1905: if_acmpne -> 1913
/*     */     //   1908: ldc ''
/*     */     //   1910: goto -> 1952
/*     */     //   1913: aload #41
/*     */     //   1915: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1918: ifeq -> 1936
/*     */     //   1921: aload #41
/*     */     //   1923: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1926: astore #42
/*     */     //   1928: aload #42
/*     */     //   1930: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1933: goto -> 1939
/*     */     //   1936: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1939: invokevirtual m_41611_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   1942: invokeinterface getString : ()Ljava/lang/String;
/*     */     //   1947: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1952: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   1955: aload #7
/*     */     //   1957: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1960: ldc_w 'DataSixEyes5'
/*     */     //   1963: aload #41
/*     */     //   1965: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1968: ifeq -> 1986
/*     */     //   1971: aload #41
/*     */     //   1973: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1976: astore #43
/*     */     //   1978: aload #43
/*     */     //   1980: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1983: goto -> 1989
/*     */     //   1986: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1989: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1992: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1995: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1998: if_acmpne -> 2006
/*     */     //   2001: ldc ''
/*     */     //   2003: goto -> 2045
/*     */     //   2006: aload #41
/*     */     //   2008: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2011: ifeq -> 2029
/*     */     //   2014: aload #41
/*     */     //   2016: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2019: astore #42
/*     */     //   2021: aload #42
/*     */     //   2023: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   2026: goto -> 2032
/*     */     //   2029: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   2032: invokevirtual m_41611_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   2035: invokeinterface getString : ()Ljava/lang/String;
/*     */     //   2040: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2045: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2048: dconst_0
/*     */     //   2049: dstore #24
/*     */     //   2051: iconst_0
/*     */     //   2052: istore #42
/*     */     //   2054: iload #42
/*     */     //   2056: iconst_4
/*     */     //   2057: if_icmpge -> 2209
/*     */     //   2060: aload #7
/*     */     //   2062: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2065: dload #24
/*     */     //   2067: ldc2_w 6.0
/*     */     //   2070: dadd
/*     */     //   2071: invokestatic round : (D)J
/*     */     //   2074: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*     */     //   2079: aload #41
/*     */     //   2081: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2084: ifeq -> 2115
/*     */     //   2087: aload #41
/*     */     //   2089: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2092: astore #44
/*     */     //   2094: aload #44
/*     */     //   2096: getstatic net/minecraft/world/entity/EquipmentSlot$Type.ARMOR : Lnet/minecraft/world/entity/EquipmentSlot$Type;
/*     */     //   2099: ldc2_w 3.0
/*     */     //   2102: dload #24
/*     */     //   2104: dsub
/*     */     //   2105: d2i
/*     */     //   2106: invokestatic m_20744_ : (Lnet/minecraft/world/entity/EquipmentSlot$Type;I)Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   2109: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   2112: goto -> 2118
/*     */     //   2115: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   2118: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   2121: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   2124: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   2127: if_acmpne -> 2135
/*     */     //   2130: ldc ''
/*     */     //   2132: goto -> 2194
/*     */     //   2135: dload #24
/*     */     //   2137: dconst_1
/*     */     //   2138: dadd
/*     */     //   2139: invokestatic round : (D)J
/*     */     //   2142: aload #41
/*     */     //   2144: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2147: ifeq -> 2178
/*     */     //   2150: aload #41
/*     */     //   2152: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2155: astore #43
/*     */     //   2157: aload #43
/*     */     //   2159: getstatic net/minecraft/world/entity/EquipmentSlot$Type.ARMOR : Lnet/minecraft/world/entity/EquipmentSlot$Type;
/*     */     //   2162: ldc2_w 3.0
/*     */     //   2165: dload #24
/*     */     //   2167: dsub
/*     */     //   2168: d2i
/*     */     //   2169: invokestatic m_20744_ : (Lnet/minecraft/world/entity/EquipmentSlot$Type;I)Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   2172: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   2175: goto -> 2181
/*     */     //   2178: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   2181: invokevirtual m_41611_ : ()Lnet/minecraft/network/chat/Component;
/*     */     //   2184: invokeinterface getString : ()Ljava/lang/String;
/*     */     //   2189: <illegal opcode> makeConcatWithConstants : (JLjava/lang/String;)Ljava/lang/String;
/*     */     //   2194: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2197: dload #24
/*     */     //   2199: dconst_1
/*     */     //   2200: dadd
/*     */     //   2201: dstore #24
/*     */     //   2203: iinc #42, 1
/*     */     //   2206: goto -> 2054
/*     */     //   2209: aload #41
/*     */     //   2211: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2214: ifeq -> 2232
/*     */     //   2217: aload #41
/*     */     //   2219: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2222: astore #42
/*     */     //   2224: aload #42
/*     */     //   2226: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   2229: goto -> 2235
/*     */     //   2232: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   2235: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   2238: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INVERTED_SPEAR_OF_HEAVEN : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2241: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2244: if_acmpne -> 2274
/*     */     //   2247: aload #7
/*     */     //   2249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2252: ldc_w 'DataSixEyes4'
/*     */     //   2255: aload #7
/*     */     //   2257: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2260: ldc_w 'DataSixEyes4'
/*     */     //   2263: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2266: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2271: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2274: aload #7
/*     */     //   2276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2279: ldc_w 'DataSixEyes10'
/*     */     //   2282: ldc ''
/*     */     //   2284: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2287: aload #41
/*     */     //   2289: instanceof net/mcreator/jujutsucraft/entity/DivineDogTotalityEntity
/*     */     //   2292: ifeq -> 2332
/*     */     //   2295: aload #7
/*     */     //   2297: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2300: ldc_w 'DataSixEyes10'
/*     */     //   2303: ldc_w 'entity.jujutsucraft.divine_dog_white'
/*     */     //   2306: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*     */     //   2309: invokevirtual getString : ()Ljava/lang/String;
/*     */     //   2312: ldc_w 'entity.jujutsucraft.divine_dog_black'
/*     */     //   2315: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*     */     //   2318: invokevirtual getString : ()Ljava/lang/String;
/*     */     //   2321: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2326: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2329: goto -> 2392
/*     */     //   2332: aload #41
/*     */     //   2334: instanceof net/mcreator/jujutsucraft/entity/MergedBeastAgitoEntity
/*     */     //   2337: ifeq -> 2392
/*     */     //   2340: aload #7
/*     */     //   2342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2345: ldc_w 'DataSixEyes10'
/*     */     //   2348: ldc_w 'entity.jujutsucraft.nue'
/*     */     //   2351: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*     */     //   2354: invokevirtual getString : ()Ljava/lang/String;
/*     */     //   2357: ldc_w 'entity.jujutsucraft.great_serpent'
/*     */     //   2360: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*     */     //   2363: invokevirtual getString : ()Ljava/lang/String;
/*     */     //   2366: ldc_w 'entity.jujutsucraft.round_deer'
/*     */     //   2369: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*     */     //   2372: invokevirtual getString : ()Ljava/lang/String;
/*     */     //   2375: ldc_w 'entity.jujutsucraft.tiger_funeral'
/*     */     //   2378: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*     */     //   2381: invokevirtual getString : ()Ljava/lang/String;
/*     */     //   2384: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2389: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2392: aload #41
/*     */     //   2394: instanceof net/mcreator/jujutsucraft/entity/SukunaEntity
/*     */     //   2397: ifeq -> 2428
/*     */     //   2400: aload #7
/*     */     //   2402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2405: ldc_w 'DataSixEyes10'
/*     */     //   2408: ldc_w 'gui.jujutsucraft.select_technique.button_itadori1'
/*     */     //   2411: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*     */     //   2414: invokevirtual getString : ()Ljava/lang/String;
/*     */     //   2417: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2422: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2425: goto -> 2475
/*     */     //   2428: aload #41
/*     */     //   2430: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
/*     */     //   2433: ifne -> 2444
/*     */     //   2436: aload #41
/*     */     //   2438: instanceof net/mcreator/jujutsucraft/entity/SukunaPerfectEntity
/*     */     //   2441: ifeq -> 2475
/*     */     //   2444: aload #7
/*     */     //   2446: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2449: ldc_w 'DataSixEyes10'
/*     */     //   2452: ldc_w 'gui.jujutsucraft.select_technique.button_megumi_fushiguro1'
/*     */     //   2455: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*     */     //   2458: invokevirtual getString : ()Ljava/lang/String;
/*     */     //   2461: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2466: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2469: goto -> 2475
/*     */     //   2472: goto -> 1498
/*     */     //   2475: iload #10
/*     */     //   2477: ifeq -> 2483
/*     */     //   2480: goto -> 2489
/*     */     //   2483: iinc #37, 1
/*     */     //   2486: goto -> 1356
/*     */     //   2489: aload #7
/*     */     //   2491: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2494: ldc_w 'flag_sixEyes'
/*     */     //   2497: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   2500: ifeq -> 2660
/*     */     //   2503: aload #7
/*     */     //   2505: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2508: ldc_w 'cnt_sixEyes'
/*     */     //   2511: aload #7
/*     */     //   2513: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2516: ldc_w 'cnt_sixEyes'
/*     */     //   2519: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2522: dconst_0
/*     */     //   2523: invokestatic max : (DD)D
/*     */     //   2526: dconst_1
/*     */     //   2527: dadd
/*     */     //   2528: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2531: aload #7
/*     */     //   2533: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2536: ldc_w 'cnt_sixEyes'
/*     */     //   2539: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2542: ldc2_w 3.0
/*     */     //   2545: dcmpl
/*     */     //   2546: ifle -> 2564
/*     */     //   2549: aload #7
/*     */     //   2551: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2554: ldc_w 'flag_sixEyes'
/*     */     //   2557: iconst_0
/*     */     //   2558: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   2561: goto -> 2958
/*     */     //   2564: dconst_0
/*     */     //   2565: dstore #24
/*     */     //   2567: iconst_0
/*     */     //   2568: istore #37
/*     */     //   2570: iload #37
/*     */     //   2572: bipush #11
/*     */     //   2574: if_icmpge -> 2657
/*     */     //   2577: aload #7
/*     */     //   2579: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2582: dload #24
/*     */     //   2584: invokestatic round : (D)J
/*     */     //   2587: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*     */     //   2592: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2595: ldc_w '§k'
/*     */     //   2598: invokevirtual contains : (Ljava/lang/CharSequence;)Z
/*     */     //   2601: ifne -> 2645
/*     */     //   2604: aload #7
/*     */     //   2606: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2609: dload #24
/*     */     //   2611: invokestatic round : (D)J
/*     */     //   2614: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*     */     //   2619: aload #7
/*     */     //   2621: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2624: dload #24
/*     */     //   2626: invokestatic round : (D)J
/*     */     //   2629: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*     */     //   2634: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2637: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2642: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2645: dload #24
/*     */     //   2647: dconst_1
/*     */     //   2648: dadd
/*     */     //   2649: dstore #24
/*     */     //   2651: iinc #37, 1
/*     */     //   2654: goto -> 2570
/*     */     //   2657: goto -> 2958
/*     */     //   2660: aload #7
/*     */     //   2662: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2665: ldc_w 'cnt_sixEyes'
/*     */     //   2668: aload #7
/*     */     //   2670: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2673: ldc_w 'cnt_sixEyes'
/*     */     //   2676: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2679: dconst_0
/*     */     //   2680: invokestatic min : (DD)D
/*     */     //   2683: dconst_1
/*     */     //   2684: dsub
/*     */     //   2685: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2688: aload #7
/*     */     //   2690: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2693: ldc_w 'cnt_sixEyes'
/*     */     //   2696: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2699: ldc2_w -15.0
/*     */     //   2702: dcmpg
/*     */     //   2703: ifge -> 2767
/*     */     //   2706: dconst_0
/*     */     //   2707: dstore #24
/*     */     //   2709: aload #7
/*     */     //   2711: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2714: ldc_w 'DataNameOld'
/*     */     //   2717: ldc ''
/*     */     //   2719: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2722: iconst_0
/*     */     //   2723: istore #37
/*     */     //   2725: iload #37
/*     */     //   2727: bipush #11
/*     */     //   2729: if_icmpge -> 2764
/*     */     //   2732: aload #7
/*     */     //   2734: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2737: dload #24
/*     */     //   2739: invokestatic round : (D)J
/*     */     //   2742: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*     */     //   2747: ldc ''
/*     */     //   2749: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2752: dload #24
/*     */     //   2754: dconst_1
/*     */     //   2755: dadd
/*     */     //   2756: dstore #24
/*     */     //   2758: iinc #37, 1
/*     */     //   2761: goto -> 2725
/*     */     //   2764: goto -> 2958
/*     */     //   2767: aload #7
/*     */     //   2769: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2772: ldc_w 'cnt_sixEyes'
/*     */     //   2775: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2778: ldc2_w -12.0
/*     */     //   2781: dcmpg
/*     */     //   2782: ifge -> 2958
/*     */     //   2785: dconst_0
/*     */     //   2786: dstore #24
/*     */     //   2788: iconst_0
/*     */     //   2789: istore #37
/*     */     //   2791: iload #37
/*     */     //   2793: bipush #11
/*     */     //   2795: if_icmpge -> 2878
/*     */     //   2798: aload #7
/*     */     //   2800: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2803: dload #24
/*     */     //   2805: invokestatic round : (D)J
/*     */     //   2808: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*     */     //   2813: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2816: ldc_w '§k'
/*     */     //   2819: invokevirtual contains : (Ljava/lang/CharSequence;)Z
/*     */     //   2822: ifne -> 2866
/*     */     //   2825: aload #7
/*     */     //   2827: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2830: dload #24
/*     */     //   2832: invokestatic round : (D)J
/*     */     //   2835: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*     */     //   2840: aload #7
/*     */     //   2842: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2845: dload #24
/*     */     //   2847: invokestatic round : (D)J
/*     */     //   2850: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*     */     //   2855: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2858: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2863: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2866: dload #24
/*     */     //   2868: dconst_1
/*     */     //   2869: dadd
/*     */     //   2870: dstore #24
/*     */     //   2872: iinc #37, 1
/*     */     //   2875: goto -> 2791
/*     */     //   2878: goto -> 2958
/*     */     //   2881: dconst_0
/*     */     //   2882: dstore #24
/*     */     //   2884: aload #7
/*     */     //   2886: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2889: ldc_w 'DataNameOld'
/*     */     //   2892: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   2895: ldc ''
/*     */     //   2897: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   2900: ifne -> 2958
/*     */     //   2903: aload #7
/*     */     //   2905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2908: ldc_w 'DataNameOld'
/*     */     //   2911: ldc ''
/*     */     //   2913: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2916: iconst_0
/*     */     //   2917: istore #37
/*     */     //   2919: iload #37
/*     */     //   2921: bipush #11
/*     */     //   2923: if_icmpge -> 2958
/*     */     //   2926: aload #7
/*     */     //   2928: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2931: dload #24
/*     */     //   2933: invokestatic round : (D)J
/*     */     //   2936: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*     */     //   2941: ldc ''
/*     */     //   2943: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   2946: dload #24
/*     */     //   2948: dconst_1
/*     */     //   2949: dadd
/*     */     //   2950: dstore #24
/*     */     //   2952: iinc #37, 1
/*     */     //   2955: goto -> 2919
/*     */     //   2958: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #51	-> 0
/*     */     //   #52	-> 5
/*     */     //   #53	-> 6
/*     */     //   #54	-> 10
/*     */     //   #55	-> 15
/*     */     //   #56	-> 18
/*     */     //   #57	-> 21
/*     */     //   #58	-> 24
/*     */     //   #59	-> 27
/*     */     //   #60	-> 30
/*     */     //   #61	-> 33
/*     */     //   #62	-> 36
/*     */     //   #63	-> 39
/*     */     //   #64	-> 42
/*     */     //   #65	-> 45
/*     */     //   #66	-> 48
/*     */     //   #67	-> 51
/*     */     //   #68	-> 54
/*     */     //   #69	-> 57
/*     */     //   #70	-> 65
/*     */     //   #71	-> 91
/*     */     //   #72	-> 113
/*     */     //   #73	-> 121
/*     */     //   #74	-> 168
/*     */     //   #76	-> 178
/*     */     //   #77	-> 191
/*     */     //   #78	-> 223
/*     */     //   #79	-> 254
/*     */     //   #80	-> 261
/*     */     //   #81	-> 264
/*     */     //   #82	-> 267
/*     */     //   #83	-> 293
/*     */     //   #84	-> 339
/*     */     //   #85	-> 343
/*     */     //   #86	-> 370
/*     */     //   #87	-> 397
/*     */     //   #88	-> 429
/*     */     //   #89	-> 434
/*     */     //   #90	-> 442
/*     */     //   #91	-> 456
/*     */     //   #92	-> 485
/*     */     //   #94	-> 517
/*     */     //   #96	-> 561
/*     */     //   #97	-> 566
/*     */     //   #98	-> 572
/*     */     //   #101	-> 633
/*     */     //   #102	-> 636
/*     */     //   #103	-> 644
/*     */     //   #104	-> 697
/*     */     //   #105	-> 705
/*     */     //   #109	-> 818
/*     */     //   #111	-> 826
/*     */     //   #112	-> 834
/*     */     //   #113	-> 842
/*     */     //   #114	-> 850
/*     */     //   #117	-> 855
/*     */     //   #118	-> 862
/*     */     //   #119	-> 881
/*     */     //   #120	-> 891
/*     */     //   #121	-> 906
/*     */     //   #122	-> 928
/*     */     //   #123	-> 946
/*     */     //   #124	-> 968
/*     */     //   #125	-> 983
/*     */     //   #126	-> 990
/*     */     //   #127	-> 998
/*     */     //   #128	-> 1007
/*     */     //   #129	-> 1015
/*     */     //   #130	-> 1024
/*     */     //   #131	-> 1029
/*     */     //   #132	-> 1037
/*     */     //   #133	-> 1047
/*     */     //   #135	-> 1052
/*     */     //   #136	-> 1062
/*     */     //   #139	-> 1070
/*     */     //   #140	-> 1079
/*     */     //   #141	-> 1087
/*     */     //   #142	-> 1096
/*     */     //   #144	-> 1104
/*     */     //   #146	-> 1109
/*     */     //   #147	-> 1123
/*     */     //   #148	-> 1133
/*     */     //   #151	-> 1138
/*     */     //   #152	-> 1165
/*     */     //   #153	-> 1175
/*     */     //   #156	-> 1180
/*     */     //   #157	-> 1207
/*     */     //   #158	-> 1217
/*     */     //   #162	-> 1222
/*     */     //   #163	-> 1226
/*     */     //   #164	-> 1245
/*     */     //   #165	-> 1262
/*     */     //   #166	-> 1306
/*     */     //   #164	-> 1337
/*     */     //   #120	-> 1341
/*     */     //   #173	-> 1347
/*     */     //   #174	-> 1350
/*     */     //   #176	-> 1353
/*     */     //   #177	-> 1363
/*     */     //   #178	-> 1371
/*     */     //   #179	-> 1390
/*     */     //   #180	-> 1420
/*     */     //   #181	-> 1439
/*     */     //   #183	-> 1442
/*     */     //   #184	-> 1457
/*     */     //   #185	-> 1489
/*     */     //   #186	-> 1520
/*     */     //   #187	-> 1527
/*     */     //   #191	-> 1585
/*     */     //   #187	-> 1588
/*     */     //   #191	-> 1593
/*     */     //   #192	-> 1635
/*     */     //   #196	-> 1666
/*     */     //   #192	-> 1669
/*     */     //   #196	-> 1674
/*     */     //   #197	-> 1689
/*     */     //   #198	-> 1692
/*     */     //   #199	-> 1704
/*     */     //   #200	-> 1726
/*     */     //   #201	-> 1742
/*     */     //   #203	-> 1754
/*     */     //   #204	-> 1775
/*     */     //   #205	-> 1783
/*     */     //   #206	-> 1791
/*     */     //   #207	-> 1820
/*     */     //   #208	-> 1857
/*     */     //   #204	-> 1859
/*     */     //   #209	-> 1862
/*     */     //   #210	-> 1870
/*     */     //   #211	-> 1908
/*     */     //   #212	-> 1913
/*     */     //   #209	-> 1952
/*     */     //   #213	-> 1955
/*     */     //   #214	-> 1963
/*     */     //   #215	-> 2001
/*     */     //   #216	-> 2006
/*     */     //   #213	-> 2045
/*     */     //   #217	-> 2048
/*     */     //   #218	-> 2051
/*     */     //   #219	-> 2060
/*     */     //   #220	-> 2079
/*     */     //   #221	-> 2118
/*     */     //   #222	-> 2130
/*     */     //   #224	-> 2135
/*     */     //   #223	-> 2139
/*     */     //   #224	-> 2142
/*     */     //   #225	-> 2157
/*     */     //   #226	-> 2178
/*     */     //   #219	-> 2194
/*     */     //   #227	-> 2197
/*     */     //   #218	-> 2203
/*     */     //   #229	-> 2209
/*     */     //   #230	-> 2247
/*     */     //   #232	-> 2274
/*     */     //   #233	-> 2287
/*     */     //   #234	-> 2295
/*     */     //   #235	-> 2306
/*     */     //   #234	-> 2326
/*     */     //   #236	-> 2332
/*     */     //   #237	-> 2340
/*     */     //   #238	-> 2351
/*     */     //   #239	-> 2369
/*     */     //   #237	-> 2389
/*     */     //   #241	-> 2392
/*     */     //   #242	-> 2400
/*     */     //   #243	-> 2428
/*     */     //   #244	-> 2444
/*     */     //   #249	-> 2472
/*     */     //   #251	-> 2475
/*     */     //   #252	-> 2480
/*     */     //   #176	-> 2483
/*     */     //   #255	-> 2489
/*     */     //   #256	-> 2503
/*     */     //   #257	-> 2531
/*     */     //   #258	-> 2549
/*     */     //   #260	-> 2564
/*     */     //   #261	-> 2567
/*     */     //   #262	-> 2577
/*     */     //   #263	-> 2604
/*     */     //   #265	-> 2645
/*     */     //   #261	-> 2651
/*     */     //   #269	-> 2660
/*     */     //   #270	-> 2688
/*     */     //   #271	-> 2706
/*     */     //   #272	-> 2709
/*     */     //   #273	-> 2722
/*     */     //   #274	-> 2732
/*     */     //   #275	-> 2752
/*     */     //   #273	-> 2758
/*     */     //   #277	-> 2767
/*     */     //   #278	-> 2785
/*     */     //   #279	-> 2788
/*     */     //   #280	-> 2798
/*     */     //   #281	-> 2825
/*     */     //   #283	-> 2866
/*     */     //   #279	-> 2872
/*     */     //   #289	-> 2881
/*     */     //   #290	-> 2884
/*     */     //   #291	-> 2903
/*     */     //   #292	-> 2916
/*     */     //   #293	-> 2926
/*     */     //   #294	-> 2946
/*     */     //   #292	-> 2952
/*     */     //   #300	-> 2958
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   80	33	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   136	11	36	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   308	25	41	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   282	57	42	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   412	30	41	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   532	8	42	_itemEnt	Lnet/minecraft/world/entity/item/ItemEntity;
/*     */     //   1226	115	42	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   894	453	41	index0	I
/*     */     //   254	1093	40	entityiterator	Lnet/minecraft/world/entity/Entity;
/*     */     //   191	1159	37	_center	Lnet/minecraft/world/phys/Vec3;
/*     */     //   223	1127	38	_entfound	Ljava/util/List;
/*     */     //   1806	8	43	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1835	8	42	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1885	8	43	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1928	8	42	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1978	8	43	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2021	8	42	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2094	21	44	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2157	21	43	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2054	155	42	index2	I
/*     */     //   2224	8	42	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1520	952	41	entityiterator	Lnet/minecraft/world/entity/Entity;
/*     */     //   1457	1018	38	_center	Lnet/minecraft/world/phys/Vec3;
/*     */     //   1489	986	39	_entfound	Ljava/util/List;
/*     */     //   1356	1133	37	index1	I
/*     */     //   2570	87	37	index3	I
/*     */     //   2725	39	37	index4	I
/*     */     //   2791	87	37	index5	I
/*     */     //   2919	39	37	index6	I
/*     */     //   0	2959	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	2959	1	x	D
/*     */     //   0	2959	3	y	D
/*     */     //   0	2959	5	z	D
/*     */     //   0	2959	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   10	2949	8	color_name	Ljava/lang/String;
/*     */     //   15	2944	9	item_inside	Lnet/minecraft/world/item/ItemStack;
/*     */     //   18	2941	10	logic_a	Z
/*     */     //   21	2938	11	SUCCESS	Z
/*     */     //   24	2935	12	x_pos	D
/*     */     //   27	2932	14	y_pos	D
/*     */     //   30	2929	16	z_pos	D
/*     */     //   33	2926	18	distance	D
/*     */     //   36	2923	20	level_strength	D
/*     */     //   39	2920	22	color	D
/*     */     //   42	2917	24	num_loop	D
/*     */     //   45	2914	26	speed	D
/*     */     //   48	2911	28	amount	D
/*     */     //   51	2908	30	CT1	D
/*     */     //   54	2905	32	CT2	D
/*     */     //   57	2902	34	dis	D
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   223	1127	38	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*     */     //   1489	986	39	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SixEyesOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */