package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIHanakosanProcedure {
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
    //   18: dconst_0
    //   19: dstore #16
    //   21: dconst_0
    //   22: dstore #18
    //   24: dconst_0
    //   25: dstore #20
    //   27: aconst_null
    //   28: astore #22
    //   30: iconst_0
    //   31: istore #23
    //   33: aload #7
    //   35: invokevirtual m_6084_ : ()Z
    //   38: ifeq -> 514
    //   41: aload_0
    //   42: dload_1
    //   43: dload_3
    //   44: dload #5
    //   46: aload #7
    //   48: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   51: aload #7
    //   53: instanceof net/minecraft/world/entity/LivingEntity
    //   56: ifeq -> 77
    //   59: aload #7
    //   61: checkcast net/minecraft/world/entity/LivingEntity
    //   64: astore #24
    //   66: aload #24
    //   68: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   71: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   74: ifne -> 125
    //   77: aload #7
    //   79: instanceof net/minecraft/world/entity/LivingEntity
    //   82: ifeq -> 125
    //   85: aload #7
    //   87: checkcast net/minecraft/world/entity/LivingEntity
    //   90: astore #25
    //   92: aload #25
    //   94: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   97: invokevirtual m_5776_ : ()Z
    //   100: ifne -> 125
    //   103: aload #25
    //   105: new net/minecraft/world/effect/MobEffectInstance
    //   108: dup
    //   109: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   112: ldc 2147483647
    //   114: bipush #12
    //   116: iconst_0
    //   117: iconst_0
    //   118: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   121: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   124: pop
    //   125: aload #7
    //   127: instanceof net/minecraft/world/entity/LivingEntity
    //   130: ifeq -> 151
    //   133: aload #7
    //   135: checkcast net/minecraft/world/entity/LivingEntity
    //   138: astore #24
    //   140: aload #24
    //   142: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   145: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   148: ifne -> 198
    //   151: aload #7
    //   153: instanceof net/minecraft/world/entity/LivingEntity
    //   156: ifeq -> 198
    //   159: aload #7
    //   161: checkcast net/minecraft/world/entity/LivingEntity
    //   164: astore #25
    //   166: aload #25
    //   168: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   171: invokevirtual m_5776_ : ()Z
    //   174: ifne -> 198
    //   177: aload #25
    //   179: new net/minecraft/world/effect/MobEffectInstance
    //   182: dup
    //   183: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   186: ldc 2147483647
    //   188: iconst_3
    //   189: iconst_0
    //   190: iconst_0
    //   191: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   194: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   197: pop
    //   198: aload #7
    //   200: instanceof net/minecraft/world/entity/Mob
    //   203: ifeq -> 221
    //   206: aload #7
    //   208: checkcast net/minecraft/world/entity/Mob
    //   211: astore #24
    //   213: aload #24
    //   215: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   218: goto -> 222
    //   221: aconst_null
    //   222: instanceof net/minecraft/world/entity/LivingEntity
    //   225: ifeq -> 503
    //   228: aload #7
    //   230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   233: ldc 'cnt_target'
    //   235: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   238: ldc2_w 6.0
    //   241: dcmpl
    //   242: ifle -> 503
    //   245: aload #7
    //   247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   250: ldc 'cnt_x'
    //   252: aload #7
    //   254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   257: ldc 'cnt_x'
    //   259: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   262: dconst_1
    //   263: dadd
    //   264: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   267: aload #7
    //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   272: ldc 'cnt_x'
    //   274: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   277: ldc2_w 10.0
    //   280: dcmpl
    //   281: ifle -> 514
    //   284: aload #7
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: ldc 'skill'
    //   291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   294: dconst_0
    //   295: dcmpl
    //   296: ifne -> 514
    //   299: aload #7
    //   301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   304: ldc 'cnt_x'
    //   306: dconst_0
    //   307: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   310: aload #7
    //   312: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   315: aload #7
    //   317: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   320: ifeq -> 494
    //   323: invokestatic random : ()D
    //   326: ldc2_w 0.5
    //   329: dcmpg
    //   330: ifge -> 494
    //   333: aload #7
    //   335: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   338: ldc2_w 8.0
    //   341: dcmpg
    //   342: ifge -> 366
    //   345: aload #7
    //   347: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   350: ldc 'skill'
    //   352: ldc2_w 4331.0
    //   355: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   358: ldc2_w 100.0
    //   361: dstore #10
    //   363: goto -> 384
    //   366: aload #7
    //   368: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   371: ldc 'skill'
    //   373: ldc2_w 4330.0
    //   376: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   379: ldc2_w 50.0
    //   382: dstore #10
    //   384: aload #7
    //   386: instanceof net/minecraft/world/entity/LivingEntity
    //   389: ifeq -> 438
    //   392: aload #7
    //   394: checkcast net/minecraft/world/entity/LivingEntity
    //   397: astore #25
    //   399: aload #25
    //   401: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   404: invokevirtual m_5776_ : ()Z
    //   407: ifne -> 438
    //   410: aload #25
    //   412: new net/minecraft/world/effect/MobEffectInstance
    //   415: dup
    //   416: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   419: invokevirtual get : ()Ljava/lang/Object;
    //   422: checkcast net/minecraft/world/effect/MobEffect
    //   425: dload #10
    //   427: d2i
    //   428: iconst_0
    //   429: iconst_0
    //   430: iconst_0
    //   431: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   434: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   437: pop
    //   438: aload #7
    //   440: instanceof net/minecraft/world/entity/LivingEntity
    //   443: ifeq -> 491
    //   446: aload #7
    //   448: checkcast net/minecraft/world/entity/LivingEntity
    //   451: astore #25
    //   453: aload #25
    //   455: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   458: invokevirtual m_5776_ : ()Z
    //   461: ifne -> 491
    //   464: aload #25
    //   466: new net/minecraft/world/effect/MobEffectInstance
    //   469: dup
    //   470: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   473: invokevirtual get : ()Ljava/lang/Object;
    //   476: checkcast net/minecraft/world/effect/MobEffect
    //   479: ldc 2147483647
    //   481: iconst_0
    //   482: iconst_0
    //   483: iconst_0
    //   484: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   487: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   490: pop
    //   491: goto -> 514
    //   494: aload_0
    //   495: aload #7
    //   497: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   500: goto -> 514
    //   503: aload #7
    //   505: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   508: ldc 'cnt_x'
    //   510: dconst_0
    //   511: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   514: return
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
    //   #23	-> 27
    //   #24	-> 30
    //   #25	-> 33
    //   #26	-> 41
    //   #27	-> 51
    //   #28	-> 77
    //   #29	-> 103
    //   #31	-> 125
    //   #32	-> 151
    //   #33	-> 177
    //   #35	-> 198
    //   #36	-> 245
    //   #37	-> 267
    //   #38	-> 299
    //   #39	-> 310
    //   #40	-> 315
    //   #41	-> 333
    //   #42	-> 345
    //   #43	-> 358
    //   #45	-> 366
    //   #46	-> 379
    //   #48	-> 384
    //   #49	-> 410
    //   #50	-> 438
    //   #51	-> 464
    //   #53	-> 494
    //   #57	-> 503
    //   #60	-> 514
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   66	11	24	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   92	33	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   140	11	24	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   166	32	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   213	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   399	39	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   453	38	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	515	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	515	1	x	D
    //   0	515	3	y	D
    //   0	515	5	z	D
    //   0	515	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	506	8	rnd	D
    //   12	503	10	tick	D
    //   15	500	12	x_pos	D
    //   18	497	14	pitch	D
    //   21	494	16	y_pos	D
    //   24	491	18	z_pos	D
    //   27	488	20	yaw	D
    //   30	485	22	shikigami	Lnet/minecraft/world/entity/Entity;
    //   33	482	23	exist_shikigami	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIHanakosanProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */