package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SelfEmbodimentOfPerfectionActiveProcedure {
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
    //   77: bipush #40
    //   79: irem
    //   80: bipush #20
    //   82: if_icmpeq -> 97
    //   85: aload_1
    //   86: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   89: ldc 'StartDomainAttack'
    //   91: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   94: ifeq -> 312
    //   97: aload_1
    //   98: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   101: ldc 'StartDomainAttack'
    //   103: iconst_0
    //   104: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   107: aload_1
    //   108: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   111: ldc 'skill'
    //   113: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   116: dstore_2
    //   117: aload_1
    //   118: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   121: ldc 'COOLDOWN_TICKS'
    //   123: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   126: dstore #6
    //   128: aload_1
    //   129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   132: ldc 'COOLDOWN_TICKS'
    //   134: ldc2_w 50.0
    //   137: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   140: aload_1
    //   141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   144: ldc 'skill'
    //   146: ldc2_w 1505.0
    //   149: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   152: aload_1
    //   153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   156: ldc 'Damage'
    //   158: ldc2_w 24.0
    //   161: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   164: aload_1
    //   165: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   168: ldc 'Range'
    //   170: dload #4
    //   172: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   175: aload_1
    //   176: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   179: ldc 'effect'
    //   181: ldc2_w 12.0
    //   184: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   187: aload_1
    //   188: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   191: ldc 'effectConfirm'
    //   193: ldc2_w 2.0
    //   196: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   199: aload_1
    //   200: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   203: ldc 'knockback'
    //   205: dconst_0
    //   206: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   209: aload_1
    //   210: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   213: ldc 'swing'
    //   215: iconst_0
    //   216: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   219: aload_1
    //   220: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   223: ldc 'attack'
    //   225: iconst_0
    //   226: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   229: aload_1
    //   230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   233: ldc 'onlyLiving'
    //   235: iconst_1
    //   236: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   239: aload_1
    //   240: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   243: ldc 'DomainAttack'
    //   245: iconst_1
    //   246: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   249: aload_0
    //   250: aload_1
    //   251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   254: ldc 'x_pos_doma'
    //   256: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   259: aload_1
    //   260: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   263: ldc 'y_pos_doma'
    //   265: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   268: aload_1
    //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   272: ldc 'z_pos_doma'
    //   274: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   277: aload_1
    //   278: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   281: aload_1
    //   282: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   285: ldc 'skill'
    //   287: dload_2
    //   288: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   291: aload_1
    //   292: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   295: ldc 'COOLDOWN_TICKS'
    //   297: dload #6
    //   299: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   302: aload_1
    //   303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   306: ldc 'onlyLiving'
    //   308: iconst_0
    //   309: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   312: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 4
    //   #14	-> 5
    //   #15	-> 7
    //   #16	-> 10
    //   #17	-> 13
    //   #18	-> 26
    //   #19	-> 86
    //   #20	-> 97
    //   #21	-> 107
    //   #22	-> 117
    //   #23	-> 128
    //   #24	-> 140
    //   #25	-> 152
    //   #26	-> 164
    //   #27	-> 175
    //   #28	-> 187
    //   #29	-> 199
    //   #30	-> 209
    //   #31	-> 219
    //   #32	-> 229
    //   #33	-> 239
    //   #34	-> 249
    //   #35	-> 281
    //   #36	-> 291
    //   #37	-> 302
    //   #39	-> 312
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   39	37	8	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   0	313	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	313	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	306	2	old_skill	D
    //   10	303	4	range	D
    //   13	300	6	old_cooldown	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SelfEmbodimentOfPerfectionActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */