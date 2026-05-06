package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class EffectAttackProcedure {
  public static void execute(LevelAccessor world, Entity damaged_entity, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 8
    //   4: aload_2
    //   5: ifnonnull -> 9
    //   8: return
    //   9: aconst_null
    //   10: astore_3
    //   11: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   14: astore #4
    //   16: ldc ''
    //   18: astore #5
    //   20: dconst_0
    //   21: dstore #6
    //   23: dconst_0
    //   24: dstore #8
    //   26: dconst_0
    //   27: dstore #10
    //   29: dconst_0
    //   30: dstore #12
    //   32: dconst_0
    //   33: dstore #14
    //   35: dconst_0
    //   36: dstore #16
    //   38: dconst_0
    //   39: dstore #18
    //   41: dconst_0
    //   42: dstore #20
    //   44: aload_1
    //   45: astore_3
    //   46: aload_3
    //   47: instanceof net/minecraft/world/entity/LivingEntity
    //   50: ifne -> 54
    //   53: return
    //   54: aload_3
    //   55: instanceof net/minecraft/world/entity/LivingEntity
    //   58: ifeq -> 85
    //   61: aload_3
    //   62: checkcast net/minecraft/world/entity/LivingEntity
    //   65: astore #22
    //   67: aload #22
    //   69: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DAMAGE_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   72: invokevirtual get : ()Ljava/lang/Object;
    //   75: checkcast net/minecraft/world/effect/MobEffect
    //   78: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   81: ifeq -> 85
    //   84: return
    //   85: aload_2
    //   86: instanceof net/minecraft/world/entity/player/Player
    //   89: ifeq -> 126
    //   92: aconst_null
    //   93: astore #22
    //   95: aload_2
    //   96: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   99: aconst_null
    //   100: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   103: aconst_null
    //   104: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   107: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   110: astore #22
    //   112: aload #22
    //   114: getfield PlayerCurseTechnique : D
    //   117: dstore #16
    //   119: aload #22
    //   121: getfield PlayerCurseTechnique2 : D
    //   124: dstore #18
    //   126: aload_3
    //   127: invokevirtual m_20185_ : ()D
    //   130: dstore #6
    //   132: aload_3
    //   133: invokevirtual m_20186_ : ()D
    //   136: aload_3
    //   137: invokevirtual m_20206_ : ()F
    //   140: f2d
    //   141: ldc2_w 0.5
    //   144: dmul
    //   145: dadd
    //   146: dstore #8
    //   148: aload_3
    //   149: invokevirtual m_20189_ : ()D
    //   152: dstore #10
    //   154: aload_2
    //   155: instanceof net/minecraft/world/entity/player/Player
    //   158: ifeq -> 182
    //   161: dload #16
    //   163: ldc2_w 7.0
    //   166: dcmpl
    //   167: ifeq -> 189
    //   170: dload #18
    //   172: ldc2_w 7.0
    //   175: dcmpl
    //   176: ifne -> 615
    //   179: goto -> 189
    //   182: aload_2
    //   183: instanceof net/mcreator/jujutsucraft/entity/KashimoHajimeEntity
    //   186: ifeq -> 615
    //   189: aload_3
    //   190: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   193: ldc 'Thunder'
    //   195: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   198: dstore #12
    //   200: aload_2
    //   201: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   204: ldc 'cnt5'
    //   206: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   209: dconst_0
    //   210: dcmpl
    //   211: ifeq -> 230
    //   214: aload_2
    //   215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   218: ldc 'cnt5'
    //   220: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   223: ldc2_w 100.0
    //   226: dcmpl
    //   227: iflt -> 318
    //   230: aload_0
    //   231: instanceof net/minecraft/server/level/ServerLevel
    //   234: ifeq -> 295
    //   237: aload_0
    //   238: checkcast net/minecraft/server/level/ServerLevel
    //   241: astore #22
    //   243: aload #22
    //   245: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE_MINI : Lnet/minecraftforge/registries/RegistryObject;
    //   248: invokevirtual get : ()Ljava/lang/Object;
    //   251: checkcast net/minecraft/core/particles/SimpleParticleType
    //   254: dload #6
    //   256: dload #8
    //   258: dload #10
    //   260: iconst_5
    //   261: aload_2
    //   262: invokevirtual m_20205_ : ()F
    //   265: f2d
    //   266: ldc2_w 0.25
    //   269: dmul
    //   270: aload_2
    //   271: invokevirtual m_20206_ : ()F
    //   274: f2d
    //   275: ldc2_w 0.25
    //   278: dmul
    //   279: aload_2
    //   280: invokevirtual m_20205_ : ()F
    //   283: f2d
    //   284: ldc2_w 0.25
    //   287: dmul
    //   288: ldc2_w 0.1
    //   291: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   294: pop
    //   295: aload_3
    //   296: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   299: ldc 'Thunder'
    //   301: aload_3
    //   302: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   305: ldc 'Thunder'
    //   307: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   310: dconst_1
    //   311: dadd
    //   312: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   315: goto -> 405
    //   318: aload_0
    //   319: instanceof net/minecraft/server/level/ServerLevel
    //   322: ifeq -> 383
    //   325: aload_0
    //   326: checkcast net/minecraft/server/level/ServerLevel
    //   329: astore #22
    //   331: aload #22
    //   333: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE_MINI : Lnet/minecraftforge/registries/RegistryObject;
    //   336: invokevirtual get : ()Ljava/lang/Object;
    //   339: checkcast net/minecraft/core/particles/SimpleParticleType
    //   342: dload #6
    //   344: dload #8
    //   346: dload #10
    //   348: iconst_1
    //   349: aload_2
    //   350: invokevirtual m_20205_ : ()F
    //   353: f2d
    //   354: ldc2_w 0.25
    //   357: dmul
    //   358: aload_2
    //   359: invokevirtual m_20206_ : ()F
    //   362: f2d
    //   363: ldc2_w 0.25
    //   366: dmul
    //   367: aload_2
    //   368: invokevirtual m_20205_ : ()F
    //   371: f2d
    //   372: ldc2_w 0.25
    //   375: dmul
    //   376: ldc2_w 0.1
    //   379: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   382: pop
    //   383: aload_3
    //   384: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   387: ldc 'Thunder'
    //   389: aload_3
    //   390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   393: ldc 'Thunder'
    //   395: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   398: ldc2_w 0.1
    //   401: dadd
    //   402: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   405: dload #12
    //   407: ldc2_w 5.0
    //   410: dcmpg
    //   411: ifge -> 430
    //   414: aload_3
    //   415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   418: ldc 'Thunder'
    //   420: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   423: ldc2_w 5.0
    //   426: dcmpl
    //   427: ifge -> 446
    //   430: aload_3
    //   431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   434: ldc 'Thunder'
    //   436: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   439: ldc2_w 15.0
    //   442: dcmpl
    //   443: iflt -> 615
    //   446: aload_0
    //   447: instanceof net/minecraft/server/level/ServerLevel
    //   450: ifeq -> 512
    //   453: aload_0
    //   454: checkcast net/minecraft/server/level/ServerLevel
    //   457: astore #22
    //   459: aload #22
    //   461: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE_MINI : Lnet/minecraftforge/registries/RegistryObject;
    //   464: invokevirtual get : ()Ljava/lang/Object;
    //   467: checkcast net/minecraft/core/particles/SimpleParticleType
    //   470: dload #6
    //   472: dload #8
    //   474: dload #10
    //   476: bipush #10
    //   478: aload_2
    //   479: invokevirtual m_20205_ : ()F
    //   482: f2d
    //   483: ldc2_w 0.25
    //   486: dmul
    //   487: aload_2
    //   488: invokevirtual m_20206_ : ()F
    //   491: f2d
    //   492: ldc2_w 0.25
    //   495: dmul
    //   496: aload_2
    //   497: invokevirtual m_20205_ : ()F
    //   500: f2d
    //   501: ldc2_w 0.25
    //   504: dmul
    //   505: ldc2_w 0.25
    //   508: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   511: pop
    //   512: aload_0
    //   513: instanceof net/minecraft/world/level/Level
    //   516: ifeq -> 615
    //   519: aload_0
    //   520: checkcast net/minecraft/world/level/Level
    //   523: astore #22
    //   525: aload #22
    //   527: invokevirtual m_5776_ : ()Z
    //   530: ifne -> 577
    //   533: aload #22
    //   535: aconst_null
    //   536: dload #6
    //   538: dload #8
    //   540: dload #10
    //   542: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   545: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   548: new net/minecraft/resources/ResourceLocation
    //   551: dup
    //   552: ldc 'jujutsucraft:electric_shock'
    //   554: invokespecial <init> : (Ljava/lang/String;)V
    //   557: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   562: checkcast net/minecraft/sounds/SoundEvent
    //   565: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   568: ldc 0.5
    //   570: fconst_1
    //   571: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   574: goto -> 615
    //   577: aload #22
    //   579: dload #6
    //   581: dload #8
    //   583: dload #10
    //   585: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   588: new net/minecraft/resources/ResourceLocation
    //   591: dup
    //   592: ldc 'jujutsucraft:electric_shock'
    //   594: invokespecial <init> : (Ljava/lang/String;)V
    //   597: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   602: checkcast net/minecraft/sounds/SoundEvent
    //   605: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   608: ldc 0.5
    //   610: fconst_1
    //   611: iconst_0
    //   612: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   615: aload_2
    //   616: instanceof net/minecraft/world/entity/LivingEntity
    //   619: ifeq -> 636
    //   622: aload_2
    //   623: checkcast net/minecraft/world/entity/LivingEntity
    //   626: astore #22
    //   628: aload #22
    //   630: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   633: goto -> 639
    //   636: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   639: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   642: astore #4
    //   644: aload_2
    //   645: instanceof net/minecraft/world/entity/player/Player
    //   648: ifeq -> 673
    //   651: aload_2
    //   652: checkcast net/minecraft/world/entity/player/Player
    //   655: astore #22
    //   657: aload #22
    //   659: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   662: aload #4
    //   664: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   667: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
    //   670: ifne -> 1736
    //   673: aload #4
    //   675: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   678: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.EXECUTIONERS_SWORD : Lnet/minecraftforge/registries/RegistryObject;
    //   681: invokevirtual get : ()Ljava/lang/Object;
    //   684: if_acmpne -> 949
    //   687: aload_3
    //   688: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   691: ldc 'skill'
    //   693: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   696: dconst_0
    //   697: dcmpl
    //   698: ifeq -> 713
    //   701: aload_3
    //   702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   705: ldc 'attack'
    //   707: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   710: ifne -> 949
    //   713: aload_3
    //   714: instanceof net/minecraft/world/entity/LivingEntity
    //   717: ifeq -> 743
    //   720: aload_3
    //   721: checkcast net/minecraft/world/entity/LivingEntity
    //   724: astore #23
    //   726: aload #23
    //   728: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   731: invokevirtual get : ()Ljava/lang/Object;
    //   734: checkcast net/minecraft/world/effect/MobEffect
    //   737: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   740: ifne -> 949
    //   743: dconst_0
    //   744: dstore #12
    //   746: iconst_0
    //   747: istore #24
    //   749: iload #24
    //   751: sipush #200
    //   754: if_icmpge -> 949
    //   757: dload #12
    //   759: dconst_1
    //   760: dadd
    //   761: dstore #12
    //   763: aload #4
    //   765: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   768: dload #12
    //   770: invokestatic round : (D)J
    //   773: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   778: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   781: astore #5
    //   783: aload #5
    //   785: invokevirtual isEmpty : ()Z
    //   788: ifeq -> 794
    //   791: goto -> 949
    //   794: aload #5
    //   796: aload_3
    //   797: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   800: invokevirtual equals : (Ljava/lang/Object;)Z
    //   803: ifeq -> 943
    //   806: aload_3
    //   807: instanceof net/minecraft/world/entity/LivingEntity
    //   810: ifeq -> 834
    //   813: aload_3
    //   814: checkcast net/minecraft/world/entity/LivingEntity
    //   817: astore #25
    //   819: aload #25
    //   821: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   824: invokevirtual get : ()Ljava/lang/Object;
    //   827: checkcast net/minecraft/world/effect/MobEffect
    //   830: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   833: pop
    //   834: aload_3
    //   835: astore #25
    //   837: aload #25
    //   839: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   842: invokevirtual m_5776_ : ()Z
    //   845: ifne -> 940
    //   848: aload #25
    //   850: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   853: ifnull -> 940
    //   856: aload #25
    //   858: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   861: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   864: new net/minecraft/commands/CommandSourceStack
    //   867: dup
    //   868: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   871: aload #25
    //   873: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   876: aload #25
    //   878: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   881: aload #25
    //   883: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   886: instanceof net/minecraft/server/level/ServerLevel
    //   889: ifeq -> 903
    //   892: aload #25
    //   894: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   897: checkcast net/minecraft/server/level/ServerLevel
    //   900: goto -> 904
    //   903: aconst_null
    //   904: iconst_4
    //   905: aload #25
    //   907: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   910: invokeinterface getString : ()Ljava/lang/String;
    //   915: aload #25
    //   917: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   920: aload #25
    //   922: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   925: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   928: aload #25
    //   930: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   933: ldc_w 'kill @s'
    //   936: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   939: pop
    //   940: goto -> 949
    //   943: iinc #24, 1
    //   946: goto -> 749
    //   949: aload #4
    //   951: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   954: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.FESTER_LIFE_BLADE : Lnet/minecraftforge/registries/RegistryObject;
    //   957: invokevirtual get : ()Ljava/lang/Object;
    //   960: if_acmpne -> 1607
    //   963: aload_2
    //   964: instanceof net/minecraft/world/entity/player/Player
    //   967: ifeq -> 973
    //   970: goto -> 997
    //   973: aload_2
    //   974: instanceof net/minecraft/world/entity/LivingEntity
    //   977: ifeq -> 997
    //   980: aload_2
    //   981: checkcast net/minecraft/world/entity/LivingEntity
    //   984: astore #23
    //   986: aload #23
    //   988: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   991: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   994: ifne -> 1607
    //   997: aload_3
    //   998: instanceof net/mcreator/jujutsucraft/entity/CockroachLarvaEntity
    //   1001: ifne -> 1607
    //   1004: aload_3
    //   1005: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1008: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1011: new net/minecraft/resources/ResourceLocation
    //   1014: dup
    //   1015: ldc_w 'forge:not_living'
    //   1018: invokespecial <init> : (Ljava/lang/String;)V
    //   1021: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1024: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1027: ifne -> 1607
    //   1030: aload_3
    //   1031: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1034: ldc 'skill'
    //   1036: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1039: dconst_0
    //   1040: dcmpl
    //   1041: ifeq -> 1056
    //   1044: aload_3
    //   1045: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1048: ldc 'attack'
    //   1050: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1053: ifne -> 1607
    //   1056: aload_3
    //   1057: instanceof net/minecraft/world/entity/LivingEntity
    //   1060: ifeq -> 1086
    //   1063: aload_3
    //   1064: checkcast net/minecraft/world/entity/LivingEntity
    //   1067: astore #24
    //   1069: aload #24
    //   1071: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   1074: invokevirtual get : ()Ljava/lang/Object;
    //   1077: checkcast net/minecraft/world/effect/MobEffect
    //   1080: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1083: ifne -> 1607
    //   1086: aload_2
    //   1087: instanceof net/minecraft/world/entity/player/Player
    //   1090: ifeq -> 1125
    //   1093: aload_2
    //   1094: instanceof net/minecraft/world/entity/player/Player
    //   1097: ifeq -> 1122
    //   1100: aload_2
    //   1101: checkcast net/minecraft/world/entity/player/Player
    //   1104: astore #25
    //   1106: aload #25
    //   1108: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
    //   1111: aload #4
    //   1113: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1116: sipush #200
    //   1119: invokevirtual m_41524_ : (Lnet/minecraft/world/item/Item;I)V
    //   1122: goto -> 1171
    //   1125: aload_2
    //   1126: instanceof net/minecraft/world/entity/LivingEntity
    //   1129: ifeq -> 1171
    //   1132: aload_2
    //   1133: checkcast net/minecraft/world/entity/LivingEntity
    //   1136: astore #25
    //   1138: aload #25
    //   1140: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1143: invokevirtual m_5776_ : ()Z
    //   1146: ifne -> 1171
    //   1149: aload #25
    //   1151: new net/minecraft/world/effect/MobEffectInstance
    //   1154: dup
    //   1155: getstatic net/minecraft/world/effect/MobEffects.f_19590_ : Lnet/minecraft/world/effect/MobEffect;
    //   1158: sipush #200
    //   1161: iconst_0
    //   1162: iconst_0
    //   1163: iconst_0
    //   1164: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1167: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1170: pop
    //   1171: aload_3
    //   1172: instanceof net/minecraft/world/entity/LivingEntity
    //   1175: ifeq -> 1216
    //   1178: aload_3
    //   1179: checkcast net/minecraft/world/entity/LivingEntity
    //   1182: astore #25
    //   1184: aload #25
    //   1186: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1189: invokevirtual m_5776_ : ()Z
    //   1192: ifne -> 1216
    //   1195: aload #25
    //   1197: new net/minecraft/world/effect/MobEffectInstance
    //   1200: dup
    //   1201: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1204: bipush #60
    //   1206: iconst_4
    //   1207: iconst_0
    //   1208: iconst_0
    //   1209: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1212: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1215: pop
    //   1216: aload_3
    //   1217: instanceof net/minecraft/world/entity/LivingEntity
    //   1220: ifeq -> 1268
    //   1223: aload_3
    //   1224: checkcast net/minecraft/world/entity/LivingEntity
    //   1227: astore #25
    //   1229: aload #25
    //   1231: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1234: invokevirtual m_5776_ : ()Z
    //   1237: ifne -> 1268
    //   1240: aload #25
    //   1242: new net/minecraft/world/effect/MobEffectInstance
    //   1245: dup
    //   1246: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   1249: invokevirtual get : ()Ljava/lang/Object;
    //   1252: checkcast net/minecraft/world/effect/MobEffect
    //   1255: bipush #60
    //   1257: bipush #9
    //   1259: iconst_0
    //   1260: iconst_0
    //   1261: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1264: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1267: pop
    //   1268: aload_0
    //   1269: instanceof net/minecraft/server/level/ServerLevel
    //   1272: ifeq -> 1391
    //   1275: aload_0
    //   1276: checkcast net/minecraft/server/level/ServerLevel
    //   1279: astore #25
    //   1281: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.COCKROACH_LARVA : Lnet/minecraftforge/registries/RegistryObject;
    //   1284: invokevirtual get : ()Ljava/lang/Object;
    //   1287: checkcast net/minecraft/world/entity/EntityType
    //   1290: aload #25
    //   1292: dload #6
    //   1294: dload #8
    //   1296: dload #10
    //   1298: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1301: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1304: invokevirtual m_262496_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;)Lnet/minecraft/world/entity/Entity;
    //   1307: astore #26
    //   1309: aload #26
    //   1311: ifnull -> 1391
    //   1314: aload #26
    //   1316: invokestatic random : ()D
    //   1319: ldc2_w 720.0
    //   1322: dmul
    //   1323: d2f
    //   1324: invokevirtual m_146922_ : (F)V
    //   1327: aload #26
    //   1329: invokestatic random : ()D
    //   1332: ldc2_w 720.0
    //   1335: dmul
    //   1336: d2f
    //   1337: invokevirtual m_5618_ : (F)V
    //   1340: aload #26
    //   1342: invokestatic random : ()D
    //   1345: ldc2_w 720.0
    //   1348: dmul
    //   1349: d2f
    //   1350: invokevirtual m_5616_ : (F)V
    //   1353: aload #26
    //   1355: ldc_w -90.0
    //   1358: invokevirtual m_146926_ : (F)V
    //   1361: aload #26
    //   1363: invokestatic random : ()D
    //   1366: ldc2_w 0.5
    //   1369: dsub
    //   1370: ldc2_w 0.1
    //   1373: dmul
    //   1374: ldc2_w 0.5
    //   1377: invokestatic random : ()D
    //   1380: ldc2_w 0.5
    //   1383: dsub
    //   1384: ldc2_w 0.1
    //   1387: dmul
    //   1388: invokevirtual m_20334_ : (DDD)V
    //   1391: aload_0
    //   1392: instanceof net/minecraft/world/level/Level
    //   1395: ifeq -> 1494
    //   1398: aload_0
    //   1399: checkcast net/minecraft/world/level/Level
    //   1402: astore #25
    //   1404: aload #25
    //   1406: invokevirtual m_5776_ : ()Z
    //   1409: ifne -> 1456
    //   1412: aload #25
    //   1414: aconst_null
    //   1415: dload #6
    //   1417: dload #8
    //   1419: dload #10
    //   1421: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1424: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1427: new net/minecraft/resources/ResourceLocation
    //   1430: dup
    //   1431: ldc_w 'jujutsucraft:crush'
    //   1434: invokespecial <init> : (Ljava/lang/String;)V
    //   1437: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1442: checkcast net/minecraft/sounds/SoundEvent
    //   1445: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1448: fconst_1
    //   1449: fconst_1
    //   1450: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1453: goto -> 1494
    //   1456: aload #25
    //   1458: dload #6
    //   1460: dload #8
    //   1462: dload #10
    //   1464: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1467: new net/minecraft/resources/ResourceLocation
    //   1470: dup
    //   1471: ldc_w 'jujutsucraft:crush'
    //   1474: invokespecial <init> : (Ljava/lang/String;)V
    //   1477: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1482: checkcast net/minecraft/sounds/SoundEvent
    //   1485: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1488: fconst_1
    //   1489: fconst_1
    //   1490: iconst_0
    //   1491: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1494: aload_0
    //   1495: instanceof net/minecraft/world/level/Level
    //   1498: ifeq -> 1601
    //   1501: aload_0
    //   1502: checkcast net/minecraft/world/level/Level
    //   1505: astore #25
    //   1507: aload #25
    //   1509: invokevirtual m_5776_ : ()Z
    //   1512: ifne -> 1561
    //   1515: aload #25
    //   1517: aconst_null
    //   1518: dload #6
    //   1520: dload #8
    //   1522: dload #10
    //   1524: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1527: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1530: new net/minecraft/resources/ResourceLocation
    //   1533: dup
    //   1534: ldc_w 'entity.ghast.scream'
    //   1537: invokespecial <init> : (Ljava/lang/String;)V
    //   1540: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1545: checkcast net/minecraft/sounds/SoundEvent
    //   1548: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1551: fconst_1
    //   1552: ldc_w 1.25
    //   1555: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1558: goto -> 1601
    //   1561: aload #25
    //   1563: dload #6
    //   1565: dload #8
    //   1567: dload #10
    //   1569: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1572: new net/minecraft/resources/ResourceLocation
    //   1575: dup
    //   1576: ldc_w 'entity.ghast.scream'
    //   1579: invokespecial <init> : (Ljava/lang/String;)V
    //   1582: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1587: checkcast net/minecraft/sounds/SoundEvent
    //   1590: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1593: fconst_1
    //   1594: ldc_w 1.25
    //   1597: iconst_0
    //   1598: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1601: aload_0
    //   1602: aload_2
    //   1603: aload_3
    //   1604: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1607: aload #4
    //   1609: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1612: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INVERTED_SPEAR_OF_HEAVEN : Lnet/minecraftforge/registries/RegistryObject;
    //   1615: invokevirtual get : ()Ljava/lang/Object;
    //   1618: if_acmpeq -> 1635
    //   1621: aload #4
    //   1623: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1626: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BLACK_ROPE : Lnet/minecraftforge/registries/RegistryObject;
    //   1629: invokevirtual get : ()Ljava/lang/Object;
    //   1632: if_acmpne -> 1736
    //   1635: aload_3
    //   1636: instanceof net/minecraft/world/entity/LivingEntity
    //   1639: ifeq -> 1685
    //   1642: aload_3
    //   1643: checkcast net/minecraft/world/entity/LivingEntity
    //   1646: astore #23
    //   1648: aload #23
    //   1650: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1653: invokevirtual m_5776_ : ()Z
    //   1656: ifne -> 1685
    //   1659: aload #23
    //   1661: new net/minecraft/world/effect/MobEffectInstance
    //   1664: dup
    //   1665: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CANCEL_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1668: invokevirtual get : ()Ljava/lang/Object;
    //   1671: checkcast net/minecraft/world/effect/MobEffect
    //   1674: iconst_1
    //   1675: iconst_0
    //   1676: iconst_0
    //   1677: iconst_0
    //   1678: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1681: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1684: pop
    //   1685: aload_3
    //   1686: instanceof net/minecraft/world/entity/LivingEntity
    //   1689: ifeq -> 1736
    //   1692: aload_3
    //   1693: checkcast net/minecraft/world/entity/LivingEntity
    //   1696: astore #23
    //   1698: aload #23
    //   1700: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1703: invokevirtual m_5776_ : ()Z
    //   1706: ifne -> 1736
    //   1709: aload #23
    //   1711: new net/minecraft/world/effect/MobEffectInstance
    //   1714: dup
    //   1715: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   1718: invokevirtual get : ()Ljava/lang/Object;
    //   1721: checkcast net/minecraft/world/effect/MobEffect
    //   1724: bipush #10
    //   1726: iconst_0
    //   1727: iconst_0
    //   1728: iconst_0
    //   1729: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1732: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1735: pop
    //   1736: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #34	-> 0
    //   #35	-> 8
    //   #36	-> 9
    //   #37	-> 11
    //   #38	-> 16
    //   #39	-> 20
    //   #40	-> 23
    //   #41	-> 26
    //   #42	-> 29
    //   #43	-> 32
    //   #44	-> 35
    //   #45	-> 38
    //   #46	-> 41
    //   #47	-> 44
    //   #48	-> 46
    //   #49	-> 53
    //   #51	-> 54
    //   #52	-> 84
    //   #54	-> 85
    //   #55	-> 92
    //   #56	-> 95
    //   #57	-> 112
    //   #58	-> 119
    //   #60	-> 126
    //   #61	-> 132
    //   #62	-> 148
    //   #63	-> 154
    //   #64	-> 189
    //   #65	-> 200
    //   #66	-> 230
    //   #67	-> 243
    //   #68	-> 295
    //   #70	-> 318
    //   #71	-> 331
    //   #72	-> 383
    //   #74	-> 405
    //   #75	-> 446
    //   #76	-> 459
    //   #77	-> 512
    //   #78	-> 525
    //   #79	-> 533
    //   #81	-> 577
    //   #86	-> 615
    //   #87	-> 644
    //   #88	-> 673
    //   #89	-> 687
    //   #90	-> 743
    //   #91	-> 746
    //   #92	-> 757
    //   #93	-> 763
    //   #94	-> 783
    //   #95	-> 791
    //   #97	-> 794
    //   #98	-> 806
    //   #99	-> 819
    //   #101	-> 834
    //   #102	-> 837
    //   #103	-> 856
    //   #104	-> 881
    //   #103	-> 936
    //   #107	-> 940
    //   #91	-> 943
    //   #113	-> 949
    //   #114	-> 963
    //   #115	-> 997
    //   #116	-> 1030
    //   #117	-> 1086
    //   #118	-> 1093
    //   #119	-> 1106
    //   #121	-> 1125
    //   #122	-> 1149
    //   #124	-> 1171
    //   #125	-> 1195
    //   #126	-> 1216
    //   #127	-> 1240
    //   #128	-> 1268
    //   #129	-> 1281
    //   #130	-> 1309
    //   #131	-> 1314
    //   #132	-> 1327
    //   #133	-> 1340
    //   #134	-> 1353
    //   #135	-> 1361
    //   #138	-> 1391
    //   #139	-> 1404
    //   #140	-> 1412
    //   #142	-> 1456
    //   #145	-> 1494
    //   #146	-> 1507
    //   #147	-> 1515
    //   #149	-> 1561
    //   #152	-> 1601
    //   #157	-> 1607
    //   #158	-> 1635
    //   #159	-> 1659
    //   #160	-> 1685
    //   #161	-> 1709
    //   #164	-> 1736
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   67	18	22	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   95	31	22	pVars_source	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   243	52	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   331	52	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   459	53	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   525	90	22	_level	Lnet/minecraft/world/level/Level;
    //   628	8	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   657	16	22	_plrCldCheck32	Lnet/minecraft/world/entity/player/Player;
    //   726	17	23	_livEnt36	Lnet/minecraft/world/entity/LivingEntity;
    //   819	15	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   837	103	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   749	200	24	index0	I
    //   986	11	23	_livEnt43	Lnet/minecraft/world/entity/LivingEntity;
    //   1069	17	24	_livEnt48	Lnet/minecraft/world/entity/LivingEntity;
    //   1106	16	25	_player	Lnet/minecraft/world/entity/player/Player;
    //   1138	33	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1184	32	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1229	39	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1309	82	26	entityToSpawn	Lnet/minecraft/world/entity/Entity;
    //   1281	110	25	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1404	90	25	_level	Lnet/minecraft/world/level/Level;
    //   1507	94	25	_level	Lnet/minecraft/world/level/Level;
    //   1648	37	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1698	38	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1737	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1737	1	damaged_entity	Lnet/minecraft/world/entity/Entity;
    //   0	1737	2	entity	Lnet/minecraft/world/entity/Entity;
    //   11	1726	3	entity_a	Lnet/minecraft/world/entity/Entity;
    //   16	1721	4	item_A	Lnet/minecraft/world/item/ItemStack;
    //   20	1717	5	STR1	Ljava/lang/String;
    //   23	1714	6	x_pos	D
    //   26	1711	8	y_pos	D
    //   29	1708	10	z_pos	D
    //   32	1705	12	NUM1	D
    //   35	1702	14	T1	D
    //   38	1699	16	T1source	D
    //   41	1696	18	T2Source	D
    //   44	1693	20	T2	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectAttackProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */