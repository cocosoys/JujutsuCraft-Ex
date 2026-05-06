package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class EffectCharactorProcedure {
  public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 8
    //   4: aload_2
    //   5: ifnonnull -> 9
    //   8: return
    //   9: ldc ''
    //   11: astore_3
    //   12: aconst_null
    //   13: astore #4
    //   15: aconst_null
    //   16: astore #5
    //   18: iconst_0
    //   19: istore #6
    //   21: iconst_0
    //   22: istore #7
    //   24: iconst_0
    //   25: istore #8
    //   27: dconst_0
    //   28: dstore #9
    //   30: dconst_0
    //   31: dstore #11
    //   33: dconst_0
    //   34: dstore #13
    //   36: dconst_0
    //   37: dstore #15
    //   39: dconst_0
    //   40: dstore #17
    //   42: dconst_0
    //   43: dstore #19
    //   45: dconst_0
    //   46: dstore #21
    //   48: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   51: astore #23
    //   53: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   56: astore #24
    //   58: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   61: astore #25
    //   63: aload_2
    //   64: astore #4
    //   66: aload #4
    //   68: instanceof net/minecraft/world/entity/LivingEntity
    //   71: ifne -> 75
    //   74: return
    //   75: aload_1
    //   76: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   79: ldc 'skill'
    //   81: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   84: ldc2_w 100.0
    //   87: dcmpl
    //   88: ifle -> 107
    //   91: aload_1
    //   92: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   95: ldc 'attack'
    //   97: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   100: ifne -> 107
    //   103: iconst_1
    //   104: goto -> 108
    //   107: iconst_0
    //   108: istore #8
    //   110: aload #4
    //   112: invokevirtual m_20185_ : ()D
    //   115: dstore #9
    //   117: aload #4
    //   119: invokevirtual m_20186_ : ()D
    //   122: aload #4
    //   124: invokevirtual m_20206_ : ()F
    //   127: f2d
    //   128: ldc2_w 0.5
    //   131: dmul
    //   132: dadd
    //   133: dstore #17
    //   135: aload #4
    //   137: invokevirtual m_20189_ : ()D
    //   140: dstore #11
    //   142: aload_1
    //   143: instanceof net/minecraft/world/entity/LivingEntity
    //   146: ifeq -> 163
    //   149: aload_1
    //   150: checkcast net/minecraft/world/entity/LivingEntity
    //   153: astore #26
    //   155: aload #26
    //   157: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   160: goto -> 166
    //   163: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   166: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   169: astore #25
    //   171: aload #25
    //   173: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   176: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DRAGON_BONE : Lnet/minecraftforge/registries/RegistryObject;
    //   179: invokevirtual get : ()Ljava/lang/Object;
    //   182: if_acmpne -> 267
    //   185: aload_1
    //   186: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   189: ldc 'attack'
    //   191: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   194: ifeq -> 267
    //   197: aload_1
    //   198: instanceof net/minecraft/world/entity/LivingEntity
    //   201: ifeq -> 218
    //   204: aload_1
    //   205: checkcast net/minecraft/world/entity/LivingEntity
    //   208: astore #26
    //   210: aload #26
    //   212: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   215: goto -> 221
    //   218: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   221: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   224: ldc 'power_energy'
    //   226: aload #25
    //   228: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   231: ldc 'power_energy'
    //   233: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   236: aload_1
    //   237: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   240: ldc 'cnt6'
    //   242: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   245: ldc2_w 0.1
    //   248: invokestatic max : (DD)D
    //   251: ldc2_w 5.0
    //   254: invokestatic min : (DD)D
    //   257: dadd
    //   258: ldc2_w 10.0
    //   261: invokestatic min : (DD)D
    //   264: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   267: aload #4
    //   269: instanceof net/minecraft/world/entity/LivingEntity
    //   272: ifeq -> 290
    //   275: aload #4
    //   277: checkcast net/minecraft/world/entity/LivingEntity
    //   280: astore #26
    //   282: aload #26
    //   284: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   287: goto -> 293
    //   290: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   293: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   296: astore #25
    //   298: aload #4
    //   300: instanceof net/minecraft/world/entity/LivingEntity
    //   303: ifeq -> 321
    //   306: aload #4
    //   308: checkcast net/minecraft/world/entity/LivingEntity
    //   311: astore #26
    //   313: aload #26
    //   315: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   318: goto -> 324
    //   321: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   324: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   327: astore #24
    //   329: aload #25
    //   331: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   334: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DRAGON_BONE : Lnet/minecraftforge/registries/RegistryObject;
    //   337: invokevirtual get : ()Ljava/lang/Object;
    //   340: if_acmpeq -> 357
    //   343: aload #24
    //   345: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   348: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DRAGON_BONE : Lnet/minecraftforge/registries/RegistryObject;
    //   351: invokevirtual get : ()Ljava/lang/Object;
    //   354: if_acmpne -> 587
    //   357: aload #4
    //   359: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   362: ldc 'attack'
    //   364: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   367: ifne -> 415
    //   370: aload #4
    //   372: instanceof net/minecraft/world/entity/LivingEntity
    //   375: ifeq -> 402
    //   378: aload #4
    //   380: checkcast net/minecraft/world/entity/LivingEntity
    //   383: astore #26
    //   385: aload #26
    //   387: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   390: invokevirtual get : ()Ljava/lang/Object;
    //   393: checkcast net/minecraft/world/effect/MobEffect
    //   396: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   399: ifne -> 415
    //   402: aload #4
    //   404: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   407: ldc 'guard'
    //   409: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   412: ifeq -> 587
    //   415: aload #25
    //   417: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   420: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DRAGON_BONE : Lnet/minecraftforge/registries/RegistryObject;
    //   423: invokevirtual get : ()Ljava/lang/Object;
    //   426: if_acmpne -> 501
    //   429: aload #4
    //   431: instanceof net/minecraft/world/entity/LivingEntity
    //   434: ifeq -> 452
    //   437: aload #4
    //   439: checkcast net/minecraft/world/entity/LivingEntity
    //   442: astore #27
    //   444: aload #27
    //   446: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   449: goto -> 455
    //   452: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   455: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   458: ldc 'power_energy'
    //   460: aload #25
    //   462: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   465: ldc 'power_energy'
    //   467: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   470: aload_1
    //   471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   474: ldc 'cnt6'
    //   476: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   479: ldc2_w 0.1
    //   482: invokestatic max : (DD)D
    //   485: ldc2_w 5.0
    //   488: invokestatic min : (DD)D
    //   491: dadd
    //   492: ldc2_w 10.0
    //   495: invokestatic min : (DD)D
    //   498: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   501: aload #24
    //   503: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   506: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.DRAGON_BONE : Lnet/minecraftforge/registries/RegistryObject;
    //   509: invokevirtual get : ()Ljava/lang/Object;
    //   512: if_acmpne -> 587
    //   515: aload #4
    //   517: instanceof net/minecraft/world/entity/LivingEntity
    //   520: ifeq -> 538
    //   523: aload #4
    //   525: checkcast net/minecraft/world/entity/LivingEntity
    //   528: astore #27
    //   530: aload #27
    //   532: invokevirtual m_21206_ : ()Lnet/minecraft/world/item/ItemStack;
    //   535: goto -> 541
    //   538: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   541: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   544: ldc 'power_energy'
    //   546: aload #24
    //   548: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   551: ldc 'power_energy'
    //   553: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   556: aload_1
    //   557: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   560: ldc 'cnt6'
    //   562: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   565: ldc2_w 0.1
    //   568: invokestatic max : (DD)D
    //   571: ldc2_w 5.0
    //   574: invokestatic min : (DD)D
    //   577: dadd
    //   578: ldc2_w 10.0
    //   581: invokestatic min : (DD)D
    //   584: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   587: aload #4
    //   589: instanceof net/minecraft/world/entity/player/Player
    //   592: ifeq -> 633
    //   595: aload #4
    //   597: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   600: aconst_null
    //   601: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   604: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   607: dup
    //   608: invokespecial <init> : ()V
    //   611: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   614: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   617: astore #26
    //   619: aload #26
    //   621: getfield PlayerCurseTechnique : D
    //   624: dstore #19
    //   626: aload #26
    //   628: getfield PlayerCurseTechnique2 : D
    //   631: dstore #21
    //   633: aload_1
    //   634: instanceof net/mcreator/jujutsucraft/entity/EntityWaterEntity
    //   637: ifeq -> 677
    //   640: aload_1
    //   641: instanceof net/mcreator/jujutsucraft/entity/EntityWaterEntity
    //   644: ifeq -> 673
    //   647: aload_1
    //   648: checkcast net/mcreator/jujutsucraft/entity/EntityWaterEntity
    //   651: astore #26
    //   653: aload #26
    //   655: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   658: getstatic net/mcreator/jujutsucraft/entity/EntityWaterEntity.DATA_type : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   661: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   664: checkcast java/lang/Integer
    //   667: invokevirtual intValue : ()I
    //   670: goto -> 674
    //   673: iconst_0
    //   674: ifeq -> 684
    //   677: aload_1
    //   678: instanceof net/mcreator/jujutsucraft/entity/EntityWater2Entity
    //   681: ifeq -> 1004
    //   684: aload #4
    //   686: instanceof net/minecraft/world/entity/player/Player
    //   689: ifeq -> 713
    //   692: dload #19
    //   694: ldc2_w 10.0
    //   697: dcmpl
    //   698: ifeq -> 737
    //   701: dload #21
    //   703: ldc2_w 10.0
    //   706: dcmpl
    //   707: ifne -> 817
    //   710: goto -> 737
    //   713: aload #4
    //   715: instanceof net/mcreator/jujutsucraft/entity/ChosoEntity
    //   718: ifne -> 737
    //   721: aload #4
    //   723: instanceof net/mcreator/jujutsucraft/entity/EsoEntity
    //   726: ifne -> 737
    //   729: aload #4
    //   731: instanceof net/mcreator/jujutsucraft/entity/KamoNoritoshiEntity
    //   734: ifeq -> 817
    //   737: aload #4
    //   739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   742: ldc 'COOLDOWN_TICKS'
    //   744: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   747: dstore #15
    //   749: aload #4
    //   751: instanceof net/minecraft/world/entity/LivingEntity
    //   754: ifeq -> 802
    //   757: aload #4
    //   759: checkcast net/minecraft/world/entity/LivingEntity
    //   762: astore #28
    //   764: aload #28
    //   766: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   769: invokevirtual m_5776_ : ()Z
    //   772: ifne -> 802
    //   775: aload #28
    //   777: new net/minecraft/world/effect/MobEffectInstance
    //   780: dup
    //   781: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   784: invokevirtual get : ()Ljava/lang/Object;
    //   787: checkcast net/minecraft/world/effect/MobEffect
    //   790: bipush #60
    //   792: iconst_0
    //   793: iconst_0
    //   794: iconst_0
    //   795: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   798: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   801: pop
    //   802: aload #4
    //   804: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   807: ldc 'COOLDOWN_TICKS'
    //   809: dload #15
    //   811: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   814: goto -> 1004
    //   817: aload #4
    //   819: instanceof net/mcreator/jujutsucraft/entity/EntityWaterEntity
    //   822: ifeq -> 865
    //   825: aload #4
    //   827: instanceof net/mcreator/jujutsucraft/entity/EntityWaterEntity
    //   830: ifeq -> 860
    //   833: aload #4
    //   835: checkcast net/mcreator/jujutsucraft/entity/EntityWaterEntity
    //   838: astore #27
    //   840: aload #27
    //   842: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   845: getstatic net/mcreator/jujutsucraft/entity/EntityWaterEntity.DATA_type : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   848: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   851: checkcast java/lang/Integer
    //   854: invokevirtual intValue : ()I
    //   857: goto -> 861
    //   860: iconst_0
    //   861: iconst_2
    //   862: if_icmpeq -> 881
    //   865: aload #4
    //   867: instanceof net/mcreator/jujutsucraft/entity/BloodBallEntity
    //   870: ifne -> 881
    //   873: aload #4
    //   875: instanceof net/mcreator/jujutsucraft/entity/SlicingExorcismEntity
    //   878: ifeq -> 1004
    //   881: aload #4
    //   883: astore #28
    //   885: aload #28
    //   887: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   890: invokevirtual m_5776_ : ()Z
    //   893: ifne -> 988
    //   896: aload #28
    //   898: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   901: ifnull -> 988
    //   904: aload #28
    //   906: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   909: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   912: new net/minecraft/commands/CommandSourceStack
    //   915: dup
    //   916: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   919: aload #28
    //   921: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   924: aload #28
    //   926: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   929: aload #28
    //   931: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   934: instanceof net/minecraft/server/level/ServerLevel
    //   937: ifeq -> 951
    //   940: aload #28
    //   942: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   945: checkcast net/minecraft/server/level/ServerLevel
    //   948: goto -> 952
    //   951: aconst_null
    //   952: iconst_4
    //   953: aload #28
    //   955: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   958: invokeinterface getString : ()Ljava/lang/String;
    //   963: aload #28
    //   965: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   968: aload #28
    //   970: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   973: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   976: aload #28
    //   978: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   981: ldc_w 'kill @s'
    //   984: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   987: pop
    //   988: aload #4
    //   990: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   993: invokevirtual m_5776_ : ()Z
    //   996: ifne -> 1004
    //   999: aload #4
    //   1001: invokevirtual m_146870_ : ()V
    //   1004: aload_1
    //   1005: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1008: ldc 'attack'
    //   1010: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1013: ifeq -> 1023
    //   1016: aload_0
    //   1017: aload #4
    //   1019: aload_1
    //   1020: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1023: iload #8
    //   1025: ifeq -> 2191
    //   1028: aload_1
    //   1029: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1032: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1035: new net/minecraft/resources/ResourceLocation
    //   1038: dup
    //   1039: ldc_w 'forge:no_cursed_technique'
    //   1042: invokespecial <init> : (Ljava/lang/String;)V
    //   1045: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1048: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1051: ifne -> 2191
    //   1054: aload_1
    //   1055: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1058: ldc 'skill'
    //   1060: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1063: ldc2_w 705.0
    //   1066: dcmpl
    //   1067: ifeq -> 2191
    //   1070: aload #4
    //   1072: instanceof net/minecraft/world/entity/player/Player
    //   1075: ifeq -> 1099
    //   1078: dload #19
    //   1080: ldc2_w 5.0
    //   1083: dcmpl
    //   1084: ifeq -> 1115
    //   1087: dload #21
    //   1089: ldc2_w 5.0
    //   1092: dcmpl
    //   1093: ifne -> 2191
    //   1096: goto -> 1115
    //   1099: aload #4
    //   1101: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaEntity
    //   1104: ifne -> 1115
    //   1107: aload #4
    //   1109: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaCullingGameEntity
    //   1112: ifeq -> 2191
    //   1115: aload_0
    //   1116: aload #4
    //   1118: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   1121: ifeq -> 2191
    //   1124: aload_1
    //   1125: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1128: ldc 'skill'
    //   1130: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1133: ldc2_w 305.0
    //   1136: dcmpl
    //   1137: iflt -> 1267
    //   1140: aload_1
    //   1141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1144: ldc 'skill'
    //   1146: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1149: ldc2_w 320.0
    //   1152: dcmpg
    //   1153: ifge -> 1267
    //   1156: aload #4
    //   1158: instanceof net/minecraft/server/level/ServerPlayer
    //   1161: ifeq -> 1264
    //   1164: aload #4
    //   1166: checkcast net/minecraft/server/level/ServerPlayer
    //   1169: astore #26
    //   1171: aload #26
    //   1173: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1176: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1179: new net/minecraft/resources/ResourceLocation
    //   1182: dup
    //   1183: ldc_w 'jujutsucraft:skill_copy_cursed_speech'
    //   1186: invokespecial <init> : (Ljava/lang/String;)V
    //   1189: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1192: astore #27
    //   1194: aload #26
    //   1196: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1199: aload #27
    //   1201: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1204: astore #28
    //   1206: aload #28
    //   1208: invokevirtual m_8193_ : ()Z
    //   1211: ifne -> 1264
    //   1214: aload #28
    //   1216: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1219: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1224: astore #29
    //   1226: aload #29
    //   1228: invokeinterface hasNext : ()Z
    //   1233: ifeq -> 1264
    //   1236: aload #29
    //   1238: invokeinterface next : ()Ljava/lang/Object;
    //   1243: checkcast java/lang/String
    //   1246: astore #30
    //   1248: aload #26
    //   1250: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1253: aload #27
    //   1255: aload #30
    //   1257: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1260: pop
    //   1261: goto -> 1226
    //   1264: goto -> 2191
    //   1267: aload_1
    //   1268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1271: ldc 'skill'
    //   1273: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1276: ldc2_w 3810.0
    //   1279: dcmpl
    //   1280: ifne -> 1410
    //   1283: aload #4
    //   1285: instanceof net/minecraft/world/entity/player/Player
    //   1288: ifne -> 1299
    //   1291: aload #4
    //   1293: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaCullingGameEntity
    //   1296: ifeq -> 1410
    //   1299: aload #4
    //   1301: instanceof net/minecraft/server/level/ServerPlayer
    //   1304: ifeq -> 1407
    //   1307: aload #4
    //   1309: checkcast net/minecraft/server/level/ServerPlayer
    //   1312: astore #26
    //   1314: aload #26
    //   1316: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1319: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1322: new net/minecraft/resources/ResourceLocation
    //   1325: dup
    //   1326: ldc_w 'jujutsucraft:skill_copy_takako_uro'
    //   1329: invokespecial <init> : (Ljava/lang/String;)V
    //   1332: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1335: astore #27
    //   1337: aload #26
    //   1339: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1342: aload #27
    //   1344: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1347: astore #28
    //   1349: aload #28
    //   1351: invokevirtual m_8193_ : ()Z
    //   1354: ifne -> 1407
    //   1357: aload #28
    //   1359: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
    //   1362: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1367: astore #29
    //   1369: aload #29
    //   1371: invokeinterface hasNext : ()Z
    //   1376: ifeq -> 1407
    //   1379: aload #29
    //   1381: invokeinterface next : ()Ljava/lang/Object;
    //   1386: checkcast java/lang/String
    //   1389: astore #30
    //   1391: aload #26
    //   1393: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1396: aload #27
    //   1398: aload #30
    //   1400: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
    //   1403: pop
    //   1404: goto -> 1369
    //   1407: goto -> 2191
    //   1410: aload #4
    //   1412: instanceof net/minecraft/world/entity/player/Player
    //   1415: ifeq -> 1633
    //   1418: iconst_1
    //   1419: istore #7
    //   1421: new java/util/concurrent/atomic/AtomicReference
    //   1424: dup
    //   1425: invokespecial <init> : ()V
    //   1428: astore #26
    //   1430: aload #4
    //   1432: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   1435: aconst_null
    //   1436: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1439: aload #26
    //   1441: dup
    //   1442: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1445: pop
    //   1446: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1451: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1454: aload #26
    //   1456: invokevirtual get : ()Ljava/lang/Object;
    //   1459: ifnull -> 1597
    //   1462: iconst_0
    //   1463: istore #27
    //   1465: iload #27
    //   1467: aload #26
    //   1469: invokevirtual get : ()Ljava/lang/Object;
    //   1472: checkcast net/minecraftforge/items/IItemHandler
    //   1475: invokeinterface getSlots : ()I
    //   1480: if_icmpge -> 1597
    //   1483: aload #26
    //   1485: invokevirtual get : ()Ljava/lang/Object;
    //   1488: checkcast net/minecraftforge/items/IItemHandler
    //   1491: iload #27
    //   1493: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   1498: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1501: astore #28
    //   1503: aload #28
    //   1505: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1508: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.COPIED_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1511: invokevirtual get : ()Ljava/lang/Object;
    //   1514: if_acmpne -> 1591
    //   1517: aload #28
    //   1519: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1522: ldc 'skill'
    //   1524: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1527: aload_1
    //   1528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1531: ldc 'skill'
    //   1533: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1536: dcmpl
    //   1537: ifne -> 1591
    //   1540: aload #28
    //   1542: invokevirtual m_41613_ : ()I
    //   1545: bipush #10
    //   1547: if_icmpge -> 1585
    //   1550: aload #4
    //   1552: instanceof net/minecraft/world/entity/player/Player
    //   1555: ifeq -> 1585
    //   1558: aload #4
    //   1560: checkcast net/minecraft/world/entity/player/Player
    //   1563: astore #29
    //   1565: aload #28
    //   1567: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1570: astore #30
    //   1572: aload #30
    //   1574: iconst_1
    //   1575: invokevirtual m_41764_ : (I)V
    //   1578: aload #29
    //   1580: aload #30
    //   1582: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   1585: iconst_0
    //   1586: istore #7
    //   1588: goto -> 1597
    //   1591: iinc #27, 1
    //   1594: goto -> 1465
    //   1597: new net/minecraft/world/item/ItemStack
    //   1600: dup
    //   1601: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.COPIED_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1604: invokevirtual get : ()Ljava/lang/Object;
    //   1607: checkcast net/minecraft/world/level/ItemLike
    //   1610: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   1613: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1616: astore #23
    //   1618: aload #23
    //   1620: aload #23
    //   1622: invokevirtual m_41776_ : ()I
    //   1625: iconst_1
    //   1626: isub
    //   1627: invokevirtual m_41721_ : (I)V
    //   1630: goto -> 1810
    //   1633: iconst_0
    //   1634: istore #7
    //   1636: dconst_0
    //   1637: dstore #13
    //   1639: iconst_0
    //   1640: istore #26
    //   1642: iload #26
    //   1644: iconst_4
    //   1645: if_icmpge -> 1753
    //   1648: aload #4
    //   1650: instanceof net/minecraft/world/entity/LivingEntity
    //   1653: ifeq -> 1680
    //   1656: aload #4
    //   1658: checkcast net/minecraft/world/entity/LivingEntity
    //   1661: astore #27
    //   1663: aload #27
    //   1665: getstatic net/minecraft/world/entity/EquipmentSlot$Type.ARMOR : Lnet/minecraft/world/entity/EquipmentSlot$Type;
    //   1668: dload #13
    //   1670: d2i
    //   1671: invokestatic m_20744_ : (Lnet/minecraft/world/entity/EquipmentSlot$Type;I)Lnet/minecraft/world/entity/EquipmentSlot;
    //   1674: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   1677: goto -> 1683
    //   1680: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1683: astore #23
    //   1685: aload #23
    //   1687: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1690: ldc 'skill'
    //   1692: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1695: dconst_0
    //   1696: dcmpl
    //   1697: ifeq -> 1723
    //   1700: aload #23
    //   1702: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1705: ldc 'skill'
    //   1707: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1710: aload_1
    //   1711: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1714: ldc 'skill'
    //   1716: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1719: dcmpl
    //   1720: ifne -> 1729
    //   1723: iconst_1
    //   1724: istore #7
    //   1726: goto -> 1753
    //   1729: dload #13
    //   1731: dconst_1
    //   1732: dadd
    //   1733: dstore #13
    //   1735: dload #13
    //   1737: ldc2_w 3.0
    //   1740: dcmpl
    //   1741: ifle -> 1747
    //   1744: dconst_0
    //   1745: dstore #13
    //   1747: iinc #26, 1
    //   1750: goto -> 1642
    //   1753: iload #7
    //   1755: ifne -> 1810
    //   1758: iconst_1
    //   1759: istore #7
    //   1761: invokestatic random : ()D
    //   1764: ldc2_w 4.0
    //   1767: dmul
    //   1768: invokestatic floor : (D)D
    //   1771: dstore #13
    //   1773: aload #4
    //   1775: instanceof net/minecraft/world/entity/LivingEntity
    //   1778: ifeq -> 1805
    //   1781: aload #4
    //   1783: checkcast net/minecraft/world/entity/LivingEntity
    //   1786: astore #26
    //   1788: aload #26
    //   1790: getstatic net/minecraft/world/entity/EquipmentSlot$Type.ARMOR : Lnet/minecraft/world/entity/EquipmentSlot$Type;
    //   1793: dload #13
    //   1795: d2i
    //   1796: invokestatic m_20744_ : (Lnet/minecraft/world/entity/EquipmentSlot$Type;I)Lnet/minecraft/world/entity/EquipmentSlot;
    //   1799: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   1802: goto -> 1808
    //   1805: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1808: astore #23
    //   1810: iload #7
    //   1812: ifeq -> 2191
    //   1815: aload_1
    //   1816: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1819: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1822: new net/minecraft/resources/ResourceLocation
    //   1825: dup
    //   1826: ldc_w 'forge:ranged_ammo'
    //   1829: invokespecial <init> : (Ljava/lang/String;)V
    //   1832: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1835: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1838: ifeq -> 1858
    //   1841: aload_0
    //   1842: aload_1
    //   1843: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1846: ldc_w 'OWNER_UUID'
    //   1849: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1852: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   1855: goto -> 1859
    //   1858: aload_1
    //   1859: astore #5
    //   1861: aload #5
    //   1863: instanceof net/minecraft/world/entity/LivingEntity
    //   1866: ifeq -> 1874
    //   1869: aload #5
    //   1871: goto -> 1875
    //   1874: aload_1
    //   1875: astore #5
    //   1877: aload #23
    //   1879: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1882: ldc 'skill'
    //   1884: aload_1
    //   1885: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1888: ldc 'skill'
    //   1890: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1893: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1896: aload #23
    //   1898: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1901: ldc_w 'effect'
    //   1904: aload_1
    //   1905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1908: ldc_w 'effect'
    //   1911: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1914: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1917: aload #23
    //   1919: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1922: ldc 'COOLDOWN_TICKS'
    //   1924: aload_1
    //   1925: instanceof net/minecraft/world/entity/LivingEntity
    //   1928: ifeq -> 1975
    //   1931: aload_1
    //   1932: checkcast net/minecraft/world/entity/LivingEntity
    //   1935: astore #26
    //   1937: aload #26
    //   1939: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1942: invokevirtual get : ()Ljava/lang/Object;
    //   1945: checkcast net/minecraft/world/effect/MobEffect
    //   1948: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1951: ifeq -> 1975
    //   1954: aload #26
    //   1956: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1959: invokevirtual get : ()Ljava/lang/Object;
    //   1962: checkcast net/minecraft/world/effect/MobEffect
    //   1965: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1968: invokevirtual m_19557_ : ()I
    //   1971: i2d
    //   1972: goto -> 1976
    //   1975: dconst_0
    //   1976: aload_1
    //   1977: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1980: ldc 'COOLDOWN_TICKS'
    //   1982: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1985: invokestatic max : (DD)D
    //   1988: ldc2_w 2.0
    //   1991: dmul
    //   1992: ldc2_w 50.0
    //   1995: invokestatic max : (DD)D
    //   1998: invokestatic round : (D)J
    //   2001: l2d
    //   2002: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2005: aload_1
    //   2006: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2009: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2012: new net/minecraft/resources/ResourceLocation
    //   2015: dup
    //   2016: ldc_w 'forge:ranged_ammo'
    //   2019: invokespecial <init> : (Ljava/lang/String;)V
    //   2022: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2025: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2028: ifeq -> 2093
    //   2031: aload #23
    //   2033: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2036: ldc_w 'SHIKIGAMI_NAME'
    //   2039: getstatic net/minecraftforge/registries/ForgeRegistries.ENTITY_TYPES : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2042: aload_1
    //   2043: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2046: invokeinterface getKey : (Ljava/lang/Object;)Lnet/minecraft/resources/ResourceLocation;
    //   2051: invokevirtual toString : ()Ljava/lang/String;
    //   2054: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2057: aload #23
    //   2059: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2062: ldc_w 'SHIKIGAMI_HP'
    //   2065: aload_1
    //   2066: instanceof net/minecraft/world/entity/LivingEntity
    //   2069: ifeq -> 2087
    //   2072: aload_1
    //   2073: checkcast net/minecraft/world/entity/LivingEntity
    //   2076: astore #26
    //   2078: aload #26
    //   2080: invokevirtual m_21233_ : ()F
    //   2083: f2d
    //   2084: goto -> 2090
    //   2087: ldc2_w -1.0
    //   2090: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2093: aload #4
    //   2095: instanceof net/minecraft/world/entity/player/Player
    //   2098: ifeq -> 2191
    //   2101: aload #23
    //   2103: aload #5
    //   2105: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2108: invokeinterface getString : ()Ljava/lang/String;
    //   2113: ldc_w 'jujutsu.message.cursed_technique'
    //   2116: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2119: invokevirtual getString : ()Ljava/lang/String;
    //   2122: ldc_w 'jujutsu.overlay.cost'
    //   2125: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2128: invokevirtual getString : ()Ljava/lang/String;
    //   2131: aload #23
    //   2133: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2136: ldc 'COOLDOWN_TICKS'
    //   2138: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2141: invokestatic round : (D)J
    //   2144: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Ljava/lang/String;
    //   2149: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2152: invokevirtual m_41714_ : (Lnet/minecraft/network/chat/Component;)Lnet/minecraft/world/item/ItemStack;
    //   2155: pop
    //   2156: aload #4
    //   2158: instanceof net/minecraft/world/entity/player/Player
    //   2161: ifeq -> 2191
    //   2164: aload #4
    //   2166: checkcast net/minecraft/world/entity/player/Player
    //   2169: astore #26
    //   2171: aload #23
    //   2173: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2176: astore #27
    //   2178: aload #27
    //   2180: iconst_1
    //   2181: invokevirtual m_41764_ : (I)V
    //   2184: aload #26
    //   2186: aload #27
    //   2188: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
    //   2191: aload_1
    //   2192: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2195: ldc 'skill'
    //   2197: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2200: ldc2_w 2815.0
    //   2203: dcmpl
    //   2204: ifne -> 2285
    //   2207: aload #4
    //   2209: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2212: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2215: new net/minecraft/resources/ResourceLocation
    //   2218: dup
    //   2219: ldc_w 'forge:ranged_ammo'
    //   2222: invokespecial <init> : (Ljava/lang/String;)V
    //   2225: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2228: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2231: ifeq -> 2285
    //   2234: aload #4
    //   2236: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2239: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2242: new net/minecraft/resources/ResourceLocation
    //   2245: dup
    //   2246: ldc_w 'forge:no_cursed_technique'
    //   2249: invokespecial <init> : (Ljava/lang/String;)V
    //   2252: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2255: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2258: ifne -> 2285
    //   2261: aload #4
    //   2263: invokevirtual m_6084_ : ()Z
    //   2266: ifne -> 2285
    //   2269: aload #4
    //   2271: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2274: invokevirtual m_5776_ : ()Z
    //   2277: ifne -> 2285
    //   2280: aload #4
    //   2282: invokevirtual m_146870_ : ()V
    //   2285: aload #4
    //   2287: instanceof net/minecraft/world/entity/LivingEntity
    //   2290: ifeq -> 2311
    //   2293: aload #4
    //   2295: checkcast net/minecraft/world/entity/LivingEntity
    //   2298: astore #26
    //   2300: aload #26
    //   2302: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2305: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2308: goto -> 2314
    //   2311: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2314: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2317: astore #25
    //   2319: aload #25
    //   2321: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2324: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   2327: invokevirtual get : ()Ljava/lang/Object;
    //   2330: if_acmpeq -> 2347
    //   2333: aload #25
    //   2335: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2338: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   2341: invokevirtual get : ()Ljava/lang/Object;
    //   2344: if_acmpne -> 2673
    //   2347: aload #4
    //   2349: instanceof net/minecraft/world/entity/player/Player
    //   2352: ifeq -> 2378
    //   2355: aload #4
    //   2357: checkcast net/minecraft/world/entity/player/Player
    //   2360: astore #26
    //   2362: aload #26
    //   2364: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   2367: aload #25
    //   2369: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2372: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   2375: ifne -> 2673
    //   2378: iconst_0
    //   2379: istore #6
    //   2381: iload #8
    //   2383: ifeq -> 2410
    //   2386: aload_1
    //   2387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2390: ldc 'skill'
    //   2392: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2395: invokestatic round : (D)J
    //   2398: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   2403: astore_3
    //   2404: iconst_1
    //   2405: istore #6
    //   2407: goto -> 2447
    //   2410: aload_1
    //   2411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2414: ldc_w 'skill_domain'
    //   2417: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2420: dconst_0
    //   2421: dcmpl
    //   2422: ifeq -> 2447
    //   2425: aload_1
    //   2426: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2429: ldc_w 'skill_domain'
    //   2432: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2435: invokestatic round : (D)J
    //   2438: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   2443: astore_3
    //   2444: iconst_1
    //   2445: istore #6
    //   2447: iload #6
    //   2449: ifeq -> 2673
    //   2452: aload #25
    //   2454: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2457: aload_3
    //   2458: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2461: dconst_0
    //   2462: dcmpl
    //   2463: ifne -> 2673
    //   2466: dconst_1
    //   2467: dstore #13
    //   2469: iconst_0
    //   2470: istore #27
    //   2472: iload #27
    //   2474: sipush #800
    //   2477: if_icmpge -> 2673
    //   2480: aload #25
    //   2482: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2485: dload #13
    //   2487: invokestatic round : (D)J
    //   2490: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   2495: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   2498: ldc ''
    //   2500: invokevirtual equals : (Ljava/lang/Object;)Z
    //   2503: ifne -> 2531
    //   2506: aload #25
    //   2508: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2511: dload #13
    //   2513: invokestatic round : (D)J
    //   2516: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   2521: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   2524: aload_3
    //   2525: invokevirtual equals : (Ljava/lang/Object;)Z
    //   2528: ifeq -> 2661
    //   2531: aload #4
    //   2533: instanceof net/minecraft/world/entity/LivingEntity
    //   2536: ifeq -> 2557
    //   2539: aload #4
    //   2541: checkcast net/minecraft/world/entity/LivingEntity
    //   2544: astore #28
    //   2546: aload #28
    //   2548: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2551: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2554: goto -> 2560
    //   2557: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2560: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2563: dload #13
    //   2565: invokestatic round : (D)J
    //   2568: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   2573: aload_3
    //   2574: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2577: aload #4
    //   2579: instanceof net/minecraft/world/entity/LivingEntity
    //   2582: ifeq -> 2603
    //   2585: aload #4
    //   2587: checkcast net/minecraft/world/entity/LivingEntity
    //   2590: astore #28
    //   2592: aload #28
    //   2594: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2597: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2600: goto -> 2606
    //   2603: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2606: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2609: aload_3
    //   2610: dconst_1
    //   2611: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2614: aload #4
    //   2616: instanceof net/minecraft/world/entity/player/Player
    //   2619: ifeq -> 2658
    //   2622: aload #4
    //   2624: checkcast net/minecraft/world/entity/player/Player
    //   2627: astore #28
    //   2629: aload #28
    //   2631: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2634: invokevirtual m_5776_ : ()Z
    //   2637: ifne -> 2658
    //   2640: aload #28
    //   2642: ldc_w 'jujutsu.message.adaptation_start'
    //   2645: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2648: invokevirtual getString : ()Ljava/lang/String;
    //   2651: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2654: iconst_0
    //   2655: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   2658: goto -> 2673
    //   2661: dload #13
    //   2663: dconst_1
    //   2664: dadd
    //   2665: dstore #13
    //   2667: iinc #27, 1
    //   2670: goto -> 2472
    //   2673: aload_1
    //   2674: instanceof net/minecraft/world/entity/LivingEntity
    //   2677: ifeq -> 2697
    //   2680: aload_1
    //   2681: checkcast net/minecraft/world/entity/LivingEntity
    //   2684: astore #26
    //   2686: aload #26
    //   2688: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2691: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   2694: goto -> 2700
    //   2697: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   2700: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   2703: astore #25
    //   2705: aload #25
    //   2707: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2710: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   2713: invokevirtual get : ()Ljava/lang/Object;
    //   2716: if_acmpeq -> 2733
    //   2719: aload #25
    //   2721: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2724: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   2727: invokevirtual get : ()Ljava/lang/Object;
    //   2730: if_acmpne -> 3015
    //   2733: aload_1
    //   2734: instanceof net/minecraft/world/entity/player/Player
    //   2737: ifeq -> 2762
    //   2740: aload_1
    //   2741: checkcast net/minecraft/world/entity/player/Player
    //   2744: astore #26
    //   2746: aload #26
    //   2748: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   2751: aload #25
    //   2753: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2756: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   2759: ifne -> 3015
    //   2762: aload #4
    //   2764: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2767: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2770: new net/minecraft/resources/ResourceLocation
    //   2773: dup
    //   2774: ldc_w 'forge:ranged_ammo'
    //   2777: invokespecial <init> : (Ljava/lang/String;)V
    //   2780: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2783: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2786: ifeq -> 3015
    //   2789: aload_1
    //   2790: instanceof net/minecraft/world/entity/player/Player
    //   2793: ifeq -> 2833
    //   2796: aload_1
    //   2797: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2800: aconst_null
    //   2801: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2804: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2807: dup
    //   2808: invokespecial <init> : ()V
    //   2811: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2814: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2817: astore #27
    //   2819: aload #27
    //   2821: getfield PlayerCurseTechnique : D
    //   2824: dstore #19
    //   2826: aload #27
    //   2828: getfield PlayerCurseTechnique2 : D
    //   2831: dstore #21
    //   2833: aload_1
    //   2834: instanceof net/minecraft/world/entity/player/Player
    //   2837: ifeq -> 2861
    //   2840: dload #19
    //   2842: ldc2_w 16.0
    //   2845: dcmpl
    //   2846: ifeq -> 2875
    //   2849: dload #21
    //   2851: ldc2_w 16.0
    //   2854: dcmpl
    //   2855: ifne -> 3015
    //   2858: goto -> 2875
    //   2861: aload_1
    //   2862: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   2865: ifne -> 2875
    //   2868: aload_1
    //   2869: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade010Entity
    //   2872: ifeq -> 3015
    //   2875: aload #25
    //   2877: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2880: aload #4
    //   2882: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2885: ldc 'skill'
    //   2887: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2890: invokestatic round : (D)J
    //   2893: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   2898: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2901: ldc2_w 100.0
    //   2904: dcmpl
    //   2905: iflt -> 3015
    //   2908: aload #4
    //   2910: astore #27
    //   2912: aload #27
    //   2914: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2917: invokevirtual m_5776_ : ()Z
    //   2920: ifne -> 3015
    //   2923: aload #27
    //   2925: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2928: ifnull -> 3015
    //   2931: aload #27
    //   2933: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2936: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2939: new net/minecraft/commands/CommandSourceStack
    //   2942: dup
    //   2943: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2946: aload #27
    //   2948: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2951: aload #27
    //   2953: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2956: aload #27
    //   2958: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2961: instanceof net/minecraft/server/level/ServerLevel
    //   2964: ifeq -> 2978
    //   2967: aload #27
    //   2969: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2972: checkcast net/minecraft/server/level/ServerLevel
    //   2975: goto -> 2979
    //   2978: aconst_null
    //   2979: iconst_4
    //   2980: aload #27
    //   2982: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2985: invokeinterface getString : ()Ljava/lang/String;
    //   2990: aload #27
    //   2992: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2995: aload #27
    //   2997: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3000: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3003: aload #27
    //   3005: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3008: ldc_w 'kill @s'
    //   3011: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3014: pop
    //   3015: aload #4
    //   3017: invokevirtual m_6084_ : ()Z
    //   3020: ifne -> 3184
    //   3023: aload #4
    //   3025: instanceof net/minecraft/world/entity/player/Player
    //   3028: ifeq -> 3184
    //   3031: aload_1
    //   3032: instanceof net/minecraft/world/entity/player/Player
    //   3035: ifne -> 3184
    //   3038: aload_1
    //   3039: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   3042: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   3045: new net/minecraft/resources/ResourceLocation
    //   3048: dup
    //   3049: ldc_w 'forge:ranged_ammo'
    //   3052: invokespecial <init> : (Ljava/lang/String;)V
    //   3055: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   3058: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   3061: ifeq -> 3081
    //   3064: aload_0
    //   3065: aload_1
    //   3066: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3069: ldc_w 'OWNER_UUID'
    //   3072: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   3075: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   3078: goto -> 3082
    //   3081: aload_1
    //   3082: astore #5
    //   3084: aload #5
    //   3086: instanceof net/minecraft/world/entity/LivingEntity
    //   3089: ifeq -> 3097
    //   3092: aload #5
    //   3094: goto -> 3098
    //   3097: aload_1
    //   3098: astore #5
    //   3100: aload #5
    //   3102: instanceof net/minecraft/world/entity/player/Player
    //   3105: ifne -> 3184
    //   3108: dconst_1
    //   3109: dstore #13
    //   3111: iconst_0
    //   3112: istore #26
    //   3114: iload #26
    //   3116: sipush #128
    //   3119: if_icmpge -> 3184
    //   3122: dload #13
    //   3124: invokestatic round : (D)J
    //   3127: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   3132: astore_3
    //   3133: aload #5
    //   3135: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3138: aload_3
    //   3139: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   3142: ldc ''
    //   3144: invokevirtual equals : (Ljava/lang/Object;)Z
    //   3147: ifeq -> 3172
    //   3150: aload #5
    //   3152: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3155: aload_3
    //   3156: aload #4
    //   3158: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3161: invokeinterface getString : ()Ljava/lang/String;
    //   3166: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   3169: goto -> 3184
    //   3172: dload #13
    //   3174: dconst_1
    //   3175: dadd
    //   3176: dstore #13
    //   3178: iinc #26, 1
    //   3181: goto -> 3114
    //   3184: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #45	-> 0
    //   #46	-> 8
    //   #47	-> 9
    //   #48	-> 12
    //   #49	-> 15
    //   #50	-> 18
    //   #51	-> 21
    //   #52	-> 24
    //   #53	-> 27
    //   #54	-> 30
    //   #55	-> 33
    //   #56	-> 36
    //   #57	-> 39
    //   #58	-> 42
    //   #59	-> 45
    //   #60	-> 48
    //   #61	-> 53
    //   #62	-> 58
    //   #63	-> 63
    //   #64	-> 66
    //   #65	-> 74
    //   #67	-> 75
    //   #68	-> 110
    //   #69	-> 117
    //   #70	-> 135
    //   #71	-> 142
    //   #72	-> 171
    //   #73	-> 185
    //   #74	-> 197
    //   #75	-> 228
    //   #74	-> 264
    //   #78	-> 267
    //   #79	-> 298
    //   #80	-> 329
    //   #81	-> 357
    //   #82	-> 415
    //   #83	-> 429
    //   #84	-> 462
    //   #83	-> 498
    //   #86	-> 501
    //   #87	-> 515
    //   #88	-> 548
    //   #87	-> 584
    //   #92	-> 587
    //   #93	-> 595
    //   #94	-> 619
    //   #95	-> 626
    //   #97	-> 633
    //   #98	-> 684
    //   #99	-> 737
    //   #100	-> 749
    //   #101	-> 775
    //   #102	-> 802
    //   #103	-> 817
    //   #106	-> 881
    //   #107	-> 885
    //   #108	-> 904
    //   #109	-> 955
    //   #108	-> 984
    //   #112	-> 988
    //   #113	-> 999
    //   #116	-> 1004
    //   #117	-> 1016
    //   #119	-> 1023
    //   #120	-> 1070
    //   #121	-> 1115
    //   #122	-> 1124
    //   #123	-> 1156
    //   #124	-> 1171
    //   #125	-> 1194
    //   #126	-> 1206
    //   #127	-> 1214
    //   #128	-> 1248
    //   #130	-> 1264
    //   #131	-> 1267
    //   #132	-> 1299
    //   #133	-> 1314
    //   #134	-> 1337
    //   #135	-> 1349
    //   #136	-> 1357
    //   #137	-> 1391
    //   #139	-> 1407
    //   #141	-> 1410
    //   #142	-> 1418
    //   #144	-> 1421
    //   #145	-> 1430
    //   #146	-> 1454
    //   #147	-> 1462
    //   #148	-> 1483
    //   #149	-> 1503
    //   #150	-> 1517
    //   #151	-> 1540
    //   #152	-> 1550
    //   #153	-> 1565
    //   #154	-> 1572
    //   #155	-> 1578
    //   #158	-> 1585
    //   #159	-> 1588
    //   #147	-> 1591
    //   #165	-> 1597
    //   #166	-> 1618
    //   #168	-> 1633
    //   #169	-> 1636
    //   #170	-> 1639
    //   #171	-> 1648
    //   #172	-> 1685
    //   #173	-> 1723
    //   #174	-> 1726
    //   #176	-> 1729
    //   #177	-> 1735
    //   #178	-> 1744
    //   #170	-> 1747
    //   #181	-> 1753
    //   #182	-> 1758
    //   #183	-> 1761
    //   #184	-> 1773
    //   #187	-> 1810
    //   #188	-> 1815
    //   #189	-> 1861
    //   #190	-> 1877
    //   #191	-> 1896
    //   #192	-> 1917
    //   #194	-> 1924
    //   #195	-> 1977
    //   #194	-> 1985
    //   #193	-> 1998
    //   #192	-> 2002
    //   #196	-> 2005
    //   #197	-> 2031
    //   #198	-> 2057
    //   #200	-> 2093
    //   #201	-> 2101
    //   #202	-> 2125
    //   #201	-> 2149
    //   #203	-> 2156
    //   #204	-> 2171
    //   #205	-> 2178
    //   #206	-> 2184
    //   #214	-> 2191
    //   #215	-> 2207
    //   #216	-> 2261
    //   #217	-> 2269
    //   #218	-> 2280
    //   #222	-> 2285
    //   #223	-> 2319
    //   #224	-> 2347
    //   #225	-> 2378
    //   #226	-> 2381
    //   #227	-> 2386
    //   #228	-> 2404
    //   #229	-> 2410
    //   #230	-> 2425
    //   #231	-> 2444
    //   #233	-> 2447
    //   #234	-> 2452
    //   #235	-> 2466
    //   #236	-> 2469
    //   #237	-> 2480
    //   #238	-> 2531
    //   #239	-> 2577
    //   #240	-> 2614
    //   #241	-> 2640
    //   #242	-> 2658
    //   #244	-> 2661
    //   #236	-> 2667
    //   #250	-> 2673
    //   #251	-> 2705
    //   #252	-> 2733
    //   #253	-> 2762
    //   #254	-> 2789
    //   #255	-> 2796
    //   #256	-> 2819
    //   #257	-> 2826
    //   #259	-> 2833
    //   #260	-> 2875
    //   #262	-> 2908
    //   #263	-> 2912
    //   #264	-> 2931
    //   #265	-> 2982
    //   #264	-> 3011
    //   #273	-> 3015
    //   #274	-> 3023
    //   #275	-> 3031
    //   #276	-> 3038
    //   #277	-> 3084
    //   #278	-> 3100
    //   #279	-> 3108
    //   #280	-> 3111
    //   #281	-> 3122
    //   #282	-> 3133
    //   #283	-> 3150
    //   #284	-> 3169
    //   #286	-> 3172
    //   #280	-> 3178
    //   #292	-> 3184
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   155	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   210	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   282	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   313	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   385	17	26	_livEnt19	Lnet/minecraft/world/entity/LivingEntity;
    //   444	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   530	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   619	14	26	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   653	20	26	_datEntI	Lnet/mcreator/jujutsucraft/entity/EntityWaterEntity;
    //   764	38	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   840	20	27	_datEntI	Lnet/mcreator/jujutsucraft/entity/EntityWaterEntity;
    //   885	103	28	_ent	Lnet/minecraft/world/entity/Entity;
    //   1248	13	30	criteria	Ljava/lang/String;
    //   1194	70	27	_adv	Lnet/minecraft/advancements/Advancement;
    //   1206	58	28	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1171	93	26	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1391	13	30	criteria	Ljava/lang/String;
    //   1337	70	27	_adv	Lnet/minecraft/advancements/Advancement;
    //   1349	58	28	_ap	Lnet/minecraft/advancements/AdvancementProgress;
    //   1314	93	26	_player	Lnet/minecraft/server/level/ServerPlayer;
    //   1572	13	30	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1565	20	29	_player	Lnet/minecraft/world/entity/player/Player;
    //   1503	88	28	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   1465	132	27	_idx	I
    //   1430	167	26	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   1663	17	27	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   1642	111	26	index0	I
    //   1788	17	26	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   1937	38	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2078	9	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2178	13	27	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   2171	20	26	_player	Lnet/minecraft/world/entity/player/Player;
    //   2300	11	26	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2362	16	26	_plrCldCheck108	Lnet/minecraft/world/entity/player/Player;
    //   2546	11	28	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2592	11	28	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2629	29	28	_player	Lnet/minecraft/world/entity/player/Player;
    //   2472	201	27	index1	I
    //   2686	11	26	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   2746	16	26	_plrCldCheck124	Lnet/minecraft/world/entity/player/Player;
    //   2819	14	27	pVars_target	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   2912	103	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   3114	70	26	index2	I
    //   0	3185	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3185	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	3185	2	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   12	3173	3	STR1	Ljava/lang/String;
    //   15	3170	4	entity_a	Lnet/minecraft/world/entity/Entity;
    //   18	3167	5	entity_b	Lnet/minecraft/world/entity/Entity;
    //   21	3164	6	logic_start	Z
    //   24	3161	7	logic_a	Z
    //   27	3158	8	cursed_technique	Z
    //   30	3155	9	x_pos	D
    //   33	3152	11	z_pos	D
    //   36	3149	13	NUM1	D
    //   39	3146	15	old_cool	D
    //   42	3143	17	y_pos	D
    //   45	3140	19	T1	D
    //   48	3137	21	T2	D
    //   53	3132	23	item_A	Lnet/minecraft/world/item/ItemStack;
    //   58	3127	24	equipment_item_offhand	Lnet/minecraft/world/item/ItemStack;
    //   63	3122	25	equipment_item	Lnet/minecraft/world/item/ItemStack;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1430	167	26	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectCharactorProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */