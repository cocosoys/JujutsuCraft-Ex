package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIKusakabeAtsuyaProcedure {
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
    //   17: ifeq -> 468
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
    //   43: astore #12
    //   45: aload #12
    //   47: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   50: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   53: ifne -> 104
    //   56: aload #7
    //   58: instanceof net/minecraft/world/entity/LivingEntity
    //   61: ifeq -> 104
    //   64: aload #7
    //   66: checkcast net/minecraft/world/entity/LivingEntity
    //   69: astore #13
    //   71: aload #13
    //   73: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   76: invokevirtual m_5776_ : ()Z
    //   79: ifne -> 104
    //   82: aload #13
    //   84: new net/minecraft/world/effect/MobEffectInstance
    //   87: dup
    //   88: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   91: ldc 2147483647
    //   93: bipush #13
    //   95: iconst_0
    //   96: iconst_0
    //   97: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   100: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   103: pop
    //   104: aload #7
    //   106: instanceof net/minecraft/world/entity/LivingEntity
    //   109: ifeq -> 130
    //   112: aload #7
    //   114: checkcast net/minecraft/world/entity/LivingEntity
    //   117: astore #12
    //   119: aload #12
    //   121: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   124: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   127: ifne -> 177
    //   130: aload #7
    //   132: instanceof net/minecraft/world/entity/LivingEntity
    //   135: ifeq -> 177
    //   138: aload #7
    //   140: checkcast net/minecraft/world/entity/LivingEntity
    //   143: astore #13
    //   145: aload #13
    //   147: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   150: invokevirtual m_5776_ : ()Z
    //   153: ifne -> 177
    //   156: aload #13
    //   158: new net/minecraft/world/effect/MobEffectInstance
    //   161: dup
    //   162: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   165: ldc 2147483647
    //   167: iconst_3
    //   168: iconst_0
    //   169: iconst_0
    //   170: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   173: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   176: pop
    //   177: aload #7
    //   179: instanceof net/minecraft/world/entity/Mob
    //   182: ifeq -> 200
    //   185: aload #7
    //   187: checkcast net/minecraft/world/entity/Mob
    //   190: astore #12
    //   192: aload #12
    //   194: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   197: goto -> 201
    //   200: aconst_null
    //   201: instanceof net/minecraft/world/entity/LivingEntity
    //   204: ifeq -> 457
    //   207: aload #7
    //   209: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   212: ldc 'cnt_x'
    //   214: aload #7
    //   216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   219: ldc 'cnt_x'
    //   221: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   224: dconst_1
    //   225: dadd
    //   226: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   229: aload #7
    //   231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   234: ldc 'cnt_x'
    //   236: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   239: ldc2_w 10.0
    //   242: dcmpl
    //   243: ifle -> 468
    //   246: aload #7
    //   248: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   251: ldc 'skill'
    //   253: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   256: dconst_0
    //   257: dcmpl
    //   258: ifne -> 468
    //   261: aload #7
    //   263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   266: ldc 'cnt_x'
    //   268: dconst_0
    //   269: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   272: aload #7
    //   274: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   277: aload #7
    //   279: instanceof net/minecraft/world/entity/LivingEntity
    //   282: ifeq -> 309
    //   285: aload #7
    //   287: checkcast net/minecraft/world/entity/LivingEntity
    //   290: astore #13
    //   292: aload #13
    //   294: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   297: invokevirtual get : ()Ljava/lang/Object;
    //   300: checkcast net/minecraft/world/effect/MobEffect
    //   303: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   306: ifne -> 448
    //   309: aload #7
    //   311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   314: ldc 'skill'
    //   316: invokestatic random : ()D
    //   319: ldc2_w 0.5
    //   322: dcmpg
    //   323: ifge -> 332
    //   326: sipush #3105
    //   329: goto -> 335
    //   332: sipush #3107
    //   335: i2d
    //   336: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   339: aload #7
    //   341: instanceof net/minecraft/world/entity/LivingEntity
    //   344: ifeq -> 392
    //   347: aload #7
    //   349: checkcast net/minecraft/world/entity/LivingEntity
    //   352: astore #14
    //   354: aload #14
    //   356: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   359: invokevirtual m_5776_ : ()Z
    //   362: ifne -> 392
    //   365: aload #14
    //   367: new net/minecraft/world/effect/MobEffectInstance
    //   370: dup
    //   371: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   374: invokevirtual get : ()Ljava/lang/Object;
    //   377: checkcast net/minecraft/world/effect/MobEffect
    //   380: ldc 2147483647
    //   382: iconst_0
    //   383: iconst_0
    //   384: iconst_0
    //   385: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   388: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   391: pop
    //   392: aload #7
    //   394: instanceof net/minecraft/world/entity/LivingEntity
    //   397: ifeq -> 445
    //   400: aload #7
    //   402: checkcast net/minecraft/world/entity/LivingEntity
    //   405: astore #14
    //   407: aload #14
    //   409: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   412: invokevirtual m_5776_ : ()Z
    //   415: ifne -> 445
    //   418: aload #14
    //   420: new net/minecraft/world/effect/MobEffectInstance
    //   423: dup
    //   424: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   427: invokevirtual get : ()Ljava/lang/Object;
    //   430: checkcast net/minecraft/world/effect/MobEffect
    //   433: bipush #100
    //   435: iconst_0
    //   436: iconst_0
    //   437: iconst_0
    //   438: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   441: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   444: pop
    //   445: goto -> 454
    //   448: aload_0
    //   449: aload #7
    //   451: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   454: goto -> 468
    //   457: aload #7
    //   459: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   462: ldc 'cnt_x'
    //   464: dconst_0
    //   465: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   468: return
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
    //   #24	-> 104
    //   #25	-> 130
    //   #26	-> 156
    //   #28	-> 177
    //   #29	-> 207
    //   #30	-> 229
    //   #31	-> 261
    //   #32	-> 272
    //   #33	-> 277
    //   #34	-> 309
    //   #35	-> 339
    //   #36	-> 365
    //   #37	-> 392
    //   #38	-> 418
    //   #40	-> 448
    //   #44	-> 457
    //   #47	-> 468
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   45	11	12	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   71	33	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   119	11	12	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   145	32	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   192	8	12	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   292	17	13	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   354	38	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   407	38	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   448	6	13	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   0	469	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	469	1	x	D
    //   0	469	3	y	D
    //   0	469	5	z	D
    //   0	469	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	460	8	rnd	D
    //   12	457	10	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIKusakabeAtsuyaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */