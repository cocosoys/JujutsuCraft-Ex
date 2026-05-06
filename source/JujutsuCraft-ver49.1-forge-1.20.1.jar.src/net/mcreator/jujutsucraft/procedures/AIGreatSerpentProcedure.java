package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIGreatSerpentProcedure {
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
    //   20: ifeq -> 576
    //   23: aload_0
    //   24: dload_1
    //   25: dload_3
    //   26: dload #5
    //   28: aload #7
    //   30: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   33: aload_0
    //   34: aload #7
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   39: ldc2_w 5
    //   42: aload #7
    //   44: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   47: ldc 'Strength'
    //   49: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   52: ldc2_w 0.5
    //   55: dmul
    //   56: invokestatic round : (D)J
    //   59: ladd
    //   60: l2d
    //   61: dstore #12
    //   63: dload #12
    //   65: aload #7
    //   67: instanceof net/minecraft/world/entity/LivingEntity
    //   70: ifeq -> 108
    //   73: aload #7
    //   75: checkcast net/minecraft/world/entity/LivingEntity
    //   78: astore #14
    //   80: aload #14
    //   82: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   85: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   88: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   91: ifeq -> 108
    //   94: aload #14
    //   96: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   99: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   102: invokevirtual m_22115_ : ()D
    //   105: goto -> 109
    //   108: dconst_0
    //   109: ldc2_w 3.0
    //   112: dmul
    //   113: dadd
    //   114: ldc2_w 4.0
    //   117: ddiv
    //   118: ldc2_w 3.0
    //   121: invokestatic min : (DD)D
    //   124: invokestatic floor : (D)D
    //   127: invokestatic round : (D)J
    //   130: l2d
    //   131: dstore #8
    //   133: aload #7
    //   135: instanceof net/minecraft/world/entity/LivingEntity
    //   138: ifeq -> 159
    //   141: aload #7
    //   143: checkcast net/minecraft/world/entity/LivingEntity
    //   146: astore #14
    //   148: aload #14
    //   150: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   153: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   156: ifne -> 208
    //   159: aload #7
    //   161: instanceof net/minecraft/world/entity/LivingEntity
    //   164: ifeq -> 208
    //   167: aload #7
    //   169: checkcast net/minecraft/world/entity/LivingEntity
    //   172: astore #15
    //   174: aload #15
    //   176: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   179: invokevirtual m_5776_ : ()Z
    //   182: ifne -> 208
    //   185: aload #15
    //   187: new net/minecraft/world/effect/MobEffectInstance
    //   190: dup
    //   191: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   194: ldc 2147483647
    //   196: dload #12
    //   198: d2i
    //   199: iconst_0
    //   200: iconst_0
    //   201: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   204: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   207: pop
    //   208: aload #7
    //   210: instanceof net/minecraft/world/entity/LivingEntity
    //   213: ifeq -> 248
    //   216: aload #7
    //   218: checkcast net/minecraft/world/entity/LivingEntity
    //   221: astore #14
    //   223: aload #14
    //   225: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   228: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   231: ifeq -> 248
    //   234: aload #14
    //   236: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   239: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   242: invokevirtual m_19564_ : ()I
    //   245: goto -> 249
    //   248: iconst_0
    //   249: i2d
    //   250: dload #8
    //   252: dcmpg
    //   253: ifge -> 305
    //   256: aload #7
    //   258: instanceof net/minecraft/world/entity/LivingEntity
    //   261: ifeq -> 305
    //   264: aload #7
    //   266: checkcast net/minecraft/world/entity/LivingEntity
    //   269: astore #15
    //   271: aload #15
    //   273: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   276: invokevirtual m_5776_ : ()Z
    //   279: ifne -> 305
    //   282: aload #15
    //   284: new net/minecraft/world/effect/MobEffectInstance
    //   287: dup
    //   288: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   291: ldc 2147483647
    //   293: dload #8
    //   295: d2i
    //   296: iconst_0
    //   297: iconst_0
    //   298: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   301: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   304: pop
    //   305: aload #7
    //   307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   310: ldc 'skill'
    //   312: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   315: dconst_1
    //   316: dcmpl
    //   317: ifne -> 333
    //   320: aload_0
    //   321: dload_1
    //   322: dload_3
    //   323: dload #5
    //   325: aload #7
    //   327: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   330: goto -> 576
    //   333: aload #7
    //   335: new net/minecraft/world/phys/Vec3
    //   338: dup
    //   339: aload #7
    //   341: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   344: invokevirtual m_7096_ : ()D
    //   347: aload #7
    //   349: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   352: invokevirtual m_7098_ : ()D
    //   355: dconst_0
    //   356: invokestatic min : (DD)D
    //   359: aload #7
    //   361: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   364: invokevirtual m_7094_ : ()D
    //   367: invokespecial <init> : (DDD)V
    //   370: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   373: aload #7
    //   375: instanceof net/minecraft/world/entity/Mob
    //   378: ifeq -> 396
    //   381: aload #7
    //   383: checkcast net/minecraft/world/entity/Mob
    //   386: astore #14
    //   388: aload #14
    //   390: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   393: goto -> 397
    //   396: aconst_null
    //   397: instanceof net/minecraft/world/entity/LivingEntity
    //   400: ifeq -> 565
    //   403: aload #7
    //   405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   408: ldc 'cnt_x'
    //   410: aload #7
    //   412: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   415: ldc 'cnt_x'
    //   417: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   420: dconst_1
    //   421: dadd
    //   422: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   425: aload #7
    //   427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   430: ldc 'cnt_x'
    //   432: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   435: ldc2_w 10.0
    //   438: dcmpl
    //   439: ifle -> 576
    //   442: aload #7
    //   444: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   447: ldc 'skill'
    //   449: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   452: dconst_0
    //   453: dcmpl
    //   454: ifne -> 576
    //   457: aload #7
    //   459: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   462: ldc 'cnt_x'
    //   464: ldc2_w -40
    //   467: invokestatic random : ()D
    //   470: ldc2_w 20.0
    //   473: dmul
    //   474: invokestatic round : (D)J
    //   477: lsub
    //   478: l2d
    //   479: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   482: aload #7
    //   484: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   487: invokestatic random : ()D
    //   490: dconst_1
    //   491: dmul
    //   492: invokestatic ceil : (D)D
    //   495: dstore #10
    //   497: aload #7
    //   499: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   502: ldc 'skill'
    //   504: dload #10
    //   506: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   509: aload #7
    //   511: instanceof net/minecraft/world/entity/LivingEntity
    //   514: ifeq -> 562
    //   517: aload #7
    //   519: checkcast net/minecraft/world/entity/LivingEntity
    //   522: astore #15
    //   524: aload #15
    //   526: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   529: invokevirtual m_5776_ : ()Z
    //   532: ifne -> 562
    //   535: aload #15
    //   537: new net/minecraft/world/effect/MobEffectInstance
    //   540: dup
    //   541: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   544: invokevirtual get : ()Ljava/lang/Object;
    //   547: checkcast net/minecraft/world/effect/MobEffect
    //   550: ldc 2147483647
    //   552: iconst_0
    //   553: iconst_0
    //   554: iconst_0
    //   555: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   558: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   561: pop
    //   562: goto -> 576
    //   565: aload #7
    //   567: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   570: ldc 'cnt_x'
    //   572: dconst_0
    //   573: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   576: return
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
    //   #24	-> 39
    //   #26	-> 63
    //   #25	-> 124
    //   #27	-> 133
    //   #28	-> 159
    //   #29	-> 185
    //   #31	-> 208
    //   #32	-> 256
    //   #33	-> 282
    //   #35	-> 305
    //   #36	-> 320
    //   #38	-> 333
    //   #39	-> 373
    //   #40	-> 403
    //   #41	-> 425
    //   #42	-> 457
    //   #43	-> 482
    //   #45	-> 487
    //   #48	-> 497
    //   #49	-> 509
    //   #50	-> 535
    //   #53	-> 565
    //   #57	-> 576
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   80	28	14	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   148	11	14	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   174	34	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   223	25	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   271	34	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   388	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   524	38	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	577	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	577	1	x	D
    //   0	577	3	y	D
    //   0	577	5	z	D
    //   0	577	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	568	8	NUM2	D
    //   12	565	10	rnd	D
    //   15	562	12	NUM1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIGreatSerpentProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */