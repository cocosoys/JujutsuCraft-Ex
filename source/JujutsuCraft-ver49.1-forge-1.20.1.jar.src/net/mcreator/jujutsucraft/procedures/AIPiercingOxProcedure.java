package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIPiercingOxProcedure {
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
    //   33: dconst_0
    //   34: dstore #26
    //   36: dconst_0
    //   37: dstore #28
    //   39: aload #7
    //   41: invokevirtual m_6084_ : ()Z
    //   44: ifeq -> 936
    //   47: aload_0
    //   48: dload_1
    //   49: dload_3
    //   50: dload #5
    //   52: aload #7
    //   54: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   57: aload_0
    //   58: aload #7
    //   60: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   63: ldc2_w 6
    //   66: aload #7
    //   68: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   71: ldc 'Strength'
    //   73: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   76: ldc2_w 0.5
    //   79: dmul
    //   80: invokestatic round : (D)J
    //   83: ladd
    //   84: l2d
    //   85: dstore #14
    //   87: dload #14
    //   89: aload #7
    //   91: instanceof net/minecraft/world/entity/LivingEntity
    //   94: ifeq -> 132
    //   97: aload #7
    //   99: checkcast net/minecraft/world/entity/LivingEntity
    //   102: astore #30
    //   104: aload #30
    //   106: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   109: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   112: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   115: ifeq -> 132
    //   118: aload #30
    //   120: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   123: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   126: invokevirtual m_22115_ : ()D
    //   129: goto -> 133
    //   132: dconst_0
    //   133: ldc2_w 3.0
    //   136: dmul
    //   137: dadd
    //   138: ldc2_w 4.0
    //   141: ddiv
    //   142: ldc2_w 3.0
    //   145: invokestatic min : (DD)D
    //   148: invokestatic floor : (D)D
    //   151: invokestatic round : (D)J
    //   154: l2d
    //   155: dstore #8
    //   157: ldc2_w -60.0
    //   160: dstore #10
    //   162: aload #7
    //   164: instanceof net/minecraft/world/entity/LivingEntity
    //   167: ifeq -> 188
    //   170: aload #7
    //   172: checkcast net/minecraft/world/entity/LivingEntity
    //   175: astore #30
    //   177: aload #30
    //   179: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   182: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   185: ifne -> 237
    //   188: aload #7
    //   190: instanceof net/minecraft/world/entity/LivingEntity
    //   193: ifeq -> 237
    //   196: aload #7
    //   198: checkcast net/minecraft/world/entity/LivingEntity
    //   201: astore #31
    //   203: aload #31
    //   205: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   208: invokevirtual m_5776_ : ()Z
    //   211: ifne -> 237
    //   214: aload #31
    //   216: new net/minecraft/world/effect/MobEffectInstance
    //   219: dup
    //   220: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   223: ldc 2147483647
    //   225: dload #14
    //   227: d2i
    //   228: iconst_0
    //   229: iconst_0
    //   230: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   233: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   236: pop
    //   237: aload #7
    //   239: instanceof net/minecraft/world/entity/LivingEntity
    //   242: ifeq -> 277
    //   245: aload #7
    //   247: checkcast net/minecraft/world/entity/LivingEntity
    //   250: astore #30
    //   252: aload #30
    //   254: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   257: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   260: ifeq -> 277
    //   263: aload #30
    //   265: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   268: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   271: invokevirtual m_19564_ : ()I
    //   274: goto -> 278
    //   277: iconst_0
    //   278: i2d
    //   279: dload #8
    //   281: dcmpg
    //   282: ifge -> 334
    //   285: aload #7
    //   287: instanceof net/minecraft/world/entity/LivingEntity
    //   290: ifeq -> 334
    //   293: aload #7
    //   295: checkcast net/minecraft/world/entity/LivingEntity
    //   298: astore #31
    //   300: aload #31
    //   302: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   305: invokevirtual m_5776_ : ()Z
    //   308: ifne -> 334
    //   311: aload #31
    //   313: new net/minecraft/world/effect/MobEffectInstance
    //   316: dup
    //   317: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   320: ldc 2147483647
    //   322: dload #8
    //   324: d2i
    //   325: iconst_0
    //   326: iconst_0
    //   327: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   330: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   333: pop
    //   334: aload #7
    //   336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   339: ldc 'skill'
    //   341: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   344: dconst_1
    //   345: dcmpl
    //   346: ifne -> 362
    //   349: aload_0
    //   350: dload_1
    //   351: dload_3
    //   352: dload #5
    //   354: aload #7
    //   356: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   359: goto -> 936
    //   362: aload #7
    //   364: instanceof net/minecraft/world/entity/Mob
    //   367: ifeq -> 385
    //   370: aload #7
    //   372: checkcast net/minecraft/world/entity/Mob
    //   375: astore #30
    //   377: aload #30
    //   379: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   382: goto -> 386
    //   385: aconst_null
    //   386: instanceof net/minecraft/world/entity/LivingEntity
    //   389: ifeq -> 545
    //   392: aload #7
    //   394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   397: ldc 'cnt_x'
    //   399: aload #7
    //   401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   404: ldc 'cnt_x'
    //   406: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   409: dconst_1
    //   410: dadd
    //   411: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   414: aload #7
    //   416: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   419: ldc 'cnt_x'
    //   421: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   424: ldc2_w 10.0
    //   427: dcmpl
    //   428: ifle -> 556
    //   431: aload #7
    //   433: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   436: ldc 'skill'
    //   438: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   441: dconst_0
    //   442: dcmpl
    //   443: ifne -> 556
    //   446: aload #7
    //   448: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   451: ldc 'cnt_x'
    //   453: dload #10
    //   455: dload #10
    //   457: ldc2_w 2.0
    //   460: ddiv
    //   461: invokestatic random : ()D
    //   464: dmul
    //   465: invokestatic round : (D)J
    //   468: l2d
    //   469: dadd
    //   470: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   473: aload #7
    //   475: instanceof net/minecraft/world/entity/LivingEntity
    //   478: ifeq -> 526
    //   481: aload #7
    //   483: checkcast net/minecraft/world/entity/LivingEntity
    //   486: astore #31
    //   488: aload #31
    //   490: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   493: invokevirtual m_5776_ : ()Z
    //   496: ifne -> 526
    //   499: aload #31
    //   501: new net/minecraft/world/effect/MobEffectInstance
    //   504: dup
    //   505: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   508: invokevirtual get : ()Ljava/lang/Object;
    //   511: checkcast net/minecraft/world/effect/MobEffect
    //   514: ldc 2147483647
    //   516: iconst_0
    //   517: iconst_0
    //   518: iconst_0
    //   519: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   522: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   525: pop
    //   526: aload #7
    //   528: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   531: aload #7
    //   533: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   536: ldc 'skill'
    //   538: dconst_1
    //   539: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   542: goto -> 556
    //   545: aload #7
    //   547: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   550: ldc 'cnt_x'
    //   552: dconst_0
    //   553: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   556: aload #7
    //   558: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   561: ldc 'cnt_breath'
    //   563: aload #7
    //   565: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   568: ldc 'cnt_breath'
    //   570: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   573: dconst_1
    //   574: dadd
    //   575: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   578: aload #7
    //   580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   583: ldc 'cnt_breath'
    //   585: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   588: ldc2_w 40.0
    //   591: dcmpl
    //   592: ifle -> 936
    //   595: aload #7
    //   597: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   600: ldc 'cnt_breath'
    //   602: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   605: ldc2_w 41.0
    //   608: dcmpl
    //   609: ifne -> 713
    //   612: aload_0
    //   613: instanceof net/minecraft/world/level/Level
    //   616: ifeq -> 713
    //   619: aload_0
    //   620: checkcast net/minecraft/world/level/Level
    //   623: astore #30
    //   625: aload #30
    //   627: invokevirtual m_5776_ : ()Z
    //   630: ifne -> 676
    //   633: aload #30
    //   635: aconst_null
    //   636: dload_1
    //   637: dload_3
    //   638: dload #5
    //   640: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   643: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   646: new net/minecraft/resources/ResourceLocation
    //   649: dup
    //   650: ldc 'entity.player.breath'
    //   652: invokespecial <init> : (Ljava/lang/String;)V
    //   655: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   660: checkcast net/minecraft/sounds/SoundEvent
    //   663: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   666: ldc 0.5
    //   668: ldc 0.5
    //   670: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   673: goto -> 713
    //   676: aload #30
    //   678: dload_1
    //   679: dload_3
    //   680: dload #5
    //   682: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   685: new net/minecraft/resources/ResourceLocation
    //   688: dup
    //   689: ldc 'entity.player.breath'
    //   691: invokespecial <init> : (Ljava/lang/String;)V
    //   694: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   699: checkcast net/minecraft/sounds/SoundEvent
    //   702: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   705: ldc 0.5
    //   707: ldc 0.5
    //   709: iconst_0
    //   710: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   713: invokestatic random : ()D
    //   716: ldc2_w 0.75
    //   719: dcmpg
    //   720: ifge -> 908
    //   723: aload #7
    //   725: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   728: dstore #28
    //   730: aload #7
    //   732: invokevirtual m_146908_ : ()F
    //   735: ldc 90.0
    //   737: fadd
    //   738: f2d
    //   739: invokestatic toRadians : (D)D
    //   742: dstore #26
    //   744: aload #7
    //   746: invokevirtual m_146909_ : ()F
    //   749: f2d
    //   750: invokestatic toRadians : (D)D
    //   753: dstore #20
    //   755: ldc2_w 0.8
    //   758: aload #7
    //   760: invokevirtual m_20205_ : ()F
    //   763: f2d
    //   764: dmul
    //   765: dstore #16
    //   767: aload #7
    //   769: invokevirtual m_20185_ : ()D
    //   772: dload #26
    //   774: invokestatic cos : (D)D
    //   777: dload #20
    //   779: invokestatic cos : (D)D
    //   782: dmul
    //   783: dload #16
    //   785: dmul
    //   786: dadd
    //   787: dstore #18
    //   789: aload #7
    //   791: invokevirtual m_20186_ : ()D
    //   794: aload #7
    //   796: invokevirtual m_20206_ : ()F
    //   799: f2d
    //   800: ldc2_w 0.5
    //   803: dmul
    //   804: dadd
    //   805: dload #20
    //   807: invokestatic sin : (D)D
    //   810: ldc2_w -1.0
    //   813: dmul
    //   814: dload #16
    //   816: dmul
    //   817: dadd
    //   818: dstore #22
    //   820: aload #7
    //   822: invokevirtual m_20189_ : ()D
    //   825: dload #26
    //   827: invokestatic sin : (D)D
    //   830: dload #20
    //   832: invokestatic cos : (D)D
    //   835: dmul
    //   836: dload #16
    //   838: dmul
    //   839: dadd
    //   840: dstore #24
    //   842: aload_0
    //   843: instanceof net/minecraft/server/level/ServerLevel
    //   846: ifeq -> 908
    //   849: aload_0
    //   850: checkcast net/minecraft/server/level/ServerLevel
    //   853: astore #30
    //   855: aload #30
    //   857: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   860: dload #18
    //   862: dload #22
    //   864: dload #24
    //   866: dconst_1
    //   867: dload #28
    //   869: dmul
    //   870: d2i
    //   871: aload #7
    //   873: invokevirtual m_20205_ : ()F
    //   876: f2d
    //   877: ldc2_w 0.1
    //   880: dmul
    //   881: aload #7
    //   883: invokevirtual m_20206_ : ()F
    //   886: f2d
    //   887: ldc2_w 0.1
    //   890: dmul
    //   891: aload #7
    //   893: invokevirtual m_20205_ : ()F
    //   896: f2d
    //   897: ldc2_w 0.1
    //   900: dmul
    //   901: ldc2_w 0.05
    //   904: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   907: pop
    //   908: aload #7
    //   910: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   913: ldc 'cnt_breath'
    //   915: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   918: ldc2_w 60.0
    //   921: dcmpl
    //   922: ifle -> 936
    //   925: aload #7
    //   927: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   930: ldc 'cnt_breath'
    //   932: dconst_0
    //   933: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   936: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #23	-> 0
    //   #24	-> 5
    //   #25	-> 6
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
    //   #36	-> 39
    //   #37	-> 47
    //   #38	-> 57
    //   #39	-> 63
    //   #41	-> 87
    //   #40	-> 148
    //   #42	-> 157
    //   #43	-> 162
    //   #44	-> 188
    //   #45	-> 214
    //   #47	-> 237
    //   #48	-> 285
    //   #49	-> 311
    //   #51	-> 334
    //   #52	-> 349
    //   #54	-> 362
    //   #55	-> 392
    //   #56	-> 414
    //   #57	-> 446
    //   #58	-> 473
    //   #59	-> 499
    //   #60	-> 526
    //   #61	-> 531
    //   #64	-> 545
    //   #66	-> 556
    //   #67	-> 578
    //   #68	-> 595
    //   #69	-> 612
    //   #70	-> 625
    //   #71	-> 633
    //   #73	-> 676
    //   #77	-> 713
    //   #78	-> 723
    //   #79	-> 730
    //   #80	-> 744
    //   #81	-> 755
    //   #82	-> 767
    //   #83	-> 789
    //   #84	-> 820
    //   #85	-> 842
    //   #86	-> 855
    //   #88	-> 908
    //   #89	-> 925
    //   #94	-> 936
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   104	28	30	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   177	11	30	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   203	34	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   252	25	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   300	34	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   377	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   488	38	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   625	88	30	_level	Lnet/minecraft/world/level/Level;
    //   855	53	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	937	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	937	1	x	D
    //   0	937	3	y	D
    //   0	937	5	z	D
    //   0	937	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	928	8	NUM2	D
    //   12	925	10	NUM3	D
    //   15	922	12	rnd	D
    //   18	919	14	NUM1	D
    //   21	916	16	distance	D
    //   24	913	18	x_pos	D
    //   27	910	20	pitch	D
    //   30	907	22	y_pos	D
    //   33	904	24	z_pos	D
    //   36	901	26	yaw	D
    //   39	898	28	entity_size	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIPiercingOxProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */