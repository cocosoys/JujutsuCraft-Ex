package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class KurourushiDomainExpansionActiveProcedure {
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
    //   25: aload_0
    //   26: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   29: getfield DomainExpansionRadius : D
    //   32: ldc2_w 2.0
    //   35: dmul
    //   36: dstore #6
    //   38: aload_1
    //   39: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   42: ldc 'Failed'
    //   44: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   47: ifne -> 593
    //   50: aload_1
    //   51: instanceof net/minecraft/world/entity/LivingEntity
    //   54: ifeq -> 100
    //   57: aload_1
    //   58: checkcast net/minecraft/world/entity/LivingEntity
    //   61: astore #16
    //   63: aload #16
    //   65: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   68: invokevirtual get : ()Ljava/lang/Object;
    //   71: checkcast net/minecraft/world/effect/MobEffect
    //   74: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   77: ifeq -> 100
    //   80: aload #16
    //   82: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   85: invokevirtual get : ()Ljava/lang/Object;
    //   88: checkcast net/minecraft/world/effect/MobEffect
    //   91: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   94: invokevirtual m_19557_ : ()I
    //   97: goto -> 101
    //   100: iconst_0
    //   101: bipush #45
    //   103: irem
    //   104: bipush #20
    //   106: if_icmpne -> 593
    //   109: aload_1
    //   110: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   113: ldc 'skill'
    //   115: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   118: dstore_2
    //   119: aload_1
    //   120: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   123: ldc 'COOLDOWN_TICKS'
    //   125: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   128: dstore #8
    //   130: aload_1
    //   131: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   134: ldc 'skill'
    //   136: ldc2_w 2306.0
    //   139: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   142: aload_1
    //   143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   146: ldc 'COOLDOWN_TICKS'
    //   148: ldc2_w 100.0
    //   151: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   154: iconst_0
    //   155: istore #17
    //   157: iload #17
    //   159: iconst_4
    //   160: if_icmpge -> 572
    //   163: invokestatic random : ()D
    //   166: ldc2_w 0.5
    //   169: dcmpg
    //   170: ifge -> 566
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
    //   219: dstore #10
    //   221: aload_1
    //   222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   225: ldc 'y_pos_doma'
    //   227: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   230: invokestatic random : ()D
    //   233: ldc2_w 0.5
    //   236: dmul
    //   237: dadd
    //   238: dstore #12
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
    //   274: dstore #14
    //   276: aload_0
    //   277: instanceof net/minecraft/server/level/ServerLevel
    //   280: ifeq -> 566
    //   283: aload_0
    //   284: checkcast net/minecraft/server/level/ServerLevel
    //   287: astore #18
    //   289: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.COCKROACHES : Lnet/minecraftforge/registries/RegistryObject;
    //   292: invokevirtual get : ()Ljava/lang/Object;
    //   295: checkcast net/minecraft/world/entity/EntityType
    //   298: aload #18
    //   300: aconst_null
    //   301: aconst_null
    //   302: dload #10
    //   304: dload #12
    //   306: dload #14
    //   308: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   311: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   314: iconst_0
    //   315: iconst_0
    //   316: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   319: astore #19
    //   321: aload #19
    //   323: ifnull -> 566
    //   326: aload #19
    //   328: aload_0
    //   329: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   334: invokeinterface m_188501_ : ()F
    //   339: ldc 360.0
    //   341: fmul
    //   342: invokevirtual m_146922_ : (F)V
    //   345: aload_1
    //   346: aload #19
    //   348: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   351: aload #19
    //   353: astore #20
    //   355: aload #20
    //   357: dload #4
    //   359: invokestatic toDegrees : (D)D
    //   362: ldc2_w 90.0
    //   365: dsub
    //   366: d2f
    //   367: invokevirtual m_146922_ : (F)V
    //   370: aload #20
    //   372: fconst_0
    //   373: invokevirtual m_146926_ : (F)V
    //   376: aload #20
    //   378: aload #20
    //   380: invokevirtual m_146908_ : ()F
    //   383: invokevirtual m_5618_ : (F)V
    //   386: aload #20
    //   388: aload #20
    //   390: invokevirtual m_146908_ : ()F
    //   393: invokevirtual m_5616_ : (F)V
    //   396: aload #20
    //   398: aload #20
    //   400: invokevirtual m_146908_ : ()F
    //   403: putfield f_19859_ : F
    //   406: aload #20
    //   408: aload #20
    //   410: invokevirtual m_146909_ : ()F
    //   413: putfield f_19860_ : F
    //   416: aload #20
    //   418: instanceof net/minecraft/world/entity/LivingEntity
    //   421: ifeq -> 451
    //   424: aload #20
    //   426: checkcast net/minecraft/world/entity/LivingEntity
    //   429: astore #21
    //   431: aload #21
    //   433: aload #21
    //   435: invokevirtual m_146908_ : ()F
    //   438: putfield f_20884_ : F
    //   441: aload #21
    //   443: aload #21
    //   445: invokevirtual m_146908_ : ()F
    //   448: putfield f_20886_ : F
    //   451: aload #19
    //   453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   456: ldc 'domain_entity'
    //   458: iconst_1
    //   459: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   462: aload #19
    //   464: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   467: new net/minecraft/world/phys/Vec3
    //   470: dup
    //   471: aload_1
    //   472: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   475: ldc 'x_pos_doma'
    //   477: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   480: aload_1
    //   481: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   484: ldc 'y_pos_doma'
    //   486: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   489: aload_1
    //   490: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   493: ldc 'z_pos_doma'
    //   495: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   498: invokespecial <init> : (DDD)V
    //   501: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   504: aload #19
    //   506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   509: ldc 'x_power'
    //   511: aload #19
    //   513: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   516: getfield f_82479_ : D
    //   519: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   522: aload #19
    //   524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   527: ldc 'y_power'
    //   529: aload #19
    //   531: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   534: getfield f_82480_ : D
    //   537: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   540: aload #19
    //   542: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   545: ldc 'z_power'
    //   547: aload #19
    //   549: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   552: getfield f_82481_ : D
    //   555: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   558: aload #18
    //   560: aload #19
    //   562: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   565: pop
    //   566: iinc #17, 1
    //   569: goto -> 157
    //   572: aload_1
    //   573: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   576: ldc 'skill'
    //   578: dload_2
    //   579: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   582: aload_1
    //   583: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   586: ldc 'COOLDOWN_TICKS'
    //   588: dload #8
    //   590: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   593: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 4
    //   #20	-> 5
    //   #21	-> 7
    //   #22	-> 10
    //   #23	-> 13
    //   #24	-> 16
    //   #25	-> 19
    //   #26	-> 22
    //   #27	-> 25
    //   #28	-> 38
    //   #29	-> 50
    //   #30	-> 109
    //   #31	-> 119
    //   #32	-> 130
    //   #33	-> 142
    //   #34	-> 154
    //   #35	-> 163
    //   #36	-> 173
    //   #37	-> 185
    //   #38	-> 221
    //   #39	-> 240
    //   #40	-> 276
    //   #41	-> 289
    //   #42	-> 321
    //   #43	-> 326
    //   #44	-> 345
    //   #46	-> 351
    //   #47	-> 355
    //   #48	-> 370
    //   #49	-> 376
    //   #50	-> 386
    //   #51	-> 396
    //   #52	-> 406
    //   #53	-> 416
    //   #54	-> 431
    //   #55	-> 441
    //   #58	-> 451
    //   #59	-> 462
    //   #60	-> 472
    //   #59	-> 501
    //   #61	-> 504
    //   #62	-> 522
    //   #63	-> 540
    //   #64	-> 558
    //   #34	-> 566
    //   #69	-> 572
    //   #70	-> 582
    //   #73	-> 593
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   63	37	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   431	20	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   355	96	20	_ent	Lnet/minecraft/world/entity/Entity;
    //   321	245	19	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   289	277	18	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   157	415	17	index0	I
    //   0	594	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	594	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	587	2	old_skill	D
    //   10	584	4	num1	D
    //   13	581	6	range	D
    //   16	578	8	old_cooldown	D
    //   19	575	10	x_pos	D
    //   22	572	12	y_pos	D
    //   25	569	14	z_pos	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KurourushiDomainExpansionActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */