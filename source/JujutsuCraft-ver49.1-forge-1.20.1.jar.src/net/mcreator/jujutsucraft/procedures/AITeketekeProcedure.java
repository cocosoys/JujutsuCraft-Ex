package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AITeketekeProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: dconst_0
    //   19: dstore #15
    //   21: dconst_0
    //   22: dstore #17
    //   24: dconst_0
    //   25: dstore #19
    //   27: aload #7
    //   29: invokevirtual m_6084_ : ()Z
    //   32: ifeq -> 332
    //   35: aload_0
    //   36: dload_1
    //   37: dload_3
    //   38: dload #5
    //   40: aload #7
    //   42: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   45: ldc2_w 9.0
    //   48: dstore #11
    //   50: aload #7
    //   52: instanceof net/minecraft/world/entity/LivingEntity
    //   55: ifeq -> 76
    //   58: aload #7
    //   60: checkcast net/minecraft/world/entity/LivingEntity
    //   63: astore #21
    //   65: aload #21
    //   67: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   70: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   73: ifne -> 139
    //   76: aload #7
    //   78: aload #7
    //   80: invokevirtual getStepHeight : ()F
    //   83: fconst_2
    //   84: invokestatic max : (FF)F
    //   87: invokevirtual m_274367_ : (F)V
    //   90: aload #7
    //   92: instanceof net/minecraft/world/entity/LivingEntity
    //   95: ifeq -> 139
    //   98: aload #7
    //   100: checkcast net/minecraft/world/entity/LivingEntity
    //   103: astore #22
    //   105: aload #22
    //   107: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   110: invokevirtual m_5776_ : ()Z
    //   113: ifne -> 139
    //   116: aload #22
    //   118: new net/minecraft/world/effect/MobEffectInstance
    //   121: dup
    //   122: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   125: ldc 2147483647
    //   127: dload #11
    //   129: d2i
    //   130: iconst_0
    //   131: iconst_0
    //   132: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   135: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   138: pop
    //   139: aload #7
    //   141: instanceof net/minecraft/world/entity/LivingEntity
    //   144: ifeq -> 165
    //   147: aload #7
    //   149: checkcast net/minecraft/world/entity/LivingEntity
    //   152: astore #21
    //   154: aload #21
    //   156: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   159: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   162: ifne -> 212
    //   165: aload #7
    //   167: instanceof net/minecraft/world/entity/LivingEntity
    //   170: ifeq -> 212
    //   173: aload #7
    //   175: checkcast net/minecraft/world/entity/LivingEntity
    //   178: astore #22
    //   180: aload #22
    //   182: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   185: invokevirtual m_5776_ : ()Z
    //   188: ifne -> 212
    //   191: aload #22
    //   193: new net/minecraft/world/effect/MobEffectInstance
    //   196: dup
    //   197: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   200: ldc 2147483647
    //   202: iconst_2
    //   203: iconst_0
    //   204: iconst_0
    //   205: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   208: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   211: pop
    //   212: aload #7
    //   214: instanceof net/minecraft/world/entity/Mob
    //   217: ifeq -> 235
    //   220: aload #7
    //   222: checkcast net/minecraft/world/entity/Mob
    //   225: astore #21
    //   227: aload #21
    //   229: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   232: goto -> 236
    //   235: aconst_null
    //   236: instanceof net/minecraft/world/entity/LivingEntity
    //   239: ifeq -> 321
    //   242: aload #7
    //   244: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   247: ldc 'cnt_x'
    //   249: aload #7
    //   251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   254: ldc 'cnt_x'
    //   256: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   259: dconst_1
    //   260: dadd
    //   261: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   264: aload #7
    //   266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   269: ldc 'cnt_x'
    //   271: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   274: ldc2_w 10.0
    //   277: dcmpl
    //   278: ifle -> 332
    //   281: aload #7
    //   283: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   286: ldc 'skill'
    //   288: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   291: dconst_0
    //   292: dcmpl
    //   293: ifne -> 332
    //   296: aload #7
    //   298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   301: ldc 'cnt_x'
    //   303: dconst_0
    //   304: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   307: aload #7
    //   309: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   312: aload_0
    //   313: aload #7
    //   315: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   318: goto -> 332
    //   321: aload #7
    //   323: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   326: ldc 'cnt_x'
    //   328: dconst_0
    //   329: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   332: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 5
    //   #14	-> 6
    //   #15	-> 9
    //   #16	-> 12
    //   #17	-> 15
    //   #18	-> 18
    //   #19	-> 21
    //   #20	-> 24
    //   #21	-> 27
    //   #22	-> 35
    //   #23	-> 45
    //   #24	-> 50
    //   #25	-> 76
    //   #26	-> 90
    //   #27	-> 116
    //   #29	-> 139
    //   #30	-> 165
    //   #31	-> 191
    //   #33	-> 212
    //   #34	-> 242
    //   #35	-> 264
    //   #36	-> 296
    //   #37	-> 307
    //   #38	-> 312
    //   #41	-> 321
    //   #44	-> 332
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   65	11	21	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   105	34	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   154	11	21	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   180	32	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   227	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   0	333	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	333	1	x	D
    //   0	333	3	y	D
    //   0	333	5	z	D
    //   0	333	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	324	8	domain	Z
    //   12	321	9	rnd	D
    //   15	318	11	level_strength	D
    //   18	315	13	form	D
    //   21	312	15	tick	D
    //   24	309	17	lv_st	D
    //   27	306	19	lv_df	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AITeketekeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */