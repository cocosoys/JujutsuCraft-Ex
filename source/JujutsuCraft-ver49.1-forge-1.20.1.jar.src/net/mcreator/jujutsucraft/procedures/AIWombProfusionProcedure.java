package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIWombProfusionProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: dconst_0
    //   19: dstore #15
    //   21: dconst_0
    //   22: dstore #17
    //   24: dconst_0
    //   25: dstore #19
    //   27: aconst_null
    //   28: astore #21
    //   30: aload #7
    //   32: new net/minecraft/world/phys/Vec3
    //   35: dup
    //   36: dconst_0
    //   37: aload #7
    //   39: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   42: invokevirtual m_7098_ : ()D
    //   45: dconst_0
    //   46: invokestatic min : (DD)D
    //   49: dconst_0
    //   50: invokespecial <init> : (DDD)V
    //   53: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   56: aload_0
    //   57: instanceof net/minecraft/server/level/ServerLevel
    //   60: ifeq -> 92
    //   63: aload_0
    //   64: checkcast net/minecraft/server/level/ServerLevel
    //   67: astore #22
    //   69: aload #22
    //   71: getstatic net/minecraft/core/particles/ParticleTypes.f_123746_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   74: dload_1
    //   75: dload_3
    //   76: dload #5
    //   78: bipush #10
    //   80: ldc2_w 3.0
    //   83: dconst_0
    //   84: ldc2_w 3.0
    //   87: dconst_1
    //   88: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   91: pop
    //   92: aload_0
    //   93: instanceof net/minecraft/server/level/ServerLevel
    //   96: ifeq -> 130
    //   99: aload_0
    //   100: checkcast net/minecraft/server/level/ServerLevel
    //   103: astore #22
    //   105: aload #22
    //   107: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   110: dload_1
    //   111: dload_3
    //   112: dload #5
    //   114: bipush #10
    //   116: ldc2_w 3.0
    //   119: dconst_0
    //   120: ldc2_w 3.0
    //   123: ldc2_w 0.05
    //   126: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   129: pop
    //   130: invokestatic random : ()D
    //   133: ldc2_w 0.2
    //   136: dcmpg
    //   137: ifge -> 241
    //   140: aload_0
    //   141: instanceof net/minecraft/world/level/Level
    //   144: ifeq -> 241
    //   147: aload_0
    //   148: checkcast net/minecraft/world/level/Level
    //   151: astore #22
    //   153: aload #22
    //   155: invokevirtual m_5776_ : ()Z
    //   158: ifne -> 204
    //   161: aload #22
    //   163: aconst_null
    //   164: dload_1
    //   165: dload_3
    //   166: dload #5
    //   168: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   171: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   174: new net/minecraft/resources/ResourceLocation
    //   177: dup
    //   178: ldc 'ambient.cave'
    //   180: invokespecial <init> : (Ljava/lang/String;)V
    //   183: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   188: checkcast net/minecraft/sounds/SoundEvent
    //   191: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   194: ldc 3.0
    //   196: ldc 0.5
    //   198: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   201: goto -> 241
    //   204: aload #22
    //   206: dload_1
    //   207: dload_3
    //   208: dload #5
    //   210: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   213: new net/minecraft/resources/ResourceLocation
    //   216: dup
    //   217: ldc 'ambient.cave'
    //   219: invokespecial <init> : (Ljava/lang/String;)V
    //   222: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   227: checkcast net/minecraft/sounds/SoundEvent
    //   230: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   233: ldc 3.0
    //   235: ldc 0.5
    //   237: iconst_0
    //   238: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   241: iconst_0
    //   242: istore #8
    //   244: aload #7
    //   246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   249: ldc 'NameRanged_ranged'
    //   251: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   254: dconst_0
    //   255: dcmpl
    //   256: ifeq -> 689
    //   259: aload_0
    //   260: aload #7
    //   262: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   265: ifeq -> 689
    //   268: aload_0
    //   269: aload #7
    //   271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   274: ldc 'OWNER_UUID'
    //   276: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   279: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   282: astore #21
    //   284: aload #7
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: ldc 'NameRanged_ranged'
    //   291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   294: aload #21
    //   296: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   299: ldc 'NameRanged'
    //   301: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   304: dcmpl
    //   305: ifne -> 689
    //   308: iconst_1
    //   309: istore #8
    //   311: aload #21
    //   313: instanceof net/minecraft/world/entity/LivingEntity
    //   316: ifeq -> 343
    //   319: aload #21
    //   321: checkcast net/minecraft/world/entity/LivingEntity
    //   324: astore #22
    //   326: aload #22
    //   328: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   331: invokevirtual get : ()Ljava/lang/Object;
    //   334: checkcast net/minecraft/world/effect/MobEffect
    //   337: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   340: ifne -> 369
    //   343: aload #21
    //   345: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   348: ldc 'select'
    //   350: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   353: dconst_0
    //   354: dcmpl
    //   355: ifne -> 369
    //   358: aload #7
    //   360: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   363: ldc 'flag'
    //   365: iconst_1
    //   366: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   369: aload #21
    //   371: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   374: ldc 'brokenBrain'
    //   376: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   379: dconst_1
    //   380: dcmpl
    //   381: iflt -> 689
    //   384: aload #21
    //   386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   389: ldc 'cnt1'
    //   391: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   394: ldc2_w 45.0
    //   397: dcmpl
    //   398: iflt -> 689
    //   401: aload_0
    //   402: instanceof net/minecraft/server/level/ServerLevel
    //   405: ifeq -> 435
    //   408: aload_0
    //   409: checkcast net/minecraft/server/level/ServerLevel
    //   412: astore #22
    //   414: aload #22
    //   416: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   419: dload_1
    //   420: dload_3
    //   421: dload #5
    //   423: bipush #100
    //   425: dconst_1
    //   426: dconst_1
    //   427: dconst_1
    //   428: ldc2_w 0.5
    //   431: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   434: pop
    //   435: aload_0
    //   436: instanceof net/minecraft/server/level/ServerLevel
    //   439: ifeq -> 469
    //   442: aload_0
    //   443: checkcast net/minecraft/server/level/ServerLevel
    //   446: astore #22
    //   448: aload #22
    //   450: getstatic net/minecraft/core/particles/ParticleTypes.f_123755_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   453: dload_1
    //   454: dload_3
    //   455: dload #5
    //   457: bipush #100
    //   459: dconst_1
    //   460: dconst_1
    //   461: dconst_1
    //   462: ldc2_w 0.5
    //   465: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   468: pop
    //   469: aload #7
    //   471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   474: ldc 'flag_a'
    //   476: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   479: ifne -> 689
    //   482: aload #7
    //   484: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   487: ldc 'flag_a'
    //   489: iconst_1
    //   490: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   493: aload_0
    //   494: instanceof net/minecraft/world/level/Level
    //   497: ifeq -> 590
    //   500: aload_0
    //   501: checkcast net/minecraft/world/level/Level
    //   504: astore #22
    //   506: aload #22
    //   508: invokevirtual m_5776_ : ()Z
    //   511: ifne -> 555
    //   514: aload #22
    //   516: aconst_null
    //   517: dload_1
    //   518: dload_3
    //   519: dload #5
    //   521: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   524: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   527: new net/minecraft/resources/ResourceLocation
    //   530: dup
    //   531: ldc 'jujutsucraft:stone_crash'
    //   533: invokespecial <init> : (Ljava/lang/String;)V
    //   536: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   541: checkcast net/minecraft/sounds/SoundEvent
    //   544: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   547: fconst_2
    //   548: fconst_1
    //   549: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   552: goto -> 590
    //   555: aload #22
    //   557: dload_1
    //   558: dload_3
    //   559: dload #5
    //   561: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   564: new net/minecraft/resources/ResourceLocation
    //   567: dup
    //   568: ldc 'jujutsucraft:stone_crash'
    //   570: invokespecial <init> : (Ljava/lang/String;)V
    //   573: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   578: checkcast net/minecraft/sounds/SoundEvent
    //   581: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   584: fconst_2
    //   585: fconst_1
    //   586: iconst_0
    //   587: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   590: aload_0
    //   591: instanceof net/minecraft/world/level/Level
    //   594: ifeq -> 689
    //   597: aload_0
    //   598: checkcast net/minecraft/world/level/Level
    //   601: astore #22
    //   603: aload #22
    //   605: invokevirtual m_5776_ : ()Z
    //   608: ifne -> 653
    //   611: aload #22
    //   613: aconst_null
    //   614: dload_1
    //   615: dload_3
    //   616: dload #5
    //   618: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   621: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   624: new net/minecraft/resources/ResourceLocation
    //   627: dup
    //   628: ldc 'block.end_gateway.spawn'
    //   630: invokespecial <init> : (Ljava/lang/String;)V
    //   633: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   638: checkcast net/minecraft/sounds/SoundEvent
    //   641: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   644: fconst_2
    //   645: ldc 0.8
    //   647: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   650: goto -> 689
    //   653: aload #22
    //   655: dload_1
    //   656: dload_3
    //   657: dload #5
    //   659: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   662: new net/minecraft/resources/ResourceLocation
    //   665: dup
    //   666: ldc 'block.end_gateway.spawn'
    //   668: invokespecial <init> : (Ljava/lang/String;)V
    //   671: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   676: checkcast net/minecraft/sounds/SoundEvent
    //   679: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   682: fconst_2
    //   683: ldc 0.8
    //   685: iconst_0
    //   686: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   689: iload #8
    //   691: ifne -> 705
    //   694: aload #7
    //   696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   699: ldc 'flag'
    //   701: iconst_1
    //   702: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   705: aload #7
    //   707: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   710: ldc 'flag'
    //   712: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   715: ifeq -> 734
    //   718: aload #7
    //   720: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   723: invokevirtual m_5776_ : ()Z
    //   726: ifne -> 734
    //   729: aload #7
    //   731: invokevirtual m_146870_ : ()V
    //   734: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 5
    //   #22	-> 6
    //   #23	-> 9
    //   #24	-> 12
    //   #25	-> 15
    //   #26	-> 18
    //   #27	-> 21
    //   #28	-> 24
    //   #29	-> 27
    //   #30	-> 30
    //   #31	-> 56
    //   #32	-> 69
    //   #33	-> 92
    //   #34	-> 105
    //   #35	-> 130
    //   #36	-> 140
    //   #37	-> 153
    //   #38	-> 161
    //   #40	-> 204
    //   #44	-> 241
    //   #45	-> 244
    //   #46	-> 259
    //   #47	-> 268
    //   #48	-> 284
    //   #49	-> 308
    //   #50	-> 311
    //   #51	-> 358
    //   #53	-> 369
    //   #54	-> 384
    //   #55	-> 401
    //   #56	-> 414
    //   #57	-> 435
    //   #58	-> 448
    //   #59	-> 469
    //   #60	-> 482
    //   #61	-> 493
    //   #62	-> 506
    //   #63	-> 514
    //   #65	-> 555
    //   #68	-> 590
    //   #69	-> 603
    //   #70	-> 611
    //   #72	-> 653
    //   #81	-> 689
    //   #82	-> 694
    //   #84	-> 705
    //   #85	-> 718
    //   #86	-> 729
    //   #88	-> 734
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   69	23	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   105	25	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   153	88	22	_level	Lnet/minecraft/world/level/Level;
    //   326	17	22	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   414	21	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   448	21	22	_level	Lnet/minecraft/server/level/ServerLevel;
    //   506	84	22	_level	Lnet/minecraft/world/level/Level;
    //   603	86	22	_level	Lnet/minecraft/world/level/Level;
    //   0	735	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	735	1	x	D
    //   0	735	3	y	D
    //   0	735	5	z	D
    //   0	735	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	726	8	flag	Z
    //   12	723	9	x_pos	D
    //   15	720	11	y_pos	D
    //   18	717	13	z_pos	D
    //   21	714	15	yaw	D
    //   24	711	17	pitch	D
    //   27	708	19	dis	D
    //   30	705	21	entity_a	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIWombProfusionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */