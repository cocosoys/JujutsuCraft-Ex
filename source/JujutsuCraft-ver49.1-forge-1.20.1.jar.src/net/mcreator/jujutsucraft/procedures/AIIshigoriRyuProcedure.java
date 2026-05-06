package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIIshigoriRyuProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: iconst_0
    //   13: istore #12
    //   15: aload #7
    //   17: invokevirtual m_6084_ : ()Z
    //   20: ifeq -> 659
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
    //   46: astore #13
    //   48: aload #13
    //   50: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   53: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   56: ifne -> 107
    //   59: aload #7
    //   61: instanceof net/minecraft/world/entity/LivingEntity
    //   64: ifeq -> 107
    //   67: aload #7
    //   69: checkcast net/minecraft/world/entity/LivingEntity
    //   72: astore #14
    //   74: aload #14
    //   76: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   79: invokevirtual m_5776_ : ()Z
    //   82: ifne -> 107
    //   85: aload #14
    //   87: new net/minecraft/world/effect/MobEffectInstance
    //   90: dup
    //   91: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   94: ldc 2147483647
    //   96: bipush #16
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
    //   120: astore #13
    //   122: aload #13
    //   124: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   127: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   130: ifne -> 180
    //   133: aload #7
    //   135: instanceof net/minecraft/world/entity/LivingEntity
    //   138: ifeq -> 180
    //   141: aload #7
    //   143: checkcast net/minecraft/world/entity/LivingEntity
    //   146: astore #14
    //   148: aload #14
    //   150: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   153: invokevirtual m_5776_ : ()Z
    //   156: ifne -> 180
    //   159: aload #14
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
    //   193: astore #13
    //   195: aload #13
    //   197: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   200: goto -> 204
    //   203: aconst_null
    //   204: instanceof net/minecraft/world/entity/LivingEntity
    //   207: ifeq -> 648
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
    //   246: ifle -> 659
    //   249: aload #7
    //   251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   254: ldc 'skill'
    //   256: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   259: dconst_0
    //   260: dcmpl
    //   261: ifne -> 659
    //   264: aload #7
    //   266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   269: ldc 'cnt_x'
    //   271: dconst_0
    //   272: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   275: aload #7
    //   277: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   280: aload #7
    //   282: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   285: ifeq -> 459
    //   288: aload #7
    //   290: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   293: ldc2_w 8.0
    //   296: dcmpl
    //   297: ifle -> 459
    //   300: invokestatic random : ()D
    //   303: ldc2_w 0.7
    //   306: dcmpg
    //   307: ifge -> 323
    //   310: ldc2_w 5.0
    //   313: dstore #8
    //   315: ldc2_w 100.0
    //   318: dstore #10
    //   320: goto -> 333
    //   323: ldc2_w 6.0
    //   326: dstore #8
    //   328: ldc2_w 150.0
    //   331: dstore #10
    //   333: aload #7
    //   335: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   338: ldc 'skill'
    //   340: ldc2_w 1200.0
    //   343: dload #8
    //   345: dadd
    //   346: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   349: aload #7
    //   351: instanceof net/minecraft/world/entity/LivingEntity
    //   354: ifeq -> 403
    //   357: aload #7
    //   359: checkcast net/minecraft/world/entity/LivingEntity
    //   362: astore #14
    //   364: aload #14
    //   366: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   369: invokevirtual m_5776_ : ()Z
    //   372: ifne -> 403
    //   375: aload #14
    //   377: new net/minecraft/world/effect/MobEffectInstance
    //   380: dup
    //   381: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   384: invokevirtual get : ()Ljava/lang/Object;
    //   387: checkcast net/minecraft/world/effect/MobEffect
    //   390: dload #10
    //   392: d2i
    //   393: iconst_0
    //   394: iconst_0
    //   395: iconst_0
    //   396: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   399: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   402: pop
    //   403: aload #7
    //   405: instanceof net/minecraft/world/entity/LivingEntity
    //   408: ifeq -> 456
    //   411: aload #7
    //   413: checkcast net/minecraft/world/entity/LivingEntity
    //   416: astore #14
    //   418: aload #14
    //   420: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   423: invokevirtual m_5776_ : ()Z
    //   426: ifne -> 456
    //   429: aload #14
    //   431: new net/minecraft/world/effect/MobEffectInstance
    //   434: dup
    //   435: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   438: invokevirtual get : ()Ljava/lang/Object;
    //   441: checkcast net/minecraft/world/effect/MobEffect
    //   444: ldc 2147483647
    //   446: iconst_0
    //   447: iconst_0
    //   448: iconst_0
    //   449: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   452: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   455: pop
    //   456: goto -> 659
    //   459: aload_0
    //   460: dload_1
    //   461: dload_3
    //   462: dload #5
    //   464: aload #7
    //   466: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   469: ifne -> 503
    //   472: aload #7
    //   474: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   477: ifeq -> 639
    //   480: aload_0
    //   481: dload_1
    //   482: dload_3
    //   483: dload #5
    //   485: aload #7
    //   487: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   490: ifne -> 639
    //   493: invokestatic random : ()D
    //   496: ldc2_w 0.1
    //   499: dcmpg
    //   500: ifge -> 639
    //   503: ldc2_w 20.0
    //   506: dstore #8
    //   508: ldc2_w 20.0
    //   511: dstore #10
    //   513: aload #7
    //   515: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   518: ldc 'skill'
    //   520: ldc2_w 1200.0
    //   523: dload #8
    //   525: dadd
    //   526: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   529: aload #7
    //   531: instanceof net/minecraft/world/entity/LivingEntity
    //   534: ifeq -> 582
    //   537: aload #7
    //   539: checkcast net/minecraft/world/entity/LivingEntity
    //   542: astore #14
    //   544: aload #14
    //   546: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   549: invokevirtual m_5776_ : ()Z
    //   552: ifne -> 582
    //   555: aload #14
    //   557: new net/minecraft/world/effect/MobEffectInstance
    //   560: dup
    //   561: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   564: invokevirtual get : ()Ljava/lang/Object;
    //   567: checkcast net/minecraft/world/effect/MobEffect
    //   570: ldc 2147483647
    //   572: iconst_0
    //   573: iconst_0
    //   574: iconst_0
    //   575: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   578: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   581: pop
    //   582: aload #7
    //   584: instanceof net/minecraft/world/entity/LivingEntity
    //   587: ifeq -> 636
    //   590: aload #7
    //   592: checkcast net/minecraft/world/entity/LivingEntity
    //   595: astore #14
    //   597: aload #14
    //   599: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   602: invokevirtual m_5776_ : ()Z
    //   605: ifne -> 636
    //   608: aload #14
    //   610: new net/minecraft/world/effect/MobEffectInstance
    //   613: dup
    //   614: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   617: invokevirtual get : ()Ljava/lang/Object;
    //   620: checkcast net/minecraft/world/effect/MobEffect
    //   623: dload #10
    //   625: d2i
    //   626: iconst_0
    //   627: iconst_0
    //   628: iconst_0
    //   629: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   632: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   635: pop
    //   636: goto -> 659
    //   639: aload_0
    //   640: aload #7
    //   642: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   645: goto -> 659
    //   648: aload #7
    //   650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   653: ldc 'cnt_x'
    //   655: dconst_0
    //   656: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   659: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 15
    //   #20	-> 23
    //   #21	-> 33
    //   #22	-> 59
    //   #23	-> 85
    //   #25	-> 107
    //   #26	-> 133
    //   #27	-> 159
    //   #29	-> 180
    //   #30	-> 210
    //   #31	-> 232
    //   #32	-> 264
    //   #33	-> 275
    //   #34	-> 280
    //   #35	-> 300
    //   #36	-> 310
    //   #37	-> 315
    //   #39	-> 323
    //   #40	-> 328
    //   #42	-> 333
    //   #43	-> 349
    //   #44	-> 375
    //   #45	-> 403
    //   #46	-> 429
    //   #47	-> 459
    //   #48	-> 503
    //   #49	-> 508
    //   #50	-> 513
    //   #51	-> 529
    //   #52	-> 555
    //   #53	-> 582
    //   #54	-> 608
    //   #56	-> 639
    //   #60	-> 648
    //   #63	-> 659
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   48	11	13	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   74	33	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   122	11	13	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   148	32	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   195	8	13	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   364	39	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   418	38	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   544	38	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   597	39	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	660	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	660	1	x	D
    //   0	660	3	y	D
    //   0	660	5	z	D
    //   0	660	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	651	8	rnd	D
    //   12	648	10	tick	D
    //   15	645	12	domain	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIIshigoriRyuProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */