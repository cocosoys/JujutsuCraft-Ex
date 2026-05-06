package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class CursedTechniqueOnPotionActiveTickProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: ldc ''
    //   8: astore #8
    //   10: dconst_0
    //   11: dstore #9
    //   13: dconst_0
    //   14: dstore #11
    //   16: dconst_0
    //   17: dstore #13
    //   19: aload #7
    //   21: invokevirtual m_6084_ : ()Z
    //   24: ifeq -> 1623
    //   27: aload #7
    //   29: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   32: ldc 'skill'
    //   34: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   37: invokestatic round : (D)J
    //   40: l2d
    //   41: dstore #11
    //   43: dload #11
    //   45: dconst_0
    //   46: dcmpl
    //   47: ifeq -> 1538
    //   50: dload #11
    //   52: ldc2_w 100.0
    //   55: drem
    //   56: dstore #9
    //   58: dload #9
    //   60: ldc2_w 21.0
    //   63: dcmpl
    //   64: ifne -> 382
    //   67: aload #7
    //   69: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   72: ldc 'cnt3'
    //   74: aload #7
    //   76: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   79: ldc 'cnt3'
    //   81: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   84: dconst_1
    //   85: dadd
    //   86: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   89: aload #7
    //   91: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   94: ldc 'PRESS_Z'
    //   96: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   99: ifeq -> 331
    //   102: ldc2_w 20.0
    //   105: aload #7
    //   107: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   110: ldc 'cnt3'
    //   112: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   115: dsub
    //   116: ldc2_w 0.25
    //   119: dmul
    //   120: invokestatic round : (D)J
    //   123: l2d
    //   124: dstore #13
    //   126: ldc 'jujutsu.message.long_press'
    //   128: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   131: invokevirtual getString : ()Ljava/lang/String;
    //   134: astore #8
    //   136: iconst_0
    //   137: istore #15
    //   139: iload #15
    //   141: dload #13
    //   143: d2i
    //   144: if_icmpge -> 162
    //   147: aload #8
    //   149: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   154: astore #8
    //   156: iinc #15, 1
    //   159: goto -> 139
    //   162: aload #7
    //   164: instanceof net/minecraft/world/entity/player/Player
    //   167: ifeq -> 199
    //   170: aload #7
    //   172: checkcast net/minecraft/world/entity/player/Player
    //   175: astore #15
    //   177: aload #15
    //   179: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   182: invokevirtual m_5776_ : ()Z
    //   185: ifne -> 199
    //   188: aload #15
    //   190: aload #8
    //   192: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   195: iconst_1
    //   196: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   199: aload #7
    //   201: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   204: ldc 'cnt3'
    //   206: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   209: ldc2_w 20.0
    //   212: dcmpl
    //   213: iflt -> 1568
    //   216: aload #7
    //   218: instanceof net/minecraft/world/entity/player/Player
    //   221: ifeq -> 253
    //   224: aload #7
    //   226: checkcast net/minecraft/world/entity/player/Player
    //   229: astore #15
    //   231: aload #15
    //   233: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   236: invokevirtual m_5776_ : ()Z
    //   239: ifne -> 253
    //   242: aload #15
    //   244: ldc ''
    //   246: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   249: iconst_1
    //   250: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   253: aload #7
    //   255: instanceof net/minecraft/world/entity/LivingEntity
    //   258: ifeq -> 283
    //   261: aload #7
    //   263: checkcast net/minecraft/world/entity/LivingEntity
    //   266: astore #15
    //   268: aload #15
    //   270: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   273: invokevirtual get : ()Ljava/lang/Object;
    //   276: checkcast net/minecraft/world/effect/MobEffect
    //   279: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   282: pop
    //   283: aload #7
    //   285: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   288: ldc 'skill'
    //   290: dconst_0
    //   291: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   294: iconst_1
    //   295: istore #15
    //   297: aload #7
    //   299: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   302: aconst_null
    //   303: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   306: iload #15
    //   308: aload #7
    //   310: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   315: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   318: aload_0
    //   319: dload_1
    //   320: dload_3
    //   321: dload #5
    //   323: aload #7
    //   325: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   328: goto -> 1568
    //   331: aload #7
    //   333: instanceof net/minecraft/world/entity/player/Player
    //   336: ifeq -> 368
    //   339: aload #7
    //   341: checkcast net/minecraft/world/entity/player/Player
    //   344: astore #15
    //   346: aload #15
    //   348: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   351: invokevirtual m_5776_ : ()Z
    //   354: ifne -> 368
    //   357: aload #15
    //   359: ldc ''
    //   361: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   364: iconst_1
    //   365: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   368: aload #7
    //   370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   373: ldc 'skill'
    //   375: dconst_0
    //   376: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   379: goto -> 1568
    //   382: dload #11
    //   384: ldc2_w -100.0
    //   387: dcmpl
    //   388: iflt -> 485
    //   391: dload #9
    //   393: dconst_0
    //   394: dcmpl
    //   395: iflt -> 485
    //   398: dload #9
    //   400: ldc2_w 2.0
    //   403: dcmpg
    //   404: ifgt -> 485
    //   407: dload #11
    //   409: dconst_0
    //   410: dcmpg
    //   411: iflt -> 423
    //   414: dload #11
    //   416: ldc2_w 100.0
    //   419: dcmpl
    //   420: iflt -> 1568
    //   423: dload #9
    //   425: dconst_0
    //   426: dcmpl
    //   427: ifne -> 443
    //   430: aload_0
    //   431: dload_1
    //   432: dload_3
    //   433: dload #5
    //   435: aload #7
    //   437: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   440: goto -> 1568
    //   443: dload #9
    //   445: dconst_1
    //   446: dcmpl
    //   447: ifne -> 463
    //   450: aload_0
    //   451: dload_1
    //   452: dload_3
    //   453: dload #5
    //   455: aload #7
    //   457: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   460: goto -> 1568
    //   463: dload #9
    //   465: ldc2_w 2.0
    //   468: dcmpl
    //   469: ifne -> 1568
    //   472: aload_0
    //   473: dload_1
    //   474: dload_3
    //   475: dload #5
    //   477: aload #7
    //   479: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   482: goto -> 1568
    //   485: dload #11
    //   487: ldc2_w 500.0
    //   490: dcmpl
    //   491: iflt -> 659
    //   494: dload #11
    //   496: ldc2_w 1000.0
    //   499: dcmpl
    //   500: iflt -> 516
    //   503: aload_0
    //   504: dload_1
    //   505: dload_3
    //   506: dload #5
    //   508: aload #7
    //   510: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   513: goto -> 1568
    //   516: dload #11
    //   518: ldc2_w 900.0
    //   521: dcmpl
    //   522: iflt -> 538
    //   525: aload_0
    //   526: dload_1
    //   527: dload_3
    //   528: dload #5
    //   530: aload #7
    //   532: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   535: goto -> 1568
    //   538: dload #11
    //   540: ldc2_w 800.0
    //   543: dcmpl
    //   544: iflt -> 560
    //   547: aload_0
    //   548: dload_1
    //   549: dload_3
    //   550: dload #5
    //   552: aload #7
    //   554: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   557: goto -> 1568
    //   560: dload #11
    //   562: ldc2_w 700.0
    //   565: dcmpl
    //   566: iflt -> 582
    //   569: aload_0
    //   570: dload_1
    //   571: dload_3
    //   572: dload #5
    //   574: aload #7
    //   576: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   579: goto -> 1568
    //   582: dload #11
    //   584: ldc2_w 600.0
    //   587: dcmpl
    //   588: iflt -> 604
    //   591: aload_0
    //   592: dload_1
    //   593: dload_3
    //   594: dload #5
    //   596: aload #7
    //   598: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   601: goto -> 1568
    //   604: dload #11
    //   606: ldc2_w 500.0
    //   609: dcmpl
    //   610: iflt -> 626
    //   613: aload_0
    //   614: dload_1
    //   615: dload_3
    //   616: dload #5
    //   618: aload #7
    //   620: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   623: goto -> 1568
    //   626: aload #7
    //   628: instanceof net/minecraft/world/entity/LivingEntity
    //   631: ifeq -> 656
    //   634: aload #7
    //   636: checkcast net/minecraft/world/entity/LivingEntity
    //   639: astore #15
    //   641: aload #15
    //   643: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   646: invokevirtual get : ()Ljava/lang/Object;
    //   649: checkcast net/minecraft/world/effect/MobEffect
    //   652: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   655: pop
    //   656: goto -> 1568
    //   659: dload #11
    //   661: ldc2_w 400.0
    //   664: dcmpl
    //   665: iflt -> 681
    //   668: aload_0
    //   669: dload_1
    //   670: dload_3
    //   671: dload #5
    //   673: aload #7
    //   675: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   678: goto -> 1568
    //   681: dload #11
    //   683: ldc2_w 300.0
    //   686: dcmpl
    //   687: iflt -> 703
    //   690: aload_0
    //   691: dload_1
    //   692: dload_3
    //   693: dload #5
    //   695: aload #7
    //   697: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   700: goto -> 1568
    //   703: dload #11
    //   705: ldc2_w 200.0
    //   708: dcmpl
    //   709: iflt -> 725
    //   712: aload_0
    //   713: dload_1
    //   714: dload_3
    //   715: dload #5
    //   717: aload #7
    //   719: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   722: goto -> 1568
    //   725: dload #11
    //   727: ldc2_w 100.0
    //   730: dcmpl
    //   731: iflt -> 747
    //   734: aload_0
    //   735: dload_1
    //   736: dload_3
    //   737: dload #5
    //   739: aload #7
    //   741: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   744: goto -> 1568
    //   747: dload #11
    //   749: ldc2_w -100.0
    //   752: dcmpl
    //   753: iflt -> 769
    //   756: aload_0
    //   757: dload_1
    //   758: dload_3
    //   759: dload #5
    //   761: aload #7
    //   763: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   766: goto -> 1568
    //   769: dload #11
    //   771: ldc2_w -999.0
    //   774: dcmpg
    //   775: ifgt -> 1505
    //   778: dload #11
    //   780: ldc2_w -999.0
    //   783: dcmpl
    //   784: ifne -> 1223
    //   787: aload #7
    //   789: instanceof net/minecraft/world/entity/player/Player
    //   792: ifeq -> 824
    //   795: aload #7
    //   797: checkcast net/minecraft/world/entity/player/Player
    //   800: astore #15
    //   802: aload #15
    //   804: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   807: invokevirtual m_5776_ : ()Z
    //   810: ifne -> 824
    //   813: aload #15
    //   815: ldc '§k12345678901234567890123456789012345678901234567890123'
    //   817: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   820: iconst_0
    //   821: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   824: aload #7
    //   826: astore #15
    //   828: aload #15
    //   830: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   833: invokevirtual m_5776_ : ()Z
    //   836: ifne -> 938
    //   839: aload #15
    //   841: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   844: ifnull -> 938
    //   847: aload #15
    //   849: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   852: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   855: new net/minecraft/commands/CommandSourceStack
    //   858: dup
    //   859: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   862: aload #15
    //   864: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   867: aload #15
    //   869: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   872: aload #15
    //   874: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   877: instanceof net/minecraft/server/level/ServerLevel
    //   880: ifeq -> 894
    //   883: aload #15
    //   885: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   888: checkcast net/minecraft/server/level/ServerLevel
    //   891: goto -> 895
    //   894: aconst_null
    //   895: iconst_4
    //   896: aload #15
    //   898: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   901: invokeinterface getString : ()Ljava/lang/String;
    //   906: aload #15
    //   908: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   911: aload #15
    //   913: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   916: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   919: aload #15
    //   921: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   924: aload #7
    //   926: invokevirtual m_20206_ : ()F
    //   929: <illegal opcode> makeConcatWithConstants : (F)Ljava/lang/String;
    //   934: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   937: pop
    //   938: aload #7
    //   940: instanceof net/minecraft/world/entity/LivingEntity
    //   943: ifeq -> 964
    //   946: aload #7
    //   948: checkcast net/minecraft/world/entity/LivingEntity
    //   951: astore #15
    //   953: aload #15
    //   955: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   958: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   961: goto -> 967
    //   964: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   967: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   970: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   973: invokevirtual get : ()Ljava/lang/Object;
    //   976: if_acmpne -> 1223
    //   979: aload #7
    //   981: instanceof net/minecraft/world/entity/LivingEntity
    //   984: ifeq -> 1005
    //   987: aload #7
    //   989: checkcast net/minecraft/world/entity/LivingEntity
    //   992: astore #16
    //   994: aload #16
    //   996: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   999: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   1002: goto -> 1008
    //   1005: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1008: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   1011: ldc_w 'domain2'
    //   1014: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1017: ldc2_w 100.0
    //   1020: dcmpl
    //   1021: iflt -> 1223
    //   1024: aload #7
    //   1026: instanceof net/minecraft/world/entity/player/Player
    //   1029: ifeq -> 1192
    //   1032: aload #7
    //   1034: instanceof net/minecraft/server/level/ServerPlayer
    //   1037: ifeq -> 1109
    //   1040: aload #7
    //   1042: checkcast net/minecraft/server/level/ServerPlayer
    //   1045: astore #17
    //   1047: aload #17
    //   1049: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1052: instanceof net/minecraft/server/level/ServerLevel
    //   1055: ifeq -> 1109
    //   1058: aload #17
    //   1060: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1063: aload #17
    //   1065: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1068: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1071: new net/minecraft/resources/ResourceLocation
    //   1074: dup
    //   1075: ldc_w 'jujutsucraft:skill_mahoraga'
    //   1078: invokespecial <init> : (Ljava/lang/String;)V
    //   1081: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1084: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1087: invokevirtual m_8193_ : ()Z
    //   1090: ifeq -> 1109
    //   1093: aload #7
    //   1095: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1098: ldc_w 'TenShadowsTechnique14'
    //   1101: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1104: dconst_0
    //   1105: dcmpl
    //   1106: ifge -> 1125
    //   1109: aload #7
    //   1111: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1114: ldc_w 'TenShadowsTechnique14'
    //   1117: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1120: dconst_0
    //   1121: dcmpl
    //   1122: ifle -> 1223
    //   1125: aload #7
    //   1127: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1130: aconst_null
    //   1131: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1134: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1137: dup
    //   1138: invokespecial <init> : ()V
    //   1141: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1144: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1147: getfield PlayerCurseTechnique : D
    //   1150: ldc2_w 6.0
    //   1153: dcmpl
    //   1154: ifeq -> 1208
    //   1157: aload #7
    //   1159: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1162: aconst_null
    //   1163: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1166: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1169: dup
    //   1170: invokespecial <init> : ()V
    //   1173: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1176: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1179: getfield PlayerCurseTechnique2 : D
    //   1182: ldc2_w 6.0
    //   1185: dcmpl
    //   1186: ifne -> 1223
    //   1189: goto -> 1208
    //   1192: aload #7
    //   1194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1197: ldc_w 'TenShadowsTechnique14'
    //   1200: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1203: dconst_0
    //   1204: dcmpl
    //   1205: ifle -> 1223
    //   1208: aload #7
    //   1210: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   1213: aload_0
    //   1214: dload_1
    //   1215: dload_3
    //   1216: dload #5
    //   1218: aload #7
    //   1220: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1223: aload #7
    //   1225: instanceof net/minecraft/world/entity/LivingEntity
    //   1228: ifeq -> 1275
    //   1231: aload #7
    //   1233: checkcast net/minecraft/world/entity/LivingEntity
    //   1236: astore #15
    //   1238: aload #15
    //   1240: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1243: invokevirtual m_5776_ : ()Z
    //   1246: ifne -> 1275
    //   1249: aload #15
    //   1251: new net/minecraft/world/effect/MobEffectInstance
    //   1254: dup
    //   1255: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1258: invokevirtual get : ()Ljava/lang/Object;
    //   1261: checkcast net/minecraft/world/effect/MobEffect
    //   1264: iconst_5
    //   1265: iconst_0
    //   1266: iconst_0
    //   1267: iconst_0
    //   1268: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1271: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1274: pop
    //   1275: aload #7
    //   1277: instanceof net/minecraft/world/entity/LivingEntity
    //   1280: ifeq -> 1327
    //   1283: aload #7
    //   1285: checkcast net/minecraft/world/entity/LivingEntity
    //   1288: astore #15
    //   1290: aload #15
    //   1292: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1295: invokevirtual m_5776_ : ()Z
    //   1298: ifne -> 1327
    //   1301: aload #15
    //   1303: new net/minecraft/world/effect/MobEffectInstance
    //   1306: dup
    //   1307: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1310: invokevirtual get : ()Ljava/lang/Object;
    //   1313: checkcast net/minecraft/world/effect/MobEffect
    //   1316: iconst_5
    //   1317: iconst_1
    //   1318: iconst_0
    //   1319: iconst_0
    //   1320: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1323: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1326: pop
    //   1327: new java/util/concurrent/atomic/AtomicReference
    //   1330: dup
    //   1331: invokespecial <init> : ()V
    //   1334: astore #15
    //   1336: aload #7
    //   1338: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   1341: aconst_null
    //   1342: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1345: aload #15
    //   1347: dup
    //   1348: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1351: pop
    //   1352: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1357: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1360: aload #15
    //   1362: invokevirtual get : ()Ljava/lang/Object;
    //   1365: ifnull -> 1476
    //   1368: iconst_0
    //   1369: istore #16
    //   1371: iload #16
    //   1373: aload #15
    //   1375: invokevirtual get : ()Ljava/lang/Object;
    //   1378: checkcast net/minecraftforge/items/IItemHandler
    //   1381: invokeinterface getSlots : ()I
    //   1386: if_icmpge -> 1476
    //   1389: aload #15
    //   1391: invokevirtual get : ()Ljava/lang/Object;
    //   1394: checkcast net/minecraftforge/items/IItemHandler
    //   1397: iload #16
    //   1399: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   1404: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1407: astore #17
    //   1409: aload #7
    //   1411: instanceof net/minecraft/world/entity/player/Player
    //   1414: ifeq -> 1440
    //   1417: aload #7
    //   1419: checkcast net/minecraft/world/entity/player/Player
    //   1422: astore #18
    //   1424: aload #18
    //   1426: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   1429: aload #17
    //   1431: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1434: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   1437: ifne -> 1470
    //   1440: aload #7
    //   1442: instanceof net/minecraft/world/entity/player/Player
    //   1445: ifeq -> 1470
    //   1448: aload #7
    //   1450: checkcast net/minecraft/world/entity/player/Player
    //   1453: astore #19
    //   1455: aload #19
    //   1457: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   1460: aload #17
    //   1462: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1465: bipush #20
    //   1467: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   1470: iinc #16, 1
    //   1473: goto -> 1371
    //   1476: aload #7
    //   1478: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1481: ldc_w 'cnt_x'
    //   1484: aload #7
    //   1486: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1489: ldc_w 'cnt_x'
    //   1492: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1495: dconst_0
    //   1496: invokestatic min : (DD)D
    //   1499: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1502: goto -> 1568
    //   1505: aload #7
    //   1507: instanceof net/minecraft/world/entity/LivingEntity
    //   1510: ifeq -> 1535
    //   1513: aload #7
    //   1515: checkcast net/minecraft/world/entity/LivingEntity
    //   1518: astore #15
    //   1520: aload #15
    //   1522: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1525: invokevirtual get : ()Ljava/lang/Object;
    //   1528: checkcast net/minecraft/world/effect/MobEffect
    //   1531: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1534: pop
    //   1535: goto -> 1568
    //   1538: aload #7
    //   1540: instanceof net/minecraft/world/entity/LivingEntity
    //   1543: ifeq -> 1568
    //   1546: aload #7
    //   1548: checkcast net/minecraft/world/entity/LivingEntity
    //   1551: astore #15
    //   1553: aload #15
    //   1555: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1558: invokevirtual get : ()Ljava/lang/Object;
    //   1561: checkcast net/minecraft/world/effect/MobEffect
    //   1564: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1567: pop
    //   1568: aload #7
    //   1570: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1573: ldc_w 'betrayal'
    //   1576: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1579: ifeq -> 1623
    //   1582: aload #7
    //   1584: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1587: ldc 'PRESS_Z'
    //   1589: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1592: ifeq -> 1623
    //   1595: aload #7
    //   1597: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1600: ldc_w 'Damage'
    //   1603: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1606: dconst_0
    //   1607: dcmpl
    //   1608: ifne -> 1623
    //   1611: aload #7
    //   1613: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1616: ldc_w 'betrayal'
    //   1619: iconst_0
    //   1620: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1623: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #28	-> 0
    //   #29	-> 5
    //   #30	-> 6
    //   #31	-> 10
    //   #32	-> 13
    //   #33	-> 16
    //   #34	-> 19
    //   #35	-> 27
    //   #36	-> 43
    //   #37	-> 50
    //   #38	-> 58
    //   #39	-> 67
    //   #40	-> 89
    //   #41	-> 102
    //   #42	-> 126
    //   #43	-> 136
    //   #44	-> 147
    //   #43	-> 156
    //   #46	-> 162
    //   #47	-> 188
    //   #48	-> 199
    //   #49	-> 216
    //   #50	-> 242
    //   #51	-> 253
    //   #52	-> 268
    //   #53	-> 283
    //   #55	-> 294
    //   #56	-> 297
    //   #61	-> 318
    //   #64	-> 331
    //   #65	-> 357
    //   #66	-> 368
    //   #68	-> 382
    //   #69	-> 407
    //   #70	-> 423
    //   #71	-> 430
    //   #72	-> 443
    //   #73	-> 450
    //   #74	-> 463
    //   #75	-> 472
    //   #79	-> 485
    //   #80	-> 494
    //   #81	-> 503
    //   #82	-> 516
    //   #83	-> 525
    //   #84	-> 538
    //   #85	-> 547
    //   #86	-> 560
    //   #87	-> 569
    //   #88	-> 582
    //   #89	-> 591
    //   #90	-> 604
    //   #91	-> 613
    //   #93	-> 626
    //   #94	-> 641
    //   #97	-> 659
    //   #98	-> 668
    //   #99	-> 681
    //   #100	-> 690
    //   #101	-> 703
    //   #102	-> 712
    //   #103	-> 725
    //   #104	-> 734
    //   #105	-> 747
    //   #106	-> 756
    //   #108	-> 769
    //   #109	-> 778
    //   #110	-> 787
    //   #111	-> 813
    //   #113	-> 824
    //   #114	-> 828
    //   #115	-> 847
    //   #116	-> 872
    //   #117	-> 926
    //   #115	-> 934
    //   #120	-> 938
    //   #121	-> 979
    //   #122	-> 1040
    //   #123	-> 1060
    //   #124	-> 1095
    //   #125	-> 1131
    //   #126	-> 1163
    //   #127	-> 1194
    //   #128	-> 1208
    //   #129	-> 1213
    //   #133	-> 1223
    //   #134	-> 1249
    //   #135	-> 1275
    //   #136	-> 1301
    //   #138	-> 1327
    //   #139	-> 1336
    //   #140	-> 1360
    //   #141	-> 1368
    //   #142	-> 1389
    //   #143	-> 1409
    //   #144	-> 1440
    //   #145	-> 1455
    //   #141	-> 1470
    //   #150	-> 1476
    //   #152	-> 1505
    //   #153	-> 1520
    //   #159	-> 1538
    //   #160	-> 1553
    //   #162	-> 1568
    //   #163	-> 1582
    //   #164	-> 1595
    //   #165	-> 1611
    //   #170	-> 1623
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   139	23	15	index0	I
    //   177	22	15	_player	Lnet/minecraft/world/entity/player/Player;
    //   231	22	15	_player	Lnet/minecraft/world/entity/player/Player;
    //   268	15	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   297	21	15	_setval	Z
    //   346	22	15	_player	Lnet/minecraft/world/entity/player/Player;
    //   641	15	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   802	22	15	_player	Lnet/minecraft/world/entity/player/Player;
    //   828	110	15	_ent	Lnet/minecraft/world/entity/Entity;
    //   953	11	15	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   994	11	16	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   1047	62	17	_plr23	Lnet/minecraft/server/level/ServerPlayer;
    //   1238	37	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1290	37	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1424	16	18	_plrCldCheck30	Lnet/minecraft/world/entity/player/Player;
    //   1455	15	19	_player	Lnet/minecraft/world/entity/player/Player;
    //   1409	61	17	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   1371	105	16	_idx	I
    //   1336	140	15	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   1520	15	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1553	15	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1624	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1624	1	x	D
    //   0	1624	3	y	D
    //   0	1624	5	z	D
    //   0	1624	7	entity	Lnet/minecraft/world/entity/Entity;
    //   10	1614	8	STR1	Ljava/lang/String;
    //   13	1611	9	num1	D
    //   16	1608	11	skill	D
    //   19	1605	13	power	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1336	140	15	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueOnPotionActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */