package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIZeninNaoyaProcedure {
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
    //   20: ifeq -> 608
    //   23: aload_0
    //   24: dload_1
    //   25: dload_3
    //   26: dload #5
    //   28: aload #7
    //   30: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   33: aload #7
    //   35: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   38: ldc 'cnt_special'
    //   40: aload #7
    //   42: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   45: ldc 'cnt_special'
    //   47: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   50: dconst_1
    //   51: dadd
    //   52: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   55: aload #7
    //   57: instanceof net/minecraft/world/entity/LivingEntity
    //   60: ifeq -> 81
    //   63: aload #7
    //   65: checkcast net/minecraft/world/entity/LivingEntity
    //   68: astore #14
    //   70: aload #14
    //   72: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   75: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   78: ifne -> 142
    //   81: aload #7
    //   83: instanceof net/minecraft/world/entity/LivingEntity
    //   86: ifeq -> 142
    //   89: aload #7
    //   91: checkcast net/minecraft/world/entity/LivingEntity
    //   94: astore #15
    //   96: aload #15
    //   98: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   101: invokevirtual m_5776_ : ()Z
    //   104: ifne -> 142
    //   107: aload #15
    //   109: new net/minecraft/world/effect/MobEffectInstance
    //   112: dup
    //   113: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   116: ldc 2147483647
    //   118: aload #7
    //   120: instanceof net/mcreator/jujutsucraft/entity/ZeninNaobitoEntity
    //   123: ifeq -> 131
    //   126: bipush #12
    //   128: goto -> 133
    //   131: bipush #11
    //   133: iconst_0
    //   134: iconst_0
    //   135: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   138: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   141: pop
    //   142: aload #7
    //   144: instanceof net/minecraft/world/entity/LivingEntity
    //   147: ifeq -> 168
    //   150: aload #7
    //   152: checkcast net/minecraft/world/entity/LivingEntity
    //   155: astore #14
    //   157: aload #14
    //   159: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   162: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   165: ifne -> 215
    //   168: aload #7
    //   170: instanceof net/minecraft/world/entity/LivingEntity
    //   173: ifeq -> 215
    //   176: aload #7
    //   178: checkcast net/minecraft/world/entity/LivingEntity
    //   181: astore #15
    //   183: aload #15
    //   185: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   188: invokevirtual m_5776_ : ()Z
    //   191: ifne -> 215
    //   194: aload #15
    //   196: new net/minecraft/world/effect/MobEffectInstance
    //   199: dup
    //   200: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   203: ldc 2147483647
    //   205: iconst_3
    //   206: iconst_0
    //   207: iconst_0
    //   208: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   211: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   214: pop
    //   215: aload #7
    //   217: instanceof net/minecraft/world/entity/Mob
    //   220: ifeq -> 238
    //   223: aload #7
    //   225: checkcast net/minecraft/world/entity/Mob
    //   228: astore #14
    //   230: aload #14
    //   232: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   235: goto -> 239
    //   238: aconst_null
    //   239: instanceof net/minecraft/world/entity/LivingEntity
    //   242: ifeq -> 597
    //   245: aload #7
    //   247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   250: ldc 'cnt_target'
    //   252: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   255: ldc2_w 7.0
    //   258: dcmpl
    //   259: ifle -> 597
    //   262: aload #7
    //   264: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   267: ldc 'cnt_x'
    //   269: aload #7
    //   271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   274: ldc 'cnt_x'
    //   276: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   279: dconst_1
    //   280: dadd
    //   281: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   284: aload #7
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: ldc 'cnt_x'
    //   291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   294: ldc2_w 5.0
    //   297: dcmpl
    //   298: ifne -> 334
    //   301: aload #7
    //   303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   306: ldc 'cnt_special'
    //   308: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   311: dconst_0
    //   312: dcmpl
    //   313: ifle -> 334
    //   316: aload #7
    //   318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   321: ldc 'cnt_special'
    //   323: ldc2_w -40.0
    //   326: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   329: aload #7
    //   331: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   334: aload #7
    //   336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   339: ldc 'cnt_x'
    //   341: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   344: ldc2_w 10.0
    //   347: dcmpl
    //   348: ifle -> 608
    //   351: aload #7
    //   353: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   356: ldc 'skill'
    //   358: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   361: dconst_0
    //   362: dcmpl
    //   363: ifne -> 608
    //   366: aload #7
    //   368: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   371: ldc 'cnt_x'
    //   373: dconst_0
    //   374: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   377: aload #7
    //   379: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   382: ifeq -> 454
    //   385: aload #7
    //   387: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   390: dstore #10
    //   392: dload #10
    //   394: dconst_0
    //   395: dcmpl
    //   396: ifle -> 417
    //   399: invokestatic random : ()D
    //   402: dconst_1
    //   403: dcmpg
    //   404: ifge -> 417
    //   407: ldc2_w 1915.0
    //   410: dstore #8
    //   412: ldc2_w 300.0
    //   415: dstore #12
    //   417: aload #7
    //   419: instanceof net/mcreator/jujutsucraft/entity/ZeninNaoyaEntity
    //   422: ifeq -> 454
    //   425: dload #10
    //   427: ldc2_w 48.0
    //   430: dcmpg
    //   431: ifge -> 454
    //   434: invokestatic random : ()D
    //   437: ldc2_w 0.25
    //   440: dcmpg
    //   441: ifge -> 454
    //   444: ldc2_w 1907.0
    //   447: dstore #8
    //   449: ldc2_w 150.0
    //   452: dstore #12
    //   454: dload #8
    //   456: dconst_0
    //   457: dcmpl
    //   458: ifle -> 588
    //   461: aload #7
    //   463: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   466: aload #7
    //   468: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   471: ldc 'skill'
    //   473: dload #8
    //   475: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   478: aload #7
    //   480: instanceof net/minecraft/world/entity/LivingEntity
    //   483: ifeq -> 532
    //   486: aload #7
    //   488: checkcast net/minecraft/world/entity/LivingEntity
    //   491: astore #15
    //   493: aload #15
    //   495: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   498: invokevirtual m_5776_ : ()Z
    //   501: ifne -> 532
    //   504: aload #15
    //   506: new net/minecraft/world/effect/MobEffectInstance
    //   509: dup
    //   510: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   513: invokevirtual get : ()Ljava/lang/Object;
    //   516: checkcast net/minecraft/world/effect/MobEffect
    //   519: dload #12
    //   521: d2i
    //   522: iconst_0
    //   523: iconst_0
    //   524: iconst_0
    //   525: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   528: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   531: pop
    //   532: aload #7
    //   534: instanceof net/minecraft/world/entity/LivingEntity
    //   537: ifeq -> 585
    //   540: aload #7
    //   542: checkcast net/minecraft/world/entity/LivingEntity
    //   545: astore #15
    //   547: aload #15
    //   549: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   552: invokevirtual m_5776_ : ()Z
    //   555: ifne -> 585
    //   558: aload #15
    //   560: new net/minecraft/world/effect/MobEffectInstance
    //   563: dup
    //   564: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   567: invokevirtual get : ()Ljava/lang/Object;
    //   570: checkcast net/minecraft/world/effect/MobEffect
    //   573: ldc 2147483647
    //   575: iconst_0
    //   576: iconst_0
    //   577: iconst_0
    //   578: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   581: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   584: pop
    //   585: goto -> 608
    //   588: aload_0
    //   589: aload #7
    //   591: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   594: goto -> 608
    //   597: aload #7
    //   599: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   602: ldc 'cnt_x'
    //   604: dconst_0
    //   605: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   608: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 5
    //   #18	-> 6
    //   #19	-> 9
    //   #20	-> 12
    //   #21	-> 15
    //   #22	-> 23
    //   #23	-> 33
    //   #24	-> 55
    //   #25	-> 81
    //   #26	-> 107
    //   #28	-> 142
    //   #29	-> 168
    //   #30	-> 194
    //   #32	-> 215
    //   #33	-> 262
    //   #34	-> 284
    //   #35	-> 301
    //   #36	-> 316
    //   #37	-> 329
    //   #40	-> 334
    //   #41	-> 366
    //   #42	-> 377
    //   #43	-> 385
    //   #44	-> 392
    //   #45	-> 407
    //   #46	-> 412
    //   #48	-> 417
    //   #49	-> 425
    //   #50	-> 444
    //   #51	-> 449
    //   #55	-> 454
    //   #56	-> 461
    //   #57	-> 466
    //   #58	-> 478
    //   #59	-> 504
    //   #60	-> 532
    //   #61	-> 558
    //   #63	-> 588
    //   #67	-> 597
    //   #70	-> 608
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   70	11	14	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   96	46	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   157	11	14	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   183	32	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   230	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   493	39	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   547	38	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	609	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	609	1	x	D
    //   0	609	3	y	D
    //   0	609	5	z	D
    //   0	609	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	600	8	rnd	D
    //   12	597	10	distance	D
    //   15	594	12	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIZeninNaoyaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */