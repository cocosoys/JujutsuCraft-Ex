package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpiritGrade111Procedure {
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
    //   24: dconst_0
    //   25: dstore #19
    //   27: dconst_0
    //   28: dstore #21
    //   30: dconst_0
    //   31: dstore #23
    //   33: aload #7
    //   35: invokevirtual m_6084_ : ()Z
    //   38: ifeq -> 563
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
    //   64: astore #25
    //   66: aload #25
    //   68: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   71: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   74: ifne -> 125
    //   77: aload #7
    //   79: instanceof net/minecraft/world/entity/LivingEntity
    //   82: ifeq -> 125
    //   85: aload #7
    //   87: checkcast net/minecraft/world/entity/LivingEntity
    //   90: astore #26
    //   92: aload #26
    //   94: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   97: invokevirtual m_5776_ : ()Z
    //   100: ifne -> 125
    //   103: aload #26
    //   105: new net/minecraft/world/effect/MobEffectInstance
    //   108: dup
    //   109: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   112: ldc 2147483647
    //   114: bipush #8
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
    //   138: astore #25
    //   140: aload #25
    //   142: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   145: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   148: ifne -> 198
    //   151: aload #7
    //   153: instanceof net/minecraft/world/entity/LivingEntity
    //   156: ifeq -> 198
    //   159: aload #7
    //   161: checkcast net/minecraft/world/entity/LivingEntity
    //   164: astore #26
    //   166: aload #26
    //   168: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   171: invokevirtual m_5776_ : ()Z
    //   174: ifne -> 198
    //   177: aload #26
    //   179: new net/minecraft/world/effect/MobEffectInstance
    //   182: dup
    //   183: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   186: ldc 2147483647
    //   188: iconst_2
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
    //   211: astore #25
    //   213: aload #25
    //   215: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   218: goto -> 222
    //   221: aconst_null
    //   222: instanceof net/minecraft/world/entity/LivingEntity
    //   225: ifeq -> 552
    //   228: aload #7
    //   230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   233: ldc 'cnt_target'
    //   235: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   238: ldc2_w 6.0
    //   241: dcmpl
    //   242: ifle -> 552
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
    //   281: ifle -> 563
    //   284: aload #7
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: ldc 'skill'
    //   291: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   294: dconst_0
    //   295: dcmpl
    //   296: ifne -> 563
    //   299: aload #7
    //   301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   304: ldc 'cnt_x'
    //   306: dconst_0
    //   307: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   310: aload #7
    //   312: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   315: aload_0
    //   316: aload #7
    //   318: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   321: dstore #15
    //   323: aload #7
    //   325: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   328: istore #8
    //   330: dload #15
    //   332: ldc2_w 4.0
    //   335: dcmpl
    //   336: ifgt -> 349
    //   339: invokestatic random : ()D
    //   342: ldc2_w 0.1
    //   345: dcmpg
    //   346: ifge -> 410
    //   349: iload #8
    //   351: ifeq -> 410
    //   354: invokestatic random : ()D
    //   357: ldc2_w 0.75
    //   360: dcmpg
    //   361: ifge -> 377
    //   364: ldc2_w 3605.0
    //   367: dstore #9
    //   369: ldc2_w 25.0
    //   372: dstore #11
    //   374: goto -> 410
    //   377: invokestatic random : ()D
    //   380: ldc2_w 0.75
    //   383: dcmpg
    //   384: ifge -> 400
    //   387: ldc2_w 3606.0
    //   390: dstore #9
    //   392: ldc2_w 60.0
    //   395: dstore #11
    //   397: goto -> 410
    //   400: ldc2_w 3610.0
    //   403: dstore #9
    //   405: ldc2_w 200.0
    //   408: dstore #11
    //   410: dload #9
    //   412: dconst_0
    //   413: dcmpl
    //   414: ifle -> 543
    //   417: aload #7
    //   419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   422: ldc 'skill'
    //   424: dload #9
    //   426: invokestatic round : (D)J
    //   429: l2d
    //   430: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   433: aload #7
    //   435: instanceof net/minecraft/world/entity/LivingEntity
    //   438: ifeq -> 486
    //   441: aload #7
    //   443: checkcast net/minecraft/world/entity/LivingEntity
    //   446: astore #26
    //   448: aload #26
    //   450: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   453: invokevirtual m_5776_ : ()Z
    //   456: ifne -> 486
    //   459: aload #26
    //   461: new net/minecraft/world/effect/MobEffectInstance
    //   464: dup
    //   465: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   468: invokevirtual get : ()Ljava/lang/Object;
    //   471: checkcast net/minecraft/world/effect/MobEffect
    //   474: ldc 2147483647
    //   476: iconst_0
    //   477: iconst_0
    //   478: iconst_0
    //   479: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   482: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   485: pop
    //   486: aload #7
    //   488: instanceof net/minecraft/world/entity/LivingEntity
    //   491: ifeq -> 540
    //   494: aload #7
    //   496: checkcast net/minecraft/world/entity/LivingEntity
    //   499: astore #26
    //   501: aload #26
    //   503: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   506: invokevirtual m_5776_ : ()Z
    //   509: ifne -> 540
    //   512: aload #26
    //   514: new net/minecraft/world/effect/MobEffectInstance
    //   517: dup
    //   518: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   521: invokevirtual get : ()Ljava/lang/Object;
    //   524: checkcast net/minecraft/world/effect/MobEffect
    //   527: dload #11
    //   529: d2i
    //   530: iconst_0
    //   531: iconst_0
    //   532: iconst_0
    //   533: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   536: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   539: pop
    //   540: goto -> 563
    //   543: aload_0
    //   544: aload #7
    //   546: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   549: goto -> 563
    //   552: aload #7
    //   554: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   557: ldc 'cnt_x'
    //   559: dconst_0
    //   560: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   563: return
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
    //   #41	-> 323
    //   #42	-> 330
    //   #43	-> 349
    //   #44	-> 354
    //   #45	-> 364
    //   #46	-> 369
    //   #47	-> 377
    //   #48	-> 387
    //   #49	-> 392
    //   #51	-> 400
    //   #52	-> 405
    //   #56	-> 410
    //   #57	-> 417
    //   #58	-> 433
    //   #59	-> 459
    //   #60	-> 486
    //   #61	-> 512
    //   #63	-> 543
    //   #67	-> 552
    //   #70	-> 563
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   66	11	25	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   92	33	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   140	11	25	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   166	32	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   213	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   448	38	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   501	39	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	564	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	564	1	x	D
    //   0	564	3	y	D
    //   0	564	5	z	D
    //   0	564	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	555	8	logicStart	Z
    //   12	552	9	rnd	D
    //   15	549	11	tick	D
    //   18	546	13	level	D
    //   21	543	15	distance	D
    //   24	540	17	pitch	D
    //   27	537	19	pitch_cal	D
    //   30	534	21	yaw	D
    //   33	531	23	yaw_cal	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpiritGrade111Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */