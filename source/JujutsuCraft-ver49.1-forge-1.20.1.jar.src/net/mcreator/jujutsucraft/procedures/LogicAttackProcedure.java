package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class LogicAttackProcedure {
  public static boolean execute(LevelAccessor world, Entity entity, Entity entityiterator) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 13
    //   4: aload_2
    //   5: ifnull -> 13
    //   8: aload_1
    //   9: aload_2
    //   10: if_acmpne -> 15
    //   13: iconst_0
    //   14: ireturn
    //   15: aload_2
    //   16: instanceof net/minecraft/world/entity/LivingEntity
    //   19: ifne -> 24
    //   22: iconst_0
    //   23: ireturn
    //   24: aload_1
    //   25: astore_3
    //   26: aload_2
    //   27: astore #4
    //   29: iconst_0
    //   30: istore #5
    //   32: aload_3
    //   33: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   36: ldc 'OWNER_UUID'
    //   38: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   41: astore #6
    //   43: aload #6
    //   45: invokevirtual isEmpty : ()Z
    //   48: ifne -> 93
    //   51: iload #5
    //   53: iconst_5
    //   54: if_icmpge -> 93
    //   57: aload_0
    //   58: aload #6
    //   60: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   63: astore #7
    //   65: aload #7
    //   67: instanceof net/minecraft/world/entity/LivingEntity
    //   70: ifeq -> 93
    //   73: aload #7
    //   75: astore_3
    //   76: aload_3
    //   77: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   80: ldc 'OWNER_UUID'
    //   82: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   85: astore #6
    //   87: iinc #5, 1
    //   90: goto -> 43
    //   93: iconst_0
    //   94: istore #5
    //   96: aload #4
    //   98: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   101: ldc 'OWNER_UUID'
    //   103: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   106: astore #7
    //   108: aload #7
    //   110: invokevirtual isEmpty : ()Z
    //   113: ifne -> 160
    //   116: iload #5
    //   118: iconst_5
    //   119: if_icmpge -> 160
    //   122: aload_0
    //   123: aload #7
    //   125: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   128: astore #8
    //   130: aload #8
    //   132: instanceof net/minecraft/world/entity/LivingEntity
    //   135: ifeq -> 160
    //   138: aload #8
    //   140: astore #4
    //   142: aload #4
    //   144: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   147: ldc 'OWNER_UUID'
    //   149: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   152: astore #7
    //   154: iinc #5, 1
    //   157: goto -> 108
    //   160: aload_1
    //   161: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   164: ldc 'onlyLiving'
    //   166: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   169: ifeq -> 199
    //   172: aload_2
    //   173: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   176: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   179: new net/minecraft/resources/ResourceLocation
    //   182: dup
    //   183: ldc 'forge:not_living'
    //   185: invokespecial <init> : (Ljava/lang/String;)V
    //   188: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   191: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   194: ifeq -> 199
    //   197: iconst_0
    //   198: ireturn
    //   199: aload_1
    //   200: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   203: ldc 'onlyRanged'
    //   205: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   208: ifeq -> 238
    //   211: aload_2
    //   212: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   215: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   218: new net/minecraft/resources/ResourceLocation
    //   221: dup
    //   222: ldc 'forge:ranged_ammo'
    //   224: invokespecial <init> : (Ljava/lang/String;)V
    //   227: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   230: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   233: ifne -> 238
    //   236: iconst_0
    //   237: ireturn
    //   238: aload_2
    //   239: invokevirtual m_20147_ : ()Z
    //   242: ifeq -> 247
    //   245: iconst_0
    //   246: ireturn
    //   247: aload_2
    //   248: instanceof net/minecraft/world/entity/player/Player
    //   251: ifeq -> 281
    //   254: aload_2
    //   255: checkcast net/minecraft/world/entity/player/Player
    //   258: astore #8
    //   260: aload #8
    //   262: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   265: getfield f_35937_ : Z
    //   268: ifne -> 279
    //   271: aload #8
    //   273: invokevirtual m_5833_ : ()Z
    //   276: ifeq -> 281
    //   279: iconst_0
    //   280: ireturn
    //   281: aload_1
    //   282: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   285: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   288: new net/minecraft/resources/ResourceLocation
    //   291: dup
    //   292: ldc 'forge:not_living'
    //   294: invokespecial <init> : (Ljava/lang/String;)V
    //   297: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   300: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   303: ifeq -> 314
    //   306: aload_1
    //   307: invokevirtual m_146895_ : ()Lnet/minecraft/world/entity/Entity;
    //   310: aload_2
    //   311: if_acmpeq -> 347
    //   314: aload_2
    //   315: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   318: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   321: new net/minecraft/resources/ResourceLocation
    //   324: dup
    //   325: ldc 'forge:not_living'
    //   327: invokespecial <init> : (Ljava/lang/String;)V
    //   330: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   333: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   336: ifeq -> 349
    //   339: aload_2
    //   340: invokevirtual m_146895_ : ()Lnet/minecraft/world/entity/Entity;
    //   343: aload_1
    //   344: if_acmpne -> 349
    //   347: iconst_0
    //   348: ireturn
    //   349: iconst_1
    //   350: istore #8
    //   352: aload_3
    //   353: instanceof net/minecraft/world/entity/player/Player
    //   356: istore #9
    //   358: aload #4
    //   360: instanceof net/minecraft/world/entity/player/Player
    //   363: istore #10
    //   365: iload #9
    //   367: ifeq -> 401
    //   370: iload #10
    //   372: ifeq -> 401
    //   375: aload_0
    //   376: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
    //   381: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
    //   386: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModGameRules.JUJUTSUPVP : Lnet/minecraft/world/level/GameRules$Key;
    //   389: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
    //   392: ifne -> 563
    //   395: iconst_0
    //   396: istore #8
    //   398: goto -> 563
    //   401: aload_3
    //   402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   405: ldc 'JujutsuSorcerer'
    //   407: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   410: ifne -> 425
    //   413: aload_1
    //   414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   417: ldc 'JujutsuSorcerer'
    //   419: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   422: ifeq -> 456
    //   425: aload #4
    //   427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   430: ldc 'JujutsuSorcerer'
    //   432: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   435: ifne -> 450
    //   438: aload_2
    //   439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   442: ldc 'JujutsuSorcerer'
    //   444: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   447: ifeq -> 456
    //   450: iconst_0
    //   451: istore #8
    //   453: goto -> 563
    //   456: aload_3
    //   457: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   460: ldc 'CursedSpirit'
    //   462: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   465: ifne -> 480
    //   468: aload_1
    //   469: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   472: ldc 'CursedSpirit'
    //   474: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   477: ifeq -> 511
    //   480: aload #4
    //   482: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   485: ldc 'CursedSpirit'
    //   487: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   490: ifne -> 505
    //   493: aload_2
    //   494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   497: ldc 'CursedSpirit'
    //   499: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   502: ifeq -> 511
    //   505: iconst_0
    //   506: istore #8
    //   508: goto -> 563
    //   511: aload_3
    //   512: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   515: ldc 'CurseUser'
    //   517: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   520: ifne -> 535
    //   523: aload_1
    //   524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   527: ldc 'CurseUser'
    //   529: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   532: ifeq -> 563
    //   535: aload #4
    //   537: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   540: ldc 'CurseUser'
    //   542: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   545: ifne -> 560
    //   548: aload_2
    //   549: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   552: ldc 'CurseUser'
    //   554: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   557: ifeq -> 563
    //   560: iconst_0
    //   561: istore #8
    //   563: aload_3
    //   564: instanceof net/minecraft/world/entity/LivingEntity
    //   567: ifeq -> 593
    //   570: aload_3
    //   571: checkcast net/minecraft/world/entity/LivingEntity
    //   574: astore #11
    //   576: aload #11
    //   578: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   581: invokevirtual get : ()Ljava/lang/Object;
    //   584: checkcast net/minecraft/world/effect/MobEffect
    //   587: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   590: ifne -> 685
    //   593: aload_1
    //   594: instanceof net/minecraft/world/entity/LivingEntity
    //   597: ifeq -> 623
    //   600: aload_1
    //   601: checkcast net/minecraft/world/entity/LivingEntity
    //   604: astore #12
    //   606: aload #12
    //   608: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   611: invokevirtual get : ()Ljava/lang/Object;
    //   614: checkcast net/minecraft/world/effect/MobEffect
    //   617: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   620: ifne -> 685
    //   623: aload #4
    //   625: instanceof net/minecraft/world/entity/LivingEntity
    //   628: ifeq -> 655
    //   631: aload #4
    //   633: checkcast net/minecraft/world/entity/LivingEntity
    //   636: astore #13
    //   638: aload #13
    //   640: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   643: invokevirtual get : ()Ljava/lang/Object;
    //   646: checkcast net/minecraft/world/effect/MobEffect
    //   649: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   652: ifne -> 685
    //   655: aload_2
    //   656: instanceof net/minecraft/world/entity/LivingEntity
    //   659: ifeq -> 688
    //   662: aload_2
    //   663: checkcast net/minecraft/world/entity/LivingEntity
    //   666: astore #14
    //   668: aload #14
    //   670: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   673: invokevirtual get : ()Ljava/lang/Object;
    //   676: checkcast net/minecraft/world/effect/MobEffect
    //   679: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   682: ifeq -> 688
    //   685: iconst_1
    //   686: istore #8
    //   688: iload #8
    //   690: ifeq -> 1107
    //   693: aload_3
    //   694: instanceof net/mcreator/jujutsucraft/entity/UraumeEntity
    //   697: ifeq -> 752
    //   700: aload #4
    //   702: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/item/ItemStack;
    //   705: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   708: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_FINGER : Lnet/minecraftforge/registries/RegistryObject;
    //   711: invokevirtual get : ()Ljava/lang/Object;
    //   714: if_acmpeq -> 749
    //   717: aload #4
    //   719: instanceof net/minecraft/world/entity/LivingEntity
    //   722: ifeq -> 752
    //   725: aload #4
    //   727: checkcast net/minecraft/world/entity/LivingEntity
    //   730: astore #11
    //   732: aload #11
    //   734: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   737: invokevirtual get : ()Ljava/lang/Object;
    //   740: checkcast net/minecraft/world/effect/MobEffect
    //   743: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   746: ifeq -> 752
    //   749: iconst_0
    //   750: istore #8
    //   752: aload #4
    //   754: instanceof net/mcreator/jujutsucraft/entity/UraumeEntity
    //   757: ifeq -> 809
    //   760: aload_3
    //   761: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/item/ItemStack;
    //   764: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   767: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_FINGER : Lnet/minecraftforge/registries/RegistryObject;
    //   770: invokevirtual get : ()Ljava/lang/Object;
    //   773: if_acmpeq -> 806
    //   776: aload_3
    //   777: instanceof net/minecraft/world/entity/LivingEntity
    //   780: ifeq -> 809
    //   783: aload_3
    //   784: checkcast net/minecraft/world/entity/LivingEntity
    //   787: astore #11
    //   789: aload #11
    //   791: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   794: invokevirtual get : ()Ljava/lang/Object;
    //   797: checkcast net/minecraft/world/effect/MobEffect
    //   800: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   803: ifeq -> 809
    //   806: iconst_0
    //   807: istore #8
    //   809: aload_3
    //   810: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   813: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   816: new net/minecraft/resources/ResourceLocation
    //   819: dup
    //   820: ldc 'forge:group_1'
    //   822: invokespecial <init> : (Ljava/lang/String;)V
    //   825: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   828: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   831: ifne -> 853
    //   834: aload_3
    //   835: instanceof net/minecraft/world/entity/player/Player
    //   838: ifeq -> 900
    //   841: aload_3
    //   842: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   845: ldc 'CurseUser'
    //   847: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   850: ifeq -> 900
    //   853: aload #4
    //   855: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   858: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   861: new net/minecraft/resources/ResourceLocation
    //   864: dup
    //   865: ldc 'forge:group_1'
    //   867: invokespecial <init> : (Ljava/lang/String;)V
    //   870: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   873: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   876: ifne -> 1104
    //   879: aload #4
    //   881: instanceof net/minecraft/world/entity/player/Player
    //   884: ifeq -> 900
    //   887: aload #4
    //   889: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   892: ldc 'CurseUser'
    //   894: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   897: ifne -> 1104
    //   900: aload_3
    //   901: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   904: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   907: new net/minecraft/resources/ResourceLocation
    //   910: dup
    //   911: ldc 'forge:group_2'
    //   913: invokespecial <init> : (Ljava/lang/String;)V
    //   916: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   919: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   922: ifeq -> 951
    //   925: aload #4
    //   927: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   930: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   933: new net/minecraft/resources/ResourceLocation
    //   936: dup
    //   937: ldc 'forge:group_2'
    //   939: invokespecial <init> : (Ljava/lang/String;)V
    //   942: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   945: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   948: ifne -> 1104
    //   951: aload_3
    //   952: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   955: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   958: new net/minecraft/resources/ResourceLocation
    //   961: dup
    //   962: ldc 'forge:group_3'
    //   964: invokespecial <init> : (Ljava/lang/String;)V
    //   967: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   970: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   973: ifeq -> 1002
    //   976: aload #4
    //   978: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   981: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   984: new net/minecraft/resources/ResourceLocation
    //   987: dup
    //   988: ldc 'forge:group_3'
    //   990: invokespecial <init> : (Ljava/lang/String;)V
    //   993: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   996: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   999: ifne -> 1104
    //   1002: aload_3
    //   1003: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1006: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1009: new net/minecraft/resources/ResourceLocation
    //   1012: dup
    //   1013: ldc 'forge:group_4'
    //   1015: invokespecial <init> : (Ljava/lang/String;)V
    //   1018: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1021: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1024: ifeq -> 1053
    //   1027: aload #4
    //   1029: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1032: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1035: new net/minecraft/resources/ResourceLocation
    //   1038: dup
    //   1039: ldc 'forge:group_4'
    //   1041: invokespecial <init> : (Ljava/lang/String;)V
    //   1044: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1047: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1050: ifne -> 1104
    //   1053: aload_3
    //   1054: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1057: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1060: new net/minecraft/resources/ResourceLocation
    //   1063: dup
    //   1064: ldc 'forge:group_5'
    //   1066: invokespecial <init> : (Ljava/lang/String;)V
    //   1069: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1072: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1075: ifeq -> 1107
    //   1078: aload #4
    //   1080: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1083: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1086: new net/minecraft/resources/ResourceLocation
    //   1089: dup
    //   1090: ldc 'forge:group_5'
    //   1092: invokespecial <init> : (Ljava/lang/String;)V
    //   1095: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1098: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1101: ifeq -> 1107
    //   1104: iconst_0
    //   1105: istore #8
    //   1107: iload #8
    //   1109: ifne -> 1262
    //   1112: iload #9
    //   1114: ifeq -> 1187
    //   1117: aload_2
    //   1118: instanceof net/minecraft/world/entity/Mob
    //   1121: ifeq -> 1187
    //   1124: aload_2
    //   1125: checkcast net/minecraft/world/entity/Mob
    //   1128: astore #11
    //   1130: aload #11
    //   1132: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1135: instanceof net/minecraft/world/entity/LivingEntity
    //   1138: ifeq -> 1187
    //   1141: aload_2
    //   1142: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1145: ldc 'cnt_target'
    //   1147: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1150: ldc2_w 6.0
    //   1153: dcmpl
    //   1154: ifle -> 1187
    //   1157: aload #11
    //   1159: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1162: instanceof net/minecraft/world/entity/player/Player
    //   1165: ifne -> 1184
    //   1168: aload #11
    //   1170: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1176: ldc 'Player'
    //   1178: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1181: ifeq -> 1187
    //   1184: iconst_1
    //   1185: istore #8
    //   1187: iload #10
    //   1189: ifeq -> 1262
    //   1192: aload_1
    //   1193: instanceof net/minecraft/world/entity/Mob
    //   1196: ifeq -> 1262
    //   1199: aload_1
    //   1200: checkcast net/minecraft/world/entity/Mob
    //   1203: astore #11
    //   1205: aload #11
    //   1207: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1210: instanceof net/minecraft/world/entity/LivingEntity
    //   1213: ifeq -> 1262
    //   1216: aload_1
    //   1217: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1220: ldc 'cnt_target'
    //   1222: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1225: ldc2_w 6.0
    //   1228: dcmpl
    //   1229: ifle -> 1262
    //   1232: aload #11
    //   1234: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1237: instanceof net/minecraft/world/entity/player/Player
    //   1240: ifne -> 1259
    //   1243: aload #11
    //   1245: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1248: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1251: ldc 'Player'
    //   1253: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1256: ifeq -> 1262
    //   1259: iconst_1
    //   1260: istore #8
    //   1262: aload_1
    //   1263: instanceof net/mcreator/jujutsucraft/entity/CrowEntity
    //   1266: ifeq -> 1279
    //   1269: aload_2
    //   1270: instanceof net/mcreator/jujutsucraft/entity/CrowEntity
    //   1273: ifeq -> 1279
    //   1276: iconst_0
    //   1277: istore #8
    //   1279: iconst_0
    //   1280: istore #11
    //   1282: aload_1
    //   1283: instanceof net/minecraft/world/entity/Mob
    //   1286: ifeq -> 1326
    //   1289: aload_1
    //   1290: checkcast net/minecraft/world/entity/Mob
    //   1293: astore #12
    //   1295: aload #12
    //   1297: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1300: aload_2
    //   1301: if_acmpne -> 1326
    //   1304: aload_1
    //   1305: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1308: ldc 'cnt_target'
    //   1310: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1313: ldc2_w 6.0
    //   1316: dcmpl
    //   1317: ifle -> 1326
    //   1320: iconst_1
    //   1321: istore #11
    //   1323: goto -> 1550
    //   1326: aload_2
    //   1327: instanceof net/minecraft/world/entity/Mob
    //   1330: ifeq -> 1370
    //   1333: aload_2
    //   1334: checkcast net/minecraft/world/entity/Mob
    //   1337: astore #13
    //   1339: aload #13
    //   1341: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1344: aload_1
    //   1345: if_acmpne -> 1370
    //   1348: aload_2
    //   1349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1352: ldc 'cnt_target'
    //   1354: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1357: ldc2_w 6.0
    //   1360: dcmpl
    //   1361: ifle -> 1370
    //   1364: iconst_1
    //   1365: istore #11
    //   1367: goto -> 1550
    //   1370: aload_3
    //   1371: instanceof net/minecraft/world/entity/Mob
    //   1374: ifeq -> 1414
    //   1377: aload_3
    //   1378: checkcast net/minecraft/world/entity/Mob
    //   1381: astore #14
    //   1383: aload #14
    //   1385: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1388: aload_2
    //   1389: if_acmpne -> 1414
    //   1392: aload_3
    //   1393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1396: ldc 'cnt_target'
    //   1398: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1401: ldc2_w 6.0
    //   1404: dcmpl
    //   1405: ifle -> 1414
    //   1408: iconst_1
    //   1409: istore #11
    //   1411: goto -> 1550
    //   1414: aload #4
    //   1416: instanceof net/minecraft/world/entity/Mob
    //   1419: ifeq -> 1461
    //   1422: aload #4
    //   1424: checkcast net/minecraft/world/entity/Mob
    //   1427: astore #15
    //   1429: aload #15
    //   1431: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1434: aload_1
    //   1435: if_acmpne -> 1461
    //   1438: aload #4
    //   1440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1443: ldc 'cnt_target'
    //   1445: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1448: ldc2_w 6.0
    //   1451: dcmpl
    //   1452: ifle -> 1461
    //   1455: iconst_1
    //   1456: istore #11
    //   1458: goto -> 1550
    //   1461: aload_3
    //   1462: instanceof net/minecraft/world/entity/Mob
    //   1465: ifeq -> 1506
    //   1468: aload_3
    //   1469: checkcast net/minecraft/world/entity/Mob
    //   1472: astore #16
    //   1474: aload #16
    //   1476: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1479: aload #4
    //   1481: if_acmpne -> 1506
    //   1484: aload_3
    //   1485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1488: ldc 'cnt_target'
    //   1490: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1493: ldc2_w 6.0
    //   1496: dcmpl
    //   1497: ifle -> 1506
    //   1500: iconst_1
    //   1501: istore #11
    //   1503: goto -> 1550
    //   1506: aload #4
    //   1508: instanceof net/minecraft/world/entity/Mob
    //   1511: ifeq -> 1550
    //   1514: aload #4
    //   1516: checkcast net/minecraft/world/entity/Mob
    //   1519: astore #17
    //   1521: aload #17
    //   1523: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1526: aload_3
    //   1527: if_acmpne -> 1550
    //   1530: aload #4
    //   1532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1535: ldc 'cnt_target'
    //   1537: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1540: ldc2_w 6.0
    //   1543: dcmpl
    //   1544: ifle -> 1550
    //   1547: iconst_1
    //   1548: istore #11
    //   1550: iload #11
    //   1552: ifeq -> 1558
    //   1555: iconst_1
    //   1556: istore #8
    //   1558: aload_3
    //   1559: aload #4
    //   1561: if_acmpne -> 1567
    //   1564: iconst_0
    //   1565: istore #8
    //   1567: aload_1
    //   1568: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1571: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1574: new net/minecraft/resources/ResourceLocation
    //   1577: dup
    //   1578: ldc 'jujutsucraft:ten_shadows_technique'
    //   1580: invokespecial <init> : (Ljava/lang/String;)V
    //   1583: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1586: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1589: ifeq -> 1604
    //   1592: aload_1
    //   1593: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1596: ldc 'Ambush'
    //   1598: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1601: ifeq -> 1641
    //   1604: aload_2
    //   1605: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1608: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1611: new net/minecraft/resources/ResourceLocation
    //   1614: dup
    //   1615: ldc 'jujutsucraft:ten_shadows_technique'
    //   1617: invokespecial <init> : (Ljava/lang/String;)V
    //   1620: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1623: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1626: ifeq -> 1644
    //   1629: aload_2
    //   1630: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1633: ldc 'Ambush'
    //   1635: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1638: ifne -> 1644
    //   1641: iconst_1
    //   1642: istore #8
    //   1644: aload_1
    //   1645: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1648: ldc 'friend_num'
    //   1650: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1653: dconst_0
    //   1654: dcmpl
    //   1655: ifeq -> 1683
    //   1658: aload_1
    //   1659: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1662: ldc 'friend_num'
    //   1664: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1667: aload_2
    //   1668: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1671: ldc 'friend_num'
    //   1673: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1676: dcmpl
    //   1677: ifne -> 1683
    //   1680: iconst_0
    //   1681: istore #8
    //   1683: aload_1
    //   1684: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1687: ldc 'NameRanged_ranged'
    //   1689: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1692: dstore #12
    //   1694: aload_1
    //   1695: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1698: ldc 'NameRanged'
    //   1700: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1703: dstore #14
    //   1705: aload_2
    //   1706: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1709: ldc 'NameRanged'
    //   1711: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1714: dstore #16
    //   1716: aload_2
    //   1717: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1720: ldc 'NameRanged_ranged'
    //   1722: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1725: dstore #18
    //   1727: dload #12
    //   1729: dconst_0
    //   1730: dcmpl
    //   1731: ifeq -> 1811
    //   1734: dload #12
    //   1736: dload #16
    //   1738: dcmpl
    //   1739: ifeq -> 1750
    //   1742: dload #12
    //   1744: dload #18
    //   1746: dcmpl
    //   1747: ifne -> 1753
    //   1750: iconst_0
    //   1751: istore #8
    //   1753: aload_1
    //   1754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1757: ldc 'betrayal'
    //   1759: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1762: ifeq -> 1811
    //   1765: aload #4
    //   1767: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1770: aload_1
    //   1771: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1774: invokevirtual equals : (Ljava/lang/Object;)Z
    //   1777: ifne -> 1795
    //   1780: aload_1
    //   1781: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1784: aload #4
    //   1786: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1789: invokevirtual equals : (Ljava/lang/Object;)Z
    //   1792: ifeq -> 1801
    //   1795: iconst_0
    //   1796: istore #8
    //   1798: goto -> 1811
    //   1801: dload #12
    //   1803: dload #18
    //   1805: dcmpl
    //   1806: ifeq -> 1811
    //   1809: iconst_1
    //   1810: ireturn
    //   1811: dload #14
    //   1813: dconst_0
    //   1814: dcmpl
    //   1815: ifeq -> 1837
    //   1818: dload #14
    //   1820: dload #16
    //   1822: dcmpl
    //   1823: ifeq -> 1834
    //   1826: dload #14
    //   1828: dload #18
    //   1830: dcmpl
    //   1831: ifne -> 1837
    //   1834: iconst_0
    //   1835: istore #8
    //   1837: aload_2
    //   1838: instanceof net/minecraft/world/entity/LivingEntity
    //   1841: ifeq -> 1954
    //   1844: aload_2
    //   1845: checkcast net/minecraft/world/entity/LivingEntity
    //   1848: astore #20
    //   1850: aload #20
    //   1852: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
    //   1855: invokevirtual get : ()Ljava/lang/Object;
    //   1858: checkcast net/minecraft/world/effect/MobEffect
    //   1861: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1864: ifeq -> 1954
    //   1867: aload #20
    //   1869: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   1872: invokevirtual get : ()Ljava/lang/Object;
    //   1875: checkcast net/minecraft/world/effect/MobEffect
    //   1878: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1881: ifeq -> 1954
    //   1884: aload #20
    //   1886: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   1889: invokevirtual get : ()Ljava/lang/Object;
    //   1892: checkcast net/minecraft/world/effect/MobEffect
    //   1895: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1898: invokevirtual m_19564_ : ()I
    //   1901: ifle -> 1954
    //   1904: aload_1
    //   1905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1908: ldc 'skill'
    //   1910: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1913: dstore #21
    //   1915: dload #21
    //   1917: ldc2_w 305.0
    //   1920: dcmpl
    //   1921: iflt -> 1933
    //   1924: dload #21
    //   1926: ldc2_w 310.0
    //   1929: dcmpg
    //   1930: ifle -> 1954
    //   1933: dload #21
    //   1935: ldc2_w 205.0
    //   1938: dcmpl
    //   1939: ifeq -> 1954
    //   1942: dload #21
    //   1944: ldc2_w 705.0
    //   1947: dcmpl
    //   1948: ifeq -> 1954
    //   1951: iconst_0
    //   1952: istore #8
    //   1954: iload #8
    //   1956: ifne -> 1961
    //   1959: iconst_0
    //   1960: ireturn
    //   1961: aload_1
    //   1962: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1965: ldc 'DomainAttack'
    //   1967: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1970: ifeq -> 1984
    //   1973: aload_0
    //   1974: aload_1
    //   1975: aload_2
    //   1976: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1979: ifne -> 1984
    //   1982: iconst_0
    //   1983: ireturn
    //   1984: aload_1
    //   1985: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1988: ldc 'target_type'
    //   1990: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1993: dstore #20
    //   1995: dload #20
    //   1997: dconst_0
    //   1998: dcmpl
    //   1999: ifeq -> 2091
    //   2002: aload_2
    //   2003: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2006: invokevirtual m_7096_ : ()D
    //   2009: dstore #22
    //   2011: aload_2
    //   2012: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2015: invokevirtual m_7098_ : ()D
    //   2018: dstore #24
    //   2020: aload_2
    //   2021: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2024: invokevirtual m_7094_ : ()D
    //   2027: dstore #26
    //   2029: dload #22
    //   2031: dload #22
    //   2033: dmul
    //   2034: dload #24
    //   2036: dload #24
    //   2038: dmul
    //   2039: dadd
    //   2040: dload #26
    //   2042: dload #26
    //   2044: dmul
    //   2045: dadd
    //   2046: dstore #28
    //   2048: dload #20
    //   2050: dconst_1
    //   2051: dcmpl
    //   2052: ifne -> 2064
    //   2055: dload #28
    //   2057: dconst_1
    //   2058: dcmpg
    //   2059: ifgt -> 2091
    //   2062: iconst_0
    //   2063: ireturn
    //   2064: dload #20
    //   2066: ldc2_w 2.0
    //   2069: dcmpl
    //   2070: ifne -> 2091
    //   2073: dload #28
    //   2075: ldc2_w 0.01
    //   2078: dcmpg
    //   2079: ifge -> 2091
    //   2082: aload_2
    //   2083: invokevirtual m_20142_ : ()Z
    //   2086: ifne -> 2091
    //   2089: iconst_0
    //   2090: ireturn
    //   2091: iconst_1
    //   2092: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 13
    //   #26	-> 15
    //   #27	-> 22
    //   #29	-> 24
    //   #30	-> 26
    //   #32	-> 29
    //   #33	-> 32
    //   #34	-> 43
    //   #35	-> 57
    //   #36	-> 65
    //   #37	-> 73
    //   #38	-> 76
    //   #40	-> 87
    //   #41	-> 90
    //   #43	-> 93
    //   #44	-> 96
    //   #45	-> 108
    //   #46	-> 122
    //   #47	-> 130
    //   #48	-> 138
    //   #49	-> 142
    //   #51	-> 154
    //   #52	-> 157
    //   #54	-> 160
    //   #55	-> 199
    //   #57	-> 238
    //   #58	-> 247
    //   #59	-> 260
    //   #62	-> 281
    //   #63	-> 315
    //   #64	-> 347
    //   #67	-> 349
    //   #68	-> 352
    //   #69	-> 358
    //   #71	-> 365
    //   #72	-> 375
    //   #73	-> 401
    //   #74	-> 427
    //   #75	-> 450
    //   #76	-> 456
    //   #77	-> 482
    //   #78	-> 505
    //   #79	-> 511
    //   #80	-> 537
    //   #81	-> 560
    //   #84	-> 563
    //   #85	-> 600
    //   #86	-> 631
    //   #87	-> 662
    //   #88	-> 685
    //   #91	-> 688
    //   #92	-> 693
    //   #93	-> 752
    //   #95	-> 809
    //   #96	-> 810
    //   #97	-> 855
    //   #98	-> 901
    //   #99	-> 952
    //   #100	-> 1003
    //   #101	-> 1054
    //   #102	-> 1104
    //   #105	-> 1107
    //   #106	-> 1112
    //   #107	-> 1157
    //   #109	-> 1187
    //   #110	-> 1232
    //   #114	-> 1262
    //   #116	-> 1279
    //   #117	-> 1282
    //   #118	-> 1326
    //   #119	-> 1370
    //   #120	-> 1414
    //   #121	-> 1461
    //   #122	-> 1506
    //   #124	-> 1550
    //   #126	-> 1558
    //   #128	-> 1567
    //   #129	-> 1605
    //   #130	-> 1641
    //   #133	-> 1644
    //   #135	-> 1683
    //   #136	-> 1694
    //   #137	-> 1705
    //   #138	-> 1716
    //   #140	-> 1727
    //   #141	-> 1734
    //   #142	-> 1753
    //   #143	-> 1765
    //   #144	-> 1801
    //   #147	-> 1811
    //   #149	-> 1837
    //   #150	-> 1904
    //   #151	-> 1915
    //   #154	-> 1954
    //   #156	-> 1961
    //   #157	-> 1973
    //   #160	-> 1984
    //   #161	-> 1995
    //   #162	-> 2002
    //   #163	-> 2011
    //   #164	-> 2020
    //   #165	-> 2029
    //   #167	-> 2048
    //   #168	-> 2055
    //   #169	-> 2064
    //   #170	-> 2073
    //   #174	-> 2091
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   65	25	7	found	Lnet/minecraft/world/entity/Entity;
    //   130	27	8	found	Lnet/minecraft/world/entity/Entity;
    //   260	21	8	p	Lnet/minecraft/world/entity/player/Player;
    //   576	17	11	le	Lnet/minecraft/world/entity/LivingEntity;
    //   606	17	12	le2	Lnet/minecraft/world/entity/LivingEntity;
    //   638	17	13	le3	Lnet/minecraft/world/entity/LivingEntity;
    //   668	17	14	le4	Lnet/minecraft/world/entity/LivingEntity;
    //   732	17	11	le	Lnet/minecraft/world/entity/LivingEntity;
    //   789	17	11	le	Lnet/minecraft/world/entity/LivingEntity;
    //   1130	57	11	m	Lnet/minecraft/world/entity/Mob;
    //   1205	57	11	m	Lnet/minecraft/world/entity/Mob;
    //   1295	31	12	m	Lnet/minecraft/world/entity/Mob;
    //   1339	31	13	m	Lnet/minecraft/world/entity/Mob;
    //   1383	31	14	m	Lnet/minecraft/world/entity/Mob;
    //   1429	32	15	m	Lnet/minecraft/world/entity/Mob;
    //   1474	32	16	m	Lnet/minecraft/world/entity/Mob;
    //   1521	29	17	m	Lnet/minecraft/world/entity/Mob;
    //   1915	39	21	s	D
    //   1850	104	20	le	Lnet/minecraft/world/entity/LivingEntity;
    //   2011	80	22	dx	D
    //   2020	71	24	dy	D
    //   2029	62	26	dz	D
    //   2048	43	28	vSq	D
    //   0	2093	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2093	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	2093	2	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   26	2067	3	attacker_owner	Lnet/minecraft/world/entity/Entity;
    //   29	2064	4	iterator_owner	Lnet/minecraft/world/entity/Entity;
    //   32	2061	5	safeCount	I
    //   43	2050	6	aOwnerUUID	Ljava/lang/String;
    //   108	1985	7	iOwnerUUID	Ljava/lang/String;
    //   352	1741	8	logic_attack	Z
    //   358	1735	9	pTarget	Z
    //   365	1728	10	pIterator	Z
    //   1282	811	11	targeting	Z
    //   1694	399	12	myRanged	D
    //   1705	388	14	myName	D
    //   1716	377	16	targetName	D
    //   1727	366	18	targetRanged	D
    //   1995	98	20	targetType	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicAttackProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */