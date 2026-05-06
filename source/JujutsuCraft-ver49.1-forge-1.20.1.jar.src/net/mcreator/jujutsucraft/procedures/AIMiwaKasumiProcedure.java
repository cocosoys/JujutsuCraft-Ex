package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIMiwaKasumiProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: iconst_0
    //   10: istore #10
    //   12: aload #7
    //   14: invokevirtual m_6084_ : ()Z
    //   17: ifeq -> 494
    //   20: aload_0
    //   21: dload_1
    //   22: dload_3
    //   23: dload #5
    //   25: aload #7
    //   27: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   30: aload #7
    //   32: instanceof net/minecraft/world/entity/LivingEntity
    //   35: ifeq -> 56
    //   38: aload #7
    //   40: checkcast net/minecraft/world/entity/LivingEntity
    //   43: astore #11
    //   45: aload #11
    //   47: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   50: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   53: ifne -> 103
    //   56: aload #7
    //   58: instanceof net/minecraft/world/entity/LivingEntity
    //   61: ifeq -> 103
    //   64: aload #7
    //   66: checkcast net/minecraft/world/entity/LivingEntity
    //   69: astore #12
    //   71: aload #12
    //   73: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   76: invokevirtual m_5776_ : ()Z
    //   79: ifne -> 103
    //   82: aload #12
    //   84: new net/minecraft/world/effect/MobEffectInstance
    //   87: dup
    //   88: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   91: ldc 2147483647
    //   93: iconst_4
    //   94: iconst_0
    //   95: iconst_0
    //   96: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   99: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   102: pop
    //   103: aload #7
    //   105: instanceof net/minecraft/world/entity/LivingEntity
    //   108: ifeq -> 129
    //   111: aload #7
    //   113: checkcast net/minecraft/world/entity/LivingEntity
    //   116: astore #11
    //   118: aload #11
    //   120: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   123: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   126: ifne -> 176
    //   129: aload #7
    //   131: instanceof net/minecraft/world/entity/LivingEntity
    //   134: ifeq -> 176
    //   137: aload #7
    //   139: checkcast net/minecraft/world/entity/LivingEntity
    //   142: astore #12
    //   144: aload #12
    //   146: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   149: invokevirtual m_5776_ : ()Z
    //   152: ifne -> 176
    //   155: aload #12
    //   157: new net/minecraft/world/effect/MobEffectInstance
    //   160: dup
    //   161: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   164: ldc 2147483647
    //   166: iconst_1
    //   167: iconst_0
    //   168: iconst_0
    //   169: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   172: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   175: pop
    //   176: invokestatic execute : ()Z
    //   179: ifeq -> 207
    //   182: aload #7
    //   184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   187: ldc 'cnt_target'
    //   189: dconst_0
    //   190: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   193: aload #7
    //   195: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   198: ldc 'cnt_x'
    //   200: dconst_0
    //   201: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   204: goto -> 494
    //   207: aload #7
    //   209: instanceof net/minecraft/world/entity/Mob
    //   212: ifeq -> 230
    //   215: aload #7
    //   217: checkcast net/minecraft/world/entity/Mob
    //   220: astore #11
    //   222: aload #11
    //   224: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   227: goto -> 231
    //   230: aconst_null
    //   231: instanceof net/minecraft/world/entity/LivingEntity
    //   234: ifeq -> 483
    //   237: aload #7
    //   239: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   242: ldc 'cnt_x'
    //   244: aload #7
    //   246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   249: ldc 'cnt_x'
    //   251: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   254: dconst_1
    //   255: dadd
    //   256: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   259: aload #7
    //   261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   264: ldc 'cnt_x'
    //   266: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   269: ldc2_w 10.0
    //   272: dcmpl
    //   273: ifle -> 494
    //   276: aload #7
    //   278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   281: ldc 'skill'
    //   283: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   286: dconst_0
    //   287: dcmpl
    //   288: ifne -> 494
    //   291: aload #7
    //   293: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   296: ldc 'cnt_x'
    //   298: dconst_0
    //   299: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   302: aload #7
    //   304: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   307: aload #7
    //   309: instanceof net/minecraft/world/entity/LivingEntity
    //   312: ifeq -> 339
    //   315: aload #7
    //   317: checkcast net/minecraft/world/entity/LivingEntity
    //   320: astore #12
    //   322: aload #12
    //   324: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   327: invokevirtual get : ()Ljava/lang/Object;
    //   330: checkcast net/minecraft/world/effect/MobEffect
    //   333: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   336: ifne -> 474
    //   339: aload_0
    //   340: aload #7
    //   342: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   345: ldc2_w 10.0
    //   348: dcmpg
    //   349: ifge -> 474
    //   352: aload #7
    //   354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   357: ldc 'skill'
    //   359: ldc2_w 3105.0
    //   362: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   365: aload #7
    //   367: instanceof net/minecraft/world/entity/LivingEntity
    //   370: ifeq -> 418
    //   373: aload #7
    //   375: checkcast net/minecraft/world/entity/LivingEntity
    //   378: astore #13
    //   380: aload #13
    //   382: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   385: invokevirtual m_5776_ : ()Z
    //   388: ifne -> 418
    //   391: aload #13
    //   393: new net/minecraft/world/effect/MobEffectInstance
    //   396: dup
    //   397: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   400: invokevirtual get : ()Ljava/lang/Object;
    //   403: checkcast net/minecraft/world/effect/MobEffect
    //   406: ldc 2147483647
    //   408: iconst_0
    //   409: iconst_0
    //   410: iconst_0
    //   411: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   414: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   417: pop
    //   418: aload #7
    //   420: instanceof net/minecraft/world/entity/LivingEntity
    //   423: ifeq -> 471
    //   426: aload #7
    //   428: checkcast net/minecraft/world/entity/LivingEntity
    //   431: astore #13
    //   433: aload #13
    //   435: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   438: invokevirtual m_5776_ : ()Z
    //   441: ifne -> 471
    //   444: aload #13
    //   446: new net/minecraft/world/effect/MobEffectInstance
    //   449: dup
    //   450: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   453: invokevirtual get : ()Ljava/lang/Object;
    //   456: checkcast net/minecraft/world/effect/MobEffect
    //   459: bipush #100
    //   461: iconst_0
    //   462: iconst_0
    //   463: iconst_0
    //   464: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   467: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   470: pop
    //   471: goto -> 494
    //   474: aload_0
    //   475: aload #7
    //   477: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   480: goto -> 494
    //   483: aload #7
    //   485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   488: ldc 'cnt_x'
    //   490: dconst_0
    //   491: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   494: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 20
    //   #20	-> 30
    //   #21	-> 56
    //   #22	-> 82
    //   #24	-> 103
    //   #25	-> 129
    //   #26	-> 155
    //   #28	-> 176
    //   #29	-> 182
    //   #30	-> 193
    //   #32	-> 207
    //   #33	-> 237
    //   #34	-> 259
    //   #35	-> 291
    //   #36	-> 302
    //   #37	-> 307
    //   #38	-> 352
    //   #39	-> 365
    //   #40	-> 391
    //   #41	-> 418
    //   #42	-> 444
    //   #44	-> 474
    //   #48	-> 483
    //   #52	-> 494
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   45	11	11	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   71	32	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   118	11	11	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   144	32	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   222	8	11	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   322	17	12	_livEnt14	Lnet/minecraft/world/entity/LivingEntity;
    //   380	38	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   433	38	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	495	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	495	1	x	D
    //   0	495	3	y	D
    //   0	495	5	z	D
    //   0	495	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	486	8	rnd	D
    //   12	483	10	weapon	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMiwaKasumiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */