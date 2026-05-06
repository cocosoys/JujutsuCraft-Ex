package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIGaneshaProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: dconst_0
    //   13: dstore #10
    //   15: dconst_0
    //   16: dstore #12
    //   18: dconst_0
    //   19: dstore #14
    //   21: dconst_0
    //   22: dstore #16
    //   24: dconst_0
    //   25: dstore #18
    //   27: dconst_0
    //   28: dstore #20
    //   30: aload #7
    //   32: invokevirtual m_6084_ : ()Z
    //   35: ifeq -> 487
    //   38: aload_0
    //   39: dload_1
    //   40: dload_3
    //   41: dload #5
    //   43: aload #7
    //   45: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   48: aload #7
    //   50: instanceof net/minecraft/world/entity/LivingEntity
    //   53: ifeq -> 74
    //   56: aload #7
    //   58: checkcast net/minecraft/world/entity/LivingEntity
    //   61: astore #22
    //   63: aload #22
    //   65: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   68: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   71: ifne -> 122
    //   74: aload #7
    //   76: instanceof net/minecraft/world/entity/LivingEntity
    //   79: ifeq -> 122
    //   82: aload #7
    //   84: checkcast net/minecraft/world/entity/LivingEntity
    //   87: astore #23
    //   89: aload #23
    //   91: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   94: invokevirtual m_5776_ : ()Z
    //   97: ifne -> 122
    //   100: aload #23
    //   102: new net/minecraft/world/effect/MobEffectInstance
    //   105: dup
    //   106: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   109: ldc 2147483647
    //   111: bipush #12
    //   113: iconst_0
    //   114: iconst_0
    //   115: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   118: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   121: pop
    //   122: aload #7
    //   124: instanceof net/minecraft/world/entity/LivingEntity
    //   127: ifeq -> 148
    //   130: aload #7
    //   132: checkcast net/minecraft/world/entity/LivingEntity
    //   135: astore #22
    //   137: aload #22
    //   139: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   142: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   145: ifne -> 195
    //   148: aload #7
    //   150: instanceof net/minecraft/world/entity/LivingEntity
    //   153: ifeq -> 195
    //   156: aload #7
    //   158: checkcast net/minecraft/world/entity/LivingEntity
    //   161: astore #23
    //   163: aload #23
    //   165: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   168: invokevirtual m_5776_ : ()Z
    //   171: ifne -> 195
    //   174: aload #23
    //   176: new net/minecraft/world/effect/MobEffectInstance
    //   179: dup
    //   180: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   183: ldc 2147483647
    //   185: iconst_3
    //   186: iconst_0
    //   187: iconst_0
    //   188: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   191: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   194: pop
    //   195: aload #7
    //   197: instanceof net/minecraft/world/entity/Mob
    //   200: ifeq -> 218
    //   203: aload #7
    //   205: checkcast net/minecraft/world/entity/Mob
    //   208: astore #22
    //   210: aload #22
    //   212: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   215: goto -> 219
    //   218: aconst_null
    //   219: instanceof net/minecraft/world/entity/LivingEntity
    //   222: ifeq -> 476
    //   225: aload #7
    //   227: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   230: ldc 'cnt_x'
    //   232: aload #7
    //   234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   237: ldc 'cnt_x'
    //   239: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   242: dconst_1
    //   243: dadd
    //   244: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   247: aload #7
    //   249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   252: ldc 'cnt_x'
    //   254: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   257: ldc2_w 10.0
    //   260: dcmpl
    //   261: ifle -> 487
    //   264: aload #7
    //   266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   269: ldc 'skill'
    //   271: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   274: dconst_0
    //   275: dcmpl
    //   276: ifne -> 487
    //   279: aload #7
    //   281: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   284: ldc 'cnt_x'
    //   286: dconst_0
    //   287: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   290: aload #7
    //   292: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   295: aload_0
    //   296: aload #7
    //   298: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   301: dstore #16
    //   303: aload #7
    //   305: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   308: istore #9
    //   310: iload #9
    //   312: ifeq -> 334
    //   315: dload #16
    //   317: ldc2_w 24.0
    //   320: dcmpg
    //   321: ifge -> 334
    //   324: ldc2_w 160.0
    //   327: dstore #10
    //   329: ldc2_w 125.0
    //   332: dstore #12
    //   334: dload #10
    //   336: dconst_0
    //   337: dcmpl
    //   338: ifle -> 467
    //   341: aload #7
    //   343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   346: ldc 'skill'
    //   348: dload #10
    //   350: invokestatic round : (D)J
    //   353: l2d
    //   354: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   357: aload #7
    //   359: instanceof net/minecraft/world/entity/LivingEntity
    //   362: ifeq -> 410
    //   365: aload #7
    //   367: checkcast net/minecraft/world/entity/LivingEntity
    //   370: astore #23
    //   372: aload #23
    //   374: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   377: invokevirtual m_5776_ : ()Z
    //   380: ifne -> 410
    //   383: aload #23
    //   385: new net/minecraft/world/effect/MobEffectInstance
    //   388: dup
    //   389: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   392: invokevirtual get : ()Ljava/lang/Object;
    //   395: checkcast net/minecraft/world/effect/MobEffect
    //   398: ldc 2147483647
    //   400: iconst_0
    //   401: iconst_0
    //   402: iconst_0
    //   403: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   406: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   409: pop
    //   410: aload #7
    //   412: instanceof net/minecraft/world/entity/LivingEntity
    //   415: ifeq -> 464
    //   418: aload #7
    //   420: checkcast net/minecraft/world/entity/LivingEntity
    //   423: astore #23
    //   425: aload #23
    //   427: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   430: invokevirtual m_5776_ : ()Z
    //   433: ifne -> 464
    //   436: aload #23
    //   438: new net/minecraft/world/effect/MobEffectInstance
    //   441: dup
    //   442: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   445: invokevirtual get : ()Ljava/lang/Object;
    //   448: checkcast net/minecraft/world/effect/MobEffect
    //   451: dload #12
    //   453: d2i
    //   454: iconst_0
    //   455: iconst_0
    //   456: iconst_0
    //   457: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   460: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   463: pop
    //   464: goto -> 487
    //   467: aload_0
    //   468: aload #7
    //   470: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   473: goto -> 487
    //   476: aload #7
    //   478: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   481: ldc 'cnt_x'
    //   483: dconst_0
    //   484: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   487: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 15
    //   #20	-> 18
    //   #21	-> 21
    //   #22	-> 24
    //   #23	-> 27
    //   #24	-> 30
    //   #25	-> 38
    //   #26	-> 48
    //   #27	-> 74
    //   #28	-> 100
    //   #30	-> 122
    //   #31	-> 148
    //   #32	-> 174
    //   #34	-> 195
    //   #35	-> 225
    //   #36	-> 247
    //   #37	-> 279
    //   #38	-> 290
    //   #39	-> 295
    //   #40	-> 303
    //   #41	-> 310
    //   #42	-> 315
    //   #43	-> 324
    //   #44	-> 329
    //   #47	-> 334
    //   #48	-> 341
    //   #49	-> 357
    //   #50	-> 383
    //   #51	-> 410
    //   #52	-> 436
    //   #54	-> 467
    //   #58	-> 476
    //   #61	-> 487
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   63	11	22	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   89	33	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   137	11	22	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   163	32	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   210	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   372	38	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   425	39	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	488	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	488	1	x	D
    //   0	488	3	y	D
    //   0	488	5	z	D
    //   0	488	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	479	8	tamamo_no_mae	Z
    //   12	476	9	logicStart	Z
    //   15	473	10	rnd	D
    //   18	470	12	tick	D
    //   21	467	14	lv	D
    //   24	464	16	distance	D
    //   27	461	18	skill_num	D
    //   30	458	20	level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIGaneshaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */