package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueLiquidMetalProcedure {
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
    //   36: aconst_null
    //   37: astore #22
    //   39: aload_0
    //   40: aload_1
    //   41: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   44: ifeq -> 202
    //   47: aload_0
    //   48: aload_1
    //   49: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   52: ldc 'LIQUID_METAL_UUID'
    //   54: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   57: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   60: astore #22
    //   62: aload #22
    //   64: instanceof net/mcreator/jujutsucraft/entity/LiquidMetalEntity
    //   67: ifeq -> 777
    //   70: aload_1
    //   71: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   74: ldc 'NameRanged'
    //   76: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   79: aload #22
    //   81: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   84: ldc 'NameRanged_ranged'
    //   86: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   89: dcmpl
    //   90: ifne -> 777
    //   93: aload #22
    //   95: astore #23
    //   97: aload #23
    //   99: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   102: invokevirtual m_5776_ : ()Z
    //   105: ifne -> 199
    //   108: aload #23
    //   110: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   113: ifnull -> 199
    //   116: aload #23
    //   118: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   121: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   124: new net/minecraft/commands/CommandSourceStack
    //   127: dup
    //   128: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   131: aload #23
    //   133: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   136: aload #23
    //   138: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   141: aload #23
    //   143: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   146: instanceof net/minecraft/server/level/ServerLevel
    //   149: ifeq -> 163
    //   152: aload #23
    //   154: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   157: checkcast net/minecraft/server/level/ServerLevel
    //   160: goto -> 164
    //   163: aconst_null
    //   164: iconst_4
    //   165: aload #23
    //   167: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   170: invokeinterface getString : ()Ljava/lang/String;
    //   175: aload #23
    //   177: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   180: aload #23
    //   182: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   185: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   188: aload #23
    //   190: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   193: ldc 'kill @s'
    //   195: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   198: pop
    //   199: goto -> 777
    //   202: aload_1
    //   203: instanceof net/minecraft/world/entity/LivingEntity
    //   206: ifeq -> 224
    //   209: aload_1
    //   210: checkcast net/minecraft/world/entity/LivingEntity
    //   213: astore #23
    //   215: aload #23
    //   217: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   220: iconst_1
    //   221: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   224: aload_1
    //   225: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   228: new net/minecraft/world/level/ClipContext
    //   231: dup
    //   232: aload_1
    //   233: fconst_1
    //   234: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   237: aload_1
    //   238: fconst_1
    //   239: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   242: aload_1
    //   243: fconst_1
    //   244: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   247: ldc2_w 2.0
    //   250: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   253: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   256: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   259: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   262: aload_1
    //   263: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   266: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   269: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   272: invokevirtual m_123341_ : ()I
    //   275: i2d
    //   276: dstore #4
    //   278: aload_1
    //   279: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   282: new net/minecraft/world/level/ClipContext
    //   285: dup
    //   286: aload_1
    //   287: fconst_1
    //   288: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   291: aload_1
    //   292: fconst_1
    //   293: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   296: aload_1
    //   297: fconst_1
    //   298: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   301: ldc2_w 2.0
    //   304: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   307: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   310: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   313: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   316: aload_1
    //   317: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   320: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   323: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   326: invokevirtual m_123342_ : ()I
    //   329: i2d
    //   330: dstore #6
    //   332: aload_1
    //   333: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   336: new net/minecraft/world/level/ClipContext
    //   339: dup
    //   340: aload_1
    //   341: fconst_1
    //   342: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   345: aload_1
    //   346: fconst_1
    //   347: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   350: aload_1
    //   351: fconst_1
    //   352: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   355: ldc2_w 2.0
    //   358: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   361: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   364: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   367: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   370: aload_1
    //   371: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   374: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   377: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   380: invokevirtual m_123343_ : ()I
    //   383: i2d
    //   384: dstore #8
    //   386: aload_0
    //   387: instanceof net/minecraft/server/level/ServerLevel
    //   390: ifeq -> 777
    //   393: aload_0
    //   394: checkcast net/minecraft/server/level/ServerLevel
    //   397: astore #23
    //   399: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.LIQUID_METAL : Lnet/minecraftforge/registries/RegistryObject;
    //   402: invokevirtual get : ()Ljava/lang/Object;
    //   405: checkcast net/minecraft/world/entity/EntityType
    //   408: aload #23
    //   410: aconst_null
    //   411: aconst_null
    //   412: dload #4
    //   414: dload #6
    //   416: dload #8
    //   418: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   421: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   424: iconst_0
    //   425: iconst_0
    //   426: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   429: astore #24
    //   431: aload #24
    //   433: ifnull -> 777
    //   436: aload #24
    //   438: aload_0
    //   439: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   444: invokeinterface m_188501_ : ()F
    //   449: ldc 360.0
    //   451: fmul
    //   452: invokevirtual m_146922_ : (F)V
    //   455: aload_1
    //   456: aload #24
    //   458: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   461: aload #24
    //   463: astore #25
    //   465: aload #25
    //   467: aload_1
    //   468: invokevirtual m_146908_ : ()F
    //   471: invokevirtual m_146922_ : (F)V
    //   474: aload #25
    //   476: aload_1
    //   477: invokevirtual m_146909_ : ()F
    //   480: invokevirtual m_146926_ : (F)V
    //   483: aload #25
    //   485: aload #25
    //   487: invokevirtual m_146908_ : ()F
    //   490: invokevirtual m_5618_ : (F)V
    //   493: aload #25
    //   495: aload #25
    //   497: invokevirtual m_146908_ : ()F
    //   500: invokevirtual m_5616_ : (F)V
    //   503: aload #25
    //   505: aload #25
    //   507: invokevirtual m_146908_ : ()F
    //   510: putfield f_19859_ : F
    //   513: aload #25
    //   515: aload #25
    //   517: invokevirtual m_146909_ : ()F
    //   520: putfield f_19860_ : F
    //   523: aload #25
    //   525: instanceof net/minecraft/world/entity/LivingEntity
    //   528: ifeq -> 558
    //   531: aload #25
    //   533: checkcast net/minecraft/world/entity/LivingEntity
    //   536: astore #26
    //   538: aload #26
    //   540: aload #26
    //   542: invokevirtual m_146908_ : ()F
    //   545: putfield f_20884_ : F
    //   548: aload #26
    //   550: aload #26
    //   552: invokevirtual m_146908_ : ()F
    //   555: putfield f_20886_ : F
    //   558: aload_1
    //   559: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   562: ldc 'LIQUID_METAL_UUID'
    //   564: aload #24
    //   566: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   569: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   572: aload #24
    //   574: instanceof net/minecraft/world/entity/LivingEntity
    //   577: ifeq -> 662
    //   580: aload #24
    //   582: checkcast net/minecraft/world/entity/LivingEntity
    //   585: astore #25
    //   587: aload #25
    //   589: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   592: invokevirtual m_5776_ : ()Z
    //   595: ifne -> 662
    //   598: aload #25
    //   600: new net/minecraft/world/effect/MobEffectInstance
    //   603: dup
    //   604: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   607: ldc_w 2147483647
    //   610: aload_1
    //   611: instanceof net/minecraft/world/entity/LivingEntity
    //   614: ifeq -> 648
    //   617: aload_1
    //   618: checkcast net/minecraft/world/entity/LivingEntity
    //   621: astore #26
    //   623: aload #26
    //   625: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   628: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   631: ifeq -> 648
    //   634: aload #26
    //   636: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   639: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   642: invokevirtual m_19564_ : ()I
    //   645: goto -> 649
    //   648: iconst_0
    //   649: iconst_3
    //   650: invokestatic min : (II)I
    //   653: iconst_0
    //   654: iconst_0
    //   655: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   658: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   661: pop
    //   662: aload #24
    //   664: astore #25
    //   666: aload #25
    //   668: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   671: invokevirtual m_5776_ : ()Z
    //   674: ifne -> 769
    //   677: aload #25
    //   679: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   682: ifnull -> 769
    //   685: aload #25
    //   687: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   690: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   693: new net/minecraft/commands/CommandSourceStack
    //   696: dup
    //   697: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   700: aload #25
    //   702: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   705: aload #25
    //   707: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   710: aload #25
    //   712: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   715: instanceof net/minecraft/server/level/ServerLevel
    //   718: ifeq -> 732
    //   721: aload #25
    //   723: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   726: checkcast net/minecraft/server/level/ServerLevel
    //   729: goto -> 733
    //   732: aconst_null
    //   733: iconst_4
    //   734: aload #25
    //   736: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   739: invokeinterface getString : ()Ljava/lang/String;
    //   744: aload #25
    //   746: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   749: aload #25
    //   751: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   754: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   757: aload #25
    //   759: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   762: ldc_w 'data merge entity @s {NoAI:1b}'
    //   765: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   768: pop
    //   769: aload #23
    //   771: aload #24
    //   773: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   776: pop
    //   777: aload_1
    //   778: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   781: ldc_w 'skill'
    //   784: dconst_0
    //   785: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   788: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 4
    //   #23	-> 5
    //   #24	-> 7
    //   #25	-> 9
    //   #26	-> 12
    //   #27	-> 15
    //   #28	-> 18
    //   #29	-> 21
    //   #30	-> 24
    //   #31	-> 27
    //   #32	-> 30
    //   #33	-> 33
    //   #34	-> 36
    //   #35	-> 39
    //   #36	-> 47
    //   #37	-> 62
    //   #38	-> 70
    //   #40	-> 93
    //   #41	-> 97
    //   #42	-> 116
    //   #43	-> 167
    //   #42	-> 195
    //   #45	-> 199
    //   #49	-> 202
    //   #50	-> 215
    //   #51	-> 224
    //   #52	-> 278
    //   #53	-> 332
    //   #54	-> 386
    //   #55	-> 399
    //   #56	-> 431
    //   #57	-> 436
    //   #58	-> 455
    //   #60	-> 461
    //   #61	-> 465
    //   #62	-> 474
    //   #63	-> 483
    //   #64	-> 493
    //   #65	-> 503
    //   #66	-> 513
    //   #67	-> 523
    //   #68	-> 538
    //   #69	-> 548
    //   #72	-> 558
    //   #73	-> 572
    //   #74	-> 598
    //   #75	-> 610
    //   #74	-> 658
    //   #77	-> 662
    //   #78	-> 666
    //   #79	-> 685
    //   #80	-> 736
    //   #79	-> 765
    //   #83	-> 769
    //   #87	-> 777
    //   #88	-> 788
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   97	102	23	_ent	Lnet/minecraft/world/entity/Entity;
    //   215	9	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   538	20	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   465	93	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   623	25	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   587	75	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   666	103	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   431	346	24	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   399	378	23	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	789	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	789	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	782	2	logic_a	Z
    //   9	780	3	strong	Z
    //   12	777	4	x_pos	D
    //   15	774	6	y_pos	D
    //   18	771	8	z_pos	D
    //   21	768	10	HP	D
    //   24	765	12	pitch	D
    //   27	762	14	yaw	D
    //   30	759	16	picth	D
    //   33	756	18	CNT6	D
    //   36	753	20	strength	D
    //   39	750	22	entity_a	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueLiquidMetalProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */