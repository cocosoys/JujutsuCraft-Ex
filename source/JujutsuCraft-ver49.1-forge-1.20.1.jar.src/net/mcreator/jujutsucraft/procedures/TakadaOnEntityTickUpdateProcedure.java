package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TakadaOnEntityTickUpdateProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: aconst_null
    //   7: astore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: dconst_0
    //   19: dstore #15
    //   21: aload_0
    //   22: aload #7
    //   24: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   27: ifeq -> 421
    //   30: aload_0
    //   31: aload #7
    //   33: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   36: ldc 'OWNER_UUID'
    //   38: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   41: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   44: astore #8
    //   46: aload #8
    //   48: instanceof net/minecraft/world/entity/LivingEntity
    //   51: ifeq -> 78
    //   54: aload #8
    //   56: checkcast net/minecraft/world/entity/LivingEntity
    //   59: astore #17
    //   61: aload #17
    //   63: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   66: invokevirtual get : ()Ljava/lang/Object;
    //   69: checkcast net/minecraft/world/effect/MobEffect
    //   72: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   75: ifne -> 313
    //   78: aload #8
    //   80: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   83: ldc 'skill'
    //   85: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   88: dconst_0
    //   89: dcmpl
    //   90: ifne -> 313
    //   93: aload #7
    //   95: instanceof net/mcreator/jujutsucraft/entity/TakadaEntity
    //   98: ifeq -> 195
    //   101: aload_0
    //   102: instanceof net/minecraft/server/level/ServerLevel
    //   105: ifeq -> 192
    //   108: aload_0
    //   109: checkcast net/minecraft/server/level/ServerLevel
    //   112: astore #18
    //   114: aload #18
    //   116: getstatic net/minecraft/core/particles/ParticleTypes.f_123810_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   119: dload_1
    //   120: dload_3
    //   121: aload #7
    //   123: invokevirtual m_20206_ : ()F
    //   126: f2d
    //   127: ldc2_w 0.5
    //   130: dmul
    //   131: dadd
    //   132: dload #5
    //   134: ldc 10.0
    //   136: aload #7
    //   138: invokevirtual m_20205_ : ()F
    //   141: aload #7
    //   143: invokevirtual m_20205_ : ()F
    //   146: fmul
    //   147: aload #7
    //   149: invokevirtual m_20206_ : ()F
    //   152: fmul
    //   153: fconst_1
    //   154: fmul
    //   155: fadd
    //   156: f2i
    //   157: aload #7
    //   159: invokevirtual m_20205_ : ()F
    //   162: f2d
    //   163: ldc2_w 0.25
    //   166: dmul
    //   167: aload #7
    //   169: invokevirtual m_20206_ : ()F
    //   172: f2d
    //   173: ldc2_w 0.25
    //   176: dmul
    //   177: aload #7
    //   179: invokevirtual m_20205_ : ()F
    //   182: f2d
    //   183: ldc2_w 0.25
    //   186: dmul
    //   187: dconst_0
    //   188: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   191: pop
    //   192: goto -> 294
    //   195: aload #7
    //   197: instanceof net/mcreator/jujutsucraft/entity/JudgemanEntity
    //   200: ifeq -> 294
    //   203: aload_0
    //   204: instanceof net/minecraft/server/level/ServerLevel
    //   207: ifeq -> 294
    //   210: aload_0
    //   211: checkcast net/minecraft/server/level/ServerLevel
    //   214: astore #18
    //   216: aload #18
    //   218: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   221: dload_1
    //   222: dload_3
    //   223: aload #7
    //   225: invokevirtual m_20206_ : ()F
    //   228: f2d
    //   229: ldc2_w 0.5
    //   232: dmul
    //   233: dadd
    //   234: dload #5
    //   236: ldc 10.0
    //   238: aload #7
    //   240: invokevirtual m_20205_ : ()F
    //   243: aload #7
    //   245: invokevirtual m_20205_ : ()F
    //   248: fmul
    //   249: aload #7
    //   251: invokevirtual m_20206_ : ()F
    //   254: fmul
    //   255: fconst_1
    //   256: fmul
    //   257: fadd
    //   258: f2i
    //   259: aload #7
    //   261: invokevirtual m_20205_ : ()F
    //   264: f2d
    //   265: ldc2_w 0.25
    //   268: dmul
    //   269: aload #7
    //   271: invokevirtual m_20206_ : ()F
    //   274: f2d
    //   275: ldc2_w 0.25
    //   278: dmul
    //   279: aload #7
    //   281: invokevirtual m_20205_ : ()F
    //   284: f2d
    //   285: ldc2_w 0.25
    //   288: dmul
    //   289: dconst_0
    //   290: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   293: pop
    //   294: aload #7
    //   296: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   299: invokevirtual m_5776_ : ()Z
    //   302: ifne -> 437
    //   305: aload #7
    //   307: invokevirtual m_146870_ : ()V
    //   310: goto -> 437
    //   313: aload #7
    //   315: instanceof net/mcreator/jujutsucraft/entity/JudgemanEntity
    //   318: ifeq -> 437
    //   321: aload #8
    //   323: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   326: ldc 'skill'
    //   328: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   331: ldc2_w 2719.0
    //   334: dcmpl
    //   335: ifne -> 437
    //   338: aload #8
    //   340: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   343: ldc 'cnt3'
    //   345: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   348: ldc2_w 20.0
    //   351: dcmpl
    //   352: iflt -> 437
    //   355: aload #8
    //   357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   360: ldc 'cnt1'
    //   362: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   365: dconst_0
    //   366: dcmpl
    //   367: ifle -> 437
    //   370: aload #8
    //   372: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   375: ldc 'cnt2'
    //   377: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   380: dconst_1
    //   381: dcmpl
    //   382: iflt -> 403
    //   385: aload #7
    //   387: instanceof net/mcreator/jujutsucraft/entity/JudgemanEntity
    //   390: ifeq -> 437
    //   393: aload #7
    //   395: ldc 'judgement'
    //   397: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   400: goto -> 437
    //   403: aload #7
    //   405: instanceof net/mcreator/jujutsucraft/entity/JudgemanEntity
    //   408: ifeq -> 437
    //   411: aload #7
    //   413: ldc 'judgement_light'
    //   415: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   418: goto -> 437
    //   421: aload #7
    //   423: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   426: invokevirtual m_5776_ : ()Z
    //   429: ifne -> 437
    //   432: aload #7
    //   434: invokevirtual m_146870_ : ()V
    //   437: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #15	-> 0
    //   #16	-> 5
    //   #17	-> 6
    //   #18	-> 9
    //   #19	-> 12
    //   #20	-> 15
    //   #21	-> 18
    //   #22	-> 21
    //   #23	-> 30
    //   #24	-> 46
    //   #25	-> 93
    //   #26	-> 101
    //   #27	-> 114
    //   #28	-> 169
    //   #27	-> 188
    //   #29	-> 195
    //   #30	-> 203
    //   #31	-> 216
    //   #32	-> 271
    //   #31	-> 290
    //   #34	-> 294
    //   #35	-> 305
    //   #37	-> 313
    //   #38	-> 321
    //   #39	-> 370
    //   #40	-> 385
    //   #41	-> 393
    //   #44	-> 403
    //   #45	-> 411
    //   #52	-> 421
    //   #53	-> 432
    //   #55	-> 437
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   61	17	17	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   114	78	18	_level	Lnet/minecraft/server/level/ServerLevel;
    //   216	78	18	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	438	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	438	1	x	D
    //   0	438	3	y	D
    //   0	438	5	z	D
    //   0	438	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	429	8	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	426	9	x_pos	D
    //   15	423	11	y_pos	D
    //   18	420	13	z_pos	D
    //   21	417	15	num1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TakadaOnEntityTickUpdateProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */