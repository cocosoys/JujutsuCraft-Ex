package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueSlicingExorcismProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: dconst_0
    //   10: dstore #4
    //   12: dconst_0
    //   13: dstore #6
    //   15: dconst_0
    //   16: dstore #8
    //   18: dconst_0
    //   19: dstore #10
    //   21: dconst_0
    //   22: dstore #12
    //   24: dconst_0
    //   25: dstore #14
    //   27: dconst_0
    //   28: dstore #16
    //   30: dconst_0
    //   31: dstore #18
    //   33: dconst_0
    //   34: dstore #20
    //   36: aload_1
    //   37: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   40: ldc 'cnt1'
    //   42: aload_1
    //   43: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   46: ldc 'cnt1'
    //   48: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   51: dconst_1
    //   52: dadd
    //   53: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   56: aload_1
    //   57: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   60: ldc 'cnt2'
    //   62: aload_1
    //   63: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   66: ldc 'cnt2'
    //   68: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   71: dconst_1
    //   72: dadd
    //   73: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   76: aload_1
    //   77: instanceof net/minecraft/world/entity/LivingEntity
    //   80: ifeq -> 121
    //   83: aload_1
    //   84: checkcast net/minecraft/world/entity/LivingEntity
    //   87: astore #22
    //   89: aload #22
    //   91: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   94: invokevirtual m_5776_ : ()Z
    //   97: ifne -> 121
    //   100: aload #22
    //   102: new net/minecraft/world/effect/MobEffectInstance
    //   105: dup
    //   106: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   109: bipush #10
    //   111: iconst_4
    //   112: iconst_0
    //   113: iconst_0
    //   114: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   117: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   120: pop
    //   121: aload_1
    //   122: instanceof net/minecraft/world/entity/LivingEntity
    //   125: ifeq -> 180
    //   128: aload_1
    //   129: checkcast net/minecraft/world/entity/LivingEntity
    //   132: astore #22
    //   134: aload #22
    //   136: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   139: invokevirtual m_5776_ : ()Z
    //   142: ifne -> 180
    //   145: aload #22
    //   147: new net/minecraft/world/effect/MobEffectInstance
    //   150: dup
    //   151: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   154: invokevirtual get : ()Ljava/lang/Object;
    //   157: checkcast net/minecraft/world/effect/MobEffect
    //   160: aload_1
    //   161: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   164: ldc 'COOLDOWN_TICKS'
    //   166: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   169: d2i
    //   170: iconst_0
    //   171: iconst_0
    //   172: iconst_0
    //   173: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   176: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   179: pop
    //   180: aload_1
    //   181: instanceof net/minecraft/world/entity/LivingEntity
    //   184: ifeq -> 233
    //   187: aload_1
    //   188: checkcast net/minecraft/world/entity/LivingEntity
    //   191: astore #22
    //   193: aload #22
    //   195: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   198: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   201: invokevirtual get : ()Ljava/lang/Object;
    //   204: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   207: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   210: ifeq -> 233
    //   213: aload #22
    //   215: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   218: invokevirtual get : ()Ljava/lang/Object;
    //   221: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   224: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   227: ldc2_w -4.0
    //   230: invokevirtual m_22100_ : (D)V
    //   233: aload_0
    //   234: aload_1
    //   235: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   238: aload_1
    //   239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   242: ldc 'cnt1'
    //   244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   247: dconst_1
    //   248: dcmpl
    //   249: ifne -> 906
    //   252: aload_1
    //   253: instanceof net/minecraft/world/entity/LivingEntity
    //   256: ifeq -> 274
    //   259: aload_1
    //   260: checkcast net/minecraft/world/entity/LivingEntity
    //   263: astore #22
    //   265: aload #22
    //   267: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   270: iconst_1
    //   271: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   274: bipush #40
    //   276: aload_1
    //   277: instanceof net/minecraft/world/entity/LivingEntity
    //   280: ifeq -> 314
    //   283: aload_1
    //   284: checkcast net/minecraft/world/entity/LivingEntity
    //   287: astore #22
    //   289: aload #22
    //   291: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   294: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   297: ifeq -> 314
    //   300: aload #22
    //   302: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   305: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   308: invokevirtual m_19564_ : ()I
    //   311: goto -> 315
    //   314: iconst_0
    //   315: iconst_4
    //   316: imul
    //   317: iadd
    //   318: i2d
    //   319: dstore #10
    //   321: aload_1
    //   322: invokevirtual m_146908_ : ()F
    //   325: ldc 90.0
    //   327: fadd
    //   328: f2d
    //   329: invokestatic toRadians : (D)D
    //   332: dstore #14
    //   334: aload_1
    //   335: invokevirtual m_146909_ : ()F
    //   338: f2d
    //   339: invokestatic toRadians : (D)D
    //   342: dstore #12
    //   344: aload_1
    //   345: instanceof net/minecraft/world/entity/LivingEntity
    //   348: ifeq -> 382
    //   351: aload_1
    //   352: checkcast net/minecraft/world/entity/LivingEntity
    //   355: astore #22
    //   357: aload #22
    //   359: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   362: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   365: ifeq -> 382
    //   368: aload #22
    //   370: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   373: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   376: invokevirtual m_19564_ : ()I
    //   379: goto -> 383
    //   382: iconst_0
    //   383: bipush #10
    //   385: if_icmpge -> 392
    //   388: iconst_1
    //   389: goto -> 393
    //   392: iconst_0
    //   393: istore_3
    //   394: iconst_0
    //   395: istore #22
    //   397: iload #22
    //   399: iconst_2
    //   400: if_icmpge -> 906
    //   403: aload_1
    //   404: invokevirtual m_20185_ : ()D
    //   407: dload #14
    //   409: invokestatic cos : (D)D
    //   412: dload #12
    //   414: invokestatic cos : (D)D
    //   417: dmul
    //   418: fconst_1
    //   419: aload_1
    //   420: invokevirtual m_20205_ : ()F
    //   423: fadd
    //   424: f2d
    //   425: dmul
    //   426: dadd
    //   427: invokestatic random : ()D
    //   430: ldc2_w 0.5
    //   433: dsub
    //   434: ldc2_w 0.1
    //   437: dmul
    //   438: dadd
    //   439: dstore #4
    //   441: aload_1
    //   442: invokevirtual m_20186_ : ()D
    //   445: aload_1
    //   446: invokevirtual m_20206_ : ()F
    //   449: f2d
    //   450: ldc2_w 0.75
    //   453: dmul
    //   454: dadd
    //   455: dload #12
    //   457: invokestatic sin : (D)D
    //   460: ldc2_w -1.0
    //   463: dmul
    //   464: fconst_1
    //   465: aload_1
    //   466: invokevirtual m_20205_ : ()F
    //   469: fadd
    //   470: f2d
    //   471: dmul
    //   472: dadd
    //   473: invokestatic random : ()D
    //   476: ldc2_w 0.1
    //   479: dmul
    //   480: dadd
    //   481: dstore #6
    //   483: aload_1
    //   484: invokevirtual m_20189_ : ()D
    //   487: dload #14
    //   489: invokestatic sin : (D)D
    //   492: dload #12
    //   494: invokestatic cos : (D)D
    //   497: dmul
    //   498: fconst_1
    //   499: aload_1
    //   500: invokevirtual m_20205_ : ()F
    //   503: fadd
    //   504: f2d
    //   505: dmul
    //   506: dadd
    //   507: invokestatic random : ()D
    //   510: ldc2_w 0.5
    //   513: dsub
    //   514: ldc2_w 0.1
    //   517: dmul
    //   518: dadd
    //   519: dstore #8
    //   521: aload_0
    //   522: instanceof net/minecraft/server/level/ServerLevel
    //   525: ifeq -> 893
    //   528: aload_0
    //   529: checkcast net/minecraft/server/level/ServerLevel
    //   532: astore #23
    //   534: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.SLICING_EXORCISM : Lnet/minecraftforge/registries/RegistryObject;
    //   537: invokevirtual get : ()Ljava/lang/Object;
    //   540: checkcast net/minecraft/world/entity/EntityType
    //   543: aload #23
    //   545: aconst_null
    //   546: aconst_null
    //   547: dload #4
    //   549: dload #6
    //   551: dload #8
    //   553: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   556: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   559: iconst_0
    //   560: iconst_0
    //   561: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   564: astore #24
    //   566: aload #24
    //   568: ifnull -> 893
    //   571: aload #24
    //   573: aload_0
    //   574: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   579: invokeinterface m_188501_ : ()F
    //   584: ldc 360.0
    //   586: fmul
    //   587: invokevirtual m_146922_ : (F)V
    //   590: aload_1
    //   591: aload #24
    //   593: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   596: aload #24
    //   598: astore #25
    //   600: aload #25
    //   602: aload_1
    //   603: invokevirtual m_146908_ : ()F
    //   606: invokevirtual m_146922_ : (F)V
    //   609: aload #25
    //   611: aload_1
    //   612: invokevirtual m_146909_ : ()F
    //   615: invokevirtual m_146926_ : (F)V
    //   618: aload #25
    //   620: aload #25
    //   622: invokevirtual m_146908_ : ()F
    //   625: invokevirtual m_5618_ : (F)V
    //   628: aload #25
    //   630: aload #25
    //   632: invokevirtual m_146908_ : ()F
    //   635: invokevirtual m_5616_ : (F)V
    //   638: aload #25
    //   640: aload #25
    //   642: invokevirtual m_146908_ : ()F
    //   645: putfield f_19859_ : F
    //   648: aload #25
    //   650: aload #25
    //   652: invokevirtual m_146909_ : ()F
    //   655: putfield f_19860_ : F
    //   658: aload #25
    //   660: instanceof net/minecraft/world/entity/LivingEntity
    //   663: ifeq -> 693
    //   666: aload #25
    //   668: checkcast net/minecraft/world/entity/LivingEntity
    //   671: astore #26
    //   673: aload #26
    //   675: aload #26
    //   677: invokevirtual m_146908_ : ()F
    //   680: putfield f_20884_ : F
    //   683: aload #26
    //   685: aload #26
    //   687: invokevirtual m_146908_ : ()F
    //   690: putfield f_20886_ : F
    //   693: aload #24
    //   695: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   698: ldc_w 'death_painting'
    //   701: aload_1
    //   702: instanceof net/minecraft/world/entity/player/Player
    //   705: ifeq -> 778
    //   708: aload_1
    //   709: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   712: aconst_null
    //   713: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   716: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   719: dup
    //   720: invokespecial <init> : ()V
    //   723: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   726: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   729: getfield PlayerCurseTechnique : D
    //   732: ldc2_w 10.0
    //   735: dcmpl
    //   736: ifeq -> 770
    //   739: aload_1
    //   740: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   743: aconst_null
    //   744: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   747: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   750: dup
    //   751: invokespecial <init> : ()V
    //   754: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   757: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   760: getfield PlayerCurseTechnique2 : D
    //   763: ldc2_w 10.0
    //   766: dcmpl
    //   767: ifne -> 774
    //   770: iconst_1
    //   771: goto -> 801
    //   774: iconst_0
    //   775: goto -> 801
    //   778: aload_1
    //   779: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   782: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   785: new net/minecraft/resources/ResourceLocation
    //   788: dup
    //   789: ldc_w 'jujutsucraft:death_painting'
    //   792: invokespecial <init> : (Ljava/lang/String;)V
    //   795: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   798: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   801: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   804: aload #24
    //   806: instanceof net/minecraft/world/entity/LivingEntity
    //   809: ifeq -> 846
    //   812: aload #24
    //   814: checkcast net/minecraft/world/entity/LivingEntity
    //   817: astore #25
    //   819: aload #25
    //   821: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   824: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   827: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   830: ifeq -> 846
    //   833: aload #25
    //   835: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   838: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   841: dload #10
    //   843: invokevirtual m_22100_ : (D)V
    //   846: aload #24
    //   848: instanceof net/minecraft/world/entity/LivingEntity
    //   851: ifeq -> 869
    //   854: aload #24
    //   856: checkcast net/minecraft/world/entity/LivingEntity
    //   859: astore #25
    //   861: aload #25
    //   863: dload #10
    //   865: d2f
    //   866: invokevirtual m_21153_ : (F)V
    //   869: iload_3
    //   870: ifeq -> 885
    //   873: aload #24
    //   875: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   878: ldc_w 'move'
    //   881: dconst_1
    //   882: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   885: aload #23
    //   887: aload #24
    //   889: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   892: pop
    //   893: iload_3
    //   894: ifeq -> 900
    //   897: goto -> 906
    //   900: iinc #22, 1
    //   903: goto -> 397
    //   906: aload_1
    //   907: instanceof net/minecraft/world/entity/Mob
    //   910: ifeq -> 927
    //   913: aload_1
    //   914: checkcast net/minecraft/world/entity/Mob
    //   917: astore #22
    //   919: aload #22
    //   921: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   924: goto -> 928
    //   927: aconst_null
    //   928: instanceof net/minecraft/world/entity/LivingEntity
    //   931: ifeq -> 1165
    //   934: aload_1
    //   935: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   938: ldc_w 'PRESS_Z'
    //   941: iconst_0
    //   942: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   945: aload_0
    //   946: aload_1
    //   947: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   950: ldc2_w 8.0
    //   953: dcmpl
    //   954: ifle -> 1110
    //   957: aload_1
    //   958: instanceof net/minecraft/world/entity/Mob
    //   961: ifeq -> 978
    //   964: aload_1
    //   965: checkcast net/minecraft/world/entity/Mob
    //   968: astore #23
    //   970: aload #23
    //   972: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   975: goto -> 979
    //   978: aconst_null
    //   979: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   982: ldc_w 'skill'
    //   985: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   988: dconst_0
    //   989: dcmpl
    //   990: ifeq -> 1099
    //   993: aload_1
    //   994: instanceof net/minecraft/world/entity/Mob
    //   997: ifeq -> 1014
    //   1000: aload_1
    //   1001: checkcast net/minecraft/world/entity/Mob
    //   1004: astore #24
    //   1006: aload #24
    //   1008: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1011: goto -> 1015
    //   1014: aconst_null
    //   1015: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1018: ldc_w 'skill'
    //   1021: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1024: dconst_0
    //   1025: dcmpl
    //   1026: ifeq -> 1063
    //   1029: aload_1
    //   1030: instanceof net/minecraft/world/entity/Mob
    //   1033: ifeq -> 1050
    //   1036: aload_1
    //   1037: checkcast net/minecraft/world/entity/Mob
    //   1040: astore #25
    //   1042: aload #25
    //   1044: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1047: goto -> 1051
    //   1050: aconst_null
    //   1051: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1054: ldc_w 'attack'
    //   1057: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1060: ifne -> 1099
    //   1063: aload_1
    //   1064: instanceof net/minecraft/world/entity/Mob
    //   1067: ifeq -> 1084
    //   1070: aload_1
    //   1071: checkcast net/minecraft/world/entity/Mob
    //   1074: astore #26
    //   1076: aload #26
    //   1078: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1081: goto -> 1085
    //   1084: aconst_null
    //   1085: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1088: ldc_w 'Damage'
    //   1091: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1094: dconst_0
    //   1095: dcmpl
    //   1096: ifne -> 1110
    //   1099: aload_1
    //   1100: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1103: ldc_w 'PRESS_Z'
    //   1106: iconst_1
    //   1107: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1110: aload_1
    //   1111: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1114: ldc 'cnt2'
    //   1116: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1119: ldc2_w 30.0
    //   1122: dcmpl
    //   1123: ifle -> 1137
    //   1126: aload_1
    //   1127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1130: ldc_w 'PRESS_Z'
    //   1133: iconst_0
    //   1134: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1137: aload_1
    //   1138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1141: ldc_w 'cnt6'
    //   1144: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1147: ldc2_w 5.0
    //   1150: dcmpl
    //   1151: iflt -> 1165
    //   1154: aload_1
    //   1155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1158: ldc_w 'PRESS_Z'
    //   1161: iconst_0
    //   1162: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1165: aload_1
    //   1166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1169: ldc_w 'PRESS_Z'
    //   1172: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1175: ifeq -> 1489
    //   1178: aload_1
    //   1179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1182: ldc 'cnt1'
    //   1184: aload_1
    //   1185: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1188: ldc 'cnt1'
    //   1190: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1193: ldc2_w 14.0
    //   1196: invokestatic min : (DD)D
    //   1199: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1202: ldc2_w 0.1
    //   1205: dstore #20
    //   1207: aload_1
    //   1208: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1211: ldc_w 'cnt6'
    //   1214: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1217: ldc2_w 5.0
    //   1220: dcmpl
    //   1221: ifle -> 1283
    //   1224: aload_1
    //   1225: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1228: ldc_w 'cnt6'
    //   1231: ldc2_w 5.0
    //   1234: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1237: aload_0
    //   1238: instanceof net/minecraft/world/level/Level
    //   1241: ifeq -> 1275
    //   1244: aload_0
    //   1245: checkcast net/minecraft/world/level/Level
    //   1248: astore #22
    //   1250: aload #22
    //   1252: invokevirtual m_5776_ : ()Z
    //   1255: ifne -> 1275
    //   1258: aload #22
    //   1260: aconst_null
    //   1261: dload #4
    //   1263: dload #6
    //   1265: dload #8
    //   1267: fconst_0
    //   1268: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1271: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1274: pop
    //   1275: ldc2_w 0.5
    //   1278: dstore #20
    //   1280: goto -> 1457
    //   1283: aload_1
    //   1284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1287: ldc_w 'cnt6'
    //   1290: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1293: ldc2_w 5.0
    //   1296: dcmpl
    //   1297: ifne -> 1321
    //   1300: aload_1
    //   1301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1304: ldc_w 'cnt6'
    //   1307: ldc2_w 5.0
    //   1310: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1313: ldc2_w 0.5
    //   1316: dstore #20
    //   1318: goto -> 1457
    //   1321: aload_1
    //   1322: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1325: ldc_w 'cnt6'
    //   1328: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1331: ldc2_w 5.0
    //   1334: dcmpg
    //   1335: ifge -> 1457
    //   1338: aload_1
    //   1339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1342: ldc_w 'cnt6'
    //   1345: aload_1
    //   1346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1349: ldc_w 'cnt6'
    //   1352: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1355: ldc2_w 0.1
    //   1358: dadd
    //   1359: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1362: aload_1
    //   1363: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1366: ldc_w 'cnt6'
    //   1369: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1372: ldc2_w 5.0
    //   1375: dcmpl
    //   1376: ifne -> 1403
    //   1379: aload_1
    //   1380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1383: ldc_w 'cnt6'
    //   1386: aload_1
    //   1387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1390: ldc_w 'cnt6'
    //   1393: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1396: ldc2_w 0.01
    //   1399: dadd
    //   1400: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1403: aload_1
    //   1404: instanceof net/minecraft/world/entity/player/Player
    //   1407: ifeq -> 1457
    //   1410: aload_1
    //   1411: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1414: aconst_null
    //   1415: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1418: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1421: dup
    //   1422: invokespecial <init> : ()V
    //   1425: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1428: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1431: getfield PlayerCursePowerChange : D
    //   1434: dconst_1
    //   1435: dsub
    //   1436: dstore #22
    //   1438: aload_1
    //   1439: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1442: aconst_null
    //   1443: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1446: dload #22
    //   1448: aload_1
    //   1449: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1454: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1457: aload_1
    //   1458: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1461: ldc_w 'cnt6'
    //   1464: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1467: ldc2_w 5.0
    //   1470: dcmpl
    //   1471: iflt -> 1483
    //   1474: aload_0
    //   1475: aload_1
    //   1476: dconst_1
    //   1477: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1480: goto -> 1489
    //   1483: aload_0
    //   1484: aload_1
    //   1485: dconst_0
    //   1486: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1489: aload_1
    //   1490: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1493: ldc 'cnt1'
    //   1495: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1498: ldc2_w 15.0
    //   1501: dcmpl
    //   1502: ifle -> 1538
    //   1505: aload_1
    //   1506: instanceof net/minecraft/world/entity/LivingEntity
    //   1509: ifeq -> 1527
    //   1512: aload_1
    //   1513: checkcast net/minecraft/world/entity/LivingEntity
    //   1516: astore #22
    //   1518: aload #22
    //   1520: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1523: iconst_1
    //   1524: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1527: aload_1
    //   1528: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1531: ldc_w 'skill'
    //   1534: dconst_0
    //   1535: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1538: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #27	-> 0
    //   #28	-> 4
    //   #29	-> 5
    //   #30	-> 7
    //   #31	-> 9
    //   #32	-> 12
    //   #33	-> 15
    //   #34	-> 18
    //   #35	-> 21
    //   #36	-> 24
    //   #37	-> 27
    //   #38	-> 30
    //   #39	-> 33
    //   #40	-> 36
    //   #41	-> 56
    //   #42	-> 76
    //   #43	-> 100
    //   #44	-> 121
    //   #45	-> 145
    //   #46	-> 180
    //   #47	-> 213
    //   #48	-> 233
    //   #49	-> 238
    //   #50	-> 252
    //   #51	-> 265
    //   #52	-> 274
    //   #53	-> 321
    //   #54	-> 334
    //   #55	-> 344
    //   #56	-> 394
    //   #57	-> 403
    //   #58	-> 441
    //   #59	-> 483
    //   #60	-> 521
    //   #61	-> 534
    //   #62	-> 566
    //   #63	-> 571
    //   #64	-> 590
    //   #66	-> 596
    //   #67	-> 600
    //   #68	-> 609
    //   #69	-> 618
    //   #70	-> 628
    //   #71	-> 638
    //   #72	-> 648
    //   #73	-> 658
    //   #74	-> 673
    //   #75	-> 683
    //   #78	-> 693
    //   #79	-> 701
    //   #81	-> 708
    //   #80	-> 713
    //   #81	-> 744
    //   #82	-> 778
    //   #78	-> 801
    //   #83	-> 804
    //   #84	-> 833
    //   #85	-> 846
    //   #86	-> 861
    //   #87	-> 869
    //   #88	-> 873
    //   #90	-> 885
    //   #93	-> 893
    //   #94	-> 897
    //   #56	-> 900
    //   #98	-> 906
    //   #99	-> 934
    //   #100	-> 945
    //   #101	-> 957
    //   #102	-> 993
    //   #103	-> 1029
    //   #104	-> 1063
    //   #105	-> 1099
    //   #108	-> 1110
    //   #109	-> 1126
    //   #111	-> 1137
    //   #112	-> 1154
    //   #115	-> 1165
    //   #116	-> 1178
    //   #117	-> 1202
    //   #118	-> 1207
    //   #119	-> 1224
    //   #120	-> 1237
    //   #121	-> 1258
    //   #122	-> 1275
    //   #123	-> 1283
    //   #124	-> 1300
    //   #125	-> 1313
    //   #126	-> 1321
    //   #127	-> 1338
    //   #128	-> 1362
    //   #129	-> 1379
    //   #131	-> 1403
    //   #133	-> 1410
    //   #134	-> 1438
    //   #141	-> 1457
    //   #142	-> 1474
    //   #144	-> 1483
    //   #147	-> 1489
    //   #148	-> 1505
    //   #149	-> 1518
    //   #150	-> 1527
    //   #152	-> 1538
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   89	32	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   134	46	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   193	40	22	_livingEntity7	Lnet/minecraft/world/entity/LivingEntity;
    //   265	9	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   289	25	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   357	25	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   673	20	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   600	93	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   819	27	25	_livingEntity31	Lnet/minecraft/world/entity/LivingEntity;
    //   861	8	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   566	327	24	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   534	359	23	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   397	509	22	index0	I
    //   919	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   970	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1006	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1042	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1076	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1250	25	22	_level	Lnet/minecraft/world/level/Level;
    //   1438	19	22	_setval	D
    //   1518	9	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1539	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1539	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1532	2	logic_a	Z
    //   9	1530	3	strong	Z
    //   12	1527	4	x_pos	D
    //   15	1524	6	y_pos	D
    //   18	1521	8	z_pos	D
    //   21	1518	10	HP	D
    //   24	1515	12	pitch	D
    //   27	1512	14	yaw	D
    //   30	1509	16	picth	D
    //   33	1506	18	CNT6	D
    //   36	1503	20	strength	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueSlicingExorcismProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */