package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class PrayerSongOnEffectActiveTickProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: aload #7
    //   14: invokevirtual m_6084_ : ()Z
    //   17: ifeq -> 718
    //   20: aload #7
    //   22: instanceof net/minecraft/world/entity/LivingEntity
    //   25: ifeq -> 73
    //   28: aload #7
    //   30: checkcast net/minecraft/world/entity/LivingEntity
    //   33: astore #12
    //   35: aload #12
    //   37: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
    //   40: invokevirtual get : ()Ljava/lang/Object;
    //   43: checkcast net/minecraft/world/effect/MobEffect
    //   46: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   49: ifeq -> 73
    //   52: aload #12
    //   54: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
    //   57: invokevirtual get : ()Ljava/lang/Object;
    //   60: checkcast net/minecraft/world/effect/MobEffect
    //   63: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   66: invokevirtual m_19564_ : ()I
    //   69: i2d
    //   70: goto -> 74
    //   73: dconst_0
    //   74: dstore #10
    //   76: aload #7
    //   78: instanceof net/minecraft/world/entity/LivingEntity
    //   81: ifeq -> 129
    //   84: aload #7
    //   86: checkcast net/minecraft/world/entity/LivingEntity
    //   89: astore #12
    //   91: aload #12
    //   93: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
    //   96: invokevirtual get : ()Ljava/lang/Object;
    //   99: checkcast net/minecraft/world/effect/MobEffect
    //   102: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   105: ifeq -> 129
    //   108: aload #12
    //   110: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
    //   113: invokevirtual get : ()Ljava/lang/Object;
    //   116: checkcast net/minecraft/world/effect/MobEffect
    //   119: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   122: invokevirtual m_19557_ : ()I
    //   125: i2d
    //   126: goto -> 130
    //   129: dconst_0
    //   130: dstore #8
    //   132: aload #7
    //   134: instanceof net/minecraft/world/entity/LivingEntity
    //   137: ifeq -> 164
    //   140: aload #7
    //   142: checkcast net/minecraft/world/entity/LivingEntity
    //   145: astore #12
    //   147: aload #12
    //   149: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   152: invokevirtual get : ()Ljava/lang/Object;
    //   155: checkcast net/minecraft/world/effect/MobEffect
    //   158: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   161: ifne -> 216
    //   164: aload #7
    //   166: instanceof net/minecraft/world/entity/LivingEntity
    //   169: ifeq -> 216
    //   172: aload #7
    //   174: checkcast net/minecraft/world/entity/LivingEntity
    //   177: astore #13
    //   179: aload #13
    //   181: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   184: invokevirtual m_5776_ : ()Z
    //   187: ifne -> 216
    //   190: aload #13
    //   192: new net/minecraft/world/effect/MobEffectInstance
    //   195: dup
    //   196: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
    //   199: invokevirtual get : ()Ljava/lang/Object;
    //   202: checkcast net/minecraft/world/effect/MobEffect
    //   205: iconst_5
    //   206: iconst_0
    //   207: iconst_0
    //   208: iconst_0
    //   209: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   212: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   215: pop
    //   216: aload #7
    //   218: invokevirtual m_20096_ : ()Z
    //   221: ifeq -> 468
    //   224: aload #7
    //   226: instanceof net/minecraft/world/entity/LivingEntity
    //   229: ifeq -> 256
    //   232: aload #7
    //   234: checkcast net/minecraft/world/entity/LivingEntity
    //   237: astore #12
    //   239: aload #12
    //   241: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   244: invokevirtual get : ()Ljava/lang/Object;
    //   247: checkcast net/minecraft/world/effect/MobEffect
    //   250: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   253: ifne -> 468
    //   256: aload #7
    //   258: instanceof net/minecraft/world/entity/LivingEntity
    //   261: ifeq -> 288
    //   264: aload #7
    //   266: checkcast net/minecraft/world/entity/LivingEntity
    //   269: astore #13
    //   271: aload #13
    //   273: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   276: invokevirtual get : ()Ljava/lang/Object;
    //   279: checkcast net/minecraft/world/effect/MobEffect
    //   282: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   285: ifne -> 468
    //   288: dload #8
    //   290: ldc2_w 3.0
    //   293: drem
    //   294: dconst_0
    //   295: dcmpl
    //   296: ifne -> 396
    //   299: aload_0
    //   300: instanceof net/minecraft/world/level/Level
    //   303: ifeq -> 396
    //   306: aload_0
    //   307: checkcast net/minecraft/world/level/Level
    //   310: astore #14
    //   312: aload #14
    //   314: invokevirtual m_5776_ : ()Z
    //   317: ifne -> 361
    //   320: aload #14
    //   322: aconst_null
    //   323: dload_1
    //   324: dload_3
    //   325: dload #5
    //   327: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   330: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   333: new net/minecraft/resources/ResourceLocation
    //   336: dup
    //   337: ldc 'block.glass.fall'
    //   339: invokespecial <init> : (Ljava/lang/String;)V
    //   342: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   347: checkcast net/minecraft/sounds/SoundEvent
    //   350: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   353: fconst_2
    //   354: fconst_2
    //   355: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   358: goto -> 396
    //   361: aload #14
    //   363: dload_1
    //   364: dload_3
    //   365: dload #5
    //   367: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   370: new net/minecraft/resources/ResourceLocation
    //   373: dup
    //   374: ldc 'block.glass.fall'
    //   376: invokespecial <init> : (Ljava/lang/String;)V
    //   379: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   384: checkcast net/minecraft/sounds/SoundEvent
    //   387: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   390: fconst_2
    //   391: fconst_2
    //   392: iconst_0
    //   393: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   396: dload #8
    //   398: ldc2_w 5.0
    //   401: drem
    //   402: dconst_0
    //   403: dcmpl
    //   404: ifne -> 468
    //   407: aload #7
    //   409: instanceof net/minecraft/world/entity/LivingEntity
    //   412: ifeq -> 462
    //   415: aload #7
    //   417: checkcast net/minecraft/world/entity/LivingEntity
    //   420: astore #14
    //   422: aload #14
    //   424: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   427: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   430: invokevirtual get : ()Ljava/lang/Object;
    //   433: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   436: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   439: ifeq -> 462
    //   442: aload #14
    //   444: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   447: invokevirtual get : ()Ljava/lang/Object;
    //   450: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   453: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   456: ldc2_w -15.0
    //   459: invokevirtual m_22100_ : (D)V
    //   462: aload_0
    //   463: aload #7
    //   465: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   468: dload #8
    //   470: ldc2_w 5.0
    //   473: drem
    //   474: dconst_0
    //   475: dcmpl
    //   476: ifne -> 621
    //   479: new net/minecraft/world/phys/Vec3
    //   482: dup
    //   483: dload_1
    //   484: dload_3
    //   485: dload #5
    //   487: invokespecial <init> : (DDD)V
    //   490: astore #12
    //   492: aload_0
    //   493: ldc net/minecraft/world/entity/Entity
    //   495: new net/minecraft/world/phys/AABB
    //   498: dup
    //   499: aload #12
    //   501: aload #12
    //   503: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   506: ldc2_w 12.0
    //   509: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   512: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   517: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   522: astore #13
    //   524: aload #13
    //   526: invokeinterface iterator : ()Ljava/util/Iterator;
    //   531: astore #14
    //   533: aload #14
    //   535: invokeinterface hasNext : ()Z
    //   540: ifeq -> 621
    //   543: aload #14
    //   545: invokeinterface next : ()Ljava/lang/Object;
    //   550: checkcast net/minecraft/world/entity/Entity
    //   553: astore #15
    //   555: aload #7
    //   557: aload #15
    //   559: if_acmpeq -> 618
    //   562: aload_0
    //   563: aload #7
    //   565: aload #15
    //   567: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   570: ifeq -> 618
    //   573: aload #15
    //   575: instanceof net/minecraft/world/entity/LivingEntity
    //   578: ifeq -> 618
    //   581: aload #15
    //   583: checkcast net/minecraft/world/entity/LivingEntity
    //   586: astore #16
    //   588: aload #16
    //   590: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   593: invokevirtual m_5776_ : ()Z
    //   596: ifne -> 618
    //   599: aload #16
    //   601: new net/minecraft/world/effect/MobEffectInstance
    //   604: dup
    //   605: getstatic net/minecraft/world/effect/MobEffects.f_19613_ : Lnet/minecraft/world/effect/MobEffect;
    //   608: bipush #20
    //   610: iconst_0
    //   611: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   614: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   617: pop
    //   618: goto -> 533
    //   621: aload #7
    //   623: instanceof net/minecraft/world/entity/LivingEntity
    //   626: ifeq -> 653
    //   629: aload #7
    //   631: checkcast net/minecraft/world/entity/LivingEntity
    //   634: astore #12
    //   636: aload #12
    //   638: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   641: invokevirtual get : ()Ljava/lang/Object;
    //   644: checkcast net/minecraft/world/effect/MobEffect
    //   647: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   650: ifne -> 685
    //   653: aload #7
    //   655: instanceof net/minecraft/world/entity/LivingEntity
    //   658: ifeq -> 748
    //   661: aload #7
    //   663: checkcast net/minecraft/world/entity/LivingEntity
    //   666: astore #13
    //   668: aload #13
    //   670: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   673: invokevirtual get : ()Ljava/lang/Object;
    //   676: checkcast net/minecraft/world/effect/MobEffect
    //   679: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   682: ifeq -> 748
    //   685: aload #7
    //   687: instanceof net/minecraft/world/entity/LivingEntity
    //   690: ifeq -> 715
    //   693: aload #7
    //   695: checkcast net/minecraft/world/entity/LivingEntity
    //   698: astore #14
    //   700: aload #14
    //   702: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
    //   705: invokevirtual get : ()Ljava/lang/Object;
    //   708: checkcast net/minecraft/world/effect/MobEffect
    //   711: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   714: pop
    //   715: goto -> 748
    //   718: aload #7
    //   720: instanceof net/minecraft/world/entity/LivingEntity
    //   723: ifeq -> 748
    //   726: aload #7
    //   728: checkcast net/minecraft/world/entity/LivingEntity
    //   731: astore #12
    //   733: aload #12
    //   735: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
    //   738: invokevirtual get : ()Ljava/lang/Object;
    //   741: checkcast net/minecraft/world/effect/MobEffect
    //   744: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   747: pop
    //   748: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #24	-> 0
    //   #25	-> 5
    //   #26	-> 6
    //   #27	-> 9
    //   #28	-> 12
    //   #29	-> 20
    //   #30	-> 76
    //   #31	-> 132
    //   #32	-> 164
    //   #33	-> 190
    //   #35	-> 216
    //   #36	-> 256
    //   #37	-> 288
    //   #38	-> 299
    //   #39	-> 312
    //   #40	-> 320
    //   #42	-> 361
    //   #46	-> 396
    //   #47	-> 407
    //   #48	-> 442
    //   #49	-> 462
    //   #53	-> 468
    //   #55	-> 479
    //   #56	-> 492
    //   #57	-> 524
    //   #58	-> 555
    //   #59	-> 562
    //   #60	-> 573
    //   #61	-> 599
    //   #64	-> 618
    //   #67	-> 621
    //   #68	-> 685
    //   #69	-> 700
    //   #72	-> 718
    //   #73	-> 733
    //   #75	-> 748
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   35	38	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   91	38	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   147	17	12	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   179	37	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   239	17	12	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   271	17	13	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   312	84	14	_level	Lnet/minecraft/world/level/Level;
    //   422	40	14	_livingEntity9	Lnet/minecraft/world/entity/LivingEntity;
    //   588	30	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   555	63	15	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   492	129	12	_center	Lnet/minecraft/world/phys/Vec3;
    //   524	97	13	_entfound	Ljava/util/List;
    //   636	17	12	_livEnt13	Lnet/minecraft/world/entity/LivingEntity;
    //   668	17	13	_livEnt14	Lnet/minecraft/world/entity/LivingEntity;
    //   700	15	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   733	15	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	749	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	749	1	x	D
    //   0	749	3	y	D
    //   0	749	5	z	D
    //   0	749	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	740	8	tick	D
    //   12	737	10	level	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   524	97	13	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PrayerSongOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */