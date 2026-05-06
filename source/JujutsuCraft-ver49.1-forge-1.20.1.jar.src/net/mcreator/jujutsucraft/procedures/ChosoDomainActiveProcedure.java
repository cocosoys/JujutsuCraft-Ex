package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class ChosoDomainActiveProcedure {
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
    //   22: aload_0
    //   23: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   26: getfield DomainExpansionRadius : D
    //   29: ldc2_w 2.0
    //   32: dmul
    //   33: dstore #6
    //   35: aload_1
    //   36: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   39: ldc 'Failed'
    //   41: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   44: ifne -> 581
    //   47: aload_1
    //   48: instanceof net/minecraft/world/entity/LivingEntity
    //   51: ifeq -> 97
    //   54: aload_1
    //   55: checkcast net/minecraft/world/entity/LivingEntity
    //   58: astore #14
    //   60: aload #14
    //   62: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   65: invokevirtual get : ()Ljava/lang/Object;
    //   68: checkcast net/minecraft/world/effect/MobEffect
    //   71: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   74: ifeq -> 97
    //   77: aload #14
    //   79: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   82: invokevirtual get : ()Ljava/lang/Object;
    //   85: checkcast net/minecraft/world/effect/MobEffect
    //   88: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   91: invokevirtual m_19557_ : ()I
    //   94: goto -> 98
    //   97: iconst_0
    //   98: bipush #45
    //   100: irem
    //   101: bipush #20
    //   103: if_icmpne -> 581
    //   106: aload_1
    //   107: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   110: ldc 'skill'
    //   112: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   115: dstore_2
    //   116: aload_1
    //   117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   120: ldc 'skill'
    //   122: ldc2_w 1016.0
    //   125: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   128: aload_1
    //   129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   132: ldc 'friend_num'
    //   134: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   137: dconst_0
    //   138: dcmpl
    //   139: ifne -> 154
    //   142: aload_1
    //   143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   146: ldc 'friend_num'
    //   148: invokestatic random : ()D
    //   151: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   154: iconst_0
    //   155: istore #15
    //   157: iload #15
    //   159: iconst_4
    //   160: if_icmpge -> 571
    //   163: invokestatic random : ()D
    //   166: ldc2_w 0.5
    //   169: dcmpg
    //   170: ifge -> 565
    //   173: invokestatic random : ()D
    //   176: ldc2_w 360.0
    //   179: dmul
    //   180: invokestatic toRadians : (D)D
    //   183: dstore #4
    //   185: aload_1
    //   186: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   189: ldc 'x_pos_doma'
    //   191: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   194: dload #4
    //   196: invokestatic sin : (D)D
    //   199: dload #6
    //   201: ldc2_w 2.0
    //   204: ddiv
    //   205: ldc2_w 4.0
    //   208: dsub
    //   209: dmul
    //   210: dadd
    //   211: invokestatic random : ()D
    //   214: ldc2_w 0.5
    //   217: dmul
    //   218: dadd
    //   219: dstore #8
    //   221: aload_1
    //   222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   225: ldc 'y_pos_doma'
    //   227: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   230: invokestatic random : ()D
    //   233: ldc2_w 0.5
    //   236: dmul
    //   237: dadd
    //   238: dstore #10
    //   240: aload_1
    //   241: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   244: ldc 'z_pos_doma'
    //   246: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   249: dload #4
    //   251: invokestatic cos : (D)D
    //   254: dload #6
    //   256: ldc2_w 2.0
    //   259: ddiv
    //   260: ldc2_w 4.0
    //   263: dsub
    //   264: dmul
    //   265: dadd
    //   266: invokestatic random : ()D
    //   269: ldc2_w 0.5
    //   272: dmul
    //   273: dadd
    //   274: dstore #12
    //   276: aload_0
    //   277: instanceof net/minecraft/server/level/ServerLevel
    //   280: ifeq -> 565
    //   283: aload_0
    //   284: checkcast net/minecraft/server/level/ServerLevel
    //   287: astore #16
    //   289: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_WATER : Lnet/minecraftforge/registries/RegistryObject;
    //   292: invokevirtual get : ()Ljava/lang/Object;
    //   295: checkcast net/minecraft/world/entity/EntityType
    //   298: aload #16
    //   300: aconst_null
    //   301: aconst_null
    //   302: dload #8
    //   304: dload #10
    //   306: dload #12
    //   308: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   311: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   314: iconst_0
    //   315: iconst_0
    //   316: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   319: astore #17
    //   321: aload #17
    //   323: ifnull -> 565
    //   326: aload #17
    //   328: aload_0
    //   329: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   334: invokeinterface m_188501_ : ()F
    //   339: ldc 360.0
    //   341: fmul
    //   342: invokevirtual m_146922_ : (F)V
    //   345: aload_1
    //   346: aload #17
    //   348: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   351: aload #17
    //   353: astore #18
    //   355: aload #18
    //   357: aload_1
    //   358: invokevirtual m_146908_ : ()F
    //   361: invokevirtual m_146922_ : (F)V
    //   364: aload #18
    //   366: aload_1
    //   367: invokevirtual m_146909_ : ()F
    //   370: invokevirtual m_146926_ : (F)V
    //   373: aload #18
    //   375: aload #18
    //   377: invokevirtual m_146908_ : ()F
    //   380: invokevirtual m_5618_ : (F)V
    //   383: aload #18
    //   385: aload #18
    //   387: invokevirtual m_146908_ : ()F
    //   390: invokevirtual m_5616_ : (F)V
    //   393: aload #18
    //   395: aload #18
    //   397: invokevirtual m_146908_ : ()F
    //   400: putfield f_19859_ : F
    //   403: aload #18
    //   405: aload #18
    //   407: invokevirtual m_146909_ : ()F
    //   410: putfield f_19860_ : F
    //   413: aload #18
    //   415: instanceof net/minecraft/world/entity/LivingEntity
    //   418: ifeq -> 448
    //   421: aload #18
    //   423: checkcast net/minecraft/world/entity/LivingEntity
    //   426: astore #19
    //   428: aload #19
    //   430: aload #19
    //   432: invokevirtual m_146908_ : ()F
    //   435: putfield f_20884_ : F
    //   438: aload #19
    //   440: aload #19
    //   442: invokevirtual m_146908_ : ()F
    //   445: putfield f_20886_ : F
    //   448: aload #17
    //   450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   453: ldc 'death_painting'
    //   455: aload_1
    //   456: instanceof net/minecraft/world/entity/player/Player
    //   459: ifeq -> 532
    //   462: aload_1
    //   463: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   466: aconst_null
    //   467: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   470: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   473: dup
    //   474: invokespecial <init> : ()V
    //   477: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   480: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   483: getfield PlayerCurseTechnique : D
    //   486: ldc2_w 10.0
    //   489: dcmpl
    //   490: ifeq -> 524
    //   493: aload_1
    //   494: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   497: aconst_null
    //   498: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   501: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   504: dup
    //   505: invokespecial <init> : ()V
    //   508: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   511: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   514: getfield PlayerCurseTechnique2 : D
    //   517: ldc2_w 10.0
    //   520: dcmpl
    //   521: ifne -> 528
    //   524: iconst_1
    //   525: goto -> 554
    //   528: iconst_0
    //   529: goto -> 554
    //   532: aload_1
    //   533: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   536: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   539: new net/minecraft/resources/ResourceLocation
    //   542: dup
    //   543: ldc 'jujutsucraft:death_painting'
    //   545: invokespecial <init> : (Ljava/lang/String;)V
    //   548: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   551: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   554: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   557: aload #16
    //   559: aload #17
    //   561: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   564: pop
    //   565: iinc #15, 1
    //   568: goto -> 157
    //   571: aload_1
    //   572: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   575: ldc 'skill'
    //   577: dload_2
    //   578: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   581: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 4
    //   #22	-> 5
    //   #23	-> 7
    //   #24	-> 10
    //   #25	-> 13
    //   #26	-> 16
    //   #27	-> 19
    //   #28	-> 22
    //   #29	-> 35
    //   #30	-> 47
    //   #31	-> 106
    //   #32	-> 116
    //   #33	-> 128
    //   #34	-> 142
    //   #36	-> 154
    //   #37	-> 163
    //   #38	-> 173
    //   #39	-> 185
    //   #40	-> 221
    //   #41	-> 240
    //   #42	-> 276
    //   #43	-> 289
    //   #44	-> 321
    //   #45	-> 326
    //   #46	-> 345
    //   #48	-> 351
    //   #49	-> 355
    //   #50	-> 364
    //   #51	-> 373
    //   #52	-> 383
    //   #53	-> 393
    //   #54	-> 403
    //   #55	-> 413
    //   #56	-> 428
    //   #57	-> 438
    //   #60	-> 448
    //   #61	-> 455
    //   #63	-> 462
    //   #62	-> 467
    //   #63	-> 498
    //   #64	-> 532
    //   #60	-> 554
    //   #65	-> 557
    //   #36	-> 565
    //   #70	-> 571
    //   #73	-> 581
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   60	37	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   428	20	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   355	93	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   321	244	17	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   289	276	16	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   157	414	15	index0	I
    //   0	582	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	582	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	575	2	old_skill	D
    //   10	572	4	num1	D
    //   13	569	6	range	D
    //   16	566	8	x_pos	D
    //   19	563	10	y_pos	D
    //   22	560	12	z_pos	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ChosoDomainActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */