package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class MalevolentShrineProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: dconst_0
    //   16: dstore #11
    //   18: dconst_0
    //   19: dstore #13
    //   21: dconst_0
    //   22: dstore #15
    //   24: dconst_0
    //   25: dstore #17
    //   27: dconst_0
    //   28: dstore #19
    //   30: dconst_0
    //   31: dstore #21
    //   33: dconst_0
    //   34: dstore #23
    //   36: aconst_null
    //   37: astore #25
    //   39: aconst_null
    //   40: astore #26
    //   42: aload_0
    //   43: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   46: getfield DomainExpansionRadius : D
    //   49: aload #7
    //   51: instanceof net/minecraft/world/entity/LivingEntity
    //   54: ifeq -> 101
    //   57: aload #7
    //   59: checkcast net/minecraft/world/entity/LivingEntity
    //   62: astore #27
    //   64: aload #27
    //   66: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   69: invokevirtual get : ()Ljava/lang/Object;
    //   72: checkcast net/minecraft/world/effect/MobEffect
    //   75: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   78: ifeq -> 101
    //   81: aload #27
    //   83: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   86: invokevirtual get : ()Ljava/lang/Object;
    //   89: checkcast net/minecraft/world/effect/MobEffect
    //   92: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   95: invokevirtual m_19564_ : ()I
    //   98: goto -> 102
    //   101: iconst_0
    //   102: ifle -> 110
    //   105: bipush #6
    //   107: goto -> 111
    //   110: iconst_2
    //   111: i2d
    //   112: dmul
    //   113: dstore #19
    //   115: aload #7
    //   117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   120: ldc 'select'
    //   122: dconst_1
    //   123: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   126: aload_0
    //   127: dload_1
    //   128: dload_3
    //   129: dload #5
    //   131: aload #7
    //   133: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   136: aload #7
    //   138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   141: ldc 'cnt1'
    //   143: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   146: dconst_0
    //   147: dcmpl
    //   148: ifle -> 2292
    //   151: aload #7
    //   153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   156: ldc 'cnt1'
    //   158: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   161: dconst_1
    //   162: dcmpl
    //   163: ifne -> 616
    //   166: aload #7
    //   168: instanceof net/minecraft/world/entity/LivingEntity
    //   171: ifeq -> 190
    //   174: aload #7
    //   176: checkcast net/minecraft/world/entity/LivingEntity
    //   179: astore #27
    //   181: aload #27
    //   183: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   186: iconst_1
    //   187: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   190: new net/minecraft/world/phys/Vec3
    //   193: dup
    //   194: aload #7
    //   196: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   199: ldc 'x_pos_doma'
    //   201: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   204: aload #7
    //   206: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   209: ldc 'y_pos_doma'
    //   211: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   214: aload #7
    //   216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   219: ldc 'z_pos_doma'
    //   221: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   224: invokespecial <init> : (DDD)V
    //   227: astore #27
    //   229: aload_0
    //   230: ldc net/minecraft/world/entity/Entity
    //   232: new net/minecraft/world/phys/AABB
    //   235: dup
    //   236: aload #27
    //   238: aload #27
    //   240: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   243: dload #19
    //   245: ldc2_w 2.0
    //   248: ddiv
    //   249: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   252: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   257: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   262: astore #28
    //   264: aload #28
    //   266: invokeinterface iterator : ()Ljava/util/Iterator;
    //   271: astore #29
    //   273: aload #29
    //   275: invokeinterface hasNext : ()Z
    //   280: ifeq -> 412
    //   283: aload #29
    //   285: invokeinterface next : ()Ljava/lang/Object;
    //   290: checkcast net/minecraft/world/entity/Entity
    //   293: astore #30
    //   295: aload #30
    //   297: instanceof net/minecraft/world/entity/LivingEntity
    //   300: ifeq -> 409
    //   303: aload #30
    //   305: astore #31
    //   307: aload #31
    //   309: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   312: invokevirtual m_5776_ : ()Z
    //   315: ifne -> 409
    //   318: aload #31
    //   320: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   323: ifnull -> 409
    //   326: aload #31
    //   328: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   331: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   334: new net/minecraft/commands/CommandSourceStack
    //   337: dup
    //   338: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   341: aload #31
    //   343: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   346: aload #31
    //   348: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   351: aload #31
    //   353: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   356: instanceof net/minecraft/server/level/ServerLevel
    //   359: ifeq -> 373
    //   362: aload #31
    //   364: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   367: checkcast net/minecraft/server/level/ServerLevel
    //   370: goto -> 374
    //   373: aconst_null
    //   374: iconst_4
    //   375: aload #31
    //   377: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   380: invokeinterface getString : ()Ljava/lang/String;
    //   385: aload #31
    //   387: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   390: aload #31
    //   392: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   395: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   398: aload #31
    //   400: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   403: ldc 'effect give @s blindness 2 0 true'
    //   405: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   408: pop
    //   409: goto -> 273
    //   412: aload_0
    //   413: instanceof net/minecraft/world/level/Level
    //   416: ifeq -> 513
    //   419: aload_0
    //   420: checkcast net/minecraft/world/level/Level
    //   423: astore #27
    //   425: aload #27
    //   427: invokevirtual m_5776_ : ()Z
    //   430: ifne -> 476
    //   433: aload #27
    //   435: aconst_null
    //   436: dload_1
    //   437: dload_3
    //   438: dload #5
    //   440: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   443: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   446: new net/minecraft/resources/ResourceLocation
    //   449: dup
    //   450: ldc 'jujutsucraft:wind_chime'
    //   452: invokespecial <init> : (Ljava/lang/String;)V
    //   455: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   460: checkcast net/minecraft/sounds/SoundEvent
    //   463: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   466: ldc_w 3.0
    //   469: fconst_1
    //   470: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   473: goto -> 513
    //   476: aload #27
    //   478: dload_1
    //   479: dload_3
    //   480: dload #5
    //   482: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   485: new net/minecraft/resources/ResourceLocation
    //   488: dup
    //   489: ldc 'jujutsucraft:wind_chime'
    //   491: invokespecial <init> : (Ljava/lang/String;)V
    //   494: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   499: checkcast net/minecraft/sounds/SoundEvent
    //   502: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   505: ldc_w 3.0
    //   508: fconst_1
    //   509: iconst_0
    //   510: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   513: aload_0
    //   514: instanceof net/minecraft/world/level/Level
    //   517: ifeq -> 616
    //   520: aload_0
    //   521: checkcast net/minecraft/world/level/Level
    //   524: astore #27
    //   526: aload #27
    //   528: invokevirtual m_5776_ : ()Z
    //   531: ifne -> 578
    //   534: aload #27
    //   536: aconst_null
    //   537: dload_1
    //   538: dload_3
    //   539: dload #5
    //   541: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   544: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   547: new net/minecraft/resources/ResourceLocation
    //   550: dup
    //   551: ldc_w 'jujutsucraft:slow_motion_end'
    //   554: invokespecial <init> : (Ljava/lang/String;)V
    //   557: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   562: checkcast net/minecraft/sounds/SoundEvent
    //   565: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   568: ldc_w 3.0
    //   571: fconst_1
    //   572: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   575: goto -> 616
    //   578: aload #27
    //   580: dload_1
    //   581: dload_3
    //   582: dload #5
    //   584: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   587: new net/minecraft/resources/ResourceLocation
    //   590: dup
    //   591: ldc_w 'jujutsucraft:slow_motion_end'
    //   594: invokespecial <init> : (Ljava/lang/String;)V
    //   597: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   602: checkcast net/minecraft/sounds/SoundEvent
    //   605: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   608: ldc_w 3.0
    //   611: fconst_1
    //   612: iconst_0
    //   613: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   616: aload #7
    //   618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   621: ldc 'cnt1'
    //   623: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   626: ldc2_w 33.0
    //   629: dcmpl
    //   630: ifle -> 2292
    //   633: aload #7
    //   635: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   638: ldc 'cnt1'
    //   640: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   643: ldc2_w 34.0
    //   646: dcmpl
    //   647: ifne -> 2292
    //   650: aload #7
    //   652: invokevirtual m_146908_ : ()F
    //   655: f2d
    //   656: dstore #23
    //   658: aload #7
    //   660: invokevirtual m_146909_ : ()F
    //   663: f2d
    //   664: dstore #21
    //   666: aload #7
    //   668: instanceof net/minecraft/world/entity/Mob
    //   671: ifeq -> 689
    //   674: aload #7
    //   676: checkcast net/minecraft/world/entity/Mob
    //   679: astore #27
    //   681: aload #27
    //   683: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   686: goto -> 690
    //   689: aconst_null
    //   690: instanceof net/minecraft/world/entity/LivingEntity
    //   693: ifeq -> 785
    //   696: aload #7
    //   698: instanceof net/minecraft/world/entity/Mob
    //   701: ifeq -> 719
    //   704: aload #7
    //   706: checkcast net/minecraft/world/entity/Mob
    //   709: astore #28
    //   711: aload #28
    //   713: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   716: goto -> 720
    //   719: aconst_null
    //   720: invokevirtual m_20185_ : ()D
    //   723: aload #7
    //   725: instanceof net/minecraft/world/entity/Mob
    //   728: ifeq -> 746
    //   731: aload #7
    //   733: checkcast net/minecraft/world/entity/Mob
    //   736: astore #28
    //   738: aload #28
    //   740: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   743: goto -> 747
    //   746: aconst_null
    //   747: invokevirtual m_20186_ : ()D
    //   750: aload #7
    //   752: instanceof net/minecraft/world/entity/Mob
    //   755: ifeq -> 773
    //   758: aload #7
    //   760: checkcast net/minecraft/world/entity/Mob
    //   763: astore #28
    //   765: aload #28
    //   767: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   770: goto -> 774
    //   773: aconst_null
    //   774: invokevirtual m_20189_ : ()D
    //   777: aload #7
    //   779: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   782: goto -> 820
    //   785: aload #7
    //   787: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   790: ldc 'x_pos_doma'
    //   792: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   795: aload #7
    //   797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   800: ldc 'y_pos_doma'
    //   802: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   805: aload #7
    //   807: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   810: ldc 'z_pos_doma'
    //   812: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   815: aload #7
    //   817: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   820: aload #7
    //   822: astore #27
    //   824: aload #27
    //   826: aload #7
    //   828: invokevirtual m_146908_ : ()F
    //   831: invokevirtual m_146922_ : (F)V
    //   834: aload #27
    //   836: fconst_0
    //   837: invokevirtual m_146926_ : (F)V
    //   840: aload #27
    //   842: aload #27
    //   844: invokevirtual m_146908_ : ()F
    //   847: invokevirtual m_5618_ : (F)V
    //   850: aload #27
    //   852: aload #27
    //   854: invokevirtual m_146908_ : ()F
    //   857: invokevirtual m_5616_ : (F)V
    //   860: aload #27
    //   862: aload #27
    //   864: invokevirtual m_146908_ : ()F
    //   867: putfield f_19859_ : F
    //   870: aload #27
    //   872: aload #27
    //   874: invokevirtual m_146909_ : ()F
    //   877: putfield f_19860_ : F
    //   880: aload #27
    //   882: instanceof net/minecraft/world/entity/LivingEntity
    //   885: ifeq -> 915
    //   888: aload #27
    //   890: checkcast net/minecraft/world/entity/LivingEntity
    //   893: astore #28
    //   895: aload #28
    //   897: aload #28
    //   899: invokevirtual m_146908_ : ()F
    //   902: putfield f_20884_ : F
    //   905: aload #28
    //   907: aload #28
    //   909: invokevirtual m_146908_ : ()F
    //   912: putfield f_20886_ : F
    //   915: aload #7
    //   917: astore #27
    //   919: aload #27
    //   921: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   924: invokevirtual m_5776_ : ()Z
    //   927: ifne -> 1022
    //   930: aload #27
    //   932: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   935: ifnull -> 1022
    //   938: aload #27
    //   940: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   943: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   946: new net/minecraft/commands/CommandSourceStack
    //   949: dup
    //   950: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   953: aload #27
    //   955: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   958: aload #27
    //   960: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   963: aload #27
    //   965: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   968: instanceof net/minecraft/server/level/ServerLevel
    //   971: ifeq -> 985
    //   974: aload #27
    //   976: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   979: checkcast net/minecraft/server/level/ServerLevel
    //   982: goto -> 986
    //   985: aconst_null
    //   986: iconst_4
    //   987: aload #27
    //   989: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   992: invokeinterface getString : ()Ljava/lang/String;
    //   997: aload #27
    //   999: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1002: aload #27
    //   1004: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1007: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1010: aload #27
    //   1012: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1015: ldc_w 'effect give @s slowness 1 10 true'
    //   1018: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1021: pop
    //   1022: aload #7
    //   1024: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1027: ldc_w 'x_pos'
    //   1030: aload #7
    //   1032: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1035: ldc 'x_pos_doma'
    //   1037: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1040: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1043: aload #7
    //   1045: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1048: ldc_w 'y_pos'
    //   1051: aload #7
    //   1053: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1056: ldc 'y_pos_doma'
    //   1058: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1061: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1064: aload #7
    //   1066: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1069: ldc_w 'z_pos'
    //   1072: aload #7
    //   1074: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1077: ldc 'z_pos_doma'
    //   1079: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1082: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1085: iconst_0
    //   1086: istore #27
    //   1088: iload #27
    //   1090: bipush #100
    //   1092: if_icmpge -> 1206
    //   1095: aload_0
    //   1096: aload #7
    //   1098: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1101: ldc_w 'x_pos'
    //   1104: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1107: aload #7
    //   1109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1112: ldc_w 'y_pos'
    //   1115: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1118: dconst_1
    //   1119: dsub
    //   1120: aload #7
    //   1122: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1125: ldc_w 'z_pos'
    //   1128: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1131: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1134: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1139: invokevirtual m_60815_ : ()Z
    //   1142: ifne -> 1206
    //   1145: aload #7
    //   1147: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1150: ldc_w 'y_pos'
    //   1153: aload #7
    //   1155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1158: ldc_w 'y_pos'
    //   1161: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1164: dconst_1
    //   1165: dsub
    //   1166: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1169: aload #7
    //   1171: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1174: ldc_w 'y_pos'
    //   1177: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1180: dconst_0
    //   1181: dcmpg
    //   1182: ifgt -> 1200
    //   1185: aload #7
    //   1187: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1190: ldc_w 'y_pos'
    //   1193: dconst_0
    //   1194: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1197: goto -> 1206
    //   1200: iinc #27, 1
    //   1203: goto -> 1088
    //   1206: aload #7
    //   1208: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1211: ldc 'x_pos_doma'
    //   1213: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1216: aload #7
    //   1218: invokevirtual m_146908_ : ()F
    //   1221: ldc_w 90.0
    //   1224: fadd
    //   1225: f2d
    //   1226: invokestatic toRadians : (D)D
    //   1229: invokestatic cos : (D)D
    //   1232: dconst_0
    //   1233: invokestatic toRadians : (D)D
    //   1236: invokestatic cos : (D)D
    //   1239: dmul
    //   1240: aload_0
    //   1241: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   1244: getfield DomainExpansionRadius : D
    //   1247: ldc2_w 5.0
    //   1250: dsub
    //   1251: dmul
    //   1252: dsub
    //   1253: dstore #11
    //   1255: aload #7
    //   1257: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1260: ldc_w 'y_pos'
    //   1263: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1266: dstore #13
    //   1268: aload #7
    //   1270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1273: ldc 'z_pos_doma'
    //   1275: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1278: aload #7
    //   1280: invokevirtual m_146908_ : ()F
    //   1283: ldc_w 90.0
    //   1286: fadd
    //   1287: f2d
    //   1288: invokestatic toRadians : (D)D
    //   1291: invokestatic sin : (D)D
    //   1294: dconst_0
    //   1295: invokestatic toRadians : (D)D
    //   1298: invokestatic cos : (D)D
    //   1301: dmul
    //   1302: aload_0
    //   1303: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   1306: getfield DomainExpansionRadius : D
    //   1309: ldc2_w 5.0
    //   1312: dsub
    //   1313: dmul
    //   1314: dsub
    //   1315: dstore #15
    //   1317: aload #7
    //   1319: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1322: ldc_w 'NameRanged'
    //   1325: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1328: dconst_0
    //   1329: dcmpl
    //   1330: ifne -> 1347
    //   1333: aload #7
    //   1335: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1338: ldc_w 'NameRanged'
    //   1341: invokestatic random : ()D
    //   1344: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1347: aload #7
    //   1349: instanceof net/minecraft/world/entity/LivingEntity
    //   1352: ifeq -> 1370
    //   1355: aload #7
    //   1357: checkcast net/minecraft/world/entity/LivingEntity
    //   1360: astore #27
    //   1362: aload #27
    //   1364: invokevirtual m_21223_ : ()F
    //   1367: goto -> 1373
    //   1370: ldc_w -1.0
    //   1373: f2d
    //   1374: aload #7
    //   1376: instanceof net/minecraft/world/entity/LivingEntity
    //   1379: ifeq -> 1397
    //   1382: aload #7
    //   1384: checkcast net/minecraft/world/entity/LivingEntity
    //   1387: astore #28
    //   1389: aload #28
    //   1391: invokevirtual m_21233_ : ()F
    //   1394: goto -> 1400
    //   1397: ldc_w -1.0
    //   1400: f2d
    //   1401: ldc2_w 0.5
    //   1404: dmul
    //   1405: dcmpl
    //   1406: ifle -> 1754
    //   1409: aload_0
    //   1410: instanceof net/minecraft/server/level/ServerLevel
    //   1413: ifeq -> 1751
    //   1416: aload_0
    //   1417: checkcast net/minecraft/server/level/ServerLevel
    //   1420: astore #29
    //   1422: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_MALEVOLENT_SHRINE : Lnet/minecraftforge/registries/RegistryObject;
    //   1425: invokevirtual get : ()Ljava/lang/Object;
    //   1428: checkcast net/minecraft/world/entity/EntityType
    //   1431: aload #29
    //   1433: aconst_null
    //   1434: aconst_null
    //   1435: dload #11
    //   1437: dload #13
    //   1439: dload #15
    //   1441: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1444: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1447: iconst_0
    //   1448: iconst_0
    //   1449: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1452: astore #30
    //   1454: aload #30
    //   1456: ifnull -> 1751
    //   1459: aload #30
    //   1461: aload_0
    //   1462: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1467: invokeinterface m_188501_ : ()F
    //   1472: ldc_w 360.0
    //   1475: fmul
    //   1476: invokevirtual m_146922_ : (F)V
    //   1479: aload #30
    //   1481: astore #31
    //   1483: aload #31
    //   1485: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1488: invokevirtual m_5776_ : ()Z
    //   1491: ifne -> 1586
    //   1494: aload #31
    //   1496: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1499: ifnull -> 1586
    //   1502: aload #31
    //   1504: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1507: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1510: new net/minecraft/commands/CommandSourceStack
    //   1513: dup
    //   1514: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1517: aload #31
    //   1519: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1522: aload #31
    //   1524: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1527: aload #31
    //   1529: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1532: instanceof net/minecraft/server/level/ServerLevel
    //   1535: ifeq -> 1549
    //   1538: aload #31
    //   1540: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1543: checkcast net/minecraft/server/level/ServerLevel
    //   1546: goto -> 1550
    //   1549: aconst_null
    //   1550: iconst_4
    //   1551: aload #31
    //   1553: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1556: invokeinterface getString : ()Ljava/lang/String;
    //   1561: aload #31
    //   1563: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1566: aload #31
    //   1568: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1571: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1574: aload #31
    //   1576: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1579: ldc_w 'data merge entity @s {Invulnerable:1b}'
    //   1582: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1585: pop
    //   1586: aload #30
    //   1588: astore #31
    //   1590: aload #31
    //   1592: aload #7
    //   1594: invokevirtual m_6350_ : ()Lnet/minecraft/core/Direction;
    //   1597: getstatic net/minecraft/core/Direction.NORTH : Lnet/minecraft/core/Direction;
    //   1600: if_acmpeq -> 1614
    //   1603: aload #7
    //   1605: invokevirtual m_6350_ : ()Lnet/minecraft/core/Direction;
    //   1608: getstatic net/minecraft/core/Direction.SOUTH : Lnet/minecraft/core/Direction;
    //   1611: if_acmpne -> 1618
    //   1614: iconst_0
    //   1615: goto -> 1620
    //   1618: bipush #90
    //   1620: i2f
    //   1621: invokevirtual m_146922_ : (F)V
    //   1624: aload #31
    //   1626: fconst_0
    //   1627: invokevirtual m_146926_ : (F)V
    //   1630: aload #31
    //   1632: aload #31
    //   1634: invokevirtual m_146908_ : ()F
    //   1637: invokevirtual m_5618_ : (F)V
    //   1640: aload #31
    //   1642: aload #31
    //   1644: invokevirtual m_146908_ : ()F
    //   1647: invokevirtual m_5616_ : (F)V
    //   1650: aload #31
    //   1652: aload #31
    //   1654: invokevirtual m_146908_ : ()F
    //   1657: putfield f_19859_ : F
    //   1660: aload #31
    //   1662: aload #31
    //   1664: invokevirtual m_146909_ : ()F
    //   1667: putfield f_19860_ : F
    //   1670: aload #31
    //   1672: instanceof net/minecraft/world/entity/LivingEntity
    //   1675: ifeq -> 1705
    //   1678: aload #31
    //   1680: checkcast net/minecraft/world/entity/LivingEntity
    //   1683: astore #32
    //   1685: aload #32
    //   1687: aload #32
    //   1689: invokevirtual m_146908_ : ()F
    //   1692: putfield f_20884_ : F
    //   1695: aload #32
    //   1697: aload #32
    //   1699: invokevirtual m_146908_ : ()F
    //   1702: putfield f_20886_ : F
    //   1705: aload #30
    //   1707: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1710: ldc_w 'NameRanged_ranged'
    //   1713: aload #7
    //   1715: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1718: ldc_w 'NameRanged'
    //   1721: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1724: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1727: aload #30
    //   1729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1732: ldc_w 'OWNER_UUID'
    //   1735: aload #7
    //   1737: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1740: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1743: aload #29
    //   1745: aload #30
    //   1747: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1750: pop
    //   1751: goto -> 2072
    //   1754: aload_0
    //   1755: instanceof net/minecraft/server/level/ServerLevel
    //   1758: ifeq -> 2072
    //   1761: aload_0
    //   1762: checkcast net/minecraft/server/level/ServerLevel
    //   1765: astore #29
    //   1767: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_MALEVOLENT_SHRINE_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1770: invokevirtual get : ()Ljava/lang/Object;
    //   1773: checkcast net/minecraft/world/entity/EntityType
    //   1776: aload #29
    //   1778: aconst_null
    //   1779: aconst_null
    //   1780: dload #11
    //   1782: dload #13
    //   1784: dload #15
    //   1786: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1789: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1792: iconst_0
    //   1793: iconst_0
    //   1794: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1797: astore #30
    //   1799: aload #30
    //   1801: ifnull -> 2072
    //   1804: aload #30
    //   1806: aload_0
    //   1807: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1812: invokeinterface m_188501_ : ()F
    //   1817: ldc_w 360.0
    //   1820: fmul
    //   1821: invokevirtual m_146922_ : (F)V
    //   1824: aload #30
    //   1826: astore #31
    //   1828: aload #31
    //   1830: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1833: invokevirtual m_5776_ : ()Z
    //   1836: ifne -> 1931
    //   1839: aload #31
    //   1841: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1844: ifnull -> 1931
    //   1847: aload #31
    //   1849: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1852: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1855: new net/minecraft/commands/CommandSourceStack
    //   1858: dup
    //   1859: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1862: aload #31
    //   1864: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1867: aload #31
    //   1869: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1872: aload #31
    //   1874: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1877: instanceof net/minecraft/server/level/ServerLevel
    //   1880: ifeq -> 1894
    //   1883: aload #31
    //   1885: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1888: checkcast net/minecraft/server/level/ServerLevel
    //   1891: goto -> 1895
    //   1894: aconst_null
    //   1895: iconst_4
    //   1896: aload #31
    //   1898: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1901: invokeinterface getString : ()Ljava/lang/String;
    //   1906: aload #31
    //   1908: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1911: aload #31
    //   1913: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1916: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1919: aload #31
    //   1921: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1924: ldc_w 'data merge entity @s {NoAI:1b,Invulnerable:1b}'
    //   1927: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1930: pop
    //   1931: aload #30
    //   1933: astore #31
    //   1935: aload #31
    //   1937: aload #7
    //   1939: invokevirtual m_146908_ : ()F
    //   1942: invokevirtual m_146922_ : (F)V
    //   1945: aload #31
    //   1947: fconst_0
    //   1948: invokevirtual m_146926_ : (F)V
    //   1951: aload #31
    //   1953: aload #31
    //   1955: invokevirtual m_146908_ : ()F
    //   1958: invokevirtual m_5618_ : (F)V
    //   1961: aload #31
    //   1963: aload #31
    //   1965: invokevirtual m_146908_ : ()F
    //   1968: invokevirtual m_5616_ : (F)V
    //   1971: aload #31
    //   1973: aload #31
    //   1975: invokevirtual m_146908_ : ()F
    //   1978: putfield f_19859_ : F
    //   1981: aload #31
    //   1983: aload #31
    //   1985: invokevirtual m_146909_ : ()F
    //   1988: putfield f_19860_ : F
    //   1991: aload #31
    //   1993: instanceof net/minecraft/world/entity/LivingEntity
    //   1996: ifeq -> 2026
    //   1999: aload #31
    //   2001: checkcast net/minecraft/world/entity/LivingEntity
    //   2004: astore #32
    //   2006: aload #32
    //   2008: aload #32
    //   2010: invokevirtual m_146908_ : ()F
    //   2013: putfield f_20884_ : F
    //   2016: aload #32
    //   2018: aload #32
    //   2020: invokevirtual m_146908_ : ()F
    //   2023: putfield f_20886_ : F
    //   2026: aload #30
    //   2028: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2031: ldc_w 'NameRanged_ranged'
    //   2034: aload #7
    //   2036: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2039: ldc_w 'NameRanged'
    //   2042: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2045: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2048: aload #30
    //   2050: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2053: ldc_w 'OWNER_UUID'
    //   2056: aload #7
    //   2058: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   2061: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   2064: aload #29
    //   2066: aload #30
    //   2068: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2071: pop
    //   2072: aload_0
    //   2073: instanceof net/minecraft/world/level/Level
    //   2076: ifeq -> 2183
    //   2079: aload_0
    //   2080: checkcast net/minecraft/world/level/Level
    //   2083: astore #27
    //   2085: aload #27
    //   2087: invokevirtual m_5776_ : ()Z
    //   2090: ifne -> 2141
    //   2093: aload #27
    //   2095: aconst_null
    //   2096: dload #11
    //   2098: dload #13
    //   2100: dload #15
    //   2102: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2105: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2108: new net/minecraft/resources/ResourceLocation
    //   2111: dup
    //   2112: ldc_w 'jujutsucraft:piano_horror'
    //   2115: invokespecial <init> : (Ljava/lang/String;)V
    //   2118: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2123: checkcast net/minecraft/sounds/SoundEvent
    //   2126: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2129: ldc_w 3.0
    //   2132: ldc_w 0.75
    //   2135: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2138: goto -> 2183
    //   2141: aload #27
    //   2143: dload #11
    //   2145: dload #13
    //   2147: dload #15
    //   2149: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2152: new net/minecraft/resources/ResourceLocation
    //   2155: dup
    //   2156: ldc_w 'jujutsucraft:piano_horror'
    //   2159: invokespecial <init> : (Ljava/lang/String;)V
    //   2162: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2167: checkcast net/minecraft/sounds/SoundEvent
    //   2170: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2173: ldc_w 3.0
    //   2176: ldc_w 0.75
    //   2179: iconst_0
    //   2180: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2183: aload #7
    //   2185: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2188: ldc 'y_pos_doma'
    //   2190: dload #13
    //   2192: dconst_1
    //   2193: dadd
    //   2194: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2197: aload #7
    //   2199: astore #27
    //   2201: aload #27
    //   2203: dload #23
    //   2205: d2f
    //   2206: invokevirtual m_146922_ : (F)V
    //   2209: aload #27
    //   2211: dload #21
    //   2213: d2f
    //   2214: invokevirtual m_146926_ : (F)V
    //   2217: aload #27
    //   2219: aload #27
    //   2221: invokevirtual m_146908_ : ()F
    //   2224: invokevirtual m_5618_ : (F)V
    //   2227: aload #27
    //   2229: aload #27
    //   2231: invokevirtual m_146908_ : ()F
    //   2234: invokevirtual m_5616_ : (F)V
    //   2237: aload #27
    //   2239: aload #27
    //   2241: invokevirtual m_146908_ : ()F
    //   2244: putfield f_19859_ : F
    //   2247: aload #27
    //   2249: aload #27
    //   2251: invokevirtual m_146909_ : ()F
    //   2254: putfield f_19860_ : F
    //   2257: aload #27
    //   2259: instanceof net/minecraft/world/entity/LivingEntity
    //   2262: ifeq -> 2292
    //   2265: aload #27
    //   2267: checkcast net/minecraft/world/entity/LivingEntity
    //   2270: astore #28
    //   2272: aload #28
    //   2274: aload #28
    //   2276: invokevirtual m_146908_ : ()F
    //   2279: putfield f_20884_ : F
    //   2282: aload #28
    //   2284: aload #28
    //   2286: invokevirtual m_146908_ : ()F
    //   2289: putfield f_20886_ : F
    //   2292: aload_0
    //   2293: aload #7
    //   2295: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2298: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 5
    //   #32	-> 6
    //   #33	-> 9
    //   #34	-> 12
    //   #35	-> 15
    //   #36	-> 18
    //   #37	-> 21
    //   #38	-> 24
    //   #39	-> 27
    //   #40	-> 30
    //   #41	-> 33
    //   #42	-> 36
    //   #43	-> 39
    //   #45	-> 42
    //   #44	-> 43
    //   #45	-> 49
    //   #46	-> 115
    //   #47	-> 126
    //   #48	-> 136
    //   #49	-> 151
    //   #50	-> 166
    //   #51	-> 181
    //   #53	-> 190
    //   #54	-> 229
    //   #55	-> 264
    //   #56	-> 295
    //   #58	-> 303
    //   #59	-> 307
    //   #60	-> 326
    //   #61	-> 377
    //   #60	-> 405
    //   #65	-> 409
    //   #67	-> 412
    //   #68	-> 425
    //   #69	-> 433
    //   #71	-> 476
    //   #74	-> 513
    //   #75	-> 526
    //   #76	-> 534
    //   #78	-> 578
    //   #82	-> 616
    //   #83	-> 633
    //   #84	-> 650
    //   #85	-> 658
    //   #86	-> 666
    //   #87	-> 696
    //   #88	-> 750
    //   #87	-> 779
    //   #90	-> 785
    //   #93	-> 820
    //   #94	-> 824
    //   #95	-> 834
    //   #96	-> 840
    //   #97	-> 850
    //   #98	-> 860
    //   #99	-> 870
    //   #100	-> 880
    //   #101	-> 895
    //   #102	-> 905
    //   #106	-> 915
    //   #107	-> 919
    //   #108	-> 938
    //   #109	-> 989
    //   #108	-> 1018
    //   #112	-> 1022
    //   #113	-> 1043
    //   #114	-> 1064
    //   #115	-> 1085
    //   #116	-> 1095
    //   #117	-> 1145
    //   #118	-> 1169
    //   #119	-> 1185
    //   #120	-> 1197
    //   #115	-> 1200
    //   #126	-> 1206
    //   #127	-> 1255
    //   #128	-> 1268
    //   #129	-> 1317
    //   #130	-> 1333
    //   #132	-> 1347
    //   #133	-> 1409
    //   #134	-> 1422
    //   #135	-> 1454
    //   #136	-> 1459
    //   #138	-> 1479
    //   #139	-> 1483
    //   #140	-> 1502
    //   #141	-> 1527
    //   #140	-> 1582
    //   #145	-> 1586
    //   #146	-> 1590
    //   #147	-> 1624
    //   #148	-> 1630
    //   #149	-> 1640
    //   #150	-> 1650
    //   #151	-> 1660
    //   #152	-> 1670
    //   #153	-> 1685
    //   #154	-> 1695
    //   #157	-> 1705
    //   #158	-> 1727
    //   #159	-> 1743
    //   #161	-> 1751
    //   #163	-> 1754
    //   #164	-> 1767
    //   #165	-> 1799
    //   #166	-> 1804
    //   #168	-> 1824
    //   #169	-> 1828
    //   #170	-> 1847
    //   #171	-> 1872
    //   #170	-> 1927
    //   #176	-> 1931
    //   #177	-> 1935
    //   #178	-> 1945
    //   #179	-> 1951
    //   #180	-> 1961
    //   #181	-> 1971
    //   #182	-> 1981
    //   #183	-> 1991
    //   #184	-> 2006
    //   #185	-> 2016
    //   #188	-> 2026
    //   #189	-> 2048
    //   #190	-> 2064
    //   #194	-> 2072
    //   #195	-> 2085
    //   #196	-> 2093
    //   #198	-> 2141
    //   #201	-> 2183
    //   #203	-> 2197
    //   #204	-> 2201
    //   #205	-> 2209
    //   #206	-> 2217
    //   #207	-> 2227
    //   #208	-> 2237
    //   #209	-> 2247
    //   #210	-> 2257
    //   #211	-> 2272
    //   #212	-> 2282
    //   #218	-> 2292
    //   #219	-> 2298
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   64	37	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   181	9	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   307	102	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   295	114	30	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   229	183	27	_center	Lnet/minecraft/world/phys/Vec3;
    //   264	148	28	_entfound	Ljava/util/List;
    //   425	88	27	_level	Lnet/minecraft/world/level/Level;
    //   526	90	27	_level	Lnet/minecraft/world/level/Level;
    //   681	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   711	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   738	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   765	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   895	20	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   824	91	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   919	103	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   1088	118	27	index0	I
    //   1362	8	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1389	8	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1483	103	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   1685	20	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1590	115	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   1454	297	30	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1422	329	29	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1828	103	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   2006	20	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1935	91	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   1799	273	30	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1767	305	29	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2085	98	27	_level	Lnet/minecraft/world/level/Level;
    //   2272	20	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2201	91	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2299	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2299	1	x	D
    //   0	2299	3	y	D
    //   0	2299	5	z	D
    //   0	2299	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2290	8	logic_a	Z
    //   12	2287	9	failed	Z
    //   15	2284	10	logic_attack	Z
    //   18	2281	11	x_pos	D
    //   21	2278	13	y_pos	D
    //   24	2275	15	z_pos	D
    //   27	2272	17	range	D
    //   30	2269	19	dis	D
    //   33	2266	21	pitch	D
    //   36	2263	23	yaw	D
    //   39	2260	25	entity_a	Lnet/minecraft/world/entity/Entity;
    //   42	2257	26	entity_	Lnet/minecraft/world/entity/Entity;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   264	148	28	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\MalevolentShrineProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */