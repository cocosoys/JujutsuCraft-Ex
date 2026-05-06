package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class UraumeDomainActiveProcedure {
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
    //   36: dstore #4
    //   38: aload_1
    //   39: instanceof net/minecraft/world/entity/LivingEntity
    //   42: ifeq -> 89
    //   45: aload_1
    //   46: checkcast net/minecraft/world/entity/LivingEntity
    //   49: astore #16
    //   51: aload #16
    //   53: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   56: invokevirtual get : ()Ljava/lang/Object;
    //   59: checkcast net/minecraft/world/effect/MobEffect
    //   62: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   65: ifeq -> 89
    //   68: aload #16
    //   70: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   73: invokevirtual get : ()Ljava/lang/Object;
    //   76: checkcast net/minecraft/world/effect/MobEffect
    //   79: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   82: invokevirtual m_19557_ : ()I
    //   85: i2d
    //   86: goto -> 90
    //   89: dconst_0
    //   90: dstore #10
    //   92: aload_1
    //   93: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   96: ldc 'skill'
    //   98: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   101: dstore_2
    //   102: aload_1
    //   103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   106: ldc 'COOLDOWN_TICKS'
    //   108: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   111: dstore #6
    //   113: aload_1
    //   114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   117: ldc 'x_pos_doma'
    //   119: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   122: dstore #8
    //   124: aload_1
    //   125: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   128: ldc 'y_pos_doma'
    //   130: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   133: dstore #12
    //   135: aload_1
    //   136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   139: ldc 'z_pos_doma'
    //   141: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   144: dstore #14
    //   146: aload_1
    //   147: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   150: ldc 'Failed'
    //   152: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   155: ifne -> 263
    //   158: aload_0
    //   159: instanceof net/minecraft/server/level/ServerLevel
    //   162: ifeq -> 214
    //   165: aload_0
    //   166: checkcast net/minecraft/server/level/ServerLevel
    //   169: astore #16
    //   171: aload #16
    //   173: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_ICE : Lnet/minecraftforge/registries/RegistryObject;
    //   176: invokevirtual get : ()Ljava/lang/Object;
    //   179: checkcast net/minecraft/core/particles/SimpleParticleType
    //   182: dload #8
    //   184: dload #12
    //   186: dconst_0
    //   187: dadd
    //   188: dload #14
    //   190: bipush #20
    //   192: dload #4
    //   194: ldc2_w 0.175
    //   197: dmul
    //   198: ldc2_w 0.1
    //   201: dload #4
    //   203: ldc2_w 0.175
    //   206: dmul
    //   207: ldc2_w 0.05
    //   210: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   213: pop
    //   214: aload_0
    //   215: instanceof net/minecraft/server/level/ServerLevel
    //   218: ifeq -> 263
    //   221: aload_0
    //   222: checkcast net/minecraft/server/level/ServerLevel
    //   225: astore #16
    //   227: aload #16
    //   229: getstatic net/minecraft/core/particles/ParticleTypes.f_123815_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   232: dload #8
    //   234: dload #12
    //   236: dconst_0
    //   237: dadd
    //   238: dload #14
    //   240: iconst_3
    //   241: dload #4
    //   243: ldc2_w 0.175
    //   246: dmul
    //   247: ldc2_w 0.1
    //   250: dload #4
    //   252: ldc2_w 0.175
    //   255: dmul
    //   256: ldc2_w 0.05
    //   259: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   262: pop
    //   263: aload_0
    //   264: instanceof net/minecraft/server/level/ServerLevel
    //   267: ifeq -> 327
    //   270: aload_0
    //   271: checkcast net/minecraft/server/level/ServerLevel
    //   274: astore #16
    //   276: aload #16
    //   278: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_ICE : Lnet/minecraftforge/registries/RegistryObject;
    //   281: invokevirtual get : ()Ljava/lang/Object;
    //   284: checkcast net/minecraft/core/particles/SimpleParticleType
    //   287: dload #8
    //   289: dload #12
    //   291: dload #4
    //   293: ldc2_w 2.0
    //   296: ddiv
    //   297: ldc2_w 0.7
    //   300: dmul
    //   301: dadd
    //   302: dload #14
    //   304: iconst_5
    //   305: dload #4
    //   307: ldc2_w 0.125
    //   310: dmul
    //   311: ldc2_w 0.1
    //   314: dload #4
    //   316: ldc2_w 0.125
    //   319: dmul
    //   320: ldc2_w 0.05
    //   323: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   326: pop
    //   327: dload #10
    //   329: ldc2_w 40.0
    //   332: drem
    //   333: dconst_0
    //   334: dcmpl
    //   335: ifeq -> 350
    //   338: aload_1
    //   339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   342: ldc 'StartDomainAttack'
    //   344: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   347: ifeq -> 491
    //   350: aload_1
    //   351: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   354: ldc 'StartDomainAttack'
    //   356: iconst_0
    //   357: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   360: aload_1
    //   361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   364: ldc 'COOLDOWN_TICKS'
    //   366: ldc2_w 25.0
    //   369: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   372: aload_1
    //   373: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   376: ldc 'skill'
    //   378: ldc2_w 2405.0
    //   381: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   384: aload_1
    //   385: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   388: ldc 'Damage'
    //   390: ldc2_w 5.0
    //   393: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   396: aload_1
    //   397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   400: ldc 'effect'
    //   402: ldc2_w 14.0
    //   405: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   408: aload_1
    //   409: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   412: ldc 'Range'
    //   414: dload #4
    //   416: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   419: aload_1
    //   420: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   423: ldc 'knockback'
    //   425: dconst_0
    //   426: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   429: aload_1
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'swing'
    //   435: iconst_0
    //   436: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   439: aload_1
    //   440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   443: ldc 'attack'
    //   445: iconst_0
    //   446: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   449: aload_1
    //   450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   453: ldc 'DomainAttack'
    //   455: iconst_1
    //   456: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   459: aload_0
    //   460: aload_1
    //   461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   464: ldc 'x_pos_doma'
    //   466: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   469: aload_1
    //   470: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   473: ldc 'y_pos_doma'
    //   475: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   478: aload_1
    //   479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   482: ldc 'z_pos_doma'
    //   484: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   487: aload_1
    //   488: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   491: aload_1
    //   492: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   495: ldc 'skill'
    //   497: dload_2
    //   498: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   501: aload_1
    //   502: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   505: ldc 'COOLDOWN_TICKS'
    //   507: dload #6
    //   509: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   512: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 4
    //   #18	-> 5
    //   #19	-> 7
    //   #20	-> 10
    //   #21	-> 13
    //   #22	-> 16
    //   #23	-> 19
    //   #24	-> 22
    //   #25	-> 25
    //   #26	-> 38
    //   #27	-> 92
    //   #28	-> 102
    //   #29	-> 113
    //   #30	-> 124
    //   #31	-> 135
    //   #32	-> 146
    //   #33	-> 158
    //   #34	-> 171
    //   #35	-> 214
    //   #36	-> 227
    //   #38	-> 263
    //   #39	-> 276
    //   #40	-> 327
    //   #41	-> 350
    //   #42	-> 360
    //   #43	-> 372
    //   #44	-> 384
    //   #45	-> 396
    //   #46	-> 408
    //   #47	-> 419
    //   #48	-> 429
    //   #49	-> 439
    //   #50	-> 449
    //   #51	-> 459
    //   #53	-> 491
    //   #54	-> 501
    //   #55	-> 512
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   51	38	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   171	43	16	_level	Lnet/minecraft/server/level/ServerLevel;
    //   227	36	16	_level	Lnet/minecraft/server/level/ServerLevel;
    //   276	51	16	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	513	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	513	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	506	2	old_skill	D
    //   10	503	4	range	D
    //   13	500	6	old_cooldown	D
    //   16	497	8	x_pos	D
    //   19	494	10	tick	D
    //   22	491	12	y_pos	D
    //   25	488	14	z_pos	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\UraumeDomainActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */