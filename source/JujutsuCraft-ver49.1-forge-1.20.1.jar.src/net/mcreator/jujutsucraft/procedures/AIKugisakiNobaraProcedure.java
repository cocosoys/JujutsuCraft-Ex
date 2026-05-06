package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIKugisakiNobaraProcedure {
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
    //   26: ifeq -> 742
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
    //   62: ifne -> 112
    //   65: aload #7
    //   67: instanceof net/minecraft/world/entity/LivingEntity
    //   70: ifeq -> 112
    //   73: aload #7
    //   75: checkcast net/minecraft/world/entity/LivingEntity
    //   78: astore #18
    //   80: aload #18
    //   82: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   85: invokevirtual m_5776_ : ()Z
    //   88: ifne -> 112
    //   91: aload #18
    //   93: new net/minecraft/world/effect/MobEffectInstance
    //   96: dup
    //   97: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   100: ldc 2147483647
    //   102: iconst_4
    //   103: iconst_0
    //   104: iconst_0
    //   105: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   108: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   111: pop
    //   112: aload #7
    //   114: instanceof net/minecraft/world/entity/LivingEntity
    //   117: ifeq -> 138
    //   120: aload #7
    //   122: checkcast net/minecraft/world/entity/LivingEntity
    //   125: astore #17
    //   127: aload #17
    //   129: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   132: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   135: ifne -> 185
    //   138: aload #7
    //   140: instanceof net/minecraft/world/entity/LivingEntity
    //   143: ifeq -> 185
    //   146: aload #7
    //   148: checkcast net/minecraft/world/entity/LivingEntity
    //   151: astore #18
    //   153: aload #18
    //   155: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   158: invokevirtual m_5776_ : ()Z
    //   161: ifne -> 185
    //   164: aload #18
    //   166: new net/minecraft/world/effect/MobEffectInstance
    //   169: dup
    //   170: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   173: ldc 2147483647
    //   175: iconst_1
    //   176: iconst_0
    //   177: iconst_0
    //   178: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   181: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   184: pop
    //   185: aload #7
    //   187: instanceof net/minecraft/world/entity/Mob
    //   190: ifeq -> 208
    //   193: aload #7
    //   195: checkcast net/minecraft/world/entity/Mob
    //   198: astore #17
    //   200: aload #17
    //   202: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   205: goto -> 209
    //   208: aconst_null
    //   209: instanceof net/minecraft/world/entity/LivingEntity
    //   212: ifeq -> 731
    //   215: aload #7
    //   217: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   220: ldc 'cnt_x'
    //   222: aload #7
    //   224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   227: ldc 'cnt_x'
    //   229: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   232: dconst_1
    //   233: dadd
    //   234: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   237: aload #7
    //   239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   242: ldc 'cnt_x'
    //   244: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   247: ldc2_w 10.0
    //   250: dcmpl
    //   251: ifle -> 742
    //   254: aload #7
    //   256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   259: ldc 'skill'
    //   261: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   264: dconst_0
    //   265: dcmpl
    //   266: ifne -> 742
    //   269: aload #7
    //   271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   274: ldc 'cnt_x'
    //   276: ldc2_w -10.0
    //   279: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   282: aload #7
    //   284: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   287: aload #7
    //   289: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   292: dstore #11
    //   294: aload #7
    //   296: instanceof net/minecraft/world/entity/LivingEntity
    //   299: ifeq -> 326
    //   302: aload #7
    //   304: checkcast net/minecraft/world/entity/LivingEntity
    //   307: astore #18
    //   309: aload #18
    //   311: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   314: invokevirtual get : ()Ljava/lang/Object;
    //   317: checkcast net/minecraft/world/effect/MobEffect
    //   320: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   323: ifne -> 384
    //   326: dload #11
    //   328: ldc2_w 3.0
    //   331: dcmpl
    //   332: ifle -> 384
    //   335: dload #11
    //   337: ldc2_w 24.0
    //   340: dcmpg
    //   341: ifge -> 384
    //   344: aload #7
    //   346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   349: ldc 'cnt_nail'
    //   351: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   354: ldc2_w 5.0
    //   357: dcmpg
    //   358: ifge -> 384
    //   361: invokestatic random : ()D
    //   364: ldc2_w 0.5
    //   367: dcmpg
    //   368: ifge -> 384
    //   371: ldc2_w 5.0
    //   374: dstore #9
    //   376: dconst_1
    //   377: dstore #13
    //   379: ldc2_w 3.0
    //   382: dstore #15
    //   384: aload #7
    //   386: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   389: ifeq -> 428
    //   392: ldc2_w 0.75
    //   395: aload #7
    //   397: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   400: ldc 'cnt_nail'
    //   402: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   405: invokestatic pow : (DD)D
    //   408: invokestatic random : ()D
    //   411: dcmpg
    //   412: ifge -> 428
    //   415: ldc2_w 6.0
    //   418: dstore #9
    //   420: dconst_0
    //   421: dstore #13
    //   423: ldc2_w 50.0
    //   426: dstore #15
    //   428: dload #9
    //   430: dconst_0
    //   431: dcmpl
    //   432: ifle -> 722
    //   435: dload #9
    //   437: ldc2_w 5.0
    //   440: dcmpl
    //   441: ifne -> 495
    //   444: aload #7
    //   446: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   449: ldc 'cnt_x'
    //   451: aload #7
    //   453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   456: ldc 'cnt_x'
    //   458: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   461: ldc2_w 6.0
    //   464: invokestatic max : (DD)D
    //   467: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   470: aload #7
    //   472: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   475: ldc 'cnt_nail'
    //   477: aload #7
    //   479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   482: ldc 'cnt_nail'
    //   484: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   487: dconst_1
    //   488: dadd
    //   489: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   492: goto -> 532
    //   495: dload #9
    //   497: ldc2_w 6.0
    //   500: dcmpl
    //   501: ifne -> 532
    //   504: aload #7
    //   506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   509: ldc 'cnt_nail'
    //   511: aload #7
    //   513: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   516: ldc 'cnt_nail'
    //   518: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   521: ldc2_w 10.0
    //   524: dsub
    //   525: dconst_0
    //   526: invokestatic max : (DD)D
    //   529: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   532: aload #7
    //   534: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   537: ldc 'skill'
    //   539: ldc2_w 3400.0
    //   542: dload #9
    //   544: dadd
    //   545: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   548: dload #13
    //   550: dconst_0
    //   551: dcmpl
    //   552: ifle -> 612
    //   555: aload #7
    //   557: instanceof net/minecraft/world/entity/LivingEntity
    //   560: ifeq -> 609
    //   563: aload #7
    //   565: checkcast net/minecraft/world/entity/LivingEntity
    //   568: astore #18
    //   570: aload #18
    //   572: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   575: invokevirtual m_5776_ : ()Z
    //   578: ifne -> 609
    //   581: aload #18
    //   583: new net/minecraft/world/effect/MobEffectInstance
    //   586: dup
    //   587: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   590: invokevirtual get : ()Ljava/lang/Object;
    //   593: checkcast net/minecraft/world/effect/MobEffect
    //   596: dload #15
    //   598: d2i
    //   599: iconst_0
    //   600: iconst_0
    //   601: iconst_0
    //   602: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   605: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   608: pop
    //   609: goto -> 666
    //   612: aload #7
    //   614: instanceof net/minecraft/world/entity/LivingEntity
    //   617: ifeq -> 666
    //   620: aload #7
    //   622: checkcast net/minecraft/world/entity/LivingEntity
    //   625: astore #18
    //   627: aload #18
    //   629: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   632: invokevirtual m_5776_ : ()Z
    //   635: ifne -> 666
    //   638: aload #18
    //   640: new net/minecraft/world/effect/MobEffectInstance
    //   643: dup
    //   644: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   647: invokevirtual get : ()Ljava/lang/Object;
    //   650: checkcast net/minecraft/world/effect/MobEffect
    //   653: dload #15
    //   655: d2i
    //   656: iconst_0
    //   657: iconst_0
    //   658: iconst_0
    //   659: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   662: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   665: pop
    //   666: aload #7
    //   668: instanceof net/minecraft/world/entity/LivingEntity
    //   671: ifeq -> 719
    //   674: aload #7
    //   676: checkcast net/minecraft/world/entity/LivingEntity
    //   679: astore #18
    //   681: aload #18
    //   683: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   686: invokevirtual m_5776_ : ()Z
    //   689: ifne -> 719
    //   692: aload #18
    //   694: new net/minecraft/world/effect/MobEffectInstance
    //   697: dup
    //   698: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   701: invokevirtual get : ()Ljava/lang/Object;
    //   704: checkcast net/minecraft/world/effect/MobEffect
    //   707: ldc 2147483647
    //   709: iconst_0
    //   710: iconst_0
    //   711: iconst_0
    //   712: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   715: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   718: pop
    //   719: goto -> 742
    //   722: aload_0
    //   723: aload #7
    //   725: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   728: goto -> 742
    //   731: aload #7
    //   733: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   736: ldc 'cnt_x'
    //   738: dconst_0
    //   739: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   742: return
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
    //   #27	-> 112
    //   #28	-> 138
    //   #29	-> 164
    //   #31	-> 185
    //   #32	-> 215
    //   #33	-> 237
    //   #34	-> 269
    //   #35	-> 282
    //   #36	-> 287
    //   #37	-> 294
    //   #38	-> 326
    //   #39	-> 344
    //   #40	-> 361
    //   #41	-> 371
    //   #42	-> 376
    //   #43	-> 379
    //   #48	-> 384
    //   #49	-> 392
    //   #50	-> 415
    //   #51	-> 420
    //   #52	-> 423
    //   #55	-> 428
    //   #56	-> 435
    //   #57	-> 444
    //   #58	-> 470
    //   #59	-> 495
    //   #60	-> 504
    //   #62	-> 532
    //   #63	-> 548
    //   #64	-> 555
    //   #65	-> 581
    //   #67	-> 612
    //   #68	-> 638
    //   #70	-> 666
    //   #71	-> 692
    //   #73	-> 722
    //   #77	-> 731
    //   #80	-> 742
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   54	11	17	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   80	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   127	11	17	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   153	32	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   200	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   309	17	18	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   570	39	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   627	39	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   681	38	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	743	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	743	1	x	D
    //   0	743	3	y	D
    //   0	743	5	z	D
    //   0	743	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	734	8	weapon	Z
    //   12	731	9	rnd	D
    //   15	728	11	distance	D
    //   18	725	13	level	D
    //   21	722	15	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIKugisakiNobaraProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */