package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpiritGrade17Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: aload #7
    //   14: invokevirtual m_6084_ : ()Z
    //   17: ifeq -> 351
    //   20: aload_0
    //   21: dload_1
    //   22: dload_3
    //   23: dload #5
    //   25: aload #7
    //   27: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   30: aload #7
    //   32: instanceof net/minecraft/world/entity/LivingEntity
    //   35: ifeq -> 84
    //   38: aload #7
    //   40: checkcast net/minecraft/world/entity/LivingEntity
    //   43: astore #12
    //   45: aload #12
    //   47: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   50: invokevirtual m_5776_ : ()Z
    //   53: ifne -> 84
    //   56: aload #12
    //   58: new net/minecraft/world/effect/MobEffectInstance
    //   61: dup
    //   62: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   65: invokevirtual get : ()Ljava/lang/Object;
    //   68: checkcast net/minecraft/world/effect/MobEffect
    //   71: bipush #10
    //   73: bipush #10
    //   75: iconst_0
    //   76: iconst_0
    //   77: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   80: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   83: pop
    //   84: aload #7
    //   86: instanceof net/minecraft/world/entity/LivingEntity
    //   89: ifeq -> 110
    //   92: aload #7
    //   94: checkcast net/minecraft/world/entity/LivingEntity
    //   97: astore #12
    //   99: aload #12
    //   101: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   104: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   107: ifne -> 158
    //   110: aload #7
    //   112: instanceof net/minecraft/world/entity/LivingEntity
    //   115: ifeq -> 158
    //   118: aload #7
    //   120: checkcast net/minecraft/world/entity/LivingEntity
    //   123: astore #13
    //   125: aload #13
    //   127: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   130: invokevirtual m_5776_ : ()Z
    //   133: ifne -> 158
    //   136: aload #13
    //   138: new net/minecraft/world/effect/MobEffectInstance
    //   141: dup
    //   142: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   145: ldc 2147483647
    //   147: bipush #9
    //   149: iconst_0
    //   150: iconst_0
    //   151: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   154: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   157: pop
    //   158: aload #7
    //   160: instanceof net/minecraft/world/entity/LivingEntity
    //   163: ifeq -> 184
    //   166: aload #7
    //   168: checkcast net/minecraft/world/entity/LivingEntity
    //   171: astore #12
    //   173: aload #12
    //   175: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   178: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   181: ifne -> 231
    //   184: aload #7
    //   186: instanceof net/minecraft/world/entity/LivingEntity
    //   189: ifeq -> 231
    //   192: aload #7
    //   194: checkcast net/minecraft/world/entity/LivingEntity
    //   197: astore #13
    //   199: aload #13
    //   201: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   204: invokevirtual m_5776_ : ()Z
    //   207: ifne -> 231
    //   210: aload #13
    //   212: new net/minecraft/world/effect/MobEffectInstance
    //   215: dup
    //   216: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   219: ldc 2147483647
    //   221: iconst_2
    //   222: iconst_0
    //   223: iconst_0
    //   224: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   227: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   230: pop
    //   231: aload #7
    //   233: instanceof net/minecraft/world/entity/Mob
    //   236: ifeq -> 254
    //   239: aload #7
    //   241: checkcast net/minecraft/world/entity/Mob
    //   244: astore #12
    //   246: aload #12
    //   248: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   251: goto -> 255
    //   254: aconst_null
    //   255: instanceof net/minecraft/world/entity/LivingEntity
    //   258: ifeq -> 340
    //   261: aload #7
    //   263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   266: ldc 'cnt_x'
    //   268: aload #7
    //   270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   273: ldc 'cnt_x'
    //   275: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   278: dconst_1
    //   279: dadd
    //   280: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   283: aload #7
    //   285: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   288: ldc 'cnt_x'
    //   290: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   293: ldc2_w 10.0
    //   296: dcmpl
    //   297: ifle -> 351
    //   300: aload #7
    //   302: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   305: ldc 'skill'
    //   307: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   310: dconst_0
    //   311: dcmpl
    //   312: ifne -> 351
    //   315: aload #7
    //   317: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   320: ldc 'cnt_x'
    //   322: dconst_0
    //   323: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   326: aload #7
    //   328: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   331: aload_0
    //   332: aload #7
    //   334: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   337: goto -> 351
    //   340: aload #7
    //   342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   345: ldc 'cnt_x'
    //   347: dconst_0
    //   348: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   351: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 20
    //   #20	-> 30
    //   #21	-> 56
    //   #22	-> 84
    //   #23	-> 110
    //   #24	-> 136
    //   #26	-> 158
    //   #27	-> 184
    //   #28	-> 210
    //   #30	-> 231
    //   #31	-> 261
    //   #32	-> 283
    //   #33	-> 315
    //   #34	-> 326
    //   #35	-> 331
    //   #38	-> 340
    //   #41	-> 351
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   45	39	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   99	11	12	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   125	33	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   173	11	12	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   199	32	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   246	8	12	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   0	352	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	352	1	x	D
    //   0	352	3	y	D
    //   0	352	5	z	D
    //   0	352	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	343	8	rnd	D
    //   12	340	10	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpiritGrade17Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */