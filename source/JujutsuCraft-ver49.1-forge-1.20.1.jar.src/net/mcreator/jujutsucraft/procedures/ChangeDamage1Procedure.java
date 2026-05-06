package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class ChangeDamage1Procedure {
  public static double execute(LevelAccessor world, Entity entity, Entity entityiterator) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 8
    //   4: aload_2
    //   5: ifnonnull -> 10
    //   8: dconst_0
    //   9: dreturn
    //   10: dconst_0
    //   11: dstore_3
    //   12: dconst_0
    //   13: dstore #5
    //   15: dconst_0
    //   16: dstore #7
    //   18: dconst_0
    //   19: dstore #9
    //   21: iconst_0
    //   22: istore #11
    //   24: iconst_0
    //   25: istore #12
    //   27: iconst_0
    //   28: istore #13
    //   30: iconst_0
    //   31: istore #14
    //   33: dconst_1
    //   34: dstore_3
    //   35: aload_2
    //   36: instanceof net/minecraft/world/entity/player/Player
    //   39: ifeq -> 76
    //   42: aconst_null
    //   43: astore #15
    //   45: aload_2
    //   46: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   49: aconst_null
    //   50: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   53: aconst_null
    //   54: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   57: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   60: astore #15
    //   62: aload #15
    //   64: getfield PlayerCurseTechnique : D
    //   67: dstore #5
    //   69: aload #15
    //   71: getfield PlayerCurseTechnique2 : D
    //   74: dstore #7
    //   76: aload_2
    //   77: instanceof net/minecraft/world/entity/LivingEntity
    //   80: ifeq -> 126
    //   83: aload_2
    //   84: checkcast net/minecraft/world/entity/LivingEntity
    //   87: astore #15
    //   89: aload #15
    //   91: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   94: invokevirtual get : ()Ljava/lang/Object;
    //   97: checkcast net/minecraft/world/effect/MobEffect
    //   100: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   103: ifeq -> 126
    //   106: aload #15
    //   108: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   111: invokevirtual get : ()Ljava/lang/Object;
    //   114: checkcast net/minecraft/world/effect/MobEffect
    //   117: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   120: invokevirtual m_19564_ : ()I
    //   123: goto -> 127
    //   126: iconst_0
    //   127: ifle -> 134
    //   130: iconst_1
    //   131: goto -> 135
    //   134: iconst_0
    //   135: istore #11
    //   137: aload_2
    //   138: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/item/ItemStack;
    //   141: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   144: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_FINGER : Lnet/minecraftforge/registries/RegistryObject;
    //   147: invokevirtual get : ()Ljava/lang/Object;
    //   150: if_acmpeq -> 183
    //   153: aload_2
    //   154: instanceof net/minecraft/world/entity/LivingEntity
    //   157: ifeq -> 187
    //   160: aload_2
    //   161: checkcast net/minecraft/world/entity/LivingEntity
    //   164: astore #15
    //   166: aload #15
    //   168: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   171: invokevirtual get : ()Ljava/lang/Object;
    //   174: checkcast net/minecraft/world/effect/MobEffect
    //   177: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   180: ifeq -> 187
    //   183: iconst_1
    //   184: goto -> 188
    //   187: iconst_0
    //   188: istore #13
    //   190: aload_2
    //   191: instanceof net/minecraft/world/entity/player/Player
    //   194: ifeq -> 218
    //   197: dload #5
    //   199: ldc2_w 15.0
    //   202: dcmpl
    //   203: ifeq -> 225
    //   206: dload #7
    //   208: ldc2_w 15.0
    //   211: dcmpl
    //   212: ifne -> 289
    //   215: goto -> 225
    //   218: aload_2
    //   219: instanceof net/mcreator/jujutsucraft/entity/MahitoEntity
    //   222: ifeq -> 289
    //   225: aload_2
    //   226: instanceof net/minecraft/world/entity/LivingEntity
    //   229: ifeq -> 255
    //   232: aload_2
    //   233: checkcast net/minecraft/world/entity/LivingEntity
    //   236: astore #16
    //   238: aload #16
    //   240: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   243: invokevirtual get : ()Ljava/lang/Object;
    //   246: checkcast net/minecraft/world/effect/MobEffect
    //   249: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   252: ifne -> 289
    //   255: aload_2
    //   256: instanceof net/minecraft/world/entity/LivingEntity
    //   259: ifeq -> 285
    //   262: aload_2
    //   263: checkcast net/minecraft/world/entity/LivingEntity
    //   266: astore #15
    //   268: aload #15
    //   270: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   273: invokevirtual get : ()Ljava/lang/Object;
    //   276: checkcast net/minecraft/world/effect/MobEffect
    //   279: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   282: ifne -> 289
    //   285: iconst_1
    //   286: goto -> 290
    //   289: iconst_0
    //   290: istore #14
    //   292: aload_2
    //   293: instanceof net/minecraft/world/entity/player/Player
    //   296: ifeq -> 325
    //   299: dload #5
    //   301: ldc2_w 7.0
    //   304: dcmpl
    //   305: ifeq -> 317
    //   308: dload #7
    //   310: ldc2_w 7.0
    //   313: dcmpl
    //   314: ifne -> 321
    //   317: iconst_1
    //   318: goto -> 351
    //   321: iconst_0
    //   322: goto -> 351
    //   325: aload_2
    //   326: instanceof net/mcreator/jujutsucraft/entity/NueEntity
    //   329: ifne -> 346
    //   332: aload_2
    //   333: instanceof net/mcreator/jujutsucraft/entity/MergedBeastAgitoEntity
    //   336: ifne -> 346
    //   339: aload_2
    //   340: instanceof net/mcreator/jujutsucraft/entity/KashimoHajimeEntity
    //   343: ifeq -> 350
    //   346: iconst_1
    //   347: goto -> 351
    //   350: iconst_0
    //   351: istore #12
    //   353: aload_1
    //   354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   357: ldc 'skill'
    //   359: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   362: dstore #9
    //   364: dload #9
    //   366: ldc2_w 705.0
    //   369: dcmpl
    //   370: ifne -> 384
    //   373: iload #12
    //   375: ifeq -> 384
    //   378: dload_3
    //   379: ldc2_w 0.1
    //   382: dmul
    //   383: dstore_3
    //   384: dload #9
    //   386: ldc2_w 1505.0
    //   389: dcmpl
    //   390: ifne -> 880
    //   393: iload #13
    //   395: ifeq -> 760
    //   398: aload_1
    //   399: new net/minecraft/world/damagesource/DamageSource
    //   402: dup
    //   403: aload_0
    //   404: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
    //   409: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   412: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
    //   417: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   420: new net/minecraft/resources/ResourceLocation
    //   423: dup
    //   424: ldc 'jujutsucraft:damage_combat'
    //   426: invokespecial <init> : (Ljava/lang/String;)V
    //   429: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   432: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
    //   437: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
    //   440: aload_1
    //   441: instanceof net/minecraft/world/entity/LivingEntity
    //   444: ifeq -> 461
    //   447: aload_1
    //   448: checkcast net/minecraft/world/entity/LivingEntity
    //   451: astore #15
    //   453: aload #15
    //   455: invokevirtual m_21233_ : ()F
    //   458: goto -> 463
    //   461: ldc -1.0
    //   463: ldc 50.0
    //   465: invokestatic max : (FF)F
    //   468: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
    //   471: pop
    //   472: aload_1
    //   473: instanceof net/minecraft/world/entity/LivingEntity
    //   476: ifeq -> 500
    //   479: aload_1
    //   480: checkcast net/minecraft/world/entity/LivingEntity
    //   483: astore #15
    //   485: aload #15
    //   487: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   490: invokevirtual get : ()Ljava/lang/Object;
    //   493: checkcast net/minecraft/world/effect/MobEffect
    //   496: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   499: pop
    //   500: aload_1
    //   501: instanceof net/minecraft/world/entity/LivingEntity
    //   504: ifeq -> 528
    //   507: aload_1
    //   508: checkcast net/minecraft/world/entity/LivingEntity
    //   511: astore #15
    //   513: aload #15
    //   515: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   518: invokevirtual get : ()Ljava/lang/Object;
    //   521: checkcast net/minecraft/world/effect/MobEffect
    //   524: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   527: pop
    //   528: aload_1
    //   529: instanceof net/minecraft/world/entity/LivingEntity
    //   532: ifeq -> 556
    //   535: aload_1
    //   536: checkcast net/minecraft/world/entity/LivingEntity
    //   539: astore #15
    //   541: aload #15
    //   543: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   546: invokevirtual get : ()Ljava/lang/Object;
    //   549: checkcast net/minecraft/world/effect/MobEffect
    //   552: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   555: pop
    //   556: aload_1
    //   557: instanceof net/minecraft/world/entity/LivingEntity
    //   560: ifeq -> 602
    //   563: aload_1
    //   564: checkcast net/minecraft/world/entity/LivingEntity
    //   567: astore #15
    //   569: aload #15
    //   571: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   574: invokevirtual m_5776_ : ()Z
    //   577: ifne -> 602
    //   580: aload #15
    //   582: new net/minecraft/world/effect/MobEffectInstance
    //   585: dup
    //   586: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   589: bipush #100
    //   591: bipush #9
    //   593: iconst_0
    //   594: iconst_0
    //   595: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   598: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   601: pop
    //   602: aload_1
    //   603: instanceof net/minecraft/world/entity/LivingEntity
    //   606: ifeq -> 648
    //   609: aload_1
    //   610: checkcast net/minecraft/world/entity/LivingEntity
    //   613: astore #15
    //   615: aload #15
    //   617: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   620: invokevirtual m_5776_ : ()Z
    //   623: ifne -> 648
    //   626: aload #15
    //   628: new net/minecraft/world/effect/MobEffectInstance
    //   631: dup
    //   632: getstatic net/minecraft/world/effect/MobEffects.f_19613_ : Lnet/minecraft/world/effect/MobEffect;
    //   635: bipush #100
    //   637: bipush #9
    //   639: iconst_0
    //   640: iconst_0
    //   641: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   644: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   647: pop
    //   648: aload_1
    //   649: instanceof net/minecraft/world/entity/LivingEntity
    //   652: ifeq -> 700
    //   655: aload_1
    //   656: checkcast net/minecraft/world/entity/LivingEntity
    //   659: astore #15
    //   661: aload #15
    //   663: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   666: invokevirtual m_5776_ : ()Z
    //   669: ifne -> 700
    //   672: aload #15
    //   674: new net/minecraft/world/effect/MobEffectInstance
    //   677: dup
    //   678: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   681: invokevirtual get : ()Ljava/lang/Object;
    //   684: checkcast net/minecraft/world/effect/MobEffect
    //   687: bipush #100
    //   689: bipush #9
    //   691: iconst_0
    //   692: iconst_0
    //   693: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   696: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   699: pop
    //   700: aload_1
    //   701: instanceof net/minecraft/world/entity/LivingEntity
    //   704: ifeq -> 752
    //   707: aload_1
    //   708: checkcast net/minecraft/world/entity/LivingEntity
    //   711: astore #15
    //   713: aload #15
    //   715: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   718: invokevirtual m_5776_ : ()Z
    //   721: ifne -> 752
    //   724: aload #15
    //   726: new net/minecraft/world/effect/MobEffectInstance
    //   729: dup
    //   730: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   733: invokevirtual get : ()Ljava/lang/Object;
    //   736: checkcast net/minecraft/world/effect/MobEffect
    //   739: bipush #100
    //   741: bipush #9
    //   743: iconst_0
    //   744: iconst_0
    //   745: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   748: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   751: pop
    //   752: aload_0
    //   753: aload_2
    //   754: aload_1
    //   755: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   758: dconst_0
    //   759: dreturn
    //   760: iload #11
    //   762: ifne -> 770
    //   765: iload #14
    //   767: ifeq -> 779
    //   770: dload_3
    //   771: ldc2_w 0.1
    //   774: dmul
    //   775: dstore_3
    //   776: goto -> 880
    //   779: aload_2
    //   780: instanceof net/minecraft/world/entity/player/Player
    //   783: ifeq -> 848
    //   786: aload_2
    //   787: instanceof net/minecraft/server/level/ServerPlayer
    //   790: ifeq -> 874
    //   793: aload_2
    //   794: checkcast net/minecraft/server/level/ServerPlayer
    //   797: astore #15
    //   799: aload #15
    //   801: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   804: instanceof net/minecraft/server/level/ServerLevel
    //   807: ifeq -> 874
    //   810: aload #15
    //   812: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   815: aload #15
    //   817: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   820: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   823: new net/minecraft/resources/ResourceLocation
    //   826: dup
    //   827: ldc_w 'jujutsucraft:observation_of_the_soul'
    //   830: invokespecial <init> : (Ljava/lang/String;)V
    //   833: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   836: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   839: invokevirtual m_8193_ : ()Z
    //   842: ifne -> 880
    //   845: goto -> 874
    //   848: aload_2
    //   849: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   852: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   855: new net/minecraft/resources/ResourceLocation
    //   858: dup
    //   859: ldc_w 'forge:soul_perception'
    //   862: invokespecial <init> : (Ljava/lang/String;)V
    //   865: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   868: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   871: ifne -> 880
    //   874: dload_3
    //   875: ldc2_w 1.25
    //   878: dmul
    //   879: dstore_3
    //   880: dload #9
    //   882: ldc2_w 2815.0
    //   885: dcmpl
    //   886: ifne -> 1010
    //   889: aload_2
    //   890: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   893: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   896: new net/minecraft/resources/ResourceLocation
    //   899: dup
    //   900: ldc_w 'forge:ranged_ammo'
    //   903: invokespecial <init> : (Ljava/lang/String;)V
    //   906: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   909: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   912: ifeq -> 924
    //   915: dload_3
    //   916: ldc2_w 5.0
    //   919: dmul
    //   920: dstore_3
    //   921: goto -> 1010
    //   924: aload_2
    //   925: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   928: ldc_w 'CursedSpirit'
    //   931: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   934: ifne -> 1010
    //   937: aload_2
    //   938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   941: ldc_w 'CurseUser'
    //   944: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   947: ifne -> 1010
    //   950: aload_2
    //   951: instanceof net/minecraft/world/entity/player/Player
    //   954: ifeq -> 978
    //   957: dload #5
    //   959: ldc2_w 28.0
    //   962: dcmpl
    //   963: ifeq -> 985
    //   966: dload #7
    //   968: ldc2_w 28.0
    //   971: dcmpl
    //   972: ifne -> 991
    //   975: goto -> 985
    //   978: aload_2
    //   979: instanceof net/mcreator/jujutsucraft/entity/KurusuHanaEntity
    //   982: ifeq -> 991
    //   985: dload_3
    //   986: ldc2_w 0.1
    //   989: dmul
    //   990: dstore_3
    //   991: aload_2
    //   992: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   995: ldc_w 'JujutsuSorcerer'
    //   998: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1001: ifeq -> 1010
    //   1004: dload_3
    //   1005: ldc2_w 0.5
    //   1008: dmul
    //   1009: dstore_3
    //   1010: aload_2
    //   1011: instanceof net/minecraft/world/entity/LivingEntity
    //   1014: ifeq -> 1060
    //   1017: aload_2
    //   1018: checkcast net/minecraft/world/entity/LivingEntity
    //   1021: astore #15
    //   1023: aload #15
    //   1025: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   1028: invokevirtual get : ()Ljava/lang/Object;
    //   1031: checkcast net/minecraft/world/effect/MobEffect
    //   1034: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1037: ifeq -> 1060
    //   1040: aload #15
    //   1042: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   1045: invokevirtual get : ()Ljava/lang/Object;
    //   1048: checkcast net/minecraft/world/effect/MobEffect
    //   1051: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1054: invokevirtual m_19564_ : ()I
    //   1057: goto -> 1061
    //   1060: iconst_0
    //   1061: ifle -> 1848
    //   1064: aload_2
    //   1065: instanceof net/minecraft/world/entity/player/Player
    //   1068: ifeq -> 1092
    //   1071: dload #5
    //   1073: ldc2_w 17.0
    //   1076: dcmpl
    //   1077: ifeq -> 1099
    //   1080: dload #7
    //   1082: ldc2_w 17.0
    //   1085: dcmpl
    //   1086: ifne -> 1848
    //   1089: goto -> 1099
    //   1092: aload_2
    //   1093: instanceof net/mcreator/jujutsucraft/entity/TakabaFumihikoEntity
    //   1096: ifeq -> 1848
    //   1099: aload_1
    //   1100: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1103: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1106: new net/minecraft/resources/ResourceLocation
    //   1109: dup
    //   1110: ldc_w 'forge:ranged_ammo'
    //   1113: invokespecial <init> : (Ljava/lang/String;)V
    //   1116: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1119: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1122: ifeq -> 1848
    //   1125: aload_1
    //   1126: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1129: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1132: new net/minecraft/resources/ResourceLocation
    //   1135: dup
    //   1136: ldc_w 'forge:ranged_ammo_no_move'
    //   1139: invokespecial <init> : (Ljava/lang/String;)V
    //   1142: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1145: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1148: ifne -> 1848
    //   1151: aload_2
    //   1152: instanceof net/minecraft/world/entity/LivingEntity
    //   1155: ifeq -> 1172
    //   1158: aload_2
    //   1159: checkcast net/minecraft/world/entity/LivingEntity
    //   1162: astore #16
    //   1164: aload #16
    //   1166: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1169: goto -> 1175
    //   1172: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1175: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1178: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.HARISEN : Lnet/minecraftforge/registries/RegistryObject;
    //   1181: invokevirtual get : ()Ljava/lang/Object;
    //   1184: if_acmpne -> 1848
    //   1187: aload_2
    //   1188: instanceof net/minecraft/world/entity/player/Player
    //   1191: ifeq -> 1237
    //   1194: aload_2
    //   1195: instanceof net/minecraft/world/entity/LivingEntity
    //   1198: ifeq -> 1224
    //   1201: aload_2
    //   1202: checkcast net/minecraft/world/entity/LivingEntity
    //   1205: astore #17
    //   1207: aload #17
    //   1209: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   1212: invokevirtual get : ()Ljava/lang/Object;
    //   1215: checkcast net/minecraft/world/effect/MobEffect
    //   1218: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1221: ifne -> 1237
    //   1224: aload_2
    //   1225: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1228: ldc_w 'attack'
    //   1231: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1234: ifeq -> 1848
    //   1237: aload_2
    //   1238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1241: ldc_w 'friend_num'
    //   1244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1247: dconst_0
    //   1248: dcmpl
    //   1249: ifne -> 1265
    //   1252: aload_2
    //   1253: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1256: ldc_w 'friend_num'
    //   1259: invokestatic random : ()D
    //   1262: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1265: aload_2
    //   1266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1269: ldc_w 'NameRanged'
    //   1272: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1275: dconst_0
    //   1276: dcmpl
    //   1277: ifne -> 1293
    //   1280: aload_2
    //   1281: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1284: ldc_w 'NameRanged'
    //   1287: invokestatic random : ()D
    //   1290: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1293: aload_1
    //   1294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1297: ldc_w 'OWNER_UUID'
    //   1300: aload_2
    //   1301: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1304: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1307: aload_1
    //   1308: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1311: ldc_w 'friend_num'
    //   1314: aload_2
    //   1315: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1318: ldc_w 'friend_num'
    //   1321: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1324: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1327: aload_1
    //   1328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1331: ldc_w 'NameRanged_ranged'
    //   1334: aload_2
    //   1335: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1338: ldc_w 'NameRanged'
    //   1341: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1344: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1347: aload_1
    //   1348: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1351: ldc_w 'x_power'
    //   1354: aload_2
    //   1355: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1358: getfield f_82479_ : D
    //   1361: ldc2_w 6.0
    //   1364: dmul
    //   1365: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1368: aload_1
    //   1369: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1372: ldc_w 'y_power'
    //   1375: aload_2
    //   1376: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1379: getfield f_82480_ : D
    //   1382: ldc2_w 6.0
    //   1385: dmul
    //   1386: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1389: aload_1
    //   1390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1393: ldc_w 'z_power'
    //   1396: aload_2
    //   1397: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1400: getfield f_82481_ : D
    //   1403: ldc2_w 6.0
    //   1406: dmul
    //   1407: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1410: aload_2
    //   1411: instanceof net/minecraft/world/entity/LivingEntity
    //   1414: ifeq -> 1456
    //   1417: aload_2
    //   1418: checkcast net/minecraft/world/entity/LivingEntity
    //   1421: astore #18
    //   1423: aload #18
    //   1425: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1428: invokevirtual m_5776_ : ()Z
    //   1431: ifne -> 1456
    //   1434: aload #18
    //   1436: new net/minecraft/world/effect/MobEffectInstance
    //   1439: dup
    //   1440: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1443: bipush #10
    //   1445: bipush #9
    //   1447: iconst_0
    //   1448: iconst_0
    //   1449: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1452: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1455: pop
    //   1456: aload_1
    //   1457: new net/minecraft/world/phys/Vec3
    //   1460: dup
    //   1461: aload_1
    //   1462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1465: ldc_w 'x_power'
    //   1468: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1471: aload_1
    //   1472: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1475: ldc_w 'y_power'
    //   1478: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1481: aload_1
    //   1482: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1485: ldc_w 'z_power'
    //   1488: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1491: invokespecial <init> : (DDD)V
    //   1494: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1497: aload_1
    //   1498: astore #18
    //   1500: aload #18
    //   1502: aload_2
    //   1503: invokevirtual m_146908_ : ()F
    //   1506: invokevirtual m_146922_ : (F)V
    //   1509: aload #18
    //   1511: aload_2
    //   1512: invokevirtual m_146909_ : ()F
    //   1515: invokevirtual m_146926_ : (F)V
    //   1518: aload #18
    //   1520: aload #18
    //   1522: invokevirtual m_146908_ : ()F
    //   1525: invokevirtual m_5618_ : (F)V
    //   1528: aload #18
    //   1530: aload #18
    //   1532: invokevirtual m_146908_ : ()F
    //   1535: invokevirtual m_5616_ : (F)V
    //   1538: aload #18
    //   1540: aload #18
    //   1542: invokevirtual m_146908_ : ()F
    //   1545: putfield f_19859_ : F
    //   1548: aload #18
    //   1550: aload #18
    //   1552: invokevirtual m_146909_ : ()F
    //   1555: putfield f_19860_ : F
    //   1558: aload #18
    //   1560: instanceof net/minecraft/world/entity/LivingEntity
    //   1563: ifeq -> 1593
    //   1566: aload #18
    //   1568: checkcast net/minecraft/world/entity/LivingEntity
    //   1571: astore #19
    //   1573: aload #19
    //   1575: aload #19
    //   1577: invokevirtual m_146908_ : ()F
    //   1580: putfield f_20884_ : F
    //   1583: aload #19
    //   1585: aload #19
    //   1587: invokevirtual m_146908_ : ()F
    //   1590: putfield f_20886_ : F
    //   1593: aload_0
    //   1594: instanceof net/minecraft/world/level/Level
    //   1597: ifeq -> 1708
    //   1600: aload_0
    //   1601: checkcast net/minecraft/world/level/Level
    //   1604: astore #18
    //   1606: aload #18
    //   1608: invokevirtual m_5776_ : ()Z
    //   1611: ifne -> 1664
    //   1614: aload #18
    //   1616: aconst_null
    //   1617: aload_2
    //   1618: invokevirtual m_20185_ : ()D
    //   1621: aload_2
    //   1622: invokevirtual m_20186_ : ()D
    //   1625: aload_2
    //   1626: invokevirtual m_20189_ : ()D
    //   1629: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1632: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1635: new net/minecraft/resources/ResourceLocation
    //   1638: dup
    //   1639: ldc_w 'jujutsucraft:critical'
    //   1642: invokespecial <init> : (Ljava/lang/String;)V
    //   1645: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1650: checkcast net/minecraft/sounds/SoundEvent
    //   1653: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1656: fconst_2
    //   1657: fconst_1
    //   1658: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1661: goto -> 1708
    //   1664: aload #18
    //   1666: aload_2
    //   1667: invokevirtual m_20185_ : ()D
    //   1670: aload_2
    //   1671: invokevirtual m_20186_ : ()D
    //   1674: aload_2
    //   1675: invokevirtual m_20189_ : ()D
    //   1678: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1681: new net/minecraft/resources/ResourceLocation
    //   1684: dup
    //   1685: ldc_w 'jujutsucraft:critical'
    //   1688: invokespecial <init> : (Ljava/lang/String;)V
    //   1691: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1696: checkcast net/minecraft/sounds/SoundEvent
    //   1699: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1702: fconst_2
    //   1703: fconst_1
    //   1704: iconst_0
    //   1705: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1708: aload_2
    //   1709: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   1712: ifne -> 1737
    //   1715: aload_2
    //   1716: instanceof net/minecraft/world/entity/LivingEntity
    //   1719: ifeq -> 1737
    //   1722: aload_2
    //   1723: checkcast net/minecraft/world/entity/LivingEntity
    //   1726: astore #18
    //   1728: aload #18
    //   1730: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1733: iconst_1
    //   1734: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1737: aload_2
    //   1738: instanceof net/minecraft/world/entity/LivingEntity
    //   1741: ifeq -> 1790
    //   1744: aload_2
    //   1745: checkcast net/minecraft/world/entity/LivingEntity
    //   1748: astore #18
    //   1750: aload #18
    //   1752: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1755: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1758: invokevirtual get : ()Ljava/lang/Object;
    //   1761: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1764: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1767: ifeq -> 1790
    //   1770: aload #18
    //   1772: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1775: invokevirtual get : ()Ljava/lang/Object;
    //   1778: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1781: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1784: ldc2_w -5.0
    //   1787: invokevirtual m_22100_ : (D)V
    //   1790: aload_2
    //   1791: instanceof net/minecraft/world/entity/LivingEntity
    //   1794: ifeq -> 1841
    //   1797: aload_2
    //   1798: checkcast net/minecraft/world/entity/LivingEntity
    //   1801: astore #18
    //   1803: aload #18
    //   1805: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1808: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1811: invokevirtual get : ()Ljava/lang/Object;
    //   1814: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1817: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1820: ifeq -> 1841
    //   1823: aload #18
    //   1825: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1828: invokevirtual get : ()Ljava/lang/Object;
    //   1831: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1834: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1837: dconst_0
    //   1838: invokevirtual m_22100_ : (D)V
    //   1841: aload_0
    //   1842: aload_2
    //   1843: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1846: dconst_0
    //   1847: dreturn
    //   1848: aload_1
    //   1849: instanceof net/minecraft/world/entity/LivingEntity
    //   1852: ifeq -> 1898
    //   1855: aload_1
    //   1856: checkcast net/minecraft/world/entity/LivingEntity
    //   1859: astore #15
    //   1861: aload #15
    //   1863: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   1866: invokevirtual get : ()Ljava/lang/Object;
    //   1869: checkcast net/minecraft/world/effect/MobEffect
    //   1872: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1875: ifeq -> 1898
    //   1878: aload #15
    //   1880: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   1883: invokevirtual get : ()Ljava/lang/Object;
    //   1886: checkcast net/minecraft/world/effect/MobEffect
    //   1889: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1892: invokevirtual m_19564_ : ()I
    //   1895: goto -> 1899
    //   1898: iconst_0
    //   1899: ifle -> 1956
    //   1902: aload_1
    //   1903: instanceof net/minecraft/world/entity/player/Player
    //   1906: ifeq -> 1930
    //   1909: dload #5
    //   1911: ldc2_w 17.0
    //   1914: dcmpl
    //   1915: ifeq -> 1937
    //   1918: dload #7
    //   1920: ldc2_w 17.0
    //   1923: dcmpl
    //   1924: ifne -> 1956
    //   1927: goto -> 1937
    //   1930: aload_1
    //   1931: instanceof net/mcreator/jujutsucraft/entity/TakabaFumihikoEntity
    //   1934: ifeq -> 1956
    //   1937: aload_2
    //   1938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1941: ldc_w 'CursedSpirit'
    //   1944: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1947: ifeq -> 1956
    //   1950: dload_3
    //   1951: ldc2_w 2.0
    //   1954: dmul
    //   1955: dstore_3
    //   1956: aload_1
    //   1957: instanceof net/mcreator/jujutsucraft/entity/PurpleEntity
    //   1960: ifeq -> 1993
    //   1963: aload_1
    //   1964: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1967: ldc_w 'NameRanged_ranged'
    //   1970: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1973: aload_2
    //   1974: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1977: ldc_w 'NameRanged'
    //   1980: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1983: dcmpl
    //   1984: ifne -> 1993
    //   1987: dload_3
    //   1988: ldc2_w 0.5
    //   1991: dmul
    //   1992: dstore_3
    //   1993: aload_1
    //   1994: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1997: ldc_w 'attack'
    //   2000: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2003: ifne -> 2078
    //   2006: aload_2
    //   2007: instanceof net/minecraft/world/entity/LivingEntity
    //   2010: ifeq -> 2042
    //   2013: aload_2
    //   2014: checkcast net/minecraft/world/entity/LivingEntity
    //   2017: astore #15
    //   2019: aload #15
    //   2021: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   2024: invokevirtual get : ()Ljava/lang/Object;
    //   2027: checkcast net/minecraft/world/effect/MobEffect
    //   2030: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2033: ifeq -> 2042
    //   2036: dload_3
    //   2037: ldc2_w 0.75
    //   2040: dmul
    //   2041: dstore_3
    //   2042: aload_2
    //   2043: instanceof net/minecraft/world/entity/LivingEntity
    //   2046: ifeq -> 2078
    //   2049: aload_2
    //   2050: checkcast net/minecraft/world/entity/LivingEntity
    //   2053: astore #15
    //   2055: aload #15
    //   2057: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   2060: invokevirtual get : ()Ljava/lang/Object;
    //   2063: checkcast net/minecraft/world/effect/MobEffect
    //   2066: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2069: ifeq -> 2078
    //   2072: dload_3
    //   2073: ldc2_w 0.9
    //   2076: dmul
    //   2077: dstore_3
    //   2078: dload_3
    //   2079: dreturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #41	-> 0
    //   #42	-> 8
    //   #43	-> 10
    //   #44	-> 12
    //   #45	-> 15
    //   #46	-> 18
    //   #47	-> 21
    //   #48	-> 24
    //   #49	-> 27
    //   #50	-> 30
    //   #51	-> 33
    //   #52	-> 35
    //   #53	-> 42
    //   #54	-> 45
    //   #55	-> 62
    //   #56	-> 69
    //   #58	-> 76
    //   #59	-> 137
    //   #61	-> 190
    //   #60	-> 232
    //   #61	-> 262
    //   #62	-> 292
    //   #63	-> 353
    //   #64	-> 364
    //   #65	-> 373
    //   #66	-> 378
    //   #69	-> 384
    //   #70	-> 393
    //   #71	-> 398
    //   #72	-> 440
    //   #71	-> 468
    //   #73	-> 472
    //   #74	-> 485
    //   #75	-> 500
    //   #76	-> 513
    //   #77	-> 528
    //   #78	-> 541
    //   #79	-> 556
    //   #80	-> 580
    //   #81	-> 602
    //   #82	-> 626
    //   #83	-> 648
    //   #84	-> 672
    //   #85	-> 700
    //   #86	-> 724
    //   #87	-> 752
    //   #88	-> 758
    //   #90	-> 760
    //   #91	-> 770
    //   #92	-> 779
    //   #93	-> 793
    //   #94	-> 812
    //   #95	-> 849
    //   #96	-> 874
    //   #99	-> 880
    //   #100	-> 889
    //   #101	-> 915
    //   #103	-> 924
    //   #104	-> 950
    //   #105	-> 985
    //   #107	-> 991
    //   #108	-> 1004
    //   #113	-> 1010
    //   #114	-> 1064
    //   #115	-> 1099
    //   #116	-> 1151
    //   #117	-> 1201
    //   #118	-> 1237
    //   #119	-> 1252
    //   #121	-> 1265
    //   #122	-> 1280
    //   #124	-> 1293
    //   #125	-> 1307
    //   #126	-> 1327
    //   #127	-> 1347
    //   #128	-> 1368
    //   #129	-> 1389
    //   #130	-> 1410
    //   #131	-> 1434
    //   #132	-> 1456
    //   #134	-> 1497
    //   #135	-> 1500
    //   #136	-> 1509
    //   #137	-> 1518
    //   #138	-> 1528
    //   #139	-> 1538
    //   #140	-> 1548
    //   #141	-> 1558
    //   #142	-> 1573
    //   #143	-> 1583
    //   #146	-> 1593
    //   #147	-> 1606
    //   #148	-> 1614
    //   #151	-> 1664
    //   #154	-> 1708
    //   #155	-> 1715
    //   #156	-> 1728
    //   #158	-> 1737
    //   #159	-> 1770
    //   #160	-> 1790
    //   #161	-> 1823
    //   #162	-> 1841
    //   #163	-> 1846
    //   #168	-> 1848
    //   #169	-> 1902
    //   #170	-> 1937
    //   #171	-> 1950
    //   #175	-> 1956
    //   #176	-> 1963
    //   #177	-> 1987
    //   #180	-> 1993
    //   #181	-> 2006
    //   #182	-> 2036
    //   #184	-> 2042
    //   #185	-> 2072
    //   #188	-> 2078
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   45	31	15	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   89	37	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   166	17	15	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   238	17	16	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   268	17	15	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   453	8	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   485	15	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   513	15	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   541	15	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   569	33	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   615	33	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   661	39	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   713	39	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   799	49	15	_plr24	Lnet/minecraft/server/level/ServerPlayer;
    //   1023	37	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1164	8	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1207	17	17	_livEnt40	Lnet/minecraft/world/entity/LivingEntity;
    //   1423	33	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1573	20	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1500	93	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   1606	102	18	_level	Lnet/minecraft/world/level/Level;
    //   1728	9	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1750	40	18	_livingEntity72	Lnet/minecraft/world/entity/LivingEntity;
    //   1803	38	18	_livingEntity73	Lnet/minecraft/world/entity/LivingEntity;
    //   1861	37	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2019	23	15	_livEnt82	Lnet/minecraft/world/entity/LivingEntity;
    //   2055	23	15	_livEnt83	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2080	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2080	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	2080	2	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   12	2068	3	damage	D
    //   15	2065	5	player_ct1	D
    //   18	2062	7	player_ct2	D
    //   21	2059	9	skill	D
    //   24	2056	11	PhysicalGifted	Z
    //   27	2053	12	Thunder	Z
    //   30	2050	13	Sukuna	Z
    //   33	2047	14	Mahito	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ChangeDamage1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */