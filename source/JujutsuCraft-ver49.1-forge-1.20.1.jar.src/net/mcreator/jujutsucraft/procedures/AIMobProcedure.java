package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIMobProcedure {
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
    //   18: dconst_0
    //   19: dstore #16
    //   21: aload #7
    //   23: invokevirtual m_6084_ : ()Z
    //   26: ifeq -> 483
    //   29: aload_0
    //   30: dload_1
    //   31: dload_3
    //   32: dload #5
    //   34: aload #7
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   39: aload #7
    //   41: instanceof net/mcreator/jujutsucraft/entity/JujutsuSorcererEntity
    //   44: ifeq -> 89
    //   47: aload #7
    //   49: instanceof net/mcreator/jujutsucraft/entity/JujutsuSorcererEntity
    //   52: ifeq -> 83
    //   55: aload #7
    //   57: checkcast net/mcreator/jujutsucraft/entity/JujutsuSorcererEntity
    //   60: astore #18
    //   62: aload #18
    //   64: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   67: getstatic net/mcreator/jujutsucraft/entity/JujutsuSorcererEntity.DATA_power : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   70: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   73: checkcast java/lang/Integer
    //   76: invokevirtual intValue : ()I
    //   79: i2d
    //   80: goto -> 84
    //   83: dconst_0
    //   84: dstore #12
    //   86: goto -> 156
    //   89: aload #7
    //   91: instanceof net/mcreator/jujutsucraft/entity/CurseUserEntity
    //   94: ifeq -> 139
    //   97: aload #7
    //   99: instanceof net/mcreator/jujutsucraft/entity/CurseUserEntity
    //   102: ifeq -> 133
    //   105: aload #7
    //   107: checkcast net/mcreator/jujutsucraft/entity/CurseUserEntity
    //   110: astore #18
    //   112: aload #18
    //   114: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   117: getstatic net/mcreator/jujutsucraft/entity/CurseUserEntity.DATA_power : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   120: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   123: checkcast java/lang/Integer
    //   126: invokevirtual intValue : ()I
    //   129: i2d
    //   130: goto -> 134
    //   133: dconst_0
    //   134: dstore #12
    //   136: goto -> 156
    //   139: aload #7
    //   141: instanceof net/mcreator/jujutsucraft/entity/KukuruEntity
    //   144: ifeq -> 153
    //   147: ldc2_w 3.0
    //   150: goto -> 154
    //   153: dconst_0
    //   154: dstore #12
    //   156: dload #12
    //   158: dstore #14
    //   160: dload #14
    //   162: ldc2_w 3.0
    //   165: dcmpg
    //   166: ifge -> 178
    //   169: dload #14
    //   171: dconst_1
    //   172: invokestatic min : (DD)D
    //   175: goto -> 180
    //   178: dload #14
    //   180: dstore #14
    //   182: dload #12
    //   184: ldc2_w 3.0
    //   187: dcmpg
    //   188: ifge -> 195
    //   191: dconst_0
    //   192: goto -> 207
    //   195: dload #12
    //   197: ldc2_w 4.0
    //   200: ddiv
    //   201: ldc2_w 3.0
    //   204: invokestatic min : (DD)D
    //   207: invokestatic round : (D)J
    //   210: l2d
    //   211: dstore #16
    //   213: aload #7
    //   215: instanceof net/minecraft/world/entity/LivingEntity
    //   218: ifeq -> 239
    //   221: aload #7
    //   223: checkcast net/minecraft/world/entity/LivingEntity
    //   226: astore #18
    //   228: aload #18
    //   230: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   233: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   236: ifne -> 288
    //   239: aload #7
    //   241: instanceof net/minecraft/world/entity/LivingEntity
    //   244: ifeq -> 288
    //   247: aload #7
    //   249: checkcast net/minecraft/world/entity/LivingEntity
    //   252: astore #19
    //   254: aload #19
    //   256: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   259: invokevirtual m_5776_ : ()Z
    //   262: ifne -> 288
    //   265: aload #19
    //   267: new net/minecraft/world/effect/MobEffectInstance
    //   270: dup
    //   271: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   274: ldc 2147483647
    //   276: dload #14
    //   278: d2i
    //   279: iconst_0
    //   280: iconst_0
    //   281: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   284: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   287: pop
    //   288: aload #7
    //   290: instanceof net/minecraft/world/entity/LivingEntity
    //   293: ifeq -> 314
    //   296: aload #7
    //   298: checkcast net/minecraft/world/entity/LivingEntity
    //   301: astore #18
    //   303: aload #18
    //   305: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   308: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   311: ifne -> 363
    //   314: aload #7
    //   316: instanceof net/minecraft/world/entity/LivingEntity
    //   319: ifeq -> 363
    //   322: aload #7
    //   324: checkcast net/minecraft/world/entity/LivingEntity
    //   327: astore #19
    //   329: aload #19
    //   331: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   334: invokevirtual m_5776_ : ()Z
    //   337: ifne -> 363
    //   340: aload #19
    //   342: new net/minecraft/world/effect/MobEffectInstance
    //   345: dup
    //   346: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   349: ldc 2147483647
    //   351: dload #16
    //   353: d2i
    //   354: iconst_0
    //   355: iconst_0
    //   356: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   359: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   362: pop
    //   363: aload #7
    //   365: instanceof net/minecraft/world/entity/Mob
    //   368: ifeq -> 386
    //   371: aload #7
    //   373: checkcast net/minecraft/world/entity/Mob
    //   376: astore #18
    //   378: aload #18
    //   380: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   383: goto -> 387
    //   386: aconst_null
    //   387: instanceof net/minecraft/world/entity/LivingEntity
    //   390: ifeq -> 472
    //   393: aload #7
    //   395: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   398: ldc 'cnt_x'
    //   400: aload #7
    //   402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   405: ldc 'cnt_x'
    //   407: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   410: dconst_1
    //   411: dadd
    //   412: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   415: aload #7
    //   417: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   420: ldc 'cnt_x'
    //   422: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   425: ldc2_w 10.0
    //   428: dcmpl
    //   429: ifle -> 483
    //   432: aload #7
    //   434: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   437: ldc 'skill'
    //   439: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   442: dconst_0
    //   443: dcmpl
    //   444: ifne -> 483
    //   447: aload #7
    //   449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   452: ldc 'cnt_x'
    //   454: dconst_0
    //   455: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   458: aload #7
    //   460: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   463: aload_0
    //   464: aload #7
    //   466: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   469: goto -> 483
    //   472: aload #7
    //   474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   477: ldc 'cnt_x'
    //   479: dconst_0
    //   480: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   483: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 5
    //   #18	-> 6
    //   #19	-> 9
    //   #20	-> 12
    //   #21	-> 15
    //   #22	-> 18
    //   #23	-> 21
    //   #24	-> 29
    //   #25	-> 39
    //   #26	-> 47
    //   #27	-> 89
    //   #28	-> 97
    //   #30	-> 139
    //   #32	-> 156
    //   #33	-> 160
    //   #34	-> 182
    //   #35	-> 213
    //   #36	-> 239
    //   #37	-> 265
    //   #39	-> 288
    //   #40	-> 314
    //   #41	-> 340
    //   #43	-> 363
    //   #44	-> 393
    //   #45	-> 415
    //   #46	-> 447
    //   #47	-> 458
    //   #48	-> 463
    //   #51	-> 472
    //   #54	-> 483
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   62	21	18	_datEntI	Lnet/mcreator/jujutsucraft/entity/JujutsuSorcererEntity;
    //   112	21	18	_datEntI	Lnet/mcreator/jujutsucraft/entity/CurseUserEntity;
    //   228	11	18	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   254	34	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   303	11	18	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   329	34	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   378	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   0	484	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	484	1	x	D
    //   0	484	3	y	D
    //   0	484	5	z	D
    //   0	484	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	475	8	rnd	D
    //   12	472	10	tick	D
    //   15	469	12	level	D
    //   18	466	14	level_power	D
    //   21	463	16	level_resistance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMobProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */