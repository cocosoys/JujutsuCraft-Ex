package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class WindScytheTornadeProcedure {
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
    //   36: dconst_0
    //   37: dstore #25
    //   39: dconst_0
    //   40: dstore #27
    //   42: dconst_0
    //   43: dstore #29
    //   45: dconst_0
    //   46: dstore #31
    //   48: dconst_0
    //   49: dstore #33
    //   51: dconst_0
    //   52: dstore #35
    //   54: aload #7
    //   56: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   59: ldc 'cnt1'
    //   61: aload #7
    //   63: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   66: ldc 'cnt1'
    //   68: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   71: dconst_1
    //   72: dadd
    //   73: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   76: dconst_1
    //   77: aload #7
    //   79: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   82: ldc 'cnt6'
    //   84: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   87: ldc2_w 0.1
    //   90: dmul
    //   91: dadd
    //   92: dstore #23
    //   94: aload #7
    //   96: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   99: dstore #31
    //   101: aload #7
    //   103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   106: ldc 'cnt1'
    //   108: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   111: ldc2_w 10.0
    //   114: dcmpg
    //   115: ifge -> 1755
    //   118: aload #7
    //   120: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   123: ldc 'cnt1'
    //   125: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   128: dconst_1
    //   129: dcmpl
    //   130: ifne -> 232
    //   133: aload_0
    //   134: instanceof net/minecraft/world/level/Level
    //   137: ifeq -> 232
    //   140: aload_0
    //   141: checkcast net/minecraft/world/level/Level
    //   144: astore #37
    //   146: aload #37
    //   148: invokevirtual m_5776_ : ()Z
    //   151: ifne -> 196
    //   154: aload #37
    //   156: aconst_null
    //   157: dload_1
    //   158: dload_3
    //   159: dload #5
    //   161: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   164: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   167: new net/minecraft/resources/ResourceLocation
    //   170: dup
    //   171: ldc 'entity.wither.shoot'
    //   173: invokespecial <init> : (Ljava/lang/String;)V
    //   176: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   181: checkcast net/minecraft/sounds/SoundEvent
    //   184: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   187: fconst_2
    //   188: ldc 0.9
    //   190: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   193: goto -> 232
    //   196: aload #37
    //   198: dload_1
    //   199: dload_3
    //   200: dload #5
    //   202: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   205: new net/minecraft/resources/ResourceLocation
    //   208: dup
    //   209: ldc 'entity.wither.shoot'
    //   211: invokespecial <init> : (Ljava/lang/String;)V
    //   214: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   219: checkcast net/minecraft/sounds/SoundEvent
    //   222: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   225: fconst_2
    //   226: ldc 0.9
    //   228: iconst_0
    //   229: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   232: aload #7
    //   234: instanceof net/minecraft/world/entity/Mob
    //   237: ifeq -> 255
    //   240: aload #7
    //   242: checkcast net/minecraft/world/entity/Mob
    //   245: astore #37
    //   247: aload #37
    //   249: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   252: goto -> 256
    //   255: aconst_null
    //   256: instanceof net/minecraft/world/entity/LivingEntity
    //   259: ifeq -> 391
    //   262: aload #7
    //   264: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   267: new net/minecraft/world/phys/Vec3
    //   270: dup
    //   271: aload #7
    //   273: instanceof net/minecraft/world/entity/Mob
    //   276: ifeq -> 294
    //   279: aload #7
    //   281: checkcast net/minecraft/world/entity/Mob
    //   284: astore #38
    //   286: aload #38
    //   288: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   291: goto -> 295
    //   294: aconst_null
    //   295: invokevirtual m_20185_ : ()D
    //   298: aload #7
    //   300: instanceof net/minecraft/world/entity/Mob
    //   303: ifeq -> 321
    //   306: aload #7
    //   308: checkcast net/minecraft/world/entity/Mob
    //   311: astore #39
    //   313: aload #39
    //   315: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   318: goto -> 322
    //   321: aconst_null
    //   322: invokevirtual m_20186_ : ()D
    //   325: aload #7
    //   327: instanceof net/minecraft/world/entity/Mob
    //   330: ifeq -> 348
    //   333: aload #7
    //   335: checkcast net/minecraft/world/entity/Mob
    //   338: astore #38
    //   340: aload #38
    //   342: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   345: goto -> 349
    //   348: aconst_null
    //   349: invokevirtual m_20206_ : ()F
    //   352: f2d
    //   353: ldc2_w 0.5
    //   356: dmul
    //   357: dadd
    //   358: aload #7
    //   360: instanceof net/minecraft/world/entity/Mob
    //   363: ifeq -> 381
    //   366: aload #7
    //   368: checkcast net/minecraft/world/entity/Mob
    //   371: astore #38
    //   373: aload #38
    //   375: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   378: goto -> 382
    //   381: aconst_null
    //   382: invokevirtual m_20189_ : ()D
    //   385: invokespecial <init> : (DDD)V
    //   388: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   391: ldc2_w 6.0
    //   394: dstore #29
    //   396: iconst_0
    //   397: istore #37
    //   399: iload #37
    //   401: bipush #8
    //   403: if_icmpge -> 755
    //   406: aload #7
    //   408: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   411: new net/minecraft/world/level/ClipContext
    //   414: dup
    //   415: aload #7
    //   417: fconst_1
    //   418: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   421: aload #7
    //   423: fconst_1
    //   424: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   427: aload #7
    //   429: fconst_1
    //   430: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   433: dload #29
    //   435: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   438: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   441: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   444: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   447: aload #7
    //   449: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   452: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   455: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   458: invokevirtual m_123341_ : ()I
    //   461: i2d
    //   462: dstore #11
    //   464: aload #7
    //   466: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   469: new net/minecraft/world/level/ClipContext
    //   472: dup
    //   473: aload #7
    //   475: fconst_1
    //   476: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   479: aload #7
    //   481: fconst_1
    //   482: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   485: aload #7
    //   487: fconst_1
    //   488: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   491: dload #29
    //   493: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   496: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   499: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   502: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   505: aload #7
    //   507: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   510: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   513: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   516: invokevirtual m_123342_ : ()I
    //   519: i2d
    //   520: dstore #13
    //   522: aload #7
    //   524: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   527: new net/minecraft/world/level/ClipContext
    //   530: dup
    //   531: aload #7
    //   533: fconst_1
    //   534: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   537: aload #7
    //   539: fconst_1
    //   540: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   543: aload #7
    //   545: fconst_1
    //   546: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   549: dload #29
    //   551: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   554: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   557: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   560: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   563: aload #7
    //   565: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   568: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   571: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   574: invokevirtual m_123343_ : ()I
    //   577: i2d
    //   578: dstore #15
    //   580: new net/minecraft/world/phys/Vec3
    //   583: dup
    //   584: dload #11
    //   586: dload #13
    //   588: dload #15
    //   590: invokespecial <init> : (DDD)V
    //   593: astore #38
    //   595: aload_0
    //   596: ldc net/minecraft/world/entity/Entity
    //   598: new net/minecraft/world/phys/AABB
    //   601: dup
    //   602: aload #38
    //   604: aload #38
    //   606: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   609: ldc2_w 6.0
    //   612: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   615: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   620: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   625: astore #39
    //   627: aload #39
    //   629: invokeinterface iterator : ()Ljava/util/Iterator;
    //   634: astore #40
    //   636: aload #40
    //   638: invokeinterface hasNext : ()Z
    //   643: ifeq -> 733
    //   646: aload #40
    //   648: invokeinterface next : ()Ljava/lang/Object;
    //   653: checkcast net/minecraft/world/entity/Entity
    //   656: astore #41
    //   658: aload #7
    //   660: aload #41
    //   662: if_acmpeq -> 730
    //   665: aload_0
    //   666: aload #7
    //   668: aload #41
    //   670: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   673: ifeq -> 730
    //   676: aload #41
    //   678: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   681: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   684: new net/minecraft/resources/ResourceLocation
    //   687: dup
    //   688: ldc_w 'forge:ranged_ammo'
    //   691: invokespecial <init> : (Ljava/lang/String;)V
    //   694: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   697: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   700: ifne -> 730
    //   703: iconst_1
    //   704: istore #9
    //   706: aload #41
    //   708: invokevirtual m_20185_ : ()D
    //   711: dstore #11
    //   713: aload #41
    //   715: invokevirtual m_20186_ : ()D
    //   718: dstore #13
    //   720: aload #41
    //   722: invokevirtual m_20189_ : ()D
    //   725: dstore #15
    //   727: goto -> 733
    //   730: goto -> 636
    //   733: iload #9
    //   735: ifeq -> 741
    //   738: goto -> 755
    //   741: dload #29
    //   743: ldc2_w 6.0
    //   746: dadd
    //   747: dstore #29
    //   749: iinc #37, 1
    //   752: goto -> 399
    //   755: aload #7
    //   757: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   760: ldc_w 'x_pos'
    //   763: dload #11
    //   765: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   768: aload #7
    //   770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   773: ldc_w 'y_pos'
    //   776: dload #13
    //   778: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   781: aload #7
    //   783: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   786: ldc_w 'z_pos'
    //   789: dload #15
    //   791: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   794: aload #7
    //   796: instanceof net/minecraft/world/entity/LivingEntity
    //   799: ifeq -> 857
    //   802: aload #7
    //   804: checkcast net/minecraft/world/entity/LivingEntity
    //   807: astore #37
    //   809: aload #37
    //   811: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   814: invokevirtual m_5776_ : ()Z
    //   817: ifne -> 857
    //   820: aload #37
    //   822: new net/minecraft/world/effect/MobEffectInstance
    //   825: dup
    //   826: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   829: invokevirtual get : ()Ljava/lang/Object;
    //   832: checkcast net/minecraft/world/effect/MobEffect
    //   835: aload #7
    //   837: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   840: ldc_w 'COOLDOWN_TICKS'
    //   843: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   846: d2i
    //   847: iconst_0
    //   848: iconst_0
    //   849: iconst_0
    //   850: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   853: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   856: pop
    //   857: aload #7
    //   859: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   862: ldc 'cnt1'
    //   864: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   867: ldc2_w 8.0
    //   870: dcmpl
    //   871: iflt -> 1388
    //   874: aload #7
    //   876: instanceof net/minecraft/world/entity/Mob
    //   879: ifeq -> 897
    //   882: aload #7
    //   884: checkcast net/minecraft/world/entity/Mob
    //   887: astore #37
    //   889: aload #37
    //   891: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   894: goto -> 898
    //   897: aconst_null
    //   898: instanceof net/minecraft/world/entity/LivingEntity
    //   901: ifeq -> 1119
    //   904: aload #7
    //   906: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   909: ldc_w 'PRESS_Z'
    //   912: iconst_0
    //   913: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   916: aload #7
    //   918: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   921: ldc2_w 8.0
    //   924: dcmpl
    //   925: ifle -> 1090
    //   928: aload #7
    //   930: instanceof net/minecraft/world/entity/Mob
    //   933: ifeq -> 951
    //   936: aload #7
    //   938: checkcast net/minecraft/world/entity/Mob
    //   941: astore #38
    //   943: aload #38
    //   945: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   948: goto -> 952
    //   951: aconst_null
    //   952: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   955: ldc_w 'skill'
    //   958: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   961: dconst_0
    //   962: dcmpl
    //   963: ifeq -> 1078
    //   966: aload #7
    //   968: instanceof net/minecraft/world/entity/Mob
    //   971: ifeq -> 989
    //   974: aload #7
    //   976: checkcast net/minecraft/world/entity/Mob
    //   979: astore #39
    //   981: aload #39
    //   983: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   986: goto -> 990
    //   989: aconst_null
    //   990: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   993: ldc_w 'skill'
    //   996: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   999: dconst_0
    //   1000: dcmpl
    //   1001: ifeq -> 1040
    //   1004: aload #7
    //   1006: instanceof net/minecraft/world/entity/Mob
    //   1009: ifeq -> 1027
    //   1012: aload #7
    //   1014: checkcast net/minecraft/world/entity/Mob
    //   1017: astore #40
    //   1019: aload #40
    //   1021: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1024: goto -> 1028
    //   1027: aconst_null
    //   1028: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1031: ldc_w 'attack'
    //   1034: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1037: ifne -> 1078
    //   1040: aload #7
    //   1042: instanceof net/minecraft/world/entity/Mob
    //   1045: ifeq -> 1063
    //   1048: aload #7
    //   1050: checkcast net/minecraft/world/entity/Mob
    //   1053: astore #41
    //   1055: aload #41
    //   1057: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1060: goto -> 1064
    //   1063: aconst_null
    //   1064: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1067: ldc_w 'Damage'
    //   1070: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1073: dconst_0
    //   1074: dcmpl
    //   1075: ifne -> 1090
    //   1078: aload #7
    //   1080: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1083: ldc_w 'PRESS_Z'
    //   1086: iconst_1
    //   1087: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1090: aload #7
    //   1092: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1095: ldc 'cnt6'
    //   1097: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1100: ldc2_w 5.0
    //   1103: dcmpl
    //   1104: iflt -> 1119
    //   1107: aload #7
    //   1109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1112: ldc_w 'PRESS_Z'
    //   1115: iconst_0
    //   1116: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1119: aload #7
    //   1121: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1124: ldc_w 'PRESS_Z'
    //   1127: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1130: ifeq -> 1388
    //   1133: aload #7
    //   1135: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1138: ldc 'cnt1'
    //   1140: aload #7
    //   1142: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1145: ldc 'cnt1'
    //   1147: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1150: ldc2_w 8.0
    //   1153: invokestatic min : (DD)D
    //   1156: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1159: aload #7
    //   1161: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1164: ldc 'cnt6'
    //   1166: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1169: ldc2_w 5.0
    //   1172: dcmpl
    //   1173: ifle -> 1230
    //   1176: aload_0
    //   1177: instanceof net/minecraft/world/level/Level
    //   1180: ifeq -> 1214
    //   1183: aload_0
    //   1184: checkcast net/minecraft/world/level/Level
    //   1187: astore #37
    //   1189: aload #37
    //   1191: invokevirtual m_5776_ : ()Z
    //   1194: ifne -> 1214
    //   1197: aload #37
    //   1199: aconst_null
    //   1200: dload #11
    //   1202: dload #13
    //   1204: dload #15
    //   1206: fconst_0
    //   1207: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1210: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1213: pop
    //   1214: aload #7
    //   1216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1219: ldc 'cnt6'
    //   1221: ldc2_w 5.0
    //   1224: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1227: goto -> 1388
    //   1230: aload #7
    //   1232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1235: ldc 'cnt6'
    //   1237: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1240: ldc2_w 5.0
    //   1243: dcmpl
    //   1244: ifne -> 1263
    //   1247: aload #7
    //   1249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1252: ldc 'cnt6'
    //   1254: ldc2_w 5.0
    //   1257: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1260: goto -> 1388
    //   1263: aload #7
    //   1265: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1268: ldc 'cnt6'
    //   1270: aload #7
    //   1272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1275: ldc 'cnt6'
    //   1277: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1280: ldc2_w 0.1
    //   1283: dadd
    //   1284: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1287: aload #7
    //   1289: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1292: ldc 'cnt6'
    //   1294: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1297: ldc2_w 5.0
    //   1300: dcmpl
    //   1301: ifne -> 1328
    //   1304: aload #7
    //   1306: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1309: ldc 'cnt6'
    //   1311: aload #7
    //   1313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1316: ldc 'cnt6'
    //   1318: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1321: ldc2_w 0.01
    //   1324: dadd
    //   1325: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1328: aload #7
    //   1330: instanceof net/minecraft/world/entity/player/Player
    //   1333: ifeq -> 1388
    //   1336: aload #7
    //   1338: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1341: aconst_null
    //   1342: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1345: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1348: dup
    //   1349: invokespecial <init> : ()V
    //   1352: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1355: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1358: getfield PlayerCursePowerChange : D
    //   1361: ldc2_w 2.0
    //   1364: dsub
    //   1365: dstore #37
    //   1367: aload #7
    //   1369: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1372: aconst_null
    //   1373: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1376: dload #37
    //   1378: aload #7
    //   1380: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1385: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1388: aload #7
    //   1390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1393: ldc 'cnt6'
    //   1395: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1398: ldc2_w 5.0
    //   1401: dcmpl
    //   1402: iflt -> 1415
    //   1405: aload_0
    //   1406: aload #7
    //   1408: dconst_1
    //   1409: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1412: goto -> 1422
    //   1415: aload_0
    //   1416: aload #7
    //   1418: dconst_0
    //   1419: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1422: dload #31
    //   1424: aload #7
    //   1426: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1429: ldc 'cnt1'
    //   1431: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1434: ldc2_w 0.1
    //   1437: dmul
    //   1438: dconst_1
    //   1439: invokestatic min : (DD)D
    //   1442: dmul
    //   1443: dstore #31
    //   1445: ldc2_w 12.0
    //   1448: dload #31
    //   1450: dmul
    //   1451: dstore #35
    //   1453: iconst_0
    //   1454: istore #37
    //   1456: iload #37
    //   1458: dload #35
    //   1460: d2i
    //   1461: if_icmpge -> 1752
    //   1464: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1467: dconst_0
    //   1468: ldc2_w 360.0
    //   1471: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1474: invokestatic toRadians : (D)D
    //   1477: dstore #19
    //   1479: dconst_0
    //   1480: invokestatic toRadians : (D)D
    //   1483: dstore #21
    //   1485: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1488: ldc2_w 0.75
    //   1491: dconst_1
    //   1492: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1495: dstore #33
    //   1497: aload #7
    //   1499: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1502: ldc_w 'x_pos'
    //   1505: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1508: dload #19
    //   1510: invokestatic cos : (D)D
    //   1513: dload #21
    //   1515: invokestatic cos : (D)D
    //   1518: dmul
    //   1519: dload #33
    //   1521: dmul
    //   1522: dload #35
    //   1524: dmul
    //   1525: dadd
    //   1526: dstore #11
    //   1528: aload #7
    //   1530: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1533: ldc_w 'y_pos'
    //   1536: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1539: dload #21
    //   1541: invokestatic sin : (D)D
    //   1544: ldc2_w -1.0
    //   1547: dmul
    //   1548: dload #33
    //   1550: dmul
    //   1551: dload #35
    //   1553: dmul
    //   1554: dadd
    //   1555: dstore #13
    //   1557: aload #7
    //   1559: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1562: ldc_w 'z_pos'
    //   1565: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1568: dload #19
    //   1570: invokestatic sin : (D)D
    //   1573: dload #21
    //   1575: invokestatic cos : (D)D
    //   1578: dmul
    //   1579: dload #33
    //   1581: dmul
    //   1582: dload #35
    //   1584: dmul
    //   1585: dadd
    //   1586: dstore #15
    //   1588: dload #13
    //   1590: dload #33
    //   1592: ldc2_w 0.75
    //   1595: dsub
    //   1596: ldc2_w 4.0
    //   1599: dmul
    //   1600: dload #35
    //   1602: dmul
    //   1603: dadd
    //   1604: dstore #13
    //   1606: invokestatic random : ()D
    //   1609: ldc2_w 0.75
    //   1612: dcmpg
    //   1613: ifge -> 1620
    //   1616: iconst_1
    //   1617: goto -> 1621
    //   1620: iconst_0
    //   1621: istore #10
    //   1623: aload_0
    //   1624: dload #31
    //   1626: ldc2_w 0.25
    //   1629: dmul
    //   1630: dconst_1
    //   1631: dconst_0
    //   1632: iload #10
    //   1634: ifeq -> 1643
    //   1637: ldc2_w 2.0
    //   1640: goto -> 1644
    //   1643: dconst_1
    //   1644: dload #11
    //   1646: dload #11
    //   1648: dload #19
    //   1650: ldc2_w 90.0
    //   1653: invokestatic toRadians : (D)D
    //   1656: dadd
    //   1657: invokestatic cos : (D)D
    //   1660: dload #21
    //   1662: invokestatic cos : (D)D
    //   1665: dmul
    //   1666: dload #33
    //   1668: dmul
    //   1669: dload #35
    //   1671: dmul
    //   1672: dadd
    //   1673: dload #13
    //   1675: dload #13
    //   1677: dload #35
    //   1679: ldc2_w 0.5
    //   1682: dmul
    //   1683: dadd
    //   1684: dload #21
    //   1686: invokestatic sin : (D)D
    //   1689: ldc2_w -1.0
    //   1692: dmul
    //   1693: dload #33
    //   1695: dmul
    //   1696: dload #35
    //   1698: dmul
    //   1699: dadd
    //   1700: dload #15
    //   1702: dload #15
    //   1704: dload #19
    //   1706: ldc2_w 90.0
    //   1709: invokestatic toRadians : (D)D
    //   1712: dadd
    //   1713: invokestatic sin : (D)D
    //   1716: dload #21
    //   1718: invokestatic cos : (D)D
    //   1721: dmul
    //   1722: dload #33
    //   1724: dmul
    //   1725: dload #35
    //   1727: dmul
    //   1728: dadd
    //   1729: iload #10
    //   1731: ifeq -> 1740
    //   1734: ldc_w 'cloud'
    //   1737: goto -> 1743
    //   1740: ldc_w 'cloud'
    //   1743: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1746: iinc #37, 1
    //   1749: goto -> 1456
    //   1752: goto -> 2913
    //   1755: aload #7
    //   1757: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1760: ldc_w 'x_pos'
    //   1763: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1766: dstore #11
    //   1768: aload #7
    //   1770: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1773: ldc_w 'y_pos'
    //   1776: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1779: dstore #13
    //   1781: aload #7
    //   1783: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1786: ldc_w 'z_pos'
    //   1789: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1792: dstore #15
    //   1794: aload #7
    //   1796: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1799: ldc_w 'cnt3'
    //   1802: aload #7
    //   1804: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1807: ldc_w 'cnt3'
    //   1810: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1813: dconst_1
    //   1814: dadd
    //   1815: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1818: aload #7
    //   1820: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1823: ldc_w 'cnt3'
    //   1826: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1829: dconst_1
    //   1830: dcmpl
    //   1831: ifne -> 2010
    //   1834: aload #7
    //   1836: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1839: ldc 'cnt6'
    //   1841: aload #7
    //   1843: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1846: ldc 'cnt6'
    //   1848: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1851: ldc2_w 2.5
    //   1854: dadd
    //   1855: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1858: aload #7
    //   1860: instanceof net/minecraft/world/entity/LivingEntity
    //   1863: ifeq -> 1913
    //   1866: aload #7
    //   1868: checkcast net/minecraft/world/entity/LivingEntity
    //   1871: astore #37
    //   1873: aload #37
    //   1875: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1878: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1881: invokevirtual get : ()Ljava/lang/Object;
    //   1884: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1887: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1890: ifeq -> 1913
    //   1893: aload #37
    //   1895: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1898: invokevirtual get : ()Ljava/lang/Object;
    //   1901: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1904: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1907: ldc2_w -6.0
    //   1910: invokevirtual m_22100_ : (D)V
    //   1913: aload_0
    //   1914: aload #7
    //   1916: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1919: aload #7
    //   1921: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   1924: instanceof net/mcreator/jujutsucraft/entity/EntityBroomEntity
    //   1927: ifeq -> 1986
    //   1930: aload #7
    //   1932: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   1935: instanceof net/mcreator/jujutsucraft/entity/EntityBroomEntity
    //   1938: ifeq -> 1952
    //   1941: aload #7
    //   1943: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   1946: ldc_w 'attack'
    //   1949: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   1952: aload #7
    //   1954: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   1957: astore #38
    //   1959: aload #38
    //   1961: instanceof net/minecraft/world/entity/LivingEntity
    //   1964: ifeq -> 1983
    //   1967: aload #38
    //   1969: checkcast net/minecraft/world/entity/LivingEntity
    //   1972: astore #37
    //   1974: aload #37
    //   1976: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1979: iconst_1
    //   1980: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1983: goto -> 2010
    //   1986: aload #7
    //   1988: instanceof net/minecraft/world/entity/LivingEntity
    //   1991: ifeq -> 2010
    //   1994: aload #7
    //   1996: checkcast net/minecraft/world/entity/LivingEntity
    //   1999: astore #37
    //   2001: aload #37
    //   2003: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2006: iconst_1
    //   2007: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   2010: aload #7
    //   2012: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2015: ldc_w 'cnt3'
    //   2018: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2021: dconst_1
    //   2022: dcmpl
    //   2023: ifne -> 2883
    //   2026: aload #7
    //   2028: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2031: ldc 'cnt6'
    //   2033: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2036: dstore #25
    //   2038: aload_0
    //   2039: instanceof net/minecraft/server/level/ServerLevel
    //   2042: ifeq -> 2104
    //   2045: aload_0
    //   2046: checkcast net/minecraft/server/level/ServerLevel
    //   2049: astore #37
    //   2051: aload #37
    //   2053: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2056: dload #11
    //   2058: dload #13
    //   2060: dload #15
    //   2062: dload #25
    //   2064: ldc2_w 8.0
    //   2067: dmul
    //   2068: d2i
    //   2069: ldc2_w 0.1
    //   2072: dload #25
    //   2074: ldc2_w 0.2
    //   2077: dmul
    //   2078: dadd
    //   2079: ldc2_w 0.1
    //   2082: dload #25
    //   2084: ldc2_w 0.2
    //   2087: dmul
    //   2088: dadd
    //   2089: ldc2_w 0.1
    //   2092: dload #25
    //   2094: ldc2_w 0.2
    //   2097: dmul
    //   2098: dadd
    //   2099: dconst_1
    //   2100: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2103: pop
    //   2104: aload_0
    //   2105: instanceof net/minecraft/world/level/Level
    //   2108: ifeq -> 2209
    //   2111: aload_0
    //   2112: checkcast net/minecraft/world/level/Level
    //   2115: astore #37
    //   2117: aload #37
    //   2119: invokevirtual m_5776_ : ()Z
    //   2122: ifne -> 2170
    //   2125: aload #37
    //   2127: aconst_null
    //   2128: dload_1
    //   2129: dload_3
    //   2130: dload #5
    //   2132: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2135: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2138: new net/minecraft/resources/ResourceLocation
    //   2141: dup
    //   2142: ldc 'entity.wither.shoot'
    //   2144: invokespecial <init> : (Ljava/lang/String;)V
    //   2147: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2152: checkcast net/minecraft/sounds/SoundEvent
    //   2155: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2158: ldc_w 1.2
    //   2161: ldc_w 1.2
    //   2164: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2167: goto -> 2209
    //   2170: aload #37
    //   2172: dload_1
    //   2173: dload_3
    //   2174: dload #5
    //   2176: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2179: new net/minecraft/resources/ResourceLocation
    //   2182: dup
    //   2183: ldc 'entity.wither.shoot'
    //   2185: invokespecial <init> : (Ljava/lang/String;)V
    //   2188: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2193: checkcast net/minecraft/sounds/SoundEvent
    //   2196: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2199: ldc_w 1.2
    //   2202: ldc_w 1.2
    //   2205: iconst_0
    //   2206: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2209: aload_0
    //   2210: instanceof net/minecraft/world/level/Level
    //   2213: ifeq -> 2316
    //   2216: aload_0
    //   2217: checkcast net/minecraft/world/level/Level
    //   2220: astore #37
    //   2222: aload #37
    //   2224: invokevirtual m_5776_ : ()Z
    //   2227: ifne -> 2276
    //   2230: aload #37
    //   2232: aconst_null
    //   2233: dload_1
    //   2234: dload_3
    //   2235: dload #5
    //   2237: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2240: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2243: new net/minecraft/resources/ResourceLocation
    //   2246: dup
    //   2247: ldc_w 'entity.player.attack.sweep'
    //   2250: invokespecial <init> : (Ljava/lang/String;)V
    //   2253: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2258: checkcast net/minecraft/sounds/SoundEvent
    //   2261: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2264: ldc_w 1.2
    //   2267: ldc_w 1.2
    //   2270: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2273: goto -> 2316
    //   2276: aload #37
    //   2278: dload_1
    //   2279: dload_3
    //   2280: dload #5
    //   2282: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2285: new net/minecraft/resources/ResourceLocation
    //   2288: dup
    //   2289: ldc_w 'entity.player.attack.sweep'
    //   2292: invokespecial <init> : (Ljava/lang/String;)V
    //   2295: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2300: checkcast net/minecraft/sounds/SoundEvent
    //   2303: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2306: ldc_w 1.2
    //   2309: ldc_w 1.2
    //   2312: iconst_0
    //   2313: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2316: bipush #100
    //   2318: aload #7
    //   2320: instanceof net/minecraft/world/entity/LivingEntity
    //   2323: ifeq -> 2358
    //   2326: aload #7
    //   2328: checkcast net/minecraft/world/entity/LivingEntity
    //   2331: astore #37
    //   2333: aload #37
    //   2335: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2338: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2341: ifeq -> 2358
    //   2344: aload #37
    //   2346: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2349: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2352: invokevirtual m_19564_ : ()I
    //   2355: goto -> 2359
    //   2358: iconst_0
    //   2359: bipush #20
    //   2361: imul
    //   2362: iadd
    //   2363: i2d
    //   2364: dstore #17
    //   2366: aload_0
    //   2367: instanceof net/minecraft/server/level/ServerLevel
    //   2370: ifeq -> 2883
    //   2373: aload_0
    //   2374: checkcast net/minecraft/server/level/ServerLevel
    //   2377: astore #37
    //   2379: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_TORNADO : Lnet/minecraftforge/registries/RegistryObject;
    //   2382: invokevirtual get : ()Ljava/lang/Object;
    //   2385: checkcast net/minecraft/world/entity/EntityType
    //   2388: aload #37
    //   2390: aconst_null
    //   2391: aconst_null
    //   2392: dload #11
    //   2394: dload #13
    //   2396: dload #15
    //   2398: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2401: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2404: iconst_0
    //   2405: iconst_0
    //   2406: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2409: astore #38
    //   2411: aload #38
    //   2413: ifnull -> 2883
    //   2416: aload #38
    //   2418: aload_0
    //   2419: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2424: invokeinterface m_188501_ : ()F
    //   2429: ldc_w 360.0
    //   2432: fmul
    //   2433: invokevirtual m_146922_ : (F)V
    //   2436: aload #7
    //   2438: aload #38
    //   2440: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2443: aload #38
    //   2445: astore #39
    //   2447: aload #39
    //   2449: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2452: invokevirtual m_5776_ : ()Z
    //   2455: ifne -> 2550
    //   2458: aload #39
    //   2460: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2463: ifnull -> 2550
    //   2466: aload #39
    //   2468: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2471: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2474: new net/minecraft/commands/CommandSourceStack
    //   2477: dup
    //   2478: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2481: aload #39
    //   2483: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2486: aload #39
    //   2488: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2491: aload #39
    //   2493: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2496: instanceof net/minecraft/server/level/ServerLevel
    //   2499: ifeq -> 2513
    //   2502: aload #39
    //   2504: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2507: checkcast net/minecraft/server/level/ServerLevel
    //   2510: goto -> 2514
    //   2513: aconst_null
    //   2514: iconst_4
    //   2515: aload #39
    //   2517: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2520: invokeinterface getString : ()Ljava/lang/String;
    //   2525: aload #39
    //   2527: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2530: aload #39
    //   2532: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2535: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2538: aload #39
    //   2540: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2543: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2546: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2549: pop
    //   2550: aload #38
    //   2552: astore #39
    //   2554: aload #39
    //   2556: aload #7
    //   2558: invokevirtual m_146908_ : ()F
    //   2561: invokevirtual m_146922_ : (F)V
    //   2564: aload #39
    //   2566: aload #7
    //   2568: invokevirtual m_146909_ : ()F
    //   2571: invokevirtual m_146926_ : (F)V
    //   2574: aload #39
    //   2576: aload #39
    //   2578: invokevirtual m_146908_ : ()F
    //   2581: invokevirtual m_5618_ : (F)V
    //   2584: aload #39
    //   2586: aload #39
    //   2588: invokevirtual m_146908_ : ()F
    //   2591: invokevirtual m_5616_ : (F)V
    //   2594: aload #39
    //   2596: aload #39
    //   2598: invokevirtual m_146908_ : ()F
    //   2601: putfield f_19859_ : F
    //   2604: aload #39
    //   2606: aload #39
    //   2608: invokevirtual m_146909_ : ()F
    //   2611: putfield f_19860_ : F
    //   2614: aload #39
    //   2616: instanceof net/minecraft/world/entity/LivingEntity
    //   2619: ifeq -> 2649
    //   2622: aload #39
    //   2624: checkcast net/minecraft/world/entity/LivingEntity
    //   2627: astore #40
    //   2629: aload #40
    //   2631: aload #40
    //   2633: invokevirtual m_146908_ : ()F
    //   2636: putfield f_20884_ : F
    //   2639: aload #40
    //   2641: aload #40
    //   2643: invokevirtual m_146908_ : ()F
    //   2646: putfield f_20886_ : F
    //   2649: aload #38
    //   2651: instanceof net/minecraft/world/entity/LivingEntity
    //   2654: ifeq -> 2691
    //   2657: aload #38
    //   2659: checkcast net/minecraft/world/entity/LivingEntity
    //   2662: astore #39
    //   2664: aload #39
    //   2666: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2669: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2672: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2675: ifeq -> 2691
    //   2678: aload #39
    //   2680: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2683: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2686: dload #17
    //   2688: invokevirtual m_22100_ : (D)V
    //   2691: aload #38
    //   2693: instanceof net/minecraft/world/entity/LivingEntity
    //   2696: ifeq -> 2714
    //   2699: aload #38
    //   2701: checkcast net/minecraft/world/entity/LivingEntity
    //   2704: astore #39
    //   2706: aload #39
    //   2708: dload #17
    //   2710: d2f
    //   2711: invokevirtual m_21153_ : (F)V
    //   2714: aload #38
    //   2716: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2719: ldc 'cnt6'
    //   2721: aload #7
    //   2723: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2726: ldc 'cnt6'
    //   2728: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2731: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2734: aload #38
    //   2736: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2739: ldc_w 'x_power'
    //   2742: aload #7
    //   2744: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2747: getfield f_82479_ : D
    //   2750: ldc2_w 3.0
    //   2753: dmul
    //   2754: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2757: aload #38
    //   2759: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2762: ldc_w 'y_power'
    //   2765: aload #7
    //   2767: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2770: getfield f_82480_ : D
    //   2773: ldc2_w 3.0
    //   2776: dmul
    //   2777: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2780: aload #38
    //   2782: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2785: ldc_w 'z_power'
    //   2788: aload #7
    //   2790: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2793: getfield f_82481_ : D
    //   2796: ldc2_w 3.0
    //   2799: dmul
    //   2800: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2803: aload #38
    //   2805: instanceof net/minecraft/world/entity/LivingEntity
    //   2808: ifeq -> 2875
    //   2811: aload #38
    //   2813: checkcast net/minecraft/world/entity/LivingEntity
    //   2816: astore #39
    //   2818: aload #39
    //   2820: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2823: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2826: invokevirtual get : ()Ljava/lang/Object;
    //   2829: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2832: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2835: ifeq -> 2875
    //   2838: aload #39
    //   2840: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2843: invokevirtual get : ()Ljava/lang/Object;
    //   2846: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2849: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2852: ldc2_w 2.0
    //   2855: dconst_1
    //   2856: ldc2_w 0.2
    //   2859: aload #7
    //   2861: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2864: ldc 'cnt6'
    //   2866: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2869: dmul
    //   2870: dadd
    //   2871: dmul
    //   2872: invokevirtual m_22100_ : (D)V
    //   2875: aload #37
    //   2877: aload #38
    //   2879: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2882: pop
    //   2883: aload #7
    //   2885: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2888: ldc_w 'cnt3'
    //   2891: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2894: ldc2_w 10.0
    //   2897: dcmpl
    //   2898: ifle -> 2913
    //   2901: aload #7
    //   2903: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2906: ldc_w 'skill'
    //   2909: dconst_0
    //   2910: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2913: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #42	-> 0
    //   #43	-> 5
    //   #44	-> 6
    //   #45	-> 9
    //   #46	-> 12
    //   #47	-> 15
    //   #48	-> 18
    //   #49	-> 21
    //   #50	-> 24
    //   #51	-> 27
    //   #52	-> 30
    //   #53	-> 33
    //   #54	-> 36
    //   #55	-> 39
    //   #56	-> 42
    //   #57	-> 45
    //   #58	-> 48
    //   #59	-> 51
    //   #60	-> 54
    //   #61	-> 76
    //   #62	-> 94
    //   #63	-> 101
    //   #64	-> 118
    //   #65	-> 133
    //   #66	-> 146
    //   #67	-> 154
    //   #69	-> 196
    //   #73	-> 232
    //   #74	-> 262
    //   #75	-> 271
    //   #76	-> 298
    //   #77	-> 358
    //   #74	-> 388
    //   #79	-> 391
    //   #80	-> 396
    //   #81	-> 406
    //   #82	-> 464
    //   #83	-> 522
    //   #85	-> 580
    //   #86	-> 595
    //   #87	-> 627
    //   #88	-> 658
    //   #89	-> 665
    //   #90	-> 703
    //   #91	-> 706
    //   #92	-> 713
    //   #93	-> 720
    //   #94	-> 727
    //   #97	-> 730
    //   #99	-> 733
    //   #100	-> 738
    //   #102	-> 741
    //   #80	-> 749
    //   #104	-> 755
    //   #105	-> 768
    //   #106	-> 781
    //   #107	-> 794
    //   #108	-> 820
    //   #109	-> 857
    //   #110	-> 874
    //   #111	-> 904
    //   #112	-> 916
    //   #113	-> 928
    //   #114	-> 966
    //   #115	-> 1004
    //   #116	-> 1040
    //   #117	-> 1078
    //   #120	-> 1090
    //   #121	-> 1107
    //   #124	-> 1119
    //   #125	-> 1133
    //   #126	-> 1159
    //   #127	-> 1176
    //   #128	-> 1197
    //   #129	-> 1214
    //   #130	-> 1230
    //   #131	-> 1247
    //   #133	-> 1263
    //   #134	-> 1287
    //   #135	-> 1304
    //   #137	-> 1328
    //   #139	-> 1336
    //   #140	-> 1367
    //   #149	-> 1388
    //   #150	-> 1405
    //   #152	-> 1415
    //   #154	-> 1422
    //   #155	-> 1445
    //   #156	-> 1453
    //   #157	-> 1464
    //   #158	-> 1479
    //   #159	-> 1485
    //   #160	-> 1497
    //   #161	-> 1528
    //   #162	-> 1557
    //   #163	-> 1588
    //   #164	-> 1606
    //   #165	-> 1623
    //   #166	-> 1686
    //   #165	-> 1743
    //   #156	-> 1746
    //   #169	-> 1755
    //   #170	-> 1768
    //   #171	-> 1781
    //   #172	-> 1794
    //   #173	-> 1818
    //   #174	-> 1834
    //   #175	-> 1858
    //   #176	-> 1893
    //   #177	-> 1913
    //   #178	-> 1919
    //   #179	-> 1930
    //   #180	-> 1941
    //   #182	-> 1952
    //   #183	-> 1974
    //   #185	-> 1986
    //   #186	-> 2001
    //   #189	-> 2010
    //   #190	-> 2026
    //   #191	-> 2038
    //   #192	-> 2051
    //   #193	-> 2104
    //   #194	-> 2117
    //   #195	-> 2125
    //   #197	-> 2170
    //   #200	-> 2209
    //   #201	-> 2222
    //   #202	-> 2230
    //   #204	-> 2276
    //   #207	-> 2316
    //   #208	-> 2366
    //   #209	-> 2379
    //   #210	-> 2411
    //   #211	-> 2416
    //   #212	-> 2436
    //   #214	-> 2443
    //   #215	-> 2447
    //   #216	-> 2466
    //   #217	-> 2517
    //   #216	-> 2546
    //   #221	-> 2550
    //   #222	-> 2554
    //   #223	-> 2564
    //   #224	-> 2574
    //   #225	-> 2584
    //   #226	-> 2594
    //   #227	-> 2604
    //   #228	-> 2614
    //   #229	-> 2629
    //   #230	-> 2639
    //   #233	-> 2649
    //   #234	-> 2678
    //   #235	-> 2691
    //   #236	-> 2706
    //   #237	-> 2714
    //   #238	-> 2734
    //   #239	-> 2757
    //   #240	-> 2780
    //   #241	-> 2803
    //   #242	-> 2838
    //   #243	-> 2875
    //   #247	-> 2883
    //   #248	-> 2901
    //   #251	-> 2913
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   146	86	37	_level	Lnet/minecraft/world/level/Level;
    //   247	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   286	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   313	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   340	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   373	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   658	72	41	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   595	138	38	_center	Lnet/minecraft/world/phys/Vec3;
    //   627	106	39	_entfound	Ljava/util/List;
    //   399	356	37	index0	I
    //   809	48	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   889	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   943	8	38	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   981	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1019	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1055	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1189	25	37	_level	Lnet/minecraft/world/level/Level;
    //   1367	21	37	_setval	D
    //   1456	296	37	index1	I
    //   1873	40	37	_livingEntity75	Lnet/minecraft/world/entity/LivingEntity;
    //   1974	9	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2001	9	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2051	53	37	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2117	92	37	_level	Lnet/minecraft/world/level/Level;
    //   2222	94	37	_level	Lnet/minecraft/world/level/Level;
    //   2333	25	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2447	103	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   2629	20	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2554	95	39	_ent	Lnet/minecraft/world/entity/Entity;
    //   2664	27	39	_livingEntity97	Lnet/minecraft/world/entity/LivingEntity;
    //   2706	8	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2818	57	39	_livingEntity114	Lnet/minecraft/world/entity/LivingEntity;
    //   2411	472	38	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2379	504	37	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	2914	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2914	1	x	D
    //   0	2914	3	y	D
    //   0	2914	5	z	D
    //   0	2914	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	2905	8	rotate	Z
    //   12	2902	9	SUCCESS	Z
    //   15	2899	10	logic_a	Z
    //   18	2896	11	x_pos	D
    //   21	2893	13	y_pos	D
    //   24	2890	15	z_pos	D
    //   27	2887	17	HP	D
    //   30	2884	19	yaw	D
    //   33	2881	21	pitch	D
    //   36	2878	23	CNT6	D
    //   39	2875	25	damage	D
    //   42	2872	27	picth	D
    //   45	2869	29	dis	D
    //   48	2866	31	range	D
    //   51	2863	33	distance	D
    //   54	2860	35	height	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   627	106	39	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WindScytheTornadeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */