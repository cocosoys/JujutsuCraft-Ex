package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class CounterProcedure {
  public static void execute(Entity counter_entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aconst_null
    //   6: astore_1
    //   7: dconst_0
    //   8: dstore_2
    //   9: dconst_0
    //   10: dstore #4
    //   12: aload_0
    //   13: astore_1
    //   14: aload_1
    //   15: instanceof net/minecraft/world/entity/player/Player
    //   18: ifeq -> 54
    //   21: aconst_null
    //   22: astore #6
    //   24: aload_1
    //   25: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   28: aconst_null
    //   29: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   32: aconst_null
    //   33: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   36: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   39: astore #6
    //   41: aload #6
    //   43: getfield PlayerCurseTechnique : D
    //   46: dstore_2
    //   47: aload #6
    //   49: getfield PlayerCurseTechnique2 : D
    //   52: dstore #4
    //   54: aload_1
    //   55: instanceof net/minecraft/world/entity/LivingEntity
    //   58: ifeq -> 118
    //   61: aload_1
    //   62: checkcast net/minecraft/world/entity/LivingEntity
    //   65: astore #6
    //   67: aload #6
    //   69: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
    //   72: invokevirtual get : ()Ljava/lang/Object;
    //   75: checkcast net/minecraft/world/effect/MobEffect
    //   78: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   81: ifeq -> 118
    //   84: aload_1
    //   85: instanceof net/minecraft/world/entity/player/Player
    //   88: ifeq -> 111
    //   91: dload_2
    //   92: ldc2_w 26.0
    //   95: dcmpl
    //   96: ifeq -> 213
    //   99: dload #4
    //   101: ldc2_w 26.0
    //   104: dcmpl
    //   105: ifne -> 118
    //   108: goto -> 213
    //   111: aload_1
    //   112: instanceof net/mcreator/jujutsucraft/entity/ZeninOgiEntity
    //   115: ifne -> 213
    //   118: aload_1
    //   119: instanceof net/minecraft/world/entity/LivingEntity
    //   122: ifeq -> 168
    //   125: aload_1
    //   126: checkcast net/minecraft/world/entity/LivingEntity
    //   129: astore #7
    //   131: aload #7
    //   133: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   136: invokevirtual get : ()Ljava/lang/Object;
    //   139: checkcast net/minecraft/world/effect/MobEffect
    //   142: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   145: ifeq -> 168
    //   148: aload #7
    //   150: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   153: invokevirtual get : ()Ljava/lang/Object;
    //   156: checkcast net/minecraft/world/effect/MobEffect
    //   159: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   162: invokevirtual m_19564_ : ()I
    //   165: goto -> 169
    //   168: iconst_0
    //   169: ifle -> 583
    //   172: aload_1
    //   173: instanceof net/minecraft/world/entity/player/Player
    //   176: ifeq -> 199
    //   179: dload_2
    //   180: ldc2_w 31.0
    //   183: dcmpl
    //   184: ifeq -> 213
    //   187: dload #4
    //   189: ldc2_w 31.0
    //   192: dcmpl
    //   193: ifne -> 583
    //   196: goto -> 213
    //   199: aload_1
    //   200: instanceof net/mcreator/jujutsucraft/entity/KusakabeAtsuyaEntity
    //   203: ifne -> 213
    //   206: aload_1
    //   207: instanceof net/mcreator/jujutsucraft/entity/MiwaKasumiEntity
    //   210: ifeq -> 583
    //   213: aload_1
    //   214: instanceof net/minecraft/world/entity/LivingEntity
    //   217: ifeq -> 271
    //   220: aload_1
    //   221: checkcast net/minecraft/world/entity/LivingEntity
    //   224: astore #8
    //   226: aload #8
    //   228: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
    //   231: invokevirtual get : ()Ljava/lang/Object;
    //   234: checkcast net/minecraft/world/effect/MobEffect
    //   237: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   240: ifeq -> 271
    //   243: aload_1
    //   244: instanceof net/minecraft/world/entity/LivingEntity
    //   247: ifeq -> 271
    //   250: aload_1
    //   251: checkcast net/minecraft/world/entity/LivingEntity
    //   254: astore #9
    //   256: aload #9
    //   258: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FALLING_BLOSSOM_EMOTION : Lnet/minecraftforge/registries/RegistryObject;
    //   261: invokevirtual get : ()Ljava/lang/Object;
    //   264: checkcast net/minecraft/world/effect/MobEffect
    //   267: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   270: pop
    //   271: aload_1
    //   272: instanceof net/minecraft/world/entity/LivingEntity
    //   275: ifeq -> 321
    //   278: aload_1
    //   279: checkcast net/minecraft/world/entity/LivingEntity
    //   282: astore #8
    //   284: aload #8
    //   286: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   289: invokevirtual get : ()Ljava/lang/Object;
    //   292: checkcast net/minecraft/world/effect/MobEffect
    //   295: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   298: ifeq -> 321
    //   301: aload #8
    //   303: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   306: invokevirtual get : ()Ljava/lang/Object;
    //   309: checkcast net/minecraft/world/effect/MobEffect
    //   312: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   315: invokevirtual m_19564_ : ()I
    //   318: goto -> 322
    //   321: iconst_0
    //   322: ifle -> 353
    //   325: aload_1
    //   326: instanceof net/minecraft/world/entity/LivingEntity
    //   329: ifeq -> 353
    //   332: aload_1
    //   333: checkcast net/minecraft/world/entity/LivingEntity
    //   336: astore #9
    //   338: aload #9
    //   340: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   343: invokevirtual get : ()Ljava/lang/Object;
    //   346: checkcast net/minecraft/world/effect/MobEffect
    //   349: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   352: pop
    //   353: aload_1
    //   354: instanceof net/minecraft/world/entity/LivingEntity
    //   357: ifeq -> 404
    //   360: aload_1
    //   361: checkcast net/minecraft/world/entity/LivingEntity
    //   364: astore #8
    //   366: aload #8
    //   368: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   371: invokevirtual m_5776_ : ()Z
    //   374: ifne -> 404
    //   377: aload #8
    //   379: new net/minecraft/world/effect/MobEffectInstance
    //   382: dup
    //   383: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   386: invokevirtual get : ()Ljava/lang/Object;
    //   389: checkcast net/minecraft/world/effect/MobEffect
    //   392: bipush #15
    //   394: iconst_1
    //   395: iconst_0
    //   396: iconst_0
    //   397: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   400: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   403: pop
    //   404: aload_1
    //   405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   408: ldc 'skill'
    //   410: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   413: dconst_0
    //   414: dcmpl
    //   415: ifne -> 583
    //   418: aload_1
    //   419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   422: ldc 'skill'
    //   424: ldc2_w 101.0
    //   427: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   430: aload_1
    //   431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   434: ldc 'cnt1'
    //   436: ldc2_w 7.0
    //   439: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   442: aload_1
    //   443: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   446: ldc 'cnt2'
    //   448: dconst_0
    //   449: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   452: aload_1
    //   453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   456: ldc 'cnt3'
    //   458: dconst_0
    //   459: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   462: aload_1
    //   463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   466: ldc 'cnt4'
    //   468: dconst_0
    //   469: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   472: aload_1
    //   473: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   476: ldc 'cnt5'
    //   478: dconst_0
    //   479: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   482: aload_1
    //   483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   486: ldc 'cnt6'
    //   488: dconst_1
    //   489: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   492: aload_1
    //   493: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   496: ldc 'cnt7'
    //   498: dconst_0
    //   499: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   502: aload_1
    //   503: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   506: ldc 'cnt8'
    //   508: dconst_0
    //   509: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   512: aload_1
    //   513: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   516: ldc 'cnt9'
    //   518: dconst_0
    //   519: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   522: aload_1
    //   523: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   526: ldc 'cnt10'
    //   528: dconst_0
    //   529: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   532: aload_1
    //   533: instanceof net/minecraft/world/entity/LivingEntity
    //   536: ifeq -> 583
    //   539: aload_1
    //   540: checkcast net/minecraft/world/entity/LivingEntity
    //   543: astore #8
    //   545: aload #8
    //   547: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   550: invokevirtual m_5776_ : ()Z
    //   553: ifne -> 583
    //   556: aload #8
    //   558: new net/minecraft/world/effect/MobEffectInstance
    //   561: dup
    //   562: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   565: invokevirtual get : ()Ljava/lang/Object;
    //   568: checkcast net/minecraft/world/effect/MobEffect
    //   571: ldc 2147483647
    //   573: iconst_0
    //   574: iconst_0
    //   575: iconst_0
    //   576: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   579: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   582: pop
    //   583: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 4
    //   #18	-> 5
    //   #19	-> 7
    //   #20	-> 9
    //   #21	-> 12
    //   #22	-> 14
    //   #23	-> 21
    //   #24	-> 24
    //   #25	-> 41
    //   #26	-> 47
    //   #28	-> 54
    //   #29	-> 118
    //   #31	-> 213
    //   #32	-> 243
    //   #33	-> 256
    //   #35	-> 271
    //   #36	-> 325
    //   #37	-> 338
    //   #39	-> 353
    //   #40	-> 377
    //   #41	-> 404
    //   #42	-> 418
    //   #43	-> 430
    //   #44	-> 442
    //   #45	-> 452
    //   #46	-> 462
    //   #47	-> 472
    //   #48	-> 482
    //   #49	-> 492
    //   #50	-> 502
    //   #51	-> 512
    //   #52	-> 522
    //   #53	-> 532
    //   #54	-> 556
    //   #57	-> 583
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   24	30	6	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
    //   67	51	6	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   131	37	7	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   256	15	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   226	45	8	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   284	37	8	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   338	15	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   366	38	8	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   545	38	8	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	584	0	counter_entity	Lnet/minecraft/world/entity/Entity;
    //   7	577	1	entity_a	Lnet/minecraft/world/entity/Entity;
    //   9	575	2	T1	D
    //   12	572	4	T2	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CounterProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */