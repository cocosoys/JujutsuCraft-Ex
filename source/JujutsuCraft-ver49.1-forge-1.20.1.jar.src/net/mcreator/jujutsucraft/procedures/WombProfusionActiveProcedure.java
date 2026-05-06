package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class WombProfusionActiveProcedure {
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
    //   13: dconst_0
    //   14: dstore #8
    //   16: dconst_0
    //   17: dstore #10
    //   19: dconst_0
    //   20: dstore #12
    //   22: dconst_0
    //   23: dstore #14
    //   25: dconst_0
    //   26: dstore #16
    //   28: dconst_0
    //   29: dstore #18
    //   31: dconst_0
    //   32: dstore #20
    //   34: aload_1
    //   35: instanceof net/minecraft/world/entity/LivingEntity
    //   38: ifeq -> 85
    //   41: aload_1
    //   42: checkcast net/minecraft/world/entity/LivingEntity
    //   45: astore #22
    //   47: aload #22
    //   49: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   52: invokevirtual get : ()Ljava/lang/Object;
    //   55: checkcast net/minecraft/world/effect/MobEffect
    //   58: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   61: ifeq -> 85
    //   64: aload #22
    //   66: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   69: invokevirtual get : ()Ljava/lang/Object;
    //   72: checkcast net/minecraft/world/effect/MobEffect
    //   75: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   78: invokevirtual m_19557_ : ()I
    //   81: i2d
    //   82: goto -> 86
    //   85: dconst_0
    //   86: dstore #6
    //   88: dload #6
    //   90: ldc2_w 80.0
    //   93: drem
    //   94: ldc2_w 15.0
    //   97: dcmpg
    //   98: ifge -> 487
    //   101: aload_0
    //   102: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   105: getfield DomainExpansionRadius : D
    //   108: aload_1
    //   109: instanceof net/minecraft/world/entity/LivingEntity
    //   112: ifeq -> 158
    //   115: aload_1
    //   116: checkcast net/minecraft/world/entity/LivingEntity
    //   119: astore #22
    //   121: aload #22
    //   123: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   126: invokevirtual get : ()Ljava/lang/Object;
    //   129: checkcast net/minecraft/world/effect/MobEffect
    //   132: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   135: ifeq -> 158
    //   138: aload #22
    //   140: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   143: invokevirtual get : ()Ljava/lang/Object;
    //   146: checkcast net/minecraft/world/effect/MobEffect
    //   149: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   152: invokevirtual m_19564_ : ()I
    //   155: goto -> 159
    //   158: iconst_0
    //   159: ifle -> 167
    //   162: bipush #9
    //   164: goto -> 168
    //   167: iconst_2
    //   168: i2d
    //   169: dmul
    //   170: dstore #10
    //   172: aload_1
    //   173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   176: ldc 'skill'
    //   178: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   181: dstore #4
    //   183: aload_1
    //   184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   187: ldc 'COOLDOWN_TICKS'
    //   189: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   192: dstore #12
    //   194: aload_1
    //   195: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   198: ldc 'y_knockback'
    //   200: ldc2_w -1.0
    //   203: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   206: dload #6
    //   208: ldc2_w 80.0
    //   211: drem
    //   212: dconst_1
    //   213: dadd
    //   214: dstore_2
    //   215: dconst_0
    //   216: dstore #6
    //   218: iconst_0
    //   219: istore #22
    //   221: iload #22
    //   223: iconst_4
    //   224: if_icmpge -> 465
    //   227: dload #6
    //   229: ldc2_w 2.0
    //   232: drem
    //   233: dconst_0
    //   234: dcmpl
    //   235: ifne -> 242
    //   238: dconst_1
    //   239: goto -> 245
    //   242: ldc2_w -1.0
    //   245: dstore #8
    //   247: dload #6
    //   249: ldc2_w 4.0
    //   252: drem
    //   253: dconst_1
    //   254: dcmpg
    //   255: ifgt -> 262
    //   258: dconst_1
    //   259: goto -> 265
    //   262: ldc2_w -1.0
    //   265: dstore #20
    //   267: aload_1
    //   268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   271: ldc 'x_pos_doma'
    //   273: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   276: dload #10
    //   278: ldc2_w 0.25
    //   281: dmul
    //   282: dload #8
    //   284: dmul
    //   285: dadd
    //   286: dstore #14
    //   288: aload_1
    //   289: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   292: ldc 'y_pos_doma'
    //   294: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   297: dload #10
    //   299: ldc2_w 0.25
    //   302: dmul
    //   303: dadd
    //   304: ldc2_w 8.0
    //   307: dsub
    //   308: dstore #16
    //   310: aload_1
    //   311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   314: ldc 'z_pos_doma'
    //   316: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   319: dload #10
    //   321: ldc2_w 0.25
    //   324: dmul
    //   325: dload #20
    //   327: dmul
    //   328: dadd
    //   329: dstore #18
    //   331: aload_1
    //   332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   335: ldc 'COOLDOWN_TICKS'
    //   337: ldc2_w 100.0
    //   340: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   343: aload_1
    //   344: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   347: ldc 'skill'
    //   349: ldc2_w 4110.0
    //   352: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   355: aload_1
    //   356: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   359: ldc 'Damage'
    //   361: ldc2_w 15.0
    //   364: dload_2
    //   365: ldc2_w 0.5
    //   368: dmul
    //   369: dadd
    //   370: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   373: aload_1
    //   374: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   377: ldc 'Range'
    //   379: dload #10
    //   381: ldc2_w 0.5
    //   384: dmul
    //   385: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   388: aload_1
    //   389: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   392: ldc 'effect'
    //   394: ldc2_w 13.0
    //   397: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   400: aload_1
    //   401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   404: ldc 'knockback'
    //   406: ldc2_w 0.001
    //   409: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   412: aload_1
    //   413: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   416: ldc 'swing'
    //   418: iconst_0
    //   419: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   422: aload_1
    //   423: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   426: ldc 'attack'
    //   428: iconst_0
    //   429: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   432: aload_1
    //   433: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   436: ldc 'DomainAttack'
    //   438: iconst_1
    //   439: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   442: aload_0
    //   443: dload #14
    //   445: dload #16
    //   447: dload #18
    //   449: aload_1
    //   450: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   453: dload #6
    //   455: dconst_1
    //   456: dadd
    //   457: dstore #6
    //   459: iinc #22, 1
    //   462: goto -> 221
    //   465: aload_1
    //   466: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   469: ldc 'skill'
    //   471: dload #4
    //   473: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   476: aload_1
    //   477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   480: ldc 'COOLDOWN_TICKS'
    //   482: dload #12
    //   484: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   487: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 4
    //   #14	-> 5
    //   #15	-> 7
    //   #16	-> 10
    //   #17	-> 13
    //   #18	-> 16
    //   #19	-> 19
    //   #20	-> 22
    //   #21	-> 25
    //   #22	-> 28
    //   #23	-> 31
    //   #24	-> 34
    //   #25	-> 88
    //   #27	-> 101
    //   #26	-> 102
    //   #27	-> 108
    //   #28	-> 172
    //   #29	-> 183
    //   #30	-> 194
    //   #31	-> 206
    //   #32	-> 215
    //   #33	-> 218
    //   #34	-> 227
    //   #35	-> 247
    //   #36	-> 267
    //   #37	-> 288
    //   #38	-> 310
    //   #39	-> 331
    //   #40	-> 343
    //   #41	-> 355
    //   #42	-> 373
    //   #43	-> 388
    //   #44	-> 400
    //   #45	-> 412
    //   #46	-> 422
    //   #47	-> 432
    //   #48	-> 442
    //   #49	-> 453
    //   #33	-> 459
    //   #51	-> 465
    //   #52	-> 476
    //   #54	-> 487
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   47	38	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   121	37	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   221	244	22	index0	I
    //   0	488	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	488	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	481	2	d_bonus	D
    //   10	478	4	old_skill	D
    //   13	475	6	count_A	D
    //   16	472	8	num1	D
    //   19	469	10	range	D
    //   22	466	12	old_cooldown	D
    //   25	463	14	x_pos	D
    //   28	460	16	y_pos	D
    //   31	457	18	z_pos	D
    //   34	454	20	num2	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WombProfusionActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */