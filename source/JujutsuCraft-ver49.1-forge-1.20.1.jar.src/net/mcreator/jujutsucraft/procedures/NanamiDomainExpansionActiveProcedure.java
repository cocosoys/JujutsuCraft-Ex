package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class NanamiDomainExpansionActiveProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: aload_0
    //   11: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
    //   14: getfield DomainExpansionRadius : D
    //   17: ldc2_w 2.0
    //   20: dmul
    //   21: dstore_2
    //   22: aload_0
    //   23: instanceof net/minecraft/server/level/ServerLevel
    //   26: ifeq -> 91
    //   29: aload_0
    //   30: checkcast net/minecraft/server/level/ServerLevel
    //   33: astore #6
    //   35: aload #6
    //   37: getstatic net/minecraft/core/particles/ParticleTypes.f_123809_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   40: aload_1
    //   41: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   44: ldc 'x_pos_doma'
    //   46: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   49: aload_1
    //   50: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   53: ldc 'y_pos_doma'
    //   55: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   58: aload_1
    //   59: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   62: ldc 'z_pos_doma'
    //   64: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   67: iconst_2
    //   68: dload #4
    //   70: ldc2_w 0.25
    //   73: dmul
    //   74: dload #4
    //   76: ldc2_w 0.25
    //   79: dmul
    //   80: dload #4
    //   82: ldc2_w 0.25
    //   85: dmul
    //   86: dconst_0
    //   87: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   90: pop
    //   91: aload_1
    //   92: instanceof net/minecraft/world/entity/LivingEntity
    //   95: ifeq -> 141
    //   98: aload_1
    //   99: checkcast net/minecraft/world/entity/LivingEntity
    //   102: astore #6
    //   104: aload #6
    //   106: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   109: invokevirtual get : ()Ljava/lang/Object;
    //   112: checkcast net/minecraft/world/effect/MobEffect
    //   115: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   118: ifeq -> 141
    //   121: aload #6
    //   123: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   126: invokevirtual get : ()Ljava/lang/Object;
    //   129: checkcast net/minecraft/world/effect/MobEffect
    //   132: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   135: invokevirtual m_19557_ : ()I
    //   138: goto -> 142
    //   141: iconst_0
    //   142: iconst_5
    //   143: irem
    //   144: ifne -> 561
    //   147: new net/minecraft/world/phys/Vec3
    //   150: dup
    //   151: aload_1
    //   152: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   155: ldc 'x_pos_doma'
    //   157: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   160: aload_1
    //   161: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   164: ldc 'y_pos_doma'
    //   166: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   169: aload_1
    //   170: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   173: ldc 'z_pos_doma'
    //   175: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   178: invokespecial <init> : (DDD)V
    //   181: astore #7
    //   183: aload_0
    //   184: ldc net/minecraft/world/entity/Entity
    //   186: new net/minecraft/world/phys/AABB
    //   189: dup
    //   190: aload #7
    //   192: aload #7
    //   194: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   197: dload_2
    //   198: ldc2_w 2.0
    //   201: ddiv
    //   202: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   205: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   210: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   215: astore #8
    //   217: aload #8
    //   219: invokeinterface iterator : ()Ljava/util/Iterator;
    //   224: astore #9
    //   226: aload #9
    //   228: invokeinterface hasNext : ()Z
    //   233: ifeq -> 510
    //   236: aload #9
    //   238: invokeinterface next : ()Ljava/lang/Object;
    //   243: checkcast net/minecraft/world/entity/Entity
    //   246: astore #10
    //   248: aload_1
    //   249: aload #10
    //   251: if_acmpeq -> 507
    //   254: aload #10
    //   256: instanceof net/minecraft/world/entity/LivingEntity
    //   259: ifeq -> 507
    //   262: aload_0
    //   263: aload_1
    //   264: aload #10
    //   266: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   269: ifeq -> 507
    //   272: aload #10
    //   274: instanceof net/minecraft/world/entity/LivingEntity
    //   277: ifeq -> 325
    //   280: aload #10
    //   282: checkcast net/minecraft/world/entity/LivingEntity
    //   285: astore #11
    //   287: aload #11
    //   289: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   292: invokevirtual m_5776_ : ()Z
    //   295: ifne -> 325
    //   298: aload #11
    //   300: new net/minecraft/world/effect/MobEffectInstance
    //   303: dup
    //   304: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SPECIAL : Lnet/minecraftforge/registries/RegistryObject;
    //   307: invokevirtual get : ()Ljava/lang/Object;
    //   310: checkcast net/minecraft/world/effect/MobEffect
    //   313: bipush #10
    //   315: iconst_0
    //   316: iconst_0
    //   317: iconst_0
    //   318: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   321: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   324: pop
    //   325: aload_1
    //   326: astore #11
    //   328: aload #11
    //   330: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   333: invokevirtual m_5776_ : ()Z
    //   336: ifne -> 507
    //   339: aload #11
    //   341: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   344: ifnull -> 507
    //   347: aload #11
    //   349: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   352: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   355: new net/minecraft/commands/CommandSourceStack
    //   358: dup
    //   359: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   362: aload #11
    //   364: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   367: aload #11
    //   369: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   372: aload #11
    //   374: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   377: instanceof net/minecraft/server/level/ServerLevel
    //   380: ifeq -> 394
    //   383: aload #11
    //   385: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   388: checkcast net/minecraft/server/level/ServerLevel
    //   391: goto -> 395
    //   394: aconst_null
    //   395: iconst_4
    //   396: aload #11
    //   398: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   401: invokeinterface getString : ()Ljava/lang/String;
    //   406: aload #11
    //   408: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   411: aload #11
    //   413: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   416: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   419: aload #11
    //   421: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   424: aload #10
    //   426: invokevirtual m_20185_ : ()D
    //   429: aload #10
    //   431: invokevirtual m_20186_ : ()D
    //   434: aload #10
    //   436: invokevirtual m_20206_ : ()F
    //   439: f2d
    //   440: ldc2_w 0.5
    //   443: dmul
    //   444: dadd
    //   445: aload #10
    //   447: invokevirtual m_20189_ : ()D
    //   450: aload #10
    //   452: invokevirtual m_20205_ : ()F
    //   455: f2d
    //   456: ldc2_w 0.5
    //   459: dmul
    //   460: aload #10
    //   462: invokevirtual m_20206_ : ()F
    //   465: f2d
    //   466: ldc2_w 0.5
    //   469: dmul
    //   470: aload #10
    //   472: invokevirtual m_20205_ : ()F
    //   475: f2d
    //   476: ldc2_w 0.5
    //   479: dmul
    //   480: aload #10
    //   482: invokevirtual m_20205_ : ()F
    //   485: aload #10
    //   487: invokevirtual m_20206_ : ()F
    //   490: fadd
    //   491: f2d
    //   492: invokestatic sqrt : (D)D
    //   495: invokestatic round : (D)J
    //   498: <illegal opcode> makeConcatWithConstants : (DDDDDDJ)Ljava/lang/String;
    //   503: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   506: pop
    //   507: goto -> 226
    //   510: aload_1
    //   511: instanceof net/minecraft/world/entity/LivingEntity
    //   514: ifeq -> 561
    //   517: aload_1
    //   518: checkcast net/minecraft/world/entity/LivingEntity
    //   521: astore #7
    //   523: aload #7
    //   525: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   528: invokevirtual m_5776_ : ()Z
    //   531: ifne -> 561
    //   534: aload #7
    //   536: new net/minecraft/world/effect/MobEffectInstance
    //   539: dup
    //   540: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SPECIAL : Lnet/minecraftforge/registries/RegistryObject;
    //   543: invokevirtual get : ()Ljava/lang/Object;
    //   546: checkcast net/minecraft/world/effect/MobEffect
    //   549: bipush #10
    //   551: iconst_1
    //   552: iconst_0
    //   553: iconst_0
    //   554: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   557: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   560: pop
    //   561: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 4
    //   #23	-> 5
    //   #24	-> 7
    //   #25	-> 10
    //   #26	-> 22
    //   #27	-> 35
    //   #29	-> 91
    //   #31	-> 147
    //   #32	-> 183
    //   #33	-> 217
    //   #34	-> 248
    //   #35	-> 254
    //   #36	-> 262
    //   #37	-> 272
    //   #38	-> 298
    //   #40	-> 325
    //   #41	-> 328
    //   #42	-> 347
    //   #43	-> 364
    //   #44	-> 408
    //   #45	-> 426
    //   #46	-> 452
    //   #47	-> 482
    //   #42	-> 503
    //   #53	-> 507
    //   #55	-> 510
    //   #56	-> 534
    //   #58	-> 561
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   35	56	6	_level	Lnet/minecraft/server/level/ServerLevel;
    //   104	37	6	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   287	38	11	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   328	179	11	_ent	Lnet/minecraft/world/entity/Entity;
    //   248	259	10	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   183	327	7	_center	Lnet/minecraft/world/phys/Vec3;
    //   217	293	8	_entfound	Ljava/util/List;
    //   523	38	7	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	562	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	562	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	555	2	range	D
    //   10	552	4	dis	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   217	293	8	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\NanamiDomainExpansionActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */