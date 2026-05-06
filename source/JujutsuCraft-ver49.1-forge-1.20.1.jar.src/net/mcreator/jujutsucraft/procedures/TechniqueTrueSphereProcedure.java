package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueTrueSphereProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: aconst_null
    //   8: astore_3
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
    //   36: aload_0
    //   37: aload_1
    //   38: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   41: ifeq -> 195
    //   44: aload_0
    //   45: aload_1
    //   46: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   49: ldc 'TRUE_SPHERE_UUID'
    //   51: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   54: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   57: astore_3
    //   58: aload_3
    //   59: instanceof net/mcreator/jujutsucraft/entity/TrueSphereEntity
    //   62: ifeq -> 781
    //   65: aload_1
    //   66: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   69: ldc 'NameRanged'
    //   71: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   74: aload_3
    //   75: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   78: ldc 'NameRanged_ranged'
    //   80: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   83: dcmpl
    //   84: ifne -> 781
    //   87: aload_3
    //   88: astore #22
    //   90: aload #22
    //   92: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   95: invokevirtual m_5776_ : ()Z
    //   98: ifne -> 192
    //   101: aload #22
    //   103: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   106: ifnull -> 192
    //   109: aload #22
    //   111: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   114: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   117: new net/minecraft/commands/CommandSourceStack
    //   120: dup
    //   121: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   124: aload #22
    //   126: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   129: aload #22
    //   131: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   134: aload #22
    //   136: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   139: instanceof net/minecraft/server/level/ServerLevel
    //   142: ifeq -> 156
    //   145: aload #22
    //   147: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   150: checkcast net/minecraft/server/level/ServerLevel
    //   153: goto -> 157
    //   156: aconst_null
    //   157: iconst_4
    //   158: aload #22
    //   160: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   163: invokeinterface getString : ()Ljava/lang/String;
    //   168: aload #22
    //   170: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   173: aload #22
    //   175: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   178: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   181: aload #22
    //   183: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   186: ldc 'kill @s'
    //   188: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   191: pop
    //   192: goto -> 781
    //   195: aload_1
    //   196: instanceof net/minecraft/world/entity/LivingEntity
    //   199: ifeq -> 217
    //   202: aload_1
    //   203: checkcast net/minecraft/world/entity/LivingEntity
    //   206: astore #22
    //   208: aload #22
    //   210: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   213: iconst_1
    //   214: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   217: aload_1
    //   218: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   221: new net/minecraft/world/level/ClipContext
    //   224: dup
    //   225: aload_1
    //   226: fconst_1
    //   227: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   230: aload_1
    //   231: fconst_1
    //   232: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   235: aload_1
    //   236: fconst_1
    //   237: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   240: ldc2_w -2.0
    //   243: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   246: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   249: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   252: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   255: aload_1
    //   256: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   259: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   262: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   265: invokevirtual m_123341_ : ()I
    //   268: i2d
    //   269: dstore #4
    //   271: aload_1
    //   272: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   275: new net/minecraft/world/level/ClipContext
    //   278: dup
    //   279: aload_1
    //   280: fconst_1
    //   281: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   284: aload_1
    //   285: fconst_1
    //   286: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   289: aload_1
    //   290: fconst_1
    //   291: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   294: ldc2_w -2.0
    //   297: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   300: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   303: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   306: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   309: aload_1
    //   310: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   313: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   316: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   319: invokevirtual m_123342_ : ()I
    //   322: i2d
    //   323: dstore #6
    //   325: aload_1
    //   326: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   329: new net/minecraft/world/level/ClipContext
    //   332: dup
    //   333: aload_1
    //   334: fconst_1
    //   335: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   338: aload_1
    //   339: fconst_1
    //   340: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   343: aload_1
    //   344: fconst_1
    //   345: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   348: ldc2_w -2.0
    //   351: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   354: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   357: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   360: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   363: aload_1
    //   364: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   367: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   370: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   373: invokevirtual m_123343_ : ()I
    //   376: i2d
    //   377: dstore #8
    //   379: aload_0
    //   380: instanceof net/minecraft/server/level/ServerLevel
    //   383: ifeq -> 677
    //   386: aload_0
    //   387: checkcast net/minecraft/server/level/ServerLevel
    //   390: astore #22
    //   392: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.TRUE_SPHERE : Lnet/minecraftforge/registries/RegistryObject;
    //   395: invokevirtual get : ()Ljava/lang/Object;
    //   398: checkcast net/minecraft/world/entity/EntityType
    //   401: aload #22
    //   403: aconst_null
    //   404: aconst_null
    //   405: dload #4
    //   407: dload #6
    //   409: dload #8
    //   411: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   414: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   417: iconst_0
    //   418: iconst_0
    //   419: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   422: astore #23
    //   424: aload #23
    //   426: ifnull -> 677
    //   429: aload #23
    //   431: aload_0
    //   432: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   437: invokeinterface m_188501_ : ()F
    //   442: ldc 360.0
    //   444: fmul
    //   445: invokevirtual m_146922_ : (F)V
    //   448: aload_1
    //   449: aload #23
    //   451: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   454: aload #23
    //   456: astore #24
    //   458: aload #24
    //   460: aload_1
    //   461: invokevirtual m_146908_ : ()F
    //   464: invokevirtual m_146922_ : (F)V
    //   467: aload #24
    //   469: aload_1
    //   470: invokevirtual m_146909_ : ()F
    //   473: invokevirtual m_146926_ : (F)V
    //   476: aload #24
    //   478: aload #24
    //   480: invokevirtual m_146908_ : ()F
    //   483: invokevirtual m_5618_ : (F)V
    //   486: aload #24
    //   488: aload #24
    //   490: invokevirtual m_146908_ : ()F
    //   493: invokevirtual m_5616_ : (F)V
    //   496: aload #24
    //   498: aload #24
    //   500: invokevirtual m_146908_ : ()F
    //   503: putfield f_19859_ : F
    //   506: aload #24
    //   508: aload #24
    //   510: invokevirtual m_146909_ : ()F
    //   513: putfield f_19860_ : F
    //   516: aload #24
    //   518: instanceof net/minecraft/world/entity/LivingEntity
    //   521: ifeq -> 551
    //   524: aload #24
    //   526: checkcast net/minecraft/world/entity/LivingEntity
    //   529: astore #25
    //   531: aload #25
    //   533: aload #25
    //   535: invokevirtual m_146908_ : ()F
    //   538: putfield f_20884_ : F
    //   541: aload #25
    //   543: aload #25
    //   545: invokevirtual m_146908_ : ()F
    //   548: putfield f_20886_ : F
    //   551: aload_1
    //   552: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   555: ldc 'TRUE_SPHERE_UUID'
    //   557: aload #23
    //   559: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   562: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   565: aload #23
    //   567: instanceof net/minecraft/world/entity/LivingEntity
    //   570: ifeq -> 655
    //   573: aload #23
    //   575: checkcast net/minecraft/world/entity/LivingEntity
    //   578: astore #24
    //   580: aload #24
    //   582: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   585: invokevirtual m_5776_ : ()Z
    //   588: ifne -> 655
    //   591: aload #24
    //   593: new net/minecraft/world/effect/MobEffectInstance
    //   596: dup
    //   597: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   600: ldc_w 2147483647
    //   603: aload_1
    //   604: instanceof net/minecraft/world/entity/LivingEntity
    //   607: ifeq -> 641
    //   610: aload_1
    //   611: checkcast net/minecraft/world/entity/LivingEntity
    //   614: astore #25
    //   616: aload #25
    //   618: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   621: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   624: ifeq -> 641
    //   627: aload #25
    //   629: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   632: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   635: invokevirtual m_19564_ : ()I
    //   638: goto -> 642
    //   641: iconst_0
    //   642: iconst_3
    //   643: invokestatic min : (II)I
    //   646: iconst_0
    //   647: iconst_0
    //   648: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   651: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   654: pop
    //   655: aload #23
    //   657: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   660: ldc_w 'COOLDOWN_TICKS'
    //   663: ldc2_w 400.0
    //   666: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   669: aload #22
    //   671: aload #23
    //   673: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   676: pop
    //   677: aload_1
    //   678: instanceof net/minecraft/world/entity/LivingEntity
    //   681: ifeq -> 723
    //   684: aload_1
    //   685: checkcast net/minecraft/world/entity/LivingEntity
    //   688: astore #22
    //   690: aload #22
    //   692: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   695: invokevirtual m_5776_ : ()Z
    //   698: ifne -> 723
    //   701: aload #22
    //   703: new net/minecraft/world/effect/MobEffectInstance
    //   706: dup
    //   707: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   710: bipush #20
    //   712: bipush #9
    //   714: iconst_0
    //   715: iconst_0
    //   716: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   719: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   722: pop
    //   723: aload_1
    //   724: instanceof net/minecraft/world/entity/LivingEntity
    //   727: ifeq -> 776
    //   730: aload_1
    //   731: checkcast net/minecraft/world/entity/LivingEntity
    //   734: astore #22
    //   736: aload #22
    //   738: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   741: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   744: invokevirtual get : ()Ljava/lang/Object;
    //   747: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   750: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   753: ifeq -> 776
    //   756: aload #22
    //   758: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   761: invokevirtual get : ()Ljava/lang/Object;
    //   764: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   767: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   770: ldc2_w 20.0
    //   773: invokevirtual m_22100_ : (D)V
    //   776: aload_0
    //   777: aload_1
    //   778: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   781: aload_1
    //   782: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   785: ldc_w 'skill'
    //   788: dconst_0
    //   789: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   792: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #22	-> 0
    //   #23	-> 4
    //   #24	-> 5
    //   #25	-> 7
    //   #26	-> 9
    //   #27	-> 12
    //   #28	-> 15
    //   #29	-> 18
    //   #30	-> 21
    //   #31	-> 24
    //   #32	-> 27
    //   #33	-> 30
    //   #34	-> 33
    //   #35	-> 36
    //   #36	-> 44
    //   #37	-> 58
    //   #38	-> 65
    //   #40	-> 87
    //   #41	-> 90
    //   #42	-> 109
    //   #43	-> 160
    //   #42	-> 188
    //   #45	-> 192
    //   #49	-> 195
    //   #50	-> 208
    //   #51	-> 217
    //   #52	-> 271
    //   #53	-> 325
    //   #54	-> 379
    //   #55	-> 392
    //   #56	-> 424
    //   #57	-> 429
    //   #58	-> 448
    //   #60	-> 454
    //   #61	-> 458
    //   #62	-> 467
    //   #63	-> 476
    //   #64	-> 486
    //   #65	-> 496
    //   #66	-> 506
    //   #67	-> 516
    //   #68	-> 531
    //   #69	-> 541
    //   #72	-> 551
    //   #73	-> 565
    //   #74	-> 591
    //   #75	-> 603
    //   #74	-> 651
    //   #76	-> 655
    //   #77	-> 669
    //   #80	-> 677
    //   #81	-> 701
    //   #82	-> 723
    //   #83	-> 756
    //   #84	-> 776
    //   #86	-> 781
    //   #87	-> 792
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   90	102	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   208	9	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   531	20	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   458	93	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   616	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   580	75	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   424	253	23	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   392	285	22	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   690	33	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   736	40	22	_livingEntity25	Lnet/minecraft/world/entity/LivingEntity;
    //   0	793	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	793	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	786	2	logic_a	Z
    //   9	784	3	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	781	4	x_pos	D
    //   15	778	6	y_pos	D
    //   18	775	8	z_pos	D
    //   21	772	10	yaw	D
    //   24	769	12	num1	D
    //   27	766	14	range	D
    //   30	763	16	num2	D
    //   33	760	18	pitch	D
    //   36	757	20	HP	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueTrueSphereProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */