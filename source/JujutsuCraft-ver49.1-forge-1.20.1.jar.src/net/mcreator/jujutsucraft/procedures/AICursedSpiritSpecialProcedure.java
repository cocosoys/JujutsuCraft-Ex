package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpiritSpecialProcedure {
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
    //   21: aload #7
    //   23: invokevirtual m_6084_ : ()Z
    //   26: ifeq -> 571
    //   29: aload_0
    //   30: dload_1
    //   31: dload_3
    //   32: dload #5
    //   34: aload #7
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   39: aload #7
    //   41: instanceof net/minecraft/world/entity/LivingEntity
    //   44: ifeq -> 65
    //   47: aload #7
    //   49: checkcast net/minecraft/world/entity/LivingEntity
    //   52: astore #17
    //   54: aload #17
    //   56: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   59: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   62: ifne -> 113
    //   65: aload #7
    //   67: instanceof net/minecraft/world/entity/LivingEntity
    //   70: ifeq -> 113
    //   73: aload #7
    //   75: checkcast net/minecraft/world/entity/LivingEntity
    //   78: astore #18
    //   80: aload #18
    //   82: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   85: invokevirtual m_5776_ : ()Z
    //   88: ifne -> 113
    //   91: aload #18
    //   93: new net/minecraft/world/effect/MobEffectInstance
    //   96: dup
    //   97: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   100: ldc 2147483647
    //   102: bipush #10
    //   104: iconst_0
    //   105: iconst_0
    //   106: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   109: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   112: pop
    //   113: aload #7
    //   115: instanceof net/minecraft/world/entity/LivingEntity
    //   118: ifeq -> 139
    //   121: aload #7
    //   123: checkcast net/minecraft/world/entity/LivingEntity
    //   126: astore #17
    //   128: aload #17
    //   130: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   133: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   136: ifne -> 186
    //   139: aload #7
    //   141: instanceof net/minecraft/world/entity/LivingEntity
    //   144: ifeq -> 186
    //   147: aload #7
    //   149: checkcast net/minecraft/world/entity/LivingEntity
    //   152: astore #18
    //   154: aload #18
    //   156: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   159: invokevirtual m_5776_ : ()Z
    //   162: ifne -> 186
    //   165: aload #18
    //   167: new net/minecraft/world/effect/MobEffectInstance
    //   170: dup
    //   171: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   174: ldc 2147483647
    //   176: iconst_3
    //   177: iconst_0
    //   178: iconst_0
    //   179: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   182: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   185: pop
    //   186: aload #7
    //   188: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   191: ldc 'skill'
    //   193: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   196: dconst_1
    //   197: dcmpl
    //   198: ifne -> 214
    //   201: aload_0
    //   202: dload_1
    //   203: dload_3
    //   204: dload #5
    //   206: aload #7
    //   208: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   211: goto -> 571
    //   214: aload #7
    //   216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   219: ldc 'skill'
    //   221: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   224: ldc2_w 2.0
    //   227: dcmpl
    //   228: ifne -> 244
    //   231: aload_0
    //   232: dload_1
    //   233: dload_3
    //   234: dload #5
    //   236: aload #7
    //   238: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   241: goto -> 571
    //   244: aload #7
    //   246: instanceof net/minecraft/world/entity/Mob
    //   249: ifeq -> 267
    //   252: aload #7
    //   254: checkcast net/minecraft/world/entity/Mob
    //   257: astore #17
    //   259: aload #17
    //   261: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   264: goto -> 268
    //   267: aconst_null
    //   268: instanceof net/minecraft/world/entity/LivingEntity
    //   271: ifeq -> 560
    //   274: aload #7
    //   276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   279: ldc 'cnt_x'
    //   281: aload #7
    //   283: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   286: ldc 'cnt_x'
    //   288: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   291: dconst_1
    //   292: dadd
    //   293: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   296: aload #7
    //   298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   301: ldc 'cnt_x'
    //   303: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   306: ldc2_w 10.0
    //   309: dcmpl
    //   310: ifle -> 571
    //   313: aload #7
    //   315: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   318: ldc 'skill'
    //   320: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   323: dconst_0
    //   324: dcmpl
    //   325: ifne -> 571
    //   328: aload #7
    //   330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   333: ldc 'cnt_x'
    //   335: dconst_0
    //   336: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   339: aload #7
    //   341: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   344: aload #7
    //   346: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   349: dstore #15
    //   351: aload #7
    //   353: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   356: ifeq -> 422
    //   359: dload #15
    //   361: ldc2_w 16.0
    //   364: dcmpg
    //   365: ifge -> 382
    //   368: invokestatic random : ()D
    //   371: ldc2_w 0.7
    //   374: dcmpg
    //   375: ifge -> 382
    //   378: dconst_1
    //   379: goto -> 385
    //   382: ldc2_w 2.0
    //   385: dstore #9
    //   387: dload #9
    //   389: dconst_1
    //   390: dcmpl
    //   391: ifne -> 405
    //   394: dconst_0
    //   395: dstore #13
    //   397: ldc2_w 75.0
    //   400: dstore #11
    //   402: goto -> 422
    //   405: dload #9
    //   407: ldc2_w 2.0
    //   410: dcmpl
    //   411: ifne -> 422
    //   414: dconst_0
    //   415: dstore #13
    //   417: ldc2_w 75.0
    //   420: dstore #11
    //   422: dload #9
    //   424: dconst_0
    //   425: dcmpl
    //   426: ifle -> 551
    //   429: aload #7
    //   431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   434: ldc 'skill'
    //   436: dload #9
    //   438: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   441: aload #7
    //   443: instanceof net/minecraft/world/entity/LivingEntity
    //   446: ifeq -> 495
    //   449: aload #7
    //   451: checkcast net/minecraft/world/entity/LivingEntity
    //   454: astore #18
    //   456: aload #18
    //   458: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   461: invokevirtual m_5776_ : ()Z
    //   464: ifne -> 495
    //   467: aload #18
    //   469: new net/minecraft/world/effect/MobEffectInstance
    //   472: dup
    //   473: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   476: invokevirtual get : ()Ljava/lang/Object;
    //   479: checkcast net/minecraft/world/effect/MobEffect
    //   482: dload #11
    //   484: d2i
    //   485: iconst_0
    //   486: iconst_0
    //   487: iconst_0
    //   488: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   491: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   494: pop
    //   495: aload #7
    //   497: instanceof net/minecraft/world/entity/LivingEntity
    //   500: ifeq -> 548
    //   503: aload #7
    //   505: checkcast net/minecraft/world/entity/LivingEntity
    //   508: astore #18
    //   510: aload #18
    //   512: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   515: invokevirtual m_5776_ : ()Z
    //   518: ifne -> 548
    //   521: aload #18
    //   523: new net/minecraft/world/effect/MobEffectInstance
    //   526: dup
    //   527: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   530: invokevirtual get : ()Ljava/lang/Object;
    //   533: checkcast net/minecraft/world/effect/MobEffect
    //   536: ldc 2147483647
    //   538: iconst_0
    //   539: iconst_0
    //   540: iconst_0
    //   541: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   544: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   547: pop
    //   548: goto -> 571
    //   551: aload_0
    //   552: aload #7
    //   554: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   557: goto -> 571
    //   560: aload #7
    //   562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   565: ldc 'cnt_x'
    //   567: dconst_0
    //   568: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   571: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 15
    //   #20	-> 18
    //   #21	-> 21
    //   #22	-> 29
    //   #23	-> 39
    //   #24	-> 65
    //   #25	-> 91
    //   #27	-> 113
    //   #28	-> 139
    //   #29	-> 165
    //   #31	-> 186
    //   #32	-> 201
    //   #33	-> 214
    //   #34	-> 231
    //   #36	-> 244
    //   #37	-> 274
    //   #38	-> 296
    //   #39	-> 328
    //   #40	-> 339
    //   #41	-> 344
    //   #42	-> 351
    //   #43	-> 359
    //   #44	-> 387
    //   #45	-> 394
    //   #46	-> 397
    //   #47	-> 405
    //   #48	-> 414
    //   #49	-> 417
    //   #52	-> 422
    //   #53	-> 429
    //   #54	-> 441
    //   #55	-> 467
    //   #56	-> 495
    //   #57	-> 521
    //   #59	-> 551
    //   #63	-> 560
    //   #67	-> 571
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   54	11	17	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   80	33	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   128	11	17	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   154	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   259	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   456	39	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   510	38	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	572	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	572	1	x	D
    //   0	572	3	y	D
    //   0	572	5	z	D
    //   0	572	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	563	8	tamamo_no_mae	Z
    //   12	560	9	rnd	D
    //   15	557	11	tick	D
    //   18	554	13	lv	D
    //   21	551	15	distance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpiritSpecialProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */