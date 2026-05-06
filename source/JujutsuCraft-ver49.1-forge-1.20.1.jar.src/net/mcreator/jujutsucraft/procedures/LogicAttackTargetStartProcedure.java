package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class LogicAttackTargetStartProcedure {
  public static boolean execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: instanceof net/minecraft/world/entity/Mob
    //   4: ifeq -> 15
    //   7: aload_1
    //   8: checkcast net/minecraft/world/entity/Mob
    //   11: astore_2
    //   12: goto -> 17
    //   15: iconst_0
    //   16: ireturn
    //   17: aload_2
    //   18: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   21: astore_3
    //   22: aload_3
    //   23: instanceof net/minecraft/world/entity/LivingEntity
    //   26: ifeq -> 38
    //   29: aload_3
    //   30: checkcast net/minecraft/world/entity/LivingEntity
    //   33: astore #4
    //   35: goto -> 40
    //   38: iconst_1
    //   39: ireturn
    //   40: aload_1
    //   41: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   44: astore #5
    //   46: aload_3
    //   47: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   50: astore #6
    //   52: aload #5
    //   54: ldc 'friend_num'
    //   56: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   59: dstore #7
    //   61: dload #7
    //   63: dconst_0
    //   64: dcmpl
    //   65: ifeq -> 83
    //   68: dload #7
    //   70: aload #6
    //   72: ldc 'friend_num'
    //   74: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   77: dcmpl
    //   78: ifne -> 83
    //   81: iconst_0
    //   82: ireturn
    //   83: aload #5
    //   85: ldc 'TARGET_UUID'
    //   87: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   90: aload_3
    //   91: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   94: invokevirtual equals : (Ljava/lang/Object;)Z
    //   97: ifeq -> 102
    //   100: iconst_1
    //   101: ireturn
    //   102: aload_1
    //   103: astore #9
    //   105: aload_3
    //   106: astore #10
    //   108: iconst_0
    //   109: istore #11
    //   111: aload #9
    //   113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   116: ldc 'OWNER_UUID'
    //   118: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   121: astore #12
    //   123: aload #12
    //   125: invokevirtual isEmpty : ()Z
    //   128: ifne -> 175
    //   131: iload #11
    //   133: iconst_5
    //   134: if_icmpge -> 175
    //   137: aload_0
    //   138: aload #12
    //   140: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   143: astore #13
    //   145: aload #13
    //   147: instanceof net/minecraft/world/entity/LivingEntity
    //   150: ifeq -> 175
    //   153: aload #13
    //   155: astore #9
    //   157: aload #9
    //   159: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   162: ldc 'OWNER_UUID'
    //   164: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   167: astore #12
    //   169: iinc #11, 1
    //   172: goto -> 123
    //   175: iconst_0
    //   176: istore #11
    //   178: aload #10
    //   180: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   183: ldc 'OWNER_UUID'
    //   185: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   188: astore #13
    //   190: aload #13
    //   192: invokevirtual isEmpty : ()Z
    //   195: ifne -> 242
    //   198: iload #11
    //   200: iconst_5
    //   201: if_icmpge -> 242
    //   204: aload_0
    //   205: aload #13
    //   207: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   210: astore #14
    //   212: aload #14
    //   214: instanceof net/minecraft/world/entity/LivingEntity
    //   217: ifeq -> 242
    //   220: aload #14
    //   222: astore #10
    //   224: aload #10
    //   226: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   229: ldc 'OWNER_UUID'
    //   231: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   234: astore #13
    //   236: iinc #11, 1
    //   239: goto -> 190
    //   242: iconst_1
    //   243: istore #14
    //   245: aload #9
    //   247: instanceof net/minecraft/world/entity/player/Player
    //   250: ifne -> 266
    //   253: aload #9
    //   255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   258: ldc 'Player'
    //   260: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   263: ifeq -> 270
    //   266: iconst_1
    //   267: goto -> 271
    //   270: iconst_0
    //   271: istore #15
    //   273: aload #10
    //   275: instanceof net/minecraft/world/entity/player/Player
    //   278: ifne -> 294
    //   281: aload #10
    //   283: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   286: ldc 'Player'
    //   288: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   291: ifeq -> 298
    //   294: iconst_1
    //   295: goto -> 299
    //   298: iconst_0
    //   299: istore #16
    //   301: iload #15
    //   303: ifeq -> 337
    //   306: iload #16
    //   308: ifeq -> 337
    //   311: aload_0
    //   312: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
    //   317: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
    //   322: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModGameRules.JUJUTSUPVP : Lnet/minecraft/world/level/GameRules$Key;
    //   325: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
    //   328: ifne -> 564
    //   331: iconst_0
    //   332: istore #14
    //   334: goto -> 564
    //   337: aload #9
    //   339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   342: ldc 'JujutsuSorcerer'
    //   344: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   347: ifne -> 360
    //   350: aload #5
    //   352: ldc 'JujutsuSorcerer'
    //   354: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   357: ifeq -> 389
    //   360: aload #10
    //   362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   365: ldc 'JujutsuSorcerer'
    //   367: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   370: ifne -> 383
    //   373: aload #6
    //   375: ldc 'JujutsuSorcerer'
    //   377: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   380: ifeq -> 389
    //   383: iconst_0
    //   384: istore #14
    //   386: goto -> 564
    //   389: aload #9
    //   391: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   394: ldc 'CursedSpirit'
    //   396: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   399: ifne -> 428
    //   402: aload #9
    //   404: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   407: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   410: new net/minecraft/resources/ResourceLocation
    //   413: dup
    //   414: ldc 'jujutsucraft:transfigured_human'
    //   416: invokespecial <init> : (Ljava/lang/String;)V
    //   419: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   422: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   425: ifeq -> 473
    //   428: aload #10
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'CursedSpirit'
    //   435: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   438: ifne -> 467
    //   441: aload #10
    //   443: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   446: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   449: new net/minecraft/resources/ResourceLocation
    //   452: dup
    //   453: ldc 'jujutsucraft:transfigured_human'
    //   455: invokespecial <init> : (Ljava/lang/String;)V
    //   458: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   461: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   464: ifeq -> 473
    //   467: iconst_0
    //   468: istore #14
    //   470: goto -> 564
    //   473: aload #9
    //   475: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   478: ldc 'CurseUser'
    //   480: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   483: ifne -> 496
    //   486: aload #5
    //   488: ldc 'CurseUser'
    //   490: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   493: ifeq -> 564
    //   496: aload #10
    //   498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   501: ldc 'JujutsuSorcerer'
    //   503: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   506: ifne -> 564
    //   509: aload #10
    //   511: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   514: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   517: new net/minecraft/resources/ResourceLocation
    //   520: dup
    //   521: ldc 'curseuser'
    //   523: invokespecial <init> : (Ljava/lang/String;)V
    //   526: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   529: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   532: ifne -> 564
    //   535: aload #10
    //   537: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   540: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   543: new net/minecraft/resources/ResourceLocation
    //   546: dup
    //   547: ldc 'cursedspirit'
    //   549: invokespecial <init> : (Ljava/lang/String;)V
    //   552: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   555: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   558: ifne -> 564
    //   561: iconst_0
    //   562: istore #14
    //   564: aload #9
    //   566: instanceof net/minecraft/world/entity/LivingEntity
    //   569: ifeq -> 596
    //   572: aload #9
    //   574: checkcast net/minecraft/world/entity/LivingEntity
    //   577: astore #17
    //   579: aload #17
    //   581: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   584: invokevirtual get : ()Ljava/lang/Object;
    //   587: checkcast net/minecraft/world/effect/MobEffect
    //   590: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   593: ifne -> 675
    //   596: aload_1
    //   597: instanceof net/minecraft/world/entity/LivingEntity
    //   600: ifeq -> 626
    //   603: aload_1
    //   604: checkcast net/minecraft/world/entity/LivingEntity
    //   607: astore #18
    //   609: aload #18
    //   611: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   614: invokevirtual get : ()Ljava/lang/Object;
    //   617: checkcast net/minecraft/world/effect/MobEffect
    //   620: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   623: ifne -> 675
    //   626: aload #10
    //   628: instanceof net/minecraft/world/entity/LivingEntity
    //   631: ifeq -> 658
    //   634: aload #10
    //   636: checkcast net/minecraft/world/entity/LivingEntity
    //   639: astore #19
    //   641: aload #19
    //   643: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   646: invokevirtual get : ()Ljava/lang/Object;
    //   649: checkcast net/minecraft/world/effect/MobEffect
    //   652: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   655: ifne -> 675
    //   658: aload #4
    //   660: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   663: invokevirtual get : ()Ljava/lang/Object;
    //   666: checkcast net/minecraft/world/effect/MobEffect
    //   669: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   672: ifeq -> 678
    //   675: iconst_1
    //   676: istore #14
    //   678: aload #9
    //   680: instanceof net/mcreator/jujutsucraft/entity/UraumeEntity
    //   683: ifeq -> 738
    //   686: aload #10
    //   688: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/item/ItemStack;
    //   691: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   694: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_FINGER : Lnet/minecraftforge/registries/RegistryObject;
    //   697: invokevirtual get : ()Ljava/lang/Object;
    //   700: if_acmpeq -> 735
    //   703: aload #10
    //   705: instanceof net/minecraft/world/entity/LivingEntity
    //   708: ifeq -> 738
    //   711: aload #10
    //   713: checkcast net/minecraft/world/entity/LivingEntity
    //   716: astore #17
    //   718: aload #17
    //   720: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   723: invokevirtual get : ()Ljava/lang/Object;
    //   726: checkcast net/minecraft/world/effect/MobEffect
    //   729: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   732: ifeq -> 738
    //   735: iconst_0
    //   736: istore #14
    //   738: aload #9
    //   740: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   743: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   746: new net/minecraft/resources/ResourceLocation
    //   749: dup
    //   750: ldc 'jujutsucraft:death_painting'
    //   752: invokespecial <init> : (Ljava/lang/String;)V
    //   755: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   758: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   761: ifeq -> 873
    //   764: iconst_0
    //   765: istore #17
    //   767: aload #10
    //   769: instanceof net/minecraft/world/entity/player/Player
    //   772: ifeq -> 840
    //   775: aload #10
    //   777: checkcast net/minecraft/world/entity/player/Player
    //   780: astore #18
    //   782: aload #18
    //   784: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   787: aconst_null
    //   788: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   791: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   794: dup
    //   795: invokespecial <init> : ()V
    //   798: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   801: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   804: astore #19
    //   806: aload #19
    //   808: getfield PlayerCurseTechnique : D
    //   811: ldc2_w 21.0
    //   814: dcmpl
    //   815: ifeq -> 830
    //   818: aload #19
    //   820: getfield PlayerCurseTechnique2 : D
    //   823: ldc2_w 21.0
    //   826: dcmpl
    //   827: ifne -> 834
    //   830: iconst_1
    //   831: goto -> 835
    //   834: iconst_0
    //   835: istore #17
    //   837: goto -> 865
    //   840: aload #10
    //   842: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   845: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   848: new net/minecraft/resources/ResourceLocation
    //   851: dup
    //   852: ldc 'jujutsucraft:death_painting'
    //   854: invokespecial <init> : (Ljava/lang/String;)V
    //   857: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   860: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   863: istore #17
    //   865: iload #17
    //   867: ifeq -> 873
    //   870: iconst_0
    //   871: istore #14
    //   873: aload #9
    //   875: instanceof net/minecraft/world/entity/LivingEntity
    //   878: ifeq -> 909
    //   881: aload #9
    //   883: checkcast net/minecraft/world/entity/LivingEntity
    //   886: astore #18
    //   888: aload #18
    //   890: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   893: invokevirtual get : ()Ljava/lang/Object;
    //   896: checkcast net/minecraft/world/effect/MobEffect
    //   899: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   902: ifeq -> 909
    //   905: iconst_1
    //   906: goto -> 910
    //   909: iconst_0
    //   910: istore #17
    //   912: aload #10
    //   914: instanceof net/minecraft/world/entity/LivingEntity
    //   917: ifeq -> 948
    //   920: aload #10
    //   922: checkcast net/minecraft/world/entity/LivingEntity
    //   925: astore #19
    //   927: aload #19
    //   929: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   932: invokevirtual get : ()Ljava/lang/Object;
    //   935: checkcast net/minecraft/world/effect/MobEffect
    //   938: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   941: ifeq -> 948
    //   944: iconst_1
    //   945: goto -> 949
    //   948: iconst_0
    //   949: istore #18
    //   951: aload #9
    //   953: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   956: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   959: new net/minecraft/resources/ResourceLocation
    //   962: dup
    //   963: ldc 'forge:group_1'
    //   965: invokespecial <init> : (Ljava/lang/String;)V
    //   968: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   971: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   974: ifne -> 1003
    //   977: aload #9
    //   979: instanceof net/minecraft/world/entity/player/Player
    //   982: ifeq -> 1055
    //   985: aload #9
    //   987: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   990: ldc 'CurseUser'
    //   992: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   995: ifeq -> 1055
    //   998: iload #17
    //   1000: ifne -> 1055
    //   1003: aload #10
    //   1005: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1008: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1011: new net/minecraft/resources/ResourceLocation
    //   1014: dup
    //   1015: ldc 'forge:group_1'
    //   1017: invokespecial <init> : (Ljava/lang/String;)V
    //   1020: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1023: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1026: ifne -> 1315
    //   1029: aload #10
    //   1031: instanceof net/minecraft/world/entity/player/Player
    //   1034: ifeq -> 1055
    //   1037: aload #10
    //   1039: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1042: ldc 'CurseUser'
    //   1044: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1047: ifeq -> 1055
    //   1050: iload #18
    //   1052: ifeq -> 1315
    //   1055: aload #9
    //   1057: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1060: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1063: new net/minecraft/resources/ResourceLocation
    //   1066: dup
    //   1067: ldc 'forge:group_2'
    //   1069: invokespecial <init> : (Ljava/lang/String;)V
    //   1072: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1075: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1078: ifeq -> 1107
    //   1081: aload #10
    //   1083: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1086: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1089: new net/minecraft/resources/ResourceLocation
    //   1092: dup
    //   1093: ldc 'forge:group_2'
    //   1095: invokespecial <init> : (Ljava/lang/String;)V
    //   1098: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1101: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1104: ifne -> 1315
    //   1107: aload #9
    //   1109: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1112: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1115: new net/minecraft/resources/ResourceLocation
    //   1118: dup
    //   1119: ldc 'forge:group_3'
    //   1121: invokespecial <init> : (Ljava/lang/String;)V
    //   1124: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1127: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1130: ifeq -> 1159
    //   1133: aload #10
    //   1135: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1138: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1141: new net/minecraft/resources/ResourceLocation
    //   1144: dup
    //   1145: ldc 'forge:group_3'
    //   1147: invokespecial <init> : (Ljava/lang/String;)V
    //   1150: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1153: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1156: ifne -> 1315
    //   1159: aload #9
    //   1161: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1164: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1167: new net/minecraft/resources/ResourceLocation
    //   1170: dup
    //   1171: ldc 'forge:group_4'
    //   1173: invokespecial <init> : (Ljava/lang/String;)V
    //   1176: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1179: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1182: ifeq -> 1211
    //   1185: aload #10
    //   1187: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1190: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1193: new net/minecraft/resources/ResourceLocation
    //   1196: dup
    //   1197: ldc 'forge:group_4'
    //   1199: invokespecial <init> : (Ljava/lang/String;)V
    //   1202: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1205: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1208: ifne -> 1315
    //   1211: aload #9
    //   1213: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1216: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1219: new net/minecraft/resources/ResourceLocation
    //   1222: dup
    //   1223: ldc 'forge:group_5'
    //   1225: invokespecial <init> : (Ljava/lang/String;)V
    //   1228: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1231: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1234: ifeq -> 1263
    //   1237: aload #10
    //   1239: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1242: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1245: new net/minecraft/resources/ResourceLocation
    //   1248: dup
    //   1249: ldc 'forge:group_5'
    //   1251: invokespecial <init> : (Ljava/lang/String;)V
    //   1254: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1257: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1260: ifne -> 1315
    //   1263: aload #9
    //   1265: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1268: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1271: new net/minecraft/resources/ResourceLocation
    //   1274: dup
    //   1275: ldc 'jujutsucraft:zenin'
    //   1277: invokespecial <init> : (Ljava/lang/String;)V
    //   1280: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1283: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1286: ifeq -> 1318
    //   1289: aload #10
    //   1291: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1294: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1297: new net/minecraft/resources/ResourceLocation
    //   1300: dup
    //   1301: ldc 'jujutsucraft:zenin'
    //   1303: invokespecial <init> : (Ljava/lang/String;)V
    //   1306: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1309: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1312: ifeq -> 1318
    //   1315: iconst_0
    //   1316: istore #14
    //   1318: aload_3
    //   1319: instanceof net/minecraft/world/entity/Mob
    //   1322: ifeq -> 1339
    //   1325: aload_3
    //   1326: checkcast net/minecraft/world/entity/Mob
    //   1329: astore #20
    //   1331: aload #20
    //   1333: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1336: goto -> 1340
    //   1339: aconst_null
    //   1340: astore #19
    //   1342: aload #19
    //   1344: instanceof net/minecraft/world/entity/LivingEntity
    //   1347: ifeq -> 1412
    //   1350: aload #6
    //   1352: ldc 'cnt_target'
    //   1354: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1357: ldc2_w 6.0
    //   1360: dcmpl
    //   1361: ifle -> 1412
    //   1364: dload #7
    //   1366: dconst_0
    //   1367: dcmpl
    //   1368: ifeq -> 1390
    //   1371: dload #7
    //   1373: aload #19
    //   1375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1378: ldc 'friend_num'
    //   1380: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1383: dcmpl
    //   1384: ifne -> 1390
    //   1387: iconst_1
    //   1388: istore #14
    //   1390: aload #9
    //   1392: aload #19
    //   1394: invokevirtual m_7307_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1397: ifeq -> 1403
    //   1400: iconst_1
    //   1401: istore #14
    //   1403: aload #19
    //   1405: aload_1
    //   1406: if_acmpne -> 1412
    //   1409: iconst_1
    //   1410: istore #14
    //   1412: aload #9
    //   1414: aload #10
    //   1416: if_acmpne -> 1422
    //   1419: iconst_0
    //   1420: istore #14
    //   1422: aload_1
    //   1423: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1426: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1429: new net/minecraft/resources/ResourceLocation
    //   1432: dup
    //   1433: ldc 'jujutsucraft:ten_shadows_technique'
    //   1435: invokespecial <init> : (Ljava/lang/String;)V
    //   1438: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1441: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1444: ifeq -> 1502
    //   1447: aload #5
    //   1449: ldc 'Ambush'
    //   1451: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1454: ifne -> 1502
    //   1457: aload_3
    //   1458: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1461: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1464: new net/minecraft/resources/ResourceLocation
    //   1467: dup
    //   1468: ldc 'jujutsucraft:ten_shadows_technique'
    //   1470: invokespecial <init> : (Ljava/lang/String;)V
    //   1473: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1476: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1479: ifne -> 1485
    //   1482: iconst_1
    //   1483: istore #14
    //   1485: aload_1
    //   1486: instanceof net/mcreator/jujutsucraft/entity/RabbitEscapeEntity
    //   1489: ifeq -> 1502
    //   1492: aload_3
    //   1493: instanceof net/mcreator/jujutsucraft/entity/RabbitEscapeEntity
    //   1496: ifeq -> 1502
    //   1499: iconst_0
    //   1500: istore #14
    //   1502: iload #14
    //   1504: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 15
    //   #24	-> 17
    //   #25	-> 22
    //   #26	-> 38
    //   #28	-> 40
    //   #29	-> 46
    //   #31	-> 52
    //   #32	-> 61
    //   #33	-> 81
    //   #35	-> 83
    //   #36	-> 100
    //   #39	-> 102
    //   #40	-> 105
    //   #42	-> 108
    //   #43	-> 111
    //   #44	-> 123
    //   #45	-> 137
    //   #46	-> 145
    //   #47	-> 153
    //   #48	-> 157
    //   #52	-> 169
    //   #53	-> 172
    //   #55	-> 175
    //   #56	-> 178
    //   #57	-> 190
    //   #58	-> 204
    //   #59	-> 212
    //   #60	-> 220
    //   #61	-> 224
    //   #65	-> 236
    //   #66	-> 239
    //   #68	-> 242
    //   #70	-> 245
    //   #71	-> 273
    //   #73	-> 301
    //   #74	-> 311
    //   #75	-> 331
    //   #78	-> 337
    //   #79	-> 362
    //   #80	-> 383
    //   #82	-> 389
    //   #83	-> 430
    //   #84	-> 467
    //   #86	-> 473
    //   #87	-> 496
    //   #88	-> 511
    //   #89	-> 537
    //   #90	-> 561
    //   #95	-> 564
    //   #96	-> 603
    //   #97	-> 634
    //   #98	-> 663
    //   #99	-> 675
    //   #102	-> 678
    //   #103	-> 686
    //   #104	-> 711
    //   #105	-> 735
    //   #109	-> 738
    //   #110	-> 764
    //   #111	-> 767
    //   #112	-> 782
    //   #113	-> 806
    //   #114	-> 837
    //   #115	-> 840
    //   #117	-> 865
    //   #120	-> 873
    //   #121	-> 912
    //   #123	-> 951
    //   #124	-> 953
    //   #125	-> 1005
    //   #126	-> 1057
    //   #127	-> 1109
    //   #128	-> 1161
    //   #129	-> 1213
    //   #130	-> 1265
    //   #132	-> 1315
    //   #135	-> 1318
    //   #136	-> 1342
    //   #138	-> 1364
    //   #139	-> 1387
    //   #141	-> 1390
    //   #142	-> 1400
    //   #144	-> 1403
    //   #145	-> 1409
    //   #149	-> 1412
    //   #150	-> 1419
    //   #153	-> 1422
    //   #154	-> 1457
    //   #155	-> 1482
    //   #157	-> 1485
    //   #158	-> 1499
    //   #162	-> 1502
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   12	3	2	mob	Lnet/minecraft/world/entity/Mob;
    //   35	3	4	livingTarget	Lnet/minecraft/world/entity/LivingEntity;
    //   145	27	13	found	Lnet/minecraft/world/entity/Entity;
    //   212	27	14	found	Lnet/minecraft/world/entity/Entity;
    //   579	17	17	le	Lnet/minecraft/world/entity/LivingEntity;
    //   609	17	18	le2	Lnet/minecraft/world/entity/LivingEntity;
    //   641	17	19	le3	Lnet/minecraft/world/entity/LivingEntity;
    //   718	17	17	le	Lnet/minecraft/world/entity/LivingEntity;
    //   806	31	19	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   782	58	18	pTarget	Lnet/minecraft/world/entity/player/Player;
    //   767	106	17	targetIsItadori	Z
    //   888	21	18	le	Lnet/minecraft/world/entity/LivingEntity;
    //   927	21	19	le	Lnet/minecraft/world/entity/LivingEntity;
    //   1331	8	20	m	Lnet/minecraft/world/entity/Mob;
    //   0	1505	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1505	1	entity	Lnet/minecraft/world/entity/Entity;
    //   17	1488	2	mob	Lnet/minecraft/world/entity/Mob;
    //   22	1483	3	target	Lnet/minecraft/world/entity/Entity;
    //   40	1465	4	livingTarget	Lnet/minecraft/world/entity/LivingEntity;
    //   46	1459	5	entityData	Lnet/minecraft/nbt/CompoundTag;
    //   52	1453	6	targetData	Lnet/minecraft/nbt/CompoundTag;
    //   61	1444	7	friendNum	D
    //   105	1400	9	event_owner	Lnet/minecraft/world/entity/Entity;
    //   108	1397	10	target_owner	Lnet/minecraft/world/entity/Entity;
    //   111	1394	11	safeCounter	I
    //   123	1382	12	ownerUUID	Ljava/lang/String;
    //   190	1315	13	t_ownerUUID	Ljava/lang/String;
    //   245	1260	14	logic_a	Z
    //   273	1232	15	eOwnerIsPlayer	Z
    //   301	1204	16	tOwnerIsPlayer	Z
    //   912	593	17	eSukuna	Z
    //   951	554	18	tSukuna	Z
    //   1342	163	19	targetsTarget	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicAttackTargetStartProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */