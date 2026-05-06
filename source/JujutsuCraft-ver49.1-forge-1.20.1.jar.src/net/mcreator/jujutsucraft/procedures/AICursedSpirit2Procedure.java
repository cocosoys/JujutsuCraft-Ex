package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit2Procedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: aload #7
    //   11: invokevirtual m_6084_ : ()Z
    //   14: ifeq -> 340
    //   17: aload_0
    //   18: dload_1
    //   19: dload_3
    //   20: dload #5
    //   22: aload #7
    //   24: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   27: aload #7
    //   29: instanceof net/minecraft/world/entity/LivingEntity
    //   32: ifeq -> 59
    //   35: aload #7
    //   37: checkcast net/minecraft/world/entity/LivingEntity
    //   40: astore #10
    //   42: aload #10
    //   44: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   47: invokevirtual get : ()Ljava/lang/Object;
    //   50: checkcast net/minecraft/world/effect/MobEffect
    //   53: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   56: ifne -> 83
    //   59: aload #7
    //   61: instanceof net/minecraft/world/entity/LivingEntity
    //   64: ifeq -> 83
    //   67: aload #7
    //   69: checkcast net/minecraft/world/entity/LivingEntity
    //   72: astore #11
    //   74: aload #11
    //   76: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   79: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   82: pop
    //   83: aload #7
    //   85: instanceof net/minecraft/world/entity/LivingEntity
    //   88: ifeq -> 123
    //   91: aload #7
    //   93: checkcast net/minecraft/world/entity/LivingEntity
    //   96: astore #10
    //   98: aload #10
    //   100: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   103: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   106: ifeq -> 123
    //   109: aload #10
    //   111: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   114: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   117: invokevirtual m_19564_ : ()I
    //   120: goto -> 124
    //   123: iconst_0
    //   124: iconst_5
    //   125: if_icmpge -> 175
    //   128: aload #7
    //   130: instanceof net/minecraft/world/entity/LivingEntity
    //   133: ifeq -> 175
    //   136: aload #7
    //   138: checkcast net/minecraft/world/entity/LivingEntity
    //   141: astore #11
    //   143: aload #11
    //   145: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   148: invokevirtual m_5776_ : ()Z
    //   151: ifne -> 175
    //   154: aload #11
    //   156: new net/minecraft/world/effect/MobEffectInstance
    //   159: dup
    //   160: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   163: ldc 2147483647
    //   165: iconst_5
    //   166: iconst_0
    //   167: iconst_0
    //   168: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   171: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   174: pop
    //   175: aload #7
    //   177: instanceof net/minecraft/world/entity/LivingEntity
    //   180: ifeq -> 201
    //   183: aload #7
    //   185: checkcast net/minecraft/world/entity/LivingEntity
    //   188: astore #10
    //   190: aload #10
    //   192: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   195: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   198: ifne -> 248
    //   201: aload #7
    //   203: instanceof net/minecraft/world/entity/LivingEntity
    //   206: ifeq -> 248
    //   209: aload #7
    //   211: checkcast net/minecraft/world/entity/LivingEntity
    //   214: astore #11
    //   216: aload #11
    //   218: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   221: invokevirtual m_5776_ : ()Z
    //   224: ifne -> 248
    //   227: aload #11
    //   229: new net/minecraft/world/effect/MobEffectInstance
    //   232: dup
    //   233: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   236: ldc 2147483647
    //   238: iconst_1
    //   239: iconst_0
    //   240: iconst_0
    //   241: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   244: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   247: pop
    //   248: aload #7
    //   250: instanceof net/minecraft/world/entity/Mob
    //   253: ifeq -> 271
    //   256: aload #7
    //   258: checkcast net/minecraft/world/entity/Mob
    //   261: astore #10
    //   263: aload #10
    //   265: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   268: goto -> 272
    //   271: aconst_null
    //   272: instanceof net/minecraft/world/entity/LivingEntity
    //   275: ifeq -> 303
    //   278: aload #7
    //   280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   283: ldc 'cnt_x'
    //   285: aload #7
    //   287: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   290: ldc 'cnt_x'
    //   292: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   295: dconst_1
    //   296: dadd
    //   297: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   300: goto -> 314
    //   303: aload #7
    //   305: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   308: ldc 'cnt_x'
    //   310: dconst_0
    //   311: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   314: aload #7
    //   316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   319: ldc 'skill'
    //   321: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   324: dconst_0
    //   325: dcmpl
    //   326: ifeq -> 340
    //   329: aload #7
    //   331: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   334: ldc 'skill'
    //   336: dconst_0
    //   337: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   340: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 17
    //   #19	-> 27
    //   #20	-> 59
    //   #21	-> 74
    //   #23	-> 83
    //   #24	-> 128
    //   #25	-> 154
    //   #27	-> 175
    //   #28	-> 201
    //   #29	-> 227
    //   #31	-> 248
    //   #32	-> 278
    //   #34	-> 303
    //   #36	-> 314
    //   #37	-> 329
    //   #40	-> 340
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   42	17	10	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   74	9	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   98	25	10	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   143	32	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   190	11	10	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   216	32	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   263	8	10	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   0	341	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	341	1	x	D
    //   0	341	3	y	D
    //   0	341	5	z	D
    //   0	341	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	332	8	rnd	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */