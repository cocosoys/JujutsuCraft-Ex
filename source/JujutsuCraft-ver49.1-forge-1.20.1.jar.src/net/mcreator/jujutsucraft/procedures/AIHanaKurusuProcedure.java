package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIHanaKurusuProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: aload #7
    //   14: invokevirtual m_6084_ : ()Z
    //   17: ifeq -> 525
    //   20: aload_0
    //   21: dload_1
    //   22: dload_3
    //   23: dload #5
    //   25: aload #7
    //   27: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   30: aload_0
    //   31: aload #7
    //   33: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   36: aload #7
    //   38: instanceof net/minecraft/world/entity/LivingEntity
    //   41: ifeq -> 68
    //   44: aload #7
    //   46: checkcast net/minecraft/world/entity/LivingEntity
    //   49: astore #12
    //   51: aload #12
    //   53: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   56: invokevirtual get : ()Ljava/lang/Object;
    //   59: checkcast net/minecraft/world/effect/MobEffect
    //   62: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   65: ifne -> 121
    //   68: aload #7
    //   70: instanceof net/minecraft/world/entity/LivingEntity
    //   73: ifeq -> 121
    //   76: aload #7
    //   78: checkcast net/minecraft/world/entity/LivingEntity
    //   81: astore #13
    //   83: aload #13
    //   85: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   88: invokevirtual m_5776_ : ()Z
    //   91: ifne -> 121
    //   94: aload #13
    //   96: new net/minecraft/world/effect/MobEffectInstance
    //   99: dup
    //   100: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   103: invokevirtual get : ()Ljava/lang/Object;
    //   106: checkcast net/minecraft/world/effect/MobEffect
    //   109: ldc 2147483647
    //   111: iconst_0
    //   112: iconst_0
    //   113: iconst_0
    //   114: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   117: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   120: pop
    //   121: aload #7
    //   123: instanceof net/minecraft/world/entity/LivingEntity
    //   126: ifeq -> 147
    //   129: aload #7
    //   131: checkcast net/minecraft/world/entity/LivingEntity
    //   134: astore #12
    //   136: aload #12
    //   138: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   141: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   144: ifne -> 195
    //   147: aload #7
    //   149: instanceof net/minecraft/world/entity/LivingEntity
    //   152: ifeq -> 195
    //   155: aload #7
    //   157: checkcast net/minecraft/world/entity/LivingEntity
    //   160: astore #13
    //   162: aload #13
    //   164: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   167: invokevirtual m_5776_ : ()Z
    //   170: ifne -> 195
    //   173: aload #13
    //   175: new net/minecraft/world/effect/MobEffectInstance
    //   178: dup
    //   179: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   182: ldc 2147483647
    //   184: bipush #7
    //   186: iconst_0
    //   187: iconst_0
    //   188: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   191: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   194: pop
    //   195: aload #7
    //   197: instanceof net/minecraft/world/entity/LivingEntity
    //   200: ifeq -> 221
    //   203: aload #7
    //   205: checkcast net/minecraft/world/entity/LivingEntity
    //   208: astore #12
    //   210: aload #12
    //   212: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   215: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   218: ifne -> 268
    //   221: aload #7
    //   223: instanceof net/minecraft/world/entity/LivingEntity
    //   226: ifeq -> 268
    //   229: aload #7
    //   231: checkcast net/minecraft/world/entity/LivingEntity
    //   234: astore #13
    //   236: aload #13
    //   238: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   241: invokevirtual m_5776_ : ()Z
    //   244: ifne -> 268
    //   247: aload #13
    //   249: new net/minecraft/world/effect/MobEffectInstance
    //   252: dup
    //   253: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   256: ldc 2147483647
    //   258: iconst_2
    //   259: iconst_0
    //   260: iconst_0
    //   261: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   264: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   267: pop
    //   268: aload #7
    //   270: instanceof net/minecraft/world/entity/Mob
    //   273: ifeq -> 291
    //   276: aload #7
    //   278: checkcast net/minecraft/world/entity/Mob
    //   281: astore #12
    //   283: aload #12
    //   285: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   288: goto -> 292
    //   291: aconst_null
    //   292: instanceof net/minecraft/world/entity/LivingEntity
    //   295: ifeq -> 514
    //   298: aload #7
    //   300: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   303: ldc 'cnt_x'
    //   305: aload #7
    //   307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   310: ldc 'cnt_x'
    //   312: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   315: dconst_1
    //   316: dadd
    //   317: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   320: aload #7
    //   322: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   325: ldc 'cnt_x'
    //   327: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   330: ldc2_w 10.0
    //   333: dcmpl
    //   334: ifle -> 525
    //   337: aload #7
    //   339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   342: ldc 'skill'
    //   344: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   347: dconst_0
    //   348: dcmpl
    //   349: ifne -> 525
    //   352: aload #7
    //   354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   357: ldc 'cnt_x'
    //   359: ldc2_w -50.0
    //   362: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   365: aload #7
    //   367: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   370: aload #7
    //   372: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   375: ifeq -> 525
    //   378: ldc2_w 15.0
    //   381: dstore #8
    //   383: ldc2_w 350.0
    //   386: dstore #10
    //   388: aload #7
    //   390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   393: ldc 'skill'
    //   395: ldc2_w 2800.0
    //   398: dload #8
    //   400: dadd
    //   401: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   404: aload #7
    //   406: instanceof net/minecraft/world/entity/LivingEntity
    //   409: ifeq -> 458
    //   412: aload #7
    //   414: checkcast net/minecraft/world/entity/LivingEntity
    //   417: astore #13
    //   419: aload #13
    //   421: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   424: invokevirtual m_5776_ : ()Z
    //   427: ifne -> 458
    //   430: aload #13
    //   432: new net/minecraft/world/effect/MobEffectInstance
    //   435: dup
    //   436: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   439: invokevirtual get : ()Ljava/lang/Object;
    //   442: checkcast net/minecraft/world/effect/MobEffect
    //   445: dload #10
    //   447: d2i
    //   448: iconst_0
    //   449: iconst_0
    //   450: iconst_0
    //   451: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   454: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   457: pop
    //   458: aload #7
    //   460: instanceof net/minecraft/world/entity/LivingEntity
    //   463: ifeq -> 511
    //   466: aload #7
    //   468: checkcast net/minecraft/world/entity/LivingEntity
    //   471: astore #13
    //   473: aload #13
    //   475: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   478: invokevirtual m_5776_ : ()Z
    //   481: ifne -> 511
    //   484: aload #13
    //   486: new net/minecraft/world/effect/MobEffectInstance
    //   489: dup
    //   490: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   493: invokevirtual get : ()Ljava/lang/Object;
    //   496: checkcast net/minecraft/world/effect/MobEffect
    //   499: ldc 2147483647
    //   501: iconst_0
    //   502: iconst_0
    //   503: iconst_0
    //   504: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   507: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   510: pop
    //   511: goto -> 525
    //   514: aload #7
    //   516: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   519: ldc 'cnt_x'
    //   521: dconst_0
    //   522: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   525: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 20
    //   #20	-> 30
    //   #21	-> 36
    //   #22	-> 68
    //   #23	-> 94
    //   #25	-> 121
    //   #26	-> 147
    //   #27	-> 173
    //   #29	-> 195
    //   #30	-> 221
    //   #31	-> 247
    //   #33	-> 268
    //   #34	-> 298
    //   #35	-> 320
    //   #36	-> 352
    //   #37	-> 365
    //   #38	-> 370
    //   #39	-> 378
    //   #40	-> 383
    //   #41	-> 388
    //   #42	-> 404
    //   #43	-> 430
    //   #44	-> 458
    //   #45	-> 484
    //   #49	-> 514
    //   #52	-> 525
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   51	17	12	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   83	38	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   136	11	12	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   162	33	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   210	11	12	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   236	32	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   283	8	12	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   419	39	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   473	38	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	526	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	526	1	x	D
    //   0	526	3	y	D
    //   0	526	5	z	D
    //   0	526	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	517	8	rnd	D
    //   12	514	10	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIHanaKurusuProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */