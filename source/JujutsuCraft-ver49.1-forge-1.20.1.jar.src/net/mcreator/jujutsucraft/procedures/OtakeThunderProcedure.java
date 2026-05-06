package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class OtakeThunderProcedure {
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
    //   49: aload_1
    //   50: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   53: ldc 'cnt2'
    //   55: aload_1
    //   56: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   59: ldc 'cnt2'
    //   61: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   64: dconst_1
    //   65: dadd
    //   66: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   69: aload_1
    //   70: instanceof net/minecraft/world/entity/LivingEntity
    //   73: ifeq -> 128
    //   76: aload_1
    //   77: checkcast net/minecraft/world/entity/LivingEntity
    //   80: astore #32
    //   82: aload #32
    //   84: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   87: invokevirtual m_5776_ : ()Z
    //   90: ifne -> 128
    //   93: aload #32
    //   95: new net/minecraft/world/effect/MobEffectInstance
    //   98: dup
    //   99: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   102: invokevirtual get : ()Ljava/lang/Object;
    //   105: checkcast net/minecraft/world/effect/MobEffect
    //   108: aload_1
    //   109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   112: ldc 'COOLDOWN_TICKS'
    //   114: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   117: d2i
    //   118: iconst_0
    //   119: iconst_0
    //   120: iconst_0
    //   121: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   124: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   127: pop
    //   128: dconst_1
    //   129: aload_1
    //   130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   133: ldc 'cnt6'
    //   135: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   138: ldc2_w 0.1
    //   141: dmul
    //   142: dadd
    //   143: dstore_2
    //   144: aload_1
    //   145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   148: ldc 'cnt1'
    //   150: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   153: dconst_0
    //   154: dcmpg
    //   155: ifgt -> 938
    //   158: aload_1
    //   159: invokevirtual m_146908_ : ()F
    //   162: ldc 90.0
    //   164: fadd
    //   165: f2d
    //   166: invokestatic toRadians : (D)D
    //   169: dstore #18
    //   171: aload_1
    //   172: invokevirtual m_146909_ : ()F
    //   175: f2d
    //   176: invokestatic toRadians : (D)D
    //   179: dstore #8
    //   181: aload_1
    //   182: invokevirtual m_20185_ : ()D
    //   185: dload #18
    //   187: invokestatic cos : (D)D
    //   190: dload #8
    //   192: invokestatic cos : (D)D
    //   195: dmul
    //   196: ldc2_w 1.5
    //   199: aload_1
    //   200: invokevirtual m_20205_ : ()F
    //   203: f2d
    //   204: dadd
    //   205: dmul
    //   206: dadd
    //   207: dstore #10
    //   209: aload_1
    //   210: invokevirtual m_20186_ : ()D
    //   213: aload_1
    //   214: invokevirtual m_20206_ : ()F
    //   217: f2d
    //   218: ldc2_w 0.6
    //   221: dmul
    //   222: dadd
    //   223: dload #8
    //   225: invokestatic sin : (D)D
    //   228: ldc2_w -1.0
    //   231: dmul
    //   232: ldc2_w 1.5
    //   235: aload_1
    //   236: invokevirtual m_20205_ : ()F
    //   239: f2d
    //   240: dadd
    //   241: dmul
    //   242: dadd
    //   243: dstore #28
    //   245: aload_1
    //   246: invokevirtual m_20189_ : ()D
    //   249: dload #18
    //   251: invokestatic sin : (D)D
    //   254: dload #8
    //   256: invokestatic cos : (D)D
    //   259: dmul
    //   260: ldc2_w 1.5
    //   263: aload_1
    //   264: invokevirtual m_20205_ : ()F
    //   267: f2d
    //   268: dadd
    //   269: dmul
    //   270: dadd
    //   271: dstore #12
    //   273: aload_1
    //   274: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   277: ldc 'cnt6'
    //   279: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   282: ldc2_w 5.0
    //   285: dcmpl
    //   286: iflt -> 333
    //   289: aload_0
    //   290: instanceof net/minecraft/server/level/ServerLevel
    //   293: ifeq -> 330
    //   296: aload_0
    //   297: checkcast net/minecraft/server/level/ServerLevel
    //   300: astore #32
    //   302: aload #32
    //   304: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   307: dload #10
    //   309: dload #28
    //   311: dload #12
    //   313: iconst_2
    //   314: ldc2_w 0.1
    //   317: ldc2_w 0.1
    //   320: ldc2_w 0.1
    //   323: ldc2_w 0.2
    //   326: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   329: pop
    //   330: goto -> 672
    //   333: aload_1
    //   334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   337: ldc 'cnt6'
    //   339: aload_1
    //   340: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   343: ldc 'cnt6'
    //   345: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   348: ldc2_w 0.1
    //   351: dadd
    //   352: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   355: aload_1
    //   356: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   359: ldc 'cnt6'
    //   361: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   364: ldc2_w 5.0
    //   367: dcmpl
    //   368: iflt -> 529
    //   371: aload_1
    //   372: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   375: ldc 'cnt6'
    //   377: ldc2_w 5.0
    //   380: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   383: aload_0
    //   384: instanceof net/minecraft/server/level/ServerLevel
    //   387: ifeq -> 425
    //   390: aload_0
    //   391: checkcast net/minecraft/server/level/ServerLevel
    //   394: astore #32
    //   396: aload #32
    //   398: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   401: dload #10
    //   403: dload #28
    //   405: dload #12
    //   407: bipush #10
    //   409: ldc2_w 0.1
    //   412: ldc2_w 0.1
    //   415: ldc2_w 0.1
    //   418: ldc2_w 0.5
    //   421: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   424: pop
    //   425: aload_0
    //   426: instanceof net/minecraft/world/level/Level
    //   429: ifeq -> 526
    //   432: aload_0
    //   433: checkcast net/minecraft/world/level/Level
    //   436: astore #32
    //   438: aload #32
    //   440: invokevirtual m_5776_ : ()Z
    //   443: ifne -> 489
    //   446: aload #32
    //   448: aconst_null
    //   449: dload #10
    //   451: dload #28
    //   453: dload #12
    //   455: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   458: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   461: new net/minecraft/resources/ResourceLocation
    //   464: dup
    //   465: ldc 'entity.generic.explode'
    //   467: invokespecial <init> : (Ljava/lang/String;)V
    //   470: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   475: checkcast net/minecraft/sounds/SoundEvent
    //   478: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   481: fconst_1
    //   482: fconst_1
    //   483: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   486: goto -> 526
    //   489: aload #32
    //   491: dload #10
    //   493: dload #28
    //   495: dload #12
    //   497: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   500: new net/minecraft/resources/ResourceLocation
    //   503: dup
    //   504: ldc 'entity.generic.explode'
    //   506: invokespecial <init> : (Ljava/lang/String;)V
    //   509: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   514: checkcast net/minecraft/sounds/SoundEvent
    //   517: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   520: fconst_1
    //   521: fconst_1
    //   522: iconst_0
    //   523: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   526: goto -> 570
    //   529: aload_0
    //   530: instanceof net/minecraft/server/level/ServerLevel
    //   533: ifeq -> 570
    //   536: aload_0
    //   537: checkcast net/minecraft/server/level/ServerLevel
    //   540: astore #32
    //   542: aload #32
    //   544: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   547: dload #10
    //   549: dload #28
    //   551: dload #12
    //   553: iconst_2
    //   554: ldc2_w 0.1
    //   557: ldc2_w 0.1
    //   560: ldc2_w 0.1
    //   563: ldc2_w 0.1
    //   566: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   569: pop
    //   570: aload_1
    //   571: instanceof net/minecraft/world/entity/player/Player
    //   574: ifeq -> 627
    //   577: aload_1
    //   578: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   581: aconst_null
    //   582: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   585: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   588: dup
    //   589: invokespecial <init> : ()V
    //   592: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   595: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   598: getfield PlayerCursePowerChange : D
    //   601: dconst_1
    //   602: dsub
    //   603: dstore #32
    //   605: aload_1
    //   606: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   609: aconst_null
    //   610: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   613: dload #32
    //   615: aload_1
    //   616: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   621: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   624: goto -> 672
    //   627: aload_1
    //   628: instanceof net/minecraft/world/entity/LivingEntity
    //   631: ifeq -> 672
    //   634: aload_1
    //   635: checkcast net/minecraft/world/entity/LivingEntity
    //   638: astore #32
    //   640: aload #32
    //   642: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   645: invokevirtual m_5776_ : ()Z
    //   648: ifne -> 672
    //   651: aload #32
    //   653: new net/minecraft/world/effect/MobEffectInstance
    //   656: dup
    //   657: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   660: bipush #10
    //   662: iconst_4
    //   663: iconst_0
    //   664: iconst_0
    //   665: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   668: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   671: pop
    //   672: aload_1
    //   673: instanceof net/minecraft/world/entity/Mob
    //   676: ifeq -> 693
    //   679: aload_1
    //   680: checkcast net/minecraft/world/entity/Mob
    //   683: astore #32
    //   685: aload #32
    //   687: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   690: goto -> 694
    //   693: aconst_null
    //   694: instanceof net/minecraft/world/entity/LivingEntity
    //   697: ifeq -> 903
    //   700: aload_1
    //   701: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   704: ldc_w 'PRESS_Z'
    //   707: iconst_0
    //   708: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   711: aload_0
    //   712: aload_1
    //   713: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   716: ldc2_w 8.0
    //   719: dcmpl
    //   720: ifle -> 876
    //   723: aload_1
    //   724: instanceof net/minecraft/world/entity/Mob
    //   727: ifeq -> 744
    //   730: aload_1
    //   731: checkcast net/minecraft/world/entity/Mob
    //   734: astore #33
    //   736: aload #33
    //   738: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   741: goto -> 745
    //   744: aconst_null
    //   745: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   748: ldc_w 'skill'
    //   751: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   754: dconst_0
    //   755: dcmpl
    //   756: ifeq -> 865
    //   759: aload_1
    //   760: instanceof net/minecraft/world/entity/Mob
    //   763: ifeq -> 780
    //   766: aload_1
    //   767: checkcast net/minecraft/world/entity/Mob
    //   770: astore #34
    //   772: aload #34
    //   774: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   777: goto -> 781
    //   780: aconst_null
    //   781: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   784: ldc_w 'skill'
    //   787: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   790: dconst_0
    //   791: dcmpl
    //   792: ifeq -> 829
    //   795: aload_1
    //   796: instanceof net/minecraft/world/entity/Mob
    //   799: ifeq -> 816
    //   802: aload_1
    //   803: checkcast net/minecraft/world/entity/Mob
    //   806: astore #35
    //   808: aload #35
    //   810: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   813: goto -> 817
    //   816: aconst_null
    //   817: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   820: ldc_w 'attack'
    //   823: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   826: ifne -> 865
    //   829: aload_1
    //   830: instanceof net/minecraft/world/entity/Mob
    //   833: ifeq -> 850
    //   836: aload_1
    //   837: checkcast net/minecraft/world/entity/Mob
    //   840: astore #36
    //   842: aload #36
    //   844: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   847: goto -> 851
    //   850: aconst_null
    //   851: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   854: ldc_w 'Damage'
    //   857: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   860: dconst_0
    //   861: dcmpl
    //   862: ifne -> 876
    //   865: aload_1
    //   866: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   869: ldc_w 'PRESS_Z'
    //   872: iconst_1
    //   873: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   876: aload_1
    //   877: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   880: ldc 'cnt6'
    //   882: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   885: ldc2_w 5.0
    //   888: dcmpl
    //   889: iflt -> 903
    //   892: aload_1
    //   893: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   896: ldc_w 'PRESS_Z'
    //   899: iconst_0
    //   900: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   903: aload_1
    //   904: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   907: ldc_w 'PRESS_Z'
    //   910: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   913: ifeq -> 938
    //   916: aload_1
    //   917: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   920: ldc 'cnt2'
    //   922: aload_1
    //   923: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   926: ldc 'cnt2'
    //   928: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   931: dconst_0
    //   932: invokestatic min : (DD)D
    //   935: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   938: aload_1
    //   939: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   942: ldc 'cnt2'
    //   944: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   947: dconst_0
    //   948: dcmpl
    //   949: ifle -> 2962
    //   952: aload_1
    //   953: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   956: ldc 'cnt2'
    //   958: ldc2_w -3.0
    //   961: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   964: aload_1
    //   965: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   968: ldc 'cnt1'
    //   970: aload_1
    //   971: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   974: ldc 'cnt1'
    //   976: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   979: dconst_1
    //   980: dadd
    //   981: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   984: aload_1
    //   985: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   988: ldc 'cnt1'
    //   990: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   993: dconst_1
    //   994: dcmpl
    //   995: ifne -> 1171
    //   998: aload_1
    //   999: instanceof net/minecraft/world/entity/LivingEntity
    //   1002: ifeq -> 1020
    //   1005: aload_1
    //   1006: checkcast net/minecraft/world/entity/LivingEntity
    //   1009: astore #32
    //   1011: aload #32
    //   1013: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1016: iconst_1
    //   1017: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1020: aload_1
    //   1021: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1024: ldc_w 'x_pos'
    //   1027: aload_1
    //   1028: invokevirtual m_20185_ : ()D
    //   1031: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1034: aload_1
    //   1035: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1038: ldc_w 'y_pos'
    //   1041: aload_1
    //   1042: invokevirtual m_20186_ : ()D
    //   1045: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1048: aload_1
    //   1049: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1052: ldc_w 'z_pos'
    //   1055: aload_1
    //   1056: invokevirtual m_20189_ : ()D
    //   1059: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1062: aload_1
    //   1063: instanceof net/minecraft/world/entity/LivingEntity
    //   1066: ifeq -> 1115
    //   1069: aload_1
    //   1070: checkcast net/minecraft/world/entity/LivingEntity
    //   1073: astore #32
    //   1075: aload #32
    //   1077: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1080: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1083: invokevirtual get : ()Ljava/lang/Object;
    //   1086: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1089: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1092: ifeq -> 1115
    //   1095: aload #32
    //   1097: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1100: invokevirtual get : ()Ljava/lang/Object;
    //   1103: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1106: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1109: ldc2_w 4.0
    //   1112: invokevirtual m_22100_ : (D)V
    //   1115: aload_1
    //   1116: instanceof net/minecraft/world/entity/LivingEntity
    //   1119: ifeq -> 1166
    //   1122: aload_1
    //   1123: checkcast net/minecraft/world/entity/LivingEntity
    //   1126: astore #32
    //   1128: aload #32
    //   1130: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1133: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1136: invokevirtual get : ()Ljava/lang/Object;
    //   1139: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1142: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1145: ifeq -> 1166
    //   1148: aload #32
    //   1150: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1153: invokevirtual get : ()Ljava/lang/Object;
    //   1156: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1159: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1162: dconst_0
    //   1163: invokevirtual m_22100_ : (D)V
    //   1166: aload_0
    //   1167: aload_1
    //   1168: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1171: aload_1
    //   1172: instanceof net/minecraft/world/entity/Mob
    //   1175: ifeq -> 1192
    //   1178: aload_1
    //   1179: checkcast net/minecraft/world/entity/Mob
    //   1182: astore #32
    //   1184: aload #32
    //   1186: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1189: goto -> 1193
    //   1192: aconst_null
    //   1193: instanceof net/minecraft/world/entity/LivingEntity
    //   1196: ifeq -> 1314
    //   1199: aload_1
    //   1200: instanceof net/minecraft/world/entity/Mob
    //   1203: ifeq -> 1220
    //   1206: aload_1
    //   1207: checkcast net/minecraft/world/entity/Mob
    //   1210: astore #33
    //   1212: aload #33
    //   1214: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1217: goto -> 1221
    //   1220: aconst_null
    //   1221: invokevirtual m_20185_ : ()D
    //   1224: dstore #4
    //   1226: aload_1
    //   1227: instanceof net/minecraft/world/entity/Mob
    //   1230: ifeq -> 1247
    //   1233: aload_1
    //   1234: checkcast net/minecraft/world/entity/Mob
    //   1237: astore #34
    //   1239: aload #34
    //   1241: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1244: goto -> 1248
    //   1247: aconst_null
    //   1248: invokevirtual m_20186_ : ()D
    //   1251: aload_1
    //   1252: instanceof net/minecraft/world/entity/Mob
    //   1255: ifeq -> 1272
    //   1258: aload_1
    //   1259: checkcast net/minecraft/world/entity/Mob
    //   1262: astore #33
    //   1264: aload #33
    //   1266: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1269: goto -> 1273
    //   1272: aconst_null
    //   1273: invokevirtual m_20206_ : ()F
    //   1276: f2d
    //   1277: ldc2_w 0.5
    //   1280: dmul
    //   1281: dadd
    //   1282: dstore #14
    //   1284: aload_1
    //   1285: instanceof net/minecraft/world/entity/Mob
    //   1288: ifeq -> 1305
    //   1291: aload_1
    //   1292: checkcast net/minecraft/world/entity/Mob
    //   1295: astore #33
    //   1297: aload #33
    //   1299: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1302: goto -> 1306
    //   1305: aconst_null
    //   1306: invokevirtual m_20189_ : ()D
    //   1309: dstore #16
    //   1311: goto -> 1476
    //   1314: aload_1
    //   1315: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1318: new net/minecraft/world/level/ClipContext
    //   1321: dup
    //   1322: aload_1
    //   1323: fconst_1
    //   1324: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1327: aload_1
    //   1328: fconst_1
    //   1329: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1332: aload_1
    //   1333: fconst_1
    //   1334: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1337: ldc2_w 48.0
    //   1340: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1343: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1346: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1349: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1352: aload_1
    //   1353: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1356: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1359: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1362: invokevirtual m_123341_ : ()I
    //   1365: i2d
    //   1366: dstore #4
    //   1368: aload_1
    //   1369: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1372: new net/minecraft/world/level/ClipContext
    //   1375: dup
    //   1376: aload_1
    //   1377: fconst_1
    //   1378: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1381: aload_1
    //   1382: fconst_1
    //   1383: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1386: aload_1
    //   1387: fconst_1
    //   1388: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1391: ldc2_w 48.0
    //   1394: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1397: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1400: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1403: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1406: aload_1
    //   1407: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1410: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1413: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1416: invokevirtual m_123342_ : ()I
    //   1419: i2d
    //   1420: dstore #14
    //   1422: aload_1
    //   1423: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1426: new net/minecraft/world/level/ClipContext
    //   1429: dup
    //   1430: aload_1
    //   1431: fconst_1
    //   1432: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1435: aload_1
    //   1436: fconst_1
    //   1437: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1440: aload_1
    //   1441: fconst_1
    //   1442: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1445: ldc2_w 48.0
    //   1448: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1451: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1454: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1457: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1460: aload_1
    //   1461: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1464: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1467: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1470: invokevirtual m_123343_ : ()I
    //   1473: i2d
    //   1474: dstore #16
    //   1476: dload #4
    //   1478: aload_1
    //   1479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1482: ldc_w 'x_pos'
    //   1485: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1488: dsub
    //   1489: dstore #24
    //   1491: dload #14
    //   1493: aload_1
    //   1494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1497: ldc_w 'y_pos'
    //   1500: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1503: dsub
    //   1504: dstore #20
    //   1506: dload #16
    //   1508: aload_1
    //   1509: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1512: ldc_w 'z_pos'
    //   1515: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1518: dsub
    //   1519: dstore #22
    //   1521: dload #24
    //   1523: dload #24
    //   1525: dmul
    //   1526: dload #20
    //   1528: dload #20
    //   1530: dmul
    //   1531: dadd
    //   1532: dload #22
    //   1534: dload #22
    //   1536: dmul
    //   1537: dadd
    //   1538: invokestatic sqrt : (D)D
    //   1541: dstore #6
    //   1543: dload #6
    //   1545: dconst_0
    //   1546: dcmpl
    //   1547: ifle -> 1571
    //   1550: dload #24
    //   1552: dload #6
    //   1554: ddiv
    //   1555: dstore #24
    //   1557: dload #20
    //   1559: dload #6
    //   1561: ddiv
    //   1562: dstore #20
    //   1564: dload #22
    //   1566: dload #6
    //   1568: ddiv
    //   1569: dstore #22
    //   1571: iconst_0
    //   1572: istore #32
    //   1574: iload #32
    //   1576: ldc2_w 5.0
    //   1579: dconst_1
    //   1580: aload_1
    //   1581: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1584: ldc 'cnt6'
    //   1586: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1589: ldc2_w 0.2
    //   1592: dmul
    //   1593: dadd
    //   1594: dmul
    //   1595: d2i
    //   1596: if_icmpge -> 1674
    //   1599: aload_1
    //   1600: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1603: ldc_w 'x_pos'
    //   1606: aload_1
    //   1607: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1610: ldc_w 'x_pos'
    //   1613: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1616: dload #24
    //   1618: dadd
    //   1619: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1622: aload_1
    //   1623: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1626: ldc_w 'y_pos'
    //   1629: aload_1
    //   1630: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1633: ldc_w 'y_pos'
    //   1636: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1639: dload #20
    //   1641: dadd
    //   1642: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1645: aload_1
    //   1646: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1649: ldc_w 'z_pos'
    //   1652: aload_1
    //   1653: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1656: ldc_w 'z_pos'
    //   1659: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1662: dload #22
    //   1664: dadd
    //   1665: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1668: iinc #32, 1
    //   1671: goto -> 1574
    //   1674: aload_0
    //   1675: aload_1
    //   1676: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1679: ldc_w 'x_pos'
    //   1682: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1685: aload_1
    //   1686: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1689: ldc_w 'y_pos'
    //   1692: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1695: aload_1
    //   1696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1699: ldc_w 'z_pos'
    //   1702: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1705: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1708: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1713: invokevirtual m_60815_ : ()Z
    //   1716: ifne -> 1777
    //   1719: aload_0
    //   1720: aload_1
    //   1721: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1724: ldc_w 'x_pos'
    //   1727: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1730: aload_1
    //   1731: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1734: ldc_w 'y_pos'
    //   1737: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1740: aload_1
    //   1741: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1744: ldc_w 'z_pos'
    //   1747: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1750: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1753: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1758: new net/minecraft/resources/ResourceLocation
    //   1761: dup
    //   1762: ldc_w 'jujutsucraft:barrier'
    //   1765: invokespecial <init> : (Ljava/lang/String;)V
    //   1768: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1771: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1774: ifeq -> 1919
    //   1777: iconst_0
    //   1778: istore #32
    //   1780: iload #32
    //   1782: sipush #255
    //   1785: if_icmpge -> 1919
    //   1788: aload_0
    //   1789: aload_1
    //   1790: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1793: ldc_w 'x_pos'
    //   1796: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1799: aload_1
    //   1800: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1803: ldc_w 'y_pos'
    //   1806: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1809: aload_1
    //   1810: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1813: ldc_w 'z_pos'
    //   1816: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1819: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1822: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1827: invokevirtual m_60815_ : ()Z
    //   1830: ifne -> 1891
    //   1833: aload_0
    //   1834: aload_1
    //   1835: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1838: ldc_w 'x_pos'
    //   1841: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1844: aload_1
    //   1845: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1848: ldc_w 'y_pos'
    //   1851: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1854: aload_1
    //   1855: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1858: ldc_w 'z_pos'
    //   1861: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1864: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1867: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1872: new net/minecraft/resources/ResourceLocation
    //   1875: dup
    //   1876: ldc_w 'jujutsucraft:barrier'
    //   1879: invokespecial <init> : (Ljava/lang/String;)V
    //   1882: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1885: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1888: ifeq -> 1919
    //   1891: aload_1
    //   1892: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1895: ldc_w 'y_pos'
    //   1898: aload_1
    //   1899: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1902: ldc_w 'y_pos'
    //   1905: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1908: dconst_1
    //   1909: dadd
    //   1910: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1913: iinc #32, 1
    //   1916: goto -> 1780
    //   1919: iconst_0
    //   1920: istore #32
    //   1922: iload #32
    //   1924: sipush #255
    //   1927: if_icmpge -> 2064
    //   1930: aload_0
    //   1931: aload_1
    //   1932: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1935: ldc_w 'x_pos'
    //   1938: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1941: aload_1
    //   1942: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1945: ldc_w 'y_pos'
    //   1948: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1951: aload_1
    //   1952: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1955: ldc_w 'z_pos'
    //   1958: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1961: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1964: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1969: invokevirtual m_60815_ : ()Z
    //   1972: ifne -> 2064
    //   1975: aload_0
    //   1976: aload_1
    //   1977: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1980: ldc_w 'x_pos'
    //   1983: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1986: aload_1
    //   1987: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1990: ldc_w 'y_pos'
    //   1993: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1996: aload_1
    //   1997: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2000: ldc_w 'z_pos'
    //   2003: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2006: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2009: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   2014: new net/minecraft/resources/ResourceLocation
    //   2017: dup
    //   2018: ldc_w 'jujutsucraft:barrier'
    //   2021: invokespecial <init> : (Ljava/lang/String;)V
    //   2024: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2027: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2030: ifeq -> 2036
    //   2033: goto -> 2064
    //   2036: aload_1
    //   2037: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2040: ldc_w 'y_pos'
    //   2043: aload_1
    //   2044: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2047: ldc_w 'y_pos'
    //   2050: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2053: dconst_1
    //   2054: dsub
    //   2055: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2058: iinc #32, 1
    //   2061: goto -> 1922
    //   2064: aload_1
    //   2065: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2068: ldc_w 'x_pos'
    //   2071: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2074: dstore #10
    //   2076: aload_1
    //   2077: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2080: ldc_w 'y_pos'
    //   2083: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2086: ldc2_w 16.0
    //   2089: dadd
    //   2090: dstore #28
    //   2092: aload_1
    //   2093: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2096: ldc_w 'z_pos'
    //   2099: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2102: dstore #12
    //   2104: dconst_0
    //   2105: dstore #26
    //   2107: iconst_0
    //   2108: istore #32
    //   2110: iload #32
    //   2112: sipush #160
    //   2115: if_icmpge -> 2350
    //   2118: dload #26
    //   2120: dconst_1
    //   2121: dadd
    //   2122: dstore #26
    //   2124: dload #26
    //   2126: dconst_0
    //   2127: dcmpl
    //   2128: ifle -> 2208
    //   2131: ldc2_w -9.0
    //   2134: dstore #26
    //   2136: aload_1
    //   2137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2140: ldc_w 'Damage'
    //   2143: ldc2_w 16.0
    //   2146: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2149: aload_1
    //   2150: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2153: ldc_w 'Range'
    //   2156: ldc2_w 5.0
    //   2159: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2162: aload_1
    //   2163: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2166: ldc_w 'knockback'
    //   2169: ldc2_w 0.1
    //   2172: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2175: aload_1
    //   2176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2179: ldc_w 'effect'
    //   2182: dconst_1
    //   2183: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2186: aload_1
    //   2187: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2190: ldc_w 'ignore'
    //   2193: iconst_1
    //   2194: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2197: aload_0
    //   2198: dload #10
    //   2200: dload #28
    //   2202: dload #12
    //   2204: aload_1
    //   2205: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2208: invokestatic random : ()D
    //   2211: ldc2_w 0.25
    //   2214: dcmpg
    //   2215: ifge -> 2302
    //   2218: aload_0
    //   2219: instanceof net/minecraft/server/level/ServerLevel
    //   2222: ifeq -> 2263
    //   2225: aload_0
    //   2226: checkcast net/minecraft/server/level/ServerLevel
    //   2229: astore #33
    //   2231: aload #33
    //   2233: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_PURPLE : Lnet/minecraftforge/registries/RegistryObject;
    //   2236: invokevirtual get : ()Ljava/lang/Object;
    //   2239: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2242: dload #10
    //   2244: dload #28
    //   2246: dload #12
    //   2248: iconst_1
    //   2249: ldc2_w 0.1
    //   2252: ldc2_w 0.1
    //   2255: ldc2_w 0.1
    //   2258: dconst_0
    //   2259: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2262: pop
    //   2263: aload_0
    //   2264: instanceof net/minecraft/server/level/ServerLevel
    //   2267: ifeq -> 2302
    //   2270: aload_0
    //   2271: checkcast net/minecraft/server/level/ServerLevel
    //   2274: astore #33
    //   2276: aload #33
    //   2278: getstatic net/minecraft/core/particles/ParticleTypes.f_123747_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2281: dload #10
    //   2283: dload #28
    //   2285: dload #12
    //   2287: iconst_1
    //   2288: ldc2_w 0.1
    //   2291: ldc2_w 0.1
    //   2294: ldc2_w 0.1
    //   2297: dconst_0
    //   2298: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2301: pop
    //   2302: dload #10
    //   2304: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2307: ldc2_w -0.1
    //   2310: ldc2_w 0.1
    //   2313: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2316: dadd
    //   2317: dstore #10
    //   2319: dload #28
    //   2321: ldc2_w 0.1
    //   2324: dsub
    //   2325: dstore #28
    //   2327: dload #12
    //   2329: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2332: ldc2_w -0.1
    //   2335: ldc2_w 0.1
    //   2338: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2341: dadd
    //   2342: dstore #12
    //   2344: iinc #32, 1
    //   2347: goto -> 2110
    //   2350: aload_0
    //   2351: instanceof net/minecraft/server/level/ServerLevel
    //   2354: ifeq -> 2404
    //   2357: aload_0
    //   2358: checkcast net/minecraft/server/level/ServerLevel
    //   2361: astore #32
    //   2363: aload #32
    //   2365: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_PURPLE : Lnet/minecraftforge/registries/RegistryObject;
    //   2368: invokevirtual get : ()Ljava/lang/Object;
    //   2371: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2374: dload #10
    //   2376: dload #28
    //   2378: dload #12
    //   2380: ldc2_w 20.0
    //   2383: dload_2
    //   2384: dmul
    //   2385: d2i
    //   2386: ldc2_w 0.25
    //   2389: ldc2_w 0.25
    //   2392: ldc2_w 0.25
    //   2395: ldc2_w 0.5
    //   2398: dload_2
    //   2399: dmul
    //   2400: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2403: pop
    //   2404: aload_1
    //   2405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2408: ldc_w 'BlockRange'
    //   2411: dconst_1
    //   2412: dload_2
    //   2413: dmul
    //   2414: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2417: aload_1
    //   2418: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2421: ldc_w 'BlockDamage'
    //   2424: ldc2_w 4.0
    //   2427: dload_2
    //   2428: dmul
    //   2429: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2432: aload_1
    //   2433: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2436: ldc_w 'noEffect'
    //   2439: iconst_1
    //   2440: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2443: aload_0
    //   2444: dload #10
    //   2446: dload #28
    //   2448: dload #12
    //   2450: aload_1
    //   2451: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2454: aload_0
    //   2455: instanceof net/minecraft/world/level/Level
    //   2458: ifeq -> 2563
    //   2461: aload_0
    //   2462: checkcast net/minecraft/world/level/Level
    //   2465: astore #32
    //   2467: aload #32
    //   2469: invokevirtual m_5776_ : ()Z
    //   2472: ifne -> 2522
    //   2475: aload #32
    //   2477: aconst_null
    //   2478: dload #10
    //   2480: dload #28
    //   2482: dload #12
    //   2484: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2487: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2490: new net/minecraft/resources/ResourceLocation
    //   2493: dup
    //   2494: ldc_w 'jujutsucraft:electric_shock'
    //   2497: invokespecial <init> : (Ljava/lang/String;)V
    //   2500: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2505: checkcast net/minecraft/sounds/SoundEvent
    //   2508: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2511: dload_2
    //   2512: d2f
    //   2513: ldc_w 1.5
    //   2516: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2519: goto -> 2563
    //   2522: aload #32
    //   2524: dload #10
    //   2526: dload #28
    //   2528: dload #12
    //   2530: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2533: new net/minecraft/resources/ResourceLocation
    //   2536: dup
    //   2537: ldc_w 'jujutsucraft:electric_shock'
    //   2540: invokespecial <init> : (Ljava/lang/String;)V
    //   2543: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2548: checkcast net/minecraft/sounds/SoundEvent
    //   2551: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2554: dload_2
    //   2555: d2f
    //   2556: ldc_w 1.5
    //   2559: iconst_0
    //   2560: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2563: aload_0
    //   2564: instanceof net/minecraft/world/level/Level
    //   2567: ifeq -> 2672
    //   2570: aload_0
    //   2571: checkcast net/minecraft/world/level/Level
    //   2574: astore #32
    //   2576: aload #32
    //   2578: invokevirtual m_5776_ : ()Z
    //   2581: ifne -> 2631
    //   2584: aload #32
    //   2586: aconst_null
    //   2587: dload #10
    //   2589: dload #28
    //   2591: dload #12
    //   2593: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2596: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2599: new net/minecraft/resources/ResourceLocation
    //   2602: dup
    //   2603: ldc_w 'entity.lightning_bolt.impact'
    //   2606: invokespecial <init> : (Ljava/lang/String;)V
    //   2609: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2614: checkcast net/minecraft/sounds/SoundEvent
    //   2617: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2620: dload_2
    //   2621: d2f
    //   2622: ldc_w 1.5
    //   2625: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2628: goto -> 2672
    //   2631: aload #32
    //   2633: dload #10
    //   2635: dload #28
    //   2637: dload #12
    //   2639: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2642: new net/minecraft/resources/ResourceLocation
    //   2645: dup
    //   2646: ldc_w 'entity.lightning_bolt.impact'
    //   2649: invokespecial <init> : (Ljava/lang/String;)V
    //   2652: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2657: checkcast net/minecraft/sounds/SoundEvent
    //   2660: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2663: dload_2
    //   2664: d2f
    //   2665: ldc_w 1.5
    //   2668: iconst_0
    //   2669: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2672: aload_0
    //   2673: instanceof net/minecraft/world/level/Level
    //   2676: ifeq -> 2781
    //   2679: aload_0
    //   2680: checkcast net/minecraft/world/level/Level
    //   2683: astore #32
    //   2685: aload #32
    //   2687: invokevirtual m_5776_ : ()Z
    //   2690: ifne -> 2740
    //   2693: aload #32
    //   2695: aconst_null
    //   2696: dload #10
    //   2698: dload #28
    //   2700: dload #12
    //   2702: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2705: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2708: new net/minecraft/resources/ResourceLocation
    //   2711: dup
    //   2712: ldc_w 'entity.lightning_bolt.thunder'
    //   2715: invokespecial <init> : (Ljava/lang/String;)V
    //   2718: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2723: checkcast net/minecraft/sounds/SoundEvent
    //   2726: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2729: dload_2
    //   2730: d2f
    //   2731: ldc_w 1.5
    //   2734: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2737: goto -> 2781
    //   2740: aload #32
    //   2742: dload #10
    //   2744: dload #28
    //   2746: dload #12
    //   2748: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2751: new net/minecraft/resources/ResourceLocation
    //   2754: dup
    //   2755: ldc_w 'entity.lightning_bolt.thunder'
    //   2758: invokespecial <init> : (Ljava/lang/String;)V
    //   2761: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2766: checkcast net/minecraft/sounds/SoundEvent
    //   2769: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2772: dload_2
    //   2773: d2f
    //   2774: ldc_w 1.5
    //   2777: iconst_0
    //   2778: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2781: aload_0
    //   2782: instanceof net/minecraft/world/level/Level
    //   2785: ifeq -> 2890
    //   2788: aload_0
    //   2789: checkcast net/minecraft/world/level/Level
    //   2792: astore #32
    //   2794: aload #32
    //   2796: invokevirtual m_5776_ : ()Z
    //   2799: ifne -> 2849
    //   2802: aload #32
    //   2804: aconst_null
    //   2805: dload #10
    //   2807: dload #28
    //   2809: dload #12
    //   2811: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2814: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2817: new net/minecraft/resources/ResourceLocation
    //   2820: dup
    //   2821: ldc_w 'jujutsucraft:thunder_impact'
    //   2824: invokespecial <init> : (Ljava/lang/String;)V
    //   2827: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2832: checkcast net/minecraft/sounds/SoundEvent
    //   2835: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2838: dload_2
    //   2839: d2f
    //   2840: ldc_w 1.5
    //   2843: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2846: goto -> 2890
    //   2849: aload #32
    //   2851: dload #10
    //   2853: dload #28
    //   2855: dload #12
    //   2857: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2860: new net/minecraft/resources/ResourceLocation
    //   2863: dup
    //   2864: ldc_w 'jujutsucraft:thunder_impact'
    //   2867: invokespecial <init> : (Ljava/lang/String;)V
    //   2870: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2875: checkcast net/minecraft/sounds/SoundEvent
    //   2878: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2881: dload_2
    //   2882: d2f
    //   2883: ldc_w 1.5
    //   2886: iconst_0
    //   2887: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2890: aload_0
    //   2891: ldc2_w 18.0
    //   2894: ldc2_w 90.0
    //   2897: dconst_0
    //   2898: ldc2_w 2.0
    //   2901: dconst_1
    //   2902: dload #10
    //   2904: dload #10
    //   2906: dload #28
    //   2908: dload #28
    //   2910: ldc2_w 0.5
    //   2913: dadd
    //   2914: dconst_0
    //   2915: dload #12
    //   2917: dload #12
    //   2919: ldc_w 'jujutsucraft:particle_thunder_purple'
    //   2922: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2925: aload_1
    //   2926: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2929: ldc 'cnt1'
    //   2931: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2934: ldc2_w 4.0
    //   2937: aload_1
    //   2938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2941: ldc 'cnt6'
    //   2943: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2946: dadd
    //   2947: dcmpl
    //   2948: ifle -> 2962
    //   2951: aload_1
    //   2952: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2955: ldc_w 'skill'
    //   2958: dconst_0
    //   2959: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2962: return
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
    //   #50	-> 69
    //   #51	-> 93
    //   #52	-> 128
    //   #53	-> 144
    //   #54	-> 158
    //   #55	-> 171
    //   #56	-> 181
    //   #57	-> 209
    //   #58	-> 245
    //   #59	-> 273
    //   #60	-> 289
    //   #61	-> 302
    //   #63	-> 333
    //   #64	-> 355
    //   #65	-> 371
    //   #66	-> 383
    //   #67	-> 396
    //   #68	-> 425
    //   #69	-> 438
    //   #70	-> 446
    //   #72	-> 489
    //   #76	-> 529
    //   #77	-> 542
    //   #79	-> 570
    //   #81	-> 577
    //   #82	-> 605
    //   #86	-> 624
    //   #88	-> 627
    //   #89	-> 651
    //   #92	-> 672
    //   #93	-> 700
    //   #94	-> 711
    //   #95	-> 723
    //   #96	-> 759
    //   #97	-> 795
    //   #98	-> 829
    //   #99	-> 865
    //   #102	-> 876
    //   #103	-> 892
    //   #106	-> 903
    //   #107	-> 916
    //   #110	-> 938
    //   #111	-> 952
    //   #112	-> 964
    //   #113	-> 984
    //   #114	-> 998
    //   #115	-> 1011
    //   #116	-> 1020
    //   #117	-> 1034
    //   #118	-> 1048
    //   #119	-> 1062
    //   #120	-> 1095
    //   #121	-> 1115
    //   #122	-> 1148
    //   #123	-> 1166
    //   #125	-> 1171
    //   #126	-> 1199
    //   #127	-> 1226
    //   #128	-> 1284
    //   #130	-> 1314
    //   #131	-> 1368
    //   #132	-> 1422
    //   #134	-> 1476
    //   #135	-> 1491
    //   #136	-> 1506
    //   #137	-> 1521
    //   #138	-> 1543
    //   #139	-> 1550
    //   #140	-> 1557
    //   #141	-> 1564
    //   #143	-> 1571
    //   #144	-> 1599
    //   #145	-> 1622
    //   #146	-> 1645
    //   #143	-> 1668
    //   #148	-> 1674
    //   #149	-> 1721
    //   #150	-> 1768
    //   #151	-> 1777
    //   #152	-> 1788
    //   #153	-> 1835
    //   #154	-> 1882
    //   #155	-> 1891
    //   #151	-> 1913
    //   #161	-> 1919
    //   #162	-> 1930
    //   #163	-> 1977
    //   #164	-> 2024
    //   #165	-> 2033
    //   #167	-> 2036
    //   #161	-> 2058
    //   #169	-> 2064
    //   #170	-> 2076
    //   #171	-> 2092
    //   #172	-> 2104
    //   #173	-> 2107
    //   #174	-> 2118
    //   #175	-> 2124
    //   #176	-> 2131
    //   #177	-> 2136
    //   #178	-> 2149
    //   #179	-> 2162
    //   #180	-> 2175
    //   #181	-> 2186
    //   #182	-> 2197
    //   #184	-> 2208
    //   #185	-> 2218
    //   #186	-> 2231
    //   #187	-> 2263
    //   #188	-> 2276
    //   #190	-> 2302
    //   #191	-> 2319
    //   #192	-> 2327
    //   #173	-> 2344
    //   #195	-> 2350
    //   #196	-> 2363
    //   #197	-> 2404
    //   #198	-> 2417
    //   #199	-> 2432
    //   #200	-> 2443
    //   #201	-> 2454
    //   #202	-> 2467
    //   #203	-> 2475
    //   #205	-> 2522
    //   #208	-> 2563
    //   #209	-> 2576
    //   #210	-> 2584
    //   #212	-> 2631
    //   #215	-> 2672
    //   #216	-> 2685
    //   #217	-> 2693
    //   #219	-> 2740
    //   #222	-> 2781
    //   #223	-> 2794
    //   #224	-> 2802
    //   #226	-> 2849
    //   #229	-> 2890
    //   #231	-> 2925
    //   #232	-> 2951
    //   #235	-> 2962
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   82	46	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   302	28	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   396	29	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   438	88	32	_level	Lnet/minecraft/world/level/Level;
    //   542	28	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   605	19	32	_setval	D
    //   640	32	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   685	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   736	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   772	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   808	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   842	8	36	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1011	9	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1075	40	32	_livingEntity55	Lnet/minecraft/world/entity/LivingEntity;
    //   1128	38	32	_livingEntity56	Lnet/minecraft/world/entity/LivingEntity;
    //   1184	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1212	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1239	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1264	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1297	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1574	100	32	index0	I
    //   1780	139	32	index1	I
    //   1922	142	32	index2	I
    //   2231	32	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2276	26	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2110	240	32	index3	I
    //   2363	41	32	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2467	96	32	_level	Lnet/minecraft/world/level/Level;
    //   2576	96	32	_level	Lnet/minecraft/world/level/Level;
    //   2685	96	32	_level	Lnet/minecraft/world/level/Level;
    //   2794	96	32	_level	Lnet/minecraft/world/level/Level;
    //   0	2963	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2963	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2956	2	cnt6	D
    //   10	2953	4	x_target	D
    //   13	2950	6	distance	D
    //   16	2947	8	picth	D
    //   19	2944	10	x_pos	D
    //   22	2941	12	z_pos	D
    //   25	2938	14	y_target	D
    //   28	2935	16	z_target	D
    //   31	2932	18	yaw	D
    //   34	2929	20	y_power	D
    //   37	2926	22	z_power	D
    //   40	2923	24	x_power	D
    //   43	2920	26	num1	D
    //   46	2917	28	y_pos	D
    //   49	2914	30	range	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OtakeThunderProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */