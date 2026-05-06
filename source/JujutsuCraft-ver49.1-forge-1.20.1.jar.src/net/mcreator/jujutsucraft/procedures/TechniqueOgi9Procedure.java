package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueOgi9Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: iconst_0
    //   16: istore #11
    //   18: iconst_0
    //   19: istore #12
    //   21: iconst_0
    //   22: istore #13
    //   24: iconst_0
    //   25: istore #14
    //   27: iconst_0
    //   28: istore #15
    //   30: dconst_0
    //   31: dstore #16
    //   33: dconst_0
    //   34: dstore #18
    //   36: dconst_0
    //   37: dstore #20
    //   39: dconst_0
    //   40: dstore #22
    //   42: dconst_0
    //   43: dstore #24
    //   45: dconst_0
    //   46: dstore #26
    //   48: dconst_0
    //   49: dstore #28
    //   51: dconst_0
    //   52: dstore #30
    //   54: dconst_0
    //   55: dstore #32
    //   57: dconst_0
    //   58: dstore #34
    //   60: dconst_0
    //   61: dstore #36
    //   63: dconst_0
    //   64: dstore #38
    //   66: dconst_0
    //   67: dstore #40
    //   69: dconst_0
    //   70: dstore #42
    //   72: dconst_0
    //   73: dstore #44
    //   75: dconst_0
    //   76: dstore #46
    //   78: dconst_0
    //   79: dstore #48
    //   81: dconst_0
    //   82: dstore #50
    //   84: dconst_0
    //   85: dstore #52
    //   87: dconst_0
    //   88: dstore #54
    //   90: dconst_0
    //   91: dstore #56
    //   93: dconst_0
    //   94: dstore #58
    //   96: dconst_0
    //   97: dstore #60
    //   99: dconst_0
    //   100: dstore #62
    //   102: dconst_0
    //   103: dstore #64
    //   105: dconst_1
    //   106: aload #7
    //   108: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   111: ldc 'cnt6'
    //   113: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   116: ldc2_w 0.1
    //   119: dmul
    //   120: dadd
    //   121: dstore #60
    //   123: aload #7
    //   125: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   128: dconst_1
    //   129: aload #7
    //   131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   134: ldc 'cnt10'
    //   136: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   139: dadd
    //   140: dmul
    //   141: dstore #64
    //   143: aload #7
    //   145: instanceof net/minecraft/world/entity/LivingEntity
    //   148: ifeq -> 205
    //   151: aload #7
    //   153: checkcast net/minecraft/world/entity/LivingEntity
    //   156: astore #66
    //   158: aload #66
    //   160: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   163: invokevirtual m_5776_ : ()Z
    //   166: ifne -> 205
    //   169: aload #66
    //   171: new net/minecraft/world/effect/MobEffectInstance
    //   174: dup
    //   175: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   178: invokevirtual get : ()Ljava/lang/Object;
    //   181: checkcast net/minecraft/world/effect/MobEffect
    //   184: aload #7
    //   186: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   189: ldc 'COOLDOWN_TICKS'
    //   191: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   194: d2i
    //   195: iconst_0
    //   196: iconst_0
    //   197: iconst_0
    //   198: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   201: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   204: pop
    //   205: aload #7
    //   207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   210: ldc 'cnt1'
    //   212: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   215: ldc2_w 40.0
    //   218: dcmpg
    //   219: ifge -> 1685
    //   222: aload #7
    //   224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   227: ldc 'cnt1'
    //   229: aload #7
    //   231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   234: ldc 'cnt1'
    //   236: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   239: dconst_1
    //   240: dadd
    //   241: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   244: aload #7
    //   246: instanceof net/minecraft/world/entity/LivingEntity
    //   249: ifeq -> 291
    //   252: aload #7
    //   254: checkcast net/minecraft/world/entity/LivingEntity
    //   257: astore #66
    //   259: aload #66
    //   261: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   264: invokevirtual m_5776_ : ()Z
    //   267: ifne -> 291
    //   270: aload #66
    //   272: new net/minecraft/world/effect/MobEffectInstance
    //   275: dup
    //   276: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   279: iconst_5
    //   280: bipush #19
    //   282: iconst_0
    //   283: iconst_0
    //   284: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   287: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   290: pop
    //   291: aload #7
    //   293: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   296: ldc 'cnt1'
    //   298: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   301: ldc2_w 20.0
    //   304: dcmpl
    //   305: ifle -> 830
    //   308: aload #7
    //   310: astore #66
    //   312: aload #66
    //   314: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   317: invokevirtual m_5776_ : ()Z
    //   320: ifne -> 414
    //   323: aload #66
    //   325: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   328: ifnull -> 414
    //   331: aload #66
    //   333: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   336: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   339: new net/minecraft/commands/CommandSourceStack
    //   342: dup
    //   343: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   346: aload #66
    //   348: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   351: aload #66
    //   353: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   356: aload #66
    //   358: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   361: instanceof net/minecraft/server/level/ServerLevel
    //   364: ifeq -> 378
    //   367: aload #66
    //   369: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   372: checkcast net/minecraft/server/level/ServerLevel
    //   375: goto -> 379
    //   378: aconst_null
    //   379: iconst_4
    //   380: aload #66
    //   382: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   385: invokeinterface getString : ()Ljava/lang/String;
    //   390: aload #66
    //   392: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   395: aload #66
    //   397: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   400: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   403: aload #66
    //   405: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   408: ldc 'stopsound @s'
    //   410: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   413: pop
    //   414: aload #7
    //   416: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   419: ldc 'cnt1'
    //   421: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   424: ldc2_w 25.0
    //   427: dcmpg
    //   428: ifgt -> 684
    //   431: aload #7
    //   433: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   436: ldc 'cnt1'
    //   438: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   441: ldc2_w 21.0
    //   444: dcmpl
    //   445: ifne -> 615
    //   448: aload #7
    //   450: instanceof net/minecraft/world/entity/LivingEntity
    //   453: ifeq -> 501
    //   456: aload #7
    //   458: checkcast net/minecraft/world/entity/LivingEntity
    //   461: astore #66
    //   463: aload #66
    //   465: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   468: invokevirtual m_5776_ : ()Z
    //   471: ifne -> 501
    //   474: aload #66
    //   476: new net/minecraft/world/effect/MobEffectInstance
    //   479: dup
    //   480: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   483: invokevirtual get : ()Ljava/lang/Object;
    //   486: checkcast net/minecraft/world/effect/MobEffect
    //   489: bipush #60
    //   491: iconst_0
    //   492: iconst_1
    //   493: iconst_1
    //   494: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   497: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   500: pop
    //   501: aload #7
    //   503: instanceof net/minecraft/world/entity/LivingEntity
    //   506: ifeq -> 556
    //   509: aload #7
    //   511: checkcast net/minecraft/world/entity/LivingEntity
    //   514: astore #66
    //   516: aload #66
    //   518: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   521: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   524: invokevirtual get : ()Ljava/lang/Object;
    //   527: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   530: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   533: ifeq -> 556
    //   536: aload #66
    //   538: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   541: invokevirtual get : ()Ljava/lang/Object;
    //   544: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   547: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   550: ldc2_w -16.0
    //   553: invokevirtual m_22100_ : (D)V
    //   556: aload #7
    //   558: instanceof net/minecraft/world/entity/LivingEntity
    //   561: ifeq -> 609
    //   564: aload #7
    //   566: checkcast net/minecraft/world/entity/LivingEntity
    //   569: astore #66
    //   571: aload #66
    //   573: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   576: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   579: invokevirtual get : ()Ljava/lang/Object;
    //   582: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   585: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   588: ifeq -> 609
    //   591: aload #66
    //   593: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   596: invokevirtual get : ()Ljava/lang/Object;
    //   599: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   602: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   605: dconst_0
    //   606: invokevirtual m_22100_ : (D)V
    //   609: aload_0
    //   610: aload #7
    //   612: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   615: iconst_0
    //   616: istore #66
    //   618: iload #66
    //   620: iconst_2
    //   621: if_icmpge -> 684
    //   624: aload_0
    //   625: ldc2_w 9.0
    //   628: ldc2_w 90.0
    //   631: ldc2_w 8.0
    //   634: dconst_0
    //   635: ldc2_w 3.0
    //   638: aload #7
    //   640: invokevirtual m_20185_ : ()D
    //   643: aload #7
    //   645: invokevirtual m_20185_ : ()D
    //   648: aload #7
    //   650: invokevirtual m_20186_ : ()D
    //   653: invokestatic random : ()D
    //   656: dadd
    //   657: aload #7
    //   659: invokevirtual m_20186_ : ()D
    //   662: dconst_0
    //   663: aload #7
    //   665: invokevirtual m_20189_ : ()D
    //   668: aload #7
    //   670: invokevirtual m_20189_ : ()D
    //   673: ldc 'jujutsucraft:particle_curse_power_blue'
    //   675: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   678: iinc #66, 1
    //   681: goto -> 618
    //   684: aload #7
    //   686: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   689: ldc 'cnt1'
    //   691: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   694: ldc2_w 38.0
    //   697: dcmpl
    //   698: ifle -> 3936
    //   701: aload_0
    //   702: aload #7
    //   704: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   707: ifeq -> 801
    //   710: aload #7
    //   712: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   715: ldc 'cnt1'
    //   717: aload #7
    //   719: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   722: ldc 'cnt1'
    //   724: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   727: ldc2_w 39.0
    //   730: invokestatic max : (DD)D
    //   733: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   736: aload #7
    //   738: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   741: ldc 'x_power'
    //   743: aload #7
    //   745: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   748: getfield f_82479_ : D
    //   751: dconst_1
    //   752: dmul
    //   753: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   756: aload #7
    //   758: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   761: ldc_w 'y_power'
    //   764: aload #7
    //   766: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   769: getfield f_82480_ : D
    //   772: dconst_1
    //   773: dmul
    //   774: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   777: aload #7
    //   779: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   782: ldc_w 'z_power'
    //   785: aload #7
    //   787: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   790: getfield f_82481_ : D
    //   793: dconst_1
    //   794: dmul
    //   795: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   798: goto -> 3936
    //   801: aload #7
    //   803: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   806: ldc 'cnt1'
    //   808: aload #7
    //   810: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   813: ldc 'cnt1'
    //   815: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   818: ldc2_w 38.0
    //   821: invokestatic min : (DD)D
    //   824: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   827: goto -> 3936
    //   830: aload_0
    //   831: instanceof net/minecraft/server/level/ServerLevel
    //   834: ifeq -> 899
    //   837: aload_0
    //   838: checkcast net/minecraft/server/level/ServerLevel
    //   841: astore #66
    //   843: aload #66
    //   845: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   848: invokevirtual get : ()Ljava/lang/Object;
    //   851: checkcast net/minecraft/core/particles/SimpleParticleType
    //   854: aload #7
    //   856: invokevirtual m_20185_ : ()D
    //   859: aload #7
    //   861: invokevirtual m_20186_ : ()D
    //   864: aload #7
    //   866: invokevirtual m_20189_ : ()D
    //   869: ldc2_w 2.0
    //   872: dload #64
    //   874: dmul
    //   875: d2i
    //   876: ldc2_w 0.25
    //   879: dload #64
    //   881: dmul
    //   882: ldc2_w 0.1
    //   885: dload #64
    //   887: dmul
    //   888: ldc2_w 0.25
    //   891: dload #64
    //   893: dmul
    //   894: dconst_1
    //   895: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   898: pop
    //   899: aload #7
    //   901: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   904: ldc 'cnt1'
    //   906: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   909: dconst_1
    //   910: dcmpl
    //   911: ifne -> 1013
    //   914: aload_0
    //   915: instanceof net/minecraft/world/level/Level
    //   918: ifeq -> 1013
    //   921: aload_0
    //   922: checkcast net/minecraft/world/level/Level
    //   925: astore #66
    //   927: aload #66
    //   929: invokevirtual m_5776_ : ()Z
    //   932: ifne -> 977
    //   935: aload #66
    //   937: aconst_null
    //   938: dload_1
    //   939: dload_3
    //   940: dload #5
    //   942: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   945: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   948: new net/minecraft/resources/ResourceLocation
    //   951: dup
    //   952: ldc_w 'block.end_gateway.spawn'
    //   955: invokespecial <init> : (Ljava/lang/String;)V
    //   958: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   963: checkcast net/minecraft/sounds/SoundEvent
    //   966: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   969: fconst_1
    //   970: fconst_1
    //   971: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   974: goto -> 1013
    //   977: aload #66
    //   979: dload_1
    //   980: dload_3
    //   981: dload #5
    //   983: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   986: new net/minecraft/resources/ResourceLocation
    //   989: dup
    //   990: ldc_w 'block.end_gateway.spawn'
    //   993: invokespecial <init> : (Ljava/lang/String;)V
    //   996: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1001: checkcast net/minecraft/sounds/SoundEvent
    //   1004: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1007: fconst_1
    //   1008: fconst_1
    //   1009: iconst_0
    //   1010: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1013: iconst_0
    //   1014: istore #66
    //   1016: iload #66
    //   1018: iconst_2
    //   1019: if_icmpge -> 1082
    //   1022: aload_0
    //   1023: ldc2_w 9.0
    //   1026: ldc2_w 90.0
    //   1029: dconst_0
    //   1030: ldc2_w 16.0
    //   1033: ldc2_w 3.0
    //   1036: aload #7
    //   1038: invokevirtual m_20185_ : ()D
    //   1041: aload #7
    //   1043: invokevirtual m_20185_ : ()D
    //   1046: aload #7
    //   1048: invokevirtual m_20186_ : ()D
    //   1051: aload #7
    //   1053: invokevirtual m_20186_ : ()D
    //   1056: invokestatic random : ()D
    //   1059: dadd
    //   1060: dconst_0
    //   1061: aload #7
    //   1063: invokevirtual m_20189_ : ()D
    //   1066: aload #7
    //   1068: invokevirtual m_20189_ : ()D
    //   1071: ldc 'jujutsucraft:particle_curse_power_blue'
    //   1073: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1076: iinc #66, 1
    //   1079: goto -> 1016
    //   1082: aload #7
    //   1084: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1087: ldc 'cnt1'
    //   1089: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1092: ldc2_w 19.0
    //   1095: dcmpl
    //   1096: iflt -> 1642
    //   1099: aload #7
    //   1101: instanceof net/minecraft/world/entity/Mob
    //   1104: ifeq -> 1122
    //   1107: aload #7
    //   1109: checkcast net/minecraft/world/entity/Mob
    //   1112: astore #66
    //   1114: aload #66
    //   1116: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1119: goto -> 1123
    //   1122: aconst_null
    //   1123: instanceof net/minecraft/world/entity/LivingEntity
    //   1126: ifeq -> 1344
    //   1129: aload #7
    //   1131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1134: ldc_w 'PRESS_Z'
    //   1137: iconst_0
    //   1138: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1141: aload #7
    //   1143: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1146: ldc2_w 12.0
    //   1149: dcmpl
    //   1150: ifle -> 1315
    //   1153: aload #7
    //   1155: instanceof net/minecraft/world/entity/Mob
    //   1158: ifeq -> 1176
    //   1161: aload #7
    //   1163: checkcast net/minecraft/world/entity/Mob
    //   1166: astore #67
    //   1168: aload #67
    //   1170: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1173: goto -> 1177
    //   1176: aconst_null
    //   1177: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1180: ldc_w 'skill'
    //   1183: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1186: dconst_0
    //   1187: dcmpl
    //   1188: ifeq -> 1303
    //   1191: aload #7
    //   1193: instanceof net/minecraft/world/entity/Mob
    //   1196: ifeq -> 1214
    //   1199: aload #7
    //   1201: checkcast net/minecraft/world/entity/Mob
    //   1204: astore #68
    //   1206: aload #68
    //   1208: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1211: goto -> 1215
    //   1214: aconst_null
    //   1215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1218: ldc_w 'skill'
    //   1221: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1224: dconst_0
    //   1225: dcmpl
    //   1226: ifeq -> 1265
    //   1229: aload #7
    //   1231: instanceof net/minecraft/world/entity/Mob
    //   1234: ifeq -> 1252
    //   1237: aload #7
    //   1239: checkcast net/minecraft/world/entity/Mob
    //   1242: astore #69
    //   1244: aload #69
    //   1246: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1249: goto -> 1253
    //   1252: aconst_null
    //   1253: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1256: ldc_w 'attack'
    //   1259: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1262: ifne -> 1303
    //   1265: aload #7
    //   1267: instanceof net/minecraft/world/entity/Mob
    //   1270: ifeq -> 1288
    //   1273: aload #7
    //   1275: checkcast net/minecraft/world/entity/Mob
    //   1278: astore #70
    //   1280: aload #70
    //   1282: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1285: goto -> 1289
    //   1288: aconst_null
    //   1289: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1292: ldc_w 'Damage'
    //   1295: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1298: dconst_0
    //   1299: dcmpl
    //   1300: ifne -> 1315
    //   1303: aload #7
    //   1305: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1308: ldc_w 'PRESS_Z'
    //   1311: iconst_1
    //   1312: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1315: aload #7
    //   1317: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1320: ldc 'cnt6'
    //   1322: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1325: ldc2_w 5.0
    //   1328: dcmpl
    //   1329: iflt -> 1344
    //   1332: aload #7
    //   1334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1337: ldc_w 'PRESS_Z'
    //   1340: iconst_0
    //   1341: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1344: aload #7
    //   1346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1349: ldc 'cnt6'
    //   1351: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1354: ldc2_w 5.0
    //   1357: dcmpg
    //   1358: ifge -> 1448
    //   1361: aload #7
    //   1363: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1366: ldc 'cnt6'
    //   1368: aload #7
    //   1370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1373: ldc 'cnt6'
    //   1375: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1378: ldc2_w 0.1
    //   1381: dadd
    //   1382: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1385: aload #7
    //   1387: instanceof net/minecraft/world/entity/player/Player
    //   1390: ifeq -> 1571
    //   1393: aload #7
    //   1395: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1398: aconst_null
    //   1399: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1402: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1405: dup
    //   1406: invokespecial <init> : ()V
    //   1409: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1412: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1415: getfield PlayerCursePowerChange : D
    //   1418: ldc2_w 2.0
    //   1421: dsub
    //   1422: dstore #66
    //   1424: aload #7
    //   1426: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1429: aconst_null
    //   1430: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1433: dload #66
    //   1435: aload #7
    //   1437: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1442: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1445: goto -> 1571
    //   1448: aload #7
    //   1450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1453: ldc 'cnt6'
    //   1455: ldc2_w 5.0
    //   1458: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1461: aload #7
    //   1463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1466: ldc_w 'cnt7'
    //   1469: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1472: dconst_0
    //   1473: dcmpl
    //   1474: ifne -> 1571
    //   1477: aload #7
    //   1479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1482: ldc_w 'cnt7'
    //   1485: dconst_1
    //   1486: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1489: aload_0
    //   1490: instanceof net/minecraft/world/level/Level
    //   1493: ifeq -> 1525
    //   1496: aload_0
    //   1497: checkcast net/minecraft/world/level/Level
    //   1500: astore #66
    //   1502: aload #66
    //   1504: invokevirtual m_5776_ : ()Z
    //   1507: ifne -> 1525
    //   1510: aload #66
    //   1512: aconst_null
    //   1513: dload_1
    //   1514: dload_3
    //   1515: dload #5
    //   1517: fconst_0
    //   1518: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1521: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1524: pop
    //   1525: aload_0
    //   1526: instanceof net/minecraft/server/level/ServerLevel
    //   1529: ifeq -> 1571
    //   1532: aload_0
    //   1533: checkcast net/minecraft/server/level/ServerLevel
    //   1536: astore #66
    //   1538: aload #66
    //   1540: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1543: invokevirtual get : ()Ljava/lang/Object;
    //   1546: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1549: dload_1
    //   1550: dload_3
    //   1551: dload #5
    //   1553: bipush #20
    //   1555: ldc2_w 0.5
    //   1558: ldc2_w 0.5
    //   1561: ldc2_w 0.5
    //   1564: ldc2_w 1.5
    //   1567: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1570: pop
    //   1571: aload #7
    //   1573: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1576: ldc 'cnt6'
    //   1578: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1581: ldc2_w 5.0
    //   1584: dcmpl
    //   1585: iflt -> 1642
    //   1588: aload_0
    //   1589: ldc2_w 9.0
    //   1592: ldc2_w 90.0
    //   1595: dconst_0
    //   1596: ldc2_w 16.0
    //   1599: ldc2_w 3.0
    //   1602: aload #7
    //   1604: invokevirtual m_20185_ : ()D
    //   1607: aload #7
    //   1609: invokevirtual m_20185_ : ()D
    //   1612: aload #7
    //   1614: invokevirtual m_20186_ : ()D
    //   1617: aload #7
    //   1619: invokevirtual m_20186_ : ()D
    //   1622: invokestatic random : ()D
    //   1625: dadd
    //   1626: dconst_0
    //   1627: aload #7
    //   1629: invokevirtual m_20189_ : ()D
    //   1632: aload #7
    //   1634: invokevirtual m_20189_ : ()D
    //   1637: ldc 'jujutsucraft:particle_curse_power_blue'
    //   1639: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1642: aload #7
    //   1644: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1647: ldc_w 'PRESS_Z'
    //   1650: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1653: ifeq -> 3936
    //   1656: aload #7
    //   1658: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1661: ldc 'cnt1'
    //   1663: aload #7
    //   1665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1668: ldc 'cnt1'
    //   1670: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1673: ldc2_w 19.0
    //   1676: invokestatic min : (DD)D
    //   1679: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1682: goto -> 3936
    //   1685: aload #7
    //   1687: instanceof net/minecraft/world/entity/LivingEntity
    //   1690: ifeq -> 1732
    //   1693: aload #7
    //   1695: checkcast net/minecraft/world/entity/LivingEntity
    //   1698: astore #66
    //   1700: aload #66
    //   1702: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1705: invokevirtual m_5776_ : ()Z
    //   1708: ifne -> 1732
    //   1711: aload #66
    //   1713: new net/minecraft/world/effect/MobEffectInstance
    //   1716: dup
    //   1717: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1720: iconst_5
    //   1721: bipush #19
    //   1723: iconst_0
    //   1724: iconst_0
    //   1725: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1728: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1731: pop
    //   1732: aload #7
    //   1734: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1737: ldc_w 'cnt3'
    //   1740: aload #7
    //   1742: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1745: ldc_w 'cnt3'
    //   1748: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1751: dconst_1
    //   1752: dadd
    //   1753: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1756: aload #7
    //   1758: new net/minecraft/world/phys/Vec3
    //   1761: dup
    //   1762: dconst_0
    //   1763: dconst_0
    //   1764: dconst_0
    //   1765: invokespecial <init> : (DDD)V
    //   1768: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1771: aload #7
    //   1773: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1776: ldc_w 'cnt3'
    //   1779: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1782: dconst_1
    //   1783: dcmpg
    //   1784: ifgt -> 3694
    //   1787: aload #7
    //   1789: instanceof net/minecraft/world/entity/LivingEntity
    //   1792: ifeq -> 1811
    //   1795: aload #7
    //   1797: checkcast net/minecraft/world/entity/LivingEntity
    //   1800: astore #66
    //   1802: aload #66
    //   1804: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1807: iconst_1
    //   1808: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1811: aload #7
    //   1813: instanceof net/minecraft/world/entity/LivingEntity
    //   1816: ifeq -> 1866
    //   1819: aload #7
    //   1821: checkcast net/minecraft/world/entity/LivingEntity
    //   1824: astore #66
    //   1826: aload #66
    //   1828: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1831: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1834: invokevirtual get : ()Ljava/lang/Object;
    //   1837: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1840: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1843: ifeq -> 1866
    //   1846: aload #66
    //   1848: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1851: invokevirtual get : ()Ljava/lang/Object;
    //   1854: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1857: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1860: ldc2_w 101.0
    //   1863: invokevirtual m_22100_ : (D)V
    //   1866: aload #7
    //   1868: instanceof net/minecraft/world/entity/LivingEntity
    //   1871: ifeq -> 1919
    //   1874: aload #7
    //   1876: checkcast net/minecraft/world/entity/LivingEntity
    //   1879: astore #66
    //   1881: aload #66
    //   1883: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1886: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1889: invokevirtual get : ()Ljava/lang/Object;
    //   1892: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1895: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1898: ifeq -> 1919
    //   1901: aload #66
    //   1903: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1906: invokevirtual get : ()Ljava/lang/Object;
    //   1909: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1912: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1915: dconst_0
    //   1916: invokevirtual m_22100_ : (D)V
    //   1919: aload_0
    //   1920: aload #7
    //   1922: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1925: aload #7
    //   1927: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1930: ldc_w 'yaw'
    //   1933: aload #7
    //   1935: invokevirtual m_146908_ : ()F
    //   1938: f2d
    //   1939: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1942: aload #7
    //   1944: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1947: ldc_w 'pitch'
    //   1950: aload #7
    //   1952: invokevirtual m_146909_ : ()F
    //   1955: f2d
    //   1956: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1959: aload_0
    //   1960: instanceof net/minecraft/server/level/ServerLevel
    //   1963: ifeq -> 2030
    //   1966: aload_0
    //   1967: checkcast net/minecraft/server/level/ServerLevel
    //   1970: astore #66
    //   1972: aload #66
    //   1974: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1977: invokevirtual get : ()Ljava/lang/Object;
    //   1980: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1983: aload #7
    //   1985: invokevirtual m_20185_ : ()D
    //   1988: aload #7
    //   1990: invokevirtual m_20186_ : ()D
    //   1993: aload #7
    //   1995: invokevirtual m_20189_ : ()D
    //   1998: ldc2_w 25.0
    //   2001: dload #64
    //   2003: dmul
    //   2004: d2i
    //   2005: ldc2_w 0.1
    //   2008: dload #64
    //   2010: dmul
    //   2011: ldc2_w 0.1
    //   2014: dload #64
    //   2016: dmul
    //   2017: ldc2_w 0.1
    //   2020: dload #64
    //   2022: dmul
    //   2023: ldc2_w 3.0
    //   2026: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2029: pop
    //   2030: aload_0
    //   2031: instanceof net/minecraft/server/level/ServerLevel
    //   2034: ifeq -> 2101
    //   2037: aload_0
    //   2038: checkcast net/minecraft/server/level/ServerLevel
    //   2041: astore #66
    //   2043: aload #66
    //   2045: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2048: invokevirtual get : ()Ljava/lang/Object;
    //   2051: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2054: aload #7
    //   2056: invokevirtual m_20185_ : ()D
    //   2059: aload #7
    //   2061: invokevirtual m_20186_ : ()D
    //   2064: aload #7
    //   2066: invokevirtual m_20189_ : ()D
    //   2069: ldc2_w 25.0
    //   2072: dload #64
    //   2074: dmul
    //   2075: d2i
    //   2076: ldc2_w 0.1
    //   2079: dload #64
    //   2081: dmul
    //   2082: ldc2_w 0.1
    //   2085: dload #64
    //   2087: dmul
    //   2088: ldc2_w 0.1
    //   2091: dload #64
    //   2093: dmul
    //   2094: ldc2_w 3.0
    //   2097: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2100: pop
    //   2101: aload_0
    //   2102: instanceof net/minecraft/world/level/Level
    //   2105: ifeq -> 2234
    //   2108: aload_0
    //   2109: checkcast net/minecraft/world/level/Level
    //   2112: astore #66
    //   2114: aload #66
    //   2116: invokevirtual m_5776_ : ()Z
    //   2119: ifne -> 2181
    //   2122: aload #66
    //   2124: aconst_null
    //   2125: aload #7
    //   2127: invokevirtual m_20185_ : ()D
    //   2130: aload #7
    //   2132: invokevirtual m_20186_ : ()D
    //   2135: aload #7
    //   2137: invokevirtual m_20189_ : ()D
    //   2140: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2143: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2146: new net/minecraft/resources/ResourceLocation
    //   2149: dup
    //   2150: ldc_w 'jujutsucraft:sword_sweep'
    //   2153: invokespecial <init> : (Ljava/lang/String;)V
    //   2156: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2161: checkcast net/minecraft/sounds/SoundEvent
    //   2164: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2167: ldc2_w 4.0
    //   2170: dload #64
    //   2172: dmul
    //   2173: d2f
    //   2174: fconst_1
    //   2175: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2178: goto -> 2234
    //   2181: aload #66
    //   2183: aload #7
    //   2185: invokevirtual m_20185_ : ()D
    //   2188: aload #7
    //   2190: invokevirtual m_20186_ : ()D
    //   2193: aload #7
    //   2195: invokevirtual m_20189_ : ()D
    //   2198: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2201: new net/minecraft/resources/ResourceLocation
    //   2204: dup
    //   2205: ldc_w 'jujutsucraft:sword_sweep'
    //   2208: invokespecial <init> : (Ljava/lang/String;)V
    //   2211: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2216: checkcast net/minecraft/sounds/SoundEvent
    //   2219: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2222: ldc2_w 4.0
    //   2225: dload #64
    //   2227: dmul
    //   2228: d2f
    //   2229: fconst_1
    //   2230: iconst_0
    //   2231: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2234: aload_0
    //   2235: instanceof net/minecraft/world/level/Level
    //   2238: ifeq -> 2367
    //   2241: aload_0
    //   2242: checkcast net/minecraft/world/level/Level
    //   2245: astore #66
    //   2247: aload #66
    //   2249: invokevirtual m_5776_ : ()Z
    //   2252: ifne -> 2314
    //   2255: aload #66
    //   2257: aconst_null
    //   2258: aload #7
    //   2260: invokevirtual m_20185_ : ()D
    //   2263: aload #7
    //   2265: invokevirtual m_20186_ : ()D
    //   2268: aload #7
    //   2270: invokevirtual m_20189_ : ()D
    //   2273: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2276: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2279: new net/minecraft/resources/ResourceLocation
    //   2282: dup
    //   2283: ldc_w 'block.end_gateway.spawn'
    //   2286: invokespecial <init> : (Ljava/lang/String;)V
    //   2289: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2294: checkcast net/minecraft/sounds/SoundEvent
    //   2297: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2300: ldc2_w 4.0
    //   2303: dload #64
    //   2305: dmul
    //   2306: d2f
    //   2307: fconst_1
    //   2308: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2311: goto -> 2367
    //   2314: aload #66
    //   2316: aload #7
    //   2318: invokevirtual m_20185_ : ()D
    //   2321: aload #7
    //   2323: invokevirtual m_20186_ : ()D
    //   2326: aload #7
    //   2328: invokevirtual m_20189_ : ()D
    //   2331: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2334: new net/minecraft/resources/ResourceLocation
    //   2337: dup
    //   2338: ldc_w 'block.end_gateway.spawn'
    //   2341: invokespecial <init> : (Ljava/lang/String;)V
    //   2344: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2349: checkcast net/minecraft/sounds/SoundEvent
    //   2352: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2355: ldc2_w 4.0
    //   2358: dload #64
    //   2360: dmul
    //   2361: d2f
    //   2362: fconst_1
    //   2363: iconst_0
    //   2364: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2367: iconst_0
    //   2368: istore #66
    //   2370: iload #66
    //   2372: ldc2_w 32.0
    //   2375: dload #64
    //   2377: dmul
    //   2378: d2i
    //   2379: if_icmpge -> 3286
    //   2382: invokestatic random : ()D
    //   2385: ldc2_w 0.75
    //   2388: dcmpg
    //   2389: ifge -> 2470
    //   2392: aload_0
    //   2393: instanceof net/minecraft/server/level/ServerLevel
    //   2396: ifeq -> 2470
    //   2399: aload_0
    //   2400: checkcast net/minecraft/server/level/ServerLevel
    //   2403: astore #67
    //   2405: aload #67
    //   2407: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2410: invokevirtual get : ()Ljava/lang/Object;
    //   2413: checkcast net/minecraft/core/particles/SimpleParticleType
    //   2416: aload #7
    //   2418: invokevirtual m_20185_ : ()D
    //   2421: aload #7
    //   2423: invokevirtual m_20186_ : ()D
    //   2426: aload #7
    //   2428: invokevirtual m_20206_ : ()F
    //   2431: f2d
    //   2432: ldc2_w 0.5
    //   2435: dmul
    //   2436: dadd
    //   2437: aload #7
    //   2439: invokevirtual m_20189_ : ()D
    //   2442: dconst_1
    //   2443: dload #64
    //   2445: dmul
    //   2446: d2i
    //   2447: ldc2_w 0.1
    //   2450: dload #64
    //   2452: dmul
    //   2453: ldc2_w 0.1
    //   2456: dload #64
    //   2458: dmul
    //   2459: ldc2_w 0.1
    //   2462: dload #64
    //   2464: dmul
    //   2465: dconst_1
    //   2466: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2469: pop
    //   2470: dload #16
    //   2472: dconst_1
    //   2473: dadd
    //   2474: dstore #16
    //   2476: dload #16
    //   2478: dconst_0
    //   2479: dcmpl
    //   2480: ifle -> 2681
    //   2483: aload #7
    //   2485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2488: ldc_w 'Damage'
    //   2491: ldc2_w 40.0
    //   2494: dload #60
    //   2496: dmul
    //   2497: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2500: aload #7
    //   2502: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2505: ldc_w 'Range'
    //   2508: ldc2_w 5.0
    //   2511: dload #64
    //   2513: dmul
    //   2514: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2517: aload #7
    //   2519: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2522: ldc_w 'knockback'
    //   2525: dconst_1
    //   2526: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2529: aload #7
    //   2531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2534: ldc_w 'effect'
    //   2537: ldc2_w 5.0
    //   2540: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2543: aload #7
    //   2545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2548: ldc_w 'projectile_type'
    //   2551: ldc2_w 2.0
    //   2554: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2557: aload #7
    //   2559: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2562: ldc_w 'attack'
    //   2565: iconst_1
    //   2566: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2569: aload_0
    //   2570: aload #7
    //   2572: invokevirtual m_20185_ : ()D
    //   2575: aload #7
    //   2577: invokevirtual m_20186_ : ()D
    //   2580: aload #7
    //   2582: invokevirtual m_20206_ : ()F
    //   2585: f2d
    //   2586: ldc2_w 0.5
    //   2589: dmul
    //   2590: dadd
    //   2591: aload #7
    //   2593: invokevirtual m_20189_ : ()D
    //   2596: aload #7
    //   2598: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2601: aload_0
    //   2602: ldc2_w 16.0
    //   2605: aload #7
    //   2607: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2610: ldc_w 'pitch'
    //   2613: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2616: dconst_0
    //   2617: ldc2_w 16.0
    //   2620: ldc2_w 3.0
    //   2623: aload #7
    //   2625: invokevirtual m_20185_ : ()D
    //   2628: aload #7
    //   2630: invokevirtual m_20185_ : ()D
    //   2633: aload #7
    //   2635: invokevirtual m_20186_ : ()D
    //   2638: aload #7
    //   2640: invokevirtual m_20186_ : ()D
    //   2643: aload #7
    //   2645: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2648: ldc_w 'yaw'
    //   2651: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2654: aload #7
    //   2656: invokevirtual m_20189_ : ()D
    //   2659: aload #7
    //   2661: invokevirtual m_20189_ : ()D
    //   2664: ldc 'jujutsucraft:particle_curse_power_blue'
    //   2666: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2669: ldc2_w 5.0
    //   2672: dload #64
    //   2674: dmul
    //   2675: ldc2_w -0.5
    //   2678: dmul
    //   2679: dstore #16
    //   2681: aload #7
    //   2683: astore #67
    //   2685: aload #67
    //   2687: aload #7
    //   2689: invokevirtual m_20185_ : ()D
    //   2692: aload #7
    //   2694: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2697: ldc 'x_power'
    //   2699: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2702: dadd
    //   2703: aload #7
    //   2705: invokevirtual m_20186_ : ()D
    //   2708: aload #7
    //   2710: invokevirtual m_20189_ : ()D
    //   2713: invokevirtual m_6021_ : (DDD)V
    //   2716: aload #67
    //   2718: instanceof net/minecraft/server/level/ServerPlayer
    //   2721: ifeq -> 2775
    //   2724: aload #67
    //   2726: checkcast net/minecraft/server/level/ServerPlayer
    //   2729: astore #68
    //   2731: aload #68
    //   2733: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2736: aload #7
    //   2738: invokevirtual m_20185_ : ()D
    //   2741: aload #7
    //   2743: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2746: ldc 'x_power'
    //   2748: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2751: dadd
    //   2752: aload #7
    //   2754: invokevirtual m_20186_ : ()D
    //   2757: aload #7
    //   2759: invokevirtual m_20189_ : ()D
    //   2762: aload #67
    //   2764: invokevirtual m_146908_ : ()F
    //   2767: aload #67
    //   2769: invokevirtual m_146909_ : ()F
    //   2772: invokevirtual m_9774_ : (DDDFF)V
    //   2775: aload_0
    //   2776: aload #7
    //   2778: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   2781: ifeq -> 2878
    //   2784: aload #7
    //   2786: astore #67
    //   2788: aload #67
    //   2790: aload #7
    //   2792: invokevirtual m_20185_ : ()D
    //   2795: aload #7
    //   2797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2800: ldc 'x_power'
    //   2802: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2805: dsub
    //   2806: aload #7
    //   2808: invokevirtual m_20186_ : ()D
    //   2811: aload #7
    //   2813: invokevirtual m_20189_ : ()D
    //   2816: invokevirtual m_6021_ : (DDD)V
    //   2819: aload #67
    //   2821: instanceof net/minecraft/server/level/ServerPlayer
    //   2824: ifeq -> 2878
    //   2827: aload #67
    //   2829: checkcast net/minecraft/server/level/ServerPlayer
    //   2832: astore #68
    //   2834: aload #68
    //   2836: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2839: aload #7
    //   2841: invokevirtual m_20185_ : ()D
    //   2844: aload #7
    //   2846: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2849: ldc 'x_power'
    //   2851: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2854: dsub
    //   2855: aload #7
    //   2857: invokevirtual m_20186_ : ()D
    //   2860: aload #7
    //   2862: invokevirtual m_20189_ : ()D
    //   2865: aload #67
    //   2867: invokevirtual m_146908_ : ()F
    //   2870: aload #67
    //   2872: invokevirtual m_146909_ : ()F
    //   2875: invokevirtual m_9774_ : (DDDFF)V
    //   2878: aload #7
    //   2880: astore #67
    //   2882: aload #67
    //   2884: aload #7
    //   2886: invokevirtual m_20185_ : ()D
    //   2889: aload #7
    //   2891: invokevirtual m_20186_ : ()D
    //   2894: aload #7
    //   2896: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2899: ldc_w 'y_power'
    //   2902: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2905: dadd
    //   2906: aload #7
    //   2908: invokevirtual m_20189_ : ()D
    //   2911: invokevirtual m_6021_ : (DDD)V
    //   2914: aload #67
    //   2916: instanceof net/minecraft/server/level/ServerPlayer
    //   2919: ifeq -> 2974
    //   2922: aload #67
    //   2924: checkcast net/minecraft/server/level/ServerPlayer
    //   2927: astore #68
    //   2929: aload #68
    //   2931: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   2934: aload #7
    //   2936: invokevirtual m_20185_ : ()D
    //   2939: aload #7
    //   2941: invokevirtual m_20186_ : ()D
    //   2944: aload #7
    //   2946: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2949: ldc_w 'y_power'
    //   2952: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2955: dadd
    //   2956: aload #7
    //   2958: invokevirtual m_20189_ : ()D
    //   2961: aload #67
    //   2963: invokevirtual m_146908_ : ()F
    //   2966: aload #67
    //   2968: invokevirtual m_146909_ : ()F
    //   2971: invokevirtual m_9774_ : (DDDFF)V
    //   2974: aload_0
    //   2975: aload #7
    //   2977: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   2980: ifeq -> 3079
    //   2983: aload #7
    //   2985: astore #67
    //   2987: aload #67
    //   2989: aload #7
    //   2991: invokevirtual m_20185_ : ()D
    //   2994: aload #7
    //   2996: invokevirtual m_20186_ : ()D
    //   2999: aload #7
    //   3001: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3004: ldc_w 'y_power'
    //   3007: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3010: dsub
    //   3011: aload #7
    //   3013: invokevirtual m_20189_ : ()D
    //   3016: invokevirtual m_6021_ : (DDD)V
    //   3019: aload #67
    //   3021: instanceof net/minecraft/server/level/ServerPlayer
    //   3024: ifeq -> 3079
    //   3027: aload #67
    //   3029: checkcast net/minecraft/server/level/ServerPlayer
    //   3032: astore #68
    //   3034: aload #68
    //   3036: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3039: aload #7
    //   3041: invokevirtual m_20185_ : ()D
    //   3044: aload #7
    //   3046: invokevirtual m_20186_ : ()D
    //   3049: aload #7
    //   3051: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3054: ldc_w 'y_power'
    //   3057: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3060: dsub
    //   3061: aload #7
    //   3063: invokevirtual m_20189_ : ()D
    //   3066: aload #67
    //   3068: invokevirtual m_146908_ : ()F
    //   3071: aload #67
    //   3073: invokevirtual m_146909_ : ()F
    //   3076: invokevirtual m_9774_ : (DDDFF)V
    //   3079: aload #7
    //   3081: astore #67
    //   3083: aload #67
    //   3085: aload #7
    //   3087: invokevirtual m_20185_ : ()D
    //   3090: aload #7
    //   3092: invokevirtual m_20186_ : ()D
    //   3095: aload #7
    //   3097: invokevirtual m_20189_ : ()D
    //   3100: aload #7
    //   3102: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3105: ldc_w 'z_power'
    //   3108: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3111: dadd
    //   3112: invokevirtual m_6021_ : (DDD)V
    //   3115: aload #67
    //   3117: instanceof net/minecraft/server/level/ServerPlayer
    //   3120: ifeq -> 3175
    //   3123: aload #67
    //   3125: checkcast net/minecraft/server/level/ServerPlayer
    //   3128: astore #68
    //   3130: aload #68
    //   3132: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3135: aload #7
    //   3137: invokevirtual m_20185_ : ()D
    //   3140: aload #7
    //   3142: invokevirtual m_20186_ : ()D
    //   3145: aload #7
    //   3147: invokevirtual m_20189_ : ()D
    //   3150: aload #7
    //   3152: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3155: ldc_w 'z_power'
    //   3158: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3161: dadd
    //   3162: aload #67
    //   3164: invokevirtual m_146908_ : ()F
    //   3167: aload #67
    //   3169: invokevirtual m_146909_ : ()F
    //   3172: invokevirtual m_9774_ : (DDDFF)V
    //   3175: aload_0
    //   3176: aload #7
    //   3178: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   3181: ifeq -> 3280
    //   3184: aload #7
    //   3186: astore #67
    //   3188: aload #67
    //   3190: aload #7
    //   3192: invokevirtual m_20185_ : ()D
    //   3195: aload #7
    //   3197: invokevirtual m_20186_ : ()D
    //   3200: aload #7
    //   3202: invokevirtual m_20189_ : ()D
    //   3205: aload #7
    //   3207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3210: ldc_w 'z_power'
    //   3213: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3216: dsub
    //   3217: invokevirtual m_6021_ : (DDD)V
    //   3220: aload #67
    //   3222: instanceof net/minecraft/server/level/ServerPlayer
    //   3225: ifeq -> 3280
    //   3228: aload #67
    //   3230: checkcast net/minecraft/server/level/ServerPlayer
    //   3233: astore #68
    //   3235: aload #68
    //   3237: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   3240: aload #7
    //   3242: invokevirtual m_20185_ : ()D
    //   3245: aload #7
    //   3247: invokevirtual m_20186_ : ()D
    //   3250: aload #7
    //   3252: invokevirtual m_20189_ : ()D
    //   3255: aload #7
    //   3257: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3260: ldc_w 'z_power'
    //   3263: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3266: dsub
    //   3267: aload #67
    //   3269: invokevirtual m_146908_ : ()F
    //   3272: aload #67
    //   3274: invokevirtual m_146909_ : ()F
    //   3277: invokevirtual m_9774_ : (DDDFF)V
    //   3280: iinc #66, 1
    //   3283: goto -> 2370
    //   3286: aload_0
    //   3287: instanceof net/minecraft/server/level/ServerLevel
    //   3290: ifeq -> 3357
    //   3293: aload_0
    //   3294: checkcast net/minecraft/server/level/ServerLevel
    //   3297: astore #66
    //   3299: aload #66
    //   3301: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   3304: invokevirtual get : ()Ljava/lang/Object;
    //   3307: checkcast net/minecraft/core/particles/SimpleParticleType
    //   3310: aload #7
    //   3312: invokevirtual m_20185_ : ()D
    //   3315: aload #7
    //   3317: invokevirtual m_20186_ : ()D
    //   3320: aload #7
    //   3322: invokevirtual m_20189_ : ()D
    //   3325: ldc2_w 25.0
    //   3328: dload #64
    //   3330: dmul
    //   3331: d2i
    //   3332: ldc2_w 0.1
    //   3335: dload #64
    //   3337: dmul
    //   3338: ldc2_w 0.1
    //   3341: dload #64
    //   3343: dmul
    //   3344: ldc2_w 0.1
    //   3347: dload #64
    //   3349: dmul
    //   3350: ldc2_w 3.0
    //   3353: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3356: pop
    //   3357: aload_0
    //   3358: instanceof net/minecraft/server/level/ServerLevel
    //   3361: ifeq -> 3428
    //   3364: aload_0
    //   3365: checkcast net/minecraft/server/level/ServerLevel
    //   3368: astore #66
    //   3370: aload #66
    //   3372: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   3375: invokevirtual get : ()Ljava/lang/Object;
    //   3378: checkcast net/minecraft/core/particles/SimpleParticleType
    //   3381: aload #7
    //   3383: invokevirtual m_20185_ : ()D
    //   3386: aload #7
    //   3388: invokevirtual m_20186_ : ()D
    //   3391: aload #7
    //   3393: invokevirtual m_20189_ : ()D
    //   3396: ldc2_w 25.0
    //   3399: dload #64
    //   3401: dmul
    //   3402: d2i
    //   3403: ldc2_w 0.1
    //   3406: dload #64
    //   3408: dmul
    //   3409: ldc2_w 0.1
    //   3412: dload #64
    //   3414: dmul
    //   3415: ldc2_w 0.1
    //   3418: dload #64
    //   3420: dmul
    //   3421: ldc2_w 3.0
    //   3424: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3427: pop
    //   3428: aload_0
    //   3429: instanceof net/minecraft/world/level/Level
    //   3432: ifeq -> 3561
    //   3435: aload_0
    //   3436: checkcast net/minecraft/world/level/Level
    //   3439: astore #66
    //   3441: aload #66
    //   3443: invokevirtual m_5776_ : ()Z
    //   3446: ifne -> 3508
    //   3449: aload #66
    //   3451: aconst_null
    //   3452: aload #7
    //   3454: invokevirtual m_20185_ : ()D
    //   3457: aload #7
    //   3459: invokevirtual m_20186_ : ()D
    //   3462: aload #7
    //   3464: invokevirtual m_20189_ : ()D
    //   3467: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3470: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3473: new net/minecraft/resources/ResourceLocation
    //   3476: dup
    //   3477: ldc_w 'jujutsucraft:sword_sweep'
    //   3480: invokespecial <init> : (Ljava/lang/String;)V
    //   3483: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3488: checkcast net/minecraft/sounds/SoundEvent
    //   3491: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3494: ldc2_w 4.0
    //   3497: dload #64
    //   3499: dmul
    //   3500: d2f
    //   3501: fconst_1
    //   3502: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3505: goto -> 3561
    //   3508: aload #66
    //   3510: aload #7
    //   3512: invokevirtual m_20185_ : ()D
    //   3515: aload #7
    //   3517: invokevirtual m_20186_ : ()D
    //   3520: aload #7
    //   3522: invokevirtual m_20189_ : ()D
    //   3525: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3528: new net/minecraft/resources/ResourceLocation
    //   3531: dup
    //   3532: ldc_w 'jujutsucraft:sword_sweep'
    //   3535: invokespecial <init> : (Ljava/lang/String;)V
    //   3538: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3543: checkcast net/minecraft/sounds/SoundEvent
    //   3546: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3549: ldc2_w 4.0
    //   3552: dload #64
    //   3554: dmul
    //   3555: d2f
    //   3556: fconst_1
    //   3557: iconst_0
    //   3558: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3561: aload_0
    //   3562: instanceof net/minecraft/world/level/Level
    //   3565: ifeq -> 3694
    //   3568: aload_0
    //   3569: checkcast net/minecraft/world/level/Level
    //   3572: astore #66
    //   3574: aload #66
    //   3576: invokevirtual m_5776_ : ()Z
    //   3579: ifne -> 3641
    //   3582: aload #66
    //   3584: aconst_null
    //   3585: aload #7
    //   3587: invokevirtual m_20185_ : ()D
    //   3590: aload #7
    //   3592: invokevirtual m_20186_ : ()D
    //   3595: aload #7
    //   3597: invokevirtual m_20189_ : ()D
    //   3600: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3603: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3606: new net/minecraft/resources/ResourceLocation
    //   3609: dup
    //   3610: ldc_w 'block.end_gateway.spawn'
    //   3613: invokespecial <init> : (Ljava/lang/String;)V
    //   3616: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3621: checkcast net/minecraft/sounds/SoundEvent
    //   3624: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3627: ldc2_w 4.0
    //   3630: dload #64
    //   3632: dmul
    //   3633: d2f
    //   3634: fconst_1
    //   3635: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3638: goto -> 3694
    //   3641: aload #66
    //   3643: aload #7
    //   3645: invokevirtual m_20185_ : ()D
    //   3648: aload #7
    //   3650: invokevirtual m_20186_ : ()D
    //   3653: aload #7
    //   3655: invokevirtual m_20189_ : ()D
    //   3658: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3661: new net/minecraft/resources/ResourceLocation
    //   3664: dup
    //   3665: ldc_w 'block.end_gateway.spawn'
    //   3668: invokespecial <init> : (Ljava/lang/String;)V
    //   3671: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3676: checkcast net/minecraft/sounds/SoundEvent
    //   3679: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3682: ldc2_w 4.0
    //   3685: dload #64
    //   3687: dmul
    //   3688: d2f
    //   3689: fconst_1
    //   3690: iconst_0
    //   3691: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3694: aload_0
    //   3695: instanceof net/minecraft/server/level/ServerLevel
    //   3698: ifeq -> 3774
    //   3701: aload_0
    //   3702: checkcast net/minecraft/server/level/ServerLevel
    //   3705: astore #66
    //   3707: aload #66
    //   3709: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   3712: invokevirtual get : ()Ljava/lang/Object;
    //   3715: checkcast net/minecraft/core/particles/SimpleParticleType
    //   3718: aload #7
    //   3720: invokevirtual m_20185_ : ()D
    //   3723: aload #7
    //   3725: invokevirtual m_20186_ : ()D
    //   3728: aload #7
    //   3730: invokevirtual m_20206_ : ()F
    //   3733: f2d
    //   3734: ldc2_w 0.5
    //   3737: dmul
    //   3738: dadd
    //   3739: aload #7
    //   3741: invokevirtual m_20189_ : ()D
    //   3744: ldc2_w 2.0
    //   3747: dload #64
    //   3749: dmul
    //   3750: d2i
    //   3751: ldc2_w 0.25
    //   3754: dload #64
    //   3756: dmul
    //   3757: ldc2_w 0.25
    //   3760: dload #64
    //   3762: dmul
    //   3763: ldc2_w 0.25
    //   3766: dload #64
    //   3768: dmul
    //   3769: dconst_1
    //   3770: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3773: pop
    //   3774: aload #7
    //   3776: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3779: ldc_w 'cnt3'
    //   3782: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3785: ldc2_w 7.0
    //   3788: dcmpl
    //   3789: ifne -> 3906
    //   3792: aload #7
    //   3794: instanceof net/minecraft/world/entity/LivingEntity
    //   3797: ifeq -> 3847
    //   3800: aload #7
    //   3802: checkcast net/minecraft/world/entity/LivingEntity
    //   3805: astore #66
    //   3807: aload #66
    //   3809: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3812: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3815: invokevirtual get : ()Ljava/lang/Object;
    //   3818: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3821: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3824: ifeq -> 3847
    //   3827: aload #66
    //   3829: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   3832: invokevirtual get : ()Ljava/lang/Object;
    //   3835: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3838: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3841: ldc2_w -16.0
    //   3844: invokevirtual m_22100_ : (D)V
    //   3847: aload #7
    //   3849: instanceof net/minecraft/world/entity/LivingEntity
    //   3852: ifeq -> 3900
    //   3855: aload #7
    //   3857: checkcast net/minecraft/world/entity/LivingEntity
    //   3860: astore #66
    //   3862: aload #66
    //   3864: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3867: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   3870: invokevirtual get : ()Ljava/lang/Object;
    //   3873: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3876: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3879: ifeq -> 3900
    //   3882: aload #66
    //   3884: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   3887: invokevirtual get : ()Ljava/lang/Object;
    //   3890: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3893: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3896: dconst_0
    //   3897: invokevirtual m_22100_ : (D)V
    //   3900: aload_0
    //   3901: aload #7
    //   3903: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   3906: aload #7
    //   3908: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3911: ldc_w 'cnt3'
    //   3914: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3917: ldc2_w 30.0
    //   3920: dcmpl
    //   3921: ifle -> 3936
    //   3924: aload #7
    //   3926: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3929: ldc_w 'skill'
    //   3932: dconst_0
    //   3933: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3936: aload #7
    //   3938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3941: ldc_w 'attack'
    //   3944: iconst_1
    //   3945: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3948: return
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
    //   #39	-> 24
    //   #40	-> 27
    //   #41	-> 30
    //   #42	-> 33
    //   #43	-> 36
    //   #44	-> 39
    //   #45	-> 42
    //   #46	-> 45
    //   #47	-> 48
    //   #48	-> 51
    //   #49	-> 54
    //   #50	-> 57
    //   #51	-> 60
    //   #52	-> 63
    //   #53	-> 66
    //   #54	-> 69
    //   #55	-> 72
    //   #56	-> 75
    //   #57	-> 78
    //   #58	-> 81
    //   #59	-> 84
    //   #60	-> 87
    //   #61	-> 90
    //   #62	-> 93
    //   #63	-> 96
    //   #64	-> 99
    //   #65	-> 102
    //   #66	-> 105
    //   #67	-> 123
    //   #68	-> 143
    //   #69	-> 169
    //   #70	-> 205
    //   #71	-> 222
    //   #72	-> 244
    //   #73	-> 270
    //   #74	-> 291
    //   #76	-> 308
    //   #77	-> 312
    //   #78	-> 331
    //   #79	-> 382
    //   #78	-> 410
    //   #82	-> 414
    //   #83	-> 431
    //   #84	-> 448
    //   #85	-> 474
    //   #86	-> 501
    //   #87	-> 536
    //   #88	-> 556
    //   #89	-> 591
    //   #90	-> 609
    //   #92	-> 615
    //   #93	-> 624
    //   #92	-> 678
    //   #96	-> 684
    //   #97	-> 701
    //   #98	-> 710
    //   #99	-> 736
    //   #100	-> 756
    //   #101	-> 777
    //   #103	-> 801
    //   #107	-> 830
    //   #108	-> 843
    //   #109	-> 899
    //   #110	-> 914
    //   #111	-> 927
    //   #112	-> 935
    //   #114	-> 977
    //   #118	-> 1013
    //   #119	-> 1022
    //   #118	-> 1076
    //   #121	-> 1082
    //   #122	-> 1099
    //   #123	-> 1129
    //   #124	-> 1141
    //   #125	-> 1153
    //   #126	-> 1191
    //   #127	-> 1229
    //   #128	-> 1265
    //   #129	-> 1303
    //   #132	-> 1315
    //   #133	-> 1332
    //   #136	-> 1344
    //   #137	-> 1361
    //   #138	-> 1385
    //   #140	-> 1393
    //   #141	-> 1424
    //   #145	-> 1445
    //   #148	-> 1448
    //   #149	-> 1461
    //   #150	-> 1477
    //   #151	-> 1489
    //   #152	-> 1510
    //   #153	-> 1525
    //   #154	-> 1538
    //   #157	-> 1571
    //   #158	-> 1588
    //   #161	-> 1642
    //   #162	-> 1656
    //   #166	-> 1685
    //   #167	-> 1711
    //   #168	-> 1732
    //   #169	-> 1756
    //   #170	-> 1771
    //   #171	-> 1787
    //   #172	-> 1802
    //   #173	-> 1811
    //   #174	-> 1846
    //   #175	-> 1866
    //   #176	-> 1901
    //   #177	-> 1919
    //   #178	-> 1925
    //   #179	-> 1942
    //   #180	-> 1959
    //   #181	-> 1972
    //   #182	-> 2030
    //   #183	-> 2043
    //   #184	-> 2101
    //   #185	-> 2114
    //   #186	-> 2122
    //   #188	-> 2181
    //   #191	-> 2234
    //   #192	-> 2247
    //   #193	-> 2255
    //   #195	-> 2314
    //   #198	-> 2367
    //   #199	-> 2382
    //   #200	-> 2392
    //   #201	-> 2405
    //   #204	-> 2470
    //   #205	-> 2476
    //   #206	-> 2483
    //   #207	-> 2500
    //   #208	-> 2517
    //   #209	-> 2529
    //   #210	-> 2543
    //   #211	-> 2557
    //   #212	-> 2569
    //   #213	-> 2601
    //   #214	-> 2656
    //   #213	-> 2666
    //   #215	-> 2669
    //   #219	-> 2681
    //   #220	-> 2685
    //   #221	-> 2716
    //   #222	-> 2731
    //   #224	-> 2775
    //   #226	-> 2784
    //   #227	-> 2788
    //   #228	-> 2819
    //   #229	-> 2834
    //   #233	-> 2878
    //   #234	-> 2882
    //   #235	-> 2914
    //   #236	-> 2929
    //   #238	-> 2974
    //   #240	-> 2983
    //   #241	-> 2987
    //   #242	-> 3019
    //   #243	-> 3034
    //   #247	-> 3079
    //   #248	-> 3083
    //   #249	-> 3115
    //   #250	-> 3130
    //   #252	-> 3175
    //   #254	-> 3184
    //   #255	-> 3188
    //   #256	-> 3220
    //   #257	-> 3235
    //   #198	-> 3280
    //   #262	-> 3286
    //   #263	-> 3299
    //   #264	-> 3357
    //   #265	-> 3370
    //   #266	-> 3428
    //   #267	-> 3441
    //   #268	-> 3449
    //   #270	-> 3508
    //   #273	-> 3561
    //   #274	-> 3574
    //   #275	-> 3582
    //   #277	-> 3641
    //   #281	-> 3694
    //   #282	-> 3707
    //   #284	-> 3774
    //   #285	-> 3792
    //   #286	-> 3827
    //   #287	-> 3847
    //   #288	-> 3882
    //   #289	-> 3900
    //   #291	-> 3906
    //   #292	-> 3924
    //   #295	-> 3936
    //   #296	-> 3948
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   158	47	66	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   259	32	66	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   312	102	66	_ent	Lnet/minecraft/world/entity/Entity;
    //   463	38	66	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   516	40	66	_livingEntity13	Lnet/minecraft/world/entity/LivingEntity;
    //   571	38	66	_livingEntity14	Lnet/minecraft/world/entity/LivingEntity;
    //   618	66	66	index0	I
    //   843	56	66	_level	Lnet/minecraft/server/level/ServerLevel;
    //   927	86	66	_level	Lnet/minecraft/world/level/Level;
    //   1016	66	66	index1	I
    //   1114	8	66	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1168	8	67	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1206	8	68	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1244	8	69	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1280	8	70	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1424	21	66	_setval	D
    //   1502	23	66	_level	Lnet/minecraft/world/level/Level;
    //   1538	33	66	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1700	32	66	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1802	9	66	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1826	40	66	_livingEntity84	Lnet/minecraft/world/entity/LivingEntity;
    //   1881	38	66	_livingEntity85	Lnet/minecraft/world/entity/LivingEntity;
    //   1972	58	66	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2043	58	66	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2114	120	66	_level	Lnet/minecraft/world/level/Level;
    //   2247	120	66	_level	Lnet/minecraft/world/level/Level;
    //   2405	65	67	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2731	44	68	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2685	90	67	_ent	Lnet/minecraft/world/entity/Entity;
    //   2834	44	68	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2788	90	67	_ent	Lnet/minecraft/world/entity/Entity;
    //   2929	45	68	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2882	92	67	_ent	Lnet/minecraft/world/entity/Entity;
    //   3034	45	68	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   2987	92	67	_ent	Lnet/minecraft/world/entity/Entity;
    //   3130	45	68	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   3083	92	67	_ent	Lnet/minecraft/world/entity/Entity;
    //   3235	45	68	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   3188	92	67	_ent	Lnet/minecraft/world/entity/Entity;
    //   2370	916	66	index2	I
    //   3299	58	66	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3370	58	66	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3441	120	66	_level	Lnet/minecraft/world/level/Level;
    //   3574	120	66	_level	Lnet/minecraft/world/level/Level;
    //   3707	67	66	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3807	40	66	_livingEntity181	Lnet/minecraft/world/entity/LivingEntity;
    //   3862	38	66	_livingEntity182	Lnet/minecraft/world/entity/LivingEntity;
    //   0	3949	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3949	1	x	D
    //   0	3949	3	y	D
    //   0	3949	5	z	D
    //   0	3949	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3940	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	3937	9	power	Z
    //   15	3934	10	mode_speed	Z
    //   18	3931	11	type	Z
    //   21	3928	12	logic_attack	Z
    //   24	3925	13	oni	Z
    //   27	3922	14	logic_b	Z
    //   30	3919	15	FoxFire	Z
    //   33	3916	16	dis	D
    //   36	3913	18	rad	D
    //   39	3910	20	tsuki7_mode	D
    //   42	3907	22	x_pos	D
    //   45	3904	24	y_pos	D
    //   48	3901	26	z_pos	D
    //   51	3898	28	x_pos2	D
    //   54	3895	30	y_pos2	D
    //   57	3892	32	z_pos2	D
    //   60	3889	34	rad_now	D
    //   63	3886	36	yaw_now	D
    //   66	3883	38	x_center	D
    //   69	3880	40	y_center	D
    //   72	3877	42	z_center	D
    //   75	3874	44	y_fix	D
    //   78	3871	46	y_power	D
    //   81	3868	48	z_pwoer	D
    //   84	3865	50	x_power	D
    //   87	3862	52	pitch	D
    //   90	3859	54	yaw	D
    //   93	3856	56	HP	D
    //   96	3853	58	start_time	D
    //   99	3850	60	CNT6	D
    //   102	3847	62	z_power	D
    //   105	3844	64	range	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueOgi9Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */