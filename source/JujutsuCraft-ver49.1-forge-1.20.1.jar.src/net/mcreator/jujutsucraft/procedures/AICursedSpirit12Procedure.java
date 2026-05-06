package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit12Procedure {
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
    //   20: ifeq -> 647
    //   23: aload_0
    //   24: instanceof net/minecraft/server/level/ServerLevel
    //   27: ifeq -> 77
    //   30: aload_0
    //   31: checkcast net/minecraft/server/level/ServerLevel
    //   34: astore #14
    //   36: aload #14
    //   38: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   41: dload_1
    //   42: dload_3
    //   43: dload #5
    //   45: bipush #15
    //   47: aload #7
    //   49: invokevirtual m_20205_ : ()F
    //   52: f2d
    //   53: ldc2_w 0.5
    //   56: dmul
    //   57: ldc2_w 0.1
    //   60: aload #7
    //   62: invokevirtual m_20205_ : ()F
    //   65: f2d
    //   66: ldc2_w 0.5
    //   69: dmul
    //   70: ldc2_w 0.1
    //   73: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   76: pop
    //   77: aload_0
    //   78: dload_1
    //   79: dload_3
    //   80: dload #5
    //   82: aload #7
    //   84: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   87: aload #7
    //   89: instanceof net/minecraft/world/entity/LivingEntity
    //   92: ifeq -> 113
    //   95: aload #7
    //   97: checkcast net/minecraft/world/entity/LivingEntity
    //   100: astore #14
    //   102: aload #14
    //   104: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   107: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   110: ifne -> 161
    //   113: aload #7
    //   115: instanceof net/minecraft/world/entity/LivingEntity
    //   118: ifeq -> 161
    //   121: aload #7
    //   123: checkcast net/minecraft/world/entity/LivingEntity
    //   126: astore #15
    //   128: aload #15
    //   130: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   133: invokevirtual m_5776_ : ()Z
    //   136: ifne -> 161
    //   139: aload #15
    //   141: new net/minecraft/world/effect/MobEffectInstance
    //   144: dup
    //   145: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   148: ldc 2147483647
    //   150: bipush #9
    //   152: iconst_0
    //   153: iconst_0
    //   154: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   157: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   160: pop
    //   161: aload #7
    //   163: instanceof net/minecraft/world/entity/LivingEntity
    //   166: ifeq -> 187
    //   169: aload #7
    //   171: checkcast net/minecraft/world/entity/LivingEntity
    //   174: astore #14
    //   176: aload #14
    //   178: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   181: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   184: ifne -> 234
    //   187: aload #7
    //   189: instanceof net/minecraft/world/entity/LivingEntity
    //   192: ifeq -> 234
    //   195: aload #7
    //   197: checkcast net/minecraft/world/entity/LivingEntity
    //   200: astore #15
    //   202: aload #15
    //   204: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   207: invokevirtual m_5776_ : ()Z
    //   210: ifne -> 234
    //   213: aload #15
    //   215: new net/minecraft/world/effect/MobEffectInstance
    //   218: dup
    //   219: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   222: ldc 2147483647
    //   224: iconst_2
    //   225: iconst_0
    //   226: iconst_0
    //   227: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   230: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   233: pop
    //   234: aload #7
    //   236: instanceof net/minecraft/world/entity/Mob
    //   239: ifeq -> 257
    //   242: aload #7
    //   244: checkcast net/minecraft/world/entity/Mob
    //   247: astore #14
    //   249: aload #14
    //   251: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   254: goto -> 258
    //   257: aconst_null
    //   258: instanceof net/minecraft/world/entity/LivingEntity
    //   261: ifeq -> 636
    //   264: aload #7
    //   266: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   269: dstore #12
    //   271: dload #12
    //   273: ldc2_w 6.0
    //   276: dcmpl
    //   277: ifle -> 337
    //   280: dload #12
    //   282: ldc2_w 16.0
    //   285: dcmpg
    //   286: ifge -> 337
    //   289: aload #7
    //   291: instanceof net/minecraft/world/entity/LivingEntity
    //   294: ifeq -> 337
    //   297: aload #7
    //   299: checkcast net/minecraft/world/entity/LivingEntity
    //   302: astore #15
    //   304: aload #15
    //   306: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   309: invokevirtual m_5776_ : ()Z
    //   312: ifne -> 337
    //   315: aload #15
    //   317: new net/minecraft/world/effect/MobEffectInstance
    //   320: dup
    //   321: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   324: bipush #9
    //   326: bipush #9
    //   328: iconst_0
    //   329: iconst_0
    //   330: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   333: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   336: pop
    //   337: aload #7
    //   339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   342: ldc 'cnt_x'
    //   344: aload #7
    //   346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   349: ldc 'cnt_x'
    //   351: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   354: dconst_1
    //   355: dadd
    //   356: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   359: aload #7
    //   361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   364: ldc 'cnt_x'
    //   366: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   369: ldc2_w 10.0
    //   372: dcmpl
    //   373: ifle -> 647
    //   376: aload #7
    //   378: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   381: ldc 'skill'
    //   383: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   386: dconst_0
    //   387: dcmpl
    //   388: ifne -> 647
    //   391: aload #7
    //   393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   396: ldc 'cnt_x'
    //   398: dconst_0
    //   399: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   402: aload #7
    //   404: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   407: ifeq -> 627
    //   410: dload #12
    //   412: ldc2_w 32.0
    //   415: dcmpg
    //   416: ifge -> 647
    //   419: aload #7
    //   421: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   424: invokestatic random : ()D
    //   427: ldc2_w 0.7
    //   430: dcmpg
    //   431: ifge -> 468
    //   434: aload_0
    //   435: aload #7
    //   437: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   440: ldc2_w 6.0
    //   443: dcmpg
    //   444: ifge -> 468
    //   447: aload #7
    //   449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   452: ldc 'skill'
    //   454: ldc2_w 2305.0
    //   457: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   460: ldc2_w 75.0
    //   463: dstore #10
    //   465: goto -> 517
    //   468: invokestatic random : ()D
    //   471: ldc2_w 0.5
    //   474: dcmpg
    //   475: ifge -> 499
    //   478: aload #7
    //   480: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   483: ldc 'skill'
    //   485: ldc2_w 152.0
    //   488: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   491: ldc2_w 50.0
    //   494: dstore #10
    //   496: goto -> 517
    //   499: aload #7
    //   501: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   504: ldc 'skill'
    //   506: ldc2_w 151.0
    //   509: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   512: ldc2_w 75.0
    //   515: dstore #10
    //   517: aload #7
    //   519: instanceof net/minecraft/world/entity/LivingEntity
    //   522: ifeq -> 570
    //   525: aload #7
    //   527: checkcast net/minecraft/world/entity/LivingEntity
    //   530: astore #15
    //   532: aload #15
    //   534: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   537: invokevirtual m_5776_ : ()Z
    //   540: ifne -> 570
    //   543: aload #15
    //   545: new net/minecraft/world/effect/MobEffectInstance
    //   548: dup
    //   549: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   552: invokevirtual get : ()Ljava/lang/Object;
    //   555: checkcast net/minecraft/world/effect/MobEffect
    //   558: ldc 2147483647
    //   560: iconst_0
    //   561: iconst_0
    //   562: iconst_0
    //   563: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   566: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   569: pop
    //   570: aload #7
    //   572: instanceof net/minecraft/world/entity/LivingEntity
    //   575: ifeq -> 624
    //   578: aload #7
    //   580: checkcast net/minecraft/world/entity/LivingEntity
    //   583: astore #15
    //   585: aload #15
    //   587: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   590: invokevirtual m_5776_ : ()Z
    //   593: ifne -> 624
    //   596: aload #15
    //   598: new net/minecraft/world/effect/MobEffectInstance
    //   601: dup
    //   602: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   605: invokevirtual get : ()Ljava/lang/Object;
    //   608: checkcast net/minecraft/world/effect/MobEffect
    //   611: dload #10
    //   613: d2i
    //   614: iconst_0
    //   615: iconst_0
    //   616: iconst_0
    //   617: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   620: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   623: pop
    //   624: goto -> 647
    //   627: aload_0
    //   628: aload #7
    //   630: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   633: goto -> 647
    //   636: aload #7
    //   638: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   641: ldc 'cnt_x'
    //   643: dconst_0
    //   644: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   647: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 5
    //   #18	-> 6
    //   #19	-> 9
    //   #20	-> 12
    //   #21	-> 15
    //   #22	-> 23
    //   #23	-> 36
    //   #24	-> 77
    //   #25	-> 87
    //   #26	-> 113
    //   #27	-> 139
    //   #29	-> 161
    //   #30	-> 187
    //   #31	-> 213
    //   #33	-> 234
    //   #34	-> 264
    //   #35	-> 271
    //   #36	-> 289
    //   #37	-> 315
    //   #39	-> 337
    //   #40	-> 359
    //   #41	-> 391
    //   #42	-> 402
    //   #43	-> 410
    //   #44	-> 419
    //   #45	-> 424
    //   #46	-> 447
    //   #47	-> 460
    //   #48	-> 468
    //   #49	-> 478
    //   #50	-> 491
    //   #52	-> 499
    //   #53	-> 512
    //   #55	-> 517
    //   #56	-> 543
    //   #57	-> 570
    //   #58	-> 596
    //   #61	-> 627
    //   #65	-> 636
    //   #68	-> 647
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   36	41	14	_level	Lnet/minecraft/server/level/ServerLevel;
    //   102	11	14	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   128	33	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   176	11	14	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   202	32	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   249	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   304	33	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   532	38	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   585	39	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	648	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	648	1	x	D
    //   0	648	3	y	D
    //   0	648	5	z	D
    //   0	648	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	639	8	rnd	D
    //   12	636	10	tick	D
    //   15	633	12	distance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit12Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */