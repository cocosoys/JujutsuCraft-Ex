package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit19Procedure {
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
    //   27: dconst_0
    //   28: dstore #21
    //   30: dconst_0
    //   31: dstore #23
    //   33: aload #7
    //   35: invokevirtual m_6084_ : ()Z
    //   38: ifeq -> 647
    //   41: aload_0
    //   42: dload_1
    //   43: dload_3
    //   44: dload #5
    //   46: aload #7
    //   48: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   51: aload #7
    //   53: instanceof net/minecraft/world/entity/LivingEntity
    //   56: ifeq -> 77
    //   59: aload #7
    //   61: checkcast net/minecraft/world/entity/LivingEntity
    //   64: astore #25
    //   66: aload #25
    //   68: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   71: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   74: ifne -> 125
    //   77: aload #7
    //   79: instanceof net/minecraft/world/entity/LivingEntity
    //   82: ifeq -> 125
    //   85: aload #7
    //   87: checkcast net/minecraft/world/entity/LivingEntity
    //   90: astore #26
    //   92: aload #26
    //   94: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   97: invokevirtual m_5776_ : ()Z
    //   100: ifne -> 125
    //   103: aload #26
    //   105: new net/minecraft/world/effect/MobEffectInstance
    //   108: dup
    //   109: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   112: ldc 2147483647
    //   114: bipush #9
    //   116: iconst_0
    //   117: iconst_0
    //   118: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   121: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   124: pop
    //   125: aload #7
    //   127: instanceof net/minecraft/world/entity/LivingEntity
    //   130: ifeq -> 151
    //   133: aload #7
    //   135: checkcast net/minecraft/world/entity/LivingEntity
    //   138: astore #25
    //   140: aload #25
    //   142: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   145: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   148: ifne -> 198
    //   151: aload #7
    //   153: instanceof net/minecraft/world/entity/LivingEntity
    //   156: ifeq -> 198
    //   159: aload #7
    //   161: checkcast net/minecraft/world/entity/LivingEntity
    //   164: astore #26
    //   166: aload #26
    //   168: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   171: invokevirtual m_5776_ : ()Z
    //   174: ifne -> 198
    //   177: aload #26
    //   179: new net/minecraft/world/effect/MobEffectInstance
    //   182: dup
    //   183: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   186: ldc 2147483647
    //   188: iconst_2
    //   189: iconst_0
    //   190: iconst_0
    //   191: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   194: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   197: pop
    //   198: aload #7
    //   200: instanceof net/minecraft/world/entity/Mob
    //   203: ifeq -> 221
    //   206: aload #7
    //   208: checkcast net/minecraft/world/entity/Mob
    //   211: astore #25
    //   213: aload #25
    //   215: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   218: goto -> 222
    //   221: aconst_null
    //   222: instanceof net/minecraft/world/entity/LivingEntity
    //   225: ifeq -> 564
    //   228: aload #7
    //   230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   233: ldc 'cnt_target'
    //   235: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   238: ldc2_w 6.0
    //   241: dcmpl
    //   242: ifle -> 564
    //   245: aload #7
    //   247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   250: ldc 'cnt_x'
    //   252: aload #7
    //   254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   257: ldc 'cnt_x'
    //   259: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   262: dconst_1
    //   263: dadd
    //   264: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   267: aload #7
    //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   272: ldc 'cnt_x2'
    //   274: aload #7
    //   276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   279: ldc 'cnt_x2'
    //   281: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   284: dconst_1
    //   285: dadd
    //   286: dconst_0
    //   287: invokestatic max : (DD)D
    //   290: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   293: aload #7
    //   295: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   298: ldc 'cnt_x2'
    //   300: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   303: ldc2_w 60.0
    //   306: drem
    //   307: ldc2_w 40.0
    //   310: dcmpl
    //   311: ifne -> 336
    //   314: aload #7
    //   316: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade19Entity
    //   319: ifeq -> 336
    //   322: aload #7
    //   324: checkcast net/mcreator/jujutsucraft/entity/CursedSpiritGrade19Entity
    //   327: astore #26
    //   329: aload #26
    //   331: ldc 'cursedspirit1_9_2'
    //   333: invokevirtual setTexture : (Ljava/lang/String;)V
    //   336: aload #7
    //   338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   341: ldc 'cnt_x'
    //   343: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   346: ldc2_w 10.0
    //   349: dcmpl
    //   350: ifle -> 647
    //   353: aload #7
    //   355: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   358: ldc 'skill'
    //   360: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   363: dconst_0
    //   364: dcmpl
    //   365: ifne -> 647
    //   368: aload #7
    //   370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   373: ldc 'cnt_x'
    //   375: dconst_1
    //   376: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   379: aload #7
    //   381: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   384: aload #7
    //   386: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   389: istore #8
    //   391: aload #7
    //   393: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   396: dstore #15
    //   398: iload #8
    //   400: ifeq -> 555
    //   403: dload #15
    //   405: ldc2_w 3.0
    //   408: dcmpl
    //   409: ifle -> 555
    //   412: invokestatic random : ()D
    //   415: ldc2_w 0.25
    //   418: dcmpg
    //   419: ifge -> 555
    //   422: dconst_0
    //   423: dstore #13
    //   425: ldc2_w 100.0
    //   428: dstore #11
    //   430: aload #7
    //   432: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   435: ldc 'skill'
    //   437: ldc2_w 153.0
    //   440: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   443: aload #7
    //   445: instanceof net/minecraft/world/entity/LivingEntity
    //   448: ifeq -> 496
    //   451: aload #7
    //   453: checkcast net/minecraft/world/entity/LivingEntity
    //   456: astore #26
    //   458: aload #26
    //   460: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   463: invokevirtual m_5776_ : ()Z
    //   466: ifne -> 496
    //   469: aload #26
    //   471: new net/minecraft/world/effect/MobEffectInstance
    //   474: dup
    //   475: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   478: invokevirtual get : ()Ljava/lang/Object;
    //   481: checkcast net/minecraft/world/effect/MobEffect
    //   484: ldc 2147483647
    //   486: iconst_0
    //   487: iconst_0
    //   488: iconst_0
    //   489: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   492: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   495: pop
    //   496: aload #7
    //   498: instanceof net/minecraft/world/entity/LivingEntity
    //   501: ifeq -> 552
    //   504: aload #7
    //   506: checkcast net/minecraft/world/entity/LivingEntity
    //   509: astore #26
    //   511: aload #26
    //   513: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   516: invokevirtual m_5776_ : ()Z
    //   519: ifne -> 552
    //   522: aload #26
    //   524: new net/minecraft/world/effect/MobEffectInstance
    //   527: dup
    //   528: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   531: invokevirtual get : ()Ljava/lang/Object;
    //   534: checkcast net/minecraft/world/effect/MobEffect
    //   537: dload #11
    //   539: d2i
    //   540: dload #13
    //   542: d2i
    //   543: iconst_0
    //   544: iconst_0
    //   545: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   548: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   551: pop
    //   552: goto -> 647
    //   555: aload_0
    //   556: aload #7
    //   558: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   561: goto -> 647
    //   564: aload #7
    //   566: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   569: ldc 'cnt_x'
    //   571: dconst_0
    //   572: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   575: aload #7
    //   577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   580: ldc 'cnt_x2'
    //   582: aload #7
    //   584: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   587: ldc 'cnt_x2'
    //   589: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   592: dconst_1
    //   593: dsub
    //   594: dconst_0
    //   595: invokestatic min : (DD)D
    //   598: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   601: aload #7
    //   603: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   606: ldc 'cnt_x2'
    //   608: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   611: invokestatic abs : (D)D
    //   614: ldc2_w 60.0
    //   617: drem
    //   618: ldc2_w 40.0
    //   621: dcmpl
    //   622: ifne -> 647
    //   625: aload #7
    //   627: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade19Entity
    //   630: ifeq -> 647
    //   633: aload #7
    //   635: checkcast net/mcreator/jujutsucraft/entity/CursedSpiritGrade19Entity
    //   638: astore #26
    //   640: aload #26
    //   642: ldc 'cursedspirit1_9'
    //   644: invokevirtual setTexture : (Ljava/lang/String;)V
    //   647: return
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
    //   #27	-> 41
    //   #28	-> 51
    //   #29	-> 77
    //   #30	-> 103
    //   #32	-> 125
    //   #33	-> 151
    //   #34	-> 177
    //   #36	-> 198
    //   #37	-> 245
    //   #38	-> 267
    //   #39	-> 293
    //   #40	-> 314
    //   #41	-> 329
    //   #43	-> 336
    //   #44	-> 368
    //   #45	-> 379
    //   #46	-> 384
    //   #47	-> 391
    //   #48	-> 398
    //   #49	-> 422
    //   #50	-> 425
    //   #51	-> 430
    //   #52	-> 443
    //   #53	-> 469
    //   #54	-> 496
    //   #55	-> 522
    //   #57	-> 555
    //   #61	-> 564
    //   #62	-> 575
    //   #63	-> 601
    //   #64	-> 625
    //   #65	-> 640
    //   #69	-> 647
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   66	11	25	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   92	33	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   140	11	25	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   166	32	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   213	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   329	7	26	animatable	Lnet/mcreator/jujutsucraft/entity/CursedSpiritGrade19Entity;
    //   458	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   511	41	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   640	7	26	animatable	Lnet/mcreator/jujutsucraft/entity/CursedSpiritGrade19Entity;
    //   0	648	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	648	1	x	D
    //   0	648	3	y	D
    //   0	648	5	z	D
    //   0	648	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	639	8	logicStart	Z
    //   12	636	9	rnd	D
    //   15	633	11	tick	D
    //   18	630	13	level	D
    //   21	627	15	distance	D
    //   24	624	17	pitch	D
    //   27	621	19	pitch_cal	D
    //   30	618	21	yaw	D
    //   33	615	23	yaw_cal	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit19Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */