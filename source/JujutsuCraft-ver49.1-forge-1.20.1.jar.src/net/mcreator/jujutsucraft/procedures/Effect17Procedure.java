package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class Effect17Procedure {
  public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 8
    //   4: aload_2
    //   5: ifnonnull -> 9
    //   8: return
    //   9: aload_2
    //   10: instanceof net/minecraft/world/entity/LivingEntity
    //   13: ifeq -> 51
    //   16: aload_2
    //   17: checkcast net/minecraft/world/entity/LivingEntity
    //   20: astore_3
    //   21: aload_3
    //   22: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   25: invokevirtual m_5776_ : ()Z
    //   28: ifne -> 51
    //   31: aload_3
    //   32: new net/minecraft/world/effect/MobEffectInstance
    //   35: dup
    //   36: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   39: iconst_5
    //   40: bipush #9
    //   42: iconst_0
    //   43: iconst_0
    //   44: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   47: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   50: pop
    //   51: aload_2
    //   52: instanceof net/minecraft/world/entity/LivingEntity
    //   55: ifeq -> 98
    //   58: aload_2
    //   59: checkcast net/minecraft/world/entity/LivingEntity
    //   62: astore_3
    //   63: aload_3
    //   64: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   67: invokevirtual m_5776_ : ()Z
    //   70: ifne -> 98
    //   73: aload_3
    //   74: new net/minecraft/world/effect/MobEffectInstance
    //   77: dup
    //   78: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   81: invokevirtual get : ()Ljava/lang/Object;
    //   84: checkcast net/minecraft/world/effect/MobEffect
    //   87: iconst_5
    //   88: iconst_1
    //   89: iconst_0
    //   90: iconst_0
    //   91: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   94: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   97: pop
    //   98: aload_2
    //   99: instanceof net/minecraft/world/entity/LivingEntity
    //   102: ifeq -> 146
    //   105: aload_2
    //   106: checkcast net/minecraft/world/entity/LivingEntity
    //   109: astore_3
    //   110: aload_3
    //   111: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   114: invokevirtual m_5776_ : ()Z
    //   117: ifne -> 146
    //   120: aload_3
    //   121: new net/minecraft/world/effect/MobEffectInstance
    //   124: dup
    //   125: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   128: invokevirtual get : ()Ljava/lang/Object;
    //   131: checkcast net/minecraft/world/effect/MobEffect
    //   134: iconst_5
    //   135: bipush #9
    //   137: iconst_0
    //   138: iconst_0
    //   139: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   142: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   145: pop
    //   146: aload_2
    //   147: instanceof net/minecraft/world/entity/LivingEntity
    //   150: ifeq -> 174
    //   153: aload_2
    //   154: checkcast net/minecraft/world/entity/LivingEntity
    //   157: astore_3
    //   158: aload_3
    //   159: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   162: invokevirtual get : ()Ljava/lang/Object;
    //   165: checkcast net/minecraft/world/effect/MobEffect
    //   168: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   171: ifne -> 224
    //   174: aload_2
    //   175: instanceof net/minecraft/world/entity/LivingEntity
    //   178: ifeq -> 224
    //   181: aload_2
    //   182: checkcast net/minecraft/world/entity/LivingEntity
    //   185: astore #4
    //   187: aload #4
    //   189: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   192: invokevirtual m_5776_ : ()Z
    //   195: ifne -> 224
    //   198: aload #4
    //   200: new net/minecraft/world/effect/MobEffectInstance
    //   203: dup
    //   204: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   207: invokevirtual get : ()Ljava/lang/Object;
    //   210: checkcast net/minecraft/world/effect/MobEffect
    //   213: iconst_5
    //   214: iconst_0
    //   215: iconst_0
    //   216: iconst_0
    //   217: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   220: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   223: pop
    //   224: aload_2
    //   225: instanceof net/minecraft/world/entity/LivingEntity
    //   228: ifeq -> 250
    //   231: aload_2
    //   232: checkcast net/minecraft/world/entity/LivingEntity
    //   235: astore_3
    //   236: aload_3
    //   237: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   240: invokevirtual get : ()Ljava/lang/Object;
    //   243: checkcast net/minecraft/world/effect/MobEffect
    //   246: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   249: pop
    //   250: aload_2
    //   251: instanceof net/minecraft/world/entity/LivingEntity
    //   254: ifeq -> 276
    //   257: aload_2
    //   258: checkcast net/minecraft/world/entity/LivingEntity
    //   261: astore_3
    //   262: aload_3
    //   263: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   266: invokevirtual get : ()Ljava/lang/Object;
    //   269: checkcast net/minecraft/world/effect/MobEffect
    //   272: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   275: pop
    //   276: aload_2
    //   277: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   280: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   283: new net/minecraft/resources/ResourceLocation
    //   286: dup
    //   287: ldc 'forge:ranged_ammo'
    //   289: invokespecial <init> : (Ljava/lang/String;)V
    //   292: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   295: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   298: ifeq -> 311
    //   301: aload_2
    //   302: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   305: ldc 'Stop'
    //   307: iconst_1
    //   308: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   311: aload_1
    //   312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   315: ldc 'y_knockback'
    //   317: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   320: dconst_0
    //   321: dcmpg
    //   322: ifge -> 407
    //   325: aload_0
    //   326: aload_2
    //   327: invokevirtual m_20185_ : ()D
    //   330: aload_2
    //   331: invokevirtual m_20186_ : ()D
    //   334: dconst_1
    //   335: dsub
    //   336: aload_2
    //   337: invokevirtual m_20189_ : ()D
    //   340: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   343: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   348: invokevirtual m_60815_ : ()Z
    //   351: ifeq -> 464
    //   354: aload_0
    //   355: sipush #2001
    //   358: aload_2
    //   359: invokevirtual m_20185_ : ()D
    //   362: aload_2
    //   363: invokevirtual m_20186_ : ()D
    //   366: aload_2
    //   367: invokevirtual m_20189_ : ()D
    //   370: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   373: aload_0
    //   374: aload_2
    //   375: invokevirtual m_20185_ : ()D
    //   378: aload_2
    //   379: invokevirtual m_20186_ : ()D
    //   382: dconst_1
    //   383: dsub
    //   384: aload_2
    //   385: invokevirtual m_20189_ : ()D
    //   388: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   391: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   396: invokestatic m_49956_ : (Lnet/minecraft/world/level/block/state/BlockState;)I
    //   399: invokeinterface m_46796_ : (ILnet/minecraft/core/BlockPos;I)V
    //   404: goto -> 464
    //   407: aload_1
    //   408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   411: ldc 'y_knockback'
    //   413: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   416: dconst_0
    //   417: dcmpl
    //   418: ifle -> 464
    //   421: aload_2
    //   422: instanceof net/minecraft/world/entity/LivingEntity
    //   425: ifeq -> 464
    //   428: aload_2
    //   429: checkcast net/minecraft/world/entity/LivingEntity
    //   432: astore_3
    //   433: aload_3
    //   434: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   437: invokevirtual m_5776_ : ()Z
    //   440: ifne -> 464
    //   443: aload_3
    //   444: new net/minecraft/world/effect/MobEffectInstance
    //   447: dup
    //   448: getstatic net/minecraft/world/effect/MobEffects.f_19620_ : Lnet/minecraft/world/effect/MobEffect;
    //   451: bipush #20
    //   453: bipush #19
    //   455: iconst_0
    //   456: iconst_0
    //   457: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   460: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   463: pop
    //   464: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 8
    //   #20	-> 9
    //   #21	-> 31
    //   #22	-> 51
    //   #23	-> 73
    //   #24	-> 98
    //   #25	-> 120
    //   #26	-> 146
    //   #27	-> 174
    //   #28	-> 198
    //   #30	-> 224
    //   #31	-> 236
    //   #32	-> 250
    //   #33	-> 262
    //   #34	-> 276
    //   #35	-> 301
    //   #37	-> 311
    //   #38	-> 325
    //   #39	-> 354
    //   #40	-> 375
    //   #39	-> 399
    //   #42	-> 407
    //   #43	-> 421
    //   #44	-> 443
    //   #46	-> 464
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   21	30	3	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   63	35	3	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   110	36	3	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   158	16	3	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   187	37	4	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   236	14	3	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   262	14	3	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   433	31	3	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	465	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	465	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	465	2	entityiterator	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect17Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */