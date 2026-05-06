package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueStarRageProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: dconst_0
    //   13: dstore #7
    //   15: dconst_0
    //   16: dstore #9
    //   18: dconst_0
    //   19: dstore #11
    //   21: dconst_0
    //   22: dstore #13
    //   24: dconst_0
    //   25: dstore #15
    //   27: dconst_0
    //   28: dstore #17
    //   30: dconst_0
    //   31: dstore #19
    //   33: dconst_0
    //   34: dstore #21
    //   36: dconst_0
    //   37: dstore #23
    //   39: aload_1
    //   40: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   43: ldc 'skill'
    //   45: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   48: ldc2_w 915.0
    //   51: dcmpl
    //   52: ifne -> 103
    //   55: aload_1
    //   56: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   59: ldc 'cnt1'
    //   61: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   64: dconst_0
    //   65: dcmpl
    //   66: ifne -> 103
    //   69: aload_1
    //   70: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   73: ldc 'cnt1'
    //   75: ldc2_w 61.0
    //   78: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   81: aload_1
    //   82: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   85: ldc 'cnt2'
    //   87: dconst_1
    //   88: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   91: aload_1
    //   92: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   95: ldc 'cnt3'
    //   97: ldc2_w -2.0
    //   100: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   103: aload_1
    //   104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   107: ldc 'cnt1'
    //   109: aload_1
    //   110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   113: ldc 'cnt1'
    //   115: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   118: dconst_1
    //   119: dadd
    //   120: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   123: aload_1
    //   124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   127: ldc 'cnt3'
    //   129: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   132: dconst_0
    //   133: dcmpg
    //   134: ifgt -> 915
    //   137: aload_1
    //   138: instanceof net/minecraft/world/entity/LivingEntity
    //   141: ifeq -> 188
    //   144: aload_1
    //   145: checkcast net/minecraft/world/entity/LivingEntity
    //   148: astore #25
    //   150: aload #25
    //   152: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   155: invokevirtual get : ()Ljava/lang/Object;
    //   158: checkcast net/minecraft/world/effect/MobEffect
    //   161: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   164: ifeq -> 188
    //   167: aload #25
    //   169: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   172: invokevirtual get : ()Ljava/lang/Object;
    //   175: checkcast net/minecraft/world/effect/MobEffect
    //   178: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   181: invokevirtual m_19564_ : ()I
    //   184: i2d
    //   185: goto -> 189
    //   188: dconst_0
    //   189: dstore #5
    //   191: iconst_1
    //   192: istore_2
    //   193: aload_1
    //   194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   197: ldc 'cnt3'
    //   199: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   202: dconst_0
    //   203: dcmpl
    //   204: ifne -> 287
    //   207: aload_1
    //   208: instanceof net/minecraft/world/entity/LivingEntity
    //   211: ifeq -> 237
    //   214: aload_1
    //   215: checkcast net/minecraft/world/entity/LivingEntity
    //   218: astore #25
    //   220: aload #25
    //   222: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   225: invokevirtual get : ()Ljava/lang/Object;
    //   228: checkcast net/minecraft/world/effect/MobEffect
    //   231: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   234: ifne -> 245
    //   237: ldc2_w 2.0
    //   240: dstore #5
    //   242: goto -> 284
    //   245: dload #5
    //   247: ldc2_w 5.0
    //   250: dcmpg
    //   251: ifge -> 262
    //   254: ldc2_w 5.0
    //   257: dstore #5
    //   259: goto -> 284
    //   262: dload #5
    //   264: ldc2_w 9.0
    //   267: dcmpg
    //   268: ifge -> 279
    //   271: ldc2_w 9.0
    //   274: dstore #5
    //   276: goto -> 284
    //   279: ldc2_w -1.0
    //   282: dstore #5
    //   284: goto -> 549
    //   287: aload_1
    //   288: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   291: ldc 'cnt3'
    //   293: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   296: ldc2_w -1.0
    //   299: dcmpl
    //   300: ifne -> 355
    //   303: aload_1
    //   304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   307: ldc 'cnt1'
    //   309: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   312: ldc2_w 4.0
    //   315: drem
    //   316: dconst_1
    //   317: dcmpl
    //   318: ifne -> 350
    //   321: dload #5
    //   323: ldc2_w 9.0
    //   326: dcmpg
    //   327: ifge -> 345
    //   330: dload #5
    //   332: dconst_1
    //   333: dadd
    //   334: ldc2_w 9.0
    //   337: invokestatic min : (DD)D
    //   340: dstore #5
    //   342: goto -> 549
    //   345: iconst_0
    //   346: istore_2
    //   347: goto -> 549
    //   350: iconst_0
    //   351: istore_2
    //   352: goto -> 549
    //   355: aload_1
    //   356: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   359: ldc 'cnt3'
    //   361: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   364: ldc2_w -2.0
    //   367: dcmpl
    //   368: ifne -> 547
    //   371: dload #5
    //   373: ldc2_w 255.0
    //   376: dcmpl
    //   377: iflt -> 475
    //   380: aload_1
    //   381: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   384: ldc 'cnt4'
    //   386: aload_1
    //   387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   390: ldc 'cnt4'
    //   392: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   395: dconst_1
    //   396: dadd
    //   397: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   400: ldc2_w 255.0
    //   403: aload_1
    //   404: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   407: ldc 'cnt4'
    //   409: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   412: dconst_1
    //   413: dadd
    //   414: ldc2_w 3.0
    //   417: invokestatic pow : (DD)D
    //   420: dadd
    //   421: dstore #5
    //   423: aload_1
    //   424: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   427: aconst_null
    //   428: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   431: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   434: dup
    //   435: invokespecial <init> : ()V
    //   438: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   441: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   444: getfield PlayerCursePowerChange : D
    //   447: ldc2_w 80.0
    //   450: dsub
    //   451: dstore #25
    //   453: aload_1
    //   454: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   457: aconst_null
    //   458: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   461: dload #25
    //   463: aload_1
    //   464: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   469: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   472: goto -> 549
    //   475: dload #5
    //   477: ldc2_w 9.0
    //   480: invokestatic max : (DD)D
    //   483: ldc2_w 20.0
    //   486: dadd
    //   487: ldc2_w 255.0
    //   490: invokestatic min : (DD)D
    //   493: dstore #5
    //   495: aload_1
    //   496: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   499: aconst_null
    //   500: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   503: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   506: dup
    //   507: invokespecial <init> : ()V
    //   510: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   513: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   516: getfield PlayerCursePowerChange : D
    //   519: ldc2_w 40.0
    //   522: dsub
    //   523: dstore #25
    //   525: aload_1
    //   526: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   529: aconst_null
    //   530: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   533: dload #25
    //   535: aload_1
    //   536: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   541: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   544: goto -> 549
    //   547: iconst_0
    //   548: istore_2
    //   549: iload_2
    //   550: ifeq -> 915
    //   553: dload #5
    //   555: dconst_0
    //   556: dcmpl
    //   557: iflt -> 734
    //   560: aload_1
    //   561: astore #25
    //   563: aload #25
    //   565: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   568: invokevirtual m_5776_ : ()Z
    //   571: ifne -> 673
    //   574: aload #25
    //   576: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   579: ifnull -> 673
    //   582: aload #25
    //   584: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   587: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   590: new net/minecraft/commands/CommandSourceStack
    //   593: dup
    //   594: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   597: aload #25
    //   599: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   602: aload #25
    //   604: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   607: aload #25
    //   609: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   612: instanceof net/minecraft/server/level/ServerLevel
    //   615: ifeq -> 629
    //   618: aload #25
    //   620: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   623: checkcast net/minecraft/server/level/ServerLevel
    //   626: goto -> 630
    //   629: aconst_null
    //   630: iconst_4
    //   631: aload #25
    //   633: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   636: invokeinterface getString : ()Ljava/lang/String;
    //   641: aload #25
    //   643: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   646: aload #25
    //   648: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   651: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   654: aload #25
    //   656: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   659: dload #5
    //   661: invokestatic round : (D)J
    //   664: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   669: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   672: pop
    //   673: aload_1
    //   674: instanceof net/minecraft/world/entity/player/Player
    //   677: ifeq -> 731
    //   680: aload_1
    //   681: checkcast net/minecraft/world/entity/player/Player
    //   684: astore #25
    //   686: aload #25
    //   688: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   691: invokevirtual m_5776_ : ()Z
    //   694: ifne -> 731
    //   697: aload #25
    //   699: ldc_w 'effect.star_rage'
    //   702: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   705: invokevirtual getString : ()Ljava/lang/String;
    //   708: dload #5
    //   710: dconst_1
    //   711: dadd
    //   712: ldc2_w 10.0
    //   715: dmul
    //   716: invokestatic round : (D)J
    //   719: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;J)Ljava/lang/String;
    //   724: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   727: iconst_0
    //   728: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   731: goto -> 809
    //   734: aload_1
    //   735: instanceof net/minecraft/world/entity/LivingEntity
    //   738: ifeq -> 762
    //   741: aload_1
    //   742: checkcast net/minecraft/world/entity/LivingEntity
    //   745: astore #25
    //   747: aload #25
    //   749: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   752: invokevirtual get : ()Ljava/lang/Object;
    //   755: checkcast net/minecraft/world/effect/MobEffect
    //   758: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   761: pop
    //   762: aload_1
    //   763: instanceof net/minecraft/world/entity/player/Player
    //   766: ifeq -> 809
    //   769: aload_1
    //   770: checkcast net/minecraft/world/entity/player/Player
    //   773: astore #25
    //   775: aload #25
    //   777: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   780: invokevirtual m_5776_ : ()Z
    //   783: ifne -> 809
    //   786: aload #25
    //   788: ldc_w 'effect.star_rage'
    //   791: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   794: invokevirtual getString : ()Ljava/lang/String;
    //   797: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   802: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   805: iconst_0
    //   806: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
    //   809: aload_1
    //   810: astore #25
    //   812: aload #25
    //   814: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   817: invokevirtual m_5776_ : ()Z
    //   820: ifne -> 915
    //   823: aload #25
    //   825: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   828: ifnull -> 915
    //   831: aload #25
    //   833: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   836: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   839: new net/minecraft/commands/CommandSourceStack
    //   842: dup
    //   843: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   846: aload #25
    //   848: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   851: aload #25
    //   853: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   856: aload #25
    //   858: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   861: instanceof net/minecraft/server/level/ServerLevel
    //   864: ifeq -> 878
    //   867: aload #25
    //   869: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   872: checkcast net/minecraft/server/level/ServerLevel
    //   875: goto -> 879
    //   878: aconst_null
    //   879: iconst_4
    //   880: aload #25
    //   882: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   885: invokeinterface getString : ()Ljava/lang/String;
    //   890: aload #25
    //   892: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   895: aload #25
    //   897: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   900: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   903: aload #25
    //   905: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   908: ldc_w 'playsound ui.button.click master @s'
    //   911: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   914: pop
    //   915: aload_1
    //   916: instanceof net/minecraft/world/entity/player/Player
    //   919: ifne -> 979
    //   922: aload_1
    //   923: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   926: ldc_w 'PRESS_Z'
    //   929: iconst_0
    //   930: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   933: aload_1
    //   934: instanceof net/minecraft/world/entity/Mob
    //   937: ifeq -> 954
    //   940: aload_1
    //   941: checkcast net/minecraft/world/entity/Mob
    //   944: astore #25
    //   946: aload #25
    //   948: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   951: goto -> 955
    //   954: aconst_null
    //   955: instanceof net/minecraft/world/entity/LivingEntity
    //   958: ifeq -> 979
    //   961: aload_1
    //   962: instanceof net/mcreator/jujutsucraft/entity/TsukumoYukiEntity
    //   965: ifeq -> 979
    //   968: aload_1
    //   969: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   972: ldc_w 'PRESS_Z'
    //   975: iconst_1
    //   976: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   979: aload_1
    //   980: invokevirtual m_20185_ : ()D
    //   983: dstore #9
    //   985: aload_1
    //   986: invokevirtual m_20186_ : ()D
    //   989: aload_1
    //   990: invokevirtual m_20206_ : ()F
    //   993: f2d
    //   994: ldc2_w 0.5
    //   997: dmul
    //   998: dadd
    //   999: dstore #11
    //   1001: aload_1
    //   1002: invokevirtual m_20189_ : ()D
    //   1005: dstore #13
    //   1007: aload_1
    //   1008: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1011: ldc_w 'PRESS_Z'
    //   1014: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1017: ifne -> 1034
    //   1020: aload_1
    //   1021: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1024: ldc 'cnt2'
    //   1026: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1029: dconst_0
    //   1030: dcmpl
    //   1031: ifle -> 2868
    //   1034: aload_1
    //   1035: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1038: ldc 'cnt1'
    //   1040: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1043: ldc2_w 230.0
    //   1046: dcmpl
    //   1047: ifle -> 1231
    //   1050: aload_1
    //   1051: instanceof net/minecraft/world/entity/player/Player
    //   1054: ifeq -> 1084
    //   1057: aload_1
    //   1058: instanceof net/minecraft/world/entity/player/Player
    //   1061: ifeq -> 1084
    //   1064: aload_1
    //   1065: checkcast net/minecraft/world/entity/player/Player
    //   1068: astore #25
    //   1070: aload #25
    //   1072: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   1075: getfield f_35937_ : Z
    //   1078: ifeq -> 1084
    //   1081: goto -> 1190
    //   1084: aload_1
    //   1085: astore #26
    //   1087: aload #26
    //   1089: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1092: invokevirtual m_5776_ : ()Z
    //   1095: ifne -> 1190
    //   1098: aload #26
    //   1100: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1103: ifnull -> 1190
    //   1106: aload #26
    //   1108: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1111: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1114: new net/minecraft/commands/CommandSourceStack
    //   1117: dup
    //   1118: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1121: aload #26
    //   1123: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1126: aload #26
    //   1128: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1131: aload #26
    //   1133: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1136: instanceof net/minecraft/server/level/ServerLevel
    //   1139: ifeq -> 1153
    //   1142: aload #26
    //   1144: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1147: checkcast net/minecraft/server/level/ServerLevel
    //   1150: goto -> 1154
    //   1153: aconst_null
    //   1154: iconst_4
    //   1155: aload #26
    //   1157: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1160: invokeinterface getString : ()Ljava/lang/String;
    //   1165: aload #26
    //   1167: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1170: aload #26
    //   1172: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1175: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1178: aload #26
    //   1180: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1183: ldc_w 'kill @s'
    //   1186: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1189: pop
    //   1190: aload_1
    //   1191: instanceof net/minecraft/world/entity/LivingEntity
    //   1194: ifeq -> 1218
    //   1197: aload_1
    //   1198: checkcast net/minecraft/world/entity/LivingEntity
    //   1201: astore #25
    //   1203: aload #25
    //   1205: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1208: invokevirtual get : ()Ljava/lang/Object;
    //   1211: checkcast net/minecraft/world/effect/MobEffect
    //   1214: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1217: pop
    //   1218: aload_1
    //   1219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1222: ldc 'skill'
    //   1224: dconst_0
    //   1225: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1228: goto -> 2878
    //   1231: aload_1
    //   1232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1235: ldc 'cnt1'
    //   1237: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1240: ldc2_w 60.0
    //   1243: dcmpl
    //   1244: ifle -> 2824
    //   1247: aload_1
    //   1248: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1251: ldc 'skill'
    //   1253: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1256: ldc2_w 915.0
    //   1259: dcmpl
    //   1260: ifne -> 2680
    //   1263: aload_1
    //   1264: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1267: ldc 'cnt2'
    //   1269: dconst_1
    //   1270: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1273: aload_1
    //   1274: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1277: ldc 'cnt3'
    //   1279: ldc2_w -2.0
    //   1282: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1285: aload_1
    //   1286: instanceof net/minecraft/world/entity/LivingEntity
    //   1289: ifeq -> 1335
    //   1292: aload_1
    //   1293: checkcast net/minecraft/world/entity/LivingEntity
    //   1296: astore #25
    //   1298: aload #25
    //   1300: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1303: invokevirtual get : ()Ljava/lang/Object;
    //   1306: checkcast net/minecraft/world/effect/MobEffect
    //   1309: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1312: ifeq -> 1335
    //   1315: aload #25
    //   1317: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1320: invokevirtual get : ()Ljava/lang/Object;
    //   1323: checkcast net/minecraft/world/effect/MobEffect
    //   1326: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1329: invokevirtual m_19564_ : ()I
    //   1332: goto -> 1336
    //   1335: iconst_0
    //   1336: i2d
    //   1337: ldc2_w 0.1
    //   1340: dmul
    //   1341: invokestatic round : (D)J
    //   1344: l2d
    //   1345: dstore #5
    //   1347: aload_1
    //   1348: instanceof net/minecraft/world/entity/LivingEntity
    //   1351: ifeq -> 1397
    //   1354: aload_1
    //   1355: checkcast net/minecraft/world/entity/LivingEntity
    //   1358: astore #25
    //   1360: aload #25
    //   1362: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1365: invokevirtual get : ()Ljava/lang/Object;
    //   1368: checkcast net/minecraft/world/effect/MobEffect
    //   1371: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1374: ifeq -> 1397
    //   1377: aload #25
    //   1379: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STAR_RAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   1382: invokevirtual get : ()Ljava/lang/Object;
    //   1385: checkcast net/minecraft/world/effect/MobEffect
    //   1388: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1391: invokevirtual m_19564_ : ()I
    //   1394: goto -> 1398
    //   1397: iconst_0
    //   1398: iconst_2
    //   1399: imul
    //   1400: i2f
    //   1401: invokestatic round : (F)I
    //   1404: i2d
    //   1405: dstore_3
    //   1406: aload_1
    //   1407: instanceof net/minecraft/world/entity/LivingEntity
    //   1410: ifeq -> 1457
    //   1413: aload_1
    //   1414: checkcast net/minecraft/world/entity/LivingEntity
    //   1417: astore #25
    //   1419: aload #25
    //   1421: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1424: invokevirtual m_5776_ : ()Z
    //   1427: ifne -> 1457
    //   1430: aload #25
    //   1432: new net/minecraft/world/effect/MobEffectInstance
    //   1435: dup
    //   1436: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1439: invokevirtual get : ()Ljava/lang/Object;
    //   1442: checkcast net/minecraft/world/effect/MobEffect
    //   1445: dload_3
    //   1446: d2i
    //   1447: iconst_1
    //   1448: iconst_0
    //   1449: iconst_0
    //   1450: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1453: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1456: pop
    //   1457: aload_1
    //   1458: instanceof net/minecraft/world/entity/LivingEntity
    //   1461: ifeq -> 1516
    //   1464: aload_1
    //   1465: checkcast net/minecraft/world/entity/LivingEntity
    //   1468: astore #25
    //   1470: aload #25
    //   1472: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1475: invokevirtual m_5776_ : ()Z
    //   1478: ifne -> 1516
    //   1481: aload #25
    //   1483: new net/minecraft/world/effect/MobEffectInstance
    //   1486: dup
    //   1487: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1490: dload_3
    //   1491: ldc2_w 200.0
    //   1494: invokestatic min : (DD)D
    //   1497: d2i
    //   1498: dload #5
    //   1500: ldc2_w 3.0
    //   1503: invokestatic min : (DD)D
    //   1506: d2i
    //   1507: iconst_0
    //   1508: iconst_0
    //   1509: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1512: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1515: pop
    //   1516: aload_1
    //   1517: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1520: ldc 'cnt1'
    //   1522: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1525: ldc2_w 61.0
    //   1528: dcmpl
    //   1529: ifne -> 1746
    //   1532: aload_0
    //   1533: instanceof net/minecraft/world/level/Level
    //   1536: ifeq -> 1639
    //   1539: aload_0
    //   1540: checkcast net/minecraft/world/level/Level
    //   1543: astore #25
    //   1545: aload #25
    //   1547: invokevirtual m_5776_ : ()Z
    //   1550: ifne -> 1599
    //   1553: aload #25
    //   1555: aconst_null
    //   1556: dload #9
    //   1558: dload #11
    //   1560: dload #13
    //   1562: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1565: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1568: new net/minecraft/resources/ResourceLocation
    //   1571: dup
    //   1572: ldc_w 'jujutsucraft:electric_shock'
    //   1575: invokespecial <init> : (Ljava/lang/String;)V
    //   1578: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1583: checkcast net/minecraft/sounds/SoundEvent
    //   1586: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1589: fconst_2
    //   1590: ldc_w 0.5
    //   1593: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1596: goto -> 1639
    //   1599: aload #25
    //   1601: dload #9
    //   1603: dload #11
    //   1605: dload #13
    //   1607: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1610: new net/minecraft/resources/ResourceLocation
    //   1613: dup
    //   1614: ldc_w 'jujutsucraft:electric_shock'
    //   1617: invokespecial <init> : (Ljava/lang/String;)V
    //   1620: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1625: checkcast net/minecraft/sounds/SoundEvent
    //   1628: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1631: fconst_2
    //   1632: ldc_w 0.5
    //   1635: iconst_0
    //   1636: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1639: aload_0
    //   1640: instanceof net/minecraft/world/level/Level
    //   1643: ifeq -> 1746
    //   1646: aload_0
    //   1647: checkcast net/minecraft/world/level/Level
    //   1650: astore #25
    //   1652: aload #25
    //   1654: invokevirtual m_5776_ : ()Z
    //   1657: ifne -> 1706
    //   1660: aload #25
    //   1662: aconst_null
    //   1663: dload #9
    //   1665: dload #11
    //   1667: dload #13
    //   1669: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1672: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1675: new net/minecraft/resources/ResourceLocation
    //   1678: dup
    //   1679: ldc_w 'jujutsucraft:frame_set'
    //   1682: invokespecial <init> : (Ljava/lang/String;)V
    //   1685: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1690: checkcast net/minecraft/sounds/SoundEvent
    //   1693: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1696: fconst_2
    //   1697: ldc_w 0.5
    //   1700: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1703: goto -> 1746
    //   1706: aload #25
    //   1708: dload #9
    //   1710: dload #11
    //   1712: dload #13
    //   1714: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1717: new net/minecraft/resources/ResourceLocation
    //   1720: dup
    //   1721: ldc_w 'jujutsucraft:frame_set'
    //   1724: invokespecial <init> : (Ljava/lang/String;)V
    //   1727: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1732: checkcast net/minecraft/sounds/SoundEvent
    //   1735: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1738: fconst_2
    //   1739: ldc_w 0.5
    //   1742: iconst_0
    //   1743: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1746: aload_1
    //   1747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1750: ldc 'cnt1'
    //   1752: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1755: ldc2_w 100.0
    //   1758: dcmpl
    //   1759: ifle -> 2397
    //   1762: aload_1
    //   1763: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1766: ldc 'cnt1'
    //   1768: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1771: ldc2_w 101.0
    //   1774: dcmpl
    //   1775: ifne -> 2291
    //   1778: sipush #500
    //   1781: aload_1
    //   1782: instanceof net/minecraft/world/entity/LivingEntity
    //   1785: ifeq -> 1819
    //   1788: aload_1
    //   1789: checkcast net/minecraft/world/entity/LivingEntity
    //   1792: astore #25
    //   1794: aload #25
    //   1796: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1799: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1802: ifeq -> 1819
    //   1805: aload #25
    //   1807: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1810: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1813: invokevirtual m_19564_ : ()I
    //   1816: goto -> 1820
    //   1819: iconst_0
    //   1820: bipush #50
    //   1822: imul
    //   1823: iadd
    //   1824: i2d
    //   1825: dstore #7
    //   1827: aload_0
    //   1828: instanceof net/minecraft/server/level/ServerLevel
    //   1831: ifeq -> 2249
    //   1834: aload_0
    //   1835: checkcast net/minecraft/server/level/ServerLevel
    //   1838: astore #25
    //   1840: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.BLACK_HOLE : Lnet/minecraftforge/registries/RegistryObject;
    //   1843: invokevirtual get : ()Ljava/lang/Object;
    //   1846: checkcast net/minecraft/world/entity/EntityType
    //   1849: aload #25
    //   1851: aconst_null
    //   1852: aconst_null
    //   1853: dload #9
    //   1855: dload #11
    //   1857: dload #13
    //   1859: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1862: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1865: iconst_0
    //   1866: iconst_0
    //   1867: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1870: astore #26
    //   1872: aload #26
    //   1874: ifnull -> 2249
    //   1877: aload #26
    //   1879: aload_0
    //   1880: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1885: invokeinterface m_188501_ : ()F
    //   1890: ldc_w 360.0
    //   1893: fmul
    //   1894: invokevirtual m_146922_ : (F)V
    //   1897: aload_1
    //   1898: aload #26
    //   1900: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1903: aload #26
    //   1905: astore #27
    //   1907: aload #27
    //   1909: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1912: invokevirtual m_5776_ : ()Z
    //   1915: ifne -> 2010
    //   1918: aload #27
    //   1920: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1923: ifnull -> 2010
    //   1926: aload #27
    //   1928: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1931: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1934: new net/minecraft/commands/CommandSourceStack
    //   1937: dup
    //   1938: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1941: aload #27
    //   1943: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1946: aload #27
    //   1948: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1951: aload #27
    //   1953: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1956: instanceof net/minecraft/server/level/ServerLevel
    //   1959: ifeq -> 1973
    //   1962: aload #27
    //   1964: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1967: checkcast net/minecraft/server/level/ServerLevel
    //   1970: goto -> 1974
    //   1973: aconst_null
    //   1974: iconst_4
    //   1975: aload #27
    //   1977: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1980: invokeinterface getString : ()Ljava/lang/String;
    //   1985: aload #27
    //   1987: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1990: aload #27
    //   1992: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1995: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1998: aload #27
    //   2000: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2003: ldc_w 'data merge entity @s {NoAI:1b}'
    //   2006: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2009: pop
    //   2010: aload #26
    //   2012: astore #27
    //   2014: aload #27
    //   2016: aload_1
    //   2017: invokevirtual m_146908_ : ()F
    //   2020: invokevirtual m_146922_ : (F)V
    //   2023: aload #27
    //   2025: aload_1
    //   2026: invokevirtual m_146909_ : ()F
    //   2029: invokevirtual m_146926_ : (F)V
    //   2032: aload #27
    //   2034: aload #27
    //   2036: invokevirtual m_146908_ : ()F
    //   2039: invokevirtual m_5618_ : (F)V
    //   2042: aload #27
    //   2044: aload #27
    //   2046: invokevirtual m_146908_ : ()F
    //   2049: invokevirtual m_5616_ : (F)V
    //   2052: aload #27
    //   2054: aload #27
    //   2056: invokevirtual m_146908_ : ()F
    //   2059: putfield f_19859_ : F
    //   2062: aload #27
    //   2064: aload #27
    //   2066: invokevirtual m_146909_ : ()F
    //   2069: putfield f_19860_ : F
    //   2072: aload #27
    //   2074: instanceof net/minecraft/world/entity/LivingEntity
    //   2077: ifeq -> 2107
    //   2080: aload #27
    //   2082: checkcast net/minecraft/world/entity/LivingEntity
    //   2085: astore #28
    //   2087: aload #28
    //   2089: aload #28
    //   2091: invokevirtual m_146908_ : ()F
    //   2094: putfield f_20884_ : F
    //   2097: aload #28
    //   2099: aload #28
    //   2101: invokevirtual m_146908_ : ()F
    //   2104: putfield f_20886_ : F
    //   2107: aload #26
    //   2109: instanceof net/minecraft/world/entity/LivingEntity
    //   2112: ifeq -> 2149
    //   2115: aload #26
    //   2117: checkcast net/minecraft/world/entity/LivingEntity
    //   2120: astore #27
    //   2122: aload #27
    //   2124: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2127: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2130: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2133: ifeq -> 2149
    //   2136: aload #27
    //   2138: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   2141: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2144: dload #7
    //   2146: invokevirtual m_22100_ : (D)V
    //   2149: aload #26
    //   2151: instanceof net/minecraft/world/entity/LivingEntity
    //   2154: ifeq -> 2172
    //   2157: aload #26
    //   2159: checkcast net/minecraft/world/entity/LivingEntity
    //   2162: astore #27
    //   2164: aload #27
    //   2166: dload #7
    //   2168: d2f
    //   2169: invokevirtual m_21153_ : (F)V
    //   2172: aload #26
    //   2174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2177: ldc_w 'cnt6'
    //   2180: ldc2_w 30.0
    //   2183: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2186: aload #26
    //   2188: instanceof net/minecraft/world/entity/LivingEntity
    //   2191: ifeq -> 2241
    //   2194: aload #26
    //   2196: checkcast net/minecraft/world/entity/LivingEntity
    //   2199: astore #27
    //   2201: aload #27
    //   2203: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2206: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2209: invokevirtual get : ()Ljava/lang/Object;
    //   2212: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2215: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2218: ifeq -> 2241
    //   2221: aload #27
    //   2223: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2226: invokevirtual get : ()Ljava/lang/Object;
    //   2229: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2232: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2235: ldc2_w 8.0
    //   2238: invokevirtual m_22100_ : (D)V
    //   2241: aload #25
    //   2243: aload #26
    //   2245: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2248: pop
    //   2249: aload_1
    //   2250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2253: ldc_w 'x_pos'
    //   2256: aload_1
    //   2257: invokevirtual m_20185_ : ()D
    //   2260: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2263: aload_1
    //   2264: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2267: ldc_w 'y_pos'
    //   2270: aload_1
    //   2271: invokevirtual m_20186_ : ()D
    //   2274: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2277: aload_1
    //   2278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2281: ldc_w 'z_pos'
    //   2284: aload_1
    //   2285: invokevirtual m_20189_ : ()D
    //   2288: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2291: aload_1
    //   2292: new net/minecraft/world/damagesource/DamageSource
    //   2295: dup
    //   2296: aload_0
    //   2297: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
    //   2302: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   2305: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
    //   2310: getstatic net/minecraft/world/damagesource/DamageTypes.f_268433_ : Lnet/minecraft/resources/ResourceKey;
    //   2313: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
    //   2318: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
    //   2321: aload_1
    //   2322: instanceof net/minecraft/world/entity/LivingEntity
    //   2325: ifeq -> 2342
    //   2328: aload_1
    //   2329: checkcast net/minecraft/world/entity/LivingEntity
    //   2332: astore #25
    //   2334: aload #25
    //   2336: invokevirtual m_21223_ : ()F
    //   2339: goto -> 2345
    //   2342: ldc_w -1.0
    //   2345: f2d
    //   2346: ldc2_w 0.5
    //   2349: dmul
    //   2350: d2f
    //   2351: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
    //   2354: pop
    //   2355: aload_1
    //   2356: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2359: ldc 'cnt1'
    //   2361: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2364: ldc2_w 140.0
    //   2367: dcmpl
    //   2368: ifle -> 2381
    //   2371: aload_1
    //   2372: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2375: ldc 'cnt3'
    //   2377: dconst_1
    //   2378: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2381: aload_1
    //   2382: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2385: ldc_w 'Damage'
    //   2388: ldc2_w 35.0
    //   2391: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2394: goto -> 2410
    //   2397: aload_1
    //   2398: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2401: ldc_w 'Damage'
    //   2404: ldc2_w 20.0
    //   2407: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2410: aload_1
    //   2411: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2414: aload_1
    //   2415: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2418: dstore #21
    //   2420: iconst_0
    //   2421: istore #25
    //   2423: iload #25
    //   2425: bipush #8
    //   2427: if_icmpge -> 2680
    //   2430: aload_1
    //   2431: invokevirtual m_20185_ : ()D
    //   2434: invokestatic random : ()D
    //   2437: ldc2_w 0.5
    //   2440: dsub
    //   2441: ldc2_w 25.0
    //   2444: dmul
    //   2445: dload #21
    //   2447: dmul
    //   2448: dadd
    //   2449: dstore #9
    //   2451: aload_1
    //   2452: invokevirtual m_20186_ : ()D
    //   2455: invokestatic random : ()D
    //   2458: ldc2_w 0.5
    //   2461: dsub
    //   2462: ldc2_w 25.0
    //   2465: dmul
    //   2466: dload #21
    //   2468: dmul
    //   2469: dadd
    //   2470: dstore #11
    //   2472: aload_1
    //   2473: invokevirtual m_20189_ : ()D
    //   2476: invokestatic random : ()D
    //   2479: ldc2_w 0.5
    //   2482: dsub
    //   2483: ldc2_w 25.0
    //   2486: dmul
    //   2487: dload #21
    //   2489: dmul
    //   2490: dadd
    //   2491: dstore #13
    //   2493: aload_1
    //   2494: invokevirtual m_20185_ : ()D
    //   2497: dload #9
    //   2499: dsub
    //   2500: dstore #19
    //   2502: aload_1
    //   2503: invokevirtual m_20186_ : ()D
    //   2506: dload #11
    //   2508: dsub
    //   2509: dstore #15
    //   2511: aload_1
    //   2512: invokevirtual m_20189_ : ()D
    //   2515: dload #13
    //   2517: dsub
    //   2518: dstore #17
    //   2520: dload #19
    //   2522: ldc2_w 2.0
    //   2525: invokestatic pow : (DD)D
    //   2528: dload #15
    //   2530: ldc2_w 2.0
    //   2533: invokestatic pow : (DD)D
    //   2536: dadd
    //   2537: dload #17
    //   2539: ldc2_w 2.0
    //   2542: invokestatic pow : (DD)D
    //   2545: dadd
    //   2546: invokestatic sqrt : (D)D
    //   2549: dstore #23
    //   2551: dload #23
    //   2553: dconst_0
    //   2554: dcmpl
    //   2555: ifeq -> 2674
    //   2558: dload #19
    //   2560: dload #23
    //   2562: ddiv
    //   2563: dstore #19
    //   2565: dload #15
    //   2567: dload #23
    //   2569: ddiv
    //   2570: dstore #15
    //   2572: dload #17
    //   2574: dload #23
    //   2576: ddiv
    //   2577: dstore #17
    //   2579: aload_0
    //   2580: instanceof net/minecraft/server/level/ServerLevel
    //   2583: ifeq -> 2674
    //   2586: aload_0
    //   2587: checkcast net/minecraft/server/level/ServerLevel
    //   2590: astore #26
    //   2592: aload #26
    //   2594: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2597: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2600: new net/minecraft/commands/CommandSourceStack
    //   2603: dup
    //   2604: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2607: new net/minecraft/world/phys/Vec3
    //   2610: dup
    //   2611: dload #9
    //   2613: dload #11
    //   2615: dload #13
    //   2617: invokespecial <init> : (DDD)V
    //   2620: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   2623: aload #26
    //   2625: iconst_4
    //   2626: ldc_w ''
    //   2629: ldc_w ''
    //   2632: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   2635: aload #26
    //   2637: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2640: aconst_null
    //   2641: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2644: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   2647: dload #19
    //   2649: ldc2_w 10000.0
    //   2652: dmul
    //   2653: dload #15
    //   2655: ldc2_w 10000.0
    //   2658: dmul
    //   2659: dload #17
    //   2661: ldc2_w 10000.0
    //   2664: dmul
    //   2665: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
    //   2670: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2673: pop
    //   2674: iinc #25, 1
    //   2677: goto -> 2423
    //   2680: aload_1
    //   2681: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2684: ldc 'skill'
    //   2686: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2689: ldc2_w 915.0
    //   2692: dcmpl
    //   2693: ifeq -> 2878
    //   2696: aload_1
    //   2697: instanceof net/minecraft/world/entity/player/Player
    //   2700: ifeq -> 2789
    //   2703: aload_1
    //   2704: instanceof net/minecraft/server/level/ServerPlayer
    //   2707: ifeq -> 2762
    //   2710: aload_1
    //   2711: checkcast net/minecraft/server/level/ServerPlayer
    //   2714: astore #25
    //   2716: aload #25
    //   2718: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2721: instanceof net/minecraft/server/level/ServerLevel
    //   2724: ifeq -> 2762
    //   2727: aload #25
    //   2729: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   2732: aload #25
    //   2734: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   2737: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   2740: new net/minecraft/resources/ResourceLocation
    //   2743: dup
    //   2744: ldc_w 'jujutsucraft:skill_black_hole'
    //   2747: invokespecial <init> : (Ljava/lang/String;)V
    //   2750: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   2753: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   2756: invokevirtual m_8193_ : ()Z
    //   2759: ifne -> 2796
    //   2762: aload_1
    //   2763: instanceof net/minecraft/world/entity/player/Player
    //   2766: ifeq -> 2811
    //   2769: aload_1
    //   2770: checkcast net/minecraft/world/entity/player/Player
    //   2773: astore #26
    //   2775: aload #26
    //   2777: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
    //   2780: getfield f_35937_ : Z
    //   2783: ifeq -> 2811
    //   2786: goto -> 2796
    //   2789: aload_1
    //   2790: instanceof net/mcreator/jujutsucraft/entity/TsukumoYukiEntity
    //   2793: ifeq -> 2811
    //   2796: aload_1
    //   2797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2800: ldc 'skill'
    //   2802: ldc2_w 915.0
    //   2805: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2808: goto -> 2878
    //   2811: aload_1
    //   2812: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2815: ldc 'skill'
    //   2817: dconst_0
    //   2818: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2821: goto -> 2878
    //   2824: aload_1
    //   2825: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2828: ldc 'cnt1'
    //   2830: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2833: ldc2_w 10.0
    //   2836: dcmpl
    //   2837: ifle -> 2855
    //   2840: aload_1
    //   2841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2844: ldc 'cnt3'
    //   2846: ldc2_w -1.0
    //   2849: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2852: goto -> 2878
    //   2855: aload_1
    //   2856: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2859: ldc 'cnt3'
    //   2861: dconst_1
    //   2862: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2865: goto -> 2878
    //   2868: aload_1
    //   2869: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2872: ldc 'skill'
    //   2874: dconst_0
    //   2875: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2878: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #37	-> 0
    //   #38	-> 4
    //   #39	-> 5
    //   #40	-> 7
    //   #41	-> 9
    //   #42	-> 12
    //   #43	-> 15
    //   #44	-> 18
    //   #45	-> 21
    //   #46	-> 24
    //   #47	-> 27
    //   #48	-> 30
    //   #49	-> 33
    //   #50	-> 36
    //   #51	-> 39
    //   #52	-> 55
    //   #53	-> 69
    //   #54	-> 81
    //   #55	-> 91
    //   #58	-> 103
    //   #59	-> 123
    //   #60	-> 137
    //   #61	-> 191
    //   #62	-> 193
    //   #63	-> 207
    //   #64	-> 237
    //   #66	-> 245
    //   #67	-> 254
    //   #68	-> 262
    //   #69	-> 271
    //   #71	-> 279
    //   #74	-> 287
    //   #75	-> 303
    //   #76	-> 321
    //   #77	-> 330
    //   #79	-> 345
    //   #82	-> 350
    //   #84	-> 355
    //   #85	-> 371
    //   #86	-> 380
    //   #87	-> 400
    //   #89	-> 423
    //   #90	-> 453
    //   #94	-> 472
    //   #96	-> 475
    //   #98	-> 495
    //   #99	-> 525
    //   #103	-> 544
    //   #106	-> 547
    //   #108	-> 549
    //   #109	-> 553
    //   #111	-> 560
    //   #112	-> 563
    //   #113	-> 582
    //   #114	-> 633
    //   #113	-> 669
    //   #117	-> 673
    //   #118	-> 697
    //   #120	-> 734
    //   #121	-> 747
    //   #122	-> 762
    //   #123	-> 786
    //   #126	-> 809
    //   #127	-> 812
    //   #128	-> 831
    //   #129	-> 882
    //   #128	-> 911
    //   #134	-> 915
    //   #135	-> 922
    //   #136	-> 933
    //   #137	-> 961
    //   #138	-> 968
    //   #142	-> 979
    //   #143	-> 985
    //   #144	-> 1001
    //   #145	-> 1007
    //   #146	-> 1034
    //   #147	-> 1050
    //   #149	-> 1084
    //   #150	-> 1087
    //   #151	-> 1106
    //   #152	-> 1157
    //   #151	-> 1186
    //   #156	-> 1190
    //   #157	-> 1203
    //   #158	-> 1218
    //   #159	-> 1231
    //   #160	-> 1247
    //   #161	-> 1263
    //   #162	-> 1273
    //   #163	-> 1285
    //   #164	-> 1347
    //   #165	-> 1406
    //   #166	-> 1430
    //   #167	-> 1457
    //   #168	-> 1481
    //   #169	-> 1516
    //   #170	-> 1532
    //   #171	-> 1545
    //   #172	-> 1553
    //   #174	-> 1599
    //   #177	-> 1639
    //   #178	-> 1652
    //   #179	-> 1660
    //   #181	-> 1706
    //   #185	-> 1746
    //   #186	-> 1762
    //   #187	-> 1778
    //   #188	-> 1827
    //   #189	-> 1840
    //   #190	-> 1872
    //   #191	-> 1877
    //   #192	-> 1897
    //   #194	-> 1903
    //   #195	-> 1907
    //   #196	-> 1926
    //   #197	-> 1951
    //   #196	-> 2006
    //   #201	-> 2010
    //   #202	-> 2014
    //   #203	-> 2023
    //   #204	-> 2032
    //   #205	-> 2042
    //   #206	-> 2052
    //   #207	-> 2062
    //   #208	-> 2072
    //   #209	-> 2087
    //   #210	-> 2097
    //   #213	-> 2107
    //   #214	-> 2136
    //   #215	-> 2149
    //   #216	-> 2164
    //   #217	-> 2172
    //   #218	-> 2186
    //   #219	-> 2221
    //   #220	-> 2241
    //   #223	-> 2249
    //   #224	-> 2263
    //   #225	-> 2277
    //   #227	-> 2291
    //   #228	-> 2355
    //   #229	-> 2371
    //   #231	-> 2381
    //   #233	-> 2397
    //   #235	-> 2410
    //   #236	-> 2414
    //   #237	-> 2420
    //   #238	-> 2430
    //   #239	-> 2451
    //   #240	-> 2472
    //   #241	-> 2493
    //   #242	-> 2502
    //   #243	-> 2511
    //   #244	-> 2520
    //   #245	-> 2551
    //   #246	-> 2558
    //   #247	-> 2565
    //   #248	-> 2572
    //   #249	-> 2579
    //   #250	-> 2592
    //   #251	-> 2632
    //   #250	-> 2670
    //   #237	-> 2674
    //   #256	-> 2680
    //   #257	-> 2696
    //   #258	-> 2710
    //   #259	-> 2729
    //   #260	-> 2769
    //   #262	-> 2796
    //   #264	-> 2811
    //   #267	-> 2824
    //   #268	-> 2840
    //   #270	-> 2855
    //   #273	-> 2868
    //   #275	-> 2878
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   150	38	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   220	17	25	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   245	39	25	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   453	19	25	_setval	D
    //   525	19	25	_setval	D
    //   563	110	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   686	45	25	_player	Lnet/minecraft/world/entity/player/Player;
    //   747	15	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   775	34	25	_player	Lnet/minecraft/world/entity/player/Player;
    //   812	103	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   946	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1070	14	25	_plr	Lnet/minecraft/world/entity/player/Player;
    //   1087	103	26	_ent	Lnet/minecraft/world/entity/Entity;
    //   1203	15	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1298	37	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1360	37	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1419	38	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1470	46	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1545	94	25	_level	Lnet/minecraft/world/level/Level;
    //   1652	94	25	_level	Lnet/minecraft/world/level/Level;
    //   1794	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1907	103	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   2087	20	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2014	93	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   2122	27	27	_livingEntity64	Lnet/minecraft/world/entity/LivingEntity;
    //   2164	8	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2201	40	27	_livingEntity70	Lnet/minecraft/world/entity/LivingEntity;
    //   1872	377	26	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1840	409	25	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2334	8	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2592	82	26	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2423	257	25	index0	I
    //   2716	46	25	_plr94	Lnet/minecraft/server/level/ServerPlayer;
    //   2775	14	26	_plr	Lnet/minecraft/world/entity/player/Player;
    //   0	2879	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2879	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2872	2	actived	Z
    //   9	2870	3	timer	D
    //   12	2867	5	strength	D
    //   15	2864	7	HP	D
    //   18	2861	9	x_pos	D
    //   21	2858	11	y_pos	D
    //   24	2855	13	z_pos	D
    //   27	2852	15	y_power	D
    //   30	2849	17	z_power	D
    //   33	2846	19	x_power	D
    //   36	2843	21	range	D
    //   39	2840	23	dis	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueStarRageProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */