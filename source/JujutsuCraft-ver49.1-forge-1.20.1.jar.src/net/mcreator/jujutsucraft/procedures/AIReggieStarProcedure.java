package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIReggieStarProcedure {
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
    //   20: ifeq -> 610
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
    //   207: ifeq -> 599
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
    //   246: ifle -> 610
    //   249: aload #7
    //   251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   254: ldc 'skill'
    //   256: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   259: dconst_0
    //   260: dcmpl
    //   261: ifne -> 610
    //   264: aload #7
    //   266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   269: ldc 'cnt_x'
    //   271: dconst_0
    //   272: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   275: aload #7
    //   277: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   280: aload #7
    //   282: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   285: ifeq -> 590
    //   288: aload #7
    //   290: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   293: ldc2_w 4.0
    //   296: dcmpl
    //   297: ifle -> 590
    //   300: invokestatic random : ()D
    //   303: ldc2_w 0.7
    //   306: dcmpg
    //   307: ifge -> 323
    //   310: ldc2_w 5.0
    //   313: dstore #8
    //   315: ldc2_w 25.0
    //   318: dstore #10
    //   320: goto -> 356
    //   323: invokestatic random : ()D
    //   326: ldc2_w 0.7
    //   329: dcmpg
    //   330: ifge -> 346
    //   333: ldc2_w 10.0
    //   336: dstore #8
    //   338: ldc2_w 100.0
    //   341: dstore #10
    //   343: goto -> 356
    //   346: ldc2_w 11.0
    //   349: dstore #8
    //   351: ldc2_w 150.0
    //   354: dstore #10
    //   356: aload #7
    //   358: instanceof net/minecraft/world/entity/LivingEntity
    //   361: ifeq -> 379
    //   364: aload #7
    //   366: checkcast net/minecraft/world/entity/LivingEntity
    //   369: astore #15
    //   371: aload #15
    //   373: invokevirtual m_21223_ : ()F
    //   376: goto -> 381
    //   379: ldc -1.0
    //   381: f2d
    //   382: aload #7
    //   384: instanceof net/minecraft/world/entity/LivingEntity
    //   387: ifeq -> 405
    //   390: aload #7
    //   392: checkcast net/minecraft/world/entity/LivingEntity
    //   395: astore #16
    //   397: aload #16
    //   399: invokevirtual m_21233_ : ()F
    //   402: goto -> 407
    //   405: ldc -1.0
    //   407: f2d
    //   408: ldc2_w 0.5
    //   411: dmul
    //   412: dcmpg
    //   413: ifgt -> 453
    //   416: aload #7
    //   418: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   421: ldc 'flag1'
    //   423: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   426: ifne -> 464
    //   429: aload #7
    //   431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   434: ldc 'flag1'
    //   436: iconst_1
    //   437: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   440: ldc2_w 15.0
    //   443: dstore #8
    //   445: ldc2_w 300.0
    //   448: dstore #10
    //   450: goto -> 464
    //   453: aload #7
    //   455: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   458: ldc 'flag1'
    //   460: iconst_0
    //   461: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   464: aload #7
    //   466: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   469: ldc 'skill'
    //   471: ldc2_w 4400.0
    //   474: dload #8
    //   476: dadd
    //   477: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   480: aload #7
    //   482: instanceof net/minecraft/world/entity/LivingEntity
    //   485: ifeq -> 534
    //   488: aload #7
    //   490: checkcast net/minecraft/world/entity/LivingEntity
    //   493: astore #15
    //   495: aload #15
    //   497: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   500: invokevirtual m_5776_ : ()Z
    //   503: ifne -> 534
    //   506: aload #15
    //   508: new net/minecraft/world/effect/MobEffectInstance
    //   511: dup
    //   512: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   515: invokevirtual get : ()Ljava/lang/Object;
    //   518: checkcast net/minecraft/world/effect/MobEffect
    //   521: dload #10
    //   523: d2i
    //   524: iconst_0
    //   525: iconst_0
    //   526: iconst_0
    //   527: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   530: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   533: pop
    //   534: aload #7
    //   536: instanceof net/minecraft/world/entity/LivingEntity
    //   539: ifeq -> 587
    //   542: aload #7
    //   544: checkcast net/minecraft/world/entity/LivingEntity
    //   547: astore #15
    //   549: aload #15
    //   551: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   554: invokevirtual m_5776_ : ()Z
    //   557: ifne -> 587
    //   560: aload #15
    //   562: new net/minecraft/world/effect/MobEffectInstance
    //   565: dup
    //   566: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   569: invokevirtual get : ()Ljava/lang/Object;
    //   572: checkcast net/minecraft/world/effect/MobEffect
    //   575: ldc 2147483647
    //   577: iconst_0
    //   578: iconst_0
    //   579: iconst_0
    //   580: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   583: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   586: pop
    //   587: goto -> 610
    //   590: aload_0
    //   591: aload #7
    //   593: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   596: goto -> 610
    //   599: aload #7
    //   601: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   604: ldc 'cnt_x'
    //   606: dconst_0
    //   607: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   610: return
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
    //   #35	-> 300
    //   #36	-> 310
    //   #37	-> 315
    //   #39	-> 323
    //   #40	-> 333
    //   #41	-> 338
    //   #43	-> 346
    //   #44	-> 351
    //   #47	-> 356
    //   #48	-> 416
    //   #49	-> 429
    //   #50	-> 440
    //   #51	-> 445
    //   #54	-> 453
    //   #56	-> 464
    //   #57	-> 480
    //   #58	-> 506
    //   #59	-> 534
    //   #60	-> 560
    //   #62	-> 590
    //   #66	-> 599
    //   #69	-> 610
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   48	11	14	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   74	33	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   122	11	14	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   148	32	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   195	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   371	8	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   397	8	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   495	39	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   549	38	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	611	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	611	1	x	D
    //   0	611	3	y	D
    //   0	611	5	z	D
    //   0	611	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	602	8	rnd	D
    //   12	599	10	tick	D
    //   15	596	12	level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIReggieStarProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */