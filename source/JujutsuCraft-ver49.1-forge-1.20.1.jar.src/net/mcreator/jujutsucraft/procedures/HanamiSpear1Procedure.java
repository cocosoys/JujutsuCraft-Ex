package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class HanamiSpear1Procedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: dconst_0
    //   11: dstore #6
    //   13: dconst_0
    //   14: dstore #8
    //   16: dconst_0
    //   17: dstore #10
    //   19: dconst_0
    //   20: dstore #12
    //   22: dconst_0
    //   23: dstore #14
    //   25: dconst_0
    //   26: dstore #16
    //   28: dconst_0
    //   29: dstore #18
    //   31: dconst_0
    //   32: dstore #20
    //   34: dconst_0
    //   35: dstore #22
    //   37: dconst_0
    //   38: dstore #24
    //   40: dconst_0
    //   41: dstore #26
    //   43: dconst_0
    //   44: dstore #28
    //   46: dconst_0
    //   47: dstore #30
    //   49: iconst_0
    //   50: istore #32
    //   52: aload_1
    //   53: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   56: ldc 'cnt2'
    //   58: aload_1
    //   59: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   62: ldc 'cnt2'
    //   64: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   67: dconst_1
    //   68: dadd
    //   69: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   72: aload_1
    //   73: instanceof net/minecraft/world/entity/LivingEntity
    //   76: ifeq -> 131
    //   79: aload_1
    //   80: checkcast net/minecraft/world/entity/LivingEntity
    //   83: astore #33
    //   85: aload #33
    //   87: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   90: invokevirtual m_5776_ : ()Z
    //   93: ifne -> 131
    //   96: aload #33
    //   98: new net/minecraft/world/effect/MobEffectInstance
    //   101: dup
    //   102: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   105: invokevirtual get : ()Ljava/lang/Object;
    //   108: checkcast net/minecraft/world/effect/MobEffect
    //   111: aload_1
    //   112: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   115: ldc 'COOLDOWN_TICKS'
    //   117: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   120: d2i
    //   121: iconst_0
    //   122: iconst_0
    //   123: iconst_0
    //   124: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   127: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   130: pop
    //   131: aload_1
    //   132: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   135: ldc 'cnt1'
    //   137: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   140: dconst_0
    //   141: dcmpg
    //   142: ifgt -> 873
    //   145: aload_1
    //   146: invokevirtual m_146908_ : ()F
    //   149: ldc 90.0
    //   151: fadd
    //   152: f2d
    //   153: invokestatic toRadians : (D)D
    //   156: dstore #18
    //   158: aload_1
    //   159: invokevirtual m_146909_ : ()F
    //   162: f2d
    //   163: invokestatic toRadians : (D)D
    //   166: dstore #8
    //   168: aload_1
    //   169: invokevirtual m_20185_ : ()D
    //   172: dload #18
    //   174: invokestatic cos : (D)D
    //   177: dload #8
    //   179: invokestatic cos : (D)D
    //   182: dmul
    //   183: ldc2_w 1.5
    //   186: aload_1
    //   187: invokevirtual m_20205_ : ()F
    //   190: f2d
    //   191: dadd
    //   192: dmul
    //   193: dadd
    //   194: dstore #10
    //   196: aload_1
    //   197: invokevirtual m_20186_ : ()D
    //   200: aload_1
    //   201: invokevirtual m_20206_ : ()F
    //   204: f2d
    //   205: ldc2_w 0.6
    //   208: dmul
    //   209: dadd
    //   210: dload #8
    //   212: invokestatic sin : (D)D
    //   215: ldc2_w -1.0
    //   218: dmul
    //   219: ldc2_w 1.5
    //   222: aload_1
    //   223: invokevirtual m_20205_ : ()F
    //   226: f2d
    //   227: dadd
    //   228: dmul
    //   229: dadd
    //   230: dstore #28
    //   232: aload_1
    //   233: invokevirtual m_20189_ : ()D
    //   236: dload #18
    //   238: invokestatic sin : (D)D
    //   241: dload #8
    //   243: invokestatic cos : (D)D
    //   246: dmul
    //   247: ldc2_w 1.5
    //   250: aload_1
    //   251: invokevirtual m_20205_ : ()F
    //   254: f2d
    //   255: dadd
    //   256: dmul
    //   257: dadd
    //   258: dstore #12
    //   260: aload_1
    //   261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   264: ldc 'cnt6'
    //   266: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   269: ldc2_w 5.0
    //   272: dcmpl
    //   273: iflt -> 320
    //   276: aload_0
    //   277: instanceof net/minecraft/server/level/ServerLevel
    //   280: ifeq -> 317
    //   283: aload_0
    //   284: checkcast net/minecraft/server/level/ServerLevel
    //   287: astore #33
    //   289: aload #33
    //   291: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   294: dload #10
    //   296: dload #28
    //   298: dload #12
    //   300: iconst_2
    //   301: ldc2_w 0.1
    //   304: ldc2_w 0.1
    //   307: ldc2_w 0.1
    //   310: ldc2_w 0.2
    //   313: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   316: pop
    //   317: goto -> 611
    //   320: aload_1
    //   321: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   324: ldc 'cnt6'
    //   326: aload_1
    //   327: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   330: ldc 'cnt6'
    //   332: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   335: ldc2_w 0.1
    //   338: dadd
    //   339: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   342: aload_1
    //   343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   346: ldc 'cnt6'
    //   348: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   351: ldc2_w 5.0
    //   354: dcmpl
    //   355: iflt -> 516
    //   358: aload_1
    //   359: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   362: ldc 'cnt6'
    //   364: ldc2_w 5.0
    //   367: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   370: aload_0
    //   371: instanceof net/minecraft/server/level/ServerLevel
    //   374: ifeq -> 412
    //   377: aload_0
    //   378: checkcast net/minecraft/server/level/ServerLevel
    //   381: astore #33
    //   383: aload #33
    //   385: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   388: dload #10
    //   390: dload #28
    //   392: dload #12
    //   394: bipush #10
    //   396: ldc2_w 0.1
    //   399: ldc2_w 0.1
    //   402: ldc2_w 0.1
    //   405: ldc2_w 0.5
    //   408: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   411: pop
    //   412: aload_0
    //   413: instanceof net/minecraft/world/level/Level
    //   416: ifeq -> 513
    //   419: aload_0
    //   420: checkcast net/minecraft/world/level/Level
    //   423: astore #33
    //   425: aload #33
    //   427: invokevirtual m_5776_ : ()Z
    //   430: ifne -> 476
    //   433: aload #33
    //   435: aconst_null
    //   436: dload #10
    //   438: dload #28
    //   440: dload #12
    //   442: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   445: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   448: new net/minecraft/resources/ResourceLocation
    //   451: dup
    //   452: ldc 'entity.generic.explode'
    //   454: invokespecial <init> : (Ljava/lang/String;)V
    //   457: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   462: checkcast net/minecraft/sounds/SoundEvent
    //   465: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   468: fconst_1
    //   469: fconst_1
    //   470: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   473: goto -> 513
    //   476: aload #33
    //   478: dload #10
    //   480: dload #28
    //   482: dload #12
    //   484: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   487: new net/minecraft/resources/ResourceLocation
    //   490: dup
    //   491: ldc 'entity.generic.explode'
    //   493: invokespecial <init> : (Ljava/lang/String;)V
    //   496: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   501: checkcast net/minecraft/sounds/SoundEvent
    //   504: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   507: fconst_1
    //   508: fconst_1
    //   509: iconst_0
    //   510: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   513: goto -> 557
    //   516: aload_0
    //   517: instanceof net/minecraft/server/level/ServerLevel
    //   520: ifeq -> 557
    //   523: aload_0
    //   524: checkcast net/minecraft/server/level/ServerLevel
    //   527: astore #33
    //   529: aload #33
    //   531: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   534: dload #10
    //   536: dload #28
    //   538: dload #12
    //   540: iconst_2
    //   541: ldc2_w 0.1
    //   544: ldc2_w 0.1
    //   547: ldc2_w 0.1
    //   550: ldc2_w 0.1
    //   553: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   556: pop
    //   557: aload_1
    //   558: instanceof net/minecraft/world/entity/player/Player
    //   561: ifeq -> 611
    //   564: aload_1
    //   565: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   568: aconst_null
    //   569: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   572: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   575: dup
    //   576: invokespecial <init> : ()V
    //   579: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   582: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   585: getfield PlayerCursePowerChange : D
    //   588: dconst_1
    //   589: dsub
    //   590: dstore #33
    //   592: aload_1
    //   593: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   596: aconst_null
    //   597: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   600: dload #33
    //   602: aload_1
    //   603: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   608: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   611: aload_1
    //   612: instanceof net/minecraft/world/entity/Mob
    //   615: ifeq -> 632
    //   618: aload_1
    //   619: checkcast net/minecraft/world/entity/Mob
    //   622: astore #33
    //   624: aload #33
    //   626: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   629: goto -> 633
    //   632: aconst_null
    //   633: instanceof net/minecraft/world/entity/LivingEntity
    //   636: ifeq -> 839
    //   639: aload_1
    //   640: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   643: ldc 'PRESS_Z'
    //   645: iconst_0
    //   646: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   649: aload_0
    //   650: aload_1
    //   651: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   654: ldc2_w 8.0
    //   657: dcmpl
    //   658: ifle -> 813
    //   661: aload_1
    //   662: instanceof net/minecraft/world/entity/Mob
    //   665: ifeq -> 682
    //   668: aload_1
    //   669: checkcast net/minecraft/world/entity/Mob
    //   672: astore #34
    //   674: aload #34
    //   676: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   679: goto -> 683
    //   682: aconst_null
    //   683: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   686: ldc_w 'skill'
    //   689: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   692: dconst_0
    //   693: dcmpl
    //   694: ifeq -> 803
    //   697: aload_1
    //   698: instanceof net/minecraft/world/entity/Mob
    //   701: ifeq -> 718
    //   704: aload_1
    //   705: checkcast net/minecraft/world/entity/Mob
    //   708: astore #35
    //   710: aload #35
    //   712: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   715: goto -> 719
    //   718: aconst_null
    //   719: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   722: ldc_w 'skill'
    //   725: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   728: dconst_0
    //   729: dcmpl
    //   730: ifeq -> 767
    //   733: aload_1
    //   734: instanceof net/minecraft/world/entity/Mob
    //   737: ifeq -> 754
    //   740: aload_1
    //   741: checkcast net/minecraft/world/entity/Mob
    //   744: astore #36
    //   746: aload #36
    //   748: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   751: goto -> 755
    //   754: aconst_null
    //   755: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   758: ldc_w 'attack'
    //   761: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   764: ifne -> 803
    //   767: aload_1
    //   768: instanceof net/minecraft/world/entity/Mob
    //   771: ifeq -> 788
    //   774: aload_1
    //   775: checkcast net/minecraft/world/entity/Mob
    //   778: astore #37
    //   780: aload #37
    //   782: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   785: goto -> 789
    //   788: aconst_null
    //   789: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   792: ldc_w 'Damage'
    //   795: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   798: dconst_0
    //   799: dcmpl
    //   800: ifne -> 813
    //   803: aload_1
    //   804: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   807: ldc 'PRESS_Z'
    //   809: iconst_1
    //   810: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   813: aload_1
    //   814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   817: ldc 'cnt6'
    //   819: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   822: ldc2_w 5.0
    //   825: dcmpl
    //   826: iflt -> 839
    //   829: aload_1
    //   830: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   833: ldc 'PRESS_Z'
    //   835: iconst_0
    //   836: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   839: aload_1
    //   840: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   843: ldc 'PRESS_Z'
    //   845: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   848: ifeq -> 873
    //   851: aload_1
    //   852: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   855: ldc 'cnt2'
    //   857: aload_1
    //   858: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   861: ldc 'cnt2'
    //   863: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   866: dconst_0
    //   867: invokestatic min : (DD)D
    //   870: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   873: aload_1
    //   874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   877: ldc 'cnt2'
    //   879: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   882: dconst_0
    //   883: dcmpl
    //   884: ifle -> 2931
    //   887: aload_1
    //   888: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   891: ldc 'cnt2'
    //   893: ldc2_w -3.0
    //   896: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   899: aload_1
    //   900: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   903: ldc 'cnt1'
    //   905: aload_1
    //   906: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   909: ldc 'cnt1'
    //   911: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   914: dconst_1
    //   915: dadd
    //   916: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   919: aload_1
    //   920: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   923: ldc 'cnt1'
    //   925: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   928: dconst_1
    //   929: dcmpl
    //   930: ifne -> 997
    //   933: aload_1
    //   934: instanceof net/minecraft/world/entity/LivingEntity
    //   937: ifeq -> 955
    //   940: aload_1
    //   941: checkcast net/minecraft/world/entity/LivingEntity
    //   944: astore #33
    //   946: aload #33
    //   948: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   951: iconst_1
    //   952: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   955: aload_1
    //   956: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   959: ldc_w 'x_pos'
    //   962: aload_1
    //   963: invokevirtual m_20185_ : ()D
    //   966: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   969: aload_1
    //   970: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   973: ldc_w 'y_pos'
    //   976: aload_1
    //   977: invokevirtual m_20186_ : ()D
    //   980: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   983: aload_1
    //   984: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   987: ldc_w 'z_pos'
    //   990: aload_1
    //   991: invokevirtual m_20189_ : ()D
    //   994: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   997: aload_1
    //   998: instanceof net/minecraft/world/entity/Mob
    //   1001: ifeq -> 1018
    //   1004: aload_1
    //   1005: checkcast net/minecraft/world/entity/Mob
    //   1008: astore #33
    //   1010: aload #33
    //   1012: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1015: goto -> 1019
    //   1018: aconst_null
    //   1019: instanceof net/minecraft/world/entity/LivingEntity
    //   1022: ifeq -> 1140
    //   1025: aload_1
    //   1026: instanceof net/minecraft/world/entity/Mob
    //   1029: ifeq -> 1046
    //   1032: aload_1
    //   1033: checkcast net/minecraft/world/entity/Mob
    //   1036: astore #34
    //   1038: aload #34
    //   1040: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1043: goto -> 1047
    //   1046: aconst_null
    //   1047: invokevirtual m_20185_ : ()D
    //   1050: dstore #4
    //   1052: aload_1
    //   1053: instanceof net/minecraft/world/entity/Mob
    //   1056: ifeq -> 1073
    //   1059: aload_1
    //   1060: checkcast net/minecraft/world/entity/Mob
    //   1063: astore #35
    //   1065: aload #35
    //   1067: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1070: goto -> 1074
    //   1073: aconst_null
    //   1074: invokevirtual m_20186_ : ()D
    //   1077: aload_1
    //   1078: instanceof net/minecraft/world/entity/Mob
    //   1081: ifeq -> 1098
    //   1084: aload_1
    //   1085: checkcast net/minecraft/world/entity/Mob
    //   1088: astore #34
    //   1090: aload #34
    //   1092: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1095: goto -> 1099
    //   1098: aconst_null
    //   1099: invokevirtual m_20206_ : ()F
    //   1102: f2d
    //   1103: ldc2_w 0.5
    //   1106: dmul
    //   1107: dadd
    //   1108: dstore #14
    //   1110: aload_1
    //   1111: instanceof net/minecraft/world/entity/Mob
    //   1114: ifeq -> 1131
    //   1117: aload_1
    //   1118: checkcast net/minecraft/world/entity/Mob
    //   1121: astore #34
    //   1123: aload #34
    //   1125: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1128: goto -> 1132
    //   1131: aconst_null
    //   1132: invokevirtual m_20189_ : ()D
    //   1135: dstore #16
    //   1137: goto -> 1302
    //   1140: aload_1
    //   1141: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1144: new net/minecraft/world/level/ClipContext
    //   1147: dup
    //   1148: aload_1
    //   1149: fconst_1
    //   1150: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1153: aload_1
    //   1154: fconst_1
    //   1155: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1158: aload_1
    //   1159: fconst_1
    //   1160: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1163: ldc2_w 48.0
    //   1166: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1169: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1172: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1175: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1178: aload_1
    //   1179: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1182: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1185: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1188: invokevirtual m_123341_ : ()I
    //   1191: i2d
    //   1192: dstore #4
    //   1194: aload_1
    //   1195: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1198: new net/minecraft/world/level/ClipContext
    //   1201: dup
    //   1202: aload_1
    //   1203: fconst_1
    //   1204: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1207: aload_1
    //   1208: fconst_1
    //   1209: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1212: aload_1
    //   1213: fconst_1
    //   1214: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1217: ldc2_w 48.0
    //   1220: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1223: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1226: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1229: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1232: aload_1
    //   1233: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1236: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1239: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1242: invokevirtual m_123342_ : ()I
    //   1245: i2d
    //   1246: dstore #14
    //   1248: aload_1
    //   1249: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1252: new net/minecraft/world/level/ClipContext
    //   1255: dup
    //   1256: aload_1
    //   1257: fconst_1
    //   1258: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1261: aload_1
    //   1262: fconst_1
    //   1263: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1266: aload_1
    //   1267: fconst_1
    //   1268: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1271: ldc2_w 48.0
    //   1274: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1277: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1280: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1283: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1286: aload_1
    //   1287: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1290: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1293: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1296: invokevirtual m_123343_ : ()I
    //   1299: i2d
    //   1300: dstore #16
    //   1302: dload #4
    //   1304: aload_1
    //   1305: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1308: ldc_w 'x_pos'
    //   1311: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1314: dsub
    //   1315: dstore #24
    //   1317: dload #14
    //   1319: aload_1
    //   1320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1323: ldc_w 'y_pos'
    //   1326: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1329: dsub
    //   1330: dstore #20
    //   1332: dload #16
    //   1334: aload_1
    //   1335: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1338: ldc_w 'z_pos'
    //   1341: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1344: dsub
    //   1345: dstore #22
    //   1347: dload #24
    //   1349: ldc2_w 2.0
    //   1352: invokestatic pow : (DD)D
    //   1355: dload #20
    //   1357: ldc2_w 2.0
    //   1360: invokestatic pow : (DD)D
    //   1363: dadd
    //   1364: dload #22
    //   1366: ldc2_w 2.0
    //   1369: invokestatic pow : (DD)D
    //   1372: dadd
    //   1373: invokestatic sqrt : (D)D
    //   1376: dstore #6
    //   1378: dload #6
    //   1380: dconst_0
    //   1381: dcmpl
    //   1382: ifle -> 1406
    //   1385: dload #24
    //   1387: dload #6
    //   1389: ddiv
    //   1390: dstore #24
    //   1392: dload #20
    //   1394: dload #6
    //   1396: ddiv
    //   1397: dstore #20
    //   1399: dload #22
    //   1401: dload #6
    //   1403: ddiv
    //   1404: dstore #22
    //   1406: iconst_0
    //   1407: istore #33
    //   1409: iload #33
    //   1411: ldc2_w 5.0
    //   1414: dconst_1
    //   1415: aload_1
    //   1416: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1419: ldc 'cnt6'
    //   1421: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1424: ldc2_w 0.2
    //   1427: dmul
    //   1428: dadd
    //   1429: dmul
    //   1430: d2i
    //   1431: if_icmpge -> 1509
    //   1434: aload_1
    //   1435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1438: ldc_w 'x_pos'
    //   1441: aload_1
    //   1442: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1445: ldc_w 'x_pos'
    //   1448: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1451: dload #24
    //   1453: dadd
    //   1454: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1457: aload_1
    //   1458: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1461: ldc_w 'y_pos'
    //   1464: aload_1
    //   1465: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1468: ldc_w 'y_pos'
    //   1471: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1474: dload #20
    //   1476: dadd
    //   1477: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1480: aload_1
    //   1481: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1484: ldc_w 'z_pos'
    //   1487: aload_1
    //   1488: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1491: ldc_w 'z_pos'
    //   1494: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1497: dload #22
    //   1499: dadd
    //   1500: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1503: iinc #33, 1
    //   1506: goto -> 1409
    //   1509: aload_0
    //   1510: aload_1
    //   1511: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1514: ldc_w 'x_pos'
    //   1517: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1520: aload_1
    //   1521: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1524: ldc_w 'y_pos'
    //   1527: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1530: aload_1
    //   1531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1534: ldc_w 'z_pos'
    //   1537: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1540: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1543: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1548: invokevirtual m_60815_ : ()Z
    //   1551: ifne -> 1612
    //   1554: aload_0
    //   1555: aload_1
    //   1556: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1559: ldc_w 'x_pos'
    //   1562: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1565: aload_1
    //   1566: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1569: ldc_w 'y_pos'
    //   1572: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1575: aload_1
    //   1576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1579: ldc_w 'z_pos'
    //   1582: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1585: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1588: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1593: new net/minecraft/resources/ResourceLocation
    //   1596: dup
    //   1597: ldc_w 'jujutsucraft:barrier'
    //   1600: invokespecial <init> : (Ljava/lang/String;)V
    //   1603: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1606: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1609: ifeq -> 1754
    //   1612: iconst_0
    //   1613: istore #33
    //   1615: iload #33
    //   1617: sipush #255
    //   1620: if_icmpge -> 1754
    //   1623: aload_0
    //   1624: aload_1
    //   1625: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1628: ldc_w 'x_pos'
    //   1631: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1634: aload_1
    //   1635: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1638: ldc_w 'y_pos'
    //   1641: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1644: aload_1
    //   1645: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1648: ldc_w 'z_pos'
    //   1651: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1654: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1657: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1662: invokevirtual m_60815_ : ()Z
    //   1665: ifne -> 1726
    //   1668: aload_0
    //   1669: aload_1
    //   1670: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1673: ldc_w 'x_pos'
    //   1676: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1679: aload_1
    //   1680: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1683: ldc_w 'y_pos'
    //   1686: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1689: aload_1
    //   1690: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1693: ldc_w 'z_pos'
    //   1696: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1699: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1702: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1707: new net/minecraft/resources/ResourceLocation
    //   1710: dup
    //   1711: ldc_w 'jujutsucraft:barrier'
    //   1714: invokespecial <init> : (Ljava/lang/String;)V
    //   1717: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1720: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1723: ifeq -> 1754
    //   1726: aload_1
    //   1727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1730: ldc_w 'y_pos'
    //   1733: aload_1
    //   1734: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1737: ldc_w 'y_pos'
    //   1740: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1743: dconst_1
    //   1744: dadd
    //   1745: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1748: iinc #33, 1
    //   1751: goto -> 1615
    //   1754: iconst_0
    //   1755: istore #33
    //   1757: iload #33
    //   1759: sipush #255
    //   1762: if_icmpge -> 1939
    //   1765: aload_0
    //   1766: aload_1
    //   1767: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1770: ldc_w 'x_pos'
    //   1773: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1776: aload_1
    //   1777: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1780: ldc_w 'y_pos'
    //   1783: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1786: aload_1
    //   1787: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1790: ldc_w 'z_pos'
    //   1793: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1796: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1799: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1804: invokevirtual m_60815_ : ()Z
    //   1807: ifne -> 1868
    //   1810: aload_0
    //   1811: aload_1
    //   1812: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1815: ldc_w 'x_pos'
    //   1818: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1821: aload_1
    //   1822: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1825: ldc_w 'y_pos'
    //   1828: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1831: aload_1
    //   1832: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1835: ldc_w 'z_pos'
    //   1838: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1841: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1844: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1849: new net/minecraft/resources/ResourceLocation
    //   1852: dup
    //   1853: ldc_w 'jujutsucraft:barrier'
    //   1856: invokespecial <init> : (Ljava/lang/String;)V
    //   1859: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1862: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1865: ifeq -> 1911
    //   1868: aload_1
    //   1869: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1872: ldc_w 'y_pos'
    //   1875: aload_1
    //   1876: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1879: ldc_w 'y_pos'
    //   1882: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1885: ldc2_w 3.5
    //   1888: dconst_1
    //   1889: aload_1
    //   1890: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1893: ldc 'cnt6'
    //   1895: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1898: ldc2_w 0.2
    //   1901: dmul
    //   1902: dadd
    //   1903: dmul
    //   1904: dsub
    //   1905: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1908: goto -> 1939
    //   1911: aload_1
    //   1912: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1915: ldc_w 'y_pos'
    //   1918: aload_1
    //   1919: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1922: ldc_w 'y_pos'
    //   1925: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1928: dconst_1
    //   1929: dsub
    //   1930: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1933: iinc #33, 1
    //   1936: goto -> 1757
    //   1939: ldc2_w 0.1
    //   1942: dstore #30
    //   1944: aload_1
    //   1945: invokevirtual m_146908_ : ()F
    //   1948: f2d
    //   1949: dstore #18
    //   1951: aload_1
    //   1952: invokevirtual m_146909_ : ()F
    //   1955: f2d
    //   1956: dstore #8
    //   1958: aload_1
    //   1959: invokevirtual m_146908_ : ()F
    //   1962: ldc 90.0
    //   1964: fadd
    //   1965: f2d
    //   1966: invokestatic toRadians : (D)D
    //   1969: dstore #26
    //   1971: aload_1
    //   1972: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1975: ldc_w 'x_pos'
    //   1978: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1981: dload #26
    //   1983: invokestatic cos : (D)D
    //   1986: dload #30
    //   1988: dmul
    //   1989: dadd
    //   1990: dstore #10
    //   1992: aload_1
    //   1993: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1996: ldc_w 'y_pos'
    //   1999: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2002: dload #30
    //   2004: ldc2_w 0.17
    //   2007: dmul
    //   2008: dsub
    //   2009: dstore #28
    //   2011: aload_1
    //   2012: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2015: ldc_w 'z_pos'
    //   2018: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2021: dload #26
    //   2023: invokestatic sin : (D)D
    //   2026: dload #30
    //   2028: dmul
    //   2029: dadd
    //   2030: dstore #12
    //   2032: iconst_0
    //   2033: istore #32
    //   2035: aload_1
    //   2036: astore #33
    //   2038: aload #33
    //   2040: dload #26
    //   2042: invokestatic toDegrees : (D)D
    //   2045: ldc2_w 90.0
    //   2048: dsub
    //   2049: d2f
    //   2050: invokevirtual m_146922_ : (F)V
    //   2053: aload #33
    //   2055: ldc_w -60.0
    //   2058: invokevirtual m_146926_ : (F)V
    //   2061: aload #33
    //   2063: aload #33
    //   2065: invokevirtual m_146908_ : ()F
    //   2068: invokevirtual m_5618_ : (F)V
    //   2071: aload #33
    //   2073: aload #33
    //   2075: invokevirtual m_146908_ : ()F
    //   2078: invokevirtual m_5616_ : (F)V
    //   2081: aload #33
    //   2083: aload #33
    //   2085: invokevirtual m_146908_ : ()F
    //   2088: putfield f_19859_ : F
    //   2091: aload #33
    //   2093: aload #33
    //   2095: invokevirtual m_146909_ : ()F
    //   2098: putfield f_19860_ : F
    //   2101: aload #33
    //   2103: instanceof net/minecraft/world/entity/LivingEntity
    //   2106: ifeq -> 2136
    //   2109: aload #33
    //   2111: checkcast net/minecraft/world/entity/LivingEntity
    //   2114: astore #34
    //   2116: aload #34
    //   2118: aload #34
    //   2120: invokevirtual m_146908_ : ()F
    //   2123: putfield f_20884_ : F
    //   2126: aload #34
    //   2128: aload #34
    //   2130: invokevirtual m_146908_ : ()F
    //   2133: putfield f_20886_ : F
    //   2136: aload_1
    //   2137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2140: ldc_w 'x_power'
    //   2143: aload_1
    //   2144: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2147: getfield f_82479_ : D
    //   2150: ldc2_w 3.0
    //   2153: dmul
    //   2154: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2157: aload_1
    //   2158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2161: ldc_w 'y_power'
    //   2164: aload_1
    //   2165: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2168: getfield f_82480_ : D
    //   2171: ldc2_w 3.0
    //   2174: dmul
    //   2175: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2178: aload_1
    //   2179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2182: ldc_w 'z_power'
    //   2185: aload_1
    //   2186: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2189: getfield f_82481_ : D
    //   2192: ldc2_w 3.0
    //   2195: dmul
    //   2196: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2199: aload_1
    //   2200: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2203: ldc_w 'x_power'
    //   2206: aload_1
    //   2207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2210: ldc_w 'x_power'
    //   2213: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2216: ldc2_w 3.0
    //   2219: ddiv
    //   2220: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2223: aload_1
    //   2224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2227: ldc_w 'y_power'
    //   2230: aload_1
    //   2231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2234: ldc_w 'y_power'
    //   2237: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2240: ldc2_w 3.0
    //   2243: ddiv
    //   2244: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2247: aload_1
    //   2248: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2251: ldc_w 'z_power'
    //   2254: aload_1
    //   2255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2258: ldc_w 'z_power'
    //   2261: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2264: ldc2_w 3.0
    //   2267: ddiv
    //   2268: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2271: aload_0
    //   2272: instanceof net/minecraft/server/level/ServerLevel
    //   2275: ifeq -> 2810
    //   2278: aload_0
    //   2279: checkcast net/minecraft/server/level/ServerLevel
    //   2282: astore #33
    //   2284: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.WOODEN_SPEAR_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2287: invokevirtual get : ()Ljava/lang/Object;
    //   2290: checkcast net/minecraft/world/entity/EntityType
    //   2293: aload #33
    //   2295: aconst_null
    //   2296: aconst_null
    //   2297: dload #10
    //   2299: dload #28
    //   2301: dload #12
    //   2303: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2306: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2309: iconst_0
    //   2310: iconst_0
    //   2311: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2314: astore #34
    //   2316: aload #34
    //   2318: ifnull -> 2810
    //   2321: aload #34
    //   2323: aload_0
    //   2324: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2329: invokeinterface m_188501_ : ()F
    //   2334: ldc_w 360.0
    //   2337: fmul
    //   2338: invokevirtual m_146922_ : (F)V
    //   2341: aload_1
    //   2342: aload #34
    //   2344: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2347: aload #34
    //   2349: astore #35
    //   2351: aload #35
    //   2353: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2356: invokevirtual m_5776_ : ()Z
    //   2359: ifne -> 2454
    //   2362: aload #35
    //   2364: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2367: ifnull -> 2454
    //   2370: aload #35
    //   2372: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2375: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2378: new net/minecraft/commands/CommandSourceStack
    //   2381: dup
    //   2382: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2385: aload #35
    //   2387: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2390: aload #35
    //   2392: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2395: aload #35
    //   2397: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2400: instanceof net/minecraft/server/level/ServerLevel
    //   2403: ifeq -> 2417
    //   2406: aload #35
    //   2408: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2411: checkcast net/minecraft/server/level/ServerLevel
    //   2414: goto -> 2418
    //   2417: aconst_null
    //   2418: iconst_4
    //   2419: aload #35
    //   2421: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2424: invokeinterface getString : ()Ljava/lang/String;
    //   2429: aload #35
    //   2431: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2434: aload #35
    //   2436: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2439: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2442: aload #35
    //   2444: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2447: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2450: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2453: pop
    //   2454: aload #34
    //   2456: astore #35
    //   2458: aload #35
    //   2460: aload_1
    //   2461: invokevirtual m_146908_ : ()F
    //   2464: invokevirtual m_146922_ : (F)V
    //   2467: aload #35
    //   2469: aload_1
    //   2470: invokevirtual m_146909_ : ()F
    //   2473: invokevirtual m_146926_ : (F)V
    //   2476: aload #35
    //   2478: aload #35
    //   2480: invokevirtual m_146908_ : ()F
    //   2483: invokevirtual m_5618_ : (F)V
    //   2486: aload #35
    //   2488: aload #35
    //   2490: invokevirtual m_146908_ : ()F
    //   2493: invokevirtual m_5616_ : (F)V
    //   2496: aload #35
    //   2498: aload #35
    //   2500: invokevirtual m_146908_ : ()F
    //   2503: putfield f_19859_ : F
    //   2506: aload #35
    //   2508: aload #35
    //   2510: invokevirtual m_146909_ : ()F
    //   2513: putfield f_19860_ : F
    //   2516: aload #35
    //   2518: instanceof net/minecraft/world/entity/LivingEntity
    //   2521: ifeq -> 2551
    //   2524: aload #35
    //   2526: checkcast net/minecraft/world/entity/LivingEntity
    //   2529: astore #36
    //   2531: aload #36
    //   2533: aload #36
    //   2535: invokevirtual m_146908_ : ()F
    //   2538: putfield f_20884_ : F
    //   2541: aload #36
    //   2543: aload #36
    //   2545: invokevirtual m_146908_ : ()F
    //   2548: putfield f_20886_ : F
    //   2551: aload #34
    //   2553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2556: ldc 'cnt6'
    //   2558: aload_1
    //   2559: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2562: ldc 'cnt6'
    //   2564: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2567: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2570: aload #34
    //   2572: instanceof net/minecraft/world/entity/LivingEntity
    //   2575: ifeq -> 2656
    //   2578: aload #34
    //   2580: checkcast net/minecraft/world/entity/LivingEntity
    //   2583: astore #35
    //   2585: aload #35
    //   2587: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2590: invokevirtual m_5776_ : ()Z
    //   2593: ifne -> 2656
    //   2596: aload #35
    //   2598: new net/minecraft/world/effect/MobEffectInstance
    //   2601: dup
    //   2602: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2605: ldc_w 2147483647
    //   2608: aload_1
    //   2609: instanceof net/minecraft/world/entity/LivingEntity
    //   2612: ifeq -> 2646
    //   2615: aload_1
    //   2616: checkcast net/minecraft/world/entity/LivingEntity
    //   2619: astore #36
    //   2621: aload #36
    //   2623: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2626: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2629: ifeq -> 2646
    //   2632: aload #36
    //   2634: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   2637: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2640: invokevirtual m_19564_ : ()I
    //   2643: goto -> 2647
    //   2646: iconst_0
    //   2647: iconst_0
    //   2648: iconst_0
    //   2649: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2652: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2655: pop
    //   2656: aload #34
    //   2658: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2661: ldc_w 'x_power'
    //   2664: aload_1
    //   2665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2668: ldc_w 'x_power'
    //   2671: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2674: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2677: aload #34
    //   2679: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2682: ldc_w 'y_power'
    //   2685: aload_1
    //   2686: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2689: ldc_w 'y_power'
    //   2692: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2695: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2698: aload #34
    //   2700: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2703: ldc_w 'z_power'
    //   2706: aload_1
    //   2707: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2710: ldc_w 'z_power'
    //   2713: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2716: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2719: aload #34
    //   2721: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2724: ldc_w 'move'
    //   2727: dconst_0
    //   2728: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2731: aload #34
    //   2733: instanceof net/minecraft/world/entity/LivingEntity
    //   2736: ifeq -> 2802
    //   2739: aload #34
    //   2741: checkcast net/minecraft/world/entity/LivingEntity
    //   2744: astore #35
    //   2746: aload #35
    //   2748: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2751: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2754: invokevirtual get : ()Ljava/lang/Object;
    //   2757: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2760: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2763: ifeq -> 2802
    //   2766: aload #35
    //   2768: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2771: invokevirtual get : ()Ljava/lang/Object;
    //   2774: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2777: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2780: ldc2_w 2.5
    //   2783: dconst_1
    //   2784: aload_1
    //   2785: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2788: ldc 'cnt6'
    //   2790: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2793: ldc2_w 0.2
    //   2796: dmul
    //   2797: dadd
    //   2798: dmul
    //   2799: invokevirtual m_22100_ : (D)V
    //   2802: aload #33
    //   2804: aload #34
    //   2806: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2809: pop
    //   2810: aload_1
    //   2811: astore #33
    //   2813: aload #33
    //   2815: dload #18
    //   2817: d2f
    //   2818: invokevirtual m_146922_ : (F)V
    //   2821: aload #33
    //   2823: dload #8
    //   2825: d2f
    //   2826: invokevirtual m_146926_ : (F)V
    //   2829: aload #33
    //   2831: aload #33
    //   2833: invokevirtual m_146908_ : ()F
    //   2836: invokevirtual m_5618_ : (F)V
    //   2839: aload #33
    //   2841: aload #33
    //   2843: invokevirtual m_146908_ : ()F
    //   2846: invokevirtual m_5616_ : (F)V
    //   2849: aload #33
    //   2851: aload #33
    //   2853: invokevirtual m_146908_ : ()F
    //   2856: putfield f_19859_ : F
    //   2859: aload #33
    //   2861: aload #33
    //   2863: invokevirtual m_146909_ : ()F
    //   2866: putfield f_19860_ : F
    //   2869: aload #33
    //   2871: instanceof net/minecraft/world/entity/LivingEntity
    //   2874: ifeq -> 2904
    //   2877: aload #33
    //   2879: checkcast net/minecraft/world/entity/LivingEntity
    //   2882: astore #34
    //   2884: aload #34
    //   2886: aload #34
    //   2888: invokevirtual m_146908_ : ()F
    //   2891: putfield f_20884_ : F
    //   2894: aload #34
    //   2896: aload #34
    //   2898: invokevirtual m_146908_ : ()F
    //   2901: putfield f_20886_ : F
    //   2904: aload_1
    //   2905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2908: ldc 'cnt1'
    //   2910: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2913: ldc2_w 4.0
    //   2916: dcmpl
    //   2917: ifle -> 2931
    //   2920: aload_1
    //   2921: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2924: ldc_w 'skill'
    //   2927: dconst_0
    //   2928: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2931: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #32	-> 0
    //   #33	-> 4
    //   #34	-> 5
    //   #35	-> 7
    //   #36	-> 10
    //   #37	-> 13
    //   #38	-> 16
    //   #39	-> 19
    //   #40	-> 22
    //   #41	-> 25
    //   #42	-> 28
    //   #43	-> 31
    //   #44	-> 34
    //   #45	-> 37
    //   #46	-> 40
    //   #47	-> 43
    //   #48	-> 46
    //   #49	-> 49
    //   #50	-> 52
    //   #51	-> 72
    //   #52	-> 96
    //   #53	-> 131
    //   #54	-> 145
    //   #55	-> 158
    //   #56	-> 168
    //   #57	-> 196
    //   #58	-> 232
    //   #59	-> 260
    //   #60	-> 276
    //   #61	-> 289
    //   #63	-> 320
    //   #64	-> 342
    //   #65	-> 358
    //   #66	-> 370
    //   #67	-> 383
    //   #68	-> 412
    //   #69	-> 425
    //   #70	-> 433
    //   #72	-> 476
    //   #76	-> 516
    //   #77	-> 529
    //   #79	-> 557
    //   #81	-> 564
    //   #82	-> 592
    //   #89	-> 611
    //   #90	-> 639
    //   #91	-> 649
    //   #92	-> 661
    //   #93	-> 697
    //   #94	-> 733
    //   #95	-> 767
    //   #96	-> 803
    //   #99	-> 813
    //   #100	-> 829
    //   #103	-> 839
    //   #104	-> 851
    //   #107	-> 873
    //   #108	-> 887
    //   #109	-> 899
    //   #110	-> 919
    //   #111	-> 933
    //   #112	-> 946
    //   #113	-> 955
    //   #114	-> 969
    //   #115	-> 983
    //   #117	-> 997
    //   #118	-> 1025
    //   #119	-> 1052
    //   #120	-> 1110
    //   #122	-> 1140
    //   #123	-> 1194
    //   #124	-> 1248
    //   #126	-> 1302
    //   #127	-> 1317
    //   #128	-> 1332
    //   #129	-> 1347
    //   #130	-> 1378
    //   #131	-> 1385
    //   #132	-> 1392
    //   #133	-> 1399
    //   #135	-> 1406
    //   #136	-> 1434
    //   #137	-> 1457
    //   #138	-> 1480
    //   #135	-> 1503
    //   #140	-> 1509
    //   #141	-> 1556
    //   #142	-> 1603
    //   #143	-> 1612
    //   #144	-> 1623
    //   #145	-> 1670
    //   #146	-> 1717
    //   #147	-> 1726
    //   #143	-> 1748
    //   #153	-> 1754
    //   #154	-> 1765
    //   #155	-> 1812
    //   #156	-> 1859
    //   #157	-> 1868
    //   #158	-> 1908
    //   #160	-> 1911
    //   #153	-> 1933
    //   #162	-> 1939
    //   #163	-> 1944
    //   #164	-> 1951
    //   #165	-> 1958
    //   #166	-> 1971
    //   #167	-> 1992
    //   #168	-> 2011
    //   #169	-> 2032
    //   #171	-> 2035
    //   #172	-> 2038
    //   #173	-> 2053
    //   #174	-> 2061
    //   #175	-> 2071
    //   #176	-> 2081
    //   #177	-> 2091
    //   #178	-> 2101
    //   #179	-> 2116
    //   #180	-> 2126
    //   #183	-> 2136
    //   #184	-> 2157
    //   #185	-> 2178
    //   #186	-> 2199
    //   #187	-> 2223
    //   #188	-> 2247
    //   #189	-> 2271
    //   #190	-> 2284
    //   #191	-> 2316
    //   #192	-> 2321
    //   #193	-> 2341
    //   #195	-> 2347
    //   #196	-> 2351
    //   #197	-> 2370
    //   #198	-> 2421
    //   #197	-> 2450
    //   #202	-> 2454
    //   #203	-> 2458
    //   #204	-> 2467
    //   #205	-> 2476
    //   #206	-> 2486
    //   #207	-> 2496
    //   #208	-> 2506
    //   #209	-> 2516
    //   #210	-> 2531
    //   #211	-> 2541
    //   #214	-> 2551
    //   #215	-> 2570
    //   #216	-> 2596
    //   #217	-> 2608
    //   #216	-> 2652
    //   #218	-> 2656
    //   #219	-> 2677
    //   #220	-> 2698
    //   #221	-> 2719
    //   #222	-> 2731
    //   #223	-> 2766
    //   #224	-> 2802
    //   #228	-> 2810
    //   #229	-> 2813
    //   #230	-> 2821
    //   #231	-> 2829
    //   #232	-> 2839
    //   #233	-> 2849
    //   #234	-> 2859
    //   #235	-> 2869
    //   #236	-> 2884
    //   #237	-> 2894
    //   #240	-> 2904
    //   #241	-> 2920
    //   #244	-> 2931
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   85	46	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   289	28	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   383	29	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   425	88	33	_level	Lnet/minecraft/world/level/Level;
    //   529	28	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   592	19	33	_setval	D
    //   624	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   674	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   710	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   746	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   780	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   946	9	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1010	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1038	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1065	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1090	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1123	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1409	100	33	index0	I
    //   1615	139	33	index1	I
    //   1757	182	33	index2	I
    //   2116	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2038	98	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   2351	103	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   2531	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2458	93	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   2621	25	36	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2585	71	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2746	56	35	_livingEntity155	Lnet/minecraft/world/entity/LivingEntity;
    //   2316	494	34	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2284	526	33	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2884	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2813	91	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2932	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2932	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2925	2	cnt6	D
    //   10	2922	4	x_target	D
    //   13	2919	6	distance	D
    //   16	2916	8	picth	D
    //   19	2913	10	x_pos	D
    //   22	2910	12	z_pos	D
    //   25	2907	14	y_target	D
    //   28	2904	16	z_target	D
    //   31	2901	18	yaw	D
    //   34	2898	20	y_power	D
    //   37	2895	22	z_power	D
    //   40	2892	24	x_power	D
    //   43	2889	26	num1	D
    //   46	2886	28	y_pos	D
    //   49	2883	30	range	D
    //   52	2880	32	logic_a	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HanamiSpear1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */