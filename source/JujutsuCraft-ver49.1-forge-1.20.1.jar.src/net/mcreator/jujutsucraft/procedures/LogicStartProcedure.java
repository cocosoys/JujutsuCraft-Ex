package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class LogicStartProcedure {
  public static boolean execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 6
    //   4: iconst_0
    //   5: ireturn
    //   6: dconst_0
    //   7: dstore_1
    //   8: dconst_0
    //   9: dstore_3
    //   10: dconst_0
    //   11: dstore #5
    //   13: aload_0
    //   14: instanceof net/minecraft/world/entity/LivingEntity
    //   17: ifeq -> 45
    //   20: aload_0
    //   21: checkcast net/minecraft/world/entity/LivingEntity
    //   24: astore #7
    //   26: aload #7
    //   28: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   31: invokevirtual get : ()Ljava/lang/Object;
    //   34: checkcast net/minecraft/world/effect/MobEffect
    //   37: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   40: ifeq -> 45
    //   43: iconst_0
    //   44: ireturn
    //   45: aload_0
    //   46: instanceof net/minecraft/world/entity/player/Player
    //   49: ifeq -> 432
    //   52: aload_0
    //   53: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   56: aconst_null
    //   57: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   60: aconst_null
    //   61: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   64: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   67: astore #7
    //   69: aload #7
    //   71: getfield PlayerCurseTechnique : D
    //   74: dstore_1
    //   75: aload #7
    //   77: getfield PlayerCurseTechnique2 : D
    //   80: dstore_3
    //   81: aload #7
    //   83: getfield PlayerSelectCurseTechnique : D
    //   86: dstore #5
    //   88: dload_1
    //   89: dconst_0
    //   90: dcmpl
    //   91: ifne -> 96
    //   94: iconst_0
    //   95: ireturn
    //   96: dload #5
    //   98: ldc2_w 20.0
    //   101: dcmpl
    //   102: ifne -> 149
    //   105: aload_0
    //   106: instanceof net/minecraft/world/entity/LivingEntity
    //   109: ifeq -> 139
    //   112: aload_0
    //   113: checkcast net/minecraft/world/entity/LivingEntity
    //   116: astore #8
    //   118: aload #8
    //   120: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   123: invokevirtual get : ()Ljava/lang/Object;
    //   126: checkcast net/minecraft/world/effect/MobEffect
    //   129: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   132: ifeq -> 139
    //   135: iconst_1
    //   136: goto -> 140
    //   139: iconst_0
    //   140: ifne -> 147
    //   143: iconst_1
    //   144: goto -> 148
    //   147: iconst_0
    //   148: ireturn
    //   149: dload #5
    //   151: ldc2_w 21.0
    //   154: dcmpl
    //   155: ifne -> 160
    //   158: iconst_1
    //   159: ireturn
    //   160: aload #7
    //   162: getfield PhysicalAttack : Z
    //   165: ifeq -> 353
    //   168: dload #5
    //   170: ldc2_w 100.0
    //   173: drem
    //   174: dconst_0
    //   175: dcmpl
    //   176: iflt -> 282
    //   179: dload #5
    //   181: ldc2_w 100.0
    //   184: drem
    //   185: ldc2_w 2.0
    //   188: dcmpg
    //   189: ifgt -> 282
    //   192: aload_0
    //   193: instanceof net/minecraft/world/entity/LivingEntity
    //   196: ifeq -> 276
    //   199: aload_0
    //   200: checkcast net/minecraft/world/entity/LivingEntity
    //   203: astore #9
    //   205: aload #9
    //   207: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   210: invokevirtual get : ()Ljava/lang/Object;
    //   213: checkcast net/minecraft/world/effect/MobEffect
    //   216: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   219: ifeq -> 276
    //   222: aload_0
    //   223: instanceof net/minecraft/world/entity/LivingEntity
    //   226: ifeq -> 272
    //   229: aload_0
    //   230: checkcast net/minecraft/world/entity/LivingEntity
    //   233: astore #8
    //   235: aload #8
    //   237: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   240: invokevirtual get : ()Ljava/lang/Object;
    //   243: checkcast net/minecraft/world/effect/MobEffect
    //   246: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   249: ifeq -> 272
    //   252: aload #8
    //   254: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   257: invokevirtual get : ()Ljava/lang/Object;
    //   260: checkcast net/minecraft/world/effect/MobEffect
    //   263: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   266: invokevirtual m_19564_ : ()I
    //   269: goto -> 273
    //   272: iconst_0
    //   273: ifne -> 280
    //   276: iconst_1
    //   277: goto -> 281
    //   280: iconst_0
    //   281: ireturn
    //   282: dload_1
    //   283: ldc2_w 27.0
    //   286: dcmpl
    //   287: ifeq -> 298
    //   290: dload_3
    //   291: ldc2_w 27.0
    //   294: dcmpl
    //   295: ifne -> 309
    //   298: dload #5
    //   300: ldc2_w 19.0
    //   303: dcmpl
    //   304: ifne -> 309
    //   307: iconst_1
    //   308: ireturn
    //   309: aload_0
    //   310: instanceof net/minecraft/world/entity/LivingEntity
    //   313: ifeq -> 343
    //   316: aload_0
    //   317: checkcast net/minecraft/world/entity/LivingEntity
    //   320: astore #8
    //   322: aload #8
    //   324: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   327: invokevirtual get : ()Ljava/lang/Object;
    //   330: checkcast net/minecraft/world/effect/MobEffect
    //   333: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   336: ifeq -> 343
    //   339: iconst_1
    //   340: goto -> 344
    //   343: iconst_0
    //   344: ifne -> 351
    //   347: iconst_1
    //   348: goto -> 352
    //   351: iconst_0
    //   352: ireturn
    //   353: aload #7
    //   355: getfield PassiveTechnique : Z
    //   358: ifeq -> 370
    //   361: aload_0
    //   362: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   365: ifeq -> 370
    //   368: iconst_1
    //   369: ireturn
    //   370: aload_0
    //   371: instanceof net/minecraft/world/entity/LivingEntity
    //   374: ifeq -> 400
    //   377: aload_0
    //   378: checkcast net/minecraft/world/entity/LivingEntity
    //   381: astore #8
    //   383: aload #8
    //   385: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
    //   388: invokevirtual get : ()Ljava/lang/Object;
    //   391: checkcast net/minecraft/world/effect/MobEffect
    //   394: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   397: ifne -> 430
    //   400: aload_0
    //   401: instanceof net/minecraft/world/entity/LivingEntity
    //   404: ifeq -> 432
    //   407: aload_0
    //   408: checkcast net/minecraft/world/entity/LivingEntity
    //   411: astore #9
    //   413: aload #9
    //   415: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   418: invokevirtual get : ()Ljava/lang/Object;
    //   421: checkcast net/minecraft/world/effect/MobEffect
    //   424: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   427: ifeq -> 432
    //   430: iconst_0
    //   431: ireturn
    //   432: aload_0
    //   433: instanceof net/minecraft/world/entity/LivingEntity
    //   436: ifeq -> 464
    //   439: aload_0
    //   440: checkcast net/minecraft/world/entity/LivingEntity
    //   443: astore #7
    //   445: aload #7
    //   447: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   450: invokevirtual get : ()Ljava/lang/Object;
    //   453: checkcast net/minecraft/world/effect/MobEffect
    //   456: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   459: ifeq -> 464
    //   462: iconst_0
    //   463: ireturn
    //   464: aload_0
    //   465: instanceof net/minecraft/world/entity/LivingEntity
    //   468: ifeq -> 521
    //   471: aload_0
    //   472: checkcast net/minecraft/world/entity/LivingEntity
    //   475: astore #7
    //   477: aload #7
    //   479: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   482: invokevirtual get : ()Ljava/lang/Object;
    //   485: checkcast net/minecraft/world/effect/MobEffect
    //   488: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   491: ifeq -> 521
    //   494: aload_0
    //   495: instanceof net/minecraft/world/entity/player/Player
    //   498: ifeq -> 512
    //   501: dload_1
    //   502: ldc2_w 12.0
    //   505: dcmpl
    //   506: ifeq -> 521
    //   509: goto -> 519
    //   512: aload_0
    //   513: instanceof net/mcreator/jujutsucraft/entity/IshigoriRyuEntity
    //   516: ifne -> 521
    //   519: iconst_0
    //   520: ireturn
    //   521: aload_0
    //   522: instanceof net/minecraft/world/entity/LivingEntity
    //   525: ifeq -> 571
    //   528: aload_0
    //   529: checkcast net/minecraft/world/entity/LivingEntity
    //   532: astore #7
    //   534: aload #7
    //   536: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   539: invokevirtual get : ()Ljava/lang/Object;
    //   542: checkcast net/minecraft/world/effect/MobEffect
    //   545: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   548: ifeq -> 571
    //   551: aload #7
    //   553: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   556: invokevirtual get : ()Ljava/lang/Object;
    //   559: checkcast net/minecraft/world/effect/MobEffect
    //   562: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   565: invokevirtual m_19564_ : ()I
    //   568: goto -> 572
    //   571: iconst_0
    //   572: ifle -> 616
    //   575: aload_0
    //   576: instanceof net/minecraft/world/entity/LivingEntity
    //   579: ifeq -> 599
    //   582: aload_0
    //   583: checkcast net/minecraft/world/entity/LivingEntity
    //   586: astore #8
    //   588: aload #8
    //   590: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
    //   593: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   596: goto -> 602
    //   599: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   602: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   605: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.SUKUNA_BODY_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
    //   608: invokevirtual get : ()Ljava/lang/Object;
    //   611: if_acmpeq -> 616
    //   614: iconst_0
    //   615: ireturn
    //   616: iconst_1
    //   617: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 4
    //   #18	-> 6
    //   #19	-> 8
    //   #20	-> 10
    //   #21	-> 13
    //   #22	-> 43
    //   #24	-> 45
    //   #25	-> 52
    //   #26	-> 69
    //   #27	-> 75
    //   #28	-> 81
    //   #29	-> 88
    //   #30	-> 94
    //   #32	-> 96
    //   #33	-> 105
    //   #34	-> 149
    //   #35	-> 158
    //   #37	-> 160
    //   #38	-> 168
    //   #40	-> 192
    //   #39	-> 199
    //   #40	-> 222
    //   #39	-> 281
    //   #42	-> 282
    //   #43	-> 298
    //   #44	-> 307
    //   #48	-> 309
    //   #50	-> 353
    //   #51	-> 361
    //   #52	-> 368
    //   #55	-> 370
    //   #56	-> 407
    //   #57	-> 430
    //   #61	-> 432
    //   #62	-> 462
    //   #64	-> 464
    //   #65	-> 494
    //   #66	-> 519
    //   #69	-> 521
    //   #70	-> 575
    //   #71	-> 614
    //   #74	-> 616
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   26	19	7	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   118	21	8	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   235	37	8	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   205	71	9	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   280	1	9	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   322	21	8	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   383	17	8	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   413	17	9	_livEnt7	Lnet/minecraft/world/entity/LivingEntity;
    //   69	363	7	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   445	19	7	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   477	44	7	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
    //   534	37	7	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   588	11	8	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   0	618	0	entity	Lnet/minecraft/world/entity/Entity;
    //   8	610	1	CT1	D
    //   10	608	3	CT2	D
    //   13	605	5	selectCT	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicStartProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */