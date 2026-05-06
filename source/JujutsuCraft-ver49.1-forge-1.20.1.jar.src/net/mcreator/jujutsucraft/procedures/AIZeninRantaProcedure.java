package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIZeninRantaProcedure {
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
    //   23: ifeq -> 459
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
    //   99: bipush #10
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
    //   173: iconst_2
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
    //   210: ifeq -> 448
    //   213: aload #7
    //   215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   218: ldc 'cnt_x'
    //   220: aload #7
    //   222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   225: ldc 'cnt_x'
    //   227: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   230: dconst_1
    //   231: dadd
    //   232: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   235: aload #7
    //   237: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   240: ldc 'cnt_x'
    //   242: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   245: ldc2_w 10.0
    //   248: dcmpl
    //   249: ifle -> 459
    //   252: aload #7
    //   254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   257: ldc 'skill'
    //   259: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   262: dconst_0
    //   263: dcmpl
    //   264: ifne -> 459
    //   267: aload #7
    //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   272: ldc 'cnt_x'
    //   274: dconst_0
    //   275: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   278: aload #7
    //   280: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   283: aload #7
    //   285: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   288: dstore #10
    //   290: aload #7
    //   292: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   295: ifeq -> 439
    //   298: dload #10
    //   300: ldc2_w 32.0
    //   303: dcmpg
    //   304: ifge -> 439
    //   307: ldc2_w 4610.0
    //   310: dstore #8
    //   312: ldc2_w 125.0
    //   315: dstore #14
    //   317: aload #7
    //   319: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   322: ldc 'skill'
    //   324: dload #8
    //   326: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   329: aload #7
    //   331: instanceof net/minecraft/world/entity/LivingEntity
    //   334: ifeq -> 382
    //   337: aload #7
    //   339: checkcast net/minecraft/world/entity/LivingEntity
    //   342: astore #17
    //   344: aload #17
    //   346: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   349: invokevirtual m_5776_ : ()Z
    //   352: ifne -> 382
    //   355: aload #17
    //   357: new net/minecraft/world/effect/MobEffectInstance
    //   360: dup
    //   361: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   364: invokevirtual get : ()Ljava/lang/Object;
    //   367: checkcast net/minecraft/world/effect/MobEffect
    //   370: ldc 2147483647
    //   372: iconst_0
    //   373: iconst_0
    //   374: iconst_0
    //   375: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   378: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   381: pop
    //   382: aload #7
    //   384: instanceof net/minecraft/world/entity/LivingEntity
    //   387: ifeq -> 436
    //   390: aload #7
    //   392: checkcast net/minecraft/world/entity/LivingEntity
    //   395: astore #17
    //   397: aload #17
    //   399: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   402: invokevirtual m_5776_ : ()Z
    //   405: ifne -> 436
    //   408: aload #17
    //   410: new net/minecraft/world/effect/MobEffectInstance
    //   413: dup
    //   414: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   417: invokevirtual get : ()Ljava/lang/Object;
    //   420: checkcast net/minecraft/world/effect/MobEffect
    //   423: dload #14
    //   425: d2i
    //   426: iconst_0
    //   427: iconst_0
    //   428: iconst_0
    //   429: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   432: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   435: pop
    //   436: goto -> 459
    //   439: aload_0
    //   440: aload #7
    //   442: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   445: goto -> 459
    //   448: aload #7
    //   450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   453: ldc 'cnt_x'
    //   455: dconst_0
    //   456: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   459: aload #7
    //   461: instanceof net/mcreator/jujutsucraft/entity/ZeninRantaEntity
    //   464: ifeq -> 609
    //   467: aload #7
    //   469: checkcast net/mcreator/jujutsucraft/entity/ZeninRantaEntity
    //   472: astore #16
    //   474: aload #16
    //   476: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   479: getstatic net/mcreator/jujutsucraft/entity/ZeninRantaEntity.DATA_damaged : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   482: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   485: checkcast java/lang/Boolean
    //   488: invokevirtual booleanValue : ()Z
    //   491: ifeq -> 609
    //   494: aload #7
    //   496: instanceof net/minecraft/world/entity/LivingEntity
    //   499: ifeq -> 517
    //   502: aload #7
    //   504: checkcast net/minecraft/world/entity/LivingEntity
    //   507: astore #17
    //   509: aload #17
    //   511: invokevirtual m_21223_ : ()F
    //   514: goto -> 519
    //   517: ldc -1.0
    //   519: f2d
    //   520: aload #7
    //   522: instanceof net/minecraft/world/entity/LivingEntity
    //   525: ifeq -> 543
    //   528: aload #7
    //   530: checkcast net/minecraft/world/entity/LivingEntity
    //   533: astore #18
    //   535: aload #18
    //   537: invokevirtual m_21233_ : ()F
    //   540: goto -> 545
    //   543: ldc -1.0
    //   545: f2d
    //   546: ldc2_w 0.6
    //   549: dmul
    //   550: dcmpl
    //   551: ifle -> 721
    //   554: aload #7
    //   556: instanceof net/mcreator/jujutsucraft/entity/ZeninRantaEntity
    //   559: ifeq -> 584
    //   562: aload #7
    //   564: checkcast net/mcreator/jujutsucraft/entity/ZeninRantaEntity
    //   567: astore #19
    //   569: aload #19
    //   571: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   574: getstatic net/mcreator/jujutsucraft/entity/ZeninRantaEntity.DATA_damaged : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   577: iconst_0
    //   578: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   581: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   584: aload #7
    //   586: instanceof net/mcreator/jujutsucraft/entity/ZeninRantaEntity
    //   589: ifeq -> 606
    //   592: aload #7
    //   594: checkcast net/mcreator/jujutsucraft/entity/ZeninRantaEntity
    //   597: astore #19
    //   599: aload #19
    //   601: ldc 'zenin_ranta'
    //   603: invokevirtual setTexture : (Ljava/lang/String;)V
    //   606: goto -> 721
    //   609: aload #7
    //   611: instanceof net/minecraft/world/entity/LivingEntity
    //   614: ifeq -> 632
    //   617: aload #7
    //   619: checkcast net/minecraft/world/entity/LivingEntity
    //   622: astore #17
    //   624: aload #17
    //   626: invokevirtual m_21223_ : ()F
    //   629: goto -> 634
    //   632: ldc -1.0
    //   634: f2d
    //   635: aload #7
    //   637: instanceof net/minecraft/world/entity/LivingEntity
    //   640: ifeq -> 658
    //   643: aload #7
    //   645: checkcast net/minecraft/world/entity/LivingEntity
    //   648: astore #18
    //   650: aload #18
    //   652: invokevirtual m_21233_ : ()F
    //   655: goto -> 660
    //   658: ldc -1.0
    //   660: f2d
    //   661: ldc2_w 0.3
    //   664: dmul
    //   665: dcmpg
    //   666: ifge -> 721
    //   669: aload #7
    //   671: instanceof net/mcreator/jujutsucraft/entity/ZeninRantaEntity
    //   674: ifeq -> 699
    //   677: aload #7
    //   679: checkcast net/mcreator/jujutsucraft/entity/ZeninRantaEntity
    //   682: astore #19
    //   684: aload #19
    //   686: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   689: getstatic net/mcreator/jujutsucraft/entity/ZeninRantaEntity.DATA_damaged : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   692: iconst_1
    //   693: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   696: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   699: aload #7
    //   701: instanceof net/mcreator/jujutsucraft/entity/ZeninRantaEntity
    //   704: ifeq -> 721
    //   707: aload #7
    //   709: checkcast net/mcreator/jujutsucraft/entity/ZeninRantaEntity
    //   712: astore #19
    //   714: aload #19
    //   716: ldc 'zenin_ranta2'
    //   718: invokevirtual setTexture : (Ljava/lang/String;)V
    //   721: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #15	-> 0
    //   #16	-> 5
    //   #17	-> 6
    //   #18	-> 9
    //   #19	-> 12
    //   #20	-> 15
    //   #21	-> 18
    //   #22	-> 26
    //   #23	-> 36
    //   #24	-> 62
    //   #25	-> 88
    //   #27	-> 110
    //   #28	-> 136
    //   #29	-> 162
    //   #31	-> 183
    //   #32	-> 213
    //   #33	-> 235
    //   #34	-> 267
    //   #35	-> 278
    //   #36	-> 283
    //   #37	-> 290
    //   #38	-> 307
    //   #39	-> 312
    //   #40	-> 317
    //   #41	-> 329
    //   #42	-> 355
    //   #43	-> 382
    //   #44	-> 408
    //   #46	-> 439
    //   #50	-> 448
    //   #53	-> 459
    //   #54	-> 494
    //   #55	-> 554
    //   #56	-> 569
    //   #57	-> 584
    //   #58	-> 599
    //   #61	-> 609
    //   #62	-> 669
    //   #63	-> 684
    //   #64	-> 699
    //   #65	-> 714
    //   #68	-> 721
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   51	11	16	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   77	33	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   125	11	16	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   151	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   198	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   344	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   397	39	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   509	8	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   535	8	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   569	15	19	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/ZeninRantaEntity;
    //   599	7	19	animatable	Lnet/mcreator/jujutsucraft/entity/ZeninRantaEntity;
    //   474	135	16	_datEntL16	Lnet/mcreator/jujutsucraft/entity/ZeninRantaEntity;
    //   624	8	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   650	8	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   684	15	19	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/ZeninRantaEntity;
    //   714	7	19	animatable	Lnet/mcreator/jujutsucraft/entity/ZeninRantaEntity;
    //   0	722	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	722	1	x	D
    //   0	722	3	y	D
    //   0	722	5	z	D
    //   0	722	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	713	8	rnd	D
    //   12	710	10	distance	D
    //   15	707	12	level	D
    //   18	704	14	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIZeninRantaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */