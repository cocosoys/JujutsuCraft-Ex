package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class StunOnEffectActiveTickProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: aload #7
    //   14: instanceof net/minecraft/world/entity/LivingEntity
    //   17: ifeq -> 65
    //   20: aload #7
    //   22: checkcast net/minecraft/world/entity/LivingEntity
    //   25: astore #12
    //   27: aload #12
    //   29: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   32: invokevirtual get : ()Ljava/lang/Object;
    //   35: checkcast net/minecraft/world/effect/MobEffect
    //   38: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   41: ifeq -> 65
    //   44: aload #12
    //   46: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   49: invokevirtual get : ()Ljava/lang/Object;
    //   52: checkcast net/minecraft/world/effect/MobEffect
    //   55: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   58: invokevirtual m_19564_ : ()I
    //   61: i2d
    //   62: goto -> 66
    //   65: dconst_0
    //   66: dstore #8
    //   68: aload #7
    //   70: instanceof net/minecraft/world/entity/LivingEntity
    //   73: ifeq -> 121
    //   76: aload #7
    //   78: checkcast net/minecraft/world/entity/LivingEntity
    //   81: astore #12
    //   83: aload #12
    //   85: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   88: invokevirtual get : ()Ljava/lang/Object;
    //   91: checkcast net/minecraft/world/effect/MobEffect
    //   94: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   97: ifeq -> 121
    //   100: aload #12
    //   102: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   105: invokevirtual get : ()Ljava/lang/Object;
    //   108: checkcast net/minecraft/world/effect/MobEffect
    //   111: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   114: invokevirtual m_19557_ : ()I
    //   117: i2d
    //   118: goto -> 122
    //   121: dconst_0
    //   122: dstore #10
    //   124: aload #7
    //   126: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   129: ifeq -> 143
    //   132: aload_0
    //   133: dload_1
    //   134: dload_3
    //   135: dload #5
    //   137: aload #7
    //   139: dconst_0
    //   140: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;D)V
    //   143: aload #7
    //   145: instanceof net/minecraft/world/entity/LivingEntity
    //   148: ifeq -> 232
    //   151: aload #7
    //   153: checkcast net/minecraft/world/entity/LivingEntity
    //   156: astore #12
    //   158: aload #12
    //   160: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CANCEL_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   163: invokevirtual get : ()Ljava/lang/Object;
    //   166: checkcast net/minecraft/world/effect/MobEffect
    //   169: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   172: ifeq -> 232
    //   175: aload #7
    //   177: instanceof net/minecraft/world/entity/LivingEntity
    //   180: ifeq -> 227
    //   183: aload #7
    //   185: checkcast net/minecraft/world/entity/LivingEntity
    //   188: astore #13
    //   190: aload #13
    //   192: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CANCEL_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   195: invokevirtual get : ()Ljava/lang/Object;
    //   198: checkcast net/minecraft/world/effect/MobEffect
    //   201: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   204: ifeq -> 227
    //   207: aload #13
    //   209: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CANCEL_CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   212: invokevirtual get : ()Ljava/lang/Object;
    //   215: checkcast net/minecraft/world/effect/MobEffect
    //   218: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   221: invokevirtual m_19557_ : ()I
    //   224: goto -> 228
    //   227: iconst_0
    //   228: iconst_2
    //   229: if_icmpgt -> 315
    //   232: aload #7
    //   234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   237: ldc 'skill'
    //   239: ldc2_w -1000.0
    //   242: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   245: aload #7
    //   247: instanceof net/minecraft/world/entity/LivingEntity
    //   250: ifeq -> 297
    //   253: aload #7
    //   255: checkcast net/minecraft/world/entity/LivingEntity
    //   258: astore #14
    //   260: aload #14
    //   262: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   265: invokevirtual m_5776_ : ()Z
    //   268: ifne -> 297
    //   271: aload #14
    //   273: new net/minecraft/world/effect/MobEffectInstance
    //   276: dup
    //   277: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   280: invokevirtual get : ()Ljava/lang/Object;
    //   283: checkcast net/minecraft/world/effect/MobEffect
    //   286: iconst_4
    //   287: iconst_0
    //   288: iconst_0
    //   289: iconst_0
    //   290: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   293: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   296: pop
    //   297: aload #7
    //   299: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   302: ldc 'skill'
    //   304: ldc2_w -1000.0
    //   307: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   310: aload #7
    //   312: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   315: aload #7
    //   317: instanceof net/minecraft/world/entity/LivingEntity
    //   320: ifeq -> 367
    //   323: aload #7
    //   325: checkcast net/minecraft/world/entity/LivingEntity
    //   328: astore #12
    //   330: aload #12
    //   332: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   335: invokevirtual m_5776_ : ()Z
    //   338: ifne -> 367
    //   341: aload #12
    //   343: new net/minecraft/world/effect/MobEffectInstance
    //   346: dup
    //   347: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   350: invokevirtual get : ()Ljava/lang/Object;
    //   353: checkcast net/minecraft/world/effect/MobEffect
    //   356: iconst_2
    //   357: iconst_0
    //   358: iconst_0
    //   359: iconst_0
    //   360: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   363: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   366: pop
    //   367: aload #7
    //   369: instanceof net/minecraft/world/entity/LivingEntity
    //   372: ifeq -> 419
    //   375: aload #7
    //   377: checkcast net/minecraft/world/entity/LivingEntity
    //   380: astore #12
    //   382: aload #12
    //   384: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   387: invokevirtual m_5776_ : ()Z
    //   390: ifne -> 419
    //   393: aload #12
    //   395: new net/minecraft/world/effect/MobEffectInstance
    //   398: dup
    //   399: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   402: invokevirtual get : ()Ljava/lang/Object;
    //   405: checkcast net/minecraft/world/effect/MobEffect
    //   408: iconst_2
    //   409: iconst_1
    //   410: iconst_0
    //   411: iconst_0
    //   412: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   415: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   418: pop
    //   419: aload #7
    //   421: instanceof net/minecraft/world/entity/LivingEntity
    //   424: ifeq -> 472
    //   427: aload #7
    //   429: checkcast net/minecraft/world/entity/LivingEntity
    //   432: astore #12
    //   434: aload #12
    //   436: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   439: invokevirtual m_5776_ : ()Z
    //   442: ifne -> 472
    //   445: aload #12
    //   447: new net/minecraft/world/effect/MobEffectInstance
    //   450: dup
    //   451: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   454: invokevirtual get : ()Ljava/lang/Object;
    //   457: checkcast net/minecraft/world/effect/MobEffect
    //   460: iconst_2
    //   461: bipush #9
    //   463: iconst_0
    //   464: iconst_0
    //   465: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   468: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   471: pop
    //   472: aload #7
    //   474: instanceof net/minecraft/world/entity/LivingEntity
    //   477: ifeq -> 502
    //   480: aload #7
    //   482: checkcast net/minecraft/world/entity/LivingEntity
    //   485: astore #12
    //   487: aload #12
    //   489: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   492: invokevirtual get : ()Ljava/lang/Object;
    //   495: checkcast net/minecraft/world/effect/MobEffect
    //   498: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   501: pop
    //   502: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 68
    //   #20	-> 124
    //   #21	-> 132
    //   #23	-> 143
    //   #24	-> 175
    //   #25	-> 232
    //   #26	-> 245
    //   #27	-> 271
    //   #28	-> 297
    //   #29	-> 310
    //   #31	-> 315
    //   #32	-> 341
    //   #33	-> 367
    //   #34	-> 393
    //   #35	-> 419
    //   #36	-> 445
    //   #37	-> 472
    //   #38	-> 487
    //   #39	-> 502
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   27	38	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   83	38	12	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   190	37	13	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   158	74	12	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   260	37	14	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   330	37	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   382	37	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   434	38	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   487	15	12	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	503	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	503	1	x	D
    //   0	503	3	y	D
    //   0	503	5	z	D
    //   0	503	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	494	8	e_level	D
    //   12	491	10	e_tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\StunOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */