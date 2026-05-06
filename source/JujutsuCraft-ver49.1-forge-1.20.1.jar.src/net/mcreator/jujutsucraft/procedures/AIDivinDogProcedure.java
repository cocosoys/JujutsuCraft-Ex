package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIDivinDogProcedure {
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
    //   21: aload #7
    //   23: invokevirtual m_6084_ : ()Z
    //   26: ifeq -> 668
    //   29: aload_0
    //   30: dload_1
    //   31: dload_3
    //   32: dload #5
    //   34: aload #7
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   39: aload_0
    //   40: aload #7
    //   42: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   45: aload #7
    //   47: instanceof net/mcreator/jujutsucraft/entity/DivineDogTotalityEntity
    //   50: ifeq -> 90
    //   53: ldc2_w 6
    //   56: aload #7
    //   58: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   61: ldc 'Strength'
    //   63: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   66: ldc2_w 0.5
    //   69: dmul
    //   70: invokestatic round : (D)J
    //   73: ladd
    //   74: l2d
    //   75: dstore #16
    //   77: ldc2_w 2.0
    //   80: dstore #8
    //   82: ldc2_w -60.0
    //   85: dstore #10
    //   87: goto -> 159
    //   90: ldc2_w 3
    //   93: aload #7
    //   95: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   98: ldc 'Strength'
    //   100: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   103: ldc2_w 0.5
    //   106: dmul
    //   107: invokestatic round : (D)J
    //   110: ladd
    //   111: l2d
    //   112: dstore #16
    //   114: dconst_1
    //   115: dstore #8
    //   117: ldc2_w -60.0
    //   120: dstore #10
    //   122: aload #7
    //   124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   127: ldc 'cnt_howl'
    //   129: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   132: dconst_0
    //   133: dcmpg
    //   134: ifge -> 159
    //   137: aload #7
    //   139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   142: ldc 'cnt_howl'
    //   144: aload #7
    //   146: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   149: ldc 'cnt_howl'
    //   151: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   154: dconst_1
    //   155: dadd
    //   156: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   159: dload #16
    //   161: aload #7
    //   163: instanceof net/minecraft/world/entity/LivingEntity
    //   166: ifeq -> 204
    //   169: aload #7
    //   171: checkcast net/minecraft/world/entity/LivingEntity
    //   174: astore #18
    //   176: aload #18
    //   178: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   181: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   184: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   187: ifeq -> 204
    //   190: aload #18
    //   192: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   195: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   198: invokevirtual m_22115_ : ()D
    //   201: goto -> 205
    //   204: dconst_0
    //   205: ldc2_w 3.0
    //   208: dmul
    //   209: dadd
    //   210: ldc2_w 4.0
    //   213: ddiv
    //   214: ldc2_w 3.0
    //   217: invokestatic min : (DD)D
    //   220: invokestatic floor : (D)D
    //   223: invokestatic round : (D)J
    //   226: l2d
    //   227: dstore #14
    //   229: aload #7
    //   231: instanceof net/minecraft/world/entity/LivingEntity
    //   234: ifeq -> 255
    //   237: aload #7
    //   239: checkcast net/minecraft/world/entity/LivingEntity
    //   242: astore #18
    //   244: aload #18
    //   246: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   249: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   252: ifne -> 304
    //   255: aload #7
    //   257: instanceof net/minecraft/world/entity/LivingEntity
    //   260: ifeq -> 304
    //   263: aload #7
    //   265: checkcast net/minecraft/world/entity/LivingEntity
    //   268: astore #19
    //   270: aload #19
    //   272: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   275: invokevirtual m_5776_ : ()Z
    //   278: ifne -> 304
    //   281: aload #19
    //   283: new net/minecraft/world/effect/MobEffectInstance
    //   286: dup
    //   287: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   290: ldc 2147483647
    //   292: dload #16
    //   294: d2i
    //   295: iconst_0
    //   296: iconst_0
    //   297: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   300: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   303: pop
    //   304: aload #7
    //   306: instanceof net/minecraft/world/entity/LivingEntity
    //   309: ifeq -> 344
    //   312: aload #7
    //   314: checkcast net/minecraft/world/entity/LivingEntity
    //   317: astore #18
    //   319: aload #18
    //   321: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   324: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   327: ifeq -> 344
    //   330: aload #18
    //   332: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   335: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   338: invokevirtual m_19564_ : ()I
    //   341: goto -> 345
    //   344: iconst_0
    //   345: i2d
    //   346: dload #14
    //   348: dcmpg
    //   349: ifge -> 401
    //   352: aload #7
    //   354: instanceof net/minecraft/world/entity/LivingEntity
    //   357: ifeq -> 401
    //   360: aload #7
    //   362: checkcast net/minecraft/world/entity/LivingEntity
    //   365: astore #19
    //   367: aload #19
    //   369: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   372: invokevirtual m_5776_ : ()Z
    //   375: ifne -> 401
    //   378: aload #19
    //   380: new net/minecraft/world/effect/MobEffectInstance
    //   383: dup
    //   384: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   387: ldc 2147483647
    //   389: dload #14
    //   391: d2i
    //   392: iconst_0
    //   393: iconst_0
    //   394: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   397: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   400: pop
    //   401: aload #7
    //   403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   406: ldc 'skill'
    //   408: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   411: dconst_1
    //   412: dcmpl
    //   413: ifne -> 429
    //   416: aload_0
    //   417: dload_1
    //   418: dload_3
    //   419: dload #5
    //   421: aload #7
    //   423: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   426: goto -> 668
    //   429: aload #7
    //   431: instanceof net/minecraft/world/entity/Mob
    //   434: ifeq -> 452
    //   437: aload #7
    //   439: checkcast net/minecraft/world/entity/Mob
    //   442: astore #18
    //   444: aload #18
    //   446: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   449: goto -> 453
    //   452: aconst_null
    //   453: instanceof net/minecraft/world/entity/LivingEntity
    //   456: ifne -> 476
    //   459: aload #7
    //   461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   464: ldc 'cnt_target'
    //   466: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   469: ldc2_w 6.0
    //   472: dcmpl
    //   473: ifle -> 657
    //   476: aload #7
    //   478: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   481: ldc 'cnt_x'
    //   483: aload #7
    //   485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   488: ldc 'cnt_x'
    //   490: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   493: dconst_1
    //   494: dadd
    //   495: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   498: aload #7
    //   500: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   503: ldc 'cnt_x'
    //   505: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   508: ldc2_w 10.0
    //   511: dcmpl
    //   512: ifle -> 668
    //   515: aload #7
    //   517: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   520: ldc 'skill'
    //   522: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   525: dconst_0
    //   526: dcmpl
    //   527: ifne -> 668
    //   530: aload #7
    //   532: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   535: aload #7
    //   537: instanceof net/mcreator/jujutsucraft/entity/DivineDogTotalityEntity
    //   540: ifeq -> 563
    //   543: aload #7
    //   545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   548: ldc 'cnt_x'
    //   550: dconst_0
    //   551: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   554: aload_0
    //   555: aload #7
    //   557: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   560: goto -> 668
    //   563: aload #7
    //   565: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   568: ldc 'cnt_x'
    //   570: dload #10
    //   572: dload #10
    //   574: ldc2_w 2.0
    //   577: ddiv
    //   578: invokestatic random : ()D
    //   581: dmul
    //   582: invokestatic round : (D)J
    //   585: l2d
    //   586: dadd
    //   587: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   590: aload #7
    //   592: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   595: ldc 'skill'
    //   597: dconst_1
    //   598: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   601: aload #7
    //   603: instanceof net/minecraft/world/entity/LivingEntity
    //   606: ifeq -> 654
    //   609: aload #7
    //   611: checkcast net/minecraft/world/entity/LivingEntity
    //   614: astore #19
    //   616: aload #19
    //   618: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   621: invokevirtual m_5776_ : ()Z
    //   624: ifne -> 654
    //   627: aload #19
    //   629: new net/minecraft/world/effect/MobEffectInstance
    //   632: dup
    //   633: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   636: invokevirtual get : ()Ljava/lang/Object;
    //   639: checkcast net/minecraft/world/effect/MobEffect
    //   642: ldc 2147483647
    //   644: iconst_0
    //   645: iconst_0
    //   646: iconst_0
    //   647: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   650: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   653: pop
    //   654: goto -> 668
    //   657: aload #7
    //   659: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   662: ldc 'cnt_x'
    //   664: dconst_0
    //   665: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   668: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 5
    //   #18	-> 6
    //   #19	-> 9
    //   #20	-> 12
    //   #21	-> 15
    //   #22	-> 18
    //   #23	-> 21
    //   #24	-> 29
    //   #25	-> 39
    //   #26	-> 45
    //   #27	-> 53
    //   #28	-> 77
    //   #29	-> 82
    //   #31	-> 90
    //   #32	-> 114
    //   #33	-> 117
    //   #34	-> 122
    //   #35	-> 137
    //   #39	-> 159
    //   #38	-> 220
    //   #40	-> 229
    //   #41	-> 255
    //   #42	-> 281
    //   #44	-> 304
    //   #45	-> 352
    //   #46	-> 378
    //   #48	-> 401
    //   #49	-> 416
    //   #51	-> 429
    //   #52	-> 476
    //   #53	-> 498
    //   #54	-> 530
    //   #55	-> 535
    //   #56	-> 543
    //   #57	-> 554
    //   #59	-> 563
    //   #60	-> 590
    //   #61	-> 601
    //   #62	-> 627
    //   #66	-> 657
    //   #70	-> 668
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   176	28	18	_livingEntity7	Lnet/minecraft/world/entity/LivingEntity;
    //   244	11	18	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   270	34	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   319	25	18	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   367	34	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   444	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   616	38	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	669	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	669	1	x	D
    //   0	669	3	y	D
    //   0	669	5	z	D
    //   0	669	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	660	8	NUM2	D
    //   12	657	10	NUM3	D
    //   15	654	12	rnd	D
    //   18	651	14	level_resistance	D
    //   21	648	16	NUM1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIDivinDogProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */