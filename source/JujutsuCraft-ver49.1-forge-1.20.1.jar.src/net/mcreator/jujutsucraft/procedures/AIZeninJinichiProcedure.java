package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.entity.EntityEyeRantaEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIZeninJinichiProcedure {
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
    //   18: aconst_null
    //   19: astore #16
    //   21: aload #7
    //   23: invokevirtual m_6084_ : ()Z
    //   26: ifeq -> 751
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
    //   102: bipush #11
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
    //   188: instanceof net/minecraft/world/entity/Mob
    //   191: ifeq -> 209
    //   194: aload #7
    //   196: checkcast net/minecraft/world/entity/Mob
    //   199: astore #17
    //   201: aload #17
    //   203: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   206: goto -> 210
    //   209: aconst_null
    //   210: astore #16
    //   212: aload #16
    //   214: instanceof net/minecraft/world/entity/LivingEntity
    //   217: ifeq -> 740
    //   220: aload #7
    //   222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   225: ldc 'cnt_x'
    //   227: aload #7
    //   229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   232: ldc 'cnt_x'
    //   234: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   237: dconst_1
    //   238: dadd
    //   239: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   242: aload #7
    //   244: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   247: ldc 'cnt_x'
    //   249: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   252: ldc2_w 10.0
    //   255: dcmpl
    //   256: ifle -> 751
    //   259: aload #7
    //   261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   264: ldc 'skill'
    //   266: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   269: dconst_0
    //   270: dcmpl
    //   271: ifne -> 751
    //   274: aload #7
    //   276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   279: ldc 'cnt_x'
    //   281: dconst_0
    //   282: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   285: aload #7
    //   287: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   290: aload #7
    //   292: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   295: ifeq -> 731
    //   298: invokestatic random : ()D
    //   301: ldc2_w 0.75
    //   304: dcmpg
    //   305: ifge -> 731
    //   308: aload #7
    //   310: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   313: dstore #14
    //   315: aload #16
    //   317: instanceof net/minecraft/world/entity/LivingEntity
    //   320: ifeq -> 367
    //   323: aload #16
    //   325: checkcast net/minecraft/world/entity/LivingEntity
    //   328: astore #17
    //   330: aload #17
    //   332: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   335: invokevirtual get : ()Ljava/lang/Object;
    //   338: checkcast net/minecraft/world/effect/MobEffect
    //   341: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   344: ifeq -> 367
    //   347: aload #17
    //   349: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   352: invokevirtual get : ()Ljava/lang/Object;
    //   355: checkcast net/minecraft/world/effect/MobEffect
    //   358: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   361: invokevirtual m_19564_ : ()I
    //   364: goto -> 368
    //   367: iconst_0
    //   368: iconst_1
    //   369: if_icmpge -> 404
    //   372: aload #16
    //   374: instanceof net/minecraft/world/entity/LivingEntity
    //   377: ifeq -> 469
    //   380: aload #16
    //   382: checkcast net/minecraft/world/entity/LivingEntity
    //   385: astore #18
    //   387: aload #18
    //   389: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   392: invokevirtual get : ()Ljava/lang/Object;
    //   395: checkcast net/minecraft/world/effect/MobEffect
    //   398: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   401: ifeq -> 469
    //   404: aload_0
    //   405: ldc net/mcreator/jujutsucraft/entity/EntityEyeRantaEntity
    //   407: new net/minecraft/world/phys/Vec3
    //   410: dup
    //   411: aload #16
    //   413: invokevirtual m_20185_ : ()D
    //   416: aload #16
    //   418: invokevirtual m_20186_ : ()D
    //   421: aload #16
    //   423: invokevirtual m_20189_ : ()D
    //   426: invokespecial <init> : (DDD)V
    //   429: ldc2_w 2.0
    //   432: ldc2_w 2.0
    //   435: ldc2_w 2.0
    //   438: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
    //   441: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   446: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   451: invokeinterface isEmpty : ()Z
    //   456: ifne -> 469
    //   459: ldc2_w 7.0
    //   462: dstore #8
    //   464: ldc2_w 250.0
    //   467: dstore #10
    //   469: dload #8
    //   471: dconst_0
    //   472: dcmpl
    //   473: ifne -> 599
    //   476: iconst_0
    //   477: istore #17
    //   479: iload #17
    //   481: sipush #256
    //   484: if_icmpge -> 599
    //   487: ldc2_w 4.0
    //   490: invokestatic random : ()D
    //   493: ldc2_w 7.0
    //   496: dmul
    //   497: invokestatic ceil : (D)D
    //   500: dadd
    //   501: invokestatic round : (D)J
    //   504: l2d
    //   505: dstore #8
    //   507: dconst_0
    //   508: dstore #12
    //   510: dload #8
    //   512: ldc2_w 5.0
    //   515: dcmpl
    //   516: ifne -> 527
    //   519: ldc2_w 50.0
    //   522: dstore #10
    //   524: goto -> 599
    //   527: dload #8
    //   529: ldc2_w 6.0
    //   532: dcmpl
    //   533: ifne -> 544
    //   536: ldc2_w 50.0
    //   539: dstore #10
    //   541: goto -> 599
    //   544: dload #8
    //   546: ldc2_w 7.0
    //   549: dcmpl
    //   550: ifne -> 570
    //   553: ldc2_w 250.0
    //   556: dstore #10
    //   558: dload #14
    //   560: ldc2_w 32.0
    //   563: dcmpl
    //   564: ifle -> 599
    //   567: goto -> 593
    //   570: dload #8
    //   572: ldc2_w 8.0
    //   575: dcmpl
    //   576: ifne -> 593
    //   579: ldc2_w 100.0
    //   582: dstore #10
    //   584: dload #14
    //   586: ldc2_w 12.0
    //   589: dcmpl
    //   590: ifle -> 599
    //   593: iinc #17, 1
    //   596: goto -> 479
    //   599: aload #7
    //   601: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   604: ldc 'skill'
    //   606: ldc2_w 2200.0
    //   609: dload #8
    //   611: dadd
    //   612: invokestatic round : (D)J
    //   615: l2d
    //   616: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   619: aload #7
    //   621: instanceof net/minecraft/world/entity/LivingEntity
    //   624: ifeq -> 672
    //   627: aload #7
    //   629: checkcast net/minecraft/world/entity/LivingEntity
    //   632: astore #17
    //   634: aload #17
    //   636: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   639: invokevirtual m_5776_ : ()Z
    //   642: ifne -> 672
    //   645: aload #17
    //   647: new net/minecraft/world/effect/MobEffectInstance
    //   650: dup
    //   651: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   654: invokevirtual get : ()Ljava/lang/Object;
    //   657: checkcast net/minecraft/world/effect/MobEffect
    //   660: ldc 2147483647
    //   662: iconst_0
    //   663: iconst_0
    //   664: iconst_0
    //   665: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   668: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   671: pop
    //   672: aload #7
    //   674: instanceof net/minecraft/world/entity/LivingEntity
    //   677: ifeq -> 728
    //   680: aload #7
    //   682: checkcast net/minecraft/world/entity/LivingEntity
    //   685: astore #17
    //   687: aload #17
    //   689: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   692: invokevirtual m_5776_ : ()Z
    //   695: ifne -> 728
    //   698: aload #17
    //   700: new net/minecraft/world/effect/MobEffectInstance
    //   703: dup
    //   704: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   707: invokevirtual get : ()Ljava/lang/Object;
    //   710: checkcast net/minecraft/world/effect/MobEffect
    //   713: dload #10
    //   715: d2i
    //   716: dload #12
    //   718: d2i
    //   719: iconst_0
    //   720: iconst_0
    //   721: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   724: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   727: pop
    //   728: goto -> 751
    //   731: aload_0
    //   732: aload #7
    //   734: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   737: goto -> 751
    //   740: aload #7
    //   742: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   745: ldc 'cnt_x'
    //   747: dconst_0
    //   748: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   751: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 5
    //   #19	-> 6
    //   #20	-> 9
    //   #21	-> 12
    //   #22	-> 15
    //   #23	-> 18
    //   #24	-> 21
    //   #25	-> 29
    //   #26	-> 39
    //   #27	-> 65
    //   #28	-> 91
    //   #30	-> 113
    //   #31	-> 139
    //   #32	-> 165
    //   #34	-> 186
    //   #35	-> 212
    //   #36	-> 220
    //   #37	-> 242
    //   #38	-> 274
    //   #39	-> 285
    //   #40	-> 290
    //   #41	-> 308
    //   #42	-> 315
    //   #43	-> 380
    //   #44	-> 404
    //   #45	-> 459
    //   #46	-> 464
    //   #49	-> 469
    //   #50	-> 476
    //   #51	-> 487
    //   #52	-> 507
    //   #53	-> 510
    //   #54	-> 519
    //   #55	-> 527
    //   #56	-> 536
    //   #57	-> 544
    //   #58	-> 553
    //   #59	-> 558
    //   #60	-> 567
    //   #62	-> 570
    //   #63	-> 579
    //   #64	-> 584
    //   #50	-> 593
    //   #73	-> 599
    //   #74	-> 619
    //   #75	-> 645
    //   #76	-> 672
    //   #77	-> 698
    //   #79	-> 731
    //   #83	-> 740
    //   #86	-> 751
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   54	11	17	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   80	33	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   128	11	17	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   154	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   201	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   330	37	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   387	17	18	_livEnt13	Lnet/minecraft/world/entity/LivingEntity;
    //   479	120	17	index0	I
    //   634	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   687	41	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	752	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	752	1	x	D
    //   0	752	3	y	D
    //   0	752	5	z	D
    //   0	752	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	743	8	rnd	D
    //   12	740	10	tick	D
    //   15	737	12	level	D
    //   18	734	14	distance	D
    //   21	731	16	entity_target	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIZeninJinichiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */