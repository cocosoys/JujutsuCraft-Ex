package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class JunpeiDomainExpansionActiveProcedure {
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
    //   34: dconst_0
    //   35: dstore #22
    //   37: dconst_0
    //   38: dstore #24
    //   40: aload_0
    //   41: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   44: getfield DomainExpansionRadius : D
    //   47: ldc2_w 2.0
    //   50: dmul
    //   51: dstore #8
    //   53: aload_1
    //   54: instanceof net/minecraft/world/entity/LivingEntity
    //   57: ifeq -> 104
    //   60: aload_1
    //   61: checkcast net/minecraft/world/entity/LivingEntity
    //   64: astore #26
    //   66: aload #26
    //   68: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   71: invokevirtual get : ()Ljava/lang/Object;
    //   74: checkcast net/minecraft/world/effect/MobEffect
    //   77: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   80: ifeq -> 104
    //   83: aload #26
    //   85: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   88: invokevirtual get : ()Ljava/lang/Object;
    //   91: checkcast net/minecraft/world/effect/MobEffect
    //   94: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   97: invokevirtual m_19557_ : ()I
    //   100: i2d
    //   101: goto -> 105
    //   104: dconst_0
    //   105: dstore #6
    //   107: aload_1
    //   108: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   111: ldc 'x_pos_doma'
    //   113: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   116: dstore #20
    //   118: aload_1
    //   119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   122: ldc 'y_pos_doma'
    //   124: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   127: dstore #24
    //   129: aload_1
    //   130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   133: ldc 'z_pos_doma'
    //   135: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   138: dstore #22
    //   140: aload_1
    //   141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   144: ldc 'Failed'
    //   146: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   149: ifne -> 506
    //   152: ldc2_w 90.0
    //   155: dload #6
    //   157: ldc2_w 4.0
    //   160: drem
    //   161: dmul
    //   162: invokestatic toRadians : (D)D
    //   165: dstore #10
    //   167: ldc2_w 4.0
    //   170: dload #6
    //   172: dmul
    //   173: dload #8
    //   175: ldc2_w 0.5
    //   178: dmul
    //   179: ldc2_w 5.0
    //   182: dsub
    //   183: drem
    //   184: dstore_2
    //   185: iconst_0
    //   186: istore #26
    //   188: iload #26
    //   190: iconst_4
    //   191: if_icmpge -> 319
    //   194: iconst_0
    //   195: istore #27
    //   197: iload #27
    //   199: bipush #72
    //   201: if_icmpge -> 309
    //   204: invokestatic random : ()D
    //   207: ldc2_w 0.8
    //   210: dcmpg
    //   211: ifge -> 217
    //   214: goto -> 303
    //   217: dload #10
    //   219: ldc2_w 10.0
    //   222: invokestatic random : ()D
    //   225: dmul
    //   226: invokestatic toRadians : (D)D
    //   229: dadd
    //   230: dstore #10
    //   232: dload #20
    //   234: dload #10
    //   236: invokestatic cos : (D)D
    //   239: dload_2
    //   240: dmul
    //   241: dadd
    //   242: dstore #14
    //   244: dload #24
    //   246: ldc2_w 0.1
    //   249: dadd
    //   250: dstore #16
    //   252: dload #22
    //   254: dload #10
    //   256: invokestatic sin : (D)D
    //   259: dload_2
    //   260: dmul
    //   261: dadd
    //   262: dstore #18
    //   264: aload_0
    //   265: instanceof net/minecraft/server/level/ServerLevel
    //   268: ifeq -> 303
    //   271: aload_0
    //   272: checkcast net/minecraft/server/level/ServerLevel
    //   275: astore #28
    //   277: aload #28
    //   279: getstatic net/minecraft/core/particles/ParticleTypes.f_123771_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   282: dload #14
    //   284: dload #16
    //   286: dload #18
    //   288: iconst_1
    //   289: ldc2_w 0.5
    //   292: dconst_1
    //   293: ldc2_w 0.5
    //   296: ldc2_w 0.05
    //   299: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   302: pop
    //   303: iinc #27, 1
    //   306: goto -> 197
    //   309: dload_2
    //   310: dconst_1
    //   311: dadd
    //   312: dstore_2
    //   313: iinc #26, 1
    //   316: goto -> 188
    //   319: dload #6
    //   321: ldc2_w 40.0
    //   324: drem
    //   325: dconst_0
    //   326: dcmpl
    //   327: ifeq -> 342
    //   330: aload_1
    //   331: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   334: ldc 'StartDomainAttack'
    //   336: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   339: ifeq -> 506
    //   342: aload_1
    //   343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   346: ldc 'StartDomainAttack'
    //   348: iconst_0
    //   349: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   352: aload_1
    //   353: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   356: ldc 'skill'
    //   358: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   361: dstore #4
    //   363: aload_1
    //   364: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   367: ldc 'COOLDOWN_TICKS'
    //   369: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   372: dstore #12
    //   374: aload_1
    //   375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   378: ldc 'COOLDOWN_TICKS'
    //   380: ldc2_w 100.0
    //   383: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   386: aload_1
    //   387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   390: ldc 'skill'
    //   392: ldc2_w 3505.0
    //   395: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   398: aload_1
    //   399: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   402: ldc 'Damage'
    //   404: ldc2_w 3.0
    //   407: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   410: aload_1
    //   411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   414: ldc 'Range'
    //   416: dload #8
    //   418: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   421: aload_1
    //   422: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   425: ldc 'effect'
    //   427: ldc2_w 16.0
    //   430: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   433: aload_1
    //   434: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   437: ldc 'swing'
    //   439: iconst_0
    //   440: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   443: aload_1
    //   444: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   447: ldc 'attack'
    //   449: iconst_0
    //   450: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   453: aload_1
    //   454: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   457: ldc 'onlyLiving'
    //   459: iconst_1
    //   460: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   463: aload_1
    //   464: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   467: ldc 'DomainAttack'
    //   469: iconst_1
    //   470: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   473: aload_0
    //   474: dload #20
    //   476: dload #24
    //   478: dload #22
    //   480: aload_1
    //   481: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   484: aload_1
    //   485: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   488: ldc 'skill'
    //   490: dload #4
    //   492: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   495: aload_1
    //   496: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   499: ldc 'COOLDOWN_TICKS'
    //   501: dload #12
    //   503: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   506: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 4
    //   #16	-> 5
    //   #17	-> 7
    //   #18	-> 10
    //   #19	-> 13
    //   #20	-> 16
    //   #21	-> 19
    //   #22	-> 22
    //   #23	-> 25
    //   #24	-> 28
    //   #25	-> 31
    //   #26	-> 34
    //   #27	-> 37
    //   #28	-> 40
    //   #29	-> 53
    //   #30	-> 107
    //   #31	-> 118
    //   #32	-> 129
    //   #33	-> 140
    //   #34	-> 152
    //   #35	-> 167
    //   #36	-> 185
    //   #37	-> 194
    //   #38	-> 204
    //   #39	-> 214
    //   #41	-> 217
    //   #42	-> 232
    //   #43	-> 244
    //   #44	-> 252
    //   #45	-> 264
    //   #46	-> 277
    //   #37	-> 303
    //   #48	-> 309
    //   #36	-> 313
    //   #50	-> 319
    //   #51	-> 342
    //   #52	-> 352
    //   #53	-> 363
    //   #54	-> 374
    //   #55	-> 386
    //   #56	-> 398
    //   #57	-> 410
    //   #58	-> 421
    //   #59	-> 433
    //   #60	-> 443
    //   #61	-> 453
    //   #62	-> 463
    //   #63	-> 473
    //   #64	-> 484
    //   #65	-> 495
    //   #68	-> 506
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   66	38	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   277	26	28	_level	Lnet/minecraft/server/level/ServerLevel;
    //   197	112	27	index1	I
    //   188	131	26	index0	I
    //   0	507	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	507	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	500	2	distance	D
    //   10	497	4	old_skill	D
    //   13	494	6	ticks	D
    //   16	491	8	range	D
    //   19	488	10	rad1	D
    //   22	485	12	old_cooldown	D
    //   25	482	14	x_pos	D
    //   28	479	16	y_pos	D
    //   31	476	18	z_pos	D
    //   34	473	20	x_center	D
    //   37	470	22	z_center	D
    //   40	467	24	y_center	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\JunpeiDomainExpansionActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */