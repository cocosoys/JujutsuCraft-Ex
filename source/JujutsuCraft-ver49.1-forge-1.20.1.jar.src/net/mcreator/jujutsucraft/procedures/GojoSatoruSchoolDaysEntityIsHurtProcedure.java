package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class GojoSatoruSchoolDaysEntityIsHurtProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: aload #7
    //   14: instanceof net/minecraft/world/entity/LivingEntity
    //   17: ifeq -> 35
    //   20: aload #7
    //   22: checkcast net/minecraft/world/entity/LivingEntity
    //   25: astore #12
    //   27: aload #12
    //   29: invokevirtual m_21223_ : ()F
    //   32: goto -> 37
    //   35: ldc -1.0
    //   37: f2d
    //   38: aload #7
    //   40: instanceof net/minecraft/world/entity/LivingEntity
    //   43: ifeq -> 61
    //   46: aload #7
    //   48: checkcast net/minecraft/world/entity/LivingEntity
    //   51: astore #13
    //   53: aload #13
    //   55: invokevirtual m_21233_ : ()F
    //   58: goto -> 63
    //   61: ldc -1.0
    //   63: f2d
    //   64: ldc2_w 0.75
    //   67: dmul
    //   68: dcmpg
    //   69: ifgt -> 1258
    //   72: aload #7
    //   74: instanceof net/minecraft/world/entity/LivingEntity
    //   77: ifeq -> 98
    //   80: aload #7
    //   82: checkcast net/minecraft/world/entity/LivingEntity
    //   85: astore #14
    //   87: aload #14
    //   89: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   92: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   95: goto -> 101
    //   98: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   101: new net/minecraft/resources/ResourceLocation
    //   104: dup
    //   105: ldc 'forge:blindfold'
    //   107: invokespecial <init> : (Ljava/lang/String;)V
    //   110: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   113: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
    //   116: ifeq -> 305
    //   119: aload_0
    //   120: invokeinterface m_6106_ : ()Lnet/minecraft/world/level/storage/LevelData;
    //   125: invokeinterface m_5470_ : ()Lnet/minecraft/world/level/GameRules;
    //   130: getstatic net/minecraft/world/level/GameRules.f_46135_ : Lnet/minecraft/world/level/GameRules$Key;
    //   133: invokevirtual m_46207_ : (Lnet/minecraft/world/level/GameRules$Key;)Z
    //   136: ifeq -> 233
    //   139: aload_0
    //   140: instanceof net/minecraft/server/level/ServerLevel
    //   143: ifeq -> 233
    //   146: aload_0
    //   147: checkcast net/minecraft/server/level/ServerLevel
    //   150: astore #15
    //   152: new net/minecraft/world/entity/item/ItemEntity
    //   155: dup
    //   156: aload #15
    //   158: aload #7
    //   160: invokevirtual m_20185_ : ()D
    //   163: aload #7
    //   165: invokevirtual m_20186_ : ()D
    //   168: aload #7
    //   170: invokevirtual m_20206_ : ()F
    //   173: f2d
    //   174: ldc2_w 0.9
    //   177: dmul
    //   178: dadd
    //   179: aload #7
    //   181: invokevirtual m_20189_ : ()D
    //   184: aload #7
    //   186: instanceof net/minecraft/world/entity/LivingEntity
    //   189: ifeq -> 210
    //   192: aload #7
    //   194: checkcast net/minecraft/world/entity/LivingEntity
    //   197: astore #17
    //   199: aload #17
    //   201: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   204: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   207: goto -> 213
    //   210: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   213: invokespecial <init> : (Lnet/minecraft/world/level/Level;DDDLnet/minecraft/world/item/ItemStack;)V
    //   216: astore #16
    //   218: aload #16
    //   220: bipush #10
    //   222: invokevirtual m_32010_ : (I)V
    //   225: aload #15
    //   227: aload #16
    //   229: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   232: pop
    //   233: aload #7
    //   235: astore #15
    //   237: aload #15
    //   239: instanceof net/minecraft/world/entity/player/Player
    //   242: ifeq -> 279
    //   245: aload #15
    //   247: checkcast net/minecraft/world/entity/player/Player
    //   250: astore #16
    //   252: aload #16
    //   254: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   257: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   260: iconst_3
    //   261: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   264: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   267: pop
    //   268: aload #16
    //   270: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   273: invokevirtual m_6596_ : ()V
    //   276: goto -> 305
    //   279: aload #15
    //   281: instanceof net/minecraft/world/entity/LivingEntity
    //   284: ifeq -> 305
    //   287: aload #15
    //   289: checkcast net/minecraft/world/entity/LivingEntity
    //   292: astore #17
    //   294: aload #17
    //   296: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   299: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   302: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   305: aload #7
    //   307: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   310: ifeq -> 1258
    //   313: aload #7
    //   315: invokevirtual m_6084_ : ()Z
    //   318: ifeq -> 1258
    //   321: aload #7
    //   323: instanceof net/minecraft/world/entity/LivingEntity
    //   326: ifeq -> 344
    //   329: aload #7
    //   331: checkcast net/minecraft/world/entity/LivingEntity
    //   334: astore #14
    //   336: aload #14
    //   338: invokevirtual m_21223_ : ()F
    //   341: goto -> 346
    //   344: ldc -1.0
    //   346: f2d
    //   347: aload #7
    //   349: instanceof net/minecraft/world/entity/LivingEntity
    //   352: ifeq -> 370
    //   355: aload #7
    //   357: checkcast net/minecraft/world/entity/LivingEntity
    //   360: astore #15
    //   362: aload #15
    //   364: invokevirtual m_21233_ : ()F
    //   367: goto -> 372
    //   370: ldc -1.0
    //   372: f2d
    //   373: ldc2_w 0.25
    //   376: dmul
    //   377: dcmpg
    //   378: ifgt -> 1258
    //   381: aload #7
    //   383: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   386: ldc 'skill'
    //   388: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   391: dconst_0
    //   392: dcmpl
    //   393: ifle -> 1258
    //   396: aload #7
    //   398: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   401: ifeq -> 431
    //   404: aload #7
    //   406: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   409: astore #16
    //   411: aload #16
    //   413: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   416: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_awaking : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   419: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   422: checkcast java/lang/Boolean
    //   425: invokevirtual booleanValue : ()Z
    //   428: ifne -> 1258
    //   431: aload #7
    //   433: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   436: ifeq -> 461
    //   439: aload #7
    //   441: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   444: astore #17
    //   446: aload #17
    //   448: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   451: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_awaking : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   454: iconst_1
    //   455: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   458: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   461: aload #7
    //   463: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   466: ifeq -> 491
    //   469: aload #7
    //   471: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   474: astore #17
    //   476: aload #17
    //   478: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   481: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_dying : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   484: iconst_1
    //   485: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   488: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   491: aload #7
    //   493: astore #17
    //   495: aload #17
    //   497: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   500: invokevirtual m_5776_ : ()Z
    //   503: ifne -> 597
    //   506: aload #17
    //   508: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   511: ifnull -> 597
    //   514: aload #17
    //   516: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   519: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   522: new net/minecraft/commands/CommandSourceStack
    //   525: dup
    //   526: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   529: aload #17
    //   531: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   534: aload #17
    //   536: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   539: aload #17
    //   541: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   544: instanceof net/minecraft/server/level/ServerLevel
    //   547: ifeq -> 561
    //   550: aload #17
    //   552: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   555: checkcast net/minecraft/server/level/ServerLevel
    //   558: goto -> 562
    //   561: aconst_null
    //   562: iconst_4
    //   563: aload #17
    //   565: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   568: invokeinterface getString : ()Ljava/lang/String;
    //   573: aload #17
    //   575: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   578: aload #17
    //   580: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   583: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   586: aload #17
    //   588: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   591: ldc 'data merge entity @s {Invulnerable:1b}'
    //   593: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   596: pop
    //   597: aload #7
    //   599: instanceof net/minecraft/world/entity/LivingEntity
    //   602: ifeq -> 627
    //   605: aload #7
    //   607: checkcast net/minecraft/world/entity/LivingEntity
    //   610: astore #17
    //   612: aload #17
    //   614: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   617: invokevirtual get : ()Ljava/lang/Object;
    //   620: checkcast net/minecraft/world/effect/MobEffect
    //   623: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   626: pop
    //   627: aload #7
    //   629: instanceof net/minecraft/world/entity/LivingEntity
    //   632: ifeq -> 657
    //   635: aload #7
    //   637: checkcast net/minecraft/world/entity/LivingEntity
    //   640: astore #17
    //   642: aload #17
    //   644: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   647: invokevirtual get : ()Ljava/lang/Object;
    //   650: checkcast net/minecraft/world/effect/MobEffect
    //   653: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   656: pop
    //   657: aload #7
    //   659: instanceof net/minecraft/world/entity/LivingEntity
    //   662: ifeq -> 687
    //   665: aload #7
    //   667: checkcast net/minecraft/world/entity/LivingEntity
    //   670: astore #17
    //   672: aload #17
    //   674: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   677: invokevirtual get : ()Ljava/lang/Object;
    //   680: checkcast net/minecraft/world/effect/MobEffect
    //   683: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   686: pop
    //   687: aload #7
    //   689: instanceof net/minecraft/world/entity/LivingEntity
    //   692: ifeq -> 717
    //   695: aload #7
    //   697: checkcast net/minecraft/world/entity/LivingEntity
    //   700: astore #17
    //   702: aload #17
    //   704: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   707: invokevirtual get : ()Ljava/lang/Object;
    //   710: checkcast net/minecraft/world/effect/MobEffect
    //   713: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   716: pop
    //   717: aload #7
    //   719: instanceof net/minecraft/world/entity/LivingEntity
    //   722: ifeq -> 747
    //   725: aload #7
    //   727: checkcast net/minecraft/world/entity/LivingEntity
    //   730: astore #17
    //   732: aload #17
    //   734: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   737: invokevirtual get : ()Ljava/lang/Object;
    //   740: checkcast net/minecraft/world/effect/MobEffect
    //   743: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   746: pop
    //   747: aload #7
    //   749: instanceof net/minecraft/world/entity/LivingEntity
    //   752: ifeq -> 777
    //   755: aload #7
    //   757: checkcast net/minecraft/world/entity/LivingEntity
    //   760: astore #17
    //   762: aload #17
    //   764: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   767: invokevirtual get : ()Ljava/lang/Object;
    //   770: checkcast net/minecraft/world/effect/MobEffect
    //   773: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   776: pop
    //   777: aload #7
    //   779: instanceof net/minecraft/world/entity/LivingEntity
    //   782: ifeq -> 807
    //   785: aload #7
    //   787: checkcast net/minecraft/world/entity/LivingEntity
    //   790: astore #17
    //   792: aload #17
    //   794: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   797: invokevirtual get : ()Ljava/lang/Object;
    //   800: checkcast net/minecraft/world/effect/MobEffect
    //   803: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   806: pop
    //   807: aload #7
    //   809: astore #17
    //   811: aload #17
    //   813: instanceof net/minecraft/world/entity/player/Player
    //   816: ifeq -> 853
    //   819: aload #17
    //   821: checkcast net/minecraft/world/entity/player/Player
    //   824: astore #18
    //   826: aload #18
    //   828: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   831: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   834: iconst_3
    //   835: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   838: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   841: pop
    //   842: aload #18
    //   844: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   847: invokevirtual m_6596_ : ()V
    //   850: goto -> 879
    //   853: aload #17
    //   855: instanceof net/minecraft/world/entity/LivingEntity
    //   858: ifeq -> 879
    //   861: aload #17
    //   863: checkcast net/minecraft/world/entity/LivingEntity
    //   866: astore #19
    //   868: aload #19
    //   870: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   873: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   876: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   879: aload #7
    //   881: astore #17
    //   883: aload #17
    //   885: instanceof net/minecraft/world/entity/player/Player
    //   888: ifeq -> 925
    //   891: aload #17
    //   893: checkcast net/minecraft/world/entity/player/Player
    //   896: astore #18
    //   898: aload #18
    //   900: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   903: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   906: iconst_2
    //   907: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   910: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   913: pop
    //   914: aload #18
    //   916: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   919: invokevirtual m_6596_ : ()V
    //   922: goto -> 951
    //   925: aload #17
    //   927: instanceof net/minecraft/world/entity/LivingEntity
    //   930: ifeq -> 951
    //   933: aload #17
    //   935: checkcast net/minecraft/world/entity/LivingEntity
    //   938: astore #19
    //   940: aload #19
    //   942: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   945: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   948: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   951: aload #7
    //   953: astore #17
    //   955: aload #17
    //   957: instanceof net/minecraft/world/entity/player/Player
    //   960: ifeq -> 997
    //   963: aload #17
    //   965: checkcast net/minecraft/world/entity/player/Player
    //   968: astore #18
    //   970: aload #18
    //   972: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   975: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   978: iconst_1
    //   979: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   982: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   985: pop
    //   986: aload #18
    //   988: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   991: invokevirtual m_6596_ : ()V
    //   994: goto -> 1023
    //   997: aload #17
    //   999: instanceof net/minecraft/world/entity/LivingEntity
    //   1002: ifeq -> 1023
    //   1005: aload #17
    //   1007: checkcast net/minecraft/world/entity/LivingEntity
    //   1010: astore #19
    //   1012: aload #19
    //   1014: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
    //   1017: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1020: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   1023: aload #7
    //   1025: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   1028: ifeq -> 1046
    //   1031: aload #7
    //   1033: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   1036: astore #17
    //   1038: aload #17
    //   1040: ldc_w 'gojo_satoru_school'
    //   1043: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1046: aload #7
    //   1048: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   1051: ifeq -> 1062
    //   1054: aload #7
    //   1056: ldc_w 'death'
    //   1059: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   1062: aload_0
    //   1063: instanceof net/minecraft/world/level/Level
    //   1066: ifeq -> 1161
    //   1069: aload_0
    //   1070: checkcast net/minecraft/world/level/Level
    //   1073: astore #17
    //   1075: aload #17
    //   1077: invokevirtual m_5776_ : ()Z
    //   1080: ifne -> 1125
    //   1083: aload #17
    //   1085: aconst_null
    //   1086: dload_1
    //   1087: dload_3
    //   1088: dload #5
    //   1090: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1093: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1096: new net/minecraft/resources/ResourceLocation
    //   1099: dup
    //   1100: ldc_w 'jujutsucraft:crush'
    //   1103: invokespecial <init> : (Ljava/lang/String;)V
    //   1106: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1111: checkcast net/minecraft/sounds/SoundEvent
    //   1114: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1117: fconst_1
    //   1118: fconst_1
    //   1119: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1122: goto -> 1161
    //   1125: aload #17
    //   1127: dload_1
    //   1128: dload_3
    //   1129: dload #5
    //   1131: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1134: new net/minecraft/resources/ResourceLocation
    //   1137: dup
    //   1138: ldc_w 'jujutsucraft:crush'
    //   1141: invokespecial <init> : (Ljava/lang/String;)V
    //   1144: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1149: checkcast net/minecraft/sounds/SoundEvent
    //   1152: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1155: fconst_1
    //   1156: fconst_1
    //   1157: iconst_0
    //   1158: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1161: aload_0
    //   1162: instanceof net/minecraft/server/level/ServerLevel
    //   1165: ifeq -> 1258
    //   1168: aload_0
    //   1169: checkcast net/minecraft/server/level/ServerLevel
    //   1172: astore #17
    //   1174: aload #17
    //   1176: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED : Lnet/minecraftforge/registries/RegistryObject;
    //   1179: invokevirtual get : ()Ljava/lang/Object;
    //   1182: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1185: aload #7
    //   1187: invokevirtual m_20185_ : ()D
    //   1190: aload #7
    //   1192: invokevirtual m_20186_ : ()D
    //   1195: aload #7
    //   1197: invokevirtual m_20206_ : ()F
    //   1200: f2d
    //   1201: ldc2_w 0.5
    //   1204: dmul
    //   1205: dadd
    //   1206: aload #7
    //   1208: invokevirtual m_20189_ : ()D
    //   1211: ldc2_w 25.0
    //   1214: aload #7
    //   1216: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1219: dmul
    //   1220: d2i
    //   1221: aload #7
    //   1223: invokevirtual m_20205_ : ()F
    //   1226: f2d
    //   1227: ldc2_w 0.25
    //   1230: dmul
    //   1231: aload #7
    //   1233: invokevirtual m_20206_ : ()F
    //   1236: f2d
    //   1237: ldc2_w 0.25
    //   1240: dmul
    //   1241: aload #7
    //   1243: invokevirtual m_20205_ : ()F
    //   1246: f2d
    //   1247: ldc2_w 0.25
    //   1250: dmul
    //   1251: ldc2_w 0.5
    //   1254: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1257: pop
    //   1258: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #29	-> 0
    //   #30	-> 5
    //   #31	-> 6
    //   #32	-> 9
    //   #33	-> 12
    //   #34	-> 72
    //   #35	-> 119
    //   #36	-> 139
    //   #37	-> 152
    //   #38	-> 184
    //   #39	-> 218
    //   #40	-> 225
    //   #44	-> 233
    //   #45	-> 237
    //   #46	-> 252
    //   #47	-> 268
    //   #48	-> 279
    //   #49	-> 294
    //   #53	-> 305
    //   #54	-> 313
    //   #55	-> 321
    //   #56	-> 381
    //   #57	-> 396
    //   #58	-> 431
    //   #59	-> 446
    //   #60	-> 461
    //   #61	-> 476
    //   #63	-> 491
    //   #64	-> 495
    //   #65	-> 514
    //   #66	-> 539
    //   #65	-> 593
    //   #69	-> 597
    //   #70	-> 612
    //   #71	-> 627
    //   #72	-> 642
    //   #73	-> 657
    //   #74	-> 672
    //   #75	-> 687
    //   #76	-> 702
    //   #77	-> 717
    //   #78	-> 732
    //   #79	-> 747
    //   #80	-> 762
    //   #81	-> 777
    //   #82	-> 792
    //   #84	-> 807
    //   #85	-> 811
    //   #86	-> 826
    //   #87	-> 842
    //   #88	-> 853
    //   #89	-> 868
    //   #93	-> 879
    //   #94	-> 883
    //   #95	-> 898
    //   #96	-> 914
    //   #97	-> 925
    //   #98	-> 940
    //   #102	-> 951
    //   #103	-> 955
    //   #104	-> 970
    //   #105	-> 986
    //   #106	-> 997
    //   #107	-> 1012
    //   #110	-> 1023
    //   #111	-> 1038
    //   #112	-> 1046
    //   #113	-> 1054
    //   #115	-> 1062
    //   #116	-> 1075
    //   #117	-> 1083
    //   #119	-> 1125
    //   #122	-> 1161
    //   #123	-> 1174
    //   #124	-> 1216
    //   #123	-> 1254
    //   #131	-> 1258
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   27	8	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   53	8	13	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   87	11	14	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   199	11	17	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   218	15	16	entityToSpawn	Lnet/minecraft/world/entity/item/ItemEntity;
    //   152	81	15	_level	Lnet/minecraft/server/level/ServerLevel;
    //   252	27	16	_player	Lnet/minecraft/world/entity/player/Player;
    //   294	11	17	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   237	68	15	_entity	Lnet/minecraft/world/entity/Entity;
    //   336	8	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   362	8	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   411	20	16	_datEntL18	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
    //   446	15	17	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
    //   476	15	17	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
    //   495	102	17	_ent	Lnet/minecraft/world/entity/Entity;
    //   612	15	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   642	15	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   672	15	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   702	15	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   732	15	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   762	15	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   792	15	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   826	27	18	_player	Lnet/minecraft/world/entity/player/Player;
    //   868	11	19	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   811	68	17	_entity	Lnet/minecraft/world/entity/Entity;
    //   898	27	18	_player	Lnet/minecraft/world/entity/player/Player;
    //   940	11	19	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   883	68	17	_entity	Lnet/minecraft/world/entity/Entity;
    //   970	27	18	_player	Lnet/minecraft/world/entity/player/Player;
    //   1012	11	19	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   955	68	17	_entity	Lnet/minecraft/world/entity/Entity;
    //   1038	8	17	animatable	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
    //   1075	86	17	_level	Lnet/minecraft/world/level/Level;
    //   1174	84	17	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	1259	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1259	1	x	D
    //   0	1259	3	y	D
    //   0	1259	5	z	D
    //   0	1259	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1250	8	CNT6	D
    //   12	1247	10	dis	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GojoSatoruSchoolDaysEntityIsHurtProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */