package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class BulletDomainHitProcedure {
  public static void execute(LevelAccessor world, Entity entity, Entity immediatesourceentity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 8
    //   4: aload_2
    //   5: ifnonnull -> 9
    //   8: return
    //   9: dconst_0
    //   10: dstore_3
    //   11: dconst_0
    //   12: dstore #5
    //   14: dconst_0
    //   15: dstore #7
    //   17: aload_1
    //   18: instanceof net/minecraft/world/entity/LivingEntity
    //   21: ifeq -> 507
    //   24: aload_1
    //   25: checkcast net/minecraft/world/entity/LivingEntity
    //   28: astore #9
    //   30: aload #9
    //   32: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   35: invokevirtual get : ()Ljava/lang/Object;
    //   38: checkcast net/minecraft/world/effect/MobEffect
    //   41: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   44: ifeq -> 507
    //   47: aload_1
    //   48: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   51: ldc 'Failed'
    //   53: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   56: ifne -> 507
    //   59: aload_1
    //   60: instanceof net/minecraft/world/entity/LivingEntity
    //   63: ifeq -> 507
    //   66: aload_2
    //   67: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   70: ldc 'cnt_bullet_hit'
    //   72: aload_2
    //   73: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   76: ldc 'cnt_bullet_hit'
    //   78: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   81: dconst_1
    //   82: dadd
    //   83: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   86: aload_2
    //   87: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   90: ldc 'cnt_bullet_hit'
    //   92: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   95: dconst_1
    //   96: dcmpl
    //   97: ifle -> 507
    //   100: aload_2
    //   101: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   104: ldc 'cnt_bullet_hit'
    //   106: ldc2_w -15.0
    //   109: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   112: new net/minecraft/world/phys/Vec3
    //   115: dup
    //   116: aload_1
    //   117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   120: ldc 'x_pos_doma'
    //   122: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   125: aload_1
    //   126: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   129: ldc 'y_pos_doma'
    //   131: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   134: aload_1
    //   135: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   138: ldc 'z_pos_doma'
    //   140: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   143: invokespecial <init> : (DDD)V
    //   146: astore #10
    //   148: aload_0
    //   149: ldc net/minecraft/world/entity/Entity
    //   151: new net/minecraft/world/phys/AABB
    //   154: dup
    //   155: aload #10
    //   157: aload #10
    //   159: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   162: aload_0
    //   163: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   166: getfield DomainExpansionRadius : D
    //   169: aload_1
    //   170: instanceof net/minecraft/world/entity/LivingEntity
    //   173: ifeq -> 219
    //   176: aload_1
    //   177: checkcast net/minecraft/world/entity/LivingEntity
    //   180: astore #12
    //   182: aload #12
    //   184: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   187: invokevirtual get : ()Ljava/lang/Object;
    //   190: checkcast net/minecraft/world/effect/MobEffect
    //   193: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   196: ifeq -> 219
    //   199: aload #12
    //   201: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   204: invokevirtual get : ()Ljava/lang/Object;
    //   207: checkcast net/minecraft/world/effect/MobEffect
    //   210: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   213: invokevirtual m_19564_ : ()I
    //   216: goto -> 220
    //   219: iconst_0
    //   220: ifle -> 228
    //   223: bipush #6
    //   225: goto -> 229
    //   228: iconst_2
    //   229: i2d
    //   230: dmul
    //   231: ldc2_w 2.0
    //   234: ddiv
    //   235: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   238: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   243: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   248: astore #11
    //   250: aload #11
    //   252: invokeinterface iterator : ()Ljava/util/Iterator;
    //   257: astore #12
    //   259: aload #12
    //   261: invokeinterface hasNext : ()Z
    //   266: ifeq -> 507
    //   269: aload #12
    //   271: invokeinterface next : ()Ljava/lang/Object;
    //   276: checkcast net/minecraft/world/entity/Entity
    //   279: astore #13
    //   281: aload_1
    //   282: aload #13
    //   284: if_acmpeq -> 504
    //   287: aload_0
    //   288: aload_1
    //   289: aload #13
    //   291: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   294: ifeq -> 504
    //   297: aload_0
    //   298: aload_1
    //   299: aload #13
    //   301: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   304: ifeq -> 504
    //   307: aload #13
    //   309: invokevirtual m_20185_ : ()D
    //   312: aload #13
    //   314: invokevirtual m_20205_ : ()F
    //   317: f2d
    //   318: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   321: ldc2_w -0.5
    //   324: ldc2_w 0.5
    //   327: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   330: dmul
    //   331: dadd
    //   332: dstore_3
    //   333: aload #13
    //   335: invokevirtual m_20186_ : ()D
    //   338: aload #13
    //   340: invokevirtual m_20206_ : ()F
    //   343: f2d
    //   344: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   347: dconst_0
    //   348: dconst_1
    //   349: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   352: dmul
    //   353: dadd
    //   354: dstore #5
    //   356: aload #13
    //   358: invokevirtual m_20189_ : ()D
    //   361: aload #13
    //   363: invokevirtual m_20205_ : ()F
    //   366: f2d
    //   367: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   370: ldc2_w -0.5
    //   373: ldc2_w 0.5
    //   376: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   379: dmul
    //   380: dadd
    //   381: dstore #7
    //   383: aload_2
    //   384: astore #14
    //   386: aload #14
    //   388: dload_3
    //   389: aload_2
    //   390: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   393: invokevirtual m_7096_ : ()D
    //   396: dsub
    //   397: dload #5
    //   399: aload_2
    //   400: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   403: invokevirtual m_7098_ : ()D
    //   406: dsub
    //   407: dload #7
    //   409: aload_2
    //   410: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   413: invokevirtual m_7094_ : ()D
    //   416: dsub
    //   417: invokevirtual m_6021_ : (DDD)V
    //   420: aload #14
    //   422: instanceof net/minecraft/server/level/ServerPlayer
    //   425: ifeq -> 482
    //   428: aload #14
    //   430: checkcast net/minecraft/server/level/ServerPlayer
    //   433: astore #15
    //   435: aload #15
    //   437: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   440: dload_3
    //   441: aload_2
    //   442: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   445: invokevirtual m_7096_ : ()D
    //   448: dsub
    //   449: dload #5
    //   451: aload_2
    //   452: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   455: invokevirtual m_7098_ : ()D
    //   458: dsub
    //   459: dload #7
    //   461: aload_2
    //   462: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   465: invokevirtual m_7094_ : ()D
    //   468: dsub
    //   469: aload #14
    //   471: invokevirtual m_146908_ : ()F
    //   474: aload #14
    //   476: invokevirtual m_146909_ : ()F
    //   479: invokevirtual m_9774_ : (DDDFF)V
    //   482: aload_2
    //   483: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   486: new net/minecraft/world/phys/Vec3
    //   489: dup
    //   490: dload_3
    //   491: dload #5
    //   493: dload #7
    //   495: invokespecial <init> : (DDD)V
    //   498: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   501: goto -> 507
    //   504: goto -> 259
    //   507: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 8
    //   #22	-> 9
    //   #23	-> 11
    //   #24	-> 14
    //   #25	-> 17
    //   #26	-> 66
    //   #27	-> 86
    //   #28	-> 100
    //   #30	-> 112
    //   #31	-> 148
    //   #33	-> 162
    //   #31	-> 163
    //   #32	-> 169
    //   #31	-> 235
    //   #34	-> 250
    //   #35	-> 281
    //   #36	-> 287
    //   #37	-> 307
    //   #38	-> 333
    //   #39	-> 356
    //   #41	-> 383
    //   #42	-> 386
    //   #43	-> 420
    //   #44	-> 435
    //   #45	-> 471
    //   #44	-> 479
    //   #47	-> 482
    //   #48	-> 501
    //   #51	-> 504
    //   #55	-> 507
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   182	37	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   435	47	15	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   386	96	14	_ent	Lnet/minecraft/world/entity/Entity;
    //   281	223	13	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   148	359	10	_center	Lnet/minecraft/world/phys/Vec3;
    //   250	257	11	_entfound	Ljava/util/List;
    //   30	477	9	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   0	508	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	508	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	508	2	immediatesourceentity	Lnet/minecraft/world/entity/Entity;
    //   11	497	3	x_pos	D
    //   14	494	5	y_pos	D
    //   17	491	7	z_pos	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   250	257	11	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BulletDomainHitProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */