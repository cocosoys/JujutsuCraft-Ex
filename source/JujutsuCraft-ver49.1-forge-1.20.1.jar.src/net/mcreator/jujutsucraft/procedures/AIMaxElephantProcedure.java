package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIMaxElephantProcedure {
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
    //   20: ifeq -> 619
    //   23: aload_0
    //   24: dload_1
    //   25: dload_3
    //   26: dload #5
    //   28: aload #7
    //   30: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   33: aload_0
    //   34: aload #7
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   39: aload_0
    //   40: dload_1
    //   41: dload_3
    //   42: dload #5
    //   44: aload #7
    //   46: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   49: ldc2_w 7
    //   52: aload #7
    //   54: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   57: ldc 'Strength'
    //   59: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   62: ldc2_w 0.5
    //   65: dmul
    //   66: invokestatic round : (D)J
    //   69: ladd
    //   70: l2d
    //   71: dstore #12
    //   73: dload #12
    //   75: aload #7
    //   77: instanceof net/minecraft/world/entity/LivingEntity
    //   80: ifeq -> 118
    //   83: aload #7
    //   85: checkcast net/minecraft/world/entity/LivingEntity
    //   88: astore #14
    //   90: aload #14
    //   92: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   95: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   98: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   101: ifeq -> 118
    //   104: aload #14
    //   106: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   109: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   112: invokevirtual m_22115_ : ()D
    //   115: goto -> 119
    //   118: dconst_0
    //   119: ldc2_w 3.0
    //   122: dmul
    //   123: dadd
    //   124: ldc2_w 4.0
    //   127: ddiv
    //   128: ldc2_w 3.0
    //   131: invokestatic min : (DD)D
    //   134: invokestatic floor : (D)D
    //   137: invokestatic round : (D)J
    //   140: l2d
    //   141: dstore #8
    //   143: aload #7
    //   145: instanceof net/minecraft/world/entity/LivingEntity
    //   148: ifeq -> 169
    //   151: aload #7
    //   153: checkcast net/minecraft/world/entity/LivingEntity
    //   156: astore #14
    //   158: aload #14
    //   160: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   163: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   166: ifne -> 218
    //   169: aload #7
    //   171: instanceof net/minecraft/world/entity/LivingEntity
    //   174: ifeq -> 218
    //   177: aload #7
    //   179: checkcast net/minecraft/world/entity/LivingEntity
    //   182: astore #15
    //   184: aload #15
    //   186: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   189: invokevirtual m_5776_ : ()Z
    //   192: ifne -> 218
    //   195: aload #15
    //   197: new net/minecraft/world/effect/MobEffectInstance
    //   200: dup
    //   201: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   204: ldc 2147483647
    //   206: dload #12
    //   208: d2i
    //   209: iconst_0
    //   210: iconst_0
    //   211: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   214: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   217: pop
    //   218: aload #7
    //   220: instanceof net/minecraft/world/entity/LivingEntity
    //   223: ifeq -> 258
    //   226: aload #7
    //   228: checkcast net/minecraft/world/entity/LivingEntity
    //   231: astore #14
    //   233: aload #14
    //   235: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   238: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   241: ifeq -> 258
    //   244: aload #14
    //   246: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   249: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   252: invokevirtual m_19564_ : ()I
    //   255: goto -> 259
    //   258: iconst_0
    //   259: i2d
    //   260: dload #8
    //   262: dcmpg
    //   263: ifge -> 315
    //   266: aload #7
    //   268: instanceof net/minecraft/world/entity/LivingEntity
    //   271: ifeq -> 315
    //   274: aload #7
    //   276: checkcast net/minecraft/world/entity/LivingEntity
    //   279: astore #15
    //   281: aload #15
    //   283: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   286: invokevirtual m_5776_ : ()Z
    //   289: ifne -> 315
    //   292: aload #15
    //   294: new net/minecraft/world/effect/MobEffectInstance
    //   297: dup
    //   298: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   301: ldc 2147483647
    //   303: dload #8
    //   305: d2i
    //   306: iconst_0
    //   307: iconst_0
    //   308: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   311: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   314: pop
    //   315: aload #7
    //   317: instanceof net/minecraft/world/entity/Mob
    //   320: ifeq -> 338
    //   323: aload #7
    //   325: checkcast net/minecraft/world/entity/Mob
    //   328: astore #14
    //   330: aload #14
    //   332: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   335: goto -> 339
    //   338: aconst_null
    //   339: instanceof net/minecraft/world/entity/LivingEntity
    //   342: ifeq -> 608
    //   345: aload #7
    //   347: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   350: ldc 'cnt_x'
    //   352: aload #7
    //   354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   357: ldc 'cnt_x'
    //   359: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   362: dconst_1
    //   363: dadd
    //   364: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   367: aload #7
    //   369: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   372: ldc 'cnt_x'
    //   374: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   377: ldc2_w 10.0
    //   380: dcmpl
    //   381: ifle -> 619
    //   384: aload #7
    //   386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   389: ldc 'skill'
    //   391: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   394: dconst_0
    //   395: dcmpl
    //   396: ifne -> 619
    //   399: aload #7
    //   401: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   404: ifeq -> 594
    //   407: aload #7
    //   409: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   412: ldc 'domain_entity'
    //   414: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   417: ifeq -> 442
    //   420: aload #7
    //   422: invokevirtual m_20096_ : ()Z
    //   425: ifeq -> 619
    //   428: aload #7
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'flag_despawn'
    //   435: iconst_1
    //   436: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   439: goto -> 619
    //   442: aload #7
    //   444: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   447: ldc 'cnt_x'
    //   449: ldc2_w -60.0
    //   452: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   455: aload #7
    //   457: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   460: ldc2_w 5.0
    //   463: dstore #10
    //   465: aload #7
    //   467: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   470: ldc 'skill'
    //   472: ldc2_w 800.0
    //   475: dload #10
    //   477: dadd
    //   478: invokestatic round : (D)J
    //   481: l2d
    //   482: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   485: aload #7
    //   487: instanceof net/minecraft/world/entity/LivingEntity
    //   490: ifeq -> 538
    //   493: aload #7
    //   495: checkcast net/minecraft/world/entity/LivingEntity
    //   498: astore #15
    //   500: aload #15
    //   502: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   505: invokevirtual m_5776_ : ()Z
    //   508: ifne -> 538
    //   511: aload #15
    //   513: new net/minecraft/world/effect/MobEffectInstance
    //   516: dup
    //   517: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   520: invokevirtual get : ()Ljava/lang/Object;
    //   523: checkcast net/minecraft/world/effect/MobEffect
    //   526: bipush #100
    //   528: iconst_0
    //   529: iconst_0
    //   530: iconst_0
    //   531: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   534: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   537: pop
    //   538: aload #7
    //   540: instanceof net/minecraft/world/entity/LivingEntity
    //   543: ifeq -> 591
    //   546: aload #7
    //   548: checkcast net/minecraft/world/entity/LivingEntity
    //   551: astore #15
    //   553: aload #15
    //   555: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   558: invokevirtual m_5776_ : ()Z
    //   561: ifne -> 591
    //   564: aload #15
    //   566: new net/minecraft/world/effect/MobEffectInstance
    //   569: dup
    //   570: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   573: invokevirtual get : ()Ljava/lang/Object;
    //   576: checkcast net/minecraft/world/effect/MobEffect
    //   579: ldc 2147483647
    //   581: iconst_0
    //   582: iconst_0
    //   583: iconst_0
    //   584: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   587: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   590: pop
    //   591: goto -> 619
    //   594: aload #7
    //   596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   599: ldc 'cnt_x'
    //   601: dconst_0
    //   602: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   605: goto -> 619
    //   608: aload #7
    //   610: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   613: ldc 'cnt_x'
    //   615: dconst_0
    //   616: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   619: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #15	-> 0
    //   #16	-> 5
    //   #17	-> 6
    //   #18	-> 9
    //   #19	-> 12
    //   #20	-> 15
    //   #21	-> 23
    //   #22	-> 33
    //   #23	-> 39
    //   #24	-> 49
    //   #26	-> 73
    //   #25	-> 134
    //   #27	-> 143
    //   #28	-> 169
    //   #29	-> 195
    //   #31	-> 218
    //   #32	-> 266
    //   #33	-> 292
    //   #35	-> 315
    //   #36	-> 345
    //   #37	-> 367
    //   #38	-> 399
    //   #39	-> 407
    //   #40	-> 420
    //   #41	-> 428
    //   #44	-> 442
    //   #45	-> 455
    //   #46	-> 460
    //   #47	-> 465
    //   #48	-> 485
    //   #49	-> 511
    //   #50	-> 538
    //   #51	-> 564
    //   #54	-> 594
    //   #58	-> 608
    //   #61	-> 619
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   90	28	14	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   158	11	14	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   184	34	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   233	25	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   281	34	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   330	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   500	38	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   553	38	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	620	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	620	1	x	D
    //   0	620	3	y	D
    //   0	620	5	z	D
    //   0	620	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	611	8	NUM2	D
    //   12	608	10	rnd	D
    //   15	605	12	NUM1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMaxElephantProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */