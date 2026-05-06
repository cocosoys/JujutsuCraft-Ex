package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TimeCellMoonPalaceActiveProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: dconst_0
    //   11: dstore #6
    //   13: aload_0
    //   14: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   17: getfield DomainExpansionRadius : D
    //   20: ldc2_w 2.0
    //   23: dmul
    //   24: dstore #4
    //   26: aload_1
    //   27: instanceof net/minecraft/world/entity/LivingEntity
    //   30: ifeq -> 76
    //   33: aload_1
    //   34: checkcast net/minecraft/world/entity/LivingEntity
    //   37: astore #8
    //   39: aload #8
    //   41: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   44: invokevirtual get : ()Ljava/lang/Object;
    //   47: checkcast net/minecraft/world/effect/MobEffect
    //   50: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   53: ifeq -> 76
    //   56: aload #8
    //   58: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   61: invokevirtual get : ()Ljava/lang/Object;
    //   64: checkcast net/minecraft/world/effect/MobEffect
    //   67: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   70: invokevirtual m_19557_ : ()I
    //   73: goto -> 77
    //   76: iconst_0
    //   77: iconst_2
    //   78: irem
    //   79: iconst_1
    //   80: if_icmpeq -> 95
    //   83: aload_1
    //   84: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   87: ldc 'StartDomainAttack'
    //   89: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   92: ifeq -> 318
    //   95: aload_1
    //   96: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   99: ldc 'StartDomainAttack'
    //   101: iconst_0
    //   102: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   105: aload_1
    //   106: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   109: ldc 'skill'
    //   111: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   114: dstore_2
    //   115: aload_1
    //   116: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   119: ldc 'COOLDOWN_TICKS'
    //   121: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   124: dstore #6
    //   126: aload_1
    //   127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   130: ldc 'COOLDOWN_TICKS'
    //   132: ldc2_w 20.0
    //   135: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   138: aload_1
    //   139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   142: ldc 'skill'
    //   144: ldc2_w 1905.0
    //   147: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   150: aload_1
    //   151: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   154: ldc 'Damage'
    //   156: ldc2_w 15.0
    //   159: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   162: aload_1
    //   163: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   166: ldc 'Range'
    //   168: dload #4
    //   170: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   173: aload_1
    //   174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   177: ldc 'effect'
    //   179: dconst_1
    //   180: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   183: aload_1
    //   184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   187: ldc 'knockback'
    //   189: dconst_0
    //   190: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   193: aload_1
    //   194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   197: ldc 'swing'
    //   199: iconst_0
    //   200: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   203: aload_1
    //   204: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   207: ldc 'attack'
    //   209: iconst_0
    //   210: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   213: aload_1
    //   214: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   217: ldc 'onlyLiving'
    //   219: iconst_1
    //   220: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   223: aload_1
    //   224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   227: ldc 'DomainAttack'
    //   229: iconst_1
    //   230: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   233: aload_1
    //   234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   237: ldc 'target_type'
    //   239: ldc2_w 2.0
    //   242: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   245: aload_0
    //   246: aload_1
    //   247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   250: ldc 'x_pos_doma'
    //   252: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   255: aload_1
    //   256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   259: ldc 'y_pos_doma'
    //   261: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   264: aload_1
    //   265: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   268: ldc 'z_pos_doma'
    //   270: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   273: aload_1
    //   274: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   277: aload_1
    //   278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   281: ldc 'target_type'
    //   283: dconst_0
    //   284: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   287: aload_1
    //   288: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   291: ldc 'skill'
    //   293: dload_2
    //   294: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   297: aload_1
    //   298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   301: ldc 'COOLDOWN_TICKS'
    //   303: dload #6
    //   305: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   308: aload_1
    //   309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   312: ldc 'onlyLiving'
    //   314: iconst_0
    //   315: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   318: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 4
    //   #14	-> 5
    //   #15	-> 7
    //   #16	-> 10
    //   #17	-> 13
    //   #18	-> 26
    //   #19	-> 84
    //   #20	-> 95
    //   #21	-> 105
    //   #22	-> 115
    //   #23	-> 126
    //   #24	-> 138
    //   #25	-> 150
    //   #26	-> 162
    //   #27	-> 173
    //   #28	-> 183
    //   #29	-> 193
    //   #30	-> 203
    //   #31	-> 213
    //   #32	-> 223
    //   #33	-> 233
    //   #34	-> 245
    //   #35	-> 277
    //   #36	-> 287
    //   #37	-> 297
    //   #38	-> 308
    //   #40	-> 318
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   39	37	8	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   0	319	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	319	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	312	2	old_skill	D
    //   10	309	4	range	D
    //   13	306	6	old_cooldown	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TimeCellMoonPalaceActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */