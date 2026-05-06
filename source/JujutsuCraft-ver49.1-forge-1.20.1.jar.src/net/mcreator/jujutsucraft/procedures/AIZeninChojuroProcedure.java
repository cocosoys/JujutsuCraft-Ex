package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIZeninChojuroProcedure {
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
    //   18: aload #7
    //   20: invokevirtual m_6084_ : ()Z
    //   23: ifeq -> 582
    //   26: aload_0
    //   27: dload_1
    //   28: dload_3
    //   29: dload #5
    //   31: aload #7
    //   33: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   36: aload #7
    //   38: instanceof net/minecraft/world/entity/LivingEntity
    //   41: ifeq -> 62
    //   44: aload #7
    //   46: checkcast net/minecraft/world/entity/LivingEntity
    //   49: astore #16
    //   51: aload #16
    //   53: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   56: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   59: ifne -> 110
    //   62: aload #7
    //   64: instanceof net/minecraft/world/entity/LivingEntity
    //   67: ifeq -> 110
    //   70: aload #7
    //   72: checkcast net/minecraft/world/entity/LivingEntity
    //   75: astore #17
    //   77: aload #17
    //   79: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   82: invokevirtual m_5776_ : ()Z
    //   85: ifne -> 110
    //   88: aload #17
    //   90: new net/minecraft/world/effect/MobEffectInstance
    //   93: dup
    //   94: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   97: ldc 2147483647
    //   99: bipush #11
    //   101: iconst_0
    //   102: iconst_0
    //   103: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   106: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   109: pop
    //   110: aload #7
    //   112: instanceof net/minecraft/world/entity/LivingEntity
    //   115: ifeq -> 136
    //   118: aload #7
    //   120: checkcast net/minecraft/world/entity/LivingEntity
    //   123: astore #16
    //   125: aload #16
    //   127: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   130: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   133: ifne -> 183
    //   136: aload #7
    //   138: instanceof net/minecraft/world/entity/LivingEntity
    //   141: ifeq -> 183
    //   144: aload #7
    //   146: checkcast net/minecraft/world/entity/LivingEntity
    //   149: astore #17
    //   151: aload #17
    //   153: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   156: invokevirtual m_5776_ : ()Z
    //   159: ifne -> 183
    //   162: aload #17
    //   164: new net/minecraft/world/effect/MobEffectInstance
    //   167: dup
    //   168: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   171: ldc 2147483647
    //   173: iconst_3
    //   174: iconst_0
    //   175: iconst_0
    //   176: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   179: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   182: pop
    //   183: aload #7
    //   185: instanceof net/minecraft/world/entity/Mob
    //   188: ifeq -> 206
    //   191: aload #7
    //   193: checkcast net/minecraft/world/entity/Mob
    //   196: astore #16
    //   198: aload #16
    //   200: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   203: goto -> 207
    //   206: aconst_null
    //   207: instanceof net/minecraft/world/entity/LivingEntity
    //   210: ifeq -> 571
    //   213: aload #7
    //   215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   218: ldc 'cnt_target'
    //   220: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   223: ldc2_w 7.0
    //   226: dcmpl
    //   227: ifle -> 571
    //   230: aload #7
    //   232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   235: ldc 'cnt_x'
    //   237: aload #7
    //   239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   242: ldc 'cnt_x'
    //   244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   247: dconst_1
    //   248: dadd
    //   249: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   252: aload #7
    //   254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   257: ldc 'cnt_x'
    //   259: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   262: ldc2_w 10.0
    //   265: dcmpl
    //   266: ifle -> 582
    //   269: aload #7
    //   271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   274: ldc 'skill'
    //   276: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   279: dconst_0
    //   280: dcmpl
    //   281: ifne -> 582
    //   284: aload #7
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: ldc 'cnt_x'
    //   291: dconst_0
    //   292: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   295: aload #7
    //   297: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   300: aload #7
    //   302: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   305: ifeq -> 562
    //   308: invokestatic random : ()D
    //   311: ldc2_w 0.4
    //   314: dcmpg
    //   315: ifge -> 562
    //   318: aload #7
    //   320: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   323: dstore #10
    //   325: iconst_0
    //   326: istore #17
    //   328: iload #17
    //   330: sipush #256
    //   333: if_icmpge -> 430
    //   336: ldc2_w 4.0
    //   339: invokestatic random : ()D
    //   342: ldc2_w 7.0
    //   345: dmul
    //   346: invokestatic ceil : (D)D
    //   349: dadd
    //   350: invokestatic round : (D)J
    //   353: l2d
    //   354: dstore #8
    //   356: dconst_0
    //   357: dstore #12
    //   359: dload #8
    //   361: ldc2_w 5.0
    //   364: dcmpl
    //   365: ifne -> 376
    //   368: ldc2_w 60.0
    //   371: dstore #14
    //   373: goto -> 430
    //   376: dload #8
    //   378: ldc2_w 9.0
    //   381: dcmpl
    //   382: ifne -> 415
    //   385: ldc2_w 175.0
    //   388: dstore #14
    //   390: invokestatic random : ()D
    //   393: ldc2_w 0.7
    //   396: dcmpg
    //   397: ifge -> 403
    //   400: goto -> 424
    //   403: dload #10
    //   405: ldc2_w 24.0
    //   408: dcmpl
    //   409: ifle -> 430
    //   412: goto -> 424
    //   415: dload #8
    //   417: ldc2_w 10.0
    //   420: dcmpl
    //   421: ifne -> 424
    //   424: iinc #17, 1
    //   427: goto -> 328
    //   430: aload #7
    //   432: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   435: ldc 'skill'
    //   437: ldc2_w 3200.0
    //   440: dload #8
    //   442: dadd
    //   443: invokestatic round : (D)J
    //   446: l2d
    //   447: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   450: aload #7
    //   452: instanceof net/minecraft/world/entity/LivingEntity
    //   455: ifeq -> 503
    //   458: aload #7
    //   460: checkcast net/minecraft/world/entity/LivingEntity
    //   463: astore #17
    //   465: aload #17
    //   467: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   470: invokevirtual m_5776_ : ()Z
    //   473: ifne -> 503
    //   476: aload #17
    //   478: new net/minecraft/world/effect/MobEffectInstance
    //   481: dup
    //   482: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   485: invokevirtual get : ()Ljava/lang/Object;
    //   488: checkcast net/minecraft/world/effect/MobEffect
    //   491: ldc 2147483647
    //   493: iconst_0
    //   494: iconst_0
    //   495: iconst_0
    //   496: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   499: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   502: pop
    //   503: aload #7
    //   505: instanceof net/minecraft/world/entity/LivingEntity
    //   508: ifeq -> 559
    //   511: aload #7
    //   513: checkcast net/minecraft/world/entity/LivingEntity
    //   516: astore #17
    //   518: aload #17
    //   520: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   523: invokevirtual m_5776_ : ()Z
    //   526: ifne -> 559
    //   529: aload #17
    //   531: new net/minecraft/world/effect/MobEffectInstance
    //   534: dup
    //   535: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   538: invokevirtual get : ()Ljava/lang/Object;
    //   541: checkcast net/minecraft/world/effect/MobEffect
    //   544: dload #14
    //   546: d2i
    //   547: dload #12
    //   549: d2i
    //   550: iconst_0
    //   551: iconst_0
    //   552: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   555: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   558: pop
    //   559: goto -> 582
    //   562: aload_0
    //   563: aload #7
    //   565: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   568: goto -> 582
    //   571: aload #7
    //   573: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   576: ldc 'cnt_x'
    //   578: dconst_0
    //   579: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   582: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 15
    //   #20	-> 18
    //   #21	-> 26
    //   #22	-> 36
    //   #23	-> 62
    //   #24	-> 88
    //   #26	-> 110
    //   #27	-> 136
    //   #28	-> 162
    //   #30	-> 183
    //   #31	-> 230
    //   #32	-> 252
    //   #33	-> 284
    //   #34	-> 295
    //   #35	-> 300
    //   #36	-> 318
    //   #37	-> 325
    //   #38	-> 336
    //   #39	-> 356
    //   #40	-> 359
    //   #41	-> 368
    //   #42	-> 376
    //   #43	-> 385
    //   #44	-> 390
    //   #45	-> 400
    //   #47	-> 403
    //   #48	-> 412
    //   #50	-> 415
    //   #37	-> 424
    //   #57	-> 430
    //   #58	-> 450
    //   #59	-> 476
    //   #60	-> 503
    //   #61	-> 529
    //   #63	-> 562
    //   #67	-> 571
    //   #70	-> 582
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   51	11	16	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   77	33	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   125	11	16	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   151	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   198	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   328	102	17	index0	I
    //   465	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   518	41	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	583	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	583	1	x	D
    //   0	583	3	y	D
    //   0	583	5	z	D
    //   0	583	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	574	8	rnd	D
    //   12	571	10	distance	D
    //   15	568	12	level	D
    //   18	565	14	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIZeninChojuroProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */