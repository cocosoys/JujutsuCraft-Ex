package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AITigerFuneralProcedure {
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
    //   23: ifeq -> 433
    //   26: aload_0
    //   27: dload_1
    //   28: dload_3
    //   29: dload #5
    //   31: aload #7
    //   33: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   36: aload_0
    //   37: aload #7
    //   39: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   42: ldc2_w 6
    //   45: aload #7
    //   47: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   50: ldc 'Strength'
    //   52: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   55: ldc2_w 0.5
    //   58: dmul
    //   59: invokestatic round : (D)J
    //   62: ladd
    //   63: l2d
    //   64: dstore #14
    //   66: dload #14
    //   68: aload #7
    //   70: instanceof net/minecraft/world/entity/LivingEntity
    //   73: ifeq -> 111
    //   76: aload #7
    //   78: checkcast net/minecraft/world/entity/LivingEntity
    //   81: astore #16
    //   83: aload #16
    //   85: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   88: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   91: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   94: ifeq -> 111
    //   97: aload #16
    //   99: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   102: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   105: invokevirtual m_22115_ : ()D
    //   108: goto -> 112
    //   111: dconst_0
    //   112: ldc2_w 3.0
    //   115: dmul
    //   116: dadd
    //   117: ldc2_w 4.0
    //   120: ddiv
    //   121: ldc2_w 3.0
    //   124: invokestatic min : (DD)D
    //   127: invokestatic floor : (D)D
    //   130: invokestatic round : (D)J
    //   133: l2d
    //   134: dstore #8
    //   136: ldc2_w -60.0
    //   139: dstore #10
    //   141: aload #7
    //   143: instanceof net/minecraft/world/entity/LivingEntity
    //   146: ifeq -> 167
    //   149: aload #7
    //   151: checkcast net/minecraft/world/entity/LivingEntity
    //   154: astore #16
    //   156: aload #16
    //   158: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   161: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   164: ifne -> 216
    //   167: aload #7
    //   169: instanceof net/minecraft/world/entity/LivingEntity
    //   172: ifeq -> 216
    //   175: aload #7
    //   177: checkcast net/minecraft/world/entity/LivingEntity
    //   180: astore #17
    //   182: aload #17
    //   184: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   187: invokevirtual m_5776_ : ()Z
    //   190: ifne -> 216
    //   193: aload #17
    //   195: new net/minecraft/world/effect/MobEffectInstance
    //   198: dup
    //   199: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   202: ldc 2147483647
    //   204: dload #14
    //   206: d2i
    //   207: iconst_0
    //   208: iconst_0
    //   209: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   212: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   215: pop
    //   216: aload #7
    //   218: instanceof net/minecraft/world/entity/LivingEntity
    //   221: ifeq -> 256
    //   224: aload #7
    //   226: checkcast net/minecraft/world/entity/LivingEntity
    //   229: astore #16
    //   231: aload #16
    //   233: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   236: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   239: ifeq -> 256
    //   242: aload #16
    //   244: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   247: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   250: invokevirtual m_19564_ : ()I
    //   253: goto -> 257
    //   256: iconst_0
    //   257: i2d
    //   258: dload #8
    //   260: dcmpg
    //   261: ifge -> 313
    //   264: aload #7
    //   266: instanceof net/minecraft/world/entity/LivingEntity
    //   269: ifeq -> 313
    //   272: aload #7
    //   274: checkcast net/minecraft/world/entity/LivingEntity
    //   277: astore #17
    //   279: aload #17
    //   281: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   284: invokevirtual m_5776_ : ()Z
    //   287: ifne -> 313
    //   290: aload #17
    //   292: new net/minecraft/world/effect/MobEffectInstance
    //   295: dup
    //   296: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   299: ldc 2147483647
    //   301: dload #8
    //   303: d2i
    //   304: iconst_0
    //   305: iconst_0
    //   306: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   309: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   312: pop
    //   313: aload #7
    //   315: instanceof net/minecraft/world/entity/Mob
    //   318: ifeq -> 336
    //   321: aload #7
    //   323: checkcast net/minecraft/world/entity/Mob
    //   326: astore #16
    //   328: aload #16
    //   330: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   333: goto -> 337
    //   336: aconst_null
    //   337: instanceof net/minecraft/world/entity/LivingEntity
    //   340: ifeq -> 422
    //   343: aload #7
    //   345: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   348: ldc 'cnt_x'
    //   350: aload #7
    //   352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   355: ldc 'cnt_x'
    //   357: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   360: dconst_1
    //   361: dadd
    //   362: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   365: aload #7
    //   367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   370: ldc 'cnt_x'
    //   372: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   375: ldc2_w 10.0
    //   378: dcmpl
    //   379: ifle -> 433
    //   382: aload #7
    //   384: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   387: ldc 'skill'
    //   389: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   392: dconst_0
    //   393: dcmpl
    //   394: ifne -> 433
    //   397: aload #7
    //   399: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   402: ldc 'cnt_x'
    //   404: dconst_0
    //   405: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   408: aload #7
    //   410: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   413: aload_0
    //   414: aload #7
    //   416: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   419: goto -> 433
    //   422: aload #7
    //   424: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   427: ldc 'cnt_x'
    //   429: dconst_0
    //   430: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   433: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #13	-> 0
    //   #14	-> 5
    //   #15	-> 6
    //   #16	-> 9
    //   #17	-> 12
    //   #18	-> 15
    //   #19	-> 18
    //   #20	-> 26
    //   #21	-> 36
    //   #22	-> 42
    //   #24	-> 66
    //   #23	-> 127
    //   #25	-> 136
    //   #26	-> 141
    //   #27	-> 167
    //   #28	-> 193
    //   #30	-> 216
    //   #31	-> 264
    //   #32	-> 290
    //   #34	-> 313
    //   #35	-> 343
    //   #36	-> 365
    //   #37	-> 397
    //   #38	-> 408
    //   #39	-> 413
    //   #42	-> 422
    //   #45	-> 433
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   83	28	16	_livingEntity2	Lnet/minecraft/world/entity/LivingEntity;
    //   156	11	16	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   182	34	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   231	25	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   279	34	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   328	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   0	434	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	434	1	x	D
    //   0	434	3	y	D
    //   0	434	5	z	D
    //   0	434	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	425	8	NUM2	D
    //   12	422	10	NUM3	D
    //   15	419	12	rnd	D
    //   18	416	14	NUM1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AITigerFuneralProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */