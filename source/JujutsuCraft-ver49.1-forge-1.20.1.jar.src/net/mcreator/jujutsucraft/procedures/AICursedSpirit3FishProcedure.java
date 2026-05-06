package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit3FishProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: aconst_null
    //   10: astore #9
    //   12: dconst_0
    //   13: dstore #10
    //   15: dconst_0
    //   16: dstore #12
    //   18: dconst_0
    //   19: dstore #14
    //   21: dconst_0
    //   22: dstore #16
    //   24: dconst_0
    //   25: dstore #18
    //   27: dconst_0
    //   28: dstore #20
    //   30: dconst_0
    //   31: dstore #22
    //   33: aload #7
    //   35: invokevirtual m_6084_ : ()Z
    //   38: ifeq -> 573
    //   41: aload #7
    //   43: instanceof net/minecraft/world/entity/LivingEntity
    //   46: ifeq -> 95
    //   49: aload #7
    //   51: checkcast net/minecraft/world/entity/LivingEntity
    //   54: astore #24
    //   56: aload #24
    //   58: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   61: invokevirtual m_5776_ : ()Z
    //   64: ifne -> 95
    //   67: aload #24
    //   69: new net/minecraft/world/effect/MobEffectInstance
    //   72: dup
    //   73: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   76: invokevirtual get : ()Ljava/lang/Object;
    //   79: checkcast net/minecraft/world/effect/MobEffect
    //   82: bipush #20
    //   84: bipush #9
    //   86: iconst_0
    //   87: iconst_0
    //   88: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   91: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   94: pop
    //   95: aload #7
    //   97: instanceof net/minecraft/world/entity/LivingEntity
    //   100: ifeq -> 121
    //   103: aload #7
    //   105: checkcast net/minecraft/world/entity/LivingEntity
    //   108: astore #24
    //   110: aload #24
    //   112: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   115: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   118: ifne -> 168
    //   121: aload #7
    //   123: instanceof net/minecraft/world/entity/LivingEntity
    //   126: ifeq -> 168
    //   129: aload #7
    //   131: checkcast net/minecraft/world/entity/LivingEntity
    //   134: astore #25
    //   136: aload #25
    //   138: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   141: invokevirtual m_5776_ : ()Z
    //   144: ifne -> 168
    //   147: aload #25
    //   149: new net/minecraft/world/effect/MobEffectInstance
    //   152: dup
    //   153: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   156: ldc 2147483647
    //   158: iconst_0
    //   159: iconst_0
    //   160: iconst_0
    //   161: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   164: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   167: pop
    //   168: aload #7
    //   170: instanceof net/minecraft/world/entity/LivingEntity
    //   173: ifeq -> 200
    //   176: aload #7
    //   178: checkcast net/minecraft/world/entity/LivingEntity
    //   181: astore #24
    //   183: aload #24
    //   185: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   188: invokevirtual get : ()Ljava/lang/Object;
    //   191: checkcast net/minecraft/world/effect/MobEffect
    //   194: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   197: ifne -> 519
    //   200: aload #7
    //   202: instanceof net/minecraft/world/entity/LivingEntity
    //   205: ifeq -> 224
    //   208: aload #7
    //   210: checkcast net/minecraft/world/entity/LivingEntity
    //   213: astore #25
    //   215: aload #25
    //   217: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   220: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   223: pop
    //   224: aload #7
    //   226: invokevirtual m_20160_ : ()Z
    //   229: ifne -> 519
    //   232: aload #7
    //   234: instanceof net/minecraft/world/entity/Mob
    //   237: ifeq -> 255
    //   240: aload #7
    //   242: checkcast net/minecraft/world/entity/Mob
    //   245: astore #25
    //   247: aload #25
    //   249: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   252: goto -> 256
    //   255: aconst_null
    //   256: instanceof net/minecraft/world/entity/LivingEntity
    //   259: ifeq -> 519
    //   262: aload #7
    //   264: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   267: ldc 'cnt_target'
    //   269: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   272: ldc2_w 6.0
    //   275: dcmpl
    //   276: ifle -> 519
    //   279: aload #7
    //   281: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   284: ldc 'cnt_target'
    //   286: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   289: ldc2_w 10.0
    //   292: drem
    //   293: ldc2_w 7.0
    //   296: dcmpl
    //   297: ifne -> 519
    //   300: invokestatic random : ()D
    //   303: ldc2_w 0.25
    //   306: dcmpg
    //   307: ifge -> 519
    //   310: aload #7
    //   312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   315: ldc 'canFly'
    //   317: iconst_1
    //   318: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   321: aload #7
    //   323: instanceof net/minecraft/world/entity/Mob
    //   326: ifeq -> 344
    //   329: aload #7
    //   331: checkcast net/minecraft/world/entity/Mob
    //   334: astore #26
    //   336: aload #26
    //   338: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   341: goto -> 345
    //   344: aconst_null
    //   345: invokevirtual m_20185_ : ()D
    //   348: dstore #20
    //   350: aload #7
    //   352: instanceof net/minecraft/world/entity/Mob
    //   355: ifeq -> 373
    //   358: aload #7
    //   360: checkcast net/minecraft/world/entity/Mob
    //   363: astore #27
    //   365: aload #27
    //   367: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   370: goto -> 374
    //   373: aconst_null
    //   374: invokevirtual m_20186_ : ()D
    //   377: aload #7
    //   379: instanceof net/minecraft/world/entity/Mob
    //   382: ifeq -> 400
    //   385: aload #7
    //   387: checkcast net/minecraft/world/entity/Mob
    //   390: astore #26
    //   392: aload #26
    //   394: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   397: goto -> 401
    //   400: aconst_null
    //   401: invokevirtual m_20206_ : ()F
    //   404: f2d
    //   405: ldc2_w 0.5
    //   408: dmul
    //   409: dadd
    //   410: dstore #16
    //   412: aload #7
    //   414: instanceof net/minecraft/world/entity/Mob
    //   417: ifeq -> 435
    //   420: aload #7
    //   422: checkcast net/minecraft/world/entity/Mob
    //   425: astore #26
    //   427: aload #26
    //   429: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   432: goto -> 436
    //   435: aconst_null
    //   436: invokevirtual m_20189_ : ()D
    //   439: dstore #22
    //   441: aload_0
    //   442: dload #20
    //   444: dload #16
    //   446: dload #22
    //   448: aload #7
    //   450: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   453: aload #7
    //   455: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   458: ldc 'x_power'
    //   460: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   463: ldc2_w 0.6
    //   466: dmul
    //   467: dstore #10
    //   469: aload #7
    //   471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   474: ldc 'y_power'
    //   476: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   479: ldc2_w 0.6
    //   482: dmul
    //   483: dstore #12
    //   485: aload #7
    //   487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   490: ldc 'z_power'
    //   492: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   495: ldc2_w 0.6
    //   498: dmul
    //   499: dstore #14
    //   501: aload #7
    //   503: new net/minecraft/world/phys/Vec3
    //   506: dup
    //   507: dload #10
    //   509: dload #12
    //   511: dload #14
    //   513: invokespecial <init> : (DDD)V
    //   516: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   519: aload #7
    //   521: invokevirtual m_20160_ : ()Z
    //   524: ifne -> 573
    //   527: aload #7
    //   529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   532: ldc 'friend_num_worker'
    //   534: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   537: dconst_0
    //   538: dcmpl
    //   539: ifeq -> 573
    //   542: aload #7
    //   544: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade317Entity
    //   547: ifeq -> 563
    //   550: aload_0
    //   551: dload_1
    //   552: dload_3
    //   553: dload #5
    //   555: aload #7
    //   557: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   560: goto -> 573
    //   563: aload_0
    //   564: dload_1
    //   565: dload_3
    //   566: dload #5
    //   568: aload #7
    //   570: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   573: aload #7
    //   575: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade311Entity
    //   578: ifeq -> 586
    //   581: aload #7
    //   583: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   586: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #17	-> 0
    //   #18	-> 5
    //   #19	-> 6
    //   #20	-> 9
    //   #21	-> 12
    //   #22	-> 15
    //   #23	-> 18
    //   #24	-> 21
    //   #25	-> 24
    //   #26	-> 27
    //   #27	-> 30
    //   #28	-> 33
    //   #29	-> 41
    //   #30	-> 67
    //   #31	-> 95
    //   #32	-> 121
    //   #33	-> 147
    //   #35	-> 168
    //   #36	-> 200
    //   #37	-> 215
    //   #38	-> 224
    //   #39	-> 232
    //   #40	-> 279
    //   #41	-> 300
    //   #42	-> 310
    //   #43	-> 321
    //   #44	-> 350
    //   #45	-> 412
    //   #46	-> 441
    //   #47	-> 453
    //   #48	-> 469
    //   #49	-> 485
    //   #50	-> 501
    //   #56	-> 519
    //   #57	-> 527
    //   #58	-> 542
    //   #59	-> 550
    //   #61	-> 563
    //   #66	-> 573
    //   #67	-> 581
    //   #69	-> 586
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   56	39	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   110	11	24	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   136	32	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   183	17	24	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   215	9	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   247	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   336	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   365	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   392	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   427	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   0	587	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	587	1	x	D
    //   0	587	3	y	D
    //   0	587	5	z	D
    //   0	587	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	578	8	logic_a	Z
    //   12	575	9	owner_uuid	Lnet/minecraft/world/entity/Entity;
    //   15	572	10	x_power	D
    //   18	569	12	y_power	D
    //   21	566	14	z_power	D
    //   24	563	16	y_pos	D
    //   27	560	18	speed	D
    //   30	557	20	x_pos	D
    //   33	554	22	z_pos	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit3FishProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */