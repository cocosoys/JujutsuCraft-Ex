package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIDomainLogicProcedure {
  public static boolean execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 7
    //   5: iconst_0
    //   6: ireturn
    //   7: iconst_0
    //   8: istore #8
    //   10: aconst_null
    //   11: astore #9
    //   13: invokestatic random : ()D
    //   16: fconst_1
    //   17: aload #7
    //   19: instanceof net/minecraft/world/entity/LivingEntity
    //   22: ifeq -> 40
    //   25: aload #7
    //   27: checkcast net/minecraft/world/entity/LivingEntity
    //   30: astore #10
    //   32: aload #10
    //   34: invokevirtual m_21223_ : ()F
    //   37: goto -> 42
    //   40: ldc -1.0
    //   42: fconst_1
    //   43: invokestatic max : (FF)F
    //   46: aload #7
    //   48: instanceof net/minecraft/world/entity/LivingEntity
    //   51: ifeq -> 69
    //   54: aload #7
    //   56: checkcast net/minecraft/world/entity/LivingEntity
    //   59: astore #11
    //   61: aload #11
    //   63: invokevirtual m_21233_ : ()F
    //   66: goto -> 71
    //   69: ldc -1.0
    //   71: fconst_1
    //   72: invokestatic max : (FF)F
    //   75: fdiv
    //   76: fsub
    //   77: f2d
    //   78: ldc2_w 0.75
    //   81: dmul
    //   82: dcmpl
    //   83: ifle -> 265
    //   86: iconst_1
    //   87: istore #8
    //   89: aload #7
    //   91: instanceof net/minecraft/world/entity/Mob
    //   94: ifeq -> 112
    //   97: aload #7
    //   99: checkcast net/minecraft/world/entity/Mob
    //   102: astore #12
    //   104: aload #12
    //   106: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   109: goto -> 113
    //   112: aconst_null
    //   113: astore #9
    //   115: aload #9
    //   117: instanceof net/minecraft/world/entity/LivingEntity
    //   120: ifeq -> 147
    //   123: aload #9
    //   125: checkcast net/minecraft/world/entity/LivingEntity
    //   128: astore #12
    //   130: aload #12
    //   132: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   135: invokevirtual get : ()Ljava/lang/Object;
    //   138: checkcast net/minecraft/world/effect/MobEffect
    //   141: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   144: ifne -> 179
    //   147: aload #9
    //   149: instanceof net/minecraft/world/entity/LivingEntity
    //   152: ifeq -> 182
    //   155: aload #9
    //   157: checkcast net/minecraft/world/entity/LivingEntity
    //   160: astore #13
    //   162: aload #13
    //   164: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   167: invokevirtual get : ()Ljava/lang/Object;
    //   170: checkcast net/minecraft/world/effect/MobEffect
    //   173: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   176: ifeq -> 182
    //   179: iconst_0
    //   180: istore #8
    //   182: aload #9
    //   184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   187: ldc 'skill'
    //   189: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   192: ldc2_w 100.0
    //   195: drem
    //   196: ldc2_w 20.0
    //   199: dcmpl
    //   200: ifne -> 206
    //   203: iconst_0
    //   204: istore #8
    //   206: aload #7
    //   208: instanceof net/minecraft/world/entity/LivingEntity
    //   211: ifeq -> 258
    //   214: aload #7
    //   216: checkcast net/minecraft/world/entity/LivingEntity
    //   219: astore #12
    //   221: aload #12
    //   223: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   226: invokevirtual get : ()Ljava/lang/Object;
    //   229: checkcast net/minecraft/world/effect/MobEffect
    //   232: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   235: ifeq -> 258
    //   238: aload #12
    //   240: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
    //   243: invokevirtual get : ()Ljava/lang/Object;
    //   246: checkcast net/minecraft/world/effect/MobEffect
    //   249: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   252: invokevirtual m_19564_ : ()I
    //   255: goto -> 259
    //   258: iconst_0
    //   259: ifle -> 265
    //   262: iconst_0
    //   263: istore #8
    //   265: iload #8
    //   267: ifne -> 417
    //   270: aload #7
    //   272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   275: ldc 'cnt_target'
    //   277: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   280: ldc2_w 200.0
    //   283: dcmpg
    //   284: ifge -> 290
    //   287: iconst_1
    //   288: istore #8
    //   290: aload #7
    //   292: instanceof net/minecraft/world/entity/LivingEntity
    //   295: ifeq -> 342
    //   298: aload #7
    //   300: checkcast net/minecraft/world/entity/LivingEntity
    //   303: astore #10
    //   305: aload #10
    //   307: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   310: invokevirtual get : ()Ljava/lang/Object;
    //   313: checkcast net/minecraft/world/effect/MobEffect
    //   316: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   319: ifeq -> 342
    //   322: aload #10
    //   324: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   327: invokevirtual get : ()Ljava/lang/Object;
    //   330: checkcast net/minecraft/world/effect/MobEffect
    //   333: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   336: invokevirtual m_19564_ : ()I
    //   339: goto -> 343
    //   342: iconst_0
    //   343: iconst_2
    //   344: if_icmplt -> 350
    //   347: iconst_1
    //   348: istore #8
    //   350: aload #7
    //   352: instanceof net/minecraft/world/entity/LivingEntity
    //   355: ifeq -> 382
    //   358: aload #7
    //   360: checkcast net/minecraft/world/entity/LivingEntity
    //   363: astore #10
    //   365: aload #10
    //   367: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   370: invokevirtual get : ()Ljava/lang/Object;
    //   373: checkcast net/minecraft/world/effect/MobEffect
    //   376: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   379: ifne -> 414
    //   382: aload #7
    //   384: instanceof net/minecraft/world/entity/LivingEntity
    //   387: ifeq -> 417
    //   390: aload #7
    //   392: checkcast net/minecraft/world/entity/LivingEntity
    //   395: astore #11
    //   397: aload #11
    //   399: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   402: invokevirtual get : ()Ljava/lang/Object;
    //   405: checkcast net/minecraft/world/effect/MobEffect
    //   408: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   411: ifeq -> 417
    //   414: iconst_1
    //   415: istore #8
    //   417: iload #8
    //   419: ifne -> 441
    //   422: aload #7
    //   424: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   427: aload_0
    //   428: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   431: getfield DomainExpansionRadius : D
    //   434: dcmpl
    //   435: ifle -> 441
    //   438: iconst_1
    //   439: istore #8
    //   441: iload #8
    //   443: ifne -> 657
    //   446: aload #7
    //   448: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   451: ldc 'friend_num'
    //   453: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   456: dconst_0
    //   457: dcmpl
    //   458: ifeq -> 657
    //   461: new net/minecraft/world/phys/Vec3
    //   464: dup
    //   465: dload_1
    //   466: dload_3
    //   467: dload #5
    //   469: invokespecial <init> : (DDD)V
    //   472: astore #10
    //   474: aload_0
    //   475: ldc net/minecraft/world/entity/Entity
    //   477: new net/minecraft/world/phys/AABB
    //   480: dup
    //   481: aload #10
    //   483: aload #10
    //   485: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   488: aload_0
    //   489: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   492: getfield DomainExpansionRadius : D
    //   495: ldc2_w 2.0
    //   498: dmul
    //   499: ldc2_w 2.0
    //   502: ddiv
    //   503: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   506: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   511: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   516: astore #11
    //   518: aload #11
    //   520: invokeinterface iterator : ()Ljava/util/Iterator;
    //   525: astore #12
    //   527: aload #12
    //   529: invokeinterface hasNext : ()Z
    //   534: ifeq -> 657
    //   537: aload #12
    //   539: invokeinterface next : ()Ljava/lang/Object;
    //   544: checkcast net/minecraft/world/entity/Entity
    //   547: astore #13
    //   549: aload #7
    //   551: aload #13
    //   553: if_acmpeq -> 654
    //   556: aload #7
    //   558: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   561: ldc 'friend_num'
    //   563: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   566: aload #13
    //   568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   571: ldc 'friend_num'
    //   573: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   576: dcmpl
    //   577: ifne -> 654
    //   580: aload #13
    //   582: instanceof net/minecraft/world/entity/LivingEntity
    //   585: ifeq -> 612
    //   588: aload #13
    //   590: checkcast net/minecraft/world/entity/LivingEntity
    //   593: astore #14
    //   595: aload #14
    //   597: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   600: invokevirtual get : ()Ljava/lang/Object;
    //   603: checkcast net/minecraft/world/effect/MobEffect
    //   606: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   609: ifne -> 648
    //   612: aload #13
    //   614: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   617: ldc 'select'
    //   619: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   622: dconst_0
    //   623: dcmpl
    //   624: ifne -> 648
    //   627: aload #13
    //   629: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   632: ldc 'skill'
    //   634: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   637: ldc2_w 100.0
    //   640: drem
    //   641: ldc2_w 20.0
    //   644: dcmpl
    //   645: ifne -> 654
    //   648: iconst_1
    //   649: istore #8
    //   651: goto -> 657
    //   654: goto -> 527
    //   657: iload #8
    //   659: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 5
    //   #19	-> 7
    //   #20	-> 10
    //   #21	-> 13
    //   #22	-> 86
    //   #23	-> 89
    //   #24	-> 115
    //   #25	-> 155
    //   #26	-> 179
    //   #28	-> 182
    //   #29	-> 203
    //   #31	-> 206
    //   #32	-> 262
    //   #35	-> 265
    //   #36	-> 270
    //   #37	-> 287
    //   #39	-> 290
    //   #40	-> 347
    //   #42	-> 350
    //   #43	-> 414
    //   #46	-> 417
    //   #47	-> 422
    //   #48	-> 438
    //   #51	-> 441
    //   #52	-> 446
    //   #54	-> 461
    //   #55	-> 474
    //   #56	-> 518
    //   #57	-> 549
    //   #58	-> 556
    //   #59	-> 580
    //   #60	-> 629
    //   #61	-> 648
    //   #62	-> 651
    //   #66	-> 654
    //   #70	-> 657
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   32	8	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   61	8	11	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   104	8	12	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   130	17	12	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   162	17	13	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   221	37	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   305	37	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   365	17	10	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
    //   397	17	11	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   595	17	14	_livEnt15	Lnet/minecraft/world/entity/LivingEntity;
    //   549	105	13	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   474	183	10	_center	Lnet/minecraft/world/phys/Vec3;
    //   518	139	11	_entfound	Ljava/util/List;
    //   0	660	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	660	1	x	D
    //   0	660	3	y	D
    //   0	660	5	z	D
    //   0	660	7	entity	Lnet/minecraft/world/entity/Entity;
    //   10	650	8	cancel	Z
    //   13	647	9	target_entity	Lnet/minecraft/world/entity/Entity;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   518	139	11	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIDomainLogicProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */