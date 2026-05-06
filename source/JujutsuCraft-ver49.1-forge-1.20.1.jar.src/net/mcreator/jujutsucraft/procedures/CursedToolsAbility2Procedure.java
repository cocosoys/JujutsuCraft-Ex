package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class CursedToolsAbility2Procedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_1
    //   7: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   10: astore_2
    //   11: dconst_0
    //   12: dstore_3
    //   13: dconst_0
    //   14: dstore #5
    //   16: aload_0
    //   17: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   20: ldc 'attack'
    //   22: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   25: ifeq -> 1050
    //   28: aconst_null
    //   29: astore #7
    //   31: aload_0
    //   32: instanceof net/minecraft/world/entity/player/Player
    //   35: ifeq -> 55
    //   38: aload_0
    //   39: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   42: aconst_null
    //   43: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   46: aconst_null
    //   47: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   50: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   53: astore #7
    //   55: aload_2
    //   56: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   59: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   62: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   65: if_acmpeq -> 594
    //   68: aload_0
    //   69: instanceof net/minecraft/world/entity/LivingEntity
    //   72: ifeq -> 89
    //   75: aload_0
    //   76: checkcast net/minecraft/world/entity/LivingEntity
    //   79: astore #8
    //   81: aload #8
    //   83: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   86: goto -> 92
    //   89: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   92: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   95: astore_2
    //   96: aload_2
    //   97: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   100: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_LONG : Lnet/minecraftforge/registries/RegistryObject;
    //   103: invokevirtual get : ()Ljava/lang/Object;
    //   106: if_acmpne -> 120
    //   109: aload_2
    //   110: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   113: ldc 'Reach'
    //   115: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   118: dstore #5
    //   120: aload_0
    //   121: instanceof net/minecraft/world/entity/LivingEntity
    //   124: ifeq -> 141
    //   127: aload_0
    //   128: checkcast net/minecraft/world/entity/LivingEntity
    //   131: astore #8
    //   133: aload #8
    //   135: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   138: goto -> 144
    //   141: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   144: invokestatic execute : (Lnet/minecraft/world/item/ItemStack;)V
    //   147: aload_2
    //   148: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   151: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GAVEL_LONG : Lnet/minecraftforge/registries/RegistryObject;
    //   154: invokevirtual get : ()Ljava/lang/Object;
    //   157: if_acmpne -> 194
    //   160: aload_0
    //   161: instanceof net/minecraft/world/entity/LivingEntity
    //   164: ifeq -> 181
    //   167: aload_0
    //   168: checkcast net/minecraft/world/entity/LivingEntity
    //   171: astore #8
    //   173: aload #8
    //   175: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   178: goto -> 184
    //   181: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   184: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   187: ldc 'Reach'
    //   189: dload #5
    //   191: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   194: aload_2
    //   195: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   198: ldc 'Power'
    //   200: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   203: dconst_0
    //   204: dcmpl
    //   205: ifeq -> 307
    //   208: aload_2
    //   209: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   212: ldc 'Power'
    //   214: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   217: dconst_0
    //   218: dcmpl
    //   219: ifle -> 277
    //   222: aload_0
    //   223: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   226: ldc 'Damage'
    //   228: aload_0
    //   229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   232: ldc 'Damage'
    //   234: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   237: dconst_1
    //   238: aload_2
    //   239: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   242: ldc 'Power'
    //   244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   247: aload_0
    //   248: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   251: ldc 'cnt6'
    //   253: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   256: ldc2_w 0.2
    //   259: dmul
    //   260: dconst_1
    //   261: invokestatic min : (DD)D
    //   264: dconst_0
    //   265: invokestatic max : (DD)D
    //   268: dmul
    //   269: dadd
    //   270: dmul
    //   271: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   274: goto -> 307
    //   277: aload_0
    //   278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   281: ldc 'Damage'
    //   283: aload_0
    //   284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   287: ldc 'Damage'
    //   289: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   292: dconst_1
    //   293: aload_2
    //   294: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   297: ldc 'Power'
    //   299: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   302: dadd
    //   303: dmul
    //   304: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   307: aload_2
    //   308: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   311: ldc 'Knockback'
    //   313: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   316: dconst_0
    //   317: dcmpl
    //   318: ifeq -> 420
    //   321: aload_2
    //   322: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   325: ldc 'Knockback'
    //   327: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   330: dconst_0
    //   331: dcmpl
    //   332: ifle -> 390
    //   335: aload_0
    //   336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   339: ldc 'knockback'
    //   341: aload_0
    //   342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   345: ldc 'knockback'
    //   347: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   350: dconst_1
    //   351: aload_2
    //   352: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   355: ldc 'Knockback'
    //   357: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   360: aload_0
    //   361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   364: ldc 'cnt6'
    //   366: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   369: ldc2_w 0.2
    //   372: dmul
    //   373: dconst_1
    //   374: invokestatic min : (DD)D
    //   377: dconst_0
    //   378: invokestatic max : (DD)D
    //   381: dmul
    //   382: dadd
    //   383: dmul
    //   384: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   387: goto -> 420
    //   390: aload_0
    //   391: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   394: ldc 'knockback'
    //   396: aload_0
    //   397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   400: ldc 'knockback'
    //   402: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   405: dconst_1
    //   406: aload_2
    //   407: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   410: ldc 'Knockback'
    //   412: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   415: dadd
    //   416: dmul
    //   417: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   420: aload_2
    //   421: new net/minecraft/resources/ResourceLocation
    //   424: dup
    //   425: ldc 'forge:cursed_tool'
    //   427: invokespecial <init> : (Ljava/lang/String;)V
    //   430: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   433: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   436: ifeq -> 594
    //   439: aload_2
    //   440: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   443: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.PLAYFUL_CLOUD : Lnet/minecraftforge/registries/RegistryObject;
    //   446: invokevirtual get : ()Ljava/lang/Object;
    //   449: if_acmpne -> 510
    //   452: aload_0
    //   453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   456: ldc 'Damage'
    //   458: aload_0
    //   459: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   462: ldc 'Damage'
    //   464: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   467: ldc2_w 1.25
    //   470: dmul
    //   471: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   474: aload_0
    //   475: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   478: ldc 'knockback'
    //   480: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   483: dconst_1
    //   484: dcmpl
    //   485: iflt -> 510
    //   488: aload_0
    //   489: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   492: ldc 'knockback'
    //   494: aload_0
    //   495: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   498: ldc 'knockback'
    //   500: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   503: ldc2_w 1.25
    //   506: dmul
    //   507: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   510: aload_2
    //   511: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   514: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SPLIT_SOUL_KATANA : Lnet/minecraftforge/registries/RegistryObject;
    //   517: invokevirtual get : ()Ljava/lang/Object;
    //   520: if_acmpne -> 561
    //   523: aload_0
    //   524: instanceof net/minecraft/world/entity/player/Player
    //   527: ifeq -> 551
    //   530: aload_0
    //   531: checkcast net/minecraft/world/entity/player/Player
    //   534: astore #8
    //   536: aload #8
    //   538: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   541: aload_2
    //   542: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   545: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   548: ifne -> 561
    //   551: aload_0
    //   552: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   555: ldc 'ignore'
    //   557: iconst_1
    //   558: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   561: aload_2
    //   562: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   565: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.EXECUTIONERS_SWORD : Lnet/minecraftforge/registries/RegistryObject;
    //   568: invokevirtual get : ()Ljava/lang/Object;
    //   571: if_acmpne -> 594
    //   574: aload_0
    //   575: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   578: ldc 'Damage'
    //   580: dconst_1
    //   581: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   584: aload_0
    //   585: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   588: ldc 'knockback'
    //   590: dconst_0
    //   591: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   594: aload_0
    //   595: instanceof net/minecraft/world/entity/player/Player
    //   598: ifeq -> 628
    //   601: aload #7
    //   603: getfield PlayerCurseTechnique : D
    //   606: ldc2_w 7.0
    //   609: dcmpl
    //   610: ifeq -> 635
    //   613: aload #7
    //   615: getfield PlayerCurseTechnique2 : D
    //   618: ldc2_w 7.0
    //   621: dcmpl
    //   622: ifne -> 657
    //   625: goto -> 635
    //   628: aload_0
    //   629: instanceof net/mcreator/jujutsucraft/entity/KashimoHajimeEntity
    //   632: ifeq -> 657
    //   635: aload_0
    //   636: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   639: ldc 'Damage'
    //   641: aload_0
    //   642: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   645: ldc 'Damage'
    //   647: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   650: ldc2_w 1.05
    //   653: dmul
    //   654: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   657: aload_0
    //   658: instanceof net/minecraft/world/entity/LivingEntity
    //   661: ifeq -> 810
    //   664: aload_0
    //   665: checkcast net/minecraft/world/entity/LivingEntity
    //   668: astore #8
    //   670: aload #8
    //   672: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   675: invokevirtual get : ()Ljava/lang/Object;
    //   678: checkcast net/minecraft/world/effect/MobEffect
    //   681: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   684: ifeq -> 810
    //   687: aload_0
    //   688: instanceof net/minecraft/world/entity/LivingEntity
    //   691: ifeq -> 737
    //   694: aload_0
    //   695: checkcast net/minecraft/world/entity/LivingEntity
    //   698: astore #9
    //   700: aload #9
    //   702: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   705: invokevirtual get : ()Ljava/lang/Object;
    //   708: checkcast net/minecraft/world/effect/MobEffect
    //   711: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   714: ifeq -> 737
    //   717: aload #9
    //   719: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   722: invokevirtual get : ()Ljava/lang/Object;
    //   725: checkcast net/minecraft/world/effect/MobEffect
    //   728: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   731: invokevirtual m_19564_ : ()I
    //   734: goto -> 738
    //   737: iconst_0
    //   738: iconst_1
    //   739: iadd
    //   740: i2d
    //   741: ldc2_w 0.1
    //   744: dmul
    //   745: dstore_3
    //   746: aload_0
    //   747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   750: ldc 'Damage'
    //   752: aload_0
    //   753: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   756: ldc 'Damage'
    //   758: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   761: ldc2_w 1.5
    //   764: dload_3
    //   765: dadd
    //   766: dmul
    //   767: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   770: aload_0
    //   771: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   774: ldc 'knockback'
    //   776: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   779: ldc2_w 0.5
    //   782: dcmpl
    //   783: iflt -> 810
    //   786: aload_0
    //   787: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   790: ldc 'knockback'
    //   792: aload_0
    //   793: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   796: ldc 'knockback'
    //   798: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   801: ldc2_w 1.5
    //   804: dload_3
    //   805: dadd
    //   806: dmul
    //   807: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   810: aload_0
    //   811: instanceof net/minecraft/world/entity/LivingEntity
    //   814: ifeq -> 884
    //   817: aload_0
    //   818: checkcast net/minecraft/world/entity/LivingEntity
    //   821: astore #8
    //   823: aload #8
    //   825: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   828: invokevirtual get : ()Ljava/lang/Object;
    //   831: checkcast net/minecraft/world/effect/MobEffect
    //   834: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   837: ifeq -> 884
    //   840: aload_0
    //   841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   844: ldc 'Damage'
    //   846: aload_0
    //   847: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   850: ldc 'Damage'
    //   852: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   855: ldc2_w 1.2
    //   858: dmul
    //   859: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   862: aload_0
    //   863: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   866: ldc 'knockback'
    //   868: aload_0
    //   869: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   872: ldc 'knockback'
    //   874: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   877: ldc2_w 1.5
    //   880: dmul
    //   881: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   884: aload_0
    //   885: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   888: ifeq -> 1050
    //   891: aload_0
    //   892: instanceof net/minecraft/world/entity/player/Player
    //   895: ifeq -> 983
    //   898: aload_0
    //   899: instanceof net/minecraft/server/level/ServerPlayer
    //   902: ifeq -> 1050
    //   905: aload_0
    //   906: checkcast net/minecraft/server/level/ServerPlayer
    //   909: astore #8
    //   911: aload #8
    //   913: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   916: instanceof net/minecraft/server/level/ServerLevel
    //   919: ifeq -> 1050
    //   922: aload #8
    //   924: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   927: aload #8
    //   929: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   932: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   935: new net/minecraft/resources/ResourceLocation
    //   938: dup
    //   939: ldc 'jujutsucraft:skill_strike_strengthening'
    //   941: invokespecial <init> : (Ljava/lang/String;)V
    //   944: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   947: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   950: invokevirtual m_8193_ : ()Z
    //   953: ifeq -> 1050
    //   956: aload #7
    //   958: getfield PlayerCurseTechnique : D
    //   961: ldc2_w 2.0
    //   964: dcmpl
    //   965: ifeq -> 990
    //   968: aload #7
    //   970: getfield PlayerCurseTechnique2 : D
    //   973: ldc2_w 2.0
    //   976: dcmpl
    //   977: ifne -> 1050
    //   980: goto -> 990
    //   983: aload_0
    //   984: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
    //   987: ifeq -> 1050
    //   990: aload_0
    //   991: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   994: ldc 'Damage'
    //   996: aload_0
    //   997: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1000: ldc 'Damage'
    //   1002: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1005: ldc2_w 1.25
    //   1008: dmul
    //   1009: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1012: aload_0
    //   1013: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1016: ldc 'knockback'
    //   1018: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1021: ldc2_w 0.5
    //   1024: dcmpl
    //   1025: iflt -> 1050
    //   1028: aload_0
    //   1029: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1032: ldc 'knockback'
    //   1034: aload_0
    //   1035: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1038: ldc 'knockback'
    //   1040: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1043: ldc2_w 1.25
    //   1046: dmul
    //   1047: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1050: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 4
    //   #22	-> 5
    //   #23	-> 7
    //   #24	-> 11
    //   #25	-> 13
    //   #26	-> 16
    //   #27	-> 28
    //   #28	-> 31
    //   #29	-> 38
    //   #31	-> 55
    //   #32	-> 68
    //   #33	-> 96
    //   #34	-> 109
    //   #36	-> 120
    //   #37	-> 147
    //   #38	-> 160
    //   #40	-> 194
    //   #41	-> 208
    //   #42	-> 222
    //   #43	-> 229
    //   #42	-> 271
    //   #45	-> 277
    //   #48	-> 307
    //   #49	-> 321
    //   #50	-> 335
    //   #51	-> 342
    //   #50	-> 384
    //   #53	-> 390
    //   #56	-> 420
    //   #57	-> 439
    //   #58	-> 452
    //   #59	-> 474
    //   #60	-> 488
    //   #63	-> 510
    //   #64	-> 523
    //   #65	-> 551
    //   #68	-> 561
    //   #69	-> 574
    //   #70	-> 584
    //   #74	-> 594
    //   #75	-> 635
    //   #77	-> 657
    //   #78	-> 687
    //   #79	-> 746
    //   #80	-> 770
    //   #81	-> 786
    //   #84	-> 810
    //   #85	-> 840
    //   #86	-> 862
    //   #88	-> 884
    //   #89	-> 891
    //   #90	-> 905
    //   #91	-> 924
    //   #94	-> 990
    //   #95	-> 1012
    //   #96	-> 1028
    //   #101	-> 1050
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   81	8	8	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   133	8	8	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   173	8	8	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   536	15	8	_plrCldCheck36	Lnet/minecraft/world/entity/player/Player;
    //   700	37	9	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   670	140	8	_livEnt45	Lnet/minecraft/world/entity/LivingEntity;
    //   823	61	8	_livEnt52	Lnet/minecraft/world/entity/LivingEntity;
    //   911	72	8	_plr58	Lnet/minecraft/server/level/ServerPlayer;
    //   31	1019	7	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   0	1051	0	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1044	1	logic_a	Z
    //   11	1040	2	mainHandItem	Lnet/minecraft/world/item/ItemStack;
    //   13	1038	3	power	D
    //   16	1035	5	old_reach	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedToolsAbility2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */