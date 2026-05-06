package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIMimiNanaProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: iconst_0
    //   10: istore #10
    //   12: aload #7
    //   14: invokevirtual m_6084_ : ()Z
    //   17: ifeq -> 296
    //   20: aload_0
    //   21: dload_1
    //   22: dload_3
    //   23: dload #5
    //   25: aload #7
    //   27: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   30: aload #7
    //   32: instanceof net/minecraft/world/entity/LivingEntity
    //   35: ifeq -> 56
    //   38: aload #7
    //   40: checkcast net/minecraft/world/entity/LivingEntity
    //   43: astore #11
    //   45: aload #11
    //   47: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   50: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   53: ifne -> 103
    //   56: aload #7
    //   58: instanceof net/minecraft/world/entity/LivingEntity
    //   61: ifeq -> 103
    //   64: aload #7
    //   66: checkcast net/minecraft/world/entity/LivingEntity
    //   69: astore #12
    //   71: aload #12
    //   73: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   76: invokevirtual m_5776_ : ()Z
    //   79: ifne -> 103
    //   82: aload #12
    //   84: new net/minecraft/world/effect/MobEffectInstance
    //   87: dup
    //   88: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   91: ldc 2147483647
    //   93: iconst_2
    //   94: iconst_0
    //   95: iconst_0
    //   96: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   99: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   102: pop
    //   103: aload #7
    //   105: instanceof net/minecraft/world/entity/LivingEntity
    //   108: ifeq -> 129
    //   111: aload #7
    //   113: checkcast net/minecraft/world/entity/LivingEntity
    //   116: astore #11
    //   118: aload #11
    //   120: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   123: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   126: ifne -> 176
    //   129: aload #7
    //   131: instanceof net/minecraft/world/entity/LivingEntity
    //   134: ifeq -> 176
    //   137: aload #7
    //   139: checkcast net/minecraft/world/entity/LivingEntity
    //   142: astore #12
    //   144: aload #12
    //   146: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   149: invokevirtual m_5776_ : ()Z
    //   152: ifne -> 176
    //   155: aload #12
    //   157: new net/minecraft/world/effect/MobEffectInstance
    //   160: dup
    //   161: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   164: ldc 2147483647
    //   166: iconst_0
    //   167: iconst_0
    //   168: iconst_0
    //   169: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   172: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   175: pop
    //   176: aload #7
    //   178: instanceof net/minecraft/world/entity/Mob
    //   181: ifeq -> 199
    //   184: aload #7
    //   186: checkcast net/minecraft/world/entity/Mob
    //   189: astore #11
    //   191: aload #11
    //   193: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   196: goto -> 200
    //   199: aconst_null
    //   200: instanceof net/minecraft/world/entity/LivingEntity
    //   203: ifeq -> 285
    //   206: aload #7
    //   208: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   211: ldc 'cnt_x'
    //   213: aload #7
    //   215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   218: ldc 'cnt_x'
    //   220: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   223: dconst_1
    //   224: dadd
    //   225: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   228: aload #7
    //   230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   233: ldc 'cnt_x'
    //   235: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   238: ldc2_w 10.0
    //   241: dcmpl
    //   242: ifle -> 296
    //   245: aload #7
    //   247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   250: ldc 'skill'
    //   252: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   255: dconst_0
    //   256: dcmpl
    //   257: ifne -> 296
    //   260: aload #7
    //   262: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   265: ldc 'cnt_x'
    //   267: dconst_0
    //   268: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   271: aload #7
    //   273: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   276: aload_0
    //   277: aload #7
    //   279: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   282: goto -> 296
    //   285: aload #7
    //   287: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   290: ldc 'cnt_x'
    //   292: dconst_0
    //   293: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   296: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 5
    //   #14	-> 6
    //   #15	-> 9
    //   #16	-> 12
    //   #17	-> 20
    //   #18	-> 30
    //   #19	-> 56
    //   #20	-> 82
    //   #22	-> 103
    //   #23	-> 129
    //   #24	-> 155
    //   #26	-> 176
    //   #27	-> 206
    //   #28	-> 228
    //   #29	-> 260
    //   #30	-> 271
    //   #31	-> 276
    //   #34	-> 285
    //   #37	-> 296
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   45	11	11	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   71	32	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   118	11	11	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   144	32	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   191	8	11	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   0	297	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	297	1	x	D
    //   0	297	3	y	D
    //   0	297	5	z	D
    //   0	297	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	288	8	rnd	D
    //   12	285	10	weapon	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMimiNanaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */