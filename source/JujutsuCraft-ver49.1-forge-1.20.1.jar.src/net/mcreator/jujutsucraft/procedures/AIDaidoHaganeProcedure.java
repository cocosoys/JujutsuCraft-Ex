package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIDaidoHaganeProcedure {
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
    //   23: ifeq -> 569
    //   26: aload_0
    //   27: dload_1
    //   28: dload_3
    //   29: dload #5
    //   31: aload #7
    //   33: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   36: aload #7
    //   38: instanceof net/minecraft/world/entity/LivingEntity
    //   41: ifeq -> 123
    //   44: aload #7
    //   46: checkcast net/minecraft/world/entity/LivingEntity
    //   49: astore #16
    //   51: aload #16
    //   53: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   56: invokevirtual m_5776_ : ()Z
    //   59: ifne -> 123
    //   62: aload #16
    //   64: new net/minecraft/world/effect/MobEffectInstance
    //   67: dup
    //   68: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   71: bipush #10
    //   73: aload #7
    //   75: instanceof net/minecraft/world/entity/LivingEntity
    //   78: ifeq -> 96
    //   81: aload #7
    //   83: checkcast net/minecraft/world/entity/LivingEntity
    //   86: astore #17
    //   88: aload #17
    //   90: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   93: goto -> 99
    //   96: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   99: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   102: instanceof net/minecraft/world/item/SwordItem
    //   105: ifeq -> 113
    //   108: bipush #20
    //   110: goto -> 114
    //   113: iconst_0
    //   114: iconst_0
    //   115: iconst_0
    //   116: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   119: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   122: pop
    //   123: aload #7
    //   125: instanceof net/minecraft/world/entity/LivingEntity
    //   128: ifeq -> 149
    //   131: aload #7
    //   133: checkcast net/minecraft/world/entity/LivingEntity
    //   136: astore #16
    //   138: aload #16
    //   140: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   143: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   146: ifne -> 196
    //   149: aload #7
    //   151: instanceof net/minecraft/world/entity/LivingEntity
    //   154: ifeq -> 196
    //   157: aload #7
    //   159: checkcast net/minecraft/world/entity/LivingEntity
    //   162: astore #17
    //   164: aload #17
    //   166: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   169: invokevirtual m_5776_ : ()Z
    //   172: ifne -> 196
    //   175: aload #17
    //   177: new net/minecraft/world/effect/MobEffectInstance
    //   180: dup
    //   181: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   184: ldc 2147483647
    //   186: iconst_3
    //   187: iconst_0
    //   188: iconst_0
    //   189: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   192: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   195: pop
    //   196: aload #7
    //   198: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   201: ldc 'skill'
    //   203: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   206: dconst_1
    //   207: dcmpl
    //   208: ifne -> 224
    //   211: aload_0
    //   212: dload_1
    //   213: dload_3
    //   214: dload #5
    //   216: aload #7
    //   218: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   221: goto -> 569
    //   224: aload #7
    //   226: instanceof net/minecraft/world/entity/Mob
    //   229: ifeq -> 247
    //   232: aload #7
    //   234: checkcast net/minecraft/world/entity/Mob
    //   237: astore #16
    //   239: aload #16
    //   241: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   244: goto -> 248
    //   247: aconst_null
    //   248: instanceof net/minecraft/world/entity/LivingEntity
    //   251: ifeq -> 558
    //   254: aload #7
    //   256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   259: ldc 'cnt_x'
    //   261: aload #7
    //   263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   266: ldc 'cnt_x'
    //   268: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   271: dconst_1
    //   272: dadd
    //   273: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   276: aload #7
    //   278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   281: ldc 'cnt_x'
    //   283: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   286: ldc2_w 10.0
    //   289: dcmpl
    //   290: ifle -> 569
    //   293: aload #7
    //   295: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   298: ldc 'skill'
    //   300: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   303: dconst_0
    //   304: dcmpl
    //   305: ifne -> 569
    //   308: aload #7
    //   310: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   313: ldc 'cnt_x'
    //   315: ldc2_w 5.0
    //   318: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   321: aload #7
    //   323: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   326: aload #7
    //   328: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   331: dstore #12
    //   333: dconst_0
    //   334: dstore #8
    //   336: dconst_0
    //   337: dstore #14
    //   339: dconst_0
    //   340: dstore #10
    //   342: aload #7
    //   344: instanceof net/minecraft/world/entity/LivingEntity
    //   347: ifeq -> 365
    //   350: aload #7
    //   352: checkcast net/minecraft/world/entity/LivingEntity
    //   355: astore #17
    //   357: aload #17
    //   359: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   362: goto -> 368
    //   365: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   368: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   371: instanceof net/minecraft/world/item/SwordItem
    //   374: ifeq -> 420
    //   377: aload #7
    //   379: instanceof net/minecraft/world/entity/LivingEntity
    //   382: ifeq -> 409
    //   385: aload #7
    //   387: checkcast net/minecraft/world/entity/LivingEntity
    //   390: astore #18
    //   392: aload #18
    //   394: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   397: invokevirtual get : ()Ljava/lang/Object;
    //   400: checkcast net/minecraft/world/effect/MobEffect
    //   403: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   406: ifne -> 420
    //   409: dconst_1
    //   410: dstore #14
    //   412: dconst_1
    //   413: dstore #8
    //   415: ldc2_w 250.0
    //   418: dstore #10
    //   420: dload #8
    //   422: dconst_0
    //   423: dcmpl
    //   424: ifle -> 549
    //   427: aload #7
    //   429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   432: ldc 'skill'
    //   434: dload #8
    //   436: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   439: aload #7
    //   441: instanceof net/minecraft/world/entity/LivingEntity
    //   444: ifeq -> 492
    //   447: aload #7
    //   449: checkcast net/minecraft/world/entity/LivingEntity
    //   452: astore #17
    //   454: aload #17
    //   456: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   459: invokevirtual m_5776_ : ()Z
    //   462: ifne -> 492
    //   465: aload #17
    //   467: new net/minecraft/world/effect/MobEffectInstance
    //   470: dup
    //   471: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   474: invokevirtual get : ()Ljava/lang/Object;
    //   477: checkcast net/minecraft/world/effect/MobEffect
    //   480: ldc 2147483647
    //   482: iconst_0
    //   483: iconst_0
    //   484: iconst_0
    //   485: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   488: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   491: pop
    //   492: aload #7
    //   494: instanceof net/minecraft/world/entity/LivingEntity
    //   497: ifeq -> 546
    //   500: aload #7
    //   502: checkcast net/minecraft/world/entity/LivingEntity
    //   505: astore #17
    //   507: aload #17
    //   509: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   512: invokevirtual m_5776_ : ()Z
    //   515: ifne -> 546
    //   518: aload #17
    //   520: new net/minecraft/world/effect/MobEffectInstance
    //   523: dup
    //   524: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   527: invokevirtual get : ()Ljava/lang/Object;
    //   530: checkcast net/minecraft/world/effect/MobEffect
    //   533: dload #10
    //   535: d2i
    //   536: iconst_0
    //   537: iconst_0
    //   538: iconst_0
    //   539: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   542: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   545: pop
    //   546: goto -> 569
    //   549: aload_0
    //   550: aload #7
    //   552: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   555: goto -> 569
    //   558: aload #7
    //   560: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   563: ldc 'cnt_x'
    //   565: dconst_0
    //   566: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   569: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 5
    //   #18	-> 6
    //   #19	-> 9
    //   #20	-> 12
    //   #21	-> 15
    //   #22	-> 18
    //   #23	-> 26
    //   #24	-> 36
    //   #25	-> 62
    //   #26	-> 123
    //   #27	-> 149
    //   #28	-> 175
    //   #30	-> 196
    //   #31	-> 211
    //   #33	-> 224
    //   #34	-> 254
    //   #35	-> 276
    //   #36	-> 308
    //   #37	-> 321
    //   #38	-> 326
    //   #39	-> 333
    //   #40	-> 336
    //   #41	-> 339
    //   #42	-> 342
    //   #43	-> 377
    //   #44	-> 409
    //   #45	-> 412
    //   #46	-> 415
    //   #49	-> 420
    //   #50	-> 427
    //   #51	-> 439
    //   #52	-> 465
    //   #53	-> 492
    //   #54	-> 518
    //   #56	-> 549
    //   #60	-> 558
    //   #64	-> 569
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   88	8	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   51	72	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   138	11	16	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   164	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   239	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   357	8	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   392	17	18	_livEnt16	Lnet/minecraft/world/entity/LivingEntity;
    //   454	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   507	39	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	570	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	570	1	x	D
    //   0	570	3	y	D
    //   0	570	5	z	D
    //   0	570	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	561	8	rnd	D
    //   12	558	10	tick	D
    //   15	555	12	distance	D
    //   18	552	14	level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIDaidoHaganeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */