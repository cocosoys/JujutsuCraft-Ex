package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class OgiDomainActiveProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: dconst_0
    //   19: dstore #16
    //   21: dconst_0
    //   22: dstore #18
    //   24: dconst_0
    //   25: dstore #20
    //   27: dconst_0
    //   28: dstore #22
    //   30: dconst_0
    //   31: dstore #24
    //   33: aload_0
    //   34: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   37: getfield DomainExpansionRadius : D
    //   40: ldc2_w 2.0
    //   43: dmul
    //   44: dstore #12
    //   46: aload #7
    //   48: instanceof net/minecraft/world/entity/LivingEntity
    //   51: ifeq -> 99
    //   54: aload #7
    //   56: checkcast net/minecraft/world/entity/LivingEntity
    //   59: astore #26
    //   61: aload #26
    //   63: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   66: invokevirtual get : ()Ljava/lang/Object;
    //   69: checkcast net/minecraft/world/effect/MobEffect
    //   72: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   75: ifeq -> 99
    //   78: aload #26
    //   80: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   83: invokevirtual get : ()Ljava/lang/Object;
    //   86: checkcast net/minecraft/world/effect/MobEffect
    //   89: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   92: invokevirtual m_19557_ : ()I
    //   95: i2d
    //   96: goto -> 100
    //   99: dconst_0
    //   100: dstore #20
    //   102: aload #7
    //   104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   107: ldc 'Failed'
    //   109: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   112: ifeq -> 166
    //   115: aload #7
    //   117: invokevirtual m_20096_ : ()Z
    //   120: ifeq -> 586
    //   123: aload_0
    //   124: instanceof net/minecraft/server/level/ServerLevel
    //   127: ifeq -> 163
    //   130: aload_0
    //   131: checkcast net/minecraft/server/level/ServerLevel
    //   134: astore #26
    //   136: aload #26
    //   138: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   141: invokevirtual get : ()Ljava/lang/Object;
    //   144: checkcast net/minecraft/core/particles/SimpleParticleType
    //   147: dload_1
    //   148: dload_3
    //   149: dload #5
    //   151: bipush #20
    //   153: dconst_1
    //   154: dconst_0
    //   155: dconst_1
    //   156: ldc2_w 0.05
    //   159: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   162: pop
    //   163: goto -> 586
    //   166: ldc2_w 90.0
    //   169: dload #20
    //   171: ldc2_w 4.0
    //   174: drem
    //   175: dmul
    //   176: invokestatic toRadians : (D)D
    //   179: dstore #14
    //   181: ldc2_w 4.0
    //   184: dload #20
    //   186: dmul
    //   187: dload #12
    //   189: ldc2_w 0.5
    //   192: dmul
    //   193: ldc2_w 5.0
    //   196: dsub
    //   197: drem
    //   198: dstore #8
    //   200: iconst_0
    //   201: istore #26
    //   203: iload #26
    //   205: iconst_5
    //   206: if_icmpge -> 370
    //   209: iconst_0
    //   210: istore #27
    //   212: iload #27
    //   214: bipush #72
    //   216: if_icmpge -> 358
    //   219: invokestatic random : ()D
    //   222: ldc2_w 0.9
    //   225: dcmpg
    //   226: ifge -> 232
    //   229: goto -> 352
    //   232: dload #14
    //   234: ldc2_w 10.0
    //   237: invokestatic random : ()D
    //   240: dmul
    //   241: invokestatic toRadians : (D)D
    //   244: dadd
    //   245: dstore #14
    //   247: aload #7
    //   249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   252: ldc 'x_pos_doma'
    //   254: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   257: dload #14
    //   259: invokestatic cos : (D)D
    //   262: dload #8
    //   264: dmul
    //   265: dadd
    //   266: dstore #18
    //   268: aload #7
    //   270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   273: ldc 'y_pos_doma'
    //   275: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   278: ldc2_w 0.1
    //   281: dadd
    //   282: dstore #22
    //   284: aload #7
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: ldc 'z_pos_doma'
    //   291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   294: dload #14
    //   296: invokestatic sin : (D)D
    //   299: dload #8
    //   301: dmul
    //   302: dadd
    //   303: dstore #24
    //   305: aload_0
    //   306: instanceof net/minecraft/server/level/ServerLevel
    //   309: ifeq -> 352
    //   312: aload_0
    //   313: checkcast net/minecraft/server/level/ServerLevel
    //   316: astore #28
    //   318: aload #28
    //   320: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   323: invokevirtual get : ()Ljava/lang/Object;
    //   326: checkcast net/minecraft/core/particles/SimpleParticleType
    //   329: dload #18
    //   331: dload #22
    //   333: dload #24
    //   335: iconst_1
    //   336: ldc2_w 0.2
    //   339: ldc2_w 0.1
    //   342: ldc2_w 0.2
    //   345: ldc2_w 0.05
    //   348: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   351: pop
    //   352: iinc #27, 1
    //   355: goto -> 212
    //   358: dload #8
    //   360: dconst_1
    //   361: dadd
    //   362: dstore #8
    //   364: iinc #26, 1
    //   367: goto -> 203
    //   370: dload #20
    //   372: ldc2_w 20.0
    //   375: drem
    //   376: dconst_0
    //   377: dcmpl
    //   378: ifeq -> 394
    //   381: aload #7
    //   383: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   386: ldc 'StartDomainAttack'
    //   388: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   391: ifeq -> 586
    //   394: aload #7
    //   396: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   399: ldc 'StartDomainAttack'
    //   401: iconst_0
    //   402: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   405: aload #7
    //   407: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   410: ldc 'skill'
    //   412: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   415: dstore #10
    //   417: aload #7
    //   419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   422: ldc 'COOLDOWN_TICKS'
    //   424: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   427: dstore #16
    //   429: aload #7
    //   431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   434: ldc 'COOLDOWN_TICKS'
    //   436: ldc2_w 60.0
    //   439: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   442: aload #7
    //   444: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   447: ldc 'skill'
    //   449: ldc2_w 406.0
    //   452: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   455: aload #7
    //   457: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   460: ldc 'Damage'
    //   462: ldc2_w 9.0
    //   465: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   468: aload #7
    //   470: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   473: ldc 'Range'
    //   475: dload #12
    //   477: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   480: aload #7
    //   482: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   485: ldc 'effect'
    //   487: ldc2_w 6.0
    //   490: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   493: aload #7
    //   495: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   498: ldc 'swing'
    //   500: iconst_0
    //   501: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   504: aload #7
    //   506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   509: ldc 'attack'
    //   511: iconst_0
    //   512: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   515: aload #7
    //   517: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   520: ldc 'DomainAttack'
    //   522: iconst_1
    //   523: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   526: aload_0
    //   527: aload #7
    //   529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   532: ldc 'x_pos_doma'
    //   534: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   537: aload #7
    //   539: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   542: ldc 'y_pos_doma'
    //   544: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   547: aload #7
    //   549: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   552: ldc 'z_pos_doma'
    //   554: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   557: aload #7
    //   559: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   562: aload #7
    //   564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   567: ldc 'skill'
    //   569: dload #10
    //   571: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   574: aload #7
    //   576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   579: ldc 'COOLDOWN_TICKS'
    //   581: dload #16
    //   583: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   586: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #15	-> 0
    //   #16	-> 5
    //   #17	-> 6
    //   #18	-> 9
    //   #19	-> 12
    //   #20	-> 15
    //   #21	-> 18
    //   #22	-> 21
    //   #23	-> 24
    //   #24	-> 27
    //   #25	-> 30
    //   #26	-> 33
    //   #27	-> 46
    //   #28	-> 102
    //   #29	-> 115
    //   #30	-> 123
    //   #31	-> 136
    //   #34	-> 166
    //   #35	-> 181
    //   #36	-> 200
    //   #37	-> 209
    //   #38	-> 219
    //   #39	-> 229
    //   #41	-> 232
    //   #42	-> 247
    //   #43	-> 268
    //   #44	-> 284
    //   #45	-> 305
    //   #46	-> 318
    //   #37	-> 352
    //   #48	-> 358
    //   #36	-> 364
    //   #50	-> 370
    //   #51	-> 394
    //   #52	-> 405
    //   #53	-> 417
    //   #54	-> 429
    //   #55	-> 442
    //   #56	-> 455
    //   #57	-> 468
    //   #58	-> 480
    //   #59	-> 493
    //   #60	-> 504
    //   #61	-> 515
    //   #62	-> 526
    //   #63	-> 562
    //   #64	-> 574
    //   #67	-> 586
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   61	38	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   136	27	26	_level	Lnet/minecraft/server/level/ServerLevel;
    //   318	34	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   212	146	27	index1	I
    //   203	167	26	index0	I
    //   0	587	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	587	1	x	D
    //   0	587	3	y	D
    //   0	587	5	z	D
    //   0	587	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	578	8	distance	D
    //   12	575	10	old_skill	D
    //   15	572	12	range	D
    //   18	569	14	rad1	D
    //   21	566	16	old_cooldown	D
    //   24	563	18	x_pos	D
    //   27	560	20	tick	D
    //   30	557	22	y_pos	D
    //   33	554	24	z_pos	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OgiDomainActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */