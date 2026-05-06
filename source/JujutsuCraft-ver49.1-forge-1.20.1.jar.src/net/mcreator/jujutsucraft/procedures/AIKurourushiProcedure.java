package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIKurourushiProcedure {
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
    //   15: aload #7
    //   17: invokevirtual m_6084_ : ()Z
    //   20: ifeq -> 573
    //   23: aload_0
    //   24: dload_1
    //   25: dload_3
    //   26: dload #5
    //   28: aload #7
    //   30: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   33: aload #7
    //   35: instanceof net/minecraft/world/entity/LivingEntity
    //   38: ifeq -> 59
    //   41: aload #7
    //   43: checkcast net/minecraft/world/entity/LivingEntity
    //   46: astore #14
    //   48: aload #14
    //   50: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   53: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   56: ifne -> 107
    //   59: aload #7
    //   61: instanceof net/minecraft/world/entity/LivingEntity
    //   64: ifeq -> 107
    //   67: aload #7
    //   69: checkcast net/minecraft/world/entity/LivingEntity
    //   72: astore #15
    //   74: aload #15
    //   76: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   79: invokevirtual m_5776_ : ()Z
    //   82: ifne -> 107
    //   85: aload #15
    //   87: new net/minecraft/world/effect/MobEffectInstance
    //   90: dup
    //   91: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   94: ldc 2147483647
    //   96: bipush #12
    //   98: iconst_0
    //   99: iconst_0
    //   100: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   103: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   106: pop
    //   107: aload #7
    //   109: instanceof net/minecraft/world/entity/LivingEntity
    //   112: ifeq -> 133
    //   115: aload #7
    //   117: checkcast net/minecraft/world/entity/LivingEntity
    //   120: astore #14
    //   122: aload #14
    //   124: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   127: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   130: ifne -> 180
    //   133: aload #7
    //   135: instanceof net/minecraft/world/entity/LivingEntity
    //   138: ifeq -> 180
    //   141: aload #7
    //   143: checkcast net/minecraft/world/entity/LivingEntity
    //   146: astore #15
    //   148: aload #15
    //   150: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   153: invokevirtual m_5776_ : ()Z
    //   156: ifne -> 180
    //   159: aload #15
    //   161: new net/minecraft/world/effect/MobEffectInstance
    //   164: dup
    //   165: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   168: ldc 2147483647
    //   170: iconst_3
    //   171: iconst_0
    //   172: iconst_0
    //   173: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   176: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   179: pop
    //   180: aload #7
    //   182: instanceof net/minecraft/world/entity/Mob
    //   185: ifeq -> 203
    //   188: aload #7
    //   190: checkcast net/minecraft/world/entity/Mob
    //   193: astore #14
    //   195: aload #14
    //   197: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   200: goto -> 204
    //   203: aconst_null
    //   204: instanceof net/minecraft/world/entity/LivingEntity
    //   207: ifeq -> 562
    //   210: aload #7
    //   212: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   215: ldc 'cnt_x'
    //   217: aload #7
    //   219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   222: ldc 'cnt_x'
    //   224: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   227: dconst_1
    //   228: dadd
    //   229: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   232: aload #7
    //   234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   237: ldc 'cnt_x'
    //   239: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   242: ldc2_w 10.0
    //   245: dcmpl
    //   246: ifle -> 573
    //   249: aload #7
    //   251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   254: ldc 'skill'
    //   256: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   259: dconst_0
    //   260: dcmpl
    //   261: ifne -> 573
    //   264: aload #7
    //   266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   269: ldc 'cnt_x'
    //   271: dconst_0
    //   272: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   275: aload #7
    //   277: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   280: aload #7
    //   282: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   285: ifeq -> 420
    //   288: aload #7
    //   290: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   293: dstore #12
    //   295: invokestatic random : ()D
    //   298: ldc2_w 0.3
    //   301: dcmpg
    //   302: ifge -> 327
    //   305: dload #12
    //   307: ldc2_w 12.0
    //   310: dcmpg
    //   311: ifge -> 327
    //   314: ldc2_w 5.0
    //   317: dstore #8
    //   319: ldc2_w 50.0
    //   322: dstore #10
    //   324: goto -> 420
    //   327: invokestatic random : ()D
    //   330: ldc2_w 0.3
    //   333: dcmpg
    //   334: ifge -> 359
    //   337: dload #12
    //   339: ldc2_w 6.0
    //   342: dcmpl
    //   343: ifle -> 359
    //   346: ldc2_w 6.0
    //   349: dstore #8
    //   351: ldc2_w 75.0
    //   354: dstore #10
    //   356: goto -> 420
    //   359: invokestatic random : ()D
    //   362: ldc2_w 0.2
    //   365: dcmpg
    //   366: ifge -> 391
    //   369: dload #12
    //   371: ldc2_w 6.0
    //   374: dcmpl
    //   375: ifle -> 391
    //   378: ldc2_w 7.0
    //   381: dstore #8
    //   383: ldc2_w 100.0
    //   386: dstore #10
    //   388: goto -> 420
    //   391: invokestatic random : ()D
    //   394: ldc2_w 0.4
    //   397: dcmpg
    //   398: ifge -> 420
    //   401: dload #12
    //   403: ldc2_w 24.0
    //   406: dcmpg
    //   407: ifge -> 420
    //   410: ldc2_w 8.0
    //   413: dstore #8
    //   415: ldc2_w 50.0
    //   418: dstore #10
    //   420: dload #8
    //   422: dconst_0
    //   423: dcmpl
    //   424: ifle -> 553
    //   427: aload #7
    //   429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   432: ldc 'skill'
    //   434: ldc2_w 2300.0
    //   437: dload #8
    //   439: dadd
    //   440: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   443: aload #7
    //   445: instanceof net/minecraft/world/entity/LivingEntity
    //   448: ifeq -> 497
    //   451: aload #7
    //   453: checkcast net/minecraft/world/entity/LivingEntity
    //   456: astore #15
    //   458: aload #15
    //   460: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   463: invokevirtual m_5776_ : ()Z
    //   466: ifne -> 497
    //   469: aload #15
    //   471: new net/minecraft/world/effect/MobEffectInstance
    //   474: dup
    //   475: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   478: invokevirtual get : ()Ljava/lang/Object;
    //   481: checkcast net/minecraft/world/effect/MobEffect
    //   484: dload #10
    //   486: d2i
    //   487: iconst_0
    //   488: iconst_0
    //   489: iconst_0
    //   490: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   493: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   496: pop
    //   497: aload #7
    //   499: instanceof net/minecraft/world/entity/LivingEntity
    //   502: ifeq -> 550
    //   505: aload #7
    //   507: checkcast net/minecraft/world/entity/LivingEntity
    //   510: astore #15
    //   512: aload #15
    //   514: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   517: invokevirtual m_5776_ : ()Z
    //   520: ifne -> 550
    //   523: aload #15
    //   525: new net/minecraft/world/effect/MobEffectInstance
    //   528: dup
    //   529: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   532: invokevirtual get : ()Ljava/lang/Object;
    //   535: checkcast net/minecraft/world/effect/MobEffect
    //   538: ldc 2147483647
    //   540: iconst_0
    //   541: iconst_0
    //   542: iconst_0
    //   543: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   546: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   549: pop
    //   550: goto -> 573
    //   553: aload_0
    //   554: aload #7
    //   556: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   559: goto -> 573
    //   562: aload #7
    //   564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   567: ldc 'cnt_x'
    //   569: dconst_0
    //   570: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   573: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 15
    //   #20	-> 23
    //   #21	-> 33
    //   #22	-> 59
    //   #23	-> 85
    //   #25	-> 107
    //   #26	-> 133
    //   #27	-> 159
    //   #29	-> 180
    //   #30	-> 210
    //   #31	-> 232
    //   #32	-> 264
    //   #33	-> 275
    //   #34	-> 280
    //   #35	-> 288
    //   #36	-> 295
    //   #37	-> 314
    //   #38	-> 319
    //   #39	-> 327
    //   #40	-> 346
    //   #41	-> 351
    //   #42	-> 359
    //   #43	-> 378
    //   #44	-> 383
    //   #45	-> 391
    //   #46	-> 410
    //   #47	-> 415
    //   #50	-> 420
    //   #51	-> 427
    //   #52	-> 443
    //   #53	-> 469
    //   #54	-> 497
    //   #55	-> 523
    //   #57	-> 553
    //   #61	-> 562
    //   #64	-> 573
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   48	11	14	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   74	33	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   122	11	14	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   148	32	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   195	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   458	39	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   512	38	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	574	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	574	1	x	D
    //   0	574	3	y	D
    //   0	574	5	z	D
    //   0	574	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	565	8	rnd	D
    //   12	562	10	tick	D
    //   15	559	12	distance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIKurourushiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */