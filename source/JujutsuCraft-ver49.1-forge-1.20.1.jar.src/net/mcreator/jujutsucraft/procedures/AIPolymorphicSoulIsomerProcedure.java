package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIPolymorphicSoulIsomerProcedure {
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
    //   23: ifeq -> 330
    //   26: aload_0
    //   27: dload_1
    //   28: dload_3
    //   29: dload #5
    //   31: aload #7
    //   33: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   36: aload #7
    //   38: instanceof net/minecraft/world/entity/LivingEntity
    //   41: ifeq -> 68
    //   44: aload #7
    //   46: checkcast net/minecraft/world/entity/LivingEntity
    //   49: astore #16
    //   51: aload #16
    //   53: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   56: invokevirtual get : ()Ljava/lang/Object;
    //   59: checkcast net/minecraft/world/effect/MobEffect
    //   62: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   65: ifne -> 92
    //   68: aload #7
    //   70: instanceof net/minecraft/world/entity/LivingEntity
    //   73: ifeq -> 92
    //   76: aload #7
    //   78: checkcast net/minecraft/world/entity/LivingEntity
    //   81: astore #17
    //   83: aload #17
    //   85: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   88: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   91: pop
    //   92: aload #7
    //   94: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   97: ldc 'KnockbackFix'
    //   99: ldc2_w 2.0
    //   102: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   105: ldc2_w 3.0
    //   108: dstore #10
    //   110: dconst_0
    //   111: dstore #12
    //   113: aload #7
    //   115: instanceof net/minecraft/world/entity/LivingEntity
    //   118: ifeq -> 153
    //   121: aload #7
    //   123: checkcast net/minecraft/world/entity/LivingEntity
    //   126: astore #16
    //   128: aload #16
    //   130: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   133: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   136: ifeq -> 153
    //   139: aload #16
    //   141: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   144: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   147: invokevirtual m_19564_ : ()I
    //   150: goto -> 154
    //   153: iconst_0
    //   154: i2d
    //   155: dload #10
    //   157: dcmpg
    //   158: ifge -> 210
    //   161: aload #7
    //   163: instanceof net/minecraft/world/entity/LivingEntity
    //   166: ifeq -> 210
    //   169: aload #7
    //   171: checkcast net/minecraft/world/entity/LivingEntity
    //   174: astore #17
    //   176: aload #17
    //   178: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   181: invokevirtual m_5776_ : ()Z
    //   184: ifne -> 210
    //   187: aload #17
    //   189: new net/minecraft/world/effect/MobEffectInstance
    //   192: dup
    //   193: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   196: ldc 2147483647
    //   198: dload #10
    //   200: d2i
    //   201: iconst_0
    //   202: iconst_0
    //   203: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   206: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   209: pop
    //   210: aload #7
    //   212: instanceof net/minecraft/world/entity/Mob
    //   215: ifeq -> 233
    //   218: aload #7
    //   220: checkcast net/minecraft/world/entity/Mob
    //   223: astore #16
    //   225: aload #16
    //   227: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   230: goto -> 234
    //   233: aconst_null
    //   234: instanceof net/minecraft/world/entity/LivingEntity
    //   237: ifeq -> 319
    //   240: aload #7
    //   242: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   245: ldc 'cnt_x'
    //   247: aload #7
    //   249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   252: ldc 'cnt_x'
    //   254: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   257: dconst_1
    //   258: dadd
    //   259: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   262: aload #7
    //   264: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   267: ldc 'cnt_x'
    //   269: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   272: ldc2_w 10.0
    //   275: dcmpl
    //   276: ifle -> 330
    //   279: aload #7
    //   281: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   284: ldc 'skill'
    //   286: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   289: dconst_0
    //   290: dcmpl
    //   291: ifne -> 330
    //   294: aload #7
    //   296: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   299: ldc 'cnt_x'
    //   301: dconst_0
    //   302: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   305: aload #7
    //   307: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   310: aload_0
    //   311: aload #7
    //   313: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   316: goto -> 330
    //   319: aload #7
    //   321: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   324: ldc 'cnt_x'
    //   326: dconst_0
    //   327: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   330: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 15
    //   #20	-> 18
    //   #21	-> 26
    //   #22	-> 36
    //   #23	-> 68
    //   #24	-> 83
    //   #26	-> 92
    //   #27	-> 105
    //   #28	-> 110
    //   #29	-> 113
    //   #30	-> 161
    //   #31	-> 187
    //   #33	-> 210
    //   #34	-> 240
    //   #35	-> 262
    //   #36	-> 294
    //   #37	-> 305
    //   #38	-> 310
    //   #41	-> 319
    //   #44	-> 330
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   51	17	16	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   83	9	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   128	25	16	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   176	34	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   225	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   0	331	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	331	1	x	D
    //   0	331	3	y	D
    //   0	331	5	z	D
    //   0	331	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	322	8	rnd	D
    //   12	319	10	lv_st	D
    //   15	316	12	lv_df	D
    //   18	313	14	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIPolymorphicSoulIsomerProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */