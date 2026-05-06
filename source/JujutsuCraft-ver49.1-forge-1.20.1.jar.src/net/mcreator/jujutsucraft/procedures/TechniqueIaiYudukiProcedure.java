package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueIaiYudukiProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: dconst_0
    //   19: dstore #16
    //   21: aload #7
    //   23: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   26: ldc 'cnt8'
    //   28: aload #7
    //   30: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   33: ldc 'cnt8'
    //   35: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   38: dconst_1
    //   39: dadd
    //   40: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   43: dconst_1
    //   44: aload #7
    //   46: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   49: ldc 'cnt6'
    //   51: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   54: ldc2_w 0.1
    //   57: dmul
    //   58: dadd
    //   59: dstore #8
    //   61: aload #7
    //   63: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   66: dstore #12
    //   68: aload #7
    //   70: instanceof net/minecraft/world/entity/player/Player
    //   73: ifeq -> 352
    //   76: aload #7
    //   78: instanceof net/minecraft/server/level/ServerPlayer
    //   81: ifeq -> 144
    //   84: aload #7
    //   86: checkcast net/minecraft/server/level/ServerPlayer
    //   89: astore #18
    //   91: aload #18
    //   93: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   96: instanceof net/minecraft/server/level/ServerLevel
    //   99: ifeq -> 144
    //   102: aload #18
    //   104: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   107: aload #18
    //   109: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   112: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   115: new net/minecraft/resources/ResourceLocation
    //   118: dup
    //   119: ldc 'jujutsucraft:skill_new_shadow_style_lv_4'
    //   121: invokespecial <init> : (Ljava/lang/String;)V
    //   124: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   127: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   130: invokevirtual m_8193_ : ()Z
    //   133: ifeq -> 144
    //   136: ldc2_w 4.0
    //   139: dstore #14
    //   141: goto -> 371
    //   144: aload #7
    //   146: instanceof net/minecraft/server/level/ServerPlayer
    //   149: ifeq -> 212
    //   152: aload #7
    //   154: checkcast net/minecraft/server/level/ServerPlayer
    //   157: astore #19
    //   159: aload #19
    //   161: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   164: instanceof net/minecraft/server/level/ServerLevel
    //   167: ifeq -> 212
    //   170: aload #19
    //   172: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   175: aload #19
    //   177: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   180: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   183: new net/minecraft/resources/ResourceLocation
    //   186: dup
    //   187: ldc 'jujutsucraft:skill_new_shadow_style_lv_3'
    //   189: invokespecial <init> : (Ljava/lang/String;)V
    //   192: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   195: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   198: invokevirtual m_8193_ : ()Z
    //   201: ifeq -> 212
    //   204: ldc2_w 3.0
    //   207: dstore #14
    //   209: goto -> 371
    //   212: aload #7
    //   214: instanceof net/minecraft/server/level/ServerPlayer
    //   217: ifeq -> 280
    //   220: aload #7
    //   222: checkcast net/minecraft/server/level/ServerPlayer
    //   225: astore #20
    //   227: aload #20
    //   229: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   232: instanceof net/minecraft/server/level/ServerLevel
    //   235: ifeq -> 280
    //   238: aload #20
    //   240: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   243: aload #20
    //   245: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   248: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   251: new net/minecraft/resources/ResourceLocation
    //   254: dup
    //   255: ldc 'jujutsucraft:skill_new_shadow_style_lv_2'
    //   257: invokespecial <init> : (Ljava/lang/String;)V
    //   260: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   263: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   266: invokevirtual m_8193_ : ()Z
    //   269: ifeq -> 280
    //   272: ldc2_w 2.0
    //   275: dstore #14
    //   277: goto -> 371
    //   280: aload #7
    //   282: instanceof net/minecraft/server/level/ServerPlayer
    //   285: ifeq -> 346
    //   288: aload #7
    //   290: checkcast net/minecraft/server/level/ServerPlayer
    //   293: astore #21
    //   295: aload #21
    //   297: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   300: instanceof net/minecraft/server/level/ServerLevel
    //   303: ifeq -> 346
    //   306: aload #21
    //   308: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   311: aload #21
    //   313: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   316: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   319: new net/minecraft/resources/ResourceLocation
    //   322: dup
    //   323: ldc 'jujutsucraft:skill_new_shadow_style_lv_1'
    //   325: invokespecial <init> : (Ljava/lang/String;)V
    //   328: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   331: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   334: invokevirtual m_8193_ : ()Z
    //   337: ifeq -> 346
    //   340: dconst_1
    //   341: dstore #14
    //   343: goto -> 371
    //   346: dconst_1
    //   347: dstore #14
    //   349: goto -> 371
    //   352: aload #7
    //   354: instanceof net/mcreator/jujutsucraft/entity/KusakabeAtsuyaEntity
    //   357: ifeq -> 368
    //   360: ldc2_w 4.0
    //   363: dstore #14
    //   365: goto -> 371
    //   368: dconst_1
    //   369: dstore #14
    //   371: aload #7
    //   373: instanceof net/minecraft/world/entity/LivingEntity
    //   376: ifeq -> 433
    //   379: aload #7
    //   381: checkcast net/minecraft/world/entity/LivingEntity
    //   384: astore #18
    //   386: aload #18
    //   388: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   391: invokevirtual m_5776_ : ()Z
    //   394: ifne -> 433
    //   397: aload #18
    //   399: new net/minecraft/world/effect/MobEffectInstance
    //   402: dup
    //   403: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   406: invokevirtual get : ()Ljava/lang/Object;
    //   409: checkcast net/minecraft/world/effect/MobEffect
    //   412: aload #7
    //   414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   417: ldc 'COOLDOWN_TICKS'
    //   419: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   422: d2i
    //   423: iconst_0
    //   424: iconst_0
    //   425: iconst_0
    //   426: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   429: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   432: pop
    //   433: aload #7
    //   435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   438: ldc 'cnt1'
    //   440: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   443: ldc2_w 20.0
    //   446: dcmpg
    //   447: ifgt -> 1653
    //   450: aload #7
    //   452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   455: ldc 'cnt1'
    //   457: aload #7
    //   459: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   462: ldc 'cnt1'
    //   464: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   467: dconst_1
    //   468: dadd
    //   469: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   472: aload #7
    //   474: instanceof net/minecraft/world/entity/LivingEntity
    //   477: ifeq -> 519
    //   480: aload #7
    //   482: checkcast net/minecraft/world/entity/LivingEntity
    //   485: astore #18
    //   487: aload #18
    //   489: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   492: invokevirtual m_5776_ : ()Z
    //   495: ifne -> 519
    //   498: aload #18
    //   500: new net/minecraft/world/effect/MobEffectInstance
    //   503: dup
    //   504: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   507: iconst_5
    //   508: bipush #19
    //   510: iconst_0
    //   511: iconst_0
    //   512: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   515: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   518: pop
    //   519: aload #7
    //   521: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   524: ldc 'cnt1'
    //   526: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   529: dconst_1
    //   530: dcmpl
    //   531: ifne -> 648
    //   534: aload #7
    //   536: instanceof net/minecraft/world/entity/LivingEntity
    //   539: ifeq -> 589
    //   542: aload #7
    //   544: checkcast net/minecraft/world/entity/LivingEntity
    //   547: astore #18
    //   549: aload #18
    //   551: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   554: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   557: invokevirtual get : ()Ljava/lang/Object;
    //   560: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   563: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   566: ifeq -> 589
    //   569: aload #18
    //   571: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   574: invokevirtual get : ()Ljava/lang/Object;
    //   577: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   580: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   583: ldc2_w -16.0
    //   586: invokevirtual m_22100_ : (D)V
    //   589: aload #7
    //   591: instanceof net/minecraft/world/entity/LivingEntity
    //   594: ifeq -> 642
    //   597: aload #7
    //   599: checkcast net/minecraft/world/entity/LivingEntity
    //   602: astore #18
    //   604: aload #18
    //   606: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   609: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   612: invokevirtual get : ()Ljava/lang/Object;
    //   615: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   618: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   621: ifeq -> 642
    //   624: aload #18
    //   626: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   629: invokevirtual get : ()Ljava/lang/Object;
    //   632: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   635: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   638: dconst_0
    //   639: invokevirtual m_22100_ : (D)V
    //   642: aload_0
    //   643: aload #7
    //   645: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   648: aload #7
    //   650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   653: ldc 'cnt1'
    //   655: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   658: ldc2_w 19.0
    //   661: dcmpl
    //   662: iflt -> 875
    //   665: aload #7
    //   667: instanceof net/minecraft/world/entity/Mob
    //   670: ifeq -> 688
    //   673: aload #7
    //   675: checkcast net/minecraft/world/entity/Mob
    //   678: astore #18
    //   680: aload #18
    //   682: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   685: goto -> 689
    //   688: aconst_null
    //   689: instanceof net/minecraft/world/entity/LivingEntity
    //   692: ifeq -> 875
    //   695: aload #7
    //   697: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   700: ldc 'PRESS_Z'
    //   702: iconst_0
    //   703: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   706: aload #7
    //   708: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   711: ldc2_w 12.0
    //   714: dcmpl
    //   715: ifle -> 875
    //   718: aload #7
    //   720: instanceof net/minecraft/world/entity/Mob
    //   723: ifeq -> 741
    //   726: aload #7
    //   728: checkcast net/minecraft/world/entity/Mob
    //   731: astore #19
    //   733: aload #19
    //   735: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   738: goto -> 742
    //   741: aconst_null
    //   742: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   745: ldc 'skill'
    //   747: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   750: dconst_0
    //   751: dcmpl
    //   752: ifeq -> 864
    //   755: aload #7
    //   757: instanceof net/minecraft/world/entity/Mob
    //   760: ifeq -> 778
    //   763: aload #7
    //   765: checkcast net/minecraft/world/entity/Mob
    //   768: astore #20
    //   770: aload #20
    //   772: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   775: goto -> 779
    //   778: aconst_null
    //   779: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   782: ldc 'skill'
    //   784: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   787: dconst_0
    //   788: dcmpl
    //   789: ifeq -> 827
    //   792: aload #7
    //   794: instanceof net/minecraft/world/entity/Mob
    //   797: ifeq -> 815
    //   800: aload #7
    //   802: checkcast net/minecraft/world/entity/Mob
    //   805: astore #21
    //   807: aload #21
    //   809: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   812: goto -> 816
    //   815: aconst_null
    //   816: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   819: ldc 'attack'
    //   821: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   824: ifne -> 864
    //   827: aload #7
    //   829: instanceof net/minecraft/world/entity/Mob
    //   832: ifeq -> 850
    //   835: aload #7
    //   837: checkcast net/minecraft/world/entity/Mob
    //   840: astore #22
    //   842: aload #22
    //   844: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   847: goto -> 851
    //   850: aconst_null
    //   851: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   854: ldc 'Damage'
    //   856: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   859: dconst_0
    //   860: dcmpl
    //   861: ifne -> 875
    //   864: aload #7
    //   866: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   869: ldc 'PRESS_Z'
    //   871: iconst_1
    //   872: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   875: aload #7
    //   877: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   880: ldc 'PRESS_Z'
    //   882: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   885: ifeq -> 914
    //   888: aload #7
    //   890: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   893: ldc 'cnt1'
    //   895: aload #7
    //   897: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   900: ldc 'cnt1'
    //   902: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   905: ldc2_w 19.0
    //   908: invokestatic min : (DD)D
    //   911: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   914: aload #7
    //   916: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   919: ldc 'cnt8'
    //   921: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   924: dconst_1
    //   925: dsub
    //   926: dstore #10
    //   928: dload #14
    //   930: ldc2_w 4.0
    //   933: dcmpg
    //   934: iflt -> 954
    //   937: aload #7
    //   939: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   942: ldc 'cnt8'
    //   944: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   947: ldc2_w 20.0
    //   950: dcmpg
    //   951: ifgt -> 979
    //   954: dload #10
    //   956: ldc2_w 50.0
    //   959: dmul
    //   960: dconst_1
    //   961: invokestatic max : (DD)D
    //   964: dstore #10
    //   966: dload #10
    //   968: ldc2_w 160.0
    //   971: invokestatic min : (DD)D
    //   974: dstore #10
    //   976: goto -> 1009
    //   979: dload #10
    //   981: ldc2_w 40.0
    //   984: dsub
    //   985: ldc2_w 50.0
    //   988: dmul
    //   989: dconst_1
    //   990: invokestatic max : (DD)D
    //   993: dstore #10
    //   995: ldc2_w 160.0
    //   998: dload #10
    //   1000: dadd
    //   1001: ldc2_w 640.0
    //   1004: invokestatic min : (DD)D
    //   1007: dstore #10
    //   1009: iconst_0
    //   1010: istore #18
    //   1012: iload #18
    //   1014: iconst_5
    //   1015: if_icmpge -> 1131
    //   1018: aload #7
    //   1020: instanceof net/minecraft/world/entity/LivingEntity
    //   1023: ifeq -> 1072
    //   1026: aload #7
    //   1028: checkcast net/minecraft/world/entity/LivingEntity
    //   1031: astore #19
    //   1033: aload #19
    //   1035: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1038: invokevirtual m_5776_ : ()Z
    //   1041: ifne -> 1072
    //   1044: aload #19
    //   1046: new net/minecraft/world/effect/MobEffectInstance
    //   1049: dup
    //   1050: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   1053: invokevirtual get : ()Ljava/lang/Object;
    //   1056: checkcast net/minecraft/world/effect/MobEffect
    //   1059: dload #10
    //   1061: d2i
    //   1062: iconst_1
    //   1063: iconst_1
    //   1064: iconst_1
    //   1065: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1068: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1071: pop
    //   1072: dload #10
    //   1074: ldc2_w 10.0
    //   1077: dadd
    //   1078: dstore #10
    //   1080: dload #10
    //   1082: dload #14
    //   1084: ldc2_w 4.0
    //   1087: dcmpg
    //   1088: iflt -> 1108
    //   1091: aload #7
    //   1093: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1096: ldc 'cnt8'
    //   1098: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1101: ldc2_w 40.0
    //   1104: dcmpg
    //   1105: ifgt -> 1114
    //   1108: sipush #640
    //   1111: goto -> 1117
    //   1114: sipush #160
    //   1117: i2d
    //   1118: dcmpl
    //   1119: ifle -> 1125
    //   1122: goto -> 1131
    //   1125: iinc #18, 1
    //   1128: goto -> 1012
    //   1131: aload #7
    //   1133: invokevirtual m_20205_ : ()F
    //   1136: f2d
    //   1137: ldc2_w 0.025
    //   1140: aload #7
    //   1142: instanceof net/minecraft/world/entity/LivingEntity
    //   1145: ifeq -> 1192
    //   1148: aload #7
    //   1150: checkcast net/minecraft/world/entity/LivingEntity
    //   1153: astore #18
    //   1155: aload #18
    //   1157: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   1160: invokevirtual get : ()Ljava/lang/Object;
    //   1163: checkcast net/minecraft/world/effect/MobEffect
    //   1166: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1169: ifeq -> 1192
    //   1172: aload #18
    //   1174: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   1177: invokevirtual get : ()Ljava/lang/Object;
    //   1180: checkcast net/minecraft/world/effect/MobEffect
    //   1183: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1186: invokevirtual m_19557_ : ()I
    //   1189: goto -> 1193
    //   1192: iconst_0
    //   1193: i2d
    //   1194: dmul
    //   1195: dadd
    //   1196: dload #14
    //   1198: ldc2_w 4.0
    //   1201: dcmpl
    //   1202: iflt -> 1211
    //   1205: ldc2_w 16.0
    //   1208: goto -> 1214
    //   1211: ldc2_w 4.0
    //   1214: invokestatic min : (DD)D
    //   1217: dstore #16
    //   1219: aload #7
    //   1221: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1224: ldc 'cnt8'
    //   1226: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1229: ldc2_w 100.0
    //   1232: dcmpl
    //   1233: ifle -> 1265
    //   1236: aload #7
    //   1238: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1241: ldc 'cnt1'
    //   1243: aload #7
    //   1245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1248: ldc 'cnt1'
    //   1250: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1253: ldc2_w 20.0
    //   1256: invokestatic max : (DD)D
    //   1259: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1262: goto -> 1517
    //   1265: aload #7
    //   1267: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1270: ldc_w 'TARGET'
    //   1273: ldc_w ''
    //   1276: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1279: new net/minecraft/world/phys/Vec3
    //   1282: dup
    //   1283: dload_1
    //   1284: dload_3
    //   1285: dload #5
    //   1287: invokespecial <init> : (DDD)V
    //   1290: astore #18
    //   1292: aload_0
    //   1293: ldc net/minecraft/world/entity/Entity
    //   1295: new net/minecraft/world/phys/AABB
    //   1298: dup
    //   1299: aload #18
    //   1301: aload #18
    //   1303: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1306: dload #16
    //   1308: ldc2_w 2.0
    //   1311: dmul
    //   1312: ldc2_w 2.0
    //   1315: ddiv
    //   1316: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1319: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1324: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1329: astore #19
    //   1331: aload #19
    //   1333: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1338: astore #20
    //   1340: aload #20
    //   1342: invokeinterface hasNext : ()Z
    //   1347: ifeq -> 1517
    //   1350: aload #20
    //   1352: invokeinterface next : ()Ljava/lang/Object;
    //   1357: checkcast net/minecraft/world/entity/Entity
    //   1360: astore #21
    //   1362: aload #7
    //   1364: aload #21
    //   1366: if_acmpeq -> 1514
    //   1369: aload #21
    //   1371: instanceof net/minecraft/world/entity/LivingEntity
    //   1374: ifeq -> 1514
    //   1377: aload #21
    //   1379: invokevirtual m_6084_ : ()Z
    //   1382: ifeq -> 1514
    //   1385: aload #7
    //   1387: invokevirtual m_20186_ : ()D
    //   1390: aload #7
    //   1392: invokevirtual m_20206_ : ()F
    //   1395: f2d
    //   1396: dadd
    //   1397: aload #21
    //   1399: invokevirtual m_20186_ : ()D
    //   1402: dcmpl
    //   1403: iflt -> 1514
    //   1406: aload #7
    //   1408: invokevirtual m_20186_ : ()D
    //   1411: aload #21
    //   1413: invokevirtual m_20186_ : ()D
    //   1416: aload #21
    //   1418: invokevirtual m_20206_ : ()F
    //   1421: f2d
    //   1422: dadd
    //   1423: dcmpg
    //   1424: ifgt -> 1514
    //   1427: aload_0
    //   1428: aload #7
    //   1430: aload #21
    //   1432: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1435: ifeq -> 1514
    //   1438: aload #21
    //   1440: invokevirtual m_20185_ : ()D
    //   1443: aload #21
    //   1445: invokevirtual m_20186_ : ()D
    //   1448: aload #21
    //   1450: invokevirtual m_20206_ : ()F
    //   1453: f2d
    //   1454: ldc2_w 0.5
    //   1457: dmul
    //   1458: dadd
    //   1459: aload #21
    //   1461: invokevirtual m_20189_ : ()D
    //   1464: aload #7
    //   1466: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   1469: aload #7
    //   1471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1474: ldc_w 'TARGET1'
    //   1477: aload #21
    //   1479: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1482: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1485: aload #7
    //   1487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1490: ldc 'cnt1'
    //   1492: aload #7
    //   1494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1497: ldc 'cnt1'
    //   1499: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1502: ldc2_w 20.0
    //   1505: invokestatic max : (DD)D
    //   1508: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1511: goto -> 1517
    //   1514: goto -> 1340
    //   1517: aload #7
    //   1519: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1522: ldc 'Damage'
    //   1524: ldc2_w 15.0
    //   1527: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1530: aload #7
    //   1532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1535: ldc_w 'Range'
    //   1538: ldc2_w 1.5
    //   1541: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1544: aload #7
    //   1546: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1549: ldc_w 'effect'
    //   1552: ldc2_w 5.0
    //   1555: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1558: aload #7
    //   1560: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1563: ldc_w 'projectile_type'
    //   1566: dconst_1
    //   1567: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1570: aload #7
    //   1572: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1575: ldc_w 'swing'
    //   1578: iconst_1
    //   1579: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1582: aload #7
    //   1584: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1587: aload #7
    //   1589: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1592: ldc_w 'x_power'
    //   1595: aload #7
    //   1597: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1600: getfield f_82479_ : D
    //   1603: dconst_1
    //   1604: dmul
    //   1605: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1608: aload #7
    //   1610: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1613: ldc_w 'y_power'
    //   1616: aload #7
    //   1618: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1621: getfield f_82480_ : D
    //   1624: dconst_1
    //   1625: dmul
    //   1626: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1629: aload #7
    //   1631: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1634: ldc_w 'z_power'
    //   1637: aload #7
    //   1639: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1642: getfield f_82481_ : D
    //   1645: dconst_1
    //   1646: dmul
    //   1647: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1650: goto -> 3516
    //   1653: aload #7
    //   1655: instanceof net/minecraft/world/entity/LivingEntity
    //   1658: ifeq -> 1700
    //   1661: aload #7
    //   1663: checkcast net/minecraft/world/entity/LivingEntity
    //   1666: astore #18
    //   1668: aload #18
    //   1670: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1673: invokevirtual m_5776_ : ()Z
    //   1676: ifne -> 1700
    //   1679: aload #18
    //   1681: new net/minecraft/world/effect/MobEffectInstance
    //   1684: dup
    //   1685: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1688: iconst_2
    //   1689: bipush #19
    //   1691: iconst_0
    //   1692: iconst_0
    //   1693: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1696: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1699: pop
    //   1700: aload #7
    //   1702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1705: ldc_w 'cnt3'
    //   1708: aload #7
    //   1710: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1713: ldc_w 'cnt3'
    //   1716: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1719: dconst_1
    //   1720: dadd
    //   1721: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1724: aload #7
    //   1726: new net/minecraft/world/phys/Vec3
    //   1729: dup
    //   1730: dconst_0
    //   1731: dconst_0
    //   1732: dconst_0
    //   1733: invokespecial <init> : (DDD)V
    //   1736: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1739: aload #7
    //   1741: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1744: ldc_w 'cnt3'
    //   1747: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1750: dconst_1
    //   1751: dcmpg
    //   1752: ifgt -> 3355
    //   1755: aload #7
    //   1757: instanceof net/minecraft/world/entity/LivingEntity
    //   1760: ifeq -> 1779
    //   1763: aload #7
    //   1765: checkcast net/minecraft/world/entity/LivingEntity
    //   1768: astore #18
    //   1770: aload #18
    //   1772: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1775: iconst_1
    //   1776: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1779: aload #7
    //   1781: instanceof net/minecraft/world/entity/LivingEntity
    //   1784: ifeq -> 1803
    //   1787: aload #7
    //   1789: checkcast net/minecraft/world/entity/LivingEntity
    //   1792: astore #18
    //   1794: aload #18
    //   1796: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1799: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1802: pop
    //   1803: aload #7
    //   1805: instanceof net/minecraft/world/entity/LivingEntity
    //   1808: ifeq -> 1833
    //   1811: aload #7
    //   1813: checkcast net/minecraft/world/entity/LivingEntity
    //   1816: astore #18
    //   1818: aload #18
    //   1820: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   1823: invokevirtual get : ()Ljava/lang/Object;
    //   1826: checkcast net/minecraft/world/effect/MobEffect
    //   1829: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1832: pop
    //   1833: aload #7
    //   1835: instanceof net/minecraft/world/entity/LivingEntity
    //   1838: ifeq -> 1888
    //   1841: aload #7
    //   1843: checkcast net/minecraft/world/entity/LivingEntity
    //   1846: astore #18
    //   1848: aload #18
    //   1850: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1853: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1856: invokevirtual get : ()Ljava/lang/Object;
    //   1859: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1862: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1865: ifeq -> 1888
    //   1868: aload #18
    //   1870: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1873: invokevirtual get : ()Ljava/lang/Object;
    //   1876: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1879: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1882: ldc2_w 101.0
    //   1885: invokevirtual m_22100_ : (D)V
    //   1888: aload #7
    //   1890: instanceof net/minecraft/world/entity/LivingEntity
    //   1893: ifeq -> 1941
    //   1896: aload #7
    //   1898: checkcast net/minecraft/world/entity/LivingEntity
    //   1901: astore #18
    //   1903: aload #18
    //   1905: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1908: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1911: invokevirtual get : ()Ljava/lang/Object;
    //   1914: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1917: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1920: ifeq -> 1941
    //   1923: aload #18
    //   1925: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1928: invokevirtual get : ()Ljava/lang/Object;
    //   1931: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1934: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1937: dconst_0
    //   1938: invokevirtual m_22100_ : (D)V
    //   1941: aload_0
    //   1942: aload #7
    //   1944: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1947: aload #7
    //   1949: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1952: ldc_w 'yaw'
    //   1955: aload #7
    //   1957: invokevirtual m_146908_ : ()F
    //   1960: f2d
    //   1961: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1964: aload #7
    //   1966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1969: ldc_w 'pitch'
    //   1972: aload #7
    //   1974: invokevirtual m_146909_ : ()F
    //   1977: f2d
    //   1978: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1981: aload_0
    //   1982: instanceof net/minecraft/server/level/ServerLevel
    //   1985: ifeq -> 2044
    //   1988: aload_0
    //   1989: checkcast net/minecraft/server/level/ServerLevel
    //   1992: astore #18
    //   1994: aload #18
    //   1996: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1999: aload #7
    //   2001: invokevirtual m_20185_ : ()D
    //   2004: aload #7
    //   2006: invokevirtual m_20186_ : ()D
    //   2009: aload #7
    //   2011: invokevirtual m_20189_ : ()D
    //   2014: ldc2_w 10.0
    //   2017: dload #12
    //   2019: dmul
    //   2020: d2i
    //   2021: ldc2_w 0.1
    //   2024: dload #12
    //   2026: dmul
    //   2027: ldc2_w 0.1
    //   2030: dload #12
    //   2032: dmul
    //   2033: ldc2_w 0.1
    //   2036: dload #12
    //   2038: dmul
    //   2039: dconst_1
    //   2040: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2043: pop
    //   2044: aload_0
    //   2045: instanceof net/minecraft/world/level/Level
    //   2048: ifeq -> 2177
    //   2051: aload_0
    //   2052: checkcast net/minecraft/world/level/Level
    //   2055: astore #18
    //   2057: aload #18
    //   2059: invokevirtual m_5776_ : ()Z
    //   2062: ifne -> 2124
    //   2065: aload #18
    //   2067: aconst_null
    //   2068: aload #7
    //   2070: invokevirtual m_20185_ : ()D
    //   2073: aload #7
    //   2075: invokevirtual m_20186_ : ()D
    //   2078: aload #7
    //   2080: invokevirtual m_20189_ : ()D
    //   2083: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2086: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2089: new net/minecraft/resources/ResourceLocation
    //   2092: dup
    //   2093: ldc_w 'jujutsucraft:sword_sweep'
    //   2096: invokespecial <init> : (Ljava/lang/String;)V
    //   2099: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2104: checkcast net/minecraft/sounds/SoundEvent
    //   2107: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2110: ldc2_w 4.0
    //   2113: dload #12
    //   2115: dmul
    //   2116: d2f
    //   2117: fconst_1
    //   2118: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2121: goto -> 2177
    //   2124: aload #18
    //   2126: aload #7
    //   2128: invokevirtual m_20185_ : ()D
    //   2131: aload #7
    //   2133: invokevirtual m_20186_ : ()D
    //   2136: aload #7
    //   2138: invokevirtual m_20189_ : ()D
    //   2141: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2144: new net/minecraft/resources/ResourceLocation
    //   2147: dup
    //   2148: ldc_w 'jujutsucraft:sword_sweep'
    //   2151: invokespecial <init> : (Ljava/lang/String;)V
    //   2154: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2159: checkcast net/minecraft/sounds/SoundEvent
    //   2162: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2165: ldc2_w 4.0
    //   2168: dload #12
    //   2170: dmul
    //   2171: d2f
    //   2172: fconst_1
    //   2173: iconst_0
    //   2174: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2177: aload_0
    //   2178: instanceof net/minecraft/world/level/Level
    //   2181: ifeq -> 2310
    //   2184: aload_0
    //   2185: checkcast net/minecraft/world/level/Level
    //   2188: astore #18
    //   2190: aload #18
    //   2192: invokevirtual m_5776_ : ()Z
    //   2195: ifne -> 2257
    //   2198: aload #18
    //   2200: aconst_null
    //   2201: aload #7
    //   2203: invokevirtual m_20185_ : ()D
    //   2206: aload #7
    //   2208: invokevirtual m_20186_ : ()D
    //   2211: aload #7
    //   2213: invokevirtual m_20189_ : ()D
    //   2216: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2219: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2222: new net/minecraft/resources/ResourceLocation
    //   2225: dup
    //   2226: ldc_w 'block.end_gateway.spawn'
    //   2229: invokespecial <init> : (Ljava/lang/String;)V
    //   2232: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2237: checkcast net/minecraft/sounds/SoundEvent
    //   2240: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2243: ldc2_w 4.0
    //   2246: dload #12
    //   2248: dmul
    //   2249: d2f
    //   2250: fconst_1
    //   2251: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2254: goto -> 2310
    //   2257: aload #18
    //   2259: aload #7
    //   2261: invokevirtual m_20185_ : ()D
    //   2264: aload #7
    //   2266: invokevirtual m_20186_ : ()D
    //   2269: aload #7
    //   2271: invokevirtual m_20189_ : ()D
    //   2274: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2277: new net/minecraft/resources/ResourceLocation
    //   2280: dup
    //   2281: ldc_w 'block.end_gateway.spawn'
    //   2284: invokespecial <init> : (Ljava/lang/String;)V
    //   2287: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2292: checkcast net/minecraft/sounds/SoundEvent
    //   2295: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2298: ldc2_w 4.0
    //   2301: dload #12
    //   2303: dmul
    //   2304: d2f
    //   2305: fconst_1
    //   2306: iconst_0
    //   2307: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2310: iconst_0
    //   2311: istore #18
    //   2313: iload #18
    //   2315: ldc2_w 16.0
    //   2318: dload #12
    //   2320: dmul
    //   2321: d2i
    //   2322: if_icmpge -> 3159
    //   2325: invokestatic random : ()D
    //   2328: ldc2_w 0.75
    //   2331: dcmpg
    //   2332: ifge -> 2409
    //   2335: aload_0
    //   2336: instanceof net/minecraft/server/level/ServerLevel
    //   2339: ifeq -> 2409
    //   2342: aload_0
    //   2343: checkcast net/minecraft/server/level/ServerLevel
    //   2346: astore #19
    //   2348: aload #19
    //   2350: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2353: aload #7
    //   2355: invokevirtual m_20185_ : ()D
    //   2358: aload #7
    //   2360: invokevirtual m_20186_ : ()D
    //   2363: aload #7
    //   2365: invokevirtual m_20206_ : ()F
    //   2368: f2d
    //   2369: ldc2_w 0.5
    //   2372: dmul
    //   2373: dadd
    //   2374: aload #7
    //   2376: invokevirtual m_20189_ : ()D
    //   2379: dconst_1
    //   2380: dload #12
    //   2382: dmul
    //   2383: d2i
    //   2384: ldc2_w 0.1
    //   2387: dload #12
    //   2389: dmul
    //   2390: ldc2_w 0.1
    //   2393: dload #12
    //   2395: dmul
    //   2396: ldc2_w 0.1
    //   2399: dload #12
    //   2401: dmul
    //   2402: ldc2_w 0.2
    //   2405: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2408: pop
    //   2409: dload #16
    //   2411: dconst_1
    //   2412: dadd
    //   2413: dstore #16
    //   2415: dload #16
    //   2417: dconst_0
    //   2418: dcmpl
    //   2419: ifle -> 2550
    //   2422: aload #7
    //   2424: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2427: ldc 'Damage'
    //   2429: ldc2_w 24.0
    //   2432: dload #8
    //   2434: dmul
    //   2435: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2438: aload #7
    //   2440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2443: ldc_w 'Range'
    //   2446: ldc2_w 5.0
    //   2449: dload #12
    //   2451: dmul
    //   2452: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2455: aload #7
    //   2457: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2460: ldc_w 'knockback'
    //   2463: dconst_1
    //   2464: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2467: aload #7
    //   2469: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2472: ldc_w 'effect'
    //   2475: ldc2_w 5.0
    //   2478: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2481: aload #7
    //   2483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2486: ldc_w 'projectile_type'
    //   2489: ldc2_w 2.0
    //   2492: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2495: aload #7
    //   2497: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2500: ldc 'attack'
    //   2502: iconst_1
    //   2503: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2506: aload_0
    //   2507: aload #7
    //   2509: invokevirtual m_20185_ : ()D
    //   2512: aload #7
    //   2514: invokevirtual m_20186_ : ()D
    //   2517: aload #7
    //   2519: invokevirtual m_20206_ : ()F
    //   2522: f2d
    //   2523: ldc2_w 0.5
    //   2526: dmul
    //   2527: dadd
    //   2528: aload #7
    //   2530: invokevirtual m_20189_ : ()D
    //   2533: aload #7
    //   2535: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2538: ldc2_w 5.0
    //   2541: dload #12
    //   2543: dmul
    //   2544: ldc2_w -0.5
    //   2547: dmul
    //   2548: dstore #16
    //   2550: aload #7
    //   2552: astore #19
    //   2554: aload #19
    //   2556: aload #7
    //   2558: invokevirtual m_20185_ : ()D
    //   2561: aload #7
    //   2563: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2566: ldc_w 'x_power'
    //   2569: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2572: dadd
    //   2573: aload #7
    //   2575: invokevirtual m_20186_ : ()D
    //   2578: aload #7
    //   2580: invokevirtual m_20189_ : ()D
    //   2583: invokevirtual m_6021_ : (DDD)V
    //   2586: aload #19
    //   2588: instanceof net/minecraft/server/level/ServerPlayer
    //   2591: ifeq -> 2646
    //   2594: aload #19
    //   2596: checkcast net/minecraft/server/level/ServerPlayer
    //   2599: astore #20
    //   2601: aload #20
    //   2603: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2606: aload #7
    //   2608: invokevirtual m_20185_ : ()D
    //   2611: aload #7
    //   2613: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2616: ldc_w 'x_power'
    //   2619: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2622: dadd
    //   2623: aload #7
    //   2625: invokevirtual m_20186_ : ()D
    //   2628: aload #7
    //   2630: invokevirtual m_20189_ : ()D
    //   2633: aload #19
    //   2635: invokevirtual m_146908_ : ()F
    //   2638: aload #19
    //   2640: invokevirtual m_146909_ : ()F
    //   2643: invokevirtual m_9774_ : (DDDFF)V
    //   2646: aload_0
    //   2647: aload #7
    //   2649: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   2652: ifeq -> 2751
    //   2655: aload #7
    //   2657: astore #19
    //   2659: aload #19
    //   2661: aload #7
    //   2663: invokevirtual m_20185_ : ()D
    //   2666: aload #7
    //   2668: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2671: ldc_w 'x_power'
    //   2674: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2677: dsub
    //   2678: aload #7
    //   2680: invokevirtual m_20186_ : ()D
    //   2683: aload #7
    //   2685: invokevirtual m_20189_ : ()D
    //   2688: invokevirtual m_6021_ : (DDD)V
    //   2691: aload #19
    //   2693: instanceof net/minecraft/server/level/ServerPlayer
    //   2696: ifeq -> 2751
    //   2699: aload #19
    //   2701: checkcast net/minecraft/server/level/ServerPlayer
    //   2704: astore #20
    //   2706: aload #20
    //   2708: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2711: aload #7
    //   2713: invokevirtual m_20185_ : ()D
    //   2716: aload #7
    //   2718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2721: ldc_w 'x_power'
    //   2724: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2727: dsub
    //   2728: aload #7
    //   2730: invokevirtual m_20186_ : ()D
    //   2733: aload #7
    //   2735: invokevirtual m_20189_ : ()D
    //   2738: aload #19
    //   2740: invokevirtual m_146908_ : ()F
    //   2743: aload #19
    //   2745: invokevirtual m_146909_ : ()F
    //   2748: invokevirtual m_9774_ : (DDDFF)V
    //   2751: aload #7
    //   2753: astore #19
    //   2755: aload #19
    //   2757: aload #7
    //   2759: invokevirtual m_20185_ : ()D
    //   2762: aload #7
    //   2764: invokevirtual m_20186_ : ()D
    //   2767: aload #7
    //   2769: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2772: ldc_w 'y_power'
    //   2775: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2778: dadd
    //   2779: aload #7
    //   2781: invokevirtual m_20189_ : ()D
    //   2784: invokevirtual m_6021_ : (DDD)V
    //   2787: aload #19
    //   2789: instanceof net/minecraft/server/level/ServerPlayer
    //   2792: ifeq -> 2847
    //   2795: aload #19
    //   2797: checkcast net/minecraft/server/level/ServerPlayer
    //   2800: astore #20
    //   2802: aload #20
    //   2804: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2807: aload #7
    //   2809: invokevirtual m_20185_ : ()D
    //   2812: aload #7
    //   2814: invokevirtual m_20186_ : ()D
    //   2817: aload #7
    //   2819: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2822: ldc_w 'y_power'
    //   2825: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2828: dadd
    //   2829: aload #7
    //   2831: invokevirtual m_20189_ : ()D
    //   2834: aload #19
    //   2836: invokevirtual m_146908_ : ()F
    //   2839: aload #19
    //   2841: invokevirtual m_146909_ : ()F
    //   2844: invokevirtual m_9774_ : (DDDFF)V
    //   2847: aload_0
    //   2848: aload #7
    //   2850: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   2853: ifeq -> 2952
    //   2856: aload #7
    //   2858: astore #19
    //   2860: aload #19
    //   2862: aload #7
    //   2864: invokevirtual m_20185_ : ()D
    //   2867: aload #7
    //   2869: invokevirtual m_20186_ : ()D
    //   2872: aload #7
    //   2874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2877: ldc_w 'y_power'
    //   2880: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2883: dsub
    //   2884: aload #7
    //   2886: invokevirtual m_20189_ : ()D
    //   2889: invokevirtual m_6021_ : (DDD)V
    //   2892: aload #19
    //   2894: instanceof net/minecraft/server/level/ServerPlayer
    //   2897: ifeq -> 2952
    //   2900: aload #19
    //   2902: checkcast net/minecraft/server/level/ServerPlayer
    //   2905: astore #20
    //   2907: aload #20
    //   2909: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2912: aload #7
    //   2914: invokevirtual m_20185_ : ()D
    //   2917: aload #7
    //   2919: invokevirtual m_20186_ : ()D
    //   2922: aload #7
    //   2924: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2927: ldc_w 'y_power'
    //   2930: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2933: dsub
    //   2934: aload #7
    //   2936: invokevirtual m_20189_ : ()D
    //   2939: aload #19
    //   2941: invokevirtual m_146908_ : ()F
    //   2944: aload #19
    //   2946: invokevirtual m_146909_ : ()F
    //   2949: invokevirtual m_9774_ : (DDDFF)V
    //   2952: aload #7
    //   2954: astore #19
    //   2956: aload #19
    //   2958: aload #7
    //   2960: invokevirtual m_20185_ : ()D
    //   2963: aload #7
    //   2965: invokevirtual m_20186_ : ()D
    //   2968: aload #7
    //   2970: invokevirtual m_20189_ : ()D
    //   2973: aload #7
    //   2975: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2978: ldc_w 'z_power'
    //   2981: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2984: dadd
    //   2985: invokevirtual m_6021_ : (DDD)V
    //   2988: aload #19
    //   2990: instanceof net/minecraft/server/level/ServerPlayer
    //   2993: ifeq -> 3048
    //   2996: aload #19
    //   2998: checkcast net/minecraft/server/level/ServerPlayer
    //   3001: astore #20
    //   3003: aload #20
    //   3005: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3008: aload #7
    //   3010: invokevirtual m_20185_ : ()D
    //   3013: aload #7
    //   3015: invokevirtual m_20186_ : ()D
    //   3018: aload #7
    //   3020: invokevirtual m_20189_ : ()D
    //   3023: aload #7
    //   3025: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3028: ldc_w 'z_power'
    //   3031: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3034: dadd
    //   3035: aload #19
    //   3037: invokevirtual m_146908_ : ()F
    //   3040: aload #19
    //   3042: invokevirtual m_146909_ : ()F
    //   3045: invokevirtual m_9774_ : (DDDFF)V
    //   3048: aload_0
    //   3049: aload #7
    //   3051: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   3054: ifeq -> 3153
    //   3057: aload #7
    //   3059: astore #19
    //   3061: aload #19
    //   3063: aload #7
    //   3065: invokevirtual m_20185_ : ()D
    //   3068: aload #7
    //   3070: invokevirtual m_20186_ : ()D
    //   3073: aload #7
    //   3075: invokevirtual m_20189_ : ()D
    //   3078: aload #7
    //   3080: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3083: ldc_w 'z_power'
    //   3086: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3089: dsub
    //   3090: invokevirtual m_6021_ : (DDD)V
    //   3093: aload #19
    //   3095: instanceof net/minecraft/server/level/ServerPlayer
    //   3098: ifeq -> 3153
    //   3101: aload #19
    //   3103: checkcast net/minecraft/server/level/ServerPlayer
    //   3106: astore #20
    //   3108: aload #20
    //   3110: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3113: aload #7
    //   3115: invokevirtual m_20185_ : ()D
    //   3118: aload #7
    //   3120: invokevirtual m_20186_ : ()D
    //   3123: aload #7
    //   3125: invokevirtual m_20189_ : ()D
    //   3128: aload #7
    //   3130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3133: ldc_w 'z_power'
    //   3136: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3139: dsub
    //   3140: aload #19
    //   3142: invokevirtual m_146908_ : ()F
    //   3145: aload #19
    //   3147: invokevirtual m_146909_ : ()F
    //   3150: invokevirtual m_9774_ : (DDDFF)V
    //   3153: iinc #18, 1
    //   3156: goto -> 2313
    //   3159: aload_0
    //   3160: instanceof net/minecraft/server/level/ServerLevel
    //   3163: ifeq -> 3222
    //   3166: aload_0
    //   3167: checkcast net/minecraft/server/level/ServerLevel
    //   3170: astore #18
    //   3172: aload #18
    //   3174: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   3177: aload #7
    //   3179: invokevirtual m_20185_ : ()D
    //   3182: aload #7
    //   3184: invokevirtual m_20186_ : ()D
    //   3187: aload #7
    //   3189: invokevirtual m_20189_ : ()D
    //   3192: ldc2_w 10.0
    //   3195: dload #12
    //   3197: dmul
    //   3198: d2i
    //   3199: ldc2_w 0.1
    //   3202: dload #12
    //   3204: dmul
    //   3205: ldc2_w 0.1
    //   3208: dload #12
    //   3210: dmul
    //   3211: ldc2_w 0.1
    //   3214: dload #12
    //   3216: dmul
    //   3217: dconst_1
    //   3218: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3221: pop
    //   3222: aload_0
    //   3223: instanceof net/minecraft/world/level/Level
    //   3226: ifeq -> 3355
    //   3229: aload_0
    //   3230: checkcast net/minecraft/world/level/Level
    //   3233: astore #18
    //   3235: aload #18
    //   3237: invokevirtual m_5776_ : ()Z
    //   3240: ifne -> 3302
    //   3243: aload #18
    //   3245: aconst_null
    //   3246: aload #7
    //   3248: invokevirtual m_20185_ : ()D
    //   3251: aload #7
    //   3253: invokevirtual m_20186_ : ()D
    //   3256: aload #7
    //   3258: invokevirtual m_20189_ : ()D
    //   3261: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3264: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3267: new net/minecraft/resources/ResourceLocation
    //   3270: dup
    //   3271: ldc_w 'jujutsucraft:sword_sweep'
    //   3274: invokespecial <init> : (Ljava/lang/String;)V
    //   3277: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3282: checkcast net/minecraft/sounds/SoundEvent
    //   3285: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3288: ldc2_w 4.0
    //   3291: dload #12
    //   3293: dmul
    //   3294: d2f
    //   3295: fconst_1
    //   3296: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3299: goto -> 3355
    //   3302: aload #18
    //   3304: aload #7
    //   3306: invokevirtual m_20185_ : ()D
    //   3309: aload #7
    //   3311: invokevirtual m_20186_ : ()D
    //   3314: aload #7
    //   3316: invokevirtual m_20189_ : ()D
    //   3319: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3322: new net/minecraft/resources/ResourceLocation
    //   3325: dup
    //   3326: ldc_w 'jujutsucraft:sword_sweep'
    //   3329: invokespecial <init> : (Ljava/lang/String;)V
    //   3332: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3337: checkcast net/minecraft/sounds/SoundEvent
    //   3340: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3343: ldc2_w 4.0
    //   3346: dload #12
    //   3348: dmul
    //   3349: d2f
    //   3350: fconst_1
    //   3351: iconst_0
    //   3352: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3355: aload #7
    //   3357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3360: ldc_w 'cnt3'
    //   3363: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3366: ldc2_w 7.0
    //   3369: dcmpl
    //   3370: ifne -> 3487
    //   3373: aload #7
    //   3375: instanceof net/minecraft/world/entity/LivingEntity
    //   3378: ifeq -> 3428
    //   3381: aload #7
    //   3383: checkcast net/minecraft/world/entity/LivingEntity
    //   3386: astore #18
    //   3388: aload #18
    //   3390: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3393: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3396: invokevirtual get : ()Ljava/lang/Object;
    //   3399: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3402: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3405: ifeq -> 3428
    //   3408: aload #18
    //   3410: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3413: invokevirtual get : ()Ljava/lang/Object;
    //   3416: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3419: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3422: ldc2_w -16.0
    //   3425: invokevirtual m_22100_ : (D)V
    //   3428: aload #7
    //   3430: instanceof net/minecraft/world/entity/LivingEntity
    //   3433: ifeq -> 3481
    //   3436: aload #7
    //   3438: checkcast net/minecraft/world/entity/LivingEntity
    //   3441: astore #18
    //   3443: aload #18
    //   3445: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3448: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   3451: invokevirtual get : ()Ljava/lang/Object;
    //   3454: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3457: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3460: ifeq -> 3481
    //   3463: aload #18
    //   3465: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   3468: invokevirtual get : ()Ljava/lang/Object;
    //   3471: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3474: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3477: dconst_0
    //   3478: invokevirtual m_22100_ : (D)V
    //   3481: aload_0
    //   3482: aload #7
    //   3484: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   3487: aload #7
    //   3489: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3492: ldc_w 'cnt3'
    //   3495: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3498: ldc2_w 20.0
    //   3501: dcmpl
    //   3502: ifle -> 3516
    //   3505: aload #7
    //   3507: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3510: ldc 'skill'
    //   3512: dconst_0
    //   3513: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3516: aload #7
    //   3518: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3521: ldc 'attack'
    //   3523: iconst_1
    //   3524: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3527: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #31	-> 0
    //   #32	-> 5
    //   #33	-> 6
    //   #34	-> 9
    //   #35	-> 12
    //   #36	-> 15
    //   #37	-> 18
    //   #38	-> 21
    //   #39	-> 43
    //   #40	-> 61
    //   #41	-> 68
    //   #42	-> 76
    //   #43	-> 104
    //   #44	-> 136
    //   #45	-> 144
    //   #46	-> 172
    //   #47	-> 204
    //   #48	-> 212
    //   #49	-> 240
    //   #50	-> 272
    //   #51	-> 280
    //   #52	-> 308
    //   #53	-> 340
    //   #55	-> 346
    //   #58	-> 352
    //   #59	-> 360
    //   #61	-> 368
    //   #64	-> 371
    //   #65	-> 397
    //   #66	-> 433
    //   #67	-> 450
    //   #68	-> 472
    //   #69	-> 498
    //   #70	-> 519
    //   #71	-> 534
    //   #72	-> 569
    //   #73	-> 589
    //   #74	-> 624
    //   #75	-> 642
    //   #77	-> 648
    //   #78	-> 665
    //   #79	-> 695
    //   #80	-> 706
    //   #81	-> 718
    //   #82	-> 755
    //   #83	-> 792
    //   #84	-> 827
    //   #85	-> 864
    //   #90	-> 875
    //   #91	-> 888
    //   #94	-> 914
    //   #95	-> 928
    //   #96	-> 954
    //   #97	-> 966
    //   #99	-> 979
    //   #100	-> 995
    //   #102	-> 1009
    //   #103	-> 1018
    //   #104	-> 1044
    //   #105	-> 1072
    //   #106	-> 1080
    //   #107	-> 1122
    //   #102	-> 1125
    //   #111	-> 1131
    //   #112	-> 1196
    //   #110	-> 1214
    //   #113	-> 1219
    //   #114	-> 1236
    //   #116	-> 1265
    //   #118	-> 1279
    //   #119	-> 1292
    //   #120	-> 1331
    //   #121	-> 1362
    //   #122	-> 1369
    //   #123	-> 1385
    //   #124	-> 1427
    //   #125	-> 1438
    //   #126	-> 1469
    //   #127	-> 1485
    //   #128	-> 1511
    //   #133	-> 1514
    //   #138	-> 1517
    //   #139	-> 1530
    //   #140	-> 1544
    //   #141	-> 1558
    //   #142	-> 1570
    //   #143	-> 1582
    //   #145	-> 1587
    //   #146	-> 1608
    //   #147	-> 1629
    //   #149	-> 1653
    //   #150	-> 1679
    //   #151	-> 1700
    //   #152	-> 1724
    //   #153	-> 1739
    //   #154	-> 1755
    //   #155	-> 1770
    //   #156	-> 1779
    //   #157	-> 1794
    //   #158	-> 1803
    //   #159	-> 1818
    //   #160	-> 1833
    //   #161	-> 1868
    //   #162	-> 1888
    //   #163	-> 1923
    //   #164	-> 1941
    //   #165	-> 1947
    //   #166	-> 1964
    //   #167	-> 1981
    //   #168	-> 1994
    //   #169	-> 2044
    //   #170	-> 2057
    //   #171	-> 2065
    //   #173	-> 2124
    //   #176	-> 2177
    //   #177	-> 2190
    //   #178	-> 2198
    //   #180	-> 2257
    //   #183	-> 2310
    //   #184	-> 2325
    //   #185	-> 2335
    //   #186	-> 2348
    //   #188	-> 2409
    //   #189	-> 2415
    //   #190	-> 2422
    //   #191	-> 2438
    //   #192	-> 2455
    //   #193	-> 2467
    //   #194	-> 2481
    //   #195	-> 2495
    //   #196	-> 2506
    //   #197	-> 2538
    //   #201	-> 2550
    //   #202	-> 2554
    //   #203	-> 2586
    //   #204	-> 2601
    //   #206	-> 2646
    //   #208	-> 2655
    //   #209	-> 2659
    //   #210	-> 2691
    //   #211	-> 2706
    //   #215	-> 2751
    //   #216	-> 2755
    //   #217	-> 2787
    //   #218	-> 2802
    //   #220	-> 2847
    //   #222	-> 2856
    //   #223	-> 2860
    //   #224	-> 2892
    //   #225	-> 2907
    //   #229	-> 2952
    //   #230	-> 2956
    //   #231	-> 2988
    //   #232	-> 3003
    //   #234	-> 3048
    //   #236	-> 3057
    //   #237	-> 3061
    //   #238	-> 3093
    //   #239	-> 3108
    //   #183	-> 3153
    //   #244	-> 3159
    //   #245	-> 3172
    //   #246	-> 3222
    //   #247	-> 3235
    //   #248	-> 3243
    //   #250	-> 3302
    //   #254	-> 3355
    //   #255	-> 3373
    //   #256	-> 3408
    //   #257	-> 3428
    //   #258	-> 3463
    //   #259	-> 3481
    //   #261	-> 3487
    //   #262	-> 3505
    //   #265	-> 3516
    //   #266	-> 3527
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   91	53	18	_plr4	Lnet/minecraft/server/level/ServerPlayer;
    //   159	53	19	_plr5	Lnet/minecraft/server/level/ServerPlayer;
    //   227	53	20	_plr6	Lnet/minecraft/server/level/ServerPlayer;
    //   295	51	21	_plr7	Lnet/minecraft/server/level/ServerPlayer;
    //   386	47	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   487	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   549	40	18	_livingEntity16	Lnet/minecraft/world/entity/LivingEntity;
    //   604	38	18	_livingEntity17	Lnet/minecraft/world/entity/LivingEntity;
    //   680	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   733	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   770	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   807	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   842	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1033	39	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1012	119	18	index0	I
    //   1155	37	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1362	152	21	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1292	225	18	_center	Lnet/minecraft/world/phys/Vec3;
    //   1331	186	19	_entfound	Ljava/util/List;
    //   1668	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1770	9	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1794	9	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1818	15	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1848	40	18	_livingEntity81	Lnet/minecraft/world/entity/LivingEntity;
    //   1903	38	18	_livingEntity82	Lnet/minecraft/world/entity/LivingEntity;
    //   1994	50	18	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2057	120	18	_level	Lnet/minecraft/world/level/Level;
    //   2190	120	18	_level	Lnet/minecraft/world/level/Level;
    //   2348	61	19	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2601	45	20	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2554	92	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   2706	45	20	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2659	92	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   2802	45	20	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2755	92	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   2907	45	20	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2860	92	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   3003	45	20	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2956	92	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   3108	45	20	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   3061	92	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   2313	846	18	index1	I
    //   3172	50	18	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3235	120	18	_level	Lnet/minecraft/world/level/Level;
    //   3388	40	18	_livingEntity153	Lnet/minecraft/world/entity/LivingEntity;
    //   3443	38	18	_livingEntity154	Lnet/minecraft/world/entity/LivingEntity;
    //   0	3528	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3528	1	x	D
    //   0	3528	3	y	D
    //   0	3528	5	z	D
    //   0	3528	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3519	8	CNT6	D
    //   12	3516	10	num1	D
    //   15	3513	12	range	D
    //   18	3510	14	level_newShadowStyle	D
    //   21	3507	16	dis	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1331	186	19	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueIaiYudukiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */