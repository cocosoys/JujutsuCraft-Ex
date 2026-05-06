package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit013Procedure {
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
    //   24: aload #7
    //   26: invokevirtual m_6084_ : ()Z
    //   29: ifeq -> 570
    //   32: aload_0
    //   33: dload_1
    //   34: dload_3
    //   35: dload #5
    //   37: aload #7
    //   39: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   42: aload #7
    //   44: instanceof net/minecraft/world/entity/LivingEntity
    //   47: ifeq -> 68
    //   50: aload #7
    //   52: checkcast net/minecraft/world/entity/LivingEntity
    //   55: astore #19
    //   57: aload #19
    //   59: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   62: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   65: ifne -> 116
    //   68: aload #7
    //   70: instanceof net/minecraft/world/entity/LivingEntity
    //   73: ifeq -> 116
    //   76: aload #7
    //   78: checkcast net/minecraft/world/entity/LivingEntity
    //   81: astore #20
    //   83: aload #20
    //   85: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   88: invokevirtual m_5776_ : ()Z
    //   91: ifne -> 116
    //   94: aload #20
    //   96: new net/minecraft/world/effect/MobEffectInstance
    //   99: dup
    //   100: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   103: ldc 2147483647
    //   105: bipush #12
    //   107: iconst_0
    //   108: iconst_0
    //   109: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   112: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   115: pop
    //   116: aload #7
    //   118: instanceof net/minecraft/world/entity/LivingEntity
    //   121: ifeq -> 142
    //   124: aload #7
    //   126: checkcast net/minecraft/world/entity/LivingEntity
    //   129: astore #19
    //   131: aload #19
    //   133: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   136: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   139: ifne -> 189
    //   142: aload #7
    //   144: instanceof net/minecraft/world/entity/LivingEntity
    //   147: ifeq -> 189
    //   150: aload #7
    //   152: checkcast net/minecraft/world/entity/LivingEntity
    //   155: astore #20
    //   157: aload #20
    //   159: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   162: invokevirtual m_5776_ : ()Z
    //   165: ifne -> 189
    //   168: aload #20
    //   170: new net/minecraft/world/effect/MobEffectInstance
    //   173: dup
    //   174: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   177: ldc 2147483647
    //   179: iconst_3
    //   180: iconst_0
    //   181: iconst_0
    //   182: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   185: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   188: pop
    //   189: aload #7
    //   191: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   194: ldc 'skill'
    //   196: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   199: dconst_1
    //   200: dcmpl
    //   201: ifne -> 213
    //   204: aload_0
    //   205: aload #7
    //   207: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   210: goto -> 570
    //   213: aload #7
    //   215: instanceof net/minecraft/world/entity/Mob
    //   218: ifeq -> 236
    //   221: aload #7
    //   223: checkcast net/minecraft/world/entity/Mob
    //   226: astore #19
    //   228: aload #19
    //   230: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   233: goto -> 237
    //   236: aconst_null
    //   237: instanceof net/minecraft/world/entity/LivingEntity
    //   240: ifeq -> 559
    //   243: aload #7
    //   245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   248: ldc 'cnt_x'
    //   250: aload #7
    //   252: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   255: ldc 'cnt_x'
    //   257: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   260: dconst_1
    //   261: dadd
    //   262: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   265: aload #7
    //   267: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   270: ldc 'cnt_x'
    //   272: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   275: ldc2_w 10.0
    //   278: dcmpl
    //   279: ifle -> 570
    //   282: aload #7
    //   284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   287: ldc 'skill'
    //   289: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   292: dconst_0
    //   293: dcmpl
    //   294: ifne -> 570
    //   297: aload #7
    //   299: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   302: ldc 'cnt_x'
    //   304: dconst_0
    //   305: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   308: aload #7
    //   310: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   313: aload #7
    //   315: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   318: dstore #9
    //   320: aload #7
    //   322: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   325: istore #8
    //   327: iload #8
    //   329: ifeq -> 353
    //   332: invokestatic random : ()D
    //   335: ldc2_w 0.1
    //   338: dcmpg
    //   339: ifge -> 353
    //   342: dconst_1
    //   343: dstore #13
    //   345: dconst_0
    //   346: dstore #15
    //   348: ldc2_w 75.0
    //   351: dstore #17
    //   353: dload #13
    //   355: dconst_0
    //   356: dcmpl
    //   357: ifle -> 550
    //   360: aload #7
    //   362: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   365: ldc 'skill'
    //   367: dload #13
    //   369: invokestatic round : (D)J
    //   372: l2d
    //   373: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   376: aload #7
    //   378: instanceof net/minecraft/world/entity/LivingEntity
    //   381: ifeq -> 429
    //   384: aload #7
    //   386: checkcast net/minecraft/world/entity/LivingEntity
    //   389: astore #20
    //   391: aload #20
    //   393: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   396: invokevirtual m_5776_ : ()Z
    //   399: ifne -> 429
    //   402: aload #20
    //   404: new net/minecraft/world/effect/MobEffectInstance
    //   407: dup
    //   408: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   411: invokevirtual get : ()Ljava/lang/Object;
    //   414: checkcast net/minecraft/world/effect/MobEffect
    //   417: ldc 2147483647
    //   419: iconst_0
    //   420: iconst_0
    //   421: iconst_0
    //   422: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   425: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   428: pop
    //   429: dload #11
    //   431: dconst_0
    //   432: dcmpl
    //   433: ifle -> 493
    //   436: aload #7
    //   438: instanceof net/minecraft/world/entity/LivingEntity
    //   441: ifeq -> 490
    //   444: aload #7
    //   446: checkcast net/minecraft/world/entity/LivingEntity
    //   449: astore #20
    //   451: aload #20
    //   453: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   456: invokevirtual m_5776_ : ()Z
    //   459: ifne -> 490
    //   462: aload #20
    //   464: new net/minecraft/world/effect/MobEffectInstance
    //   467: dup
    //   468: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   471: invokevirtual get : ()Ljava/lang/Object;
    //   474: checkcast net/minecraft/world/effect/MobEffect
    //   477: dload #17
    //   479: d2i
    //   480: iconst_0
    //   481: iconst_0
    //   482: iconst_0
    //   483: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   486: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   489: pop
    //   490: goto -> 570
    //   493: aload #7
    //   495: instanceof net/minecraft/world/entity/LivingEntity
    //   498: ifeq -> 547
    //   501: aload #7
    //   503: checkcast net/minecraft/world/entity/LivingEntity
    //   506: astore #20
    //   508: aload #20
    //   510: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   513: invokevirtual m_5776_ : ()Z
    //   516: ifne -> 547
    //   519: aload #20
    //   521: new net/minecraft/world/effect/MobEffectInstance
    //   524: dup
    //   525: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   528: invokevirtual get : ()Ljava/lang/Object;
    //   531: checkcast net/minecraft/world/effect/MobEffect
    //   534: dload #17
    //   536: d2i
    //   537: iconst_0
    //   538: iconst_0
    //   539: iconst_0
    //   540: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   543: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   546: pop
    //   547: goto -> 570
    //   550: aload_0
    //   551: aload #7
    //   553: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   556: goto -> 570
    //   559: aload #7
    //   561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   564: ldc 'cnt_x'
    //   566: dconst_0
    //   567: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   570: return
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
    //   #22	-> 24
    //   #23	-> 32
    //   #24	-> 42
    //   #25	-> 68
    //   #26	-> 94
    //   #28	-> 116
    //   #29	-> 142
    //   #30	-> 168
    //   #32	-> 189
    //   #33	-> 204
    //   #35	-> 213
    //   #36	-> 243
    //   #37	-> 265
    //   #38	-> 297
    //   #39	-> 308
    //   #40	-> 313
    //   #41	-> 320
    //   #42	-> 327
    //   #43	-> 342
    //   #44	-> 345
    //   #45	-> 348
    //   #47	-> 353
    //   #48	-> 360
    //   #49	-> 376
    //   #50	-> 402
    //   #51	-> 429
    //   #52	-> 436
    //   #53	-> 462
    //   #55	-> 493
    //   #56	-> 519
    //   #59	-> 550
    //   #63	-> 559
    //   #67	-> 570
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   57	11	19	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   83	33	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   131	11	19	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   157	32	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   228	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   391	38	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   451	39	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   508	39	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	571	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	571	1	x	D
    //   0	571	3	y	D
    //   0	571	5	z	D
    //   0	571	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	562	8	logicStart	Z
    //   12	559	9	distance	D
    //   15	556	11	level	D
    //   18	553	13	rnd	D
    //   21	550	15	lv	D
    //   24	547	17	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit013Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */