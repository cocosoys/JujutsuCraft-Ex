package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class DeathPaintingBloodOnEffectActiveTickProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: dconst_0
    //   13: dstore #7
    //   15: dconst_0
    //   16: dstore #9
    //   18: aload_1
    //   19: invokevirtual m_6084_ : ()Z
    //   22: ifeq -> 1019
    //   25: aload_1
    //   26: instanceof net/minecraft/world/entity/LivingEntity
    //   29: ifeq -> 76
    //   32: aload_1
    //   33: checkcast net/minecraft/world/entity/LivingEntity
    //   36: astore #11
    //   38: aload #11
    //   40: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   43: invokevirtual get : ()Ljava/lang/Object;
    //   46: checkcast net/minecraft/world/effect/MobEffect
    //   49: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   52: ifeq -> 76
    //   55: aload #11
    //   57: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   60: invokevirtual get : ()Ljava/lang/Object;
    //   63: checkcast net/minecraft/world/effect/MobEffect
    //   66: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   69: invokevirtual m_19564_ : ()I
    //   72: i2d
    //   73: goto -> 77
    //   76: dconst_0
    //   77: dstore #9
    //   79: aload_1
    //   80: instanceof net/minecraft/world/entity/LivingEntity
    //   83: ifeq -> 130
    //   86: aload_1
    //   87: checkcast net/minecraft/world/entity/LivingEntity
    //   90: astore #11
    //   92: aload #11
    //   94: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   97: invokevirtual get : ()Ljava/lang/Object;
    //   100: checkcast net/minecraft/world/effect/MobEffect
    //   103: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   106: ifeq -> 130
    //   109: aload #11
    //   111: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   114: invokevirtual get : ()Ljava/lang/Object;
    //   117: checkcast net/minecraft/world/effect/MobEffect
    //   120: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   123: invokevirtual m_19557_ : ()I
    //   126: i2d
    //   127: goto -> 131
    //   130: dconst_0
    //   131: dstore #7
    //   133: iconst_1
    //   134: istore_2
    //   135: aload_1
    //   136: instanceof net/minecraft/world/entity/player/Player
    //   139: ifeq -> 223
    //   142: aload_1
    //   143: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   146: aconst_null
    //   147: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   150: aconst_null
    //   151: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   154: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   157: astore #11
    //   159: aload #11
    //   161: getfield PlayerCurseTechnique : D
    //   164: dstore_3
    //   165: aload #11
    //   167: getfield PlayerCurseTechnique2 : D
    //   170: dstore #5
    //   172: dload_3
    //   173: ldc2_w 10.0
    //   176: dcmpl
    //   177: ifeq -> 206
    //   180: dload #5
    //   182: ldc2_w 10.0
    //   185: dcmpl
    //   186: ifeq -> 206
    //   189: dload_3
    //   190: ldc2_w 21.0
    //   193: dcmpl
    //   194: ifeq -> 206
    //   197: dload #5
    //   199: ldc2_w 21.0
    //   202: dcmpl
    //   203: ifne -> 208
    //   206: iconst_0
    //   207: istore_2
    //   208: aload #11
    //   210: getfield PlayerCursePowerFormer : D
    //   213: dconst_0
    //   214: dcmpl
    //   215: ifne -> 220
    //   218: iconst_0
    //   219: istore_2
    //   220: goto -> 253
    //   223: aload_1
    //   224: instanceof net/mcreator/jujutsucraft/entity/KenjakuEntity
    //   227: ifne -> 251
    //   230: aload_1
    //   231: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiEntity
    //   234: ifne -> 251
    //   237: aload_1
    //   238: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShibuyaEntity
    //   241: ifne -> 251
    //   244: aload_1
    //   245: instanceof net/mcreator/jujutsucraft/entity/ItadoriYujiShinjukuEntity
    //   248: ifeq -> 253
    //   251: iconst_0
    //   252: istore_2
    //   253: iload_2
    //   254: ifeq -> 341
    //   257: aload_1
    //   258: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/item/ItemStack;
    //   261: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   264: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DEATH_PAINTING : Lnet/minecraftforge/registries/RegistryObject;
    //   267: invokevirtual get : ()Ljava/lang/Object;
    //   270: if_acmpne -> 275
    //   273: iconst_0
    //   274: istore_2
    //   275: aload_1
    //   276: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   279: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   282: new net/minecraft/resources/ResourceLocation
    //   285: dup
    //   286: ldc 'jujutsucraft:death_painting'
    //   288: invokespecial <init> : (Ljava/lang/String;)V
    //   291: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   294: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   297: ifne -> 325
    //   300: aload_1
    //   301: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   304: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   307: new net/minecraft/resources/ResourceLocation
    //   310: dup
    //   311: ldc 'forge:no_curse_power'
    //   313: invokespecial <init> : (Ljava/lang/String;)V
    //   316: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   319: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   322: ifeq -> 327
    //   325: iconst_0
    //   326: istore_2
    //   327: aload_1
    //   328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   331: ldc 'CursedSpirit'
    //   333: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   336: ifeq -> 341
    //   339: iconst_0
    //   340: istore_2
    //   341: iload_2
    //   342: ifeq -> 504
    //   345: dload #7
    //   347: ldc2_w 200.0
    //   350: drem
    //   351: dconst_0
    //   352: dcmpl
    //   353: ifne -> 1019
    //   356: aload_1
    //   357: instanceof net/minecraft/world/entity/LivingEntity
    //   360: ifeq -> 401
    //   363: aload_1
    //   364: checkcast net/minecraft/world/entity/LivingEntity
    //   367: astore #11
    //   369: aload #11
    //   371: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   374: invokevirtual m_5776_ : ()Z
    //   377: ifne -> 401
    //   380: aload #11
    //   382: new net/minecraft/world/effect/MobEffectInstance
    //   385: dup
    //   386: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   389: bipush #80
    //   391: iconst_0
    //   392: iconst_0
    //   393: iconst_0
    //   394: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   397: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   400: pop
    //   401: aload_1
    //   402: instanceof net/minecraft/world/entity/LivingEntity
    //   405: ifeq -> 446
    //   408: aload_1
    //   409: checkcast net/minecraft/world/entity/LivingEntity
    //   412: astore #11
    //   414: aload #11
    //   416: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   419: invokevirtual m_5776_ : ()Z
    //   422: ifne -> 446
    //   425: aload #11
    //   427: new net/minecraft/world/effect/MobEffectInstance
    //   430: dup
    //   431: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   434: bipush #20
    //   436: iconst_1
    //   437: iconst_0
    //   438: iconst_0
    //   439: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   442: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   445: pop
    //   446: aload_1
    //   447: new net/minecraft/world/damagesource/DamageSource
    //   450: dup
    //   451: aload_0
    //   452: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
    //   457: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   460: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
    //   465: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   468: new net/minecraft/resources/ResourceLocation
    //   471: dup
    //   472: ldc 'jujutsucraft:damage_combat'
    //   474: invokespecial <init> : (Ljava/lang/String;)V
    //   477: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   480: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
    //   485: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
    //   488: ldc2_w 6.0
    //   491: dconst_1
    //   492: dload #9
    //   494: dadd
    //   495: dmul
    //   496: d2f
    //   497: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
    //   500: pop
    //   501: goto -> 1019
    //   504: dload #9
    //   506: dconst_0
    //   507: dcmpl
    //   508: ifne -> 542
    //   511: aload_1
    //   512: instanceof net/minecraft/world/entity/LivingEntity
    //   515: ifeq -> 539
    //   518: aload_1
    //   519: checkcast net/minecraft/world/entity/LivingEntity
    //   522: astore #11
    //   524: aload #11
    //   526: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   529: invokevirtual get : ()Ljava/lang/Object;
    //   532: checkcast net/minecraft/world/effect/MobEffect
    //   535: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   538: pop
    //   539: goto -> 1019
    //   542: dload_3
    //   543: ldc2_w 10.0
    //   546: dcmpl
    //   547: ifeq -> 584
    //   550: dload #5
    //   552: ldc2_w 10.0
    //   555: dcmpl
    //   556: ifeq -> 584
    //   559: aload_1
    //   560: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   563: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   566: new net/minecraft/resources/ResourceLocation
    //   569: dup
    //   570: ldc 'jujutsucraft:death_painting'
    //   572: invokespecial <init> : (Ljava/lang/String;)V
    //   575: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   578: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   581: ifeq -> 931
    //   584: aload_1
    //   585: instanceof net/minecraft/world/entity/LivingEntity
    //   588: ifeq -> 634
    //   591: aload_1
    //   592: checkcast net/minecraft/world/entity/LivingEntity
    //   595: astore #11
    //   597: aload #11
    //   599: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   602: invokevirtual get : ()Ljava/lang/Object;
    //   605: checkcast net/minecraft/world/effect/MobEffect
    //   608: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   611: ifeq -> 634
    //   614: aload #11
    //   616: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   619: invokevirtual get : ()Ljava/lang/Object;
    //   622: checkcast net/minecraft/world/effect/MobEffect
    //   625: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   628: invokevirtual m_19564_ : ()I
    //   631: goto -> 635
    //   634: iconst_0
    //   635: aload_1
    //   636: instanceof net/minecraft/world/entity/LivingEntity
    //   639: ifeq -> 673
    //   642: aload_1
    //   643: checkcast net/minecraft/world/entity/LivingEntity
    //   646: astore #12
    //   648: aload #12
    //   650: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   653: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   656: ifeq -> 673
    //   659: aload #12
    //   661: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   664: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   667: invokevirtual m_19564_ : ()I
    //   670: goto -> 674
    //   673: iconst_0
    //   674: iconst_1
    //   675: iadd
    //   676: if_icmpge -> 797
    //   679: aload_1
    //   680: instanceof net/minecraft/world/entity/LivingEntity
    //   683: ifeq -> 707
    //   686: aload_1
    //   687: checkcast net/minecraft/world/entity/LivingEntity
    //   690: astore #13
    //   692: aload #13
    //   694: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   697: invokevirtual get : ()Ljava/lang/Object;
    //   700: checkcast net/minecraft/world/effect/MobEffect
    //   703: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   706: pop
    //   707: aload_1
    //   708: instanceof net/minecraft/world/entity/LivingEntity
    //   711: ifeq -> 797
    //   714: aload_1
    //   715: checkcast net/minecraft/world/entity/LivingEntity
    //   718: astore #13
    //   720: aload #13
    //   722: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   725: invokevirtual m_5776_ : ()Z
    //   728: ifne -> 797
    //   731: aload #13
    //   733: new net/minecraft/world/effect/MobEffectInstance
    //   736: dup
    //   737: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   740: invokevirtual get : ()Ljava/lang/Object;
    //   743: checkcast net/minecraft/world/effect/MobEffect
    //   746: dload #7
    //   748: d2i
    //   749: aload_1
    //   750: instanceof net/minecraft/world/entity/LivingEntity
    //   753: ifeq -> 787
    //   756: aload_1
    //   757: checkcast net/minecraft/world/entity/LivingEntity
    //   760: astore #14
    //   762: aload #14
    //   764: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   767: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   770: ifeq -> 787
    //   773: aload #14
    //   775: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   778: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   781: invokevirtual m_19564_ : ()I
    //   784: goto -> 788
    //   787: iconst_0
    //   788: iconst_1
    //   789: iadd
    //   790: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   793: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   796: pop
    //   797: aload_1
    //   798: instanceof net/minecraft/world/entity/LivingEntity
    //   801: ifeq -> 841
    //   804: aload_1
    //   805: checkcast net/minecraft/world/entity/LivingEntity
    //   808: astore #11
    //   810: aload #11
    //   812: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   815: invokevirtual m_5776_ : ()Z
    //   818: ifne -> 841
    //   821: aload #11
    //   823: new net/minecraft/world/effect/MobEffectInstance
    //   826: dup
    //   827: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   830: iconst_2
    //   831: iconst_2
    //   832: iconst_0
    //   833: iconst_0
    //   834: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   837: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   840: pop
    //   841: aload_1
    //   842: instanceof net/minecraft/world/entity/LivingEntity
    //   845: ifeq -> 885
    //   848: aload_1
    //   849: checkcast net/minecraft/world/entity/LivingEntity
    //   852: astore #11
    //   854: aload #11
    //   856: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   859: invokevirtual m_5776_ : ()Z
    //   862: ifne -> 885
    //   865: aload #11
    //   867: new net/minecraft/world/effect/MobEffectInstance
    //   870: dup
    //   871: getstatic net/minecraft/world/effect/MobEffects.f_19603_ : Lnet/minecraft/world/effect/MobEffect;
    //   874: iconst_2
    //   875: iconst_1
    //   876: iconst_0
    //   877: iconst_0
    //   878: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   881: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   884: pop
    //   885: aload_1
    //   886: instanceof net/minecraft/world/entity/LivingEntity
    //   889: ifeq -> 931
    //   892: aload_1
    //   893: checkcast net/minecraft/world/entity/LivingEntity
    //   896: astore #11
    //   898: aload #11
    //   900: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   903: invokevirtual m_5776_ : ()Z
    //   906: ifne -> 931
    //   909: aload #11
    //   911: new net/minecraft/world/effect/MobEffectInstance
    //   914: dup
    //   915: getstatic net/minecraft/world/effect/MobEffects.f_19611_ : Lnet/minecraft/world/effect/MobEffect;
    //   918: sipush #219
    //   921: iconst_0
    //   922: iconst_0
    //   923: iconst_0
    //   924: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   927: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   930: pop
    //   931: aload_1
    //   932: instanceof net/minecraft/world/entity/LivingEntity
    //   935: ifeq -> 961
    //   938: aload_1
    //   939: checkcast net/minecraft/world/entity/LivingEntity
    //   942: astore #11
    //   944: aload #11
    //   946: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   949: invokevirtual get : ()Ljava/lang/Object;
    //   952: checkcast net/minecraft/world/effect/MobEffect
    //   955: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   958: ifne -> 991
    //   961: aload_1
    //   962: instanceof net/minecraft/world/entity/LivingEntity
    //   965: ifeq -> 1019
    //   968: aload_1
    //   969: checkcast net/minecraft/world/entity/LivingEntity
    //   972: astore #12
    //   974: aload #12
    //   976: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   979: invokevirtual get : ()Ljava/lang/Object;
    //   982: checkcast net/minecraft/world/effect/MobEffect
    //   985: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   988: ifeq -> 1019
    //   991: aload_1
    //   992: instanceof net/minecraft/world/entity/LivingEntity
    //   995: ifeq -> 1019
    //   998: aload_1
    //   999: checkcast net/minecraft/world/entity/LivingEntity
    //   1002: astore #13
    //   1004: aload #13
    //   1006: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DEATH_PAINTING_BLOOD : Lnet/minecraftforge/registries/RegistryObject;
    //   1009: invokevirtual get : ()Ljava/lang/Object;
    //   1012: checkcast net/minecraft/world/effect/MobEffect
    //   1015: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1018: pop
    //   1019: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #25	-> 0
    //   #26	-> 4
    //   #27	-> 5
    //   #28	-> 7
    //   #29	-> 9
    //   #30	-> 12
    //   #31	-> 15
    //   #32	-> 18
    //   #33	-> 25
    //   #34	-> 79
    //   #35	-> 133
    //   #36	-> 135
    //   #37	-> 142
    //   #38	-> 159
    //   #39	-> 165
    //   #40	-> 172
    //   #41	-> 206
    //   #43	-> 208
    //   #44	-> 218
    //   #46	-> 220
    //   #47	-> 223
    //   #48	-> 251
    //   #51	-> 253
    //   #52	-> 257
    //   #53	-> 273
    //   #55	-> 275
    //   #56	-> 325
    //   #58	-> 327
    //   #59	-> 339
    //   #62	-> 341
    //   #63	-> 345
    //   #64	-> 356
    //   #65	-> 380
    //   #66	-> 401
    //   #67	-> 425
    //   #68	-> 446
    //   #72	-> 504
    //   #73	-> 511
    //   #74	-> 524
    //   #76	-> 542
    //   #77	-> 584
    //   #78	-> 614
    //   #79	-> 634
    //   #80	-> 679
    //   #81	-> 692
    //   #82	-> 707
    //   #83	-> 731
    //   #84	-> 749
    //   #83	-> 793
    //   #86	-> 797
    //   #87	-> 821
    //   #88	-> 841
    //   #89	-> 865
    //   #90	-> 885
    //   #91	-> 909
    //   #93	-> 931
    //   #94	-> 968
    //   #95	-> 991
    //   #96	-> 1004
    //   #101	-> 1019
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   38	38	11	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   92	38	11	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   159	61	11	cap	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   369	32	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   414	32	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   524	15	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   597	37	11	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   648	25	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   692	15	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   762	25	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   720	77	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   810	31	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   854	31	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   898	33	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   944	17	11	_livEnt26	Lnet/minecraft/world/entity/LivingEntity;
    //   974	17	12	_livEnt27	Lnet/minecraft/world/entity/LivingEntity;
    //   1004	15	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1020	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1020	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1013	2	damage	Z
    //   9	1011	3	playerTechnique1	D
    //   12	1008	5	playerTechnique2	D
    //   15	1005	7	tick	D
    //   18	1002	9	level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DeathPaintingBloodOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */