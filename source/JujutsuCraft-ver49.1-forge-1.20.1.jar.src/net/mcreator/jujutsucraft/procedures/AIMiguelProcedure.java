package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIMiguelProcedure {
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
    //   20: ifeq -> 621
    //   23: aload_0
    //   24: dload_1
    //   25: dload_3
    //   26: dload #5
    //   28: aload #7
    //   30: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   33: aload #7
    //   35: instanceof net/minecraft/world/entity/LivingEntity
    //   38: ifeq -> 59
    //   41: aload #7
    //   43: checkcast net/minecraft/world/entity/LivingEntity
    //   46: astore #14
    //   48: aload #14
    //   50: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   53: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   56: ifne -> 107
    //   59: aload #7
    //   61: instanceof net/minecraft/world/entity/LivingEntity
    //   64: ifeq -> 107
    //   67: aload #7
    //   69: checkcast net/minecraft/world/entity/LivingEntity
    //   72: astore #15
    //   74: aload #15
    //   76: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   79: invokevirtual m_5776_ : ()Z
    //   82: ifne -> 107
    //   85: aload #15
    //   87: new net/minecraft/world/effect/MobEffectInstance
    //   90: dup
    //   91: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   94: ldc 2147483647
    //   96: bipush #20
    //   98: iconst_0
    //   99: iconst_0
    //   100: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   103: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   106: pop
    //   107: aload #7
    //   109: instanceof net/minecraft/world/entity/LivingEntity
    //   112: ifeq -> 133
    //   115: aload #7
    //   117: checkcast net/minecraft/world/entity/LivingEntity
    //   120: astore #14
    //   122: aload #14
    //   124: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   127: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   130: ifne -> 180
    //   133: aload #7
    //   135: instanceof net/minecraft/world/entity/LivingEntity
    //   138: ifeq -> 180
    //   141: aload #7
    //   143: checkcast net/minecraft/world/entity/LivingEntity
    //   146: astore #15
    //   148: aload #15
    //   150: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   153: invokevirtual m_5776_ : ()Z
    //   156: ifne -> 180
    //   159: aload #15
    //   161: new net/minecraft/world/effect/MobEffectInstance
    //   164: dup
    //   165: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   168: ldc 2147483647
    //   170: iconst_3
    //   171: iconst_0
    //   172: iconst_0
    //   173: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   176: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   179: pop
    //   180: aload #7
    //   182: instanceof net/minecraft/world/entity/Mob
    //   185: ifeq -> 203
    //   188: aload #7
    //   190: checkcast net/minecraft/world/entity/Mob
    //   193: astore #14
    //   195: aload #14
    //   197: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   200: goto -> 204
    //   203: aconst_null
    //   204: instanceof net/minecraft/world/entity/LivingEntity
    //   207: ifeq -> 610
    //   210: aload #7
    //   212: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   215: ldc 'cnt_x'
    //   217: aload #7
    //   219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   222: ldc 'cnt_x'
    //   224: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   227: dconst_1
    //   228: dadd
    //   229: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   232: aload #7
    //   234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   237: ldc 'cnt_x'
    //   239: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   242: ldc2_w 10.0
    //   245: dcmpl
    //   246: ifle -> 621
    //   249: aload #7
    //   251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   254: ldc 'skill'
    //   256: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   259: dconst_0
    //   260: dcmpl
    //   261: ifne -> 621
    //   264: aload #7
    //   266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   269: ldc 'cnt_x'
    //   271: dconst_0
    //   272: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   275: aload #7
    //   277: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   280: aload #7
    //   282: instanceof net/minecraft/world/entity/LivingEntity
    //   285: ifeq -> 303
    //   288: aload #7
    //   290: checkcast net/minecraft/world/entity/LivingEntity
    //   293: astore #15
    //   295: aload #15
    //   297: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   300: goto -> 306
    //   303: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   306: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   309: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BLACK_ROPE : Lnet/minecraftforge/registries/RegistryObject;
    //   312: invokevirtual get : ()Ljava/lang/Object;
    //   315: if_acmpeq -> 368
    //   318: aload #7
    //   320: instanceof net/minecraft/world/entity/LivingEntity
    //   323: ifeq -> 350
    //   326: aload #7
    //   328: checkcast net/minecraft/world/entity/LivingEntity
    //   331: astore #16
    //   333: aload #16
    //   335: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
    //   338: invokevirtual get : ()Ljava/lang/Object;
    //   341: checkcast net/minecraft/world/effect/MobEffect
    //   344: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   347: ifne -> 368
    //   350: aload #7
    //   352: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   355: ifeq -> 368
    //   358: aload_0
    //   359: dload_1
    //   360: dload_3
    //   361: dload #5
    //   363: aload #7
    //   365: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   368: aload #7
    //   370: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   373: dstore #12
    //   375: aload #7
    //   377: instanceof net/minecraft/world/entity/LivingEntity
    //   380: ifeq -> 586
    //   383: aload #7
    //   385: checkcast net/minecraft/world/entity/LivingEntity
    //   388: astore #15
    //   390: aload #15
    //   392: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PRAYER_SONG : Lnet/minecraftforge/registries/RegistryObject;
    //   395: invokevirtual get : ()Ljava/lang/Object;
    //   398: checkcast net/minecraft/world/effect/MobEffect
    //   401: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   404: ifeq -> 586
    //   407: aload #7
    //   409: instanceof net/minecraft/world/entity/LivingEntity
    //   412: ifeq -> 439
    //   415: aload #7
    //   417: checkcast net/minecraft/world/entity/LivingEntity
    //   420: astore #16
    //   422: aload #16
    //   424: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   427: invokevirtual get : ()Ljava/lang/Object;
    //   430: checkcast net/minecraft/world/effect/MobEffect
    //   433: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   436: ifne -> 586
    //   439: invokestatic random : ()D
    //   442: ldc2_w 0.2
    //   445: dcmpg
    //   446: ifge -> 586
    //   449: dload #12
    //   451: ldc2_w 8.0
    //   454: dcmpg
    //   455: ifge -> 586
    //   458: aload #7
    //   460: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   463: ldc 'skill'
    //   465: ldc 3006.0
    //   467: invokestatic round : (F)I
    //   470: i2d
    //   471: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   474: ldc2_w 50.0
    //   477: dstore #10
    //   479: aload #7
    //   481: instanceof net/minecraft/world/entity/LivingEntity
    //   484: ifeq -> 532
    //   487: aload #7
    //   489: checkcast net/minecraft/world/entity/LivingEntity
    //   492: astore #17
    //   494: aload #17
    //   496: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   499: invokevirtual m_5776_ : ()Z
    //   502: ifne -> 532
    //   505: aload #17
    //   507: new net/minecraft/world/effect/MobEffectInstance
    //   510: dup
    //   511: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   514: invokevirtual get : ()Ljava/lang/Object;
    //   517: checkcast net/minecraft/world/effect/MobEffect
    //   520: ldc 2147483647
    //   522: iconst_0
    //   523: iconst_0
    //   524: iconst_0
    //   525: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   528: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   531: pop
    //   532: aload #7
    //   534: instanceof net/minecraft/world/entity/LivingEntity
    //   537: ifeq -> 586
    //   540: aload #7
    //   542: checkcast net/minecraft/world/entity/LivingEntity
    //   545: astore #17
    //   547: aload #17
    //   549: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   552: invokevirtual m_5776_ : ()Z
    //   555: ifne -> 586
    //   558: aload #17
    //   560: new net/minecraft/world/effect/MobEffectInstance
    //   563: dup
    //   564: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   567: invokevirtual get : ()Ljava/lang/Object;
    //   570: checkcast net/minecraft/world/effect/MobEffect
    //   573: dload #10
    //   575: d2i
    //   576: iconst_0
    //   577: iconst_0
    //   578: iconst_0
    //   579: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   582: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   585: pop
    //   586: aload #7
    //   588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   591: ldc 'skill'
    //   593: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   596: dconst_0
    //   597: dcmpl
    //   598: ifne -> 621
    //   601: aload_0
    //   602: aload #7
    //   604: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   607: goto -> 621
    //   610: aload #7
    //   612: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   615: ldc 'cnt_x'
    //   617: dconst_0
    //   618: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   621: return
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
    //   #24	-> 59
    //   #25	-> 85
    //   #27	-> 107
    //   #28	-> 133
    //   #29	-> 159
    //   #31	-> 180
    //   #32	-> 210
    //   #33	-> 232
    //   #34	-> 264
    //   #35	-> 275
    //   #36	-> 280
    //   #37	-> 318
    //   #38	-> 350
    //   #39	-> 358
    //   #43	-> 368
    //   #44	-> 375
    //   #45	-> 407
    //   #46	-> 458
    //   #47	-> 474
    //   #48	-> 479
    //   #49	-> 505
    //   #50	-> 532
    //   #51	-> 558
    //   #54	-> 586
    //   #55	-> 601
    //   #59	-> 610
    //   #62	-> 621
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   48	11	14	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   74	33	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   122	11	14	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   148	32	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   195	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   295	8	15	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   333	17	16	_livEnt14	Lnet/minecraft/world/entity/LivingEntity;
    //   422	17	16	_livEnt16	Lnet/minecraft/world/entity/LivingEntity;
    //   494	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   547	39	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   390	196	15	_livEnt15	Lnet/minecraft/world/entity/LivingEntity;
    //   0	622	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	622	1	x	D
    //   0	622	3	y	D
    //   0	622	5	z	D
    //   0	622	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	613	8	rnd	D
    //   12	610	10	tick	D
    //   15	607	12	distance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMiguelProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */