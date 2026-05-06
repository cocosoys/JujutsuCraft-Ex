package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIKechizuProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: aload #7
    //   11: invokevirtual m_6084_ : ()Z
    //   14: ifeq -> 429
    //   17: aload_0
    //   18: dload_1
    //   19: dload_3
    //   20: dload #5
    //   22: aload #7
    //   24: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   27: aload #7
    //   29: instanceof net/minecraft/world/entity/LivingEntity
    //   32: ifeq -> 53
    //   35: aload #7
    //   37: checkcast net/minecraft/world/entity/LivingEntity
    //   40: astore #10
    //   42: aload #10
    //   44: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   47: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   50: ifne -> 101
    //   53: aload #7
    //   55: instanceof net/minecraft/world/entity/LivingEntity
    //   58: ifeq -> 101
    //   61: aload #7
    //   63: checkcast net/minecraft/world/entity/LivingEntity
    //   66: astore #11
    //   68: aload #11
    //   70: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   73: invokevirtual m_5776_ : ()Z
    //   76: ifne -> 101
    //   79: aload #11
    //   81: new net/minecraft/world/effect/MobEffectInstance
    //   84: dup
    //   85: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   88: ldc 2147483647
    //   90: bipush #9
    //   92: iconst_0
    //   93: iconst_0
    //   94: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   97: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   100: pop
    //   101: aload #7
    //   103: instanceof net/minecraft/world/entity/LivingEntity
    //   106: ifeq -> 127
    //   109: aload #7
    //   111: checkcast net/minecraft/world/entity/LivingEntity
    //   114: astore #10
    //   116: aload #10
    //   118: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   121: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   124: ifne -> 174
    //   127: aload #7
    //   129: instanceof net/minecraft/world/entity/LivingEntity
    //   132: ifeq -> 174
    //   135: aload #7
    //   137: checkcast net/minecraft/world/entity/LivingEntity
    //   140: astore #11
    //   142: aload #11
    //   144: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   147: invokevirtual m_5776_ : ()Z
    //   150: ifne -> 174
    //   153: aload #11
    //   155: new net/minecraft/world/effect/MobEffectInstance
    //   158: dup
    //   159: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   162: ldc 2147483647
    //   164: iconst_2
    //   165: iconst_0
    //   166: iconst_0
    //   167: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   170: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   173: pop
    //   174: aload #7
    //   176: instanceof net/minecraft/world/entity/Mob
    //   179: ifeq -> 197
    //   182: aload #7
    //   184: checkcast net/minecraft/world/entity/Mob
    //   187: astore #10
    //   189: aload #10
    //   191: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   194: goto -> 198
    //   197: aconst_null
    //   198: instanceof net/minecraft/world/entity/LivingEntity
    //   201: ifeq -> 418
    //   204: aload #7
    //   206: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   209: ldc 'cnt_x'
    //   211: aload #7
    //   213: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   216: ldc 'cnt_x'
    //   218: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   221: dconst_1
    //   222: dadd
    //   223: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   226: aload #7
    //   228: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   231: ldc 'cnt_x'
    //   233: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   236: ldc2_w 10.0
    //   239: dcmpl
    //   240: ifle -> 429
    //   243: aload #7
    //   245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   248: ldc 'skill'
    //   250: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   253: dconst_0
    //   254: dcmpl
    //   255: ifne -> 429
    //   258: aload #7
    //   260: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   263: ldc 'cnt_x'
    //   265: ldc2_w -50.0
    //   268: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   271: aload #7
    //   273: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   276: ifeq -> 429
    //   279: aload #7
    //   281: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   284: ldc2_w 10.0
    //   287: dcmpg
    //   288: ifge -> 429
    //   291: aload #7
    //   293: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   296: aload #7
    //   298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   301: ldc 'skill'
    //   303: ldc2_w 1019.0
    //   306: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   309: aload #7
    //   311: instanceof net/minecraft/world/entity/LivingEntity
    //   314: ifeq -> 362
    //   317: aload #7
    //   319: checkcast net/minecraft/world/entity/LivingEntity
    //   322: astore #11
    //   324: aload #11
    //   326: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   329: invokevirtual m_5776_ : ()Z
    //   332: ifne -> 362
    //   335: aload #11
    //   337: new net/minecraft/world/effect/MobEffectInstance
    //   340: dup
    //   341: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   344: invokevirtual get : ()Ljava/lang/Object;
    //   347: checkcast net/minecraft/world/effect/MobEffect
    //   350: ldc 2147483647
    //   352: iconst_0
    //   353: iconst_0
    //   354: iconst_0
    //   355: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   358: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   361: pop
    //   362: aload #7
    //   364: instanceof net/minecraft/world/entity/LivingEntity
    //   367: ifeq -> 415
    //   370: aload #7
    //   372: checkcast net/minecraft/world/entity/LivingEntity
    //   375: astore #11
    //   377: aload #11
    //   379: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   382: invokevirtual m_5776_ : ()Z
    //   385: ifne -> 415
    //   388: aload #11
    //   390: new net/minecraft/world/effect/MobEffectInstance
    //   393: dup
    //   394: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   397: invokevirtual get : ()Ljava/lang/Object;
    //   400: checkcast net/minecraft/world/effect/MobEffect
    //   403: bipush #80
    //   405: iconst_0
    //   406: iconst_0
    //   407: iconst_0
    //   408: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   411: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   414: pop
    //   415: goto -> 429
    //   418: aload #7
    //   420: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   423: ldc 'cnt_x'
    //   425: dconst_0
    //   426: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   429: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 17
    //   #19	-> 27
    //   #20	-> 53
    //   #21	-> 79
    //   #23	-> 101
    //   #24	-> 127
    //   #25	-> 153
    //   #27	-> 174
    //   #28	-> 204
    //   #29	-> 226
    //   #30	-> 258
    //   #31	-> 271
    //   #32	-> 291
    //   #33	-> 296
    //   #34	-> 309
    //   #35	-> 335
    //   #36	-> 362
    //   #37	-> 388
    //   #41	-> 418
    //   #44	-> 429
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   42	11	10	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   68	33	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   116	11	10	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   142	32	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   189	8	10	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   324	38	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   377	38	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	430	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	430	1	x	D
    //   0	430	3	y	D
    //   0	430	5	z	D
    //   0	430	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	421	8	rnd	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIKechizuProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */